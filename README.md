# MentorIA

Aplicativo Android nativo em **Kotlin + Jetpack Compose** focado em estudos com aulas escritas, aulas em voz (áudio + TTS), mapas mentais interativos, flashcards e questões comentadas — com interface **editorial minimalista**, tema **claro** e tema **escuro 100% preto (AMOLED)**, e **download offline completo por aula**.

## Recursos Principais
- **5 modos de estudo por aula:** Texto editorial, Áudio/Voz (ExoPlayer + leitura automática TTS), Mapa Mental interativo (pinch-zoom e ramos expansíveis), Flashcards com flip 3D e avaliação, e Questões comentadas com feedback instantâneo.
- **Offline-First:** Baixe qualquer aula completa (ou a matéria inteira) com um toque para estudar sem internet.
- **Conteúdo Dinâmico via GitHub:** Novas aulas geradas por IA enviadas para `content/subjects/` atualizam automaticamente `content/manifest.json` via GitHub Actions e aparecem no app sem precisar gerar novo APK.
- **Biblioteca Inicial Integrada:** Mais de 340 aulas, 11.300 flashcards, 336 mapas mentais, aulas em voz e 1.020 questões comentadas importadas de `Estudos-para-concursos`.

## Documentação
- [Arquitetura do Projeto](docs/ARCHITECTURE.md)
- [Formato de Conteúdo e Ingestão de Aulas por IA](docs/CONTENT_FORMAT.md)
- [Diretrizes de Desenvolvimento](GEMINI.md)
