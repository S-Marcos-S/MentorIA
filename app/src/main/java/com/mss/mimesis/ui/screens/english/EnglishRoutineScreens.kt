package com.mss.mimesis.ui.screens.english

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.mss.mimesis.data.model.EnglishCourse
import com.mss.mimesis.data.model.RoutineKind
import com.mss.mimesis.data.model.RoutinePlan
import com.mss.mimesis.data.model.RoutineStatus
import com.mss.mimesis.data.routine.LanguageRoutineEngine
import com.mss.mimesis.ui.components.EditorialCard
import com.mss.mimesis.ui.components.SingleLinePill
import com.mss.mimesis.ui.screens.GlassBarBottomPadding
import com.mss.mimesis.ui.screens.formatMinutes
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.viewmodel.MainViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

private val LangWeekdayNames = listOf(
    "Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado", "Domingo",
)
private val LangWeekdayShort = listOf("Seg", "Ter", "Qua", "Qui", "Sex", "Sáb", "Dom")
private val LangDayKeyFormatter: DateTimeFormatter =
    DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.US)
private val QuickClockMinutes = listOf(7 * 60, 13 * 60, 19 * 60, 20 * 60)

private fun formatStartClock(minutesAfterMidnight: Int): String =
    "%02d:%02d".format(
        (minutesAfterMidnight / 60).coerceIn(0, 23),
        (minutesAfterMidnight % 60).coerceIn(0, 59),
    )

/**
 * Entry point for the English weekly routine. Opens the Today view when an
 * English routine already exists, or the setup screen when creating/editing.
 */
@Composable
fun EnglishRoutineScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onOpenNode: (levelNumber: Int, nodeId: String) -> Unit,
    onOpenReview: () -> Unit,
    onOpenTrail: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val course = rememberEnglishCourse()
    val progress by viewModel.progress.collectAsState()
    val existingPlan = remember(progress.routines) {
        progress.routines.firstOrNull {
            it.kind == RoutineKind.LANGUAGE &&
                it.pathId == LanguageRoutineEngine.ENGLISH_PATH_ID &&
                it.status != RoutineStatus.ARCHIVED
        }
    }
    var editing by remember { mutableStateOf(false) }

    // Refresh time-based SRS due counts whenever returning to this screen.
    var resumeTick by remember { mutableIntStateOf(0) }
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) resumeTick++
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    // Record today's daily goal snapshot for the monthly Progress map.
    LaunchedEffect(existingPlan, course, resumeTick) {
        val plan = existingPlan ?: return@LaunchedEffect
        if (plan.status != RoutineStatus.ACTIVE) return@LaunchedEffect
        val today = LocalDate.now()
        val todayPlan = LanguageRoutineEngine.todayPlan(course, plan, progress, today)
        val goal = LanguageRoutineEngine.dayGoalSnapshot(plan, todayPlan)
        if (goal != null) {
            viewModel.recordRoutineDayGoal(today.format(LangDayKeyFormatter), goal)
        }
    }

    BackHandler(enabled = editing && existingPlan != null) {
        editing = false
    }

    if (existingPlan == null || editing) {
        EnglishRoutineSetupScreen(
            existingPlan = existingPlan,
            viewModel = viewModel,
            onBack = {
                if (existingPlan != null) editing = false else onBack()
            },
            onSaved = { editing = false },
            modifier = modifier,
        )
    } else {
        EnglishRoutineTodayScreen(
            plan = existingPlan,
            course = course,
            viewModel = viewModel,
            resumeTick = resumeTick,
            onBack = onBack,
            onEdit = { editing = true },
            onOpenNode = onOpenNode,
            onOpenReview = onOpenReview,
            onOpenTrail = onOpenTrail,
            modifier = modifier,
        )
    }
}

/**
 * Language routine configuration: weekday chips (Mon-Fri default), editable
 * minutes per day, study reminder time, optional CEFR target with live arrival
 * forecast card, and save CTA. No FULL/FOCUS cut and no exam date.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnglishRoutineSetupScreen(
    existingPlan: RoutinePlan?,
    viewModel: MainViewModel,
    onBack: () -> Unit,
    onSaved: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val progress by viewModel.progress.collectAsState()
    val context = LocalContext.current
    val extended = MentorIaThemeDefaults.extended

    val initialDays = remember(existingPlan?.id) {
        existingPlan?.weekdays?.takeIf { it.isNotEmpty() }
            ?: LanguageRoutineEngine.DEFAULT_WEEKDAYS
    }
    val initialDefaultMinutes = remember(existingPlan?.id) {
        initialDays.firstOrNull()?.let { existingPlan?.minutesOn(it) }?.takeIf { it > 0 }
            ?: LanguageRoutineEngine.DEFAULT_MINUTES_PER_DAY
    }

    var selectedDays by remember(existingPlan?.id) { mutableStateOf(initialDays) }
    var defaultMinutes by remember(existingPlan?.id) { mutableIntStateOf(initialDefaultMinutes) }
    val minutesByDay = remember(existingPlan?.id) {
        mutableStateMapOf<Int, Int>().apply {
            (1..7).forEach { day ->
                val saved = existingPlan?.minutesByWeekday?.get(day.toString())
                put(day, saved ?: initialDefaultMinutes)
            }
        }
    }
    var editingDayMinutes by remember { mutableStateOf<Int?>(null) }
    var startTimeMinutes by remember(existingPlan?.id) {
        mutableIntStateOf(
            existingPlan?.startTimeMinutes ?: LanguageRoutineEngine.DEFAULT_START_TIME_MINUTES,
        )
    }
    var notify by remember(existingPlan?.id) { mutableStateOf(existingPlan?.notify ?: true) }
    var targetCefr by remember(existingPlan?.id) { mutableStateOf(existingPlan?.targetCefr) }
    var showTimePicker by remember { mutableStateOf(false) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { _ ->
        // Permission outcome is handled gracefully by StudyReminderScheduler.
    }

    fun requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS,
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    val weeklyMinutes = selectedDays.sumOf { minutesByDay[it] ?: defaultMinutes }
    val forecast = remember(targetCefr, weeklyMinutes, progress.english) {
        LanguageRoutineEngine.estimateTargetArrival(
            targetCefr = targetCefr,
            weeklyMinutes = weeklyMinutes,
            english = progress.english,
        )
    }

    fun toggleDay(weekday: Int) {
        selectedDays = if (weekday in selectedDays) {
            selectedDays - weekday
        } else {
            (selectedDays + weekday).sorted()
        }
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
            LanguageRoutineHeader(
                title = "Rotina de inglês",
                subtitle = "Escolha seus dias, tempo e ritmo",
                onBack = onBack,
            )
        }

        // Top daily time stepper card (Stitch: "Quando você estuda?")
        item(key = "daily_minutes") {
            EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    RoundStepButton(
                        icon = Icons.Rounded.Remove,
                        contentDescription = "Diminuir tempo por dia",
                        enabled = defaultMinutes > 15,
                    ) {
                        val next = (defaultMinutes - 15).coerceAtLeast(15)
                        val old = defaultMinutes
                        defaultMinutes = next
                        (1..7).forEach { day ->
                            if ((minutesByDay[day] ?: old) == old) minutesByDay[day] = next
                        }
                    }
                    Text(
                        text = "${formatMinutes(defaultMinutes)} por dia",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        softWrap = false,
                    )
                    RoundStepButton(
                        icon = Icons.Rounded.Add,
                        contentDescription = "Aumentar tempo por dia",
                        enabled = defaultMinutes < 240,
                    ) {
                        val next = (defaultMinutes + 15).coerceAtMost(240)
                        val old = defaultMinutes
                        defaultMinutes = next
                        (1..7).forEach { day ->
                            if ((minutesByDay[day] ?: old) == old) minutesByDay[day] = next
                        }
                    }
                }
            }
        }

        // Compact weekday chips (Mon-Fri selected by default)
        item(key = "weekday_chips") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                (1..7).forEach { weekday ->
                    val active = weekday in selectedDays
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(42.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                if (active) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    extended.subtleSurface
                                },
                            )
                            .clickable { toggleDay(weekday) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = LangWeekdayShort[weekday - 1],
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (active) {
                                MaterialTheme.colorScheme.onPrimary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                }
            }
        }

        // Per-day list with switch and editable time badge (Stitch style)
        item(key = "per_day_card") {
            EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    (1..7).forEachIndexed { idx, weekday ->
                        val active = weekday in selectedDays
                        val dayMins = minutesByDay[weekday] ?: defaultMinutes
                        val isCustom = dayMins != defaultMinutes
                        val expanded = editingDayMinutes == weekday && active

                        Column(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        if (active) {
                                            editingDayMinutes = if (expanded) null else weekday
                                        } else {
                                            toggleDay(weekday)
                                        }
                                    }
                                    .padding(horizontal = 18.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = LangWeekdayNames[weekday - 1],
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = if (active) {
                                        MaterialTheme.colorScheme.onBackground
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    maxLines = 1,
                                    softWrap = false,
                                    modifier = Modifier.weight(1f),
                                )
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(
                                            if (active && isCustom) {
                                                MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
                                            } else {
                                                extended.subtleSurface
                                            },
                                        )
                                        .clickable(enabled = active) {
                                            editingDayMinutes = if (expanded) null else weekday
                                        }
                                        .padding(horizontal = 10.dp, vertical = 5.dp),
                                ) {
                                    Text(
                                        text = formatMinutes(dayMins),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = if (isCustom && active) {
                                            FontWeight.SemiBold
                                        } else {
                                            FontWeight.Medium
                                        },
                                        color = if (active && isCustom) {
                                            MaterialTheme.colorScheme.primary
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        },
                                        maxLines = 1,
                                        softWrap = false,
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Switch(
                                    checked = active,
                                    onCheckedChange = {
                                        toggleDay(weekday)
                                        if (!it && editingDayMinutes == weekday) {
                                            editingDayMinutes = null
                                        }
                                    },
                                )
                            }
                            if (expanded) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(start = 18.dp, end = 18.dp, bottom = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Text(
                                        text = "Tempo em ${LangWeekdayNames[weekday - 1]}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        softWrap = false,
                                    )
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    ) {
                                        RoundStepButton(
                                            icon = Icons.Rounded.Remove,
                                            contentDescription = "Diminuir tempo do dia",
                                            enabled = dayMins > 15,
                                            sizeDp = 32,
                                        ) {
                                            minutesByDay[weekday] = (dayMins - 15).coerceAtLeast(15)
                                        }
                                        Text(
                                            text = formatMinutes(dayMins),
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onBackground,
                                            maxLines = 1,
                                            softWrap = false,
                                        )
                                        RoundStepButton(
                                            icon = Icons.Rounded.Add,
                                            contentDescription = "Aumentar tempo do dia",
                                            enabled = dayMins < 240,
                                            sizeDp = 32,
                                        ) {
                                            minutesByDay[weekday] = (dayMins + 15).coerceAtMost(240)
                                        }
                                    }
                                }
                            }
                        }
                        if (idx < 6) {
                            HorizontalDivider(
                                color = extended.cardBorder,
                                modifier = Modifier.padding(horizontal = 18.dp),
                            )
                        }
                    }
                }
            }
        }

        // Preferred study time + gentle reminder switch (Stitch style)
        item(key = "study_time") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Horário de estudo",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(QuickClockMinutes, key = { it }) { clockMin ->
                        SingleLinePill(
                            label = formatStartClock(clockMin),
                            selected = startTimeMinutes == clockMin,
                            onClick = { startTimeMinutes = clockMin },
                        )
                    }
                    item(key = "custom_clock") {
                        val isCustomClock = startTimeMinutes !in QuickClockMinutes
                        SingleLinePill(
                            label = if (isCustomClock) {
                                formatStartClock(startTimeMinutes)
                            } else {
                                "Outro"
                            },
                            selected = isCustomClock,
                            icon = Icons.Rounded.Schedule,
                            onClick = { showTimePicker = true },
                        )
                    }
                }
                EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Lembrete no horário",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                softWrap = false,
                            )
                            Text(
                                text = "Só avisa se você ainda não estudou no dia",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Switch(
                            checked = notify,
                            onCheckedChange = { enabled ->
                                notify = enabled
                                if (enabled) requestNotificationPermissionIfNeeded()
                            },
                        )
                    }
                }
            }
        }

        // Optional CEFR target selector
        item(key = "target_cefr") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Nível alvo (opcional)",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item(key = "cefr_none") {
                        SingleLinePill(
                            label = "Sem meta",
                            selected = targetCefr == null,
                            onClick = { targetCefr = null },
                        )
                    }
                    items(LanguageRoutineEngine.TARGET_CEFR_OPTIONS, key = { it }) { cefr ->
                        SingleLinePill(
                            label = cefr,
                            selected = targetCefr == cefr,
                            onClick = { targetCefr = cefr },
                        )
                    }
                }
            }
        }

        // Forecast card when an optional CEFR target is selected
        if (forecast != null) {
            item(key = "forecast_card") {
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 20.dp,
                    borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = "Previsão · ${forecast.targetCefr}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            softWrap = false,
                        )
                        Text(
                            text = forecast.summaryText,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "${selectedDays.size} dias/semana · " +
                                "${formatMinutes(weeklyMinutes)}/semana · " +
                                "revisão de palavras incluída",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        // Save button
        item(key = "save_btn") {
            Button(
                onClick = {
                    if (notify) requestNotificationPermissionIfNeeded()
                    val plan = LanguageRoutineEngine.buildPlan(
                        existing = existingPlan,
                        weekdays = selectedDays,
                        minutesByWeekday = minutesByDay.toMap(),
                        startTimeMinutes = startTimeMinutes,
                        notify = notify,
                        targetCefr = targetCefr,
                    )
                    viewModel.saveRoutine(plan)
                    onSaved()
                },
                enabled = selectedDays.isNotEmpty(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
            ) {
                Text(
                    text = "Salvar rotina",
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    softWrap = false,
                )
            }
        }
    }

    if (showTimePicker) {
        val state = rememberTimePickerState(
            initialHour = (startTimeMinutes / 60).coerceIn(0, 23),
            initialMinute = (startTimeMinutes % 60).coerceIn(0, 59),
            is24Hour = true,
        )
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            title = { Text("Horário de estudo") },
            text = { TimePicker(state = state) },
            confirmButton = {
                TextButton(
                    onClick = {
                        startTimeMinutes = state.hour * 60 + state.minute
                        showTimePicker = false
                    },
                ) {
                    Text("Confirmar", maxLines = 1, softWrap = false)
                }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) {
                    Text("Cancelar", maxLines = 1, softWrap = false)
                }
            },
        )
    }
}

/**
 * English "Hoje" screen: today's lesson card with start CTA + spaced-repetition
 * word review card with pending count fitted inside today's load, plus compact
 * forecast and quick actions.
 */
@Composable
fun EnglishRoutineTodayScreen(
    plan: RoutinePlan,
    course: EnglishCourse,
    viewModel: MainViewModel,
    resumeTick: Int,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onOpenNode: (levelNumber: Int, nodeId: String) -> Unit,
    onOpenReview: () -> Unit,
    onOpenTrail: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val progress by viewModel.progress.collectAsState()
    val extended = MentorIaThemeDefaults.extended
    val today = remember(resumeTick) { LocalDate.now() }
    val nowMillis = remember(progress, resumeTick) { System.currentTimeMillis() }
    val todayPlan = remember(course, plan, progress, today, nowMillis) {
        LanguageRoutineEngine.todayPlan(course, plan, progress, today, nowMillis)
    }
    val weekdayName = LangWeekdayNames[today.dayOfWeek.value - 1]
    val headerSubtitle = when {
        todayPlan.isPaused -> "$weekdayName · rotina pausada"
        !todayPlan.isStudyDay -> "$weekdayName · dia livre"
        else -> "$weekdayName · ${formatMinutes(todayPlan.plannedMinutes)} planejados"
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
                Box(modifier = Modifier.weight(1f)) {
                    LanguageRoutineHeader(
                        title = "Hoje · Inglês",
                        subtitle = headerSubtitle,
                        onBack = onBack,
                    )
                }
                IconButton(onClick = onEdit) {
                    Icon(
                        imageVector = Icons.Rounded.Edit,
                        contentDescription = "Editar rotina de inglês",
                        tint = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }

        // Card 1: Lesson of the day (Stitch "Hoje" card)
        item(key = "lesson_today") {
            EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = "Aula do dia",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            softWrap = false,
                        )
                        val statusText = when {
                            todayPlan.isPaused -> "Pausada"
                            !todayPlan.isStudyDay -> "Dia livre"
                            todayPlan.isGoalMetToday -> "Meta cumprida"
                            else -> "No caminho"
                        }
                        val statusColor = when {
                            todayPlan.isGoalMetToday -> extended.success
                            todayPlan.isPaused || !todayPlan.isStudyDay ->
                                MaterialTheme.colorScheme.onSurfaceVariant
                            else -> MaterialTheme.colorScheme.primary
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(statusColor.copy(alpha = 0.14f))
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                        ) {
                            Text(
                                text = statusText,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = statusColor,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }

                    val nextNode = todayPlan.nextNode
                    val nextLevel = todayPlan.nextLevelNumber
                    if (nextNode != null && nextLevel != null) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(extended.subtleSurface)
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.35f),
                                    RoundedCornerShape(14.dp),
                                )
                                .clickable { onOpenNode(nextLevel, nextNode.id) }
                                .padding(14.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                Icon(
                                    imageVector = if (todayPlan.isGoalMetToday) {
                                        Icons.Rounded.CheckCircle
                                    } else {
                                        Icons.AutoMirrored.Rounded.MenuBook
                                    },
                                    contentDescription = null,
                                    tint = if (todayPlan.isGoalMetToday) {
                                        extended.success
                                    } else {
                                        MaterialTheme.colorScheme.primary
                                    },
                                    modifier = Modifier.size(22.dp),
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = nextNode.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onBackground,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Text(
                                        text = buildString {
                                            append("Nível $nextLevel")
                                            todayPlan.nextLevelTitle?.takeIf { it.isNotBlank() }
                                                ?.let { append(" · $it") }
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                                if (todayPlan.lessonMinutes > 0) {
                                    Text(
                                        text = formatMinutes(todayPlan.lessonMinutes),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        maxLines = 1,
                                        softWrap = false,
                                    )
                                }
                            }
                        }

                        if (todayPlan.isStudyDay && todayPlan.plannedLessons > 0) {
                            val ratio = (
                                todayPlan.completedToday.toFloat() / todayPlan.plannedLessons
                                ).coerceIn(0f, 1f)
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "${todayPlan.completedToday} de ${todayPlan.plannedLessons} " +
                                        if (todayPlan.plannedLessons == 1) {
                                            "atividade concluída hoje"
                                        } else {
                                            "atividades concluídas hoje"
                                        },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    softWrap = false,
                                )
                                LinearProgressIndicator(
                                    progress = { ratio },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(CircleShape),
                                    color = if (todayPlan.isGoalMetToday) {
                                        extended.success
                                    } else {
                                        MaterialTheme.colorScheme.primary
                                    },
                                    trackColor = extended.subtleSurface,
                                    strokeCap = StrokeCap.Round,
                                )
                            }
                        }

                        Button(
                            onClick = { onOpenNode(nextLevel, nextNode.id) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(14.dp),
                        ) {
                            Text(
                                text = if (todayPlan.completedToday > 0) {
                                    "Continuar estudando"
                                } else {
                                    "Começar"
                                },
                                style = MaterialTheme.typography.titleSmall,
                                maxLines = 1,
                                softWrap = false,
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    } else {
                        Text(
                            text = "Você concluiu todas as atividades disponíveis na trilha de inglês.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        // Card 2: SRS Word Review inside today's load
        item(key = "srs_review_today") {
            EditorialCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 20.dp,
                onClick = if (todayPlan.dueReviewWords > 0) onOpenReview else null,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp),
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Revisão de palavras",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                softWrap = false,
                            )
                            val subtitle = when {
                                todayPlan.dueReviewWords == 0 ->
                                    "Nenhuma palavra pendente hoje"
                                todayPlan.reviewMinutes > 0 ->
                                    "${todayPlan.dueReviewWords} pendente" +
                                        "${if (todayPlan.dueReviewWords == 1) "" else "s"} · " +
                                        "~${formatMinutes(todayPlan.reviewMinutes)} na carga de hoje"
                                else ->
                                    "${todayPlan.dueReviewWords} palavra" +
                                        "${if (todayPlan.dueReviewWords == 1) "" else "s"} pendente" +
                                        if (todayPlan.dueReviewWords == 1) "" else "s"
                            }
                            Text(
                                text = subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        if (todayPlan.dueReviewWords > 0) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(MaterialTheme.colorScheme.primary)
                                    .padding(horizontal = 10.dp, vertical = 4.dp),
                            ) {
                                Text(
                                    text = todayPlan.dueReviewWords.toString(),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    maxLines = 1,
                                    softWrap = false,
                                )
                            }
                        }
                    }
                    if (todayPlan.dueReviewWords > 0) {
                        OutlinedButton(
                            onClick = onOpenReview,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp),
                            shape = RoundedCornerShape(14.dp),
                        ) {
                            Text(
                                text = "Revisar palavras",
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                }
            }
        }

        // Optional forecast card
        todayPlan.forecast?.let { forecast ->
            item(key = "forecast") {
                EditorialCard(modifier = Modifier.fillMaxWidth(), cornerRadius = 20.dp) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = "Nível alvo · ${forecast.targetCefr}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            softWrap = false,
                        )
                        Text(
                            text = forecast.summaryText,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = "${plan.weekdays.size} dias/semana · " +
                                "${formatMinutes(plan.weeklyMinutes)}/semana · " +
                                formatStartClock(plan.startTimeMinutes),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }

        // Compact quick actions row (Stitch bottom 3 cards)
        item(key = "quick_actions") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                QuickActionTile(
                    icon = Icons.Rounded.Edit,
                    label = "Editar rotina",
                    onClick = onEdit,
                    modifier = Modifier.weight(1f),
                )
                QuickActionTile(
                    icon = if (todayPlan.isPaused) Icons.Rounded.PlayArrow else Icons.Rounded.Pause,
                    label = if (todayPlan.isPaused) "Retomar" else "Pausar",
                    onClick = {
                        val nextStatus = if (todayPlan.isPaused) {
                            RoutineStatus.ACTIVE
                        } else {
                            RoutineStatus.PAUSED
                        }
                        viewModel.saveRoutine(plan.copy(status = nextStatus))
                    },
                    modifier = Modifier.weight(1f),
                )
                QuickActionTile(
                    icon = Icons.AutoMirrored.Rounded.MenuBook,
                    label = "Trilha",
                    onClick = onOpenTrail,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun LanguageRoutineHeader(
    title: String,
    subtitle: String?,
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
private fun RoundStepButton(
    icon: ImageVector,
    contentDescription: String,
    enabled: Boolean,
    sizeDp: Int = 40,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(sizeDp.dp)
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
            modifier = Modifier.size((sizeDp / 2).dp),
        )
    }
}

@Composable
private fun QuickActionTile(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    EditorialCard(
        modifier = modifier,
        cornerRadius = 18.dp,
        onClick = onClick,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
