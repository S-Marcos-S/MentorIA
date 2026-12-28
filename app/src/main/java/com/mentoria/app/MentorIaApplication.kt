package com.mentoria.app

import android.app.Application
import com.mentoria.app.data.audio.LessonAudioController
import com.mentoria.app.data.auth.AuthRepository
import com.mentoria.app.data.local.OfflineStorageManager
import com.mentoria.app.data.local.ProgressStore
import com.mentoria.app.data.remote.GitHubContentClient
import com.mentoria.app.data.repository.StudyRepository
import com.mentoria.app.data.update.AppUpdateManager
import kotlinx.serialization.json.Json

/**
 * Lightweight dependency container shared across the MentorIA application.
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
    }
}
