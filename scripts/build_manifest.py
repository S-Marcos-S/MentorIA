#!/usr/bin/env python3
"""
Builds and validates content/manifest.json from content/subjects/**.
Run this script after adding or updating AI-generated lessons, or let the
update-content-manifest GitHub Actions workflow run it automatically.
"""

from __future__ import annotations

import argparse
import json
import os
import re
import sys
from datetime import datetime, timezone
from pathlib import Path
from typing import Any

AUDIO_EXTENSIONS = (".mp3", ".m4a", ".opus", ".ogg", ".wav")


def estimate_reading_minutes(markdown_text: str) -> int:
    words = len(re.findall(r"\S+", markdown_text))
    return max(2, round(words / 180))


def parse_duration_seconds(voice_md: str) -> int | None:
    match = re.search(r"Dura[çc][ãa]o.*?:\s*(?:(\d+)\s*min)?\s*(?:(\d+)\s*s)?", voice_md, re.IGNORECASE)
    if not match:
        return None
    mins = int(match.group(1) or 0)
    secs = int(match.group(2) or 0)
    total = mins * 60 + secs
    return total if total > 0 else None


def find_audio_file(lesson_dir: Path) -> Path | None:
    for ext in AUDIO_EXTENSIONS:
        candidate = lesson_dir / f"audio{ext}"
        if candidate.is_file():
            return candidate
    for child in sorted(lesson_dir.iterdir()):
        if child.is_file() and child.suffix.lower() in AUDIO_EXTENSIONS:
            return child
    return None


def load_curriculum_topic_titles(content_dir: Path) -> dict[str, str]:
    """Map cronograma topic id -> full topic title, for the Temas view."""
    cronograma_path = content_dir / "curriculum" / "cronograma_enem.json"
    if not cronograma_path.is_file():
        return {}
    try:
        cronograma = json.loads(cronograma_path.read_text(encoding="utf-8"))
    except (OSError, json.JSONDecodeError):
        return {}
    titles: dict[str, str] = {}
    for subject in cronograma.get("subjects", []):
        for topic in subject.get("topics", []):
            topic_id = topic.get("id")
            title = topic.get("title")
            if topic_id and title:
                titles[topic_id] = title
    return titles


def build_manifest(repo_root: Path) -> dict[str, Any]:
    content_dir = repo_root / "content"
    subjects_dir = content_dir / "subjects"
    if not subjects_dir.is_dir():
        raise FileNotFoundError(f"Missing subjects directory: {subjects_dir}")

    curriculum_topic_titles = load_curriculum_topic_titles(content_dir)

    subjects_out: list[dict[str, Any]] = []
    total_lessons = 0
    total_flashcards = 0
    total_questions = 0
    total_mindmaps = 0
    total_voice_lessons = 0

    for subject_dir in sorted(p for p in subjects_dir.iterdir() if p.is_dir()):
        subject_meta_path = subject_dir / "subject.json"
        if not subject_meta_path.is_file():
            print(f"[WARN] Skipping {subject_dir.name}: missing subject.json", file=sys.stderr)
            continue

        subject_meta = json.loads(subject_meta_path.read_text(encoding="utf-8"))
        lessons_dir = subject_dir / "lessons"
        lessons_out: list[dict[str, Any]] = []

        if lessons_dir.is_dir():
            for lesson_dir in sorted(p for p in lessons_dir.iterdir() if p.is_dir()):
                meta_path = lesson_dir / "meta.json"
                if not meta_path.is_file():
                    print(f"[WARN] Skipping {lesson_dir}: missing meta.json", file=sys.stderr)
                    continue

                meta = json.loads(meta_path.read_text(encoding="utf-8"))
                rel_base = lesson_dir.relative_to(repo_root).as_posix()

                text_path = lesson_dir / "lesson.md"
                voice_path = lesson_dir / "voice.md"
                audio_path = find_audio_file(lesson_dir)
                mindmap_path = lesson_dir / "mindmap.json"
                flashcards_path = lesson_dir / "flashcards.json"
                questions_path = lesson_dir / "questions.json"

                total_bytes = meta_path.stat().st_size

                text_file = None
                duration_minutes = meta.get("durationMinutes")
                if text_path.is_file():
                    text_file = f"{rel_base}/lesson.md"
                    total_bytes += text_path.stat().st_size
                    if not duration_minutes:
                        duration_minutes = estimate_reading_minutes(text_path.read_text(encoding="utf-8"))

                voice_file = None
                audio_duration_sec = meta.get("audioDurationSeconds")
                if voice_path.is_file():
                    voice_file = f"{rel_base}/voice.md"
                    total_bytes += voice_path.stat().st_size
                    if not audio_duration_sec:
                        audio_duration_sec = parse_duration_seconds(voice_path.read_text(encoding="utf-8"))

                audio_file = None
                audio_url = meta.get("audioUrl")
                if audio_path is not None:
                    audio_file = f"{rel_base}/{audio_path.name}"
                    total_bytes += audio_path.stat().st_size

                has_voice = bool(voice_file or audio_file or audio_url)
                if has_voice:
                    total_voice_lessons += 1

                mindmap_file = None
                mindmap_branches = 0
                if mindmap_path.is_file():
                    mm_data = json.loads(mindmap_path.read_text(encoding="utf-8"))
                    mindmap_file = f"{rel_base}/mindmap.json"
                    mindmap_branches = len(mm_data.get("branches", []))
                    total_bytes += mindmap_path.stat().st_size
                    total_mindmaps += 1

                flashcards_file = None
                flashcard_count = 0
                if flashcards_path.is_file():
                    fc_data = json.loads(flashcards_path.read_text(encoding="utf-8"))
                    cards = fc_data if isinstance(fc_data, list) else fc_data.get("cards", [])
                    flashcard_count = len(cards)
                    if flashcard_count > 0:
                        flashcards_file = f"{rel_base}/flashcards.json"
                        total_bytes += flashcards_path.stat().st_size
                        total_flashcards += flashcard_count

                questions_file = None
                question_count = 0
                if questions_path.is_file():
                    q_data = json.loads(questions_path.read_text(encoding="utf-8"))
                    qs = q_data if isinstance(q_data, list) else q_data.get("questions", [])
                    question_count = len(qs)
                    if question_count > 0:
                        questions_file = f"{rel_base}/questions.json"
                        total_bytes += questions_path.stat().st_size
                        total_questions += question_count

                image_files: list[str] = []
                images_dir = lesson_dir / "images"
                if images_dir.is_dir():
                    for img in sorted(images_dir.iterdir()):
                        if img.is_file() and img.suffix.lower() in (".png", ".jpg", ".jpeg", ".webp", ".svg"):
                            image_files.append(f"{rel_base}/images/{img.name}")
                            total_bytes += img.stat().st_size

                timings_path = lesson_dir / "timings.json"
                timings_file = None
                if timings_path.is_file():
                    timings_file = f"{rel_base}/timings.json"
                    total_bytes += timings_path.stat().st_size

                interactive_path = lesson_dir / "interactive.json"
                interactive_file = None
                if interactive_path.is_file():
                    interactive_file = f"{rel_base}/interactive.json"
                    total_bytes += interactive_path.stat().st_size

                videos_path = lesson_dir / "videos.json"
                videos_file = None
                video_count = 0
                if videos_path.is_file():
                    v_data = json.loads(videos_path.read_text(encoding="utf-8"))
                    vids = v_data if isinstance(v_data, list) else v_data.get("videos", [])
                    video_count = len(vids)
                    if video_count > 0:
                        videos_file = f"{rel_base}/videos.json"
                        total_bytes += videos_path.stat().st_size

                curriculum_topic_id = meta.get("curriculumTopicId") or meta.get("topicId")

                lesson_entry = {
                    "id": meta["id"],
                    "subjectId": subject_meta["id"],
                    "title": meta["title"],
                    "summary": meta.get("summary", ""),
                    "order": meta.get("order", 999),
                    "curriculumTopicId": curriculum_topic_id,
                    "curriculumTopicTitle": (
                        curriculum_topic_titles.get(curriculum_topic_id)
                        if curriculum_topic_id
                        else None
                    ),
                    "durationMinutes": duration_minutes or 5,
                    "audioDurationSeconds": audio_duration_sec,
                    "tags": meta.get("tags", []),
                    "textFile": text_file,
                    "voiceFile": voice_file,
                    "timingsFile": timings_file,
                    "audioFile": audio_file,
                    "audioUrl": audio_url,
                    "mindMapFile": mindmap_file,
                    "flashcardsFile": flashcards_file,
                    "questionsFile": questions_file,
                    "videosFile": videos_file,
                    "interactiveFile": interactive_file,
                    "imageFiles": image_files,
                    "mindMapBranchCount": mindmap_branches,
                    "flashcardCount": flashcard_count,
                    "questionCount": question_count,
                    "videoCount": video_count,
                    "totalBytes": total_bytes,
                }
                lessons_out.append(lesson_entry)

        lessons_out.sort(key=lambda item: (item["order"], item["title"].lower()))
        total_lessons += len(lessons_out)

        subject_flashcards = sum(l["flashcardCount"] for l in lessons_out)
        subject_questions = sum(l["questionCount"] for l in lessons_out)
        subject_voices = sum(1 for l in lessons_out if l["voiceFile"] or l["audioFile"] or l["audioUrl"])

        subjects_out.append({
            "id": subject_meta["id"],
            "name": subject_meta["name"],
            "category": subject_meta.get("category", "Geral"),
            "accentColor": subject_meta.get("accentColor", "#5C7CFA"),
            "order": subject_meta.get("order", 999),
            "lessonCount": len(lessons_out),
            "flashcardCount": subject_flashcards,
            "questionCount": subject_questions,
            "voiceLessonCount": subject_voices,
            "lessons": lessons_out,
        })

    subjects_out.sort(key=lambda item: (item["order"], item["name"].lower()))
    total_videos = sum(l["videoCount"] for s in subjects_out for l in s["lessons"])

    return {
        "schemaVersion": 1,
        "generatedAt": datetime.now(timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ"),
        "stats": {
            "subjectCount": len(subjects_out),
            "lessonCount": total_lessons,
            "flashcardCount": total_flashcards,
            "questionCount": total_questions,
            "mindMapCount": total_mindmaps,
            "voiceLessonCount": total_voice_lessons,
            "videoCount": total_videos,
        },
        "subjects": subjects_out,
    }


def main() -> int:
    parser = argparse.ArgumentParser(description="Build content/manifest.json for MentorIA.")
    parser.add_argument("--repo-root", default=".", help="Path to repository root.")
    parser.add_argument("--sync-assets", action="store_true", help="Also copy manifest to app/src/main/assets/seed_manifest.json.")
    args = parser.parse_args()

    repo_root = Path(args.repo_root).resolve()
    manifest = build_manifest(repo_root)

    manifest_path = repo_root / "content" / "manifest.json"
    manifest_json = json.dumps(manifest, ensure_ascii=False, separators=(",", ":"))
    manifest_path.write_text(manifest_json + "\n", encoding="utf-8")

    if args.sync_assets:
        assets_dir = repo_root / "app" / "src" / "main" / "assets"
        assets_dir.mkdir(parents=True, exist_ok=True)
        (assets_dir / "seed_manifest.json").write_text(manifest_json + "\n", encoding="utf-8")

    stats = manifest["stats"]
    print(
        f"Manifest generated: {stats['subjectCount']} subjects, "
        f"{stats['lessonCount']} lessons, {stats['flashcardCount']} flashcards, "
        f"{stats['questionCount']} questions, {stats['mindMapCount']} mind maps, "
        f"{stats['voiceLessonCount']} voice lessons ({manifest_path.stat().st_size / 1024:.1f} KB)."
    )
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
