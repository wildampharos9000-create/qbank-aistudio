package com.example.domain

/**
 * Categories of keys available on [com.example.ui.components.LatexScientificKeypad].
 */
enum class LatexKeyCategory(val label: String, val contentDescription: String) {
    BASIC("123", "Numbers and basic math"),
    OPERATORS("Ops", "Calculus and engineering operators"),
    GREEK("αβγ", "Greek letters"),
    CONSTANTS("Const", "Mechanical engineering physical constants"),
}

/**
 * Visual & semantic role of a keycap on the LaTeX scientific keypad.
 */
enum class LatexKeyKind {
    DIGIT,
    OPERATOR,
    FUNCTION,
    GREEK,
    CONSTANT,
    ACTION,
    PRIMARY,
}

/**
 * Whether physical constant keys insert their symbolic LaTeX form (e.g. `R_{\text{air}}`)
 * or their numeric value with units (e.g. `0.287\,\text{kJ/(kg}\cdot\text{K)}`).
 */
enum class ConstantInsertMode(val label: String) {
    SYMBOL("Symbol"),
    VALUE("Value"),
}

/**
 * Specification for a single key on the LaTeX scientific keypad.
 *
 * @property id Unique stable identifier used for test tags and keys.
 * @property label Primary glyph or short label rendered on the keycap.
 * @property subLabel Optional secondary hint (e.g., constant value or variable meaning).
 * @property latex LaTeX string inserted when tapped (in default / symbol mode).
 * @property cursorOffset Caret offset from the start of [latex] after insertion. Defaults to the end.
 * @property wrapPrefix Optional prefix used when wrapping an active text selection (e.g. `\sqrt{`).
 * @property wrapSuffix Optional suffix used when wrapping an active text selection (e.g. `}`).
 * @property kind Semantic keycap style.
 * @property contentDescription Accessibility description announced by screen readers.
 * @property weight Horizontal row weight.
 */
data class LatexKeySpec(
    val id: String,
    val label: String,
    val latex: String,
    val subLabel: String = "",
    val cursorOffset: Int = latex.length,
    val wrapPrefix: String? = null,
    val wrapSuffix: String? = null,
    val kind: LatexKeyKind = LatexKeyKind.FUNCTION,
    val contentDescription: String = label,
    val weight: Float = 1f,
)

/**
 * Definition of a mechanical engineering physical constant key with both symbolic and numeric LaTeX forms.
 */
data class EngineeringConstantSpec(
    val id: String,
    val symbolLabel: String,
    val name: String,
    val valueDisplay: String,
    val unitDisplay: String,
    val symbolLatex: String,
    val valueLatex: String,
) {
    fun toKeySpec(mode: ConstantInsertMode): LatexKeySpec = when (mode) {
        ConstantInsertMode.SYMBOL -> LatexKeySpec(
            id = "const_$id",
            label = symbolLabel,
            subLabel = "$valueDisplay $unitDisplay".trim(),
            latex = symbolLatex,
            kind = LatexKeyKind.CONSTANT,
            contentDescription = "$name symbol, $valueDisplay $unitDisplay",
        )
        ConstantInsertMode.VALUE -> LatexKeySpec(
            id = "const_$id",
            label = symbolLabel,
            subLabel = "$valueDisplay $unitDisplay".trim(),
            latex = valueLatex,
            kind = LatexKeyKind.CONSTANT,
            contentDescription = "$name value, $valueDisplay $unitDisplay",
        )
    }
}

/**
 * Preset mechanical engineering equation for quick insertion or inspection in the Equation Pad.
 */
data class MeEquationPreset(
    val id: String,
    val title: String,
    val subject: String,
    val latex: String,
)

/**
 * Immutable text + selection snapshot edited by [LatexKeypadEngine].
 */
data class LatexEditState(
    val text: String,
    val selectionStart: Int = text.length,
    val selectionEnd: Int = selectionStart,
) {
    val start: Int get() = minOf(selectionStart, selectionEnd).coerceIn(0, text.length)
    val end: Int get() = maxOf(selectionStart, selectionEnd).coerceIn(0, text.length)
    val hasSelection: Boolean get() = end > start
}

/**
 * Pure-Kotlin key catalog and smart LaTeX text-editing engine for mechanical engineering equations.
 */
object LatexKeypadEngine {

    val BASIC_ROWS: List<List<LatexKeySpec>> = listOf(
        listOf(
            LatexKeySpec(
                id = "frac",
                label = "a/b",
                latex = "\\frac{}{}",
                cursorOffset = 6,
                wrapPrefix = "\\frac{",
                wrapSuffix = "}{}",
                kind = LatexKeyKind.FUNCTION,
                contentDescription = "Insert fraction",
            ),
            LatexKeySpec(
                id = "sqrt",
                label = "√x",
                latex = "\\sqrt{}",
                cursorOffset = 6,
                wrapPrefix = "\\sqrt{",
                wrapSuffix = "}",
                kind = LatexKeyKind.FUNCTION,
                contentDescription = "Insert square root",
            ),
            LatexKeySpec(
                id = "pow",
                label = "xⁿ",
                latex = "^{}",
                cursorOffset = 2,
                wrapPrefix = "^{",
                wrapSuffix = "}",
                kind = LatexKeyKind.FUNCTION,
                contentDescription = "Insert superscript power",
            ),
            LatexKeySpec(
                id = "sub",
                label = "xₙ",
                latex = "_{}",
                cursorOffset = 2,
                wrapPrefix = "_{",
                wrapSuffix = "}",
                kind = LatexKeyKind.FUNCTION,
                contentDescription = "Insert subscript",
            ),
            LatexKeySpec(
                id = "lparen",
                label = "(",
                latex = "(",
                kind = LatexKeyKind.FUNCTION,
                contentDescription = "Left parenthesis",
            ),
            LatexKeySpec(
                id = "rparen",
                label = ")",
                latex = ")",
                kind = LatexKeyKind.FUNCTION,
                contentDescription = "Right parenthesis",
            ),
        ),
        listOf(
            LatexKeySpec("d7", "7", "7", kind = LatexKeyKind.DIGIT, contentDescription = "7"),
            LatexKeySpec("d8", "8", "8", kind = LatexKeyKind.DIGIT, contentDescription = "8"),
            LatexKeySpec("d9", "9", "9", kind = LatexKeyKind.DIGIT, contentDescription = "9"),
            LatexKeySpec("div", "÷", "\\div ", kind = LatexKeyKind.OPERATOR, contentDescription = "Divide"),
            LatexKeySpec("pi", "π", "\\pi", kind = LatexKeyKind.GREEK, contentDescription = "Pi"),
        ),
        listOf(
            LatexKeySpec("d4", "4", "4", kind = LatexKeyKind.DIGIT, contentDescription = "4"),
            LatexKeySpec("d5", "5", "5", kind = LatexKeyKind.DIGIT, contentDescription = "5"),
            LatexKeySpec("d6", "6", "6", kind = LatexKeyKind.DIGIT, contentDescription = "6"),
            LatexKeySpec("times", "×", "\\times ", kind = LatexKeyKind.OPERATOR, contentDescription = "Multiply"),
            LatexKeySpec("pow2", "x²", "^2", kind = LatexKeyKind.FUNCTION, contentDescription = "Squared"),
        ),
        listOf(
            LatexKeySpec("d1", "1", "1", kind = LatexKeyKind.DIGIT, contentDescription = "1"),
            LatexKeySpec("d2", "2", "2", kind = LatexKeyKind.DIGIT, contentDescription = "2"),
            LatexKeySpec("d3", "3", "3", kind = LatexKeyKind.DIGIT, contentDescription = "3"),
            LatexKeySpec("minus", "−", " - ", kind = LatexKeyKind.OPERATOR, contentDescription = "Minus"),
            LatexKeySpec("eq", "=", " = ", kind = LatexKeyKind.OPERATOR, contentDescription = "Equals"),
        ),
        listOf(
            LatexKeySpec("d0", "0", "0", kind = LatexKeyKind.DIGIT, contentDescription = "0"),
            LatexKeySpec("dot_dec", ".", ".", kind = LatexKeyKind.DIGIT, contentDescription = "Decimal point"),
            LatexKeySpec("sci_e", "×10ⁿ", "\\times 10^{}", cursorOffset = 11, kind = LatexKeyKind.FUNCTION, contentDescription = "Times ten to the power"),
            LatexKeySpec("plus", "+", " + ", kind = LatexKeyKind.OPERATOR, contentDescription = "Plus"),
            LatexKeySpec("deg", "°", "^\\circ", kind = LatexKeyKind.FUNCTION, contentDescription = "Degree symbol"),
        ),
    )

    val OPERATOR_ROWS: List<List<LatexKeySpec>> = listOf(
        listOf(
            LatexKeySpec("int", "∫", "\\int_{}^{}", cursorOffset = 6, kind = LatexKeyKind.OPERATOR, contentDescription = "Definite integral"),
            LatexKeySpec("oint", "∮", "\\oint ", kind = LatexKeyKind.OPERATOR, contentDescription = "Closed loop integral"),
            LatexKeySpec("sum", "Σ", "\\sum_{}^{}", cursorOffset = 6, kind = LatexKeyKind.OPERATOR, contentDescription = "Summation"),
            LatexKeySpec("ddx", "d/dx", "\\frac{d}{dx}", kind = LatexKeyKind.OPERATOR, contentDescription = "Derivative with respect to x"),
            LatexKeySpec("partial", "∂", "\\partial ", kind = LatexKeyKind.OPERATOR, contentDescription = "Partial derivative symbol"),
        ),
        listOf(
            LatexKeySpec("dot_rate", "ẋ", "\\dot{}", cursorOffset = 5, wrapPrefix = "\\dot{", wrapSuffix = "}", kind = LatexKeyKind.FUNCTION, contentDescription = "Time rate dot accent"),
            LatexKeySpec("ddot_rate", "ẍ", "\\ddot{}", cursorOffset = 6, wrapPrefix = "\\ddot{", wrapSuffix = "}", kind = LatexKeyKind.FUNCTION, contentDescription = "Second time derivative double dot"),
            LatexKeySpec("bar", "x̄", "\\bar{}", cursorOffset = 5, wrapPrefix = "\\bar{", wrapSuffix = "}", kind = LatexKeyKind.FUNCTION, contentDescription = "Overbar average accent"),
            LatexKeySpec("vec", "x⃗", "\\vec{}", cursorOffset = 5, wrapPrefix = "\\vec{", wrapSuffix = "}", kind = LatexKeyKind.FUNCTION, contentDescription = "Vector arrow accent"),
            LatexKeySpec("nabla", "∇", "\\nabla ", kind = LatexKeyKind.OPERATOR, contentDescription = "Del gradient operator"),
        ),
        listOf(
            LatexKeySpec("sin", "sin", "\\sin()", cursorOffset = 5, wrapPrefix = "\\sin(", wrapSuffix = ")", kind = LatexKeyKind.FUNCTION, contentDescription = "Sine"),
            LatexKeySpec("cos", "cos", "\\cos()", cursorOffset = 5, wrapPrefix = "\\cos(", wrapSuffix = ")", kind = LatexKeyKind.FUNCTION, contentDescription = "Cosine"),
            LatexKeySpec("tan", "tan", "\\tan()", cursorOffset = 5, wrapPrefix = "\\tan(", wrapSuffix = ")", kind = LatexKeyKind.FUNCTION, contentDescription = "Tangent"),
            LatexKeySpec("ln", "ln", "\\ln()", cursorOffset = 4, wrapPrefix = "\\ln(", wrapSuffix = ")", kind = LatexKeyKind.FUNCTION, contentDescription = "Natural logarithm"),
            LatexKeySpec("log", "log", "\\log()", cursorOffset = 5, wrapPrefix = "\\log(", wrapSuffix = ")", kind = LatexKeyKind.FUNCTION, contentDescription = "Base 10 logarithm"),
        ),
        listOf(
            LatexKeySpec("pm", "±", "\\pm ", kind = LatexKeyKind.OPERATOR, contentDescription = "Plus minus"),
            LatexKeySpec("cdot", "·", "\\cdot ", kind = LatexKeyKind.OPERATOR, contentDescription = "Center dot multiplication"),
            LatexKeySpec("approx", "≈", "\\approx ", kind = LatexKeyKind.OPERATOR, contentDescription = "Approximately equal"),
            LatexKeySpec("le", "≤", "\\le ", kind = LatexKeyKind.OPERATOR, contentDescription = "Less than or equal"),
            LatexKeySpec("ge", "≥", "\\ge ", kind = LatexKeyKind.OPERATOR, contentDescription = "Greater than or equal"),
        ),
        listOf(
            LatexKeySpec("cbrt", "∛x", "\\sqrt[3]{}", cursorOffset = 9, wrapPrefix = "\\sqrt[3]{", wrapSuffix = "}", kind = LatexKeyKind.FUNCTION, contentDescription = "Cube root"),
            LatexKeySpec("neq", "≠", "\\neq ", kind = LatexKeyKind.OPERATOR, contentDescription = "Not equal"),
            LatexKeySpec("propto", "∝", "\\propto ", kind = LatexKeyKind.OPERATOR, contentDescription = "Proportional to"),
            LatexKeySpec("infty", "∞", "\\infty", kind = LatexKeyKind.OPERATOR, contentDescription = "Infinity"),
            LatexKeySpec("arrow", "→", "\\rightarrow ", kind = LatexKeyKind.OPERATOR, contentDescription = "Right arrow"),
        ),
    )

    val GREEK_ROWS: List<List<LatexKeySpec>> = listOf(
        listOf(
            LatexKeySpec("alpha", "α", "\\alpha", subLabel = "angle", kind = LatexKeyKind.GREEK, contentDescription = "Greek alpha"),
            LatexKeySpec("beta", "β", "\\beta", subLabel = "coeff", kind = LatexKeyKind.GREEK, contentDescription = "Greek beta"),
            LatexKeySpec("gamma", "γ", "\\gamma", subLabel = "sp. wt", kind = LatexKeyKind.GREEK, contentDescription = "Greek gamma"),
            LatexKeySpec("delta", "δ", "\\delta", subLabel = "defl", kind = LatexKeyKind.GREEK, contentDescription = "Greek delta"),
            LatexKeySpec("epsilon", "ε", "\\varepsilon", subLabel = "strain", kind = LatexKeyKind.GREEK, contentDescription = "Greek epsilon"),
        ),
        listOf(
            LatexKeySpec("eta", "η", "\\eta", subLabel = "eff", kind = LatexKeyKind.GREEK, contentDescription = "Greek eta, efficiency"),
            LatexKeySpec("theta", "θ", "\\theta", subLabel = "twist", kind = LatexKeyKind.GREEK, contentDescription = "Greek theta"),
            LatexKeySpec("lambda", "λ", "\\lambda", subLabel = "wave", kind = LatexKeyKind.GREEK, contentDescription = "Greek lambda"),
            LatexKeySpec("mu", "μ", "\\mu", subLabel = "visc/f", kind = LatexKeyKind.GREEK, contentDescription = "Greek mu, friction or viscosity"),
            LatexKeySpec("nu", "ν", "\\nu", subLabel = "Poiss", kind = LatexKeyKind.GREEK, contentDescription = "Greek nu, Poisson ratio"),
        ),
        listOf(
            LatexKeySpec("rho", "ρ", "\\rho", subLabel = "dens", kind = LatexKeyKind.GREEK, contentDescription = "Greek rho, density"),
            LatexKeySpec("sigma", "σ", "\\sigma", subLabel = "stress", kind = LatexKeyKind.GREEK, contentDescription = "Greek sigma, normal stress"),
            LatexKeySpec("tau", "τ", "\\tau", subLabel = "shear", kind = LatexKeyKind.GREEK, contentDescription = "Greek tau, shear stress"),
            LatexKeySpec("phi", "φ", "\\phi", subLabel = "RH/ang", kind = LatexKeyKind.GREEK, contentDescription = "Greek phi"),
            LatexKeySpec("omega", "ω", "\\omega", subLabel = "rad/s", kind = LatexKeyKind.GREEK, contentDescription = "Greek omega, angular velocity"),
        ),
        listOf(
            LatexKeySpec("psi", "ψ", "\\psi", subLabel = "stream", kind = LatexKeyKind.GREEK, contentDescription = "Greek psi"),
            LatexKeySpec("zeta", "ζ", "\\zeta", subLabel = "damp", kind = LatexKeyKind.GREEK, contentDescription = "Greek zeta, damping ratio"),
            LatexKeySpec("kappa", "κ", "\\kappa", subLabel = "k-rat", kind = LatexKeyKind.GREEK, contentDescription = "Greek kappa"),
            LatexKeySpec("xi", "ξ", "\\xi", subLabel = "loss", kind = LatexKeyKind.GREEK, contentDescription = "Greek xi"),
            LatexKeySpec("pi_g", "π", "\\pi", subLabel = "3.142", kind = LatexKeyKind.GREEK, contentDescription = "Greek pi"),
        ),
        listOf(
            LatexKeySpec("cap_delta", "Δ", "\\Delta ", subLabel = "change", kind = LatexKeyKind.GREEK, contentDescription = "Capital Delta"),
            LatexKeySpec("cap_sigma", "Σ", "\\Sigma ", subLabel = "sum", kind = LatexKeyKind.GREEK, contentDescription = "Capital Sigma"),
            LatexKeySpec("cap_omega", "Ω", "\\Omega", subLabel = "ohm", kind = LatexKeyKind.GREEK, contentDescription = "Capital Omega"),
            LatexKeySpec("cap_theta", "Θ", "\\Theta", subLabel = "temp", kind = LatexKeyKind.GREEK, contentDescription = "Capital Theta"),
            LatexKeySpec("cap_phi", "Φ", "\\Phi", subLabel = "flux", kind = LatexKeyKind.GREEK, contentDescription = "Capital Phi"),
        ),
    )

    val ME_CONSTANTS: List<EngineeringConstantSpec> = listOf(
        EngineeringConstantSpec(
            id = "g",
            symbolLabel = "g",
            name = "Standard gravity",
            valueDisplay = "9.81",
            unitDisplay = "m/s²",
            symbolLatex = "g",
            valueLatex = "9.81\\,\\text{m/s}^2",
        ),
        EngineeringConstantSpec(
            id = "gc",
            symbolLabel = "gᶜ",
            name = "English gravity constant",
            valueDisplay = "32.174",
            unitDisplay = "ft/s²",
            symbolLatex = "g_c",
            valueLatex = "32.174\\,\\text{lbm}\\cdot\\text{ft/(lbf}\\cdot\\text{s}^2)",
        ),
        EngineeringConstantSpec(
            id = "ru",
            symbolLabel = "Rᵤ",
            name = "Universal gas constant",
            valueDisplay = "8.314",
            unitDisplay = "kJ/kmol·K",
            symbolLatex = "R_u",
            valueLatex = "8.314\\,\\text{kJ/(kmol}\\cdot\\text{K)}",
        ),
        EngineeringConstantSpec(
            id = "rair",
            symbolLabel = "Rₐᵢᵣ",
            name = "Gas constant of air",
            valueDisplay = "0.287",
            unitDisplay = "kJ/kg·K",
            symbolLatex = "R_{\\text{air}}",
            valueLatex = "0.287\\,\\text{kJ/(kg}\\cdot\\text{K)}",
        ),
        EngineeringConstantSpec(
            id = "cp_air",
            symbolLabel = "cₚ",
            name = "Specific heat of air (cp)",
            valueDisplay = "1.005",
            unitDisplay = "kJ/kg·K",
            symbolLatex = "c_p",
            valueLatex = "1.005\\,\\text{kJ/(kg}\\cdot\\text{K)}",
        ),
        EngineeringConstantSpec(
            id = "k_air",
            symbolLabel = "kₐᵢᵣ",
            name = "Specific heat ratio of air",
            valueDisplay = "1.4",
            unitDisplay = "",
            symbolLatex = "k",
            valueLatex = "1.4",
        ),
        EngineeringConstantSpec(
            id = "patm",
            symbolLabel = "Pₐₜₘ",
            name = "Standard atmospheric pressure",
            valueDisplay = "101.325",
            unitDisplay = "kPa",
            symbolLatex = "P_{\\text{atm}}",
            valueLatex = "101.325\\,\\text{kPa}",
        ),
        EngineeringConstantSpec(
            id = "sigma_sb",
            symbolLabel = "σₛᵦ",
            name = "Stefan-Boltzmann constant",
            valueDisplay = "5.67×10⁻⁸",
            unitDisplay = "W/m²·K⁴",
            symbolLatex = "\\sigma",
            valueLatex = "5.67\\times 10^{-8}\\,\\text{W/(m}^2\\cdot\\text{K}^4)",
        ),
        EngineeringConstantSpec(
            id = "rho_w",
            symbolLabel = "ρw",
            name = "Density of water",
            valueDisplay = "1000",
            unitDisplay = "kg/m³",
            symbolLatex = "\\rho_w",
            valueLatex = "1000\\,\\text{kg/m}^3",
        ),
        EngineeringConstantSpec(
            id = "gamma_w",
            symbolLabel = "γw",
            name = "Specific weight of water",
            valueDisplay = "9.81",
            unitDisplay = "kN/m³",
            symbolLatex = "\\gamma_w",
            valueLatex = "9.81\\,\\text{kN/m}^3",
        ),
        EngineeringConstantSpec(
            id = "cw",
            symbolLabel = "c_w",
            name = "Specific heat of water",
            valueDisplay = "4.187",
            unitDisplay = "kJ/kg·K",
            symbolLatex = "c_w",
            valueLatex = "4.187\\,\\text{kJ/(kg}\\cdot\\text{K)}",
        ),
        EngineeringConstantSpec(
            id = "e_steel",
            symbolLabel = "Eₛₜ",
            name = "Young's modulus of steel",
            valueDisplay = "200",
            unitDisplay = "GPa",
            symbolLatex = "E",
            valueLatex = "200\\,\\text{GPa}",
        ),
    )

    val ME_EQUATION_PRESETS: List<MeEquationPreset> = listOf(
        MeEquationPreset(
            id = "carnot",
            title = "Carnot Efficiency",
            subject = "Thermo",
            latex = "\\eta_{\\text{th}} = 1 - \\frac{T_L}{T_H}",
        ),
        MeEquationPreset(
            id = "torsion",
            title = "Solid Shaft Torsion",
            subject = "Machine Design",
            latex = "\\tau_{\\max} = \\frac{16T}{\\pi d^3}",
        ),
        MeEquationPreset(
            id = "bernoulli",
            title = "Bernoulli Head",
            subject = "Fluids",
            latex = "\\frac{P_1}{\\gamma} + \\frac{v_1^2}{2g} + z_1 = \\frac{P_2}{\\gamma} + \\frac{v_2^2}{2g} + z_2",
        ),
        MeEquationPreset(
            id = "fourier",
            title = "Fourier Conduction",
            subject = "Heat Transfer",
            latex = "\\dot{Q} = -kA\\frac{dT}{dx}",
        ),
        MeEquationPreset(
            id = "reynolds",
            title = "Reynolds Number",
            subject = "Fluids",
            latex = "\\text{Re} = \\frac{\\rho v D}{\\mu}",
        ),
        MeEquationPreset(
            id = "euler_column",
            title = "Euler Buckling",
            subject = "Mechanics",
            latex = "P_{\\text{cr}} = \\frac{\\pi^2 E I}{L_e^2}",
        ),
    )

    /** Returns rows of [LatexKeySpec] for the requested category and constant insertion mode. */
    fun rowsFor(category: LatexKeyCategory, constantMode: ConstantInsertMode): List<List<LatexKeySpec>> = when (category) {
        LatexKeyCategory.BASIC -> BASIC_ROWS
        LatexKeyCategory.OPERATORS -> OPERATOR_ROWS
        LatexKeyCategory.GREEK -> GREEK_ROWS
        LatexKeyCategory.CONSTANTS -> ME_CONSTANTS.map { it.toKeySpec(constantMode) }.chunked(3)
    }

    private val TRAILING_COMMAND_RE = Regex("""\\[A-Za-z]+$""")
    private val SMART_BKSP_TOKEN_RE = Regex(
        """(\\frac\{\}\{\}|\\sqrt\[3\]\{\}|\\sqrt\{\}|\\int_\{\}\^\{\}|\\sum_\{\}\^\{\}|""" +
            """\\dot\{\}|\\ddot\{\}|\\bar\{\}|\\vec\{\}|\^\\circ|\\times 10\^\{\}|""" +
            """\\[A-Za-z]+\s?|\^\{\}|_\{\}|\^2)$""",
    )

    /**
     * Inserts [key] into [state] at the current selection/caret, wrapping the selection when
     * supported and preventing adjacent `\command` + letter token collisions.
     */
    fun insert(state: LatexEditState, key: LatexKeySpec): LatexEditState {
        val before = state.text.substring(0, state.start)
        val selected = state.text.substring(state.start, state.end)
        val after = state.text.substring(state.end)

        if (selected.isNotEmpty() && key.wrapPrefix != null && key.wrapSuffix != null) {
            val leadSpace = needsSpaceBetween(before, key.wrapPrefix)
            val inserted = leadSpace + key.wrapPrefix + selected + key.wrapSuffix
            // If wrapSuffix ends with empty "{}", place caret inside it (e.g. \frac{selected}{|})
            val caretInInserted = if (key.wrapSuffix.endsWith("{}")) {
                inserted.length - 1
            } else {
                inserted.length
            }
            val nextText = before + inserted + after
            val nextCaret = before.length + caretInInserted
            return LatexEditState(nextText, nextCaret, nextCaret)
        }

        val leadSpace = needsSpaceBetween(before, key.latex)
        val trailSpace = if (key.cursorOffset == key.latex.length) {
            needsSpaceBetween(key.latex, after)
        } else {
            ""
        }
        val nextText = before + leadSpace + key.latex + trailSpace + after
        val nextCaret = before.length + leadSpace.length + key.cursorOffset.coerceIn(0, key.latex.length)
        return LatexEditState(nextText, nextCaret, nextCaret)
    }

    /**
     * Deletes the active selection or the LaTeX token immediately before the caret.
     */
    fun backspace(state: LatexEditState): LatexEditState {
        if (state.hasSelection) {
            val nextText = state.text.removeRange(state.start, state.end)
            return LatexEditState(nextText, state.start, state.start)
        }
        val pos = state.start
        if (pos <= 0) return state
        val prefix = state.text.substring(0, pos)
        val match = SMART_BKSP_TOKEN_RE.find(prefix)
        val cut = match?.value?.length ?: 1
        val nextPos = (pos - cut).coerceAtLeast(0)
        val nextText = state.text.removeRange(nextPos, pos)
        return LatexEditState(nextText, nextPos, nextPos)
    }

    /** Clears all text and resets caret to 0. */
    fun clear(): LatexEditState = LatexEditState("", 0, 0)

    /** Moves the caret by [delta] characters. */
    fun moveCaret(state: LatexEditState, delta: Int): LatexEditState {
        val anchor = if (state.hasSelection) {
            if (delta < 0) state.start else state.end
        } else {
            state.start + delta
        }
        val nextPos = anchor.coerceIn(0, state.text.length)
        return LatexEditState(state.text, nextPos, nextPos)
    }

    /**
     * Jumps the caret to the next empty `{}` placeholder or past the next closing `}` or `)`.
     * Ideal for stepping from numerator to denominator in `\frac{a}{}` or limits in `\int_{0}^{L}`.
     */
    fun jumpNextPlaceholder(state: LatexEditState): LatexEditState {
        val pos = state.end
        val text = state.text
        if (text.isEmpty()) return state

        // 1. Prefer the next empty `{}` or `()` strictly at or after pos
        val emptyBrace = text.indexOf("{}", startIndex = pos)
        val emptyParen = text.indexOf("()", startIndex = pos)
        val nextEmpty = listOf(emptyBrace, emptyParen).filter { it >= 0 }.minOrNull()
        if (nextEmpty != null && nextEmpty >= pos) {
            val target = nextEmpty + 1
            return LatexEditState(text, target, target)
        }

        // 2. Otherwise step right past the next closing delimiter `}` or `)`
        for (i in pos until text.length) {
            if (text[i] == '}' || text[i] == ')') {
                // If immediately followed by `{`, jump right inside it
                if (i + 1 < text.length && text[i + 1] == '{') {
                    return LatexEditState(text, i + 2, i + 2)
                }
                return LatexEditState(text, i + 1, i + 1)
            }
        }

        // 3. Fallback: jump to end of expression
        return LatexEditState(text, text.length, text.length)
    }

    /**
     * Wraps the selected text in `$...$` inline math delimiters, or inserts `$|$` at the caret.
     */
    fun insertInlineMathDelimiters(state: LatexEditState): LatexEditState {
        val before = state.text.substring(0, state.start)
        val selected = state.text.substring(state.start, state.end)
        val after = state.text.substring(state.end)
        return if (selected.isNotEmpty()) {
            val wrapped = "\$$selected\$"
            val nextText = before + wrapped + after
            val nextCaret = before.length + wrapped.length
            LatexEditState(nextText, nextCaret, nextCaret)
        } else {
            val nextText = "$before\$\$$after"
            val nextCaret = before.length + 1
            LatexEditState(nextText, nextCaret, nextCaret)
        }
    }

    private fun needsSpaceBetween(left: String, right: String): String {
        if (left.isEmpty() || right.isEmpty()) return ""
        val rightFirst = right[0]
        if (rightFirst.isLetter() && TRAILING_COMMAND_RE.containsMatchIn(left)) {
            return " "
        }
        return ""
    }
}
