#!/usr/bin/env python3
"""Build the deduplicated pronunciation registry for English explanations.

Rule (Marcos, 2026-12-31): every standalone English word and every English
phrase inside English-lesson explanations is tappable to hear its
pronunciation, in simple standard TTS (Google-Translate style,
Piper en_US-amy-medium; Marcos rejected the humanized v0.1.97 audios
on 2026-12-31 -- never humanize/process these audios); dialogues keep
the human
voices. The same word anywhere reuses the SAME server audio (never
regenerated); each distinct phrase is read as a phrase and saved on the
server (identical phrases deduplicated too).

Registry: content/english/pronunciation.json
  {"version":2,"voice":"piper:en_US-amy-medium",
   "words":{norm:{"text":...,"audio":"content/english/audio/pron2/word-<sha1>.mp3"}},
   "phrases":{norm:{... "phrase-<sha1>.mp3"}}}
Normalization: lowercase, curly apostrophe -> ', collapsed spaces, edge
punctuation stripped (phrases keep internal punctuation, lose final .!?).

Extraction (retroactive, Levels in --levels):
  words   = card words (word.en) + standalone English words found in
            explanation prose (lesson.explanation, intro, caution,
            usageNote, practice feedback), matched against the course
            vocabulary bank + function words, minus pt/en homographs.
  phrases = explanationSection rows + example + word examples
            (structured English phrases of the explanations). The app
            also matches these phrases inside prose (longest match);
            a word inside a matched phrase plays the phrase, a
            standalone word plays the word.

Generation is resumable: existing staged pron2/*.mp3 files are never
regenerated. After generating, upload new files to R2 (same
content/english/audio/pron2/ keys) and commit ONLY pronunciation.json
+ scripts -- never the MP3s.
Piper model/packages live in ~/workspace/mentoria-audioaulas/pron-tts/
(en_US-amy-medium.onnx + pkgs/); only minimal handling is allowed:
trim lead/trail silence to a small pad, fixed -2 dB headroom, 64 kbps
mono. No loudnorm, no context-sentence trimming, no humanization.
pronunciation.json only lists entries whose audio exists on disk, so a
partial batch is publishable and later batches extend it.

Usage: build_english_pronunciation.py [--levels 0 1 ...] [--jobs 6]
"""
import argparse
import collections
import hashlib
import json
import re
import shutil
import subprocess
import sys
import tempfile
import time
from concurrent.futures import ThreadPoolExecutor, as_completed
from pathlib import Path

REPO = Path(__file__).resolve().parent.parent
COURSE = REPO / "content" / "english" / "course.json"
REGISTRY = REPO / "content" / "english" / "pronunciation.json"
# Pronunciation MP3s live ONLY on R2 (Marcos, 2026-12-31), never in Git:
# generation stages them outside the repo and they are uploaded to the
# bucket under content/english/audio/pron2/<file> keys.
PRON_DIR = (Path.home() / "workspace" / "mentoria-audioaulas" /
            "pron-tts" / "pron2")
VOICE = "piper:en_US-amy-medium"  # simple standard TTS, Google-Translate style
FUNC = set("the is are was were be been being to of in on at for with and or "
           "but if you he she it we they i my your his her our their this "
           "that these those not does did have has had will would can could "
           "should there here what when where who how why very just than "
           "then so by from about into over after before more most other "
           "some any yes please am an".split())
AMBIG = set("a as do no me se de era sala mala come coma para com em ou um "
            "uma que da das dos na nas ao aos ele ela casa mesa data nota "
            "rota meta beta".split())


def norm(text):
    t = text.replace("’", "'").lower()
    t = re.sub(r"\s+", " ", t).strip()
    return t.strip(" .!?;:,\"“”‘’()[]")


def fname(kind, key):
    return f"{kind}-{hashlib.sha1(key.encode()).hexdigest()[:12]}.mp3"


def prose_texts(les):
    yield les.get("explanation", "")
    es = les.get("explanationSection") or {}
    yield es.get("intro", "")
    yield es.get("caution", "")
    for w in les["words"]:
        yield w.get("usageNote", "")
    for p in les.get("practice", []):
        yield p.get("feedbackCorrect", "")
        yield p.get("feedbackWrong", "")


def extract(course, levels):
    vocab = set()
    for lv in course["levels"]:
        for les in lv["lessons"]:
            for w in les["words"]:
                for t in re.findall(r"[A-Za-z']+", w["en"].lower()):
                    vocab.add(t.strip("'"))
    english = (vocab | FUNC) - AMBIG
    words, phrases = {}, {}
    word_occ = phrase_occ = 0
    for lv in course["levels"]:
        if lv["number"] not in levels:
            continue
        for les in lv["lessons"]:
            es = les.get("explanationSection") or {}
            structured = [r["en"] for r in es.get("rows", [])]
            if es.get("example"):
                structured.append(es["example"]["en"])
            for w in les["words"]:
                structured.append(w["example"])
                key = norm(w["en"])
                if key:
                    words.setdefault(key, w["en"])
                    word_occ += 1
            for text in structured:
                key = norm(text)
                if key:
                    phrases.setdefault(key, text)
                    phrase_occ += 1
            for text in prose_texts(les):
                for tok in re.findall(r"[A-Za-z][A-Za-z']*", text):
                    low = tok.lower().strip("'")
                    if low in english:
                        words.setdefault(low, low)
                        word_occ += 1
    return words, phrases, word_occ, phrase_occ


def valid_mp3(path):
    if not path.is_file() or path.stat().st_size < 512:
        return False
    r = subprocess.run(["ffprobe", "-v", "error", "-show_entries",
                        "format=duration", "-of", "csv=p=0", str(path)],
                       capture_output=True, text=True)
    try:
        return float(r.stdout.strip()) > 0.05
    except ValueError:
        return False


_piper_voice = None
PIPER_HOME = Path.home() / "workspace" / "mentoria-audioaulas" / "pron-tts"


def _tts_text(text):
    t = text.replace("\u2019", "'")
    t = t.replace("->", ", ").replace("\u2014", ", ").replace("\u2013", ", ")
    t = t.replace(" / ", ", ").replace("/", ", ")
    t = t.replace("(", "").replace(")", "")
    t = re.sub(r"\s+", " ", t).strip()
    t = re.sub(r",\s*,", ",", t)
    if t and t[-1] not in ".!?":
        t += "."
    return t


def synth(job):
    """Simple standard TTS (Piper en_US-amy-medium), no humanization,
    no loudnorm, no context trimming (Marcos, 2026-12-31)."""
    global _piper_voice
    import io
    import wave
    kind, key, text = job
    dest = PRON_DIR / fname(kind, key)
    if valid_mp3(dest):
        return job, "skip"
    if _piper_voice is None:
        sys.path.insert(0, str(PIPER_HOME / "pkgs"))
        from piper import PiperVoice
        _piper_voice = PiperVoice.load(str(PIPER_HOME / "en_US-amy-medium.onnx"))
    buf = io.BytesIO()
    with wave.open(buf, "wb") as w:
        _piper_voice.synthesize_wav(_tts_text(text), w)
    af = ("silenceremove=start_periods=1:start_threshold=-45dB:start_silence=0.06,"
          "areverse,silenceremove=start_periods=1:start_threshold=-45dB:start_silence=0.06,"
          "areverse,volume=-2dB")
    PRON_DIR.mkdir(parents=True, exist_ok=True)
    tmp = dest.with_suffix(".tmp.mp3")
    r = subprocess.run(
        ["ffmpeg", "-y", "-v", "error", "-i", "pipe:0", "-af", af,
         "-ac", "1", "-codec:a", "libmp3lame", "-b:a", "64k", str(tmp)],
        input=buf.getvalue(), capture_output=True)
    if r.returncode != 0 or not tmp.is_file() or tmp.stat().st_size <= 512:
        return job, f"FAIL {r.stderr.decode(errors='replace')[-200:]}"
    tmp.rename(dest)
    return job, "done"

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--levels", nargs="+", type=int, default=list(range(13)))
    ap.add_argument("--jobs", type=int, default=6)
    ap.add_argument("--dry-run", action="store_true")
    args = ap.parse_args()

    course = json.loads(COURSE.read_text(encoding="utf-8"))
    words, phrases, wocc, pocc = extract(course, set(args.levels))
    print(f"levels {args.levels}: word occurrences={wocc} unique={len(words)}; "
          f"phrase occurrences={pocc} unique={len(phrases)}")
    jobs = ([("word", k, v) for k, v in sorted(words.items())] +
            [("phrase", k, v) for k, v in sorted(phrases.items())])
    missing = [j for j in jobs if not valid_mp3(PRON_DIR / fname(j[0], j[1]))]
    print(f"audios: total unique={len(jobs)} existing={len(jobs)-len(missing)} "
          f"to generate={len(missing)}")
    if args.dry_run:
        return
    failed = []
    with ThreadPoolExecutor(max_workers=args.jobs) as pool:
        futures = [pool.submit(synth, j) for j in missing]
        for n, fut in enumerate(as_completed(futures), 1):
            job, status = fut.result()
            if status.startswith("FAIL"):
                failed.append((job, status))
                print(f"[{n}/{len(missing)}] {status} {job}", flush=True)
            elif n % 200 == 0 or n == len(missing):
                print(f"[{n}/{len(missing)}] ok", flush=True)
    # Registry lists only entries whose audio exists (partial = publishable),
    # merged with any previous registry so earlier batches are kept.
    registry = {"version": 2, "voice": VOICE, "words": {}, "phrases": {}}
    if REGISTRY.is_file():
        registry = json.loads(REGISTRY.read_text(encoding="utf-8"))
        registry["version"] = 2
        registry["voice"] = VOICE
    for kind, table in (("word", words), ("phrase", phrases)):
        bucket = registry["words" if kind == "word" else "phrases"]
        for key, text in table.items():
            name = fname(kind, key)
            if valid_mp3(PRON_DIR / name):
                bucket[key] = {"text": text,
                               "audio": f"content/english/audio/pron2/{name}"}
    REGISTRY.write_text(json.dumps(registry, ensure_ascii=False, indent=1,
                                   sort_keys=True), encoding="utf-8")
    print(f"registry: words={len(registry['words'])} "
          f"phrases={len(registry['phrases'])} failed={len(failed)}")
    if failed:
        print("FAILED:", [f[0] for f in failed][:20])
        sys.exit(1)


if __name__ == "__main__":
    main()
