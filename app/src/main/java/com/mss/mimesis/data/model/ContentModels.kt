package com.mss.mimesis.data.model

import kotlinx.serialization.Serializable

/**
 * Root catalog index generated from the content/subjects directory and synced from GitHub.
 */
@Serializable
data class ContentManifest(
    val schemaVersion: Int = 1,
    val generatedAt: String = "",
    val stats: ManifestStats = ManifestStats(),
    val subjects: List<SubjectItem> = emptyList(),
)

@Serializable
data class ManifestStats(
    val subjectCount: Int = 0,
    val lessonCount: Int = 0,
    val flashcardCount: Int = 0,
    val questionCount: Int = 0,
    val mindMapCount: Int = 0,
    val voiceLessonCount: Int = 0,
    val videoCount: Int = 0,
)

@Serializable
data class SubjectItem(
    val id: String,
    val name: String,
    val category: String = "Geral",
    val accentColor: String = "#5C7CFA",
    val order: Int = 999,
    val lessonCount: Int = 0,
    val flashcardCount: Int = 0,
    val questionCount: Int = 0,
    val voiceLessonCount: Int = 0,
    val lessons: List<LessonItem> = emptyList(),
)

@Serializable
data class LessonItem(
    val id: String,
    val subjectId: String,
    val title: String,
    val summary: String = "",
    val order: Int = 999,
    /**
     * Cronograma (curriculum) topic this lesson belongs to, from the lesson
     * meta.json `curriculumTopicId`. Null on legacy/non-curricular lessons
     * and on manifests generated before this field existed; the subject
     * screen then falls back to grouping by lesson id/title.
     */
    val curriculumTopicId: String? = null,
    /** Full cronograma topic title (e.g. "Citologia: estrutura e funcionamento da célula"). */
    val curriculumTopicTitle: String? = null,
    val durationMinutes: Int = 5,
    val audioDurationSeconds: Int? = null,
    val tags: List<String> = emptyList(),
    val textFile: String? = null,
    val voiceFile: String? = null,
    val timingsFile: String? = null,
    val audioFile: String? = null,
    val audioUrl: String? = null,
    val mindMapFile: String? = null,
    val flashcardsFile: String? = null,
    val questionsFile: String? = null,
    val videosFile: String? = null,
    /**
     * interactive.json beside lesson.md (quick question / match terms /
     * true-false blocks placed by [[interactive:id]] markers). Null on
     * legacy lessons and on manifests generated before this field existed;
     * the repository then derives the path from [textFile] when the written
     * text actually carries a marker.
     */
    val interactiveFile: String? = null,
    val imageFiles: List<String> = emptyList(),
    val mindMapBranchCount: Int = 0,
    val flashcardCount: Int = 0,
    val questionCount: Int = 0,
    val videoCount: Int = 0,
    val totalBytes: Long = 0L,
) {
    val hasText: Boolean get() = !textFile.isNullOrBlank()
    val hasVoice: Boolean get() = !voiceFile.isNullOrBlank() || !audioFile.isNullOrBlank() || !audioUrl.isNullOrBlank() || hasText
    val hasRealAudio: Boolean get() = !audioFile.isNullOrBlank() || !audioUrl.isNullOrBlank()
    val hasMindMap: Boolean get() = !mindMapFile.isNullOrBlank()
    val hasFlashcards: Boolean get() = !flashcardsFile.isNullOrBlank() && flashcardCount > 0
    val hasQuestions: Boolean get() = !questionsFile.isNullOrBlank() && questionCount > 0
    val hasVideos: Boolean get() = !videosFile.isNullOrBlank() && videoCount > 0
}


/**
 * Student-facing lesson title: sequential "Aula N" within the subject (by
 * pedagogical [LessonItem.order]) plus the theme, without internal topic
 * codes such as "40.7". Display only — ids and progress are untouched.
 */
fun SubjectItem.displayTitle(lesson: LessonItem): String {
    val index = lessons.sortedBy { it.order }.indexOfFirst { it.id == lesson.id }
    val theme = lesson.title.replace(Regex("""^\d+(\.\d+)?\s*[-–—:]\s*"""), "").trim()
    return if (index >= 0) "Aula ${index + 1} · $theme" else theme
}

/**
 * Measured transcript timing for a lesson audio: start second of each
 * voice.md paragraph, derived by aligning the real audio. Published as
 * timings.json beside voice.md; absent on older lessons, where the app
 * falls back to estimating from the text.
 */
@Serializable
data class TimingsData(
    val lessonId: String = "",
    val durationSeconds: Double = 0.0,
    val paragraphStartSeconds: List<Double> = emptyList(),
)

@Serializable
data class VideoItem(
    val videoId: String,
    val title: String,
    val channel: String = "",
    val duration: String = "",
    val summary: String = "",
    val thumbnailUrl: String = "",
) {
    val resolvedThumbnailUrl: String
        get() = thumbnailUrl.ifBlank { "https://img.youtube.com/vi/$videoId/hqdefault.jpg" }

    val watchUrl: String
        get() = "https://www.youtube.com/watch?v=$videoId"
}

@Serializable
data class MindMapData(
    val center: String,
    val branches: List<MindMapBranch> = emptyList(),
)

@Serializable
data class MindMapBranch(
    val title: String,
    val points: List<String> = emptyList(),
)

@Serializable
data class FlashcardItem(
    val id: String,
    val front: String,
    val back: String,
    val image: String? = null,
    val imageBack: String? = null,
    val tags: List<String> = emptyList(),
)

@Serializable
data class QuestionItem(
    val id: String,
    val topic: String = "",
    val question: String,
    val options: List<String>,
    val answerIndex: Int,
    val explanation: String = "",
    /**
     * Difficulty declared at generation time: "facil", "medio" or "dificil".
     * Null on legacy questions, which are classified retroactively by
     * [QuestionDifficultyClassifier] instead of rewriting published content.
     */
    val difficulty: String? = null,
)

/**
 * Interactive blocks inside the written lesson (docs/INTERACTIVE_LESSON_BLOCKS.md):
 * interactive.json beside lesson.md, placed in the reading flow by a
 * `[[interactive:id]]` marker line. One flat shape for the three types —
 * quick_question uses [InteractiveBlock.options]/[InteractiveBlock.answerIndex],
 * match_terms uses [InteractiveBlock.pairs], true_false uses
 * [InteractiveBlock.statements] — so an unknown future type decodes fine and
 * is simply not rendered. Absent on legacy lessons.
 */
@Serializable
data class InteractiveData(
    val schemaVersion: Int = 1,
    val blocks: List<InteractiveBlock> = emptyList(),
)

@Serializable
data class InteractiveBlock(
    val id: String,
    val type: String,
    val prompt: String = "",
    val options: List<String> = emptyList(),
    val answerIndex: Int = -1,
    val explanation: String = "",
    val pairs: List<MatchPair> = emptyList(),
    val statements: List<TrueFalseStatement> = emptyList(),
)

@Serializable
data class MatchPair(
    val term: String,
    val meaning: String,
)

@Serializable
data class TrueFalseStatement(
    val text: String,
    val isTrue: Boolean,
    val explanation: String = "",
)

/** Difficulty level of a single question, used to build simulados. */
enum class QuestionDifficulty(val label: String) {
    EASY("Fácil"),
    MEDIUM("Médio"),
    HARD("Difícil"),
}

/** Difficulty the student picks before a simulado; MIXED draws every level. */
enum class SimuladoDifficulty(val label: String, val level: QuestionDifficulty?) {
    EASY("Fácil", QuestionDifficulty.EASY),
    MEDIUM("Médio", QuestionDifficulty.MEDIUM),
    HARD("Difícil", QuestionDifficulty.HARD),
    MIXED("Misto", null),
}

/**
 * Retroactive difficulty classification for questions published before the
 * `difficulty` field existed. Transparent, deterministic criterion:
 *
 * 1. An explicit `difficulty` in questions.json always wins.
 * 2. Base level comes from the lesson depth, read from its title/id:
 *    "fundamentos"/"básico"/"introdução" = fácil, "aprofundamento" (or no
 *    depth marker) = médio, "avançado" = difícil.
 * 3. A question with a long statement (over 450 chars, i.e. texto-base) or
 *    that asks for a calculation / uses "exceto" moves one level up.
 *
 * Calibrated on the 2026-12-26 catalog (5,108 questions): roughly
 * 16% fácil, 69% médio, 14% difícil.
 */
object QuestionDifficultyClassifier {
    private val calculationMarkers = Regex("""\d\s*[%x×÷/+=]|\bcalcule\b|\bdetermine\b|\bexceto\b""")

    fun classify(question: QuestionItem, lesson: LessonItem): QuestionDifficulty {
        when (normalize(question.difficulty.orEmpty())) {
            "facil", "easy" -> return QuestionDifficulty.EASY
            "medio", "medium" -> return QuestionDifficulty.MEDIUM
            "dificil", "hard" -> return QuestionDifficulty.HARD
        }
        val lessonKey = normalize("${lesson.title} ${lesson.id}")
        var score = when {
            "avancado" in lessonKey -> 2
            "aprofundamento" in lessonKey -> 1
            "fundamento" in lessonKey || "basico" in lessonKey || "introducao" in lessonKey -> 0
            else -> 1
        }
        val statement = normalize(question.question)
        if (question.question.length > 450 || calculationMarkers.containsMatchIn(statement)) {
            score++
        }
        return when (score.coerceIn(0, 2)) {
            0 -> QuestionDifficulty.EASY
            2 -> QuestionDifficulty.HARD
            else -> QuestionDifficulty.MEDIUM
        }
    }

    private fun normalize(value: String): String =
        java.text.Normalizer.normalize(value.lowercase(), java.text.Normalizer.Form.NFD)
            .replace(Regex("\\p{Mn}+"), "")
}

/**
 * Full loaded lesson payload ready for offline or online study across all modes.
 */
data class LessonBundle(
    val lesson: LessonItem,
    val writtenMarkdown: String?,
    val voiceTranscript: String?,
    val paragraphStartSeconds: List<Double> = emptyList(),
    val localAudioPath: String?,
    val remoteAudioUrl: String?,
    val remoteAudioFallbackUrl: String? = null,
    val mindMap: MindMapData?,
    val flashcards: List<FlashcardItem>,
    val questions: List<QuestionItem>,
    val videos: List<VideoItem> = emptyList(),
    /** Interactive blocks for the written text, keyed by marker id at render. */
    val interactiveBlocks: List<InteractiveBlock> = emptyList(),
    val imageModels: Map<String, Any> = emptyMap(),
    val imageFallbackModels: Map<String, Any> = emptyMap(),
    val isOffline: Boolean,
)

enum class LessonTab(val label: String) {
    TEXT("Texto"),
    AUDIO("Áudio"),
    VIDEOS("Vídeos"),
    MIND_MAP("Mapa"),
    FLASHCARDS("Cards"),
    QUESTIONS("Questões"),
}

sealed interface DownloadState {
    data object NotDownloaded : DownloadState
    data class Downloading(val progress: Float) : DownloadState
    data class Downloaded(val bytes: Long, val downloadedAtMillis: Long) : DownloadState
    data class Error(val message: String) : DownloadState
}

@Serializable
enum class ThemeMode {
    DARK_AMOLED,
    LIGHT,
    SYSTEM,
}

@Serializable
data class OfflineLessonRecord(
    val lessonId: String,
    val subjectId: String,
    val bytes: Long,
    val downloadedAtMillis: Long,
    val audioFileName: String? = null,
)

@Serializable
data class OfflineIndex(
    val lessons: Map<String, OfflineLessonRecord> = emptyMap(),
)

@Serializable
data class LessonProgress(
    val lessonId: String,
    val subjectId: String,
    val textRead: Boolean = false,
    val audioCompleted: Boolean = false,
    val mindMapViewed: Boolean = false,
    val flashcardsReviewed: Int = 0,
    val quizAnswers: Map<String, Int> = emptyMap(),
    val quizCorrectCount: Int = 0,
    val lastStudiedAtMillis: Long = 0L,
    val firstOpenedAtMillis: Long = 0L,
    val manuallyCompleted: Boolean = false,
    val completedAtMillis: Long = 0L,
) {
    fun completionRatio(lesson: LessonItem): Float {
        if (manuallyCompleted) return 1f
        var totalSteps = 0
        var doneSteps = 0
        if (lesson.hasText) {
            totalSteps++
            if (textRead) doneSteps++
        }
        if (lesson.hasMindMap) {
            totalSteps++
            if (mindMapViewed) doneSteps++
        }
        if (lesson.hasFlashcards) {
            totalSteps++
            if (flashcardsReviewed > 0) doneSteps++
        }
        if (lesson.hasQuestions) {
            totalSteps++
            if (quizAnswers.size >= lesson.questionCount && lesson.questionCount > 0) doneSteps++
        }
        if (totalSteps == 0) return if (textRead || audioCompleted) 1f else 0f
        return (doneSteps.toFloat() / totalSteps.toFloat()).coerceIn(0f, 1f)
    }
}

@Serializable
enum class CardRating {
    HARD,
    GOOD,
    EASY,
}

@Serializable
enum class StudyPathLevel {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED,
    PLACEMENT_TEST,
    UNDECIDED,
}

/**
 * One study path chosen by the student during onboarding (ENEM, CNH, school
 * tracks, contests, or free subjects), with the starting level and the
 * subjects already known so the trail can skip them.
 */
@Serializable
data class StudyPathChoice(
    val pathId: String,
    val level: StudyPathLevel = StudyPathLevel.UNDECIDED,
    val knownSubjectIds: List<String> = emptyList(),
    val selectedSubjectIds: List<String> = emptyList(),
    /** Target exam year chosen in onboarding (ENEM); null = not decided. */
    val examYear: Int? = null,
    /** Free-form onboarding detail (English starting point, intention, ...). */
    val detail: String = "",
)

@Serializable
data class SubjectScore(
    val subjectId: String,
    val subjectName: String,
    val total: Int = 0,
    val correct: Int = 0,
)

@Serializable
data class SimuladoRecord(
    val id: String,
    val pathId: String,
    val pathTitle: String,
    val takenAtMillis: Long,
    val totalQuestions: Int,
    val correctCount: Int,
    val durationSeconds: Int = 0,
    val subjectScores: List<SubjectScore> = emptyList(),
    /** Chosen difficulty label ("Fácil"/"Médio"/"Difícil"/"Misto"). */
    val difficulty: String = SimuladoDifficulty.MIXED.label,
) {
    val percent: Int get() = if (totalQuestions > 0) correctCount * 100 / totalQuestions else 0
}

/**
 * Real study activity recorded for one local calendar day, keyed in
 * [UserProgress.activityDays] by "yyyy-MM-dd" (device-local date). Powers the
 * Progress frequency view: week circles, monthly heatmap, weekly goal.
 * Fields added after the first release default to zero so older local files
 * and older synced payloads keep decoding.
 */
@Serializable
data class DayActivity(
    val lessonsOpened: Int = 0,
    val cardsReviewed: Int = 0,
    val questionsAnswered: Int = 0,
    /** Foreground time spent inside a lesson that day, in seconds. */
    val studySeconds: Long = 0L,
    /** Lessons marked completed that day (unmarking decrements its day). */
    val lessonsCompleted: Int = 0,
) {
    /**
     * A day counts as studied only after completing at least one lesson;
     * merely opening the app or peeking inside a lesson never marks the day.
     */
    val studied: Boolean
        get() = lessonsCompleted > 0
}

@Serializable
data class UserProgress(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val fontScale: Float = 1.0f,
    val receiveBetaUpdates: Boolean = false,
    val lastSubjectId: String? = null,
    val lastLessonId: String? = null,
    val lessons: Map<String, LessonProgress> = emptyMap(),
    val cardRatings: Map<String, CardRating> = emptyMap(),
    val seenLessonIdsInitialized: Boolean = false,
    val seenLessonIds: List<String> = emptyList(),
    val unreadNewLessonIds: List<String> = emptyList(),
    val unreadNewLessonDetectedAt: Map<String, Long> = emptyMap(),
    val onboardingCompleted: Boolean = false,
    val studyPaths: List<StudyPathChoice> = emptyList(),
    /**
     * Lessons the student marked as already known ("puladas") in onboarding
     * or undid in the subject trail. Skipped lessons stay visible struck
     * through, leave the next-lesson queue, and never count as completed.
     */
    val skippedLessonIds: List<String> = emptyList(),
    val simulados: List<SimuladoRecord> = emptyList(),
    val activityDays: Map<String, DayActivity> = emptyMap(),
    /** Last local change to [activityDays]; the sync item's updatedAt. */
    val activityUpdatedAtMillis: Long = 0L,
    /** Weekly goal in study days (1-7), shown on Progress and Home. */
    val weeklyGoalDays: Int = 5,
    /** When the goal was last edited; drives last-write-wins goal sync. */
    val weeklyGoalUpdatedAtMillis: Long = 0L,
    val english: EnglishProgress = EnglishProgress(),
    /** Weekly routines (exam plans and language routine); visitor-first. */
    val routines: List<RoutinePlan> = emptyList(),
    /** Per-day routine goal snapshots, keyed by "yyyy-MM-dd". */
    val routineDayGoals: Map<String, RoutineDayGoal> = emptyMap(),
    /** Last local change to [routines]/[routineDayGoals]; sync stamp. */
    val routinesUpdatedAtMillis: Long = 0L,
)

/**
 * Transient in-app notification shown when new lessons arrive between visits.
 */
data class NewLessonsNotification(
    val newLessonCount: Int,
    val affectedSubjectNames: List<String> = emptyList(),
    val firstSubjectId: String? = null,
    val firstLessonId: String? = null,
    val eventId: Long = System.currentTimeMillis(),
    val newLessonIds: List<String> = emptyList(),
    val newSubjectIds: List<String> = emptyList(),
)

data class NewLessonsDetectionResult(
    val notification: NewLessonsNotification?,
    val allKnownLessonIds: List<String>,
    val newlyDetectedLessonIds: List<String> = emptyList(),
    val newlyDetectedSubjectIds: List<String> = emptyList(),
)

/**
 * Pure detector that computes how many unseen lessons entered the catalog since
 * the user's previous sync, even across multi-day absences.
 */
object NewLessonsDetector {
    fun detect(
        manifest: ContentManifest,
        previouslySeenIds: Collection<String>,
        initialized: Boolean,
        eventId: Long = System.currentTimeMillis(),
    ): NewLessonsDetectionResult {
        val allCurrentIds = manifest.subjects.flatMap { subject ->
            subject.lessons.map { it.id }
        }
        if (allCurrentIds.isEmpty()) {
            return NewLessonsDetectionResult(
                notification = null,
                allKnownLessonIds = previouslySeenIds.toList(),
            )
        }

        val mergedIds = LinkedHashSet<String>(previouslySeenIds.size + allCurrentIds.size).apply {
            addAll(previouslySeenIds)
            addAll(allCurrentIds)
        }.toList()

        if (!initialized) {
            // Silent baseline on first load so fresh installs are not flooded.
            return NewLessonsDetectionResult(
                notification = null,
                allKnownLessonIds = mergedIds,
            )
        }

        val seenSet = previouslySeenIds.toHashSet()
        val affectedSubjectNames = mutableListOf<String>()
        val newlyDetectedLessonIds = mutableListOf<String>()
        val newlyDetectedSubjectIds = mutableListOf<String>()
        var newCount = 0
        var firstSubjectId: String? = null
        var firstLessonId: String? = null

        for (subject in manifest.subjects) {
            var subjectHasNew = false
            for (lesson in subject.lessons) {
                if (lesson.id !in seenSet) {
                    newCount++
                    subjectHasNew = true
                    newlyDetectedLessonIds.add(lesson.id)
                    if (firstLessonId == null) {
                        firstSubjectId = subject.id
                        firstLessonId = lesson.id
                    }
                }
            }
            if (subjectHasNew) {
                affectedSubjectNames.add(subject.name)
                newlyDetectedSubjectIds.add(subject.id)
            }
        }

        val notification = if (newCount > 0) {
            NewLessonsNotification(
                newLessonCount = newCount,
                affectedSubjectNames = affectedSubjectNames,
                firstSubjectId = firstSubjectId,
                firstLessonId = firstLessonId,
                eventId = eventId,
                newLessonIds = newlyDetectedLessonIds,
                newSubjectIds = newlyDetectedSubjectIds,
            )
        } else {
            null
        }

        return NewLessonsDetectionResult(
            notification = notification,
            allKnownLessonIds = mergedIds,
            newlyDetectedLessonIds = newlyDetectedLessonIds,
            newlyDetectedSubjectIds = newlyDetectedSubjectIds,
        )
    }
}

/** Index of official past ENEM exams served from content/exams/enem/index.json. */
@Serializable
data class ExamIndex(
    val schemaVersion: Int = 1,
    val source: String = "",
    val exams: List<ExamEdition> = emptyList(),
)

@Serializable
data class ExamEdition(
    val year: Int,
    val label: String,
    val days: List<ExamDay> = emptyList(),
)

@Serializable
data class ExamDay(
    val day: Int,
    val label: String,
    val areas: String = "",
    val questionCount: Int = 90,
    val suggestedMinutes: Int = 300,
    val file: String,
    val essayFile: String? = null,
)

/** One official past-exam question, digitized from the INEP booklet. */
@Serializable
data class ExamQuestion(
    val id: String,
    val number: Int,
    val area: String = "",
    val language: String? = null,
    val statement: String = "",
    val options: List<String> = emptyList(),
    val answerIndex: Int = -1,
    val annulled: Boolean = false,
    val image: String? = null,
)

@Serializable
data class ExamEssay(
    val theme: String = "",
    val prompt: String = "",
)
