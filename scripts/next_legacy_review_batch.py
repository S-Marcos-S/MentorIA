#!/usr/bin/env python3
"""
Selects the next batch of existing (legacy) MentorIA lessons that still need
editorial text revision, strict question/answer-key verification, humanized
2-host Podcast scripts, verified YouTube videos, and didactic images.

Lessons are considered reviewed once meta.json has `"reviewVersion": 1` (or
higher) AND passes baseline quality checks.
"""

from __future__ import annotations

import argparse
import json
import re
import sys
from pathlib import Path

CATEGORY_PRIORITY = {
    "ENEM": 1,
    "Concursos": 2,
    "Vestibular": 3,
    "Idiomas": 4,
    "Tecnologia": 5,
    "Geral": 6,
}

PODCAST_SPEAKER_RE = re.compile(r"^(?:\*\*)?(Clara|Lucas)(?:\*\*)?\s*:", re.IGNORECASE | re.MULTILINE)


def assess_lesson(subject_id: str, subject_meta: dict, lesson_dir: Path) -> dict | None:
    meta_path = lesson_dir / "meta.json"
    if not meta_path.is_file():
        return None
    try:
        meta = json.loads(meta_path.read_text(encoding="utf-8"))
    except Exception:
        return None

    review_version = int(meta.get("reviewVersion") or 0)
    lesson_md = lesson_dir / "lesson.md"
    voice_md = lesson_dir / "voice.md"
    videos_json = lesson_dir / "videos.json"
    flashcards_json = lesson_dir / "flashcards.json"
    questions_json = lesson_dir / "questions.json"
    mindmap_json = lesson_dir / "mindmap.json"
    images_dir = lesson_dir / "images"

    md_text = lesson_md.read_text(encoding="utf-8", errors="ignore") if lesson_md.is_file() else ""
    word_count = len(md_text.split())
    is_legacy_dump = (
        "os pontos centrais são apresentados em perguntas e respostas" in md_text.lower()
        or "flashcards cobertos:" in md_text.lower()
        or word_count < 800
    )

    has_podcast = False
    if voice_md.is_file():
        has_podcast = bool(PODCAST_SPEAKER_RE.search(voice_md.read_text(encoding="utf-8", errors="ignore")))

    def _safe_json(path: Path):
        if not path.is_file():
            return None
        try:
            return json.loads(path.read_text(encoding="utf-8"))
        except Exception:
            return None

    questions = _safe_json(questions_json) or []
    flashcards = _safe_json(flashcards_json) or []
    videos = _safe_json(videos_json) or []
    mindmap = _safe_json(mindmap_json) or {}
    image_count = len([p for p in images_dir.iterdir() if p.is_file()]) if images_dir.is_dir() else 0

    question_issues = 0
    for q in questions:
        opts = q.get("options") or []
        ans = q.get("answerIndex")
        expl = (q.get("explanation") or "").strip()
        if len(opts) < 4 or not isinstance(ans, int) or ans < 0 or ans >= len(opts) or len(expl) < 25:
            question_issues += 1

    issues: list[str] = []
    if is_legacy_dump:
        issues.append("rewrite_editorial_text")
    if len(questions) < 10 or question_issues > 0 or review_version < 1:
        issues.append("audit_and_expand_questions")
    if not has_podcast or not meta.get("audioUrl"):
        issues.append("add_podcast_audio")
    if len(videos) < 2:
        issues.append("add_verified_videos")
    if image_count == 0:
        issues.append("evaluate_or_add_images")
    if len(mindmap.get("branches", [])) < 4:
        issues.append("enrich_mindmap")

    # Already created under the new ENEM curriculum standard or explicitly marked reviewed
    is_new_curriculum_complete = (
        bool(meta.get("curriculumTopicId"))
        and not is_legacy_dump
        and has_podcast
        and len(videos) >= 2
        and len(questions) >= 10
        and question_issues == 0
    )
    needs_review = (review_version < 1) and (not is_new_curriculum_complete)

    category = subject_meta.get("category", "Geral")
    return {
        "needsReview": needs_review,
        "priority": CATEGORY_PRIORITY.get(category, 99),
        "subjectOrder": int(subject_meta.get("order", 999)),
        "lessonOrder": int(meta.get("order", 999)),
        "subjectId": subject_id,
        "subjectName": subject_meta.get("name", subject_id),
        "category": category,
        "lessonId": meta.get("id", lesson_dir.name),
        "title": meta.get("title", lesson_dir.name),
        "dir": str(lesson_dir.as_posix()),
        "wordCount": word_count,
        "flashcardCount": len(flashcards),
        "questionCount": len(questions),
        "questionStructuralIssues": question_issues,
        "videoCount": len(videos),
        "imageCount": image_count,
        "hasPodcast": has_podcast,
        "reviewVersion": review_version,
        "issues": issues,
    }


def main() -> int:
    parser = argparse.ArgumentParser(description="Fetch next existing lessons needing gradual revision and quiz verification.")
    parser.add_argument("--count", type=int, default=3, help="Number of existing lessons to return.")
    parser.add_argument("--stats", action="store_true", help="Print overall review progress stats only.")
    parser.add_argument("--exclude-dirs", nargs="*", default=[], help="Lesson directories to skip (avoiding subagent collisions).")
    args = parser.parse_args()

    subjects_root = Path("content/subjects")
    if not subjects_root.is_dir():
        print("ERROR: content/subjects directory not found.", file=sys.stderr)
        return 1

    exclude_set = {Path(d).as_posix().rstrip("/") for d in args.exclude_dirs}
    all_lessons: list[dict] = []

    for subj_dir in sorted(p for p in subjects_root.iterdir() if p.is_dir()):
        subj_meta_path = subj_dir / "subject.json"
        subj_meta = {}
        if subj_meta_path.is_file():
            try:
                subj_meta = json.loads(subj_meta_path.read_text(encoding="utf-8"))
            except Exception:
                subj_meta = {}

        lessons_dir = subj_dir / "lessons"
        if not lessons_dir.is_dir():
            continue
        for ldir in sorted(p for p in lessons_dir.iterdir() if p.is_dir()):
            info = assess_lesson(subj_dir.name, subj_meta, ldir)
            if info:
                all_lessons.append(info)

    pending = [
        item for item in all_lessons
        if item["needsReview"] and item["dir"].rstrip("/") not in exclude_set
    ]
    pending.sort(key=lambda x: (x["priority"], x["subjectOrder"], x["subjectId"], x["lessonOrder"], x["lessonId"]))

    reviewed_count = sum(1 for x in all_lessons if not x["needsReview"])
    total_count = len(all_lessons)

    if args.stats:
        by_cat: dict[str, dict[str, int]] = {}
        for x in all_lessons:
            c = x["category"]
            by_cat.setdefault(c, {"total": 0, "pending": 0, "reviewed": 0})
            by_cat[c]["total"] += 1
            if x["needsReview"]:
                by_cat[c]["pending"] += 1
            else:
                by_cat[c]["reviewed"] += 1
        print(json.dumps({
            "totalLessonsInCatalog": total_count,
            "reviewedLessons": reviewed_count,
            "pendingLegacyReview": len(pending),
            "byCategory": by_cat,
        }, ensure_ascii=False, indent=2))
        return 0

    batch = pending[: max(0, args.count)]
    print(json.dumps({
        "done": len(batch) == 0,
        "count": len(batch),
        "totalLessonsInCatalog": total_count,
        "reviewedLessons": reviewed_count,
        "pendingLegacyReview": len(pending),
        "items": batch,
    }, ensure_ascii=False, indent=2))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
