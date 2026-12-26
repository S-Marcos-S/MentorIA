package com.mentoria.app.data.model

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
    val durationMinutes: Int = 5,
    val audioDurationSeconds: Int? = null,
    val tags: List<String> = emptyList(),
    val textFile: String? = null,
    val voiceFile: String? = null,
    val audioFile: String? = null,
    val audioUrl: String? = null,
    val mindMapFile: String? = null,
    val flashcardsFile: String? = null,
    val questionsFile: String? = null,
    val videosFile: String? = null,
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
)

/**
 * Full loaded lesson payload ready for offline or online study across all modes.
 */
data class LessonBundle(
    val lesson: LessonItem,
    val writtenMarkdown: String?,
    val voiceTranscript: String?,
    val localAudioPath: String?,
    val remoteAudioUrl: String?,
    val remoteAudioFallbackUrl: String? = null,
    val mindMap: MindMapData?,
    val flashcards: List<FlashcardItem>,
    val questions: List<QuestionItem>,
    val videos: List<VideoItem> = emptyList(),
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
) {
    val percent: Int get() = if (totalQuestions > 0) correctCount * 100 / totalQuestions else 0
}

@Serializable
data class DayActivity(
    val lessonsOpened: Int = 0,
    val cardsReviewed: Int = 0,
    val questionsAnswered: Int = 0,
)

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
    val simulados: List<SimuladoRecord> = emptyList(),
    val activityDays: Map<String, DayActivity> = emptyMap(),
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
