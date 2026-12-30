package com.mss.mimesis.ui.screens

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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.CheckCircle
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mss.mimesis.data.model.DownloadState
import com.mss.mimesis.data.model.LessonItem
import com.mss.mimesis.ui.components.EditorialCard
import com.mss.mimesis.ui.components.NovaBadge
import com.mss.mimesis.ui.components.formatByteSize
import com.mss.mimesis.ui.components.parseHexColor
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.viewmodel.MainViewModel
import com.mss.mimesis.data.model.displayTitle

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
    val pullToRefreshState = rememberPullToRefreshState()
    val extended = MentorIaThemeDefaults.extended
    val unreadLessonIds = remember(progress.unreadNewLessonIds) {
        progress.unreadNewLessonIds.toSet()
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
                items(subject.lessons.sortedBy { it.order }, key = { it.id }) { lesson ->
                    val isSkipped = lesson.id in progress.skippedLessonIds
                    LessonRowCard(
                        lesson = lesson,
                        displayTitle = subject.displayTitle(lesson),
                        isCompleted = progress.lessons[lesson.id]?.manuallyCompleted == true,
                        isNew = lesson.id in unreadLessonIds,
                        isSkipped = isSkipped,
                        onUndoSkip = { viewModel.setLessonSkipped(lesson.id, false) },
                        onClick = { onOpenLesson(subject.id, lesson.id) },
                    )
                }
            }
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
