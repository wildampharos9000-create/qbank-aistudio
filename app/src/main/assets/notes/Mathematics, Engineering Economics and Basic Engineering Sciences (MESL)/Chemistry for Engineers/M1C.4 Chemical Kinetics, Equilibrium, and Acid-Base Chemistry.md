---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Chemistry for Engineers
semester: 1st Year - 1st Semester
topic: "Chemistry"
subtopic:
  - "Reactions & stoichiometry"
  - "Solutions, acids & bases"
board-subject: MESL
status: unread
sources:
  - "Chemistry for Engineers Curriculum Spine (Roadmap Section 10.5)"
tags:
  - Chemistry
  - Chemical-kinetics
  - Chemical-equilibrium
  - Acids-and-bases
  - Buffers
---

# Chemical Kinetics, Equilibrium, and Acid-Base Chemistry

> [!abstract] Overview
> - **Section 1 (Reaction Rates, Rate Laws, and Integrated Kinetics):** Defines average, instantaneous, and stoichiometric rates; determines reaction orders and rate constants via the method of initial rates; and develops zero-, first-, and second-order integrated rate laws with half-life formulas (Worked Examples 1–2).
> - **Section 2 (Collision Theory, Arrhenius Equation, and Catalysis):** Connects concentration, temperature, surface area, and catalysts to collision energy and activation barriers; applies the two-point Arrhenius equation; and covers catalytic converters without equilibrium shift (Worked Example 3).
> - **Section 3 (Chemical Equilibrium and Le Chatelier's Principle):** Establishes dynamic equilibrium, $K_c$ vs. $K_p$ conversions, the reaction quotient $Q$ test, ICE tables, and directional shifts under concentration, pressure, volume, temperature, and inert-gas stresses (Worked Examples 4–5).
> - **Section 4 (Acid-Base Equilibria, $p\text{H}$ Scale, and Buffers):** Contrasts Arrhenius, Brønsted-Lowry, and Lewis definitions plus amphoteric hydroxides; computes weak-acid $p\text{H}$ using the $5\%$ ionization test; applies Henderson-Hasselbalch to buffered additions; and distinguishes equivalence point from endpoint on titration curves (Worked Examples 6–7).
> - **Section 5 (Solubility Equilibria ($K_{sp}$) and Precipitation):** Relates molar solubility $s$ to $K_{sp}$, quantifies common-ion suppression, tests mixtures for precipitation with $Q_{sp}$ after dilution, and introduces selective precipitation (Worked Example 8).
> - **Section 6, Solving Guide, and Appendices:** Includes seven folded self-checks, a 3-minute board solving guide, formula sheet (Appendix A), twelve board traps (Appendix B), and source mapping (Appendix C).

**Sources.** `MESL Roadmap, Section 10.5, pp. 567–568` (curriculum spine for chemical kinetics, equilibrium, acid-base equilibria, buffers, and solubility product), `Capote & Mandawe, p. 498` (acid-base neutralization convention), and standard general chemistry principles for engineers.

**How to read this pack.** Sections 1 and 2 govern how fast a reaction proceeds toward products, while Sections 3, 4, and 5 govern how far the reaction goes once rates balance at equilibrium. Work through the eight Python-verified examples alongside each section, then use the 3-Minute Solving Guide and Appendix A to drill speed and unit discipline.

**Assumed background.** Balancing chemical equations, molarity, limiting reactants, and the ideal gas law sit in [[M1C.2 Chemical Equations, Stoichiometry, Gases, and Solutions]]; enthalpy ($\Delta H$) and Gibbs free energy ($\Delta G$) spontaneity criteria sit in [[M1C.3 Energy, Thermochemistry, and Chemical Thermodynamics]].

---

## 1. Reaction Rates, Rate Laws, and Integrated Kinetics

Thermodynamics ($\Delta G < 0$) tells whether a reaction can proceed spontaneously, but it says nothing about speed. Diamond converting to graphite is thermodynamically spontaneous at room temperature, yet the reaction rate is zero over human timescales because a high energy barrier blocks the path. **Chemical kinetics** measures reaction speeds and uncovers the molecular steps by which reactants become products *(MESL Roadmap, Section 10.5, p. 567)*.

> [!info] Reaction rate
> **Reaction rate** ($r$) is the change in molar concentration of a reactant or product per unit time, normalized by its stoichiometric coefficient so that every species yields the same positive rate.
>
> Formula: $r = -\frac{1}{a}\frac{d[A]}{dt} = -\frac{1}{b}\frac{d[B]}{dt} = +\frac{1}{c}\frac{d[C]}{dt} = +\frac{1}{d}\frac{d[D]}{dt}$
>
> Units: $\text{mol}/(\text{L}\cdot\text{s}) = \text{M}\cdot\text{s}^{-1}$ (or $\text{M}\cdot\text{min}^{-1}$, $\text{M}\cdot\text{h}^{-1}$)
>
> *(MESL Roadmap, Section 10.5, p. 567)*

For the general balanced reaction $aA + bB \to cC + dD$, reactants disappear (negative derivative) and products appear (positive derivative). Dividing each derivative by its stoichiometric coefficient prevents confusion when two species change concentration at different speeds: in $2\text{NO} + \text{O}_2 \to 2\text{NO}_2$, $\text{NO}$ disappears twice as fast as $\text{O}_2$, so $-\frac{1}{2}\frac{d[\text{NO}]}{dt} = -\frac{d[\text{O}_2]}{dt} = +\frac{1}{2}\frac{d[\text{NO}_2]}{dt}$.

An **average rate** $\Delta[C]/\Delta t$ spans a finite time interval $(t_1, t_2)$, whereas the **instantaneous rate** $d[C]/dt$ is the tangent slope at a single instant $t$. Because reactant concentrations fall as the reaction proceeds, the instantaneous rate normally decreases with time, making the **initial rate** at $t = 0$ (where concentrations are known exactly before products accumulate) the standard measurement in kinetic experiments.

> [!tip] Quick fact
> **Rate vs. Stoichiometric Coefficients:** Reaction orders ($m, n$) in a differential rate law come from **experiment**, never from the balanced equation's stoichiometric coefficients ($a, b$), unless the step is explicitly stated to be an elementary reaction.

### 1.1 Differential rate laws and the method of initial rates

For a reaction whose rate depends on reactants $A$ and $B$, the **differential rate law** has the power-law form:

$$r = k[A]^m[B]^n$$

where $k$ is the temperature-dependent **rate constant**, $m$ is the **reaction order** with respect to $A$, $n$ is the reaction order with respect to $B$, and $m + n$ is the **overall reaction order**. Orders are usually small integers ($0, 1, 2$) though fractional and negative orders occur in complex mechanisms.

Because $r$ has units of $\text{M}\cdot\text{s}^{-1}$ and each concentration has units of $\text{M}$, the units of $k$ depend on the overall order $N = m + n$:

$$\text{Units of } k = \text{M}^{1-N}\cdot\text{s}^{-1} = \text{L}^{N-1}\cdot\text{mol}^{1-N}\cdot\text{s}^{-1}$$

To find $m$ and $n$ from experimental initial-rate tables, compare two trials in which only one reactant changes concentration. Taking the ratio of rates cancels $k$ and all constant concentrations:

$$\frac{r_2}{r_1} = \left(\frac{[A]_2}{[A]_1}\right)^m \implies m = \frac{\ln(r_2/r_1)}{\ln([A]_2/[A]_1)}$$

> [!example] Worked Example 1. Method of Initial Rates ($2\text{NO} + \text{O}_2 \to 2\text{NO}_2$)
> *(Board-format kinetics example aligned to MESL Roadmap, Section 10.5, p. 567)*
>
> Nitric oxide reacts with oxygen in exhaust streams according to $2\text{NO}(g) + \text{O}_2(g) \to 2\text{NO}_2(g)$. Three initial-rate experiments at $25\ ^\circ\text{C}$ give:
>
> | Run | $[\text{NO}]_0$ ($\text{M}$) | $[\text{O}_2]_0$ ($\text{M}$) | Initial Rate $r_0$ ($\text{M}\cdot\text{s}^{-1}$) |
> |---|---|---|---|
> | 1 | $0.010$ | $0.010$ | $0.00710$ |
> | 2 | $0.020$ | $0.010$ | $0.02840$ |
> | 3 | $0.010$ | $0.030$ | $0.02130$ |
>
> Determine (a) the rate law and overall order, (b) the rate constant $k$ with units, and (c) the initial rate of reaction and rate of $\text{NO}_2$ formation when $[\text{NO}] = 0.025\text{ M}$ and $[\text{O}_2] = 0.020\text{ M}$.
>
> **Basis:** Rate law form $r = k[\text{NO}]^m[\text{O}_2]^n$ at constant temperature ($25\ ^\circ\text{C}$).
>
> **Step 1. Find order $m$ with respect to $\text{NO}$ (compare Runs 1 and 2, constant $[\text{O}_2]_0 = 0.010\text{ M}$).**
> $$\frac{r_2}{r_1} = \left(\frac{[\text{NO}]_2}{[\text{NO}]_1}\right)^m$$
> $$\frac{0.02840\text{ M}\cdot\text{s}^{-1}}{0.00710\text{ M}\cdot\text{s}^{-1}} = \left(\frac{0.020\text{ M}}{0.010\text{ M}}\right)^m \implies 4.00 = 2.00^m \implies m = 2$$
>
> **Step 2. Find order $n$ with respect to $\text{O}_2$ (compare Runs 1 and 3, constant $[\text{NO}]_0 = 0.010\text{ M}$).**
> $$\frac{r_3}{r_1} = \left(\frac{[\text{O}_2]_3}{[\text{O}_2]_1}\right)^n$$
> $$\frac{0.02130\text{ M}\cdot\text{s}^{-1}}{0.00710\text{ M}\cdot\text{s}^{-1}} = \left(\frac{0.030\text{ M}}{0.010\text{ M}}\right)^n \implies 3.00 = 3.00^n \implies n = 1$$
> Overall order $= m + n = 2 + 1 = 3$ (third-order overall).
>
> **Step 3. Solve for the rate constant $k$ using Run 1.**
> $$k = \frac{r_1}{[\text{NO}]_1^2[\text{O}_2]_1}$$
> $$k = \frac{0.00710\text{ M}\cdot\text{s}^{-1}}{(0.010\text{ M})^2(0.010\text{ M})} = \frac{0.00710\text{ M}\cdot\text{s}^{-1}}{1.0 \times 10^{-6}\text{ M}^3} = 7.10 \times 10^3\text{ M}^{-2}\cdot\text{s}^{-1}$$
>
> **Step 4. Predict the reaction rate and $\text{NO}_2$ formation rate at $[\text{NO}] = 0.025\text{ M}$, $[\text{O}_2] = 0.020\text{ M}$.**
> $$r = (7.10 \times 10^3\text{ M}^{-2}\cdot\text{s}^{-1})(0.025\text{ M})^2(0.020\text{ M}) = 0.08875\text{ M}\cdot\text{s}^{-1}$$
> From stoichiometry, $r = +\frac{1}{2}\frac{d[\text{NO}_2]}{dt}$:
> $$\frac{d[\text{NO}_2]}{dt} = 2r = 2(0.08875\text{ M}\cdot\text{s}^{-1}) = 0.1775\text{ M}\cdot\text{s}^{-1}$$
>
> > [!success] Answer
> > (a) $r = k[\text{NO}]^2[\text{O}_2]$, overall order $= 3$; (b) $k = 7.10 \times 10^3\text{ M}^{-2}\cdot\text{s}^{-1}$; (c) $r = 0.0888\text{ M}\cdot\text{s}^{-1}$ and $d[\text{NO}_2]/dt = 0.178\text{ M}\cdot\text{s}^{-1}$.

### 1.2 Integrated rate laws and half-life

Integrating the differential rate law $-d[A]/dt = k[A]^n$ gives $[A]$ directly as a function of time $t$, which is how reaction times and reactor residence times are calculated.

![[chem-4-01-integrated-rate-laws.png|520]]
*Concentration decay curves (top) and linear diagnostic plots (bottom) for zero-, first-, and second-order reactions. Computed from integrated rate laws with $[A]_0 = 1.0\text{ M}$.*

| Order | Differential Law | Integrated Rate Law | Linear Plot (Slope) | Half-Life $t_{1/2}$ | Units of $k$ |
|---|---|---|---|---|---|
| **Zero ($n=0$)** | $r = k$ | $[A] = [A]_0 - kt$ | $[A]$ vs. $t$ ($-k$) | $\dfrac{[A]_0}{2k}$ | $\text{M}\cdot\text{s}^{-1}$ |
| **First ($n=1$)** | $r = k[A]$ | $\ln\!\left(\dfrac{[A]_0}{[A]}\right) = kt$, or $[A] = [A]_0 e^{-kt}$ | $\ln[A]$ vs. $t$ ($-k$) | $\dfrac{\ln 2}{k} \approx \dfrac{0.693}{k}$ | $\text{s}^{-1}$ |
| **Second ($n=2$)** | $r = k[A]^2$ | $\dfrac{1}{[A]} - \dfrac{1}{[A]_0} = kt$ | $\dfrac{1}{[A]}$ vs. $t$ ($+k$) | $\dfrac{1}{k[A]_0}$ | $\text{M}^{-1}\cdot\text{s}^{-1}$ |

> [!info] Half-life ($t_{1/2}$)
> **Half-life** is the time required for the concentration of a reactant to drop to one-half of its initial value ($[A] = [A]_0/2$).
>
> Only a **first-order** reaction has a constant half-life independent of $[A]_0$; radioactive decay follows exact first-order kinetics. In zero-order kinetics each successive half-life halves, whereas in second-order kinetics each successive half-life doubles.
>
> *(MESL Roadmap, Section 10.5, p. 567)*

> [!tip] Quick fact
> **Linear Diagnostic Check:** If experimental data plotted as $\ln[A]$ vs. $t$ form a straight line, the reaction is first order; if $1/[A]$ vs. $t$ is linear (with positive slope $+k$), it is second order; if $[A]$ vs. $t$ is linear, it is zero order.

> [!example] Worked Example 2. First-Order and Second-Order Integrated Kinetics
> *(Board-format kinetics example aligned to MESL Roadmap, Section 10.5, p. 567)*
>
> **(A) First-Order Decomposition:** Dinitrogen pentoxide ($\text{N}_2\text{O}_5$) decomposes by first-order kinetics with $k = 4.80 \times 10^{-4}\text{ s}^{-1}$ at $45\ ^\circ\text{C}$. Starting from $[\text{N}_2\text{O}_5]_0 = 0.400\text{ M}$, find (1) $t_{1/2}$, (2) $[\text{N}_2\text{O}_5]$ after $30.0\text{ min}$, and (3) the time required for $75\%$ decomposition.
>
> **(B) Second-Order Decomposition:** Nitrogen dioxide decomposes via $2\text{NO}_2(g) \to 2\text{NO}(g) + \text{O}_2(g)$ by second-order kinetics with $k = 0.540\text{ M}^{-1}\cdot\text{s}^{-1}$ at $300\ ^\circ\text{C}$. Starting from $[\text{NO}_2]_0 = 0.0200\text{ M}$, find (1) the first half-life, (2) $[\text{NO}_2]$ after $120\text{ s}$, and (3) the second half-life (from $0.0100\text{ M}$ to $0.0050\text{ M}$).
>
> **Basis:** Integrated rate laws at constant temperature. Convert minutes to seconds to match $k$.
>
> **Part A, Step 1. First-order half-life.**
> $$t_{1/2} = \frac{\ln 2}{k} = \frac{0.69315}{4.80 \times 10^{-4}\text{ s}^{-1}} = 1444.1\text{ s} \approx 24.1\text{ min}$$
>
> **Part A, Step 2. Concentration at $t = 30.0\text{ min} = 1800\text{ s}$.**
> $$[\text{N}_2\text{O}_5] = [\text{N}_2\text{O}_5]_0 e^{-kt} = (0.400\text{ M}) \exp\!\left[-(4.80 \times 10^{-4}\text{ s}^{-1})(1800\text{ s})\right]$$
> $$[\text{N}_2\text{O}_5] = (0.400\text{ M}) e^{-0.864} = (0.400\text{ M})(0.42147) = 0.1686\text{ M}$$
>
> **Part A, Step 3. Time for $75\%$ decomposition ($25\%$ remaining: $[A] = 0.25[A]_0$).**
> $$t = \frac{\ln([A]_0/[A])}{k} = \frac{\ln(1/0.25)}{4.80 \times 10^{-4}\text{ s}^{-1}} = \frac{1.38629}{4.80 \times 10^{-4}\text{ s}^{-1}} = 2888.1\text{ s} \approx 48.1\text{ min}$$
> (Sanity check: $75\%$ decomposed equals two half-lives, $2 \times 1444.1\text{ s} = 2888.2\text{ s}$.)
>
> **Part B, Step 1. Second-order initial half-life.**
> $$t_{1/2,1} = \frac{1}{k[\text{NO}_2]_0} = \frac{1}{(0.540\text{ M}^{-1}\cdot\text{s}^{-1})(0.0200\text{ M})} = 92.59\text{ s}$$
>
> **Part B, Step 2. Concentration at $t = 120\text{ s}$.**
> $$\frac{1}{[\text{NO}_2]} = \frac{1}{[\text{NO}_2]_0} + kt = \frac{1}{0.0200\text{ M}} + (0.540\text{ M}^{-1}\cdot\text{s}^{-1})(120\text{ s})$$
> $$\frac{1}{[\text{NO}_2]} = 50.0\text{ M}^{-1} + 64.8\text{ M}^{-1} = 114.8\text{ M}^{-1} \implies [\text{NO}_2] = \frac{1}{114.8\text{ M}^{-1}} = 0.00871\text{ M}$$
>
> **Part B, Step 3. Second half-life (starting from $[\text{NO}_2] = 0.0100\text{ M}$).**
> $$t_{1/2,2} = \frac{1}{(0.540\text{ M}^{-1}\cdot\text{s}^{-1})(0.0100\text{ M})} = 185.19\text{ s}$$
>
> > [!success] Answer
> > **Part A:** $t_{1/2} = 1444\text{ s}$ ($24.1\text{ min}$); $[\text{N}_2\text{O}_5]_{30\text{ min}} = 0.169\text{ M}$; $t_{75\%} = 2888\text{ s}$ ($48.1\text{ min}$).
> > **Part B:** $t_{1/2,1} = 92.6\text{ s}$; $[\text{NO}_2]_{120\text{ s}} = 0.00871\text{ M}$; $t_{1/2,2} = 185.2\text{ s}$ (doubles as concentration halves).

---

## 2. Collision Theory, Arrhenius Equation, and Catalysis

For a bimolecular reaction to occur, reactant molecules must collide with (1) sufficient kinetic energy to break existing bonds and (2) proper spatial orientation. **Collision Theory** models the rate constant as the product of a collision frequency factor, a steric orientation factor, and the Boltzmann fraction of collisions possessing at least the minimum threshold energy *(MESL Roadmap, Section 10.5, p. 567)*.

> [!info] Activation energy ($E_a$)
> **Activation energy** ($E_a$) is the minimum kinetic energy that colliding reactant molecules must possess to pass through the transition state (activated complex) and form products.
>
> Units: $\text{J/mol}$ or $\text{kJ/mol}$ ($E_a > 0$ for virtually all elementary reactions)
>
> *(MESL Roadmap, Section 10.5, p. 567)*

![[chem-4-02-arrhenius-energy-profile.png|520]]
*Left: potential energy diagram showing a catalyst lowering $E_a$ without altering $\Delta H$. Right: Maxwell-Boltzmann kinetic energy distribution showing that higher temperature $T_2$ sharply increases the fraction of collisions exceeding $E_a$.*

### 2.1 Factors affecting reaction rate

Four physical variables alter reaction rates across engineering systems:

1. **Concentration of reactants:** Higher molarity increases the number of molecules per unit volume and raises collision frequency ($r \propto [A]^m[B]^n$).
2. **Temperature ($T$):** Raising $T$ increases average molecular speed (more frequent collisions, proportional to $\sqrt{T}$) and exponentially increases the fraction of molecules whose energy exceeds $E_a$ ($e^{-E_a/(RT)}$). Across typical activation energies ($40$–$100\text{ kJ/mol}$), the exponential Boltzmann factor produces almost all of the rate increase, while the collision-frequency rise contributes a few percent.
3. **Surface area (heterogeneous reactions):** Grinding a solid fuel, catalyst, or reactant into fine particles exposes more interfacial area to the fluid phase and increases collision rate per unit mass.
4. **Catalyst:** Provides an alternate reaction pathway with a lower activation energy $E_{a,\text{cat}} < E_a$.

> [!note] Philippine board MCQ convention on temperature and pressure
> Two standard board multiple-choice items warrant explicit distinction from rigorous physical chemistry:
>
> 1. **Pressure as an excluded factor:** In general chemistry MCQs asking *"All of the following affect reaction rate EXCEPT..."*, the keyed answer is **pressure**, because pressure has negligible effect on solids and liquids and does not alter the rate constant $k$. For **gas-phase** reactions ($n > 0$), raising pressure increases rate indirectly by compressing the gas and raising molar concentration ($C_i = P_i/(RT)$).
> 2. **Temperature mechanism phrasing:** Rigorous kinetics attributes the steep temperature acceleration primarily to the **larger fraction of molecules with energy $\ge E_a$**. However, standard MESL reviewer MCQs often key **"the molecules collide more frequently"** when no choice mentions activation energy.[^temp-rate]

### 2.2 The Arrhenius equation

Svante Arrhenius quantified the exponential temperature dependence of the rate constant $k$:

$$k = A e^{-E_a/(RT)}$$

where $A$ is the **pre-exponential (frequency) factor** (same units as $k$, capturing collision frequency and steric orientation), $E_a$ is the activation energy in $\text{J/mol}$, $R = 8.314\text{ J/(mol}\cdot\text{K)}$ is the universal gas constant, and $T$ is absolute temperature in $\text{K}$.

Taking the natural logarithm yields the linear plot form ($\ln k$ vs. $1/T$, slope $= -E_a/R$):

$$\ln k = \ln A - \frac{E_a}{R}\left(\frac{1}{T}\right)$$

Subtracting the equation at $T_1$ from $T_2$ eliminates $A$ to produce the **two-point Arrhenius equation**:

$$\ln\!\left(\frac{k_2}{k_1}\right) = \frac{E_a}{R}\left(\frac{1}{T_1} - \frac{1}{T_2}\right) = \frac{E_a}{R}\left(\frac{T_2 - T_1}{T_1 T_2}\right)$$

> [!warning] Sign and unit check for Arrhenius calculations
> 1. Always convert $T$ to **Kelvin** ($T(\text{K}) = t(^\circ\text{C}) + 273.15$).
> 2. If $R = 8.314\text{ J/(mol}\cdot\text{K)}$, $E_a$ comes out in **$\text{J/mol}$**; divide by $1000$ for $\text{kJ/mol}$.
> 3. Notice the order of terms: $\ln(k_2/k_1)$ pairs with $(1/T_1 - 1/T_2)$, **not** $(1/T_2 - 1/T_1)$. When $T_2 > T_1$, both sides are positive, so $k_2 > k_1$.

> [!example] Worked Example 3. Two-Point Arrhenius Equation ($E_a$, $A$, and $k_3$)
> *(Board-format kinetics example aligned to MESL Roadmap, Section 10.5, p. 567)*
>
> A chemical reaction has a first-order rate constant $k_1 = 2.50 \times 10^{-3}\text{ s}^{-1}$ at $25\ ^\circ\text{C}$ and $k_2 = 3.20 \times 10^{-2}\text{ s}^{-1}$ at $55\ ^\circ\text{C}$. Calculate (a) the activation energy $E_a$ in $\text{kJ/mol}$, (b) the frequency factor $A$, and (c) the rate constant $k_3$ at $75\ ^\circ\text{C}$.
>
> **Basis:** Arrhenius equation with $R = 8.314\text{ J/(mol}\cdot\text{K)}$; $A$ and $E_a$ treated as constant over $25\text{–}75\ ^\circ\text{C}$.
>
> **Step 1. Convert all temperatures to Kelvin.**
> $$T_1 = 25 + 273.15 = 298.15\text{ K}$$
> $$T_2 = 55 + 273.15 = 328.15\text{ K}$$
> $$T_3 = 75 + 273.15 = 348.15\text{ K}$$
>
> **Step 2. Compute $E_a$ from the two-point Arrhenius equation.**
> $$\ln\!\left(\frac{k_2}{k_1}\right) = \frac{E_a}{R}\left(\frac{1}{T_1} - \frac{1}{T_2}\right)$$
> $$\ln\!\left(\frac{3.20 \times 10^{-2}\text{ s}^{-1}}{2.50 \times 10^{-3}\text{ s}^{-1}}\right) = \frac{E_a}{8.314\text{ J/(mol}\cdot\text{K)}}\left(\frac{1}{298.15\text{ K}} - \frac{1}{328.15\text{ K}}\right)$$
> $$2.54945 = \frac{E_a}{8.314\text{ J/(mol}\cdot\text{K)}}(3.0663 \times 10^{-4}\text{ K}^{-1})$$
> $$E_a = \frac{2.54945 \times 8.314\text{ J/mol}}{3.0663 \times 10^{-4}} = 69{,}126\text{ J/mol} = 69.13\text{ kJ/mol}$$
>
> **Step 3. Compute the frequency factor $A$ from $T_1$.**
> $$A = k_1 e^{+E_a/(RT_1)} = (2.50 \times 10^{-3}\text{ s}^{-1}) \exp\!\left(\frac{69{,}126\text{ J/mol}}{8.314\text{ J/(mol}\cdot\text{K)} \times 298.15\text{ K}}\right)$$
> $$A = (2.50 \times 10^{-3}\text{ s}^{-1}) e^{27.887} = 3.23 \times 10^9\text{ s}^{-1}$$
>
> **Step 4. Predict $k_3$ at $T_3 = 348.15\text{ K}$.**
> $$\ln\!\left(\frac{k_3}{k_1}\right) = \frac{69{,}126\text{ J/mol}}{8.314\text{ J/(mol}\cdot\text{K)}}\left(\frac{1}{298.15\text{ K}} - \frac{1}{348.15\text{ K}}\right) = 4.00496$$
> $$k_3 = (2.50 \times 10^{-3}\text{ s}^{-1}) e^{4.00496} = 0.1372\text{ s}^{-1}$$
>
> > [!success] Answer
> > (a) $E_a = 69.1\text{ kJ/mol}$; (b) $A = 3.23 \times 10^9\text{ s}^{-1}$; (c) $k_3 = 0.137\text{ s}^{-1}$.

### 2.3 Catalysis and catalytic converters

A **catalyst** speeds up a chemical reaction by providing an alternative mechanistic pathway with a lower activation energy $E_{a,\text{cat}}$, without being permanently consumed in the net stoichiometry *(MESL Roadmap, Section 10.5, p. 567)*.

In **homogeneous catalysis**, the catalyst resides in the same phase as the reactants (for example, $\text{H}^+$ ion catalyzing ester hydrolysis in aqueous solution). In **heterogeneous catalysis**, the catalyst is in a different phase, usually a solid surface in contact with gas or liquid reactants where molecules adsorb onto active sites, react, and desorb. **Automotive catalytic converters** use three-way heterogeneous monoliths coated with platinum, palladium, and rhodium to oxidize $\text{CO}$ to $\text{CO}_2$, oxidize unburned hydrocarbons to $\text{CO}_2 + \text{H}_2\text{O}$, and reduce $\text{NO}_x$ to $\text{N}_2$.

> [!tip] Quick fact
> **Catalyst Invariance Rule:** A catalyst lowers $E_a$ equally for both the forward and reverse directions. It accelerates the approach to equilibrium, but it **never changes** $\Delta H$, $\Delta G$, or the equilibrium constant $K$.

---

## 3. Chemical Equilibrium and Le Chatelier's Principle

Reversible reactions proceed in both directions simultaneously. At the start, only reactants are present, so the forward rate $r_f$ is large and the reverse rate $r_r$ is zero. As products build up, $r_f$ slows and $r_r$ accelerates until $r_f = r_r > 0$. Beyond that point, macroscopic concentrations stay constant even though forward and reverse reactions continue at equal rates; this condition is **dynamic equilibrium** *(MESL Roadmap, Section 10.5, p. 568)*.

> [!info] Equilibrium constants ($K_c$ and $K_p$)
> For the reversible gas-phase or solution reaction $aA + bB \rightleftharpoons cC + dD$, the **law of mass action** defines the equilibrium constant at fixed temperature:
>
> $$K_c = \frac{[C]^c[D]^d}{[A]^a[B]^b} \qquad K_p = \frac{P_C^c P_D^d}{P_A^a P_B^b}$$
>
> Pure solids and pure liquids have constant molar density (activity $= 1$) and are **omitted** from $K_c$, $K_p$, and $Q$.
>
> *(MESL Roadmap, Section 10.5, p. 568)*

![[chem-4-03-equilibrium-q-vs-k.png|520]]
*Left: concentration profiles approaching dynamic equilibrium where $r_f = r_r$. Right: comparing the reaction quotient $Q$ to $K$ determines the net reaction direction.*

### 3.1 Relating $K_p$ and $K_c$

Using the ideal gas relation $P_i = C_i RT$ for each gaseous species gives the exact conversion between $K_p$ (partial pressures in $\text{atm}$ or $\text{bar}$) and $K_c$ (molarities in $\text{mol/L}$):

$$K_p = K_c (RT)^{\Delta n_{\text{gas}}}$$

where $\Delta n_{\text{gas}} = (\text{sum of gaseous product coefficients}) - (\text{sum of gaseous reactant coefficients})$, $T$ is in Kelvin, and $R = 0.08206\text{ L}\cdot\text{atm/(mol}\cdot\text{K)}$ when $K_p$ is defined with atmospheres ($R = 0.08314\text{ L}\cdot\text{bar/(mol}\cdot\text{K)}$ when $K_p$ uses $\text{bar}$). Whenever $\Delta n_{\text{gas}} = 0$, $K_p = K_c$ numerically.

Also remember the algebraic rules for manipulating $K$:
- Reversing a reaction inverts $K$: $K_{\text{rev}} = 1/K_{\text{fwd}}$.
- Multiplying a balanced equation by a factor $n$ raises $K$ to the $n$-th power: $K' = K^n$.
- Adding two reactions multiplies their equilibrium constants: $K_{\text{net}} = K_1 K_2$.
- Thermodynamic link (from Pack 3): $\Delta G^\circ = -RT\ln K$, so $K \gg 1$ corresponds to product-favored reactions ($\Delta G^\circ < 0$) and $K \ll 1$ to reactant-favored reactions ($\Delta G^\circ > 0$).

### 3.2 Reaction quotient ($Q$) and ICE tables

The **reaction quotient** $Q$ has the exact same algebraic ratio as $K$, evaluated at *any* instant rather than strictly at equilibrium: $Q < K$ indicates too few products and drives the net reaction **right** ($\to$); $Q = K$ corresponds to **equilibrium** ($\Delta G = 0$) with no net shift; and $Q > K$ indicates excess products and drives the net reaction **left** ($\leftarrow$).

To calculate equilibrium concentrations from initial concentrations, build an **ICE table** (Initial, Change, Equilibrium), use $Q$ vs. $K$ to assign the sign of the extent $x$, substitute the Equilibrium row into the $K$ expression, and solve for $x$.

> [!example] Worked Example 4. ICE Table for $K_c$ and Conversion to $K_p$
> *(Board-format equilibrium example aligned to MESL Roadmap, Section 10.5, p. 568)*
>
> A $2.00\text{ L}$ rigid vessel is charged with $0.500\text{ mol}$ of $\text{N}_2\text{O}_4(g)$ at $100\ ^\circ\text{C}$ ($373.15\text{ K}$), where the dissociation equilibrium $\text{N}_2\text{O}_4(g) \rightleftharpoons 2\text{NO}_2(g)$ has $K_c = 0.212$. Find (a) the equilibrium concentrations of $\text{N}_2\text{O}_4$ and $\text{NO}_2$, and (b) $K_p$ (in $\text{atm}$) at $100\ ^\circ\text{C}$.
>
> **Basis:** Ideal gas mixture at constant volume ($V = 2.00\text{ L}$) and temperature ($T = 373.15\text{ K}$); $R = 0.08206\text{ L}\cdot\text{atm/(mol}\cdot\text{K)}$.
>
> **Step 1. Compute initial concentration and set up the ICE table.**
> $$[\text{N}_2\text{O}_4]_0 = \frac{0.500\text{ mol}}{2.00\text{ L}} = 0.250\text{ M}, \qquad [\text{NO}_2]_0 = 0\text{ M}$$
> Since $[\text{NO}_2]_0 = 0$, $Q_c = 0 < K_c$, so the reaction shifts right ($+2x$ for $\text{NO}_2$, $-x$ for $\text{N}_2\text{O}_4$):
>
> | Stage | $[\text{N}_2\text{O}_4]$ ($\text{M}$) | $[\text{NO}_2]$ ($\text{M}$) |
> |---|---|---|
> | **I**nitial | $0.250$ | $0$ |
> | **C**hange | $-x$ | $+2x$ |
> | **E**quilibrium | $0.250 - x$ | $2x$ |
>
> **Step 2. Substitute into $K_c$ and solve the quadratic equation.**
> $$K_c = \frac{[\text{NO}_2]^2}{[\text{N}_2\text{O}_4]} \implies 0.212 = \frac{(2x)^2}{0.250 - x}$$
> $$4x^2 + 0.212x - 0.0530 = 0$$
> $$x = \frac{-0.212 + \sqrt{(0.212)^2 - 4(4)(-0.0530)}}{2(4)} = \frac{-0.212 + \sqrt{0.892944}}{8} = 0.09162\text{ M}$$
> (The negative root $x = -0.1446\text{ M}$ gives negative $[\text{NO}_2]$ and is discarded.)
>
> **Step 3. Evaluate equilibrium concentrations and verify $K_c$.**
> $$[\text{N}_2\text{O}_4]_{\text{eq}} = 0.250 - 0.09162 = 0.1584\text{ M}$$
> $$[\text{NO}_2]_{\text{eq}} = 2(0.09162) = 0.1832\text{ M}$$
> Check: $(0.18324)^2 / 0.15838 = 0.2120$, which matches $K_c$.
>
> **Step 4. Convert $K_c$ to $K_p$ ($\Delta n_{\text{gas}} = 2 - 1 = +1$).**
> $$K_p = K_c(RT)^{\Delta n_{\text{gas}}} = (0.212)\left[\left(0.08206\text{ L}\cdot\text{atm/(mol}\cdot\text{K)}\right)(373.15\text{ K})\right]^{1}$$
> $$K_p = (0.212)(30.621) = 6.49\text{ atm}$$
>
> > [!success] Answer
> > (a) $[\text{N}_2\text{O}_4]_{\text{eq}} = 0.158\text{ M}$, $[\text{NO}_2]_{\text{eq}} = 0.183\text{ M}$; (b) $K_p = 6.49\text{ atm}$.

### 3.3 Le Chatelier's principle

> [!info] Le Chatelier's Principle
> When a system at chemical equilibrium is subjected to a change in concentration, pressure/volume, or temperature, the equilibrium shifts in the direction that partially counteracts the imposed stress *(MESL Roadmap, Section 10.5, p. 568)*.

| Stress Imposed | Effect on $Q$ or $K$ | Shift Direction | Does $K$ Change? |
|---|---|---|---|
| **Add reactant** (or remove product) | $Q$ drops ($Q < K$) | Shifts **right** (toward products) | No |
| **Add product** (or remove reactant) | $Q$ rises ($Q > K$) | Shifts **left** (toward reactants) | No |
| **Add/remove pure solid or liquid** | No change in $Q$ or $K$ | **No shift** | No |
| **Decrease volume / increase $P$** (gas) | Partial pressures rise | Shifts toward **fewer moles of gas** | No |
| **Increase volume / decrease $P$** (gas) | Partial pressures fall | Shifts toward **more moles of gas** | No |
| **Add inert gas at constant $V$** | Reactant/product $P_i$ unchanged | **No shift** | No |
| **Add inert gas at constant $P_{\text{total}}$** | Volume expands, $P_i$ falls | Shifts toward **more moles of gas** | No |
| **Increase temperature $T$** | $K$ increases if $\Delta H > 0$; decreases if $\Delta H < 0$ | Shifts in the **endothermic** direction | **Yes** |
| **Add catalyst** | Both $r_f$ and $r_r$ rise equally | **No shift** (reaches eq. faster) | No |

> [!tip] Quick fact
> **Only Temperature Changes $K$:** Concentration, pressure, volume, and inert-gas stresses shift equilibrium by moving $Q$ away from $K$, while $K$ itself remains constant. Temperature is the **only** variable in the table that changes the numerical value of $K$.

Note also a Philippine board MCQ exclusion item: when asked which factor Le Chatelier's principle does *not* use to predict equilibrium shifts among concentration, pressure, temperature, and **specific volume**, the excluded factor is specific volume *(MESL Roadmap, Section 10.5, p. 568)*.

> [!example] Worked Example 5. Le Chatelier Multi-Stress Analysis (Haber-Bosch Process)
> *(Board-format equilibrium example aligned to MESL Roadmap, Section 10.5, p. 568)*
>
> Ammonia is synthesized industrially via $\text{N}_2(g) + 3\text{H}_2(g) \rightleftharpoons 2\text{NH}_3(g)$, with $\Delta H^\circ = -92.4\text{ kJ/mol}$.
> (a) Predict the equilibrium shift and effect on $K$ for six stresses: (1) adding $\text{N}_2$, (2) condensing out $\text{NH}_3$, (3) halving reactor volume, (4) raising temperature, (5) injecting argon at constant volume vs. constant total pressure, and (6) adding an iron catalyst.
> (b) If an equilibrium mixture has $[\text{N}_2] = 0.50\text{ M}$, $[\text{H}_2] = 1.00\text{ M}$, and $[\text{NH}_3] = 0.80\text{ M}$, compute $K_c$ and show quantitatively via $Q_c$ what happens immediately when extra $\text{N}_2$ raises $[\text{N}_2]$ to $1.00\text{ M}$.
>
> **Basis:** Gas-phase reaction with $\Delta n_{\text{gas}} = 2 - (1 + 3) = -2$ and $\Delta H^\circ < 0$ (exothermic forward, endothermic reverse).
>
> **Step 1. Evaluate the six stresses (Part a).**
> 1. **Add $\text{N}_2(g)$:** Shifts **right** to consume added $\text{N}_2$; $K$ unchanged.
> 2. **Remove $\text{NH}_3(g)$:** Shifts **right** to replenish removed product; $K$ unchanged.
> 3. **Halve volume ($P$ increases):** Fewer gas moles sit on the product side ($2 < 4$), so equilibrium shifts **right**; $K$ unchanged.
> 4. **Raise temperature:** Heat acts like a product ($\Delta H^\circ < 0$). Raising $T$ drives the endothermic reverse direction, so equilibrium shifts **left** and **$K$ decreases**.
> 5. **Inject $\text{Ar}(g)$:** At **constant $V$**, partial pressures of $\text{N}_2$, $\text{H}_2$, and $\text{NH}_3$ do not change, so **no shift** occurs. At **constant $P_{\text{total}}$**, the vessel must expand, lowering partial pressures and shifting **left** toward the $4$-mole reactant side. In both cases, $K$ is unchanged.
> 6. **Add iron catalyst:** Lowers $E_a$ for forward and reverse steps equally; **no shift** and $K$ unchanged.
>
> **Step 2. Compute $K_c$ and $Q_c$ after the $\text{N}_2$ concentration spike (Part b).**
> $$K_c = \frac{[\text{NH}_3]^2}{[\text{N}_2][\text{H}_2]^3} = \frac{(0.80\text{ M})^2}{(0.50\text{ M})(1.00\text{ M})^3} = 1.28\text{ M}^{-2}$$
> Immediately after raising $[\text{N}_2]$ from $0.50\text{ M}$ to $1.00\text{ M}$:
> $$Q_c = \frac{(0.80\text{ M})^2}{(1.00\text{ M})(1.00\text{ M})^3} = 0.640\text{ M}^{-2}$$
> Since $Q_c = 0.640 < K_c = 1.28$, the reaction proceeds **right** until $Q_c$ rises back to $1.28$.
>
> > [!success] Answer
> > (a) Shifts right: (1), (2), (3); shifts left: (4) (only one lowering $K$) and (5b) constant-$P$ Ar; no shift: (5a) constant-$V$ Ar and (6) catalyst. (b) $K_c = 1.28\text{ M}^{-2}$, $Q_c = 0.640\text{ M}^{-2} < K_c$ (shifts right).

---

## 4. Acid-Base Equilibria, $p\text{H}$ Scale, and Buffers

Three nested definitions describe acid-base behavior across aqueous, non-aqueous, and coordination chemistry *(MESL Roadmap, Section 10.5, p. 568)*:

| Theory | Acid Definition | Base Definition | Neutralization Result |
|---|---|---|---|
| **Arrhenius** (aqueous) | Increases $[\text{H}^+]$ ($\text{H}_3\text{O}^+$) in water | Increases $[\text{OH}^-]$ in water | $\text{H}^+ + \text{OH}^- \to \text{H}_2\text{O}$ *(Capote & Mandawe, p. 498)* |
| **Brønsted-Lowry** | **Proton ($\text{H}^+$) donor** | **Proton ($\text{H}^+$) acceptor** | Conjugate acid-base pairs differ by one $\text{H}^+$ |
| **Lewis** | **Electron-pair acceptor** | **Electron-pair donor** | Coordinate covalent adduct (covers $\text{BF}_3 + \text{NH}_3$, metal ions) |

### 4.1 Conjugate acid-base pairs and amphoteric hydroxides

In Brønsted-Lowry equilibrium, an acid $\text{HA}$ donates a proton to a base $\text{B}$:

$$\text{HA} + \text{B} \rightleftharpoons \text{A}^- + \text{BH}^+$$

Here $\text{A}^-$ is the **conjugate base** of $\text{HA}$ (formed when an acid **donates** $\text{H}^+$), and $\text{BH}^+$ is the **conjugate acid** of $\text{B}$ (formed when a base **accepts** $\text{H}^+$). A common exam distractor reverses these definitions by claiming a conjugate base forms when a base accepts a proton, when in fact accepting a proton produces a conjugate acid.

> [!info] Amphoteric hydroxide
> An **amphoteric hydroxide** is a metal hydroxide that can react as either an acid (in strong base) or a base (in strong acid). Common examples include $\text{Al(OH)}_3$, $\text{Zn(OH)}_2$, and $\text{Cr(OH)}_3$.
>
> Example reactions for $\text{Al(OH)}_3$:
> - Acting as a base: $\text{Al(OH)}_3(s) + 3\text{H}^+(aq) \to \text{Al}^{3+}(aq) + 3\text{H}_2\text{O}(l)$
> - Acting as an acid: $\text{Al(OH)}_3(s) + \text{OH}^-(aq) \to \text{Al(OH)}_4^-(aq)$

### 4.2 Autoionization of water, $p\text{H}$, $p\text{OH}$, $K_a$, and $K_b$

Pure water self-ionizes slightly according to $2\text{H}_2\text{O}(l) \rightleftharpoons \text{H}_3\text{O}^+(aq) + \text{OH}^-(aq)$, governed by the **ion-product constant of water** at $25\ ^\circ\text{C}$:

$$K_w = [\text{H}^+][\text{OH}^-] = 1.0 \times 10^{-14} \quad (\text{at } 25\ ^\circ\text{C})$$

Taking $-\log_{10}$ defines the $p$-scale ($pX = -\log_{10} X$):

$$p\text{H} = -\log_{10}[\text{H}^+], \qquad p\text{OH} = -\log_{10}[\text{OH}^-], \qquad p\text{H} + p\text{OH} = 14.00 \quad (\text{at } 25\ ^\circ\text{C})$$

At $25\ ^\circ\text{C}$, an acidic solution has $[\text{H}^+] > 1.0 \times 10^{-7}\text{ M}$ ($p\text{H} < 7$, with acids spanning $0 \le p\text{H} < 7$), a neutral solution has $[\text{H}^+] = [\text{OH}^-] = 1.0 \times 10^{-7}\text{ M}$ ($p\text{H} = 7.00$), and a basic solution has $[\text{OH}^-] > 1.0 \times 10^{-7}\text{ M}$ ($7 < p\text{H} \le 14$).

For any conjugate acid-base pair ($\text{HA}/\text{A}^-$) in water, adding the acid dissociation ($K_a$) and base hydrolysis ($K_b$) reactions yields water's autoionization:

$$K_a K_b = K_w = 1.0 \times 10^{-14}, \qquad pK_a + pK_b = 14.00 \quad (\text{at } 25\ ^\circ\text{C})$$

where $pK_a = -\log_{10} K_a$ and $pK_b = -\log_{10} K_b$. Stronger weak acids have larger $K_a$ and smaller $pK_a$, and their conjugate bases are weaker.

### 4.3 Strong vs. Weak Acids and Bases (The 5% Approximation Check)

- **Strong acids** ($\text{HCl}$—also known as **muriatic acid** in industrial practice—$\text{HBr}$, $\text{HI}$, $\text{HNO}_3$, $\text{HClO}_4$, and the first proton of $\text{H}_2\text{SO}_4$) and **strong bases** (Group 1 hydroxides $\text{NaOH}, \text{KOH}$ and heavy Group 2 hydroxides $\text{Ca(OH)}_2, \text{Ba(OH)}_2$) ionize completely: $[\text{H}^+] = C_{\text{acid}}$ (or $[\text{OH}^-] = n \cdot C_{\text{base}}$).
- **Weak acids** ($\text{CH}_3\text{COOH}$, $\text{HF}$, $\text{HCN}$) and **weak bases** ($\text{NH}_3$) ionize partially:

$$K_a = \frac{x^2}{C_0 - x} \approx \frac{x^2}{C_0} \implies x \approx \sqrt{K_a C_0}$$

Always run the **5% ionization check** after using the shortcut:

$$\%\text{ ionization} = \frac{x}{C_0} \times 100\%$$

If $\%\text{ ionization} \le 5\%$ (equivalently $C_0 / K_a \ge 400$), the approximation $C_0 - x \approx C_0$ holds to within $\sim 2.5\%$ in $x$ ($< 0.015$ in $p\text{H}$). If $\%\text{ ionization} > 5\%$, discard the shortcut and solve the exact quadratic $x^2 + K_a x - K_a C_0 = 0$.

> [!example] Worked Example 6. Weak Acid $p\text{H}$ and the $5\%$ Ionization Check
> *(Board-format equilibrium example aligned to MESL Roadmap, Section 10.5, p. 568)*
>
> Acetic acid ($\text{CH}_3\text{COOH}$) has $K_a = 1.8 \times 10^{-5}$ at $25\ ^\circ\text{C}$. Compute the $p\text{H}$, $p\text{OH}$, and percent ionization for:
> (a) a $0.150\text{ M}$ solution, and
> (b) a dilute $0.0010\text{ M}$ solution.
>
> **Basis:** Monoprotic weak acid dissociation $\text{CH}_3\text{COOH} \rightleftharpoons \text{H}^+ + \text{CH}_3\text{COO}^-$ at $25\ ^\circ\text{C}$ ($K_w = 1.0 \times 10^{-14}$).
>
> **Part (a), Step 1. Apply the small-$x$ approximation to $C_0 = 0.150\text{ M}$.**
> $$[\text{H}^+] = x \approx \sqrt{K_a C_0} = \sqrt{(1.8 \times 10^{-5})(0.150\text{ M})} = 1.643 \times 10^{-3}\text{ M}$$
>
> **Part (a), Step 2. Verify the $5\%$ rule.**
> $$\%\text{ ionization} = \frac{1.643 \times 10^{-3}\text{ M}}{0.150\text{ M}} \times 100\% = 1.10\% \le 5\% \quad (\text{approximation valid})$$
>
> **Part (a), Step 3. Compute $p\text{H}$ and $p\text{OH}$.**
> $$p\text{H} = -\log_{10}(1.643 \times 10^{-3}) = 2.78$$
> $$p\text{OH} = 14.00 - 2.78 = 11.22$$
>
> **Part (b), Step 1. Test the small-$x$ approximation on $C_0 = 0.0010\text{ M}$.**
> $$x_{\text{approx}} = \sqrt{(1.8 \times 10^{-5})(0.0010\text{ M})} = 1.342 \times 10^{-4}\text{ M}$$
> $$\%\text{ ionization} = \frac{1.342 \times 10^{-4}\text{ M}}{0.0010\text{ M}} \times 100\% = 13.4\% > 5\% \quad (\text{shortcut FAILS; solve quadratic})$$
>
> **Part (b), Step 2. Solve the exact quadratic $x^2 + K_a x - K_a C_0 = 0$.**
> $$x^2 + (1.8 \times 10^{-5})x - 1.8 \times 10^{-8} = 0$$
> $$x = \frac{-1.8 \times 10^{-5} + \sqrt{(1.8 \times 10^{-5})^2 + 4(1.8 \times 10^{-8})}}{2} = 1.255 \times 10^{-4}\text{ M}$$
>
> **Part (b), Step 3. Compute exact percent ionization, $p\text{H}$, and $p\text{OH}$.**
> $$\%\text{ ionization} = \frac{1.255 \times 10^{-4}\text{ M}}{0.0010\text{ M}} \times 100\% = 12.5\%$$
> $$p\text{H} = -\log_{10}(1.255 \times 10^{-4}) = 3.90, \qquad p\text{OH} = 14.00 - 3.90 = 10.10$$
>
> > [!success] Answer
> > (a) $p\text{H} = 2.78$, $p\text{OH} = 11.22$, $1.10\%$ ionized; (b) $p\text{H} = 3.90$, $p\text{OH} = 10.10$, $12.5\%$ ionized (quadratic required).

### 4.4 Buffers and the Henderson-Hasselbalch equation

> [!info] Buffer solution
> A **buffer solution** resists large swings in $p\text{H}$ when small amounts of strong acid or strong base are added. It consists of a **weak acid and its conjugate base** (e.g., $\text{CH}_3\text{COOH}/\text{CH}_3\text{COO}^-$) or a **weak base and its conjugate acid** (e.g., $\text{NH}_3/\text{NH}_4^+$) in comparable molar concentrations.
>
> Formula: $p\text{H} = pK_a + \log_{10}\!\left(\dfrac{[\text{A}^-]}{[\text{HA}]}\right) = pK_a + \log_{10}\!\left(\dfrac{n_{\text{A}^-}}{n_{\text{HA}}}\right)$
>
> *(MESL Roadmap, Section 10.5, p. 568)*

Taking $-\log_{10}$ of $K_a = [\text{H}^+][\text{A}^-]/[\text{HA}]$ gives the **Henderson-Hasselbalch equation**. Because both species share the same solution volume $V$, the concentration ratio $[\text{A}^-]/[\text{HA}]$ equals the mole ratio $n_{\text{A}^-}/n_{\text{HA}}$, so dilution does not change the $p\text{H}$ of an ideal buffer.

Buffer capacity is greatest when $[\text{A}^-] = [\text{HA}]$ (giving $p\text{H} = pK_a$) and remains effective within the window $p\text{H} = pK_a \pm 1$ (ratio $0.1 \le [\text{A}^-]/[\text{HA}] \le 10$).

When a strong acid ($\text{H}^+$) or strong base ($\text{OH}^-$) is added to a buffer, calculate the $p\text{H}$ in **two distinct steps**:
1. **Stoichiometry (complete reaction):** Strong acid converts conjugate base into weak acid ($\text{H}^+ + \text{A}^- \to \text{HA}$); strong base converts weak acid into conjugate base ($\text{OH}^- + \text{HA} \to \text{A}^- + \text{H}_2\text{O}$).
2. **Equilibrium:** Plug the updated moles $n_{\text{A}^-}$ and $n_{\text{HA}}$ into Henderson-Hasselbalch.

> [!example] Worked Example 7. Buffer $p\text{H}$ Before and After Strong Acid Addition
> *(Board-format buffer example aligned to MESL Roadmap, Section 10.5, p. 568)*
>
> A $1.00\text{ L}$ buffer contains $0.250\text{ mol}$ of $\text{CH}_3\text{COOH}$ ($K_a = 1.8 \times 10^{-5}$) and $0.300\text{ mol}$ of $\text{CH}_3\text{COONa}$.
> (a) Calculate the initial $p\text{H}$.
> (b) Calculate the $p\text{H}$ after adding $0.050\text{ mol}$ of $\text{HCl}$ (assume negligible volume change).
> (c) Compare this $\Delta p\text{H}$ with adding $0.050\text{ mol}$ of $\text{HCl}$ to $1.00\text{ L}$ of pure water ($p\text{H} = 7.00$).
>
> **Basis:** $pK_a = -\log_{10}(1.8 \times 10^{-5}) = 4.7447$; strong acid reacts $100\%$ with $\text{CH}_3\text{COO}^-$ before equilibrium re-establishes.
>
> **Step 1. Initial buffer $p\text{H}$ (Henderson-Hasselbalch).**
> $$p\text{H}_0 = pK_a + \log_{10}\!\left(\frac{n_{\text{A}^-}}{n_{\text{HA}}}\right) = 4.7447 + \log_{10}\!\left(\frac{0.300\text{ mol}}{0.250\text{ mol}}\right) = 4.7447 + 0.0792 = 4.82$$
>
> **Step 2. Neutralization stoichiometry after adding $0.050\text{ mol}$ $\text{HCl}$ ($\text{H}^+ + \text{A}^- \to \text{HA}$).**
> $$n_{\text{HA,new}} = 0.250\text{ mol} + 0.050\text{ mol} = 0.300\text{ mol}$$
> $$n_{\text{A}^-\text{,new}} = 0.300\text{ mol} - 0.050\text{ mol} = 0.250\text{ mol}$$
>
> **Step 3. New buffer $p\text{H}$ and $\Delta p\text{H}$.**
> $$p\text{H}_1 = 4.7447 + \log_{10}\!\left(\frac{0.250\text{ mol}}{0.300\text{ mol}}\right) = 4.7447 - 0.0792 = 4.67$$
> $$\Delta p\text{H}_{\text{buffer}} = 4.666 - 4.824 = -0.16\text{ units}$$
>
> **Step 4. Compare to $0.050\text{ mol}$ $\text{HCl}$ in $1.00\text{ L}$ pure water.**
> $$[\text{H}^+] = \frac{0.050\text{ mol}}{1.00\text{ L}} = 0.050\text{ M} \implies p\text{H}_{\text{water}} = -\log_{10}(0.050) = 1.30$$
> $$\Delta p\text{H}_{\text{water}} = 1.30 - 7.00 = -5.70\text{ units}$$
>
> > [!success] Answer
> > (a) Initial buffer $p\text{H} = 4.82$; (b) after $0.050\text{ mol}$ $\text{HCl}$, $p\text{H} = 4.67$ ($\Delta p\text{H} = -0.16$); (c) pure water plunges to $p\text{H} = 1.30$ ($\Delta p\text{H} = -5.70$).

### 4.5 Acid-base titration curves: equivalence point vs. endpoint

![[chem-4-04-ph-titration-buffer.png|520]]
*Exact titration curves for $25.0\text{ mL}$ of $0.100\text{ M}$ strong acid ($\text{HCl}$) and weak acid ($\text{CH}_3\text{COOH}$) titrated with $0.100\text{ M}$ $\text{NaOH}$.*

In a titration of an acid with strong base ($\text{NaOH}$), three benchmark volumes organize the curve:

1. **Equivalence point** is the exact stoichiometric point where moles of added $\text{OH}^-$ equal initial moles of $\text{H}^+$ ($n_{\text{acid}} = n_{\text{base}}$). For a strong acid + strong base, equivalence occurs at $p\text{H} = 7.00$. For a weak acid + strong base, the conjugate base $\text{A}^-$ hydrolyzes water ($\text{A}^- + \text{H}_2\text{O} \rightleftharpoons \text{HA} + \text{OH}^-$) so that equivalence sits at **$p\text{H} > 7$** ($8.72$ in Figure 4). Conversely, a weak base + strong acid reaches equivalence at **$p\text{H} < 7$**.
2. **Endpoint** is the observed volume where the chemical indicator changes color (or a $p\text{H}$ meter crosses a preset threshold). Choosing an indicator whose transition range ($pK_{\text{In}} \pm 1$) straddles the steep vertical break minimizes titration error.
3. **Half-equivalence point** occurs at $V = \frac{1}{2}V_{\text{eq}}$ in a weak-acid titration, where half of $\text{HA}$ has converted to $\text{A}^-$, $[\text{HA}] = [\text{A}^-]$, and **$p\text{H} = pK_a$** ($4.74$ for acetic acid).

---

## 5. Solubility Equilibria ($K_{sp}$) and Precipitation

When a solvent has dissolved as much solute as it can at a given temperature, the solution is a **saturated solution**. Adding more solute causes the excess solid to settle to the bottom—or, when an ion concentration exceeds saturation, solid separates from solution by **precipitation** *(MESL Roadmap, Section 10.5, p. 568)*.

> [!info] Solubility product constant ($K_{sp}$)
> For a sparingly soluble ionic salt $M_a X_b(s) \rightleftharpoons aM^{b+}(aq) + bX^{a-}(aq)$, the **solubility product constant** is the equilibrium product of the dissolved ion molarities, omitting the pure solid:
>
> $$K_{sp} = [M^{b+}]^a [X^{a-}]^b$$
>
> Let $s$ ($\text{mol/L}$) be the **molar solubility** of the salt in pure water. Then $[M^{b+}] = as$ and $[X^{a-}] = bs$:
>
> | Salt Stoichiometry | Example | $K_{sp}$ in Terms of $s$ | Solve for $s$ |
> |---|---|---|---|
> | $1:1$ ($MX$) | $\text{AgCl}$, $\text{CaSO}_4$ | $K_{sp} = s^2$ | $s = \sqrt{K_{sp}}$ |
> | $1:2$ or $2:1$ ($MX_2, M_2X$) | $\text{Ca(OH)}_2$, $\text{PbCl}_2$ | $K_{sp} = s(2s)^2 = 4s^3$ | $s = (K_{sp}/4)^{1/3}$ |
> | $1:3$ or $3:1$ ($MX_3$) | $\text{Al(OH)}_3$, $\text{Fe(OH)}_3$ | $K_{sp} = s(3s)^3 = 27s^4$ | $s = (K_{sp}/27)^{1/4}$ |
> | $2:3$ or $3:2$ ($M_3X_2$) | $\text{Ca}_3(\text{PO}_4)_2$ | $K_{sp} = (3s)^3(2s)^2 = 108s^5$ | $s = (K_{sp}/108)^{1/5}$ |
>
> *(MESL Roadmap, Section 10.5, p. 568)*

![[chem-4-05-ksp-precipitation.png|520]]
*Left: $Q_{sp}$ vs. $K_{sp}$ regimes for unsaturated, saturated, and precipitating mixtures. Right: common-ion suppression of $\text{Ca(OH)}_2$ solubility as added $[\text{OH}^-]$ rises.*

### 5.1 Common-ion effect and predicting precipitation

By Le Chatelier's principle, dissolving a salt in a solution that already contains one of its constituent ions shifts $M_a X_b(s) \rightleftharpoons aM^{b+} + bX^{a-}$ to the left and sharply depresses the molar solubility $s$; this suppression is the **common-ion effect**. Meanwhile, $K_{sp}$ stays unchanged at constant temperature.

To predict whether a precipitate forms when two solutions are mixed, compute the **ion product** $Q_{sp}$ using the concentrations **immediately after mixing (after volume dilution)**. An unsaturated mixture ($Q_{sp} < K_{sp}$) yields no precipitate, a saturated mixture ($Q_{sp} = K_{sp}$) sits at equilibrium, and a supersaturated mixture ($Q_{sp} > K_{sp}$) **forms a precipitate** until $Q_{sp}$ drops to $K_{sp}$.

### 5.2 Fractional precipitation and water-treatment practice

When a solution contains two metal ions (such as $\text{Ca}^{2+}$ and $\text{Mg}^{2+}$ in raw boiler feedwater, or $\text{Ag}^+$ and $\text{Pb}^{2+}$ with $\text{Cl}^-$), adding a precipitating anion slowly precipitates the salt that reaches its required threshold $[X^{a-}] = (K_{sp}/[M^{b+}]^a)^{1/b}$ **first**—a technique called **fractional (selective) precipitation**. Do not compare $K_{sp}$ values blindly when salts have different stoichiometries ($1:1$ vs. $1:2$); always solve for the required precipitating-ion concentration or molar solubility $s$.

In power-plant water chemistry, **temporary hardness** (dissolved $\text{Ca}(\text{HCO}_3)_2$ and $\text{Mg}(\text{HCO}_3)_2$) is reduced by raising water temperature: heating drives off $\text{CO}_2(g)$, shifts bicarbonate equilibrium toward $\text{CO}_3^{2-}$, and exceeds $K_{sp}$ for $\text{CaCO}_3$ ($K_{sp} \approx 3.3 \times 10^{-9}$), precipitating scale intentionally in a deaerator or preheater rather than inside boiler tubes.

> [!example] Worked Example 8. $K_{sp}$ Molar Solubility, Common-Ion Effect, and Precipitation Test
> *(Board-format solubility example aligned to MESL Roadmap, Section 10.5, p. 568)*
>
> Calcium hydroxide, $\text{Ca(OH)}_2$, has $K_{sp} = 5.5 \times 10^{-6}$ at $25\ ^\circ\text{C}$.
> (a) Find its molar solubility $s$ in pure water and the $p\text{H}$ of the saturated solution.
> (b) Find its molar solubility in $0.100\text{ M}$ $\text{NaOH}$.
> (c) If $100.0\text{ mL}$ of $0.020\text{ M}$ $\text{CaCl}_2$ is mixed with $100.0\text{ mL}$ of $0.040\text{ M}$ $\text{NaOH}$, does a $\text{Ca(OH)}_2$ precipitate form?
>
> **Basis:** $\text{Ca(OH)}_2(s) \rightleftharpoons \text{Ca}^{2+}(aq) + 2\text{OH}^-(aq)$ at $25\ ^\circ\text{C}$; ideal dilute activities; volumes are additive ($V_{\text{total}} = 200.0\text{ mL}$).
>
> **Step 1. Pure-water molar solubility and saturated $p\text{H}$ (Part a).**
> Let $[\text{Ca}^{2+}] = s$ and $[\text{OH}^-] = 2s$:
> $$K_{sp} = s(2s)^2 = 4s^3 \implies s = \left(\frac{5.5 \times 10^{-6}}{4}\right)^{1/3} = 0.01112\text{ M}$$
> $$[\text{OH}^-] = 2s = 0.02224\text{ M} \implies p\text{OH} = -\log_{10}(0.02224) = 1.65$$
> $$p\text{H} = 14.00 - 1.65 = 12.35$$
>
> **Step 2. Molar solubility in $0.100\text{ M}$ $\text{NaOH}$ (Part b).**
> Let $s'$ be the molar solubility in $0.100\text{ M}$ $\text{NaOH}$, so $[\text{Ca}^{2+}] = s'$ and $[\text{OH}^-] = 0.100 + 2s'$. Assuming $2s' \ll 0.100$:
> $$K_{sp} = s'(0.100)^2 \implies s' = \frac{5.5 \times 10^{-6}}{(0.100)^2} = 5.50 \times 10^{-4}\text{ M}$$
> Check assumption: $\frac{2s'}{0.100} \times 100\% = \frac{1.10 \times 10^{-3}}{0.100} \times 100\% = 1.1\% \le 5\%$ (valid; solubility drops by a factor of $20$).
>
> **Step 3. Diluted ion concentrations and $Q_{sp}$ test (Part c).**
> Mixing equal volumes ($100.0\text{ mL} + 100.0\text{ mL} = 200.0\text{ mL}$) halves each initial concentration:
> $$[\text{Ca}^{2+}]_0 = 0.020\text{ M} \times \frac{100.0\text{ mL}}{200.0\text{ mL}} = 0.0100\text{ M}$$
> $$[\text{OH}^-]_0 = 0.040\text{ M} \times \frac{100.0\text{ mL}}{200.0\text{ mL}} = 0.0200\text{ M}$$
> $$Q_{sp} = [\text{Ca}^{2+}]_0 [\text{OH}^-]_0^2 = (0.0100)(0.0200)^2 = 4.00 \times 10^{-6}$$
> Compare $Q_{sp}$ to $K_{sp}$: $4.00 \times 10^{-6} < 5.5 \times 10^{-6}$, so $Q_{sp} < K_{sp}$ and **no precipitate forms**. (Notice that omitting the $1:1$ dilution would falsely yield $0.020 \times 0.040^2 = 3.2 \times 10^{-5} > K_{sp}$.)
>
> > [!success] Answer
> > (a) $s = 1.11 \times 10^{-2}\text{ M}$, $p\text{H} = 12.35$; (b) $s' = 5.50 \times 10^{-4}\text{ M}$; (c) $Q_{sp} = 4.00 \times 10^{-6} < K_{sp}$, so **no precipitate forms**.

---

## 6. Self-checks

> [!question]- 1. If doubling $[A]$ quadruples the initial rate and halving $[B]$ leaves the rate unchanged, what are the orders in $A$ and $B$, and what are the units of $k$?
> > [!success]- Answer
> > Order in $A$ is $2$ ($2^m = 4 \implies m = 2$), order in $B$ is $0$ ($(1/2)^n = 1 \implies n = 0$), overall order is $2$, and the units of $k$ are $\text{M}^{1-2}\cdot\text{s}^{-1} = \text{M}^{-1}\cdot\text{s}^{-1}$.

> [!question]- 2. A first-order reaction takes $20\text{ min}$ for $50\%$ of the reactant to decompose. How much remains after $60\text{ min}$?
> > [!success]- Answer
> > $60\text{ min}$ equals $3$ constant half-lives ($60/20 = 3$), so the remaining fraction is $(1/2)^3 = 1/8 = 12.5\%$ of $[A]_0$.

> [!question]- 3. Adding a platinum catalyst to $2\text{SO}_2(g) + \text{O}_2(g) \rightleftharpoons 2\text{SO}_3(g)$ speeds up $\text{SO}_3$ production. Does the equilibrium yield of $\text{SO}_3$ at $t \to \infty$ increase?
> > [!success]- Answer
> > No. A catalyst lowers $E_a$ equally for both forward and reverse steps, shortening the time required to reach equilibrium without changing $\Delta H$, $\Delta G^\circ$, or $K_p$.

> [!question]- 4. For $\text{CaCO}_3(s) \rightleftharpoons \text{CaO}(s) + \text{CO}_2(g)$, how does adding more solid $\text{CaCO}_3$ affect the equilibrium pressure of $\text{CO}_2$? What happens if $\text{He}(g)$ is injected at constant total pressure?
> > [!success]- Answer
> > Adding solid $\text{CaCO}_3$ causes **no shift** because pure solids are omitted from $K_p = P_{\text{CO}_2}$. Injecting $\text{He}(g)$ at **constant total pressure** forces the volume to expand, lowering $P_{\text{CO}_2}$ below $K_p$, so more $\text{CaCO}_3$ decomposes (shifts **right**) until $P_{\text{CO}_2}$ returns to $K_p$.

> [!question]- 5. In the equilibrium $\text{NH}_3(aq) + \text{H}_2\text{O}(l) \rightleftharpoons \text{NH}_4^+(aq) + \text{OH}^-(aq)$, identify the conjugate base of $\text{H}_2\text{O}$ and explain why "a conjugate base forms when a base accepts a proton" is false.
> > [!success]- Answer
> > $\text{OH}^-$ is the conjugate base of $\text{H}_2\text{O}$ (formed when the acid $\text{H}_2\text{O}$ **donates** $\text{H}^+$). When a base ($\text{NH}_3$) accepts a proton, it forms its **conjugate acid** ($\text{NH}_4^+$), never a conjugate base.

> [!question]- 6. Which has a higher $p\text{H}$ at the equivalence point when titrated with $0.10\text{ M}$ $\text{NaOH}$: $25\text{ mL}$ of $0.10\text{ M}$ $\text{HCl}$ or $25\text{ mL}$ of $0.10\text{ M}$ $\text{CH}_3\text{COOH}$?
> > [!success]- Answer
> > $\text{CH}_3\text{COOH}$ has the higher equivalence-point $p\text{H}$ ($p\text{H} > 7$, around $8.72$), because at equivalence the solution contains the weak conjugate base $\text{CH}_3\text{COO}^-$, which hydrolyzes water to produce $\text{OH}^-$. $\text{HCl} + \text{NaOH}$ gives neutral $\text{NaCl}$ at $p\text{H} = 7.00$.

> [!question]- 7. Salt $\text{A}$ ($1:1$, $K_{sp} = 1.0 \times 10^{-8}$) and salt $\text{B}$ ($1:2$, $K_{sp} = 4.0 \times 10^{-9}$) are tested in pure water. Which has the larger molar solubility $s$?
> > [!success]- Answer
> > Salt $\text{B}$ is more soluble despite its smaller $K_{sp}$: $s_A = \sqrt{1.0 \times 10^{-8}} = 1.0 \times 10^{-4}\text{ M}$, whereas $s_B = (4.0 \times 10^{-9}/4)^{1/3} = 1.0 \times 10^{-3}\text{ M}$ (ten times larger).

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Rate Law & Half-Life Problems
- **Spot it:** Table of initial rates vs. concentrations, OR "first-order / second-order," "half-life $t_{1/2}$," "fraction remaining after time $t$."
- **3-Minute Steps:**
  1. For tables: pick two runs where one reactant is constant; compute $m = \ln(r_2/r_1)/\ln([A]_2/[A]_1)$ (usually $0, 1, 2$ by inspection); solve $k = r_1/([A]_1^m[B]_1^n)$.
  2. For integrated decay: convert $t$ and $k$ to matching time units, then pick the law by order ($1\text{st}$: $k = \ln 2/t_{1/2}$ and $[A] = [A]_0 e^{-kt}$; $2\text{nd}$: $1/[A] = 1/[A]_0 + kt$ and $t_{1/2} = 1/(k[A]_0)$).
- **Traps & conventions:** Do not take exponents from the balanced equation unless told the step is elementary. Watch for units of $k$ ($\text{s}^{-1}$ vs. $\text{min}^{-1}$) and stoichiometric factor $2$ when asked for $d[\text{product}]/dt$ instead of $r$.
- **Sanity check:** After $n$ first-order half-lives, $[A]/[A]_0 = (1/2)^n$.

### Pattern 2: Arrhenius Activation Energy ($E_a$)
- **Spot it:** Given $(k_1, T_1)$ and $(k_2, T_2)$ asking for $E_a$, or given $E_a$ asking for $k_2$ at $T_2$.
- **3-Minute Steps:**
  1. Add $273.15$ to every ${}^\circ\text{C}$ temperature.
  2. Enter $\ln(k_2/k_1) = (E_a/8.314)(1/T_1 - 1/T_2)$ carefully; solve for $E_a$ in $\text{J/mol}$, then divide by $1000$ for $\text{kJ/mol}$.
- **Traps & conventions:** Mixing $\text{kJ}$ with $R = 8.314\text{ J/(mol}\cdot\text{K)}$ produces a factor-of-$1000$ error; reversing $(1/T_1 - 1/T_2)$ flips the sign of $E_a$.
- **Sanity check:** Higher $T$ must give a larger $k$ ($E_a > 0$), and typical $E_a$ falls between $20$ and $200\text{ kJ/mol}$.

### Pattern 3: Equilibrium Constants ($K_c, K_p$), ICE, and Le Chatelier
- **Spot it:** Reversible equation with $\rightleftharpoons$, initial moles in a vessel of volume $V$, or stress questions on yield.
- **3-Minute Steps:**
  1. Convert initial moles to molarity ($C_0 = n/V$) before filling the ICE table; omit solids and pure liquids.
  2. Compare $Q$ to $K$ to decide shift direction ($Q < K \to$ right; $Q > K \to$ left).
  3. Convert $K_p = K_c(RT)^{\Delta n_{\text{gas}}}$ using only **gaseous** stoichiometric coefficients and $R = 0.08206\text{ L}\cdot\text{atm/(mol}\cdot\text{K)}$.
- **Traps & conventions:** Forgetting to divide moles by $V$ when $V \ne 1\text{ L}$; including solids/liquids in $\Delta n_{\text{gas}}$; claiming a catalyst or constant-volume inert gas shifts equilibrium.
- **Sanity check:** Substitute your solved equilibrium concentrations back into $K_c$ to verify they reproduce $K_c$ within rounding.

### Pattern 4: Weak Acid $p\text{H}$ and Buffer Additions
- **Spot it:** Given $K_a$ (or $pK_a$) and concentration $C_0$, OR weak acid + conjugate salt with added strong acid/base.
- **3-Minute Steps:**
  1. Weak acid alone: compute $x = \sqrt{K_a C_0}$; check $x/C_0 \le 0.05$. If $> 0.05$, solve $x^2 + K_a x - K_a C_0 = 0$. Compute $p\text{H} = -\log_{10} x$.
  2. Buffer: work in **moles**; neutralize added strong acid/base first ($1:1$ stoichiometry), then plug final $(n_{\text{A}^-}/n_{\text{HA}})$ into $p\text{H} = pK_a + \log_{10}(n_{\text{A}^-}/n_{\text{HA}})$.
- **Traps & conventions:** Using Henderson-Hasselbalch for a pure weak acid without conjugate base; forgetting to neutralize strong acid/base stoichiometrically before taking the log ratio.
- **Sanity check:** Adding acid to a buffer lowers $p\text{H}$ slightly ($\sim 0.05\text{–}0.5$ units), never below the strong-acid-in-water value.

### Pattern 5: $K_{sp}$ Solubility & Precipitation Test
- **Spot it:** Sparingly soluble salt with $K_{sp}$, common ion added, or two solutions mixed asking "will a precipitate form?"
- **3-Minute Steps:**
  1. Write dissociation stoichiometry to get $K_{sp}$ in terms of $s$ ($s^2$, $4s^3$, $27s^4$, $108s^5$).
  2. Common ion: plug fixed ion concentration $[X]_{\text{added}}$ directly into $K_{sp}$ and check $5\%$ rule.
  3. Mixing solutions: dilute both ion concentrations by $V_1/(V_1+V_2)$ and $V_2/(V_1+V_2)$ **before** computing $Q_{sp}$; precipitate forms iff $Q_{sp} > K_{sp}$.
- **Traps & conventions:** Forgetting volume dilution when two solutions are mixed; forgetting to double or cube the coefficient on $2s$ in $4s^3$.
- **Sanity check:** Common-ion solubility must always be smaller than pure-water solubility.

---

## Appendix A. Formula sheet

| Quantity / Law | Equation | Symbols & Units |
|---|---|---|
| **Stoichiometric reaction rate** | $r = -\frac{1}{a}\frac{d[A]}{dt} = +\frac{1}{c}\frac{d[C]}{dt}$ | $r$ ($\text{M}\cdot\text{s}^{-1}$); $a, c$ stoichiometric coeff. |
| **Differential rate law** | $r = k[A]^m[B]^n$ | $k$ ($\text{M}^{1-(m+n)}\cdot\text{s}^{-1}$); $m, n$ orders |
| **Zero-order integrated / $t_{1/2}$** | $[A] = [A]_0 - kt$, $t_{1/2} = \dfrac{[A]_0}{2k}$ | $k$ ($\text{M}\cdot\text{s}^{-1}$), $t$ ($\text{s}$) |
| **First-order integrated / $t_{1/2}$** | $\ln\!\left(\dfrac{[A]_0}{[A]}\right) = kt$, $t_{1/2} = \dfrac{\ln 2}{k}$ | $k$ ($\text{s}^{-1}$), $t$ ($\text{s}$) |
| **Second-order integrated / $t_{1/2}$** | $\dfrac{1}{[A]} - \dfrac{1}{[A]_0} = kt$, $t_{1/2} = \dfrac{1}{k[A]_0}$ | $k$ ($\text{M}^{-1}\cdot\text{s}^{-1}$), $t$ ($\text{s}$) |
| **Arrhenius equation** | $k = A e^{-E_a/(RT)}$ | $E_a$ ($\text{J/mol}$), $R = 8.314\text{ J/(mol}\cdot\text{K)}$, $T$ ($\text{K}$) |
| **Two-point Arrhenius** | $\ln\!\left(\dfrac{k_2}{k_1}\right) = \dfrac{E_a}{R}\left(\dfrac{1}{T_1} - \dfrac{1}{T_2}\right)$ | $T_1, T_2$ in Kelvin ($\text{K}$) |
| **$K_c$ and $K_p$ relation** | $K_p = K_c(RT)^{\Delta n_{\text{gas}}}$ | $\Delta n_{\text{gas}} = \sum n_{\text{prod,gas}} - \sum n_{\text{react,gas}}$; $R = 0.08206\text{ L}\cdot\text{atm/(mol}\cdot\text{K)}$ |
| **Thermodynamic equilibrium link** | $\Delta G^\circ = -RT\ln K$ | $R = 8.314\text{ J/(mol}\cdot\text{K)}$, $\Delta G^\circ$ ($\text{J/mol}$) |
| **Water autoionization ($25\ ^\circ\text{C}$)** | $K_w = [\text{H}^+][\text{OH}^-] = 1.0 \times 10^{-14}$ | $p\text{H} + p\text{OH} = 14.00$; $K_a K_b = K_w$ |
| **$p$-scale definitions** | $p\text{H} = -\log_{10}[\text{H}^+]$, $pK_a = -\log_{10} K_a$ | Dimensionless logarithmic scale |
| **Weak acid shortcut & check** | $[\text{H}^+] \approx \sqrt{K_a C_0}$ (valid if $x/C_0 \le 0.05$) | Exact: $x^2 + K_a x - K_a C_0 = 0$ |
| **Henderson-Hasselbalch** | $p\text{H} = pK_a + \log_{10}\!\left(\dfrac{[\text{A}^-]}{[\text{HA}]}\right)$ | Buffer range: $pK_a \pm 1$ |
| **Solubility product** | $K_{sp} = [M^{b+}]^a[X^{a-}]^b$ | $Q_{sp} > K_{sp} \implies$ precipitate forms |

---

## Appendix B. Board traps

1. **Taking reaction orders from stoichiometric coefficients.** In $2\text{NO} + \text{O}_2 \to 2\text{NO}_2$, $m=2, n=1$ happens to match, but in general $m$ and $n$ must be found from initial-rate data or a rate-determining step.
2. **Confusing rate of disappearance with overall reaction rate.** For $2A \to B$, $r = -\frac{1}{2}\frac{d[A]}{dt} = +\frac{d[B]}{dt}$; forgetting the factor of $2$ produces a $2\times$ error.
3. **Treating second-order half-life as constant.** Only first-order reactions have a concentration-independent half-life; second-order $t_{1/2} = 1/(k[A]_0)$ doubles each time $[A]$ halves.
4. **Leaving Arrhenius temperatures in ${}^\circ\text{C}$ or mixing $\text{kJ}$ with $R = 8.314\text{ J/(mol}\cdot\text{K)}$.** Always convert $T$ to Kelvin and keep $E_a$ and $R$ in matching energy units.
5. **Philippine board MCQ: "All affect reaction rate EXCEPT pressure."** Although gas pressure alters molar concentration $P/(RT)$, standard board MCQs key **pressure** as the excluded factor among concentration, temperature, and catalyst.
6. **Philippine board MCQ: temperature acceleration phrasing.** Textbook kinetics credits the exponential rise in molecules with $E \ge E_a$, whereas some MESL MCQs key "molecules collide more frequently" when $E_a$ is absent from the options.[^temp-rate]
7. **Claiming a catalyst shifts equilibrium or increases yield.** Catalysts lower $E_a$ for forward and reverse steps identically; equilibrium composition and $K$ do not change.
8. **Including pure solids or liquids in $K_c$, $K_p$, or $\Delta n_{\text{gas}}$.** Only aqueous solutes (in $K_c$) and gases (in $K_c, K_p, \Delta n_{\text{gas}}$) enter equilibrium expressions.
9. **Assuming inert gas always leaves equilibrium unchanged.** Adding inert gas at **constant $V$** causes no shift, but adding inert gas at **constant $P_{\text{total}}$** expands the volume and shifts the reaction toward more gas moles.
10. **Saying a conjugate base forms when a base accepts a proton.** Accepting a proton forms a **conjugate acid**; a conjugate base forms when an **acid donates** a proton.
11. **Applying the weak-acid shortcut $x = \sqrt{K_a C_0}$ without the $5\%$ check.** Dilute weak acids ($C_0/K_a < 400$) exceed $5\%$ ionization and require the full quadratic formula.
12. **Forgetting volume dilution in $Q_{sp}$ precipitation tests.** Mixing $V_1$ and $V_2$ dilutes each ion concentration by $V_i/(V_1 + V_2)$ before evaluating $Q_{sp}$; forgetting dilution often gives false positives.

---

## Appendix C. Source index

| Source | Section / Page | Coverage in This Pack |
|---|---|---|
| MESL Roadmap (`MESL ROADMAP.md`) | Section 10.5, p. 567 | Reaction rates, rate laws, integrated kinetics, half-life, Collision Theory, Arrhenius equation, catalysis (Sections 1–2) |
| MESL Roadmap (`MESL ROADMAP.md`) | Section 10.5, p. 568 | Chemical equilibrium ($K_c, K_p, Q$), Le Chatelier's Principle, acid-base equilibria ($p\text{H}, p\text{OH}, K_a, K_b$), buffers, $K_{sp}$ (Sections 3–5) |
| Capote & Mandawe Reviewer | p. 498 | Acid-base neutralization definition (Section 4) |

[^temp-rate]: On Philippine board MCQs (e.g., MESL reviewer sets), temperature raising reaction rate is sometimes keyed as "the molecules collide more frequently." Physically, collision frequency scales only as $\sqrt{T}$ (roughly a $1.7\%$ change from $298\text{ K}$ to $308\text{ K}$), whereas the Boltzmann fraction $e^{-E_a/(RT)}$ typically doubles or triples over that same $10\text{ K}$ span and accounts for nearly all of the observed speedup.
