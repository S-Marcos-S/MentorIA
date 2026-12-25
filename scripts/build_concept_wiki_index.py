#!/usr/bin/env python3
"""
build_concept_wiki_index.py

Scans all ENEM lessons for key concepts (**bold terms** and official curriculum topics).
Maps concepts to:
1. Tier 1: Direct definition bottom sheet (e.g. "massa", "coesão", "adesão", "densidade", "pH")
2. Tier 2: Dedicated complete lessons (e.g. "Ciclo Celular", "Mitose", "Origem da Vida")

Ensures strict stopword filtering (no generic verbs like "são", "como", "para")
and outputs:
- app/src/main/assets/seed_concept_wiki_index.json (bundled directly in APK)
- content/curriculum/concept_queue.json (pending concept lessons queue)
"""

import json
import re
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
    # Common verbs, auxiliaries and forms
    "sao", "e", "foi", "eram", "sera", "serao", "tem", "temos", "têm", "ha", "havia",
    "fazer", "feito", "pode", "podem", "deve", "devem", "esta", "estao", "ficam",
    "torna", "tornam", "serve", "possuem", "diz", "dizem", "veja", "vemos",
    # Prepositions, conjunctions, pronouns
    "para", "por", "mas", "com", "sem", "sob", "sobre", "entre", "contra", "ate", "desde", "apos",
    "como", "cada", "nos", "vos", "lhes", "meu", "seu", "teu", "nosso", "vosso", "este", "esta", "estes", "estas",
    "esse", "essa", "esses", "essas", "aquele", "aquela", "aqueles", "aquelas", "isto", "isso", "aquilo",
    "onde", "quando", "quanto", "quantos", "quanta", "quantas", "qual", "quais", "quem", "cujo", "cuja",
    "muito", "muitos", "pouco", "poucos", "todo", "toda", "todos", "todas", "outro", "outra", "outros", "outras",
    "algum", "alguma", "alguns", "algumas", "nenhum", "nenhuma", "mesmo", "mesma", "mesmos", "mesmas",
    "proprio", "propria", "tal", "tais", "assim", "logo", "portanto", "pois", "alem", "alias", "contudo",
    "todavia", "entretanto", "no entanto", "entao", "ora",
    # Editorial and generic markers
    "caso", "fato", "forma", "modo", "parte", "tipo", "tipos", "lado", "vez", "vezes", "grau", "meio",
    "item", "itens", "dicas", "obs", "passo", "passos", "fase", "fases", "etapa", "etapas", "ponto",
    "pontos", "valor", "valores", "nivel", "niveis", "dia", "dias", "ano", "anos", "mes", "meses",
    "hora", "horas", "minuto", "minutos", "segundo", "segundos", "padrao", "regra", "regras",
    "nome", "nomes", "grupo", "grupos", "classe", "classes", "sistema", "sistemas",
    # Affixes and fragments
    "oso", "ico", "cao", "acao", "ste", "ras", "cia", "ato", "eto", "ito", "2 4", "- o", "o -",
}

# Rich high-yield definitions for terms that do NOT require a full lesson, but need an instant bottom-sheet meaning!
CORE_CONCEPT_DEFINITIONS = {
    "coesao": {
        "term": "Coesão",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia / Química",
        "accentColor": "#0CA678",
        "definition": "Propriedade das moléculas de uma substância se manterem unidas entre si por forças atrativas intermoleculares (na água, geradas por pontes de hidrogênio, causando alta tensão superficial). Na Redação do ENEM (Competência 4), refere-se à ligação lógica e gramatical entre orações e parágrafos por meio de conectivos e pronomes.",
    },
    "adesao": {
        "term": "Adesão",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia / Química",
        "accentColor": "#0CA678",
        "definition": "Capacidade das moléculas de água de se ligarem a outras superfícies polares ou carregadas eletricamente. Em conjunto com a coesão, viabiliza o fenômeno da capilaridade e o transporte ascendente de seiva bruta no xilema das plantas (Teoria de Dixon).",
    },
    "capilaridade": {
        "term": "Capilaridade",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia / Física",
        "accentColor": "#0CA678",
        "definition": "Fenômeno físico em que líquidos sobem ou descem espontaneamente por tubos finos (capilares) devido à ação combinada das forças de adesão (líquido com as paredes do tubo) e de coesão (moléculas do líquido entre si).",
    },
    "tensao superficial": {
        "term": "Tensão Superficial",
        "subjectId": "enem-fisica",
        "subjectName": "Física / Biologia",
        "accentColor": "#FD7E14",
        "definition": "Força atrativa coesiva entre as moléculas da superfície de um líquido que cria uma película elástica resistente. Permite que pequenos insetos caminhem sobre a água e exige surfactantes nos alvéolos pulmonares humanos para evitar o colapso respiratório.",
    },
    "soluto": {
        "term": "Soluto",
        "subjectId": "enem-quimica",
        "subjectName": "Química",
        "accentColor": "#E64980",
        "definition": "Substância que se dispersa ou se dissolve em um solvente para formar uma solução homogênea. Exemplo: cloreto de sódio ($NaCl$) ou glicose dissolvidos em água.",
    },
    "solvente": {
        "term": "Solvente",
        "subjectId": "enem-quimica",
        "subjectName": "Química",
        "accentColor": "#E64980",
        "definition": "Meio dispersante que dissolve o soluto em uma solução homogênea. A água é denominada 'solvente universal' por sua capacidade de dissolver ampla gama de substâncias polares e iônicas.",
    },
    "solucao": {
        "term": "Solução",
        "subjectId": "enem-quimica",
        "subjectName": "Química",
        "accentColor": "#E64980",
        "definition": "Mistura homogênea formada por duas ou mais substâncias (soluto e solvente) com composição e propriedades uniformes em toda a sua extensão.",
    },
    "eletronegatividade": {
        "term": "Eletronegatividade",
        "subjectId": "enem-quimica",
        "subjectName": "Química",
        "accentColor": "#E64980",
        "definition": "Tendência que o núcleo de um átomo possui de atrair pares de elétrons compartilhados em uma ligação química covalente (escala decrescente: F > O > N > Cl > Br > I > S > C > P > H).",
    },
    "calor especifico": {
        "term": "Calor Específico",
        "subjectId": "enem-fisica",
        "subjectName": "Física / Biologia",
        "accentColor": "#FD7E14",
        "definition": "Quantidade de calor necessária para variar em 1°C a temperatura de 1 grama de uma substância. O alto calor específico da água ($1\\text{ cal/g}^\\circ\\text{C}$) atua como moderador térmico essencial para a homeostase dos seres vivos e para o clima terrestre.",
    },
    "calor latente": {
        "term": "Calor Latente",
        "subjectId": "enem-fisica",
        "subjectName": "Física",
        "accentColor": "#FD7E14",
        "definition": "Quantidade de energia térmica trocada por unidade de massa durante uma mudança de estado de agregação da matéria, ocorrendo a temperatura constante ($Q = m \\cdot L$).",
    },
    "pressao osmotica": {
        "term": "Pressão Osmótica",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia / Química",
        "accentColor": "#0CA678",
        "definition": "Pressão hidrostática externa que deve ser aplicada sobre uma solução para impedir a passagem espontânea de solvente por osmose através de uma membrana semipermeável.",
    },
    "difusao": {
        "term": "Difusão",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Transporte passivo de partículas (soluto) do meio de maior concentração para o de menor concentração (a favor do gradiente de concentração), sem gasto de energia metabólica (ATP).",
    },
    "transporte ativo": {
        "term": "Transporte Ativo",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Movimento de solutos através da membrana plasmática contra o gradiente de concentração, mediado por proteínas transmembranares com consumo direto de energia metabólica celular (hidrólise de ATP), como na bomba de $Na^+/K^+$.",
    },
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
    "mitocondria": {
        "term": "Mitocôndria",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Organela citoplasmática responsável pela respiração celular aeróbica e síntese da maior parte do ATP celular. Possui DNA próprio circular, ribossomos 70S e dupla membrana (Teoria Endossimbiótica).",
    },
    "cloroplasto": {
        "term": "Cloroplasto",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Organela vegetal fotossintetizante que contém clorofila nos tilacoides e estroma. Assim como a mitocôndria, possui DNA próprio e origem endossimbiótica.",
    },
    "ribossomo": {
        "term": "Ribossomo",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Complexo ribonucleoproteico sem membrana responsável pela síntese de proteínas (tradução do RNA mensageiro), presente em células procarióticas e eucarióticas.",
    },
    "homeostase": {
        "term": "Homeostase",
        "subjectId": "enem-biologia",
        "subjectName": "Biologia",
        "accentColor": "#0CA678",
        "definition": "Capacidade de um organismo vivo regular e manter a estabilidade de seu meio interno (temperatura, pH, glicemia, osmolaridade) diante das oscilações do meio externo.",
    },
    "energia cinetica": {
        "term": "Energia Cinética",
        "subjectId": "enem-fisica",
        "subjectName": "Física",
        "accentColor": "#FD7E14",
        "definition": "Energia associada ao estado de movimento de um corpo, sendo diretamente proporcional à sua massa e ao quadrado de sua velocidade ($E_c = \\frac{1}{2}m v^2$).",
    },
    "energia potencial gravitacional": {
        "term": "Energia Potencial Gravitacional",
        "subjectId": "enem-fisica",
        "subjectName": "Física",
        "accentColor": "#FD7E14",
        "definition": "Energia armazenada por um corpo devido à sua posição em um campo gravitacional em relação a um referencial de altura ($E_p = m \\cdot g \\cdot h$).",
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
    """Strict score match based on whole words in title and official tags."""
    if norm_title == norm_term:
        return 100

    words_title = norm_title.split()
    term_words = norm_term.split()

    # Exact standalone word match in title
    if len(term_words) == 1 and norm_term in words_title:
        return 85

    # Multi-word phrase exact match in title
    if len(term_words) > 1 and f" {norm_term} " in f" {norm_title} ":
        return 80

    for tag in tags:
        norm_tag = normalize(tag)
        if norm_tag == norm_term:
            return 80
        tag_words = norm_tag.split()
        if len(term_words) == 1 and norm_term in tag_words:
            return 75
        if len(term_words) > 1 and f" {norm_term} " in f" {norm_tag} ":
            return 70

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
            if (
                3 <= len(clean) <= 45
                and norm not in STOPWORDS
                and not clean.isdigit()
                and len(norm) >= 3
                and not clean.startswith("-")
                and not clean.endswith("-")
                and not clean.startswith("/")
                and not any(c.isdigit() for c in clean)
            ):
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
        if best and best_s >= 75:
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
                "occurrences": count,
                "sourceFiles": term_sources.get(term, [])[:5],
                "recommendedFormat": "micro_lesson" if count >= 3 else "quick_definition",
            })

    # Write output to app assets and curriculum directory
    assets_dir = repo_root / "app" / "src" / "main" / "assets"
    assets_dir.mkdir(parents=True, exist_ok=True)
    out_assets = assets_dir / "seed_concept_wiki_index.json"
    out_assets.write_text(json.dumps(matched_index, ensure_ascii=False, indent=2), encoding="utf-8")

    curriculum_dir = repo_root / "content" / "curriculum"
    curriculum_dir.mkdir(parents=True, exist_ok=True)
    out_queue = curriculum_dir / "concept_queue.json"
    out_queue.write_text(json.dumps({
        "generatedAt": "2026-12-25T15:00:00Z",
        "totalTermsInCatalog": len(term_counts),
        "totalMappedConcepts": len(matched_index),
        "totalPendingInQueue": len(pending_queue),
        "queue": pending_queue[:1500],
    }, ensure_ascii=False, indent=2), encoding="utf-8")

    print(f"SUCCESS: Indexed {len(matched_index)} concepts.")
    print(f" - Seed file: {out_assets} ({out_assets.stat().st_size} bytes)")
    print(f" - Concept queue: {out_queue} ({len(pending_queue)} candidate terms)")
    return 0


if __name__ == "__main__":
    sys.exit(main())
