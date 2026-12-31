package com.mss.mimesis.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mss.mimesis.data.model.DownloadState
import com.mss.mimesis.data.model.LessonItem
import com.mss.mimesis.data.model.displayTitle
import com.mss.mimesis.ui.components.EditorialCard
import com.mss.mimesis.ui.components.NovaBadge
import com.mss.mimesis.ui.components.formatByteSize
import com.mss.mimesis.ui.components.parseHexColor
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.viewmodel.MainViewModel

/** Brand blue of the approved Temas/Aulas preview, same in both themes. */
private val PreviewBlue = Color(0xFF2563EB)

/** Card surface from the preview: white on light, #17181C on pure black. */
private fun previewCardColor(isDark: Boolean): Color =
    if (isDark) Color(0xFF17181C) else Color.White

private fun previewCardBorderColor(isDark: Boolean): Color =
    if (isDark) Color(0xFF26282F) else Color(0xFFE2E6EE)

/**
 * One cronograma topic with its lessons, in pedagogical order. [weight] is
 * the ENEM incidence weight (1-5), or null when there is no weight data for
 * this subject/topic — then no badge is shown.
 */
private data class TopicGroup(
    val key: String,
    val title: String,
    val lessons: List<LessonItem>,
    val weight: Int?,
)

/** Flat rows of the Temas list: topic cards plus their expanded lessons. */
private sealed interface SubjectRow {
    val rowKey: String

    data class Topic(val group: TopicGroup, val expanded: Boolean) : SubjectRow {
        override val rowKey: String get() = "tema:${group.key}"
    }

    data class Lesson(val lesson: LessonItem, val indented: Boolean) : SubjectRow {
        override val rowKey: String get() = "aula:${lesson.id}"
    }
}

private val LessonPartIdRegex = Regex("""^(.+)-p\d+-.+$""")
private val LessonCodePrefixRegex = Regex("""^\d+(\.\d+)?\s*[-–—:]\s*""")
private val LessonDepthSuffixRegex =
    Regex("""\s*\((Fundamentos|Aprofundamento|Avançado|Básico|Intermediário)\)\s*$""", RegexOption.IGNORE_CASE)

/** Lesson title without its internal code/depth markers, never truncated. */
private fun cleanTopicTitle(title: String): String =
    title.replace(LessonCodePrefixRegex, "")
        .replace(LessonDepthSuffixRegex, "")
        .trim()
        .ifBlank { title.trim() }

/**
 * Groups the subject's lessons by cronograma topic ([LessonItem.curriculumTopicId],
 * title from the cronograma). Lessons without a topic id (legacy catalog,
 * non-ENEM subjects, older manifests) fall back to the `-p1/-p2/-p3` id
 * pattern when present, otherwise each lesson is its own topic. Topic order
 * follows the first lesson's pedagogical order, same as the Aulas view.
 *
 * Weights only apply when at least one topic of this subject has a known
 * weight; a known subject's topic missing from the weights file falls back
 * to weight 3 ("Cai"). With no weight data at all every weight is null, so
 * the Essencial card and the badges stay hidden.
 */
private fun groupLessonsByTopic(
    lessons: List<LessonItem>,
    weights: Map<String, Int>,
): List<TopicGroup> {
    val grouped = LinkedHashMap<String, MutableList<LessonItem>>()
    val titles = mutableMapOf<String, String>()
    for (lesson in lessons.sortedBy { it.order }) {
        val topicId = lesson.curriculumTopicId?.takeIf { it.isNotBlank() }
        val key: String
        val title: String
        if (topicId != null) {
            key = "topic:$topicId"
            title = lesson.curriculumTopicTitle?.takeIf { it.isNotBlank() }
                ?: cleanTopicTitle(lesson.title)
        } else {
            val partPrefix = LessonPartIdRegex.matchEntire(lesson.id)?.groupValues?.get(1)
            key = if (partPrefix != null) "part:$partPrefix" else "lesson:${lesson.id}"
            title = cleanTopicTitle(lesson.title)
        }
        grouped.getOrPut(key) { mutableListOf() }.add(lesson)
        if (key !in titles) titles[key] = title
    }

    val subjectHasWeights = grouped.keys.any { key ->
        key.startsWith("topic:") && weights.containsKey(key.removePrefix("topic:"))
    }
    return grouped.map { (key, topicLessons) ->
        val topicId = key.removePrefix("topic:").takeIf { key.startsWith("topic:") }
        // No invented weights: a topic absent from the incidence file shows no badge.
        val weight = if (subjectHasWeights && topicId != null) {
            weights[topicId]?.coerceIn(1, 5)
        } else {
            null
        }
        TopicGroup(
            key = key,
            title = titles[key] ?: cleanTopicTitle(topicLessons.first().title),
            lessons = topicLessons,
            weight = weight,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectDetailScreen(
    subjectId: String,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onOpenLesson: (subjectId: String, lessonId: String) -> Unit,
) {
    val manifest by viewModel.manifest.collectAsState()
    val downloadStates by viewModel.downloadStates.collectAsState()
    val offlineIndex by viewModel.offlineIndex.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val isSyncing by viewModel.isSyncing.collectAsState()
    val enemTopicWeights by viewModel.enemTopicWeights.collectAsState()
    val pullToRefreshState = rememberPullToRefreshState()
    val extended = MentorIaThemeDefaults.extended
    val unreadLessonIds = remember(progress.unreadNewLessonIds) {
        progress.unreadNewLessonIds.toSet()
    }

    // Temas is the default view; the toggle keeps Temas first.
    var showTemas by rememberSaveable(subjectId) { mutableStateOf(true) }
    var expandedTopicKeys by remember(subjectId) { mutableStateOf<Set<String>>(emptySet()) }

    LaunchedEffect(subjectId) {
        viewModel.loadEnemTopicWeights()
    }

    val subject = manifest.subjects.firstOrNull { it.id == subjectId }
    if (subject == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "Matéria não encontrada.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        return
    }

    val accent = parseHexColor(subject.accentColor)
    val hasNewLessons = remember(subject.lessons, unreadLessonIds) {
        subject.lessons.any { it.id in unreadLessonIds }
    }
    val anyDownloading = subject.lessons.any { downloadStates[it.id] is DownloadState.Downloading }
    val offlineCount = subject.lessons.count { offlineIndex.lessons.containsKey(it.id) }
    val allDownloaded = subject.lessons.isNotEmpty() && offlineCount == subject.lessons.size

    val sortedLessons = remember(subject.lessons) { subject.lessons.sortedBy { it.order } }
    val displayTitles = remember(subject.lessons) {
        subject.lessons.associate { it.id to subject.displayTitle(it) }
    }
    val topicGroups = remember(subject.lessons, enemTopicWeights) {
        groupLessonsByTopic(subject.lessons, enemTopicWeights)
    }
    // "Essencial do ENEM": lessons of the topics that fall the most (weight 4-5).
    val essentialLessons = remember(topicGroups) {
        topicGroups.filter { (it.weight ?: 0) >= 4 }.flatMap { it.lessons }
    }
    val essentialCompleted = essentialLessons.count {
        progress.lessons[it.id]?.manuallyCompleted == true
    }
    val rows: List<SubjectRow> = remember(showTemas, topicGroups, expandedTopicKeys, sortedLessons) {
        if (showTemas) {
            buildList {
                for (group in topicGroups) {
                    val expanded = group.key in expandedTopicKeys
                    add(SubjectRow.Topic(group, expanded))
                    if (expanded) {
                        group.lessons.forEach { add(SubjectRow.Lesson(it, indented = true)) }
                    }
                }
            }
        } else {
            sortedLessons.map { SubjectRow.Lesson(it, indented = false) }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding(),
    ) {
        // Minimal top app bar with download button opposite to subject title
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Voltar",
                    tint = MaterialTheme.colorScheme.onBackground,
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = subject.name,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                    )
                    if (hasNewLessons) {
                        NovaBadge()
                    }
                }
                Text(
                    text = "${subject.lessonCount} aulas · ${subject.category}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            IconButton(
                onClick = {
                    if (!anyDownloading && !allDownloaded) {
                        viewModel.downloadSubject(subject)
                    }
                },
                enabled = !anyDownloading && !allDownloaded,
            ) {
                when {
                    anyDownloading -> CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    allDownloaded -> Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = "Matéria disponível offline",
                        tint = extended.success,
                        modifier = Modifier.size(22.dp),
                    )
                    else -> Icon(
                        imageVector = Icons.Rounded.Download,
                        contentDescription = "Baixar matéria completa",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp),
                    )
                }
            }
        }

        PullToRefreshBox(
            isRefreshing = isSyncing,
            onRefresh = { viewModel.syncNow() },
            modifier = Modifier.fillMaxSize(),
            state = pullToRefreshState,
            indicator = {
                PullToRefreshDefaults.Indicator(
                    state = pullToRefreshState,
                    isRefreshing = isSyncing,
                    modifier = Modifier.align(Alignment.TopCenter),
                    containerColor = extended.cardBackground,
                    color = MaterialTheme.colorScheme.primary,
                )
            },
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 6.dp, bottom = GlassBarBottomPadding),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (essentialLessons.isNotEmpty()) {
                    item(key = "essencial-enem") {
                        EssencialEnemCard(
                            total = essentialLessons.size,
                            completed = essentialCompleted,
                        )
                    }
                }
                item(key = "temas-aulas-toggle") {
                    TemasAulasToggle(
                        showTemas = showTemas,
                        onShowTemasChange = { showTemas = it },
                    )
                }
                items(rows, key = { it.rowKey }) { row ->
                    when (row) {
                        is SubjectRow.Topic -> TopicRowCard(
                            group = row.group,
                            expanded = row.expanded,
                            onClick = {
                                expandedTopicKeys = if (row.expanded) {
                                    expandedTopicKeys - row.group.key
                                } else {
                                    expandedTopicKeys + row.group.key
                                }
                            },
                        )
                        is SubjectRow.Lesson -> {
                            val lesson = row.lesson
                            Box(
                                modifier = Modifier.padding(start = if (row.indented) 14.dp else 0.dp),
                            ) {
                                LessonRowCard(
                                    lesson = lesson,
                                    displayTitle = displayTitles[lesson.id] ?: lesson.title,
                                    isCompleted = progress.lessons[lesson.id]?.manuallyCompleted == true,
                                    isNew = lesson.id in unreadLessonIds,
                                    isSkipped = lesson.id in progress.skippedLessonIds,
                                    onUndoSkip = { viewModel.setLessonSkipped(lesson.id, false) },
                                    onClick = { onOpenLesson(subject.id, lesson.id) },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/** Blue "Essencial do ENEM" card: high-incidence lessons and their progress. */
@Composable
private fun EssencialEnemCard(
    total: Int,
    completed: Int,
) {
    val fraction = if (total > 0) {
        (completed.toFloat() / total.toFloat()).coerceIn(0f, 1f)
    } else {
        0f
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(PreviewBlue)
            .padding(horizontal = 20.dp, vertical = 18.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Essencial do ENEM",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                ),
                color = Color.White,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = "$completed de $total",
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = Color.White,
                maxLines = 1,
                softWrap = false,
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = if (total == 1) {
                "1 aula com os temas que mais caem"
            } else {
                "$total aulas com os temas que mais caem"
            },
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.85f),
        )
        Spacer(modifier = Modifier.height(14.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.35f)),
        ) {
            if (fraction > 0f) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(fraction)
                        .height(8.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                )
            }
        }
    }
}

/** Pill toggle "Temas | Aulas", Temas first and selected by default. */
@Composable
private fun TemasAulasToggle(
    showTemas: Boolean,
    onShowTemasChange: (Boolean) -> Unit,
) {
    val extended = MentorIaThemeDefaults.extended
    val shape = RoundedCornerShape(percent = 50)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(previewCardColor(extended.isPureBlackDark))
            .border(1.dp, previewCardBorderColor(extended.isPureBlackDark), shape)
            .padding(4.dp),
    ) {
        ToggleOption(
            label = "Temas",
            selected = showTemas,
            onClick = { onShowTemasChange(true) },
            modifier = Modifier.weight(1f),
        )
        ToggleOption(
            label = "Aulas",
            selected = !showTemas,
            onClick = { onShowTemasChange(false) },
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun ToggleOption(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(percent = 50))
            .background(if (selected) PreviewBlue else Color.Transparent)
            .clickable { onClick() }
            .padding(vertical = 11.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
            ),
            color = if (selected) {
                Color.White
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            textAlign = TextAlign.Center,
            maxLines = 1,
            softWrap = false,
        )
    }
}

/** Full-width topic card; tapping expands/collapses its lessons inline. */
@Composable
private fun TopicRowCard(
    group: TopicGroup,
    expanded: Boolean,
    onClick: () -> Unit,
) {
    val extended = MentorIaThemeDefaults.extended
    val weight = group.weight
    // Low-incidence topics ("Cai pouco") sit slightly faded, per the preview.
    val cardAlpha = if (weight != null && weight <= 2) 0.55f else 1f

    EditorialCard(
        modifier = Modifier
            .fillMaxWidth()
            .alpha(cardAlpha),
        cornerRadius = 20.dp,
        borderColor = previewCardBorderColor(extended.isPureBlackDark),
        containerColor = previewCardColor(extended.isPureBlackDark),
        onClick = onClick,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 16.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = group.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 17.sp,
                        lineHeight = 22.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.weight(1f),
                )
                Icon(
                    imageVector = Icons.Rounded.ChevronRight,
                    contentDescription = if (expanded) "Recolher tema" else "Abrir tema",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .size(22.dp)
                        .rotate(if (expanded) 90f else 0f),
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                if (weight != null) {
                    WeightBadge(weight = weight)
                    WeightSegments(weight = weight)
                }
            }
        }
    }
}

/** Incidence band colors: green "Cai muito" (4-5), blue "Cai" (3), gray "Cai pouco" (1-2). */
private data class WeightBandColors(val foreground: Color, val container: Color)

private fun weightBandColors(weight: Int, isDark: Boolean): WeightBandColors = when {
    weight >= 4 -> WeightBandColors(
        foreground = if (isDark) Color(0xFF2FD3A6) else Color(0xFF009E73),
        container = if (isDark) Color(0xFF0B2E24) else Color(0xFFDFF5EC),
    )
    weight == 3 -> WeightBandColors(
        foreground = if (isDark) Color(0xFF6EA8FF) else PreviewBlue,
        container = if (isDark) Color(0xFF12294D) else Color(0xFFE3E9FB),
    )
    else -> WeightBandColors(
        foreground = if (isDark) Color(0xFF8E8E98) else Color(0xFF5B6472),
        container = if (isDark) Color(0xFF23242A) else Color(0xFFE6EAF1),
    )
}

private fun weightBandLabel(weight: Int): String = when {
    weight >= 4 -> "Cai muito"
    weight == 3 -> "Cai"
    else -> "Cai pouco"
}

@Composable
private fun WeightBadge(weight: Int) {
    val extended = MentorIaThemeDefaults.extended
    val colors = weightBandColors(weight, extended.isPureBlackDark)
    Text(
        text = weightBandLabel(weight),
        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
        color = colors.foreground,
        maxLines = 1,
        softWrap = false,
        modifier = Modifier
            .clip(CircleShape)
            .background(colors.container)
            .padding(horizontal = 10.dp, vertical = 4.dp),
    )
}

/** Five-segment incidence bar, filled up to the topic weight. */
@Composable
private fun WeightSegments(weight: Int) {
    val extended = MentorIaThemeDefaults.extended
    val filledColor = weightBandColors(weight, extended.isPureBlackDark).foreground
    val emptyColor = if (extended.isPureBlackDark) Color(0xFF2B2D34) else Color(0xFFD9DEE7)
    Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
        repeat(5) { index ->
            Box(
                modifier = Modifier
                    .size(width = 14.dp, height = 8.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(if (index < weight) filledColor else emptyColor),
            )
        }
    }
}

@Composable
private fun LessonRowCard(
    lesson: LessonItem,
    displayTitle: String,
    isCompleted: Boolean,
    isNew: Boolean = false,
    isSkipped: Boolean = false,
    onUndoSkip: () -> Unit = {},
    onClick: () -> Unit,
) {
    val extended = MentorIaThemeDefaults.extended

    EditorialCard(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 20.dp,
        borderColor = previewCardBorderColor(extended.isPureBlackDark),
        containerColor = previewCardColor(extended.isPureBlackDark),
        onClick = onClick,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        if (isCompleted) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = extended.success,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                        Text(
                            text = displayTitle,
                            style = MaterialTheme.typography.titleMedium.copy(
                                textDecoration = if (isSkipped) {
                                    TextDecoration.LineThrough
                                } else {
                                    TextDecoration.None
                                },
                            ),
                            color = if (isSkipped) {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            } else {
                                MaterialTheme.colorScheme.onBackground
                            },
                            modifier = Modifier.weight(1f),
                        )
                        if (isSkipped) {
                            // Tapping the chip undoes the skip; the row itself
                            // still opens the lesson for review.
                            Text(
                                text = "Pulada",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF2563EB),
                                maxLines = 1,
                                softWrap = false,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Color(0xFFE3E9FB))
                                    .clickable { onUndoSkip() }
                                    .padding(horizontal = 10.dp, vertical = 4.dp),
                            )
                        }
                        if (isNew) {
                            NovaBadge()
                        }
                    }
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = "${lesson.durationMinutes} min · ${formatByteSize(lesson.totalBytes)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
            }

            // Single-line compact resource capability badges
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                if (lesson.hasText) {
                    item(key = "txt") { ResourceMicroBadge(Icons.Rounded.Description, "Texto") }
                }
                if (lesson.hasVoice) {
                    item(key = "aud") { ResourceMicroBadge(Icons.Rounded.Headphones, "Áudio") }
                }
                if (lesson.hasVideos) {
                    item(key = "vid") { ResourceMicroBadge(Icons.Rounded.PlayCircle, "${lesson.videoCount}") }
                }
                if (lesson.hasMindMap) {
                    item(key = "map") { ResourceMicroBadge(Icons.Rounded.AccountTree, "Mapa") }
                }
                if (lesson.hasFlashcards) {
                    item(key = "fc") { ResourceMicroBadge(Icons.Rounded.Style, "${lesson.flashcardCount}") }
                }
                if (lesson.hasQuestions) {
                    item(key = "q") { ResourceMicroBadge(Icons.Rounded.Quiz, "${lesson.questionCount}") }
                }
            }
        }
    }
}

@Composable
private fun ResourceMicroBadge(
    icon: ImageVector,
    label: String,
) {
    val extended = MentorIaThemeDefaults.extended
    Row(
        modifier = Modifier
            .clip(CircleShape)
            .background(extended.subtleSurface)
            .padding(horizontal = 9.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(12.dp),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            softWrap = false,
        )
    }
}
