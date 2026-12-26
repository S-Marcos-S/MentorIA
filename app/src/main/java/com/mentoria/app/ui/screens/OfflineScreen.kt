package com.mentoria.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mentoria.app.ui.components.EditorialCard
import com.mentoria.app.ui.components.SingleLinePill
import com.mentoria.app.ui.components.formatByteSize
import com.mentoria.app.ui.theme.MentorIaThemeDefaults
import com.mentoria.app.ui.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfflineScreen(
    viewModel: MainViewModel,
    onOpenLesson: (subjectId: String, lessonId: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val offlineIndex by viewModel.offlineIndex.collectAsState()
    val isSyncing by viewModel.isSyncing.collectAsState()
    val pullToRefreshState = rememberPullToRefreshState()
    val extended = MentorIaThemeDefaults.extended

    val downloadedItems = remember(manifest, offlineIndex) {
        offlineIndex.lessons.values
            .sortedByDescending { it.downloadedAtMillis }
            .mapNotNull { record ->
                val subject = manifest.subjects.firstOrNull { it.id == record.subjectId }
                val lesson = subject?.lessons?.firstOrNull { it.id == record.lessonId }
                if (subject != null && lesson != null) Triple(subject, lesson, record) else null
            }
    }

    val totalBytes = remember(offlineIndex) {
        offlineIndex.lessons.values.sumOf { it.bytes }
    }

    PullToRefreshBox(
        isRefreshing = isSyncing,
        onRefresh = { viewModel.syncNow() },
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        state = pullToRefreshState,
        indicator = {
            PullToRefreshDefaults.Indicator(
                state = pullToRefreshState,
                isRefreshing = isSyncing,
                modifier = Modifier.align(Alignment.TopCenter),
                containerColor = extended.cardBackground,
                color = MaterialTheme.colorScheme.primary,
            )
        },
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 116.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
        item(key = "hdr") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column {
                    Text(
                        text = "Offline",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        softWrap = false,
                    )
                    Text(
                        text = "${downloadedItems.size} aulas · ${formatByteSize(totalBytes)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        softWrap = false,
                    )
                }

                if (downloadedItems.isNotEmpty()) {
                    SingleLinePill(
                        label = "Limpar",
                        selected = false,
                        icon = Icons.Rounded.DeleteOutline,
                        onClick = { viewModel.clearAllDownloads() },
                    )
                }
            }
        }

        if (downloadedItems.isEmpty()) {
            item(key = "empty") {
                Spacer(modifier = Modifier.height(20.dp))
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CloudOff,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(34.dp),
                        )
                        Text(
                            text = "Nenhuma aula baixada",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                        )
                        Text(
                            text = "Abra qualquer aula e toque em Baixar para estudar sem internet.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        } else {
            items(downloadedItems, key = { it.second.id }) { (subject, lesson, record) ->
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onOpenLesson(subject.id, lesson.id) },
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 8.dp, top = 14.dp, bottom = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = extended.success,
                            modifier = Modifier.size(20.dp),
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = lesson.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = "${subject.name} · ${formatByteSize(record.bytes)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        IconButton(onClick = { viewModel.removeOfflineLesson(lesson.id) }) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteOutline,
                                contentDescription = "Remover download",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }
    }
}
}
