package com.mentoria.app

import com.mentoria.app.data.model.EnglishWord
import com.mentoria.app.data.model.parseNotedEnglishWords
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NotedWordsParserTest {

    private fun word(id: String, en: String) = EnglishWord(
        id = id,
        en = en,
        pronunciation = "",
        translation = "",
        example = "",
        examplePronunciation = "",
        exampleTranslation = "",
        audio = "",
        exampleAudio = "",
    )

    private val known = listOf(
        word("w-teacher", "teacher"),
        word("w-water", "water"),
        word("w-tomorrow", "tomorrow"),
        word("w-thank-you", "thank you"),
        word("w-happy", "happy"),
    )

    private val transcript =
        "Good morning, teacher. I am happy today. Water, please. " +
            "Thank you very much. See you tomorrow. Goodbye!"

    @Test
    fun mixedSeparatorsAreAccepted() {
        val parsed = parseNotedEnglishWords(
            "teacher, water. happy; tomorrow\nthank you",
            known,
            listOf(transcript),
        )
        assertEquals(
            listOf("teacher", "water", "happy", "tomorrow", "thank you"),
            parsed.words,
        )
        assertEquals(5, parsed.wordIds.size)
    }

    @Test
    fun spaceSeparatedWordsAreAccepted() {
        val parsed = parseNotedEnglishWords("teacher water happy", known)
        assertEquals(listOf("teacher", "water", "happy"), parsed.words)
    }

    @Test
    fun misspellingsMatchTheCorrectWord() {
        val parsed = parseNotedEnglishWords(
            "techer, watter. tomorow hapy",
            known,
            listOf(transcript),
        )
        assertEquals(
            listOf("teacher", "water", "tomorrow", "happy"),
            parsed.words,
        )
        assertTrue("w-teacher" in parsed.wordIds)
        assertTrue("w-water" in parsed.wordIds)
        assertTrue("w-tomorrow" in parsed.wordIds)
    }

    @Test
    fun caseAccentsAndDuplicatesAreNormalized() {
        val parsed = parseNotedEnglishWords("Teacher, TEACHER, téacher.", known)
        assertEquals(listOf("teacher"), parsed.words)
        assertEquals(listOf("w-teacher"), parsed.wordIds)
    }

    @Test
    fun unknownWordsAreKeptAsWritten() {
        val parsed = parseNotedEnglishWords("teacher, xyzabc.", known)
        assertEquals(listOf("teacher", "xyzabc"), parsed.words)
        assertEquals(listOf("w-teacher"), parsed.wordIds)
    }

    @Test
    fun emptyInputParsesToNothing() {
        val parsed = parseNotedEnglishWords("  , . ; \n ", known)
        assertTrue(parsed.words.isEmpty())
        assertTrue(parsed.wordIds.isEmpty())
    }
}
