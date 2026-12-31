package com.mss.mimesis.data.model

import kotlinx.serialization.Serializable
import java.util.Locale

/**
 * Deduplicated pronunciation registry for the English course
 * (content/english/pronunciation.json, same server/base as course.json:
 * R2 primary, GitHub fallback, cached on device).
 *
 * Marcos's rule (31/12/2026): every loose English word and every English
 * phrase inside the Portuguese explanations of an English lesson is
 * tappable to hear its pronunciation. Standalone words and phrases in
 * explanations use the standard robotic voice recorded here; dialogues
 * keep their human voices and never read from this registry. The same
 * word/phrase reuses the same server audio everywhere: entries are keyed
 * by normalized text and each distinct phrase is read as a phrase.
 *
 * Key normalization (agreed with the generator): lowercase, typographic
 * apostrophe becomes ', whitespace collapsed, edge punctuation removed
 * (a phrase keeps its internal punctuation; the key has no final .!?).
 */
@Serializable
data class EnglishPronunciationRegistry(
    val version: Int = 1,
    val voice: String = "",
    val words: Map<String, EnglishPronunciationEntry> = emptyMap(),
    val phrases: Map<String, EnglishPronunciationEntry> = emptyMap(),
)

@Serializable
data class EnglishPronunciationEntry(
    val text: String = "",
    /** Server-relative audio path, e.g. content/english/audio/pron/word-x.mp3. */
    val audio: String = "",
)

private val PronunciationEdgePunctuation =
    setOf('.', '!', '?', ',', ';', ':', '"', '“', '”', '«', '»', '(', ')', '[', ']', '{', '}', '…', '\'', '’', '‘', '-', '—', '–')

/** Registry key for [text], per the normalization documented above. */
fun normalizePronunciationKey(text: String): String {
    val lowered = text.lowercase(Locale.ROOT)
        .replace('’', '\'')
        .replace('‘', '\'')
    val collapsed = lowered.replace(Regex("\\s+"), " ").trim()
    return collapsed.trim { it in PronunciationEdgePunctuation || it == ' ' }
}

/**
 * One tappable span found in a Portuguese explanation text. A word inside
 * a phrase is part of the phrase: the tap plays the whole phrase, which
 * is how nesting resolves without ambiguity (coordinator's design,
 * 31/12/2026).
 */
data class EnglishPronunciationMatch(
    val start: Int,
    val end: Int,
    val audio: String,
    val isPhrase: Boolean,
)

/**
 * Matches registry words/phrases inside Portuguese explanation text.
 *
 * Built once per registry (token tries), never by scanning thousands of
 * keys per recomposition: phrases first (longest match, case-insensitive,
 * word boundaries), then loose words outside the phrases. Portuguese text
 * never becomes tappable -- in particular homographs such as "no", "a",
 * "as", "do", "me" (Portuguese function words that are also English
 * words) and content homographs such as "hotel", "final", "real",
 * "come", "use" only match with positive English context (see
 * [isAmbiguousWordInEnglishContext]); otherwise the Portuguese reading
 * wins and the word stays plain text.
 */
class EnglishPronunciationMatcher(
    private val registry: EnglishPronunciationRegistry,
) {
    val entryCount: Int = registry.words.size + registry.phrases.size

    private class TrieNode {
        val children = HashMap<String, TrieNode>()
        var audio: String? = null
    }

    private val phraseTrie = TrieNode()
    private val wordTrie = TrieNode()

    init {
        registry.phrases.forEach { (key, entry) ->
            insert(phraseTrie, key, entry)
        }
        registry.words.forEach { (key, entry) ->
            insert(wordTrie, key, entry)
        }
    }

    private fun insert(root: TrieNode, key: String, entry: EnglishPronunciationEntry) {
        if (entry.audio.isBlank()) return
        val tokens = tokenize(key).map { it.normalized }
        if (tokens.isEmpty()) return
        var node = root
        for (token in tokens) {
            node = node.children.getOrPut(token) { TrieNode() }
        }
        node.audio = entry.audio
    }

    /**
     * Registry audio for a standalone word (word card title, Ouvir/0.5x
     * buttons). Falls back to the phrases map because an expression such
     * as "thank you" may be registered as a phrase; null when absent, so
     * the caller keeps the lesson's own audio.
     */
    fun wordAudio(text: String): String? {
        val key = normalizePronunciationKey(text)
        return registry.words[key]?.audio?.takeIf { it.isNotBlank() }
            ?: registry.phrases[key]?.audio?.takeIf { it.isNotBlank() }
    }

    /**
     * Registry audio for a whole phrase (explanation row/example, word
     * example). Falls back to the words map because a one-word phrase
     * such as "Hello!" may be registered as a word; null when absent, so
     * the caller keeps the row/example's own audio.
     */
    fun phraseAudio(text: String): String? {
        val key = normalizePronunciationKey(text)
        return registry.phrases[key]?.audio?.takeIf { it.isNotBlank() }
            ?: registry.words[key]?.audio?.takeIf { it.isNotBlank() }
    }

    private data class Token(
        val start: Int,
        val end: Int,
        val raw: String,
        val normalized: String,
    )

    /**
     * Word tokens with offsets. Letters/digits form tokens; an apostrophe
     * between letters stays inside ("don't"). Accented Portuguese letters
     * stay in their token, so "rádio" never matches the key "radio".
     */
    private fun tokenize(text: String): List<Token> {
        val tokens = mutableListOf<Token>()
        var i = 0
        while (i < text.length) {
            val c = text[i]
            if (!c.isLetterOrDigit()) {
                i++
                continue
            }
            val start = i
            i++
            while (i < text.length) {
                val ch = text[i]
                if (ch.isLetterOrDigit()) {
                    i++
                } else if (
                    (ch == '\'' || ch == '’') &&
                    i + 1 < text.length &&
                    text[i + 1].isLetterOrDigit()
                ) {
                    i++
                } else {
                    break
                }
            }
            val raw = text.substring(start, i)
            tokens += Token(
                start = start,
                end = i,
                raw = raw,
                normalized = raw.lowercase(Locale.ROOT).replace('’', '\''),
            )
        }
        return tokens
    }

    /**
     * Whether the separator between two consecutive tokens can sit inside
     * one English phrase: short punctuation/space only. A paragraph break,
     * a slash ("yes/no" is two mentions, not a phrase) or an ellipsis
     * separates mentions instead of joining them.
     */
    private fun separatorJoinsPhrase(separator: String): Boolean {
        if (separator.isEmpty() || separator.length > 4) return false
        if (separator.contains('\n') || separator.contains('/')) return false
        if (separator.contains("..")) return false
        // A bare hyphen is a compound word: "well-known" is one mention.
        if (separator == "-") return true
        return separator.all {
            it == ' ' || it == '\t' || it in ",;:!?.…'\"“”‘’()[]{}"
        }
    }

    /** Longest trie match starting at token [from]; returns token count to audio. */
    private fun longestMatch(
        root: TrieNode,
        tokens: List<Token>,
        text: String,
        from: Int,
        occupied: BooleanArray,
    ): Pair<Int, String>? {
        var node = root
        var best: Pair<Int, String>? = null
        var index = from
        while (index < tokens.size && !occupied[index]) {
            if (index > from) {
                val separator = text.substring(tokens[index - 1].end, tokens[index].start)
                if (!separatorJoinsPhrase(separator)) break
            }
            node = node.children[tokens[index].normalized] ?: break
            index++
            node.audio?.let { best = (index - from) to it }
        }
        return best
    }

    /**
     * Every tappable span in [text], in order, non-overlapping: phrases
     * first (longest), then loose words outside them. A trailing .!?
     * right after a phrase belongs to the span, so the underline covers
     * the whole quoted sentence.
     */
    fun findMatches(text: String): List<EnglishPronunciationMatch> {
        if (text.isBlank() || entryCount == 0) return emptyList()
        val tokens = tokenize(text)
        if (tokens.isEmpty()) return emptyList()
        val occupied = BooleanArray(tokens.size)
        val matches = mutableListOf<EnglishPronunciationMatch>()
        // Token ranges already accepted as English, for homograph context.
        val englishTokenRanges = mutableListOf<IntRange>()

        fun accept(from: Int, count: Int, audio: String, isPhrase: Boolean) {
            for (i in from until from + count) occupied[i] = true
            englishTokenRanges += from until from + count
            var end = tokens[from + count - 1].end
            if (isPhrase) {
                while (end < text.length && text[end] in ".!?") end++
            }
            matches += EnglishPronunciationMatch(
                start = tokens[from].start,
                end = end,
                audio = audio,
                isPhrase = isPhrase,
            )
        }

        // 1) Phrases, longest match at each position. A one-token phrase
        // entry is just a word and goes through the word pass instead, so
        // homograph rules still apply to it.
        var i = 0
        while (i < tokens.size) {
            val match = longestMatch(phraseTrie, tokens, text, i, occupied)
            if (match != null && match.first >= 2) {
                accept(i, match.first, match.second, isPhrase = true)
                i += match.first
            } else {
                i++
            }
        }

        // 2) Loose words outside phrases: multi-token word entries and
        // unambiguous single words first, so homographs can use them as
        // English context in pass 3.
        val ambiguousCandidates = mutableListOf<Pair<Int, String>>()
        i = 0
        while (i < tokens.size) {
            if (occupied[i]) {
                i++
                continue
            }
            val match = longestMatch(wordTrie, tokens, text, i, occupied)
                ?: longestMatch(phraseTrie, tokens, text, i, occupied)
                    ?.takeIf { it.first == 1 }
            when {
                match == null -> i++
                match.first >= 2 -> {
                    accept(i, match.first, match.second, isPhrase = false)
                    i += match.first
                }
                isAmbiguousHomograph(tokens[i].normalized) -> {
                    ambiguousCandidates += i to match.second
                    i++
                }
                tokens[i].normalized == "i" && tokens[i].raw != "I" -> i++
                else -> {
                    accept(i, 1, match.second, isPhrase = false)
                    i++
                }
            }
        }

        // 3) Homographs only with positive English context; the
        // Portuguese reading wins by default.
        for ((index, audio) in ambiguousCandidates) {
            if (!occupied[index] &&
                isAmbiguousWordInEnglishContext(text, tokens, index, englishTokenRanges)
            ) {
                accept(index, 1, audio, isPhrase = false)
            }
        }

        return matches.sortedBy { it.start }
    }

    private fun isAmbiguousHomograph(normalized: String): Boolean =
        normalized in FunctionHomographs || normalized in ContentHomographs

    /**
     * Positive English context for a Portuguese/English homograph.
     *
     * Function homographs ("no" = em+o, "a", "as", "do", "me") are
     * Portuguese in the overwhelming majority of explanation occurrences
     * ("no fim", "a palavra", "as pessoas", "do dia"), so they need a
     * mention signal: right before punctuation/end (an answer: "Não é
     * no."), capitalized mid-sentence ("Yes e No são..."), a Portuguese
     * follower that cannot follow the Portuguese reading ("No é não",
     * "no significa não", "a antes de consoante"), or an introducer
     * ("a palavra no").
     *
     * Content homographs ("hotel", "final", "real", "come" = ele come,
     * "use" = use!, "note" = note que...) need quotes, an introducer, a
     * mention follower not preceded by a Portuguese determiner ("hotel é
     * hotel", but not "o hotel é grande"), or a neighbouring accepted
     * English match. Verb-form homographs never use a following English
     * match as context: "use hello" is the Portuguese imperative.
     */
    private fun isAmbiguousWordInEnglishContext(
        text: String,
        tokens: List<Token>,
        index: Int,
        englishTokenRanges: List<IntRange>,
    ): Boolean {
        val token = tokens[index]
        val word = token.normalized
        val previous = tokens.getOrNull(index - 1)
        val next = tokens.getOrNull(index + 1)

        // An introducer alone is not enough: "palavra por palavra no dia
        // a dia" and "a palavra final da frase" are Portuguese. It only
        // confirms a mention when what follows cannot continue the
        // Portuguese reading either ("a palavra no aparece", "o verbo
        // come para...", "a palavra hotel, por exemplo").
        if (previous != null && previous.normalized in MentionIntroducers) {
            val after = text.getOrNull(token.end)
            val follower = next?.normalized
            if (after == null || after in ",.!?;:…)" ||
                follower in MentionFollowers || follower in VerbFollowers
            ) {
                return true
            }
        }
        if (isQuoted(text, token)) return true

        if (word in FunctionHomographs) {
            val after = text.getOrNull(token.end)
            if (after == null || after in ",.!?;:…") return true
            val afterNext = text.getOrNull(token.end + 1)
            if (after != null && after in ")”\"" &&
                (afterNext == null || afterNext in " .,;:!?")
            ) {
                return true
            }
            if (token.raw.firstOrNull()?.isUpperCase() == true &&
                !isClauseInitial(text, tokens, index)
            ) {
                return true
            }
            val follower = next?.normalized ?: return false
            // "boca aberta do é" / "boca aberta no é" talk about the
            // Portuguese sound é, not the English word: the "é" follower
            // only counts at a clause boundary or after a Portuguese
            // function word ("Isso! No é não", "e no é a resposta").
            if (follower == "é" && !hasClauseContext(text, tokens, index)) {
                return false
            }
            return follower in MentionFollowers ||
                (word in setOf("no", "do", "as") && follower in VerbFollowers) ||
                (word in setOf("no", "do") && follower in setOf("e", "ou"))
        }

        // Content homographs. Neighbouring English only counts across a
        // plain space/comma: across ": ", "; " or "). " the homograph is
        // Portuguese introducing or translating English ("forma base:
        // drink", "use Is he sending...?", "(Boa tarde, professor.)").
        fun separatorIsPlain(from: Token, to: Token): Boolean {
            val separator = text.substring(from.end, to.start)
            return separator.all { it == ' ' || it == ',' } &&
                separator.count { it == ',' } <= 1
        }
        val previousIsEnglish = previous != null &&
            englishTokenRanges.any { it.last == index - 1 } &&
            separatorIsPlain(previous, token)
        val separatorBeforeHasComma = previous != null &&
            text.substring(previous.end, token.start).contains(',')
        // A postposed Portuguese adjective after an English noun ("o
        // teen final é longo") is Portuguese, not a mention; in a list
        // ("real, final e local") the comma gives it away.
        val portugueseModifier = previousIsEnglish &&
            !separatorBeforeHasComma && word in PostposedAdjectives
        val follower = next?.normalized
        // "o teen final é longo": a postposed adjective after a foreign
        // noun is Portuguese. The "é" follower only counts at a clause
        // boundary or after a Portuguese function word ("Hotel é...",
        // "e hotel é a mesma palavra"); "significa" cannot follow the
        // Portuguese reading, so it needs no such guard.
        if (!portugueseModifier &&
            follower != null && follower in setOf("é", "significa", "significam") &&
            previous?.normalized !in PortugueseDeterminers &&
            (follower != "é" || hasClauseContext(text, tokens, index))
        ) {
            return true
        }
        if (previousIsEnglish && !portugueseModifier) return true
        val nextIsEnglish = next != null &&
            englishTokenRanges.any { it.first == index + 1 } &&
            separatorIsPlain(token, next)
        if (nextIsEnglish && word !in VerbFormHomographs) return true
        return false
    }

    /**
     * The token starts a clause (or follows a Portuguese function word),
     * so a following "é" reads as "X is ..." about the English mention,
     * not as a Portuguese adjective/preposition before the sound é.
     */
    private fun hasClauseContext(text: String, tokens: List<Token>, index: Int): Boolean {
        if (index == 0) return true
        val previous = tokens[index - 1]
        if (previous.normalized in MentionIntroducers ||
            previous.normalized in PortugueseClauseWords
        ) {
            return true
        }
        val separator = text.substring(previous.end, tokens[index].start)
        return separator.any { it in ",;:!?.…—–(\"“" }
    }

    private fun isQuoted(text: String, token: Token): Boolean {
        val before = text.getOrNull(token.start - 1)
        val after = text.getOrNull(token.end)
        return before != null && before in "“\"‘'" &&
            after != null && after in "”\"’'.,;:!?"
    }

    /** Start of a sentence/clause, where Portuguese also capitalizes. */
    private fun isClauseInitial(text: String, tokens: List<Token>, index: Int): Boolean {
        if (index == 0) return true
        val separator = text.substring(tokens[index - 1].end, tokens[index].start)
        return separator.any { it in ".!?:;…\n—–" } ||
            separator.contains('(') || separator.contains('“') ||
            separator.contains('"')
    }

    private companion object {
        /** Portuguese function words that are also English words. */
        val FunctionHomographs = setOf("a", "as", "do", "me", "no")

        /**
         * Same spelling in Portuguese (loanwords, cognates, verb forms,
         * city names); the Portuguese reading wins without context.
         */
        val ContentHomographs = setOf(
            "agenda", "album", "altar", "alto", "animal", "arena", "atlas",
            "audio", "avalanche", "banana", "bar", "base", "bonus", "bronze",
            "cafe", "camera", "campus", "capital", "case", "central",
            "chance", "chef", "chocolate", "cinema", "come", "console", "coral",
            "cosmos", "dance", "data", "debate", "design", "drama",
            "eclipse", "editor", "editorial", "euro", "exterior", "face",
            "familiar", "favor", "feedback", "festival", "final", "flash",
            "formal", "forte", "freezer", "funeral", "glitter", "grave",
            "hospital", "hotel", "iceberg", "inferior", "interior", "item",
            "jade", "jeans", "laser", "late", "legal", "link", "local",
            "magenta", "magazine", "major", "mate", "menu", "more", "motor",
            "mouse", "natural", "nice", "normal", "note", "ok", "online",
            "original", "paris", "particular", "pasta", "pizza", "popular",
            "professor", "quiz", "radar", "radio", "real", "regular",
            "romance", "sauna", "scanner", "shorts", "show", "similar",
            "site", "skate", "social", "solo", "sonar", "spa", "status",
            "stress", "superior", "sushi", "taxi", "time", "total", "tour",
            "use", "valor", "video", "virus", "volume",
        )

        /**
         * Adjectives Portuguese puts after the noun; right after an
         * English noun with no comma they are Portuguese modifiers.
         */
        val PostposedAdjectives = setOf(
            "alto", "central", "exterior", "familiar", "final", "formal",
            "forte", "grave", "inferior", "interior", "legal", "local",
            "moral", "natural", "normal", "particular", "popular", "real",
            "regular", "similar", "social", "superior", "total",
        )

        /** Portuguese verb forms; a following English word is their object. */
        val VerbFormHomographs = setOf(
            "come", "use", "note", "dance", "case", "late", "mate", "more",
        )

        /** "a palavra no", "o verbo come": an explicit mention. */
        val MentionIntroducers = setOf(
            "palavra", "frase", "termo", "expressão", "verbo", "substantivo",
            "adjetivo", "advérbio", "pronome", "preposição", "artigo",
            "conjunção", "interjeição",
        )

        /**
         * Portuguese followers that cannot follow the Portuguese reading
         * of a function homograph: "no é", "a antes", "do para perguntar".
         */
        val MentionFollowers = setOf(
            "é", "significa", "significam", "antes", "depois", "para", "com",
            "sem", "também", "sozinho", "sozinha", "sozinhos", "sozinhas",
        )

        /**
         * Portuguese third-person verbs: "no respondem" / "do serve" can
         * only be the English word as subject. Not used for "a"/"me",
         * which are Portuguese clitics before verbs ("a mostra", "me ajuda").
         * "vale" is absent on purpose: it is also a Portuguese noun
         * ("no vale é fresco").
         */
        val VerbFollowers = setOf(
            "são", "responde", "respondem", "quer", "querem", "pode", "podem",
            "serve", "servem", "vem", "vêm", "vai", "vão", "fica", "ficam",
            "aparece", "aparecem", "anda", "andam", "pede", "pedem", "mostra",
            "mostram", "indica", "indicam", "marca", "marcam", "fecha",
            "fecham", "abre", "abrem", "começa", "começam", "termina",
            "terminam", "acompanha", "acompanham", "deixa", "deixam", "soa",
            "soam", "funciona", "funcionam", "ajuda",
            "ajudam", "muda", "mudam", "troca", "trocam", "ganha", "ganham",
            "perde", "perdem", "recebe", "recebem", "entra", "entram", "sai",
            "saem", "chega", "chegam", "passa", "passam", "volta", "voltam",
            "continua", "continuam", "parece", "parecem",
        )

        /** Portuguese function words that can precede an English mention. */
        val PortugueseClauseWords = setOf(
            "que", "e", "ou", "mas", "como", "quando", "onde", "porque",
            "se", "também", "talvez", "realmente", "geralmente",
            "normalmente", "finalmente", "então", "assim", "logo", "pois",
            "portanto", "porém", "contudo", "todavia", "entretanto",
            "além", "disso", "exemplo",
        )

        /** "o hotel é grande": a determiner means Portuguese usage. */
        val PortugueseDeterminers = setOf(
            "o", "a", "os", "as", "um", "uma", "uns", "umas", "do", "da",
            "dos", "das", "no", "na", "nos", "nas", "ao", "à", "aos", "às",
            "pelo", "pela", "pelos", "pelas", "esse", "essa", "este", "esta",
            "aquele", "aquela", "meu", "minha", "seu", "sua", "nosso",
            "nossa", "cada", "todo", "toda", "outro", "outra", "mesmo",
            "mesma", "qualquer", "nenhum", "nenhuma", "algum", "alguma",
        )
    }
}
