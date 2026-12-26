package com.mentoria.app.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mentoria.app.data.model.ConceptWikiEntry
import com.mentoria.app.data.model.LessonBundle
import com.mentoria.app.ui.components.ConceptWikiBottomSheet
import com.mentoria.app.ui.components.MarkdownBlock
import com.mentoria.app.ui.components.MarkdownEditorialContent
import com.mentoria.app.ui.components.SingleLinePill
import com.mentoria.app.ui.components.parseEditorialMarkdown
import com.mentoria.app.ui.theme.MentorIaThemeDefaults

@Composable
fun LessonTextTab(
    bundle: LessonBundle,
    fontScale: Float,
    hasAudioTab: Boolean,
    hasQuestionsTab: Boolean,
    onAdjustFont: (Float) -> Unit,
    onGoAudio: () -> Unit,
    onGoQuestions: () -> Unit,
    onMarkRead: () -> Unit,
    onOpenLesson: (subjectId: String, lessonId: String) -> Unit = { _, _ -> },
    onResolveConcept: ((String) -> ConceptWikiEntry)? = null,
    onHasConceptLesson: ((String) -> Boolean)? = null,
) {
    val extended = MentorIaThemeDefaults.extended
    val blocks = remember(bundle.writtenMarkdown) {
        parseEditorialMarkdown(bundle.writtenMarkdown.orEmpty())
    }
    val displayTitle = remember(bundle.lesson.title, blocks) {
        val markdownH1 = blocks.filterIsInstance<MarkdownBlock.Heading>().firstOrNull { it.level == 1 }?.text
        if (!markdownH1.isNullOrBlank() && (markdownH1.contains(bundle.lesson.title, ignoreCase = true) || markdownH1.length >= bundle.lesson.title.length)) {
            markdownH1
        } else {
            bundle.lesson.title
        }
    }
    val contentBlocks = remember(blocks) {
        blocks.filterNot { it is MarkdownBlock.Heading && it.level == 1 }
    }
    val scrollState = rememberScrollState()
    var activeConcept by remember { mutableStateOf<ConceptWikiEntry?>(null) }

    LaunchedEffect(scrollState.value, scrollState.maxValue) {
        if (scrollState.maxValue > 0 && scrollState.value >= (scrollState.maxValue * 0.75f).toInt()) {
            onMarkRead()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Reading meta row + compact font size adjusters (zero wrap)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Surface(
                    shape = CircleShape,
                    color = extended.cardBackground,
                    border = BorderStroke(1.dp, extended.cardBorder),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(14.dp),
                        )
                        val metaLabel = buildString {
                            append("${bundle.lesson.durationMinutes} min")
                            if (bundle.questions.isNotEmpty()) {
                                append(" · ${bundle.questions.size} questões")
                            }
                        }
                        Text(
                            text = metaLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    FontStepChip(label = "A-", onClick = { onAdjustFont(-0.1f) })
                    FontStepChip(label = "A+", onClick = { onAdjustFont(0.1f) })
                }
            }

            Text(
                text = displayTitle,
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground,
            )

            Spacer(modifier = Modifier.height(2.dp))

            if (contentBlocks.isEmpty()) {
                Text(
                    text = "Conteúdo escrito ainda não disponível para esta aula.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            } else {
                MarkdownEditorialContent(
                    blocks = contentBlocks,
                    fontScale = fontScale,
                    imageModels = bundle.imageModels,
                    imageFallbackModels = bundle.imageFallbackModels,
                    isConceptWithLesson = onHasConceptLesson,
                    onConceptClick = { term ->
                        activeConcept = onResolveConcept?.invoke(term)
                    },
                )
            }
        }

        // Floating minimal single-row quick action dock
        if (hasAudioTab || hasQuestionsTab) {
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                shape = CircleShape,
                color = extended.cardBackground,
                border = BorderStroke(1.dp, extended.cardBorder),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (hasAudioTab) {
                        SingleLinePill(
                            label = "Ouvir",
                            selected = false,
                            icon = Icons.Rounded.Headphones,
                            onClick = onGoAudio,
                            paddingValues = PaddingValues(horizontal = 14.dp, vertical = 9.dp),
                        )
                    }
                    if (hasQuestionsTab) {
                        SingleLinePill(
                            label = "Questões",
                            selected = true,
                            icon = Icons.Rounded.Quiz,
                            onClick = onGoQuestions,
                            paddingValues = PaddingValues(horizontal = 16.dp, vertical = 9.dp),
                        )
                    }
                }
            }
        }

        activeConcept?.let { concept ->
            ConceptWikiBottomSheet(
                concept = concept,
                onDismiss = { activeConcept = null },
                onOpenLesson = { subjectId, lessonId ->
                    activeConcept = null
                    onOpenLesson(subjectId, lessonId)
                },
            )
        }
    }
}

@Composable
private fun FontStepChip(
    label: String,
    onClick: () -> Unit,
) {
    val extended = MentorIaThemeDefaults.extended
    Surface(
        modifier = Modifier
            .clip(CircleShape)
            .clickable(onClick = onClick),
        shape = CircleShape,
        color = extended.cardBackground,
        border = BorderStroke(1.dp, extended.cardBorder),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Clip,
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
        )
    }
}
