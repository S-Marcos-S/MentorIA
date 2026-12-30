package com.mss.mimesis.ui.components

/**
 * Pure-Kotlin LaTeX parsing for student-facing content.
 *
 * Content uses LaTeX as the official formula format: `$...$` inline and
 * `$$...$$` as a display block. This parser turns a formula into a small
 * node tree that [MathText] renders natively in Compose (no WebView, no
 * external dependency), so formulas follow the app theme, font and the
 * A-/A+ reading size, and work fully offline.
 *
 * The parser is deliberately tolerant: unknown commands degrade to their
 * argument or their name, and anything unparseable falls back to readable
 * plain text. A malformed formula must never crash a screen.
 */

// ---------------------------------------------------------------------------
// Inline segmentation of mixed prose: plain text, **bold** and $math$.
// ---------------------------------------------------------------------------

sealed interface InlineSegment {
    data class Text(val text: String, val bold: Boolean = false) : InlineSegment
    data class Math(val latex: String, val display: Boolean, val bold: Boolean = false) : InlineSegment
}

/**
 * Splits [raw] into text / bold / math segments.
 *
 * A `$` only opens math when it is not glued to a preceding letter or digit
 * (so prices such as `R$ 100,00` stay literal), is not followed by a space,
 * and has a closing `$` on the same line whose content does not end with a
 * space. `$$...$$` may span lines. Unclosed delimiters stay literal text.
 */
fun parseInlineSegments(raw: String): List<InlineSegment> {
    val segments = mutableListOf<InlineSegment>()
    val buffer = StringBuilder()
    var bold = false

    fun flush() {
        if (buffer.isNotEmpty()) {
            segments.add(InlineSegment.Text(buffer.toString(), bold))
            buffer.clear()
        }
    }

    var i = 0
    while (i < raw.length) {
        val c = raw[i]
        when {
            // Escaped dollar stays a literal dollar sign.
            c == '\\' && i + 1 < raw.length && raw[i + 1] == '$' -> {
                buffer.append('$')
                i += 2
            }

            // Bold toggle; only when a closing pair exists (or we are closing).
            c == '*' && i + 1 < raw.length && raw[i + 1] == '*' &&
                (bold || raw.indexOf("**", i + 2) >= 0) -> {
                flush()
                bold = !bold
                i += 2
            }

            c == '$' && (i == 0 || !raw[i - 1].isLetterOrDigit()) -> {
                if (raw.startsWith("$$", i)) {
                    val close = raw.indexOf("$$", i + 2)
                    val content = if (close >= 0) raw.substring(i + 2, close).trim() else ""
                    if (close >= 0 && content.isNotEmpty()) {
                        flush()
                        segments.add(InlineSegment.Math(content, display = true, bold = bold))
                        i = close + 2
                    } else {
                        buffer.append("$$")
                        i += 2
                    }
                } else {
                    val close = findInlineMathClose(raw, i)
                    if (close > i + 1) {
                        flush()
                        segments.add(
                            InlineSegment.Math(
                                latex = raw.substring(i + 1, close).trim(),
                                display = false,
                                bold = bold,
                            ),
                        )
                        i = close + 1
                    } else {
                        buffer.append('$')
                        i += 1
                    }
                }
            }

            else -> {
                buffer.append(c)
                i += 1
            }
        }
    }
    flush()
    return segments
}

/** Index of the closing `$` for an inline formula opened at [open], or -1. */
private fun findInlineMathClose(raw: String, open: Int): Int {
    if (open + 1 >= raw.length) return -1
    val first = raw[open + 1]
    if (first == ' ' || first == '\n' || first == '$') return -1
    var j = open + 1
    while (j < raw.length) {
        val c = raw[j]
        if (c == '\n') return -1
        if (c == '$') {
            val content = raw.substring(open + 1, j)
            // "$5 and $10" is a price range, not math: content ending in a
            // space (or empty) is not a formula.
            if (content.isEmpty() || content.last() == ' ') return -1
            return j
        }
        j += 1
    }
    return -1
}

// ---------------------------------------------------------------------------
// Math node tree.
// ---------------------------------------------------------------------------

sealed interface MathNode {
    data class Row(val children: List<MathNode>) : MathNode
    data class Run(val text: String, val italic: Boolean = false, val bold: Boolean = false) : MathNode
    data class Fraction(val numerator: MathNode, val denominator: MathNode) : MathNode
    data class Sqrt(val index: MathNode?, val radicand: MathNode) : MathNode
    data class Script(
        val base: MathNode,
        val superscript: MathNode? = null,
        val subscript: MathNode? = null,
    ) : MathNode

    /** Large operator (sum, product, integral) with limits above/below. */
    data class BigOp(
        val symbol: String,
        val superscript: MathNode? = null,
        val subscript: MathNode? = null,
    ) : MathNode

    /** Accent over a base: vec, hat, bar, dot, tilde, overline, underline. */
    data class Accent(val base: MathNode, val accent: String) : MathNode
    data class Space(val widthEm: Float) : MathNode
}

/** Parses [latex] into a node tree; never throws. */
fun parseLatex(latex: String): MathNode =
    runCatching { LatexParser(latex).parseTopLevel() }
        .getOrElse { MathNode.Run(latexToPlainText(latex)) }

/** True when the node can be drawn as styled text spans inside a paragraph. */
fun MathNode.isSimpleMath(): Boolean = when (this) {
    is MathNode.Run, is MathNode.Space -> true
    is MathNode.Row -> children.all { it.isSimpleMath() }
    is MathNode.Script ->
        base.isSimpleMath() &&
            (superscript?.isSimpleMath() ?: true) &&
            (subscript?.isSimpleMath() ?: true)
    else -> false
}

/** Readable plain-text form of a formula, for fallback and accessibility. */
fun latexToPlainText(latex: String): String {
    val node = runCatching { LatexParser(latex).parseTopLevel() }.getOrNull()
        ?: return latex.replace("\\", "").replace("{", "").replace("}", "").trim()
    return nodeToPlainText(node).replace(Regex("\\s+"), " ").trim()
}

private fun nodeToPlainText(node: MathNode): String = when (node) {
    is MathNode.Run -> node.text
    is MathNode.Space -> " "
    is MathNode.Row -> node.children.joinToString("") { nodeToPlainText(it) }
    is MathNode.Fraction ->
        "(${nodeToPlainText(node.numerator)})/(${nodeToPlainText(node.denominator)})"
    is MathNode.Sqrt -> "√(${nodeToPlainText(node.radicand)})"
    is MathNode.Script -> buildString {
        append(nodeToPlainText(node.base))
        node.superscript?.let { append("^").append(scriptPlain(it)) }
        node.subscript?.let { append("_").append(scriptPlain(it)) }
    }
    is MathNode.BigOp -> buildString {
        append(node.symbol)
        node.subscript?.let { append("_").append(scriptPlain(it)) }
        node.superscript?.let { append("^").append(scriptPlain(it)) }
    }
    is MathNode.Accent -> nodeToPlainText(node.base)
}

private fun scriptPlain(node: MathNode): String {
    val text = nodeToPlainText(node).trim()
    return if (text.length <= 1) text else "($text)"
}

/**
 * Rough size of a node in em units (width to height), used to reserve the
 * inline placeholder for complex formulas inside a paragraph. Slightly
 * generous so glyphs are never clipped.
 */
fun MathNode.estimateSizeEm(): Pair<Float, Float> = when (this) {
    is MathNode.Run -> text.sumOf { charWidthEm(it).toDouble() }.toFloat() *
        (if (bold) 1.06f else 1f) to 1.15f
    is MathNode.Space -> widthEm to 1.15f
    is MathNode.Row -> {
        var width = 0f
        var height = 1.15f
        for (child in children) {
            val (w, h) = child.estimateSizeEm()
            width += w
            height = maxOf(height, h)
        }
        width to height
    }
    is MathNode.Fraction -> {
        val (nw, nh) = numerator.estimateSizeEm()
        val (dw, dh) = denominator.estimateSizeEm()
        (maxOf(nw, dw) * 0.86f + 0.34f) to ((nh + dh) * 0.86f + 0.38f)
    }
    is MathNode.Sqrt -> {
        val (rw, rh) = radicand.estimateSizeEm()
        val indexWidth = index?.estimateSizeEm()?.first?.times(0.6f) ?: 0f
        (0.72f + indexWidth + rw) to (rh + 0.34f)
    }
    is MathNode.Script -> {
        val (bw, bh) = base.estimateSizeEm()
        val sup = superscript?.estimateSizeEm()
        val sub = subscript?.estimateSizeEm()
        val scriptWidth = maxOf(sup?.first ?: 0f, sub?.first ?: 0f) * 0.72f
        (bw + scriptWidth + 0.04f) to (bh + 0.42f)
    }
    is MathNode.BigOp -> {
        val sup = superscript?.estimateSizeEm()
        val sub = subscript?.estimateSizeEm()
        val width = maxOf(0.95f, maxOf(sup?.first ?: 0f, sub?.first ?: 0f) * 0.72f)
        val height = 1.25f +
            (if (sup != null) 0.62f else 0f) +
            (if (sub != null) 0.62f else 0f)
        width to height
    }
    is MathNode.Accent -> {
        val (bw, bh) = base.estimateSizeEm()
        maxOf(bw, 0.5f) to (bh + 0.38f)
    }
}

private fun charWidthEm(c: Char): Float = when {
    c == ' ' -> 0.30f
    c.isDigit() -> 0.56f
    c in 'a'..'z' -> when (c) {
        'i', 'j', 'l', 'f', 't', 'r' -> 0.36f
        'm', 'w' -> 0.82f
        else -> 0.54f
    }
    c in 'A'..'Z' -> when (c) {
        'I' -> 0.34f
        'M', 'W' -> 0.88f
        else -> 0.68f
    }
    c in ".,:;!|'′" -> 0.30f
    c in "()[]{}" -> 0.38f
    c in "+−-=<>" -> 0.62f
    c in "·×÷±∓" -> 0.56f
    c in "→←↔⇒⇐⇔⟶⟵↦⇌" -> 0.95f
    c in "∑∏∫∮√" -> 0.80f
    c.code in 0x370..0x3FF -> 0.60f // Greek
    c.code > 0x2000 -> 0.62f // symbols and operators
    c.code > 0x7F -> 0.56f // accented Latin
    else -> 0.52f
}

// ---------------------------------------------------------------------------
// Recursive-descent parser for the LaTeX subset used in the content.
// ---------------------------------------------------------------------------

private class LatexParser(private val source: String) {
    private var pos = 0

    fun parseTopLevel(): MathNode = parseRow(endChar = null)

    private fun parseRow(endChar: Char?): MathNode.Row {
        val nodes = mutableListOf<MathNode>()
        while (pos < source.length) {
            val c = source[pos]
            if (endChar != null && c == endChar) {
                pos += 1
                break
            }
            when {
                c == '{' -> {
                    pos += 1
                    nodes.add(parseRow(endChar = '}'))
                }
                c == '}' -> pos += 1 // stray closing brace: ignore
                c == '^' || c == '_' -> {
                    val isSup = c == '^'
                    pos += 1
                    val arg = parseArg()
                    attachScript(nodes, arg, isSup)
                }
                c == '\\' -> parseCommand(nodes)
                c == ' ' || c == '\t' || c == '\n' || c == '\r' -> pos += 1
                c == '&' -> {
                    pos += 1
                    nodes.add(MathNode.Space(0.6f))
                }
                c == '~' -> {
                    pos += 1
                    nodes.add(MathNode.Space(0.3f))
                }
                c == '-' -> {
                    pos += 1
                    addOperator(nodes, "−", unaryAware = true)
                }
                c == '+' -> {
                    pos += 1
                    addOperator(nodes, "+", unaryAware = true)
                }
                c == '=' || c == '<' || c == '>' -> {
                    pos += 1
                    addOperator(nodes, c.toString(), unaryAware = false)
                }
                c == '*' -> {
                    pos += 1
                    addOperator(nodes, "·", unaryAware = false)
                }
                c == '\'' -> {
                    pos += 1
                    addRun(nodes, "′", italic = false)
                }
                else -> {
                    pos += 1
                    addRun(nodes, c.toString(), italic = c.isLetter())
                }
            }
        }
        return MathNode.Row(normalize(nodes))
    }

    private fun attachScript(nodes: MutableList<MathNode>, arg: MathNode, isSup: Boolean) {
        if (nodes.isEmpty()) {
            nodes.add(MathNode.Run(""))
        }
        val last = nodes.removeAt(nodes.lastIndex)
        val merged = when (last) {
            is MathNode.Script -> if (isSup) {
                last.copy(superscript = arg)
            } else {
                last.copy(subscript = arg)
            }
            is MathNode.BigOp -> if (isSup) {
                last.copy(superscript = arg)
            } else {
                last.copy(subscript = arg)
            }
            else -> if (isSup) {
                MathNode.Script(last, superscript = arg)
            } else {
                MathNode.Script(last, subscript = arg)
            }
        }
        nodes.add(merged)
    }

    /** One argument: a {group}, a single command, or a single character. */
    private fun parseArg(): MathNode {
        skipSpaces()
        if (pos >= source.length) return MathNode.Row(emptyList())
        return when (val c = source[pos]) {
            '{' -> {
                pos += 1
                parseRow(endChar = '}')
            }
            '\\' -> {
                val nodes = mutableListOf<MathNode>()
                parseCommand(nodes)
                if (nodes.size == 1) nodes[0] else MathNode.Row(normalize(nodes))
            }
            '-' -> {
                pos += 1
                MathNode.Run("−")
            }
            else -> {
                pos += 1
                MathNode.Run(c.toString(), italic = c.isLetter())
            }
        }
    }

    /** Raw text of a {group} (for \text{...}), keeping inner words intact. */
    private fun parseRawArg(): String {
        skipSpaces()
        if (pos >= source.length) return ""
        if (source[pos] != '{') {
            val c = source[pos]
            pos += 1
            return c.toString()
        }
        pos += 1 // consume '{'
        val start = pos
        var depth = 1
        while (pos < source.length && depth > 0) {
            when (source[pos]) {
                '{' -> depth += 1
                '}' -> depth -= 1
            }
            if (depth > 0) pos += 1
        }
        val raw = source.substring(start, pos)
        if (pos < source.length) pos += 1 // consume '}'
        return raw
            .replace("\\%", "%")
            .replace("\\$", "$")
            .replace("\\&", "&")
            .replace("\\ ", " ")
            .replace("{", "")
            .replace("}", "")
    }

    private fun parseOptionalBracket(): MathNode? {
        skipSpaces()
        if (pos >= source.length || source[pos] != '[') return null
        pos += 1
        return parseRow(endChar = ']')
    }

    private fun skipSpaces() {
        while (pos < source.length && source[pos] == ' ') pos += 1
    }

    private fun parseCommand(nodes: MutableList<MathNode>) {
        pos += 1 // consume backslash
        if (pos >= source.length) return
        val first = source[pos]
        if (!first.isLetter()) {
            // Single-character command: \\ \, \; \: \! \  \% \$ \{ \| ...
            pos += 1
            when (first) {
                '\\' -> nodes.add(MathNode.Space(0.8f))
                ',' -> nodes.add(MathNode.Space(0.18f))
                ';', ':' -> nodes.add(MathNode.Space(0.28f))
                '!' -> Unit // negative space: nothing
                ' ' -> nodes.add(MathNode.Space(0.3f))
                '%' -> addRun(nodes, "%", italic = false)
                '$' -> addRun(nodes, "$", italic = false)
                '&' -> addRun(nodes, "&", italic = false)
                '#' -> addRun(nodes, "#", italic = false)
                '_' -> addRun(nodes, "_", italic = false)
                '{' -> addRun(nodes, "{", italic = false)
                '}' -> addRun(nodes, "}", italic = false)
                '|' -> addOperator(nodes, "‖", unaryAware = false)
                '/' -> Unit
                else -> addRun(nodes, first.toString(), italic = false)
            }
            return
        }

        val start = pos
        while (pos < source.length && source[pos].isLetter()) pos += 1
        val name = source.substring(start, pos)

        when (name) {
            "text", "textrm", "textsf", "texttt", "operatorname", "mathrm" ->
                addRun(nodes, parseRawArg(), italic = false)
            "textbf", "mathbf" ->
                addRun(nodes, parseRawArg(), italic = false, bold = true)
            "textit", "mathit" ->
                addRun(nodes, parseRawArg(), italic = true)
            "mathcal", "mathbb", "mathfrak", "mathscr" ->
                addRun(nodes, parseRawArg(), italic = true)

            "frac", "dfrac", "tfrac", "cfrac" -> {
                val numerator = parseArg()
                val denominator = parseArg()
                nodes.add(MathNode.Fraction(numerator, denominator))
            }
            "binom" -> {
                val top = parseArg()
                val bottom = parseArg()
                addRun(nodes, "(", italic = false)
                nodes.add(MathNode.Fraction(top, bottom))
                addRun(nodes, ")", italic = false)
            }
            "sqrt" -> {
                val index = parseOptionalBracket()
                nodes.add(MathNode.Sqrt(index, parseArg()))
            }
            "vec", "hat", "bar", "dot", "ddot", "tilde", "overline", "underline",
            "widehat", "widetilde", "check", "breve", "acute", "grave" ->
                nodes.add(MathNode.Accent(parseArg(), name))

            "left", "right" -> parseDelimiter(nodes)
            "big", "Big", "bigg", "Bigg", "bigl", "bigr", "Bigl", "Bigr",
            "biggl", "biggr", "Biggl", "Biggr", "middle" -> Unit // size hint only

            "quad" -> nodes.add(MathNode.Space(1.0f))
            "qquad" -> nodes.add(MathNode.Space(2.0f))
            "enspace" -> nodes.add(MathNode.Space(0.5f))
            "thinspace" -> nodes.add(MathNode.Space(0.2f))
            "medspace" -> nodes.add(MathNode.Space(0.25f))
            "thickspace" -> nodes.add(MathNode.Space(0.3f))
            "negthinspace", "negmedspace", "negthickspace" -> Unit
            "hspace", "vspace", "kern", "mkern", "mskip" -> {
                parseRawArg()
                nodes.add(MathNode.Space(0.4f))
            }

            "displaystyle", "textstyle", "scriptstyle", "limits", "nolimits",
            "nonumber", "centering", "limitswitch" -> Unit

            "color" -> parseRawArg()
            "textcolor" -> {
                parseRawArg()
                nodes.add(parseArg())
            }
            "definecolor" -> {
                parseRawArg(); parseRawArg(); parseRawArg()
            }

            // Environments (cases, matrix, aligned...) flow as plain rows:
            // '&' and '\\' already became spaces above.
            "begin", "end" -> parseRawArg()

            "xrightarrow", "xleftarrow" -> {
                val below = parseOptionalBracket()
                val above = parseArg()
                val arrow = if (name == "xrightarrow") "⟶" else "⟵"
                nodes.add(MathNode.Script(MathNode.Run(arrow), superscript = above, subscript = below))
            }
            "overset", "stackrel" -> {
                val above = parseArg()
                nodes.add(MathNode.Script(parseArg(), superscript = above))
            }
            "underset" -> {
                val below = parseArg()
                nodes.add(MathNode.Script(parseArg(), subscript = below))
            }

            "sum" -> nodes.add(MathNode.BigOp("∑"))
            "prod" -> nodes.add(MathNode.BigOp("∏"))
            "int" -> nodes.add(MathNode.BigOp("∫"))
            "oint" -> nodes.add(MathNode.BigOp("∮"))
            "coprod" -> nodes.add(MathNode.BigOp("∐"))
            "bigcup" -> nodes.add(MathNode.BigOp("⋃"))
            "bigcap" -> nodes.add(MathNode.BigOp("⋂"))

            in FUNCTION_NAMES -> addRun(nodes, name, italic = false)

            else -> {
                val symbol = SYMBOLS[name]
                if (symbol != null) {
                    if (symbol in RELATION_SYMBOLS) {
                        addOperator(nodes, symbol, unaryAware = false)
                    } else {
                        addRun(nodes, symbol, italic = false)
                    }
                } else {
                    // Unknown command: render its argument when it has one,
                    // otherwise its name, so the formula stays readable.
                    val saved = pos
                    skipSpaces()
                    if (pos < source.length && source[pos] == '{') {
                        nodes.add(parseArg())
                    } else {
                        pos = saved
                        addRun(nodes, name, italic = false)
                    }
                }
            }
        }
    }

    /** Delimiter after \left / \right; '.' means no visible delimiter. */
    private fun parseDelimiter(nodes: MutableList<MathNode>) {
        skipSpaces()
        if (pos >= source.length) return
        val c = source[pos]
        if (c == '.') {
            pos += 1
            return
        }
        if (c == '\\') {
            parseCommand(nodes)
            return
        }
        pos += 1
        addRun(nodes, c.toString(), italic = false)
    }

    private fun addRun(
        nodes: MutableList<MathNode>,
        text: String,
        italic: Boolean,
        bold: Boolean = false,
    ) {
        if (text.isEmpty()) return
        val last = nodes.lastOrNull()
        if (last is MathNode.Run && last.italic == italic && last.bold == bold) {
            nodes[nodes.lastIndex] = last.copy(text = last.text + text)
        } else {
            nodes.add(MathNode.Run(text, italic, bold))
        }
    }

    /** Binary/relation operators get breathing room; unary +/− do not. */
    private fun addOperator(nodes: MutableList<MathNode>, symbol: String, unaryAware: Boolean) {
        val lastText = (nodes.lastOrNull() as? MathNode.Run)?.text?.trimEnd()
        val unary = unaryAware && (nodes.isEmpty() || lastText == null ||
            lastText.isEmpty() || lastText.last() in "(<>=+−·×÷±,;:|")
        val text = if (unary) symbol else " $symbol "
        addRun(nodes, text, italic = false)
    }

    /** Merges adjacent runs, collapses spaces and trims row edges. */
    private fun normalize(nodes: List<MathNode>): List<MathNode> {
        val merged = mutableListOf<MathNode>()
        for (node in nodes) {
            val last = merged.lastOrNull()
            if (node is MathNode.Run && last is MathNode.Run &&
                last.italic == node.italic && last.bold == node.bold
            ) {
                merged[merged.lastIndex] = last.copy(text = last.text + node.text)
            } else {
                merged.add(node)
            }
        }
        val cleaned = merged.map { node ->
            if (node is MathNode.Run) {
                node.copy(text = node.text.replace(Regex(" {2,}"), " "))
            } else {
                node
            }
        }.toMutableList()
        // Trim spaces at the edges of the row (script arguments, groups).
        while (cleaned.isNotEmpty()) {
            val first = cleaned.first()
            if (first is MathNode.Run && first.text.startsWith(" ")) {
                val trimmed = first.copy(text = first.text.trimStart())
                if (trimmed.text.isEmpty()) cleaned.removeAt(0) else cleaned[0] = trimmed
            } else break
        }
        while (cleaned.isNotEmpty()) {
            val last = cleaned.last()
            if (last is MathNode.Run && last.text.endsWith(" ")) {
                val trimmed = last.copy(text = last.text.trimEnd())
                if (trimmed.text.isEmpty()) cleaned.removeAt(cleaned.lastIndex)
                else cleaned[cleaned.lastIndex] = trimmed
            } else break
        }
        // A trailing sign is a charge, not a binary operator: Ca^{2+}, Cl^-.
        val last = cleaned.lastOrNull()
        if (last is MathNode.Run && last.text.length > 2 &&
            (last.text.endsWith(" +") || last.text.endsWith(" −"))
        ) {
            cleaned[cleaned.lastIndex] =
                last.copy(text = last.text.dropLast(2) + last.text.last())
        }
        return cleaned
    }

    private companion object {
        val FUNCTION_NAMES = setOf(
            "sin", "cos", "tan", "sec", "csc", "cot", "arcsin", "arccos", "arctan",
            "sinh", "cosh", "tanh", "log", "ln", "exp", "max", "min", "sup", "inf",
            "lim", "det", "gcd", "deg", "dim", "ker", "arg", "Pr",
        )

        val RELATION_SYMBOLS = setOf(
            "·", "×", "÷", "±", "∓", "≈", "∼", "≃", "≅", "≡", "≠", "≤", "≥",
            "≪", "≫", "≲", "≳", "∝", "⊥", "∥", "∈", "∉", "⊂", "⊃", "⊆", "⊇",
            "→", "←", "↔", "⇒", "⇐", "⇔", "⟶", "⟵", "↦", "⇌", "∧", "∨",
            "∪", "∩", "∣", "∴", "∵", "∘",
        )

        val SYMBOLS = mapOf(
            // Greek
            "alpha" to "α", "beta" to "β", "gamma" to "γ", "delta" to "δ",
            "epsilon" to "ε", "varepsilon" to "ε", "zeta" to "ζ", "eta" to "η",
            "theta" to "θ", "vartheta" to "ϑ", "iota" to "ι", "kappa" to "κ",
            "lambda" to "λ", "mu" to "μ", "nu" to "ν", "xi" to "ξ",
            "pi" to "π", "varpi" to "ϖ", "rho" to "ρ", "varrho" to "ϱ",
            "sigma" to "σ", "varsigma" to "ς", "tau" to "τ", "upsilon" to "υ",
            "phi" to "φ", "varphi" to "φ", "chi" to "χ", "psi" to "ψ",
            "omega" to "ω",
            "Gamma" to "Γ", "Delta" to "Δ", "Theta" to "Θ", "Lambda" to "Λ",
            "Xi" to "Ξ", "Pi" to "Π", "Sigma" to "Σ", "Upsilon" to "Υ",
            "Phi" to "Φ", "Psi" to "Ψ", "Omega" to "Ω",
            // Operators and relations
            "cdot" to "·", "times" to "×", "div" to "÷", "pm" to "±",
            "mp" to "∓", "approx" to "≈", "sim" to "∼", "simeq" to "≃",
            "cong" to "≅", "equiv" to "≡", "neq" to "≠", "ne" to "≠",
            "leq" to "≤", "le" to "≤", "geq" to "≥", "ge" to "≥",
            "ll" to "≪", "gg" to "≫", "lesssim" to "≲", "gtrsim" to "≳",
            "gtreqless" to "≷", "lesseqgtr" to "⋚", "propto" to "∝",
            "perp" to "⊥", "parallel" to "∥", "angle" to "∠",
            "triangle" to "△", "circ" to "∘", "bullet" to "•",
            "ast" to "*", "star" to "⋆", "dagger" to "†", "ddagger" to "‡",
            "infty" to "∞", "partial" to "∂", "nabla" to "∇",
            "prime" to "′", "emptyset" to "∅", "varnothing" to "∅",
            "in" to "∈", "notin" to "∉", "subset" to "⊂", "supset" to "⊃",
            "subseteq" to "⊆", "supseteq" to "⊇", "cup" to "∪", "cap" to "∩",
            "forall" to "∀", "exists" to "∃", "nexists" to "∄",
            "neg" to "¬", "land" to "∧", "lor" to "∨", "wedge" to "∧",
            "vee" to "∨", "mid" to "∣", "nmid" to "∤",
            "therefore" to "∴", "because" to "∵",
            // Arrows
            "to" to "→", "rightarrow" to "→", "leftarrow" to "←",
            "leftrightarrow" to "↔", "Rightarrow" to "⇒", "Leftarrow" to "⇐",
            "Leftrightarrow" to "⇔", "longrightarrow" to "⟶",
            "longleftarrow" to "⟵", "longleftrightarrow" to "⟷",
            "Longrightarrow" to "⟹", "Longleftarrow" to "⟸",
            "mapsto" to "↦", "longmapsto" to "⟼",
            "rightleftharpoons" to "⇌", "leftrightharpoons" to "⇋",
            "uparrow" to "↑", "downarrow" to "↓", "updownarrow" to "↕",
            "nearrow" to "↗", "searrow" to "↘", "swarrow" to "↙",
            "nwarrow" to "↖", "hookrightarrow" to "↪",
            // Delimiters and miscellaneous
            "langle" to "⟨", "rangle" to "⟩", "lfloor" to "⌊", "rfloor" to "⌋",
            "lceil" to "⌈", "rceil" to "⌉", "lbrace" to "{", "rbrace" to "}",
            "vert" to "|", "Vert" to "‖", "surd" to "√",
            "cdots" to "⋯", "ldots" to "…", "dots" to "…", "vdots" to "⋮",
            "ddots" to "⋱", "ell" to "ℓ", "hbar" to "ℏ", "Re" to "ℜ",
            "Im" to "ℑ", "aleph" to "ℵ", "wp" to "℘", "checkmark" to "✓",
            "degree" to "°", "celsius" to "°C",
        )
    }
}
