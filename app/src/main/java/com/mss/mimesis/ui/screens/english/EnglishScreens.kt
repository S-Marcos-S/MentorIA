package com.mss.mimesis.ui.screens.english

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.media.MediaPlayer
import android.net.Uri
import android.media.PlaybackParams
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Forward5
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Hearing
import androidx.compose.material.icons.rounded.Podcasts
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Replay5
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.mss.mimesis.data.model.EnglishCourse
import com.mss.mimesis.data.model.EnglishLevel
import com.mss.mimesis.data.model.EnglishNode
import com.mss.mimesis.data.model.EnglishPronunciationMatcher
import com.mss.mimesis.data.model.EnglishWord
import com.mss.mimesis.data.model.englishCefrLevel
import com.mss.mimesis.data.model.hasSuggestedMaterial
import com.mss.mimesis.data.model.englishNextCefrThreshold
import com.mss.mimesis.data.model.isMastered
import com.mss.mimesis.data.model.masteredWordCount
import com.mss.mimesis.data.model.objectiveMasteredWordCount
import com.mss.mimesis.data.model.parseNotedEnglishWords
import com.mss.mimesis.data.model.validScenes
import com.mss.mimesis.data.model.visibleNodes
import com.mss.mimesis.data.routine.LanguageRoutineEngine
import com.mss.mimesis.ui.components.EditorialCard
import com.mss.mimesis.ui.screens.GlassBarBottomPadding
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.viewmodel.MainViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

private val Blue = Color(0xFF2563EB)
private val BlueLight = Color(0xFF6EA8FF)
private val Gold = Color(0xFFD9A441)
private val Purple = Color(0xFF8B5CF6)
private val Orange = Color(0xFFE07A3F)
private val Teal = Color(0xFF0E9F8A)
private val ListeningGreen = Color(0xFF22A85C)
private val Coral = Color(0xFFFF6B5E)

/**
 * Keeps a text field visible above the keyboard: when it gains focus, the
 * screen scrolls so the field rises above the IME instead of hiding
 * behind it. Pair with Modifier.imePadding() on the scrolling container.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun Modifier.keepVisibleAboveKeyboard(): Modifier {
    val requester = remember { BringIntoViewRequester() }
    val scope = rememberCoroutineScope()
    return this
        .bringIntoViewRequester(requester)
        .onFocusChanged { state ->
            if (state.isFocused) {
                scope.launch {
                    // Let the keyboard finish opening, then scroll.
                    delay(350)
                    runCatching { requester.bringIntoView() }
                }
            }
        }
}

/**
 * English course content lives on the server (R2 primary, GitHub Raw
 * fallback, like the rest of Mimesis content) and is cached on device.
 * Nothing of the course content is bundled in the APK.
 */
/**
 * Single shared copy of the English course for every English screen.
 *
 * Before this store each screen kept its own `remember` copy and fetched
 * only once (`LaunchedEffect(Unit)`): with navigation state preserved, the
 * trail kept showing the course as it was when first opened, so newly
 * published nodes (e.g. the listening challenge added after each lesson)
 * never appeared until the app was killed. Now every screen reads the same
 * state and re-checks the server whenever it comes back to the foreground.
 */
/** Sync state shown discreetly on the trail so stale content is visible. */
data class EnglishCourseSyncState(
    val updating: Boolean = false,
    val lastUpdatedMs: Long = 0L,
    val lastFailed: Boolean = false,
)

private object EnglishCourseStore {
    val course = kotlinx.coroutines.flow.MutableStateFlow(EnglishCourse())
    val syncState = kotlinx.coroutines.flow.MutableStateFlow(EnglishCourseSyncState())
    private val json = Json { ignoreUnknownKeys = true }
    private val loadedFromDisk = java.util.concurrent.atomic.AtomicBoolean(false)
    private val fetching = java.util.concurrent.atomic.AtomicBoolean(false)
    @Volatile private var lastSuccessMs = 0L

    private fun EnglishCourse.totalNodes(): Int = levels.sumOf { it.nodes.size }

    /**
     * Re-checks the server. [force] is used when the trail itself opens:
     * opening the trail must always end with the newest published content,
     * never with whatever copy happened to be cached. Only a successful
     * check starts the throttle window -- after a failure the next entry
     * (and the internal retry below) tries again instead of waiting.
     */
    fun refresh(context: Context, force: Boolean = false) {
        val appContext = context.applicationContext
        if (loadedFromDisk.compareAndSet(false, true)) {
            runCatching {
                val cached = java.io.File(appContext.filesDir, "english/course.json")
                if (cached.exists()) {
                    val parsed = json.decodeFromString<EnglishCourse>(cached.readText())
                    if (parsed.levels.isNotEmpty()) course.value = parsed
                }
            }
        }
        val now = System.currentTimeMillis()
        val throttleMs = if (force) 15_000L else 60_000L
        if (now - lastSuccessMs < throttleMs) return
        if (!fetching.compareAndSet(false, true)) return
        syncState.value = syncState.value.copy(updating = true)
        kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.IO).launch {
            try {
                var updated = false
                // Two attempts: a transient failure (for example the R2
                // dev domain rate-limiting) must not leave the trail stale
                // until the student leaves and comes back.
                for (attempt in 0..1) {
                    if (attempt > 0) delay(3_000L)
                    // Ask every source and keep the most complete copy:
                    // one stale or rate-limited source can no longer hide
                    // newly published nodes (the listening challenges).
                    val bodies = runCatching {
                        com.mss.mimesis.data.remote.GitHubContentClient()
                            .fetchTextFromAllSources("content/english/course.json")
                    }.getOrDefault(emptyList())
                    val parsedCopies = bodies.mapNotNull { body ->
                        runCatching {
                            body to json.decodeFromString<EnglishCourse>(body)
                        }.getOrNull()
                    }.filter { it.second.levels.isNotEmpty() }
                    val best = parsedCopies.maxByOrNull { it.second.totalNodes() }
                    if (best != null) {
                        // Never regress to a smaller copy than the one
                        // already on screen / on disk.
                        if (best.second.totalNodes() >= course.value.totalNodes()) {
                            course.value = best.second
                            runCatching {
                                val cached = java.io.File(
                                    appContext.filesDir, "english/course.json",
                                )
                                cached.parentFile?.mkdirs()
                                cached.writeText(best.first)
                            }
                        }
                        updated = true
                        break
                    }
                }
                if (updated) {
                    lastSuccessMs = System.currentTimeMillis()
                    syncState.value = EnglishCourseSyncState(
                        updating = false,
                        lastUpdatedMs = lastSuccessMs,
                        lastFailed = false,
                    )
                } else {
                    syncState.value = syncState.value.copy(
                        updating = false,
                        lastFailed = true,
                    )
                }
            } finally {
                fetching.set(false)
            }
        }
    }
}

@Composable
fun rememberEnglishCourse(forceRefresh: Boolean = false): EnglishCourse {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val course by EnglishCourseStore.course.collectAsState()
    DisposableEffect(lifecycleOwner, forceRefresh) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                EnglishCourseStore.refresh(context, force = forceRefresh)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        EnglishCourseStore.refresh(context, force = forceRefresh)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    return course
}

/**
 * Plays a word/example audio downloaded from the server (R2 primary,
 * GitHub fallback) and cached on device; slow mode lowers playback speed.
 */
class EnglishAudioPlayer(private val context: Context) {
    private var player: MediaPlayer? = null
    private val scope = kotlinx.coroutines.CoroutineScope(
        kotlinx.coroutines.Dispatchers.Main,
    )

    fun play(serverPath: String, slow: Boolean) {
        if (serverPath.isBlank()) return
        stop()
        val cached = java.io.File(
            context.filesDir,
            "english-audio/${serverPath.substringAfterLast('/')}",
        )
        if (cached.exists() && cached.length() > 0) {
            playFile(cached, slow)
            return
        }
        scope.launch {
            runCatching {
                com.mss.mimesis.data.remote.GitHubContentClient()
                    .downloadToFile(serverPath, cached)
                playFile(cached, slow)
            }
        }
    }

    private fun playFile(file: java.io.File, slow: Boolean) {
        stop()
        runCatching {
            player = MediaPlayer().apply {
                setDataSource(file.absolutePath)
                prepare()
                if (slow) {
                    playbackParams = PlaybackParams().setSpeed(0.55f)
                }
                setOnCompletionListener { stop() }
                start()
            }
        }
    }

    fun stop() {
        runCatching { player?.stop() }
        player?.release()
        player = null
    }
}

/** Duration in ms, or 0 when the player is not prepared / already released. */
private fun MediaPlayer.safeDurationMs(): Long =
    runCatching { duration.toLong() }.getOrDefault(0L)

@Composable
fun rememberEnglishAudio(): EnglishAudioPlayer {
    val context = LocalContext.current
    val player = remember { EnglishAudioPlayer(context.applicationContext) }
    DisposableEffect(player) { onDispose { player.stop() } }
    return player
}

/** Pronunciation with [x] segments underlined (complex sounds). */
@Composable
fun PronunciationText(
    markup: String,
    color: Color,
    fontSize: TextUnit = TextUnit.Unspecified,
) {
    val annotated = buildAnnotatedString {
        var i = 0
        while (i < markup.length) {
            if (markup[i] == '[') {
                val end = markup.indexOf(']', i)
                if (end > i) {
                    withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) {
                        append(markup.substring(i + 1, end))
                    }
                    i = end + 1
                    continue
                }
            }
            append(markup[i])
            i++
        }
    }
    Text(
        text = annotated,
        style = MaterialTheme.typography.bodyMedium,
        fontSize = fontSize,
        color = color,
    )
}


/**
 * System back inside an English lesson/challenge never exits silently
 * (Marcos, 31/12/2026): it asks first, and staying preserves the exact
 * state/progress on screen because nothing is popped or reset.
 */
@Composable
private fun EnglishExitConfirmation(
    kind: String,
    onExit: () -> Unit,
) {
    var confirming by remember { mutableStateOf(false) }
    androidx.activity.compose.BackHandler { confirming = true }
    if (confirming) {
        AlertDialog(
            onDismissRequest = { confirming = false },
            title = { Text("Sair $kind?") },
            text = {
                Text(
                    "Você quer sair $kind agora? " +
                        "Se ficar, continua exatamente de onde parou.",
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        confirming = false
                        onExit()
                    },
                ) { Text("Sair") }
            },
            dismissButton = {
                TextButton(onClick = { confirming = false }) {
                    Text("Continuar")
                }
            },
        )
    }
}

@Composable
private fun EnglishHeader(title: String, subtitle: String?, onBack: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onBack) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = "Voltar",
                tint = MaterialTheme.colorScheme.onBackground,
            )
        }
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                softWrap = false,
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                )
            }
        }
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    detail: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier,
    progress: Float? = null,
    showDot: Boolean = false,
    onClick: (() -> Unit)? = null,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .background(
                Brush.linearGradient(
                    listOf(color.copy(alpha = 0.28f), color.copy(alpha = 0.08f)),
                ),
            )
            .border(1.dp, color.copy(alpha = 0.45f), RoundedCornerShape(16.dp))
            .padding(12.dp),
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
                if (showDot) {
                    Spacer(Modifier.width(6.dp))
                    Box(
                        Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(color),
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                softWrap = false,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = detail,
                style = MaterialTheme.typography.labelSmall,
                color = color,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (progress != null) {
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { progress.coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .clip(CircleShape),
                    color = color,
                    trackColor = color.copy(alpha = 0.2f),
                    strokeCap = StrokeCap.Round,
                )
            }
        }
    }
}

/**
 * English track home: three live stat cards (no streak, no XP), next
 * activity, and the five bands. Locked bands stay visible with a lock.
 */
@Composable
fun EnglishHomeScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onOpenBand: (String) -> Unit,
    onOpenNode: (Int, String) -> Unit,
    onOpenPlacement: () -> Unit,
    onOpenReview: () -> Unit = {},
    onOpenRoutine: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val progress by viewModel.progress.collectAsState()
    // Recalculate the time-based cards whenever the student comes back
    // to this screen (finishing a lesson, a challenge or a review):
    // progress itself is reactive via the StateFlow above, but "now"
    // would otherwise stay frozen at first composition when the tab
    // composition is preserved.
    var resumeTick by remember { mutableIntStateOf(0) }
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) resumeTick++
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    val english = progress.english
    val mastered = english.masteredWordCount()
    // CEFR stays strict: objective evidence only, never self-assessment.
    val objectiveMastered = english.objectiveMasteredWordCount()
    val cefr = englishCefrLevel(objectiveMastered)
    val nextThreshold = englishNextCefrThreshold(objectiveMastered)
    val now = remember(progress, resumeTick) { System.currentTimeMillis() }
    val weekAgo = now - 7L * 24 * 60 * 60 * 1000
    val masteredThisWeek = english.words.values.count {
        it.isMastered() &&
            maxOf(it.firstSeenAtMillis, it.lastReviewedAtMillis) >= weekAgo
    }
    val reviewToday = english.words.values.count {
        it.nextReviewAtMillis in 1..now
    }
    val currentLevel = course.levels.firstOrNull { level ->
        level.visibleNodes().any { it.id !in english.completedNodeIds }
    } ?: course.levels.lastOrNull()
    val nextNode = currentLevel?.visibleNodes()
        ?.firstOrNull { it.id !in english.completedNodeIds }
    val unlockedBandIds = course.bands.filter { band ->
        band.levels.any { number -> course.levels.any { it.number == number } }
    }.map { it.id }.toSet()
    val activeEnglishRoutine = progress.routines.firstOrNull {
        it.kind == com.mss.mimesis.data.model.RoutineKind.LANGUAGE &&
            it.pathId == "ingles" &&
            it.status != com.mss.mimesis.data.model.RoutineStatus.ARCHIVED
    }
    // Routine summary for the home block: what is left today, pending word
    // review and the completion expectation. Recomputed on resume so it
    // reflects lessons/reviews finished since the screen was last seen.
    val routineToday = remember(progress, course, resumeTick) {
        activeEnglishRoutine?.let { plan ->
            LanguageRoutineEngine.todayPlan(course, plan, progress)
        }
    }
    val routineForecast = remember(progress, course, resumeTick) {
        activeEnglishRoutine?.let { plan ->
            LanguageRoutineEngine.completionForecastText(course, plan, progress)
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 8.dp, bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") { EnglishHeader("Inglês", null, onBack) }
        item(key = "stats") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                StatCard(
                    label = "Palavras dominadas",
                    value = mastered.toString(),
                    detail = "+$masteredThisWeek esta semana",
                    icon = Icons.AutoMirrored.Rounded.MenuBook,
                    color = BlueLight,
                    modifier = Modifier.weight(1f),
                )
                StatCard(
                    label = "Seu nível",
                    value = cefr,
                    detail = "rumo ao ${englishCefrLevel(nextThreshold)}",
                    icon = Icons.Rounded.MilitaryTech,
                    color = Gold,
                    modifier = Modifier.weight(1f),
                    progress = if (nextThreshold > 0) {
                        objectiveMastered.toFloat() / nextThreshold
                    } else {
                        1f
                    },
                )
                StatCard(
                    label = "Revisão de hoje",
                    value = reviewToday.toString(),
                    detail = "palavras",
                    icon = Icons.Rounded.Refresh,
                    color = Purple,
                    modifier = Modifier.weight(1f),
                    showDot = reviewToday > 0,
                    onClick = onOpenReview,
                )
            }
        }
        item(key = "english_routine") {
            EditorialCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 20.dp,
                onClick = onOpenRoutine,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (activeEnglishRoutine != null) {
                                "Rotina de inglês · Hoje"
                            } else {
                                "Rotina de inglês"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = when {
                                activeEnglishRoutine == null ->
                                    "Defina seus dias, tempo e nível alvo opcional"
                                routineToday == null || routineToday.isPaused ->
                                    "Rotina pausada · toque para ver"
                                !routineToday.isStudyDay ->
                                    "Hoje é dia livre na sua rotina"
                                routineToday.remainingLessonsToday == 0 &&
                                    routineToday.remainingReviewWordsToday == 0 ->
                                    "Meta de hoje cumprida"
                                else -> {
                                    val parts = mutableListOf<String>()
                                    if (routineToday.remainingLessonsToday > 0) {
                                        val n = routineToday.remainingLessonsToday
                                        parts += if (n == 1) {
                                            "falta 1 aula hoje"
                                        } else {
                                            "faltam $n aulas hoje"
                                        }
                                    }
                                    if (routineToday.remainingReviewWordsToday > 0) {
                                        val n = routineToday.remainingReviewWordsToday
                                        parts += if (n == 1) {
                                            "1 palavra pra revisar"
                                        } else {
                                            "$n palavras pra revisar"
                                        }
                                    }
                                    parts.joinToString(" · ")
                                        .replaceFirstChar { it.uppercase() }
                                }
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (activeEnglishRoutine != null && routineForecast != null) {
                            Text(
                                text = routineForecast,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                    Text(
                        text = "›",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }
        if (english.placementLevel < 0) {
            item(key = "placement") {
                EditorialCard(modifier = Modifier.fillMaxWidth(), onClick = onOpenPlacement) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            "Já sabe algum inglês?",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            "Faça o teste de nivelamento e comece do ponto certo.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
        if (currentLevel != null && nextNode != null) {
            item(key = "next") {
                Column {
                    Text(
                        text = "Próxima atividade · ${nextNode.title}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Spacer(Modifier.height(8.dp))
                    Button(
                        onClick = { onOpenNode(currentLevel.number, nextNode.id) },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Continuar")
                    }
                }
            }
        }
        item(key = "bands-title") {
            Text(
                "Sua trilha",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }
        items(course.bands, key = { it.id }) { band ->
            val unlocked = band.id in unlockedBandIds
            val bandNodes = course.levels.filter { it.bandId == band.id }
                .flatMap { it.visibleNodes() }
            val done = bandNodes.count { it.id in english.completedNodeIds }
            EditorialCard(
                modifier = Modifier.fillMaxWidth(),
                onClick = if (unlocked) {
                    { onOpenBand(band.id) }
                } else {
                    null
                },
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            band.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = if (unlocked) {
                                MaterialTheme.colorScheme.onBackground
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            maxLines = 1,
                            softWrap = false,
                        )
                        Text(
                            "Níveis ${band.levels.first()}–${band.levels.last()} · ${band.cefr}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            softWrap = false,
                        )
                        if (unlocked && bandNodes.isNotEmpty()) {
                            Spacer(Modifier.height(8.dp))
                            LinearProgressIndicator(
                                progress = { done.toFloat() / bandNodes.size },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .clip(CircleShape),
                                color = BlueLight,
                                trackColor = MentorIaThemeDefaults.extended.cardBorder,
                                strokeCap = StrokeCap.Round,
                            )
                        }
                    }
                    if (!unlocked) {
                        Icon(
                            Icons.Rounded.Lock,
                            contentDescription = "Bloqueado",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}

/** Band screen: every level of the band, bottom-up. */
@Composable
fun EnglishBandScreen(
    bandId: String,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onOpenLevel: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val progress by viewModel.progress.collectAsState()
    val band = course.bands.firstOrNull { it.id == bandId }
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 8.dp, bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        reverseLayout = true,
    ) {
        // reverseLayout renders the first item at the bottom: header goes last.
        items(band?.levels.orEmpty().reversed(), key = { it }) { number ->
            val level = course.levels.firstOrNull { it.number == number }
            val available = level != null
            val done = level?.visibleNodes()?.count {
                it.id in progress.english.completedNodeIds
            } ?: 0
            EditorialCard(
                modifier = Modifier.fillMaxWidth(),
                onClick = if (available) {
                    { onOpenLevel(number) }
                } else {
                    null
                },
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            "Nível $number" + (level?.let { " · ${it.title}" } ?: ""),
                            style = MaterialTheme.typography.titleMedium,
                            color = if (available) {
                                MaterialTheme.colorScheme.onBackground
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            if (available) {
                                "${level.cefr} · $done de ${level.visibleNodes().size} concluídos"
                            } else {
                                "Em breve"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                    if (!available) {
                        Icon(
                            Icons.Rounded.Lock,
                            contentDescription = "Em breve",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
        item(key = "header") {
            EnglishHeader(band?.title ?: "Faixa", band?.cefr, onBack)
        }
    }
}

private fun englishNodeColor(type: String): Color = when (type) {
    "minigame" -> Purple
    "dictation" -> Orange
    "podcast" -> ListeningGreen
    "video" -> Coral
    "scene_challenge" -> Blue
    "exam" -> Color(0xFFF2A65A)
    "challenge" -> Gold
    else -> BlueLight
}

private fun englishNodeIcon(type: String): ImageVector = when (type) {
    "minigame" -> Icons.Rounded.SportsEsports
    "dictation" -> Icons.Rounded.Edit
    "podcast" -> Icons.Rounded.Hearing
    "video" -> Icons.Rounded.PlayArrow
    "scene_challenge" -> Icons.Rounded.SlowMotionVideo
    "exam" -> Icons.Rounded.TrackChanges
    "challenge" -> Icons.Rounded.EmojiEvents
    else -> Icons.AutoMirrored.Rounded.MenuBook
}

private fun englishNodeSubtitle(node: EnglishNode, level: EnglishLevel?): String =
    when (node.type) {
        "lesson" -> {
            val lesson = level?.lessons?.firstOrNull { it.id == node.id }
            if (lesson == null || lesson.words.isEmpty()) {
                "Vocabulário novo"
            } else {
                val examples = lesson.words.take(2).joinToString(", ") { it.en }
                "${lesson.words.size} palavras · $examples"
            }
        }
        "video" -> node.video?.title?.takeIf { it.isNotBlank() } ?: "Assista e compreenda"
        "scene_challenge" -> "${node.validScenes().size} cenas reais sem legenda"
        "minigame" -> "Revisão das palavras aprendidas"
        "dictation" -> "Ouça, escreva e acompanhe a transcrição"
        "podcast" -> "Ouça e acompanhe a transcrição"
        "exam" -> "Listening, Speaking, Reading e Writing"
        "challenge" -> "Use tudo que você aprendeu no nível"
        else -> ""
    }

/**
 * One trail card, following the approved Stitch list screen
 * ("Mimesis — Nível 0 · Primeiros passos"): tinted icon circle, full
 * title, short subtitle and state on the right — green check when done,
 * lock when still ahead, colored border + "Você está aqui" chip on the
 * current node.
 */
@Composable
private fun EnglishNodeCard(
    node: EnglishNode,
    subtitle: String,
    completed: Boolean,
    isNext: Boolean,
    onClick: () -> Unit,
) {
    val color = englishNodeColor(node.type)
    val future = !completed && !isNext
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(MaterialTheme.colorScheme.surface)
            .then(
                if (isNext) {
                    Modifier.border(1.5.dp, color, RoundedCornerShape(18.dp))
                } else {
                    Modifier.border(
                        1.dp,
                        MentorIaThemeDefaults.extended.cardBorder,
                        RoundedCornerShape(18.dp),
                    )
                },
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 16.dp),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = if (future) 0.14f else 0.22f)),
        ) {
            Icon(
                imageVector = englishNodeIcon(node.type),
                contentDescription = null,
                tint = if (future) color.copy(alpha = 0.55f) else color,
                modifier = Modifier.size(28.dp),
            )
        }
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            if (isNext) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(color.copy(alpha = 0.18f))
                        .padding(horizontal = 10.dp, vertical = 3.dp),
                ) {
                    Text(
                        "Você está aqui",
                        style = MaterialTheme.typography.labelSmall,
                        color = color,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
                Spacer(Modifier.height(6.dp))
            }
            Text(
                node.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = if (future) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onBackground
                },
            )
            if (subtitle.isNotBlank()) {
                Spacer(Modifier.height(2.dp))
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Spacer(Modifier.width(12.dp))
        when {
            completed -> Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(Teal.copy(alpha = 0.85f)),
            ) {
                Icon(
                    Icons.Rounded.Check,
                    contentDescription = "Concluído",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp),
                )
            }
            isNext -> Icon(
                Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = "Continuar",
                tint = color,
                modifier = Modifier.size(24.dp),
            )
            else -> Icon(
                Icons.Rounded.Lock,
                contentDescription = "Ainda não alcançado",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

/**
 * Level trail as a plain list of cards (approved Stitch screen),
 * replacing the old bottom-up zigzag blocks: header with the level
 * name, a summary card with CEFR seal, lesson/word counts and
 * progress, then every node of the level in order as its own card.
 * The bottom menu stays visible here and hides inside the nodes.
 */
@Composable
fun EnglishLevelMapScreen(
    levelNumber: Int,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onOpenNode: (Int, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    // Opening the trail always re-checks the server (forced), so newly
    // published blocks appear without closing the app.
    val course = rememberEnglishCourse(forceRefresh = true)
    val syncState by EnglishCourseStore.syncState.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val level: EnglishLevel? = course.levels.firstOrNull { it.number == levelNumber }
    val completed = progress.english.completedNodeIds.toSet()
    // Scene challenge placeholders without scenes stay out of the trail
    // and never block the nodes after them.
    val visibleNodes = level?.visibleNodes().orEmpty()
    val nextId = visibleNodes.firstOrNull { it.id !in completed }?.id
    val doneCount = visibleNodes.count { it.id in completed }
    val fraction = if (visibleNodes.isEmpty()) {
        0f
    } else {
        doneCount.toFloat() / visibleNodes.size
    }
    val lessonCount = visibleNodes.count { it.type == "lesson" }
    val wordCount = level?.lessons?.sumOf { it.words.size } ?: 0
    val listState = rememberLazyListState()
    var lockedNotice by remember { mutableStateOf<String?>(null) }
    val nextTitle = visibleNodes.firstOrNull { it.id == nextId }?.title

    // Open the list already scrolled to where the student stopped.
    LaunchedEffect(nextId, visibleNodes.size) {
        val index = visibleNodes.indexOfFirst { it.id == nextId }
        if (index > 2) {
            listState.scrollToItem(index + 2)
        }
    }

    LazyColumn(
        state = listState,
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 8.dp, bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") {
            EnglishHeader(
                title = "Nível $levelNumber · ${level?.title ?: ""}".trim(),
                subtitle = null,
                onBack = onBack,
            )
        }
        item(key = "summary") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .border(
                        1.dp,
                        MentorIaThemeDefaults.extended.cardBorder,
                        RoundedCornerShape(18.dp),
                    )
                    .padding(horizontal = 18.dp, vertical = 16.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (level != null) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(Gold.copy(alpha = 0.18f))
                                .border(1.dp, Gold.copy(alpha = 0.55f), RoundedCornerShape(50))
                                .padding(horizontal = 12.dp, vertical = 4.dp),
                        ) {
                            Text(
                                level.cefr,
                                style = MaterialTheme.typography.labelMedium,
                                color = Gold,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                    }
                    Text(
                        "$lessonCount aulas · $wordCount palavras",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        "${(fraction * 100).toInt()}%",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = BlueLight,
                    )
                }
                Spacer(Modifier.height(14.dp))
                LinearProgressIndicator(
                    progress = { fraction },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape),
                    color = BlueLight,
                    trackColor = MentorIaThemeDefaults.extended.cardBorder,
                    strokeCap = StrokeCap.Round,
                )
                val syncLabel = when {
                    syncState.updating -> "Atualizando conteúdo…"
                    syncState.lastFailed ->
                        "Sem conexão agora — mostrando o conteúdo salvo"
                    syncState.lastUpdatedMs > 0L -> {
                        val time = java.text.SimpleDateFormat(
                            "HH:mm", java.util.Locale("pt", "BR"),
                        ).format(java.util.Date(syncState.lastUpdatedMs))
                        "Conteúdo atualizado às $time"
                    }
                    else -> null
                }
                if (syncLabel != null) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        syncLabel,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
            }
        }
        lockedNotice?.let { notice ->
            item(key = "locked-notice") {
                Text(
                    notice,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 4.dp),
                )
            }
        }
        items(visibleNodes, key = { it.id }) { node ->
            val isCompleted = node.id in completed
            val isNext = node.id == nextId
            EnglishNodeCard(
                node = node,
                subtitle = englishNodeSubtitle(node, level),
                completed = isCompleted,
                isNext = isNext,
                onClick = {
                    if (isCompleted || isNext) {
                        lockedNotice = null
                        onOpenNode(levelNumber, node.id)
                    } else {
                        // Future node: never navigate into it early;
                        // point the student at what comes first.
                        lockedNotice = if (nextTitle != null) {
                            "Conclua \"$nextTitle\" para desbloquear este bloco."
                        } else {
                            "Conclua os blocos anteriores para desbloquear este."
                        }
                    }
                },
            )
        }
    }
}


private fun normalizeSpoken(text: String): String =
    text.lowercase().replace(Regex("[^a-z0-9 ]"), "").replace(Regex("\\s+"), " ").trim()

/**
 * Speak-and-check: Android speech recognition in en-US compares what the
 * student said with the expected word/phrase. Any failure (no permission,
 * no recognition service, no network) shows a clear message and never
 * blocks the lesson.
 */
/** State of one speak-and-check interaction, shared by the lesson cards. */
private class SpeakCheckState {
    var status by mutableStateOf<String?>(null)
    var listening by mutableStateOf(false)
    var correct by mutableStateOf(false)
    /** What recognition heard, or null when nothing was heard. */
    var heard by mutableStateOf<String?>(null)
    var start: () -> Unit = {}
}

@Composable
private fun rememberSpeakCheck(
    expected: String,
    accepted: Set<String>? = null,
): SpeakCheckState {
    val context = LocalContext.current
    val state = remember(expected) { SpeakCheckState() }

    fun startListening() {
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            state.status = "Reconhecimento de voz indisponível neste aparelho."
            return
        }
        val recognizer = SpeechRecognizer.createSpeechRecognizer(context)
        state.listening = true
        state.correct = false
        state.status = "Ouvindo… fale agora."
        recognizer.setRecognitionListener(object : RecognitionListener {
            override fun onResults(results: Bundle?) {
                state.listening = false
                val heard = results
                    ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    .orEmpty()
                val acceptedNorm = accepted
                    ?: setOf(normalizeSpoken(expected))
                state.heard = heard.firstOrNull()
                state.correct = heard.any {
                    normalizeReviewAnswer(it) in acceptedNorm ||
                        normalizeSpoken(it) == normalizeSpoken(expected)
                }
                state.status = when {
                    state.correct -> "Correto!"
                    heard.isNotEmpty() ->
                        "Você disse '${heard.first()}' — tente de novo"
                    else -> "Não entendi. Tente de novo."
                }
                recognizer.destroy()
            }

            override fun onError(error: Int) {
                state.listening = false
                state.status = when (error) {
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS ->
                        "Permissão de microfone negada."
                    SpeechRecognizer.ERROR_NETWORK,
                    SpeechRecognizer.ERROR_NETWORK_TIMEOUT,
                    SpeechRecognizer.ERROR_SERVER ->
                        "Sem conexão para reconhecer a voz. A aula continua normalmente."
                    SpeechRecognizer.ERROR_NO_MATCH,
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT ->
                        "Não entendi. Tente de novo, perto do microfone."
                    else -> "Não foi possível ouvir agora. Tente de novo."
                }
                recognizer.destroy()
            }

            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM,
            )
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US")
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 5)
        }
        runCatching { recognizer.startListening(intent) }.onFailure {
            state.listening = false
            state.status = "Não foi possível ouvir agora. Tente de novo."
            recognizer.destroy()
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        if (granted) {
            startListening()
        } else {
            state.status = "Permissão de microfone negada. A aula continua normalmente."
        }
    }

    state.start = {
        val granted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO,
        ) == PackageManager.PERMISSION_GRANTED
        if (granted) {
            startListening()
        } else {
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }
    return state
}

/**
 * Vocabulary lesson screen built to match the approved Stitch reference
 * (projects/2753891411711589479/screens/1d7b607cafe3411998d66f02c9d408f6):
 * sticky header with percent chip, progress bar, objective line, large
 * word cards with the example sentence inside each card (small audio
 * button beside the sentence), mouth tip box, speech feedback banner,
 * three rectangular action buttons (Ouvir / 0.5x / Falar) and the
 * Continuar button at the end of each step, in the scroll flow.
 * Practice guidance, 0-5 self-score and sources follow in the same
 * visual language. A-/A+ in the header scales the lesson text; the
 * preference is the same persisted fontScale used by regular lessons.
 */
internal data class LessonPalette(
    val background: Color,
    val cardTop: Color,
    val cardBottom: Color,
    val cardBorder: Color,
    val text: Color,
    val textVariant: Color,
    val outline: Color,
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val tertiary: Color,
    val tipBackground: Color,
    val track: Color,
)

@Composable
internal fun lessonPalette(): LessonPalette =
    if (MentorIaThemeDefaults.extended.isPureBlackDark) {
        // Exact colors from the Stitch reference HTML.
        LessonPalette(
            background = Color(0xFF0E0E0E),
            cardTop = Color(0xFF1F1F1F),
            cardBottom = Color(0xFF1B1B1B),
            cardBorder = Color(0xFF444654).copy(alpha = 0.6f),
            text = Color(0xFFE2E2E2),
            textVariant = Color(0xFFC4C5D6),
            outline = Color(0xFF8E90A0),
            primary = Color(0xFFB8C4FF),
            onPrimary = Color(0xFF002585),
            primaryContainer = Color(0xFF6B89FF),
            onPrimaryContainer = Color(0xFF001F75),
            secondary = Color(0xFF44E2CD),
            tertiary = Color(0xFFFFB77D),
            tipBackground = Color(0xFF0E0E0E).copy(alpha = 0.8f),
            track = Color(0xFF2A2A2A),
        )
    } else {
        LessonPalette(
            background = Color(0xFFE9ECF1),
            cardTop = Color(0xFFFFFFFF),
            cardBottom = Color(0xFFF7F9FC),
            cardBorder = Color(0xFFD2D8E2),
            text = Color(0xFF111318),
            textVariant = Color(0xFF5B6472),
            outline = Color(0xFF8A93A3),
            primary = Color(0xFF2563EB),
            onPrimary = Color.White,
            primaryContainer = Color(0xFF2563EB),
            onPrimaryContainer = Color.White,
            secondary = Color(0xFF0F766E),
            tertiary = Color(0xFFB45309),
            tipBackground = Color(0xFFF1F5F9),
            track = Color(0xFFDEE3EA),
        )
    }

@Composable
fun EnglishLessonScreen(
    levelNumber: Int,
    lessonId: String,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val level = course.levels.firstOrNull { it.number == levelNumber }
    val lessonIndex = level?.lessons?.indexOfFirst { it.id == lessonId } ?: -1
    val lesson = level?.lessons?.getOrNull(lessonIndex)
    val audio = rememberEnglishAudio()
    // Tappable pronunciation registry (31/12/2026); null until it loads,
    // and the lesson then works exactly as before.
    val pronunciation = rememberEnglishPronunciation()
    val scores = remember { mutableStateMapOf<String, Int>() }
    var finished by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val palette = lessonPalette()
    val userProgress by viewModel.progress.collectAsState()
    val fontScale = userProgress.fontScale
    val baseDensity = LocalDensity.current
    // Full lessons walk the approved steps: words, explanation, guided
    // practice (one item per step), dialogue/shadowing, self-score.
    val hasSteps = lesson?.explanationSection != null
    val practiceCount = lesson?.practice?.size ?: 0
    val totalSteps = if (hasSteps) 2 + practiceCount + 2 else 1
    var step by remember(lessonId) { mutableIntStateOf(0) }
    val progress = if (hasSteps) {
        (step + 1).toFloat() / totalSteps
    } else if (lesson == null || lesson.words.isEmpty()) {
        0f
    } else {
        scores.size.toFloat() / lesson.words.size
    }
    EnglishExitConfirmation(kind = "da aula", onExit = onBack)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(palette.background),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Sticky header: back, title, percent chip, progress bar.
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 8.dp, end = 16.dp, top = 12.dp, bottom = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(
                    onClick = { if (hasSteps && step > 0) step-- else onBack() },
                    modifier = Modifier.size(40.dp),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Voltar",
                        tint = palette.text,
                        modifier = Modifier.size(22.dp),
                    )
                }
                Spacer(Modifier.width(4.dp))
                Text(
                    text = if (lesson != null) {
                        "Aula ${lessonIndex + 1} · ${lesson.title}"
                    } else {
                        "Aula"
                    },
                    fontSize = 18.sp,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = palette.text,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                Spacer(Modifier.width(8.dp))
                // A-/A+: lesson text size, persisted with the progress.
                LessonFontButton(
                    label = "A−",
                    description = "Diminuir a fonte",
                    enabled = fontScale > 0.86f,
                    palette = palette,
                    onClick = { viewModel.adjustFontScale(-0.1f) },
                )
                Spacer(Modifier.width(6.dp))
                LessonFontButton(
                    label = "A+",
                    description = "Aumentar a fonte",
                    enabled = fontScale < 1.39f,
                    palette = palette,
                    onClick = { viewModel.adjustFontScale(0.1f) },
                )
                Spacer(Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(999.dp))
                        .background(palette.primary.copy(alpha = 0.10f))
                        .border(
                            1.dp,
                            palette.primary.copy(alpha = 0.20f),
                            RoundedCornerShape(999.dp),
                        )
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                ) {
                    Text(
                        text = "${(progress * 100).toInt()}%",
                        fontSize = 11.sp,
                        lineHeight = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = palette.primary,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(top = 4.dp, bottom = 12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(palette.track),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progress.coerceIn(0f, 1f))
                            .height(6.dp)
                            .clip(RoundedCornerShape(999.dp))
                            .background(palette.primary),
                    )
                }
            }

            // A-/A+ scales every sp text of the lesson content (all
            // steps) while dp layout stays put, so cards just grow.
            Box(modifier = Modifier.weight(1f)) {
            CompositionLocalProvider(
                LocalDensity provides Density(
                    density = baseDensity.density,
                    fontScale = baseDensity.fontScale * fontScale,
                ),
            ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .imePadding(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 8.dp,
                    bottom = 32.dp,
                ),
                verticalArrangement = Arrangement.spacedBy(24.dp),
            ) {
                if (lesson == null) {
                    item(key = "missing") {
                        Text(
                            "Aula em breve.",
                            color = palette.textVariant,
                            fontSize = 14.sp,
                        )
                    }
                } else {
                    if (lesson.goal.isNotBlank() && (!hasSteps || step == 0)) {
                        item(key = "objective") {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(bottom = 4.dp),
                            ) {
                                Icon(
                                    Icons.Rounded.TrackChanges,
                                    contentDescription = null,
                                    tint = palette.primary,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(Modifier.width(10.dp))
                                Text(
                                    lesson.goal,
                                    fontSize = 14.sp,
                                    lineHeight = 20.sp,
                                    color = palette.textVariant,
                                )
                            }
                        }
                    }
                    if (!hasSteps || step == 0) item(key = "words-title") {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                "Palavras novas",
                                fontSize = 14.sp,
                                lineHeight = 20.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = palette.textVariant,
                                modifier = Modifier.weight(1f),
                            )
                            Text(
                                "${lesson.words.size} itens",
                                fontSize = 11.sp,
                                lineHeight = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = palette.outline,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                    if (!hasSteps || step == 0) {
                        items(lesson.words, key = { it.id }) { word ->
                            LessonWordCard(word, audio, palette, pronunciation)
                        }
                    }
                    if (hasSteps && step == 1) {
                        item(key = "explanation-step") {
                            LessonExplanationStep(lesson, audio, palette, pronunciation)
                        }
                    }
                    if (hasSteps && step in 2 until 2 + practiceCount) {
                        item(key = "practice-step-$step") {
                            LessonPracticeStep(
                                lesson.practice[step - 2], palette, audio,
                                pronunciation,
                            )
                        }
                    }
                    if (hasSteps && step == 2 + practiceCount) {
                        item(key = "dialogue-step") {
                            LessonDialogueStep(lesson, audio, palette)
                        }
                    }
                    // Continuar lives at the END of each step, in the
                    // scroll flow after the content -- never floating.
                    // On the final step the Concluir button takes over.
                    if (!hasSteps || step < totalSteps - 1) {
                        item(key = "continue-step-$step") {
                            LessonContinueButton(palette) {
                                if (hasSteps) {
                                    step++
                                    scope.launch { listState.scrollToItem(0) }
                                } else {
                                    val explanationIndex =
                                        (if (lesson.goal.isNotBlank()) 1 else 0) +
                                            1 + lesson.words.size + 1
                                    scope.launch {
                                        listState.animateScrollToItem(explanationIndex)
                                    }
                                }
                            }
                        }
                    }
                    if (!hasSteps) {
                        item(key = "explanation") {
                            Column {
                                Text(
                                    "Como praticar",
                                    fontSize = 18.sp,
                                    lineHeight = 24.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = palette.text,
                                )
                                Spacer(Modifier.height(6.dp))
                                TappablePronunciationText(
                                    text = lesson.explanation,
                                    matcher = pronunciation,
                                    audio = audio,
                                    palette = palette,
                                    fontSize = 14.sp,
                                    lineHeight = 20.sp,
                                    color = palette.textVariant,
                                )
                            }
                        }
                    }
                    if (hasSteps && step == totalSteps - 1 &&
                        lesson.reviewChallenge.isNotBlank()
                    ) {
                        item(key = "review-challenge") {
                            Column {
                                Text(
                                    "REVISÃO E DESAFIO",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = palette.primary,
                                )
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    lesson.reviewChallenge,
                                    fontSize = 16.sp,
                                    lineHeight = 24.sp,
                                    color = palette.text,
                                )
                            }
                        }
                    }
                    if (!hasSteps || step == totalSteps - 1) item(key = "selfscore-title") {
                        Column {
                            Text(
                                "Quanto você aprendeu de cada palavra?",
                                fontSize = 18.sp,
                                lineHeight = 24.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = palette.text,
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "0 = não aprendi · 5 = domino",
                                fontSize = 12.sp,
                                lineHeight = 16.sp,
                                color = palette.textVariant,
                            )
                        }
                    }
                    if (!hasSteps || step == totalSteps - 1) items(lesson.words, key = { "score-${it.id}" }) { word ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    Brush.verticalGradient(
                                        listOf(palette.cardTop, palette.cardBottom),
                                    ),
                                )
                                .border(1.dp, palette.cardBorder, RoundedCornerShape(12.dp))
                                .padding(16.dp),
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        word.en,
                                        fontSize = 16.sp,
                                        lineHeight = 24.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = palette.text,
                                        modifier = Modifier.weight(1f),
                                    )
                                    PronunciationText(
                                        word.pronunciation,
                                        palette.primary,
                                        fontSize = 14.sp,
                                    )
                                }
                                Spacer(Modifier.height(12.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    (0..5).forEach { score ->
                                        val selected = scores[word.id] == score
                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(44.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(
                                                    if (selected) {
                                                        palette.primaryContainer
                                                    } else {
                                                        palette.track.copy(alpha = 0.55f)
                                                    },
                                                )
                                                .clickable { scores[word.id] = score },
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            Text(
                                                score.toString(),
                                                color = if (selected) {
                                                    palette.onPrimaryContainer
                                                } else {
                                                    palette.text
                                                },
                                                fontWeight = FontWeight.Bold,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if ((!hasSteps || step == totalSteps - 1) &&
                        lesson.hasSuggestedMaterial()
                    ) item(key = "suggested-material") {
                        EnglishSuggestedMaterialSection(lesson, palette)
                    }
                    // Fontes closes the content (after Material
                    // sugerido, per the approved Stitch screens);
                    // Concluir aula is the last thing on the lesson.
                    if (!hasSteps || step == totalSteps - 1) item(key = "finish") {
                        Column {
                            if (lesson.sources.isNotEmpty()) {
                                Text(
                                    "Fontes",
                                    fontSize = 14.sp,
                                    lineHeight = 20.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = palette.text,
                                )
                                Spacer(Modifier.height(4.dp))
                                lesson.sources.forEach { source ->
                                    Text(
                                        "• $source",
                                        fontSize = 12.sp,
                                        lineHeight = 16.sp,
                                        color = palette.textVariant,
                                    )
                                }
                                Spacer(Modifier.height(20.dp))
                            }
                            Button(
                                onClick = {
                                    viewModel.recordEnglishSelfScores(scores.toMap())
                                    viewModel.completeEnglishNode(lesson.id)
                                    finished = true
                                },
                                enabled = scores.size == lesson.words.size && !finished,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp),
                                shape = RoundedCornerShape(8.dp),
                            ) {
                                Text(
                                    if (finished) "Aula concluída" else "Concluir aula",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                )
                            }
                            if (finished) {
                                Spacer(Modifier.height(8.dp))
                                OutlinedButton(
                                    onClick = onBack,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(52.dp),
                                    shape = RoundedCornerShape(8.dp),
                                ) {
                                    Text("Voltar ao mapa")
                                }
                            }
                        }
                    }
                }
            }
            }
            }
        }
    }
}

/** Continuar at the end of a lesson step, in the scroll flow. */
@Composable
private fun LessonContinueButton(palette: LessonPalette, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(palette.primary)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                "Continuar",
                fontSize = 14.sp,
                lineHeight = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = palette.onPrimary,
                maxLines = 1,
                softWrap = false,
            )
            Spacer(Modifier.width(8.dp))
            Icon(
                Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                tint = palette.onPrimary,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}

/** Small A-/A+ chip in the lesson header. */
@Composable
private fun LessonFontButton(
    label: String,
    description: String,
    enabled: Boolean,
    palette: LessonPalette,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(palette.primary.copy(alpha = if (enabled) 0.10f else 0.04f))
            .border(
                1.dp,
                palette.primary.copy(alpha = if (enabled) 0.20f else 0.08f),
                CircleShape,
            )
            .clickable(enabled = enabled, onClick = onClick)
            .semantics { contentDescription = description },
        contentAlignment = Alignment.Center,
    ) {
        Text(
            label,
            fontSize = 13.sp,
            lineHeight = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = palette.primary.copy(alpha = if (enabled) 1f else 0.4f),
            maxLines = 1,
            softWrap = false,
        )
    }
}

/**
 * One word card exactly as in the Stitch reference: word, pronunciation,
 * translation, mouth tip box, example sentence with a small audio button
 * beside it, speech feedback banner and the Ouvir / 0.5x / Falar row.
 */
@Composable
private fun LessonWordCard(
    word: EnglishWord,
    audio: EnglishAudioPlayer,
    palette: LessonPalette,
    pronunciation: EnglishPronunciationMatcher?,
) {
    val speak = rememberSpeakCheck(word.en)
    // Registry audio wins when present (deduplicated robotic voice for
    // standalone words/phrases, 31/12/2026); the lesson's own audio is
    // the fallback. Tap and buttons play the same resolved file; slow
    // mode is the same file at 0.55x, as before.
    val wordAudio = pronunciation?.wordAudio(word.en) ?: word.audio
    val exampleAudio = pronunciation?.phraseAudio(word.example)
        ?: word.exampleAudio
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(
                Brush.verticalGradient(listOf(palette.cardTop, palette.cardBottom)),
            )
            .border(1.dp, palette.cardBorder, RoundedCornerShape(12.dp))
            .padding(20.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                TappableEnglishText(
                    text = word.en,
                    audioPath = wordAudio,
                    audio = audio,
                    fontSize = 32.sp,
                    lineHeight = 40.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-0.64).sp,
                    color = palette.text,
                )
                PronunciationText(
                    word.pronunciation,
                    palette.primary,
                    fontSize = 16.sp,
                )
                Text(
                    word.translation,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    color = palette.textVariant,
                    modifier = Modifier.padding(top = 2.dp),
                )
            }

            if (word.mouthTip.isNotBlank()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(palette.tipBackground)
                        .border(
                            1.dp,
                            palette.cardBorder.copy(alpha = 0.7f),
                            RoundedCornerShape(8.dp),
                        )
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        Icons.Rounded.RecordVoiceOver,
                        contentDescription = null,
                        tint = palette.primary,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        word.mouthTip,
                        fontSize = 12.sp,
                        lineHeight = 16.sp,
                        color = palette.textVariant,
                    )
                }
            }

            // Per-word explanation (uso, contexto, diferença, erro comum).
            if (word.usageNote.isNotBlank()) {
                TappablePronunciationText(
                    text = word.usageNote,
                    matcher = pronunciation,
                    audio = audio,
                    palette = palette,
                    fontSize = 13.sp,
                    lineHeight = 19.sp,
                    color = palette.textVariant,
                )
            }

            // Example sentence inside the card, small audio button beside it.
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(64.dp)
                        .background(palette.primary.copy(alpha = 0.4f)),
                )
                Spacer(Modifier.width(12.dp))
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    TappableEnglishText(
                        text = "“${word.example}”",
                        audioPath = exampleAudio,
                        audio = audio,
                        fontSize = 16.sp,
                        lineHeight = 24.sp,
                        fontStyle = FontStyle.Italic,
                        color = palette.text,
                        linkStart = 1,
                        linkEnd = 1 + word.example.length,
                    )
                    PronunciationText(
                        word.examplePronunciation,
                        palette.primary.copy(alpha = 0.9f),
                        fontSize = 12.sp,
                    )
                    Text(
                        word.exampleTranslation,
                        fontSize = 12.sp,
                        lineHeight = 16.sp,
                        color = palette.textVariant,
                    )
                }
                Spacer(Modifier.width(12.dp))
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(palette.primary.copy(alpha = 0.15f))
                        .border(
                            1.dp,
                            palette.primary.copy(alpha = 0.30f),
                            CircleShape,
                        )
                        .clickable { audio.play(exampleAudio, slow = false) },
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        Icons.Rounded.VolumeUp,
                        contentDescription = "Ouvir frase de exemplo",
                        tint = palette.primary,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }

            // Speech feedback banner, as in the reference.
            val status = speak.status
            if (status != null) {
                val bannerColor = when {
                    speak.correct -> palette.secondary
                    speak.listening -> palette.primary
                    else -> palette.tertiary
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(bannerColor.copy(alpha = 0.10f))
                        .border(
                            1.dp,
                            bannerColor.copy(alpha = 0.30f),
                            RoundedCornerShape(8.dp),
                        )
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            when {
                                speak.correct -> Icons.Rounded.CheckCircle
                                speak.listening -> Icons.Rounded.Mic
                                else -> Icons.Rounded.Info
                            },
                            contentDescription = null,
                            tint = bannerColor,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(Modifier.width(10.dp))
                        Text(
                            status,
                            fontSize = if (speak.correct) 14.sp else 12.sp,
                            lineHeight = if (speak.correct) 20.sp else 16.sp,
                            fontWeight = if (speak.correct) {
                                FontWeight.SemiBold
                            } else {
                                FontWeight.Normal
                            },
                            color = bannerColor,
                        )
                    }
                    if (!speak.correct && !speak.listening) {
                        Spacer(Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(palette.tertiary.copy(alpha = 0.15f))
                                .border(
                                    1.dp,
                                    palette.tertiary.copy(alpha = 0.40f),
                                    RoundedCornerShape(6.dp),
                                )
                                .clickable { audio.play(wordAudio, slow = true) }
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                        ) {
                            Text(
                                "Ouvir devagar",
                                fontSize = 11.sp,
                                lineHeight = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = palette.tertiary,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                }
            }

            // Ouvir / 0.5x / Falar action row.
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(palette.primary)
                        .clickable { audio.play(wordAudio, slow = false) },
                    contentAlignment = Alignment.Center,
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Rounded.VolumeUp,
                            contentDescription = null,
                            tint = palette.onPrimary,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            "Ouvir",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.onPrimary,
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .border(1.dp, palette.primary, RoundedCornerShape(8.dp))
                        .clickable { audio.play(wordAudio, slow = true) },
                    contentAlignment = Alignment.Center,
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Rounded.SlowMotionVideo,
                            contentDescription = null,
                            tint = palette.primary,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            "0.5x",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.primary,
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(palette.primaryContainer)
                        .clickable(enabled = !speak.listening) { speak.start() },
                    contentAlignment = Alignment.Center,
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Rounded.Mic,
                            contentDescription = null,
                            tint = palette.onPrimaryContainer,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (speak.listening) "Ouvindo…" else "Falar",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.onPrimaryContainer,
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                }
            }
        }
    }
}

/** "Ouça e escolha" minigame: no hearts, no punishment, objective evidence. */
@Composable
fun EnglishMinigameScreen(
    levelNumber: Int,
    nodeId: String,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val level = course.levels.firstOrNull { it.number == levelNumber }
    val audio = rememberEnglishAudio()
    // Only vocabulary already presented before this node in the progression.
    val nodeIndex = level?.nodes?.indexOfFirst { it.id == nodeId } ?: 0
    val presentedLessonIds = level?.nodes?.take(nodeIndex)
        ?.filter { it.type == "lesson" }?.map { it.id }?.toSet().orEmpty()
    val pool = remember(level, nodeId) {
        level?.lessons?.filter { it.id in presentedLessonIds }
            ?.flatMap { it.words }.orEmpty()
    }
    val rounds = remember(pool) { pool.shuffled().take(8) }
    var round by remember { mutableIntStateOf(0) }
    var selectedId by remember { mutableStateOf<String?>(null) }
    var confirmed by remember { mutableStateOf(false) }
    var correctCount by remember { mutableIntStateOf(0) }
    val finished = rounds.isEmpty() || round >= rounds.size

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp),
    ) {
        EnglishHeader("Ouça e escolha", null, onBack)
        Spacer(Modifier.height(16.dp))
        if (finished) {
            Text(
                if (rounds.isEmpty()) {
                    "Faça as aulas anteriores primeiro."
                } else {
                    "Você acertou $correctCount de ${rounds.size}."
                },
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {
                    if (rounds.isNotEmpty()) viewModel.completeEnglishNode(nodeId)
                    onBack()
                },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Voltar ao mapa")
            }
        } else {
            val target = rounds[round]
            val options = remember(round, target.id) {
                (listOf(target) + pool.filter { it.id != target.id }.shuffled().take(3))
                    .shuffled()
            }
            Text(
                "${round + 1} de ${rounds.size}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { (round + 1).toFloat() / rounds.size },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(CircleShape),
                color = Purple,
                trackColor = MentorIaThemeDefaults.extended.cardBorder,
                strokeCap = StrokeCap.Round,
            )
            Spacer(Modifier.height(28.dp))
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Box {
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .background(Purple)
                            .clickable { audio.play(target.audio, slow = false) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                Icons.Rounded.VolumeUp,
                                contentDescription = "Toque para ouvir",
                                tint = Color.White,
                                modifier = Modifier.size(40.dp),
                            )
                            Text(
                                "Toque para ouvir",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .offset(x = 10.dp, y = 10.dp)
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.background)
                            .border(1.5.dp, Purple, CircleShape)
                            .clickable { audio.play(target.audio, slow = true) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            "0.5x",
                            style = MaterialTheme.typography.labelMedium,
                            color = Purple,
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                }
            }
            Spacer(Modifier.height(28.dp))
            options.chunked(2).forEach { rowOptions ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    rowOptions.forEach { option ->
                        val isSelected = selectedId == option.id
                        val borderColor = when {
                            confirmed && option.id == target.id -> Color(0xFF2E9E5B)
                            confirmed && isSelected -> Color(0xFFD64545)
                            isSelected -> BlueLight
                            else -> MentorIaThemeDefaults.extended.cardBorder
                        }
                        EditorialCard(
                            modifier = Modifier.weight(1f),
                            borderColor = borderColor,
                            borderWidth = if (isSelected || confirmed) 2.dp else 1.dp,
                            onClick = if (!confirmed) {
                                { selectedId = option.id }
                            } else {
                                null
                            },
                        ) {
                            Column(Modifier.padding(14.dp)) {
                                Text(
                                    option.en,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                PronunciationText(option.pronunciation, BlueLight)
                            }
                        }
                    }
                    if (rowOptions.size == 1) Spacer(Modifier.weight(1f))
                }
                Spacer(Modifier.height(10.dp))
            }
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    if (!confirmed) {
                        val correct = selectedId == target.id
                        if (correct) correctCount++
                        viewModel.recordEnglishAnswer(target.id, correct)
                        confirmed = true
                    } else {
                        round++
                        selectedId = null
                        confirmed = false
                    }
                },
                enabled = selectedId != null,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(if (confirmed) "Próxima" else "Confirmar")
            }
        }
    }
}

/** Level challenge: short production task with a model answer to compare. */
@Composable
fun EnglishChallengeScreen(
    levelNumber: Int,
    nodeId: String,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val level = course.levels.firstOrNull { it.number == levelNumber }
    val node = level?.nodes?.firstOrNull { it.id == nodeId }
    var answer by remember { mutableStateOf("") }
    var revealed by remember { mutableStateOf(false) }
    EnglishExitConfirmation(kind = "do desafio", onExit = onBack)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 8.dp, bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") {
            EnglishHeader("Desafio do nível", "Nível $levelNumber", onBack)
        }
        if (node?.image != null) {
            item(key = "image") {
                AsyncImage(
                    model = "file:///android_asset/${node.image}",
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(16.dp)),
                )
            }
        }
        item(key = "task") {
            Column {
                Text(
                    "Apresente-se em inglês: cumprimente, diga seu nome, de onde você é " +
                        "e como está hoje. Escreva abaixo, do seu jeito.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(Modifier.height(14.dp))
                OutlinedTextField(
                    value = answer,
                    onValueChange = { answer = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .keepVisibleAboveKeyboard(),
                    minLines = 3,
                    placeholder = { Text("Hello! My name is...") },
                )
                Spacer(Modifier.height(14.dp))
                if (!revealed) {
                    Button(
                        onClick = { revealed = true },
                        enabled = answer.isNotBlank(),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Comparar com um modelo")
                    }
                } else {
                    EditorialCard(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                "Um modelo possível",
                                style = MaterialTheme.typography.labelMedium,
                                color = Gold,
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                "Hello! My name is Ana. I am from Brazil. " +
                                    "I am happy today. Thank you!",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            PronunciationText(
                                "re[l]ôu! mái nêim íz âna. ái êm f[r]âm b[r]â[z]íl. " +
                                    "ái êm répi tudêi. [f]ênk iú!",
                                BlueLight,
                            )
                        }
                    }
                    Spacer(Modifier.height(14.dp))
                    Button(
                        onClick = {
                            viewModel.completeEnglishNode(nodeId)
                            onBack()
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Concluir desafio")
                    }
                }
            }
        }
    }
}

/** Short placement test: recognition of common words, honest suggestion. */
@Composable
fun EnglishPlacementScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    onDone: () -> Unit = onBack,
) {
    val questions = remember {
        listOf(
            Triple("water", "água", listOf("água", "casa", "livro", "noite")),
            Triple("friend", "amigo(a)", listOf("professor(a)", "amigo(a)", "nome", "dia")),
            Triple("tomorrow", "amanhã", listOf("hoje", "ontem", "amanhã", "agora")),
            Triple("house", "casa", listOf("rua", "casa", "escola", "carro")),
            Triple("thank you", "obrigado(a)", listOf("desculpe", "por favor", "obrigado(a)", "adeus")),
            Triple("book", "livro", listOf("livro", "telefone", "comida", "tempo")),
            Triple("happy", "feliz", listOf("cansado", "feliz", "triste", "com fome")),
            Triple("night", "noite", listOf("manhã", "tarde", "noite", "semana")),
        )
    }
    var index by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    val finished = index >= questions.size

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp),
    ) {
        EnglishHeader("Nivelamento", null, onBack)
        Spacer(Modifier.height(20.dp))
        if (finished) {
            val suggested = if (score >= 7) 1 else 0
            Text(
                "Você acertou $score de ${questions.size}.",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                if (suggested == 0) {
                    "Comece pelo Nível 0: é a base que sustenta todo o resto."
                } else {
                    "Você já conhece a base. Pode começar pelo Nível 0 para firmar " +
                        "a pronúncia, ou pular direto quando os próximos níveis abrirem."
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(20.dp))
            Button(
                onClick = {
                    viewModel.recordEnglishPlacement(suggested, score)
                    onDone()
                },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Começar")
            }
        } else {
            val (word, correct, options) = questions[index]
            Text(
                "${index + 1} de ${questions.size}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(16.dp))
            Text(
                "O que significa \"$word\"?",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(Modifier.height(20.dp))
            options.forEach { option ->
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        if (option == correct) score++
                        index++
                    },
                ) {
                    Text(
                        option,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }
                Spacer(Modifier.height(10.dp))
            }
        }
    }
}

/**
 * Listening challenge ("desafio de escuta"): full audio player over the
 * episode audio (downloaded from the server, R2 primary / GitHub
 * fallback, cached on device — the same player as the dictation, in
 * Teal), English transcript highlighted word by word in real time from
 * the per-word timings, and the end report (understood score, hardest
 * words, optional full Portuguese text) stored for personalization.
 * podcast.audioUrl carries the relative server path
 * (e.g. content/english/audio/eng-l0-a1-escuta.mp3).
 */
@Composable
fun EnglishPodcastScreen(
    levelNumber: Int,
    nodeId: String,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val level = course.levels.firstOrNull { it.number == levelNumber }
    val node = level?.nodes?.firstOrNull { it.id == nodeId }
    val podcast = node?.podcast
    val context = LocalContext.current
    var understood by remember(nodeId) { mutableIntStateOf(-1) }
    var hardest by remember(nodeId) { mutableStateOf("") }
    var sawTranslation by remember(nodeId) { mutableStateOf(false) }

    // Full player over the episode audio, downloaded from the server
    // (R2 primary, GitHub fallback) and cached on device, exactly like
    // the dictation player. audioUrl is the relative server path.
    var player by remember(podcast?.audioUrl) { mutableStateOf<MediaPlayer?>(null) }
    var playing by remember(podcast?.audioUrl) { mutableStateOf(false) }
    var positionMs by remember(podcast?.audioUrl) { mutableLongStateOf(0L) }
    var durationMs by remember(podcast?.audioUrl) {
        mutableLongStateOf((podcast?.durationSeconds ?: 0) * 1000L)
    }
    var speed by remember(podcast?.audioUrl) { mutableFloatStateOf(1f) }
    var scrubbing by remember(podcast?.audioUrl) { mutableStateOf(false) }
    var loadFailed by remember(podcast?.audioUrl) { mutableStateOf(false) }
    var loadAttempt by remember(podcast?.audioUrl) { mutableIntStateOf(0) }

    LaunchedEffect(podcast?.audioUrl, loadAttempt) {
        val path = podcast?.audioUrl.orEmpty()
        if (path.isBlank()) return@LaunchedEffect
        loadFailed = false
        try {
            val cached = java.io.File(
                context.filesDir,
                "english-audio/${path.substringAfterLast('/')}",
            )
            if (!cached.exists() || cached.length() == 0L) {
                com.mss.mimesis.data.remote.GitHubContentClient()
                    .downloadToFile(path, cached)
            }
            val prepared = MediaPlayer().apply {
                setDataSource(cached.absolutePath)
                prepare()
            }
            if (isActive) {
                val preparedDuration = prepared.safeDurationMs()
                if (preparedDuration > 0) {
                    durationMs = preparedDuration
                }
                player = prepared
            } else {
                prepared.release()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            loadFailed = true
        }
    }

    DisposableEffect(player) {
        // Capture this instance: onDispose must release the player the
        // effect was created for, never a newer one.
        val mp = player
        mp?.setOnCompletionListener { completed ->
            playing = false
            val completedDuration = completed.safeDurationMs()
            if (completedDuration > 0) {
                positionMs = completedDuration
            }
        }
        onDispose {
            runCatching { mp?.stop() }
            mp?.release()
        }
    }
    LaunchedEffect(player) {
        val mp = player
        val mpDuration = mp?.safeDurationMs() ?: 0L
        if (mpDuration > 0) {
            durationMs = mpDuration
        }
        while (true) {
            val current = player
            if (current != null && playing && !scrubbing) {
                positionMs = runCatching { current.currentPosition.toLong() }
                    .getOrDefault(positionMs)
            }
            delay(100)
        }
    }

    fun togglePlay() {
        val mp = player ?: return
        if (playing) {
            runCatching { mp.pause() }
            playing = false
        } else {
            if (durationMs > 0 && positionMs >= durationMs - 200) {
                runCatching { mp.seekTo(0) }
                positionMs = 0
            }
            runCatching {
                mp.playbackParams = PlaybackParams().setSpeed(speed)
                mp.start()
            }.onSuccess { playing = true }
        }
    }

    fun seekBy(deltaMs: Long) {
        val mp = player ?: return
        val target = (positionMs + deltaMs).coerceIn(0L, durationMs.coerceAtLeast(0L))
        runCatching { mp.seekTo(target.toInt()) }
        positionMs = target
    }

    fun cycleSpeed() {
        speed = when (speed) {
            1f -> 0.75f
            0.75f -> 1.25f
            else -> 1f
        }
        if (playing) {
            runCatching {
                player?.playbackParams = PlaybackParams().setSpeed(speed)
            }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 8.dp, bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") {
            EnglishHeader(
                node?.title ?: "Desafio de escuta",
                "Escuta · Nível $levelNumber",
                onBack,
            )
        }
        if (podcast == null || podcast.audioUrl.isBlank()) {
            item(key = "soon") {
                Text(
                    "Este desafio de escuta chega em breve.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        } else {
            item(key = "instruction") {
                Text(
                    "Ouça o áudio acompanhando a transcrição: a palavra que " +
                        "está tocando fica destacada. Pode pausar e voltar " +
                        "quantas vezes quiser.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
            item(key = "player") {
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        if (player == null) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                if (loadFailed) {
                                    Text(
                                        "Não foi possível baixar o áudio. " +
                                            "Verifique a conexão.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.weight(1f),
                                    )
                                    Spacer(Modifier.width(12.dp))
                                    OutlinedButton(onClick = { loadAttempt++ }) {
                                        Text(
                                            "Tentar de novo",
                                            maxLines = 1,
                                            softWrap = false,
                                        )
                                    }
                                } else {
                                    CircularProgressIndicator(
                                        color = Teal,
                                        modifier = Modifier.size(22.dp),
                                    )
                                    Spacer(Modifier.width(12.dp))
                                    Text(
                                        "Baixando áudio…",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        } else {
                            Slider(
                                value = if (durationMs > 0) {
                                    (positionMs.toFloat() / durationMs).coerceIn(0f, 1f)
                                } else {
                                    0f
                                },
                                onValueChange = { fraction ->
                                    scrubbing = true
                                    positionMs = (fraction * durationMs).toLong()
                                },
                                onValueChangeFinished = {
                                    runCatching { player?.seekTo(positionMs.toInt()) }
                                    scrubbing = false
                                },
                                colors = SliderDefaults.colors(
                                    thumbColor = Teal,
                                    activeTrackColor = Teal,
                                    inactiveTrackColor = Teal.copy(alpha = 0.25f),
                                ),
                                modifier = Modifier.fillMaxWidth(),
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(
                                    formatPlayerTime(positionMs),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                Text(
                                    formatPlayerTime(durationMs),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Spacer(Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                IconButton(onClick = { seekBy(-5_000) }) {
                                    Icon(
                                        Icons.Rounded.Replay5,
                                        contentDescription = "Voltar 5 segundos",
                                        tint = Teal,
                                        modifier = Modifier.size(34.dp),
                                    )
                                }
                                Spacer(Modifier.width(14.dp))
                                Box(
                                    modifier = Modifier
                                        .size(68.dp)
                                        .clip(CircleShape)
                                        .background(Teal)
                                        .clickable { togglePlay() },
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        if (playing) {
                                            Icons.Rounded.Pause
                                        } else {
                                            Icons.Rounded.PlayArrow
                                        },
                                        contentDescription = if (playing) {
                                            "Pausar"
                                        } else {
                                            "Ouvir"
                                        },
                                        tint = Color.White,
                                        modifier = Modifier.size(36.dp),
                                    )
                                }
                                Spacer(Modifier.width(14.dp))
                                IconButton(onClick = { seekBy(5_000) }) {
                                    Icon(
                                        Icons.Rounded.Forward5,
                                        contentDescription = "Avançar 5 segundos",
                                        tint = Teal,
                                        modifier = Modifier.size(34.dp),
                                    )
                                }
                                Spacer(Modifier.width(14.dp))
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .border(1.5.dp, Teal, RoundedCornerShape(12.dp))
                                        .clickable { cycleSpeed() }
                                        .padding(horizontal = 10.dp, vertical = 6.dp),
                                ) {
                                    Text(
                                        when (speed) {
                                            0.75f -> "0.75x"
                                            1.25f -> "1.25x"
                                            else -> "1x"
                                        },
                                        style = MaterialTheme.typography.labelLarge,
                                        color = Teal,
                                        maxLines = 1,
                                        softWrap = false,
                                    )
                                }
                            }
                        }
                    }
                }
            }
            if (podcast.transcript.isNotEmpty()) {
                item(key = "transcript") {
                    EditorialCard(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                "Transcrição",
                                style = MaterialTheme.typography.labelMedium,
                                color = Teal,
                            )
                            Spacer(Modifier.height(6.dp))
                            val onBackground = MaterialTheme.colorScheme.onBackground
                            val futureColor = MaterialTheme.colorScheme
                                .onSurfaceVariant.copy(alpha = 0.55f)
                            // Word-by-word highlight from the timings:
                            // current word highlighted, already heard in
                            // the normal color, upcoming words dimmed.
                            // Words without timing (0..0) stay normal.
                            val annotated = buildAnnotatedString {
                                podcast.transcript.forEachIndexed { index, timed ->
                                    if (index > 0) append(" ")
                                    val current = positionMs in
                                        timed.startMillis until timed.endMillis
                                    val heard = timed.endMillis <= positionMs
                                    withStyle(
                                        SpanStyle(
                                            color = if (current || heard) {
                                                onBackground
                                            } else {
                                                futureColor
                                            },
                                            background = if (current) {
                                                Teal.copy(alpha = 0.35f)
                                            } else {
                                                Color.Transparent
                                            },
                                            fontWeight = if (current) {
                                                FontWeight.Bold
                                            } else {
                                                FontWeight.Normal
                                            },
                                        ),
                                    ) {
                                        append(timed.word)
                                    }
                                }
                            }
                            Text(
                                text = annotated,
                                fontSize = 18.sp,
                                lineHeight = 28.sp,
                                color = onBackground,
                            )
                        }
                    }
                }
            }
            item(key = "report") {
                Column {
                    Text(
                        "Quanto você entendeu?",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        (0..5).forEach { score ->
                            val selected = understood == score
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        if (selected) {
                                            Teal
                                        } else {
                                            MentorIaThemeDefaults.extended.cardBorder
                                                .copy(alpha = 0.35f)
                                        },
                                    )
                                    .clickable { understood = score },
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    score.toString(),
                                    color = if (selected) {
                                        Color.White
                                    } else {
                                        MaterialTheme.colorScheme.onBackground
                                    },
                                    fontWeight = FontWeight.Bold,
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(14.dp))
                    OutlinedTextField(
                        value = hardest,
                        onValueChange = { hardest = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .keepVisibleAboveKeyboard(),
                        label = { Text("Palavras mais difíceis") },
                        placeholder = { Text("Vírgula, espaço ou ponto") },
                    )
                    Spacer(Modifier.height(14.dp))
                    if (!sawTranslation) {
                        OutlinedButton(
                            onClick = { sawTranslation = true },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text("Ver o texto em português")
                        }
                    } else {
                        Text(
                            podcast.translationPt,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Spacer(Modifier.height(14.dp))
                    Button(
                        onClick = {
                            viewModel.recordEnglishPodcastReport(
                                com.mss.mimesis.data.model.EnglishPodcastReport(
                                    nodeId = nodeId,
                                    understoodScore = understood,
                                    hardestWords = parseNotedEnglishWords(
                                        input = hardest,
                                        knownWords = level?.lessons.orEmpty()
                                            .flatMap { it.words },
                                        extraKnownTexts = podcast.transcript
                                            .map { it.word },
                                    ).words,
                                    sawTranslation = sawTranslation,
                                    reportedAtMillis = System.currentTimeMillis(),
                                ),
                            )
                            onBack()
                        },
                        enabled = understood >= 0,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Concluir podcast")
                    }
                }
            }
        }
    }
}

private fun formatPlayerTime(millis: Long): String {
    val totalSeconds = (millis / 1000).coerceAtLeast(0)
    return "%d:%02d".format(totalSeconds / 60, totalSeconds % 60)
}

/**
 * Writing dictation challenge: full audio player (play/pause, seek,
 * back/forward 5s, speed), the student writes what they heard in a
 * notebook, reveals the transcript only on demand, notes the words they
 * got wrong, and those words are saved as writing difficulty in the
 * individual bank, feeding SRS personalization.
 */
@Composable
fun EnglishDictationScreen(
    levelNumber: Int,
    nodeId: String,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val level = course.levels.firstOrNull { it.number == levelNumber }
    val node = level?.nodes?.firstOrNull { it.id == nodeId }
    val dictation = node?.dictation
    val context = LocalContext.current

    var confirmingReveal by remember { mutableStateOf(false) }
    var revealed by remember { mutableStateOf(false) }
    var showTranslation by remember { mutableStateOf(false) }
    var wrongWordsText by remember { mutableStateOf("") }
    var finished by remember { mutableStateOf(false) }
    var savedWords by remember { mutableStateOf<List<String>>(emptyList()) }
    EnglishExitConfirmation(kind = "do desafio", onExit = onBack)

    // Full player over the dictation audio, downloaded from the server
    // (R2 primary, GitHub fallback) and cached on device.
    var player by remember(dictation?.audio) { mutableStateOf<MediaPlayer?>(null) }
    LaunchedEffect(dictation?.audio) {
        val path = dictation?.audio.orEmpty()
        if (path.isBlank()) return@LaunchedEffect
        runCatching {
            val cached = java.io.File(
                context.filesDir,
                "english-audio/${path.substringAfterLast('/')}",
            )
            if (!cached.exists() || cached.length() == 0L) {
                com.mss.mimesis.data.remote.GitHubContentClient()
                    .downloadToFile(path, cached)
            }
            player = MediaPlayer().apply {
                setDataSource(cached.absolutePath)
                prepare()
            }
        }
    }
    var playing by remember { mutableStateOf(false) }
    var positionMs by remember { mutableLongStateOf(0L) }
    var durationMs by remember {
        mutableLongStateOf((dictation?.durationSeconds ?: 0) * 1000L)
    }
    var speed by remember { mutableFloatStateOf(1f) }
    var scrubbing by remember { mutableStateOf(false) }

    DisposableEffect(player) {
        // Capture this instance: onDispose must release the player the
        // effect was created for, never a newer one.
        val mp = player
        mp?.setOnCompletionListener {
            playing = false
            positionMs = durationMs
        }
        onDispose {
            runCatching { mp?.stop() }
            runCatching { mp?.release() }
        }
    }
    LaunchedEffect(player) {
        val mp = player
        val mpDuration = mp?.safeDurationMs() ?: 0L
        if (mpDuration > 0) {
            durationMs = mpDuration
        }
        while (true) {
            val current = player
            if (current != null && playing && !scrubbing) {
                positionMs = runCatching { current.currentPosition.toLong() }
                    .getOrDefault(positionMs)
            }
            kotlinx.coroutines.delay(250)
        }
    }

    fun togglePlay() {
        val mp = player ?: return
        if (playing) {
            runCatching { mp.pause() }
            playing = false
        } else {
            if (durationMs > 0 && positionMs >= durationMs - 200) {
                runCatching { mp.seekTo(0) }
                positionMs = 0
            }
            runCatching {
                mp.playbackParams = PlaybackParams().setSpeed(speed)
                mp.start()
            }.onSuccess { playing = true }
        }
    }

    fun seekBy(deltaMs: Long) {
        val mp = player ?: return
        val target = (positionMs + deltaMs).coerceIn(0L, durationMs.coerceAtLeast(0L))
        runCatching { mp.seekTo(target.toInt()) }
        positionMs = target
    }

    fun cycleSpeed() {
        speed = when (speed) {
            1f -> 0.75f
            0.75f -> 1.25f
            else -> 1f
        }
        if (playing) {
            runCatching {
                player?.playbackParams = PlaybackParams().setSpeed(speed)
            }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 8.dp, bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") {
            EnglishHeader(
                node?.title ?: "Desafio",
                "Desafio · Nível $levelNumber",
                onBack,
            )
        }
        if (dictation == null || dictation.audio.isBlank() || player == null) {
            item(key = "soon") {
                Text(
                    "Este desafio chega em breve.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        } else {
            item(key = "instruction") {
                Text(
                    "Ouça o áudio e escreva no caderno tudo o que você ouvir. " +
                        "Pode pausar e voltar quantas vezes quiser.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
            item(key = "player") {
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Slider(
                            value = if (durationMs > 0) {
                                (positionMs.toFloat() / durationMs).coerceIn(0f, 1f)
                            } else {
                                0f
                            },
                            onValueChange = { fraction ->
                                scrubbing = true
                                positionMs = (fraction * durationMs).toLong()
                            },
                            onValueChangeFinished = {
                                runCatching { player?.seekTo(positionMs.toInt()) }
                                scrubbing = false
                            },
                            colors = SliderDefaults.colors(
                                thumbColor = Orange,
                                activeTrackColor = Orange,
                                inactiveTrackColor = Orange.copy(alpha = 0.25f),
                            ),
                            modifier = Modifier.fillMaxWidth(),
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                formatPlayerTime(positionMs),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Text(
                                formatPlayerTime(durationMs),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            IconButton(onClick = { seekBy(-5_000) }) {
                                Icon(
                                    Icons.Rounded.Replay5,
                                    contentDescription = "Voltar 5 segundos",
                                    tint = Orange,
                                    modifier = Modifier.size(34.dp),
                                )
                            }
                            Spacer(Modifier.width(14.dp))
                            Box(
                                modifier = Modifier
                                    .size(68.dp)
                                    .clip(CircleShape)
                                    .background(Orange)
                                    .clickable { togglePlay() },
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    if (playing) {
                                        Icons.Rounded.Pause
                                    } else {
                                        Icons.Rounded.PlayArrow
                                    },
                                    contentDescription = if (playing) "Pausar" else "Ouvir",
                                    tint = Color.White,
                                    modifier = Modifier.size(36.dp),
                                )
                            }
                            Spacer(Modifier.width(14.dp))
                            IconButton(onClick = { seekBy(5_000) }) {
                                Icon(
                                    Icons.Rounded.Forward5,
                                    contentDescription = "Avançar 5 segundos",
                                    tint = Orange,
                                    modifier = Modifier.size(34.dp),
                                )
                            }
                            Spacer(Modifier.width(14.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .border(1.5.dp, Orange, RoundedCornerShape(12.dp))
                                    .clickable { cycleSpeed() }
                                    .padding(horizontal = 10.dp, vertical = 6.dp),
                            ) {
                                Text(
                                    when (speed) {
                                        0.75f -> "0.75x"
                                        1.25f -> "1.25x"
                                        else -> "1x"
                                    },
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Orange,
                                    maxLines = 1,
                                    softWrap = false,
                                )
                            }
                        }
                    }
                }
            }
            item(key = "transcript") {
                Column {
                    if (!revealed && !confirmingReveal) {
                        OutlinedButton(
                            onClick = { confirmingReveal = true },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text("Ver transcrição")
                        }
                    } else if (!revealed) {
                        EditorialCard(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text(
                                    "Você já escreveu no caderno?",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onBackground,
                                )
                                Spacer(Modifier.height(12.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    OutlinedButton(
                                        onClick = { confirmingReveal = false },
                                        modifier = Modifier.weight(1f),
                                    ) {
                                        Text("Ainda não", maxLines = 1, softWrap = false)
                                    }
                                    Button(
                                        onClick = {
                                            confirmingReveal = false
                                            revealed = true
                                        },
                                        modifier = Modifier.weight(1f),
                                    ) {
                                        Text("Já escrevi", maxLines = 1, softWrap = false)
                                    }
                                }
                            }
                        }
                    } else {
                        EditorialCard(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text(
                                    "Transcrição",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Orange,
                                )
                                Spacer(Modifier.height(6.dp))
                                if (dictation.transcriptWords.isNotEmpty()) {
                                    // Live transcript: follows the audio
                                    // word by word (play/pause, ±5s and
                                    // scrubbing all move the highlight).
                                    val onBackground =
                                        MaterialTheme.colorScheme.onBackground
                                    val futureColor = MaterialTheme.colorScheme
                                        .onSurfaceVariant.copy(alpha = 0.55f)
                                    val annotated = buildAnnotatedString {
                                        dictation.transcriptWords
                                            .forEachIndexed { index, timed ->
                                                if (index > 0) append(" ")
                                                val timedWord =
                                                    timed.endMillis > timed.startMillis
                                                val current = timedWord &&
                                                    positionMs in (timed.startMillis until timed.endMillis)
                                                val heard = !timedWord ||
                                                    timed.endMillis <= positionMs
                                                withStyle(
                                                    SpanStyle(
                                                        color = if (current || heard) {
                                                            onBackground
                                                        } else {
                                                            futureColor
                                                        },
                                                        background = if (current) {
                                                            Orange.copy(alpha = 0.35f)
                                                        } else {
                                                            Color.Transparent
                                                        },
                                                        fontWeight = if (current) {
                                                            FontWeight.Bold
                                                        } else {
                                                            FontWeight.Normal
                                                        },
                                                    ),
                                                ) {
                                                    append(timed.word)
                                                }
                                            }
                                    }
                                    Text(
                                        text = annotated,
                                        fontSize = 18.sp,
                                        lineHeight = 28.sp,
                                        color = onBackground,
                                    )
                                } else {
                                    Text(
                                        dictation.transcript,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onBackground,
                                    )
                                }
                                if (dictation.translationPt.isNotBlank()) {
                                    Spacer(Modifier.height(12.dp))
                                    OutlinedButton(
                                        onClick = {
                                            showTranslation = !showTranslation
                                        },
                                        modifier = Modifier.fillMaxWidth(),
                                    ) {
                                        Text(
                                            if (showTranslation) {
                                                "Ocultar tradução"
                                            } else {
                                                "Traduzir"
                                            },
                                        )
                                    }
                                    if (showTranslation) {
                                        Spacer(Modifier.height(10.dp))
                                        Text(
                                            dictation.translationPt,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme
                                                .onSurfaceVariant,
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(Modifier.height(14.dp))
                        Text(
                            "Compare com o seu caderno e anote as palavras que você errou. " +
                                "Elas voltam nas suas revisões.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(Modifier.height(10.dp))
                        OutlinedTextField(
                            value = wrongWordsText,
                            onValueChange = { wrongWordsText = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .keepVisibleAboveKeyboard(),
                            label = { Text("Palavras que eu errei") },
                            placeholder = { Text("Vírgula, espaço ou ponto") },
                            enabled = !finished,
                        )
                        Spacer(Modifier.height(14.dp))
                        if (!finished) {
                            Button(
                                onClick = {
                                    // Robust parsing: commas, spaces, periods
                                    // or line breaks separate words, and a
                                    // misspelling still matches the known
                                    // word, which is saved in correct form.
                                    val parsed = parseNotedEnglishWords(
                                        input = wrongWordsText,
                                        knownWords = level?.lessons.orEmpty()
                                            .flatMap { it.words },
                                        extraKnownTexts = listOf(dictation.transcript),
                                    )
                                    savedWords = parsed.words
                                    viewModel.recordEnglishDictationReport(
                                        com.mss.mimesis.data.model
                                            .EnglishDictationReport(
                                                nodeId = nodeId,
                                                wrongWords = parsed.words,
                                                sawTranscript = true,
                                                reportedAtMillis =
                                                    System.currentTimeMillis(),
                                            ),
                                        parsed.wordIds,
                                    )
                                    finished = true
                                },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text("Concluir desafio")
                            }
                        } else {
                            Text(
                                if (savedWords.isNotEmpty()) {
                                    "Desafio concluído. Salvas como dificuldade " +
                                        "de escrita: ${savedWords.joinToString(", ")}."
                                } else {
                                    "Desafio concluído. Nenhuma palavra errada — ótimo!"
                                },
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color(0xFF2E9E5B),
                            )
                            Spacer(Modifier.height(12.dp))
                            Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                                Text("Voltar ao mapa")
                            }
                        }
                    }
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Approved Stitch screens (28/12/2026): lesson explanation, guided practice,
// dialogue/shadowing, level video, closing exam + result, level result and
// SRS review. Layouts follow the Stitch references element by element:
// dark background, large cards, percent/question chip, fixed footer button.
// ---------------------------------------------------------------------------

@Composable
private fun StepCard(
    palette: LessonPalette,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Brush.verticalGradient(listOf(palette.cardTop, palette.cardBottom)))
            .border(1.dp, palette.cardBorder, RoundedCornerShape(16.dp))
            .padding(20.dp),
    ) { content() }
}

@Composable
private fun StepTitle(eyebrow: String, title: String, palette: LessonPalette) {
    Column {
        Text(
            eyebrow,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = palette.primary,
            maxLines = 1,
            softWrap = false,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            title,
            fontSize = 28.sp,
            lineHeight = 34.sp,
            fontWeight = FontWeight.Bold,
            color = palette.text,
        )
    }
}

@Composable
private fun RoundAudioButton(
    palette: LessonPalette,
    size: androidx.compose.ui.unit.Dp = 52.dp,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(palette.primary.copy(alpha = 0.16f))
            .border(1.dp, palette.cardBorder, CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            Icons.Rounded.VolumeUp,
            contentDescription = "Ouvir",
            tint = palette.primary,
            modifier = Modifier.size(24.dp),
        )
    }
}

/** Explanation step, exactly as the approved Stitch screen. */
@Composable
private fun LessonExplanationStep(
    lesson: com.mss.mimesis.data.model.EnglishLesson,
    audio: EnglishAudioPlayer,
    palette: LessonPalette,
    pronunciation: EnglishPronunciationMatcher?,
) {
    val section = lesson.explanationSection ?: return
    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        StepTitle("EXPLICAÇÃO", section.title, palette)
        StepCard(palette) {
            Column {
                if (section.intro.isNotBlank()) {
                    TappablePronunciationText(
                        text = section.intro,
                        matcher = pronunciation,
                        audio = audio,
                        palette = palette,
                        fontSize = 16.sp,
                        lineHeight = 24.sp,
                        color = palette.textVariant,
                    )
                    Spacer(Modifier.height(10.dp))
                }
                section.rows.forEachIndexed { index, row ->
                    if (index > 0) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(palette.cardBorder),
                        )
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        TappableEnglishText(
                            text = row.en,
                            audioPath = pronunciation?.phraseAudio(row.en)
                                ?: row.audio,
                            audio = audio,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.primary,
                            maxLines = 1,
                            softWrap = false,
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            "→  ${row.translation}",
                            fontSize = 16.sp,
                            color = palette.textVariant,
                            modifier = Modifier.weight(1f),
                        )
                        RoundAudioButton(palette) {
                            audio.play(
                                pronunciation?.phraseAudio(row.en) ?: row.audio,
                                false,
                            )
                        }
                    }
                }
            }
        }
        if (section.caution.isNotBlank()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(palette.tertiary.copy(alpha = 0.08f))
                    .border(1.dp, palette.tertiary.copy(alpha = 0.55f), RoundedCornerShape(16.dp))
                    .padding(20.dp),
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Rounded.Info,
                            contentDescription = null,
                            tint = palette.tertiary,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            "Cuidado",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.tertiary,
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    TappablePronunciationText(
                        text = section.caution,
                        matcher = pronunciation,
                        audio = audio,
                        palette = palette,
                        fontSize = 16.sp,
                        lineHeight = 24.sp,
                        color = palette.textVariant,
                    )
                }
            }
        }
        section.example?.let { example ->
            StepCard(palette) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        TappableEnglishText(
                            text = example.en,
                            audioPath = pronunciation?.phraseAudio(example.en)
                                ?: example.audio,
                            audio = audio,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.text,
                        )
                        Spacer(Modifier.height(4.dp))
                        PronunciationText(example.pronunciation, palette.primary, 15.sp)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            example.translation,
                            fontSize = 15.sp,
                            color = palette.textVariant,
                        )
                    }
                    RoundAudioButton(palette, 60.dp) {
                        audio.play(
                            pronunciation?.phraseAudio(example.en)
                                ?: example.audio,
                            false,
                        )
                    }
                }
            }
        }
    }
}

/** Guided practice step with immediate feedback, as approved in Stitch. */
@Composable
private fun LessonPracticeStep(
    item: com.mss.mimesis.data.model.EnglishPracticeItem,
    palette: LessonPalette,
    audio: EnglishAudioPlayer,
    pronunciation: EnglishPronunciationMatcher?,
) {
    var selected by remember(item.sentence) { mutableIntStateOf(-1) }
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        StepTitle("PRÁTICA", item.title, palette)
        StepCard(palette) {
            Column {
                Text(
                    item.sentence,
                    fontSize = 26.sp,
                    lineHeight = 34.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = palette.text,
                )
                Spacer(Modifier.height(8.dp))
                PronunciationText(item.pronunciation, palette.primary, 16.sp)
                Spacer(Modifier.height(8.dp))
                Text(item.translation, fontSize = 16.sp, color = palette.textVariant)
            }
        }
        item.options.forEachIndexed { index, option ->
            val isSelected = selected == index
            val isCorrect = index == item.answerIndex
            val borderColor = when {
                isSelected && isCorrect -> palette.secondary
                isSelected -> Color(0xFFE5484D)
                else -> palette.cardBorder
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        if (isSelected && isCorrect) {
                            palette.secondary.copy(alpha = 0.12f)
                        } else {
                            palette.cardBottom
                        },
                    )
                    .border(1.dp, borderColor, RoundedCornerShape(14.dp))
                    .clickable { selected = index }
                    .padding(horizontal = 20.dp, vertical = 18.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        option,
                        fontSize = 18.sp,
                        color = palette.text,
                        modifier = Modifier.weight(1f),
                    )
                    if (isSelected && isCorrect) {
                        Icon(
                            Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = palette.secondary,
                        )
                    }
                }
            }
        }
        if (selected >= 0) {
            val correct = selected == item.answerIndex
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        (if (correct) palette.secondary else Color(0xFFE5484D))
                            .copy(alpha = 0.12f),
                    )
                    .border(
                        1.dp,
                        if (correct) palette.secondary else Color(0xFFE5484D),
                        RoundedCornerShape(14.dp),
                    )
                    .padding(horizontal = 18.dp, vertical = 16.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = if (correct) palette.secondary else Color(0xFFE5484D),
                    )
                    Spacer(Modifier.width(10.dp))
                    TappablePronunciationText(
                        text = if (correct) {
                            item.feedbackCorrect
                        } else {
                            item.feedbackWrong
                        },
                        matcher = pronunciation,
                        audio = audio,
                        palette = palette,
                        fontSize = 16.sp,
                        color = palette.text,
                    )
                }
            }
        }
    }
}

/** Dialogue + shadowing step, as approved in Stitch. */
@Composable
private fun LessonDialogueStep(
    lesson: com.mss.mimesis.data.model.EnglishLesson,
    audio: EnglishAudioPlayer,
    palette: LessonPalette,
) {
    val dialogue = lesson.dialogue ?: return
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        StepTitle("DIÁLOGO", dialogue.title, palette)
        dialogue.lines.forEach { line ->
            val right = line.side == "right"
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = if (right) Arrangement.End else Arrangement.Start,
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(if (right) 0.88f else 0.92f)
                        .clip(RoundedCornerShape(14.dp))
                        .background(
                            if (right) palette.primary.copy(alpha = 0.14f)
                            else palette.cardBottom,
                        )
                        .border(1.dp, palette.cardBorder, RoundedCornerShape(14.dp))
                        .padding(18.dp),
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                line.en,
                                fontSize = 19.sp,
                                lineHeight = 27.sp,
                                color = palette.text,
                            )
                            Spacer(Modifier.height(4.dp))
                            PronunciationText(line.pronunciation, palette.primary, 15.sp)
                            Spacer(Modifier.height(4.dp))
                            Text(
                                line.translation,
                                fontSize = 15.sp,
                                color = palette.textVariant,
                            )
                        }
                        Spacer(Modifier.width(10.dp))
                        RoundAudioButton(palette, 44.dp) { audio.play(line.audio, false) }
                    }
                }
            }
        }
        StepCard(palette) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(palette.track),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            Icons.Rounded.RecordVoiceOver,
                            contentDescription = null,
                            tint = palette.primary,
                        )
                    }
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(
                            "Repita junto",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.text,
                        )
                        Text(
                            "Ouça e fale junto, imitando o ritmo.",
                            fontSize = 15.sp,
                            color = palette.textVariant,
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(palette.primary)
                            .clickable { audio.play(dialogue.audio, false) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                tint = palette.onPrimary,
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                "Ouvir e repetir",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = palette.onPrimary,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .border(1.dp, palette.cardBorder, RoundedCornerShape(12.dp))
                            .clickable { audio.play(dialogue.audio, true) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            "0.5x lento",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.text,
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                }
            }
        }
    }
}

/** Shared header for the new screens: back, title, chip on the right. */
@Composable
private fun EnglishStepHeader(
    title: String,
    chip: String,
    palette: LessonPalette,
    chipColor: Color = palette.primary,
    onBack: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 8.dp, end = 16.dp, top = 12.dp, bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onBack, modifier = Modifier.size(40.dp)) {
            Icon(
                Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = "Voltar",
                tint = palette.text,
                modifier = Modifier.size(22.dp),
            )
        }
        Spacer(Modifier.width(4.dp))
        Text(
            title,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = palette.text,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
        )
        if (chip.isNotBlank()) {
            Spacer(Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(chipColor.copy(alpha = 0.14f))
                    .border(1.dp, chipColor.copy(alpha = 0.45f), RoundedCornerShape(999.dp))
                    .padding(horizontal = 12.dp, vertical = 5.dp),
            ) {
                Text(
                    chip,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = chipColor,
                    maxLines = 1,
                    softWrap = false,
                )
            }
        }
    }
}

@Composable
private fun EnglishFooterButton(
    label: String,
    palette: LessonPalette,
    background: Color = palette.primary,
    contentColor: Color = palette.onPrimary,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(if (enabled) background else background.copy(alpha = 0.35f))
            .then(if (enabled) Modifier.clickable(onClick = onClick) else Modifier),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            label,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = contentColor,
            maxLines = 1,
            softWrap = false,
        )
    }
}

/**
 * Official YouTube embed for the English video nodes. Uses the same
 * proven page structure as the lesson videos tab (viewport meta and
 * html/body/iframe at 100% — without them the iframe collapses and the
 * player area stays black), plus a visible loading state and an error
 * state with retry, so the player area is never silently empty.
 *
 * Scene challenge mode ([clipStartSeconds]/[clipEndSeconds] set): the
 * same embed, driven through the official IFrame Player API so one
 * player serves the whole scene queue — each [playRequest] increment
 * loads/seeks the current excerpt and a watcher pauses exactly at its
 * end, so the student never hears past the cut. Captions start off.
 */
@Composable
internal fun EnglishYouTubePlayer(
    youtubeId: String,
    palette: LessonPalette,
    clipStartSeconds: Double? = null,
    clipEndSeconds: Double? = null,
    playRequest: Int = 0,
    fillHeight: Boolean = false,
) {
    val context = LocalContext.current
    val clipMode = clipStartSeconds != null && clipEndSeconds != null &&
        clipEndSeconds > clipStartSeconds
    // In clip mode the WebView survives scene changes (single player for
    // the queue); in video mode each video gets its own, as before.
    val playerKey = if (clipMode) "scene-clip" else youtubeId
    var attempt by remember(playerKey) { mutableIntStateOf(0) }
    var loading by remember(playerKey, attempt) { mutableStateOf(true) }
    var failed by remember(playerKey, attempt) { mutableStateOf(false) }
    var pageReady by remember(playerKey, attempt) { mutableStateOf(false) }
    var webViewRef by remember(playerKey) {
        mutableStateOf<android.webkit.WebView?>(null)
    }

    LaunchedEffect(playerKey, attempt) {
        delay(20_000)
        if (loading) {
            loading = false
            failed = true
        }
    }

    // Sends the current scene to the embed. Runs again when the page
    // finishes loading or the WebView is recreated (retry), so a scene
    // request is never lost while the player is still starting; the
    // page itself queues it until the IFrame API reports ready.
    LaunchedEffect(webViewRef, pageReady, playRequest) {
        if (!clipMode || !pageReady || playRequest == 0) return@LaunchedEffect
        if (!Regex("[A-Za-z0-9_-]{6,20}").matches(youtubeId)) {
            return@LaunchedEffect
        }
        val start = clipStartSeconds ?: return@LaunchedEffect
        val end = clipEndSeconds ?: return@LaunchedEffect
        val startText = String.format(java.util.Locale.US, "%.3f", start)
        val endText = String.format(java.util.Locale.US, "%.3f", end)
        webViewRef?.evaluateJavascript(
            "if (window.playScene) { playScene('$youtubeId', $startText, $endText); }",
            null,
        )
    }

    Box(
        modifier = Modifier
            .then(
                if (fillHeight) {
                    Modifier.fillMaxSize()
                } else {
                    Modifier.fillMaxWidth().aspectRatio(16f / 9f)
                },
            )
            .clip(RoundedCornerShape(16.dp))
            .background(Color.Black),
        contentAlignment = Alignment.Center,
    ) {
        if (!failed) {
            key(playerKey, attempt) {
                androidx.compose.ui.viewinterop.AndroidView(
                    modifier = Modifier.fillMaxSize(),
                    factory = { ctx ->
                        val clipStartText = String.format(
                            java.util.Locale.US, "%.3f", clipStartSeconds ?: 0.0,
                        )
                        val clipEndText = String.format(
                            java.util.Locale.US, "%.3f", clipEndSeconds ?: 0.0,
                        )
                        android.webkit.WebView(ctx).apply {
                            layoutParams = android.view.ViewGroup.LayoutParams(
                                android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                                android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                            )
                            setBackgroundColor(android.graphics.Color.BLACK)
                            settings.javaScriptEnabled = true
                            settings.domStorageEnabled = true
                            settings.mediaPlaybackRequiresUserGesture = false
                            settings.loadWithOverviewMode = true
                            settings.useWideViewPort = true
                            webChromeClient = android.webkit.WebChromeClient()
                            webViewClient = object : android.webkit.WebViewClient() {
                                override fun onPageFinished(
                                    view: android.webkit.WebView?,
                                    url: String?,
                                ) {
                                    loading = false
                                    pageReady = true
                                }

                                override fun onReceivedError(
                                    view: android.webkit.WebView?,
                                    request: android.webkit.WebResourceRequest?,
                                    error: android.webkit.WebResourceError?,
                                ) {
                                    if (request?.isForMainFrame == true) {
                                        loading = false
                                        failed = true
                                    }
                                }
                            }
                            loadDataWithBaseURL(
                                "https://www.youtube-nocookie.com",
                                if (clipMode) {
                                    // Official IFrame Player API embed:
                                    // playScene loads/seeks each excerpt
                                    // of the queue in this same player and
                                    // the watcher pauses at its end.
                                    """
                                    <!DOCTYPE html>
                                    <html>
                                    <head>
                                      <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
                                      <style>
                                        html, body { margin: 0; padding: 0; width: 100%; height: 100%; background: #000000; overflow: hidden; }
                                        #player, iframe { border: 0; width: 100%; height: 100%; display: block; }
                                      </style>
                                    </head>
                                    <body>
                                      <div id="player"></div>
                                      <script src="https://www.youtube.com/iframe_api"></script>
                                      <script>
                                        var player = null;
                                        var playerReady = false;
                                        var pendingScene = null;
                                        var sceneEndAt = null;
                                        var currentVideoId = '$youtubeId';
                                        function playScene(videoId, start, end) {
                                          if (!playerReady || !player) {
                                            pendingScene = { id: videoId, start: start, end: end };
                                            return;
                                          }
                                          sceneEndAt = end;
                                          if (currentVideoId === videoId) {
                                            player.seekTo(start, true);
                                            player.playVideo();
                                          } else {
                                            currentVideoId = videoId;
                                            player.loadVideoById({
                                              videoId: videoId,
                                              startSeconds: start,
                                              endSeconds: end
                                            });
                                          }
                                        }
                                        function onYouTubeIframeAPIReady() {
                                          player = new YT.Player('player', {
                                            width: '100%',
                                            height: '100%',
                                            videoId: '$youtubeId',
                                            playerVars: {
                                              rel: 0,
                                              modestbranding: 1,
                                              playsinline: 1,
                                              cc_load_policy: 0,
                                              iv_load_policy: 3,
                                              start: $clipStartText,
                                              end: $clipEndText
                                            },
                                            events: {
                                              onReady: function() {
                                                playerReady = true;
                                                if (pendingScene) {
                                                  var scene = pendingScene;
                                                  pendingScene = null;
                                                  playScene(scene.id, scene.start, scene.end);
                                                }
                                              }
                                            }
                                          });
                                          setInterval(function() {
                                            if (player && playerReady && sceneEndAt !== null &&
                                                player.getPlayerState && player.getPlayerState() === 1 &&
                                                player.getCurrentTime() >= sceneEndAt) {
                                              player.pauseVideo();
                                            }
                                          }, 200);
                                        }
                                      </script>
                                    </body>
                                    </html>
                                    """.trimIndent()
                                } else {
                                    """
                                    <!DOCTYPE html>
                                    <html>
                                    <head>
                                      <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
                                      <style>
                                        html, body { margin: 0; padding: 0; width: 100%; height: 100%; background: #000000; overflow: hidden; }
                                        iframe { border: 0; width: 100%; height: 100%; display: block; }
                                      </style>
                                    </head>
                                    <body>
                                      <iframe
                                        src="https://www.youtube-nocookie.com/embed/$youtubeId?rel=0&modestbranding=1&playsinline=1"
                                        title="YouTube video player"
                                        referrerpolicy="strict-origin-when-cross-origin"
                                        allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share; fullscreen"
                                        allowfullscreen>
                                      </iframe>
                                    </body>
                                    </html>
                                    """.trimIndent()
                                },
                                "text/html",
                                "utf-8",
                                null,
                            )
                            webViewRef = this
                        }
                    },
                    onRelease = { webView ->
                        if (webViewRef === webView) webViewRef = null
                        webView.stopLoading()
                        webView.loadUrl("about:blank")
                        webView.destroy()
                    },
                )
            }
        }
        if (loading && !failed) {
            CircularProgressIndicator(color = if (clipMode) palette.primary else Coral)
        }
        if (failed) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.padding(20.dp),
            ) {
                Text(
                    "Não foi possível carregar o vídeo. Verifique a internet.",
                    color = Color.White,
                    fontSize = 15.sp,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = { attempt++ }) {
                        Text("Tentar de novo")
                    }
                    // No "open on YouTube" in scene mode: the full video
                    // would give away the transcript before the reveal.
                    if (!clipMode) OutlinedButton(
                        onClick = {
                            runCatching {
                                context.startActivity(
                                    Intent(
                                        Intent.ACTION_VIEW,
                                        Uri.parse(
                                            "https://www.youtube.com/watch?v=$youtubeId",
                                        ),
                                    ),
                                )
                            }
                        },
                    ) {
                        Text("Abrir no YouTube", color = Color.White)
                    }
                }
            }
        }
    }
}

/**
 * Level video node, exactly as the approved Stitch screen: words before
 * watching, official YouTube embed, comprehension question after.
 * Coral is the video node color.
 */
@Composable
fun EnglishVideoScreen(
    levelNumber: Int,
    nodeId: String,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val level = course.levels.firstOrNull { it.number == levelNumber }
    val node = level?.nodes?.firstOrNull { it.id == nodeId }
    val video = node?.video
    val audio = rememberEnglishAudio()
    val palette = lessonPalette()
    var selected by remember(nodeId) { mutableIntStateOf(-1) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(palette.background),
    ) {
        EnglishStepHeader(
            title = "Vídeo · ${video?.theme ?: ""}",
            chip = "Nível $levelNumber",
            palette = palette,
            chipColor = Coral,
            onBack = onBack,
        )
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .imePadding(),
            contentPadding = PaddingValues(
                start = 16.dp, end = 16.dp, top = 8.dp,
                bottom = GlassBarBottomPadding + 76.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            if (video == null) {
                item(key = "missing") {
                    Text("Vídeo em breve.", color = palette.textVariant, fontSize = 14.sp)
                }
            } else {
                item(key = "before") {
                    Text(
                        "Antes de assistir",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.textVariant,
                    )
                }
                items(video.words, key = { it.en }) { word ->
                    StepCard(palette) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        word.en,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = palette.text,
                                    )
                                    Spacer(Modifier.width(10.dp))
                                    PronunciationText(
                                        word.pronunciation, palette.primary, 15.sp,
                                    )
                                }
                                Spacer(Modifier.height(2.dp))
                                Text(
                                    word.translation,
                                    fontSize = 15.sp,
                                    color = palette.textVariant,
                                )
                            }
                            RoundAudioButton(palette, 56.dp) {
                                audio.play(word.audio, false)
                            }
                            Spacer(Modifier.width(10.dp))
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .border(1.dp, palette.cardBorder, CircleShape)
                                    .clickable { audio.play(word.audio, true) },
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    "0.5x",
                                    fontSize = 14.sp,
                                    color = palette.textVariant,
                                    maxLines = 1,
                                    softWrap = false,
                                )
                            }
                        }
                    }
                }
                item(key = "player") {
                    Column {
                        EnglishYouTubePlayer(
                            youtubeId = video.youtubeId,
                            palette = palette,
                        )
                        Spacer(Modifier.height(14.dp))
                        Text(
                            video.title,
                            fontSize = 24.sp,
                            lineHeight = 30.sp,
                            fontWeight = FontWeight.Bold,
                            color = palette.text,
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            video.channel,
                            fontSize = 15.sp,
                            color = palette.textVariant,
                        )
                    }
                }
                item(key = "question") {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            "Você entendeu?",
                            fontSize = 16.sp,
                            color = palette.textVariant,
                        )
                        Text(
                            video.question,
                            fontSize = 20.sp,
                            lineHeight = 28.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.text,
                        )
                        video.options.forEachIndexed { index, option ->
                            val isSelected = selected == index
                            val isCorrect = index == video.answerIndex
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(palette.cardBottom)
                                    .border(
                                        1.dp,
                                        when {
                                            isSelected && isCorrect -> palette.secondary
                                            isSelected -> Color(0xFFE5484D)
                                            else -> palette.cardBorder
                                        },
                                        RoundedCornerShape(14.dp),
                                    )
                                    .clickable { selected = index }
                                    .padding(horizontal = 20.dp, vertical = 18.dp),
                            ) {
                                Text(option, fontSize = 17.sp, color = palette.text)
                            }
                        }
                    }
                }
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = 16.dp, end = 16.dp,
                    bottom = GlassBarBottomPadding - 16.dp,
                ),
        ) {
            EnglishFooterButton(
                label = "Concluir vídeo",
                palette = palette,
                background = Coral.copy(alpha = 0.85f),
                contentColor = Color(0xFF4A0E0A),
                enabled = selected >= 0,
            ) {
                viewModel.completeEnglishNode(nodeId)
                onBack()
            }
        }
    }
}

/**
 * Scene challenge ("Desafio de cenas"), one node per lesson, exactly as
 * the approved Stitch screens (entrada, cena, compare e aprenda; light
 * and dark) with Marcos's corrections: the player is the official
 * YouTube embed above (single player, excerpt queue, pause at each cut),
 * the final screen uses the app default background in both themes, and
 * the writing field flexes with the keyboard so the action buttons stay
 * fixed and visible. The student watches without captions, writes what
 * they understood, and only at the end compares with the transcript and
 * translation of each scene.
 */
@Composable
fun EnglishSceneChallengeScreen(
    levelNumber: Int,
    nodeId: String,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val level = course.levels.firstOrNull { it.number == levelNumber }
    val node = level?.nodes?.firstOrNull { it.id == nodeId }
    val scenes = node?.validScenes().orEmpty()
    val palette = lessonPalette()
    val lessonTitle = node?.sceneChallenge?.lessonTitle
        ?.takeIf { it.isNotBlank() }
        ?: node?.title?.substringAfter("·", "")?.trim().orEmpty()

    // 0 = entrada, 1 = cenas, 2 = compare e aprenda.
    var phase by remember(nodeId) { mutableIntStateOf(0) }
    var sceneIndex by remember(nodeId) { mutableIntStateOf(0) }
    var playRequest by remember(nodeId) { mutableIntStateOf(0) }
    var answers by remember(nodeId, scenes.size) {
        mutableStateOf(List(scenes.size) { "" })
    }
    // First card starts revealed, as in the approved final screen.
    var revealed by remember(nodeId) { mutableStateOf(setOf(0)) }
    var translationShown by remember(nodeId) {
        mutableStateOf(emptySet<Int>())
    }

    fun goToScene(index: Int) {
        sceneIndex = index.coerceIn(0, maxOf(0, scenes.size - 1))
        playRequest++
    }

    fun back() {
        when {
            phase == 2 -> {
                phase = 1
                goToScene(scenes.size - 1)
            }
            phase == 1 && sceneIndex > 0 -> goToScene(sceneIndex - 1)
            phase == 1 -> phase = 0
            else -> onBack()
        }
    }
    EnglishExitConfirmation(kind = "do desafio", onExit = onBack)

    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .background(palette.background),
    ) {
        when {
            scenes.isEmpty() -> {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 8.dp, end = 20.dp, top = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.size(40.dp)) {
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Voltar",
                            tint = palette.text,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                    Text(
                        "Desafio de cenas",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.text,
                    )
                }
                Text(
                    "Este desafio chega em breve.",
                    fontSize = 15.sp,
                    color = palette.textVariant,
                    modifier = Modifier.padding(20.dp),
                )
            }

            phase == 0 -> {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 8.dp, end = 20.dp, top = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.size(40.dp)) {
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Voltar",
                            tint = palette.text,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                    Text(
                        "Inglês · Nível $levelNumber",
                        fontSize = 13.sp,
                        color = palette.textVariant,
                    )
                }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                ) {
                    Spacer(Modifier.height(28.dp))
                    Text(
                        "Desafio de cenas",
                        fontSize = 32.sp,
                        lineHeight = 38.sp,
                        fontWeight = FontWeight.Bold,
                        color = palette.text,
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        if (lessonTitle.isBlank()) {
                            "${scenes.size} cenas reais com o que você viu na aula"
                        } else {
                            "${scenes.size} cenas reais com o que você viu " +
                                "na aula: $lessonTitle"
                        },
                        fontSize = 16.sp,
                        lineHeight = 24.sp,
                        color = palette.textVariant,
                    )
                    Spacer(Modifier.height(24.dp))
                    StepCard(palette) {
                        Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
                            listOf(
                                Icons.Rounded.SlowMotionVideo to
                                    "Assista sem legenda",
                                Icons.Rounded.Edit to
                                    "Escreva o que você entendeu",
                                Icons.Rounded.CheckCircle to
                                    "Compare com o que foi falado",
                            ).forEach { (icon, label) ->
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .background(
                                                palette.primary.copy(alpha = 0.12f),
                                            ),
                                    ) {
                                        Icon(
                                            icon,
                                            contentDescription = null,
                                            tint = palette.primary,
                                            modifier = Modifier.size(20.dp),
                                        )
                                    }
                                    Spacer(Modifier.width(14.dp))
                                    Text(
                                        label,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = palette.text,
                                    )
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        scenes.take(5).forEach { scene ->
                            Box(
                                modifier = Modifier
                                    .size(width = 54.dp, height = 72.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(palette.cardBottom)
                                    .border(
                                        1.dp,
                                        palette.cardBorder,
                                        RoundedCornerShape(12.dp),
                                    ),
                            ) {
                                AsyncImage(
                                    model = "https://i.ytimg.com/vi/" +
                                        "${scene.videoId}/hqdefault.jpg",
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop,
                                )
                            }
                        }
                    }
                    Spacer(Modifier.weight(1f))
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                ) {
                    EnglishFooterButton(
                        label = "Começar o desafio",
                        palette = palette,
                    ) {
                        phase = 1
                        goToScene(0)
                    }
                }
                Text(
                    "Cenas de vídeos públicos do YouTube",
                    fontSize = 12.sp,
                    color = palette.textVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp, bottom = 18.dp),
                )
            }

            phase == 1 -> {
                val currentIndex = sceneIndex.coerceIn(0, scenes.lastIndex)
                val scene = scenes[currentIndex]
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 8.dp, end = 20.dp, top = 12.dp, bottom = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(onClick = { back() }, modifier = Modifier.size(40.dp)) {
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Voltar",
                            tint = palette.text,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Desafio de cenas",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.text,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            if (lessonTitle.isBlank()) {
                                "Inglês · Nível $levelNumber"
                            } else {
                                "Inglês · Nível $levelNumber · $lessonTitle"
                            },
                            fontSize = 12.sp,
                            color = palette.textVariant,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Text(
                        "Cena ${currentIndex + 1} de ${scenes.size}",
                        fontSize = 13.sp,
                        color = palette.textVariant,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / scenes.size },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp),
                    color = palette.primary,
                    trackColor = palette.track,
                    strokeCap = StrokeCap.Round,
                )
                // Player + field share the space above the fixed buttons:
                // with the keyboard open both shrink instead of pushing
                // "Repetir cena" / "Próxima cena" off screen.
                androidx.compose.foundation.layout.BoxWithConstraints(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp, top = 16.dp),
                ) {
                    val playerHeight = minOf(
                        maxWidth * 0.5625f,
                        maxHeight * 0.45f,
                    )
                    Column(modifier = Modifier.fillMaxSize()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(playerHeight),
                        ) {
                            EnglishYouTubePlayer(
                                youtubeId = scene.videoId,
                                palette = palette,
                                clipStartSeconds = scene.startSeconds,
                                clipEndSeconds = scene.endSeconds,
                                playRequest = playRequest,
                                fillHeight = true,
                            )
                            Box(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(10.dp)
                                    .clip(RoundedCornerShape(999.dp))
                                    .background(Color.Black.copy(alpha = 0.55f))
                                    .padding(horizontal = 10.dp, vertical = 4.dp),
                            ) {
                                Text(
                                    "Sem legenda",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color.White,
                                    maxLines = 1,
                                    softWrap = false,
                                )
                            }
                        }
                        Spacer(Modifier.height(14.dp))
                        Text(
                            "O que você entendeu?",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = palette.text,
                        )
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = answers.getOrElse(currentIndex) { "" },
                            onValueChange = { text ->
                                answers = answers.toMutableList().also { list ->
                                    if (currentIndex in list.indices) {
                                        list[currentIndex] = text
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            placeholder = {
                                Text("Escreva em inglês o que você entendeu")
                            },
                            shape = RoundedCornerShape(16.dp),
                            textStyle = MaterialTheme.typography.bodyLarge.copy(
                                fontSize = 17.sp,
                                lineHeight = 24.sp,
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = palette.cardTop,
                                unfocusedContainerColor = palette.cardTop,
                                focusedBorderColor = palette.primary,
                                unfocusedBorderColor = palette.cardBorder,
                                focusedTextColor = palette.text,
                                unfocusedTextColor = palette.text,
                                cursorColor = palette.primary,
                                focusedPlaceholderColor = palette.outline,
                                unfocusedPlaceholderColor = palette.outline,
                            ),
                        )
                    }
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp, top = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(palette.cardTop)
                            .border(1.dp, palette.cardBorder, RoundedCornerShape(14.dp))
                            .clickable { playRequest++ },
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Rounded.Refresh,
                                contentDescription = null,
                                tint = palette.text,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "Repetir cena",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = palette.text,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(palette.primary)
                            .clickable {
                                if (currentIndex >= scenes.lastIndex) {
                                    phase = 2
                                } else {
                                    goToScene(currentIndex + 1)
                                }
                            },
                    ) {
                        Text(
                            if (currentIndex >= scenes.lastIndex) {
                                "Ver resultado"
                            } else {
                                "Próxima cena"
                            },
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.onPrimary,
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                }
                Text(
                    "Pode repetir quantas vezes quiser",
                    fontSize = 12.sp,
                    color = palette.textVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp, bottom = 16.dp),
                )
            }

            else -> {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 8.dp, end = 20.dp, top = 12.dp, bottom = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(onClick = { back() }, modifier = Modifier.size(40.dp)) {
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Voltar",
                            tint = palette.text,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                    Text(
                        "Compare e aprenda",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.text,
                    )
                }
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentPadding = PaddingValues(
                        start = 20.dp, end = 20.dp, top = 6.dp, bottom = 16.dp,
                    ),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    item(key = "subtitle") {
                        Text(
                            "O que você escreveu × o que foi falado",
                            fontSize = 14.sp,
                            color = palette.textVariant,
                        )
                    }
                    items(scenes.indices.toList(), key = { it }) { index ->
                        val scene = scenes[index]
                        StepCard(palette) {
                            Column {
                                Text(
                                    "Cena ${index + 1}",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = palette.text,
                                )
                                Spacer(Modifier.height(10.dp))
                                Text(
                                    "Você escreveu",
                                    fontSize = 12.sp,
                                    color = palette.textVariant,
                                )
                                Spacer(Modifier.height(2.dp))
                                Text(
                                    answers.getOrElse(index) { "" }
                                        .ifBlank { "—" },
                                    fontSize = 16.sp,
                                    lineHeight = 23.sp,
                                    color = palette.text,
                                )
                                Spacer(Modifier.height(14.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(1.dp)
                                        .background(palette.cardBorder),
                                )
                                Spacer(Modifier.height(14.dp))
                                if (index in revealed) {
                                    Row(
                                        verticalAlignment =
                                            Alignment.CenterVertically,
                                    ) {
                                        Icon(
                                            Icons.Rounded.CheckCircle,
                                            contentDescription = null,
                                            tint = ListeningGreen,
                                            modifier = Modifier.size(18.dp),
                                        )
                                        Spacer(Modifier.width(6.dp))
                                        Text(
                                            "Foi falado",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = ListeningGreen,
                                        )
                                    }
                                    if (scene.transcript.isNotBlank()) {
                                        Spacer(Modifier.height(6.dp))
                                        Text(
                                            scene.transcript,
                                            fontSize = 16.sp,
                                            lineHeight = 23.sp,
                                            color = palette.text,
                                        )
                                    }
                                    if (scene.translation.isNotBlank()) {
                                        Spacer(Modifier.height(10.dp))
                                        Text(
                                            if (index in translationShown) {
                                                "Ocultar tradução"
                                            } else {
                                                "Ver tradução"
                                            },
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = palette.primary,
                                            modifier = Modifier.clickable {
                                                translationShown =
                                                    if (index in translationShown) {
                                                        translationShown - index
                                                    } else {
                                                        translationShown + index
                                                    }
                                            },
                                        )
                                        if (index in translationShown) {
                                            Spacer(Modifier.height(6.dp))
                                            Text(
                                                scene.translation,
                                                fontSize = 15.sp,
                                                lineHeight = 22.sp,
                                                color = palette.textVariant,
                                            )
                                        }
                                    }
                                } else {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(48.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .border(
                                                1.dp,
                                                palette.primary,
                                                RoundedCornerShape(12.dp),
                                            )
                                            .clickable { revealed = revealed + index },
                                    ) {
                                        Text(
                                            "Ver o que foi falado",
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = palette.primary,
                                            maxLines = 1,
                                            softWrap = false,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp, bottom = 20.dp),
                ) {
                    EnglishFooterButton(
                        label = "Concluir desafio",
                        palette = palette,
                    ) {
                        viewModel.completeEnglishNode(nodeId)
                        onBack()
                    }
                }
            }
        }
    }
}

private val ExamSkills = listOf("Listening", "Speaking", "Reading", "Writing")

private fun skillColor(skill: String, palette: LessonPalette): Color = when (skill) {
    "Listening" -> palette.primaryContainer
    "Speaking" -> palette.primary
    "Reading" -> palette.secondary
    else -> palette.tertiary
}

private fun formatScore(score: Float): String =
    String.format(java.util.Locale("pt", "BR"), "%.1f", score)

/**
 * Level closing exam + result, exactly as the approved Stitch screens.
 * Speaking and Writing are production (never multiple choice); recovery
 * redoes only the skill that fell short. Scores come from the student's
 * real answers, never invented.
 */
@Composable
fun EnglishExamScreen(
    levelNumber: Int,
    nodeId: String,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val progress by viewModel.progress.collectAsState()
    val level = course.levels.firstOrNull { it.number == levelNumber }
    val node = level?.nodes?.firstOrNull { it.id == nodeId }
    val exam = node?.exam
    val audio = rememberEnglishAudio()
    val palette = lessonPalette()

    var recoverySkill by remember(nodeId) { mutableStateOf<String?>(null) }
    val questions = remember(exam, recoverySkill) {
        exam?.questions?.filter {
            recoverySkill == null || it.skill == recoverySkill
        }.orEmpty()
    }
    var index by remember(nodeId, recoverySkill) { mutableIntStateOf(0) }
    var selected by remember(nodeId, recoverySkill) { mutableIntStateOf(-1) }
    var typed by remember(nodeId, recoverySkill) { mutableStateOf("") }
    val answers = remember(nodeId, recoverySkill) {
        mutableStateMapOf<Int, Boolean>()
    }
    var showResult by remember(nodeId) { mutableStateOf(false) }
    var showLevelResult by remember(nodeId) { mutableStateOf(false) }

    if (showLevelResult && level != null) {
        EnglishLevelResultScreen(
            levelNumber = levelNumber,
            viewModel = viewModel,
            onBack = onBack,
            modifier = modifier,
        )
        return
    }

    val stored = progress.english.examResults[nodeId]
    val question = questions.getOrNull(index)

    fun finish() {
        val all = exam?.questions.orEmpty()
        val skillScores = ExamSkills.associateWith { skill ->
            val skillQuestions = all.withIndex().filter { it.value.skill == skill }
            if (recoverySkill == skill) {
                val correct = questions.indices.count { answers[it] == true }
                if (questions.isEmpty()) 0f
                else correct.toFloat() / questions.size * 5f
            } else if (recoverySkill != null && stored != null) {
                stored.skillScores[skill] ?: 0f
            } else {
                val correct = skillQuestions.count { answers[it.index] == true }
                if (skillQuestions.isEmpty()) 0f
                else correct.toFloat() / skillQuestions.size * 5f
            }
        }
        val percent = if (all.isEmpty()) {
            0
        } else {
            (skillScores.values.average() / 5.0 * 100).toInt()
        }
        val passed = percent >= (exam?.cutPercent ?: 80) &&
            skillScores.values.all { it >= 3f }
        viewModel.recordEnglishExamResult(
            com.mss.mimesis.data.model.EnglishExamResult(
                nodeId = nodeId,
                percent = percent,
                skillScores = skillScores,
                takenAtMillis = System.currentTimeMillis(),
            ),
            passed = passed,
        )
        showResult = true
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(palette.background),
    ) {
        EnglishStepHeader(
            title = "Prova · Nível $levelNumber",
            chip = if (showResult || question == null) {
                ""
            } else {
                "Questão ${index + 1} de ${questions.size}"
            },
            palette = palette,
            chipColor = palette.tertiary,
            onBack = onBack,
        )
        if (exam == null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Prova em breve.", color = palette.textVariant)
            }
            return@Column
        }
        if (showResult) {
            val result = stored
            val percent = result?.percent ?: 0
            val passed = percent >= exam.cutPercent &&
                (result?.skillScores?.values?.all { it >= 3f } == true)
            val missing = ExamSkills.firstOrNull {
                (result?.skillScores?.get(it) ?: 0f) < 4f
            }
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .imePadding(),
                contentPadding = PaddingValues(
                    start = 16.dp, end = 16.dp, top = 8.dp,
                    bottom = GlassBarBottomPadding + 140.dp,
                ),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                item(key = "score") {
                    StepCard(palette) {
                        Column {
                            Text(
                                "$percent%",
                                fontSize = 44.sp,
                                fontWeight = FontWeight.Bold,
                                color = palette.text,
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                if (passed) "Você passou" else "Quase lá",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = palette.text,
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "Corte do nível: ${exam.cutPercent}%",
                                fontSize = 15.sp,
                                color = palette.textVariant,
                            )
                        }
                    }
                }
                item(key = "skills") {
                    StepCard(palette) {
                        Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
                            ExamSkills.forEach { skill ->
                                val score = result?.skillScores?.get(skill) ?: 0f
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            skill,
                                            fontSize = 17.sp,
                                            color = palette.text,
                                        )
                                        if (score < 4f) {
                                            Spacer(Modifier.width(10.dp))
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(999.dp))
                                                    .background(
                                                        palette.tertiary.copy(alpha = 0.16f),
                                                    )
                                                    .border(
                                                        1.dp,
                                                        palette.tertiary.copy(alpha = 0.5f),
                                                        RoundedCornerShape(999.dp),
                                                    )
                                                    .padding(
                                                        horizontal = 10.dp, vertical = 3.dp,
                                                    ),
                                            ) {
                                                Text(
                                                    "recuperar",
                                                    fontSize = 12.sp,
                                                    color = palette.tertiary,
                                                    maxLines = 1,
                                                    softWrap = false,
                                                )
                                            }
                                        }
                                        Spacer(Modifier.weight(1f))
                                        Text(
                                            formatScore(score),
                                            fontSize = 17.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = palette.text,
                                        )
                                    }
                                    Spacer(Modifier.height(8.dp))
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(7.dp)
                                            .clip(RoundedCornerShape(999.dp))
                                            .background(palette.track),
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth((score / 5f).coerceIn(0f, 1f))
                                                .height(7.dp)
                                                .clip(RoundedCornerShape(999.dp))
                                                .background(skillColor(skill, palette)),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                if (missing != null) {
                    item(key = "missing") {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(palette.tertiary.copy(alpha = 0.10f))
                                .border(
                                    1.dp,
                                    palette.tertiary.copy(alpha = 0.45f),
                                    RoundedCornerShape(16.dp),
                                )
                                .padding(20.dp),
                        ) {
                            Column {
                                Text(
                                    "Falta só $missing",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = palette.tertiary,
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    "Refaça só essa parte para fechar o nível — " +
                                        "o resto já está garantido.",
                                    fontSize = 16.sp,
                                    lineHeight = 24.sp,
                                    color = palette.textVariant,
                                )
                            }
                        }
                    }
                }
            }
            Column(
                modifier = Modifier.padding(
                    start = 16.dp, end = 16.dp,
                    bottom = GlassBarBottomPadding - 16.dp,
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .border(1.dp, palette.cardBorder, RoundedCornerShape(12.dp))
                        .clickable(onClick = onBack),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        "Voltar ao mapa",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.text,
                    )
                }
                if (missing != null) {
                    EnglishFooterButton("Refazer $missing", palette) {
                        recoverySkill = missing
                        showResult = false
                    }
                } else {
                    EnglishFooterButton("Ver resultado do nível", palette) {
                        showLevelResult = true
                    }
                }
            }
            return@Column
        }

        if (question == null) return@Column
        // Question progress bar (orange, as in the Stitch reference).
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .background(palette.track),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(
                        if (questions.isEmpty()) 0f
                        else (index + 1).toFloat() / questions.size,
                    )
                    .height(4.dp)
                    .background(palette.tertiary),
            )
        }
        val speakCheck = rememberSpeakCheck(question.expected)
        val answered = when (question.skill) {
            "Speaking" -> speakCheck.status != null
            "Writing" -> typed.isNotBlank()
            else -> selected >= 0
        }
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .imePadding(),
            contentPadding = PaddingValues(
                start = 16.dp, end = 16.dp, top = 20.dp,
                bottom = GlassBarBottomPadding + 76.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item(key = "prompt") {
                StepTitle(
                    question.skill.uppercase(),
                    question.prompt,
                    palette,
                )
            }
            when (question.skill) {
                "Listening" -> {
                    item(key = "audio") {
                        StepCard(palette) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(110.dp)
                                        .clip(CircleShape)
                                        .background(palette.primaryContainer)
                                        .clickable { audio.play(question.audio, false) },
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        Icons.Rounded.VolumeUp,
                                        contentDescription = "Ouvir",
                                        tint = palette.onPrimaryContainer,
                                        modifier = Modifier.size(48.dp),
                                    )
                                }
                                Spacer(Modifier.height(20.dp))
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .border(
                                            1.dp, palette.cardBorder,
                                            RoundedCornerShape(10.dp),
                                        )
                                        .clickable { audio.play(question.audio, true) }
                                        .padding(horizontal = 18.dp, vertical = 12.dp),
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            Icons.Rounded.Refresh,
                                            contentDescription = null,
                                            tint = palette.textVariant,
                                            modifier = Modifier.size(18.dp),
                                        )
                                        Spacer(Modifier.width(8.dp))
                                        Text(
                                            "Ouvir de novo · 0.5x",
                                            fontSize = 15.sp,
                                            color = palette.textVariant,
                                            maxLines = 1,
                                            softWrap = false,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                "Speaking" -> {
                    item(key = "speak") {
                        StepCard(palette) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(110.dp)
                                        .clip(CircleShape)
                                        .background(palette.primaryContainer)
                                        .clickable { speakCheck.start() },
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        Icons.Rounded.Mic,
                                        contentDescription = "Falar",
                                        tint = palette.onPrimaryContainer,
                                        modifier = Modifier.size(48.dp),
                                    )
                                }
                                Spacer(Modifier.height(16.dp))
                                Text(
                                    speakCheck.status ?: "Toque e fale em inglês",
                                    fontSize = 15.sp,
                                    color = palette.textVariant,
                                )
                            }
                        }
                    }
                }
                "Writing" -> {
                    item(key = "write") {
                        OutlinedTextField(
                            value = typed,
                            onValueChange = { typed = it },
                            placeholder = { Text("Escreva em inglês…") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .keepVisibleAboveKeyboard(),
                            singleLine = true,
                        )
                    }
                }
                else -> Unit
            }
            if (question.options.isNotEmpty()) {
                items(
                    question.options.withIndex().toList(),
                    key = { "opt-${it.index}" },
                ) { (optionIndex, option) ->
                    val isSelected = selected == optionIndex
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(palette.cardBottom)
                            .border(
                                1.dp,
                                if (isSelected) palette.primary else palette.cardBorder,
                                RoundedCornerShape(14.dp),
                            )
                            .clickable { selected = optionIndex }
                            .padding(horizontal = 20.dp, vertical = 18.dp),
                    ) {
                        Text(option, fontSize = 18.sp, color = palette.text)
                    }
                }
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = 16.dp, end = 16.dp,
                    bottom = GlassBarBottomPadding - 16.dp,
                ),
        ) {
            EnglishFooterButton(
                label = "Responder",
                palette = palette,
                enabled = answered,
            ) {
                val correct = when (question.skill) {
                    "Speaking" -> speakCheck.correct
                    "Writing" -> normalizeSpoken(typed) ==
                        normalizeSpoken(question.expected)
                    else -> selected == question.answerIndex
                }
                answers[index] = correct
                selected = -1
                typed = ""
                if (index + 1 >= questions.size) {
                    finish()
                } else {
                    index++
                }
            }
        }
    }
}

/**
 * Level result, exactly as the approved Stitch screen. Every number comes
 * from the student's real progress and exam result.
 */
@Composable
fun EnglishLevelResultScreen(
    levelNumber: Int,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val progress by viewModel.progress.collectAsState()
    val level = course.levels.firstOrNull { it.number == levelNumber }
    val palette = lessonPalette()
    val examNode = level?.nodes?.firstOrNull { it.type == "exam" }
    val result = examNode?.let { progress.english.examResults[it.id] }
    val levelWords = level?.lessons?.flatMap { it.words }.orEmpty()
    val dominated = levelWords.count { word ->
        val wordProgress = progress.english.words[word.id]
        wordProgress != null && wordProgress.correctCount >= 2 &&
            wordProgress.correctCount > wordProgress.wrongCount
    }
    val lessonCount = level?.nodes?.count { it.type == "lesson" } ?: 0

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(palette.background),
    ) {
        EnglishStepHeader(
            title = "Nível $levelNumber concluído",
            chip = "",
            palette = palette,
            onBack = onBack,
        )
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .imePadding(),
            contentPadding = PaddingValues(
                start = 16.dp, end = 16.dp, top = 8.dp,
                bottom = GlassBarBottomPadding + 140.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item(key = "seal") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    palette.tertiary.copy(alpha = 0.20f),
                                    palette.cardBottom,
                                ),
                            ),
                        )
                        .border(
                            1.dp,
                            palette.tertiary.copy(alpha = 0.5f),
                            RoundedCornerShape(16.dp),
                        )
                        .padding(22.dp),
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                level?.cefr ?: "",
                                fontSize = 40.sp,
                                fontWeight = FontWeight.Bold,
                                color = palette.text,
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                level?.title ?: "",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = palette.text,
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "${levelWords.size} palavras · $lessonCount aulas",
                                fontSize = 15.sp,
                                color = palette.textVariant,
                            )
                        }
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(palette.tertiary.copy(alpha = 0.18f))
                                .border(
                                    1.dp,
                                    palette.tertiary.copy(alpha = 0.5f),
                                    RoundedCornerShape(14.dp),
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                Icons.Rounded.MilitaryTech,
                                contentDescription = null,
                                tint = palette.tertiary,
                                modifier = Modifier.size(32.dp),
                            )
                        }
                    }
                }
            }
            item(key = "skills") {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    ExamSkills.chunked(2).forEach { rowSkills ->
                        Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                            rowSkills.forEach { skill ->
                                val score = result?.skillScores?.get(skill) ?: 0f
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(
                                            Brush.verticalGradient(
                                                listOf(palette.cardTop, palette.cardBottom),
                                            ),
                                        )
                                        .border(
                                            1.dp, palette.cardBorder,
                                            RoundedCornerShape(16.dp),
                                        )
                                        .padding(18.dp),
                                ) {
                                    Column {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                        ) {
                                            Text(
                                                skill,
                                                fontSize = 16.sp,
                                                color = palette.textVariant,
                                                modifier = Modifier.weight(1f),
                                                maxLines = 1,
                                                softWrap = false,
                                            )
                                            Icon(
                                                when (skill) {
                                                    "Listening" ->
                                                        Icons.Rounded.Headphones
                                                    "Speaking" -> Icons.Rounded.Mic
                                                    "Reading" ->
                                                        Icons.AutoMirrored.Rounded.MenuBook
                                                    else -> Icons.Rounded.Edit
                                                },
                                                contentDescription = null,
                                                tint = skillColor(skill, palette),
                                                modifier = Modifier.size(20.dp),
                                            )
                                        }
                                        Spacer(Modifier.height(10.dp))
                                        Text(
                                            formatScore(score),
                                            fontSize = 32.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = palette.text,
                                        )
                                        Spacer(Modifier.height(10.dp))
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(6.dp)
                                                .clip(RoundedCornerShape(999.dp))
                                                .background(palette.track),
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth(
                                                        (score / 5f).coerceIn(0f, 1f),
                                                    )
                                                    .height(6.dp)
                                                    .clip(RoundedCornerShape(999.dp))
                                                    .background(skillColor(skill, palette)),
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            item(key = "words") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(palette.primary.copy(alpha = 0.10f))
                        .border(1.dp, palette.cardBorder, RoundedCornerShape(16.dp))
                        .padding(22.dp),
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "Palavras dominadas",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = palette.primary,
                                modifier = Modifier.weight(1f),
                            )
                            Icon(
                                Icons.AutoMirrored.Rounded.MenuBook,
                                contentDescription = null,
                                tint = palette.primary,
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            "$dominated de ${levelWords.size}",
                            fontSize = 38.sp,
                            fontWeight = FontWeight.Bold,
                            color = palette.text,
                        )
                        Spacer(Modifier.height(12.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(7.dp)
                                .clip(RoundedCornerShape(999.dp))
                                .background(palette.track),
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(
                                        if (levelWords.isEmpty()) 0f
                                        else dominated.toFloat() / levelWords.size,
                                    )
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(999.dp))
                                    .background(palette.primaryContainer),
                            )
                        }
                    }
                }
            }
        }
        Column(
            modifier = Modifier.padding(
                start = 16.dp, end = 16.dp,
                bottom = GlassBarBottomPadding - 16.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, palette.cardBorder, RoundedCornerShape(12.dp))
                    .clickable(onClick = onBack),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    "Voltar ao mapa",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = palette.text,
                )
            }
            EnglishFooterButton("Começar o Nível ${levelNumber + 1}", palette) {
                onBack()
            }
        }
    }
}

/**
 * Active SRS review (Marcos, 28/12/2026): the prompt is in Portuguese and
 * the student produces the English word — first writing it, then speaking
 * it — before the answer is revealed with pronunciation and audio.
 * Writing and speaking feed separate subscores/intervals in the bank.
 */
@Composable
fun EnglishReviewScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val progress by viewModel.progress.collectAsState()
    val audio = rememberEnglishAudio()
    val palette = lessonPalette()
    val now = remember { System.currentTimeMillis() }
    val allWords = remember(course) {
        course.levels.flatMap { it.lessons }.flatMap { it.words }
            .associateBy { it.id }
    }
    val queue = remember(course) {
        val english = progress.english
        val due = english.words.values
            .filter { it.nextReviewAtMillis in 1..now }
            .sortedBy { it.nextReviewAtMillis }
            .mapNotNull { allWords[it.wordId] }
        due.ifEmpty {
            english.words.values
                .sortedBy { it.selfScore }
                .mapNotNull { allWords[it.wordId] }
                .take(12)
        }
    }
    var index by remember(queue) { mutableIntStateOf(0) }
    var typed by remember(queue) { mutableStateOf("") }
    var revealed by remember(queue) { mutableStateOf(false) }
    val word = queue.getOrNull(index)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(palette.background),
    ) {
        EnglishStepHeader(
            title = "Revisão de hoje",
            chip = if (queue.isEmpty()) "" else "${queue.size} palavras",
            palette = palette,
            onBack = onBack,
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .background(palette.track),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(
                        if (queue.isEmpty()) 0f
                        else index.toFloat() / queue.size,
                    )
                    .height(4.dp)
                    .background(palette.primaryContainer),
            )
        }
        if (word == null) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(24.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    if (queue.isEmpty()) {
                        "Nenhuma palavra para revisar ainda. " +
                            "Faça uma aula e elas aparecem aqui."
                    } else {
                        "Revisão concluída. Bom trabalho!"
                    },
                    fontSize = 16.sp,
                    lineHeight = 24.sp,
                    color = palette.textVariant,
                )
            }
            return@Column
        }
        // Accepted answers: the word itself, course words with the same
        // Portuguese translation (synonyms), contractions and article-less
        // variants — never mark a correct variation as wrong.
        val accepted = remember(word.id, course) {
            val sameTranslation = allWords.values
                .filter {
                    it.translation.trim().lowercase() ==
                        word.translation.trim().lowercase()
                }
                .map { it.en }
            (sameTranslation + word.en).flatMap { reviewAnswerVariants(it) }
                .toSet()
        }
        val speakCheck = rememberSpeakCheck(word.en, accepted)
        val writingCorrect = normalizeReviewAnswer(typed) in accepted
        val wordProgress = progress.english.words[word.id]
        val mastery = when {
            wordProgress == null -> 0
            wordProgress.correctCount >= 4 -> 5
            wordProgress.correctCount == 3 -> 4
            wordProgress.correctCount == 2 -> 3
            wordProgress.correctCount == 1 -> 2
            wordProgress.selfScore >= 0 -> 1
            else -> 0
        }
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .imePadding(),
            contentPadding = PaddingValues(
                start = 16.dp, end = 16.dp, top = 20.dp,
                bottom = GlassBarBottomPadding + 20.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item(key = "prompt") {
                StepCard(palette) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            "Como se diz em inglês?",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.primary,
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(
                            word.translation,
                            fontSize = 40.sp,
                            lineHeight = 46.sp,
                            fontWeight = FontWeight.Bold,
                            color = palette.text,
                        )
                        if (revealed) {
                            Spacer(Modifier.height(18.dp))
                            Text(
                                word.en,
                                fontSize = 34.sp,
                                fontWeight = FontWeight.Bold,
                                color = palette.primary,
                            )
                            Spacer(Modifier.height(6.dp))
                            PronunciationText(
                                word.pronunciation, palette.primary, 20.sp,
                            )
                            Spacer(Modifier.height(20.dp))
                            Row(
                                horizontalArrangement =
                                    Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                RoundAudioButton(palette, 64.dp) {
                                    audio.play(word.audio, false)
                                }
                                Box(
                                    modifier = Modifier
                                        .size(64.dp)
                                        .clip(CircleShape)
                                        .border(
                                            1.dp, palette.cardBorder,
                                            CircleShape,
                                        )
                                        .clickable {
                                            audio.play(word.audio, true)
                                        },
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(
                                        "0.5x",
                                        fontSize = 15.sp,
                                        color = palette.textVariant,
                                        maxLines = 1,
                                        softWrap = false,
                                    )
                                }
                            }
                        }
                    }
                }
            }
            item(key = "write") {
                Column {
                    Text(
                        "1. Escreva em inglês",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.textVariant,
                    )
                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(
                        value = typed,
                        onValueChange = { typed = it },
                        placeholder = { Text("Escreva aqui…") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .keepVisibleAboveKeyboard(),
                        singleLine = true,
                        enabled = !revealed,
                    )
                    if (revealed) {
                        Spacer(Modifier.height(10.dp))
                        Text(
                            when {
                                typed.isBlank() ->
                                    "Você não escreveu. O esperado: ${word.en}"
                                writingCorrect ->
                                    "Escrita certa: ${typed.trim()}"
                                else ->
                                    "Você escreveu '${typed.trim()}' — " +
                                        "o esperado: ${word.en}"
                            },
                            fontSize = 14.sp,
                            color = if (writingCorrect) {
                                palette.secondary
                            } else {
                                Color(0xFFE5484D)
                            },
                        )
                    }
                }
            }
            item(key = "speak") {
                Column {
                    Text(
                        "2. Fale em inglês",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.textVariant,
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(palette.primaryContainer)
                                .clickable(enabled = !revealed) {
                                    speakCheck.start()
                                },
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                Icons.Rounded.Mic,
                                contentDescription = "Falar",
                                tint = palette.onPrimaryContainer,
                                modifier = Modifier.size(28.dp),
                            )
                        }
                        Text(
                            speakCheck.status
                                ?: "Toque no microfone e fale a palavra.",
                            fontSize = 14.sp,
                            color = if (speakCheck.correct) {
                                palette.secondary
                            } else {
                                palette.textVariant
                            },
                            modifier = Modifier.weight(1f),
                        )
                    }
                    if (revealed && speakCheck.heard != null) {
                        Spacer(Modifier.height(10.dp))
                        Text(
                            if (speakCheck.correct) {
                                "Fala certa: '${speakCheck.heard}'"
                            } else {
                                "Você falou '${speakCheck.heard}' — " +
                                    "o esperado: ${word.en}"
                            },
                            fontSize = 14.sp,
                            color = if (speakCheck.correct) {
                                palette.secondary
                            } else {
                                Color(0xFFE5484D)
                            },
                        )
                    }
                }
            }
            item(key = "action") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(palette.primary)
                        .clickable {
                            if (!revealed) {
                                revealed = true
                                // Speaking only counts when recognition
                                // actually heard something; a failure or a
                                // skip is never an error.
                                viewModel.recordEnglishReview(
                                    word.id,
                                    writingCorrect =
                                        if (typed.isBlank()) false
                                        else writingCorrect,
                                    speakingCorrect =
                                        if (speakCheck.heard == null) null
                                        else speakCheck.correct,
                                )
                            } else {
                                index++
                                typed = ""
                                revealed = false
                            }
                        },
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        if (revealed) "Próxima palavra" else "Conferir",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.onPrimary,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
            }
            item(key = "mastery") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        "Domínio $mastery de 5",
                        fontSize = 15.sp,
                        color = palette.textVariant,
                        modifier = Modifier.weight(1f),
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        (1..5).forEach { dot ->
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (dot <= mastery) {
                                            palette.primaryContainer
                                        } else {
                                            Color.Transparent
                                        },
                                    )
                                    .border(
                                        1.dp,
                                        if (dot <= mastery) {
                                            palette.primaryContainer
                                        } else {
                                            palette.outline
                                        },
                                        CircleShape,
                                    ),
                            )
                        }
                    }
                }
            }
        }
    }
}

/** Normalizes a typed/spoken answer for fair comparison. */
private fun normalizeReviewAnswer(text: String): String =
    text.lowercase()
        .replace("’", "'")
        .replace(Regex("[^a-z0-9' ]"), "")
        .replace(Regex("\\s+"), " ")
        .trim()

/**
 * Correct variations of an expected answer: contraction expanded/contracted
 * and leading article optional, so a valid form is never marked wrong.
 */
private fun reviewAnswerVariants(answer: String): Set<String> {
    val base = normalizeReviewAnswer(answer)
    val contractions = mapOf(
        "don't" to "do not", "doesn't" to "does not",
        "can't" to "cannot", "won't" to "will not",
        "i'm" to "i am", "you're" to "you are", "we're" to "we are",
        "they're" to "they are", "it's" to "it is", "that's" to "that is",
        "what's" to "what is", "isn't" to "is not", "aren't" to "are not",
        "i've" to "i have", "i'll" to "i will", "let's" to "let us",
    )
    val variants = mutableSetOf(base)
    contractions.forEach { (short, long) ->
        if (base == short) variants += long
        if (base == long) variants += short
        if (base.contains(short)) variants += base.replace(short, long)
        if (base.contains(long)) variants += base.replace(long, short)
    }
    variants.toList().forEach { variant ->
        listOf("a ", "an ", "the ").forEach { article ->
            if (variant.startsWith(article)) {
                variants += variant.removePrefix(article)
            }
        }
    }
    return variants
}
