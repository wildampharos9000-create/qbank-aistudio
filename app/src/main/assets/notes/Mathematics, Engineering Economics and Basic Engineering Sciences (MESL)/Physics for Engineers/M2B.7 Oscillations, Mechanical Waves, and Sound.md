---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)"
subject: Physics for Engineers
semester: 1st Year - 2nd Semester
topic: "Units, dimensions & conversions"
subtopic:
  - "SI & English units"
  - "Conversions"
concepts:
  - "Simple harmonic motion"
  - "Mechanical waves"
  - "Standing waves"
  - "Acoustics"
  - "Doppler effect"
board-subject: MESL
status: unread
sources:
  - "Lesson 14 Physics Reviewer Deck (slides 7, 12, 21, 33, 102, 137)"
  - "ES Mechanical Engineering Review Conversion & Constants Tables (pp. 18-19, 22, 29-30)"
  - "University Physics / MESL Roadmap Section 11.6 (calculus-based oscillations, waves, and acoustics)"
tags:
  - oscillations
  - simple-harmonic-motion
  - mechanical-waves
  - standing-waves
  - acoustics
  - doppler-effect
---

# Oscillations, Mechanical Waves, and Sound

> [!abstract] Overview
> - **Simple harmonic motion (SHM):** Hooke's law restoring force, the linear differential equation $\ddot{x} + \omega^2 x = 0$, phase-shifted kinematics, series and parallel spring combinations, vertical spring equilibrium shift, and mechanical energy conservation.
> - **Pendulums, damping, and resonance:** small-angle simple pendulums, rigid-body physical pendulums, torsional oscillators, underdamped/critical/overdamped decay, quality factor $Q$, and steady-state forced resonance.
> - **Mechanical waves on strings:** transverse vs. longitudinal wave kinematics, the sinusoidal wave function and 1D wave equation, taut-string wave speed $v = \sqrt{T/\mu}$, and average transmitted power.
> - **Superposition and standing waves:** constructive and destructive interference, fixed-end vs. free-end phase reflection, standing-wave nodes and antinodes, and fixed-string harmonic modes.
> - **Sound, acoustics, and Doppler shifts:** pressure-displacement phase relation, speed of sound in fluids, solids, and ideal gases (SI and English $g_c$ forms), inverse-square intensity and decibel levels, open and stopped pipes, beats, Doppler frequency shifts, and Mach shock cones.

**Sources.** *Lesson 14 Physics Reviewer Deck*, slides 7, 12, 21, 33, 102, and 137 (cited as Lesson 14); *ES Mechanical Engineering Review Conversion & Constants Tables*, pp. 18–19, 22, and 29–30 (cited as ES Tables); and standard calculus-based university physics following Section 11.6 of the MESL curriculum (cited as MESL 11.6).

**How to read this pack.** Sections 1 and 2 develop single-degree-of-freedom oscillation mechanics from Hooke's law through damped and driven systems. Sections 3 and 4 extend oscillation to continuous media, traveling waves, boundary reflections, and standing-wave modes. Section 5 applies those wave laws to compressible acoustics, pipes, and moving sources. Worked examples appear directly beneath the relations they test, followed by self-checks and the 3-minute solving guide.

**Assumed background.** Unit systems and the gravitational conversion constant $g_c$ from [[M2B.1 Units, Dimensions, Conversions, and Measurement]]; Newton's Second Law from [[M2B.3 Newton's Laws of Motion and Particle Dynamics]]; elastic potential energy and energy conservation from [[M2B.4 Work, Energy, Power, and Linear Momentum]]; and rotational inertia, parallel-axis theorem, and Young's modulus from [[M2B.5 Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]].

---

## 1. Simple harmonic motion (SHM)

### 1.1 Restoring force and the SHM differential equation

Any mechanical system displaced slightly from a stable equilibrium position experiences a net force or torque pulling it back toward equilibrium. When that restoring force is strictly proportional to the negative displacement from equilibrium, the system executes **simple harmonic motion (SHM)** *(MESL 11.6)*.

> [!info] Simple harmonic motion (SHM)
> **Simple harmonic motion** is periodic oscillatory motion under a linear restoring force proportional to displacement and directed opposite to it.
>
> Formula: $F_x = -kx$, $\quad \dfrac{d^2x}{dt^2} + \omega^2 x = 0$, $\quad \omega = \sqrt{\dfrac{k}{m}}$
>
> Units: $x$ in $\text{m}$ ($\text{ft}$), $k$ in $\text{N/m}$ ($\text{lb}_f/\text{ft}$), $\omega$ in $\text{rad/s}$, $T$ in $\text{s}$, $f$ in $\text{Hz}\ (\text{s}^{-1})$
>
> Example: a $0.50\ \text{kg}$ block on a $200\ \text{N/m}$ spring oscillates at $\omega = \sqrt{200/0.50} = 20\ \text{rad/s}$ ($f = 3.18\ \text{Hz}$).
>
> *(MESL 11.6)*

Applying Newton's Second Law ($F_x = m\,d^2x/dt^2$) to a block of mass $m$ attached to a horizontal spring of stiffness $k$ yields the second-order linear differential equation:

$$m\frac{d^2x}{dt^2} = -kx \implies \frac{d^2x}{dt^2} + \left(\frac{k}{m}\right)x = 0$$

Defining the **angular frequency** $\omega = \sqrt{k/m}$ (in $\text{rad/s}$) gives $\ddot{x} + \omega^2 x = 0$. One complete cycle occurs when the phase $\omega t$ advances by $2\pi\ \text{rad}$, so the **period** $T$ and **frequency** $f$ depend solely on inertia $m$ and stiffness $k$, never on amplitude $A$:

$$T = \frac{1}{f} = \frac{2\pi}{\omega} = 2\pi\sqrt{\frac{m}{k}}, \qquad f = \frac{\omega}{2\pi} = \frac{1}{2\pi}\sqrt{\frac{k}{m}} \quad \text{(SI, slug)}$$

In the English Engineering system where mass $m$ is given in $\text{lb}_m$ and spring constant $k$ in $\text{lb}_f/\text{ft}$ (or $\text{lb}_f/\text{in}$ converted by $\times 12\ \text{in/ft}$), Newton's Second Law requires $F = ma/g_c$, with $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$ *(ES Tables p. 22)*:[^english-shm-gc]

$$\omega = \sqrt{\frac{k g_c}{m}}, \qquad T = 2\pi\sqrt{\frac{m}{k g_c}} \quad \text{(}m\text{ in lb}_m,\ k\text{ in lb}_f/\text{ft)}$$

> [!tip] Quick fact
> - Period $T$ in ideal SHM is **independent of amplitude** $A$: doubling the stretch doubles the peak restoring force and acceleration, so the mass returns in the same time *(MESL 11.6)*.
> - One hertz equals one cycle per second ($1\ \text{Hz} = 1\ \text{s}^{-1}$), and $\omega = 2\pi f$ converts cyclic frequency ($\text{Hz}$) to angular frequency ($\text{rad/s}$).

### 1.2 SHM kinematics and phase relationships

The general solution to $\ddot{x} + \omega^2 x = 0$ is a sinusoid parameterized by **amplitude** $A$ (maximum displacement from equilibrium, $A > 0$) and **phase constant** $\phi$ (determined by initial position $x_0$ and initial velocity $v_0$ at $t = 0$). Differentiating once gives velocity $v(t)$, and differentiating twice gives acceleration $a(t)$ *(MESL 11.6)*:

$$x(t) = A\cos(\omega t + \phi)$$

$$v(t) = \frac{dx}{dt} = -\omega A\sin(\omega t + \phi) = \omega A\cos\!\left(\omega t + \phi + \frac{\pi}{2}\right)$$

$$a(t) = \frac{dv}{dt} = -\omega^2 A\cos(\omega t + \phi) = -\omega^2 x(t) = \omega^2 A\cos(\omega t + \phi + \pi)$$

Three kinematic consequences follow directly from these equations:

1. **Phase leads:** velocity $v(t)$ leads displacement $x(t)$ by $\pi/2\ \text{rad}$ ($90^\circ$), and acceleration $a(t)$ leads displacement by $\pi\ \text{rad}$ ($180^\circ$).
2. **Peak values:** speed peaks at equilibrium ($x = 0$) with $v_{\max} = \omega A$, while acceleration peaks at the turning points ($x = \pm A$) with $a_{\max} = \omega^2 A$.
3. **Initial conditions:** setting $t = 0$ gives $x_0 = A\cos\phi$ and $v_0 = -\omega A\sin\phi$, from which amplitude and phase follow without guessing quadrants:

$$A = \sqrt{x_0^2 + \left(\frac{v_0}{\omega}\right)^2}, \qquad \tan\phi = -\frac{v_0}{\omega x_0}$$

Choose the quadrant of $\phi$ so that $\cos\phi$ has the sign of $x_0$ and $\sin\phi$ has the sign of $-v_0$.

### 1.3 Spring combinations and vertical spring-mass systems

When two or more linear springs support one mass $m$, their equivalent stiffness $k_{\text{eq}}$ depends on how force and displacement distribute across the elements:

- For **parallel springs**, both elements share the same displacement $x$ while their forces add ($F = -k_1 x - k_2 x$), giving $k_{\text{eq}} = k_1 + k_2 + \dots$ (a stiffer assembly with higher $\omega$).
- For **series springs**, both elements carry the same axial force $F$ while their deflections add ($x = x_1 + x_2 = F/k_1 + F/k_2$), giving $\dfrac{1}{k_{\text{eq}}} = \dfrac{1}{k_1} + \dfrac{1}{k_2} + \dots$, or $k_{\text{eq}} = \dfrac{k_1 k_2}{k_1 + k_2}$ for two springs (a softer assembly with lower $\omega$).

For a **vertical spring** hanging from a rigid ceiling with mass $m$ attached, gravity stretches the spring by a **static equilibrium deflection** $\delta_{\text{st}} = mg/k$ (SI) or $\delta_{\text{st}} = mg/(k g_c)$ (English). Measuring the dynamic coordinate $y'$ downward from this new static equilibrium ($y = \delta_{\text{st}} + y'$), the constant weight $mg$ cancels the static spring preload $k\delta_{\text{st}}$:

$$m\ddot{y}' = mg - k(\delta_{\text{st}} + y') = -ky'$$

Gravity shifts the equilibrium center downward by $\delta_{\text{st}}$, leaving the oscillation frequency $\omega$ and period $T$ unchanged from the horizontal case. Substituting $k/m = g/\delta_{\text{st}}$ yields a frequent board shortcut *(MESL 11.6)*:

$$\omega = \sqrt{\frac{k}{m}} = \sqrt{\frac{g}{\delta_{\text{st}}}}, \qquad T = 2\pi\sqrt{\frac{\delta_{\text{st}}}{g}}$$

![[phys1-7-01-shm-kinematics-energy.png|580]]
*SHM kinematics, energy exchange, and vertical spring equilibrium shift. Panel (a) shows $v(t)$ leading $x(t)$ by $\pi/2$ and $a(t)$ opposing $x(t)$ by $\pi$. Panel (b) plots $U = \frac{1}{2}kx^2$, $K = \frac{1}{2}mv^2$, and constant $E = \frac{1}{2}kA^2$. Panel (c) illustrates static deflection $\delta_{\text{st}} = mg/k$ on a vertical spring.*

### 1.4 Mechanical energy in SHM

An elastic spring stores **elastic potential energy** $U = \frac{1}{2}kx^2$ when stretched or compressed by $x$ from its free length *(Lesson 14, slides 7, 102)*. Without friction or damping, total mechanical energy $E = K + U$ stays constant throughout the cycle *(MESL 11.6)*:

$$E = \frac{1}{2}mv^2 + \frac{1}{2}kx^2 = \frac{1}{2}kA^2 = \frac{1}{2}mv_{\max}^2$$

Solving this energy balance for speed at any displacement $x$ removes time $t$ from the calculation:

$$v = \pm\omega\sqrt{A^2 - x^2}$$

At $x = \pm A/\sqrt{2} \approx \pm 0.707 A$, kinetic and potential energy split equally ($K = U = \frac{1}{2}E$). Because $\langle \cos^2\theta \rangle = \langle \sin^2\theta \rangle = \frac{1}{2}$ over one complete period, the time-averaged potential energy and time-averaged kinetic energy each equal half the total mechanical energy: $\langle K \rangle = \langle U \rangle = \frac{1}{4}kA^2 = \frac{1}{2}E$.

> [!example] Worked Example 1. SHM equation of motion from initial conditions
> A $0.50\ \text{kg}$ block on a frictionless horizontal air track is attached to a spring of stiffness $k = 200\ \text{N/m}$. At $t = 0$, the block is released at $x_0 = +4.0\ \text{cm}$ with an initial velocity $v_0 = +0.60\ \text{m/s}$. Determine (a) the angular frequency $\omega$, period $T$, and frequency $f$; (b) the amplitude $A$ and phase constant $\phi$; (c) the maximum speed $v_{\max}$ and maximum acceleration $a_{\max}$; and (d) the total mechanical energy $E$.
>
> **Basis.** Ideal horizontal SHM ($x(t) = A\cos(\omega t + \phi)$); zero friction.
>
> **Step 1: Angular frequency, period, and cyclic frequency**
> $$\omega = \sqrt{\frac{k}{m}} = \sqrt{\frac{200\ \text{N/m}}{0.50\ \text{kg}}} = \sqrt{400\ \text{s}^{-2}} = 20.0\ \text{rad/s}$$
> $$T = \frac{2\pi}{\omega} = \frac{2\pi}{20.0\ \text{rad/s}} = 0.3142\ \text{s}, \qquad f = \frac{1}{T} = 3.183\ \text{Hz}$$
>
> **Step 2: Amplitude and phase angle from initial state**
> $$x_0 = 0.040\ \text{m}, \qquad \frac{v_0}{\omega} = \frac{0.60\ \text{m/s}}{20.0\ \text{rad/s}} = 0.030\ \text{m}$$
> $$A = \sqrt{x_0^2 + \left(\frac{v_0}{\omega}\right)^2} = \sqrt{(0.040\ \text{m})^2 + (0.030\ \text{m})^2} = 0.0500\ \text{m} = 5.00\ \text{cm}$$
> $$\cos\phi = \frac{x_0}{A} = +0.80 > 0, \qquad \sin\phi = -\frac{v_0}{\omega A} = -0.60 < 0$$
> $$\phi = \operatorname{atan2}(-0.030,\ 0.040) = -0.6435\ \text{rad}\ (-36.87^\circ)$$
>
> **Step 3: Peak kinematics and total mechanical energy**
> $$v_{\max} = \omega A = (20.0\ \text{rad/s})(0.0500\ \text{m}) = 1.000\ \text{m/s}$$
> $$a_{\max} = \omega^2 A = (20.0\ \text{rad/s})^2(0.0500\ \text{m}) = 20.0\ \text{m/s}^2$$
> $$E = \frac{1}{2}kA^2 = \frac{1}{2}(200\ \text{N/m})(0.0500\ \text{m})^2 = 0.250\ \text{J}$$
>
> > [!success] Answer
> > (a) $\omega = 20.0\ \text{rad/s}$, $T = 0.3142\ \text{s}$, $f = 3.183\ \text{Hz}$. (b) $A = 5.00\ \text{cm}$, $\phi = -0.6435\ \text{rad}$ ($-36.87^\circ$), so $x(t) = (5.00\ \text{cm})\cos(20.0t - 0.6435)$. (c) $v_{\max} = 1.000\ \text{m/s}$, $a_{\max} = 20.0\ \text{m/s}^2$. (d) $E = 0.250\ \text{J}$.

> [!example] Worked Example 2. Vertical series springs in English units ($g_c$)
> Two springs with stiffnesses $k_1 = 12.0\ \text{lb}_f/\text{in}$ and $k_2 = 24.0\ \text{lb}_f/\text{in}$ are connected in series and suspended vertically from a rigid beam. A $16.0\ \text{lb}_m$ block hangs from the lower spring at standard gravity ($g = 32.174\ \text{ft/s}^2$). If the block is pulled $1.50\ \text{in}$ below its static equilibrium position and released from rest, find (a) the equivalent stiffness $k_{\text{eq}}$ in $\text{lb}_f/\text{ft}$, (b) the static deflection $\delta_{\text{st}}$, (c) the natural frequency $f$ and period $T$, and (d) the maximum speed $v_{\max}$.
>
> **Basis.** Linear springs in series; English Engineering system with $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$ *(ES Tables p. 22)*.
>
> **Step 1: Equivalent spring stiffness**
> $$k_{\text{eq}} = \frac{k_1 k_2}{k_1 + k_2} = \frac{(12.0\ \text{lb}_f/\text{in})(24.0\ \text{lb}_f/\text{in})}{12.0 + 24.0\ \text{lb}_f/\text{in}} = 8.00\ \text{lb}_f/\text{in} = \left(8.00\ \frac{\text{lb}_f}{\text{in}}\right)\left(12\ \frac{\text{in}}{\text{ft}}\right) = 96.0\ \text{lb}_f/\text{ft}$$
>
> **Step 2: Weight and static equilibrium deflection**
> $$W = \frac{mg}{g_c} = \frac{(16.0\ \text{lb}_m)(32.174\ \text{ft/s}^2)}{32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)} = 16.0\ \text{lb}_f$$
> $$\delta_{\text{st}} = \frac{W}{k_{\text{eq}}} = \frac{16.0\ \text{lb}_f}{8.00\ \text{lb}_f/\text{in}} = 2.00\ \text{in} = 0.1667\ \text{ft}$$
>
> **Step 3: Angular frequency, frequency, and period**
> $$\omega = \sqrt{\frac{k_{\text{eq}} g_c}{m}} = \sqrt{\frac{(96.0\ \text{lb}_f/\text{ft})\left(32.174\ \frac{\text{lb}_m\cdot\text{ft}}{\text{lb}_f\cdot\text{s}^2}\right)}{16.0\ \text{lb}_m}} = \sqrt{193.044\ \text{s}^{-2}} = 13.894\ \text{rad/s}$$
> $$\text{Check via }\delta_{\text{st}}: \quad \omega = \sqrt{\frac{g}{\delta_{\text{st}}}} = \sqrt{\frac{32.174\ \text{ft/s}^2}{0.16667\ \text{ft}}} = 13.894\ \text{rad/s}$$
> $$f = \frac{\omega}{2\pi} = \frac{13.894}{2\pi} = 2.211\ \text{Hz}, \qquad T = \frac{1}{f} = 0.4522\ \text{s}$$
>
> **Step 4: Maximum speed at static equilibrium**
> $$A = 1.50\ \text{in} = \frac{1.50}{12}\ \text{ft} = 0.1250\ \text{ft}$$
> $$v_{\max} = \omega A = (13.894\ \text{rad/s})(0.1250\ \text{ft}) = 1.737\ \text{ft/s}$$
>
> > [!success] Answer
> > (a) $k_{\text{eq}} = 96.0\ \text{lb}_f/\text{ft}$ ($8.00\ \text{lb}_f/\text{in}$). (b) $\delta_{\text{st}} = 2.00\ \text{in}$ ($0.1667\ \text{ft}$). (c) $f = 2.21\ \text{Hz}$, $T = 0.452\ \text{s}$. (d) $v_{\max} = 1.737\ \text{ft/s}$.

---

## 2. Pendulums, damped oscillations, and resonance

### 2.1 Simple pendulum

A **simple pendulum** models a point mass $m$ suspended from a massless, inextensible cord of length $L$. At angle $\theta$ from the vertical, the tangential restoring torque about the pivot is $\tau = -mgL\sin\theta$, and the rotational inertia is $I = mL^2$ *(MESL 11.6)*:

$$I\frac{d^2\theta}{dt^2} = -mgL\sin\theta \implies \frac{d^2\theta}{dt^2} + \frac{g}{L}\sin\theta = 0$$

For small oscillations ($\theta \lesssim 0.25\ \text{rad} \approx 15^\circ$), $\sin\theta \approx \theta$ (in radians) reduces the motion to angular SHM with $\ddot{\theta} + (g/L)\theta = 0$:

$$\omega = \sqrt{\frac{g}{L}}, \qquad T = 2\pi\sqrt{\frac{L}{g}}, \qquad f = \frac{1}{2\pi}\sqrt{\frac{g}{L}}$$

Notice that **mass $m$ cancels out completely**: a heavy bob and a light bob on equal-length cords swing with the same period in vacuum. At larger amplitudes $\theta_0$, the exact period increases slightly because $\sin\theta < \theta$; the first-order correction is $T \approx T_0\!\left(1 + \frac{1}{16}\theta_0^2\right)$ ($\theta_0$ in radians).

### 2.2 Physical pendulum and torsional pendulum

> [!info] Physical pendulum
> A **physical pendulum** is any rigid body oscillating under gravity about a fixed horizontal axis $O$ that does not pass through its center of mass $\text{CM}$.
>
> Formula: $T = 2\pi\sqrt{\dfrac{I}{mgd}}$, $\quad L_{\text{eq}} = \dfrac{I}{md}$
>
> Units: $I$ (about pivot $O$) in $\text{kg}\cdot\text{m}^2$, $m$ in $\text{kg}$, $d$ (pivot-to-CM distance) in $\text{m}$, $T$ in $\text{s}$
>
> Example: a uniform rod of length $1.20\ \text{m}$ pivoted $0.40\ \text{m}$ from its center has $L_{\text{eq}} = 0.700\ \text{m}$ and $T = 1.678\ \text{s}$.
>
> *(MESL 11.6)*

When a rigid body of mass $m$ and rotational inertia $I$ about pivot $O$ is displaced by a small angle $\theta$, its weight $mg$ acting through the center of mass (a distance $d$ from $O$) creates a restoring torque $\tau = -mgd\sin\theta \approx -mgd\theta$. By the parallel-axis theorem from [[M2B.5 Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]], $I = I_{\text{cm}} + md^2$. Comparing the equation of motion $\ddot{\theta} + (mgd/I)\theta = 0$ with SHM gives:

$$\omega = \sqrt{\frac{mgd}{I}}, \qquad T = 2\pi\sqrt{\frac{I}{mgd}} = 2\pi\sqrt{\frac{I_{\text{cm}} + md^2}{mgd}}$$

The quantity $L_{\text{eq}} = I/(md)$ is the **equivalent simple-pendulum length** (also the distance from $O$ to the **center of percussion**). Differentiating $T$ with respect to $d$ shows that the period reaches its minimum when $d = k_{\text{cm}} = \sqrt{I_{\text{cm}}/m}$ (the radius of gyration about $\text{CM}$).

A **torsional pendulum** consists of a rigid body of moment of inertia $I$ suspended by a wire or shaft with **torsional spring constant** $\kappa$ ($\text{N}\cdot\text{m/rad}$), where $\tau = -\kappa\theta$ without needing any small-angle approximation (as long as the shaft stays elastic):

$$\omega = \sqrt{\frac{\kappa}{I}}, \qquad T = 2\pi\sqrt{\frac{I}{\kappa}}$$

> [!tip] Quick fact
> - Simple pendulum period scales as $\sqrt{L/g}$ and is independent of bob mass $m$ *(MESL 11.6)*.
> - Moving a simple pendulum to the Moon ($g_{\text{moon}} \approx g/6$) increases its period by $\sqrt{6} \approx 2.45$, whereas a horizontal spring-mass oscillator ($T = 2\pi\sqrt{m/k}$) keeps the exact same period.

### 2.3 Damped oscillations

Real mechanical oscillators lose energy through viscous fluid drag or internal hysteresis. Modeling linear viscous damping as $F_d = -b\dot{x}$ (with damping coefficient $b$ in $\text{N}\cdot\text{s/m}$) gives the homogeneous damped equation of motion *(MESL 11.6)*:

$$m\frac{d^2x}{dt^2} + b\frac{dx}{dt} + kx = 0$$

Defining the undamped natural frequency $\omega_0 = \sqrt{k/m}$, the **critical damping coefficient** $b_c = 2\sqrt{mk} = 2m\omega_0$, and the dimensionless **damping ratio** $\zeta = b/b_c = b/(2m\omega_0)$ classifies every free response into three regimes:

| Regime | Condition | Displacement response | Physical behavior |
|---|---|---|---|
| **Underdamped** | $b < 2\sqrt{mk}$ ($\zeta < 1$) | $x(t) = A e^{-(b/2m)t}\cos(\omega' t + \phi)$ | Oscillates with decaying envelope; $\omega' = \sqrt{\omega_0^2 - \left(\frac{b}{2m}\right)^2}$ |
| **Critically damped** | $b = 2\sqrt{mk}$ ($\zeta = 1$) | $x(t) = (C_1 + C_2 t)e^{-\omega_0 t}$ | Fastest non-oscillatory return to equilibrium |
| **Overdamped** | $b > 2\sqrt{mk}$ ($\zeta > 1$) | $x(t) = C_1 e^{r_1 t} + C_2 e^{r_2 t}$ ($r_{1,2} < 0$) | Sluggish exponential return without crossing equilibrium |

For lightly damped oscillators ($\zeta \ll 1$), total energy decays twice as fast as amplitude because $E \propto A(t)^2$: $E(t) = E_0 e^{-(b/m)t}$. Two standard board metrics quantify light damping:

- The **logarithmic decrement ($\delta$)** equals the natural log of two successive peaks one period $T'$ apart: $\delta = \ln\!\left(\dfrac{x_n}{x_{n+1}}\right) = \dfrac{b T'}{2m} \approx 2\pi\zeta$.
- The **quality factor ($Q$)** equals $2\pi$ times the ratio of stored energy to energy dissipated per cycle, simplifying for light damping to:

$$Q = \frac{\omega_0 m}{b} = \frac{1}{2\zeta} = \frac{2\pi E}{\Delta E_{\text{cycle}}}$$

![[phys1-7-02-pendulums-damping-resonance.png|580]]
*Pendulums, viscous damping regimes, and forced resonance. Panel (a) contrasts simple ($L$) and physical ($I, d$) pendulums. Panel (b) compares underdamped, critically damped, and overdamped free decay. Panel (c) plots steady-state magnification $A/(F_0/k)$ vs. frequency ratio $\omega_d/\omega_0$.*

### 2.4 Forced oscillations and resonance

Applying a harmonic external driving force $F(t) = F_0\cos(\omega_d t)$ to a damped oscillator yields $m\ddot{x} + b\dot{x} + kx = F_0\cos(\omega_d t)$. After transient decay, the system vibrates at the **driving frequency** $\omega_d$ with steady-state amplitude $A(\omega_d)$ *(MESL 11.6)*:

$$A(\omega_d) = \frac{F_0 / m}{\sqrt{(\omega_0^2 - \omega_d^2)^2 + \left(\dfrac{b\omega_d}{m}\right)^2}} = \frac{F_0 / k}{\sqrt{\left[1 - (\omega_d/\omega_0)^2\right]^2 + \left[2\zeta(\omega_d/\omega_0)\right]^2}}$$

**Resonance** occurs when $\omega_d$ approaches the natural frequency $\omega_0$. At $\omega_d = \omega_0$, the inertial and spring terms cancel ($\omega_0^2 - \omega_d^2 = 0$), leaving only damping to limit amplitude: $A_{\text{res}} = \frac{F_0}{b\omega_0} = Q\left(\frac{F_0}{k}\right)$. High-$Q$ (low-damping) structures develop sharp, tall resonance peaks, whereas heavy damping suppresses the peak and shifts the amplitude maximum slightly below $\omega_0$ to $\omega_{\text{peak}} = \omega_0\sqrt{1 - 2\zeta^2}$ (for $\zeta < 1/\sqrt{2}$).

> [!example] Worked Example 3. Physical pendulum vs. simple pendulum
> A uniform slender rod of mass $m = 3.0\ \text{kg}$ and length $L = 1.20\ \text{m}$ is pivoted about a horizontal pin located $d = 0.40\ \text{m}$ from its center of mass. Using $g = 9.81\ \text{m/s}^2$, find (a) its rotational inertia $I$ about the pivot, (b) the equivalent simple-pendulum length $L_{\text{eq}}$ and small-angle period $T$, and (c) the pivot distance $d_{\min}$ from the CM that minimizes the period.
>
> **Basis.** Uniform rod $I_{\text{cm}} = \frac{1}{12}mL^2$; parallel-axis theorem $I = I_{\text{cm}} + md^2$; small-angle linearization.
>
> **Step 1: Moment of inertia about the pivot**
> $$I_{\text{cm}} = \frac{1}{12}mL^2 = \frac{1}{12}(3.0\ \text{kg})(1.20\ \text{m})^2 = 0.360\ \text{kg}\cdot\text{m}^2$$
> $$I = I_{\text{cm}} + md^2 = 0.360 + (3.0\ \text{kg})(0.40\ \text{m})^2 = 0.360 + 0.480 = 0.840\ \text{kg}\cdot\text{m}^2$$
>
> **Step 2: Equivalent length and period**
> $$L_{\text{eq}} = \frac{I}{md} = \frac{0.840\ \text{kg}\cdot\text{m}^2}{(3.0\ \text{kg})(0.40\ \text{m})} = 0.700\ \text{m}$$
> $$T = 2\pi\sqrt{\frac{L_{\text{eq}}}{g}} = 2\pi\sqrt{\frac{0.700\ \text{m}}{9.81\ \text{m/s}^2}} = 2\pi(0.2671\ \text{s}) = 1.678\ \text{s}$$
>
> **Step 3: Minimum-period pivot offset**
> $$d_{\min} = \sqrt{\frac{I_{\text{cm}}}{m}} = \frac{L}{\sqrt{12}} = \frac{1.20\ \text{m}}{\sqrt{12}} = 0.3464\ \text{m}$$
> $$T_{\min} = 2\pi\sqrt{\frac{2 d_{\min}}{g}} = 2\pi\sqrt{\frac{2(0.3464\ \text{m})}{9.81\ \text{m/s}^2}} = 1.670\ \text{s}$$
>
> > [!success] Answer
> > (a) $I = 0.840\ \text{kg}\cdot\text{m}^2$. (b) $L_{\text{eq}} = 0.700\ \text{m}$, $T = 1.678\ \text{s}$. (c) $d_{\min} = 0.346\ \text{m}$ gives $T_{\min} = 1.670\ \text{s}$.

> [!example] Worked Example 4. Damped oscillator decay and quality factor
> A $2.00\ \text{kg}$ machine mount is modeled by a spring of stiffness $k = 800\ \text{N/m}$ and a viscous dashpot with $b = 4.00\ \text{N}\cdot\text{s/m}$. Find (a) the undamped angular frequency $\omega_0$ and damped angular frequency $\omega'$, (b) the damping ratio $\zeta$ and quality factor $Q$, and (c) the time and number of cycles required for the oscillation amplitude to decay to $10\%$ of its initial value.
>
> **Basis.** Linear viscous damping $x(t) = A_0 e^{-(b/2m)t}\cos(\omega' t + \phi)$.
>
> **Step 1: Natural and damped angular frequencies**
> $$\omega_0 = \sqrt{\frac{k}{m}} = \sqrt{\frac{800\ \text{N/m}}{2.00\ \text{kg}}} = 20.00\ \text{rad/s}$$
> $$\gamma = \frac{b}{2m} = \frac{4.00\ \text{N}\cdot\text{s/m}}{2(2.00\ \text{kg})} = 1.000\ \text{s}^{-1}$$
> $$\omega' = \sqrt{\omega_0^2 - \gamma^2} = \sqrt{20.00^2 - 1.000^2} = \sqrt{399.0} = 19.975\ \text{rad/s}$$
>
> **Step 2: Damping ratio and quality factor**
> $$b_c = 2\sqrt{mk} = 2\sqrt{(2.00\ \text{kg})(800\ \text{N/m})} = 80.0\ \text{N}\cdot\text{s/m}$$
> $$\zeta = \frac{b}{b_c} = \frac{4.00}{80.0} = 0.0500, \qquad Q = \frac{1}{2\zeta} = \frac{1}{2(0.0500)} = 10.00$$
>
> **Step 3: Time and cycles to $10\%$ amplitude**
> $$e^{-\gamma t} = 0.10 \implies t = \frac{\ln(10)}{\gamma} = \frac{2.3026}{1.000\ \text{s}^{-1}} = 2.303\ \text{s}$$
> $$N = \frac{\omega' t}{2\pi} = \frac{(19.975\ \text{rad/s})(2.3026\ \text{s})}{2\pi} = 7.32\ \text{cycles}$$
>
> > [!success] Answer
> > (a) $\omega_0 = 20.00\ \text{rad/s}$, $\omega' = 19.975\ \text{rad/s}$. (b) $\zeta = 0.0500$, $Q = 10.00$. (c) $t = 2.30\ \text{s}$ ($7.32$ oscillations).

---

## 3. Mechanical waves on strings and energy transport

### 3.1 Transverse vs. longitudinal waves and basic wave relations

A **mechanical wave** is a traveling disturbance that transports energy and momentum through a deformable medium without net transport of matter *(MESL 11.6)*. Every mechanical wave falls into one of two kinematic classes based on particle oscillation direction relative to propagation velocity $\mathbf{v}$:

- In a **transverse wave**, medium particles oscillate **perpendicular** to the propagation direction $\mathbf{v}$ (e.g., waves on a taut string, shear waves in solids).
- In a **longitudinal wave**, medium particles oscillate **parallel** (forward and backward) to $\mathbf{v}$ as alternating compressions and rarefactions (e.g., sound in gases and liquids; axial waves in rods).

> [!info] Wavelength ($\lambda$), wave number ($k$), and wave speed ($v$)
> **Wavelength** is the spatial distance between two adjacent in-phase points (crest to crest), and **wave number** $k$ is the spatial angular frequency in radians per meter.
>
> Formula: $k = \dfrac{2\pi}{\lambda}$, $\quad v = \lambda f = \dfrac{\lambda}{T} = \dfrac{\omega}{k}$
>
> Units: $\lambda$ in $\text{m}$ ($\text{ft}$), $k$ in $\text{rad/m}$, $f$ in $\text{Hz}$, $v$ in $\text{m/s}$ ($\text{ft/s}$)
>
> Example: a wave with $k = 12.0\ \text{rad/m}$ and $\omega = 480\ \text{rad/s}$ has $\lambda = 0.524\ \text{m}$, $f = 76.4\ \text{Hz}$, and $v = 40.0\ \text{m/s}$.
>
> *(MESL 11.6)*

When any periodic wave crosses a boundary from one medium to another (such as a light string joined to a heavy string, or sound entering water from air), the **frequency $f$ stays constant** because the boundary oscillates in lockstep with the incoming wave. Both **wave speed $v$ and wavelength $\lambda = v/f$ change proportionally** in the new medium *(MESL 11.6)*.

> [!tip] Quick fact
> - **Wave speed $v$ depends only on the properties of the medium** (tension and linear density for a string; modulus and density for bulk media), never on amplitude or frequency (in a non-dispersive medium).
> - Across a medium boundary, **frequency $f$ stays invariant** while $v$ and $\lambda$ change together ($v_1/\lambda_1 = v_2/\lambda_2$) *(MESL 11.6)*.

### 3.2 Sinusoidal wave function and the 1D wave equation

To shift a spatial waveform $f(x)$ forward in the $+x$ direction at speed $v$, replace $x$ with $(x - vt)$; to shift it in the $-x$ direction, replace $x$ with $(x + vt)$. For a harmonic wave with $k = 2\pi/\lambda$ and $\omega = vk$, the **sinusoidal traveling wave function** is *(MESL 11.6)*:

$$y(x,t) = A\cos(kx \mp \omega t + \phi) \quad \text{or} \quad A\sin(kx \mp \omega t + \phi)$$

Use the **minus sign** ($kx - \omega t$) for propagation in the **$+x$ direction**, because increasing $t$ requires increasing $x$ to hold constant phase. Use the **plus sign** ($kx + \omega t$) for propagation in the **$-x$ direction**.

Do not confuse **wave propagation speed** $v = \omega/k$ (constant horizontal motion of the crest) with **transverse particle velocity** $v_y(x,t)$ and **transverse particle acceleration** $a_y(x,t)$ at a fixed coordinate $x$. Holding $x$ constant and taking partial derivatives with respect to $t$ gives:

$$v_y(x,t) = \frac{\partial y}{\partial t} = \pm \omega A\sin(kx \mp \omega t + \phi), \qquad |v_{y,\max}| = \omega A$$

$$a_y(x,t) = \frac{\partial^2 y}{\partial t^2} = -\omega^2 A\cos(kx \mp \omega t + \phi) = -\omega^2 y, \qquad |a_{y,\max}| = \omega^2 A$$

Differentiating twice with respect to $x$ yields $\partial^2 y / \partial x^2 = -k^2 y$. Eliminating $y$ between the two second partial derivatives produces the **one-dimensional linear wave equation**:

$$\frac{\partial^2 y}{\partial t^2} = \left(\frac{\omega}{k}\right)^2 \frac{\partial^2 y}{\partial x^2} = v^2 \frac{\partial^2 y}{\partial x^2}$$

![[phys1-7-03-traveling-wave-string.png|580]]
*Traveling wave kinematics and string element dynamics. Panel (a) distinguishes constant wave speed $v$ (horizontal phase shift $v\Delta t$) from transverse particle velocity $v_y = \partial y/\partial t$. Panel (b) shows the radial tension components $F_{\text{net}} \approx 2T\theta$ driving a curved string element of mass $dm = \mu\,ds$.*

### 3.3 Transverse wave speed on a taut string

Consider a small curved element of a stretched string of length $ds = 2R\theta$ near a crest under uniform tension $T$ (Figure 3b). If the string has **linear mass density** $\mu = m/L = \rho A_{\text{cs}}$ ($\text{kg/m}$ or $\text{slug/ft}$), the element's mass is $dm = \mu\,ds = 2\mu R\theta$. In a reference frame moving with the pulse at speed $v$, the string flows along the arc of radius $R$ with centripetal acceleration $v^2/R$ driven by the inward net tension component $F_{\text{net}} = 2T\sin\theta \approx 2T\theta$:

$$2T\theta = (2\mu R\theta)\frac{v^2}{R} \implies v = \sqrt{\frac{T}{\mu}} \quad \text{(SI, or }T\text{ in lb}_f,\ \mu\text{ in slug/ft)}$$

When linear density is stated in $\text{lb}_m/\text{ft}$, insert $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$: $v = \sqrt{T g_c / \mu_{\text{lbm/ft}}}$.

### 3.4 Energy and average power of a string wave

Each string element $dx$ of mass $dm = \mu\,dx$ oscillates transversely like a tiny harmonic oscillator of energy $dE = \frac{1}{2}(dm)\omega^2 A^2 = \frac{1}{2}\mu\omega^2 A^2\,dx$ (strictly, kinetic and elastic potential energy in a traveling wave are equal and in phase, peaking together at $y = 0$ where slope $\partial y/\partial x$ and speed $v_y$ both peak). Because this energy advances at speed $v = dx/dt$, the **average power** transmitted along the string is *(MESL 11.6)*:

$$P_{\text{avg}} = \frac{dE}{dt} = \frac{1}{2}\mu\omega^2 A^2 v = 2\pi^2 \mu f^2 A^2 v = \frac{1}{2}\sqrt{\mu T}\,\omega^2 A^2$$

Average wave power scales with the **square of amplitude** ($A^2$) and the **square of frequency** ($\omega^2$ or $f^2$). Doubling frequency at fixed amplitude quadruples the power required from the source.

> [!example] Worked Example 5. Traveling sinusoidal wave on a stretched wire
> A transverse wave on a taut wire of linear mass density $\mu = 8.00\ \text{g/m}$ is described by $y(x,t) = (0.0150\ \text{m})\cos(12.0x - 480t)$, where $x$ is in meters and $t$ is in seconds. Find (a) the propagation direction, amplitude $A$, wavelength $\lambda$, frequency $f$, and wave speed $v$; (b) the wire tension $T$; (c) the maximum transverse particle speed $v_{y,\max}$ and acceleration $a_{y,\max}$; and (d) the average power $P_{\text{avg}}$ transmitted along the wire.
>
> **Basis.** Standard traveling wave $y(x,t) = A\cos(kx - \omega t)$ in SI units; $\mu = 8.00 \times 10^{-3}\ \text{kg/m}$.
>
> **Step 1: Wave parameters from phase argument**
> $$\text{Form } (kx - \omega t) \implies \text{propagation in } +x\text{ direction}$$
> $$A = 0.0150\ \text{m}\ (15.0\ \text{mm}), \qquad k = 12.0\ \text{rad/m}, \qquad \omega = 480\ \text{rad/s}$$
> $$\lambda = \frac{2\pi}{k} = \frac{2\pi}{12.0\ \text{rad/m}} = 0.5236\ \text{m}, \qquad f = \frac{\omega}{2\pi} = \frac{480\ \text{rad/s}}{2\pi} = 76.39\ \text{Hz}$$
> $$v = \frac{\omega}{k} = \frac{480\ \text{rad/s}}{12.0\ \text{rad/m}} = 40.00\ \text{m/s}$$
>
> **Step 2: String tension from wave speed**
> $$T = \mu v^2 = (0.00800\ \text{kg/m})(40.00\ \text{m/s})^2 = 12.80\ \text{N}$$
>
> **Step 3: Maximum transverse particle speed and acceleration**
> $$v_{y,\max} = \omega A = (480\ \text{rad/s})(0.0150\ \text{m}) = 7.20\ \text{m/s}$$
> $$a_{y,\max} = \omega^2 A = (480\ \text{rad/s})^2(0.0150\ \text{m}) = 3456\ \text{m/s}^2$$
>
> **Step 4: Average transmitted power**
> $$P_{\text{avg}} = \frac{1}{2}\mu\omega^2 A^2 v = \frac{1}{2}(0.00800\ \text{kg/m})(480\ \text{rad/s})^2(0.0150\ \text{m})^2(40.00\ \text{m/s}) = 8.294\ \text{W}$$
>
> > [!success] Answer
> > (a) $+x$ direction; $A = 15.0\ \text{mm}$, $\lambda = 0.524\ \text{m}$, $f = 76.4\ \text{Hz}$, $v = 40.0\ \text{m/s}$. (b) $T = 12.8\ \text{N}$. (c) $v_{y,\max} = 7.20\ \text{m/s}$, $a_{y,\max} = 3456\ \text{m/s}^2$. (d) $P_{\text{avg}} = 8.29\ \text{W}$.

---

## 4. Superposition, boundary reflection, and standing waves

### 4.1 Principle of superposition and two-source interference

Because the linear wave equation is homogeneous and linear, the **principle of superposition** states that when two or more waves occupy the same region simultaneously, the resultant displacement is the algebraic sum of the individual displacements: $y(x,t) = y_1(x,t) + y_2(x,t)$ *(MESL 11.6)*. After crossing, each wave continues unchanged.

For two coherent sinusoidal waves of equal amplitude $A$, wavelength $\lambda$, and frequency $f$ arriving at a point with path-length difference $\Delta r = |r_2 - r_1|$, the phase difference is $\Delta\phi = \dfrac{2\pi}{\lambda}\Delta r$, and the resultant amplitude is $A_{\text{res}} = 2A\left|\cos(\Delta\phi/2)\right|$:

- **Constructive interference ($A_{\text{res}} = 2A$):** $\Delta\phi = 2m\pi$, or path difference $\Delta r = m\lambda$ ($m = 0, 1, 2, \dots$).
- **Destructive interference ($A_{\text{res}} = 0$):** $\Delta\phi = (2m + 1)\pi$, or path difference $\Delta r = \left(m + \frac{1}{2}\right)\lambda$ ($m = 0, 1, 2, \dots$).

### 4.2 Reflection and transmission at boundaries

When a wave hits a boundary or junction where wave speed changes, part of its energy reflects and part transmits. The phase shift of the reflected wave depends on boundary stiffness *(MESL 11.6)*:

- At a **fixed end** (or boundary into a heavier, slower medium, $\mu_2 > \mu_1$), the boundary exerts an opposite reaction force that inverts the reflected wave by **$\pi\ \text{rad}$ ($180^\circ$)**.
- At a **free end** (or boundary into a lighter, faster medium, $\mu_2 < \mu_1$), the reflected wave returns **upright with $0\ \text{rad}$ phase shift**.
- The **transmitted wave** never undergoes phase inversion regardless of whether $\mu_2 > \mu_1$ or $\mu_2 < \mu_1$, and retains the incident frequency $f$.

![[phys1-7-04-standing-waves-modes.png|580]]
*Boundary reflection phase rules and standing-wave normal modes. Panel (a) compares $\pi$-rad inversion at a fixed wall against upright reflection at a free ring. Panel (b) displays the first three standing-wave harmonics on a string fixed at $x = 0$ and $x = L$ with nodes (N) and antinodes (A) marked.*

### 4.3 Standing waves from counter-propagating waves

> [!info] Standing wave
> A **standing wave** is a stationary oscillatory interference pattern formed by the superposition of two waves of the **same frequency, speed, and amplitude** traveling in **opposite directions** *(Lesson 14, slides 21, 33)*.
>
> Formula: $y(x,t) = A\sin(kx - \omega t) + A\sin(kx + \omega t) = (2A\sin kx)\cos\omega t$
>
> Units: $x$ in $\text{m}$, $k$ in $\text{rad/m}$, $A$ (component amplitude) and $2A$ (antinode amplitude) in $\text{m}$
>
> Example: adjacent nodes sit $\lambda/2$ apart; energy oscillates locally between kinetic and elastic potential energy with zero net energy propagation along the string.
>
> *(Lesson 14, slides 21, 33; MESL 11.6)*

Using the sum-to-product identity $\sin(\alpha - \beta) + \sin(\alpha + \beta) = 2\sin\alpha\cos\beta$ on two counter-propagating waves of equal amplitude $A$, wave number $k$, and angular frequency $\omega$ gives:

$$y(x,t) = (2A\sin kx)\cos\omega t$$

Notice that space ($kx$) and time ($\omega t$) factor into separate functions. Unlike a traveling wave, the spatial profile does not advance along $x$; instead, every point $x$ executes SHM in phase (or $\pi$ out of phase) with local amplitude $|2A\sin kx|$:

- **Nodes ($\text{N}$, permanent zero amplitude)** occur where $\sin kx = 0$, at $x_N = m\dfrac{\lambda}{2}$ ($m = 0, 1, 2, \dots$).
- **Antinodes ($\text{A}$, maximum amplitude $2A$)** occur where $|\sin kx| = 1$, at $x_A = \left(m + \frac{1}{2}\right)\dfrac{\lambda}{2}$.
- Adjacent nodes are **$\lambda/2$** apart, adjacent antinodes are **$\lambda/2$** apart, and a node sits **$\lambda/4$** from its nearest antinode.

> [!warning] Authority & conflict flag — Lesson 14 standing-wave distractors
> Lesson 14 tests the standing-wave definition twice (slides 21 and 33): two waves of the **same frequency, speed, and amplitude** traveling in **opposite directions** produce **standing waves**. Slide 33 lists `"Destructive interference always results"` as distractor A (and `"Constructive interference always results"` as C). Neither pure destructive nor pure constructive interference occurs everywhere: a standing wave locks **permanent nodes** (destructive interference) and **permanent antinodes** (constructive interference) at alternating positions spaced $\lambda/4$ apart *(Lesson 14, slides 21, 33)*.[^lesson14-standing]

### 4.4 Normal modes and harmonics on a fixed string

If a string of length $L$ is clamped at both ends ($x = 0$ and $x = L$), both endpoints must be **nodes**. Setting $\sin(kL) = 0$ requires $kL = n\pi$ ($n = 1, 2, 3, \dots$), restricting allowed wavelengths and **harmonic frequencies** to discrete integer multiples of the **fundamental frequency** $f_1$ *(MESL 11.6)*:

$$\lambda_n = \frac{2L}{n}, \qquad f_n = \frac{v}{\lambda_n} = n\frac{v}{2L} = \frac{n}{2L}\sqrt{\frac{T}{\mu}} = n f_1 \quad (n = 1, 2, 3, \dots)$$

Here $n = 1$ is the **fundamental (1st harmonic)**, $n = 2$ is the **2nd harmonic (1st overtone)**, and $n = 3$ is the **3rd harmonic (2nd overtone)**. The $n$-th mode displays $n$ half-wavelength loops (antinodes) and $n + 1$ nodes including the two fixed ends.

> [!example] Worked Example 6. Standing wave and harmonics on a string
> A steel wire of length $L = 0.800\ \text{m}$ and linear mass density $\mu = 4.50 \times 10^{-3}\ \text{kg/m}$ is fixed at both ends under a tension of $T = 360\ \text{N}$. It vibrates in its third harmonic with an antinode peak-to-mean amplitude of $8.0\ \text{mm}$. Find (a) the wave speed $v$, (b) the fundamental frequency $f_1$ and third-harmonic frequency $f_3$, (c) the wavelength $\lambda_3$ and distance between adjacent nodes, and (d) the amplitude $A$ of each counter-propagating traveling wave and the standing-wave equation $y(x,t)$.
>
> **Basis.** Fixed-fixed string normal modes ($n = 3$); $y(x,t) = (2A\sin k_3 x)\cos\omega_3 t$.
>
> **Step 1: Wave speed on the wire**
> $$v = \sqrt{\frac{T}{\mu}} = \sqrt{\frac{360\ \text{N}}{4.50 \times 10^{-3}\ \text{kg/m}}} = \sqrt{80{,}000\ \text{m}^2/\text{s}^2} = 282.8\ \text{m/s}$$
>
> **Step 2: Fundamental and third-harmonic frequencies**
> $$f_1 = \frac{v}{2L} = \frac{282.84\ \text{m/s}}{2(0.800\ \text{m})} = 176.8\ \text{Hz}$$
> $$f_3 = 3 f_1 = 3(176.78\ \text{Hz}) = 530.3\ \text{Hz}$$
>
> **Step 3: Wavelength and node-to-node spacing**
> $$\lambda_3 = \frac{2L}{3} = \frac{2(0.800\ \text{m})}{3} = 0.5333\ \text{m}$$
> $$\Delta x_{\text{node}} = \frac{\lambda_3}{2} = \frac{0.5333\ \text{m}}{2} = 0.2667\ \text{m}$$
>
> **Step 4: Component wave amplitude and wave function**
> $$2A = 8.0\ \text{mm} \implies A = 4.0\ \text{mm} = 0.0040\ \text{m}$$
> $$k_3 = \frac{2\pi}{\lambda_3} = \frac{3\pi}{0.800} = 11.78\ \text{rad/m}, \qquad \omega_3 = 2\pi f_3 = 3332\ \text{rad/s}$$
> $$y(x,t) = (0.0080\ \text{m})\sin(11.78x)\cos(3332t)$$
>
> > [!success] Answer
> > (a) $v = 282.8\ \text{m/s}$. (b) $f_1 = 176.8\ \text{Hz}$, $f_3 = 530.3\ \text{Hz}$. (c) $\lambda_3 = 0.533\ \text{m}$, node spacing $0.267\ \text{m}$. (d) Each traveling wave has $A = 4.0\ \text{mm}$; $y(x,t) = 0.0080\sin(11.78x)\cos(3332t)\ \text{m}$.

---

## 5. Sound waves, acoustics, pipes, beats, and the Doppler effect

### 5.1 Sound as longitudinal pressure and displacement waves

**Sound** is a longitudinal mechanical wave propagating through a compressible fluid or elastic solid. As a plane harmonic sound wave travels along $+x$, fluid elements oscillate axially about their equilibrium positions with displacement $s(x,t) = s_{\max}\cos(kx - \omega t)$, producing a gauge pressure fluctuation $\Delta p(x,t) = -B(\partial s/\partial x)$ proportional to the medium's bulk modulus $B$ *(MESL 11.6)*:

$$\Delta p(x,t) = \Delta p_{\max}\sin(kx - \omega t), \qquad \Delta p_{\max} = B k s_{\max} = \rho v \omega s_{\max}$$

Pressure fluctuation $\Delta p$ and particle displacement $s$ are **$\pi/2\ \text{rad}$ ($90^\circ$) out of phase**: a **displacement node** ($s = 0$, such as a closed pipe wall) is simultaneously a **pressure antinode** (maximum $|\Delta p|$), and an open-end **displacement antinode** is a **pressure node** ($\Delta p = 0$, pinned to atmospheric pressure).

### 5.2 Speed of sound in fluids, solids, and ideal gases

Every elastic medium transmits longitudinal acoustic waves at a speed governed by $\sqrt{\text{stiffness} / \text{inertia}}$ *(MESL 11.6)*:

- In **fluids (liquids and gases)**, $v = \sqrt{\dfrac{B}{\rho}}$, where $B = -\Delta P / (\Delta V / V)$ is the bulk modulus (recall from Lesson 14, slide 12 that fluid **compressibility** $\beta_{\text{comp}} = 1/B$, so $v = 1/\sqrt{\rho\,\beta_{\text{comp}}}$).
- In **slender solid rods**, $v = \sqrt{\dfrac{E}{\rho}}$, where $E$ is Young's modulus (e.g., $E_{\text{steel}} = 207 \times 10^9\ \text{Pa}$, $\rho_{\text{steel}} = 7850\ \text{kg/m}^3$ from *ES Tables pp. 30–31*).
- In **ideal gases**, acoustic compressions and rarefactions occur too rapidly for significant heat exchange, so sound propagates as an **isentropic (adiabatic reversible)** wave with $B_s = \gamma P = kP$, where $\gamma = k = c_p/c_v$ is the specific heat ratio ($k = 1.40$ for air, $1.666$ for monatomic He/Ar, $1.288$ for $\text{CO}_2$, *ES Tables p. 19*). Using the ideal gas law $P/\rho = R_{\text{sp}} T = R_u T / M_{\text{mol}}$ gives:

$$v = \sqrt{\frac{k R_u T}{M_{\text{mol}}}} = \sqrt{k R_{\text{sp}} T} \quad \text{(SI: }R_{\text{sp}} = 287\ \text{J/(kg}\cdot\text{K) for air)}$$

> [!warning] Authority & conflict flag — English $g_c$ and board standard air speed
> 1. **English ideal-gas speed of sound:** *ES Tables p. 18* lists $R_{\text{air}} = 53.342\ \text{ft}\cdot\text{lb}_f/(\text{lb}_m\cdot^\circ\text{R})$ and $R_u = 1545\ \text{ft}\cdot\text{lb}_f/(\text{lbmol}\cdot^\circ\text{R})$. Plugging $R_{\text{air}}$ directly into $\sqrt{kRT}$ yields $\sqrt{\text{ft}\cdot\text{lb}_f/\text{lb}_m}$, **not** $\text{ft/s}$. Always multiply by $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$:
>    $$v = \sqrt{k\,g_c R_{\text{sp}} T} \quad \text{(English, }T\text{ in }^\circ\text{R} = T_F + 459.67\text{)}$$
> 2. **Standard air speed vs. board approximate:** In dry air at $0^\circ\text{C}$, $v_0 = 331.3\ \text{m/s}$, which gives the exact scaling $v(T_C) = 331.3\sqrt{1 + T_C/273.15}\ \text{m/s}$ and the standard linear approximation $v_{\text{air}} \approx 331.3 + 0.606\,T_C\ \text{m/s}$ ($340.3\ \text{m/s}$ at $15^\circ\text{C}$, $343.4\ \text{m/s}$ at $20^\circ\text{C}$). Older Philippine board reviewers occasionally quote **$336\ \text{m/s}$** ($\approx 1100\ \text{ft/s}$, corresponding to $\approx 8^\circ\text{C}$) for "standard atmospheric conditions"; use $340.3\ \text{m/s}$ (at $15^\circ\text{C}$) or the problem's stated temperature unless the MCQ explicitly offers $336\ \text{m/s}$.[^board-sound-336]

> [!tip] Quick fact
> - **Sonic velocity** (acoustic velocity) is the speed at which an infinitesimally small pressure wave travels through a medium; in an ideal gas it depends **only on absolute temperature $T$** (and gas $k, R_{\text{sp}}$), not on ambient pressure alone *(MESL 11.6)*.
> - Do not confuse speed of sound with the speed of light $c = 2.998 \times 10^8\ \text{m/s}$ in $E = mc^2$ *(Lesson 14, slide 137)*.

### 5.3 Sound intensity, inverse-square law, and decibel scale

> [!info] Sound intensity ($I$) and sound intensity level ($\beta$)
> **Sound intensity** is the average acoustic power transmitted per unit area perpendicular to wave propagation, and **decibel level** $\beta$ expresses intensity on a logarithmic scale relative to the human hearing threshold $I_0 = 10^{-12}\ \text{W/m}^2$.
>
> Formula: $I = \dfrac{P_{\text{avg}}}{4\pi r^2} = \dfrac{\Delta p_{\max}^2}{2\rho v}$, $\quad \beta = 10\log_{10}\!\left(\dfrac{I}{I_0}\right)$
>
> Units: $I$ in $\text{W/m}^2$, $P_{\text{avg}}$ in $\text{W}$, $r$ in $\text{m}$, $\beta$ in $\text{dB}$ (dimensionless)
>
> Example: an isotropic $143\ \text{W}$ pile-driver emits $I = 143/(4\pi \times 12.4^2) = 0.0740\ \text{W/m}^2$ ($\beta = 108.7\ \text{dB}$) at $12.4\ \text{m}$.
>
> *(MESL 11.6)*

For an isotropic point source radiating acoustic power $P$ uniformly into free space without reflections, intensity obeys the **inverse-square law** ($I_1 r_1^2 = I_2 r_2^2$). On the decibel scale:

- Multiplying intensity by $10$ adds **$+10\ \text{dB}$**; doubling intensity adds **$+3.01\ \text{dB}$**.
- Doubling distance from an isotropic point source ($r_2 = 2r_1$) quarters intensity ($I_2 = I_1/4$) and drops the sound level by **$10\log_{10}(4) = 6.02\ \text{dB}$**.
- Adding $N$ identical incoherent sources multiplies total intensity by $N$, shifting $\beta$ by $+10\log_{10}(N)\ \text{dB}$ (never add two decibel numbers directly!).

### 5.4 Acoustic resonance in pipes and beats

Air columns in ducts and organ pipes form longitudinal standing waves whose boundary conditions reverse the displacement vs. pressure roles:

- In an **open-open pipe (both ends open to atmosphere)**, both ends are **displacement antinodes** (pressure nodes), matching the boundary topology of a fixed-fixed string ($L = n\lambda_n/2$):

$$f_n = n\frac{v}{2L} = n f_1 \quad (n = 1, 2, 3, \dots \text{ — all harmonics present})$$

- In an **open-closed (stopped) pipe (one end open, one end closed)**, the closed end is a **displacement node** (pressure antinode) and the open end is a **displacement antinode** (pressure node), fitting an odd number of quarter-wavelengths into $L$ ($L = n\lambda_n/4$):

$$f_n = n\frac{v}{4L} = n f_1 \quad (n = 1, 3, 5, \dots \text{ — odd harmonics only})$$

For wide tubes of inner diameter $d$, the pressure node forms slightly outside the physical open rim, so an **end correction** $\Delta L \approx 0.30\,d$ (or $0.6\,r$) applies per open end: replace $L$ with $L_{\text{eff}} = L + 0.6d$ for an open-open pipe and $L_{\text{eff}} = L + 0.3d$ for an open-closed pipe.

When two sound waves of slightly different frequencies $f_1$ and $f_2$ superpose at a fixed listener, their relative phase drifts continuously between constructive and destructive interference, producing periodic loudness pulsations called **beats**:

$$f_{\text{beat}} = |f_1 - f_2|$$

![[phys1-7-05-sound-pipes-doppler.png|580]]
*Acoustic pipe harmonics, beats, and supersonic Mach cone. Panel (a) shows displacement standing-wave envelopes in open-open ($n=1,2$) and open-closed ($n=1,3$) pipes. Panel (b) plots the beat envelope at $f_{\text{beat}} = |f_1 - f_2|$. Panel (c) illustrates spherical wavefronts trailing a supersonic source to form a Mach cone of half-angle $\sin\theta = v/v_s = 1/M$.*

### 5.5 Doppler effect and Mach shock cones

When a sound source (speed $v_s$) or an observer (speed $v_o$) moves relative to the still acoustic medium (sound speed $v$), the observed frequency $f'$ shifts according to the **Doppler equation** *(MESL 11.6)*:

$$f' = f\left(\frac{v \pm v_o}{v \mp v_s}\right)$$

Apply the sign convention physically rather than by memorizing signs blindly:

- In the **numerator ($v \pm v_o$)**, observer motion **toward** the source increases wave encounters ($+$), while motion **away** decreases them ($-$).
- In the **denominator ($v \mp v_s$)**, source motion **toward** the observer compresses wavefronts and raises $f'$ ($-$ in denominator), while motion **away** stretches wavelength and lowers $f'$ ($+$ in denominator).

If a source travels faster than sound in the medium ($v_s > v$, **Mach number** $M = v_s/v > 1$), emitted spherical wavefronts pile up constructively along a conical shock front (**Mach cone**, Figure 5c). Over time $t$, the source advances $v_s t$ while the wavefront expands by radius $vt$, giving the Mach cone half-angle $\theta$:

$$\sin\theta = \frac{vt}{v_s t} = \frac{v}{v_s} = \frac{1}{M}$$

> [!example] Worked Example 7. Speed of sound in air (SI vs. English $g_c$) and in a steel rod
> (a) Compute the speed of sound in dry air at $25.0^\circ\text{C}$ ($77.0^\circ\text{F}$) using $k = 1.40$ and the ideal-gas formula in both SI ($R_{\text{air}} = 0.287\ \text{kJ/(kg}\cdot\text{K)}$) and English units ($R_{\text{air}} = 53.342\ \text{ft}\cdot\text{lb}_f/(\text{lb}_m\cdot^\circ\text{R})$). Compare with the linear air approximation $331.3 + 0.606 T_C$. (b) Find the longitudinal speed of sound in a slender steel rod ($E = 207\ \text{GPa}$, $\rho = 7850\ \text{kg/m}^3$).
>
> **Basis.** Ideal-gas constants from *ES Tables pp. 18–19*; steel properties from *ES Tables pp. 30–31*; $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$.
>
> **Step 1: Speed of sound in air (SI ideal gas and linear formula)**
> $$T_K = 25.0 + 273.15 = 298.15\ \text{K}, \qquad R_{\text{SI}} = 287\ \text{J/(kg}\cdot\text{K)}$$
> $$v_{\text{SI}} = \sqrt{k R_{\text{SI}} T_K} = \sqrt{(1.40)(287\ \text{J/(kg}\cdot\text{K)})(298.15\ \text{K})} = \sqrt{119{,}796.7\ \text{m}^2/\text{s}^2} = 346.1\ \text{m/s}$$
> $$v_{\text{lin}} = 331.3 + 0.606(25.0) = 346.5\ \text{m/s}$$
>
> **Step 2: Speed of sound in air (English units with $g_c$)**
> $$T_R = 77.0 + 459.67 = 536.67^\circ\text{R}$$
> $$v_{\text{eng}} = \sqrt{k g_c R_{\text{eng}} T_R} = \sqrt{(1.40)(32.174)(53.342)(536.67)} = \sqrt{1.2895 \times 10^6\ \text{ft}^2/\text{s}^2} = 1135.6\ \text{ft/s}$$
> $$\text{Cross-check: } (1135.55\ \text{ft/s})(0.3048\ \text{m/ft}) = 346.1\ \text{m/s}$$
>
> **Step 3: Speed of sound in a steel rod**
> $$v_{\text{steel}} = \sqrt{\frac{E}{\rho}} = \sqrt{\frac{207 \times 10^9\ \text{N/m}^2}{7850\ \text{kg/m}^3}} = \sqrt{2.6369 \times 10^7\ \text{m}^2/\text{s}^2} = 5135\ \text{m/s}$$
>
> > [!success] Answer
> > (a) $v = 346.1\ \text{m/s}$ in SI ($346.5\ \text{m/s}$ linear), which equals $1135.6\ \text{ft/s}$ ($346.1\ \text{m/s}$) in English units. (b) $v_{\text{steel}} = 5135\ \text{m/s}$ ($5.14\ \text{km/s}$).

> [!example] Worked Example 8. Sound intensity and decibel attenuation with distance
> A pile-driving hammer emits $P = 143\ \text{W}$ of acoustic power isotropically into open air. Ignoring ground reflections, compute (a) the sound intensity $I$ and decibel level $\beta$ at a distance $r_1 = 12.4\ \text{m}$, (b) the intensity and decibel level when the listener moves to $r_2 = 24.8\ \text{m}$, and (c) the distance $r_3$ at which the level drops to the industrial limit of $85.0\ \text{dB}$.
>
> **Basis.** Isotropic spherical radiation $I = P/(4\pi r^2)$; threshold $I_0 = 1.0 \times 10^{-12}\ \text{W/m}^2$.
>
> **Step 1: Intensity and decibel level at $r_1 = 12.4\ \text{m}$**
> $$I_1 = \frac{P}{4\pi r_1^2} = \frac{143\ \text{W}}{4\pi (12.4\ \text{m})^2} = 0.07401\ \text{W/m}^2$$
> $$\beta_1 = 10\log_{10}\!\left(\frac{0.07401\ \text{W/m}^2}{10^{-12}\ \text{W/m}^2}\right) = 10\log_{10}(7.401 \times 10^{10}) = 108.69\ \text{dB}$$
>
> **Step 2: Intensity and level at double the distance ($r_2 = 24.8\ \text{m}$)**
> $$I_2 = \frac{I_1}{4} = \frac{0.07401}{4} = 0.01850\ \text{W/m}^2$$
> $$\beta_2 = \beta_1 - 10\log_{10}(4) = 108.69 - 6.02 = 102.67\ \text{dB}$$
>
> **Step 3: Safe distance for $\beta_3 = 85.0\ \text{dB}$**
> $$I_3 = I_0 \times 10^{85.0/10} = 10^{-12} \times 10^{8.5} = 3.1623 \times 10^{-4}\ \text{W/m}^2$$
> $$r_3 = \sqrt{\frac{P}{4\pi I_3}} = \sqrt{\frac{143\ \text{W}}{4\pi(3.1623 \times 10^{-4}\ \text{W/m}^2)}} = 189.7\ \text{m}$$
>
> > [!success] Answer
> > (a) $I_1 = 0.0740\ \text{W/m}^2$, $\beta_1 = 108.7\ \text{dB}$. (b) $I_2 = 0.0185\ \text{W/m}^2$, $\beta_2 = 102.7\ \text{dB}$ (a $6.02\ \text{dB}$ drop). (c) $r_3 = 190\ \text{m}$.

> [!example] Worked Example 9. Organ pipe harmonics and beat frequency
> An organ pipe of effective length $L_1 = 0.850\ \text{m}$ operates in air where the speed of sound is $v = 340\ \text{m/s}$. (a) Find its fundamental and next higher resonant frequency when both ends are open. (b) Find its fundamental and next higher resonant frequency when one end is stopped (closed). (c) A second open-open pipe of length $L_2 = 0.860\ \text{m}$ sounds simultaneously with the first open-open pipe at their fundamentals; what beat frequency is heard?
>
> **Basis.** Open-open $f_n = nv/(2L)$ ($n=1,2,3,\dots$); open-closed $f_n = nv/(4L)$ ($n=1,3,5,\dots$).
>
> **Step 1: Open-open pipe modes**
> $$f_{1,\text{open}} = \frac{v}{2L_1} = \frac{340\ \text{m/s}}{2(0.850\ \text{m})} = 200.0\ \text{Hz}$$
> $$f_{2,\text{open}} = 2 f_{1,\text{open}} = 2(200.0\ \text{Hz}) = 400.0\ \text{Hz}$$
>
> **Step 2: Open-closed (stopped) pipe modes**
> $$f_{1,\text{closed}} = \frac{v}{4L_1} = \frac{340\ \text{m/s}}{4(0.850\ \text{m})} = 100.0\ \text{Hz}$$
> $$f_{3,\text{closed}} = 3 f_{1,\text{closed}} = 3(100.0\ \text{Hz}) = 300.0\ \text{Hz}\quad (\text{1st overtone is } n=3)$$
>
> **Step 3: Beat frequency between the two open pipes**
> $$f_{1,b} = \frac{v}{2L_2} = \frac{340\ \text{m/s}}{2(0.860\ \text{m})} = 197.67\ \text{Hz}$$
> $$f_{\text{beat}} = |f_{1,\text{open}} - f_{1,b}| = |200.0 - 197.67| = 2.33\ \text{Hz}$$
>
> > [!success] Answer
> > (a) Open-open: $f_1 = 200\ \text{Hz}$, $f_2 = 400\ \text{Hz}$. (b) Open-closed: $f_1 = 100\ \text{Hz}$, next mode $f_3 = 300\ \text{Hz}$. (c) $f_{\text{beat}} = 2.33\ \text{Hz}$.

> [!example] Worked Example 10. Moving-source Doppler shift and supersonic Mach cone
> Take the speed of sound in air as $v = 343\ \text{m/s}$. (a) An emergency vehicle emitting a $600\ \text{Hz}$ siren travels at $v_s = 30.0\ \text{m/s}$ directly toward an oncoming car moving at $v_o = 15.0\ \text{m/s}$. What frequency does the car driver hear before passing and after passing? (b) A jet passes overhead at Mach $1.60$ in the same air. Find the jet speed $v_{\text{jet}}$ and the Mach cone half-angle $\theta$.
>
> **Basis.** Doppler formula $f' = f\frac{v \pm v_o}{v \mp v_s}$; Mach angle $\sin\theta = 1/M$.
>
> **Step 1: Doppler frequency while approaching**
> $$f'_{\text{app}} = f\left(\frac{v + v_o}{v - v_s}\right) = (600\ \text{Hz})\left(\frac{343 + 15.0}{343 - 30.0}\right) = (600)\left(\frac{358.0}{313.0}\right) = 686.3\ \text{Hz}$$
>
> **Step 2: Doppler frequency after passing (receding)**
> $$f'_{\text{rec}} = f\left(\frac{v - v_o}{v + v_s}\right) = (600\ \text{Hz})\left(\frac{343 - 15.0}{343 + 30.0}\right) = (600)\left(\frac{328.0}{373.0}\right) = 527.6\ \text{Hz}$$
>
> **Step 3: Supersonic jet speed and Mach cone half-angle**
> $$v_{\text{jet}} = M v = 1.60(343\ \text{m/s}) = 548.8\ \text{m/s}$$
> $$\sin\theta = \frac{1}{M} = \frac{1}{1.60} = 0.6250 \implies \theta = \arcsin(0.6250) = 38.68^\circ$$
>
> > [!success] Answer
> > (a) Approaching: $686.3\ \text{Hz}$; receding: $527.6\ \text{Hz}$. (b) $v_{\text{jet}} = 549\ \text{m/s}$, $\theta = 38.7^\circ$.

---

## 6. Self-checks

> [!question]- 1. A vertical spring stretches by $\delta_{\text{st}} = 4.0\ \text{cm}$ when a $2.0\ \text{kg}$ mass hangs motionless from it. Without knowing $k$ or $m$ separately, how can you find its oscillation period?
> > [!success]- Answer
> > Because $\delta_{\text{st}} = mg/k$, the ratio $m/k = \delta_{\text{st}}/g$. Therefore $T = 2\pi\sqrt{\delta_{\text{st}}/g} = 2\pi\sqrt{0.040/9.81} = 0.401\ \text{s}$.

> [!question]- 2. A grandfather clock regulated by a simple pendulum keeps exact time on Earth. What happens to its tick rate if taken to an orbiting space station or to the Moon ($g_{\text{moon}} \approx g/6$)?
> > [!success]- Answer
> > On the Moon, $T = 2\pi\sqrt{L/g_{\text{moon}}}$ increases by $\sqrt{6} \approx 2.45$, so the clock ticks slower and loses time. In an orbiting space station (effective $g_{\text{eff}} = 0$), there is no restoring gravitational torque and the pendulum does not oscillate at all.

> [!question]- 3. Two identical springs of stiffness $k$ support a mass $m$ in parallel ($T_{\text{par}}$), then are reconnected in series to support the same mass ($T_{\text{ser}}$). What is the ratio $T_{\text{ser}} / T_{\text{par}}$?
> > [!success]- Answer
> > Parallel gives $k_{\text{par}} = 2k$ and series gives $k_{\text{ser}} = k/2$. Since $T \propto 1/\sqrt{k_{\text{eq}}}$, $T_{\text{ser}}/T_{\text{par}} = \sqrt{k_{\text{par}}/k_{\text{ser}}} = \sqrt{2k / (k/2)} = 2$.

> [!question]- 4. A mechanical wave passes from air ($v_1 = 340\ \text{m/s}$) into water ($v_2 = 1480\ \text{m/s}$). What happens to its frequency $f$ and wavelength $\lambda$?
> > [!success]- Answer
> > The frequency $f$ stays unchanged across the boundary because the interface oscillates at the incident rate. Since $\lambda = v/f$, the wavelength increases by the factor $1480/340 \approx 4.35$.

> [!question]- 5. Why is the statement "destructive interference always results when two identical waves travel in opposite directions" false?
> > [!success]- Answer
> > Counter-propagating waves of equal frequency, speed, and amplitude form a standing wave $y = (2A\sin kx)\cos\omega t$. Destructive interference holds permanently only at the nodes ($\lambda/2$ apart), while constructive interference produces peak amplitude $2A$ at the antinodes midway between them.

> [!question]- 6. If a wind turbine's sound intensity at $100\ \text{m}$ is $72\ \text{dB}$, what happens to the decibel level when four identical turbines operate side by side at the same distance?
> > [!success]- Answer
> > Intensities add linearly, not decibels: $I_{\text{total}} = 4I_1$, so $\beta_{\text{total}} = 72 + 10\log_{10}(4) = 72 + 6.02 = 78.0\ \text{dB}$.

> [!question]- 7. A police siren emits $800\ \text{Hz}$. Does a stationary observer hear a larger upward shift when the car approaches at $30\ \text{m/s}$, or when the car is parked and the observer drives toward it at $30\ \text{m/s}$?
> > [!success]- Answer
> > When the source moves toward the observer: $f' = f\frac{v}{v - v_s}$ exceeds $f\frac{v + v_o}{v}$ for equal speed $v_s = v_o = 30\ \text{m/s}$ because $1/(1 - v_s/v) > 1 + v_s/v$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: SHM parameters, initial conditions, and vertical/combined springs
- **Spot it:** gives $m, k$ (or $\delta_{\text{st}}$), initial $x_0, v_0$, or series/parallel springs and asks for $T, f, A, v_{\max}, a_{\max}$, or $E$.
- **3-Minute Steps:**
  1. Combine springs first ($k_{\text{par}} = \sum k_i$, $k_{\text{ser}} = (\sum k_i^{-1})^{-1}$).
  2. Compute $\omega = \sqrt{k_{\text{eq}}/m}$ (SI) or $\omega = \sqrt{k_{\text{eq}} g_c / m}$ (English $\text{lb}_m$), or $\omega = \sqrt{g/\delta_{\text{st}}}$ directly if static sag is given.
  3. Find $A = \sqrt{x_0^2 + (v_0/\omega)^2}$, then $v_{\max} = \omega A$, $a_{\max} = \omega^2 A$, and $E = \frac{1}{2}kA^2$.
- **Traps & conventions:** convert $k$ from $\text{lb}_f/\text{in}$ to $\text{lb}_f/\text{ft}$ ($\times 12$) and $x$ from $\text{cm}$ or $\text{in}$ to $\text{m}$ or $\text{ft}$; never omit $g_c = 32.174$ when mass is in $\text{lb}_m$.
- **Sanity check:** $A$ must be $\ge |x_0|$, and at $x = 0$, $v = \pm v_{\max}$ while $a = 0$.

### Pattern 2: Pendulums (simple, physical, torsional) and damped oscillators
- **Spot it:** asks for period $T$ of a swinging rod/disk/wire, or decay time, $\omega'$, or $Q$ given $b$.
- **3-Minute Steps:**
  1. Match the restoring relation: simple $T = 2\pi\sqrt{L/g}$; physical $T = 2\pi\sqrt{(I_{\text{cm}} + md^2)/(mgd)}$; torsional $T = 2\pi\sqrt{I/\kappa}$.
  2. For viscous damping, compute $\gamma = b/(2m)$, $\omega_0 = \sqrt{k/m}$, $\omega' = \sqrt{\omega_0^2 - \gamma^2}$, and $Q = \omega_0 m/b$.
  3. Solve $A(t)/A_0 = e^{-\gamma t}$ via $t = -\ln(\text{fraction})/\gamma$.
- **Traps & conventions:** in the physical pendulum formula, $I$ is about the **pivot** (not CM), and $d$ is the **pivot-to-CM** offset; check whether $b$ or $b_c$ is given.
- **Sanity check:** $\omega' < \omega_0$ always, and for $\zeta < 0.1$, $\omega'$ sits within $0.5\%$ of $\omega_0$.

### Pattern 3: Traveling wave equation, string speed, and wave power
- **Spot it:** prints $y(x,t) = A\cos(kx \mp \omega t)$ or gives string tension $T$, mass $m$, length $L$, and asks for $v, \lambda, f, v_{y,\max}$, or $P_{\text{avg}}$.
- **3-Minute Steps:**
  1. Read $A, k, \omega$ directly from $y(x,t)$; minus sign means $+x$ travel, plus sign means $-x$.
  2. Compute $\lambda = 2\pi/k$, $f = \omega/(2\pi)$, $v = \omega/k$ (or $v = \sqrt{T/\mu}$ with $\mu = m/L$).
  3. Compute $v_{y,\max} = \omega A$ (never confuse with $v$!) and $P_{\text{avg}} = \frac{1}{2}\mu\omega^2 A^2 v$.
- **Traps & conventions:** keep $\mu$ in $\text{kg/m}$ (divide $\text{g/m}$ by $1000$); do not plug wave speed $v = \omega/k$ in place of transverse particle speed $v_y = \omega A$.
- **Sanity check:** for taut strings, $v_{y,\max}$ is normally much smaller than $v$, and $T = \mu v^2$ has units of $\text{N}$.

### Pattern 4: Standing waves, boundary reflections, and string harmonics
- **Spot it:** asks for harmonic frequencies $f_n$, node spacing, or tension needed for a pitch on a wire of length $L$.
- **3-Minute Steps:**
  1. Find $v = \sqrt{T/\mu}$ (or from $y = 2A\sin(kx)\cos(\omega t)$ via $v = \omega/k$).
  2. Fixed-fixed string: $f_1 = v/(2L)$, $f_n = nf_1$, $\lambda_n = 2L/n$.
  3. Adjacent node distance is $\lambda_n/2 = L/n$; standing-wave peak amplitude is $2A$ (twice each component wave).
- **Traps & conventions:** "2nd overtone" on a fixed string is $n = 3$ (not $n = 2$); Lesson 14 slides 21 and 33 require same $f, v, A$ traveling in **opposite** directions.
- **Sanity check:** a fixed string of length $L$ in mode $n$ has $n$ loops and $n + 1$ nodes.

### Pattern 5: Speed of sound and decibel / inverse-square intensity
- **Spot it:** asks for $v$, $I$, or $\beta$ in $\text{dB}$ from given gas temperature $T$, modulus $B$ or $E$, or acoustic power $P$ and distance $r$.
- **3-Minute Steps:**
  1. Pick the medium law: air $v \approx 331.3 + 0.606 T_C$, ideal gas $v = \sqrt{k R_{\text{sp}} T_K}$ (SI) or $\sqrt{k g_c R_{\text{sp}} T_R}$ (English), fluid $\sqrt{B/\rho}$, solid rod $\sqrt{E/\rho}$.
  2. Isotropic intensity: $I = P/(4\pi r^2)$; decibels: $\beta = 10\log_{10}(I/10^{-12})$.
  3. Distance-shift shortcut: $\beta_2 - \beta_1 = 20\log_{10}(r_1/r_2)$.
- **Traps & conventions:** always convert $T$ to $\text{K}$ or $^\circ\text{R}$ in $\sqrt{kRT}$, multiply by $g_c = 32.174$ in English units, and never add decibels linearly.
- **Sanity check:** sound in air near room temperature is $340\text{–}350\ \text{m/s}$ ($1120\text{–}1150\ \text{ft/s}$); in solids it is $\sim 3000\text{–}6000\ \text{m/s}$.

### Pattern 6: Organ pipes, beats, and Doppler / Mach cone
- **Spot it:** mentions open/closed pipe length $L$, two close frequencies (beats), a moving siren/observer, or a supersonic Mach angle.
- **3-Minute Steps:**
  1. Pipe fundamental: open-open $f_1 = v/(2L)$ ($n = 1,2,3,\dots$); open-closed $f_1 = v/(4L)$ ($n = 1,3,5,\dots$ odd only).
  2. Beats: $f_{\text{beat}} = |f_1 - f_2|$ (if tuning fork A at $f_1$ gives $f_{\text{beat}}$ beats, $f_2 = f_1 \pm f_{\text{beat}}$).
  3. Doppler: $f' = f(v \pm v_o)/(v \mp v_s)$ (approach raises $f'$, recession lowers $f'$); Mach angle $\sin\theta = v/v_s = 1/M$.
- **Traps & conventions:** the 1st overtone of a stopped pipe is $3f_1$ ($n=3$), never $2f_1$; verify units of $v_o, v_s$ match $v$ ($\text{km/h} \div 3.6 = \text{m/s}$).
- **Sanity check:** closing one end of an open pipe drops its fundamental frequency by exactly one-half.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units (SI / English) | Source |
|---|---|---|---|
| Hooke's law & SHM ODE | $F_x = -kx$; $\ddot{x} + \omega^2 x = 0$ | $\text{N}$, $\text{m/s}^2$ / $\text{lb}_f$, $\text{ft/s}^2$ | MESL 11.6 |
| Spring-mass $\omega, T, f$ | $\omega = \sqrt{k/m}$ (SI); $\omega = \sqrt{k g_c / m}$ ($\text{lb}_m$); $T = 2\pi/\omega = 1/f$ | $\text{rad/s}$, $\text{s}$, $\text{Hz}$ | MESL 11.6; ES p. 22 |
| SHM kinematics | $x = A\cos(\omega t + \phi)$; $v_{\max} = \omega A$; $a_{\max} = \omega^2 A$ | $\text{m}$, $\text{m/s}$, $\text{m/s}^2$ / $\text{ft}$, $\text{ft/s}$, $\text{ft/s}^2$ | MESL 11.6 |
| Springs in parallel / series | $k_{\text{par}} = \sum k_i$; $k_{\text{ser}}^{-1} = \sum k_i^{-1}$ | $\text{N/m}$ / $\text{lb}_f/\text{ft}$ | MESL 11.6 |
| Vertical spring shortcut | $\delta_{\text{st}} = mg/k$ (SI); $\omega = \sqrt{g/\delta_{\text{st}}}$ | $\text{m}$, $\text{rad/s}$ / $\text{ft}$, $\text{rad/s}$ | MESL 11.6 |
| SHM energy & speed at $x$ | $E = \frac{1}{2}mv^2 + \frac{1}{2}kx^2 = \frac{1}{2}kA^2$; $v = \pm\omega\sqrt{A^2 - x^2}$ | $\text{J}$ / $\text{ft}\cdot\text{lb}_f$ | Lesson 14, sl. 7, 102 |
| Simple pendulum | $T = 2\pi\sqrt{L/g}$; $\omega = \sqrt{g/L}$ | $\text{s}$, $\text{rad/s}$ | MESL 11.6 |
| Physical & torsional pendulums | $T = 2\pi\sqrt{I/(mgd)}$, $L_{\text{eq}} = I/(md)$; $T_{\text{tor}} = 2\pi\sqrt{I/\kappa}$ | $\text{s}$, $\text{m}$ / $\text{s}$, $\text{ft}$ | MESL 11.6 |
| Underdamped oscillation | $x = A e^{-(b/2m)t}\cos(\omega' t + \phi)$; $\omega' = \sqrt{\omega_0^2 - (b/2m)^2}$ | $\text{m}$, $\text{rad/s}$ | MESL 11.6 |
| Critical damping & $Q$ | $b_c = 2\sqrt{mk}$; $\zeta = b/b_c$; $Q = \omega_0 m / b = 1/(2\zeta)$ | $\text{N}\cdot\text{s/m}$, dimensionless | MESL 11.6 |
| Forced resonance amplitude | $A(\omega_d) = \dfrac{F_0/m}{\sqrt{(\omega_0^2 - \omega_d^2)^2 + (b\omega_d/m)^2}}$ | $\text{m}$ / $\text{ft}$ | MESL 11.6 |
| Traveling wave & 1D ODE | $y = A\cos(kx \mp \omega t + \phi)$; $k = 2\pi/\lambda$; $v = \lambda f = \omega/k$; $\frac{\partial^2 y}{\partial t^2} = v^2\frac{\partial^2 y}{\partial x^2}$ | $\text{m}$, $\text{rad/m}$, $\text{m/s}$ | MESL 11.6 |
| String wave speed & power | $v = \sqrt{T/\mu}$ ($\sqrt{T g_c / \mu_{\text{lbm/ft}}}$); $P_{\text{avg}} = \frac{1}{2}\mu\omega^2 A^2 v$ | $\text{m/s}$, $\text{W}$ / $\text{ft/s}$, $\text{ft}\cdot\text{lb}_f/\text{s}$ | MESL 11.6 |
| Standing wave & string modes | $y = (2A\sin kx)\cos\omega t$; $f_n = n v / (2L)$ ($n = 1,2,3,\dots$) | $\text{m}$, $\text{Hz}$ | Lesson 14, sl. 21, 33 |
| Sound pressure & speed | $\Delta p_{\max} = \rho v\omega s_{\max}$; $v_{\text{fluid}} = \sqrt{B/\rho}$; $v_{\text{rod}} = \sqrt{E/\rho}$ | $\text{Pa}$, $\text{m/s}$ / $\text{psi}$, $\text{ft/s}$ | MESL 11.6; ES p. 30 |
| Sound speed in ideal gas & air | $v = \sqrt{k R_{\text{sp}} T}$ (SI) $= \sqrt{k g_c R_{\text{sp}} T}$ (English); $v_{\text{air}} \approx 331.3 + 0.606 T_C$ | $\text{m/s}$ / $\text{ft/s}$ | ES pp. 18–19, 22 |
| Sound intensity & decibels | $I = P/(4\pi r^2)$; $\beta = 10\log_{10}(I/10^{-12})$ | $\text{W/m}^2$, $\text{dB}$ | MESL 11.6 |
| Open & stopped pipes; beats | $f_{n,\text{open}} = n\frac{v}{2L}$ (all $n$); $f_{n,\text{closed}} = n\frac{v}{4L}$ (odd $n$); $f_{\text{beat}} = |f_1 - f_2|$ | $\text{Hz}$ | MESL 11.6 |
| Doppler effect & Mach cone | $f' = f\dfrac{v \pm v_o}{v \mp v_s}$; $\sin\theta = \dfrac{v}{v_s} = \dfrac{1}{M}$ | $\text{Hz}$, $\text{deg}$ | MESL 11.6 |

Constants: $g = 9.81\ \text{m/s}^2 = 32.174\ \text{ft/s}^2$ ($32.2\ \text{ft/s}^2$ rounded); $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$; air $k = 1.40$, $R = 0.287\ \text{kJ/(kg}\cdot\text{K)} = 53.342\ \text{ft}\cdot\text{lb}_f/(\text{lb}_m\cdot^\circ\text{R})$; $I_0 = 10^{-12}\ \text{W/m}^2$; steel $E = 207 \times 10^9\ \text{Pa}$, $\rho = 7850\ \text{kg/m}^3$ *(ES Tables pp. 18–19, 22, 30–31)*.

---

## Appendix B. Board traps

1. **Missing $g_c$ in English SHM, string speed, and gas sound speed:** when $m$ is in $\text{lb}_m$, $\mu$ in $\text{lb}_m/\text{ft}$, or $R$ in $\text{ft}\cdot\text{lb}_f/(\text{lb}_m\cdot^\circ\text{R})$, always multiply by $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$ inside the radical ($\omega = \sqrt{k g_c / m}$, $v = \sqrt{T g_c / \mu}$, $v_{\text{sound}} = \sqrt{k g_c R T}$).
2. **Spring stiffness in $\text{lb}_f/\text{in}$ vs. $\text{lb}_f/\text{ft}$:** failing to multiply $k$ ($\text{lb}_f/\text{in}$) by $12\ \text{in/ft}$ before combining with $g_c$ underestimates $\omega$ by $\sqrt{12} \approx 3.46$.
3. **Celsius vs. Kelvin / Rankine in ideal-gas sound speed:** $v = \sqrt{kRT}$ requires **absolute** temperature ($T_K = T_C + 273.15$ or $T_R = T_F + 459.67$). Plugging $25^\circ\text{C}$ directly instead of $298.15\ \text{K}$ gives an absurdly low $100\ \text{m/s}$.
4. **Confusing wave speed $v$ with particle speed $v_y$:** $v = \omega/k$ is the constant propagation speed of the phase pattern, whereas $v_y = \partial y/\partial t$ oscillates between $-\omega A$ and $+\omega A$.
5. **Phase sign in $y(x,t) = A\cos(kx \mp \omega t)$:** minus ($kx - \omega t$) propagates in **$+x$**; plus ($kx + \omega t$) propagates in **$-x$**.
6. **Standing-wave distractor in Lesson 14 (slide 33):** counter-propagating identical waves produce standing waves with alternating nodes (destructive) and antinodes (constructive), never "always destructive" or "always constructive" interference everywhere.
7. **Node-to-node vs. wavelength:** adjacent nodes (or adjacent antinodes) are **$\lambda/2$** apart, not $\lambda$. A node and nearest antinode are **$\lambda/4$** apart.
8. **Stopped (open-closed) pipe overtones:** an open-closed pipe supports **odd harmonics only** ($n = 1, 3, 5, \dots$), so its 1st overtone is $3f_1$ ($n=3$), never $2f_1$.
9. **Displacement vs. pressure nodes in pipes:** at a closed pipe end, air cannot move ($s = 0$, displacement node) so pressure swings maximally ($\Delta p = \pm\Delta p_{\max}$, pressure antinode).
10. **Adding decibels directly:** two identical $80\ \text{dB}$ machines produce $80 + 10\log_{10}(2) = 83.0\ \text{dB}$, never $160\ \text{dB}$.
11. **Doppler sign flip:** always check direction physically—moving *toward* raises frequency ($+$ in numerator for observer, $-$ in denominator for source); moving *away* lowers frequency.
12. **Frequency across boundaries:** when sound or a string wave enters a denser medium, $v$ and $\lambda$ change together while **$f$ stays invariant**.
13. **Standard air speed ($340.3\ \text{m/s}$ vs. $336\ \text{m/s}$):** standard $15^\circ\text{C}$ dry air gives $340.3\ \text{m/s}$; older board keys sometimes print $336\ \text{m/s}$ ($\approx 1100\ \text{ft/s}$).
14. **Speed of light vs. speed of sound in $E = mc^2$:** Lesson 14 slide 137 uses "speed of sound" as the distractor for $c$; $c = 2.998 \times 10^8\ \text{m/s}$ is the vacuum speed of light.

---

## Appendix C. Source index

**Lesson 14 Physics Reviewer Deck (oscillation, wave, and sound slides)**

| Slides | Content | Placed in |
|---|---|---|
| 7, 102 | Elastic potential energy stored in a stretched/compressed spring | §1.4, Appendix A |
| 12 | Fluid compressibility as reciprocal of bulk modulus ($1/B$) | §5.2 |
| 21, 33 | Superposition of identical counter-propagating waves produces standing waves; slide 33 distractors | §4.3, Appendix B; footnote `lesson14-standing` |
| 137 | Speed of sound listed as distractor for $c$ in $E = mc^2$ | §5.2, Appendix B |
| 1–6, 8–11, 13–20, 22–32, 34–101, 103–136, 138–163 | Mechanics, fluids, thermo, E&M, and optics items outside Pack 7 scope | Not used (covered in Packs 1–6 and Physics 2) |

**ES Mechanical Engineering Review Conversion & Constants Tables (relevant pages)**

| Pages | Content | Placed in |
|---|---|---|
| 18–19 | Gas constants ($R_{\text{air}} = 0.287\ \text{kJ/(kg}\cdot\text{K)} = 53.342\ \text{ft}\cdot\text{lb}_f/(\text{lb}_m\cdot^\circ\text{R})$, $R_u$) and specific heat ratios $k$ | §5.2, Worked Example 7, Appendix A |
| 22 | Standard gravity $g = 9.81\ \text{m/s}^2 = 32.2\ \text{ft/s}^2$ ($32.174$ exact / $g_c$) | §1.1, Worked Examples 2, 3, 7, Appendix A |
| 29–30 | Stress units and Young's modulus of steel ($E = 207 \times 10^3\ \text{MPa} = 30 \times 10^6\ \text{psi}$) and density ($\rho = 7850\ \text{kg/m}^3$ on p. 31) | §5.2, Worked Example 7, Appendix A |

**MESL Roadmap Section 11.6 (calculus-based oscillations, waves, and acoustics spine)**

| Topic | Content | Placed in |
|---|---|---|
| SHM & energy | Hooke's law, $\ddot{x} + \omega^2 x = 0$, $x(t), v(t), a(t)$, series/parallel/vertical springs, $E = \frac{1}{2}kA^2$ | §1.1–§1.4, Worked Examples 1–2 |
| Pendulums, damping, resonance | Simple, physical, torsional pendulums; under/critical/overdamped decay, $Q$; forced resonance | §2.1–§2.4, Worked Examples 3–4 |
| Mechanical string waves | $y(x,t)$, wave equation, $v = \sqrt{T/\mu}$, $P_{\text{avg}} = \frac{1}{2}\mu\omega^2 A^2 v$ | §3.1–§3.4, Worked Example 5 |
| Superposition & standing waves | Interference, fixed/free boundary phase, standing waves, string harmonics $f_n = nv/(2L)$ | §4.1–§4.4, Worked Example 6 |
| Sound & Doppler | $\Delta p_{\max}$, $v_{\text{sound}}$ in fluids/solids/gases, $I$ and $\beta$, open/closed pipes, beats, Doppler, Mach cone | §5.1–§5.5, Worked Examples 7–10 |

---

[^english-shm-gc]: In English Engineering units where mass $m$ is reported in $\text{lb}_m$, $F = ma/g_c$ introduces $g_c = 32.174\ \text{lb}_m\cdot\text{ft}/(\text{lb}_f\cdot\text{s}^2)$ into every inertia-stiffness frequency relation ($\omega = \sqrt{k g_c / m}$) and string wave speed ($\sqrt{T g_c / \mu_{\text{lbm/ft}}}$). Converting $m$ to slugs ($m_{\text{slug}} = m_{\text{lbm}}/32.174$) removes $g_c$.

[^lesson14-standing]: Lesson 14, slide 33 prints the stem *"When two waves of the same frequency, speed and the amplitude traveling in opposite directions superimposed"* with options A (`Destructive interference always results`), B (`Standing waves are produced`), C (`Constructive interference always results`), and D (`The phase difference is always zero`). The correct physical outcome is **B (standing waves)**; destructive interference occurs permanently at the nodes ($\lambda/2$ apart), while constructive interference produces peak amplitude $2A$ at the antinodes between them.

[^board-sound-336]: Under the International Standard Atmosphere at sea level ($15^\circ\text{C}$), the speed of sound in dry air is $v = \sqrt{1.40 \times 287 \times 288.15} = 340.3\ \text{m/s}$ ($1116\ \text{ft/s}$). Some older Philippine ME board reviewers quote $336\ \text{m/s}$ ($\approx 1100\ \text{ft/s}$, which corresponds to $\approx 8^\circ\text{C}$). Match the problem's stated temperature via $v = 331.3 + 0.606\,T_C\ \text{m/s}$ whenever a temperature is given, and check options near $340\ \text{m/s}$ vs. $336\ \text{m/s}$ when an unstated "standard" condition is tested.
