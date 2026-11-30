package com.example.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.em
import com.example.domain.TexText
import com.example.ui.theme.JetBrainsMonoFamily

/**
 * Inline text for notes, drills and cards: **bold**, *italic*, `code`, [[wiki links]] and
 * `$TeX$` math. Math is drawn natively (raised and lowered runs) through [TexText].
 *
 * When [resolveLink] and [onLinkClick] are provided, resolved `[[target]]` / `[[target|label]]`
 * links render as tappable links in [accent] with underline, while unresolved links render as
 * plain text. Image embeds `![[...]]` are stripped as before.
 */
fun markdownInline(
    raw: String,
    accent: Color,
    codeBg: Color,
    resolveLink: ((String) -> Boolean)? = null,
    onLinkClick: ((String) -> Unit)? = null,
): AnnotatedString = buildAnnotatedString {
    val text = raw
        .replace(EMBED_RE, "")
        .replace(MD_LINK_RE, "$1")
        .replace(BR_RE, "\n")
        .replace(HTML_TAG_RE, "")
    var cursor = 0
    for (m in MATH_RE.findAll(text)) {
        if (m.range.first > cursor) {
            appendWikiAndRich(
                text = text.substring(cursor, m.range.first),
                accent = accent,
                codeBg = codeBg,
                resolveLink = resolveLink,
                onLinkClick = onLinkClick,
            )
        }
        val tex = m.groupValues[1].ifEmpty { m.groupValues[2] }
        appendTex(tex)
        cursor = m.range.last + 1
    }
    if (cursor < text.length) {
        appendWikiAndRich(
            text = text.substring(cursor),
            accent = accent,
            codeBg = codeBg,
            resolveLink = resolveLink,
            onLinkClick = onLinkClick,
        )
    }
}

/** A whole string of TeX (no dollar signs), e.g. a display formula. */
fun texAnnotated(tex: String): AnnotatedString = buildAnnotatedString { appendTex(tex) }

private val EMBED_RE = Regex("!\\[\\[[^\\]]*\\]\\]")
private val WIKILINK_RE = Regex("\\[\\[([^\\]|]+)(?:\\|([^\\]]+))?\\]\\]")
private val MD_LINK_RE = Regex("\\[([^\\]]+)\\]\\((?:[^)]+)\\)")
private val BR_RE = Regex("<br\\s*/?>")
private val HTML_TAG_RE = Regex("</?(sup|sub|span|b|i|u|em|strong)[^>]*>")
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

private val RICH_SPAN_RE = Regex("(\\*\\*[^*]+\\*\\*|__[^_]+__|`[^`]+`|\\*[^*\\s][^*]*\\*)")

private fun AnnotatedString.Builder.appendWikiAndRich(
    text: String,
    accent: Color,
    codeBg: Color,
    resolveLink: ((String) -> Boolean)?,
    onLinkClick: ((String) -> Unit)?,
) {
    var cursor = 0
    for (m in WIKILINK_RE.findAll(text)) {
        if (m.range.first > cursor) {
            appendRichSpans(text.substring(cursor, m.range.first), accent, codeBg)
        }
        val target = m.groupValues[1].trim()
        val alias = m.groupValues[2].trim()
        val label = alias.ifEmpty { target.removePrefix("#").trim().ifEmpty { target } }
        val clickable = resolveLink != null && onLinkClick != null && resolveLink(target)
        if (clickable) {
            withLink(
                LinkAnnotation.Clickable(
                    tag = target,
                    styles = TextLinkStyles(
                        style = SpanStyle(
                            color = accent,
                            textDecoration = TextDecoration.Underline,
                        ),
                    ),
                ) {
                    onLinkClick?.invoke(target)
                },
            ) {
                append(label)
            }
        } else {
            append(label)
        }
        cursor = m.range.last + 1
    }
    if (cursor < text.length) {
        appendRichSpans(text.substring(cursor), accent, codeBg)
    }
}

private fun AnnotatedString.Builder.appendRichSpans(text: String, accent: Color, codeBg: Color) {
    var cursor = 0
    for (m in RICH_SPAN_RE.findAll(text)) {
        if (m.range.first > cursor) append(text.substring(cursor, m.range.first))
        val tok = m.value
        when {
            tok.startsWith("**") || tok.startsWith("__") -> {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(tok.substring(2, tok.length - 2)) }
            }
            tok.startsWith("`") -> {
                withStyle(SpanStyle(fontFamily = JetBrainsMonoFamily, background = codeBg, color = accent)) {
                    append(" ${tok.substring(1, tok.length - 1)} ")
                }
            }
            else -> {
                withStyle(SpanStyle(fontStyle = FontStyle.Italic)) { append(tok.substring(1, tok.length - 1)) }
            }
        }
        cursor = m.range.last + 1
    }
    if (cursor < text.length) append(text.substring(cursor))
}
