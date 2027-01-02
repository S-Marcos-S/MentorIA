package com.mss.mimesis.ui.screens

import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircleOutline
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.TrendingDown
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mss.mimesis.data.model.CardRating
import com.mss.mimesis.data.model.SimuladoRecord
import com.mss.mimesis.ui.components.EditorialCard
import com.mss.mimesis.ui.components.MonthHeatmapCard
import com.mss.mimesis.ui.components.SingleLinePill
import com.mss.mimesis.ui.components.ThisWeekCard
import com.mss.mimesis.ui.components.WeekSummaryCard
import com.mss.mimesis.ui.components.WeeklyGoalCard
import com.mss.mimesis.ui.components.computeFrequency
import com.mss.mimesis.ui.components.formatCompactCount
import com.mss.mimesis.ui.components.studyPathById
import com.mss.mimesis.ui.components.isActivePracticeTrack
import com.mss.mimesis.ui.components.subjectsForPath
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.viewmodel.MainViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.max

/**
 * Unified progress: summary, lessons completed over time, flashcards, and
 * simulados (score evolution, weakest subjects, history) in one screen.
 * Every number comes from real recorded progress; empty states explain
 * what will appear instead of inventing data.
 */
@Composable
fun ProgressScreen(
    viewModel: MainViewModel,
    onOpenReview: () -> Unit,
    onOpenOffline: () -> Unit,
    onOpenRoutine: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val extended = MentorIaThemeDefaults.extended
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    // Frequency (constância): week checkboxes, goal, streak, month heatmap,
    // from real recorded daily activity.
    val frequency = remember(progress) { computeFrequency(progress) }

    val lessonById = remember(manifest) {
        manifest.subjects.flatMap { it.lessons }.associateBy { it.id }
    }
    val totalLessons = lessonById.size
    // Progress counts only lessons marked as completed, never merely opened.
    val completedLessons = remember(progress.lessons, lessonById) {
        progress.lessons.values.count { lp ->
            lp.manuallyCompleted && lp.lessonId in lessonById
        }
    }
    val cardsReviewed = progress.lessons.values.sumOf { it.flashcardsReviewed }
    val cardsDominated = progress.cardRatings.values.count { it == CardRating.EASY }
    val cardsLearning = progress.cardRatings.values.count { it != CardRating.EASY }
    val simulados = progress.simulados.sortedBy { it.takenAtMillis }
    val simuladoAverage = if (simulados.isNotEmpty()) {
        simulados.sumOf { it.percent } / simulados.size
    } else {
        null
    }

    val chosenPathIds = progress.studyPaths
        .filter { it.isActivePracticeTrack() }
        .map { it.pathId }
    val pathIds = (chosenPathIds + simulados.map { it.pathId }).distinct()
        .ifEmpty { listOf("enem", "cnh") }
    var selectedPathId by remember(pathIds) { mutableStateOf(pathIds.first()) }
    val pathSimulados = simulados.filter { it.pathId == selectedPathId }

    // Cumulative lessons completed, one point per day with a completion.
    val lessonEvolution = remember(progress.lessons) {
        val completions = progress.lessons.values
            .filter { it.manuallyCompleted }
            .map { it.completedAtMillis }
            .filter { it > 0 }
            .sorted()
        val dayFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val byDay = completions.groupBy { dayFormat.format(Date(it)) }
        var cumulative = 0
        byDay.keys.sorted().map { day ->
            cumulative += byDay[day]?.size ?: 0
            cumulative.toFloat()
        }
    }

    LazyColumn(
        state = listState,
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 12.dp, bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") {
            Column {
                Text(
                    text = "Progresso",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    softWrap = false,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Sua constância, sem pressão",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                )
            }
        }

        item(key = "frequency_week") {
            ThisWeekCard(
                summary = frequency,
                // The pencil scrolls to the goal editor card below; its
                // index is fixed by the four frequency items above it.
                onEditGoal = {
                    coroutineScope.launch { listState.animateScrollToItem(4) }
                },
            )
        }
        item(key = "frequency_summary") {
            WeekSummaryCard(summary = frequency)
        }
        item(key = "frequency_heatmap") {
            MonthHeatmapCard(summary = frequency, progress = progress)
        }
        item(key = "frequency_goal") {
            WeeklyGoalCard(
                summary = frequency,
                onGoalChange = { viewModel.setWeeklyGoalDays(it) },
            )
        }

        item(key = "summary") {
            EditorialCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SummaryRow("Aulas concluídas", "$completedLessons de $totalLessons")
                    SummaryRow("Cards dominados", cardsDominated.toString())
                    SummaryRow("Simulados feitos", simulados.size.toString())
                    SummaryRow(
                        "Média nos simulados",
                        simuladoAverage?.let { "$it%" } ?: "—",
                    )
                }
            }
        }

        item(key = "lessons_header") { ProgressSectionTitle("Aulas") }
        item(key = "lessons_chart") {
            EditorialCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
                    Text(
                        text = "Evolução das aulas concluídas",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    if (lessonEvolution.size >= 2) {
                        LineChart(
                            values = lessonEvolution,
                            lineColor = MaterialTheme.colorScheme.primary,
                            gridColor = extended.cardBorder,
                            modifier = Modifier.fillMaxWidth().height(120.dp),
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "$completedLessons aulas concluídas até hoje",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    } else {
                        EmptyNote(
                            if (completedLessons == 0) {
                                "Marque sua primeira aula como concluída e a evolução aparece aqui."
                            } else {
                                "Continue estudando: o gráfico aparece a partir do segundo dia com aulas concluídas."
                            },
                        )
                    }
                }
            }
        }
        items(pathIds, key = { "lesson_path_$it" }) { pathId ->
            val subjects = subjectsForPath(manifest, pathId, progress.studyPaths)
            val total = subjects.sumOf { it.lessons.size }
            val done = subjects.flatMap { it.lessons }.count { lesson ->
                progress.lessons[lesson.id]?.manuallyCompleted == true
            }
            PathProgressCard(
                title = studyPathById(pathId)?.title ?: pathId,
                valueText = if (total > 0) "$done de $total concluídas" else "Em breve",
                ratio = if (total > 0) done.toFloat() / total else 0f,
            )
        }

        item(key = "cards_header") { ProgressSectionTitle("Flashcards") }
        item(key = "cards_summary") {
            EditorialCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SummaryRow("Cards revisados", formatCompactCount(cardsReviewed))
                    SummaryRow("Dominados", cardsDominated.toString())
                    SummaryRow("Aprendendo", cardsLearning.toString())
                }
            }
        }
        items(pathIds, key = { "card_path_$it" }) { pathId ->
            val subjects = subjectsForPath(manifest, pathId, progress.studyPaths)
            val totalCards = subjects.sumOf { it.flashcardCount }
            val lessonIds = subjects.flatMap { s -> s.lessons.map { it.id } }.toSet()
            val reviewed = progress.lessons.values
                .filter { it.lessonId in lessonIds }
                .sumOf { it.flashcardsReviewed }
            PathProgressCard(
                title = studyPathById(pathId)?.title ?: pathId,
                valueText = if (totalCards > 0) {
                    "${formatCompactCount(reviewed)} de ${formatCompactCount(totalCards)} revisados"
                } else {
                    "Em breve"
                },
                ratio = if (totalCards > 0) {
                    (reviewed.toFloat() / totalCards).coerceIn(0f, 1f)
                } else {
                    0f
                },
            )
        }

        item(key = "sim_header") { ProgressSectionTitle("Simulados") }
        item(key = "sim_selector") {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                pathIds.forEach { pathId ->
                    SingleLinePill(
                        label = studyPathById(pathId)?.title ?: pathId,
                        selected = selectedPathId == pathId,
                        onClick = { selectedPathId = pathId },
                    )
                }
            }
        }
        if (pathSimulados.isEmpty()) {
            item(key = "sim_empty") {
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Box(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
                        EmptyNote(
                            "Nenhum simulado de ${studyPathById(selectedPathId)?.title ?: selectedPathId} ainda. " +
                                "Faça o primeiro na aba Praticar e acompanhe sua evolução aqui.",
                        )
                    }
                }
            }
        } else {
            item(key = "sim_summary") {
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        SummaryRow("Simulados feitos", pathSimulados.size.toString())
                        SummaryRow(
                            "Média de acertos",
                            "${pathSimulados.sumOf { it.percent } / pathSimulados.size}%",
                        )
                        SummaryRow(
                            "Melhor nota",
                            "${pathSimulados.maxOf { it.percent }}%",
                        )
                    }
                }
            }
            item(key = "sim_chart") {
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
                        Text(
                            text = "Evolução da nota",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        if (pathSimulados.size >= 2) {
                            LineChart(
                                values = pathSimulados.map { it.percent.toFloat() },
                                lineColor = MaterialTheme.colorScheme.primary,
                                gridColor = extended.cardBorder,
                                fixedMax = 100f,
                                modifier = Modifier.fillMaxWidth().height(140.dp),
                            )
                        } else {
                            EmptyNote("O gráfico aparece a partir do segundo simulado.")
                        }
                    }
                }
            }
            val weakest = weakestSubjects(pathSimulados)
            if (weakest.isNotEmpty()) {
                item(key = "sim_weakest_header") {
                    Text(
                        text = "Onde você mais erra",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }
                items(weakest, key = { "weak_${it.first}" }) { (name, correct, total) ->
                    val ratio = if (total > 0) correct.toFloat() / total else 0f
                    EditorialCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = name,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f),
                                )
                                Text(
                                    text = "$correct de $total · ${(ratio * 100).toInt()}%",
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
                                color = if (ratio < 0.5f) extended.danger else MaterialTheme.colorScheme.primary,
                                trackColor = extended.cardBorder,
                                strokeCap = StrokeCap.Round,
                            )
                        }
                    }
                }
            }
            item(key = "sim_history_header") {
                Text(
                    text = "Histórico",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
            val history = pathSimulados.reversed()
            items(history, key = { it.id }) { record ->
                val position = pathSimulados.indexOf(record)
                val previous = pathSimulados.getOrNull(position - 1)
                SimuladoHistoryRow(record = record, previousPercent = previous?.percent)
            }
        }

        item(key = "shortcuts") {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                ShortcutRow(
                    icon = Icons.Rounded.CheckCircleOutline,
                    title = "Rotina",
                    subtitle = "Seu plano semanal até a prova",
                    onClick = onOpenRoutine,
                )
                ShortcutRow(
                    icon = Icons.Rounded.Style,
                    title = "Revisar",
                    subtitle = "Cards e questões para revisar",
                    onClick = onOpenReview,
                )
                ShortcutRow(
                    icon = Icons.Rounded.CheckCircleOutline,
                    title = "Offline",
                    subtitle = "Aulas baixadas neste aparelho",
                    onClick = onOpenOffline,
                )
            }
        }
    }
}

private fun weakestSubjects(
    records: List<SimuladoRecord>,
): List<Triple<String, Int, Int>> {
    val totals = mutableMapOf<String, IntArray>()
    records.forEach { record ->
        record.subjectScores.forEach { score ->
            val entry = totals.getOrPut(score.subjectName) { intArrayOf(0, 0) }
            entry[0] += score.correct
            entry[1] += score.total
        }
    }
    return totals.entries
        .map { (name, values) -> Triple(name, values[0], values[1]) }
        .filter { it.third > 0 }
        .sortedBy { it.second.toFloat() / it.third }
        .take(6)
}

@Composable
private fun SimuladoHistoryRow(record: SimuladoRecord, previousPercent: Int?) {
    val dateFormat = remember { SimpleDateFormat("dd/MM/yyyy", Locale("pt", "BR")) }
    EditorialCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = dateFormat.format(Date(record.takenAtMillis)),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    softWrap = false,
                )
                Text(
                    text = "${record.correctCount} de ${record.totalQuestions} questões" +
                        " · ${record.difficulty}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                )
            }
            if (previousPercent != null && record.percent != previousPercent) {
                Icon(
                    imageVector = if (record.percent > previousPercent) {
                        Icons.Rounded.TrendingUp
                    } else {
                        Icons.Rounded.TrendingDown
                    },
                    contentDescription = null,
                    tint = if (record.percent > previousPercent) {
                        MentorIaThemeDefaults.extended.success
                    } else {
                        MentorIaThemeDefaults.extended.danger
                    },
                    modifier = Modifier.size(20.dp),
                )
            }
            Text(
                text = "${record.percent}%",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 1,
                softWrap = false,
            )
        }
    }
}

@Composable
private fun ProgressSectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.padding(top = 6.dp),
    )
}

@Composable
private fun SummaryRow(label: String, value: String) {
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

@Composable
private fun PathProgressCard(title: String, valueText: String, ratio: Float) {
    EditorialCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = valueText,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            LinearProgressIndicator(
                progress = { ratio.coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MentorIaThemeDefaults.extended.cardBorder,
                strokeCap = StrokeCap.Round,
            )
        }
    }
}

@Composable
private fun ShortcutRow(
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
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun EmptyNote(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

/** Minimal line chart drawn with Canvas: grid lines, soft area, points. */
@Composable
private fun LineChart(
    values: List<Float>,
    lineColor: Color,
    gridColor: Color,
    modifier: Modifier = Modifier,
    fixedMax: Float? = null,
) {
    if (values.size < 2) return
    Canvas(modifier = modifier) {
        val maxValue = max(fixedMax ?: (values.maxOrNull() ?: 1f), 1f)
        val minValue = 0f
        val paddingX = 8.dp.toPx()
        val paddingY = 10.dp.toPx()
        val chartWidth = size.width - paddingX * 2
        val chartHeight = size.height - paddingY * 2

        // Horizontal grid at 25/50/75/100%.
        for (fraction in listOf(0.25f, 0.5f, 0.75f, 1f)) {
            val y = paddingY + chartHeight * (1f - fraction)
            drawLine(
                color = gridColor,
                start = Offset(paddingX, y),
                end = Offset(size.width - paddingX, y),
                strokeWidth = 1.dp.toPx(),
            )
        }

        fun pointAt(index: Int): Offset {
            val x = paddingX + chartWidth * index / (values.size - 1)
            val normalized = ((values[index] - minValue) / (maxValue - minValue))
                .coerceIn(0f, 1f)
            val y = paddingY + chartHeight * (1f - normalized)
            return Offset(x, y)
        }

        val areaPath = Path().apply {
            val first = pointAt(0)
            moveTo(first.x, size.height - paddingY)
            lineTo(first.x, first.y)
            for (i in 1 until values.size) {
                val point = pointAt(i)
                lineTo(point.x, point.y)
            }
            val last = pointAt(values.size - 1)
            lineTo(last.x, size.height - paddingY)
            close()
        }
        drawPath(path = areaPath, color = lineColor.copy(alpha = 0.14f))

        val linePath = Path().apply {
            val first = pointAt(0)
            moveTo(first.x, first.y)
            for (i in 1 until values.size) {
                val point = pointAt(i)
                lineTo(point.x, point.y)
            }
        }
        drawPath(
            path = linePath,
            color = lineColor,
            style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round),
        )
        for (i in values.indices) {
            drawCircle(color = lineColor, radius = 3.5.dp.toPx(), center = pointAt(i))
        }
    }
}
