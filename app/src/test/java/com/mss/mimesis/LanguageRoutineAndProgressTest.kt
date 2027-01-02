package com.mss.mimesis

import com.mss.mimesis.data.model.DayActivity
import com.mss.mimesis.data.model.EnglishCourse
import com.mss.mimesis.data.model.EnglishLevel
import com.mss.mimesis.data.model.EnglishNode
import com.mss.mimesis.data.model.EnglishProgress
import com.mss.mimesis.data.model.EnglishWordProgress
import com.mss.mimesis.data.model.ExamDateKind
import com.mss.mimesis.data.model.LessonProgress
import com.mss.mimesis.data.model.RoutineDayGoal
import com.mss.mimesis.data.model.RoutineKind
import com.mss.mimesis.data.model.RoutinePlan
import com.mss.mimesis.data.model.RoutineStatus
import com.mss.mimesis.data.model.UserProgress
import com.mss.mimesis.data.routine.LanguageRoutineEngine
import com.mss.mimesis.data.routine.StudyReminderLogic
import com.mss.mimesis.ui.components.DayGoalStatus
import com.mss.mimesis.ui.components.computeFrequency
import com.mss.mimesis.ui.components.computeMonthCells
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.Month
import java.time.YearMonth
import java.time.ZoneId
import java.time.ZonedDateTime

class LanguageRoutineAndProgressTest {

    private fun sampleCourse(): EnglishCourse = EnglishCourse(
        levels = listOf(
            EnglishLevel(
                number = 0,
                bandId = "iniciantes",
                title = "Primeiros passos",
                cefr = "Pré-A1",
                nodes = listOf(
                    EnglishNode(id = "eng-l0-a1", type = "lesson", title = "Aula 1 · Cumprimentos"),
                    EnglishNode(id = "eng-l0-a2", type = "lesson", title = "Aula 2 · Apresentação"),
                ),
            ),
        ),
    )

    // ---- LanguageRoutineEngine ---------------------------------------------

    @Test
    fun `language routine buildPlan has no exam date and normalizes weekdays`() {
        val plan = LanguageRoutineEngine.buildPlan(
            existing = null,
            weekdays = listOf(5, 1, 3, 1, 9),
            minutesByWeekday = mapOf(1 to 45, 3 to 5, 5 to 60),
            startTimeMinutes = 19 * 60 + 30,
            notify = true,
            targetCefr = "b1",
            nowMillis = 1_000L,
        )

        assertEquals(RoutineKind.LANGUAGE, plan.kind)
        assertEquals(LanguageRoutineEngine.ENGLISH_PATH_ID, plan.pathId)
        assertNull(plan.examDateEpochDay)
        assertEquals(ExamDateKind.NONE, plan.examDateKind)
        assertEquals(listOf(1, 3, 5), plan.weekdays)
        assertEquals(45, plan.minutesOn(1))
        assertEquals(10, plan.minutesOn(3)) // clamped to minimum 10
        assertEquals(60, plan.minutesOn(5))
        assertEquals("B1", plan.targetCefr)
        assertTrue(plan.notify)
    }

    @Test
    fun `language forecast formats target arrival sentence and handles reached or empty`() {
        val today = LocalDate.of(2027, 1, 4)

        assertNull(
            LanguageRoutineEngine.estimateTargetArrival(
                targetCefr = null,
                weeklyMinutes = 150,
                english = EnglishProgress(),
                today = today,
            ),
        )

        assertNull(
            LanguageRoutineEngine.estimateTargetArrival(
                targetCefr = "B1",
                weeklyMinutes = 0,
                english = EnglishProgress(),
                today = today,
            ),
        )

        val forecast = LanguageRoutineEngine.estimateTargetArrival(
            targetCefr = "B1",
            weeklyMinutes = 300,
            english = EnglishProgress(),
            today = today,
        )
        assertNotNull(forecast)
        assertFalse(forecast!!.alreadyReached)
        assertTrue(forecast.summaryText.startsWith("Nesse ritmo você chega no B1 em "))
        assertTrue(forecast.weeksNeeded > 0)

        val mastered = (1..1000).associate { i ->
            "w$i" to EnglishWordProgress(wordId = "w$i", correctCount = 3, wrongCount = 0)
        }
        val reached = LanguageRoutineEngine.estimateTargetArrival(
            targetCefr = "A2",
            weeklyMinutes = 150,
            english = EnglishProgress(words = mastered),
            today = today,
        )
        assertNotNull(reached)
        assertTrue(reached!!.alreadyReached)
        assertEquals(0L, reached.weeksNeeded)
    }

    @Test
    fun `language todayPlan includes SRS review inside daily budget and picks next node`() {
        val today = LocalDate.of(2027, 1, 4) // Monday (1)
        val nowMillis = 1_700_000_000_000L
        val plan = LanguageRoutineEngine.buildPlan(
            existing = null,
            weekdays = listOf(1, 2, 3, 4, 5),
            minutesByWeekday = (1..5).associateWith { 40 },
            startTimeMinutes = 19 * 60,
            notify = true,
            targetCefr = "B1",
            nowMillis = nowMillis,
        )
        val dueWords = (1..15).associate { i ->
            "w$i" to EnglishWordProgress(
                wordId = "w$i",
                nextReviewAtMillis = nowMillis - 10_000L,
            )
        }
        val progress = UserProgress(
            english = EnglishProgress(
                completedNodeIds = listOf("eng-l0-a1"),
                words = dueWords,
            ),
        )

        val todayPlan = LanguageRoutineEngine.todayPlan(
            course = sampleCourse(),
            plan = plan,
            progress = progress,
            today = today,
            nowMillis = nowMillis,
        )

        assertTrue(todayPlan.isStudyDay)
        assertEquals(40, todayPlan.plannedMinutes)
        assertTrue(todayPlan.reviewMinutes > 0)
        assertEquals(todayPlan.plannedMinutes, todayPlan.lessonMinutes + todayPlan.reviewMinutes)
        assertEquals(15, todayPlan.dueReviewWords)
        assertTrue(todayPlan.plannedReviewWords in 1..15)
        assertEquals("eng-l0-a2", todayPlan.nextNode?.id)
        assertFalse(todayPlan.isGoalMetToday)

        val snapshot = LanguageRoutineEngine.dayGoalSnapshot(plan, todayPlan)
        assertNotNull(snapshot)
        assertEquals(todayPlan.plannedLessons, snapshot!!.plannedLessons)

        // Home routine block numbers: remaining today + pending review.
        assertEquals(todayPlan.plannedLessons, todayPlan.remainingLessonsToday)
        assertEquals(15, todayPlan.remainingReviewWordsToday)
    }

    @Test
    fun `completion forecast uses target level or falls back to trail end`() {
        val today = LocalDate.of(2027, 1, 4)
        val withTarget = LanguageRoutineEngine.buildPlan(
            existing = null,
            weekdays = listOf(1, 2, 3, 4, 5),
            minutesByWeekday = (1..5).associateWith { 40 },
            startTimeMinutes = 19 * 60,
            notify = true,
            targetCefr = "B1",
            nowMillis = 1_700_000_000_000L,
        )
        val targetText = LanguageRoutineEngine.completionForecastText(
            course = sampleCourse(),
            plan = withTarget,
            progress = UserProgress(),
            today = today,
        )
        assertTrue(targetText!!.contains("B1"))

        val noTarget = withTarget.copy(targetCefr = null)
        val trailText = LanguageRoutineEngine.completionForecastText(
            course = sampleCourse(),
            plan = noTarget,
            progress = UserProgress(),
            today = today,
        )
        assertTrue(trailText!!.contains("termina a trilha"))
    }

    // ---- Progress day rule & navigable monthly map -------------------------

    @Test
    fun `opening app or lesson without completion does not mark day as studied`() {
        val today = LocalDate.of(2027, 1, 4)
        val dayActivity = DayActivity(
            lessonsOpened = 4,
            lessonsCompleted = 0,
            studySeconds = 900L,
        )
        assertFalse(dayActivity.studied)

        val progress = UserProgress(
            activityDays = mapOf("2027-01-04" to dayActivity),
        )
        val summary = computeFrequency(progress, today = today)
        val todayCell = summary.week.first { it.date == today }

        assertFalse(todayCell.studied)
        assertEquals(DayGoalStatus.NONE, todayCell.goalStatus)
        assertEquals(0, summary.studiedThisWeek)
        assertEquals(0, summary.streakDays)
    }

    @Test
    fun `progress distinguishes partial study from fulfilled daily goal`() {
        val today = LocalDate.of(2027, 3, 15)
        val progress = UserProgress(
            activityDays = mapOf(
                "2027-03-10" to DayActivity(lessonsOpened = 2, lessonsCompleted = 1),
                "2027-03-11" to DayActivity(lessonsOpened = 3, lessonsCompleted = 3),
                "2027-03-12" to DayActivity(lessonsOpened = 1, lessonsCompleted = 1),
            ),
            routineDayGoals = mapOf(
                "2027-03-10" to RoutineDayGoal(plannedLessons = 3, plannedMinutes = 60, routineId = "r1"),
                "2027-03-11" to RoutineDayGoal(plannedLessons = 3, plannedMinutes = 60, routineId = "r1"),
            ),
        )

        val cells = computeMonthCells(progress, YearMonth.of(2027, 3), today = today)
            .filterNotNull()
            .associateBy { it.date }

        val partialDay = cells.getValue(LocalDate.of(2027, 3, 10))
        assertTrue(partialDay.studied)
        assertEquals(DayGoalStatus.PARTIAL, partialDay.goalStatus)

        val fulfilledDay = cells.getValue(LocalDate.of(2027, 3, 11))
        assertTrue(fulfilledDay.studied)
        assertEquals(DayGoalStatus.FULFILLED, fulfilledDay.goalStatus)

        // Day with completed lesson and no routine goal counts as fulfilled.
        val unscheduledStudiedDay = cells.getValue(LocalDate.of(2027, 3, 12))
        assertTrue(unscheduledStudiedDay.studied)
        assertEquals(DayGoalStatus.FULFILLED, unscheduledStudiedDay.goalStatus)
    }

    @Test
    fun `computeMonthCells covers all twelve months with aligned 7-column grids`() {
        val today = LocalDate.of(2027, 6, 15)
        val progress = UserProgress()

        for (month in Month.entries) {
            val ym = YearMonth.of(2027, month)
            val cells = computeMonthCells(progress, ym, today = today)
            assertEquals(0, cells.size % 7)
            val nonNullDays = cells.filterNotNull()
            assertEquals(ym.lengthOfMonth(), nonNullDays.size)
            assertEquals(ym.atDay(1), nonNullDays.first().date)
            assertEquals(ym.atEndOfMonth(), nonNullDays.last().date)
        }
    }

    // ---- Study reminder rules ----------------------------------------------

    @Test
    fun `reminder is suppressed when student already completed a lesson today`() {
        val zone = ZoneId.of("America/Sao_Paulo")
        val today = LocalDate.of(2027, 1, 4) // Monday (1)
        val plan = RoutinePlan(
            id = "lang-1",
            kind = RoutineKind.LANGUAGE,
            pathId = "ingles",
            title = "Inglês",
            status = RoutineStatus.ACTIVE,
            weekdays = listOf(1, 2, 3, 4, 5),
            minutesByWeekday = mapOf("1" to 30),
            startTimeMinutes = 19 * 60,
            notify = true,
        )

        // Opened app only -> still eligible to notify.
        val openedOnly = UserProgress(
            activityDays = mapOf("2027-01-04" to DayActivity(lessonsOpened = 2, lessonsCompleted = 0)),
            routines = listOf(plan),
        )
        assertNotNull(StudyReminderLogic.shouldNotifyNow(openedOnly, plan.id, today, zone))

        // Completed via activityDays -> suppressed.
        val studiedActivity = UserProgress(
            activityDays = mapOf("2027-01-04" to DayActivity(lessonsOpened = 1, lessonsCompleted = 1)),
            routines = listOf(plan),
        )
        assertNull(StudyReminderLogic.shouldNotifyNow(studiedActivity, plan.id, today, zone))

        // Completed via LessonProgress timestamp -> suppressed.
        val completedAt = today.atTime(10, 0).atZone(zone).toInstant().toEpochMilli()
        val studiedTimestamp = UserProgress(
            lessons = mapOf(
                "l1" to LessonProgress(
                    lessonId = "l1",
                    subjectId = "enem-matematica",
                    manuallyCompleted = true,
                    completedAtMillis = completedAt,
                ),
            ),
            routines = listOf(plan),
        )
        assertNull(StudyReminderLogic.shouldNotifyNow(studiedTimestamp, plan.id, today, zone))

        // Off day (Saturday = 6) -> suppressed.
        val saturday = LocalDate.of(2027, 1, 9)
        assertNull(StudyReminderLogic.shouldNotifyNow(openedOnly, plan.id, saturday, zone))
    }

    @Test
    fun `nextTrigger selects earliest upcoming routine and messages contain no guilt`() {
        val zone = ZoneId.of("America/Sao_Paulo")
        val mondayMorning = ZonedDateTime.of(2027, 1, 4, 9, 0, 0, 0, zone)
        val langPlan = RoutinePlan(
            id = "lang-1",
            kind = RoutineKind.LANGUAGE,
            pathId = "ingles",
            title = "Inglês",
            status = RoutineStatus.ACTIVE,
            weekdays = listOf(1, 3, 5),
            startTimeMinutes = 19 * 60,
            notify = true,
        )
        val examPlan = RoutinePlan(
            id = "exam-1",
            kind = RoutineKind.EXAM,
            pathId = "enem",
            title = "ENEM",
            status = RoutineStatus.ACTIVE,
            weekdays = listOf(1, 2, 3, 4, 5),
            startTimeMinutes = 18 * 60,
            notify = true,
        )
        val disabledPlan = langPlan.copy(id = "disabled", startTimeMinutes = 10 * 60, notify = false)

        val next = StudyReminderLogic.nextTrigger(
            routines = listOf(langPlan, examPlan, disabledPlan),
            now = mondayMorning,
        )
        assertNotNull(next)
        assertEquals("exam-1", next!!.routineId)
        val expectedMillis = ZonedDateTime.of(2027, 1, 4, 18, 0, 0, 0, zone)
            .toInstant().toEpochMilli()
        assertEquals(expectedMillis, next.triggerAtMillis)

        val guiltWords = listOf("culpa", "atrasado", "perdeu", "ofensiva", "streak")
        for (plan in listOf(langPlan, examPlan)) {
            val msg = StudyReminderLogic.buildGentleMessage(plan)
            assertTrue(msg.title.isNotBlank())
            assertTrue(msg.body.isNotBlank())
            val combined = "${msg.title} ${msg.body}".lowercase()
            for (bad in guiltWords) {
                assertFalse("Reminder should not contain '$bad'", bad in combined)
            }
        }
    }
}
