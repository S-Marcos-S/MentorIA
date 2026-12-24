# Formato de Conteúdo e Ingestão de Aulas por IA — MentorIA

Todas as aulas exibidas no **MentorIA** ficam hospedadas na pasta `content/` deste repositório e são descobertas dinamicamente pelo aplicativo através do índice `content/manifest.json`.

Sempre que uma nova aula gerada por inteligência artificial é enviada em um commit para `content/subjects/**`, o workflow automático `.github/workflows/update-content-manifest.yml` valida os arquivos e regenera `content/manifest.json` sem precisar compilar um novo APK.

## Estrutura de Pastas

```text
content/
├── manifest.json
└── subjects/
    └── <subject-slug>/
        ├── subject.json
        └── lessons/
            └── <lesson-slug>/
                ├── meta.json        # Obrigatório
                ├── lesson.md        # Opcional: aula escrita em Markdown + "## Pontos-chave" + "![legenda](images/...)"
                ├── voice.md         # Opcional: roteiro/transcrição para áudio neural ou legenda sincronizada
                ├── audio.mp3        # Opcional: áudio local ou campo audioUrl em meta.json (ex.: release media-audio-v1)
                ├── images/          # Opcional: fórmulas (.png) e diagramas didáticos referenciados em lesson.md
                ├── mindmap.json     # Opcional: mapa mental estruturado
                ├── flashcards.json  # Opcional: baralho de flashcards do tema
                ├── questions.json   # Opcional: banco de questões comentadas
                └── videos.json      # Opcional: videoaulas do YouTube verificadas via oEmbed
```

## Schemas dos Arquivos

### 1. `subject.json`
```json
{
  "id": "enem-biologia",
  "name": "Biologia",
  "category": "ENEM",
  "accentColor": "#3B5BDB",
  "order": 1
}
```

### 2. `meta.json`
```json
{
  "id": "bio-01-origem-da-vida",
  "title": "01 - Origem da Vida",
  "summary": "Biologia · Origem da Vida e Evolução",
  "order": 1,
  "durationMinutes": 8,
  "audioDurationSeconds": 436,
  "audioUrl": null,
  "tags": ["ENEM", "Biologia"]
}
```
*Nota: Se o áudio estiver hospedado externamente (ex.: GitHub Releases), preencha `audioUrl`. Caso o arquivo `audio.mp3` (ou `.m4a`/`.opus`) esteja dentro da própria pasta da aula, ele será detectado automaticamente.*

### 3. `mindmap.json`
```json
{
  "center": "Origem da Vida",
  "branches": [
    {
      "title": "Atmosfera Primitiva",
      "points": [
        "Composta por CH4, NH3, H2 e vapor d'água",
        "Ausência de oxigênio livre (O2)"
      ]
    }
  ]
}
```

### 4. `flashcards.json`
```json
[
  {
    "id": "card-01",
    "front": "O que propõe a hipótese heterotrófica?",
    "back": "Os primeiros seres vivos eram anaeróbios e obtinham energia por fermentação.",
    "image": null,
    "imageBack": null,
    "tags": ["origem-da-vida"]
  }
]
```

### 5. `questions.json`
```json
[
  {
    "id": "q-1",
    "topic": "Hipótese heterotrófica",
    "question": "Qual foi o primeiro processo metabólico segundo Oparin e Haldane?",
    "options": [
      "Fotossíntese oxigênica",
      "Respiração aeróbia",
      "Fermentação anaeróbia",
      "Quimiossíntese"
    ],
    "answerIndex": 2,
    "explanation": "Na atmosfera primitiva não havia oxigênio livre, tornando a fermentação o processo inicial."
  }
]
```

### 6. `videos.json`
```json
[
  {
    "videoId": "xkjOBXaBAhw",
    "title": "A Importância da Água para os Seres Vivos",
    "channel": "Biologia com Samuel Cunha",
    "summary": "Explica a estrutura polar da molécula de água, pontes de hidrogênio e o papel biológico da água nas células.",
    "thumbnailUrl": "https://img.youtube.com/vi/xkjOBXaBAhw/hqdefault.jpg"
  }
]
```
*Validação obrigatória: sempre verifique cada `videoId` com `python3 scripts/verify_youtube_videos.py <url_ou_id...>` para garantir que o vídeo existe e pode ser incorporado pelo YouTube IFrame Player oficial.*

## Regenerando o Manifesto Localmente (Opcional)

```bash
python3 scripts/build_manifest.py --repo-root . --sync-assets
```
