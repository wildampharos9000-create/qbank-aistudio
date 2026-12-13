package com.example.domain

/**
 * Structured visual math expression tree supporting stacked (and nested) fractions
 * and arbitrary tap-anywhere cursor placement inside both main expressions and fraction slots.
 */
sealed interface MathNode {
    data class Token(val text: String) : MathNode
    data class Fraction(
        val num: List<MathNode> = emptyList(),
        val den: List<MathNode> = emptyList(),
    ) : MathNode
}

data class SlotStep(
    val fractionIndex: Int,
    val inDenominator: Boolean,
)

data class MathCursor(
    val path: List<SlotStep> = emptyList(),
    val index: Int = 0,
)

data class MathExpressionState(
    val nodes: List<MathNode> = emptyList(),
    val cursor: MathCursor = MathCursor(),
) {
    val isEmpty: Boolean get() = nodes.isEmpty()

    fun isStructurallyComplex(): Boolean = containsOperators(nodes)

    fun toEvalString(): String = renderNodesToEval(nodes)

    fun toPlainDisplayString(): String = renderNodesToPlain(nodes)

    fun setCursor(target: MathCursor): MathExpressionState {
        val clamped = clampCursor(nodes, target)
        return copy(cursor = clamped)
    }

    fun insertToken(token: String): MathExpressionState {
        if (token.isEmpty()) return this
        val c = clampCursor(nodes, cursor)
        val updated = updateSlot(nodes, c.path) { list ->
            val out = list.toMutableList()
            out.add(c.index.coerceIn(0, out.size), MathNode.Token(token))
            out
        }
        return MathExpressionState(
            nodes = updated,
            cursor = c.copy(index = c.index + 1),
        )
    }

    fun insertRawDigits(text: String): MathExpressionState {
        var cur = this
        for (ch in text) {
            val tok = if (ch == '-') "−" else ch.toString()
            cur = cur.insertToken(tok)
        }
        return cur
    }

    /**
     * Inserts a visual stacked fraction at the cursor.
     * If an operand immediately precedes the cursor (e.g. `12.5`, `π`, `(a+b)`, or a fraction),
     * lifts it into the numerator and places the cursor in the denominator; otherwise opens an
     * empty fraction with cursor in the numerator.
     */
    fun insertFraction(): MathExpressionState {
        val c = clampCursor(nodes, cursor)
        val currentList = getSlot(nodes, c.path)
        val liftStart = findPrecedingOperandStart(currentList, c.index)
        return if (liftStart < c.index) {
            val lifted = currentList.subList(liftStart, c.index).toList()
            val newFrac = MathNode.Fraction(num = lifted, den = emptyList())
            val updated = updateSlot(nodes, c.path) { list ->
                val out = list.toMutableList()
                repeat(c.index - liftStart) { out.removeAt(liftStart) }
                out.add(liftStart, newFrac)
                out
            }
            MathExpressionState(
                nodes = updated,
                cursor = MathCursor(
                    path = c.path + SlotStep(fractionIndex = liftStart, inDenominator = true),
                    index = 0,
                ),
            )
        } else {
            val newFrac = MathNode.Fraction()
            val updated = updateSlot(nodes, c.path) { list ->
                val out = list.toMutableList()
                out.add(c.index, newFrac)
                out
            }
            MathExpressionState(
                nodes = updated,
                cursor = MathCursor(
                    path = c.path + SlotStep(fractionIndex = c.index, inDenominator = false),
                    index = 0,
                ),
            )
        }
    }

    fun moveLeft(): MathExpressionState {
        val c = clampCursor(nodes, cursor)
        val list = getSlot(nodes, c.path)
        if (c.index > 0) {
            val prev = list[c.index - 1]
            return if (prev is MathNode.Fraction) {
                copy(
                    cursor = MathCursor(
                        path = c.path + SlotStep(fractionIndex = c.index - 1, inDenominator = true),
                        index = prev.den.size,
                    ),
                )
            } else {
                copy(cursor = c.copy(index = c.index - 1))
            }
        }
        if (c.path.isEmpty()) return this
        val lastStep = c.path.last()
        val parentPath = c.path.dropLast(1)
        val parentList = getSlot(nodes, parentPath)
        val frac = parentList.getOrNull(lastStep.fractionIndex) as? MathNode.Fraction ?: return this
        return if (lastStep.inDenominator) {
            copy(
                cursor = MathCursor(
                    path = parentPath + SlotStep(lastStep.fractionIndex, inDenominator = false),
                    index = frac.num.size,
                ),
            )
        } else {
            copy(cursor = MathCursor(path = parentPath, index = lastStep.fractionIndex))
        }
    }

    fun moveRight(): MathExpressionState {
        val c = clampCursor(nodes, cursor)
        val list = getSlot(nodes, c.path)
        if (c.index < list.size) {
            val next = list[c.index]
            return if (next is MathNode.Fraction) {
                copy(
                    cursor = MathCursor(
                        path = c.path + SlotStep(fractionIndex = c.index, inDenominator = false),
                        index = 0,
                    ),
                )
            } else {
                copy(cursor = c.copy(index = c.index + 1))
            }
        }
        if (c.path.isEmpty()) return this
        val lastStep = c.path.last()
        val parentPath = c.path.dropLast(1)
        return if (!lastStep.inDenominator) {
            copy(
                cursor = MathCursor(
                    path = parentPath + SlotStep(lastStep.fractionIndex, inDenominator = true),
                    index = 0,
                ),
            )
        } else {
            copy(cursor = MathCursor(path = parentPath, index = lastStep.fractionIndex + 1))
        }
    }

    fun backspace(): MathExpressionState {
        val c = clampCursor(nodes, cursor)
        val list = getSlot(nodes, c.path)
        if (c.index > 0) {
            val prev = list[c.index - 1]
            if (prev is MathNode.Fraction) {
                if (prev.num.isEmpty() && prev.den.isEmpty()) {
                    val updated = updateSlot(nodes, c.path) { l ->
                        l.toMutableList().apply { removeAt(c.index - 1) }
                    }
                    return MathExpressionState(updated, c.copy(index = c.index - 1))
                }
                // Step into the denominator so the user deletes inner tokens rather than losing the whole fraction.
                return copy(
                    cursor = MathCursor(
                        path = c.path + SlotStep(c.index - 1, inDenominator = true),
                        index = prev.den.size,
                    ),
                )
            }
            val updated = updateSlot(nodes, c.path) { l ->
                l.toMutableList().apply { removeAt(c.index - 1) }
            }
            return MathExpressionState(updated, c.copy(index = c.index - 1))
        }

        if (c.path.isEmpty()) return this
        val lastStep = c.path.last()
        val parentPath = c.path.dropLast(1)
        val parentList = getSlot(nodes, parentPath)
        val frac = parentList.getOrNull(lastStep.fractionIndex) as? MathNode.Fraction ?: return this

        return when {
            lastStep.inDenominator && frac.den.isEmpty() -> {
                // Unwrap fraction back into its numerator in parent
                val updated = updateSlot(nodes, parentPath) { l ->
                    val out = l.toMutableList()
                    out.removeAt(lastStep.fractionIndex)
                    out.addAll(lastStep.fractionIndex, frac.num)
                    out
                }
                MathExpressionState(
                    nodes = updated,
                    cursor = MathCursor(parentPath, lastStep.fractionIndex + frac.num.size),
                )
            }
            lastStep.inDenominator -> {
                // Jump to end of numerator
                copy(
                    cursor = MathCursor(
                        path = parentPath + SlotStep(lastStep.fractionIndex, inDenominator = false),
                        index = frac.num.size,
                    ),
                )
            }
            frac.num.isEmpty() && frac.den.isEmpty() -> {
                val updated = updateSlot(nodes, parentPath) { l ->
                    l.toMutableList().apply { removeAt(lastStep.fractionIndex) }
                }
                MathExpressionState(updated, MathCursor(parentPath, lastStep.fractionIndex))
            }
            else -> {
                // Exit before the fraction
                copy(cursor = MathCursor(parentPath, lastStep.fractionIndex))
            }
        }
    }

    fun clear(): MathExpressionState = MathExpressionState()

    companion object {
        fun fromPlainString(expr: String): MathExpressionState {
            if (expr.isEmpty()) return MathExpressionState()
            val toks = expr.map { MathNode.Token(it.toString()) }
            return MathExpressionState(toks, MathCursor(emptyList(), toks.size))
        }

        private fun isOperandToken(t: MathNode): Boolean = when (t) {
            is MathNode.Fraction -> true
            is MathNode.Token -> {
                val s = t.text
                s == "." || s == "π" || s == "e" || s == "E" || s == "^2" ||
                    (s.length == 1 && s[0].isDigit())
            }
        }

        private fun findPrecedingOperandStart(list: List<MathNode>, cursorIdx: Int): Int {
            if (cursorIdx <= 0) return cursorIdx
            val prev = list[cursorIdx - 1]
            if (prev is MathNode.Fraction) return cursorIdx - 1
            if (prev is MathNode.Token && prev.text == ")") {
                var depth = 0
                var i = cursorIdx - 1
                while (i >= 0) {
                    val n = list[i]
                    if (n is MathNode.Token) {
                        if (n.text == ")") depth++
                        else if (n.text.endsWith("(")) {
                            depth--
                            if (depth == 0) return i
                        }
                    }
                    i--
                }
                return cursorIdx
            }
            if (isOperandToken(prev)) {
                var i = cursorIdx - 1
                while (i > 0 && isOperandToken(list[i - 1])) {
                    i--
                }
                return i
            }
            return cursorIdx
        }

        private fun containsOperators(list: List<MathNode>): Boolean {
            for (n in list) {
                when (n) {
                    is MathNode.Fraction -> return true
                    is MathNode.Token -> {
                        val s = n.text
                        val isPlainNumChar = (s.length == 1 && (s[0].isDigit() || s[0] == '.'))
                        if (!isPlainNumChar) return true
                    }
                }
            }
            return false
        }

        private fun renderNodesToEval(list: List<MathNode>): String {
            if (list.isEmpty()) return ""
            val sb = StringBuilder()
            for (n in list) {
                when (n) {
                    is MathNode.Token -> sb.append(n.text)
                    is MathNode.Fraction -> {
                        val numStr = renderNodesToEval(n.num)
                        val denStr = renderNodesToEval(n.den)
                        if (numStr.isBlank() || denStr.isBlank()) {
                            return "" // Incomplete fraction -> evaluates to NaN cleanly
                        }
                        sb.append("((").append(numStr).append(")/(").append(denStr).append("))")
                    }
                }
            }
            return sb.toString()
        }

        private fun renderNodesToPlain(list: List<MathNode>): String {
            val sb = StringBuilder()
            for (n in list) {
                when (n) {
                    is MathNode.Token -> sb.append(n.text)
                    is MathNode.Fraction -> {
                        sb.append('(')
                            .append(renderNodesToPlain(n.num))
                            .append(")/(")
                            .append(renderNodesToPlain(n.den))
                            .append(')')
                    }
                }
            }
            return sb.toString()
        }

        private fun getSlot(root: List<MathNode>, path: List<SlotStep>): List<MathNode> {
            var cur = root
            for (step in path) {
                val f = cur.getOrNull(step.fractionIndex) as? MathNode.Fraction ?: return cur
                cur = if (step.inDenominator) f.den else f.num
            }
            return cur
        }

        private fun clampCursor(root: List<MathNode>, cursor: MathCursor): MathCursor {
            val validPath = mutableListOf<SlotStep>()
            var cur = root
            for (step in cursor.path) {
                val f = cur.getOrNull(step.fractionIndex) as? MathNode.Fraction ?: break
                validPath += step
                cur = if (step.inDenominator) f.den else f.num
            }
            return MathCursor(
                path = validPath,
                index = cursor.index.coerceIn(0, cur.size),
            )
        }

        private fun updateSlot(
            list: List<MathNode>,
            path: List<SlotStep>,
            transform: (List<MathNode>) -> List<MathNode>,
        ): List<MathNode> {
            if (path.isEmpty()) return transform(list)
            val step = path.first()
            val rest = path.drop(1)
            val target = list.getOrNull(step.fractionIndex) as? MathNode.Fraction ?: return list
            val updatedFrac = if (step.inDenominator) {
                target.copy(den = updateSlot(target.den, rest, transform))
            } else {
                target.copy(num = updateSlot(target.num, rest, transform))
            }
            return list.toMutableList().apply { set(step.fractionIndex, updatedFrac) }
        }
    }
}
