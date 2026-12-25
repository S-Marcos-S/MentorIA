#!/usr/bin/env python3
"""
Scans all MentorIA lesson markdown texts (lesson.md), extracts bold concept terms,
matches them against existing lessons (Tier 2 full lessons) and core concept definitions (Tier 1 quick glossaries):
  1. content/concept_wiki_index.json (offline lookup map for instant navigation)
  2. app/src/main/assets/seed_concept_wiki_index.json (bundled with Android app)
  3. content/curriculum/concept_queue.json (curated queue of concepts pending micro-lessons)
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
    "v ou f?", "v ou f", "verdadeiro", "falso", "falso.", "verdadeiro.", "clara:", "lucas:",
    "atenção", "nota", "exemplo", "diferentes", "iguais", "número", "total",
    "maior", "menor", "alta", "baixa", "positivo", "negativo", "inicial", "final",
    "importante", "dica", "passo 1", "passo 2", "passo 3", "primeiro", "segundo",
    "conclusão", "resumo", "observação", "detalhe", "questão", "gabarito", "resposta",
    "alternativa a", "alternativa b", "alternativa c", "alternativa d", "alternativa e",
}

# Rich high-yield definitions for terms that do NOT require a full lesson, but need an instant bottom-sheet meaning!
CORE_CONCEPT_DEFINITIONS = {
    "massa": {
        "term": "Massa",
        "subjectId": "enem-fisica",
        "subjectName": "Física",
        "accentColor": "#FD7E14",
        "definition": "Medida da inércia de um corpo ou da quantidade de matéria que ele possui. No Sistema Internacional (SI) é medida em quilogramas (kg) e é invariável, diferindo do peso, que é a força gravitacional exercida sobre ela ($P = m \\cdot g$).",
    },
    "peso": {
        "term": "Peso",
        "subjectId": "enem-fisica",
        "subjectName": "Física",
        "accentColor": "#FD7E14",
        "definition": "Força de atração gravitacional exercida por um astro sobre um corpo com massa ($P = m \\cdot g$). Como depende da aceleração da gravidade local, o peso varia conforme a altitude ou o planeta, sendo medido em Newtons (N).",
    },
    "densidade": {
        "term": "Densidade",
        "subjectId": "enem-quimica",
        "subjectName": "Química",
        "accentColor": "#E64980",
        "definition": "Relação entre a massa de um corpo e o volume que ele ocupa ($d = m / V$). É uma propriedade específica da matéria que explica o princípio da flutuação (empuxo) no ENEM.",
    },
    "inercia": {
        "term": "Inércia",
        "subjectId": "enem-fisica",
        "subjectName": "Física",
        "accentColor": "#FD7E14",
        "definition": "Propriedade fundamental da matéria de resistir a qualquer alteração em seu estado de repouso ou de movimento retilíneo uniforme (Primeira Lei de Newton). Quanto maior a massa, maior a inércia.",
    },
    "velocidade": {
        "term": "Velocidade",
        "subjectId": "enem-fisica",
        "subjectName": "Física",
        "accentColor": "#FD7E14",
        "definition": "Taxa de variação do espaço percorrido em relação ao tempo ($v = \\Delta s / \\Delta t$). Grandeza vetorial expressa em metros por segundo (m/s) ou quilômetros por hora (km/h).",
    },
    "aceleracao": {
        "term": "Aceleração",
        "subjectId": "enem-fisica",
        "subjectName": "Física",
        "accentColor": "#FD7E14",
        "definition": "Taxa de variação da velocidade em relação ao tempo ($a = \\Delta v / \\Delta t$). Mede a rapidez com que a velocidade de um móvel aumenta ou diminui (m/s²).",
    },
    "temperatura": {
        "term": "Temperatura",
        "subjectId": "enem-fisica",
        "subjectName": "Física",
        "accentColor": "#FD7E14",
        "definition": "Grandeza física escalar que mede o grau de agitação térmica média dos átomos e moléculas de um corpo. Não é energia, mas o reflexo da energia cinética média das partículas.",
    },
    "calor": {
        "term": "Calor",
        "subjectId": "enem-fisica",
        "subjectName": "Física",
        "accentColor": "#FD7E14",
        "definition": "Energia térmica em trânsito espontâneo motivada exclusivamente pela diferença de temperatura entre dois ou mais corpos, fluindo do de maior para o de menor temperatura.",
    },
    "pressao": {
        "term": "Pressão",
        "subjectId": "enem-fisica",
        "subjectName": "Física",
        "accentColor": "#FD7E14",
        "definition": "Razão entre o módulo da força perpendicular aplicada e a área de contato sobre a qual ela atua ($P = F / A$). No SI é expressa em Pascals (Pa) ou atmosferas (atm).",
    },
    "ph": {
        "term": "pH",
        "subjectId": "enem-quimica",
        "subjectName": "Química",
        "accentColor": "#E64980",
        "definition": "Potencial hidrogeniônico. Escala logarítmica de 0 a 14 que indica a concentração de íons $H^+$ (ou $H_3O^+$) em uma solução aquosa ($pH = -\\log[H^+]$). Valores abaixo de 7 indicam acidez; 7 é neutro; acima de 7, basicidade.",
    },
    "soluto": {
        "term": "Soluto",
        "subjectId": "enem-quimica",
        "subjectName": "Química",
        "accentColor": "#E64980",
        "definition": "Componente de uma solução que é dissolvido pelo solvente, encontrando-se em menor quantidade e disperso em nível atômico ou molecular (ex: sal na água).",
    },
    "solvente": {
        "term": "Solvente",
        "subjectId": "enem-quimica",
        "subjectName": "Química",
        "accentColor": "#E64980",
        "definition": "Componente que dissolve o soluto em uma solução, presente em maior quantidade. A água é conhecida como o solvente universal devido à sua alta constante dielétrica e polaridade.",
    },
    "catalisador": {
        "term": "Catalisador",
        "subjectId": "enem-quimica",
        "subjectName": "Química",
        "accentColor": "#E64980",
        "definition": "Substância que acelera a velocidade de uma reação química ao fornecer um caminho alternativo com menor energia de ativação, sem sofrer alteração química permanente nem ser consumida.",
    },
    "quitina": {
        "term": "Quitina",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Polissacarídeo estrutural nitrogenado insolúvel que compõe a parede celular dos fungos e o exoesqueleto rígido dos artrópodes (insetos, aracnídeos e crustáceos).",
    },
    "enzima": {
        "term": "Enzima",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Catalisador biológico proteico altamente específico que acelera reações metabólicas vitais. Possui um sítio ativo complementar ao substrato e sua atividade é modulada por temperatura e pH.",
    },
    "atp": {
        "term": "ATP",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Trifosfato de adenosina. A 'moeda energética' universal das células vivas. Armazena energia química em suas ligações fosfoanidro e a libera rapidamente quando hidrolisada a ADP e fosfato inorgânico.",
    },
    "osmose": {
        "term": "Osmose",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Movimento espontâneo de solvente (água) através de uma membrana semipermeável do meio hipotônico (menos concentrado em soluto) para o meio hipertônico (mais concentrado), buscando o equilíbrio osmótico.",
    },
    "gene": {
        "term": "Gene",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Unidade molecular fundamental da hereditariedade. Segmento de DNA que codifica as informações necessárias para a síntese de uma proteína ou molécula funcional de RNA.",
    },
    "alelo": {
        "term": "Alelo",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Cada uma das formas alternativas de um mesmo gene que ocupam o mesmo loco gênico em cromossomos homólogos, sendo responsáveis por variações de um mesmo caráter fenotípico.",
    },
    "p53": {
        "term": "p53",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Proteína supressora de tumor ('guardiã do genoma'). Atua nos pontos de checagem do ciclo celular (G1/S), bloqueando a mitose em caso de dano ao DNA ou induzindo apoptose se o reparo falhar.",
    },
    "apoptose": {
        "term": "Apoptose",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Morte celular programada e ordenada, essencial para o desenvolvimento embrionário (ex: regressão das membranas interdigitais) e para a eliminação de células anômalas ou danificadas sem causar inflamação.",
    },
    "pontes de hidrogenio": {
        "term": "Pontes de Hidrogênio",
        "subjectId": "enem-quimica",
        "subjectName": "Química",
        "accentColor": "#E64980",
        "definition": "Força intermolecular forte que ocorre quando o hidrogênio está ligado covalentemente a átomos pequenos e muito eletronegativos (Flúor, Oxigênio ou Nitrogênio - FON), conferindo propriedades singulares à água.",
    },
    "polaridade": {
        "term": "Polaridade",
        "subjectId": "enem-quimica",
        "subjectName": "Química",
        "accentColor": "#E64980",
        "definition": "Distribuição assimétrica de cargas elétricas em uma molécula devido à diferença de eletronegatividade entre os átomos e sua geometria espacial, originando polos positivo e negativo.",
    },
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


def score_match(norm_term: str, norm_title: str, tags: list[str]) -> int:
    """Strict score match based only on title and official tags."""
    if norm_title == norm_term:
        return 100
    if norm_title.startswith(norm_term) or norm_title.endswith(norm_term):
        return 85
    if f" {norm_term} " in f" {norm_title} ":
        return 75
    if norm_term in norm_title and len(norm_term) >= 5:
        return 70

    for tag in tags:
        norm_tag = normalize(tag)
        if norm_tag == norm_term:
            return 80
        if norm_term in norm_tag and len(norm_term) >= 5:
            return 65

    return 0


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
    term_subject = {}

    for md_path in repo_root.glob("content/subjects/*/lessons/*/lesson.md"):
        txt = md_path.read_text(encoding="utf-8")
        rel = str(md_path.relative_to(repo_root))
        parts = md_path.parts
        subject_id = "enem-geral"
        if "subjects" in parts:
            idx = parts.index("subjects")
            if idx + 1 < len(parts):
                subject_id = parts[idx + 1]

        for match in BOLD_RE.findall(txt):
            clean = match.strip().rstrip(".,;:!?")
            norm = normalize(clean)
            if 3 <= len(clean) <= 45 and norm not in STOPWORDS and not clean.isdigit() and len(norm) >= 3:
                term_counts[clean] += 1
                term_sources.setdefault(clean, []).append(rel)
                term_subject[clean] = subject_id

    matched_index = {}
    pending_queue = []

    # First add all core concept definitions (Tier 1 quick glossaries)
    for norm_k, info in CORE_CONCEPT_DEFINITIONS.items():
        matched_index[norm_k] = {
            "term": info["term"],
            "subjectId": info["subjectId"],
            "subjectName": info["subjectName"],
            "accentColor": info["accentColor"],
            "lessonId": "",
            "lessonTitle": "",
            "lessonSummary": info["definition"],
            "definition": info["definition"],
            "durationMinutes": 0,
            "score": 100,
            "mentionCount": term_counts.get(info["term"], 1),
            "hasLesson": False,
        }

    # Now check for full lesson matches (Tier 2 full lessons)
    for term, count in term_counts.most_common():
        norm_t = normalize(term)
        if len(norm_t) < 3 or norm_t in STOPWORDS:
            continue

        best = None
        best_s = 0
        for entry in lessons_catalog:
            s = score_match(norm_t, entry["normTitle"], entry["tags"])
            if s > best_s:
                best_s = s
                best = entry

        # If it has a genuine full lesson, map it with hasLesson = True
        if best and best_s >= 60:
            matched_index[norm_t] = {
                "term": term,
                "subjectId": best["subjectId"],
                "subjectName": best["subjectName"],
                "accentColor": best["accentColor"],
                "lessonId": best["lessonId"],
                "lessonTitle": best["title"],
                "lessonSummary": best["summary"],
                "definition": best["summary"],
                "durationMinutes": best["durationMinutes"],
                "score": best_s,
                "mentionCount": count,
                "hasLesson": True,
            }
        elif norm_t not in matched_index:
            # Term not yet having a full lesson or quick definition -> enters queue of candidate topics
            pending_queue.append({
                "term": term,
                "normalized": norm_t,
                "subjectId": term_subject.get(term, "enem-geral"),
                "mentionCount": count,
                "status": "pending",
                "lessonId": "",
                "lessonType": "concept_micro_lesson",
                "notes": "Micro-aula direta: texto aprofundado, podcast 2 vozes, 3-5 flashcards, 2-3 questões pontuais.",
                "sourceLessons": term_sources.get(term, [])[:3],
            })

    # Save content/concept_wiki_index.json
    out_index_path = repo_root / "content" / "concept_wiki_index.json"
    out_index_path.write_text(json.dumps(matched_index, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    print(f"Generated {out_index_path} with {len(matched_index)} total concepts (full lessons + quick definitions).")

    # Copy to app/src/main/assets/seed_concept_wiki_index.json
    assets_dir = repo_root / "app" / "src" / "main" / "assets"
    if assets_dir.is_dir():
        assets_dest = assets_dir / "seed_concept_wiki_index.json"
        shutil.copyfile(out_index_path, assets_dest)
        print(f"Synced to bundled asset: {assets_dest}")

    # Save content/curriculum/concept_queue.json
    queue_path = repo_root / "content" / "curriculum" / "concept_queue.json"
    queue_path.parent.mkdir(parents=True, exist_ok=True)
    queue_data = {
        "description": "Fila de conceitos e termos selecionados para criação gradual de aulas em cada sincronização.",
        "totalMappedConcepts": len(matched_index),
        "totalFullLessons": sum(1 for it in matched_index.values() if it.get("hasLesson")),
        "totalQuickDefinitions": sum(1 for it in matched_index.values() if not it.get("hasLesson")),
        "totalInQueue": len(pending_queue),
        "pendingCount": sum(1 for it in pending_queue if it["status"] == "pending"),
        "items": pending_queue[:300],
    }
    queue_path.write_text(json.dumps(queue_data, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    print(f"Saved concept queue to {queue_path} with {len(pending_queue)} items.")

    return 0


if __name__ == "__main__":
    raise SystemExit(main())
