#!/usr/bin/env python3
"""
Migrates existing lessons, mind maps, voice scripts, flashcards, and commented
questions from Estudos-para-concursos into MentorIA's modular content/ structure.
"""

from __future__ import annotations

import json
import re
import shutil
import unicodedata
from pathlib import Path
from typing import Any

SRC_ROOT = Path("/tmp/estudos-src/conteudo")
DST_ROOT = Path("/home/antigravity/S-Marcos-S/MentorIA/content")

CATEGORY_COLORS = {
    "ENEM": ["#3B5BDB", "#0CA678", "#E8590C", "#7048E8", "#1098AD", "#D6336C", "#F08C00", "#5C7CFA"],
    "Concursos": ["#4C6EF5", "#0F766E", "#9C36B5", "#2B8A3E", "#C92A2A", "#D9480F"],
    "Vestibular": ["#5F3DC4", "#1C7ED6", "#087F5B", "#E67700", "#A61E4D"],
    "Idiomas": ["#1971C2", "#0B7285"],
    "Tecnologia": ["#2F9E44", "#364FC7", "#5C7CFA"],
    "Geral": ["#495057", "#5C7CFA"],
}


def slugify(text: str) -> str:
    norm = unicodedata.normalize("NFKD", text).encode("ascii", "ignore").decode("ascii")
    norm = re.sub(r"[^a-zA-Z0-9]+", "-", norm.lower()).strip("-")
    return norm or "item"


def normalize_key(text: str) -> str:
    norm = unicodedata.normalize("NFKD", text).encode("ascii", "ignore").decode("ascii")
    norm = re.sub(r"[^a-z0-9]+", " ", norm.lower()).strip()
    return norm


def infer_category_and_display(group_name: str, folder_slug: str) -> tuple[str, str]:
    if "·" in group_name:
        prefix, rest = [part.strip() for part in group_name.split("·", 1)]
        p_low = prefix.lower()
        if "enem" in p_low:
            return ("ENEM", rest)
        if "vestibular" in p_low:
            return ("Vestibular", rest)
        if "portugu" in p_low:
            return ("Concursos", f"Português · {rest}")
        if "ingl" in p_low:
            return ("Idiomas", f"Inglês · {rest}")
        if "outros" in p_low:
            if any(k in rest.lower() for k in ("sql", "cyber", "acronym")):
                return ("Tecnologia", rest)
            return ("Geral", rest)
        return (prefix, rest)
    if "engenharia" in folder_slug:
        return ("Tecnologia", group_name)
    if "ingles" in folder_slug:
        return ("Idiomas", group_name)
    return ("Concursos", group_name)


def parse_order_from_title(title: str, fallback: int) -> int:
    match = re.match(r"^\s*(\d+)\s*[-–.)]", title)
    if match:
        return int(match.group(1))
    return fallback


def parse_lesson_markdown(raw_md: str) -> tuple[str, list[dict[str, Any]]]:
    """
    Splits an Estudos-para-concursos lesson markdown file into:
    1. Clean written editorial markdown (without the commented questions section)
    2. Structured list of multiple-choice questions parsed from '## Questões comentadas'
    """
    q_split = re.split(r"^##\s+Quest[õo]es\s+comentadas\s*$", raw_md, maxsplit=1, flags=re.MULTILINE | re.IGNORECASE)
    lesson_body = q_split[0].strip()
    if len(q_split) < 2:
        return lesson_body, []

    questions_block = q_split[1].strip()
    questions: list[dict[str, Any]] = []

    chunks = re.split(r"^###\s+Quest[ãa]o\s+\d+\s*$", questions_block, flags=re.MULTILINE | re.IGNORECASE)
    for idx, chunk in enumerate(chunks[1:], start=1):
        lines = [line.rstrip() for line in chunk.strip().splitlines()]
        topic = ""
        stem_lines: list[str] = []
        options: list[str] = []
        answer_letter = ""
        explanation_lines: list[str] = []

        state = "stem"
        for line in lines:
            stripped = line.strip()
            if not stripped:
                continue

            if not topic and not stem_lines and stripped.startswith("*Tema:") and stripped.endswith("*"):
                topic = stripped.strip("*").replace("Tema:", "").strip()
                continue

            opt_match = re.match(r"^[-*]\s*\*\*([A-E])\)\*\*\s*(.+)$", stripped) or re.match(r"^([A-E])\)\s*(.+)$", stripped)
            if opt_match and state in ("stem", "options"):
                state = "options"
                options.append(opt_match.group(2).strip())
                continue

            ans_match = re.match(r"^\*\*Resposta:\s*([A-E])\*\*$", stripped, re.IGNORECASE)
            if ans_match:
                answer_letter = ans_match.group(1).upper()
                state = "explanation"
                continue

            if state == "stem":
                stem_lines.append(stripped)
            elif state == "explanation":
                explanation_lines.append(stripped)

        if stem_lines and len(options) >= 2 and answer_letter:
            answer_index = ord(answer_letter) - ord("A")
            if 0 <= answer_index < len(options):
                questions.append({
                    "id": f"q-{idx}",
                    "topic": topic,
                    "question": " ".join(stem_lines),
                    "options": options,
                    "answerIndex": answer_index,
                    "explanation": " ".join(explanation_lines),
                })

    return lesson_body, questions


def extract_voice_duration_seconds(md_text: str) -> int | None:
    match = re.search(r"Dura[çc][ãa]o.*?:\s*(?:(\d+)\s*min)?\s*(?:(\d+)\s*s)?", md_text, re.IGNORECASE)
    if not match:
        return None
    mins = int(match.group(1) or 0)
    secs = int(match.group(2) or 0)
    total = mins * 60 + secs
    return total if total > 0 else None


def main() -> int:
    subjects_dst = DST_ROOT / "subjects"
    if subjects_dst.exists():
        shutil.rmtree(subjects_dst)
    subjects_dst.mkdir(parents=True, exist_ok=True)

    indice = json.loads((SRC_ROOT / "indice.json").read_text(encoding="utf-8"))

    # Load all imported flashcards grouped by group name -> topic normalized key
    flashcards_by_group: dict[str, list[dict[str, Any]]] = {}
    for entry in indice.get("flashcards_importados_por_grupo", []):
        rel_file = entry["arquivo"].replace("conteudo/", "", 1)
        fc_path = SRC_ROOT / rel_file
        if fc_path.is_file():
            fc_json = json.loads(fc_path.read_text(encoding="utf-8"))
            flashcards_by_group[entry["grupo"]] = fc_json.get("cartoes", [])

    # Map existing voice lessons attached to fl-* ids
    voice_by_fl_id: dict[str, Path] = {}
    standalone_voices: list[dict[str, Any]] = []
    for voice_entry in indice.get("aulas_em_voz", []):
        rel_file = voice_entry["arquivo"].replace("conteudo/", "", 1)
        v_path = SRC_ROOT / rel_file
        if not v_path.is_file():
            continue
        vid = voice_entry["id"]
        if vid.startswith("voz-fl-"):
            fl_id = vid.replace("voz-", "", 1)
            voice_by_fl_id[fl_id] = v_path
        else:
            standalone_voices.append({**voice_entry, "_path": v_path})

    # Group aulas_flashcards by subject folder
    lessons_by_subject: dict[str, dict[str, Any]] = {}
    for lesson in indice.get("aulas_flashcards", []):
        rel_file = lesson["arquivo"].replace("conteudo/", "", 1)
        parts = Path(rel_file).parts
        subject_slug = parts[1] if len(parts) >= 3 else slugify(lesson["grupo"])
        if subject_slug not in lessons_by_subject:
            lessons_by_subject[subject_slug] = {
                "slug": subject_slug,
                "group": lesson["grupo"],
                "lessons": [],
            }
        lessons_by_subject[subject_slug]["lessons"].append({**lesson, "_src": SRC_ROOT / rel_file})

    category_color_idx: dict[str, int] = {}
    subject_order = 1

    # Import all 25 flashcard-based subjects and their 335 lessons
    for subject_slug, s_info in sorted(lessons_by_subject.items()):
        category, display_name = infer_category_and_display(s_info["group"], subject_slug)
        palette = CATEGORY_COLORS.get(category, CATEGORY_COLORS["Geral"])
        c_idx = category_color_idx.get(category, 0)
        accent_color = palette[c_idx % len(palette)]
        category_color_idx[category] = c_idx + 1

        subject_dir = subjects_dst / subject_slug
        lessons_dir = subject_dir / "lessons"
        lessons_dir.mkdir(parents=True, exist_ok=True)

        subject_meta = {
            "id": subject_slug,
            "name": display_name,
            "category": category,
            "accentColor": accent_color,
            "order": subject_order,
        }
        subject_order += 1
        (subject_dir / "subject.json").write_text(
            json.dumps(subject_meta, ensure_ascii=False, indent=2) + "\n",
            encoding="utf-8",
        )

        # Index subject flashcards by normalized topic
        group_cards = flashcards_by_group.get(s_info["group"], [])
        cards_by_topic: dict[str, list[dict[str, Any]]] = {}
        for card in group_cards:
            t_key = normalize_key(card.get("topic") or "")
            cards_by_topic.setdefault(t_key, []).append({
                "id": str(card.get("id", "")),
                "front": (card.get("front") or "").strip(),
                "back": (card.get("back") or "").strip(),
                "image": card.get("image"),
                "imageBack": card.get("image_back"),
                "tags": [t.strip() for t in (card.get("tags") or "").split() if t.strip()],
            })

        matched_topic_keys: set[str] = set()

        for idx, lesson in enumerate(s_info["lessons"], start=1):
            lid = lesson["id"]
            title = lesson["titulo"].strip()
            tema = lesson.get("tema", title).strip()
            lesson_slug = f"{lid}-{slugify(title)[:48]}"
            l_dir = lessons_dir / lesson_slug
            l_dir.mkdir(parents=True, exist_ok=True)

            # 1. Written lesson + extracted commented questions
            raw_md = lesson["_src"].read_text(encoding="utf-8")
            clean_md, questions = parse_lesson_markdown(raw_md)
            (l_dir / "lesson.md").write_text(clean_md + "\n", encoding="utf-8")

            if questions:
                (l_dir / "questions.json").write_text(
                    json.dumps(questions, ensure_ascii=False, indent=2) + "\n",
                    encoding="utf-8",
                )

            # 2. Mind map
            mm_src = SRC_ROOT / "mapas-mentais" / f"{lid}.json"
            if mm_src.is_file():
                mm_data = json.loads(mm_src.read_text(encoding="utf-8"))
                (l_dir / "mindmap.json").write_text(
                    json.dumps(mm_data, ensure_ascii=False, indent=2) + "\n",
                    encoding="utf-8",
                )

            # 3. Topic-matched flashcards
            t_key = normalize_key(tema)
            lesson_cards = cards_by_topic.get(t_key, [])
            if lesson_cards:
                matched_topic_keys.add(t_key)
                (l_dir / "flashcards.json").write_text(
                    json.dumps(lesson_cards, ensure_ascii=False, separators=(",", ":")) + "\n",
                    encoding="utf-8",
                )

            # 4. Attached voice script if available
            voice_duration = None
            if lid in voice_by_fl_id:
                v_text = voice_by_fl_id[lid].read_text(encoding="utf-8")
                (l_dir / "voice.md").write_text(v_text, encoding="utf-8")
                voice_duration = extract_voice_duration_seconds(v_text)

            meta = {
                "id": lid,
                "title": title,
                "summary": f"{display_name} · {title}",
                "order": parse_order_from_title(title, idx),
                "tags": [category, display_name],
            }
            if voice_duration:
                meta["audioDurationSeconds"] = voice_duration
            (l_dir / "meta.json").write_text(
                json.dumps(meta, ensure_ascii=False, indent=2) + "\n",
                encoding="utf-8",
            )

        # Preserve any flashcards whose topic did not match a specific lesson file
        leftover_cards: list[dict[str, Any]] = []
        for t_key, c_list in cards_by_topic.items():
            if t_key not in matched_topic_keys:
                leftover_cards.extend(c_list)
        if leftover_cards:
            deck_dir = lessons_dir / f"{subject_slug}-revisao-flashcards"
            deck_dir.mkdir(parents=True, exist_ok=True)
            (deck_dir / "meta.json").write_text(
                json.dumps({
                    "id": f"{subject_slug}-revisao",
                    "title": f"Revisão Geral · {display_name}",
                    "summary": f"Baralho completo com {len(leftover_cards)} flashcards extras de {display_name}.",
                    "order": 999,
                    "tags": [category, "Revisão", "Flashcards"],
                }, ensure_ascii=False, indent=2) + "\n",
                encoding="utf-8",
            )
            (deck_dir / "flashcards.json").write_text(
                json.dumps(leftover_cards, ensure_ascii=False, separators=(",", ":")) + "\n",
                encoding="utf-8",
            )

    # Import standalone voice lessons under Concursos subjects (putting them at the top for immediate voice testing)
    concursos_voice_dir = subjects_dst / "concursos-aulas-em-voz"
    (concursos_voice_dir / "lessons").mkdir(parents=True, exist_ok=True)
    (concursos_voice_dir / "subject.json").write_text(
        json.dumps({
            "id": "concursos-aulas-em-voz",
            "name": "Concursos · Aulas em Voz",
            "category": "Concursos",
            "accentColor": "#5C7CFA",
            "order": 0,
        }, ensure_ascii=False, indent=2) + "\n",
        encoding="utf-8",
    )

    for idx, v_entry in enumerate(standalone_voices, start=1):
        vid = v_entry["id"]
        title = f"{v_entry['materia']} · {v_entry['titulo']}"
        v_text = v_entry["_path"].read_text(encoding="utf-8")
        duration_sec = extract_voice_duration_seconds(v_text)

        l_dir = concursos_voice_dir / "lessons" / f"{vid}-{slugify(v_entry['titulo'])[:40]}"
        l_dir.mkdir(parents=True, exist_ok=True)
        (l_dir / "voice.md").write_text(v_text, encoding="utf-8")
        # Also provide readable written text derived from the voice lesson script
        (l_dir / "lesson.md").write_text(v_text, encoding="utf-8")
        meta = {
            "id": vid,
            "title": title,
            "summary": f"Aula narrada de {v_entry['materia']} pronta para ouvir ou ler.",
            "order": idx,
            "tags": ["Concursos", v_entry["materia"], "Áudio"],
        }
        if duration_sec:
            meta["audioDurationSeconds"] = duration_sec
        (l_dir / "meta.json").write_text(
            json.dumps(meta, ensure_ascii=False, indent=2) + "\n",
            encoding="utf-8",
        )

    # Import IBGE Censo Agro questions + mindmap from questoes-das-aulas.json
    q_file = SRC_ROOT / "questoes-das-aulas.json"
    if q_file.is_file():
        q_entries = json.loads(q_file.read_text(encoding="utf-8"))
        ibge_dir = subjects_dst / "concursos-ibge-censo"
        (ibge_dir / "lessons").mkdir(parents=True, exist_ok=True)
        (ibge_dir / "subject.json").write_text(
            json.dumps({
                "id": "concursos-ibge-censo",
                "name": "IBGE · Censo Agro",
                "category": "Concursos",
                "accentColor": "#0F766E",
                "order": 1,
            }, ensure_ascii=False, indent=2) + "\n",
            encoding="utf-8",
        )
        ibge_titles = {
            "es-1": "01 - O IBGE e o 12º Censo Agropecuário",
            "es-2": "02 - Estrutura Censitária e Hierarquia",
            "es-3": "03 - Instrumentos de Trabalho e Setor Censitário",
            "es-4": "04 - Coleta de Dados e Estabelecimento Agropecuário",
        }
        for idx, q_entry in enumerate(q_entries, start=1):
            aid = q_entry["aula"]
            title = ibge_titles.get(aid, f"Aula {aid.upper()}")
            l_dir = ibge_dir / "lessons" / f"{aid}-{slugify(title)[:40]}"
            l_dir.mkdir(parents=True, exist_ok=True)
            all_qs = []
            for q_idx, item in enumerate(q_entry.get("base", []) + q_entry.get("extras", []), start=1):
                all_qs.append({
                    "id": f"{aid}-q-{q_idx}",
                    "topic": item.get("topic", ""),
                    "question": item["q"],
                    "options": item["options"],
                    "answerIndex": item["answer"],
                    "explanation": item.get("explain", ""),
                })
            if all_qs:
                (l_dir / "questions.json").write_text(
                    json.dumps(all_qs, ensure_ascii=False, indent=2) + "\n",
                    encoding="utf-8",
                )
            mm_src = SRC_ROOT / "mapas-mentais" / f"{aid}.json"
            if mm_src.is_file():
                (l_dir / "mindmap.json").write_text(
                    mm_src.read_text(encoding="utf-8"),
                    encoding="utf-8",
                )
            (l_dir / "meta.json").write_text(
                json.dumps({
                    "id": aid,
                    "title": title,
                    "summary": "Conhecimentos técnicos do Censo Agropecuário com questões comentadas.",
                    "order": idx,
                    "tags": ["Concursos", "IBGE"],
                }, ensure_ascii=False, indent=2) + "\n",
                encoding="utf-8",
            )

    print("Migration completed successfully.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
