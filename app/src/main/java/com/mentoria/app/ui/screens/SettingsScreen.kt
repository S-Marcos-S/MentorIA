package com.mentoria.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.InstallMobile
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Sync
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mentoria.app.BuildConfig
import com.mentoria.app.data.model.ThemeMode
import com.mentoria.app.data.update.UpdateUiState
import com.mentoria.app.ui.components.EditorialCard
import com.mentoria.app.ui.components.SingleLinePill
import com.mentoria.app.ui.components.formatByteSize
import com.mentoria.app.ui.theme.MentorIaThemeDefaults
import com.mentoria.app.ui.viewmodel.MainViewModel

@Composable
fun SettingsScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit,
    embedded: Boolean = false,
) {
    val context = LocalContext.current
    val progress by viewModel.progress.collectAsState()
    val updateState by viewModel.updateState.collectAsState()
    val isSyncing by viewModel.isSyncing.collectAsState()
    val offlineIndex by viewModel.offlineIndex.collectAsState()
    val extended = MentorIaThemeDefaults.extended

    val totalOfflineBytes = offlineIndex.lessons.values.sumOf { it.bytes }
    val isBetaCurrent = BuildConfig.CONTENT_BRANCH == "test" || !BuildConfig.VERSION_NAME.endsWith(".0")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding(),
    ) {
        // Minimal top bar (hidden when embedded in the Profile tab)
        if (!embedded) Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Voltar",
                    tint = MaterialTheme.colorScheme.onBackground,
                )
            }
            Text(
                text = "Configurações",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                softWrap = false,
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 116.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Appearance section
            item(key = "appearance") {
                SectionLabel("Aparência")
                Spacer(modifier = Modifier.height(8.dp))
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            text = "Tema",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            softWrap = false,
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            SingleLinePill(
                                label = "AMOLED",
                                selected = progress.themeMode == ThemeMode.DARK_AMOLED,
                                onClick = { viewModel.setThemeMode(ThemeMode.DARK_AMOLED) },
                                modifier = Modifier.weight(1f),
                            )
                            SingleLinePill(
                                label = "Claro",
                                selected = progress.themeMode == ThemeMode.LIGHT,
                                onClick = { viewModel.setThemeMode(ThemeMode.LIGHT) },
                                modifier = Modifier.weight(1f),
                            )
                            SingleLinePill(
                                label = "Sistema",
                                selected = progress.themeMode == ThemeMode.SYSTEM,
                                onClick = { viewModel.setThemeMode(ThemeMode.SYSTEM) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }

            // App updates section (with Beta channel toggle)
            item(key = "updates") {
                SectionLabel("Atualizações")
                Spacer(modifier = Modifier.height(8.dp))
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Versão atual",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    softWrap = false,
                                )
                                Text(
                                    text = "v${BuildConfig.VERSION_NAME}" + if (isBetaCurrent) " · Beta" else "",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    maxLines = 1,
                                    softWrap = false,
                                )
                            }

                            SingleLinePill(
                                label = if (updateState is UpdateUiState.Checking) "Buscando..." else "Verificar",
                                selected = false,
                                icon = Icons.Rounded.Refresh,
                                onClick = { viewModel.checkForAppUpdates() },
                            )
                        }

                        HorizontalDivider(thickness = 1.dp, color = extended.cardBorder)

                        // Beta channel switch
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(end = 12.dp),
                            ) {
                                Text(
                                    text = "Receber atualizações beta",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = "Testar novidades antes da versão estável",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            Switch(
                                checked = progress.receiveBetaUpdates,
                                onCheckedChange = { enabled -> viewModel.setReceiveBetaUpdates(enabled) },
                                colors = SwitchDefaults.colors(
                                    checkedTrackColor = MaterialTheme.colorScheme.primary,
                                    checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                                ),
                            )
                        }

                        // Dynamic update status card
                        AnimatedVisibility(visible = updateState !is UpdateUiState.Idle) {
                            when (val state = updateState) {
                                is UpdateUiState.Checking -> {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    ) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(16.dp),
                                            strokeWidth = 2.dp,
                                            color = MaterialTheme.colorScheme.primary,
                                        )
                                        Text(
                                            text = "Verificando novas versões...",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                }

                                is UpdateUiState.UpToDate -> {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = null,
                                            tint = extended.success,
                                            modifier = Modifier.size(18.dp),
                                        )
                                        Text(
                                            text = "Aplicativo atualizado.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = extended.success,
                                        )
                                    }
                                }

                                is UpdateUiState.Available -> {
                                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        HorizontalDivider(thickness = 1.dp, color = extended.cardBorder)
                                        val label = if (state.info.isBeta) {
                                            "Nova versão beta · v${state.info.versionName}"
                                        } else {
                                            "Nova versão · v${state.info.versionName}"
                                        }
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                            maxLines = 1,
                                            softWrap = false,
                                        )
                                        Text(
                                            text = state.info.changelog,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                        SingleLinePill(
                                            label = "Baixar atualização (${formatByteSize(state.info.apkSizeBytes)})",
                                            selected = true,
                                            icon = Icons.Rounded.Download,
                                            onClick = { viewModel.downloadUpdate(state.info, context) },
                                        )
                                    }
                                }

                                is UpdateUiState.Downloading -> {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text(
                                            text = "Baixando v${state.info.versionName} (${(state.progress * 100).toInt()}%)",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.primary,
                                            maxLines = 1,
                                            softWrap = false,
                                        )
                                        LinearProgressIndicator(
                                            progress = { state.progress },
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(5.dp)
                                                .clip(CircleShape),
                                            color = MaterialTheme.colorScheme.primary,
                                            trackColor = extended.cardBorder,
                                            strokeCap = StrokeCap.Round,
                                        )
                                    }
                                }

                                is UpdateUiState.ReadyToInstall -> {
                                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Text(
                                            text = "v${state.info.versionName} pronta para instalar.",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = extended.success,
                                        )
                                        SingleLinePill(
                                            label = "Instalar agora",
                                            selected = true,
                                            icon = Icons.Rounded.InstallMobile,
                                            onClick = { viewModel.installDownloadedApk(context, state.apkFile) },
                                        )
                                    }
                                }

                                is UpdateUiState.Error -> {
                                    Text(
                                        text = state.message,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = extended.danger,
                                    )
                                }

                                UpdateUiState.Idle -> Unit
                            }
                        }
                    }
                }
            }

            // Content & Offline section
            item(key = "content") {
                SectionLabel("Conteúdo")
                Spacer(modifier = Modifier.height(8.dp))
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Catálogo GitHub",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                softWrap = false,
                            )
                            Text(
                                text = "${offlineIndex.lessons.size} aulas offline · ${formatByteSize(totalOfflineBytes)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        SingleLinePill(
                            label = if (isSyncing) "Sincronizando" else "Sincronizar",
                            selected = false,
                            icon = Icons.Rounded.Sync,
                            onClick = { viewModel.syncNow() },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
        softWrap = false,
    )
}
