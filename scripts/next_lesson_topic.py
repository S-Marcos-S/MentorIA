#!/usr/bin/env python3
"""
Reads content/curriculum/progress.json and inspects the entire existing lesson
catalog under content/subjects/ BEFORE recommending new lessons.

For each upcoming curriculum item, detects whether an existing lesson already
covers the topic (e.g., legacy imported lessons with rich flashcards that lack
deep editorial prose, 2-host podcast audio, images, verified videos, or ENEM
questions). Emits an explicit `action`:
  - "upgrade_existing": enrich/complement the existing lesson in-place while
    preserving its existing flashcards and metadata (NO duplicates!).
  - "create_new": create a new lesson inside the unified target subject folder.
"""

from __future__ import annotations

import argparse
import json
import re
import sys
import unicodedata
from pathlib import Path

PART_LABELS = {
    1: ("Básico", "Fundamentos e Conceitos Essenciais"),
    2: ("Intermediário", "Aprofundamento e Aplicações"),
    3: ("Avançado", "Nível Avançado, Conexões e Pegadinhas ENEM"),
}

# Maps ENEM curriculum subject IDs to (unified_target_subject_id, compatible_existing_subject_ids)
SUBJECT_COMPATIBILITY: dict[str, tuple[str, list[str]]] = {
    "enem-biologia-1": ("enem-biologia", ["enem-biologia", "enem-biologia-1", "vestibular-ciencias-da-natureza"]),
    "enem-biologia-2": ("enem-biologia", ["enem-biologia", "enem-biologia-2", "vestibular-ciencias-da-natureza"]),
    "enem-fisica-1": ("enem-fisica", ["enem-fisica", "enem-fisica-1", "vestibular-ciencias-da-natureza"]),
    "enem-fisica-2": ("enem-fisica", ["enem-fisica", "enem-fisica-2", "vestibular-ciencias-da-natureza"]),
    "enem-quimica-1": ("enem-quimica", ["enem-quimica", "enem-quimica-1", "vestibular-ciencias-da-natureza"]),
    "enem-quimica-2": ("enem-quimica", ["enem-quimica", "enem-quimica-2", "vestibular-ciencias-da-natureza"]),
    "enem-matematica-1": ("enem-matematica", ["enem-matematica", "enem-matematica-1", "vestibular-matematica"]),
    "enem-matematica-2": ("enem-matematica", ["enem-matematica", "enem-matematica-2", "vestibular-matematica"]),
    "enem-matematica-3": ("enem-matematica", ["enem-matematica", "enem-matematica-3", "vestibular-matematica"]),
    "enem-filosofia": ("enem-filosofia-e-sociologia", ["enem-filosofia-e-sociologia", "enem-filosofia", "vestibular-ciencias-humanas"]),
    "enem-sociologia": ("enem-filosofia-e-sociologia", ["enem-filosofia-e-sociologia", "enem-sociologia", "vestibular-ciencias-humanas"]),
    "enem-geografia-1": ("enem-geografia", ["enem-geografia", "enem-geografia-1", "vestibular-ciencias-humanas"]),
    "enem-geografia-2": ("enem-geografia", ["enem-geografia", "enem-geografia-2", "vestibular-ciencias-humanas"]),
    "enem-historia-geral": ("enem-historia", ["enem-historia", "enem-historia-geral", "vestibular-ciencias-humanas"]),
    "enem-historia-brasil": ("enem-historia", ["enem-historia", "enem-historia-brasil", "vestibular-ciencias-humanas"]),
    "enem-historia-arte": ("enem-historia", ["enem-historia", "enem-historia-arte", "vestibular-ciencias-humanas"]),
    "enem-gramatica": ("portugues-gramatica", ["portugues-gramatica", "enem-linguagens", "enem-gramatica", "vestibular-linguagens"]),
    "enem-literatura": ("enem-linguagens", ["enem-linguagens", "enem-literatura", "vestibular-linguagens"]),
    "enem-interpretacao-producao-textual": ("enem-linguagens", ["enem-linguagens", "enem-interpretacao-producao-textual", "vestibular-linguagens"]),
    "enem-tic-educacao-fisica": ("enem-linguagens", ["enem-linguagens", "enem-tic-educacao-fisica", "vestibular-linguagens"]),
    "enem-ingles": ("ingles", ["ingles", "ingles-falsos-cognatos", "enem-ingles"]),
    "enem-espanhol": ("enem-espanhol", ["enem-espanhol"]),
}

STOPWORDS = {
    "de", "da", "do", "das", "dos", "e", "a", "o", "as", "os", "em", "na", "no",
    "nas", "nos", "para", "por", "com", "sem", "um", "uma", "sobre", "entre",
    "introducao", "estudo", "conceitos", "nocoes", "parte", "basico", "avancado",
    "intermediario", "enem", "geral", "principais", "tipos", "revisao", "aula",
    "ciclo", "sistema", "sistemas", "estrutura", "estruturas", "teoria", "teorias",
    "processo", "processos", "funcao", "funcoes", "aspectos", "etica", "proprio",
    "i", "ii", "iii", "iv", "v", "1", "2", "3",
}

SYNONYM_MAP = {
    "carboidratos": "glicidios",
    "carboidrato": "glicidios",
    "glicidio": "glicidios",
    "acucares": "glicidios",
    "lipideos": "lipidios",
    "lipideo": "lipidios",
    "lipidio": "lipidios",
    "gorduras": "lipidios",
    "vitaminas": "vitamina",
    "proteinas": "proteina",
    "enzimas": "enzima",
    "acidos": "acido",
    "nucleicos": "nucleico",
    "celulas": "celula",
    "citologia": "celula",
    "organelas": "organela",
    "mitose": "ciclo celular",
    "meiose": "ciclo celular",
    "minerais": "mineral",
    "sais": "sal",
    "ecossistemas": "ecologia",
    "cadeias": "cadeia",
    "alimentares": "alimentar",
    "genetica": "genetica",
    "evolucao": "evolucao",
    "histologia": "tecido",
    "tecidos": "tecido",
    "sistemas": "sistema",
    "respiracao": "respiratorio",
    "circulacao": "circulatorio",
    "digestao": "digestorio",
    "excrecao": "urinario",
}


def normalize_text(text: str) -> str:
    s = unicodedata.normalize("NFKD", text).encode("ascii", "ignore").decode("ascii").lower()
    s = re.sub(r"^\d+(?:\.\d+)?\s*[-–—]\s*", "", s)
    s = re.sub(r"[^a-z0-9\s]", " ", s)
    return re.sub(r"\s+", " ", s).strip()


def tokenize(text: str) -> set[str]:
    raw_tokens = normalize_text(text).split()
    tokens: set[str] = set()
    for tok in raw_tokens:
        if len(tok) <= 1 or tok in STOPWORDS or tok.isdigit():
            continue
        mapped = SYNONYM_MAP.get(tok, tok)
        for part in mapped.split():
            if len(part) > 1 and part not in STOPWORDS:
                tokens.add(part)
                # Lightweight Portuguese plural stem
                if len(part) >= 5 and part.endswith("s") and not part.endswith("ss"):
                    tokens.add(part[:-1])
    return tokens


def inspect_lesson_dir(subject_id: str, lesson_dir: Path) -> dict | None:
    meta_path = lesson_dir / "meta.json"
    if not meta_path.is_file():
        return None
    try:
        meta = json.loads(meta_path.read_text(encoding="utf-8"))
    except Exception:
        return None

    lesson_md = lesson_dir / "lesson.md"
    voice_md = lesson_dir / "voice.md"
    videos_json = lesson_dir / "videos.json"
    mindmap_json = lesson_dir / "mindmap.json"
    flashcards_json = lesson_dir / "flashcards.json"
    questions_json = lesson_dir / "questions.json"
    images_dir = lesson_dir / "images"

    md_text = lesson_md.read_text(encoding="utf-8", errors="ignore") if lesson_md.is_file() else ""
    is_legacy_dump = (
        "os pontos centrais são apresentados em perguntas e respostas" in md_text.lower()
        or "flashcards cobertos:" in md_text.lower()
        or len(md_text.split()) < 700
    )

    has_podcast_voice = False
    if voice_md.is_file():
        vtxt = voice_md.read_text(encoding="utf-8", errors="ignore")
        has_podcast_voice = bool(re.search(r"^(?:\*\*)?(Clara|Lucas)(?:\*\*)?\s*:", vtxt, re.IGNORECASE | re.MULTILINE))

    has_audio_url = bool(meta.get("audioUrl"))
    image_count = len([p for p in images_dir.iterdir() if p.is_file()]) if images_dir.is_dir() else 0

    def _json_len(path: Path) -> int:
        if not path.is_file():
            return 0
        try:
            obj = json.loads(path.read_text(encoding="utf-8"))
            if isinstance(obj, list):
                return len(obj)
            if isinstance(obj, dict):
                return len(obj.get("branches", []))
        except Exception:
            return 0
        return 0

    video_count = _json_len(videos_json)
    flashcard_count = _json_len(flashcards_json)
    question_count = _json_len(questions_json)
    mindmap_branches = _json_len(mindmap_json)

    missing_resources: list[str] = []
    if is_legacy_dump:
        missing_resources.append("editorial_lesson_md")
    if not has_podcast_voice or not has_audio_url:
        missing_resources.append("podcast_audio")
    if image_count == 0:
        missing_resources.append("images")
    if video_count == 0:
        missing_resources.append("videos")
    if mindmap_branches < 4:
        missing_resources.append("mindmap")
    if flashcard_count < 16:
        missing_resources.append("flashcards")
    if question_count < 10:
        missing_resources.append("questions")

    title = meta.get("title", lesson_dir.name)
    summary = meta.get("summary", "")
    title_tokens = tokenize(title)
    summary_tokens = tokenize(f"{title} {summary}")

    return {
        "subjectId": subject_id,
        "lessonId": meta.get("id", lesson_dir.name),
        "title": title,
        "dir": str(lesson_dir.as_posix()),
        "titleTokens": title_tokens,
        "summaryTokens": summary_tokens,
        "wordCount": len(md_text.split()),
        "isLegacyDump": is_legacy_dump,
        "hasPodcastVoice": has_podcast_voice,
        "hasAudioUrl": has_audio_url,
        "imageCount": image_count,
        "videoCount": video_count,
        "flashcardCount": flashcard_count,
        "questionCount": question_count,
        "mindmapBranches": mindmap_branches,
        "missingResources": missing_resources,
    }


def load_catalog_index(subjects_root: Path) -> dict[str, list[dict]]:
    by_subject: dict[str, list[dict]] = {}
    if not subjects_root.is_dir():
        return by_subject
    for subj_dir in sorted(p for p in subjects_root.iterdir() if p.is_dir()):
        lessons_dir = subj_dir / "lessons"
        if not lessons_dir.is_dir():
            continue
        entries = []
        for ldir in sorted(p for p in lessons_dir.iterdir() if p.is_dir()):
            info = inspect_lesson_dir(subj_dir.name, ldir)
            if info:
                entries.append(info)
        by_subject[subj_dir.name] = entries
    return by_subject


def find_best_existing_matches(
    curriculum_subject_id: str,
    topic_title: str,
    catalog_by_subject: dict[str, list[dict]],
    exclude_ids: set[str],
) -> list[dict]:
    _, compat_subjects = SUBJECT_COMPATIBILITY.get(
        curriculum_subject_id,
        (curriculum_subject_id, [curriculum_subject_id]),
    )
    topic_tokens = tokenize(topic_title)
    if not topic_tokens:
        return []

    scored: list[tuple[float, dict]] = []
    for sid in compat_subjects:
        for entry in catalog_by_subject.get(sid, []):
            if entry["lessonId"] in exclude_ids:
                continue
            title_overlap = topic_tokens & entry["titleTokens"]
            if not title_overlap:
                continue
            # Coverage of topic keywords in existing lesson title + bonus for primary subject match
            topic_cov = len(title_overlap) / max(1, len(topic_tokens))
            lesson_cov = len(title_overlap) / max(1, len(entry["titleTokens"]))
            score = (0.65 * topic_cov) + (0.35 * lesson_cov)
            if sid == compat_subjects[0]:
                score += 0.12
            if score >= 0.35 or len(title_overlap) >= 2:
                scored.append((round(score, 3), entry))

    scored.sort(key=lambda pair: (-pair[0], pair[1]["subjectId"], pair[1]["title"]))
    matches = []
    for sc, entry in scored[:3]:
        matches.append({
            "matchScore": sc,
            "subjectId": entry["subjectId"],
            "lessonId": entry["lessonId"],
            "title": entry["title"],
            "dir": entry["dir"],
            "isLegacyDump": entry["isLegacyDump"],
            "flashcardCount": entry["flashcardCount"],
            "questionCount": entry["questionCount"],
            "videoCount": entry["videoCount"],
            "imageCount": entry["imageCount"],
            "hasPodcastVoice": entry["hasPodcastVoice"],
            "missingResources": entry["missingResources"],
        })
    return matches


def main() -> int:
    parser = argparse.ArgumentParser(
        description="Fetch next pending lesson part(s) with automatic existing-lesson overlap detection."
    )
    parser.add_argument("--count", type=int, default=1, help="Number of upcoming lesson parts to return.")
    parser.add_argument("--audit-overlaps", action="store_true", help="Print summary of curriculum topics matching existing lessons.")
    args = parser.parse_args()

    progress_path = Path("content/curriculum/progress.json")
    if not progress_path.is_file():
        print("ERROR: content/curriculum/progress.json not found.", file=sys.stderr)
        return 1

    data = json.loads(progress_path.read_text(encoding="utf-8"))
    catalog_by_subject = load_catalog_index(Path("content/subjects"))

    if args.audit_overlaps:
        matched_topics = 0
        upgradeable_topics = 0
        sample = []
        for item in data.get("queue", []):
            matches = find_best_existing_matches(
                item["subjectId"],
                item["topicTitle"],
                catalog_by_subject,
                set(item.get("generatedLessonIds", [])),
            )
            if matches:
                matched_topics += 1
                best = matches[0]
                if best["missingResources"]:
                    upgradeable_topics += 1
                if len(sample) < 20:
                    sample.append({
                        "curriculum": f"{item['subjectName']} · {item['topicTitle']}",
                        "existing": f"{best['subjectId']}/{best['title']}",
                        "score": best["matchScore"],
                        "flashcards": best["flashcardCount"],
                        "missing": best["missingResources"],
                    })
        print(json.dumps({
            "totalTopics": len(data.get("queue", [])),
            "topicsMatchingExistingLessons": matched_topics,
            "topicsNeedingUpgradeInPlace": upgradeable_topics,
            "sampleMatches": sample,
        }, ensure_ascii=False, indent=2))
        return 0

    upcoming = []
    for item in data.get("queue", []):
        if len(upcoming) >= args.count:
            break
        completed = int(item.get("completedParts", 0))
        planned = int(item.get("plannedParts", 3))
        if item.get("status") == "completed" or completed >= planned:
            continue

        unified_subject_id, _ = SUBJECT_COMPATIBILITY.get(
            item["subjectId"],
            (item["subjectId"], [item["subjectId"]]),
        )
        existing_matches = find_best_existing_matches(
            item["subjectId"],
            item["topicTitle"],
            catalog_by_subject,
            set(item.get("generatedLessonIds", [])),
        )
        primary_existing = existing_matches[0] if existing_matches else None

        for next_part in range(completed + 1, planned + 1):
            if len(upcoming) >= args.count:
                break
            level, focus = PART_LABELS.get(next_part, ("Avançado", f"Parte {next_part}"))

            if primary_existing and primary_existing["missingResources"] and next_part == 1:
                action = "upgrade_existing"
            elif primary_existing and not primary_existing["missingResources"] and next_part == 1:
                action = "verify_or_complement_existing"
            else:
                action = "create_new"

            upcoming.append({
                "queueOrder": item["queueOrder"],
                "subjectId": item["subjectId"],
                "unifiedSubjectId": unified_subject_id,
                "subjectName": item["subjectName"],
                "category": item["category"],
                "accentColor": item["accentColor"],
                "topicId": item["topicId"],
                "topicOrder": item["topicOrder"],
                "topicTitle": item["topicTitle"],
                "partNumber": next_part,
                "plannedParts": planned,
                "level": level,
                "partFocus": focus,
                "needsVisualDiagrams": item.get("needsVisualDiagrams", False),
                "alreadyGeneratedIds": item.get("generatedLessonIds", []),
                "action": action,
                "existingMatches": existing_matches,
            })

    if not upcoming:
        print(json.dumps({"done": True, "items": [], "message": "All curriculum topics completed!"}, ensure_ascii=False))
        return 0

    if args.count == 1:
        result = {
            "done": False,
            **upcoming[0],
            "totalTopics": data.get("totalTopics", 0),
            "completedTopics": data.get("completedTopics", 0),
            "totalGeneratedLessons": data.get("totalGeneratedLessons", 0),
        }
    else:
        result = {
            "done": False,
            "count": len(upcoming),
            "totalTopics": data.get("totalTopics", 0),
            "completedTopics": data.get("completedTopics", 0),
            "totalGeneratedLessons": data.get("totalGeneratedLessons", 0),
            "items": upcoming,
        }

    print(json.dumps(result, ensure_ascii=False, indent=2))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
