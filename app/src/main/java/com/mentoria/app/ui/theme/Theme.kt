package com.mentoria.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Pure 100% black AMOLED dark palette inspired by MentorIA Stitch designs.
private val AmoledBlack = Color(0xFF000000)
private val AmoledCard = Color(0xFF0A0A0C)
private val AmoledSurfaceHigh = Color(0xFF121216)
private val AmoledBorder = Color(0xFF1F1F26)
private val AmoledTextPrimary = Color(0xFFF5F5F7)
private val AmoledTextMuted = Color(0xFF8E8E98)
// Brand blue accent, shared by both themes (lighter step on black for contrast).
private val AmoledBlue = Color(0xFF6EA8FF)
private val AmoledBlueContainer = Color(0xFF12294D)
private val AmoledTeal = Color(0xFF2DD4BF)

// Editorial minimalist light palette: grayish-white background so the white
// cards and options stand out from it instead of blending into the same tone.
private val PaperBackground = Color(0xFFE9ECF1)
private val PaperCard = Color(0xFFFFFFFF)
private val PaperSurfaceHigh = Color(0xFFDEE3EA)
private val PaperBorder = Color(0xFFD2D8E2)
private val PaperInk = Color(0xFF111318)
private val PaperMuted = Color(0xFF5B6472)
private val EditorialBlue = Color(0xFF2563EB)
private val EditorialBlueContainer = Color(0xFFDCE7FD)
private val EditorialTeal = Color(0xFF0F766E)

@Immutable
data class MentorIaExtendedColors(
    val cardBackground: Color,
    val cardBorder: Color,
    val subtleSurface: Color,
    val success: Color,
    val successContainer: Color,
    val danger: Color,
    val dangerContainer: Color,
    val warning: Color,
    val tealAccent: Color,
    val isPureBlackDark: Boolean,
)

private val DarkExtendedColors = MentorIaExtendedColors(
    cardBackground = AmoledCard,
    cardBorder = AmoledBorder,
    subtleSurface = AmoledSurfaceHigh,
    success = Color(0xFF22C55E),
    successContainer = Color(0xFF092214),
    danger = Color(0xFFEF4444),
    dangerContainer = Color(0xFF2B0B0D),
    warning = Color(0xFFF59E0B),
    tealAccent = AmoledTeal,
    isPureBlackDark = true,
)

private val LightExtendedColors = MentorIaExtendedColors(
    cardBackground = PaperCard,
    cardBorder = PaperBorder,
    subtleSurface = PaperSurfaceHigh,
    success = Color(0xFF16A34A),
    successContainer = Color(0xFFDCFCE7),
    danger = Color(0xFFDC2626),
    dangerContainer = Color(0xFFFEE2E2),
    warning = Color(0xFFD97706),
    tealAccent = EditorialTeal,
    isPureBlackDark = false,
)

val LocalMentorIaColors = staticCompositionLocalOf { DarkExtendedColors }

private val PureBlackDarkColorScheme = darkColorScheme(
    primary = AmoledBlue,
    onPrimary = Color(0xFF06142E),
    primaryContainer = AmoledBlueContainer,
    onPrimaryContainer = Color(0xFFCFE1FF),
    secondary = AmoledTeal,
    onSecondary = AmoledBlack,
    background = AmoledBlack,
    onBackground = AmoledTextPrimary,
    surface = AmoledBlack,
    onSurface = AmoledTextPrimary,
    surfaceVariant = AmoledSurfaceHigh,
    onSurfaceVariant = AmoledTextMuted,
    surfaceContainer = AmoledCard,
    surfaceContainerLow = AmoledBlack,
    surfaceContainerHigh = AmoledSurfaceHigh,
    outline = AmoledBorder,
    outlineVariant = Color(0xFF16161C),
    error = Color(0xFFEF4444),
    onError = Color.White,
)

private val EditorialLightColorScheme = lightColorScheme(
    primary = EditorialBlue,
    onPrimary = Color.White,
    primaryContainer = EditorialBlueContainer,
    onPrimaryContainer = Color(0xFF173A8A),
    secondary = EditorialTeal,
    onSecondary = Color.White,
    background = PaperBackground,
    onBackground = PaperInk,
    surface = PaperBackground,
    onSurface = PaperInk,
    surfaceVariant = PaperSurfaceHigh,
    onSurfaceVariant = PaperMuted,
    surfaceContainer = PaperCard,
    surfaceContainerLow = PaperBackground,
    surfaceContainerHigh = PaperSurfaceHigh,
    outline = PaperBorder,
    outlineVariant = Color(0xFFDDE3EC),
    error = Color(0xFFDC2626),
    onError = Color.White,
)

object MentorIaThemeDefaults {
    val extended: MentorIaExtendedColors
        @Composable
        get() = LocalMentorIaColors.current
}

@Composable
fun MentorIaTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) PureBlackDarkColorScheme else EditorialLightColorScheme
    val extended = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalMentorIaColors provides extended) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = MentorIaTypography,
            content = content,
        )
    }
}
