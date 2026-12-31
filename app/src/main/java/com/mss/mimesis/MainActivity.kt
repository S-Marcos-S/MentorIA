package com.mss.mimesis

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mss.mimesis.data.model.ThemeMode
import com.mss.mimesis.ui.components.UpdatePromptHost
import com.mss.mimesis.ui.navigation.MentorIaNavHost
import com.mss.mimesis.ui.theme.MentorIaTheme
import coil.ImageLoader
import coil.compose.LocalImageLoader
import coil.decode.SvgDecoder
import com.mss.mimesis.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.BLACK),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.BLACK),
        )

        val container = (application as MentorIaApplication).container

        setContent {
            val mainViewModel: MainViewModel = viewModel(
                factory = MainViewModel.provideFactory(container),
            )
            val progress by mainViewModel.progress.collectAsState()
            val updateState by mainViewModel.updateState.collectAsState()
            val activityContext = LocalContext.current
            val systemDark = isSystemInDarkTheme()
            val darkTheme = when (progress.themeMode) {
                ThemeMode.DARK_AMOLED -> true
                ThemeMode.LIGHT -> false
                ThemeMode.SYSTEM -> systemDark
            }

            LaunchedEffect(darkTheme) {
                if (darkTheme) {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.dark(AndroidColor.BLACK),
                        navigationBarStyle = SystemBarStyle.dark(AndroidColor.BLACK),
                    )
                } else {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.light(
                            AndroidColor.TRANSPARENT,
                            AndroidColor.TRANSPARENT,
                        ),
                        navigationBarStyle = SystemBarStyle.light(
                            AndroidColor.TRANSPARENT,
                            AndroidColor.TRANSPARENT,
                        ),
                    )
                }
            }

            // Lesson diagrams are SVG; Coil needs the SVG decoder or they
            // render blank.
            val imageLoader = remember {
                ImageLoader.Builder(this)
                    .components { add(SvgDecoder.Factory()) }
                    .build()
            }
            CompositionLocalProvider(LocalImageLoader provides imageLoader) {
            MentorIaTheme(darkTheme = darkTheme) {
                MentorIaNavHost(
                    container = container,
                    mainViewModel = mainViewModel,
                    isDarkTheme = darkTheme,
                )
                // Floating update window over any screen when the server
                // (GitHub Releases) has a newer version; "Depois" snoozes
                // that version, mandatory releases cannot be postponed.
                UpdatePromptHost(
                    state = updateState,
                    // Optional prompts wait until onboarding is done so a
                    // fresh install is not greeted by the window; mandatory
                    // ones always show.
                    canShowPrompt = { info ->
                        info.isMandatory ||
                            (progress.onboardingCompleted &&
                                container.updateManager.shouldShowPrompt(info))
                    },
                    onDismissPrompt = container.updateManager::dismissPrompt,
                    onUpdateNow = { info ->
                        mainViewModel.downloadUpdate(info, activityContext)
                    },
                    onInstallNow = { apkFile ->
                        mainViewModel.installDownloadedApk(activityContext, apkFile)
                    },
                )
            }
            }
        }
    }

    override fun onDestroy() {
        if (isFinishing) {
            (application as MentorIaApplication).container.audioController.stopAll()
        }
        super.onDestroy()
    }
}
