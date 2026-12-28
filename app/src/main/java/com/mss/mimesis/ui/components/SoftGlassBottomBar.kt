package com.mss.mimesis.ui.components

import android.graphics.ColorMatrix as AndroidColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.RenderEffect as AndroidRenderEffect
import android.graphics.RuntimeShader
import android.graphics.Shader as AndroidShader
import android.os.Build
import androidx.annotation.RequiresApi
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mss.mimesis.ui.theme.MentorIaThemeDefaults
import kotlin.math.max
import kotlin.math.min

data class GlassNavDestination(
    val label: String,
    val icon: ImageVector,
)

/**
 * Pure pixel-space optical parameters fed into the AGSL Liquid Glass shader.
 * Extracted so geometry bounds and lens invariants can be unit-tested on JVM.
 */
internal data class LiquidGlassMetrics(
    val widthPx: Float,
    val heightPx: Float,
    val cornerRadiusPx: Float,
    val bezelWidthPx: Float,
    val refractionPx: Float,
    val chromaticAberrationPx: Float,
    val blurRadiusPx: Float,
    val capsuleCenterXPx: Float,
    val capsuleWidthPx: Float,
    val capsuleHeightPx: Float,
    val capsuleCornerRadiusPx: Float,
)

internal fun computeLiquidGlassMetrics(
    widthPx: Float,
    heightPx: Float,
    density: Float,
    capsuleOffsetPx: Float,
    itemWidthPx: Float,
): LiquidGlassMetrics {
    val safeW = max(widthPx, 2f)
    val safeH = max(heightPx, 2f)
    val safeDensity = max(density, 0.5f)
    val cornerRadius = min(32f * safeDensity, min(safeW, safeH) * 0.5f)
    val bezelWidth = min(18f * safeDensity, min(safeW, safeH) * 0.42f)
    val refraction = 15f * safeDensity
    val chromatic = 2.4f * safeDensity
    val blur = 11f * safeDensity

    val horizontalInset = 6f * safeDensity
    val verticalInset = 7f * safeDensity
    val capW = max(itemWidthPx - horizontalInset * 2f, 8f)
    val capH = max(safeH - verticalInset * 2f, 8f)
    val capRadius = min(26f * safeDensity, min(capW, capH) * 0.5f)
    val capCenterX = (capsuleOffsetPx + itemWidthPx * 0.5f)
        .coerceIn(capW * 0.5f, max(capW * 0.5f, safeW - capW * 0.5f))

    return LiquidGlassMetrics(
        widthPx = safeW,
        heightPx = safeH,
        cornerRadiusPx = cornerRadius,
        bezelWidthPx = bezelWidth,
        refractionPx = refraction,
        chromaticAberrationPx = chromatic,
        blurRadiusPx = blur,
        capsuleCenterXPx = capCenterX,
        capsuleWidthPx = capW,
        capsuleHeightPx = capH,
        capsuleCornerRadiusPx = capRadius,
    )
}

/**
 * AGSL (Android 13+ / API 33+) shader implementing real Liquid Glass optics:
 * - Signed-distance rounded-pill lens curvature along the outer bezel
 * - Snell-style edge refraction pulling background content inward
 * - Subtle R/G/B chromatic dispersion restricted to the curved rim
 * - Secondary sliding liquid-lens refraction under the active selection capsule
 * - Perceptual vibrancy boost + adaptive crystal tint for AMOLED dark and light themes
 * - Directional Fresnel specular rim lighting (top-left primary + bottom-right bounce)
 */
private const val LIQUID_GLASS_AGSL = """
    uniform shader content;
    uniform float2 size;
    uniform float cornerRadius;
    uniform float bezelWidth;
    uniform float refractionStrength;
    uniform float chromaticAberration;
    uniform float isDark;
    uniform float2 capsuleCenter;
    uniform float2 capsuleHalfSize;
    uniform float capsuleRadius;
    uniform float capsulePress;

    float sdRoundedBox(float2 p, float2 b, float r) {
        float2 q = abs(p) - b + float2(r);
        return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
    }

    float2 gradRoundedBox(float2 p, float2 b, float r) {
        float e = 1.0;
        float gx = sdRoundedBox(p + float2(e, 0.0), b, r) - sdRoundedBox(p - float2(e, 0.0), b, r);
        float gy = sdRoundedBox(p + float2(0.0, e), b, r) - sdRoundedBox(p - float2(0.0, e), b, r);
        float2 g = float2(gx, gy);
        return g / max(length(g), 0.0001);
    }

    half4 main(float2 fragCoord) {
        float2 halfSize = size * 0.5;
        float2 p = fragCoord - halfSize;
        float r = min(cornerRadius, min(halfSize.x, halfSize.y));

        // Distance inside the pill border (0 at the rim, increasing inward).
        float dOuter = sdRoundedBox(p, halfSize, r);
        float distFromEdge = max(-dOuter, 0.0);
        float2 outerNormal = gradRoundedBox(p, halfSize, r);

        // Convex meniscus profile along the outer pill rim; zero distortion in the center.
        float rimT = clamp(distFromEdge / max(bezelWidth, 1.0), 0.0, 1.0);
        float outerSlope = (1.0 - rimT) * (1.0 - rimT);
        float2 offset = -outerNormal * (refractionStrength * outerSlope);
        float2 dispersion = -outerNormal * (chromaticAberration * outerSlope);

        // Secondary liquid-lens refraction under the sliding selection capsule.
        float2 pCap = fragCoord - capsuleCenter;
        float dCap = sdRoundedBox(pCap, capsuleHalfSize, capsuleRadius);
        float capInside = step(dCap, 0.0);
        float capEdgeDist = max(-dCap, 0.0);
        float capBezel = max(bezelWidth * 0.55, 4.0);
        float capT = clamp(capEdgeDist / capBezel, 0.0, 1.0);
        float capSlope = (1.0 - capT) * (1.0 - capT) * capInside;
        float2 capNormal = gradRoundedBox(pCap, capsuleHalfSize, capsuleRadius);
        float capBoost = 1.0 + 0.45 * capsulePress;
        offset += -capNormal * (refractionStrength * 0.38 * capSlope * capBoost);
        dispersion += -capNormal * (chromaticAberration * 0.45 * capSlope * capBoost);

        // Sample refracted backdrop with subtle RGB chromatic dispersion at curved rims.
        float2 minUv = float2(1.0, 1.0);
        float2 maxUv = max(size - float2(1.0, 1.0), minUv);
        float2 uvR = clamp(fragCoord + offset + dispersion, minUv, maxUv);
        float2 uvG = clamp(fragCoord + offset, minUv, maxUv);
        float2 uvB = clamp(fragCoord + offset - dispersion, minUv, maxUv);

        float3 col = float3(
            float(content.eval(uvR).r),
            float(content.eval(uvG).g),
            float(content.eval(uvB).b)
        );

        // Vibrancy boost so scrolled colors stay rich through the crystal surface.
        float luma = dot(col, float3(0.2126, 0.7152, 0.0722));
        float sat = mix(1.26, 1.42, isDark);
        col = mix(float3(luma), col, sat);

        // Adaptive translucent glass tint (much clearer than frosted opaque grey).
        float3 darkTint = float3(0.08, 0.09, 0.12);
        float3 lightTint = float3(0.97, 0.98, 1.0);
        float tintAlpha = mix(0.38, 0.28, isDark);
        col = mix(col, mix(lightTint, darkTint, isDark), tintAlpha);

        // Soft upper caustic sheen + subtle bottom depth shadow.
        float normY = clamp(fragCoord.y / max(size.y, 1.0), 0.0, 1.0);
        float topSheen = (1.0 - smoothstep(0.0, 0.42, normY)) * mix(0.24, 0.10, isDark);
        float bottomDepth = smoothstep(0.65, 1.0, normY) * mix(0.05, 0.08, isDark);
        col += float3(topSheen);
        col -= float3(bottomDepth);

        // Directional Fresnel rim light along the curved pill border.
        float2 lightDir = normalize(float2(-0.42, -0.91));
        float rimBand = 1.0 - smoothstep(0.0, max(bezelWidth * 0.24, 2.5), distFromEdge);
        float primarySpec = pow(max(dot(outerNormal, lightDir), 0.0), 1.5);
        float bounceSpec = pow(max(dot(outerNormal, -lightDir), 0.0), 2.2) * 0.48;
        float rimAmbient = mix(0.28, 0.14, isDark);
        float rimStrength = rimBand * (rimAmbient + primarySpec * mix(0.62, 0.52, isDark) + bounceSpec * mix(0.35, 0.28, isDark));
        col += float3(rimStrength);

        // Subtle glass-drop glint along the sliding selection capsule border.
        float capRim = (1.0 - smoothstep(0.0, 3.0, capEdgeDist)) * capInside;
        float capSpec = 0.22 + 0.55 * pow(max(dot(capNormal, lightDir), 0.0), 1.6);
        col += float3(capRim * capSpec * mix(0.26, 0.18, isDark) * capBoost);

        float3 outCol = clamp(col, 0.0, 1.0);
        return half4(half(outCol.r), half(outCol.g), half(outCol.b), half(1.0));
    }
"""

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
private fun buildLiquidGlassRenderEffect(
    shader: RuntimeShader,
    metrics: LiquidGlassMetrics,
    isDark: Boolean,
    capsulePress: Float,
): AndroidRenderEffect {
    shader.setFloatUniform("size", metrics.widthPx, metrics.heightPx)
    shader.setFloatUniform("cornerRadius", metrics.cornerRadiusPx)
    shader.setFloatUniform("bezelWidth", metrics.bezelWidthPx)
    shader.setFloatUniform("refractionStrength", metrics.refractionPx)
    shader.setFloatUniform("chromaticAberration", metrics.chromaticAberrationPx)
    shader.setFloatUniform("isDark", if (isDark) 1f else 0f)
    shader.setFloatUniform("capsuleCenter", metrics.capsuleCenterXPx, metrics.heightPx * 0.5f)
    shader.setFloatUniform(
        "capsuleHalfSize",
        metrics.capsuleWidthPx * 0.5f,
        metrics.capsuleHeightPx * 0.5f,
    )
    shader.setFloatUniform("capsuleRadius", metrics.capsuleCornerRadiusPx)
    shader.setFloatUniform("capsulePress", capsulePress)

    val blurEffect = AndroidRenderEffect.createBlurEffect(
        metrics.blurRadiusPx,
        metrics.blurRadiusPx,
        AndroidShader.TileMode.CLAMP,
    )
    val glassEffect = AndroidRenderEffect.createRuntimeShaderEffect(shader, "content")
    return AndroidRenderEffect.createChainEffect(glassEffect, blurEffect)
}

@RequiresApi(Build.VERSION_CODES.S)
private fun buildFallbackBlurRenderEffect(blurRadiusPx: Float): AndroidRenderEffect {
    val blurEffect = AndroidRenderEffect.createBlurEffect(
        blurRadiusPx,
        blurRadiusPx,
        AndroidShader.TileMode.CLAMP,
    )
    val saturation = AndroidColorMatrix().apply { setSaturation(1.45f) }
    val colorEffect = AndroidRenderEffect.createColorFilterEffect(
        ColorMatrixColorFilter(saturation),
    )
    return AndroidRenderEffect.createChainEffect(colorEffect, blurEffect)
}

/**
 * Records everything drawn by this modifier into [backdropLayer] so the
 * floating glass bar can redraw it refracted and blurred behind itself.
 * The content is still drawn normally on screen.
 */
fun Modifier.recordBackdrop(backdropLayer: GraphicsLayer): Modifier =
    this.drawWithContent {
        backdropLayer.record {
            this@drawWithContent.drawContent()
        }
        drawContent()
    }

/**
 * Floating Liquid Glass bottom navigation: preserves the detached 68dp pill
 * layout and spring-driven selection capsule while rendering real optical
 * edge refraction, chromatic dispersion, backdrop blur, vibrancy, and
 * directional Fresnel specular rim lighting via AGSL RuntimeShader on
 * Android 13+ (API 33+). Falls back to hardware backdrop blur on API 31-32
 * and a polished translucent glass pill on API 26-30.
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
    val density = LocalDensity.current
    val backdropBaseColor = MaterialTheme.colorScheme.background
    var barPosition by remember { mutableStateOf(Offset.Zero) }
    val pillShape = RoundedCornerShape(32.dp)
    val capsuleShape = RoundedCornerShape(26.dp)

    val interactionSources = remember(destinations.size) {
        List(destinations.size) { MutableInteractionSource() }
    }
    val pressedFlags = ArrayList<Boolean>(destinations.size)
    var anyItemPressed = false
    for (i in interactionSources.indices) {
        val isPressed by interactionSources[i].collectIsPressedAsState()
        pressedFlags.add(isPressed)
        if (isPressed) anyItemPressed = true
    }

    val capsuleColor = MaterialTheme.colorScheme.primary.copy(
        alpha = if (isDark) 0.24f else 0.14f,
    )
    val specularRimBrush = remember(isDark) {
        if (isDark) {
            Brush.linearGradient(
                colorStops = arrayOf(
                    0f to Color.White.copy(alpha = 0.42f),
                    0.35f to Color.White.copy(alpha = 0.14f),
                    0.7f to Color.White.copy(alpha = 0.08f),
                    1f to Color.White.copy(alpha = 0.24f),
                ),
            )
        } else {
            Brush.linearGradient(
                colorStops = arrayOf(
                    0f to Color.White.copy(alpha = 0.85f),
                    0.35f to Color.White.copy(alpha = 0.35f),
                    0.7f to Color.Black.copy(alpha = 0.06f),
                    1f to Color.White.copy(alpha = 0.55f),
                ),
            )
        }
    }
    val capsuleRimBrush = remember(isDark) {
        Brush.verticalGradient(
            colorStops = arrayOf(
                0f to Color.White.copy(alpha = if (isDark) 0.34f else 0.65f),
                0.5f to Color.White.copy(alpha = if (isDark) 0.08f else 0.18f),
                1f to Color.White.copy(alpha = if (isDark) 0.18f else 0.32f),
            ),
        )
    }

    val liquidShader = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        remember { runCatching { RuntimeShader(LIQUID_GLASS_AGSL) }.getOrNull() }
    } else {
        null
    }

    val capsulePress by animateFloatAsState(
        targetValue = if (anyItemPressed) 1f else 0f,
        animationSpec = spring(
            dampingRatio = 0.65f,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "liquidCapsulePress",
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
                .shadow(
                    elevation = 20.dp,
                    shape = pillShape,
                    clip = false,
                    ambientColor = Color.Black.copy(alpha = if (isDark) 0.70f else 0.20f),
                    spotColor = Color.Black.copy(alpha = if (isDark) 0.85f else 0.26f),
                )
                .clip(pillShape),
        ) {
            val itemCount = destinations.size.coerceAtLeast(1)
            val itemWidth = maxWidth / itemCount
            val capsuleOffset by animateDpAsState(
                targetValue = itemWidth * selectedIndex,
                animationSpec = spring(
                    dampingRatio = 0.72f,
                    stiffness = Spring.StiffnessMediumLow,
                ),
                label = "glassCapsuleOffset",
            )

            val metrics = with(density) {
                computeLiquidGlassMetrics(
                    widthPx = maxWidth.toPx(),
                    heightPx = maxHeight.toPx(),
                    density = this.density,
                    capsuleOffsetPx = capsuleOffset.toPx(),
                    itemWidthPx = itemWidth.toPx(),
                )
            }

            // Real optical backdrop layer: never mutates backdropLayer itself,
            // applying the chained RenderEffect directly on this clipped glass node.
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val composeRenderEffect = when {
                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && liquidShader != null -> {
                        buildLiquidGlassRenderEffect(
                            shader = liquidShader,
                            metrics = metrics,
                            isDark = isDark,
                            capsulePress = capsulePress,
                        ).asComposeRenderEffect()
                    }
                    else -> {
                        buildFallbackBlurRenderEffect(metrics.blurRadiusPx * 1.4f)
                            .asComposeRenderEffect()
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            renderEffect = composeRenderEffect
                            clip = true
                            shape = pillShape
                        }
                        .drawBehind {
                            drawRect(backdropBaseColor)
                            withTransform({
                                translate(-barPosition.x, -barPosition.y)
                            }) {
                                drawLayer(backdropLayer)
                            }
                        },
                )
            }

            // On API 33+ with active AGSL shader, the shader already applies adaptive tint,
            // caustic sheen, and Fresnel rim; add only a crisp specular hairline border.
            // On older APIs (or if shader init falls back), render tint + sheen + rim in Compose.
            val overlayModifier = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && liquidShader != null) {
                Modifier
                    .fillMaxSize()
                    .border(width = 0.75.dp, brush = specularRimBrush, shape = pillShape)
            } else {
                val fallbackTint = if (isDark) Color(0xFF14161C).copy(alpha = 0.52f)
                else Color.White.copy(alpha = 0.62f)
                Modifier
                    .fillMaxSize()
                    .background(fallbackTint)
                    .background(
                        Brush.verticalGradient(
                            colorStops = arrayOf(
                                0f to Color.White.copy(alpha = if (isDark) 0.18f else 0.45f),
                                0.38f to Color.Transparent,
                                1f to Color.Black.copy(alpha = if (isDark) 0.12f else 0.04f),
                            ),
                        ),
                    )
                    .border(width = 1.dp, brush = specularRimBrush, shape = pillShape)
            }
            Box(modifier = overlayModifier)

            // Sliding liquid selection capsule with elastic press expansion and specular rim.
            val capsuleScaleX = 1f + 0.04f * capsulePress
            val capsuleScaleY = 1f + 0.06f * capsulePress
            Box(
                modifier = Modifier
                    .offset(x = capsuleOffset)
                    .width(itemWidth)
                    .fillMaxHeight()
                    .padding(horizontal = 6.dp, vertical = 7.dp)
                    .graphicsLayer {
                        scaleX = capsuleScaleX
                        scaleY = capsuleScaleY
                    }
                    .clip(capsuleShape)
                    .background(capsuleColor)
                    .background(
                        Brush.verticalGradient(
                            colorStops = arrayOf(
                                0f to Color.White.copy(alpha = if (isDark) 0.18f else 0.42f),
                                0.55f to Color.Transparent,
                                1f to Color.White.copy(alpha = if (isDark) 0.06f else 0.16f),
                            ),
                        ),
                    )
                    .border(
                        width = 0.75.dp,
                        brush = capsuleRimBrush,
                        shape = capsuleShape,
                    ),
            )

            Row(modifier = Modifier.fillMaxSize()) {
                destinations.forEachIndexed { index, destination ->
                    val selected = index == selectedIndex
                    val interactionSource = interactionSources[index]
                    val pressed = pressedFlags[index]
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
