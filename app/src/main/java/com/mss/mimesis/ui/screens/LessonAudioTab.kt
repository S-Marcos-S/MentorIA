package com.mss.mimesis.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Forward10
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay10
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mss.mimesis.data.audio.AudioEngineMode
import com.mss.mimesis.data.audio.AudioPlaybackState
import com.mss.mimesis.ui.components.EditorialCard
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.components.MathText
import kotlin.math.abs
import kotlin.math.sin

@Composable
fun LessonAudioTab(
    lessonTitle: String,
    audioState: AudioPlaybackState,
    isOffline: Boolean,
    onTogglePlay: () -> Unit,
    onSeekBy: (Long) -> Unit,
    onSeekFraction: (Float) -> Unit,
    onCycleSpeed: () -> Unit,
    onSelectParagraph: (Int) -> Unit,
) {
    val extended = MentorIaThemeDefaults.extended
    val isPodcastDialogue = audioState.paragraphs.any { parsePodcastSpeaker(it).first != null }
    val fraction = if (audioState.durationMs > 0L) {
        (audioState.positionMs.toFloat() / audioState.durationMs.toFloat()).coerceIn(0f, 1f)
    } else if (audioState.paragraphs.isNotEmpty()) {
        (audioState.activeParagraphIndex.toFloat() / audioState.paragraphs.size.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
    } else 0f

    val listState = rememberLazyListState()

    // Keep the paragraph being narrated on screen while playing. The player
    // card and the transcript header occupy the first two list positions.
    LaunchedEffect(audioState.activeParagraphIndex, audioState.isPlaying) {
        if (audioState.isPlaying && audioState.paragraphs.isNotEmpty()) {
            listState.animateScrollToItem(audioState.activeParagraphIndex + 2)
        }
    }

    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Minimalist audio player card
        item(key = "player") {
            EditorialCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    val headerBadge = when {
                        audioState.mode == AudioEngineMode.MEDIA_FILE && isPodcastDialogue -> "Podcast da Aula"
                        audioState.mode == AudioEngineMode.MEDIA_FILE -> "Aula em Áudio"
                        else -> "Aula em Voz · TTS"
                    }
                    Text(
                        text = headerBadge,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        softWrap = false,
                    )
                    MathText(
                        text = lessonTitle,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )

                    MinimalWaveform(
                        isPlaying = audioState.isPlaying,
                        progressFraction = fraction,
                    )

                    Column(modifier = Modifier.fillMaxWidth()) {
                        Slider(
                            value = fraction,
                            onValueChange = onSeekFraction,
                            colors = SliderDefaults.colors(
                                thumbColor = MaterialTheme.colorScheme.primary,
                                activeTrackColor = MaterialTheme.colorScheme.primary,
                                inactiveTrackColor = extended.cardBorder,
                            ),
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text = formatClockMs(audioState.positionMs),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                softWrap = false,
                            )
                            Text(
                                text = formatClockMs(audioState.durationMs),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }

                    // Primary playback controls
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(24.dp),
                    ) {
                        IconButton(onClick = { onSeekBy(-15_000L) }) {
                            Icon(
                                imageVector = Icons.Rounded.Replay10,
                                contentDescription = "Voltar",
                                tint = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.size(28.dp),
                            )
                        }
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary)
                                .clickable(onClick = onTogglePlay),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = if (audioState.isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                contentDescription = if (audioState.isPlaying) "Pausar" else "Reproduzir",
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(32.dp),
                            )
                        }
                        IconButton(onClick = { onSeekBy(15_000L) }) {
                            Icon(
                                imageVector = Icons.Rounded.Forward10,
                                contentDescription = "Avançar",
                                tint = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.size(28.dp),
                            )
                        }
                    }

                    // Secondary single-line non-wrapping pills
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        val speedLabel = if (audioState.speed % 1f == 0f) {
                            "${audioState.speed.toInt()}.0x"
                        } else {
                            "${audioState.speed}x"
                        }
                        AudioChip(
                            label = speedLabel,
                            onClick = onCycleSpeed,
                        )
                        AudioChip(
                            label = when {
                                audioState.mode == AudioEngineMode.MEDIA_FILE && isPodcastDialogue -> "Podcast HD"
                                audioState.mode == AudioEngineMode.MEDIA_FILE -> "Áudio HD"
                                else -> "Voz TTS"
                            },
                            icon = Icons.Rounded.GraphicEq,
                            onClick = null,
                        )
                        if (isOffline || audioState.isOfflineAudio) {
                            AudioChip(
                                label = "Offline",
                                icon = Icons.Rounded.Check,
                                onClick = null,
                            )
                        }
                    }
                }
            }
        }

        // Interactive synchronized transcript
        if (audioState.paragraphs.isNotEmpty()) {
            item(key = "transcript_header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = if (isPodcastDialogue) "Roteiro do Podcast" else "Transcrição",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        softWrap = false,
                    )
                    Text(
                        text = "Sincronizada",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
            }

            itemsIndexed(audioState.paragraphs, key = { idx, _ -> "p_$idx" }) { index, paragraph ->
                val isActive = index == audioState.activeParagraphIndex
                val (speaker, body) = parsePodcastSpeaker(paragraph)
                val cardBg by animateColorAsState(
                    targetValue = if (isActive) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f) else extended.cardBackground,
                    animationSpec = tween(220),
                    label = "transcriptBg",
                )
                val border by animateColorAsState(
                    targetValue = if (isActive) MaterialTheme.colorScheme.primary else extended.cardBorder,
                    animationSpec = tween(220),
                    label = "transcriptBorder",
                )

                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 14.dp,
                    containerColor = cardBg,
                    borderColor = border,
                    onClick = { onSelectParagraph(index) },
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        if (speaker != null) {
                            val isLucas = speaker.equals("Lucas", ignoreCase = true)
                            val speakerColor = if (isLucas) extended.success else MaterialTheme.colorScheme.primary
                            Text(
                                text = speaker,
                                style = MaterialTheme.typography.labelMedium,
                                color = speakerColor,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                        MathText(
                            text = body,
                            style = MaterialTheme.typography.bodyLarge,
                            color = if (isActive) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MinimalWaveform(
    isPlaying: Boolean,
    progressFraction: Float,
) {
    val extended = MentorIaThemeDefaults.extended
    val transition = rememberInfiniteTransition(label = "waveform")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 6.283185f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "wavePhase",
    )

    val barCount = 24
    val baseHeights = listOf(14, 22, 34, 24, 42, 30, 48, 36, 44, 26, 38, 20, 32, 46, 28, 36, 22, 40, 30, 24, 34, 20, 26, 16)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        for (i in 0 until barCount) {
            val active = (i.toFloat() / barCount.toFloat()) <= progressFraction
            val pulse = if (isPlaying) {
                0.7f + 0.35f * abs(sin(phase + i * 0.45f))
            } else 1f
            val h = (baseHeights[i % baseHeights.size] * pulse).dp
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(h)
                    .clip(RoundedCornerShape(4.dp))
                    .background(if (active) MaterialTheme.colorScheme.primary else extended.cardBorder),
            )
        }
    }
}

@Composable
private fun AudioChip(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    onClick: (() -> Unit)?,
) {
    val extended = MentorIaThemeDefaults.extended
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
        shape = RoundedCornerShape(10.dp),
        color = extended.subtleSurface,
        border = BorderStroke(1.dp, extended.cardBorder),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(14.dp),
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                softWrap = false,
            )
        }
    }
}

private fun formatClockMs(ms: Long): String {
    val totalSeconds = (ms / 1000L).coerceAtLeast(0L)
    val mins = totalSeconds / 60L
    val secs = totalSeconds % 60L
    return String.format("%02d:%02d", mins, secs)
}

private val PODCAST_SPEAKER_REGEX = Regex("^(Clara|Lucas)\\s*:\\s*(.+)$", RegexOption.IGNORE_CASE)

private fun parsePodcastSpeaker(paragraph: String): Pair<String?, String> {
    val match = PODCAST_SPEAKER_REGEX.matchEntire(paragraph.trim()) ?: return null to paragraph
    val rawName = match.groupValues[1]
    val normalized = rawName.replaceFirstChar { it.uppercase() }
    return normalized to match.groupValues[2].trim()
}
