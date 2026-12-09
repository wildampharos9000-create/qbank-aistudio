---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Basic Electronics
topic: "Electronics & instrumentation devices"
subtopic:
  - "Semiconductors & transistors"
  - "Electronics & instrumentation devices"
  - "Digital electronics"
  - "Measuring instruments"
  - "Sensors & transmitters"
concepts:
  - quantum numbers, Hund's rule, photoelectric work function and cold-cathode discharge
  - energy bands, intrinsic and extrinsic p-type and n-type semiconductors
  - p-n junction diodes, barrier potential, rectifiers, filters and Zener voltage regulation
  - optoelectronic devices including LEDs, photodiodes and solar cells
  - bipolar junction transistors (BJT), CB/CE/CC configurations, DC load line and voltage-divider biasing
  - field-effect transistors (JFET and MOSFET), Shockley equation and transconductance
  - thyristors and power switching devices (SCR, DIAC, TRIAC, UJT) and sinusoidal oscillators
  - operational amplifiers (inverting, non-inverting, voltage follower, summing, subtractor, CMRR)
  - digital number systems, Boolean algebra, De Morgan's theorems, logic gates and flip-flops
  - PMMC, moving-iron and dynamometer movements, ammeter shunts, voltmeter multipliers and Wheatstone bridge
  - digital voltmeters, cathode-ray oscilloscopes and Lissajous figures
  - thermocouples (Seebeck effect), RTDs, thermistors, optical and radiation pyrometers
  - Bourdon-tube pressure gauges with steam siphons, hot-wire anemometers, tachometers, psychrometers and resistance hygrometers
  - relays, active and passive transducers and 4-20 mA current-loop transmitters
sources:
  - "B.L. Theraja & A.K. Theraja, A Textbook of Electrical Technology, Vol. I (23rd ed.), Ch. 10 (pp. 376-410)"
  - "B.L. Theraja & A.K. Theraja, A Textbook of Electrical Technology, Vol. IV (23rd ed.), Ch. 51-58, 60, 63-65, 68-73 (pp. 2018-2740)"
  - "John Bird, Electrical and Electronic Principles and Technology (2nd ed., 2003), Ch. 10-12, 19"
status: unread
board-subject: MESL
tags:
  - basic-electronics
  - reading-pack
semester: 3rd Year - 1st Semester
needs:
  - "[[Electrical fundamentals & circuits]]"
---
# Electronics and instrumentation devices

> [!abstract] Overview
> - **Section 1** establishes atomic quantum numbers, Hund's rule, the photoelectric work function, cold-cathode gas discharge, energy bands, and intrinsic versus extrinsic ($n$-type and $p$-type) semiconductors.
> - **Section 2** covers the p-n junction diode, forward and reverse bias, half-wave and full-wave rectifier power supplies, capacitor filtering, Zener shunt voltage regulation, and optoelectronic diodes (Worked Examples 1 and 2).
> - **Section 3** develops bipolar junction transistors (NPN and PNP), current gains $\alpha_{\text{dc}}$ and $\beta_{\text{dc}}$, CB/CE/CC amplifier configurations, the DC load line, and voltage-divider biasing (Worked Example 3).
> - **Section 4** treats junction and metal-oxide-semiconductor field-effect transistors (JFET and MOSFET), Shockley's transfer relation, thyristors (SCR, DIAC, TRIAC, UJT), sinusoidal oscillators, and 555 timers (Worked Example 4).
> - **Section 5** builds operational amplifier analysis from the ideal virtual-short model through inverting, non-inverting, voltage-follower, summing, subtractor, integrator, and differentiator circuits, plus CMRR and slew rate (Worked Example 5).
> - **Section 6** covers binary, octal, decimal, and hexadecimal number systems, logic gates, Boolean algebra, De Morgan's theorems, combinational blocks, and clocked SR, JK, D, and T flip-flops (Worked Example 6).
> - **Section 7** develops electrical and electronic measuring instruments: PMMC, moving-iron, and dynamometer movements, ammeter shunts, voltmeter multipliers, loading error, Wheatstone bridge balancing, digital voltmeters, and CRO Lissajous measurements (Worked Example 7).
> - **Section 8** covers industrial plant sensors, transducers, relays, 4-20 mA transmitters, thermocouples, RTDs, optical and radiation pyrometers, Bourdon-tube steam gauges, hot-wire anemometers, tachometers, psychrometers, and resistance hygrometers (Worked Example 8).
> - **Section 9** provides eight folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** B.L. Theraja & A.K. Theraja, *A Textbook of Electrical Technology*, Volume I (Ch. 10) and Volume IV (Ch. 51-58, 60, 63-65, 68-73), S. Chand 23rd ed., cited as *(Theraja Ch. n, p. x)*; and John Bird, *Electrical and Electronic Principles and Technology* (2nd ed., Newnes, 2003), Ch. 10-12 and 19, cited as *(Bird Ch. n, p. x)*.

**How to read this pack.** Sections 1 through 5 build active semiconductor devices from atomic energy bands up to linear op-amp circuits. Section 6 introduces discrete digital logic used in plant controllers and counters. Sections 7 and 8 connect electronic circuitry directly to electrical bench meters and mechanical plant instrumentation. Work through the eight examples in sequence because BJT biasing reuses Thevenin reduction and PMMC range extension reuses series-parallel division from the prerequisite pack.

**Assumed background.** Ohm's law, KCL, KVL, voltage and current dividers, Thevenin equivalents, AC peak-to-RMS relations ($V_m = \sqrt{2}\,V_{\text{rms}}$), the 60 Hz supply standard, and metal resistance-temperature variation from [[Electrical fundamentals & circuits]]; atomic structure from [[Matter, Atomic Structure, Periodicity, and Chemical Bonding]]. Embedded controllers and interfacing continue in [[Mechatronic architecture & interfacing]], and power converters for motor drives continue in [[Actuators, power electronics & drives]].

## 1. Atomic structure, energy bands and semiconductor physics

Passive resistors, capacitors, and inductors from [[Electrical fundamentals & circuits]] obey linear voltage-current relations. Electronic circuits add nonlinear and amplifying devices whose conductivity can be steered by small voltages, light, or temperature. Every semiconductor device rests on how electrons occupy quantized energy states inside a crystal lattice *(Theraja Ch. 51, pp. 2018-2035)*.

### 1.1 Quantum numbers, Hund's rule and electron emission

An electron bound to an atom cannot take arbitrary energy or angular momentum values. Four quantum numbers specify its state completely:

| Quantum number | Symbol | Physical quantity defined | Allowed values |
|---|---|---|---|
| Principal | $n$ | Shell and **total energy** of the electron | $1, 2, 3, \dots$ |
| Azimuthal (orbital) | $l$ | Subshell shape and **magnitude** of orbital angular momentum | $0, 1, \dots, n-1$ ($s, p, d, f$) |
| Magnetic | $m_l$ | Spatial **direction** (orientation) of orbital angular momentum | $-l, \dots, 0, \dots, +l$ |
| Electron spin | $m_s$ | **Spin angular momentum** vector of the electron | $+1/2$ or $-1/2$ |

> [!tip] Quick fact
> Four board-tested quantum distinctions: **principal** ($n$) fixes total energy in a shell; **azimuthal** ($l$) fixes the magnitude of orbital angular momentum; **magnetic** ($m_l$) fixes the direction of orbital angular momentum; **spin** ($m_s$) fixes the electron's spin angular momentum.

> [!info] Hund's rule
> **Hund's rule** states that within a set of equal-energy (degenerate) orbitals, each orbital receives one electron with parallel spin before any orbital receives a second electron.
>
> This rule minimizes electron-electron electrostatic repulsion and governs how valence shells fill in semiconductor elements such as silicon ($Z = 14$, four valence electrons) and germanium ($Z = 32$, four valence electrons).
>
> *(Theraja Ch. 51, pp. 2020-2024)*

To liberate an electron completely from a solid surface into vacuum or gas, external energy must overcome the surface binding barrier.

> [!info] Work function
> The **work function** ($\phi$ or $W_0$) is the minimum discrete energy required to remove an electron from a solid surface to free space.
>
> In Einstein's photoelectric relation, an incident photon of energy $hf$ spends $\phi$ to free the electron and delivers the remainder as maximum kinetic energy of the emitted photoelectron.
>
> Formula: $K_{\max} = hf - \phi$
>
> Units: $\text{eV}$ or $\text{J}$ ($1\text{ eV} = 1.602 \times 10^{-19}\text{ J}$)
>
> *(Theraja Ch. 51, p. 2026; Ch. 53, p. 2088)*

Gas-discharge indicator lamps use electron emission without a heated filament. A **neon lamp** is a **cold-cathode lamp**: a high electric field between unheated electrodes ionizes low-pressure neon gas and produces an orange-red glow discharge, whereas incandescent or hot-cathode fluorescent lamps rely on thermionic emission from heated filaments.

> [!tip] Quick fact
> A **neon lamp** is the standard board example of a **cold-cathode lamp**.

### 1.2 Energy bands in solids

When billions of atoms pack into a regular crystal lattice, discrete atomic energy levels split and broaden into continuous **energy bands** separated by forbidden energy gaps *(Theraja Ch. 51, pp. 2027-2031)*.

- The **valence band** holds the outermost bonding electrons at $0\text{ K}$.
- The **conduction band** lies above the valence band; electrons promoted into it move freely under an applied electric field.
- The **forbidden energy gap** ($E_g$) separates the top of the valence band from the bottom of the conduction band.

| Material class | Energy gap $E_g$ at $300\text{ K}$ | Carrier behavior | Typical examples |
|---|---|---|---|
| Conductor | $0\text{ eV}$ (bands overlap) | Abundant free electrons at all temperatures; positive temperature coefficient of resistance | Copper, aluminum, silver |
| Semiconductor | $\approx 0.7\text{ to }1.1\text{ eV}$ | Insulator at $0\text{ K}$; thermal energy creates electron-hole pairs at room temperature; **negative** temperature coefficient of resistance | Silicon ($1.1\text{ eV}$), germanium ($0.72\text{ eV}$) |
| Insulator | $> 5\text{ eV}$ | Negligible thermal excitation across the wide gap | Diamond ($\approx 5.5\text{ eV}$), glass, porcelain |

> [!tip] Quick fact
> Unlike metals, pure semiconductors have a **negative temperature coefficient of resistance** (NTC): raising temperature breaks more covalent bonds, increases free carrier concentration, and lowers resistance.

### 1.3 Intrinsic and extrinsic semiconductors

A chemically pure crystal of silicon or germanium is an **intrinsic semiconductor**. Each atom shares its four valence electrons with four neighbors in covalent bonds. Thermal agitation at room temperature breaks a small fraction of bonds, generating equal concentrations of free conduction electrons ($n$) and positively charged vacancies called **holes** ($p$), so $n = p = n_i$ *(Theraja Ch. 51, pp. 2033-2038; Bird Ch. 11, pp. 127-128)*.

Adding controlled impurity atoms (**doping**, typically 1 impurity atom per $10^6$ to $10^8$ host atoms) creates an **extrinsic semiconductor** whose conductivity rises by orders of magnitude:

- **$n$-type semiconductor:** Silicon doped with a **pentavalent** (Group V) **donor** impurity such as phosphorus (P), arsenic (As), or antimony (Sb). Four valence electrons form covalent bonds; the fifth sits at a donor energy level $E_D$ just below the conduction band and ionizes easily. **Electrons are the majority carriers** and holes are the minority carriers.
- **$p$-type semiconductor:** Silicon doped with a **trivalent** (Group III) **acceptor** impurity such as boron (B), aluminum (Al), or gallium (Ga). Three valence electrons leave one bond incomplete and introduce an acceptor level $E_A$ just above the valence band. **Holes are the majority carriers** and electrons are the minority carriers.

In thermal equilibrium, the **mass-action law** fixes the product of electron and hole concentrations for any doping level:

$$n \cdot p = n_i^2$$

Both $n$-type and $p$-type crystals remain **electrically neutral** overall because each donated free electron leaves behind a fixed positive donor ion, and each mobile hole matches a fixed negative acceptor ion *(Theraja Ch. 51, pp. 2039-2044)*.

![[be-01-energy-bands-and-doping.webp|480]]
*Energy band gaps for conductors, semiconductors, and insulators, alongside donor ($n$-type) and acceptor ($p$-type) energy levels in doped silicon. Based on Theraja Ch. 51, pp. 2029-2043.*

## 2. P-N junction diodes, rectifiers and voltage regulation

Joining a $p$-type region and an $n$-type region within a single silicon crystal forms a **p-n junction diode**, a two-terminal valve that conducts heavily in one direction and blocks current in the reverse direction *(Theraja Ch. 52, pp. 2060-2069; Bird Ch. 11, pp. 128-131)*.

### 2.1 Depletion region, barrier potential and biasing

At the moment the junction forms, majority electrons diffuse from the $n$-side into the $p$-side and holes diffuse from the $p$-side into the $n$-side. Near the boundary they recombine, uncovering a thin zone of immobile charged ions called the **depletion region** (space-charge layer). The electric field of these uncovered ions opposes further diffusion and establishes an internal **barrier potential** ($V_B$ or $V_\gamma$) at $25\,^\circ\text{C}$:

- **Silicon (Si):** $V_B \approx 0.7\text{ V}$
- **Germanium (Ge):** $V_B \approx 0.3\text{ V}$

Applying an external DC voltage changes the barrier width and current flow:

1. **Forward bias** (anode/$p$ positive relative to cathode/$n$): The external voltage opposes the internal barrier, narrows the depletion layer, and allows large majority-carrier current once $V_D$ exceeds the knee voltage $V_B$.
2. **Reverse bias** (cathode/$n$ positive relative to anode/$p$): The external voltage reinforces the barrier and widens the depletion layer. Only a tiny minority-carrier **reverse saturation current** $I_S$ flows (nanoamperes for Si, microamperes for Ge) until reverse voltage reaches the **breakdown voltage** $V_{BR}$.

The Shockley diode equation describes the $V$-$I$ curve in both quadrants prior to breakdown:

$$I_D = I_S \left( e^{V_D / (\eta V_T)} - 1 \right)$$

where $V_T = kT/q \approx 26\text{ mV}$ at $300\text{ K}$ is the thermal voltage and $\eta$ is the ideality factor ($1$ for Ge, $1$ to $2$ for Si). For small-signal AC variations around a forward DC current $I_D$, the **dynamic (AC) resistance** of the junction is $r_d \approx \frac{26\text{ mV}}{I_D}$ *(Theraja Ch. 52, pp. 2067-2072)*.

> [!tip] Quick fact
> Standard board-exam knee voltages at room temperature: **$0.7\text{ V}$ for silicon** and **$0.3\text{ V}$ for germanium**. Silicon dominates industrial electronics because its wider band gap ($1.1\text{ eV}$) keeps reverse leakage current roughly $1000$ times smaller than germanium and allows higher operating temperatures.

### 2.2 Rectifier circuits and DC power supplies

Every AC-powered electronic instrument converts utility AC ($230\text{ V}_{\text{rms}}$, $60\text{ Hz}$ in the Philippines) into steady DC through four stages: a **step-down transformer**, a **diode rectifier**, a **smoothing filter** (capacitor or $LC$ section), and a **voltage regulator** *(Theraja Ch. 55, pp. 2130-2152; Bird Ch. 11, pp. 132-134)*.

| Parameter (ideal diodes, resistive load $R_L$) | Half-wave rectifier | Full-wave center-tapped | Full-wave bridge |
|---|---|---|---|
| Number of diodes | $1$ | $2$ | $4$ |
| Transformer secondary | Standard | Center-tapped ($2V_{sm}$ end-to-end) | Standard ($V_{sm}$) |
| Average DC load voltage $V_{\text{dc}}$ | $V_m / \pi = 0.318\,V_m$ | $2V_m / \pi = 0.637\,V_m$ | $2V_m / \pi = 0.637\,V_m$ |
| RMS load voltage $V_{\text{rms}}$ | $V_m / 2 = 0.500\,V_m$ | $V_m / \sqrt{2} = 0.707\,V_m$ | $V_m / \sqrt{2} = 0.707\,V_m$ |
| Ripple factor $\gamma = \sqrt{(I_{\text{rms}}/I_{\text{dc}})^2 - 1}$ | $1.21$ | $0.482$ (exact $0.483$) | $0.482$ (exact $0.483$) |
| Maximum rectification efficiency $\eta_{\max}$ | $40.6\%$ | $81.2\%$ | $81.2\%$ |
| Peak Inverse Voltage (PIV) per diode | $V_{sm}$ | **$2V_{sm}$** | **$V_{sm}$** |
| Fundamental ripple frequency $f_r$ | $f_{\text{in}}$ ($60\text{ Hz}$) | $2f_{\text{in}}$ ($120\text{ Hz}$) | $2f_{\text{in}}$ ($120\text{ Hz}$) |

In a **full-wave bridge rectifier**, two diodes conduct in series on each half-cycle, so the practical peak load current accounts for two forward voltage drops ($2V_B$) and two diode resistances ($2r_d$):

$$I_{Lm} = \frac{V_{sm} - 2V_B}{R_s + 2r_d + R_L}$$

Connecting a large **shunt filter capacitor** $C$ across $R_L$ charges the capacitor to the peak voltage $V_{Lm}$ and discharges slowly between peaks. For a full-wave rectifier supplying load current $I_{\text{dc}}$ at supply frequency $f$, the peak-to-peak ripple voltage is approximately:

$$V_{r(\text{pp})} \approx \frac{I_{\text{dc}}}{2 f C} = \frac{V_{\text{dc}}}{2 f R_L C}$$

> [!tip] Quick fact
> A center-tapped full-wave rectifier subjects each non-conducting diode to a **PIV of $2V_{sm}$**, whereas a four-diode bridge rectifier requires a **PIV of only $V_{sm}$** and needs no center tap.

![[be-02-diode-vi-and-rectifiers.webp|480]]
*(a) Forward and reverse breakdown $V$-$I$ curves for silicon and germanium diodes. (b) Unfiltered half-wave, full-wave bridge, and capacitor-filtered DC load waveforms for a 60 Hz supply. Based on Theraja Ch. 52, p. 2068 and Ch. 55, p. 2141.*

> [!example] Worked Example 1. Full-wave bridge rectifier analysis *(Theraja Ch. 55, pp. 2140-2142 basis)*
> A full-wave bridge rectifier is fed from a $24\text{ V}_{\text{rms}}$, $60\text{ Hz}$ transformer secondary whose winding resistance is $R_s = 0.2\ \Omega$. Each of the four silicon diodes has a barrier potential $V_B = 0.7\text{ V}$ and forward resistance $r_d = 0.5\ \Omega$. The load resistance is $R_L = 100\ \Omega$. Find (a) peak secondary voltage and peak load current, (b) DC (average) load current and voltage, (c) RMS load current and rectification efficiency, and (d) diode PIV rating and ripple frequency.
>
> **Basis.** Sinusoidal secondary voltage ($V_{sm} = \sqrt{2}\,V_{\text{rms}}$); piecewise-linear silicon diode model with two diodes conducting in series on each half-cycle; unfiltered resistive load.
>
> **Step 1. Peak secondary voltage and peak load current**
> $$V_{sm} = \sqrt{2}\,V_{\text{rms}} = \sqrt{2}(24\text{ V}) = 33.941\text{ V}$$
> $$I_{Lm} = \frac{V_{sm} - 2V_B}{R_s + 2r_d + R_L} = \frac{33.941\text{ V} - 2(0.7\text{ V})}{0.2\ \Omega + 2(0.5\ \Omega) + 100\ \Omega} = \frac{32.541\text{ V}}{101.2\ \Omega} = 0.3216\text{ A} = 321.6\text{ mA}$$
> $$V_{Lm} = I_{Lm} R_L = (0.3216\text{ A})(100\ \Omega) = 32.16\text{ V}$$
>
> **Step 2. DC (average) load current and voltage**
> $$I_{\text{dc}} = \frac{2 I_{Lm}}{\pi} = \frac{2(321.55\text{ mA})}{\pi} = 204.7\text{ mA}$$
> $$V_{\text{dc}} = I_{\text{dc}} R_L = (0.20471\text{ A})(100\ \Omega) = 20.47\text{ V}$$
>
> **Step 3. RMS load current and rectification efficiency**
> $$I_{\text{rms}} = \frac{I_{Lm}}{\sqrt{2}} = \frac{321.55\text{ mA}}{\sqrt{2}} = 227.4\text{ mA}$$
> $$\eta = \frac{P_{\text{dc}}}{P_{\text{ac,in}}} \times 100\% = \frac{I_{\text{dc}}^2 R_L}{I_{\text{rms}}^2 (R_s + 2r_d + R_L)} \times 100\% = \frac{(0.20471)^2(100)}{(0.22737)^2(101.2)} \times 100\% = 80.10\%$$
>
> **Step 4. Diode PIV and ripple frequency**
> $$\text{PIV} = V_{sm} = 33.94\text{ V}$$
> $$f_r = 2 f_{\text{in}} = 2(60\text{ Hz}) = 120\text{ Hz}$$
>
> > [!success] Answer
> > (a) $V_{sm} = 33.94\text{ V}$, $I_{Lm} = 321.6\text{ mA}$; (b) $I_{\text{dc}} = 204.7\text{ mA}$, $V_{\text{dc}} = 20.47\text{ V}$; (c) $I_{\text{rms}} = 227.4\text{ mA}$, $\eta = 80.10\%$; (d) $\text{PIV} = 33.94\text{ V}$, $f_r = 120\text{ Hz}$.

### 2.3 Zener diodes and optoelectronic devices

A **Zener diode** is a heavily doped silicon p-n junction designed to operate continuously in **reverse breakdown** at a sharp, stable voltage $V_Z$ *(Theraja Ch. 54, pp. 2112-2116; Bird Ch. 11, p. 131)*. Below roughly $5\text{ V}$, intense electric fields across the narrow depletion layer pull electrons directly out of covalent bonds (**Zener effect**, negative temperature coefficient); above roughly $6\text{ V}$, high-velocity carriers trigger collision ionization (**avalanche effect**, positive temperature coefficient).

In a **Zener shunt voltage regulator**, the reverse-biased Zener diode sits in parallel with the load $R_L$, fed through a series current-limiting resistor $R_s$ from an unregulated supply $V_{\text{in}} > V_Z$:

$$I_{\text{total}} = \frac{V_{\text{in}} - V_Z}{R_s} = I_Z + I_L, \qquad I_L = \frac{V_Z}{R_L}, \qquad P_Z = V_Z I_Z$$

As $V_{\text{in}}$ rises or $I_L$ drops, the Zener absorbs the excess current so $V_{\text{out}}$ stays clamped at $V_Z$. **Percentage voltage regulation** quantifies how well a power supply holds its output between no load and full load:

$$\%\text{VR} = \frac{V_{\text{NL}} - V_{\text{FL}}}{V_{\text{FL}}} \times 100\%$$

**Optoelectronic diodes** convert between optical photons and electrical current *(Theraja Ch. 53, pp. 2088-2098)*:

- **Light-Emitting Diode (LED):** Forward-biased direct-bandgap compound semiconductor (such as GaAsP or GaN) that emits light when electrons and holes recombine across the junction. Typical forward drops are $1.8\text{ to }3.3\text{ V}$, requiring a series current-limiting resistor $R = (V_s - V_{\text{LED}})/I_{\text{LED}}$.
- **Photodiode:** Reverse-biased junction whose reverse leakage current increases linearly with incident light intensity; used in optical tachometers and safety light curtains.
- **Photovoltaic (solar) cell:** Unbiased large-area p-n junction that generates an open-circuit EMF under illumination (covered as a DC source in [[Electrical fundamentals & circuits]]).

> [!example] Worked Example 2. Zener shunt voltage regulator sizing *(Theraja Ch. 54, pp. 2114-2115 & Ch. 56, p. 2170 basis)*
> A $12\text{ V}$ ideal Zener diode regulates the voltage across a $400\ \Omega$ load resistor through a series resistor $R_s = 120\ \Omega$. The unregulated DC supply $V_{\text{in}}$ varies between $18\text{ V}$ and $24\text{ V}$. Determine (a) the load current $I_L$, (b) the minimum and maximum Zener current $I_Z$ and Zener power dissipation $P_Z$, and (c) the minimum allowable load resistance $R_{L(\min)}$ before regulation is lost at $V_{\text{in}} = 18\text{ V}$.
>
> **Basis.** Ideal Zener model ($r_Z = 0$, $V_{\text{out}} = V_Z = 12\text{ V}$ whenever $I_Z \ge 0$).
>
> **Step 1. Constant load current while regulated**
> $$I_L = \frac{V_Z}{R_L} = \frac{12\text{ V}}{400\ \Omega} = 0.030\text{ A} = 30.0\text{ mA}$$
>
> **Step 2. Minimum Zener current and power (at $V_{\text{in}} = 18\text{ V}$)**
> $$I_{\text{total,min}} = \frac{V_{\text{in,min}} - V_Z}{R_s} = \frac{18\text{ V} - 12\text{ V}}{120\ \Omega} = 0.050\text{ A} = 50.0\text{ mA}$$
> $$I_{Z,\min} = I_{\text{total,min}} - I_L = 50.0\text{ mA} - 30.0\text{ mA} = 20.0\text{ mA}$$
> $$P_{Z,\min} = V_Z I_{Z,\min} = (12\text{ V})(0.020\text{ A}) = 0.240\text{ W} = 240\text{ mW}$$
>
> **Step 3. Maximum Zener current and power (at $V_{\text{in}} = 24\text{ V}$)**
> $$I_{\text{total,max}} = \frac{V_{\text{in,max}} - V_Z}{R_s} = \frac{24\text{ V} - 12\text{ V}}{120\ \Omega} = 0.100\text{ A} = 100.0\text{ mA}$$
> $$I_{Z,\max} = I_{\text{total,max}} - I_L = 100.0\text{ mA} - 30.0\text{ mA} = 70.0\text{ mA}$$
> $$P_{Z,\max} = V_Z I_{Z,\max} = (12\text{ V})(0.070\text{ A}) = 0.840\text{ W} = 840\text{ mW}$$
>
> **Step 4. Minimum load resistance at $V_{\text{in}} = 18\text{ V}$ (verge of dropout, $I_Z = 0$)**
> $$I_{L,\max} = I_{\text{total,min}} = 50.0\text{ mA}$$
> $$R_{L,\min} = \frac{V_Z}{I_{L,\max}} = \frac{12\text{ V}}{0.050\text{ A}} = 240\ \Omega$$
>
> > [!success] Answer
> > (a) $I_L = 30.0\text{ mA}$; (b) $I_Z$ ranges from $20.0\text{ mA}$ ($P_Z = 240\text{ mW}$) to $70.0\text{ mA}$ ($P_Z = 840\text{ mW}$, so select at least a $1\text{ W}$ Zener); (c) $R_{L,\min} = 240\ \Omega$.

## 3. Bipolar junction transistors (BJT) and biasing

A **bipolar junction transistor (BJT)** is a three-layer, three-terminal semiconductor device (emitter, base, collector) in which a small current injected into the thin central base controls a much larger current flowing between collector and emitter *(Theraja Ch. 57, pp. 2188-2197; Bird Ch. 12, pp. 136-143)*. Physically, an NPN or PNP BJT is fabricated inside a plastic (TO-92) or metal-tab (TO-220) package mounted on circuit boards and motor-driver relays; the emitter is heavily doped to inject carriers, the base is very thin and lightly doped so most carriers cross into the collector without recombining, and the collector is physically largest to dissipate heat.

### 3.1 Operating regions and current gain relations

Every BJT satisfies KCL at the device level:

$$I_E = I_B + I_C$$

Its operating mode depends on the bias polarity of its two junctions (base-emitter BE and base-collector BC):

| Operating region | BE junction | BC junction | Physical role |
|---|---|---|---|
| **Active (linear)** | Forward-biased | Reverse-biased | Linear signal amplification ($I_C = \beta_{\text{dc}} I_B$) |
| **Cutoff** | Reverse-biased | Reverse-biased | Open switch ($I_B \approx 0$, $I_C \approx 0$, $V_{CE} \approx V_{CC}$) |
| **Saturation** | Forward-biased | Forward-biased | Closed switch ($I_C$ limited by external $R_C$; $V_{CE(\text{sat})} \approx 0.2\text{ V}$) |

Two dimensionless DC current gains relate the three terminal currents in the active region (neglecting tiny reverse leakage $I_{CBO}$):

$$\alpha_{\text{dc}} = \frac{I_C}{I_E} \quad (0.95\text{ to }0.995), \qquad \beta_{\text{dc}} = h_{FE} = \frac{I_C}{I_B} \quad (20\text{ to }300)$$

They convert directly into each other:

$$\beta_{\text{dc}} = \frac{\alpha_{\text{dc}}}{1 - \alpha_{\text{dc}}}, \qquad \alpha_{\text{dc}} = \frac{\beta_{\text{dc}}}{1 + \beta_{\text{dc}}}$$

> [!tip] Quick fact
> Because $I_E = I_C + I_B = (\beta_{\text{dc}} + 1)I_B$, collector current and emitter current are nearly equal ($I_C \approx I_E$) whenever $\beta_{\text{dc}} \ge 50$.

### 3.2 Amplifier configurations: CB, CE and CC

Choosing which terminal is common to both input and output yields three distinct BJT amplifier topologies *(Theraja Ch. 60, pp. 2278-2295; Bird Ch. 12, pp. 142-148)*:

| Property | Common Base (CB) | Common Emitter (CE) | Common Collector (CC / Emitter Follower) |
|---|---|---|---|
| Input / Output terminals | Emitter / Collector | Base / Collector | Base / Emitter |
| Current gain | $< 1$ ($\approx \alpha$) | High ($\approx \beta$) | Highest ($\approx \beta + 1$) |
| Voltage gain | High | High | $\approx 1$ (slightly $< 1$) |
| Power gain | Medium | **Highest** | Low |
| Input impedance | Very low ($\sim 50\ \Omega$) | Medium ($\sim 1\text{ k}\Omega$) | **High** ($\sim 100\text{ k}\Omega$) |
| Output impedance | Very high ($\sim 1\text{ M}\Omega$) | Medium-high ($\sim 50\text{ k}\Omega$) | **Very low** ($\sim 50\ \Omega$) |
| Input-output phase shift | $0^\circ$ (in phase) | **$180^\circ$ (inverted)** | $0^\circ$ (in phase) |
| Primary use | High-frequency RF stages | General-purpose voltage/power amplifier | Impedance-matching buffer |

> [!tip] Quick fact
> Only the **Common Emitter (CE)** configuration produces a **$180^\circ$ phase inversion** between input and output and delivers the highest power gain; **Common Collector (emitter follower)** has unity voltage gain and is used for impedance matching.

### 3.3 DC load line, Q-point and voltage-divider bias

To amplify an AC signal without clipping the positive or negative peaks, a DC bias network establishes a steady quiescent operating point (**Q-point**: $V_{CEQ}, I_{CQ}$) near the center of the active region *(Theraja Ch. 58, pp. 2220-2231)*.

Applying KVL around the collector-emitter loop of a standard resistor-biased CE stage ($V_{CC}$, collector resistor $R_C$, emitter resistor $R_E$) gives the **DC load line**:

$$V_{CE} = V_{CC} - I_C R_C - I_E R_E \approx V_{CC} - I_C (R_C + R_E)$$

Its two intercepts fix the limits of the swing:
- **Cutoff intercept** ($I_C = 0$): $V_{CE(\text{cutoff})} = V_{CC}$
- **Saturation intercept** ($V_{CE} \approx 0$): $I_{C(\text{sat})} = \frac{V_{CC}}{R_C + R_E}$

**Voltage-divider bias** (resistors $R_1$ and $R_2$ feeding the base, plus emitter resistor $R_E$) is the standard industrial biasing circuit because it stabilizes the Q-point against temperature drift and transistor-to-transistor $\beta$ variation. The exact solution applies Thevenin's theorem from [[Electrical fundamentals & circuits]] to the base divider:

$$V_{\text{th}} = V_{CC}\frac{R_2}{R_1 + R_2}, \qquad R_{\text{th}} = R_1 \parallel R_2 = \frac{R_1 R_2}{R_1 + R_2}$$

Applying KVL around the base-emitter loop with $I_E = (\beta + 1)I_B$ gives:

$$I_B = \frac{V_{\text{th}} - V_{BE}}{R_{\text{th}} + (\beta + 1)R_E}$$

![[be-03-bjt-characteristics-loadline.webp|480]]
*Common-emitter output characteristics ($I_C$ vs. $V_{CE}$) with the DC load line, Q-point, cutoff region, and saturation region for Worked Example 3. Based on Theraja Ch. 58, pp. 2221-2229.*

> [!example] Worked Example 3. BJT voltage-divider bias and DC load line *(Theraja Ch. 58, pp. 2228-2230 basis)*
> A silicon NPN transistor ($\beta_{\text{dc}} = 100$, $V_{BE} = 0.7\text{ V}$) is connected in a voltage-divider bias circuit with $V_{CC} = 16\text{ V}$, $R_1 = 62\text{ k}\Omega$, $R_2 = 9.1\text{ k}\Omega$, $R_C = 3.9\text{ k}\Omega$, and $R_E = 680\ \Omega$. Using the exact Thevenin method, find (a) the base, collector, and emitter currents ($I_B, I_C, I_E$), (b) the collector-emitter voltage $V_{CE}$, and (c) the DC load-line endpoints $V_{CE(\text{cutoff})}$ and $I_{C(\text{sat})}$.
>
> **Basis.** Exact Thevenin equivalent at the base node; active-region silicon BJT ($V_{BE} = 0.7\text{ V}$).
>
> **Step 1. Thevenin voltage and resistance of the base divider**
> $$V_{\text{th}} = V_{CC}\frac{R_2}{R_1 + R_2} = (16\text{ V})\frac{9.1\text{ k}\Omega}{62\text{ k}\Omega + 9.1\text{ k}\Omega} = 2.048\text{ V}$$
> $$R_{\text{th}} = \frac{R_1 R_2}{R_1 + R_2} = \frac{(62\text{ k}\Omega)(9.1\text{ k}\Omega)}{62\text{ k}\Omega + 9.1\text{ k}\Omega} = 7.935\text{ k}\Omega$$
>
> **Step 2. Base, collector, and emitter currents**
> $$I_B = \frac{V_{\text{th}} - V_{BE}}{R_{\text{th}} + (\beta + 1)R_E} = \frac{2.048\text{ V} - 0.7\text{ V}}{7935\ \Omega + (101)(680\ \Omega)} = \frac{1.348\text{ V}}{76\,615\ \Omega} = 17.59\ \mu\text{A}$$
> $$I_C = \beta I_B = (100)(17.59\ \mu\text{A}) = 1.759\text{ mA}$$
> $$I_E = (\beta + 1)I_B = (101)(17.59\ \mu\text{A}) = 1.777\text{ mA}$$
>
> **Step 3. Collector-emitter voltage $V_{CE}$**
> $$V_{CE} = V_{CC} - I_C R_C - I_E R_E = 16\text{ V} - (1.759\text{ mA})(3.9\text{ k}\Omega) - (1.777\text{ mA})(0.68\text{ k}\Omega) = 16\text{ V} - 6.860\text{ V} - 1.208\text{ V} = 7.93\text{ V}$$
>
> **Step 4. DC load-line endpoints**
> $$V_{CE(\text{cutoff})} = V_{CC} = 16.0\text{ V}$$
> $$I_{C(\text{sat})} = \frac{V_{CC}}{R_C + R_E} = \frac{16\text{ V}}{3.9\text{ k}\Omega + 0.68\text{ k}\Omega} = \frac{16\text{ V}}{4.58\text{ k}\Omega} = 3.49\text{ mA}$$
>
> > [!success] Answer
> > (a) $I_B = 17.6\ \mu\text{A}$, $I_C = 1.76\text{ mA}$, $I_E = 1.78\text{ mA}$; (b) $V_{CE} = 7.93\text{ V}$ (centered near $V_{CC}/2 = 8\text{ V}$); (c) $V_{CE(\text{cutoff})} = 16.0\text{ V}$, $I_{C(\text{sat})} = 3.49\text{ mA}$.

## 4. Field-effect transistors (FET), thyristors and oscillators

Whereas a BJT requires continuous base current to maintain collector current, field-effect transistors control a conducting semiconductor channel using an electric field from an insulated or reverse-biased gate; DC gate current is nearly zero *(Theraja Ch. 63, pp. 2364-2374; Bird Ch. 12, pp. 139-141)*.

### 4.1 JFET and MOSFET operation

A **FET** is a **unipolar, voltage-controlled** three-terminal device (gate G, drain D, source S) in which current flows by majority carriers alone.

- **Junction FET (JFET):** A reverse-biased gate-channel p-n junction widens a depletion zone to pinch the conducting channel. At $V_{GS} = 0$, drain current reaches its saturation maximum $I_{DSS}$; at the **pinch-off voltage** $V_P$ (also written $V_{GS(\text{off})}$), the channel closes and $I_D = 0$.
- **MOSFET (Metal-Oxide-Semiconductor FET):** A thin silicon dioxide ($\text{SiO}_2$) insulating layer separates the gate electrode from the channel so input resistance exceeds $10^{12}\ \Omega$. **Depletion MOSFETs** conduct at $V_{GS} = 0$ and can be depleted or enhanced; **Enhancement MOSFETs** (the workhorse of digital CMOS chips and power motor switches) are normally OFF at $V_{GS} = 0$ and conduct only when $V_{GS}$ exceeds a threshold voltage $V_{GS(\text{th})}$.

In the saturation (pinch-off) region of a JFET or depletion MOSFET, **Shockley's equation** relates drain current $I_D$ to gate-source voltage $V_{GS}$:

$$I_D = I_{DSS} \left( 1 - \frac{V_{GS}}{V_P} \right)^2$$

Differentiating $I_D$ with respect to $V_{GS}$ yields the **transconductance** $g_m$ (in siemens, $\text{S}$ or $\text{mS}$):

$$g_{mo} = -\frac{2 I_{DSS}}{V_P}, \qquad g_m = g_{mo}\left( 1 - \frac{V_{GS}}{V_P} \right)$$

| Feature | BJT | FET (JFET / MOSFET) |
|---|---|---|
| Control variable | **Current-controlled** ($I_B$ controls $I_C$) | **Voltage-controlled** ($V_{GS}$ controls $I_D$) |
| Carrier type | Bipolar (electrons and holes) | Unipolar (majority carriers only) |
| Input impedance | Low to medium ($\sim 1\text{ k}\Omega$) | Very high ($10^8\text{ to }10^{14}\ \Omega$) |
| Thermal stability | Prone to thermal runaway | Better thermal stability (negative $I_D$ tempco at high current) |

> [!tip] Quick fact
> A BJT is a **current-controlled bipolar** device; a FET is a **voltage-controlled unipolar** device with very high input impedance.

> [!example] Worked Example 4. JFET drain current and transconductance *(Theraja Ch. 63, Example 63.1, p. 2370)*
> An $n$-channel JFET has $I_{DSS} = 8.7\text{ mA}$ and pinch-off voltage $V_P = -3\text{ V}$. When biased at $V_{GS} = -1\text{ V}$, determine (a) the drain current $I_D$, (b) the maximum transconductance $g_{mo}$ at $V_{GS} = 0$, and (c) the operating transconductance $g_m$.
>
> **Basis.** JFET operating in the pinch-off (constant-current) region; Shockley transfer equation.
>
> **Step 1. Drain current $I_D$**
> $$I_D = I_{DSS}\left(1 - \frac{V_{GS}}{V_P}\right)^2 = (8.7\text{ mA})\left(1 - \frac{-1\text{ V}}{-3\text{ V}}\right)^2 = (8.7\text{ mA})\left(\frac{2}{3}\right)^2 = (8.7\text{ mA})(0.4444) = 3.87\text{ mA}$$
>
> **Step 2. Maximum transconductance $g_{mo}$**
> $$g_{mo} = -\frac{2 I_{DSS}}{V_P} = -\frac{2(8.7\text{ mA})}{-3\text{ V}} = 5.80\text{ mS}$$
>
> **Step 3. Transconductance $g_m$ at $V_{GS} = -1\text{ V}$**
> $$g_m = g_{mo}\left(1 - \frac{V_{GS}}{V_P}\right) = (5.80\text{ mS})\left(1 - \frac{-1\text{ V}}{-3\text{ V}}\right) = (5.80\text{ mS})\left(\frac{2}{3}\right) = 3.87\text{ mS}$$
>
> > [!success] Answer
> > (a) $I_D = 3.87\text{ mA}$; (b) $g_{mo} = 5.80\text{ mS}$; (c) $g_m = 3.87\text{ mS}$.

### 4.2 Thyristors and power switching devices

Mechanical engineers encounter solid-state power switches inside variable-frequency motor drives, soft starters, industrial heater controls, and battery chargers *(Theraja Ch. 64, pp. 2390-2405)*.

- **SCR (Silicon-Controlled Rectifier):** A four-layer ($p$-$n$-$p$-$n$), three-terminal (anode, cathode, gate) unidirectional latching switch. It blocks forward voltage until a brief positive gate current pulse triggers it into low-resistance conduction. Once triggered, the gate loses control; the SCR stays latched ON until anode current falls below its **holding current** $I_H$ (for example, at an AC zero crossing).
- **DIAC:** A bidirectional two-terminal breakover diode that conducts in either direction once voltage exceeds its breakover threshold ($\approx 30\text{ V}$), used to send sharp trigger pulses to a TRIAC.
- **TRIAC:** A bidirectional three-terminal thyristor (equivalent to two anti-parallel SCRs with a common gate) that controls AC power during both half-cycles (light dimmers, universal-motor speed controllers, resistance heaters).
- **UJT (Unijunction Transistor):** A single-junction triggering device exhibiting a negative-resistance region, used in relaxation oscillators to fire SCRs at a controllable phase angle.

![[be-04-fet-transfer-and-scr-vi.webp|480]]
*(a) N-channel JFET Shockley transfer characteristic and operating point from Worked Example 4. (b) SCR $V$-$I$ curve showing forward blocking, gate-controlled breakover, holding current $I_H$, and reverse breakdown. Based on Theraja Ch. 63, p. 2370 and Ch. 64, p. 2398.*

### 4.3 Sinusoidal oscillators and timers

An **oscillator** converts DC power into a continuous periodic AC waveform without an external AC input signal *(Theraja Ch. 65, pp. 2408-2425)*. Sustained sinusoidal oscillation requires the **Barkhausen criterion**:

1. The loop gain magnitude equals unity: $|A\beta| = 1$.
2. The total phase shift around the feedback loop is $0^\circ$ or $360^\circ$ (positive feedback).

| Oscillator type | Frequency-determining network | Governing frequency formula | Typical frequency range |
|---|---|---|---|
| **Wien bridge** | Series-parallel $RC$ bridge | $f_0 = \frac{1}{2\pi R C}$ | Audio ($10\text{ Hz}$ to $1\text{ MHz}$) |
| **RC phase-shift** | Three cascaded $RC$ sections | $f_0 = \frac{1}{2\pi R C \sqrt{6}}$ | Audio ($1\text{ Hz}$ to $100\text{ kHz}$) |
| **Hartley** | Split inductor ($L_1 + L_2$) and $C$ | $f_0 = \frac{1}{2\pi\sqrt{(L_1 + L_2)C}}$ | RF ($100\text{ kHz}$ to $30\text{ MHz}$) |
| **Colpitts** | Split capacitor ($C_1, C_2$ in series) and $L$ | $f_0 = \frac{1}{2\pi\sqrt{L \frac{C_1 C_2}{C_1 + C_2}}}$ | RF ($1\text{ MHz}$ to $500\text{ MHz}$) |
| **Crystal** | Piezoelectric quartz crystal | Fixed by mechanical cut | High-stability clocks |

For non-sinusoidal square waves and time delays, the **555 IC timer** operates in two primary modes: **monostable** (one-shot pulse of width $T = 1.1 R C$) and **astable** (free-running clock with frequency $f = \frac{1.44}{(R_A + 2R_B)C}$).

## 5. Operational amplifiers (Op-Amps)

An **operational amplifier (op-amp)** is a high-gain, direct-coupled differential amplifier packaged as an integrated circuit (such as the classic 741 or LM358) with two inputs: an **inverting input ($-$)** and a **non-inverting input ($+$)** *(Theraja Ch. 68, pp. 2504-2514; Bird Ch. 19, pp. 264-275)*. In plant instrumentation, op-amps amplify millivolt thermocouple and strain-gauge outputs into clean volt-level signals for controllers and data loggers.

### 5.1 Ideal model, virtual short and practical limits

An **ideal op-amp** has infinite open-loop voltage gain ($A_{OL} \to \infty$), infinite input resistance ($R_{\text{in}} \to \infty$), zero output resistance ($R_{\text{out}} = 0$), and infinite bandwidth. Whenever **negative feedback** connects the output back to the inverting ($-$) terminal, those ideal properties yield two golden rules for circuit analysis:

1. **Zero input current:** $i_+ = i_- = 0$ (no current enters either op-amp input pin).
2. **Virtual short:** $v_+ = v_-$ (negative feedback drives the voltage difference between the two inputs to zero). If the $+$ pin is grounded ($v_+ = 0$), the $-$ pin sits at **virtual ground** ($v_- = 0$) even though it is not physically wired to ground.

Three practical parameters limit real op-amps *(Theraja Ch. 68, pp. 2505-2506; Bird Ch. 19, p. 266)*:

- **Common-Mode Rejection Ratio (CMRR):** Ability to amplify a differential sensor signal ($A_d$) while rejecting electrical noise shared equally on both leads ($A_{cm}$):
$$\text{CMRR} = \frac{A_d}{A_{cm}}, \qquad \text{CMRR}_{\text{dB}} = 20 \log_{10}\left(\frac{A_d}{A_{cm}}\right)$$
- **Slew rate (SR):** Maximum rate of change of output voltage, $\text{SR} = \left.\frac{dv_{\text{out}}}{dt}\right|_{\max}$ in $\text{V}/\mu\text{s}$ (typically $0.5\text{ V}/\mu\text{s}$ for a 741).
- **Output saturation:** $v_{\text{out}}$ cannot exceed the DC power supply rails ($\pm V_{CC}$).

> [!tip] Quick fact
> Applying KCL at the inverting input with the **two golden rules** ($i_+ = i_- = 0$ and $v_+ = v_-$) derives every linear op-amp gain equation in two lines.

### 5.2 Core linear op-amp circuits

| Circuit | Closed-loop output equation | Input resistance | Key function |
|---|---|---|---|
| **Inverting amplifier** | $v_{\text{out}} = -\frac{R_f}{R_1} v_{\text{in}}$ | $R_1$ | Scales and inverts signal ($180^\circ$ shift) |
| **Non-inverting amplifier** | $v_{\text{out}} = \left(1 + \frac{R_f}{R_1}\right) v_{\text{in}}$ | $\to \infty$ | Scales without phase inversion |
| **Voltage follower (buffer)** | $v_{\text{out}} = v_{\text{in}}$ ($A_v = +1$) | $\to \infty$ | Isolates a high-impedance sensor from a low-$R$ load |
| **Inverting summer (adder)** | $v_{\text{out}} = -R_f \left(\frac{v_1}{R_1} + \frac{v_2}{R_2} + \frac{v_3}{R_3}\right)$ | $R_1, R_2, R_3$ | Weighted sum or average of multiple signals |
| **Difference amplifier** ($R_f/R_1$ matched) | $v_{\text{out}} = \frac{R_f}{R_1}(v_2 - v_1)$ | Finite | Measures differential voltage across a bridge |
| **Integrator** ($C$ in feedback) | $v_{\text{out}}(t) = -\frac{1}{R_1 C}\int v_{\text{in}}\,dt$ | $R_1$ | Converts acceleration to velocity or ramps a signal |
| **Differentiator** ($C$ at input) | $v_{\text{out}}(t) = -R_f C \frac{dv_{\text{in}}}{dt}$ | Capacitive | Detects rate of change (derivative action) |

![[be-05-opamp-configurations.webp|480]]
*Core negative-feedback op-amp configurations: inverting, non-inverting, voltage follower, and three-input inverting summing amplifier. Based on Theraja Ch. 68, pp. 2507-2509 and Bird Ch. 19, pp. 268-274.*

> [!example] Worked Example 5. Op-amp gain, summing output and CMRR *(Theraja Ch. 68, Examples 68.1-68.2, pp. 2508-2509)*
> Assuming ideal op-amps unless noted: (a) An inverting amplifier has $R_1 = 1\text{ k}\Omega$ and $R_f = 1\text{ M}\Omega$; find its closed-loop voltage gain and input resistance. (b) A three-input inverting summing amplifier has $R_f = 1\text{ M}\Omega$, $R_1 = 250\text{ k}\Omega$, $R_2 = 500\text{ k}\Omega$, $R_3 = 1\text{ M}\Omega$ with inputs $v_1 = -3\text{ V}$, $v_2 = +3\text{ V}$, and $v_3 = +2\text{ V}$; find $v_{\text{out}}$. (c) A non-inverting amplifier has $R_1 = 2\text{ k}\Omega$ and $R_f = 18\text{ k}\Omega$ with $v_{\text{in}} = 0.5\text{ V}$; find $v_{\text{out}}$. (d) A practical instrumentation op-amp has differential gain $A_d = 10\,000$ and common-mode gain $A_{cm} = 0.2$; compute its CMRR in dB.
>
> **Basis.** Ideal virtual-short model for parts (a)-(c); linear-to-dB definition for part (d).
>
> **Step 1. Inverting amplifier (part a)**
> $$A_v = -\frac{R_f}{R_1} = -\frac{1000\text{ k}\Omega}{1\text{ k}\Omega} = -1000$$
> $$R_{\text{in}} = R_1 = 1\text{ k}\Omega \quad (\text{due to virtual ground at the inverting node})$$
>
> **Step 2. Inverting summing amplifier (part b)**
> $$v_{\text{out}} = -\left(\frac{R_f}{R_1}v_1 + \frac{R_f}{R_2}v_2 + \frac{R_f}{R_3}v_3\right)$$
> $$v_{\text{out}} = -\left(\frac{1000\text{ k}\Omega}{250\text{ k}\Omega}(-3\text{ V}) + \frac{1000\text{ k}\Omega}{500\text{ k}\Omega}(+3\text{ V}) + \frac{1000\text{ k}\Omega}{1000\text{ k}\Omega}(+2\text{ V})\right)$$
> $$v_{\text{out}} = -\left(-12\text{ V} + 6\text{ V} + 2\text{ V}\right) = -(-4\text{ V}) = +4.0\text{ V}$$
>
> **Step 3. Non-inverting amplifier (part c)**
> $$A_v = 1 + \frac{R_f}{R_1} = 1 + \frac{18\text{ k}\Omega}{2\text{ k}\Omega} = 10$$
> $$v_{\text{out}} = A_v v_{\text{in}} = (10)(0.5\text{ V}) = 5.0\text{ V}$$
>
> **Step 4. Common-Mode Rejection Ratio (part d)**
> $$\text{CMRR} = \frac{A_d}{A_{cm}} = \frac{10\,000}{0.2} = 50\,000$$
> $$\text{CMRR}_{\text{dB}} = 20 \log_{10}(50\,000) = 20(4.6990) = 93.98\text{ dB}$$
>
> > [!success] Answer
> > (a) $A_v = -1000$, $R_{\text{in}} = 1\text{ k}\Omega$; (b) $v_{\text{out}} = +4.0\text{ V}$; (c) $v_{\text{out}} = 5.0\text{ V}$; (d) $\text{CMRR} = 50\,000$ ($93.98\text{ dB}$).

## 6. Digital electronics: number systems, logic gates and flip-flops

Analog circuits process continuously varying voltages, whereas **digital circuits** operate strictly between two discrete logic voltage levels: **HIGH (1)** and **LOW (0)** *(Theraja Ch. 69, pp. 2526-2540; Ch. 70-72, pp. 2556-2690)*. Modern PLCs, CNC machines, and digital panel meters encode sensor measurements as binary words so noise below the logic switching threshold cannot corrupt the signal.

### 6.1 Number systems and base conversion

Four positional number bases appear in engineering computing and digital instrumentation *(Theraja Ch. 69, pp. 2526-2538)*:

| System | Base (radix) | Digits used | Grouping relation to binary |
|---|---|---|---|
| **Binary** | $2$ | $0, 1$ | Fundamental machine bit |
| **Octal** | $8$ | $0\text{ to }7$ | $1\text{ octal digit} = 3\text{ bits}$ |
| **Decimal** | $10$ | $0\text{ to }9$ | Human standard |
| **Hexadecimal** | $16$ | $0\text{ to }9, \text{A}(10)\text{ to }\text{F}(15)$ | $1\text{ hex digit} = 4\text{ bits}$ (1 nibble) |

To convert a decimal integer to base $b$, divide repeatedly by $b$ and read the remainders from bottom (MSB) to top (LSB). To convert from base $b$ back to decimal, sum each digit multiplied by its positional weight $b^k$. Binary-to-octal and binary-to-hex conversions require no division: group bits from the binary point in threes (octal) or fours (hex).

### 6.2 Logic gates, Boolean algebra and De Morgan's theorems

Logic gates implement Boolean operations in hardware *(Theraja Ch. 70, pp. 2556-2575; Ch. 71, pp. 2586-2605)*:

- **AND** ($Y = A \cdot B$): output is $1$ only when every input is $1$.
- **OR** ($Y = A + B$): output is $1$ when at least one input is $1$.
- **NOT** ($Y = \overline{A}$): inverts the logic state.
- **NAND** ($Y = \overline{A \cdot B}$) and **NOR** ($Y = \overline{A + B}$): **universal gates**, because any Boolean function can be constructed using only NAND gates or only NOR gates.
- **XOR** ($Y = A \oplus B = \overline{A}B + A\overline{B}$): output is $1$ when the two inputs differ (core of binary addition).
- **XNOR** ($Y = \overline{A \oplus B}$): output is $1$ when the two inputs match (equality comparator).

Core Boolean identities simplify multi-gate expressions before wiring:

| Law / Theorem | OR form | AND form |
|---|---|---|
| Identity | $A + 0 = A$ | $A \cdot 1 = A$ |
| Null / Dominance | $A + 1 = 1$ | $A \cdot 0 = 0$ |
| Idempotent | $A + A = A$ | $A \cdot A = A$ |
| Complement | $A + \overline{A} = 1$ | $A \cdot \overline{A} = 0$ |
| Absorption | $A + AB = A$ | $A(A + B) = A$ |
| **De Morgan's Theorems** | $\overline{A + B} = \overline{A} \cdot \overline{B}$ | $\overline{A \cdot B} = \overline{A} + \overline{B}$ |

> [!tip] Quick fact
> **NAND** and **NOR** are the two **universal logic gates**. **De Morgan's rule** is "break the bar, change the sign": inverting an OR becomes an AND of inverted inputs, and inverting an AND becomes an OR of inverted inputs.

### 6.3 Combinational and sequential logic (flip-flops)

A **combinational circuit** (half adder, full adder, multiplexer, decoder) has outputs determined solely by its present inputs, with no memory. A **sequential circuit** adds feedback memory elements called **flip-flops**, whose next state $Q_{n+1}$ depends on both present inputs and the stored state $Q_n$ at a clock edge *(Theraja Ch. 72, pp. 2632-2665)*:

| Flip-flop type | Inputs | Key behavior on active clock edge | Primary use |
|---|---|---|---|
| **SR** | $S$ (Set), $R$ (Reset) | $S=1, R=0 \to Q=1$; $S=0, R=1 \to Q=0$; $S=R=1$ is **invalid (forbidden)** | Basic latch |
| **JK** | $J, K$ | Resolves SR invalid state: $J=K=1$ **toggles** $Q_{n+1} = \overline{Q}_n$ | Universal flip-flop, counters |
| **D (Data/Delay)** | $D$ | Captures input directly: $Q_{n+1} = D$ | Shift registers, data latches |
| **T (Toggle)** | $T$ | $T=0$ holds; $T=1$ toggles $Q_{n+1} = \overline{Q}_n$ (divides clock frequency by 2) | Binary ripple counters |

![[be-06-logic-gates-and-flipflops.webp|480]]
*(a) Summary of basic and universal logic gates. (b) Rising-edge clocked JK flip-flop timing diagram illustrating Set, Hold, Reset, and Toggle states. Based on Theraja Ch. 70, pp. 2557-2572 and Ch. 72, pp. 2645-2652.*

> [!example] Worked Example 6. Number-base conversion and Boolean simplification *(Theraja Ch. 69, pp. 2528-2536 & Ch. 71, pp. 2590-2596 basis)*
> (a) Convert the decimal integer $213_{10}$ into binary, octal, and hexadecimal. (b) Simplify the Boolean expression $F = \overline{A + B} + \overline{A}B$ using De Morgan's theorem and Boolean identities.
>
> **Basis.** Repeated division by 2 for binary conversion; 3-bit and 4-bit grouping for octal and hex; standard Boolean algebra axioms.
>
> **Step 1. Convert $213_{10}$ to binary by repeated division by $2$**
> $$213 \div 2 = 106\text{ R }1 \quad (\text{LSB})$$
> $$106 \div 2 = 53\text{ R }0$$
> $$53 \div 2 = 26\text{ R }1$$
> $$26 \div 2 = 13\text{ R }0$$
> $$13 \div 2 = 6\text{ R }1$$
> $$6 \div 2 = 3\text{ R }0$$
> $$3 \div 2 = 1\text{ R }1$$
> $$1 \div 2 = 0\text{ R }1 \quad (\text{MSB})$$
> Reading remainders from bottom to top gives $213_{10} = 11010101_2$.
>
> **Step 2. Group binary bits into octal (3-bit) and hexadecimal (4-bit)**
> $$\text{Octal: } (011)(010)(101)_2 = 325_8$$
> $$\text{Hexadecimal: } (1101)(0101)_2 = \text{D}5_{16} \quad (\text{since } 1101_2 = 13_{10} = \text{D})$$
>
> **Step 3. Simplify $F = \overline{A + B} + \overline{A}B$**
> $$F = \overline{A}\cdot\overline{B} + \overline{A}B \quad (\text{De Morgan's theorem})$$
> $$F = \overline{A}(\overline{B} + B) \quad (\text{Distributive law})$$
> $$F = \overline{A}(1) = \overline{A} \quad (\text{Complement and identity laws})$$
>
> > [!success] Answer
> > (a) $213_{10} = 11010101_2 = 325_8 = \text{D}5_{16}$; (b) $F = \overline{A}$ (a single NOT gate replaces the original four-gate network).

## 7. Electrical and electronic measuring instruments

Measuring current, voltage, resistance, power, and waveforms accurately requires understanding both the electromechanical pointer movements on switchboards and the solid-state electronic instruments on laboratory benches *(Theraja Ch. 10, pp. 376-395; Ch. 73, pp. 2696-2735; Bird Ch. 10, pp. 104-126)*.

### 7.1 Indicating instrument mechanics and movement types

Every analog indicating pointer instrument requires three opposing torques to settle cleanly at a reading *(Theraja Ch. 10, pp. 377-379)*:

1. **Deflecting torque ($T_d$):** Produced by the electrical quantity being measured (magnetic, thermal, or electrostatic effect); pushes the pointer upscale from zero.
2. **Controlling (restoring) torque ($T_c$):** Supplied by spiral hairsprings (or gravity weights) opposing $T_d$ so the pointer stops where $T_d = T_c$ and returns to zero when power is removed.
3. **Damping torque:** Absorbs oscillation energy so the pointer settles rapidly without hunting around its final reading (air friction, fluid friction, or eddy-current damping).

| Movement type | Supply measured | Deflecting torque law | Scale shape | Damping method |
|---|---|---|---|---|
| **PMMC (D'Arsonval)** | **DC only** (average value) | $T_d \propto I$ | **Uniform (linear)** | Eddy-current (aluminum former) |
| **Moving-Iron (MI)** | **Both DC and AC** (RMS value) | $T_d \propto I^2$ | **Non-uniform (cramped at low end)** | Air friction |
| **Electrodynamometer** | **Both DC and AC** (RMS / true power) | $T_d \propto I_1 I_2$ or $P = VI\cos\phi$ | Uniform for wattmeters; cramped for ammeters/voltmeters | Air friction |

> [!tip] Quick fact
> A **PMMC (D'Arsonval)** movement reads **DC only** (if fed pure AC at 60 Hz, the pointer vibrates around zero because the average torque is zero) and has a **linear scale**. **Moving-iron** instruments deflect proportionally to $I^2$, so they read true RMS on both DC and AC with a non-linear scale.

### 7.2 Extending meter range: shunts, multipliers and loading effect

A bare PMMC coil is delicate, typically reaching full-scale deflection (FSD) at $I_m = 50\ \mu\text{A}$ to $50\text{ mA}$ with coil resistance $R_m$ *(Theraja Ch. 10, pp. 390-392; Ch. 73, pp. 2700-2706; Bird Ch. 10, pp. 108-112)*.

- **DC Ammeter (connected in series with the load):** A low-resistance **shunt** ($R_{sh}$) wired **in parallel** with the movement bypasses the excess current $I_{sh} = I - I_m$. Since the coil and shunt share the same voltage drop $I_m R_m = I_{sh} R_{sh}$:

$$R_{sh} = \frac{I_m R_m}{I - I_m} = \frac{R_m}{m - 1}, \qquad \text{multiplying power } m = \frac{I}{I_m} = 1 + \frac{R_m}{R_{sh}}$$

- **DC Voltmeter (connected in parallel across the load):** A high-resistance **multiplier** ($R_{\text{mult}}$) wired **in series** with the movement drops the excess voltage $V - I_m R_m$:

$$R_{\text{mult}} = \frac{V - I_m R_m}{I_m} = \frac{V}{I_m} - R_m = R_m (n - 1), \qquad n = \frac{V}{V_m}$$

**Voltmeter sensitivity** ($S_v = 1/I_m$, in $\Omega/\text{V}$) determines the meter's total input resistance $R_v = S_v \times V_{\text{range}}$. Connecting a low-$R_v$ voltmeter across a high-resistance circuit draws parallel current and drags down the measured voltage (**voltmeter loading effect**). Digital voltmeters (DVMs) avoid loading error by placing a high-impedance FET or op-amp buffer ($R_{\text{in}} \ge 10\text{ M}\Omega$) at the input *(Theraja Ch. 73, pp. 2705-2714)*.

### 7.3 Resistance measurement, Wheatstone bridge and CRO

- **Series and shunt ohmmeters:** Measure moderate resistance directly using an internal battery and PMMC movement; the series ohmmeter reads $0\ \Omega$ at full-scale deflection (right) and $\infty\ \Omega$ at zero deflection (left).
- **Megger (Megohmmeter):** Uses a hand-cranked or electronic high-voltage DC generator ($500\text{ to }2500\text{ V}$) to test motor winding and cable **insulation resistance** in megaohms.
- **Wheatstone bridge:** A four-arm null-deflection precision resistance bridge (known ratio arms $P, Q$, adjustable standard $S$, unknown $R_x$). When the central galvanometer reads zero current ($I_G = 0$), opposite arm products are equal *(Theraja Ch. 10, p. 405; Bird Ch. 10, p. 117)*:

$$R_x = \frac{P}{Q} \cdot S$$

- **Cathode-Ray Oscilloscope (CRO) and Digital Storage Oscilloscope (DSO):** Displays instantaneous voltage waveforms versus time ($v(t)$) to measure peak-to-peak amplitude, period $T$, frequency $f = 1/T$, and phase angle $\phi$. In X-Y mode, feeding a known frequency $f_x$ to the horizontal plates and an unknown frequency $f_y$ to the vertical plates traces a stationary **Lissajous figure** whose tangency counts give the exact frequency ratio *(Theraja Ch. 73, pp. 2722-2726)*:

$$\frac{f_y}{f_x} = \frac{N_h}{N_v} = \frac{\text{horizontal tangencies (top or bottom)}}{\text{vertical tangencies (left or right)}}$$

![[be-07-pmmc-shunt-multiplier-bridge.webp|480]]
*(a) PMMC range extension using a parallel shunt (ammeter) and series multiplier (voltmeter). (b) Balanced Wheatstone bridge. (c) CRO Lissajous patterns for 1:1, 2:1, and 3:2 frequency ratios. Based on Theraja Ch. 10, p. 390 and Ch. 73, p. 2724.*

> [!example] Worked Example 7. PMMC shunt, multiplier and Wheatstone bridge *(Theraja Ch. 10, Example 10.10, p. 391; Bird Ch. 10, p. 117)*
> A PMMC instrument reaches full-scale deflection at $V_m = 50\text{ mV}$ and $I_m = 10\text{ mA}$. Determine (a) the coil resistance $R_m$, (b) the parallel shunt resistance $R_{sh}$ needed to convert it into a $0\text{-}10\text{ A}$ DC ammeter, (c) the series multiplier resistance $R_{\text{mult}}$ and sensitivity $S_v$ needed to convert it into a $0\text{-}250\text{ V}$ DC voltmeter, and (d) the unknown resistance $R_x$ in a balanced Wheatstone bridge with $P = 100\ \Omega$, $Q = 1000\ \Omega$, and $S = 452\ \Omega$.
>
> **Basis.** Linear PMMC coil; exact KCL/KVL range-extension equations; zero galvanometer current at bridge null.
>
> **Step 1. Coil resistance $R_m$**
> $$R_m = \frac{V_m}{I_m} = \frac{50 \times 10^{-3}\text{ V}}{10 \times 10^{-3}\text{ A}} = 5.0\ \Omega$$
>
> **Step 2. Ammeter shunt resistance $R_{sh}$ for $0\text{-}10\text{ A}$ range**
> $$I_{sh} = I - I_m = 10\text{ A} - 0.010\text{ A} = 9.99\text{ A}$$
> $$R_{sh} = \frac{I_m R_m}{I - I_m} = \frac{(0.010\text{ A})(5.0\ \Omega)}{9.99\text{ A}} = 0.005005\ \Omega = 5.01\text{ m}\Omega$$[^theraja-shunt-10-10]
>
> **Step 3. Voltmeter multiplier resistance $R_{\text{mult}}$ and sensitivity $S_v$ for $0\text{-}250\text{ V}$ range**
> $$R_{\text{mult}} = \frac{V - V_m}{I_m} = \frac{250\text{ V} - 0.050\text{ V}}{0.010\text{ A}} = 24\,995\ \Omega = 24.995\text{ k}\Omega$$
> $$S_v = \frac{1}{I_m} = \frac{1}{0.010\text{ A}} = 100\ \Omega/\text{V}$$
>
> **Step 4. Balanced Wheatstone bridge unknown resistance $R_x$**
> $$R_x = \frac{P}{Q}\cdot S = \frac{100\ \Omega}{1000\ \Omega}(452\ \Omega) = 45.2\ \Omega$$
>
> > [!success] Answer
> > (a) $R_m = 5.0\ \Omega$; (b) $R_{sh} = 5.01\text{ m}\Omega$ ($0.005005\ \Omega$); (c) $R_{\text{mult}} = 24.995\text{ k}\Omega$, $S_v = 100\ \Omega/\text{V}$; (d) $R_x = 45.2\ \Omega$.

## 8. Industrial sensors, transducers, relays and plant instrumentation

Mechanical engineers spend far more time reading temperature, pressure, flow, speed, level, and humidity instruments on boilers, turbines, chillers, and engines than designing transistor boards. Every industrial measurement chain follows four functional stages: a **primary sensing element (sensor/transducer)** converts a physical variable into an electrical or mechanical signal, a **signal conditioner** (bridge, op-amp) amplifies and filters it, a **transmitter or relay** carries it across the plant, and an **indicator or controller** displays or acts on it *(Theraja Ch. 73, pp. 2696-2697)*.

### 8.1 Transducers, relays and standard transmission loops

> [!info] Transducer and sensor
> A **transducer** converts energy from one physical form into another (for example, thermal energy into electrical EMF, or fluid pressure into mechanical shaft rotation). **Active (self-generating) transducers** such as thermocouples and piezoelectric crystals produce an output voltage without external power; **passive transducers** such as RTDs, thermistors, and strain gauges change resistance, capacitance, or inductance and require an external excitation supply.

> [!info] Relay (instrumentation definition)
> In instrumentation and control, a **relay** is a device whose function is to pass on information in an unchanged form or in some modified form.
>
> Electromechanical relays use a small control-coil current to close heavy power contacts (galvanic isolation and power amplification); pneumatic and electronic signal relays repeat, boost, invert, or select process signals along an instrument loop.

> [!tip] Quick fact
> Board-tested instrumentation wording: a **relay** is defined as a device whose function is to pass on information in an unchanged form or in some modified form.

Standard industrial analog transmitters convert sensor readings into a **4-20 mA DC current loop** (or **3-15 psig** in pneumatic plants). Current loops resist voltage drop across long plant cable runs, and the "live zero" at $4\text{ mA}$ immediately distinguishes a valid zero-scale reading ($4\text{ mA}$) from a broken wire or dead power supply ($0\text{ mA}$). For a linear instrument span from $X_{\min}$ to $X_{\max}$:

$$X = X_{\min} + \frac{I - 4\text{ mA}}{16\text{ mA}}(X_{\max} - X_{\min})$$

### 8.2 Temperature measurement: thermocouples, RTDs, thermistors and pyrometers

Industrial temperature sensors span from cryogenic refrigeration lines to $1800\,^\circ\text{C}$ boiler furnaces, and the Philippine ME board tests their exact operating principles heavily:

> [!info] Seebeck effect and thermocouple
> The **Seebeck effect** is the generation of a small electromotive force (EMF) around a closed circuit of two dissimilar metal wires whenever their two junctions are held at different temperatures ($T_1 \ne T_0$).
>
> A **thermocouple** uses this Seebeck voltage ($E \approx S(T_1 - T_0)$, typically $10\text{ to }60\ \mu\text{V}/{}^\circ\text{C}$) to measure temperature. Because the sensing junction is just a tiny welded bead of two wires, a thermocouple is **small, rugged, inexpensive, and fast-responding**. That combination makes it the standard thermometer in research and engineering laboratories. Common industrial pairs include **Type K** (Chromel-Alumel, $-200\text{ to }1260\,^\circ\text{C}$) and **Type J** (Iron-Constantan).

- **Resistance Temperature Detector (RTD):** Uses the predictable positive temperature coefficient of pure platinum wire (**Pt100**: $R_0 = 100\ \Omega$ at $0\,^\circ\text{C}$, $\alpha = 0.00385\ /{}^\circ\text{C}$), directly applying the linear resistance-temperature relation $R_T = R_0[1 + \alpha(T - T_0)]$ from [[Electrical fundamentals & circuits]]. More accurate and stable than thermocouples below $600\,^\circ\text{C}$, but slower and more fragile.
- **Thermistor:** Sintered metal-oxide semiconductor bead with a large **negative** temperature coefficient (NTC), giving very high sensitivity over narrow ranges ($-50\text{ to }150\,^\circ\text{C}$) at the cost of a strongly nonlinear response.
- **Pyrometer:** A **high-temperature thermometer** used where contact probes would melt, such as measuring **high-temperature flue gases / stack temperatures** and **furnace interiors**.
  - **Thermocouple pyrometer:** Measures elevated temperatures using the voltage generated at the junction of two dissimilar metal wires protected inside a ceramic thermowell.
  - **Optical pyrometer:** A non-contact **furnace-interior** instrument that determines temperature by **matching the visible luminosity (brightness)** of a calibrated heated filament against the glowing hot body (disappearing-filament method).
  - **Radiation pyrometer:** Focuses total thermal radiation (infrared plus visible) onto a thermopile detector via lenses or mirrors without touching the hot target.

> [!tip] Quick fact
> Four recurring board temperature pairings: **Seebeck effect** = EMF from temperature difference between dissimilar-metal junctions; **thermocouple** = small and fast-responding lab/engineering thermometer; **pyrometer** = high-temperature thermometer for hot gases and stack temperature; **optical pyrometer** = measures furnace-interior temperature by matching luminosity of the hot body.

### 8.3 Pressure, flow, speed, level, humidity and specialized plant instruments

Mechanical plant rooms and HVAC systems rely on dedicated instruments whose physical mechanisms and board definitions belong in every ME's toolkit:

| Instrument | Physical quantity measured | Working principle and critical plant rule |
|---|---|---|
| **Bourdon-tube pressure gauge** | Gauge pressure (most common gauge in boiler **firerooms**) | Curved oval-section C-tube (brass, bronze, or stainless steel) straightens slightly under internal pressure and turns a geared pointer. On **steam service**, always fit a **loop (pigtail / siphon) in the pipe** so condensed water fills the loop and prevents hot live steam from reaching and annealing the Bourdon tube. |
| **Hot-wire anemometer** | Fluid **velocity of flow** (air/gas ducts, turbulence) | A tiny electrically heated platinum or tungsten wire sits in the airstream; **the rate of convective heat loss from the sensing element is a function of flow velocity** (King's law), shifting wire resistance or the feedback current needed to hold constant temperature. |
| **Tachometer** | Rotational **speed** (revolutions per minute, rpm, of a rotating shaft) | Mechanical centrifugal flyweights, DC tachometer generator ($V \propto N$), or non-contact optical/magnetic pulse pickup counting shaft revolutions per unit time. |
| **Pneumercator** | **Liquid level** (in fuel tanks, boiler sumps, ships' tanks) | Hydrostatic air-bubbler gauge: compressed air balances the liquid head at the bottom of a dip tube so the gauge pressure reads tank depth directly. |
| **Psychrometer** | **Relative humidity (RH)** of atmospheric air (human comfort factor) | Pairs a **dry-bulb thermometer** and a wetted-wick **wet-bulb thermometer** (sling or aspirated); evaporative cooling lowers wet-bulb temperature in proportion to air dryness. |
| **Dunmore resistance hygrometer** | **Relative humidity** in HVAC and refrigeration systems | Wire-wound coil coated with hygroscopic **lithium chloride ($\text{LiCl}$)** film whose electrical resistance drops as ambient moisture increases (narrow RH range per cell, high precision). |
| **Ion-exchange resistance hygrometer** | **Relative humidity** in HVAC and refrigeration systems | Sulfonated polystyrene (Pope cell) resin surface whose ionic electrical resistance changes across a wide relative humidity span ($10\text{ to }99\%\text{ RH}$). |
| **Chronoscope** | **Very short time intervals** (precision timing) | High-resolution electromechanical or electronic timer resolving milliseconds or microseconds. |
| **Seismograph** | **Intensity of earthquakes** (ground vibration) | Inertial suspended mass coupled to a recorder or electromagnetic pickup that measures relative earth displacement during seismic waves. |
| **Strain gauge & LVDT** | Mechanical strain / linear displacement | Foil strain gauge shifts resistance via $\Delta R/R = G_F \varepsilon$ (measured in a Wheatstone bridge); **LVDT** (Linear Variable Differential Transformer) shifts secondary coil coupling linearly with core displacement. |

> [!tip] Quick fact
> **Bourdon steam-pressure gauge rule:** Most gauges in a boiler fireroom are **Bourdon-tube type**, and a steam Bourdon gauge is always fitted with a **loop (siphon) in the pipe** to trap condensate and prevent live steam from damaging the elastic tube.

> [!tip] Quick fact
> **HVAC humidity sensors:** Atmospheric comfort RH is measured with a **psychrometer**; electronic refrigeration and air-conditioning humidity controls use **Dunmore resistance** or **ion-exchange resistance** hygrometers.

![[be-08-industrial-sensors-and-bourdon.webp|480]]
*(a) Thermocouple Seebeck circuit with hot and cold reference junctions. (b) Bourdon-tube steam pressure gauge protected by a condensate-filled siphon loop. (c) Linear 4-20 mA transmitter scaling curve for Worked Example 8.*

> [!example] Worked Example 8. Thermocouple, Pt100 RTD and 4-20 mA transmitter scaling *(Board-format applied instrumentation problem)*
> In a boiler flue-gas monitoring loop: (a) A Type K thermocouple with mean Seebeck sensitivity $S = 41\ \mu\text{V}/{}^\circ\text{C}$ has its reference junction at $25\,^\circ\text{C}$ and its hot junction at $425\,^\circ\text{C}$; find the output EMF. (b) A Pt100 RTD ($R_0 = 100\ \Omega$ at $0\,^\circ\text{C}$, $\alpha = 0.00385\ /{}^\circ\text{C}$) reads $R_T = 157.75\ \Omega$; find the process temperature. (c) A linear $4\text{-}20\text{ mA}$ temperature transmitter calibrated for $0\text{ to }300\,^\circ\text{C}$ outputs $12.8\text{ mA}$; find the indicated temperature.
>
> **Basis.** Constant mean Seebeck coefficient over the span; linear Pt100 temperature-resistance model; linear live-zero current-loop scaling.
>
> **Step 1. Thermocouple Seebeck EMF (part a)**
> $$E = S(T_1 - T_0) = (41 \times 10^{-6}\text{ V}/{}^\circ\text{C})(425\,^\circ\text{C} - 25\,^\circ\text{C}) = (41 \times 10^{-6})(400) = 0.01640\text{ V} = 16.40\text{ mV}$$
>
> **Step 2. Pt100 RTD temperature from resistance (part b)**
> $$R_T = R_0[1 + \alpha(T - 0)] \implies T = \frac{(R_T / R_0) - 1}{\alpha}$$
> $$T = \frac{(157.75\ \Omega / 100\ \Omega) - 1}{0.00385\ /{}^\circ\text{C}} = \frac{0.5775}{0.00385\ /{}^\circ\text{C}} = 150.0\,^\circ\text{C}$$
>
> **Step 3. 4-20 mA transmitter temperature reading (part c)**
> $$T = T_{\min} + \frac{I - 4\text{ mA}}{20\text{ mA} - 4\text{ mA}}(T_{\max} - T_{\min})$$
> $$T = 0\,^\circ\text{C} + \frac{12.8\text{ mA} - 4.0\text{ mA}}{16.0\text{ mA}}(300\,^\circ\text{C} - 0\,^\circ\text{C}) = (0.55)(300\,^\circ\text{C}) = 165.0\,^\circ\text{C}$$
>
> > [!success] Answer
> > (a) $E = 16.40\text{ mV}$; (b) $T = 150.0\,^\circ\text{C}$; (c) $T = 165.0\,^\circ\text{C}$ ($55\%$ of full span).

## 9. Self-checks

> [!question]- 1. Why does raising the temperature of an intrinsic silicon crystal lower its electrical resistance, whereas raising the temperature of a copper wire increases its resistance?
> > [!success]- Answer
> > Copper already has a fixed, high density of free conduction electrons; heating increases lattice vibrations, which scatter electrons more frequently and raise resistance (positive temperature coefficient). Intrinsic silicon has few free carriers at room temperature; heating breaks covalent bonds exponentially faster than scattering increases, creating many new electron-hole pairs and lowering resistance (negative temperature coefficient).

> [!question]- 2. A full-wave rectifier is fed from a $20\text{ V}_{\text{rms}}$ transformer secondary. Compare the minimum diode PIV rating required for a two-diode center-tapped circuit versus a four-diode bridge circuit (assuming $20\text{ V}_{\text{rms}}$ across each half-winding for the center-tapped transformer).
> > [!success]- Answer
> > Peak voltage per winding is $V_{sm} = 20\sqrt{2} = 28.28\text{ V}$. The four-diode bridge requires $\text{PIV} \ge V_{sm} = 28.28\text{ V}$, whereas the center-tapped full-wave rectifier subjects the reverse-biased diode to the sum of both half-windings, so $\text{PIV} \ge 2V_{sm} = 56.57\text{ V}$.

> [!question]- 3. A BJT has $\alpha_{\text{dc}} = 0.99$. If its base current is $I_B = 25\ \mu\text{A}$ in the active region, what are $\beta_{\text{dc}}$, $I_C$, and $I_E$?
> > [!success]- Answer
> > $\beta_{\text{dc}} = \alpha / (1 - \alpha) = 0.99 / 0.01 = 99$. Then $I_C = \beta I_B = 99(25\ \mu\text{A}) = 2.475\text{ mA}$, and $I_E = I_C + I_B = 2.500\text{ mA}$.

> [!question]- 4. Why can a JFET or MOSFET amplifier measure a high-impedance piezoelectric sensor without loading it down, whereas a common-emitter BJT stage often needs a buffer?
> > [!success]- Answer
> > A BJT draws continuous base current through its forward-biased base-emitter junction, so its input impedance stays near $1\text{ k}\Omega$. A FET is voltage-controlled through a reverse-biased gate junction (JFET) or insulated $\text{SiO}_2$ gate (MOSFET), giving an input impedance of $10^8\text{ to }10^{14}\ \Omega$ that draws negligible current from the sensor.

> [!question]- 5. In an ideal inverting op-amp with $R_1 = 10\text{ k}\Omega$ and $R_f = 50\text{ k}\Omega$, the supply rails are $\pm 12\text{ V}$. What is $v_{\text{out}}$ when $v_{\text{in}} = +3.0\text{ V}$?
> > [!success]- Answer
> > The linear formula predicts $v_{\text{out}} = -(50/10)(3.0\text{ V}) = -15\text{ V}$, which exceeds the $-12\text{ V}$ supply rail. The op-amp saturates at approximately $-12\text{ V}$ (clipping the signal).

> [!question]- 6. Which single property distinguishes a JK flip-flop from an SR flip-flop, and how does it enable binary counting?
> > [!success]- Answer
> > When both inputs are HIGH ($S=R=1$), an SR flip-flop enters an invalid/indeterminate state. A JK flip-flop with $J=K=1$ cleanly toggles its output ($Q_{n+1} = \overline{Q}_n$) on every active clock edge. Each stage divides the clock frequency by 2 to form a binary counter.

> [!question]- 7. What happens if a DC PMMC ammeter is connected directly across a $12\text{ V}$ battery in parallel instead of in series with a load?
> > [!success]- Answer
> > An ammeter has very low internal resistance (its coil in parallel with a milliohm shunt). Placing it in parallel across a stiff voltage source creates a near short circuit, driving destructive current that blows the meter fuse or burns out the coil and shunt.

> [!question]- 8. Why must a Bourdon-tube pressure gauge installed on a steam boiler header include a pigtail siphon loop?
> > [!success]- Answer
> > The loop traps condensed water to form a liquid barrier between the live steam line and the gauge. Without it, high-temperature steam directly heats the elastic Bourdon tube, causing thermal expansion error, loss of spring temper (annealing), and premature failure.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Rectifier DC output, PIV and Zener regulator sizing
- **Spot it:** Transformer secondary $V_{\text{rms}}$ or $V_m$, half-wave / center-tap / bridge rectifier, or Zener diode with $V_{\text{in}}$, $R_s$, $R_L$, $V_Z$.
- **3-Minute Steps:**
  1. Convert $V_{\text{rms}} \to V_{sm} = \sqrt{2}\,V_{\text{rms}}$.
  2. Subtract diode drops ($1V_B$ for half-wave or center-tap; $2V_B$ for bridge) to get $V_{Lm}$ and $I_{Lm}$.
  3. Compute $V_{\text{dc}} = V_{Lm}/\pi$ (HW) or $2V_{Lm}/\pi$ (FW), and check PIV ($2V_{sm}$ for center-tap, $V_{sm}$ for bridge).
  4. For Zener regulators: $I_{\text{total}} = (V_{\text{in}} - V_Z)/R_s$, $I_L = V_Z/R_L$, $I_Z = I_{\text{total}} - I_L$, $P_Z = V_Z I_Z$.
- **Traps & conventions:** Using $V_{\text{rms}}$ directly in $2V_m/\pi$ instead of converting to peak $V_m$; forgetting two diode drops in a bridge; confusing center-tap PIV ($2V_{sm}$) with bridge PIV ($V_{sm}$).
- **Sanity check:** Full-wave $V_{\text{dc}}$ is always $\approx 0.637 V_m \approx 0.90 V_{\text{rms}}$ (ideal), and $I_Z$ must be $\ge 0$ for regulation to hold.

### Pattern 2: BJT current gains and voltage-divider Q-point
- **Spot it:** NPN/PNP transistor given $\alpha$ or $\beta$, $V_{CC}$, $R_1, R_2, R_C, R_E$.
- **3-Minute Steps:**
  1. Convert $\alpha \leftrightarrow \beta$ via $\beta = \alpha/(1 - \alpha)$ if needed.
  2. Find $V_{\text{th}} = V_{CC} R_2/(R_1 + R_2)$ and $R_{\text{th}} = R_1 R_2/(R_1 + R_2)$.
  3. Compute $I_B = (V_{\text{th}} - 0.7)/[R_{\text{th}} + (\beta + 1)R_E]$, then $I_C = \beta I_B$ and $I_E = (\beta + 1)I_B$.
  4. Find $V_{CE} = V_{CC} - I_C R_C - I_E R_E$ and verify $0.2\text{ V} < V_{CE} < V_{CC}$ (active region).
- **Traps & conventions:** Forgetting to multiply $R_E$ by $(\beta + 1)$ when reflecting it to the base loop; omitting $V_{BE} = 0.7\text{ V}$ for silicon.
- **Sanity check:** A well-centered Q-point sits near $V_{CE} \approx V_{CC}/2$ and $I_C \approx I_{C(\text{sat})}/2$.

### Pattern 3: JFET Shockley current and Op-Amp closed-loop gain
- **Spot it:** JFET with $I_{DSS}, V_P, V_{GS}$; or op-amp with $R_1, R_f$ (inverting, non-inverting, summing, or CMRR).
- **3-Minute Steps:**
  1. JFET: compute ratio $u = 1 - V_{GS}/V_P$ (note both $V_{GS}$ and $V_P$ share the same sign, so $V_{GS}/V_P > 0$); then $I_D = I_{DSS} u^2$ and $g_m = (-2I_{DSS}/V_P)u$.
  2. Op-amp inverting: $A_v = -R_f/R_1$; non-inverting: $A_v = 1 + R_f/R_1$; summing: $v_{\text{out}} = -R_f \sum (v_i/R_i)$.
  3. CMRR in dB: $20\log_{10}(A_d / A_{cm})$.
- **Traps & conventions:** Dropping the minus sign on inverting gain; using $10\log_{10}$ instead of $20\log_{10}$ for voltage-ratio CMRR; letting $v_{\text{out}}$ exceed $\pm V_{CC}$ supply rails.
- **Sanity check:** For a JFET, $0 \le I_D \le I_{DSS}$ whenever $|V_{GS}| \le |V_P|$; non-inverting op-amp gain is always $\ge +1$.

### Pattern 4: Number-base conversion and Boolean simplification
- **Spot it:** Convert decimal/binary/octal/hex, or simplify a gate expression with overbars.
- **3-Minute Steps:**
  1. Decimal to binary: repeated division by 2 (read remainders upward), then group 3 bits for octal or 4 bits for hex.
  2. Boolean expressions: apply De Morgan's rule first ($\overline{A+B} = \overline{A}\overline{B}$, $\overline{AB} = \overline{A}+\overline{B}$), factor common terms, and eliminate $X + \overline{X} = 1$ or $X + XY = X$.
- **Traps & conventions:** Reading remainders top-to-bottom instead of bottom-to-top; grouping binary bits from the left instead of from the binary point.
- **Sanity check:** Test any simplified Boolean formula with a 2- or 4-row truth table check.

### Pattern 5: PMMC ammeter shunt, voltmeter multiplier and Wheatstone bridge
- **Spot it:** Moving-coil meter with $I_m$ and $R_m$ (or $V_m$) extended to range $I$ or $V$; or balanced 4-resistor bridge.
- **3-Minute Steps:**
  1. Find $V_m = I_m R_m$ (if not given).
  2. Ammeter shunt (parallel): $R_{sh} = I_m R_m / (I - I_m)$.
  3. Voltmeter multiplier (series): $R_{\text{mult}} = (V - V_m)/I_m$.
  4. Wheatstone bridge null: $R_x = (P/Q)S$.
- **Traps & conventions:** Dividing by $I$ instead of $I - I_m$ for the shunt; forgetting to subtract $R_m$ from $V/I_m$ for the multiplier; dropping a decimal place in milliohm shunt division.
- **Sanity check:** $R_{sh}$ is always much smaller than $R_m$ (often milliohms); $R_{\text{mult}}$ is always much larger than $R_m$ (often kiloohms).

### Pattern 6: Plant sensor scaling (Thermocouple, Pt100 RTD, 4-20 mA)
- **Spot it:** Thermocouple Seebeck sensitivity $S$, Pt100 resistance $R_T$, or $4\text{-}20\text{ mA}$ transmitter current.
- **3-Minute Steps:**
  1. Thermocouple: $E = S(T_{\text{hot}} - T_{\text{cold}})$.
  2. Pt100 RTD: $T = [(R_T / 100) - 1] / 0.00385$.
  3. 4-20 mA scaling: fraction $f = (I - 4)/16$, then $X = X_{\min} + f(X_{\max} - X_{\min})$.
- **Traps & conventions:** Dividing by $20\text{ mA}$ instead of the $16\text{ mA}$ live span; forgetting to subtract cold-junction temperature $T_0$ in a thermocouple.
- **Sanity check:** At $12\text{ mA}$, any $4\text{-}20\text{ mA}$ transmitter reads exactly $50\%$ of its calibrated span.

## Appendix A. Formula Sheet

### Semiconductors, diodes and rectifiers

| Relation | Formula | Symbols and units |
|---|---|---|
| Photoelectric equation | $K_{\max} = hf - \phi$ | $h = 6.626 \times 10^{-34}\text{ J}\cdot\text{s}$, $f$ in $\text{Hz}$, $\phi$ work function ($\text{J}$ or $\text{eV}$) |
| Mass-action law | $n \cdot p = n_i^2$ | $n, p, n_i$ carrier concentrations ($\text{cm}^{-3}$) |
| Shockley diode current | $I_D = I_S(e^{V_D/(\eta V_T)} - 1)$ | $V_T \approx 26\text{ mV}$ at $300\text{ K}$ |
| Half-wave rectifier | $V_{\text{dc}} = V_m/\pi$, $V_{\text{rms}} = V_m/2$, $\gamma = 1.21$, $\eta_{\max} = 40.6\%$ | $V_m$ peak load voltage ($\text{V}$), $\text{PIV} = V_{sm}$ |
| Full-wave rectifier | $V_{\text{dc}} = 2V_m/\pi$, $V_{\text{rms}} = V_m/\sqrt{2}$, $\gamma = 0.482$, $\eta_{\max} = 81.2\%$ | $\text{PIV} = 2V_{sm}$ (center-tap) or $V_{sm}$ (bridge) |
| Full-wave capacitor ripple | $V_{r(\text{pp})} \approx \frac{I_{\text{dc}}}{2 f C}$ | $f$ supply frequency ($\text{Hz}$), $C$ capacitance ($\text{F}$) |
| Zener shunt regulator | $I_{\text{total}} = \frac{V_{\text{in}} - V_Z}{R_s} = I_Z + \frac{V_Z}{R_L}$, $P_Z = V_Z I_Z$ | $V_Z$ Zener voltage ($\text{V}$), $P_Z$ power ($\text{W}$) |
| Voltage regulation | $\%\text{VR} = \frac{V_{\text{NL}} - V_{\text{FL}}}{V_{\text{FL}}} \times 100\%$ | $V_{\text{NL}}, V_{\text{FL}}$ no-load and full-load DC voltages ($\text{V}$) |

### Transistors, oscillators and op-amps

| Relation | Formula | Symbols and units |
|---|---|---|
| BJT currents and gains | $I_E = I_B + I_C$, $\alpha = \frac{I_C}{I_E}$, $\beta = \frac{I_C}{I_B} = \frac{\alpha}{1-\alpha}$ | $\alpha, \beta$ dimensionless |
| BJT voltage-divider bias | $V_{\text{th}} = V_{CC}\frac{R_2}{R_1+R_2}$, $I_B = \frac{V_{\text{th}} - V_{BE}}{R_{\text{th}} + (\beta+1)R_E}$ | $V_{BE} \approx 0.7\text{ V}$ (Si) |
| JFET Shockley & $g_m$ | $I_D = I_{DSS}\left(1 - \frac{V_{GS}}{V_P}\right)^2$, $g_m = -\frac{2I_{DSS}}{V_P}\left(1 - \frac{V_{GS}}{V_P}\right)$ | $I_D, I_{DSS}$ ($\text{mA}$), $g_m$ ($\text{mS}$) |
| Wien bridge / RC phase-shift | $f_0 = \frac{1}{2\pi RC}$ (Wien), $f_0 = \frac{1}{2\pi RC\sqrt{6}}$ (RC shift) | $f_0$ ($\text{Hz}$), $R$ ($\Omega$), $C$ ($\text{F}$) |
| Op-amp inverting / non-inverting | $A_v = -\frac{R_f}{R_1}$ (inv.), $A_v = 1 + \frac{R_f}{R_1}$ (non-inv.) | $R_1, R_f$ ($\Omega$) |
| Op-amp summing / CMRR | $v_{\text{out}} = -R_f\sum\frac{v_i}{R_i}$, $\text{CMRR}_{\text{dB}} = 20\log_{10}\left(\frac{A_d}{A_{cm}}\right)$ | $\text{CMRR}_{\text{dB}}$ ($\text{dB}$) |

### Measuring instruments and plant sensors

| Relation | Formula | Symbols and units |
|---|---|---|
| Ammeter shunt | $R_{sh} = \frac{I_m R_m}{I - I_m}$ | $I_m, I$ ($\text{A}$), $R_m, R_{sh}$ ($\Omega$) |
| Voltmeter multiplier & sensitivity | $R_{\text{mult}} = \frac{V - I_m R_m}{I_m}$, $S_v = \frac{1}{I_m}$ | $R_{\text{mult}}$ ($\Omega$), $S_v$ ($\Omega/\text{V}$) |
| Wheatstone bridge balance | $R_x = \frac{P}{Q}\cdot S$ | $P, Q, S, R_x$ ($\Omega$) |
| CRO Lissajous frequency ratio | $\frac{f_y}{f_x} = \frac{N_h}{N_v}$ | $N_h, N_v$ horizontal and vertical tangency counts |
| Thermocouple / Pt100 RTD | $E = S(T_1 - T_0)$, $R_T = R_0[1 + \alpha(T - T_0)]$ | $S$ ($\mu\text{V}/{}^\circ\text{C}$), $\alpha_{\text{Pt}} = 0.00385\ /{}^\circ\text{C}$ |
| 4-20 mA transmitter scaling | $X = X_{\min} + \frac{I - 4\text{ mA}}{16\text{ mA}}(X_{\max} - X_{\min})$ | $I$ loop current ($\text{mA}$) |

## Appendix B. Board Traps

1. **Quantum number confusion:** Principal ($n$) sets shell/total energy; azimuthal ($l$) sets the *magnitude* of orbital angular momentum; magnetic ($m_l$) sets the *direction* of orbital angular momentum; spin ($m_s$) sets electron spin angular momentum. Mixing azimuthal and magnetic is a frequent MCQ error.
2. **Semiconductor temperature coefficient:** Metals have a positive temperature coefficient of resistance, whereas intrinsic semiconductors and NTC thermistors have a **negative** temperature coefficient.
3. **Extrinsic semiconductor net charge:** Neither $n$-type nor $p$-type silicon is electrically charged; both are **electrically neutral** because fixed donor/acceptor ions balance the mobile carriers.
4. **Center-tap versus bridge PIV:** A center-tapped full-wave rectifier requires $\text{PIV} = 2V_{sm}$, twice the $V_{sm}$ rating of a four-diode bridge.
5. **Forgetting RMS-to-peak conversion in rectifiers:** Transformer ratings are given in $V_{\text{rms}}$; multiply by $\sqrt{2}$ before applying $V_{\text{dc}} = 2V_m/\pi$.
6. **Zener diode bias polarity:** A Zener voltage regulator operates in **reverse bias** (cathode positive relative to anode); forward-biasing it turns it into an ordinary $0.7\text{ V}$ silicon diode.
7. **BJT versus FET control mechanism:** A BJT is **current-controlled** ($I_B$); a FET is **voltage-controlled** ($V_{GS}$).
8. **Common-emitter phase inversion:** Only the CE BJT stage and the inverting op-amp produce a $180^\circ$ phase inversion; CB, CC (emitter follower), and non-inverting op-amps are $0^\circ$ (in phase).
9. **Op-amp CMRR decibel factor:** Because CMRR is a voltage-gain ratio ($A_d/A_{cm}$), use $20\log_{10}$, not $10\log_{10}$.
10. **SR versus JK flip-flop $1,1$ input:** $S=R=1$ is forbidden in an SR flip-flop, whereas $J=K=1$ is the valid **toggle** state in a JK flip-flop.
11. **PMMC on AC circuits:** A PMMC (D'Arsonval) movement measures **DC only**; use moving-iron or rectifier-type instruments for AC.
12. **Shunt and multiplier placement:** Ammeter shunts go in **parallel** (low $R$); voltmeter multipliers go in **series** (high $R$). Reversing them destroys the meter or reads near zero.
13. **Live-zero 4-20 mA span:** The current span is $20 - 4 = 16\text{ mA}$, not $20\text{ mA}$.
14. **Bourdon gauge steam protection:** Always specify a condensate-filled **loop (siphon)** between a steam header and a Bourdon pressure gauge, never a direct dry connection.

## Appendix C. Source Index and Figure Specifications

### Source Index

| Source | Chapter / Pages | Mapped Pack Section |
|---|---|---|
| Theraja Vol. I (23rd ed.) | Ch. 10, pp. 376-395 (Indicating instruments, PMMC, MI, shunts, multipliers) | Section 7, Worked Example 7 |
| Theraja Vol. I (23rd ed.) | Ch. 10, pp. 404-410 (Resistance measurement, Wheatstone bridge) | Section 7.3, Worked Example 7 |
| Theraja Vol. IV (23rd ed.) | Ch. 51, pp. 2018-2046 (Atomic model, quantum numbers, energy bands, doping) | Section 1 |
| Theraja Vol. IV (23rd ed.) | Ch. 52, pp. 2060-2076 (P-N junction diode, biasing, $V$-$I$ curve) | Section 2.1 |
| Theraja Vol. IV (23rd ed.) | Ch. 53, pp. 2088-2098 (Photoelectric work function, LED, photodiode) | Sections 1.1, 2.3 |
| Theraja Vol. IV (23rd ed.) | Ch. 54, pp. 2112-2118 & Ch. 56, pp. 2168-2174 (Zener diode, shunt regulator) | Section 2.3, Worked Example 2 |
| Theraja Vol. IV (23rd ed.) | Ch. 55, pp. 2130-2152 (Half-wave, full-wave, bridge rectifiers, filters) | Section 2.2, Worked Example 1 |
| Theraja Vol. IV (23rd ed.) | Ch. 57, pp. 2188-2202 & Ch. 58, pp. 2220-2232 (BJT, $\alpha/\beta$, load line, bias) | Section 3, Worked Example 3 |
| Theraja Vol. IV (23rd ed.) | Ch. 60, pp. 2278-2295 (CB, CE, CC amplifier configurations) | Section 3.2 |
| Theraja Vol. IV (23rd ed.) | Ch. 63, pp. 2364-2376 (JFET, MOSFET, Shockley equation, $g_m$) | Section 4.1, Worked Example 4 |
| Theraja Vol. IV (23rd ed.) | Ch. 64, pp. 2390-2405 (UJT, SCR, DIAC, TRIAC) | Section 4.2 |
| Theraja Vol. IV (23rd ed.) | Ch. 65, pp. 2408-2428 (Barkhausen criterion, RC/LC/crystal oscillators) | Section 4.3 |
| Theraja Vol. IV (23rd ed.) | Ch. 68, pp. 2504-2516 (Op-amp model, inverting, non-inverting, summer, CMRR) | Section 5, Worked Example 5 |
| Theraja Vol. IV (23rd ed.) | Ch. 69-72, pp. 2526-2665 (Number systems, gates, Boolean algebra, flip-flops) | Section 6, Worked Example 6 |
| Theraja Vol. IV (23rd ed.) | Ch. 73, pp. 2696-2735 (Electronic instruments, DVM, CRO, Lissajous, Bourdon intro) | Sections 7, 8 |
| Bird (2nd ed., 2003) | Ch. 10, pp. 104-126 (Electrical measuring instruments, shunts, bridges, CRO) | Section 7 |
| Bird (2nd ed., 2003) | Ch. 11-12, pp. 127-156 (Semiconductor diodes, rectifiers, BJT, FET) | Sections 1-4 |
| Bird (2nd ed., 2003) | Ch. 19, pp. 264-286 (Operational amplifiers and linear circuits) | Section 5 |

### Figure Specifications (`Images/`)

| File | Section | Content and Data Basis |
|---|---|---|
| `be-01-energy-bands-and-doping.webp` | Section 1.3 | Conductor/semiconductor/insulator band gaps plus $n$-type donor ($E_D$) and $p$-type acceptor ($E_A$) levels in silicon (Theraja Ch. 51). |
| `be-02-diode-vi-and-rectifiers.webp` | Section 2.2 | Silicon ($0.7\text{ V}$) vs. Germanium ($0.3\text{ V}$) diode $V$-$I$ curve with Zener breakdown; half-wave, full-wave bridge, and filtered waveforms for Worked Example 1. |
| `be-03-bjt-characteristics-loadline.webp` | Section 3.3 | Common-emitter $I_C$-$V_{CE}$ curves with exact DC load line ($V_{CC}=16\text{ V}$, $I_{C(\text{sat})}=3.49\text{ mA}$) and Q-point ($7.93\text{ V}, 1.76\text{ mA}$) from Worked Example 3. |
| `be-04-fet-transfer-and-scr-vi.webp` | Section 4.2 | N-channel JFET Shockley transfer curve ($I_{DSS}=8.7\text{ mA}, V_P=-3\text{ V}$) from Worked Example 4 and SCR $V$-$I$ characteristic with holding current $I_H$. |
| `be-05-opamp-configurations.webp` | Section 5.2 | Schematics and closed-loop gain relations for inverting, non-inverting, voltage follower, and three-input inverting summing op-amp stages. |
| `be-06-logic-gates-and-flipflops.webp` | Section 6.3 | Basic and universal logic gate summary plus rising-edge clocked JK flip-flop timing diagram (Set, Hold, Reset, Toggle). |
| `be-07-pmmc-shunt-multiplier-bridge.webp` | Section 7.3 | PMMC ammeter shunt and voltmeter multiplier schematics, balanced Wheatstone bridge, and CRO Lissajous figures (1:1, 2:1, 3:2). |
| `be-08-industrial-sensors-and-bourdon.webp` | Section 8.3 | Thermocouple Seebeck circuit, Bourdon-tube pressure gauge with condensate siphon loop, and 4-20 mA linear scaling plot for Worked Example 8. |

[^theraja-shunt-10-10]: In Example 10.10 *(Theraja Ch. 10, p. 391)*, the printed arithmetic computes $S = (0.01 \times 5)/9.99 = 0.0005\ \Omega$, which is off by a factor of ten. The exact value is $0.05/9.99 = 0.005005\ \Omega$ ($5.01\text{ m}\Omega$). Similarly, Example 10.9 on the same page states a $1000\text{ A}$ range in the problem stem but substitutes $I_s = 99.95\text{ A}$ (corresponding to $100\text{ A}$) in its printed solution.
