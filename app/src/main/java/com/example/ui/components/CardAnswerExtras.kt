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
            Text("Look up answer")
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

/**
 * Compact floating Google Look-up button positioned bottom-right when an answer is revealed,
 * matching `.why-fab` in the real QBank app (`reskin.js`).
 */
@Composable
fun GoogleLookupFab(
    card: QuestionCard,
    visible: Boolean,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(spring(stiffness = 420f)) + expandVertically(spring(stiffness = 420f)),
        exit = fadeOut(spring(stiffness = 500f)),
        modifier = modifier,
    ) {
        Surface(
            onClick = { openLookupUrl(context, card) },
            shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            shadowElevation = 6.dp,
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f),
            ),
            modifier = Modifier
                .size(48.dp)
                .semantics { contentDescription = "Look up answer on Google" },
        ) {
            androidx.compose.foundation.layout.Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "G",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                    ),
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        }
    }
}

/**
 * Collapsible "Options as printed" disclosure for problem-solving cards whose choices are
 * intentionally hidden during review so the reviewee solves them first (`views.js:printedOptions`).
 */
@Composable
fun PrintedOptionsSection(
    card: QuestionCard,
    shuffleOptions: Boolean,
    shuffleSeed: Int,
    modifier: Modifier = Modifier,
) {
    if (!card.isProblemType || card.choices.isEmpty()) return
    var expanded by remember(card.id) { mutableStateOf(false) }
    val order = remember(card.id, shuffleOptions, shuffleSeed) {
        OptionShuffler.optionOrder(card, shuffleOptions, shuffleSeed)
    }
    val alphabet = "ABCDEFGH"

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Row(
            modifier = Modifier
                .clip(CircleShape)
                .clickable { expanded = !expanded }
                .heightIn(min = 40.dp)
                .padding(horizontal = 4.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = "Options as printed",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            Icon(
                imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                contentDescription = if (expanded) "Hide printed options" else "Show printed options",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp),
            )
        }
        AnimatedVisibility(
            visible = expanded,
            enter = expandVertically(spring(dampingRatio = 0.8f, stiffness = 420f)) + fadeIn(),
            exit = shrinkVertically(spring(dampingRatio = 0.85f, stiffness = 420f)) + fadeOut(),
        ) {
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surfaceContainer,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    order.forEachIndexed { idx, srcLetter ->
                        val disp = alphabet.getOrNull(idx)?.toString() ?: srcLetter
                        val isCorrect = srcLetter in card.acceptedKeys
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top,
                        ) {
                            Text(
                                text = "$disp.",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = if (isCorrect) androidx.compose.ui.text.font.FontWeight.Bold
                                    else androidx.compose.ui.text.font.FontWeight.Medium,
                                ),
                                color = if (isCorrect) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Text(
                                text = card.choices[srcLetter].orEmpty(),
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontWeight = if (isCorrect) androidx.compose.ui.text.font.FontWeight.SemiBold
                                    else androidx.compose.ui.text.font.FontWeight.Normal,
                                ),
                                color = if (isCorrect) MaterialTheme.colorScheme.onSurface
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }
        }
    }
}

