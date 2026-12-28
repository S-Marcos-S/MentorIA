#!/usr/bin/env python3
"""
Assigns the pedagogical sequence of every subject to meta.json "order".

The app/manifest sort lessons by (order, title), so "order" must be the
position in which the student should watch the lessons, from the beginning
of the content to the end -- not the topic number.

Rules:
- Curricular lessons (with curriculumTopicId/topicId) follow the cronograma:
  cronograma subject order, then topic order, then part number.
- Legacy lessons in mixed subjects are anchored right after the equivalent
  cronograma topic (LEGACY_ANCHORS below), so they never break the
  progression; the curricular version of a theme always comes first.
- Subjects made only of legacy lessons follow the explicit pedagogical
  sequences in MANUAL_SEQUENCES (chronological / prerequisite order).
- Everything else keeps its current order.

Assigned values are 10, 20, 30, ... leaving room for future insertions.
Run this after generating lessons and before build_manifest.py:

    python3 scripts/order_lessons.py [--check]
"""
from __future__ import annotations

import argparse
import json
import re
import sys
from pathlib import Path

REPO = Path(__file__).resolve().parent.parent
SUBJECTS = REPO / "content" / "subjects"
CRONOGRAMA = REPO / "content" / "curriculum" / "cronograma_enem.json"

# Catalog subject -> cronograma subjects, in study order.
CRONOGRAMA_SUBJECTS = {
    "enem-biologia": ["enem-biologia-1", "enem-biologia-2"],
    "enem-espanhol": ["enem-espanhol"],
    "enem-gramatica": ["enem-gramatica"],
    "enem-interpretacao-redacao": ["enem-interpretacao-redacao"],
    "enem-tic-ed-fisica": ["enem-tic-ed-fisica"],
}

# Legacy lesson id -> (cronograma subject, topic order it follows).
LEGACY_ANCHORS = {
    # Biologia (bio1 = Biologia 1, bio2 = Biologia 2)
    "fl-mfjby0": ("enem-biologia-1", 3),    # Proteínas, Enzimas e Vitaminas
    "fl-1yj178o": ("enem-biologia-1", 5),   # Citologia
    "fl-1jc9bwe": ("enem-biologia-1", 14),  # Metabolismo Celular
    "fl-3bl14z": ("enem-biologia-1", 17),   # Núcleo Celular
    "fl-5d046f": ("enem-biologia-1", 18),   # Ciclo celular
    "fl-1lxsgs6": ("enem-biologia-1", 21),  # Genética
    "fl-13qnhzy": ("enem-biologia-1", 37),  # Histologia e tecido epitelial
    "fl-19uafie": ("enem-biologia-1", 38),  # Tecido conjuntivo
    "fl-1dwq7e1": ("enem-biologia-1", 41),  # Tecido Muscular e Nervoso
    "fl-ein0ic": ("enem-biologia-1", 45),   # Sistema endócrino
    "fl-1xnucdh": ("enem-biologia-1", 47),  # Sistema respiratório
    "fl-c3eorv": ("enem-biologia-1", 48),   # Sistema circulatório
    "fl-ykny2h": ("enem-biologia-1", 49),   # Sistema urinário
    "fl-h0if9b": ("enem-biologia-1", 50),   # Sistema reprodutor
        "fl-jvqj70": ("enem-biologia-2", 2),    # Vírus
    "fl-1rba7jg": ("enem-biologia-2", 9),   # Reino Plantae
        "fl-103zal9": ("enem-biologia-2", 37),  # Origem da Vida
    "fl-171tueh": ("enem-biologia-2", 39),  # Evolução Biológica
    "fl-fsa7g": ("enem-biologia-1", 2),     # Lipídios e Revisão de Bioquímica
    "fl-1vwz7t5": ("enem-biologia-1", 29),  # Biotecnologia
    "fl-7kkkpm": ("enem-biologia-2", 6),    # Botânica
    "fl-yo2cyu": ("enem-biologia-1", 35),   # Embriologia
    "fl-td4c2n": ("enem-biologia-2", 3),    # Reino Monera
    "fl-e4nj6l": ("enem-biologia-2", 4),    # Reino Protista
    "fl-l26ag3": ("enem-biologia-2", 5),    # Reino Fungi
    "fl-19ebxya": ("enem-biologia-2", 14),  # Animalia: Poríferos a Agnatos
        "fl-jhtx4w": ("enem-biologia-2", 20),   # Animalia: Gnatostomados
    "fl-c2vax0": ("enem-biologia-2", 3),    # Microbiologia
    "fl-1q60948": ("enem-biologia-1", 43),  # Sistemas Humanos
    "fl-13iauh2": ("enem-biologia-2", 14),  # Zoologia
    "fl-f4fmup": ("enem-biologia-2", 25),   # Doenças
        "fl-5ly0u1": ("enem-biologia-2", 26),   # Ecologia
    "fl-z1mc2d": ("enem-biologia-1", 36),   # Histologia
    # Gramática
    "fl-s46163": ("enem-gramatica", 0),     # Funções da linguagem (abertura)
    "fl-18l8pdd": ("enem-gramatica", 1),    # Acentuação gráfica
    "fl-1yu9cb2": ("enem-gramatica", 2),    # Ortografia
    "fl-1d5gdtg": ("enem-gramatica", 3),     # Substantivo
        "fl-1q0viwx": ("enem-gramatica", 8),    # Colocação pronominal
    "fl-y3xnqb": ("enem-gramatica", 13),    # Interjeição
    "fl-1l4648f": ("enem-gramatica", 14),   # Sujeito e predicado
    "fl-1vfjrbb": ("enem-gramatica", 15),   # Termos associados ao verbo
    "fl-82ldc0": ("enem-gramatica", 9),     # Verbo
    "fl-19e5i5q": ("enem-gramatica", 16),   # Termos associados ao nome
    "fl-1somoal": ("enem-gramatica", 17),   # Concordância nominal
    "fl-1kdzae3": ("enem-gramatica", 19),   # Concordância verbal
    "fl-12xe7if": ("enem-gramatica", 21),   # Regência
    "fl-mdpu0y": ("enem-gramatica", 24),    # Crase
    "fl-82lgmc": ("enem-gramatica", 31),    # Pontuação para Redação
    "fl-ckvjpa": ("enem-gramatica", 31),    # Pontuação
    "fl-e1dn3v": ("enem-gramatica", 34),    # Análise morfológica
    "fl-lygowq": ("enem-gramatica", 32),    # Semântica
    "fl-1v7tvnf": ("enem-gramatica", 35),   # Formação de palavras
    "fl-eo34o6": ("enem-gramatica", 5),    # Adjetivo
    "fl-1qk6vcm": ("enem-gramatica", 11),   # Advérbio
    "fl-nl8w65": ("enem-gramatica", 25),    # Orações Coordenadas e pronome relativo
    "fl-1tifgu4": ("enem-gramatica", 4),    # Artigo
    "fl-hkgrap": ("enem-gramatica", 36),    # Português (geral, fechamento)
    "fl-euzd7j": ("enem-gramatica", 13),    # Conectivos
    "fl-a06x5w": ("enem-gramatica", 28),    # Funções da palavra QUE
    "fl-8uvbya": ("enem-gramatica", 26),    # Funções do pronome SE
    "fl-8e3cjg": ("enem-gramatica", 6),     # Numeral
    "fl-u5ul6x": ("enem-gramatica", 25),    # Orações Coordenadas
    "fl-cgdfct": ("enem-gramatica", 31),    # Orações Intercaladas
    "fl-352muy": ("enem-gramatica", 28),    # Subordinadas Adjetivas
    "fl-1vuhpkh": ("enem-gramatica", 29),   # Subordinadas Adverbiais
    "fl-116n8a8": ("enem-gramatica", 30),   # Subordinadas Reduzidas
    "fl-sv0kbi": ("enem-gramatica", 26),    # Subordinadas Substantivas
    "fl-1puuamw": ("enem-gramatica", 7),    # Pronome
    "fl-k86u0e": ("enem-gramatica", 36),    # Variações linguísticas
    "fl-o0oohl": ("enem-gramatica", 14),    # Vocativo
    "fl-axukx": ("enem-gramatica", 10),     # Vozes Verbais
    # Interpretação e Redação
    "fl-usvhrl": ("enem-interpretacao-redacao", 6),   # Intertextualidade e Figuras
    "fl-1cdjr4b": ("enem-interpretacao-redacao", 8),  # Variação e Funções da Linguagem
    "fl-d519bj": ("enem-interpretacao-redacao", 38),  # Repertório Sociocultural
    "fl-1hztqzb": ("enem-interpretacao-redacao", 49), # Tópicos Mais Cobrados (fechamento)
}

# Pedagogical sequences for subjects without curricular lessons, by lesson id.
MANUAL_SEQUENCES = {
    "enem-filosofia": ["fl-zdlgb4", "fl-36k8wr", "fl-r5m4tg", "fl-86bpxu", "fl-zoi3jj", "fl-18sw6tn"],
    "enem-fisica": ["fl-8dtals", "fl-sy6yge", "fl-1c3149w", "fl-1axwkx9", "fl-1vtb1fb",
                    "fl-1vfl5tt", "fl-rw3mrg", "fl-oo0enm", "fl-ahy6z2", "fl-1s6brko",
                    "fl-1s1zxf9", "fl-1smwl7q", "fl-1rkb1n1", "fl-1mx12d6", "fl-nnnu4p",
                    "fl-1c2vtry", "fl-1jv4ovo", "fl-v0cb8j", "fl-1hx10ko", "enem-fisica-revisao"],
    "enem-geografia": ["fl-16pghmv","fl-14ppvfd","fl-10ndktg","fl-qzwpkj","fl-d7u2hs","fl-1k19f9w","fl-11tc53l","fl-3sgq11","fl-1r7jxb4","fl-4hl1mp","fl-1wwdev3","fl-qf0jcp","fl-1anwhyh","fl-cnqf9t","fl-1pkl18o","fl-jyljwx","fl-ipbir1","fl-nurg00","fl-11ethnr","fl-13ouph5"],
    "enem-historia-brasil": ["fl-ilofad", "fl-4rieju", "fl-wnts84", "fl-2fetw6", "fl-1pqq1a",
                             "fl-1tkzlhs", "fl-kcsre8", "fl-lk0lca", "fl-9a3a7y", "fl-ig31lw", "fl-yia16x"],
    "enem-historia-geral": ["fl-f0ghas","fl-1jxo3lj","fl-1p66q93","fl-1bhswo0","fl-q7lee8","fl-lfqxag","fl-uq59pw","fl-zbxjnj","fl-1wofdpg","fl-twl38l","fl-8gm1ly","fl-dxlesg","fl-1ao2ikr","fl-9ot8f6","fl-19yssi9"],
    "enem-literatura": ["fl-ii5phn", "fl-a41xbe", "fl-3arwm7", "fl-13fzy0r", "fl-1g3ox4l", "fl-14j160b"],
    "enem-matematica": ["fl-12a8wz4", "fl-a1jtfg", "fl-wypcce", "fl-1n8aab4", "fl-1saef52",
                        "fl-1bf7hbb", "fl-1lwrvx3", "fl-1p7al1s", "fl-1ylfhau", "fl-f7e16k",
                        "fl-gr92g2", "fl-a7gwbl", "fl-itskmx", "fl-v4aqkz", "fl-1ocuw21",
                        "fl-mmo9fw", "fl-sk2t9n"],
    "enem-quimica": ["fl-1p4pjwo","fl-1mwg767","fl-1swbs3w","fl-lhenj0","fl-17j3gkj","fl-3wz5ag","fl-d41lt4","fl-1eo5e69","fl-ioldex","fl-od71m1","fl-1yizyy","fl-13l7a4m","fl-1u01y9j","fl-umma2n","fl-xhve2z","fl-14wvjsm","fl-xffng6","fl-16tl7l8","fl-1k11o3g","fl-1stt8a4","fl-v3g5di","fl-depec0","fl-1gfc9vi","fl-1xqjuzk","fl-194qi97","fl-eiex45","fl-oitvy3","fl-1xfj1o4","fl-1nuz3rm"],
    "enem-sociologia": ["fl-npoue1","fl-1ofvmop","fl-16a47rh","fl-52igeb","fl-p6hafl","fl-1j9l5h0"],
}


def load_cronograma() -> dict[str, dict[str, int]]:
    """topicId -> (cronograma subject index within catalog, topic order) is
    resolved per catalog subject; here: topicId -> (subjectId, topic order)."""
    data = json.loads(CRONOGRAMA.read_text(encoding="utf-8"))
    topics: dict[str, tuple[str, int]] = {}
    for subject in data["subjects"]:
        for topic in subject["topics"]:
            topics[topic["id"]] = (subject["id"], topic["order"])
    return topics


def numeric_title_key(title: str) -> tuple[int, ...]:
    match = re.match(r"\s*(\d+(?:\.\d+)*)", title)
    if not match:
        return (9999,)
    return tuple(int(p) for p in match.group(1).split("."))


def sequence_subject(subject_id: str, lessons: list[dict], topics: dict) -> list[dict]:
    cron_subjects = CRONOGRAMA_SUBJECTS.get(subject_id)
    manual = MANUAL_SEQUENCES.get(subject_id)
    if manual:
        rank = {lid: i for i, lid in enumerate(manual)}
        return sorted(lessons, key=lambda m: (rank.get(m["id"], len(manual)),
                                              m.get("order", 999), m["title"].lower()))
    if cron_subjects:
        def key(m: dict):
            topic_id = m.get("curriculumTopicId") or m.get("topicId")
            if topic_id and topic_id in topics:
                cron_subject, topic_order = topics[topic_id]
                return (cron_subjects.index(cron_subject) if cron_subject in cron_subjects else 99,
                        topic_order, 0, m.get("partNumber") or 0, m["title"].lower())
            anchor = LEGACY_ANCHORS.get(m["id"])
            if anchor:
                cron_subject, topic_order = anchor
                return (cron_subjects.index(cron_subject), topic_order, 1,
                        m.get("order", 999), m["title"].lower())
            return (99, 9999, 1, m.get("order", 999), m["title"].lower())
        return sorted(lessons, key=key)
    if subject_id == "portugues-questoes":
        return sorted(lessons, key=lambda m: (numeric_title_key(m["title"]), m["title"].lower()))
    return sorted(lessons, key=lambda m: (m.get("order", 999), m["title"].lower()))


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--check", action="store_true",
                        help="only report subjects whose order would change")
    args = parser.parse_args()
    topics = load_cronograma()
    changed_subjects = 0
    changed_lessons = 0
    for subject_dir in sorted(p for p in SUBJECTS.iterdir() if p.is_dir()):
        entries = []
        for meta_path in sorted(subject_dir.glob("lessons/*/meta.json")):
            entries.append((meta_path, json.loads(meta_path.read_text(encoding="utf-8"))))
        if not entries:
            continue
        by_id = {m["id"]: (path, m) for path, m in entries}
        ordered = sequence_subject(subject_dir.name, [m for _, m in entries], topics)
        subject_changed = False
        for position, meta in enumerate(ordered, start=1):
            new_order = position * 10
            if meta.get("order") != new_order:
                subject_changed = True
                changed_lessons += 1
                if not args.check:
                    path, _ = by_id[meta["id"]]
                    meta["order"] = new_order
                    path.write_text(json.dumps(meta, ensure_ascii=False, indent=2) + "\n",
                                    encoding="utf-8")
        if subject_changed:
            changed_subjects += 1
            print(f"{subject_dir.name}: {len(ordered)} aulas reordenadas")
    print(f"{changed_subjects} matérias, {changed_lessons} aulas com order atualizado"
          + (" (check)" if args.check else ""))
    return 0


if __name__ == "__main__":
    sys.exit(main())
