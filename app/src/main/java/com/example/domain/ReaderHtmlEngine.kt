package com.example.domain

import org.json.JSONArray
import org.json.JSONObject
import java.net.URLEncoder

/**
 * Pure-Kotlin Obsidian Markdown + KaTeX HTML compiler for QBank reading packs, reviewers,
 * notes, and drill formulas.
 *
 * Designed to match and surpass `qbank`'s web renderer while staying 100% offline, XSS-safe,
 * theme-synchronized with Material 3, and fully unit-testable on the JVM.
 */
object ReaderHtmlEngine {

    const val VIRTUAL_HOST = "https://qbank.local"
    const val KATEX_PREFIX = "$VIRTUAL_HOST/katex/"
    const val FIGURE_ENDPOINT = "$VIRTUAL_HOST/figure"

    data class ThemePalette(
        val surface: String,
        val surfaceContainerLow: String,
        val surfaceContainer: String,
        val surfaceContainerHigh: String,
        val onSurface: String,
        val onSurfaceVariant: String,
        val primary: String,
        val primaryContainer: String,
        val onPrimaryContainer: String,
        val outlineVariant: String,
        val good: String,
        val warn: String,
        val bad: String,
        val info: String,
        val isDark: Boolean,
    )

    data class HeadingAnchor(
        val id: String,
        val level: Int,
        val title: String,
    )

    data class CompiledMarkdown(
        val bodyHtml: String,
        val mathSlots: List<MathSlot>,
        val headings: List<HeadingAnchor>,
    )

    data class MathSlot(
        val tex: String,
        val display: Boolean,
    )

    private val CALLOUT_LABELS = mapOf(
        "abstract" to "Overview",
        "summary" to "Summary",
        "info" to "Info",
        "tip" to "Quick fact",
        "hint" to "Hint",
        "example" to "Worked example",
        "success" to "Answer",
        "check" to "Check",
        "done" to "Done",
        "question" to "Self-check",
        "help" to "Self-check",
        "faq" to "Self-check",
        "warning" to "Warning",
        "caution" to "Caution",
        "attention" to "Attention",
        "important" to "Important",
        "danger" to "Board trap",
        "error" to "Error",
        "bug" to "Trap",
        "note" to "Note",
        "quote" to "Quote",
        "cite" to "Quote",
    )

    private val FRONTMATTER_RE = Regex("^---\\n[\\s\\S]*?\\n---(?:\\n|$)")
    private val TEXT_MIDDOT_RE = Regex("\\\\text\\{([^}]*·[^}]*)\\}")
    private val DISPLAY_MATH_RE = Regex("\\$\\$([\\s\\S]+?)\\$\\$")
    private val INLINE_MATH_RE = Regex("(?<!\\\\)\\$(?!\\s)([^$\\n]+?)(?<!\\s)\\$(?!\\d)")
    private val FOOTNOTE_DEF_RE = Regex("^\\[\\^([^\\]\\s]+)\\]:[ \\t]*(.*(?:\\n(?:[ \\t]+|\\S)(?!\\[\\^[^\\]\\s]+\\]:)[^\\n]*)*)", RegexOption.MULTILINE)
    private val FOOTNOTE_REF_RE = Regex("\\[\\^([^\\]\\s]+)\\](?!:)")
    private val HEADING_RE = Regex("^(#{1,4})\\s+(.+)$")
    private val CALLOUT_HEAD_RE = Regex("^\\[!(\\w+)\\]([-+]?)[ \\t]*(.*)$")
    private val TABLE_SEP_RE = Regex("^\\|?[ \\t]*:?-{2,}:?[ \\t]*(?:\\|[ \\t]*:?-{2,}:?[ \\t]*)*\\|?$")
    private val ORDERED_ITEM_RE = Regex("^(\\s*)(\\d+)\\.\\s+(.*)$")
    private val UNORDERED_ITEM_RE = Regex("^(\\s*)[-*+]\\s+(.*)$")
    private val WIKILINK_RE = Regex("(!?)\\[\\[([^\\]]+)\\]\\]")
    private val MD_IMAGE_INLINE_RE = Regex("!\\[([^\\]]*)\\]\\(([^)\\s]+)\\)")
    private val MD_LINK_RE = Regex("\\[([^\\]]+)\\]\\((https?://[^)\\s]+)\\)")
    private val MATH_TOKEN_RE = Regex("\u0001M(\\d+)\u0001")
    private val CODE_SPAN_RE = Regex("`([^`\\n]+)`")

    private val FENCED_CODE_RE = Regex("```[\\s\\S]*?```")
    private val NESTED_QUOTE_PREFIX_RE = Regex("\\n(?:[ \\t]*>[ \\t]*)+")
    private val SPACE_CMD_SCRIPT_RE = Regex("(\\\\(?:[,;:! ]|quad|qquad|thinspace|enspace|medspace|thickspace))[ \\t]*([\\^_])")
    private val BASELESS_LEAD_SCRIPT_RE = Regex("^([ \\t]*)([\\^_])")
    private val BASELESS_AFTER_OP_SCRIPT_RE = Regex("([=<>+\\-*/(,;:\\[]|\\\\(?:approx|sim|le|leq|ge|geq|ne|neq|equiv|pm|mp|times|cdot|to|rightarrow|Rightarrow))[ \\t]*([\\^_])")
    private val UNESCAPED_PERCENT_RE = Regex("(?<!\\\\)%")

    /**
     * Normalizes TeX snippets for KaTeX so ME board equations render with zero red parse errors:
     * - strips multi-level blockquote prefixes (`> > `) inside nested callout display equations
     * - inserts `{}` base before superscripts/subscripts attached to spacing commands (`25\,^\circ\text{C}`, `263.94\ ^\circ\text{C}`)
     * - inserts `{}` base before leading or post-operator superscripts (`^\circ\text{SH}`, `= ^\circ\text{API}`)
     * - escapes bare `%` as `\%` so KaTeX doesn't eat the rest of the expression as a comment
     * - converts raw Unicode math chars (`°`, `−`, `×`, `÷`, `±`, `≤`, `≥`, `≠`, `≈`, `∞`, `·`, `₱`)
     * - splits `\text{kJ/kmol·K}` -> `\text{kJ/kmol}\cdot \text{K}`
     */
    fun normalizeTexForKatex(rawTex: String): String {
        var tex = rawTex
            .replace(NESTED_QUOTE_PREFIX_RE, "\n")
            .replace(Regex("^(?:[ \\t]*>[ \\t]*)+"), "")
        tex = TEXT_MIDDOT_RE.replace(tex) { m ->
            m.groupValues[1].split("·").joinToString("\\cdot ") { part -> "\\text{$part}" }
        }
        tex = tex
            .replace("·", "\\cdot ")
            .replace("₱", "\\text{PHP }")
            .replace("°", "{}^\\circ ")
            .replace("−", "-")
            .replace("×", "\\times ")
            .replace("÷", "\\div ")
            .replace("±", "\\pm ")
            .replace("≤", "\\le ")
            .replace("≥", "\\ge ")
            .replace("≠", "\\ne ")
            .replace("≈", "\\approx ")
            .replace("∞", "\\infty ")
        tex = SPACE_CMD_SCRIPT_RE.replace(tex) { m -> "${m.groupValues[1]}{}${m.groupValues[2]}" }
        tex = BASELESS_LEAD_SCRIPT_RE.replace(tex) { m -> "${m.groupValues[1]}{}${m.groupValues[2]}" }
        tex = BASELESS_AFTER_OP_SCRIPT_RE.replace(tex) { m -> "${m.groupValues[1]} {}${m.groupValues[2]}" }
        tex = UNESCAPED_PERCENT_RE.replace(tex) { "\\%" }
        return tex.trim()
    }

    private val PROTECTED_TEXT_CMD_RE = Regex("""\\(?:text|mathrm|operatorname|textbf)\{[^{}]*\}""")
    private val MULTI_CLAUSE_QUAD_RE = Regex("""[,;]\s*\\q?quad\s*""")
    private val MULTI_EQ_COMMA_RE = Regex("""\s*,\s*(?=[^,]*=)""")

    /**
     * Enhances display-mode TeX equations (ported and hardened from `qbank`'s `reskin.js`):
     * - protects `\text{...}` / `\mathrm{...}` so engineering units (`\text{m/s}`, `\text{kJ/kg}`) stay intact
     * - upgrades bare algebraic `/` ratios (`P/A_s`, `(d_1 + d_2)/2`) into clean `\frac{...}{...}`
     * - stacks multi-clause horizontal equations (`a = b, \quad c = d`) vertically so phones never clip
     */
    fun beautifyTex(rawTex: String, displayMode: Boolean = true): String {
        var s = normalizeTexForKatex(rawTex)
        if (!displayMode || s.isEmpty()) return s

        val protectedSlots = ArrayList<String>()
        s = PROTECTED_TEXT_CMD_RE.replace(s) { m ->
            val idx = protectedSlots.size
            protectedSlots.add(m.value)
            "\u0006T$idx\u0006"
        }

        if ('/' in s && "\\begin{" !in s) {
            s = upgradeSlashesToFrac(s)
        }

        if ("\\begin{" !in s && "\\\\" !in s) {
            val parts = when {
                MULTI_CLAUSE_QUAD_RE.containsMatchIn(s) -> s.split(MULTI_CLAUSE_QUAD_RE)
                s.count { it == '=' } >= 2 && MULTI_EQ_COMMA_RE.containsMatchIn(s) -> s.split(MULTI_EQ_COMMA_RE)
                else -> null
            }?.map { it.trim() }?.filter { it.isNotEmpty() }
            if (parts != null && parts.size in 2..5) {
                s = "\\begin{gathered}\n" + parts.joinToString(" \\\\\n") + "\n\\end{gathered}"
            }
        }

        if (protectedSlots.isNotEmpty()) {
            s = Regex("\u0006T(\\d+)\u0006").replace(s) { m ->
                protectedSlots.getOrElse(m.groupValues[1].toInt()) { m.value }
            }
        }
        return s
    }

    private fun upgradeSlashesToFrac(input: String): String {
        var s = input
        var guard = 0
        while (guard++ < 12) {
            val slashIdx = findConvertibleSlash(s)
            if (slashIdx < 0) break
            val (numStart, numText) = extractLeftOperand(s, slashIdx - 1) ?: break
            val (denEnd, denText) = extractRightOperand(s, slashIdx + 1) ?: break
            val cleanNum = stripOuterParens(numText.trim())
            val cleanDen = stripOuterParens(denText.trim())
            if (cleanNum.isEmpty() || cleanDen.isEmpty()) break
            s = s.substring(0, numStart) + "\\frac{$cleanNum}{$cleanDen}" + s.substring(denEnd)
        }
        return s
    }

    private fun findConvertibleSlash(s: String): Int {
        var braceDepth = 0
        for (i in s.indices) {
            when (s[i]) {
                '{' -> braceDepth++
                '}' -> if (braceDepth > 0) braceDepth--
                '/' -> {
                    if (braceDepth > 0) continue
                    // Skip escaped slashes or URL-like double slashes
                    if (i > 0 && (s[i - 1] == '\\' || s[i - 1] == '/')) continue
                    if (i + 1 < s.length && s[i + 1] == '/') continue
                    if (i == 0 || i == s.lastIndex) continue
                    return i
                }
            }
        }
        return -1
    }

    private fun extractLeftOperand(s: String, startPos: Int): Pair<Int, String>? {
        var i = startPos
        while (i >= 0 && s[i] == ' ') i--
        if (i < 0) return null
        val endExclusive = i + 1
        val start = when (s[i]) {
            ')', ']', '}' -> {
                val close = s[i]
                val open = when (close) {
                    ')' -> '('
                    ']' -> '['
                    else -> '{'
                }
                var depth = 0
                var k = i
                while (k >= 0) {
                    if (s[k] == close) depth++
                    else if (s[k] == open) {
                        depth--
                        if (depth == 0) break
                    }
                    k--
                }
                if (k < 0) return null
                // Include optional \left before '(' or command before '{'
                var lead = k
                if (open == '{') {
                    while (lead > 0 && (s[lead - 1].isLetterOrDigit() || s[lead - 1] == '_' || s[lead - 1] == '^' || s[lead - 1] == '\\')) {
                        lead--
                    }
                } else if (lead >= 5 && s.substring(lead - 5, lead) == "\\left") {
                    lead -= 5
                }
                lead
            }
            else -> {
                var k = i
                while (k >= 0 && isSimpleAtomChar(s[k])) k--
                k + 1
            }
        }
        if (start >= endExclusive) return null
        return start to s.substring(start, endExclusive)
    }

    private fun extractRightOperand(s: String, startPos: Int): Pair<Int, String>? {
        var i = startPos
        while (i < s.length && s[i] == ' ') i++
        if (i >= s.length) return null
        val start = i
        val endExclusive = when {
            s.startsWith("\\left(", i) -> findMatchingGroupEnd(s, i + 5, '(', ')') ?: return null
            s[i] == '(' -> findMatchingGroupEnd(s, i, '(', ')') ?: return null
            s[i] == '[' -> findMatchingGroupEnd(s, i, '[', ']') ?: return null
            s[i] == '{' -> findMatchingGroupEnd(s, i, '{', '}') ?: return null
            else -> {
                var k = i
                while (k < s.length && isSimpleAtomChar(s[k])) {
                    k++
                    if (k < s.length && s[k] == '{') {
                        val afterBrace = findMatchingGroupEnd(s, k, '{', '}') ?: break
                        k = afterBrace
                    }
                }
                k
            }
        }
        if (endExclusive <= start) return null
        return endExclusive to s.substring(start, endExclusive)
    }

    private fun findMatchingGroupEnd(s: String, openIdx: Int, open: Char, close: Char): Int? {
        var depth = 0
        var k = openIdx
        while (k < s.length) {
            if (s[k] == open) depth++
            else if (s[k] == close) {
                depth--
                if (depth == 0) return k + 1
            }
            k++
        }
        return null
    }

    private fun isSimpleAtomChar(c: Char): Boolean =
        c.isLetterOrDigit() || c == '_' || c == '^' || c == '.' || c == '\\'

    private fun stripOuterParens(s: String): String {
        if (s.length >= 2 && s.startsWith("(") && s.endsWith(")")) {
            if (findMatchingGroupEnd(s, 0, '(', ')') == s.length) {
                return s.substring(1, s.length - 1).trim()
            }
        }
        if (s.length >= 2 && s.startsWith("[") && s.endsWith("]")) {
            if (findMatchingGroupEnd(s, 0, '[', ']') == s.length) {
                return s.substring(1, s.length - 1).trim()
            }
        }
        return s
    }

    /**
     * Compiles Obsidian Markdown into sanitized HTML + math slot payload + heading anchors.
     */
    fun compileMarkdown(
        rawMarkdown: String,
        resolveLink: (String) -> Boolean = { false },
    ): CompiledMarkdown {
        val mathSlots = ArrayList<MathSlot>()
        val headings = ArrayList<HeadingAnchor>()
        val slugCounts = HashMap<String, Int>()

        var text = rawMarkdown.removePrefix("\uFEFF").replace("\r\n", "\n")
        text = FRONTMATTER_RE.replaceFirst(text, "")
        // Protect escaped currency \$ before math extraction
        text = text.replace("\\$", "\u0002")

        // Protect fenced code blocks and inline code spans before math extraction so `$` in code stays literal
        val protectedFences = ArrayList<String>()
        text = FENCED_CODE_RE.replace(text) { m ->
            val idx = protectedFences.size
            protectedFences.add(m.value)
            "\u0005F$idx\u0005"
        }
        val protectedCodes = ArrayList<String>()
        text = CODE_SPAN_RE.replace(text) { m ->
            val idx = protectedCodes.size
            protectedCodes.add(m.value)
            "\u0005I$idx\u0005"
        }

        // Extract footnotes before math so math inside footnotes also renders with KaTeX
        val (bodyWithoutFootnotes, footnoteEntries) = extractFootnotes(text)
        text = bodyWithoutFootnotes

        // Protect $$...$$ and $...$ math before block/inline Markdown parsing
        val footnoteHtmlEntries = ArrayList<Pair<String, String>>(footnoteEntries.size)
        text = extractMath(text, mathSlots)

        // Restore protected inline code spans and fenced code blocks before block rendering
        if (protectedCodes.isNotEmpty()) {
            text = Regex("\u0005I(\\d+)\u0005").replace(text) { m ->
                protectedCodes.getOrElse(m.groupValues[1].toInt()) { m.value }
            }
        }
        if (protectedFences.isNotEmpty()) {
            text = Regex("\u0005F(\\d+)\u0005").replace(text) { m ->
                protectedFences.getOrElse(m.groupValues[1].toInt()) { m.value }
            }
        }

        for ((id, defText) in footnoteEntries) {
            var defWithSlots = extractMath(defText, mathSlots)
            if (protectedCodes.isNotEmpty()) {
                defWithSlots = Regex("\u0005I(\\d+)\u0005").replace(defWithSlots) { m ->
                    protectedCodes.getOrElse(m.groupValues[1].toInt()) { m.value }
                }
            }
            footnoteHtmlEntries.add(id to renderInlineHtml(defWithSlots, resolveLink))
        }

        // Restore escaped currency inside math slots as \$
        for (idx in mathSlots.indices) {
            if ('\u0002' in mathSlots[idx].tex) {
                mathSlots[idx] = mathSlots[idx].copy(tex = mathSlots[idx].tex.replace("\u0002", "\\$"))
            }
        }

        val sb = StringBuilder()
        renderBlocks(
            lines = text.split('\n'),
            out = sb,
            resolveLink = resolveLink,
            headings = headings,
            slugCounts = slugCounts,
            captureHeadings = true,
        )

        if (footnoteHtmlEntries.isNotEmpty()) {
            sb.append("<section class=\"footnotes\" aria-label=\"Notes\">\n")
            sb.append("<div class=\"footnotes-title\">Notes</div>\n<ol>\n")
            for ((id, htmlDef) in footnoteHtmlEntries) {
                val safeId = escapeAttr("fn-$id")
                sb.append("<li id=\"").append(safeId).append("\">")
                sb.append(htmlDef)
                sb.append("</li>\n")
            }
            sb.append("</ol>\n</section>\n")
        }

        val finalHtml = sb.toString()
            .replace("\u0002", "&#36;")
            .let { expandMathTokens(it, mathSlots) }

        return CompiledMarkdown(
            bodyHtml = finalHtml,
            mathSlots = mathSlots,
            headings = headings,
        )
    }

    /**
     * Wraps compiled Markdown into a complete, self-contained HTML page using local offline KaTeX,
     * dynamic Material 3 theme variables, and a Kotlin JS bridge (`QBankBridge`).
     */
    fun buildArticleDocument(
        compiled: CompiledMarkdown,
        palette: ThemePalette,
        fontSizeSp: Float,
        useSerif: Boolean,
        boardGroup: String = "",
        yearLabel: String = "",
        showDoneCard: Boolean = false,
        isPackDone: Boolean = false,
    ): String {
        val mathJson = JSONArray().apply {
            for (slot in compiled.mathSlots) {
                put(
                    JSONObject().apply {
                        put("t", slot.tex)
                        put("d", slot.display)
                    },
                )
            }
        }.toString().replace("</", "<\\/")

        val pillsHtml = buildString {
            if (boardGroup.isNotBlank() || yearLabel.isNotBlank()) {
                append("<div class=\"meta-pills\">")
                if (boardGroup.isNotBlank()) {
                    append("<span class=\"pill pill-primary\">").append(escapeHtml(boardGroup)).append("</span>")
                }
                if (yearLabel.isNotBlank()) {
                    append("<span class=\"pill pill-neutral\">").append(escapeHtml(yearLabel)).append("</span>")
                }
                append("</div>\n")
            }
        }

        val doneCardHtml = if (showDoneCard) {
            val doneClass = if (isPackDone) "done-card is-done" else "done-card"
            val doneHeading = if (isPackDone) "You finished this reading pack." else "Finished reading?"
            val doneBtnLabel = if (isPackDone) "✓ Marked as done" else "Mark as done"
            """
            <div id="doneCard" class="$doneClass">
              <div id="doneTitle" class="done-title">$doneHeading</div>
              <button id="doneBtn" type="button" class="done-btn" onclick="window.qbankToggleDone()">$doneBtnLabel</button>
            </div>
            """.trimIndent()
        } else {
            ""
        }

        val bodyFont = if (useSerif) {
            "Georgia, 'Times New Roman', serif"
        } else {
            "-apple-system, BlinkMacSystemFont, 'Roboto', 'Segoe UI', sans-serif"
        }

        return """
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
<link rel="stylesheet" href="${KATEX_PREFIX}katex.min.css" />
<style>
:root {
  --bg: ${palette.surface};
  --bg-low: ${palette.surfaceContainerLow};
  --bg-mid: ${palette.surfaceContainer};
  --bg-high: ${palette.surfaceContainerHigh};
  --fg: ${palette.onSurface};
  --fg2: ${palette.onSurfaceVariant};
  --accent: ${palette.primary};
  --accent-bg: ${palette.primaryContainer};
  --accent-fg: ${palette.onPrimaryContainer};
  --line: ${palette.outlineVariant};
  --good: ${palette.good};
  --warn: ${palette.warn};
  --bad: ${palette.bad};
  --info: ${palette.info};
  --purple: ${if (palette.isDark) "#c4b5fd" else "#7c3aed"};
  --body-size: ${fontSizeSp}px;
  --body-font: $bodyFont;
}
* { box-sizing: border-box; -webkit-tap-highlight-color: transparent; }
html, body {
  margin: 0; padding: 0;
  background: var(--bg);
  color: var(--fg);
  font-family: var(--body-font);
  font-size: var(--body-size);
  line-height: 1.62;
  overflow-x: hidden;
  word-wrap: break-word;
}
article.md {
  max-width: 740px;
  margin: 0 auto;
  padding: 16px 20px 64px;
}
.meta-pills {
  display: flex; flex-wrap: wrap; gap: 8px;
  margin-bottom: 14px;
}
.pill {
  display: inline-block;
  font-family: -apple-system, BlinkMacSystemFont, 'Roboto', sans-serif;
  font-size: 12px; font-weight: 600; letter-spacing: 0.02em;
  padding: 4px 10px; border-radius: 999px;
}
.pill-primary { background: var(--accent-bg); color: var(--accent-fg); }
.pill-neutral { background: var(--bg-high); color: var(--fg2); }

.md h1, .md h2, .md h3, .md h4 {
  font-family: -apple-system, BlinkMacSystemFont, 'Roboto', sans-serif;
  font-weight: 700;
  line-height: 1.28;
  color: var(--fg);
  margin: 1.35em 0 0.5em;
  scroll-margin-top: 14px;
}
.md h1 { font-size: 1.48em; margin-top: 0.25em; }
.md h2 { font-size: 1.24em; padding-bottom: 4px; border-bottom: 1px solid var(--line); }
.md h3 { font-size: 1.09em; }
.md h4 { font-size: 1.0em; color: var(--fg2); }

.md p { margin: 0.65em 0; }
.md strong { font-weight: 700; }
.md mark { background: var(--accent-bg); color: var(--accent-fg); padding: 1px 4px; border-radius: 4px; }
.md hr { border: none; border-top: 1px solid var(--line); margin: 20px 0; }

.md ul, .md ol { margin: 0.55em 0 0.75em; padding-left: 1.45em; }
.md li { margin: 0.3em 0; }
.md li::marker { color: var(--accent); font-weight: 600; }

.md code {
  font-family: 'JetBrains Mono', ui-monospace, SFMono-Regular, Menlo, monospace;
  font-size: 0.86em;
  background: var(--bg-high);
  color: var(--accent);
  padding: 1px 5px;
  border-radius: 5px;
}
.md pre {
  background: var(--bg-high);
  border: 1px solid var(--line);
  border-radius: 12px;
  padding: 12px 14px;
  overflow-x: auto;
  margin: 12px 0;
  font-size: 0.85em;
  line-height: 1.45;
}
.md pre code { background: none; color: var(--fg); padding: 0; font-size: 1em; }

/* KaTeX math */
.math-slot { display: inline; }
.math-slot.math-display {
  display: block;
  margin: 12px 0;
  padding: 10px 12px;
  background: var(--bg-low);
  border-radius: 12px;
  overflow-x: auto;
  overflow-y: hidden;
  text-align: center;
  -webkit-overflow-scrolling: touch;
}
.callout .math-slot.math-display {
  background: ${if (palette.isDark) "rgba(0,0,0,0.18)" else "rgba(0,0,0,0.035)"};
}
.katex { font-size: 1.06em; color: var(--fg); }
.katex-display { margin: 0.15em 0 !important; }

/* Obsidian Callouts */
.callout {
  margin: 14px 0;
  padding: 12px 14px;
  border-radius: 0 14px 14px 0;
  border-left: 3.5px solid var(--fg2);
  background: var(--bg-mid);
  color: var(--fg);
}
.callout .callout {
  margin: 10px 0 4px;
  background: var(--bg-low);
}
.callout-head {
  font-family: -apple-system, BlinkMacSystemFont, 'Roboto', sans-serif;
  font-weight: 700;
  font-size: 0.92em;
  letter-spacing: 0.01em;
  margin-bottom: 6px;
  display: flex;
  align-items: center;
  gap: 7px;
}
.callout-body > :first-child { margin-top: 2px; }
.callout-body > :last-child { margin-bottom: 0; }

details.callout-fold > summary.callout-head {
  cursor: pointer;
  list-style: none;
  margin-bottom: 0;
  min-height: 28px;
}
details.callout-fold > summary.callout-head::-webkit-details-marker { display: none; }
details.callout-fold > summary.callout-head::after {
  content: '▸';
  margin-left: auto;
  font-size: 0.95em;
  opacity: 0.75;
  transition: transform 0.18s ease;
}
details.callout-fold[open] > summary.callout-head { margin-bottom: 8px; }
details.callout-fold[open] > summary.callout-head::after { transform: rotate(90deg); }

.callout-abstract, .callout-summary { border-left-color: var(--accent); }
.callout-abstract > .callout-head, .callout-summary > .callout-head { color: var(--accent); }
.callout-info { border-left-color: var(--info); }
.callout-info > .callout-head { color: var(--info); }
.callout-tip, .callout-hint { border-left-color: var(--good); }
.callout-tip > .callout-head, .callout-hint > .callout-head { color: var(--good); }
.callout-example { border-left-color: var(--accent); }
.callout-example > .callout-head { color: var(--accent); }
.callout-success, .callout-check, .callout-done { border-left-color: var(--good); }
.callout-success > .callout-head, .callout-check > .callout-head, .callout-done > .callout-head { color: var(--good); }
.callout-question, .callout-help, .callout-faq { border-left-color: var(--purple); }
.callout-question > .callout-head, .callout-help > .callout-head, .callout-faq > .callout-head { color: var(--purple); }
.callout-warning, .callout-caution, .callout-attention { border-left-color: var(--warn); }
.callout-warning > .callout-head, .callout-caution > .callout-head, .callout-attention > .callout-head { color: var(--warn); }
.callout-important, .callout-danger, .callout-error, .callout-bug { border-left-color: var(--bad); }
.callout-important > .callout-head, .callout-danger > .callout-head, .callout-error > .callout-head, .callout-bug > .callout-head { color: var(--bad); }
.callout-note { border-left-color: var(--fg2); }
.callout-note > .callout-head { color: var(--fg2); }
.callout-quote, .callout-cite { border-left-color: var(--line); font-style: italic; }
.callout-quote > .callout-head, .callout-cite > .callout-head { color: var(--fg2); font-style: normal; }

blockquote.plain-quote {
  margin: 12px 0;
  padding: 8px 14px;
  border-left: 3px solid var(--accent);
  border-radius: 0 12px 12px 0;
  background: var(--bg-low);
  color: var(--fg2);
}
blockquote.plain-quote > :first-child { margin-top: 0; }
blockquote.plain-quote > :last-child { margin-bottom: 0; }

/* Tables */
.tbl-wrap {
  width: 100%;
  overflow-x: auto;
  margin: 14px 0;
  border-radius: 12px;
  border: 1px solid var(--line);
  background: var(--bg-low);
  -webkit-overflow-scrolling: touch;
}
.md table {
  border-collapse: collapse;
  width: 100%;
  min-width: max-content;
  font-size: 0.9em;
  line-height: 1.45;
}
.md th, .md td {
  padding: 8px 12px;
  border-bottom: 1px solid var(--line);
  border-right: 1px solid var(--line);
  text-align: left;
  vertical-align: top;
  max-width: 280px;
}
.md th:last-child, .md td:last-child { border-right: none; }
.md tbody tr:last-child td { border-bottom: none; }
.md thead th {
  background: var(--bg-high);
  color: var(--accent);
  font-family: -apple-system, BlinkMacSystemFont, 'Roboto', sans-serif;
  font-weight: 700;
  font-size: 0.92em;
}
.md tbody tr:nth-child(even) td {
  background: ${if (palette.isDark) "rgba(255,255,255,0.02)" else "rgba(0,0,0,0.02)"};
}

/* Links & footnotes */
a.wikilink {
  color: var(--accent);
  text-decoration: underline;
  text-decoration-thickness: 1px;
  text-underline-offset: 2px;
  cursor: pointer;
}
a.wikilink.missing {
  color: var(--fg2);
  text-decoration: none;
  border-bottom: 1px dashed var(--fg2);
}
a.ext-link { color: var(--accent); }
sup.fnref { font-size: 0.72em; line-height: 0; margin-left: 1px; }
a.fn-link {
  color: var(--accent);
  font-weight: 700;
  text-decoration: none;
  padding: 2px 3px;
}
.footnotes {
  margin-top: 28px;
  padding-top: 14px;
  border-top: 1px solid var(--line);
  font-size: 0.88em;
  color: var(--fg2);
}
.footnotes-title {
  font-family: -apple-system, BlinkMacSystemFont, 'Roboto', sans-serif;
  font-weight: 700;
  font-size: 0.95em;
  color: var(--fg);
  margin-bottom: 8px;
}
.footnotes ol { padding-left: 1.4em; margin: 0; }
.footnotes li { margin: 6px 0; scroll-margin-top: 18px; }

/* Figures */
.fig-row {
  display: flex; flex-wrap: wrap; gap: 10px;
  margin: 14px 0;
}
figure.qbank-fig {
  flex: 1 1 260px;
  margin: 14px 0;
  padding: 10px;
  border-radius: 16px;
  border: 1px solid var(--line);
  background: var(--bg-low);
}
.fig-row figure.qbank-fig { margin: 0; }
.fig-stage {
  position: relative;
  border-radius: 12px;
  background: #ffffff;
  overflow: hidden;
  min-height: 64px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
}
.fig-stage img {
  display: block;
  max-width: 100%;
  max-height: 420px;
  height: auto;
  object-fit: contain;
}
.fig-fallback {
  display: none;
  width: 100%;
  padding: 14px 12px;
  background: var(--bg-mid);
  color: var(--fg2);
  font-family: -apple-system, BlinkMacSystemFont, 'Roboto', sans-serif;
  font-size: 13px;
  text-align: left;
  cursor: pointer;
}
.fig-fallback strong { display: block; color: var(--fg); margin-bottom: 2px; }
figure.qbank-fig.fig-err .fig-stage { background: var(--bg-mid); }
figure.qbank-fig.fig-err .fig-stage img { display: none; }
figure.qbank-fig.fig-err .fig-fallback { display: block; }
figure.qbank-fig figcaption {
  margin-top: 8px;
  padding: 0 4px;
  font-size: 0.84em;
  font-style: italic;
  color: var(--fg2);
}

/* Done card */
.done-card {
  margin-top: 26px;
  padding: 16px;
  border-radius: 18px;
  border: 1px solid var(--line);
  background: var(--bg-low);
  font-family: -apple-system, BlinkMacSystemFont, 'Roboto', sans-serif;
}
.done-title {
  font-size: 15px; font-weight: 600; color: var(--fg);
  margin-bottom: 12px;
}
.done-btn {
  display: block; width: 100%; min-height: 48px;
  border: none; border-radius: 999px;
  background: var(--accent); color: ${if (palette.isDark) "#041a18" else "#ffffff"};
  font-size: 15px; font-weight: 700;
  cursor: pointer;
}
.done-card.is-done .done-btn {
  background: var(--bg-high);
  color: var(--fg);
  border: 1px solid var(--line);
}
</style>
</head>
<body>
<article class="md" id="articleRoot">
$pillsHtml${compiled.bodyHtml}
$doneCardHtml
</article>
<script id="qbank-math-data" type="application/json">$mathJson</script>
<script src="${KATEX_PREFIX}katex.min.js"></script>
<script>
(function () {
  function renderAllMath() {
    var dataEl = document.getElementById('qbank-math-data');
    if (!dataEl) return;
    var items = [];
    try { items = JSON.parse(dataEl.textContent || '[]'); } catch (e) { items = []; }
    var slots = document.querySelectorAll('.math-slot');
    for (var i = 0; i < slots.length; i++) {
      var idx = parseInt(slots[i].getAttribute('data-mi'), 10);
      var it = items[idx];
      if (!it) continue;
      if (typeof katex !== 'undefined') {
        try {
          katex.render(it.t, slots[i], { displayMode: !!it.d, throwOnError: false, strict: false });
        } catch (e) {
          slots[i].textContent = it.t;
        }
      } else {
        slots[i].textContent = it.t;
      }
    }
  }
  function fitWideMath() {
    var els = document.querySelectorAll('.katex-display');
    for (var i = 0; i < els.length; i++) {
      var el = els[i];
      el.style.fontSize = '';
      var box = el.closest('blockquote, .callout-body, td, article') || el.parentElement;
      if (!box) continue;
      var avail = box.clientWidth - 16;
      if (avail > 80 && el.scrollWidth > avail) {
        var ratio = Math.max(0.74, avail / el.scrollWidth);
        el.style.fontSize = (ratio * 100).toFixed(1) + '%';
      }
    }
  }
  renderAllMath();
  fitWideMath();
  if (document.fonts && document.fonts.ready) {
    document.fonts.ready.then(fitWideMath);
  }
  window.addEventListener('resize', fitWideMath);

  // Wire figure zoom & retry
  var figs = document.querySelectorAll('figure.qbank-fig');
  for (var f = 0; f < figs.length; f++) {
    (function (fig) {
      var img = fig.querySelector('img');
      var stage = fig.querySelector('.fig-stage');
      var file = fig.getAttribute('data-file') || '';
      var caption = fig.getAttribute('data-caption') || '';
      if (img) {
        img.addEventListener('error', function () { fig.classList.add('fig-err'); });
        img.addEventListener('load', function () { fig.classList.remove('fig-err'); });
      }
      if (stage) {
        stage.addEventListener('click', function () {
          if (fig.classList.contains('fig-err')) {
            fig.classList.remove('fig-err');
            if (img) {
              var base = img.getAttribute('data-src') || img.src;
              img.src = base + (base.indexOf('?') >= 0 ? '&' : '?') + 'r=' + Date.now();
            }
          } else if (window.QBankBridge && window.QBankBridge.openFigure) {
            window.QBankBridge.openFigure(file, caption);
          }
        });
      }
    })(figs[f]);
  }

  // Wire wikilinks & footnotes
  document.addEventListener('click', function (e) {
    var a = e.target.closest ? e.target.closest('a') : null;
    if (!a) return;
    if (a.classList.contains('wikilink')) {
      e.preventDefault();
      var target = a.getAttribute('data-target') || '';
      if (window.QBankBridge && window.QBankBridge.openWikilink) {
        window.QBankBridge.openWikilink(target);
      }
    } else if (a.classList.contains('fn-link')) {
      e.preventDefault();
      var fnId = a.getAttribute('data-fn') || '';
      var el = document.getElementById('fn-' + fnId);
      if (el && el.scrollIntoView) el.scrollIntoView({ behavior: 'smooth', block: 'center' });
    }
  });

  // Scroll telemetry to native TopAppBar progress bar & Save Section star
  var headings = Array.prototype.slice.call(document.querySelectorAll('h1[id], h2[id], h3[id], h4[id]'));
  var scrollTimer = null;
  function reportScroll() {
    var doc = document.documentElement;
    var maxScroll = Math.max(0, doc.scrollHeight - window.innerHeight);
    var frac = maxScroll > 0 ? Math.min(1, Math.max(0, window.scrollY / maxScroll)) : 0;
    var activeHeading = headings.length ? (headings[0].getAttribute('data-heading-title') || headings[0].textContent || '') : '';
    for (var i = 0; i < headings.length; i++) {
      var rect = headings[i].getBoundingClientRect();
      if (rect.top <= 48) {
        activeHeading = headings[i].getAttribute('data-heading-title') || headings[i].textContent || '';
      } else {
        break;
      }
    }
    if (window.QBankBridge && window.QBankBridge.onScroll) {
      window.QBankBridge.onScroll(frac, activeHeading);
    }
  }
  window.addEventListener('scroll', function () {
    if (scrollTimer) return;
    scrollTimer = setTimeout(function () {
      scrollTimer = null;
      reportScroll();
    }, 60);
  }, { passive: true });
  setTimeout(reportScroll, 120);

  // Native control hooks (live prefs, TOC jump, saved position restore, done toggle)
  window.qbankUpdatePrefs = function (fontSizePx, useSerif) {
    document.documentElement.style.setProperty('--body-size', fontSizePx + 'px');
    document.documentElement.style.setProperty('--body-font', useSerif
      ? "Georgia, 'Times New Roman', serif"
      : "-apple-system, BlinkMacSystemFont, 'Roboto', 'Segoe UI', sans-serif");
    setTimeout(fitWideMath, 30);
  };
  window.qbankScrollToFraction = function (frac) {
    var doc = document.documentElement;
    var maxScroll = Math.max(0, doc.scrollHeight - window.innerHeight);
    window.scrollTo(0, Math.round(maxScroll * Math.min(1, Math.max(0, frac))));
    reportScroll();
  };
  window.qbankScrollToHeading = function (index, normKey) {
    var target = null;
    if (typeof index === 'number' && index >= 0 && index < headings.length) {
      target = headings[index];
    }
    if (!target && normKey) {
      var low = normKey.toLowerCase();
      for (var i = 0; i < headings.length; i++) {
        var t = (headings[i].getAttribute('data-heading-title') || headings[i].textContent || '').toLowerCase().replace(/[^a-z0-9]+/g, ' ').trim();
        if (t === low || t.indexOf(low) >= 0 || low.indexOf(t) >= 0) { target = headings[i]; break; }
      }
    }
    if (target && target.scrollIntoView) {
      target.scrollIntoView({ behavior: 'smooth', block: 'start' });
      setTimeout(reportScroll, 280);
    }
  };
  window.qbankToggleDone = function () {
    if (window.QBankBridge && window.QBankBridge.onToggleDone) {
      window.QBankBridge.onToggleDone();
    }
  };
  window.qbankSetDoneState = function (isDone) {
    var card = document.getElementById('doneCard');
    var title = document.getElementById('doneTitle');
    var btn = document.getElementById('doneBtn');
    if (!card || !title || !btn) return;
    if (isDone) {
      card.classList.add('is-done');
      title.textContent = 'You finished this reading pack.';
      btn.textContent = '✓ Marked as done';
    } else {
      card.classList.remove('is-done');
      title.textContent = 'Finished reading?';
      btn.textContent = 'Mark as done';
    }
  };
})();
</script>
</body>
</html>
        """.trimIndent()
    }

    /**
     * Compact offline KaTeX HTML snippet for display formulas inside Drills and Cards.
     */
    fun buildFormulaSnippetHtml(
        rawTex: String,
        textColorHex: String,
        bgColorHex: String,
        fontSizeSp: Float = 16f,
        displayMode: Boolean = true,
    ): String {
        val norm = beautifyTex(rawTex, displayMode = displayMode)
        val payload = JSONObject().put("t", norm).put("d", displayMode).toString().replace("</", "<\\/")
        return """
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
<link rel="stylesheet" href="${KATEX_PREFIX}katex.min.css" />
<style>
html, body {
  margin: 0; padding: 0;
  background: $bgColorHex;
  color: $textColorHex;
  font-size: ${fontSizeSp}px;
  overflow-x: auto;
  overflow-y: hidden;
}
#formulaWrap {
  padding: 6px 4px;
  text-align: center;
  width: 100%;
  box-sizing: border-box;
}
.katex { font-size: 1.08em; color: $textColorHex; }
.katex-display { margin: 0 !important; }
</style>
</head>
<body>
<div id="formulaWrap"></div>
<script id="f-data" type="application/json">$payload</script>
<script src="${KATEX_PREFIX}katex.min.js"></script>
<script>
(function () {
  var el = document.getElementById('formulaWrap');
  var d = JSON.parse(document.getElementById('f-data').textContent || '{}');
  if (typeof katex !== 'undefined') {
    try { katex.render(d.t || '', el, { displayMode: !!d.d, throwOnError: false, strict: false }); }
    catch (e) { el.textContent = d.t || ''; }
  } else {
    el.textContent = d.t || '';
  }
  function fitAndNotify() {
    var k = el.querySelector('.katex-display, .katex');
    if (k) {
      k.style.fontSize = '';
      var avail = (document.documentElement.clientWidth || window.innerWidth) - 12;
      if (avail > 80 && k.scrollWidth > avail) {
        var ratio = Math.max(0.74, avail / k.scrollWidth);
        k.style.fontSize = (ratio * 100).toFixed(1) + '%';
      }
    }
    var h = Math.ceil(document.body.scrollHeight || el.offsetHeight || 40);
    if (window.FormulaBridge && window.FormulaBridge.onHeight) {
      window.FormulaBridge.onHeight(h);
    }
  }
  setTimeout(fitAndNotify, 30);
  if (document.fonts && document.fonts.ready) {
    document.fonts.ready.then(fitAndNotify);
  }
  window.addEventListener('resize', fitAndNotify);
})();
</script>
</body>
</html>
        """.trimIndent()
    }

    // -------------------------------------------------------------------------
    // Internal Markdown parsing helpers
    // -------------------------------------------------------------------------

    private fun extractFootnotes(body: String): Pair<String, List<Pair<String, String>>> {
        val defs = LinkedHashMap<String, String>()
        val withoutDefs = FOOTNOTE_DEF_RE.replace(body) { m ->
            val id = m.groupValues[1].trim()
            val def = m.groupValues[2].replace(Regex("\\s*\\n\\s*"), " ").trim()
            if (id.isNotEmpty() && def.isNotEmpty()) defs[id] = def
            ""
        }
        if (defs.isEmpty()) return body to emptyList()

        val order = ArrayList<String>()
        val nums = HashMap<String, Int>()
        val replaced = FOOTNOTE_REF_RE.replace(withoutDefs) { m ->
            val id = m.groupValues[1].trim()
            if (id !in defs) return@replace m.value
            val num = nums.getOrPut(id) {
                order.add(id)
                order.size
            }
            "\u0003FN:$id:$num\u0003"
        }
        val orderedDefs = order.map { id -> id to defs.getValue(id) }
        return replaced to orderedDefs
    }

    private fun extractMath(text: String, store: MutableList<MathSlot>): String {
        var out = DISPLAY_MATH_RE.replace(text) { m ->
            val tex = beautifyTex(m.groupValues[1], displayMode = true)
            val idx = store.size
            store.add(MathSlot(tex = tex, display = true))
            "\u0001M$idx\u0001"
        }
        out = INLINE_MATH_RE.replace(out) { m ->
            val tex = normalizeTexForKatex(m.groupValues[1])
            val idx = store.size
            store.add(MathSlot(tex = tex, display = false))
            "\u0001M$idx\u0001"
        }
        return out
    }

    private fun expandMathTokens(html: String, store: List<MathSlot>): String {
        if (store.isEmpty()) return html
        return MATH_TOKEN_RE.replace(html) { m ->
            val idx = m.groupValues[1].toIntOrNull() ?: return@replace ""
            val slot = store.getOrNull(idx) ?: return@replace ""
            if (slot.display) {
                "<div class=\"math-slot math-display\" data-mi=\"$idx\"></div>"
            } else {
                "<span class=\"math-slot\" data-mi=\"$idx\"></span>"
            }
        }
    }

    private fun renderBlocks(
        lines: List<String>,
        out: StringBuilder,
        resolveLink: (String) -> Boolean,
        headings: MutableList<HeadingAnchor>,
        slugCounts: MutableMap<String, Int>,
        captureHeadings: Boolean,
    ) {
        var i = 0
        while (i < lines.size) {
            val rawLine = lines[i]
            val trimmed = rawLine.trim()
            if (trimmed.isEmpty()) {
                i++
                continue
            }

            // Pure display-math token line
            if (trimmed.matches(Regex("^\u0001M\\d+\u0001$"))) {
                out.append(trimmed).append('\n')
                i++
                continue
            }

            // Fenced code block
            if (trimmed.startsWith("```")) {
                i++
                val code = StringBuilder()
                while (i < lines.size && !lines[i].trim().startsWith("```")) {
                    if (code.isNotEmpty()) code.append('\n')
                    code.append(lines[i])
                    i++
                }
                if (i < lines.size) i++
                out.append("<pre><code>").append(escapeHtml(code.toString())).append("</code></pre>\n")
                continue
            }

            // Horizontal divider
            if (trimmed == "---" || trimmed == "***" || trimmed == "___") {
                out.append("<hr />\n")
                i++
                continue
            }

            // Heading (# to ####)
            val headingMatch = HEADING_RE.matchEntire(trimmed)
            if (headingMatch != null) {
                val level = headingMatch.groupValues[1].length.coerceIn(1, 4)
                val titleRaw = headingMatch.groupValues[2].trim()
                val titleClean = titleRaw.replace(MATH_TOKEN_RE, "").trim().ifEmpty { titleRaw }
                if (captureHeadings) {
                    val baseSlug = slugify(titleClean)
                    val count = (slugCounts[baseSlug] ?: 0) + 1
                    slugCounts[baseSlug] = count
                    val id = if (count == 1) "sec-$baseSlug" else "sec-$baseSlug-$count"
                    headings.add(HeadingAnchor(id = id, level = level, title = titleClean))
                    out.append("<h").append(level)
                        .append(" id=\"").append(escapeAttr(id)).append("\"")
                        .append(" data-heading-title=\"").append(escapeAttr(titleClean)).append("\">")
                        .append(renderInlineHtml(titleRaw, resolveLink))
                        .append("</h").append(level).append(">\n")
                } else {
                    out.append("<h").append(level).append(">")
                        .append(renderInlineHtml(titleRaw, resolveLink))
                        .append("</h").append(level).append(">\n")
                }
                i++
                continue
            }

            // Pure figure line (![[fig.png|480]] or side-by-side embeds)
            val figs = if (trimmed.startsWith("![")) FigureHelper.parseFigureLine(trimmed) else emptyList()
            if (figs.isNotEmpty()) {
                if (figs.size > 1) out.append("<div class=\"fig-row\">\n")
                for (fig in figs) {
                    appendFigureHtml(out, fig.file, fig.caption)
                }
                if (figs.size > 1) out.append("</div>\n")
                i++
                continue
            }

            // Blockquote or Obsidian Callout (supports nested callouts & all rich blocks inside!)
            if (trimmed.startsWith(">")) {
                val qLines = ArrayList<String>()
                while (i < lines.size && lines[i].trim().startsWith(">")) {
                    val stripped = lines[i].trimStart().removePrefix(">").let {
                        if (it.startsWith(" ")) it.substring(1) else it
                    }
                    qLines.add(stripped)
                    i++
                }
                renderBlockquoteOrCallout(qLines, out, resolveLink, headings, slugCounts)
                continue
            }

            // Markdown table
            if (trimmed.contains("|") && i + 1 < lines.size && TABLE_SEP_RE.matches(lines[i + 1].trim())) {
                val headers = splitTableRow(trimmed)
                val aligns = splitTableRow(lines[i + 1].trim()).map { sep ->
                    val s = sep.trim()
                    when {
                        s.startsWith(":") && s.endsWith(":") -> "center"
                        s.endsWith(":") -> "right"
                        else -> "left"
                    }
                }
                i += 2
                val rows = ArrayList<List<String>>()
                while (i < lines.size) {
                    val rowTrim = lines[i].trim()
                    if (rowTrim.isEmpty() || !rowTrim.contains("|")) break
                    rows.add(splitTableRow(rowTrim))
                    i++
                }
                out.append("<div class=\"tbl-wrap\"><table><thead><tr>")
                headers.forEachIndexed { colIdx, h ->
                    val align = aligns.getOrElse(colIdx) { "left" }
                    out.append("<th style=\"text-align:$align\">")
                        .append(renderInlineHtml(h, resolveLink))
                        .append("</th>")
                }
                out.append("</tr></thead><tbody>\n")
                for (row in rows) {
                    out.append("<tr>")
                    for (colIdx in 0 until maxOf(headers.size, row.size)) {
                        val cell = row.getOrElse(colIdx) { "" }
                        val align = aligns.getOrElse(colIdx) { "left" }
                        out.append("<td style=\"text-align:$align\">")
                            .append(renderInlineHtml(cell, resolveLink))
                            .append("</td>")
                    }
                    out.append("</tr>\n")
                }
                out.append("</tbody></table></div>\n")
                continue
            }

            // Ordered or unordered list (including nested indentation)
            val ordMatch = ORDERED_ITEM_RE.matchEntire(rawLine)
            val unordMatch = if (ordMatch == null) UNORDERED_ITEM_RE.matchEntire(rawLine) else null
            if (ordMatch != null || unordMatch != null) {
                i = renderList(lines, i, out, resolveLink)
                continue
            }

            // Paragraph (accumulate lines until next block boundary)
            val pLines = ArrayList<String>()
            while (i < lines.size) {
                val cur = lines[i]
                val t = cur.trim()
                if (t.isEmpty() ||
                    t.matches(Regex("^\u0001M\\d+\u0001$")) ||
                    t.startsWith("```") ||
                    t == "---" || t == "***" || t == "___" ||
                    HEADING_RE.matches(t) ||
                    t.startsWith(">") ||
                    (t.startsWith("![") && FigureHelper.parseFigureLine(t).isNotEmpty()) ||
                    ORDERED_ITEM_RE.matches(cur) ||
                    UNORDERED_ITEM_RE.matches(cur) ||
                    (t.contains("|") && i + 1 < lines.size && TABLE_SEP_RE.matches(lines[i + 1].trim()))
                ) {
                    break
                }
                pLines.add(t)
                i++
            }
            if (pLines.isNotEmpty()) {
                out.append("<p>")
                    .append(renderInlineHtml(pLines.joinToString(" "), resolveLink))
                    .append("</p>\n")
            }
        }
    }

    private fun renderBlockquoteOrCallout(
        qLines: List<String>,
        out: StringBuilder,
        resolveLink: (String) -> Boolean,
        headings: MutableList<HeadingAnchor>,
        slugCounts: MutableMap<String, Int>,
    ) {
        val first = qLines.firstOrNull()?.trim().orEmpty()
        val calloutMatch = CALLOUT_HEAD_RE.matchEntire(first)
        if (calloutMatch != null) {
            val type = calloutMatch.groupValues[1].lowercase()
            val fold = calloutMatch.groupValues[2]
            val rawTitle = calloutMatch.groupValues[3].trim()
            val titleHtml = if (rawTitle.isNotEmpty()) {
                renderInlineHtml(rawTitle, resolveLink)
            } else {
                escapeHtml(CALLOUT_LABELS[type] ?: type.replaceFirstChar { it.uppercase() })
            }
            val bodyLines = qLines.drop(1)
            val icon = calloutIconFor(type)
            if (fold.isNotEmpty()) {
                val openAttr = if (fold == "+") " open" else ""
                out.append("<details class=\"callout callout-").append(escapeAttr(type))
                    .append(" callout-fold\"").append(openAttr).append(">\n")
                out.append("<summary class=\"callout-head\"><span>").append(icon).append("</span><span>")
                    .append(titleHtml).append("</span></summary>\n")
                out.append("<div class=\"callout-body\">\n")
                renderBlocks(bodyLines, out, resolveLink, headings, slugCounts, captureHeadings = false)
                out.append("</div>\n</details>\n")
            } else {
                out.append("<div class=\"callout callout-").append(escapeAttr(type)).append("\">\n")
                out.append("<div class=\"callout-head\"><span>").append(icon).append("</span><span>")
                    .append(titleHtml).append("</span></div>\n")
                out.append("<div class=\"callout-body\">\n")
                renderBlocks(bodyLines, out, resolveLink, headings, slugCounts, captureHeadings = false)
                out.append("</div>\n</div>\n")
            }
        } else {
            out.append("<blockquote class=\"plain-quote\">\n")
            renderBlocks(qLines, out, resolveLink, headings, slugCounts, captureHeadings = false)
            out.append("</blockquote>\n")
        }
    }

    private fun calloutIconFor(type: String): String = when (type) {
        "abstract", "summary" -> "☰"
        "tip", "hint" -> "✦"
        "info" -> "ℹ"
        "example" -> "✎"
        "success", "check", "done" -> "✓"
        "question", "help", "faq" -> "?"
        "warning", "caution", "attention" -> "▲"
        "important", "danger", "error", "bug" -> "!"
        "quote", "cite" -> "“"
        else -> "•"
    }

    private fun renderList(
        lines: List<String>,
        startIndex: Int,
        out: StringBuilder,
        resolveLink: (String) -> Boolean,
    ): Int {
        val firstOrd = ORDERED_ITEM_RE.matchEntire(lines[startIndex])
        val firstUnord = if (firstOrd == null) UNORDERED_ITEM_RE.matchEntire(lines[startIndex]) else null
        val isOrdered = firstOrd != null
        val baseIndent = (firstOrd?.groupValues?.get(1) ?: firstUnord?.groupValues?.get(1) ?: "").length
        val tag = if (isOrdered) "ol" else "ul"
        val startNum = firstOrd?.groupValues?.get(2)?.toIntOrNull() ?: 1
        if (isOrdered && startNum > 1) {
            out.append("<ol start=\"").append(startNum).append("\">\n")
        } else {
            out.append("<").append(tag).append(">\n")
        }

        var i = startIndex
        while (i < lines.size) {
            val line = lines[i]
            if (line.isBlank()) break
            val mOrd = ORDERED_ITEM_RE.matchEntire(line)
            val mUnord = if (mOrd == null) UNORDERED_ITEM_RE.matchEntire(line) else null
            if (mOrd == null && mUnord == null) break

            val indent = (mOrd?.groupValues?.get(1) ?: mUnord?.groupValues?.get(1) ?: "").length
            val itemOrdered = mOrd != null
            if (indent < baseIndent) break
            if (indent == baseIndent && itemOrdered != isOrdered) break

            if (indent > baseIndent) {
                // Nested sub-list
                i = renderList(lines, i, out, resolveLink)
                continue
            }

            val itemText = mOrd?.groupValues?.get(3) ?: mUnord?.groupValues?.get(2) ?: ""
            out.append("<li>").append(renderInlineHtml(itemText, resolveLink))
            i++

            // Check if next line is an indented nested list belonging to this item
            if (i < lines.size) {
                val nextOrd = ORDERED_ITEM_RE.matchEntire(lines[i])
                val nextUnord = if (nextOrd == null) UNORDERED_ITEM_RE.matchEntire(lines[i]) else null
                val nextIndent = (nextOrd?.groupValues?.get(1) ?: nextUnord?.groupValues?.get(1) ?: "").length
                if ((nextOrd != null || nextUnord != null) && nextIndent > baseIndent) {
                    out.append('\n')
                    i = renderList(lines, i, out, resolveLink)
                }
            }
            out.append("</li>\n")
        }
        out.append("</").append(tag).append(">\n")
        return i
    }

    private fun renderInlineHtml(raw: String, resolveLink: (String) -> Boolean): String {
        // Protect inline code spans first so *, _, [[...]] inside `code` stay literal
        val codeSpans = ArrayList<String>()
        var text = CODE_SPAN_RE.replace(raw) { m ->
            val idx = codeSpans.size
            codeSpans.add("<code>${escapeHtml(m.groupValues[1])}</code>")
            "\u0004C$idx\u0004"
        }

        // Convert inline <br> / <br/> markers to a safe token before HTML-escaping
        text = text.replace(Regex("<br\\s*/?>", RegexOption.IGNORE_CASE), "\u0004BR\u0004")

        // Protect Obsidian embeds / wikilinks
        val links = ArrayList<String>()
        text = WIKILINK_RE.replace(text) { m ->
            val bang = m.groupValues[1]
            val inner = m.groupValues[2]
            val parts = inner.split('|')
            val target = parts[0].trim()
            val alias = parts.getOrNull(1)?.trim().orEmpty()
            val idx = links.size
            if (bang == "!") {
                val caption = alias.takeIf { it.isNotBlank() && !it.all(Char::isDigit) }
                    ?: FigureHelper.humanizeFilename(target)
                val figSb = StringBuilder()
                appendFigureHtml(figSb, target, caption)
                links.add(figSb.toString())
            } else {
                val label = alias.ifEmpty { target.substringBefore('#').ifEmpty { target.removePrefix("#") } }
                val exists = resolveLink(target)
                val cls = if (exists) "wikilink" else "wikilink missing"
                links.add(
                    "<a class=\"$cls\" href=\"#\" data-target=\"${escapeAttr(target)}\">${escapeHtml(label)}</a>",
                )
            }
            "\u0004L$idx\u0004"
        }

        // Inline markdown images ![alt](file)
        text = MD_IMAGE_INLINE_RE.replace(text) { m ->
            val alt = m.groupValues[1].trim()
            val target = m.groupValues[2].trim()
            val idx = links.size
            val caption = alt.ifBlank { FigureHelper.humanizeFilename(target) }
            val figSb = StringBuilder()
            appendFigureHtml(figSb, target, caption)
            links.add(figSb.toString())
            "\u0004L$idx\u0004"
        }

        // External markdown links [label](https://...)
        text = MD_LINK_RE.replace(text) { m ->
            val label = m.groupValues[1]
            val url = m.groupValues[2]
            val idx = links.size
            links.add(
                "<a class=\"ext-link\" href=\"${escapeAttr(url)}\">${escapeHtml(label)}</a>",
            )
            "\u0004L$idx\u0004"
        }

        // Escape remaining raw HTML so arbitrary tags/scripts can never execute
        var html = escapeHtml(text)

        // Restore footnote markers -> clickable superscripts
        html = Regex("\u0003FN:([^:\u0003]+):(\\d+)\u0003").replace(html) { m ->
            val id = m.groupValues[1]
            val num = m.groupValues[2]
            "<sup class=\"fnref\"><a href=\"#fn-${escapeAttr(id)}\" class=\"fn-link\" data-fn=\"${escapeAttr(id)}\">$num</a></sup>"
        }

        // Rich text spans: ==highlight==, ~~strike~~, **bold**, __bold__, *italic*
        html = Regex("==([^=\\n]+)==").replace(html, "<mark>$1</mark>")
        html = Regex("~~([^~\\n]+)~~").replace(html, "<del>$1</del>")
        html = Regex("\\*\\*(?!\\s)([^\\n]+?)(?<!\\s)\\*\\*").replace(html, "<strong>$1</strong>")
        html = Regex("__(?!\\s)([^\\n]+?)(?<!\\s)__").replace(html, "<strong>$1</strong>")
        html = Regex("(?<!\\*)\\*(?!\\s|\\*)([^\\n*]+?)(?<!\\s)\\*(?!\\*)").replace(html, "<em>$1</em>")

        // Restore protected tokens
        html = html.replace("\u0004BR\u0004", "<br />")
        html = Regex("\u0004L(\\d+)\u0004").replace(html) { m ->
            links.getOrElse(m.groupValues[1].toInt()) { "" }
        }
        html = Regex("\u0004C(\\d+)\u0004").replace(html) { m ->
            codeSpans.getOrElse(m.groupValues[1].toInt()) { "" }
        }
        return html
    }

    private fun appendFigureHtml(out: StringBuilder, file: String, caption: String) {
        val encodedFile = URLEncoder.encode(file, "UTF-8").replace("+", "%20")
        val src = "$FIGURE_ENDPOINT?file=$encodedFile"
        out.append("<figure class=\"qbank-fig\" data-file=\"").append(escapeAttr(file))
            .append("\" data-caption=\"").append(escapeAttr(caption)).append("\">\n")
        out.append("<div class=\"fig-stage\">")
        out.append("<img src=\"").append(escapeAttr(src)).append("\" data-src=\"").append(escapeAttr(src))
            .append("\" loading=\"lazy\" alt=\"").append(escapeAttr(caption.ifBlank { file })).append("\" />")
        out.append("<div class=\"fig-fallback\"><strong>Figure: ").append(escapeHtml(caption.ifBlank { file }))
            .append("</strong>Connect GitHub in Settings to see diagrams · Tap to retry</div>")
        out.append("</div>\n")
        if (caption.isNotBlank()) {
            out.append("<figcaption>").append(escapeHtml(caption)).append("</figcaption>\n")
        }
        out.append("</figure>\n")
    }

    private fun splitTableRow(line: String): List<String> {
        var s = line.trim()
        if (s.startsWith("|")) s = s.substring(1)
        if (s.endsWith("|")) s = s.substring(0, s.length - 1)
        return s.split('|').map { it.trim() }
    }

    private fun slugify(text: String): String =
        text.lowercase()
            .replace(Regex("[^a-z0-9]+"), "-")
            .trim('-')
            .ifEmpty { "section" }

    private fun escapeHtml(s: String): String = buildString(s.length) {
        for (ch in s) {
            when (ch) {
                '&' -> append("&amp;")
                '<' -> append("&lt;")
                '>' -> append("&gt;")
                '"' -> append("&quot;")
                '\'' -> append("&#39;")
                else -> append(ch)
            }
        }
    }

    private fun escapeAttr(s: String): String = escapeHtml(s)
}
