package com.example.domain

import java.math.BigDecimal
import java.math.MathContext
import java.text.DecimalFormat
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.floor
import kotlin.math.ln
import kotlin.math.log10
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.round
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan
import kotlin.random.Random

/**
 * Faithful Kotlin port of QBank's math expression evaluator, parametric drill instantiator,
 * and tolerance/unit grader from web/js/drill.js.
 */
object DrillMathEngine {

    private data class Tok(val type: String, val value: String, val num: Double = Double.NaN)

    /**
     * Evaluates keypad expressions:
     * + − × ÷ ^ ² ( ) √ ln log exp abs sin cos tan sin⁻¹ cos⁻¹ tan⁻¹ (degrees) π e E (×10^n), implicit ×.
     */
    fun evaluateKeypad(src: String): Double {
        val s = src.replace(Regex("\\s+"), "").replace("²", "^2")
        if (s.isEmpty()) return Double.NaN
        val toks = mutableListOf<Tok>()
        var i = 0
        val numRe = Regex("^(\\d+\\.?\\d*|\\.\\d+)(E[−\\-+]?\\d+)?")
        val fnRe = Regex("^(sin⁻¹|cos⁻¹|tan⁻¹|asin|acos|atan|sqrt|abs|exp|ln|log|√|sin|cos|tan)")

        while (i < s.length) {
            val rest = s.substring(i)
            val nm = numRe.find(rest)
            if (nm != null) {
                val raw = nm.value.replace('−', '-')
                val parsed = raw.toDoubleOrNull() ?: return Double.NaN
                toks.add(Tok("n", nm.value, parsed))
                i += nm.value.length
                continue
            }
            val fm = fnRe.find(rest)
            if (fm != null) {
                toks.add(Tok("f", fm.value))
                i += fm.value.length
                continue
            }
            val c = s[i]
            if (c == 'π') {
                toks.add(Tok("n", "π", PI))
                i++
                continue
            }
            if (c == 'e') {
                toks.add(Tok("n", "e", kotlin.math.E))
                i++
                continue
            }
            if ("+−-×*÷/^()".indexOf(c) >= 0) {
                val op = when (c) {
                    '−' -> "-"
                    '×' -> "*"
                    '÷' -> "/"
                    else -> c.toString()
                }
                toks.add(Tok("o", op))
                i++
                continue
            }
            return Double.NaN
        }

        var p = 0
        fun peek(): Tok? = toks.getOrNull(p)
        fun isStart(t: Tok?): Boolean = t != null && (t.type == "n" || t.type == "f" || (t.type == "o" && t.value == "("))

        lateinit var expr: () -> Double
        lateinit var unary: () -> Double
        lateinit var power: () -> Double

        fun primary(): Double {
            val t = toks.getOrNull(p++) ?: throw IllegalArgumentException("EOF")
            if (t.type == "n") return t.num
            if (t.type == "f") {
                val arg = if (peek()?.value == "(") {
                    p++
                    val v = expr()
                    if (peek()?.value == ")") p++
                    v
                } else {
                    power()
                }
                return when (t.value) {
                    "√", "sqrt" -> sqrt(arg)
                    "ln" -> ln(arg)
                    "log" -> log10(arg)
                    "exp" -> exp(arg)
                    "abs" -> abs(arg)
                    "sin" -> sin(arg * PI / 180.0)
                    "cos" -> cos(arg * PI / 180.0)
                    "tan" -> tan(arg * PI / 180.0)
                    "sin⁻¹", "asin" -> asin(arg) * 180.0 / PI
                    "cos⁻¹", "acos" -> acos(arg) * 180.0 / PI
                    "tan⁻¹", "atan" -> atan(arg) * 180.0 / PI
                    else -> log10(arg)
                }
            }
            if (t.value == "(") {
                val v = expr()
                if (peek()?.value == ")") p++
                return v
            }
            throw IllegalArgumentException("Unexpected ${t.value}")
        }

        power = {
            val b = primary()
            if (peek()?.type == "o" && peek()?.value == "^") {
                p++
                b.pow(unary())
            } else {
                b
            }
        }

        unary = {
            val t = peek()
            if (t != null && t.type == "o" && (t.value == "-" || t.value == "+")) {
                p++
                val v = unary()
                if (t.value == "-") -v else v
            } else {
                power()
            }
        }

        fun term(): Double {
            var v = unary()
            while (true) {
                val t = peek()
                if (t != null && t.type == "o" && (t.value == "*" || t.value == "/")) {
                    p++
                    val r = unary()
                    v = if (t.value == "*") v * r else v / r
                } else if (isStart(t)) {
                    v *= unary()
                } else {
                    return v
                }
            }
        }

        expr = {
            var v = term()
            while (peek()?.type == "o" && (peek()?.value == "+" || peek()?.value == "-")) {
                val o = toks[p++].value
                val r = term()
                v = if (o == "+") v + r else v - r
            }
            v
        }

        return try {
            val res = expr()
            if (p < toks.size || !res.isFinite()) Double.NaN else res
        } catch (_: Exception) {
            Double.NaN
        }
    }

    /** Evaluates named drill formulas (`calc`, `ensure`, answer `valueExpr`). */
    fun calcFormula(src: String, env: Map<String, Double>): Double {
        val toks = mutableListOf<Tok>()
        var i = 0
        val wsRe = Regex("^\\s+")
        val numRe = Regex("^(\\d+\\.?\\d*|\\.\\d+)([eE][-+]?\\d+)?")
        val idRe = Regex("^[A-Za-z_][A-Za-z0-9_]*")
        val opRe = Regex("^(<=|>=|==|!=|&&|\\|\\||[-+*/^(),<>])")

        while (i < src.length) {
            val rest = src.substring(i)
            val wm = wsRe.find(rest)
            if (wm != null) { i += wm.value.length; continue }
            val nm = numRe.find(rest)
            if (nm != null) {
                toks.add(Tok("n", nm.value, nm.value.toDoubleOrNull() ?: return Double.NaN))
                i += nm.value.length
                continue
            }
            val im = idRe.find(rest)
            if (im != null) { toks.add(Tok("id", im.value)); i += im.value.length; continue }
            val om = opRe.find(rest)
            if (om != null) { toks.add(Tok("o", om.value)); i += om.value.length; continue }
            return Double.NaN
        }

        var p = 0
        fun isOp(v: String): Boolean = toks.getOrNull(p)?.let { it.type == "o" && it.value == v } == true

        lateinit var logicOr: () -> Double
        lateinit var unary: () -> Double

        fun callFn(name: String, args: List<Double>): Double = when (name) {
            "sqrt" -> sqrt(args[0])
            "ln" -> ln(args[0])
            "log" -> log10(args[0])
            "exp" -> exp(args[0])
            "abs" -> abs(args[0])
            "sin" -> sin(args[0])
            "cos" -> cos(args[0])
            "tan" -> tan(args[0])
            "asin" -> asin(args[0])
            "acos" -> acos(args[0])
            "atan" -> atan(args[0])
            "sind" -> sin(args[0] * PI / 180.0)
            "cosd" -> cos(args[0] * PI / 180.0)
            "tand" -> tan(args[0] * PI / 180.0)
            "min" -> args.min()
            "max" -> args.max()
            "round" -> {
                val dp = args.getOrNull(1)?.toInt() ?: 0
                val k = 10.0.pow(dp)
                round(args[0] * k) / k
            }
            else -> throw IllegalArgumentException("Unknown fn $name")
        }

        fun atom(): Double {
            val t = toks.getOrNull(p++) ?: throw IllegalArgumentException("EOF")
            if (t.type == "n") return t.num
            if (t.type == "o" && t.value == "(") {
                val v = logicOr()
                if (!isOp(")")) throw IllegalArgumentException("Missing )")
                p++
                return v
            }
            if (t.type == "id") {
                if (isOp("(")) {
                    p++
                    val args = mutableListOf<Double>()
                    if (!isOp(")")) {
                        args.add(logicOr())
                        while (isOp(",")) {
                            p++
                            args.add(logicOr())
                        }
                    }
                    if (!isOp(")")) throw IllegalArgumentException("Missing )")
                    p++
                    return callFn(t.value, args)
                }
                if (t.value == "pi") return PI
                if (t.value == "e") return kotlin.math.E
                return env[t.value] ?: throw IllegalArgumentException("Unknown var ${t.value}")
            }
            throw IllegalArgumentException("Unexpected ${t.value}")
        }

        fun power(): Double {
            val b = atom()
            return if (isOp("^")) {
                p++
                b.pow(unary())
            } else {
                b
            }
        }

        unary = {
            when {
                isOp("-") -> { p++; -unary() }
                isOp("+") -> { p++; unary() }
                else -> power()
            }
        }

        fun prod(): Double {
            var v = unary()
            while (isOp("*") || isOp("/")) {
                val op = toks[p++].value
                val r = unary()
                v = if (op == "*") v * r else v / r
            }
            return v
        }

        fun sum(): Double {
            var v = prod()
            while (isOp("+") || isOp("-")) {
                val op = toks[p++].value
                val r = prod()
                v = if (op == "+") v + r else v - r
            }
            return v
        }

        fun cmp(): Double {
            var v = sum()
            while (isOp("<") || isOp(">") || isOp("<=") || isOp(">=") || isOp("==") || isOp("!=")) {
                val op = toks[p++].value
                val r = sum()
                val ok = when (op) {
                    "<" -> v < r
                    ">" -> v > r
                    "<=" -> v <= r
                    ">=" -> v >= r
                    "==" -> abs(v - r) < 1e-12
                    else -> abs(v - r) >= 1e-12
                }
                v = if (ok) 1.0 else 0.0
            }
            return v
        }

        fun logicAnd(): Double {
            var v = cmp()
            while (isOp("&&")) {
                p++
                val r = cmp()
                v = if (v > 0.0 && r > 0.0) 1.0 else 0.0
            }
            return v
        }

        logicOr = {
            var v = logicAnd()
            while (isOp("||")) {
                p++
                val r = logicAnd()
                v = if (v > 0.0 || r > 0.0) 1.0 else 0.0
            }
            v
        }

        return try {
            val out = logicOr()
            if (p < toks.size || !out.isFinite()) Double.NaN else out
        } catch (_: Exception) {
            Double.NaN
        }
    }

    fun formatNumber(v: Double, dp: Int? = null): String {
        if (!v.isFinite()) return ""
        if (dp != null) {
            val pattern = if (dp <= 0) "#,##0" else "#,##0." + "0".repeat(dp)
            return DecimalFormat(pattern).format(v)
        }
        val a = abs(v)
        return when {
            a == 0.0 -> "0"
            a >= 1000.0 -> DecimalFormat("#,##0.#").format(v)
            a >= 1.0 -> DecimalFormat("0.###").format(v)
            else -> String.format("%.4g", v)
        }
    }

    fun gradeAnswer(value: Double, answer: InstantiatedAnswer): DrillGradeResult {
        if (!value.isFinite()) return DrillGradeResult.INCORRECT
        val x = answer.expectedValue
        fun near(y: Double): Boolean {
            if (answer.isInt) return abs(y - x) < 1e-9
            val r2 = round(x * 100.0) / 100.0
            val r3 = round(x * 1000.0) / 1000.0
            if (abs(y - r2) < 1e-9 || abs(y - r3) < 1e-9) return true
            return abs(y - x) <= answer.tol * abs(x) + 1e-9
        }
        if (near(value)) return DrillGradeResult.OK
        if (answer.unit == "%" && near(value * 100.0)) return DrillGradeResult.OK
        if (near(value * 1000.0) || near(value / 1000.0)) return DrillGradeResult.WRONG_UNIT
        return DrillGradeResult.INCORRECT
    }

    private fun decimals(x: Double): Int {
        val txt = BigDecimal(x.toString()).stripTrailingZeros().toPlainString()
        val dot = txt.indexOf('.')
        return if (dot < 0) 0 else txt.length - dot - 1
    }

    /**
     * More variety without leaving the author's range: a range with fewer than 12 values gets a
     * finer step that divides the written one, never with more decimals than the range was written
     * with (whole-number ranges stay whole). `exact` keeps the range as written.
     */
    private fun fineStep(spec: DrillVarSpec): Double {
        val step = if (spec.step > 0.0) spec.step else 1.0
        val span = spec.max - spec.min
        if (spec.exact || span <= 0.0 || floor(span / step + 1e-9).toInt() + 1 >= 12) return step
        val dec = maxOf(decimals(spec.min), decimals(spec.max), decimals(step))
        var out = step
        for (div in intArrayOf(2, 4, 5, 10)) {
            val s = BigDecimal(step / div).round(MathContext(12)).toDouble()
            if (decimals(s) > dec) continue
            out = s
            if (floor(span / s + 1e-9).toInt() + 1 >= 12) break
        }
        return out
    }

    private fun drawVar(spec: DrillVarSpec, rnd: Random): Double {
        if (spec.pick.isNotEmpty()) {
            return spec.pick[rnd.nextInt(spec.pick.size)]
        }
        val step = fineStep(spec)
        val count = floor((spec.max - spec.min) / step + 1e-9).toInt().coerceAtLeast(0)
        val raw = spec.min + step * rnd.nextInt(count + 1)
        return BigDecimal(raw).round(MathContext(12)).toDouble()
    }

    /** A drawn value as it appears in a stem with no decimals given: up to 10 significant figures. */
    fun plainNumber(v: Double): String {
        if (!v.isFinite()) return ""
        if (v == 0.0) return "0"
        return BigDecimal(v).round(MathContext(10)).stripTrailingZeros().toPlainString()
    }

    fun instantiate(item: DrillItemSpec, rnd: Random = Random.Default): InstantiatedDrillItem {
        if (item.kind == DrillItemKind.RECALL) {
            return InstantiatedDrillItem(
                id = item.id,
                title = item.title,
                stem = item.stem,
                given = "",
                isFreshNumbers = false,
                parts = emptyList(),
                kind = DrillItemKind.RECALL,
                reveal = item.reveal,
                section = item.section,
                tier = item.tier,
            )
        }
        val env = linkedMapOf<String, Double>()
        if (item.vars.isNotEmpty()) {
            for (attempt in 0 until 200) {
                env.clear()
                var ok = true
                for ((k, spec) in item.vars) {
                    env[k] = drawVar(spec, rnd)
                }
                for ((k, formula) in item.calc) {
                    val v = calcFormula(formula, env)
                    if (!v.isFinite()) {
                        ok = false
                        break
                    }
                    env[k] = v
                }
                if (ok) {
                    for (cond in item.ensure) {
                        if (!(calcFormula(cond, env) > 0.0)) {
                            ok = false
                            break
                        }
                    }
                }
                if (ok) break
            }
        }

        val placeholderRe = Regex("\\{\\{\\s*([A-Za-z_][A-Za-z0-9_]*)\\s*(?::\\s*(\\d+))?\\s*\\}\\}")
        fun fill(text: String): String = placeholderRe.replace(text) { m ->
            val name = m.groupValues[1]
            val dpStr = m.groupValues[2]
            val v = env[name] ?: return@replace m.value
            if (dpStr.isNotEmpty()) formatNumber(v, dpStr.toInt()) else plainNumber(v)
        }

        val parts = item.parts.map { part ->
            InstantiatedPart(
                ask = fill(part.ask),
                hint = fill(part.hint),
                work = fill(part.work),
                answers = part.answers.map { ans ->
                    val rawVal = ans.valueExpr.toDoubleOrNull() ?: calcFormula(ans.valueExpr, env)
                    val safeVal = if (rawVal.isFinite()) rawVal else 0.0
                    var finalDp = ans.dp
                    var finalVal = safeVal
                    if (finalDp != null && !ans.isInt && safeVal != 0.0) {
                        val sigDp = 3 - floor(log10(abs(safeVal))).toInt()
                        finalDp = min(8, max(finalDp, sigDp))
                        val factor = 10.0.pow(finalDp)
                        finalVal = round(safeVal * factor) / factor
                    }
                    InstantiatedAnswer(
                        label = ans.label,
                        expectedValue = finalVal,
                        unit = ans.unit,
                        tol = ans.tol,
                        isInt = ans.isInt,
                        dp = finalDp,
                        allowNegative = ans.allowNegative || finalVal < 0.0,
                    )
                },
            )
        }

        return InstantiatedDrillItem(
            id = item.id,
            title = item.title,
            stem = fill(item.stem),
            given = fill(item.given),
            isFreshNumbers = item.vars.isNotEmpty(),
            parts = parts,
            kind = item.kind,
            section = item.section,
            tier = item.tier,
        )
    }
}
