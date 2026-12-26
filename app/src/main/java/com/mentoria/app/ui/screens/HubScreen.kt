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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mentoria.app.data.model.LessonItem
import com.mentoria.app.data.model.SubjectItem
import com.mentoria.app.ui.components.EditorialCard
import com.mentoria.app.ui.components.PhotoPathCard
import com.mentoria.app.ui.components.SingleLinePill
import com.mentoria.app.ui.components.StudyPaths
import com.mentoria.app.ui.components.SubjectPhotoCard
import com.mentoria.app.ui.components.gradesForPath
import com.mentoria.app.ui.components.plannedSubjectsForPath
import com.mentoria.app.ui.components.studyPathById
import com.mentoria.app.ui.components.subjectsForPath
import com.mentoria.app.ui.theme.MentorIaThemeDefaults
import com.mentoria.app.ui.viewmodel.MainViewModel

/** Bottom space so list content can scroll behind the floating glass bar. */
val GlassBarBottomPadding = 116.dp

/**
 * Home hub: the student picks what to study. Chosen paths from onboarding
 * come first; every path card has the same size, with no highlight.
 */
@Composable
fun HubScreen(
    viewModel: MainViewModel,
    onOpenPath: (String) -> Unit,
    onOpenLesson: (subjectId: String, lessonId: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val extended = MentorIaThemeDefaults.extended

    val chosenPathIds = remember(progress.studyPaths) {
        progress.studyPaths.map { it.pathId }
    }
    val orderedPaths = remember(chosenPathIds) {
        val chosen = StudyPaths.filter { it.id in chosenPathIds }
        val rest = StudyPaths.filterNot { it.id in chosenPathIds }
        chosen + rest
    }

    val continuePair: Pair<SubjectItem, LessonItem>? =
        remember(manifest, progress.lastLessonId, progress.studyPaths) {
            val lastId = progress.lastLessonId
            if (lastId != null) {
                for (subject in manifest.subjects) {
                    val found = subject.lessons.firstOrNull { it.id == lastId }
                    if (found != null) return@remember subject to found
                }
            }
            // No progress yet: first lesson of the first chosen path with content.
            for (choice in progress.studyPaths) {
                val subjects = subjectsForPath(manifest, choice.pathId)
                    .filterNot { it.id in choice.knownSubjectIds }
                val subject = subjects.firstOrNull { it.lessons.isNotEmpty() } ?: continue
                return@remember subject to subject.lessons.first()
            }
            null
        }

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
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoStories,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(26.dp),
                )
                Text(
                    text = "MentorIA",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    softWrap = false,
                )
            }
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = "O que você quer estudar hoje?",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }

        if (continuePair != null) {
            item(key = "continue") {
                val (subject, lesson) = continuePair
                val lessonProgress = progress.lessons[lesson.id]?.completionRatio(lesson) ?: 0f
                val hasProgress = progress.lastLessonId == lesson.id
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onOpenLesson(subject.id, lesson.id) },
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (hasProgress) "Continuar de onde parou" else "Comece por aqui",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                softWrap = false,
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "${subject.name} · ${lesson.title}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                LinearProgressIndicator(
                                    progress = { lessonProgress.coerceAtLeast(0.08f) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(4.dp)
                                        .clip(CircleShape),
                                    color = MaterialTheme.colorScheme.primary,
                                    trackColor = extended.cardBorder,
                                    strokeCap = StrokeCap.Round,
                                )
                                Text(
                                    text = "${(lessonProgress * 100).toInt()}%",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    softWrap = false,
                                )
                            }
                        }
                        Spacer(modifier = Modifier.size(16.dp))
                        androidx.compose.foundation.layout.Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = "Continuar aula",
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(26.dp),
                            )
                        }
                    }
                }
            }
        }

        items(orderedPaths, key = { it.id }) { path ->
            val isChosen = path.id in chosenPathIds
            PhotoPathCard(
                title = path.title,
                subtitle = path.subtitle,
                imageId = path.imageId,
                trailingBadge = if (isChosen) {
                    {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = "Caminho escolhido",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                } else {
                    null
                },
                onClick = { onOpenPath(path.id) },
            )
        }
    }
}

/**
 * One study track. Paths with content list their real subjects; school
 * tracks get the by-subject / by-grade toggle with planned subjects in a
 * coming-soon state; CNH lists its five exam disciplines, also coming soon.
 */
@Composable
fun TrackScreen(
    pathId: String,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onOpenSubject: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val path = studyPathById(pathId)
    val subjects = remember(manifest, pathId) { subjectsForPath(manifest, pathId) }
    val planned = remember(pathId) { plannedSubjectsForPath(pathId) }
    val grades = remember(pathId) { gradesForPath(pathId) }
    val isSchoolTrack = grades.isNotEmpty()
    var byGrade by remember(pathId) { mutableStateOf(false) }
    var selectedGrade by remember(pathId) { mutableStateOf<String?>(null) }
    val unreadLessonIds = remember(progress.unreadNewLessonIds) {
        progress.unreadNewLessonIds.toSet()
    }
    val knownSubjectIds = remember(progress.studyPaths, pathId) {
        progress.studyPaths.firstOrNull { it.pathId == pathId }
            ?.knownSubjectIds?.toSet() ?: emptySet()
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 8.dp, bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Voltar",
                        tint = MaterialTheme.colorScheme.onBackground,
                    )
                }
                Column {
                    Text(
                        text = path?.title ?: "Trilha",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        softWrap = false,
                    )
                    if (path != null && pathId != "enem" && pathId != "materias") {
                        Text(
                            text = path.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                }
            }
        }

        if (isSchoolTrack) {
            item(key = "toggle") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    SingleLinePill(
                        label = "Por matéria",
                        selected = !byGrade,
                        onClick = {
                            byGrade = false
                            selectedGrade = null
                        },
                        modifier = Modifier.weight(1f),
                    )
                    SingleLinePill(
                        label = "Por série",
                        selected = byGrade,
                        onClick = { byGrade = true },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        when {
            subjects.isNotEmpty() -> {
                items(subjects, key = { it.id }) { subject ->
                    SubjectPhotoCard(
                        subject = subject,
                        hasNew = subject.lessons.any { it.id in unreadLessonIds },
                        onClick = { onOpenSubject(subject.id) },
                    )
                    if (subject.id in knownSubjectIds) {
                        Text(
                            text = "Você já sabe esta matéria",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(start = 4.dp, top = 2.dp),
                        )
                    }
                }
                // Disciplines of this track that do not have lessons yet
                // (for example the remaining CNH subjects) stay visible in
                // a coming-soon state below the real subjects.
                if (!isSchoolTrack && planned.isNotEmpty()) {
                    items(planned, key = { "planned-$it" }) { subjectName ->
                        PhotoPathCard(
                            title = subjectName,
                            subtitle = "Em breve",
                            imageId = null,
                        )
                    }
                }
            }
            isSchoolTrack && byGrade && selectedGrade == null -> {
                items(grades, key = { it }) { grade ->
                    PhotoPathCard(
                        title = grade,
                        subtitle = "${planned.size} matérias · em breve",
                        imageId = path?.imageId,
                        onClick = { selectedGrade = grade },
                    )
                }
            }
            planned.isNotEmpty() -> {
                if (isSchoolTrack && byGrade && selectedGrade != null) {
                    item(key = "grade_header") {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            SingleLinePill(
                                label = "‹ Séries",
                                selected = false,
                                onClick = { selectedGrade = null },
                            )
                            Text(
                                text = selectedGrade.orEmpty(),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                }
                items(planned, key = { it }) { subjectName ->
                    PhotoPathCard(
                        title = subjectName,
                        subtitle = "Em breve",
                        imageId = null,
                    )
                }
                item(key = "coming_soon_note") {
                    Text(
                        text = "As aulas desta trilha estão sendo preparadas.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 4.dp),
                    )
                }
            }
            else -> {
                item(key = "empty") {
                    Text(
                        text = "Nenhuma matéria por aqui ainda.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}
