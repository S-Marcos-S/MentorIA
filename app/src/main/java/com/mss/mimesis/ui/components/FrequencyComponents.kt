package com.mss.mimesis.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mss.mimesis.data.model.DayActivity
import com.mss.mimesis.data.model.RoutineKind
import com.mss.mimesis.data.model.RoutineStatus
import com.mss.mimesis.data.model.UserProgress
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.YearMonth
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.time.temporal.TemporalAdjusters
import java.util.Locale

/**
 * Study frequency (constância) shared by the Progress tab and the compact
 * "Sua semana" card on Home: week checkboxes, weekly goal, gentle streak,
 * and a navigable monthly calendar map covering all months of the year.
 *
 * A calendar day counts as studied ONLY when at least one lesson was completed
 * (never from merely opening the app or opening a lesson). When a daily goal
 * exists for that day, weak color marks partial study (< goal) and strong color
 * + checkmark marks a fulfilled goal (>= goal).
 */

private val DayKeyFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
private val WeekLetters = listOf("S", "T", "Q", "Q", "S", "S", "D")
private val WeekShortNames = listOf("Seg", "Ter", "Qua", "Qui", "Sex", "Sáb", "Dom")

enum class DayGoalStatus {
    /** No lesson completed on this day. */
    NONE,

    /** Completed >= 1 lesson, but below the routine's daily goal. */
    PARTIAL,

    /** Fulfilled the day's goal (or completed >= 1 lesson with no higher routine goal). */
    FULFILLED,
}

data class FrequencyDay(
    val date: LocalDate,
    val activity: DayActivity,
    /** Completed lessons that day, merging activity with completion dates. */
    val lessonsCompleted: Int,
    /** True only when at least one lesson was completed on [date]. */
    val studied: Boolean,
    val isToday: Boolean,
    val isFuture: Boolean,
    /** Heatmap intensity 0 (none) to 4 (most). */
    val intensity: Int,
    /** Goal status driving weak color (PARTIAL) vs strong color + check (FULFILLED). */
    val goalStatus: DayGoalStatus = if (studied) DayGoalStatus.FULFILLED else DayGoalStatus.NONE,
    val plannedLessons: Int = 0,
)

data class FrequencySummary(
    /** Monday to Sunday of the current week. */
    val week: List<FrequencyDay>,
    val goalDays: Int,
    val studiedThisWeek: Int,
    val weekStudySeconds: Long,
    val weekLessonsCompleted: Int,
    /** Consecutive studied days up to today (or yesterday, gently). */
    val streakDays: Int,
    val monthName: String,
    /** Current month grid cells, Monday-first; null = blank padding cell. */
    val monthCells: List<FrequencyDay?>,
)

private fun buildCompletionsByDay(
    progress: UserProgress,
    zone: ZoneId = ZoneId.systemDefault(),
): Map<LocalDate, Int> = progress.lessons.values
    .filter { it.manuallyCompleted && it.completedAtMillis > 0L }
    .groupingBy {
        Instant.ofEpochMilli(it.completedAtMillis).atZone(zone).toLocalDate()
    }
    .eachCount()

private fun inferPlannedLessonsForDate(
    progress: UserProgress,
    date: LocalDate,
    today: LocalDate,
): Int {
    val snapshot = progress.routineDayGoals[date.format(DayKeyFormatter)]
    if (snapshot != null && snapshot.plannedLessons > 0) {
        return snapshot.plannedLessons
    }
    // For today (before any screen stamps routineDayGoals), infer from active routines.
    if (date == today) {
        val weekday = date.dayOfWeek.value
        val activeToday = progress.routines.filter {
            it.status == RoutineStatus.ACTIVE && weekday in it.weekdays && it.minutesOn(weekday) > 0
        }
        if (activeToday.isNotEmpty()) {
            val inferred = activeToday.sumOf { plan ->
                val mins = plan.minutesOn(weekday)
                if (plan.kind == RoutineKind.LANGUAGE) {
                    ((mins * 0.75).toInt() / 20).coerceAtLeast(1)
                } else {
                    (mins / 25).coerceAtLeast(1)
                }
            }
            if (inferred > 0) return inferred
        }
    }
    return 0
}

private fun computeDay(
    progress: UserProgress,
    completionsByDay: Map<LocalDate, Int>,
    date: LocalDate,
    today: LocalDate,
): FrequencyDay {
    val activity = progress.activityDays[date.format(DayKeyFormatter)] ?: DayActivity()
    val completed = maxOf(activity.lessonsCompleted, completionsByDay[date] ?: 0)
    val studied = completed > 0
    val planned = inferPlannedLessonsForDate(progress, date, today)
    val goalStatus = when {
        !studied -> DayGoalStatus.NONE
        planned > 0 && completed < planned -> DayGoalStatus.PARTIAL
        else -> DayGoalStatus.FULFILLED
    }
    val intensity = when (goalStatus) {
        DayGoalStatus.NONE -> 0
        DayGoalStatus.PARTIAL -> 1
        DayGoalStatus.FULFILLED -> 4
    }
    return FrequencyDay(
        date = date,
        activity = activity,
        lessonsCompleted = completed,
        studied = studied,
        isToday = date == today,
        isFuture = date.isAfter(today),
        intensity = intensity,
        goalStatus = goalStatus,
        plannedLessons = planned,
    )
}

/**
 * Computes the 7-column Monday-first calendar grid for any [yearMonth],
 * enabling navigation across all 12 months of the year in the Progress map.
 */
fun computeMonthCells(
    progress: UserProgress,
    yearMonth: YearMonth,
    today: LocalDate = LocalDate.now(),
    zone: ZoneId = ZoneId.systemDefault(),
): List<FrequencyDay?> {
    val completionsByDay = buildCompletionsByDay(progress, zone)
    val first = yearMonth.atDay(1)
    val leadingBlanks = first.dayOfWeek.value - 1 // Monday-first grid
    val monthDays = (1..yearMonth.lengthOfMonth()).map { dayOfMonth ->
        computeDay(progress, completionsByDay, yearMonth.atDay(dayOfMonth), today)
    }
    val cells = List<FrequencyDay?>(leadingBlanks) { null } + monthDays
    return cells + List<FrequencyDay?>((7 - cells.size % 7) % 7) { null }
}

fun formatMonthYearPtBr(yearMonth: YearMonth): String {
    val ptBr = Locale("pt", "BR")
    val monthTitle = yearMonth.month
        .getDisplayName(TextStyle.FULL, ptBr)
        .replaceFirstChar { it.titlecase(ptBr) }
    return "$monthTitle ${yearMonth.year}"
}

fun computeFrequency(
    progress: UserProgress,
    today: LocalDate = LocalDate.now(),
): FrequencySummary {
    val zone = ZoneId.systemDefault()
    val completionsByDay = buildCompletionsByDay(progress, zone)

    fun day(date: LocalDate): FrequencyDay = computeDay(progress, completionsByDay, date, today)

    val monday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
    val week = (0L..6L).map { day(monday.plusDays(it)) }

    // Gentle streak: today not studied yet does not break the sequence;
    // counting starts yesterday until the day actually ends.
    var streak = 0
    var cursor = if (day(today).studied) today else today.minusDays(1)
    while (streak < 3660 && day(cursor).studied) {
        streak++
        cursor = cursor.minusDays(1)
    }

    val month = YearMonth.from(today)
    val paddedCells = computeMonthCells(progress, month, today, zone)
    val monthName = formatMonthYearPtBr(month)

    return FrequencySummary(
        week = week,
        goalDays = progress.weeklyGoalDays.coerceIn(1, 7),
        studiedThisWeek = week.count { it.studied },
        weekStudySeconds = week.sumOf { it.activity.studySeconds },
        weekLessonsCompleted = week.sumOf { it.lessonsCompleted },
        streakDays = streak,
        monthName = monthName,
        monthCells = paddedCells,
    )
}

/** "3h20", "45min", "0min" — seconds rounded up to whole minutes. */
fun formatStudyDuration(totalSeconds: Long): String {
    val minutes = (totalSeconds + 59) / 60
    val hours = minutes / 60
    val rest = minutes % 60
    return when {
        hours > 0 && rest > 0 -> "${hours}h${rest.toString().padStart(2, '0')}"
        hours > 0 -> "${hours}h"
        else -> "${minutes}min"
    }
}

/**
 * Seven days of the week reflecting the three goal states from Stitch:
 * FULFILLED = strong primary fill + check; PARTIAL = weak primary fill;
 * NONE = neutral subtle surface. Today receives a primary focus ring.
 */
@Composable
fun WeekDayCheckboxes(
    week: List<FrequencyDay>,
    modifier: Modifier = Modifier,
) {
    val extended = MentorIaThemeDefaults.extended
    val primary = MaterialTheme.colorScheme.primary
    Row(modifier = modifier.fillMaxWidth()) {
        week.forEachIndexed { index, day ->
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .then(
                            if (day.isToday) {
                                Modifier.border(2.dp, primary, RoundedCornerShape(14.dp))
                            } else {
                                Modifier
                            },
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    val cellBg = when (day.goalStatus) {
                        DayGoalStatus.FULFILLED -> primary
                        DayGoalStatus.PARTIAL -> primary.copy(alpha = 0.24f)
                        DayGoalStatus.NONE -> extended.subtleSurface
                    }
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(cellBg)
                            .then(
                                if (day.goalStatus == DayGoalStatus.PARTIAL) {
                                    Modifier.border(
                                        1.dp,
                                        primary.copy(alpha = 0.4f),
                                        RoundedCornerShape(10.dp),
                                    )
                                } else {
                                    Modifier
                                },
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        if (day.goalStatus == DayGoalStatus.FULFILLED) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = "Meta cumprida",
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = WeekShortNames[index],
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (day.isToday) FontWeight.Bold else FontWeight.Medium,
                    color = if (day.isToday) primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                )
            }
        }
    }
}

@Composable
private fun GoalProgressBar(studiedDays: Int, goalDays: Int) {
    LinearProgressIndicator(
        progress = {
            if (goalDays > 0) {
                (studiedDays.toFloat() / goalDays).coerceIn(0f, 1f)
            } else {
                0f
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(6.dp)
            .clip(CircleShape),
        color = MaterialTheme.colorScheme.primary,
        trackColor = MentorIaThemeDefaults.extended.subtleSurface,
        strokeCap = StrokeCap.Round,
    )
}

/** "Sua semana" card at the top of the Progress tab (Stitch reference). */
@Composable
fun ThisWeekCard(
    summary: FrequencySummary,
    onEditGoal: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EditorialCard(modifier = modifier.fillMaxWidth(), cornerRadius = 20.dp) {
        Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Sua semana",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.weight(1f),
                )
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(onClick = onEditGoal)
                        .padding(horizontal = 6.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = "${summary.studiedThisWeek} " +
                            if (summary.studiedThisWeek == 1) "dia concluído" else "dias concluídos",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        softWrap = false,
                    )
                    Icon(
                        imageVector = Icons.Rounded.Edit,
                        contentDescription = "Editar meta semanal",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(14.dp),
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            WeekDayCheckboxes(summary.week)
            Spacer(modifier = Modifier.height(12.dp))
            GoalProgressBar(summary.studiedThisWeek, summary.goalDays)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Meta da semana: ${summary.studiedThisWeek} de ${summary.goalDays} dias",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                )
                val pct = if (summary.goalDays > 0) {
                    ((summary.studiedThisWeek * 100) / summary.goalDays).coerceIn(0, 100)
                } else {
                    0
                }
                Text(
                    text = "$pct%",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    softWrap = false,
                )
            }
        }
    }
}

/** Three-column week summary with the gentle streak line. */
@Composable
fun WeekSummaryCard(
    summary: FrequencySummary,
    modifier: Modifier = Modifier,
) {
    EditorialCard(modifier = modifier.fillMaxWidth(), cornerRadius = 20.dp) {
        Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {
                SummaryColumn(
                    value = summary.studiedThisWeek.toString(),
                    label = "dias estudados",
                    modifier = Modifier.weight(1f),
                )
                SummaryColumn(
                    value = formatStudyDuration(summary.weekStudySeconds),
                    label = "esta semana",
                    modifier = Modifier.weight(1f),
                )
                SummaryColumn(
                    value = summary.weekLessonsCompleted.toString(),
                    label = "aulas concluídas",
                    modifier = Modifier.weight(1f),
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Sequência atual: ${summary.streakDays} " +
                    (if (summary.streakDays == 1) "dia" else "dias") +
                    " — faltar um dia não apaga seu caminho.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun SummaryColumn(value: String, label: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            softWrap = false,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            softWrap = false,
        )
    }
}

/**
 * Navigable monthly calendar map across all 12 months of the year (Stitch
 * reference): weak color = studied without fulfilling the day's goal, strong
 * color + check = goal fulfilled, neutral = no study.
 */
@Composable
fun MonthHeatmapCard(
    summary: FrequencySummary,
    modifier: Modifier = Modifier,
    progress: UserProgress? = null,
    today: LocalDate = LocalDate.now(),
) {
    val extended = MentorIaThemeDefaults.extended
    val primary = MaterialTheme.colorScheme.primary
    val currentMonth = remember(today) { YearMonth.from(today) }
    var displayedMonth by remember(currentMonth) { mutableStateOf(currentMonth) }

    val minMonth = remember(progress, currentMonth) {
        val earliestYear = progress?.activityDays?.keys
            ?.mapNotNull { runCatching { LocalDate.parse(it, DayKeyFormatter).year }.getOrNull() }
            ?.minOrNull()
            ?.coerceAtMost(currentMonth.year)
            ?: currentMonth.year
        YearMonth.of(earliestYear, 1)
    }
    val maxMonth = remember(currentMonth) { YearMonth.of(currentMonth.year, 12) }

    val cells = remember(progress, displayedMonth, summary.monthCells, today) {
        if (progress != null) {
            computeMonthCells(progress, displayedMonth, today)
        } else {
            summary.monthCells
        }
    }
    val monthHeader = remember(displayedMonth, progress, summary.monthName) {
        if (progress != null) formatMonthYearPtBr(displayedMonth) else summary.monthName
    }
    val canGoPrev = progress != null && displayedMonth.isAfter(minMonth)
    val canGoNext = progress != null && displayedMonth.isBefore(maxMonth)

    EditorialCard(modifier = modifier.fillMaxWidth(), cornerRadius = 20.dp) {
        Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = monthHeader,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.weight(1f),
                )
                if (progress != null) {
                    IconButton(
                        onClick = { displayedMonth = displayedMonth.minusMonths(1) },
                        enabled = canGoPrev,
                        modifier = Modifier.size(36.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ChevronLeft,
                            contentDescription = "Mês anterior",
                            tint = if (canGoPrev) {
                                MaterialTheme.colorScheme.onBackground
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.35f)
                            },
                        )
                    }
                    IconButton(
                        onClick = { displayedMonth = displayedMonth.plusMonths(1) },
                        enabled = canGoNext,
                        modifier = Modifier.size(36.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ChevronRight,
                            contentDescription = "Próximo mês",
                            tint = if (canGoNext) {
                                MaterialTheme.colorScheme.onBackground
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.35f)
                            },
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                WeekLetters.forEach { letter ->
                    Text(
                        text = letter,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                cells.chunked(7).forEach { rowCells ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        rowCells.forEach { cell ->
                            if (cell == null) {
                                Spacer(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f),
                                )
                            } else {
                                val fill = when (cell.goalStatus) {
                                    DayGoalStatus.FULFILLED -> primary
                                    DayGoalStatus.PARTIAL -> primary.copy(alpha = 0.24f)
                                    DayGoalStatus.NONE -> if (cell.isFuture) {
                                        extended.subtleSurface.copy(alpha = 0.65f)
                                    } else {
                                        extended.subtleSurface
                                    }
                                }
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(fill)
                                        .then(
                                            when {
                                                cell.isToday -> Modifier.border(
                                                    2.dp,
                                                    primary,
                                                    RoundedCornerShape(10.dp),
                                                )
                                                cell.goalStatus == DayGoalStatus.PARTIAL -> Modifier.border(
                                                    1.dp,
                                                    primary.copy(alpha = 0.35f),
                                                    RoundedCornerShape(10.dp),
                                                )
                                                else -> Modifier
                                            },
                                        ),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    if (cell.goalStatus == DayGoalStatus.FULFILLED) {
                                        Icon(
                                            imageVector = Icons.Rounded.Check,
                                            contentDescription = "Meta cumprida",
                                            tint = MaterialTheme.colorScheme.onPrimary,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    } else {
                                        Text(
                                            text = cell.date.dayOfMonth.toString(),
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = if (cell.goalStatus == DayGoalStatus.PARTIAL || cell.isToday) {
                                                FontWeight.SemiBold
                                            } else {
                                                FontWeight.Normal
                                            },
                                            color = when {
                                                cell.goalStatus == DayGoalStatus.PARTIAL ->
                                                    MaterialTheme.colorScheme.onBackground
                                                cell.isFuture ->
                                                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f)
                                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                                            },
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
            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = extended.cardBorder)
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                MapLegendDot(color = primary, label = "Meta cumprida")
                MapLegendDot(color = primary.copy(alpha = 0.28f), label = "Parcial")
                MapLegendDot(color = extended.subtleSurface, label = "Sem estudo")
            }
        }
    }
}

@Composable
private fun MapLegendDot(color: Color, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(color),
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

/** Weekly goal editor: stepper 1-7 with the goal progress bar. */
@Composable
fun WeeklyGoalCard(
    summary: FrequencySummary,
    onGoalChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    EditorialCard(modifier = modifier.fillMaxWidth(), cornerRadius = 20.dp) {
        Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Meta semanal",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        softWrap = false,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Estudar ${summary.goalDays} " +
                            (if (summary.goalDays == 1) "dia" else "dias") +
                            " por semana",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
                StepperButton(
                    icon = Icons.Rounded.Remove,
                    contentDescription = "Diminuir meta",
                    enabled = summary.goalDays > 1,
                    onClick = { onGoalChange(summary.goalDays - 1) },
                )
                Spacer(modifier = Modifier.size(10.dp))
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = summary.goalDays.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
                Spacer(modifier = Modifier.size(10.dp))
                StepperButton(
                    icon = Icons.Rounded.Add,
                    contentDescription = "Aumentar meta",
                    enabled = summary.goalDays < 7,
                    onClick = { onGoalChange(summary.goalDays + 1) },
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            GoalProgressBar(summary.studiedThisWeek, summary.goalDays)
        }
    }
}

@Composable
private fun StepperButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    contentDescription: String,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(MentorIaThemeDefaults.extended.subtleSurface)
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = if (enabled) {
                MaterialTheme.colorScheme.onBackground
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
            },
            modifier = Modifier.size(20.dp),
        )
    }
}

/** Compact "Sua semana" card on Home, linking to the Progress tab. */
@Composable
fun HomeWeekCard(
    summary: FrequencySummary,
    onOpenProgress: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EditorialCard(
        modifier = modifier.fillMaxWidth(),
        cornerRadius = 20.dp,
        onClick = onOpenProgress,
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Sua semana",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = "ver progresso ›",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    softWrap = false,
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            WeekDayCheckboxes(summary.week)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "${summary.studiedThisWeek} de ${summary.goalDays} dias da meta",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                softWrap = false,
            )
        }
    }
}
