package com.mss.mimesis.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.mss.mimesis.data.model.DownloadState
import com.mss.mimesis.data.model.InteractiveBlock
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults

/**
 * Hairline bordered surface matching Mimesis's editorial minimalist aesthetic
 * in both Pure Black AMOLED and Light themes.
 */
@Composable
fun EditorialCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 16.dp,
    borderColor: Color = MentorIaThemeDefaults.extended.cardBorder,
    borderWidth: Dp = 1.dp,
    containerColor: Color = MentorIaThemeDefaults.extended.cardBackground,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    val extended = MentorIaThemeDefaults.extended
    val shape = RoundedCornerShape(cornerRadius)
    Surface(
        modifier = modifier
            .clip(shape)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
        shape = shape,
        color = containerColor,
        border = BorderStroke(borderWidth, borderColor),
        tonalElevation = 0.dp,
        // Soft shadow in the light theme lifts white cards off the grayish
        // background; the AMOLED theme stays flat on pure black.
        shadowElevation = if (extended.isPureBlackDark) 0.dp else 2.dp,
    ) {
        content()
    }
}

/**
 * Single-line non-wrapping pill used for filter chips, lesson mode tabs, and
 * compact action buttons. Never wraps text onto two lines.
 */
@Composable
fun SingleLinePill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    paddingValues: PaddingValues = PaddingValues(horizontal = 14.dp, vertical = 9.dp),
) {
    val extended = MentorIaThemeDefaults.extended
    val bgColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primary else extended.cardBackground,
        animationSpec = tween(180),
        label = "pillBg",
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
        animationSpec = tween(180),
        label = "pillFg",
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primary else extended.cardBorder,
        animationSpec = tween(180),
        label = "pillBorder",
    )

    Surface(
        modifier = modifier
            .clip(CircleShape)
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = bgColor,
        border = BorderStroke(1.dp, borderColor),
    ) {
        Row(
            modifier = Modifier.padding(paddingValues),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(16.dp),
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = contentColor,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

/**
 * Refined single-line visual badge indicating newly cataloged subjects and lessons.
 * Respects AMOLED pure black and editorial light themes with zero line wrapping.
 */
@Composable
fun NovaBadge(
    modifier: Modifier = Modifier,
    label: String = "Nova",
) {
    val extended = MentorIaThemeDefaults.extended
    val bgColor = if (extended.isPureBlackDark) {
        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
    } else {
        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.75f)
    }
    val borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
    val contentColor = MaterialTheme.colorScheme.primary

    Surface(
        modifier = modifier.clip(RoundedCornerShape(6.dp)),
        shape = RoundedCornerShape(6.dp),
        color = bgColor,
        border = BorderStroke(1.dp, borderColor),
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(5.dp)
                    .clip(CircleShape)
                    .background(contentColor),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.sp,
                    lineHeight = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.3.sp,
                ),
                color = contentColor,
                maxLines = 1,
                softWrap = false,
            )
        }
    }
}

/**
 * Compact non-wrapping offline download pill button with live circular progress.
 */
@Composable
fun OfflineActionPill(
    state: DownloadState,
    onDownload: () -> Unit,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val extended = MentorIaThemeDefaults.extended
    val isDownloaded = state is DownloadState.Downloaded
    val isDownloading = state is DownloadState.Downloading

    val bgColor = when {
        isDownloaded -> extended.successContainer
        else -> extended.cardBackground
    }
    val borderColor = when {
        isDownloaded -> extended.success.copy(alpha = 0.45f)
        else -> extended.cardBorder
    }
    val tint = when {
        isDownloaded -> extended.success
        else -> MaterialTheme.colorScheme.onSurface
    }

    Surface(
        modifier = modifier
            .clip(CircleShape)
            .clickable(enabled = !isDownloading) {
                if (isDownloaded) onRemove() else onDownload()
            },
        shape = CircleShape,
        color = bgColor,
        border = BorderStroke(1.dp, borderColor),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            when (state) {
                is DownloadState.Downloading -> {
                    CircularProgressIndicator(
                        progress = { state.progress },
                        modifier = Modifier.size(15.dp),
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Text(
                        text = "${(state.progress * 100).toInt()}%",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        softWrap = false,
                    )
                }

                is DownloadState.Downloaded -> {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = tint,
                        modifier = Modifier.size(15.dp),
                    )
                    Text(
                        text = "Offline",
                        style = MaterialTheme.typography.labelMedium,
                        color = tint,
                        maxLines = 1,
                        softWrap = false,
                    )
                }

                else -> {
                    Icon(
                        imageVector = Icons.Rounded.Download,
                        contentDescription = null,
                        tint = tint,
                        modifier = Modifier.size(15.dp),
                    )
                    Text(
                        text = "Baixar",
                        style = MaterialTheme.typography.labelMedium,
                        color = tint,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
            }
        }
    }
}

fun parseHexColor(hex: String, fallback: Color = Color(0xFF2563EB)): Color {
    return runCatching {
        val clean = hex.trim().removePrefix("#")
        val longVal = clean.toLong(16)
        val argb = when (clean.length) {
            6 -> 0xFF000000 or longVal
            8 -> longVal
            else -> return fallback
        }
        Color(argb)
    }.getOrDefault(fallback)
}

fun formatByteSize(bytes: Long): String {
    if (bytes <= 0L) return "0 KB"
    val kb = bytes / 1024.0
    if (kb < 1024.0) return "${kb.toInt().coerceAtLeast(1)} KB"
    val mb = kb / 1024.0
    return String.format("%.1f MB", mb)
}

fun formatCompactCount(count: Int): String {
    return when {
        count >= 1000 -> String.format("%.1fk", count / 1000.0)
        else -> count.toString()
    }
}

sealed interface MarkdownBlock {
    data class Heading(val level: Int, val text: String) : MarkdownBlock
    data class Paragraph(val text: String) : MarkdownBlock
    data class Bullet(val text: String) : MarkdownBlock
    data class ImageBlock(val caption: String, val path: String) : MarkdownBlock
    data class KeyPointsBox(val title: String, val bullets: List<String>) : MarkdownBlock
    data class MathBlock(val latex: String) : MarkdownBlock

    /** `[[interactive:id]]` marker: renders the interactive.json block with this id. */
    data class Interactive(val id: String) : MarkdownBlock
}

private val IMAGE_MD_REGEX = Regex("""^!\[(.*?)]\((.+?)\)$""")

/**
 * Parses clean editorial lesson markdown into structured visual blocks,
 * elevating '## Pontos-chave' sections into callouts and rendering inline images.
 */
fun parseEditorialMarkdown(raw: String): List<MarkdownBlock> {
    val lines = raw.lines()
    val blocks = mutableListOf<MarkdownBlock>()
    var inKeyPoints = false
    val keyPointBullets = mutableListOf<String>()

    fun flushKeyPoints() {
        if (keyPointBullets.isNotEmpty()) {
            blocks.add(MarkdownBlock.KeyPointsBox("Pontos-chave", keyPointBullets.toList()))
            keyPointBullets.clear()
        }
        inKeyPoints = false
    }

    var lineIndex = 0
    while (lineIndex < lines.size) {
        val rawLine = lines[lineIndex]
        lineIndex += 1
        var line = rawLine.trim()
        if (line.isEmpty()) continue
        // Interactive block marker: placement of a quick question / match
        // terms / true-false card from interactive.json in the reading flow.
        // A marker whose block is missing (legacy or unreadable file) is
        // hidden at render time, never shown as text.
        if (line.startsWith("[[interactive:") && line.endsWith("]]")) {
            val interactiveId = line.removePrefix("[[interactive:").removeSuffix("]]").trim()
            if (interactiveId.isNotEmpty()) {
                if (inKeyPoints) flushKeyPoints()
                blocks.add(MarkdownBlock.Interactive(interactiveId))
            }
            continue
        }
        // Horizontal rules are separators, not student-facing text.
        if (line == "---" || line == "***" || line == "___") continue
        // Blockquotes render as regular editorial paragraphs.
        if (line.startsWith("> ")) line = line.removePrefix("> ").trim()
        if (line.isEmpty()) continue

        // Display math block: $$...$$ on one line or spanning several.
        if (line.startsWith("$$")) {
            if (inKeyPoints) flushKeyPoints()
            val rest = line.removePrefix("$$")
            val singleLineClose = rest.indexOf("$$")
            if (singleLineClose >= 0) {
                val latex = rest.substring(0, singleLineClose).trim()
                if (latex.isNotEmpty()) blocks.add(MarkdownBlock.MathBlock(latex))
                val trailing = rest.substring(singleLineClose + 2).trim()
                if (trailing.isNotEmpty()) blocks.add(MarkdownBlock.Paragraph(trailing))
            } else {
                val latexLines = mutableListOf(rest)
                var closed = false
                while (lineIndex < lines.size) {
                    val next = lines[lineIndex].trim()
                    lineIndex += 1
                    val closeAt = next.indexOf("$$")
                    if (closeAt >= 0) {
                        latexLines.add(next.substring(0, closeAt))
                        closed = true
                        break
                    }
                    latexLines.add(next)
                }
                val latex = latexLines.joinToString("\n").trim()
                if (closed && latex.isNotEmpty()) {
                    blocks.add(MarkdownBlock.MathBlock(latex))
                } else if (latex.isNotEmpty()) {
                    // Unclosed display math degrades to a readable paragraph.
                    blocks.add(MarkdownBlock.Paragraph(latexToPlainText(latex)))
                }
            }
            continue
        }

        // Skip metadata header/bullet lines commonly generated at the top of lessons
        val cleanBullet = when {
            line.startsWith("- ") -> line.removePrefix("- ").trim()
            line.startsWith("* ") -> line.removePrefix("* ").trim()
            else -> null
        }
        if (cleanBullet != null) {
            val isMetadata = cleanBullet.startsWith("Matéria", ignoreCase = true) ||
                cleanBullet.startsWith("Tema", ignoreCase = true) ||
                cleanBullet.startsWith("Duração", ignoreCase = true) ||
                cleanBullet.startsWith("Flashcards", ignoreCase = true) ||
                cleanBullet.startsWith("Revisão", ignoreCase = true) ||
                cleanBullet.startsWith("Trilha", ignoreCase = true) ||
                cleanBullet.startsWith("Gerada em", ignoreCase = true) ||
                cleanBullet.startsWith("Status", ignoreCase = true) ||
                cleanBullet.startsWith("Data", ignoreCase = true) ||
                cleanBullet.startsWith("Nível", ignoreCase = true)
            if (isMetadata) continue
        }

        val imageMatch = IMAGE_MD_REGEX.matchEntire(line)
        if (imageMatch != null) {
            if (inKeyPoints) flushKeyPoints()
            blocks.add(
                MarkdownBlock.ImageBlock(
                    caption = imageMatch.groupValues[1].trim(),
                    path = imageMatch.groupValues[2].trim(),
                ),
            )
            continue
        }

        if (line.startsWith("### ")) {
            if (inKeyPoints) flushKeyPoints()
            blocks.add(MarkdownBlock.Heading(3, line.removePrefix("### ").trim()))
        } else if (line.startsWith("## ")) {
            val title = line.removePrefix("## ").trim()
            if (title.equals("Pontos-chave", ignoreCase = true) || title.equals("Pontos chave", ignoreCase = true)) {
                inKeyPoints = true
            } else {
                if (inKeyPoints) flushKeyPoints()
                blocks.add(MarkdownBlock.Heading(2, title))
            }
        } else if (line.startsWith("# ")) {
            if (inKeyPoints) flushKeyPoints()
            blocks.add(MarkdownBlock.Heading(1, line.removePrefix("# ").trim()))
        } else if (line.startsWith("- ") || line.startsWith("* ")) {
            val content = line.substring(2).trim()
            if (inKeyPoints) {
                keyPointBullets.add(content)
            } else {
                blocks.add(MarkdownBlock.Bullet(content))
            }
        } else {
            if (inKeyPoints) {
                keyPointBullets.add(line)
            } else {
                blocks.add(MarkdownBlock.Paragraph(line))
            }
        }
    }
    if (inKeyPoints) flushKeyPoints()
    return blocks
}

@Composable
fun MarkdownEditorialContent(
    blocks: List<MarkdownBlock>,
    fontScale: Float,
    imageModels: Map<String, Any> = emptyMap(),
    imageFallbackModels: Map<String, Any> = emptyMap(),
    isConceptWithLesson: ((String) -> Boolean)? = null,
    onConceptClick: ((String) -> Unit)? = null,
    interactiveBlocks: Map<String, InteractiveBlock> = emptyMap(),
    lessonKey: String = "",
    modifier: Modifier = Modifier,
) {
    val extended = MentorIaThemeDefaults.extended
    val primaryText = MaterialTheme.colorScheme.onBackground
    val secondaryText = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.88f)
    val accent = MaterialTheme.colorScheme.primary
    val conceptLinkColor = MaterialTheme.colorScheme.primary
    var zoomedImage by remember { mutableStateOf<Pair<Any, String>?>(null) }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        blocks.forEach { block ->
            when (block) {
                is MarkdownBlock.Heading -> {
                    val topSpace = if (block.level <= 2) 10.dp else 6.dp
                    Spacer(modifier = Modifier.height(topSpace))
                    MathText(
                        text = block.text,
                        style = when (block.level) {
                            1 -> MaterialTheme.typography.headlineMedium.copy(fontSize = (24f * fontScale).sp)
                            2 -> MaterialTheme.typography.titleLarge.copy(fontSize = (19f * fontScale).sp)
                            else -> MaterialTheme.typography.titleMedium.copy(fontSize = (16f * fontScale).sp)
                        },
                        color = primaryText,
                    )
                }

                is MarkdownBlock.Paragraph -> {
                    MathText(
                        text = block.text,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = (16f * fontScale).sp,
                            lineHeight = (26f * fontScale).sp,
                        ),
                        color = secondaryText,
                        boldColor = primaryText,
                        linkColor = conceptLinkColor,
                        isConceptWithLesson = isConceptWithLesson,
                        onConceptClick = onConceptClick,
                    )
                }

                is MarkdownBlock.MathBlock -> {
                    DisplayMath(
                        latex = block.latex,
                        fontSizeSp = 16f * fontScale,
                        color = primaryText,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                is MarkdownBlock.Bullet -> {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(top = 10.dp)
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(accent),
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        MathText(
                            text = block.text,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontSize = (15.5f * fontScale).sp,
                                lineHeight = (24.5f * fontScale).sp,
                            ),
                            color = secondaryText,
                            modifier = Modifier.weight(1f),
                            boldColor = primaryText,
                            linkColor = conceptLinkColor,
                            isConceptWithLesson = isConceptWithLesson,
                            onConceptClick = onConceptClick,
                        )
                    }
                }

                is MarkdownBlock.ImageBlock -> {
                    val primaryModel = imageModels[block.path]
                        ?: imageModels[block.path.substringAfterLast('/')]
                        ?: block.path
                    val fallbackModel = imageFallbackModels[block.path]
                        ?: imageFallbackModels[block.path.substringAfterLast('/')]
                    var model by remember(primaryModel, fallbackModel) {
                        mutableStateOf(primaryModel)
                    }
                    EditorialCard(
                        modifier = Modifier.fillMaxWidth(),
                        cornerRadius = 14.dp,
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            AsyncImage(
                                model = model,
                                onError = {
                                    // Primary R2 image failed: retry from GitHub.
                                    if (fallbackModel != null && model != fallbackModel) {
                                        model = fallbackModel
                                    }
                                },
                                contentDescription = block.caption,
                                contentScale = ContentScale.FillWidth,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 120.dp, max = 320.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { zoomedImage = model to block.caption },
                            )
                            if (block.caption.isNotBlank()) {
                                MathText(
                                    text = block.caption,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 4.dp),
                                )
                            }
                        }
                    }
                }

                is MarkdownBlock.Interactive -> {
                    // Missing block (legacy lesson, unreadable interactive.json)
                    // renders nothing — the marker never leaks as text.
                    interactiveBlocks[block.id]?.let { interactive ->
                        Spacer(modifier = Modifier.height(4.dp))
                        InteractiveLessonBlock(
                            block = interactive,
                            lessonKey = lessonKey,
                            fontScale = fontScale,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                    }
                }

                is MarkdownBlock.KeyPointsBox -> {
                    Spacer(modifier = Modifier.height(6.dp))
                    EditorialCard(
                        modifier = Modifier.fillMaxWidth(),
                        borderColor = accent.copy(alpha = 0.35f),
                        containerColor = extended.cardBackground,
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(IntrinsicSize.Min),
                        ) {
                            Box(
                                modifier = Modifier
                                    .width(4.dp)
                                    .fillMaxHeight()
                                    .background(accent),
                            )
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Lightbulb,
                                        contentDescription = null,
                                        tint = accent,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Text(
                                        text = block.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = primaryText,
                                    )
                                }
                                block.bullets.forEach { bullet ->
                                    MathText(
                                        text = "• $bullet",
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontSize = (14.5f * fontScale).sp,
                                            lineHeight = (22f * fontScale).sp,
                                        ),
                                        color = secondaryText,
                                        boldColor = primaryText,
                                        linkColor = conceptLinkColor,
                                        isConceptWithLesson = isConceptWithLesson,
                                        onConceptClick = onConceptClick,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    zoomedImage?.let { (model, caption) ->
        ZoomableImageDialog(
            model = model,
            caption = caption,
            onDismiss = { zoomedImage = null },
        )
    }
}

/**
 * Full-screen image viewer with pinch-to-zoom and pan, opened by tapping an
 * image inside the written lesson content. Double tap toggles zoom, the close
 * button or the system back gesture dismisses it.
 */
@Composable
private fun ZoomableImageDialog(
    model: Any,
    caption: String,
    onDismiss: () -> Unit,
) {
    var scale by remember(model) { mutableFloatStateOf(1f) }
    var offset by remember(model) { mutableStateOf(Offset.Zero) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black),
            contentAlignment = Alignment.Center,
        ) {
            AsyncImage(
                model = model,
                contentDescription = caption,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(model) {
                        detectTransformGestures { _, pan, zoom, _ ->
                            scale = (scale * zoom).coerceIn(1f, 5f)
                            offset = if (scale > 1f) offset + pan else Offset.Zero
                        }
                    }
                    .pointerInput(model) {
                        detectTapGestures(
                            onDoubleTap = {
                                if (scale > 1f) {
                                    scale = 1f
                                    offset = Offset.Zero
                                } else {
                                    scale = 2.5f
                                }
                            },
                        )
                    }
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale,
                        translationX = offset.x,
                        translationY = offset.y,
                    ),
            )
            IconButton(
                onClick = onDismiss,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = "Fechar",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp),
                )
            }
            if (caption.isNotBlank()) {
                MathText(
                    text = caption,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.85f),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                )
            }
        }
    }
}
