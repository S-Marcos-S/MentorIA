#!/usr/bin/env python3
"""Build the deduplicated pronunciation registry for English explanations.

Rule (Marcos, 2026-12-31): every standalone English word and every English
phrase inside English-lesson explanations is tappable to hear its
pronunciation, in the standard robotic voice; dialogues keep the human
voices. The same word anywhere reuses the SAME server audio (never
regenerated); each distinct phrase is read as a phrase and saved on the
server (identical phrases deduplicated too).

Registry: content/english/pronunciation.json
  {"version":1,"voice":"avocado_v2:MAI_01",
   "words":{norm:{"text":...,"audio":"content/english/audio/pron/word-<sha1>.mp3"}},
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

Generation is resumable: existing pron/*.mp3 files are never regenerated.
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
PRON_DIR = REPO / "content" / "english" / "audio" / "pron"
VOICE = "avocado_v2:MAI_01"  # standard robotic voice (Aria, American)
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


def synth(job):
    kind, key, text = job
    dest = PRON_DIR / fname(kind, key)
    if valid_mp3(dest):
        return job, "skip"
    # Isolated words the language detector rejects fall back to a context
    # sentence trimmed to the final word(s) at the last silence gap.
    variants = [text] if kind == "phrase" else [text, f"{text}!",
                                                 f"Say {text}.",
                                                 f"Yesterday I {text}.",
                                                 f"Time to {text}."]
    last = ""
    for variant in variants:
        for attempt in range(2):
            with tempfile.TemporaryDirectory() as td:
                raw = Path(td) / "raw.mp3"
                r = subprocess.run(
                    ["/opt/hatch/bin/tts", "speak", "--voice", VOICE,
                     "--language", "en", "--format", "mp3",
                     "--output", str(raw), "--text-stdin",
                     "--timeout-secs", "300"],
                    input=variant.encode(), capture_output=True)
                if r.returncode != 0 or not raw.is_file():
                    last = (r.stdout + r.stderr).decode(errors="replace")[-200:]
                    time.sleep(3 * (attempt + 1))
                    continue
                af = "loudnorm=I=-16:TP=-1.5:LRA=11"
                if kind == "word" and variant.startswith(("Say ", "Yesterday ", "Time to ")):
                    det = subprocess.run(
                        ["ffmpeg", "-i", str(raw), "-af",
                         "silencedetect=noise=-50dB:d=0.07", "-f", "null", "-"],
                        capture_output=True, text=True)
                    ends = [float(m) for m in
                            re.findall(r"silence_end: ([\d.]+)", det.stderr)]
                    dur = float(subprocess.check_output(
                        ["ffprobe", "-v", "error", "-show_entries",
                         "format=duration", "-of", "csv=p=0", str(raw)],
                        text=True).strip())
                    internal = [e for e in ends if 0.3 < e < dur - 0.25]
                    if not internal:
                        last = "no internal silence gap to trim at"
                        continue
                    af = (f"atrim=start={max(0.0, internal[-1]-0.05):.3f},"
                          f"asetpts=PTS-STARTPTS,{af}")
                tmp_out = Path(td) / "final.mp3"
                subprocess.run(
                    ["ffmpeg", "-y", "-v", "error", "-i", str(raw), "-af",
                     af, "-ac", "1",
                     "-codec:a", "libmp3lame", "-b:a", "64k", str(tmp_out)],
                    check=True)
                PRON_DIR.mkdir(parents=True, exist_ok=True)
                shutil.move(str(tmp_out), str(dest))
                return job, "done"
    return job, f"FAIL {last}"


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
    registry = {"version": 1, "voice": VOICE, "words": {}, "phrases": {}}
    if REGISTRY.is_file():
        registry = json.loads(REGISTRY.read_text(encoding="utf-8"))
    for kind, table in (("word", words), ("phrase", phrases)):
        bucket = registry["words" if kind == "word" else "phrases"]
        for key, text in table.items():
            name = fname(kind, key)
            if valid_mp3(PRON_DIR / name):
                bucket[key] = {"text": text,
                               "audio": f"content/english/audio/pron/{name}"}
    REGISTRY.write_text(json.dumps(registry, ensure_ascii=False, indent=1,
                                   sort_keys=True), encoding="utf-8")
    print(f"registry: words={len(registry['words'])} "
          f"phrases={len(registry['phrases'])} failed={len(failed)}")
    if failed:
        print("FAILED:", [f[0] for f in failed][:20])
        sys.exit(1)


if __name__ == "__main__":
    main()
