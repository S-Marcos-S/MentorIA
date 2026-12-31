package com.mss.mimesis.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.mss.mimesis.R
import com.mss.mimesis.data.update.UpdateInfo
import com.mss.mimesis.data.update.UpdateUiState
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import java.io.File
import kotlin.math.roundToInt

/**
 * Floating update window (approved Stitch design, light/dark + mandatory
 * variant). Shows itself over any screen when [state] carries a newer
 * version the user has not just postponed; the mandatory variant has no
 * close button, no "Depois" and cannot be dismissed by back/outside tap.
 *
 * Manual-check feedback (Checking/UpToDate/check errors) stays in
 * Settings/Profile and never opens this window.
 */
@Composable
fun UpdatePromptHost(
    state: UpdateUiState,
    canShowPrompt: (UpdateInfo) -> Boolean,
    onDismissPrompt: (UpdateInfo) -> Unit,
    onUpdateNow: (UpdateInfo) -> Unit,
    onInstallNow: (File) -> Unit,
) {
    val info = when (state) {
        is UpdateUiState.Available -> state.info
        is UpdateUiState.Downloading -> state.info
        is UpdateUiState.ReadyToInstall -> state.info
        is UpdateUiState.Error -> state.info
        else -> null
    } ?: return

    // Hides the window for the rest of this session after "Depois"/X, even
    // before the persisted snooze is re-read; a newer version reopens it.
    var hiddenForVersion by rememberSaveable { mutableStateOf<String?>(null) }
    val inProgress = state is UpdateUiState.Downloading || state is UpdateUiState.ReadyToInstall
    val visible = info.isMandatory ||
        (hiddenForVersion != info.versionName && (inProgress || canShowPrompt(info)))
    if (!visible) return

    val dismiss = {
        hiddenForVersion = info.versionName
        onDismissPrompt(info)
    }

    Dialog(
        onDismissRequest = { if (!info.isMandatory) dismiss() },
        properties = DialogProperties(
            dismissOnBackPress = !info.isMandatory,
            dismissOnClickOutside = !info.isMandatory,
            usePlatformDefaultWidth = false,
        ),
    ) {
        UpdatePromptCard(
            state = state,
            info = info,
            onDismiss = dismiss,
            onUpdateNow = { onUpdateNow(info) },
            onInstallNow = {
                (state as? UpdateUiState.ReadyToInstall)?.let { onInstallNow(it.apkFile) }
            },
        )
    }
}

@Composable
private fun UpdatePromptCard(
    state: UpdateUiState,
    info: UpdateInfo,
    onDismiss: () -> Unit,
    onUpdateNow: () -> Unit,
    onInstallNow: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val extended = MentorIaThemeDefaults.extended
    val downloading = state as? UpdateUiState.Downloading
    val ready = state is UpdateUiState.ReadyToInstall
    val error = state as? UpdateUiState.Error

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = extended.cardBackground,
            border = if (extended.isPureBlackDark) {
                BorderStroke(1.dp, extended.cardBorder)
            } else {
                null
            },
            shadowElevation = 12.dp,
        ) {
            Box {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .padding(top = 32.dp, bottom = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    // Real Origami app icon, same vectors as the launcher.
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(RoundedCornerShape(16.dp)),
                    ) {
                        Image(
                            painter = painterResource(R.drawable.ic_launcher_background),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                        )
                        Image(
                            painter = painterResource(R.drawable.ic_launcher_foreground),
                            contentDescription = "Mimesis",
                            modifier = Modifier.fillMaxSize(),
                        )
                    }
                    Spacer(Modifier.height(20.dp))
                    Text(
                        text = if (info.isMandatory) {
                            "Atualização necessária"
                        } else {
                            "Nova atualização disponível"
                        },
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = colors.onSurface,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(Modifier.height(10.dp))
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(colors.surfaceContainerHigh)
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                    ) {
                        Text(
                            text = "Versão ${info.versionName}",
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.onSurfaceVariant,
                        )
                    }
                    if (info.isMandatory) {
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = "Atualize para continuar usando o Mimesis.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                    }
                    Spacer(Modifier.height(24.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 220.dp)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 4.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        info.highlights.forEach { highlight ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = colors.primary,
                                    modifier = Modifier.size(20.dp),
                                )
                                Spacer(Modifier.size(12.dp))
                                Text(
                                    text = highlight,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium,
                                    color = colors.onSurface,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                    if (downloading != null) {
                        Spacer(Modifier.height(20.dp))
                        LinearProgressIndicator(
                            progress = { downloading.progress.coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(CircleShape),
                            color = colors.primary,
                            trackColor = colors.surfaceContainerHigh,
                            strokeCap = StrokeCap.Round,
                        )
                    }
                    if (error != null) {
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = error.message,
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.error,
                            textAlign = TextAlign.Center,
                        )
                    }
                    Spacer(Modifier.height(28.dp))
                    Button(
                        onClick = if (ready) onInstallNow else onUpdateNow,
                        enabled = downloading == null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colors.primary,
                            contentColor = colors.onPrimary,
                        ),
                    ) {
                        Text(
                            text = when {
                                downloading != null ->
                                    "Baixando… ${(downloading.progress * 100).roundToInt()}%"
                                ready -> "Instalar agora"
                                error != null -> "Tentar de novo"
                                else -> "Atualizar agora"
                            },
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                    if (!info.isMandatory) {
                        Spacer(Modifier.height(8.dp))
                        TextButton(
                            onClick = onDismiss,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(44.dp),
                            shape = CircleShape,
                        ) {
                            Text(
                                text = "Depois",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Medium,
                                color = colors.onSurfaceVariant,
                            )
                        }
                    }
                }
                if (!info.isMandatory) {
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                            .size(32.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Fechar",
                            tint = colors.onSurfaceVariant,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }
        }
    }
}
