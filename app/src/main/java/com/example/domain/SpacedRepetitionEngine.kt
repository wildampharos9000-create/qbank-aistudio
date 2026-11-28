package com.example.domain

import java.util.Calendar
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

/**
 * Faithful Kotlin port of QBank's SM-2 spaced-repetition scheduler (web/js/sr.js).
 * Grades: 0 = Again, 1 = Hard, 2 = Good, 3 = Easy.
 */
object SpacedRepetitionEngine {
    const val DAY_MS: Long = 24L * 60L * 60L * 1000L
    const val AGAIN_DELAY_MS: Long = 10L * 60L * 1000L // 10 min relearn step

    fun newState(cardId: String, now: Long = System.currentTimeMillis()): SrsState =
        SrsState(cardId = cardId, ef = 2.5, ivl = 0, reps = 0, lapses = 0, due = now, last = 0L)

    private fun clampEf(v: Double): Double = max(1.3, min(2.8, v))

    fun grade(state: SrsState, grade: Int, now: Long = System.currentTimeMillis()): SrsState {
        var ef = state.ef
        var ivl = state.ivl
        var reps = state.reps
        var lapses = state.lapses
        val due: Long

        when (grade) {
            0 -> { // Again
                reps = 0
                lapses += 1
                ivl = 0
                ef = clampEf(ef - 0.20)
                due = now + AGAIN_DELAY_MS
            }
            1 -> { // Hard
                ivl = if (reps == 0) 1 else max(1, (ivl * 1.2).roundToInt())
                ef = clampEf(ef - 0.15)
                reps += 1
                due = now + ivl * DAY_MS
            }
            2 -> { // Good
                ivl = if (reps == 0) 1 else max(1, (ivl * ef).roundToInt())
                reps += 1
                due = now + ivl * DAY_MS
            }
            else -> { // Easy
                ivl = if (reps == 0) 3 else max(2, (ivl * ef * 1.3).roundToInt())
                ef = clampEf(ef + 0.15)
                reps += 1
                due = now + ivl * DAY_MS
            }
        }

        // Card flag & suspend ride along; bury ends once answered.
        return state.copy(
            ef = ef,
            ivl = ivl,
            reps = reps,
            lapses = lapses,
            due = due,
            last = now,
            buriedUntil = 0L,
        )
    }

    fun previewIntervals(state: SrsState, now: Long = System.currentTimeMillis()): List<String> =
        listOf(0, 1, 2, 3).map { g ->
            val next = grade(state, g, now)
            formatRelativeDuration(next.due - now)
        }

    fun formatRelativeDuration(ms: Long): String {
        if (ms < 60L * 60L * 1000L) {
            return "${max(1L, (ms / 60_000.0).roundToInt().toLong())}m"
        }
        if (ms < DAY_MS) {
            return "${max(1L, (ms / 3_600_000.0).roundToInt().toLong())}h"
        }
        val days = max(1, (ms.toDouble() / DAY_MS).roundToInt())
        if (days < 30) return "${days}d"
        if (days < 365) {
            val months = String.format("%.1f", days / 30.0).removeSuffix(".0")
            return "${months}mo"
        }
        val years = String.format("%.1f", days / 365.0).removeSuffix(".0")
        return "${years}y"
    }

    fun isHidden(state: SrsState?, now: Long = System.currentTimeMillis()): Boolean =
        state != null && (state.suspended || (state.buriedUntil > now))

    fun isNew(state: SrsState?): Boolean =
        state == null || (state.reps == 0 && state.lapses == 0 && state.last == 0L)

    fun isDue(state: SrsState?, now: Long = System.currentTimeMillis()): Boolean =
        state != null && !isNew(state) && !isHidden(state, now) && state.due <= now

    /** Anki's day rolls over at 4:00 AM, so a card buried tonight returns tomorrow morning. */
    fun nextDayStart(now: Long = System.currentTimeMillis()): Long {
        val cal = Calendar.getInstance().apply { timeInMillis = now }
        if (cal.get(Calendar.HOUR_OF_DAY) >= 4) {
            cal.add(Calendar.DAY_OF_YEAR, 1)
        }
        cal.set(Calendar.HOUR_OF_DAY, 4)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    fun dueBadgeText(state: SrsState?, now: Long = System.currentTimeMillis()): String {
        if (state == null || isNew(state)) return "New"
        if (state.suspended) return "Suspended"
        if (state.buriedUntil > now) return "Buried"
        if (state.due <= now) return "Due"
        return formatRelativeDuration(state.due - now)
    }
}
