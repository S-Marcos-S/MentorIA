package com.mss.mimesis.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mss.mimesis.data.model.QuestionItem
import com.mss.mimesis.ui.components.EditorialCard
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import com.mss.mimesis.ui.components.MathText

@Composable
fun LessonQuizTab(
    questions: List<QuestionItem>,
    currentIndex: Int,
    answers: Map<String, Int>,
    onSelectAnswer: (questionId: String, selectedIndex: Int, correctIndex: Int) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onReset: () -> Unit,
) {
    val extended = MentorIaThemeDefaults.extended
    if (questions.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "Nenhuma questão disponível nesta aula.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        return
    }

    val safeIndex = currentIndex.coerceIn(0, questions.lastIndex)
    val question = questions[safeIndex]
    val selectedOption = answers[question.id]
    val isAnswered = selectedOption != null
    val correctCount = questions.count { q -> answers[q.id] == q.answerIndex }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        // Progress header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Questão ${safeIndex + 1} de ${questions.size}",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    softWrap = false,
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    if (answers.isNotEmpty()) {
                        Text(
                            text = "$correctCount/${answers.size} acertos",
                            style = MaterialTheme.typography.labelMedium,
                            color = extended.success,
                            maxLines = 1,
                            softWrap = false,
                        )
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = "Refazer questões",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .size(18.dp)
                                .clickable(onClick = onReset),
                        )
                    }
                }
            }
            LinearProgressIndicator(
                progress = { (safeIndex + 1).toFloat() / questions.size.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.primary,
                trackColor = extended.cardBorder,
                strokeCap = StrokeCap.Round,
            )
        }

        // Scrollable Question + Options + Explanation
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            EditorialCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    if (question.topic.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = extended.subtleSurface,
                            border = BorderStroke(1.dp, extended.cardBorder),
                        ) {
                            MathText(
                                text = question.topic,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            )
                        }
                    }
                    MathText(
                        text = question.question,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }
            }

            // Options A, B, C, D...
            question.options.forEachIndexed { idx, optionText ->
                val letter = ('A' + idx).toString()
                val isSelected = selectedOption == idx
                val isCorrectOption = idx == question.answerIndex

                val targetBg = when {
                    isAnswered && isCorrectOption -> extended.successContainer
                    isAnswered && isSelected && !isCorrectOption -> extended.dangerContainer
                    else -> extended.cardBackground
                }
                val targetBorder = when {
                    isAnswered && isCorrectOption -> extended.success
                    isAnswered && isSelected && !isCorrectOption -> extended.danger
                    else -> extended.cardBorder
                }
                val badgeBg = when {
                    isAnswered && isCorrectOption -> extended.success
                    isAnswered && isSelected && !isCorrectOption -> extended.danger
                    else -> extended.subtleSurface
                }
                val badgeText = when {
                    isAnswered && (isCorrectOption || isSelected) -> MaterialTheme.colorScheme.onPrimary
                    else -> MaterialTheme.colorScheme.onSurface
                }

                val animatedBg by animateColorAsState(targetBg, tween(200), label = "optBg")
                val animatedBorder by animateColorAsState(targetBorder, tween(200), label = "optBorder")

                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 14.dp,
                    containerColor = animatedBg,
                    borderColor = animatedBorder,
                    onClick = if (!isAnswered) {
                        { onSelectAnswer(question.id, idx, question.answerIndex) }
                    } else null,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(badgeBg),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = letter,
                                style = MaterialTheme.typography.labelLarge,
                                color = badgeText,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                        MathText(
                            text = optionText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.weight(1f),
                        )
                        if (isAnswered && isCorrectOption) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = extended.success,
                                modifier = Modifier.size(20.dp),
                            )
                        } else if (isAnswered && isSelected) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = null,
                                tint = extended.danger,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                }
            }

            // Commented explanation card
            AnimatedVisibility(
                visible = isAnswered && question.explanation.isNotBlank(),
                enter = expandVertically() + fadeIn(tween(220)),
            ) {
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = 14.dp,
                    borderColor = extended.success.copy(alpha = 0.5f),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Lightbulb,
                                contentDescription = null,
                                tint = extended.success,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = "Comentário",
                                style = MaterialTheme.typography.titleSmall,
                                color = extended.success,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                        MathText(
                            text = question.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.9f),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }

        // Single-row non-wrapping bottom navigation bar (matching Stitch design)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            val canGoPrev = safeIndex > 0
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(14.dp))
                    .clickable(enabled = canGoPrev, onClick = onPrevious),
                shape = RoundedCornerShape(14.dp),
                color = extended.cardBackground,
                border = BorderStroke(1.dp, extended.cardBorder),
            ) {
                Text(
                    text = "Anterior",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (canGoPrev) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 15.dp),
                )
            }

            val isLast = safeIndex == questions.lastIndex
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(14.dp))
                    .clickable(onClick = if (isLast) onReset else onNext),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primary,
            ) {
                Text(
                    text = if (isLast) "Reiniciar" else "Próxima",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimary,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 15.dp),
                )
            }
        }
    }
}
