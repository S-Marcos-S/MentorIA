#!/usr/bin/env python3
"""
Scans all MentorIA lesson markdown texts (lesson.md), extracts bold concept terms,
matches them against existing lessons in content/manifest.json (by title, tags,
and summary), and generates:
  1. content/concept_wiki_index.json (offline lookup map for instant navigation)
  2. app/src/main/assets/seed_concept_wiki_index.json (bundled with Android app)
  3. content/curriculum/concept_backlog.json (backlog of terms pending dedicated lessons)
"""

from __future__ import annotations

import json
import re
import shutil
import sys
import unicodedata
from collections import Counter
from pathlib import Path

STOPWORDS = {
    "que", "não", "sim", "zero", "um", "uma", "dois", "duas", "três", "quatro",
    "v ou f?", "verdadeiro", "falso", "falso.", "verdadeiro.", "clara:", "lucas:",
    "atenção", "nota", "exemplo", "diferentes", "iguais", "número", "total",
    "maior", "menor", "alta", "baixa", "positivo", "negativo", "inicial", "final",
}

BOLD_RE = re.compile(r'\*\*([^*]+)\*\*')


def normalize(text: str) -> str:
    text = text.strip()
    for prefix in ["o ", "a ", "os ", "as ", "um ", "uma ", "uns ", "umas ", "de ", "do ", "da "]:
        if text.lower().startswith(prefix):
            text = text[len(prefix):].strip()
    nfd = unicodedata.normalize("NFD", text)
    clean = "".join(c for c in nfd if unicodedata.category(c) != "Mn").lower()
    return re.sub(r"[^a-z0-9\s-]", " ", clean).strip()


def score_match(norm_term: str, norm_title: str, tags: list[str], summary: str) -> int:
    score = 0
    if norm_title == norm_term:
        return 100
    if norm_title.startswith(norm_term) or norm_title.endswith(norm_term):
        return 85
    if norm_term in norm_title:
        return 70
    if len(norm_title) >= 4 and norm_title in norm_term:
        return 60

    for tag in tags:
        norm_tag = normalize(tag)
        if norm_tag == norm_term:
            return 80
        if norm_term in norm_tag:
            score = max(score, 50)

    term_tokens = set(t for t in norm_term.split() if len(t) >= 3)
    title_tokens = set(t for t in norm_title.split() if len(t) >= 3)
    overlap = term_tokens & title_tokens
    if overlap:
        score = max(score, 35 + len(overlap) * 15)

    if score == 0 and summary:
        norm_summary = normalize(summary)
        if norm_term in norm_summary:
            score = 25

    return score


def main() -> int:
    repo_root = Path(__file__).resolve().parent.parent
    manifest_path = repo_root / "content" / "manifest.json"
    if not manifest_path.is_file():
        print("ERROR: content/manifest.json not found.", file=sys.stderr)
        return 1

    manifest = json.loads(manifest_path.read_text(encoding="utf-8"))
    lessons_catalog = []
    for sub in manifest.get("subjects", []):
        for l in sub.get("lessons", []):
            norm_t = normalize(l.get("title", ""))
            lessons_catalog.append({
                "subjectId": sub["id"],
                "subjectName": sub["name"],
                "accentColor": sub.get("accentColor", "#5C7CFA"),
                "lessonId": l["id"],
                "title": l["title"],
                "normTitle": norm_t,
                "summary": l.get("summary", ""),
                "tags": l.get("tags", []),
                "durationMinutes": l.get("durationMinutes", 10),
            })

    # Scan all lesson.md files for bold terms
    term_counts = Counter()
    term_sources = {}
    for md_path in repo_root.glob("content/subjects/*/lessons/*/lesson.md"):
        txt = md_path.read_text(encoding="utf-8")
        rel = str(md_path.relative_to(repo_root))
        for match in BOLD_RE.findall(txt):
            clean = match.strip().rstrip(".,;:!?")
            if 3 <= len(clean) <= 45 and clean.lower() not in STOPWORDS and not clean.isdigit():
                term_counts[clean] += 1
                term_sources.setdefault(clean, []).append(rel)

    matched_index = {}
    pending_backlog = []

    for term, count in term_counts.most_common():
        norm_t = normalize(term)
        if len(norm_t) < 3 or norm_t in STOPWORDS:
            continue

        best = None
        best_s = 0
        for entry in lessons_catalog:
            s = score_match(norm_t, entry["normTitle"], entry["tags"], entry["summary"])
            if s > best_s:
                best_s = s
                best = entry

        if best and best_s >= 25:
            matched_index[norm_t] = {
                "term": term,
                "subjectId": best["subjectId"],
                "subjectName": best["subjectName"],
                "accentColor": best["accentColor"],
                "lessonId": best["lessonId"],
                "lessonTitle": best["title"],
                "lessonSummary": best["summary"],
                "durationMinutes": best["durationMinutes"],
                "score": best_s,
                "mentionCount": count,
            }
        else:
            pending_backlog.append({
                "term": term,
                "normalized": norm_t,
                "mentionCount": count,
                "sourceLessons": term_sources.get(term, [])[:3],
            })

    # Save content/concept_wiki_index.json
    out_index_path = repo_root / "content" / "concept_wiki_index.json"
    out_index_path.write_text(json.dumps(matched_index, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    print(f"Generated {out_index_path} with {len(matched_index)} mapped concepts.")

    # Copy to app/src/main/assets/seed_concept_wiki_index.json
    assets_dir = repo_root / "app" / "src" / "main" / "assets"
    if assets_dir.is_dir():
        assets_dest = assets_dir / "seed_concept_wiki_index.json"
        shutil.copyfile(out_index_path, assets_dest)
        print(f"Synced to bundled asset: {assets_dest}")

    # Save pending backlog
    backlog_path = repo_root / "content" / "curriculum" / "concept_backlog.json"
    backlog_path.parent.mkdir(parents=True, exist_ok=True)
    backlog_path.write_text(json.dumps({
        "totalMappedConcepts": len(matched_index),
        "totalPendingConcepts": len(pending_backlog),
        "topPendingTerms": pending_backlog[:100],
    }, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    print(f"Saved backlog to {backlog_path} with {len(pending_backlog)} candidate terms.")

    return 0


if __name__ == "__main__":
    raise SystemExit(main())
