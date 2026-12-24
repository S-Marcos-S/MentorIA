#!/usr/bin/env python3
"""
Synthesizes humanized Brazilian Portuguese podcast audio (.mp3) from lesson
voice.md scripts using a hybrid engine:

  1. Primary (when GEMINI_API_KEY is set and within quota):
     Google Gemini Flash TTS (native multi-speaker podcast dialogue with
     natural-language style direction, 24kHz PCM/WAV -> normalized MP3).
  2. Automatic fallback (100% free, unlimited, no API key required):
     Upgraded edge-tts 2-host podcast mixer (Clara: pt-BR-ThalitaMultilingualNeural
     + Lucas: pt-BR-AntonioNeural) stitched via ffmpeg with natural breath pauses
     and broadcast loudness normalization.

Uploads MP3 assets to auto-rotating GitHub media releases (media-audio-v1, v2,
... at 900 assets per release) and updates lesson meta.json with audioUrl and
exact audioDurationSeconds.
"""

from __future__ import annotations

import argparse
import asyncio
import base64
import concurrent.futures
import json
import os
import re
import shutil
import subprocess
import sys
import tempfile
import threading
import urllib.error
import urllib.request
import wave
from pathlib import Path

import edge_tts

# Upgraded expressive Brazilian Portuguese neural voices for edge-tts fallback
HOST_CLARA_EDGE_VOICE = "pt-BR-ThalitaMultilingualNeural"
HOST_LUCAS_EDGE_VOICE = "pt-BR-AntonioNeural"
LEGACY_FALLBACK_VOICE = "pt-BR-FranciscaNeural"

# Gemini TTS prebuilt voices for 2-host podcast mode
HOST_CLARA_GEMINI_VOICE = "Aoede"
HOST_LUCAS_GEMINI_VOICE = "Puck"
GEMINI_TTS_MODELS = (
    os.environ.get("GEMINI_TTS_MODEL", "").strip() or "gemini-2.5-flash-preview-tts",
    "gemini-3.1-flash-tts-preview",
)

MAX_ASSETS_PER_RELEASE = 900
GEMINI_CHUNK_MAX_CHARS = 2100

SPEAKER_LINE_RE = re.compile(
    r"^(?:\*\*)?(Clara|Lucas)(?:\*\*)?\s*:\s*(.+)$",
    re.IGNORECASE,
)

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


def parse_podcast_turns(raw_md: str) -> tuple[list[tuple[str, str]], bool]:
    """
    Parses voice.md into (speaker, text) turns.
    Returns (turns, is_two_host_dialogue).
    """
    turns: list[tuple[str, str]] = []
    speakers_seen: set[str] = set()

    for line in raw_md.splitlines():
        s = line.strip()
        if not s:
            continue
        if s.startswith("#") or s.startswith("![") or s.startswith("---"):
            continue
        if re.match(r"^[-•]?\s*(Matéria|Tema|Duração|Status|Voz|Formato)\s*:", s, re.IGNORECASE):
            continue

        s_clean = s.replace("**", "").replace("*", "").replace("`", "")
        s_clean = re.sub(r"^[-•]\s*", "", s_clean).strip()
        if not s_clean:
            continue

        m = SPEAKER_LINE_RE.match(s_clean)
        if m:
            speaker = m.group(1).capitalize()
            body = m.group(2).strip()
            if body:
                speakers_seen.add(speaker)
                turns.append((speaker, body))
        else:
            if turns and len(speakers_seen) > 0:
                prev_speaker, prev_body = turns[-1]
                turns[-1] = (prev_speaker, f"{prev_body} {s_clean}")
            else:
                turns.append(("Narrator", s_clean))

    is_dialogue = len(speakers_seen) >= 2
    return turns, is_dialogue


def pick_single_edge_voice(subject_id: str, override: str | None = None) -> str:
    if override and override.startswith("pt-BR-"):
        return override
    if any(subject_id.startswith(p) for p in FEMALE_SUBJECT_PREFIXES):
        return HOST_CLARA_EDGE_VOICE
    return HOST_LUCAS_EDGE_VOICE


def _chunk_turns_for_gemini(turns: list[tuple[str, str]], is_dialogue: bool) -> list[str]:
    chunks: list[str] = []
    current_lines: list[str] = []
    current_len = 0

    for speaker, body in turns:
        line = f"{speaker}: {body}" if is_dialogue else body
        if current_lines and current_len + len(line) + 1 > GEMINI_CHUNK_MAX_CHARS:
            chunks.append("\n".join(current_lines))
            current_lines = [line]
            current_len = len(line)
        else:
            current_lines.append(line)
            current_len += len(line) + 1

    if current_lines:
        chunks.append("\n".join(current_lines))
    return chunks


def _call_gemini_tts_chunk(
    api_key: str,
    model: str,
    chunk_text: str,
    is_dialogue: bool,
    out_wav: Path,
) -> None:
    url = f"https://generativelanguage.googleapis.com/v1beta/models/{model}:generateContent"

    if is_dialogue:
        direction = (
            "Leia o diálogo abaixo em português do Brasil como um podcast educativo real e "
            "envolvente para estudantes do ENEM. Clara é a mentora entusiasmada e didática; "
            "Lucas é o co-apresentador curioso e bem-humorado. Use entonação 100% natural, "
            "ritmo conversacional agradável, micro-pausas espontâneas e ênfase expressiva, "
            "sem soar robótico e sem ler os nomes dos falantes:"
        )
        speech_config = {
            "multiSpeakerVoiceConfig": {
                "speakerVoiceConfigs": [
                    {
                        "speaker": "Clara",
                        "voiceConfig": {"prebuiltVoiceConfig": {"voiceName": HOST_CLARA_GEMINI_VOICE}},
                    },
                    {
                        "speaker": "Lucas",
                        "voiceConfig": {"prebuiltVoiceConfig": {"voiceName": HOST_LUCAS_GEMINI_VOICE}},
                    },
                ]
            }
        }
    else:
        direction = (
            "Narre o roteiro abaixo em português do Brasil como apresentadora de um podcast "
            "educativo cativante e humano para o ENEM, com entonação natural, pausas respiratórias "
            "e ritmo envolvente:"
        )
        speech_config = {
            "voiceConfig": {"prebuiltVoiceConfig": {"voiceName": HOST_CLARA_GEMINI_VOICE}}
        }

    payload = {
        "contents": [{"parts": [{"text": f"{direction}\n\n{chunk_text}"}]}],
        "generationConfig": {
            "responseModalities": ["AUDIO"],
            "speechConfig": speech_config,
        },
    }

    req = urllib.request.Request(
        url,
        data=json.dumps(payload).encode("utf-8"),
        headers={
            "Content-Type": "application/json",
            "x-goog-api-key": api_key,
        },
        method="POST",
    )

    with urllib.request.urlopen(req, timeout=120) as resp:
        data = json.loads(resp.read().decode("utf-8"))

    candidates = data.get("candidates") or []
    if not candidates:
        raise RuntimeError(f"Gemini TTS returned no candidates: {data}")

    parts = candidates[0].get("content", {}).get("parts") or []
    inline = None
    for part in parts:
        if "inlineData" in part and part["inlineData"].get("data"):
            inline = part["inlineData"]
            break
    if not inline:
        raise RuntimeError("Gemini TTS response contained no inlineData audio")

    raw_bytes = base64.b64decode(inline["data"])
    mime = (inline.get("mimeType") or "").lower()

    if "wav" in mime or raw_bytes[:4] == b"RIFF":
        out_wav.write_bytes(raw_bytes)
    else:
        # Gemini returns 16-bit signed little-endian mono PCM at 24000 Hz.
        rate_match = re.search(r"rate=(\d+)", mime)
        sample_rate = int(rate_match.group(1)) if rate_match else 24000
        with wave.open(str(out_wav), "wb") as wf:
            wf.setnchannels(1)
            wf.setsampwidth(2)
            wf.setframerate(sample_rate)
            wf.writeframes(raw_bytes)


def synthesize_with_gemini_podcast(
    turns: list[tuple[str, str]],
    is_dialogue: bool,
    output_mp3: Path,
    api_key: str,
) -> tuple[str, str]:
    """
    Synthesizes studio-grade podcast audio via Gemini Flash TTS.
    Returns (engine_name, voice_label).
    """
    chunks = _chunk_turns_for_gemini(turns, is_dialogue)
    last_error: Exception | None = None

    for model in dict.fromkeys(GEMINI_TTS_MODELS):
        with tempfile.TemporaryDirectory(prefix="mentoria_gemini_") as tmp_dir:
            tmp_path = Path(tmp_dir)
            wav_files: list[Path] = []
            try:
                for idx, chunk in enumerate(chunks):
                    wav_file = tmp_path / f"chunk_{idx:03d}.wav"
                    _call_gemini_tts_chunk(api_key, model, chunk, is_dialogue, wav_file)
                    wav_files.append(wav_file)

                concat_and_normalize_to_mp3(wav_files, output_mp3, pause_ms=140)
                voice_label = (
                    f"Podcast Clara ({HOST_CLARA_GEMINI_VOICE}) & Lucas ({HOST_LUCAS_GEMINI_VOICE})"
                    if is_dialogue
                    else f"Podcast Clara ({HOST_CLARA_GEMINI_VOICE})"
                )
                return f"gemini-tts:{model}", voice_label
            except Exception as exc:
                last_error = exc
                print(f"[INFO] Gemini TTS model '{model}' unavailable ({exc}); trying fallback...", flush=True)

    raise RuntimeError(f"All Gemini TTS models failed: {last_error}")


async def _edge_synth_one(text: str, voice: str, out_file: Path, rate: str = "+4%", pitch: str = "+0Hz") -> None:
    try:
        comm = edge_tts.Communicate(text=text, voice=voice, rate=rate, pitch=pitch)
        await comm.save(str(out_file))
    except Exception:
        # Fallback if a multilingual voice is temporarily unavailable on edge servers.
        comm = edge_tts.Communicate(text=text, voice=LEGACY_FALLBACK_VOICE, rate=rate)
        await comm.save(str(out_file))


async def _synthesize_edge_segments(
    turns: list[tuple[str, str]],
    is_dialogue: bool,
    subject_id: str,
    tmp_path: Path,
    voice_override: str | None,
) -> tuple[list[Path], str]:
    segment_files: list[Path] = []
    if is_dialogue:
        sem = asyncio.Semaphore(3)

        async def _worker(idx: int, speaker: str, body: str) -> Path:
            out_f = tmp_path / f"turn_{idx:03d}.mp3"
            if speaker == "Lucas":
                voice, rate, pitch = HOST_LUCAS_EDGE_VOICE, "+5%", "-2Hz"
            else:
                voice, rate, pitch = HOST_CLARA_EDGE_VOICE, "+4%", "+0Hz"
            async with sem:
                await _edge_synth_one(body, voice, out_f, rate=rate, pitch=pitch)
            return out_f

        tasks = [_worker(i, spk, body) for i, (spk, body) in enumerate(turns)]
        segment_files = list(await asyncio.gather(*tasks))
        return segment_files, "Podcast Clara (Thalita) & Lucas (Antonio)"

    voice = pick_single_edge_voice(subject_id, voice_override)
    full_text = "\n\n".join(body for _, body in turns)
    out_f = tmp_path / "mono_000.mp3"
    await _edge_synth_one(full_text, voice, out_f, rate="+4%", pitch="+0Hz")
    return [out_f], voice


def concat_and_normalize_to_mp3(input_files: list[Path], output_mp3: Path, pause_ms: int = 170) -> None:
    """
    Stitches audio segments with subtle natural breath pauses and normalizes
    loudness to broadcast podcast standards (-16 LUFS) using ffmpeg.
    """
    if not shutil.which("ffmpeg"):
        if len(input_files) == 1 and input_files[0].suffix.lower() == ".mp3":
            shutil.copy2(input_files[0], output_mp3)
            return
        raise RuntimeError("ffmpeg is required to assemble podcast audio segments.")

    with tempfile.TemporaryDirectory(prefix="mentoria_mix_") as mix_dir:
        mix_path = Path(mix_dir)
        silence_wav = mix_path / "pause.wav"
        pause_sec = max(0.05, pause_ms / 1000.0)
        subprocess.run(
            [
                "ffmpeg", "-y", "-f", "lavfi",
                "-i", "anullsrc=r=24000:cl=mono",
                "-t", f"{pause_sec:.3f}",
                "-c:a", "pcm_s16le",
                str(silence_wav),
            ],
            check=True,
            stdout=subprocess.DEVNULL,
            stderr=subprocess.DEVNULL,
        )

        # Decode each turn to uniform 24kHz mono WAV to guarantee seamless concat without pops.
        normalized_wavs: list[Path] = []
        for idx, src in enumerate(input_files):
            dst_wav = mix_path / f"seg_{idx:03d}.wav"
            subprocess.run(
                [
                    "ffmpeg", "-y", "-i", str(src),
                    "-ar", "24000", "-ac", "1", "-c:a", "pcm_s16le",
                    str(dst_wav),
                ],
                check=True,
                stdout=subprocess.DEVNULL,
                stderr=subprocess.DEVNULL,
            )
            normalized_wavs.append(dst_wav)

        concat_list = mix_path / "concat.txt"
        lines: list[str] = []
        for i, wav_f in enumerate(normalized_wavs):
            lines.append(f"file '{wav_f.as_posix()}'")
            if i < len(normalized_wavs) - 1:
                lines.append(f"file '{silence_wav.as_posix()}'")
        concat_list.write_text("\n".join(lines) + "\n", encoding="utf-8")

        subprocess.run(
            [
                "ffmpeg", "-y", "-f", "concat", "-safe", "0",
                "-i", str(concat_list),
                "-af", "loudnorm=I=-16:TP=-1.5:LRA=11",
                "-ar", "24000", "-ac", "1", "-b:a", "64k",
                str(output_mp3),
            ],
            check=True,
            stdout=subprocess.DEVNULL,
            stderr=subprocess.DEVNULL,
        )


def synthesize_with_edge_podcast(
    turns: list[tuple[str, str]],
    is_dialogue: bool,
    subject_id: str,
    output_mp3: Path,
    voice_override: str | None = None,
) -> tuple[str, str]:
    with tempfile.TemporaryDirectory(prefix="mentoria_edge_") as tmp_dir:
        tmp_path = Path(tmp_dir)
        segments, voice_label = asyncio.run(
            _synthesize_edge_segments(turns, is_dialogue, subject_id, tmp_path, voice_override)
        )
        concat_and_normalize_to_mp3(segments, output_mp3, pause_ms=170)
        engine = "edge-podcast-2host" if is_dialogue else "edge-podcast-solo"
        return engine, voice_label


def probe_mp3_duration_seconds(mp3_path: Path, fallback_word_count: int) -> int:
    if shutil.which("ffprobe"):
        proc = subprocess.run(
            [
                "ffprobe", "-v", "error",
                "-show_entries", "format=duration",
                "-of", "default=noprint_wrappers=1:nokey=1",
                str(mp3_path),
            ],
            capture_output=True,
            text=True,
        )
        if proc.returncode == 0:
            try:
                return max(15, round(float(proc.stdout.strip())))
            except ValueError:
                pass
    size_bytes = mp3_path.stat().st_size
    if size_bytes > 0:
        return max(15, round(size_bytes / 8000.0))
    return max(15, round(fallback_word_count / 2.6))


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
                    "--notes", "Automated audio storage for MentorIA humanized podcast lessons.",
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

    turns, is_dialogue = parse_podcast_turns(voice_path.read_text(encoding="utf-8"))
    if not turns:
        return None

    lesson_id = meta["id"]
    safe_id = re.sub(r"[^a-zA-Z0-9._-]", "_", lesson_id)
    out_mp3 = Path("/tmp") / f"{safe_id}.mp3"
    word_count = sum(len(re.findall(r"\S+", body)) for _, body in turns)

    gemini_key = os.environ.get("GEMINI_API_KEY", "").strip()
    engine = ""
    voice_label = ""

    try:
        if gemini_key:
            try:
                engine, voice_label = synthesize_with_gemini_podcast(turns, is_dialogue, out_mp3, gemini_key)
            except Exception as exc:
                print(
                    f"[INFO] Falling back to edge-tts podcast mixer for {lesson_id}: {exc}",
                    flush=True,
                )
                engine, voice_label = synthesize_with_edge_podcast(
                    turns, is_dialogue, subject_id, out_mp3, voice_override
                )
        else:
            engine, voice_label = synthesize_with_edge_podcast(
                turns, is_dialogue, subject_id, out_mp3, voice_override
            )

        duration_sec = probe_mp3_duration_seconds(out_mp3, word_count)
        audio_url = upload_asset(repo, tag, out_mp3)
        size_bytes = out_mp3.stat().st_size
    finally:
        out_mp3.unlink(missing_ok=True)

    meta["audioUrl"] = audio_url
    meta["audioDurationSeconds"] = duration_sec
    meta["voice"] = voice_label
    meta["audioEngine"] = engine
    meta_path.write_text(json.dumps(meta, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")

    return {
        "lessonId": lesson_id,
        "engine": engine,
        "voice": voice_label,
        "audioUrl": audio_url,
        "audioDurationSeconds": duration_sec,
        "audioBytes": size_bytes,
    }


def main() -> int:
    parser = argparse.ArgumentParser(description="Synthesize and publish MentorIA hybrid podcast audio.")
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
    mode = "Hybrid (Gemini TTS -> edge-tts Podcast fallback)" if os.environ.get("GEMINI_API_KEY", "").strip() else "edge-tts Podcast 2-Host"
    print(f"Audio engine mode: {mode} | Media release tag: {active_tag}", flush=True)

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
                                f"Published podcast audio for {res['lessonId']} "
                                f"[{res['engine']}] ({res['voice']}, {res['audioDurationSeconds']}s)",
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
