package com.mentoria.app

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentoria.app.data.model.ThemeMode
import com.mentoria.app.ui.navigation.MentorIaNavHost
import com.mentoria.app.ui.theme.MentorIaTheme
import com.mentoria.app.ui.viewmodel.MainViewModel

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

            MentorIaTheme(darkTheme = darkTheme) {
                MentorIaNavHost(
                    container = container,
                    mainViewModel = mainViewModel,
                    isDarkTheme = darkTheme,
                )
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
