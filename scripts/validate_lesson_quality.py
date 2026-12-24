#!/usr/bin/env python3
"""
Validates MentorIA lesson directories for structural integrity and quiz accuracy
guards before committing:
  - Valid JSON across meta.json, mindmap.json, flashcards.json, questions.json, videos.json
  - Every question has >= 4 non-empty unique options, valid answerIndex in range,
    and a substantive explanation (>= 30 chars)
  - voice.md contains a valid 2-host Podcast dialogue (Clara & Lucas)
  - All embedded image paths in lesson.md exist on disk
"""

from __future__ import annotations

import argparse
import json
import re
import sys
from pathlib import Path

IMG_REF_RE = re.compile(r"!\[[^\]]*\]\((images/[^)]+)\)")
SPEAKER_RE = re.compile(r"^(?:\*\*)?(Clara|Lucas)(?:\*\*)?\s*:\s*\S+", re.IGNORECASE | re.MULTILINE)


def validate_lesson(lesson_dir: Path) -> list[str]:
    errors: list[str] = []
    if not lesson_dir.is_dir():
        return [f"Directory not found: {lesson_dir}"]

    # 1. meta.json
    meta_path = lesson_dir / "meta.json"
    if not meta_path.is_file():
        errors.append("Missing meta.json")
    else:
        try:
            meta = json.loads(meta_path.read_text(encoding="utf-8"))
            if not meta.get("id") or not meta.get("title"):
                errors.append("meta.json missing required 'id' or 'title'")
        except Exception as exc:
            errors.append(f"Invalid meta.json: {exc}")

    # 2. lesson.md and embedded images
    lesson_md = lesson_dir / "lesson.md"
    if not lesson_md.is_file():
        errors.append("Missing lesson.md")
    else:
        md_text = lesson_md.read_text(encoding="utf-8")
        if len(md_text.split()) < 800:
            errors.append(f"lesson.md too short ({len(md_text.split())} words; expected >= 800)")
        for rel_img in IMG_REF_RE.findall(md_text):
            if not (lesson_dir / rel_img).is_file():
                errors.append(f"Broken image reference in lesson.md: {rel_img}")

    # 3. voice.md (2-host podcast check)
    voice_md = lesson_dir / "voice.md"
    if not voice_md.is_file():
        errors.append("Missing voice.md")
    else:
        vtxt = voice_md.read_text(encoding="utf-8")
        speakers = {m.group(1).lower() for m in SPEAKER_RE.finditer(vtxt)}
        turns = list(SPEAKER_RE.finditer(vtxt))
        if speakers != {"clara", "lucas"} or len(turns) < 10:
            errors.append(f"voice.md must contain a 2-host Clara & Lucas dialogue (>=10 turns; got {len(turns)})")

    # 4. questions.json strict structural & answerIndex check
    q_path = lesson_dir / "questions.json"
    if not q_path.is_file():
        errors.append("Missing questions.json")
    else:
        try:
            questions = json.loads(q_path.read_text(encoding="utf-8"))
            if not isinstance(questions, list) or len(questions) < 10:
                errors.append(f"questions.json should have >= 10 questions (got {len(questions) if isinstance(questions, list) else 'non-list'})")
            else:
                for idx, q in enumerate(questions):
                    qid = q.get("id", f"#{idx}")
                    qtext = (q.get("question") or "").strip()
                    opts = q.get("options") or []
                    ans = q.get("answerIndex")
                    expl = (q.get("explanation") or "").strip()
                    if len(qtext) < 20:
                        errors.append(f"Question {qid}: stem too short")
                    if not isinstance(opts, list) or len(opts) < 4:
                        errors.append(f"Question {qid}: fewer than 4 options")
                    else:
                        cleaned_opts = [str(o).strip() for o in opts]
                        if any(not o for o in cleaned_opts):
                            errors.append(f"Question {qid}: contains empty option")
                        if len(set(o.lower() for o in cleaned_opts)) != len(cleaned_opts):
                            errors.append(f"Question {qid}: contains duplicate options")
                    if not isinstance(ans, int) or ans < 0 or ans >= len(opts):
                        errors.append(f"Question {qid}: invalid answerIndex={ans} for {len(opts)} options")
                    if len(expl) < 30:
                        errors.append(f"Question {qid}: explanation missing or too brief")
        except Exception as exc:
            errors.append(f"Invalid questions.json: {exc}")

    # 5. mindmap.json, flashcards.json, videos.json
    for fname, min_items in [("mindmap.json", 4), ("flashcards.json", 12), ("videos.json", 2)]:
        fpath = lesson_dir / fname
        if not fpath.is_file():
            errors.append(f"Missing {fname}")
            continue
        try:
            obj = json.loads(fpath.read_text(encoding="utf-8"))
            count = len(obj.get("branches", [])) if isinstance(obj, dict) else len(obj)
            if count < min_items:
                errors.append(f"{fname}: expected >= {min_items} entries (got {count})")
            if fname == "videos.json" and isinstance(obj, list):
                for v in obj:
                    vid = v.get("videoId", "")
                    if not re.match(r"^[A-Za-z0-9_-]{11}$", vid):
                        errors.append(f"videos.json: invalid YouTube videoId '{vid}'")
        except Exception as exc:
            errors.append(f"Invalid {fname}: {exc}")

    return errors


def main() -> int:
    parser = argparse.ArgumentParser(description="Validate lesson quality, podcast script, images, videos, and quiz integrity.")
    parser.add_argument("lesson_dirs", nargs="+", help="One or more lesson directories to validate.")
    args = parser.parse_args()

    failed = 0
    for d in args.lesson_dirs:
        ldir = Path(d)
        errs = validate_lesson(ldir)
        if errs:
            failed += 1
            print(f"[FAIL] {ldir}:")
            for e in errs:
                print(f"  - {e}")
        else:
            print(f"[OK]   {ldir}")

    return 1 if failed else 0


if __name__ == "__main__":
    raise SystemExit(main())
