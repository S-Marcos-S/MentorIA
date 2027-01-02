package com.mss.mimesis.data.local

import android.content.Context
import com.mss.mimesis.data.model.CardRating
import com.mss.mimesis.data.model.DayActivity
import com.mss.mimesis.data.model.SimuladoRecord
import com.mss.mimesis.data.model.LessonProgress
import com.mss.mimesis.data.model.StudyPathChoice
import com.mss.mimesis.data.model.ThemeMode
import com.mss.mimesis.data.model.UserProgress
import com.mss.mimesis.data.routine.StudyReminderScheduler
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Persists user preferences (AMOLED dark/light theme, font scale), recent study
 * position, lesson completion, quiz answers, and flashcard ratings locally.
 */
private const val NEW_LESSON_NOTICE_TTL_MILLIS = 24L * 60L * 60L * 1000L
private const val DAY_MILLIS = 24L * 60L * 60L * 1000L

class ProgressStore(
    context: Context,
    private val json: Json,
) {
    private val appContext: Context = context.applicationContext
    private val file: File = File(context.filesDir, "user_progress.json")
    private val updateMutex = Mutex()
    private val _progress = MutableStateFlow(loadSync())
    val progress: StateFlow<UserProgress> = _progress.asStateFlow()

    suspend fun saveOnboarding(
        choices: List<StudyPathChoice>,
        skippedLessonIds: List<String> = emptyList(),
    ) = update {
        it.copy(
            onboardingCompleted = true,
            studyPaths = choices,
            skippedLessonIds = skippedLessonIds.distinct(),
        )
    }

    /** Marks/unmarks one lesson as skipped ("já sei") from the subject trail. */
    suspend fun setLessonSkipped(lessonId: String, skipped: Boolean) = update { current ->
        val next = if (skipped) {
            (current.skippedLessonIds + lessonId).distinct()
        } else {
            current.skippedLessonIds.filterNot { it == lessonId }
        }
        current.copy(skippedLessonIds = next)
    }

    suspend fun skipOnboarding() = update {
        it.copy(onboardingCompleted = true)
    }

    /** Applies a merged progress state coming from account sync. */
    suspend fun applyExternal(transform: (UserProgress) -> UserProgress) = update(transform)

    suspend fun setThemeMode(mode: ThemeMode) = update { it.copy(themeMode = mode) }

    suspend fun setReceiveBetaUpdates(enabled: Boolean) = update { it.copy(receiveBetaUpdates = enabled) }

    suspend fun setFontScale(scale: Float) = update {
        it.copy(fontScale = scale.coerceIn(0.85f, 1.4f))
    }

    suspend fun markSeenLessons(
        allKnownLessonIds: Collection<String>,
        newUnreadLessonIds: Collection<String> = emptyList(),
    ) = update { current ->
        val mergedAll = LinkedHashSet<String>(current.seenLessonIds.size + allKnownLessonIds.size).apply {
            addAll(current.seenLessonIds)
            addAll(allKnownLessonIds)
        }.toList()

        val mergedUnread = if (newUnreadLessonIds.isNotEmpty()) {
            LinkedHashSet<String>(current.unreadNewLessonIds.size + newUnreadLessonIds.size).apply {
                addAll(current.unreadNewLessonIds)
                addAll(newUnreadLessonIds)
            }.toList()
        } else {
            current.unreadNewLessonIds
        }

        val now = System.currentTimeMillis()
        val detectedAt = current.unreadNewLessonDetectedAt.toMutableMap()
        mergedUnread.forEach { id -> if (id !in detectedAt) detectedAt[id] = now }
        val freshUnread = mergedUnread.filter { id ->
            now - (detectedAt[id] ?: now) <= NEW_LESSON_NOTICE_TTL_MILLIS
        }
        current.copy(
            seenLessonIdsInitialized = true,
            seenLessonIds = mergedAll,
            unreadNewLessonIds = freshUnread,
            unreadNewLessonDetectedAt = detectedAt.filterKeys { it in freshUnread },
        )
    }

    suspend fun markSeenLessons(lessonIds: Collection<String>) = markSeenLessons(
        allKnownLessonIds = lessonIds,
        newUnreadLessonIds = emptyList(),
    )

    suspend fun markLessonSeen(lessonId: String) = update { current ->
        if (lessonId in current.unreadNewLessonIds) {
            current.copy(
                unreadNewLessonIds = current.unreadNewLessonIds.filterNot { it == lessonId },
                unreadNewLessonDetectedAt = current.unreadNewLessonDetectedAt - lessonId,
            )
        } else {
            current
        }
    }

    /**
     * New-lesson notices expire one day after detection, even if the lesson
     * was never opened. Notices saved before timestamps existed are stamped
     * now and expire one day after this first run.
     */
    suspend fun pruneExpiredUnreadNewLessons() = update { current ->
        if (current.unreadNewLessonIds.isEmpty()) {
            current
        } else {
            val now = System.currentTimeMillis()
            val detectedAt = current.unreadNewLessonDetectedAt.toMutableMap()
            current.unreadNewLessonIds.forEach { id ->
                if (id !in detectedAt) detectedAt[id] = now
            }
            val freshUnread = current.unreadNewLessonIds.filter { id ->
                now - (detectedAt[id] ?: now) <= NEW_LESSON_NOTICE_TTL_MILLIS
            }
            current.copy(
                unreadNewLessonIds = freshUnread,
                unreadNewLessonDetectedAt = detectedAt.filterKeys { it in freshUnread },
            )
        }
    }

    suspend fun clearAllUnreadNewLessons() = update { current ->
        if (current.unreadNewLessonIds.isNotEmpty()) {
            current.copy(unreadNewLessonIds = emptyList(), unreadNewLessonDetectedAt = emptyMap())
        } else {
            current
        }
    }

    suspend fun recordLessonOpened(subjectId: String, lessonId: String) = update { current ->
        val existing = current.lessons[lessonId] ?: LessonProgress(lessonId = lessonId, subjectId = subjectId)
        val now = System.currentTimeMillis()
        val updatedLesson = existing.copy(
            lastStudiedAtMillis = now,
            firstOpenedAtMillis = if (existing.firstOpenedAtMillis == 0L) now else existing.firstOpenedAtMillis,
        )
        // Every opening counts as study activity for today, so the Progress
        // frequency (week circles / heatmap) reflects real days studied,
        // not only the first time each lesson was ever opened.
        current.copy(
            lastSubjectId = subjectId,
            lastLessonId = lessonId,
            lessons = current.lessons + (lessonId to updatedLesson),
            unreadNewLessonIds = current.unreadNewLessonIds.filterNot { it == lessonId },
            unreadNewLessonDetectedAt = current.unreadNewLessonDetectedAt - lessonId,
        ).withActivity(lessonsOpened = 1)
    }

    /** Adds foreground lesson time to today's activity (timer ticks). */
    suspend fun recordStudyTime(seconds: Long) {
        if (seconds <= 0L) return
        update { it.withActivity(studySeconds = seconds) }
    }

    // ---- Weekly routines ----

    /** Creates or replaces one routine plan (visitor-first, local). */
    suspend fun saveRoutine(plan: com.mss.mimesis.data.model.RoutinePlan) {
        update { current ->
            val stamped = plan.copy(updatedAtMillis = System.currentTimeMillis())
            val next = if (current.routines.any { it.id == plan.id }) {
                current.routines.map { if (it.id == plan.id) stamped else it }
            } else {
                current.routines + stamped
            }
            current.copy(
                routines = next,
                routinesUpdatedAtMillis = System.currentTimeMillis(),
            )
        }
        StudyReminderScheduler.syncSchedule(appContext, _progress.value.routines)
    }

    suspend fun deleteRoutine(routineId: String) {
        update { current ->
            current.copy(
                routines = current.routines.filterNot { it.id == routineId },
                routinesUpdatedAtMillis = System.currentTimeMillis(),
            )
        }
        StudyReminderScheduler.syncSchedule(appContext, _progress.value.routines)
    }

    /**
     * Records today's routine goal snapshot once (first write of the day
     * wins, so later edits never rewrite what the day was supposed to be).
     */
    suspend fun recordRoutineDayGoal(
        dayKey: String,
        goal: com.mss.mimesis.data.model.RoutineDayGoal,
    ) = update { current ->
        if (dayKey in current.routineDayGoals || goal.plannedLessons <= 0) {
            current
        } else {
            current.copy(
                routineDayGoals = current.routineDayGoals + (dayKey to goal),
                routinesUpdatedAtMillis = System.currentTimeMillis(),
            )
        }
    }

    /** Weekly goal in study days, 1-7; stamped for last-write-wins sync. */
    suspend fun setWeeklyGoalDays(days: Int) = update {
        it.copy(
            weeklyGoalDays = days.coerceIn(1, 7),
            weeklyGoalUpdatedAtMillis = System.currentTimeMillis(),
        )
    }

    suspend fun markTextRead(subjectId: String, lessonId: String) = updateLesson(subjectId, lessonId) {
        it.copy(textRead = true, lastStudiedAtMillis = System.currentTimeMillis())
    }

    suspend fun markAudioCompleted(subjectId: String, lessonId: String) = updateLesson(subjectId, lessonId) {
        it.copy(audioCompleted = true, lastStudiedAtMillis = System.currentTimeMillis())
    }

    suspend fun setLessonCompleted(subjectId: String, lessonId: String, completed: Boolean) =
        update { current ->
            val existing = current.lessons[lessonId]
                ?: LessonProgress(lessonId = lessonId, subjectId = subjectId)
            val now = System.currentTimeMillis()
            val updated = existing.copy(
                manuallyCompleted = completed,
                completedAtMillis = if (completed) now else 0L,
                lastStudiedAtMillis = now,
                firstOpenedAtMillis = if (existing.firstOpenedAtMillis == 0L) {
                    now
                } else {
                    existing.firstOpenedAtMillis
                },
            )
            val next = current.copy(
                lastSubjectId = subjectId,
                lastLessonId = lessonId,
                lessons = current.lessons + (lessonId to updated),
                unreadNewLessonIds = current.unreadNewLessonIds.filterNot { it == lessonId },
                unreadNewLessonDetectedAt = current.unreadNewLessonDetectedAt - lessonId,
            )
            when {
                // Only real transitions move the day's completed count.
                completed && !existing.manuallyCompleted ->
                    next.withActivity(lessonsCompleted = 1)
                !completed && existing.manuallyCompleted ->
                    next.withActivity(
                        lessonsCompleted = -1,
                        atMillis = existing.completedAtMillis.takeIf { it > 0L } ?: now,
                    )
                else -> next
            }
        }

    suspend fun markMindMapViewed(subjectId: String, lessonId: String) = updateLesson(subjectId, lessonId) {
        it.copy(mindMapViewed = true, lastStudiedAtMillis = System.currentTimeMillis())
    }

    suspend fun recordFlashcardRating(
        subjectId: String,
        lessonId: String,
        cardId: String,
        rating: CardRating,
    ) = update { current ->
        val existing = current.lessons[lessonId] ?: LessonProgress(lessonId = lessonId, subjectId = subjectId)
        val updatedLesson = existing.copy(
            flashcardsReviewed = existing.flashcardsReviewed + 1,
            lastStudiedAtMillis = System.currentTimeMillis(),
        )
        current.copy(
            lastSubjectId = subjectId,
            lastLessonId = lessonId,
            lessons = current.lessons + (lessonId to updatedLesson),
            cardRatings = current.cardRatings + (cardId to rating),
        ).withActivity(cardsReviewed = 1)
    }

    suspend fun recordQuizAnswer(
        subjectId: String,
        lessonId: String,
        questionId: String,
        selectedIndex: Int,
        isCorrect: Boolean,
    ) = update { current ->
        val existing = current.lessons[lessonId]
            ?: LessonProgress(lessonId = lessonId, subjectId = subjectId)
        val answers = existing.quizAnswers + (questionId to selectedIndex)
        val prevSelected = existing.quizAnswers[questionId]
        val delta = when {
            prevSelected == null && isCorrect -> 1
            else -> 0
        }
        val now = System.currentTimeMillis()
        val updated = existing.copy(
            quizAnswers = answers,
            quizCorrectCount = (existing.quizCorrectCount + delta).coerceAtMost(answers.size),
            lastStudiedAtMillis = now,
            firstOpenedAtMillis = if (existing.firstOpenedAtMillis == 0L) {
                now
            } else {
                existing.firstOpenedAtMillis
            },
        )
        val next = current.copy(
            lastSubjectId = subjectId,
            lastLessonId = lessonId,
            lessons = current.lessons + (lessonId to updated),
            unreadNewLessonIds = current.unreadNewLessonIds.filterNot { it == lessonId },
            unreadNewLessonDetectedAt = current.unreadNewLessonDetectedAt - lessonId,
        )
        // Only the first answer to a question counts as new activity.
        if (prevSelected == null) next.withActivity(questionsAnswered = 1) else next
    }

    suspend fun resetQuiz(subjectId: String, lessonId: String) = updateLesson(subjectId, lessonId) { existing ->
        existing.copy(
            quizAnswers = emptyMap(),
            quizCorrectCount = 0,
            lastStudiedAtMillis = System.currentTimeMillis(),
        )
    }

    suspend fun recordSimulado(record: SimuladoRecord) = update { current ->
        current.copy(simulados = current.simulados + record)
            .withActivity(questionsAnswered = record.totalQuestions)
    }

    // ---- English course ----

    suspend fun completeEnglishNode(nodeId: String) = update { current ->
        if (nodeId in current.english.completedNodeIds) {
            current
        } else {
            current.copy(
                english = current.english.copy(
                    completedNodeIds = current.english.completedNodeIds + nodeId,
                ),
            ).withActivity(lessonsCompleted = 1)
        }
    }

    /** Stores a level exam result; passing also completes the exam node. */
    suspend fun recordEnglishExamResult(
        result: com.mss.mimesis.data.model.EnglishExamResult,
        passed: Boolean,
    ) = update { current ->
        val newlyCompleted = passed && result.nodeId !in current.english.completedNodeIds
        val updated = current.copy(
            english = current.english.copy(
                examResults = current.english.examResults + (result.nodeId to result),
                completedNodeIds = if (newlyCompleted) {
                    current.english.completedNodeIds + result.nodeId
                } else {
                    current.english.completedNodeIds
                },
            ),
        )
        if (newlyCompleted) updated.withActivity(lessonsCompleted = 1) else updated
    }

    /** Stores the 0-5 self-assessment and schedules the first SRS review. */
    suspend fun recordEnglishSelfScores(scores: Map<String, Int>) = update { current ->
        val now = System.currentTimeMillis()
        val words = current.english.words.toMutableMap()
        scores.forEach { (wordId, score) ->
            val existing = words[wordId]
                ?: com.mss.mimesis.data.model.EnglishWordProgress(wordId = wordId)
            words[wordId] = existing.copy(
                selfScore = score.coerceIn(0, 5),
                firstSeenAtMillis = if (existing.firstSeenAtMillis == 0L) {
                    now
                } else {
                    existing.firstSeenAtMillis
                },
                nextReviewAtMillis = if (existing.nextReviewAtMillis == 0L) {
                    now + DAY_MILLIS
                } else {
                    existing.nextReviewAtMillis
                },
                intervalDays = if (existing.intervalDays == 0) 1 else existing.intervalDays,
                lastReviewedAtMillis = now,
            )
        }
        current.copy(english = current.english.copy(words = words))
    }

    /** Objective evidence from minigames/reviews; drives SRS spacing. */
    suspend fun recordEnglishAnswer(wordId: String, correct: Boolean) = update { current ->
        val now = System.currentTimeMillis()
        val existing = current.english.words[wordId]
            ?: com.mss.mimesis.data.model.EnglishWordProgress(wordId = wordId)
        val interval = if (correct) {
            when {
                existing.intervalDays <= 0 -> 1
                existing.intervalDays == 1 -> 3
                existing.intervalDays == 3 -> 7
                else -> (existing.intervalDays * 2).coerceAtMost(60)
            }
        } else {
            1
        }
        val updated = existing.copy(
            correctCount = existing.correctCount + if (correct) 1 else 0,
            wrongCount = existing.wrongCount + if (correct) 0 else 1,
            firstSeenAtMillis = if (existing.firstSeenAtMillis == 0L) {
                now
            } else {
                existing.firstSeenAtMillis
            },
            lastReviewedAtMillis = now,
            intervalDays = interval,
            nextReviewAtMillis = now + interval * DAY_MILLIS,
        )
        current.copy(
            english = current.english.copy(
                words = current.english.words + (wordId to updated),
            ),
        )
    }

    /**
     * Active review (Marcos, 28/12/2026): the prompt is in Portuguese and
     * the student writes and speaks the English word. Writing and speaking
     * keep separate subscores and intervals; a null result means that side
     * was skipped or recognition failed and is never counted as an error.
     * The word's next review is whichever side comes due first.
     */
    suspend fun recordEnglishReview(
        wordId: String,
        writingCorrect: Boolean?,
        speakingCorrect: Boolean?,
    ) = update { current ->
        val now = System.currentTimeMillis()
        val existing = current.english.words[wordId]
            ?: com.mss.mimesis.data.model.EnglishWordProgress(wordId = wordId)
        fun nextInterval(currentDays: Int, correct: Boolean?): Int = when {
            correct == null -> currentDays
            !correct -> 1
            currentDays <= 0 -> 1
            currentDays == 1 -> 3
            currentDays == 3 -> 7
            currentDays == 7 -> 14
            currentDays == 14 -> 30
            currentDays == 30 -> 60
            else -> 120
        }
        val writingInterval = nextInterval(existing.writingIntervalDays, writingCorrect)
        val speakingInterval = nextInterval(existing.speakingIntervalDays, speakingCorrect)
        val nextWriting = if (writingCorrect == null) {
            existing.nextWritingReviewAtMillis
        } else {
            now + writingInterval * DAY_MILLIS
        }
        val nextSpeaking = if (speakingCorrect == null) {
            existing.nextSpeakingReviewAtMillis
        } else {
            now + speakingInterval * DAY_MILLIS
        }
        val anyCorrect = writingCorrect == true || speakingCorrect == true
        val anyWrong = writingCorrect == false || speakingCorrect == false
        val updated = existing.copy(
            correctCount = existing.correctCount + if (anyCorrect && !anyWrong) 1 else 0,
            wrongCount = existing.wrongCount + if (anyWrong) 1 else 0,
            writingCorrectCount = existing.writingCorrectCount +
                if (writingCorrect == true) 1 else 0,
            writingWrongCount = existing.writingWrongCount +
                if (writingCorrect == false) 1 else 0,
            speakingCorrectCount = existing.speakingCorrectCount +
                if (speakingCorrect == true) 1 else 0,
            speakingWrongCount = existing.speakingWrongCount +
                if (speakingCorrect == false) 1 else 0,
            writingDifficultyCount = existing.writingDifficultyCount +
                if (writingCorrect == false) 1 else 0,
            writingIntervalDays = writingInterval,
            speakingIntervalDays = speakingInterval,
            nextWritingReviewAtMillis = nextWriting,
            nextSpeakingReviewAtMillis = nextSpeaking,
            intervalDays = minOf(
                writingInterval.takeIf { it > 0 } ?: Int.MAX_VALUE,
                speakingInterval.takeIf { it > 0 } ?: Int.MAX_VALUE,
            ).takeIf { it != Int.MAX_VALUE } ?: existing.intervalDays,
            nextReviewAtMillis = listOf(nextWriting, nextSpeaking)
                .filter { it > 0 }.minOrNull() ?: existing.nextReviewAtMillis,
            firstSeenAtMillis = if (existing.firstSeenAtMillis == 0L) {
                now
            } else {
                existing.firstSeenAtMillis
            },
            lastReviewedAtMillis = now,
        )
        current.copy(
            english = current.english.copy(
                words = current.english.words + (wordId to updated),
            ),
        )
    }

    suspend fun recordEnglishPodcastReport(
        report: com.mss.mimesis.data.model.EnglishPodcastReport,
    ) = update { current ->
        val newlyCompleted = report.nodeId !in current.english.completedNodeIds
        val updated = current.copy(
            english = current.english.copy(
                podcastReports = current.english.podcastReports + (report.nodeId to report),
                completedNodeIds = if (newlyCompleted) {
                    current.english.completedNodeIds + report.nodeId
                } else {
                    current.english.completedNodeIds
                },
            ),
        )
        if (newlyCompleted) updated.withActivity(lessonsCompleted = 1) else updated
    }

    /**
     * Stores the dictation report and marks the matched words as writing
     * difficulty in the individual bank, pulling their SRS review to
     * tomorrow so personalization prioritizes them.
     */
    suspend fun recordEnglishDictationReport(
        report: com.mss.mimesis.data.model.EnglishDictationReport,
        wrongWordIds: List<String>,
    ) = update { current ->
        val now = System.currentTimeMillis()
        val words = current.english.words.toMutableMap()
        wrongWordIds.distinct().forEach { wordId ->
            val existing = words[wordId]
                ?: com.mss.mimesis.data.model.EnglishWordProgress(wordId = wordId)
            words[wordId] = existing.copy(
                writingDifficultyCount = existing.writingDifficultyCount + 1,
                firstSeenAtMillis = if (existing.firstSeenAtMillis == 0L) {
                    now
                } else {
                    existing.firstSeenAtMillis
                },
                intervalDays = 1,
                nextReviewAtMillis = now + DAY_MILLIS,
            )
        }
        val newlyCompleted = report.nodeId !in current.english.completedNodeIds
        val updated = current.copy(
            english = current.english.copy(
                words = words,
                dictationReports = current.english.dictationReports +
                    (report.nodeId to report),
                completedNodeIds = if (newlyCompleted) {
                    current.english.completedNodeIds + report.nodeId
                } else {
                    current.english.completedNodeIds
                },
            ),
        )
        if (newlyCompleted) updated.withActivity(lessonsCompleted = 1) else updated
    }

    suspend fun recordEnglishPlacement(level: Int, score: Int) = update { current ->
        current.copy(
            english = current.english.copy(
                placementLevel = level,
                placementScore = score,
            ),
        )
    }

    /**
     * Adds activity to one local calendar day (today by default; unmarking a
     * lesson passes its completion day so that day's count is decremented).
     * Counts never go below zero, and every change stamps
     * [UserProgress.activityUpdatedAtMillis] for account sync.
     */
    private fun UserProgress.withActivity(
        lessonsOpened: Int = 0,
        cardsReviewed: Int = 0,
        questionsAnswered: Int = 0,
        studySeconds: Long = 0L,
        lessonsCompleted: Int = 0,
        atMillis: Long = System.currentTimeMillis(),
    ): UserProgress {
        val day = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(atMillis))
        val existing = activityDays[day] ?: DayActivity()
        return copy(
            activityDays = activityDays + (day to existing.copy(
                lessonsOpened = (existing.lessonsOpened + lessonsOpened).coerceAtLeast(0),
                cardsReviewed = (existing.cardsReviewed + cardsReviewed).coerceAtLeast(0),
                questionsAnswered = (existing.questionsAnswered + questionsAnswered)
                    .coerceAtLeast(0),
                studySeconds = (existing.studySeconds + studySeconds).coerceAtLeast(0L),
                lessonsCompleted = (existing.lessonsCompleted + lessonsCompleted)
                    .coerceAtLeast(0),
            )),
            activityUpdatedAtMillis = System.currentTimeMillis(),
        )
    }

    private suspend fun updateLesson(
        subjectId: String,
        lessonId: String,
        transform: (LessonProgress) -> LessonProgress,
    ) = update { current ->
        val existing = current.lessons[lessonId] ?: LessonProgress(lessonId = lessonId, subjectId = subjectId)
        current.copy(
            lastSubjectId = subjectId,
            lastLessonId = lessonId,
            lessons = current.lessons + (lessonId to transform(existing)),
            unreadNewLessonIds = current.unreadNewLessonIds.filterNot { it == lessonId },
            unreadNewLessonDetectedAt = current.unreadNewLessonDetectedAt - lessonId,
        )
    }

    // Serialized: finishing a lesson fires several saves at once, and
    // concurrent writers sharing one .tmp file crashed the app when one
    // rename consumed the temp file before another save copied it.
    private suspend fun update(transform: (UserProgress) -> UserProgress) =
        updateMutex.withLock {
            withContext(Dispatchers.IO) {
                val next = transform(_progress.value)
                _progress.value = next
                runCatching {
                    file.parentFile?.mkdirs()
                    val temp = File.createTempFile(file.name, ".tmp", file.parentFile)
                    try {
                        temp.writeText(json.encodeToString(next), Charsets.UTF_8)
                        if (!temp.renameTo(file)) {
                            temp.copyTo(file, overwrite = true)
                        }
                    } finally {
                        temp.delete()
                    }
                }.onFailure { error ->
                    // Persistence failure must never crash the app; the
                    // in-memory state is already updated and the next
                    // save retries writing the full progress.
                    Log.e("ProgressStore", "Failed to persist user progress", error)
                }
            }
        }

    private fun loadSync(): UserProgress {
        if (!file.isFile) return UserProgress()
        return runCatching {
            json.decodeFromString<UserProgress>(file.readText(Charsets.UTF_8))
        }.getOrDefault(UserProgress())
    }
}
