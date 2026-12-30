package com.mss.mimesis.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CheckCircleOutline
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mss.mimesis.data.model.CardRating
import com.mss.mimesis.data.model.CnhExamFormat
import com.mss.mimesis.data.model.SimuladoDifficulty
import com.mss.mimesis.data.model.SimuladoRecord
import com.mss.mimesis.data.model.SubjectItem
import com.mss.mimesis.data.model.SubjectScore
import com.mss.mimesis.ui.components.EditorialCard
import com.mss.mimesis.ui.components.PhotoPathCard
import com.mss.mimesis.ui.components.formatCompactCount
import com.mss.mimesis.ui.components.isActivePracticeTrack
import com.mss.mimesis.ui.components.studyPathById
import com.mss.mimesis.ui.components.subjectsForPath
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.viewmodel.MainViewModel
import com.mss.mimesis.ui.viewmodel.PracticeCard
import com.mss.mimesis.ui.viewmodel.PracticeQuestion
import com.mss.mimesis.ui.components.MathText
import kotlinx.coroutines.delay
import java.util.UUID

private sealed interface PracticeMode {
    data object Home : PracticeMode
    data class Flashcards(val pathId: String?, val title: String) : PracticeMode
    data class Simulado(val pathId: String) : PracticeMode
    data object PastExam : PracticeMode
    data class Quick(val subjectId: String?) : PracticeMode
    data class SubjectPicker(val pathId: String) : PracticeMode
}

/** Target question count per track; the real draw may be smaller. */
private fun simuladoTarget(pathId: String): Int = when (pathId) {
    "enem" -> 45
    "cnh" -> CnhExamFormat.TOTAL_QUESTIONS
    else -> 20
}

@Composable
fun PracticeScreen(
    viewModel: MainViewModel,
    onOpenReview: () -> Unit,
    onOpenOffline: () -> Unit,
    onOpenAllSubjects: () -> Unit,
    modifier: Modifier = Modifier,
    isActiveTab: Boolean = true,
) {
    var mode by remember { mutableStateOf<PracticeMode>(PracticeMode.Home) }
    BackHandler(enabled = isActiveTab && mode != PracticeMode.Home) { mode = PracticeMode.Home }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        when (val current = mode) {
            PracticeMode.Home -> PracticeHome(
                viewModel = viewModel,
                onFlashcards = { pathId, title -> mode = PracticeMode.Flashcards(pathId, title) },
                onSimulado = { mode = PracticeMode.Simulado(it) },
                onQuick = { mode = PracticeMode.Quick(null) },
                onQuickBySubject = { mode = PracticeMode.SubjectPicker(it) },
                onOpenReview = onOpenReview,
                onOpenOffline = onOpenOffline,
                onOpenAllSubjects = onOpenAllSubjects,
            )
            is PracticeMode.Flashcards -> FlashcardSession(
                viewModel = viewModel,
                pathId = current.pathId,
                title = current.title,
                onExit = { mode = PracticeMode.Home },
            )
            PracticeMode.PastExam -> PastExamFlow(
                viewModel = viewModel,
                onExit = { mode = PracticeMode.Home },
            )
            is PracticeMode.Simulado -> SimuladoSession(
                viewModel = viewModel,
                pathId = current.pathId,
                onExit = { mode = PracticeMode.Home },
            )
            is PracticeMode.Quick -> QuickSession(
                viewModel = viewModel,
                subjectId = current.subjectId,
                onExit = { mode = PracticeMode.Home },
            )
            is PracticeMode.SubjectPicker -> SubjectPicker(
                viewModel = viewModel,
                pathId = current.pathId,
                onPick = { mode = PracticeMode.Quick(it) },
                onExit = { mode = PracticeMode.Home },
            )
        }
    }
}

@Composable
private fun PracticeHome(
    viewModel: MainViewModel,
    onFlashcards: (pathId: String?, title: String) -> Unit,
    onSimulado: (pathId: String) -> Unit,
    onQuick: () -> Unit,
    onQuickBySubject: (pathId: String) -> Unit,
    onOpenReview: () -> Unit,
    onOpenOffline: () -> Unit,
    onOpenAllSubjects: () -> Unit,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val extended = MentorIaThemeDefaults.extended

    val chosenPathIds = progress.studyPaths
        .filter { it.isActivePracticeTrack() }
        .map { it.pathId }
    val pathIds = chosenPathIds.ifEmpty { listOf("enem", "cnh", "concursos") }
    val paths = pathIds.mapNotNull { studyPathById(it) }

    fun subjectsOf(pathId: String) = subjectsForPath(manifest, pathId, progress.studyPaths)
    fun totalCards(pathId: String) = subjectsOf(pathId).sumOf { it.flashcardCount }
    fun reviewedCards(pathId: String): Int {
        val lessonIds = subjectsOf(pathId).flatMap { s -> s.lessons.map { it.id } }.toSet()
        return progress.lessons.values
            .filter { it.lessonId in lessonIds }
            .sumOf { it.flashcardsReviewed }
    }
    val totalToReview = paths.sumOf { totalCards(it.id) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 12.dp, bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") {
            Text(
                text = "Praticar",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                softWrap = false,
            )
        }

        item(key = "fc_header") { SectionTitle("Flashcards") }
        item(key = "fc_all") {
            EditorialCard(
                modifier = Modifier.fillMaxWidth(),
                onClick = { onFlashcards(null, "Revisar tudo") },
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary,
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Revisar tudo",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "${formatCompactCount(totalToReview)} cards nas suas trilhas",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
        items(paths, key = { "fc_${it.id}" }) { path ->
            val total = totalCards(path.id)
            val reviewed = reviewedCards(path.id)
            val ratio = if (total > 0) (reviewed.toFloat() / total).coerceIn(0f, 1f) else 0f
            EditorialCard(
                modifier = Modifier.fillMaxWidth(),
                onClick = if (total > 0) {
                    { onFlashcards(path.id, path.title) }
                } else {
                    null
                },
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Style,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp),
                            )
                            Text(
                                text = path.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        Text(
                            text = if (total > 0) {
                                "${formatCompactCount(reviewed)} de ${formatCompactCount(total)} revisados"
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
                        modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = extended.cardBorder,
                        strokeCap = StrokeCap.Round,
                    )
                }
            }
        }

        item(key = "sim_header") { SectionTitle("Simulados") }
        items(paths, key = { "sim_${it.id}" }) { path ->
            val subjects = subjectsOf(path.id)
            val available = subjects.sumOf { it.questionCount }
            val target = simuladoTarget(path.id)
            val realCount = minOf(target, available)
            val done = progress.simulados.count { it.pathId == path.id }
            PhotoPathCard(
                title = "Simulado ${path.title}",
                subtitle = when {
                    available == 0 -> "Em breve"
                    done > 0 -> "$realCount questões · $done já feito${if (done > 1) "s" else ""}"
                    else -> "$realCount questões"
                },
                imageId = path.imageId,
                onClick = if (available > 0) ({ onSimulado(path.id) }) else null,
            )
        }

        item(key = "quick_header") { SectionTitle("Questões avulsas") }
        item(key = "quick_mixed") {
            ShortcutCard(
                icon = Icons.Rounded.Quiz,
                title = "Treino rápido",
                subtitle = "10 questões misturadas das suas trilhas",
                onClick = onQuick,
            )
        }
        items(paths.filter { subjectsOf(it.id).isNotEmpty() }, key = { "quick_${it.id}" }) { path ->
            ShortcutCard(
                icon = Icons.Rounded.Quiz,
                title = "Por matéria · ${path.title}",
                subtitle = "10 questões da matéria que você escolher",
                onClick = { onQuickBySubject(path.id) },
            )
        }

        item(key = "more_header") { SectionTitle("Mais") }
        item(key = "more") {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                ShortcutCard(
                    icon = Icons.Rounded.Style,
                    title = "Revisar",
                    subtitle = "Cards e questões para revisar",
                    onClick = onOpenReview,
                )
                ShortcutCard(
                    icon = Icons.Rounded.CheckCircleOutline,
                    title = "Offline",
                    subtitle = "Aulas baixadas neste aparelho",
                    onClick = onOpenOffline,
                )
                ShortcutCard(
                    icon = Icons.Rounded.Quiz,
                    title = "Todas as matérias",
                    subtitle = "Buscar e abrir qualquer matéria",
                    onClick = onOpenAllSubjects,
                )
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.padding(top = 6.dp),
    )
}

@Composable
private fun ShortcutCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
) {
    EditorialCard(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
private fun SessionHeader(title: String, subtitle: String, onExit: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = 8.dp, end = 20.dp, top = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onExit) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = "Voltar",
                tint = MaterialTheme.colorScheme.onBackground,
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (subtitle.isNotBlank()) {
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
private fun LoadingBox(text: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun EmptySession(title: String, message: String, onExit: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        SessionHeader(title = title, subtitle = "", onExit = onExit)
        Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun FlashcardSession(
    viewModel: MainViewModel,
    pathId: String?,
    title: String,
    onExit: () -> Unit,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    var cards by remember { mutableStateOf<List<PracticeCard>?>(null) }
    var index by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }
    var reviewedCount by remember { mutableIntStateOf(0) }

    LaunchedEffect(pathId) {
        val subjects = if (pathId == null) {
            val chosen = progress.studyPaths
                .filter { it.isActivePracticeTrack() }
                .map { it.pathId }
                .ifEmpty { listOf("enem", "cnh", "concursos") }
            chosen.flatMap { subjectsForPath(manifest, it, progress.studyPaths) }.distinctBy { it.id }
        } else {
            subjectsForPath(manifest, pathId, progress.studyPaths)
        }
        cards = viewModel.loadPracticeCards(subjects, limit = 20)
    }

    val loaded = cards
    when {
        loaded == null -> LoadingBox("Preparando seus cards…")
        loaded.isEmpty() -> EmptySession(
            title = title,
            message = "Ainda não há flashcards nesta trilha.",
            onExit = onExit,
        )
        index >= loaded.size -> Column(modifier = Modifier.fillMaxSize()) {
            SessionHeader(title = title, subtitle = "Revisão concluída", onExit = onExit)
            Box(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(48.dp),
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "$reviewedCount cards revisados",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    Button(onClick = onExit) { Text("Voltar") }
                }
            }
        }
        else -> {
            val current = loaded[index]
            Column(modifier = Modifier.fillMaxSize()) {
                SessionHeader(
                    title = title,
                    subtitle = "Card ${index + 1} de ${loaded.size} · ${current.subject.name}",
                    onExit = onExit,
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 20.dp, end = 20.dp, bottom = GlassBarBottomPadding),
                ) {
                    LinearProgressIndicator(
                        progress = { (index + 1).toFloat() / loaded.size },
                        modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MentorIaThemeDefaults.extended.cardBorder,
                        strokeCap = StrokeCap.Round,
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    EditorialCard(
                        modifier = Modifier.fillMaxWidth().weight(1f),
                        onClick = { flipped = !flipped },
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize().padding(24.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Column(
                                modifier = Modifier.verticalScroll(rememberScrollState()),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                MathText(
                                    text = if (flipped) current.card.back else current.card.front,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onBackground,
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = if (flipped) "Toque para ver a frente" else "Toque para virar",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        listOf(
                            CardRating.HARD to "Difícil",
                            CardRating.GOOD to "Bom",
                            CardRating.EASY to "Fácil",
                        ).forEach { (rating, label) ->
                            OutlinedButton(
                                onClick = {
                                    viewModel.recordCardRating(
                                        current.subject.id,
                                        current.lesson.id,
                                        current.card.id,
                                        rating,
                                    )
                                    reviewedCount++
                                    flipped = false
                                    index++
                                },
                                modifier = Modifier.weight(1f),
                            ) { Text(label, maxLines = 1, softWrap = false) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SubjectPicker(
    viewModel: MainViewModel,
    pathId: String,
    onPick: (String) -> Unit,
    onExit: () -> Unit,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val path = studyPathById(pathId)
    val subjects = subjectsForPath(manifest, pathId, progress.studyPaths).filter { it.questionCount > 0 }
    Column(modifier = Modifier.fillMaxSize()) {
        SessionHeader(
            title = "Por matéria",
            subtitle = path?.title ?: "",
            onExit = onExit,
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 20.dp, end = 20.dp, top = 8.dp, bottom = GlassBarBottomPadding,
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(subjects, key = { it.id }) { subject ->
                PhotoPathCard(
                    title = subject.name,
                    subtitle = "${subject.questionCount} questões",
                    imageId = subject.id.takeIf {
                        it in com.mss.mimesis.ui.components.SubjectImageIds
                    },
                    onClick = { onPick(subject.id) },
                )
            }
        }
    }
}

@Composable
private fun QuestionOptions(
    practice: PracticeQuestion,
    selected: Int?,
    reveal: Boolean,
    onSelect: (Int) -> Unit,
) {
    val extended = MentorIaThemeDefaults.extended
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        practice.question.options.forEachIndexed { optionIndex, option ->
            val isSelected = selected == optionIndex
            val isAnswer = practice.question.answerIndex == optionIndex
            val border = when {
                reveal && isAnswer -> extended.success
                reveal && isSelected -> extended.danger
                isSelected -> MaterialTheme.colorScheme.primary
                else -> extended.cardBorder
            }
            EditorialCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = border,
                borderWidth = if (isSelected || (reveal && isAnswer)) 1.5.dp else 1.dp,
                onClick = if (reveal) null else ({ onSelect(optionIndex) }),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = ('A' + optionIndex).toString(),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    MathText(
                        text = option,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}


/** ENEM simulado type: difficulty training or official past exams. */
@Composable
private fun ExamTypePicker(
    onTraining: () -> Unit,
    onPastExam: () -> Unit,
    onExit: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        SessionHeader(
            title = "Simulado ENEM",
            subtitle = "Escolha o tipo de prova",
            onExit = onExit,
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 20.dp, end = 20.dp, top = 8.dp, bottom = GlassBarBottomPadding,
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(key = "past_exam") {
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onPastExam,
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Quiz,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Provas anteriores",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Text(
                                text = "Prova oficial do INEP, 1º ou 2º dia",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = "Começar",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }
            }
            item(key = "training") {
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onTraining,
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Quiz,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Treino por dificuldade",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Text(
                                text = "Questões das aulas, no nível que você escolher",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = "Começar",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }
            }
        }
    }
}

/** Difficulty choice shown before a simulado starts. */
@Composable
private fun DifficultyPicker(
    title: String,
    questionCount: Int,
    onPick: (SimuladoDifficulty) -> Unit,
    onExit: () -> Unit,
    isCnh: Boolean = false,
) {
    val options = listOf(
        SimuladoDifficulty.EASY to "Fundamentos e questões diretas",
        SimuladoDifficulty.MEDIUM to "Aprofundamento e interpretação",
        SimuladoDifficulty.HARD to "Avançado, cálculo e texto-base",
        SimuladoDifficulty.MIXED to "Todos os níveis misturados",
    )
    Column(modifier = Modifier.fillMaxSize()) {
        SessionHeader(
            title = title,
            subtitle = if (isCnh) {
                "${CnhExamFormat.TOTAL_QUESTIONS} questões · " +
                    "${CnhExamFormat.DURATION_MINUTES} minutos · " +
                    "aprovação com ${CnhExamFormat.PASSING_CORRECT} acertos"
            } else {
                "$questionCount questões"
            },
            onExit = onExit,
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 20.dp, end = 20.dp, top = 8.dp, bottom = GlassBarBottomPadding,
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (isCnh) {
                item(key = "cnh_structure") { CnhExamStructureCard() }
            }
            item(key = "difficulty_title") { SectionTitle("Dificuldade") }
            items(options, key = { it.first.name }) { (difficulty, description) ->
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onPick(difficulty) },
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Quiz,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = difficulty.label,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Text(
                                text = description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = "Começar",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }
            }
        }
    }
}

/** Real CNH exam structure: questions per discipline (see CnhExamFormat). */
@Composable
private fun CnhExamStructureCard() {
    EditorialCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            CnhExamFormat.disciplines.forEach { discipline ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = discipline.label,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        text = "${discipline.questions} questões",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
            }
        }
    }
}

@Composable
private fun SimuladoSession(
    viewModel: MainViewModel,
    pathId: String,
    onExit: () -> Unit,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val path = studyPathById(pathId)
    var difficulty by remember { mutableStateOf<SimuladoDifficulty?>(null) }
    var examTypeChosen by remember { mutableStateOf(pathId != "enem") }
    var pastExam by remember { mutableStateOf(false) }
    var questions by remember { mutableStateOf<List<PracticeQuestion>?>(null) }
    var usedNeighborLevel by remember { mutableStateOf(false) }
    var index by remember { mutableIntStateOf(0) }
    val answers = remember { mutableStateMapOf<Int, Int>() }
    var finished by remember { mutableStateOf(false) }
    var recorded by remember { mutableStateOf(false) }
    var elapsedSeconds by remember { mutableLongStateOf(0L) }

    LaunchedEffect(pathId, difficulty) {
        val chosen = difficulty ?: return@LaunchedEffect
        val draw = viewModel.loadSimuladoQuestions(
            subjectsForPath(manifest, pathId, progress.studyPaths),
            limit = simuladoTarget(pathId),
            difficulty = chosen,
            quotas = if (pathId == "cnh") CnhExamFormat.quotas else null,
        )
        questions = draw.questions
        usedNeighborLevel = draw.usedNeighborLevel
    }
    LaunchedEffect(questions, finished) {
        while (questions != null && !finished) {
            delay(1000)
            elapsedSeconds++
        }
    }

    val loaded = questions
    when {
        pastExam -> PastExamFlow(viewModel = viewModel, onExit = onExit)
        !examTypeChosen -> ExamTypePicker(
            onTraining = { examTypeChosen = true },
            onPastExam = { pastExam = true },
            onExit = onExit,
        )
        difficulty == null -> DifficultyPicker(
            title = "Simulado ${path?.title ?: ""}",
            questionCount = simuladoTarget(pathId),
            onPick = { difficulty = it },
            onExit = onExit,
            isCnh = pathId == "cnh",
        )
        loaded == null -> LoadingBox("Montando seu simulado…")
        loaded.isEmpty() -> EmptySession(
            title = "Simulado ${path?.title ?: ""}",
            message = "Ainda não há questões nesta trilha.",
            onExit = onExit,
        )
        finished -> {
            val correct = loaded.indices.count { answers[it] == loaded[it].question.answerIndex }
            val subjectScores = loaded.indices
                .groupBy { loaded[it].subject }
                .map { (subject, indices) ->
                    SubjectScore(
                        subjectId = subject.id,
                        subjectName = subject.name,
                        total = indices.size,
                        correct = indices.count { answers[it] == loaded[it].question.answerIndex },
                    )
                }
                .let { scores ->
                    if (pathId == "cnh") {
                        val order = CnhExamFormat.disciplines.map { it.subjectId }
                        scores.sortedBy { order.indexOf(it.subjectId) }
                    } else {
                        scores.sortedBy {
                            if (it.total > 0) it.correct.toFloat() / it.total else 0f
                        }
                    }
                }
            LaunchedEffect(Unit) {
                if (!recorded) {
                    recorded = true
                    viewModel.recordSimulado(
                        SimuladoRecord(
                            id = UUID.randomUUID().toString(),
                            pathId = pathId,
                            pathTitle = path?.title ?: pathId,
                            takenAtMillis = System.currentTimeMillis(),
                            totalQuestions = loaded.size,
                            correctCount = correct,
                            durationSeconds = elapsedSeconds.toInt(),
                            subjectScores = subjectScores,
                            difficulty = difficulty?.label ?: SimuladoDifficulty.MIXED.label,
                        ),
                    )
                }
            }
            Column(modifier = Modifier.fillMaxSize()) {
                SessionHeader(
                    title = "Resultado",
                    subtitle = "Simulado ${path?.title ?: ""} · ${difficulty?.label ?: ""}",
                    onExit = onExit,
                )
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        start = 20.dp, end = 20.dp, top = 8.dp, bottom = GlassBarBottomPadding,
                    ),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    item(key = "score") {
                        EditorialCard(modifier = Modifier.fillMaxWidth()) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(22.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Text(
                                    text = "${if (loaded.isNotEmpty()) correct * 100 / loaded.size else 0}%",
                                    style = MaterialTheme.typography.displayMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                                Text(
                                    text = "$correct de ${loaded.size} questões · ${formatDuration(elapsedSeconds)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                if (pathId == "cnh") {
                                    val approved = CnhExamFormat.isApproved(correct)
                                    Spacer(modifier = Modifier.height(14.dp))
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        Icon(
                                            imageVector = if (approved) {
                                                Icons.Rounded.CheckCircle
                                            } else {
                                                Icons.Rounded.Close
                                            },
                                            contentDescription = null,
                                            tint = if (approved) {
                                                MentorIaThemeDefaults.extended.success
                                            } else {
                                                MentorIaThemeDefaults.extended.danger
                                            },
                                            modifier = Modifier.size(24.dp),
                                        )
                                        Text(
                                            text = if (approved) "Aprovado" else "Reprovado",
                                            style = MaterialTheme.typography.titleLarge,
                                            color = if (approved) {
                                                MentorIaThemeDefaults.extended.success
                                            } else {
                                                MentorIaThemeDefaults.extended.danger
                                            },
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = if (approved) {
                                            "Você atingiu os ${CnhExamFormat.PASSING_CORRECT} " +
                                                "acertos da aprovação."
                                        } else {
                                            val missing =
                                                CnhExamFormat.PASSING_CORRECT - correct
                                            "Faltaram $missing " +
                                                (if (missing == 1) "acerto" else "acertos") +
                                                " para os ${CnhExamFormat.PASSING_CORRECT} " +
                                                "da aprovação."
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }
                    item(key = "by_subject_header") {
                        SectionTitle(
                            if (pathId == "cnh") "Acertos por disciplina" else "Acertos por matéria",
                        )
                    }
                    items(subjectScores, key = { it.subjectId }) { score ->
                        SubjectScoreRow(score, compactScore = pathId == "cnh")
                    }
                    item(key = "back") {
                        Button(onClick = onExit, modifier = Modifier.fillMaxWidth()) {
                            Text("Voltar")
                        }
                    }
                }
            }
        }
        else -> {
            val current = loaded[index]
            Column(modifier = Modifier.fillMaxSize()) {
                SessionHeader(
                    title = "Simulado ${path?.title ?: ""}",
                    subtitle = "Questão ${index + 1} de ${loaded.size}",
                    onExit = onExit,
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 20.dp, end = 20.dp, bottom = GlassBarBottomPadding),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = current.subject.name,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Timer,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = formatDuration(elapsedSeconds),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { (index + 1).toFloat() / loaded.size },
                        modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MentorIaThemeDefaults.extended.cardBorder,
                        strokeCap = StrokeCap.Round,
                    )
                    if (usedNeighborLevel && index == 0) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Poucas questões neste nível: a prova foi completada " +
                                "com o nível mais próximo.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState())
                            .padding(vertical = 16.dp),
                    ) {
                        MathText(
                            text = current.question.question,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        QuestionOptions(
                            practice = current,
                            selected = answers[index],
                            reveal = false,
                            onSelect = { answers[index] = it },
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        if (index > 0) {
                            OutlinedButton(
                                onClick = { index-- },
                                modifier = Modifier.weight(1f),
                            ) { Text("Anterior", maxLines = 1, softWrap = false) }
                        }
                        Button(
                            onClick = {
                                if (index < loaded.size - 1) index++ else finished = true
                            },
                            enabled = answers[index] != null,
                            modifier = Modifier.weight(1f),
                        ) {
                            Text(
                                if (index < loaded.size - 1) "Próxima" else "Finalizar",
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SubjectScoreRow(score: SubjectScore, compactScore: Boolean = false) {
    val ratio = if (score.total > 0) score.correct.toFloat() / score.total else 0f
    EditorialCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = score.subjectName,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = if (compactScore) {
                        "${score.correct}/${score.total} · ${(ratio * 100).toInt()}%"
                    } else {
                        "${score.correct} de ${score.total} · ${(ratio * 100).toInt()}%"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { ratio },
                modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                color = if (ratio < 0.5f) {
                    MentorIaThemeDefaults.extended.danger
                } else {
                    MaterialTheme.colorScheme.primary
                },
                trackColor = MentorIaThemeDefaults.extended.cardBorder,
                strokeCap = StrokeCap.Round,
            )
        }
    }
}

@Composable
private fun QuickSession(
    viewModel: MainViewModel,
    subjectId: String?,
    onExit: () -> Unit,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    var questions by remember { mutableStateOf<List<PracticeQuestion>?>(null) }
    var index by remember { mutableIntStateOf(0) }
    var selected by remember { mutableStateOf<Int?>(null) }
    var correctCount by remember { mutableIntStateOf(0) }
    var reloadKey by remember { mutableIntStateOf(0) }

    LaunchedEffect(subjectId, reloadKey) {
        questions = null
        index = 0
        selected = null
        correctCount = 0
        val subjects: List<SubjectItem> = if (subjectId != null) {
            manifest.subjects.filter { it.id == subjectId }
        } else {
            val chosen = progress.studyPaths
                .filter { it.isActivePracticeTrack() }
                .map { it.pathId }
                .ifEmpty { listOf("enem", "cnh", "concursos") }
            chosen.flatMap { subjectsForPath(manifest, it, progress.studyPaths) }.distinctBy { it.id }
        }
        questions = viewModel.loadPracticeQuestions(subjects, limit = 10)
    }

    val loaded = questions
    val subjectName = subjectId?.let { id -> manifest.subjects.firstOrNull { it.id == id }?.name }
    when {
        loaded == null -> LoadingBox("Preparando as questões…")
        loaded.isEmpty() -> EmptySession(
            title = "Treino rápido",
            message = "Ainda não há questões disponíveis.",
            onExit = onExit,
        )
        index >= loaded.size -> Column(modifier = Modifier.fillMaxSize()) {
            SessionHeader(title = "Treino rápido", subtitle = "Concluído", onExit = onExit)
            Box(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$correctCount de ${loaded.size} certas",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(onClick = { reloadKey++ }) {
                            Text("Treinar de novo", maxLines = 1, softWrap = false)
                        }
                        Button(onClick = onExit) { Text("Voltar") }
                    }
                }
            }
        }
        else -> {
            val current = loaded[index]
            val reveal = selected != null
            Column(modifier = Modifier.fillMaxSize()) {
                SessionHeader(
                    title = subjectName ?: "Treino rápido",
                    subtitle = "Questão ${index + 1} de ${loaded.size} · ${current.subject.name}",
                    onExit = onExit,
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 20.dp, end = 20.dp, bottom = GlassBarBottomPadding),
                ) {
                    LinearProgressIndicator(
                        progress = { (index + 1).toFloat() / loaded.size },
                        modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MentorIaThemeDefaults.extended.cardBorder,
                        strokeCap = StrokeCap.Round,
                    )
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState())
                            .padding(vertical = 16.dp),
                    ) {
                        MathText(
                            text = current.question.question,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        QuestionOptions(
                            practice = current,
                            selected = selected,
                            reveal = reveal,
                            onSelect = { option ->
                                selected = option
                                if (option == current.question.answerIndex) correctCount++
                            },
                        )
                        if (reveal && current.question.explanation.isNotBlank()) {
                            Spacer(modifier = Modifier.height(16.dp))
                            EditorialCard(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = if (selected == current.question.answerIndex) {
                                            "Você acertou"
                                        } else {
                                            "Não foi dessa vez"
                                        },
                                        style = MaterialTheme.typography.titleSmall,
                                        color = if (selected == current.question.answerIndex) {
                                            MentorIaThemeDefaults.extended.success
                                        } else {
                                            MentorIaThemeDefaults.extended.danger
                                        },
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    MathText(
                                        text = current.question.explanation,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onBackground,
                                    )
                                }
                            }
                        }
                    }
                    Button(
                        onClick = {
                            selected = null
                            index++
                        },
                        enabled = reveal,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            if (index < loaded.size - 1) "Próxima" else "Ver resultado",
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                }
            }
        }
    }
}

private fun formatDuration(totalSeconds: Long): String {
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return if (minutes >= 60) {
        "%d:%02d:%02d".format(minutes / 60, minutes % 60, seconds)
    } else {
        "%d:%02d".format(minutes, seconds)
    }
}
