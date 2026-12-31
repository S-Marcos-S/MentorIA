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
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mss.mimesis.data.model.DayActivity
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
 * and the current month as a heatmap. Everything derives from real recorded
 * activity ([UserProgress.activityDays]); lesson completions recorded before
 * daily activity existed are backfilled from their completion timestamps.
 */

private val DayKeyFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
private val WeekLetters = listOf("S", "T", "Q", "Q", "S", "S", "D")

data class FrequencyDay(
    val date: LocalDate,
    val activity: DayActivity,
    /** Completed lessons that day, merging activity with completion dates. */
    val lessonsCompleted: Int,
    val studied: Boolean,
    val isToday: Boolean,
    val isFuture: Boolean,
    /** Heatmap intensity 0 (none) to 4 (most). */
    val intensity: Int,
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
    /** Month grid cells, Monday-first; null = blank padding cell. */
    val monthCells: List<FrequencyDay?>,
)

fun computeFrequency(
    progress: UserProgress,
    today: LocalDate = LocalDate.now(),
): FrequencySummary {
    val zone = ZoneId.systemDefault()
    val completionsByDay = progress.lessons.values
        .filter { it.manuallyCompleted && it.completedAtMillis > 0L }
        .groupingBy {
            Instant.ofEpochMilli(it.completedAtMillis).atZone(zone).toLocalDate()
        }
        .eachCount()

    fun day(date: LocalDate): FrequencyDay {
        val activity = progress.activityDays[date.format(DayKeyFormatter)]
            ?: DayActivity()
        val completed = maxOf(activity.lessonsCompleted, completionsByDay[date] ?: 0)
        val studied = activity.studied || completed > 0
        val score = activity.studySeconds / 60 + completed * 10
        val intensity = when {
            !studied -> 0
            score < 10 -> 1
            score < 25 -> 2
            score < 45 -> 3
            else -> 4
        }
        return FrequencyDay(
            date = date,
            activity = activity,
            lessonsCompleted = completed,
            studied = studied,
            isToday = date == today,
            isFuture = date.isAfter(today),
            intensity = intensity,
        )
    }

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
    val first = month.atDay(1)
    val leadingBlanks = first.dayOfWeek.value - 1 // Monday-first grid
    val monthDays = (1..month.lengthOfMonth()).map { day(month.atDay(it)) }
    val cells = List<FrequencyDay?>(leadingBlanks) { null } + monthDays
    val paddedCells = cells + List<FrequencyDay?>(
        (7 - cells.size % 7) % 7,
    ) { null }
    val monthName = today.month
        .getDisplayName(TextStyle.FULL, Locale("pt", "BR"))
        .replaceFirstChar { it.titlecase(Locale("pt", "BR")) }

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
 * The seven days of the week as checkboxes (Marcos's adjustment): studied =
 * filled square with a check in the middle, not studied = blank outlined
 * square; today gets a highlight ring and the "hoje" label underneath.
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
                                Modifier.border(2.dp, primary, RoundedCornerShape(13.dp))
                            } else {
                                Modifier
                            },
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .then(
                                if (day.studied) {
                                    Modifier.background(primary)
                                } else {
                                    Modifier.border(
                                        1.5.dp,
                                        if (day.isFuture) {
                                            extended.cardBorder
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                                .copy(alpha = 0.55f)
                                        },
                                        RoundedCornerShape(10.dp),
                                    )
                                },
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        if (day.studied) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = "Estudou",
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = WeekLetters[index],
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                )
                // Reserved line so the card height never jumps; only today
                // shows the label, in the accent color.
                Text(
                    text = if (day.isToday) "hoje" else " ",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = primary,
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

/** "Esta semana" card at the top of the Progress tab. */
@Composable
fun ThisWeekCard(
    summary: FrequencySummary,
    onEditGoal: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EditorialCard(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Esta semana",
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
                        text = "Meta: ${summary.goalDays} dias/semana",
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
            Spacer(modifier = Modifier.height(10.dp))
            GoalProgressBar(summary.studiedThisWeek, summary.goalDays)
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

/** Three-column week summary with the gentle streak line. */
@Composable
fun WeekSummaryCard(
    summary: FrequencySummary,
    modifier: Modifier = Modifier,
) {
    EditorialCard(modifier = modifier.fillMaxWidth()) {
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
 * Current month as a heatmap. The 7-column grid fills the card width
 * (Marcos's adjustment): every cell takes an equal weight and a square
 * aspect ratio, so squares grow with the card instead of clustering left.
 */
@Composable
fun MonthHeatmapCard(
    summary: FrequencySummary,
    modifier: Modifier = Modifier,
) {
    val extended = MentorIaThemeDefaults.extended
    val primary = MaterialTheme.colorScheme.primary
    EditorialCard(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.fillMaxWidth().padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = summary.monthName,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = "menos → mais",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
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
                summary.monthCells.chunked(7).forEach { rowCells ->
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
                                val fill = when (cell.intensity) {
                                    0 -> extended.subtleSurface
                                    1 -> primary.copy(alpha = 0.28f)
                                    2 -> primary.copy(alpha = 0.5f)
                                    3 -> primary.copy(alpha = 0.75f)
                                    else -> primary
                                }
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(
                                            if (cell.isFuture) {
                                                fill.copy(alpha = 0.45f)
                                            } else {
                                                fill
                                            },
                                        )
                                        .then(
                                            if (cell.isToday) {
                                                Modifier.border(
                                                    2.dp,
                                                    primary,
                                                    RoundedCornerShape(8.dp),
                                                )
                                            } else {
                                                Modifier
                                            },
                                        ),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/** Weekly goal editor: stepper 1-7 with the goal progress bar. */
@Composable
fun WeeklyGoalCard(
    summary: FrequencySummary,
    onGoalChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    EditorialCard(modifier = modifier.fillMaxWidth()) {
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
    EditorialCard(modifier = modifier.fillMaxWidth(), onClick = onOpenProgress) {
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
            Spacer(modifier = Modifier.height(6.dp))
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
