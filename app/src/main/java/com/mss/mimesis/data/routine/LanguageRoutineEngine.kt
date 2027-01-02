package com.mss.mimesis.data.routine

import com.mss.mimesis.data.model.EnglishCourse
import com.mss.mimesis.data.model.EnglishNode
import com.mss.mimesis.data.model.EnglishProgress
import com.mss.mimesis.data.model.ExamDateKind
import com.mss.mimesis.data.model.RoutineDayGoal
import com.mss.mimesis.data.model.RoutineKind
import com.mss.mimesis.data.model.RoutineMode
import com.mss.mimesis.data.model.RoutinePlan
import com.mss.mimesis.data.model.RoutineStatus
import com.mss.mimesis.data.model.UserProgress
import com.mss.mimesis.data.model.masteredWordCount
import com.mss.mimesis.data.model.visibleNodes
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale
import java.util.UUID
import kotlin.math.ceil

/**
 * Planning and forecast engine for the language (English) weekly routine.
 *
 * Unlike exam routines, a language routine has no exam date and no FULL/FOCUS
 * cut: the student picks study weekdays, editable minutes per day, a reminder
 * time, and an optional CEFR target ("A2", "B1", "B2", "C1"). Daily load
 * reserves a realistic share for spaced-repetition (SRS) word review alongside
 * new lessons, and the forecast estimates when the target level will be reached.
 */
object LanguageRoutineEngine {

    const val ENGLISH_PATH_ID = "ingles"
    const val DEFAULT_MINUTES_PER_DAY = 30
    const val DEFAULT_START_TIME_MINUTES = 19 * 60
    val DEFAULT_WEEKDAYS: List<Int> = listOf(1, 2, 3, 4, 5)
    val TARGET_CEFR_OPTIONS: List<String> = listOf("A2", "B1", "B2", "C1")

    private const val MINUTES_PER_LESSON = 20.0
    private const val WORDS_PER_LESSON = 11.0
    private const val SRS_TIME_SHARE = 0.25
    private const val MAX_FORECAST_WEEKS = 260L

    private val DayKeyFormatter: DateTimeFormatter =
        DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.US)

    /** CEFR vocabulary thresholds aligned with [com.mss.mimesis.data.model.englishCefrLevel]. */
    fun targetWordsForCefr(cefr: String): Int = when (cefr.uppercase(Locale.US)) {
        "A1" -> 500
        "A2" -> 1000
        "B1" -> 2000
        "B2" -> 3500
        "C1" -> 5000
        "C2" -> 8000
        else -> 2000
    }

    data class LanguageForecast(
        val targetCefr: String,
        val currentWords: Int,
        val targetWords: Int,
        val weeksNeeded: Long,
        val estimatedDate: LocalDate,
        val alreadyReached: Boolean,
        val summaryText: String,
        val shortDateLabel: String,
    )

    data class LanguageTodayPlan(
        val isStudyDay: Boolean,
        val isPaused: Boolean,
        val plannedMinutes: Int,
        val lessonMinutes: Int,
        val reviewMinutes: Int,
        val plannedLessons: Int,
        val completedToday: Int,
        val dueReviewWords: Int,
        val plannedReviewWords: Int,
        val nextLevelNumber: Int?,
        val nextLevelTitle: String?,
        val nextNode: EnglishNode?,
        val forecast: LanguageForecast?,
    ) {
        val isGoalMetToday: Boolean
            get() = isStudyDay && !isPaused && plannedLessons > 0 && completedToday >= plannedLessons

        /** Lessons/activities of today's load still left to do. */
        val remainingLessonsToday: Int
            get() = (plannedLessons - completedToday).coerceAtLeast(0)

        /** Word reviews still pending today (due SRS words). */
        val remainingReviewWordsToday: Int
            get() = dueReviewWords.coerceAtLeast(0)
    }

    /**
     * Estimates when the student will reach [targetCefr] at the pace defined by
     * [weeklyMinutes], reserving [SRS_TIME_SHARE] of the weekly budget for SRS
     * word reviews so the forecast reflects sustainable retention.
     */
    fun estimateTargetArrival(
        targetCefr: String?,
        weeklyMinutes: Int,
        english: EnglishProgress,
        today: LocalDate = LocalDate.now(),
    ): LanguageForecast? {
        val normalized = targetCefr?.trim()?.uppercase(Locale.US)?.takeIf { it.isNotEmpty() }
            ?: return null
        val targetWords = targetWordsForCefr(normalized)
        val currentWords = english.masteredWordCount()
        if (currentWords >= targetWords) {
            return LanguageForecast(
                targetCefr = normalized,
                currentWords = currentWords,
                targetWords = targetWords,
                weeksNeeded = 0L,
                estimatedDate = today,
                alreadyReached = true,
                summaryText = "Você já alcançou o nível $normalized",
                shortDateLabel = "alcançado",
            )
        }
        if (weeklyMinutes <= 0) return null

        val newContentMinutesPerWeek = (weeklyMinutes * (1.0 - SRS_TIME_SHARE)).coerceAtLeast(10.0)
        val lessonsPerWeek = (newContentMinutesPerWeek / MINUTES_PER_LESSON).coerceAtLeast(0.5)
        val wordsPerWeek = lessonsPerWeek * WORDS_PER_LESSON
        val remainingWords = (targetWords - currentWords).coerceAtLeast(1)
        val weeksNeeded = ceil(remainingWords / wordsPerWeek)
            .toLong()
            .coerceIn(1L, MAX_FORECAST_WEEKS)
        val estimatedDate = today.plusWeeks(weeksNeeded)

        val ptBr = Locale("pt", "BR")
        val monthLower = estimatedDate.month
            .getDisplayName(TextStyle.FULL, ptBr)
            .lowercase(ptBr)
        val shortDateLabel = if (estimatedDate.year == today.year) {
            monthLower
        } else {
            "$monthLower de ${estimatedDate.year}"
        }
        val summaryText = "Nesse ritmo você chega no $normalized em $shortDateLabel"

        return LanguageForecast(
            targetCefr = normalized,
            currentWords = currentWords,
            targetWords = targetWords,
            weeksNeeded = weeksNeeded,
            estimatedDate = estimatedDate,
            alreadyReached = false,
            summaryText = summaryText,
            shortDateLabel = shortDateLabel,
        )
    }

    /**
     * Computes today's English routine queue: next lesson/activity in the
     * course trail plus the due SRS word review fitted inside the day's load.
     */
    fun todayPlan(
        course: EnglishCourse,
        plan: RoutinePlan,
        progress: UserProgress,
        today: LocalDate = LocalDate.now(),
        nowMillis: Long = System.currentTimeMillis(),
    ): LanguageTodayPlan {
        val weekday = today.dayOfWeek.value
        val isPaused = plan.status != RoutineStatus.ACTIVE
        val isStudyDay = !isPaused && weekday in plan.weekdays
        val plannedMinutes = if (isStudyDay) plan.minutesOn(weekday) else 0

        val english = progress.english
        val dueReviewWords = english.words.values.count {
            it.nextReviewAtMillis in 1..nowMillis
        }

        // Fit SRS review inside the day's total load without crowding out the lesson.
        val reviewMinutes = when {
            !isStudyDay || plannedMinutes <= 0 -> 0
            dueReviewWords <= 0 -> 0
            else -> {
                val estimatedNeeded = ceil(dueReviewWords * 0.6).toInt().coerceAtLeast(5)
                val maxShare = (plannedMinutes * 0.4).toInt().coerceAtLeast(5)
                minOf(estimatedNeeded, maxShare).coerceAtMost((plannedMinutes - 10).coerceAtLeast(0))
            }
        }
        val lessonMinutes = if (isStudyDay) {
            (plannedMinutes - reviewMinutes).coerceAtLeast(if (plannedMinutes > 0) 10 else 0)
        } else {
            0
        }
        val plannedReviewWords = if (dueReviewWords > 0 && reviewMinutes > 0) {
            minOf(dueReviewWords, (reviewMinutes * 2).coerceAtLeast(5))
        } else {
            0
        }
        val plannedLessons = if (isStudyDay && lessonMinutes > 0) {
            (lessonMinutes / MINUTES_PER_LESSON.toInt()).coerceAtLeast(1)
        } else {
            0
        }

        val dayKey = today.format(DayKeyFormatter)
        val activityCompleted = progress.activityDays[dayKey]?.lessonsCompleted ?: 0
        val zone = ZoneId.systemDefault()
        val stampedCompletions = progress.lessons.values.count { lp ->
            lp.manuallyCompleted && lp.completedAtMillis > 0L &&
                Instant.ofEpochMilli(lp.completedAtMillis).atZone(zone).toLocalDate() == today
        }
        val completedToday = maxOf(activityCompleted, stampedCompletions)

        val nextLevel = course.levels.firstOrNull { level ->
            level.visibleNodes().any { it.id !in english.completedNodeIds }
        } ?: course.levels.lastOrNull()
        val nextNode: EnglishNode? = nextLevel?.visibleNodes()
            ?.firstOrNull { it.id !in english.completedNodeIds }

        val forecast = estimateTargetArrival(
            targetCefr = plan.targetCefr,
            weeklyMinutes = plan.weeklyMinutes,
            english = english,
            today = today,
        )

        return LanguageTodayPlan(
            isStudyDay = isStudyDay,
            isPaused = isPaused,
            plannedMinutes = plannedMinutes,
            lessonMinutes = lessonMinutes,
            reviewMinutes = reviewMinutes,
            plannedLessons = plannedLessons,
            completedToday = completedToday,
            dueReviewWords = dueReviewWords,
            plannedReviewWords = plannedReviewWords,
            nextLevelNumber = nextLevel?.number,
            nextLevelTitle = nextLevel?.title,
            nextNode = nextNode,
            forecast = forecast,
        )
    }

    /** Creates or updates a [RoutinePlan] for the English course. */
    fun buildPlan(
        existing: RoutinePlan?,
        weekdays: List<Int>,
        minutesByWeekday: Map<Int, Int>,
        startTimeMinutes: Int,
        notify: Boolean,
        targetCefr: String?,
        nowMillis: Long = System.currentTimeMillis(),
    ): RoutinePlan {
        val sortedDays = weekdays.filter { it in 1..7 }.distinct().sorted()
        val normalizedMinutes = sortedDays.associate { day ->
            day.toString() to (minutesByWeekday[day] ?: DEFAULT_MINUTES_PER_DAY).coerceIn(10, 360)
        }
        val normalizedCefr = targetCefr?.trim()?.uppercase(Locale.US)?.takeIf { it.isNotEmpty() }
        return RoutinePlan(
            id = existing?.id ?: "lang-ingles-${UUID.randomUUID()}",
            kind = RoutineKind.LANGUAGE,
            pathId = ENGLISH_PATH_ID,
            title = "Inglês",
            subjectIds = emptyList(),
            lessonIds = emptyList(),
            examDateEpochDay = null,
            examDateKind = ExamDateKind.NONE,
            mode = RoutineMode.FULL,
            status = existing?.status?.takeIf { it != RoutineStatus.ARCHIVED } ?: RoutineStatus.ACTIVE,
            weekdays = sortedDays,
            minutesByWeekday = normalizedMinutes,
            startTimeMinutes = startTimeMinutes.coerceIn(0, 23 * 60 + 59),
            notify = notify,
            targetCefr = normalizedCefr,
            createdAtMillis = existing?.createdAtMillis?.takeIf { it > 0L } ?: nowMillis,
            updatedAtMillis = nowMillis,
        )
    }

    /**
     * Completion expectation shown on the English home routine block: the
     * target-level arrival forecast when a CEFR target is set, otherwise an
     * estimate of when the remaining course trail ends at the current pace.
     */
    fun completionForecastText(
        course: EnglishCourse,
        plan: RoutinePlan,
        progress: UserProgress,
        today: LocalDate = LocalDate.now(),
    ): String? {
        estimateTargetArrival(plan.targetCefr, plan.weeklyMinutes, progress.english, today)
            ?.let { return it.summaryText }
        if (plan.weeklyMinutes <= 0) return null
        val remainingNodes = course.levels.sumOf { level ->
            level.visibleNodes().count { it.id !in progress.english.completedNodeIds }
        }
        if (remainingNodes <= 0) return "Trilha de inglês concluída"
        val lessonsPerWeek = ((plan.weeklyMinutes * (1.0 - SRS_TIME_SHARE)) / MINUTES_PER_LESSON)
            .coerceAtLeast(0.5)
        val weeksNeeded = ceil(remainingNodes / lessonsPerWeek)
            .toLong()
            .coerceIn(1L, MAX_FORECAST_WEEKS)
        val estimatedDate = today.plusWeeks(weeksNeeded)
        val ptBr = Locale("pt", "BR")
        val monthLower = estimatedDate.month
            .getDisplayName(TextStyle.FULL, ptBr)
            .lowercase(ptBr)
        val label = if (estimatedDate.year == today.year) {
            monthLower
        } else {
            "$monthLower de ${estimatedDate.year}"
        }
        return "Nesse ritmo você termina a trilha em $label"
    }

    /** Daily goal snapshot for the Progress monthly map. */
    fun dayGoalSnapshot(plan: RoutinePlan, todayPlan: LanguageTodayPlan): RoutineDayGoal? {
        if (!todayPlan.isStudyDay || todayPlan.plannedLessons <= 0) return null
        return RoutineDayGoal(
            plannedLessons = todayPlan.plannedLessons,
            plannedMinutes = todayPlan.plannedMinutes,
            routineId = plan.id,
        )
    }
}
