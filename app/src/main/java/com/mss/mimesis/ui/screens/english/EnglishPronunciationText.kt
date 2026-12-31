package com.mss.mimesis.ui.screens.english

import android.content.Context
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.mss.mimesis.data.model.EnglishPronunciationMatcher
import com.mss.mimesis.data.model.EnglishPronunciationRegistry
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

/**
 * Tappable pronunciation in English lessons (Marcos, 31/12/2026): every
 * loose English word and every English phrase inside the Portuguese
 * explanations is tappable to hear it, clicking right on the text. A
 * word inside a phrase is part of the phrase -- the tap plays the whole
 * phrase as a phrase -- which resolves nesting without ambiguity.
 * Standalone words/phrases use the standard robotic voice from the
 * deduplicated server registry (content/english/pronunciation.json);
 * dialogues keep their human voices and are untouched. Style is discreet
 * and clear: primary color + underline, without breaking scroll or
 * selection; Portuguese text never becomes tappable.
 *
 * The registry loads from the same base as course.json with the same
 * mechanism as the course itself (see EnglishCourseStore): disk cache
 * first (filesDir/english/pronunciation.json), then every source is
 * asked (R2 primary, GitHub fallback) and the most complete copy wins,
 * never regressing to a smaller one. If the registry does not load, the
 * lesson works exactly as before: no taps, current audio fallbacks.
 */
private object EnglishPronunciationStore {
    val matcher =
        kotlinx.coroutines.flow.MutableStateFlow<EnglishPronunciationMatcher?>(null)
    private val json = Json { ignoreUnknownKeys = true }
    private val loadedFromDisk = java.util.concurrent.atomic.AtomicBoolean(false)
    private val fetching = java.util.concurrent.atomic.AtomicBoolean(false)
    @Volatile private var lastSuccessMs = 0L

    fun refresh(context: Context) {
        val appContext = context.applicationContext
        if (loadedFromDisk.compareAndSet(false, true)) {
            runCatching {
                val cached = java.io.File(
                    appContext.filesDir, "english/pronunciation.json",
                )
                if (cached.exists()) {
                    val parsed = json.decodeFromString<EnglishPronunciationRegistry>(
                        cached.readText(),
                    )
                    val built = EnglishPronunciationMatcher(parsed)
                    if (built.entryCount > 0) matcher.value = built
                }
            }
        }
        val now = System.currentTimeMillis()
        if (now - lastSuccessMs < 60_000L) return
        if (!fetching.compareAndSet(false, true)) return
        kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.IO).launch {
            try {
                var updated = false
                // Same two attempts as the course: a transient failure
                // must not leave the registry stale until re-entry.
                for (attempt in 0..1) {
                    if (attempt > 0) delay(3_000L)
                    val bodies = runCatching {
                        com.mss.mimesis.data.remote.GitHubContentClient()
                            .fetchTextFromAllSources(
                                "content/english/pronunciation.json",
                            )
                    }.getOrDefault(emptyList())
                    val parsedCopies = bodies.mapNotNull { body ->
                        runCatching {
                            body to EnglishPronunciationMatcher(
                                json.decodeFromString<EnglishPronunciationRegistry>(body),
                            )
                        }.getOrNull()
                    }.filter { it.second.entryCount > 0 }
                    val best = parsedCopies.maxByOrNull { it.second.entryCount }
                    if (best != null) {
                        // Never regress to a smaller copy than the one
                        // already on screen / on disk.
                        if (best.second.entryCount >=
                            (matcher.value?.entryCount ?: 0)
                        ) {
                            matcher.value = best.second
                            runCatching {
                                val cached = java.io.File(
                                    appContext.filesDir,
                                    "english/pronunciation.json",
                                )
                                cached.parentFile?.mkdirs()
                                cached.writeText(best.first)
                            }
                        }
                        updated = true
                        break
                    }
                }
                if (updated) lastSuccessMs = System.currentTimeMillis()
            } finally {
                fetching.set(false)
            }
        }
    }
}

/**
 * The shared pronunciation matcher, or null while the registry has not
 * loaded (the lesson then behaves exactly as before this feature).
 * Re-checks the server on resume, like rememberEnglishCourse.
 */
@Composable
internal fun rememberEnglishPronunciation(): EnglishPronunciationMatcher? {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val matcher by EnglishPronunciationStore.matcher.collectAsState()
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                EnglishPronunciationStore.refresh(context)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        EnglishPronunciationStore.refresh(context)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    return matcher
}

/** Display text with ~~wrong form~~ markup removed, plus the struck ranges. */
private fun parseStrikeMarkup(text: String): Pair<String, List<IntRange>> {
    if (!text.contains("~~")) return text to emptyList()
    val display = StringBuilder()
    val ranges = mutableListOf<IntRange>()
    var rest = text
    while (true) {
        val start = rest.indexOf("~~")
        if (start < 0) {
            display.append(rest)
            break
        }
        display.append(rest.substring(0, start))
        val end = rest.indexOf("~~", start + 2)
        if (end < 0) {
            display.append(rest.substring(start + 2))
            break
        }
        val struckStart = display.length
        display.append(rest.substring(start + 2, end))
        if (display.length > struckStart) {
            ranges += struckStart until display.length
        }
        rest = rest.substring(end + 2)
    }
    return display.toString() to ranges
}

/**
 * Portuguese explanation text with tappable English words/phrases from
 * the registry. Annotation is memoized per text + registry, so
 * recomposition never rescans the registry. ~~wrong form~~ markup keeps
 * its strikethrough (combined with the underline when the struck form
 * is itself tappable English).
 */
@Composable
internal fun TappablePronunciationText(
    text: String,
    matcher: EnglishPronunciationMatcher?,
    audio: EnglishAudioPlayer,
    palette: LessonPalette,
    fontSize: TextUnit,
    lineHeight: TextUnit = TextUnit.Unspecified,
    color: Color,
    modifier: Modifier = Modifier,
    fontWeight: FontWeight = FontWeight.Normal,
) {
    val currentAudio = rememberUpdatedState(audio)
    val annotated = remember(text, matcher, palette.primary) {
        val (display, strikeRanges) = parseStrikeMarkup(text)
        val matches = matcher?.findMatches(display).orEmpty()
        buildAnnotatedString {
            // Elementary segments cut by every strike/match boundary, so
            // overlapping decorations combine instead of fighting.
            val cuts = sortedSetOf(0, display.length)
            strikeRanges.forEach { cuts += it.first; cuts += it.last + 1 }
            matches.forEach { cuts += it.start; cuts += it.end }
            val points = cuts.toList()
            for (segmentIndex in 0 until points.size - 1) {
                val start = points[segmentIndex]
                val end = points[segmentIndex + 1]
                if (start >= end) continue
                val segment = display.substring(start, end)
                val struck = strikeRanges.any { start in it }
                val match = matches.firstOrNull { start >= it.start && start < it.end }
                when {
                    match != null -> {
                        val decoration = if (struck) {
                            TextDecoration.combine(
                                listOf(
                                    TextDecoration.LineThrough,
                                    TextDecoration.Underline,
                                ),
                            )
                        } else {
                            TextDecoration.Underline
                        }
                        val matchAudio = match.audio
                        val link = LinkAnnotation.Clickable(
                            tag = "pronunciation",
                            styles = TextLinkStyles(
                                style = SpanStyle(
                                    color = palette.primary,
                                    textDecoration = decoration,
                                ),
                                pressedStyle = SpanStyle(
                                    color = palette.primary,
                                    background = palette.primary.copy(alpha = 0.15f),
                                    textDecoration = decoration,
                                ),
                            ),
                            linkInteractionListener = {
                                currentAudio.value.play(matchAudio, slow = false)
                            },
                        )
                        withLink(link) { append(segment) }
                    }
                    struck -> withStyle(
                        SpanStyle(textDecoration = TextDecoration.LineThrough),
                    ) { append(segment) }
                    else -> append(segment)
                }
            }
        }
    }
    Text(
        text = annotated,
        fontSize = fontSize,
        lineHeight = lineHeight,
        fontWeight = fontWeight,
        color = color,
        modifier = modifier,
    )
}

/**
 * A whole English text (word, example, explanation row) tappable to hear
 * it: the caller resolves [audioPath] from the registry with the
 * lesson's own audio as fallback, so the tap and the existing audio
 * button play the same file. Keeps the original color; the underline is
 * the affordance. Blank audio renders plain text, as before.
 */
@Composable
internal fun TappableEnglishText(
    text: String,
    audioPath: String,
    audio: EnglishAudioPlayer,
    fontSize: TextUnit,
    lineHeight: TextUnit = TextUnit.Unspecified,
    color: Color,
    modifier: Modifier = Modifier,
    fontWeight: FontWeight = FontWeight.Normal,
    fontStyle: FontStyle = FontStyle.Normal,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    maxLines: Int = Int.MAX_VALUE,
    softWrap: Boolean = true,
    linkStart: Int = 0,
    linkEnd: Int = text.length,
) {
    val currentAudio = rememberUpdatedState(audio)
    val annotated = remember(text, audioPath, linkStart, linkEnd, color) {
        if (audioPath.isBlank()) {
            null
        } else {
            buildAnnotatedString {
                val start = linkStart.coerceIn(0, text.length)
                val end = linkEnd.coerceIn(start, text.length)
                append(text.substring(0, start))
                val link = LinkAnnotation.Clickable(
                    tag = "pronunciation",
                    styles = TextLinkStyles(
                        style = SpanStyle(
                            textDecoration = TextDecoration.Underline,
                        ),
                        pressedStyle = SpanStyle(
                            background = color.copy(alpha = 0.15f),
                            textDecoration = TextDecoration.Underline,
                        ),
                    ),
                    linkInteractionListener = {
                        currentAudio.value.play(audioPath, slow = false)
                    },
                )
                withLink(link) { append(text.substring(start, end)) }
                append(text.substring(end))
            }
        }
    }
    if (annotated == null) {
        Text(
            text = text,
            fontSize = fontSize,
            lineHeight = lineHeight,
            fontWeight = fontWeight,
            fontStyle = fontStyle,
            letterSpacing = letterSpacing,
            color = color,
            maxLines = maxLines,
            softWrap = softWrap,
            overflow = TextOverflow.Clip,
            modifier = modifier,
        )
    } else {
        Text(
            text = annotated,
            fontSize = fontSize,
            lineHeight = lineHeight,
            fontWeight = fontWeight,
            fontStyle = fontStyle,
            letterSpacing = letterSpacing,
            color = color,
            maxLines = maxLines,
            softWrap = softWrap,
            overflow = TextOverflow.Clip,
            modifier = modifier,
        )
    }
}
