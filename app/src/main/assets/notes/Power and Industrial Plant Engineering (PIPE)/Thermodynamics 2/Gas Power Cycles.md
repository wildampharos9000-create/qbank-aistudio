---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Thermodynamics 2
topic: Gas power cycles
subtopic:
  - Otto cycle
  - "Diesel & dual cycles"
  - "Brayton & other cycles"
  - Air-standard analysis
concepts:
  - Internal and external combustion engines
  - Air-standard assumptions
  - Reciprocating engine nomenclature
  - Compression ratio, cutoff ratio, expansion ratio, pressure ratio
  - Percent clearance and clearance volume
  - Mean effective pressure
  - Otto cycle
  - Diesel cycle
  - Dual (limited-pressure) cycle
  - Brayton cycle, back work ratio, optimum pressure ratio
  - Variable specific heats (air table, relative pressure)
  - Compressor and turbine isentropic efficiency
  - Regeneration, intercooling, reheating
  - Stirling and Ericsson cycles
  - Octane and cetane number
sources:
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 2 Internal Combustion Engine: pp. 201-204"
  - "Capote & Mandawe, Ch. 5 Gas Turbine Plant: pp. 345-346 (air-standard cycle)"
  - "Agulan, Lesson 4.0 Diesel Power Plant: slides 7-9 (Diesel cycle)"
  - "Agulan, Lesson 5.0 Gas Turbine Power Plant: slides 10-11, 20-21 (Brayton cycle, regeneration); Problem Solving handout problems 2-3"
  - "Mallare, 01_Introduction to Power Plant Engineering v1.3: slides 38-39"
  - "Cengel & Boles, Table A-17, Ideal-gas properties of air (course property tables)"
status: unread
board-subject: PIPE
tags:
  - Gas-power-cycles
  - Otto-cycle
  - Diesel-and-dual-cycles
  - Brayton-and-other-cycles
  - Air-standard-analysis
semester: 2nd Year - 2nd Semester
needs:
  - "[[Thermodynamic Properties and Processes of Gases and Vapors]]"
---

# Gas Power Cycles

> [!abstract] Overview
> - **Air-standard assumptions:** why an engine that burns fuel can be analyzed as a closed cycle of air; cold versus variable-specific-heat analysis.
> - **Reciprocating-engine vocabulary:** bore, stroke, TDC and BDC, displacement and clearance volume, percent clearance, compression, cutoff, expansion and pressure ratios, mean effective pressure.
> - **The Otto cycle** (spark ignition, constant-volume heat addition), **the Diesel cycle** (compression ignition, constant-pressure heat addition) and **the dual cycle** (both), each with its processes, energy equations and closed-form efficiency, and a fully worked example.
> - **The Brayton cycle** (gas turbines): pressure ratio, back work ratio, the optimum pressure ratio for maximum work, and two worked problems from the ME 414 set, one ideal with the air table and one with 80 % component efficiencies.
> - **Improving the Brayton cycle:** regeneration (and when it stops helping), intercooling and reheating; the Ericsson and Stirling cycles.
> - **Fuel ignition quality:** octane and cetane numbers.

**Sources.** Capote and Mandawe, *Power Plant Engineering Reviewer*, Chapter 2, *Internal Combustion Engine* (pp. 201 to 204), and the air-standard part of Chapter 5, *Gas Turbine Plant* (pp. 345 to 346); Engr. Anthony Vic C. Agulan, *Lesson 4.0 Diesel Power Plant* (slides 7 to 9) and *Lesson 5.0 Gas Turbine Power Plant* (slides 10, 11, 20, 21) with its problem-solving handout; Engr. Darren Efren D.C. Mallare, *01 Introduction to Power Plant Engineering v1.3*, slides 38 and 39. The plant hardware and the real-engine performance measures (indicated and brake power, fuel consumption, heat balance) are in [[Diesel Power Plants]] and [[Gas Turbine Power Plants]].

**Constants used unless a problem states otherwise:** air $c_p = 1.005$ kJ/kg·K, $c_v = 0.718$ kJ/kg·K, $R = 0.287$ kJ/kg·K, $k = 1.4$. (Some Philippine reviewers use $c_p = 1.0062$ and $c_v = 0.7186$; the answers move only in the third significant figure.)

**Assumed background.** Ideal-gas processes, especially the isentropic relations $Pv^k = C$, $T_2/T_1 = (P_2/P_1)^{(k-1)/k} = (v_1/v_2)^{k-1}$ ([[Equations of State; Ideal and Real Gases]], [[Energy, Work, Heat, and the First Law for Closed Systems]]).

---

## 1. Reciprocating Engines and the Air-Standard Idealization

> [!tip] Quick fact
> Air-standard cycles replace combustion with constant-volume or constant-pressure heat addition to air in a closed loop ($c_p = 1.005\ \text{kJ/kg}\cdot\text{K}$, $c_v = 0.718\ \text{kJ/kg}\cdot\text{K}$, $k = 1.4$). Real engines reach about half to two thirds of the air-standard efficiency.

> [!info] Internal combustion engine
> An **internal combustion engine** is an engine in which heat is generated **inside the work-producing unit**. The combustor and the work-producing unit are the same, and the products of combustion become the working fluid.
>
> Example: gasoline (spark-ignition) and diesel (compression-ignition) engines; gas turbines, where combustion happens inside the machine's own flow path.
> *(Capote & Mandawe p. 201)*

An **external combustion engine**, by contrast, burns its fuel outside the working fluid and transfers the heat through a wall: the steam plant of [[Vapor and Combined Power Cycles]] is the standard example.

A real internal combustion engine is not a thermodynamic cycle at all: fresh air enters, burns with fuel, and leaves as exhaust products. To analyze it with the tools of cycles, it is replaced by an idealized closed cycle.

> [!info] Air-standard assumptions
> 1. The working fluid is **air**, circulating in a **closed loop**, and behaving as an **ideal gas**.
> 2. All processes are **internally reversible**.
> 3. The combustion process is replaced by **heat addition from an external source**.
> 4. The exhaust process is replaced by **heat rejection** that returns the air to its initial state.
>
> **Cold-air-standard** analysis adds one more assumption: constant specific heats at their room-temperature values. **Variable-specific-heat** analysis uses the air table (Table A-17) instead, which matters when temperatures run above about 1000 K.

The air-standard cycles are models, not predictions. Their efficiencies are optimistic (real engines reach perhaps half to two thirds of them), but they show correctly **which parameters matter and in which direction**, and that is what the board asks about.

### 1.1 Reciprocating-engine vocabulary

| Term | Meaning |
|---|---|
| Bore, $D$ | cylinder diameter |
| Stroke, $L$ | distance the piston travels between its extreme positions |
| Top dead center (TDC) | piston position at minimum cylinder volume |
| Bottom dead center (BDC) | piston position at maximum cylinder volume |
| Clearance volume, $V_c$ | minimum volume, at TDC |
| Displacement (swept) volume, $V_D$ | volume swept by the piston, $V_D = V_{\max} - V_{\min} = \tfrac{\pi}{4}D^2 L$ per cylinder |

> [!info] Compression ratio
> The **compression ratio** is the ratio of the maximum to the minimum cylinder volume. It is a **volume** ratio, not a pressure ratio.
>
> Formula: $r_k = \dfrac{V_1}{V_2} = \dfrac{V_D + V_c}{V_c}$ (for the Otto cycle also $= V_4/V_3$)
> Units: dimensionless
> *(Capote & Mandawe pp. 201, 203, 204)*

> [!info] Percent clearance and clearance volume
> **Percent clearance** is the clearance volume as a fraction of the displacement.
>
> Formula: $c = \dfrac{V_c}{V_D} = \dfrac{1}{r_k - 1}$, $\quad V_c = c\,V_D$
>
> The second form follows from $r_k = (V_D + V_c)/V_c = 1/c + 1$.
> *(Capote & Mandawe pp. 202 to 204)*

> [!info] Volume displacement
> Formula: $V_D = V_1 - V_2$
> For a running engine, displacement rate $= \tfrac{\pi}{4}D^2 L \times$ (number of cylinders) $\times$ (power strokes per unit time) is used in [[Diesel Power Plants]].

> [!info] Mean effective pressure (MEP)
> The **mean effective pressure** is the constant pressure that, acting on the piston through the whole stroke, would produce the same net work as the actual cycle.
>
> Formula: $P_m = \dfrac{W_{\text{net}}}{V_D}$
> Units: kPa (with $W$ in kJ and $V$ in m³)
>
> It lets engines of different sizes be compared: a higher MEP means more work from the same swept volume.
> *(Capote & Mandawe pp. 202 to 204)*

![[2.2-11-reciprocating-geometry.png|520]]
*Reciprocating cylinder geometry (TDC, BDC, bore $D$, stroke $L$, clearance volume $V_c$, displacement $V_D$) and the equal-area mean effective pressure rectangle on $P$–$V$ coordinates.*

---

## 2. The Otto cycle

> [!tip] Quick fact
> **Otto efficiency** depends only on compression ratio $r_k$ and $k$: $e = 1 - r_k^{1-k}$. At $r_k = 8$ and $k = 1.4$, $e = 56.5\ \%$.

> [!info] Otto cycle
> The **Otto cycle** is the ideal (air-standard) cycle for the **spark-ignition** engine, commonly the gasoline engine. It is a **constant-volume combustion** cycle, named after Nikolaus A. Otto (1832 to 1891).[^si-fuels]
> *(Capote & Mandawe p. 201)*

![[2.2-01-capote-otto-pv-ts.png|480]]
*Otto cycle on P–V and T–s diagrams; heat added at constant volume 2–3, rejected at constant volume 4–1; the shaded area is the net work. Capote & Mandawe p. 201.*

| Process | Idealization |
|---|---|
| 1–2 | isentropic compression |
| 2–3 | isometric (constant-volume) heat addition |
| 3–4 | isentropic expansion |
| 4–1 | isometric heat rejection |

The constant-volume heat addition models combustion so fast that the piston barely moves while it happens. The constant-volume heat rejection models the exhaust valve opening at BDC and the pressure falling before the piston moves.

> [!info] Otto cycle relations
> Heat added: $Q_A = mc_v(T_3 - T_2)$
> Heat rejected: $Q_R = mc_v(T_4 - T_1)$ (magnitude; Capote writes $Q_R = mc_v(T_1 - T_4)$, negative)
> Net work: $W_{\text{net}} = Q_A - Q_R$
> Efficiency: $e = \dfrac{W_{\text{net}}}{Q_A} = 1 - \dfrac{1}{r_k^{\,k-1}}$
> Compression ratio: $r_k = \dfrac{V_1}{V_2} = \dfrac{V_4}{V_3}$
> *(Capote & Mandawe p. 201)*

**Where the closed form comes from.** Both isentropic legs span the same volume ratio, so $T_2/T_1 = T_3/T_4 = r_k^{\,k-1}$. Then

$e = 1 - \dfrac{c_v(T_4 - T_1)}{c_v(T_3 - T_2)} = 1 - \dfrac{T_1(T_4/T_1 - 1)}{T_2(T_3/T_2 - 1)}$

and since $T_4/T_1 = T_3/T_2$, the brackets cancel, leaving $e = 1 - T_1/T_2 = 1 - 1/r_k^{\,k-1}$.

**The efficiency depends only on the compression ratio** (and $k$). Raising $r_k$ raises efficiency, but in a spark-ignition engine the compression ratio is limited to about 8 to 12 by **knock**: the unburned mixture autoignites ahead of the flame. That limit is what the octane number (Section 7) measures.

> [!example] Board-type example: Otto cycle
> An air-standard Otto cycle has a compression ratio of 8. At the start of compression the air is at 100 kPa and 300 K. Heat added is 800 kJ/kg. Find the temperatures and pressures at each state, the net work, the efficiency, the MEP and the percent clearance.

**State 2** (isentropic compression):
$T_2 = T_1 r_k^{\,k-1} = (300)(8)^{0.4} = (300)(2.2974) = 689.2$ K
$P_2 = P_1 r_k^{\,k} = (100)(8)^{1.4} = 1837.9$ kPa

**State 3** (constant-volume heat addition):
$T_3 = T_2 + \dfrac{Q_A}{c_v} = 689.2 + \dfrac{800}{0.718} = 1803.4$ K
$P_3 = P_2\dfrac{T_3}{T_2} = (1837.9)\dfrac{1803.4}{689.2} = 4809$ kPa

**State 4** (isentropic expansion):
$T_4 = \dfrac{T_3}{r_k^{\,k-1}} = \dfrac{1803.4}{2.2974} = 785.0$ K

**Work and efficiency:**
$Q_R = c_v(T_4 - T_1) = (0.718)(785.0 - 300) = 348.2$ kJ/kg
$W_{\text{net}} = 800 - 348.2 = 451.8$ kJ/kg
$e = \dfrac{451.8}{800} = 0.5647$
Check: $1 - 1/2.2974 = 0.5647$. Agrees.

**MEP:**
$v_1 = \dfrac{RT_1}{P_1} = \dfrac{(0.287)(300)}{100} = 0.861$ m³/kg
$v_2 = \dfrac{v_1}{r_k} = \dfrac{0.861}{8} = 0.1076$ m³/kg
$P_m = \dfrac{W_{\text{net}}}{v_1 - v_2} = \dfrac{451.8}{0.861 - 0.1076} = 599.7$ kPa

**Percent clearance:** $c = \dfrac{1}{8 - 1} = 0.1429$

> [!success] Answer
> $\boxed{T_2 = 689.2\ \text{K},\ P_2 = 1837.9\ \text{kPa};\ T_3 = 1803.4\ \text{K},\ P_3 = 4809\ \text{kPa};\ T_4 = 785.0\ \text{K}}$
> $\boxed{W_{\text{net}} = 451.8\ \text{kJ/kg},\ e = 56.5\ \%,\ P_m = 599.7\ \text{kPa},\ c = 14.3\ \%}$

---

## 3. The Diesel cycle

> [!tip] Quick fact
> At the **same compression ratio**, Otto is more efficient than Diesel ($B > 1$ for $r_c > 1$). In practice, diesels run higher $r_k$ (14 to 22 vs. 8 to 12) because they compress air alone without knock.

> [!info] Diesel cycle
> The **Diesel cycle** is the ideal (air-standard) cycle for the **compression-ignition** engine (diesel engine). It is a **constant-pressure combustion** cycle, named after Rudolf Diesel (1858 to 1913).
> *(Capote & Mandawe p. 202)*

In the engine, only air is drawn in and compressed, to a temperature high enough to ignite the fuel without a spark. The four strokes *(Agulan L4.0, slide 7)*:

1. **Intake:** only air enters the cylinder (intake valve open).
2. **Compression:** the air is compressed as the piston rises (both valves closed), heating well above the fuel's ignition temperature.
3. **Power:** fuel is injected as the piston nears TDC; the heat of compression ignites it, and combustion continues while the piston moves down, so the pressure stays roughly constant.
4. **Exhaust:** the piston rises and pushes the burned gases out (exhaust valve open).

The compression and power strokes, with both valves shut, are the standard example of a **closed system** inside a power plant: the one place where $Q - W = \Delta U$ applies directly *(Mallare Deck 1, slides 34 and 35)*.

![[2.2-07-diesel-engine-strokes.png|420]]
*Diesel engine cycle: air intake, compression ("press"), fuel injection and combustion, exhaust. Agulan L4.0, slide 9.*

![[2.2-06-diesel-cycle-pv-ts.png|520]]
*Diesel cycle on P–V and T–s diagrams: 1–2 isentropic compression, 2–3 constant-pressure heat addition, 3–4 isentropic expansion, 4–1 constant-volume heat rejection. Agulan L4.0, slide 8.*

![[2.2-02-capote-diesel-pv-ts.png|480]]
*The same cycle as drawn by Capote & Mandawe p. 202.*

| Process | Idealization |
|---|---|
| 1–2 | isentropic compression |
| 2–3 | isobaric (constant-pressure) heat addition |
| 3–4 | isentropic expansion |
| 4–1 | isometric heat rejection |

On the T–s diagram, the constant-volume line 4–1 is steeper than the constant-pressure line 2–3, which is why the cycle closes as it does *(Mallare Deck 1, slide 39)*.

> [!info] Cutoff ratio and expansion ratio
> **Cutoff ratio** is the ratio of the volumes at the end and the start of heat addition.
> Formula: $r_c = \dfrac{V_3}{V_2}$
>
> **Expansion ratio** is the ratio of the volumes at the end and the start of the isentropic expansion.
> Formula: $r_e = \dfrac{V_4}{V_3}$
>
> Since $V_4 = V_1$: $r_k = r_c\,r_e$
> *(Capote & Mandawe p. 203)*

> [!info] Diesel cycle relations
> Heat added: $Q_A = mc_p(T_3 - T_2)$
> Heat rejected: $Q_R = mc_v(T_4 - T_1)$
> Net work: $W_{\text{net}} = Q_A - Q_R$
> Efficiency: $e = \dfrac{W_{\text{net}}}{Q_A} = 1 - \dfrac{B}{A}$, where $A = r_k^{\,k-1}$ and $B = \dfrac{r_c^{\,k} - 1}{k(r_c - 1)}$
> *(Capote & Mandawe pp. 202 to 203)*

**Reading the closed form.** $B$ is always greater than 1 for $r_c > 1$, so **at the same compression ratio the Diesel cycle is less efficient than the Otto cycle**, and it gets worse as the cutoff ratio (the load) increases. Diesel engines are nevertheless more efficient in practice, because with no fuel in the cylinder during compression there is no knock limit, and they run compression ratios of about 14 to 22.

A useful shortcut for state 4: $T_4 = T_1 r_c^{\,k}$ (from $T_3 = T_2 r_c$ and the two isentropic legs).

> [!example] Board-type example: Diesel cycle
> An air-standard Diesel cycle has a compression ratio of 18 and a cutoff ratio of 2. At the beginning of compression the air is at 100 kPa and 300 K. Find the heat added, the net work, the efficiency and the MEP.

$T_2 = (300)(18)^{0.4} = (300)(3.1777) = 953.3$ K
$P_2 = (100)(18)^{1.4} = 5720$ kPa
$T_3 = T_2 r_c = (953.3)(2) = 1906.6$ K
$Q_A = c_p(T_3 - T_2) = (1.005)(1906.6 - 953.3) = 958.1$ kJ/kg
$T_4 = T_1 r_c^{\,k} = (300)(2)^{1.4} = (300)(2.6390) = 791.7$ K
$Q_R = c_v(T_4 - T_1) = (0.718)(791.7 - 300) = 353.0$ kJ/kg
$W_{\text{net}} = 958.1 - 353.0 = 605.1$ kJ/kg
$e = \dfrac{605.1}{958.1} = 0.6316$

Check with the closed form:
$B = \dfrac{2^{1.4} - 1}{1.4(2 - 1)} = \dfrac{1.6390}{1.4} = 1.1707$
$e = 1 - \dfrac{1.1707}{3.1777} = 0.6316$. Agrees.

MEP: $v_1 = 0.861$ m³/kg, $v_2 = 0.861/18 = 0.04783$ m³/kg
$P_m = \dfrac{605.1}{0.861 - 0.04783} = 744$ kPa

> [!success] Answer
> $\boxed{Q_A = 958.1\ \text{kJ/kg},\ W_{\text{net}} = 605.1\ \text{kJ/kg},\ e = 63.2\ \%,\ P_m = 744\ \text{kPa}}$
> An Otto cycle at $r_k = 18$ would reach $1 - 1/3.1777 = 68.5\ \%$; the constant-pressure heat addition costs about 5 points.

---

## 4. The dual (limited-pressure) cycle

> [!info] Dual combustion cycle
> The **dual combustion cycle** adds heat partly at constant volume and partly at constant pressure. It is also called the **limited-pressure cycle**, and it models real high-speed compression-ignition engines more closely than either the Otto or the Diesel cycle: part of the fuel burns almost instantly near TDC, the rest as the piston begins to move.
> *(Capote & Mandawe p. 203)*

![[2.2-03-capote-dual-pv-ts.png|480]]
*Dual cycle on P–V and T–s diagrams: $Q_x$ added at constant volume 2–3, $Q_y$ at constant pressure 3–4. Capote & Mandawe p. 203.*

| Process | Idealization |
|---|---|
| 1–2 | isentropic compression |
| 2–3 | isometric heat addition, $Q_x$ |
| 3–4 | isobaric heat addition, $Q_y$ |
| 4–5 | isentropic expansion |
| 5–1 | isometric heat rejection |

> [!info] Dual cycle relations
> Heat added: $Q_A = Q_x + Q_y = mc_v(T_3 - T_2) + mc_p(T_4 - T_3)$
> Heat rejected: $Q_R = mc_v(T_5 - T_1)$
> Net work: $W_{\text{net}} = Q_A - Q_R$
> Efficiency: $e = 1 - \dfrac{C}{A}$, where $A = r_k^{\,k-1}$ and $C = \dfrac{r_p r_c^{\,k} - 1}{(r_p - 1) + r_p k(r_c - 1)}$
> Compression ratio $r_k = V_1/V_2$; cutoff ratio $r_c = V_4/V_3$; expansion ratio $r_e = V_5/V_4$; **pressure ratio** $r_p = P_3/P_2$
> *(Capote & Mandawe pp. 203 to 204)*

Setting $r_p = 1$ recovers the Diesel formula; setting $r_c = 1$ recovers the Otto formula. For the same compression ratio and heat input, efficiency ranks **Otto > dual > Diesel**. For the same peak pressure and temperature (which is what materials limit), the ranking reverses: **Diesel > dual > Otto**.

> [!example] Board-type example: dual cycle
> A dual cycle has $r_k = 16$, pressure ratio $r_p = 1.5$ and cutoff ratio $r_c = 1.6$. Intake conditions are 100 kPa and 300 K. Find the heat added, the net work and the efficiency.

$T_2 = (300)(16)^{0.4} = (300)(3.0314) = 909.4$ K
$T_3 = r_p T_2 = (1.5)(909.4) = 1364.1$ K
$T_4 = r_c T_3 = (1.6)(1364.1) = 2182.6$ K
$Q_x = c_v(T_3 - T_2) = (0.718)(1364.1 - 909.4) = 326.5$ kJ/kg
$Q_y = c_p(T_4 - T_3) = (1.005)(2182.6 - 1364.1) = 822.6$ kJ/kg
$Q_A = 326.5 + 822.6 = 1149.1$ kJ/kg

$T_5 = T_1 r_p r_c^{\,k} = (300)(1.5)(1.6)^{1.4} = (300)(1.5)(1.9309) = 868.9$ K
$Q_R = c_v(T_5 - T_1) = (0.718)(868.9 - 300) = 408.5$ kJ/kg
$W_{\text{net}} = 1149.1 - 408.5 = 740.6$ kJ/kg
$e = \dfrac{740.6}{1149.1} = 0.6445$

Check: $C = \dfrac{(1.5)(1.9309) - 1}{0.5 + (1.5)(1.4)(0.6)} = \dfrac{1.8964}{1.76} = 1.0775$; $\ e = 1 - \dfrac{1.0775}{3.0314} = 0.6446$. Agrees.

> [!success] Answer
> $\boxed{Q_A = 1149.1\ \text{kJ/kg},\ W_{\text{net}} = 740.6\ \text{kJ/kg},\ e = 64.5\ \%}$

---

## 5. The Brayton cycle

> [!tip] Quick fact
> **Brayton back work ratio** ($W_C/W_t$) is typically **40 to 60 %**, because the compressor handles a large-volume gas rather than a liquid.

> [!info] Brayton cycle
> The **Brayton cycle** is the ideal cycle for **gas-turbine** engines. The working fluid is modelled as circulating in a closed loop: the combustion and exhaust processes are replaced by **constant-pressure heat addition and heat rejection**.
> *(Agulan L5.0, slide 10; Capote & Mandawe p. 345)*

![[2.2-04-capote-brayton-plant-and-ts.png|520]]
*Air-standard gas-turbine plant (compressor, combustor, turbine driving the compressor and the generator) and its T–s diagram, the Brayton cycle. Capote & Mandawe p. 345.*

![[2.2-08-brayton-processes-ts-pv.png|480]]
*The four internally reversible processes of the ideal Brayton cycle on T–s and P–v diagrams. Agulan L5.0, slide 11.*

| Process | Device | Idealization | On the P–v diagram | On the T–s diagram |
|---|---|---|---|---|
| 1–2 | compressor | isentropic compression | steep curve up and to the left | vertical line up |
| 2–3 | combustion chamber | constant-pressure heat addition | horizontal to the right | curve up and to the right along an isobar |
| 3–4 | turbine | isentropic expansion | curve down and to the right | vertical line down |
| 4–1 | exhaust (heat exchanger in a closed cycle) | constant-pressure heat rejection | horizontal to the left | curve down and to the left |

*(Agulan L5.0, slide 11; Mallare Deck 1, slide 38)*

### 5.1 Brayton relations

With $\dot m_a$ the air flow and $\dot m_g$ the gas flow through the turbine (air plus fuel; equal to $\dot m_a$ in the air-standard model) *(Capote & Mandawe pp. 345 to 346)*:

> [!info] Isentropic compression 1–2 and expansion 3–4
> $P_1V_1^{\,k} = P_2V_2^{\,k}$, $\quad \dfrac{T_2}{T_1} = \left(\dfrac{P_2}{P_1}\right)^{(k-1)/k} = \left(\dfrac{V_1}{V_2}\right)^{k-1}$
> $P_3V_3^{\,k} = P_4V_4^{\,k}$, $\quad \dfrac{T_3}{T_4} = \left(\dfrac{P_3}{P_4}\right)^{(k-1)/k} = \left(\dfrac{V_4}{V_3}\right)^{k-1}$
>
> **Pressure ratio:** $r_p = \dfrac{P_2}{P_1} = \dfrac{P_3}{P_4}$

> [!info] Work, heat and efficiency
> Compressor work: $W_C = \dot m_a c_{pa}(T_2 - T_1)$
> Heat added in the combustor: $Q_A = \dot m_g c_{pg}(T_3 - T_2)$
> Turbine work: $W_t = \dot m_g c_{pg}(T_3 - T_4)$
> Net work: $W_n = W_t - W_C$
> Cycle efficiency: $e_c = \dfrac{W_n}{Q_A}$
>
> For the cold-air-standard cycle: $e_c = 1 - \dfrac{1}{r_p^{\,(k-1)/k}} = 1 - \dfrac{T_1}{T_2}$
> *(Capote & Mandawe pp. 345 to 346; Capote takes $c_{pa} = 1.0$ kJ/kg·K for air)*

The closed form comes the same way as the Otto one: $T_2/T_1 = T_3/T_4 = r_p^{(k-1)/k}$, so the bracketed temperature ratios cancel. **Brayton efficiency depends only on the pressure ratio**, just as Otto efficiency depends only on the compression ratio. (In fact an Otto and a Brayton cycle with the same isentropic temperature ratio $T_2/T_1$ have the same efficiency.)

> [!info] Back work ratio
> Formula: $BWR = \dfrac{W_C}{W_t}$
>
> In a gas turbine the compressor handles a gas, so it takes a large share of the turbine's output: typically 40 to 60 %, more when component efficiencies are low. Compare about 1 % for the feed pump of a Rankine cycle ([[Vapor and Combined Power Cycles]]).

### 5.2 The pressure ratio for maximum work

Efficiency rises steadily with $r_p$, but **net work per kilogram does not**. At $r_p = 1$ there is no work; at the pressure ratio where $T_2$ reaches $T_3$ there is no heat addition and again no work. In between, the net work peaks. Setting $d(w_{\text{net}})/dr_p = 0$ for constant specific heats gives

$$r_{p,\text{opt}} = \left(\frac{T_3}{T_1}\right)^{k/[2(k-1)]}, \qquad T_2 = T_4 = \sqrt{T_1T_3}$$

Real gas turbines are designed at pressure ratios near this optimum or somewhat below it, because a plant with small net work per kilogram needs a very large (and costly) air flow for a given output.

> [!example] Board-type example: ideal Brayton cycle, constant specific heats
> An ideal Brayton cycle has a pressure ratio of 8. Air enters the compressor at 300 K and the turbine at 1300 K. Find the compressor and turbine exit temperatures, the back work ratio, the efficiency, and the pressure ratio that would maximize net work.

$r_p^{(k-1)/k} = 8^{0.2857} = 1.8114$
$T_2 = (300)(1.8114) = 543.4$ K
$T_4 = \dfrac{1300}{1.8114} = 717.7$ K

$w_C = c_p(T_2 - T_1) = (1.005)(543.4 - 300) = 244.7$ kJ/kg
$w_t = c_p(T_3 - T_4) = (1.005)(1300 - 717.7) = 585.3$ kJ/kg
$w_{\text{net}} = 585.3 - 244.7 = 340.6$ kJ/kg
$q_A = c_p(T_3 - T_2) = (1.005)(1300 - 543.4) = 760.3$ kJ/kg

$BWR = \dfrac{244.7}{585.3} = 0.418$
$e = \dfrac{340.6}{760.3} = 0.448$; check $1 - 1/1.8114 = 0.448$.

$r_{p,\text{opt}} = \left(\dfrac{1300}{300}\right)^{1.4/0.8} = (4.333)^{1.75} = 13.0$

> [!success] Answer
> $\boxed{T_2 = 543.4\ \text{K},\ T_4 = 717.7\ \text{K},\ BWR = 41.8\ \%,\ e = 44.8\ \%,\ r_{p,\text{opt}} = 13.0}$

### 5.3 Worked Problem 2: ideal Brayton cycle with the air table

When the turbine inlet runs to 1400 K and above, $c_p$ of air changes enough (from 1.005 at 300 K to about 1.2 kJ/kg·K at 1400 K) that constant specific heats noticeably misstate the work. The air table, Table A-17, gives $h$ and the **relative pressure** $P_r$ against temperature. For an isentropic process of an ideal gas with variable specific heats,

$$\frac{P_{r2}}{P_{r1}} = \frac{P_2}{P_1}$$

so an isentropic compression or expansion is followed by multiplying or dividing $P_r$ by the pressure ratio and reading $h$ at the new $P_r$.

> [!example] Problem 2
> Air enters the compressor of an ideal air-standard Brayton cycle at 100 kPa, 300 K, with a volumetric flow rate of 5 m³/s. The compressor pressure ratio is 10. The turbine inlet temperature is 1400 K. Determine (a) the thermal efficiency, (b) the back work ratio, (c) the net power developed, kW.
> *(Agulan L5.0 PS, problems 2 and 3, as reconstructed[^l5-p2])*

**State 1.** From Table A-17 at 300 K: $h_1 = 300.19$ kJ/kg, $P_{r1} = 1.3860$.

**State 2 (isentropic).** $P_{r2} = r_p P_{r1} = (10)(1.3860) = 13.860$. From Table A-17:

| $T$ (K) | $h$ (kJ/kg) | $P_r$ |
|---|---|---|
| 570 | 575.59 | 13.50 |
| **574.1** | **579.87** | **13.86** |
| 580 | 586.04 | 14.38 |

$f = \dfrac{13.86 - 13.50}{14.38 - 13.50} = 0.4091$
$h_2 = 575.59 + 0.4091(586.04 - 575.59) = 579.87$ kJ/kg

**State 3.** From Table A-17 at 1400 K: $h_3 = 1515.42$ kJ/kg, $P_{r3} = 450.5$.

**State 4 (isentropic).** $P_{r4} = \dfrac{P_{r3}}{r_p} = \dfrac{450.5}{10} = 45.05$.

| $T$ (K) | $h$ (kJ/kg) | $P_r$ |
|---|---|---|
| 780 | 800.03 | 43.35 |
| **787.7** | **808.50** | **45.05** |
| 800 | 821.95 | 47.75 |

$f = \dfrac{45.05 - 43.35}{47.75 - 43.35} = 0.3864$
$h_4 = 800.03 + 0.3864(821.95 - 800.03) = 808.50$ kJ/kg

**Work and heat per kilogram**
$w_C = h_2 - h_1 = 579.87 - 300.19 = 279.68$ kJ/kg
$w_t = h_3 - h_4 = 1515.42 - 808.50 = 706.92$ kJ/kg
$q_A = h_3 - h_2 = 1515.42 - 579.87 = 935.55$ kJ/kg

**(a) Thermal efficiency**
$e = \dfrac{w_t - w_C}{q_A} = \dfrac{706.92 - 279.68}{935.55} = \dfrac{427.24}{935.55} = 0.4567$

**(b) Back work ratio**
$BWR = \dfrac{279.68}{706.92} = 0.3956$

**(c) Net power.** Mass flow from the inlet volumetric flow:
$\dot m = \dfrac{P_1(AV)_1}{RT_1} = \dfrac{(100\ \text{kPa})(5\ \text{m}^3/\text{s})}{(0.287\ \text{kJ/kg·K})(300\ \text{K})} = 5.807$ kg/s
$\dot W_{\text{net}} = \dot m\,w_{\text{net}} = (5.807)(427.24) = 2481$ kW

> [!success] Answers, Problem 2
> $\boxed{e = 45.7\ \%,\quad BWR = 39.6\ \%,\quad \dot W_{\text{net}} = 2481\ \text{kW}}$
> For comparison, the cold-air-standard formula gives $1 - 1/10^{0.2857} = 48.2\ \%$; the variable specific heats lower it by about 2.5 points.

### 5.4 Worked Problem 3: the same cycle with real compressor and turbine

> [!info] Compressor and turbine efficiency (gas turbine)
> Compressor: $e_c = \dfrac{h_{2s} - h_1}{h_{2a} - h_1}$ (for constant $c_p$: $\dfrac{T_{2} - T_1}{T_{2}' - T_1}$, with $T_2'$ the actual exit temperature)
> Turbine: $e_t = \dfrac{h_3 - h_{4a}}{h_3 - h_{4s}}$ (for constant $c_p$: $\dfrac{T_3 - T_4'}{T_3 - T_4}$)
>
> Actual compressor work $W_{ca} = W_{ci}/e_c$; actual turbine work $W_{ta} = e_t\,W_{ti}$.
> *(Capote & Mandawe pp. 346 to 347)*

![[2.2-05-capote-actual-brayton-ts.png|300]]
*Actual gas-turbine cycle on the T–s diagram: the compression ends at 2′ and the expansion at 4′, both to the right of the isentropic states. Capote & Mandawe p. 346.*

> [!example] Problem 3
> Reconsider Problem 2, but include in the analysis that the turbine and compressor each have an isentropic efficiency of 80 %. Determine for the modified cycle (a) the thermal efficiency, (b) the back work ratio, (c) the net power developed, kW.
> *(Agulan L5.0 PS, problem 3)*

$w_{C,a} = \dfrac{w_{C,s}}{e_c} = \dfrac{279.68}{0.80} = 349.60$ kJ/kg
$h_{2a} = h_1 + w_{C,a} = 300.19 + 349.60 = 649.79$ kJ/kg (about 640.5 K)

$w_{t,a} = e_t\,w_{t,s} = (0.80)(706.92) = 565.54$ kJ/kg
$h_{4a} = h_3 - w_{t,a} = 1515.42 - 565.54 = 949.88$ kJ/kg (about 915 K)

$q_A = h_3 - h_{2a} = 1515.42 - 649.79 = 865.63$ kJ/kg
$w_{\text{net}} = 565.54 - 349.60 = 215.94$ kJ/kg

**(a)** $e = \dfrac{215.94}{865.63} = 0.2495$
**(b)** $BWR = \dfrac{349.60}{565.54} = 0.6182$
**(c)** $\dot W_{\text{net}} = (5.807)(215.94) = 1254$ kW

> [!success] Answers, Problem 3
> $\boxed{e = 24.9\ \%,\quad BWR = 61.8\ \%,\quad \dot W_{\text{net}} = 1254\ \text{kW}}$

**What the comparison shows.** Two 80 % machines cut the net power in half and the efficiency from 45.7 % to 24.9 %. The reason is the large back work ratio: the net work is a small difference between two large numbers, and a 20 % loss on each of them is a much bigger fraction of the difference. That sensitivity is why gas turbines were impractical until compressors and turbines above about 85 % efficiency became available, and why the gas turbine's efficiency is so dependent on component quality compared with the steam cycle.

---

## 6. Improving the Brayton cycle

> [!tip] Quick fact
> **Intercooling or reheating alone lowers** Brayton thermal efficiency because heat is added at a lower average temperature; they raise efficiency only when paired with **regeneration**.

### 6.1 Regeneration

> [!info] Regeneration (gas turbine)
> The high-pressure air leaving the compressor can be heated by transferring heat from the hot exhaust gases in a **counter-flow heat exchanger** called a **regenerator** (or recuperator). The fuel then only has to heat the air from the regenerator exit temperature to the turbine inlet temperature.
> *(Agulan L5.0, slide 20)*

![[2.2-10-brayton-regenerator-layout.png|480]]
*Gas turbine with regenerator: compressed air (2) is preheated to 5 by the turbine exhaust (4), which leaves at 6. Agulan L5.0, slide 21.*

![[2.2-09-brayton-regeneration-ts.png|320]]
*T–s diagram with regeneration: the heat recovered from the exhaust ($q_{\text{regen}}$, 4 to 6) preheats the air from 2 to 5; 5′ is the limit for an ideal regenerator. Agulan L5.0, slide 20.*

> [!info] Regenerator effectiveness
> The ratio of the heat actually transferred to the air to the maximum possible, which would heat the air to the turbine exhaust temperature.
>
> Formula: $\varepsilon = \dfrac{h_5 - h_2}{h_4 - h_2} \approx \dfrac{T_5 - T_2}{T_4 - T_2}$
> Heat added becomes $q_A = h_3 - h_5$; the compressor and turbine work are unchanged.
>
> With an **ideal** regenerator ($\varepsilon = 1$) and cold-air-standard assumptions:
> $e = 1 - \dfrac{T_1}{T_3}\,r_p^{(k-1)/k}$
>
> Actual regenerator effectiveness rarely exceeds about 75 %.
> *(Capote & Mandawe p. 348)*

**Regeneration only helps when the exhaust is hotter than the compressed air**, $T_4 > T_2$. As the pressure ratio rises, $T_2$ rises and $T_4$ falls; they are equal exactly at $r_{p,\text{opt}}$ of Section 5.2. Above that pressure ratio a "regenerator" would cool the compressed air, so regeneration suits **low-pressure-ratio** cycles. The ideal-regenerator formula shows the same thing: its efficiency falls as $r_p$ rises, the opposite of the simple cycle.

> [!example] Board-type example: regeneration
> Add a regenerator of 80 % effectiveness to the ideal cycle of Section 5.2 ($r_p = 8$, $T_1 = 300$ K, $T_3 = 1300$ K). Find the new efficiency, and the efficiency with an ideal regenerator.

From Section 5.2: $T_2 = 543.4$ K, $T_4 = 717.7$ K, $w_{\text{net}} = 340.6$ kJ/kg.

$T_5 = T_2 + \varepsilon(T_4 - T_2) = 543.4 + (0.80)(717.7 - 543.4) = 682.8$ K
$q_A = c_p(T_3 - T_5) = (1.005)(1300 - 682.8) = 620.3$ kJ/kg
$e = \dfrac{340.6}{620.3} = 0.549$

Ideal regenerator: $e = 1 - \dfrac{300}{1300}(1.8114) = 0.582$

> [!success] Answer
> $\boxed{e = 54.9\ \%\ \ (\varepsilon = 0.80),\qquad e = 58.2\ \%\ \ (\varepsilon = 1)}$, against 44.8 % without regeneration, for the same net work.

### 6.2 Intercooling and reheating

**Intercooling** splits the compression into stages and cools the air between them. Compressor work is $\int v\,dP$, and cooling reduces $v$, so the total compression work falls. **Reheating** splits the expansion and adds heat between turbine stages, raising the turbine work by the same argument in reverse.

For two stages with the air cooled back to the inlet temperature (perfect intercooling), or reheated back to the turbine inlet temperature, the work is minimized (or maximized) when the stage pressure ratios are equal:

$$P_x = \sqrt{P_1 P_2}$$

Both modifications raise the net work and lower the back work ratio. On their own they **lower** efficiency, because intercooling forces more heat to be added in the combustor and reheating adds heat at a lower temperature; the exhaust also leaves hotter. Combined with **regeneration**, which recovers exactly that exhaust heat, they raise efficiency. With many stages of each plus ideal regeneration, the cycle approaches the **Ericsson cycle**.

### 6.3 Ericsson and Stirling cycles

> [!info] Ericsson and Stirling cycles
> **Ericsson cycle:** isothermal compression, constant-pressure regeneration, isothermal expansion, constant-pressure regeneration.
> **Stirling cycle:** isothermal compression, constant-volume regeneration, isothermal expansion, constant-volume regeneration.
>
> With ideal regeneration, all external heat addition happens at $T_H$ and all rejection at $T_L$, so both cycles have the **Carnot efficiency**, $1 - T_L/T_H$. They are totally reversible cycles like Carnot's, but realized with regenerators instead of isentropic legs.

---

## 7. Fuel ignition quality: octane and cetane numbers

> [!info] Octane number
> The **octane number** is the antiknock (ignition-resistance) rating of a spark-ignition fuel: the **percentage by volume of iso-octane** in a mixture of iso-octane (rated 100) and normal heptane (rated 0) that matches the fuel's antiknock quality in a standard test engine.
>
> Higher octane allows a higher compression ratio, and therefore higher Otto-cycle efficiency, without knock.
> *(Capote & Mandawe p. 204)*

> [!info] Cetane number
> The **cetane number** is the ignition-quality rating of a compression-ignition (diesel) fuel: the **percentage by volume of normal cetane** (n-hexadecane, rated 100) in a blend with a slow-igniting reference fuel that matches the fuel's **ignition delay** in a standard test engine.[^cetane]
>
> A high cetane number means a short ignition delay, smooth combustion, and easy cold starting. A diesel fuel needs a **high cetane** number; a gasoline needs a **high octane** number, and the two requirements are opposite: a good diesel fuel ignites readily, a good gasoline resists ignition.
> *(Capote & Mandawe p. 204)*

Fuel properties in general are the subject of [[Fuels and Their Properties]].

> [!tip] Quick fact
> **Opposite requirements:** Spark-ignition fuels need a **high octane** number (resist autoignition; typical $r_k \approx 8\text{–}12$), while diesel fuels need a **high cetane** number (ignite readily with short delay; typical $r_k \approx 14\text{–}22$).

![[2.2-12-octane-cetane-scales.png|520]]
*Octane and cetane rating scales showing the opposing ignition-delay requirements of spark-ignition and compression-ignition fuels.*

---

## 8. Self-checks

> [!question]- 1. The Otto efficiency depends only on the compression ratio. Why can a spark-ignition engine not simply use $r_k = 20$?
> > [!success]- Answer
> > Knock. The fuel-air mixture is compressed together, and at high compression the unburned end gas autoignites ahead of the flame front. Octane rating sets the practical limit, about 8 to 12.

> [!question]- 2. At the same compression ratio, which is more efficient, Otto or Diesel? Why are diesel engines more efficient in practice?
> > [!success]- Answer
> > Otto, since the Diesel factor $B > 1$ for any $r_c > 1$. But a diesel compresses only air, so it has no knock limit and runs compression ratios of 14 to 22, far above what a gasoline engine can use.

> [!question]- 3. What does the cutoff ratio represent physically, and what happens to Diesel efficiency as it grows?
> > [!success]- Answer
> > The fraction of the stroke over which fuel is injected and burned at constant pressure, i.e. the load. Efficiency falls as $r_c$ grows, because more heat is added at the end of the stroke where less expansion remains.

> [!question]- 4. For the same peak pressure and temperature, rank Otto, dual and Diesel by efficiency.
> > [!success]- Answer
> > Diesel > dual > Otto. (For the same compression ratio and heat input the ranking reverses.)

> [!question]- 5. Why is the gas turbine's back work ratio 40 to 60 % while the Rankine cycle's is about 1 %?
> > [!success]- Answer
> > The gas turbine compresses a gas, the Rankine pump a liquid; reversible compression work is $\int v\,dP$, and the gas's specific volume is hundreds of times larger.

> [!question]- 6. Problem 3 shows 80 % machines halving the net power. Why is the Brayton cycle so sensitive to component efficiency?
> > [!success]- Answer
> > Net work is the small difference of two large quantities (turbine and compressor work). A 20 % loss on each is a much larger fraction of that difference.

> [!question]- 7. A designer proposes a regenerator for a gas turbine with pressure ratio 20, $T_1 = 300$ K, $T_3 = 1300$ K. Will it help?
> > [!success]- Answer
> > $T_2 = 300 \times 20^{0.2857} = 706$ K and $T_4 = 1300/20^{0.2857} = 552$ K. The exhaust is colder than the compressed air, so a regenerator would cool the air. It will not help; above $r_{p,\text{opt}} \approx 13$ regeneration is useless.

> [!question]- 8. What is the relative pressure $P_r$ in Table A-17 used for?
> > [!success]- Answer
> > For isentropic processes of air with variable specific heats: $P_{r2}/P_{r1} = P_2/P_1$. Multiply (compression) or divide (expansion) by the pressure ratio and read $h$ at the new $P_r$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Otto cycle (efficiency, temperatures, MEP)**

- **Spot it:** "spark-ignition", "Otto", "constant-volume heat addition", compression ratio $r_k$ or percent clearance $c$.
- **3-Minute Steps:**
  1. Convert $c$ to $r_k$ if given: $r_k = 1 + 1/c$.
  2. Thermal efficiency: $e = 1 - r_k^{1-k}$ (for air $k = 1.4$, $e = 1 - r_k^{-0.4}$).
  3. Isentropic temperature jump: $T_2 = T_1 r_k^{k-1}$ (temperatures in K), then $T_3 = T_2 + q_A/c_v$ and $T_4 = T_3 / r_k^{k-1}$.
  4. Net work and MEP: $w_{\text{net}} = e\,q_A = c_v[(T_3 - T_2) - (T_4 - T_1)]$, $P_m = w_{\text{net}} / (v_1 - v_2)$ with $v_1 = RT_1/P_1$ and $v_2 = v_1/r_k$.
- **Traps and conventions:** $r_k$ is a volume ratio, never a pressure ratio; $q_A$ uses $c_v = 0.718\ \text{kJ/kg}\cdot\text{K}$ (not $c_p$); MEP divides by $V_D = V_1 - V_2$, not $V_1$.
- **Sanity check:** For $r_k = 8$ to $10$ with $k = 1.4$, Otto efficiency lies between $56\ \%$ and $60\ \%$.

**Pattern 2. Diesel cycle (cutoff ratio and efficiency)**

- **Spot it:** "compression-ignition", "Diesel", "constant-pressure heat addition", cutoff ratio $r_c$ or fuel-cutoff percentage of stroke.
- **3-Minute Steps:**
  1. Find $r_c = V_3/V_2$ (if cutoff is $p\ \%$ of stroke, $r_c = 1 + (p/100)(r_k - 1)$).
  2. Efficiency: $e = 1 - \dfrac{1}{r_k^{k-1}}\cdot\dfrac{r_c^k - 1}{k(r_c - 1)}$.
  3. Shortcut temperatures: $T_2 = T_1 r_k^{k-1}$, $T_3 = r_c T_2 = T_2 + q_A/c_p$, $T_4 = T_1 r_c^k$.
  4. Expansion ratio check: $r_e = V_4/V_3 = r_k / r_c$.
- **Traps and conventions:** $q_A$ uses $c_p = 1.005\ \text{kJ/kg}\cdot\text{K}$ while $q_R$ uses $c_v = 0.718\ \text{kJ/kg}\cdot\text{K}$; the numerator exponent in the Diesel factor is $r_c^k$, not $r_c^{k-1}$.
- **Sanity check:** At the same $r_k$, Diesel efficiency is always lower than Otto efficiency because the cutoff factor $(r_c^k - 1)/[k(r_c - 1)] > 1$ for $r_c > 1$.

**Pattern 3. Dual (limited-pressure) cycle**

- **Spot it:** "dual cycle", "mixed cycle", "limited-pressure", both pressure ratio $r_p = P_3/P_2$ and cutoff ratio $r_c = V_4/V_3$ given.
- **3-Minute Steps:**
  1. State temperatures: $T_2 = T_1 r_k^{k-1}$, $T_3 = r_p T_2$, $T_4 = r_c T_3$, $T_5 = T_1 r_p r_c^k$.
  2. Split heat addition: $q_A = c_v(T_3 - T_2) + c_p(T_4 - T_3)$ and $q_R = c_v(T_5 - T_1)$.
  3. Efficiency: $e = 1 - q_R/q_A$, or $1 - \dfrac{1}{r_k^{k-1}}\cdot\dfrac{r_p r_c^k - 1}{(r_p - 1) + r_p k(r_c - 1)}$.
- **Traps and conventions:** Dual cycle has 5 states (state 3 is end of constant-volume heating, state 4 is end of constant-pressure heating, state 5 is exhaust).
- **Sanity check:** At the same $r_k$, dual efficiency always sits between Otto ($r_c = 1$) and Diesel ($r_p = 1$).

**Pattern 4. Ideal and actual Brayton cycle (gas turbine)**

- **Spot it:** "Brayton", "gas turbine", pressure ratio $r_p = P_2/P_1$, compressor and turbine efficiencies $e_c$, $e_t$, back work ratio $BWR$.
- **3-Minute Steps:**
  1. Isentropic temperatures: $T_{2s} = T_1 r_p^{(k-1)/k}$ and $T_{4s} = T_3 / r_p^{(k-1)/k}$ ($k = 1.4 \Rightarrow (k-1)/k = 0.2857$).
  2. Actual temperatures (if $e_c, e_t < 1$): $T_{2a} = T_1 + (T_{2s} - T_1)/e_c$ and $T_{4a} = T_3 - e_t(T_3 - T_{4s})$.
  3. Specific works and heat: $w_c = c_p(T_{2a} - T_1)$, $w_t = c_p(T_3 - T_{4a})$, $q_A = c_p(T_3 - T_{2a})$.
  4. Metrics: $w_{\text{net}} = w_t - w_c$, $BWR = w_c/w_t$, $e = w_{\text{net}}/q_A$, $\dot W_{\text{net}} = \dot m\, w_{\text{net}}$.
- **Traps and conventions:** $r_p$ is a **pressure** ratio, not a volume ratio; $e_c$ puts ideal work on top while $e_t$ puts actual work on top; convert volumetric flow $\dot V_1$ to mass flow via $\dot m = P_1 \dot V_1 / (R T_1)$.
- **Sanity check:** Gas-turbine $BWR$ is typically $35\ \%$ to $65\ \%$, far higher than a Rankine pump's $1\ \%$.

**Pattern 5. Regeneration, intercooling, and variable specific heats**

- **Spot it:** "regenerator" with effectiveness $\varepsilon$, "intercooling" ($P_x$), "maximum net work" ($r_{p,\text{opt}}$), or "variable specific heats" / Table A-17.
- **3-Minute Steps:**
  1. Ideal regenerator ($T_5 = T_4$): $e = 1 - (T_1/T_3)r_p^{(k-1)/k}$; actual regenerator: $T_5 = T_2 + \varepsilon(T_4 - T_2)$ and $q_A = c_p(T_3 - T_5)$.
  2. Check feasibility: regeneration helps only when $T_4 > T_2$.
  3. Optimum pressure ratios: max net work at $r_{p,\text{opt}} = (T_3/T_1)^{k/[2(k-1)]}$; two-stage intercooling at $P_x = \sqrt{P_1 P_2}$.
  4. Variable specific heats: read $h_1, P_{r1}$ at $T_1$; compute $P_{r2} = P_{r1}(P_2/P_1)$ and interpolate $h_{2s}$; read $h_3, P_{r3}$ at $T_3$, compute $P_{r4} = P_{r3}(P_4/P_3)$ and interpolate $h_{4s}$.
- **Traps and conventions:** Intercooling or reheating alone **lowers** thermal efficiency unless paired with regeneration; with Table A-17, never use $T_2/T_1 = r_p^{(k-1)/k}$.
- **Sanity check:** $r_{p,\text{opt}}$ is smaller than the pressure ratio where $T_4 = T_2$; for $T_1 = 300\ \text{K}$, $T_3 = 1300\ \text{K}$, $r_{p,\text{opt}} \approx 13$.

## Appendix A. Formula sheet

**Reciprocating engines**

| Quantity | Relation |
|---|---|
| Compression ratio | $r_k = V_1/V_2 = (V_D + V_c)/V_c$ |
| Percent clearance | $c = V_c/V_D = 1/(r_k - 1)$ |
| Displacement | $V_D = V_1 - V_2 = \tfrac{\pi}{4}D^2L$ per cylinder |
| Mean effective pressure | $P_m = W_{\text{net}}/V_D$ |
| Cutoff, expansion ratios | $r_c = V_3/V_2$, $r_e = V_4/V_3$, $r_k = r_c r_e$ (Diesel) |
| Pressure ratio (dual) | $r_p = P_3/P_2$ |

**Cycle efficiencies (cold air standard)**

| Cycle | $Q_A$ | $Q_R$ | $e$ |
|---|---|---|---|
| Otto | $c_v(T_3 - T_2)$ | $c_v(T_4 - T_1)$ | $1 - 1/r_k^{\,k-1}$ |
| Diesel | $c_p(T_3 - T_2)$ | $c_v(T_4 - T_1)$ | $1 - \dfrac{1}{r_k^{\,k-1}}\cdot\dfrac{r_c^{\,k} - 1}{k(r_c - 1)}$ |
| Dual | $c_v(T_3 - T_2) + c_p(T_4 - T_3)$ | $c_v(T_5 - T_1)$ | $1 - \dfrac{1}{r_k^{\,k-1}}\cdot\dfrac{r_pr_c^{\,k} - 1}{(r_p - 1) + r_pk(r_c - 1)}$ |
| Brayton | $c_p(T_3 - T_2)$ | $c_p(T_4 - T_1)$ | $1 - 1/r_p^{(k-1)/k}$ |
| Brayton, ideal regenerator | $c_p(T_3 - T_4)$ | $c_p(T_2 - T_1)$ | $1 - (T_1/T_3)r_p^{(k-1)/k}$ |
| Ericsson, Stirling (ideal regeneration) | | | $1 - T_L/T_H$ |

**Useful state shortcuts:** Otto $T_2/T_1 = T_3/T_4 = r_k^{\,k-1}$; Diesel $T_4 = T_1r_c^{\,k}$; dual $T_5 = T_1r_pr_c^{\,k}$; Brayton $T_2/T_1 = T_3/T_4 = r_p^{(k-1)/k}$.

**Brayton extras:** $BWR = W_C/W_t$; $r_{p,\text{opt}} = (T_3/T_1)^{k/[2(k-1)]}$; regenerator $\varepsilon = (T_5 - T_2)/(T_4 - T_2)$; two-stage optimum $P_x = \sqrt{P_1P_2}$; variable specific heats $P_{r2}/P_{r1} = P_2/P_1$; component efficiencies $e_c = (h_{2s} - h_1)/(h_{2a} - h_1)$, $e_t = (h_3 - h_{4a})/(h_3 - h_{4s})$.

**Mass flow from volumetric flow:** $\dot m = P(AV)/(RT)$.

## Appendix B. Board traps

1. **Compression ratio is a volume ratio.** The Brayton pressure ratio is a pressure ratio; do not use one for the other. $r_p = r_k^{\,k}$ for an isentropic process.
2. **$c_v$ for constant-volume heat, $c_p$ for constant-pressure heat.** Diesel $Q_A$ uses $c_p$, Diesel $Q_R$ uses $c_v$.
3. **Temperatures in kelvin** in every ratio and in the Carnot comparison.
4. **MEP uses displacement volume**, $V_1 - V_2$, not $V_1$.
5. **The Diesel closed form has $r_c^{\,k}$ in the numerator and $k(r_c - 1)$ in the denominator**; a common slip writes $r_c^{\,k-1}$.
6. **Regeneration is useless above $r_{p,\text{opt}}$**, where $T_4 < T_2$.
7. **Variable specific heats:** use $P_r$ for isentropic processes, not $T_2/T_1 = r_p^{(k-1)/k}$.
8. **Compressor efficiency is ideal over actual; turbine efficiency is actual over ideal.**
9. **High octane for gasoline, high cetane for diesel.** The two ratings run in opposite directions.
10. **Intercooling or reheating alone lowers efficiency;** they pay off only with regeneration.

## Appendix C. Source index

| Source | Content | Where it landed |
|---|---|---|
| Capote & Mandawe p. 201 | IC engine definition; Otto cycle, diagrams, processes, relations | Sections 1, 2 |
| Capote & Mandawe p. 202 | percent clearance, displacement, clearance volume, MEP; Diesel cycle | Sections 1.1, 3 |
| Capote & Mandawe p. 203 | Diesel ratios; dual cycle, diagrams, processes, $Q_A$ | Sections 3, 4 |
| Capote & Mandawe p. 204 | dual cycle relations and ratios; octane and cetane numbers | Sections 4, 7 |
| Capote & Mandawe p. 345 | gas turbine definition; air-standard plant and T–s; isentropic relations | Section 5; definition and capacity figures in [[Gas Turbine Power Plants]] |
| Capote & Mandawe p. 346 | compressor work, heat added, turbine work, net work, cycle efficiency; actual-cycle T–s | Sections 5.1, 5.4 |
| Capote & Mandawe pp. 347 to 348 | actual-cycle performance, combustor efficiency, heat rate, the nine points | compressor and turbine efficiency in Section 5.4; the rest in [[Gas Turbine Power Plants]] |
| Agulan L4.0 slides 7 to 9 | Diesel cycle strokes, P–V and T–s diagrams | Section 3 |
| Agulan L5.0 slides 10 to 11 | Brayton cycle | Section 5 |
| Agulan L5.0 slides 20 to 21 | regeneration | Section 6.1 |
| Agulan L5.0 PS problems 2 and 3 | ideal and actual Brayton cycle | Sections 5.3, 5.4, textbook variant; the course versions of problems 1 to 4 are in [[Gas Turbine Power Plants]] |
| Mallare Deck 1 slides 38 to 39 | Brayton and Diesel cycles on P–v and T–s | Sections 3, 5 |
| Table A-17 | ideal-gas properties of air | Section 5.3 |

---

[^si-fuels]: Capote and Mandawe add that "all spark ignition engines are designed for gasoline fuels." Spark-ignition engines also run on LPG, natural gas (CNG), biogas, producer gas and alcohols; the gas engines of [[Diesel Power Plants]] and the biomass gas engine of [[Introduction to Power Plants]] are spark-ignition engines that burn no gasoline.

[^cetane]: Capote and Mandawe's definition reads "the ignition quality rating of diesel, which when made to act against the engine piston will produce the work of the cycle." The second half of that sentence is the definition of mean effective pressure and does not belong to the cetane number. The cetane scale was originally defined with α-methylnaphthalene as the zero reference; the current standard test uses heptamethylnonane, assigned a cetane number of 15.

[^l5-p2]: In the Lesson 5.0 handout, problem 2 repeats problem 1 word for word, while problem 3 asks to "reconsider sample problem no. 2 ... with the turbine and compressor each having an isentropic efficiency of 80 %" and asks for the thermal efficiency, back work ratio and net power in kW. That wording is a standard textbook pair (Moran and Shapiro, *Fundamentals of Engineering Thermodynamics*, Examples 9.4 and 9.5), whose first part is the ideal Brayton cycle stated here. Problem 2 is worked with those data so that problem 3 has something to reconsider. Mallare's Lesson 5 deck, which carries the same sample problems, settles the intended reading: problem 2 is problem 1 with the variation of specific heat taken into account, and problem 3 adds 80 % machines to it. Those versions are worked in [[Gas Turbine Power Plants]], Worked Examples 2 and 3; the textbook pair is kept here as practice at a higher turbine inlet temperature.
