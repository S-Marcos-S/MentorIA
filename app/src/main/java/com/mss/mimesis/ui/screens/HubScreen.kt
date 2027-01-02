package com.mss.mimesis.ui.screens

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
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.mss.mimesis.data.model.LessonItem
import com.mss.mimesis.data.model.StudyPathChoice
import com.mss.mimesis.data.model.SubjectItem
import com.mss.mimesis.ui.components.EditorialCard
import com.mss.mimesis.ui.components.HomeWeekCard
import com.mss.mimesis.ui.components.PhotoPathCard
import com.mss.mimesis.ui.components.SingleLinePill
import com.mss.mimesis.ui.components.StudyPath
import com.mss.mimesis.ui.components.StudyPaths
import com.mss.mimesis.ui.components.SubjectImageIds
import com.mss.mimesis.ui.components.SubjectPhotoCard
import com.mss.mimesis.ui.components.computeFrequency
import com.mss.mimesis.ui.components.gradesForPath
import com.mss.mimesis.ui.components.plannedSubjectsForPath
import com.mss.mimesis.ui.components.studyPathById
import com.mss.mimesis.ui.components.subjectsForChoice
import com.mss.mimesis.ui.components.subjectsForPath
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.viewmodel.MainViewModel
import com.mss.mimesis.data.model.displayTitle
import java.time.LocalTime

/** Bottom space so list content can scroll behind the floating glass bar. */
val GlassBarBottomPadding = 116.dp

private sealed interface HubTrailItem {
    val key: String

    data class PathTrail(
        val path: StudyPath,
        val choice: StudyPathChoice?,
    ) : HubTrailItem {
        override val key: String get() = "path_${path.id}"
    }

    data class SubjectTrail(
        val subject: SubjectItem,
    ) : HubTrailItem {
        override val key: String get() = "subj_${subject.id}"
    }
}

/**
 * Home hub. Students who already chose study paths see only those paths,
 * with real progress and the next suggested lesson. Individual subjects
 * selected under "Matérias" appear directly in "Suas trilhas". Students who
 * skipped onboarding see the full catalog. Personalization lives only in the
 * top-right button.
 */
@Composable
fun HubScreen(
    viewModel: MainViewModel,
    onOpenPath: (String) -> Unit,
    onOpenSubject: (String) -> Unit,
    onOpenLesson: (subjectId: String, lessonId: String) -> Unit,
    onPersonalize: () -> Unit,
    onOpenProgress: () -> Unit = {},
    onOpenRoutine: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val extended = MentorIaThemeDefaults.extended

    val chosenPaths = remember(progress.studyPaths) {
        progress.studyPaths
            .mapNotNull { choice -> studyPathById(choice.pathId) }
            .distinctBy { it.id }
    }
    val hasChosenPaths = chosenPaths.isNotEmpty()
    val trailItems: List<HubTrailItem> = remember(manifest, progress.studyPaths, chosenPaths) {
        if (!hasChosenPaths) {
            StudyPaths.map { HubTrailItem.PathTrail(path = it, choice = null) }
        } else {
            buildList {
                for (path in chosenPaths) {
                    val choice = progress.studyPaths.firstOrNull { it.pathId == path.id }
                    if (path.id == "materias" &&
                        choice != null &&
                        choice.selectedSubjectIds.isNotEmpty()
                    ) {
                        val subjects = subjectsForChoice(manifest, choice)
                        if (subjects.isNotEmpty()) {
                            subjects.forEach { add(HubTrailItem.SubjectTrail(it)) }
                        } else {
                            add(HubTrailItem.PathTrail(path = path, choice = choice))
                        }
                    } else {
                        add(HubTrailItem.PathTrail(path = path, choice = choice))
                    }
                }
            }
        }
    }
    val greeting = remember {
        when (LocalTime.now().hour) {
            in 5..11 -> "Bom dia"
            in 12..17 -> "Boa tarde"
            else -> "Boa noite"
        }
    }

    val skippedLessonIds = remember(progress.skippedLessonIds) {
        progress.skippedLessonIds.toSet()
    }
    val continuePair: Pair<SubjectItem, LessonItem>? =
        remember(manifest, progress.lastLessonId, progress.studyPaths, skippedLessonIds) {
            val chosenSubjectIds = if (progress.studyPaths.isEmpty()) {
                null
            } else {
                progress.studyPaths
                    .flatMap { choice -> subjectsForChoice(manifest, choice) }
                    .map { it.id }
                    .toSet()
            }
            val lastId = progress.lastLessonId?.takeIf { it !in skippedLessonIds }
            if (lastId != null) {
                for (subject in manifest.subjects) {
                    if (chosenSubjectIds != null && subject.id !in chosenSubjectIds) {
                        continue
                    }
                    val found = subject.lessons.firstOrNull { it.id == lastId }
                    if (found != null) return@remember subject to found
                }
            }
            // No usable progress yet: first lesson of the first chosen path
            // with content, skipping subjects the student already knows and
            // lessons marked as skipped ("puladas") in onboarding.
            for (choice in progress.studyPaths) {
                val subjects = subjectsForChoice(manifest, choice)
                    .filterNot { it.id in choice.knownSubjectIds }
                for (subject in subjects) {
                    val lesson = subject.lessons.sortedBy { it.order }
                        .firstOrNull { it.id !in skippedLessonIds } ?: continue
                    return@remember subject to lesson
                }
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
                modifier = Modifier.fillMaxWidth(),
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
                    text = "Mimesis",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    softWrap = false,
                )
                Spacer(modifier = Modifier.weight(1f))
                TextButton(onClick = onPersonalize) {
                    Icon(
                        imageVector = Icons.Rounded.Tune,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.size(6.dp))
                    Text(
                        text = "Personalizar",
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
            }
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = if (hasChosenPaths) {
                    greeting
                } else {
                    "O que você quer estudar hoje?"
                },
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                softWrap = false,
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
                                text = "${subject.name} · ${subject.displayTitle(lesson)}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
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

        item(key = "week_frequency") {
            HomeWeekCard(
                summary = remember(progress) { computeFrequency(progress) },
                onOpenProgress = onOpenProgress,
            )
        }

        item(key = "routine") {
            val activeRoutine = progress.routines.firstOrNull {
                it.status == com.mss.mimesis.data.model.RoutineStatus.ACTIVE
            }
            EditorialCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 20.dp,
                onClick = onOpenRoutine,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Rotina",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            softWrap = false,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (activeRoutine != null) {
                                "${activeRoutine.title} · " +
                                    "hoje e sua semana"
                            } else {
                                "Monte seu plano até a prova"
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    Text(
                        text = "›",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }

        if (hasChosenPaths) {
            item(key = "chosen_paths_title") {
                Text(
                    text = "Suas trilhas",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    softWrap = false,
                )
            }
        }

        items(trailItems, key = { it.key }) { item ->
            when (item) {
                is HubTrailItem.SubjectTrail -> {
                    val subject = item.subject
                    val totalLessons = subject.lessons.size
                    val completedLessons = subject.lessons.count { lesson ->
                        progress.lessons[lesson.id]?.manuallyCompleted == true
                    }
                    val nextLesson = subject.lessons.sortedBy { it.order }
                        .firstOrNull { lesson ->
                            lesson.id !in skippedLessonIds &&
                                (progress.lessons[lesson.id]?.completionRatio(lesson) ?: 0f) < 1f
                        }
                    PhotoPathCard(
                        title = subject.name,
                        subtitle = subject.category,
                        imageId = subject.id.takeIf { it in SubjectImageIds },
                        progressFraction = if (totalLessons > 0) {
                            completedLessons.toFloat() / totalLessons
                        } else {
                            0f
                        },
                        progressLabel = if (totalLessons > 0) {
                            "$completedLessons de $totalLessons aulas concluídas"
                        } else {
                            "Em breve"
                        },
                        nextLessonLabel = when {
                            nextLesson != null ->
                                "Próxima: ${subject.displayTitle(nextLesson)}"
                            totalLessons > 0 -> "Matéria concluída · revise quando quiser"
                            else -> "Aulas em preparação"
                        },
                        onClick = { onOpenSubject(subject.id) },
                    )
                }
                is HubTrailItem.PathTrail -> {
                    val path = item.path
                    if (!hasChosenPaths) {
                        PhotoPathCard(
                            title = path.title,
                            subtitle = path.subtitle,
                            imageId = path.imageId,
                            onClick = { onOpenPath(path.id) },
                        )
                    } else {
                        val choice = item.choice
                        val subjects = if (choice != null) {
                            subjectsForChoice(manifest, choice)
                        } else {
                            subjectsForPath(manifest, path.id)
                        }
                        val lessons = subjects.flatMap { subject ->
                            subject.lessons.map { lesson -> subject to lesson }
                        }
                        val totalLessons = lessons.size
                        val completedLessons = lessons.count { (_, lesson) ->
                            progress.lessons[lesson.id]?.manuallyCompleted == true
                        }
                        val nextPair = subjects
                            .filterNot { it.id in (choice?.knownSubjectIds ?: emptyList()) }
                            .firstNotNullOfOrNull { subject ->
                                subject.lessons.sortedBy { it.order }
                                    .firstOrNull { lesson ->
                                        lesson.id !in skippedLessonIds &&
                                            (progress.lessons[lesson.id]
                                                ?.completionRatio(lesson) ?: 0f) < 1f
                                    }?.let { lesson -> subject to lesson }
                            } ?: lessons.firstOrNull { (_, lesson) ->
                            lesson.id !in skippedLessonIds &&
                                (progress.lessons[lesson.id]?.completionRatio(lesson) ?: 0f) < 1f
                        }
                        PhotoPathCard(
                            title = path.title,
                            subtitle = path.subtitle,
                            imageId = path.imageId,
                            progressFraction = if (totalLessons > 0) {
                                completedLessons.toFloat() / totalLessons
                            } else {
                                0f
                            },
                            progressLabel = if (totalLessons > 0) {
                                "$completedLessons de $totalLessons aulas concluídas"
                            } else {
                                "Em breve"
                            },
                            nextLessonLabel = when {
                                nextPair != null ->
                                    "Próxima: ${nextPair.first.name} · ${nextPair.first.displayTitle(nextPair.second)}"
                                totalLessons > 0 -> "Trilha concluída · revise quando quiser"
                                else -> "Aulas em preparação"
                            },
                            onClick = { onOpenPath(path.id) },
                        )
                    }
                }
            }
        }
    }
}

/**
 * One study track. Paths with content list their real subjects; school
 * tracks get the by-subject / by-grade toggle with planned subjects in a
 * coming-soon state until their lessons arrive in the manifest.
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
    val subjects = remember(manifest, pathId, progress.studyPaths) {
        subjectsForPath(manifest, pathId, progress.studyPaths)
    }
    val planned = remember(manifest, pathId) { plannedSubjectsForPath(manifest, pathId) }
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
                // stay visible in a coming-soon state below the real
                // subjects; ones already in the manifest are filtered out
                // by plannedSubjectsForPath so nothing is listed twice.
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
