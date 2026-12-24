package com.mentoria.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mentoria.app.AppContainer
import com.mentoria.app.data.model.ContentManifest
import com.mentoria.app.data.model.DownloadState
import com.mentoria.app.data.model.LessonItem
import com.mentoria.app.data.model.OfflineIndex
import com.mentoria.app.data.model.SubjectItem
import com.mentoria.app.data.model.ThemeMode
import com.mentoria.app.data.model.UserProgress
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Coordinates global catalog state, category filters, search, theme toggle,
 * GitHub manifest sync, and per-lesson or per-subject offline downloads.
 */
class MainViewModel(
    private val container: AppContainer,
) : ViewModel() {

    val manifest: StateFlow<ContentManifest> = container.studyRepository.manifest
    val isSyncing: StateFlow<Boolean> = container.studyRepository.isSyncing
    val syncError: StateFlow<String?> = container.studyRepository.syncError
    val downloadStates: StateFlow<Map<String, DownloadState>> = container.studyRepository.downloadStates
    val offlineIndex: StateFlow<OfflineIndex> = container.studyRepository.offlineIndex
    val progress: StateFlow<UserProgress> = container.progressStore.progress

    private val _selectedCategory = MutableStateFlow("Todas")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _isSearchVisible = MutableStateFlow(false)
    val isSearchVisible: StateFlow<Boolean> = _isSearchVisible.asStateFlow()

    init {
        viewModelScope.launch {
            container.studyRepository.initialize()
        }
    }

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleSearch() {
        val next = !_isSearchVisible.value
        _isSearchVisible.value = next
        if (!next) _searchQuery.value = ""
    }

    fun toggleDarkLightTheme(currentlyDark: Boolean) {
        viewModelScope.launch {
            val next = if (currentlyDark) ThemeMode.LIGHT else ThemeMode.DARK_AMOLED
            container.progressStore.setThemeMode(next)
        }
    }

    fun syncNow() {
        viewModelScope.launch {
            container.studyRepository.syncManifest()
        }
    }

    fun downloadLesson(lesson: LessonItem) {
        viewModelScope.launch {
            container.studyRepository.downloadLesson(lesson)
        }
    }

    fun downloadSubject(subject: SubjectItem) {
        viewModelScope.launch {
            for (lesson in subject.lessons) {
                val state = container.studyRepository.getDownloadState(lesson.id)
                if (state !is DownloadState.Downloaded && state !is DownloadState.Downloading) {
                    container.studyRepository.downloadLesson(lesson)
                }
            }
        }
    }

    fun removeOfflineLesson(lessonId: String) {
        viewModelScope.launch {
            container.studyRepository.removeOfflineLesson(lessonId)
        }
    }

    fun clearAllDownloads() {
        viewModelScope.launch {
            container.studyRepository.removeAllDownloads()
        }
    }

    fun totalOfflineBytes(): Long = container.studyRepository.totalOfflineBytes()

    fun findSubject(subjectId: String): SubjectItem? = container.studyRepository.findSubject(subjectId)

    fun findLesson(lessonId: String): LessonItem? = container.studyRepository.findLesson(lessonId)

    companion object {
        fun provideFactory(container: AppContainer): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return MainViewModel(container) as T
                }
            }
    }
}
