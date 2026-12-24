#!/usr/bin/env python3
"""
Extracts the complete ENEM study schedule from the uploaded PDF into structured
project memory files:
- content/curriculum/cronograma_enem.json (full structured syllabus, movies, essay themes)
- content/curriculum/progress.json (automated lesson generation queue & completion tracker)
- docs/CURRICULUM_ENEM.md (human-readable reference)
"""

from __future__ import annotations

import json
import re
import unicodedata
from datetime import datetime, timezone
from pathlib import Path
from typing import Any

from pypdf import PdfReader

PDF_PATH = Path("/home/antigravity/upload/7fb412b0-28f7-4a41-835e-929b17c2e80b/Cronograma_de_Estudos_ENEM_-_Felipe_Araujo-yuioq9.pdf")
REPO_ROOT = Path("/home/antigravity/S-Marcos-S/MentorIA")

KNOWN_SUBJECTS = [
    ("Biologia 1", "enem-biologia-1", "ENEM", "#0CA678"),
    ("Biologia 2", "enem-biologia-2", "ENEM", "#2B8A3E"),
    ("Física 1", "enem-fisica-1", "ENEM", "#3B5BDB"),
    ("Física 2", "enem-fisica-2", "ENEM", "#4C6EF5"),
    ("Química 1", "enem-quimica-1", "ENEM", "#7048E8"),
    ("Química 2", "enem-quimica-2", "ENEM", "#9C36B5"),
    ("Matemática 1", "enem-matematica-1", "ENEM", "#1971C2"),
    ("Matemática 2", "enem-matematica-2", "ENEM", "#1098AD"),
    ("Matemática 3", "enem-matematica-3", "ENEM", "#0C8599"),
    ("Filosofia", "enem-filosofia", "ENEM", "#E8590C"),
    ("Sociologia", "enem-sociologia", "ENEM", "#D9480F"),
    ("Geografia 1 (Geografia Física)", "enem-geografia-1", "ENEM", "#2F9E44"),
    ("Geografia 2 (Geografia Humana e Geopolítica)", "enem-geografia-2", "ENEM", "#099268"),
    ("História Geral", "enem-historia-geral", "ENEM", "#C92A2A"),
    ("História do Brasil", "enem-historia-brasil", "ENEM", "#A61E4D"),
    ("História da Arte", "enem-historia-arte", "ENEM", "#D6336C"),
    ("Literatura", "enem-literatura", "ENEM", "#862E9C"),
    ("Inglês", "enem-ingles", "Idiomas", "#1C7ED6"),
    ("Espanhol", "enem-espanhol", "Idiomas", "#E67700"),
    ("Tecnologia da Informação e Comunicação / Ed. Física", "enem-tic-ed-fisica", "ENEM", "#0B7285"),
    ("Gramática", "enem-gramatica", "ENEM", "#5F3DC4"),
    ("Interpretação e Produção Textual", "enem-interpretacao-redacao", "ENEM", "#364FC7"),
]

SUBJECT_BY_HEADER = {name: (slug, cat, color) for name, slug, cat, color in KNOWN_SUBJECTS}


def slugify(text: str) -> str:
    norm = unicodedata.normalize("NFKD", text).encode("ascii", "ignore").decode("ascii")
    norm = re.sub(r"[^a-zA-Z0-9]+", "-", norm.lower()).strip("-")
    return norm[:60] or "tema"


def is_noise_line(line: str) -> bool:
    if not line:
        return True
    noise_prefixes = (
        "Cronograma de Estudos ENEM",
        "PLANEJAMENTO DE ESTUDOS",
        "Cronograma de Estudos —",
        "Este cronograma pertence",
        "Tópico Aula/Leit.",
        "Tema de Redação I II",
        "Título Avaliação",
        "DOM SEG TER",
        "Metas da Semana",
        "Cronograma Semanal",
        "Folha de Redação",
        "Nome completo:",
        "Número do CPF:",
    )
    if any(line.startswith(p) for p in noise_prefixes):
        return True
    if re.match(r"^Page \d+ of \d+$", line):
        return True
    return False


def parse_pdf() -> dict[str, Any]:
    reader = PdfReader(str(PDF_PATH))
    movies: list[str] = []
    subjects: list[dict[str, Any]] = []
    essay_themes: list[str] = []

    mode = "intro"
    current_subject: dict[str, Any] | None = None
    pending_line: str | None = None

    def flush_pending():
        nonlocal pending_line
        if not pending_line:
            return
        text = re.sub(r"\s+", " ", pending_line).strip()
        pending_line = None
        if not text:
            return
        if mode == "movies":
            clean = text.replace("☆", "").strip()
            if clean:
                movies.append(clean)
        elif mode == "subject" and current_subject is not None:
            current_subject["topics"].append(text)
        elif mode == "essays":
            essay_themes.append(text)

    for page_idx, page in enumerate(reader.pages):
        raw_text = page.extract_text() or ""
        lines = [ln.strip() for ln in raw_text.splitlines()]
        for line in lines:
            if not line or is_noise_line(line):
                continue

            if line.startswith("Filmes para Assistir"):
                flush_pending()
                mode = "movies"
                continue

            if line.startswith("Temas para Produção Textual"):
                flush_pending()
                mode = "essays"
                continue

            if line.startswith("Folha de Redação") or (page_idx >= 34 and re.match(r"^\d+\.", line)):
                flush_pending()
                mode = "done"
                continue

            if mode == "done":
                continue

            if line in SUBJECT_BY_HEADER:
                flush_pending()
                slug, cat, color = SUBJECT_BY_HEADER[line]
                current_subject = {
                    "id": slug,
                    "name": line,
                    "category": cat,
                    "accentColor": color,
                    "topics": [],
                }
                subjects.append(current_subject)
                mode = "subject"
                continue

            if mode == "intro":
                continue

            if mode == "movies":
                clean = line.replace("☆", "").strip()
                if clean:
                    movies.append(clean)
                continue

            # Join wrapped continuation lines (lowercase start, known wrap tokens, or trailing preposition/conjunction word)
            last_word = pending_line.split()[-1] if pending_line else ""
            if pending_line is not None and (
                line[0].islower()
                or line in ("Oxidativa", "Ecológico", "NORDESTE", "NORTE", "CENTRO-OESTE", "SUDESTE", "SUL", "Chibata", "Moraes", "Gestação", "Delimitação", "Radioatividade", "Genética")
                or last_word in ("e", "de", "do", "da", "das", "dos", "a", "à", "no", "na", "para", "ou", "com", "em", "–", "-", "(Sugere-se")
            ):
                pending_line = f"{pending_line} {line}"
            else:
                flush_pending()
                pending_line = line

        flush_pending()

    # Assign stable structured topic IDs and recommended lesson depth (basic -> advanced split)
    structured_subjects = []
    queue_items = []
    global_order = 1

    for s_idx, subj in enumerate(subjects, start=1):
        structured_topics = []
        for t_idx, topic_title in enumerate(subj["topics"], start=1):
            tid = f"{subj['id']}-{t_idx:02d}-{slugify(topic_title)[:32]}"
            needs_visuals = any(
                k in subj["id"] for k in ("biologia", "fisica", "quimica", "matematica", "geografia", "arte")
            )
            # Determine default multi-part depth: core STEM & major ENEM topics split into 3 progressive parts;
            # lighter or already-split topics (ending in 1/2) split into 2 progressive parts.
            already_numbered = bool(re.search(r"\b[123I]+\s*$", topic_title))
            parts = 2 if already_numbered else 3

            structured_topics.append({
                "id": tid,
                "order": t_idx,
                "title": topic_title,
                "plannedParts": parts,
                "needsVisualDiagrams": needs_visuals,
            })
            queue_items.append({
                "queueOrder": global_order,
                "subjectId": subj["id"],
                "subjectName": subj["name"],
                "category": subj["category"],
                "accentColor": subj["accentColor"],
                "topicId": tid,
                "topicOrder": t_idx,
                "topicTitle": topic_title,
                "plannedParts": parts,
                "completedParts": 0,
                "needsVisualDiagrams": needs_visuals,
                "status": "pending",
                "generatedLessonIds": [],
            })
            global_order += 1

        structured_subjects.append({
            "id": subj["id"],
            "order": s_idx,
            "name": subj["name"],
            "category": subj["category"],
            "accentColor": subj["accentColor"],
            "topicCount": len(structured_topics),
            "topics": structured_topics,
        })

    return {
        "source": "Cronograma de Estudos ENEM — Felipe Araujo",
        "extractedAt": datetime.now(timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ"),
        "stats": {
            "subjectCount": len(structured_subjects),
            "topicCount": len(queue_items),
            "plannedLessonParts": sum(q["plannedParts"] for q in queue_items),
            "essayThemeCount": len(essay_themes),
            "movieCount": len(movies),
        },
        "movies": movies,
        "subjects": structured_subjects,
        "essayThemes": essay_themes,
        "_queue": queue_items,
    }


def main() -> int:
    data = parse_pdf()
    queue_items = data.pop("_queue")

    curriculum_dir = REPO_ROOT / "content" / "curriculum"
    curriculum_dir.mkdir(parents=True, exist_ok=True)

    (curriculum_dir / "cronograma_enem.json").write_text(
        json.dumps(data, ensure_ascii=False, indent=2) + "\n",
        encoding="utf-8",
    )

    progress_data = {
        "schemaVersion": 1,
        "updatedAt": data["extractedAt"],
        "totalTopics": len(queue_items),
        "completedTopics": 0,
        "totalGeneratedLessons": 0,
        "queue": queue_items,
    }
    (curriculum_dir / "progress.json").write_text(
        json.dumps(progress_data, ensure_ascii=False, indent=2) + "\n",
        encoding="utf-8",
    )

    # Generate concise human-readable docs/CURRICULUM_ENEM.md
    md_lines = [
        "# Cronograma Oficial ENEM — Memória do Projeto MentorIA",
        "",
        f"Fonte: **{data['source']}**",
        "",
        f"- **Matérias:** {data['stats']['subjectCount']}",
        f"- **Tópicos mapeados:** {data['stats']['topicCount']}",
        f"- **Aulas planejadas (divisão progressiva Básico → Avançado):** {data['stats']['plannedLessonParts']}",
        f"- **Temas de Redação (Competências I a V):** {data['stats']['essayThemeCount']}",
        f"- **Filmes de Repertório:** {data['stats']['movieCount']}",
        "",
        "## Matérias e Quantidade de Tópicos",
        "",
        "| # | Matéria | Slug | Tópicos |",
        "|---:|---|---|---:|",
    ]
    for s in data["subjects"]:
        md_lines.append(f"| {s['order']} | {s['name']} | `{s['id']}` | {s['topicCount']} |")

    md_lines.extend([
        "",
        "## Arquivos de Controle",
        "- `content/curriculum/cronograma_enem.json`: catálogo completo de matérias, tópicos, temas de redação e filmes.",
        "- `content/curriculum/progress.json`: fila de geração automática em segundo plano, indicando quantas partes de cada tópico já foram publicadas.",
    ])

    docs_dir = REPO_ROOT / "docs"
    docs_dir.mkdir(parents=True, exist_ok=True)
    (docs_dir / "CURRICULUM_ENEM.md").write_text("\n".join(md_lines) + "\n", encoding="utf-8")

    print(json.dumps(data["stats"], ensure_ascii=False, indent=2))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
