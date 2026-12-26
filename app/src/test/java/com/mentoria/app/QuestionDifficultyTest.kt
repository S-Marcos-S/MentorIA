package com.mentoria.app

import com.mentoria.app.data.model.LessonItem
import com.mentoria.app.data.model.QuestionDifficulty
import com.mentoria.app.data.model.QuestionDifficultyClassifier
import com.mentoria.app.data.model.QuestionItem
import org.junit.Assert.assertEquals
import org.junit.Test

class QuestionDifficultyTest {

    private fun lesson(id: String, title: String) =
        LessonItem(id = id, subjectId = "enem-gramatica", title = title)

    private fun question(text: String, difficulty: String? = null) = QuestionItem(
        id = "q-1",
        question = text,
        options = listOf("a", "b", "c", "d", "e"),
        answerIndex = 0,
        difficulty = difficulty,
    )

    @Test
    fun explicitDifficultyWins() {
        val result = QuestionDifficultyClassifier.classify(
            question("Pergunta curta?", difficulty = "dificil"),
            lesson("acent-01-p1", "01.1 - Acentuação (Fundamentos)"),
        )
        assertEquals(QuestionDifficulty.HARD, result)
    }

    @Test
    fun lessonDepthSetsBaseLevel() {
        assertEquals(
            QuestionDifficulty.EASY,
            QuestionDifficultyClassifier.classify(
                question("Qual é a sílaba tônica de 'casa'?"),
                lesson("acent-01-p1", "01.1 - Acentuação (Fundamentos)"),
            ),
        )
        assertEquals(
            QuestionDifficulty.MEDIUM,
            QuestionDifficultyClassifier.classify(
                question("Qual é a sílaba tônica de 'casa'?"),
                lesson("acent-01-p2", "01.2 - Acentuação (Aprofundamento)"),
            ),
        )
        assertEquals(
            QuestionDifficulty.HARD,
            QuestionDifficultyClassifier.classify(
                question("Qual é a sílaba tônica de 'casa'?"),
                lesson("acent-01-p3", "01.3 - Acentuação (Avançado)"),
            ),
        )
    }

    @Test
    fun longOrCalculationQuestionMovesOneLevelUp() {
        val longStatement = "Leia o texto a seguir. " + "Palavra ".repeat(80) +
            "Com base no texto, assinale a alternativa correta."
        assertEquals(
            QuestionDifficulty.MEDIUM,
            QuestionDifficultyClassifier.classify(
                question(longStatement),
                lesson("acent-01-p1", "01.1 - Acentuação (Fundamentos)"),
            ),
        )
        assertEquals(
            QuestionDifficulty.HARD,
            QuestionDifficultyClassifier.classify(
                question("Calcule 15% de 240."),
                lesson("porc-01-p2", "01.2 - Porcentagem (Aprofundamento)"),
            ),
        )
    }
}
