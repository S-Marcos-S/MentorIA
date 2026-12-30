package com.mss.mimesis

import com.mss.mimesis.ui.components.InlineSegment
import com.mss.mimesis.ui.components.MathNode
import com.mss.mimesis.ui.components.estimateSizeEm
import com.mss.mimesis.ui.components.isSimpleMath
import com.mss.mimesis.ui.components.latexToPlainText
import com.mss.mimesis.ui.components.parseEditorialMarkdown
import com.mss.mimesis.ui.components.MarkdownBlock
import com.mss.mimesis.ui.components.parseInlineSegments
import com.mss.mimesis.ui.components.parseLatex
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MathTextParserTest {

    @Test
    fun inlineMathInsideProse() {
        val segments = parseInlineSegments(
            "A pressão osmótica ($\\Pi = M \\cdot R \\cdot T \\cdot i$) depende das partículas.",
        )
        val math = segments.filterIsInstance<InlineSegment.Math>()
        assertEquals(1, math.size)
        assertEquals("\\Pi = M \\cdot R \\cdot T \\cdot i", math[0].latex)
        assertFalse(math[0].display)
    }

    @Test
    fun displayMathSegment() {
        val segments = parseInlineSegments("Antes\n$$\\Pi = M \\cdot R$$\nDepois")
        val math = segments.filterIsInstance<InlineSegment.Math>()
        assertEquals(1, math.size)
        assertTrue(math[0].display)
    }

    @Test
    fun pricesAreNotMath() {
        val segments = parseInlineSegments(
            "Custava R$ 100,00 e passou para R$ 110,00 com desconto.",
        )
        assertTrue(segments.none { it is InlineSegment.Math })
        assertEquals(
            "Custava R$ 100,00 e passou para R$ 110,00 com desconto.",
            segments.filterIsInstance<InlineSegment.Text>().joinToString("") { it.text },
        )
    }

    @Test
    fun boldContainingMathKeepsBoth() {
        val segments = parseInlineSegments("**3 $\\text{Na}^+$ para fora** e **2 $\\text{K}^+$ dentro**")
        val math = segments.filterIsInstance<InlineSegment.Math>()
        assertEquals(2, math.size)
        assertTrue(math.all { it.bold })
        assertTrue(
            segments.filterIsInstance<InlineSegment.Text>()
                .any { it.bold && it.text.contains("para fora") },
        )
    }

    @Test
    fun unclosedMathStaysLiteral() {
        val segments = parseInlineSegments("Valor \$x sem fechar")
        assertTrue(segments.none { it is InlineSegment.Math })
    }

    @Test
    fun greekAndOperatorsBecomeSymbols() {
        assertEquals("Π = M · R · T · i", latexToPlainText("\\Pi = M \\cdot R \\cdot T \\cdot i"))
        assertEquals("i ≈ 2", latexToPlainText("i \\approx 2"))
        assertEquals("Δs = s − s_0", latexToPlainText("\\Delta s = s - s_{0}"))
    }

    @Test
    fun textCommandAndScripts() {
        assertEquals("0,1 mol/L", latexToPlainText("0,1\\text{ mol/L}"))
        assertEquals("Na^+", latexToPlainText("\\text{Na}^+"))
        assertEquals("Ca^(2+)", latexToPlainText("\\text{Ca}^{2+}"))
        assertEquals("F_1", latexToPlainText("F_1"))
    }

    @Test
    fun fractionSqrtAndSumAreComplexNodes() {
        val fraction = parseLatex("\\dfrac{\\Delta s}{\\Delta t}")
        assertFalse(fraction.isSimpleMath())
        assertEquals("(Δs)/(Δt)", latexToPlainText("\\dfrac{\\Delta s}{\\Delta t}"))

        val root = parseLatex("\\sqrt{x^2 + y^2}")
        assertFalse(root.isSimpleMath())

        val sum = parseLatex("\\sum_{i=1}^{n} x_i")
        assertFalse(sum.isSimpleMath())
        val (width, height) = sum.estimateSizeEm()
        assertTrue(width > 0f && height > 1.5f)
    }

    @Test
    fun simpleFormulasRenderAsSpans() {
        assertTrue(parseLatex("\\Pi").isSimpleMath())
        assertTrue(parseLatex("v_{m} = v_0 + a \\cdot t").isSimpleMath())
        assertTrue(parseLatex("\\text{Na}^+").isSimpleMath())
    }

    @Test
    fun vectorIsAccentNode() {
        val node = parseLatex("\\vec{v}")
        assertFalse(node.isSimpleMath())
        assertEquals("v", latexToPlainText("\\vec{v}"))
    }

    @Test
    fun invalidLatexDegradesToReadableText() {
        // Unknown command with argument renders the argument.
        assertEquals("x", latexToPlainText("\\unknowncmd{x}"))
        // Unbalanced braces never throw.
        val node = parseLatex("\\dfrac{a}{b")
        assertTrue(node is MathNode.Row || node is MathNode.Fraction || node is MathNode.Run)
    }

    @Test
    fun markdownDisplayMathBlock() {
        val md = """
            ## Pressão Osmótica (${'$'}\Pi${'$'})

            ${'$'}${'$'}\Pi = M \cdot R \cdot T \cdot i${'$'}${'$'}

            Em que ${'$'}M${'$'} é a molaridade.
        """.trimIndent()
        val blocks = parseEditorialMarkdown(md)
        assertTrue(blocks[0] is MarkdownBlock.Heading)
        val mathBlock = blocks.filterIsInstance<MarkdownBlock.MathBlock>()
        assertEquals(1, mathBlock.size)
        assertEquals("\\Pi = M \\cdot R \\cdot T \\cdot i", mathBlock[0].latex)
    }

    @Test
    fun markdownMultilineDisplayMathBlock() {
        val md = "Intro\n\n\$\$\nx = \\dfrac{a}{b}\n\$\$\n\nFim"
        val blocks = parseEditorialMarkdown(md)
        val mathBlock = blocks.filterIsInstance<MarkdownBlock.MathBlock>()
        assertEquals(1, mathBlock.size)
        assertEquals("x = \\dfrac{a}{b}", mathBlock[0].latex)
    }
}
