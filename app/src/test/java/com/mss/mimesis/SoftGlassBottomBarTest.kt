package com.mss.mimesis

import com.mss.mimesis.ui.components.computeLiquidGlassMetrics
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SoftGlassBottomBarTest {

    @Test
    fun `liquid glass metrics stay positive and clamped on standard phone pill`() {
        val metrics = computeLiquidGlassMetrics(
            widthPx = 960f,
            heightPx = 204f,
            density = 3f,
            capsuleOffsetPx = 240f,
            itemWidthPx = 240f,
        )

        assertEquals(960f, metrics.widthPx, 0.01f)
        assertEquals(204f, metrics.heightPx, 0.01f)
        assertTrue(metrics.cornerRadiusPx <= metrics.heightPx * 0.5f)
        assertTrue(metrics.bezelWidthPx > 0f && metrics.bezelWidthPx < metrics.heightPx * 0.5f)
        assertTrue(metrics.refractionPx > 0f)
        assertTrue(metrics.chromaticAberrationPx > 0f)
        assertTrue(metrics.blurRadiusPx > 0f)
        assertEquals(360f, metrics.capsuleCenterXPx, 0.01f)
        assertTrue(metrics.capsuleWidthPx > 0f && metrics.capsuleWidthPx < 240f)
        assertTrue(metrics.capsuleHeightPx > 0f && metrics.capsuleHeightPx < metrics.heightPx)
    }

    @Test
    fun `liquid glass metrics handle zero layout dimensions safely without NaN`() {
        val metrics = computeLiquidGlassMetrics(
            widthPx = 0f,
            heightPx = 0f,
            density = 0f,
            capsuleOffsetPx = -50f,
            itemWidthPx = 0f,
        )

        assertTrue(metrics.widthPx >= 2f)
        assertTrue(metrics.heightPx >= 2f)
        assertTrue(metrics.cornerRadiusPx > 0f)
        assertTrue(metrics.bezelWidthPx > 0f)
        assertTrue(metrics.capsuleWidthPx >= 8f)
        assertTrue(metrics.capsuleHeightPx >= 8f)
        assertTrue(!metrics.capsuleCenterXPx.isNaN())
    }

    @Test
    fun `capsule center stays clamped inside pill bounds during spring overshoot`() {
        val metrics = computeLiquidGlassMetrics(
            widthPx = 960f,
            heightPx = 204f,
            density = 3f,
            capsuleOffsetPx = 900f,
            itemWidthPx = 240f,
        )

        val maxCenter = metrics.widthPx - metrics.capsuleWidthPx * 0.5f
        assertTrue(metrics.capsuleCenterXPx <= maxCenter + 0.01f)
        assertTrue(metrics.capsuleCenterXPx >= metrics.capsuleWidthPx * 0.5f - 0.01f)
    }
}
