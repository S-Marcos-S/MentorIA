package com.mss.mimesis.data.routine

import android.Manifest
import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.mss.mimesis.MainActivity
import com.mss.mimesis.MentorIaApplication
import com.mss.mimesis.R
import com.mss.mimesis.data.model.RoutineKind
import com.mss.mimesis.data.model.RoutinePlan
import com.mss.mimesis.data.model.RoutineStatus
import com.mss.mimesis.data.model.UserProgress
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Pure scheduling and suppression rules for daily study reminders.
 *
 * Notifications fire at the student's chosen study time with calm, guilt-free
 * wording, and are always suppressed if the student has already completed at
 * least one lesson on that calendar day.
 */
object StudyReminderLogic {

    private val DayKeyFormatter: DateTimeFormatter =
        DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.US)

    data class NextReminder(
        val routineId: String,
        val routineTitle: String,
        val kind: RoutineKind,
        val triggerAtMillis: Long,
    )

    data class ReminderMessage(
        val title: String,
        val body: String,
    )

    /**
     * Returns true only when the student has genuinely completed at least one
     * lesson on [date] (merely opening the app does not count).
     */
    fun hasStudiedOnDate(
        progress: UserProgress,
        date: LocalDate,
        zone: ZoneId = ZoneId.systemDefault(),
    ): Boolean {
        val dayKey = date.format(DayKeyFormatter)
        val activityCompleted = progress.activityDays[dayKey]?.lessonsCompleted ?: 0
        if (activityCompleted > 0) return true
        return progress.lessons.values.any { lp ->
            lp.manuallyCompleted && lp.completedAtMillis > 0L &&
                Instant.ofEpochMilli(lp.completedAtMillis).atZone(zone).toLocalDate() == date
        }
    }

    /**
     * Determines whether a notification should be shown right now on [today].
     * Returns the matching active [RoutinePlan], or null if the student already
     * studied today or no notifying routine is scheduled for today.
     */
    fun shouldNotifyNow(
        progress: UserProgress,
        routineId: String?,
        today: LocalDate,
        zone: ZoneId = ZoneId.systemDefault(),
    ): RoutinePlan? {
        if (hasStudiedOnDate(progress, today, zone)) return null
        val weekday = today.dayOfWeek.value
        val activeNotifying = progress.routines.filter { plan ->
            plan.status == RoutineStatus.ACTIVE &&
                plan.notify &&
                weekday in plan.weekdays
        }
        if (activeNotifying.isEmpty()) return null
        return if (!routineId.isNullOrBlank()) {
            activeNotifying.firstOrNull { it.id == routineId } ?: activeNotifying.first()
        } else {
            activeNotifying.first()
        }
    }

    /**
     * Computes the earliest upcoming reminder timestamp across all active
     * routines with [RoutinePlan.notify] enabled strictly after [now].
     */
    fun nextTrigger(
        routines: List<RoutinePlan>,
        now: ZonedDateTime,
    ): NextReminder? {
        val active = routines.filter {
            it.status == RoutineStatus.ACTIVE && it.notify && it.weekdays.isNotEmpty()
        }
        if (active.isEmpty()) return null

        var earliest: NextReminder? = null
        val baseDate = now.toLocalDate()
        for (plan in active) {
            val hour = (plan.startTimeMinutes / 60).coerceIn(0, 23)
            val minute = (plan.startTimeMinutes % 60).coerceIn(0, 59)
            val targetTime = LocalTime.of(hour, minute)
            for (dayOffset in 0L..7L) {
                val candidateDate = baseDate.plusDays(dayOffset)
                if (candidateDate.dayOfWeek.value !in plan.weekdays) continue
                val candidate = ZonedDateTime.of(candidateDate, targetTime, now.zone)
                if (!candidate.isAfter(now)) continue
                val triggerMillis = candidate.toInstant().toEpochMilli()
                if (earliest == null || triggerMillis < earliest.triggerAtMillis) {
                    earliest = NextReminder(
                        routineId = plan.id,
                        routineTitle = plan.title,
                        kind = plan.kind,
                        triggerAtMillis = triggerMillis,
                    )
                }
                break
            }
        }
        return earliest
    }

    /** Calm, guilt-free reminder text without streak pressure or scolding. */
    fun buildGentleMessage(plan: RoutinePlan): ReminderMessage = when (plan.kind) {
        RoutineKind.LANGUAGE -> ReminderMessage(
            title = "Hora do seu inglês",
            body = "Sua aula e revisão de hoje já estão separadas para quando quiser começar.",
        )
        RoutineKind.EXAM -> ReminderMessage(
            title = "Hora de estudar · ${plan.title}",
            body = "Seu plano de hoje está pronto no seu ritmo.",
        )
    }
}

object StudyReminderScheduler {

    const val CHANNEL_ID = "study_routine_reminders"
    const val ACTION_STUDY_REMINDER = "com.mss.mimesis.ACTION_STUDY_REMINDER"
    const val EXTRA_ROUTINE_ID = "routine_id"
    private const val REQUEST_CODE = 4201
    private const val NOTIFICATION_ID = 4202

    fun ensureChannel(context: Context) {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
            ?: return
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Lembretes de estudo",
            NotificationManager.IMPORTANCE_DEFAULT,
        ).apply {
            description = "Avisos tranquilos no horário escolhido para sua rotina de estudos."
        }
        manager.createNotificationChannel(channel)
    }

    fun syncSchedule(
        context: Context,
        routines: List<RoutinePlan>,
        now: ZonedDateTime = ZonedDateTime.now(),
    ) {
        val appContext = context.applicationContext
        val alarmManager = appContext.getSystemService(Context.ALARM_SERVICE) as? AlarmManager
            ?: return
        val next = StudyReminderLogic.nextTrigger(routines, now)
        if (next == null) {
            cancel(appContext)
            return
        }
        ensureChannel(appContext)
        val pendingIntent = buildPendingIntent(appContext, next.routineId)
        alarmManager.setAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            next.triggerAtMillis,
            pendingIntent,
        )
    }

    fun cancel(context: Context) {
        val appContext = context.applicationContext
        val alarmManager = appContext.getSystemService(Context.ALARM_SERVICE) as? AlarmManager
            ?: return
        val pendingIntent = buildPendingIntent(appContext, routineId = null)
        alarmManager.cancel(pendingIntent)
    }

    internal fun showNotificationIfAllowed(context: Context, plan: RoutinePlan) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS,
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }
        ensureChannel(context)
        val message = StudyReminderLogic.buildGentleMessage(plan)
        val openIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val contentIntent = PendingIntent.getActivity(
            context,
            NOTIFICATION_ID,
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(message.title)
            .setContentText(message.body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message.body))
            .setContentIntent(contentIntent)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()

        runCatching {
            NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
        }
    }

    private fun buildPendingIntent(context: Context, routineId: String?): PendingIntent {
        val intent = Intent(context, StudyReminderReceiver::class.java).apply {
            action = ACTION_STUDY_REMINDER
            if (!routineId.isNullOrBlank()) {
                putExtra(EXTRA_ROUTINE_ID, routineId)
            }
        }
        return PendingIntent.getBroadcast(
            context,
            REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }
}

class StudyReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val app = context.applicationContext as? MentorIaApplication ?: return
        val progress = app.container.progressStore.progress.value
        val action = intent?.action

        when (action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_TIME_CHANGED,
            Intent.ACTION_TIMEZONE_CHANGED,
            -> {
                StudyReminderScheduler.syncSchedule(context, progress.routines)
            }
            StudyReminderScheduler.ACTION_STUDY_REMINDER -> {
                val routineId = intent.getStringExtra(StudyReminderScheduler.EXTRA_ROUTINE_ID)
                val planToNotify = StudyReminderLogic.shouldNotifyNow(
                    progress = progress,
                    routineId = routineId,
                    today = LocalDate.now(),
                )
                if (planToNotify != null) {
                    StudyReminderScheduler.showNotificationIfAllowed(context, planToNotify)
                }
                // Schedule the next upcoming study day (advance 1 minute past now).
                StudyReminderScheduler.syncSchedule(
                    context = context,
                    routines = progress.routines,
                    now = ZonedDateTime.now().plusMinutes(1),
                )
            }
        }
    }
}
