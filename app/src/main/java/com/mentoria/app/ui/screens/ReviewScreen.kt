package com.mentoria.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mentoria.app.data.model.LessonTab
import com.mentoria.app.ui.components.EditorialCard
import com.mentoria.app.ui.components.formatCompactCount
import com.mentoria.app.ui.theme.MentorIaThemeDefaults
import com.mentoria.app.ui.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReviewScreen(
    viewModel: MainViewModel,
    onOpenLessonWithTab: (subjectId: String, lessonId: String, tab: LessonTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val isSyncing by viewModel.isSyncing.collectAsState()
    val pullToRefreshState = rememberPullToRefreshState()
    val extended = MentorIaThemeDefaults.extended

    val totalQuestionsAnswered = remember(progress) {
        progress.lessons.values.sumOf { it.quizAnswers.size }
    }
    val totalCorrect = remember(progress) {
        progress.lessons.values.sumOf { it.quizCorrectCount }
    }
    val accuracyPct = if (totalQuestionsAnswered > 0) {
        (totalCorrect * 100) / totalQuestionsAnswered
    } else 0

    val featuredFlashcardLessons = remember(manifest) {
        manifest.subjects.flatMap { s ->
            s.lessons.filter { it.hasFlashcards }.take(2).map { s to it }
        }.take(10)
    }

    val featuredQuizLessons = remember(manifest) {
        manifest.subjects.flatMap { s ->
            s.lessons.filter { it.hasQuestions }.take(2).map { s to it }
        }.take(10)
    }

    PullToRefreshBox(
        isRefreshing = isSyncing,
        onRefresh = { viewModel.syncNow() },
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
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
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 116.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
        item(key = "title") {
            Text(
                text = "Revisar",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                softWrap = false,
            )
        }

        // Compact 3-metric strip with zero text wrapping
        item(key = "stats") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                MetricTile(
                    value = formatCompactCount(progress.cardRatings.size),
                    label = "Cards",
                    icon = Icons.Rounded.Style,
                    modifier = Modifier.weight(1f),
                )
                MetricTile(
                    value = "$totalQuestionsAnswered",
                    label = "Questões",
                    icon = Icons.Rounded.Quiz,
                    modifier = Modifier.weight(1f),
                )
                MetricTile(
                    value = "$accuracyPct%",
                    label = "Acertos",
                    icon = Icons.Rounded.Headphones,
                    modifier = Modifier.weight(1f),
                )
            }
        }

        if (featuredFlashcardLessons.isNotEmpty()) {
            item(key = "fc_hdr") {
                Text(
                    text = "Flashcards rápidos",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
            items(featuredFlashcardLessons, key = { "fc_${it.second.id}" }) { (subject, lesson) ->
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onOpenLessonWithTab(subject.id, lesson.id, LessonTab.FLASHCARDS) },
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = lesson.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = "${subject.name} · ${lesson.flashcardCount} cards",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        Icon(
                            imageVector = Icons.Rounded.Style,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }
        }

        if (featuredQuizLessons.isNotEmpty()) {
            item(key = "q_hdr") {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Treino de questões",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
            items(featuredQuizLessons, key = { "q_${it.second.id}" }) { (subject, lesson) ->
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onOpenLessonWithTab(subject.id, lesson.id, LessonTab.QUESTIONS) },
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = lesson.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = "${subject.name} · ${lesson.questionCount} questões",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        Icon(
                            imageVector = Icons.Rounded.Quiz,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }
        }
    }
}
}

@Composable
private fun MetricTile(
    value: String,
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
) {
    EditorialCard(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp),
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                softWrap = false,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                softWrap = false,
            )
        }
    }
}
