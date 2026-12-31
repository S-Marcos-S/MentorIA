package com.mss.mimesis.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mss.mimesis.AppContainer
import com.mss.mimesis.data.audio.AudioPlaybackState
import com.mss.mimesis.data.model.CardRating
import com.mss.mimesis.data.model.ConceptWikiEntry
import com.mss.mimesis.data.model.DownloadState
import com.mss.mimesis.data.model.LessonBundle
import com.mss.mimesis.data.model.LessonItem
import com.mss.mimesis.data.model.LessonTab
import com.mss.mimesis.data.model.UserProgress
import com.mss.mimesis.data.model.displayTitle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LessonUiState(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val subjectName: String = "",
    val lessonDisplayTitle: String = "",
    val bundle: LessonBundle? = null,
    val activeTab: LessonTab = LessonTab.TEXT,
    val availableTabs: List<LessonTab> = listOf(LessonTab.TEXT),
    val currentCardIndex: Int = 0,
    val isCardFlipped: Boolean = false,
    val currentQuestionIndex: Int = 0,
)

/**
 * Manages the active lesson study session across written text, voice/audio,
 * interactive mind map, flashcards, and commented questions.
 */
class LessonViewModel(
    private val container: AppContainer,
    private val subjectId: String,
    private val lessonId: String,
    private val initialTab: LessonTab? = null,
) : ViewModel() {

    private val _uiState = MutableStateFlow(LessonUiState())
    val uiState: StateFlow<LessonUiState> = _uiState.asStateFlow()

    val audioState: StateFlow<AudioPlaybackState> = container.audioController.state
    val downloadStates: StateFlow<Map<String, DownloadState>> = container.studyRepository.downloadStates
    val progress: StateFlow<UserProgress> = container.progressStore.progress

    init {
        loadLesson()
    }

    fun resolveConcept(term: String): ConceptWikiEntry {
        return container.studyRepository.resolveConcept(term, subjectId, lessonId)
    }

    fun hasConceptEntry(term: String): Boolean {
        return container.studyRepository.hasConceptEntry(term)
    }

    fun hasConceptLesson(term: String): Boolean {
        return container.studyRepository.hasConceptLesson(term)
    }

    fun loadLesson() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val subject = container.studyRepository.findSubject(subjectId)
            val lesson = container.studyRepository.findLesson(lessonId)
            if (lesson == null) {
                _uiState.update {
                    it.copy(isLoading = false, errorMessage = "Aula não encontrada no catálogo.")
                }
                return@launch
            }

            container.progressStore.recordLessonOpened(subjectId, lessonId)
            val result = container.studyRepository.loadLessonBundle(lesson)
            result.fold(
                onSuccess = { bundle ->
                    val tabs = computeAvailableTabs(bundle)
                    val startTab = when {
                        initialTab != null && tabs.contains(initialTab) -> initialTab
                        else -> tabs.firstOrNull() ?: LessonTab.TEXT
                    }
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            subjectName = subject?.name ?: "",
                            lessonDisplayTitle = subject?.displayTitle(lesson) ?: lesson.title,
                            bundle = bundle,
                            availableTabs = tabs,
                            activeTab = startTab,
                            currentCardIndex = 0,
                            isCardFlipped = false,
                            currentQuestionIndex = 0,
                        )
                    }
                    prepareAudioIfNeeded(bundle)
                },
                onFailure = {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            subjectName = subject?.name ?: "",
                            errorMessage = "Sem conexão para carregar esta aula. Baixe aulas quando estiver online para ler sem internet.",
                        )
                    }
                },
            )
        }
    }

    fun selectTab(tab: LessonTab) {
        _uiState.update { it.copy(activeTab = tab) }
        val bundle = _uiState.value.bundle ?: return
        viewModelScope.launch {
            when (tab) {
                LessonTab.TEXT -> container.progressStore.markTextRead(subjectId, lessonId)
                LessonTab.MIND_MAP -> container.progressStore.markMindMapViewed(subjectId, lessonId)
                LessonTab.AUDIO -> prepareAudioIfNeeded(bundle)
                else -> Unit
            }
        }
    }

    fun markTextCompleted() {
        viewModelScope.launch {
            container.progressStore.markTextRead(subjectId, lessonId)
        }
    }

    fun setLessonCompleted(completed: Boolean) {
        viewModelScope.launch {
            container.progressStore.setLessonCompleted(subjectId, lessonId, completed)
        }
    }

    /** Foreground time inside this lesson, ticked by the lesson screen. */
    fun recordStudyTime(seconds: Long) {
        viewModelScope.launch { container.progressStore.recordStudyTime(seconds) }
    }

    fun downloadCurrentLesson() {
        val lesson: LessonItem = _uiState.value.bundle?.lesson
            ?: container.studyRepository.findLesson(lessonId)
            ?: return
        viewModelScope.launch {
            val res = container.studyRepository.downloadLesson(lesson)
            if (res.isSuccess) {
                // Reload bundle so local audio path and offline flag refresh immediately.
                val reloaded = container.studyRepository.loadLessonBundle(lesson).getOrNull()
                if (reloaded != null) {
                    _uiState.update { it.copy(bundle = reloaded) }
                }
            }
        }
    }

    fun removeCurrentDownload() {
        viewModelScope.launch {
            container.studyRepository.removeOfflineLesson(lessonId)
            val current = _uiState.value.bundle
            if (current != null) {
                _uiState.update { it.copy(bundle = current.copy(isOffline = false, localAudioPath = null)) }
            }
        }
    }

    fun adjustFontScale(delta: Float) {
        viewModelScope.launch {
            val next = progress.value.fontScale + delta
            container.progressStore.setFontScale(next)
        }
    }

    // Audio controls
    fun toggleAudioPlayPause() = container.audioController.togglePlayPause()
    fun pauseAudioIfPlaying() {
        if (audioState.value.isPlaying) {
            container.audioController.togglePlayPause()
        }
    }
    fun seekAudioBy(deltaMs: Long) = container.audioController.seekBy(deltaMs)
    fun seekAudioToFraction(fraction: Float) = container.audioController.seekToFraction(fraction)
    fun jumpToAudioParagraph(index: Int) = container.audioController.jumpToParagraph(index)
    fun cycleAudioSpeed() = container.audioController.cycleSpeed()

    // Flashcard controls
    fun flipCard() {
        _uiState.update { it.copy(isCardFlipped = !it.isCardFlipped) }
    }

    fun rateCurrentCard(rating: CardRating) {
        val cards = _uiState.value.bundle?.flashcards.orEmpty()
        val current = cards.getOrNull(_uiState.value.currentCardIndex) ?: return
        viewModelScope.launch {
            container.progressStore.recordFlashcardRating(subjectId, lessonId, current.id, rating)
        }
        nextCard()
    }

    fun nextCard() {
        val total = _uiState.value.bundle?.flashcards?.size ?: return
        if (total == 0) return
        _uiState.update {
            val nextIdx = (it.currentCardIndex + 1) % total
            it.copy(currentCardIndex = nextIdx, isCardFlipped = false)
        }
    }

    fun previousCard() {
        val total = _uiState.value.bundle?.flashcards?.size ?: return
        if (total == 0) return
        _uiState.update {
            val prevIdx = if (it.currentCardIndex > 0) it.currentCardIndex - 1 else total - 1
            it.copy(currentCardIndex = prevIdx, isCardFlipped = false)
        }
    }

    // Quiz controls
    fun selectQuizAnswer(questionId: String, selectedIndex: Int, correctIndex: Int) {
        viewModelScope.launch {
            container.progressStore.recordQuizAnswer(
                subjectId = subjectId,
                lessonId = lessonId,
                questionId = questionId,
                selectedIndex = selectedIndex,
                isCorrect = selectedIndex == correctIndex,
            )
        }
    }

    fun nextQuestion() {
        val total = _uiState.value.bundle?.questions?.size ?: return
        if (total == 0) return
        _uiState.update {
            it.copy(currentQuestionIndex = (it.currentQuestionIndex + 1).coerceAtMost(total - 1))
        }
    }

    fun previousQuestion() {
        _uiState.update {
            it.copy(currentQuestionIndex = (it.currentQuestionIndex - 1).coerceAtLeast(0))
        }
    }

    fun resetQuiz() {
        viewModelScope.launch {
            container.progressStore.resetQuiz(subjectId, lessonId)
            _uiState.update { it.copy(currentQuestionIndex = 0) }
        }
    }

    private fun prepareAudioIfNeeded(bundle: LessonBundle) {
        if (!bundle.lesson.hasVoice && bundle.writtenMarkdown.isNullOrBlank()) return
        container.audioController.loadLessonAudio(
            lessonId = bundle.lesson.id,
            localAudioPath = bundle.localAudioPath,
            remoteAudioUrl = bundle.remoteAudioUrl,
            remoteAudioFallbackUrl = bundle.remoteAudioFallbackUrl,
            transcriptText = bundle.voiceTranscript,
            fallbackMarkdown = bundle.writtenMarkdown,
            paragraphStartSeconds = bundle.paragraphStartSeconds,
            measuredDurationSeconds = bundle.lesson.audioDurationSeconds?.toDouble(),
            onCompleted = {
                viewModelScope.launch {
                    container.progressStore.markAudioCompleted(subjectId, lessonId)
                }
            },
        )
    }

    private fun computeAvailableTabs(bundle: LessonBundle): List<LessonTab> {
        return buildList {
            if (!bundle.writtenMarkdown.isNullOrBlank()) add(LessonTab.TEXT)
            if (bundle.localAudioPath != null || bundle.remoteAudioUrl != null ||
                !bundle.voiceTranscript.isNullOrBlank() || !bundle.writtenMarkdown.isNullOrBlank()
            ) {
                add(LessonTab.AUDIO)
            }
            add(LessonTab.VIDEOS)
            if (bundle.mindMap != null) add(LessonTab.MIND_MAP)
            if (bundle.flashcards.isNotEmpty()) add(LessonTab.FLASHCARDS)
            if (bundle.questions.isNotEmpty()) add(LessonTab.QUESTIONS)
        }.ifEmpty { listOf(LessonTab.TEXT) }
    }

    override fun onCleared() {
        container.audioController.stopAll()
        super.onCleared()
    }

    companion object {
        fun provideFactory(
            container: AppContainer,
            subjectId: String,
            lessonId: String,
            initialTab: LessonTab? = null,
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return LessonViewModel(container, subjectId, lessonId, initialTab) as T
            }
        }
    }
}
