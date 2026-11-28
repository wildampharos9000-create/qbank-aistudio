package com.example.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.em
import com.example.domain.TexText
import com.example.ui.theme.JetBrainsMonoFamily

/**
 * Inline text for notes, drills and cards: **bold**, *italic*, `code`, [[wiki links]] and
 * `$TeX$` math. Math is drawn natively (raised and lowered runs) through [TexText].
 */
fun markdownInline(raw: String, accent: Color, codeBg: Color): AnnotatedString = buildAnnotatedString {
    val text = raw
        .replace(Regex("!\\[\\[[^\\]]*\\]\\]"), "")
        .replace(Regex("\\[\\[([^\\]|#]+)(#[^\\]|]*)?\\|([^\\]]+)\\]\\]"), "$3")
        .replace(Regex("\\[\\[([^\\]|#]+)(#[^\\]|]*)?\\]\\]"), "$1")
        .replace(Regex("\\[([^\\]]+)\\]\\((?:[^)]+)\\)"), "$1")
        .replace(Regex("<br\\s*/?>"), "\n")
        .replace(Regex("</?(sup|sub|span|b|i|u|em|strong)[^>]*>"), "")
    var cursor = 0
    for (m in MATH_RE.findAll(text)) {
        if (m.range.first > cursor) appendMarkdownSpans(text.substring(cursor, m.range.first), accent, codeBg)
        val tex = m.groupValues[1].ifEmpty { m.groupValues[2] }
        appendTex(tex)
        cursor = m.range.last + 1
    }
    if (cursor < text.length) appendMarkdownSpans(text.substring(cursor), accent, codeBg)
}

/** A whole string of TeX (no dollar signs), e.g. a display formula. */
fun texAnnotated(tex: String): AnnotatedString = buildAnnotatedString { appendTex(tex) }

private val MATH_RE = Regex("\\$\\$(.+?)\\$\\$|(?<![\\\\\\w])\\$(?!\\s)([^$\\n]+?)(?<!\\s)\\$(?!\\d)")

private val SUP = SpanStyle(baselineShift = BaselineShift.Superscript, fontSize = 0.72.em)
private val SUB = SpanStyle(baselineShift = BaselineShift.Subscript, fontSize = 0.72.em)

fun AnnotatedString.Builder.appendTex(tex: String) {
    for (run in TexText.toRuns(tex)) {
        when (run.shift) {
            TexText.Shift.NONE -> append(run.text)
            TexText.Shift.SUP -> withStyle(SUP) { append(run.text) }
            TexText.Shift.SUB -> withStyle(SUB) { append(run.text) }
        }
    }
}

private val SPAN_RE = Regex("(\\*\\*[^*]+\\*\\*|__[^_]+__|`[^`]+`|\\*[^*\\s][^*]*\\*)")

private fun AnnotatedString.Builder.appendMarkdownSpans(text: String, accent: Color, codeBg: Color) {
    var cursor = 0
    for (m in SPAN_RE.findAll(text)) {
        if (m.range.first > cursor) append(text.substring(cursor, m.range.first))
        val tok = m.value
        when {
            tok.startsWith("**") || tok.startsWith("__") ->
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(tok.substring(2, tok.length - 2)) }
            tok.startsWith("`") ->
                withStyle(SpanStyle(fontFamily = JetBrainsMonoFamily, background = codeBg, color = accent)) {
                    append(" ${tok.substring(1, tok.length - 1)} ")
                }
            else -> withStyle(SpanStyle(fontStyle = FontStyle.Italic)) { append(tok.substring(1, tok.length - 1)) }
        }
        cursor = m.range.last + 1
    }
    if (cursor < text.length) append(text.substring(cursor))
}
