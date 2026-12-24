#!/usr/bin/env python3
"""
Synthesizes human-like Brazilian Portuguese neural audio (.mp3) from lesson
voice.md scripts using edge-tts, uploads assets to auto-rotating GitHub media
releases (media-audio-v1, media-audio-v2, ... at 900 assets per release), and
updates lesson meta.json files with permanent audioUrl and durationSeconds.

Runs concurrently (4 workers) for fast GitHub Actions batch publishing.
"""

from __future__ import annotations

import argparse
import asyncio
import concurrent.futures
import json
import re
import subprocess
import sys
import threading
from pathlib import Path

import edge_tts

FEMALE_VOICE = "pt-BR-FranciscaNeural"
MALE_VOICE = "pt-BR-AntonioNeural"
MAX_ASSETS_PER_RELEASE = 900

FEMALE_SUBJECT_PREFIXES = (
    "enem-biologia",
    "enem-quimica",
    "enem-literatura",
    "enem-historia-arte",
    "enem-gramatica",
    "enem-ingles",
    "enem-sociologia",
)

UPLOAD_LOCK = threading.Lock()


def pick_voice(subject_id: str, override: str | None = None) -> str:
    if override:
        return override
    if any(subject_id.startswith(p) for p in FEMALE_SUBJECT_PREFIXES):
        return FEMALE_VOICE
    return MALE_VOICE


def clean_script_for_speech(raw_md: str) -> str:
    lines = []
    for line in raw_md.splitlines():
        s = line.strip()
        if not s:
            lines.append("")
            continue
        if s.startswith("#") or s.startswith("!["):
            continue
        if re.match(r"^-\s*(Matéria|Tema|Duração|Status|Voz):", s, re.IGNORECASE):
            continue
        s = s.replace("**", "").replace("*", "").replace("`", "")
        s = re.sub(r"^[-•]\s*", "", s)
        lines.append(s)
    text = "\n".join(lines)
    text = re.sub(r"\n{3,}", "\n\n", text).strip()
    return text


async def synthesize_mp3(text: str, voice: str, output_path: Path) -> None:
    communicate = edge_tts.Communicate(text=text, voice=voice, rate="+0%")
    await communicate.save(str(output_path))


def estimate_mp3_duration_seconds(mp3_path: Path, text: str) -> int:
    # edge-tts outputs 48kbps CBR MP3 (~6000 bytes/sec).
    size_bytes = mp3_path.stat().st_size
    if size_bytes > 0:
        return max(15, round(size_bytes / 6000.0))
    words = len(re.findall(r"\S+", text))
    return max(15, round(words / 2.5))


def get_release_asset_count(repo: str, tag: str) -> int | None:
    proc = subprocess.run(
        ["gh", "release", "view", tag, "-R", repo, "--json", "assets", "--jq", ".assets | length"],
        capture_output=True,
        text=True,
    )
    if proc.returncode != 0:
        return None
    try:
        return int(proc.stdout.strip())
    except ValueError:
        return 0


def select_active_media_tag(repo: str, base_prefix: str = "media-audio-v") -> str:
    for version in range(1, 20):
        tag = f"{base_prefix}{version}"
        count = get_release_asset_count(repo, tag)
        if count is None:
            subprocess.run(
                [
                    "gh", "release", "create", tag,
                    "-R", repo,
                    "--title", f"MentorIA Media Assets (Voice Lessons v{version})",
                    "--notes", "Automated audio storage for MentorIA neural voice lessons.",
                    "--prerelease",
                ],
                check=True,
            )
            return tag
        if count < MAX_ASSETS_PER_RELEASE:
            return tag
    return f"{base_prefix}20"


def upload_asset(repo: str, tag: str, mp3_path: Path) -> str:
    with UPLOAD_LOCK:
        subprocess.run(
            ["gh", "release", "upload", tag, str(mp3_path), "-R", repo, "--clobber"],
            check=True,
            stdout=subprocess.DEVNULL,
        )
    return f"https://github.com/{repo}/releases/download/{tag}/{mp3_path.name}"


def process_lesson(
    lesson_dir: Path,
    subject_id: str,
    repo: str,
    tag: str,
    voice_override: str | None = None,
) -> dict | None:
    meta_path = lesson_dir / "meta.json"
    voice_path = lesson_dir / "voice.md"
    if not meta_path.is_file() or not voice_path.is_file():
        return None

    meta = json.loads(meta_path.read_text(encoding="utf-8"))
    if meta.get("audioUrl"):
        return None

    speech_text = clean_script_for_speech(voice_path.read_text(encoding="utf-8"))
    if not speech_text:
        return None

    lesson_id = meta["id"]
    voice = pick_voice(subject_id, voice_override or meta.get("voice"))
    safe_id = re.sub(r"[^a-zA-Z0-9._-]", "_", lesson_id)
    out_mp3 = Path("/tmp") / f"{safe_id}.mp3"

    try:
        asyncio.run(synthesize_mp3(speech_text, voice, out_mp3))
        duration_sec = estimate_mp3_duration_seconds(out_mp3, speech_text)
        audio_url = upload_asset(repo, tag, out_mp3)
        size_bytes = out_mp3.stat().st_size
    finally:
        out_mp3.unlink(missing_ok=True)

    meta["audioUrl"] = audio_url
    meta["audioDurationSeconds"] = duration_sec
    meta["voice"] = voice
    meta_path.write_text(json.dumps(meta, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")

    return {
        "lessonId": lesson_id,
        "voice": voice,
        "audioUrl": audio_url,
        "audioDurationSeconds": duration_sec,
        "audioBytes": size_bytes,
    }


def main() -> int:
    parser = argparse.ArgumentParser(description="Synthesize and publish MentorIA voice lesson audio.")
    parser.add_argument("--batch-missing", action="store_true", help="Process all lessons with voice.md missing audioUrl.")
    parser.add_argument("--repo-root", default=".", help="Repository root for --batch-missing.")
    parser.add_argument("--max-per-run", type=int, default=25, help="Max audio files to synthesize per batch run.")
    parser.add_argument("--workers", type=int, default=4, help="Parallel TTS worker threads.")
    parser.add_argument("--repo", default="S-Marcos-S/MentorIA", help="GitHub owner/repo.")
    parser.add_argument("--release-tag", default=None, help="Optional explicit release tag (otherwise auto-rotates).")
    parser.add_argument("--lesson-dir", default=None, help="Single lesson directory to process.")
    parser.add_argument("--subject-id", default=None, help="Subject ID for single lesson mode.")
    parser.add_argument("--voice", default=None, help="Optional explicit edge-tts voice name.")
    args = parser.parse_args()

    active_tag = args.release_tag or select_active_media_tag(args.repo)
    print(f"Using media release tag: {active_tag}", flush=True)

    if args.batch_missing:
        subjects_dir = Path(args.repo_root).resolve() / "content" / "subjects"
        candidates: list[tuple[Path, str]] = []
        if subjects_dir.is_dir():
            for subject_dir in sorted(p for p in subjects_dir.iterdir() if p.is_dir()):
                lessons_dir = subject_dir / "lessons"
                if not lessons_dir.is_dir():
                    continue
                for lesson_dir in sorted(p for p in lessons_dir.iterdir() if p.is_dir()):
                    meta_path = lesson_dir / "meta.json"
                    voice_path = lesson_dir / "voice.md"
                    if not meta_path.is_file() or not voice_path.is_file():
                        continue
                    meta = json.loads(meta_path.read_text(encoding="utf-8"))
                    if not meta.get("audioUrl"):
                        candidates.append((lesson_dir, subject_dir.name))
                        if len(candidates) >= args.max_per_run:
                            break
                if len(candidates) >= args.max_per_run:
                    break

        processed = []
        if candidates:
            with concurrent.futures.ThreadPoolExecutor(max_workers=max(1, args.workers)) as pool:
                futures = {
                    pool.submit(process_lesson, ldir, sid, args.repo, active_tag): ldir.name
                    for ldir, sid in candidates
                }
                for fut in concurrent.futures.as_completed(futures):
                    lname = futures[fut]
                    try:
                        res = fut.result()
                        if res:
                            processed.append(res)
                            print(
                                f"Published neural audio for {res['lessonId']} "
                                f"({res['voice']}, {res['audioDurationSeconds']}s)",
                                flush=True,
                            )
                    except Exception as exc:
                        print(f"[WARN] Audio synthesis failed for {lname}: {exc}", file=sys.stderr)

        print(f"Batch audio synthesis complete: {len(processed)} lesson(s) updated.")
        return 0

    if not args.lesson_dir or not args.subject_id:
        print("Provide either --batch-missing or both --lesson-dir and --subject-id.", file=sys.stderr)
        return 1

    res = process_lesson(Path(args.lesson_dir), args.subject_id, args.repo, active_tag, args.voice)
    print(json.dumps(res or {}, ensure_ascii=False))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
