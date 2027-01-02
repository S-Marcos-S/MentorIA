package com.mss.mimesis.data.model

import kotlinx.serialization.Serializable

/**
 * Weekly study routine ("rotina semanal", Marcos 2027-01-02).
 *
 * A routine is a plan over one goal: an exam track (ENEM, a concurso, CNH…)
 * with an optional exam date, or a language course (English) with an
 * optional target CEFR level and no exam. The student picks study weekdays,
 * a preferred time and minutes per day; the engine (RoutineEngine) turns
 * that into a proportional weekly grid with every subject of the goal,
 * a "today" queue, pace checks and notifications.
 *
 * [lessonIds] is the content snapshot chosen at creation (full content or
 * the focus cut). New lessons published later do NOT silently enter an
 * existing routine; the snapshot only changes when the student edits the
 * mode. Completions live in [UserProgress.lessons] and are never erased
 * by routine edits or sync.
 */
@Serializable
enum class RoutineKind { EXAM, LANGUAGE }

@Serializable
enum class RoutineMode { FULL, FOCUS }

@Serializable
enum class RoutineStatus { ACTIVE, PAUSED, COMPLETED, ARCHIVED }

@Serializable
enum class ExamDateKind { OFFICIAL, ESTIMATED, MANUAL, NONE }

/**
 * What the student already knows about one cronograma topic (Marcos,
 * 2027-01-02): STUDY = full lessons; REVIEW = prior knowledge, so the
 * topic enters the plan only with its questions and a smaller time
 * estimate. Unmarked topics are STUDY by default.
 */
@Serializable
enum class TopicStudyMode { STUDY, REVIEW }

@Serializable
data class RoutinePlan(
    val id: String,
    val kind: RoutineKind = RoutineKind.EXAM,
    /** Study path id ("enem", "concursos", "ingles", …) or "materias". */
    val pathId: String,
    val title: String,
    val subjectIds: List<String> = emptyList(),
    /** Content snapshot (see class doc); empty for language routines. */
    val lessonIds: List<String> = emptyList(),
    /** Exam day as epoch day; null = continuous routine, no date. */
    val examDateEpochDay: Long? = null,
    val examDateKind: ExamDateKind = ExamDateKind.NONE,
    val mode: RoutineMode = RoutineMode.FULL,
    val status: RoutineStatus = RoutineStatus.ACTIVE,
    /** ISO weekdays the student studies: 1 = Monday … 7 = Sunday. */
    val weekdays: List<Int> = listOf(1, 2, 3, 4, 5),
    /** Minutes per ISO weekday, keyed by weekday number as string. */
    val minutesByWeekday: Map<String, Int> = emptyMap(),
    /** Preferred start time, minutes after midnight. */
    val startTimeMinutes: Int = 19 * 60,
    val notify: Boolean = true,
    /**
     * Days the student pinned a subject to (subjectId -> ISO weekdays).
     * A pin is a rule: the automatic distribution never moves it and
     * redistributes the rest around it.
     */
    val pinnedSubjectDays: Map<String, List<Int>> = emptyMap(),
    /** Student-chosen subject order inside each weekday (ISO day -> ids). */
    val subjectOrderByDay: Map<String, List<String>> = emptyMap(),
    /**
     * Per-topic prior knowledge: "subjectId|topicKey" -> mode. Only
     * REVIEW entries need storing (absent = STUDY), but explicit STUDY
     * is accepted. Editable after creation; sync merges whole plans by
     * id/updatedAt and never erases completions.
     */
    val topicModes: Map<String, TopicStudyMode> = emptyMap(),
    /** Language routines: optional target CEFR level ("A2", "B1", …). */
    val targetCefr: String? = null,
    val createdAtMillis: Long = 0L,
    val updatedAtMillis: Long = 0L,
    /** Last pace-warning decision ("increase", "focus", "keep") + day. */
    val paceDecision: String? = null,
    val paceDecisionEpochDay: Long = 0L,
) {
    fun minutesOn(weekday: Int): Int =
        if (weekday in weekdays) minutesByWeekday[weekday.toString()] ?: 60 else 0

    val weeklyMinutes: Int get() = weekdays.sumOf { minutesOn(it) }

    fun topicMode(subjectId: String, topicKey: String): TopicStudyMode =
        topicModes["$subjectId|$topicKey"] ?: TopicStudyMode.STUDY
}

/**
 * Snapshot of what one calendar day was supposed to contain, recorded when
 * the day arrives under an active routine. Powers the monthly map:
 * weak color = studied something but did not fulfill the day's goal,
 * strong color + check = goal fulfilled. History survives later edits.
 */
@Serializable
data class RoutineDayGoal(
    val plannedLessons: Int = 0,
    val plannedMinutes: Int = 0,
    val routineId: String = "",
)

// Routine core shipped in v0.1.98.
