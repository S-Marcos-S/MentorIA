#!/usr/bin/env python3
"""Regenerate English dialogue audios with two voices + repetition pauses.

Rule (Marcos, 2026-12-31): in lesson dialogues each side speaks with a
distinct, consistent voice, and a repetition pause follows every line so
the student can repeat it aloud before the other side answers.

  left  -> official female voice avocado_v2:vdc_11859_pt_br
           (existing line audios already use it; kept as-is)
  right -> official male voice   avocado_v2:vdc_3756_pt_br_b85d2e43
           (line audios regenerated here)
  pause after each line (including the last):
           pause = clamp(line duration, 2.0s, 5.0s)

The full-dialogue audio is rebuilt by concatenating the line audios with
those silences (64 kbps mono). Metadata written per dialogue in
course.json: dialogue.voices {side: voice-id} and dialogue.repeatPause
{rule, minSeconds, maxSeconds, pausesSeconds[]}.

Resumable: right-line takes are staged in ~/workspace/english-dialogue-regen
and valid staged files are skipped. Nothing in the repo is overwritten
until every take for a dialogue exists and validates; course.json is
written only at the end, after all dialogues succeed.

Usage: regenerate_english_dialogues.py [--levels 0 1 ...] [--jobs 4]
"""
import argparse
import json
import shutil
import subprocess
import sys
import tempfile
import time
import wave
from concurrent.futures import ThreadPoolExecutor, as_completed
from pathlib import Path

REPO = Path(__file__).resolve().parent.parent
COURSE = REPO / "content" / "english" / "course.json"
AUDIO_DIR = REPO / "content" / "english" / "audio"
STAGE = Path.home() / "workspace" / "english-dialogue-regen"
VOICES = {
    "left": "avocado_v2:vdc_11859_pt_br",
    "right": "avocado_v2:vdc_3756_pt_br_b85d2e43",
}
PAUSE_MIN, PAUSE_MAX = 2.0, 5.0


def duration(path):
    out = subprocess.check_output(
        ["ffprobe", "-v", "error", "-show_entries", "format=duration",
         "-of", "csv=p=0", str(path)], text=True)
    return float(out.strip())


def valid_mp3(path):
    if not path.is_file() or path.stat().st_size < 1024:
        return False
    try:
        return duration(path) > 0.1
    except Exception:
        return False


def synth_male(job):
    """job = (filename, text). Returns (filename, status, seconds)."""
    filename, text = job
    dest = STAGE / filename
    if valid_mp3(dest):
        return filename, "skip", duration(dest)
    last = ""
    for attempt in range(3):
        with tempfile.TemporaryDirectory() as td:
            raw = Path(td) / "raw.mp3"
            r = subprocess.run(
                ["/opt/hatch/bin/tts", "speak", "--voice", VOICES["right"],
                 "--language", "en", "--format", "mp3",
                 "--output", str(raw), "--text-stdin",
                 "--timeout-secs", "300"],
                input=text.encode(), capture_output=True)
            if r.returncode != 0 or not raw.is_file():
                last = (r.stdout + r.stderr).decode(errors="replace")[-300:]
                time.sleep(5 * (attempt + 1))
                continue
            try:
                meta = json.loads(r.stdout.decode().strip().splitlines()[-1])
                if meta.get("voice") != VOICES["right"]:
                    return filename, f"WRONG-VOICE {meta.get('voice')}", 0.0
            except Exception:
                pass
            tmp_out = Path(td) / "final.mp3"
            subprocess.run(
                ["ffmpeg", "-y", "-v", "error", "-i", str(raw), "-af",
                 "loudnorm=I=-16:TP=-1.5:LRA=11", "-ac", "1",
                 "-codec:a", "libmp3lame", "-b:a", "64k", str(tmp_out)],
                check=True)
            STAGE.mkdir(parents=True, exist_ok=True)
            shutil.move(str(tmp_out), str(dest))
            return filename, "done", duration(dest)
    return filename, f"FAIL {last}", 0.0


def build_full(line_files, pauses, dest):
    """Concatenate line mp3s with silence pauses -> 64 kbps mono mp3."""
    with tempfile.TemporaryDirectory() as td:
        td = Path(td)
        parts = []
        for i, (f, pause) in enumerate(zip(line_files, pauses)):
            wav = td / f"line{i}.wav"
            subprocess.run(
                ["ffmpeg", "-y", "-v", "error", "-i", str(f),
                 "-ac", "1", "-ar", "48000", "-sample_fmt", "s16", str(wav)],
                check=True)
            parts.append(wav)
            sil = td / f"sil{i}.wav"
            with wave.open(str(sil), "wb") as w:
                w.setnchannels(1)
                w.setsampwidth(2)
                w.setframerate(48000)
                w.writeframes(b"\x00\x00" * int(pause * 48000))
            parts.append(sil)
        joined = td / "joined.wav"
        with wave.open(str(joined), "wb") as out:
            out.setnchannels(1)
            out.setsampwidth(2)
            out.setframerate(48000)
            for p in parts:
                with wave.open(str(p), "rb") as w:
                    out.writeframes(w.readframes(w.getnframes()))
        tmp_out = td / "full.mp3"
        subprocess.run(
            ["ffmpeg", "-y", "-v", "error", "-i", str(joined), "-ac", "1",
             "-codec:a", "libmp3lame", "-b:a", "64k", str(tmp_out)],
            check=True)
        shutil.move(str(tmp_out), str(dest))


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--levels", nargs="+", type=int, default=list(range(13)))
    ap.add_argument("--jobs", type=int, default=4)
    args = ap.parse_args()

    course = json.loads(COURSE.read_text(encoding="utf-8"))
    dialogues = []  # (level, lesson)
    for lv in course["levels"]:
        if lv["number"] not in args.levels:
            continue
        for les in lv["lessons"]:
            if les.get("dialogue", {}).get("lines"):
                dialogues.append((lv["number"], les))
    print(f"{len(dialogues)} dialogues in levels {args.levels}")

    # 1. Regenerate every right-side line with the male voice (staged).
    jobs = []
    for _, les in dialogues:
        for i, line in enumerate(les["dialogue"]["lines"], 1):
            if line.get("side") == "right":
                jobs.append((f"{les['id']}-dlg-{i}.mp3", line["en"]))
    print(f"{len(jobs)} right-side lines to synthesize (male voice)")
    failed = []
    with ThreadPoolExecutor(max_workers=args.jobs) as pool:
        futures = [pool.submit(synth_male, j) for j in jobs]
        for n, fut in enumerate(as_completed(futures), 1):
            filename, status, dur = fut.result()
            if status.startswith(("FAIL", "WRONG")):
                failed.append((filename, status))
                print(f"[{n}/{len(jobs)}] {status} {filename}", flush=True)
            elif n % 100 == 0 or n == len(jobs):
                print(f"[{n}/{len(jobs)}] ok", flush=True)
    if failed:
        print("FAILED takes, repo untouched:", failed)
        sys.exit(1)

    # 2. Install right lines, rebuild full dialogues, write metadata.
    per_level = {}
    for level, les in dialogues:
        dlg = les["dialogue"]
        line_files, pauses = [], []
        for i, line in enumerate(dlg["lines"], 1):
            name = f"{les['id']}-dlg-{i}.mp3"
            if line.get("side") == "right":
                shutil.copy(STAGE / name, AUDIO_DIR / name)
            f = AUDIO_DIR / name
            if not valid_mp3(f):
                print(f"MISSING line audio {name}; aborting before course.json")
                sys.exit(1)
            line_files.append(f)
            pauses.append(round(min(PAUSE_MAX, max(PAUSE_MIN, duration(f))), 2))
        build_full(line_files, pauses, AUDIO_DIR / f"{les['id']}-dialogue.mp3")
        dlg["voices"] = dict(VOICES)
        dlg["repeatPause"] = {
            "rule": "line-duration-clamped",
            "minSeconds": PAUSE_MIN,
            "maxSeconds": PAUSE_MAX,
            "pausesSeconds": pauses,
        }
        per_level[level] = per_level.get(level, 0) + 1
        print(f"level {level} {les['id']} pauses={pauses}", flush=True)

    COURSE.write_text(json.dumps(course, ensure_ascii=False, indent=2),
                      encoding="utf-8")
    print("dialogues rebuilt per level:", dict(sorted(per_level.items())))
    print("course.json metadata written")


if __name__ == "__main__":
    main()
