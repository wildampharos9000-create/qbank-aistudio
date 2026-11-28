package com.example.domain

/**
 * Turns the TeX written inside `$...$` in reading packs, drills and cards into readable text
 * without a web view: Greek letters and operators become Unicode, fractions become a/b,
 * roots become √, and superscripts / subscripts come back as separate runs so the UI can
 * draw them raised or lowered. Covers the subset the QBank notes use; anything it does not
 * know is shown as the command name rather than dropped.
 */
object TexText {

    enum class Shift { NONE, SUP, SUB }

    data class Run(val text: String, val shift: Shift = Shift.NONE)

    /** Plain-text form, with ^(...) and _(...) where the UI cannot raise or lower text. */
    fun toPlain(tex: String): String = toRuns(tex).joinToString("") { run ->
        when (run.shift) {
            Shift.NONE -> run.text
            Shift.SUP -> if (run.text.length == 1) "^${run.text}" else "^(${run.text})"
            Shift.SUB -> if (run.text.length == 1) "_${run.text}" else "_(${run.text})"
        }
    }

    fun toRuns(tex: String): List<Run> = merge(Parser(tex).sequence(stopAtBrace = false, Shift.NONE))

    private fun merge(runs: List<Run>): List<Run> {
        val out = ArrayList<Run>(runs.size)
        for (r in runs) {
            if (r.text.isEmpty()) continue
            val last = out.lastOrNull()
            if (last != null && last.shift == r.shift) out[out.lastIndex] = Run(last.text + r.text, r.shift)
            else out.add(r)
        }
        // collapse runs of spaces left behind by \, \quad and friends
        return out.map { Run(it.text.replace(Regex(" {2,}"), " "), it.shift) }
    }

    private val SYMBOLS: Map<String, String> = mapOf(
        // Greek
        "alpha" to "α", "beta" to "β", "gamma" to "γ", "delta" to "δ", "epsilon" to "ε", "varepsilon" to "ε",
        "zeta" to "ζ", "eta" to "η", "theta" to "θ", "vartheta" to "ϑ", "iota" to "ι", "kappa" to "κ",
        "lambda" to "λ", "mu" to "μ", "nu" to "ν", "xi" to "ξ", "pi" to "π", "varpi" to "ϖ", "rho" to "ρ",
        "varrho" to "ϱ", "sigma" to "σ", "varsigma" to "ς", "tau" to "τ", "upsilon" to "υ", "phi" to "φ",
        "varphi" to "φ", "chi" to "χ", "psi" to "ψ", "omega" to "ω",
        "Gamma" to "Γ", "Delta" to "Δ", "Theta" to "Θ", "Lambda" to "Λ", "Xi" to "Ξ", "Pi" to "Π",
        "Sigma" to "Σ", "Upsilon" to "Υ", "Phi" to "Φ", "Psi" to "Ψ", "Omega" to "Ω",
        // operators and relations
        "times" to "×", "cdot" to "·", "div" to "÷", "pm" to "±", "mp" to "∓", "ast" to "∗",
        "le" to "≤", "leq" to "≤", "ge" to "≥", "geq" to "≥", "ne" to "≠", "neq" to "≠",
        "approx" to "≈", "sim" to "∼", "simeq" to "≃", "equiv" to "≡", "propto" to "∝", "cong" to "≅",
        "ll" to "≪", "gg" to "≫", "infty" to "∞", "partial" to "∂", "nabla" to "∇",
        "sum" to "Σ", "prod" to "Π", "int" to "∫", "oint" to "∮", "iint" to "∬",
        "to" to "→", "rightarrow" to "→", "Rightarrow" to "⇒", "leftarrow" to "←", "Leftarrow" to "⇐",
        "leftrightarrow" to "↔", "Leftrightarrow" to "⇔", "implies" to "⇒", "iff" to "⇔",
        "uparrow" to "↑", "downarrow" to "↓", "mapsto" to "↦", "longrightarrow" to "⟶",
        "degree" to "°", "circ" to "∘", "prime" to "′", "ell" to "ℓ", "hbar" to "ℏ",
        "angle" to "∠", "perp" to "⊥", "parallel" to "∥", "therefore" to "∴", "because" to "∵",
        "in" to "∈", "notin" to "∉", "subset" to "⊂", "cup" to "∪", "cap" to "∩", "forall" to "∀",
        "exists" to "∃", "emptyset" to "∅", "cdots" to "⋯", "ldots" to "…", "dots" to "…", "vdots" to "⋮",
        "langle" to "⟨", "rangle" to "⟩", "lfloor" to "⌊", "rfloor" to "⌋", "lceil" to "⌈", "rceil" to "⌉",
        "vert" to "|", "lvert" to "|", "rvert" to "|", "Vert" to "‖", "mid" to "|", "backslash" to "\\",
        "checkmark" to "✓", "star" to "⋆", "bullet" to "•", "neg" to "¬", "land" to "∧", "lor" to "∨",
        // function names keep their spelling
        "sin" to "sin", "cos" to "cos", "tan" to "tan", "cot" to "cot", "sec" to "sec", "csc" to "csc",
        "arcsin" to "arcsin", "arccos" to "arccos", "arctan" to "arctan", "sinh" to "sinh", "cosh" to "cosh",
        "tanh" to "tanh", "ln" to "ln", "log" to "log", "exp" to "exp", "lim" to "lim", "max" to "max",
        "min" to "min", "det" to "det",
        // spacing
        "," to " ", ";" to " ", ":" to " ", ">" to " ", " " to " ", "quad" to " ", "qquad" to " ",
        "!" to "", "enspace" to " ", "thinspace" to " ",
        // escaped characters
        "%" to "%", "$" to "$", "&" to "&", "#" to "#", "_" to "_", "{" to "{", "}" to "}",
    )

    /** Commands whose single argument is shown as is. */
    private val PASS_THROUGH = setOf(
        "text", "textrm", "mathrm", "mathbf", "textbf", "mathit", "textit", "mathsf", "mathtt", "texttt",
        "operatorname", "boldsymbol", "bm", "mbox", "hbox", "boxed", "mathcal", "mathbb", "emph",
        "displaystyle", "underline", "textstyle", "mathnormal",
    )

    /** Commands that size or space things and carry no text of their own. */
    private val IGNORED = setOf(
        "left", "right", "big", "Big", "bigg", "Bigg", "bigl", "bigr", "Bigl", "Bigr", "biggl", "biggr",
        "middle", "limits", "nolimits", "displaystyle", "textstyle", "scriptstyle", "nonumber", "notag",
        "hline", "centering", "rm", "bf", "it", "small", "large", "tiny",
    )

    private val ACCENTS = mapOf(
        "bar" to '̄', "overline" to '̄', "dot" to '̇', "ddot" to '̈',
        "hat" to '̂', "widehat" to '̂', "vec" to '⃗', "overrightarrow" to '⃗',
        "tilde" to '̃', "widetilde" to '̃',
    )

    private class Parser(private val s: String) {
        private var i = 0

        fun sequence(stopAtBrace: Boolean, shift: Shift): List<Run> {
            val out = ArrayList<Run>()
            while (i < s.length) {
                val c = s[i]
                when {
                    c == '}' -> {
                        if (stopAtBrace) {
                            i++
                            return out
                        }
                        i++
                    }
                    c == '{' -> {
                        i++
                        out += sequence(stopAtBrace = true, shift)
                    }
                    c == '^' || c == '_' -> {
                        i++
                        out += script(if (c == '^') Shift.SUP else Shift.SUB, shift)
                    }
                    c == '\\' -> out += command(shift)
                    c == '&' -> {
                        i++
                        out += Run(" ", shift)
                    }
                    c == '~' -> {
                        i++
                        out += Run(" ", shift)
                    }
                    c == '-' -> {
                        i++
                        out += Run("−", shift)
                    }
                    c == '*' -> {
                        i++
                        out += Run("·", shift)
                    }
                    c == '\'' -> {
                        i++
                        out += Run("′", shift)
                    }
                    c == '\n' || c == '\r' -> {
                        i++
                        out += Run(" ", shift)
                    }
                    else -> {
                        i++
                        out += Run(c.toString(), shift)
                    }
                }
            }
            return out
        }

        /** One argument: a {group}, a \command, or a single character. */
        fun argument(shift: Shift): List<Run> {
            while (i < s.length && s[i] == ' ') i++
            if (i >= s.length) return emptyList()
            return when (s[i]) {
                '{' -> {
                    i++
                    sequence(stopAtBrace = true, shift)
                }
                '\\' -> command(shift)
                else -> {
                    val ch = s[i++]
                    listOf(Run(if (ch == '-') "−" else ch.toString(), shift))
                }
            }
        }

        private fun rawArgument(): String {
            while (i < s.length && s[i] == ' ') i++
            if (i >= s.length) return ""
            if (s[i] != '{') return s[i++].toString()
            var depth = 0
            val start = i
            while (i < s.length) {
                if (s[i] == '{') depth++
                if (s[i] == '}') {
                    depth--
                    if (depth == 0) {
                        i++
                        return s.substring(start + 1, i - 1)
                    }
                }
                i++
            }
            return s.substring(start + 1)
        }

        private fun script(kind: Shift, outer: Shift): List<Run> {
            // ^\circ is a degree sign and ^\prime a prime: keep them on the line
            if (kind == Shift.SUP && s.startsWith("\\circ", i)) {
                i += 5
                return listOf(Run("°", outer))
            }
            if (kind == Shift.SUP && s.startsWith("{\\circ}", i)) {
                i += 7
                return listOf(Run("°", outer))
            }
            if (kind == Shift.SUP && s.startsWith("\\prime", i)) {
                i += 6
                return listOf(Run("′", outer))
            }
            val shift = if (outer == Shift.NONE) kind else outer
            return argument(shift).map { Run(it.text, shift) }
        }

        private fun commandName(): String {
            // at a backslash
            i++
            if (i >= s.length) return ""
            val start = i
            if (!s[i].isLetter()) {
                i++
                return s.substring(start, i)
            }
            while (i < s.length && s[i].isLetter()) i++
            return s.substring(start, i)
        }

        private fun plain(runs: List<Run>): String = runs.joinToString("") { it.text }

        private fun isSimple(runs: List<Run>): Boolean {
            val t = plain(runs).trim()
            return t.isNotEmpty() && t.none { it in "+−-=·×/±<>≤≥" }
        }

        private fun wrap(runs: List<Run>, shift: Shift): List<Run> =
            if (isSimple(runs)) runs else listOf(Run("(", shift)) + runs + Run(")", shift)

        fun command(shift: Shift): List<Run> {
            val name = commandName()
            when (name) {
                "" -> return emptyList()
                "\\" -> return listOf(Run("\n", Shift.NONE))
                "frac", "dfrac", "tfrac", "cfrac" -> {
                    val num = argument(shift)
                    val den = argument(shift)
                    return wrap(num, shift) + Run("/", shift) + wrap(den, shift)
                }
                "sqrt" -> {
                    var index = ""
                    if (i < s.length && s[i] == '[') {
                        val close = s.indexOf(']', i)
                        if (close > i) {
                            index = s.substring(i + 1, close)
                            i = close + 1
                        }
                    }
                    val body = argument(shift)
                    val root = when (index.trim()) {
                        "" -> "√"
                        "3" -> "∛"
                        "4" -> "∜"
                        else -> "${index.trim()}√"
                    }
                    return listOf(Run(root, shift)) + wrap(body, shift)
                }
                "begin", "end" -> {
                    rawArgument()
                    // array/tabular column spec
                    if (name == "begin" && i < s.length && s[i] == '{') rawArgument()
                    return listOf(Run(" ", shift))
                }
                "underbrace", "overbrace" -> {
                    val body = argument(shift)
                    // the label under or over the brace is dropped
                    if (i < s.length && (s[i] == '_' || s[i] == '^')) {
                        i++
                        argument(shift)
                    }
                    return body
                }
                "color", "textcolor" -> {
                    rawArgument()
                    return argument(shift)
                }
                "stackrel", "overset", "underset" -> {
                    argument(shift)
                    return argument(shift)
                }
                "not" -> {
                    val next = argument(shift)
                    return next.map { Run(it.text + "̸", it.shift) }
                }
                "binom" -> {
                    val n = argument(shift)
                    val k = argument(shift)
                    return listOf(Run("C(", shift)) + n + Run(", ", shift) + k + Run(")", shift)
                }
            }
            if (name in PASS_THROUGH) return argument(shift)
            if (name in IGNORED) {
                // \left. and \right. are invisible delimiters
                if ((name == "left" || name == "right") && i < s.length && s[i] == '.') i++
                return emptyList()
            }
            ACCENTS[name]?.let { mark ->
                val body = argument(shift)
                val t = plain(body)
                return if (t.length == 1) listOf(Run(t + mark, shift)) else listOf(Run("($t)$mark", shift))
            }
            SYMBOLS[name]?.let { return listOf(Run(it, shift)) }
            return listOf(Run(name, shift))
        }
    }
}
