package com.mss.mimesis.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mss.mimesis.AppContainer
import com.mss.mimesis.data.model.ContentManifest
import com.mss.mimesis.data.model.DownloadState
import com.mss.mimesis.data.model.ExamEssay
import com.mss.mimesis.data.model.ExamIndex
import com.mss.mimesis.data.model.ExamQuestion
import com.mss.mimesis.data.model.LessonItem
import com.mss.mimesis.data.model.NewLessonsDetector
import com.mss.mimesis.data.model.NewLessonsNotification
import com.mss.mimesis.data.model.OfflineIndex
import com.mss.mimesis.data.model.CardRating
import com.mss.mimesis.data.model.CnhExamFormat
import com.mss.mimesis.data.model.FlashcardItem
import com.mss.mimesis.data.model.QuestionDifficultyClassifier
import com.mss.mimesis.data.model.QuestionItem
import com.mss.mimesis.data.model.SimuladoDifficulty
import com.mss.mimesis.data.model.SimuladoRecord
import com.mss.mimesis.data.model.StudyPathChoice
import com.mss.mimesis.data.model.SubjectItem
import com.mss.mimesis.data.model.ThemeMode
import com.mss.mimesis.data.model.UserProgress
import com.mss.mimesis.data.update.UpdateInfo
import com.mss.mimesis.data.update.UpdateUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import java.io.File

/**
 * Coordinates global catalog state, category filters, search, theme toggle,
 * GitHub manifest sync, new-lesson notifications, in-app APK updates, and offline downloads.
 */
class MainViewModel(
    private val container: AppContainer,
) : ViewModel() {

    val manifest: StateFlow<ContentManifest> = container.studyRepository.manifest
    val isSyncing: StateFlow<Boolean> = container.studyRepository.isSyncing
    val syncError: StateFlow<String?> = container.studyRepository.syncError
    val downloadStates: StateFlow<Map<String, DownloadState>> = container.studyRepository.downloadStates
    val offlineIndex: StateFlow<OfflineIndex> = container.studyRepository.offlineIndex
    val enemTopicWeights: StateFlow<Map<String, Int>> = container.studyRepository.enemTopicWeights
    val progress: StateFlow<UserProgress> = container.progressStore.progress
    val updateState: StateFlow<UpdateUiState> = container.updateManager.state

    private val _selectedCategory = MutableStateFlow("Todas")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _isSearchVisible = MutableStateFlow(false)
    val isSearchVisible: StateFlow<Boolean> = _isSearchVisible.asStateFlow()

    private val _newLessonsNotification = MutableStateFlow<NewLessonsNotification?>(null)
    val newLessonsNotification: StateFlow<NewLessonsNotification?> = _newLessonsNotification.asStateFlow()

    private var lastRemoteSyncAtMillis: Long = 0L
    private var initialSyncAttempted: Boolean = false

    init {
        viewModelScope.launch {
            val localCatalog = container.studyRepository.loadLocalCatalog()
            val currentProgress = container.progressStore.progress.value
            if (!currentProgress.seenLessonIdsInitialized && localCatalog != null) {
                val baseline = NewLessonsDetector.detect(
                    manifest = localCatalog,
                    previouslySeenIds = currentProgress.seenLessonIds,
                    initialized = false,
                )
                if (baseline.allKnownLessonIds.isNotEmpty()) {
                    container.progressStore.markSeenLessons(baseline.allKnownLessonIds)
                }
            }
            container.progressStore.pruneExpiredUnreadNewLessons()
            syncAndNotifyNewLessons()
            initialSyncAttempted = true
        }
        viewModelScope.launch {
            container.updateManager.checkForUpdates(
                includeBeta = container.progressStore.progress.value.receiveBetaUpdates,
            )
        }
    }

    fun saveOnboarding(
        choices: List<StudyPathChoice>,
        skippedLessonIds: List<String> = emptyList(),
    ) {
        viewModelScope.launch {
            container.progressStore.saveOnboarding(choices, skippedLessonIds)
        }
    }

    fun setLessonSkipped(lessonId: String, skipped: Boolean) {
        viewModelScope.launch {
            container.progressStore.setLessonSkipped(lessonId, skipped)
        }
    }

    fun skipOnboarding() {
        viewModelScope.launch {
            container.progressStore.skipOnboarding()
        }
    }

    /**
     * Picks one real question per subject for the placement test, capped at
     * [limit]. Subjects whose questions cannot be loaded are skipped.
     */
    suspend fun loadPlacementQuestions(
        subjects: List<SubjectItem>,
        limit: Int = 12,
    ): List<Pair<SubjectItem, QuestionItem>> {
        val picked = mutableListOf<Pair<SubjectItem, QuestionItem>>()
        for (subject in subjects) {
            if (picked.size >= limit) break
            val lesson = subject.lessons.firstOrNull { it.hasQuestions } ?: continue
            val question = container.studyRepository.loadQuestions(lesson)
                .firstOrNull { it.options.size >= 2 } ?: continue
            picked.add(subject to question)
        }
        return picked
    }

    /**
     * Draws real questions balanced across subjects (round-robin), without
     * repeating a question inside the same draw. Returns fewer than [limit]
     * when the track does not have that many questions available.
     */
    suspend fun loadPracticeQuestions(
        subjects: List<SubjectItem>,
        limit: Int,
    ): List<PracticeQuestion> =
        loadSimuladoQuestions(subjects, limit, SimuladoDifficulty.MIXED).questions

    /**
     * Same balanced draw as [loadPracticeQuestions], filtered by the chosen
     * difficulty. Each subject pool is ordered by distance from the chosen
     * level (exact level first, then the neighboring level), so when a
     * subject runs out of questions at that level the draw completes with
     * the closest level instead of shrinking the exam. [PracticeDraw]
     * reports whether that completion happened, for a discreet notice.
     *
     * With [quotas] (the CNH exam format, see [CnhExamFormat]) the draw
     * takes exactly that many questions from each listed subject instead
     * of balancing round-robin; difficulty ordering still applies inside
     * each discipline.
     */
    suspend fun loadSimuladoQuestions(
        subjects: List<SubjectItem>,
        limit: Int,
        difficulty: SimuladoDifficulty,
        quotas: Map<String, Int>? = null,
    ): PracticeDraw = coroutineScope {
        val usable = subjects.filter { subject ->
            subject.lessons.any { it.hasQuestions } &&
                (quotas == null || subject.id in quotas)
        }
        if (usable.isEmpty() || limit <= 0) {
            return@coroutineScope PracticeDraw(emptyList(), usedNeighborLevel = false)
        }
        val targetLevel = difficulty.level
        val poolsBySubject = usable.map { subject ->
            async {
                // Filtered draws look at more lessons so the chosen level
                // has enough candidates in every subject.
                val lessons = subject.lessons.filter { it.hasQuestions }.shuffled()
                    .take(if (targetLevel == null) 4 else 8)
                val questions = lessons.flatMap { lesson ->
                    container.studyRepository.loadQuestions(lesson)
                        .filter { it.options.size >= 2 }
                        .map { PracticeQuestion(subject, lesson, it) }
                }.shuffled()
                val ordered = if (targetLevel == null) {
                    questions
                } else {
                    questions.sortedBy { candidate ->
                        kotlin.math.abs(
                            QuestionDifficultyClassifier
                                .classify(candidate.question, candidate.lesson).ordinal -
                                targetLevel.ordinal,
                        )
                    }
                }
                subject.id to ordered
            }
        }.awaitAll().toMap()
        // Question ids repeat across lessons ("q-1" in every lesson), so
        // uniqueness is per lesson + question, never the id alone.
        fun uniqueKey(candidate: PracticeQuestion) =
            "${candidate.lesson.id}/${candidate.question.id}"
        val picked = if (quotas != null) {
            CnhExamFormat.selectByQuota(poolsBySubject, quotas) { uniqueKey(it) }
        } else {
            val pools = poolsBySubject.values.map { ArrayDeque(it) }
            val balanced = mutableListOf<PracticeQuestion>()
            val seen = mutableSetOf<String>()
            var progressed = true
            while (balanced.size < limit && progressed) {
                progressed = false
                for (pool in pools) {
                    if (balanced.size >= limit) break
                    while (pool.isNotEmpty() && uniqueKey(pool.first()) in seen) {
                        pool.removeFirst()
                    }
                    if (pool.isNotEmpty()) {
                        val next = pool.removeFirst()
                        seen.add(uniqueKey(next))
                        balanced.add(next)
                        progressed = true
                    }
                }
            }
            balanced
        }
        val usedNeighbor = targetLevel != null && picked.any { candidate ->
            QuestionDifficultyClassifier.classify(candidate.question, candidate.lesson) != targetLevel
        }
        PracticeDraw(picked.shuffled(), usedNeighborLevel = usedNeighbor)
    }

    /**
     * Loads flashcards for a review session, preferring cards rated HARD,
     * then never rated, then GOOD. EASY cards only fill leftover slots.
     */
    suspend fun loadPracticeCards(
        subjects: List<SubjectItem>,
        limit: Int = 20,
    ): List<PracticeCard> = coroutineScope {
        val ratings = progress.value.cardRatings
        val lessons = subjects.flatMap { subject ->
            subject.lessons.filter { it.hasFlashcards }.map { subject to it }
        }.shuffled().take(14)
        val cards = lessons.map { (subject, lesson) ->
            async {
                container.studyRepository.loadFlashcards(lesson)
                    .map { PracticeCard(subject, lesson, it) }
            }
        }.awaitAll().flatten().distinctBy { it.card.id }
        fun priority(card: PracticeCard): Int = when (ratings[card.card.id]) {
            CardRating.HARD -> 0
            null -> 1
            CardRating.GOOD -> 2
            CardRating.EASY -> 3
        }
        cards.shuffled().sortedBy { priority(it) }.take(limit)
    }

    suspend fun loadExamIndex(): ExamIndex? = container.studyRepository.loadExamIndex()

    suspend fun loadExamQuestions(file: String): List<ExamQuestion> =
        container.studyRepository.loadExamQuestions(file)

    suspend fun loadExamEssay(file: String): ExamEssay? =
        container.studyRepository.loadExamEssay(file)

    fun examImageUrls(path: String): Pair<String, String?> =
        container.studyRepository.examImageUrls(path)

    fun completeEnglishNode(nodeId: String) {
        viewModelScope.launch { container.progressStore.completeEnglishNode(nodeId) }
    }

    fun recordEnglishSelfScores(scores: Map<String, Int>) {
        viewModelScope.launch { container.progressStore.recordEnglishSelfScores(scores) }
    }

    fun recordEnglishAnswer(wordId: String, correct: Boolean) {
        viewModelScope.launch { container.progressStore.recordEnglishAnswer(wordId, correct) }
    }

    fun recordEnglishReview(
        wordId: String,
        writingCorrect: Boolean?,
        speakingCorrect: Boolean?,
    ) {
        viewModelScope.launch {
            container.progressStore.recordEnglishReview(
                wordId, writingCorrect, speakingCorrect,
            )
        }
    }

    fun recordEnglishPodcastReport(
        report: com.mss.mimesis.data.model.EnglishPodcastReport,
    ) {
        viewModelScope.launch { container.progressStore.recordEnglishPodcastReport(report) }
    }

    fun recordEnglishDictationReport(
        report: com.mss.mimesis.data.model.EnglishDictationReport,
        wrongWordIds: List<String>,
    ) {
        viewModelScope.launch {
            container.progressStore.recordEnglishDictationReport(report, wrongWordIds)
        }
    }

    fun recordEnglishExamResult(
        result: com.mss.mimesis.data.model.EnglishExamResult,
        passed: Boolean,
    ) {
        viewModelScope.launch {
            container.progressStore.recordEnglishExamResult(result, passed)
        }
    }

    fun recordEnglishPlacement(level: Int, score: Int) {
        viewModelScope.launch { container.progressStore.recordEnglishPlacement(level, score) }
    }

    fun recordSimulado(record: SimuladoRecord) {
        viewModelScope.launch { container.progressStore.recordSimulado(record) }
    }

    // ---- Weekly routines ----

    fun saveRoutine(plan: com.mss.mimesis.data.model.RoutinePlan) {
        viewModelScope.launch { container.progressStore.saveRoutine(plan) }
    }

    fun deleteRoutine(routineId: String) {
        viewModelScope.launch { container.progressStore.deleteRoutine(routineId) }
    }

    fun recordRoutineDayGoal(
        dayKey: String,
        goal: com.mss.mimesis.data.model.RoutineDayGoal,
    ) {
        viewModelScope.launch {
            container.progressStore.recordRoutineDayGoal(dayKey, goal)
        }
    }

    /** Weekly study goal in days (1-7), edited on the Progress tab. */
    fun setWeeklyGoalDays(days: Int) {
        viewModelScope.launch { container.progressStore.setWeeklyGoalDays(days) }
    }

    fun recordCardRating(subjectId: String, lessonId: String, cardId: String, rating: CardRating) {
        viewModelScope.launch {
            container.progressStore.recordFlashcardRating(subjectId, lessonId, cardId, rating)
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

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch {
            container.progressStore.setThemeMode(mode)
        }
    }

    /** A-/A+ inside lessons; persisted (and synced) with the progress. */
    fun adjustFontScale(delta: Float) {
        viewModelScope.launch {
            container.progressStore.setFontScale(progress.value.fontScale + delta)
        }
    }

    fun toggleDarkLightTheme(currentlyDark: Boolean) {
        setThemeMode(if (currentlyDark) ThemeMode.LIGHT else ThemeMode.DARK_AMOLED)
    }

    fun setReceiveBetaUpdates(enabled: Boolean) {
        viewModelScope.launch {
            container.progressStore.setReceiveBetaUpdates(enabled)
            container.updateManager.checkForUpdates(includeBeta = enabled)
        }
    }

    fun checkForAppUpdates() {
        viewModelScope.launch {
            container.updateManager.checkForUpdates(
                includeBeta = progress.value.receiveBetaUpdates,
            )
        }
    }

    fun downloadUpdate(info: UpdateInfo, activityContext: Context) {
        viewModelScope.launch {
            val result = container.updateManager.downloadAndPrepareApk(info)
            result.onSuccess { apkFile ->
                container.updateManager.launchApkInstaller(activityContext, apkFile)
            }
        }
    }

    fun installDownloadedApk(activityContext: Context, apkFile: File) {
        container.updateManager.launchApkInstaller(activityContext, apkFile)
    }

    fun syncNow() {
        viewModelScope.launch {
            syncAndNotifyNewLessons()
        }
        viewModelScope.launch {
            container.studyRepository.loadEnemTopicWeights(force = true)
        }
    }

    /** Loads ENEM topic weights once (cached in the repository afterwards). */
    fun loadEnemTopicWeights() {
        viewModelScope.launch {
            container.studyRepository.loadEnemTopicWeights()
        }
    }

    fun syncIfStale(minIntervalMs: Long = 60_000L) {
        if (!initialSyncAttempted) return
        val now = System.currentTimeMillis()
        if (lastRemoteSyncAtMillis != 0L && now - lastRemoteSyncAtMillis < minIntervalMs) return
        viewModelScope.launch {
            syncAndNotifyNewLessons()
        }
    }

    fun dismissNewLessonsNotification() {
        _newLessonsNotification.value = null
    }

    fun markLessonSeen(lessonId: String) {
        viewModelScope.launch {
            container.progressStore.markLessonSeen(lessonId)
        }
    }

    fun clearAllUnreadNewLessons() {
        viewModelScope.launch {
            container.progressStore.clearAllUnreadNewLessons()
        }
    }

    private suspend fun syncAndNotifyNewLessons() {
        val result = container.studyRepository.syncManifest()
        result.onSuccess { syncedManifest ->
            lastRemoteSyncAtMillis = System.currentTimeMillis()
            val currentProgress = container.progressStore.progress.value
            val detection = NewLessonsDetector.detect(
                manifest = syncedManifest,
                previouslySeenIds = currentProgress.seenLessonIds,
                initialized = currentProgress.seenLessonIdsInitialized,
            )
            if (detection.allKnownLessonIds.isNotEmpty() &&
                (!currentProgress.seenLessonIdsInitialized || detection.notification != null)
            ) {
                container.progressStore.markSeenLessons(
                    allKnownLessonIds = detection.allKnownLessonIds,
                    newUnreadLessonIds = detection.newlyDetectedLessonIds,
                )
            }
            detection.notification?.let { note ->
                _newLessonsNotification.value = note
            }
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


data class PracticeQuestion(
    val subject: SubjectItem,
    val lesson: LessonItem,
    val question: QuestionItem,
)

/** Result of a simulado draw; [usedNeighborLevel] flags level completion. */
data class PracticeDraw(
    val questions: List<PracticeQuestion>,
    val usedNeighborLevel: Boolean,
)

data class PracticeCard(
    val subject: SubjectItem,
    val lesson: LessonItem,
    val card: FlashcardItem,
)
