package com.example.domain

/**
 * Curated Mechanical Engineering Board Exam parametric numeric drills (fresh randomized numbers
 * every round via vars/calc/ensure), covering PIPE, MDSP, and MESL high-yield calculations.
 */
object BuiltInDrills {
    val packs: List<DrillPack> = listOf(
        DrillPack(
            id = "thermo-gas-cycles",
            title = "Ideal Gases & Air-Standard Cycles",
            subject = "Thermodynamics 1",
            boardGroup = "PIPE",
            lesson = "Lesson 1 · Polytropic, Carnot & Brayton",
            formulas = listOf(
                "Polytropic Index" to "n = 1 + ln(T₂/T₁) / ln(V₁/V₂)",
                "Carnot Efficiency" to "η_Carnot = 1 − T_L / T_H   (absolute K)",
                "Brayton Thermal Efficiency" to "η_Brayton = 1 − 1 / r_p^((k−1)/k)",
                "Otto Thermal Efficiency" to "η_Otto = 1 − 1 / r^(k−1)",
            ),
            items = listOf(
                DrillItemSpec(
                    id = "thermo-poly-n",
                    title = "Polytropic Expansion Index",
                    stem = "A perfect gas expands polytropically from V₁ = {{V1:2}} m³ at T₁ = {{T1c:0}} °C to V₂ = {{V2:2}} m³ at T₂ = {{T2c:0}} °C.",
                    given = "V₁ = {{V1:2}} m³; T₁ = {{T1c:0}} °C ({{T1:1}} K); V₂ = {{V2:2}} m³; T₂ = {{T2c:0}} °C ({{T2:1}} K)",
                    vars = mapOf(
                        "V1" to DrillVarSpec(0.05, 0.12, 0.01),
                        "ratio" to DrillVarSpec(2.5, 4.5, 0.5),
                        "T1c" to DrillVarSpec(120.0, 220.0, 10.0),
                        "T2c" to DrillVarSpec(15.0, 55.0, 5.0),
                    ),
                    calc = linkedMapOf(
                        "V2" to "V1 * ratio",
                        "T1" to "T1c + 273.15",
                        "T2" to "T2c + 273.15",
                        "n" to "1 + ln(T2/T1) / ln(V1/V2)",
                    ),
                    ensure = listOf("n > 1.05", "n < 1.65"),
                    parts = listOf(
                        DrillPartSpec(
                            ask = "Find the polytropic expansion index n.",
                            hint = "T₂ / T₁ = (V₁ / V₂)^(n − 1)  ⇒  n = 1 + ln(T₂/T₁) / ln(V₁/V₂). Convert °C to K first!",
                            work = "T₁ = {{T1c:0}} + 273.15 = {{T1:2}} K\nT₂ = {{T2c:0}} + 273.15 = {{T2:2}} K\nn = 1 + ln({{T2:2}} / {{T1:2}}) / ln({{V1:2}} / {{V2:2}}) = {{n:3}}",
                            answers = listOf(
                                DrillAnswerSpec(label = "n", valueExpr = "n", unit = "", tol = 0.01, dp = 3),
                            ),
                        ),
                    ),
                ),
                DrillItemSpec(
                    id = "thermo-brayton-eta",
                    title = "Ideal Brayton Cycle Efficiency & Work",
                    stem = "An ideal air-standard Brayton cycle operates with a pressure ratio r_p = {{rp:0}}, k = 1.4, and heat input Q_in = {{Qin:0}} kW.",
                    given = "r_p = {{rp:0}}; k = 1.4; Q_in = {{Qin:0}} kW",
                    vars = mapOf(
                        "rp" to DrillVarSpec(6.0, 16.0, 2.0),
                        "Qin" to DrillVarSpec(800.0, 2400.0, 200.0),
                    ),
                    calc = linkedMapOf(
                        "eta" to "(1 - 1 / (rp ^ (0.4 / 1.4))) * 100",
                        "Wnet" to "Qin * (eta / 100)",
                    ),
                    parts = listOf(
                        DrillPartSpec(
                            ask = "Compute the thermal efficiency η in percent.",
                            hint = "η = [1 − 1 / r_p^((k−1)/k)] × 100%, where (k−1)/k = 0.2857.",
                            work = "η = [1 − 1 / {{rp:0}}^(0.4/1.4)] × 100% = {{eta:2}} %",
                            answers = listOf(
                                DrillAnswerSpec(label = "η", valueExpr = "eta", unit = "%", tol = 0.01, dp = 2),
                            ),
                        ),
                        DrillPartSpec(
                            ask = "Compute the net power output W_net in kW.",
                            hint = "W_net = η × Q_in (use decimal efficiency).",
                            work = "W_net = ({{eta:2}} / 100) × {{Qin:0}} = {{Wnet:1}} kW",
                            answers = listOf(
                                DrillAnswerSpec(label = "W_net", valueExpr = "Wnet", unit = "kW", tol = 0.01, dp = 1),
                            ),
                        ),
                    ),
                ),
                DrillItemSpec(
                    id = "thermo-carnot-cop",
                    title = "Carnot Heat Engine & Cooling Capacity",
                    stem = "A Carnot heat engine operates between a source at T_H = {{THc:0}} °C and a sink at T_L = {{TLc:0}} °C, absorbing Q_H = {{QH:0}} kJ/s.",
                    given = "T_H = {{THc:0}} °C; T_L = {{TLc:0}} °C; Q_H = {{QH:0}} kW",
                    vars = mapOf(
                        "THc" to DrillVarSpec(400.0, 750.0, 50.0),
                        "TLc" to DrillVarSpec(20.0, 60.0, 10.0),
                        "QH" to DrillVarSpec(300.0, 900.0, 50.0),
                    ),
                    calc = linkedMapOf(
                        "TH" to "THc + 273.15",
                        "TL" to "TLc + 273.15",
                        "eta" to "(1 - TL / TH) * 100",
                        "W" to "QH * (1 - TL / TH)",
                    ),
                    parts = listOf(
                        DrillPartSpec(
                            ask = "Find the Carnot thermal efficiency η (%) and net power W (kW).",
                            hint = "Always convert temperatures to Kelvin: T(K) = T(°C) + 273.15. η = (1 − T_L/T_H) × 100%.",
                            work = "T_H = {{TH:2}} K, T_L = {{TL:2}} K\nη = (1 − {{TL:2}}/{{TH:2}}) × 100% = {{eta:2}} %\nW = {{QH:0}} × ({{eta:2}}/100) = {{W:1}} kW",
                            answers = listOf(
                                DrillAnswerSpec(label = "η", valueExpr = "eta", unit = "%", tol = 0.01, dp = 2),
                                DrillAnswerSpec(label = "W", valueExpr = "W", unit = "kW", tol = 0.01, dp = 1),
                            ),
                        ),
                    ),
                ),
            ),
        ),
        DrillPack(
            id = "fluid-pumps-pipes",
            title = "Pumps, Affinity Laws & Pipe Flow",
            subject = "Fluid Machineries",
            boardGroup = "PIPE",
            lesson = "Lesson 2 · Hydraulic Power & Head Loss",
            formulas = listOf(
                "Water Power" to "WP = γ Q H = ρ g Q H",
                "Brake Power" to "BP = WP / η_p",
                "Darcy-Weisbach Head Loss" to "h_f = f (L/D) (V² / 2g)",
                "Pump Affinity Laws" to "Q₂/Q₁ = N₂/N₁;  H₂/H₁ = (N₂/N₁)²;  P₂/P₁ = (N₂/N₁)³",
            ),
            items = listOf(
                DrillItemSpec(
                    id = "pump-brake-power",
                    title = "Centrifugal Pump Brake Power",
                    stem = "A centrifugal pump delivers Q = {{Q:3}} m³/s of water (γ = 9.81 kN/m³) against a total dynamic head H = {{H:0}} m with pump efficiency η = {{eta:0}}%.",
                    given = "Q = {{Q:3}} m³/s; H = {{H:0}} m; γ = 9.81 kN/m³; η = {{eta:0}}%",
                    vars = mapOf(
                        "Q" to DrillVarSpec(0.04, 0.20, 0.02),
                        "H" to DrillVarSpec(25.0, 80.0, 5.0),
                        "eta" to DrillVarSpec(70.0, 86.0, 2.0),
                    ),
                    calc = linkedMapOf(
                        "WP" to "9.81 * Q * H",
                        "BP" to "WP / (eta / 100)",
                    ),
                    parts = listOf(
                        DrillPartSpec(
                            ask = "Find the hydraulic water power WP (kW) and required brake power BP (kW).",
                            hint = "WP = γ Q H (in kW when γ = 9.81 kN/m³). BP = WP / η.",
                            work = "WP = 9.81 × {{Q:3}} × {{H:0}} = {{WP:2}} kW\nBP = {{WP:2}} / ({{eta:0}}/100) = {{BP:2}} kW",
                            answers = listOf(
                                DrillAnswerSpec(label = "WP", valueExpr = "WP", unit = "kW", tol = 0.01, dp = 2),
                                DrillAnswerSpec(label = "BP", valueExpr = "BP", unit = "kW", tol = 0.01, dp = 2),
                            ),
                        ),
                    ),
                ),
                DrillItemSpec(
                    id = "pump-affinity",
                    title = "Pump Affinity Laws (Speed Change)",
                    stem = "A pump running at N₁ = {{N1:0}} rpm delivers Q₁ = {{Q1:0}} L/s at H₁ = {{H1:0}} m requiring P₁ = {{P1:0}} kW. Speed is increased to N₂ = {{N2:0}} rpm.",
                    given = "N₁ = {{N1:0}} rpm; N₂ = {{N2:0}} rpm; Q₁ = {{Q1:0}} L/s; H₁ = {{H1:0}} m; P₁ = {{P1:0}} kW",
                    vars = mapOf(
                        "N1" to DrillVarSpec(pick = listOf(1150.0, 1450.0, 1750.0)),
                        "mult" to DrillVarSpec(pick = listOf(1.15, 1.2, 1.25, 1.3)),
                        "Q1" to DrillVarSpec(20.0, 60.0, 5.0),
                        "H1" to DrillVarSpec(18.0, 40.0, 2.0),
                        "P1" to DrillVarSpec(10.0, 30.0, 2.0),
                    ),
                    calc = linkedMapOf(
                        "N2" to "round(N1 * mult, 0)",
                        "r" to "N2 / N1",
                        "H2" to "H1 * r^2",
                        "P2" to "P1 * r^3",
                    ),
                    parts = listOf(
                        DrillPartSpec(
                            ask = "Find the new head H₂ (m) and new power P₂ (kW).",
                            hint = "H₂ = H₁(N₂/N₁)² and P₂ = P₁(N₂/N₁)³.",
                            work = "r = {{N2:0}} / {{N1:0}} = {{r:4}}\nH₂ = {{H1:0}} × ({{r:4}})² = {{H2:2}} m\nP₂ = {{P1:0}} × ({{r:4}})³ = {{P2:2}} kW",
                            answers = listOf(
                                DrillAnswerSpec(label = "H₂", valueExpr = "H2", unit = "m", tol = 0.015, dp = 2),
                                DrillAnswerSpec(label = "P₂", valueExpr = "P2", unit = "kW", tol = 0.015, dp = 2),
                            ),
                        ),
                    ),
                ),
            ),
        ),
        DrillPack(
            id = "mdsp-shafts-gears",
            title = "Shafts, Torque & Spur Gear Design",
            subject = "Machine Design 1",
            boardGroup = "MDSP",
            lesson = "Lesson 3 · Torsional Stress & Gear Trains",
            formulas = listOf(
                "Torque from Power" to "T = 9549.3 × P(kW) / N(rpm)   [N·m]",
                "Solid Shaft Shear Stress" to "τ = 16 T / (π d³)",
                "Spur Gear Pitch Diameter" to "D = m × Z   (module × teeth)",
                "Center Distance" to "C = m (Z₁ + Z₂) / 2",
            ),
            items = listOf(
                DrillItemSpec(
                    id = "md-solid-shaft",
                    title = "Solid Shaft Diameter (Pure Torsion)",
                    stem = "A solid steel shaft transmits P = {{P:0}} kW at N = {{N:0}} rpm. The allowable shear stress is τ_allow = {{tau:0}} MPa.",
                    given = "P = {{P:0}} kW; N = {{N:0}} rpm; τ_allow = {{tau:0}} MPa",
                    vars = mapOf(
                        "P" to DrillVarSpec(15.0, 90.0, 5.0),
                        "N" to DrillVarSpec(pick = listOf(300.0, 450.0, 600.0, 900.0, 1200.0)),
                        "tau" to DrillVarSpec(40.0, 80.0, 5.0),
                    ),
                    calc = linkedMapOf(
                        "T" to "P * 1000 * 60 / (2 * pi * N)",
                        "d" to "(16 * T * 1000 / (pi * tau)) ^ (1/3)",
                    ),
                    parts = listOf(
                        DrillPartSpec(
                            ask = "Compute the transmitted torque T (N·m).",
                            hint = "T = 60 P / (2π N) = 9549.3 × P(kW) / N(rpm).",
                            work = "T = 60 × ({{P:0}} × 1000) / (2π × {{N:0}}) = {{T:2}} N·m",
                            answers = listOf(
                                DrillAnswerSpec(label = "T", valueExpr = "T", unit = "N·m", tol = 0.01, dp = 2),
                            ),
                        ),
                        DrillPartSpec(
                            ask = "Find the minimum shaft diameter d (mm).",
                            hint = "d = [16 T(N·mm) / (π τ_allow(MPa))]^(1/3). Remember 1 N·m = 1000 N·mm.",
                            work = "T = {{T:2}} × 1000 N·mm\nd = [16 × {{T:2}} × 1000 / (π × {{tau:0}})]^(1/3) = {{d:2}} mm",
                            answers = listOf(
                                DrillAnswerSpec(label = "d", valueExpr = "d", unit = "mm", tol = 0.01, dp = 2),
                            ),
                        ),
                    ),
                ),
                DrillItemSpec(
                    id = "md-gear-center",
                    title = "Spur Gear Center Distance & Speed",
                    stem = "A pinion with Z₁ = {{Z1:0}} teeth and module m = {{m:0}} mm drives a gear with Z₂ = {{Z2:0}} teeth. The pinion rotates at N₁ = {{N1:0}} rpm.",
                    given = "Z₁ = {{Z1:0}}; Z₂ = {{Z2:0}}; m = {{m:0}} mm; N₁ = {{N1:0}} rpm",
                    vars = mapOf(
                        "Z1" to DrillVarSpec(16.0, 26.0, 2.0),
                        "Z2" to DrillVarSpec(40.0, 80.0, 4.0),
                        "m" to DrillVarSpec(pick = listOf(3.0, 4.0, 5.0, 6.0, 8.0)),
                        "N1" to DrillVarSpec(pick = listOf(900.0, 1200.0, 1500.0, 1800.0)),
                    ),
                    calc = linkedMapOf(
                        "C" to "m * (Z1 + Z2) / 2",
                        "N2" to "N1 * Z1 / Z2",
                    ),
                    parts = listOf(
                        DrillPartSpec(
                            ask = "Calculate the center distance C (mm) and gear speed N₂ (rpm).",
                            hint = "C = m(Z₁ + Z₂)/2 and N₂ = N₁(Z₁/Z₂).",
                            work = "C = {{m:0}} × ({{Z1:0}} + {{Z2:0}}) / 2 = {{C:1}} mm\nN₂ = {{N1:0}} × {{Z1:0}} / {{Z2:0}} = {{N2:1}} rpm",
                            answers = listOf(
                                DrillAnswerSpec(label = "C", valueExpr = "C", unit = "mm", tol = 0.01, dp = 1),
                                DrillAnswerSpec(label = "N₂", valueExpr = "N2", unit = "rpm", tol = 0.01, dp = 1),
                            ),
                        ),
                    ),
                ),
            ),
        ),
        DrillPack(
            id = "mesl-econ-interest",
            title = "Engineering Economics & Time Value",
            subject = "Engineering Economics",
            boardGroup = "MESL",
            lesson = "Lesson 4 · Compound Interest & Annuities",
            formulas = listOf(
                "Compound Amount" to "F = P (1 + i)^n",
                "Effective Annual Rate" to "i_eff = (1 + r/m)^m − 1",
                "Ordinary Annuity Present Worth" to "P = A [1 − (1 + i)^(−n)] / i",
            ),
            items = listOf(
                DrillItemSpec(
                    id = "econ-compound",
                    title = "Compound Future Worth & Effective Rate",
                    stem = "An engineer invests P = {{P:0}} pesos at a nominal rate r = {{r:0}}% compounded quarterly (m = 4) for t = {{t:0}} years.",
                    given = "P = {{P:0}}; r = {{r:0}}% nominal; m = 4; t = {{t:0}} years",
                    vars = mapOf(
                        "P" to DrillVarSpec(20000.0, 100000.0, 10000.0),
                        "r" to DrillVarSpec(6.0, 14.0, 2.0),
                        "t" to DrillVarSpec(4.0, 10.0, 1.0),
                    ),
                    calc = linkedMapOf(
                        "ieff" to "((1 + (r/100)/4)^4 - 1) * 100",
                        "F" to "P * (1 + (r/100)/4)^(4 * t)",
                    ),
                    parts = listOf(
                        DrillPartSpec(
                            ask = "Find the effective annual interest rate i_eff (%) and future worth F.",
                            hint = "i_eff = [(1 + r/m)^m − 1] × 100%. F = P (1 + r/m)^(m·t).",
                            work = "i_eff = [(1 + {{r:0}}%/4)^4 − 1] × 100% = {{ieff:2}} %\nF = {{P:0}} × (1 + {{r:0}}%/4)^(4×{{t:0}}) = {{F:2}}",
                            answers = listOf(
                                DrillAnswerSpec(label = "i_eff", valueExpr = "ieff", unit = "%", tol = 0.01, dp = 2),
                                DrillAnswerSpec(label = "F", valueExpr = "F", unit = "PHP", tol = 0.01, dp = 2),
                            ),
                        ),
                    ),
                ),
            ),
        ),
        DrillPack(
            id = "heat-transfer-conduction",
            title = "Conduction, Convection & LMTD",
            subject = "Heat Transfer",
            boardGroup = "PIPE",
            lesson = "Lesson 5 · Fourier's Law & Heat Exchangers",
            formulas = listOf(
                "Plane Wall Conduction" to "Q = k A (T₁ − T₂) / L",
                "LMTD" to "ΔT_lm = (ΔT₁ − ΔT₂) / ln(ΔT₁ / ΔT₂)",
                "Heat Exchanger Duty" to "Q = U A ΔT_lm",
            ),
            items = listOf(
                DrillItemSpec(
                    id = "ht-lmtd",
                    title = "Counterflow Heat Exchanger LMTD & Area",
                    stem = "A counterflow heat exchanger transfers Q = {{Q:0}} kW with overall U = {{U:0}} W/(m²·K). Terminal temperature differences are ΔT₁ = {{dT1:0}} °C and ΔT₂ = {{dT2:0}} °C.",
                    given = "Q = {{Q:0}} kW; U = {{U:0}} W/(m²·K); ΔT₁ = {{dT1:0}} °C; ΔT₂ = {{dT2:0}} °C",
                    vars = mapOf(
                        "Q" to DrillVarSpec(60.0, 200.0, 20.0),
                        "U" to DrillVarSpec(250.0, 600.0, 50.0),
                        "dT1" to DrillVarSpec(40.0, 75.0, 5.0),
                        "dT2" to DrillVarSpec(12.0, 28.0, 2.0),
                    ),
                    calc = linkedMapOf(
                        "lmtd" to "(dT1 - dT2) / ln(dT1 / dT2)",
                        "A" to "(Q * 1000) / (U * lmtd)",
                    ),
                    ensure = listOf("dT1 > dT2 + 5"),
                    parts = listOf(
                        DrillPartSpec(
                            ask = "Find ΔT_lm (°C) and the required surface area A (m²).",
                            hint = "ΔT_lm = (ΔT₁ − ΔT₂) / ln(ΔT₁/ΔT₂). Convert Q to Watts: A = (Q × 1000) / (U · ΔT_lm).",
                            work = "ΔT_lm = ({{dT1:0}} − {{dT2:0}}) / ln({{dT1:0}}/{{dT2:0}}) = {{lmtd:2}} °C\nA = ({{Q:0}} × 1000) / ({{U:0}} × {{lmtd:2}}) = {{A:2}} m²",
                            answers = listOf(
                                DrillAnswerSpec(label = "ΔT_lm", valueExpr = "lmtd", unit = "°C", tol = 0.01, dp = 2),
                                DrillAnswerSpec(label = "A", valueExpr = "A", unit = "m²", tol = 0.01, dp = 2),
                            ),
                        ),
                    ),
                ),
            ),
        ),
    )

    fun byId(id: String): DrillPack? = packs.firstOrNull { it.id == id }
}
