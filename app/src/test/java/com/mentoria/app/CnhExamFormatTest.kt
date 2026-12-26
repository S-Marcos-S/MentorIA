package com.mentoria.app

import com.mentoria.app.data.model.CnhExamFormat
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CnhExamFormatTest {

    /** One drawn question: subject, lesson and the per-lesson question id. */
    private data class Candidate(
        val subjectId: String,
        val lessonId: String,
        val questionId: String,
    )

    /**
     * Pools like the real catalog: every lesson reuses ids "q-1".."q-12",
     * so uniqueness must come from lesson + question, never the id alone.
     */
    private fun pools(lessonsPerSubject: Int = 8): Map<String, List<Candidate>> =
        CnhExamFormat.disciplines.associate { discipline ->
            discipline.subjectId to (1..lessonsPerSubject).flatMap { lesson ->
                (1..12).map { question ->
                    Candidate(
                        subjectId = discipline.subjectId,
                        lessonId = "${discipline.subjectId}-lesson-$lesson",
                        questionId = "q-$question",
                    )
                }
            }
        }

    @Test
    fun quotasSumToRealExamTotal() {
        assertEquals(30, CnhExamFormat.TOTAL_QUESTIONS)
        assertEquals(30, CnhExamFormat.quotas.values.sum())
        assertEquals(
            mapOf(
                "cnh-legislacao-transito" to 12,
                "cnh-direcao-defensiva" to 10,
                "cnh-primeiros-socorros" to 3,
                "cnh-meio-ambiente-cidadania" to 3,
                "cnh-mecanica-basica" to 2,
            ),
            CnhExamFormat.quotas,
        )
    }

    @Test
    fun drawRespectsExactDistributionWithoutRepeats() {
        val picked = CnhExamFormat.selectByQuota(pools(), CnhExamFormat.quotas) {
            "${it.lessonId}/${it.questionId}"
        }
        assertEquals(30, picked.size)
        assertEquals(
            CnhExamFormat.quotas,
            picked.groupingBy { it.subjectId }.eachCount(),
        )
        assertEquals(
            30,
            picked.map { "${it.lessonId}/${it.questionId}" }.distinct().size,
        )
    }

    @Test
    fun drawKeepsPoolOrderSoExactDifficultyComesFirst() {
        // Pools arrive ordered by difficulty distance; the quota must be
        // filled from the front of each pool.
        val picked = CnhExamFormat.selectByQuota(pools(), CnhExamFormat.quotas) {
            "${it.lessonId}/${it.questionId}"
        }
        val legislacao = picked.filter { it.subjectId == "cnh-legislacao-transito" }
        assertEquals(
            (1..12).map { "q-$it" },
            legislacao.map { it.questionId },
        )
    }

    @Test
    fun shortPoolContributesWhatItHas() {
        val picked = CnhExamFormat.selectByQuota(pools(lessonsPerSubject = 1), CnhExamFormat.quotas) {
            "${it.lessonId}/${it.questionId}"
        }
        // One lesson per discipline still covers every quota (12 questions
        // in the lesson, largest quota is 12).
        assertEquals(30, picked.size)
    }

    @Test
    fun approvalFollowsContran1020() {
        assertEquals(60, CnhExamFormat.DURATION_MINUTES)
        assertEquals(20, CnhExamFormat.PASSING_CORRECT)
        assertFalse(CnhExamFormat.isApproved(19))
        assertTrue(CnhExamFormat.isApproved(20))
        assertTrue(CnhExamFormat.isApproved(30))
    }
}
