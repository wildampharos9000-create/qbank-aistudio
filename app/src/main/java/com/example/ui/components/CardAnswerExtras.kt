package com.example.ui.components

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.domain.OptionShuffler
import com.example.domain.QuestionCard
import java.net.URLEncoder

private val PRINTED_LETTER_REGEX = Regex(
    """\b(?:option|key|answer|choice|letter)s?\s*\(?[A-D]\b|\b[A-D]\s*(?:->|\u2192)\s*[A-D]\b""",
    RegexOption.IGNORE_CASE,
)

/**
 * Builds a URL-encoded Google search URL from the question stem and its answer text,
 * matching `googleUrl(q)` in the original web app (`views.js`).
 */
fun lookupUrl(card: QuestionCard): String {
    val answerPart = card.answerText.trim().ifEmpty {
        card.acceptedKeys
            .mapNotNull { key -> card.choices[key]?.trim()?.takeIf { it.isNotEmpty() } }
            .joinToString(" ")
    }
    val terms = buildString {
        append(card.q.trim())
        if (answerPart.isNotEmpty()) {
            if (isNotEmpty()) append(' ')
            append(answerPart)
        }
    }.trim()
    val encoded = URLEncoder.encode(terms, Charsets.UTF_8.name()).replace("+", "%20")
    return "https://www.google.com/search?q=$encoded"
}

/**
 * Opens [lookupUrl] in the device's default browser via `ACTION_VIEW`.
 */
fun openLookupUrl(context: Context, card: QuestionCard) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(lookupUrl(card))).apply {
        if (context !is Activity) {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
    }
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        // Ignore if no browser is available on the device.
    }
}

/**
 * Returns a plain-language note explaining letter mapping when options are shuffled and
 * written notes/corrections/flags refer to printed option letters (port of `printedHint(q)`).
 */
fun printedHintText(
    card: QuestionCard,
    shuffleOptions: Boolean,
    shuffleSeed: Int,
    choicesShown: Boolean = card.isMcq,
): String? {
    if (!choicesShown || !shuffleOptions) return null
    val keys = card.acceptedKeys
    if (keys.isEmpty()) return null
    val combinedNotes = listOf(card.myNotes, card.correction, card.flag, card.basis).joinToString(" ")
    if (!PRINTED_LETTER_REGEX.containsMatchIn(combinedNotes)) return null
    val moved = keys.mapNotNull { sourceLetter ->
        val shown = OptionShuffler.displayLetter(card, sourceLetter, shuffleOptions, shuffleSeed)
        if (shown != null && shown != sourceLetter) "$shown here is $sourceLetter in print" else null
    }
    if (moved.isEmpty()) return null
    return "The notes use the letters as printed: ${moved.joinToString(", ")}."
}

/**
 * Formats the revealed answer line using the displayed (possibly shuffled) letter(s) and answer text.
 */
fun formatRevealedAnswerLine(
    card: QuestionCard,
    shuffleOptions: Boolean,
    shuffleSeed: Int,
    choicesShown: Boolean,
    noKeyText: String = "No answer key recorded.",
): String {
    val keys = card.acceptedKeys
    if (keys.isEmpty()) {
        return if (card.answerText.isNotBlank()) "Answer: ${card.answerText}" else noKeyText
    }
    if (!choicesShown) {
        val fallback = keys.mapNotNull { card.choices[it]?.takeIf(String::isNotBlank) }.joinToString(" or ")
        val text = card.answerText.ifBlank { fallback }
        if (text.isBlank()) return noKeyText
        val prefix = if (keys.size > 1 && card.answerText.isBlank()) "Accepted answers: " else "Answer: "
        return "$prefix$text"
    }
    val disp = keys.map { src ->
        OptionShuffler.displayLetter(card, src, shuffleOptions, shuffleSeed) ?: src
    }.joinToString(" or ")
    val prefix = if (keys.size > 1) "Accepted answers: " else "Answer: "
    return buildString {
        append(prefix)
        append(disp)
        if (card.answerText.isNotBlank()) {
            append(" — ")
            append(card.answerText)
        }
    }
}

@Composable
fun PrintedHintBanner(
    hint: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = hint,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier,
    )
}

@Composable
fun LookupAnswerButton(
    card: QuestionCard,
    compact: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    if (compact) {
        TextButton(
            onClick = { openLookupUrl(context, card) },
            shape = CircleShape,
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
            modifier = modifier
                .heightIn(min = 48.dp)
                .semantics { contentDescription = "Look up why this is the answer" },
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
            )
            Spacer(Modifier.width(6.dp))
            Text("Look up")
        }
    } else {
        FilledTonalButton(
            onClick = { openLookupUrl(context, card) },
            shape = CircleShape,
            modifier = modifier.heightIn(min = 48.dp),
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
            )
            Spacer(Modifier.width(8.dp))
            Text("Look up why this is the answer")
        }
    }
}

@Composable
fun VerificationNoteToggle(
    expanded: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .clip(CircleShape)
            .clickable(onClick = onToggle)
            .heightIn(min = 48.dp)
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Icon(
            imageVector = Icons.Outlined.Flag,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp),
        )
        Text(
            text = "Verification note",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Icon(
            imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
            contentDescription = if (expanded) "Hide verification note" else "Show verification note",
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp),
        )
    }
}

@Composable
fun VerificationNoteBody(
    flag: String,
    expanded: Boolean,
    modifier: Modifier = Modifier,
) {
    AnimatedVisibility(
        visible = expanded,
        enter = expandVertically(spring(dampingRatio = 0.8f, stiffness = 420f)) + fadeIn(),
        exit = shrinkVertically(spring(dampingRatio = 0.85f, stiffness = 420f)) + fadeOut(),
        modifier = modifier,
    ) {
        Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = flag,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(14.dp),
            )
        }
    }
}

@Composable
fun VerificationNoteSection(
    flag: String,
    cardId: String,
    modifier: Modifier = Modifier,
) {
    if (flag.isBlank()) return
    var expanded by remember(cardId) { mutableStateOf(false) }
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        VerificationNoteToggle(
            expanded = expanded,
            onToggle = { expanded = !expanded },
        )
        VerificationNoteBody(
            flag = flag,
            expanded = expanded,
        )
    }
}
