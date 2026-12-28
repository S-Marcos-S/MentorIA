package com.mss.mimesis.ui.navigation

import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContentTransitionScope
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
import androidx.compose.material.icons.rounded.FitnessCenter
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.mss.mimesis.ui.components.NewLessonsBanner
import com.mss.mimesis.ui.components.GlassNavDestination
import com.mss.mimesis.ui.components.SoftGlassBottomBar
import com.mss.mimesis.ui.components.recordBackdrop
import com.mss.mimesis.ui.screens.HomeScreen
import com.mss.mimesis.ui.screens.HubScreen
import com.mss.mimesis.ui.screens.OnboardingScreen
import com.mss.mimesis.ui.screens.PracticeScreen
import com.mss.mimesis.ui.screens.ProfileScreen
import com.mss.mimesis.ui.screens.ProgressScreen
import com.mss.mimesis.ui.screens.TrackScreen
import com.mss.mimesis.ui.screens.LessonHubScreen
import com.mss.mimesis.ui.screens.OfflineScreen
import com.mss.mimesis.ui.screens.ReviewScreen
import com.mss.mimesis.ui.screens.SettingsScreen
import com.mss.mimesis.ui.screens.auth.AuthScreen
import com.mss.mimesis.ui.screens.SubjectDetailScreen
import com.mss.mimesis.ui.screens.english.EnglishBandScreen
import com.mss.mimesis.ui.screens.english.EnglishChallengeScreen
import com.mss.mimesis.ui.screens.english.EnglishDictationScreen
import com.mss.mimesis.ui.screens.english.EnglishExamScreen
import com.mss.mimesis.ui.screens.english.EnglishReviewScreen
import com.mss.mimesis.ui.screens.english.EnglishVideoScreen
import com.mss.mimesis.ui.screens.english.EnglishHomeScreen
import com.mss.mimesis.ui.screens.english.EnglishLessonScreen
import com.mss.mimesis.ui.screens.english.EnglishLevelMapScreen
import com.mss.mimesis.ui.screens.english.EnglishMinigameScreen
import com.mss.mimesis.ui.screens.english.EnglishPlacementScreen
import com.mss.mimesis.ui.screens.english.EnglishPodcastScreen
import com.mss.mimesis.ui.viewmodel.LessonViewModel
import com.mss.mimesis.ui.viewmodel.MainViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private object Routes {
    const val HOME = "home"
    const val ONBOARDING = "onboarding"
    const val AUTH = "auth"
    const val PERSONALIZE = "personalize"
    const val TRACK = "track/{pathId}"
    const val REVIEW = "review"
    const val OFFLINE = "offline"
    const val SETTINGS = "settings"
    const val ALL_SUBJECTS = "all_subjects"

    fun track(pathId: String) = "track/${Uri.encode(pathId)}"
    const val ENGLISH_HOME = "english"
    const val ENGLISH_PLACEMENT = "english/placement"
    const val ENGLISH_REVIEW = "english/review"
    const val ENGLISH_BAND = "english/band/{bandId}"
    const val ENGLISH_LEVEL = "english/level/{levelNumber}"
    const val ENGLISH_NODE = "english/node/{levelNumber}/{nodeId}"

    fun englishBand(bandId: String) = "english/band/${Uri.encode(bandId)}"
    fun englishLevel(levelNumber: Int) = "english/level/$levelNumber"
    fun englishNode(levelNumber: Int, nodeId: String) =
        "english/node/$levelNumber/${Uri.encode(nodeId)}"
    const val SUBJECT = "subject/{subjectId}"
    const val LESSON = "lesson/{subjectId}/{lessonId}?tab={tab}"

    fun subject(subjectId: String) = "subject/${Uri.encode(subjectId)}"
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
    val showGlassBar = currentRoute == Routes.HOME ||
        currentRoute == Routes.TRACK ||
        currentRoute == Routes.SUBJECT ||
        currentRoute == Routes.ENGLISH_HOME ||
        currentRoute == Routes.ENGLISH_BAND ||
        currentRoute == Routes.ENGLISH_LEVEL ||
        // Inside an English trail block (lesson, video, minigame,
        // dictation, exam, challenge) the bottom menu hides so the
        // content gets the full screen; it returns on the trail/home.
        currentRoute == Routes.ENGLISH_REVIEW ||
        currentRoute == Routes.REVIEW ||
        currentRoute == Routes.OFFLINE ||
        currentRoute == Routes.ALL_SUBJECTS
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

    val pagerState = rememberPagerState(initialPage = 0) { 4 }
    val coroutineScope = rememberCoroutineScope()

    // True while an Aulas stack (track/subject/lesson/English screen) is
    // saved after leaving it for another tab. Every way back to Início --
    // bottom-bar button, sideways swipe across the pager, or the system
    // back gesture -- must restore that exact page, never the generic hub.
    var aulasStackSaved by remember { mutableStateOf(false) }

    // Restoring the saved Aulas stack is a navigate() call, but for the
    // student it is going BACK to the leftmost Início tab: the restored
    // internal screen must slide in from the left (same direction as the
    // pager returning to page 0), never from the right like a forward
    // navigation. This flag flips the transition direction for that one
    // restore; it clears itself after the animation.
    var returningToInicio by remember { mutableStateOf(false) }

    // Leaving the Aulas stack for another bottom tab is also a navigate()
    // call (to HOME, saving the stack), but the sideways motion there is
    // owned by the pager animating to the tapped page. Sliding HOME in
    // from the right on top of that made the whole move look reversed, so
    // this one transition is fade-only and the pager sets the direction.
    var leavingAulasToTab by remember { mutableStateOf(false) }

    // Every ordinary forward navigation (Início -> internal screen, or
    // deeper) resets both special-direction flags BEFORE navigating, so a
    // restore/tab-leave flag can never leak into the next screen and flip
    // its entry side. Forward always enters from the right (Start).
    fun navigateForward(route: String) {
        returningToInicio = false
        leavingAulasToTab = false
        navController.navigate(route)
    }

    fun restoreAulasStack() {
        if (!aulasStackSaved) return
        aulasStackSaved = false
        leavingAulasToTab = false
        returningToInicio = true
        navController.navigate(Routes.HOME) {
            launchSingleTop = true
            restoreState = true
        }
        coroutineScope.launch {
            delay(400)
            returningToInicio = false
        }
    }

    // Sideways swipe across the pager landing on Início restores the
    // preserved Aulas page, exactly like tapping the Início button.
    // Only on a real page transition into 0, so leaving the stack for
    // another tab (pager still momentarily on page 0) never bounces back.
    var previousPagerPage by remember { mutableStateOf(0) }
    LaunchedEffect(pagerState.currentPage, currentRoute) {
        val page = pagerState.currentPage
        if (currentRoute == Routes.HOME && page == 0 && previousPagerPage != 0) {
            restoreAulasStack()
        }
        previousPagerPage = page
    }

    // On any tab other than Início, the back gesture returns to the
    // preserved Aulas page when one is saved, otherwise to Início.
    BackHandler(enabled = currentRoute == Routes.HOME && pagerState.currentPage != 0) {
        if (aulasStackSaved) {
            coroutineScope.launch {
                pagerState.scrollToPage(0)
            }
            restoreAulasStack()
        } else {
            coroutineScope.launch {
                pagerState.animateScrollToPage(0)
            }
        }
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
                    if (leavingAulasToTab) {
                        // Tab leave: the pager owns the sideways motion.
                        fadeIn(tween(220))
                    } else if (returningToInicio) {
                        // Back to Início: the preserved internal screen
                        // enters from the left, matching the pager
                        // returning to page 0.
                        slideIntoContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.End,
                            animationSpec = tween(280, easing = FastOutSlowInEasing),
                        ) + fadeIn(tween(220))
                    } else {
                        slideIntoContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Start,
                            animationSpec = tween(280, easing = FastOutSlowInEasing),
                        ) + fadeIn(tween(220))
                    }
                },
                exitTransition = {
                    if (leavingAulasToTab) {
                        fadeOut(tween(180))
                    } else if (returningToInicio) {
                        slideOutOfContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.End,
                            animationSpec = tween(280, easing = FastOutSlowInEasing),
                            targetOffset = { it / 3 },
                        ) + fadeOut(tween(180))
                    } else {
                        slideOutOfContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Start,
                            animationSpec = tween(280, easing = FastOutSlowInEasing),
                            targetOffset = { it / 3 },
                        ) + fadeOut(tween(180))
                    }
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

                composable(
                    route = Routes.HOME,
                ) {
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.fillMaxSize(),
                    ) { page ->
                        when (page) {
                            0 -> HubScreen(
                                viewModel = mainViewModel,
                                onOpenPath = { pathId ->
                                    if (pathId == "ingles") {
                                        navigateForward(Routes.ENGLISH_HOME)
                                    } else {
                                        navigateForward(Routes.track(pathId))
                                    }
                                },
                                onOpenLesson = { subjectId, lessonId ->
                                    navigateForward(Routes.lesson(subjectId, lessonId))
                                },
                                onPersonalize = {
                                    navigateForward(Routes.PERSONALIZE)
                                },
                                modifier = Modifier.statusBarsPadding(),
                            )
                            1 -> PracticeScreen(
                                viewModel = mainViewModel,
                                onOpenReview = { navigateForward(Routes.REVIEW) },
                                onOpenOffline = { navigateForward(Routes.OFFLINE) },
                                onOpenAllSubjects = {
                                    navigateForward(Routes.ALL_SUBJECTS)
                                },
                                modifier = Modifier.statusBarsPadding(),
                            )
                            2 -> ProgressScreen(
                                viewModel = mainViewModel,
                                onOpenReview = { navigateForward(Routes.REVIEW) },
                                onOpenOffline = { navigateForward(Routes.OFFLINE) },
                                modifier = Modifier.statusBarsPadding(),
                            )
                            3 -> ProfileScreen(
                                viewModel = mainViewModel,
                                auth = container.authRepository,
                                onOpenAuth = {
                                    navigateForward(Routes.AUTH)
                                },
                                onRedoOnboarding = {
                                    navigateForward(Routes.PERSONALIZE)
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

                composable(
                    route = Routes.TRACK,
                    arguments = listOf(navArgument("pathId") { type = NavType.StringType }),
                ) { entry ->
                    val pathId = Uri.decode(entry.arguments?.getString("pathId").orEmpty())
                    TrackScreen(
                        pathId = pathId,
                        viewModel = mainViewModel,
                        onBack = { navController.popBackStack() },
                        onOpenSubject = { subjectId ->
                            navigateForward(Routes.subject(subjectId))
                        },
                        modifier = Modifier.statusBarsPadding(),
                    )
                }

                composable(route = Routes.ENGLISH_HOME) {
                    EnglishHomeScreen(
                        viewModel = mainViewModel,
                        onBack = { navController.popBackStack() },
                        onOpenBand = { bandId ->
                            navigateForward(Routes.englishBand(bandId))
                        },
                        onOpenNode = { levelNumber, nodeId ->
                            navigateForward(Routes.englishNode(levelNumber, nodeId))
                        },
                        onOpenPlacement = {
                            navigateForward(Routes.ENGLISH_PLACEMENT)
                        },
                        onOpenReview = {
                            navigateForward(Routes.ENGLISH_REVIEW)
                        },
                        modifier = Modifier.statusBarsPadding(),
                    )
                }

                composable(route = Routes.ENGLISH_REVIEW) {
                    EnglishReviewScreen(
                        viewModel = mainViewModel,
                        onBack = { navController.popBackStack() },
                        modifier = Modifier.statusBarsPadding(),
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
                    route = Routes.ENGLISH_BAND,
                    arguments = listOf(navArgument("bandId") { type = NavType.StringType }),
                ) { entry ->
                    val bandId = Uri.decode(entry.arguments?.getString("bandId").orEmpty())
                    EnglishBandScreen(
                        bandId = bandId,
                        viewModel = mainViewModel,
                        onBack = { navController.popBackStack() },
                        onOpenLevel = { levelNumber ->
                            navigateForward(Routes.englishLevel(levelNumber))
                        },
                        modifier = Modifier.statusBarsPadding(),
                    )
                }

                composable(
                    route = Routes.ENGLISH_LEVEL,
                    arguments = listOf(
                        navArgument("levelNumber") { type = NavType.IntType },
                    ),
                ) { entry ->
                    val levelNumber = entry.arguments?.getInt("levelNumber") ?: 0
                    EnglishLevelMapScreen(
                        levelNumber = levelNumber,
                        viewModel = mainViewModel,
                        onBack = { navController.popBackStack() },
                        onOpenNode = { number, nodeId ->
                            navigateForward(Routes.englishNode(number, nodeId))
                        },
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

                composable(route = Routes.REVIEW) {
                    ReviewScreen(
                        viewModel = mainViewModel,
                        onOpenLessonWithTab = { subjectId, lessonId, tab ->
                            navigateForward(Routes.lesson(subjectId, lessonId, tab))
                        },
                        modifier = Modifier.statusBarsPadding(),
                    )
                }

                composable(route = Routes.OFFLINE) {
                    OfflineScreen(
                        viewModel = mainViewModel,
                        onOpenLesson = { subjectId, lessonId ->
                            navigateForward(Routes.lesson(subjectId, lessonId))
                        },
                        modifier = Modifier.statusBarsPadding(),
                    )
                }

                composable(route = Routes.ALL_SUBJECTS) {
                    HomeScreen(
                        viewModel = mainViewModel,
                        isDarkTheme = isDarkTheme,
                        onOpenSubject = { subjectId ->
                            navigateForward(Routes.subject(subjectId))
                        },
                        onOpenLesson = { subjectId, lessonId ->
                            navigateForward(Routes.lesson(subjectId, lessonId))
                        },
                        onOpenSettings = {
                            navigateForward(Routes.SETTINGS)
                        },
                        modifier = Modifier.statusBarsPadding(),
                    )
                }

                composable(route = Routes.SETTINGS) {
                    SettingsScreen(
                        viewModel = mainViewModel,
                        onBack = { navController.popBackStack() },
                    )
                }

                composable(
                    route = Routes.SUBJECT,
                    arguments = listOf(navArgument("subjectId") { type = NavType.StringType }),
                ) { entry ->
                    val subjectId = Uri.decode(entry.arguments?.getString("subjectId").orEmpty())
                    SubjectDetailScreen(
                        subjectId = subjectId,
                        viewModel = mainViewModel,
                        onBack = { navController.popBackStack() },
                        onOpenLesson = { sId, lId ->
                            navigateForward(Routes.lesson(sId, lId))
                        },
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
                            navigateForward(Routes.lesson(sId, lId))
                        },
                    )
                }
            }
        }

        if (showGlassBar) {
            SoftGlassBottomBar(
                destinations = TopLevelDestinations,
                selectedIndex = when (currentRoute) {
                    Routes.TRACK, Routes.SUBJECT, Routes.ENGLISH_HOME,
                    Routes.ENGLISH_BAND, Routes.ENGLISH_LEVEL,
                    Routes.ENGLISH_NODE, Routes.ENGLISH_REVIEW -> 0
                    Routes.REVIEW, Routes.OFFLINE -> 2
                    Routes.ALL_SUBJECTS -> 1
                    else -> pagerState.currentPage
                },
                onSelect = { pageIndex ->
                    // Preserve the Início/Aulas stack exactly as left:
                    // leaving for another tab saves it, tapping Início
                    // restores it (same screen, same scroll position).
                    if (pageIndex == 0) {
                        if (currentRoute == Routes.HOME) {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(0)
                            }
                            restoreAulasStack()
                        }
                        // Already inside the Aulas stack: stay where you are.
                    } else {
                        if (currentRoute != Routes.HOME) {
                            aulasStackSaved = true
                            returningToInicio = false
                            leavingAulasToTab = true
                            navController.navigate(Routes.HOME) {
                                popUpTo(Routes.HOME) { saveState = true }
                                launchSingleTop = true
                            }
                        }
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(pageIndex)
                            delay(400)
                            leavingAulasToTab = false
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
                    navigateForward(Routes.subject(subjectId))
                }
            },
            onDismiss = { mainViewModel.dismissNewLessonsNotification() },
            modifier = Modifier.align(Alignment.TopCenter),
        )
    }
}
