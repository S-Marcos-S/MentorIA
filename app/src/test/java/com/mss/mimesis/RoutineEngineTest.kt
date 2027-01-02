package com.mss.mimesis

import com.mss.mimesis.data.model.LessonItem
import com.mss.mimesis.data.model.RoutineMode
import com.mss.mimesis.data.model.SubjectItem
import com.mss.mimesis.data.model.TopicStudyMode
import com.mss.mimesis.data.model.UserProgress
import com.mss.mimesis.data.routine.RoutineEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class RoutineEngineTest {

    private fun subject(id: String, lessons: Int, minutes: Int = 25): SubjectItem =
        SubjectItem(
            id = id,
            name = id,
            category = "ENEM",
            lessons = (1..lessons).map { index ->
                LessonItem(
                    id = "$id-$index",
                    subjectId = id,
                    title = "Aula $index",
                    order = index * 10,
                    curriculumTopicId = "$id-topic-${(index - 1) / 3}",
                    durationMinutes = minutes,
                )
            },
        )

    @Test
    fun `focus cut is smaller than full and keeps every subject`() {
        val subjects = listOf(subject("mat", 30), subject("his", 12))
        val weights = (0..9).associate { "mat-topic-$it" to (5 - it / 3) } +
            (0..3).associate { "his-topic-$it" to 4 }
        val full = RoutineEngine.selectLessons(
            subjects, RoutineMode.FULL, weights, UserProgress(),
        )
        val focus = RoutineEngine.selectLessons(
            subjects, RoutineMode.FOCUS, weights, UserProgress(),
        )
        assertEquals(42, full.values.sumOf { it.size })
        assertTrue(focus.values.sumOf { it.size } < 42)
        assertTrue(focus.getValue("mat").isNotEmpty())
        assertTrue(focus.getValue("his").isNotEmpty())
        // Pedagogical order preserved inside the cut.
        val orders = focus.getValue("mat").map { it.order }
        assertEquals(orders.sorted(), orders)
    }

    @Test
    fun `capacity percent changes between full and focus`() {
        val subjects = listOf(subject("mat", 60), subject("bio", 60))
        val weights = (0..19).associate { "mat-topic-$it" to 5 } +
            (0..19).associate { "bio-topic-$it" to 5 }
        val today = LocalDate.of(2027, 1, 4) // Monday
        val exam = today.plusDays(70)
        val minutes = (1..7).associate { it.toString() to 60 }
        fun percent(mode: RoutineMode): Int {
            val selection = RoutineEngine.selectLessons(
                subjects, mode, weights, UserProgress(),
            )
            return RoutineEngine.capacity(
                loads = RoutineEngine.loadsForSelection(subjects, selection),
                weekdays = listOf(1, 2, 3, 4, 5),
                minutesByWeekday = minutes,
                examDate = exam,
                today = today,
            ).percent!!
        }
        assertTrue(percent(RoutineMode.FOCUS) > percent(RoutineMode.FULL))
    }

    @Test
    fun `minimum minutes reaches one hundred percent`() {
        val subjects = listOf(subject("mat", 20))
        val today = LocalDate.of(2027, 1, 4)
        val exam = today.plusDays(35)
        val loads = RoutineEngine.loadsForSelection(
            subjects,
            RoutineEngine.selectLessons(
                subjects, RoutineMode.FULL, emptyMap(), UserProgress(),
            ),
        )
        val first = RoutineEngine.capacity(
            loads, listOf(1, 2, 3, 4, 5),
            (1..7).associate { it.toString() to 60 }, exam, today,
        )
        val minimum = first.minimumMinutesPerDay!!
        val second = RoutineEngine.capacity(
            loads, listOf(1, 2, 3, 4, 5),
            (1..7).associate { it.toString() to minimum }, exam, today,
        )
        assertTrue(second.percent!! >= 100)
        // Adding Saturday lowers the required daily load.
        val withSaturday = RoutineEngine.capacity(
            loads, listOf(1, 2, 3, 4, 5, 6),
            (1..7).associate { it.toString() to 60 }, exam, today,
        )
        assertTrue(withSaturday.minimumMinutesPerDay!! <= minimum)
    }

    @Test
    fun `grid includes every subject and respects pins`() {
        val subjects = listOf(
            subject("mat", 100), subject("bio", 80), subject("his", 40),
            subject("soc", 6), subject("fil", 10),
        )
        val loads = RoutineEngine.loadsForSelection(
            subjects,
            RoutineEngine.selectLessons(
                subjects, RoutineMode.FULL, emptyMap(), UserProgress(),
            ),
        )
        val grid = RoutineEngine.weeklyGrid(
            loads = loads,
            weekdays = listOf(1, 2, 3, 4, 5),
            minutesByWeekday = (1..7).associate { it.toString() to 120 },
            pinnedSubjectDays = mapOf("his" to listOf(2)),
        )
        val present = grid.flatMap { it.entries }.map { it.subjectId }.toSet()
        assertEquals(setOf("mat", "bio", "his", "soc", "fil"), present)
        val hisDays = grid.filter { day ->
            day.entries.any { it.subjectId == "his" }
        }.map { it.weekday }
        assertEquals(listOf(2), hisDays)
        // Bigger subject repeats on more days than the smallest.
        val matDays = grid.count { day ->
            day.entries.any { it.subjectId == "mat" }
        }
        val socDays = grid.count { day ->
            day.entries.any { it.subjectId == "soc" }
        }
        assertTrue(matDays >= socDays)
    }

    @Test
    fun `review topic counts questions only and shrinks the load`() {
        val subjects = listOf(subject("mat", 30))
        val progress = UserProgress()
        val topics = RoutineEngine.topicsOf(subjects.first(), progress)
        assertEquals(10, topics.size)
        assertTrue(topics.all { it.reviewMinutes < it.studyMinutes })

        val allStudy = RoutineEngine.loadsForSelection(
            subjects,
            RoutineEngine.selectLessons(
                subjects, RoutineMode.FULL, emptyMap(), progress,
            ),
        )
        val reviewModes = topics.associate {
            "mat|${it.key}" to TopicStudyMode.REVIEW
        }
        val allReview = RoutineEngine.loadsForSelection(
            subjects,
            RoutineEngine.selectLessons(
                subjects, RoutineMode.FULL, emptyMap(), progress,
                reviewModes,
            ),
            reviewModes,
        )
        assertTrue(allReview.first().minutes < allStudy.first().minutes)
        assertEquals(30, allReview.first().reviewLessonIds.size)
        // Unmarked topics stay STUDY by default.
        val oneReview = mapOf(
            "mat|${topics.first().key}" to TopicStudyMode.REVIEW,
        )
        val mixed = RoutineEngine.loadsForSelection(
            subjects,
            RoutineEngine.selectLessons(
                subjects, RoutineMode.FULL, emptyMap(), progress,
                oneReview,
            ),
            oneReview,
        )
        assertEquals(3, mixed.first().reviewLessonIds.size)
        assertTrue(mixed.first().minutes < allStudy.first().minutes)
        assertTrue(mixed.first().minutes > allReview.first().minutes)
    }
}
