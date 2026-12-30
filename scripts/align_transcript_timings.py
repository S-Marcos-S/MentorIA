#!/usr/bin/env python3
"""Measure transcript paragraph timings from the real lesson audio.

The app highlights the transcript paragraph being spoken. Estimating the
paragraph starts from text weights drifted seconds ahead of the voice
(measured 2026-12-30 on acent-01-p2: highlight 1.3-3.8s early), so every
lesson with published audio must carry a timings.json measured from the
audio itself:

  {"lessonId": ..., "durationSeconds": ..., "paragraphStartSeconds": [...]}

Method: transcribe the MP3 with faster-whisper (tiny, word timestamps),
align the recognized words to the voice.md script words, and take the
start time of each paragraph's first matched word.

Usage:
  align_transcript_timings.py LESSON_ID [LESSON_ID ...]   # write timings.json
  align_transcript_timings.py --check LESSON_ID [...]     # validate only
  align_transcript_timings.py --all-missing               # backfill catalog

Audio is read from ~/Downloads/audioAulas/<id>.mp3 when present, else
downloaded from the lesson's audioUrl. Requires faster-whisper
(~/workspace/.whisper-venv). A lesson is publishable only when --check
passes: timings exist, count matches voice.md paragraphs, starts are
monotonic, inside the duration, and within MAX_DEVIATION_SECONDS of the
text estimate (a larger gap means misalignment, not a slow voice).
"""
import difflib
import json
import re
import subprocess
import sys
import unicodedata
import urllib.request
from pathlib import Path

REPO = Path(__file__).resolve().parent.parent
AUDIO_DIR = Path.home() / "Downloads" / "audioAulas"
MAX_DEVIATION_SECONDS = 8.0


def norm(text):
    text = unicodedata.normalize("NFKD", text.lower())
    text = "".join(c for c in text if not unicodedata.combining(c))
    return re.findall(r"[a-z0-9]+", text)


def paragraphs(voice_path):
    raw = Path(voice_path).read_text(encoding="utf-8")
    match = re.search(r"^##\s*Roteiro.*$", raw, flags=re.M | re.I)
    script = raw[match.end():] if match else raw
    script = re.sub(r"^#.*$", "", script, flags=re.M)
    paras = [re.sub(r"\s+", " ", p.replace("**", "")).strip()
             for p in re.split(r"\n\s*\n+", script)]
    return [p for p in paras if len(p) >= 12]


def spoken(paragraph):
    return re.sub(r"^(Clara|Lucas)\s*:\s*", "", paragraph, flags=re.I)


def estimated_starts(paras, duration):
    weights = []
    for p in paras:
        text = spoken(p)
        weights.append(
            len(text)
            + sum(text.count(c) for c in ".!?…") * 4.5
            + sum(text.count(c) for c in ",;:") * 1.8
            + sum(c.isdigit() for c in text) * 4.0
            + 10.5
        )
    total = sum(weights)
    acc = 0.0
    out = []
    for w in weights:
        out.append(acc / total * duration)
        acc += w
    return out


def load_manifest():
    manifest = json.loads((REPO / "content" / "manifest.json").read_text(encoding="utf-8"))
    by_id = {}
    for subject in manifest["subjects"]:
        for lesson in subject["lessons"]:
            by_id[lesson["id"]] = lesson
    return by_id


def audio_path(lesson):
    local = AUDIO_DIR / f"{lesson['id']}.mp3"
    if local.is_file():
        return local
    url = lesson.get("audioUrl")
    if not url:
        return None
    AUDIO_DIR.mkdir(parents=True, exist_ok=True)
    request = urllib.request.Request(url, headers={"User-Agent": "Mozilla/5.0"})
    with urllib.request.urlopen(request) as response:
        local.write_bytes(response.read())
    return local


def measure(model, lesson):
    import numpy as np

    voice = REPO / lesson["voiceFile"]
    paras = paragraphs(voice)
    mp3 = audio_path(lesson)
    if mp3 is None:
        raise SystemExit(f"{lesson['id']}: no audio available")
    raw = subprocess.check_output(
        ["ffmpeg", "-v", "error", "-i", str(mp3), "-ac", "1", "-ar", "16000",
         "-f", "s16le", "-"])
    samples = np.frombuffer(raw, dtype=np.int16).astype(np.float32) / 32768.0
    segments, info = model.transcribe(
        samples, language="pt", word_timestamps=True, vad_filter=False,
        beam_size=1, condition_on_previous_text=False, temperature=0)
    words = []
    for segment in segments:
        for word in segment.words or []:
            words.append((word.start, word.word.strip()))
    expected = []
    for index, paragraph in enumerate(paras):
        for word in norm(spoken(paragraph)):
            expected.append((word, index))
    got = [(norm(w)[0], start) for start, w in words if norm(w)]
    matcher = difflib.SequenceMatcher(
        a=[e[0] for e in expected], b=[g[0] for g in got], autojunk=False)
    starts = {}
    for tag, i1, i2, j1, j2 in matcher.get_opcodes():
        if tag in ("equal", "replace"):
            for k in range(min(i2 - i1, j2 - j1)):
                paragraph_index = expected[i1 + k][1]
                if paragraph_index not in starts:
                    starts[paragraph_index] = got[j1 + k][1]
    estimate = estimated_starts(paras, info.duration)
    # Windowed correction: a global word alignment can skip a paragraph
    # whose opening words repeat later (measured 16s error on
    # mat2-23-p2). If a start lands far from the estimate, search the
    # recognized words near the estimate for the paragraph opening.
    got_words = [g[0] for g in got]
    for i in range(1, len(paras)):
        if i in starts and abs(starts[i] - estimate[i]) <= 8.0:
            continue
        opening = norm(spoken(paras[i]))[:4]
        best = None
        for j in range(len(got) - len(opening) + 1):
            if abs(got[j][1] - estimate[i]) > 12.0:
                continue
            if got_words[j:j + len(opening)] == opening:
                if best is None or abs(got[j][1] - estimate[i]) < abs(best - estimate[i]):
                    best = got[j][1]
        if best is not None:
            starts[i] = best
    full = [0.0] + [round(starts.get(i, estimate[i]), 2)
                    for i in range(1, len(paras))]
    for i in range(1, len(full)):
        full[i] = max(full[i], round(full[i - 1] + 0.5, 2))
    return {
        "lessonId": lesson["id"],
        "durationSeconds": round(info.duration, 2),
        "paragraphStartSeconds": full,
    }, paras, estimate


def check(lesson):
    """Return a list of problems; empty means publishable."""
    problems = []
    if not lesson.get("voiceFile"):
        return problems
    voice = REPO / lesson["voiceFile"]
    timings_path = voice.parent / "timings.json"
    if not timings_path.is_file():
        return [f"{lesson['id']}: timings.json missing"]
    data = json.loads(timings_path.read_text(encoding="utf-8"))
    starts = data.get("paragraphStartSeconds", [])
    duration = data.get("durationSeconds", 0)
    paras = paragraphs(voice)
    if len(starts) != len(paras):
        problems.append(
            f"{lesson['id']}: {len(starts)} starts for {len(paras)} paragraphs")
        return problems
    if starts and starts[0] > 1.0:
        problems.append(f"{lesson['id']}: first start {starts[0]}s > 1s")
    if any(b <= a for a, b in zip(starts, starts[1:])):
        problems.append(f"{lesson['id']}: starts not monotonic")
    if duration and starts and starts[-1] >= duration:
        problems.append(f"{lesson['id']}: last start beyond duration")
    if duration:
        estimate = estimated_starts(paras, duration)
        deviation = max(abs(a - b) for a, b in zip(starts, estimate))
        if deviation > MAX_DEVIATION_SECONDS:
            problems.append(
                f"{lesson['id']}: deviation {deviation:.1f}s from estimate "
                f"(> {MAX_DEVIATION_SECONDS}s), likely misalignment")
    return problems


def main():
    args = sys.argv[1:]
    by_id = load_manifest()
    if args and args[0] == "--check":
        problems = []
        for lesson_id in args[1:]:
            problems.extend(check(by_id[lesson_id]))
        for problem in problems:
            print("[FAIL]", problem)
        print(f"checked {len(args) - 1} lessons, {len(problems)} problems")
        return 1 if problems else 0
    if args and args[0] == "--all-missing":
        ids = [lesson_id for lesson_id, lesson in by_id.items()
               if lesson.get("voiceFile") and lesson.get("audioUrl")
               and not (REPO / lesson["voiceFile"]).parent.joinpath(
                   "timings.json").is_file()]
    else:
        ids = args
    if not ids:
        print(__doc__)
        return 0
    model_name = "tiny"
    if ids and ids[0] == "--model":
        model_name = ids[1]
        ids = ids[2:]
    from faster_whisper import WhisperModel
    model = WhisperModel(model_name, device="cpu", compute_type="int8")
    failures = 0
    for lesson_id in ids:
        lesson = by_id[lesson_id]
        try:
            data, paras, estimate = measure(model, lesson)
        except Exception as error:  # keep backfilling the rest
            failures += 1
            print(f"[FAIL] {lesson_id}: {error}", flush=True)
            continue
        out = (REPO / lesson["voiceFile"]).parent / "timings.json"
        out.write_text(json.dumps(data, ensure_ascii=False) + "\n",
                       encoding="utf-8")
        deviation = max(abs(a - b) for a, b in
                        zip(data["paragraphStartSeconds"], estimate))
        print(f"[OK] {lesson_id}: {len(paras)} paragraphs, "
              f"max deviation from estimate {deviation:.1f}s", flush=True)
    print(f"done: {len(ids) - failures}/{len(ids)} timings written")
    return 1 if failures else 0


if __name__ == "__main__":
    raise SystemExit(main())
