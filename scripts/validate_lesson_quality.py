#!/usr/bin/env python3
"""
Validates MentorIA lesson directories for structural integrity and quiz accuracy
guards before committing:
  - Valid JSON across meta.json, mindmap.json, flashcards.json, questions.json, videos.json
  - Every question has >= 4 non-empty unique options, valid answerIndex in range,
    and a substantive explanation (>= 30 chars)
  - interactive.json, when present, is valid and its markers match
    lesson.md (docs/INTERACTIVE_LESSON_BLOCKS.md); legacy lessons pass
  - voice.md is single-voice narration: no "podcast", no speaker names
    (Clara/Lucas) anywhere; meta.voice likewise
  - All embedded image paths in lesson.md exist on disk, and the lesson
    has at least one diagram image referenced (image published = ready)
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
        img_refs = IMG_REF_RE.findall(md_text)
        if not img_refs:
            errors.append("lesson.md has no diagram image reference (images/...): lesson is not ready without a published image")
        for rel_img in img_refs:
            if not (lesson_dir / rel_img).is_file():
                errors.append(f"Broken image reference in lesson.md: {rel_img}")
        errors.extend(_latex_errors(md_text, "lesson.md"))

    # 3. voice.md (single-voice narration; never a podcast, no speaker names)
    voice_md = lesson_dir / "voice.md"
    if not voice_md.is_file():
        errors.append("Missing voice.md")
    else:
        vtxt = voice_md.read_text(encoding="utf-8")
        # Lessons whose subject matter is the podcast genre / a work titled
        # with a speaker name are exempt from the wording check.
        topic_exempt = lesson_dir.name in {
            "generos-02-p1-generos-digitais-fundamentos",
            "generos-02-p2-generos-digitais-aprofundamento",
            "tipo-11-p1-tipologia-textual-fundamentos",
            "gen2-10-p1-genero-textual-ii-fundamentos",
            "fl-1g3ox4l-pre-modernismo-vanguardas",
        }
        if "podcast" in vtxt.lower() and not topic_exempt:
            errors.append("voice.md must not mention podcast: it is a single-voice narrated lesson")
        if (SPEAKER_RE.search(vtxt) or "clara" in vtxt.lower() or "lucas" in vtxt.lower()) and not topic_exempt:
            errors.append("voice.md must not name speakers (Clara/Lucas): single-voice narration only")
        body = vtxt.split("## Roteiro", 1)[-1]
        paragraphs = [p for p in body.split("\n\n") if len(p.split()) >= 5]
        if len(paragraphs) < 10:
            errors.append(f"voice.md needs >=10 narration paragraphs (got {len(paragraphs)})")
    meta_path = lesson_dir / "meta.json"
    if meta_path.is_file():
        try:
            voice_label = str(json.loads(meta_path.read_text(encoding="utf-8")).get("voice") or "")
            if "podcast" in voice_label.lower() or "clara" in voice_label.lower() or "lucas" in voice_label.lower():
                errors.append(f"meta.voice must not mention podcast/speakers (got {voice_label!r})")
        except Exception:
            pass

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


    # 6. interactive.json (optional for legacy lessons; required by the
    # generation rules for new lessons, validated whenever present)
    int_path = lesson_dir / "interactive.json"
    markers = re.findall(r"^\[\[interactive:([\w-]+)\]\]\s*$", md_text, re.MULTILINE) if lesson_md.is_file() else []
    if int_path.is_file():
        try:
            data = json.loads(int_path.read_text(encoding="utf-8"))
            blocks = data.get("blocks", [])
            ids = [b.get("id") for b in blocks]
            if len(ids) != len(set(ids)):
                errors.append("interactive.json: duplicate block ids")
            if set(ids) != set(markers):
                errors.append(f"interactive markers {markers} do not match blocks {ids}")
            for b in blocks:
                t = b.get("type")
                if t == "quick_question":
                    opts = b.get("options", [])
                    if len(opts) < 3 or not isinstance(b.get("answerIndex"), int) or not (0 <= b["answerIndex"] < len(opts)):
                        errors.append(f"interactive {b.get('id')}: invalid quick_question options/answerIndex")
                elif t == "match_terms":
                    if not (4 <= len(b.get("pairs", [])) <= 6):
                        errors.append(f"interactive {b.get('id')}: match_terms needs 4-6 pairs")
                elif t == "true_false":
                    if not (3 <= len(b.get("statements", [])) <= 5):
                        errors.append(f"interactive {b.get('id')}: true_false needs 3-5 statements")
                else:
                    errors.append(f"interactive {b.get('id')}: unknown type {t!r}")
            _walk_strings(blocks, "interactive.json", errors)
        except Exception as exc:
            errors.append(f"Invalid interactive.json: {exc}")
    elif markers:
        errors.append("lesson.md has interactive markers but no interactive.json")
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
