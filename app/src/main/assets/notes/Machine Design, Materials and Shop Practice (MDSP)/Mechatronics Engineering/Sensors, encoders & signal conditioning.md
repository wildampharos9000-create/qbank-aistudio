---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Mechatronics Engineering
topic: "Sensors, encoders & signal conditioning"
subtopic:
  - "Position, force & proximity sensors"
  - "Signal conditioning, ADC & sampling"
concepts:
  - static sensor characteristics including range, span, sensitivity, resolution, accuracy, precision, nonlinearity, hysteresis, deadband, and thermal drift
  - dynamic sensor response including first-order time constant and second-order natural frequency, damping ratio, and flat passband
  - root-sum-square (RSS) combined measurement uncertainty
  - incremental optical and magnetic encoders, quadrature channels A, B, and Z, 4x edge decoding, RS-422 differential line drivers, and homing
  - absolute encoders, single-bit Gray code adjacency, binary-to-Gray and Gray-to-binary conversion, resolvers, and LVDTs
  - digital velocity estimation via M-method, T-method, and hybrid M/T-method
  - foil and semiconductor strain gauges, gauge factor derivation, and quarter-, half-, and full-bridge Wheatstone circuits with thermal compensation
  - industrial load cells (mV/V rated output) and 45-degree shaft torque rosettes
  - non-contact proximity switches including inductive (eddy-current material factors), capacitive, Hall-effect, photoelectric, and temperature-compensated ultrasonic time-of-flight sensors
  - 2D industrial machine vision pinhole model, lens focal length, field of view, and spatial pixel resolution
  - three-op-amp instrumentation amplifiers, single-resistor gain setting, and common-mode rejection ratio (CMRR)
  - passive RC and active Butterworth anti-aliasing filters, Sallen-Key topology, and filter order sizing
  - industrial 4-20 mA current loops, live-zero fault diagnostics, shunt resistor scaling, and loop compliance voltage
  - Nyquist-Shannon sampling theorem, aliasing frequency folding, uniform ADC quantization noise, SQNR, ENOB, oversampling, and SAR vs. sigma-delta vs. dual-slope vs. flash ADC architectures
sources:
  - "W. Bolton, Mechatronics: Electronic Control Systems in Mechanical and Electrical Engineering (7th ed., Pearson, 2019), Ch. 2, 3, and 4"
  - "D.G. Alciatore & M.B. Histand, Introduction to Mechatronics and Measurement Systems (5th ed., McGraw-Hill, 2019), Ch. 5, 8, and 9"
  - "S. Cetinkunt, Mechatronics with Experiments (2nd ed., Wiley, 2015), Ch. 3, 5, and 6"
  - "E.O. Doebelin & D.N. Manik, Measurement Systems: Application and Design (6th ed., McGraw-Hill, 2011), Ch. 3, 4, and 10"
  - "CHED Memorandum Order No. 97, Series of 2017 (Policies, Standards and Guidelines for the BSME Program)"
status: unread
board-subject: MD
tags:
  - mechatronics
  - sensors
  - encoders
  - signal-conditioning
  - adc
  - reading-pack
semester: 4th Year - 1st Semester
needs:
  - "[[Mechatronic architecture & interfacing]]"
---

# Sensors, encoders & signal conditioning

> [!abstract] Overview
> - **Section 1** defines static sensor metrics (span, sensitivity, nonlinearity, hysteresis, deadband, and drift), root-sum-square (RSS) uncertainty budgets, and first- and second-order dynamic sensor response (Worked Example 1).
> - **Section 2** covers rotary and linear motion feedback: incremental quadrature encoders ($1\times$, $2\times$, and $4\times$ decoding), M-method vs. T-method velocity estimation, Gray-code absolute encoders, resolvers, and LVDTs (Worked Examples 2 and 3).
> - **Section 3** derives foil strain-gauge physics, quarter-, half-, and full-bridge Wheatstone circuits, thermal compensation, and bending-beam load-cell design in $\text{mV/V}$ (Worked Example 4).
> - **Section 4** compares industrial non-contact proximity switches (inductive, capacitive, Hall-effect, photoelectric, ultrasonic time-of-flight) and develops 2D machine-vision pinhole lens and pixel-resolution sizing (Worked Example 5).
> - **Section 5** designs analog signal-conditioning stages: three-op-amp instrumentation amplifiers, CMRR error bounds, active Butterworth anti-aliasing filters, and 4-20 mA current-loop compliance checks (Worked Examples 6 and 7).
> - **Section 6** covers sampling theory, aliasing frequency folding, uniform ADC quantization noise, SQNR, ENOB, oversampling, and major ADC architectures (Worked Example 8).
> - **Section 7** synthesizes sensor selection, shielding and grounding rules, and an end-to-end measurement-chain signal budget.
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** Standard undergraduate mechatronics and instrumentation texts cited by chapter: W. Bolton, *Mechatronics: Electronic Control Systems in Mechanical and Electrical Engineering* (7th ed., Pearson, 2019), cited as *(Bolton Ch. n)*; D.G. Alciatore and M.B. Histand, *Introduction to Mechatronics and Measurement Systems* (5th ed., McGraw-Hill, 2019), cited as *(Alciatore & Histand Ch. n)*; S. Cetinkunt, *Mechatronics with Experiments* (2nd ed., Wiley, 2015), cited as *(Cetinkunt Ch. n)*; E.O. Doebelin and D.N. Manik, *Measurement Systems: Application and Design* (6th ed., McGraw-Hill, 2011), cited as *(Doebelin & Manik Ch. n)*; and *CHED Memorandum Order No. 97, Series of 2017* (BSME curriculum).

**How to read this pack.** This pack zooms into Stages 1, 2, and 3 of the 8-stage closed-loop architecture established in [[Mechatronic architecture & interfacing]]. Sections 1 through 4 examine how physical quantities (displacement, velocity, force, and presence) become electrical signals. Sections 5 and 6 cover the analog conditioning and digital conversion required before the controller reads a number into memory. Section 7 ties the entire measurement chain into a single selection and error-budget framework.

**Assumed background.** The 8-stage closed-loop signal chain, resistive voltage-loading error, sinking vs. sourcing 24 V digital I/O, and basic ADC step size ($\Delta V = V_{\text{ref}}/2^n$) from [[Mechatronic architecture & interfacing]]; op-amp fundamentals and passive RC circuits from [[Electronics & instrumentation devices]]; cantilever beam bending stress ($\sigma = Mc/I$) from [[Mechanics of Deformable Bodies]].

## 1. Static and dynamic sensor performance characteristics

Bolt a strain-gauge pressure transducer into the manifold of a hydraulic press. The datasheet prints a tidy headline number: "0 to 10 MPa, 0.25% accuracy." In operation, the press oil warms from $25\ ^\circ\text{C}$ to $45\ ^\circ\text{C}$, the ram cycles up and down every two seconds, and the controller must hold clamping pressure within $\pm 0.05\ \text{MPa}$. Before selecting any sensor or writing control code, an engineer must separate what a sensor reports under slow, steady calibration (**static characteristics**) from how faithfully it tracks rapid transients (**dynamic characteristics**) *(Bolton Ch. 2; Doebelin & Manik Ch. 3)*.

### 1.1 Static performance metrics

Static calibration applies known, steady reference inputs across the sensor's operating range in both increasing (upscale) and decreasing (downscale) directions while recording the electrical output. Every term on an industrial datasheet describes a specific geometric feature of that calibration curve *(Bolton Ch. 2; Alciatore & Histand Ch. 9)*:

> [!info] Static sensitivity ($K$)
> **Static sensitivity** is the slope of the sensor's steady-state input-output calibration curve, defined as the change in output $\Delta y$ divided by the change in input measurand $\Delta x$.
>
> A linear sensor has constant sensitivity across its full span; a nonlinear sensor (such as a thermistor or orifice flowmeter) has a local sensitivity $K = dy/dx$ that varies with the operating point.
>
> Formula: $K = \frac{\Delta y}{\Delta x}$
>
> Units: output unit per input unit (for example, $\text{mV/MPa}$, $\text{mV/N}$, or $\text{counts/mm}$)
>
> *(Bolton Ch. 2; Doebelin & Manik Ch. 3)*

- **Range and span:** the **range** states the minimum and maximum measurand limits (for example, $-20\ ^\circ\text{C}$ to $120\ ^\circ\text{C}$), whereas the **span** (also called **full scale**, FS) is their algebraic difference ($120 - (-20) = 140\ ^\circ\text{C}$).
- **Resolution:** the smallest increment in the input measurand that produces a detectable change in the output. Analog wire-wound potentiometers are limited by turn spacing, whereas digital encoders and ADCs are limited by 1 count or 1 LSB.
- **Accuracy vs. precision:** **accuracy** is closeness to the true physical value (limited by systematic bias and calibration error), whereas **precision** (or **repeatability**) is closeness among repeated readings of the same input taken under identical conditions from the same direction. A sensor can be tightly repeatable yet inaccurate if its zero offset has drifted.
- **Nonlinearity:** the maximum vertical deviation of the actual calibration curve from a reference straight line, usually expressed as a percentage of full-scale output ($\%\ \text{FS}$). Manufacturers specify either **end-point linearity** (line joining zero and full-scale points) or **independent linearity** (best-fit line minimizing maximum error; typically half the end-point percentage).
- **Hysteresis:** the maximum difference in output for the same input value when approached from opposite directions (upscale loading vs. downscale unloading), caused by internal mechanical friction, magnetic remanence, or elastic creep.
- **Deadband (dead space):** the band of input values near zero (or upon direction reversal) over which the sensor produces zero output change.
- **Zero drift and sensitivity drift:** unwanted shift of the zero intercept or slope with ambient temperature, supply voltage, or age, usually specified in $\%\ \text{FS}/{}^\circ\text{C}$.

> [!tip] Quick fact
> Most industrial sensor datasheets express nonlinearity, hysteresis, and repeatability as a percentage of **full scale (% FS)** rather than percentage of reading. A $0.5\%\ \text{FS}$ error on a $10\ \text{MPa}$ sensor equals $\pm 0.05\ \text{MPa}$ everywhere, which is $0.5\%$ of reading at $10\ \text{MPa}$ but a $5\%$ relative error when measuring $1\ \text{MPa}$ *(Bolton Ch. 2)*.

### 1.2 Dynamic response of first-order and second-order sensors

A sensor whose static calibration is accurate to $0.1\%\ \text{FS}$ can still produce large errors if the physical quantity changes faster than the sensor's internal energy storage can follow. Two lumped-parameter models cover almost all industrial transducers *(Doebelin & Manik Ch. 3; Alciatore & Histand Ch. 9)*:

1. **First-order sensors (single energy storage element):** temperature probes such as RTDs and thermocouples store thermal energy in their metal sheath and exchange heat through convective film resistance. Subjected to a step change from $T_0$ to $T_\infty$, the indicated temperature follows an exponential approach governed by the **time constant** $\tau$:

$$T(t) = T_0 + (T_\infty - T_0)\left(1 - e^{-t/\tau}\right)$$

At $t = \tau$, the sensor reaches $63.2\%$ of the step; at $t = 3\tau$, it reaches $95.0\%$; at $t = 5\tau$, it reaches $99.3\%$. For sinusoidal inputs of angular frequency $\omega$, the amplitude ratio is $|G(j\omega)| = 1/\sqrt{1 + (\omega\tau)^2}$, so the $-3\ \text{dB}$ corner frequency is $f_c = 1/(2\pi\tau)$.

2. **Second-order sensors (two energy storage elements):** accelerometers, diaphragm pressure transducers, and force cells combine a seismic mass $m$, an elastic spring $k$, and viscous damping $c$. Their response is governed by the undamped natural frequency $\omega_n = \sqrt{k/m}$ (or $f_n = \omega_n / 2\pi$) and damping ratio $\zeta = c / (2\sqrt{km})$. Under sinusoidal excitation at frequency ratio $r = f / f_n$, the magnitude ratio is:

$$|G(j\omega)| = \frac{1}{\sqrt{(1 - r^2)^2 + (2\zeta r)^2}}$$

To measure dynamic vibration without amplitude distortion, the sensor must operate in its **flat passband** well below resonance. A piezoelectric accelerometer has very low internal damping ($\zeta \approx 0.01\text{ to }0.15$) and exhibits a sharp resonant peak near $f = f_n$; keeping the measured frequency at $f \le 0.2\,f_n$ limits amplitude distortion to under $4.2\%$. Oil-damped or MEMS accelerometers designed near $\zeta \approx 0.65\text{ to }0.70$ extend the flat magnitude passband up to roughly $f \approx 0.5\,f_n$ with nearly linear phase lag *(Doebelin & Manik Ch. 3; Cetinkunt Ch. 5)*.

![[sensors-cond-01-static-dynamic.webp|480]]
*Static calibration errors (nonlinearity, hysteresis, and deadband) and second-order dynamic frequency response showing the flat passband below resonance. Drawn from Bolton Ch. 2 and Doebelin & Manik Ch. 3.*

### 1.3 Combined measurement uncertainty (RSS error budget)

When several independent error sources act on a measurement simultaneously, summing their absolute magnitudes gives the pessimistic **worst-case bound** ($e_{\text{wc}} = \sum |e_i|$). Because independent random and calibration errors rarely hit their maximum values in the same direction at the same instant, engineering practice combines them by the **root-sum-square (RSS)** method *(Alciatore & Histand Ch. 9; Doebelin & Manik Ch. 3)*:

$$e_{\text{RSS}} = \sqrt{e_1^2 + e_2^2 + \dots + e_m^2}$$

> [!example] Worked Example 1. Static RSS error budget and first-order RTD step response
> A hydraulic pressure transducer rated for $0\text{ to }10.0\ \text{MPa}$ has the following datasheet specifications: nonlinearity $\pm 0.25\%\ \text{FS}$, hysteresis $\pm 0.15\%\ \text{FS}$, repeatability $\pm 0.10\%\ \text{FS}$, and thermal drift $\pm 0.015\%\ \text{FS}/{}^\circ\text{C}$. The sensor is calibrated at $25\ ^\circ\text{C}$ and operates in oil at $45\ ^\circ\text{C}$.
> (a) Find the combined RSS accuracy and worst-case error in $\text{MPa}$ and $\% \text{FS}$.
> (b) A sheathed Pt100 RTD monitoring the same manifold has a first-order time constant $\tau = 4.0\ \text{s}$. If oil temperature steps suddenly from $25\ ^\circ\text{C}$ to $125\ ^\circ\text{C}$, find the indicated temperature after $6.0\ \text{s}$ and the time needed to reach $98\%$ of the step.
>
> **Basis:** Independent static error sources combined by RSS; lumped first-order thermal model.
>
> **Step 1: Convert each static error to MPa.**
> $$e_{\text{nl}} = 0.0025 \times 10.0\ \text{MPa} = 0.0250\ \text{MPa}$$
> $$e_{\text{hys}} = 0.0015 \times 10.0\ \text{MPa} = 0.0150\ \text{MPa}$$
> $$e_{\text{rep}} = 0.0010 \times 10.0\ \text{MPa} = 0.0100\ \text{MPa}$$
> $$e_{\text{th}} = 0.00015\ ({}^\circ\text{C})^{-1} \times 10.0\ \text{MPa} \times (45 - 25)\ {}^\circ\text{C} = 0.0300\ \text{MPa}$$
>
> **Step 2: Compute RSS and worst-case combined errors.**
> $$e_{\text{RSS}} = \sqrt{0.0250^2 + 0.0150^2 + 0.0100^2 + 0.0300^2} = \sqrt{0.00185}\ \text{MPa} = 0.0430\ \text{MPa}\ (0.430\%\ \text{FS})$$
> $$e_{\text{wc}} = 0.0250 + 0.0150 + 0.0100 + 0.0300 = 0.0800\ \text{MPa}\ (0.800\%\ \text{FS})$$
>
> **Step 3: Evaluate the first-order RTD step response at $t = 6.0\ \text{s}$.**
> $$T(6.0\ \text{s}) = 25\ ^\circ\text{C} + (125 - 25)\ {}^\circ\text{C}\left(1 - e^{-6.0 / 4.0}\right) = 25 + 100(1 - 0.2231) = 102.69\ ^\circ\text{C}$$
>
> **Step 4: Find the $98\%$ settling time.**
> $$1 - e^{-t_{98}/\tau} = 0.98 \implies e^{-t_{98}/\tau} = 0.02$$
> $$t_{98} = -\tau \ln(0.02) = -(4.0\ \text{s})(-3.9120) = 15.65\ \text{s}$$
>
> > [!success] Answer
> > (a) Combined RSS error is $\pm 0.0430\ \text{MPa}$ ($\pm 0.430\%\ \text{FS}$); worst-case error is $\pm 0.0800\ \text{MPa}$ ($\pm 0.800\%\ \text{FS}$).
> > (b) The RTD reads $102.69\ ^\circ\text{C}$ at $t = 6.0\ \text{s}$ and requires $15.65\ \text{s}$ to reach $98\%$ of the step.

## 2. Rotary and linear encoders, resolvers, and velocity estimation

Remove the rear end-bell of an industrial AC servomotor and you will find a compact aluminum cylinder coupled directly to the rotor tail shaft. Inside sits an etched glass or stainless-steel code disk spinning between an infrared LED and a photodiode array. Without this feedback device, the drive electronics have no way of knowing shaft angle or speed, and the closed-loop axis from [[Mechatronic architecture & interfacing]] reverts to open-loop motion *(Bolton Ch. 2; Cetinkunt Ch. 5)*.

### 2.1 Incremental optical and magnetic encoders

An **incremental encoder** outputs a continuous train of digital pulses as the shaft rotates, rather than a unique binary word for each angle. It carries three output channels *(Alciatore & Histand Ch. 9; Cetinkunt Ch. 5)*:

- **Channel A and Channel B (quadrature pair):** two square-wave tracks with $N_{\text{PPR}}$ cycles (pulses) per revolution, offset mechanically by one-quarter of a slot pitch ($90^\circ$ electrical phase shift). When the shaft rotates clockwise (CW), Channel A leads Channel B by $90^\circ$; when it reverses counter-clockwise (CCW), Channel B leads Channel A by $90^\circ$.
- **Channel Z (index or marker):** a single narrow pulse emitted once per mechanical revolution. Because an incremental encoder loses its position count whenever power drops, the machine must execute a **homing sequence** on startup (driving slowly until a home limit switch trips, then creeping to the next Z pulse to lock an exact mechanical zero).

> [!info] Quadrature decoding ($1\times$, $2\times$, and $4\times$)
> **Quadrature decoding** is the hardware state-machine logic inside a microcontroller timer or motion-control IC that counts edges on Channels A and B and determines rotation direction from their phase order.
>
> Counting only rising edges of A yields $1\times$ resolution ($\text{CPR} = \text{PPR}$); counting rising and falling edges of A yields $2\times$ ($\text{CPR} = 2\,\text{PPR}$); counting both rising and falling edges of both A and B yields $4\times$ resolution ($\text{CPR} = 4\,\text{PPR}$).
>
> Formula: $\Delta\theta = \frac{360^\circ}{\text{CPR}} = \frac{360^\circ}{4 \cdot \text{PPR}}$ (for $4\times$ decoding)
>
> Units: degrees or radians per count
>
> *(Cetinkunt Ch. 5; Alciatore & Histand Ch. 9)*

Two electrical constraints govern incremental encoders in industrial cabinets:

1. **Maximum pulse frequency:** at maximum shaft speed $N_{\max}$ (in $\text{rpm}$), each channel toggles at $f_{\text{ch}} = \text{PPR} \cdot N_{\max} / 60$ (in $\text{Hz}$), while the $4\times$ quadrature counter must process $f_{\text{edge}} = 4\,f_{\text{ch}}$ edges per second. Exceeding either the encoder's optical bandwidth or the controller's hardware counter limit drops pulses permanently and drifts axis position.
2. **Differential line drivers (RS-422):** single-ended $5\ \text{V}$ encoder wires pick up severe switching noise from adjacent PWM motor cables beyond about $2\text{ m}$. Industrial encoders therefore transmit complementary pairs ($A, \bar{A}, B, \bar{B}, Z, \bar{Z}$) over twisted-pair shielded cable; the receiver subtracts $\bar{A}$ from $A$, canceling common-mode electromagnetic interference across cable runs up to $30\text{ m}$ or more *(Cetinkunt Ch. 5)*.

> [!tip] Quick fact
> Optical encoders offer the highest resolution (up to $10{,}000\text{ PPR}$ and beyond) for clean CNC and robotics environments, whereas **magnetic encoders** (a magnetized ring read by Hall or magnetoresistive elements) survive oil mist, dust, and heavy mechanical shock at moderate resolution *(Bolton Ch. 2)*.

### 2.2 Absolute encoders and Gray code

An **absolute encoder** prints $n$ concentric binary tracks on its disk (giving $2^n$ unique angular sectors per revolution), so the controller knows the exact shaft angle immediately at power-up with no homing move. **Multi-turn absolute encoders** couple the main disk to internal gear-reduced counting disks or a battery-backed/Wiegand revolution counter to track both angle and total turns (for example, 12-bit single-turn + 12-bit multi-turn = 24 bits) *(Bolton Ch. 2; Cetinkunt Ch. 5)*.

If an absolute disk used natural binary code, moving from sector 7 (`0111`) to sector 8 (`1000`) would require all four optical tracks to switch simultaneously. Microscopic mechanical misalignment causes the four bits to flip at slightly different angles, momentarily outputting false angles such as `1111` (sector 15) or `0000` (sector 0). Absolute encoders eliminate this hazard by encoding the disk in **Gray code**, a cyclic binary sequence in which **adjacent sectors differ by exactly one bit** *(Alciatore & Histand Ch. 9)*.

Converting between $n$-bit natural binary ($b_{n-1}\dots b_1 b_0$, MSB first) and Gray code ($g_{n-1}\dots g_1 g_0$) uses bitwise exclusive-OR ($\oplus$):

- **Binary to Gray:** $g_{n-1} = b_{n-1}$, and $g_i = b_{i+1} \oplus b_i$ for $i = n-2$ down to $0$ (compactly, $G = B \oplus (B \gg 1)$).
- **Gray to Binary:** $b_{n-1} = g_{n-1}$, and $b_i = b_{i+1} \oplus g_i$ for $i = n-2$ down to $0$ (each binary bit equals the XOR of the previous binary bit and the current Gray bit).

Modern high-resolution absolute encoders transmit their multi-bit word serially over **SSI (Synchronous Serial Interface)** or **BiSS-C** (differential clock and data pairs) rather than wiring 16 to 24 parallel conductors *(Cetinkunt Ch. 5)*.

![[sensors-cond-02-encoders-quadrature.webp|480]]
*Quadrature encoder channels A, B, and Z with 4x edge decoding and a 4-bit absolute Gray code disk showing single-bit adjacency between neighboring sectors. Drawn from Bolton Ch. 2 and Cetinkunt Ch. 5.*

### 2.3 Resolvers and LVDTs

Where optical glass disks would shatter or fog (aircraft actuators, traction motors in electric vehicles, steel-mill rolls, and high-temperature turbines), designers turn to magnetic inductive transducers *(Bolton Ch. 2; Doebelin & Manik Ch. 4)*:

- **Resolver:** a miniature rotary transformer with one rotor excitation winding driven by a high-frequency AC carrier $V_{\text{ref}} = V_0 \sin(\omega_c t)$ (typically $2\text{ to }10\ \text{kHz}$) and two stator windings spaced $90^\circ$ apart. The stator outputs are amplitude-modulated sine and cosine signals: $V_{\sin} = k V_0 \sin\theta \sin(\omega_c t)$ and $V_{\cos} = k V_0 \cos\theta \sin(\omega_c t)$. A **Resolver-to-Digital Converter (RDC)** extracts $\theta = \operatorname{atan2}(V_{\sin}, V_{\cos})$ continuously, yielding durable, brushless absolute position feedback up to $150\ ^\circ\text{C}$ and heavy shock.
- **LVDT (Linear Variable Differential Transformer):** a cylindrical housing containing one center primary coil and two identical outer secondary coils wired in series opposition, with a movable ferromagnetic core sliding friction-free inside the bore. At the center null position, the two secondary voltages cancel ($V_{\text{out}} = 0$). Moving the core left or right increases flux coupling to one secondary over the other, producing an AC amplitude proportional to displacement $x$ whose **phase flips by $180^\circ$** across null. A **phase-sensitive demodulator** converts that amplitude and phase into a bipolar DC voltage indicating both magnitude and direction *(Alciatore & Histand Ch. 9; Doebelin & Manik Ch. 4)*.

### 2.4 Digital velocity estimation from encoders

Controllers need shaft velocity $\omega$ for damping and inner velocity loops, as shown in [[Mechatronic architecture & interfacing]]. Computing $\omega$ from discrete encoder pulses uses one of three methods *(Cetinkunt Ch. 5)*:

1. **M-method (fixed-time pulse counting):** count the number of quadrature edges $M$ arriving during a fixed sampling window $T_s$. The speed in $\text{rpm}$ is $N_M = \frac{60\,M}{\text{CPR} \cdot T_s}$. Because the count can be off by $\pm 1$ edge, the quantization error is $\Delta N_M = \frac{60}{\text{CPR} \cdot T_s}$, which is small at high speeds but becomes severe at low speeds (where $M$ is small).
2. **T-method (fixed-displacement period timing):** measure the elapsed time between consecutive encoder edges by counting ticks $m$ of a fast internal clock of frequency $f_{\text{clk}}$ (typically $1\text{ to }100\ \text{MHz}$). For one quadrature edge interval, $N_T = \frac{60\,f_{\text{clk}}}{\text{CPR} \cdot m}$ with relative error $\approx 1/m$. This gives high precision at low speeds but degrades at high speeds (where $m$ shrinks).
3. **M/T-method (hybrid):** starts at an encoder edge, counts $M$ edges over at least one nominal period $T_s$, and stops on the next encoder edge while timing the exact elapsed duration $T_{\text{exact}} = m / f_{\text{clk}}$. The resulting speed $N_{M/T} = \frac{60\,M\,f_{\text{clk}}}{\text{CPR} \cdot m}$ maintains high accuracy across the entire speed range.

> [!example] Worked Example 2. Incremental encoder resolution, max frequency, and velocity estimation
> A servomotor carries a $1024\text{ PPR}$ incremental optical encoder read by a $4\times$ quadrature hardware counter.
> (a) Compute the angular resolution in degrees and arcminutes per count.
> (b) At a maximum motor speed of $3000\ \text{rpm}$, find the single-channel frequency $f_{\text{ch}}$ and the $4\times$ edge rate $f_{\text{edge}}$.
> (c) At a slow creep speed of $15\ \text{rpm}$, compare the velocity quantization error of the M-method ($T_s = 10\ \text{ms}$) against the T-method using a $10\ \text{MHz}$ timer clock over one quadrature edge interval.
>
> **Basis:** Standard $4\times$ quadrature decoding; $\pm 1$ count quantization bound for M- and T-methods.
>
> **Step 1: Compute counts per revolution and angular resolution.**
> $$\text{CPR} = 4 \times 1024 = 4096\ \text{counts/rev}$$
> $$\Delta\theta = \frac{360^\circ}{4096\ \text{counts}} = 0.08789^\circ/\text{count} = 0.08789 \times 60 = 5.273\ \text{arcmin/count}$$
>
> **Step 2: Compute maximum pulse and edge frequencies at $3000\ \text{rpm}$.**
> $$f_{\text{ch}} = \frac{\text{PPR} \cdot N_{\max}}{60} = \frac{1024 \times 3000}{60} = 51{,}200\ \text{Hz} = 51.20\ \text{kHz}$$
> $$f_{\text{edge}} = 4\,f_{\text{ch}} = 4 \times 51.20\ \text{kHz} = 204.80\ \text{kHz}\ (\text{edges/s})$$
>
> **Step 3: Evaluate M-method quantization error at $15\ \text{rpm}$ and $T_s = 0.010\ \text{s}$.**
> $$\Delta N_M = \frac{60}{\text{CPR} \cdot T_s} = \frac{60}{4096 \times 0.010\ \text{s}} = 1.4648\ \text{rpm}$$
> $$\text{Relative error}_M = \frac{1.4648}{15.0} \times 100\% = 9.77\%$$
>
> **Step 4: Evaluate T-method quantization error at $15\ \text{rpm}$ and $f_{\text{clk}} = 10\ \text{MHz}$.**
> $$f_{\text{edge,low}} = \frac{4096 \times 15.0}{60} = 1024.0\ \text{edges/s}$$
> $$T_{\text{edge}} = \frac{1}{1024.0\ \text{Hz}} = 976.56\ \mu\text{s}$$
> $$m = f_{\text{clk}} \cdot T_{\text{edge}} = (10 \times 10^6\ \text{Hz})(976.56 \times 10^{-6}\ \text{s}) = 9765.6\ \text{clock ticks}$$
> $$\text{Relative error}_T \approx \frac{1}{m} \times 100\% = \frac{1}{9765.6} \times 100\% = 0.0102\%$$
>
> > [!success] Answer
> > (a) $0.08789^\circ/\text{count}$ ($5.273\ \text{arcmin/count}$).
> > (b) $f_{\text{ch}} = 51.20\ \text{kHz}$; $f_{\text{edge}} = 204.80\ \text{kHz}$.
> > (c) At $15\ \text{rpm}$, the M-method suffers a $9.77\%$ quantization error ($\pm 1.46\ \text{rpm}$), whereas the T-method reduces quantization error to $0.0102\%$.

> [!example] Worked Example 3. 12-bit absolute encoder resolution and Gray-to-binary decoding
> A robotic joint uses a 12-bit single-turn absolute Gray-code encoder. At power-up, the SSI register returns the 12-bit Gray word `101101001101`. Find the encoder's angular resolution and the shaft angle in degrees.
>
> **Basis:** Standard reflected binary Gray code; $0^\circ$ corresponds to sector `0`.
>
> **Step 1: Compute total sectors and angular resolution.**
> $$N_{\text{pos}} = 2^{12} = 4096\ \text{sectors}$$
> $$\Delta\theta = \frac{360^\circ}{4096} = 0.08789^\circ\ (5.273\ \text{arcmin})$$
>
> **Step 2: Convert Gray `101101001101` to natural binary bit by bit ($b_{11} = g_{11}$, then $b_i = b_{i+1} \oplus g_i$).**
> - $b_{11} = 1$
> - $b_{10} = 1 \oplus 0 = 1$
> - $b_9 = 1 \oplus 1 = 0$
> - $b_8 = 0 \oplus 1 = 1$
> - $b_7 = 1 \oplus 0 = 1$
> - $b_6 = 1 \oplus 1 = 0$
> - $b_5 = 0 \oplus 0 = 0$
> - $b_4 = 0 \oplus 0 = 0$
> - $b_3 = 0 \oplus 1 = 1$
> - $b_2 = 1 \oplus 1 = 0$
> - $b_1 = 0 \oplus 0 = 0$
> - $b_0 = 0 \oplus 1 = 1$
>
> Natural binary word: `110110001001`$_2$.
>
> **Step 3: Convert binary to decimal and multiply by angular resolution.**
> $$\text{Decimal} = 2^{11} + 2^{10} + 2^8 + 2^7 + 2^3 + 2^0 = 2048 + 1024 + 256 + 128 + 8 + 1 = 3465$$
> $$\theta = 3465 \times \frac{360^\circ}{4096} = 304.541^\circ$$
>
> > [!success] Answer
> > Angular resolution is $0.08789^\circ$ ($5.273\ \text{arcmin}$), and the shaft angle is $304.541^\circ$ (sector 3465).

## 3. Strain gauges, load cells, and force/torque sensing

Look closely at the machined aluminum block inside a digital postal scale or an industrial crane load cell. Bonded onto its thinned web with a thin film of epoxy is a postage-stamp-sized polyimide carrier containing a back-and-forth etched foil pattern of constantan (copper-nickel alloy). When a load bends the metal block by a few micrometers, the bonded foil stretches with the metal surface and increases its electrical resistance by a few tenths of an ohm. Turning that tiny resistance change into a clean force measurement requires understanding both strain-gauge physics and Wheatstone bridge balancing *(Bolton Ch. 2; Alciatore & Histand Ch. 9)*.

### 3.1 Piezoresistive physics and gauge factor

A uniform conductor of length $L$, cross-sectional area $A$, and electrical resistivity $\rho$ has resistance $R = \rho L / A$. Taking the logarithmic differential under axial mechanical strain $\varepsilon = \Delta L / L$ (with transverse Poisson contraction $\Delta d / d = -\nu \varepsilon$, so $\Delta A / A = -2\nu \varepsilon$) yields the fundamental **gauge factor ($GF$)** relation *(Doebelin & Manik Ch. 4; Alciatore & Histand Ch. 9)*:

$$GF = \frac{\Delta R / R}{\varepsilon} = (1 + 2\nu) + \frac{\Delta\rho / \rho}{\varepsilon}$$

The geometric term $(1 + 2\nu)$ contributes roughly $1.6$ for metals ($\nu \approx 0.3$), and the intrinsic piezoresistive term $(\Delta\rho/\rho)/\varepsilon$ adds about $0.4$ for constantan foil for a combined $GF \approx 2.0\text{ to }2.1$ (standard nominal resistances are $120\ \Omega$ and $350\ \Omega$). Silicon **semiconductor strain gauges** have an enormous piezoresistive term, yielding $GF \approx 100\text{ to }150$, but they suffer from high nonlinearity and strong temperature sensitivity, making metallic foil gauges the standard choice for precision industrial load cells *(Bolton Ch. 2)*.

> [!info] Gauge factor ($GF$)
> **Gauge factor** is the dimensionless sensitivity of a strain gauge, equal to the fractional change in electrical resistance per unit mechanical strain.
>
> Formula: $GF = \frac{\Delta R / R}{\varepsilon}$, where $\varepsilon = \Delta L / L$ (often expressed in microstrain, $1\ \mu\varepsilon = 10^{-6}\ \text{m/m}$).
>
> Typical values: $GF \approx 2.0\text{ to }2.1$ for constantan foil; $GF \approx 100\text{ to }150$ for doped silicon semiconductor gauges.
>
> *(Bolton Ch. 2; Alciatore & Histand Ch. 9)*

### 3.2 Wheatstone bridge configurations and thermal compensation

A $350\ \Omega$ foil gauge strained to $1000\ \mu\varepsilon$ ($10^{-3}$) changes resistance by only $\Delta R = R \cdot GF \cdot \varepsilon \approx 0.70\ \Omega$ ($0.2\%$). Measuring that change directly with an ohmmeter is impractical because the tiny $\Delta R$ sits atop $350\ \Omega$ of baseline resistance and is easily swamped by thermal expansion of the metal substrate. Wiring the gauge into a balanced **Wheatstone bridge** excited by DC voltage $V_{\text{ex}}$ subtracts the baseline voltage cleanly so $V_{\text{out}} = 0$ at zero load *(Alciatore & Histand Ch. 9; Bolton Ch. 3)*:

$$V_{\text{out}} = V_{\text{ex}}\left(\frac{R_3}{R_3 + R_4} - \frac{R_2}{R_1 + R_2}\right)$$

For identical nominal resistances $R_1 = R_2 = R_3 = R_4 = R$ undergoing small fractional changes $\delta_i = \Delta R_i / R$, the linearized bridge output is:

$$V_{\text{out}} \approx \frac{V_{\text{ex}}}{4}\left(\delta_1 - \delta_2 + \delta_3 - \delta_4\right)$$

Notice the alternating signs: **opposite arms ($R_1, R_3$) add, whereas adjacent arms ($R_1, R_2$ or $R_3, R_4$) subtract.** That sign rule gives designers three standard bridge configurations *(Alciatore & Histand Ch. 9; Doebelin & Manik Ch. 4)*:

| Configuration | Active gauges & placement | Linearized output $V_{\text{out}}$ | Nonlinearity | Temperature compensation |
|---|---|---|---|---|
| **Quarter-bridge** | 1 active ($R_1$: $+\varepsilon$), 3 fixed precision resistors | $\frac{1}{4} V_{\text{ex}}\,GF\,\varepsilon$ | Nonlinear: exact $\frac{V_{\text{ex}}\,GF\,\varepsilon}{4 + 2\,GF\,\varepsilon}$ | None (unless 3-wire lead + dummy gauge) |
| **Half-bridge (bending)** | 2 active ($R_1$: $+\varepsilon$ top, $R_2$: $-\varepsilon$ bottom) | $\frac{1}{2} V_{\text{ex}}\,GF\,\varepsilon$ | Exact linear (equal $\pm\Delta R$) | Automatic (uniform $\Delta T$ cancels) |
| **Half-bridge (axial Poisson)** | 2 active ($R_1$: $+\varepsilon$ axial, $R_2$: $-\nu\varepsilon$ transverse) | $\frac{1 + \nu}{4} V_{\text{ex}}\,GF\,\varepsilon$ | Small nonlinearity | Automatic |
| **Full-bridge (bending)** | 4 active ($R_1, R_3$: $+\varepsilon$ top; $R_2, R_4$: $-\varepsilon$ bottom) | $V_{\text{ex}}\,GF\,\varepsilon$ | Exact linear | Automatic (also rejects axial tension) |

> [!tip] Quick fact
> In a bending full-bridge, any uniform temperature change adds the same $+\Delta R_T$ to all four arms, and any unwanted axial pull adds the same $+\Delta R_{\text{axial}}$ to all four arms; because $\delta_1 - \delta_2 + \delta_3 - \delta_4 = 0$ for equal shifts, both errors cancel automatically while pure bending produces $4\times$ the sensitivity of a quarter-bridge *(Alciatore & Histand Ch. 9)*.

![[sensors-cond-03-wheatstone-strain.webp|480]]
*Cantilever bending-beam full-bridge load cell schematic and normalized bridge output sensitivity versus mechanical strain for quarter-, half-, and full-bridge topologies. Drawn from Alciatore & Histand Ch. 9 and Bolton Ch. 3.*

### 3.3 Industrial load cells and shaft torque sensing

Commercial **load cells** (bending-beam, shear-beam, S-beam, and canister styles) house a temperature-compensated full bridge inside a sealed elastic body and specify their sensitivity as a **rated output in $\text{mV/V}$** (typically $2.0\ \text{mV/V}$ or $3.0\ \text{mV/V}$ at rated capacity). A $2.0\ \text{mV/V}$ load cell powered by $V_{\text{ex}} = 10\ \text{V}$ outputs $20.0\ \text{mV}$ at full rated load. Operating metallic load cells around $1000\ \mu\varepsilon$ at full load balances signal strength against infinite fatigue life ($>10^7$ cycles) *(Doebelin & Manik Ch. 4)*.

To measure **rotary shaft torque** $T$, four strain gauges are bonded at $\pm 45^\circ$ to the shaft axis (where pure torsion produces principal normal strains $\varepsilon_{45^\circ} = \pm \gamma / 2 = \pm \frac{T r}{2 G J_p}$). Wiring the two $+45^\circ$ tension gauges in opposite arms ($R_1, R_3$) and the two $-45^\circ$ compression gauges in the remaining arms ($R_2, R_4$) cancels both axial thrust and bending loads while delivering full-bridge torque sensitivity across slip rings or rotary telemetry *(Doebelin & Manik Ch. 4)*.

> [!example] Worked Example 4. Full-bridge bending-beam load cell design
> A rectangular aluminum cantilever load cell ($E = 70\ \text{GPa}$, width $b = 25\ \text{mm}$, thickness $h = 10\ \text{mm}$) carries a maximum vertical load $F_{\max} = 250\ \text{N}$ applied at distance $L = 120\ \text{mm}$ from the centerline of a full-bridge strain-gauge array ($GF = 2.05$, $V_{\text{ex}} = 10.0\ \text{V}$). Two gauges sit on the top surface ($+\varepsilon$) and two on the bottom surface ($-\varepsilon$).
> (a) Compute the bending stress $\sigma$ and surface strain $\varepsilon$ at full load.
> (b) Compute the full-bridge output voltage $V_{\text{out}}$ and the load cell's rated output in $\text{mV/V}$.
> (c) If only one active gauge were used in a quarter-bridge at the same strain, compute the exact vs. linearized output and the resulting percentage nonlinearity error.
>
> **Basis:** Euler-Bernoulli beam bending ($\sigma = Mc/I$); identical $350\ \Omega$ foil gauges; small-strain elasticity.
>
> **Step 1: Compute bending moment, second moment of area, stress, and strain.**
> $$M = F_{\max} L = (250\ \text{N})(0.120\ \text{m}) = 30.00\ \text{N}\cdot\text{m}$$
> $$I = \frac{b h^3}{12} = \frac{(0.025\ \text{m})(0.010\ \text{m})^3}{12} = 2.0833 \times 10^{-9}\ \text{m}^4$$
> $$\sigma = \frac{M c}{I} = \frac{(30.00\ \text{N}\cdot\text{m})(0.005\ \text{m})}{2.0833 \times 10^{-9}\ \text{m}^4} = 72.00 \times 10^6\ \text{Pa} = 72.00\ \text{MPa}$$
> $$\varepsilon = \frac{\sigma}{E} = \frac{72.00 \times 10^6\ \text{Pa}}{70 \times 10^9\ \text{Pa}} = 1.0286 \times 10^{-3} = 1028.6\ \mu\varepsilon$$
>
> **Step 2: Compute full-bridge output voltage and rated $\text{mV/V}$.**
> $$V_{\text{out,full}} = V_{\text{ex}} \cdot GF \cdot \varepsilon = (10.0\ \text{V})(2.05)(1.0286 \times 10^{-3}) = 0.021086\ \text{V} = 21.09\ \text{mV}$$
> $$\text{Rated output} = \frac{21.086\ \text{mV}}{10.0\ \text{V}} = 2.109\ \text{mV/V}$$
>
> **Step 3: Compare exact vs. linearized quarter-bridge output at $\varepsilon = 1028.6\ \mu\varepsilon$.**
> $$V_{\text{out,q,lin}} = \frac{1}{4} V_{\text{ex}} \cdot GF \cdot \varepsilon = \frac{21.086\ \text{mV}}{4} = 5.2714\ \text{mV}$$
> $$V_{\text{out,q,exact}} = \frac{V_{\text{ex}} \cdot GF \cdot \varepsilon}{4 + 2\,GF\,\varepsilon} = \frac{21.086\ \text{mV}}{4 + 2(2.05)(1.0286 \times 10^{-3})} = \frac{21.086\ \text{mV}}{4.004217} = 5.2659\ \text{mV}$$
> $$\text{Nonlinearity error} = \frac{|5.2659 - 5.2714|}{5.2714} \times 100\% = 0.105\%$$
>
> > [!success] Answer
> > (a) $\sigma = 72.00\ \text{MPa}$ and $\varepsilon = 1028.6\ \mu\varepsilon$.
> > (b) $V_{\text{out,full}} = 21.09\ \text{mV}$ (a rated output of $2.109\ \text{mV/V}$).
> > (c) A quarter-bridge outputs $5.2659\ \text{mV}$ (exact) vs. $5.2714\ \text{mV}$ (linearized); the inherent bridge nonlinearity is $0.105\%$.

## 4. Proximity, presence, optical, and machine-vision sensors

Watch bottles move down a high-speed filling conveyor at 300 units per minute. A mechanical micro-switch lever would fatigue, bounce, and jam within days. Automated lines therefore rely on solid-state **non-contact proximity switches** for presence detection and **optical / machine-vision sensors** for non-contact gauging and defect inspection *(Bolton Ch. 2; Cetinkunt Ch. 5)*.

### 4.1 Non-contact industrial proximity switches

Each proximity technology exploits a different physical field, which dictates what materials it detects and what distances it reaches *(Bolton Ch. 2; Cetinkunt Ch. 5)*:

- **Inductive proximity sensors:** an internal LC oscillator drives a high-frequency magnetic field out of a ferrite core at the sensor face. When a conductive metal target enters the field, induced **eddy currents** absorb oscillator energy; the resulting drop in oscillation amplitude trips a Schmitt trigger. Nominal sensing range $S_n$ ($1\text{ to }40\ \text{mm}$) is rated for standard **mild steel (Fe360)**; non-ferrous metals have lower magnetic permeability and require multiplying $S_n$ by a **material correction factor** (roughly $0.70$ for 304 stainless steel, $0.45$ for brass, $0.40$ for aluminum, and $0.35$ for copper).
- **Capacitive proximity sensors:** the sensing face forms one plate of an open capacitor whose capacitance rises whenever any material with dielectric constant $\varepsilon_r > 1$ enters its electric field. Capacitive switches detect metals, plastics, wood, powders, and liquids (even through thin non-metallic tank walls), though high humidity or dust buildup can cause false triggers.
- **Hall-effect and reed magnetic switches:** a Hall-effect IC produces a voltage $V_H \propto I B$ transverse to current flow in a magnetic field. Mounted on the outside of an aluminum pneumatic cylinder barrel, Hall or reed switches detect a permanent magnet ring on the internal piston to confirm stroke endpoints without piercing the pressure wall.
- **Ultrasonic time-of-flight (ToF) sensors:** emit a short ultrasonic burst ($40\text{ to }300\ \text{kHz}$) and time the round-trip echo $\Delta t$ to calculate target distance:

$$d = \frac{c\,\Delta t}{2}$$

Because the speed of sound in dry air varies with temperature $T$ (in ${}^\circ\text{C}$) as $c \approx 331.3 + 0.606\,T\ \text{m/s}$, uncompensated ultrasonic gauges drift by roughly $0.17\%/{}^\circ\text{C}$ and must include an onboard temperature sensor for millimeter accuracy. Ultrasonic sensors ignore target color and transparency (working well on clear glass bottles and liquid levels) but have a short **blind zone** right in front of the transducer face while the piezo crystal stops ringing *(Bolton Ch. 2)*.

### 4.2 Photoelectric sensors

Photoelectric switches detect objects over much longer ranges (millimeters to tens of meters) using modulated infrared or visible red LEDs (modulated at several $\text{kHz}$ so ambient sunlight does not blind the receiver) *(Bolton Ch. 2; Cetinkunt Ch. 5)*:

1. **Through-beam (opposed):** separate emitter and receiver facing each other. Highest reliability, longest range (up to $50\ \text{m}$), and highest **excess gain** for dusty or steamy factories, at the cost of wiring two units.
2. **Retro-reflective:** emitter and receiver share one housing and bounce light off a corner-cube prism reflector across the conveyor. Adding a **polarizing filter** rejects specular glare from shiny metal cans or shrink-wrap.
3. **Diffuse-reflective:** detects light scattered directly off the target itself. Simplest single-sided mounting, but sensing distance depends heavily on target color (black matte surfaces reflect poorly). **Background-suppression** diffuse sensors use internal optical triangulation to ignore bright machinery behind the target.

Most industrial proximity and photoelectric switches ship with $24\ \text{V DC}$ three-wire PNP (sourcing) or NPN (sinking) outputs; matching PNP sensors to sinking PLC inputs (and NPN sensors to sourcing inputs) follows the industrial I/O pairing rule in [[Mechatronic architecture & interfacing]].

### 4.3 Laser triangulation and 2D industrial machine vision

When a process requires micrometer-level non-contact profiling or defect inspection (checking solder joints, gear-tooth burrs, or bottle-cap alignment), factories deploy **laser triangulation** sensors or **2D CMOS/CCD machine-vision cameras** *(Cetinkunt Ch. 5)*.

In a 2D machine-vision station, the **thin-lens pinhole model** links lens focal length $f$, working distance $Z$ (lens to target), camera sensor horizontal width $W_s$, and horizontal **field of view ($\text{FOV}$)** by similar triangles:

$$\frac{W_s}{f} = \frac{\text{FOV}}{Z} \implies f = \frac{Z\,W_s}{\text{FOV}}$$

Dividing the field of view by the camera's horizontal pixel count $N_{\text{px}}$ gives the **spatial pixel resolution**:

$$\Delta x_{\text{px}} = \frac{\text{FOV}}{N_{\text{px}}}$$

> [!tip] Quick fact
> To inspect a minimum defect size reliably in 2D machine vision, design for at least **2 to 4 pixels across the smallest feature** (the spatial Nyquist floor is 2 pixels, and 3 to 4 pixels guarantees reliable edge thresholding under shop lighting variations) *(Cetinkunt Ch. 5)*.

![[sensors-cond-04-proximity-vision.webp|480]]
*Inductive proximity target-material reduction factors and 2D machine-vision pinhole geometry relating focal length, working distance, sensor width, and field of view. Drawn from Bolton Ch. 2 and Cetinkunt Ch. 5.*

> [!example] Worked Example 5. Ultrasonic time-of-flight compensation and 2D machine-vision sizing
> (a) An ultrasonic level sensor measures a round-trip echo time $\Delta t = 4.20\ \text{ms}$ inside a factory hall at $30\ ^\circ\text{C}$. Compute the true distance to the target and the measurement error if the controller assumes a fixed $20\ ^\circ\text{C}$ calibration.
> (b) A 2D vision station inspects stamped metal brackets across a horizontal field of view $\text{FOV} = 120\ \text{mm}$ from a working distance $Z = 450\ \text{mm}$ using a $1920 \times 1080$ CMOS camera whose sensor width is $W_s = 7.04\ \text{mm}$. Find the required lens focal length $f$, the spatial pixel resolution $\Delta x_{\text{px}}$, and how many pixels span a $0.25\ \text{mm}$ crack.
>
> **Basis:** Dry-air acoustic velocity $c = 331.3 + 0.606\,T\ \text{m/s}$; thin-lens pinhole approximation ($Z \gg f$).
>
> **Step 1: Compute sound speed at $30\ ^\circ\text{C}$ and $20\ ^\circ\text{C}$.**
> $$c(30\ ^\circ\text{C}) = 331.3 + 0.606(30) = 349.48\ \text{m/s}$$
> $$c(20\ ^\circ\text{C}) = 331.3 + 0.606(20) = 343.42\ \text{m/s}$$
>
> **Step 2: Compute true and uncompensated distances.**
> $$d_{\text{true}} = \frac{c(30\ ^\circ\text{C})\,\Delta t}{2} = \frac{(349.48\ \text{m/s})(4.20 \times 10^{-3}\ \text{s})}{2} = 0.73391\ \text{m} = 733.91\ \text{mm}$$
> $$d_{\text{uncomp}} = \frac{(343.42\ \text{m/s})(4.20 \times 10^{-3}\ \text{s})}{2} = 0.72118\ \text{m} = 721.18\ \text{mm}$$
> $$\text{Error} = 733.91 - 721.18 = 12.73\ \text{mm}\ (1.73\%\ \text{under-reading})$$
>
> **Step 3: Size the machine-vision lens focal length.**
> $$f = \frac{Z\,W_s}{\text{FOV}} = \frac{(450\ \text{mm})(7.04\ \text{mm})}{120\ \text{mm}} = 26.40\ \text{mm}$$
> Selecting the nearest standard C-mount lens ($f = 25\ \text{mm}$) yields a slightly wider actual $\text{FOV} = (450)(7.04)/25 = 126.72\ \text{mm}$ and preserves full part framing.
>
> **Step 4: Compute spatial pixel resolution and defect coverage (at nominal $120\ \text{mm}$ FOV).**
> $$\Delta x_{\text{px}} = \frac{120\ \text{mm}}{1920\ \text{px}} = 0.0625\ \text{mm/px} = 62.50\ \mu\text{m/px}$$
> $$\text{Pixels across } 0.25\ \text{mm defect} = \frac{0.25\ \text{mm}}{0.0625\ \text{mm/px}} = 4.0\ \text{pixels}$$
>
> > [!success] Answer
> > (a) True distance is $733.91\ \text{mm}$; omitting temperature compensation introduces a $12.73\ \text{mm}$ ($1.73\%$) error.
> > (b) Required focal length is $26.40\ \text{mm}$ (choose a standard $25\ \text{mm}$ lens); spatial resolution is $62.50\ \mu\text{m/px}$ with $4.0$ pixels across a $0.25\ \text{mm}$ crack (meeting the $2\text{ to }4\text{ pixel}$ inspection rule).

## 5. Analog signal conditioning, instrumentation amplifiers, and filtering

The full-bridge load cell designed in Section 3 outputs only $21.1\ \text{mV}$ at full scale, yet both of its output terminals sit at $+5.0\ \text{V}$ above ground (half of $V_{\text{ex}} = 10\ \text{V}$), and its cable passes beside a 20 kHz VFD motor inverter radiating high-frequency switching noise. Feeding that raw signal straight into a $0\text{ to }5\ \text{V}$ microcontroller ADC would waste $99.6\%$ of the converter's dynamic range and bury the force reading in electrical noise. **Signal conditioning** bridges this gap through differential amplification, analog anti-aliasing filtering, and noise-immune industrial transmission *(Bolton Ch. 3; Alciatore & Histand Ch. 5)*.

### 5.1 Three-op-amp instrumentation amplifiers (In-Amps)

A basic single-op-amp differential amplifier has low, mismatched input impedances (set by its feedback resistors) that load down a Wheatstone bridge and upset its balance (violating the $R_{\text{in}} \ge 100\,R_{\text{out}}$ rule from [[Mechatronic architecture & interfacing]]). The **three-op-amp instrumentation amplifier** solves both problems by placing two non-inverting op-amp buffers ($A_1, A_2$) ahead of a matched unity- or fixed-gain differential subtractor ($A_3$) *(Bolton Ch. 3; Alciatore & Histand Ch. 5)*:

- **Ultra-high input impedance ($R_{\text{in}} > 10^9\ \Omega$):** both $V_{\text{in}}^+$ and $V_{\text{in}}^-$ enter directly into non-inverting op-amp terminals and draw negligible bias current from the bridge.
- **Single-resistor gain adjustment:** placing one precision external resistor $R_G$ between the inverting nodes of $A_1$ and $A_2$ sets the differential voltage gain cleanly without disturbing resistor matching in $A_3$:

$$G = \frac{V_{\text{out}}}{V_{\text{in}}^+ - V_{\text{in}}^-} = \left(1 + \frac{2 R_1}{R_G}\right)\frac{R_3}{R_2}$$

For standard integrated In-Amps (such as the INA128 or AD620, where internal laser-trimmed resistors satisfy $R_3 = R_2$ and $2R_1 = 50\ \text{k}\Omega$), this simplifies to $G = 1 + 50\ \text{k}\Omega / R_G$.

- **Common-Mode Rejection Ratio (CMRR):** any voltage $V_{\text{cm}}$ appearing identically on both input wires (such as the $5\ \text{V}$ bridge half-supply voltage plus $60\ \text{Hz}$ power-line hum induced on a twisted pair) should cancel completely. In real hardware, slight resistor mismatch leaks a small common-mode gain $A_{\text{cm}}$. The amplifier's rejection capability is specified in decibels as:

> [!info] Common-Mode Rejection Ratio (CMRR)
> **Common-Mode Rejection Ratio** quantifies how strongly a differential amplifier amplifies the desired differential signal ($A_d = G$) relative to an unwanted common-mode voltage ($A_{\text{cm}}$) present on both inputs.
>
> Formula: $\text{CMRR} = \frac{A_d}{A_{\text{cm}}}$ (linear ratio), and $\text{CMRR}_{\text{dB}} = 20\log_{10}\left(\frac{A_d}{A_{\text{cm}}}\right)$
>
> Output error from common-mode voltage $V_{\text{cm}}$: $V_{\text{err,cm}} = A_{\text{cm}}\,V_{\text{cm}} = \frac{G}{\text{CMRR}}\,V_{\text{cm}}$
>
> Typical values: $80\text{ to }120\ \text{dB}$ ($10^4\text{ to }10^6$) for precision integrated instrumentation amplifiers.
>
> *(Alciatore & Histand Ch. 5; Bolton Ch. 3)*

### 5.2 Analog filtering and Butterworth anti-aliasing filters

Before an analog voltage reaches the ADC, an **analog low-pass anti-aliasing filter (AAF)** must strip away frequency components above half the sampling rate ($f_s / 2$); once a high-frequency noise component is sampled and aliases into the passband, no digital software filter can ever separate it from the true signal *(Alciatore & Histand Ch. 8; Cetinkunt Ch. 6)*.

- **First-order passive RC low-pass filter:** cutoff frequency $f_c = \frac{1}{2\pi R C}$ ($-3\ \text{dB}$ magnitude, $-45^\circ$ phase) with a $-20\ \text{dB/decade}$ ($-6\ \text{dB/octave}$) roll-off. Simple and cheap, but its gentle slope forces either a very high sampling rate or heavy attenuation of the wanted signal.
- **$n$-th order Butterworth active low-pass filter:** maximally flat magnitude in the passband (no passband ripple) with a steep stopband roll-off of **$-20n\ \text{dB/decade}$**. Its magnitude response at frequency $f$ is:

$$|H(f)| = \frac{1}{\sqrt{1 + (f / f_c)^{2n}}}$$

Higher-order Butterworth filters ($n = 2, 4, 6$) are built by cascading active second-order **Sallen-Key** op-amp stages (each stage contributes $-40\ \text{dB/decade}$ and buffers the next stage without loading). To guarantee that worst-case high-frequency noise at $f_{\text{stop}} = f_s - f_{\text{sig}}$ (the lowest frequency that folds back into the signal passband $[0, f_{\text{sig}}]$) cannot flip the ADC's least significant bit, designers require $|H(f_{\text{stop}})| \le \frac{1}{2^{n_{\text{bits}} + 1}}$ (below $\frac{1}{2}\ \text{LSB}$) *(Alciatore & Histand Ch. 8; Cetinkunt Ch. 6)*.

![[sensors-cond-05-inamp-filter.webp|480]]
*Three-op-amp instrumentation amplifier topology with single gain resistor $R_G$ and normalized Butterworth anti-aliasing filter roll-off for orders $n = 1, 2, 4$. Drawn from Bolton Ch. 3 and Alciatore & Histand Ch. 5, Ch. 8.*

### 5.3 Industrial 4-20 mA current loops and thermocouple cold-junction compensation

Sending a $0\text{ to }10\ \text{V}$ analog sensor signal across a $100\ \text{m}$ factory cable run causes two failures: cable resistance drops voltage along the wire, and electromagnetic noise induces voltage spikes in series with the signal. Process plants and industrial machinery instead transmit analog variables over a **two-wire 4-20 mA current loop** (introduced conceptually in [[Electronics & instrumentation devices]]) *(Bolton Ch. 3; Doebelin & Manik Ch. 10)*:

- **Wire-resistance immunity:** Kirchhoff's current law guarantees that the same regulated current $I$ flows through every point in a series loop regardless of cable length or contact corrosion, provided the power supply meets the **loop compliance voltage**:

$$V_{\text{supply}} \ge V_{\text{tx,min}} + I_{\max}\left(R_{\text{wire}} + R_{\text{shunt}}\right)$$

where $V_{\text{tx,min}}$ is the transmitter's minimum operating drop (typically $10\text{ to }12\ \text{V}$), $I_{\max} = 20\ \text{mA}$ (or $22\ \text{mA}$ fault headroom), $R_{\text{wire}}$ is the total two-way cable resistance, and $R_{\text{shunt}}$ is the precision receiver resistor (commonly **$250\ \Omega$** so $4\text{ to }20\ \text{mA}$ maps directly to **$1.0\text{ to }5.0\ \text{V}$** at the ADC).
- **Live-zero fault diagnostics:** zero physical measurand corresponds to $4\ \text{mA}$ rather than $0\ \text{mA}$. Under the NAMUR NE43 industrial standard, a reading below $3.6\ \text{mA}$ (typically $0\ \text{mA}$) immediately flags a broken wire or dead transmitter, whereas a reading above $21\ \text{mA}$ flags a short circuit or over-range fault.
- **Linear engineering scaling:** for a transmitter calibrated over range $[x_{\min}, x_{\max}]$, the measured physical value at loop current $I$ (in $\text{mA}$) is:

$$x = x_{\min} + \frac{I - 4}{16}\left(x_{\max} - x_{\min}\right)$$

> [!tip] Quick fact
> A thermocouple measures the *temperature difference* between its hot sensing junction and the screw terminals where its alloy wires meet copper PCB traces (the **cold junction**). Accurate temperature readout requires **cold-junction compensation (CJC)**: an onboard RTD or semiconductor sensor measures the terminal block temperature $T_{\text{cj}}$ and adds its equivalent Seebeck millivoltage before converting to hot-junction temperature *(Bolton Ch. 2; Doebelin & Manik Ch. 8)*.

> [!example] Worked Example 6. Instrumentation amplifier gain, CMRR error, and 4-20 mA loop compliance
> (a) A full-bridge load cell produces $20.0\ \text{mV}$ full scale riding on a $5.0\ \text{V}$ common-mode voltage. An integrated three-op-amp In-Amp ($R_1 = 25\ \text{k}\Omega$, $R_3/R_2 = 1$, $\text{CMRR} = 100\ \text{dB}$) must amplify the full-scale signal to $4.0\ \text{V}$. Find the required gain resistor $R_G$ and the output error caused by the $5.0\ \text{V}$ common-mode voltage.
> (b) A two-wire 4-20 mA pressure transmitter ($0\text{ to }10.0\ \text{MPa}$, minimum transmitter voltage $V_{\text{tx,min}} = 12.0\ \text{V}$) is powered from a $24.0\ \text{V}$ DC supply and read across a $250\ \Omega$ precision shunt resistor. Find the maximum allowable total loop wire resistance $R_{\text{wire,max}}$ at $20\ \text{mA}$, and determine the pressure and shunt voltage when loop current reads $13.6\ \text{mA}$.
>
> **Basis:** Ideal op-amp buffer impedance; linear 4-20 mA scaling.
>
> **Step 1: Compute required In-Amp gain and external gain resistor $R_G$.**
> $$G = \frac{V_{\text{out,fs}}}{V_{\text{in,fs}}} = \frac{4.0\ \text{V}}{0.020\ \text{V}} = 200$$
> $$G = 1 + \frac{2 R_1}{R_G} \implies R_G = \frac{2 R_1}{G - 1} = \frac{2(25{,}000\ \Omega)}{200 - 1} = \frac{50{,}000\ \Omega}{199} = 251.26\ \Omega$$
>
> **Step 2: Compute common-mode output error from $\text{CMRR} = 100\ \text{dB}$.**
> $$\text{CMRR}_{\text{lin}} = 10^{100/20} = 10^5 = 100{,}000$$
> $$V_{\text{err,cm}} = \frac{G}{\text{CMRR}_{\text{lin}}}\,V_{\text{cm}} = \frac{200}{100{,}000}(5.0\ \text{V}) = 0.0100\ \text{V} = 10.0\ \text{mV}\ (0.250\%\ \text{FS})$$
>
> **Step 3: Compute maximum allowable 4-20 mA cable resistance.**
> $$R_{\text{wire,max}} = \frac{V_{\text{supply}} - V_{\text{tx,min}}}{I_{\max}} - R_{\text{shunt}} = \frac{24.0\ \text{V} - 12.0\ \text{V}}{0.020\ \text{A}} - 250\ \Omega = 600\ \Omega - 250\ \Omega = 350.0\ \Omega$$
>
> **Step 4: Compute pressure and shunt voltage at $I = 13.6\ \text{mA}$.**
> $$P = 0 + \frac{13.6 - 4.0}{16.0}(10.0\ \text{MPa}) = \frac{9.6}{16.0}(10.0\ \text{MPa}) = 6.00\ \text{MPa}$$
> $$V_{\text{shunt}} = I\,R_{\text{shunt}} = (0.0136\ \text{A})(250\ \Omega) = 3.40\ \text{V}$$
>
> > [!success] Answer
> > (a) $R_G = 251.26\ \Omega$ (use standard $249\ \Omega$ or $255\ \Omega$ $0.1\%$ resistor and trim in software); common-mode output error is $10.0\ \text{mV}$ ($0.250\%\ \text{FS}$).
> > (b) $R_{\text{wire,max}} = 350.0\ \Omega$; at $13.6\ \text{mA}$, pressure is $6.00\ \text{MPa}$ and shunt voltage is $3.40\ \text{V}$.

> [!example] Worked Example 7. Sizing a Butterworth anti-aliasing filter order
> A force signal with useful bandwidth $f_{\text{sig}} = 50\ \text{Hz}$ is sampled at $f_s = 1200\ \text{Hz}$ by a 12-bit ADC. A Butterworth anti-aliasing low-pass filter with cutoff $f_c = 100\ \text{Hz}$ is placed before the ADC.
> (a) Find the minimum integer filter order $n$ needed to attenuate full-scale high-frequency noise at $f_{\text{stop}} = f_s - f_{\text{sig}}$ below $\frac{1}{2}\ \text{LSB}$ of the 12-bit ADC.
> (b) Verify the actual stopband attenuation at $f_{\text{stop}}$ and the passband amplitude droop at $f_{\text{sig}} = 50\ \text{Hz}$ for that integer order.
> (c) For an equal-component Sallen-Key stage ($f_c = \frac{1}{2\pi R C}$) using $C = 10\ \text{nF}$, find $R$.
>
> **Basis:** Standard $n$-th order Butterworth magnitude response; $\frac{1}{2}\ \text{LSB}$ stopband threshold $= 1/2^{13}$.
>
> **Step 1: Compute stopband frequency and required attenuation.**
> $$f_{\text{stop}} = f_s - f_{\text{sig}} = 1200\ \text{Hz} - 50\ \text{Hz} = 1150\ \text{Hz}$$
> $$\text{Required attenuation} = 20\log_{10}\left(2^{12 + 1}\right) = 20\log_{10}(8192) = 78.27\ \text{dB}$$
>
> **Step 2: Solve Butterworth magnitude equation for minimum order $n$.**
> $$\frac{1}{\sqrt{1 + (f_{\text{stop}}/f_c)^{2n}}} \le \frac{1}{2^{13}} \implies \left(\frac{1150}{100}\right)^{2n} \ge 2^{26} - 1$$
> $$n \ge \frac{\ln(2^{26} - 1)}{2\ln(11.5)} = \frac{18.0218}{2(2.44235)} = 3.69 \implies \text{select } n = 4\ (\text{two cascaded 2nd-order stages})$$
>
> **Step 3: Check actual attenuation at $1150\ \text{Hz}$ and passband droop at $50\ \text{Hz}$ for $n = 4$.**
> $$|H(1150\ \text{Hz})| = \frac{1}{\sqrt{1 + 11.5^8}} = 5.714 \times 10^{-5} \implies \text{Attenuation} = -20\log_{10}(5.714 \times 10^{-5}) = 84.86\ \text{dB}$$
> $$|H(50\ \text{Hz})| = \frac{1}{\sqrt{1 + (50/100)^8}} = \frac{1}{\sqrt{1 + 0.003906}} = 0.99805 \implies \text{Droop} = 0.195\%$$
>
> **Step 4: Size equal-RC resistor for $f_c = 100\ \text{Hz}$ and $C = 10\ \text{nF}$.**
> $$R = \frac{1}{2\pi f_c C} = \frac{1}{2\pi(100\ \text{Hz})(10 \times 10^{-9}\ \text{F})} = 159{,}155\ \Omega = 159.15\ \text{k}\Omega$$
>
> > [!success] Answer
> > (a) Minimum Butterworth order is $n = 4$ (two cascaded Sallen-Key stages).
> > (b) Actual stopband attenuation at $1150\ \text{Hz}$ is $84.86\ \text{dB}$ (exceeding the $78.27\ \text{dB}$ target), with only $0.195\%$ amplitude droop at $50\ \text{Hz}$.
> > (c) $R = 159.15\ \text{k}\Omega$ (standard $158\ \text{k}\Omega$ or $160\ \text{k}\Omega$ $1\%$ resistor).

## 6. Sampling theory, aliasing, and ADC architectures

Connect a vibration accelerometer on a 175 Hz pump bearing to a data logger sampling at 100 Hz without an anti-aliasing filter. The screen displays a smooth, convincing 25 Hz sine wave that does not exist anywhere in the machine. Stage 3 of the mechatronic loop (analog-to-digital conversion) discretizes both **time** (sampling) and **amplitude** (quantization), and each discretization obeys strict mathematical limits *(Alciatore & Histand Ch. 8; Bolton Ch. 3)*.

### 6.1 Nyquist-Shannon sampling theorem and aliasing frequency folding

The **Nyquist-Shannon sampling theorem** states that a band-limited continuous signal containing no frequencies at or above $f_{\max}$ can be reconstructed uniquely from discrete samples only if the sampling rate $f_s$ satisfies:

$$f_s > 2\,f_{\max}$$

The threshold $f_N = f_s / 2$ is the **Nyquist frequency** (or folding frequency). Any signal component at frequency $f_{\text{sig}} > f_s / 2$ cannot be distinguished from a lower frequency and folds back into the baseband $[0, f_s/2]$ as an **aliased frequency**:

$$f_{\text{alias}} = \left|f_{\text{sig}} - k\,f_s\right|$$

where $k$ is the integer multiple of $f_s$ closest to $f_{\text{sig}}$ (specifically $k = \operatorname{round}(f_{\text{sig}} / f_s)$) so that $f_{\text{alias}} \in [0, f_s/2]$ *(Alciatore & Histand Ch. 8)*.

Notice the distinction between **signal acquisition** and **closed-loop control**: preventing aliasing during data logging requires $f_s > 2 f_{\max}$ (typically $4\text{ to }10\,f_{\max}$ to relax the analog anti-aliasing filter), whereas closed-loop digital motion control requires $f_s \ge 10\text{ to }20\,f_{\text{bw}}$ to keep zero-order hold phase lag small, as derived in [[Mechatronic architecture & interfacing]].

### 6.2 Quantization error, SQNR, ENOB, and oversampling

An ideal $n$-bit ADC maps a continuous analog input in $[0, V_{\text{ref}}]$ onto $2^n$ discrete digital codes ($0$ to $2^n - 1$) separated by the **least significant bit (LSB)** step $\Delta V = V_{\text{ref}} / 2^n$ (introduced in [[Mechatronic architecture & interfacing]]). Rounding any continuous voltage to the nearest code produces a **quantization error** $e_q$ bounded within $[-\Delta V / 2, +\Delta V / 2]$. Treating $e_q$ as uniformly distributed across that interval yields the **RMS quantization noise** *(Alciatore & Histand Ch. 8; Cetinkunt Ch. 6)*:

$$e_{q,\text{rms}} = \frac{\Delta V}{\sqrt{12}}$$

For a full-scale sinusoidal input (peak-to-peak amplitude $V_{\text{ref}}$, so $V_{\text{sig,rms}} = V_{\text{ref}} / (2\sqrt{2})$), dividing signal RMS by quantization noise RMS yields the ideal **Signal-to-Quantization-Noise Ratio (SQNR)**:

$$\text{SQNR}_{\text{dB}} = 20\log_{10}\left(\frac{V_{\text{ref}}/(2\sqrt{2})}{(V_{\text{ref}}/2^n)/\sqrt{12}}\right) = 6.02\,n + 1.76\ \text{dB}$$

Every additional bit of ADC resolution adds approximately **$6.02\ \text{dB}$** of dynamic range. Real ADCs also suffer from thermal noise, differential and integral nonlinearity (DNL/INL), and clock aperture jitter, measured together as **SINAD** (Signal-to-Noise-and-Distortion ratio). Inverting the SQNR formula gives the converter's true **Effective Number of Bits (ENOB)**:

$$\text{ENOB} = \frac{\text{SINAD}_{\text{dB}} - 1.76}{6.02}$$

When a system samples faster than needed by an **oversampling ratio** $\text{OSR} = f_s / (2 f_{\text{sig}})$ and averages samples digitally (with at least 1 LSB of uncorrelated noise/dither present), white quantization noise spreads across a wider band and is filtered out, gaining **$\frac{1}{2}$ bit of extra resolution for every $4\times$ increase in sampling rate** ($\Delta n = \frac{1}{2}\log_2(\text{OSR}) = \log_4(\text{OSR})$) *(Cetinkunt Ch. 6)*.

![[sensors-cond-06-aliasing-adc.webp|480]]
*Time-domain aliasing of a 175 Hz sinusoid sampled at 100 Hz into a 25 Hz alias and a 3-bit uniform ADC quantization staircase showing the $\pm\frac{1}{2}$ LSB error band. Drawn from Alciatore & Histand Ch. 8 and Bolton Ch. 3.*

### 6.3 ADC architectures and sample-and-hold

An ADC requires a **sample-and-hold (S/H)** capacitor front end to freeze the analog voltage steady during conversion; if the input moves by more than $\frac{1}{2}\ \text{LSB}$ during the conversion or aperture jitter window $t_a$, bit errors occur. Four ADC architectures dominate mechatronics *(Bolton Ch. 3; Alciatore & Histand Ch. 8)*:

| ADC architecture | Operating mechanism | Typical resolution | Speed | Best mechatronic application |
|---|---|---|---|---|
| **Flash (parallel)** | $2^n - 1$ parallel comparators + priority encoder | 6 to 8 bits | Fastest (GSPS) | High-speed video, radar, oscilloscopes |
| **Successive Approximation (SAR)** | Binary search via internal DAC in $n$ clock cycles | 10 to 16 bits | Fast ($100\ \text{kSPS}\text{ to }5\ \text{MSPS}$) | Embedded MCU motor current loops, general DAQ |
| **Dual-Slope (Integrating)** | Integrates $V_{\text{in}}$ for fixed $T_1$, then de-integrates $V_{\text{ref}}$ | 12 to 20 bits | Slow ($10\text{ to }100\ \text{SPS}$) | Bench multimeters; rejects 50/60 Hz line hum when $T_1 = m/f_{\text{line}}$ |
| **Sigma-Delta ($\Sigma\Delta$)** | 1-bit modulator at high OSR + noise shaping + digital decimation filter | 16 to 24 bits | Slow to medium ($10\ \text{SPS}\text{ to }100\ \text{kSPS}$) | Load cells, thermocouples, strain bridges, industrial weigh scales |

> [!tip] Quick fact
> Inside a standard microcontroller (STM32, AVR, PIC), the built-in 12-bit peripheral is almost always a **SAR ADC** because it converts in $n$ clock cycles with low latency and zero pipeline delay and suits real-time closed-loop control. Precision load-cell and thermocouple front ends use external 24-bit **sigma-delta ADCs** with built-in programmable-gain amplifiers *(Bolton Ch. 3; Cetinkunt Ch. 6)*.

> [!example] Worked Example 8. Aliasing, 14-bit ADC quantization noise, ENOB, and engineering-unit scaling
> (a) A pump bearing vibrating at $f_{\text{vib}} = 175\ \text{Hz}$ is sampled at $f_s = 100\ \text{Hz}$ without an anti-aliasing filter. Find the aliased frequency displayed by the logger.
> (b) A 14-bit SAR ADC with $V_{\text{ref}} = 5.0\ \text{V}$ digitizes the conditioned output of a $0\text{ to }250\ \text{N}$ load-cell amplifier (scaled so $0\text{ to }5.0\ \text{V}$ equals $0\text{ to }250\ \text{N}$). Compute the LSB step $\Delta V$, RMS quantization noise $e_{q,\text{rms}}$, ideal $\text{SQNR}_{\text{dB}}$, and true $\text{ENOB}$ if the datasheet specifies $\text{SINAD} = 74.0\ \text{dB}$.
> (c) If the ADC register reads integer code `11469`, compute the corresponding analog voltage, measured force in newtons, and force resolution per LSB.
>
> **Basis:** Standard aliasing folding law; uniform quantization model; linear unipolar scaling.
>
> **Step 1: Compute the aliased frequency.**
> $$k = \operatorname{round}\left(\frac{175}{100}\right) = 2$$
> $$f_{\text{alias}} = |175\ \text{Hz} - 2(100\ \text{Hz})| = |-25\ \text{Hz}| = 25.0\ \text{Hz}$$
>
> **Step 2: Compute LSB step, RMS quantization noise, ideal SQNR, and ENOB.**
> $$\Delta V = \frac{V_{\text{ref}}}{2^n} = \frac{5.0\ \text{V}}{2^{14}} = \frac{5.0\ \text{V}}{16{,}384} = 305.18 \times 10^{-6}\ \text{V} = 305.18\ \mu\text{V}$$
> $$e_{q,\text{rms}} = \frac{\Delta V}{\sqrt{12}} = \frac{305.18\ \mu\text{V}}{3.4641} = 88.10\ \mu\text{V}$$
> $$\text{SQNR}_{\text{dB}} = 6.02(14) + 1.76 = 86.04\ \text{dB}$$
> $$\text{ENOB} = \frac{74.0 - 1.76}{6.02} = \frac{72.24}{6.02} = 12.00\ \text{bits}$$
>
> **Step 3: Scale ADC code `11469` to voltage and force.**
> $$V_{\text{ADC}} = 11{,}469 \times 305.18 \times 10^{-6}\ \text{V} = 3.5001\ \text{V}$$
> $$F = \frac{3.5001\ \text{V}}{5.0\ \text{V}} \times 250.0\ \text{N} = 175.00\ \text{N}$$
> $$\Delta F_{\text{LSB}} = \frac{250.0\ \text{N}}{16{,}384} = 0.0153\ \text{N/LSB}$$
>
> > [!success] Answer
> > (a) The $175\ \text{Hz}$ vibration aliases down to $25.0\ \text{Hz}$.
> > (b) $\Delta V = 305.18\ \mu\text{V}$, $e_{q,\text{rms}} = 88.10\ \mu\text{V}$, ideal $\text{SQNR} = 86.04\ \text{dB}$, and true $\text{ENOB} = 12.00\ \text{bits}$.
> > (c) Code `11469` corresponds to $3.5001\ \text{V}$ and $175.00\ \text{N}$, with force resolution $0.0153\ \text{N/LSB}$.

## 7. End-to-end sensor selection and noise-hardening checklist

Selecting a sensor and conditioning chain for a real machine requires matching every stage's bandwidth, signal level, environmental rating, and uncertainty rather than optimizing one component in isolation *(Bolton Ch. 2, Ch. 3; Cetinkunt Ch. 5, Ch. 6)*.

### 7.1 Sensor family selection matrix

| Measurand | Primary industrial sensor | Typical output | Key engineering constraint |
|---|---|---|---|
| Rotary angle / speed (clean servo) | Incremental optical encoder ($4\times$) | RS-422 differential $A, B, Z$ | Needs homing via Z; check $f_{\text{edge}}$ at max RPM |
| Rotary angle (power-off memory) | Absolute Gray-code encoder | SSI / BiSS serial word | No homing needed; multi-turn tracks revolutions |
| Rotary angle (harsh shock / heat) | Brushless resolver | AC $\sin\theta, \cos\theta$ carrier | Needs RDC IC; survives $150\ ^\circ\text{C}$ and oil |
| Short linear stroke ($1\text{ to }250\ \text{mm}$) | LVDT | AC amplitude + $180^\circ$ phase | Infinite resolution, frictionless; needs demodulator |
| Force / weight / shaft torque | Full-bridge foil strain-gauge load cell | $2\text{ to }3\ \text{mV/V}$ differential | Needs In-Amp or 24-bit $\Sigma\Delta$ ADC; thermal balanced |
| Metal part presence ($<40\ \text{mm}$) | Inductive proximity switch | $24\ \text{V}$ PNP/NPN | Derate range for aluminum ($0.40\times$) and copper ($0.35\times$) |
| Non-metal / liquid presence | Capacitive or ultrasonic ToF | $24\ \text{V}$ PNP/NPN or 4-20 mA | Compensate ultrasonic for air temperature ($c(T)$) |
| Long-range presence / inspection | Photoelectric or 2D CMOS vision | $24\ \text{V}$ switch or GigE/USB3 | Polarize retro-reflective; keep $2\text{ to }4\text{ px}$ per defect |

### 7.2 Practical noise-hardening rules

Extending the star-grounding and isolation practices from [[Mechatronic architecture & interfacing]] to low-level analog sensors requires four field rules *(Alciatore & Histand Ch. 5; Cetinkunt Ch. 6)*:

1. **Twisted-pair conductors for differential signals:** twisting the $+V$ and $-V$ wires (or RS-422 $A/\bar{A}$ pairs) forces magnetic flux from nearby motor cables to induce equal opposing voltages in adjacent twists so inductive pickup cancels out.
2. **Single-end shield termination:** wrap low-level analog cables in a braided or foil shield to block capacitive electric-field coupling, and connect that shield to earth/star ground **at the controller end only**; grounding both ends creates a ground loop that injects 50/60 Hz hum directly into the shield.
3. **Physical cable separation:** route $24\ \text{V}$ sensor and millivolt analog cables in separate metal raceways from VFD motor power cables (crossing at $90^\circ$ only when unavoidable).
4. **Ratiometric excitation for bridges and potentiometers:** powering both a Wheatstone bridge (or potentiometer) and the ADC's $V_{\text{ref}}$ from the exact same excitation regulator causes supply drift to cancel algebraically from the digital code, because $\text{code} \propto (V_{\text{out}} / V_{\text{ref}}) = (V_{\text{ex}}\,GF\,\varepsilon) / V_{\text{ex}} = GF\,\varepsilon$.

![[sensors-cond-07-signal-chain-budget.webp|480]]
*End-to-end mechatronic measurement chain from a 250 N load cell through instrumentation amplification, 4th-order Butterworth anti-aliasing filtering, and 14-bit SAR digitization. Drawn from Bolton Ch. 3 and Alciatore & Histand Ch. 8.*

## 8. Self-checks

> [!question]- 1. Why does a full-bridge bending load cell reject uniform temperature changes while a single-gauge quarter-bridge drifts?
> > [!success]- Answer
> > In a Wheatstone bridge, $V_{\text{out}} \approx \frac{V_{\text{ex}}}{4}(\delta_1 - \delta_2 + \delta_3 - \delta_4)$. Uniform heating produces the same thermal resistance shift $\delta_T$ in all four identical gauges, so $\delta_T - \delta_T + \delta_T - \delta_T = 0$ in a full bridge. In a quarter-bridge with only one active gauge ($R_1$), $\delta_T$ appears uncancelled in $R_1$ and masquerades as mechanical strain.

> [!question]- 2. A $500\text{ PPR}$ incremental encoder rotates at $1800\ \text{rpm}$ and is decoded in $4\times$ quadrature mode. What are the single-channel frequency and the $4\times$ edge rate?
> > [!success]- Answer
> > Single-channel frequency is $f_{\text{ch}} = (500 \times 1800)/60 = 15{,}000\ \text{Hz}$ ($15\ \text{kHz}$), and the $4\times$ quadrature counter processes $f_{\text{edge}} = 4 \times 15\ \text{kHz} = 60{,}000\ \text{edges/s}$ ($60\ \text{kHz}$).

> [!question]- 3. A 4-20 mA pressure loop normally reads $12.0\ \text{mA}$ at mid-scale, then suddenly drops to $2.1\ \text{mA}$ while the mechanical pressure gauge still shows mid-scale pressure. What is the fault?
> > [!success]- Answer
> > Any current below $3.6\ \text{mA}$ violates the live-zero floor and indicates a loop fault (such as a damaged transmitter, corroded terminal with excessive wire resistance exceeding compliance voltage, or partial open circuit) rather than zero process pressure.

> [!question]- 4. How many extra effective bits of resolution can be gained by oversampling a 12-bit ADC at $16\times$ the Nyquist rate and digitally averaging (assuming adequate dither noise)?
> > [!success]- Answer
> > Oversampling gains $0.5$ bit per $4\times$ factor: $\Delta n = \frac{1}{2}\log_2(16) = 2.0\ \text{bits}$ and raises effective resolution from 12 bits to 14 bits.

> [!question]- 5. A lightly damped piezoelectric accelerometer has a mounted natural frequency of $f_n = 20\ \text{kHz}$. What is its approximate maximum usable flat measurement frequency?
> > [!success]- Answer
> > Staying at or below $f \le 0.2\,f_n$ gives $0.2 \times 20\ \text{kHz} = 4.0\ \text{kHz}$ so resonant amplitude amplification stays below about $4\%$.

> [!question]- 6. Why do absolute optical encoders use Gray code instead of natural binary on the physical disk?
> > [!success]- Answer
> > In natural binary, transitions such as `01111111` (127) to `10000000` (128) flip all 8 bits simultaneously; tiny mechanical skew causes transient gross angle errors. Gray code changes exactly 1 bit between any two adjacent sectors so transition uncertainty stays within $\pm 1$ sector.

> [!question]- 7. If $60\ \text{Hz}$ power-line hum leaks past an analog front end into a data logger sampling at $50\ \text{Hz}$, at what fake frequency will it appear in the recorded spectrum?
> > [!success]- Answer
> > With $k = \operatorname{round}(60/50) = 1$, $f_{\text{alias}} = |60 - 1(50)| = 10\ \text{Hz}$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Static RSS error and first-order sensor lag
- **Spot it:** Gives $\% \text{FS}$ errors (nonlinearity, hysteresis, repeatability, drift per ${}^\circ\text{C}$) or asks for temperature/time of a first-order RTD/thermocouple with time constant $\tau$.
- **3-Minute Steps:**
  1. Multiply each $\% \text{FS}$ by full-scale span (multiply thermal drift by $\Delta T$).
  2. Combine independent errors with $e_{\text{RSS}} = \sqrt{\sum e_i^2}$ (and worst-case $\sum |e_i|$ if asked).
  3. First-order step: $T(t) = T_0 + (T_\infty - T_0)(1 - e^{-t/\tau})$; settling time to fraction $p$: $t_p = -\tau\ln(1 - p)$.
- **Traps & conventions:** Treating $\% \text{FS}$ as percentage of reading; using $T(t) = T_\infty(1 - e^{-t/\tau})$ when $T_0 \ne 0$.
- **Sanity check:** $e_{\text{RSS}}$ is always larger than the largest single error and smaller than $e_{\text{wc}}$; at $t = 3\tau$, response is $95\%$.

### Pattern 2: Incremental and absolute encoders (resolution, frequency, Gray code)
- **Spot it:** Gives $\text{PPR}$, quadrature mode ($4\times$), RPM, sampling window $T_s$, or an $n$-bit Gray word.
- **3-Minute Steps:**
  1. Incremental $4\times$: $\text{CPR} = 4\,\text{PPR}$, $\Delta\theta = 360^\circ / \text{CPR}$, $f_{\text{ch}} = \text{PPR}\cdot N/60$, $f_{\text{edge}} = 4 f_{\text{ch}}$.
  2. M-method error: $\Delta N_M = 60 / (\text{CPR}\cdot T_s)$; T-method relative error: $\approx 1 / (f_{\text{clk}}\,T_{\text{edge}})$.
  3. Gray to Binary: copy MSB ($b_{n-1} = g_{n-1}$), then XOR each previous binary bit with the next Gray bit ($b_i = b_{i+1} \oplus g_i$); angle $\theta = \text{decimal} \times 360^\circ / 2^n$.
- **Traps & conventions:** Confusing $\text{PPR}$ with $\text{CPR}$; forgetting $4\times$ when finding edge rate; XORing adjacent Gray bits instead of previous binary bit with current Gray bit.
- **Sanity check:** $1024\text{ PPR}$ at $4\times$ equals $4096\text{ counts/rev}$ (same resolution as a 12-bit absolute encoder, $2^{12} = 4096$).

### Pattern 3: Strain gauges and Wheatstone bridge load cells
- **Spot it:** Gives beam dimensions ($b, h, L$), load $F$, modulus $E$, gauge factor $GF$, excitation $V_{\text{ex}}$, and bridge type (quarter, half, full).
- **3-Minute Steps:**
  1. Find surface strain: $\sigma = Mc/I = 6FL/(bh^2)$ for rectangular cantilever, then $\varepsilon = \sigma / E$.
  2. Compute bridge output: $V_{\text{out}} = \frac{k}{4}\,V_{\text{ex}}\,GF\,\varepsilon$ ($k=1$ quarter, $k=2$ bending half, $k=4$ bending full).
  3. Rated output in $\text{mV/V} = (V_{\text{out}} / V_{\text{ex}}) \times 1000$.
- **Traps & conventions:** Mixing $\varepsilon$ and microstrain ($\mu\varepsilon = 10^{-6}$); forgetting that quarter-bridge exact output has $4 + 2\,GF\,\varepsilon$ in the denominator.
- **Sanity check:** Steel/aluminum load cells typically operate near $500\text{ to }1500\ \mu\varepsilon$ (about $1\text{ to }3\ \text{mV/V}$ for a full bridge).

### Pattern 4: Signal conditioning (In-Amp, Butterworth AAF, 4-20 mA)
- **Spot it:** Gives In-Amp $R_1$, target gain $G$, $\text{CMRR}_{\text{dB}}$, filter cutoff $f_c$ and $f_{\text{stop}}$, or 4-20 mA supply/shunt specs.
- **3-Minute Steps:**
  1. In-Amp: $R_G = 2 R_1 / (G - 1)$ (when $R_3 = R_2$); $V_{\text{err,cm}} = (G / 10^{\text{CMRR}_{\text{dB}}/20}) V_{\text{cm}}$.
  2. Butterworth order: $n = \lceil \ln(A_{\text{req}}^2 - 1) / (2\ln(f_{\text{stop}}/f_c)) \rceil$, where $A_{\text{req}} = 2^{n_{\text{bits}}+1}$ for $\frac{1}{2}\ \text{LSB}$.
  3. 4-20 mA: $x = x_{\min} + \frac{I - 4}{16}(x_{\max} - x_{\min})$; $R_{\text{wire,max}} = (V_{\text{supply}} - V_{\text{tx,min}})/0.020 - R_{\text{shunt}}$.
- **Traps & conventions:** Dividing by $20$ instead of $16$ in 4-20 mA scaling; forgetting to subtract $4\ \text{mA}$; using $20\log_{10}$ vs. $10\log_{10}$ for voltage ratios (always $20\log_{10}$ for voltage).
- **Sanity check:** A $250\ \Omega$ shunt maps $4\text{ to }20\ \text{mA}$ to $1\text{ to }5\ \text{V}$ ($12\ \text{mA} = 50\% = 3.0\ \text{V}$).

### Pattern 5: Aliasing, ADC quantization noise, SQNR, and ENOB
- **Spot it:** Gives $f_{\text{sig}}$ and $f_s$ (with $f_{\text{sig}} > f_s/2$), or $n$-bit ADC with $V_{\text{ref}}$ and $\text{SINAD}_{\text{dB}}$.
- **3-Minute Steps:**
  1. Aliasing: $k = \operatorname{round}(f_{\text{sig}}/f_s)$, then $f_{\text{alias}} = |f_{\text{sig}} - k f_s|$.
  2. Quantization: $\Delta V = V_{\text{ref}} / 2^n$, $e_{q,\text{rms}} = \Delta V / \sqrt{12}$.
  3. Dynamic range: $\text{SQNR}_{\text{dB}} = 6.02 n + 1.76$; $\text{ENOB} = (\text{SINAD}_{\text{dB}} - 1.76)/6.02$.
- **Traps & conventions:** Returning a negative frequency or a frequency above $f_s / 2$ for $f_{\text{alias}}$; confusing $\Delta V / 2$ (peak quantization error) with $\Delta V / \sqrt{12}$ (RMS quantization noise).
- **Sanity check:** $f_{\text{alias}}$ must lie in $[0, f_s/2]$; $\text{ENOB}$ is always strictly less than the nominal bit count $n$.

## Appendix A. Formula Sheet

### Static and dynamic sensor performance

| Quantity | Formula | Symbols and units |
|---|---|---|
| Static sensitivity | $K = \Delta y / \Delta x$ | Output unit per input unit |
| RSS combined error | $e_{\text{RSS}} = \sqrt{e_1^2 + e_2^2 + \dots + e_m^2}$ | Same unit or $\% \text{FS}$ |
| First-order step response | $T(t) = T_0 + (T_\infty - T_0)(1 - e^{-t/\tau})$ | $\tau$ time constant ($\text{s}$) |
| First-order settling time | $t_p = -\tau\ln(1 - p)$ | $p \in (0, 1)$ fraction of step |
| Second-order magnitude ratio | $|G(j\omega)| = 1/\sqrt{(1 - r^2)^2 + (2\zeta r)^2}$ | $r = f/f_n$, $\zeta$ damping ratio |

### Encoders, strain gauges, proximity, and vision

| Quantity | Formula | Symbols and units |
|---|---|---|
| Quadrature $4\times$ resolution | $\Delta\theta = 360^\circ / (4\,\text{PPR})$ | $\text{deg/count}$, $\text{CPR} = 4\,\text{PPR}$ |
| Encoder max pulse / edge rate | $f_{\text{ch}} = \text{PPR}\cdot N/60$, $f_{\text{edge}} = 4 f_{\text{ch}}$ | $N$ speed ($\text{rpm}$), $f$ ($\text{Hz}$) |
| M-method velocity error | $\Delta N_M = 60 / (\text{CPR}\cdot T_s)$ | $\text{rpm}$, $T_s$ window ($\text{s}$) |
| Binary / Gray conversion | $g_i = b_{i+1} \oplus b_i$; $b_i = b_{i+1} \oplus g_i$ | $b_{n-1} = g_{n-1}$ (MSB) |
| Strain-gauge factor | $GF = (\Delta R / R) / \varepsilon = 1 + 2\nu + (\Delta\rho/\rho)/\varepsilon$ | Dimensionless ($\approx 2.0\text{ foil}$) |
| Wheatstone bridge (linearized) | $V_{\text{out}} = \frac{k}{4}\,V_{\text{ex}}\,GF\,\varepsilon$ | $k = 1$ (quarter), $2$ (half), $4$ (full) |
| Quarter-bridge (exact) | $V_{\text{out}} = V_{\text{ex}}\,GF\,\varepsilon / (4 + 2\,GF\,\varepsilon)$ | $V_{\text{ex}}$ ($\text{V}$) |
| Ultrasonic ToF distance | $d = c\,\Delta t / 2$, $c \approx 331.3 + 0.606\,T$ | $T$ (${}^\circ\text{C}$), $c$ ($\text{m/s}$), $d$ ($\text{m}$) |
| Machine vision pinhole & pixel | $f = Z\,W_s / \text{FOV}$, $\Delta x_{\text{px}} = \text{FOV} / N_{\text{px}}$ | $f, Z, W_s, \text{FOV}$ ($\text{mm}$) |

### Signal conditioning, filtering, and ADC sampling

| Quantity | Formula | Symbols and units |
|---|---|---|
| Three-op-amp In-Amp gain | $G = \left(1 + \frac{2R_1}{R_G}\right)\frac{R_3}{R_2}$ | Dimensionless ($R$ in $\Omega$) |
| CMRR and CM output error | $\text{CMRR}_{\text{dB}} = 20\log_{10}(A_d/A_{\text{cm}})$, $V_{\text{err,cm}} = \frac{G}{\text{CMRR}} V_{\text{cm}}$ | $\text{dB}$, $\text{V}$ |
| $n$-th order Butterworth filter | $|H(f)| = 1/\sqrt{1 + (f/f_c)^{2n}}$, $f_c = 1/(2\pi RC)$ | Roll-off $-20n\ \text{dB/dec}$ |
| 4-20 mA scaling & compliance | $x = x_{\min} + \frac{I - 4}{16}(x_{\max} - x_{\min})$, $V_{\text{supply}} \ge V_{\text{tx,min}} + I_{\max}(R_w + R_s)$ | $I$ ($\text{mA}$ in scaling, $\text{A}$ in Ohm's law) |
| Aliasing frequency folding | $f_{\text{alias}} = |f_{\text{sig}} - k f_s|$, $k = \operatorname{round}(f_{\text{sig}}/f_s)$ | $f_{\text{alias}} \in [0, f_s/2]$ ($\text{Hz}$) |
| Quantization noise & SQNR | $\Delta V = V_{\text{ref}}/2^n$, $e_{q,\text{rms}} = \Delta V/\sqrt{12}$, $\text{SQNR}_{\text{dB}} = 6.02n + 1.76$ | $\text{V}$, $\text{dB}$ |
| Effective Number of Bits | $\text{ENOB} = (\text{SINAD}_{\text{dB}} - 1.76)/6.02$ | Bits |
| Oversampling resolution gain | $\Delta n = \frac{1}{2}\log_2(\text{OSR})$ | $+0.5\ \text{bit}$ per $4\times$ OSR |

## Appendix B. Board Traps

1. **Treating $\% \text{FS}$ accuracy as percentage of reading.** A $\pm 0.5\%\ \text{FS}$ error is constant across the whole scale, so measuring at $10\%$ of full scale inflates the relative reading error to $\pm 5\%$.
2. **Ignoring the $1/f_n$ passband ceiling on accelerometers.** Operating a lightly damped piezoelectric accelerometer above $0.2\,f_n$ introduces severe resonant gain error even if the ADC samples fast enough.
3. **Confusing incremental encoder $\text{PPR}$ with $4\times$ $\text{CPR}$.** Always check whether a problem quotes pulses per revolution ($\text{PPR}$, per channel) or quadrature counts per revolution ($\text{CPR} = 4\,\text{PPR}$).
4. **Using M-method pulse counting at creep speeds.** Counting pulses in a fixed $10\ \text{ms}$ window at low RPM yields huge relative quantization error; switch to T-method or M/T-method timing.
5. **Misapplying the Gray-to-binary XOR rule.** Each binary bit is the XOR of the *preceding binary bit* and the current Gray bit ($b_i = b_{i+1} \oplus g_i$) rather than adjacent Gray bits.
6. **Forgetting microstrain scaling ($10^{-6}$) in strain-gauge problems.** Plugging $\varepsilon = 1000$ instead of $1000 \times 10^{-6}$ into $V_{\text{out}} = V_{\text{ex}}\,GF\,\varepsilon$ inflates the bridge voltage by a factor of one million.
7. **Using mild-steel inductive sensing range for aluminum targets.** Aluminum reduces an inductive proximity switch's rated distance by roughly $60\%$ (correction factor $\approx 0.40$).
8. **Omitting air-temperature compensation on ultrasonic ToF sensors.** Sound speed shifts by $0.606\ \text{m/s}$ per ${}^\circ\text{C}$, causing nearly $2\%$ distance error across a $10\ ^\circ\text{C}$ ambient swing.
9. **Dividing by $20$ instead of $16$ in 4-20 mA linear scaling.** The active current span is $20 - 4 = 16\ \text{mA}$, and $4\ \text{mA}$ must be subtracted before scaling.
10. **Relying on a digital low-pass filter to remove aliasing.** Once a frequency above $f_s/2$ is sampled, it folds permanently into the baseband; anti-aliasing filtering must happen in analog hardware *before* the ADC.
11. **Grounding an analog cable shield at both ends.** Connecting the shield at both the sensor and the PLC cabinet forms a ground loop that injects 50/60 Hz hum into the measurement; terminate the shield at the controller end only.
12. **Assuming nominal ADC bits equal usable precision.** Real analog noise and nonlinearity cap usable precision at $\text{ENOB} = (\text{SINAD}_{\text{dB}} - 1.76)/6.02$, which is typically 1 to 2 bits below the datasheet bit count.

## Appendix C. Source Index and Figure Specifications

### Reference mapping

| Source | Chapters / sections used | Sections in this pack |
|---|---|---|
| W. Bolton, *Mechatronics* (7th ed., Pearson, 2019) | Ch. 2 (Sensors and transducers), Ch. 3 (Signal conditioning), Ch. 4 (Digital signals and data acquisition) | Sections 1, 2, 3, 4, 5, 6, 7 |
| D.G. Alciatore & M.B. Histand, *Introduction to Mechatronics and Measurement Systems* (5th ed., McGraw-Hill, 2019) | Ch. 5 (Op-amps and instrumentation amplifiers), Ch. 8 (Data acquisition, sampling, and ADC), Ch. 9 (Sensors and measurement systems) | Sections 1, 2, 3, 5, 6, 7 |
| S. Cetinkunt, *Mechatronics with Experiments* (2nd ed., Wiley, 2015) | Ch. 3 (Analog circuits and filters), Ch. 5 (Encoders, proximity, and vision sensors), Ch. 6 (Data acquisition and ADC) | Sections 1, 2, 4, 5, 6, 7 |
| E.O. Doebelin & D.N. Manik, *Measurement Systems* (6th ed., McGraw-Hill, 2011) | Ch. 3 (Static and dynamic characteristics), Ch. 4 (Motion, force, and torque measurement), Ch. 10 (Signal conditioning and transmission) | Sections 1, 2, 3, 5 |
| CHED Memorandum Order No. 97, Series of 2017 | BSME Program curriculum (Mechatronics Engineering) | Front matter, scope |

### Figure manifest (`Images/`)

| Figure file | Section | Description | Basis |
|---|---|---|---|
| `sensors-cond-01-static-dynamic.webp` | Section 1.2 | Static calibration errors (nonlinearity, hysteresis, deadband) and second-order dynamic frequency response flat passband | Bolton Ch. 2 (pp. 23-54); Doebelin & Manik Ch. 3 |
| `sensors-cond-02-encoders-quadrature.webp` | Section 2.2 | Quadrature channels A, B, Z with $4\times$ edge decoding and 4-bit absolute Gray code disk | Bolton Ch. 2; Cetinkunt Ch. 5 |
| `sensors-cond-03-wheatstone-strain.webp` | Section 3.2 | Cantilever full-bridge bending load cell schematic and bridge sensitivity vs. strain for quarter-, half-, and full-bridge topologies | Alciatore & Histand Ch. 9; Bolton Ch. 3 |
| `sensors-cond-04-proximity-vision.webp` | Section 4.3 | Inductive proximity target-material correction factors and 2D machine-vision pinhole lens geometry | Bolton Ch. 2; Cetinkunt Ch. 5 |
| `sensors-cond-05-inamp-filter.webp` | Section 5.2 | Three-op-amp instrumentation amplifier topology and Butterworth anti-aliasing filter Bode roll-off ($n = 1, 2, 4$) | Bolton Ch. 3; Alciatore & Histand Ch. 5, Ch. 8 |
| `sensors-cond-06-aliasing-adc.webp` | Section 6.2 | Time-domain aliasing of 175 Hz sampled at 100 Hz into 25 Hz and 3-bit uniform ADC quantization staircase | Alciatore & Histand Ch. 8; Bolton Ch. 3 |
| `sensors-cond-07-signal-chain-budget.webp` | Section 7.2 | End-to-end measurement chain from load cell through In-Amp, 4th-order Butterworth AAF, and 14-bit SAR ADC | Bolton Ch. 3; Alciatore & Histand Ch. 8 |
