package com.mss.mimesis.ui.navigation

import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.FitnessCenter
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.SaveableStateHolder
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mss.mimesis.AppContainer
import com.mss.mimesis.data.model.LessonTab
import com.mss.mimesis.ui.components.GlassNavDestination
import com.mss.mimesis.ui.components.NewLessonsBanner
import com.mss.mimesis.ui.components.SoftGlassBottomBar
import com.mss.mimesis.ui.components.recordBackdrop
import com.mss.mimesis.ui.screens.HomeScreen
import com.mss.mimesis.ui.screens.HubScreen
import com.mss.mimesis.ui.screens.LessonHubScreen
import com.mss.mimesis.ui.screens.OfflineScreen
import com.mss.mimesis.ui.screens.OnboardingScreen
import com.mss.mimesis.ui.screens.PracticeScreen
import com.mss.mimesis.ui.screens.ProfileScreen
import com.mss.mimesis.ui.screens.ProgressScreen
import com.mss.mimesis.ui.screens.ReviewScreen
import com.mss.mimesis.ui.screens.RoutineScreen
import com.mss.mimesis.ui.screens.SettingsScreen
import com.mss.mimesis.ui.screens.SubjectDetailScreen
import com.mss.mimesis.ui.screens.TrackScreen
import com.mss.mimesis.ui.screens.auth.AuthScreen
import com.mss.mimesis.ui.screens.english.EnglishBandScreen
import com.mss.mimesis.ui.screens.english.EnglishChallengeScreen
import com.mss.mimesis.ui.screens.english.EnglishDictationScreen
import com.mss.mimesis.ui.screens.english.EnglishExamScreen
import com.mss.mimesis.ui.screens.english.EnglishHomeScreen
import com.mss.mimesis.ui.screens.english.EnglishLessonScreen
import com.mss.mimesis.ui.screens.english.EnglishLevelMapScreen
import com.mss.mimesis.ui.screens.english.EnglishMinigameScreen
import com.mss.mimesis.ui.screens.english.EnglishPlacementScreen
import com.mss.mimesis.ui.screens.english.EnglishPodcastScreen
import com.mss.mimesis.ui.screens.english.EnglishReviewScreen
import com.mss.mimesis.ui.screens.english.EnglishRoutineScreen
import com.mss.mimesis.ui.screens.english.EnglishSceneChallengeScreen
import com.mss.mimesis.ui.screens.english.EnglishVideoScreen
import com.mss.mimesis.ui.viewmodel.LessonViewModel
import com.mss.mimesis.ui.viewmodel.MainViewModel
import kotlinx.coroutines.launch

private object Routes {
    const val HOME = "home"
    const val ONBOARDING = "onboarding"
    const val AUTH = "auth"
    const val PERSONALIZE = "personalize"
    const val SETTINGS = "settings"
    const val ENGLISH_PLACEMENT = "english/placement"
    const val ENGLISH_NODE = "english/node/{levelNumber}/{nodeId}"
    const val LESSON = "lesson/{subjectId}/{lessonId}?tab={tab}"

    fun englishNode(levelNumber: Int, nodeId: String) =
        "english/node/$levelNumber/${Uri.encode(nodeId)}"

    fun lesson(subjectId: String, lessonId: String, tab: LessonTab? = null): String {
        val tabParam = tab?.name.orEmpty()
        return "lesson/${Uri.encode(subjectId)}/${Uri.encode(lessonId)}?tab=$tabParam"
    }
}

private val TopLevelDestinations = listOf(
    GlassNavDestination("Início", Icons.Rounded.Home),
    GlassNavDestination("Praticar", Icons.Rounded.FitnessCenter),
    GlassNavDestination("Progresso", Icons.Rounded.BarChart),
    GlassNavDestination("Perfil", Icons.Rounded.Person),
)

@Composable
fun MentorIaNavHost(
    container: AppContainer,
    mainViewModel: MainViewModel,
    isDarkTheme: Boolean,
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    // The floating glass bar belongs exclusively to the 4-tab pager shell;
    // full-screen destinations (lessons, English trail nodes, auth, settings,
    // onboarding/personalization) occupy the full viewport above it.
    val showGlassBar = currentRoute == Routes.HOME
    val newLessonsNotification by mainViewModel.newLessonsNotification.collectAsState()
    val lifecycleOwner = LocalLifecycleOwner.current
    val backdropLayer = rememberGraphicsLayer()

    // Onboarding only for a fresh install with no progress at all; existing
    // students are never forced into it (they can redo it from Profile).
    val startDestination = remember {
        val initial = mainViewModel.progress.value
        if (!initial.onboardingCompleted &&
            initial.lessons.isEmpty() &&
            initial.lastLessonId == null
        ) {
            Routes.ONBOARDING
        } else {
            Routes.HOME
        }
    }

    val pagerState = rememberPagerState(initialPage = 0) { TopLevelDestinations.size }
    val coroutineScope = rememberCoroutineScope()
    val tabStateHolder = rememberSaveableStateHolder()

    // Each tab with nested screens owns an independent back stack inside the
    // HorizontalPager. This guarantees horizontal swipe gestures work on every
    // screen inside Início/Praticar/Progresso and eliminates duplicate restore
    // animations when swiping between Início and Praticar.
    var inicioStack by remember { mutableStateOf(TabBackStack.root<InicioPage>(InicioPage.Hub)) }
    var practiceStack by remember { mutableStateOf(TabBackStack.root<PracticePage>(PracticePage.Home)) }
    var progressStack by remember { mutableStateOf(TabBackStack.root<ProgressPage>(ProgressPage.Home)) }

    fun pushInicio(page: InicioPage) {
        inicioStack = inicioStack.push(page)
    }

    fun popInicio() {
        val (next, removed) = inicioStack.pop()
        inicioStack = next
        if (removed != null) tabStateHolder.removeState("inicio_${removed.id}")
    }

    fun pushPractice(page: PracticePage) {
        practiceStack = practiceStack.push(page)
    }

    fun popPractice() {
        val (next, removed) = practiceStack.pop()
        practiceStack = next
        if (removed != null) tabStateHolder.removeState("practice_${removed.id}")
    }

    fun pushProgress(page: ProgressPage) {
        progressStack = progressStack.push(page)
    }

    fun popProgress() {
        val (next, removed) = progressStack.pop()
        progressStack = next
        if (removed != null) tabStateHolder.removeState("progress_${removed.id}")
    }

    // Refresh catalog whenever the user returns to the app after time away.
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                mainViewModel.syncIfStale()
                coroutineScope.launch {
                    runCatching { container.authRepository.syncProgress() }
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .recordBackdrop(backdropLayer),
        ) {
            NavHost(
                navController = navController,
                startDestination = startDestination,
                modifier = Modifier.fillMaxSize(),
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Start,
                        animationSpec = tween(280, easing = FastOutSlowInEasing),
                    ) + fadeIn(tween(220))
                },
                exitTransition = {
                    slideOutOfContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Start,
                        animationSpec = tween(280, easing = FastOutSlowInEasing),
                        targetOffset = { it / 3 },
                    ) + fadeOut(tween(180))
                },
                popEnterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.End,
                        animationSpec = tween(280, easing = FastOutSlowInEasing),
                        initialOffset = { it / 3 },
                    ) + fadeIn(tween(220))
                },
                popExitTransition = {
                    slideOutOfContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.End,
                        animationSpec = tween(280, easing = FastOutSlowInEasing),
                    ) + fadeOut(tween(180))
                },
            ) {
                composable(route = Routes.ONBOARDING) {
                    OnboardingScreen(
                        viewModel = mainViewModel,
                        onFinish = {
                            navController.navigate(Routes.HOME) {
                                popUpTo(Routes.ONBOARDING) { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        modifier = Modifier.statusBarsPadding(),
                    )
                }

                composable(route = Routes.AUTH) {
                    AuthScreen(
                        auth = container.authRepository,
                        onDone = { navController.popBackStack() },
                        modifier = Modifier.statusBarsPadding(),
                    )
                }

                composable(route = Routes.HOME) {
                    val backAction = resolveTabBackAction(
                        currentPage = pagerState.currentPage,
                        inicioCanPop = inicioStack.canPop,
                        practiceCanPop = practiceStack.canPop,
                        progressCanPop = progressStack.canPop,
                    )
                    // Registered before HorizontalPager so active inner handlers
                    // (e.g. PracticeScreen's Flashcard/Simulado mode) take priority
                    // when their page is active, while this handles every tab stack
                    // pop and cross-tab return to Início cleanly.
                    BackHandler(enabled = backAction != TabBackAction.EXIT_APP) {
                        when (backAction) {
                            TabBackAction.POP_INICIO -> popInicio()
                            TabBackAction.POP_PRACTICE -> popPractice()
                            TabBackAction.POP_PROGRESS -> popProgress()
                            TabBackAction.SCROLL_TO_INICIO -> coroutineScope.launch {
                                pagerState.animateScrollToPage(0)
                            }
                            TabBackAction.EXIT_APP -> Unit
                        }
                    }

                    HorizontalPager(
                        state = pagerState,
                        beyondViewportPageCount = TopLevelDestinations.size - 1,
                        modifier = Modifier.fillMaxSize(),
                    ) { page ->
                        when (page) {
                            0 -> TabStackHost(
                                stack = inicioStack,
                                stateHolder = tabStateHolder,
                                keyPrefix = "inicio",
                            ) { inicioPage ->
                                when (inicioPage) {
                                    InicioPage.Hub -> HubScreen(
                                        viewModel = mainViewModel,
                                        onOpenPath = { pathId ->
                                            if (pathId == "ingles") {
                                                pushInicio(InicioPage.EnglishHome)
                                            } else {
                                                pushInicio(InicioPage.Track(pathId))
                                            }
                                        },
                                        onOpenSubject = { subjectId ->
                                            pushInicio(InicioPage.Subject(subjectId))
                                        },
                                        onOpenLesson = { subjectId, lessonId ->
                                            navController.navigate(Routes.lesson(subjectId, lessonId))
                                        },
                                        onPersonalize = {
                                            navController.navigate(Routes.PERSONALIZE)
                                        },
                                        onOpenProgress = {
                                            coroutineScope.launch {
                                                pagerState.animateScrollToPage(2)
                                            }
                                        },
                                        onOpenRoutine = {
                                            pushInicio(InicioPage.Routine)
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                    is InicioPage.Track -> TrackScreen(
                                        pathId = inicioPage.pathId,
                                        viewModel = mainViewModel,
                                        onBack = { popInicio() },
                                        onOpenSubject = { subjectId ->
                                            pushInicio(InicioPage.Subject(subjectId))
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                    is InicioPage.Subject -> SubjectDetailScreen(
                                        subjectId = inicioPage.subjectId,
                                        viewModel = mainViewModel,
                                        onBack = { popInicio() },
                                        onOpenLesson = { sId, lId ->
                                            navController.navigate(Routes.lesson(sId, lId))
                                        },
                                    )
                                    InicioPage.EnglishHome -> EnglishHomeScreen(
                                        viewModel = mainViewModel,
                                        onBack = { popInicio() },
                                        onOpenBand = { bandId ->
                                            pushInicio(InicioPage.EnglishBand(bandId))
                                        },
                                        onOpenNode = { levelNumber, nodeId ->
                                            navController.navigate(
                                                Routes.englishNode(levelNumber, nodeId),
                                            )
                                        },
                                        onOpenPlacement = {
                                            navController.navigate(Routes.ENGLISH_PLACEMENT)
                                        },
                                        onOpenReview = {
                                            pushInicio(InicioPage.EnglishReview)
                                        },
                                        onOpenRoutine = {
                                            pushInicio(InicioPage.EnglishRoutine)
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                    is InicioPage.EnglishBand -> EnglishBandScreen(
                                        bandId = inicioPage.bandId,
                                        viewModel = mainViewModel,
                                        onBack = { popInicio() },
                                        onOpenLevel = { levelNumber ->
                                            pushInicio(InicioPage.EnglishLevel(levelNumber))
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                    is InicioPage.EnglishLevel -> EnglishLevelMapScreen(
                                        levelNumber = inicioPage.levelNumber,
                                        viewModel = mainViewModel,
                                        onBack = { popInicio() },
                                        onOpenNode = { number, nodeId ->
                                            navController.navigate(
                                                Routes.englishNode(number, nodeId),
                                            )
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                    InicioPage.EnglishReview -> EnglishReviewScreen(
                                        viewModel = mainViewModel,
                                        onBack = { popInicio() },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                    InicioPage.EnglishRoutine -> EnglishRoutineScreen(
                                        viewModel = mainViewModel,
                                        onBack = { popInicio() },
                                        onOpenNode = { number, nodeId ->
                                            navController.navigate(
                                                Routes.englishNode(number, nodeId),
                                            )
                                        },
                                        onOpenReview = {
                                            pushInicio(InicioPage.EnglishReview)
                                        },
                                        onOpenTrail = {
                                            pushInicio(InicioPage.EnglishHome)
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                    InicioPage.Routine -> RoutineScreen(
                                        viewModel = mainViewModel,
                                        onBack = { popInicio() },
                                        onOpenLesson = { subjectId, lessonId ->
                                            navController.navigate(
                                                Routes.lesson(subjectId, lessonId),
                                            )
                                        },
                                        onOpenReview = {
                                            pushPractice(PracticePage.Review)
                                            coroutineScope.launch {
                                                pagerState.animateScrollToPage(1)
                                            }
                                        },
                                        onOpenPractice = {
                                            coroutineScope.launch {
                                                pagerState.animateScrollToPage(1)
                                            }
                                        },
                                        onOpenEnglishRoutine = {
                                            pushInicio(InicioPage.EnglishRoutine)
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                }
                            }
                            1 -> TabStackHost(
                                stack = practiceStack,
                                stateHolder = tabStateHolder,
                                keyPrefix = "practice",
                            ) { practicePage ->
                                when (practicePage) {
                                    PracticePage.Home -> PracticeScreen(
                                        viewModel = mainViewModel,
                                        onOpenReview = { pushPractice(PracticePage.Review) },
                                        onOpenOffline = { pushPractice(PracticePage.Offline) },
                                        onOpenAllSubjects = {
                                            pushPractice(PracticePage.AllSubjects)
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                        isActiveTab = pagerState.currentPage == 1,
                                    )
                                    PracticePage.AllSubjects -> HomeScreen(
                                        viewModel = mainViewModel,
                                        isDarkTheme = isDarkTheme,
                                        onOpenSubject = { subjectId ->
                                            pushPractice(PracticePage.Subject(subjectId))
                                        },
                                        onOpenLesson = { subjectId, lessonId ->
                                            navController.navigate(Routes.lesson(subjectId, lessonId))
                                        },
                                        onOpenSettings = {
                                            navController.navigate(Routes.SETTINGS)
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                    is PracticePage.Subject -> SubjectDetailScreen(
                                        subjectId = practicePage.subjectId,
                                        viewModel = mainViewModel,
                                        onBack = { popPractice() },
                                        onOpenLesson = { sId, lId ->
                                            navController.navigate(Routes.lesson(sId, lId))
                                        },
                                    )
                                    PracticePage.Review -> ReviewScreen(
                                        viewModel = mainViewModel,
                                        onOpenLessonWithTab = { subjectId, lessonId, tab ->
                                            navController.navigate(
                                                Routes.lesson(subjectId, lessonId, tab),
                                            )
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                    PracticePage.Offline -> OfflineScreen(
                                        viewModel = mainViewModel,
                                        onOpenLesson = { subjectId, lessonId ->
                                            navController.navigate(Routes.lesson(subjectId, lessonId))
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                }
                            }
                            2 -> TabStackHost(
                                stack = progressStack,
                                stateHolder = tabStateHolder,
                                keyPrefix = "progress",
                            ) { progressPage ->
                                when (progressPage) {
                                    ProgressPage.Home -> ProgressScreen(
                                        viewModel = mainViewModel,
                                        onOpenReview = { pushProgress(ProgressPage.Review) },
                                        onOpenOffline = { pushProgress(ProgressPage.Offline) },
                                        onOpenRoutine = {
                                            pushInicio(InicioPage.Routine)
                                            coroutineScope.launch {
                                                pagerState.animateScrollToPage(0)
                                            }
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                    ProgressPage.Review -> ReviewScreen(
                                        viewModel = mainViewModel,
                                        onOpenLessonWithTab = { subjectId, lessonId, tab ->
                                            navController.navigate(
                                                Routes.lesson(subjectId, lessonId, tab),
                                            )
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                    ProgressPage.Offline -> OfflineScreen(
                                        viewModel = mainViewModel,
                                        onOpenLesson = { subjectId, lessonId ->
                                            navController.navigate(Routes.lesson(subjectId, lessonId))
                                        },
                                        modifier = Modifier.statusBarsPadding(),
                                    )
                                }
                            }
                            3 -> ProfileScreen(
                                viewModel = mainViewModel,
                                auth = container.authRepository,
                                onOpenAuth = {
                                    navController.navigate(Routes.AUTH)
                                },
                                onRedoOnboarding = {
                                    navController.navigate(Routes.PERSONALIZE)
                                },
                                modifier = Modifier.statusBarsPadding(),
                            )
                        }
                    }
                }

                composable(route = Routes.PERSONALIZE) {
                    OnboardingScreen(
                        viewModel = mainViewModel,
                        onFinish = { navController.popBackStack() },
                        modifier = Modifier.statusBarsPadding(),
                        personalize = true,
                    )
                }

                composable(route = Routes.ENGLISH_PLACEMENT) {
                    EnglishPlacementScreen(
                        viewModel = mainViewModel,
                        onBack = { navController.popBackStack() },
                        modifier = Modifier.statusBarsPadding(),
                    )
                }

                composable(
                    route = Routes.ENGLISH_NODE,
                    arguments = listOf(
                        navArgument("levelNumber") { type = NavType.IntType },
                        navArgument("nodeId") { type = NavType.StringType },
                    ),
                ) { entry ->
                    val levelNumber = entry.arguments?.getInt("levelNumber") ?: 0
                    val nodeId = Uri.decode(entry.arguments?.getString("nodeId").orEmpty())
                    when {
                        Regex("-m\\d+$").containsMatchIn(nodeId) -> EnglishMinigameScreen(
                            levelNumber = levelNumber,
                            nodeId = nodeId,
                            viewModel = mainViewModel,
                            onBack = { navController.popBackStack() },
                            modifier = Modifier.statusBarsPadding(),
                        )
                        (nodeId.endsWith("-escrita") || Regex("-e\\d+$").containsMatchIn(nodeId)) -> EnglishDictationScreen(
                            levelNumber = levelNumber,
                            nodeId = nodeId,
                            viewModel = mainViewModel,
                            onBack = { navController.popBackStack() },
                            modifier = Modifier.statusBarsPadding(),
                        )
                        (nodeId.endsWith("-escuta") || Regex("-p\\d+$").containsMatchIn(nodeId)) -> EnglishPodcastScreen(
                            levelNumber = levelNumber,
                            nodeId = nodeId,
                            viewModel = mainViewModel,
                            onBack = { navController.popBackStack() },
                            modifier = Modifier.statusBarsPadding(),
                        )
                        nodeId.endsWith("-cenas") -> EnglishSceneChallengeScreen(
                            levelNumber = levelNumber,
                            nodeId = nodeId,
                            viewModel = mainViewModel,
                            onBack = { navController.popBackStack() },
                            modifier = Modifier.statusBarsPadding(),
                        )
                        Regex("-v\\d+$").containsMatchIn(nodeId) -> EnglishVideoScreen(
                            levelNumber = levelNumber,
                            nodeId = nodeId,
                            viewModel = mainViewModel,
                            onBack = { navController.popBackStack() },
                            modifier = Modifier.statusBarsPadding(),
                        )
                        Regex("-x\\d+$").containsMatchIn(nodeId) -> EnglishExamScreen(
                            levelNumber = levelNumber,
                            nodeId = nodeId,
                            viewModel = mainViewModel,
                            onBack = { navController.popBackStack() },
                            modifier = Modifier.statusBarsPadding(),
                        )
                        Regex("-d\\d+$").containsMatchIn(nodeId) -> EnglishChallengeScreen(
                            levelNumber = levelNumber,
                            nodeId = nodeId,
                            viewModel = mainViewModel,
                            onBack = { navController.popBackStack() },
                            modifier = Modifier.statusBarsPadding(),
                        )
                        else -> EnglishLessonScreen(
                            levelNumber = levelNumber,
                            lessonId = nodeId,
                            viewModel = mainViewModel,
                            onBack = { navController.popBackStack() },
                            modifier = Modifier.statusBarsPadding(),
                        )
                    }
                }

                composable(route = Routes.SETTINGS) {
                    SettingsScreen(
                        viewModel = mainViewModel,
                        onBack = { navController.popBackStack() },
                    )
                }

                composable(
                    route = Routes.LESSON,
                    arguments = listOf(
                        navArgument("subjectId") { type = NavType.StringType },
                        navArgument("lessonId") { type = NavType.StringType },
                        navArgument("tab") {
                            type = NavType.StringType
                            defaultValue = ""
                        },
                    ),
                ) { entry ->
                    val subjectId = Uri.decode(entry.arguments?.getString("subjectId").orEmpty())
                    val lessonId = Uri.decode(entry.arguments?.getString("lessonId").orEmpty())
                    val tabArg = entry.arguments?.getString("tab").orEmpty()
                    val initialTab = LessonTab.entries.firstOrNull { it.name == tabArg }

                    val lessonViewModel: LessonViewModel = viewModel(
                        key = "lesson_${subjectId}_${lessonId}_$tabArg",
                        factory = LessonViewModel.provideFactory(
                            container = container,
                            subjectId = subjectId,
                            lessonId = lessonId,
                            initialTab = initialTab,
                        ),
                    )
                    LessonHubScreen(
                        viewModel = lessonViewModel,
                        onBack = { navController.popBackStack() },
                        onOpenLesson = { sId, lId ->
                            navController.navigate(Routes.lesson(sId, lId))
                        },
                    )
                }
            }
        }

        if (showGlassBar) {
            SoftGlassBottomBar(
                destinations = TopLevelDestinations,
                selectedIndex = pagerState.currentPage,
                onSelect = { pageIndex ->
                    if (pageIndex != pagerState.currentPage) {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(pageIndex)
                        }
                    } else {
                        // Re-selecting Praticar or Progresso returns from sub-screens
                        // that lack a top back arrow. Início preserves its active stack.
                        when (pageIndex) {
                            1 -> {
                                val (next, removed) = practiceStack.popToRoot()
                                practiceStack = next
                                removed.forEach { tabStateHolder.removeState("practice_${it.id}") }
                            }
                            2 -> {
                                val (next, removed) = progressStack.popToRoot()
                                progressStack = next
                                removed.forEach { tabStateHolder.removeState("progress_${it.id}") }
                            }
                        }
                    }
                },
                backdropLayer = backdropLayer,
                modifier = Modifier.align(Alignment.BottomCenter),
            )
        }

        NewLessonsBanner(
            notification = newLessonsNotification,
            onOpen = { note ->
                mainViewModel.dismissNewLessonsNotification()
                val subjectId = note.firstSubjectId
                if (!subjectId.isNullOrBlank()) {
                    if (currentRoute != Routes.HOME) {
                        navController.popBackStack(Routes.HOME, inclusive = false)
                    }
                    pushInicio(InicioPage.Subject(subjectId))
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(0)
                    }
                }
            },
            onDismiss = { mainViewModel.dismissNewLessonsNotification() },
            modifier = Modifier.align(Alignment.TopCenter),
        )
    }
}

@Composable
private fun <T> TabStackHost(
    stack: TabBackStack<T>,
    stateHolder: SaveableStateHolder,
    keyPrefix: String,
    content: @Composable (T) -> Unit,
) {
    AnimatedContent(
        targetState = stack.current,
        modifier = Modifier.fillMaxSize(),
        transitionSpec = {
            if (targetState.id >= initialState.id) {
                ContentTransform(
                    targetContentEnter = slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Start,
                        animationSpec = tween(280, easing = FastOutSlowInEasing),
                    ) + fadeIn(tween(220)),
                    initialContentExit = slideOutOfContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Start,
                        animationSpec = tween(280, easing = FastOutSlowInEasing),
                        targetOffset = { it / 3 },
                    ) + fadeOut(tween(180)),
                    targetContentZIndex = targetState.id.toFloat(),
                    sizeTransform = SizeTransform(clip = false),
                )
            } else {
                ContentTransform(
                    targetContentEnter = slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.End,
                        animationSpec = tween(280, easing = FastOutSlowInEasing),
                        initialOffset = { it / 3 },
                    ) + fadeIn(tween(220)),
                    initialContentExit = slideOutOfContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.End,
                        animationSpec = tween(280, easing = FastOutSlowInEasing),
                    ) + fadeOut(tween(180)),
                    targetContentZIndex = targetState.id.toFloat(),
                    sizeTransform = SizeTransform(clip = false),
                )
            }
        },
        contentKey = { it.id },
        label = "${keyPrefix}TabStack",
    ) { entry ->
        stateHolder.SaveableStateProvider(key = "${keyPrefix}_${entry.id}") {
            content(entry.page)
        }
    }
}
