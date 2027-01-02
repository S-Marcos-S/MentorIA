package com.mss.mimesis.data.routine

import com.mss.mimesis.data.model.ContentManifest
import com.mss.mimesis.data.model.LessonItem
import com.mss.mimesis.data.model.RoutineMode
import com.mss.mimesis.data.model.RoutinePlan
import com.mss.mimesis.data.model.RoutineStatus
import com.mss.mimesis.data.model.SubjectItem
import com.mss.mimesis.data.model.TopicStudyMode
import com.mss.mimesis.data.model.UserProgress
import java.time.LocalDate
import kotlin.math.ceil
import kotlin.math.roundToInt

/**
 * Planning engine for the weekly routine. Pure functions over the catalog
 * and the student's progress — no Android, no I/O — so every screen shows
 * the same numbers.
 *
 * Rules (Marcos + two external reviews, 2027-01-02):
 * - Capacity is computed in minutes, not lesson count. Available time is
 *   not all productive: breaks, review and exercises live inside the
 *   session, so only [PRODUCTIVE_FRACTION] of the chosen minutes counts
 *   toward new content, and the remaining content carries a safety
 *   margin ([CONTENT_MARGIN]).
 * - Capacity bands are indicators, never a guarantee of finishing.
 * - Focus mode cuts by coherent sets: whole cronograma topics, highest
 *   ENEM incidence weight first, keeping every subject represented and
 *   the pedagogical order inside each subject.
 * - The weekly grid is proportional to each subject's remaining load and
 *   includes EVERY subject of the goal; bigger subjects repeat on more
 *   days. Student pins are rules and never move.
 * - Pace is rechecked from real progress; when the plan no longer fits,
 *   the student is asked — time is never increased silently. Recovery
 *   has a ceiling: beyond [RECOVERY_CEILING_MINUTES] per day the honest
 *   recommendation is cutting content, not piling hours.
 */
object RoutineEngine {

    /** Share of a session that becomes new content (rest: breaks/review). */
    const val PRODUCTIVE_FRACTION = 0.80

    /** Safety margin over the raw remaining minutes. */
    const val CONTENT_MARGIN = 1.10

    /** Focus mode keeps roughly this share of the full content minutes. */
    const val FOCUS_FRACTION = 0.50

    /** Above this many minutes/day, recommend cutting instead of adding. */
    const val RECOVERY_CEILING_MINUTES = 360

    data class SubjectLoad(
        val subject: SubjectItem,
        /** Remaining selected lessons, pedagogical order. */
        val lessons: List<LessonItem>,
        /** Effective minutes: review topics count questions only. */
        val minutes: Int,
        /** Lessons whose topic is marked REVIEW (questions only). */
        val reviewLessonIds: Set<String> = emptySet(),
    )

    enum class CapacityBand(val label: String) {
        COMFORTABLE("Cabe com folga"),
        POSSIBLE("Cabe, sem muita folga"),
        TIGHT("Apertado"),
        PARTIAL("Não cabe tudo"),
        NO_DATE("Sem data definida"),
        DONE("Conteúdo concluído"),
    }

    data class Capacity(
        val remainingLessons: Int,
        val remainingMinutes: Int,
        /** Study sessions left until the exam (exam day excluded). */
        val sessionsLeft: Int,
        val daysToExam: Int?,
        /** Productive minutes available until the exam. */
        val capacityMinutes: Int,
        /** capacity / need, 100 = exactly fits. Null without a date. */
        val percent: Int?,
        val band: CapacityBand,
        /** Minimum minutes on each chosen weekday to reach 100%. */
        val minimumMinutesPerDay: Int?,
        /** Forecast finish date at the current pace (no-date mode). */
        val forecastFinish: LocalDate?,
    )

    data class GridEntry(
        val subjectId: String,
        val subjectName: String,
        val minutes: Int,
        val lessons: Int,
        val pinned: Boolean,
    )

    data class DayGrid(
        val weekday: Int,
        val totalMinutes: Int,
        val entries: List<GridEntry>,
    )

    data class TodayBlock(
        val subjectId: String,
        val subjectName: String,
        val lessons: List<LessonItem>,
        val minutes: Int,
        /** Lessons in this block that are questions-only review. */
        val reviewLessonIds: Set<String> = emptySet(),
    )

    data class TodayPlan(
        val date: LocalDate,
        val isStudyDay: Boolean,
        val paused: Boolean,
        val blocks: List<TodayBlock>,
        /** Spaced-review minutes reserved today (flashcards of done lessons). */
        val reviewMinutes: Int,
        /** Simulado/question-block minutes reserved today (0 = none). */
        val simuladoMinutes: Int,
        val totalMinutes: Int,
        val plannedLessons: Int,
    )

    // ---- topics: study vs review (prior knowledge) -------------------------

    /** Cronograma topic key of a lesson (fallback: the lesson itself). */
    fun topicKey(lesson: LessonItem): String =
        lesson.curriculumTopicId ?: lesson.id

    fun topicTitle(lesson: LessonItem): String =
        lesson.curriculumTopicTitle ?: lesson.title
            .replace(Regex("""^\d+(\.\d+)?\s*[-–—:]\s*"""), "").trim()

    fun topicModeOf(
        topicModes: Map<String, TopicStudyMode>,
        lesson: LessonItem,
    ): TopicStudyMode =
        topicModes["${lesson.subjectId}|${topicKey(lesson)}"]
            ?: TopicStudyMode.STUDY

    /**
     * Effective minutes of one lesson in the plan. STUDY = full lesson.
     * REVIEW = questions only: ~1.5 min per question, capped at 60% of
     * the full lesson so marking prior knowledge always shrinks the load.
     */
    fun lessonMinutes(lesson: LessonItem, mode: TopicStudyMode): Int {
        val full = lesson.durationMinutes.coerceAtLeast(1)
        if (mode == TopicStudyMode.STUDY) return full
        val questions = if (lesson.questionCount > 0) {
            ceil(lesson.questionCount * 1.5).toInt()
        } else {
            ceil(full * 0.35).toInt()
        }
        val cap = ceil(full * 0.6).toInt().coerceAtLeast(5)
        return questions.coerceIn(5, cap)
    }

    data class TopicGroup(
        val subjectId: String,
        val key: String,
        val title: String,
        val lessons: List<LessonItem>,
        val studyMinutes: Int,
        val reviewMinutes: Int,
    )

    /** Remaining topics of a subject, pedagogical order (setup/edit UI). */
    fun topicsOf(
        subject: SubjectItem,
        progress: UserProgress,
    ): List<TopicGroup> {
        val skipped = progress.skippedLessonIds.toSet()
        val remaining = subject.lessons.sortedBy { it.order }
            .filter { !isDone(progress, it.id) && it.id !in skipped }
        return remaining.groupBy { topicKey(it) }.values.map { lessons ->
            TopicGroup(
                subjectId = subject.id,
                key = topicKey(lessons.first()),
                title = topicTitle(lessons.first()),
                lessons = lessons,
                studyMinutes = lessons.sumOf {
                    lessonMinutes(it, TopicStudyMode.STUDY)
                },
                reviewMinutes = lessons.sumOf {
                    lessonMinutes(it, TopicStudyMode.REVIEW)
                },
            )
        }
    }

    // ---- content selection -------------------------------------------------

    private fun isDone(progress: UserProgress, lessonId: String): Boolean =
        progress.lessons[lessonId]?.manuallyCompleted == true

    /**
     * Lessons selected for a mode, per subject, excluding completed and
     * skipped. FULL = everything; FOCUS = highest-weight topics first
     * until roughly [FOCUS_FRACTION] of the subject's minutes, at least
     * one topic per subject so no subject disappears from the grid.
     */
    fun selectLessons(
        subjects: List<SubjectItem>,
        mode: RoutineMode,
        weights: Map<String, Int>,
        progress: UserProgress,
        topicModes: Map<String, TopicStudyMode> = emptyMap(),
    ): Map<String, List<LessonItem>> {
        val skipped = progress.skippedLessonIds.toSet()
        return subjects.associate { subject ->
            val remaining = subject.lessons
                .sortedBy { it.order }
                .filter { !isDone(progress, it.id) && it.id !in skipped }
            val selected = when (mode) {
                RoutineMode.FULL -> remaining
                RoutineMode.FOCUS -> focusCut(remaining, weights, topicModes)
            }
            subject.id to selected
        }
    }

    private fun focusCut(
        remaining: List<LessonItem>,
        weights: Map<String, Int>,
        topicModes: Map<String, TopicStudyMode> = emptyMap(),
    ): List<LessonItem> {
        if (remaining.size <= 2) return remaining
        val totalMinutes = remaining.sumOf {
            lessonMinutes(it, topicModeOf(topicModes, it))
        }
        val target = (totalMinutes * FOCUS_FRACTION).roundToInt().coerceAtLeast(1)
        // Group by cronograma topic (fallback: the lesson itself) so the
        // cut keeps coherent sets instead of slicing a topic in half.
        val topics = remaining.groupBy { it.curriculumTopicId ?: it.id }
        val rankedTopics = topics.entries.sortedWith(
            compareByDescending<Map.Entry<String, List<LessonItem>>> { entry ->
                weights[entry.key] ?: entry.value.maxOfOrNull {
                    weights[it.curriculumTopicId] ?: 0
                } ?: 0
            }.thenBy { entry -> entry.value.minOf { it.order } },
        )
        val chosen = mutableSetOf<String>()
        var minutes = 0
        for ((_, lessons) in rankedTopics) {
            if (minutes >= target && chosen.isNotEmpty()) break
            lessons.forEach { chosen.add(it.id) }
            minutes += lessons.sumOf {
                lessonMinutes(it, topicModeOf(topicModes, it))
            }
        }
        // Back to pedagogical order: prerequisites stay before dependents.
        return remaining.filter { it.id in chosen }
    }

    /** Remaining load per subject under a saved plan's snapshot. */
    fun loadsForPlan(
        manifest: ContentManifest,
        plan: RoutinePlan,
        progress: UserProgress,
    ): List<SubjectLoad> {
        val snapshot = plan.lessonIds.toSet()
        val skipped = progress.skippedLessonIds.toSet()
        val byId = manifest.subjects.associateBy { it.id }
        return plan.subjectIds.mapNotNull { byId[it] }.map { subject ->
            val lessons = subject.lessons
                .sortedBy { it.order }
                .filter {
                    (snapshot.isEmpty() || it.id in snapshot) &&
                        !isDone(progress, it.id) && it.id !in skipped
                }
            loadOf(subject, lessons, plan.topicModes)
        }
    }

    fun loadsForSelection(
        subjects: List<SubjectItem>,
        selection: Map<String, List<LessonItem>>,
        topicModes: Map<String, TopicStudyMode> = emptyMap(),
    ): List<SubjectLoad> = subjects.map { subject ->
        loadOf(subject, selection[subject.id].orEmpty(), topicModes)
    }

    private fun loadOf(
        subject: SubjectItem,
        lessons: List<LessonItem>,
        topicModes: Map<String, TopicStudyMode>,
    ): SubjectLoad {
        val reviewIds = lessons
            .filter { topicModeOf(topicModes, it) == TopicStudyMode.REVIEW }
            .map { it.id }.toSet()
        return SubjectLoad(
            subject = subject,
            lessons = lessons,
            minutes = lessons.sumOf {
                lessonMinutes(it, topicModeOf(topicModes, it))
            },
            reviewLessonIds = reviewIds,
        )
    }

    // ---- capacity ----------------------------------------------------------

    /** Study sessions from [today] (inclusive) to the exam (exclusive). */
    fun sessionsUntil(
        weekdays: List<Int>,
        examDate: LocalDate,
        today: LocalDate,
    ): Int {
        if (!examDate.isAfter(today)) return 0
        var count = 0
        var cursor = today
        while (cursor.isBefore(examDate)) {
            if (cursor.dayOfWeek.value in weekdays) count++
            cursor = cursor.plusDays(1)
        }
        return count
    }

    private fun capacityMinutesUntil(
        plan: RoutinePlan,
        examDate: LocalDate,
        today: LocalDate,
    ): Int {
        var total = 0
        var cursor = today
        while (cursor.isBefore(examDate)) {
            total += plan.minutesOn(cursor.dayOfWeek.value)
            cursor = cursor.plusDays(1)
        }
        return (total * PRODUCTIVE_FRACTION).roundToInt()
    }

    fun capacity(
        loads: List<SubjectLoad>,
        weekdays: List<Int>,
        minutesByWeekday: Map<String, Int>,
        examDate: LocalDate?,
        today: LocalDate = LocalDate.now(),
    ): Capacity {
        val remainingLessons = loads.sumOf { it.lessons.size }
        val remainingMinutes = loads.sumOf { it.minutes }
        val need = (remainingMinutes * CONTENT_MARGIN).roundToInt()
        val weekly = weekdays.sumOf { minutesByWeekday[it.toString()] ?: 0 }
        if (remainingMinutes == 0) {
            return Capacity(
                remainingLessons = 0,
                remainingMinutes = 0,
                sessionsLeft = 0,
                daysToExam = examDate?.let {
                    java.time.temporal.ChronoUnit.DAYS.between(today, it).toInt()
                },
                capacityMinutes = 0,
                percent = 100,
                band = CapacityBand.DONE,
                minimumMinutesPerDay = 0,
                forecastFinish = today,
            )
        }
        if (examDate == null) {
            val productiveWeekly = weekly * PRODUCTIVE_FRACTION
            val forecast = if (productiveWeekly > 0) {
                today.plusWeeks(ceil(need / productiveWeekly).toLong())
            } else {
                null
            }
            return Capacity(
                remainingLessons = remainingLessons,
                remainingMinutes = remainingMinutes,
                sessionsLeft = 0,
                daysToExam = null,
                capacityMinutes = 0,
                percent = null,
                band = CapacityBand.NO_DATE,
                minimumMinutesPerDay = null,
                forecastFinish = forecast,
            )
        }
        val sessions = sessionsUntil(weekdays, examDate, today)
        var rawMinutes = 0
        var cursor = today
        while (cursor.isBefore(examDate)) {
            val weekday = cursor.dayOfWeek.value
            if (weekday in weekdays) rawMinutes += minutesByWeekday[weekday.toString()] ?: 0
            cursor = cursor.plusDays(1)
        }
        val capacityMinutes = (rawMinutes * PRODUCTIVE_FRACTION).roundToInt()
        val percent = if (need > 0) capacityMinutes * 100 / need else 100
        val band = when {
            percent >= 120 -> CapacityBand.COMFORTABLE
            percent >= 100 -> CapacityBand.POSSIBLE
            percent >= 80 -> CapacityBand.TIGHT
            else -> CapacityBand.PARTIAL
        }
        val minimum = if (sessions > 0) {
            val perDay = need / (sessions * PRODUCTIVE_FRACTION)
            (ceil(perDay / 5.0) * 5).toInt().coerceIn(10, 720)
        } else {
            null
        }
        return Capacity(
            remainingLessons = remainingLessons,
            remainingMinutes = remainingMinutes,
            sessionsLeft = sessions,
            daysToExam = java.time.temporal.ChronoUnit.DAYS
                .between(today, examDate).toInt(),
            capacityMinutes = capacityMinutes,
            percent = percent,
            band = band,
            minimumMinutesPerDay = minimum,
            forecastFinish = null,
        )
    }

    fun capacityForPlan(
        manifest: ContentManifest,
        plan: RoutinePlan,
        progress: UserProgress,
        today: LocalDate = LocalDate.now(),
    ): Capacity = capacity(
        loads = loadsForPlan(manifest, plan, progress),
        weekdays = plan.weekdays,
        minutesByWeekday = plan.minutesByWeekday,
        examDate = plan.examDateEpochDay?.let { LocalDate.ofEpochDay(it) },
        today = today,
    )

    // ---- weekly grid -------------------------------------------------------

    /**
     * Proportional weekly grid with every subject present. Each subject's
     * weekly minutes follow its share of the remaining load; appearances
     * per week follow the same share (bigger subject, more days), at
     * least once. Pins fix a subject to the student's days; the rest is
     * distributed around them, least-loaded day first.
     */
    fun weeklyGrid(
        loads: List<SubjectLoad>,
        weekdays: List<Int>,
        minutesByWeekday: Map<String, Int>,
        pinnedSubjectDays: Map<String, List<Int>> = emptyMap(),
        subjectOrderByDay: Map<String, List<String>> = emptyMap(),
    ): List<DayGrid> {
        val days = weekdays.sorted()
        if (days.isEmpty()) return emptyList()
        val active = loads.filter { it.minutes > 0 }
        val totalLoad = active.sumOf { it.minutes }.coerceAtLeast(1)
        val weeklyMinutes = days.sumOf { minutesByWeekday[it.toString()] ?: 60 }
            .coerceAtLeast(1)

        // Appearances per subject: proportional to load, 1..days, aiming
        // at about two subjects per study day.
        val targetSlots = maxOf(days.size * 2, active.size)
        val appearances = active.associate { load ->
            val share = load.minutes.toDouble() / totalLoad
            val pinned = pinnedSubjectDays[load.subject.id]
                ?.filter { it in days }?.distinct()
            load.subject.id to when {
                !pinned.isNullOrEmpty() -> pinned.size
                else -> (share * targetSlots).roundToInt().coerceIn(1, days.size)
            }
        }

        val assigned = days.associateWith { mutableListOf<SubjectLoad>() }
        val dayLoad = days.associateWith { 0 }.toMutableMap()

        // Pins first: they are rules.
        for (load in active) {
            val pinned = pinnedSubjectDays[load.subject.id]
                ?.filter { it in days }?.distinct().orEmpty()
            for (day in pinned) {
                assigned.getValue(day).add(load)
                dayLoad[day] = dayLoad.getValue(day) + load.minutes
            }
        }
        // Then biggest subjects first into their least-loaded days,
        // preferring days where the subject is not already present.
        for (load in active.sortedByDescending { it.minutes }) {
            val already = days.filter { day ->
                assigned.getValue(day).any { it.subject.id == load.subject.id }
            }
            var missing = (appearances[load.subject.id] ?: 1) - already.size
            val candidates = days.filter { it !in already }
                .sortedBy { dayLoad.getValue(it) }
            for (day in candidates) {
                if (missing <= 0) break
                assigned.getValue(day).add(load)
                dayLoad[day] = dayLoad.getValue(day) + load.minutes
                missing--
            }
        }

        return days.map { day ->
            val dayMinutes = minutesByWeekday[day.toString()] ?: 60
            val subjectsToday = assigned.getValue(day)
            val order = subjectOrderByDay[day.toString()].orEmpty()
            val ordered = subjectsToday.sortedWith(
                compareBy<SubjectLoad> { load ->
                    order.indexOf(load.subject.id).takeIf { it >= 0 } ?: Int.MAX_VALUE
                }.thenByDescending { it.minutes },
            )
            val todayLoad = ordered.sumOf { it.minutes }.coerceAtLeast(1)
            val entries = ordered.map { load ->
                val share = load.minutes.toDouble() / todayLoad
                val minutes = (dayMinutes * share).roundToInt().coerceAtLeast(10)
                val avgLesson = if (load.lessons.isNotEmpty()) {
                    load.minutes.toDouble() / load.lessons.size
                } else {
                    25.0
                }
                GridEntry(
                    subjectId = load.subject.id,
                    subjectName = load.subject.name,
                    minutes = minutes,
                    lessons = (minutes / avgLesson).roundToInt().coerceAtLeast(1),
                    pinned = pinnedSubjectDays[load.subject.id]?.contains(day) == true,
                )
            }
            DayGrid(weekday = day, totalMinutes = dayMinutes, entries = entries)
        }
    }

    fun weeklyGridForPlan(
        manifest: ContentManifest,
        plan: RoutinePlan,
        progress: UserProgress,
    ): List<DayGrid> = weeklyGrid(
        loads = loadsForPlan(manifest, plan, progress),
        weekdays = plan.weekdays,
        minutesByWeekday = plan.minutesByWeekday,
        pinnedSubjectDays = plan.pinnedSubjectDays,
        subjectOrderByDay = plan.subjectOrderByDay,
    )

    // ---- today -------------------------------------------------------------

    /**
     * Today's queue from the grid: next lessons of each scheduled subject
     * filling its minutes, plus reserved review (spaced, from completed
     * content) and, on the last study day of the week, a simulado block.
     * Overdue review outranks new lessons when capacity is tight, so the
     * review reserve is taken first.
     */
    fun todayPlan(
        manifest: ContentManifest,
        plan: RoutinePlan,
        progress: UserProgress,
        today: LocalDate = LocalDate.now(),
    ): TodayPlan {
        val weekday = today.dayOfWeek.value
        val paused = plan.status != RoutineStatus.ACTIVE
        val isStudyDay = weekday in plan.weekdays
        if (paused || !isStudyDay) {
            return TodayPlan(
                date = today,
                isStudyDay = isStudyDay,
                paused = paused,
                blocks = emptyList(),
                reviewMinutes = 0,
                simuladoMinutes = 0,
                totalMinutes = 0,
                plannedLessons = 0,
            )
        }
        val totalMinutes = plan.minutesOn(weekday)
        val grid = weeklyGridForPlan(manifest, plan, progress)
            .firstOrNull { it.weekday == weekday }
        val loads = loadsForPlan(manifest, plan, progress)
            .associateBy { it.subject.id }
        val hasCompleted = progress.lessons.values.any { it.manuallyCompleted }
        val reviewMinutes = if (hasCompleted) {
            (totalMinutes * 0.15).roundToInt().coerceIn(5, 30)
        } else {
            0
        }
        val isLastStudyDay = weekday == plan.weekdays.maxOrNull()
        val simuladoMinutes = if (isLastStudyDay && totalMinutes >= 60) {
            (totalMinutes * 0.25).roundToInt().coerceIn(15, 60)
        } else {
            0
        }
        val contentMinutes = (totalMinutes - reviewMinutes - simuladoMinutes)
            .coerceAtLeast(10)
        val entries = grid?.entries.orEmpty()
        val entryTotal = entries.sumOf { it.minutes }.coerceAtLeast(1)
        val blocks = entries.mapNotNull { entry ->
            val load = loads[entry.subjectId] ?: return@mapNotNull null
            if (load.lessons.isEmpty()) return@mapNotNull null
            val budget = (contentMinutes * entry.minutes / entryTotal)
                .coerceAtLeast(10)
            val picked = mutableListOf<LessonItem>()
            var used = 0
            for (lesson in load.lessons) {
                val cost = lessonMinutes(
                    lesson,
                    if (lesson.id in load.reviewLessonIds) {
                        TopicStudyMode.REVIEW
                    } else {
                        TopicStudyMode.STUDY
                    },
                )
                if (picked.isNotEmpty() && used + cost > budget) break
                picked.add(lesson)
                used += cost
                if (used >= budget) break
            }
            TodayBlock(
                subjectId = entry.subjectId,
                subjectName = entry.subjectName,
                lessons = picked,
                minutes = used,
                reviewLessonIds = picked.map { it.id }
                    .filter { it in load.reviewLessonIds }.toSet(),
            )
        }
        return TodayPlan(
            date = today,
            isStudyDay = true,
            paused = false,
            blocks = blocks,
            reviewMinutes = reviewMinutes,
            simuladoMinutes = simuladoMinutes,
            totalMinutes = totalMinutes,
            plannedLessons = blocks.sumOf { it.lessons.size },
        )
    }

    // ---- pace --------------------------------------------------------------

    data class PaceCheck(
        val capacity: Capacity,
        /** True when the current schedule no longer finishes by the exam. */
        val behindSchedule: Boolean,
        /** Minutes/day that would close the gap (null when hopeless/date). */
        val requiredMinutesPerDay: Int?,
        /** Honest recommendation: cut content instead of adding hours. */
        val recommendCut: Boolean,
    )

    fun paceCheck(
        manifest: ContentManifest,
        plan: RoutinePlan,
        progress: UserProgress,
        today: LocalDate = LocalDate.now(),
    ): PaceCheck {
        val capacity = capacityForPlan(manifest, plan, progress, today)
        val percent = capacity.percent
        val behind = plan.status == RoutineStatus.ACTIVE &&
            plan.examDateEpochDay != null &&
            percent != null && percent < 100 &&
            capacity.remainingMinutes > 0
        val required = capacity.minimumMinutesPerDay
        return PaceCheck(
            capacity = capacity,
            behindSchedule = behind,
            requiredMinutesPerDay = required,
            recommendCut = required != null &&
                required > RECOVERY_CEILING_MINUTES &&
                plan.mode == RoutineMode.FULL,
        )
    }

    /** Whether to surface the pace warning today (never nags daily). */
    fun shouldWarnPace(plan: RoutinePlan, today: LocalDate = LocalDate.now()): Boolean {
        val last = plan.paceDecisionEpochDay
        return last == 0L || today.toEpochDay() - last >= 7
    }

}
