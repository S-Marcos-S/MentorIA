package com.mentoria.app.ui.navigation

import android.net.Uri
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircleOutline
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mentoria.app.AppContainer
import com.mentoria.app.data.model.LessonTab
import com.mentoria.app.ui.components.NewLessonsBanner
import com.mentoria.app.ui.screens.HomeScreen
import com.mentoria.app.ui.screens.LessonHubScreen
import com.mentoria.app.ui.screens.OfflineScreen
import com.mentoria.app.ui.screens.ReviewScreen
import com.mentoria.app.ui.screens.SettingsScreen
import com.mentoria.app.ui.screens.SubjectDetailScreen
import com.mentoria.app.ui.theme.MentorIaThemeDefaults
import com.mentoria.app.ui.viewmodel.LessonViewModel
import com.mentoria.app.ui.viewmodel.MainViewModel

private object Routes {
    const val HOME = "home"
    const val REVIEW = "review"
    const val OFFLINE = "offline"
    const val SETTINGS = "settings"
    const val SUBJECT = "subject/{subjectId}"
    const val LESSON = "lesson/{subjectId}/{lessonId}?tab={tab}"

    fun subject(subjectId: String) = "subject/${Uri.encode(subjectId)}"
    fun lesson(subjectId: String, lessonId: String, tab: LessonTab? = null): String {
        val tabParam = tab?.name.orEmpty()
        return "lesson/${Uri.encode(subjectId)}/${Uri.encode(lessonId)}?tab=$tabParam"
    }
}

private data class BottomNavDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
)

private val TopLevelDestinations = listOf(
    BottomNavDestination(Routes.HOME, "Início", Icons.Rounded.Home),
    BottomNavDestination(Routes.REVIEW, "Revisar", Icons.Rounded.Style),
    BottomNavDestination(Routes.OFFLINE, "Offline", Icons.Rounded.CheckCircleOutline),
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
    val showBottomBar = currentRoute in setOf(Routes.HOME, Routes.REVIEW, Routes.OFFLINE)
    val newLessonsNotification by mainViewModel.newLessonsNotification.collectAsState()
    val lifecycleOwner = LocalLifecycleOwner.current

    // Refresh catalog whenever the user returns to the app after time away.
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                mainViewModel.syncIfStale()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (showBottomBar) {
                    MentorIaBottomBar(
                        currentRoute = currentRoute,
                        onSelect = { route ->
                            navController.navigate(route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                    )
                }
            },
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Routes.HOME,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = innerPadding.calculateBottomPadding()),
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Start,
                    animationSpec = tween(260, easing = FastOutSlowInEasing),
                    initialOffset = { it / 4 },
                ) + fadeIn(tween(220))
            },
            exitTransition = {
                scaleOut(targetScale = 0.97f, animationSpec = tween(220)) + fadeOut(tween(180))
            },
            popEnterTransition = {
                scaleIn(initialScale = 0.97f, animationSpec = tween(240)) + fadeIn(tween(220))
            },
            popExitTransition = {
                slideOutOfContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.End,
                    animationSpec = tween(240, easing = FastOutSlowInEasing),
                    targetOffset = { it / 4 },
                ) + fadeOut(tween(180))
            },
        ) {
            composable(
                route = Routes.HOME,
                enterTransition = { fadeIn(tween(180)) },
                exitTransition = { fadeOut(tween(150)) },
            ) {
                HomeScreen(
                    viewModel = mainViewModel,
                    isDarkTheme = isDarkTheme,
                    onOpenSubject = { subjectId ->
                        navController.navigate(Routes.subject(subjectId))
                    },
                    onOpenLesson = { subjectId, lessonId ->
                        navController.navigate(Routes.lesson(subjectId, lessonId))
                    },
                    onOpenSettings = {
                        navController.navigate(Routes.SETTINGS)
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
                route = Routes.REVIEW,
                enterTransition = { fadeIn(tween(180)) },
                exitTransition = { fadeOut(tween(150)) },
            ) {
                ReviewScreen(
                    viewModel = mainViewModel,
                    onOpenLessonWithTab = { subjectId, lessonId, tab ->
                        navController.navigate(Routes.lesson(subjectId, lessonId, tab))
                    },
                    modifier = Modifier.statusBarsPadding(),
                )
            }

            composable(
                route = Routes.OFFLINE,
                enterTransition = { fadeIn(tween(180)) },
                exitTransition = { fadeOut(tween(150)) },
            ) {
                OfflineScreen(
                    viewModel = mainViewModel,
                    onOpenLesson = { subjectId, lessonId ->
                        navController.navigate(Routes.lesson(subjectId, lessonId))
                    },
                    modifier = Modifier.statusBarsPadding(),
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
                        navController.navigate(Routes.lesson(sId, lId))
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
                        navController.navigate(Routes.lesson(sId, lId))
                    },
                )
            }
        }
    }

        NewLessonsBanner(
            notification = newLessonsNotification,
            onOpen = { note ->
                mainViewModel.dismissNewLessonsNotification()
                val subjectId = note.firstSubjectId
                if (!subjectId.isNullOrBlank()) {
                    navController.navigate(Routes.subject(subjectId))
                }
            },
            onDismiss = { mainViewModel.dismissNewLessonsNotification() },
            modifier = Modifier.align(Alignment.TopCenter),
        )
    }
}

@Composable
private fun MentorIaBottomBar(
    currentRoute: String?,
    onSelect: (String) -> Unit,
) {
    val extended = MentorIaThemeDefaults.extended
    val barBg = if (extended.isPureBlackDark) MaterialTheme.colorScheme.background else extended.cardBackground

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(barBg)
            .navigationBarsPadding(),
    ) {
        HorizontalDivider(thickness = 1.dp, color = extended.cardBorder)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            TopLevelDestinations.forEach { dest ->
                val selected = currentRoute == dest.route
                val tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                val pillBg = if (selected) MaterialTheme.colorScheme.primaryContainer else barBg

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 6.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(pillBg)
                        .clickable { onSelect(dest.route) }
                        .padding(vertical = 7.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        Icon(
                            imageVector = dest.icon,
                            contentDescription = dest.label,
                            tint = tint,
                            modifier = Modifier.size(21.dp),
                        )
                        Text(
                            text = dest.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = tint,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }
    }
}
