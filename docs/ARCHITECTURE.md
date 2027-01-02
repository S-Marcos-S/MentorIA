# Arquitetura do Aplicativo MentorIA

## Visão Geral
O **MentorIA** é um aplicativo Android nativo desenvolvido em **Kotlin** e **Jetpack Compose (Material 3)** com arquitetura orientada a recursos (*feature-first*) e padrão **MVVM + Unidirectional Data Flow (StateFlow)**.

O aplicativo adota o modelo **Offline-First com conteúdo no Cloudflare R2 e reserva no GitHub**: todas as aulas (texto editorial, áudio/roteiro TTS, mapa mental interativo, flashcards e questões comentadas) são versionadas em `content/` no repositório GitHub, sincronizadas para o bucket público Cloudflare R2 `mentoria-content` por `scripts/sync_content_to_r2.py` e indexadas por `content/manifest.json`; o aplicativo baixa primeiro do R2 e cai automaticamente para o GitHub (branch configurada, depois `main`, e a release de áudios) se o R2 falhar. Cada aula pode ser baixada integralmente com um toque para acesso 100% offline.

## Stack Tecnológica
- **Linguagem:** Kotlin `2.0.20`
- **UI & Animações:** Jetpack Compose (`BOM 2024.09.03`), Material 3, Navigation Compose (`2.8.2`) com transições de tela animadas bidirecionais (saída e entrada simultâneas via `slideIntoContainer` / `slideOutOfContainer` + `fadeIn` / `fadeOut`), navegação fluida por deslize horizontal entre abas principais (`HorizontalPager`) e gesto de puxar para atualizar (`PullToRefreshBox`)
- **Tema Editorial Minimalista:**
  - **Tema Escuro AMOLED:** fundo 100% preto puro (`#000000`), cartões `#0A0A0C` com bordas estilizadas por cor tema de matéria (`borderColor`, `borderWidth`), acento azul `#6EA8FF`
  - **Tema Claro Editorial:** fundo branco acinzentado `#E9ECF1` para os cartões brancos `#FFFFFF` se destacarem, com sombra suave e acento azul `#2563EB`; padrão Sistema em novas instalações, seletor Sistema/Claro/Escuro no Perfil
- **Rede & Serialização:** OkHttp `4.12.0` + Kotlinx Serialization `1.7.3`
- **Áudio & Podcast Humanizado:** Media3 ExoPlayer `1.4.1` reproduzindo episódios em formato **Podcast de 2 apresentadores (Clara & Lucas)** sintetizados pelo motor híbrido no GitHub Actions (**Google Gemini Flash TTS Multi-Speaker** quando `GEMINI_API_KEY` está configurada, com fallback automático gratuito e ilimitado para **`edge-tts` 2 vozes — `pt-BR-ThalitaMultilingualNeural` + `pt-BR-AntonioNeural`** mixados via `ffmpeg` com pausas naturais e normalização `-16 LUFS`), além de fallback offline via Android `TextToSpeech` (`pt-BR`) e identificação visual dos falantes na transcrição sincronizada (destaque ponderado pelo tempo de fala de cada parágrafo, com rolagem automática durante a reprodução)
- **Videoaulas Integradas:** Reprodutor oficial **YouTube IFrame Player** (`youtube-nocookie.com/embed`) via `WebView` sob demanda (sem bloqueio de anúncios, respeitando os Termos do YouTube e os criadores), com miniatura prévia via Coil, lista de videoaulas verificadas (`videos.json`), tela cheia horizontal via `WebChromeClient.onShowCustomView` (paisagem, barras do sistema ocultas, voltar restaura), atalho para abrir no app do YouTube e busca automática como alternativa
- **Imagens:** Coil Compose `2.7.0` (suporte a imagens didáticas/fórmulas nas aulas e em flashcards, com cache offline)
- **Otimização de APK:** R8 (`isMinifyEnabled = true`, `isShrinkResources = true`) com regras em `app/proguard-rules.pro`
- **Atualizações In-App:** Verificação via GitHub Releases API (canal estável e canal beta opcional) com download e instalação nativa via `FileProvider`
- **Persistência Local:** Armazenamento atômico por aula em `filesDir/offline_lessons/<lessonId>/` + progresso/SRS/preferências em `filesDir/user_progress.json`
- **CI/CD:** GitHub Actions (`.github/workflows/build.yml` para testes unitários + APK/Releases e `.github/workflows/update-content-manifest.yml` para indexação automática de novas aulas)

## Estrutura de Pacotes (`com.mss.mimesis`)

```text
app/src/main/java/com/mss/mimesis/
├── MentorIaApplication.kt             # Inicialização do AppContainer (injeção de dependências leve)
├── MainActivity.kt                    # Activity principal edge-to-edge + aplicação de tema dinâmico (AMOLED/Claro)
├── data/
│   ├── audio/
│   │   └── LessonAudioController.kt   # Player unificado: Media3 ExoPlayer + fallback automático Android TTS
│   ├── local/
│   │   ├── OfflineStorageManager.kt   # Download/leitura/remoção atômica de pacotes completos de aulas offline
│   │   └── ProgressStore.kt           # Persistência atômica de progresso, respostas de questões, SRS, tema e canal beta
│   ├── model/
│   │   ├── ConceptWikiModels.kt       # Modelos @Serializable de conceitos enciclopédicos e normalizador fonético
│   │   └── ContentModels.kt           # Modelos @Serializable do manifesto, aulas, vídeos, mapas, flashcards, questões e estado
│   ├── remote/
│   │   └── GitHubContentClient.kt     # Cliente HTTP de conteúdo: R2 primário, GitHub Raw/release como fallback
│   ├── repository/
│   │   └── StudyRepository.kt         # Fonte única da verdade (seed em assets + cache + R2/GitHub + índice wiki de conceitos)
│   └── update/
│       └── AppUpdateManager.kt        # Verificação de releases (estável/beta), download de APK e instalação via FileProvider
└── ui/
    ├── components/
    │   ├── ConceptWikiBottomSheet.kt  # ModalBottomSheet AMOLED com resumo de conceito enciclopédico e atalho para aula
    │   ├── EditorialComponents.kt     # Cartões com borda fina, pills anti-quebra de linha, links wiki via LinkAnnotation e Markdown
    │   ├── LatexParser.kt             # Parser LaTeX puro ($...$ inline, $$...$$ bloco) tolerante a falhas, com fallback legível
    │   ├── MathText.kt                # Texto do aluno com matemática nativa em Compose (frações, raízes, scripts, gregas) seguindo tema e fonte
    │   ├── NewLessonsBanner.kt        # Notificação interna flutuante com auto-fechamento informando novas aulas desde a última visita
    │   ├── PathCards.kt               # Caminhos de estudo (ENEM, Fundamental, Médio, CNH, Concursos, Matérias) e cards com foto à direita
    │   └── SoftGlassBottomBar.kt      # Menu inferior flutuante com efeito Liquid Glass real (AGSL RuntimeShader API 33+ com refração SDF, dispersão cromática e borda Fresnel; fallback BlurEffect API 31-32 e vidro translúcido API 26-30)
    ├── navigation/
    │   ├── MentorIaNavHost.kt         # Grafo raiz + HorizontalPager (Início/Praticar/Progresso/Perfil) com pilhas independentes por aba, menu soft glass e rotas em tela cheia
    │   └── TabNavigationState.kt      # Pilhas imutáveis por aba (TabBackStack) e resolução determinística do botão voltar entre abas
    ├── screens/
    │   ├── HubScreen.kt               # Início personalizado (trilhas escolhidas e matérias individuais selecionadas sob Matérias, com progresso, próxima aula e Personalizar no topo) e tela de trilha
    │   ├── OnboardingScreen.kt        # Boas-vindas aprovadas (Stitch 30/12/2026): boas-vindas sem cadastro, objetivos múltiplos (ENEM/vestibular/concursos/inglês/conhecimentos), personalização encadeada por objetivo, "Monte do seu jeito" com aulas puladas (skippedLessonIds, reversível na trilha, fora da próxima aula e sem contar como concluída), resumo da trilha pronta; refazer pelo perfil (personalize, pré-preenchido, preserva trilhas fora dos objetivos)
    │   ├── ProgressProfileScreen.kt   # Aba Progresso (estatísticas reais + Revisar/Offline) e aba Perfil (trilhas + configurações)
    │   ├── HomeScreen.kt              # Aba Aulas: Continuar, busca, filtros de categoria, matérias com fotos e pull-to-refresh
    │   ├── SubjectDetailScreen.kt     # Lista de aulas com botão de download da matéria no cabeçalho superior e pull-to-refresh
    │   ├── LessonHubScreen.kt         # Hub unificado da aula com 6 abas (Texto, Áudio, Vídeos, Mapa, Cards, Questões) e botão Offline
    │   ├── LessonTextTab.kt           # Leitura editorial com ajuste de fonte, imagens didáticas e bloco Pontos-chave
    │   ├── LessonAudioTab.kt          # Player minimalista, ondas animadas, velocidade e transcrição interativa
    │   ├── LessonVideosTab.kt         # Aba de videoaulas do YouTube com player oficial embutido, playlist verificada e busca fallback
    │   ├── LessonMindMapTab.kt        # Mapa mental interativo com pan/pinch-zoom e ramos expansíveis
    │   ├── LessonFlashcardsTab.kt     # Flashcards com flip 3D animado, imagens e avaliação SRS (Difícil/Bom/Fácil)
    │   ├── LessonQuizTab.kt           # Questões comentadas com feedback imediato e resumo de desempenho
    │   ├── ReviewScreen.kt            # Central de revisão rápida (estatísticas, flashcards e questões)
    │   ├── OfflineScreen.kt           # Gerenciador de aulas baixadas e espaço ocupado no dispositivo
    │   └── SettingsScreen.kt          # Configurações: tema Sistema/Claro/Escuro, atualizações in-app, canal beta e sync
    ├── theme/
    │   ├── Theme.kt                   # Paletas Editorial Light e AMOLED Pure Black (#000000)
    │   └── Type.kt                    # Escala tipográfica editorial limpa
    └── viewmodel/
        ├── MainViewModel.kt           # Estado global: catálogo, busca, filtros, tema, novas aulas, updates, downloads e progresso
        └── LessonViewModel.kt         # Estado da aula ativa: carregamento offline/remoto, áudio, vídeos, quiz e flashcards
```

## Fluxo de Dados (Offline-First)
1. Ao abrir o aplicativo (ou retornar do segundo plano via `ON_RESUME`), `MainViewModel` carrega o manifesto local em cache/assets e sincroniza com o R2 (fallback GitHub). `NewLessonsDetector` compara os IDs do catálogo atual com `seenLessonIds` salvos em `ProgressStore`: qualquer aula nova acumulada desde a última visita dispara `NewLessonsBanner`, adiciona os IDs a `unreadNewLessonIds` e exibe o selo visual **"Nova"** nas matérias e aulas correspondentes. Assim que cada aula inédita é aberta ou estudada, o selo é removido automaticamente em tempo real.
2. Ao abrir uma aula em `LessonHubScreen`, o repositório verifica primeiro `OfflineStorageManager`: se a aula estiver baixada, abre 100% do disco local sem rede (incluindo imagens didáticas, áudio e metadados de `videos.json`); caso contrário, busca os recursos sob demanda do R2, com fallback automático para o GitHub.
3. Ao tocar em **Baixar**, `StudyRepository.downloadLesson` baixa todos os recursos presentes na aula (`lesson.md`, `voice.md`, áudio, imagens em `images/`, `mindmap.json`, `flashcards.json`, `questions.json` e `videos.json`) exibindo progresso em tempo real e registrando a aula no índice offline local. Os vídeos do YouTube são reproduzidos sob demanda online via player oficial embutido.
4. `AppUpdateManager` consulta periodicamente a GitHub Releases API respeitando a preferência **Receber atualizações beta** (`receiveBetaUpdates`), baixa o APK para o cache local (`cache/updates/`) e dispara o instalador nativo do Android via `FileProvider`.
5. O cronograma ENEM completo fica versionado em `content/curriculum/cronograma_enem.json` e `content/curriculum/progress.json`, alimentando a geração recorrente de aulas completas (texto progressivo, áudio neural em `media-audio-v1`, imagens científicas/fórmulas, videoaulas verificadas do YouTube, mapa mental, flashcards e questões).
6. **Navegação Conceitual em Dois Níveis (Glossário e Aulas Dedicadas):** Na aba de texto das aulas (`LessonTextTab`), apenas palavras que representam conceitos reais recebem links interativos `LinkAnnotation.Clickable`. O sistema diferencia automaticamente:
   - **Nível 1 (Conceitos Rápidos, ex: "massa", "densidade", "pH"):** O BottomSheet AMOLED abre de baixo para cima exibindo o significado e aplicação direta com botão "Entendido", sem precisar de uma aula inteira ou tirar o foco do aluno.
   - **Nível 2 (Temas Abrangentes, ex: "Ciclo Celular", "Mitose"):** O BottomSheet exibe o resumo e o botão primário "Entrar na aula completa", permitindo navegação enciclopédica direta entre aulas completas.
   - **Fila Gradual de Conceitos (`concept_queue.json`):** Em cada sincronização, novos termos identificados nas aulas entram na fila para virarem micro-aulas simplificadas (texto + podcast + 3-5 flashcards + 2-3 questões, sem mapas mentais).

## Permissões Android
- `android.permission.INTERNET` — sincronização do manifesto, download de aulas, reprodução de videoaulas do YouTube e verificação de atualizações no GitHub.
- `android.permission.ACCESS_NETWORK_STATE` — detecção de conectividade para modo offline transparente e aviso na aba de vídeos.
- `android.permission.REQUEST_INSTALL_PACKAGES` — instalação de atualizações do APK baixadas diretamente pelo aplicativo via `FileProvider`.
- `android.permission.POST_NOTIFICATIONS` — lembretes tranquilos no horário escolhido da rotina de estudos (Android 13+).
- `android.permission.RECEIVE_BOOT_COMPLETED` — reagendamento automático do próximo lembrete após reinicialização ou troca de fuso/horário do aparelho.

## Provas anteriores do ENEM

- `content/exams/enem/index.json` lista as edições oficiais disponíveis; cada ano vive em `content/exams/enem/<ano>/` com `dia-1.json`, `dia-2.json`, `redacao.json` e `images/` (recortes do caderno oficial para questões com imagem/fórmula).
- O app baixa índice e questões pelo mesmo canal de conteúdo (R2 com fallback GitHub), então novos anos entram só como conteúdo, sem nova versão do app.
- Na tela Praticar, o simulado do ENEM oferece "Provas anteriores" (ano + 1º/2º dia + língua estrangeira no 1º dia) e "Treino por dificuldade". Questões anuladas pelo INEP não contam contra o aluno; o resultado entra no Progresso identificado como prova anterior.

## Trilha de Inglês (28/12/2026)
- Curso separado do ENEM: faixas (Iniciantes A1 → Avançado C1) de níveis numerados, progressão em ordem fixa com nós de aula/vídeo/minigame/desafio de escrita (ditado)/prova de fechamento/desafio/podcast (avançados), mapa de baixo para cima e bloco de imagem no desafio de nível.
- Conteúdo NO SERVIDOR, como o restante do MentorIA: `content/english/course.json` e áudios em `content/english/audio/` (voz feminina oficial, 64 kbps mono; lento via velocidade de reprodução 0.55x), servidos pelo R2 primário com fallback GitHub Raw e cache no aparelho. Nada do conteúdo de inglês é embutido no APK.
- Telas em `ui/screens/english/EnglishScreens.kt` (home com cards palavras dominadas/CEFR/revisão, faixa com todos os níveis, mapa, aula completa em etapas — palavras, explicação, prática guiada, diálogo/shadowing, autoavaliação 0–5 —, vídeo do nível com embed oficial do YouTube fora de paywall, prova de fechamento das 4 habilidades com resultado e recuperação por habilidade, resultado do nível, revisão SRS, minigame Ouça e escolha, ditado com player completo (-5s/+5s, velocidade, transcrição sob demanda, palavras erradas salvas como dificuldade de escrita e puxadas para a revisão SRS), desafio, nivelamento, podcast estrutural). Banco individual de vocabulário + SRS + resultados de prova em `UserProgress.english`; CEFR calculado por palavras dominadas com evidência objetiva, nunca inflado. Sem ofensiva/XP.
- **Rotina semanal de idiomas (02/01/2027):** `data/routine/LanguageRoutineEngine.kt` e `ui/screens/english/EnglishRoutineScreens.kt` permitem configurar dias da semana, tempo editável por dia, horário do lembrete e nível alvo opcional (A2–C1) com previsão de chegada, além da tela de hoje (aula do dia + revisão SRS encaixada na carga do dia) usando o mesmo modelo `RoutinePlan` (`RoutineKind.LANGUAGE`) sincronizado via D1.
- **Progresso e lembretes (02/01/2027):** `ui/components/FrequencyComponents.kt` só marca um dia como estudado quando há pelo menos uma aula concluída (`lessonsCompleted > 0`), exibindo um mapa mensal navegável por todos os meses do ano com estado parcial (cor fraca) e meta cumprida (cor forte + símbolo de concluído). `data/routine/StudyReminderScheduler.kt` agenda avisos tranquilos via `AlarmManager` no horário escolhido e suprime a notificação quando o aluno já estudou no dia.

## Conta e sincronização (28/12/2026)
- Backend em `backend/auth-worker/` (Cloudflare Worker + D1 `mentoria-accounts`, URL `https://mentoria-auth.mentoria-app.workers.dev`): cadastro/login e-mail+senha, login Google (validação JWKS no servidor), sessões com refresh rotativo, sync de progresso por item com `updatedAt`, recuperação de senha e exclusão de conta no app e na página web `/delete-account`.
- App: `data/auth/AuthRepository.kt` (refresh token criptografado com Android Keystore, access token só em memória) e `ui/screens/auth/AuthScreens.kt` (entrada conforme Stitch, e-mail, cadastro, recuperação, área da conta no Perfil). Modo visitante continua local-first; ao criar conta o progresso local migra e passa a sincronizar.
- Segurança documentada em `backend/auth-worker/SECURITY.md`.
