package com.mentoria.app.ui.screens.english

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.media.MediaPlayer
import android.media.PlaybackParams
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Forward5
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Podcasts
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Replay5
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.mentoria.app.data.model.EnglishCourse
import com.mentoria.app.data.model.EnglishLevel
import com.mentoria.app.data.model.EnglishNode
import com.mentoria.app.data.model.EnglishWord
import com.mentoria.app.data.model.englishCefrLevel
import com.mentoria.app.data.model.englishNextCefrThreshold
import com.mentoria.app.data.model.masteredWordCount
import com.mentoria.app.data.model.parseNotedEnglishWords
import com.mentoria.app.ui.components.EditorialCard
import com.mentoria.app.ui.screens.GlassBarBottomPadding
import com.mentoria.app.ui.theme.MentorIaThemeDefaults
import com.mentoria.app.ui.viewmodel.MainViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

private val Blue = Color(0xFF2563EB)
private val BlueLight = Color(0xFF6EA8FF)
private val Gold = Color(0xFFD9A441)
private val Purple = Color(0xFF8B5CF6)
private val Orange = Color(0xFFE07A3F)
private val Teal = Color(0xFF0E9F8A)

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

@Composable
fun rememberEnglishCourse(): EnglishCourse {
    val context = LocalContext.current
    return remember {
        runCatching {
            val text = context.assets.open("english/course.json")
                .bufferedReader().use { it.readText() }
            Json { ignoreUnknownKeys = true }.decodeFromString<EnglishCourse>(text)
        }.getOrDefault(EnglishCourse())
    }
}

/** Plays a bundled word/example audio; slow mode lowers playback speed. */
class EnglishAudioPlayer(private val context: Context) {
    private var player: MediaPlayer? = null

    fun play(assetPath: String, slow: Boolean) {
        stop()
        runCatching {
            val afd = context.assets.openFd(assetPath)
            player = MediaPlayer().apply {
                setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                prepare()
                if (slow) {
                    playbackParams = PlaybackParams().setSpeed(0.55f)
                }
                setOnCompletionListener { stop() }
                start()
            }
            afd.close()
        }
    }

    fun stop() {
        runCatching { player?.stop() }
        player?.release()
        player = null
    }
}

@Composable
fun rememberEnglishAudio(): EnglishAudioPlayer {
    val context = LocalContext.current
    val player = remember { EnglishAudioPlayer(context.applicationContext) }
    DisposableEffect(player) { onDispose { player.stop() } }
    return player
}

/** Pronunciation with [x] segments underlined (complex sounds). */
@Composable
fun PronunciationText(markup: String, color: Color) {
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
    Text(text = annotated, style = MaterialTheme.typography.bodyMedium, color = color)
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
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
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
                Spacer(Modifier.height(6.dp))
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
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val progress by viewModel.progress.collectAsState()
    val english = progress.english
    val mastered = english.masteredWordCount()
    val cefr = englishCefrLevel(mastered)
    val nextThreshold = englishNextCefrThreshold(mastered)
    val now = System.currentTimeMillis()
    val weekAgo = now - 7L * 24 * 60 * 60 * 1000
    val masteredThisWeek = english.words.values.count {
        it.correctCount >= 2 && it.lastReviewedAtMillis >= weekAgo
    }
    val reviewToday = english.words.values.count {
        it.nextReviewAtMillis in 1..now
    }
    val currentLevel = course.levels.firstOrNull { level ->
        level.nodes.any { it.id !in english.completedNodeIds }
    } ?: course.levels.lastOrNull()
    val nextNode = currentLevel?.nodes?.firstOrNull { it.id !in english.completedNodeIds }
    val unlockedBandIds = course.bands.filter { band ->
        band.levels.any { number -> course.levels.any { it.number == number } }
    }.map { it.id }.toSet()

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
                        mastered.toFloat() / nextThreshold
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
                )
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
                .flatMap { it.nodes }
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
            val done = level?.nodes?.count {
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
                                "${level.cefr} · $done de ${level.nodes.size} concluídos"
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

@Composable
private fun NodeCircle(
    node: EnglishNode,
    completed: Boolean,
    isNext: Boolean,
    onClick: () -> Unit,
) {
    val (color, icon, size) = when (node.type) {
        "minigame" -> Triple(Purple, Icons.Rounded.SportsEsports, 56.dp)
        "dictation" -> Triple(Orange, Icons.Rounded.Edit, 60.dp)
        "podcast" -> Triple(Teal, Icons.Rounded.Podcasts, 60.dp)
        "challenge" -> Triple(Gold, Icons.Rounded.EmojiEvents, 64.dp)
        else -> Triple(Blue, Icons.AutoMirrored.Rounded.MenuBook, 64.dp)
    }
    val bg = if (completed || isNext) color else color.copy(alpha = 0.35f)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(128.dp),
    ) {
        if (isNext) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(color)
                    .padding(horizontal = 10.dp, vertical = 4.dp),
            ) {
                Text(
                    "Você está aqui",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    maxLines = 1,
                    softWrap = false,
                )
            }
            Spacer(Modifier.height(6.dp))
        }
        Box(
            modifier = Modifier
                .size(size)
                .clip(CircleShape)
                .background(bg)
                .then(
                    if (isNext) {
                        Modifier.border(3.dp, color.copy(alpha = 0.45f), CircleShape)
                    } else {
                        Modifier
                    },
                )
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = if (completed) Icons.Rounded.Check else icon,
                contentDescription = node.title,
                tint = Color.White,
                modifier = Modifier.size(28.dp),
            )
        }
        Spacer(Modifier.height(6.dp))
        Text(
            node.title,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/**
 * Level map, bottom-up: the student starts at the bottom and climbs to the
 * golden challenge at the top, over a full-width realistic image block.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EnglishLevelMapScreen(
    levelNumber: Int,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onOpenNode: (Int, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val progress by viewModel.progress.collectAsState()
    val level: EnglishLevel? = course.levels.firstOrNull { it.number == levelNumber }
    val completed = progress.english.completedNodeIds.toSet()
    val nextId = level?.nodes?.firstOrNull { it.id !in completed }?.id
    val doneCount = level?.nodes?.count { it.id in completed } ?: 0

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 8.dp, bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        reverseLayout = true,
    ) {
        // Bottom-up snake trail: nodes alternate left/right as they climb,
        // linked by a dotted winding path, challenge at the top.
        item(key = "map") {
            val nodes = level?.nodes.orEmpty()
            val rowHeight = 138.dp
            val challengeNode = nodes.lastOrNull { it.type == "challenge" }
            Column(modifier = Modifier.fillMaxWidth()) {
                if (challengeNode?.image != null) {
                    AsyncImage(
                        model = "file:///android_asset/${challengeNode.image}",
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .clip(RoundedCornerShape(16.dp)),
                    )
                    Spacer(Modifier.height(10.dp))
                }
                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(rowHeight * nodes.size.coerceAtLeast(1)),
                ) {
                    val density = LocalDensity.current
                    val widthPx = with(density) { maxWidth.toPx() }
                    val rowPx = with(density) { rowHeight.toPx() }
                    // Center of each node: alternate sides, climb bottom-up.
                    fun center(index: Int): Offset {
                        val fraction = if (index % 2 == 0) 0.24f else 0.76f
                        val rowFromTop = nodes.size - 1 - index
                        return Offset(
                            x = widthPx * fraction,
                            y = rowPx * rowFromTop + rowPx * 0.46f,
                        )
                    }
                    val pathColor = BlueLight.copy(alpha = 0.55f)
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        if (nodes.size > 1) {
                            val path = Path()
                            val first = center(0)
                            path.moveTo(first.x, first.y)
                            for (index in 1 until nodes.size) {
                                val previous = center(index - 1)
                                val current = center(index)
                                val midY = (previous.y + current.y) / 2f
                                path.cubicTo(
                                    previous.x, midY,
                                    current.x, midY,
                                    current.x, current.y,
                                )
                            }
                            drawPath(
                                path = path,
                                color = pathColor,
                                style = Stroke(
                                    width = 5f,
                                    pathEffect = PathEffect.dashPathEffect(
                                        floatArrayOf(2f, 16f),
                                        0f,
                                    ),
                                    cap = StrokeCap.Round,
                                ),
                            )
                        }
                    }
                    nodes.forEachIndexed { index, node ->
                        val fraction = if (index % 2 == 0) 0.24f else 0.76f
                        val rowFromTop = nodes.size - 1 - index
                        Box(
                            modifier = Modifier.offset(
                                x = maxWidth * fraction - 64.dp,
                                y = rowHeight * rowFromTop,
                            ),
                        ) {
                            NodeCircle(
                                node = node,
                                completed = node.id in completed,
                                isNext = node.id == nextId,
                                onClick = { onOpenNode(levelNumber, node.id) },
                            )
                        }
                    }
                }
            }
        }
        item(key = "progress") {
            LinearProgressIndicator(
                progress = {
                    if (level == null || level.nodes.isEmpty()) {
                        0f
                    } else {
                        doneCount.toFloat() / level.nodes.size
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(CircleShape),
                color = BlueLight,
                trackColor = MentorIaThemeDefaults.extended.cardBorder,
                strokeCap = StrokeCap.Round,
            )
        }
        item(key = "header") {
            EnglishHeader(
                title = "Nível $levelNumber",
                subtitle = level?.let { "${it.title} · ${it.cefr}" },
                onBack = onBack,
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
@Composable
private fun SpeakCheckButton(
    expected: String,
    audio: EnglishAudioPlayer,
    slowAudioPath: String,
) {
    val context = LocalContext.current
    var status by remember(expected) { mutableStateOf<String?>(null) }
    var listening by remember(expected) { mutableStateOf(false) }
    var correct by remember(expected) { mutableStateOf(false) }

    fun startListening() {
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            status = "Reconhecimento de voz indisponível neste aparelho."
            return
        }
        val recognizer = SpeechRecognizer.createSpeechRecognizer(context)
        listening = true
        status = "Ouvindo… fale agora."
        recognizer.setRecognitionListener(object : RecognitionListener {
            override fun onResults(results: Bundle?) {
                listening = false
                val heard = results
                    ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    .orEmpty()
                val expectedNorm = normalizeSpoken(expected)
                correct = heard.any { normalizeSpoken(it) == expectedNorm }
                status = when {
                    correct -> "Correto!"
                    heard.isNotEmpty() -> "Você disse \"${heard.first()}\". Tente de novo."
                    else -> "Não entendi. Tente de novo."
                }
                recognizer.destroy()
            }

            override fun onError(error: Int) {
                listening = false
                status = when (error) {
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
            listening = false
            status = "Não foi possível ouvir agora. Tente de novo."
            recognizer.destroy()
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        if (granted) {
            startListening()
        } else {
            status = "Permissão de microfone negada. A aula continua normalmente."
        }
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(
                    when {
                        correct -> Color(0xFF2E9E5B)
                        listening -> Gold
                        else -> Purple
                    },
                )
                .clickable(enabled = !listening) {
                    val granted = ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.RECORD_AUDIO,
                    ) == PackageManager.PERMISSION_GRANTED
                    if (granted) {
                        startListening()
                    } else {
                        permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                    }
                },
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                if (correct) Icons.Rounded.Check else Icons.Rounded.Mic,
                contentDescription = "Falar e conferir: $expected",
                tint = Color.White,
            )
        }
        if (status != null) {
            Spacer(Modifier.height(6.dp))
            Text(
                status.orEmpty(),
                style = MaterialTheme.typography.bodySmall,
                color = if (correct) Color(0xFF2E9E5B) else Gold,
            )
            if (!correct && !listening) {
                Text(
                    "Ouvir devagar",
                    style = MaterialTheme.typography.labelMedium,
                    color = BlueLight,
                    modifier = Modifier
                        .clickable { audio.play(slowAudioPath, slow = true) }
                        .padding(4.dp),
                )
            }
        }
    }
}

@Composable
private fun AudioButtons(word: EnglishWord, audio: EnglishAudioPlayer) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(BlueLight)
                .clickable { audio.play(word.audio, slow = false) },
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                Icons.Rounded.VolumeUp,
                contentDescription = "Ouvir ${word.en}",
                tint = Color(0xFF0A0A0C),
            )
        }
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .border(1.5.dp, MentorIaThemeDefaults.extended.cardBorder, CircleShape)
                .clickable { audio.play(word.audio, slow = true) },
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                Icons.Rounded.SlowMotionVideo,
                contentDescription = "Ouvir ${word.en} lentamente",
                tint = BlueLight,
            )
        }
    }
}

/**
 * Vocabulary lesson following the approved Stitch layout: header with
 * progress, "Palavras novas" word cards (word, pronunciation, translation,
 * two audio buttons on the right), a separate "Exemplo prático" section
 * whose example sentences carry a small audio button beside the sentence,
 * then practice guidance, 0-5 self-score and sources.
 */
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
    val scores = remember { mutableStateMapOf<String, Int>() }
    var finished by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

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
            Column {
                EnglishHeader(
                    if (lesson != null) {
                        "Aula ${lessonIndex + 1} · ${lesson.title}"
                    } else {
                        "Aula"
                    },
                    null,
                    onBack,
                )
                Spacer(Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = {
                        if (lesson == null || lesson.words.isEmpty()) {
                            0f
                        } else {
                            scores.size.toFloat() / lesson.words.size
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = BlueLight,
                    trackColor = MentorIaThemeDefaults.extended.cardBorder
                        .copy(alpha = 0.4f),
                )
                if (lesson != null && lesson.goal.isNotBlank()) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        lesson.goal,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
        if (lesson == null) {
            item(key = "missing") {
                Text(
                    "Aula em breve.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        } else {
            item(key = "words-title") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        "Palavras novas",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        "${lesson.words.size} itens",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            items(lesson.words, key = { it.id }) { word ->
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                word.en,
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            PronunciationText(word.pronunciation, BlueLight)
                            Text(
                                word.translation,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            if (word.mouthTip.isNotBlank()) {
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    word.mouthTip,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Gold,
                                )
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            AudioButtons(word, audio)
                            Spacer(Modifier.height(10.dp))
                            SpeakCheckButton(
                                expected = word.en,
                                audio = audio,
                                slowAudioPath = word.audio,
                            )
                        }
                    }
                }
            }
            item(key = "examples-title") {
                Text(
                    "Exemplo prático",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
            items(lesson.words, key = { "example-${it.id}" }) { word ->
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.Top) {
                            Column(Modifier.weight(1f)) {
                                Text(
                                    word.example,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onBackground,
                                )
                                PronunciationText(word.examplePronunciation, BlueLight)
                                Text(
                                    word.exampleTranslation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Spacer(Modifier.width(10.dp))
                            // Small, discreet audio button beside the example
                            // sentence, as approved by Marcos.
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(BlueLight)
                                    .clickable {
                                        audio.play(word.exampleAudio, slow = false)
                                    },
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    Icons.Rounded.VolumeUp,
                                    contentDescription = "Ouvir frase de exemplo",
                                    tint = Color(0xFF0A0A0C),
                                    modifier = Modifier.size(19.dp),
                                )
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        SpeakCheckButton(
                            expected = word.example,
                            audio = audio,
                            slowAudioPath = word.exampleAudio,
                        )
                    }
                }
            }
            item(key = "practice-button") {
                Button(
                    onClick = {
                        // header + words title + words + examples title +
                        // examples + this button -> explanation item.
                        val explanationIndex = 2 + lesson.words.size * 2 + 2
                        scope.launch {
                            listState.animateScrollToItem(explanationIndex)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Text(
                        "Praticar  →",
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
            }
            item(key = "explanation") {
                Column {
                    Text(
                        "Como praticar",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        lesson.explanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            item(key = "selfscore-title") {
                Column {
                    Text(
                        "Quanto você aprendeu de cada palavra?",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        "0 = não aprendi · 5 = domino",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            items(lesson.words, key = { "score-${it.id}" }) { word ->
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                word.en,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.weight(1f),
                            )
                            PronunciationText(word.pronunciation, BlueLight)
                        }
                        Spacer(Modifier.height(10.dp))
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
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(
                                            if (selected) {
                                                Blue
                                            } else {
                                                MentorIaThemeDefaults.extended.cardBorder
                                                    .copy(alpha = 0.35f)
                                            },
                                        )
                                        .clickable { scores[word.id] = score },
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
                    }
                }
            }
            item(key = "finish") {
                Column {
                    Button(
                        onClick = {
                            viewModel.recordEnglishSelfScores(scores.toMap())
                            viewModel.completeEnglishNode(lesson.id)
                            finished = true
                        },
                        enabled = scores.size == lesson.words.size && !finished,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(if (finished) "Aula concluída" else "Concluir aula")
                    }
                    if (finished) {
                        Spacer(Modifier.height(8.dp))
                        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                            Text("Voltar ao mapa")
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    Text(
                        "Fontes",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    lesson.sources.forEach { source ->
                        Text(
                            "• $source",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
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
                    onBack()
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
 * Listening podcast node (advanced levels). Structure is ready: episode
 * audio, timed English transcript, end report (understood score, hardest
 * words, optional full Portuguese text) stored for personalization.
 * Real episodes arrive with the advanced levels.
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
    var understood by remember { mutableIntStateOf(-1) }
    var hardest by remember { mutableStateOf("") }
    var sawTranslation by remember { mutableStateOf(false) }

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
            EnglishHeader(node?.title ?: "Podcast", "Listening · Nível $levelNumber", onBack)
        }
        if (podcast == null || podcast.audioUrl.isBlank()) {
            item(key = "soon") {
                Text(
                    "Os podcasts de listening chegam nos níveis mais avançados, " +
                        "só com palavras que você já sabe.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        } else {
            item(key = "transcript") {
                Text(
                    podcast.transcript.joinToString(" ") { it.word },
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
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
                                            Color(0xFF0E9F8A)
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
                                com.mentoria.app.data.model.EnglishPodcastReport(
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
    var wrongWordsText by remember { mutableStateOf("") }
    var finished by remember { mutableStateOf(false) }
    var savedWords by remember { mutableStateOf<List<String>>(emptyList()) }

    // Full player over the bundled dictation audio.
    val player = remember(dictation?.audio) {
        if (dictation == null || dictation.audio.isBlank()) {
            null
        } else {
            runCatching {
                val afd = context.assets.openFd(dictation.audio)
                MediaPlayer().apply {
                    setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                    prepare()
                }.also { afd.close() }
            }.getOrNull()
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
        player?.setOnCompletionListener {
            playing = false
            positionMs = durationMs
        }
        onDispose {
            runCatching { player?.stop() }
            player?.release()
        }
    }
    LaunchedEffect(player) {
        if (player != null && player.duration > 0) {
            durationMs = player.duration.toLong()
        }
        while (true) {
            if (player != null && playing && !scrubbing) {
                positionMs = runCatching { player.currentPosition.toLong() }
                    .getOrDefault(positionMs)
            }
            kotlinx.coroutines.delay(250)
        }
    }

    fun togglePlay() {
        val mp = player ?: return
        if (playing) {
            mp.pause()
            playing = false
        } else {
            if (durationMs > 0 && positionMs >= durationMs - 200) {
                mp.seekTo(0)
                positionMs = 0
            }
            runCatching {
                mp.playbackParams = PlaybackParams().setSpeed(speed)
            }
            mp.start()
            playing = true
        }
    }

    fun seekBy(deltaMs: Long) {
        val mp = player ?: return
        val target = (positionMs + deltaMs).coerceIn(0L, durationMs.coerceAtLeast(0L))
        mp.seekTo(target.toInt())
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
                node?.title ?: "Desafio de escrita",
                "Ditado · Nível $levelNumber",
                onBack,
            )
        }
        if (dictation == null || dictation.audio.isBlank() || player == null) {
            item(key = "soon") {
                Text(
                    "Este ditado chega em breve.",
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
                                player?.seekTo(positionMs.toInt())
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
                                Text(
                                    dictation.transcript,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onBackground,
                                )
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
                                        com.mentoria.app.data.model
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
                                Text("Concluir ditado")
                            }
                        } else {
                            Text(
                                if (savedWords.isNotEmpty()) {
                                    "Ditado concluído. Salvas como dificuldade " +
                                        "de escrita: ${savedWords.joinToString(", ")}."
                                } else {
                                    "Ditado concluído. Nenhuma palavra errada — ótimo!"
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
