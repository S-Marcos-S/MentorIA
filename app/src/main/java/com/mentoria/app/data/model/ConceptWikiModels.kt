package com.mentoria.app.data.model

import kotlinx.serialization.Serializable
import java.text.Normalizer
import java.util.Locale

/**
 * Encapsulates a Wikipedia-style concept mapped from bold lesson terms to its
 * dedicated lesson or expansion queue entry.
 */
@Serializable
data class ConceptWikiEntry(
    val term: String,
    val subjectId: String,
    val subjectName: String,
    val accentColor: String = "#5C7CFA",
    val lessonId: String = "",
    val lessonTitle: String = "",
    val lessonSummary: String = "",
    val definition: String = "",
    val durationMinutes: Int = 10,
    val score: Int = 0,
    val mentionCount: Int = 1,
    val hasLesson: Boolean = false,
)

object ConceptWikiNormalizer {
    private val PREFIXES = listOf(
        "o ", "a ", "os ", "as ", "um ", "uma ", "uns ", "umas ", "de ", "do ", "da "
    )

    fun normalize(text: String): String {
        var trimmed = text.trim()
        val lower = trimmed.lowercase(Locale.ROOT)
        for (p in PREFIXES) {
            if (lower.startsWith(p)) {
                trimmed = trimmed.substring(p.length).trim()
                break
            }
        }
        val nfd = Normalizer.normalize(trimmed, Normalizer.Form.NFD)
        return nfd.replace("\\p{InCombiningDiacriticalMarks}+".toRegex(), "")
            .lowercase(Locale.ROOT)
            .replace("[^a-z0-9\\s-]".toRegex(), " ")
            .trim()
    }
}
