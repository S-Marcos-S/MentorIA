# Diretrizes e Regras do Projeto MentorIA

## Regra Obrigatória: Validação Prévia em Branch de Testes (Proteção da Branch Main)
Para evitar poluir a branch `main` com commits que possam quebrar a compilação ou falhar na geração de APKs:
- **Toda alteração de código ou que envolva nova build deve ser testada primeiro na branch `test`:** É estritamente proibido enviar commits de novas implementações ou correções diretamente para a `main` sem validação prévia.
- **Commits triviais ou de documentação pura:** Mudanças que afetam apenas documentação (`README.md`, `docs/`, etc.) ou atualização pura de conteúdo de aulas (`content/`) que não alteram código do aplicativo nem disparam nova build de APK podem ser commitadas normalmente (veja a regra abaixo).
- **Fluxo de Trabalho Obrigatório para Builds:**
  1. Desenvolva as mudanças e utilize a branch de testes (`git checkout -b test` ou `git switch test`).
  2. Faça o bump de versão em `app/build.gradle.kts` e atualize `CHANGELOG_LATEST.md` (e `app/src/main/assets/CHANGELOG_LATEST.md`).
  3. Realize o commit contendo a versão na mensagem e faça o push para a branch `test` (`git push origin test`).
  4. O GitHub Actions executará automaticamente o workflow de build (compilação e testes unitários) e publicará uma nova release de teste (`Pre-release` no GitHub).
  5. Acompanhe a execução da build até a conclusão (`gh run watch`). Caso ocorra qualquer falha, investigue e corrija na própria branch `test`.
  6. **PERGUNTA OBRIGATÓRIA AO USUÁRIO APÓS BUILD DE TESTE:** Após a build ser feita com sucesso na branch `test` e a release de teste estar disponível, **o agente DEVE SEMPRE perguntar ao usuário** se deseja subir as alterações para a branch `main` e lançar uma release estável oficial. NUNCA faça o merge ou push para a `main` automaticamente sem a confirmação explícita do usuário.
  7. **SOMENTE APÓS A CONFIRMAÇÃO DO USUÁRIO:** promova as alterações para a branch `main`, incremente para a próxima versão pública oficial `X.(Y+1).0` (ou `(X+1).0.0` se Y=9), incremente o `versionCode`, consolide o `CHANGELOG_LATEST.md` e envie o push para gerar a Release e APK oficial estável:
     ```bash
     git checkout main
     git merge test
     # Set next public versionName X.Y.0 and increment versionCode in app/build.gradle.kts
     # Update CHANGELOG_LATEST.md and app/src/main/assets/CHANGELOG_LATEST.md
     git commit -am "release: vX.Y.0"
     git push origin main
     # Sync test branch with main
     git checkout test
     git merge main --ff-only
     git push origin test
     ```

## Regra Obrigatória: Estratégia Padronizada de Versionamento (Releases Públicas vs. Builds de Teste)
Para garantir clareza entre releases estáveis para o público e builds de teste beta, adota-se rigorosamente a convenção:
- **Releases Públicas na Branch `main` (Sempre terminadas em `.0`):**
  - Formato estrito: `X.Y.0` (exemplo: `0.1.0`, `0.2.0`, `1.0.0`, `1.1.0`, etc.).
  - A cada nova release pública na `main`, incrementa-se o dígito menor (*minor*): `1.1.0` -> `1.2.0` -> `1.3.0` ... -> `1.9.0`.
  - **Virada para Versão Maior (*major*):** Ao atingir a versão `X.9.0`, a próxima release pública salta obrigatoriamente para `(X+1).0.0` (reiniciando minor e patch para `0`).
  - Releases na `main` geram tags como `vX.Y.0` e a tag flutuante `latest`, sendo publicadas como releases oficiais (`prerelease: false`).
- **Builds de Teste na Branch `test` (Sempre incrementando o patch `Z >= 1`):**
  - Formato estrito: `X.Y.Z` onde `Z >= 1` (exemplo: partindo de `0.1.0`, as builds de teste em `test` serão `0.1.1`, `0.1.2`, `0.1.3`, etc.).
  - As tags no GitHub Actions na branch `test` recebem o sufixo `-beta` (exemplo: `v0.1.1-beta`) e são marcadas como `prerelease: true`.
  - NUNCA use terminação `.0` para builds na branch `test`.
- **Transição e Promoção de `test` para `main` (Release Oficial):**
  1. Quando as builds de teste forem validadas e o usuário aprovar a publicação oficial:
  2. Calcula-se a próxima versão pública na `main`: se a última foi `X.Y.0`, a nova será `X.(Y+1).0` (ou `(X+1).0.0` se `Y = 9`).
  3. Incrementa-se o `versionCode` (`versionCode = max(main, test) + 1`).
  4. Consolida-se o `CHANGELOG_LATEST.md` (e `app/src/main/assets/CHANGELOG_LATEST.md`).
  5. Commita-se com a mensagem contendo a versão (ex: `release: vX.Y.0`) e faz-se o push para a branch `main`.
  6. Acompanha-se a execução do workflow `build.yml` na `main` até a publicação com sucesso.
  7. Sincroniza-se a branch `test` com a `main` (`git checkout test && git merge main --ff-only && git push origin test`) para que o próximo ciclo de testes parta de `X.Y.0` e sua primeira build de teste seja `X.Y.1`.

## Regra Obrigatória: Bump de Versão/Release Apenas para Mudanças Relevantes (Proibido para Mudanças Triviais)
- **Mudanças Triviais ou Apenas de Conteúdo (NÃO gerar build de APK):**
  - Para alterações que não alteram o código do aplicativo — como edições em documentação (`README.md`, `docs/`), comentários no código, formatação, correção de digitação, `.gitignore`, scripts auxiliares ou adição/edição de aulas em `content/`:
    - **NUNCA** faça bump de versão (`versionCode` e `versionName` em `app/build.gradle.kts`).
    - **NUNCA** altere o `CHANGELOG_LATEST.md`.
    - **NUNCA** inclua número de versão na mensagem do commit.
    - Faça apenas um **commit normal** (exemplo: `content: add biology genetics lesson` ou `docs: update architecture guide`).
    - Como o workflow `build.yml` (`check-version`) só dispara a compilação do APK se detectar um padrão de versão na mensagem do commit, sem a versão ele pula a build de APK automaticamente (enquanto o workflow `update-content-manifest.yml` atualiza o índice de aulas automaticamente).
- **Mudanças Relevantes no Aplicativo (GERAR build):**
  - Sempre que for realizado um commit que traga uma **nova funcionalidade/feature**, **correção de bug real**, **refatoração funcional** ou **mudança visual direta no aplicativo**:
    - **DEVE-SE** incrementar o número de versão (`versionCode` e `versionName` em `app/build.gradle.kts`).
    - **DEVE-SE** atualizar `CHANGELOG_LATEST.md` (e `app/src/main/assets/CHANGELOG_LATEST.md`).
    - **OBRIGATORIAMENTE** incluir o número da versão na mensagem do commit (exemplo: `feat: v0.1.1 initial MentorIA study app`).
    - Seguir rigorosamente o fluxo de validação prévia na branch `test` antes da `main`.

## Regra Obrigatória: Changelogs Profissionais, Resumidas e Sem Informações Desnecessárias
Sempre que forem realizadas novas implementações, correções ou modificações no código, o arquivo `CHANGELOG_LATEST.md` na raiz do projeto (e seu espelho em `app/src/main/assets/CHANGELOG_LATEST.md`) **DEVE** ser atualizado antes de efetuar o commit e disparar a build do GitHub Actions.
- **Tom Profissional e Focado no Usuário:** As changelogs **DEVEM SER PROFISSIONAIS, LIMPAS E OBJETIVAS**, escritas em linguagem clara voltada para quem usa o aplicativo.
- **Zero Informações Desnecessárias:** É **estritamente proibido** incluir detalhes internos de implementação, nomes de classes/arquivos/funções/variáveis, números de commits ou explicações técnicas prolixas.
- **Formato Estrito:** Mantenha tópicos curtos, diretos e compactos, destacando apenas novidades visíveis, melhorias de desempenho percebidas e correções relevantes para o usuário final.

## Regra Obrigatória: Proibição Estrita de Builds Locais e Gradle
NUNCA faça build local nem execute comandos `./gradlew` (tais como `./gradlew assembleDebug`, `./gradlew compileDebugKotlin`, `./gradlew build`, etc.) no ambiente local. A compilação, testes unitários e geração dos APKs são SEMPRE e EXCLUSIVAMENTE realizados pelo GitHub Actions.

O ambiente local destina-se apenas à edição de arquivos, análises estáticas de código, scripts de conteúdo, git e commits.

## Regra Obrigatória: Verificação Rigorosa e Estrita de Importações (Zero Tolerância para Imports Ausentes)
Sempre que qualquer arquivo de código for criado ou editado e utilizar qualquer classe, objeto, função, extensão ou recurso externo (como `R.string`, componentes Compose, ícones Material, utilitários, etc.), **DEVE-SE OBRIGATORIAMENTE conferir a lista de imports do topo do arquivo** antes de salvar e commitar.
- **Tolerância Zero:** Erros por falta de importação são inaceitáveis. Toda referência externa introduzida precisa ter seu respectivo `import` explicitamente verificado e confirmado no topo do arquivo.

## Regra Obrigatória: Acompanhamento de Builds do GitHub Actions
Sempre que for realizado um commit/push que inicie uma build no GitHub Actions, a execução do workflow **DEVE OBRIGATORIAMENTE ser acompanhada até o final** (via API do GitHub ou `gh run watch`) para verificar se a compilação, os testes unitários e a geração da Release/APK foram concluídos com sucesso (`completed` / `success`). Caso ocorra qualquer falha (`failure`), a causa do erro deve ser inspecionada e corrigida imediatamente.

## Regra Obrigatória: Idioma Padrão em Workflows, Commits e Comentários de Código (Somente em Inglês)
- **Workflows do GitHub Actions:** Nomes de workflows, jobs, steps, variáveis e descrições nos arquivos `.github/workflows/*.yml` devem ser escritos estritamente em inglês.
- **Mensagens de Commit:** Todas as mensagens de commit (incluindo escopos convencionais como `feat:`, `fix:`, `chore:`, `refactor:`, `docs:`, `ci:`, `content:`) devem ser escritas obrigatoriamente e exclusivamente em inglês.
- **Comentários no Código:** Todos os comentários em arquivos de código-fonte (Kotlin, Gradle scripts, Python, etc.) devem ser escritos unicamente em inglês técnico.

## Regra Obrigatória: Atualização Contínua do Arquivo de Arquitetura (`docs/ARCHITECTURE.md`)
Sempre que houver mudanças na estrutura do projeto — como criação, remoção ou renomeação de arquivos, pacotes, telas, serviços, componentes, fluxos de dados, decisões arquiteturais ou permissões — o arquivo `docs/ARCHITECTURE.md` **DEVE SEMPRE ser atualizado** para refletir fielmente a arquitetura atual do aplicativo.

## Regra Obrigatória: Padrão Visual e UX do MentorIA
- **Tema Escuro AMOLED Puro:** O fundo principal do tema escuro deve ser sempre 100% preto (`#000000`), nunca cinza.
- **Minimalismo e Zero Quebra de Linha em Controles:** Evite textos desnecessários na interface. Todos os botões, chips, abas e rótulos de navegação devem caber confortavelmente em linha única (`maxLines = 1`, `softWrap = false`) sem cortes ou quebras de linha indesejadas.
- **Conteúdo Dinâmico e Offline-First:** Toda aula (texto, áudio/TTS, imagens didáticas, mapa mental, flashcards e questões) deve vir da estrutura padronizada em `content/` hospedada no GitHub e suportar download local completo por aula para estudo sem internet.

## Memória do Cronograma ENEM e Geração Automática de Aulas
- **Catálogo completo salvo em:** `content/curriculum/cronograma_enem.json` (22 matérias, 941 tópicos, 112 temas de redação e 21 filmes de repertório — fonte: *Cronograma de Estudos ENEM — Felipe Araujo*) e resumo em `docs/CURRICULUM_ENEM.md`.
- **Fila e progresso:** `content/curriculum/progress.json` (controlada pelos scripts `scripts/next_lesson_topic.py` e `scripts/mark_lesson_done.py`), seguindo estritamente a ordem do PDF (Biologia 1 → Biologia 2 → Física 1 → Física 2 → Química 1 → Química 2 → Matemática 1–3 → Filosofia → Sociologia → Geografia 1–2 → História Geral → História do Brasil → História da Arte → Literatura → Inglês → Espanhol → TIC/Ed. Física → Gramática → Interpretação e Produção Textual).
- **Verificação obrigatória anti-duplicação antes de criar aulas novas:** Antes de criar qualquer nova aula, **SEMPRE** consulte `scripts/next_lesson_topic.py` (que varre automaticamente todo o catálogo em `content/subjects/` procurando aulas existentes sobre o mesmo assunto). Quando o tema já existir em uma aula anterior (`action: "upgrade_existing"`), **NUNCA duplique a aula**: melhore e complemente a própria aula existente (preservando os flashcards originais do usuário, reescrevendo `lesson.md` em padrão editorial profundo, adicionando `voice.md` em narração de voz única, `images/`, `videos.json` verificados e ampliando `questions.json` para 12–15 questões ENEM). Crie aulas novas apenas para conteúdos ainda ausentes ou sub-partes complementares dentro da matéria unificada (`unifiedSubjectId`).
- **Revisão gradual e auditoria rigorosa das aulas existentes:** A cada pack de sincronização (5 em 5 horas), 1 dos 3 subagentes paralelos é dedicado à revisão gradual das aulas já presentes no catálogo via `scripts/next_legacy_review_batch.py --count 3`: reescreve `lesson.md` em texto editorial claro e profundo, faz **verificação rigorosa de todas as questões e gabaritos (`answerIndex` e explicação)** corrigindo qualquer erro ou ambiguidade e ampliando para 12–15 questões, preserva os flashcards originais, adiciona aula em voz narrada (voz única), 2–3 vídeos verificados do YouTube e marca `"reviewVersion": 1` no `meta.json`. Toda aula modificada ou criada deve passar por `scripts/validate_lesson_quality.py` antes do commit.
- **Áudios Definitivos via Muse:** As aulas geradas e revisadas **NÃO precisam ter o arquivo de áudio (`.mp3`) sintetizado de imediato**, pois o áudio definitivo de alta qualidade será trazido pelo usuário diretamente do **Muse**. O agente deve garantir a entrega do roteiro completo, dinâmico e humanizado em `voice.md` e manter `"audioUrl": null` e `"audioDurationSeconds": null` no `meta.json` até a importação dos áudios correspondentes.

## Regra Obrigatória: Fontes em Toda Aula (26/12/2026)
- Toda aula criada ou revisada traz, no fim do `lesson.md`, após `## Pontos-chave`, uma seção curta `## Fontes` com 3–5 referências reais e verificadas, oficiais ou consagradas conforme o tema (ex.: BNCC, INEP/Matriz do ENEM, Planalto/CTB, CONTRAN, IBGE, Fiocruz, gramáticas de referência como Bechara e Cunha & Cintra, livros didáticos consagrados da área).
- Nunca referência ou link inventado: URL só entra se foi verificada na geração; na dúvida, citar a obra/órgão sem URL.
- Aulas existentes ganham a seção `## Fontes` quando forem revisadas (não é preciso varrer o catálogo de uma vez).
- O áudio NÃO lê a seção `## Fontes`: a narração termina nos Pontos-chave e a transcrição não inclui referências bibliográficas/links. Fontes são só para leitura na tela da aula.

## Regra Obrigatória: Conceitos Interativos e Fila Gradual de Micro-Aulas (`content/curriculum/concept_queue.json`)
- **Reflexão por Tema (Dois Níveis de Conceito):**
  1. **Nível 1 — Conceitos de Definição Rápida (Glossário Enciclopédico):** Palavras pontuais como *"massa"*, *"peso"*, *"densidade"*, *"soluto"*, *"pH"*, etc., NÃO precisam de uma aula inteira com aula em voz, mapas e dezenas de questões. Para estes termos, clicar no link abre um BottomSheet (`ModalBottomSheet` AMOLED que sobe de baixo para cima) mostrando o significado direto, aplicação no ENEM e contexto em poucas frases, com botão "Entendido" para o usuário continuar lendo sem perder o foco.
  2. **Nível 2 — Temas Abrangentes (Aulas Dedicadas Completas):** Temas complexos (ex: *"Ciclo Celular"*, *"Mitose e Meiose"*, *"Independência dos EUA"*) possuem aula dedicada. Ao clicar no conceito, o BottomSheet exibe o resumo da aula e o botão de ação primária **"Entrar na aula completa"**.
- **Apenas Termos com Aulas ou Definições Viram Links:** Textos em negrito que sejam mera ênfase visual (ex: "**Atenção:**", "**Importante:**", "**Passo 1:**") NUNCA devem ser transformados em links. Apenas conceitos catalogados no índice enciclopédico (`seed_concept_wiki_index.json`) recebem o link clicável.
- **Alimentação Gradual da Fila em Cada Sincronização:** Em cada ciclo de geração/revisão de aulas, o agente reflete sobre o texto produzido, extrai os conceitos-chave que cabem aulas dedicadas e adiciona esses termos à fila oficial em `content/curriculum/concept_queue.json`.
- **Formato das Micro-Aulas de Conceito da Fila:** Para conceitos da fila que receberem aulas, o formato é direto e conciso: texto explicativo profundo, aula em voz narrada (voz única), 3–5 flashcards e 2–4 questões pontuais (sem necessidade de mapas mentais complexos). Conforme cada aula for criada, o termo é marcado como concluído na fila e seu link no app passa a direcionar para a nova aula.


## Ordenação pedagógica das aulas (28/12/2026)
- O campo `order` do `meta.json` é a **posição pedagógica** da aula dentro da matéria (a ordem em que o aluno deve assistir, do início do conteúdo até o final), em passos de 10 — nunca apenas o número do tópico.
- Depois de gerar/revisar aulas e **antes** de `build_manifest.py`, rode `python3 scripts/order_lessons.py`: ele posiciona as curriculares pela ordem dos tópicos do cronograma (parte 1 → 2 → 3), ancora as legadas logo depois do tema equivalente e aplica as sequências pedagógicas das matérias só legadas. Aula nova sem âncora em matéria mista deve ganhar entrada em `LEGACY_ANCHORS` no script.

## Fórmulas — LaTeX é o formato oficial (29/12/2026, decisão do Marcos)
- Conteúdo usa LaTeX `$...$` inline e `$$...$$` em bloco; o app DEVE renderizar a matemática em todos os textos do aluno (aula, flashcards, questões, mapa mental). Não converter fórmulas para texto puro.
- Fórmula inválida cai para texto legível, nunca trava a tela.

## Transcrição sincronizada — timings medidos do áudio (30/12/2026)
- O destaque da transcrição segue `timings.json` (início de cada parágrafo do voice.md medido do áudio real por alinhamento forçado, `scripts/align_transcript_timings.py`), apontado por `timingsFile` no manifesto. Estimativa por peso de texto é só fallback — ela adiantava segundos em relação à voz.
- Nenhuma aula nova/revisada é publicada sem timings validados (`align_transcript_timings.py --check <id>`): contagem = parágrafos, monotônico, dentro da duração, desvio ≤8s da estimativa.

- **Aula em voz é narração de voz única, nunca podcast (regra do Marcos, 30/12/2026):** `voice.md` é narração contínua em parágrafos puros, sem nomes de locutores (Clara/Lucas), sem a palavra "podcast", sem saudação/despedida; `meta.voice` = "Aula em voz narrada" (ou "Voz feminina/masculina humanizada"). A transcrição exibida nunca mostra nome de locutor nem "Roteiro do Podcast". `scripts/validate_lesson_quality.py` reprova qualquer aula que viole isso (exceção: aulas cujo tema é o gênero podcast ou obra com nome no título). Vale para Muse, Antigravity e qualquer gerador.
- **Imagem publicada é requisito de aula pronta (regra do Marcos, 30/12/2026):** toda aula tem ao menos um diagrama em `images/` referenciado no `lesson.md`, presente em `imageFiles` do manifesto e sincronizado no R2 (URL pública 200). Diagramas são SVG e o app usa Coil com SvgDecoder. `build_manifest.py` inclui `.svg`; `validate_lesson_quality.py` reprova aula sem imagem referenciada/existente.
- **Elementos interativos dentro da aula em texto (diretriz do Marcos, 30/12/2026):** toda aula NOVA inclui 3 blocos interativos ao longo do texto (pergunta rápida, combinar termos×significados, verdadeiro/falso), só com conteúdo já apresentado antes do marcador. Formato em `docs/INTERACTIVE_LESSON_BLOCKS.md`: `interactive.json` + marcadores `[[interactive:id]]` no lesson.md; aulas antigas sem o arquivo seguem válidas. Visual conforme telas do Stitch aprovadas pelo Marcos em 30/12/2026.
