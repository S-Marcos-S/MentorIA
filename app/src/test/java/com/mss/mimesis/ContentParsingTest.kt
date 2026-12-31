package com.mss.mimesis

import androidx.compose.ui.graphics.Color
import com.mss.mimesis.data.model.ConceptWikiEntry
import com.mss.mimesis.data.model.ConceptWikiNormalizer
import com.mss.mimesis.data.model.ContentManifest
import com.mss.mimesis.data.model.InteractiveData
import com.mss.mimesis.data.model.LessonItem
import com.mss.mimesis.data.model.LessonProgress
import com.mss.mimesis.data.remote.GitHubContentClient
import com.mss.mimesis.data.update.AppUpdateManager
import com.mss.mimesis.data.update.GitHubReleaseAssetDto
import com.mss.mimesis.data.update.GitHubReleaseDto
import com.mss.mimesis.ui.components.MarkdownBlock
import com.mss.mimesis.ui.components.formatByteSize
import com.mss.mimesis.ui.components.formatCompactCount
import com.mss.mimesis.ui.components.parseEditorialMarkdown
import com.mss.mimesis.ui.components.parseHexColor
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ContentParsingTest {
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    @Test
    fun parsesManifestJsonSuccessfully() {
        val raw = """
            {
              "schemaVersion": 1,
              "generatedAt": "2026-12-24T12:00:00Z",
              "stats": {
                "subjectCount": 1,
                "lessonCount": 1,
                "flashcardCount": 12,
                "questionCount": 5,
                "mindMapCount": 1,
                "voiceLessonCount": 1
              },
              "subjects": [
                {
                  "id": "enem-biologia",
                  "name": "Biologia",
                  "category": "ENEM",
                  "accentColor": "#3B5BDB",
                  "order": 1,
                  "lessonCount": 1,
                  "flashcardCount": 12,
                  "questionCount": 5,
                  "voiceLessonCount": 1,
                  "lessons": [
                    {
                      "id": "fl-103zal9",
                      "subjectId": "enem-biologia",
                      "title": "01 - Origem da Vida",
                      "order": 1,
                      "durationMinutes": 8,
                      "textFile": "content/subjects/enem-biologia/lessons/fl-103zal9/lesson.md",
                      "mindMapFile": "content/subjects/enem-biologia/lessons/fl-103zal9/mindmap.json",
                      "flashcardsFile": "content/subjects/enem-biologia/lessons/fl-103zal9/flashcards.json",
                      "questionsFile": "content/subjects/enem-biologia/lessons/fl-103zal9/questions.json",
                      "mindMapBranchCount": 4,
                      "flashcardCount": 12,
                      "questionCount": 5,
                      "totalBytes": 24576
                    }
                  ]
                }
              ]
            }
        """.trimIndent()

        val manifest = json.decodeFromString<ContentManifest>(raw)
        assertEquals(1, manifest.subjects.size)
        val lesson = manifest.subjects.first().lessons.first()
        assertTrue(lesson.hasText)
        assertTrue(lesson.hasMindMap)
        assertTrue(lesson.hasFlashcards)
        assertTrue(lesson.hasQuestions)
        // Manifests generated before interactive blocks have no field.
        assertNull(lesson.interactiveFile)
    }

    @Test
    fun parsesInteractiveMarkersAndData() {
        val md = """
            ## Osmose
            A água atravessa a membrana.

            [[interactive:int-1]]

            Mais texto depois do bloco.

            ## Pontos-chave
            - Água vai ao meio hipertônico.
        """.trimIndent()

        val blocks = parseEditorialMarkdown(md)
        val interactive = blocks.filterIsInstance<MarkdownBlock.Interactive>()
        assertEquals(1, interactive.size)
        assertEquals("int-1", interactive.first().id)
        // Marker sits in the reading flow, before Pontos-chave.
        assertTrue(
            blocks.indexOf(interactive.first()) <
                blocks.indexOfFirst { it is MarkdownBlock.KeyPointsBox },
        )
        assertTrue(blocks.none {
            it is MarkdownBlock.Paragraph && it.text.contains("[[interactive:")
        })

        val data = json.decodeFromString<InteractiveData>(
            """
            {
              "schemaVersion": 1,
              "blocks": [
                {"id": "int-1", "type": "quick_question", "prompt": "Tende a...?",
                 "options": ["Inchar", "Murchar"], "answerIndex": 1, "explanation": "Sai água."},
                {"id": "int-2", "type": "match_terms", "prompt": "Combine.",
                 "pairs": [{"term": "Soluto", "meaning": "Substância dissolvida"}]},
                {"id": "int-3", "type": "true_false", "prompt": "Verdadeiro ou falso?",
                 "statements": [{"text": "A água se move.", "isTrue": true, "explanation": "Sim."}]}
              ]
            }
            """.trimIndent(),
        )
        assertEquals(3, data.blocks.size)
        assertEquals(1, data.blocks[0].answerIndex)
        assertEquals("Soluto", data.blocks[1].pairs.first().term)
        assertTrue(data.blocks[2].statements.first().isTrue)
    }

    @Test
    fun parsesEditorialMarkdownWithKeyPointsBox() {
        val md = """
            ## Hipótese heterotrófica
            - **Atmosfera primitiva**: sem oxigênio livre.
            ![Estrutura polar da molécula de água](images/agua_polaridade.png)

            ## Pontos-chave
            - Primeiro processo foi a **fermentação**.
            - Autótrofos liberaram O2.
        """.trimIndent()

        val blocks = parseEditorialMarkdown(md)
        assertEquals(4, blocks.size)
        assertTrue(blocks[0] is MarkdownBlock.Heading)
        assertTrue(blocks[1] is MarkdownBlock.Bullet)
        val img = blocks[2] as MarkdownBlock.ImageBlock
        assertEquals("images/agua_polaridade.png", img.path)
        val keyPoints = blocks[3] as MarkdownBlock.KeyPointsBox
        assertEquals(2, keyPoints.bullets.size)
    }

    @Test
    fun computesLessonCompletionRatioCorrectly() {
        val lesson = LessonItem(
            id = "l1",
            subjectId = "s1",
            title = "Test",
            textFile = "lesson.md",
            mindMapFile = "mindmap.json",
            flashcardsFile = "flashcards.json",
            questionsFile = "questions.json",
            flashcardCount = 10,
            questionCount = 2,
        )
        val progress = LessonProgress(
            lessonId = "l1",
            subjectId = "s1",
            textRead = true,
            mindMapViewed = true,
            flashcardsReviewed = 0,
            quizAnswers = emptyMap(),
        )
        assertEquals(0.5f, progress.completionRatio(lesson), 0.01f)
    }

    @Test
    fun selectsStableOrBetaReleaseCorrectly() {
        val apkAsset = GitHubReleaseAssetDto(
            name = "mentoria-release.apk",
            downloadUrl = "https://example.com/mentoria-release.apk",
            size = 4_200_000L,
        )
        val releases = listOf(
            GitHubReleaseDto(
                tagName = "v0.2.1-beta",
                prerelease = true,
                body = "Beta features",
                assets = listOf(apkAsset),
            ),
            GitHubReleaseDto(
                tagName = "v0.2.0",
                prerelease = false,
                body = "Stable release",
                assets = listOf(apkAsset),
            ),
        )

        val stableOnly = AppUpdateManager.selectLatestUpdate(
            releases = releases,
            currentVersion = "0.2.0",
            includeBeta = false,
        )
        assertNull(stableOnly)

        val withBeta = AppUpdateManager.selectLatestUpdate(
            releases = releases,
            currentVersion = "0.2.0",
            includeBeta = true,
        )
        assertNotNull(withBeta)
        assertEquals("0.2.1", withBeta?.versionName)
        assertTrue(withBeta?.isBeta == true)
    }

    @Test
    fun formatsCompactCountsAndByteSizes() {
        assertEquals("1.8k", formatCompactCount(1817))
        assertEquals("250", formatCompactCount(250))
        assertEquals("24 KB", formatByteSize(24 * 1024L))
        assertEquals("2.0 MB", formatByteSize(2L * 1024L * 1024L))
    }

    @Test
    fun parsesCuratedVideoItemsSuccessfully() {
        val raw = """
            [
              {
                "videoId": "xkjOBXaBAhw",
                "title": "A Importância da Água para os Seres Vivos",
                "channel": "Biologia com Samuel Cunha",
                "summary": "Estrutura polar da água e pontes de hidrogênio."
              }
            ]
        """.trimIndent()

        val items = json.decodeFromString<List<com.mss.mimesis.data.model.VideoItem>>(raw)
        assertEquals(1, items.size)
        val first = items.first()
        assertEquals("xkjOBXaBAhw", first.videoId)
        assertEquals("https://img.youtube.com/vi/xkjOBXaBAhw/hqdefault.jpg", first.resolvedThumbnailUrl)
        assertEquals("https://www.youtube.com/watch?v=xkjOBXaBAhw", first.watchUrl)
    }

    @Test
    fun detectsNewLessonsAcrossMultiDayAbsence() {
        val dayOneManifest = ContentManifest(
            subjects = listOf(
                com.mss.mimesis.data.model.SubjectItem(
                    id = "bio-1",
                    name = "Biologia 1",
                    lessons = listOf(
                        LessonItem(id = "bio-l1", subjectId = "bio-1", title = "Água"),
                    ),
                ),
            ),
        )

        // First launch captures baseline silently without spamming.
        val baseline = com.mss.mimesis.data.model.NewLessonsDetector.detect(
            manifest = dayOneManifest,
            previouslySeenIds = emptyList(),
            initialized = false,
        )
        assertNull(baseline.notification)
        assertEquals(listOf("bio-l1"), baseline.allKnownLessonIds)

        // User returns two days later after 3 new lessons arrived across 2 subjects.
        val dayThreeManifest = ContentManifest(
            subjects = listOf(
                com.mss.mimesis.data.model.SubjectItem(
                    id = "bio-1",
                    name = "Biologia 1",
                    lessons = listOf(
                        LessonItem(id = "bio-l1", subjectId = "bio-1", title = "Água"),
                        LessonItem(id = "bio-l2", subjectId = "bio-1", title = "Sais Minerais"),
                        LessonItem(id = "bio-l3", subjectId = "bio-1", title = "Carboidratos"),
                    ),
                ),
                com.mss.mimesis.data.model.SubjectItem(
                    id = "fis-1",
                    name = "Física 1",
                    lessons = listOf(
                        LessonItem(id = "fis-l1", subjectId = "fis-1", title = "Cinemática"),
                    ),
                ),
            ),
        )

        val delta = com.mss.mimesis.data.model.NewLessonsDetector.detect(
            manifest = dayThreeManifest,
            previouslySeenIds = baseline.allKnownLessonIds,
            initialized = true,
            eventId = 42L,
        )
        assertNotNull(delta.notification)
        assertEquals(3, delta.notification?.newLessonCount)
        assertEquals(listOf("Biologia 1", "Física 1"), delta.notification?.affectedSubjectNames)
        assertEquals("bio-1", delta.notification?.firstSubjectId)
        assertEquals("bio-l2", delta.notification?.firstLessonId)
        assertEquals(listOf("bio-l2", "bio-l3", "fis-l1"), delta.notification?.newLessonIds)
        assertEquals(listOf("bio-1", "fis-1"), delta.notification?.newSubjectIds)
        assertEquals(listOf("bio-l2", "bio-l3", "fis-l1"), delta.newlyDetectedLessonIds)
        assertEquals(listOf("bio-1", "fis-1"), delta.newlyDetectedSubjectIds)
        assertEquals(4, delta.allKnownLessonIds.size)

        // Subsequent sync with the same catalog produces no duplicate notification.
        val noDelta = com.mss.mimesis.data.model.NewLessonsDetector.detect(
            manifest = dayThreeManifest,
            previouslySeenIds = delta.allKnownLessonIds,
            initialized = true,
        )
        assertNull(noDelta.notification)
    }

    @Test
    fun verifiesNewBadgesTrackingAndDismissal() {
        val initialProgress = com.mss.mimesis.data.model.UserProgress(
            seenLessonIdsInitialized = true,
            seenLessonIds = listOf("bio-l1"),
            unreadNewLessonIds = emptyList(),
        )

        val newLessonIds = listOf("bio-l2", "fis-l1")
        val mergedUnread = LinkedHashSet<String>(initialProgress.unreadNewLessonIds.size + newLessonIds.size).apply {
            addAll(initialProgress.unreadNewLessonIds)
            addAll(newLessonIds)
        }.toList()

        val updatedProgress = initialProgress.copy(
            seenLessonIds = initialProgress.seenLessonIds + newLessonIds,
            unreadNewLessonIds = mergedUnread,
        )

        assertEquals(listOf("bio-l2", "fis-l1"), updatedProgress.unreadNewLessonIds)

        // Opening bio-l2 removes it from unreadNewLessonIds
        val openedProgress = updatedProgress.copy(
            unreadNewLessonIds = updatedProgress.unreadNewLessonIds.filterNot { it == "bio-l2" },
        )
        assertEquals(listOf("fis-l1"), openedProgress.unreadNewLessonIds)

        // Subject check
        val subjectBio = com.mss.mimesis.data.model.SubjectItem(
            id = "bio-1",
            name = "Biologia 1",
            lessons = listOf(
                LessonItem(id = "bio-l1", subjectId = "bio-1", title = "Água"),
                LessonItem(id = "bio-l2", subjectId = "bio-1", title = "Sais"),
            ),
        )
        val hasNewBio = subjectBio.lessons.any { it.id in openedProgress.unreadNewLessonIds }
        assertFalse(hasNewBio)

        val subjectFis = com.mss.mimesis.data.model.SubjectItem(
            id = "fis-1",
            name = "Física 1",
            lessons = listOf(
                LessonItem(id = "fis-l1", subjectId = "fis-1", title = "Cinemática"),
            ),
        )
        val hasNewFis = subjectFis.lessons.any { it.id in openedProgress.unreadNewLessonIds }
        assertTrue(hasNewFis)
    }

    @Test
    fun normalizesConceptWikiTermsCorrectly() {
        assertEquals("ciclo celular", ConceptWikiNormalizer.normalize("O Ciclo Celular"))
        assertEquals("agua", ConceptWikiNormalizer.normalize("A Água"))
        assertEquals("fermentacao", ConceptWikiNormalizer.normalize("fermentação"))
        assertEquals("eua", ConceptWikiNormalizer.normalize("EUA"))
        assertEquals("dna recombinante", ConceptWikiNormalizer.normalize("DNA Recombinante!"))
        assertEquals("respiracao celular", ConceptWikiNormalizer.normalize("uma respiração celular"))
    }

    @Test
    fun parsesConceptWikiEntryJsonSuccessfully() {
        val rawFullLesson = """
            {
              "term": "Ciclo Celular",
              "subjectId": "enem-biologia",
              "subjectName": "Biologia",
              "accentColor": "#0CA678",
              "lessonId": "fl-5d046f-07-ciclo-celular",
              "lessonTitle": "07 - Ciclo Celular, Mitose e Meiose",
              "lessonSummary": "Fases da interfase (G1, S, G2), mitose e meiose.",
              "durationMinutes": 12,
              "score": 90,
              "mentionCount": 5,
              "hasLesson": true
            }
        """.trimIndent()

        val fullEntry = json.decodeFromString<ConceptWikiEntry>(rawFullLesson)
        assertEquals("Ciclo Celular", fullEntry.term)
        assertEquals("enem-biologia", fullEntry.subjectId)
        assertEquals("fl-5d046f-07-ciclo-celular", fullEntry.lessonId)
        assertEquals(12, fullEntry.durationMinutes)
        assertTrue(fullEntry.hasLesson)

        val rawQuickConcept = """
            {
              "term": "Massa",
              "subjectId": "enem-fisica",
              "subjectName": "Física",
              "accentColor": "#FD7E14",
              "definition": "Medida da inércia de um corpo ou da quantidade de matéria contida nele.",
              "hasLesson": false
            }
        """.trimIndent()

        val quickEntry = json.decodeFromString<ConceptWikiEntry>(rawQuickConcept)
        assertEquals("Massa", quickEntry.term)
        assertFalse(quickEntry.hasLesson)
        assertTrue(quickEntry.definition.contains("inércia"))
    }

    @Test
    fun verifiesStrictConceptMatchingWithoutSubstringCollisions() {
        // Normalization check
        assertEquals("coesao", ConceptWikiNormalizer.normalize("coesão"))
        assertEquals("adesao", ConceptWikiNormalizer.normalize("Adesão"))
        assertEquals("tensao superficial", ConceptWikiNormalizer.normalize("Tensão Superficial"))

        // Given a mock concept index
        val mockIndex = mapOf(
            "coesao" to ConceptWikiEntry(
                term = "Coesão",
                subjectId = "enem-biologia",
                subjectName = "Biologia",
                definition = "Propriedade das moléculas de se manterem unidas por forças atrativas.",
                hasLesson = false,
            ),
            "sao" to ConceptWikiEntry(
                term = "São",
                subjectId = "enem-matematica",
                subjectName = "Matemática",
                lessonTitle = "16 - PA e PG",
                hasLesson = true,
            ),
            "mitose" to ConceptWikiEntry(
                term = "Mitose",
                subjectId = "enem-biologia",
                subjectName = "Biologia",
                hasLesson = true,
            ),
        )

        // Strict lookup logic
        fun lookup(raw: String): ConceptWikiEntry? {
            val norm = ConceptWikiNormalizer.normalize(raw)
            if (norm.length < 3) return null
            mockIndex[norm]?.let { return it }
            if (norm.endsWith("s")) {
                mockIndex[norm.removeSuffix("s")]?.let { return it }
            } else {
                mockIndex[norm + "s"]?.let { return it }
            }
            return null
        }

        // "coesão" must match "Coesão", NEVER "São"
        val coesaoMatch = lookup("coesão")
        assertNotNull(coesaoMatch)
        assertEquals("Coesão", coesaoMatch?.term)

        // Plural "mitoses" must resolve to "Mitose"
        val mitoseMatch = lookup("mitoses")
        assertNotNull(mitoseMatch)
        assertEquals("Mitose", mitoseMatch?.term)

        // An unknown term that contains "sao" (e.g. "dispersão" if not indexed) must NOT match "São"
        val dispersaoMatch = lookup("dispersão")
        assertNull(dispersaoMatch)
    }

    @Test
    fun skipsEditorialMetadataAndFiltersLevel1HeadingsToPreventDuplicateTitles() {
        val md = """
            # 10 - Genética Mendeliana: 1ª e 2ª Leis
            - Matéria/grupo: Biologia 1
            - Tema: 10 - Genética Mendeliana
            - Duração estimada: 15 min
            - Flashcards: 20
            - Revisão: 1
            - Trilha: ENEM
            - Gerada em: 2026-12-25
            - Status: Revisado
            * Nível: Avançado
            * Data: 2026-12-25

            A genética mendeliana estuda os padrões de herança biológica.

            ## Primeira Lei de Mendel
            - Cada caráter é determinado por um par de fatores.
            - Os fatores se segregam na formação dos gametas.

            ## Pontos-chave
            - Segregação independente na meiose I.
            - Proporção fenotípica clássica 3:1 na F2.
        """.trimIndent()

        val blocks = parseEditorialMarkdown(md)

        // Metadata lines must not be parsed into bullets
        val bullets = blocks.filterIsInstance<MarkdownBlock.Bullet>()
        assertEquals(2, bullets.size)
        assertTrue(bullets.all { !it.text.startsWith("Matéria") && !it.text.startsWith("Tema") && !it.text.startsWith("Duração") })

        // Check H1 deduplication logic matching LessonTextTab
        val lessonTitle = "10 - Genética Mendeliana"
        val markdownH1 = blocks.filterIsInstance<MarkdownBlock.Heading>().firstOrNull { it.level == 1 }?.text
        val displayTitle = if (!markdownH1.isNullOrBlank() && (markdownH1.contains(lessonTitle, ignoreCase = true) || markdownH1.length >= lessonTitle.length)) {
            markdownH1
        } else {
            lessonTitle
        }
        val contentBlocks = blocks.filterNot { it is MarkdownBlock.Heading && it.level == 1 }

        assertEquals("10 - Genética Mendeliana: 1ª e 2ª Leis", displayTitle)
        // contentBlocks must not contain level 1 headings, preventing duplicate title rendering
        assertTrue(contentBlocks.none { it is MarkdownBlock.Heading && it.level == 1 })
        assertEquals(1, contentBlocks.filterIsInstance<MarkdownBlock.Heading>().size)
        assertEquals("Primeira Lei de Mendel", (contentBlocks.first { it is MarkdownBlock.Heading } as MarkdownBlock.Heading).text)
    }

    @Test
    fun parseHexColorParsesValidColorsAndFallbacks() {
        val fallback = Color(0xFF112233)
        val c1 = parseHexColor("#3B5BDB", fallback)
        assertEquals(Color(0xFF3B5BDB), c1)

        val c2 = parseHexColor("#80FF0000", fallback)
        assertEquals(Color(0x80FF0000), c2)

        val c3 = parseHexColor("invalid", fallback)
        assertEquals(fallback, c3)

        val c4 = parseHexColor("", fallback)
        assertEquals(fallback, c4)
    }

    @Test
    fun subjectCardBorderColorDerivedCorrectly() {
        val subjectAccentHex = "#2B8A3E"
        val borderColor = parseHexColor(subjectAccentHex)
        assertEquals(Color(0xFF2B8A3E), borderColor)
    }

    @Test
    fun contentUrlsPreferR2WithGitHubFallback() {
        val client = GitHubContentClient(
            repoSlug = "S-Marcos-S/MentorIA",
            primaryBranch = "test",
            r2BaseUrl = "https://example.r2.dev",
        )
        assertEquals(
            "https://example.r2.dev/content/manifest.json",
            client.primaryUrlFor("content/manifest.json"),
        )
        assertEquals(
            "https://raw.githubusercontent.com/S-Marcos-S/MentorIA/test/content/manifest.json",
            client.fallbackUrlFor("content/manifest.json"),
        )
        val releaseAudio =
            "https://github.com/S-Marcos-S/MentorIA/releases/download/media-audio-v1/lesson-1.mp3"
        assertEquals("https://example.r2.dev/audio/lesson-1.mp3", client.primaryUrlFor(releaseAudio))
        assertEquals(releaseAudio, client.fallbackUrlFor(releaseAudio))
    }
}
