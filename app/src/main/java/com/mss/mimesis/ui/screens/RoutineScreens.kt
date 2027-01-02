package com.mss.mimesis.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mss.mimesis.data.model.ExamDateKind
import com.mss.mimesis.data.model.RoutineDayGoal
import com.mss.mimesis.data.model.RoutineKind
import com.mss.mimesis.data.model.RoutineMode
import com.mss.mimesis.data.model.RoutinePlan
import com.mss.mimesis.data.model.RoutineStatus
import com.mss.mimesis.data.model.SubjectItem
import com.mss.mimesis.data.model.TopicStudyMode
import com.mss.mimesis.data.model.displayTitle
import com.mss.mimesis.data.routine.RoutineEngine
import com.mss.mimesis.ui.components.EditorialCard
import com.mss.mimesis.ui.components.SingleLinePill
import com.mss.mimesis.ui.components.StudyPaths
import com.mss.mimesis.ui.components.studyPathById
import com.mss.mimesis.ui.components.subjectsForPath
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.viewmodel.MainViewModel
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale
import java.util.UUID

/**
 * Weekly routine screens (exam core; Marcos, 2027-01-02): goal/date,
 * the combined capacity+availability screen, proportional grid, grid
 * editing by day list + bottom sheet, today queue and pace warnings.
 * Language routine, Progress day-goal rendering and notifications are
 * separate fronts that plug into the same [RoutinePlan] model.
 *
 * Cards always have rounded corners in both themes; minimalist, no
 * unnecessary text.
 */

private val WeekdayNames = listOf(
    "Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado", "Domingo",
)
private val WeekdayShort = listOf("S", "T", "Q", "Q", "S", "S", "D")
private val DateFormat: DateTimeFormatter =
    DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale("pt", "BR"))
private val DayKeyFormat: DateTimeFormatter =
    DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.US)

private sealed interface RoutineRoute {
    data object Home : RoutineRoute
    data object Setup : RoutineRoute
    data class Detail(val routineId: String) : RoutineRoute
    data class EditGrid(val routineId: String) : RoutineRoute
    data class EditAvailability(val routineId: String) : RoutineRoute
    data class EditTopics(val routineId: String) : RoutineRoute
}

@Composable
fun RoutineScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onOpenLesson: (String, String) -> Unit,
    onOpenReview: () -> Unit,
    onOpenPractice: () -> Unit,
    onOpenEnglishRoutine: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val weights by viewModel.enemTopicWeights.collectAsState()
    var route by remember { mutableStateOf<RoutineRoute>(RoutineRoute.Home) }

    LaunchedEffect(Unit) { viewModel.loadEnemTopicWeights() }

    // Record today's goal snapshot for every active exam routine, so the
    // monthly map can tell "studied" from "fulfilled the day's goal".
    LaunchedEffect(progress.routines, manifest) {
        val today = LocalDate.now()
        progress.routines
            .filter {
                it.kind == RoutineKind.EXAM && it.status == RoutineStatus.ACTIVE
            }
            .forEach { plan ->
                val todayPlan = RoutineEngine.todayPlan(
                    manifest, plan, progress, today,
                )
                if (todayPlan.isStudyDay && todayPlan.plannedLessons > 0) {
                    viewModel.recordRoutineDayGoal(
                        dayKey = today.format(DayKeyFormat),
                        goal = RoutineDayGoal(
                            plannedLessons = todayPlan.plannedLessons,
                            plannedMinutes = todayPlan.totalMinutes,
                            routineId = plan.id,
                        ),
                    )
                }
            }
    }

    BackHandler(enabled = route !is RoutineRoute.Home) {
        route = when (val current = route) {
            is RoutineRoute.EditGrid -> RoutineRoute.Detail(current.routineId)
            is RoutineRoute.EditAvailability ->
                RoutineRoute.Detail(current.routineId)
            is RoutineRoute.EditTopics ->
                RoutineRoute.Detail(current.routineId)
            else -> RoutineRoute.Home
        }
    }

    when (val current = route) {
        RoutineRoute.Home -> RoutineHome(
            viewModel = viewModel,
            onBack = onBack,
            onNew = { route = RoutineRoute.Setup },
            onOpen = { id ->
                val picked = progress.routines.firstOrNull { it.id == id }
                if (picked?.kind == RoutineKind.LANGUAGE) {
                    onOpenEnglishRoutine()
                } else {
                    route = RoutineRoute.Detail(id)
                }
            },
            onOpenEnglishRoutine = onOpenEnglishRoutine,
            modifier = modifier,
        )
        RoutineRoute.Setup -> RoutineSetup(
            viewModel = viewModel,
            weights = weights,
            onBack = { route = RoutineRoute.Home },
            onSaved = { route = RoutineRoute.Detail(it) },
            modifier = modifier,
        )
        is RoutineRoute.Detail -> {
            val plan = progress.routines.firstOrNull { it.id == current.routineId }
            if (plan == null) {
                LaunchedEffect(Unit) { route = RoutineRoute.Home }
            } else if (plan.kind == RoutineKind.LANGUAGE) {
                LaunchedEffect(plan.id) {
                    route = RoutineRoute.Home
                    onOpenEnglishRoutine()
                }
            } else {
                RoutineDetail(
                    viewModel = viewModel,
                    plan = plan,
                    weights = weights,
                    onBack = { route = RoutineRoute.Home },
                    onEditGrid = { route = RoutineRoute.EditGrid(plan.id) },
                    onEditAvailability = {
                        route = RoutineRoute.EditAvailability(plan.id)
                    },
                    onEditTopics = {
                        route = RoutineRoute.EditTopics(plan.id)
                    },
                    onOpenLesson = onOpenLesson,
                    onOpenReview = onOpenReview,
                    onOpenPractice = onOpenPractice,
                    modifier = modifier,
                )
            }
        }
        is RoutineRoute.EditGrid -> {
            val plan = progress.routines.firstOrNull { it.id == current.routineId }
            if (plan == null) {
                LaunchedEffect(Unit) { route = RoutineRoute.Home }
            } else {
                RoutineEditGrid(
                    viewModel = viewModel,
                    plan = plan,
                    onBack = { route = RoutineRoute.Detail(plan.id) },
                    modifier = modifier,
                )
            }
        }
        is RoutineRoute.EditAvailability -> {
            val plan = progress.routines.firstOrNull { it.id == current.routineId }
            if (plan == null) {
                LaunchedEffect(Unit) { route = RoutineRoute.Home }
            } else {
                RoutineEditAvailability(
                    viewModel = viewModel,
                    plan = plan,
                    weights = weights,
                    onBack = { route = RoutineRoute.Detail(plan.id) },
                    modifier = modifier,
                )
            }
        }
        is RoutineRoute.EditTopics -> {
            val plan = progress.routines.firstOrNull { it.id == current.routineId }
            if (plan == null) {
                LaunchedEffect(Unit) { route = RoutineRoute.Home }
            } else {
                RoutineEditTopics(
                    viewModel = viewModel,
                    plan = plan,
                    onBack = { route = RoutineRoute.Detail(plan.id) },
                    modifier = modifier,
                )
            }
        }
    }
}

// ---- shared bits -----------------------------------------------------------

@Composable
private fun RoutineHeader(
    title: String,
    subtitle: String? = null,
    onBack: () -> Unit,
) {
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
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (subtitle != null) {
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
private fun MinutesStepper(
    minutes: Int,
    onChange: (Int) -> Unit,
    step: Int = 15,
    min: Int = 15,
    max: Int = 720,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        StepCircle(
            icon = Icons.Rounded.Remove,
            description = "Diminuir tempo",
            enabled = minutes > min,
        ) { onChange((minutes - step).coerceAtLeast(min)) }
        Text(
            text = formatMinutes(minutes),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.padding(horizontal = 10.dp),
        )
        StepCircle(
            icon = Icons.Rounded.Add,
            description = "Aumentar tempo",
            enabled = minutes < max,
        ) { onChange((minutes + step).coerceAtMost(max)) }
    }
}

@Composable
private fun StepCircle(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    description: String,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(MentorIaThemeDefaults.extended.subtleSurface)
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = description,
            tint = if (enabled) {
                MaterialTheme.colorScheme.onBackground
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
            },
            modifier = Modifier.size(18.dp),
        )
    }
}

fun formatMinutes(minutes: Int): String = when {
    minutes >= 60 && minutes % 60 == 0 -> "${minutes / 60}h"
    minutes >= 60 -> "${minutes / 60}h${(minutes % 60).toString().padStart(2, '0')}"
    else -> "${minutes}min"
}

private fun formatClock(minutesAfterMidnight: Int): String =
    "%02d:%02d".format(minutesAfterMidnight / 60, minutesAfterMidnight % 60)

@Composable
private fun WeekdayPicker(
    selected: List<Int>,
    onToggle: (Int) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        (1..7).forEach { weekday ->
            val isSelected = weekday in selected
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MentorIaThemeDefaults.extended.subtleSurface
                        },
                    )
                    .clickable { onToggle(weekday) },
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = WeekdayShort[weekday - 1],
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.onPrimary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                )
            }
        }
    }
}

@Composable
private fun CapacityCard(
    capacity: RoutineEngine.Capacity,
    mode: RoutineMode,
) {
    val extended = MentorIaThemeDefaults.extended
    val percent = capacity.percent
    EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = when {
                            percent != null -> "$percent% do conteúdo"
                            capacity.forecastFinish != null ->
                                "Termina em " +
                                    capacity.forecastFinish.format(DateFormat)
                            else -> "Defina seus dias"
                        },
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        softWrap = false,
                    )
                    Text(
                        text = buildString {
                            append(capacity.band.label)
                            capacity.daysToExam?.let {
                                append(" · faltam $it dias para a prova")
                            }
                            append(
                                if (mode == RoutineMode.FOCUS) {
                                    " · foco no que mais cai"
                                } else {
                                    " · todo o conteúdo"
                                },
                            )
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (percent != null && percent >= 100) {
                    Icon(
                        imageVector = Icons.Rounded.Check,
                        contentDescription = null,
                        tint = extended.success,
                        modifier = Modifier.size(28.dp),
                    )
                }
            }
            if (percent != null) {
                LinearProgressIndicator(
                    progress = { (percent / 100f).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(CircleShape),
                    color = when {
                        percent >= 100 -> extended.success
                        percent >= 80 -> extended.warning
                        else -> extended.danger
                    },
                    trackColor = extended.subtleSurface,
                    strokeCap = StrokeCap.Round,
                )
            }
            Text(
                text = "${capacity.remainingLessons} aulas restantes · " +
                    "estimativa com margem, não é garantia",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

// ---- home ------------------------------------------------------------------

@Composable
private fun RoutineHome(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onNew: () -> Unit,
    onOpen: (String) -> Unit,
    onOpenEnglishRoutine: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val routines = progress.routines
        .filter { it.status != RoutineStatus.ARCHIVED }
        .sortedByDescending { it.updatedAtMillis }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 12.dp,
            bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") {
            RoutineHeader(
                title = "Rotina",
                subtitle = "Seu plano até a prova",
                onBack = onBack,
            )
        }
        if (routines.isEmpty()) {
            item(key = "empty") {
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 20.dp,
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "Nenhuma rotina ainda",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "Escolha um objetivo e a data da prova. " +
                                "O app monta sua semana com todas as matérias " +
                                "e mostra se o tempo cabe.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
        items(routines, key = { it.id }) { plan ->
            val capacity = remember(manifest, plan, progress.lessons) {
                if (plan.kind == RoutineKind.EXAM) {
                    RoutineEngine.capacityForPlan(manifest, plan, progress)
                } else {
                    null
                }
            }
            val pace = remember(manifest, plan, progress.lessons) {
                if (plan.kind == RoutineKind.EXAM) {
                    RoutineEngine.paceCheck(manifest, plan, progress)
                } else {
                    null
                }
            }
            EditorialCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 20.dp,
                onClick = { onOpen(plan.id) },
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = plan.title,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                        )
                        SingleLinePill(
                            label = when (plan.status) {
                                RoutineStatus.ACTIVE -> "Ativa"
                                RoutineStatus.PAUSED -> "Pausada"
                                RoutineStatus.COMPLETED -> "Concluída"
                                RoutineStatus.ARCHIVED -> "Arquivada"
                            },
                            selected = plan.status == RoutineStatus.ACTIVE,
                            onClick = { onOpen(plan.id) },
                        )
                    }
                    Text(
                        text = buildString {
                            append(
                                plan.weekdays.sorted()
                                    .joinToString(", ") { WeekdayNames[it - 1] },
                            )
                            append(" · ${formatClock(plan.startTimeMinutes)}")
                            append(" · ${formatMinutes(plan.weeklyMinutes)}/semana")
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    if (plan.kind == RoutineKind.LANGUAGE) {
                        val targetLabel = plan.targetCefr?.let { "Meta $it · " } ?: ""
                        Text(
                            text = "${targetLabel}Aula do dia e revisão de palavras",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                    if (capacity != null) {
                        Text(
                            text = buildString {
                                capacity.percent?.let {
                                    append("$it% do conteúdo até a prova")
                                } ?: capacity.forecastFinish?.let {
                                    append("Termina em ${it.format(DateFormat)}")
                                }
                                capacity.daysToExam?.let {
                                    append(" · faltam $it dias")
                                }
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                    if (pace?.behindSchedule == true) {
                        Text(
                            text = "O ritmo atual não fecha até a prova. " +
                                "Toque para ver as opções.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MentorIaThemeDefaults.extended.warning,
                        )
                    }
                }
            }
        }
        item(key = "new") {
            Button(
                onClick = onNew,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(16.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "Nova rotina",
                    maxLines = 1,
                    softWrap = false,
                )
            }
        }
        item(key = "english_routine") {
            val hasEnglishRoutine = routines.any { it.kind == RoutineKind.LANGUAGE }
            OutlinedButton(
                onClick = onOpenEnglishRoutine,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(16.dp),
            ) {
                Text(
                    text = if (hasEnglishRoutine) {
                        "Abrir rotina de inglês"
                    } else {
                        "Criar rotina de inglês"
                    },
                    maxLines = 1,
                    softWrap = false,
                )
            }
        }
    }
}

// ---- setup: goal/date -> combined capacity/availability -> grid ------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RoutineSetup(
    viewModel: MainViewModel,
    weights: Map<String, Int>,
    onBack: () -> Unit,
    onSaved: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    var step by remember { mutableIntStateOf(0) }

    // Exam goals with content. English/language routine is another front
    // plugging into the same model.
    val goalPaths = remember(manifest) {
        StudyPaths.filter { path ->
            path.id != "ingles" &&
                subjectsForPath(manifest, path.id).any { it.lessons.isNotEmpty() }
        }
    }
    var pathId by remember { mutableStateOf(goalPaths.firstOrNull()?.id ?: "enem") }
    val subjects = remember(manifest, pathId, progress.studyPaths) {
        subjectsForPath(manifest, pathId, progress.studyPaths)
            .filter { it.lessons.isNotEmpty() }
            .sortedBy { it.order }
    }
    var selectedSubjectIds by remember(pathId, subjects) {
        mutableStateOf(subjects.map { it.id }.toSet())
    }
    val chosenSubjects = subjects.filter { it.id in selectedSubjectIds }

    var examDate by remember { mutableStateOf<LocalDate?>(null) }
    var examDateKind by remember { mutableStateOf(ExamDateKind.ESTIMATED) }
    var noDate by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    var mode by remember { mutableStateOf(RoutineMode.FULL) }
    var weekdays by remember { mutableStateOf(listOf(1, 2, 3, 4, 5)) }
    var minutesByWeekday by remember {
        mutableStateOf((1..7).associate { it.toString() to 60 })
    }
    var startTimeMinutes by remember { mutableIntStateOf(19 * 60) }
    var showTimePicker by remember { mutableStateOf(false) }
    var notify by remember { mutableStateOf(true) }
    // Once the student edits minutes by hand, stop auto-filling the
    // minimum; toggling days/mode keeps recalculating the percentage.
    var minutesEditedByHand by remember { mutableStateOf(false) }
    // Prior knowledge per topic; absent = Estudar (default).
    var topicModes by remember {
        mutableStateOf<Map<String, TopicStudyMode>>(emptyMap())
    }
    var expandedSubjectIds by remember { mutableStateOf<Set<String>>(emptySet()) }

    val selection = remember(
        chosenSubjects, mode, weights, progress.lessons, topicModes,
    ) {
        RoutineEngine.selectLessons(
            chosenSubjects, mode, weights, progress, topicModes,
        )
    }
    val loads = remember(chosenSubjects, selection, topicModes) {
        RoutineEngine.loadsForSelection(chosenSubjects, selection, topicModes)
    }
    val effectiveExamDate = if (noDate) null else examDate
    val capacity = RoutineEngine.capacity(
        loads = loads,
        weekdays = weekdays,
        minutesByWeekday = minutesByWeekday,
        examDate = effectiveExamDate,
    )

    // Entering the combined screen (and changing mode/days before any
    // manual edit) pre-fills the minimum daily load to reach 100%.
    LaunchedEffect(step, mode, weekdays, effectiveExamDate, loads) {
        if (step == 2 && !minutesEditedByHand) {
            val minimum = capacity.minimumMinutesPerDay
            if (minimum != null && minimum > 0) {
                minutesByWeekday = (1..7).associate {
                    it.toString() to minimum.coerceIn(15, 720)
                }
            }
        }
    }

    fun setAllMinutes(minutes: Int) {
        minutesEditedByHand = true
        minutesByWeekday = (1..7).associate { it.toString() to minutes }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 12.dp,
            bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") {
            RoutineHeader(
                title = when (step) {
                    0 -> "Qual é o objetivo?"
                    1 -> "Matérias e temas"
                    2 -> "Seu tempo"
                    else -> "Sua semana"
                },
                subtitle = "Passo ${step + 1} de 4",
                onBack = { if (step > 0) step-- else onBack() },
            )
        }

        when (step) {
            0 -> {
                items(goalPaths, key = { it.id }) { path ->
                    val selected = path.id == pathId
                    EditorialCard(
                        modifier = Modifier.fillMaxWidth(),
                        cornerRadius = 20.dp,
                        borderColor = if (selected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MentorIaThemeDefaults.extended.cardBorder
                        },
                        borderWidth = if (selected) 1.5.dp else 1.dp,
                        onClick = { pathId = path.id },
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = path.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onBackground,
                                )
                                Text(
                                    text = path.subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme
                                        .colorScheme.onSurfaceVariant,
                                )
                            }
                            if (selected) {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                )
                            }
                        }
                    }
                }
                item(key = "exam_date") {
                    EditorialCard(
                        modifier = Modifier.fillMaxWidth(),
                        cornerRadius = 20.dp,
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Text(
                                text = "Data da prova",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                SingleLinePill(
                                    label = examDate?.format(DateFormat)
                                        ?: "Escolher data",
                                    selected = !noDate && examDate != null,
                                    onClick = {
                                        noDate = false
                                        showDatePicker = true
                                    },
                                )
                                SingleLinePill(
                                    label = "Sem data",
                                    selected = noDate,
                                    onClick = { noDate = true },
                                )
                            }
                            if (!noDate && examDate != null) {
                                Row(
                                    horizontalArrangement =
                                        Arrangement.spacedBy(8.dp),
                                ) {
                                    listOf(
                                        ExamDateKind.OFFICIAL to "Oficial",
                                        ExamDateKind.ESTIMATED to "Estimada",
                                        ExamDateKind.MANUAL to "Eu defini",
                                    ).forEach { (kind, label) ->
                                        SingleLinePill(
                                            label = label,
                                            selected = examDateKind == kind,
                                            onClick = { examDateKind = kind },
                                        )
                                    }
                                }
                                val days = java.time.temporal.ChronoUnit.DAYS
                                    .between(LocalDate.now(), examDate)
                                Text(
                                    text = "Faltam $days dias",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme
                                        .colorScheme.onSurfaceVariant,
                                )
                            }
                            if (noDate) {
                                Text(
                                    text = "Rotina contínua: o app mostra a " +
                                        "previsão de término no seu ritmo.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme
                                        .colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
                item(key = "next0") {
                    Button(
                        onClick = { step = 1 },
                        enabled = noDate || examDate != null,
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(16.dp),
                    ) { Text("Continuar") }
                }
            }

            1 -> {
                item(key = "subjects_title") {
                    Text(
                        text = "Quais matérias você vai estudar?",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }
                item(key = "subjects_intro") {
                    Text(
                        text = "Toque numa matéria para ver os temas. " +
                            "Tudo vem marcado Aprender; troque para " +
                            "Revisar o que você já sabe — revisa só " +
                            "com questões, com menos tempo.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                subjects.forEach { subject ->
                    val selected = subject.id in selectedSubjectIds
                    val expanded = subject.id in expandedSubjectIds
                    item(key = "subject_${subject.id}") {
                    EditorialCard(
                        modifier = Modifier.fillMaxWidth(),
                        cornerRadius = 16.dp,
                        onClick = {
                            expandedSubjectIds = if (expanded) {
                                expandedSubjectIds - subject.id
                            } else {
                                expandedSubjectIds + subject.id
                            }
                        },
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = subject.name,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f),
                            )
                            Text(
                                text = "${subject.lessons.size} aulas",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Spacer(modifier = Modifier.size(10.dp))
                            Text(
                                text = if (expanded) "▾" else "▸",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme
                                    .colorScheme.onSurfaceVariant,
                            )
                            Spacer(modifier = Modifier.size(10.dp))
                            Box(
                                modifier = Modifier
                                    .size(26.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable {
                                        selectedSubjectIds = if (selected) {
                                            selectedSubjectIds - subject.id
                                        } else {
                                            selectedSubjectIds + subject.id
                                        }
                                    }
                                    .background(
                                        if (selected) {
                                            MaterialTheme.colorScheme.primary
                                        } else {
                                            MentorIaThemeDefaults.extended
                                                .subtleSurface
                                        },
                                    ),
                                contentAlignment = Alignment.Center,
                            ) {
                                if (selected) {
                                    Icon(
                                        imageVector = Icons.Rounded.Check,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onPrimary,
                                        modifier = Modifier.size(16.dp),
                                    )
                                }
                            }
                        }
                    }
                    }
                if (expanded && selected) {
                    val topics = RoutineEngine.topicsOf(subject, progress)
                    if (topics.isNotEmpty()) {
                        item(key = "topic_subject_${subject.id}") {
                            TopicSubjectHeader(
                                subject = subject,
                                reviewCount = topics.count { topic ->
                                    topicModes[
                                        "${subject.id}|${topic.key}"
                                    ] == TopicStudyMode.REVIEW
                                },
                                totalCount = topics.size,
                                onAllStudy = {
                                    topicModes = topicModes.filterKeys {
                                        !it.startsWith("${subject.id}|")
                                    }
                                },
                                onAllReview = {
                                    topicModes = topicModes + topics.associate {
                                        "${subject.id}|${it.key}" to
                                            TopicStudyMode.REVIEW
                                    }
                                },
                            )
                        }
                        items(
                            topics,
                            key = { "topic_${subject.id}_${it.key}" },
                        ) { topic ->
                            TopicModeRow(
                                topic = topic,
                                mode = topicModes[
                                    "${subject.id}|${topic.key}"
                                ] ?: TopicStudyMode.STUDY,
                                onMode = { picked ->
                                    val key = "${subject.id}|${topic.key}"
                                    topicModes = if (
                                        picked == TopicStudyMode.REVIEW
                                    ) {
                                        topicModes + (key to picked)
                                    } else {
                                        topicModes - key
                                    }
                                },
                            )
                        }
                    }
                }
                }
                item(key = "next_subjects") {
                    Button(
                        onClick = { step = 2 },
                        enabled = chosenSubjects.isNotEmpty(),
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(16.dp),
                    ) { Text("Continuar") }
                }
            }

            2 -> {
                item(key = "capacity") {
                    CapacityCard(capacity = capacity, mode = mode)
                }
                item(key = "mode") {
                    EditorialCard(
                        modifier = Modifier.fillMaxWidth(),
                        cornerRadius = 20.dp,
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Text(
                                text = "O que estudar",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                SingleLinePill(
                                    label = "Todo o conteúdo",
                                    selected = mode == RoutineMode.FULL,
                                    onClick = { mode = RoutineMode.FULL },
                                )
                                SingleLinePill(
                                    label = "Foco no que mais cai",
                                    selected = mode == RoutineMode.FOCUS,
                                    onClick = { mode = RoutineMode.FOCUS },
                                )
                            }
                            Text(
                                text = if (mode == RoutineMode.FOCUS) {
                                    "Prioriza os temas que mais caem, " +
                                        "mantendo todas as matérias."
                                } else {
                                    "Todas as aulas do objetivo, na ordem."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
                item(key = "availability") {
                    EditorialCard(
                        modifier = Modifier.fillMaxWidth(),
                        cornerRadius = 20.dp,
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            Text(
                                text = "Dias e tempo",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            WeekdayPicker(selected = weekdays) { weekday ->
                                weekdays = if (weekday in weekdays) {
                                    (weekdays - weekday).sorted()
                                } else {
                                    (weekdays + weekday).sorted()
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Tempo por dia",
                                        style = MaterialTheme
                                            .typography.bodyLarge,
                                        color = MaterialTheme
                                            .colorScheme.onBackground,
                                    )
                                    Text(
                                        text = if (!minutesEditedByHand &&
                                            capacity.minimumMinutesPerDay != null
                                        ) {
                                            "Mínimo para fechar 100% até a prova"
                                        } else {
                                            "Vale para todos os dias marcados"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme
                                            .colorScheme.onSurfaceVariant,
                                    )
                                }
                                MinutesStepper(
                                    minutes = minutesByWeekday[
                                        weekdays.firstOrNull()?.toString()
                                    ] ?: 60,
                                    onChange = { setAllMinutes(it) },
                                )
                            }
                            weekdays.sorted().forEach { weekday ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = WeekdayNames[weekday - 1],
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme
                                            .colorScheme.onSurfaceVariant,
                                        modifier = Modifier.weight(1f),
                                    )
                                    MinutesStepper(
                                        minutes = minutesByWeekday[
                                            weekday.toString()
                                        ] ?: 60,
                                        onChange = { minutes ->
                                            minutesEditedByHand = true
                                            minutesByWeekday = minutesByWeekday +
                                                (weekday.toString() to minutes)
                                        },
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Horário",
                                        style = MaterialTheme
                                            .typography.bodyLarge,
                                        color = MaterialTheme
                                            .colorScheme.onBackground,
                                    )
                                    Text(
                                        text = formatClock(startTimeMinutes),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme
                                            .colorScheme.onSurfaceVariant,
                                    )
                                }
                                OutlinedButton(
                                    onClick = { showTimePicker = true },
                                    shape = RoundedCornerShape(12.dp),
                                ) { Text("Alterar") }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Notifications,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp),
                                )
                                Spacer(modifier = Modifier.size(10.dp))
                                Text(
                                    text = "Avisar no horário",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.weight(1f),
                                )
                                Switch(
                                    checked = notify,
                                    onCheckedChange = { notify = it },
                                )
                            }
                        }
                    }
                }
                item(key = "next1") {
                    Button(
                        onClick = { step = 3 },
                        enabled = weekdays.isNotEmpty(),
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(16.dp),
                    ) { Text("Ver minha semana") }
                }
            }

            else -> {
                item(key = "grid_capacity") {
                    CapacityCard(capacity = capacity, mode = mode)
                }
                val grid = RoutineEngine.weeklyGrid(
                    loads = loads,
                    weekdays = weekdays,
                    minutesByWeekday = minutesByWeekday,
                )
                items(grid, key = { it.weekday }) { day ->
                    DayGridCard(day = day)
                }
                item(key = "save") {
                    Button(
                        onClick = {
                            val plan = RoutinePlan(
                                id = UUID.randomUUID().toString(),
                                kind = RoutineKind.EXAM,
                                pathId = pathId,
                                title = studyPathById(pathId)?.title ?: pathId,
                                subjectIds = chosenSubjects.map { it.id },
                                lessonIds = selection.values.flatten()
                                    .map { it.id },
                                examDateEpochDay = effectiveExamDate
                                    ?.toEpochDay(),
                                examDateKind = if (noDate) {
                                    ExamDateKind.NONE
                                } else {
                                    examDateKind
                                },
                                mode = mode,
                                weekdays = weekdays,
                                minutesByWeekday = minutesByWeekday,
                                startTimeMinutes = startTimeMinutes,
                                notify = notify,
                                topicModes = topicModes.filter { (key, mode) ->
                                    mode == TopicStudyMode.REVIEW &&
                                        chosenSubjects.any {
                                            key.startsWith("${it.id}|")
                                        }
                                },
                                createdAtMillis = System.currentTimeMillis(),
                                updatedAtMillis = System.currentTimeMillis(),
                            )
                            viewModel.saveRoutine(plan)
                            onSaved(plan.id)
                        },
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(16.dp),
                    ) { Text("Começar rotina") }
                }
            }
        }
    }

    if (showDatePicker) {
        val state = rememberDatePickerState(
            initialSelectedDateMillis = (examDate ?: LocalDate.now().plusMonths(6))
                .atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli(),
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    state.selectedDateMillis?.let { millis ->
                        examDate = Instant.ofEpochMilli(millis)
                            .atZone(ZoneOffset.UTC).toLocalDate()
                        noDate = false
                    }
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancelar")
                }
            },
        ) { DatePicker(state = state) }
    }

    if (showTimePicker) {
        val state = rememberTimePickerState(
            initialHour = startTimeMinutes / 60,
            initialMinute = startTimeMinutes % 60,
            is24Hour = true,
        )
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    startTimeMinutes = state.hour * 60 + state.minute
                    showTimePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) {
                    Text("Cancelar")
                }
            },
            text = { TimePicker(state = state) },
        )
    }
}

@Composable
private fun DayGridCard(day: RoutineEngine.DayGrid) {
    EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = WeekdayNames[day.weekday - 1],
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = formatMinutes(day.totalMinutes),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            if (day.entries.isEmpty()) {
                Text(
                    text = "Dia livre",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            day.entries.forEach { entry ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (entry.pinned) {
                        Icon(
                            imageVector = Icons.Rounded.PushPin,
                            contentDescription = "Fixado por você",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(14.dp),
                        )
                        Spacer(modifier = Modifier.size(6.dp))
                    }
                    Text(
                        text = entry.subjectName,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        text = "${entry.lessons} " +
                            (if (entry.lessons == 1) "aula" else "aulas") +
                            " · ${formatMinutes(entry.minutes)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
            }
        }
    }
}

// ---- detail: today, grid, pace, actions ------------------------------------

@Composable
private fun RoutineDetail(
    viewModel: MainViewModel,
    plan: RoutinePlan,
    weights: Map<String, Int>,
    onBack: () -> Unit,
    onEditGrid: () -> Unit,
    onEditAvailability: () -> Unit,
    onEditTopics: () -> Unit = {},
    onOpenLesson: (String, String) -> Unit,
    onOpenReview: () -> Unit,
    onOpenPractice: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val today = LocalDate.now()
    val capacity = remember(manifest, plan, progress.lessons) {
        RoutineEngine.capacityForPlan(manifest, plan, progress, today)
    }
    val todayPlan = remember(manifest, plan, progress.lessons) {
        RoutineEngine.todayPlan(manifest, plan, progress, today)
    }
    val grid = remember(manifest, plan, progress.lessons) {
        RoutineEngine.weeklyGridForPlan(manifest, plan, progress)
    }
    val pace = remember(manifest, plan, progress.lessons) {
        RoutineEngine.paceCheck(manifest, plan, progress, today)
    }
    var showPaceDialog by remember(plan.id) {
        mutableStateOf(
            pace.behindSchedule && RoutineEngine.shouldWarnPace(plan, today),
        )
    }
    var showDelete by remember { mutableStateOf(false) }
    val subjectById = remember(manifest) {
        manifest.subjects.associateBy { it.id }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 12.dp,
            bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") {
            RoutineHeader(
                title = plan.title,
                subtitle = buildString {
                    append(
                        if (plan.mode == RoutineMode.FOCUS) {
                            "Foco no que mais cai"
                        } else {
                            "Todo o conteúdo"
                        },
                    )
                    plan.examDateEpochDay?.let {
                        append(
                            " · prova em " +
                                LocalDate.ofEpochDay(it).format(DateFormat),
                        )
                    }
                },
                onBack = onBack,
            )
        }
        item(key = "capacity") {
            CapacityCard(capacity = capacity, mode = plan.mode)
        }
        if (pace.behindSchedule) {
            item(key = "pace_banner") {
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 20.dp,
                    borderColor = MentorIaThemeDefaults.extended.warning,
                    onClick = { showPaceDialog = true },
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = "Ritmo abaixo do plano",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "Mantendo o tempo atual, você fecha " +
                                "${capacity.percent}% até a prova. " +
                                "Toque para decidir o que fazer — nada " +
                                "muda sem você confirmar.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        item(key = "today_title") {
            Text(
                text = "Hoje · ${WeekdayNames[today.dayOfWeek.value - 1]}",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }
        when {
            plan.status == RoutineStatus.PAUSED -> item(key = "today_paused") {
                InfoCard(
                    title = "Rotina pausada",
                    text = "Retome quando quiser; seu progresso fica guardado.",
                )
            }
            plan.status == RoutineStatus.COMPLETED -> item(key = "today_done") {
                InfoCard(
                    title = "Conteúdo concluído",
                    text = "Você fechou o conteúdo escolhido. " +
                        "Revisões e simulados mantêm o ritmo.",
                )
            }
            !todayPlan.isStudyDay -> item(key = "today_free") {
                InfoCard(
                    title = "Dia livre",
                    text = "Hoje não é dia de estudo na sua rotina. " +
                        "Descansar também faz parte.",
                )
            }
            else -> {
                if (todayPlan.reviewMinutes > 0) {
                    item(key = "today_review") {
                        ActionCard(
                            title = "Revisão",
                            subtitle = "Cards do que você já estudou · " +
                                formatMinutes(todayPlan.reviewMinutes),
                            onClick = onOpenReview,
                        )
                    }
                }
                items(
                    todayPlan.blocks,
                    key = { "block_${it.subjectId}" },
                ) { block ->
                    EditorialCard(
                        modifier = Modifier.fillMaxWidth(),
                        cornerRadius = 20.dp,
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = block.subjectName,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f),
                                )
                                Text(
                                    text = formatMinutes(block.minutes),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                            }
                            block.lessons.forEach { lesson ->
                                val subject = subjectById[block.subjectId]
                                val isReview =
                                    lesson.id in block.reviewLessonIds
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(
                                            MentorIaThemeDefaults.extended
                                                .subtleSurface,
                                        )
                                        .clickable {
                                            onOpenLesson(
                                                block.subjectId,
                                                lesson.id,
                                            )
                                        }
                                        .padding(
                                            horizontal = 14.dp,
                                            vertical = 12.dp,
                                        ),
                                    verticalAlignment =
                                        Alignment.CenterVertically,
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.PlayArrow,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp),
                                    )
                                    Spacer(modifier = Modifier.size(10.dp))
                                    Text(
                                        text = if (isReview) {
                                            "Questões · " +
                                                RoutineEngine.topicTitle(lesson)
                                        } else {
                                            subject?.displayTitle(lesson)
                                                ?: lesson.title
                                        },
                                        style = MaterialTheme
                                            .typography.bodyMedium,
                                        color = MaterialTheme
                                            .colorScheme.onBackground,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f),
                                    )
                                    Text(
                                        text = formatMinutes(
                                            RoutineEngine.lessonMinutes(
                                                lesson,
                                                if (isReview) {
                                                    TopicStudyMode.REVIEW
                                                } else {
                                                    TopicStudyMode.STUDY
                                                },
                                            ),
                                        ),
                                        style = MaterialTheme
                                            .typography.bodySmall,
                                        color = MaterialTheme
                                            .colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }
                }
                if (todayPlan.simuladoMinutes > 0) {
                    item(key = "today_simulado") {
                        ActionCard(
                            title = "Simulado",
                            subtitle = "Bloco de questões da semana · " +
                                formatMinutes(todayPlan.simuladoMinutes),
                            onClick = onOpenPractice,
                        )
                    }
                }
                if (todayPlan.blocks.isEmpty()) {
                    item(key = "today_empty") {
                        InfoCard(
                            title = "Nada pendente hoje",
                            text = "As matérias de hoje já foram concluídas.",
                        )
                    }
                }
            }
        }

        item(key = "grid_title") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Sua semana",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.weight(1f),
                )
                TextButton(onClick = onEditGrid) {
                    Icon(
                        imageVector = Icons.Rounded.Edit,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                    )
                    Spacer(modifier = Modifier.size(6.dp))
                    Text("Editar grade")
                }
            }
        }
        items(grid, key = { "grid_${it.weekday}" }) { day ->
            DayGridCard(day = day)
        }

        item(key = "actions") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(
                    onClick = onEditAvailability,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(16.dp),
                ) { Text("Editar dias, tempo e modo") }
                OutlinedButton(
                    onClick = onEditTopics,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(16.dp),
                ) { Text("Editar temas: aprender ou revisar") }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    OutlinedButton(
                        onClick = {
                            viewModel.saveRoutine(
                                plan.copy(
                                    status = if (
                                        plan.status == RoutineStatus.PAUSED
                                    ) {
                                        RoutineStatus.ACTIVE
                                    } else {
                                        RoutineStatus.PAUSED
                                    },
                                ),
                            )
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(16.dp),
                    ) {
                        Icon(
                            imageVector = if (
                                plan.status == RoutineStatus.PAUSED
                            ) {
                                Icons.Rounded.PlayArrow
                            } else {
                                Icons.Rounded.Pause
                            },
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.size(6.dp))
                        Text(
                            if (plan.status == RoutineStatus.PAUSED) {
                                "Retomar"
                            } else {
                                "Pausar"
                            },
                        )
                    }
                    OutlinedButton(
                        onClick = {
                            viewModel.saveRoutine(
                                plan.copy(status = RoutineStatus.ARCHIVED),
                            )
                            onBack()
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(16.dp),
                    ) { Text("Arquivar") }
                }
                TextButton(
                    onClick = { showDelete = true },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = "Excluir rotina",
                        color = MentorIaThemeDefaults.extended.danger,
                    )
                }
            }
        }
    }

    if (showPaceDialog && pace.behindSchedule) {
        PaceDialog(
            plan = plan,
            pace = pace,
            onDismiss = { showPaceDialog = false },
            onIncreaseTime = {
                val required = pace.requiredMinutesPerDay ?: return@PaceDialog
                viewModel.saveRoutine(
                    plan.copy(
                        minutesByWeekday = (1..7).associate {
                            it.toString() to required.coerceIn(15, 720)
                        },
                        paceDecision = "increase",
                        paceDecisionEpochDay = today.toEpochDay(),
                    ),
                )
                showPaceDialog = false
            },
            onFocus = {
                val subjects = plan.subjectIds.mapNotNull { subjectById[it] }
                val selection = RoutineEngine.selectLessons(
                    subjects, RoutineMode.FOCUS, weights, progress,
                    plan.topicModes,
                )
                viewModel.saveRoutine(
                    plan.copy(
                        mode = RoutineMode.FOCUS,
                        lessonIds = selection.values.flatten().map { it.id },
                        paceDecision = "focus",
                        paceDecisionEpochDay = today.toEpochDay(),
                    ),
                )
                showPaceDialog = false
            },
            onKeep = {
                viewModel.saveRoutine(
                    plan.copy(
                        paceDecision = "keep",
                        paceDecisionEpochDay = today.toEpochDay(),
                    ),
                )
                showPaceDialog = false
            },
        )
    }

    if (showDelete) {
        AlertDialog(
            onDismissRequest = { showDelete = false },
            title = { Text("Excluir rotina?") },
            text = {
                Text(
                    "O plano sai do app. Suas aulas concluídas e seu " +
                        "progresso não são apagados.",
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.deleteRoutine(plan.id)
                    showDelete = false
                    onBack()
                }) {
                    Text(
                        text = "Excluir",
                        color = MentorIaThemeDefaults.extended.danger,
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showDelete = false }) {
                    Text("Cancelar")
                }
            },
        )
    }
}

@Composable
private fun InfoCard(title: String, text: String) {
    EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun ActionCard(title: String, subtitle: String, onClick: () -> Unit) {
    EditorialCard(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = 20.dp,
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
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
            Text(
                text = "›",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Composable
private fun PaceDialog(
    plan: RoutinePlan,
    pace: RoutineEngine.PaceCheck,
    onDismiss: () -> Unit,
    onIncreaseTime: () -> Unit,
    onFocus: () -> Unit,
    onKeep: () -> Unit,
) {
    val required = pace.requiredMinutesPerDay
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("O ritmo atual não fecha") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Mantendo ${formatMinutes(plan.weeklyMinutes)} " +
                        "por semana, você fecha " +
                        "${pace.capacity.percent}% do conteúdo até a prova.",
                )
                if (pace.recommendCut) {
                    Text(
                        text = "Fechar tudo pediria " +
                            "${required?.let { formatMinutes(it) }} por dia. " +
                            "Nesse ponto, focar no que mais cai rende mais " +
                            "do que empilhar horas.",
                    )
                } else if (required != null) {
                    Text(
                        text = "Com ${formatMinutes(required)} por dia de " +
                            "estudo, o plano volta a fechar 100%.",
                    )
                }
                Text("Nada muda sem você escolher.")
            }
        },
        confirmButton = {
            Column {
                if (required != null &&
                    required <= RoutineEngine.RECOVERY_CEILING_MINUTES
                ) {
                    TextButton(onClick = onIncreaseTime) {
                        Text("Aumentar para ${formatMinutes(required)}/dia")
                    }
                }
                if (plan.mode == RoutineMode.FULL) {
                    TextButton(onClick = onFocus) {
                        Text("Focar no que mais cai")
                    }
                }
                TextButton(onClick = onKeep) {
                    Text("Manter como está")
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Depois") }
        },
    )
}

// ---- edit grid: day list + bottom sheet (no dragging between days) ---------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RoutineEditGrid(
    viewModel: MainViewModel,
    plan: RoutinePlan,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    var pins by remember(plan.id) {
        mutableStateOf(plan.pinnedSubjectDays)
    }
    var orderByDay by remember(plan.id) {
        mutableStateOf(plan.subjectOrderByDay)
    }
    var editingSubject by remember { mutableStateOf<SubjectItem?>(null) }

    val loads = remember(manifest, plan, progress.lessons) {
        RoutineEngine.loadsForPlan(manifest, plan, progress)
    }
    val grid = RoutineEngine.weeklyGrid(
        loads = loads,
        weekdays = plan.weekdays,
        minutesByWeekday = plan.minutesByWeekday,
        pinnedSubjectDays = pins,
        subjectOrderByDay = orderByDay,
    )
    val subjectById = remember(manifest) {
        manifest.subjects.associateBy { it.id }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 12.dp,
            bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") {
            RoutineHeader(
                title = "Editar grade",
                subtitle = "Toque numa matéria para mudar os dias dela",
                onBack = onBack,
            )
        }
        items(grid, key = { it.weekday }) { day ->
            EditorialCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 20.dp,
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = WeekdayNames[day.weekday - 1],
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.weight(1f),
                        )
                        Text(
                            text = formatMinutes(day.totalMinutes),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                    day.entries.forEachIndexed { index, entry ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    MentorIaThemeDefaults.extended.subtleSurface,
                                )
                                .clickable {
                                    editingSubject =
                                        subjectById[entry.subjectId]
                                }
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            if (entry.pinned) {
                                Icon(
                                    imageVector = Icons.Rounded.PushPin,
                                    contentDescription = "Fixado por você",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(14.dp),
                                )
                                Spacer(modifier = Modifier.size(6.dp))
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = entry.subjectName,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme
                                        .colorScheme.onBackground,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = "${entry.lessons} aulas · " +
                                        formatMinutes(entry.minutes),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme
                                        .colorScheme.onSurfaceVariant,
                                )
                            }
                            // Reorder inside the same day only.
                            if (index > 0) {
                                TextButton(onClick = {
                                    val ids = day.entries
                                        .map { it.subjectId }.toMutableList()
                                    val moved = ids.removeAt(index)
                                    ids.add(index - 1, moved)
                                    orderByDay = orderByDay +
                                        (day.weekday.toString() to ids)
                                }) { Text("↑") }
                            }
                            if (index < day.entries.lastIndex) {
                                TextButton(onClick = {
                                    val ids = day.entries
                                        .map { it.subjectId }.toMutableList()
                                    val moved = ids.removeAt(index)
                                    ids.add(index + 1, moved)
                                    orderByDay = orderByDay +
                                        (day.weekday.toString() to ids)
                                }) { Text("↓") }
                            }
                        }
                    }
                }
            }
        }
        item(key = "save") {
            Button(
                onClick = {
                    viewModel.saveRoutine(
                        plan.copy(
                            pinnedSubjectDays = pins,
                            subjectOrderByDay = orderByDay,
                        ),
                    )
                    onBack()
                },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(16.dp),
            ) { Text("Salvar grade") }
        }
    }

    editingSubject?.let { subject ->
        val sheetState = rememberModalBottomSheetState()
        var selectedDays by remember(subject.id) {
            mutableStateOf(
                pins[subject.id]?.toSet()
                    ?: grid.filter { day ->
                        day.entries.any { it.subjectId == subject.id }
                    }.map { it.weekday }.toSet(),
            )
        }
        ModalBottomSheet(
            onDismissRequest = { editingSubject = null },
            sheetState = sheetState,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            containerColor = MentorIaThemeDefaults.extended.cardBackground,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Text(
                    text = subject.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = "Em quais dias ela entra? Sua escolha vira " +
                        "regra e o app redistribui o resto.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                WeekdayPicker(selected = selectedDays.toList()) { weekday ->
                    if (weekday in plan.weekdays) {
                        selectedDays = if (weekday in selectedDays) {
                            selectedDays - weekday
                        } else {
                            selectedDays + weekday
                        }
                    }
                }
                Text(
                    text = "${selectedDays.size} " +
                        (if (selectedDays.size == 1) "vez" else "vezes") +
                        " por semana",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    OutlinedButton(
                        onClick = {
                            pins = pins - subject.id
                            editingSubject = null
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(16.dp),
                    ) { Text("Deixar automático") }
                    Button(
                        onClick = {
                            pins = if (selectedDays.isEmpty()) {
                                pins - subject.id
                            } else {
                                pins + (subject.id to selectedDays.sorted())
                            }
                            editingSubject = null
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(16.dp),
                    ) { Text("Fixar") }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

// ---- edit availability/mode/date --------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RoutineEditAvailability(
    viewModel: MainViewModel,
    plan: RoutinePlan,
    weights: Map<String, Int>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    var mode by remember(plan.id) { mutableStateOf(plan.mode) }
    var weekdays by remember(plan.id) { mutableStateOf(plan.weekdays) }
    var minutesByWeekday by remember(plan.id) {
        mutableStateOf(plan.minutesByWeekday)
    }
    var startTimeMinutes by remember(plan.id) {
        mutableIntStateOf(plan.startTimeMinutes)
    }
    var notify by remember(plan.id) { mutableStateOf(plan.notify) }
    var examDate by remember(plan.id) {
        mutableStateOf(plan.examDateEpochDay?.let { LocalDate.ofEpochDay(it) })
    }
    var noDate by remember(plan.id) {
        mutableStateOf(plan.examDateEpochDay == null)
    }
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }

    val subjects = remember(manifest, plan) {
        plan.subjectIds.mapNotNull { id ->
            manifest.subjects.firstOrNull { it.id == id }
        }
    }
    val selection = remember(subjects, mode, weights, progress.lessons) {
        RoutineEngine.selectLessons(
            subjects, mode, weights, progress, plan.topicModes,
        )
    }
    val loads = RoutineEngine.loadsForSelection(
        subjects, selection, plan.topicModes,
    )
    val capacity = RoutineEngine.capacity(
        loads = loads,
        weekdays = weekdays,
        minutesByWeekday = minutesByWeekday,
        examDate = if (noDate) null else examDate,
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 12.dp,
            bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item(key = "header") {
            RoutineHeader(
                title = "Dias, tempo e modo",
                subtitle = plan.title,
                onBack = onBack,
            )
        }
        item(key = "capacity") {
            CapacityCard(capacity = capacity, mode = mode)
        }
        item(key = "form") {
            EditorialCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 20.dp,
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SingleLinePill(
                            label = "Todo o conteúdo",
                            selected = mode == RoutineMode.FULL,
                            onClick = { mode = RoutineMode.FULL },
                        )
                        SingleLinePill(
                            label = "Foco no que mais cai",
                            selected = mode == RoutineMode.FOCUS,
                            onClick = { mode = RoutineMode.FOCUS },
                        )
                    }
                    WeekdayPicker(selected = weekdays) { weekday ->
                        weekdays = if (weekday in weekdays) {
                            (weekdays - weekday).sorted()
                        } else {
                            (weekdays + weekday).sorted()
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Tempo por dia",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.weight(1f),
                        )
                        MinutesStepper(
                            minutes = minutesByWeekday[
                                weekdays.firstOrNull()?.toString()
                            ] ?: 60,
                            onChange = { minutes ->
                                minutesByWeekday = (1..7).associate {
                                    it.toString() to minutes
                                }
                            },
                        )
                    }
                    weekdays.sorted().forEach { weekday ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = WeekdayNames[weekday - 1],
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme
                                    .colorScheme.onSurfaceVariant,
                                modifier = Modifier.weight(1f),
                            )
                            MinutesStepper(
                                minutes = minutesByWeekday[
                                    weekday.toString()
                                ] ?: 60,
                                onChange = { minutes ->
                                    minutesByWeekday = minutesByWeekday +
                                        (weekday.toString() to minutes)
                                },
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Horário",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Text(
                                text = formatClock(startTimeMinutes),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme
                                    .colorScheme.onSurfaceVariant,
                            )
                        }
                        OutlinedButton(
                            onClick = { showTimePicker = true },
                            shape = RoundedCornerShape(12.dp),
                        ) { Text("Alterar") }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Data da prova",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Text(
                                text = if (noDate) {
                                    "Sem data"
                                } else {
                                    examDate?.format(DateFormat) ?: "—"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme
                                    .colorScheme.onSurfaceVariant,
                            )
                        }
                        OutlinedButton(
                            onClick = {
                                noDate = false
                                showDatePicker = true
                            },
                            shape = RoundedCornerShape(12.dp),
                        ) { Text("Alterar") }
                        Spacer(modifier = Modifier.size(8.dp))
                        OutlinedButton(
                            onClick = { noDate = true },
                            shape = RoundedCornerShape(12.dp),
                        ) { Text("Sem data") }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Notifications,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.size(10.dp))
                        Text(
                            text = "Avisar no horário",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.weight(1f),
                        )
                        Switch(
                            checked = notify,
                            onCheckedChange = { notify = it },
                        )
                    }
                }
            }
        }
        item(key = "save") {
            Button(
                onClick = {
                    viewModel.saveRoutine(
                        plan.copy(
                            mode = mode,
                            lessonIds = if (mode != plan.mode) {
                                selection.values.flatten().map { it.id }
                            } else {
                                plan.lessonIds
                            },
                            weekdays = weekdays,
                            minutesByWeekday = minutesByWeekday,
                            startTimeMinutes = startTimeMinutes,
                            notify = notify,
                            examDateEpochDay = if (noDate) {
                                null
                            } else {
                                examDate?.toEpochDay()
                            },
                            examDateKind = if (noDate) {
                                ExamDateKind.NONE
                            } else {
                                plan.examDateKind
                            },
                            pinnedSubjectDays = plan.pinnedSubjectDays
                                .mapValues { (_, days) ->
                                    days.filter { it in weekdays }
                                }
                                .filterValues { it.isNotEmpty() },
                        ),
                    )
                    onBack()
                },
                enabled = weekdays.isNotEmpty(),
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(16.dp),
            ) { Text("Salvar") }
        }
    }

    if (showDatePicker) {
        val state = rememberDatePickerState(
            initialSelectedDateMillis = (examDate ?: LocalDate.now().plusMonths(6))
                .atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli(),
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    state.selectedDateMillis?.let { millis ->
                        examDate = Instant.ofEpochMilli(millis)
                            .atZone(ZoneOffset.UTC).toLocalDate()
                        noDate = false
                    }
                    showDatePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Cancelar")
                }
            },
        ) { DatePicker(state = state) }
    }
    if (showTimePicker) {
        val state = rememberTimePickerState(
            initialHour = startTimeMinutes / 60,
            initialMinute = startTimeMinutes % 60,
            is24Hour = true,
        )
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    startTimeMinutes = state.hour * 60 + state.minute
                    showTimePicker = false
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) {
                    Text("Cancelar")
                }
            },
            text = { TimePicker(state = state) },
        )
    }
}


@Composable
private fun TopicSubjectHeader(
    subject: SubjectItem,
    reviewCount: Int,
    totalCount: Int,
    onAllStudy: () -> Unit,
    onAllReview: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = subject.name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            if (reviewCount > 0) {
                Text(
                    text = "$reviewCount de $totalCount para revisar",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SingleLinePill(
                label = "Tudo aprender",
                selected = reviewCount == 0,
                onClick = onAllStudy,
            )
            SingleLinePill(
                label = "Tudo revisar",
                selected = reviewCount == totalCount && totalCount > 0,
                onClick = onAllReview,
            )
        }
    }
}

@Composable
private fun TopicModeRow(
    topic: RoutineEngine.TopicGroup,
    mode: TopicStudyMode,
    onMode: (TopicStudyMode) -> Unit,
) {
    EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 16.dp) {
        Column(
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = topic.title,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                SingleLinePill(
                    label = "Aprender · ${formatMinutes(topic.studyMinutes)}",
                    selected = mode == TopicStudyMode.STUDY,
                    onClick = { onMode(TopicStudyMode.STUDY) },
                )
                SingleLinePill(
                    label = "Revisar · ${formatMinutes(topic.reviewMinutes)}",
                    selected = mode == TopicStudyMode.REVIEW,
                    onClick = { onMode(TopicStudyMode.REVIEW) },
                )
            }
        }
    }
}

/**
 * Edit prior knowledge after creation: same Estudar/Revisar choice per
 * topic; saving recalculates load, percentage and grid from the plan.
 */
@Composable
private fun RoutineEditTopics(
    viewModel: MainViewModel,
    plan: RoutinePlan,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val progress by viewModel.progress.collectAsState()
    var topicModes by remember(plan.id) {
        mutableStateOf(plan.topicModes)
    }
    val subjects = remember(manifest, plan) {
        plan.subjectIds.mapNotNull { id ->
            manifest.subjects.firstOrNull { it.id == id }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 20.dp, end = 20.dp, top = 12.dp,
            bottom = GlassBarBottomPadding,
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item(key = "header") {
            RoutineHeader(
                title = "Aprender ou revisar",
                subtitle = plan.title,
                onBack = onBack,
            )
        }
        item(key = "intro") {
            Text(
                text = "Revisar entra só com as questões do tema, " +
                    "com menos tempo no plano.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        subjects.forEach { subject ->
            val topics = RoutineEngine.topicsOf(subject, progress)
            if (topics.isNotEmpty()) {
                item(key = "edit_topic_subject_${subject.id}") {
                    TopicSubjectHeader(
                        subject = subject,
                        reviewCount = topics.count { topic ->
                            topicModes["${subject.id}|${topic.key}"] ==
                                TopicStudyMode.REVIEW
                        },
                        totalCount = topics.size,
                        onAllStudy = {
                            topicModes = topicModes.filterKeys {
                                !it.startsWith("${subject.id}|")
                            }
                        },
                        onAllReview = {
                            topicModes = topicModes + topics.associate {
                                "${subject.id}|${it.key}" to
                                    TopicStudyMode.REVIEW
                            }
                        },
                    )
                }
                items(
                    topics,
                    key = { "edit_topic_${subject.id}_${it.key}" },
                ) { topic ->
                    TopicModeRow(
                        topic = topic,
                        mode = topicModes["${subject.id}|${topic.key}"]
                            ?: TopicStudyMode.STUDY,
                        onMode = { picked ->
                            val key = "${subject.id}|${topic.key}"
                            topicModes = if (
                                picked == TopicStudyMode.REVIEW
                            ) {
                                topicModes + (key to picked)
                            } else {
                                topicModes - key
                            }
                        },
                    )
                }
            }
        }
        item(key = "save_topics") {
            Button(
                onClick = {
                    viewModel.saveRoutine(
                        plan.copy(
                            topicModes = topicModes.filterValues {
                                it == TopicStudyMode.REVIEW
                            },
                        ),
                    )
                    onBack()
                },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(16.dp),
            ) { Text("Salvar") }
        }
    }
}
