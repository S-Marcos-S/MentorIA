package com.mentoria.app.data.model

import kotlinx.serialization.Serializable

/**
 * English course structure: bands (faixas) of numbered levels, each level a
 * fixed-order progression of lesson / minigame / challenge nodes. Content
 * ships in assets/english/course.json and is mirrored in content/english/.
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
    /** lesson | minigame | challenge | podcast | dictation */
    val type: String,
    val title: String,
    val image: String? = null,
    /** Podcast nodes (advanced levels): human-voice listening episode. */
    val podcast: EnglishPodcast? = null,
    /** Dictation nodes: writing challenge, the mirror of the podcast. */
    val dictation: EnglishDictation? = null,
)

/**
 * Writing dictation: the student listens with a full player, writes what
 * they heard in a notebook, then reveals the transcript and notes the
 * words they got wrong. Only vocabulary already presented.
 */
@Serializable
data class EnglishDictation(
    /** Bundled asset path, e.g. english-audio/eng-l0-e1-dictation.mp3. */
    val audio: String = "",
    val durationSeconds: Int = 0,
    /** Exact transcript of the audio, revealed only on demand. */
    val transcript: String = "",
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

fun EnglishProgress.masteredWordCount(): Int =
    words.values.count { it.correctCount >= 2 && it.correctCount > it.wrongCount }
