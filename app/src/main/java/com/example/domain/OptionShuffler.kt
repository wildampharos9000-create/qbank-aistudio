package com.example.domain

/**
 * Deterministic option shuffler ported from store.js (FNV-1a hash + Numerical Recipes LCG).
 * Eliminates source letter-A bias consistently per card until the user presses Reshuffle.
 */
object OptionShuffler {
    private const val DISPLAY_ALPHABET = "ABCDEFGH"

    private fun hash32(str: String): Long {
        var h = 2166136261L
        for (ch in str) {
            h = h xor ch.code.toLong()
            h = (h + ((h shl 1) + (h shl 4) + (h shl 7) + (h shl 8) + (h shl 24))) and 0xFFFFFFFFL
        }
        return h and 0xFFFFFFFFL
    }

    /**
     * Returns source option letters in display order.
     * e.g. ["C", "A", "D", "B"] means C's text displays as A, A's text as B, etc.
     */
    fun optionOrder(card: QuestionCard, shuffleEnabled: Boolean, shuffleSeed: Int): List<String> {
        val letters = card.choices.keys.sorted()
        if (!shuffleEnabled || letters.size < 2) return letters
        var seed = hash32("${card.id}#${if (shuffleSeed == 0) 1 else shuffleSeed}")
        val out = letters.toMutableList()
        for (i in out.lastIndex downTo 1) {
            seed = (seed * 1664525L + 1013904223L) and 0xFFFFFFFFL
            val j = (seed % (i + 1)).toInt()
            val tmp = out[i]
            out[i] = out[j]
            out[j] = tmp
        }
        return out
    }

    fun displayLetter(
        card: QuestionCard,
        sourceLetter: String,
        shuffleEnabled: Boolean,
        shuffleSeed: Int,
    ): String? {
        val order = optionOrder(card, shuffleEnabled, shuffleSeed)
        val idx = order.indexOf(sourceLetter)
        return if (idx in DISPLAY_ALPHABET.indices) DISPLAY_ALPHABET[idx].toString() else null
    }
}
