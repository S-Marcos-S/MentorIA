package com.mentoria.app.ui.components

import android.os.Build
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlurEffect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mentoria.app.ui.theme.MentorIaThemeDefaults

data class GlassNavDestination(
    val label: String,
    val icon: ImageVector,
)

/**
 * Records everything drawn by this modifier into [backdropLayer] so the
 * floating glass bar can redraw it blurred behind itself. The content is
 * still drawn normally on screen.
 */
fun Modifier.recordBackdrop(backdropLayer: GraphicsLayer): Modifier =
    this.drawWithContent {
        backdropLayer.record {
            this@drawWithContent.drawContent()
        }
        drawContent()
    }

/**
 * Floating soft-glass bottom navigation: a detached pill with a real
 * backdrop blur (API 31+) plus saturation, a subtle bright border, a
 * specular highlight on top, and a selection capsule that slides between
 * items with a spring. On older APIs it falls back to a translucent pill.
 * Content must scroll behind it, so lists need bottom padding.
 */
@Composable
fun SoftGlassBottomBar(
    destinations: List<GlassNavDestination>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    backdropLayer: GraphicsLayer,
    modifier: Modifier = Modifier,
) {
    val extended = MentorIaThemeDefaults.extended
    val isDark = extended.isPureBlackDark
    var barPosition by remember { mutableStateOf(Offset.Zero) }
    val pillShape = RoundedCornerShape(32.dp)

    val glassTint = if (isDark) Color(0xFF18181C).copy(alpha = 0.55f)
    else Color.White.copy(alpha = 0.55f)
    val borderColor = if (isDark) Color.White.copy(alpha = 0.16f)
    else Color.Black.copy(alpha = 0.08f)
    val capsuleColor = MaterialTheme.colorScheme.primary.copy(
        alpha = if (isDark) 0.24f else 0.14f,
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
                .onGloballyPositioned { barPosition = it.positionInRoot() }
                .shadow(elevation = 18.dp, shape = pillShape, clip = false)
                .clip(pillShape),
        ) {
            // Blurred, saturated copy of whatever scrolls behind the pill.
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .drawWithContent {
                            backdropLayer.renderEffect =
                                BlurEffect(48f, 48f, TileMode.Clamp)
                            backdropLayer.colorFilter = ColorFilter.colorMatrix(
                                ColorMatrix().apply { setToSaturation(1.8f) },
                            )
                            withTransform({
                                translate(-barPosition.x, -barPosition.y)
                            }) {
                                drawLayer(backdropLayer)
                            }
                            backdropLayer.renderEffect = null
                            backdropLayer.colorFilter = null
                        },
                )
            }
            // Glass tint, specular top highlight, and bright rim border.
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(glassTint)
                    .background(
                        Brush.verticalGradient(
                            colorStops = arrayOf(
                                0f to Color.White.copy(alpha = if (isDark) 0.14f else 0.35f),
                                0.35f to Color.Transparent,
                                1f to Color.Transparent,
                            ),
                        ),
                    )
                    .border(width = 1.dp, color = borderColor, shape = pillShape),
            )

            val itemWidth = maxWidth / destinations.size
            val capsuleOffset by animateDpAsState(
                targetValue = itemWidth * selectedIndex,
                animationSpec = spring(
                    dampingRatio = 0.72f,
                    stiffness = Spring.StiffnessMediumLow,
                ),
                label = "glassCapsuleOffset",
            )
            // Sliding selection capsule.
            Box(
                modifier = Modifier
                    .offset(x = capsuleOffset)
                    .width(itemWidth)
                    .fillMaxHeight()
                    .padding(horizontal = 6.dp, vertical = 7.dp)
                    .clip(RoundedCornerShape(26.dp))
                    .background(capsuleColor)
                    .border(
                        width = 0.5.dp,
                        color = borderColor,
                        shape = RoundedCornerShape(26.dp),
                    ),
            )

            Row(modifier = Modifier.fillMaxSize()) {
                destinations.forEachIndexed { index, destination ->
                    val selected = index == selectedIndex
                    val interactionSource = remember { MutableInteractionSource() }
                    val pressed by interactionSource.collectIsPressedAsState()
                    val scale by animateFloatAsState(
                        targetValue = if (pressed) 0.92f else 1f,
                        animationSpec = spring(
                            dampingRatio = 0.6f,
                            stiffness = Spring.StiffnessMedium,
                        ),
                        label = "glassItemScale",
                    )
                    val tint = if (selected) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                    Box(
                        modifier = Modifier
                            .width(itemWidth)
                            .fillMaxHeight()
                            .clickable(
                                interactionSource = interactionSource,
                                indication = null,
                            ) { onSelect(index) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp),
                            modifier = Modifier.graphicsLayer {
                                scaleX = scale
                                scaleY = scale
                            },
                        ) {
                            Icon(
                                imageVector = destination.icon,
                                contentDescription = destination.label,
                                tint = tint,
                                modifier = Modifier.size(24.dp),
                            )
                            Text(
                                text = destination.label,
                                style = MaterialTheme.typography.labelSmall,
                                color = tint,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }
        }
    }
}
