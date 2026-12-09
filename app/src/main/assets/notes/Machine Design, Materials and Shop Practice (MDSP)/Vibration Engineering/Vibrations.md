---
type: reading-pack
area: "Machine Design, Materials and Shop Practice"
subject: Vibration Engineering
semester: 3rd Year - 1st Semester
topic: "Vibrations"
subtopic:
  - Vibrations
  - Elements of Vibratory Systems
  - Harmonic Motion
concepts:
  - classification of vibrations and degrees of freedom (DOF)
  - stability, perturbation, instability, attractors, and dynamic seals
  - harmonic motion, phasor representation, amplitude, period, and frequency
  - equivalent stiffness (series and parallel springs, beams, torsional shafts) and equivalent mass
  - free undamped SDOF vibration via Newton-Euler, energy method, and Rayleigh's method
  - static-deflection natural frequency and partial-load traps
  - torsional pendulums and polar area moment of inertia
  - free damped vibration (viscous, critical damping, logarithmic decrement, Coulomb and hysteretic damping)
  - recoil spring and critical-damping energy absorption
  - forced harmonic vibration, dynamic magnification factor, phase angle, resonance, and half-power bandwidth
  - rotating unbalance, critical speed, whirling of shafts, and shaft balancing
  - base excitation, force and displacement transmissibility, vibration isolation, and seismic instruments
sources:
  - "Rao, Singiresu S., Vibration of Continuous Systems (2nd ed., John Wiley & Sons, 2019), Ch. 1 (pp. 1-28) and Sec. 2.1 (pp. 33-42)"
  - "Rao, Singiresu S., Mechanical Vibrations (6th ed., Pearson, 2017), Ch. 1-3, 9 (cited by section)"
  - "Thomson, W. T. & Dahleh, M. D., Theory of Vibration with Applications (5th ed., Prentice Hall, 1998), Ch. 1-3 (cited by section)"
  - "Hibbeler, R. C., Engineering Mechanics: Dynamics (14th ed., Pearson, 2016), Ch. 22 Vibrations (cited by section)"
status: unread
board-subject: MD
tags:
  - vibration-engineering
  - vibrations
  - harmonic-motion
  - elements-of-vibratory-systems
  - natural-frequency
  - damping
  - resonance
  - critical-speed
  - vibration-isolation
  - reading-pack
needs:
  - "[[Rotation & rigid-body dynamics]]"
  - "[[Applications of Higher-Order ODEs]]"
---

# Vibrations

> [!abstract] Overview
> - **Section 1 (Fundamentals, stability, and harmonic motion):** classification of mechanical vibrations, degrees of freedom, equilibrium stability vocabulary (perturbation, instability, attractor, dynamic seal), simple harmonic motion (SHM), and rotating phasor representation (Worked Example 1).
> - **Section 2 (Elements of vibratory systems):** physical roles of mass, stiffness, and damping; parallel and series spring combinations; structural stiffness of rods, beams, and circular shafts; and energy-equivalent inertia (Worked Example 2).
> - **Section 3 (Free undamped vibration):** Newton-Euler, conservation of energy, and Rayleigh's energy method; the static-deflection shortcut and the partial-load trap; and torsional pendulums (Worked Examples 3 and 4).
> - **Section 4 (Free damped vibration):** viscous damping regimes and logarithmic decrement, non-viscous Coulomb (dry-friction) and structural (hysteretic) damping, and recoil energy absorption with critical-damping return (Worked Examples 5 and 6).
> - **Section 5 (Forced harmonic vibration and resonance):** steady-state magnification factor $M(r)$, phase lag $\phi(r)$, stiffness/damping/mass-controlled frequency bands, half-power bandwidth ($Q$-factor), and viscous energy dissipation per cycle (Worked Example 7).
> - **Section 6 (Rotating unbalance, critical speed, and shaft whirling):** Jeffcott rotor whirling, lowest bending critical speed from static deflection, off-center pulley shafts, Dunkerley's lower bound, and static vs. dynamic shaft balancing (Worked Examples 8 and 9).
> - **Section 7 (Base excitation, vibration isolation, and seismic instruments):** force and motion transmissibility $T_r$, the $r > \sqrt{2}$ isolation boundary, isolator selection, and accelerometer vs. vibrometer operating bands (Worked Example 10).
> - **Section 8 and Guides:** seven folded self-checks, a 3-minute Board-Exam Solving Guide, grouped formula sheet (Appendix A), board traps (Appendix B), and source index with figure inventory (Appendix C). Multi-degree-of-freedom modal analysis, continuous-system PDEs, Duhamel convolution, dynamic absorbers, and FFT bearing diagnostics continue in [[SDOF, MDOF, continuous & diagnostics]].

**Sources.** Singiresu S. Rao, *Vibration of Continuous Systems* (2nd ed., John Wiley & Sons, 2019), Chapter 1 (pp. 1 to 28) and Section 2.1 (pp. 33 to 42), cited as *(Rao 2019, Sec. n.m, p. k)*; Singiresu S. Rao, *Mechanical Vibrations* (6th ed., Pearson, 2017), Chapters 1 to 3 and 9, cited by section as *(Rao MV, Sec. n.m)*; William T. Thomson and Marie Dillon Dahleh, *Theory of Vibration with Applications* (5th ed., Prentice Hall, 1998), Chapters 1 to 3, cited as *(Thomson & Dahleh, Sec. n.m)*; and R. C. Hibbeler, *Engineering Mechanics: Dynamics* (14th ed., Pearson, 2016), Chapter 22, cited as *(Hibbeler, Sec. 22.n)*.

**How to read this pack.** Sections 1 and 2 establish the physical model, vocabulary, and equivalent-parameter reductions. Sections 3 through 7 carry the core single-degree-of-freedom (SDOF) engineering calculations tested on the ME board exam. In [[Applications of Higher-Order ODEs]], the math textbook used $y(t)$ for displacement, $\gamma$ for damping coefficient, $\omega_0$ for natural frequency, $\ell$ for static stretch, and $\omega_1$ for forcing frequency. Vibration engineering uses $x(t)$ (or $\theta(t)$ for rotation), $c$ for viscous damping coefficient, $\omega_n$ for undamped natural circular frequency, $\delta_{\text{st}}$ for static deflection, $\omega$ for forcing frequency, and $r = \omega/\omega_n$ for frequency ratio. The dimensionless parameters $\zeta$, $\omega_d$, $\delta$, $M(r)$, and $\phi(r)$ remain identical.

**Assumed background.** Rigid-body kinematics, mass moments of inertia ($I_G$, $I_O$), kinetic energy $T = \frac{1}{2}mv_G^2 + \frac{1}{2}I_G\omega^2$, and rotating unbalance from [[Rotation & rigid-body dynamics]]; second-order linear ODEs, characteristic roots, undamped/damped free response, and steady-state particular solutions from [[Applications of Higher-Order ODEs]]; and beam deflection and torsion formulas from [[Mechanics of Deformable Bodies Overview|Mechanics of Deformable Bodies]].

## 1. Fundamentals of mechanical vibrations and harmonic motion

A centrifugal pump mounted on steel baseplate rails, an industrial fan turning on pillow-block bearings, and a reciprocating compressor bolting down onto a concrete inertia block all contain two physical ingredients: **mass** (which resists changes in velocity) and **elasticity** (which pushes a displaced part back toward its equilibrium position). When a rotating unbalance, pressure pulse, or floor shock nudges the machine away from rest, kinetic energy converts into elastic strain energy until the motion stops at peak deflection, then strain energy drives the mass back past equilibrium. That repeated back-and-forth exchange of kinetic and potential energy is **mechanical vibration**. Left unchecked, vibration causes fatigue cracks in shafts, spalling in rolling-element bearings, loosened fasteners, and structural resonance failure. *(Rao 2019, Sec. 1.1 to 1.2, pp. 1 to 4)*

### 1.1 Classification of vibrations and degrees of freedom

Every mechanical vibration problem is classified by four independent distinctions *(Rao 2019, Sec. 1.5 to 1.6, pp. 12 to 16)*:

1. **Free vs. forced vibration:** Free vibration occurs when a system is disturbed from equilibrium and then left alone with no external driving force acting during motion. Forced vibration occurs when a continuous external force or base motion drives the system.
2. **Undamped vs. damped vibration:** Undamped vibration assumes zero energy loss, so oscillations continue forever at constant amplitude. Damped vibration includes friction, fluid drag, or internal material hysteresis that removes mechanical energy as heat.
3. **Linear vs. nonlinear vibration:** If every spring force is proportional to displacement ($F_s = kx$) and every damping force is proportional to velocity ($F_d = c\dot{x}$), the governing equation is linear and **superposition** holds. Large deflections, hardening springs, or dry-friction stops introduce nonlinearity.
4. **Discrete vs. continuous systems:** A **discrete (lumped-parameter)** system concentrates mass into rigid blocks and elasticity into massless springs and is governed by a finite number of ordinary differential equations (ODEs). A **continuous (distributed-parameter)** system, such as a vibrating string, shaft, or beam with distributed mass and stiffness, has an infinite number of degrees of freedom and is governed by partial differential equations (PDEs).

> [!info] Degrees of freedom (DOF)
> The **number of degrees of freedom** of a vibrating system is the minimum number of independent coordinates required to specify the positions of all masses in the system at any instant.
>
> A block translating along one rail, a simple pendulum swinging in a plane, or a single rotor twisting on a shaft each require one coordinate ($x$ or $\theta$) and are **single-degree-of-freedom (SDOF)** systems. Two masses coupled by springs require two coordinates ($x_1, x_2$) and form a 2-DOF system.
>
> *(Rao 2019, Sec. 2.1, p. 33)*

> [!tip] Quick fact
> An $n$-DOF discrete system is governed by $n$ coupled second-order ODEs and possesses $n$ distinct natural frequencies. A continuous elastic member has infinite DOF and infinitely many natural frequencies. *(Rao 2019, Sec. 1.6, p. 15)*

### 1.2 Equilibrium and stability terminology

Board questions frequently test precise dynamical-systems and machine-assembly terms alongside standard vibration equations *(Rao MV, Sec. 1.1; Thomson & Dahleh, Sec. 1.1)*:

> [!info] Perturbation
> A **perturbation** is a small nudge or disturbance that temporarily or permanently displaces a mechanical body or dynamical system away from its equilibrium state.
>
> Stability analysis tests how a system responds after a small perturbation is applied and removed.

> [!info] Stability and instability
> A system is **stable** if, after a small disturbance from equilibrium, restoring forces return it to its previous equilibrium condition (or keep it bounded near equilibrium). **Instability** is the condition of a system that is easily disturbed by internal or external forces so that small perturbations grow with time instead of decaying.
>
> A pendulum hanging straight down is stable; an inverted pendulum balanced straight up is unstable.

> [!info] Attractor
> An **attractor** is a point, closed trajectory, or set of points in phase space toward which nearby orbits converge over time and which is stable against small disturbances.
>
> In a viscously damped free oscillator, the static equilibrium point $(x = 0, \dot{x} = 0)$ is a point attractor. In a self-excited oscillator, a closed limit cycle is a periodic attractor.

> [!info] Oscillation and dynamic seal
> **Oscillation** is repetitive back-and-forth or reciprocating motion about an equilibrium position, including reciprocating circular motion such as a pendulum.
>
> A **dynamic seal** is a sealing element used where relative motion (rotating, reciprocating, or vibratory) occurs between rigid parts of an assembly, as opposed to a static gasket clamped between stationary flanges.

### 1.3 Simple harmonic motion and rotating phasors

The simplest periodic motion is **simple harmonic motion (SHM)**, in which acceleration is directly proportional to displacement and always directed back toward the equilibrium position *(Rao 2019, Sec. 1.9, pp. 17 to 21)*:

$$\ddot{x} = -\omega^2 x$$

Its general solution can be written in amplitude-phase form or as the real part of a rotating complex vector (phasor) of length $X$ spinning counterclockwise at angular speed $\omega$:

$$x(t) = X\cos(\omega t - \phi) = \operatorname{Re}\!\left[X e^{i(\omega t - \phi)}\right]$$

Differentiating once gives velocity and differentiating twice gives acceleration:

$$\dot{x}(t) = -\omega X\sin(\omega t - \phi) = \omega X\cos\!\left(\omega t - \phi + \frac{\pi}{2}\right)$$

$$\ddot{x}(t) = -\omega^2 X\cos(\omega t - \phi) = \omega^2 X\cos(\omega t - \phi + \pi) = -\omega^2 x(t)$$

The factor $i = e^{i\pi/2}$ rotates a phasor by $+90^\circ$ counterclockwise. Therefore, **velocity leads displacement by $90^\circ$ ($\pi/2\ \text{rad}$)**, and **acceleration leads velocity by $90^\circ$** (putting acceleration $180^\circ$ out of phase with displacement). At the instant the mass reaches maximum displacement $x = \pm X$, its velocity is zero and its acceleration magnitude is maximum ($a_{\max} = \omega^2 X$). As it passes through equilibrium ($x = 0$), its speed is maximum ($v_{\max} = \omega X$) and its acceleration is zero. *(Rao 2019, Sec. 1.9.1, pp. 19 to 21)*

![[vib-01-shm-phasor-and-elements.webp|480]]
*Left: SDOF mass-spring-damper model and free-body diagram showing restoring force $kx$ and viscous damping force $c\dot{x}$. Right: normalized SHM displacement, velocity, and acceleration waveforms illustrating the $90^\circ$ phase leads. Drawn from governing relations in Rao 2019, Sec. 1.9 and 2.1.*

> [!info] Amplitude, period, and frequency
> **Amplitude ($X$)** is the largest displacement of an oscillating body measured from its equilibrium (mean) position (not peak-to-peak travel, which equals $2X$).
>
> **Period ($\tau$ or $T$)** is the time required to complete one full cycle of motion.
>
> **Frequency ($f$)** is the number of complete cycles per second ($\text{Hz} = \text{cycles/s}$), and **circular (angular) frequency ($\omega$)** is the angular rate in radians per second:
>
> Formula: $\tau = \dfrac{1}{f} = \dfrac{2\pi}{\omega}, \qquad \omega = 2\pi f = \dfrac{2\pi N}{60}$
>
> Units: $X$ ($\text{m}$ or $\text{mm}$), $\tau$ ($\text{s}$), $f$ ($\text{Hz}$), $\omega$ ($\text{rad/s}$), $N$ ($\text{cpm}$ or $\text{rpm}$).
>
> *(Rao 2019, Sec. 1.9.2, pp. 21 to 23)*

> [!tip] Quick fact
> For any body of mass $m$ executing SHM at circular frequency $\omega$, the magnitude of the accelerating (restoring) force at displacement $x$ from mid-travel is $F = m|\ddot{x}| = m\omega^2 x$. Peak velocity is $v_{\max} = \omega X$ and peak acceleration is $a_{\max} = \omega^2 X$. *(Rao 2019, Sec. 1.9, p. 19)*

> [!example] Worked Example 1. Accelerating force on a reciprocating machine component
> A machine component of mass $0.77\ \text{kg}$ moves with simple harmonic motion in a straight line and completes $175\ \text{oscillations per minute}$. Determine (a) the period of oscillation, (b) the circular frequency $\omega$, and (c) the accelerating force when the component is $50\ \text{mm}$ from mid-travel. *(Board-format SHM problem based on Rao 2019, Sec. 1.9)*
>
> **Basis:** Pure linear SHM with $\ddot{x} = -\omega^2 x$; consistent SI units ($\text{kg}$, $\text{m}$, $\text{s}$).
>
> **Step 1. Convert frequency from oscillations per minute to Hz and find period**
> $$f = \frac{N}{60} = \frac{175\ \text{cycles/min}}{60\ \text{s/min}} = 2.9167\ \text{Hz}$$
> $$\tau = \frac{1}{f} = \frac{1}{2.9167\ \text{s}^{-1}} = 0.3429\ \text{s}$$
>
> **Step 2. Compute the circular frequency $\omega$**
> $$\omega = 2\pi f = 2\pi(2.9167\ \text{s}^{-1}) = 18.326\ \text{rad/s}$$
>
> **Step 3. Compute the acceleration and accelerating force at $x = 50\ \text{mm} = 0.050\ \text{m}$**
> $$a = \omega^2 x = (18.326\ \text{rad/s})^2 (0.050\ \text{m}) = 16.792\ \text{m/s}^2$$
> $$F = m a = (0.77\ \text{kg})(16.792\ \text{m/s}^2) = 12.93\ \text{N}$$
>
> > [!success] Answer
> > (a) $\tau = 0.343\ \text{s}$, (b) $\omega = 18.33\ \text{rad/s}$, (c) $F = 12.93\ \text{N}$ directed toward mid-travel.

## 2. Elements of vibratory systems and equivalent parameters

Real machines rarely contain a single neat coil spring hanging from a rigid ceiling. A shaft flexes in bending, a steel rod stretches axially, rubber mounts compress in parallel, and a flywheel turns through a gear reduction. Vibration analysis reduces any complex elastic structure into three equivalent lumped parameters: an **equivalent stiffness $k_{\text{eq}}$** (elastic potential energy storage), an **equivalent mass or inertia $m_{\text{eq}}$ or $I_{\text{eq}}$** (kinetic energy storage), and an **equivalent damping coefficient $c_{\text{eq}}$** (energy dissipation). *(Rao MV, Sec. 1.6 to 1.9; Thomson & Dahleh, Sec. 2.1)*

### 2.1 Parallel and series spring combinations

Two rules govern how stiffnesses combine, and both follow directly from statics (force equilibrium and geometric compatibility):

- **Springs in parallel:** Every spring undergoes the **exact same deflection $x$**, while the total external load splits across the springs ($F = F_1 + F_2 + \cdots + F_n$). Because $F_i = k_i x$, the total stiffness adds directly:
  $$k_{\text{eq}} = k_1 + k_2 + \cdots + k_n = \sum_{i=1}^{n} k_i$$
  Putting springs in parallel always makes the support **stiffer** than the stiffest individual spring.
- **Springs in series:** Every spring carries the **exact same force $F$**, while the total deflection is the sum of the individual stretches ($x = x_1 + x_2 + \cdots + x_n$). Because $x_i = F/k_i$, the reciprocals (compliances) add:
  $$\frac{1}{k_{\text{eq}}} = \frac{1}{k_1} + \frac{1}{k_2} + \cdots + \frac{1}{k_n} \qquad \text{(for two springs: } k_{\text{eq}} = \frac{k_1 k_2}{k_1 + k_2}\text{)}$$
  Putting springs in series always makes the support **softer** than the softest individual spring. For $n$ identical springs of rate $k$ in series, $k_{\text{eq}} = k/n$.

> [!tip] Quick fact
> Spring combinations work like **capacitors** (not resistors): parallel springs add directly ($k_{\text{eq}} = \sum k_i$), while series springs add reciprocally ($1/k_{\text{eq}} = \sum 1/k_i$). Two springs mounted on opposite sides of a sliding block both deflect by the same distance $x$ when the block moves, so they act in **parallel** even though they sit visually end-to-end. *(Rao MV, Sec. 1.7)*

### 2.2 Structural stiffness of elastic members

Any linear-elastic bar, beam, or shaft obeys $F = k\delta$ (or $T = k_t\theta$ in torsion), so its spring constant is the static load divided by the deflection at the load point from [[Mechanics of Deformable Bodies Overview|Mechanics of Deformable Bodies]] *(Rao MV, Sec. 1.7; Hibbeler, Sec. 22.1)*:

| Elastic element | Deflection formula | Equivalent stiffness | Key symbols |
|---|---|---|---|
| Axial rod (length $L$, area $A$) | $\delta = \dfrac{FL}{AE}$ | $k = \dfrac{AE}{L}$ | $E$ = Young's modulus ($\text{Pa}$ or $\text{psi}$) |
| Torsional circular shaft (length $L$, dia. $d$) | $\theta = \dfrac{TL}{GJ}$ | $k_t = \dfrac{GJ}{L}$ | $G$ = shear modulus, $J = \dfrac{\pi d^4}{32}$ |
| Helical coil spring (wire dia. $d$, mean dia. $D$, $N_a$ active coils) | $\delta = \dfrac{8FD^3 N_a}{Gd^4}$ | $k = \dfrac{Gd^4}{8D^3 N_a}$ | $G$ = wire shear modulus |
| Cantilever beam, load at free end | $\delta = \dfrac{FL^3}{3EI}$ | $k = \dfrac{3EI}{L^3}$ | $I$ = area moment of inertia |
| Simply supported beam, load at midspan | $\delta = \dfrac{FL^3}{48EI}$ | $k = \dfrac{48EI}{L^3}$ | Midspan ($a = b = L/2$) |
| Simply supported beam, off-center load ($a, b$, $L = a+b$) | $\delta = \dfrac{Fa^2 b^2}{3EIL}$ | $k = \dfrac{3EIL}{a^2 b^2}$ | Used for off-center pulley shafts |
| Fixed-fixed beam, load at midspan | $\delta = \dfrac{FL^3}{192EI}$ | $k = \dfrac{192EI}{L^3}$ | Rigidly clamped ends |

![[vib-02-spring-combinations-stiffness.webp|480]]
*Equivalent stiffness models: (a) parallel springs, (b) series springs, (c) cantilever and off-center simply supported beams, and (d) torsional circular shaft with attached rotor inertia $I$. Drawn from standard elasticity and vibration relations in Rao MV, Sec. 1.7.*

### 2.3 Equivalent mass and stiffness via energy equivalence

When a system includes levers, rolling cylinders, or heavy springs, equate the total kinetic energy to $\frac{1}{2}m_{\text{eq}}\dot{x}^2$ and the total elastic potential energy to $\frac{1}{2}k_{\text{eq}}x^2$ at a chosen reference coordinate $x$:

- **Spring with non-negligible mass $m_s$:** Assuming linear velocity distribution along the coils, kinetic energy integration gives an effective mass contribution of **one-third** of the spring's mass *(Rao MV, Sec. 2.2)*:
  $$m_{\text{eff}} = m + \frac{1}{3}m_s, \qquad \omega_n = \sqrt{\frac{k}{m + \frac{1}{3}m_s}}$$
- **Rigid lever pivoted at $O$:** A spring $k$ attached at radius $a$ and a mass $m$ at radius $b$ satisfy $x_k = a\theta$ and $x_m = b\theta$. Referred to the coordinate $x_m$ at the mass, $V = \frac{1}{2}k(a/b)^2 x_m^2$, so $k_{\text{eq}} = k(a/b)^2$.
- **Rolling cylinder or drum:** From [[Rotation & rigid-body dynamics]], a cylinder of mass $m$ and centroidal inertia $I_G$ rolling without slipping ($\dot{\theta} = \dot{x}/R$) has kinetic energy $T = \frac{1}{2}m\dot{x}^2 + \frac{1}{2}I_G(\dot{x}/R)^2 = \frac{1}{2}(m + I_G/R^2)\dot{x}^2$, giving $m_{\text{eq}} = m + I_G/R^2$ (for a solid cylinder, $I_G = \frac{1}{2}mR^2 \implies m_{\text{eq}} = \frac{3}{2}m$).

> [!example] Worked Example 2. Series and parallel spring suspensions (including mixed units)
> **(a)** Spring A ($k_A = 2\ \text{kN/m}$) is hung from a rigid beam and attached in series to Spring B ($k_B = 1\ \text{kN/m}$), which supports a $50\ \text{kg}$ body. Find the natural period of oscillation.
> **(b)** A vibration platform is supported by seven parallel helical coil springs, each rated at $560\ \text{lbf/in}$. A mass of $300\ \text{kg}$ rests on the platform. Determine the period of vertical oscillation. *(Board-format spring-combination problems based on Rao MV, Sec. 1.7 and 2.2)*
>
> **Basis:** Massless linear springs, undamped vertical SHM; $1\ \text{lbf} = 4.44822\ \text{N}$ and $1\ \text{in} = 0.0254\ \text{m}$.
>
> **Part (a), Step 1. Compute equivalent stiffness in series**
> $$k_{\text{eq}} = \frac{k_A k_B}{k_A + k_B} = \frac{(2000\ \text{N/m})(1000\ \text{N/m})}{2000\ \text{N/m} + 1000\ \text{N/m}} = 666.67\ \text{N/m}$$
>
> **Part (a), Step 2. Compute natural frequency and period**
> $$\omega_n = \sqrt{\frac{k_{\text{eq}}}{m}} = \sqrt{\frac{666.67\ \text{N/m}}{50\ \text{kg}}} = 3.6515\ \text{rad/s}$$
> $$\tau_n = \frac{2\pi}{\omega_n} = \frac{2\pi}{3.6515\ \text{rad/s}} = 1.721\ \text{s}$$
>
> **Part (b), Step 1. Convert individual spring rate from $\text{lbf/in}$ to $\text{N/m}$**
> $$k_{\text{each}} = \left(560\ \frac{\text{lbf}}{\text{in}}\right)\left(\frac{4.44822\ \text{N}}{1\ \text{lbf}}\right)\left(\frac{1\ \text{in}}{0.0254\ \text{m}}\right) = 98{,}071.0\ \text{N/m}$$
>
> **Part (b), Step 2. Compute total parallel stiffness**
> $$k_{\text{eq}} = 7\,k_{\text{each}} = 7(98{,}071.0\ \text{N/m}) = 686{,}497\ \text{N/m}$$
>
> **Part (b), Step 3. Compute natural frequency and period**
> $$\omega_n = \sqrt{\frac{k_{\text{eq}}}{m}} = \sqrt{\frac{686{,}497\ \text{N/m}}{300\ \text{kg}}} = 47.836\ \text{rad/s}$$
> $$\tau_n = \frac{2\pi}{\omega_n} = \frac{2\pi}{47.836\ \text{rad/s}} = 0.1313\ \text{s}$$
>
> > [!success] Answer
> > (a) $\tau_n = 1.72\ \text{s}$, (b) $\tau_n = 0.1313\ \text{s}$ ($f_n = 7.61\ \text{Hz}$).

## 3. Free undamped vibration and static deflection

In [[Applications of Higher-Order ODEs]], we proved that when a mass hangs vertically from a spring, the constant gravity force $mg$ cancels the static preload $k\delta_{\text{st}}$ as soon as displacement $x$ is measured from the static equilibrium position. That cancellation turns any linear undamped SDOF system into the canonical equation $m\ddot{x} + kx = 0$, whose natural circular frequency is $\omega_n = \sqrt{k/m}$. In vibration engineering, we use three equivalent methods to obtain $\omega_n$ and exploit static deflection as a fast field and exam shortcut. *(Rao 2019, Sec. 2.1.1, pp. 33 to 35; Hibbeler, Sec. 22.1 to 22.2)*

### 3.1 Three methods to derive the equation of motion

1. **Newton-Euler / D'Alembert's Principle:** Draw the free-body diagram at a small positive displacement $x$ (or $\theta$), apply $\sum F = m\ddot{x}$ (or $\sum M_O = I_O\ddot{\theta}$ from [[Rotation & rigid-body dynamics]]), and group all terms on the left side.
2. **Conservation of Mechanical Energy:** Because an undamped free system has no non-conservative work, total mechanical energy $T + V$ is constant:
   $$\frac{d}{dt}(T + V) = 0$$
   Differentiating $T = \frac{1}{2}m\dot{x}^2$ and $V = \frac{1}{2}kx^2$ gives $(m\ddot{x} + kx)\dot{x} = 0$. Since $\dot{x}$ is not identically zero, $m\ddot{x} + kx = 0$. This method skips internal pin and reaction forces entirely.
3. **Rayleigh's Energy Method:** In SHM ($x = X\sin\omega_n t$), kinetic energy reaches its peak $T_{\max} = \frac{1}{2}m(\omega_n X)^2$ at equilibrium ($V = 0$), and potential energy reaches its peak $V_{\max} = \frac{1}{2}kX^2$ at peak displacement ($T = 0$). Setting $T_{\max} = V_{\max}$ immediately yields:
   $$\omega_n^2 = \frac{k_{\text{eq}}}{m_{\text{eq}}}$$
   Rayleigh's method is the fastest route to $\omega_n$ for coupled pulleys, rolling disks, and loaded beams. *(Rao MV, Sec. 2.5)*

### 3.2 The static-deflection shortcut and the partial-load trap

Whenever the elastic element supports the **entire vibrating weight** $W = mg$ in the direction of vibration, static equilibrium gives $mg = k\delta_{\text{st}}$, so $k/m = g/\delta_{\text{st}}$. Substituting this into $\omega_n = \sqrt{k/m}$ eliminates both $k$ and $m$ *(Rao MV, Sec. 2.2)*:

$$\omega_n = \sqrt{\frac{g}{\delta_{\text{st}}}}, \qquad f_n = \frac{1}{2\pi}\sqrt{\frac{g}{\delta_{\text{st}}}}, \qquad \tau_n = 2\pi\sqrt{\frac{\delta_{\text{st}}}{g}}$$

Using standard gravity $g = 9.80665\ \text{m/s}^2 = 9806.65\ \text{mm/s}^2 = 386.088\ \text{in/s}^2$ gives two high-speed board shortcuts:

$$f_n \approx \frac{15.76}{\sqrt{\delta_{\text{st}}\ [\text{mm}]}}\ \text{Hz}, \qquad f_n \approx \frac{3.127}{\sqrt{\delta_{\text{st}}\ [\text{in}]}}\ \text{Hz}$$

> [!warning] The partial-load static-deflection trap
> The shortcut $\omega_n = \sqrt{g/\delta_{\text{st}}}$ is valid **only** when $\delta_{\text{st}}$ is the static deflection caused by the **full vibrating weight** $W_{\text{total}}$. If a problem tells you that adding a cargo weight $\Delta W$ lowers a truck bed by $\Delta\delta$, while the total spring-borne weight (empty body plus cargo) is $W_{\text{total}}$, you must **not** plug $\Delta\delta$ directly into $\sqrt{g/\delta_{\text{st}}}$. Instead, compute the spring rate first ($k = \Delta W / \Delta\delta$), then find the full static deflection $\delta_{\text{st}} = W_{\text{total}}/k$ (or use $\omega_n = \sqrt{kg/W_{\text{total}}}$).

![[vib-03-static-deflection-and-torsional.webp|480]]
*Left: undamped natural frequency $f_n$ as a function of static deflection $\delta_{\text{st}}$ under full vibrating weight. Right: visual distinction between partial-load deflection $\Delta\delta$ and total static deflection $\delta_{\text{st}} = W_{\text{total}}/k$. Plotted from $f_n = \frac{1}{2\pi}\sqrt{g/\delta_{\text{st}}}$.*

> [!tip] Quick fact
> A stiffer support produces a **smaller** static deflection $\delta_{\text{st}}$ and a **higher** natural frequency $f_n$. A softer support sags more under weight and oscillates at a lower natural frequency.

> [!example] Worked Example 3. Static deflection on a cantilever beam and the partial-load truck trap
> **(a)** A cantilever beam carries a $500\ \text{lb}$ load at its free end that causes a static tip deflection of $2.0\ \text{in}$. Neglecting the beam's own mass, find the natural frequency of vertical oscillation in Hz.
> **(b)** A truck body lowers $5.0\ \text{in}$ when a cargo load of $25{,}000\ \text{lb}$ is placed on it. Compute the vertical oscillation frequency (in cycles/s) of the truck if its total spring-borne weight (body plus cargo) is $40{,}000\ \text{lb}$. *(Board-format static-deflection problems based on Rao MV, Sec. 2.2)*
>
> **Basis:** Linear elastic response, negligible beam/spring mass; $g = 32.174\ \text{ft/s}^2 = 386.088\ \text{in/s}^2$.
>
> **Part (a), Step 1. Verify full-weight condition and apply static-deflection formula**
> The $500\ \text{lb}$ load is the entire vibrating weight, so $\delta_{\text{st}} = 2.0\ \text{in}$ directly:
> $$\omega_n = \sqrt{\frac{g}{\delta_{\text{st}}}} = \sqrt{\frac{386.088\ \text{in/s}^2}{2.0\ \text{in}}} = 13.894\ \text{rad/s}$$
> $$f_n = \frac{\omega_n}{2\pi} = \frac{13.894\ \text{rad/s}}{2\pi} = 2.21\ \text{Hz}$$
>
> **Part (b), Step 1. Find the suspension spring rate from the incremental cargo load**
> $$k = \frac{\Delta W}{\Delta\delta} = \frac{25{,}000\ \text{lb}}{5.0\ \text{in}} = 5000\ \text{lb/in}$$
>
> **Part (b), Step 2. Find the static deflection under the full $40{,}000\ \text{lb}$ spring-borne weight**
> $$\delta_{\text{st}} = \frac{W_{\text{total}}}{k} = \frac{40{,}000\ \text{lb}}{5000\ \text{lb/in}} = 8.0\ \text{in}$$
>
> **Part (b), Step 3. Compute the natural frequency**
> $$\omega_n = \sqrt{\frac{g}{\delta_{\text{st}}}} = \sqrt{\frac{386.088\ \text{in/s}^2}{8.0\ \text{in}}} = 6.947\ \text{rad/s}$$
> $$f_n = \frac{6.947\ \text{rad/s}}{2\pi} = 1.106\ \text{Hz}$$
>
> > [!success] Answer
> > (a) $f_n = 2.21\ \text{Hz}$, (b) $f_n = 1.106\ \text{oscillations/s}$ ($1.11\ \text{Hz}$). (Using the partial deflection $5.0\ \text{in}$ by mistake would give $1.40\ \text{Hz}$, which is $26\%$ too high.)

### 3.3 Torsional free vibration

A circular shaft of length $L$, diameter $d$, and shear modulus $G$ fixed at one end and carrying a disk of mass moment of inertia $I$ at the free end twists through an angle $\theta(t)$. By rotational Newton's second law from [[Rotation & rigid-body dynamics]], the restoring torque $T = -k_t\theta$ produces *(Rao MV, Sec. 2.3; Hibbeler, Sec. 22.1)*:

$$I\ddot{\theta} + k_t\theta = 0, \qquad k_t = \frac{GJ}{L}, \qquad J = \frac{\pi d^4}{32}$$

$$\omega_n = \sqrt{\frac{k_t}{I}} = \sqrt{\frac{GJ}{IL}}, \qquad \tau_n = 2\pi\sqrt{\frac{I}{k_t}} = 2\pi\sqrt{\frac{IL}{GJ}}$$

For a thin uniform circular disk of mass $m$ and radius $R$, the mass moment of inertia about its spin axis is $I = \frac{1}{2}mR^2$. Keep the two inertias strictly separate: **$J$** is the geometric polar moment of area of the **shaft** cross-section ($\text{m}^4$), whereas **$I$** is the mass moment of inertia of the **rotor disk** ($\text{kg}\cdot\text{m}^2$).

> [!example] Worked Example 4. Torsional pendulum natural frequency and period
> A torsional pendulum consists of a solid circular steel shaft of length $L = 0.50\ \text{m}$, diameter $d = 5.0\ \text{mm}$ ($0.50\ \text{cm}$), and shear modulus $G = 8.0 \times 10^4\ \text{MPa}$, clamped at the top and carrying a thin uniform $3.0\ \text{kg}$ disk of radius $R = 30\ \text{cm}$ at its lower end. Calculate (a) the torsional stiffness $k_t$, (b) the disk mass moment of inertia $I$, and (c) the natural circular frequency $\omega_n$ and period $\tau_n$. *(Board-format torsional pendulum problem based on Rao MV, Sec. 2.3)*
>
> **Basis:** Neglect shaft inertia relative to the disk; $G = 8.0 \times 10^4\ \text{MPa} = 8.0 \times 10^{10}\ \text{Pa}$.
>
> **Step 1. Compute polar moment of area $J$ and torsional stiffness $k_t$ of the shaft**
> $$J = \frac{\pi d^4}{32} = \frac{\pi(0.0050\ \text{m})^4}{32} = 6.1359 \times 10^{-11}\ \text{m}^4$$
> $$k_t = \frac{GJ}{L} = \frac{(8.0 \times 10^{10}\ \text{N/m}^2)(6.1359 \times 10^{-11}\ \text{m}^4)}{0.50\ \text{m}} = 9.8175\ \text{N}\cdot\text{m/rad}$$
>
> **Step 2. Compute mass moment of inertia $I$ of the thin disk**
> $$I = \frac{1}{2}mR^2 = \frac{1}{2}(3.0\ \text{kg})(0.30\ \text{m})^2 = 0.1350\ \text{kg}\cdot\text{m}^2$$
>
> **Step 3. Compute natural circular frequency and period**
> $$\omega_n = \sqrt{\frac{k_t}{I}} = \sqrt{\frac{9.8175\ \text{N}\cdot\text{m/rad}}{0.1350\ \text{kg}\cdot\text{m}^2}} = 8.528\ \text{rad/s}$$
> $$\tau_n = \frac{2\pi}{\omega_n} = \frac{2\pi}{8.528\ \text{rad/s}} = 0.737\ \text{s}$$
>
> > [!success] Answer
> > (a) $k_t = 9.82\ \text{N}\cdot\text{m/rad}$, (b) $I = 0.135\ \text{kg}\cdot\text{m}^2$, (c) $\omega_n = 8.53\ \text{rad/s}$ and $\tau_n = 0.737\ \text{s}$. (If a board problem explicitly states $\omega_n$ as a given value, compute $\tau_n = 2\pi/\omega_n$ directly from the given $\omega_n$.)

## 4. Free damped vibration and recoil systems

Every real vibrating machine loses mechanical energy through oil films, air drag, sliding friction, or internal metal hysteresis so free oscillations decay over time. [[Applications of Higher-Order ODEs]] derived the three mathematical solutions of $m\ddot{x} + c\dot{x} + kx = 0$; here we put those regimes to work for engineering measurement, non-viscous friction mechanisms, and recoil absorber design. *(Rao 2019, Sec. 2.1.1, pp. 35 to 37; Rao MV, Sec. 2.6 to 2.8)*

### 4.1 Viscous damping regimes and logarithmic decrement

Dividing $m\ddot{x} + c\dot{x} + kx = 0$ by $m$ gives the standard engineering form $\ddot{x} + 2\zeta\omega_n\dot{x} + \omega_n^2 x = 0$, where the **critical damping constant** $c_c$ and **damping ratio** $\zeta$ are *(Rao 2019, Sec. 2.1.1, p. 35)*:

$$c_c = 2m\omega_n = 2\sqrt{km}, \qquad \zeta = \frac{c}{c_c} = \frac{c}{2\sqrt{km}}$$

| Regime | Condition | Physical motion | Typical engineering hardware |
|---|---|---|---|
| **Underdamped** | $0 < \zeta < 1$ | Oscillates about equilibrium with exponentially decaying envelope $X e^{-\zeta\omega_n t}$ at $\omega_d = \omega_n\sqrt{1-\zeta^2}$ | Steel structures ($\zeta \approx 0.01$ to $0.05$), car suspension ($\zeta \approx 0.25$ to $0.4$) |
| **Critically damped** | $\zeta = 1$ | Returns to static equilibrium in the **shortest possible time without any oscillation** (zero overshoot) | Analog gauge pointers, hydraulic door closers, artillery/rocket recoil return |
| **Overdamped** | $\zeta > 1$ | Creeps back to equilibrium monotonically, more slowly than critical damping | Heavy pneumatic closures, high-viscosity fluid dashpots |

Because $c$ is rarely stamped on a machine nameplate, engineers measure damping experimentally from the free-decay trace of an underdamped system using the **logarithmic decrement $\delta$**, defined as the natural logarithm of the ratio of any two successive peaks separated by one damped period $\tau_d = 2\pi/\omega_d$ (or averaged over $n$ full cycles) *(Rao MV, Sec. 2.6.4)*:

$$\delta = \ln\left(\frac{x_1}{x_2}\right) = \frac{1}{n}\ln\left(\frac{x_0}{x_n}\right) = \frac{2\pi\zeta}{\sqrt{1 - \zeta^2}} \implies \zeta = \frac{\delta}{\sqrt{4\pi^2 + \delta^2}}$$

For lightly damped structures ($\zeta < 0.1$), $\sqrt{1-\zeta^2} \approx 1$, so $\delta \approx 2\pi\zeta$ and $\omega_d \approx \omega_n$ to within $0.5\%$.

> [!tip] Quick fact
> In damped free vibration, **critically damped** ($\zeta = 1$) is the exact boundary at which the system returns to its static equilibrium position without oscillating. Any smaller damping ($\zeta < 1$) oscillates; any larger damping ($\zeta > 1$) returns more slowly without oscillating. *(Rao 2019, Sec. 2.1.1, pp. 35 to 37)*

### 4.2 Non-viscous damping: Coulomb and structural (hysteretic) damping

Not all friction is proportional to velocity. Two non-viscous models appear regularly in mechanical vibration analysis *(Rao MV, Sec. 2.7 to 2.8; Thomson & Dahleh, Sec. 2.7)*:

1. **Coulomb (dry-friction) damping:** A block sliding on a dry surface experiences a constant friction force $F_d = \mu N$ that reverses direction every half-cycle to oppose velocity. Unlike viscous damping:
   - The oscillation frequency is **completely unchanged** ($\omega = \omega_n = \sqrt{k/m}$).
   - Amplitude decays **linearly** (not exponentially), dropping by a fixed amount per cycle:
     $$\Delta X_{\text{half-cycle}} = \frac{2\mu N}{k}, \qquad \Delta X_{\text{full cycle}} = \frac{4\mu N}{k}$$
   - Motion stops permanently in a finite number of cycles once the mass reverses inside the **dead zone** $|x| \le \mu N/k$, where the spring restoring force $k|x|$ can no longer overcome static friction $\mu N$.
2. **Structural (hysteretic or solid) damping:** Even in a vacuum with no external dashpot, cyclic elastic stressing of metals and elastomers traces a closed stress-strain hysteresis loop. Experiments show that the energy dissipated per cycle is proportional to the square of amplitude and **independent of frequency**:
   $$\Delta W_{\text{hyst}} = \pi h X^2 = \pi \eta k X^2$$
   where $h$ is the hysteretic damping constant and $\eta = h/k$ is the dimensionless **loss factor**. In harmonic analysis, this is written as a complex stiffness $k^* = k(1 + i\eta)$, with an equivalent viscous damping coefficient $c_{\text{eq}} = h/\omega = \eta k/\omega$.

![[vib-04-viscous-vs-coulomb-decay.webp|480]]
*Left: exponential amplitude decay of viscous damping compared with linear amplitude decay and dead-zone stopping of Coulomb dry-friction damping. Right: recoil return stroke comparing critically damped return ($\zeta = 1$) against underdamped overshoot ($\zeta = 0.5$) and overdamped creep ($\zeta = 1.8$). Plotted from analytical free-response equations.*

### 4.3 Recoil spring and critical-damping energy absorption

In artillery pieces, forging presses, and rocket launchers, an initial impulse gives the moving mass $m$ a recoil speed $v_0$. When an undamped recoil spring absorbs the recoil stroke over maximum travel $x_{\max}$ and a critically damped dashpot engages at the end of recoil to return the mass smoothly to firing position, conservation of mechanical energy during the recoil stroke fixes the spring rate $k$ directly:

$$\frac{1}{2}m v_0^2 = \frac{1}{2}k x_{\max}^2 \implies k = \frac{m v_0^2}{x_{\max}^2}$$

Once $k$ is set, the critical damping coefficient required for the return dashpot is $c_c = 2\sqrt{km} = 2m v_0 / x_{\max}$.

> [!example] Worked Example 5. Logarithmic decrement and viscous damper identification
> A $25\ \text{kg}$ machine frame supported on springs of total stiffness $k = 10{,}000\ \text{N/m}$ is displaced $18.0\ \text{mm}$ and released. After $5$ complete oscillations, the peak amplitude drops to $4.5\ \text{mm}$. Determine (a) the logarithmic decrement $\delta$, (b) the damping ratio $\zeta$, (c) the damped natural frequency $\omega_d$ and damped period $\tau_d$, and (d) the viscous damping coefficient $c$. *(Based on Rao MV, Sec. 2.6.4)*
>
> **Basis:** Linear underdamped SDOF viscous model ($0 < \zeta < 1$).
>
> **Step 1. Compute logarithmic decrement $\delta$ over $n = 5$ cycles**
> $$\delta = \frac{1}{n}\ln\left(\frac{x_0}{x_n}\right) = \frac{1}{5}\ln\left(\frac{18.0\ \text{mm}}{4.5\ \text{mm}}\right) = \frac{\ln(4)}{5} = 0.2773$$
>
> **Step 2. Compute damping ratio $\zeta$**
> $$\zeta = \frac{\delta}{\sqrt{4\pi^2 + \delta^2}} = \frac{0.2773}{\sqrt{4\pi^2 + (0.2773)^2}} = \frac{0.2773}{6.2893} = 0.04408$$
>
> **Step 3. Compute undamped and damped natural frequencies and damped period**
> $$\omega_n = \sqrt{\frac{k}{m}} = \sqrt{\frac{10{,}000\ \text{N/m}}{25\ \text{kg}}} = 20.00\ \text{rad/s}$$
> $$\omega_d = \omega_n\sqrt{1 - \zeta^2} = (20.00\ \text{rad/s})\sqrt{1 - (0.04408)^2} = 19.98\ \text{rad/s}$$
> $$\tau_d = \frac{2\pi}{\omega_d} = \frac{2\pi}{19.98\ \text{rad/s}} = 0.3145\ \text{s}$$
>
> **Step 4. Compute critical damping and actual damping coefficient**
> $$c_c = 2\sqrt{km} = 2\sqrt{(10{,}000\ \text{N/m})(25\ \text{kg})} = 1000\ \text{N}\cdot\text{s/m}$$
> $$c = \zeta c_c = (0.04408)(1000\ \text{N}\cdot\text{s/m}) = 44.08\ \text{N}\cdot\text{s/m}$$
>
> > [!success] Answer
> > (a) $\delta = 0.277$, (b) $\zeta = 0.0441$, (c) $\omega_d = 19.98\ \text{rad/s}$ and $\tau_d = 0.314\ \text{s}$, (d) $c = 44.1\ \text{N}\cdot\text{s/m}$.

> [!example] Worked Example 6. Recoil spring and critical-damping dashpot for a rocket launcher
> The recoil energy of a rocket launcher of mass $4536\ \text{kg}$ is absorbed by a recoil spring. At the end of the recoil stroke, a viscous dashpot engages so that the launcher returns to its firing position with critical damping (zero oscillation). If the launcher recoils $3.0\ \text{m}$ with an initial recoil speed of $12.0\ \text{m/s}$, compute (a) the required recoil spring constant $k$ and (b) the critical damping coefficient $c_c$ of the return dashpot. *(Board-format recoil problem based on Thomson & Dahleh, Sec. 2.6)*
>
> **Basis:** Undamped energy conversion during recoil stroke ($\frac{1}{2}mv_0^2 = \frac{1}{2}k x_{\max}^2$); dashpot engages only at $x = x_{\max}$ for the return stroke.
>
> **Step 1. Equate initial kinetic energy to maximum spring strain energy**
> $$\frac{1}{2}m v_0^2 = \frac{1}{2}k x_{\max}^2 \implies k = \frac{m v_0^2}{x_{\max}^2}$$
> $$k = \frac{(4536\ \text{kg})(12.0\ \text{m/s})^2}{(3.0\ \text{m})^2} = 72{,}576\ \text{N/m} = 72.58\ \text{kN/m}$$
>
> **Step 2. Compute the critical damping coefficient for the return stroke**
> $$c_c = 2\sqrt{km} = 2\sqrt{(72{,}576\ \text{N/m})(4536\ \text{kg})} = 36{,}288\ \text{N}\cdot\text{s/m} = 36.29\ \text{kN}\cdot\text{s/m}$$
>
> > [!success] Answer
> > (a) $k = 72.6\ \text{kN/m}$ (commonly rounded to $72.5\ \text{kN/m}$ when $m = 10{,}000\ \text{lbm} \approx 4536\ \text{kg}$ is solved in USCS units), (b) $c_c = 36.3\ \text{kN}\cdot\text{s/m}$.


## 5. Forced harmonic vibration and resonance

When a running motor, fan, or reciprocating engine applies a continuous harmonic force $F(t) = F_0\cos(\omega t)$ to a damped SDOF machine, the total response is the sum of the transient (homogeneous) solution, which dies out exponentially as $e^{-\zeta\omega_n t}$, and the persistent **steady-state** (particular) solution $x_p(t) = X\cos(\omega t - \phi)$. [[Applications of Higher-Order ODEs]] derived this particular solution; here we focus on how engineers interpret its frequency-response curves, measure damping in the field, and track energy dissipation. *(Rao 2019, Sec. 2.1.2, pp. 36 to 41)*

### 5.1 Magnification factor and frequency response bands

Defining the **static deflection under the peak force** as $\delta_{\text{st}} = F_0/k$ and the **frequency ratio** as $r = \omega/\omega_n$, the steady-state amplitude $X$ and phase lag $\phi$ are *(Rao 2019, Sec. 2.1.2, pp. 38 to 40)*:

$$M(r) = \frac{X}{\delta_{\text{st}}} = \frac{Xk}{F_0} = \frac{1}{\sqrt{(1 - r^2)^2 + (2\zeta r)^2}}, \qquad \tan\phi = \frac{2\zeta r}{1 - r^2}$$

The frequency-response plot splits cleanly into three engineering bands:

1. **Stiffness-controlled band ($r \ll 1$):** Driving the machine far below its natural frequency keeps $M \approx 1$ and $\phi \approx 0^\circ$. The displacement stays in phase with the applied force, and $X \approx F_0/k$ is governed almost entirely by spring stiffness.
2. **Damping-controlled (resonance) band ($r \approx 1$):** At exact **resonance** ($r = 1$, $\omega = \omega_n$), the inertia force $-m\omega_n^2 X$ and spring force $+kX$ cancel identically. Only the damping force opposes $F_0$, yielding:
   $$M(1) = \frac{1}{2\zeta} = Q, \qquad \phi(1) = 90^\circ$$
   For any $\zeta < 1/\sqrt{2} \approx 0.707$, the true peak of $M(r)$ occurs slightly below $r = 1$ at $r_p = \sqrt{1 - 2\zeta^2}$ with $M_{\max} = \frac{1}{2\zeta\sqrt{1-\zeta^2}}$. For $\zeta \ge 0.707$, $M(r)$ decreases monotonically from $1$ with no resonant peak.
3. **Mass-controlled band ($r \gg 1$):** Driving far above $\omega_n$ makes the inertia term dominate: $M \approx 1/r^2$, $X \approx F_0/(m\omega^2)$, and $\phi \to 180^\circ$ (the mass moves directly opposite the applied force).

> [!info] Resonance
> **Resonance** is the condition in which an external excitation frequency $\omega$ coincides with a system's natural frequency $\omega_n$ ($r = 1$).
>
> In an undamped system ($\zeta = 0$), amplitude grows linearly without bound ($x \propto t\sin\omega_n t$) until nonlinearity or structural fracture intervenes. In a damped system, resonance produces the classic $90^\circ$ phase lag and an amplification factor of $1/(2\zeta)$.
>
> *(Rao 2019, Sec. 2.1.2, pp. 38 to 40)*

### 5.2 Quality factor and energy dissipation per cycle

When a free-decay test is impractical on an installed machine, engineers sweep the excitation frequency across resonance and measure the **half-power bandwidth** $\Delta\omega = \omega_2 - \omega_1$, where $\omega_1$ and $\omega_2$ are the two frequencies on either side of resonance at which the amplitude drops to $M_{\max}/\sqrt{2} \approx 0.707 M_{\max}$ (corresponding to half the dissipated power, since power scales with $X^2$). For light damping ($\zeta \le 0.1$) *(Rao MV, Sec. 3.4; Thomson & Dahleh, Sec. 3.3)*:

$$Q = \frac{1}{2\zeta} \approx \frac{\omega_n}{\omega_2 - \omega_1} = \frac{1}{r_2 - r_1} \implies \zeta \approx \frac{\omega_2 - \omega_1}{2\omega_n}$$

During each complete cycle of harmonic motion $x(t) = X\cos(\omega t - \phi)$, the viscous damper dissipates mechanical energy equal to the area enclosed by its elliptical force-displacement loop *(Rao MV, Sec. 3.9)*:

$$\Delta W_d = \oint c\dot{x}\,dx = \int_0^{2\pi/\omega} c\dot{x}^2\,dt = \pi c \omega X^2$$

To replace any non-viscous damper (Coulomb, hysteretic, or aerodynamic) with an **equivalent viscous damper** $c_{\text{eq}}$ at a given amplitude $X$ and frequency $\omega$, equate its energy loss per cycle $\Delta W$ to $\pi c_{\text{eq}}\omega X^2$:

$$c_{\text{eq}} = \frac{\Delta W}{\pi \omega X^2}$$

For Coulomb friction ($\Delta W = 4\mu N X$), $c_{\text{eq}} = \frac{4\mu N}{\pi \omega X}$. For structural damping ($\Delta W = \pi h X^2$), $c_{\text{eq}} = \frac{h}{\omega} = \frac{\eta k}{\omega}$.

![[vib-05-magnification-phase-qfactor.webp|480]]
*Top: magnification factor $M(r)$ across the stiffness-controlled, damping-controlled, and mass-controlled frequency bands, with the half-power bandwidth $\Delta r = r_2 - r_1 \approx 2\zeta$ marked on the $\zeta = 0.10$ curve. Bottom: phase lag $\phi(r)$ showing every curve crossing $90^\circ$ at $r = 1$. Plotted from Rao 2019, Sec. 2.1.2.*

> [!tip] Quick fact
> At exact resonance ($r = 1$), the phase angle is always $\phi = 90^\circ$ regardless of the damping ratio $\zeta$, and the steady-state amplitude is $X = \frac{F_0}{c\omega_n} = \frac{F_0}{2\zeta k}$.

> [!example] Worked Example 7. Forced damped vibration and energy dissipation per cycle
> A $40\ \text{kg}$ electric motor is mounted on elastic supports with total stiffness $k = 16{,}000\ \text{N/m}$ and viscous damping $c = 160\ \text{N}\cdot\text{s/m}$. During operation, it experiences a harmonic vertical force of amplitude $F_0 = 240\ \text{N}$ at $f = 2.50\ \text{Hz}$. Determine (a) the damping ratio $\zeta$ and frequency ratio $r$, (b) the steady-state amplitude $X$ and phase lag $\phi$, (c) the amplitude if the motor ran at resonance ($r = 1$), and (d) the energy dissipated by the damper per cycle at $2.50\ \text{Hz}$. *(Based on Rao 2019, Sec. 2.1.2)*
>
> **Basis:** Linear viscously damped SDOF forced response; steady state after transients decay.
>
> **Step 1. Compute $\omega_n$, $c_c$, $\zeta$, $\omega$, and $r$**
> $$\omega_n = \sqrt{\frac{k}{m}} = \sqrt{\frac{16{,}000\ \text{N/m}}{40\ \text{kg}}} = 20.00\ \text{rad/s} \quad (f_n = 3.183\ \text{Hz})$$
> $$c_c = 2\sqrt{km} = 2\sqrt{(16{,}000\ \text{N/m})(40\ \text{kg})} = 1600\ \text{N}\cdot\text{s/m}$$
> $$\zeta = \frac{c}{c_c} = \frac{160\ \text{N}\cdot\text{s/m}}{1600\ \text{N}\cdot\text{s/m}} = 0.100$$
> $$\omega = 2\pi f = 2\pi(2.50\ \text{Hz}) = 15.708\ \text{rad/s}$$
> $$r = \frac{\omega}{\omega_n} = \frac{15.708\ \text{rad/s}}{20.00\ \text{rad/s}} = 0.7854$$
>
> **Step 2. Compute static deflection $\delta_{\text{st}}$, magnification factor $M$, amplitude $X$, and phase lag $\phi$**
> $$\delta_{\text{st}} = \frac{F_0}{k} = \frac{240\ \text{N}}{16{,}000\ \text{N/m}} = 0.0150\ \text{m} = 15.0\ \text{mm}$$
> $$M(r) = \frac{1}{\sqrt{(1 - 0.7854^2)^2 + [2(0.100)(0.7854)]^2}} = \frac{1}{\sqrt{(0.3831)^2 + (0.1571)^2}} = 2.415$$
> $$X = \delta_{\text{st}}\,M(r) = (15.0\ \text{mm})(2.415) = 36.2\ \text{mm}$$
> $$\phi = \tan^{-1}\!\left(\frac{2\zeta r}{1 - r^2}\right) = \tan^{-1}\!\left(\frac{0.1571}{0.3831}\right) = 22.3^\circ$$
>
> **Step 3. Compute amplitude at resonance ($r = 1$)**
> $$X_{\text{res}} = \frac{\delta_{\text{st}}}{2\zeta} = \frac{15.0\ \text{mm}}{2(0.100)} = 75.0\ \text{mm}$$
>
> **Step 4. Compute energy dissipated per cycle at $2.50\ \text{Hz}$**
> $$\Delta W_d = \pi c \omega X^2 = \pi(160\ \text{N}\cdot\text{s/m})(15.708\ \text{rad/s})(0.03622\ \text{m})^2 = 10.36\ \text{J}$$
>
> > [!success] Answer
> > (a) $\zeta = 0.100$, $r = 0.785$, (b) $X = 36.2\ \text{mm}$ lagging the force by $\phi = 22.3^\circ$, (c) $X_{\text{res}} = 75.0\ \text{mm}$, (d) $\Delta W_d = 10.36\ \text{J/cycle}$.

## 6. Rotating unbalance and shaft critical speed

In industrial plants, the single most common source of vibration is **rotating unbalance**. Even on a precision-machined turbine rotor, pump impeller, or belt pulley, casting porosity, keyways, or uneven blade deposits shift the rotor's mass center $G$ by a small eccentricity $e$ away from the bearing centerline $O$. As established in [[Rotation & rigid-body dynamics]], spinning that offset mass $m_0$ at angular velocity $\omega$ generates a centrifugal force $F_0 = m_0 e \omega^2$ that sweeps around at once-per-revolution ($1\times\text{RPM}$). Unlike a fixed-amplitude shaker, this force grows with the **square** of rotational speed. *(Rao MV, Sec. 3.5; Thomson & Dahleh, Sec. 3.4)*

### 6.1 Rotating unbalance response and high-speed self-centering

Consider a machine of total mass $M$ (including the unbalanced mass $m_0$ at eccentricity $e$) constrained to vibrate vertically on springs $k$ and damper $c$. The vertical component of the rotating centrifugal force is $(m_0 e \omega^2)\sin(\omega t)$, giving the equation of motion:

$$M\ddot{x} + c\dot{x} + kx = m_0 e \omega^2 \sin(\omega t)$$

Replacing $F_0$ by $m_0 e \omega^2$ in the forced-response formula and dividing through by $k = M\omega_n^2$ yields the dimensionless rotating-unbalance response *(Rao MV, Sec. 3.5)*:

$$\frac{M X}{m_0 e} = \frac{r^2}{\sqrt{(1 - r^2)^2 + (2\zeta r)^2}}, \qquad \tan\phi = \frac{2\zeta r}{1 - r^2}$$

Three physical behaviors follow directly from this curve:

- **At low speed ($r \ll 1$):** The numerator $r^2 \to 0$, so amplitude starts at zero and grows quadratically with speed. The heavy side points outward ($\phi \approx 0^\circ$).
- **At resonance ($r = 1$):** $\frac{MX}{m_0 e} = \frac{1}{2\zeta}$ so only damping limits the vibration amplitude.
- **At high speed ($r \gg 1$):** Both numerator and denominator grow like $r^2$, so $\frac{MX}{m_0 e} \to 1$ ($X \to m_0 e / M$) while $\phi \to 180^\circ$. The heavy spot flips **inward** toward the bearing centerline, and the rotor spins smoothly around its own center of mass (**self-centering**).

### 6.2 Critical speed and whirling of rotating shafts

When a flexible steel shaft carrying a rotor disk of mass $m$ (weight $W = mg$) spins between two bearings, any slight eccentricity $e$ bows the shaft outward by radial deflection $r_s$. Equilibrium between the elastic bending restoring force $k r_s$ and the centrifugal force $m(r_s + e)\omega^2$ gives *(Hibbeler, Sec. 22.3; Rao MV, Sec. 9.6)*:

$$k r_s = m(r_s + e)\omega^2 \implies r_s = \frac{e\,(\omega/\omega_n)^2}{1 - (\omega/\omega_n)^2}$$

As the spin speed $\omega$ approaches the shaft's lowest transverse bending natural frequency $\omega_n = \sqrt{k/m}$, the denominator goes to zero and the shaft bows violently in a rotating jump-rope shape called **synchronous whirling**. That speed is the **critical speed**:

$$\omega_c = \omega_n = \sqrt{\frac{k}{m}} = \sqrt{\frac{g}{\delta_{\text{st}}}}$$

In revolutions per minute ($\text{rpm}$), the lowest critical speed $N_c = \frac{30}{\pi}\omega_c$ reduces to two standard board formulas:

$$N_c = \frac{30}{\pi}\sqrt{\frac{g}{\delta_{\text{st}}}} = \frac{945.8}{\sqrt{\delta_{\text{st}}\ [\text{mm}]}}\ \text{rpm} = \frac{187.7}{\sqrt{\delta_{\text{st}}\ [\text{in}]}}\ \text{rpm}$$

For a uniform circular shaft of diameter $d$ ($I = \frac{\pi d^4}{64}$) supported by two self-aligning (simply supported) bearings at distances $a$ and $b$ from a concentrated rotor or pulley load $W$ ($L = a + b$), the static bending deflection is:

$$\delta_{\text{st}} = \frac{W a^2 b^2}{3 E I L}$$

**Stiff vs. flexible shafts:** Machines designed to operate below their first critical speed ($N_{\text{op}} < N_c$, typically $N_{\text{op}} \le 0.7 N_c$) use **stiff shafts**. High-speed steam turbines and centrifugal compressors often run on **flexible shafts** above $N_c$ ($N_{\text{op}} \ge 1.4 N_c$) to take advantage of supercritical self-centering, accelerating rapidly through $N_c$ during startup and shutdown so resonance has no time to build up.

**Dunkerley's formula (multiple rotors on one shaft):** When a shaft carries $n$ separate disks (plus its own distributed mass), **Dunkerley's empirical equation** provides a safe **lower bound** on the fundamental critical speed $\omega_1$ from the individual critical speeds $\omega_{ii}$ of each mass acting alone *(Rao MV, Sec. 9.6)*:

$$\frac{1}{\omega_1^2} \approx \frac{1}{\omega_{00}^2} + \frac{1}{\omega_{11}^2} + \frac{1}{\omega_{22}^2} + \cdots + \frac{1}{\omega_{nn}^2}$$

> [!info] Critical speed and shaft balancing
> **Critical speed ($N_c$)** is the rotational speed at which the centrifugal deflecting force on a rotating shaft equals its elastic restoring stiffness (coinciding with the shaft's transverse bending natural frequency) and produces violent whirling vibration.
>
> **Shaft balancing** is the process of redistributing mass (adding trial weights or drilling material away) on a rotating body to reduce vibrations arising from centrifugal unbalance forces. **Static balancing** corrects a thin single-plane rotor ($\sum m_i \mathbf{r}_i = \mathbf{0}$ so net centrifugal force vanishes). **Dynamic balancing** uses two axial correction planes ($\sum m_i \mathbf{r}_i = \mathbf{0}$ and $\sum m_i \mathbf{r}_i z_i = \mathbf{0}$, eliminating both net force and the dynamic rocking couple derived in [[Rotation & rigid-body dynamics]]).

![[vib-06-rotating-unbalance-whirling.webp|480]]
*Left: Jeffcott rotor cross-section comparing subcritical whirling (heavy side $G$ outward) against supercritical self-centering ($G$ pulled inward toward bearing centerline $O$). Right: dimensionless rotating-unbalance amplitude curve $MX/(m_0 e)$ approaching unity at high frequency ratio $r$. Plotted from Rao MV, Sec. 3.5.*

> [!tip] Quick fact
> Always reduce unbalance at the source first (**balance first, isolate second**). Vibration isolation mounts only soften what reaches the floor; they cannot reduce internal bearing loads inside an unbalanced machine.

> [!example] Worked Example 8. Lowest critical speed of a shaft with an off-center pulley
> A solid steel shaft of diameter $d = 1.58\ \text{in}$ carries a pulley imposing a transverse bending load of $W = 800\ \text{lb}$. The shaft is supported by two self-aligning bearings located $a = 5.0\ \text{in}$ and $b = 15.0\ \text{in}$ from the pulley. Taking $E = 30 \times 10^6\ \text{psi}$ and neglecting the shaft's own weight, determine the lowest critical speed of the shaft in $\text{rpm}$. *(Board-format shaft critical-speed problem based on Rao MV, Sec. 9.6)*
>
> **Basis:** Simply supported uniform circular shaft, concentrated load $W$ at $(a, b)$, $L = a + b = 20.0\ \text{in}$; $g = 32.174\ \text{ft/s}^2 = 386.088\ \text{in/s}^2$.
>
> **Step 1. Compute the rectangular area moment of inertia $I$ of the circular shaft**
> $$I = \frac{\pi d^4}{64} = \frac{\pi(1.58\ \text{in})^4}{64} = 0.30591\ \text{in}^4$$
>
> **Step 2. Compute the static bending deflection $\delta_{\text{st}}$ under the pulley**
> $$\delta_{\text{st}} = \frac{W a^2 b^2}{3 E I L} = \frac{(800\ \text{lb})(5.0\ \text{in})^2 (15.0\ \text{in})^2}{3(30 \times 10^6\ \text{lb/in}^2)(0.30591\ \text{in}^4)(20.0\ \text{in})}$$
> $$\delta_{\text{st}} = \frac{4.50 \times 10^6\ \text{lb}\cdot\text{in}^4}{5.5064 \times 10^8\ \text{lb}\cdot\text{in}^3} = 0.008172\ \text{in}$$
>
> **Step 3. Compute the lowest critical speed in $\text{rad/s}$ and $\text{rpm}$**
> $$\omega_c = \sqrt{\frac{g}{\delta_{\text{st}}}} = \sqrt{\frac{386.088\ \text{in/s}^2}{0.008172\ \text{in}}} = 217.36\ \text{rad/s}$$
> $$N_c = \frac{30\,\omega_c}{\pi} = \frac{30(217.36\ \text{rad/s})}{\pi} = 2075.6\ \text{rpm} \approx 2076\ \text{rpm}$$
>
> > [!success] Answer
> > $N_c = 2076\ \text{rpm}$. (Check: $187.7 / \sqrt{0.008172} = 2076\ \text{rpm}$.)

> [!example] Worked Example 9. Steady-state unbalance amplitude of a centrifugal fan
> A centrifugal fan assembly of total mass $M = 120\ \text{kg}$ rests on spring mounts with total stiffness $k = 48{,}000\ \text{N/m}$ and damping ratio $\zeta = 0.15$. Its impeller has an unbalance of $m_0 = 0.40\ \text{kg}$ at eccentricity $e = 150\ \text{mm}$. If the fan runs at $N = 900\ \text{rpm}$, find (a) the steady-state vibration amplitude $X$ at $900\ \text{rpm}$, (b) the amplitude when passing through resonance ($r = 1$), and (c) the high-speed self-centering limit as $r \to \infty$. *(Based on Rao MV, Sec. 3.5)*
>
> **Basis:** SDOF vertical motion excited by rotating unbalance $F_0 = m_0 e \omega^2$.
>
> **Step 1. Compute $\omega_n$, operating $\omega$, and frequency ratio $r$**
> $$\omega_n = \sqrt{\frac{k}{M}} = \sqrt{\frac{48{,}000\ \text{N/m}}{120\ \text{kg}}} = 20.00\ \text{rad/s} \quad (N_n = 191.0\ \text{rpm})$$
> $$\omega = \frac{2\pi N}{60} = \frac{2\pi(900\ \text{rpm})}{60\ \text{s/min}} = 94.25\ \text{rad/s}$$
> $$r = \frac{\omega}{\omega_n} = \frac{94.25\ \text{rad/s}}{20.00\ \text{rad/s}} = 4.712$$
>
> **Step 2. Compute steady-state amplitude $X$ at $900\ \text{rpm}$**
> $$\frac{m_0 e}{M} = \frac{(0.40\ \text{kg})(0.150\ \text{m})}{120\ \text{kg}} = 0.000500\ \text{m} = 0.500\ \text{mm}$$
> $$X = \left(\frac{m_0 e}{M}\right)\frac{r^2}{\sqrt{(1 - r^2)^2 + (2\zeta r)^2}} = (0.500\ \text{mm})\frac{(4.712)^2}{\sqrt{(1 - 4.712^2)^2 + [2(0.15)(4.712)]^2}}$$
> $$X = (0.500\ \text{mm})\frac{22.207}{\sqrt{(-21.207)^2 + (1.414)^2}} = (0.500\ \text{mm})(1.0448) = 0.522\ \text{mm}$$
>
> **Step 3. Compute resonant amplitude ($r = 1$) and high-speed limit ($r \to \infty$)**
> $$X_{\text{res}} = \frac{m_0 e}{2\zeta M} = \frac{0.500\ \text{mm}}{2(0.15)} = 1.67\ \text{mm}$$
> $$X_{\infty} = \frac{m_0 e}{M} = 0.500\ \text{mm}$$
>
> > [!success] Answer
> > (a) $X = 0.522\ \text{mm}$ at $900\ \text{rpm}$, (b) $X_{\text{res}} = 1.67\ \text{mm}$ at $191\ \text{rpm}$, (c) $X_{\infty} = 0.500\ \text{mm}$.

## 7. Base excitation and vibration isolation

Vibration isolation solves two mirror-image engineering problems: preventing a vibrating compressor or punch press from shaking the building floor (**force isolation**), and preventing a vibrating road or factory floor from shaking a sensitive optical table or vehicle passenger (**motion/base isolation**). Both problems are governed by the exact same dimensionless function: **transmissibility**. *(Rao MV, Sec. 3.6 and 9.10; Thomson & Dahleh, Sec. 3.5 to 3.6)*

### 7.1 Transmissibility and the $\sqrt{2}$ isolation boundary

- **Force isolation:** When a harmonic force $F_0\cos(\omega t)$ drives a mass on a spring-damper mount, the total force transmitted into the rigid foundation is the vector sum of the spring force ($kX$) and the damper force ($c\omega X$, $90^\circ$ ahead): $F_T = \sqrt{(kX)^2 + (c\omega X)^2} = kX\sqrt{1 + (2\zeta r)^2}$.
- **Base (support) excitation:** When the floor moves harmonically as $y(t) = Y\cos(\omega t)$, the absolute steady-state amplitude $X$ of the mounted mass satisfies $m\ddot{x} + c(\dot{x}-\dot{y}) + k(x-y) = 0$.

Dividing $F_T/F_0$ for force isolation or $X/Y$ for base excitation yields the identical **transmissibility ratio $T_r$**:

$$T_r = \frac{F_T}{F_0} = \frac{X}{Y} = \sqrt{\frac{1 + (2\zeta r)^2}{(1 - r^2)^2 + (2\zeta r)^2}}$$

Every transmissibility curve, regardless of damping ratio $\zeta$, passes through the single fixed point $(r = \sqrt{2},\ T_r = 1)$:

1. **Amplification region ($r < \sqrt{2} \approx 1.414$):** $T_r > 1$, so the mount transmits **more** force or motion than a rigid bolt-down! Increasing damping lowers the resonant peak.
2. **Isolation region ($r > \sqrt{2}$):** $T_r < 1$, so transmitted vibration is reduced. **Isolation efficiency** (percentage reduction) is:
   $$\eta_{\text{iso}} = (1 - T_r) \times 100\%$$
   In this region, **increasing damping actually increases $T_r$ and degrades isolation** because the viscous dashpot transmits force proportional to velocity ($c\omega X$) at high frequencies. Practical mounts therefore use light damping ($\zeta \approx 0.05$ to $0.10$), just enough to restrain motion during startup through $r = 1$. For negligible damping ($\zeta \approx 0$, $r > \sqrt{2}$), transmissibility simplifies to:
   $$T_r = \frac{1}{r^2 - 1} \implies r = \sqrt{1 + \frac{1}{T_r}}$$

> [!warning] The stiffer-mount isolation trap
> A common board and field misconception is that bolting a machine onto stiffer mounts improves vibration isolation. It does the opposite: stiffer mounts raise $\omega_n$, which lowers $r = \omega/\omega_n$ toward resonance and **increases** transmitted force. Effective isolation requires **softer** mounts (larger static deflection $\delta_{\text{st}}$) so that $r = \omega/\omega_n$ sits well above $\sqrt{2}$ (typically $r \ge 2.5$ to $4$).

**Industrial isolator selection:**

| Isolator type | Typical operating band | Practical engineering notes |
|---|---|---|
| Cork, felt, or neoprene pads | High frequency ($> 30\ \text{Hz}$) | Small static deflection ($1$ to $3\ \text{mm}$); blocks structure-borne noise |
| Rubber-in-shear mounts | Medium frequency ($10$ to $30\ \text{Hz}$) | Moderate deflection ($3$ to $12\ \text{mm}$); built-in hysteretic damping ($\zeta \approx 0.05$ to $0.10$) |
| Helical steel coil springs | Low frequency ($3$ to $15\ \text{Hz}$) | Large static deflection ($15$ to $50\ \text{mm}$); near-zero damping, often paired with snubbers |
| Air springs / inertia blocks | Very low frequency ($1$ to $5\ \text{Hz}$) | Heavy concrete inertia block lowers center of gravity and reduces vibration amplitude |

### 7.2 Seismic vibration instruments: vibrometer vs. accelerometer

A seismic transducer houses a small proof mass $m$ on a spring $k$ and damper $c$ inside a casing bolted to the vibrating machine (whose motion is $y(t) = Y\cos\omega t$). The instrument measures the **relative displacement** $z = x - y$ between the mass and the casing, whose steady-state amplitude $Z$ obeys *(Rao MV, Sec. 10.5; Thomson & Dahleh, Sec. 3.6)*:

$$\frac{Z}{Y} = \frac{r^2}{\sqrt{(1 - r^2)^2 + (2\zeta r)^2}}$$

- **Vibrometer (displacement pickup):** Designed with a **low natural frequency** (heavy mass, soft spring) so that $r = \omega/\omega_n \gg 1$ (typically $r \ge 3$). Then $Z/Y \approx 1$, meaning the proof mass stays nearly stationary in space and the relative reading $Z$ directly measures the machine's displacement amplitude $Y$.
- **Accelerometer:** Designed with a **high natural frequency** (light mass, stiff spring) so that $r = \omega/\omega_n \ll 1$ (typically $r \le 0.3$). Then the denominator stays near $1$ and:
  $$Z \approx r^2 Y = \frac{\omega^2 Y}{\omega_n^2} = \frac{a_{\max}}{\omega_n^2}$$
  so $Z$ is directly proportional to the base acceleration amplitude $a_{\max} = \omega^2 Y$. Selecting $\zeta \approx 0.70$ keeps the denominator within $1\%$ of unity up to $r \approx 0.4$ while maintaining a nearly linear phase lag (zero waveform distortion).

![[vib-07-transmissibility-isolation.webp|480]]
*Left: force and base-motion transmissibility $T_r$ vs. frequency ratio $r$, marking the universal crossover at $r = \sqrt{2}$ and showing why low damping improves high-frequency isolation. Right: seismic instrument relative response $Z/Y$ comparing the accelerometer band ($r \ll 1$) and vibrometer band ($r \gg 1$). Plotted from Rao MV, Sec. 3.6 and 10.5.*

> [!tip] Quick fact
> Memorize the two seismic instrument rules by their natural frequencies: a **vibrometer** uses a **low** $\omega_n$ ($r \gg 1$) to read displacement $Y$, whereas an **accelerometer** uses a **high** $\omega_n$ ($r \ll 1$, with $\zeta \approx 0.7$) to read acceleration $\omega^2 Y$.

> [!example] Worked Example 10. Vibration isolator selection for an industrial compressor
> A reciprocating compressor of total mass $m = 500\ \text{kg}$ operates at $N = 1200\ \text{rpm}$ and is to be mounted on four identical parallel spring isolators. Specify the isolation system to achieve $85\%$ force isolation ($T_r = 0.15$) assuming negligible damping ($\zeta \approx 0$): find (a) the required frequency ratio $r$ and natural frequency $f_n$, (b) the total stiffness $k_{\text{total}}$ and stiffness per isolator $k_{\text{mount}}$, (c) the required static deflection $\delta_{\text{st}}$, and (d) the actual isolation efficiency if rubber mounts with $\zeta = 0.10$ were used at the same stiffness. *(Based on Rao MV, Sec. 9.10)*
>
> **Basis:** SDOF vertical isolation; $85\%$ isolation means $15\%$ transmitted ($T_r = 0.15$); $g = 9.80665\ \text{m/s}^2$.
>
> **Step 1. Convert operating speed to $\text{Hz}$ and $\text{rad/s}$**
> $$f = \frac{N}{60} = \frac{1200\ \text{rpm}}{60\ \text{s/min}} = 20.00\ \text{Hz}$$
> $$\omega = 2\pi f = 2\pi(20.00\ \text{Hz}) = 125.66\ \text{rad/s}$$
>
> **Step 2. Solve undamped transmissibility for required frequency ratio $r$ and natural frequency**
> $$T_r = \frac{1}{r^2 - 1} = 0.15 \implies r = \sqrt{1 + \frac{1}{0.15}} = \sqrt{7.6667} = 2.769$$
> $$\omega_n = \frac{\omega}{r} = \frac{125.66\ \text{rad/s}}{2.769} = 45.38\ \text{rad/s}, \qquad f_n = \frac{45.38\ \text{rad/s}}{2\pi} = 7.22\ \text{Hz}$$
>
> **Step 3. Compute total stiffness, stiffness per mount, and static deflection**
> $$k_{\text{total}} = m\omega_n^2 = (500\ \text{kg})(45.384\ \text{rad/s})^2 = 1.0299 \times 10^6\ \text{N/m} = 1030\ \text{kN/m}$$
> $$k_{\text{mount}} = \frac{k_{\text{total}}}{4} = \frac{1029.9\ \text{kN/m}}{4} = 257.5\ \text{kN/m}$$
> $$\delta_{\text{st}} = \frac{mg}{k_{\text{total}}} = \frac{(500\ \text{kg})(9.80665\ \text{m/s}^2)}{1.0299 \times 10^6\ \text{N/m}} = 0.00476\ \text{m} = 4.76\ \text{mm}$$
>
> **Step 4. Check transmissibility with $\zeta = 0.10$ at $r = 2.769$**
> $$T_{r,\text{damped}} = \sqrt{\frac{1 + [2(0.10)(2.769)]^2}{(1 - 2.769^2)^2 + [2(0.10)(2.769)]^2}} = \sqrt{\frac{1.3067}{44.444 + 0.3067}} = 0.1709$$
> $$\eta_{\text{iso,damped}} = (1 - 0.1709) \times 100\% = 82.9\%$$
>
> > [!success] Answer
> > (a) $r = 2.77$ and $f_n = 7.22\ \text{Hz}$, (b) $k_{\text{total}} = 1030\ \text{kN/m}$ ($257.5\ \text{kN/m}$ per mount), (c) $\delta_{\text{st}} = 4.76\ \text{mm}$, (d) adding $\zeta = 0.10$ degrades isolation from $85.0\%$ to $82.9\%$.

## 8. Self-checks

> [!question]- 1. A $0.025\ \text{kg}$ mass oscillates on a spring of stiffness $k = 0.44\ \text{N/m}$. If you double the initial pull-down amplitude from $20\ \text{mm}$ to $40\ \text{mm}$, how do the period $\tau_n$ and maximum accelerating force $F_{\max}$ change?
> > [!success]- Answer
> > In linear SHM, the natural period $\tau_n = 2\pi\sqrt{m/k} = 2\pi\sqrt{0.025/0.44} = 1.50\ \text{s}$ is **independent of amplitude**, so it stays $1.50\ \text{s}$. The maximum accelerating force $F_{\max} = m\omega_n^2 X = kX$ is linear in amplitude, so doubling $X$ **doubles** $F_{\max}$.

> [!question]- 2. Five identical springs of rate $600\ \text{lb/in}$ are connected in **series** to support a $7000\ \text{lb}$ load. Why is the natural frequency much lower than if they were in parallel, and what is $\omega_n$?
> > [!success]- Answer
> > In series, every spring carries the full $7000\ \text{lb}$ load and their deflections add, so $k_{\text{eq}} = k/5 = 600/5 = 120\ \text{lb/in}$ (25 times softer than five springs in parallel, which would give $3000\ \text{lb/in}$). With $m = W/g = 7000 / 386.088 = 18.131\ \text{lb}\cdot\text{s}^2/\text{in}$, $\omega_n = \sqrt{120 / 18.131} = 2.57\ \text{rad/s}$.

> [!question]- 3. A $180\ \text{lb}$ person stands at midspan of a simply supported plank and deflects it $1.0\ \text{in}$. A $200\ \text{lb}$ person stands on a stiffer plank and also deflects it $1.0\ \text{in}$. Which person bounces at a higher natural frequency?
> > [!success]- Answer
> > Neither: both bounce at the **exact same** frequency $f_n = \frac{1}{2\pi}\sqrt{386.088 / 1.0} = 3.13\ \text{Hz}$ (commonly rounded to $3.1\ \text{Hz}$). When the static deflection is caused by the full vibrating weight, mass cancels out of $\omega_n = \sqrt{g/\delta_{\text{st}}}$.

> [!question]- 4. How can you tell immediately from a free-vibration decay plot whether a system is governed by viscous damping or Coulomb dry-friction damping?
> > [!success]- Answer
> > A **viscous** damper produces a curved **exponential** decay envelope ($X e^{-\zeta\omega_n t}$) that approaches zero asymptotically without ever stopping cleanly. A **Coulomb** damper produces a **straight-line (linear)** decay envelope dropping by $4\mu N/k$ per cycle and stops abruptly at a nonzero offset inside the dead zone $|x| \le \mu N/k$.

> [!question]- 5. A rotating turbine shaft runs smoothly at $3600\ \text{rpm}$, which is above its first critical speed of $2200\ \text{rpm}$. Does its heavy (unbalanced) side point outward toward the bearing housing or inward toward the shaft centerline?
> > [!success]- Answer
> > **Inward.** Above the critical speed ($r = 3600/2200 = 1.64 > 1$), the phase lag $\phi$ exceeds $90^\circ$ and approaches $180^\circ$, pulling the mass center $G$ inward toward the bearing axis $O$ (supercritical self-centering).

> [!question]- 6. A plant technician tries to quiet a vibrating $1800\ \text{rpm}$ fan (currently running at $r = 3.0$) by installing stiffer rubber pads and a heavier hydraulic damper. Why do both changes make floor vibration worse?
> > [!success]- Answer
> > Stiffer pads raise $\omega_n$, pushing $r = \omega/\omega_n$ down toward the $r = \sqrt{2}$ crossover and increasing $T_r$. Adding heavier damping in the isolation region ($r > \sqrt{2}$) raises the numerator term $(2\zeta r)^2$ in $T_r$ and transmits more high-frequency force through the damper.

> [!question]- 7. You need to measure the vibration acceleration of a gearbox running at $200\ \text{Hz}$. Should you choose a seismic sensor with natural frequency $f_n = 20\ \text{Hz}$ or $f_n = 2000\ \text{Hz}$?
> > [!success]- Answer
> > Choose $f_n = 2000\ \text{Hz}$ ($r = 200/2000 = 0.10 \ll 1$). An accelerometer requires a high natural frequency so $r \ll 1$ and relative deflection $Z \approx a_{\max}/\omega_n^2$ tracks acceleration cleanly. A $20\ \text{Hz}$ sensor ($r = 10 \gg 1$) would measure displacement instead of acceleration.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: SHM frequency, period, mass, or accelerating force
- **Spot it:** Given $m$ and $k$ (or $\tau$ and $k$, or oscillations per minute $N$ and displacement $x$ from mid-travel); asks for $\tau$, $f$, $\omega_n$, $m$, or accelerating force $F$.
- **3-Minute Steps:**
  1. Convert $N$ ($\text{osc/min}$ or $\text{rpm}$) to $\omega = 2\pi N / 60$ ($\text{rad/s}$), and convert $x$ from $\text{mm}$ to $\text{m}$.
  2. Use $\omega_n = \sqrt{k/m}$, $\tau_n = 2\pi\sqrt{m/k}$, or invert for mass: $m = k(\tau_n / 2\pi)^2$.
  3. For accelerating force at distance $x$ from mid-travel: $F = m\omega^2 x$.
- **Traps & conventions:** Never plug $f$ ($\text{Hz}$) directly into $m\omega^2 x$ without multiplying by $2\pi$. Watch peak-to-peak travel ($2X$) vs. amplitude ($X$ from mid-travel).
- **Sanity check:** $\omega_n$ is always $2\pi \approx 6.283$ times larger than $f_n$.

### Pattern 2: Series and parallel spring combinations (with unit mixing)
- **Spot it:** Multiple helical coils arranged "in parallel" or "in series" (end-to-end), sometimes mixing $\text{lbf/in}$ stiffness with $\text{kg}$ mass.
- **3-Minute Steps:**
  1. Convert every spring rate to a single consistent system first ($1\ \text{lbf/in} = 175.127\ \text{N/m}$).
  2. Parallel: $k_{\text{eq}} = \sum k_i$ (for $n$ identical springs, $nk$). Series: $1/k_{\text{eq}} = \sum 1/k_i$ (for $n$ identical springs, $k/n$).
  3. Compute $\omega_n = \sqrt{k_{\text{eq}}/m}$ and $\tau_n = 2\pi/\omega_n$.
- **Traps & conventions:** Do not swap series and parallel rules (springs follow capacitor rules, not resistor rules). In USCS units with weight $W$ ($\text{lb}$) and $k$ ($\text{lb/in}$), divide $W$ by $g = 386.088\ \text{in/s}^2$, never $32.174\ \text{ft/s}^2$.
- **Sanity check:** Series $k_{\text{eq}}$ must be smaller than the smallest single spring; parallel $k_{\text{eq}}$ must be larger than the largest.

### Pattern 3: Static-deflection natural frequency (beams, boards, vehicles)
- **Spot it:** A weight or person stands on a simply supported beam, cantilever, or truck suspension and causes a static deflection $\delta_{\text{st}}$ (in $\text{in}$ or $\text{mm}$).
- **3-Minute Steps:**
  1. Verify whether $\delta_{\text{st}}$ is caused by the **entire** vibrating weight $W_{\text{total}}$ or only an **added** load $\Delta W$.
  2. If partial load: find $k = \Delta W/\Delta\delta$, then $\delta_{\text{st}} = W_{\text{total}}/k$.
  3. Apply $f_n = \frac{1}{2\pi}\sqrt{g/\delta_{\text{st}}}$ (or shortcuts $15.76/\sqrt{\delta_{\text{st}}\ [\text{mm}]}$ and $3.127/\sqrt{\delta_{\text{st}}\ [\text{in}]}$).
- **Traps & conventions:** Using $g = 32.2\ \text{ft/s}^2$ when $\delta_{\text{st}}$ is in inches gives an answer off by $\sqrt{12} = 3.46\times$. Always match $\text{in}$ with $386.1\ \text{in/s}^2$ and $\text{mm}$ with $9807\ \text{mm/s}^2$.
- **Sanity check:** A $1\ \text{in}$ ($25.4\ \text{mm}$) sag always gives $f_n \approx 3.13\ \text{Hz}$ ($\tau_n \approx 0.32\ \text{s}$).

### Pattern 4: Torsional pendulum and recoil spring sizing
- **Spot it:** Circular shaft ($L, d, G$) carrying a disk ($m, R$), OR a heavy mass ($m$) recoiling at speed $v_0$ over stroke $x_{\max}$ with critical-damping return.
- **3-Minute Steps:**
  1. Torsional: compute $J = \pi d^4/32$, $k_t = GJ/L$, $I = \frac{1}{2}mR^2$, then $\omega_n = \sqrt{k_t/I}$ and $\tau_n = 2\pi/\omega_n$. (If $\omega_n$ is explicitly given in the stem, go straight to $\tau_n = 2\pi/\omega_n$.)
  2. Recoil: equate kinetic and strain energy for spring rate $k = m v_0^2 / x_{\max}^2$, then critical damper $c_c = 2\sqrt{km}$.
- **Traps & conventions:** Do not confuse polar area moment $J = \pi d^4/32$ (shaft) with mass moment of inertia $I = \frac{1}{2}mR^2$ (disk). Convert $d$ from $\text{cm}$ or $\text{mm}$ to $\text{m}$ before raising to the 4th power.
- **Sanity check:** For recoil, check $\frac{1}{2}mv_0^2 = \frac{1}{2}kx_{\max}^2$ numerically in joules.

### Pattern 5: Shaft critical speed (simply supported pulley or rotor)
- **Spot it:** Steel shaft of diameter $d$ and modulus $E$, carrying load $W$ at distances $a$ and $b$ from two bearings; asks for lowest critical speed $N_c$ ($\text{rpm}$).
- **3-Minute Steps:**
  1. Compute rectangular area moment of inertia $I = \pi d^4 / 64$ (bending uses $I$, not $J$).
  2. Compute static deflection $\delta_{\text{st}} = \frac{W a^2 b^2}{3 E I L}$ with $L = a + b$ (or $\frac{WL^3}{48EI}$ if centered).
  3. Compute $N_c = \frac{30}{\pi}\sqrt{g/\delta_{\text{st}}} = \frac{187.7}{\sqrt{\delta_{\text{st}}\ [\text{in}]}} = \frac{945.8}{\sqrt{\delta_{\text{st}}\ [\text{mm}]}}$.
- **Traps & conventions:** Using $J = \pi d^4/32$ instead of $I = \pi d^4/64$ makes $\delta_{\text{st}}$ half as large and inflates $N_c$ by $\sqrt{2}$.
- **Sanity check:** Typical industrial steel shafts deflect $0.001$ to $0.05\ \text{in}$ which puts $N_c$ between $800$ and $6000\ \text{rpm}$.

### Pattern 6: Forced response, transmissibility, and isolator sizing
- **Spot it:** Given machine mass $m$, operating speed $N$ ($\text{rpm}$), and target isolation efficiency $\eta_{\text{iso}}$ (or force $F_0$, $k$, $c$); asks for mount stiffness $k$, amplitude $X$, or transmitted force $F_T$.
- **3-Minute Steps:**
  1. Convert $N$ to $\omega = 2\pi N / 60$ and find target $T_r = 1 - \eta_{\text{iso}}$.
  2. For undamped isolation ($r > \sqrt{2}$): $r = \sqrt{1 + 1/T_r}$, then $\omega_n = \omega/r$ and $k_{\text{total}} = m\omega_n^2$.
  3. Divide $k_{\text{total}}$ by the number of parallel mounts to get $k_{\text{mount}}$.
- **Traps & conventions:** Never confuse $85\%$ isolation ($T_r = 0.15$) with $85\%$ transmissibility ($T_r = 0.85$). Verify $r > \sqrt{2} \approx 1.414$; otherwise the mounts amplify vibration.
- **Sanity check:** Higher required isolation always requires a larger $r$, lower $f_n$, softer $k$, and larger static deflection $\delta_{\text{st}}$.

## Appendix A. Formula sheet

### Harmonic motion and equivalent elements

| Relation | Formula | Symbols and units |
|---|---|---|
| Simple harmonic motion (SHM) | $x = X\cos(\omega t - \phi)$, $\quad \ddot{x} = -\omega^2 x$ | $X$ ($\text{m}$), $\omega$ ($\text{rad/s}$), $\phi$ ($\text{rad}$) |
| Peak kinematics and force | $v_{\max} = \omega X$, $\quad a_{\max} = \omega^2 X$, $\quad F = m\omega^2 x$ | $F$ ($\text{N}$ or $\text{lbf}$), $x$ from equilibrium |
| Period and frequency | $\tau = \dfrac{1}{f} = \dfrac{2\pi}{\omega}$, $\quad \omega = 2\pi f = \dfrac{2\pi N}{60}$ | $\tau$ ($\text{s}$), $f$ ($\text{Hz}$), $N$ ($\text{rpm}$ or $\text{cpm}$) |
| Parallel and series springs | $k_{\text{par}} = \sum k_i$, $\quad \dfrac{1}{k_{\text{ser}}} = \sum \dfrac{1}{k_i}$ | $k$ ($\text{N/m}$ or $\text{lbf/in}$) |
| Effective spring mass | $m_{\text{eff}} = m + \dfrac{1}{3}m_s$ | $m_s$ = mass of coil spring ($\text{kg}$) |
| Beam and shaft stiffness | $k_{\text{cant}} = \dfrac{3EI}{L^3}$, $\quad k_{\text{SS,off}} = \dfrac{3EIL}{a^2 b^2}$, $\quad k_t = \dfrac{GJ}{L}$ | $I = \dfrac{\pi d^4}{64}$, $\quad J = \dfrac{\pi d^4}{32}$ |

### Free undamped and damped SDOF vibration

| Relation | Formula | Symbols and units |
|---|---|---|
| Undamped natural frequency | $\omega_n = \sqrt{\dfrac{k}{m}} = \sqrt{\dfrac{g}{\delta_{\text{st}}}}$, $\quad f_n = \dfrac{\omega_n}{2\pi}$, $\quad \tau_n = 2\pi\sqrt{\dfrac{m}{k}}$ | $g = 9.80665\ \text{m/s}^2 = 386.088\ \text{in/s}^2$ |
| Static-deflection shortcuts | $f_n \approx \dfrac{15.76}{\sqrt{\delta_{\text{st}}\ [\text{mm}]}}\ \text{Hz} \approx \dfrac{3.127}{\sqrt{\delta_{\text{st}}\ [\text{in}]}}\ \text{Hz}$ | Valid only for $\delta_{\text{st}}$ under full vibrating weight |
| Torsional free vibration | $\omega_n = \sqrt{\dfrac{k_t}{I}} = \sqrt{\dfrac{GJ}{IL}}$, $\quad \tau_n = 2\pi\sqrt{\dfrac{I}{k_t}}$ | Thin disk: $I = \dfrac{1}{2}mR^2$ ($\text{kg}\cdot\text{m}^2$) |
| Critical damping and damping ratio | $c_c = 2m\omega_n = 2\sqrt{km}$, $\quad \zeta = \dfrac{c}{c_c}$ | $\zeta < 1$ underdamped, $\zeta = 1$ critical, $\zeta > 1$ overdamped |
| Damped natural frequency | $\omega_d = \omega_n\sqrt{1 - \zeta^2}$, $\quad \tau_d = \dfrac{2\pi}{\omega_d}$ | Underdamped only ($0 < \zeta < 1$) |
| Logarithmic decrement | $\delta = \dfrac{1}{n}\ln\left(\dfrac{x_0}{x_n}\right) = \dfrac{2\pi\zeta}{\sqrt{1 - \zeta^2}}$, $\quad \zeta = \dfrac{\delta}{\sqrt{4\pi^2 + \delta^2}}$ | $n$ = number of full cycles between peaks |
| Coulomb dry-friction decay | $\Delta X_{\text{cycle}} = \dfrac{4\mu N}{k}$, $\quad \text{dead zone: } |x| \le \dfrac{\mu N}{k}$ | Frequency unchanged ($\omega = \omega_n$) |
| Recoil spring and return damper | $k = \dfrac{m v_0^2}{x_{\max}^2}$, $\quad c_c = 2\sqrt{km} = \dfrac{2mv_0}{x_{\max}}$ | Undamped recoil stroke, critically damped return |

### Forced vibration, critical speed, isolation, and instruments

| Relation | Formula | Symbols and units |
|---|---|---|
| Magnification factor and phase | $M(r) = \dfrac{X}{F_0/k} = \dfrac{1}{\sqrt{(1-r^2)^2 + (2\zeta r)^2}}$, $\quad \tan\phi = \dfrac{2\zeta r}{1-r^2}$ | $r = \omega/\omega_n$, at $r=1$: $M = Q = 1/(2\zeta)$, $\phi = 90^\circ$ |
| Half-power bandwidth and loss | $Q = \dfrac{1}{2\zeta} \approx \dfrac{\omega_n}{\omega_2 - \omega_1}$, $\quad \Delta W_d = \pi c\omega X^2$ | $c_{\text{eq}} = \dfrac{\Delta W}{\pi\omega X^2}$ |
| Rotating unbalance response | $\dfrac{MX}{m_0 e} = \dfrac{r^2}{\sqrt{(1-r^2)^2 + (2\zeta r)^2}}$ | $F_0 = m_0 e \omega^2$; as $r \to \infty$, $X \to m_0 e/M$ |
| Lowest shaft critical speed | $N_c = \dfrac{30}{\pi}\sqrt{\dfrac{g}{\delta_{\text{st}}}} = \dfrac{945.8}{\sqrt{\delta_{\text{st}}\ [\text{mm}]}} = \dfrac{187.7}{\sqrt{\delta_{\text{st}}\ [\text{in}]}}$ | Off-center pulley: $\delta_{\text{st}} = \dfrac{Wa^2 b^2}{3EIL}$ |
| Dunkerley's lower bound | $\dfrac{1}{\omega_1^2} \approx \sum \dfrac{1}{\omega_{ii}^2}$ | Lower bound on fundamental frequency $\omega_1$ |
| Force and base transmissibility | $T_r = \dfrac{F_T}{F_0} = \dfrac{X}{Y} = \sqrt{\dfrac{1 + (2\zeta r)^2}{(1-r^2)^2 + (2\zeta r)^2}}$ | Isolation requires $r > \sqrt{2}$; $\eta_{\text{iso}} = (1 - T_r)\times 100\%$ |
| Undamped isolation shortcut | $T_r = \dfrac{1}{r^2 - 1}$, $\quad r = \sqrt{1 + \dfrac{1}{T_r}}$ | Valid for $\zeta = 0$ and $r > \sqrt{2}$ |
| Seismic instrument response | $\dfrac{Z}{Y} = \dfrac{r^2}{\sqrt{(1-r^2)^2 + (2\zeta r)^2}}$ | Vibrometer: $r \gg 1$ ($Z \approx Y$); Accelerometer: $r \ll 1$ ($Z \approx a_{\max}/\omega_n^2$) |

## Appendix B. Board traps

1. **Using $g = 32.2\ \text{ft/s}^2$ with deflections in inches.** When $\delta_{\text{st}}$ or $k$ is in inches ($\text{in}$ or $\text{lb/in}$), you must use $g = 386.1\ \text{in/s}^2$ (from $32.174 \times 12$). Forgetting the factor of $12$ makes $\omega_n$ and $f_n$ too small by a factor of $\sqrt{12} = 3.464$.
2. **Plugging a partial-load deflection into $\omega_n = \sqrt{g/\delta_{\text{st}}}$.** If an added cargo $\Delta W$ causes deflection $\Delta\delta$, compute $k = \Delta W/\Delta\delta$ first, then use the **total** vibrating weight $W_{\text{total}}$ to get $\delta_{\text{st}} = W_{\text{total}}/k$.
3. **Swapping series and parallel spring formulas.** Springs follow capacitor rules: parallel adds directly ($k_1 + k_2$) and series adds reciprocals ($1/k_1 + 1/k_2$).
4. **Treating two opposite-side springs as series.** A block sitting between two springs fixed to opposite walls pushes one spring while pulling the other by the same $x$, so the two springs act in **parallel** ($k_{\text{eq}} = k_1 + k_2$).
5. **Confusing bending $I$ with torsional $J$ on a circular shaft.** Transverse bending and critical speed use $I = \pi d^4/64$; torsional vibration uses $J = \pi d^4/32 = 2I$.
6. **Mixing shaft polar area $J$ with disk mass inertia $I$.** In a torsional pendulum, $J$ ($\text{m}^4$) belongs to the shaft cross-section in $k_t = GJ/L$, while $I = \frac{1}{2}mR^2$ ($\text{kg}\cdot\text{m}^2$) belongs to the oscillating disk.
7. **Forgetting to convert $\text{rpm}$ (or $\text{osc/min}$) to $\text{rad/s}$.** Always multiply $\text{Hz}$ by $2\pi$ (or $\text{rpm}$ by $2\pi/60$) before squaring in $F = m\omega^2 x$ or $F_0 = m_0 e \omega^2$.
8. **Confusing amplitude $X$ with peak-to-peak travel $2X$.** Displacement amplitude is measured from the static equilibrium (mid-travel) position, not from bottom dead center to top dead center.
9. **Assuming stiffer mounts improve vibration isolation.** Stiffer mounts increase $\omega_n$, decrease $r = \omega/\omega_n$, and worsen transmissibility. Better isolation requires **softer** mounts ($r > \sqrt{2}$).
10. **Assuming heavier damping always lowers transmitted force.** Damping lowers the resonant peak ($r < \sqrt{2}$), but in the isolation region ($r > \sqrt{2}$) heavier damping **increases** $T_r$ and reduces isolation efficiency.
11. **Confusing $85\%$ isolation with $T_r = 0.85$.** Isolation efficiency is $\eta_{\text{iso}} = 1 - T_r$, so $85\%$ isolation means only $15\%$ is transmitted ($T_r = 0.15$).
12. **Mixing up accelerometer and vibrometer natural frequencies.** An accelerometer needs a **stiff** sensor ($\omega_n \gg \omega$, $r \ll 1$); a vibrometer needs a **soft** sensor ($\omega_n \ll \omega$, $r \gg 1$).

## Appendix C. Source index

### Rao, *Vibration of Continuous Systems* (2nd ed., Wiley, 2019)

| Section / Book pages | Topic | Where used in this pack |
|---|---|---|
| Sec. 1.1 to 1.2 (pp. 1 to 4) | Concept and importance of mechanical vibration | Section 1 intro |
| Sec. 1.5 to 1.6 (pp. 12 to 16) | Classification of vibrations, discrete vs. continuous systems | Section 1.1 |
| Sec. 1.9 (pp. 17 to 23) | Simple harmonic motion, rotating phasors, amplitude/period/frequency | Section 1.3, Worked Example 1 |
| Sec. 2.1.1 (pp. 33 to 37) | SDOF degrees of freedom, free undamped and viscously damped vibration | Sections 1.1, 3.1, 4.1 |
| Sec. 2.1.2 (pp. 36 to 41) | Harmonically forced SDOF vibration, magnification factor, phase angle, resonance | Section 5.1, Worked Example 7 |
| Sec. 2.1.3 & 2.2 (pp. 41 to 60) | General forcing (Duhamel) and MDOF modal analysis | Deferred to [[SDOF, MDOF, continuous & diagnostics]] |

### Supplementary standard textbook spine

| Source | Sections referenced | Where used in this pack |
|---|---|---|
| Rao, *Mechanical Vibrations* (6th ed., 2017) | Sec. 1.6 to 1.9, 2.2 to 2.8, 3.4 to 3.9, 9.6, 9.10, 10.5 | Sections 2, 3.2 to 3.3, 4.1 to 4.2, 5.2, 6, 7; Worked Examples 2 to 5, 8 to 10 |
| Thomson & Dahleh, *Theory of Vibration with Applications* (5th ed., 1998) | Sec. 1.1, 2.1, 2.6 to 2.7, 3.3 to 3.6 | Sections 1.2, 2, 4.2 to 4.3, 5.2, 6.1, 7; Worked Example 6 |
| Hibbeler, *Engineering Mechanics: Dynamics* (14th ed., 2016) | Sec. 22.1 to 22.3 | Sections 2.2, 3.1, 3.3, 6.2 |

### Figure inventory (`Images/`)

| File | Section | Description and data basis |
|---|---|---|
| `vib-01-shm-phasor-and-elements.webp` | Section 1 | SDOF mass-spring-damper FBD and normalized SHM displacement, velocity, and acceleration waveforms ($90^\circ$ leads) |
| `vib-02-spring-combinations-stiffness.webp` | Section 2 | Four-panel stiffness reference: parallel springs, series springs, cantilever and off-center simply supported beams, torsional circular shaft |
| `vib-03-static-deflection-and-torsional.webp` | Section 3 | Static-deflection natural frequency curve $f_n(\delta_{\text{st}})$ and partial-load vs. full-weight static deflection comparison |
| `vib-04-viscous-vs-coulomb-decay.webp` | Section 4 | Viscous exponential decay vs. Coulomb linear decay with dead zone, plus critically damped recoil return vs. underdamped and overdamped curves |
| `vib-05-magnification-phase-qfactor.webp` | Section 5 | Harmonic magnification factor $M(r)$ with three operating bands and half-power bandwidth $\Delta r$, plus phase lag $\phi(r)$ crossing $90^\circ$ at $r = 1$ |
| `vib-06-rotating-unbalance-whirling.webp` | Section 6 | Jeffcott rotor subcritical vs. supercritical self-centering geometry and dimensionless rotating-unbalance response $MX/(m_0 e)$ |
| `vib-07-transmissibility-isolation.webp` | Section 7 | Force/base-motion transmissibility $T_r(r)$ with $r = \sqrt{2}$ crossover and seismic instrument relative response $Z/Y$ bands |
