package com.mss.mimesis.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.foundation.text.appendInlineContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.PlaceholderVerticalAlign
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isSpecified
import androidx.compose.ui.unit.sp

/**
 * Student-facing text with native LaTeX rendering.
 *
 * Drop-in replacement for [Text] wherever lesson content is shown (lesson
 * body, flashcards, questions, mind map, simulado, past exams): `$...$`
 * renders inline, `$$...$$` as a centered display formula, `**bold**` keeps
 * working (including concept links), and prices such as `R$ 100,00` stay
 * literal. Simple formulas become styled text spans (superscripts,
 * subscripts, Greek letters, symbols); complex ones (fractions, roots,
 * sums, vectors) become inline Compose content sized to the current font,
 * so theme colors and the A-/A+ reading size apply automatically and no
 * WebView is involved. Invalid formulas degrade to readable plain text.
 */
@Composable
fun MathText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = LocalTextStyle.current,
    color: Color = Color.Unspecified,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    boldColor: Color? = null,
    linkColor: Color? = null,
    isConceptWithLesson: ((String) -> Boolean)? = null,
    onConceptClick: ((String) -> Unit)? = null,
) {
    val segments = remember(text) { parseInlineSegments(text) }
    val effectiveColor = if (color == Color.Unspecified) LocalContentColor.current else color
    val fontSizeSp = if (style.fontSize.isSpecified) style.fontSize.value else 16f

    if (segments.none { it is InlineSegment.Math && it.display }) {
        InlineMathText(
            segments = segments,
            modifier = modifier,
            style = style,
            color = effectiveColor,
            fontSizeSp = fontSizeSp,
            textAlign = textAlign,
            maxLines = maxLines,
            overflow = overflow,
            softWrap = softWrap,
            boldColor = boldColor,
            linkColor = linkColor,
            isConceptWithLesson = isConceptWithLesson,
            onConceptClick = onConceptClick,
        )
        return
    }

    // Mixed prose with display formulas: stack inline runs and formulas.
    val chunks = remember(segments) {
        val grouped = mutableListOf<List<InlineSegment>>()
        var inlineRun = mutableListOf<InlineSegment>()
        fun flushInline() {
            val run = inlineRun.filterNot {
                it is InlineSegment.Text && it.text.isBlank()
            }
            if (run.isNotEmpty()) grouped.add(run)
            inlineRun = mutableListOf()
        }
        for (segment in segments) {
            if (segment is InlineSegment.Math && segment.display) {
                flushInline()
                grouped.add(listOf(segment))
            } else {
                inlineRun.add(segment)
            }
        }
        flushInline()
        grouped
    }
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = when (textAlign) {
            TextAlign.Center -> Alignment.CenterHorizontally
            TextAlign.End, TextAlign.Right -> Alignment.End
            else -> Alignment.Start
        },
    ) {
        for (chunk in chunks) {
            val display = chunk.singleOrNull() as? InlineSegment.Math
            if (display != null && display.display) {
                DisplayMath(
                    latex = display.latex,
                    fontSizeSp = fontSizeSp,
                    color = effectiveColor,
                    bold = display.bold,
                    modifier = Modifier.fillMaxWidth(),
                )
            } else {
                InlineMathText(
                    segments = chunk,
                    modifier = Modifier.fillMaxWidth(),
                    style = style,
                    color = effectiveColor,
                    fontSizeSp = fontSizeSp,
                    textAlign = textAlign,
                    maxLines = maxLines,
                    overflow = overflow,
                    softWrap = softWrap,
                    boldColor = boldColor,
                    linkColor = linkColor,
                    isConceptWithLesson = isConceptWithLesson,
                    onConceptClick = onConceptClick,
                )
            }
        }
    }
}

/** Centered display formula (`$$...$$`); scrolls sideways when too wide. */
@Composable
fun DisplayMath(
    latex: String,
    fontSizeSp: Float,
    color: Color,
    bold: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val node = remember(latex) { parseLatex(latex) }
    val description = remember(latex) { latexToPlainText(latex) }
    BoxWithConstraints(modifier = modifier) {
        val viewportWidth = if (maxWidth == Dp.Infinity) 0.dp else maxWidth
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .semantics { contentDescription = description },
        ) {
            Box(
                modifier = Modifier
                    .widthIn(min = viewportWidth)
                    .padding(horizontal = 4.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center,
            ) {
                MathNodeView(
                    node = node,
                    fontSizeSp = fontSizeSp * 1.12f,
                    color = color,
                    bold = bold,
                )
            }
        }
    }
}

@Composable
private fun InlineMathText(
    segments: List<InlineSegment>,
    modifier: Modifier,
    style: TextStyle,
    color: Color,
    fontSizeSp: Float,
    textAlign: TextAlign?,
    maxLines: Int,
    overflow: TextOverflow,
    softWrap: Boolean,
    boldColor: Color?,
    linkColor: Color?,
    isConceptWithLesson: ((String) -> Boolean)?,
    onConceptClick: ((String) -> Unit)?,
) {
    val currentOnConceptClick by rememberUpdatedState(onConceptClick)
    val parsedMath = remember(segments) {
        segments.filterIsInstance<InlineSegment.Math>()
            .associate { it.latex to parseLatex(it.latex) }
    }
    val hasMath = parsedMath.isNotEmpty()
    val hasComplexMath = parsedMath.values.any { !it.isSimpleMath() }

    val (annotated, inlineContent) = remember(
        segments, parsedMath, fontSizeSp, color, boldColor, linkColor,
        isConceptWithLesson, currentOnConceptClick != null,
    ) {
        val content = mutableMapOf<String, InlineTextContent>()
        var complexIndex = 0
        val text = buildAnnotatedString {
            for (segment in segments) {
                when (segment) {
                    is InlineSegment.Text -> {
                        val concept = segment.bold &&
                            isConceptWithLesson?.invoke(segment.text) == true &&
                            currentOnConceptClick != null
                        if (concept) {
                            val term = segment.text
                            val link = LinkAnnotation.Clickable(
                                tag = "CONCEPT_WIKI",
                                styles = TextLinkStyles(
                                    style = SpanStyle(
                                        color = linkColor ?: boldColor ?: color,
                                        fontWeight = FontWeight.Bold,
                                        textDecoration = TextDecoration.Underline,
                                    ),
                                ),
                                linkInteractionListener = {
                                    currentOnConceptClick?.invoke(term)
                                },
                            )
                            withLink(link) { append(segment.text) }
                        } else if (segment.bold) {
                            withStyle(
                                SpanStyle(
                                    color = boldColor ?: color,
                                    fontWeight = FontWeight.SemiBold,
                                ),
                            ) { append(segment.text) }
                        } else {
                            append(segment.text)
                        }
                    }
                    is InlineSegment.Math -> {
                        val node = parsedMath[segment.latex] ?: parseLatex(segment.latex)
                        if (node.isSimpleMath()) {
                            appendMathSpans(
                                node = node,
                                fontSizeSp = fontSizeSp,
                                color = if (segment.bold) boldColor ?: color else color,
                                bold = segment.bold,
                                scale = 1f,
                                baselineShift = null,
                            )
                        } else {
                            val id = "math_${complexIndex++}"
                            val (widthEm, heightEm) = node.estimateSizeEm()
                            val plain = latexToPlainText(segment.latex)
                            content[id] = InlineTextContent(
                                placeholder = Placeholder(
                                    width = (widthEm * fontSizeSp * 1.06f + 2f).sp,
                                    height = (heightEm * fontSizeSp).sp,
                                    placeholderVerticalAlign = PlaceholderVerticalAlign.TextCenter,
                                ),
                                alternateText = plain,
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    MathNodeView(
                                        node = node,
                                        fontSizeSp = fontSizeSp,
                                        color = if (segment.bold) boldColor ?: color else color,
                                        bold = segment.bold,
                                    )
                                }
                            }
                            appendInlineContent(id, plain)
                        }
                    }
                }
            }
        }
        text to content
    }

    // Tall inline formulas (fractions, sums) need line room so they are not
    // clipped; simple scripts need a little headroom for superscripts.
    val effectiveStyle = when {
        hasComplexMath -> style.copy(
            lineHeight = maxOf(
                if (style.lineHeight.isSpecified) style.lineHeight.value else 0f,
                fontSizeSp * 1.95f,
            ).sp,
        )
        hasMath -> style.copy(
            lineHeight = maxOf(
                if (style.lineHeight.isSpecified) style.lineHeight.value else 0f,
                fontSizeSp * 1.38f,
            ).sp,
        )
        else -> style
    }

    Text(
        text = annotated,
        modifier = modifier,
        color = color,
        style = effectiveStyle,
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow,
        softWrap = softWrap,
        inlineContent = inlineContent,
    )
}

/** Appends a simple math node as styled spans (scripts via baseline shift). */
private fun AnnotatedString.Builder.appendMathSpans(
    node: MathNode,
    fontSizeSp: Float,
    color: Color,
    bold: Boolean,
    scale: Float,
    baselineShift: BaselineShift?,
) {
    when (node) {
        is MathNode.Run -> withStyle(
            SpanStyle(
                color = color,
                fontSize = (fontSizeSp * scale).sp,
                fontStyle = if (node.italic) FontStyle.Italic else FontStyle.Normal,
                fontWeight = if (bold || node.bold) FontWeight.SemiBold else null,
                baselineShift = baselineShift,
            ),
        ) { append(node.text) }
        is MathNode.Space -> withStyle(
            SpanStyle(
                color = color,
                fontSize = (fontSizeSp * scale).sp,
                baselineShift = baselineShift,
            ),
        ) {
            append(
                when {
                    node.widthEm >= 0.9f -> "\u2003" // em space
                    node.widthEm >= 0.45f -> "\u2002" // en space
                    else -> "\u2009" // thin space
                },
            )
        }
        is MathNode.Row -> node.children.forEach {
            appendMathSpans(it, fontSizeSp, color, bold, scale, baselineShift)
        }
        is MathNode.Script -> {
            appendMathSpans(node.base, fontSizeSp, color, bold, scale, baselineShift)
            node.superscript?.let {
                appendMathSpans(
                    it, fontSizeSp, color, bold,
                    scale * 0.72f, BaselineShift.Superscript,
                )
            }
            node.subscript?.let {
                appendMathSpans(
                    it, fontSizeSp, color, bold,
                    scale * 0.72f, BaselineShift.Subscript,
                )
            }
        }
        // Complex nodes inside a span context degrade to readable text.
        else -> withStyle(
            SpanStyle(
                color = color,
                fontSize = (fontSizeSp * scale).sp,
                baselineShift = baselineShift,
            ),
        ) { append(nodePlainText(node)) }
    }
}

private fun nodePlainText(node: MathNode): String = when (node) {
    is MathNode.Run -> node.text
    is MathNode.Space -> " "
    is MathNode.Row -> node.children.joinToString("") { nodePlainText(it) }
    is MathNode.Fraction -> "(${nodePlainText(node.numerator)})/(${nodePlainText(node.denominator)})"
    is MathNode.Sqrt -> "√(${nodePlainText(node.radicand)})"
    is MathNode.Script -> buildString {
        append(nodePlainText(node.base))
        node.superscript?.let { append("^").append(nodePlainText(it).trim()) }
        node.subscript?.let { append("_").append(nodePlainText(it).trim()) }
    }
    is MathNode.BigOp -> node.symbol
    is MathNode.Accent -> nodePlainText(node.base)
}

/** Renders a math node tree as composables (display and complex inline). */
@Composable
fun MathNodeView(
    node: MathNode,
    fontSizeSp: Float,
    color: Color,
    bold: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    fun em(value: Float) = with(density) { (value * fontSizeSp).sp.toDp() }

    when (node) {
        is MathNode.Row -> {
            // Group consecutive simple children into single text spans so the
            // baseline stays natural; complex children render as composables.
            val chunks = run {
                val grouped = mutableListOf<MathNode>()
                var simpleRun = mutableListOf<MathNode>()
                fun flushSimple() {
                    if (simpleRun.isNotEmpty()) {
                        grouped.add(MathNode.Row(simpleRun.toList()))
                        simpleRun = mutableListOf()
                    }
                }
                for (child in node.children) {
                    if (child.isSimpleMath()) {
                        simpleRun.add(child)
                    } else {
                        flushSimple()
                        grouped.add(child)
                    }
                }
                flushSimple()
                grouped
            }
            Row(
                modifier = modifier,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                for (chunk in chunks) {
                    if (chunk.isSimpleMath()) {
                        Text(
                            text = buildAnnotatedString {
                                appendMathSpans(chunk, fontSizeSp, color, bold, 1f, null)
                            },
                            style = TextStyle(
                                fontSize = fontSizeSp.sp,
                                lineHeight = (fontSizeSp * 1.18f).sp,
                            ),
                            color = color,
                            maxLines = 1,
                            softWrap = false,
                        )
                    } else {
                        MathNodeView(chunk, fontSizeSp, color, bold)
                    }
                }
            }
        }

        is MathNode.Run, is MathNode.Space, is MathNode.Script -> {
            if (node.isSimpleMath()) {
                Text(
                    text = buildAnnotatedString {
                        appendMathSpans(node, fontSizeSp, color, bold, 1f, null)
                    },
                    modifier = modifier,
                    style = TextStyle(
                        fontSize = fontSizeSp.sp,
                        lineHeight = (fontSizeSp * 1.18f).sp,
                    ),
                    color = color,
                    maxLines = 1,
                    softWrap = false,
                )
            } else {
                // Script over a complex base, e.g. \dfrac{a}{b}^2.
                val script = node as MathNode.Script
                Row(
                    modifier = modifier,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    MathNodeView(script.base, fontSizeSp, color, bold)
                    ScriptColumn(script.superscript, script.subscript, fontSizeSp, color, bold)
                }
            }
        }

        is MathNode.Fraction -> Column(
            modifier = modifier
                .width(IntrinsicSize.Max)
                .padding(horizontal = em(0.10f)),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = em(0.14f)),
                contentAlignment = Alignment.Center,
            ) {
                MathNodeView(node.numerator, fontSizeSp * 0.88f, color, bold)
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(color),
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = em(0.14f)),
                contentAlignment = Alignment.Center,
            ) {
                MathNodeView(node.denominator, fontSizeSp * 0.88f, color, bold)
            }
        }

        is MathNode.Sqrt -> Row(
            modifier = modifier,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            node.index?.let { index ->
                Box(modifier = Modifier.offset(y = -em(0.34f))) {
                    MathNodeView(index, fontSizeSp * 0.62f, color, bold)
                }
            }
            Text(
                text = "√",
                style = TextStyle(
                    fontSize = (fontSizeSp * 1.18f).sp,
                    lineHeight = (fontSizeSp * 1.18f).sp,
                ),
                color = color,
                maxLines = 1,
                softWrap = false,
            )
            Column(modifier = Modifier.width(IntrinsicSize.Max)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(color),
                )
                Box(
                    modifier = Modifier.padding(top = em(0.06f), end = em(0.10f)),
                ) {
                    MathNodeView(node.radicand, fontSizeSp, color, bold)
                }
            }
        }

        is MathNode.BigOp -> Column(
            modifier = modifier.width(IntrinsicSize.Max),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            node.superscript?.let {
                MathNodeView(it, fontSizeSp * 0.70f, color, bold)
            }
            Text(
                text = node.symbol,
                style = TextStyle(
                    fontSize = (fontSizeSp * 1.35f).sp,
                    lineHeight = (fontSizeSp * 1.30f).sp,
                ),
                color = color,
                maxLines = 1,
                softWrap = false,
            )
            node.subscript?.let {
                MathNodeView(it, fontSizeSp * 0.70f, color, bold)
            }
        }

        is MathNode.Accent -> {
            if (node.accent == "underline") {
                Column(
                    modifier = modifier.width(IntrinsicSize.Max),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    MathNodeView(node.base, fontSizeSp, color, bold)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(color),
                    )
                }
            } else {
                Column(
                    modifier = modifier.width(IntrinsicSize.Max),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    if (node.accent == "overline") {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .background(color),
                        )
                    } else {
                        Text(
                            modifier = Modifier.offset(y = em(0.16f)),
                            text = accentGlyph(node.accent),
                            style = TextStyle(
                                fontSize = (fontSizeSp * 0.82f).sp,
                                lineHeight = (fontSizeSp * 0.72f).sp,
                                fontWeight = if (bold) FontWeight.SemiBold else null,
                            ),
                            color = color,
                            maxLines = 1,
                            softWrap = false,
                        )
                    }
                    MathNodeView(node.base, fontSizeSp, color, bold)
                }
            }
        }
    }
}

@Composable
private fun ScriptColumn(
    superscript: MathNode?,
    subscript: MathNode?,
    fontSizeSp: Float,
    color: Color,
    bold: Boolean,
) {
    val density = LocalDensity.current
    Column {
        if (superscript != null) {
            MathNodeView(superscript, fontSizeSp * 0.72f, color, bold)
        } else {
            Spacer(modifier = Modifier.height(with(density) { (fontSizeSp * 0.55f).sp.toDp() }))
        }
        if (subscript != null) {
            MathNodeView(subscript, fontSizeSp * 0.72f, color, bold)
        } else {
            Spacer(modifier = Modifier.height(with(density) { (fontSizeSp * 0.55f).sp.toDp() }))
        }
    }
}

private fun accentGlyph(accent: String): String = when (accent) {
    "vec" -> "→"
    "hat", "widehat" -> "ˆ"
    "bar" -> "¯"
    "tilde", "widetilde" -> "˜"
    "dot" -> "˙"
    "ddot" -> "¨"
    "check" -> "ˇ"
    "breve" -> "˘"
    "acute" -> "´"
    "grave" -> "`"
    else -> "ˆ"
}
