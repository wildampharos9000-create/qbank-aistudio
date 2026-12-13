package com.example.domain

import java.math.BigDecimal
import kotlin.math.pow

/**
 * Pure Kotlin adapter that converts confirmed problem-solving [QuestionCard]s from the
 * question bank into keypad-graded [DrillItemSpec]s (or recall items when the answer is not
 * a single number with optional unit).
 *
 * Ported from `bankUsable`, `NUM_ANS`, and `cardItem` in `qbank-slim/QBank App/web/js/drill.js`.
 */
object BankDrillItem {

    const val BANK_DRILL_ID = "bank"
    const val BANK_ID_PREFIX = "bank:"
    const val DEFAULT_TOLERANCE = 0.015

    data class ParsedNumericAnswer(
        val value: Double,
        val unit: String,
    )

    private val NUM_ANS_RE = Regex(
        """^\s*([-−]?)\s*\$?\s*([\d,]*\.?\d+)(?:\s*[x×]\s*10\s*\^?\s*([-−]?\d+))?\s*([^\d;,]{0,24})$""",
    )

    /** True when [card] is a confirmed problem-solving card with both a question and answer text. */
    fun isUsable(card: QuestionCard): Boolean =
        card.isProblemType &&
            card.status.equals("confirmed", ignoreCase = true) &&
            card.q.isNotBlank() &&
            card.answerText.isNotBlank()

    /**
     * Parses a single numeric answer with optional sign, `$` currency symbol, comma separators,
     * `× 10^n` scientific notation, and trailing unit string (up to 24 non-digit/`;`/`,` chars).
     * Returns `null` when [text] is not a single numeric value.
     */
    fun parseNumericAnswer(text: String): ParsedNumericAnswer? {
        val m = NUM_ANS_RE.matchEntire(text) ?: return null
        val sign = m.groupValues[1]
        val mantissaStr = m.groupValues[2].replace(",", "")
        val expStr = m.groupValues[3]
        val unit = m.groupValues[4].trim()

        var value = mantissaStr.toDoubleOrNull() ?: return null
        if (expStr.isNotEmpty()) {
            val exp = expStr.replace('−', '-').toIntOrNull() ?: return null
            value *= 10.0.pow(exp)
        }
        if (sign.isNotEmpty()) {
            value = -value
        }
        if (!value.isFinite()) return null
        return ParsedNumericAnswer(value = value, unit = unit)
    }

    /** Formats a finite number as a plain decimal string (no `E` notation) for [DrillMathEngine]. */
    fun formatPlainValue(value: Double): String {
        if (!value.isFinite()) return "0"
        if (value == 0.0) return "0"
        return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString()
    }

    /** Builds the worked-solution / reveal text from the card's answer and notes fields. */
    fun buildWorkText(card: QuestionCard): String {
        val sections = buildList {
            add("Answer: ${card.answerText.trim()}")
            if (card.correction.isNotBlank()) add(card.correction.trim())
            if (card.myNotes.isNotBlank()) add(card.myNotes.trim())
            if (card.basis.isNotBlank()) add(card.basis.trim())
        }
        return sections.joinToString("\n\n")
    }

    /** Converts a problem-solving [QuestionCard] into a `DIFFICULT` [DrillItemSpec]. */
    fun toDrillItem(card: QuestionCard): DrillItemSpec {
        val work = buildWorkText(card)
        val title = listOf(card.topic.trim(), card.subtopic.trim())
            .filter { it.isNotEmpty() }
            .joinToString(" · ")
            .ifBlank { card.subjectArea.trim() }
        val itemId = itemIdFor(card.id)
        val parsed = parseNumericAnswer(card.answerText)
        return if (parsed != null) {
            DrillItemSpec(
                id = itemId,
                title = title,
                stem = card.q.trim(),
                parts = listOf(
                    DrillPartSpec(
                        ask = "",
                        hint = "",
                        work = work,
                        answers = listOf(
                            DrillAnswerSpec(
                                label = "Answer",
                                valueExpr = formatPlainValue(parsed.value),
                                unit = parsed.unit,
                                tol = DEFAULT_TOLERANCE,
                                isInt = false,
                                dp = null,
                            ),
                        ),
                    ),
                ),
                kind = DrillItemKind.NUMERIC,
                tier = DrillTier.DIFFICULT,
            )
        } else {
            DrillItemSpec(
                id = itemId,
                title = title,
                stem = card.q.trim(),
                parts = emptyList(),
                kind = DrillItemKind.RECALL,
                reveal = work,
                tier = DrillTier.DIFFICULT,
            )
        }
    }

    fun itemIdFor(cardId: String): String = "$BANK_ID_PREFIX$cardId"

    fun cardIdFromItemId(itemId: String): String? =
        if (itemId.startsWith(BANK_ID_PREFIX)) itemId.removePrefix(BANK_ID_PREFIX) else null
}
