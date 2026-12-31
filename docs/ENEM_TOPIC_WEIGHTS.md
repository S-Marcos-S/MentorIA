# Pesos de incidência ENEM por tópico (`enem_topic_weights.json`)

Base de pesos 1–5 para os **941 tópicos** das 22 matérias de
`content/curriculum/cronograma_enem.json`, gerada em 2026-12-30.
Arquivo de dados: `content/curriculum/enem_topic_weights.json`
(`schemaVersion: 1`, `scale: "1-5 (5=cai muito)"`, `sources[]`,
`weights{topicId:{weight,basis}}`).

Uso no app (implementado 30/12/2026, aprovado pelo Marcos): 5 e 4 = "Cai muito",
3 = "Cai", 2 e 1 = "Cai pouco", selo+barrinha no card do tema; tópico ausente
do arquivo não mostra selo (peso nunca inventado).

## Método honesto — o que os números são e o que não são

O Inep **não publica ranking oficial de assuntos**; publica a Matriz de
Referência (competências/habilidades). Toda incidência por tema vem de
levantamentos de terceiros que classificam questões de provas passadas,
cada um com agrupamento próprio — por isso os percentuais divergem entre
fontes (ex.: gêneros textuais = 13,72% de Português no Bernoulli e 44,1%
no levantamento 2016–2025; espanhol = 73,33% compreensão no Bernoulli e
90% "gramática" no outro). Nenhum percentual por tópico fino do cronograma
existe nas fontes: os dados são por **frente grande** (ex.: ecologia,
eletrodinâmica, proporcionalidade). Portanto:

| Peso | Significado | `basis` |
|---|---|---|
| 5 | Tópico é, ele mesmo, tema/frente líder nomeada na fonte (ex.: ecologia/desequilíbrios, circuitos elétricos, porcentagem, gêneros textuais, competência da redação) | `direta: <frente + fonte>` |
| 4 | Tópico pertence a uma frente frequente citada (top-5 SAS, frente Bernoulli, top-10 Gabaritando), sem dado próprio | `area: <frente + fonte>` |
| 3 | Sem dado confiável para diferenciar o tópico | `neutro` (exatamente esta string) |
| 2 / 1 | Recorte estreito (autor único, subtema específico, vocabulário isolado, esporte/modalidade específica) **fora** das frentes frequentes citadas. É derivação por exclusão relativa, **não** percentual medido. Exceção medida: matrizes (0,93%) e trigonometria (2,04%) no Bernoulli → `direta-baixa:` | `area: derivado por exclusao relativa ...` ou `direta-baixa: ...` |

Frequência passada não é previsão: qualquer habilidade da matriz pode
cair. Os pesos servem para priorizar, não para eliminar tópicos.

## Fontes usadas (acessadas em 2026-12-30)

1. **InfoEscola — "Assuntos que mais caem no Enem em cada área"**
   <https://www.infoescola.com/educacao/assuntos-que-mais-caem-no-enem-em-cada-area/>
   Reúne três levantamentos: **SAS Educação** (assuntos mais cobrados por
   disciplina, provas 2009–2025, via g1), **Bernoulli Educação** (% por
   frente de conteúdo, 2014–2025, via O Tempo) e **Arco Educação**
   (>2.500 questões, 14 anos, microdados Inep, via O Globo).
2. **VestibulandoWeb — temas mais cobrados por disciplina**
   <https://www.vestibulandoweb.com.br/enem/assuntos-que-mais-caem-no-enem-por-disciplina/>
   Levantamento das provas regulares 2016–2025 (atualizado ago/2026),
   % por disciplina.
3. **Gabaritando Vest — "Assuntos que mais caem no ENEM"**
   <https://gabaritandovest.com.br/blog/assuntos-que-mais-caem-no-enem>
   Levantamento próprio: 5.389 questões oficiais (regular 2009–2025 +
   PPL 2012–2024), % por área, top-10 de Humanas/Linguagens e top-5 de
   Matemática/Natureza.
4. **Inep (gov.br) — cartilha da redação do Enem 2026**
   <https://www.gov.br/inep/pt-br/centrais-de-conteudo/noticias/enem/enem-2026-cartilha-da-redacao-esta-disponivel>
   Redação: 5 competências de 0–200 pontos cada (total 1.000). É a base
   dos pesos 5 dos tópicos de competência/proposta de intervenção e do
   peso derivado dos itens de gramática ligados à Competência 1.

## Frentes que sustentam os pesos (resumo por disciplina)

- **Matemática:** matemática básica 37,3% líder, estatística e geometria
  espacial 11,2% cada, funções 10,2% (2016–2025); SAS: proporcionalidade
  1º, estatística, geometria plana/espacial, probabilidade; Bernoulli:
  financeira/estatística 23,15%, equações/inequações/polinômios 17,04%,
  probabilidade/combinatória/sequências 11,3%, trigonometria 2,04%,
  matrizes 0,93%; Gabaritando (% da área): porcentagem 7,9%, gráficos/
  tabelas 7,4%, razão/proporção 7,3%, geometria espacial 6,9%,
  estatística 6,7%.
- **Biologia:** ecologia 24,73% (Bernoulli) / 26% (2016–2025) líder,
  genética 14,52%, citologia 13,98%, anatomia/fisiologia 9,14%; SAS:
  desequilíbrio em ecossistemas, viroses, DNA/genética, bioquímica,
  biologia celular; zoologia, fisiologia humana, botânica frequentes
  (2016–2025); impactos ambientais 7,9% de Natureza, 1º (Gabaritando).
- **Física:** eletrodinâmica 21,1% líder (2016–2025), eletricidade
  19,65%, Newton/conservação 17,92%, termofísica 16,76%, ondulatória
  15,03% (Bernoulli); SAS: calorimetria e circuitos elétricos lideram,
  depois termodinâmica, forças/movimento, consumo de energia; termologia,
  cinemática e óptica frequentes (2016–2025).
- **Química:** orgânica/polimeros/biomoléculas 24,86%, reações
  inorgânicas/estequiometria 16,02%, propriedades dos materiais 15,47%
  (Bernoulli); SAS: funções orgânicas, reações orgânicas, cinética,
  pilhas, separação de misturas; moléculas/propriedades 8,6% e
  estequiometria 7,9% (2016–2025, distribuição espalhada).
- **História:** Moderna 15,09%, Era Vargas/período liberal 13,21%,
  Império e Colônia 12,58% cada, Primeira República 10,06% (Bernoulli);
  Brasil Colônia 11,8% líder, Estado Novo/populismo, Idade Média, tempo
  presente frequentes (2016–2025); SAS: Brasil colonial, Primeira
  República, Era Vargas, Segundo Reinado, história pública; Gabaritando:
  Império 4,7%, República Velha 3,9%, Revolução Industrial/trabalho 3,7%
  de Humanas.
- **Geografia:** globalização/tecnologias/comércio/transportes 17,30%,
  espaço rural 12,43%, estrutura da Terra 11,89%, urbano-industrial
  10,81% (Bernoulli); SAS: urbanização, agropecuária, ruralidade,
  desenvolvimento econômico, geopolítica; espaço agrário 12,4% líder
  (2016–2025); Gabaritando: questão ambiental 6,5%, agrária 5,6%,
  econômica/globalização 5,4%, urbana 3,9% de Humanas.
- **Filosofia:** ético/político contemporâneo 21,21% e ética/política
  moderna 19,7% (Bernoulli); SAS: filosofia política, moral/ética,
  Aristóteles, origens da modernidade, Descartes; filosofia antiga
  28,1% (2016–2025, classificação distinta da do Bernoulli);
  contemporânea/ética 5,9% de Humanas (Gabaritando).
- **Sociologia:** cultura/patrimônio 26,5% e Estado/democracia 21,37%
  (Bernoulli); SAS: direito/cidadania/movimentos sociais, cultura/
  sociedade, identidade/diversidade, política/Estado, trabalho/
  sociedade; cultura/identidade/desigualdade 8,6% de Humanas, 1º
  (Gabaritando).
- **Português/Literatura/Arte:** interpretação/semântica/
  intertextualidade 39,09%, movimentos culturais/literários 20,37%,
  gêneros 13,72%, variação 8,52% (Bernoulli); gêneros 44,1% e literatura
  contemporânea 30,8% líderes nas suas classificações (2016–2025);
  Gabaritando (% de Linguagens): gêneros 9,2%, interpretação 9,2%,
  TIC 8,8%, variação 8,5%, publicidade/multimodais 7,3%, artes visuais
  7,1%, educação física 6,3%, leitura de poema 4,0%.
- **Inglês/Espanhol:** compreensão de texto 91,67% (inglês) e 73,33%
  (espanhol) (Bernoulli). Gramática/vocabulário isolados (listas de
  vocabulário, tempos verbais raros) = 2/1 derivados; leitura, textos
  jornalísticos/tirinhas/publicidade e falsos cognatos = 5/4.
- **Gramática:** não aparece como frente frequente própria (a prova é de
  leitura); concordância/regência/crase/pontuação = 4 derivado da
  Competência 1 da redação (Inep); morfologia isolada = 2/1 derivados.
- **Redação:** 5 competências × 200 pontos (Inep) → competências,
  tese, argumentação, proposta de intervenção, tema = 5 direta;
  estrutura/coesão/conectivos = 4 área.

## Cobertura e distribuição (941/941)

- **Direta** (`basis` começa com `direta`/`direta-baixa`): **129** tópicos
  (13,7%) — 115 com peso 5 + 14 de baixa incidência medida
  (matrizes/determinantes e trigonometria).
- **Por área** (`basis` começa com `area:`): **553** tópicos (58,8%) —
  336 com peso 4 + 217 com peso 2/1 derivados por exclusão relativa.
- **Neutro** (`basis: "neutro"`, peso 3): **259** tópicos (27,5%).

Distribuição de pesos: **5 = 115** (12,2%), **4 = 336** (35,7%),
**3 = 259** (27,5%), **2 = 195** (20,7%), **1 = 36** (3,8%).
"Cai muito" (5+4) = 451/941 = 47,9% (minoria); "Cai pouco" (2+1) =
231/941 = 24,6%.

| Matéria | Tópicos | 5 | 4 | 3 | 2 | 1 | Direta | Área | Neutro |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Biologia 1 | 50 | 2 | 24 | 13 | 11 | 0 | 2 | 35 | 13 |
| Biologia 2 | 43 | 7 | 14 | 13 | 9 | 0 | 7 | 23 | 13 |
| Física 1 | 47 | 2 | 18 | 13 | 14 | 0 | 2 | 32 | 13 |
| Física 2 | 48 | 6 | 18 | 11 | 13 | 0 | 6 | 31 | 11 |
| Química 1 | 41 | 3 | 17 | 14 | 7 | 0 | 3 | 24 | 14 |
| Química 2 | 41 | 3 | 17 | 13 | 8 | 0 | 3 | 25 | 13 |
| Matemática 1 | 39 | 6 | 12 | 10 | 11 | 0 | 6 | 23 | 10 |
| Matemática 2 | 29 | 2 | 10 | 3 | 5 | 9 | 9 | 17 | 3 |
| Matemática 3 | 35 | 3 | 10 | 9 | 8 | 5 | 10 | 16 | 9 |
| Filosofia | 50 | 4 | 22 | 10 | 13 | 1 | 4 | 36 | 10 |
| Sociologia | 50 | 8 | 20 | 16 | 5 | 1 | 8 | 26 | 16 |
| Geografia 1 (Geografia Física) | 47 | 5 | 22 | 11 | 9 | 0 | 5 | 31 | 11 |
| Geografia 2 (Geografia Humana e Geopolítica) | 47 | 8 | 18 | 12 | 9 | 0 | 8 | 27 | 12 |
| História Geral | 50 | 2 | 18 | 15 | 14 | 1 | 2 | 33 | 15 |
| História do Brasil | 48 | 8 | 18 | 18 | 4 | 0 | 8 | 22 | 18 |
| História da Arte | 35 | 1 | 10 | 14 | 7 | 3 | 1 | 20 | 14 |
| Literatura | 41 | 8 | 15 | 13 | 5 | 0 | 8 | 20 | 13 |
| Inglês | 39 | 4 | 5 | 12 | 16 | 2 | 4 | 23 | 12 |
| Espanhol | 40 | 5 | 5 | 6 | 12 | 12 | 5 | 29 | 6 |
| Tecnologia da Informação e Comunicação / Ed. Física | 36 | 9 | 12 | 10 | 5 | 0 | 9 | 17 | 10 |
| Gramática | 36 | 0 | 12 | 13 | 9 | 2 | 0 | 23 | 13 |
| Interpretação e Produção Textual | 49 | 19 | 19 | 10 | 1 | 0 | 19 | 20 | 10 |
| **Total** | **941** | **115** | **336** | **259** | **195** | **36** | **129** | **553** | **259** |

Notas de leitura da tabela: Interpretação/Redação concentra peso 5
porque interpretação lidera Linguagens e cada competência da redação
vale 200 pontos; Espanhol/Inglês concentram 2/1 porque a prova é de
compreensão de texto e o cronograma detalha muita gramática/vocabulário
isolado; História da Arte tem o dado mais fraco (só "artes visuais" da
área), por isso 14/35 neutros.

## Validação

Script de conferência (rodado na geração): JSON válido; conjunto de
chaves de `weights` idêntico ao conjunto de `topics[].id` do cronograma
(941/941, sem sobra nem falta); todo `weight` inteiro em 1–5; toda
`basis` não vazia; `basis == "neutro"` implica peso 3.

## Limitações

- Classificações dos levantamentos divergem; onde divergem (filosofia
  antiga × contemporânea, espanhol, gêneros textuais), o peso usa a
  convergência (tema frequente em pelo menos uma) e a divergência está
  registrada na `basis`/neste doc.
- Peso 2/1 derivado não significa "não cai": significa apenas que o
  recorte não está entre as frentes frequentes medidas.
- Revisar quando saírem levantamentos pós-ENEM 2026 ou nova matriz do
  Inep; regenerar mantendo `schemaVersion` ou incrementando se o formato
  mudar.
