package com.mentoria.app.data.model

/**
 * Format of the real CNH theoretical exam, replicated by the CNH simulado.
 *
 * Total questions, duration and passing score follow Resolução CONTRAN
 * nº 1.020/2025 (art. 34): 30 multiple-choice questions, minimum duration
 * of 60 minutes and approval with at least 20 correct answers.
 *
 * The per-discipline split is NOT published officially by SENATRAN (the
 * real exam draws from the Banco Nacional de Questões); the quotas below
 * are the widely used reference distribution, proportional to the weight
 * of each discipline in the course content.
 */
object CnhExamFormat {
    const val TOTAL_QUESTIONS = 30
    const val DURATION_MINUTES = 60
    const val PASSING_CORRECT = 20

    data class Discipline(val subjectId: String, val label: String, val questions: Int)

    val disciplines: List<Discipline> = listOf(
        Discipline("cnh-legislacao-transito", "Legislação de Trânsito", 12),
        Discipline("cnh-direcao-defensiva", "Direção Defensiva", 10),
        Discipline("cnh-primeiros-socorros", "Primeiros Socorros", 3),
        Discipline("cnh-meio-ambiente-cidadania", "Meio Ambiente e Cidadania", 3),
        Discipline("cnh-mecanica-basica", "Mecânica Básica", 2),
    )

    /** Questions to draw per subject id; sums to [TOTAL_QUESTIONS]. */
    val quotas: Map<String, Int> = disciplines.associate { it.subjectId to it.questions }

    fun isApproved(correctCount: Int): Boolean = correctCount >= PASSING_CORRECT

    /**
     * Picks exactly the quota of each discipline from its pool, in pool
     * order (callers order pools by difficulty distance, so the exact
     * level comes first and the neighboring level only completes a quota).
     * Items whose [keyOf] was already picked are skipped, so a question
     * never repeats inside the same exam. A discipline with fewer unique
     * questions than its quota simply contributes what it has.
     */
    fun <T> selectByQuota(
        pools: Map<String, List<T>>,
        quotas: Map<String, Int> = this.quotas,
        keyOf: (T) -> String,
    ): List<T> {
        val seen = mutableSetOf<String>()
        val picked = mutableListOf<T>()
        for ((subjectId, quota) in quotas) {
            var taken = 0
            for (candidate in pools[subjectId].orEmpty()) {
                if (taken >= quota) break
                if (seen.add(keyOf(candidate))) {
                    picked.add(candidate)
                    taken++
                }
            }
        }
        return picked
    }
}
