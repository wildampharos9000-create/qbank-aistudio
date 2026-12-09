---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Control Engineering
semester: 4th Year - 1st Semester
topic: "Control systems"
subtopic:
  - "Control systems"
concepts:
  - open-loop vs. closed-loop control architecture
  - plant, controlled variable, manipulated variable, setpoint, error, and disturbance
  - feedback vs. feedforward control, regulators, and servomechanisms
  - industrial instrumentation signals (4-20 mA live zero, 3-15 psig pneumatic, ISA tags)
  - transfer function G(s) = C(s)/R(s), poles, zeros, and characteristic equation
  - s-domain electrical impedances and mechanical-electrical analogies
  - liquid-level hydraulic tanks, thermal lags, and armature-controlled DC servomotors
  - canonical negative-feedback closed-loop transfer function and disturbance rejection
  - block-diagram reduction algebra (series, parallel, feedback, summing and pickoff moves)
  - signal-flow graphs and Mason's Gain Formula
  - standard test inputs (impulse, step, ramp, parabolic)
  - first-order step response, time constant, rise time, and settling time
  - canonical second-order system, damping ratio, natural frequency, and s-plane pole geometry
  - underdamped step-response specifications (tp, %OS, ts, tr) and reverse parameter design
  - steady-state error via Final Value Theorem, System Type N, and static error constants (Kp, Kv, Ka)
  - closed-loop sensitivity to plant and sensor parameter variations
  - BIBO stability and s-plane regions (LHP, jw-axis, RHP)
  - on-off, proportional (P), integral (I), and derivative (D) control actions and steady-state offset
sources:
  - "Katsuhiko Ogata, Modern Control Engineering (5th ed., Prentice Hall), Ch. 1-5"
  - "Norman S. Nise, Control Systems Engineering (8th ed., Wiley), Ch. 1-7"
  - "Richard C. Dorf & Robert H. Bishop, Modern Control Systems (13th ed., Pearson), Ch. 1-5"
  - "CHED Memorandum Order No. 97, s. 2017 (BSME Control Engineering course syllabus)"
status: unread
board-subject: PIPE
tags:
  - control-engineering
  - control-systems
  - transfer-functions
  - block-diagrams
  - signal-flow-graphs
  - time-response
  - steady-state-error
  - stability
  - pid-basics
  - reading-pack
needs:
  - "[[Laplace Transforms]]"
  - "[[Electrical fundamentals & circuits]]"
---

# Control systems

> [!abstract] Overview
> - **Section 1 (Control architecture and industrial hardware):** Physical-first look at a plant steam-pressure loop, core control terminology, open-loop vs. closed-loop systems, feedback vs. feedforward control, regulators vs. servomechanisms, and industrial 4-20 mA and 3-15 psig signal standards.
> - **Section 2 (Transfer functions and physical system modeling):** Extending $\Phi(s) = Y(s)/F(s)$ from [[Laplace Transforms]] to $G(s) = C(s)/R(s)$, $s$-domain electrical impedances, translational and rotational mechanical systems, force-voltage and force-current analogies, hydraulic tanks, and DC servomotors (Worked Examples 1 and 2).
> - **Section 3 (Block diagrams and Mason's Gain Formula):** Canonical closed-loop transfer function, superposition for load disturbances, block-diagram reduction algebra, and signal-flow graphs with Mason's Gain Formula (Worked Examples 3 and 4).
> - **Section 4 (First- and second-order transient response):** Standard test signals, first-order time constant and settling benchmarks, canonical second-order damping regimes, $s$-plane pole geometry, underdamped step specifications ($t_p$, $\%OS$, $t_s$, $t_r$), and reverse parameter design (Worked Examples 5 and 6).
> - **Section 5 (Steady-state error, System Type, and sensitivity):** Final Value Theorem error analysis, System Type $N$, static error constants ($K_p, K_v, K_a$), and closed-loop sensitivity $S_G^T$ vs. $S_H^T$ (Worked Example 7).
> - **Section 6 (Stability fundamentals and basic control actions):** BIBO stability in the $s$-plane, necessary sign conditions on the characteristic polynomial, on-off vs. P, PI, and PID control actions, proportional band, and eliminating steady-state offset (Worked Example 8).
> - **Practice and reference tools:** Seven folded self-checks (Section 7), the Board-Exam Solving Guide (Under 3 Minutes), Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index and figure specifications). State-space models, full Routh-Hurwitz arrays, Root Locus, Bode and Nyquist plots, and Ziegler-Nichols PID tuning continue in [[Modeling, stability & PID controllers]].

**Sources.** No dedicated Control Engineering textbook PDF is stored in this collection, so this pack is taught from standard undergraduate control engineering references cited by chapter: Katsuhiko Ogata, *Modern Control Engineering* (5th ed., Prentice Hall, Ch. 1-5), cited as *(Ogata Ch. n)*; Norman S. Nise, *Control Systems Engineering* (8th ed., Wiley, Ch. 1-7), cited as *(Nise Ch. n)*; Richard C. Dorf and Robert H. Bishop, *Modern Control Systems* (13th ed., Pearson, Ch. 1-5), cited as *(Dorf & Bishop Ch. n)*; and CHED Memorandum Order No. 97, Series of 2017 (BSME curriculum), cited as *(CHED CMO 97 s. 2017)*.

**How to read this pack.** Section 1 is conceptual and hardware-focused, establishing the vocabulary and industrial signal conventions tested in multiple-choice items. Sections 2 through 6 are quantitative: each introduces the governing mathematical model, links it to a physical machine or process, and works through numerical problems in full. Read Sections 2 and 3 before tackling Sections 4 through 6, because transient specifications, steady-state error, and stability all read directly off the closed-loop transfer function $T(s)$.

**Assumed background.** Unilateral Laplace transforms, partial-fraction inversion, Initial and Final Value Theorems, and the transfer function concept $\Phi(s) = Y(s)/F(s)$ from [[Laplace Transforms]]; Kirchhoff's laws, $v$-$i$ relations for resistors, inductors, and capacitors, and first-order $RC$ and $RL$ time constants from [[Electrical fundamentals & circuits]]. Advanced analysis (state-space representation, Routh-Hurwitz arrays, Root Locus, Bode/Nyquist frequency response, and PID tuning) continues in [[Modeling, stability & PID controllers]]; sensor electronics continue in [[Electronics & instrumentation devices]]; rotating electrical machines continue in [[DC & AC machinery]].

## 1. Control system architecture and industrial hardware

Walk into a steam power plant or a food-processing boiler room and look at the main steam header leaving the boiler. A steel impulse tube taps into the header and feeds a **pressure transmitter** bolted to an adjacent instrument rack. That transmitter converts steam pressure (say, $0$ to $10\text{ MPa}$) into a $4\text{ to }20\text{ mA}$ DC electrical current carried over a twisted-pair cable to a control-room **controller** (a PLC or DCS). Inside the controller, software subtracts the measured pressure from the operator's **setpoint** (say, $6.0\text{ MPa}$). If a steam turbine suddenly opens its governor valve and header pressure dips to $5.8\text{ MPa}$, the controller drives an electro-pneumatic converter (I/P transducer) that adjusts the $3\text{ to }15\text{ psig}$ instrument air pressure on top of a diaphragm-actuated **fuel control valve**. The valve opens further and admits more fuel until header pressure returns to $6.0\text{ MPa}$. Without that closed measurement-and-correction loop, every shift in turbine demand or fuel heating value would let steam pressure drift until the safety relief valve popped or the turbine tripped.

> [!tip] Quick fact
> A **closed-loop (feedback) control system** measures the actual output, compares it against the reference setpoint, and uses the resulting **actuating error** to drive the output back toward the setpoint. An **open-loop control system** has no measurement feedback path and cannot self-correct for load disturbances or plant drift *(Ogata Ch. 1; Nise Ch. 1)*.

### 1.1 Core control terminology and signal flow

Every control problem begins by naming the signals and hardware blocks consistently *(Ogata Ch. 1; Dorf & Bishop Ch. 1)*:

> [!info] Plant (process), controlled variable, and manipulated variable
> The **plant** (or **process**) is the physical equipment or operation being controlled (a boiler, heat exchanger, DC motor, or chemical reactor). The **controlled variable** $c(t)$ (also called the **process variable**, PV) is the output quantity being regulated (steam pressure, drum water level, shaft angle). The **manipulated variable** $m(t)$ is the physical input stream adjusted by the final control element to steer the plant (fuel flow rate, feedwater valve opening, armature voltage).
>
> *(Ogata Ch. 1; Nise Ch. 1)*

> [!info] Reference input (setpoint), actuating error, and disturbance
> The **reference input** $r(t)$ (called the **setpoint**, SP, in process control) is the desired target value of the controlled variable. The **actuating error** $e(t) = r(t) - b(t)$ is the difference between the reference input and the primary feedback signal $b(t) = H(s)C(s)$ (for unity feedback $H(s) = 1$, $e(t) = r(t) - c(t)$). A **disturbance** $d(t)$ is any unwanted external or internal input (a sudden steam-load spike, ambient temperature drop, or supply voltage sag) that tends to push the controlled variable away from the setpoint.
>
> *(Ogata Ch. 1; Dorf & Bishop Ch. 1)*

![[ce-01-open-vs-closed-loop.webp|560]]
*Figure 1.1: (a) Open-loop control architecture with uncorrected disturbance $D(s)$; (b) canonical negative-feedback closed-loop control architecture showing setpoint $R(s)$, actuating error $E(s)$, controller $G_c(s)$, final control element, load disturbance $D(s)$, plant $G_p(s)$, and sensor/transmitter $H(s)$ with industrial 4-20 mA signal loop. Based on Ogata Ch. 1 and Nise Ch. 1.*

### 1.2 Open-loop vs. closed-loop and system classifications

Open-loop and closed-loop designs trade simplicity and guaranteed stability against accuracy and disturbance rejection *(Nise Ch. 1; Dorf & Bishop Ch. 1)*.

| Feature | Open-loop control | Closed-loop (feedback) control |
|---|---|---|
| Measurement of output | None (no sensor in the loop) | Continuous or sampled via sensor $H(s)$ |
| Disturbance rejection | None; output drifts with load changes | High; loop automatically counters disturbances |
| Sensitivity to plant wear | High (100% of gain drift appears at output) | Low (reduced by factor $1 + GH$) |
| Stability risk | Inherently stable if plant is stable | Can become unstable (oscillate) if gain is too high |
| Cost and complexity | Low (fewer components, no calibration of feedback) | Higher (transmitters, wiring, tuning required) |
| Typical engineering examples | Timed washing-machine cycle, stepper motor without encoder, fixed-orifice steam trap | Boiler drum-level loop, turbine speed governor, CNC servo axis, room thermostat |

Beyond the open-loop vs. closed-loop split, board questions classify control systems along four practical dimensions *(Ogata Ch. 1; Nise Ch. 1)*:

- **Regulator vs. servomechanism:** A **regulator** holds a controlled variable near a constant (or slowly adjusted) setpoint despite load disturbances (boiler pressure control, voltage regulator, HVAC thermostat). A **servomechanism** (servo) forces a mechanical position, velocity, or acceleration to track a time-varying command input (radar dish tracking, CNC machine-tool axis, robotic arm joint).
- **Feedback vs. feedforward control:** **Feedback control** is reactive: an error must occur before the controller corrects it. **Feedforward control** measures a major upstream disturbance directly (such as steam flow rate leaving a boiler drum) and preemptively adjusts the manipulated variable (feedwater flow) before the controlled variable deviates. Industrial boilers combine both in **three-element drum-level control** (drum level feedback plus steam-flow/feedwater-flow feedforward).
- **Negative vs. positive feedback:** Control systems almost always use **negative feedback** (subtracting the measured output from the setpoint) so that a rise in output above setpoint reduces the driving command. **Positive feedback** adds the output back to the input, reinforcing deviations and causing runaway saturation or oscillation (used intentionally in electronic oscillators rather than in process regulation).
- **Continuous-time (analog) vs. discrete-time (digital):** Analog controllers operate on continuous voltage, current, or pneumatic signals ($s$-domain analysis). Digital controllers (PLCs, microcontrollers, DCSs) sample the sensor at period $T_s$ through an analog-to-digital converter (ADC), compute the control law in software, and drive the actuator through a digital-to-analog converter (DAC).

### 1.3 Standard industrial instrumentation signals and live zero

Process plants transmit sensor and actuator commands over standardized analog ranges so instruments from different manufacturers can be swapped without recalibrating the entire loop *(Dorf & Bishop Ch. 1; ISA-5.1 convention)*:

> [!tip] Quick fact
> Standard industrial analog signal ranges use a **live zero** (nonzero lower range value): **$4\text{ to }20\text{ mA}$ DC** for electronic loops, **$1\text{ to }5\text{ V}$ DC** across a $250\ \Omega$ precision resistor ($4\text{ mA} \times 250\ \Omega = 1\text{ V}$; $20\text{ mA} \times 250\ \Omega = 5\text{ V}$), and **$3\text{ to }15\text{ psig}$** ($20\text{ to }100\text{ kPa}$ gauge) for pneumatic loops. A $0\text{ mA}$ or $0\text{ psig}$ reading immediately flags a broken wire, blown fuse, or ruptured air line rather than a valid $0\%$ process measurement.

For any linear transmitter calibrated over process span $[PV_{\min}, PV_{\max}]$ with a $4\text{ to }20\text{ mA}$ output ($16\text{ mA}$ span), the linear scaling relation is:

$$I = 4 + 16\left(\frac{PV - PV_{\min}}{PV_{\max} - PV_{\min}}\right) \qquad \Longleftrightarrow \qquad PV = PV_{\min} + \left(\frac{I - 4}{16}\right)(PV_{\max} - PV_{\min})$$

Why do plants prefer **current** ($4\text{ to }20\text{ mA}$) over voltage for long cable runs? By Kirchhoff's current law ([[Electrical fundamentals & circuits]]), series current is identical at every point in the loop regardless of wire resistance, so a $300\text{ m}$ cable drop does not attenuate the measurement as long as the loop power supply (typically $24\text{ V}$ DC) has enough compliance voltage.

## 2. Transfer functions and physical system modeling

In [[Laplace Transforms]], Section 5.2 introduced the system transfer function $\Phi(s) = Y(s)/F(s)$ for an initially quiescent differential equation. Control engineering adopts the same mathematical object with standard control-loop symbols: input $R(s)$ (or $U(s)$), output $C(s)$ (or $Y(s)$), and transfer function $G(s)$.

> [!info] Transfer function $G(s)$, poles, zeros, and characteristic equation
> For a linear time-invariant (LTI) system with **all initial conditions set to zero**, the **transfer function** is the ratio of the Laplace transform of the output to the Laplace transform of the input:
> $$G(s) = \frac{C(s)}{R(s)} = \frac{b_m s^m + b_{m-1} s^{m-1} + \dots + b_1 s + b_0}{a_n s^n + a_{n-1} s^{n-1} + \dots + a_1 s + a_0} = K \frac{\prod_{i=1}^{m}(s - z_i)}{\prod_{j=1}^{n}(s - p_j)}$$
> The roots of the numerator ($z_i$) are the **zeros** of $G(s)$; the roots of the denominator ($p_j$) are the **poles** of $G(s)$. Setting the denominator equal to zero gives the **characteristic equation** $a_n s^n + \dots + a_0 = 0$, whose degree $n$ is the **order** of the system.
>
> *(Ogata Ch. 2; Nise Ch. 2)*

> [!tip] Quick fact
> Every physically realizable (causal) system is **proper** ($m \le n$, meaning at least as many poles as zeros); most physical plants are **strictly proper** ($m < n$). The **DC gain** (steady-state gain to a constant input) is $G(0) = b_0 / a_0$, provided $G(s)$ has no pole at $s = 0$ *(Nise Ch. 2)*.

### 2.1 Electrical networks and $s$-domain impedances

From [[Electrical fundamentals & circuits]], the time-domain voltage-current laws are $v_R = R i$, $v_L = L\,di/dt$, and $i_C = C\,dv_C/dt$. Taking the Laplace transform with zero initial energy ($i_L(0^-) = 0$, $v_C(0^-) = 0$) replaces differentiation with multiplication by $s$ and integration with division by $s$ ([[Laplace Transforms]]). Dynamic circuits then behave like algebraic impedance dividers *(Nise Ch. 2; Ogata Ch. 3)*:

- **Resistor:** $Z_R(s) = R$
- **Inductor:** $Z_L(s) = sL$
- **Capacitor:** $Z_C(s) = \dfrac{1}{sC}$

All DC network laws from [[Electrical fundamentals & circuits]] (KVL, KCL, series-parallel impedance combination, voltage division, nodal and mesh analysis) apply verbatim in the $s$-domain using $Z(s)$.

### 2.2 Mechanical systems and force-voltage / force-current analogies

Applying Newton's second law to translational and rotational elements under zero initial conditions produces algebraic mechanical impedances that mirror electrical $RLC$ networks directly *(Ogata Ch. 3; Nise Ch. 2)*:

| Physical role | Translational mechanical | Rotational mechanical | Electrical (Force-Voltage analog) | Electrical (Force-Current analog) |
|---|---|---|---|---|
| Effort / driving input | Force $f(t)$ | Torque $T(t)$ | Voltage $v(t)$ | Current $i(t)$ |
| Flow / rate variable | Velocity $v = \dot{x}$ | Angular velocity $\omega = \dot{\theta}$ | Current $i = \dot{q}$ | Voltage $v$ |
| Displacement / integral | Displacement $x(t)$ | Angle $\theta(t)$ | Charge $q(t)$ | Flux linkage $\lambda(t)$ |
| Inertial (kinetic) storage | Mass $m$ ($m s^2 X$) | Inertia $J$ ($J s^2 \Theta$) | Inductance $L$ ($L s^2 Q$) | Capacitance $C$ ($C s V$) |
| Energy dissipation | Viscous damper $b$ ($b s X$) | Rotational damper $B$ ($B s \Theta$) | Resistance $R$ ($R s Q$) | Conductance $1/R$ ($V/R$) |
| Potential (elastic) storage | Spring $k$ ($k X$) | Torsional spring $K$ ($K \Theta$) | Elastance $1/C$ ($Q/C$) | Inverse inductance $1/L$ ($V/(sL)$) |

![[ce-02-physical-analogies-rlc-mech.webp|580]]
*Figure 2.1: Physical-to-transfer-function models across three engineering domains: (a) series RLC circuit in the $s$-domain, (b) translational mass-spring-damper (force-voltage analog), and (c) first-order hydraulic liquid-level tank. Based on Ogata Ch. 3 and Nise Ch. 2.*

> [!example] Worked Example 1. Transfer functions of a series RLC circuit and a mass-spring-damper
> **(a)** A series $RLC$ circuit with $R = 4\ \Omega$, $L = 1\text{ H}$, and $C = 0.25\text{ F}$ is driven by input voltage $v_i(t)$, with the output taken across the capacitor, $v_o(t) = v_C(t)$. Find the transfer function $G(s) = V_o(s)/V_i(s)$, its poles, natural frequency $\omega_n$, and damping ratio $\zeta$ *(Nise Ch. 2; Ogata Ch. 3)*.
> **(b)** A translational mass-spring-damper system has $m = 2\text{ kg}$, $b = 4\text{ N}\cdot\text{s/m}$, and $k = 10\text{ N/m}$. Find $G(s) = X(s)/F(s)$, the DC gain, $\omega_n$, $\zeta$, and the poles.
>
> **Basis.** Zero initial conditions ($v_C(0^-) = 0$, $i_L(0^-) = 0$, $x(0) = \dot{x}(0) = 0$); linear constant-parameter elements.
>
> **Part (a): Series $RLC$ voltage divider in the $s$-domain.**
> Write the impedance divider across the capacitor:
> $$G(s) = \frac{V_o(s)}{V_i(s)} = \frac{Z_C(s)}{Z_R(s) + Z_L(s) + Z_C(s)} = \frac{\frac{1}{sC}}{R + sL + \frac{1}{sC}} = \frac{1}{LC s^2 + RC s + 1} = \frac{\frac{1}{LC}}{s^2 + \frac{R}{L}s + \frac{1}{LC}}$$
> Substitute $R = 4\ \Omega$, $L = 1\text{ H}$, $C = 0.25\text{ F}$:
> $$\frac{1}{LC} = \frac{1}{(1\text{ H})(0.25\text{ F})} = 4\text{ rad}^2/\text{s}^2, \qquad \frac{R}{L} = \frac{4\ \Omega}{1\text{ H}} = 4\text{ s}^{-1}$$
> $$G(s) = \frac{4}{s^2 + 4s + 4} = \frac{4}{(s + 2)^2}$$
> Compare the denominator with $s^2 + 2\zeta\omega_n s + \omega_n^2$:
> $$\omega_n = \sqrt{4} = 2.00\text{ rad/s}, \qquad \zeta = \frac{4}{2(2.00)} = 1.00 \text{ (critically damped; double pole at } s = -2\text{)}$$
>
> **Part (b): Mass-spring-damper equation of motion.**
> Newton's second law gives $m\ddot{x} + b\dot{x} + kx = f(t)$. Transform with zero initial conditions:
> $$(m s^2 + b s + k)X(s) = F(s) \implies G(s) = \frac{X(s)}{F(s)} = \frac{1}{2s^2 + 4s + 10} = \frac{0.5}{s^2 + 2s + 5}$$
> Evaluate DC gain, $\omega_n$, $\zeta$, and poles:
> $$G(0) = \frac{1}{k} = \frac{1}{10\text{ N/m}} = 0.100\text{ m/N}$$
> $$\omega_n = \sqrt{\frac{k}{m}} = \sqrt{\frac{10\text{ N/m}}{2\text{ kg}}} = \sqrt{5} = 2.236\text{ rad/s}$$
> $$\zeta = \frac{b}{2\sqrt{km}} = \frac{4}{2\sqrt{(10)(2)}} = \frac{4}{2(4.4721)} = 0.4472 \text{ (underdamped)}$$
> $$s_{1,2} = \frac{-2 \pm \sqrt{2^2 - 4(1)(5)}}{2} = -1.00 \pm j\,2.00\text{ rad/s}$$
>
> > [!success] Answer
> > (a) $G(s) = \dfrac{4}{s^2 + 4s + 4}$; double pole at $s = -2$; $\omega_n = 2.00\text{ rad/s}$, $\zeta = 1.00$.
> > (b) $G(s) = \dfrac{0.5}{s^2 + 2s + 5}$; DC gain $= 0.100\text{ m/N}$; $\omega_n = 2.24\text{ rad/s}$, $\zeta = 0.447$; poles at $s = -1.00 \pm j\,2.00\text{ rad/s}$.

### 2.3 Hydraulic, thermal, and electromechanical (DC servomotor) plants

Mechanical engineers control fluid tanks, heat exchangers, and motor-driven actuators more often than pure $RLC$ circuits. Each follows a conservation law that yields a clean transfer function *(Ogata Ch. 3; Dorf & Bishop Ch. 2)*:

1. **Liquid-level (hydraulic) tank:** Conservation of volume in an open tank of cross-sectional area $A$ with linear laminar outlet valve resistance $R_h = \Delta h / \Delta q_o$ gives $A\frac{dh}{dt} + \frac{h}{R_h} = q_i(t)$. Taking the Laplace transform yields a standard first-order transfer function:
   $$\frac{H(s)}{Q_i(s)} = \frac{R_h}{R_h A s + 1} = \frac{K}{\tau s + 1}, \qquad K = R_h, \quad \tau = R_h A$$
2. **Lumped-capacitance thermal system:** A fluid vessel or thermocouple bulb of thermal capacitance $C_t = m c_p$ losing heat through thermal resistance $R_t = 1/(h_c A_s)$ obeys $C_t\frac{dT}{dt} + \frac{T - T_\infty}{R_t} = q_{\text{in}}(t)$, giving the identical first-order form with thermal time constant $\tau_t = R_t C_t$.
3. **Armature-controlled DC servomotor:** Applying KVL to the armature circuit ($e_a = R_a i_a + L_a \frac{di_a}{dt} + K_b \omega$), torque coupling ($T_m = K_t i_a$), and rotor dynamics ($J\frac{d\omega}{dt} + B\omega = T_m$) yields:
   $$\frac{\Omega(s)}{E_a(s)} = \frac{K_t}{(L_a s + R_a)(J s + B) + K_t K_b}, \qquad \frac{\Theta(s)}{E_a(s)} = \frac{1}{s}\frac{\Omega(s)}{E_a(s)}$$
   In SI units, energy conservation fixes $K_t\ (\text{N}\cdot\text{m/A}) = K_b\ (\text{V}\cdot\text{s/rad})$ numerically. When armature inductance is small ($L_a \approx 0$), the speed transfer function reduces to a first-order lag:
   $$\frac{\Omega(s)}{E_a(s)} = \frac{K_m}{\tau_m s + 1}, \qquad K_m = \frac{K_t}{R_a B + K_t K_b}, \quad \tau_m = \frac{R_a J}{R_a B + K_t K_b}$$

> [!example] Worked Example 2. Hydraulic tank and armature-controlled DC servomotor
> **(a)** An industrial surge tank has constant cross-sectional area $A = 2.5\text{ m}^2$ and a linearized outlet valve resistance $R_h = 4.0\text{ s/m}^2$. Find the transfer function $H(s)/Q_i(s)$, the time constant $\tau$, the steady-state level rise $\Delta h_{ss}$ for a step inflow increase $\Delta q_i = 0.05\text{ m}^3/\text{s}$, and the level rise at $t = 10\text{ s}$ *(Ogata Ch. 3)*.
> **(b)** An armature-controlled DC servomotor has negligible armature inductance ($L_a \approx 0$), $R_a = 2.0\ \Omega$, $K_t = 0.5\text{ N}\cdot\text{m/A}$, $K_b = 0.5\text{ V}\cdot\text{s/rad}$, rotor inertia $J = 0.02\text{ kg}\cdot\text{m}^2$, and viscous friction $B = 0.05\text{ N}\cdot\text{m}\cdot\text{s/rad}$. Find the motor gain $K_m$, mechanical time constant $\tau_m$, and steady-state speed (in $\text{rad/s}$ and $\text{rpm}$) for a $24\text{ V}$ step input *(Nise Ch. 2; Dorf & Bishop Ch. 2)*.
>
> **Basis.** Linearized deviation variables around steady operating level; negligible $L_a$ and zero load torque in part (b).
>
> **Part (a): Liquid-level tank.**
> Compute the time constant $\tau$ and static gain $K$:
> $$\tau = R_h A = (4.0\text{ s/m}^2)(2.5\text{ m}^2) = 10.0\text{ s}, \qquad K = R_h = 4.0\text{ s/m}^2$$
> $$\frac{H(s)}{Q_i(s)} = \frac{4.0}{10.0 s + 1}$$
> For a step change $\Delta q_i = 0.05\text{ m}^3/\text{s}$:
> $$\Delta h_{ss} = K\,\Delta q_i = (4.0\text{ s/m}^2)(0.05\text{ m}^3/\text{s}) = 0.200\text{ m}$$
> $$\Delta h(10\text{ s}) = \Delta h_{ss}\left(1 - e^{-10.0/10.0}\right) = (0.200\text{ m})(1 - e^{-1}) = (0.200\text{ m})(0.6321) = 0.1264\text{ m}$$
>
> **Part (b): Armature-controlled DC servomotor.**
> Compute the effective damping denominator $R_a B + K_t K_b$:
> $$R_a B + K_t K_b = (2.0\ \Omega)(0.05\text{ N}\cdot\text{m}\cdot\text{s/rad}) + (0.5\text{ N}\cdot\text{m/A})(0.5\text{ V}\cdot\text{s/rad}) = 0.10 + 0.25 = 0.35\ \Omega\cdot\text{N}\cdot\text{m}\cdot\text{s/rad}$$
> Compute motor gain $K_m$ and mechanical time constant $\tau_m$:
> $$K_m = \frac{K_t}{R_a B + K_t K_b} = \frac{0.5}{0.35} = 1.4286\text{ rad/(s}\cdot\text{V)}$$
> $$\tau_m = \frac{R_a J}{R_a B + K_t K_b} = \frac{(2.0)(0.02)}{0.35} = \frac{0.04}{0.35} = 0.1143\text{ s}$$
> Compute steady-state speed for $E_a = 24\text{ V}$:
> $$\omega_{ss} = K_m E_a = (1.4286\text{ rad/(s}\cdot\text{V)})(24\text{ V}) = 34.29\text{ rad/s}$$
> $$N_{ss} = \frac{34.2857\text{ rad/s} \times 60\text{ s/min}}{2\pi\text{ rad/rev}} = 327.4\text{ rpm}$$
>
> > [!success] Answer
> > (a) $\dfrac{H(s)}{Q_i(s)} = \dfrac{4.0}{10.0s + 1}$, $\tau = 10.0\text{ s}$, $\Delta h_{ss} = 0.200\text{ m}$, $\Delta h(10\text{ s}) = 0.126\text{ m}$.
> > (b) $K_m = 1.43\text{ rad/(s}\cdot\text{V)}$, $\tau_m = 0.114\text{ s}$, $\omega_{ss} = 34.3\text{ rad/s}$ ($327.4\text{ rpm}$).

## 3. Block diagrams and Mason's Gain Formula

Real control loops connect multiple transfer functions: a controller, an actuator, a plant, a tachometer inner loop, and a position outer loop. Rather than writing coupled algebraic equations from scratch every time, engineers represent interconnected subsystems as **block diagrams** or **signal-flow graphs (SFGs)** and reduce them to a single overall transfer function $T(s) = C(s)/R(s)$.

### 3.1 Canonical closed-loop transfer function and block-diagram algebra

In the canonical feedback loop of Figure 1.1b with forward-path transfer function $G(s) = G_c(s)G_p(s)$ and feedback-path transfer function $H(s)$:
$$E(s) = R(s) \mp H(s)C(s), \qquad C(s) = G(s)E(s)$$
Substituting $E(s)$ into $C(s)$ and solving for $C(s)/R(s)$ gives the fundamental closed-loop relation *(Ogata Ch. 2; Nise Ch. 5)*:

> [!info] Canonical closed-loop transfer function
> For a feedback loop with forward-path gain $G(s)$ and feedback-path gain $H(s)$:
> $$T(s) = \frac{C(s)}{R(s)} = \frac{G(s)}{1 + G(s)H(s)} \quad \text{(negative feedback)}, \qquad T(s) = \frac{G(s)}{1 - G(s)H(s)} \quad \text{(positive feedback)}$$
> The product $G(s)H(s)$ is the **open-loop transfer function** (or **loop gain**). Setting $1 + G(s)H(s) = 0$ yields the **closed-loop characteristic equation**.
>
> *(Ogata Ch. 2; Nise Ch. 5)*

> [!tip] Quick fact
> Memorize the sign flip: **negative feedback puts a PLUS sign** in the denominator ($1 + GH$), while **positive feedback puts a MINUS sign** ($1 - GH$). When a load disturbance $D(s)$ enters between $G_1(s)$ and $G_2(s)$, apply **superposition**: set $R(s) = 0$ and read the forward path from $D(s)$ to $C(s)$ ($G_2$) over the same loop denominator $1 + G_1 G_2 H$.

Six reduction moves simplify any nested block diagram:

| Operation | Original arrangement | Equivalent reduced form |
|---|---|---|
| Cascade (series) | $G_1$ followed directly by $G_2$ | Single block $G_1 G_2$ |
| Parallel | $G_1$ and $G_2$ fed by same node, summed | Single block $G_1 \pm G_2$ |
| Feedback loop | Forward $G$, negative/positive feedback $H$ | $\dfrac{G}{1 \pm GH}$ |
| Move pickoff point ahead of $G$ | Pickoff after $G$ moved before $G$ | Insert $G$ into the moved branch |
| Move pickoff point behind $G$ | Pickoff before $G$ moved after $G$ | Insert $1/G$ into the moved branch |
| Move summing junction ahead/behind $G$ | Summing before $G$ moved after $G$ (or vice versa) | Multiply added input by $G$ (or by $1/G$) |

![[ce-03-block-diagram-and-sfg.webp|560]]
*Figure 3.1: (a) Multi-loop block diagram with inner feedback $H_1 = 0.5$, outer unity feedback $H_2 = 1$, and load disturbance $D(s)$ (Worked Example 3); (b) six-node signal-flow graph with two forward paths and three feedback loops for Mason's Gain Formula (Worked Example 4). Based on Ogata Ch. 2 and Nise Ch. 5.*

> [!example] Worked Example 3. Multi-loop block-diagram reduction and disturbance rejection
> For the multi-loop control system in Figure 3.1a, $G_1(s) = 5/s$, $G_2(s) = 4/(s + 2)$, inner feedback $H_1 = 0.5$, and outer unity feedback $H_2 = 1$.
> **(a)** Find the closed-loop reference transfer function $T(s) = C(s)/R(s)$ with $D(s) = 0$.
> **(b)** Find the disturbance transfer function $T_d(s) = C(s)/D(s)$ with $R(s) = 0$, and determine the steady-state output caused by a unit-step load disturbance $D(s) = 1/s$.
> *(Ogata Ch. 2; Nise Ch. 5)*
>
> **Basis.** Linear time-invariant system; superposition holds for simultaneous $R(s)$ and $D(s)$.
>
> **Part (a): Reduce inner loop, then outer loop ($D(s) = 0$).**
> Reduce the inner negative-feedback loop around $G_2(s)$ and $H_1$:
> $$G_{\text{in}}(s) = \frac{G_2(s)}{1 + G_2(s)H_1} = \frac{\frac{4}{s + 2}}{1 + \left(\frac{4}{s + 2}\right)(0.5)} = \frac{4}{(s + 2) + 2} = \frac{4}{s + 4}$$
> Multiply $G_1(s)$ and $G_{\text{in}}(s)$ in series to get the outer forward path:
> $$G_{\text{eq}}(s) = G_1(s)\,G_{\text{in}}(s) = \left(\frac{5}{s}\right)\left(\frac{4}{s + 4}\right) = \frac{20}{s(s + 4)}$$
> Close the outer unity-feedback loop ($H_2 = 1$):
> $$T(s) = \frac{C(s)}{R(s)} = \frac{G_{\text{eq}}(s)}{1 + G_{\text{eq}}(s)} = \frac{\frac{20}{s(s + 4)}}{1 + \frac{20}{s(s + 4)}} = \frac{20}{s^2 + 4s + 20}$$
>
> **Part (b): Disturbance transfer function ($R(s) = 0$) and steady-state rejection.**
> With $R(s) = 0$, the forward path from $D(s)$ to $C(s)$ is $G_{\text{in}}(s) = 4/(s + 4)$, while the feedback path from $C(s)$ back to the disturbance summing junction passes through $H_2 = 1$, the negative sign at the input summer, and $G_1(s) = 5/s$. Thus the loop gain is still $G_1(s)G_{\text{in}}(s)H_2 = 20/[s(s+4)]$:
> $$T_d(s) = \frac{C(s)}{D(s)} = \frac{G_{\text{in}}(s)}{1 + G_1(s)G_{\text{in}}(s)H_2} = \frac{\frac{4}{s + 4}}{1 + \frac{20}{s(s + 4)}} = \frac{4s}{s^2 + 4s + 20}$$
> Apply the Final Value Theorem ([[Laplace Transforms]]) for a unit-step disturbance $D(s) = 1/s$ (poles at $s = -2 \pm j4$ lie in the left-half plane, so the FVT is valid):
> $$c_{ss,d} = \lim_{s \to 0} s\,T_d(s)\,D(s) = \lim_{s \to 0} s\left(\frac{4s}{s^2 + 4s + 20}\right)\left(\frac{1}{s}\right) = \frac{0}{20} = 0$$
> The pure integrator $5/s$ located upstream of the disturbance completely eliminates steady-state disturbance error.
>
> > [!success] Answer
> > (a) $T(s) = \dfrac{20}{s^2 + 4s + 20}$; (b) $T_d(s) = \dfrac{4s}{s^2 + 4s + 20}$, and $c_{ss,d} = 0$ for a unit-step disturbance.

### 3.2 Signal-flow graphs and Mason's Gain Formula

When feedback loops overlap or cross over each other, moving summing junctions and pickoff points becomes error-prone. A **signal-flow graph (SFG)** replaces blocks with directed branches (each labeled with its gain) and replaces signals/summing junctions with circular **nodes**. **Mason's Gain Formula** reads the overall transfer function directly off the graph without redrawing it *(Nise Ch. 5; Dorf & Bishop Ch. 2)*:

> [!info] Mason's Gain Formula
> For any signal-flow graph from input node $R(s)$ to output node $C(s)$:
> $$T(s) = \frac{C(s)}{R(s)} = \frac{1}{\Delta} \sum_{k=1}^{N} P_k \Delta_k$$
> where:
> - $P_k$ is the gain product of the $k$-th **forward path** (a directed path from input to output that visits no node more than once);
> - $\Delta = 1 - \sum L_i + \sum L_i L_j - \sum L_i L_j L_k + \dots$ is the **graph determinant**, where $\sum L_i$ is the sum of all individual closed loop gains, $\sum L_i L_j$ is the sum of products of all **nontouching** loop pairs (loops sharing no common node), and $\sum L_i L_j L_k$ is the sum of products of nontouching loop triples;
> - $\Delta_k$ is the **cofactor** of forward path $P_k$, formed by taking $\Delta$ and deleting every loop term that touches any node on path $P_k$.
>
> *(Nise Ch. 5; Ogata Ch. 2)*

> [!example] Worked Example 4. Overall gain via Mason's Gain Formula
> For the six-node signal-flow graph in Figure 3.1b, find the symbolic transfer function $T = x_6/x_1$ using Mason's Gain Formula, then evaluate $T$ numerically for $G_1 = 2$, $G_2 = 3$, $G_3 = 4$, $G_4 = 5$, $H_1 = 0.5$, $H_2 = 0.25$, and $H_3 = 0.1$ *(Nise Ch. 5; Dorf & Bishop Ch. 2)*.
>
> **Basis.** Directed SFG with input node $x_1 = R$ and output node $x_6 = C$; two loops touch if they share at least one node.
>
> **Step 1: List all forward paths.**
> - Path 1 ($x_1 \to x_2 \to x_3 \to x_4 \to x_5 \to x_6$): $P_1 = G_1 G_2 G_3 = (2)(3)(4) = 24$
> - Path 2 ($x_1 \to x_2 \to x_6$): $P_2 = G_4 = 5$
>
> **Step 2: List all individual feedback loops and nontouching pairs.**
> - $L_1$ (nodes $\{x_2, x_3\}$): $L_1 = -G_1 H_1 = -(2)(0.5) = -1.0$
> - $L_2$ (nodes $\{x_4, x_5\}$): $L_2 = -G_3 H_2 = -(4)(0.25) = -1.0$
> - $L_3$ (nodes $\{x_2, x_3, x_4, x_5\}$): $L_3 = -G_1 G_2 G_3 H_3 = -(2)(3)(4)(0.1) = -2.4$
> - Nontouching loop pairs: $L_1$ and $L_2$ share no nodes, so $L_1 L_2 = G_1 G_3 H_1 H_2 = (-1.0)(-1.0) = +1.0$. ($L_3$ touches both $L_1$ and $L_2$, so there are no other pairs and no nontouching triples.)
>
> **Step 3: Form the graph determinant $\Delta$ and path cofactors $\Delta_1, \Delta_2$.**
> $$\Delta = 1 - (L_1 + L_2 + L_3) + L_1 L_2 = 1 + G_1 H_1 + G_3 H_2 + G_1 G_2 G_3 H_3 + G_1 G_3 H_1 H_2$$
> $$\Delta = 1 - (-1.0 - 1.0 - 2.4) + 1.0 = 1 + 4.4 + 1.0 = 6.4$$
> - Path $P_1$ visits $\{x_1, x_2, x_3, x_4, x_5, x_6\}$, touching all three loops, so $\Delta_1 = 1$.
> - Path $P_2$ visits $\{x_1, x_2, x_6\}$, touching $L_1$ and $L_3$ at $x_2$, but **not** touching $L_2$ ($\{x_4, x_5\}$), so:
> $$\Delta_2 = 1 - L_2 = 1 + G_3 H_2 = 1 - (-1.0) = 2.0$$
>
> **Step 4: Apply Mason's Gain Formula.**
> $$T = \frac{P_1 \Delta_1 + P_2 \Delta_2}{\Delta} = \frac{G_1 G_2 G_3 + G_4(1 + G_3 H_2)}{1 + G_1 H_1 + G_3 H_2 + G_1 G_2 G_3 H_3 + G_1 G_3 H_1 H_2}$$
> $$T = \frac{(24)(1) + (5)(2.0)}{6.4} = \frac{24 + 10}{6.4} = \frac{34}{6.4} = 5.3125$$
>
> > [!success] Answer
> > $T = \dfrac{G_1 G_2 G_3 + G_4(1 + G_3 H_2)}{1 + G_1 H_1 + G_3 H_2 + G_1 G_2 G_3 H_3 + G_1 G_3 H_1 H_2} = 5.3125$.

## 4. Time-domain transient response of first- and second-order systems

Because real operating commands are rarely known in advance, control engineers benchmark every system against four standard test signals whose Laplace transforms were derived in [[Laplace Transforms]] *(Ogata Ch. 5; Nise Ch. 4)*:

| Test input | Time-domain $r(t)$ ($t \ge 0$) | Laplace transform $R(s)$ | Physical meaning |
|---|---|---|---|
| Unit impulse | $\delta(t)$ | $1$ | Sudden brief shock or hammer blow |
| Unit step | $u(t) = 1$ | $1/s$ | Instantaneous setpoint change (most common test) |
| Unit ramp | $t\,u(t)$ | $1/s^2$ | Constant-velocity target tracking |
| Unit parabolic | $\frac{1}{2}t^2 u(t)$ | $1/s^3$ | Constant-acceleration target tracking |

### 4.1 First-order systems and time constant $\tau$

A general first-order system with DC gain $K$ and time constant $\tau$ has transfer function $G(s) = \dfrac{K}{\tau s + 1} = \dfrac{K/\tau}{s + 1/\tau}$ (a single real pole at $s = -1/\tau$). Extending the $RC$ ($\tau = RC$) and $RL$ ($\tau = L/R$) charging curves from [[Electrical fundamentals & circuits]], its response to a unit step $R(s) = 1/s$ is:

$$C(s) = \frac{K}{s(\tau s + 1)} = K\left(\frac{1}{s} - \frac{1}{s + 1/\tau}\right) \implies c(t) = K\left(1 - e^{-t/\tau}\right), \quad t \ge 0$$

> [!tip] Quick fact
> Four benchmark numbers define every first-order step response *(Ogata Ch. 5; Nise Ch. 4)*:
> - **At $t = \tau$:** response reaches $1 - e^{-1} = 63.2\%$ of its final value (and the initial tangent line at $t = 0$, with slope $K/\tau$, hits $K$ at $t = \tau$).
> - **Rise time ($10\%$ to $90\%$):** $t_r = \tau \ln(9) \approx 2.20\,\tau$.
> - **Settling time ($\pm 5\%$ band):** $t_s(5\%) = \tau \ln(20) \approx 3.00\,\tau$.
> - **Settling time ($\pm 2\%$ band):** $t_s(2\%) = \tau \ln(50) \approx 3.91\,\tau \approx 4\tau$.
> First-order systems **never overshoot** a step input.

![[ce-04-first-and-second-order-step.webp|580]]
*Figure 4.1: (a) First-order unit-step response showing initial slope $1/\tau$, $63.2\%$ point at $\tau$, $10\%$-$90\%$ rise time $2.2\tau$, and $\pm 5\%$ / $\pm 2\%$ settling times; (b) canonical second-order unit-step response family across damping ratios $\zeta = 0$ to $2.0$. Based on Ogata Ch. 5 and Nise Ch. 4.*

> [!example] Worked Example 5. First-order thermal sensor step response
> A thermocouple inside a protective stainless-steel thermowell behaves as a first-order lag with time constant $\tau = 8.0\text{ s}$. Initially at ambient temperature $T_0 = 25\ ^\circ\text{C}$, it is suddenly inserted into a flue-gas duct at $T_f = 225\ ^\circ\text{C}$.
> **(a)** Find the indicated temperature at $t = 8.0\text{ s}$ and $t = 20.0\text{ s}$.
> **(b)** Find the time required for the thermocouple reading to reach $200\ ^\circ\text{C}$.
> **(c)** Find the $10\%$-$90\%$ rise time $t_r$ and the $\pm 2\%$ settling time $t_s(2\%)$.
> *(Ogata Ch. 5; Nise Ch. 4)*
>
> **Basis.** Constant convective heat-transfer coefficient ($h_c$ constant, so $\tau = R_t C_t = 8.0\text{ s}$ is constant); step change $\Delta T_{ss} = T_f - T_0 = 200\ ^\circ\text{C}$.
>
> **Part (a): Indicated temperatures at $t = 8.0\text{ s}$ and $t = 20.0\text{ s}$.**
> $$T(t) = T_0 + (T_f - T_0)\left(1 - e^{-t/\tau}\right) = 25 + 200\left(1 - e^{-t/8.0}\right)$$
> $$T(8.0\text{ s}) = 25 + 200\left(1 - e^{-1}\right) = 25 + 200(0.63212) = 151.4\ ^\circ\text{C}$$
> $$T(20.0\text{ s}) = 25 + 200\left(1 - e^{-2.5}\right) = 25 + 200(1 - 0.082085) = 208.6\ ^\circ\text{C}$$
>
> **Part (b): Time to reach $200\ ^\circ\text{C}$.**
> $$200 = 25 + 200\left(1 - e^{-t/8.0}\right) \implies 1 - e^{-t/8.0} = \frac{175}{200} = 0.875 \implies e^{-t/8.0} = 0.125$$
> $$t = -8.0\ln(0.125) = (8.0\text{ s})(2.07944) = 16.64\text{ s}$$
>
> **Part (c): Rise time and $\pm 2\%$ settling time.**
> $$t_r = \tau\ln(9) = (8.0\text{ s})(2.1972) = 17.58\text{ s} \quad (\text{rule of thumb } 2.2\tau = 17.6\text{ s})$$
> $$t_s(2\%) = -\tau\ln(0.02) = (8.0\text{ s})(3.9120) = 31.30\text{ s} \quad (\text{board rule of thumb } 4\tau = 32.0\text{ s})$$
>
> > [!success] Answer
> > (a) $T(8\text{ s}) = 151.4\ ^\circ\text{C}$, $T(20\text{ s}) = 208.6\ ^\circ\text{C}$; (b) $t = 16.64\text{ s}$; (c) $t_r = 17.6\text{ s}$, $t_s(2\%) = 31.3\text{ s}$ (or $32.0\text{ s}$ by the $4\tau$ approximation).

### 4.2 Canonical second-order systems, damping regimes, and $s$-plane geometry

A standard (canonical) second-order system with unity DC gain is parameterized by its **undamped natural frequency** $\omega_n$ (rad/s) and **damping ratio** $\zeta$ (dimensionless) *(Ogata Ch. 5; Nise Ch. 4)*:

$$T(s) = \frac{\omega_n^2}{s^2 + 2\zeta\omega_n s + \omega_n^2}$$

The characteristic equation $s^2 + 2\zeta\omega_n s + \omega_n^2 = 0$ has poles $s_{1,2} = -\zeta\omega_n \pm \omega_n\sqrt{\zeta^2 - 1}$. The value of $\zeta$ divides all second-order behavior into four physical regimes (Figure 4.1b):

| Damping ratio $\zeta$ | Regime | Closed-loop poles | Unit-step response character |
|---|---|---|---|
| $\zeta = 0$ | **Undamped** | Pure imaginary: $\pm j\omega_n$ | Sustained oscillation $1 - \cos(\omega_n t)$ (never settles) |
| $0 < \zeta < 1$ | **Underdamped** | Complex conjugate LHP: $-\sigma \pm j\omega_d$ | Fast rise with decaying oscillation and overshoot |
| $\zeta = 1$ | **Critically damped** | Repeated real LHP: $-\omega_n, -\omega_n$ | Fastest non-oscillatory response without overshoot |
| $\zeta > 1$ | **Overdamped** | Two distinct real LHP poles | Sluggish monotonic rise with no overshoot |

For the underdamped case ($0 < \zeta < 1$), define the **attenuation (real part)** $\sigma = \zeta\omega_n$ and the **damped natural frequency** $\omega_d = \omega_n\sqrt{1 - \zeta^2}$. On the complex $s$-plane (Figure 5.1a), the poles sit at $s = -\sigma \pm j\omega_d$ at radial distance $\omega_n = \sqrt{\sigma^2 + \omega_d^2}$ from the origin and angle $\theta = \cos^{-1}(\zeta)$ measured from the negative real axis. Moving poles farther left (larger $\sigma$) shortens settling time; reducing the angle $\theta$ (larger $\zeta$) reduces overshoot.

### 4.3 Underdamped step-response specifications

Inverting $C(s) = \frac{\omega_n^2}{s(s^2 + 2\zeta\omega_n s + \omega_n^2)}$ via [[Laplace Transforms]] yields:
$$c(t) = 1 - \frac{1}{\sqrt{1 - \zeta^2}} e^{-\zeta\omega_n t} \sin\left(\omega_d t + \beta\right), \qquad \beta = \cos^{-1}(\zeta)$$

Differentiating $c(t)$ to find the first maximum and bounding the exponential envelope $e^{-\zeta\omega_n t}$ yields the four standard time-domain design formulas *(Ogata Ch. 5; Nise Ch. 4)*:

1. **Peak time** $t_p$ (time to first peak overshoot):
   $$t_p = \frac{\pi}{\omega_d} = \frac{\pi}{\omega_n\sqrt{1 - \zeta^2}}$$
2. **Percent overshoot** $\%OS$ (depends **only** on $\zeta$):
   $$\%OS = 100\,\exp\left(-\frac{\pi\zeta}{\sqrt{1 - \zeta^2}}\right) \qquad \Longleftrightarrow \qquad \zeta = \frac{-\ln(\%OS / 100)}{\sqrt{\pi^2 + \left[\ln(\%OS / 100)\right]^2}}$$
3. **Settling time** $t_s$ (time to stay inside the tolerance band around final value):
   $$t_s(2\%) \approx \frac{4}{\zeta\omega_n} = \frac{4}{\sigma}, \qquad t_s(5\%) \approx \frac{3}{\zeta\omega_n} = \frac{3}{\sigma}$$
4. **Rise time** $t_r$ ($0\%$ to $100\%$ for underdamped systems):
   $$t_r = \frac{\pi - \beta}{\omega_d}, \qquad \beta = \cos^{-1}(\zeta) \text{ (in radians)}$$

> [!tip] Quick fact
> Two numbers to keep in memory for fast sanity checks: at $\zeta = 0.5$, $\%OS = 16.3\%$; at $\zeta = 0.707 = 1/\sqrt{2}$ (the classic $45^\circ$ pole angle), $\%OS = 4.32\%$ (nearly minimal overshoot with fast rise time) *(Nise Ch. 4)*.

> [!example] Worked Example 6. Second-order step specifications and reverse controller design
> **(a)** A closed-loop servo has transfer function $T(s) = \dfrac{25}{s^2 + 6s + 25}$. Find $\omega_n$, $\zeta$, $\omega_d$, peak time $t_p$, percent overshoot $\%OS$, $0$-$100\%$ rise time $t_r$, and settling times $t_s(2\%)$ and $t_s(5\%)$ *(Ogata Ch. 5; Nise Ch. 4)*.
> **(b)** A unity-feedback system has open-loop transfer function $G(s) = \dfrac{K}{s(s + a)}$. Find the values of gain $K$ and parameter $a$ required to achieve $\%OS = 10\%$ and $t_s(2\%) = 2.0\text{ s}$.
>
> **Basis.** Canonical second-order system with no finite zeros; standard $4/(\zeta\omega_n)$ settling-time formula.
>
> **Part (a): Direct specification calculation from $T(s) = 25/(s^2 + 6s + 25)$.**
> Match the denominator to $s^2 + 2\zeta\omega_n s + \omega_n^2$:
> $$\omega_n = \sqrt{25} = 5.00\text{ rad/s}, \qquad 2\zeta\omega_n = 6 \implies \sigma = \zeta\omega_n = 3.00\text{ s}^{-1}, \qquad \zeta = \frac{3.00}{5.00} = 0.600$$
> $$\omega_d = \omega_n\sqrt{1 - \zeta^2} = 5.00\sqrt{1 - 0.600^2} = 5.00(0.800) = 4.00\text{ rad/s}$$
> Compute the time-domain specifications:
> $$t_p = \frac{\pi}{\omega_d} = \frac{3.14159}{4.00\text{ rad/s}} = 0.785\text{ s}$$
> $$\%OS = 100\,\exp\left(-\frac{\pi(0.600)}{0.800}\right) = 100\,e^{-2.3562} = 9.48\%$$
> $$\beta = \cos^{-1}(0.600) = 0.9273\text{ rad} \implies t_r = \frac{\pi - 0.9273}{4.00} = 0.554\text{ s}$$
> $$t_s(2\%) = \frac{4}{\sigma} = \frac{4}{3.00} = 1.333\text{ s}, \qquad t_s(5\%) = \frac{3}{\sigma} = \frac{3}{3.00} = 1.000\text{ s}$$
>
> **Part (b): Reverse design for $G(s) = K/[s(s + a)]$.**
> Close the unity-feedback loop:
> $$T(s) = \frac{G(s)}{1 + G(s)} = \frac{K}{s^2 + as + K} \implies \omega_n^2 = K, \quad 2\zeta\omega_n = a$$
> Invert $\%OS = 10\%$ ($0.10$) to find $\zeta$:
> $$\ln(0.10) = -2.30259 \implies \zeta = \frac{2.30259}{\sqrt{\pi^2 + (-2.30259)^2}} = \frac{2.30259}{\sqrt{9.8696 + 5.3019}} = \frac{2.30259}{3.8951} = 0.5912$$
> Use $t_s(2\%) = 2.0\text{ s}$ to find $\sigma = \zeta\omega_n$, then $\omega_n$, $a$, and $K$:
> $$\sigma = \zeta\omega_n = \frac{4}{t_s(2\%)} = \frac{4}{2.0\text{ s}} = 2.00\text{ s}^{-1}$$
> $$\omega_n = \frac{\sigma}{\zeta} = \frac{2.00}{0.5912} = 3.383\text{ rad/s}$$
> $$a = 2\sigma = 2(2.00) = 4.00\text{ s}^{-1}, \qquad K = \omega_n^2 = (3.3832)^2 = 11.45\text{ s}^{-2}$$
>
> > [!success] Answer
> > (a) $\omega_n = 5.00\text{ rad/s}$, $\zeta = 0.600$, $\omega_d = 4.00\text{ rad/s}$, $t_p = 0.785\text{ s}$, $\%OS = 9.48\%$, $t_r = 0.554\text{ s}$, $t_s(2\%) = 1.33\text{ s}$, $t_s(5\%) = 1.00\text{ s}$.
> > (b) $a = 4.00$, $K = 11.45$.

## 5. Steady-state error, System Type, and sensitivity

Transient response describes how a system moves during the first few seconds; **steady-state error** $e_{ss} = \lim_{t \to \infty} e(t)$ measures how accurately it holds the target once transients die out.

### 5.1 Final Value Theorem, System Type $N$, and static error constants

For a **stable** unity-feedback system ($H(s) = 1$), the error transform is $E(s) = R(s) - C(s) = \dfrac{R(s)}{1 + G(s)}$. Applying the Final Value Theorem from [[Laplace Transforms]] gives:

$$e_{ss} = \lim_{t \to \infty} e(t) = \lim_{s \to 0} s\,E(s) = \lim_{s \to 0} \frac{s\,R(s)}{1 + G(s)}$$

> [!info] System Type $N$
> Write the open-loop transfer function $G(s)$ in factored form:
> $$G(s) = \frac{K \prod_{i}(s + z_i)}{s^N \prod_{j}(s + p_j)} \qquad (z_i \ne 0,\ p_j \ne 0)$$
> The exponent $N \in \{0, 1, 2, \dots\}$ (the number of **pure integrators** $1/s$ in the open-loop transfer function) is the **System Type**. System Type is an **open-loop** property distinct from the order of the system.
>
> *(Ogata Ch. 5; Nise Ch. 7)*

Substituting $R(s) = A/s$ (step of amplitude $A$), $R(s) = A/s^2$ (ramp $At$), and $R(s) = A/s^3$ (parabola $\frac{1}{2}At^2$) into $e_{ss}$ defines the three **static error constants** *(Nise Ch. 7; Ogata Ch. 5)*:

- **Position error constant:** $K_p = \lim_{s \to 0} G(s)$
- **Velocity error constant:** $K_v = \lim_{s \to 0} s\,G(s)$
- **Acceleration error constant:** $K_a = \lim_{s \to 0} s^2\,G(s)$

| System Type $N$ | Step input $r(t) = A\,u(t)$ | Ramp input $r(t) = A\,t$ | Parabolic input $r(t) = \frac{1}{2}A\,t^2$ |
|---|---|---|---|
| **Type 0** (no integrator) | $e_{ss} = \dfrac{A}{1 + K_p}$ (finite offset) | $\infty$ | $\infty$ |
| **Type 1** (one $1/s$) | $0$ | $e_{ss} = \dfrac{A}{K_v}$ (constant lag) | $\infty$ |
| **Type 2** (two $1/s^2$) | $0$ | $0$ | $e_{ss} = \dfrac{A}{K_a}$ (constant lag) |

> [!tip] Quick fact
> Each pure integrator ($1/s$) added to the forward path shifts the zero-error boundary one column to the right: Type 1 eliminates step error completely, and Type 2 eliminates both step and ramp error. Always check **closed-loop stability first**: the Final Value Theorem produces meaningless numbers if any closed-loop pole lies in the right-half plane or on the $j\omega$-axis *(Nise Ch. 7)*.

![[ce-05-splane-poles-and-sensitivity.webp|580]]
*Figure 5.1: (a) $s$-plane pole geometry for Worked Example 6a showing $\sigma = \zeta\omega_n$, $\omega_d$, $\omega_n$, and damping angle $\theta = \cos^{-1}\zeta$; (b) unit-ramp tracking responses comparing Type 0 (divergent error), Type 1 (constant steady-state lag $1/K_v$), and Type 2 (zero steady-state ramp error). Based on Ogata Ch. 5 and Nise Ch. 4, 7.*

### 5.2 Sensitivity to plant and sensor parameter variations

Physical components wear and drift during service: heat-exchanger tubes foul, motor windings warm and raise $R_a$, and pump impellers erode. **Sensitivity** $S_\alpha^T$ measures the percentage change in closed-loop transfer function $T$ per percentage change in parameter $\alpha$ *(Dorf & Bishop Ch. 4; Nise Ch. 7)*:

$$S_\alpha^T = \frac{\partial T / T}{\partial \alpha / \alpha} = \frac{\alpha}{T}\frac{\partial T}{\partial \alpha}$$

For the canonical negative-feedback loop $T = \dfrac{G}{1 + GH}$, differentiating with respect to $G$ and $H$ yields two contrasting results:

$$S_G^T = \frac{1}{1 + GH}, \qquad S_H^T = -\frac{GH}{1 + GH}$$

When loop gain $|GH| \gg 1$, plant sensitivity $|S_G^T| \ll 1$ (feedback strongly suppresses plant drift), whereas sensor sensitivity $S_H^T \approx -1$ (any calibration error in the feedback sensor $H$ passes almost 100% straight to the output). That is why industrial plants invest heavily in accurate, stable transmitters ($H$) even when the actuator and valve ($G$) are cheap and nonlinear.

> [!example] Worked Example 7. Steady-state error constants and closed-loop sensitivity
> **(a)** A stable unity-feedback system has open-loop transfer function $G(s) = \dfrac{20(s + 3)}{s(s + 2)(s + 5)}$. Determine the System Type, the static error constants $K_p, K_v, K_a$, and the steady-state error for a unit step $r(t) = u(t)$, a unit ramp $r(t) = t$, and a ramp $r(t) = 5t$ *(Ogata Ch. 5; Nise Ch. 7)*.
> **(b)** A negative-feedback loop has nominal DC plant gain $G = 50$ and feedback sensor gain $H = 0.2$. Compute the nominal closed-loop gain $T$, sensitivities $S_G^T$ and $S_H^T$, and both the approximate and exact percent change in $T$ when $G$ drops by $10\%$ (to $45$) *(Dorf & Bishop Ch. 4)*.
>
> **Basis.** Closed-loop system in (a) is assumed stable (verifiable via characteristic polynomial $s^3 + 7s^2 + 30s + 60 = 0$, all LHP roots); linear sensitivity evaluated at nominal operating point in (b).
>
> **Part (a): System Type and static error constants.**
> Inspection of $G(s)$ shows a single $s^1$ factor in the denominator, so this is a **Type 1** system ($N = 1$).
> $$K_p = \lim_{s \to 0} \frac{20(s + 3)}{s(s + 2)(s + 5)} = \infty \implies e_{ss}(\text{step}) = \frac{1}{1 + \infty} = 0$$
> $$K_v = \lim_{s \to 0} s\,G(s) = \lim_{s \to 0} \frac{20(s + 3)}{(s + 2)(s + 5)} = \frac{20(3)}{(2)(5)} = \frac{60}{10} = 6.00\text{ s}^{-1}$$
> $$K_a = \lim_{s \to 0} s^2\,G(s) = 0 \implies e_{ss}(\text{parabola}) = \infty$$
> Steady-state ramp errors:
> $$e_{ss}(t) = \frac{1}{K_v} = \frac{1}{6.00} = 0.1667, \qquad e_{ss}(5t) = \frac{5}{K_v} = \frac{5}{6.00} = 0.8333$$
>
> **Part (b): Closed-loop sensitivity.**
> Compute loop gain $GH = (50)(0.2) = 10.0$ and nominal closed-loop gain $T$:
> $$T_{\text{nom}} = \frac{G}{1 + GH} = \frac{50}{1 + 10.0} = \frac{50}{11} = 4.5455$$
> Compute sensitivities:
> $$S_G^T = \frac{1}{1 + GH} = \frac{1}{11} = 0.0909, \qquad S_H^T = -\frac{GH}{1 + GH} = -\frac{10}{11} = -0.9091$$
> For a $-10\%$ drop in $G$ ($G_{\text{new}} = 45$):
> $$\left(\frac{\Delta T}{T}\right)_{\text{approx}} = S_G^T \left(\frac{\Delta G}{G}\right) = (0.0909)(-10\%) = -0.909\%$$
> $$T_{\text{new}} = \frac{45}{1 + (45)(0.2)} = \frac{45}{10} = 4.5000 \implies \left(\frac{\Delta T}{T}\right)_{\text{exact}} = \frac{4.5000 - 4.5455}{4.5455} \times 100\% = -1.000\%$$
> Feedback reduced a $10\%$ plant degradation to just a $1.0\%$ output error.
>
> > [!success] Answer
> > (a) Type 1; $K_p = \infty$, $K_v = 6.00\text{ s}^{-1}$, $K_a = 0$; $e_{ss}(u) = 0$, $e_{ss}(t) = 0.167$, $e_{ss}(5t) = 0.833$.
> > (b) $T_{\text{nom}} = 4.55$, $S_G^T = 0.0909$, $S_H^T = -0.909$; $-10\%$ drop in $G$ causes $-0.91\%$ approx ($-1.00\%$ exact) change in $T$.

## 6. Stability fundamentals and basic control actions

A feedback loop that tracks fast is useless if it runs away or oscillates violently. Stability is therefore the first requirement of any control design.

### 6.1 BIBO stability and $s$-plane regions

> [!info] Bounded-Input Bounded-Output (BIBO) stability
> A linear time-invariant system is **BIBO stable** if every bounded input $|r(t)| \le M_r < \infty$ produces a bounded output $|c(t)| \le M_c < \infty$ for all $t \ge 0$. Equivalently, its impulse response $g(t)$ is absolutely integrable ($\int_0^\infty |g(t)|\,dt < \infty$), which holds **if and only if every closed-loop pole lies strictly in the open left-half $s$-plane** ($\text{Re}(p_j) < 0$).
>
> *(Ogata Ch. 5; Nise Ch. 6)*

Three pole regions govern system behavior (Figure 6.1a):
- **Strictly stable (all poles in open LHP, $\text{Re}(p) < 0$):** All natural modes decay exponentially to zero as $t \to \infty$.
- **Marginally stable (no RHP poles, at least one simple/non-repeated pole on the $j\omega$-axis):** Natural response neither decays nor grows (sustained constant oscillation or constant offset); a sinusoidal input at the pole frequency causes unbounded resonance, so it is **not** BIBO stable.
- **Unstable (at least one pole in the open RHP, $\text{Re}(p) > 0$, or any repeated pole on the $j\omega$-axis):** Natural modes grow without bound ($e^{+\sigma t}$ or $t\sin\omega t$).

A fast necessary (but not sufficient for degree $n \ge 3$) check on the characteristic polynomial $a_n s^n + a_{n-1} s^{n-1} + \dots + a_0 = 0$ is the **coefficient sign test**: for stability, **every coefficient must be present (nonzero) and have the same sign**. If any coefficient is zero or negative while $a_n > 0$, the system is immediately unstable (or at best marginally stable) without further work. For degree $n = 2$, all positive coefficients ($a_2, a_1, a_0 > 0$) are both necessary and sufficient for strict stability. For $n \ge 3$, full stability testing uses the **Routh-Hurwitz criterion**, developed in [[Modeling, stability & PID controllers]].

![[ce-06-splane-stability-and-pid-actions.webp|580]]
*Figure 6.1: (a) $s$-plane stability regions with representative impulse-response modes in the LHP, on the $j\omega$-axis, and in the RHP; (b) unit-step response of $G_p(s) = 2/(5s+1)$ under P-only control (11.1% steady-state offset) vs. PI control (zero steady-state offset) from Worked Example 8. Based on Ogata Ch. 5 and Nise Ch. 6, 9.*

### 6.2 Basic control actions: on-off, P, I, and D

Industrial controllers generate the control signal $u(t)$ from the actuating error $e(t)$ using one of four basic actions (or their combination in PID control) *(Ogata Ch. 2; Dorf & Bishop Ch. 7)*:

1. **Two-position (on-off) control:** The actuator snaps between fully open and fully closed (such as a domestic thermostat or refrigerator compressor relay). A small **differential gap (hysteresis band)** is built around the setpoint to prevent rapid chattering that would burn out relays and wear valve seats.
2. **Proportional (P) action:** $u(t) = K_p\,e(t)$ (transfer function $G_c(s) = K_p$). In process instrumentation, proportional gain is often stated as **proportional band** ($PB$), the percent of full-scale input change needed to drive the valve $100\%$ of its stroke:
   $$PB = \frac{100\%}{K_p}$$
   Increasing $K_p$ (narrowing $PB$) speeds up response and shrinks steady-state error, **but P-only control on a Type 0 plant always leaves a nonzero steady-state error called offset**, because a nonzero valve opening requires a nonzero error $e_{ss}$.
3. **Integral (I / reset) action:** $u(t) = K_i \int_0^t e(\tau)\,d\tau$ ($G_c(s) = K_i / s = K_p / (T_i s)$, where $T_i$ is the **integral or reset time**). Integral action inserts a pure pole at $s = 0$, raising the System Type by $1$ and **eliminating steady-state step offset completely**, at the cost of added phase lag and a tendency to oscillate if $K_i$ is too large.
4. **Derivative (D / rate) action:** $u(t) = K_d \frac{de}{dt}$ ($G_c(s) = K_d s = K_p T_d s$, where $T_d$ is the **derivative or rate time**). Derivative action responds to how fast the error changes. That added damping cuts overshoot and shortens settling time. It is **never used alone** (a constant nonzero error has $de/dt = 0$, so D-only produces zero steady-state action) and it amplifies high-frequency sensor noise.

Combining all three gives the parallel and ideal (ISA) **PID controller**:
$$G_{\text{PID}}(s) = K_p + \frac{K_i}{s} + K_d s = K_p\left(1 + \frac{1}{T_i s} + T_d s\right)$$

> [!tip] Quick fact
> Summary of PID roles for board MCQs: **P** sets overall speed and reduces (but does not remove) Type 0 offset; **I** eliminates steady-state step offset (raises System Type by 1) but slows settling and can induce overshoot; **D** adds anticipatory damping to cut overshoot and improve stability, but never removes steady-state error and amplifies noise *(Ogata Ch. 2; Nise Ch. 9)*.

> [!example] Worked Example 8. P-only offset vs. PI control and stability check
> A first-order thermal plant has transfer function $G_p(s) = \dfrac{2}{5s + 1}$ in a unity-feedback loop.
> **(a)** With a proportional controller $G_c(s) = K_p = 4$, find the proportional band $PB$, closed-loop transfer function $T(s)$, closed-loop time constant $\tau_{cl}$, closed-loop pole, and steady-state offset $e_{ss}$ to a unit-step setpoint change.
> **(b)** Replace the controller with a PI controller $G_c(s) = 4 + \dfrac{2}{s}$. Verify closed-loop stability from the characteristic roots and find the new steady-state error to a unit step.
> *(Ogata Ch. 5; Nise Ch. 7)*
>
> **Basis.** Unity feedback ($H(s) = 1$); unit-step input $R(s) = 1/s$.
>
> **Part (a): Proportional-only control ($K_p = 4$).**
> $$PB = \frac{100\%}{K_p} = \frac{100\%}{4} = 25\%$$
> Open-loop transfer function $G(s) = K_p G_p(s) = \dfrac{8}{5s + 1}$ (Type 0, $K_{p,\text{static}} = 8$).
> Close the loop:
> $$T(s) = \frac{G(s)}{1 + G(s)} = \frac{8}{(5s + 1) + 8} = \frac{8}{5s + 9} = \frac{8/9}{(5/9)s + 1}$$
> Closed-loop time constant and pole:
> $$\tau_{cl} = \frac{5}{9} = 0.556\text{ s}, \qquad s = -\frac{9}{5} = -1.80\text{ s}^{-1} \text{ (LHP, strictly stable)}$$
> Steady-state output and offset:
> $$c_{ss} = \frac{8}{9} = 0.8889 \implies e_{ss} = 1 - \frac{8}{9} = \frac{1}{9} = 0.1111 \text{ (11.11\% offset)}$$
>
> **Part (b): PI control ($G_c(s) = (4s + 2)/s$).**
> Open-loop transfer function:
> $$G(s) = G_c(s)G_p(s) = \frac{2(4s + 2)}{s(5s + 1)} = \frac{8s + 4}{s(5s + 1)} \quad \text{(Type 1)}$$
> Closed-loop characteristic equation $1 + G(s) = 0$:
> $$s(5s + 1) + (8s + 4) = 5s^2 + 9s + 4 = 0$$
> All three coefficients are positive ($5, 9, 4 > 0$), so this second-order system is strictly stable. Confirm by solving for the roots:
> $$s_{1,2} = \frac{-9 \pm \sqrt{9^2 - 4(5)(4)}}{2(5)} = \frac{-9 \pm \sqrt{81 - 80}}{10} = \frac{-9 \pm 1}{10} \implies s_1 = -0.80,\ s_2 = -1.00$$
> Both poles lie strictly in the LHP, so the Final Value Theorem applies. Because $G(s)$ is now Type 1 ($K_{p,\text{static}} = \infty$):
> $$e_{ss} = \frac{1}{1 + \infty} = 0$$
>
> > [!success] Answer
> > (a) $PB = 25\%$, $T(s) = \dfrac{8}{5s + 9}$, $\tau_{cl} = 0.556\text{ s}$, pole at $s = -1.80$, offset $e_{ss} = 0.111$ ($11.1\%$).
> > (b) Closed-loop poles at $s = -0.80$ and $-1.00$ (strictly stable, overdamped); steady-state step error $e_{ss} = 0$.

## 7. Self-checks

> [!question]- 1. Why does a $4\text{ to }20\text{ mA}$ transmitter use $4\text{ mA}$ instead of $0\text{ mA}$ for its $0\%$ measurement, and why is current preferred over voltage for long plant runs?
> > [!success]- Answer
> > The $4\text{ mA}$ **live zero** lets the controller distinguish a valid $0\%$ process reading ($4\text{ mA}$) from a dead loop fault such as a broken wire or power failure ($0\text{ mA}$). Current is preferred over voltage because series current is uniform everywhere in the loop (KCL), so long-cable resistance does not attenuate the signal.

> [!question]- 2. A block diagram has forward gain $G(s) = 10/(s+2)$ and **positive** feedback $H(s) = 0.1$. What is the closed-loop transfer function $T(s)$, and is it stable?
> > [!success]- Answer
> > For positive feedback, $T(s) = \dfrac{G}{1 - GH} = \dfrac{10/(s+2)}{1 - 1/(s+2)} = \dfrac{10}{s + 1}$. Its single pole is at $s = -1$ (strictly in the LHP), so it is still BIBO stable despite positive feedback because $GH(0) = 0.5 < 1$.

> [!question]- 3. A $4\text{ to }20\text{ mA}$ temperature transmitter is calibrated for $0\text{ to }250\ ^\circ\text{C}$. What temperature corresponds to an output current of $13.6\text{ mA}$?
> > [!success]- Answer
> > $T = 0 + \dfrac{13.6 - 4.0}{20.0 - 4.0}(250 - 0) = \dfrac{9.6}{16.0}(250) = 0.60(250) = 150.0\ ^\circ\text{C}$.

> [!question]- 4. A first-order system reaches $63.2\%$ of its final step value in $4.0\text{ s}$. Approximately how long will it take to settle within $\pm 2\%$ of its final value, and what is its overshoot?
> > [!success]- Answer
> > Reaching $63.2\%$ defines the time constant $\tau = 4.0\text{ s}$. Settling within $\pm 2\%$ takes $t_s(2\%) \approx 4\tau = 16.0\text{ s}$ (exact: $3.912\tau = 15.65\text{ s}$). A first-order system has $0\%$ overshoot.

> [!question]- 5. A canonical second-order system has closed-loop poles at $s = -2 \pm j\,2\sqrt{3}$. Find $\omega_n$, $\zeta$, $\%OS$, and $t_s(2\%)$.
> > [!success]- Answer
> > $\sigma = 2$, $\omega_d = 2\sqrt{3}$, so $\omega_n = \sqrt{2^2 + (2\sqrt{3})^2} = \sqrt{16} = 4.00\text{ rad/s}$, $\zeta = \sigma/\omega_n = 2/4 = 0.50$, $\%OS = 100\,e^{-\pi(0.5)/\sqrt{0.75}} = 16.30\%$, and $t_s(2\%) = 4/\sigma = 4/2 = 2.00\text{ s}$.

> [!question]- 6. A stable unity-feedback system has $G(s) = \dfrac{12}{s(s + 3)}$. What is its steady-state error for the ramp input $r(t) = 2t$?
> > [!success]- Answer
> > $G(s)$ has one integrator (Type 1), so $K_v = \lim_{s \to 0} s\,G(s) = 12/3 = 4.00\text{ s}^{-1}$. For $r(t) = 2t$ ($A = 2$), $e_{ss} = A/K_v = 2/4.00 = 0.50$.

> [!question]- 7. Can a closed-loop system with characteristic equation $s^3 + 4s^2 + 5 = 0$ be BIBO stable?
> > [!success]- Answer
> > No. The $s^1$ coefficient is missing ($a_1 = 0$), violating the necessary condition that all coefficients of a stable characteristic polynomial be strictly positive. At least one pole lies in the RHP or on the $j\omega$-axis.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Industrial 4-20 mA / 3-15 psig signal scaling
- **Spot it:** Given a calibrated transmitter span ($PV_{\min}$ to $PV_{\max}$) and a current in mA (or pneumatic pressure in psig), asked for the process value (or vice versa).
- **3-Minute Steps:**
  1. Compute fractional span $f = (I - 4)/16$ for $4\text{ to }20\text{ mA}$, or $f = (P - 3)/12$ for $3\text{ to }15\text{ psig}$.
  2. Multiply by process span and add zero offset: $PV = PV_{\min} + f(PV_{\max} - PV_{\min})$.
- **Traps & conventions:** Never divide by $20$ (or $15$) directly; the span is $16\text{ mA}$ (or $12\text{ psig}$) because of the live zero.
- **Sanity check:** $12\text{ mA}$ and $9\text{ psig}$ always correspond to exactly $50\%$ of span.

### Pattern 2: Closed-loop transfer function & block-diagram reduction
- **Spot it:** Given $G(s)$, $H(s)$, or a nested block diagram / signal-flow graph, asked for $C(s)/R(s)$ or $C(s)/D(s)$.
- **3-Minute Steps:**
  1. Reduce innermost feedback loops first using $G_{\text{in}} = G/(1 \pm GH)$ (plus for negative feedback, minus for positive).
  2. Combine series blocks by multiplication and parallel blocks by addition.
  3. For disturbance $D(s)$, set $R(s) = 0$; numerator is the forward path from $D$ to $C$, denominator is still $1 + G_{\text{loop}}$.
  4. If loops cross or overlap, switch to Mason's Gain Formula ($P_k$, $L_i$, nontouching pairs, $\Delta_k$).
- **Traps & conventions:** Watch the summing-junction sign (`+` vs. `-`); forgetting a negative feedback sign flips $1 + GH$ into $1 - GH$.
- **Sanity check:** Check the DC limit $s \to 0$ on both the original diagram and your reduced $T(s)$; they must match.

### Pattern 3: First-order step response ($\tau$, $t_r$, $t_s$)
- **Spot it:** Given $G(s) = K/(\tau s + 1)$, an $RC$/$RL$ circuit, a hydraulic tank, or a thermocouple lag.
- **3-Minute Steps:**
  1. Rewrite denominator as $(\tau s + 1)$ to read $\tau$ and static gain $K$ directly (if written as $b/(s + a)$, then $\tau = 1/a$ and $K = b/a$).
  2. Use $c(t) = c_0 + \Delta c_{ss}(1 - e^{-t/\tau})$ to find value at time $t$, or $t = -\tau\ln(1 - \text{fraction})$ to solve for time.
  3. Read $t_r \approx 2.2\tau$, $t_s(5\%) \approx 3\tau$, $t_s(2\%) \approx 4\tau$.
- **Traps & conventions:** Do not read the coefficient of $s$ as $\tau$ unless the constant term in the denominator is $1$.
- **Sanity check:** At $t = \tau$, the change must be $63.2\%$ of the total step, never $50\%$ (which occurs at $t = 0.693\tau$).

### Pattern 4: Second-order transient specifications ($t_p$, $\%OS$, $t_s$, $\zeta$, $\omega_n$)
- **Spot it:** Given $T(s) = \omega_n^2/(s^2 + 2\zeta\omega_n s + \omega_n^2)$ or pole locations $-\sigma \pm j\omega_d$, asked for $\%OS, t_p, t_s$, or reverse-solving for $K$ and $a$.
- **3-Minute Steps:**
  1. Make the $s^2$ coefficient equal to $1$; read $\omega_n = \sqrt{a_0}$ and $\sigma = a_1/2$, then $\zeta = \sigma/\omega_n$ and $\omega_d = \omega_n\sqrt{1 - \zeta^2}$.
  2. Compute $t_p = \pi/\omega_d$, $\%OS = 100\,e^{-\pi\zeta/\sqrt{1-\zeta^2}}$, and $t_s(2\%) = 4/\sigma$ (or $3/\sigma$ for $5\%$).
  3. For reverse design from $\%OS$ and $t_s$, get $\zeta$ from $\%OS$ first, $\sigma = 4/t_s$ second, then $\omega_n = \sigma/\zeta$.
- **Traps & conventions:** Make sure your calculator is in **radians** when computing $\beta = \cos^{-1}(\zeta)$ for $t_r = (\pi - \beta)/\omega_d$.
- **Sanity check:** If $\zeta = 0.5$, $\%OS \approx 16.3\%$; if $\zeta = 0.707$, $\%OS \approx 4.3\%$. If $\zeta \ge 1$, $\%OS = 0\%$.

### Pattern 5: Steady-state error ($K_p, K_v, K_a$) and System Type
- **Spot it:** Given unity-feedback $G(s)$ and a step, ramp, or parabolic input $r(t)$, asked for $e_{ss}$.
- **3-Minute Steps:**
  1. Count $N$ (power of $s$ factored out of the denominator of $G(s)$) to identify System Type.
  2. Compute the matching static constant ($K_p = G(0)$ for Type 0 step, $K_v = \lim_{s\to 0} sG(s)$ for Type 1 ramp, $K_a = \lim_{s\to 0} s^2 G(s)$ for Type 2 parabola).
  3. Scale by input amplitude $A$: $e_{ss} = A/(1 + K_p)$ for step, $A/K_v$ for ramp $At$, $A/K_a$ for parabola $\frac{1}{2}At^2$.
- **Traps & conventions:** Watch the input amplitude $A$ (for $r(t) = 5t^2$, write $r(t) = \frac{1}{2}(10)t^2$, so $A = 10$, not $5$!). Also verify closed-loop stability before trusting the FVT.
- **Sanity check:** For Type 1 on a step, $e_{ss}$ must be $0$; for Type 0 on a ramp, $e_{ss}$ must be $\infty$.

### Pattern 6: Control actions (P, PI, PID) and quick stability screening
- **Spot it:** Conceptual MCQ on offset, proportional band, integral reset, derivative noise, or a characteristic polynomial stability check.
- **3-Minute Steps:**
  1. For proportional band: $PB(\%) = 100/K_p$.
  2. For stability screening: check that every power of $s$ from $s^n$ down to $s^0$ is present and has the same sign; for $n = 2$, this is both necessary and sufficient.
  3. Match PID effects: P cuts offset (never to zero on Type 0), I drives step offset to zero, D adds damping without affecting steady-state error.
- **Traps & conventions:** Passing the positive-coefficient test does **not** guarantee stability for cubic ($n = 3$) or higher-order polynomials (check $a_2 a_1 > a_3 a_0$ for a cubic, covered in [[Modeling, stability & PID controllers]]).
- **Sanity check:** Adding an integrator to a Type 0 plant always increases closed-loop order by $1$ and removes step offset if the loop stays stable.

## Appendix A. Formula sheet

### Architecture, signals, and transfer functions

| Relation | Formula | Symbols and SI units |
|---|---|---|
| Linear 4-20 mA scaling | $I = 4 + 16\dfrac{PV - PV_{\min}}{PV_{\max} - PV_{\min}}$ | $I$: loop current (mA); $PV$: process variable |
| Linear 3-15 psig scaling | $P = 3 + 12\dfrac{PV - PV_{\min}}{PV_{\max} - PV_{\min}}$ | $P$: pneumatic signal (psig) |
| Canonical closed-loop TF | $T(s) = \dfrac{C(s)}{R(s)} = \dfrac{G(s)}{1 \pm G(s)H(s)}$ | $+$ for negative feedback, $-$ for positive feedback |
| Mason's Gain Formula | $T = \dfrac{1}{\Delta}\sum_{k=1}^{N} P_k \Delta_k$ | $P_k$: forward path gain; $\Delta$: graph determinant |
| $s$-domain electrical impedances | $Z_R = R,\quad Z_L = sL,\quad Z_C = \dfrac{1}{sC}$ | $R$ ($\Omega$), $L$ (H), $C$ (F), $s$ ($\text{s}^{-1}$) |
| Hydraulic tank TF | $\dfrac{H(s)}{Q_i(s)} = \dfrac{R_h}{R_h A s + 1}$ | $A$: area ($\text{m}^2$); $R_h$: resistance ($\text{s/m}^2$); $\tau = R_h A$ (s) |
| DC servomotor TF ($L_a \approx 0$) | $\dfrac{\Omega(s)}{E_a(s)} = \dfrac{K_t}{R_a J s + R_a B + K_t K_b}$ | $K_t$ ($\text{N}\cdot\text{m/A}$), $K_b$ ($\text{V}\cdot\text{s/rad}$), $J$ ($\text{kg}\cdot\text{m}^2$) |

### Time response, steady-state error, sensitivity, and PID

| Relation | Formula | Symbols and SI units |
|---|---|---|
| First-order step response | $c(t) = K\left(1 - e^{-t/\tau}\right)$ | $K$: DC gain; $\tau$: time constant (s) |
| First-order benchmarks | $t_r \approx 2.2\tau,\quad t_s(5\%) \approx 3\tau,\quad t_s(2\%) \approx 4\tau$ | $t_r$: 10%-90% rise time (s); $t_s$: settling time (s) |
| Canonical second-order TF | $T(s) = \dfrac{\omega_n^2}{s^2 + 2\zeta\omega_n s + \omega_n^2}$ | $\omega_n$: natural freq. (rad/s); $\zeta$: damping ratio |
| Damped frequency & attenuation | $\sigma = \zeta\omega_n,\quad \omega_d = \omega_n\sqrt{1 - \zeta^2}$ | $\sigma$ ($\text{s}^{-1}$); $\omega_d$ (rad/s) |
| Peak time & rise time ($0 < \zeta < 1$) | $t_p = \dfrac{\pi}{\omega_d},\quad t_r = \dfrac{\pi - \cos^{-1}\zeta}{\omega_d}$ | $\cos^{-1}\zeta$ in radians |
| Percent overshoot & inverse | $\%OS = 100\,e^{-\pi\zeta/\sqrt{1-\zeta^2}},\quad \zeta = \dfrac{-\ln(\%OS/100)}{\sqrt{\pi^2 + [\ln(\%OS/100)]^2}}$ | $\%OS$: percent overshoot (%) |
| Second-order settling times | $t_s(2\%) \approx \dfrac{4}{\zeta\omega_n},\quad t_s(5\%) \approx \dfrac{3}{\zeta\omega_n}$ | Valid for underdamped systems |
| Static error constants | $K_p = \lim_{s\to 0} G,\quad K_v = \lim_{s\to 0} sG,\quad K_a = \lim_{s\to 0} s^2 G$ | Unity feedback $H(s) = 1$, stable closed loop |
| Steady-state errors | $e_{ss,\text{step}} = \dfrac{A}{1+K_p},\quad e_{ss,\text{ramp}} = \dfrac{A}{K_v},\quad e_{ss,\text{para}} = \dfrac{A}{K_a}$ | Inputs: $Au(t)$, $At$, $\frac{1}{2}At^2$ |
| Closed-loop sensitivities | $S_G^T = \dfrac{1}{1 + GH},\quad S_H^T = -\dfrac{GH}{1 + GH}$ | Dimensionless fractional sensitivity |
| PID controller & proportional band | $G_{\text{PID}}(s) = K_p + \dfrac{K_i}{s} + K_d s,\quad PB = \dfrac{100\%}{K_p}$ | $K_p$, $K_i$ ($\text{s}^{-1}$), $K_d$ (s), $PB$ (%) |

## Appendix B. Board traps

1. **Sign flip in feedback formula:** Negative feedback produces $G/(1 + GH)$ with a **plus** sign in the denominator; positive feedback produces $G/(1 - GH)$ with a minus sign.
2. **Reading $\tau$ before normalizing the constant term to $1$:** In $G(s) = 10/(5s + 2)$, the time constant is **not** $5\text{ s}$; divide top and bottom by $2$ to get $5/(2.5s + 1)$, so $\tau = 2.5\text{ s}$ and DC gain $K = 5$.
3. **Confusing System Type with system order:** $G(s) = 10/[(s+1)(s+2)(s+3)]$ is third-order ($n = 3$) but **Type 0** ($N = 0$), because it has zero poles at the origin.
4. **Applying the Final Value Theorem to an unstable loop:** FVT returns a finite number even when $1 + G(s) = 0$ has RHP poles (where the true error blows up to $\infty$). Always verify stability first.
5. **Parabolic input factor of $1/2$:** The standard unit parabola is $r(t) = \frac{1}{2}t^2$ ($R(s) = 1/s^3$), so $e_{ss} = 1/K_a$. For $r(t) = t^2$, rewrite as $\frac{1}{2}(2)t^2$ so $A = 2$ and $e_{ss} = 2/K_a$.
6. **Using $K_p, K_v, K_a$ directly on non-unity feedback ($H(s) \ne 1$):** The static error constant formulas assume $E(s) = R(s) - C(s)$ ($H = 1$). If $H(s) \ne 1$, reduce the loop to an equivalent unity-feedback form or compute $E(s)$ directly.
7. **Forgetting live zero in 4-20 mA and 3-15 psig scaling:** A $12\text{ mA}$ signal is $50\%$ of span ($(12-4)/16$), not $60\%$ ($12/20$).
8. **Degrees instead of radians in $t_r = (\pi - \beta)/\omega_d$:** Computing $\beta = \cos^{-1}(\zeta)$ in degrees and subtracting from $\pi$ produces a nonsensical negative rise time.
9. **Assuming positive coefficients guarantee stability for $n \ge 3$:** All positive coefficients are necessary and sufficient for $n = 1, 2$, but only **necessary** for $n \ge 3$ (for example, $s^3 + s^2 + 2s + 24 = 0$ has all positive coefficients yet is unstable).
10. **Non-canonical second-order numerators or finite zeros:** The $\%OS$ formula $100\,e^{-\pi\zeta/\sqrt{1-\zeta^2}}$ applies strictly to $\omega_n^2/(s^2 + 2\zeta\omega_n s + \omega_n^2)$ with no finite zeros. A finite LHP zero near the poles increases overshoot significantly.
11. **Forgetting nonzero initial conditions:** Transfer functions assume **zero initial conditions**. If $y(0) \ne 0$, solve the IVP directly in the $s$-domain using [[Laplace Transforms]].
12. **Thinking feedback protects against sensor drift:** High loop gain suppresses plant variations ($S_G^T \approx 1/(GH) \ll 1$), but sensor gain errors pass nearly unattenuated to the output ($S_H^T \approx -1$).

## Appendix C. Source index and figure specifications

### Source index

| Reference | Chapters / Scope used | Pack sections |
|---|---|---|
| Katsuhiko Ogata, *Modern Control Engineering* (5th ed., Prentice Hall) | Ch. 1 (Introduction), Ch. 2 (Mathematical modeling & block diagrams), Ch. 3 (Mechanical, electrical, fluid, thermal systems), Ch. 5 (Transient & steady-state response, stability) | Sections 1-6, Worked Examples 1-8 |
| Norman S. Nise, *Control Systems Engineering* (8th ed., Wiley) | Ch. 1 (Introduction), Ch. 2 (Frequency-domain modeling), Ch. 4 (Time response), Ch. 5 (Block diagrams & Mason's rule), Ch. 6 (Stability), Ch. 7 (Steady-state errors), Ch. 9 (PID basics) | Sections 1-6, Worked Examples 1-8 |
| Richard C. Dorf & Robert H. Bishop, *Modern Control Systems* (13th ed., Pearson) | Ch. 1 (Introduction), Ch. 2 (Mathematical models & SFGs), Ch. 4 (Feedback characteristics & sensitivity), Ch. 5 (Performance), Ch. 7 (PID overview) | Sections 1-3, 5-6, Worked Examples 2, 4, 7 |
| CHED Memorandum Order No. 97, Series of 2017 | BSME Control Engineering course description and unit scope | Course framing, Sections 1-6 |

### Figure inventory (`Images/`)

| File | Section | Description and data basis |
|---|---|---|
| `ce-01-open-vs-closed-loop.webp` | Section 1.1 | Open-loop vs. canonical negative-feedback closed-loop block diagram with disturbance $D(s)$ and 4-20 mA transmitter loop (Ogata Ch. 1, pp. 1-12) |
| `ce-02-physical-analogies-rlc-mech.webp` | Section 2.2 | Side-by-side physical models and $s$-domain transfer functions for series RLC circuit, mass-spring-damper, and first-order hydraulic tank |
| `ce-03-block-diagram-and-sfg.webp` | Section 3.1 | Multi-loop block diagram with disturbance (Worked Example 3) and six-node signal-flow graph for Mason's Gain Formula (Worked Example 4) |
| `ce-04-first-and-second-order-step.webp` | Section 4.1 | Computed first-order step response ($\tau, 2.2\tau, 3\tau, 4\tau$) and canonical second-order step-response family ($\zeta = 0$ to $2.0$) |
| `ce-05-splane-poles-and-sensitivity.webp` | Section 5.1 | $s$-plane pole geometry for Worked Example 6a ($-3 \pm j4$) and computed unit-ramp tracking curves for Type 0, Type 1, and Type 2 systems |
| `ce-06-splane-stability-and-pid-actions.webp` | Section 6.1 | $s$-plane stability regions with impulse modes and computed P-only vs. PI step responses for $G_p(s) = 2/(5s+1)$ (Worked Example 8) |
