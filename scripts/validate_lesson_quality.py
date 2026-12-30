#!/usr/bin/env python3
"""
Validates MentorIA lesson directories for structural integrity and quiz accuracy
guards before committing:
  - Valid JSON across meta.json, mindmap.json, flashcards.json, questions.json, videos.json
  - Every question has >= 4 non-empty unique options, valid answerIndex in range,
    and a substantive explanation (>= 30 chars)
  - voice.md contains a valid 2-host Podcast dialogue (Clara & Lucas)
  - All embedded image paths in lesson.md exist on disk
  - LaTeX formulas ($...$ inline, $$...$$ display) are well-formed in
    lesson.md, flashcards, questions and mind map: delimiters closed,
    braces balanced. Prices such as R$ 100,00 are not math and pass.
"""

from __future__ import annotations

import argparse
import json
import re
import sys
from pathlib import Path

IMG_REF_RE = re.compile(r"!\[[^\]]*\]\((images/[^)]+)\)")
SPEAKER_RE = re.compile(r"^(?:\*\*)?(Clara|Lucas)(?:\*\*)?\s*:\s*\S+", re.IGNORECASE | re.MULTILINE)


def _latex_errors(text: str, label: str) -> list[str]:
    """Checks $...$ / $$...$$ delimiters and brace balance in one string.

    Mirrors the app renderer: a $ glued to a preceding letter/digit (R$)
    or escaped (backslash-$) is a price/literal, never a formula delimiter.
    """
    errors: list[str] = []
    i = 0
    n = len(text)
    while i < n:
        if text[i] == "\\" and i + 1 < n and text[i + 1] == "$":
            i += 2
            continue
        if text[i] != "$" or (i > 0 and text[i - 1].isalnum()):
            i += 1
            continue
        if text.startswith("$$", i):
            close = text.find("$$", i + 2)
            if close < 0:
                errors.append(f"{label}: unclosed display LaTeX ($$ without closing $$)")
                break
            formula = text[i + 2:close]
            if not formula.strip():
                errors.append(f"{label}: empty display LaTeX ($$$$)")
            errors.extend(_brace_errors(formula, label))
            i = close + 2
            continue
        # Inline formula: closing $ must be on the same line.
        if i + 1 >= n or text[i + 1] in " \n$":
            i += 1
            continue
        close = -1
        j = i + 1
        while j < n and text[j] != "\n":
            if text[j] == "$":
                close = j
                break
            j += 1
        if close < 0:
            errors.append(
                f"{label}: unclosed inline LaTeX near {text[i:i + 40]!r} "
                "(escape prices as R$ or \\$)"
            )
            break
        formula = text[i + 1:close]
        if formula.endswith(" "):
            # Price-like pair ("$5 and $10"): the app renders both signs
            # literally, so the pair is not math here either.
            i = close + 1
            continue
        errors.extend(_brace_errors(formula, label))
        i = close + 1
    return errors


def _brace_errors(formula: str, label: str) -> list[str]:
    depth = 0
    i = 0
    while i < len(formula):
        c = formula[i]
        if c == "\\":
            i += 2
            continue
        if c == "{":
            depth += 1
        elif c == "}":
            depth -= 1
            if depth < 0:
                return [f"{label}: unbalanced braces in LaTeX {formula[:60]!r}"]
        i += 1
    if depth != 0:
        return [f"{label}: unbalanced braces in LaTeX {formula[:60]!r}"]
    return []


def _walk_strings(obj, label: str, errors: list[str]) -> None:
    """Runs the LaTeX check over every student-facing string in a JSON tree."""
    skip_keys = {"id", "image", "imageBack", "videoId", "audioUrl", "url"}
    if isinstance(obj, str):
        errors.extend(_latex_errors(obj, label))
    elif isinstance(obj, list):
        for item in obj:
            _walk_strings(item, label, errors)
    elif isinstance(obj, dict):
        for key, value in obj.items():
            if key not in skip_keys:
                _walk_strings(value, label, errors)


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
        errors.extend(_latex_errors(md_text, "lesson.md"))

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
            _walk_strings(questions, "questions.json", errors)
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
            if fname in ("mindmap.json", "flashcards.json"):
                _walk_strings(obj, fname, errors)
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
