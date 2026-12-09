---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Basic Electrical Engineering
topic: "Electrical fundamentals & circuits"
subtopic:
  - "Ohm's law & resistance"
  - "Circuits & network laws"
  - "Electrical power & energy"
  - "Electrostatics & magnetism"
  - "Capacitance, inductance & AC basics"
  - "Three-phase circuits"
concepts:
  - electric charge, current, voltage and resistance
  - resistivity, wire scaling and temperature coefficient of resistance
  - Ohm's law and conductance
  - Kirchhoff's current law (KCL) and voltage law (KVL)
  - series-parallel reductions, voltage and current dividers, Wye-Delta transformations
  - Nodal analysis, Mesh analysis, Superposition, Thevenin, Norton and Maximum Power Transfer
  - DC electrical power, energy meters, Joule heating and electromechanical efficiency
  - primary and secondary cells, fuel cells, photovoltaic cells and battery storage
  - Coulomb's law, dielectrics, capacitance and first-order RC/RL transients
  - magnetic circuits, flux density, hysteresis, Faraday's law and inductance
  - AC sinusoids, RMS values, phasors, impedance, AC power triangle, power factor correction and resonance
  - balanced three-phase Wye and Delta systems and two-wattmeter power measurement
sources:
  - "B.L. Theraja & A.K. Theraja, A Textbook of Electrical Technology, Vol. I (23rd ed.), Ch. 1-9, 11-15, 19, 22"
  - "AERC Review Handout, Day 24, p. 5 (Ohm's law and wire resistance)"
status: unread
board-subject: MESL
tags:
  - basic-electrical-engineering
  - reading-pack
semester: 2nd Year - 2nd Semester
needs:
  - "[[Algebra and Equations]]"
  - "[[Units, Dimensions, Conversions, and Measurement]]"
---
# Electrical fundamentals and circuits

> [!abstract] Overview
> - **Section 1** builds electric charge, current, voltage, resistance, conductance, resistivity, wire-diameter scaling, and the temperature coefficient of resistance (Worked Example 1).
> - **Section 2** develops Kirchhoff's laws (KCL and KVL), series-parallel networks, voltage and current dividers, battery internal resistance, Wye-Delta ($Y$-$\Delta$) transformations, Nodal and Mesh analysis, and the major DC network theorems up to Thevenin, Norton, and Maximum Power Transfer (Worked Examples 2 and 3).
> - **Section 3** covers DC electrical power, energy billing, Joule heating calorimetry, electromechanical hoist efficiency, and electrochemical or direct-conversion power sources (Worked Example 4).
> - **Section 4** treats electrostatics, Coulomb's law, dielectric confinement, series and parallel capacitors, stored electric energy, and first-order RC and RL transients (Worked Example 5).
> - **Section 5** covers magnetic field lines, magnetic flux and flux density, magnetic circuits, ferromagnetic hysteresis, Faraday's and Lenz's laws, and inductance (Worked Example 6).
> - **Section 6** develops single-phase AC sinusoids, RMS and average values, phasors, complex impedance, the AC power triangle, shunt-capacitor power factor correction, and RLC resonance (Worked Example 7).
> - **Section 7** covers balanced three-phase Wye ($Y$) and Delta ($\Delta$) circuits, line-to-phase conversions, three-phase power, and the two-wattmeter method (Worked Example 8).
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** B.L. Theraja & A.K. Theraja, *A Textbook of Electrical Technology, Volume I: Basic Electrical Engineering* (S. Chand, 23rd ed.), cited by chapter and book page as *(Theraja Ch. n, p. x)*; and AERC Review Handout, Day 24, cited as *(AERC Day 24, p. 5)*.

**How to read this pack.** Sections 1 through 3 establish DC circuit fundamentals, energy conversion, and power sources. Sections 4 and 5 introduce electric and magnetic field storage elements (capacitors and inductors) and transient behavior. Sections 6 and 7 extend circuit analysis to steady-state single-phase and three-phase AC power systems. Work through the eight examples in order because later AC and three-phase calculations reuse Ohm's law, KCL, KVL, and the power relations introduced in Sections 1 through 3.

**Assumed background.** Linear and simultaneous algebraic equations from [[Algebra and Equations]], and SI prefixes, dimensional analysis, and unit conversions from [[Units, Dimensions, Conversions, and Measurement]]. Semiconductor devices and instrumentation continue in [[Electronics & instrumentation devices]]; rotating electrical machines and transformers continue in [[DC & AC machinery]]; and dynamic system modeling continues in [[Control systems]].

## 1. Charge, current, voltage and resistance

Every electrical circuit moves electric charge through closed conducting paths to transfer energy from a source (a battery, generator, or utility grid) to a load (a heater, lamp, or motor). In a metallic conductor such as copper, loosely bound valence electrons drift under an applied electric field while colliding with lattice ions. Those collisions convert electrical energy into heat and oppose the flow of charge. Four scalar quantities describe that behavior at every element: charge $Q$, current $I$, voltage $V$, and resistance $R$. *(Theraja Ch. 1, pp. 1-4)*

> [!tip] Quick fact
> - **Current** is the rate of charge flow: $1\text{ A} = 1\text{ C/s}$.
> - **Voltage** is the energy required to move $1\text{ C}$ of charge through an element: $1\text{ V} = 1\text{ J/C}$.
> - **Conductance** $G$ is the reciprocal of resistance ($G = 1/R$), measured in **Siemens** ($\text{S}$).

### 1.1 Charge, current and voltage

> [!info] Electric current
> **Electric current** ($I$) is the time rate of flow of electric charge past a cross-section of a conductor.
>
> Conventional current is taken in the direction positive charge would move (from higher to lower potential outside a source), opposite to electron drift in metals.
>
> Formula: $I = \frac{dQ}{dt}$ (for steady DC: $I = \frac{Q}{t}$)
>
> Units: ampere ($\text{A} = \text{C/s}$)
>
> Example: $600\text{ C}$ passing a cross-section in $20\text{ s}$ produces $I = 600 / 20 = 30\text{ A}$.
>
> *(Theraja Ch. 1, pp. 1-2)*

> [!info] Voltage (potential difference)
> **Voltage** ($V$ or $E$) between two points $a$ and $b$ is the work or energy required to move a unit positive charge ($1\text{ C}$) from $a$ to $b$.
>
> A positive voltage drop $V_{ab}$ means point $a$ is at a higher electric potential than point $b$; a negative value indicates a potential rise from $a$ to $b$.
>
> Formula: $V = \frac{dW}{dQ}$ (for steady transfer: $V = \frac{W}{Q}$)
>
> Units: volt ($\text{V} = \text{J/C}$)
>
> Example: moving $2\text{ C}$ with $-30\text{ J}$ of work gives $V_{ab} = -30 / 2 = -15\text{ V}$.
>
> *(Theraja Ch. 1, p. 3)*

### 1.2 Ohm's law, resistance and conductance

Georg Simon Ohm established that for metallic conductors held at constant temperature, the current through an element is directly proportional to the potential difference across its terminals. The proportionality constant is the **resistance** $R$ (or its reciprocal, **conductance** $G$). *(Theraja Ch. 1, pp. 4, 18)*

> [!info] Ohm's law
> **Ohm's law** states that the voltage $v$ across a linear resistor is directly proportional to the current $i$ flowing through it, provided physical conditions such as temperature remain constant.
>
> Formula: $V = IR$, equivalently $I = \frac{V}{R} = GV$
>
> Units: $V$ in volts ($\text{V}$), $I$ in amperes ($\text{A}$), $R$ in ohms ($\Omega = \text{V/A}$), $G$ in siemens ($\text{S} = \Omega^{-1}$)
>
> *(Theraja Ch. 1, pp. 10, 18)*

> [!info] Resistance and conductance
> **Resistance** ($R$) is the physical property of an element that opposes the flow of electric current and dissipates electrical energy as heat. **Conductance** ($G = 1/R$) measures how readily the element conducts current.
>
> Formula: $R = \rho \frac{L}{A}$ and $G = \frac{1}{R} = \sigma \frac{A}{L}$
>
> Units: $R$ in $\Omega$, resistivity $\rho$ in $\Omega\cdot\text{m}$, conductance $G$ in $\text{S}$, conductivity $\sigma = 1/\rho$ in $\text{S/m}$.
>
> *(Theraja Ch. 1, pp. 4-6, 10)*

For a uniform cylindrical wire of diameter $d$ and cross-sectional area $A = \frac{\pi}{4} d^2$, resistance scales directly with length $L$ and inversely with the square of diameter:

$$R = \rho \frac{L}{A} = \frac{4\rho L}{\pi d^2}$$

When comparing two wires of the same material and length, $\rho$ and $L$ cancel:

$$\frac{R_1}{R_2} = \frac{A_2}{A_1} = \left(\frac{d_2}{d_1}\right)^2$$

If a single wire is drawn or stretched to $n$ times its original length at constant volume ($A_1 L_1 = A_2 L_2$), its cross-sectional area shrinks to $A_1 / n$, so its resistance increases by $n^2$. *(Theraja Ch. 1, pp. 5-8)*

### 1.3 Temperature effect on resistance

In pure metals, raising the temperature increases the thermal vibration amplitude of lattice ions, causing more frequent electron collisions and raising resistance nearly linearly over normal operating temperatures ($0^\circ\text{C}$ to $100^\circ\text{C}$). Carbon, electrolytes, and semiconductors behave in the opposite way: heating frees additional charge carriers, so their resistance falls as temperature rises (a **negative temperature coefficient**). *(Theraja Ch. 1, pp. 10-12)*

> [!info] Temperature coefficient of resistance
> The **temperature coefficient of resistance** ($\alpha_1$) at a reference temperature $T_1$ is the fractional change in resistance per degree Celsius rise in temperature above $T_1$.
>
> Formula: $R_2 = R_1\left[1 + \alpha_1 (T_2 - T_1)\right]$
>
> Units: $^\circ\text{C}^{-1}$ (or $\text{K}^{-1}$)
>
> *(Theraja Ch. 1, pp. 10-11)*

Because the linear $R$–$T$ plot of annealed copper extrapolates to zero resistance at an inferred absolute temperature of $T_0 = -234.5^\circ\text{C}$, the resistance ratio between any two temperatures $T_1$ and $T_2$ (in $^\circ\text{C}$) satisfies:

$$\frac{R_2}{R_1} = \frac{234.5 + T_2}{234.5 + T_1}, \qquad \alpha_T = \frac{1}{234.5 + T}$$

At $T = 20^\circ\text{C}$, this gives $\alpha_{20} = 1 / 254.5 = 0.00393\ ^\circ\text{C}^{-1}$. *(Theraja Ch. 1, pp. 11-12)*

| Material | Resistivity $\rho$ at $20^\circ\text{C}$ ($\times 10^{-8}\ \Omega\cdot\text{m}$) | Temp. Coefficient $\alpha_{20}$ ($^\circ\text{C}^{-1}$) | Typical Application |
|---|---|---|---|
| Silver | $1.64$ | $0.0038$ | Switch contacts, precision conductors |
| Copper (annealed) | $1.72$ | $0.00393$ | Power cables, motor and transformer windings |
| Aluminum (commercial) | $2.80$ | $0.00403$ | Overhead transmission lines, busbars |
| Tungsten | $5.50$ | $0.0045$ | Lamp filaments, high-temperature heaters |
| German silver | $20.2$ | $0.0004$ | Precision wire-wound resistors |
| Nichrome | $108.5$ | $0.0004$ | Heating elements (high $\rho$, oxidation resistant) |
| Carbon | $3000\text{ to }7000$ | $-0.0005$ | Motor brushes, carbon-composition resistors |

*Table 1.1: Resistivities and temperature coefficients of common electrical materials at $20^\circ\text{C}$. (Theraja Ch. 1, Table 1.2, p. 6)*

![[bee-01-ohms-law-and-resistance-temp.webp|480]]
*Figure 1.1: (a) Linear ohmic vs. non-ohmic $I$–$V$ characteristics, where the slope of a linear resistor equals conductance $G = 1/R$; (b) linear resistance-temperature behavior of annealed copper showing the inferred zero-resistance intercept at $-234.5^\circ\text{C}$ (Worked Example 1d). (Theraja Ch. 1, Figs. 1.6-1.7, p. 11)*

> [!example] Worked Example 1. Charge, voltage, wire diameter scaling and temperature rise
> **(a)** How long must a current of $5.0\text{ A}$ pass through a $10\ \Omega$ resistor until a charge of $1200\text{ C}$ passes through?
> **(b)** Find the voltage drop required to move $2\text{ C}$ of charge from point $a$ to point $b$ if $-30\text{ J}$ of energy is required.
> **(c)** Two wires of the same length and material have resistances of $10\ \Omega$ (wire A) and $8\ \Omega$ (wire B). If the diameter of wire A is $5\text{ mm}$, find the diameter of wire B.
> **(d)** An annealed copper motor winding has a resistance of $40.0\ \Omega$ at $20^\circ\text{C}$. Find its resistance at an operating temperature of $75^\circ\text{C}$.
> *(Theraja Ch. 1, pp. 2-12; AERC Day 24, p. 5)*
>
> **Basis:** Steady DC current; uniform circular wires; annealed copper with inferred zero-resistance temperature $T_0 = -234.5^\circ\text{C}$.
>
> **(a) Time for charge transfer**
> $t = \frac{Q}{I}$
> $t = \frac{1200\text{ C}}{5.0\text{ C/s}} = 240\text{ s}$
> $t = \frac{240\text{ s}}{60\text{ s/min}} = 4.00\text{ min}$
>
> **(b) Voltage drop**
> $V_{ab} = \frac{W}{Q}$
> $V_{ab} = \frac{-30\text{ J}}{2\text{ C}} = -15\text{ V}$
>
> **(c) Wire diameter scaling**
> $\frac{R_A}{R_B} = \left(\frac{d_B}{d_A}\right)^2 \implies d_B = d_A \sqrt{\frac{R_A}{R_B}}$
> $d_B = (5\text{ mm}) \sqrt{\frac{10\ \Omega}{8\ \Omega}} = (5\text{ mm})(1.11803) = 5.59\text{ mm}$
>
> **(d) Winding resistance at $75^\circ\text{C}$**
> $R_2 = R_1 \left(\frac{234.5 + T_2}{234.5 + T_1}\right)$
> $R_2 = (40.0\ \Omega) \left(\frac{234.5 + 75}{234.5 + 20}\right) = (40.0\ \Omega) \left(\frac{309.5}{254.5}\right) = 48.64\ \Omega$
>
> > [!success] Answer
> > (a) $t = 4.00\text{ min}$ ($240\text{ s}$); (b) $V_{ab} = -15\text{ V}$; (c) $d_B = 5.59\text{ mm}$; (d) $R_2 = 48.64\ \Omega$.

In part (a), the $10\ \Omega$ resistance is extra data that does not enter $t = Q/I$. In part (c), the lower-resistance wire must have the larger cross-sectional area, so $d_B > d_A$ confirms the square-root ratio is not inverted.

## 2. DC circuit laws and network theorems

Ohm's law applies to one resistor at a time. To analyze an interconnected circuit containing multiple branches and sources, we add two topological conservation laws established by Gustav Kirchhoff: conservation of electric charge at every junction and conservation of energy around every closed loop. *(Theraja Ch. 2, pp. 51-54)*

> [!tip] Quick fact
> - **KCL** (conservation of charge): algebraic sum of currents at any node is zero ($\sum I_{\text{in}} = \sum I_{\text{out}}$).
> - **KVL** (conservation of energy): algebraic sum of voltages around any closed loop is zero ($\sum V = 0$).
> - **Maximum Power Transfer** occurs when $R_L = R_{\text{th}}$, giving $P_{\max} = \frac{V_{\text{th}}^2}{4 R_{\text{th}}}$ at exactly $50\%$ efficiency.

### 2.1 Kirchhoff's laws

> [!info] Kirchhoff's Current Law (KCL)
> **Kirchhoff's Current Law** states that the algebraic sum of all currents entering a node (or any closed boundary) is zero at any instant.
>
> Charge cannot accumulate at an ideal junction, so the total current arriving at a node must equal the total current leaving it.
>
> Formula: $\sum I_{\text{entering}} = \sum I_{\text{leaving}}$ or $\sum_{k=1}^{n} I_k = 0$
>
> *(Theraja Ch. 2, p. 52)*

> [!info] Kirchhoff's Voltage Law (KVL)
> **Kirchhoff's Voltage Law** states that the algebraic sum of all voltages (emf rises and $IR$ drops) around any closed path (loop) in a circuit is zero.
>
> Because electric potential is single-valued, a unit charge traversing any closed loop and returning to its starting node experiences zero net energy change.
>
> Formula: $\sum V_{\text{rises}} = \sum V_{\text{drops}}$ or $\sum_{k=1}^{m} V_k = 0$
>
> *(Theraja Ch. 2, pp. 52-53)*

### 2.2 Series, parallel, dividers and internal resistance

- **Series resistors** carry the **same current** $I$, and their voltages add: $R_{\text{eq}} = R_1 + R_2 + \dots + R_n$.
- **Parallel resistors** share the **same voltage** $V$, and their currents add: $\frac{1}{R_{\text{eq}}} = \frac{1}{R_1} + \frac{1}{R_2} + \dots + \frac{1}{R_n}$. For two resistors in parallel, $R_{\text{eq}} = \frac{R_1 R_2}{R_1 + R_2}$ (always smaller than the smallest branch resistor).
- **Voltage Divider Rule** (series branches across $V_s$): the voltage across resistor $R_k$ is proportional to its own resistance:

$$V_k = V_s \frac{R_k}{R_1 + R_2 + \dots + R_n}$$

- **Current Divider Rule** (two parallel resistors $R_1$ and $R_2$ fed by total current $I_T$): the current through $R_1$ is proportional to the **opposite** resistance:

$$I_1 = I_T \frac{R_2}{R_1 + R_2}, \qquad I_2 = I_T \frac{R_1}{R_1 + R_2}$$

- **Real voltage source (internal resistance $r$):** A practical battery with open-circuit emf $E$ and internal resistance $r$ driving a load $R_L$ delivers current $I = \frac{E}{R_L + r}$ and terminal voltage $V_t = E - Ir = I R_L$. *(Theraja Ch. 1, pp. 18-31)*

> [!example] Worked Example 2. Voltage divider, series-parallel reduction and battery internal resistance
> **(a)** Two resistors of $2\ \Omega$ and $10\ \Omega$ are connected in series across a $440\text{ V}$ source. Find the voltage across the $2\ \Omega$ resistor.
> **(b)** Resistors of $7\ \Omega$ and $11\ \Omega$ are connected in parallel, and this combination is connected in series with a $15\ \Omega$ resistor across a $110\text{ V}$ DC supply. Find the total equivalent resistance, the total current, and the current in the $7\ \Omega$ branch.
> **(c)** A battery having an emf of $1.5\text{ V}$ and internal resistance of $0.2\ \Omega$ is connected across a $300\ \Omega$ load resistor. Find the circuit current and terminal voltage.
> *(Theraja Ch. 1, pp. 19-31)*
>
> **Basis:** Linear resistive DC circuits at constant temperature.
>
> **(a) Voltage across the $2\ \Omega$ resistor**
> $V_1 = V_s \frac{R_1}{R_1 + R_2}$
> $V_1 = (440\text{ V}) \frac{2\ \Omega}{2\ \Omega + 10\ \Omega} = (440\text{ V}) \left(\frac{2}{12}\right) = 73.33\text{ V}$
>
> **(b) Series-parallel network**
> $R_{\text{par}} = \frac{R_1 R_2}{R_1 + R_2} = \frac{(7\ \Omega)(11\ \Omega)}{7\ \Omega + 11\ \Omega} = \frac{77}{18} = 4.2778\ \Omega$
> $R_{\text{eq}} = R_{\text{par}} + R_3 = 4.2778\ \Omega + 15\ \Omega = 19.2778\ \Omega$
> $I_T = \frac{V_s}{R_{\text{eq}}} = \frac{110\text{ V}}{19.2778\ \Omega} = 5.7061\text{ A}$
> $I_7 = I_T \frac{11\ \Omega}{7\ \Omega + 11\ \Omega} = (5.7061\text{ A}) \left(\frac{11}{18}\right) = 3.4870\text{ A}$
>
> **(c) Battery circuit**
> $I = \frac{E}{R_L + r} = \frac{1.5\text{ V}}{300\ \Omega + 0.2\ \Omega} = \frac{1.5\text{ V}}{300.2\ \Omega} = 0.004997\text{ A} = 4.997\text{ mA}$
> $V_t = I R_L = (0.0049967\text{ A})(300\ \Omega) = 1.499\text{ V}$
>
> > [!success] Answer
> > (a) $V_1 = 73.33\text{ V}$; (b) $R_{\text{eq}} = 19.28\ \Omega$, $I_T = 5.71\text{ A}$, $I_7 = 3.49\text{ A}$; (c) $I = 0.004997\text{ A}$ ($4.997\text{ mA}$), $V_t = 1.499\text{ V}$.

### 2.3 Wye-Delta ($Y$-$\Delta$) transformation

Bridge networks often contain three-terminal resistor groups that are neither in series nor in parallel. Replacing a **Delta ($\Delta$)** triangle ($R_a$ opposite node 1, $R_b$ opposite node 2, $R_c$ opposite node 3) with an electrically equivalent **Wye ($Y$)** star ($R_1, R_2, R_3$ connected to a neutral node $N$) reduces the bridge into series-parallel branches. *(Theraja Ch. 2, pp. 137-140)*

- **Delta to Wye ($\Delta \to Y$):** Each Wye branch equals the product of the two adjacent Delta resistors divided by the sum of all three Delta resistors:

$$R_1 = \frac{R_b R_c}{R_a + R_b + R_c}, \qquad R_2 = \frac{R_a R_c}{R_a + R_b + R_c}, \qquad R_3 = \frac{R_a R_b}{R_a + R_b + R_c}$$

- **Wye to Delta ($Y \to \Delta$):** Each Delta branch equals the sum of all pairwise Wye products divided by the **opposite** Wye resistor:

$$R_a = \frac{R_1 R_2 + R_2 R_3 + R_3 R_1}{R_1}, \qquad R_b = \frac{R_1 R_2 + R_2 R_3 + R_3 R_1}{R_2}, \qquad R_c = \frac{R_1 R_2 + R_2 R_3 + R_3 R_1}{R_3}$$

For **three identical resistors**, $R_\Delta = 3 R_Y$ and $R_Y = R_\Delta / 3$.

### 2.4 Systematic analysis and network theorems

When a network has multiple independent sources or cannot be reduced by inspection, five tools solve it systematically:

1. **Nodal analysis:** Pick one reference (ground) node, assign voltages $V_1, V_2, \dots$ to the remaining non-reference nodes, and write KCL at each node in terms of $(V_i - V_j)/R$. Best when the circuit has few nodes or many current sources. *(Theraja Ch. 2, pp. 67-71)*
2. **Mesh analysis:** Assign a clockwise loop current $I_1, I_2, \dots$ to each independent window (mesh) of a planar circuit and write KVL around each mesh. Best when the circuit has few loops or mostly voltage sources. *(Theraja Ch. 2, pp. 62-66)*
3. **Superposition theorem:** In any **linear** network with multiple independent sources, the current or voltage in any branch equals the algebraic sum of the responses caused by each independent source acting alone while all other independent voltage sources are replaced by **short circuits** ($V = 0$) and all other independent current sources are replaced by **open circuits** ($I = 0$). Superposition does **not** apply directly to power because $P = I^2 R$ is nonlinear. *(Theraja Ch. 2, pp. 80-83)*
4. **Source transformation:** A voltage source $V_s$ in series with $R_s$ is externally equivalent to a current source $I_s = V_s / R_s$ in parallel with the same $R_s$.
5. **Thevenin's and Norton's theorems:** Any linear two-terminal network can be replaced at terminals $a$–$b$ by a single voltage source $V_{\text{th}}$ (the open-circuit voltage $V_{ab,\text{oc}}$) in series with $R_{\text{th}}$ (the equivalent resistance seen into $a$–$b$ with all independent sources killed), or equivalently by a Norton current source $I_N = V_{\text{th}} / R_{\text{th}}$ (the short-circuit current $I_{\text{sc}}$) in parallel with $R_N = R_{\text{th}}$. *(Theraja Ch. 2, pp. 87-105)*

> [!info] Maximum Power Transfer Theorem
> A linear DC network with Thevenin equivalent $(V_{\text{th}}, R_{\text{th}})$ delivers **maximum power** to a variable resistive load $R_L$ when the load resistance equals the Thevenin resistance of the network.
>
> Setting $\frac{d}{dR_L}\left[\frac{V_{\text{th}}^2 R_L}{(R_{\text{th}} + R_L)^2}\right] = 0$ yields $R_L = R_{\text{th}}$. Half of the source power is dissipated inside $R_{\text{th}}$, so efficiency at maximum power transfer is exactly $50\%$.
>
> Formula: $R_L = R_{\text{th}}$ and $P_{\max} = \frac{V_{\text{th}}^2}{4 R_{\text{th}}}$
>
> *(Theraja Ch. 2, pp. 119-121)*

![[bee-02-dc-network-thevenin-wye-delta.webp|480]]
*Figure 2.1: (a) Wye ($Y$) and Delta ($\Delta$) resistor equivalence; (b) load power $P_L$ and efficiency $\eta$ versus load resistance $R_L$ for Worked Example 3 ($V_{\text{th}} = 16\text{ V}$, $R_{\text{th}} = 8\ \Omega$); the curve peaks at $R_L = R_{\text{th}}$ where $\eta = 50\%$. (Theraja Ch. 2, pp. 119-140)*

> [!example] Worked Example 3. Thevenin equivalent and maximum power transfer
> A $24\text{ V}$ ideal DC source feeds a $6\ \Omega$ resistor connected to node $A$. A $12\ \Omega$ resistor connects node $A$ to ground (terminal $b$), and a $4\ \Omega$ resistor connects node $A$ to output terminal $a$. A load resistor $R_L$ is connected across terminals $a$–$b$.
> **(a)** Find the Thevenin equivalent circuit $(V_{\text{th}}, R_{\text{th}})$ seen by the load.
> **(b)** Determine the load current and load power when $R_L = 12\ \Omega$.
> **(c)** Find the value of $R_L$ that extracts maximum power and compute $P_{\max}$.
> *(Theraja Ch. 2, pp. 87-95, 119-121)*
>
> **Basis:** Linear resistive DC network; ideal independent voltage source.
>
> **(a) Thevenin voltage $V_{\text{th}}$ and resistance $R_{\text{th}}$**
> Remove $R_L$. With terminals $a$–$b$ open, no current flows through the $4\ \Omega$ resistor, so $V_{\text{th}}$ equals the voltage at node $A$:
> $V_{\text{th}} = (24\text{ V}) \frac{12\ \Omega}{6\ \Omega + 12\ \Omega} = (24\text{ V}) \left(\frac{12}{18}\right) = 16.00\text{ V}$
>
> Short the $24\text{ V}$ source to find $R_{\text{th}}$ looking into $a$–$b$ ($6\ \Omega$ is in parallel with $12\ \Omega$, and that combination is in series with $4\ \Omega$):
> $R_{\text{th}} = \frac{(6\ \Omega)(12\ \Omega)}{6\ \Omega + 12\ \Omega} + 4\ \Omega = 4.00\ \Omega + 4\ \Omega = 8.00\ \Omega$
>
> **(b) Load current and power at $R_L = 12\ \Omega$**
> $I_L = \frac{V_{\text{th}}}{R_{\text{th}} + R_L} = \frac{16.00\text{ V}}{8.00\ \Omega + 12\ \Omega} = 0.800\text{ A}$
> $P_L = I_L^2 R_L = (0.800\text{ A})^2 (12\ \Omega) = 7.68\text{ W}$
>
> **(c) Maximum power transfer**
> $R_{L,\text{opt}} = R_{\text{th}} = 8.00\ \Omega$
> $P_{\max} = \frac{V_{\text{th}}^2}{4 R_{\text{th}}} = \frac{(16.00\text{ V})^2}{4(8.00\ \Omega)} = \frac{256}{32} = 8.00\text{ W}$
>
> > [!success] Answer
> > (a) $V_{\text{th}} = 16.00\text{ V}$, $R_{\text{th}} = 8.00\ \Omega$; (b) $I_L = 0.800\text{ A}$, $P_L = 7.68\text{ W}$; (c) $R_{L,\text{opt}} = 8.00\ \Omega$, $P_{\max} = 8.00\text{ W}$.

## 3. Electrical power, energy and electrochemical sources

Electrical circuits interface with mechanical and thermal systems through power and energy. When a current $I$ passes through a voltage drop $V$, charge moves at rate $I = Q/t$ and transfers energy $W = QV = VIt$ in time $t$. Dividing by time gives the electrical power $P$. *(Theraja Ch. 3, pp. 175-182)*

> [!tip] Quick fact
> - **DC Power:** $P = VI = I^2 R = \frac{V^2}{R}$ (in watts, $\text{W} = \text{J/s}$). Electrical horsepower conversion: $1\text{ hp} = 746\text{ W}$.[^hp-conv]
> - **Electric meter:** A utility watt-hour meter on a home or building measures **electrical energy** converted over the billing period ($1\text{ kWh} = 3.6\text{ MJ}$).
> - **Joule's law of heating:** Electrical energy dissipated in a resistor equals thermal energy $Q_{\text{heat}} = I^2 R t = m c_p \Delta T$ (in joules).
> - **System load:** The simultaneous demand of all customers required at a specified point in an electric power system is called the **load**.

### 3.1 Electrical power, energy and electromechanical conversion

> [!info] Electrical power and energy
> **Electrical power** ($P$) is the rate at which electrical energy is supplied by a source or absorbed by a load. **Electrical energy** ($W$) is the integral of power over time.
>
> Formulas: $P = VI = I^2 R = \frac{V^2}{R} = \frac{QV}{t}$ and $W = Pt = VIt = I^2 Rt$
>
> Units: $P$ in watts ($\text{W}$), kilowatts ($\text{kW}$), or horsepower ($1\text{ hp} = 746\text{ W}$); $W$ in joules ($\text{J}$) or kilowatt-hours ($1\text{ kWh} = 3.6 \times 10^6\text{ J}$).
>
> *(Theraja Ch. 3, pp. 175-177)*

In an electric heater or kettle with thermal efficiency $\eta_{\text{th}}$, the electrical energy input $I^2 R t$ warms a mass $m$ of water (specific heat $c_p = 4.187\text{ kJ/(kg}\cdot\text{K)}$) by $\Delta T$:

$$\eta_{\text{th}} I^2 R t = m c_p \Delta T$$

In an electric hoist or motor lifting a mass $m$ at steady vertical velocity $v$, the mechanical output power is $P_{\text{out}} = Fv = mgv$ (in watts, with $g = 9.81\text{ m/s}^2$), the electrical input power is $P_{\text{in}} = VI$, and the overall efficiency is $\eta = P_{\text{out}} / P_{\text{in}}$. *(Theraja Ch. 3, pp. 178-181)*

### 3.2 Electrochemical and direct-conversion power sources

Mechanical engineers encounter non-rotating electrical power sources in backup batteries, instrumentation, and off-grid power systems. *(Theraja Ch. 9, pp. 339-370)*

- **Primary cells** convert chemical energy to electrical energy irreversibly and are discarded once exhausted. Examples include dry carbon-zinc (Leclanche), alkaline, and **mercury-oxide** cells.
- **Secondary cells** (storage batteries) are rechargeable by reversing the chemical reaction with an external charging current. Examples include **lead-acid** (electrolyte: dilute $\text{H}_2\text{SO}_4$), nickel-cadmium (Ni-Cd), and lithium-ion batteries.
- **Battery testing and storage behavior:** The state of charge of a lead-acid battery is checked with a **hydrometer**, which measures the specific gravity of the sulfuric acid electrolyte (roughly $1.26\text{ to }1.28$ when fully charged and drops toward $1.12$ when discharged). When not in use in dry weather, an automobile lead-acid battery experiences a **self-discharge of about $0.5\%$ to $1\%$ per day**. The **turnaround (round-trip) efficiency** of a utility battery energy storage system is approximately **$75\%$**. *(Theraja Ch. 9, pp. 345-358)*
- **Direct energy conversion devices:**
  - **Fuel cell:** converts **chemical energy directly into electrical energy** continuously as fuel (such as hydrogen) and oxidant are supplied.
  - **Photovoltaic (solar) cell:** generates a DC voltage directly from **incident light** (typically in the visible spectrum) via the photovoltaic effect.
  - **Thermionic converter (thermionic generator):** converts **heat directly into electrical energy** by boiling electrons off a heated cathode (thermionic emission) across a small gap to a cooler anode.
- **Spark discharge voltage:** Creating an electric spark across a practical air gap (such as an engine spark plug) requires a high breakdown voltage on the order of **$5{,}000\text{ to }25{,}000\text{ V}$** (air dielectric strength is roughly $30\text{ kV/cm}$ at atmospheric pressure).[^spark-v]

![[bee-07-power-energy-and-sources.webp|480]]
*Figure 3.1: (a) Electromechanical power flow for the DC hoist motor in Worked Example 4d; (b) lead-acid battery electrolyte specific gravity versus state of charge measured by a hydrometer. (Theraja Ch. 3, p. 180; Ch. 9, p. 350)*

> [!example] Worked Example 4. Charge power, Joule heating calorimetry and hoist motor efficiency
> **(a)** What power in $\text{kW}$ is required to transfer $97{,}000\text{ C}$ of charge through a potential rise of $50\text{ V}$ in $1\text{ hour}$?
> **(b)** A current of $7\text{ A}$ passes through a $12\ \Omega$ resistor. Find the power dissipated in horsepower.
> **(c)** What steady current must flow for $3\text{ hours}$ through a $50\ \Omega$ heater (assuming $100\%$ heat transfer) to raise $1.0\text{ kg}$ of water from the freezing point ($0^\circ\text{C}$) to the boiling point ($100^\circ\text{C}$)?
> **(d)** A DC hoist motor draws $12\text{ A}$ from $240\text{ V}$ mains while lifting a $1{,}000\text{ kg}$ load at $0.25\text{ m/s}$. Find the electrical power input, mechanical output power, and overall efficiency.
> *(Theraja Ch. 3, pp. 176-181)*
>
> **Basis:** Steady DC operation; $1\text{ hp} = 746\text{ W}$; water $c_p = 4.187\text{ kJ/(kg}\cdot\text{K)}$; $g = 9.81\text{ m/s}^2$.
>
> **(a) Power from charge transfer**
> $P = \frac{QV}{t}$
> $P = \frac{(97{,}000\text{ C})(50\text{ V})}{3600\text{ s}} = \frac{4{,}850{,}000\text{ J}}{3600\text{ s}} = 1347.2\text{ W} = 1.35\text{ kW}$
>
> **(b) Resistive power in horsepower**
> $P = I^2 R = (7\text{ A})^2 (12\ \Omega) = 588\text{ W}$
> $P_{\text{hp}} = \frac{588\text{ W}}{746\text{ W/hp}} = 0.788\text{ hp}$
>
> **(c) Current for Joule heating of water**
> $Q_{\text{heat}} = m c_p \Delta T = (1.0\text{ kg})(4187\text{ J/(kg}\cdot\text{K)})(100\text{ K}) = 418{,}700\text{ J}$
> $I^2 R t = Q_{\text{heat}} \implies I = \sqrt{\frac{Q_{\text{heat}}}{R t}}$
> $I = \sqrt{\frac{418{,}700\text{ J}}{(50\ \Omega)(3 \times 3600\text{ s})}} = \sqrt{\frac{418{,}700}{540{,}000}} = \sqrt{0.77537} = 0.881\text{ A}$
>
> **(d) Hoist motor power and efficiency**
> $P_{\text{in}} = VI = (240\text{ V})(12\text{ A}) = 2{,}880\text{ W}$
> $P_{\text{out}} = mgv = (1{,}000\text{ kg})(9.81\text{ m/s}^2)(0.25\text{ m/s}) = 2{,}452.5\text{ W}$
> $\eta = \frac{P_{\text{out}}}{P_{\text{in}}} \times 100\% = \frac{2{,}452.5\text{ W}}{2{,}880\text{ W}} \times 100\% = 85.16\%$
>
> > [!success] Answer
> > (a) $P = 1.35\text{ kW}$ ($1.3\text{ kW}$ to two figures); (b) $P = 0.788\text{ hp}$ ($0.79\text{ hp}$); (c) $I = 0.881\text{ A}$; (d) $P_{\text{in}} = 2{,}880\text{ W}$, $P_{\text{out}} = 2{,}452.5\text{ W}$, $\eta = 85.16\%$.

## 4. Electrostatics, capacitance and RC transients

Resistors only dissipate energy. A **capacitor** stores energy reversibly in an **electric field** created between two conducting plates separated by an insulating **dielectric**. Understanding capacitance begins with the electrostatic force between stationary charges and the behavior of dielectrics. *(Theraja Ch. 4, pp. 189-196; Ch. 5, pp. 213-225)*

> [!tip] Quick fact
> - **Coulomb's Law:** $F = \frac{q_1 q_2}{4\pi \varepsilon_0 \varepsilon_r d^2}$, with $\frac{1}{4\pi \varepsilon_0} \approx 8.988 \times 10^9\text{ N}\cdot\text{m}^2/\text{C}^2$ and $\varepsilon_0 = 8.854 \times 10^{-12}\text{ F/m}$.
> - **Dielectric behavior:** Charge placed on a **dielectric** (insulator) stays **confined to the region where it was placed** because free electrons are absent.
> - **Capacitor combinations are opposite to resistors:** capacitors in **parallel add** ($C_{\text{eq}} = C_1 + C_2$); capacitors in **series combine reciprocally** ($\frac{1}{C_{\text{eq}}} = \frac{1}{C_1} + \frac{1}{C_2}$).
> - **RC time constant:** $\tau = RC$ (seconds). In $1\tau$, a charging capacitor reaches **$63.2\%$** of final voltage; steady state is reached in **$5\tau$** ($99.3\%$).

### 4.1 Coulomb's law and dielectrics

> [!info] Coulomb's law
> **Coulomb's law** states that the electrostatic force between two point charges is directly proportional to the product of the magnitudes of the charges and inversely proportional to the square of the distance between them, and inversely proportional to the relative permittivity $\varepsilon_r$ of the surrounding medium.
>
> Formula: $F = \frac{q_1 q_2}{4\pi \varepsilon_0 \varepsilon_r d^2}$
>
> Units: $F$ in newtons ($\text{N}$), $q$ in coulombs ($\text{C}$), $d$ in meters ($\text{m}$), $\varepsilon_0 = 8.854 \times 10^{-12}\text{ F/m}$.
>
> *(Theraja Ch. 4, pp. 190-192)*

On a conductor, excess charge spreads immediately to the outer surface because free electrons repel one another. On a **dielectric** (glass, mica, paper, ceramic, transformer oil), electrons remain tightly bound to their parent atoms, so any charge placed on a dielectric remains **confined to the region where it was deposited**. Inside an applied electric field $E$, those bound charges shift slightly (polarization), opposing the field and multiplying capacitance by the relative permittivity $\varepsilon_r$. *(Theraja Ch. 4, pp. 193-195; Ch. 5, pp. 216-218)*

### 4.2 Capacitance, combinations and stored energy

> [!info] Capacitance
> **Capacitance** ($C$) is the ratio of electric charge stored on either plate of a capacitor to the potential difference between the plates.
>
> For a parallel-plate capacitor of plate area $A$ and separation $d$ filled with dielectric $\varepsilon_r$: $C = \frac{\varepsilon_0 \varepsilon_r A}{d}$. Because $i = dQ/dt$, current only flows when the voltage across the capacitor changes ($i = C \frac{dv}{dt}$). In steady-state DC ($\frac{dv}{dt} = 0$), an ideal capacitor behaves as an **open circuit**.
>
> Formula: $Q = CV$, $i = C \frac{dv}{dt}$, $W = \frac{1}{2}CV^2 = \frac{Q^2}{2C}$
>
> Units: farad ($\text{F} = \text{C/V}$); practical values are in $\mu\text{F}$ ($10^{-6}\text{ F}$), $\text{nF}$ ($10^{-9}\text{ F}$), or $\text{pF}$ ($10^{-12}\text{ F}$).
>
> *(Theraja Ch. 5, pp. 214-224, 240)*

- **Parallel capacitors** share the same voltage $V$, so total charge $Q_T = Q_1 + Q_2 = (C_1 + C_2)V$:

$$C_{\text{eq}} = C_1 + C_2 + \dots + C_n$$

- **Series capacitors** carry the same charge $Q$, so total voltage $V_T = V_1 + V_2 = Q(1/C_1 + 1/C_2)$:

$$\frac{1}{C_{\text{eq}}} = \frac{1}{C_1} + \frac{1}{C_2} + \dots + \frac{1}{C_n} \qquad \left(\text{for two: } C_{\text{eq}} = \frac{C_1 C_2}{C_1 + C_2}\right)$$

### 4.3 First-order RC transients

Because capacitor voltage cannot jump instantaneously (that would require infinite current $i = C\,dv/dt$), switching a DC source $V_s$ onto an uncharged RC series circuit produces an exponential approach to $V_s$ governed by the **time constant** $\tau = RC$:

- **Charging ($v_C(0) = 0$):** $v_C(t) = V_s\left(1 - e^{-t/\tau}\right)$ and $i(t) = \frac{V_s}{R} e^{-t/\tau}$.
- **Discharging ($v_C(0) = V_0$):** $v_C(t) = V_0 e^{-t/\tau}$.

At $t = \tau$, $1 - e^{-1} = 0.6321$ ($63.2\%$ charged) and $e^{-1} = 0.3679$ ($36.8\%$ remaining). By $t = 5\tau$, $1 - e^{-5} = 0.9933$, which engineering practice treats as steady state. *(Theraja Ch. 5, pp. 244-248; Ch. 22, pp. 815-822)*

![[bee-03-rc-rl-transient-response.webp|480]]
*Figure 4.1: Exact charging and discharging voltage curves for a first-order RC circuit ($R = 10\text{ k}\Omega$, $C = 50\ \mu\text{F}$, $\tau = 0.50\text{ s}$, $V_s = 100\text{ V}$) with markers at $1\tau$, $t_{90\%} = 2.303\tau$, and steady state $5\tau$ (Worked Example 5c). (Theraja Ch. 5, pp. 244-248)*

> [!example] Worked Example 5. Coulomb's law, series capacitors and RC charging transient
> **(a)** Two point charges $q_1 = 4\ \mu\text{C}$ and $q_2 = 6\ \mu\text{C}$ are separated by $0.20\text{ m}$. Find the repulsive force between them in air ($\varepsilon_r = 1$) and when immersed in insulating oil ($\varepsilon_r = 2.5$).
> **(b)** The equivalent capacitance of two capacitors $C_1$ and $C_2$ connected in series is $7.3\ \mu\text{F}$. If $C_1 = 9.6\ \mu\text{F}$, find $C_2$ and the total energy stored when $200\text{ V}$ DC is applied across the series pair.
> **(c)** An uncharged $50\ \mu\text{F}$ capacitor is connected in series with a $10\text{ k}\Omega$ resistor across a $100\text{ V}$ DC supply. Find the time constant $\tau$, the capacitor voltage at $t = 1\tau$, and the time required to reach $90\text{ V}$.
> *(Theraja Ch. 4, p. 191; Ch. 5, pp. 221-248)*
>
> **Basis:** Point charges in uniform isotropic media; ideal capacitors and resistor; zero initial charge in (c).
>
> **(a) Electrostatic force**
> $F_{\text{air}} = \frac{q_1 q_2}{4\pi \varepsilon_0 d^2} = (8.98755 \times 10^9\text{ N}\cdot\text{m}^2/\text{C}^2) \frac{(4 \times 10^{-6}\text{ C})(6 \times 10^{-6}\text{ C})}{(0.20\text{ m})^2} = 5.393\text{ N}$
> $F_{\text{oil}} = \frac{F_{\text{air}}}{\varepsilon_r} = \frac{5.3925\text{ N}}{2.5} = 2.157\text{ N}$
>
> **(b) Unknown series capacitor and stored energy**
> $\frac{1}{C_2} = \frac{1}{C_{\text{eq}}} - \frac{1}{C_1} = \frac{1}{7.3\ \mu\text{F}} - \frac{1}{9.6\ \mu\text{F}} = 0.136986 - 0.104167 = 0.032820\ \mu\text{F}^{-1}$
> $C_2 = \frac{1}{0.032820\ \mu\text{F}^{-1}} = 30.47\ \mu\text{F}$
> $W = \frac{1}{2} C_{\text{eq}} V^2 = \frac{1}{2}(7.3 \times 10^{-6}\text{ F})(200\text{ V})^2 = 0.146\text{ J} = 146\text{ mJ}$
>
> **(c) RC charging transient**
> $\tau = RC = (10 \times 10^3\ \Omega)(50 \times 10^{-6}\text{ F}) = 0.500\text{ s}$
> $v_C(\tau) = V_s(1 - e^{-1}) = (100\text{ V})(0.63212) = 63.21\text{ V}$
> $90 = 100(1 - e^{-t/0.500}) \implies e^{-t/0.500} = 0.10 \implies t = -0.500 \ln(0.10) = 1.151\text{ s}$
>
> > [!success] Answer
> > (a) $F_{\text{air}} = 5.39\text{ N}$, $F_{\text{oil}} = 2.16\text{ N}$; (b) $C_2 = 30.5\ \mu\text{F}$, $W = 0.146\text{ J}$; (c) $\tau = 0.500\text{ s}$, $v_C(\tau) = 63.21\text{ V}$, $t_{90\%} = 1.15\text{ s}$.

## 5. Magnetism, magnetic circuits and electromagnetic induction

Moving charges (electric currents) generate magnetic fields, and changing magnetic fields induce voltages in conductors. Every motor, generator, transformer, relay, and solenoid operates on this two-way electromagnetic coupling. *(Theraja Ch. 6, pp. 257-272; Ch. 7, pp. 297-312)*

> [!tip] Quick fact
> - **Tesla ($\text{T}$)** is the SI unit of **magnetic flux density** (also called **magnetic induction** $B$): $1\text{ T} = 1\text{ Wb/m}^2$.
> - **Magnetic field lines** always form continuous closed loops (N to S outside a magnet, S to N inside) and **never cross one another**.
> - **Faraday's law:** $e = -N \frac{d\Phi}{dt}$. The minus sign is **Lenz's law** (induced current opposes the flux change that created it).
> - **Inductor steady-state DC:** Because $v = L \frac{di}{dt}$, an ideal inductor is a **short circuit** to steady DC ($\frac{di}{dt} = 0$).

### 5.1 Magnetic field lines, flux and magnetic circuits

Magnetic field lines map the direction and density of a magnetic field. Four physical properties hold for every magnetic field: (1) lines always form closed continuous loops, (2) outside a magnet they run from north pole to south pole, (3) parallel lines in the same direction repel laterally while tending to shorten along their length, and (4) **magnetic field lines never intersect** (crossing would imply two simultaneous field directions at one point). *(Theraja Ch. 6, pp. 258-259)*

> [!info] Magnetic flux and flux density
> **Magnetic flux** ($\Phi$) is the total magnetic field passing through a given area, measured in **webers** ($\text{Wb}$). **Magnetic flux density** (or **magnetic induction**, $B$) is the flux per unit area perpendicular to the field, measured in **teslas** ($\text{T} = \text{Wb/m}^2$).
>
> Formula: $B = \frac{\Phi}{A}$ and $B = \mu_0 \mu_r H$
>
> Constants: permeability of free space $\mu_0 = 4\pi \times 10^{-7}\text{ H/m}$ (or $\text{T}\cdot\text{m/A}$).
>
> *(Theraja Ch. 6, pp. 260-262)*

A closed iron core wound with a coil of $N$ turns carrying current $I$ obeys a direct **Ohm's law analogy for magnetic circuits**:

$$\mathcal{F} = NI \quad (\text{mmf, in A-t}), \qquad \mathcal{R}_m = \frac{\ell}{\mu_0 \mu_r A} \quad (\text{reluctance, in A-t/Wb}), \qquad \Phi = \frac{\mathcal{F}}{\mathcal{R}_m}$$

| Electric Circuit Quantity | Symbol & Unit | Magnetic Circuit Analog | Symbol & Unit |
|---|---|---|---|
| Electromotive force (emf) | $E$ ($\text{V}$) | Magnetomotive force (mmf) | $\mathcal{F} = NI$ ($\text{A-t}$) |
| Electric current | $I$ ($\text{A}$) | Magnetic flux | $\Phi$ ($\text{Wb}$) |
| Resistance | $R = \rho L / A$ ($\Omega$) | Reluctance | $\mathcal{R}_m = \ell / (\mu_0 \mu_r A)$ ($\text{A-t/Wb}$) |
| Current density | $J = I / A$ ($\text{A/m}^2$) | Flux density | $B = \Phi / A$ ($\text{T}$) |
| Electric field intensity | $E_{\text{field}} = V / L$ ($\text{V/m}$) | Magnetizing force | $H = NI / \ell$ ($\text{A-t/m}$) |

*Table 5.1: Direct analogy between DC electric circuits and magnetic circuits. (Theraja Ch. 6, pp. 266-269)*

### 5.2 Ferromagnetic hysteresis

When a ferromagnetic core (iron or silicon steel) is magnetized by an alternating magnetizing force $H$, the flux density $B$ lags behind $H$ because magnetic domains resist reorientation. Plotting $B$ against $H$ over one full AC cycle traces a closed **hysteresis loop**:

- **Retentivity ($B_r$):** the residual flux density remaining when $H$ is reduced to zero.
- **Coercivity ($H_c$):** the reverse magnetizing force required to bring $B$ back to zero.
- **Hysteresis loss:** the area enclosed by the $B$–$H$ loop equals the energy converted to heat per unit core volume per cycle. Transformer cores use silicon steel with a narrow loop (low $H_c$) to keep losses small; permanent magnets use hard steel or neodymium alloys with high $B_r$ and high $H_c$. *(Theraja Ch. 8, pp. 317-325)*

### 5.3 Electromagnetic induction, inductance and RL transients

> [!info] Faraday's law and Lenz's law
> **Faraday's law** states that the magnitude of the emf induced in a coil of $N$ turns equals the time rate of change of magnetic flux linking the coil. **Lenz's law** states that the polarity of the induced emf always opposes the change in flux (or current) that produces it.
>
> Formula: $e = -N \frac{d\Phi}{dt} = -L \frac{di}{dt}$
>
> *(Theraja Ch. 7, pp. 298-303)*

**Self-inductance** ($L$, measured in **henrys**, $\text{H}$) links flux linkage $N\Phi$ to coil current $I$:

$$L = \frac{N\Phi}{I} = \frac{N^2}{\mathcal{R}_m} = \frac{\mu_0 \mu_r N^2 A}{\ell}$$

Inductors with no mutual coupling combine **exactly like resistors**: in series, $L_{\text{eq}} = L_1 + L_2 + \dots$; in parallel, $\frac{1}{L_{\text{eq}}} = \frac{1}{L_1} + \frac{1}{L_2} + \dots$. An inductor stores magnetic energy $W_L = \frac{1}{2} L I^2$. Because inductor current cannot jump instantaneously, a series RL circuit switched onto a DC supply $V_s$ follows the same first-order exponential curve as an RC circuit, with time constant $\tau = \frac{L}{R}$:

$$i(t) = \frac{V_s}{R}\left(1 - e^{-t/\tau}\right), \qquad \tau = \frac{L}{R}$$

*(Theraja Ch. 7, pp. 304-312; Ch. 22, pp. 823-826)*

![[bee-04-magnetic-circuit-and-bh-loop.webp|480]]
*Figure 5.1: (a) Toroidal iron-core magnetic circuit and its Ohm's law analogy (Worked Example 6); (b) ferromagnetic $B$–$H$ hysteresis loop showing saturation, retentivity ($+B_r$), and coercivity ($-H_c$). (Theraja Ch. 6, pp. 266-269; Ch. 8, p. 318)*

> [!example] Worked Example 6. Magnetic circuit, inductance and induced emf
> A toroidal iron core has a mean magnetic path length $\ell = 0.40\text{ m}$, uniform cross-sectional area $A = 4.0 \times 10^{-4}\text{ m}^2$, and relative permeability $\mu_r = 800$. A coil of $N = 500$ turns carries a DC current $I = 1.2\text{ A}$.
> **(a)** Find the magnetomotive force $\mathcal{F}$, core reluctance $\mathcal{R}_m$, magnetic flux $\Phi$, flux density $B$, and magnetizing force $H$.
> **(b)** Find the coil self-inductance $L$ and stored magnetic energy $W_L$.
> **(c)** If the current is interrupted uniformly to zero in $0.02\text{ s}$, find the average induced emf.
> *(Theraja Ch. 6, pp. 268-271; Ch. 7, pp. 304-311)*
>
> **Basis:** Uniform core with constant $\mu_r = 800$; negligible fringing and leakage flux; $\mu_0 = 4\pi \times 10^{-7}\text{ H/m}$.
>
> **(a) Magnetic circuit quantities**
> $\mathcal{F} = NI = (500\text{ turns})(1.2\text{ A}) = 600\text{ A-t}$
> $\mathcal{R}_m = \frac{\ell}{\mu_0 \mu_r A} = \frac{0.40\text{ m}}{(4\pi \times 10^{-7}\text{ H/m})(800)(4.0 \times 10^{-4}\text{ m}^2)} = 994{,}718\text{ A-t/Wb}$
> $\Phi = \frac{\mathcal{F}}{\mathcal{R}_m} = \frac{600\text{ A-t}}{994{,}718\text{ A-t/Wb}} = 6.032 \times 10^{-4}\text{ Wb} = 0.6032\text{ mWb}$
> $B = \frac{\Phi}{A} = \frac{6.032 \times 10^{-4}\text{ Wb}}{4.0 \times 10^{-4}\text{ m}^2} = 1.508\text{ T}$
> $H = \frac{NI}{\ell} = \frac{600\text{ A-t}}{0.40\text{ m}} = 1{,}500\text{ A-t/m}$
>
> **(b) Inductance and stored energy**
> $L = \frac{N^2}{\mathcal{R}_m} = \frac{(500)^2}{994{,}718\text{ A-t/Wb}} = 0.2513\text{ H}$
> $W_L = \frac{1}{2} L I^2 = \frac{1}{2}(0.2513\text{ H})(1.2\text{ A})^2 = 0.181\text{ J}$
>
> **(c) Average induced emf**
> $e_{\text{avg}} = L \frac{\Delta I}{\Delta t} = (0.2513\text{ H}) \frac{1.2\text{ A}}{0.02\text{ s}} = 15.08\text{ V}$
>
> > [!success] Answer
> > (a) $\mathcal{F} = 600\text{ A-t}$, $\mathcal{R}_m = 9.95 \times 10^5\text{ A-t/Wb}$, $\Phi = 0.603\text{ mWb}$, $B = 1.51\text{ T}$, $H = 1{,}500\text{ A-t/m}$; (b) $L = 0.251\text{ H}$, $W_L = 0.181\text{ J}$; (c) $e_{\text{avg}} = 15.08\text{ V}$.

## 6. Single-phase AC circuits, phasors, power and resonance

Utility grids generate and distribute alternating current (AC) because transformers can step AC voltages up for low-loss transmission and down for safe end use. In the Philippines, standard domestic service is **$220\text{ V}$ (or $230\text{ V}$) at $60\text{ Hz}$**. That nameplate voltage is always the **RMS (effective) value**, not the peak value. *(Theraja Ch. 11, pp. 453-470)*

> [!tip] Quick fact
> - **Domestic $220\text{ V}$ AC mains** is the **RMS value** ($V_m = 220\sqrt{2} = 311.1\text{ V}$ peak).
> - **Sinusoid factors:** $V_{\text{rms}} = \frac{V_m}{\sqrt{2}} = 0.707 V_m$; $V_{\text{avg}} = \frac{2 V_m}{\pi} = 0.637 V_m$; **Form factor** $= 1.11$; **Crest (peak) factor** $= 1.414$.
> - **AC Power:** $P = VI\cos\theta$ ($\text{W}$), $Q = VI\sin\theta$ ($\text{VAR}$), $S = VI$ ($\text{VA}$), and **Power Factor** $\text{PF} = \frac{P}{S} = \cos\theta$.
> - **ELI the ICE man:** In an **inductor** ($L$), voltage **leads** current by $90^\circ$ (lagging PF); in a **capacitor** ($C$), current **leads** voltage by $90^\circ$ (leading PF).

### 6.1 Sinusoids, RMS values and phasors

A sinusoidal voltage with peak amplitude $V_m$, frequency $f$ ($\text{Hz}$), period $T = 1/f$ ($\text{s}$), angular frequency $\omega = 2\pi f$ ($\text{rad/s}$), and phase angle $\phi$ is written:

$$v(t) = V_m \sin(\omega t + \phi)$$

The **RMS (root-mean-square) value** of an AC current is the equivalent steady DC current that dissipates the exact same average heat in a given resistor over one cycle. For any pure sine wave:

$$V_{\text{rms}} = \frac{V_m}{\sqrt{2}} \approx 0.7071 V_m, \qquad V_{\text{avg}} = \frac{2 V_m}{\pi} \approx 0.6366 V_m \quad (\text{half-cycle average})$$

$$\text{Form Factor} = \frac{V_{\text{rms}}}{V_{\text{avg}}} = \frac{\pi}{2\sqrt{2}} \approx 1.11, \qquad \text{Crest (Peak) Factor} = \frac{V_m}{V_{\text{rms}}} = \sqrt{2} \approx 1.414$$

> [!info] Phasor
> A **phasor** is a complex number in polar form associated with a sinusoidal waveform of fixed frequency, whose magnitude equals the **RMS value** (in power engineering) and whose angle equals the phase shift $\phi$ of the waveform.
>
> Converting differential equations in time into algebraic complex numbers lets KCL, KVL, Ohm's law, and Thevenin's theorem apply unchanged to AC circuits.
>
> Formula: $\mathbf{V} = V_{\text{rms}} \angle \phi = V_{\text{rms}}(\cos\phi + j\sin\phi)$
>
> *(Theraja Ch. 11, pp. 471-475; Ch. 12, pp. 497-504)*

### 6.2 Impedance, reactance and admittance

In the phasor domain, resistors, inductors, and capacitors are unified under **complex impedance** $\mathbf{Z} = R + jX$ (ohms):

| Element | Time-Domain Relation | Reactance / Impedance | Phase Relationship |
|---|---|---|---|
| Resistor $R$ | $v = iR$ | $\mathbf{Z}_R = R \angle 0^\circ$ | $V$ and $I$ in phase ($\theta = 0^\circ$) |
| Inductor $L$ | $v = L \frac{di}{dt}$ | $X_L = \omega L = 2\pi f L$, $\mathbf{Z}_L = +jX_L = X_L \angle +90^\circ$ | $V$ leads $I$ by $90^\circ$ (lagging PF) |
| Capacitor $C$ | $i = C \frac{dv}{dt}$ | $X_C = \frac{1}{\omega C} = \frac{1}{2\pi f C}$, $\mathbf{Z}_C = -jX_C = X_C \angle -90^\circ$ | $I$ leads $V$ by $90^\circ$ (leading PF) |

*Table 6.1: Phasor impedance and phase shifts of ideal passive elements. (Theraja Ch. 13, pp. 507-520)*

For a series RLC circuit:

$$\mathbf{Z} = R + j(X_L - X_C), \qquad |\mathbf{Z}| = \sqrt{R^2 + (X_L - X_C)^2}, \qquad \theta = \tan^{-1}\!\left(\frac{X_L - X_C}{R}\right)$$

For parallel branches, **admittance** $\mathbf{Y} = \frac{1}{\mathbf{Z}} = G + jB$ (in siemens, where $G$ is conductance and $B$ is susceptance) adds directly: $\mathbf{Y}_{\text{eq}} = \mathbf{Y}_1 + \mathbf{Y}_2 + \dots$. *(Theraja Ch. 14, pp. 557-568)*

### 6.3 AC power triangle and power factor correction

In an AC circuit with RMS voltage $V$, RMS current $I$, and impedance phase angle $\theta$ (angle by which voltage leads current), energy oscillates between the source and reactive elements ($L$ and $C$) without doing net work, while the resistive part consumes real work. Three power quantities form the right-angled **power triangle**:

- **Real (active or true) power ($P$):** average power doing useful mechanical or thermal work: $P = VI\cos\theta = I^2 R$ (in $\text{W}$ or $\text{kW}$).
- **Reactive power ($Q$):** power oscillating in magnetic/electric fields: $Q = VI\sin\theta = I^2 X$ (in $\text{VAR}$ or $\text{kVAR}$; positive for inductive lagging loads).
- **Apparent power ($S$):** total volt-ampere capacity that transformers and cables must carry: $S = VI = \sqrt{P^2 + Q^2}$ (in $\text{VA}$ or $\text{kVA}$).
- **Power factor ($\text{PF}$):** the ratio of real power to apparent power:

$$\text{PF} = \frac{P}{S} = \frac{P}{VI} = \cos\theta = \frac{R}{Z}$$

Industrial motors are inductive (lagging PF), forcing utilities to deliver excess line current $I = P / (V \cdot \text{PF})$ for the same real power $P$. Connecting a **shunt capacitor** across the load supplies leading reactive power $Q_c$ locally, reducing net reactive power from $Q_1 = P\tan\theta_1$ down to $Q_2 = P\tan\theta_2$ without changing $P$:

$$Q_c = P(\tan\theta_1 - \tan\theta_2), \qquad C_{\text{corr}} = \frac{Q_c}{\omega V^2} = \frac{Q_c}{2\pi f V^2}$$

*(Theraja Ch. 13, pp. 521-528; Ch. 14, pp. 581-588)*

### 6.4 RLC resonance

**Resonance** occurs when inductive and capacitive reactances cancel ($X_L = X_C$); the circuit becomes purely resistive ($\theta = 0^\circ$, $\text{PF} = 1.0$):

$$\omega_0 = \frac{1}{\sqrt{LC}}, \qquad f_0 = \frac{1}{2\pi\sqrt{LC}}$$

- In **series RLC resonance**, impedance reaches its **minimum** ($Z = R$) and current reaches its **maximum** ($I = V/R$). The **quality factor** is $Q_s = \frac{\omega_0 L}{R} = \frac{1}{R}\sqrt{\frac{L}{C}}$, and the half-power bandwidth is $\text{BW} = f_2 - f_1 = \frac{f_0}{Q_s}$.
- In **parallel RLC resonance**, impedance reaches its **maximum** and line current reaches its **minimum**. *(Theraja Ch. 13, pp. 535-545; Ch. 14, pp. 574-580)*

![[bee-05-ac-phasor-impedance-power-triangle.webp|480]]
*Figure 6.1: (a) $220\text{ V}_{\text{rms}}$ AC mains waveform showing peak and half-cycle average values; (b) impedance triangle and (c) power triangle with shunt-capacitor PF correction from $0.769$ to $0.950$ lagging for Worked Example 7. (Theraja Ch. 11, p. 462; Ch. 13, pp. 522-527)*

> [!example] Worked Example 7. Series RLC circuit, AC power triangle, PF correction and resonance
> A single-phase $220\text{ V}$ (RMS), $60\text{ Hz}$ supply feeds a series RLC load with $R = 15\ \Omega$, $L = 80\text{ mH}$, and $C = 150\ \mu\text{F}$.
> **(a)** Find $X_L$, $X_C$, total impedance $\mathbf{Z}$, current $I$, and power factor.
> **(b)** Compute apparent power $S$, real power $P$, and reactive power $Q$.
> **(c)** Find the resonant frequency $f_0$ of this series circuit.
> **(d)** Determine the shunt capacitance $C_{\text{corr}}$ placed across the $220\text{ V}$ terminals to raise the power factor to $0.95$ lagging.
> *(Theraja Ch. 13, pp. 518-538; Ch. 14, pp. 582-586)*
>
> **Basis:** Steady-state sinusoidal $60\text{ Hz}$ AC; RMS phasors; ideal components.
>
> **(a) Reactances, impedance and current**
> $\omega = 2\pi f = 2\pi(60\text{ Hz}) = 376.99\text{ rad/s}$
> $X_L = \omega L = (376.99\text{ rad/s})(0.080\text{ H}) = 30.159\ \Omega$
> $X_C = \frac{1}{\omega C} = \frac{1}{(376.99\text{ rad/s})(150 \times 10^{-6}\text{ F})} = 17.684\ \Omega$
> $X_{\text{net}} = X_L - X_C = 30.159 - 17.684 = 12.475\ \Omega$ (inductive)
> $Z = \sqrt{R^2 + X_{\text{net}}^2} = \sqrt{(15\ \Omega)^2 + (12.475\ \Omega)^2} = \sqrt{225 + 155.63} = 19.510\ \Omega$
> $\theta = \tan^{-1}\!\left(\frac{12.475}{15}\right) = 39.75^\circ$ (lagging)
> $I = \frac{V}{Z} = \frac{220\text{ V}}{19.510\ \Omega} = 11.276\text{ A}$
> $\text{PF} = \cos(39.75^\circ) = 0.7688\text{ lagging}$
>
> **(b) Power triangle**
> $S = VI = (220\text{ V})(11.276\text{ A}) = 2{,}480.8\text{ VA} = 2.48\text{ kVA}$
> $P = S\cos\theta = (2{,}480.8\text{ VA})(0.7688) = 1{,}907.3\text{ W} = 1.91\text{ kW}$
> $Q = S\sin\theta = (2{,}480.8\text{ VA})\sin(39.75^\circ) = 1{,}586.3\text{ VAR} = 1.59\text{ kVAR}$
>
> **(c) Series resonant frequency**
> $f_0 = \frac{1}{2\pi\sqrt{LC}} = \frac{1}{2\pi\sqrt{(0.080\text{ H})(150 \times 10^{-6}\text{ F})}} = \frac{1}{2\pi(0.0034641\text{ s})} = 45.94\text{ Hz}$
>
> **(d) Shunt capacitance for $\text{PF}_2 = 0.95$ lagging**
> $\theta_2 = \cos^{-1}(0.95) = 18.195^\circ \implies Q_2 = P\tan\theta_2 = (1{,}907.3\text{ W})(0.32868) = 626.9\text{ VAR}$
> $Q_c = Q - Q_2 = 1{,}586.3 - 626.9 = 959.4\text{ VAR}$
> $C_{\text{corr}} = \frac{Q_c}{\omega V^2} = \frac{959.4\text{ VAR}}{(376.99\text{ rad/s})(220\text{ V})^2} = 5.258 \times 10^{-5}\text{ F} = 52.58\ \mu\text{F}$
>
> > [!success] Answer
> > (a) $X_L = 30.16\ \Omega$, $X_C = 17.68\ \Omega$, $\mathbf{Z} = 19.51 \angle 39.75^\circ\ \Omega$, $I = 11.28\text{ A}$, $\text{PF} = 0.769$ lagging; (b) $S = 2.48\text{ kVA}$, $P = 1.91\text{ kW}$, $Q = 1.59\text{ kVAR}$; (c) $f_0 = 45.94\text{ Hz}$; (d) $C_{\text{corr}} = 52.6\ \mu\text{F}$.

## 7. Balanced three-phase circuits

Industrial plants, large pumps, chillers, and compressors run on **three-phase AC** rather than single-phase AC because three-phase systems deliver **constant instantaneous total power** (eliminating torque pulsation in motors) and require less conductor copper for the same power and voltage. Three identical sinusoidal voltages of equal RMS magnitude are displaced by $120^\circ$ in phase (positive ABC sequence: $0^\circ$, $-120^\circ$, $+120^\circ$). *(Theraja Ch. 19, pp. 665-680)*

> [!tip] Quick fact
> - **Balanced Wye ($Y$):** $V_L = \sqrt{3}\,V_p$ (line voltage leads phase voltage by $30^\circ$ in ABC sequence) and $I_L = I_p$.
> - **Balanced Delta ($\Delta$):** $V_L = V_p$ and $I_L = \sqrt{3}\,I_p$ (line current lags phase current by $30^\circ$ in ABC sequence).
> - **Balanced three-phase power (both $Y$ and $\Delta$):** $P = \sqrt{3}\,V_L I_L \cos\theta$, $Q = \sqrt{3}\,V_L I_L \sin\theta$, $S = \sqrt{3}\,V_L I_L$, where $\theta$ is the **phase impedance angle** (never the angle between $V_L$ and $I_L$).
> - **Same impedances in $\Delta$ vs. $Y$:** Connecting three identical phase impedances $Z_p$ in Delta across the same line voltage $V_L$ draws **$3$ times the line current and $3$ times the power** of Wye ($P_\Delta = 3 P_Y$).

### 7.1 Wye ($Y$) and Delta ($\Delta$) connections

| Parameter | Balanced Wye ($Y$) | Balanced Delta ($\Delta$) |
|---|---|---|
| Line vs. Phase Voltage | $V_L = \sqrt{3}\,V_p$ | $V_L = V_p$ |
| Line vs. Phase Current | $I_L = I_p$ | $I_L = \sqrt{3}\,I_p$ |
| Phase Current | $I_p = \frac{V_p}{Z_p} = \frac{V_L}{\sqrt{3}\,Z_p}$ | $I_p = \frac{V_p}{Z_p} = \frac{V_L}{Z_p}$ |
| Neutral Wire | Available ($I_N = 0$ when balanced) | None (3-wire system) |
| Total Real Power | $P = 3 V_p I_p \cos\theta = \sqrt{3}\,V_L I_L \cos\theta$ | $P = 3 V_p I_p \cos\theta = \sqrt{3}\,V_L I_L \cos\theta$ |

*Table 7.1: Line and phase relationships for balanced three-phase Wye and Delta loads. (Theraja Ch. 19, pp. 671-682)*

### 7.2 Two-wattmeter method

For any three-wire three-phase load (balanced or unbalanced, Wye or Delta), two wattmeters $W_1$ and $W_2$ connected with their current coils in two lines and potential coils to the third line measure total real power directly:

$$P_T = W_1 + W_2$$

For a **balanced** load with impedance phase angle $\theta$:

$$W_1 = V_L I_L \cos(30^\circ - \theta), \qquad W_2 = V_L I_L \cos(30^\circ + \theta), \qquad \tan\theta = \sqrt{3}\frac{W_1 - W_2}{W_1 + W_2}$$

At unity power factor ($\theta = 0^\circ$), the two meters read equally ($W_1 = W_2$). At $\text{PF} = 0.5$ ($\theta = 60^\circ$), $W_2 = 0$; for lower power factors ($\theta > 60^\circ$), $W_2$ reverses deflection and its magnitude is subtracted from $W_1$. *(Theraja Ch. 19, pp. 700-706)*

![[bee-06-three-phase-wye-delta.webp|480]]
*Figure 7.1: (a) Balanced Wye ($Y$) and Delta ($\Delta$) three-phase load connections; (b) ABC-sequence phasor diagram showing $\mathbf{V}_{AB} = \mathbf{V}_{AN} - \mathbf{V}_{BN} = \sqrt{3}\,V_p \angle +30^\circ$. (Theraja Ch. 19, pp. 672-676)*

> [!example] Worked Example 8. Balanced three-phase Wye and Delta loads
> Three identical coils, each with impedance $\mathbf{Z}_p = 12 + j9\ \Omega$, are connected to a balanced three-phase $400\text{ V}$ (line-to-line), $60\text{ Hz}$ supply. Find the phase voltage, phase current, line current, and total three-phase apparent, real, and reactive power when the coils are connected in **(a) Wye ($Y$)** and **(b) Delta ($\Delta$)**.
> *(Theraja Ch. 19, pp. 680-686)*
>
> **Basis:** Balanced three-phase system; $V_L = 400\text{ V}$ RMS; $\mathbf{Z}_p = 12 + j9\ \Omega$ per phase.
>
> **Phase impedance and power factor**
> $Z_p = \sqrt{(12\ \Omega)^2 + (9\ \Omega)^2} = \sqrt{144 + 81} = 15.00\ \Omega$
> $\cos\theta = \frac{R}{Z_p} = \frac{12}{15} = 0.80\text{ lagging}, \qquad \sin\theta = \frac{X}{Z_p} = \frac{9}{15} = 0.60$
>
> **(a) Wye ($Y$) connection**
> $V_p = \frac{V_L}{\sqrt{3}} = \frac{400\text{ V}}{\sqrt{3}} = 230.94\text{ V}$
> $I_p = I_L = \frac{V_p}{Z_p} = \frac{230.94\text{ V}}{15.00\ \Omega} = 15.396\text{ A}$
> $S_Y = \sqrt{3}\,V_L I_L = \sqrt{3}(400\text{ V})(15.396\text{ A}) = 10{,}667\text{ VA} = 10.67\text{ kVA}$
> $P_Y = S_Y \cos\theta = (10.667\text{ kVA})(0.80) = 8.533\text{ kW}$
> $Q_Y = S_Y \sin\theta = (10.667\text{ kVA})(0.60) = 6.400\text{ kVAR}$
>
> **(b) Delta ($\Delta$) connection**
> $V_p = V_L = 400.0\text{ V}$
> $I_p = \frac{V_p}{Z_p} = \frac{400.0\text{ V}}{15.00\ \Omega} = 26.667\text{ A}$
> $I_L = \sqrt{3}\,I_p = \sqrt{3}(26.667\text{ A}) = 46.188\text{ A}$
> $S_\Delta = \sqrt{3}\,V_L I_L = \sqrt{3}(400\text{ V})(46.188\text{ A}) = 32{,}000\text{ VA} = 32.00\text{ kVA}$
> $P_\Delta = S_\Delta \cos\theta = (32.00\text{ kVA})(0.80) = 25.60\text{ kW}$
> $Q_\Delta = S_\Delta \sin\theta = (32.00\text{ kVA})(0.60) = 19.20\text{ kVAR}$
>
> > [!success] Answer
> > (a) Wye: $V_p = 230.9\text{ V}$, $I_p = I_L = 15.40\text{ A}$, $S_Y = 10.67\text{ kVA}$, $P_Y = 8.53\text{ kW}$, $Q_Y = 6.40\text{ kVAR}$.
> > (b) Delta: $V_p = 400\text{ V}$, $I_p = 26.67\text{ A}$, $I_L = 46.19\text{ A}$, $S_\Delta = 32.00\text{ kVA}$, $P_\Delta = 25.60\text{ kW}$, $Q_\Delta = 19.20\text{ kVAR}$ (exactly $3 \times P_Y$).

## 8. Self-checks

> [!question]- 1. A copper wire of resistance $R$ is drawn through a die until its length doubles at constant volume. What is its new resistance?
> > [!success]- Answer
> > $4R$. Because volume $AL$ is constant, doubling $L$ halves $A$. From $R = \rho L / A$, $R' = \rho(2L)/(A/2) = 4R$.

> [!question]- 2. A $5\ \Omega$ resistor and a $10\ \Omega$ resistor are connected in series, and the pair is connected in parallel across a $15\ \Omega$ resistor. What is the total resistance?
> > [!success]- Answer
> > $7.5\ \Omega$. The series branch totals $5 + 10 = 15\ \Omega$. Two equal $15\ \Omega$ branches in parallel give $15 / 2 = 7.5\ \Omega$.

> [!question]- 3. A resistive appliance consumes $1\text{ kW}$ when connected across a $120\text{ V}$ source. What is its resistance?
> > [!success]- Answer
> > $14.4\ \Omega$. From $P = V^2 / R$, $R = V^2 / P = (120\text{ V})^2 / (1000\text{ W}) = 14{,}400 / 1000 = 14.4\ \Omega$.

> [!question]- 4. Why can you not use the Superposition Theorem to compute total power in a resistor by adding the powers from each source acting alone?
> > [!success]- Answer
> > Power is quadratic ($P = I^2 R$), not linear. If two sources produce currents $I_1$ and $I_2$, total power is $(I_1 + I_2)^2 R = I_1^2 R + I_2^2 R + 2 I_1 I_2 R$, which differs from $P_1 + P_2$ by the cross term $2 I_1 I_2 R$. Superpose currents or voltages first, then compute power once.

> [!question]- 5. Three identical $12\ \mu\text{F}$ capacitors are available. What equivalent capacitance do they give in series versus in parallel?
> > [!success]- Answer
> > Series: $C_{\text{eq}} = 12 / 3 = 4\ \mu\text{F}$. Parallel: $C_{\text{eq}} = 3 \times 12 = 36\ \mu\text{F}$.

> [!question]- 6. A single-phase AC circuit draws $10\text{ A}$ from a $220\text{ V}$ supply and has an apparent power rating of $2{,}500\text{ VA}$ when the real power consumed is $2{,}200\text{ W}$. What is its power factor, and what is the peak value of the $220\text{ V}$ mains voltage?
> > [!success]- Answer
> > $\text{PF} = P / S = 2{,}200 / 2{,}500 = 0.88$ ($88\%$). Peak mains voltage is $V_m = 220\sqrt{2} = 311.1\text{ V}$.

> [!question]- 7. If a balanced three-phase motor winding is switched from Wye ($Y$) to Delta ($\Delta$) on the same $400\text{ V}$ line (as in a Wye-Delta starter), by what factor do the starting line current and power change?
> > [!success]- Answer
> > Both increase by a factor of $3$. In Wye, each phase sees $V_L/\sqrt{3}$, so Wye starting cuts line current to one-third of the full-voltage Delta value.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Charge, current, energy and DC power conversions
- **Spot it:** Givens include coulombs ($Q$), time ($t$ in seconds, minutes, or hours), voltage ($V$), resistance ($R$), and an answer requested in $\text{min}$, $\text{kW}$, or $\text{hp}$.
- **3-Minute Steps:**
  1. Convert time to seconds ($1\text{ min} = 60\text{ s}$, $1\text{ h} = 3600\text{ s}$).
  2. Pick the direct formula: $I = Q/t$, $V = W/Q$, $P = QV/t$, or $P = I^2 R = V^2/R$.
  3. Convert watts to requested output units ($\div 1000$ for $\text{kW}$, $\div 746$ for $\text{hp}$).
- **Traps and conventions:** Ignore extra resistance values when solving $t = Q/I$. Watch signs on $V = W/Q$ (negative work gives negative voltage drop).
- **Sanity check:** $1\text{ hp} \approx 0.75\text{ kW}$, so the numeric value in $\text{hp}$ is always about one-third larger than the value in $\text{kW}$.

### Pattern 2: Wire resistivity, diameter scaling and temperature rise
- **Spot it:** Keywords "same length and material," "resistivity $\rho$," "wire diameter $d$," or resistance at two temperatures $T_1, T_2$.
- **3-Minute Steps:**
  1. For two wires of the same material and length, use $d_2 = d_1\sqrt{R_1 / R_2}$ directly (no need to compute $L$ or $\rho$).
  2. For a single wire with $\rho, L, d$ given, convert $d$ to meters ($1\text{ in} = 0.0254\text{ m}$), compute $A = \frac{\pi}{4} d^2$, then $R = \rho L / A$.
  3. For copper temperature change, use $R_2 / R_1 = (234.5 + T_2) / (234.5 + T_1)$.
- **Traps and conventions:** Never confuse diameter with radius in $A = \pi r^2 = \frac{\pi}{4} d^2$. Lower resistance always corresponds to larger diameter.
- **Sanity check:** Heating copper by $50^\circ\text{C}$ raises its resistance by roughly $20\%$.

### Pattern 3: Series-parallel resistors, dividers and Thevenin equivalents
- **Spot it:** A network of resistors with one voltage source or a request for voltage across one resistor, total resistance, or maximum power to a load $R_L$.
- **3-Minute Steps:**
  1. Reduce innermost parallel or series pairs first; apply $Y$-$\Delta$ only if a bridge prevents direct reduction.
  2. Use $V_k = V_s R_k / R_{\text{tot}}$ for series voltage division and $I_1 = I_T R_2 / (R_1 + R_2)$ for two-branch current division.
  3. For maximum power transfer, remove $R_L$, find $V_{\text{th}} = V_{\text{oc}}$ and $R_{\text{th}}$ (short voltage sources, open current sources), set $R_L = R_{\text{th}}$, and compute $P_{\max} = V_{\text{th}}^2 / (4 R_{\text{th}})$.
- **Traps and conventions:** In the current divider, the **opposite** resistor goes in the numerator. Do not forget internal resistance $r$ in series with a battery emf $E$.
- **Sanity check:** Parallel equivalent resistance must be strictly less than the smallest branch resistor.

### Pattern 4: Joule heating and electromechanical efficiency
- **Spot it:** Heating water (mass $m$, temperature rise $\Delta T$, time $t$) with a resistor $R$, or an electric motor/hoist lifting a mass $m$ at velocity $v$.
- **3-Minute Steps:**
  1. Equate electrical energy to thermal energy: $I^2 R t = m c_p \Delta T$ (use $c_p = 4187\text{ J/(kg}\cdot\text{K)}$ for water and $t$ in seconds).
  2. For hoists or pumps, compute $P_{\text{in}} = VI$ and $P_{\text{out}} = mgv$, then $\eta = P_{\text{out}} / P_{\text{in}}$.
- **Traps and conventions:** Mixing $\text{kJ}$ with $\text{W}$ ($\text{J/s}$) causes a factor-of-$1000$ error. Keep everything in $\text{J}$, $\text{W}$, and $\text{s}$.
- **Sanity check:** Motor efficiency $\eta$ must be strictly less than $100\%$ (typically $75\%$ to $95\%$).

### Pattern 5: Single-phase AC impedance, power triangle and PF correction
- **Spot it:** Supply given in $\text{V}$ and $\text{Hz}$ with $R, L, C$, or a request for $\text{PF}$, $P, Q, S$, resonant frequency $f_0$, or correcting capacitor $C_{\text{corr}}$.
- **3-Minute Steps:**
  1. Compute $\omega = 2\pi f$, $X_L = \omega L$, and $X_C = 1/(\omega C)$.
  2. Compute $Z = \sqrt{R^2 + (X_L - X_C)^2}$, $I = V/Z$, and $\text{PF} = R/Z = \cos\theta$.
  3. For PF correction from $\text{PF}_1$ to $\text{PF}_2$, compute $Q_c = P(\tan\theta_1 - \tan\theta_2)$ and $C_{\text{corr}} = Q_c / (\omega V^2)$.
- **Traps and conventions:** Convert $\text{mH}$ ($10^{-3}$) and $\mu\text{F}$ ($10^{-6}$) before calculating $X_L$ and $X_C$. Remember $P$ stays unchanged when adding an ideal shunt capacitor.
- **Sanity check:** $Z$ must be larger than both $R$ and $|X_L - X_C|$, and $S \ge P$.

### Pattern 6: Balanced three-phase Wye and Delta calculations
- **Spot it:** Keywords "three-phase," "line-to-line voltage," "Wye ($Y$)" or "Delta ($\Delta$)," or two wattmeter readings $W_1, W_2$.
- **3-Minute Steps:**
  1. Identify whether the load is $Y$ ($V_p = V_L / \sqrt{3}$, $I_L = I_p$) or $\Delta$ ($V_p = V_L$, $I_L = \sqrt{3}\,I_p$).
  2. Solve one phase: $I_p = V_p / Z_p$ and $\cos\theta = R_p / Z_p$.
  3. Compute total power using $P = \sqrt{3}\,V_L I_L \cos\theta$ (or $3 I_p^2 R_p$).
- **Traps and conventions:** Never plug $V_L$ into $V_p/Z_p$ for a Wye load without dividing by $\sqrt{3}$. The power factor angle $\theta$ is always the phase impedance angle, not the angle between $V_L$ and $I_L$.
- **Sanity check:** Switching the exact same three impedances from $Y$ to $\Delta$ multiplies both $I_L$ and $P$ by exactly $3$.

## Appendix A. Formula Sheet

| Topic | Equation | Symbols and Units |
|---|---|---|
| Current and voltage | $I = \frac{Q}{t}$, $V = \frac{W}{Q}$ | $I$ ($\text{A}$), $Q$ ($\text{C}$), $t$ ($\text{s}$), $V$ ($\text{V}$), $W$ ($\text{J}$) |
| Ohm's law and conductance | $V = IR$, $G = \frac{1}{R}$ | $R$ ($\Omega$), $G$ ($\text{S}$) |
| Wire resistance | $R = \rho \frac{L}{A} = \frac{4\rho L}{\pi d^2}$ | $\rho$ ($\Omega\cdot\text{m}$), $L$ ($\text{m}$), $A$ ($\text{m}^2$), $d$ ($\text{m}$) |
| Temperature effect | $R_2 = R_1[1 + \alpha_1(T_2 - T_1)]$ | $\alpha_1$ ($^\circ\text{C}^{-1}$); copper: $T_0 = -234.5^\circ\text{C}$ |
| Series / parallel $R$ | $R_s = \sum R_i$, $\frac{1}{R_p} = \sum \frac{1}{R_i}$ | Two parallel: $R_p = \frac{R_1 R_2}{R_1 + R_2}$ |
| Dividers | $V_k = V_s \frac{R_k}{R_{\text{tot}}}$, $I_1 = I_T \frac{R_2}{R_1 + R_2}$ | Series voltage divider; 2-branch current divider |
| Wye-Delta ($Y$-$\Delta$) | $R_1 = \frac{R_b R_c}{\sum R_\Delta}$, $R_a = \frac{\sum R_i R_j}{R_1}$ | Identical resistors: $R_\Delta = 3 R_Y$ |
| Maximum power transfer | $R_L = R_{\text{th}}$, $P_{\max} = \frac{V_{\text{th}}^2}{4 R_{\text{th}}}$ | Efficiency $\eta = 50\%$ at $R_L = R_{\text{th}}$ |
| DC power and heating | $P = VI = I^2 R = \frac{V^2}{R}$, $I^2 R t = m c_p \Delta T$ | $1\text{ hp} = 746\text{ W}$; $1\text{ kWh} = 3.6\text{ MJ}$ |
| Coulomb's law | $F = \frac{q_1 q_2}{4\pi \varepsilon_0 \varepsilon_r d^2}$ | $\varepsilon_0 = 8.854 \times 10^{-12}\text{ F/m}$ |
| Capacitance and energy | $C = \frac{\varepsilon_0 \varepsilon_r A}{d}$, $Q = CV$, $W_C = \frac{1}{2}CV^2$ | Parallel: $C_p = \sum C_i$; Series: $\frac{1}{C_s} = \sum \frac{1}{C_i}$ |
| First-order transients | $\tau_{RC} = RC$, $\tau_{RL} = \frac{L}{R}$ | Charging: $1 - e^{-t/\tau}$; Discharging: $e^{-t/\tau}$ |
| Magnetic circuits | $\mathcal{F} = NI$, $\mathcal{R}_m = \frac{\ell}{\mu_0 \mu_r A}$, $\Phi = \frac{\mathcal{F}}{\mathcal{R}_m}$, $B = \frac{\Phi}{A}$ | $\mu_0 = 4\pi \times 10^{-7}\text{ H/m}$, $B$ ($\text{T}$), $\Phi$ ($\text{Wb}$) |
| Inductance and emf | $e = -N\frac{d\Phi}{dt} = -L\frac{di}{dt}$, $L = \frac{N^2}{\mathcal{R}_m}$, $W_L = \frac{1}{2}LI^2$ | $L$ ($\text{H}$), $W_L$ ($\text{J}$) |
| AC sinusoids | $V_{\text{rms}} = \frac{V_m}{\sqrt{2}}$, $V_{\text{avg}} = \frac{2 V_m}{\pi}$, $\omega = 2\pi f$ | Form factor $= 1.11$; Crest factor $= 1.414$ |
| Impedance and resonance | $X_L = \omega L$, $X_C = \frac{1}{\omega C}$, $Z = \sqrt{R^2 + (X_L - X_C)^2}$ | $f_0 = \frac{1}{2\pi\sqrt{LC}}$, $Q_s = \frac{\omega_0 L}{R}$ |
| Single-phase AC power | $P = VI\cos\theta$, $Q = VI\sin\theta$, $S = VI$ | $\text{PF} = \frac{P}{S} = \cos\theta$, $C_{\text{corr}} = \frac{P(\tan\theta_1 - \tan\theta_2)}{\omega V^2}$ |
| Three-phase power | $P = \sqrt{3}\,V_L I_L \cos\theta$, $S = \sqrt{3}\,V_L I_L$ | $Y$: $V_L = \sqrt{3}V_p, I_L = I_p$; $\Delta$: $V_L = V_p, I_L = \sqrt{3}I_p$ |
| Two-wattmeter method | $P_T = W_1 + W_2$, $\tan\theta = \sqrt{3}\frac{W_1 - W_2}{W_1 + W_2}$ | Valid for balanced 3-wire loads ($\tan\theta$ formula) |

## Appendix B. Board Traps

1. **Capacitor series/parallel formulas are reversed from resistors.** Students often add series capacitors by habit. Series capacitors always yield an equivalent capacitance **smaller** than the smallest capacitor.
2. **Nameplate AC voltages are RMS values.** A $220\text{ V}$ Philippine mains rating means $V_{\text{rms}} = 220\text{ V}$ and $V_m = 311.1\text{ V}$. Do not divide $220\text{ V}$ by $\sqrt{2}$ again when computing power.
3. **Current divider numerator takes the opposite resistor.** For two parallel branches $R_1$ and $R_2$, $I_1 = I_T R_2 / (R_1 + R_2)$. The larger current always enters the smaller resistance.
4. **Superposition cannot add powers directly.** Add branch currents or voltages from each source first, then compute $P = I^2 R$ or $V^2 / R$ once at the end.
5. **Killing sources for Thevenin resistance.** Independent voltage sources become **short circuits** ($V = 0$) and independent current sources become **open circuits** ($I = 0$). Reversing those two gives a wrong $R_{\text{th}}$.
6. **Stretched wire scales resistance by $n^2$, not $n$.** Doubling length at constant volume halves cross-sectional area and increases resistance by a factor of $4$.
7. **Electrical horsepower convention.** Electrical engineering problems use $1\text{ hp} = 746\text{ W}$ (versus $745.7\text{ W}$ in mechanical thermodynamics); use $746\text{ W}$ unless stated otherwise.[^hp-conv]
8. **Joule heating unit mismatch.** Specific heat of water is $4.187\text{ kJ/(kg}\cdot\text{K)} = 4187\text{ J/(kg}\cdot\text{K)}$. Always convert $\text{kJ}$ to $\text{J}$ and hours to seconds before equating to $I^2 R t$.
9. **Conductance unit is Siemens ($\text{S}$), not ohms.** Reciprocal of $\Omega$ is $\text{S}$ (older texts write "mho" or $\mho$).
10. **Magnetic field lines never cross.** Any conceptual statement claiming field lines cross at right angles is false.
11. **Three-phase $\cos\theta$ uses the phase angle, not the line angle.** In $P = \sqrt{3}\,V_L I_L \cos\theta$, $\theta$ is the angle between phase voltage and phase current ($\tan^{-1}(X_p/R_p)$), never the $30^\circ$ shift between $V_L$ and $V_p$.
12. **Electric utility meters measure energy, not power.** A residential meter integrates kW over hours and bills in $\text{kWh}$ (energy).

## Appendix C. Source Index and Figure Specifications

### Source Index

| Source | Chapter / Pages | Placement in Pack |
|---|---|---|
| Theraja Vol. I, Ch. 1 | pp. 1-34 (PDF pp. 17-50) | Section 1 (charge, current, voltage, resistance, resistivity, $\alpha$, Ohm's law), Section 2.2 (series/parallel, dividers, internal resistance) |
| Theraja Vol. I, Ch. 2 | pp. 51-145 (PDF pp. 67-161) | Section 2.1, 2.3, 2.4 (KCL, KVL, $Y$-$\Delta$, Nodal, Mesh, Superposition, Thevenin, Norton, Maximum Power Transfer) |
| Theraja Vol. I, Ch. 3 | pp. 175-188 (PDF pp. 191-204) | Section 3.1 (DC power, energy, kWh, Joule heating, mechanical hoist efficiency) |
| Theraja Vol. I, Ch. 4 | pp. 189-212 (PDF pp. 205-228) | Section 4.1 (Coulomb's law, electric field, dielectric behavior) |
| Theraja Vol. I, Ch. 5 | pp. 213-256 (PDF pp. 229-272) | Section 4.2, 4.3 (capacitance, series/parallel combinations, stored energy, RC transients) |
| Theraja Vol. I, Ch. 6 | pp. 257-296 (PDF pp. 273-312) | Section 5.1 (magnetic field lines, $\Phi$, $B$, $H$, reluctance, magnetic circuit analogy) |
| Theraja Vol. I, Ch. 7 | pp. 297-316 (PDF pp. 313-332) | Section 5.3 (Faraday's law, Lenz's law, self-inductance, stored magnetic energy) |
| Theraja Vol. I, Ch. 8 | pp. 317-338 (PDF pp. 333-354) | Section 5.2 (ferromagnetic $B$–$H$ hysteresis loop, retentivity, coercivity) |
| Theraja Vol. I, Ch. 9 | pp. 339-374 (PDF pp. 355-390) | Section 3.2 (primary/secondary cells, lead-acid hydrometer, self-discharge, direct conversion) |
| Theraja Vol. I, Ch. 11-12 | pp. 453-506 (PDF pp. 469-522) | Section 6.1 (AC sinusoids, RMS, average, form/crest factor, phasors) |
| Theraja Vol. I, Ch. 13-15 | pp. 507-626 (PDF pp. 523-642) | Section 6.2-6.4 (impedance, admittance, AC power triangle, PF correction, RLC resonance) |
| Theraja Vol. I, Ch. 19 | pp. 665-752 (PDF pp. 681-768) | Section 7 (balanced three-phase $Y$/$\Delta$, three-phase power, two-wattmeter method) |
| Theraja Vol. I, Ch. 22 | pp. 815-834 (PDF pp. 831-850) | Section 4.3, 5.3 (first-order RC and RL transient response) |
| AERC Day 24 | p. 5 | Section 1 (wire resistance and Ohm's law example) |

### Figure Specifications (`Images/`)

| Filename | Section | Content and Data Basis |
|---|---|---|
| `bee-01-ohms-law-and-resistance-temp.webp` | Section 1.3 | Linear vs. non-ohmic $I$–$V$ curves and annealed copper $R$–$T$ line with $-234.5^\circ\text{C}$ intercept (Worked Example 1d) |
| `bee-02-dc-network-thevenin-wye-delta.webp` | Section 2.4 | Wye-Delta ($Y$-$\Delta$) resistor equivalence schematic and Maximum Power Transfer curve for $V_{\text{th}} = 16\text{ V}$, $R_{\text{th}} = 8\ \Omega$ (Worked Example 3) |
| `bee-07-power-energy-and-sources.webp` | Section 3.2 | DC hoist motor power flow (Worked Example 4d) and lead-acid battery hydrometer specific gravity vs. state of charge |
| `bee-03-rc-rl-transient-response.webp` | Section 4.3 | First-order RC charging and discharging curves for $\tau = 0.50\text{ s}$, $V_s = 100\text{ V}$ marking $1\tau$, $t_{90\%}$, and $5\tau$ (Worked Example 5c) |
| `bee-04-magnetic-circuit-and-bh-loop.webp` | Section 5.3 | Toroidal iron-core magnetic circuit analogy (Worked Example 6) and ferromagnetic $B$–$H$ hysteresis loop ($B_r$, $H_c$, saturation) |
| `bee-05-ac-phasor-impedance-power-triangle.webp` | Section 6.4 | $220\text{ V}_{\text{rms}}$ AC sine wave, series RLC impedance triangle, and power triangle with PF correction from $0.769$ to $0.950$ lagging (Worked Example 7) |
| `bee-06-three-phase-wye-delta.webp` | Section 7.2 | Balanced three-phase Wye ($Y$) and Delta ($\Delta$) load schematics and ABC-sequence phasor diagram ($\mathbf{V}_{AB} = \sqrt{3}V_p \angle +30^\circ$) |

[^hp-conv]: Electrical engineering references define $1\text{ electrical hp} = 746\text{ W}$ exactly, whereas mechanical thermodynamics texts often use $1\text{ mechanical hp} = 745.7\text{ W}$ ($550\text{ ft}\cdot\text{lbf/s}$). On $588\text{ W}$, both round to $0.79\text{ hp}$ ($0.7882$ vs. $0.7885\text{ hp}$). *(Theraja Ch. 3, p. 176)*
[^spark-v]: Some older review compilations misprint spark voltage choices as standard line voltages ($112, 124, 220, 440\text{ V}$). Breakdown of an air spark gap requires high voltage, typically $5{,}000\text{ to }25{,}000\text{ V}$ depending on gap width and pressure.
