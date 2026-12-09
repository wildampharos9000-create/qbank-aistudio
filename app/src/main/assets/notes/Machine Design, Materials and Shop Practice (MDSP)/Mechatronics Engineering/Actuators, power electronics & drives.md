---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Mechatronics Engineering
topic: "Actuators, power electronics & drives"
subtopic:
  - "DC, BLDC, stepper & servo drives (PWM)"
  - "Pneumatic & hydraulic actuators"
concepts:
  - hard switching vs linear control, power MOSFETs, IGBTs and freewheeling diodes
  - conduction loss, switching transition overlap loss and junction-to-ambient thermal resistance
  - pulse-width modulation (PWM), duty cycle, armature electrical time constant and current ripple
  - buck, boost and buck-boost DC-DC converters and inductor volt-second balance
  - four-switch H-bridge topology, shoot-through dead time, unipolar vs bipolar PWM and four-quadrant drives
  - brushless DC (BLDC) six-step trapezoidal commutation, Hall sensors and three-phase voltage-source inverters (VSI)
  - permanent-magnet synchronous motors (PMSM), sinusoidal PWM (SPWM) and constant V/f vs vector control
  - variable-reluctance, permanent-magnet and hybrid stepper motors, wave/full/half/microstepping and chopper drives
  - stepper holding torque, pull-in vs pull-out torque curves, mid-band resonance and ball-screw axis resolution
  - cascaded servo control loops (current, velocity, position) and coupled DC servo electromechanical equations
  - reflected load inertia, optimal gear ratio for maximum acceleration and RMS torque duty-cycle sizing
  - pneumatic vs hydraulic double-acting cylinders, differential area force/speed ratios and free air delivery (FAD)
  - ISO 1219 directional control valve notation (3/2, 4/2, 4/3, 5/2), meter-in vs meter-out flow control and servovalves
  - electromagnetic solenoids, magnetic reluctance pull force, PWM hold reduction, electromechanical vs solid-state relays
  - piezoelectric stack actuators, blocking force, voice-coil actuators and shape-memory alloys
sources:
  - "W. Bolton, Mechatronics: Electronic Control Systems in Mechanical and Electrical Engineering (6th ed., Pearson), Ch. 7-9"
  - "D.G. Alciatore & M.B. Histand, Introduction to Mechatronics and Measurement Systems (4th ed., McGraw-Hill), Ch. 10"
  - "M.H. Rashid, Power Electronics: Circuits, Devices, and Applications (4th ed., Pearson), Ch. 2, 5, 6"
  - "A. Esposito, Fluid Power with Applications (7th ed., Pearson), Ch. 6-9, 13"
  - "B.L. Theraja & A.K. Theraja, A Textbook of Electrical Technology, Vol. II & IV (23rd ed., S. Chand)"
status: unread
board-subject: MD
tags:
  - mechatronics-engineering
  - actuators-power-electronics-drives
  - reading-pack
semester: 4th Year - 1st Semester
needs:
  - "[[DC & AC machinery]]"
  - "[[Electronics & instrumentation devices]]"
---

# Actuators, power electronics & drives

> [!abstract] Overview
> - **Section 1** explains why mechatronic drives use hard-switched power semiconductors instead of linear resistors, compares power MOSFETs, IGBTs, and freewheeling diodes, and derives switching losses and heatsink thermal resistance sizing (Worked Example 1).
> - **Section 2** develops pulse-width modulation (PWM), armature current ripple, buck and boost DC-DC converters, four-switch H-bridge drives with dead-time protection, and four-quadrant motoring and regenerative braking (Worked Example 2).
> - **Section 3** covers brushless DC (BLDC) six-step trapezoidal commutation, permanent-magnet synchronous motors (PMSM), three-phase voltage-source inverters (VSI), and sinusoidal PWM (Worked Example 3).
> - **Section 4** treats variable-reluctance, permanent-magnet, and hybrid stepper motors, full/half/microstepping excitation, constant-current chopper drivers, pull-in versus pull-out torque curves, and lead-screw axis resolution (Worked Example 4).
> - **Section 5** builds closed-loop servomotors, cascaded current/velocity/position loops, coupled PM DC servo dynamics, reflected inertia, optimal gear-ratio matching, and RMS torque thermal sizing (Worked Example 5).
> - **Section 6** develops pneumatic and hydraulic fluid-power actuators: differential-area double-acting cylinders, rotary fluid motors, ISO 1219 directional control valves, flow-control circuits, and pneumatic free air delivery (Worked Example 6).
> - **Section 7** covers electromagnetic solenoids, electromechanical versus solid-state relays, piezoelectric stack actuators, voice coils, shape-memory alloys, and an actuator selection matrix (Worked Example 7).
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** W. Bolton, *Mechatronics: Electronic Control Systems in Mechanical and Electrical Engineering* (6th ed., Pearson), Ch. 7 to 9, cited as *(Bolton Ch. n)*; D.G. Alciatore & M.B. Histand, *Introduction to Mechatronics and Measurement Systems* (4th ed., McGraw-Hill), Ch. 10, cited as *(Alciatore & Histand Ch. 10)*; M.H. Rashid, *Power Electronics: Circuits, Devices, and Applications* (4th ed., Pearson), Ch. 2, 5, and 6, cited as *(Rashid Ch. n)*; A. Esposito, *Fluid Power with Applications* (7th ed., Pearson), Ch. 6 to 9 and 13, cited as *(Esposito Ch. n)*; and B.L. Theraja & A.K. Theraja, *A Textbook of Electrical Technology*, Vol. II & IV (23rd ed.), cited as *(Theraja Vol. II/IV)*. Worked examples are board-format problems built directly on these governing relations.

**How to read this pack.** Sections 1 and 2 establish the power-electronic switching stage that converts microcontroller logic signals into controlled electrical power. Sections 3, 4, and 5 pair that power stage with the three dominant electric motion actuators in modern machines (BLDC/PMSM, steppers, and closed-loop servos). Section 6 shifts to hydraulic and pneumatic fluid-power hardware for high-force or fast compliant motion, and Section 7 covers linear solenoids, relays, and micro-positioning smart actuators. Work through the seven examples in order, since motor constants, PWM averages, and thermal sizing reappear across sections.

**Assumed background.** DC motor back EMF $E_b = K_e \omega$, armature KVL $V = E_b + I_a R_a$, developed torque $T_a = K_t I_a$, synchronous speed $N_s = 120 f / P$, induction slip $s$, and shaft power $P = T\omega = 2\pi N T / 60$ from [[DC & AC machinery]]; enhancement MOSFETs ($V_{GS(\text{th})}$), BJTs, p-n diodes, SCR/TRIAC power switches, op-amps, and relays from [[Electronics & instrumentation devices]].

## 1. Power electronic switches, gate drives and thermal limits

A microcontroller output pin delivers at most $3.3\text{ V}$ or $5\text{ V}$ at $10$ to $40\text{ mA}$, which is roughly $0.1\text{ W}$ of signal power. A small CNC axis motor or hydraulic valve coil requires $24\text{ V}$ to $480\text{ V}$ at $5\text{ A}$ to $50\text{ A}$, or hundreds to thousands of watts. **Power electronics** is the hardware bridge bolted onto an aluminum heatsink between the logic board and the actuator: high-current semiconductor switches, gate-driver chips, and snubber networks that modulate bus power without burning up. Without this switching stage, the controller can neither supply the current nor survive the inductive voltage spikes kicked back by motor windings *(Bolton Ch. 9; Alciatore & Histand Ch. 10)*.

### 1.1 Hard switching versus linear control

A transistor can throttle current to a motor in two ways: **linear operation** or **switched (hard-switched) operation**. In linear mode, the transistor acts like a variable resistor placed in series with the motor, holding a continuous voltage drop $V_{DS}$ while carrying the full load current $I_a$. If a $24\text{ V}$ supply drives a motor at $12\text{ V}$ and $10\text{ A}$ linearly, the transistor drops $12\text{ V}$ at $10\text{ A}$ and converts $120\text{ W}$ directly into waste heat inside its silicon die, capping efficiency at $50\%$.

In **hard-switched operation**, the transistor is driven rapidly between only two states: fully **OFF** (cutoff, where $I_D = 0$ and $P = V_{DS} \cdot 0 = 0$) and fully **ON** (ohmic/saturation, where $V_{DS} \approx I_D R_{DS(\text{on})}$ is tiny and $P$ is small). Because power dissipation $p(t) = v(t) i(t)$ is near zero in both states, switching drives routinely achieve $90\%$ to $98\%$ efficiency. The motor winding's own inductance smooths the chopped voltage pulses into a nearly steady current, as developed in Section 2 *(Rashid Ch. 2; Alciatore & Histand Ch. 10)*.

> [!tip] Quick fact
> Linear motor control wastes $(V_s - V_{\text{motor}}) I_a$ as heat in the pass transistor. Hard-switched PWM keeps the transistor either fully OFF ($i = 0$) or fully ON ($v \approx 0$), pushing drive efficiency above $90\%$.

### 1.2 Power MOSFETs, IGBTs and freewheeling diodes

The three workhorse power switches in mechatronics build directly on the semiconductor physics in [[Electronics & instrumentation devices]]. Choosing the wrong switch for a drive's voltage and frequency either destroys the transistor by overheating or forces an oversized heatsink.

- **Power MOSFET (Metal-Oxide-Semiconductor FET):** An enhancement-mode voltage-controlled unipolar switch with very fast switching times ($20$ to $150\text{ ns}$). Because conduction relies on majority carriers alone, it has no minority-carrier storage delay at turn-off and behaves like a small resistor $R_{DS(\text{on})}$ (typically $2\text{ m}\Omega$ to $100\text{ m}\Omega$) when fully enhanced ($V_{GS} \approx 10\text{ V}$ to $15\text{ V}$). Its on-resistance rises with temperature (positive temperature coefficient), which allows parallel MOSFETs to share current naturally without thermal runaway. However, $R_{DS(\text{on})}$ scales roughly as $V_{\text{BR}}^{2.5}$, so silicon MOSFETs dominate below $200\text{ V}$ to $600\text{ V}$ and at high switching frequencies ($10\text{ kHz}$ to $1\text{ MHz}$) *(Rashid Ch. 2; Bolton Ch. 9)*.
- **IGBT (Insulated-Gate Bipolar Transistor):** A hybrid device that combines the high-impedance insulated gate of a MOSFET with the low-voltage-drop bipolar collector-emitter path of a power BJT. When ON, an IGBT exhibits a nearly constant saturation drop $V_{CE(\text{sat})} \approx 1.5\text{ V}$ to $2.5\text{ V}$ regardless of high voltage rating, making it far more efficient than a silicon MOSFET above $600\text{ V}$ and $10\text{ kW}$. Minority-carrier recombination creates a turn-off "current tail," limiting practical switching frequencies to roughly $1\text{ kHz}$ to $50\text{ kHz}$. IGBTs are the standard switch in industrial three-phase VFDs and AC servo drives *(Rashid Ch. 2)*.
- **Thyristors (SCR and TRIAC):** Latching four-layer switches covered in [[Electronics & instrumentation devices]]. Once triggered by a gate pulse, an SCR stays ON until its anode current falls below the holding current (natural commutation at AC line zero-crossings). They handle megawatt-class power at $50/60\text{ Hz}$ (DC mill drives, soft starters, industrial heaters) but cannot be turned off by the gate in DC chopper circuits without auxiliary commutation circuitry *(Theraja Vol. IV; Rashid Ch. 2)*.
- **Wide-bandgap switches (SiC MOSFETs and GaN HEMTs):** Silicon carbide (SiC) and gallium nitride (GaN) devices combine high blocking voltage ($650\text{ V}$ to $1700\text{ V}$) with sub-$50\text{ ns}$ switching and very low $R_{DS(\text{on})}$, now common in electric vehicle traction inverters and compact high-bandwidth servo drives *(Rashid Ch. 2)*.

| Switch Type | Control Signal | Dominant Conduction Model | Typical Voltage / Power | Practical $f_{\text{sw}}$ | Primary Mechatronic Role |
|---|---|---|---|---|---|
| **Power MOSFET (Si)** | Voltage ($V_{GS}$) | Resistive ($I^2 R_{DS(\text{on})}$) | $< 200\text{ V}$ (up to $600\text{ V}$), $< 5\text{ kW}$ | $10\text{ kHz}$ to $1\text{ MHz}$ | $12\text{ to }48\text{ V}$ DC/BLDC/stepper H-bridges, buck converters |
| **IGBT** | Voltage ($V_{GE}$) | Constant drop ($I \cdot V_{CE(\text{sat})}$) | $600\text{ V}$ to $3.3\text{ kV}$, $1\text{ kW}$ to $300\text{ kW}$ | $1\text{ kHz}$ to $50\text{ kHz}$ | Industrial AC VFDs, 3-phase servo inverters |
| **SCR / TRIAC** | Gate pulse ($I_G$) | Constant drop ($I \cdot V_T$) | Up to $6\text{ kV}$, $> 1\text{ MW}$ | $50 / 60\text{ Hz}$ (line) | AC soft starters, phase-controlled DC drives |
| **SiC / GaN FET** | Voltage ($V_{GS}$) | Resistive ($I^2 R_{DS(\text{on})}$) | $100\text{ V}$ to $1.7\text{ kV}$, $0.5\text{ to }80\text{ kW}$ | $50\text{ kHz}$ to $2\text{ MHz}$ | EV traction drives, high-density servo amplifiers |

> [!info] Freewheeling (flyback) diode
> A **freewheeling diode** (also called a flyback or catch diode) is a fast-recovery diode connected in anti-parallel across an inductive load (motor winding, solenoid, or relay coil) to provide a closed current path the instant the power switch turns OFF.
>
> Because inductor current cannot change instantaneously ($v_L = L\,di/dt$), opening a switch carrying current $I$ without a freewheeling path forces $di/dt \to -\infty$, generating an inductive voltage spike of hundreds or thousands of volts that punches through the transistor. The diode clamps the spike to one forward drop ($V_F \approx 0.7\text{ to }1.2\text{ V}$) above the supply rail while safely circulating the decaying coil current.
>
> *(Alciatore & Histand Ch. 10; Bolton Ch. 9)*

Driving a power MOSFET or IGBT directly from a microcontroller pin is also hazardous for two reasons: the gate has a large input capacitance ($C_{\text{iss}} \approx 1\text{ to }10\text{ nF}$) that requires $1\text{ to }5\text{ A}$ of peak gate current to charge in nanoseconds, and the high-side switch's source terminal floats up to $+V_s$ when ON. Dedicated **gate-driver ICs** supply high peak gate currents, use a **bootstrap capacitor** (or isolated DC-DC supply) to push the high-side gate $10\text{ to }15\text{ V}$ above $+V_s$, and pair with **optocouplers** (opto-isolators) to keep high-voltage bus faults galvanically isolated from the low-voltage controller *(Bolton Ch. 9; Alciatore & Histand Ch. 10)*.

### 1.3 Switching losses, conduction losses and heatsink thermal resistance

Even a hard-switched MOSFET dissipates heat through two mechanisms: **conduction loss** while fully ON and **switching transition loss** during the brief rise time $t_r$ and fall time $t_f$ when drain voltage and drain current overlap simultaneously.

For a power MOSFET carrying a nearly constant inductive load current $I_a$ at duty cycle $D$ and switching frequency $f_{\text{sw}}$ across bus voltage $V_s$:

$$P_{\text{cond}} = I_{\text{rms}}^2 R_{DS(\text{on})} = D I_a^2 R_{DS(\text{on})}$$

Using the standard piecewise-linear overlap approximation across the turn-on interval $t_r$ and turn-off interval $t_f$, the energy lost per transition is $\frac{1}{2} V_s I_a t_r$ at turn-on and $\frac{1}{2} V_s I_a t_f$ at turn-off, giving average **switching loss**:

$$P_{\text{sw}} = \frac{1}{2} V_s I_a (t_r + t_f) f_{\text{sw}}$$

Total semiconductor power dissipation is $P_{\text{tot}} = P_{\text{cond}} + P_{\text{sw}}$. Notice the fundamental design trade-off: raising $f_{\text{sw}}$ shrinks motor current ripple and moves switching whine above human hearing ($> 20\text{ kHz}$), but $P_{\text{sw}}$ increases linearly with $f_{\text{sw}}$.

Heat generated at the silicon junction ($T_J$) must flow out through the package case ($T_C$), across the thermal pad or grease to the aluminum heatsink ($T_S$), and by convection to the surrounding air ($T_A$). By the exact thermal-electrical analogy (temperature difference $\Delta T$ acts like voltage, heat rate $P_{\text{tot}}$ acts like current, and thermal resistance $\theta$ in ${}^\circ\text{C/W}$ acts like electrical resistance):

$$T_J - T_A = P_{\text{tot}} (\theta_{JC} + \theta_{CS} + \theta_{SA}) = P_{\text{tot}} \theta_{JA}$$

Solving for the maximum allowable heatsink-to-ambient thermal resistance $\theta_{SA,\max}$ that keeps $T_J \le T_{J,\max}$ (typically $125\,^\circ\text{C}$ to $150\,^\circ\text{C}$ for silicon):

$$\theta_{SA,\max} = \frac{T_{J,\max} - T_A}{P_{\text{tot}}} - \theta_{JC} - \theta_{CS}$$

![[act-01-power-switches-and-thermal.webp|480]]
*Power semiconductor operating domains, piecewise-linear switching overlap losses, and series thermal resistance network from junction to ambient. Based on Rashid Ch. 2 and Bolton Ch. 9.*

> [!tip] Quick fact
> Switching loss $P_{\text{sw}} = \frac{1}{2} V_s I_a (t_r + t_f) f_{\text{sw}}$ scales linearly with switching frequency $f_{\text{sw}}$. Always use the **hot** (elevated-$T_J$) datasheet value of $R_{DS(\text{on})}$, because silicon MOSFET on-resistance roughly doubles between $25\,^\circ\text{C}$ and $125\,^\circ\text{C}$.

> [!example] Worked Example 1. Power MOSFET loss and heatsink thermal sizing *(Board-format worked example)*
> A $48\text{ V}$ DC PWM motor drive uses an $n$-channel power MOSFET carrying a steady inductive motor current of $I_a = 15\text{ A}$ at duty cycle $D = 0.60$ and switching frequency $f_{\text{sw}} = 20\text{ kHz}$. At the target operating junction temperature, the MOSFET has $R_{DS(\text{on})} = 0.040\ \Omega$, turn-on rise time $t_r = 60\text{ ns}$, and turn-off fall time $t_f = 80\text{ ns}$. The package thermal resistance is $\theta_{JC} = 1.2\,^\circ\text{C/W}$, and a silicone thermal pad adds $\theta_{CS} = 0.5\,^\circ\text{C/W}$. For a cabinet ambient temperature of $T_A = 40\,^\circ\text{C}$ and a maximum allowable junction temperature of $T_{J,\max} = 125\,^\circ\text{C}$, find: (a) conduction loss $P_{\text{cond}}$, (b) switching loss $P_{\text{sw}}$, (c) maximum allowable heatsink thermal resistance $\theta_{SA,\max}$, and (d) actual junction temperature $T_J$ if an extruded heatsink rated at $\theta_{SA} = 8.0\,^\circ\text{C/W}$ is installed.
>
> **Basis.** Continuous inductive load current; piecewise-linear switching overlap model; steady-state 1D series thermal resistance network.
>
> **Step 1. Conduction loss $P_{\text{cond}}$**
> $$P_{\text{cond}} = D I_a^2 R_{DS(\text{on})}$$
> $$P_{\text{cond}} = (0.60)(15\text{ A})^2(0.040\ \Omega) = (0.60)(225\text{ A}^2)(0.040\ \Omega) = 5.40\text{ W}$$
>
> **Step 2. Switching loss $P_{\text{sw}}$ and total dissipation $P_{\text{tot}}$**
> $$P_{\text{sw}} = \frac{1}{2} V_s I_a (t_r + t_f) f_{\text{sw}}$$
> $$P_{\text{sw}} = 0.5 (48\text{ V})(15\text{ A})(60 \times 10^{-9}\text{ s} + 80 \times 10^{-9}\text{ s})(20 \times 10^3\text{ Hz}) = 1.008\text{ W}$$
> $$P_{\text{tot}} = P_{\text{cond}} + P_{\text{sw}} = 5.40\text{ W} + 1.008\text{ W} = 6.408\text{ W}$$
>
> **Step 3. Maximum allowable heatsink thermal resistance $\theta_{SA,\max}$**
> $$\theta_{JA,\max} = \frac{T_{J,\max} - T_A}{P_{\text{tot}}} = \frac{125\,^\circ\text{C} - 40\,^\circ\text{C}}{6.408\text{ W}} = 13.265\,^\circ\text{C/W}$$
> $$\theta_{SA,\max} = \theta_{JA,\max} - \theta_{JC} - \theta_{CS} = 13.265 - 1.2 - 0.5 = 11.565\,^\circ\text{C/W}$$
>
> **Step 4. Actual junction temperature with $\theta_{SA} = 8.0\,^\circ\text{C/W}$**
> $$T_J = T_A + P_{\text{tot}}(\theta_{JC} + \theta_{CS} + \theta_{SA})$$
> $$T_J = 40\,^\circ\text{C} + (6.408\text{ W})(1.2 + 0.5 + 8.0\,^\circ\text{C/W}) = 40 + 62.16 = 102.2\,^\circ\text{C}$$
>
> > [!success] Answer
> > (a) $P_{\text{cond}} = 5.40\text{ W}$; (b) $P_{\text{sw}} = 1.01\text{ W}$ ($P_{\text{tot}} = 6.41\text{ W}$); (c) $\theta_{SA,\max} = 11.6\,^\circ\text{C/W}$; (d) $T_J = 102.2\,^\circ\text{C}$ (safe margin of $22.8\,^\circ\text{C}$ below $125\,^\circ\text{C}$).

## 2. Pulse-width modulation (PWM), DC-DC choppers and H-bridge drives

An electric DC motor runs faster when given a higher armature voltage and reverses direction when armature polarity flips (from [[DC & AC machinery]]). A **PWM chopper** or **H-bridge drive** is the switched power circuit that synthesizes any desired average armature voltage between $-V_s$ and $+V_s$ from a single fixed DC supply rail (such as a $24\text{ V}$ cabinet power supply or a $48\text{ V}$ battery pack). Physically, an H-bridge is a compact PCB module or potted power brick containing four MOSFETs (or IGBTs) arranged in two vertical half-bridge legs with the motor wired across the center bar like the letter "H" *(Alciatore & Histand Ch. 10; Bolton Ch. 9)*.

### 2.1 Duty cycle, average voltage and armature current ripple

In **pulse-width modulation (PWM)**, a switch turns ON for duration $t_{\text{on}}$ and OFF for duration $t_{\text{off}}$ during each fixed switching period $T_{\text{sw}} = t_{\text{on}} + t_{\text{off}} = 1 / f_{\text{sw}}$. The **duty cycle** $D$ is the fraction of each period spent ON:

$$D = \frac{t_{\text{on}}}{T_{\text{sw}}} = t_{\text{on}} f_{\text{sw}} \qquad (0 \le D \le 1)$$

For a unidirectional chopper (or unipolar H-bridge) switching between $0$ and $V_s$, the time-averaged armature voltage is:

$$V_{\text{avg}} = \frac{1}{T_{\text{sw}}} \int_0^{t_{\text{on}}} V_s\,dt = D V_s$$

Why does the motor not jerk violently at every pulse? Because the armature circuit is a first-order $RL$ low-pass filter with an **electrical time constant** $\tau_e = L_a / R_a$ (typically $0.5\text{ to }10\text{ ms}$), and the rotor has mechanical inertia $J$ with an even slower **mechanical time constant** $\tau_m$. As long as the switching period is much shorter than the electrical time constant ($T_{\text{sw}} \ll \tau_e$, typically $f_{\text{sw}} \ge 10 / \tau_e$), the armature current cannot drop to zero during $t_{\text{off}}$; it stays in **continuous conduction mode (CCM)** and oscillates as a small triangle wave around its steady-state average $I_a = (V_{\text{avg}} - E_b) / R_a$.

During the ON interval, the net voltage driving current upward across the inductance $L_a$ is $V_s - E_b - I_a R_a \approx V_s - V_{\text{avg}} = V_s (1 - D)$. Applying $v_L = L_a \Delta I_a / t_{\text{on}}$ gives the peak-to-peak armature current ripple for unipolar PWM:

$$\Delta I_a = \frac{V_s D (1 - D)}{L_a f_{\text{sw}}}$$

The product $D(1-D)$ reaches its maximum of $0.25$ at $D = 0.50$, so worst-case ripple is $\Delta I_{a,\max} = V_s / (4 L_a f_{\text{sw}})$. Raising $f_{\text{sw}}$ or adding a series choke inductor directly cuts current ripple and motor iron heating *(Rashid Ch. 5; Alciatore & Histand Ch. 10)*.

> [!tip] Quick fact
> For unipolar PWM, average voltage is $V_{\text{avg}} = D V_s$ and peak-to-peak current ripple $\Delta I_a = \frac{V_s D (1 - D)}{L_a f_{\text{sw}}}$ is worst at $D = 50\%$. Choose $f_{\text{sw}} \gg R_a / L_a$ (and above $20\text{ kHz}$ to avoid audible whine).

### 2.2 Buck, boost and buck-boost DC-DC converters

Switched-mode DC-DC converters power sensors, logic rails, and regulated actuator buses from a battery or rectified DC link. In steady state, the average voltage across an ideal inductor over one switching period must be zero (**inductor volt-second balance**), because any nonzero average voltage would ramp the inductor current to infinity.

- **Buck (step-down) converter:** During $t_{\text{on}} = D T_{\text{sw}}$, the inductor sees $V_{\text{in}} - V_{\text{out}}$; during $t_{\text{off}} = (1-D)T_{\text{sw}}$, the freewheeling diode conducts and the inductor sees $-V_{\text{out}}$. Setting $(V_{\text{in}} - V_{\text{out}}) D = V_{\text{out}} (1 - D)$ yields:
  $$V_{\text{out}} = D V_{\text{in}} \qquad (V_{\text{out}} \le V_{\text{in}})$$
- **Boost (step-up) converter:** During $t_{\text{on}}$, the switch shorts the inductor to ground so $v_L = V_{\text{in}}$; during $t_{\text{off}}$, the inductor discharges into the output capacitor so $v_L = V_{\text{in}} - V_{\text{out}}$. Volt-second balance $V_{\text{in}} D + (V_{\text{in}} - V_{\text{out}})(1 - D) = 0$ yields:
  $$V_{\text{out}} = \frac{V_{\text{in}}}{1 - D} \qquad (V_{\text{out}} \ge V_{\text{in}})$$
- **Buck-boost (inverting) converter:** Volt-second balance $V_{\text{in}} D + V_{\text{out}}(1 - D) = 0$ yields $V_{\text{out}} = -\frac{D}{1-D} V_{\text{in}}$, which can step voltage either down ($D < 0.5$) or up ($D > 0.5$) with inverted polarity *(Rashid Ch. 5)*.

For an ideal lossless converter ($P_{\text{in}} = P_{\text{out}}$), current transforms inversely with voltage: $I_{\text{in}} / I_{\text{out}} = V_{\text{out}} / V_{\text{in}}$.

### 2.3 H-bridge topology, dead time and four-quadrant drives

A single-switch chopper can spin a motor in only one direction. To reverse direction electronically without mechanical relays, an **H-bridge** places two high-side switches ($Q_1, Q_3$) and two low-side switches ($Q_2, Q_4$) around the armature, each with an anti-parallel freewheeling diode:

- **Forward drive:** $Q_1$ and $Q_4$ ON ($Q_2, Q_3$ OFF); current flows left-to-right across the motor.
- **Reverse drive:** $Q_3$ and $Q_2$ ON ($Q_1, Q_4$ OFF); current flows right-to-left across the motor.
- **Dynamic braking:** Both low-side switches ($Q_2, Q_4$) ON (or both high-side $Q_1, Q_3$ ON), shorting the spinning motor's back EMF across its own armature resistance $R_a$ to dissipate kinetic energy as heat.
- **Shoot-through (forbidden fault):** Turning on both switches on the same vertical leg ($Q_1$ and $Q_2$, or $Q_3$ and $Q_4$) simultaneously creates a dead short from $+V_s$ to ground, destroying the transistors in microseconds. Every hardware gate driver inserts a **dead time** (typically $0.2\text{ to }2\ \mu\text{s}$) during which both switches in a leg remain OFF before the complementary switch turns ON *(Alciatore & Histand Ch. 10; Rashid Ch. 5)*.

Two PWM switching schemes exist for an H-bridge:
1. **Unipolar (sign-magnitude) PWM:** Hold one low-side switch ON (say $Q_4$) and chop the opposite high-side switch ($Q_1$) at duty $D$. Motor voltage switches between $+V_s$ and $0$, giving $V_{\text{avg}} = D V_s$ and lower ripple.
2. **Bipolar (locked anti-phase) PWM:** Drive diagonal pairs $(Q_1, Q_4)$ for $D T_{\text{sw}}$ and $(Q_3, Q_2)$ for $(1 - D) T_{\text{sw}}$. Motor voltage swings between $+V_s$ and $-V_s$, giving:
   $$V_{\text{avg}} = (2D - 1) V_s$$
   At $D = 0.50$, $V_{\text{avg}} = 0\text{ V}$ (zero speed with active holding stiffness); $D > 0.5$ drives forward and $D < 0.5$ drives reverse. Bipolar PWM eliminates zero-crossing deadband in precision servos at the cost of doubled voltage swing ($2 V_s$) and higher current ripple *(Alciatore & Histand Ch. 10)*.

Because an H-bridge can apply either voltage polarity and carry either current polarity (through switches or anti-parallel diodes), it is a **four-quadrant drive** across the torque-speed ($T$-$\omega$) plane:
- **Quadrant 1 ($\omega > 0, T > 0$):** Forward motoring ($P = T\omega > 0$, power flows from bus to shaft).
- **Quadrant 4 ($\omega > 0, T < 0$):** Forward braking / regeneration ($P = T\omega < 0$, load drives motor as a generator; if $E_b > V_{\text{avg}}$, current reverses into the DC bus).
- **Quadrant 3 ($\omega < 0, T < 0$):** Reverse motoring ($P = T\omega > 0$).
- **Quadrant 2 ($\omega < 0, T > 0$):** Reverse braking / regeneration ($P = T\omega < 0$).

In **regenerative braking**, kinetic energy from a decelerating hoist or EV returns through the H-bridge diodes to recharge the battery. On a wall-powered drive fed by a non-regenerative diode rectifier, that returned energy cannot flow back into the AC grid and will spike the DC bus capacitor voltage unless a **braking chopper** switches a dump resistor across the bus *(Rashid Ch. 5; Theraja Vol. II)*.

![[act-02-pwm-hbridge-quadrants.webp|480]]
*Four-switch H-bridge current path, unipolar PWM voltage and continuous armature ripple current ($D = 0.75$), and the four-quadrant torque-speed operating plane. Based on Alciatore & Histand Ch. 10 and Rashid Ch. 5.*

> [!example] Worked Example 2. H-bridge PWM DC motor drive *(Board-format worked example)*
> A $24\text{ V}$ unipolar H-bridge drive powers a permanent-magnet DC motor with armature resistance $R_a = 0.80\ \Omega$, armature inductance $L_a = 2.4\text{ mH}$, and motor constants $K_e = K_t = 0.095\text{ V/(rad/s)} = 0.095\text{ N}\cdot\text{m/A}$. The drive switches at $f_{\text{sw}} = 10\text{ kHz}$ with duty cycle $D = 0.75$ against a steady load torque $T_L = 0.38\text{ N}\cdot\text{m}$ (neglect brush drop and no-load friction). Compute: (a) average armature voltage $V_{\text{avg}}$, steady-state current $I_a$, and motor speed $N$ in rpm, (b) electrical time constant $\tau_e$ and peak-to-peak armature current ripple $\Delta I_a$, and (c) motor electrical-to-mechanical efficiency $\eta$.
>
> **Basis.** Steady-state unipolar PWM in continuous conduction mode; lossless switches; $E_b = K_e \omega$ and $T_a = K_t I_a$ from [[DC & AC machinery]].
>
> **Step 1. Average voltage, armature current and steady-state speed**
> $$V_{\text{avg}} = D V_s = (0.75)(24\text{ V}) = 18.00\text{ V}$$
> $$I_a = \frac{T_L}{K_t} = \frac{0.38\text{ N}\cdot\text{m}}{0.095\text{ N}\cdot\text{m/A}} = 4.00\text{ A}$$
> $$E_b = V_{\text{avg}} - I_a R_a = 18.00\text{ V} - (4.00\text{ A})(0.80\ \Omega) = 14.80\text{ V}$$
> $$\omega = \frac{E_b}{K_e} = \frac{14.80\text{ V}}{0.095\text{ V/(rad/s)}} = 155.79\text{ rad/s}$$
> $$N = \frac{60\,\omega}{2\pi} = \frac{60(155.79\text{ rad/s})}{2\pi} = 1488\text{ rpm}$$
>
> **Step 2. Electrical time constant and peak-to-peak current ripple**
> $$\tau_e = \frac{L_a}{R_a} = \frac{2.4 \times 10^{-3}\text{ H}}{0.80\ \Omega} = 3.00 \times 10^{-3}\text{ s} = 3.00\text{ ms}$$
> $$T_{\text{sw}} = \frac{1}{f_{\text{sw}}} = \frac{1}{10 \times 10^3\text{ Hz}} = 0.100\text{ ms} \quad (\tau_e / T_{\text{sw}} = 30 \gg 1,\text{ CCM confirmed})$$
> $$\Delta I_a = \frac{V_s D (1 - D)}{L_a f_{\text{sw}}} = \frac{(24\text{ V})(0.75)(0.25)}{(2.4 \times 10^{-3}\text{ H})(10 \times 10^3\text{ Hz})} = \frac{4.50}{24.0} = 0.1875\text{ A}$$
>
> **Step 3. Electrical input power, shaft power and efficiency**
> $$P_{\text{elec}} = V_{\text{avg}} I_a = (18.00\text{ V})(4.00\text{ A}) = 72.00\text{ W}$$
> $$P_{\text{mech}} = T_L \omega = (0.38\text{ N}\cdot\text{m})(155.79\text{ rad/s}) = 59.20\text{ W}$$
> $$\eta = \frac{P_{\text{mech}}}{P_{\text{elec}}} \times 100\% = \frac{59.20\text{ W}}{72.00\text{ W}} \times 100\% = 82.2\%$$
>
> > [!success] Answer
> > (a) $V_{\text{avg}} = 18.0\text{ V}$, $I_a = 4.00\text{ A}$, $N = 1488\text{ rpm}$; (b) $\tau_e = 3.00\text{ ms}$, $\Delta I_a = 0.188\text{ A}$ ($4.7\%$ of $I_a$); (c) $\eta = 82.2\%$.

## 3. Brushless DC (BLDC) and permanent-magnet synchronous (PMSM) drives

In a conventional brushed DC motor (covered in [[DC & AC machinery]]), copper windings sit on the spinning rotor and carbon brushes slide against a copper commutator to switch current mechanically. Those brushes wear down, generate conductive carbon dust and sparks (unacceptable in cleanrooms or explosive atmospheres), and trap winding heat inside the spinning armature where cooling is difficult. A **brushless DC (BLDC) motor** turns the DC machine inside out: strong neodymium (NdFeB) permanent magnets are bonded to the spinning rotor, and three-phase copper windings sit in the stationary outer stator housing bolted directly to the machine frame for easy heat removal. Because there are no brushes, an external electronic inverter timed to rotor position must perform commutation *(Bolton Ch. 9; Alciatore & Histand Ch. 10)*.

### 3.1 BLDC construction and six-step trapezoidal commutation

A three-phase BLDC motor is wired in a Y (wye) or $\Delta$ stator configuration and equipped with three **Hall-effect sensors** spaced $120^\circ$ electrically apart (or sensorless zero-crossing back-EMF detection once spinning). As the permanent-magnet rotor turns, the three Hall sensors output a 3-bit digital code that changes every $60^\circ$ of electrical rotation, dividing each electrical revolution into **six discrete commutation steps**.

In **six-step (trapezoidal) commutation**:
- Exactly **two of the three phases conduct** in series at any instant (one connected to $+V_{\text{bus}}$ through an upper MOSFET/IGBT, one connected to GND through a lower MOSFET/IGBT), while the third phase floats unenergized.
- Each phase conducts for $120^\circ$ positive, rests for $60^\circ$, conducts for $120^\circ$ negative, and rests for $60^\circ$.
- The stator winding distribution is engineered to produce a **trapezoidal back-EMF waveform** with a $120^\circ$ flat top. Injecting a flat-top rectangular current pulse during that $120^\circ$ flat back-EMF plateau produces constant instantaneous power $P = e_a i_a + e_b i_b + e_c i_c = E_{LL} I_{\text{bus}}$ and therefore nearly constant torque *(Bolton Ch. 9; Rashid Ch. 6)*.

Because a motor with $P$ magnetic poles (or $p = P/2$ pole pairs) completes $p$ electrical cycles per single mechanical revolution, the electrical frequency $f_e$ and six-step commutation switching rate $f_{\text{comm}}$ at mechanical speed $N$ (in rpm) are:

$$f_e = \frac{P}{2} \cdot \frac{N}{60} = \frac{P N}{120}, \qquad f_{\text{comm}} = 6 f_e$$

Notice that $f_e = P N / 120$ is the exact inverse of the synchronous speed relation $N_s = 120 f / P$ from [[DC & AC machinery]]. Speed and torque are throttled by applying high-frequency PWM (typically $15\text{ to }40\text{ kHz}$) to the active switches during each $60^\circ$ step, so the steady-state terminal equation mirrors the brushed DC motor:

$$V_{\text{app}} = D V_{\text{bus}} = E_{LL} + I_{\text{bus}} R_{LL}, \qquad T_d = K_t I_{\text{bus}}$$

where $R_{LL}$ is the line-to-line (two-phase series) resistance and $E_{LL} = K_{e,\text{SI}}\,\omega$ is the line-to-line flat-top back EMF. By conservation of power ($E_{LL} I_{\text{bus}} = T_d \omega$), the SI torque constant equals the SI back-EMF constant: $K_t\ [\text{N}\cdot\text{m/A}] = K_{e,\text{SI}}\ [\text{V/(rad/s)}]$.

> [!tip] Quick fact
> In SI units, a permanent-magnet DC or BLDC motor's torque constant $K_t$ ($\text{N}\cdot\text{m/A}$) and back-EMF constant $K_e$ ($\text{V/(rad/s)}$) are **numerically identical**. Datasheets often quote $K_e$ in $\text{V/krpm}$; divide by $1000 \times 2\pi / 60 = 104.72\text{ rad/s}$ to convert to SI.

### 3.2 BLDC versus PMSM and three-phase voltage-source inverters (VSI)

A **permanent-magnet synchronous motor (PMSM)** shares the same physical hardware as a BLDC motor (permanent-magnet rotor, three-phase stator), but its windings are distributed to generate a **sinusoidal back EMF** rather than a trapezoidal one. Instead of energizing only two phases in discrete $60^\circ$ blocks (which creates small torque ripples at every commutation boundary), a PMSM drive energizes all three phases continuously with $120^\circ$-displaced sinusoidal currents synchronized to a high-resolution encoder or resolver.

| Feature | Brushed DC | BLDC (Trapezoidal) | PMSM (Sinusoidal / AC Servo) | 3-Phase Induction (VFD) |
|---|---|---|---|---|
| Commutation | Mechanical brushes | Electronic 6-step (2 phases ON) | Electronic sinusoidal / FOC (3 phases ON) | Slip-induced rotor current |
| Back-EMF shape | Constant (commutated) | Trapezoidal ($120^\circ$ flat) | Sinusoidal | Sinusoidal |
| Position sensor | Optional (speed only) | 3 Hall sensors (or sensorless) | High-res encoder / resolver | Optional (sensorless V/f or encoder) |
| Torque ripple | Low | Moderate (commutation notches) | Very low (smooth at zero speed) | Low |
| Typical use | Low-cost actuators | Drones, fans, power tools, e-bikes | CNC axes, industrial robots, EVs | Plant pumps, fans, conveyors |

To drive a PMSM or three-phase induction motor from a DC bus $V_{\text{dc}}$, a **three-phase voltage-source inverter (VSI)** uses six MOSFETs or IGBTs arranged in three half-bridge legs ($Q_1/Q_4$, $Q_3/Q_6$, $Q_5/Q_2$). In **sinusoidal PWM (SPWM)**, three sinusoidal reference waves ($120^\circ$ apart at desired output frequency $f_1$) are compared against a high-frequency triangular carrier wave ($f_c \gg f_1$). The **amplitude modulation index** $m_a = V_{\text{ref,pk}} / V_{\text{tri,pk}}$ controls output voltage linearly for $0 \le m_a \le 1$:

$$V_{LL,\text{rms}} = \frac{\sqrt{3}}{2\sqrt{2}}\, m_a V_{\text{dc}} \approx 0.612\, m_a V_{\text{dc}} \qquad (\text{linear SPWM, } m_a \le 1)$$

Using **space-vector PWM (SVPWM)** raises the maximum linear line-to-line RMS voltage by $15.5\%$ to $V_{LL,\text{rms}} = V_{\text{dc}} / \sqrt{2} \approx 0.707\, V_{\text{dc}}$, making better use of the DC bus *(Rashid Ch. 6)*.

For three-phase induction motors (from [[DC & AC machinery]]), an industrial VFD keeps magnetic air-gap flux constant below base speed by maintaining a **constant $V/f$ ratio** (scaling $m_a$ proportionally with $f_1$). For high-dynamic robotics and CNC axes, **Field-Oriented Control (FOC)** mathematically transforms the three-phase AC stator currents into a rotating $(d, q)$ reference frame locked to the rotor magnet: the $d$-axis current $i_d$ controls flux (held at zero for surface-mounted PM rotors), and the $q$-axis current $i_q$ controls torque linearly ($T = K_t i_q$), making an AC PMSM respond as cleanly as a separately excited DC servo *(Rashid Ch. 6; Bolton Ch. 9)*.

![[act-03-bldc-commutation-and-vsi.webp|480]]
*Three-phase six-switch voltage-source inverter driving a Y-connected BLDC motor and the corresponding six-step trapezoidal back-EMF and $120^\circ$ phase-current timing diagram. Based on Bolton Ch. 9 and Rashid Ch. 6.*

> [!example] Worked Example 3. Three-phase BLDC motor commutation and torque sizing *(Board-format worked example)*
> An 8-pole, three-phase Y-connected BLDC motor is powered by a $48\text{ V}$ DC bus through a six-switch MOSFET inverter using six-step trapezoidal commutation. Datasheet parameters are line-to-line back-EMF constant $K_{e,LL} = 12.0\text{ V/krpm}$ and line-to-line winding resistance $R_{LL} = 0.36\ \Omega$. At a mechanical shaft speed of $N = 3000\text{ rpm}$ and PWM duty cycle $D = 0.85$ (neglecting inverter switch drops), calculate: (a) electrical frequency $f_e$, commutation frequency $f_{\text{comm}}$, and time spent per commutation step $t_{\text{step}}$, (b) SI back-EMF constant $K_{e,\text{SI}}$ and torque constant $K_t$, and (c) DC bus current $I_{\text{bus}}$, developed torque $T_d$, and developed mechanical power $P_d$.
>
> **Basis.** Ideal trapezoidal six-step drive (2 phases conducting in series); lossless switches; $K_t = K_{e,\text{SI}}$.
>
> **Step 1. Electrical and commutation frequencies**
> $$f_e = \frac{P N}{120} = \frac{(8)(3000\text{ rpm})}{120} = 200.0\text{ Hz}$$
> $$f_{\text{comm}} = 6 f_e = 6(200.0\text{ Hz}) = 1200\text{ Hz}$$
> $$t_{\text{step}} = \frac{1}{f_{\text{comm}}} = \frac{1}{1200\text{ s}^{-1}} = 8.333 \times 10^{-4}\text{ s} = 0.833\text{ ms}$$
>
> **Step 2. SI back-EMF and torque constants**
> $$\omega_{1000} = \frac{2\pi (1000\text{ rpm})}{60\text{ s/min}} = 104.72\text{ rad/s}$$
> $$K_{e,\text{SI}} = \frac{K_{e,LL}}{\omega_{1000}} = \frac{12.0\text{ V}}{104.72\text{ rad/s}} = 0.1146\text{ V/(rad/s)}$$
> $$K_t = K_{e,\text{SI}} = 0.1146\text{ N}\cdot\text{m/A}$$
>
> **Step 3. Bus current, developed torque and mechanical power at $3000\text{ rpm}$**
> $$E_{LL} = (12.0\text{ V/krpm})(3.000\text{ krpm}) = 36.00\text{ V}$$
> $$V_{\text{app}} = D V_{\text{bus}} = (0.85)(48\text{ V}) = 40.80\text{ V}$$
> $$I_{\text{bus}} = \frac{V_{\text{app}} - E_{LL}}{R_{LL}} = \frac{40.80\text{ V} - 36.00\text{ V}}{0.36\ \Omega} = 13.33\text{ A}$$
> $$T_d = K_t I_{\text{bus}} = (0.1146\text{ N}\cdot\text{m/A})(13.33\text{ A}) = 1.528\text{ N}\cdot\text{m}$$
> $$\omega = \frac{2\pi (3000\text{ rpm})}{60\text{ s/min}} = 314.16\text{ rad/s}$$
> $$P_d = T_d \omega = (1.528\text{ N}\cdot\text{m})(314.16\text{ rad/s}) = 480.0\text{ W}$$
> *(Check: $E_{LL} I_{\text{bus}} = 36.00\text{ V} \times 13.333\text{ A} = 480.0\text{ W}$, exact match.)*
>
> > [!success] Answer
> > (a) $f_e = 200\text{ Hz}$, $f_{\text{comm}} = 1200\text{ Hz}$, $t_{\text{step}} = 0.833\text{ ms}$; (b) $K_{e,\text{SI}} = 0.1146\text{ V/(rad/s)}$, $K_t = 0.1146\text{ N}\cdot\text{m/A}$; (c) $I_{\text{bus}} = 13.33\text{ A}$, $T_d = 1.53\text{ N}\cdot\text{m}$, $P_d = 480\text{ W}$.

## 4. Stepper motors and open-loop positioning drives

A **stepper motor** is a square-flanged electric motor (commonly standardized in NEMA 17, NEMA 23, or NEMA 34 frame sizes) mounted directly to lead screws or timing belts on 3D printers, desktop CNC routers, pick-and-place heads, and automated microscope stages. Unlike a continuous-rotation DC or induction motor, a stepper divides a full $360^\circ$ shaft turn into a fixed number of discrete angular detents: each digital pulse sent to its driver advances the rotor by one exact **step angle** $\theta_s$. Because position is tracked by counting pulses, a stepper achieves precise positioning in **open-loop control** with no encoder required, provided the load torque never exceeds the motor's pull-out torque *(Bolton Ch. 9; Alciatore & Histand Ch. 10)*.

### 4.1 Stepper motor types and step angle

Three internal rotor constructions govern step resolution and torque:

- **Variable-reluctance (VR) stepper:** A toothed soft-iron rotor with no permanent magnet aligns itself to minimize magnetic reluctance when a stator phase is energized. If the stator has $N_s$ poles and the rotor has $N_r$ teeth, the step angle is:
  $$\theta_s = \frac{360^\circ}{m N_r} = \frac{|N_s - N_r|}{N_s N_r} \times 360^\circ$$
  where $m$ is the number of stator phases. Because there is no magnet, a VR stepper has zero unpowered detent torque and low torque density *(Bolton Ch. 9)*.
- **Permanent-magnet (PM) stepper:** A radially magnetized cylindrical rotor interacts with wound stator poles. Typical step angles are coarse ($7.5^\circ$ to $15^\circ$, or $24$ to $48$ steps/rev), suited to low-cost appliances and HVAC damper louvers.
- **Hybrid stepper:** The industrial standard (NEMA 17/23/34). It combines an axially magnetized permanent magnet sandwiched between two toothed soft-iron rotor caps offset by half a tooth pitch. With $N_r = 50$ rotor teeth and $m = 2$ phases (4 steps per tooth pitch), the full-step angle is:
  $$\theta_s = \frac{360^\circ}{4 N_r} = \frac{360^\circ}{4(50)} = 1.8^\circ \quad (200\text{ full steps/rev})$$
  Fine-tooth variants with $N_r = 100$ achieve $0.9^\circ$ ($400$ full steps/rev) *(Alciatore & Histand Ch. 10; Bolton Ch. 9)*.

> [!info] Step angle and axis resolution
> The **step angle** $\theta_s$ is the angular rotation produced by one full step pulse, giving $N_{\text{steps}} = 360^\circ / \theta_s$ full steps per revolution.
>
> When a stepper with microstepping factor $k_\mu$ (e.g., $k_\mu = 1$ full step, $2$ half step, $8$ or $16$ microstep) drives a lead screw or ball screw of lead $p$ (mm/rev), the theoretical linear **axis resolution** per pulse is:
>
> Formula: $\Delta x = \dfrac{p}{N_{\text{steps}} \cdot k_\mu}$
>
> Units: $\text{mm/pulse}$ or $\mu\text{m/pulse}$.
>
> *(Alciatore & Histand Ch. 10; Bolton Ch. 9)*

### 4.2 Excitation modes and constant-current chopper drivers

A two-phase hybrid stepper (Phases A and B) can be energized in four ways:

1. **Wave drive (1-phase-on):** Only one coil conducts at a time ($A+ \to B+ \to A- \to B-$). Uses less power but produces about $30\%$ less torque ($1/\sqrt{2} \approx 0.707$) than 2-phase-on full stepping.
2. **Full-step (2-phase-on):** Both coils conduct simultaneously ($A+B+ \to A-B+ \to A-B- \to A+B-$), producing full rated holding torque at the standard $1.8^\circ$ step angle.
3. **Half-step:** Alternates 1-phase-on and 2-phase-on states ($A+ \to A+B+ \to B+ \to A-B+ \dots$), doubling resolution to $0.9^\circ$ ($400$ steps/rev) and reducing mechanical resonance.
4. **Microstepping:** Uses dual PWM current-controlled H-bridges to proportion the two coil currents sinusoidally:
   $$I_A = I_{\max} \cos\theta_e, \qquad I_B = I_{\max} \sin\theta_e$$
   dividing each full step into $k_\mu = 4, 8, 16, \text{or } 256$ sub-steps. Microstepping dramatically smooths low-speed motion and suppresses resonance, though incremental torque per microstep drops sharply as $k_\mu$ grows, so static positioning accuracy still remains bounded by mechanical friction and tooth tolerances *(Alciatore & Histand Ch. 10)*.

**Unipolar versus bipolar chopper drivers:** A **unipolar** stepper has center-tapped windings that simplify switching (four low-side transistors) but energize only half the copper at any instant, losing roughly $30\%$ of torque compared to a **bipolar** stepper driven by two full H-bridges. At high stepping speeds, winding inductance $L$ opposes rapid current buildup ($di/dt = V / L$), starving the motor of torque. Modern **bipolar chopper drivers** solve this by supplying a high bus voltage ($V_{\text{bus}} = 5\times$ to $20\times$ the motor's nominal $I R$ voltage, e.g., $24\text{ to }48\text{ V}$ for a $3\text{ V}$ coil) to force current up rapidly, then PWM-chopping the H-bridge as soon as a sense resistor detects the rated current limit $I_{\max}$ *(Alciatore & Histand Ch. 10; Bolton Ch. 9)*.

### 4.3 Torque-speed envelope, resonance and step loss

A stepper motor's torque decays monotonically with speed because back EMF and inductive $L\,di/dt$ delay limit how much current enters each coil during each shrinking step period. Three torque ratings define its datasheet envelope:

- **Holding torque ($T_H$):** Maximum static external torque the energized motor can resist at zero speed without slipping to the next pole.
- **Detent (cogging) torque:** Small residual holding torque produced solely by the permanent magnet when power is OFF.
- **Pull-in torque curve (start/stop region):** Maximum load torque against which the motor can start, stop, or reverse instantaneously without losing steps.
- **Pull-out torque curve (slew region):** Maximum load torque the motor can carry while already running, reached only by smoothly ramping pulse frequency up from the start/stop region (trapezoidal or S-curve acceleration profile).

If load torque or acceleration torque exceeds the pull-out curve even briefly, the rotor slips backward by full pole pitches (**step loss**). Because open-loop steppers have no encoder, the controller never knows steps were lost and every subsequent cut or placement is permanently offset. Engineers therefore design stepper axes with a **torque safety factor of $1.5$ to $2.0$** below the pull-out curve at operating speed and avoid prolonged dwelling in the **mid-band resonance** zone (typically $100\text{ to }300\text{ full steps/s}$) where rotor inertia and magnetic spring stiffness oscillate together *(Bolton Ch. 9; Alciatore & Histand Ch. 10)*.

![[act-04-stepper-modes-and-torque.webp|480]]
*Stator flux phasor positions for full-step, half-step, and $1/8$ microstepping alongside the stepper pull-in (start/stop) and pull-out (slew) torque-speed envelope. Based on Bolton Ch. 9 and Alciatore & Histand Ch. 10.*

> [!tip] Quick fact
> Stepper motors lose torque rapidly at high speed and fail silently by **losing steps** if overloaded. Always size a stepper with a $1.5\times$ to $2.0\times$ margin below the **pull-out torque** at the target pulse rate, and use a high-voltage constant-current chopper driver to extend high-speed torque.

> [!example] Worked Example 4. Hybrid stepper motor and ball-screw axis sizing *(Board-format worked example)*
> A 2-phase hybrid stepper motor with a standard $1.8^\circ$ full-step angle ($200\text{ steps/rev}$) is driven by a bipolar chopper driver set to $1/8$ microstepping ($k_\mu = 8$). The motor couples directly to a precision ball screw of lead $p = 5.0\text{ mm/rev}$ and mechanical efficiency $\eta_s = 0.90$. The axis must traverse at $v = 40\text{ mm/s}$ while pushing an axial cutting thrust of $F_a = 420\text{ N}$. Determine: (a) microsteps per revolution and linear axis resolution $\Delta x$, (b) required screw rotational speed $N$ and driver pulse frequency $f_{\text{pulse}}$ (plus full-step equivalent rate), and (c) required motor torque $T_{\text{req}}$ and minimum datasheet pull-out torque for a safety factor $\text{SF} = 1.5$.
>
> **Basis.** Steady traverse velocity (zero acceleration torque during cut); ideal ball-screw power relation $T \omega \eta_s = F_a v$, giving $T_{\text{req}} = F_a p / (2\pi \eta_s)$.
>
> **Step 1. Microsteps per revolution and linear resolution**
> $$N_{\text{steps}} = \frac{360^\circ}{1.8^\circ} = 200\text{ full steps/rev}$$
> $$N_{\mu\text{steps}} = N_{\text{steps}} \cdot k_\mu = (200)(8) = 1600\text{ microsteps/rev}$$
> $$\Delta x = \frac{p}{N_{\mu\text{steps}}} = \frac{5.0\text{ mm/rev}}{1600\text{ microsteps/rev}} = 0.003125\text{ mm} = 3.125\ \mu\text{m/microstep}$$
>
> **Step 2. Screw speed and required step pulse frequency**
> $$n = \frac{v}{p} = \frac{40\text{ mm/s}}{5.0\text{ mm/rev}} = 8.0\text{ rev/s}$$
> $$N = (8.0\text{ rev/s})(60\text{ s/min}) = 480\text{ rpm}$$
> $$f_{\text{pulse}} = n \cdot N_{\mu\text{steps}} = (8.0\text{ rev/s})(1600\text{ microsteps/rev}) = 12{,}800\text{ Hz} = 12.8\text{ kHz}$$
> $$f_{\text{full,eq}} = n \cdot N_{\text{steps}} = (8.0\text{ rev/s})(200\text{ full steps/rev}) = 1600\text{ full steps/s}$$
>
> **Step 3. Required motor torque and minimum pull-out torque**
> $$T_{\text{req}} = \frac{F_a p}{2\pi \eta_s} = \frac{(420\text{ N})(0.0050\text{ m/rev})}{2\pi (0.90)} = \frac{2.10}{5.6549} = 0.3714\text{ N}\cdot\text{m}$$
> $$T_{\text{pull-out,min}} = \text{SF} \cdot T_{\text{req}} = (1.5)(0.3714\text{ N}\cdot\text{m}) = 0.557\text{ N}\cdot\text{m}$$
>
> > [!success] Answer
> > (a) $1600\text{ microsteps/rev}$, $\Delta x = 3.125\ \mu\text{m/microstep}$; (b) $N = 480\text{ rpm}$, $f_{\text{pulse}} = 12.8\text{ kHz}$ ($1600\text{ full steps/s}$); (c) $T_{\text{req}} = 0.371\text{ N}\cdot\text{m}$, minimum pull-out torque $0.557\text{ N}\cdot\text{m}$ at $1600\text{ full steps/s}$.


## 5. Servomotors, closed-loop motion drives and mechanical matching

An industrial **servomotor** is a low-inertia permanent-magnet DC or AC synchronous (PMSM) motor built as a single closed-loop axis with a high-resolution optical encoder (or resolver) bolted directly to its rear shaft and wired to a dedicated servo amplifier. You find them driving CNC machining centers, 6-axis articulated robots, and high-speed packaging lines where fast acceleration and guaranteed position accuracy under changing loads matter more than low cost. Unlike a stepper motor that draws full current even when idle and loses steps silently under overload, a servomotor draws only the current required to hold or move the load, delivers $2\times$ to $3\times$ rated torque in short bursts for rapid acceleration, and immediately flags a following-error fault if jammed *(Bolton Ch. 9; Alciatore & Histand Ch. 10)*.

### 5.1 Cascaded servo loops and hobby versus industrial servos

Industrial servo amplifiers regulate motion using three nested (**cascaded**) feedback loops ordered from fastest inner loop to slowest outer loop:

1. **Inner current (torque) loop (bandwidth $\approx 1\text{ to }5\text{ kHz}$):** Measures motor phase current with a shunt resistor or Hall sensor and adjusts PWM duty cycle so actual current tracks commanded current $i^*$ (hence commanded torque $T = K_t i^*$). Because it runs fastest, it turns the motor + power stage into an almost ideal torque source.
2. **Middle velocity loop (bandwidth $\approx 100\text{ to }500\text{ Hz}$):** Differentiates encoder position (or reads a tachometer) to compute $\omega$, compares it against velocity command $\omega^*$, and outputs the torque/current command $i^*$ through a PI controller.
3. **Outer position loop (bandwidth $\approx 10\text{ to }100\text{ Hz}$):** Compares actual encoder angle $\theta$ against the trajectory command $\theta^*$ and outputs the velocity command $\omega^*$.

A **hobby RC servomotor** (used in small robotics and educational kits) packs a brushed DC motor, high-ratio plastic/metal gearhead, output potentiometer, and analog/digital comparator into one small box. Rather than a full PWM power throttle, it reads a **$50\text{ Hz}$ ($20\text{ ms}$ period) control pulse** whose width sets the target horn angle: typically $1.0\text{ ms}$ for $0^\circ$, $1.5\text{ ms}$ for $90^\circ$ (center), and $2.0\text{ ms}$ for $180^\circ$ *(Alciatore & Histand Ch. 10)*.

### 5.2 Coupled electromechanical equations of a PM DC servomotor

Building directly on the armature KVL and torque relations in [[DC & AC machinery]], a permanent-magnet DC servomotor has constant air-gap flux $\Phi$, so the electrical and mechanical differential equations couple linearly through $K_e$ and $K_t$:

$$L_a \frac{di_a}{dt} + R_a i_a + K_e \omega = V_a(t)$$

$$J_{\text{eq}} \frac{d\omega}{dt} + B_{\text{eq}} \omega + T_L = K_t i_a(t)$$

where $J_{\text{eq}}$ is the total effective rotor-plus-reflected inertia ($\text{kg}\cdot\text{m}^2$), $B_{\text{eq}}$ is viscous damping ($\text{N}\cdot\text{m}\cdot\text{s/rad}$), and $T_L$ is external load torque.

In steady state ($di_a/dt = 0, d\omega/dt = 0$) at constant applied voltage $V_a$, eliminating $i_a$ yields the straight-line **torque-speed characteristic** of a PM DC servomotor:

$$T = \frac{K_t}{R_a} V_a - \frac{K_t K_e}{R_a}\,\omega = T_{\text{stall}} \left(1 - \frac{\omega}{\omega_{\text{nl}}}\right)$$

Two anchor points define the entire line at any applied voltage $V_a$:
- **Stall torque** (at $\omega = 0$): $T_{\text{stall}} = \dfrac{K_t V_a}{R_a}$.
- **No-load speed** (at $T = 0$): $\omega_{\text{nl}} = \dfrac{V_a}{K_e}$.

Mechanical output power $P = T \omega = T_{\text{stall}}\omega\left(1 - \omega/\omega_{\text{nl}}\right)$ is a symmetric parabola peaking at exactly **half the no-load speed** ($\omega = 0.5\,\omega_{\text{nl}}$) and **half the stall torque** ($T = 0.5\,T_{\text{stall}}$):

$$P_{\max} = \frac{1}{4} T_{\text{stall}} \omega_{\text{nl}} = \frac{V_a^2}{4 R_a} \quad (\text{since } K_t = K_e \text{ in SI})$$

Continuous thermal operation is normally restricted to lower torques ($10\%$ to $30\%$ of $T_{\text{stall}}$) so winding efficiency stays high ($75\%$ to $90\%$) and copper $I_a^2 R_a$ heating does not burn the insulation *(Alciatore & Histand Ch. 10; Bolton Ch. 9)*.

### 5.3 Gearbox inertia matching and RMS torque thermal sizing

High-speed servomotors are compact and light, whereas industrial loads (indexing tables, robot arms, conveyor drums) turn slowly with large mass moment of inertia $J_L$. Placing a speed-reducing gearbox of ratio $N_g = \omega_m / \omega_L > 1$ between motor and load multiplies torque by $N_g \eta_g$, divides load speed by $N_g$, and reduces load inertia seen by the motor by the **square of the gear ratio**.

Why $N_g^2$? Kinetic energy must be invariant whether expressed at the load shaft or at the motor shaft:

$$\frac{1}{2} J_{\text{ref}} \omega_m^2 = \frac{1}{2} J_L \omega_L^2 = \frac{1}{2} J_L \left(\frac{\omega_m}{N_g}\right)^2 \implies J_{\text{ref}} = \frac{J_L}{N_g^2}$$

The total effective inertia at the motor shaft (neglecting gearbox inertia, or adding $J_g$ to $J_m$) is $J_{\text{eq}} = J_m + J_L / N_g^2$. For a frictionless load accelerated by motor torque $T_m$, the load angular acceleration is:

$$\alpha_L = \frac{\alpha_m}{N_g} = \frac{T_m}{N_g (J_m + J_L / N_g^2)} = \frac{T_m N_g}{N_g^2 J_m + J_L}$$

Differentiating $\alpha_L$ with respect to $N_g$ and setting $d\alpha_L / dN_g = 0$ yields the **optimal gear ratio for maximum load acceleration** (the **inertia-matching condition**):

$$N_g^* = \sqrt{\frac{J_L}{J_m}} \qquad \Longleftrightarrow \qquad J_{\text{ref}} = \frac{J_L}{(N_g^*)^2} = J_m$$

At $N_g^*$, half of the motor's torque accelerates its own rotor and half accelerates the load. In practical servo tuning, keeping the **inertia mismatch ratio** $R_J = J_{\text{ref}} / J_m \le 5$ (and ideally $1$ to $3$ for high-bandwidth CNC or robot axes) prevents sluggish response and resonant instability *(Bolton Ch. 9; Alciatore & Histand Ch. 10)*.

Because a servo's torque limit is governed by winding heat ($P_{\text{cu}} = I_a^2 R_a \propto T^2$), a motor running an intermittent trapezoidal move profile (accelerate, cruise, decelerate, dwell) is sized against its **root-mean-square (RMS) torque** over the full cycle time $t_{\text{cyc}} = \sum t_i$:

$$T_{\text{rms}} = \sqrt{\frac{T_1^2 t_1 + T_2^2 t_2 + T_3^2 t_3 + \dots + T_n^2 t_n}{t_1 + t_2 + t_3 + \dots + t_n}}$$

A motor passes thermal and dynamic sizing only if **both** conditions hold: $T_{\text{rms}} \le T_{\text{cont,rated}}$ (continuous thermal limit) and $\max(|T_i|) \le T_{\text{peak,rated}}$ (intermittent peak limit).

![[act-05-servo-cascade-and-inertia.webp|480]]
*Cascaded position-velocity-current servo control loops, PM DC servo torque-speed and parabolic power curves, and load acceleration versus gear ratio showing the $J_{\text{ref}} = J_m$ optimum. Based on Bolton Ch. 9 and Alciatore & Histand Ch. 10.*

> [!tip] Quick fact
> Load inertia reflects across a gear ratio $N_g$ as $J_{\text{ref}} = J_L / N_g^2$ (squared!), while load torque reflects as $T_{L,\text{ref}} = T_L / (N_g \eta_g)$ (linear). Maximum load acceleration occurs at the inertia-matched ratio $N_g^* = \sqrt{J_L / J_m}$.

> [!example] Worked Example 5. Servo inertia matching and RMS torque sizing *(Board-format worked example)*
> A rotary indexing table has load inertia $J_L = 0.036\text{ kg}\cdot\text{m}^2$ and constant bearing/seal friction torque $T_f = 1.2\text{ N}\cdot\text{m}$. It is driven by a servomotor with rotor inertia $J_m = 4.0 \times 10^{-4}\text{ kg}\cdot\text{m}^2$ through a planetary gearbox of efficiency $\eta_g = 0.92$ (neglect gearbox internal inertia). (a) Compute the optimal gear ratio $N_g^*$ for maximum load acceleration. (b) If a standard $N_g = 10:1$ gearbox is installed, find reflected inertia $J_{\text{ref}}$, inertia ratio $R_J$, and total effective inertia $J_{\text{eq}}$ at the motor shaft. (c) The table runs a repeating $2.0\text{ s}$ cycle: accelerate from rest to $\omega_L = 10.0\text{ rad/s}$ in $t_1 = 0.20\text{ s}$, cruise at $10.0\text{ rad/s}$ for $t_2 = 0.80\text{ s}$, decelerate to rest in $t_3 = 0.20\text{ s}$, and dwell at rest for $t_4 = 0.80\text{ s}$. Calculate the motor torque in each interval and the cycle RMS torque $T_{\text{rms}}$.
>
> **Basis.** Rigid shaft coupling; during driving intervals gearbox efficiency divides load torque ($\div \eta_g$); during deceleration where load inertia back-drives the gearbox ($J_L \alpha_L > T_f$), gearbox friction assists braking so the load torque reaching the motor is multiplied by $\eta_g$.
>
> **Step 1. Optimal gear ratio $N_g^*$**
> $$N_g^* = \sqrt{\frac{J_L}{J_m}} = \sqrt{\frac{0.036\text{ kg}\cdot\text{m}^2}{4.0 \times 10^{-4}\text{ kg}\cdot\text{m}^2}} = \sqrt{90} = 9.49$$
> *(A standard $10:1$ planetary gearbox sits right next to the optimum.)*
>
> **Step 2. Reflected inertia and inertia ratio with $N_g = 10$**
> $$J_{\text{ref}} = \frac{J_L}{N_g^2} = \frac{0.036\text{ kg}\cdot\text{m}^2}{10^2} = 3.60 \times 10^{-4}\text{ kg}\cdot\text{m}^2$$
> $$R_J = \frac{J_{\text{ref}}}{J_m} = \frac{3.60 \times 10^{-4}}{4.0 \times 10^{-4}} = 0.90 \quad (\text{well below } 5,\text{ ideal match})$$
> $$J_{\text{eq}} = J_m + J_{\text{ref}} = (4.0 + 3.6) \times 10^{-4} = 7.60 \times 10^{-4}\text{ kg}\cdot\text{m}^2$$
>
> **Step 3. Angular accelerations and phase torques**
> $$\alpha_L = \frac{\omega_L}{t_1} = \frac{10.0\text{ rad/s}}{0.20\text{ s}} = 50.0\text{ rad/s}^2, \qquad \alpha_m = N_g \alpha_L = (10)(50.0) = 500\text{ rad/s}^2$$
> *Acceleration ($t_1 = 0.20\text{ s}$):*
> $$T_{m1} = J_m \alpha_m + \frac{J_L \alpha_L + T_f}{N_g \eta_g} = (4.0 \times 10^{-4})(500) + \frac{(0.036)(50.0) + 1.2}{(10)(0.92)} = 0.200 + \frac{3.00}{9.20} = 0.5261\text{ N}\cdot\text{m}$$
> *Constant velocity ($t_2 = 0.80\text{ s}$):*
> $$T_{m2} = \frac{T_f}{N_g \eta_g} = \frac{1.2\text{ N}\cdot\text{m}}{(10)(0.92)} = 0.1304\text{ N}\cdot\text{m}$$
> *Deceleration ($t_3 = 0.20\text{ s}$; note $T_f - J_L\alpha_L = 1.2 - 1.8 = -0.60\text{ N}\cdot\text{m}$, back-driving):*
> $$T_{m3} = -J_m \alpha_m + \frac{(T_f - J_L \alpha_L)\eta_g}{N_g} = -(4.0 \times 10^{-4})(500) + \frac{(-0.60)(0.92)}{10} = -0.200 - 0.0552 = -0.2552\text{ N}\cdot\text{m}$$
> *Dwell ($t_4 = 0.80\text{ s}$):* $T_{m4} = 0\text{ N}\cdot\text{m}$.
>
> **Step 4. Cycle RMS torque $T_{\text{rms}}$**
> $$T_{\text{rms}} = \sqrt{\frac{(0.5261)^2(0.20) + (0.1304)^2(0.80) + (-0.2552)^2(0.20) + 0}{2.0\text{ s}}}$$
> $$T_{\text{rms}} = \sqrt{\frac{0.05536 + 0.01360 + 0.01303}{2.0}} = \sqrt{0.04100} = 0.2025\text{ N}\cdot\text{m}$$
>
> > [!success] Answer
> > (a) $N_g^* = 9.49$; (b) $J_{\text{ref}} = 3.60 \times 10^{-4}\text{ kg}\cdot\text{m}^2$, $R_J = 0.90$, $J_{\text{eq}} = 7.60 \times 10^{-4}\text{ kg}\cdot\text{m}^2$; (c) $T_{m1} = 0.526\text{ N}\cdot\text{m}$, $T_{m2} = 0.130\text{ N}\cdot\text{m}$, $T_{m3} = -0.255\text{ N}\cdot\text{m}$, $T_{\text{rms}} = 0.203\text{ N}\cdot\text{m}$ (motor must be rated $\ge 0.21\text{ N}\cdot\text{m}$ continuous and $\ge 0.53\text{ N}\cdot\text{m}$ peak).

## 6. Pneumatic and hydraulic fluid-power actuators

When a machine must clamp a stamping die with $100\text{ kN}$ of thrust, lift a $20\text{ ton}$ excavator boom, or snap a packaging pusher back and forth $120$ times a minute without overheating a motor, engineers turn from electric drives to **fluid-power actuators**. Physically, a fluid-power cylinder is a honed steel or aluminum barrel closed at both ends, housing a sealed piston welded to a chrome-plated steel rod that slides through a gland seal to push or pull the mechanism. Pressurized fluid enters through threaded ports on either side of the piston, directed by spool-type directional control valves mounted on a manifold block *(Esposito Ch. 6 to 9; Bolton Ch. 7)*.

### 6.1 Pneumatic versus hydraulic actuation

Both pneumatic and hydraulic systems obey Pascal's law ($F = P A$), yet the compressibility of their working fluids splits their engineering roles cleanly:

| Property | Pneumatic Actuators (Compressed Air) | Hydraulic Actuators (Mineral Oil / Fire-Resistant Fluid) |
|---|---|---|
| Typical working pressure | $5\text{ to }7\text{ bar}$ ($0.5\text{ to }0.7\text{ MPa}$, up to $10\text{ bar}$) | $70\text{ to }350\text{ bar}$ ($7\text{ to }35\text{ MPa}$) |
| Fluid compressibility | Highly compressible (spongy, compliant) | Virtually incompressible (bulk modulus $\beta \approx 1.4\text{ to }1.7\text{ GPa}$, very stiff) |
| Force density | Low to moderate (up to $\sim 30\text{ kN}$) | Very high ($10\text{ kN}$ to $> 2\text{ MN}$ in compact cylinders) |
| Speed & positioning | Very fast end-to-end ($0.5\text{ to }2\text{ m/s}$); hard-stop positioning | Moderate speed; precise intermediate positioning via servovalves |
| Return line & exhaust | Exhausts directly to atmosphere (no return pipe) | Closed loop back to reservoir tank (leaks are messy/fire hazard) |
| Air/fluid prep | FRL unit (Filter, Regulator, Lubricator) + dryer | Reservoir, pump, relief valve, high-pressure micron filter, cooler |

> [!tip] Quick fact
> Pneumatics excels at fast, clean, low-cost point-to-point clamping and pick-and-place between mechanical end stops ($5\text{ to }7\text{ bar}$). Hydraulics dominates high-force, high-stiffness heavy loads ($70\text{ to }350\text{ bar}$) where air compressibility would cause bouncing and poor position control.

### 6.2 Linear cylinders and rotary fluid motors

A **single-acting cylinder** applies fluid pressure on one side of the piston only and relies on an internal return spring or gravity to retract. A **double-acting cylinder** pressurizes either the **cap end** (blank end, full bore area) to extend or the **rod end** (annular area) to retract:

$$A_{\text{cap}} = \frac{\pi}{4} D_p^2, \qquad A_{\text{rod}} = \frac{\pi}{4}\left(D_p^2 - d_r^2\right)$$

Because the piston rod occupies part of the rod-end face, $A_{\text{rod}} < A_{\text{cap}}$. At the same supply pressure $P$ and volumetric flow rate $Q$, every standard single-rod double-acting cylinder exhibits an unavoidable asymmetry:
- **Extension stroke (stronger, slower):**
  $$F_{\text{ext}} = P A_{\text{cap}} \eta_m, \qquad v_{\text{ext}} = \frac{Q}{A_{\text{cap}}}$$
- **Retraction stroke (weaker, faster):**
  $$F_{\text{ret}} = P A_{\text{rod}} \eta_m, \qquad v_{\text{ret}} = \frac{Q}{A_{\text{rod}}} > v_{\text{ext}}$$

where $\eta_m$ (typically $0.90\text{ to }0.98$, or $1.0$ for theoretical calculations) accounts for piston/rod seal friction. **Hydraulic power** delivered to the actuator is $P_{\text{hyd}} = P Q$ (in watts when $P$ is in $\text{Pa}$ and $Q$ is in $\text{m}^3\text{/s}$). For long push strokes, the extended steel piston rod carries compressive load as a slender column and must be checked against **Euler buckling** using its end-mounting factor (from Machine Design), and heavy loads require built-in **end-of-stroke cushioning** orifices to decelerate the piston without slamming the cylinder heads *(Esposito Ch. 6; Bolton Ch. 7)*.

In pneumatic sizing, air compressors are rated in **free air delivery (FAD)**, the equivalent volume flow rate expanded back to atmospheric pressure $P_{\text{atm}} = 1.013\text{ bar}$ ($101.3\text{ kPa}$). Assuming isothermal expansion to ambient temperature, a double-acting pneumatic cylinder of stroke $L$ cycling at $n$ full cycles/min at gauge pressure $P_g$ consumes:

$$Q_{\text{FAD}} = (A_{\text{cap}} + A_{\text{rod}}) L \cdot n \cdot \left(\frac{P_g + P_{\text{atm}}}{P_{\text{atm}}}\right)$$

**Rotary fluid motors** (gear, vane, and axial-piston hydraulic motors) convert pressure drop $\Delta P$ and flow $Q$ into continuous shaft rotation. For volumetric displacement $V_d$ ($\text{m}^3\text{/rev}$), volumetric efficiency $\eta_v$, and mechanical efficiency $\eta_m$:

$$T_{\text{actual}} = \frac{\Delta P \cdot V_d}{2\pi}\,\eta_m, \qquad N = \frac{Q\,\eta_v}{V_d}$$

### 6.3 Directional control valves, flow control and servovalves

**Directional control valves (DCVs)** route pressurized fluid to extend, retract, or stop an actuator. Under **ISO 1219** schematic notation, a DCV is written as **$P/S$** (**number of ports / number of discrete spool positions**):
- **3/2 valve:** 3 ports (Pressure, Actuator A, Exhaust), 2 positions; standard driver for **single-acting pneumatic cylinders**.
- **5/2 valve:** 5 ports (1 Pressure, 2 & 4 Actuator ports, 3 & 5 independent Exhausts), 2 positions; standard driver for **double-acting pneumatic cylinders** because separate exhaust ports allow independent extension and retraction speed throttles.
- **4/2 and 4/3 valves:** 4 ports ($P, T, A, B$), 2 or 3 positions; standard in **hydraulics** where all return oil shares one Tank ($T$) line. In a 4/3 valve, the center (neutral) spool geometry defines rest behavior:
  - **Closed center:** All four ports blocked; locks the cylinder in place (requires variable-displacement pump or relief unloading).
  - **Tandem center:** $A$ and $B$ blocked (cylinder locked), while $P$ connects directly to $T$ so a fixed-displacement pump unloads at low pressure without overheating oil.
  - **Open center:** All four ports connected to $T$; pump unloads and cylinder floats freely.
  - **Float center:** $P$ blocked, $A$ and $B$ connected to $T$; cylinder can be pushed manually while maintaining system pressure for other axes *(Esposito Ch. 8; Bolton Ch. 7)*.

**Meter-in versus meter-out flow control:** Speed of a fluid cylinder is adjusted using a needle throttle valve with a parallel bypass check valve (free flow in one direction, metered flow in the other). **Meter-in** restricts fluid *entering* the cylinder; it works only for resistive loads and loses control if an overrunning load (such as lowering a heavy weight) pulls the piston faster than fluid enters. **Meter-out** restricts fluid *leaving* the cylinder, creating positive back-pressure that holds the piston firmly against overrunning loads and eliminates stick-slip chatter in pneumatic cylinders; meter-out is the industrial default for pneumatic speed control and vertical hydraulic loads *(Esposito Ch. 9)*.

For continuous closed-loop force or position control (flight simulators, fatigue test rigs, CNC press brakes), on-off solenoid DCVs are replaced by **proportional valves** (modulated via PWM current with a small high-frequency **dither** signal to overcome spool stiction) or high-bandwidth **electrohydraulic servovalves** (flapper-nozzle torque motor driving a precision zero-lap spool). Every hydraulic circuit also requires a **pressure relief valve** immediately downstream of the positive-displacement pump to dump excess flow back to tank if a cylinder dead-heads or jams *(Esposito Ch. 8, 13)*.

![[act-06-fluid-power-cylinders-valves.webp|480]]
*Double-acting cylinder differential areas governing extension force versus retraction speed, and ISO 1219 schematic symbols for a 5/2 pneumatic valve and a 4/3 closed-center hydraulic valve. Based on Esposito Ch. 6 and 8 and Bolton Ch. 7.*

> [!example] Worked Example 6. Hydraulic cylinder sizing and pneumatic free air delivery *(Board-format worked example)*
> **(Part A, Hydraulic):** A double-acting hydraulic cylinder has bore diameter $D_p = 80\text{ mm}$ and piston rod diameter $d_r = 40\text{ mm}$. A hydraulic pump supplies oil at $P = 14\text{ MPa}$ ($140\text{ bar}$) and flow rate $Q = 24\text{ L/min}$. Neglecting seal friction and line losses, determine: (a) cap-end and rod-end effective areas, (b) extension and retraction forces, (c) extension and retraction speeds, and (d) hydraulic power delivered to the cylinder.
> **(Part B, Pneumatic):** A double-acting pneumatic cylinder has bore $D = 50\text{ mm}$, rod $d = 20\text{ mm}$, and stroke $L = 200\text{ mm}$. It operates at $P_g = 6.0\text{ bar}$ gauge ($P_{\text{atm}} = 1.013\text{ bar}$) at $15$ full double-acting cycles per minute. Compute the required compressor free air delivery $Q_{\text{FAD}}$ in $\text{L/min}$.
>
> **Basis.** Incompressible hydraulic oil in Part A ($\eta_m = 1.0$); isothermal ideal-gas compression ratio $(P_g + P_{\text{atm}})/P_{\text{atm}}$ in Part B.
>
> **Step 1. Hydraulic cylinder effective areas**
> $$A_{\text{cap}} = \frac{\pi}{4} D_p^2 = \frac{\pi}{4} (0.080\text{ m})^2 = 5.0265 \times 10^{-3}\text{ m}^2 = 50.27\text{ cm}^2$$
> $$A_{\text{rod}} = \frac{\pi}{4} (D_p^2 - d_r^2) = \frac{\pi}{4} \left[(0.080\text{ m})^2 - (0.040\text{ m})^2\right] = 3.7699 \times 10^{-3}\text{ m}^2 = 37.70\text{ cm}^2$$
>
> **Step 2. Hydraulic forces, speeds and power**
> $$F_{\text{ext}} = P A_{\text{cap}} = (14 \times 10^6\text{ N/m}^2)(5.0265 \times 10^{-3}\text{ m}^2) = 70{,}372\text{ N} = 70.4\text{ kN}$$
> $$F_{\text{ret}} = P A_{\text{rod}} = (14 \times 10^6\text{ N/m}^2)(3.7699 \times 10^{-3}\text{ m}^2) = 52{,}779\text{ N} = 52.8\text{ kN}$$
> $$Q = \frac{24\text{ L/min}}{60{,}000\text{ L/(min}\cdot\text{m}^3\text{/s)}} = 4.00 \times 10^{-4}\text{ m}^3\text{/s}$$
> $$v_{\text{ext}} = \frac{Q}{A_{\text{cap}}} = \frac{4.00 \times 10^{-4}\text{ m}^3\text{/s}}{5.0265 \times 10^{-3}\text{ m}^2} = 0.0796\text{ m/s} = 79.6\text{ mm/s}$$
> $$v_{\text{ret}} = \frac{Q}{A_{\text{rod}}} = \frac{4.00 \times 10^{-4}\text{ m}^3\text{/s}}{3.7699 \times 10^{-3}\text{ m}^2} = 0.1061\text{ m/s} = 106.1\text{ mm/s} \quad \left(\frac{v_{\text{ret}}}{v_{\text{ext}}} = \frac{4}{3} = 1.333\right)$$
> $$P_{\text{hyd}} = P Q = (14 \times 10^6\text{ Pa})(4.00 \times 10^{-4}\text{ m}^3\text{/s}) = 5600\text{ W} = 5.60\text{ kW}$$
>
> **Step 3. Pneumatic cylinder volume per cycle and free air delivery**
> $$V_{\text{cyc}} = (A_{\text{cap,pn}} + A_{\text{rod,pn}}) L = \frac{\pi}{4}\left[0.050^2 + (0.050^2 - 0.020^2)\right](0.200\text{ m}) = 7.226 \times 10^{-4}\text{ m}^3 = 0.7226\text{ L/cycle}$$
> $$Q_{\text{FAD}} = V_{\text{cyc}} \cdot n \cdot \frac{P_g + P_{\text{atm}}}{P_{\text{atm}}} = (0.7226\text{ L/cycle})(15\text{ cycles/min})\left(\frac{6.0 + 1.013}{1.013}\right) = (10.839)(6.923) = 75.0\text{ L/min}$$
>
> > [!success] Answer
> > **Part A:** (a) $A_{\text{cap}} = 50.27\text{ cm}^2$, $A_{\text{rod}} = 37.70\text{ cm}^2$; (b) $F_{\text{ext}} = 70.4\text{ kN}$, $F_{\text{ret}} = 52.8\text{ kN}$; (c) $v_{\text{ext}} = 79.6\text{ mm/s}$, $v_{\text{ret}} = 106.1\text{ mm/s}$; (d) $P_{\text{hyd}} = 5.60\text{ kW}$. **Part B:** $Q_{\text{FAD}} = 75.0\text{ L/min}$ (free air).

## 7. Electromagnetic solenoids, relays and specialty actuators

Not every mechanical motion needs a spinning motor or a pressurized fluid line. Short-stroke locking pins, fuel injectors, hydraulic valve spools, optical mirror tilts, and semiconductor wafer stages rely on direct linear electromagnetic or solid-state actuators that eliminate gears and bearings altogether *(Bolton Ch. 7, 9; Alciatore & Histand Ch. 10)*.

### 7.1 Electromagnetic solenoids and PWM hold reduction

A **linear solenoid** consists of a cylindrical copper coil wound around a hollow nonmagnetic bobbin containing a movable ferromagnetic iron plunger separated from a fixed iron stop by an air gap $g$. When energized, the coil creates magnetic flux that pulls the plunger inward to close the air gap and minimize magnetic reluctance (the same air-gap energy mechanism developed in [[DC & AC machinery]]).

By virtual work on the magnetic field energy stored in the air gap ($W_m = \frac{1}{2} L(g) i^2 = \frac{B^2 A g}{2\mu_0}$), neglecting iron core reluctance and fringing gives the magnetic pull force:

$$F = \left|\frac{dW_m}{dg}\right| = \frac{B^2 A}{2\mu_0} = \frac{\mu_0 A (N I)^2}{2 g^2}$$

where $B = \mu_0 N I / g$ is the air-gap flux density ($\text{T}$), $A$ is the plunger cross-sectional area ($\text{m}^2$), $N$ is the coil turn count, $I$ is coil current ($\text{A}$), and $\mu_0 = 4\pi \times 10^{-7}\text{ H/m}$.

Because $F \propto 1/g^2$, solenoid force is **weakest at the start of stroke** (largest air gap) and rises steeply as the plunger seats (until the iron core magnetically saturates around $1.4\text{ to }1.8\text{ T}$). That $1/g^2$ law dictates two practical design features:
- **Peak-and-hold (PWM) driving:** A solenoid requires full current $I_{\text{pull}}$ only during the $10\text{ to }50\text{ ms}$ needed to pull the plunger across the initial gap. Once seated ($g \approx 0$), dropping the PWM duty cycle to cut current by $50\%$ to $70\%$ still holds the plunger firmly while cutting $I^2 R$ coil heating by $75\%$ to $90\%$.
- **AC solenoids and shading rings:** In an AC solenoid, instantaneous flux crosses zero twice per line cycle ($120\text{ Hz}$ on a $60\text{ Hz}$ grid), causing the plunger to chatter loudly unless a copper **shading ring** embedded in the pole face creates a phase-shifted secondary flux that never reaches zero simultaneously. Also, if an AC solenoid plunger jams open (large $g$), coil inductance $L$ stays low and excessive inrush current will burn out the coil quickly, whereas a DC solenoid's steady current is limited strictly by coil resistance $R$ *(Bolton Ch. 9; Alciatore & Histand Ch. 10)*.
- **Flyback diode:** Every DC solenoid driven by a transistor must include an anti-parallel flyback diode (Section 1.2) across the coil; for faster release times, a Zener diode in series with the flyback diode dissipates the stored $\frac{1}{2} L I^2$ energy at a higher clamping voltage.

### 7.2 Electromechanical relays versus solid-state relays (SSR)

A **relay** is an electrically isolated switch that lets a low-power controller turn a high-power AC or DC load on and off (introduced in [[Electronics & instrumentation devices]]):

- **Electromechanical relay (EMR):** Uses a miniature solenoid coil to snap physical metal contacts closed. Provides true physical air-gap isolation, very low on-resistance (milliohms, negligible heat), and handles AC or DC loads identically. Drawbacks: mechanical contact bounce ($2\text{ to }10\text{ ms}$), contact arcing and wear over $10^5\text{ to }10^6$ cycles, slow switching ($5\text{ to }20\text{ ms}$), and audible clicking.
- **Solid-state relay (SSR):** Uses an internal LED optocoupler firing a **TRIAC / back-to-back SCRs** (for AC loads) or **power MOSFETs** (for DC loads) with zero moving parts. Switching is silent, bounce-free, and lasts billions of cycles. AC SSRs come in **zero-crossing** types (which turn on only when the AC sine wave crosses $0\text{ V}$, suppressing electromagnetic interference on resistive heaters) and **random-turn-on** types (needed for phase-angle dimming and inductive motor loads). Drawbacks: $1\text{ to }2\text{ V}$ forward voltage drop requiring a heatsink at high currents, small off-state leakage current, and susceptibility to transient voltage spikes *(Bolton Ch. 9; Alciatore & Histand Ch. 10)*.

### 7.3 Piezoelectric, voice-coil and shape-memory actuators

- **Piezoelectric actuators:** Certain ceramic crystals (notably lead zirconate titanate, **PZT**) expand mechanically when an electric field is applied (**inverse piezoelectric effect**). Because a single ceramic wafer expands by only $\sim 0.1\%$ of its thickness, practical **piezo stacks** bond $n$ thin layers mechanically in series and electrically in parallel so low voltages ($60\text{ to }200\text{ V}$) generate usable travel. The unloaded (free) displacement $\Delta L_0$ and maximum **blocking force** $F_{\text{block}}$ (at zero displacement) are:
  $$\Delta L_0 = n\, d_{33}\, V, \qquad F_{\text{block}} = k_p \Delta L_0$$
  where $d_{33}$ is the longitudinal piezoelectric charge constant ($\text{m/V}$ or $\text{C/N}$, typically $300\text{ to }650 \times 10^{-12}\text{ m/V}$ for PZT) and $k_p$ is the stack's axial stiffness ($\text{N/m}$). When pushing against an external elastic load of stiffness $k_L$, force equilibrium gives the loaded displacement:
  $$\Delta L = \Delta L_0 \left(\frac{k_p}{k_p + k_L}\right)$$
  Piezo stacks offer **sub-nanometer resolution**, **kilohertz bandwidth**, and **zero holding power** (purely capacitive load at DC), making them standard in diesel fuel injectors, AFM/optical stages, and active vibration cancellation. Their trade-offs are tiny stroke ($10\text{ to }200\ \mu\text{m}$), $10\%$ to $15\%$ open-loop hysteresis, and vulnerability to tensile/shear loads *(Bolton Ch. 9)*.
- **Voice-coil actuators (VCAs):** A direct-drive linear electromagnetic actuator consisting of a light copper coil moving freely inside a permanent-magnet air gap, governed by the Lorentz force $F = B l i$. With zero iron cogging, zero backlash, and force strictly proportional to current, VCAs position hard-disk read/write heads, optical lenses, and high-speed semiconductor wire bonders over strokes of $1\text{ to }50\text{ mm}$.
- **Shape-memory alloy (SMA) actuators:** Nickel-titanium alloys (**Nitinol**) contract by $3\%$ to $5\%$ with high force-to-weight ratio when heated above their martensite-to-austenite transformation temperature by an electric current pulse ($I^2 R$ Joule heating). They are compact and silent, but thermal cooling limits their bandwidth to $< 1\text{ to }2\text{ Hz}$ and thermodynamic efficiency to $< 5\%$ *(Bolton Ch. 9)*.

### 7.4 Actuator selection summary

| Actuator Family | Typical Stroke / Motion | Force / Torque Density | Speed / Bandwidth | Precision & Repeatability | Main Limitation |
|---|---|---|---|---|---|
| **PM DC / BLDC + Screw** | $20\text{ mm}$ to $2\text{ m}$ (or rot.) | Medium | High | High (with encoder) | Gearbox backlash, brush wear (DC) |
| **Hybrid Stepper** | $20\text{ mm}$ to $1\text{ m}$ (or rot.) | Medium (at low speed) | Low to medium | Good open-loop | Torque drops with speed; step loss |
| **AC Servo (PMSM)** | Continuous / multi-axis | High | Very high | Very high (closed-loop) | Highest drive & encoder cost |
| **Pneumatic Cylinder** | $10\text{ mm}$ to $1.5\text{ m}$ | Low to medium | Very fast (point-to-point) | Low mid-stroke (compressible) | Air cost, noisy exhaust, spongy |
| **Hydraulic Cylinder** | $30\text{ mm}$ to $5\text{ m}$ | Highest | Medium | High (with servovalve) | Leaks, HPU footprint, maintenance |
| **Linear Solenoid** | $1\text{ to }40\text{ mm}$ | Low to medium | Fast ($10\text{ to }50\text{ ms}$) | Two-state (on/off) | $F \propto 1/g^2$ rapid decay with stroke |
| **Piezoelectric Stack** | $1\text{ to }200\ \mu\text{m}$ | Very high (compact) | Highest ($> 1\text{ kHz}$) | Sub-nanometer | Tiny stroke, hysteresis, brittle |

![[act-07-solenoid-piezo-selection.webp|480]]
*Solenoid magnetic pull force decay with air gap ($F \propto 1/g^2$) under pull-in versus PWM hold currents, alongside the linear actuator force-stroke selection map. Based on Bolton Ch. 7 and 9 and Alciatore & Histand Ch. 10.*

> [!example] Worked Example 7. Solenoid magnetic pull force and piezoelectric stack actuator *(Board-format worked example)*
> **(Part A, Solenoid):** A cylindrical DC plunger solenoid has pole-face area $A = 4.0\text{ cm}^2$, coil turns $N = 600$, and pull-in current $I = 1.5\text{ A}$ at an initial air gap of $g = 3.0\text{ mm}$. Neglecting iron reluctance and fringing, calculate the air-gap flux density $B$ and magnetic pull force $F$.
> **(Part B, Piezo stack):** A multilayer PZT piezoelectric stack has $n = 200$ layers, $d_{33} = 450 \times 10^{-12}\text{ m/V}$, and axial stiffness $k_p = 45\text{ N}/\mu\text{m}$. When driven at $V = 120\text{ V}$, determine: (a) unloaded free displacement $\Delta L_0$, (b) blocking force $F_{\text{block}}$, and (c) actual displacement $\Delta L$ and force $F_{\text{load}}$ when pushing against an external flexure spring of stiffness $k_L = 15\text{ N}/\mu\text{m}$.
>
> **Basis.** Ideal magnetic circuit in Part A ($\mu_0 = 4\pi \times 10^{-7}\text{ H/m}$, core unsaturated since $B < 1.4\text{ T}$); linear elastic piezo-load model in Part B.
>
> **Step 1. Solenoid air-gap flux density and pull force**
> $$B = \frac{\mu_0 N I}{g} = \frac{(4\pi \times 10^{-7}\text{ H/m})(600)(1.5\text{ A})}{3.0 \times 10^{-3}\text{ m}} = 0.3770\text{ T}$$
> $$F = \frac{B^2 A}{2\mu_0} = \frac{(0.3770\text{ T})^2 (4.0 \times 10^{-4}\text{ m}^2)}{2(4\pi \times 10^{-7}\text{ H/m})} = \frac{5.685 \times 10^{-5}}{2.5133 \times 10^{-6}} = 22.62\text{ N}$$
>
> **Step 2. Piezoelectric stack free displacement and blocking force**
> $$\Delta L_0 = n\, d_{33}\, V = (200)(450 \times 10^{-12}\text{ m/V})(120\text{ V}) = 1.080 \times 10^{-5}\text{ m} = 10.80\ \mu\text{m}$$
> $$F_{\text{block}} = k_p \Delta L_0 = (45\text{ N/}\mu\text{m})(10.80\ \mu\text{m}) = 486.0\text{ N}$$
>
> **Step 3. Loaded displacement and force against flexure $k_L = 15\text{ N}/\mu\text{m}$**
> $$\Delta L = \Delta L_0 \left(\frac{k_p}{k_p + k_L}\right) = (10.80\ \mu\text{m})\left(\frac{45}{45 + 15}\right) = (10.80)(0.75) = 8.10\ \mu\text{m}$$
> $$F_{\text{load}} = k_L \Delta L = (15\text{ N/}\mu\text{m})(8.10\ \mu\text{m}) = 121.5\text{ N}$$
>
> > [!success] Answer
> > **Part A:** $B = 0.377\text{ T}$, $F = 22.6\text{ N}$. **Part B:** (a) $\Delta L_0 = 10.8\ \mu\text{m}$; (b) $F_{\text{block}} = 486\text{ N}$; (c) $\Delta L = 8.10\ \mu\text{m}$, $F_{\text{load}} = 121.5\text{ N}$.

## 8. Self-checks

> [!question]- 1. Why does raising PWM switching frequency from $5\text{ kHz}$ to $40\text{ kHz}$ shrink motor current ripple while making the MOSFET heatsink run hotter?
> > [!success]- Answer
> > Armature current ripple $\Delta I_a = \frac{V_s D(1-D)}{L_a f_{\text{sw}}}$ is inversely proportional to $f_{\text{sw}}$, so raising $f_{\text{sw}}$ by $8\times$ cuts ripple by $8\times$. However, MOSFET switching loss $P_{\text{sw}} = \frac{1}{2} V_s I_a (t_r + t_f) f_{\text{sw}}$ increases linearly with $f_{\text{sw}}$ ($8\times$ more transitions per second), raising total power dissipation $P_{\text{tot}}$ and junction temperature $T_J$.

> [!question]- 2. A $24\text{ V}$ DC motor is driven by a **bipolar** (locked anti-phase) H-bridge at duty cycle $D = 0.25$. What is the average armature voltage, and which direction does the motor turn?
> > [!success]- Answer
> > In bipolar PWM, $V_{\text{avg}} = (2D - 1)V_s = (2(0.25) - 1)(24\text{ V}) = (-0.50)(24\text{ V}) = -12.0\text{ V}$. The motor runs in **reverse** at half bus voltage. (By contrast, unipolar PWM at $D = 0.25$ would give $+6.0\text{ V}$ forward.)

> [!question]- 3. Why can a permanent-magnet synchronous motor (PMSM) run smoothly at very low speeds with lower torque ripple than a six-step BLDC motor of the same size?
> > [!success]- Answer
> > A six-step BLDC energizes only two phases in discrete $60^\circ$ electrical blocks, creating small torque notches at each commutation step. A PMSM with sinusoidal back EMF and Field-Oriented Control (FOC) energizes all three phases continuously with $120^\circ$-phased sinusoidal currents locked to a high-resolution encoder, keeping the net stator flux vector constant in magnitude and smoothly orthogonal to the rotor magnet.

> [!question]- 4. A $1.8^\circ$ stepper motor drives a $4\text{ mm}$ lead screw at $1/16$ microstepping. Does microstepping increase the motor's static holding torque or eliminate the risk of losing steps?
> > [!success]- Answer
> > No. Microstepping divides each $1.8^\circ$ step into $16$ sub-steps ($\Delta x = 4 / (200 \times 16) = 1.25\ \mu\text{m}$), which smooths motion and reduces resonance, but it does **not** increase holding torque or pull-out torque. Incremental restoring torque per microstep is much smaller than full-step torque, and step loss still occurs if load torque exceeds the pull-out curve.

> [!question]- 5. A servomotor ($J_m = 2.0 \times 10^{-4}\text{ kg}\cdot\text{m}^2$) drives a load ($J_L = 0.0128\text{ kg}\cdot\text{m}^2$). What gear ratio maximizes load acceleration, and what happens to reflected inertia if the gear ratio is doubled from $4:1$ to $8:1$?
> > [!success]- Answer
> > Optimal ratio $N_g^* = \sqrt{J_L / J_m} = \sqrt{0.0128 / 2.0 \times 10^{-4}} = \sqrt{64} = 8:1$. Doubling $N_g$ from $4$ to $8$ reduces reflected inertia $J_{\text{ref}} = J_L / N_g^2$ by a factor of $4$ (from $8.0 \times 10^{-4}$ down to $2.0 \times 10^{-4}\text{ kg}\cdot\text{m}^2$, matching $J_m$).

> [!question]- 6. Why is **meter-out** flow control preferred over **meter-in** flow control on pneumatic cylinders and on hydraulic cylinders lowering a heavy vertical load?
> > [!success]- Answer
> > Meter-out throttles the exhaust/return port, trapping a cushion of pressurized fluid on the downstream side of the piston. This back-pressure resists overrunning gravity loads (preventing runaway drop) and damps stick-slip jerky motion caused by air compressibility in pneumatic cylinders.

> [!question]- 7. A DC solenoid plunger moves from an initial air gap of $g = 4\text{ mm}$ down to $g = 2\text{ mm}$ at constant coil current (below magnetic saturation). By what factor does the magnetic pull force increase?
> > [!success]- Answer
> > Because $F = \frac{\mu_0 A (NI)^2}{2 g^2} \propto 1/g^2$, halving the air gap increases the magnetic pull force by a factor of $2^2 = 4\times$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Power MOSFET loss and heatsink thermal sizing
- **Spot it:** Given $V_s, I_a, D, f_{\text{sw}}, R_{DS(\text{on})}, t_r, t_f$, and thermal resistances $\theta_{JC}, \theta_{CS}, T_A, T_{J,\max}$.
- **3-Minute Steps:**
  1. Conduction loss: $P_{\text{cond}} = D I_a^2 R_{DS(\text{on})}$.
  2. Switching loss: $P_{\text{sw}} = 0.5 V_s I_a (t_r + t_f) f_{\text{sw}}$ (convert ns to $10^{-9}\text{ s}$ and kHz to $10^3\text{ Hz}$).
  3. Sum $P_{\text{tot}} = P_{\text{cond}} + P_{\text{sw}}$.
  4. Thermal chain: $\theta_{SA,\max} = \frac{T_{J,\max} - T_A}{P_{\text{tot}}} - \theta_{JC} - \theta_{CS}$.
- **Traps & conventions:** Never forget duty cycle $D$ in $P_{\text{cond}}$; do not drop the $0.5$ triangle factor in $P_{\text{sw}}$; always use hot $R_{DS(\text{on})}$ if both $25\,^\circ\text{C}$ and $125\,^\circ\text{C}$ values are listed.
- **Sanity check:** For a $10\text{ to }20\text{ A}$ drive at $20\text{ kHz}$, $P_{\text{tot}}$ is typically $3\text{ to }15\text{ W}$ and $\theta_{SA,\max}$ is $2\text{ to }15\,^\circ\text{C/W}$.

### Pattern 2: PWM H-bridge voltage, speed and current ripple
- **Spot it:** Given DC supply $V_s$, duty cycle $D$, switching frequency $f_{\text{sw}}$, motor $R_a, L_a, K_e, K_t$, and load torque $T_L$.
- **3-Minute Steps:**
  1. Check switching mode: $V_{\text{avg}} = D V_s$ (unipolar) or $V_{\text{avg}} = (2D - 1)V_s$ (bipolar).
  2. Current from torque: $I_a = T_L / K_t$.
  3. Back EMF and speed: $E_b = V_{\text{avg}} - I_a R_a$, then $\omega = E_b / K_e$ and $N = 60\omega / (2\pi)$.
  4. Ripple (unipolar): $\Delta I_a = V_s D (1 - D) / (L_a f_{\text{sw}})$.
- **Traps & conventions:** Confirm $K_e$ and $K_t$ are in SI units ($\text{V/(rad/s)} = \text{N}\cdot\text{m/A}$). If $K_e$ is given in $\text{V/krpm}$, divide by $104.72$.
- **Sanity check:** $E_b$ must be strictly less than $V_{\text{avg}}$ during motoring; $\Delta I_a$ should be a small fraction ($< 20\%$) of $I_a$ when $\tau_e \gg T_{\text{sw}}$.

### Pattern 3: Stepper motor linear resolution, pulse rate and screw torque
- **Spot it:** Given step angle $\theta_s$ ($1.8^\circ$ or $0.9^\circ$), microstepping $k_\mu$, screw lead $p$ (mm/rev), target speed $v$, and thrust $F_a$.
- **3-Minute Steps:**
  1. Full steps/rev $N_{\text{steps}} = 360^\circ / \theta_s$; total microsteps/rev $N_\mu = N_{\text{steps}} k_\mu$.
  2. Resolution: $\Delta x = p / N_\mu$ (convert mm to $\mu\text{m}$ by $\times 1000$).
  3. Screw speed $n = v / p$ ($\text{rev/s}$); pulse rate $f_{\text{pulse}} = n N_\mu$ ($\text{Hz}$).
  4. Screw torque: $T_{\text{req}} = \frac{F_a p}{2\pi \eta_s}$ (with $p$ in meters!), then multiply by safety factor $\text{SF}$.
- **Traps & conventions:** Using $p$ in mm instead of meters in $T_{\text{req}}$ inflates torque by $1000\times$. Compare against datasheet pull-out torque using the **full-step equivalent** rate $n N_{\text{steps}}$, not the microstep pulse rate.
- **Sanity check:** A $1.8^\circ$ stepper on a $5\text{ mm}$ lead screw gives $25\ \mu\text{m}$/full-step, $12.5\ \mu\text{m}$/half-step, and $3.125\ \mu\text{m}$ at $1/8$ microstepping.

### Pattern 4: Servo reflected inertia, optimal gear ratio and RMS torque
- **Spot it:** Given $J_L, J_m$, gear ratio $N_g$, efficiency $\eta_g$, and a multi-segment trapezoidal move cycle $(t_1, t_2, t_3, t_4)$.
- **3-Minute Steps:**
  1. Optimal ratio: $N_g^* = \sqrt{J_L / J_m}$.
  2. Reflected inertia: $J_{\text{ref}} = J_L / N_g^2$ (remember to square $N_g$!).
  3. Compute motor torque $T_{mi}$ in each interval using $\alpha_m = N_g \alpha_L$.
  4. RMS torque: $T_{\text{rms}} = \sqrt{\frac{\sum T_{mi}^2 t_i}{\sum t_i}}$ (include dwell time $t_4$ in the denominator!).
- **Traps & conventions:** Dividing $J_L$ by $N_g$ instead of $N_g^2$ is the top servo sizing mistake; omitting dwell time from the RMS denominator overestimates $T_{\text{rms}}$.
- **Sanity check:** $T_{\text{rms}}$ must lie between the lowest and highest $|T_{mi}|$ values in the cycle.

### Pattern 5: Double-acting hydraulic/pneumatic cylinder force, speed and FAD
- **Spot it:** Given bore $D_p$, rod $d_r$, pressure $P$, flow $Q$ (hydraulic) or stroke $L$, gauge pressure $P_g$, and cycles/min $n$ (pneumatic).
- **3-Minute Steps:**
  1. Cap area $A_{\text{cap}} = \frac{\pi}{4} D_p^2$; rod-end annular area $A_{\text{rod}} = \frac{\pi}{4}(D_p^2 - d_r^2)$.
  2. Extension $F_{\text{ext}} = P A_{\text{cap}}$, $v_{\text{ext}} = Q / A_{\text{cap}}$; retraction $F_{\text{ret}} = P A_{\text{rod}}$, $v_{\text{ret}} = Q / A_{\text{rod}}$.
  3. Convert $Q$ from $\text{L/min}$ to $\text{m}^3\text{/s}$ by dividing by $60{,}000$; power $P_{\text{hyd}} = P Q$.
  4. Pneumatic FAD: $Q_{\text{FAD}} = (A_{\text{cap}} + A_{\text{rod}}) L n \frac{P_g + P_{\text{atm}}}{P_{\text{atm}}}$.
- **Traps & conventions:** Using gauge pressure alone instead of absolute pressure ratio $(P_g + P_{\text{atm}})/P_{\text{atm}}$ in pneumatic FAD undercounts air consumption by $1\text{ atm}$ ($\sim 15\%$).
- **Sanity check:** Always verify $F_{\text{ret}} < F_{\text{ext}}$ and $v_{\text{ret}} > v_{\text{ext}}$ in the exact ratio $A_{\text{cap}} / A_{\text{rod}}$.

### Pattern 6: Solenoid pull force and piezoelectric stack loading
- **Spot it:** Given $N, I, A, g$ for a solenoid, or $n, d_{33}, V, k_p, k_L$ for a piezo stack.
- **3-Minute Steps:**
  1. Solenoid: $B = \mu_0 N I / g$, then $F = B^2 A / (2\mu_0)$.
  2. Piezo: $\Delta L_0 = n d_{33} V$, $F_{\text{block}} = k_p \Delta L_0$, loaded $\Delta L = \Delta L_0 \frac{k_p}{k_p + k_L}$, and $F_{\text{load}} = k_L \Delta L$.
- **Traps & conventions:** Convert $A$ from $\text{cm}^2$ to $\text{m}^2$ ($\times 10^{-4}$) and $g$ from $\text{mm}$ to $\text{m}$ ($\times 10^{-3}$); check that $B$ does not exceed iron saturation ($\sim 1.5\text{ to }1.8\text{ T}$).
- **Sanity check:** Loaded piezo displacement $\Delta L$ is always strictly smaller than $\Delta L_0$, and $F_{\text{load}} < F_{\text{block}}$.

## Appendix A. Formula Sheet

### Power electronics, PWM and thermal sizing

| Quantity | Formula | Units / Notes |
|---|---|---|
| MOSFET conduction loss | $P_{\text{cond}} = D I_a^2 R_{DS(\text{on})}$ | $\text{W}$; use hot $R_{DS(\text{on})}$ |
| Switching transition loss | $P_{\text{sw}} = \dfrac{1}{2} V_s I_a (t_r + t_f) f_{\text{sw}}$ | $\text{W}$; $t_r, t_f$ in $\text{s}$, $f_{\text{sw}}$ in $\text{Hz}$ |
| Junction temperature | $T_J = T_A + P_{\text{tot}} (\theta_{JC} + \theta_{CS} + \theta_{SA})$ | ${}^\circ\text{C}$; $\theta$ in ${}^\circ\text{C/W}$ |
| Unipolar / bipolar PWM average | $V_{\text{avg}} = D V_s \quad (\text{unipolar}), \quad V_{\text{avg}} = (2D - 1)V_s \quad (\text{bipolar})$ | $\text{V}$; $D = t_{\text{on}} / T_{\text{sw}}$ |
| Armature current ripple (unipolar) | $\Delta I_a = \dfrac{V_s D (1 - D)}{L_a f_{\text{sw}}}$ | $\text{A}$ (pk-pk); max at $D = 0.5$ |
| Buck / boost DC-DC converters | $V_{\text{out}} = D V_{\text{in}} \quad (\text{buck}), \quad V_{\text{out}} = \dfrac{V_{\text{in}}}{1 - D} \quad (\text{boost})$ | $\text{V}$; ideal CCM |
| Three-phase VSI linear SPWM | $V_{LL,\text{rms}} = \dfrac{\sqrt{3}}{2\sqrt{2}}\, m_a V_{\text{dc}} \approx 0.612\, m_a V_{\text{dc}}$ | $\text{V}$; SVPWM max $0.707\, V_{\text{dc}}$ |

### Electric motion drives (BLDC, stepper and servo)

| Quantity | Formula | Units / Notes |
|---|---|---|
| BLDC electrical & commutation freq. | $f_e = \dfrac{P N}{120}, \qquad f_{\text{comm}} = 6 f_e$ | $\text{Hz}$; $P$ poles, $N$ in $\text{rpm}$ |
| SI motor constant equivalence | $K_t\ [\text{N}\cdot\text{m/A}] = K_{e,\text{SI}}\ [\text{V/(rad/s)}] = \dfrac{K_{e,\text{V/krpm}}}{104.72}$ | Exact in SI units |
| Stepper step angle & resolution | $\theta_s = \dfrac{360^\circ}{m N_r}, \qquad \Delta x = \dfrac{p}{N_{\text{steps}} k_\mu}$ | $\Delta x$ in $\text{mm/pulse}$ |
| Ball-screw required torque | $T_{\text{req}} = \dfrac{F_a p}{2\pi \eta_s}$ | $\text{N}\cdot\text{m}$; $p$ in $\text{m/rev}$ |
| PM DC servo torque-speed & $P_{\max}$ | $T = T_{\text{stall}}\left(1 - \dfrac{\omega}{\omega_{\text{nl}}}\right), \qquad P_{\max} = \dfrac{1}{4} T_{\text{stall}} \omega_{\text{nl}}$ | $T_{\text{stall}} = K_t V_a / R_a$, $\omega_{\text{nl}} = V_a / K_e$ |
| Reflected inertia & optimal gear ratio | $J_{\text{ref}} = \dfrac{J_L}{N_g^2}, \qquad N_g^* = \sqrt{\dfrac{J_L}{J_m}}$ | $\text{kg}\cdot\text{m}^2$; $J_{\text{ref}} = J_m$ at $N_g^*$ |
| Cycle RMS motor torque | $T_{\text{rms}} = \sqrt{\dfrac{\sum T_i^2 t_i}{\sum t_i}}$ | $\text{N}\cdot\text{m}$; include dwell time |

### Fluid power, solenoids and specialty actuators

| Quantity | Formula | Units / Notes |
|---|---|---|
| Double-acting cylinder areas | $A_{\text{cap}} = \dfrac{\pi}{4} D_p^2, \qquad A_{\text{rod}} = \dfrac{\pi}{4}(D_p^2 - d_r^2)$ | $\text{m}^2$ |
| Cylinder force, speed & power | $F = P A \eta_m, \qquad v = \dfrac{Q}{A}, \qquad P_{\text{hyd}} = P Q$ | $1\text{ m}^3\text{/s} = 60{,}000\text{ L/min}$ |
| Pneumatic free air delivery (FAD) | $Q_{\text{FAD}} = (A_{\text{cap}} + A_{\text{rod}}) L n \left(\dfrac{P_g + P_{\text{atm}}}{P_{\text{atm}}}\right)$ | $P_{\text{atm}} = 1.013\text{ bar}$ |
| Hydraulic motor torque & speed | $T = \dfrac{\Delta P \cdot V_d}{2\pi}\,\eta_m, \qquad N = \dfrac{Q\,\eta_v}{V_d}$ | $V_d$ in $\text{m}^3\text{/rev}$ |
| Solenoid magnetic pull force | $B = \dfrac{\mu_0 N I}{g}, \qquad F = \dfrac{B^2 A}{2\mu_0} = \dfrac{\mu_0 A (NI)^2}{2 g^2}$ | $\mu_0 = 4\pi \times 10^{-7}\text{ H/m}$ |
| Piezo stack stroke & loaded travel | $\Delta L_0 = n d_{33} V, \quad F_{\text{block}} = k_p \Delta L_0, \quad \Delta L = \Delta L_0 \dfrac{k_p}{k_p + k_L}$ | $\text{m}$ or $\mu\text{m}$; $k$ in $\text{N/m}$ |

## Appendix B. Board Traps

1. **Omitting the duty cycle $D$ in MOSFET conduction loss:** $P_{\text{cond}} = D I_a^2 R_{DS(\text{on})}$, not $I_a^2 R_{DS(\text{on})}$, because the switch conducts only during the fraction $D$ of each PWM cycle (the freewheeling diode carries current during $1-D$).
2. **Using $25\,^\circ\text{C}$ datasheet $R_{DS(\text{on})}$ for thermal sizing:** Silicon MOSFET on-resistance rises strongly with temperature (roughly $1.7\times$ to $2.0\times$ at $125\,^\circ\text{C}$), so cold-resistance calculations dangerously underestimate junction temperature.
3. **Confusing unipolar and bipolar H-bridge PWM formulas:** Unipolar PWM gives $V_{\text{avg}} = D V_s$ ($0$ to $+V_s$), whereas bipolar (locked anti-phase) PWM gives $V_{\text{avg}} = (2D - 1)V_s$ ($-V_s$ to $+V_s$, with zero speed at $D = 0.50$).
4. **H-bridge shoot-through:** Turning on both high-side and low-side switches on the same vertical leg shorts the DC bus directly to ground; dead time is mandatory.
5. **Mixing $K_e$ in $\text{V/krpm}$ with $K_t$ in $\text{N}\cdot\text{m/A}$:** $K_e = K_t$ holds **only in SI units** ($\text{V/(rad/s)}$ and $\text{N}\cdot\text{m/A}$). Always divide $\text{V/krpm}$ by $104.72\text{ rad/s}$ before equating to $K_t$.
6. **Comparing microstep pulse frequency directly against full-step pull-out curves:** Stepper datasheets plot pull-out torque against **full steps/s** (or rpm), not microstep pulse rate. Divide $f_{\text{pulse}}$ by $k_\mu$ before reading the curve.
7. **Dividing load inertia by $N_g$ instead of $N_g^2$:** Reflected load inertia scales inversely with the **square** of the gear ratio ($J_{\text{ref}} = J_L / N_g^2$), whereas reflected torque scales linearly ($1/N_g$).
8. **Omitting dwell time in RMS torque calculations:** Leaving $t_{\text{dwell}}$ out of the denominator $\sum t_i$ inflates $T_{\text{rms}}$ and leads to an oversized motor.
9. **Assuming equal extension and retraction speed in a double-acting cylinder:** Because $A_{\text{rod}} < A_{\text{cap}}$, retraction is always **faster** and **weaker** than extension for the same flow $Q$ and pressure $P$.
10. **Using gauge pressure ratio in pneumatic FAD:** Free air delivery requires **absolute** pressure ratio $(P_g + P_{\text{atm}}) / P_{\text{atm}}$, not $P_g / P_{\text{atm}}$.
11. **Confusing ISO 1219 valve port/position order:** In a "5/2 valve", the **first** number ($5$) is the number of ports and the **second** number ($2$) is the number of switching positions (boxes).
12. **Forgetting flyback diodes on inductive loads:** Driving a DC relay, solenoid, or motor without a freewheeling diode exposes the switching MOSFET to destructive $L\,di/dt$ voltage spikes at turn-off.

## Appendix C. Source Index and Figure Specifications

### Source mapping

| Pack Section | Primary Textbook / Reference Basis | Prerequisite Cross-Links |
|---|---|---|
| Section 1 (Power switches, gate drives, thermal) | Rashid Ch. 2 (pp. 45-92); Bolton Ch. 9; Alciatore & Histand Ch. 10 | [[Electronics & instrumentation devices]] (MOSFET, BJT, SCR/TRIAC) |
| Section 2 (PWM, DC-DC choppers, H-bridge) | Rashid Ch. 5; Alciatore & Histand Ch. 10; Bolton Ch. 9 | [[DC & AC machinery]] (DC motor KVL, braking) |
| Section 3 (BLDC, PMSM, 3-phase VSI) | Bolton Ch. 9; Rashid Ch. 6; Theraja Vol. II | [[DC & AC machinery]] (synchronous speed, VFD $V/f$) |
| Section 4 (Stepper motors & chopper drives) | Bolton Ch. 9; Alciatore & Histand Ch. 10 | [[DC & AC machinery]] (magnetic reluctance, shaft torque) |
| Section 5 (Servomotors, inertia matching, RMS) | Bolton Ch. 9; Alciatore & Histand Ch. 10 | [[DC & AC machinery]] (DC motor constants, $P = T\omega$) |
| Section 6 (Pneumatic & hydraulic actuators) | Esposito Ch. 6 to 9, 13; Bolton Ch. 7 | None (self-contained fluid power) |
| Section 7 (Solenoids, relays, piezo, VCA, SMA) | Bolton Ch. 7, 9; Alciatore & Histand Ch. 10 | [[DC & AC machinery]] (air-gap energy); [[Electronics & instrumentation devices]] (relays) |

### Figure inventory (`Images/`)

| File (`Images/`) | Section | Description & Data Basis |
|---|---|---|
| `act-01-power-switches-and-thermal.webp` | Section 1 | Three-panel diagram: power switch frequency-power domains, switching $v(t)$/$i(t)$ overlap loss, and thermal resistance network ($\theta_{JC}, \theta_{CS}, \theta_{SA}$). |
| `act-02-pwm-hbridge-quadrants.webp` | Section 2 | Three-panel diagram: four-switch H-bridge current path, unipolar PWM voltage and ripple current ($D = 0.75$, Ex. 2 basis), and four-quadrant $T$-$\omega$ plane. |
| `act-03-bldc-commutation-and-vsi.webp` | Section 3 | Two-panel diagram: three-phase six-switch VSI driving Y-wound BLDC stator and six-step trapezoidal back-EMF with $120^\circ$ phase-current timing. |
| `act-04-stepper-modes-and-torque.webp` | Section 4 | Two-panel diagram: full-step, half-step, and $1/8$ microstep stator flux phasors alongside pull-in and pull-out torque-speed envelope with resonance band. |
| `act-05-servo-cascade-and-inertia.webp` | Section 5 | Three-panel diagram: cascaded position-velocity-current servo loops, PM DC servo torque-speed/power curve, and gear-ratio inertia-matching curve (Ex. 5 basis, $N_g^* = 9.49$). |
| `act-06-fluid-power-cylinders-valves.webp` | Section 6 | Two-panel diagram: double-acting cylinder differential areas ($A_{\text{cap}}$ vs. $A_{\text{rod}}$) and ISO 1219 5/2 pneumatic and 4/3 closed-center hydraulic valve symbols. |
| `act-07-solenoid-piezo-selection.webp` | Section 7 | Two-panel diagram: solenoid pull force vs. air-gap curve ($F \propto 1/g^2$, Ex. 7 basis, pull-in vs. PWM hold) and log-log linear actuator force-stroke selection map. |
