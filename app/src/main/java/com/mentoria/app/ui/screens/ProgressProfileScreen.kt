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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircleOutline
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mentoria.app.ui.components.EditorialCard
import com.mentoria.app.ui.components.studyPathById
import com.mentoria.app.ui.components.subjectsForPath
import com.mentoria.app.ui.theme.MentorIaThemeDefaults
import com.mentoria.app.ui.viewmodel.MainViewModel

/**
 * Real study progress: lessons started and completed, quiz answers, flashcard
 * reviews, and per-path completion. Also hosts the Review and Offline
 * shortcuts so nothing from the previous navigation is lost.
 */
@Composable
fun ProgressScreen(
    viewModel: MainViewModel,
    onOpenReview: () -> Unit,
    onOpenOffline: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val extended = MentorIaThemeDefaults.extended

    val lessonById = remember(manifest) {
        manifest.subjects.flatMap { it.lessons }.associateBy { it.id }
    }
    val startedCount = progress.lessons.size
    val completedCount = remember(progress.lessons, lessonById) {
        progress.lessons.values.count { lessonProgress ->
            val lesson = lessonById[lessonProgress.lessonId]
            lesson != null && lessonProgress.completionRatio(lesson) >= 1f
        }
    }
    val quizAnswered = progress.lessons.values.sumOf { it.quizAnswers.size }
    val quizCorrect = progress.lessons.values.sumOf { it.quizCorrectCount }
    val flashcardsReviewed = progress.lessons.values.sumOf { it.flashcardsReviewed }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 12.dp, bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") {
            Text(
                text = "Progresso",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                softWrap = false,
            )
        }

        item(key = "stats") {
            EditorialCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    StatRow("Aulas iniciadas", startedCount.toString())
                    StatRow("Aulas concluídas", completedCount.toString())
                    StatRow(
                        "Questões respondidas",
                        if (quizAnswered > 0) "$quizCorrect de $quizAnswered certas" else "0",
                    )
                    StatRow("Cards revisados", flashcardsReviewed.toString())
                }
            }
        }

        if (progress.studyPaths.isNotEmpty()) {
            item(key = "paths_header") {
                Text(
                    text = "Suas trilhas",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
            items(progress.studyPaths, key = { it.pathId }) { choice ->
                val path = studyPathById(choice.pathId)
                val subjects = subjectsForPath(manifest, choice.pathId)
                val totalLessons = subjects.sumOf { it.lessons.size }
                val doneLessons = subjects.flatMap { it.lessons }.count { lesson ->
                    (progress.lessons[lesson.id]?.completionRatio(lesson) ?: 0f) >= 1f
                }
                val ratio = if (totalLessons > 0) {
                    doneLessons.toFloat() / totalLessons.toFloat()
                } else {
                    0f
                }
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = path?.title ?: choice.pathId,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = if (totalLessons > 0) {
                                    "$doneLessons de $totalLessons aulas"
                                } else {
                                    "Em breve"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        LinearProgressIndicator(
                            progress = { ratio },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(4.dp)
                                .clip(CircleShape),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = extended.cardBorder,
                            strokeCap = StrokeCap.Round,
                        )
                    }
                }
            }
        }

        item(key = "shortcuts") {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onOpenReview,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Style,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                        Column {
                            Text(
                                text = "Revisar",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Text(
                                text = "Cards e questões para revisar",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onOpenOffline,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircleOutline,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )
                        Column {
                            Text(
                                text = "Offline",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Text(
                                text = "Aulas baixadas neste aparelho",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            softWrap = false,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            softWrap = false,
        )
    }
}

/**
 * Profile tab: chosen paths summary, redo onboarding, and the existing
 * settings screen embedded below.
 */
@Composable
fun ProfileScreen(
    viewModel: MainViewModel,
    onRedoOnboarding: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val progress by viewModel.progress.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Person,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = "Perfil",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                softWrap = false,
            )
        }
        if (progress.studyPaths.isNotEmpty()) {
            Text(
                text = "Estudando: " + progress.studyPaths
                    .mapNotNull { studyPathById(it.pathId)?.title }
                    .joinToString(", "),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 6.dp),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
        EditorialCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 14.dp),
            onClick = onRedoOnboarding,
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Refazer escolha de trilhas",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = "Escolher de novo o que quer aprender e o seu nível",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        SettingsScreen(
            viewModel = viewModel,
            onBack = {},
            embedded = true,
        )
    }
}
