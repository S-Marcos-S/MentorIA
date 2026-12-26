package com.mentoria.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.mentoria.app.data.model.LessonItem
import com.mentoria.app.data.model.SubjectItem
import com.mentoria.app.data.update.UpdateUiState
import com.mentoria.app.ui.components.EditorialCard
import com.mentoria.app.ui.components.NovaBadge
import com.mentoria.app.ui.components.SingleLinePill
import com.mentoria.app.ui.components.formatCompactCount
import com.mentoria.app.ui.components.parseHexColor
import com.mentoria.app.ui.theme.MentorIaThemeDefaults
import com.mentoria.app.ui.viewmodel.MainViewModel

// Subjects with a realistic cover photo bundled in assets/subjects/<id>.webp.
private val SubjectImageIds = setOf(
    "concursos-aulas-em-voz",
    "concursos-ibge-censo",
    "enem-biologia",
    "enem-filosofia",
    "enem-fisica",
    "enem-geografia",
    "enem-gramatica",
    "enem-historia-brasil",
    "enem-historia-geral",
    "enem-ingles",
    "enem-interpretacao-redacao",
    "enem-literatura",
    "enem-matematica",
    "enem-quimica",
    "enem-sociologia",
    "engenharia-de-software",
    "outros-acronyms",
    "outros-cyber-security",
    "outros-math",
    "outros-receitas",
    "outros-sql",
    "portugues-questoes",
    "vestibular-erros-de-simulados",
    "vestibular-fcmmg",
    "vestibular-vestibulares-tradicionais",
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    isDarkTheme: Boolean,
    onOpenSubject: (String) -> Unit,
    onOpenLesson: (subjectId: String, lessonId: String) -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val manifest by viewModel.manifest.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val isSearchVisible by viewModel.isSearchVisible.collectAsState()
    val offlineIndex by viewModel.offlineIndex.collectAsState()
    val progress by viewModel.progress.collectAsState()
    val updateState by viewModel.updateState.collectAsState()
    val isSyncing by viewModel.isSyncing.collectAsState()
    val pullToRefreshState = rememberPullToRefreshState()
    val extended = MentorIaThemeDefaults.extended
    val hasUpdateAvailable = updateState is UpdateUiState.Available || updateState is UpdateUiState.ReadyToInstall
    val unreadLessonIds = remember(progress.unreadNewLessonIds) {
        progress.unreadNewLessonIds.toSet()
    }

    val categories = remember(manifest.subjects) {
        val dynamic = manifest.subjects.map { it.category }.distinct()
        listOf("Todas") + dynamic + listOf("Offline")
    }

    val continuePair: Pair<SubjectItem, LessonItem>? = remember(manifest, progress.lastLessonId) {
        val lastId = progress.lastLessonId
        if (lastId != null) {
            for (s in manifest.subjects) {
                val found = s.lessons.firstOrNull { it.id == lastId }
                if (found != null) return@remember s to found
            }
        }
        val firstSubj = manifest.subjects.firstOrNull()
        val firstLesson = firstSubj?.lessons?.firstOrNull()
        if (firstSubj != null && firstLesson != null) firstSubj to firstLesson else null
    }

    val filteredSubjects = remember(manifest.subjects, selectedCategory, searchQuery, offlineIndex) {
        val q = searchQuery.trim().lowercase()
        manifest.subjects.filter { subject ->
            val matchesCategory = when (selectedCategory) {
                "Todas" -> true
                "Offline" -> subject.lessons.any { offlineIndex.lessons.containsKey(it.id) }
                else -> subject.category.equals(selectedCategory, ignoreCase = true)
            }
            if (!matchesCategory) return@filter false
            if (q.isEmpty()) true
            else subject.name.lowercase().contains(q) ||
                subject.category.lowercase().contains(q) ||
                subject.lessons.any { it.title.lowercase().contains(q) }
        }
    }

    val matchingLessons = remember(manifest.subjects, searchQuery) {
        val q = searchQuery.trim().lowercase()
        if (q.length < 2) emptyList()
        else manifest.subjects.flatMap { subject ->
            subject.lessons
                .filter { it.title.lowercase().contains(q) }
                .map { subject to it }
        }.take(20)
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
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
        // Minimal editorial top header
        item(key = "header") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoStories,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(26.dp),
                    )
                    Text(
                        text = "MentorIA",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        softWrap = false,
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { viewModel.toggleSearch() }) {
                        Icon(
                            imageVector = if (isSearchVisible) Icons.Rounded.Close else Icons.Rounded.Search,
                            contentDescription = "Buscar",
                            tint = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                    IconButton(onClick = { viewModel.toggleDarkLightTheme(isDarkTheme) }) {
                        Icon(
                            imageVector = if (isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                            contentDescription = "Alternar tema",
                            tint = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                    IconButton(onClick = onOpenSettings) {
                        Box {
                            Icon(
                                imageVector = Icons.Rounded.Settings,
                                contentDescription = "Configurações",
                                tint = MaterialTheme.colorScheme.onBackground,
                            )
                            if (hasUpdateAvailable) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primary),
                                )
                            }
                        }
                    }
                }
            }
        }

        // Animated search input
        item(key = "search") {
            AnimatedVisibility(
                visible = isSearchVisible,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut(),
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.setSearchQuery(it) },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text(
                            text = "Buscar matéria ou aula...",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = extended.cardBackground,
                        unfocusedContainerColor = extended.cardBackground,
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = extended.cardBorder,
                    ),
                )
            }
        }

        // Compact Continue card
        if (continuePair != null && searchQuery.isBlank()) {
            item(key = "continue") {
                val (subj, lesson) = continuePair
                val lessonProgress = progress.lessons[lesson.id]?.completionRatio(lesson) ?: 0f
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onOpenLesson(subj.id, lesson.id) },
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Continuar",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                softWrap = false,
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Text(
                                    text = "${subj.name} · ${lesson.title}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f, fill = false),
                                )
                                if (lesson.id in unreadLessonIds) {
                                    NovaBadge()
                                }
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                LinearProgressIndicator(
                                    progress = { lessonProgress.coerceAtLeast(0.08f) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(4.dp)
                                        .clip(CircleShape),
                                    color = MaterialTheme.colorScheme.primary,
                                    trackColor = extended.cardBorder,
                                    strokeCap = StrokeCap.Round,
                                )
                                Text(
                                    text = "${(lessonProgress * 100).toInt()}%",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    softWrap = false,
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = "Continuar aula",
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(26.dp),
                            )
                        }
                    }
                }
            }
        }

        // Single-line horizontal category chips
        item(key = "categories") {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 2.dp),
            ) {
                items(categories, key = { it }) { cat ->
                    SingleLinePill(
                        label = cat,
                        selected = selectedCategory == cat,
                        onClick = { viewModel.selectCategory(cat) },
                    )
                }
            }
        }

        // Direct lesson search results when searching
        if (matchingLessons.isNotEmpty()) {
            item(key = "lesson_results_header") {
                Text(
                    text = "Aulas encontradas",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            items(matchingLessons, key = { "res_${it.second.id}" }) { (subject, lesson) ->
                val subjectAccent = parseHexColor(subject.accentColor)
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = subjectAccent,
                    borderWidth = 1.5.dp,
                    onClick = { onOpenLesson(subject.id, lesson.id) },
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Text(
                                    text = lesson.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f, fill = false),
                                )
                                if (lesson.id in unreadLessonIds) {
                                    NovaBadge()
                                }
                            }
                            Text(
                                text = subject.name,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }
        }

        // Subject list
        if (filteredSubjects.isEmpty()) {
            item(key = "empty") {
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = if (selectedCategory == "Offline") "Nenhuma aula offline" else "Nenhuma matéria encontrada",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = if (selectedCategory == "Offline") {
                                "Toque em Baixar dentro de qualquer aula."
                            } else {
                                "Tente outro filtro ou termo."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        } else {
            items(filteredSubjects, key = { it.id }) { subject ->
                val subjectAccent = parseHexColor(subject.accentColor)
                val statsLine = buildString {
                    append("${subject.lessonCount} aulas")
                    if (subject.flashcardCount > 0) {
                        append(" · ${formatCompactCount(subject.flashcardCount)} cards")
                    } else if (subject.questionCount > 0) {
                        append(" · ${subject.questionCount} questões")
                    }
                }

                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = subjectAccent,
                    borderWidth = 1.5.dp,
                    onClick = { onOpenSubject(subject.id) },
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 18.dp, top = 16.dp, bottom = 16.dp, end = 14.dp),
                        ) {
                            val hasNew = remember(subject.lessons, unreadLessonIds) {
                                subject.lessons.any { it.id in unreadLessonIds }
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Text(
                                    text = subject.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f, fill = false),
                                )
                                if (hasNew) {
                                    NovaBadge()
                                }
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = statsLine,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        if (subject.id in SubjectImageIds) {
                            Box(
                                modifier = Modifier
                                    .width(88.dp)
                                    .fillMaxHeight(),
                            ) {
                                AsyncImage(
                                    model = "file:///android_asset/subjects/${subject.id}.webp",
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize(),
                                )
                                // Fade the photo into the card background on its left edge.
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.horizontalGradient(
                                                colorStops = arrayOf(
                                                    0f to extended.cardBackground,
                                                    0.55f to Color.Transparent,
                                                ),
                                            ),
                                        ),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
}
