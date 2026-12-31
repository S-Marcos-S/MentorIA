package com.mss.mimesis.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.mss.mimesis.data.model.DownloadState
import com.mss.mimesis.data.model.LessonTab
import com.mss.mimesis.ui.components.EditorialCard
import com.mss.mimesis.ui.components.OfflineActionPill
import com.mss.mimesis.ui.components.SingleLinePill
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.viewmodel.LessonViewModel
import kotlinx.coroutines.delay

@Composable
fun LessonHubScreen(
    viewModel: LessonViewModel,
    onBack: () -> Unit,
    onOpenLesson: (subjectId: String, lessonId: String) -> Unit = { _, _ -> },
) {
    val uiState by viewModel.uiState.collectAsState()
    val audioState by viewModel.audioState.collectAsState()
    val downloadStates by viewModel.downloadStates.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val extended = MentorIaThemeDefaults.extended

    val lessonId = uiState.bundle?.lesson?.id
    val downloadState = lessonId?.let { downloadStates[it] } ?: DownloadState.NotDownloaded

    // Study-time tracking for the Progress frequency: while a loaded lesson
    // is in the foreground, credit 30s ticks to today's activity. Leaving
    // the lesson or backgrounding the app stops the clock, so idle time is
    // never counted.
    val lifecycleOwner = LocalLifecycleOwner.current
    val lessonLoaded = uiState.bundle != null
    LaunchedEffect(lifecycleOwner, lessonLoaded) {
        if (!lessonLoaded) return@LaunchedEffect
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            while (true) {
                delay(30_000L)
                viewModel.recordStudyTime(30L)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding(),
    ) {
        // Minimal editorial top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 8.dp, end = 16.dp, top = 8.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Voltar",
                    tint = MaterialTheme.colorScheme.onBackground,
                )
            }
            Text(
                text = uiState.subjectName.ifBlank { "Aula" },
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            if (uiState.bundle != null) {
                val manuallyCompleted =
                    lessonId?.let { progress.lessons[it]?.manuallyCompleted } == true
                SingleLinePill(
                    label = if (manuallyCompleted) "Concluída" else "Concluir",
                    selected = manuallyCompleted,
                    icon = if (manuallyCompleted) {
                        Icons.Rounded.CheckCircle
                    } else {
                        Icons.Rounded.RadioButtonUnchecked
                    },
                    onClick = { viewModel.setLessonCompleted(!manuallyCompleted) },
                    paddingValues = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                )
                OfflineActionPill(
                    state = downloadState,
                    onDownload = { viewModel.downloadCurrentLesson() },
                    onRemove = { viewModel.removeCurrentDownload() },
                )
            }
        }

        // Single-line horizontal 5-mode pill switcher (never wraps text)
        if (!uiState.isLoading && uiState.bundle != null) {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(uiState.availableTabs, key = { it.name }) { tab ->
                    SingleLinePill(
                        label = tab.label,
                        selected = uiState.activeTab == tab,
                        icon = tabIcon(tab),
                        onClick = { viewModel.selectTab(tab) },
                    )
                }
            }
            HorizontalDivider(thickness = 1.dp, color = extended.cardBorder)
        }

        // Main content area
        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            }

            uiState.errorMessage != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    EditorialCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Text(
                                text = uiState.errorMessage ?: "Erro ao carregar aula.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            SingleLinePill(
                                label = "Tentar novamente",
                                selected = true,
                                onClick = { viewModel.loadLesson() },
                            )
                        }
                    }
                }
            }

            uiState.bundle != null -> {
                val bundle = uiState.bundle!!
                val lessonProgress = progress.lessons[bundle.lesson.id]

                AnimatedContent(
                    targetState = uiState.activeTab,
                    modifier = Modifier.weight(1f),
                    transitionSpec = {
                        val forward = targetState.ordinal >= initialState.ordinal
                        val enterOffset = if (forward) { w: Int -> w / 8 } else { w: Int -> -w / 8 }
                        val exitOffset = if (forward) { w: Int -> -w / 8 } else { w: Int -> w / 8 }
                        (slideInHorizontally(tween(220), enterOffset) + fadeIn(tween(200))) togetherWith
                            (slideOutHorizontally(tween(180), exitOffset) + fadeOut(tween(150)))
                    },
                    label = "lessonTabTransition",
                ) { activeTab ->
                    when (activeTab) {
                        LessonTab.TEXT -> LessonTextTab(
                            bundle = bundle,
                            lessonDisplayTitle = uiState.lessonDisplayTitle,
                            fontScale = progress.fontScale,
                            hasAudioTab = uiState.availableTabs.contains(LessonTab.AUDIO),
                            hasQuestionsTab = uiState.availableTabs.contains(LessonTab.QUESTIONS),
                            onAdjustFont = { viewModel.adjustFontScale(it) },
                            onGoAudio = { viewModel.selectTab(LessonTab.AUDIO) },
                            onGoQuestions = { viewModel.selectTab(LessonTab.QUESTIONS) },
                            onMarkRead = { viewModel.markTextCompleted() },
                            onOpenLesson = onOpenLesson,
                            onResolveConcept = { viewModel.resolveConcept(it) },
                            onHasConceptLesson = { viewModel.hasConceptEntry(it) },
                        )

                        LessonTab.AUDIO -> LessonAudioTab(
                            lessonTitle = uiState.lessonDisplayTitle.ifBlank { bundle.lesson.title },
                            audioState = audioState,
                            isOffline = bundle.isOffline,
                            onTogglePlay = { viewModel.toggleAudioPlayPause() },
                            onSeekBy = { viewModel.seekAudioBy(it) },
                            onSeekFraction = { viewModel.seekAudioToFraction(it) },
                            onCycleSpeed = { viewModel.cycleAudioSpeed() },
                            onSelectParagraph = { viewModel.jumpToAudioParagraph(it) },
                        )

                        LessonTab.VIDEOS -> LessonVideosTab(
                            subjectName = uiState.subjectName,
                            lessonTitle = uiState.lessonDisplayTitle.ifBlank { bundle.lesson.title },
                            videos = bundle.videos,
                            onStartVideoPlayback = { viewModel.pauseAudioIfPlaying() },
                        )

                        LessonTab.MIND_MAP -> LessonMindMapTab(
                            mindMap = bundle.mindMap,
                        )

                        LessonTab.FLASHCARDS -> LessonFlashcardsTab(
                            cards = bundle.flashcards,
                            currentIndex = uiState.currentCardIndex,
                            isFlipped = uiState.isCardFlipped,
                            onFlip = { viewModel.flipCard() },
                            onRate = { viewModel.rateCurrentCard(it) },
                            onPrevious = { viewModel.previousCard() },
                            onNext = { viewModel.nextCard() },
                        )

                        LessonTab.QUESTIONS -> LessonQuizTab(
                            questions = bundle.questions,
                            currentIndex = uiState.currentQuestionIndex,
                            answers = lessonProgress?.quizAnswers.orEmpty(),
                            onSelectAnswer = { qId, idx, correctIdx ->
                                viewModel.selectQuizAnswer(qId, idx, correctIdx)
                            },
                            onPrevious = { viewModel.previousQuestion() },
                            onNext = { viewModel.nextQuestion() },
                            onReset = { viewModel.resetQuiz() },
                        )
                    }
                }
            }
        }
    }
}

private fun tabIcon(tab: LessonTab): ImageVector = when (tab) {
    LessonTab.TEXT -> Icons.Rounded.Description
    LessonTab.AUDIO -> Icons.Rounded.Headphones
    LessonTab.VIDEOS -> Icons.Rounded.PlayCircle
    LessonTab.MIND_MAP -> Icons.Rounded.AccountTree
    LessonTab.FLASHCARDS -> Icons.Rounded.Style
    LessonTab.QUESTIONS -> Icons.Rounded.Quiz
}
