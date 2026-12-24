package com.mentoria.app.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mentoria.app.data.model.NewLessonsNotification
import com.mentoria.app.ui.theme.MentorIaThemeDefaults

private const val AUTO_DISMISS_DURATION_MS = 5500

/**
 * Floating editorial in-app notification banner that announces how many new
 * lessons arrived since the user's previous visit and auto-dismisses cleanly.
 */
@Composable
fun NewLessonsBanner(
    notification: NewLessonsNotification?,
    onOpen: (NewLessonsNotification) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val extended = MentorIaThemeDefaults.extended

    AnimatedVisibility(
        visible = notification != null,
        enter = slideInVertically(
            animationSpec = tween(280),
            initialOffsetY = { -it },
        ) + fadeIn(tween(240)),
        exit = slideOutVertically(
            animationSpec = tween(220),
            targetOffsetY = { -it },
        ) + fadeOut(tween(180)),
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp),
    ) {
        if (notification != null) {
            val remainingFraction = remember(notification.eventId) { Animatable(1f) }

            LaunchedEffect(notification.eventId) {
                remainingFraction.snapTo(1f)
                remainingFraction.animateTo(
                    targetValue = 0f,
                    animationSpec = tween(
                        durationMillis = AUTO_DISMISS_DURATION_MS,
                        easing = LinearEasing,
                    ),
                )
                onDismiss()
            }

            val headline = if (notification.newLessonCount == 1) {
                "1 nova aula disponível"
            } else {
                "${notification.newLessonCount} novas aulas disponíveis"
            }

            val subtitle = when (notification.affectedSubjectNames.size) {
                0 -> "Adicionadas desde sua última visita"
                1 -> "${notification.affectedSubjectNames.first()} · toque para abrir"
                2 -> "${notification.affectedSubjectNames[0]} e ${notification.affectedSubjectNames[1]}"
                else -> "${notification.affectedSubjectNames.first()} e mais ${notification.affectedSubjectNames.size - 1} matérias"
            }

            val shape = RoundedCornerShape(18.dp)
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(shape)
                    .clickable { onOpen(notification) },
                shape = shape,
                color = extended.cardBackground,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
                shadowElevation = 6.dp,
                tonalElevation = 0.dp,
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 14.dp, end = 6.dp, top = 12.dp, bottom = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(19.dp),
                            )
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(2.dp),
                        ) {
                            Text(
                                text = headline,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }

                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.size(34.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "Fechar aviso",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }

                    // Thin auto-dismiss countdown hairline
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(2.5.dp)
                            .background(extended.subtleSurface),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(remainingFraction.value.coerceIn(0f, 1f))
                                .height(2.5.dp)
                                .background(MaterialTheme.colorScheme.primary),
                        )
                    }
                }
            }
        }
    }
}
