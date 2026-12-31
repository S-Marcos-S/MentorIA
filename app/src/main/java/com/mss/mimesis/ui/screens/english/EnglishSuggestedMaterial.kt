package com.mss.mimesis.ui.screens.english

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.mss.mimesis.data.model.EnglishLesson
import com.mss.mimesis.data.model.EnglishSuggestedSong
import com.mss.mimesis.data.model.EnglishSuggestedVideo
import com.mss.mimesis.data.model.isSuggestedMaterialUrl
import com.mss.mimesis.data.model.suggestedSongs
import com.mss.mimesis.data.model.suggestedVideos
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults

/**
 * "Material sugerido" at the end of an English lesson, before Fontes,
 * built to the approved Stitch screens (claro/escuro/inicial): separate
 * named Vídeos and Músicas sections, never mixed, an empty section
 * does not appear. Videos open in the existing official YouTube embed
 * (inline, one at a time); songs open externally in the student's own
 * music app. Lessons without suggested material render nothing.
 */
@Composable
internal fun EnglishSuggestedMaterialSection(
    lesson: EnglishLesson,
    palette: LessonPalette,
) {
    val videos = lesson.suggestedVideos()
    val songs = lesson.suggestedSongs()
    if (videos.isEmpty() && songs.isEmpty()) return
    val dark = MentorIaThemeDefaults.extended.isPureBlackDark
    var expandedVideoId by remember(lesson.id) { mutableStateOf<String?>(null) }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            "Material sugerido",
            fontSize = 24.sp,
            lineHeight = 32.sp,
            fontWeight = FontWeight.Bold,
            color = palette.text,
        )
        Spacer(Modifier.height(6.dp))
        Text(
            "Para continuar ouvindo o que você viu na aula",
            fontSize = 14.sp,
            lineHeight = 20.sp,
            color = palette.textVariant,
        )
        if (videos.isNotEmpty()) {
            Spacer(Modifier.height(24.dp))
            SuggestedSectionLabel("Vídeos", palette)
            Spacer(Modifier.height(12.dp))
            SuggestedCard(palette, dark) {
                videos.forEachIndexed { index, video ->
                    if (index > 0) SuggestedDivider(palette, dark)
                    SuggestedVideoRow(
                        video = video,
                        palette = palette,
                        dark = dark,
                        expanded = expandedVideoId == video.videoId,
                        onToggle = {
                            expandedVideoId =
                                if (expandedVideoId == video.videoId) {
                                    null
                                } else {
                                    video.videoId
                                }
                        },
                    )
                    if (expandedVideoId == video.videoId) {
                        Column(
                            modifier = Modifier.padding(
                                start = 14.dp,
                                end = 14.dp,
                                bottom = 14.dp,
                            ),
                        ) {
                            // Glossary first: words presented before watching.
                            if (video.glossary.isNotEmpty()) {
                                SuggestedGlossary(video, palette, dark)
                                Spacer(Modifier.height(12.dp))
                            }
                            EnglishYouTubePlayer(
                                youtubeId = video.videoId,
                                palette = palette,
                            )
                        }
                    }
                }
            }
        }
        if (songs.isNotEmpty()) {
            Spacer(Modifier.height(24.dp))
            SuggestedSectionLabel("Músicas", palette)
            Spacer(Modifier.height(12.dp))
            SuggestedCard(palette, dark) {
                songs.forEachIndexed { index, song ->
                    if (index > 0) SuggestedDivider(palette, dark)
                    SuggestedSongRow(song, palette)
                }
            }
        }
    }
}

@Composable
private fun SuggestedSectionLabel(text: String, palette: LessonPalette) {
    Text(
        text,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        fontWeight = FontWeight.SemiBold,
        color = palette.textVariant,
        modifier = Modifier.padding(horizontal = 4.dp),
    )
}

@Composable
private fun SuggestedCard(
    palette: LessonPalette,
    dark: Boolean,
    content: @Composable () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(if (dark) Color(0xFF1B1B1B) else Color.White)
            .then(
                if (dark) {
                    Modifier.border(
                        1.dp,
                        palette.cardBorder,
                        RoundedCornerShape(16.dp),
                    )
                } else {
                    Modifier
                },
            ),
    ) {
        content()
    }
}

@Composable
private fun SuggestedDivider(palette: LessonPalette, dark: Boolean) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(
                if (dark) Color(0xFF353535) else Color(0xFFE2E8F0),
            ),
    )
}

@Composable
private fun SuggestedVideoRow(
    video: EnglishSuggestedVideo,
    palette: LessonPalette,
    dark: Boolean,
    expanded: Boolean,
    onToggle: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggle)
            .padding(14.dp)
            .semantics {
                contentDescription = "Reproduzir vídeo: ${video.title}"
            },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(width = 80.dp, height = 56.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(palette.track),
            contentAlignment = Alignment.Center,
        ) {
            AsyncImage(
                model = "https://i.ytimg.com/vi/${video.videoId}/hqdefault.jpg",
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.20f)),
            )
            Icon(
                Icons.Rounded.PlayArrow,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp),
            )
        }
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                video.title,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = palette.text,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            val secondary = video.duration.ifBlank { video.channel }
            if (secondary.isNotBlank()) {
                Spacer(Modifier.height(2.dp))
                Text(
                    secondary,
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    color = palette.textVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
        Spacer(Modifier.width(14.dp))
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(
                    if (dark) Color(0xFF2A2A2A) else Color(0xFFDBEAFE),
                )
                .clickable(onClick = onToggle),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                if (expanded) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                contentDescription = null,
                tint = if (dark) Color(0xFFB8C4FF) else Color(0xFF1E40AF),
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

@Composable
/**
 * Glossary of one suggested video: each word with pronunciation,
 * translation and its audio, presented above the player.
 */
@Composable
private fun SuggestedGlossary(
    video: EnglishSuggestedVideo,
    palette: LessonPalette,
    dark: Boolean,
) {
    val audio = rememberEnglishAudio()
    Column {
        video.glossary.forEachIndexed { index, word ->
            if (index > 0) Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        word.en,
                        fontSize = 15.sp,
                        lineHeight = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = palette.text,
                    )
                    val detail = listOf(word.pronunciation, word.translation)
                        .filter { it.isNotBlank() }
                        .joinToString(" · ")
                    if (detail.isNotBlank()) {
                        Text(
                            detail,
                            fontSize = 13.sp,
                            lineHeight = 18.sp,
                            color = palette.textVariant,
                        )
                    }
                }
                if (word.audio.isNotBlank()) {
                    Spacer(Modifier.width(12.dp))
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(
                                if (dark) Color(0xFF2A2A2A) else Color(0xFFDBEAFE),
                            )
                            .clickable { audio.play(word.audio, false) }
                            .semantics {
                                contentDescription = "Ouvir: ${word.en}"
                            },
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            Icons.Rounded.VolumeUp,
                            contentDescription = null,
                            tint = if (dark) {
                                Color(0xFFB8C4FF)
                            } else {
                                Color(0xFF1E40AF)
                            },
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SuggestedSongRow(song: EnglishSuggestedSong, palette: LessonPalette) {
    val context = LocalContext.current
    fun open(url: String) {
        runCatching {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            if (song.artist.isBlank()) {
                song.title
            } else {
                "${song.title} — ${song.artist}"
            },
            fontSize = 14.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight.Medium,
            color = palette.text,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
        )
        Spacer(Modifier.width(12.dp))
        Row {
            if (song.youtubeMusicUrl.isSuggestedMaterialUrl()) {
                MusicServiceButton(
                    description = "Ouvir no YouTube Music",
                    onClick = { open(song.youtubeMusicUrl) },
                ) { YouTubeMusicIcon() }
            }
            if (song.spotifyUrl.isSuggestedMaterialUrl()) {
                Spacer(Modifier.width(8.dp))
                MusicServiceButton(
                    description = "Ouvir no Spotify",
                    onClick = { open(song.spotifyUrl) },
                ) { SpotifyIcon() }
            }
            if (song.appleMusicUrl.isSuggestedMaterialUrl()) {
                Spacer(Modifier.width(8.dp))
                MusicServiceButton(
                    description = "Ouvir no Apple Music",
                    onClick = { open(song.appleMusicUrl) },
                ) { AppleMusicIcon() }
            }
        }
    }
}

/** 40dp touch target around the 36dp service icon. */
@Composable
private fun MusicServiceButton(
    description: String,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .clickable(onClick = onClick)
            .semantics { contentDescription = description },
        contentAlignment = Alignment.Center,
    ) {
        icon()
    }
}

/**
 * Service icons drawn as vectors faithful to each brand mark (no
 * third-party assets): YouTube Music's red disc with white ring and
 * play triangle, Spotify's green disc with the three black arcs, and
 * Apple Music's pink-red gradient disc with the white note.
 */
@Composable
private fun YouTubeMusicIcon() {
    Canvas(modifier = Modifier.size(36.dp)) {
        val s = size.minDimension
        drawCircle(color = Color(0xFFFF0000), radius = s / 2f)
        drawCircle(
            color = Color.White,
            radius = s * 0.30f,
            style = Stroke(width = s * 0.055f),
        )
        val triangle = Path().apply {
            moveTo(s * 0.435f, s * 0.405f)
            lineTo(s * 0.435f, s * 0.595f)
            lineTo(s * 0.60f, s * 0.50f)
            close()
        }
        drawPath(triangle, color = Color.White)
    }
}

@Composable
private fun SpotifyIcon() {
    Canvas(modifier = Modifier.size(36.dp)) {
        val s = size.minDimension
        drawCircle(color = Color(0xFF1DB954), radius = s / 2f)
        val ink = Color(0xFF191414)
        // Three nested arcs bowing upward, tilted like the brand mark.
        rotate(degrees = -8f, pivot = center) {
            val arcs = listOf(
                Triple(0.36f, 0.33f, 0.058f),
                Triple(0.27f, 0.235f, 0.052f),
                Triple(0.18f, 0.14f, 0.046f),
            )
            arcs.forEachIndexed { index, (rx, ry, stroke) ->
                val cy = s * (0.60f - index * 0.015f)
                drawArc(
                    color = ink,
                    startAngle = 198f,
                    sweepAngle = 144f,
                    useCenter = false,
                    topLeft = Offset(center.x - s * rx, cy - s * ry),
                    size = Size(s * rx * 2f, s * ry * 2f),
                    style = Stroke(width = s * stroke, cap = StrokeCap.Round),
                )
            }
        }
    }
}

@Composable
private fun AppleMusicIcon() {
    Canvas(modifier = Modifier.size(36.dp)) {
        val s = size.minDimension
        drawCircle(
            brush = Brush.linearGradient(
                colors = listOf(Color(0xFFFB5C74), Color(0xFFFA233B)),
                start = Offset(0f, 0f),
                end = Offset(0f, s),
            ),
            radius = s / 2f,
        )
        // White eighth note: tilted head, stem and curved flag.
        rotate(degrees = -18f, pivot = Offset(s * 0.40f, s * 0.68f)) {
            drawOval(
                color = Color.White,
                topLeft = Offset(s * 0.29f, s * 0.60f),
                size = Size(s * 0.22f, s * 0.16f),
            )
        }
        drawRoundRect(
            color = Color.White,
            topLeft = Offset(s * 0.485f, s * 0.30f),
            size = Size(s * 0.06f, s * 0.385f),
            cornerRadius = CornerRadius(s * 0.02f, s * 0.02f),
        )
        val flag = Path().apply {
            moveTo(s * 0.545f, s * 0.30f)
            quadraticBezierTo(s * 0.70f, s * 0.34f, s * 0.685f, s * 0.50f)
            quadraticBezierTo(s * 0.67f, s * 0.60f, s * 0.545f, s * 0.55f)
            close()
        }
        drawPath(flag, color = Color.White)
    }
}
