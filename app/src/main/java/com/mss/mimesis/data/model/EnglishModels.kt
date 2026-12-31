package com.mss.mimesis.data.model

import kotlinx.serialization.Serializable

/**
 * English course structure: bands (faixas) of numbered levels, each level a
 * fixed-order progression of lesson / minigame / challenge nodes. Content
 * lives on the server at content/english/course.json (R2 primary,
 * GitHub fallback) and is cached on device; nothing is bundled in the APK.
 */
@Serializable
data class EnglishCourse(
    val schemaVersion: Int = 1,
    val bands: List<EnglishBand> = emptyList(),
    val levels: List<EnglishLevel> = emptyList(),
)

@Serializable
data class EnglishBand(
    val id: String,
    val title: String,
    val cefr: String,
    val levels: List<Int> = emptyList(),
)

@Serializable
data class EnglishLevel(
    val number: Int,
    val bandId: String,
    val title: String,
    val cefr: String,
    val nodes: List<EnglishNode> = emptyList(),
    val lessons: List<EnglishLesson> = emptyList(),
)

@Serializable
data class EnglishNode(
    val id: String,
    /**
     * lesson | minigame | challenge | podcast | dictation | video | exam |
     * scene_challenge
     */
    val type: String,
    val title: String,
    val image: String? = null,
    /** Podcast nodes (advanced levels): human-voice listening episode. */
    val podcast: EnglishPodcast? = null,
    /** Dictation nodes: writing challenge, the mirror of the podcast. */
    val dictation: EnglishDictation? = null,
    /** Video nodes: one of the level's video set, official YouTube embed. */
    val video: EnglishVideo? = null,
    /** Exam nodes: level closing test across the four skills. */
    val exam: EnglishExam? = null,
    /**
     * Scene challenge nodes (one per lesson, id ending in "-cenas"):
     * real YouTube excerpts the student watches without captions, writes
     * what they understood, and compares with the transcript at the end.
     * Null on every older course.json, which stays valid as-is.
     */
    val sceneChallenge: EnglishSceneChallenge? = null,
)

/**
 * Scene challenge ("Desafio de cenas") attached to one lesson: a queue of
 * short real scenes, played one at a time in a single official YouTube
 * embed. Only vocabulary already presented in that lesson.
 */
@Serializable
data class EnglishSceneChallenge(
    /** Lesson the scenes draw from, e.g. "Minha vida"; shown on entry. */
    val lessonTitle: String = "",
    val scenes: List<EnglishScene> = emptyList(),
    /**
     * Why this challenge has 3-4 scenes instead of the target of 5
     * (rule of 31/12/2026: several scenes per lesson, minimum 3 with a
     * recorded reason). Curation record, not shown to the student.
     */
    val belowTargetReason: String = "",
)

/**
 * One scene: the [startSeconds]..[endSeconds] excerpt of a public YouTube
 * video (official embed only, never downloaded or rehosted, outside any
 * paywall). [transcript] and [translation] stay hidden until the final
 * comparison screen.
 */
@Serializable
data class EnglishScene(
    /** YouTube video id, e.g. "dQw4w9WgXcQ" (not a URL). */
    val videoId: String = "",
    /** Excerpt start in seconds; fractions allowed for precise cuts. */
    val startSeconds: Double = 0.0,
    /** Excerpt end in seconds; the player pauses exactly here. */
    val endSeconds: Double = 0.0,
    /** Exact English speech of the excerpt, revealed only at the end. */
    val transcript: String = "",
    /** Portuguese translation of [transcript], behind "Ver tradução". */
    val translation: String = "",
)

private val EnglishYouTubeIdPattern = Regex("[A-Za-z0-9_-]{6,20}")

/** A scene only enters the queue with a real video id and a valid cut. */
fun EnglishScene.isPlayable(): Boolean =
    EnglishYouTubeIdPattern.matches(videoId) &&
        startSeconds >= 0.0 &&
        endSeconds > startSeconds

/** Playable scenes of a node, in queue order; empty for other node types. */
fun EnglishNode.validScenes(): List<EnglishScene> =
    sceneChallenge?.scenes.orEmpty().filter { it.isPlayable() }

/**
 * A scene challenge node without playable scenes (placeholder published
 * before its scenes are curated) must not appear in the trail, count in
 * progress, or block the nodes after it. Every other node always shows.
 */
fun EnglishNode.isVisibleInEnglishTrail(): Boolean =
    type != "scene_challenge" || validScenes().isNotEmpty()

/** Nodes the student can actually see and open, in trail order. */
fun EnglishLevel.visibleNodes(): List<EnglishNode> =
    nodes.filter { it.isVisibleInEnglishTrail() }

/** A short English phrase with pronunciation guide, translation and audio. */
@Serializable
data class EnglishPhrase(
    val en: String = "",
    val pronunciation: String = "",
    val translation: String = "",
    /** Server-relative audio path, e.g. content/english/audio/x.mp3. */
    val audio: String = "",
    /** Dialogue bubble side: left | right. */
    val side: String = "left",
)

/**
 * One video of the level's video set: words presented before watching,
 * official YouTube embed (never downloaded or rehosted, outside any
 * paywall), comprehension question after.
 */
@Serializable
data class EnglishVideo(
    val youtubeId: String = "",
    val title: String = "",
    val channel: String = "",
    val theme: String = "",
    val words: List<EnglishPhrase> = emptyList(),
    val question: String = "",
    val options: List<String> = emptyList(),
    val answerIndex: Int = 0,
)

/** Level closing exam: four skills, multiple choice never replaces production. */
@Serializable
data class EnglishExam(
    val cutPercent: Int = 80,
    val questions: List<EnglishExamQuestion> = emptyList(),
)

@Serializable
data class EnglishExamQuestion(
    /** Listening | Speaking | Reading | Writing */
    val skill: String = "",
    val prompt: String = "",
    val options: List<String> = emptyList(),
    val answerIndex: Int = 0,
    /** Listening audio, server-relative path. */
    val audio: String = "",
    /** Expected production for Speaking/Writing questions. */
    val expected: String = "",
)

/** Stored result of a level exam attempt, per skill (0..5). */
@Serializable
data class EnglishExamResult(
    val nodeId: String,
    val percent: Int = 0,
    val skillScores: Map<String, Float> = emptyMap(),
    val takenAtMillis: Long = 0L,
)

/**
 * Lesson challenge (unified writing + listening, 28/12/2026): the student
 * listens with a full player, writes what they heard in a notebook, then
 * reveals the transcript — which follows the audio live, word by word —
 * with an optional Portuguese translation, and notes the words they got
 * wrong. Only vocabulary already presented.
 */
@Serializable
data class EnglishDictation(
    /** Server-relative audio path, e.g. content/english/audio/eng-l0-a1-escuta.mp3. */
    val audio: String = "",
    val durationSeconds: Int = 0,
    /** Exact transcript of the audio, revealed only on demand. */
    val transcript: String = "",
    /** Per-word timing for the live highlight after the reveal. */
    val transcriptWords: List<EnglishTranscriptWord> = emptyList(),
    /** Full Portuguese translation, behind the Traduzir option. */
    val translationPt: String = "",
)

/** Student's end-of-dictation report, stored for personalization. */
@Serializable
data class EnglishDictationReport(
    val nodeId: String,
    /** Words the student wrote wrong, as noted by the student. */
    val wrongWords: List<String> = emptyList(),
    val sawTranscript: Boolean = false,
    val reportedAtMillis: Long = 0L,
)

/**
 * Listening podcast episode: only words the student already knows, English
 * transcript with per-word timing for real-time highlighting, and the full
 * Portuguese text behind an option at the end.
 */
@Serializable
data class EnglishPodcast(
    val audioUrl: String = "",
    val durationSeconds: Int = 0,
    val transcript: List<EnglishTranscriptWord> = emptyList(),
    val translationPt: String = "",
)

@Serializable
data class EnglishTranscriptWord(
    val word: String,
    val startMillis: Long,
    val endMillis: Long,
)

/** Student's end-of-podcast report, stored for personalization. */
@Serializable
data class EnglishPodcastReport(
    val nodeId: String,
    /** How much the student understood, 0..5. */
    val understoodScore: Int = -1,
    val hardestWords: List<String> = emptyList(),
    val sawTranslation: Boolean = false,
    val reportedAtMillis: Long = 0L,
)

@Serializable
data class EnglishLesson(
    val id: String,
    val title: String,
    val goal: String,
    val explanation: String = "",
    val words: List<EnglishWord> = emptyList(),
    val sources: List<String> = emptyList(),
    /** Full lesson steps (approved Stitch layout); null = words-only lesson. */
    val explanationSection: EnglishExplanation? = null,
    val practice: List<EnglishPracticeItem> = emptyList(),
    val dialogue: EnglishDialogue? = null,
    val reviewChallenge: String = "",
    /**
     * Suggested material ("Material sugerido") shown at the end of the
     * lesson, before Fontes: separate Vídeos and Músicas sections, each
     * hidden when empty. Null on every older course.json, which stays
     * valid as-is.
     */
    val suggestedMaterial: EnglishSuggestedMaterial? = null,
)

/**
 * Extra listening for one lesson, using only what the lesson presented:
 * real videos (official YouTube embed, never downloaded or rehosted)
 * and real songs, opened in the student's own music app. The two
 * sections never mix; an empty section does not appear.
 */
@Serializable
data class EnglishSuggestedMaterial(
    val videos: List<EnglishSuggestedVideo> = emptyList(),
    val songs: List<EnglishSuggestedSong> = emptyList(),
)

/** One suggested video; [coverage] records what of the lesson it uses. */
@Serializable
data class EnglishSuggestedVideo(
    /** YouTube video id, e.g. "dQw4w9WgXcQ" (not a URL). */
    val videoId: String = "",
    val title: String = "",
    val channel: String = "",
    /** Lesson words/structures the video covers; curation record. */
    val coverage: String = "",
    /** Display duration, e.g. "2:14"; blank hides the line. */
    val duration: String = "",
    /**
     * Words presented with the video (same shape as the old video
     * nodes' words: en, pronunciation, translation, audio), shown
     * above the player so the student sees them before watching.
     * They count as presented vocabulary from this lesson on.
     * Empty on older course.json, which stays valid as-is.
     */
    val glossary: List<EnglishPhrase> = emptyList(),
)

/**
 * One suggested song. Each service URL is optional: only the services
 * with a real link get a button, and the link opens externally in the
 * student's app (never embedded, never rehosted).
 */
@Serializable
data class EnglishSuggestedSong(
    val title: String = "",
    val artist: String = "",
    /** Lesson words/structures the song covers; curation record. */
    val coverage: String = "",
    val youtubeMusicUrl: String = "",
    val spotifyUrl: String = "",
    val appleMusicUrl: String = "",
)

/** A suggested video only shows with a real YouTube id and a title. */
fun EnglishSuggestedVideo.isPlayable(): Boolean =
    EnglishYouTubeIdPattern.matches(videoId) && title.isNotBlank()

/** Only real web links open; anything else never becomes a button. */
fun String.isSuggestedMaterialUrl(): Boolean =
    startsWith("https://") || startsWith("http://")

/** A suggested song only shows with a title and at least one real link. */
fun EnglishSuggestedSong.hasPlayableLink(): Boolean =
    title.isNotBlank() && listOf(youtubeMusicUrl, spotifyUrl, appleMusicUrl)
        .any { it.isSuggestedMaterialUrl() }

/** Playable suggested videos, in published order. */
fun EnglishLesson.suggestedVideos(): List<EnglishSuggestedVideo> =
    suggestedMaterial?.videos.orEmpty().filter { it.isPlayable() }

/** Suggested songs with at least one playable link, in published order. */
fun EnglishLesson.suggestedSongs(): List<EnglishSuggestedSong> =
    suggestedMaterial?.songs.orEmpty().filter { it.hasPlayableLink() }

/** True when the lesson has any suggested material worth showing. */
fun EnglishLesson.hasSuggestedMaterial(): Boolean =
    suggestedVideos().isNotEmpty() || suggestedSongs().isNotEmpty()

/** Explanation step: rule in Portuguese, contrast rows, caution, example. */
@Serializable
data class EnglishExplanation(
    val title: String = "",
    val intro: String = "",
    val rows: List<EnglishPhrase> = emptyList(),
    /** Caution text; ~~word~~ marks a struck-through wrong form. */
    val caution: String = "",
    val example: EnglishPhrase? = null,
)

/** Guided practice item with immediate feedback. */
@Serializable
data class EnglishPracticeItem(
    val title: String = "",
    val sentence: String = "",
    val pronunciation: String = "",
    val translation: String = "",
    val options: List<String> = emptyList(),
    val answerIndex: Int = 0,
    val feedbackCorrect: String = "",
    val feedbackWrong: String = "",
)

/** Real-use dialogue with per-line audio and a shadowing step. */
@Serializable
data class EnglishDialogue(
    val title: String = "",
    /** Whole-dialogue audio for shadowing, server-relative path. */
    val audio: String = "",
    val lines: List<EnglishPhrase> = emptyList(),
)

@Serializable
data class EnglishWord(
    val id: String,
    val en: String,
    /** Pronunciation written with Portuguese letters; [x] marks a complex sound to underline. */
    val pronunciation: String,
    val translation: String,
    val example: String,
    val examplePronunciation: String,
    val exampleTranslation: String,
    val mouthTip: String = "",
    /**
     * Per-word explanation in Portuguese (uso, contexto, diferença, erro
     * comum do brasileiro), shown on the word card. Empty on older
     * course.json, which stays valid as-is. ~~wrong~~ marks a wrong form.
     */
    val usageNote: String = "",
    val audio: String,
    val exampleAudio: String,
)

/** One word in the student's individual vocabulary bank. */
@Serializable
data class EnglishWordProgress(
    val wordId: String,
    /** Self-assessment 0..5 marked at the end of the lesson. */
    val selfScore: Int = -1,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    val firstSeenAtMillis: Long = 0L,
    val lastReviewedAtMillis: Long = 0L,
    /** Spaced-repetition due date; 0 means not scheduled yet. */
    val nextReviewAtMillis: Long = 0L,
    val intervalDays: Int = 0,
    /** Times noted as hard to hear (podcast reports). */
    val listeningDifficultyCount: Int = 0,
    /** Times noted as written wrong (dictation reports). */
    val writingDifficultyCount: Int = 0,
    /** Active-review subscores: writing and speaking tracked separately. */
    val writingCorrectCount: Int = 0,
    val writingWrongCount: Int = 0,
    val speakingCorrectCount: Int = 0,
    val speakingWrongCount: Int = 0,
    val writingIntervalDays: Int = 0,
    val speakingIntervalDays: Int = 0,
    val nextWritingReviewAtMillis: Long = 0L,
    val nextSpeakingReviewAtMillis: Long = 0L,
)

@Serializable
data class EnglishProgress(
    val completedNodeIds: List<String> = emptyList(),
    val words: Map<String, EnglishWordProgress> = emptyMap(),
    /** Placement test result (suggested starting level); -1 = not taken. */
    val placementLevel: Int = -1,
    val placementScore: Int = -1,
    val podcastReports: Map<String, EnglishPodcastReport> = emptyMap(),
    val dictationReports: Map<String, EnglishDictationReport> = emptyMap(),
    val examResults: Map<String, EnglishExamResult> = emptyMap(),
)

/**
 * Strict CEFR estimate from objectively mastered words. A word counts as
 * mastered only with objective evidence (correct answers), never from the
 * 0-5 self-assessment alone, so the level shown is never inflated.
 * Thresholds follow common CEFR vocabulary-size guidance.
 */
fun englishCefrLevel(masteredWords: Int): String = when {
    masteredWords >= 8000 -> "C2"
    masteredWords >= 5000 -> "C1"
    masteredWords >= 3500 -> "B2"
    masteredWords >= 2000 -> "B1"
    masteredWords >= 1000 -> "A2"
    masteredWords >= 500 -> "A1"
    else -> "Pré-A1"
}

fun englishNextCefrThreshold(masteredWords: Int): Int = when {
    masteredWords >= 8000 -> 8000
    masteredWords >= 5000 -> 8000
    masteredWords >= 3500 -> 5000
    masteredWords >= 2000 -> 3500
    masteredWords >= 1000 -> 2000
    masteredWords >= 500 -> 1000
    else -> 500
}

/**
 * A word counts as mastered on the home card when it has objective
 * evidence (2+ correct answers, more right than wrong) or when the
 * student self-assessed it 4-5 at the end of the lesson (provisional
 * mastery, consolidated later by spaced review). Without the
 * provisional side, finishing a lesson never moved the card, because
 * lesson completion only records the self-assessment.
 */
fun EnglishWordProgress.isMastered(): Boolean =
    (correctCount >= 2 && correctCount > wrongCount) || selfScore >= 4

fun EnglishProgress.masteredWordCount(): Int =
    words.values.count { it.isMastered() }

/** Objective-only mastery; this is what feeds the strict CEFR estimate. */
fun EnglishProgress.objectiveMasteredWordCount(): Int =
    words.values.count { it.correctCount >= 2 && it.correctCount > it.wrongCount }

/** Result of parsing words the student noted by hand (dictation/podcast). */
data class ParsedNotedWords(
    /** Canonical known words for matches; unmatched words kept as written. */
    val words: List<String> = emptyList(),
    /** Bank ids of the matched known words, deduplicated. */
    val wordIds: List<String> = emptyList(),
)

private fun normalizeNotedWord(text: String): String {
    val decomposed = java.text.Normalizer.normalize(
        text.lowercase().trim(),
        java.text.Normalizer.Form.NFD,
    )
    return decomposed
        .replace(Regex("\\p{Mn}+"), "")
        .replace("'", "")
        .replace(Regex("[^a-z ]"), " ")
        .replace(Regex("\\s+"), " ")
        .trim()
}

/** Comparison key that forgives doubled letters and common sound spellings. */
private fun notedWordKey(text: String): String =
    normalizeNotedWord(text)
        .replace("ph", "f")
        .replace("ck", "k")
        .replace(Regex("(.)\\1+"), "$1")

private fun levenshtein(a: String, b: String): Int {
    if (a == b) return 0
    if (a.isEmpty()) return b.length
    if (b.isEmpty()) return a.length
    var previous = IntArray(b.length + 1) { it }
    for (i in 1..a.length) {
        val current = IntArray(b.length + 1)
        current[0] = i
        for (j in 1..b.length) {
            val cost = if (a[i - 1] == b[j - 1]) 0 else 1
            current[j] = minOf(
                previous[j] + 1,
                current[j - 1] + 1,
                previous[j - 1] + cost,
            )
        }
        previous = current
    }
    return previous[b.length]
}

/**
 * Parses free-form noted words: separators may be commas, spaces, periods,
 * semicolons or line breaks, mixed freely. A misspelled word still matches
 * the known vocabulary (dictation/transcript words and the level bank) by
 * approximate matching, and the correct word is saved. Words matching
 * nothing known are kept exactly as written, never silently dropped.
 */
fun parseNotedEnglishWords(
    input: String,
    knownWords: List<EnglishWord>,
    extraKnownTexts: List<String> = emptyList(),
): ParsedNotedWords {
    // Candidate texts: full expressions and their tokens, plus extra texts
    // (e.g. every word of the dictation transcript).
    data class Candidate(val text: String, val wordId: String?)

    val candidates = mutableListOf<Candidate>()
    knownWords.forEach { word ->
        candidates += Candidate(word.en, word.id)
        word.en.split(" ").filter { it.isNotBlank() }
            .forEach { token -> candidates += Candidate(token, word.id) }
    }
    extraKnownTexts.forEach { text ->
        normalizeNotedWord(text).split(" ").filter { it.isNotBlank() }
            .forEach { token -> candidates += Candidate(token, null) }
    }
    val distinctCandidates = candidates
        .distinctBy { normalizeNotedWord(it.text) to it.wordId }

    fun match(noted: String): Candidate? {
        val normalized = normalizeNotedWord(noted)
        if (normalized.isEmpty()) return null
        distinctCandidates.firstOrNull {
            normalizeNotedWord(it.text) == normalized
        }?.let { return it }
        val key = notedWordKey(noted)
        distinctCandidates.firstOrNull { notedWordKey(it.text) == key }
            ?.let { return it }
        val maxDistance = when {
            key.length <= 4 -> 1
            key.length <= 7 -> 2
            else -> 3
        }
        val scored = distinctCandidates
            .map { candidate ->
                candidate to levenshtein(key, notedWordKey(candidate.text))
            }
            .filter { (_, distance) -> distance in 1..maxDistance }
            .sortedWith(
                compareBy<Pair<Candidate, Int>> { it.second }
                    .thenByDescending {
                        key.commonPrefixWith(notedWordKey(it.first.text)).length
                    },
            )
        val best = scored.firstOrNull() ?: return null
        // Ambiguous: another different word is just as close. Keep the
        // student's own spelling instead of guessing wrong.
        val rival = scored.getOrNull(1)
        if (rival != null && rival.second == best.second &&
            normalizeNotedWord(rival.first.text) !=
            normalizeNotedWord(best.first.text) &&
            key.commonPrefixWith(notedWordKey(rival.first.text)).length >=
            key.commonPrefixWith(notedWordKey(best.first.text)).length
        ) {
            return null
        }
        return best.first
    }

    val words = mutableListOf<String>()
    val wordIds = mutableListOf<String>()
    fun add(noted: String) {
        val trimmed = noted.trim().trim('.', ',', ';', '!', '?')
        if (trimmed.isEmpty()) return
        val matched = match(trimmed)
        val saved = matched?.text?.lowercase() ?: trimmed
        if (words.none { normalizeNotedWord(it) == normalizeNotedWord(saved) }) {
            words += saved
        }
        matched?.wordId?.let { if (it !in wordIds) wordIds += it }
    }

    // Chunks separated by punctuation/line breaks may be whole expressions
    // ("thank you"); otherwise each space-separated token is one word.
    input.split(Regex("[,;.!?\\n\\r•/|]+")).forEach { chunk ->
        val trimmed = chunk.trim()
        if (trimmed.isEmpty()) return@forEach
        val wholeMatch = match(trimmed)
        if (wholeMatch != null && trimmed.contains(" ") &&
            kotlin.math.abs(
                normalizeNotedWord(wholeMatch.text).length -
                    normalizeNotedWord(trimmed).length,
            ) <= 2
        ) {
            add(trimmed)
        } else {
            trimmed.split(Regex("\\s+")).forEach { token -> add(token) }
        }
    }
    return ParsedNotedWords(words = words, wordIds = wordIds)
}
