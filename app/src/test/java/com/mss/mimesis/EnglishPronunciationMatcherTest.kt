package com.mss.mimesis

import com.mss.mimesis.data.model.EnglishPronunciationEntry
import com.mss.mimesis.data.model.EnglishPronunciationMatcher
import com.mss.mimesis.data.model.EnglishPronunciationRegistry
import com.mss.mimesis.data.model.normalizePronunciationKey
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class EnglishPronunciationMatcherTest {

    private fun entry(text: String, audio: String) =
        EnglishPronunciationEntry(text = text, audio = audio)

    private val matcher = EnglishPronunciationMatcher(
        EnglishPronunciationRegistry(
            version = 1,
            voice = "avocado_v2:MAI_01",
            words = mapOf(
                "hello" to entry("Hello", "pron/word-hello.mp3"),
                "hi" to entry("Hi", "pron/word-hi.mp3"),
                "please" to entry("Please", "pron/word-please.mp3"),
                "yes" to entry("Yes", "pron/word-yes.mp3"),
                "no" to entry("No", "pron/word-no.mp3"),
                "a" to entry("A", "pron/word-a.mp3"),
                "i" to entry("I", "pron/word-i.mp3"),
                "am" to entry("Am", "pron/word-am.mp3"),
                "good" to entry("Good", "pron/word-good.mp3"),
                "morning" to entry("Morning", "pron/word-morning.mp3"),
                "hotel" to entry("Hotel", "pron/word-hotel.mp3"),
                "come" to entry("Come", "pron/word-come.mp3"),
                "use" to entry("Use", "pron/word-use.mp3"),
                "final" to entry("Final", "pron/word-final.mp3"),
                "don't" to entry("Don't", "pron/word-dont.mp3"),
            ),
            phrases = mapOf(
                "good morning" to entry("Good morning!", "pron/phrase-gm.mp3"),
                "yes, please" to entry("Yes, please", "pron/phrase-yp.mp3"),
                "no, thank you" to entry("No, thank you", "pron/phrase-nty.mp3"),
                "thank you" to entry("Thank you", "pron/phrase-ty.mp3"),
                "i am happy" to entry("I am happy", "pron/phrase-iah.mp3"),
            ),
        ),
    )

    private fun spans(text: String): List<String> =
        matcher.findMatches(text).map { text.substring(it.start, it.end) }

    private fun audios(text: String): List<String> =
        matcher.findMatches(text).map { it.audio }

    @Test
    fun normalizationFollowsRegistryKeyRules() {
        assertEquals("good morning", normalizePronunciationKey("  Good   Morning! "))
        assertEquals("don't", normalizePronunciationKey("Don’t"))
        assertEquals("yes, please", normalizePronunciationKey("“Yes, please.”"))
        assertEquals("hello", normalizePronunciationKey("(Hello)"))
    }

    @Test
    fun phraseWinsOverWordsInsideIt() {
        val text = "Good morning é só de manhã, e hello vale o dia inteiro."
        assertEquals(listOf("Good morning", "hello"), spans(text))
        assertEquals(
            listOf("pron/phrase-gm.mp3", "pron/word-hello.mp3"),
            audios(text),
        )
        assertTrue(matcher.findMatches(text).first().isPhrase)
    }

    @Test
    fun longestPhraseAndTrailingPunctuation() {
        val text = "Yes, please e No, thank you são as respostas completas."
        assertEquals(listOf("Yes, please", "No, thank you"), spans(text))
        assertEquals(
            listOf("pron/phrase-yp.mp3", "pron/phrase-nty.mp3"),
            audios(text),
        )
        val quoted = "Diga: Good morning! Depois continue."
        assertEquals(listOf("Good morning!"), spans(quoted))
    }

    @Test
    fun portugueseHomographsStayPlain() {
        // "no" = em+o, "a" = article: Portuguese reading wins.
        val text = "No fim, marque seu nível palavra por palavra no dia a dia."
        assertEquals(emptyList<String>(), spans(text))
        val other = "A palavra que abre a conversa aparece no início da aula."
        assertEquals(emptyList<String>(), spans(other))
    }

    @Test
    fun englishHomographMentionsMatch() {
        assertEquals(listOf("No"), spans("Isso! No é não."))
        assertEquals(listOf("no"), spans("Não é no."))
        assertEquals(
            listOf("Yes", "no"),
            spans("Yes e no respondem, mas sozinhos podem soar secos."),
        )
        // Here "no" is Portuguese (em+o) right after English "please".
        assertEquals(
            listOf("please"),
            spans("Todo pedido ganha please no fim para soar educado."),
        )
    }

    @Test
    fun contentHomographsNeedEnglishContext() {
        assertEquals(emptyList<String>(), spans("O hotel é grande e fica no centro."))
        assertEquals(listOf("Hotel"), spans("Hotel é hotel em português também."))
        assertEquals(emptyList<String>(), spans("Ele come bem e use a forma curta."))
        assertEquals(listOf("come"), spans("O verbo come significa vir."))
        // Introducer alone does not make Portuguese adjectives English.
        assertEquals(
            emptyList<String>(),
            spans("A palavra final da frase muda o sentido."),
        )
        assertEquals(
            listOf("final"),
            spans("A palavra final aparece no fim da frase."),
        )
        // "use hello" is the Portuguese imperative introducing English.
        assertEquals(listOf("hello"), spans("Use hello com qualquer pessoa."))
    }

    @Test
    fun pronounIOnlyCapitalized() {
        assertEquals(listOf("I", "am"), spans("I nunca anda sozinho: ele pede am."))
        assertEquals(emptyList<String>(), spans("O item i da lista fica aqui."))
    }

    @Test
    fun apostropheAndCaseInsensitiveWords() {
        assertEquals(listOf("Don’t"), spans("Don’t é a forma curta."))
        assertEquals(listOf("HELLO"), spans("HELLO aparece em maiúsculas."))
    }

    @Test
    fun wholeTextLookupCrossesMaps() {
        assertEquals("pron/word-hello.mp3", matcher.wordAudio("hello"))
        assertEquals("pron/word-hello.mp3", matcher.phraseAudio("Hello!"))
        assertEquals("pron/phrase-gm.mp3", matcher.phraseAudio("Good morning!"))
        assertEquals("pron/phrase-ty.mp3", matcher.wordAudio("thank you"))
        assertNull(matcher.wordAudio("goodbye"))
        assertNull(matcher.phraseAudio("See you tomorrow!"))
    }
}
