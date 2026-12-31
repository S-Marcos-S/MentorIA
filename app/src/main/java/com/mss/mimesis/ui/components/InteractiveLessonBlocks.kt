package com.mss.mimesis.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mss.mimesis.data.model.InteractiveBlock
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import kotlinx.coroutines.delay
import kotlin.random.Random

/**
 * Interactive blocks inside the written lesson (docs/INTERACTIVE_LESSON_BLOCKS.md),
 * rendered where the `[[interactive:id]]` marker sits in lesson.md, following
 * the Stitch screens Marcos approved on 30/12/2026: "Pare e responda" (quick
 * question), "Verdadeiro ou falso?" and "Combine os termos" (dark). Card is
 * white in the light theme and #17181C in the dark one. Interaction state is
 * local to the reading session (remember per lesson/block), not persisted.
 * A block that is malformed or of an unknown type renders nothing.
 */
@Composable
fun InteractiveLessonBlock(
    block: InteractiveBlock,
    lessonKey: String,
    fontScale: Float,
    modifier: Modifier = Modifier,
) {
    key(lessonKey, block.id) {
        when (block.type) {
            "quick_question" -> QuickQuestionBlock(block, lessonKey, fontScale, modifier)
            "true_false" -> TrueFalseBlock(block, lessonKey, fontScale, modifier)
            "match_terms" -> MatchTermsBlock(block, lessonKey, fontScale, modifier)
            else -> Unit
        }
    }
}

/** White card on light, #17181C on dark, as in the approved Stitch screens. */
@Composable
private fun interactiveCardColor(): Color =
    if (MentorIaThemeDefaults.extended.isPureBlackDark) Color(0xFF17181C) else Color.White

@Composable
private fun BlockHeader(
    title: String,
    fontScale: Float,
    trailing: String? = null,
    icon: @Composable () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        icon()
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(
                fontSize = (17f * fontScale).sp,
                fontWeight = FontWeight.SemiBold,
            ),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f),
        )
        if (trailing != null) {
            Text(
                text = trailing,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.primary,
                maxLines = 1,
                softWrap = false,
            )
        }
    }
}

@Composable
private fun ExplanationBox(
    text: String,
    fontScale: Float,
    verdict: String? = null,
) {
    if (text.isBlank() && verdict == null) return
    val extended = MentorIaThemeDefaults.extended
    val bg = if (extended.isPureBlackDark) extended.subtleSurface else Color(0xFFF1F4F9)
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = bg,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            if (verdict != null) {
                Text(
                    text = verdict,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = (14.5f * fontScale).sp,
                        fontWeight = FontWeight.SemiBold,
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            if (text.isNotBlank()) {
                MathText(
                    text = text,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = (14.5f * fontScale).sp,
                        lineHeight = (21f * fontScale).sp,
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Pare e responda (quick_question)
// ---------------------------------------------------------------------------

@Composable
private fun QuickQuestionBlock(
    block: InteractiveBlock,
    lessonKey: String,
    fontScale: Float,
    modifier: Modifier,
) {
    if (block.options.size < 2 || block.answerIndex !in block.options.indices) return
    val extended = MentorIaThemeDefaults.extended
    var selected by remember(lessonKey, block.id) { mutableStateOf<Int?>(null) }
    val answered = selected != null

    EditorialCard(
        modifier = modifier.fillMaxWidth(),
        cornerRadius = 16.dp,
        containerColor = interactiveCardColor(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            BlockHeader(title = "Pare e responda", fontScale = fontScale) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Pause,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            if (block.prompt.isNotBlank()) {
                MathText(
                    text = block.prompt,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontSize = (15.5f * fontScale).sp,
                        lineHeight = (22f * fontScale).sp,
                        fontWeight = FontWeight.Medium,
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                block.options.forEachIndexed { index, option ->
                    val isCorrect = index == block.answerIndex
                    val isChosen = index == selected
                    val bg = when {
                        answered && isCorrect -> extended.successContainer
                        answered && isChosen -> extended.dangerContainer
                        else -> interactiveCardColor()
                    }
                    val fg = when {
                        answered && isCorrect -> extended.success
                        answered && isChosen -> extended.danger
                        answered -> MaterialTheme.colorScheme.onSurfaceVariant
                        else -> MaterialTheme.colorScheme.onSurface
                    }
                    val border = when {
                        answered && (isCorrect || isChosen) -> Color.Transparent
                        else -> extended.cardBorder
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = bg,
                        border = BorderStroke(1.dp, border),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(enabled = !answered) { selected = index },
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 44.dp)
                                .padding(horizontal = 16.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            MathText(
                                text = option,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontSize = (15f * fontScale).sp,
                                    lineHeight = (21f * fontScale).sp,
                                    fontWeight = if (answered && (isCorrect || isChosen)) {
                                        FontWeight.Medium
                                    } else {
                                        FontWeight.Normal
                                    },
                                ),
                                color = fg,
                                modifier = Modifier.weight(1f),
                            )
                            if (answered && isCorrect) {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = "Resposta certa",
                                    tint = fg,
                                    modifier = Modifier.size(20.dp),
                                )
                            } else if (answered && isChosen) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "Sua resposta, errada",
                                    tint = fg,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                        }
                    }
                }
            }
            if (answered) {
                ExplanationBox(text = block.explanation, fontScale = fontScale)
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Verdadeiro ou falso? (true_false) — one statement at a time, as approved.
// ---------------------------------------------------------------------------

@Composable
private fun TrueFalseBlock(
    block: InteractiveBlock,
    lessonKey: String,
    fontScale: Float,
    modifier: Modifier,
) {
    if (block.statements.isEmpty()) return
    val extended = MentorIaThemeDefaults.extended
    var index by remember(lessonKey, block.id) { mutableIntStateOf(0) }
    var chosen by remember(lessonKey, block.id) { mutableStateOf<Boolean?>(null) }
    var correctCount by remember(lessonKey, block.id) { mutableIntStateOf(0) }
    val statement = block.statements[index.coerceIn(0, block.statements.lastIndex)]
    val answered = chosen != null
    val isLast = index >= block.statements.lastIndex

    EditorialCard(
        modifier = modifier.fillMaxWidth(),
        cornerRadius = 16.dp,
        containerColor = interactiveCardColor(),
        borderColor = if (answered) {
            MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
        } else {
            extended.cardBorder
        },
        borderWidth = if (answered) 1.5.dp else 1.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            BlockHeader(
                title = "Verdadeiro ou falso?",
                fontScale = fontScale,
                trailing = if (block.statements.size > 1) {
                    "${index + 1} de ${block.statements.size}"
                } else {
                    null
                },
            ) {
                Icon(
                    imageVector = if (answered) Icons.Rounded.CheckCircle else Icons.Rounded.HelpOutline,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(26.dp),
                )
            }
            MathText(
                text = "\"${statement.text}\"",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = (15.5f * fontScale).sp,
                    lineHeight = (23f * fontScale).sp,
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 38.dp),
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                listOf(true to "Verdadeiro", false to "Falso").forEach { (value, label) ->
                    val isCorrectChoice = value == statement.isTrue
                    val isChosen = chosen == value
                    val bg = when {
                        answered && isChosen && isCorrectChoice -> Color(0xFF059669)
                        answered && isChosen -> extended.danger
                        answered && isCorrectChoice -> extended.successContainer
                        answered -> extended.subtleSurface.copy(alpha = 0.5f)
                        else -> interactiveCardColor()
                    }
                    val fg = when {
                        answered && isChosen -> Color.White
                        answered && isCorrectChoice -> extended.success
                        answered -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f)
                        else -> MaterialTheme.colorScheme.onSurface
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = bg,
                        border = BorderStroke(
                            1.dp,
                            if (answered) Color.Transparent else extended.cardBorder,
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(enabled = !answered) {
                                chosen = value
                                if (isCorrectChoice) correctCount += 1
                            },
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .padding(horizontal = 12.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                        ) {
                            Icon(
                                imageVector = if (value) Icons.Rounded.Check else Icons.Rounded.Close,
                                contentDescription = null,
                                tint = fg,
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontSize = (14.5f * fontScale).sp,
                                    fontWeight = FontWeight.SemiBold,
                                ),
                                color = fg,
                                maxLines = 1,
                                softWrap = false,
                            )
                        }
                    }
                }
            }
            if (answered) {
                // Explanation in the blue-tinted box from the approved screen.
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(
                        alpha = if (extended.isPureBlackDark) 0.45f else 0.4f,
                    ),
                    border = BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.3f),
                    ),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Info,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .padding(top = 1.dp)
                                .size(18.dp),
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = if (chosen == statement.isTrue) {
                                    "É isso mesmo."
                                } else {
                                    "Não é isso."
                                },
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontSize = (14.5f * fontScale).sp,
                                    fontWeight = FontWeight.SemiBold,
                                ),
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            if (statement.explanation.isNotBlank()) {
                                MathText(
                                    text = statement.explanation,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontSize = (14.5f * fontScale).sp,
                                        lineHeight = (21f * fontScale).sp,
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
                if (!isLast) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .clickable {
                                index += 1
                                chosen = null
                            },
                    ) {
                        Text(
                            text = "Próxima afirmação",
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.SemiBold,
                            ),
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(vertical = 12.dp),
                            textAlign = TextAlign.Center,
                        )
                    }
                } else if (block.statements.size > 1) {
                    Text(
                        text = "Você acertou $correctCount de ${block.statements.size}.",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = (14.5f * fontScale).sp,
                            fontWeight = FontWeight.SemiBold,
                        ),
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Combine os termos (match_terms)
// ---------------------------------------------------------------------------

@Composable
private fun MatchTermsBlock(
    block: InteractiveBlock,
    lessonKey: String,
    fontScale: Float,
    modifier: Modifier,
) {
    if (block.pairs.size < 2) return
    val extended = MentorIaThemeDefaults.extended
    val total = block.pairs.size
    // Meanings shuffled deterministically per lesson/block, so the order is
    // stable while reading and never the trivial identity order.
    val meaningOrder = remember(lessonKey, block.id) {
        val shuffled = block.pairs.indices.shuffled(
            Random((lessonKey + block.id).hashCode()),
        )
        if (shuffled == block.pairs.indices.toList()) {
            shuffled.drop(1) + shuffled.first()
        } else {
            shuffled
        }
    }
    var matched by remember(lessonKey, block.id) { mutableStateOf(emptySet<Int>()) }
    var selectedTerm by remember(lessonKey, block.id) { mutableStateOf<Int?>(null) }
    var selectedMeaning by remember(lessonKey, block.id) { mutableStateOf<Int?>(null) }
    var wrongPair by remember(lessonKey, block.id) { mutableStateOf<Pair<Int, Int>?>(null) }

    // Brief red feedback on a wrong pair, without locking anything: the term
    // stays selected so the student just taps another meaning.
    LaunchedEffect(wrongPair) {
        if (wrongPair != null) {
            delay(750)
            wrongPair = null
        }
    }

    fun evaluate(term: Int, meaning: Int) {
        if (term == meaning) {
            matched = matched + term
            selectedTerm = null
            selectedMeaning = null
            wrongPair = null
        } else {
            wrongPair = term to meaning
            selectedMeaning = null
        }
    }

    val progress by animateFloatAsState(
        targetValue = matched.size.toFloat() / total.toFloat(),
        animationSpec = tween(300),
        label = "matchProgress",
    )

    EditorialCard(
        modifier = modifier.fillMaxWidth(),
        cornerRadius = 16.dp,
        containerColor = interactiveCardColor(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = "Combine os termos",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontSize = (18f * fontScale).sp,
                            fontWeight = FontWeight.SemiBold,
                        ),
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        text = "${matched.size} de $total combinados",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.SemiBold,
                        ),
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape)
                        .background(extended.subtleSurface),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progress)
                            .height(6.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                    )
                }
                Text(
                    text = "Toque em um termo e depois no significado dele.",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = (13f * fontScale).sp,
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    block.pairs.forEachIndexed { termIndex, pair ->
                        MatchCell(
                            text = pair.term,
                            fontScale = fontScale,
                            isTerm = true,
                            state = when {
                                termIndex in matched -> MatchCellState.Matched
                                wrongPair?.first == termIndex -> MatchCellState.Wrong
                                selectedTerm == termIndex -> MatchCellState.Selected
                                else -> MatchCellState.Default
                            },
                            onClick = {
                                if (termIndex !in matched) {
                                    selectedTerm = if (selectedTerm == termIndex) null else termIndex
                                    val meaning = selectedMeaning
                                    if (selectedTerm != null && meaning != null) {
                                        evaluate(termIndex, meaning)
                                    }
                                }
                            },
                        )
                    }
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    meaningOrder.forEach { meaningIndex ->
                        MatchCell(
                            text = block.pairs[meaningIndex].meaning,
                            fontScale = fontScale,
                            isTerm = false,
                            state = when {
                                meaningIndex in matched -> MatchCellState.Matched
                                wrongPair?.second == meaningIndex -> MatchCellState.Wrong
                                selectedMeaning == meaningIndex -> MatchCellState.Selected
                                else -> MatchCellState.Default
                            },
                            onClick = {
                                if (meaningIndex !in matched) {
                                    val term = selectedTerm
                                    if (term != null) {
                                        evaluate(term, meaningIndex)
                                    } else {
                                        selectedMeaning =
                                            if (selectedMeaning == meaningIndex) null else meaningIndex
                                    }
                                }
                            },
                        )
                    }
                }
            }

            if (matched.size == total) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = extended.tealAccent.copy(alpha = 0.14f),
                    border = BorderStroke(1.dp, extended.tealAccent.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = extended.tealAccent,
                            modifier = Modifier.size(20.dp),
                        )
                        Text(
                            text = "Você combinou todos os termos.",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = (14.5f * fontScale).sp,
                                fontWeight = FontWeight.SemiBold,
                            ),
                            color = extended.tealAccent,
                        )
                    }
                }
            }
        }
    }
}

private enum class MatchCellState { Default, Selected, Matched, Wrong }

@Composable
private fun MatchCell(
    text: String,
    fontScale: Float,
    isTerm: Boolean,
    state: MatchCellState,
    onClick: () -> Unit,
) {
    val extended = MentorIaThemeDefaults.extended
    val dark = extended.isPureBlackDark
    val bg = when (state) {
        MatchCellState.Matched -> extended.tealAccent.copy(alpha = if (dark) 0.16f else 0.14f)
        MatchCellState.Selected -> MaterialTheme.colorScheme.primaryContainer.copy(
            alpha = if (dark) 0.55f else 0.5f,
        )
        MatchCellState.Wrong -> extended.dangerContainer
        MatchCellState.Default -> if (dark) Color(0xFF1F2026) else Color.White
    }
    val border = when (state) {
        MatchCellState.Matched -> extended.tealAccent.copy(alpha = 0.55f)
        MatchCellState.Selected -> MaterialTheme.colorScheme.primary
        MatchCellState.Wrong -> extended.danger.copy(alpha = 0.7f)
        MatchCellState.Default -> extended.cardBorder
    }
    val fg = when (state) {
        MatchCellState.Matched -> extended.tealAccent
        MatchCellState.Wrong -> extended.danger
        else -> MaterialTheme.colorScheme.onSurface
    }
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = bg,
        border = BorderStroke(1.dp, border),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .clickable(enabled = state != MatchCellState.Matched, onClick = onClick),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            MathText(
                text = text,
                style = if (isTerm) {
                    MaterialTheme.typography.labelLarge.copy(
                        fontSize = (14.5f * fontScale).sp,
                        lineHeight = (19f * fontScale).sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                } else {
                    MaterialTheme.typography.bodySmall.copy(
                        fontSize = (13f * fontScale).sp,
                        lineHeight = (17f * fontScale).sp,
                    )
                },
                color = fg,
                modifier = Modifier.weight(1f),
            )
            if (state == MatchCellState.Matched) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = "Combinado",
                    tint = extended.tealAccent,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}
