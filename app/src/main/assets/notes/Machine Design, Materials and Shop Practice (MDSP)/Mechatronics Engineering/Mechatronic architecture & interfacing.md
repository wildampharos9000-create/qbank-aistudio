---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Mechatronics Engineering
topic: "Mechatronic architecture & interfacing"
subtopic:
  - "System loops & mechanical transmission interfacing"
concepts:
  - mechatronic co-design, V-model workflow, and the 8-stage closed-loop signal chain
  - open-loop vs. closed-loop architectures, feedforward, and end-to-end interface bookkeeping
  - mechanical natural frequency, control loop bandwidth hierarchy, Nyquist vs. control sampling rate, and zero-order hold phase lag
  - reflected rotational inertia (J_L / N^2), reflected damping, reflected load torque, and optimal inertia-matching gear ratio (N_opt = sqrt(J_L / J_m))
  - rotary-to-linear transmissions including lead screws, ball screws, toothed timing belts, and rack-and-pinion drives
  - linear positioning resolution, back-driving vs. self-locking screws, and screw vs. carriage reflected inertia
  - mechanical non-idealities including backlash hysteresis, limit-cycle hunting, two-mass torsional resonance and anti-resonance, shaft windup, and Stribeck friction
  - electrical interfacing including voltage-transfer impedance matching, op-amp buffering, sinking (NPN) vs. sourcing (PNP) industrial I/O, galvanic optocoupler isolation, flyback diode protection, and star grounding
  - embedded real-time execution, worst-case execution time, jitter, polling vs. hardware interrupts, watchdog timers, hardware E-stop interlocks, and Rate-Monotonic CPU schedulability
sources:
  - "W. Bolton, Mechatronics: Electronic Control Systems in Mechanical and Electrical Engineering (7th ed., Pearson, 2019), Ch. 1, 7, 8, 12, and 21"
  - "D.G. Alciatore & M.B. Histand, Introduction to Mechatronics and Measurement Systems (5th ed., McGraw-Hill, 2019), Ch. 1, 8, 9, and 10"
  - "S. Cetinkunt, Mechatronics with Experiments (2nd ed., Wiley, 2015), Ch. 1, 2, 7, and 9"
  - "R.H. Bishop (Ed.), Mechatronics: An Introduction (CRC Press, 2006), Ch. 1 and 5"
  - "CHED Memorandum Order No. 97, Series of 2017 (Policies, Standards and Guidelines for the BSME Program)"
status: unread
board-subject: MD
tags:
  - mechatronics
  - system-architecture
  - mechanical-interfacing
  - motion-control
  - reading-pack
semester: 4th Year - 1st Semester
needs:
  - "[[Electronics & instrumentation devices]]"
  - "[[Programming, data structures & engineering computing]]"
---

# Mechatronic architecture & interfacing

> [!abstract] Overview
> - **Section 1** defines mechatronic co-design and traces the canonical 8-stage closed-loop signal chain from physical sensor to mechanical load, showing how interface quantities (volts, counts, duty cycles, and torque) connect across domains (Worked Example 1).
> - **Section 2** matches mechanical structural resonance against nested control-loop bandwidths (current, velocity, and position) and quantifies digital sampling rate and zero-order hold phase lag (Worked Example 2).
> - **Section 3** derives reflected inertia ($J_{\text{ref}} = J_L / N^2$), reflected damping, reflected load torque, and the optimal inertia-matching gear ratio ($N_{\text{opt}} = \sqrt{J_L / J_m}$) from energy conservation and Newton-Euler mechanics (Worked Example 3).
> - **Section 4** develops rotary-to-linear mechanical transmissions (lead screws, ball screws, toothed timing belts, and rack-and-pinion drives), axis resolution, back-driving checks, and reflected linear mass (Worked Examples 4 and 5).
> - **Section 5** analyzes mechanical non-idealities that degrade closed-loop control: backlash hysteresis, limit-cycle hunting, two-mass torsional resonance and anti-resonance, shaft windup, and Stribeck stick-slip friction (Worked Example 6).
> - **Section 6** covers electrical and power interfacing: impedance loading error, op-amp buffering, logic-level and 24 V sinking/sourcing I/O, galvanic optocoupler isolation, inductive flyback suppression, and star grounding (Worked Example 7).
> - **Section 7** establishes embedded real-time timing, interrupts vs. polling, hardware safety interlocks, controller platform selection, and Rate-Monotonic CPU schedulability (Worked Example 8).
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** Standard undergraduate mechatronics and motion-control texts cited by chapter: W. Bolton, *Mechatronics: Electronic Control Systems in Mechanical and Electrical Engineering* (7th ed., Pearson, 2019), cited as *(Bolton Ch. n)*; D.G. Alciatore and M.B. Histand, *Introduction to Mechatronics and Measurement Systems* (5th ed., McGraw-Hill, 2019), cited as *(Alciatore & Histand Ch. n)*; S. Cetinkunt, *Mechatronics with Experiments* (2nd ed., Wiley, 2015), cited as *(Cetinkunt Ch. n)*; R.H. Bishop (Ed.), *Mechatronics: An Introduction* (CRC Press, 2006), cited as *(Bishop Ch. n)*; and *CHED Memorandum Order No. 97, Series of 2017* (BSME curriculum).

**How to read this pack.** Sections 1 and 2 establish the system-level loop and frequency-domain rules that set performance limits in every automated machine. Sections 3 through 5 contain the core mechanical-interfacing calculations (inertia reflection, screw and belt sizing, two-mass resonance, and backlash). Sections 6 and 7 bridge electrical isolation and real-time software timing. Component-level deep dives live in the follow-on packs [[Sensors, encoders & signal conditioning]], [[Actuators, power electronics & drives]], [[Digital logic, microcontrollers & PLCs]], and [[Robotics kinematics, dynamics & control]].

**Assumed background.** Semiconductor diodes, MOSFETs, op-amp signal conditioning, Wheatstone bridges, and industrial 4-20 mA sensors from [[Electronics & instrumentation devices]]; C data types, pointers, memory layout, and numerical computation from [[Programming, data structures & engineering computing]]; rigid-body rotational inertia and torque mechanics from [[Rotation & rigid-body dynamics]].

---

## 1. Mechatronic system architecture and the closed-loop signal chain

Stand beside a three-axis CNC vertical machining center or an automated pick-and-place packaging gantry. The steel frame, linear guideways, ball screw, and workpiece carriage are classical mechanical elements, yet the machine cannot hold a 0.01 mm cut without an optical encoder reading shaft angle, an op-amp and counter conditioning those pulses, a microcontroller or PLC computing a control law in C every millisecond, and a power MOSFET bridge switching a 48 V or 310 V DC bus into the servomotor windings. If any boundary between these parts is mismatched (a noisy sensor cable, an under-sampled analog converter, or a spongy shaft coupling), the entire axis fails to hold tolerance *(Bolton Ch. 1, pp. 3-10; Alciatore & Histand Ch. 1, pp. 2-8)*.

### 1.1 Multidisciplinary co-design vs. sequential bolt-on design

The term **mechatronics** was coined in 1969 by Tetsuro Mori of Yaskawa Electric Corporation to describe the fusion of mechanical engineering and electronics *(Bishop Ch. 1)*. Traditional machine design worked sequentially: mechanical engineers designed a complete mechanism first, electrical engineers sized motors and wiring afterward, and software engineers wrote control code last to compensate for whatever resonances or friction remained. Mechatronic design replaces that sequence with **concurrent co-design**, often organized along the **V-model** (top-down system specification and domain decomposition on the left leg; bottom-up component, subsystem, and hardware-in-the-loop integration testing on the right leg) *(Cetinkunt Ch. 1)*.

> [!info] Mechatronic system
> A **mechatronic system** is a unified engineering system in which mechanical structures, sensors, electronic signal conditioning, power drives, actuators, and embedded software are designed concurrently so that each domain simplifies and reinforces the others.
>
> For example, replacing a complex mechanical cam bank with a servo-driven axis trades fixed mechanical hardware for programmable software trajectories, while stiffening a drive shaft raises the allowable control-loop gain.
>
> *(Bolton Ch. 1; Bishop Ch. 1)*

> [!tip] Quick fact
> In a mechatronic system, mechanical stiffness and sensor resolution set the hard upper ceiling on achievable accuracy and speed. Software tuning can approach that ceiling, but it cannot overcome severe mechanical backlash, structural compliance, or an under-sampled sensor *(Cetinkunt Ch. 1, Ch. 7)*.

### 1.2 The canonical 8-stage closed-loop architecture

Almost every closed-loop mechatronic machine (from an automotive anti-lock braking module to an industrial robot joint) maps onto eight functional stages connected in a single feedback loop *(Alciatore & Histand Ch. 1; Bolton Ch. 1)*:

1. **Sensor / transducer:** converts a physical quantity (displacement $x$, angle $\theta$, force $F$, temperature $T$) into a raw electrical signal (millivolts, resistance change, or quadrature pulse train), as introduced in [[Electronics & instrumentation devices]].
2. **Signal conditioning:** amplifies, filters, level-shifts, and buffers the raw sensor output (using Wheatstone bridges, instrumentation amplifiers, and analog anti-aliasing filters) into a clean standard range such as 0-5 V, 0-10 V, or 4-20 mA.
3. **Analog-to-digital converter (ADC) or hardware counter:** samples the conditioned analog voltage at discrete period $T_s$ into an $n$-bit integer (or counts encoder edges) so the processor can store it in memory.
4. **Digital controller:** an MCU, DSP, or PLC executing firmware written in C or ladder logic (building on [[Programming, data structures & engineering computing]]) that compares the measured digital feedback $y[k]$ against the setpoint $r[k]$ to compute an error $e[k] = r[k] - y[k]$ and a control command $u[k]$.
5. **Digital-to-analog converter (DAC) or PWM generator:** translates the digital command $u[k]$ into a low-power analog control voltage or a pulse-width modulated (PWM) logic waveform of duty cycle $D \in [0, 1]$.
6. **Power drive (amplifier / switching stage):** scales the low-power command (milliwatts at 3.3 V or 5 V) into high-power electrical energy (watts to kilowatts at 24 V to 310 V DC) using MOSFET or IGBT H-bridges, variable-frequency drives (VFDs), or proportional valve drivers.
7. **Actuator:** converts electrical, pneumatic, or hydraulic power into mechanical torque $T$ or force $F$ (brushed DC, BLDC, stepper, AC servo, solenoid, or fluid-power cylinder).
8. **Mechanical transmission and load (mechanism):** transforms actuator motion into useful workpiece motion through gearheads, couplings, lead or ball screws, timing belts, or linkages. The resulting physical output feeds directly back into Stage 1.

![[mechatronic-arch-01-system-loop.webp|480]]
*Canonical 8-stage mechatronic closed-loop architecture showing the digital computation, power actuation, and low-power sensing domains. Drawn from Bolton Ch. 1 and Alciatore & Histand Ch. 1.*

### 1.3 Open-loop vs. closed-loop control and interface bookkeeping

An **open-loop mechatronic system** omits Stages 1 through 3 (the feedback path): the controller sends a predetermined command sequence (for instance, 400 step pulses to a stepper motor) and assumes the mechanism reaches the target. Open-loop systems are cheaper and cannot become feedback-unstable, but they cannot detect or reject external disturbances such as a sudden cutting load or a jammed carriage *(Bolton Ch. 1)*. A **closed-loop system** measures the actual output and corrects errors continuously, at the cost of sensor hardware, interface complexity, and stability constraints. Many precision axes combine both: **feedforward** commands supply the expected torque for a planned acceleration immediately, while **feedback** trims residual friction and disturbance errors *(Cetinkunt Ch. 7)*.

Successful integration depends on **interface bookkeeping**: verifying that the physical units, voltage ranges, resolution, and update rates match at every arrow in the block diagram. For an $n$-bit unipolar ADC with reference voltage $V_{\text{ref}}$, the voltage step per least significant bit (LSB) is:

$$\Delta V_{\text{ADC}} = \frac{V_{\text{ref}}}{2^n}$$

For a power drive modulated by PWM at duty cycle $D = t_{\text{on}} / T_{\text{PWM}}$ on a DC bus voltage $V_{\text{supply}}$ (switching fast enough that motor inductance smooths the current), the effective average voltage applied to the actuator is:

$$V_{\text{avg}} = D \, V_{\text{supply}}$$

> [!tip] Quick fact
> An $n$-bit ADC divides its full-scale voltage range $V_{\text{ref}}$ into $2^n$ discrete levels: a 10-bit ADC has $1024$ levels, a 12-bit ADC has $4096$ levels, and a 16-bit ADC has $65{,}536$ levels. The maximum quantization error for a mid-tread quantizer is $\pm \frac{1}{2}\,\text{LSB} = \pm V_{\text{ref}} / 2^{n+1}$ *(Alciatore & Histand Ch. 8)*.

> [!example] Worked Example 1. End-to-End Interface Scaling on a Linear Positioning Stage
> A motorized linear stage with a $100\text{ mm}$ stroke uses a linear potentiometer that outputs $0\text{ V}$ at $x = 0\text{ mm}$ and $2.5\text{ V}$ at $x = 100\text{ mm}$. A non-inverting op-amp stage ($R_1 = 10\text{ k}\Omega$, $R_f = 10\text{ k}\Omega$) scales the signal into a 12-bit unipolar ADC with $V_{\text{ref}} = 5.0\text{ V}$. The controller drives a $24\text{ V}$ DC motor through an H-bridge at a PWM duty cycle of $D = 62.5\%$. Determine: (a) the ADC voltage resolution and equivalent linear position resolution; (b) the stage position and raw sensor voltage when the ADC reads count $1536$; and (c) the average motor voltage applied by the H-bridge. *(Adapted from Alciatore & Histand Ch. 8; Bolton Ch. 1)*
>
> **Basis.** Ideal non-inverting op-amp gain $G = 1 + R_f / R_1$ from [[Electronics & instrumentation devices]]; linear potentiometer with zero loading error; ideal unipolar 12-bit ADC ($2^{12} = 4096$ levels); continuous-conduction PWM.
>
> **Step 1. Verify full-scale conditioning gain.**
> $$G = 1 + \frac{R_f}{R_1} = 1 + \frac{10\text{ k}\Omega}{10\text{ k}\Omega} = 2.0$$
> $$V_{\text{ADC,fs}} = G \, V_{\text{sens,max}} = (2.0)(2.5\text{ V}) = 5.0\text{ V}$$
> The conditioned signal matches the $5.0\text{ V}$ ADC full scale exactly without clipping.
>
> **Step 2. Compute ADC voltage resolution and linear position resolution.**
> $$\Delta V_{\text{ADC}} = \frac{V_{\text{ref}}}{2^n} = \frac{5.0\text{ V}}{2^{12}} = \frac{5.0\text{ V}}{4096} = 0.0012207\text{ V} = 1.221\text{ mV/LSB}$$
> $$\Delta x_{\text{ADC}} = \frac{x_{\max}}{2^n} = \frac{100\text{ mm}}{4096} = 0.02441\text{ mm/LSB} = 24.41\ \mu\text{m/LSB}$$
>
> **Step 3. Decode ADC count 1536 back to voltage and position.**
> $$V_{\text{ADC}} = 1536 \times 0.0012207\text{ V} = 1.875\text{ V}$$
> $$V_{\text{sens}} = \frac{V_{\text{ADC}}}{G} = \frac{1.875\text{ V}}{2.0} = 0.9375\text{ V}$$
> $$x = \frac{1536}{4096} \times 100\text{ mm} = 37.50\text{ mm}$$
>
> **Step 4. Compute average PWM voltage at the motor terminals.**
> $$V_{\text{avg}} = D \, V_{\text{supply}} = (0.625)(24\text{ V}) = 15.0\text{ V}$$
>
> > [!success] Answer
> > (a) $\Delta V_{\text{ADC}} = 1.221\text{ mV/LSB}$ and $\Delta x_{\text{ADC}} = 24.41\ \mu\text{m/LSB}$; (b) $x = 37.50\text{ mm}$ ($V_{\text{sens}} = 0.9375\text{ V}$); (c) $V_{\text{avg}} = 15.0\text{ V}$.

---

## 2. Mechanical stiffness and control loop bandwidth

Suppose an engineer bolts a heavy steel turntable onto a servomotor using an inexpensive, soft elastomer spider coupling and then cranks up the proportional gain in the servo drive to make the axis respond faster. Instead of settling cleanly, the turntable buzzes and breaks into violent oscillation. No amount of C code debugging fixes it, because the closed-loop controller is trying to command motion faster than the compliant mechanical shaft can transmit torque without twisting like a torsion spring *(Cetinkunt Ch. 7; Bolton Ch. 12)*.

### 2.1 Mechanical natural frequency as the speed ceiling

Every physical drive train has finite stiffness and inertia. A linear carriage of equivalent mass $m_{\text{eq}}$ driven through a mechanism of axial stiffness $k_{\text{eq}}$ (screw, nut, and thrust bearings in series) has an undamped natural frequency:

$$\omega_n = \sqrt{\frac{k_{\text{eq}}}{m_{\text{eq}}}} \quad (\text{rad/s}), \qquad f_n = \frac{\omega_n}{2\pi} \quad (\text{Hz})$$

Likewise, a rotating load of equivalent polar mass moment of inertia $J_{\text{eq}}$ coupled through a shaft or gearbox of torsional stiffness $K_t$ ($\text{N}\cdot\text{m/rad}$) has a torsional natural frequency:

$$\omega_n = \sqrt{\frac{K_t}{J_{\text{eq}}}} \quad (\text{rad/s}), \qquad f_n = \frac{1}{2\pi}\sqrt{\frac{K_t}{J_{\text{eq}}}} \quad (\text{Hz})$$

When a controller pushes torque at frequencies near $f_n$, the mechanical compliance introduces a sharp $180^\circ$ phase lag between motor angle and load angle. That phase lag turns negative feedback into positive feedback and destabilizes the loop *(Cetinkunt Ch. 7)*. In industrial servo practice, the **closed-loop position bandwidth** $f_{\text{bw}}$ (the frequency up to which the axis tracks sinusoidal commands within $-3\text{ dB}$) must stay well below the lowest mechanical structural resonance:

$$f_{\text{bw}} \le \frac{f_n}{3} \text{ to } \frac{f_n}{5}$$

Using $f_{\text{bw}} \le f_n / 5$ is the conservative design rule unless active notch filters are tuned to suppress the resonance peak *(Cetinkunt Ch. 7)*.

### 2.2 Cascaded loop hierarchy and digital sampling rate

Industrial motion drives rarely use a single feedback loop. Instead, they nest three cascaded loops from innermost (fastest) to outermost (slowest), with each inner loop running $3\times$ to $10\times$ faster than the loop outside it so the inner loop looks nearly instantaneous to the outer loop *(Cetinkunt Ch. 7; Bishop Ch. 5)*:

1. **PWM switching stage ($f_{\text{PWM}} \approx 10\text{ to }20\text{ kHz}$):** above human hearing or high enough to keep motor current ripple small.
2. **Inner current / torque loop ($f_I \approx 0.5\text{ to }2\text{ kHz}$):** regulates armature current $i(t)$ (hence torque $T = K_t i$) against back-EMF and winding inductance.
3. **Middle velocity loop ($f_v \approx 50\text{ to }200\text{ Hz}$):** rejects friction and load-torque disturbances.
4. **Outer position loop ($f_p \approx 5\text{ to }40\text{ Hz}$):** tracks the commanded trajectory while staying safely below mechanical structural resonance $f_n$.

On the digital side, the Shannon-Nyquist sampling theorem (covered in detail in [[Sensors, encoders & signal conditioning]]) sets the absolute mathematical floor for signal reconstruction at $f_s > 2 f_{\max}$. However, a closed-loop digital controller cannot operate anywhere near $2 f_{\text{bw}}$. Holding each computed output constant over one sample period $T_s = 1/f_s$ via a **zero-order hold (ZOH)** introduces an effective transport delay of $T_s / 2$, which adds a frequency-dependent phase lag at the crossover frequency $\omega_{\text{bw}} = 2\pi f_{\text{bw}}$ *(Alciatore & Histand Ch. 8; Cetinkunt Ch. 7)*:

$$\Delta\phi_{\text{ZOH}} = -\frac{1}{2}\,\omega_{\text{bw}}\,T_s \quad (\text{rad}) = -180^\circ \left(\frac{f_{\text{bw}}}{f_s}\right)$$

At $f_s = 10 f_{\text{bw}}$, the ZOH alone consumes $18^\circ$ of phase margin; at $f_s = 20 f_{\text{bw}}$, it consumes $9^\circ$. Consequently, practical digital control loops sample at:

$$f_s \ge 10\,f_{\text{bw}} \text{ to } 20\,f_{\text{bw}}$$

> [!tip] Quick fact
> Sampling at $2 f_{\text{bw}}$ satisfies Nyquist for pure signal logging, but it destroys closed-loop control stability because a zero-order hold adds $90^\circ$ of phase lag at the Nyquist frequency. Real-time control loops require $f_s \ge 10 f_{\text{bw}}$ to $20 f_{\text{bw}}$ *(Cetinkunt Ch. 7; Alciatore & Histand Ch. 8)*.

![[mechatronic-arch-02-bandwidth-hierarchy.webp|480]]
*Top: nested frequency separation across position, velocity, structural resonance, current, and PWM bands. Bottom: zero-order hold phase lag as a function of sampling ratio $f_s / f_{\text{bw}}$. Drawn from Cetinkunt Ch. 7.*

> [!example] Worked Example 2. Torsional Resonance, Control Bandwidth, and ZOH Phase Lag
> A servo axis has an equivalent rotational inertia $J_{\text{eq}} = 0.0025\text{ kg}\cdot\text{m}^2$ and an overall drive-train torsional stiffness $K_t = 400\text{ N}\cdot\text{m/rad}$. Determine: (a) the undamped torsional natural frequency $f_n$; (b) the conservative maximum position-loop bandwidth $f_{\text{bw,max}}$ using the $f_n / 5$ rule; (c) the recommended digital sampling rate range ($10\times$ to $20\times$); and (d) the ZOH phase lag at $f_{\text{bw,max}}$ if the controller runs at $f_s = 250\text{ Hz}$ versus $f_s = 100\text{ Hz}$. *(Adapted from Cetinkunt Ch. 7)*
>
> **Basis.** Single-mode lumped torsional stiffness; conservative bandwidth margin $f_{\text{bw,max}} = f_n / 5$; ZOH phase approximation $\Delta\phi_{\text{ZOH}} = -180^\circ (f_{\text{bw}} / f_s)$.
>
> **Step 1. Compute torsional natural frequency.**
> $$\omega_n = \sqrt{\frac{K_t}{J_{\text{eq}}}} = \sqrt{\frac{400\text{ N}\cdot\text{m/rad}}{0.0025\text{ kg}\cdot\text{m}^2}} = \sqrt{160{,}000}\text{ rad/s} = 400.0\text{ rad/s}$$
> $$f_n = \frac{\omega_n}{2\pi} = \frac{400.0\text{ rad/s}}{2\pi} = 63.66\text{ Hz}$$
>
> **Step 2. Determine conservative maximum position-loop bandwidth.**
> $$f_{\text{bw,max}} = \frac{f_n}{5} = \frac{63.66\text{ Hz}}{5} = 12.73\text{ Hz}$$
>
> **Step 3. Determine recommended control sampling frequency range.**
> $$f_{s,\min} = 10\,f_{\text{bw,max}} = (10)(12.73\text{ Hz}) = 127.3\text{ Hz}$$
> $$f_{s,\text{rec}} = 20\,f_{\text{bw,max}} = (20)(12.73\text{ Hz}) = 254.7\text{ Hz}$$
>
> **Step 4. Compare ZOH phase lag at $250\text{ Hz}$ and $100\text{ Hz}$.**
> $$\Delta\phi_{\text{ZOH}}(250\text{ Hz}) = -180^\circ \left(\frac{12.73\text{ Hz}}{250\text{ Hz}}\right) = -9.17^\circ$$
> $$\Delta\phi_{\text{ZOH}}(100\text{ Hz}) = -180^\circ \left(\frac{12.73\text{ Hz}}{100\text{ Hz}}\right) = -22.92^\circ$$
> Running at $250\text{ Hz}$ ($T_s = 4\text{ ms}$) keeps ZOH phase loss under $10^\circ$, whereas dropping to $100\text{ Hz}$ ($T_s = 10\text{ ms}$) sacrifices nearly $23^\circ$ of phase margin.
>
> > [!success] Answer
> > (a) $f_n = 63.66\text{ Hz}$; (b) $f_{\text{bw,max}} = 12.73\text{ Hz}$; (c) $127.3\text{ Hz}$ to $254.7\text{ Hz}$; (d) $-9.17^\circ$ at $250\text{ Hz}$ vs. $-22.92^\circ$ at $100\text{ Hz}$.

---

## 3. Reflected inertia and inertia matching

Electric motors naturally produce modest torque at high rotational speeds (1500 to 6000 rpm), whereas industrial loads such as indexing tables, conveyor drums, and robot joints need high torque at low speeds (10 to 300 rpm). A speed-reducing gearbox sits between the motor shaft and the load shaft to bridge that gap. Before sizing a motor or tuning its servo drive, the engineer must translate every inertia, damper, spring, and external torque on the load side back to the motor shaft so the entire drive train reduces to one equivalent equation of motion *(Cetinkunt Ch. 2; Bolton Ch. 7)*.

### 3.1 Deriving reflected parameters from energy conservation

Define the **speed reduction ratio** $N$ as the ratio of motor speed to load speed:

$$N = \frac{\omega_m}{\omega_L} = \frac{\theta_m}{\theta_L} = \frac{\alpha_m}{\alpha_L} = \frac{z_2}{z_1} > 1 \quad \text{(for speed reduction)}$$

where $z_1$ is the driving pinion tooth count and $z_2$ is the driven gear tooth count. To find the **reflected load inertia** $J_{\text{ref}}$ felt at the motor shaft, equate the kinetic energy stored in the rotating load to the kinetic energy of an equivalent inertia spinning at motor speed $\omega_m$:

$$\frac{1}{2} J_{\text{ref}} \omega_m^2 = \frac{1}{2} J_L \omega_L^2 = \frac{1}{2} J_L \left(\frac{\omega_m}{N}\right)^2 \implies J_{\text{ref}} = \frac{J_L}{N^2}$$

The same energy-equivalence argument applies to viscous damping (power dissipated $b_{\text{ref}}\omega_m^2 = b_L\omega_L^2$) and torsional stiffness (elastic strain energy $\frac{1}{2}K_{\text{ref}}\theta_m^2 = \frac{1}{2}K_L\theta_L^2$), giving the exact $1/N^2$ scaling law for all passive impedance elements *(Cetinkunt Ch. 2)*:

$$J_{\text{ref}} = \frac{J_L}{N^2}, \qquad b_{\text{ref}} = \frac{b_L}{N^2}, \qquad K_{\text{ref}} = \frac{K_L}{N^2}$$

For steady torque transmission across a gearbox of mechanical efficiency $\eta \in (0, 1]$, power balance requires $\eta\,T_{\text{ref}}\,\omega_m = T_L\,\omega_L$, so an external load torque $T_L$ reflects to the motor shaft inversely with the first power of $N$:

$$T_{\text{ref}} = \frac{T_L}{\eta N}$$

Combining motor rotor inertia $J_m$, gearbox inertia referred to the motor shaft $J_g$, motor damping $b_m$, and all reflected load terms yields the motor-shaft equation of motion:

$$T_m = \left(J_m + J_g + \frac{J_L}{N^2}\right)\alpha_m + \left(b_m + \frac{b_L}{N^2}\right)\omega_m + \frac{T_L}{\eta N}$$

> [!info] Reflected inertia
> **Reflected inertia** ($J_{\text{ref}}$) is the effective mass moment of inertia that a downstream load presents at the motor shaft after passing through a speed transmission of ratio $N$.
>
> Because kinetic energy scales with the square of angular velocity, a $10:1$ speed reducer cuts the load's apparent inertia at the motor shaft by a factor of $10^2 = 100$.
>
> Formula: $J_{\text{ref}} = J_L / N^2$
>
> Units: $\text{kg}\cdot\text{m}^2$
>
> *(Cetinkunt Ch. 2; Bolton Ch. 7)*

### 3.2 Optimal inertia-matching gear ratio

If a designer picks $N$ too small, the motor cannot muster enough torque to accelerate the heavy load. If a designer picks $N$ too large, the load barely contributes to $J_{\text{tot}}$, yet the motor must spin at an extreme angular acceleration $\alpha_m = N \alpha_L$ just to move the load slowly. Most of the motor's torque then goes into accelerating its own rotor $J_m$. Between those two extremes lies a unique gear ratio that maximizes load acceleration $\alpha_L$ for a given motor torque $T_m$ *(Cetinkunt Ch. 2; Alciatore & Histand Ch. 10)*.

Neglecting friction and external load torque ($T_L = 0$, $J_g \approx 0$, $\eta = 1$) to isolate pure inertial acceleration:

$$T_m = \left(J_m + \frac{J_L}{N^2}\right)(N \alpha_L) = \left(N J_m + \frac{J_L}{N}\right)\alpha_L \implies \alpha_L(N) = \frac{T_m}{N J_m + J_L / N}$$

Differentiating the denominator with respect to $N$ and setting it to zero:

$$\frac{d}{dN}\left(N J_m + \frac{J_L}{N}\right) = J_m - \frac{J_L}{N^2} = 0 \implies N_{\text{opt}} = \sqrt{\frac{J_L}{J_m}}$$

At $N = N_{\text{opt}}$, the reflected load inertia equals the motor rotor inertia ($J_{\text{ref}} = J_m$, a $1:1$ **inertia match**), and exactly half of the motor's torque accelerates the rotor while the other half accelerates the load. Because the curve $\alpha_L / \alpha_{L,\max} = \frac{2(N/N_{\text{opt}})}{1 + (N/N_{\text{opt}})^2}$ has a broad peak, any ratio within $0.5\,N_{\text{opt}} \le N \le 2\,N_{\text{opt}}$ still delivers at least $80\%$ of the theoretical maximum acceleration. In servo sizing practice, engineers monitor the **inertia mismatch ratio** $R_J = J_{\text{ref}} / J_m$: high-dynamic precision axes target $R_J \le 3:1$ to $5:1$, while general industrial drives remain tunable up to roughly $10:1$ *(Cetinkunt Ch. 2)*.

> [!tip] Quick fact
> For pure inertial acceleration, maximum load acceleration occurs at $N_{\text{opt}} = \sqrt{J_L / J_m}$, where $J_{\text{ref}} = J_m$ ($1:1$ inertia match). When a large constant external torque $T_L$ is also present, the optimal ratio increases above $\sqrt{J_L / J_m}$ to provide extra mechanical advantage *(Cetinkunt Ch. 2)*.

![[mechatronic-arch-03-inertia-matching.webp|480]]
*Left: gearbox reflection of inertia, damping, and load torque to the motor shaft. Right: normalized load acceleration versus gear ratio showing the 1:1 inertia-matching peak at $N = N_{\text{opt}}$. Drawn from Cetinkunt Ch. 2.*

> [!example] Worked Example 3. Gearbox Inertia Matching and Peak Motor Torque
> A rotary indexing table has a load inertia $J_L = 0.080\text{ kg}\cdot\text{m}^2$ and experiences a constant process drag torque $T_L = 18\text{ N}\cdot\text{m}$. It is driven by a servomotor ($J_m = 0.0005\text{ kg}\cdot\text{m}^2$) through a $10:1$ planetary gearhead with efficiency $\eta = 90\%$ and input-referred gearbox inertia $J_g = 0.0001\text{ kg}\cdot\text{m}^2$. The table must accelerate at $\alpha_L = 12\text{ rad/s}^2$. Determine: (a) the reflected load inertia and total motor-shaft inertia; (b) the inertia mismatch ratio $J_{\text{ref}} / J_m$ and the theoretical pure-inertia optimal gear ratio $N_{\text{opt}}$; and (c) the required peak motor torque $T_m$. *(Adapted from Cetinkunt Ch. 2)*
>
> **Basis.** Rigid shafts; viscous damping neglected ($b_m = b_L = 0$); gearbox efficiency $\eta = 0.90$ applied to transmitted load torque $T_L$.
>
> **Step 1. Compute reflected load inertia and total inertia at the motor shaft.**
> $$J_{\text{ref}} = \frac{J_L}{N^2} = \frac{0.080\text{ kg}\cdot\text{m}^2}{(10)^2} = 0.00080\text{ kg}\cdot\text{m}^2$$
> $$J_{\text{tot}} = J_m + J_g + J_{\text{ref}} = 0.00050 + 0.00010 + 0.00080 = 0.00140\text{ kg}\cdot\text{m}^2$$
>
> **Step 2. Check inertia mismatch ratio and optimal gear ratio.**
> $$R_J = \frac{J_{\text{ref}}}{J_m} = \frac{0.00080\text{ kg}\cdot\text{m}^2}{0.00050\text{ kg}\cdot\text{m}^2} = 1.60 : 1$$
> $$N_{\text{opt}} = \sqrt{\frac{J_L}{J_m}} = \sqrt{\frac{0.080}{0.00050}} = \sqrt{160} = 12.65$$
> A $1.60:1$ mismatch ratio sits well inside the tight high-response servo window ($\le 3:1$), and $N = 10$ is close to $N_{\text{opt}} = 12.65$.
>
> **Step 3. Compute motor angular acceleration and peak motor torque.**
> $$\alpha_m = N\,\alpha_L = (10)(12\text{ rad/s}^2) = 120.0\text{ rad/s}^2$$
> $$T_{\text{accel}} = J_{\text{tot}}\,\alpha_m = (0.00140\text{ kg}\cdot\text{m}^2)(120.0\text{ rad/s}^2) = 0.1680\text{ N}\cdot\text{m}$$
> $$T_{\text{load,ref}} = \frac{T_L}{\eta N} = \frac{18\text{ N}\cdot\text{m}}{(0.90)(10)} = 2.000\text{ N}\cdot\text{m}$$
> $$T_m = T_{\text{accel}} + T_{\text{load,ref}} = 0.1680 + 2.000 = 2.168\text{ N}\cdot\text{m}$$
>
> > [!success] Answer
> > (a) $J_{\text{ref}} = 0.00080\text{ kg}\cdot\text{m}^2$, $J_{\text{tot}} = 0.00140\text{ kg}\cdot\text{m}^2$; (b) mismatch ratio $= 1.60:1$, $N_{\text{opt}} = 12.65$; (c) $T_m = 2.17\text{ N}\cdot\text{m}$.

---

## 4. Rotary-to-linear mechanical transmissions

Most electric motors spin, yet most automated machines move tools, print heads, or parts along straight lines. Open a desktop 3D printer, a CNC milling center, and a 6-meter warehouse gantry side by side and you will find three distinct rotary-to-linear mechanisms: a toothed timing belt on the fast, lightweight printer; a hardened ball screw on the stiff, high-thrust mill; and a rack-and-pinion drive on the long-stroke gantry *(Bolton Ch. 7; Cetinkunt Ch. 2)*. Each mechanism trades thrust capacity, stiffness, speed, stroke length, and reflected inertia in a predictable way.

### 4.1 Lead screws and ball screws

A **power screw (lead screw)** uses sliding contact between a threaded steel shaft (typically Acme or trapezoidal ISO metric thread) and a bronze or polymer nut. A **ball screw** replaces sliding threads with recirculating hardened steel balls rolling in ground helical grooves between shaft and nut *(Bolton Ch. 7)*.

Two geometric parameters govern every screw drive: **pitch** $p$ (axial distance between adjacent thread crests) and **lead** $l$ (axial distance the nut advances in one complete revolution of the screw). For a single-start screw, $l = p$; for an $n_{\text{starts}}$-start screw, $l = n_{\text{starts}}\,p$. Because linear velocity is $v = \frac{l}{2\pi}\omega_m$, equating translational kinetic energy $\frac{1}{2}m v^2$ to rotational energy $\frac{1}{2}J_{\text{ref,lin}}\omega_m^2$ yields the **reflected inertia of a translating mass $m$ through a screw**:

$$J_{\text{ref,lin}} = m\left(\frac{l}{2\pi}\right)^2$$

If a gearbox of ratio $N$ sits between the motor and the screw, divide by $N^2$ as in Section 3. To generate an axial thrust force $F_a$ (covering gravity, external cutting force, guideway friction, and linear acceleration $m a$) through a screw of efficiency $\eta_s$, the required screw torque is:

$$T_{\text{screw}} = \frac{F_a\,l}{2\pi\,\eta_s}$$

> [!warning] Do not double-count linear acceleration torque
> In a screw drive, you can account for accelerating the translating mass $m$ either by including $m a$ inside $F_a$ (giving $T_{\text{lin,accel}} = \frac{m a\,l}{2\pi\eta_s} = \frac{J_{\text{ref,lin}}}{\eta_s}\alpha_s$) OR by adding $J_{\text{ref,lin}}\alpha_s$ to the rotational inertia term. Including both counts the carriage inertia twice. Notice also that putting $m a$ inside $F_a$ properly accounts for screw friction $\eta_s$ during acceleration, whereas the screw shaft's own rotary inertia $J_s$ and the motor rotor inertia $J_m$ accelerate directly without dividing by $\eta_s$ *(Cetinkunt Ch. 2)*.

**Self-locking vs. back-driving.** A screw is **self-locking** when its lead angle $\lambda = \arctan\left(\frac{l}{\pi d_m}\right)$ is smaller than the thread friction angle $\phi_f = \arctan(\mu)$, which corresponds to efficiency $\eta_s < 50\%$ *(Bolton Ch. 7)*. Sliding lead screws ($\eta_s \approx 20\%\text{ to }45\%$) are usually self-locking: when power fails on a vertical axis, the load stays put. Ball screws ($\eta_s \approx 85\%\text{ to }95\%$) have rolling friction coefficients near $\mu \approx 0.003\text{ to }0.005$ and **always back-drive**. A vertical ball-screw axis must include a spring-applied, power-off **fail-safe holding brake** sized above the static back-driving torque:

$$T_{\text{back}} = \frac{F_{\text{gravity}}\,l\,\eta_{\text{back}}}{2\pi}$$

On long, high-speed screws, two mechanical limits cap performance: **critical whirling speed** (proportional to screw root diameter $d_r$ divided by unsupported length squared, $d_r / L^2$) and **Euler column buckling** under compressive axial thrust.

### 4.2 Toothed timing belts and rack-and-pinion drives

A **toothed timing belt (synchronous belt)** wraps around a driving pulley of pitch radius $r_p$ (with $z_p$ teeth and belt tooth pitch $p_b$, so circumference $C = 2\pi r_p = z_p p_b$) and an idler pulley to translate a carriage clamped to the belt. Unlike flat or V-belts, toothed belts do not slip continuously, though the reinforced belt span stretches elastically under load. A **rack-and-pinion drive** meshes a rotating pinion of pitch radius $r_p$ directly against a linear toothed rack; because racks can be bolted end-to-end, stroke length is virtually unlimited *(Bolton Ch. 7; Cetinkunt Ch. 2)*.

For both belt drives and rack-and-pinion drives, linear speed is $v = r_p \omega_p = (r_p / N)\omega_m$. Equating kinetic energy gives the reflected linear mass inertia at the motor shaft:

$$J_{\text{ref,lin}} = \frac{m\,r_p^2}{N^2}$$

The required motor torque for a net linear driving force $F_a$ (for a belt, $F_a = F_1 - F_2$, the tight-side minus slack-side tension difference) is:

$$T_m = \frac{F_a\,r_p}{\eta N}$$

### 4.3 Axis positioning resolution and mechanism comparison

The **linear positioning resolution** $\Delta x$ is the smallest linear step the drive can command (for a stepper motor with $N_{\text{steps}}$ steps per motor revolution) or resolve (for a servo with an encoder producing $N_{\text{counts}}$ counts per motor revolution):

$$\Delta x_{\text{screw}} = \frac{l}{N \cdot N_{\text{steps}}}, \qquad \Delta x_{\text{belt / rack}} = \frac{2\pi r_p}{N \cdot N_{\text{steps}}} = \frac{z_p p_b}{N \cdot N_{\text{steps}}}$$

![[mechatronic-arch-04-rotary-linear-drives.webp|480]]
*Kinematic schematics and governing reflection and resolution formulas for lead/ball screws, toothed timing belts, and rack-and-pinion drives. Drawn from Bolton Ch. 7 and Cetinkunt Ch. 2.*

| Mechanism | Efficiency $\eta$ | Typical backlash | Max speed | Max stroke | Self-locking? | Typical mechatronic role |
|---|---|---|---|---|---|---|
| Lead screw (Acme) | $20\%\text{ to }45\%$ | Moderate (adjustable) | Low | Short-medium | Usually yes | Vertical lifts, light adjusters, lab stages |
| Ball screw | $85\%\text{ to }95\%$ | Very low (preloaded) | Medium-high | Up to $\sim 3\text{ m}$ | No (needs brake) | CNC mills, precision grinders, presses |
| Toothed timing belt | $90\%\text{ to }98\%$ | Low-moderate | Very high | Long ($5\text{ m}+$) | No | 3D printers, pick-and-place gantries |
| Rack and pinion | $85\%\text{ to }95\%$ | Low (helical/dual) | High | Unlimited | No | Laser cutters, plasma tables, gantry robots |
| Direct linear motor | N/A (direct) | Zero | Extreme | Unlimited | No | Semiconductor wafer stages, high-speed pickers |

> [!tip] Quick fact
> On a fine-lead ball screw ($l = 5\text{ mm}$), the factor $(l/2\pi)^2 \approx 6.33 \times 10^{-7}\text{ m}^2$ shrinks the reflected inertia of a $40\text{ kg}$ carriage to only $2.53 \times 10^{-5}\text{ kg}\cdot\text{m}^2$. As a result, the rotational inertia of the motor rotor and steel screw shaft often dominates the acceleration torque far more than the heavy payload mass *(Cetinkunt Ch. 2)*.

> [!example] Worked Example 4. Vertical Ball-Screw Axis Sizing and Back-Driving Check
> A direct-coupled ($N = 1$) vertical CNC Z-axis uses a ball screw with lead $l = 5\text{ mm}$, efficiency $\eta_s = 90\%$, and screw shaft inertia $J_s = 0.00012\text{ kg}\cdot\text{m}^2$. The motor has rotor inertia $J_m = 0.00025\text{ kg}\cdot\text{m}^2$ and is a $1.8^\circ$ stepper ($200\text{ full steps/rev}$) operated in half-step mode ($400\text{ half-steps/rev}$). The moving head has mass $m = 40\text{ kg}$, accelerates upward at $a = 2.0\text{ m/s}^2$, and works against a downward process force $F_{\text{ext}} = 150\text{ N}$. Determine: (a) linear resolution per half-step; (b) reflected inertia of the $40\text{ kg}$ head compared with $J_m + J_s$; (c) peak motor torque for upward acceleration; and (d) the minimum static brake torque to prevent back-driving on power loss (assuming $\eta_{\text{back}} = 0.90$). *(Adapted from Cetinkunt Ch. 2; Bolton Ch. 7)*
>
> **Basis.** $g = 9.81\text{ m/s}^2$; guideway friction neglected; linear acceleration force $m a$ routed through screw efficiency $\eta_s$ to avoid double-counting.
>
> **Step 1. Compute linear resolution per half-step.**
> $$\Delta x = \frac{l}{N_{\text{steps}}} = \frac{5\text{ mm}}{400\text{ half-steps}} = 0.0125\text{ mm} = 12.5\ \mu\text{m/half-step}$$
>
> **Step 2. Compute reflected linear inertia and angular acceleration.**
> $$J_{\text{ref,lin}} = m\left(\frac{l}{2\pi}\right)^2 = (40\text{ kg})\left(\frac{0.005\text{ m}}{2\pi}\right)^2 = 2.533 \times 10^{-5}\text{ kg}\cdot\text{m}^2$$
> Compare this with the rotary inertias $J_m + J_s = 0.00025 + 0.00012 = 3.70 \times 10^{-4}\text{ kg}\cdot\text{m}^2$: the screw and rotor inertia is nearly $15\times$ larger than the reflected mass of the $40\text{ kg}$ head.
> $$\alpha_m = \frac{2\pi}{l}\,a = \frac{2\pi}{0.005\text{ m}}(2.0\text{ m/s}^2) = 2513.3\text{ rad/s}^2$$
>
> **Step 3. Compute peak upward motor torque.**
> $$F_{\text{static}} = m g + F_{\text{ext}} = (40\text{ kg})(9.81\text{ m/s}^2) + 150\text{ N} = 392.4 + 150 = 542.4\text{ N}$$
> $$T_{\text{static}} = \frac{F_{\text{static}}\,l}{2\pi\,\eta_s} = \frac{(542.4\text{ N})(0.005\text{ m})}{2\pi(0.90)} = 0.4796\text{ N}\cdot\text{m}$$
> $$T_{\text{lin,accel}} = \frac{(m a)\,l}{2\pi\,\eta_s} = \frac{(40\text{ kg})(2.0\text{ m/s}^2)(0.005\text{ m})}{2\pi(0.90)} = 0.0707\text{ N}\cdot\text{m}$$
> $$T_{\text{rot,accel}} = (J_m + J_s)\,\alpha_m = (0.00037\text{ kg}\cdot\text{m}^2)(2513.3\text{ rad/s}^2) = 0.9299\text{ N}\cdot\text{m}$$
> $$T_{m,\text{peak}} = 0.4796 + 0.0707 + 0.9299 = 1.480\text{ N}\cdot\text{m}$$
>
> **Step 4. Compute static back-driving torque for brake sizing.**
> $$T_{\text{back}} = \frac{(m g)\,l\,\eta_{\text{back}}}{2\pi} = \frac{(392.4\text{ N})(0.005\text{ m})(0.90)}{2\pi} = 0.2810\text{ N}\cdot\text{m}$$
> A fail-safe brake must hold at least $0.281\text{ N}\cdot\text{m}$ (typically sized with a $2\times$ safety factor, $\ge 0.6\text{ N}\cdot\text{m}$).
>
> > [!success] Answer
> > (a) $\Delta x = 12.5\ \mu\text{m/half-step}$; (b) $J_{\text{ref,lin}} = 2.53 \times 10^{-5}\text{ kg}\cdot\text{m}^2$ vs. $J_m + J_s = 3.70 \times 10^{-4}\text{ kg}\cdot\text{m}^2$; (c) $T_{m,\text{peak}} = 1.48\text{ N}\cdot\text{m}$; (d) $T_{\text{back}} = 0.281\text{ N}\cdot\text{m}$.

> [!example] Worked Example 5. Toothed Timing-Belt Gantry Axis Sizing
> A horizontal packaging gantry drives a $12\text{ kg}$ carriage using a toothed timing belt on a 24-tooth pulley ($p_b = 5\text{ mm}$ tooth pitch) coupled through a $5:1$ gearbox ($\eta = 92\%$). The motor shaft carries a $500\text{ PPR}$ quadrature encoder ($2000\text{ counts/rev}$). Linear guide friction is $F_f = 25\text{ N}$, peak acceleration is $a = 4.0\text{ m/s}^2$, and cruise speed is $v = 1.2\text{ m/s}$. Determine: (a) pulley pitch radius and linear resolution per encoder count; (b) reflected carriage inertia at the motor shaft; (c) required motor speed at cruise in rpm; and (d) motor torque required to overcome friction and accelerate the carriage (neglecting pulley and motor rotor inertia). *(Adapted from Cetinkunt Ch. 2)*
>
> **Basis.** Ideal inextensible belt; quadrature $4\times$ decoding gives $2000\text{ counts/rev}$ on the motor shaft.
>
> **Step 1. Compute pulley pitch circumference, pitch radius, and linear resolution.**
> $$C = z_p\,p_b = (24)(5\text{ mm}) = 120.0\text{ mm} = 0.120\text{ m}$$
> $$r_p = \frac{C}{2\pi} = \frac{0.120\text{ m}}{2\pi} = 0.01910\text{ m} = 19.10\text{ mm}$$
> $$\Delta x = \frac{C}{N \cdot N_{\text{counts}}} = \frac{120.0\text{ mm}}{(5)(2000)} = 0.0120\text{ mm} = 12.0\ \mu\text{m/count}$$
>
> **Step 2. Compute reflected carriage inertia at the pulley and at the motor shaft.**
> $$J_{\text{pulley}} = m\,r_p^2 = (12\text{ kg})(0.019099\text{ m})^2 = 4.377 \times 10^{-3}\text{ kg}\cdot\text{m}^2$$
> $$J_{\text{ref,motor}} = \frac{J_{\text{pulley}}}{N^2} = \frac{4.377 \times 10^{-3}\text{ kg}\cdot\text{m}^2}{5^2} = 1.751 \times 10^{-4}\text{ kg}\cdot\text{m}^2$$
>
> **Step 3. Compute motor speed at $1.2\text{ m/s}$ cruise.**
> $$\omega_{\text{pulley}} = \frac{v}{r_p} = \frac{1.2\text{ m/s}}{0.019099\text{ m}} = 62.83\text{ rad/s}$$
> $$\omega_m = N\,\omega_{\text{pulley}} = (5)(62.83\text{ rad/s}) = 314.16\text{ rad/s}$$
> $$n_m = \frac{314.16\text{ rad/s} \times 60}{2\pi} = 3000\text{ rpm}$$
>
> **Step 4. Compute belt force difference and required motor torque.**
> $$F_{\text{belt}} = m a + F_f = (12\text{ kg})(4.0\text{ m/s}^2) + 25\text{ N} = 48 + 25 = 73.0\text{ N}$$
> $$T_{\text{pulley}} = F_{\text{belt}}\,r_p = (73.0\text{ N})(0.019099\text{ m}) = 1.394\text{ N}\cdot\text{m}$$
> $$T_m = \frac{T_{\text{pulley}}}{\eta N} = \frac{1.394\text{ N}\cdot\text{m}}{(0.92)(5)} = 0.3031\text{ N}\cdot\text{m}$$
>
> > [!success] Answer
> > (a) $r_p = 19.10\text{ mm}$, $\Delta x = 12.0\ \mu\text{m/count}$; (b) $J_{\text{ref,motor}} = 1.751 \times 10^{-4}\text{ kg}\cdot\text{m}^2$; (c) $n_m = 3000\text{ rpm}$; (d) $T_m = 0.303\text{ N}\cdot\text{m}$.

---

## 5. Mechanical non-idealities

An ideal gear pair obeys $\theta_L = \theta_m / N$ smoothly in both directions, whereas a real machine tool reveals a brief pause when reversing direction, an elastic twist under heavy cutting load, and a lurch as the carriage breaks free from rest. Backlash, structural compliance, and nonlinear friction cause most field commissioning problems in mechatronic axes *(Cetinkunt Ch. 2, Ch. 7; Bolton Ch. 7)*.

### 5.1 Backlash hysteresis and limit-cycle hunting

> [!info] Backlash (lost motion)
> **Backlash** is the clearance gap between mating gear teeth, spline keys, or screw-nut threads that allows the driving member to rotate through a deadband angle $2b$ upon direction reversal before contacting the opposite flank and moving the load.
>
> Spec sheets for precision gearheads quote backlash in **arcminutes** ($1\text{ arcmin} = 1/60^\circ = 2.909 \times 10^{-4}\text{ rad}$): standard spur gearboxes run $15\text{ to }30\text{ arcmin}$, precision planetary gearheads run $3\text{ to }8\text{ arcmin}$, and harmonic (strain-wave) drives achieve $< 1\text{ arcmin}$ (virtually zero backlash).
>
> *(Bolton Ch. 7; Cetinkunt Ch. 2)*

Where the feedback sensor sits relative to the backlash changes the failure mode completely:
- **Motor-side encoder (semi-closed loop):** the controller stays stable because no dead zone sits inside its feedback loop, yet the workpiece still suffers a positioning error equal to the full backlash on every reversal.
- **Load-side encoder (full closed loop):** the controller can see the lost motion and attempts to eliminate it. However, while the motor traverses the deadband $2b$, the load does not move at all. Integral action winds up until the motor slams into the opposite tooth flank, overshoots the target, reverses, and repeats indefinitely. This sustained self-oscillation is called **limit-cycle hunting** *(Cetinkunt Ch. 7)*.

Hardware fixes eliminate backlash at the source: **preloaded double-nut ball screws** (two nuts pushed apart by a shim or spring so balls stay in contact with both thread flanks), **zero-backlash harmonic or cycloidal drives**, **anti-backlash scissor gears**, and properly tensioned timing belts.

### 5.2 Two-mass torsional compliance and shaft windup

When a motor ($J_m$) drives a load ($J_L$) through a compliant shaft, coupling, or belt of torsional stiffness $K_t$, the system behaves as a **two-mass spring system** rather than a single rigid inertia. Under static torque $T$, the drive twists elastically by the **windup angle**:

$$\Delta\theta_{\text{windup}} = \frac{T}{K_t} = \frac{T L}{G J_p}$$

Dynamically, the two-mass system exhibits two critical frequencies *(Cetinkunt Ch. 7)*:
1. **Anti-resonance frequency ($f_{\text{ar}}$):** the frequency at which the load oscillates so strongly that its reaction torque cancels motor motion, creating a sharp notch in the motor-velocity response:
   $$\omega_{\text{ar}} = \sqrt{\frac{K_t}{J_L}}, \qquad f_{\text{ar}} = \frac{1}{2\pi}\sqrt{\frac{K_t}{J_L}}$$
2. **Resonance frequency ($f_r$):** the frequency at which motor and load oscillate $180^\circ$ out of phase against each other across the compliant shaft:
   $$\omega_r = \sqrt{K_t\left(\frac{1}{J_m} + \frac{1}{J_L}\right)} = \omega_{\text{ar}}\sqrt{1 + \frac{J_L}{J_m}}, \qquad f_r = \frac{\omega_r}{2\pi}$$

Notice that lowering the inertia ratio $J_L / J_m$ pulls $f_r$ and $f_{\text{ar}}$ closer together and raises overall structural rigidity. That makes the axis easier to tune.

### 5.3 Stribeck friction and stick-slip motion

Real guideways and seals do not follow simple linear viscous damping ($F_f = b v$). At zero velocity, **static friction (stiction)** $F_s$ exceeds the kinetic **Coulomb friction** $F_c$. As velocity rises from zero, lubricant films form and friction drops steeply from $F_s$ down to $F_c$ before rising again with viscous drag $b v$. This dip is the **Stribeck effect** *(Cetinkunt Ch. 2)*:

$$F_f(v) = \operatorname{sgn}(v)\left[F_c + (F_s - F_c)\,e^{-(v/v_s)^2}\right] + b\,v \qquad (v \ne 0)$$

Because the slope $dF_f / dv$ is negative in the Stribeck region ($0 < |v| < v_s$), friction acts like **negative damping**. At very slow feed rates, the carriage sticks while the motor winds up the shaft or integral term until force exceeds $F_s$, then lurches forward abruptly as friction drops to $F_c$, stops again, and repeats. This jerky **stick-slip** motion is minimized by using rolling-element linear guides instead of sliding dovetail ways, stiffer transmissions, and friction-compensation feedforward.

![[mechatronic-arch-05-backlash-stribeck.webp|480]]
*Left: mechanical backlash hysteresis loop showing lost motion $2b$ on every reversal. Right: Stribeck friction curve showing static stiction $F_s$, negative-slope stick-slip region, and Coulomb plus viscous asymptote. Drawn from Cetinkunt Ch. 2 and Ch. 7.*

> [!tip] Quick fact
> For a two-mass compliant drive, the ratio of resonance to anti-resonance frequency depends only on the inertia ratio: $f_r / f_{\text{ar}} = \sqrt{1 + J_L / J_m}$. Increasing $J_L / J_m$ widens the gap between $f_{\text{ar}}$ and $f_r$ and makes high-gain control harder to stabilize *(Cetinkunt Ch. 7)*.

> [!example] Worked Example 6. Two-Mass Resonance, Shaft Windup, and Reflected Backlash
> A direct-drive servo axis ($N = 1$) connects a motor ($J_m = 0.0012\text{ kg}\cdot\text{m}^2$) to a load ($J_L = 0.0048\text{ kg}\cdot\text{m}^2$) through a flexible coupling and shaft with combined torsional stiffness $K_t = 320\text{ N}\cdot\text{m/rad}$. (a) Find the anti-resonance frequency $f_{\text{ar}}$ and resonance frequency $f_r$. (b) Calculate the elastic shaft windup angle under a peak torque of $T = 8.0\text{ N}\cdot\text{m}$. (c) If the design instead uses a planetary gearhead rated at $6\text{ arcmin}$ output backlash driving a $10\text{ mm}$-lead ball screw, find the linear lost motion at the workpiece table on each direction reversal. *(Adapted from Cetinkunt Ch. 7; Bolton Ch. 7)*
>
> **Basis.** Undamped two-mass lumped model; $1\text{ arcmin} = (1/60)^\circ$.
>
> **Step 1. Compute anti-resonance and resonance frequencies.**
> $$\omega_{\text{ar}} = \sqrt{\frac{K_t}{J_L}} = \sqrt{\frac{320\text{ N}\cdot\text{m/rad}}{0.0048\text{ kg}\cdot\text{m}^2}} = 258.2\text{ rad/s}$$
> $$f_{\text{ar}} = \frac{258.2}{2\pi} = 41.09\text{ Hz}$$
> $$\omega_r = \sqrt{K_t\left(\frac{1}{J_m} + \frac{1}{J_L}\right)} = \sqrt{320\left(\frac{1}{0.0012} + \frac{1}{0.0048}\right)} = \sqrt{333{,}333} = 577.35\text{ rad/s}$$
> $$f_r = \frac{577.35}{2\pi} = 91.89\text{ Hz}$$
> Quick ratio check: $f_r / f_{\text{ar}} = 91.89 / 41.09 = 2.236 = \sqrt{1 + 0.0048/0.0012} = \sqrt{5}$.
>
> **Step 2. Compute elastic shaft windup at $8.0\text{ N}\cdot\text{m}$.**
> $$\Delta\theta_{\text{windup}} = \frac{T}{K_t} = \frac{8.0\text{ N}\cdot\text{m}}{320\text{ N}\cdot\text{m/rad}} = 0.0250\text{ rad} = 0.0250 \times \frac{180^\circ}{\pi} = 1.432^\circ$$
>
> **Step 3. Convert $6\text{ arcmin}$ gearhead backlash into linear lost motion.**
> $$\beta = \frac{6\text{ arcmin}}{60\text{ arcmin/deg}} = 0.100^\circ$$
> $$\Delta x_{\text{backlash}} = \frac{\beta}{360^\circ}\,l = \frac{0.100^\circ}{360^\circ}(10\text{ mm}) = 0.00278\text{ mm} = 2.78\ \mu\text{m}$$
>
> > [!success] Answer
> > (a) $f_{\text{ar}} = 41.09\text{ Hz}$, $f_r = 91.89\text{ Hz}$; (b) $\Delta\theta_{\text{windup}} = 1.432^\circ$; (c) $\Delta x_{\text{backlash}} = 2.78\ \mu\text{m}$.

---

## 6. Electrical and power interfacing

A microcontroller GPIO pin runs at $3.3\text{ V}$ and safely sources or sinks only $10\text{ to }20\text{ mA}$. Meanwhile, the pneumatic solenoid valve on the same machine draws $1.5\text{ A}$ at $24\text{ V}$ DC and kicks back a multi-hundred-volt inductive spike the instant its current is cut off. Connecting logic pins directly to industrial field devices burns out the processor immediately. Electrical interfacing solves four practical problems: preventing signal loading, translating voltage and current levels, isolating clean logic from noisy power buses, and suppressing inductive transients *(Alciatore & Histand Ch. 8; Bolton Ch. 8)*.

### 6.1 Impedance matching and loading error

As established in [[Electronics & instrumentation devices]], every sensor or analog source can be modeled by a Thevenin voltage $V_s$ in series with an output resistance $R_{\text{out}}$, connected to a measurement stage (ADC or amplifier) of input resistance $R_{\text{in}}$. By voltage division, the voltage actually measured at the receiver is:

$$V_{\text{meas}} = V_s \left(\frac{R_{\text{in}}}{R_{\text{out}} + R_{\text{in}}}\right), \qquad \text{Loading error (\%)} = \left(\frac{V_{\text{meas}} - V_s}{V_s}\right) \times 100\% = -\frac{R_{\text{out}}}{R_{\text{out}} + R_{\text{in}}} \times 100\%$$

Here a classic distinction separates power engineering from signal interfacing:
- **Maximum power transfer** (RF antennas, audio speakers) sets $R_{\text{in}} = R_{\text{out}}$, which drops half the signal voltage ($-50\%$ error).
- **Maximum voltage transfer** (sensors, ADCs, instrumentation) requires $R_{\text{in}} \gg R_{\text{out}}$. Keeping loading error under $1\%$ requires $R_{\text{in}} \ge 99 R_{\text{out}}$ ($\approx 100 R_{\text{out}}$); keeping it under $10\%$ requires $R_{\text{in}} \ge 9 R_{\text{out}}$ ($\approx 10 R_{\text{out}}$). When a high-impedance sensor (such as a pH probe or piezoelectric element) feeds a moderate-impedance ADC, inserting an **op-amp voltage follower** ($G = 1$, $R_{\text{in}} > 10\text{ M}\Omega$, $R_{\text{out}} < 1\ \Omega$) eliminates the loading error *(Alciatore & Histand Ch. 8)*.

### 6.2 Digital I/O levels and sinking vs. sourcing

Digital interfaces fall into two regimes: **board-level logic** ($3.3\text{ V}$ or $5\text{ V}$ CMOS/TTL on microcontrollers) and **industrial field I/O** ($24\text{ V}$ DC on PLCs and factory sensors, chosen because $24\text{ V}$ gives high noise immunity without lethal shock risk).

- **Floating inputs and pull-up / pull-down resistors:** a disconnected CMOS input pin drifts randomly between HIGH and LOW due to stray capacitance and ambient electromagnetic noise. Every mechanical limit switch or pushbutton wired to a digital input requires a **pull-up resistor** (tying the pin weakly to $V_{\text{cc}}$ so closing the switch pulls it cleanly to GND, active-low) or a **pull-down resistor** (tying the pin to GND). Typical values are $4.7\text{ k}\Omega$ to $10\text{ k}\Omega$.
- **Sinking (NPN) vs. sourcing (PNP) industrial wiring:** in factory automation, a **sourcing (PNP)** sensor switches the $+24\text{ V}$ rail to the output wire when triggered (supplying current into a sinking PLC input), whereas a **sinking (NPN)** sensor switches the output wire to $0\text{ V}$ GND (pulling current out of a sourcing PLC input). Mixing a PNP sensor with a sourcing-only input card produces no signal because both sides sit at $+24\text{ V}$ *(Bolton Ch. 8)*.

### 6.3 Galvanic isolation and flyback suppression

High-current motor drives and relays generate switching transients and ground-voltage shifts that corrupt millivolt sensor readings or reset microcontrollers. Three standard hardware defenses protect the control electronics *(Alciatore & Histand Ch. 9; Bolton Ch. 8)*:

1. **Galvanic isolation (optocouplers and relays):** an **optocoupler (opto-isolator)** packages an infrared LED and a phototransistor inside an opaque housing. Commands cross the barrier as light with no direct copper path. That breaks ground loops and blocks $2.5\text{ to }5\text{ kV}$ of transient voltage difference. For an MCU pin of voltage $V_{\text{GPIO}}$ driving an optocoupler LED with forward drop $V_f$ at target current $I_f$:
   $$R_{\text{LED}} = \frac{V_{\text{GPIO}} - V_f}{I_f}$$
2. **Flyback (freewheeling) diode protection:** an inductive load (solenoid coil, relay coil, DC motor armature) obeys $v_L = L\,\frac{di}{dt}$. When a low-side MOSFET switches OFF in microseconds, $\frac{di}{dt}$ is huge and negative, generating a massive positive voltage spike at the MOSFET drain that destroys the transistor via avalanche breakdown. Placing a **flyback diode** in anti-parallel across the coil (cathode to $+V_{\text{bus}}$, anode to the MOSFET drain) gives the inductive current a safe recirculation path and clamps the drain voltage to $V_{\text{bus}} + 0.7\text{ V}$ *(Alciatore & Histand Ch. 9)*.
3. **Power-bus separation and star grounding:** run separate return paths for **clean analog/logic ground (AGND/DGND)** and **dirty high-current power ground (PGND)**, and join them only at a single **star ground point** at the main power supply. Daisy-chaining a sensor ground through a motor return wire injects the motor's $I_{\text{motor}} R_{\text{wire}}$ voltage drop directly into the sensor reading (a **ground loop**). Use twisted-pair shielded cables for analog signals, grounding the shield at one end only (usually the controller cabinet) to prevent shield currents.

![[mechatronic-arch-06-electrical-interfacing.webp|480]]
*Isolated low-side inductive actuator interface showing clean 3.3 V logic, optocoupler galvanic barrier, 24 V power MOSFET switch, flyback diode clamp, and separated star-tied grounds. Drawn from Alciatore & Histand Ch. 9 and Bolton Ch. 8.*

> [!tip] Quick fact
> Never omit a flyback diode across a DC relay coil, solenoid, or brake coil driven by a transistor or PLC transistor output. Without it, interrupting even a $1\text{ A}$ coil in $10\ \mu\text{s}$ can generate spikes exceeding $500\text{ V}$ and permanently short the switching MOSFET *(Alciatore & Histand Ch. 9)*.

> [!example] Worked Example 7. ADC Loading Error, Optocoupler Resistor, and Solenoid Driver Sizing
> (a) A strain-gauge bridge amplifier has an output voltage $V_s = 4.000\text{ V}$ and output resistance $R_{\text{out}} = 10\text{ k}\Omega$. Calculate the measured voltage and percentage loading error if connected directly to an ADC input with $R_{\text{in}} = 50\text{ k}\Omega$, and recalculate after inserting an op-amp voltage follower with $R_{\text{in}} = 10\text{ M}\Omega$. (b) A $3.3\text{ V}$ microcontroller GPIO drives an optocoupler IR LED ($V_f = 1.2\text{ V}$) at $I_f = 10\text{ mA}$; size the current-limiting resistor $R_{\text{LED}}$. (c) On the isolated $24\text{ V}$ side, a low-side MOSFET switches a pneumatic valve solenoid coil with resistance $R_{\text{coil}} = 16\ \Omega$; find the steady-state coil current, coil power, and minimum flyback diode current and voltage ratings. *(Adapted from Alciatore & Histand Ch. 8, Ch. 9)*
>
> **Basis.** Linear resistive divider for loading calculation; standard E12 resistor series for $R_{\text{LED}}$; steady-state DC Ohm's law for solenoid current.
>
> **Step 1. Compute direct ADC voltage and loading error.**
> $$V_{\text{meas,direct}} = V_s \left(\frac{R_{\text{in}}}{R_{\text{out}} + R_{\text{in}}}\right) = (4.000\text{ V})\left(\frac{50\text{ k}\Omega}{10\text{ k}\Omega + 50\text{ k}\Omega}\right) = 3.333\text{ V}$$
> $$\text{Error}_{\text{direct}} = \frac{3.333 - 4.000}{4.000} \times 100\% = -16.67\%$$
>
> **Step 2. Recalculate with a $10\text{ M}\Omega$ op-amp voltage-follower buffer.**
> $$V_{\text{meas,buf}} = (4.000\text{ V})\left(\frac{10{,}000\text{ k}\Omega}{10\text{ k}\Omega + 10{,}000\text{ k}\Omega}\right) = 3.996\text{ V}$$
> $$\text{Error}_{\text{buf}} = \frac{3.996 - 4.000}{4.000} \times 100\% = -0.10\%$$
>
> **Step 3. Size the optocoupler LED current-limiting resistor.**
> $$R_{\text{LED}} = \frac{V_{\text{GPIO}} - V_f}{I_f} = \frac{3.3\text{ V} - 1.2\text{ V}}{0.010\text{ A}} = 210\ \Omega$$
> Selecting the nearest standard resistor $R_{\text{LED}} = 220\ \Omega$ gives $I_f = (3.3 - 1.2)/220 = 9.55\text{ mA}$, well within normal optocoupler drive specs.
>
> **Step 4. Size the solenoid switch and flyback diode.**
> $$I_{\text{coil}} = \frac{V_{\text{bus}}}{R_{\text{coil}}} = \frac{24\text{ V}}{16\ \Omega} = 1.50\text{ A}$$
> $$P_{\text{coil}} = V_{\text{bus}}\,I_{\text{coil}} = (24\text{ V})(1.50\text{ A}) = 36.0\text{ W}$$
> Because the flyback diode carries the full $1.50\text{ A}$ coil current at the instant of turn-off and blocks $24\text{ V}$ while the MOSFET is ON, specify a fast diode rated for at least $I_F \ge 1.5\text{ A}$ and $V_R \ge 24\text{ V}$ (in practice, a $3\text{ A}$, $60\text{ V}$ Schottky or fast-recovery diode provides safe margin).
>
> > [!success] Answer
> > (a) Direct: $3.333\text{ V}$ ($-16.67\%$ error); buffered: $3.996\text{ V}$ ($-0.10\%$ error); (b) $R_{\text{LED}} = 210\ \Omega$ (use standard $220\ \Omega$); (c) $I_{\text{coil}} = 1.50\text{ A}$, $P_{\text{coil}} = 36.0\text{ W}$, flyback diode $\ge 1.5\text{ A}$ and $\ge 24\text{ V}$ (recommend $3\text{ A}$, $60\text{ V}$).

---

## 7. Embedded timing and real-time execution

A desktop computer with a 4 GHz processor can run finite-element simulations effortlessly, yet if you wire it directly to generate 10 kHz stepper pulses through a general-purpose operating system, the motor will stutter and stall. Background OS tasks (disk writes, antivirus scans, display refreshes) randomly delay execution by milliseconds. Motion control cares less about average throughput than about **determinism**: guaranteeing that every control loop computation finishes before its exact deadline, every single cycle *(Cetinkunt Ch. 9; Bolton Ch. 21)*.

### 7.1 Real-time deadlines and Rate-Monotonic scheduling

> [!info] Real-time system (hard vs. soft)
> A **real-time system** is a computing system whose correctness depends both on the numerical accuracy of its outputs and on the exact time at which those outputs are delivered.
>
> In a **hard real-time** task (such as a 10 kHz motor current loop or an airbag deployment trigger), missing a single deadline causes physical instability or equipment damage. In a **soft real-time** task (such as updating an operator HMI screen or logging trend data), an occasional late frame degrades responsiveness without causing failure.
>
> *(Cetinkunt Ch. 9; Bishop Ch. 5)*

Each periodic task $i$ is characterized by its **period** $T_i$ (time between consecutive triggers) and its **worst-case execution time (WCET)** $C_i$. Variation in actual start or completion time from cycle to cycle is **jitter**, which acts like random time-delay noise inside a feedback loop. For a set of $n$ independent periodic tasks running on a single CPU, the total **CPU utilization** is:

$$U = \sum_{i=1}^{n} \frac{C_i}{T_i}$$

Obviously, $U \le 1.0$ ($100\%$) is required for any schedule to be feasible. Under **Rate-Monotonic (RM) preemptive scheduling** (where shorter-period tasks always get higher interrupt priority and can preempt longer-period tasks), Liu and Layland's sufficient schedulability bound guarantees that all $n$ tasks meet every deadline whenever:

$$U = \sum_{i=1}^{n} \frac{C_i}{T_i} \le U_{\text{RM}}(n) = n\left(2^{1/n} - 1\right)$$

For $n = 1$, $U_{\text{RM}} = 1.000$; for $n = 2$, $U_{\text{RM}} = 0.828$; for $n = 3$, $U_{\text{RM}} = 0.780$; and as $n \to \infty$, $U_{\text{RM}} \to \ln 2 \approx 0.693$ ($69.3\%$). If $U$ sits between $U_{\text{RM}}$ and $1.0$, the task set *may* still be schedulable, but it requires exact response-time analysis rather than the shortcut bound *(Cetinkunt Ch. 9)*.

### 7.2 Interrupts, DMA, and hardware safety interlocks

Embedded firmware interacts with sensors and timers in three ways *(Alciatore & Histand Ch. 7; Bolton Ch. 21)*:
- **Polling:** the main `while(1)` loop repeatedly checks a status flag in software. Simple, but wastes CPU cycles and suffers high latency if the loop is busy elsewhere.
- **Hardware interrupts (ISRs):** a hardware timer or external limit-switch edge pauses the main program immediately, pushes CPU registers onto the call stack (the same stack mechanism from [[Programming, data structures & engineering computing]]), runs a short **Interrupt Service Routine (ISR)**, and resumes the main code. ISRs keep control-loop jitter down to microseconds.
- **Direct Memory Access (DMA):** dedicated peripheral hardware transfers blocks of ADC samples or communication bytes directly into RAM without interrupting the CPU at all.

Because firmware can lock up due to an unexpected pointer bug or EMI glitch, industrial controllers include a **watchdog timer (WDT)**: an independent hardware counter that resets the processor and puts outputs into a safe state if the main loop fails to "kick" (reset) it within a fixed window. Most importantly, **emergency-stop (E-stop) and safety-gate interlocks must be hardwired** through safety relays or Safe Torque Off (STO) inputs that physically disconnect motor bus power without relying on software execution *(Bolton Ch. 21)*.

### 7.3 Selecting the controller platform

| Platform | Determinism / timing | Native I/O voltage | Programming model | Best-fit mechanical system role |
|---|---|---|---|---|
| Microcontroller (MCU) | Hard real-time ($\mu\text{s}$) | $3.3\text{ V}$ / $5\text{ V}$ | C / C++ (bare-metal or RTOS) | Embedded products, appliances, 3D printers, small drones |
| DSP (Digital Signal Processor) | Hard real-time (sub-$\mu\text{s}$) | $3.3\text{ V}$ | C / assembly (MAC hardware) | High-speed servo current loops, FOC motor drives, vibration control |
| FPGA | True parallel ($\text{ns}$) | $1.8\text{ V}$ to $3.3\text{ V}$ | Verilog / VHDL | Ultra-fast multi-axis encoders, custom PWM, vision preprocessing |
| PLC (Programmable Logic Controller) | Deterministic scan ($\text{ms}$) | $24\text{ V}$ DC / $120\text{ V}$ AC | Ladder logic, Structured Text (IEC 61131-3) | Factory conveyors, packaging lines, process interlocks, boilers |
| Industrial PC (IPC) | Soft (unless RTOS/EtherCAT) | Via fieldbus / DAQ cards | C++, Python, MATLAB/Simulink | Supervisory HMI, machine vision, CNC trajectory planning |

![[mechatronic-arch-07-realtime-timing.webp|480]]
*Preemptive Rate-Monotonic execution timeline for Worked Example 8 showing the 10 kHz current loop preempting the 1 kHz position PID task while still meeting all deadlines. Drawn from Cetinkunt Ch. 9.*

> [!tip] Quick fact
> A software-only Emergency Stop button violates industrial machine safety standards (ISO 13849 / IEC 62061). If the microcontroller hangs in an infinite loop, a software E-stop does nothing; safety stops must cut actuator power in hardware *(Bolton Ch. 21)*.

> [!example] Worked Example 8. Real-Time CPU Utilization and Rate-Monotonic Schedulability
> An embedded motion controller runs three periodic tasks on a single MCU under preemptive Rate-Monotonic priority assignment:
> - Task 1 (Inner current loop): $f_1 = 10\text{ kHz}$ ($T_1 = 0.1\text{ ms}$), WCET $C_1 = 35\ \mu\text{s}$.
> - Task 2 (Outer position/velocity PID): $f_2 = 1\text{ kHz}$ ($T_2 = 1.0\text{ ms}$), WCET $C_2 = 250\ \mu\text{s}$.
> - Task 3 (HMI telemetry and logging): $f_3 = 100\text{ Hz}$ ($T_3 = 10.0\text{ ms}$), WCET $C_3 = 1.2\text{ ms}$.
>
> Determine: (a) the individual and total CPU utilization $U$; (b) the Liu-Layland Rate-Monotonic bound $U_{\text{RM}}$ for $n = 3$ tasks; and (c) whether all three tasks are guaranteed to meet every deadline, plus the worst-case completion time of Task 2 when all tasks release simultaneously at $t = 0$. *(Adapted from Cetinkunt Ch. 9)*
>
> **Basis.** Negligible context-switch overhead; fixed preemptive priority ordered by shortest period (Task 1 highest, Task 2 middle, Task 3 lowest).
>
> **Step 1. Compute individual and total CPU utilization.**
> $$U_1 = \frac{C_1}{T_1} = \frac{0.035\text{ ms}}{0.1\text{ ms}} = 0.350 \quad (35.0\%)$$
> $$U_2 = \frac{C_2}{T_2} = \frac{0.250\text{ ms}}{1.0\text{ ms}} = 0.250 \quad (25.0\%)$$
> $$U_3 = \frac{C_3}{T_3} = \frac{1.20\text{ ms}}{10.0\text{ ms}} = 0.120 \quad (12.0\%)$$
> $$U = U_1 + U_2 + U_3 = 0.350 + 0.250 + 0.120 = 0.720 \quad (72.0\%)$$
>
> **Step 2. Compute the Liu-Layland Rate-Monotonic bound for $n = 3$.**
> $$U_{\text{RM}}(3) = 3\left(2^{1/3} - 1\right) = 3(1.25992 - 1) = 0.7798 \quad (77.98\%)$$
>
> **Step 3. Check schedulability and trace Task 2 completion time.**
> Because $U = 72.0\% \le U_{\text{RM}}(3) = 77.98\%$, the task set is **guaranteed schedulable** under Rate-Monotonic priority assignment with $5.98\%$ margin below the sufficient bound ($28.0\%$ idle CPU capacity remaining).
>
> At $t = 0$, Task 1 runs for $35\ \mu\text{s}$ ($0\text{ to }35\ \mu\text{s}$). That leaves $65\ \mu\text{s}$ per $100\ \mu\text{s}$ window for Task 2. Over three $100\ \mu\text{s}$ cycles ($0\text{ to }300\ \mu\text{s}$), Task 2 completes $3 \times 65 = 195\ \mu\text{s}$ of work. At $t = 300\ \mu\text{s}$, Task 1 preempts again for $35\ \mu\text{s}$ ($300\text{ to }335\ \mu\text{s}$), and Task 2 finishes its remaining $250 - 195 = 55\ \mu\text{s}$ at $t = 335 + 55 = 390\ \mu\text{s}$ (well before its $1000\ \mu\text{s}$ deadline).
>
> > [!success] Answer
> > (a) $U = 72.0\%$ ($35\% + 25\% + 12\%$); (b) $U_{\text{RM}}(3) = 77.98\%$; (c) Guaranteed schedulable ($72.0\% \le 77.98\%$); Task 2 finishes at $390\ \mu\text{s}$ (deadline $1000\ \mu\text{s}$).

---

## 8. Self-checks

> [!question]- 1. A 10-bit ADC uses a $3.3\text{ V}$ reference. What is its voltage step per LSB, and why is an 8-bit ADC usually insufficient for a precision CNC axis?
> > [!success]- Answer
> > $\Delta V = 3.3\text{ V} / 2^{10} = 3.3 / 1024 = 3.223\text{ mV/LSB}$. An 8-bit ADC offers only $256$ discrete steps ($0.39\%$ of full scale), which on a $100\text{ mm}$ axis leaves $0.39\text{ mm}$ quantization steps, far coarser than typical $0.01\text{ mm}$ machining tolerances.

> [!question]- 2. If you double the gear reduction ratio from $N$ to $2N$ between a motor and a heavy flywheel, by what factor does the reflected load inertia at the motor shaft change?
> > [!success]- Answer
> > It decreases by a factor of $4$ (to $1/4$ of its original value), because reflected inertia scales as $J_{\text{ref}} = J_L / N^2$.

> [!question]- 3. A $1.8^\circ$ stepper motor ($200\text{ steps/rev}$) is driven in $1/8$ microstepping mode on a direct-coupled $10\text{ mm}$-lead ball screw. What is the theoretical linear resolution per microstep?
> > [!success]- Answer
> > $N_{\text{steps}} = 200 \times 8 = 1600\text{ microsteps/rev}$, so $\Delta x = 10\text{ mm} / 1600 = 0.00625\text{ mm} = 6.25\ \mu\text{m/microstep}$. (Note that mechanical friction and torque-angle nonlinearity still limit true repeatability below the theoretical microstep step size.)

> [!question]- 4. A load of inertia $J_L = 0.045\text{ kg}\cdot\text{m}^2$ is driven by a motor with rotor inertia $J_m = 0.0005\text{ kg}\cdot\text{m}^2$. What gear ratio maximizes load acceleration under pure inertial loading?
> > [!success]- Answer
> > $N_{\text{opt}} = \sqrt{J_L / J_m} = \sqrt{0.045 / 0.0005} = \sqrt{90} = 9.49$. A standard $10:1$ gearhead delivers nearly $100\%$ of the theoretical peak acceleration.

> [!question]- 5. Why does a vertical ball-screw axis require a spring-applied holding brake when a vertical Acme lead-screw axis of the same load often does not?
> > [!success]- Answer
> > Rolling ball screws have efficiencies of $85\%\text{ to }95\%$ (well above the $50\%$ self-locking boundary), so gravity easily back-drives the screw when motor power is removed. Sliding Acme lead screws typically have efficiencies below $45\%$ ($\lambda < \phi_f$) and self-lock under static axial load.

> [!question]- 6. What happens when a load-side encoder closes a high-gain PID loop around a gearbox that has noticeable mechanical backlash?
> > [!success]- Answer
> > **Limit-cycle hunting.** While the motor moves across the backlash deadband $2b$, the load encoder sees zero motion, causing the controller's integral term to wind up until the motor hits the opposite flank, overshoots, reverses, and oscillates continuously.

> [!question]- 7. To keep resistive loading error below $0.5\%$ when wiring an analog sensor of output impedance $R_{\text{out}}$ into a data-acquisition input $R_{\text{in}}$, what minimum ratio $R_{\text{in}} / R_{\text{out}}$ is needed?
> > [!success]- Answer
> > Requiring $R_{\text{in}} / (R_{\text{out}} + R_{\text{in}}) \ge 0.995$ gives $0.005 R_{\text{in}} \ge 0.995 R_{\text{out}}$, so $R_{\text{in}} / R_{\text{out}} \ge 199$ (roughly $200:1$).

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Reflected inertia and motor torque
- **Spot it:** Gives $J_L$, $J_m$, gear ratio $N$, efficiency $\eta$, load torque $T_L$, and angular acceleration $\alpha_L$ (asks for $J_{\text{ref}}$, $N_{\text{opt}}$, or peak motor torque $T_m$).
- **3-Minute Steps:**
  1. Compute $J_{\text{ref}} = J_L / N^2$ and $J_{\text{tot}} = J_m + J_g + J_{\text{ref}}$.
  2. If asked for optimal match: $N_{\text{opt}} = \sqrt{J_L / J_m}$.
  3. Convert load acceleration to motor shaft: $\alpha_m = N \alpha_L$.
  4. Sum torques: $T_m = J_{\text{tot}}\alpha_m + T_L / (\eta N)$.
- **Traps & conventions:** Dividing $J_L$ by $N$ instead of $N^2$; multiplying by $\eta$ instead of dividing by $\eta$ when driving a load forward; forgetting $\alpha_m = N \alpha_L$.
- **Sanity check:** For speed reduction ($N > 1$), $J_{\text{ref}} \ll J_L$ and $T_{\text{load,ref}} < T_L$, while $\alpha_m > \alpha_L$.

### Pattern 2: Ball-screw / timing-belt linear resolution and sizing
- **Spot it:** Gives screw lead $l$ (or pulley teeth $z_p$ and belt pitch $p_b$), motor steps/rev or encoder PPR, carriage mass $m$, acceleration $a$, and force $F$.
- **3-Minute Steps:**
  1. Travel per rev: $L_{\text{rev}} = l$ (screw) or $L_{\text{rev}} = z_p p_b = 2\pi r_p$ (belt/rack).
  2. Linear resolution: $\Delta x = L_{\text{rev}} / (N \cdot N_{\text{steps}})$ (for quadrature encoders, $N_{\text{steps}} = 4 \times \text{PPR}$).
  3. Reflected linear inertia: $J_{\text{ref,lin}} = m(l/2\pi)^2 / N^2$ (screw) or $m r_p^2 / N^2$ (belt/rack).
  4. Motor torque: include $m a$ inside $F_a$ (do not double-count with $J_{\text{ref,lin}}\alpha_m$); divide by $2\pi\eta$ for screws or multiply by $r_p / (\eta N)$ for belts.
- **Traps & conventions:** Confusing pitch $p$ with lead $l = n_{\text{starts}} p$ on multi-start screws; forgetting $4\times$ quadrature counts on encoders; double-counting carriage acceleration torque.
- **Sanity check:** Screw resolution is typically $1\text{ to }50\ \mu\text{m}$; vertical ball-screw back-driving torque uses $\eta$ in the numerator ($T_{\text{back}} = F_g l \eta / 2\pi$).

### Pattern 3: Natural frequency and ZOH phase lag
- **Spot it:** Gives torsional stiffness $K_t$ and inertia $J$ (or two-mass $J_m, J_L$) and asks for $f_n$, $f_{\text{ar}}$, $f_r$, max control bandwidth, or sampling rate $f_s$.
- **3-Minute Steps:**
  1. Single-mass: $f_n = \frac{1}{2\pi}\sqrt{K_t / J_{\text{eq}}}$; two-mass: $f_{\text{ar}} = \frac{1}{2\pi}\sqrt{K_t/J_L}$ and $f_r = f_{\text{ar}}\sqrt{1 + J_L/J_m}$.
  2. Max position bandwidth: $f_{\text{bw}} \le f_n / 5$ (or $f_n / 3$ if stated).
  3. Sampling frequency: $f_s \ge 10 f_{\text{bw}}$ to $20 f_{\text{bw}}$; ZOH lag $|\Delta\phi_{\text{ZOH}}| = 180^\circ(f_{\text{bw}}/f_s)$.
- **Traps & conventions:** Mixing $\omega$ ($\text{rad/s}$) with $f$ ($\text{Hz}$); using the Nyquist $2 f_{\text{bw}}$ floor for control-loop sampling instead of $10\text{ to }20\times$.
- **Sanity check:** Always verify $f_r > f_{\text{ar}}$ and $f_s \gg f_{\text{bw}}$.

### Pattern 4: ADC quantization and electrical interfacing
- **Spot it:** Gives $n$-bit ADC with $V_{\text{ref}}$, source $R_{\text{out}}$ and input $R_{\text{in}}$, or GPIO driving an optocoupler/solenoid.
- **3-Minute Steps:**
  1. ADC step: $\Delta V = V_{\text{ref}} / 2^n$; PWM average voltage: $V_{\text{avg}} = D V_{\text{supply}}$.
  2. Loading error: $V_{\text{meas}} = V_s R_{\text{in}} / (R_{\text{out}} + R_{\text{in}})$.
  3. LED resistor: $R_{\text{LED}} = (V_{\text{GPIO}} - V_f) / I_f$.
- **Traps & conventions:** Using $2^n - 1$ vs. $2^n$ (standard quantization step size is $V_{\text{ref}}/2^n$, while maximum code is $2^n - 1$); forgetting to subtract $V_f$ when sizing $R_{\text{LED}}$.
- **Sanity check:** Loading error must be negative ($V_{\text{meas}} < V_s$) and approach $0\%$ when $R_{\text{in}} \gg R_{\text{out}}$.

### Pattern 5: Real-time CPU utilization and Rate-Monotonic schedulability
- **Spot it:** Gives periodic tasks with frequencies $f_i$ (or periods $T_i$) and execution times $C_i$.
- **3-Minute Steps:**
  1. Convert all $C_i$ and $T_i = 1/f_i$ to the same time unit (ms or $\mu\text{s}$).
  2. Sum $U = \sum (C_i / T_i)$.
  3. Compare against $U_{\text{RM}}(n) = n(2^{1/n} - 1)$ (remember $n=2 \to 0.828$, $n=3 \to 0.780$, $n\to\infty \to 0.693$).
- **Traps & conventions:** Mixing $\mu\text{s}$ and $\text{ms}$; assuming $U > U_{\text{RM}}$ automatically means unschedulable (it only fails the sufficient bound; $U > 1$ is strictly unschedulable).
- **Sanity check:** Every individual $C_i / T_i$ must be $< 1$.

---

## Appendix A. Formula Sheet

### System loop and control timing

| Quantity | Formula | Symbols and units |
|---|---|---|
| ADC quantization step (LSB) | $\Delta V_{\text{ADC}} = V_{\text{ref}} / 2^n$ | $V_{\text{ref}}$ full-scale voltage ($\text{V}$), $n$ bits |
| PWM average voltage | $V_{\text{avg}} = D\,V_{\text{supply}}$ | $D = t_{\text{on}}/T_{\text{PWM}} \in [0,1]$, $V_{\text{supply}}$ ($\text{V}$) |
| Torsional natural frequency | $f_n = \frac{1}{2\pi}\sqrt{K_t / J_{\text{eq}}}$ | $K_t$ ($\text{N}\cdot\text{m/rad}$), $J_{\text{eq}}$ ($\text{kg}\cdot\text{m}^2$) |
| Position bandwidth limit | $f_{\text{bw}} \le f_n / 5 \text{ (to } f_n / 3\text{)}$ | $f_{\text{bw}}$, $f_n$ ($\text{Hz}$) |
| Digital control sampling rate | $f_s \ge 10\,f_{\text{bw}} \text{ to } 20\,f_{\text{bw}}$ | $f_s = 1/T_s$ ($\text{Hz}$) |
| ZOH phase lag | $\Delta\phi_{\text{ZOH}} = -\frac{1}{2}\omega_{\text{bw}} T_s = -180^\circ(f_{\text{bw}}/f_s)$ | $\text{rad}$ or $\text{deg}$ |
| CPU utilization & RM bound | $U = \sum (C_i / T_i) \le n(2^{1/n} - 1)$ | $C_i$ WCET, $T_i$ period (same time unit) |

### Mechanical transmission interfacing and non-idealities

| Quantity | Formula | Symbols and units |
|---|---|---|
| Reflected rotational inertia | $J_{\text{ref}} = J_L / N^2$ | $N = \omega_m / \omega_L = z_2 / z_1$, $J$ ($\text{kg}\cdot\text{m}^2$) |
| Reflected damping & stiffness | $b_{\text{ref}} = b_L / N^2$, $K_{\text{ref}} = K_L / N^2$ | $b$ ($\text{N}\cdot\text{m}\cdot\text{s/rad}$), $K$ ($\text{N}\cdot\text{m/rad}$) |
| Reflected load torque | $T_{\text{ref}} = T_L / (\eta N)$ | $T_L$ ($\text{N}\cdot\text{m}$), $\eta \in (0, 1]$ |
| Optimal inertia-match ratio | $N_{\text{opt}} = \sqrt{J_L / J_m}$ | Pure inertial acceleration peak ($J_{\text{ref}} = J_m$) |
| Screw reflected linear mass | $J_{\text{ref,lin}} = m\left(\frac{l}{2\pi}\right)^2 / N^2$ | $m$ ($\text{kg}$), lead $l = n_{\text{starts}} p$ ($\text{m/rev}$) |
| Screw forward & back-drive torque | $T_s = \frac{F_a l}{2\pi\eta_s}$, $T_{\text{back}} = \frac{F_g l \eta_{\text{back}}}{2\pi}$ | $F_a, F_g$ ($\text{N}$), $l$ ($\text{m}$) |
| Belt / rack reflected linear mass | $J_{\text{ref,lin}} = m\,r_p^2 / N^2$ | $r_p = z_p p_b / (2\pi)$ pitch radius ($\text{m}$) |
| Axis linear resolution | $\Delta x = l / (N \cdot N_{\text{steps}})$ or $2\pi r_p / (N \cdot N_{\text{steps}})$ | $\Delta x$ ($\text{m}$ or $\text{mm}$), $N_{\text{steps}}$ per motor rev |
| Two-mass anti-resonance & resonance | $f_{\text{ar}} = \frac{1}{2\pi}\sqrt{\frac{K_t}{J_L}}$, $f_r = f_{\text{ar}}\sqrt{1 + \frac{J_L}{J_m}}$ | $J_m, J_L$ ($\text{kg}\cdot\text{m}^2$), $K_t$ ($\text{N}\cdot\text{m/rad}$) |
| Elastic shaft windup | $\Delta\theta = T / K_t = T L / (G J_p)$ | $\Delta\theta$ ($\text{rad}$) |

### Electrical interfacing

| Quantity | Formula | Symbols and units |
|---|---|---|
| Resistive loading voltage | $V_{\text{meas}} = V_s\,\frac{R_{\text{in}}}{R_{\text{out}} + R_{\text{in}}}$ | $R_{\text{in}} \ge 100 R_{\text{out}}$ for $<1\%$ error |
| Optocoupler LED resistor | $R_{\text{LED}} = (V_{\text{GPIO}} - V_f) / I_f$ | $V_f \approx 1.2\text{ V}$ (IR LED), $I_f$ ($\text{A}$) |
| Inductive flyback voltage | $v_L = L\,\frac{di}{dt}$ | Clamped to $V_{\text{bus}} + 0.7\text{ V}$ by flyback diode |

---

## Appendix B. Board Traps

1. **Dividing reflected inertia by $N$ instead of $N^2$.** Torque scales by $1/N$, but inertia, damping, and stiffness scale by $1/N^2$ because kinetic and strain energy depend on speed or angle squared.
2. **Double-counting linear carriage inertia on screw drives.** Including $m a$ inside $F_a$ already accounts for accelerating the carriage mass; adding $J_{\text{ref,lin}}\alpha_m$ separately counts it twice.
3. **Confusing screw pitch $p$ with screw lead $l$.** On a double-start or four-start screw (common on fast 3D printers and actuators), $l = n_{\text{starts}}\,p$. Using $p$ instead of $l$ underestimates travel per rev and velocity by $n_{\text{starts}}$.
4. **Assuming ball screws are self-locking.** Rolling ball screws have $\eta \approx 90\%$ and always back-drive under gravity; vertical axes must carry a spring-applied, power-off brake.
5. **Using efficiency $\eta$ in the denominator for back-driving.** Forward driving fights friction ($T = F_a l / (2\pi\eta)$), whereas back-driving is *resisted* by friction ($T_{\text{back}} = F_g l \eta / (2\pi)$).
6. **Using Nyquist ($2 f_{\text{bw}}$) as a control-loop sampling rate.** Nyquist prevents frequency aliasing for signal logging, but closed-loop digital control requires $f_s \ge 10 f_{\text{bw}}$ to $20 f_{\text{bw}}$ to keep ZOH phase lag below $10^\circ\text{ to }18^\circ$.
7. **Forgetting $4\times$ quadrature decoding on incremental encoders.** A $500\text{ PPR}$ quadrature encoder yields $4 \times 500 = 2000\text{ counts/rev}$ when counting both rising and falling edges of channels A and B.
8. **Equating maximum power transfer ($R_{\text{in}} = R_{\text{out}}$) with sensor interfacing.** Setting $R_{\text{in}} = R_{\text{out}}$ drops $50\%$ of the sensor voltage; instrumentation interfaces maximize voltage transfer ($R_{\text{in}} \gg R_{\text{out}}$).
9. **Omitting flyback diodes on inductive DC loads.** Switching a relay, brake, or solenoid off without an anti-parallel diode causes $L\,di/dt$ spikes that destroy the driver MOSFET.
10. **Wiring a PNP (sourcing) sensor to a sourcing PLC input.** Sourcing sensors must pair with sinking inputs, and sinking (NPN) sensors must pair with sourcing inputs.
11. **Relying on a software E-stop.** Safety interlocks and emergency stops must break actuator power in hardware (safety relay or Safe Torque Off), independent of CPU firmware.
12. **Treating $U > U_{\text{RM}}$ as automatically unschedulable.** The Liu-Layland bound $n(2^{1/n}-1)$ is a *sufficient* condition, not a necessary one; tasks with $U_{\text{RM}} < U \le 1$ may still meet deadlines and must be checked by exact response-time analysis, while $U > 1$ is strictly impossible.

---

## Appendix C. Source Index and Figure Specifications

### Reference mapping

| Source | Chapters / sections used | Sections in this pack |
|---|---|---|
| W. Bolton, *Mechatronics* (7th ed., Pearson, 2019) | Ch. 1 (Mechatronic systems), Ch. 7 (Mechanical actuation systems), Ch. 8 (Electrical interfacing), Ch. 12 (System models & dynamics), Ch. 21 (Design & mechatronics) | Sections 1, 2, 3, 4, 5, 6, 7 |
| D.G. Alciatore & M.B. Histand, *Introduction to Mechatronics and Measurement Systems* (5th ed., McGraw-Hill, 2019) | Ch. 1 (Introduction), Ch. 7 (Microcontrollers & interrupts), Ch. 8 (Data acquisition & loading), Ch. 9 (Sensors & actuators interfacing), Ch. 10 (Mechatronic systems) | Sections 1, 2, 3, 6, 7 |
| S. Cetinkunt, *Mechatronics with Experiments* (2nd ed., Wiley, 2015) | Ch. 1 (Introduction & V-model), Ch. 2 (Mechanical components, inertia reflection & friction), Ch. 7 (Motion control bandwidth, resonance & backlash), Ch. 9 (Real-time embedded control) | Sections 1, 2, 3, 4, 5, 7 |
| R.H. Bishop (Ed.), *Mechatronics: An Introduction* (CRC Press, 2006) | Ch. 1 (Mechatronic design), Ch. 5 (Real-time interfacing & cascaded loops) | Sections 1, 2, 7 |
| CHED Memorandum Order No. 97, Series of 2017 | BSME Program curriculum (Mechatronics Engineering) | Front matter, scope |

### Figure manifest (`Images/`)

| Figure file | Section | Description | Basis |
|---|---|---|---|
| `mechatronic-arch-01-system-loop.webp` | Section 1.2 | Canonical 8-stage mechatronic closed-loop architecture across digital, power/mechanical, and sensing domains | Bolton Ch. 1; Alciatore & Histand Ch. 1 |
| `mechatronic-arch-02-bandwidth-hierarchy.webp` | Section 2.2 | Nested control-loop frequency separation map and zero-order hold phase lag vs. sampling ratio | Cetinkunt Ch. 7 |
| `mechatronic-arch-03-inertia-matching.webp` | Section 3.2 | Gearbox reflection schematic and normalized load acceleration curve peaking at $N = N_{\text{opt}}$ | Cetinkunt Ch. 2 |
| `mechatronic-arch-04-rotary-linear-drives.webp` | Section 4.3 | Side-by-side kinematic schematics and governing equations for screws, timing belts, and rack-and-pinion drives | Bolton Ch. 7; Cetinkunt Ch. 2 |
| `mechatronic-arch-05-backlash-stribeck.webp` | Section 5.3 | Two-panel plot of mechanical backlash hysteresis ($2b$) and Stribeck friction curve ($F_s$, $F_c$, negative slope) | Cetinkunt Ch. 2, Ch. 7 |
| `mechatronic-arch-06-electrical-interfacing.webp` | Section 6.3 | Isolated low-side inductive actuator interface with optocoupler barrier, MOSFET switch, flyback diode, and star grounding | Alciatore & Histand Ch. 9; Bolton Ch. 8 |
| `mechatronic-arch-07-realtime-timing.webp` | Section 7.3 | Preemptive Rate-Monotonic execution timeline for the 3-task controller in Worked Example 8 | Cetinkunt Ch. 9 |
