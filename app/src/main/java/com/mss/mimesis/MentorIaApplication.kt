package com.mss.mimesis

import android.app.Application
import com.mss.mimesis.data.audio.LessonAudioController
import com.mss.mimesis.data.auth.AuthRepository
import com.mss.mimesis.data.local.OfflineStorageManager
import com.mss.mimesis.data.local.ProgressStore
import com.mss.mimesis.data.remote.GitHubContentClient
import com.mss.mimesis.data.repository.StudyRepository
import com.mss.mimesis.data.routine.StudyReminderScheduler
import com.mss.mimesis.data.update.AppUpdateManager
import kotlinx.serialization.json.Json

/**
 * Lightweight dependency container shared across the Mimesis application.
 */
class AppContainer(application: Application) {
    val json: Json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        encodeDefaults = true
    }

    val remoteClient = GitHubContentClient()
    val offlineStorage = OfflineStorageManager(application, json)
    val progressStore = ProgressStore(application, json)
    val studyRepository = StudyRepository(
        context = application,
        remote = remoteClient,
        storage = offlineStorage,
        json = json,
    )
    val authRepository = AuthRepository(application, progressStore, json)
    val audioController = LessonAudioController(application)
    val updateManager = AppUpdateManager(application, json)
}

class MentorIaApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        StudyReminderScheduler.ensureChannel(this)
        StudyReminderScheduler.syncSchedule(this, container.progressStore.progress.value.routines)
    }
}
