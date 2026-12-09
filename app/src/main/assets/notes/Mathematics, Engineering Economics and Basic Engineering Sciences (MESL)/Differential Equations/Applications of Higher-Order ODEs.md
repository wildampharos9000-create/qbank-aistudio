---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Differential Equations
semester: 2nd Year - 1st Semester
topic: "Differential equations"
subtopic:
  - "Higher-order linear equations"
  - "Types, order & solution methods"
concepts:
  - Hooke's law and vertical spring-mass static equilibrium cancellation
  - free undamped mechanical vibration and simple harmonic motion
  - free damped vibration (overdamped, critically damped, underdamped)
  - damping ratio, critical damping coefficient, quasi-period, and logarithmic decrement
  - forced mechanical vibration, transient response, and steady-state response
  - beats, pure resonance, dynamic magnification factor, and practical resonance
  - series and parallel RLC circuits via Kirchhoff's laws
  - force-voltage and force-current electromechanical analogies
  - Euler-Bernoulli elastic curve equation for beam deflection
  - two-point boundary value problems and Euler column buckling eigenvalues
  - simple pendulum and physical pendulum small-angle linearization
sources:
  - "Kohler & Johnson, Elementary Differential Equations with Boundary Value Problems (2nd ed.), Sec. 3.6 (book pp. 142-153, PDF pp. 159-170), Sec. 3.10 (book pp. 174-187, PDF pp. 191-204), Ch. 3 Projects 3-4 (book pp. 209-211, PDF pp. 226-228), Sec. 6.1 (book pp. 393-397, PDF pp. 410-414)"
  - "Differential Equations 2 Take Home Problems, Day 15 (item 35, p. 2)"
status: unread
board-subject: MESL
tags:
  - differential-equations
  - applications-of-higher-order-odes
  - mechanical-vibrations
  - resonance
  - rlc-circuits
  - beam-deflection
  - column-buckling
  - pendulum
  - reading-pack
needs:
  - "[[Higher-Order Linear ODEs]]"
---

# Applications of Higher-Order ODEs

> [!abstract] Overview
> - **Section 1 (Unforced undamped mechanical vibrations):** Hooke's law, why static weight cancels out in vertical spring-mass systems, natural frequency $\omega_0 = \sqrt{k/m} = \sqrt{g/\ell}$, and amplitude-phase form (Worked Example 1).
> - **Section 2 (Free damped vibrations):** viscous dashpot modeling, critical damping $\gamma_c = 2\sqrt{mk}$, damping ratio $\zeta$, the three damping regimes (overdamped, critically damped, underdamped), quasi-period $T_d$, and logarithmic decrement (Worked Examples 2 and 3).
> - **Section 3 (Forced mechanical vibrations, beats, and resonance):** transient vs. steady-state decomposition, undamped beats and pure resonance, dynamic magnification factor $M(r)$, phase lag $\phi(r)$, and practical resonance threshold $\zeta < 1/\sqrt{2}$ (Worked Examples 4 and 5).
> - **Section 4 (Electrical systems: RLC circuits and electromechanical analogies):** series RLC loops via KVL, parallel RLC nodes via KCL, electrical resonance and impedance, and force-voltage / force-current analogy tables (Worked Example 6).
> - **Section 5 (Structural mechanics: beam deflection and column buckling):** Euler-Bernoulli beam equation $EI y^{(4)} = w(x)$ with boundary conditions, two-point boundary value problems, and Euler critical buckling load $P_{\text{cr}} = \pi^2 EI / (KL)^2$ as an eigenvalue problem (Worked Examples 7 and 8).
> - **Section 6 (Dynamics: simple and physical pendulums):** rotational equation of motion, small-angle linearization $\sin\theta \approx \theta$, equivalent length $l_{\text{eq}} = I_O / (md)$, and exact nonlinear period error bounds (Worked Example 9).
> - **Practice and reference tools:** 7 folded self-checks (Section 7), the Board-Exam Solving Guide (Under 3 Minutes), Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index). Deeper vibration diagnostics live in [[Vibrations]], structural bending and column design tables in [[Deflection of Beams]] and [[Columns and Struts]], and transform methods for piecewise or impulsive forcing in [[Laplace Transforms]].

**Sources.** Werner E. Kohler and Lee W. Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed., Addison-Wesley), Section 3.6 (book pp. 142-153), Section 3.10 (book pp. 174-187), Chapter 3 Projects 3 and 4 (book pp. 209-211), and Section 6.1 (book pp. 393-397), cited by section and book page as *(Kohler & Johnson Sec. 3.6, p. 144)*; and Differential Equations 2 Take Home Problems, Day 15 (item 35, p. 2), cited as *(Day 15 DE 2 Take Home Problems, item 35)*. Standard undergraduate engineering mechanics and vibrations theory supplies dimensionless damping ratio $\zeta$, logarithmic decrement, practical resonance peak relations, static beam boundary tables, Euler buckling effective-length factors $K$, and physical pendulum formulas.

**How to read this pack.** Every application in this pack translates a physical law (Newton's second law, Kirchhoff's laws, elastic beam bending, or rotational equilibrium) into a second-order or fourth-order linear ODE solved by the tools in [[Higher-Order Linear ODEs]]. Sections 1 through 3 build the single-degree-of-freedom vibration model step by step from undamped to damped to forced motion. Section 4 shows that RLC circuits obey the exact same ODE with renamed coefficients. Sections 5 and 6 shift to spatial boundary value problems in structures and linearized rotational dynamics.

**Assumed background.** Characteristic equations, amplitude-phase conversion, undetermined coefficients, and the $y = y_c + y_p$ decomposition from [[Higher-Order Linear ODEs]]; basic Newtonian mechanics and rotational inertia from [[Newton's Laws of Motion and Particle Dynamics]] and [[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]]; and basic circuit laws from [[Electrical fundamentals & circuits]].

## 1. Unforced mechanical vibrations and simple harmonic motion

### 1.1 Physical setup and why gravity cancels out

Consider a rigid mass $m$ suspended vertically from a fixed ceiling by a helical steel spring of unstretched length $L_0$ and stiffness $k$. Before any oscillation starts, hanging the mass stretches the spring downward by a static elongation $\ell$ until the upward spring pull balances the downward weight $mg$ *(Kohler & Johnson Sec. 3.6, pp. 142-144)*.

At that static equilibrium position, the net force is zero:

$$mg - k\ell = 0 \implies k = \frac{mg}{\ell} = \frac{W}{\ell}$$

Now define the displacement coordinate $y(t)$ measured from the **static equilibrium position**, taking the **downward direction as positive** *(Kohler & Johnson Sec. 3.6, p. 143)*. When the mass moves to position $y(t)$, the total stretch of the spring from its unstretched length is $\ell + y$. By Hooke's law, the upward restoring force is $k(\ell + y)$. Applying Newton's second law ($\sum F = m y''$) with downward positive gives:

$$m y'' = mg - k(\ell + y) = (mg - k\ell) - ky$$

Because $mg - k\ell = 0$ at static equilibrium, **gravity disappears from the equation of motion**. The remaining ODE is identical to that of a horizontal spring-mass system on a frictionless surface:

$$m y'' + k y = 0$$

![[aho-01-spring-mass-equilibrium.webp|560]]
*Vertical spring-mass-dashpot geometry showing unstretched length $L_0$, static equilibrium stretch $\ell$, dynamic displacement $y(t)$ measured downward from equilibrium, and the free-body diagram. Adapted from Kohler & Johnson Sec. 3.6, Figs. 3.7-3.9, pp. 142-144.*

> [!info] Hooke's law and spring constant $k$
> **Hooke's law** states that within the linear elastic range of a spring, the restoring force is proportional to the elongation or compression from its natural unstretched length: $F_s = -k \Delta x$.
>
> The **spring constant** (stiffness) $k$ is the force required per unit deflection. In vertical suspension, $k = W/\ell$ where $W = mg$ is the suspended weight and $\ell$ is the static stretch.
>
> Formula: $k = \dfrac{F}{\Delta x} = \dfrac{mg}{\ell}$
>
> Units: $\text{N/m}$ (SI) or $\text{lb/ft}$ (US customary; convert $\text{lb/in.}$ by multiplying by $12$)
>
> Example: an $8\ \text{lb}$ weight stretching a spring $6\ \text{in.} = 0.5\ \text{ft}$ gives $k = 8/0.5 = 16\ \text{lb/ft}$.
>
> *(Kohler & Johnson Sec. 3.6, pp. 143, 149-150)*

> [!tip] Quick fact
> In US customary units, weight $W$ is given in pounds ($\text{lb}$), never mass. Always compute mass as $m = W/g$ with $g = 32\ \text{ft/s}^2$ (giving slugs, where $1\ \text{slug} = 1\ \text{lb}\cdot\text{s}^2/\text{ft}$), and convert all lengths from inches to feet before writing $m y'' + k y = 0$.

### 1.2 Free undamped motion (simple harmonic motion)

Dividing $m y'' + k y = 0$ by $m$ yields the standard simple harmonic oscillator equation *(Kohler & Johnson Sec. 3.6, pp. 145, 148)*:

$$y'' + \omega_0^2 y = 0, \qquad \omega_0 = \sqrt{\frac{k}{m}} = \sqrt{\frac{g}{\ell}}$$

The identity $\omega_0 = \sqrt{g/\ell}$ follows directly from $k/m = (mg/\ell)/m = g/\ell$. Notice that if a problem gives only the static stretch $\ell$ of a vertical spring, you can find the natural frequency immediately without knowing $m$ or $k$.

From [[Higher-Order Linear ODEs]] Section 2.2, the characteristic equation $r^2 + \omega_0^2 = 0$ has pure imaginary roots $r = \pm i\omega_0$, giving the general solution:

$$y(t) = c_1 \cos(\omega_0 t) + c_2 \sin(\omega_0 t)$$

With initial conditions $y(0) = y_0$ and $y'(0) = v_0$, evaluating at $t = 0$ gives $c_1 = y_0$ and $c_2 = v_0 / \omega_0$. Converting to **amplitude-phase form** ([[Higher-Order Linear ODEs]] Section 2.2) reveals the maximum excursion and timing directly *(Kohler & Johnson Sec. 3.6, pp. 147-148)*:

$$y(t) = R \cos(\omega_0 t - \delta), \qquad R = \sqrt{c_1^2 + c_2^2}, \qquad \cos\delta = \frac{c_1}{R}, \quad \sin\delta = \frac{c_2}{R}$$

The key periodic parameters of undamped motion are:
- **Natural circular (radian) frequency:** $\omega_0 = \sqrt{k/m}$ in $\text{rad/s}$.
- **Natural period:** $T_0 = \dfrac{2\pi}{\omega_0} = 2\pi\sqrt{\dfrac{m}{k}} = 2\pi\sqrt{\dfrac{\ell}{g}}$ in $\text{s}$.
- **Natural cyclic frequency:** $f_0 = \dfrac{1}{T_0} = \dfrac{\omega_0}{2\pi}$ in $\text{Hz}$ ($\text{cycles/s}$).

> [!tip] Quick fact
> Increasing mass $m$ lowers the natural frequency ($\omega_0 \propto m^{-1/2}$), while increasing stiffness $k$ raises it ($\omega_0 \propto k^{1/2}$). For a vertical spring, doubling the static stretch $\ell$ increases the period by $\sqrt{2}$.

> [!example] Worked Example 1. Free undamped spring-mass motion (US customary and SI)
> **(a)** A block weighing $8\ \text{lb}$ is attached to the end of a vertical spring, stretching it $6\ \text{in.}$ beyond its natural length. The block is then pulled down $3\ \text{in.}$ below equilibrium and released from rest. Determine the displacement $y(t)$, natural frequency, and period, assuming no damping or external force. *(Kohler & Johnson Sec. 3.6, Example 1, pp. 149-150)*
>
> **(b)** A $3\ \text{kg}$ mass is attached to a spring with $k = 300\ \text{N/m}$. At $t = 0$, the mass is pulled down $10\ \text{cm}$ from equilibrium and released with a downward velocity of $100\ \text{cm/s}$. Find $y(t)$ in amplitude-phase form, the maximum downward displacement, and the first positive time $t > 0$ at which it occurs. *(Kohler & Johnson Sec. 3.6, Exercise 3, p. 151)*
>
> **Basis:** Downward displacement positive from static equilibrium; $g = 32\ \text{ft/s}^2$ for part (a); consistent SI units ($\text{m}$, $\text{s}$, $\text{kg}$, $\text{N}$) for part (b).
>
> **Part (a): Mass, stiffness, and IVP**
> Convert lengths to feet: $\ell = 6\ \text{in.} = \dfrac{6}{12}\ \text{ft} = 0.5\ \text{ft}$ and $y(0) = 3\ \text{in.} = 0.25\ \text{ft}$.
> $$m = \frac{W}{g} = \frac{8\ \text{lb}}{32\ \text{ft/s}^2} = \frac{1}{4}\ \text{slug}$$
> $$k = \frac{W}{\ell} = \frac{8\ \text{lb}}{0.5\ \text{ft}} = 16\ \text{lb/ft}$$
> The governing IVP is:
> $$\frac{1}{4} y'' + 16 y = 0 \implies y'' + 64 y = 0, \qquad y(0) = \frac{1}{4}\ \text{ft}, \quad y'(0) = 0$$
>
> **Part (a): Solution and frequency parameters**
> The characteristic equation $r^2 + 64 = 0$ gives $r = \pm 8i$, so $\omega_0 = 8\ \text{rad/s}$ and $y(t) = c_1 \cos 8t + c_2 \sin 8t$.
> Applying $y(0) = \frac{1}{4}$ gives $c_1 = \frac{1}{4}$.
> Differentiating gives $y'(t) = -8 c_1 \sin 8t + 8 c_2 \cos 8t$; applying $y'(0) = 0$ gives $c_2 = 0$.
> $$T_0 = \frac{2\pi}{\omega_0} = \frac{2\pi}{8\ \text{rad/s}} = \frac{\pi}{4}\ \text{s} \approx 0.7854\ \text{s}, \qquad f_0 = \frac{1}{T_0} = \frac{4}{\pi}\ \text{Hz} \approx 1.2732\ \text{Hz}$$
>
> **Part (b): SI IVP and general solution**
> Convert initial conditions to meters: $y(0) = 0.10\ \text{m}$, $y'(0) = 1.00\ \text{m/s}$.
> $$\omega_0 = \sqrt{\frac{k}{m}} = \sqrt{\frac{300\ \text{N/m}}{3\ \text{kg}}} = \sqrt{100\ \text{s}^{-2}} = 10\ \text{rad/s}$$
> With $y(t) = c_1 \cos 10t + c_2 \sin 10t$:
> $$c_1 = y(0) = 0.10\ \text{m}, \qquad c_2 = \frac{y'(0)}{\omega_0} = \frac{1.00\ \text{m/s}}{10\ \text{rad/s}} = 0.10\ \text{m}$$
>
> **Part (b): Amplitude-phase form and first maximum**
> $$R = \sqrt{c_1^2 + c_2^2} = \sqrt{(0.10)^2 + (0.10)^2} = 0.10\sqrt{2}\ \text{m} \approx 0.1414\ \text{m}\ (14.14\ \text{cm})$$
> Since $c_1 > 0$ and $c_2 > 0$, $\delta$ lies in Quadrant I:
> $$\delta = \arctan\left(\frac{0.10}{0.10}\right) = \frac{\pi}{4}\ \text{rad}$$
> Thus $y(t) = 0.10\sqrt{2}\cos\left(10t - \frac{\pi}{4}\right)\ \text{m}$. The first maximum downward displacement occurs when $\cos\left(10t - \frac{\pi}{4}\right) = 1$, so $10t - \frac{\pi}{4} = 0$:
> $$t_{\max} = \frac{\pi}{40}\ \text{s} \approx 0.07854\ \text{s}$$
>
> > [!success] Answer
> > **(a)** $y(t) = \dfrac{1}{4}\cos(8t)\ \text{ft}$, with $\omega_0 = 8\ \text{rad/s}$, $f_0 = 1.273\ \text{Hz}$, and $T_0 = 0.7854\ \text{s}$.
> > **(b)** $y(t) = 0.1414\cos\left(10t - \dfrac{\pi}{4}\right)\ \text{m}$; maximum downward displacement $R = 14.14\ \text{cm}$ at $t_{\max} = 0.07854\ \text{s}$.

## 2. Free damped mechanical vibrations

### 2.1 Viscous damping and the damping ratio

Real mechanical systems dissipate energy through fluid drag, shock absorbers (dashpots), or internal friction. The standard linear model is **viscous damping**, where a piston moving through oil generates a resistive force proportional to velocity and opposite to the direction of motion: $F_d = -\gamma y'$ *(Kohler & Johnson Sec. 3.6, p. 144)*. In mechanical engineering vibration courses ([[Vibrations]]), the damping coefficient is commonly written $c$ instead of $\gamma$; both denote the same constant with units of $\text{N}\cdot\text{s/m}$ (or $\text{lb}\cdot\text{s/ft}$).

Adding $-\gamma y'$ to Newton's second law yields the free damped vibration ODE *(Kohler & Johnson Sec. 3.6, p. 145)*:

$$m y'' + \gamma y' + k y = 0$$

Dividing by $m$ gives two widely used monic parameterizations:

$$y'' + 2\delta y' + \omega_0^2 y = 0 \qquad \text{or} \qquad y'' + 2\zeta\omega_0 y' + \omega_0^2 y = 0$$

where $\delta = \dfrac{\gamma}{2m} = \zeta\omega_0$ is the decay rate (in $\text{s}^{-1}$), $\omega_0 = \sqrt{k/m}$ is the undamped natural frequency, and $\zeta$ is the dimensionless damping ratio.

> [!info] Critical damping coefficient $\gamma_c$ and damping ratio $\zeta$
> The **critical damping coefficient** $\gamma_c$ is the exact damping value that sets the characteristic discriminant $\Delta = \gamma^2 - 4mk$ to zero. It separates non-oscillatory decay from oscillatory decay.
>
> The **damping ratio** $\zeta$ is the dimensionless ratio of actual damping to critical damping. It fixes the qualitative response shape independently of mass and stiffness scale.
>
> Formula: $\gamma_c = 2\sqrt{mk} = 2m\omega_0$, $\qquad \zeta = \dfrac{\gamma}{\gamma_c} = \dfrac{\gamma}{2\sqrt{mk}} = \dfrac{\gamma}{2m\omega_0}$
>
> Units: $\gamma_c$ in $\text{N}\cdot\text{s/m}$ ($\text{lb}\cdot\text{s/ft}$); $\zeta$ is dimensionless.
>
> Example: for $m = 2\ \text{kg}$ and $k = 50\ \text{N/m}$, $\gamma_c = 2\sqrt{2(50)} = 20\ \text{N}\cdot\text{s/m}$; a damper with $\gamma = 4\ \text{N}\cdot\text{s/m}$ has $\zeta = 4/20 = 0.20$.

### 2.2 The three free damping regimes

The characteristic equation $m r^2 + \gamma r + k = 0$ has roots:

$$r_{1,2} = \frac{-\gamma \pm \sqrt{\gamma^2 - 4mk}}{2m} = -\zeta\omega_0 \pm \omega_0\sqrt{\zeta^2 - 1}$$

Because $m, \gamma, k > 0$, every root has a strictly negative real part whenever $\gamma > 0$, so $y(t) \to 0$ as $t \to \infty$ in all damped cases *(Kohler & Johnson Sec. 3.6, pp. 145-146)*. The sign of the discriminant $\Delta = \gamma^2 - 4mk$ (equivalently, $\zeta$ relative to $1$) produces three physical regimes that correspond directly to the three root cases in [[Higher-Order Linear ODEs]] Section 2.2:

| Regime | Condition | Characteristic roots | General solution $y(t)$ | Physical motion |
|---|---|---|---|---|
| **Overdamped** | $\gamma^2 > 4mk$ ($\zeta > 1$) | Two distinct negative real roots $r_1, r_2 < 0$ | $c_1 e^{r_1 t} + c_2 e^{r_2 t}$ | Sluggish return to equilibrium; crosses $y = 0$ at most once |
| **Critically damped** | $\gamma^2 = 4mk$ ($\zeta = 1$) | Repeated real root $r = -\omega_0 = -\dfrac{\gamma}{2m}$ | $(c_1 + c_2 t) e^{-\omega_0 t}$ | Fastest return to rest without oscillation; crosses $y = 0$ at most once |
| **Underdamped** | $\gamma^2 < 4mk$ ($0 < \zeta < 1$) | Complex conjugates $-\zeta\omega_0 \pm i\omega_d$ | $e^{-\zeta\omega_0 t}(c_1 \cos\omega_d t + c_2 \sin\omega_d t)$ | Decaying oscillation inside $\pm R e^{-\zeta\omega_0 t}$ |

![[aho-02-free-damping-regimes.webp|560]]
*Computed free vibration trajectories for $m = 2\ \text{kg}$, $k = 50\ \text{N/m}$ ($\omega_0 = 5\ \text{rad/s}$), $y(0) = 0.12\ \text{m}$, and $y'(0) = 0$ across undamped, underdamped, critically damped, and overdamped cases.*

In the **underdamped** regime ($0 < \zeta < 1$), three quantities govern engineering measurements *(Kohler & Johnson Sec. 3.6, pp. 148-149)*:
- **Damped (quasi-) circular frequency:** $\omega_d = \dfrac{\sqrt{4mk - \gamma^2}}{2m} = \omega_0\sqrt{1 - \zeta^2} < \omega_0$. Adding damping always slows the oscillation down.
- **Quasi-period:** $T_d = \dfrac{2\pi}{\omega_d} = \dfrac{T_0}{\sqrt{1 - \zeta^2}} > T_0$. This is the constant time interval between consecutive positive peaks (or every second zero crossing), even though the motion is not strictly periodic because the amplitude decays.
- **Logarithmic decrement:** $\delta_{\text{log}} = \ln\left(\dfrac{y(t)}{y(t + T_d)}\right) = \zeta\omega_0 T_d = \dfrac{2\pi\zeta}{\sqrt{1 - \zeta^2}}$. For $n$ full cycles between measured peaks $y_0$ and $y_n$, $\delta_{\text{log}} = \dfrac{1}{n}\ln\left(\dfrac{y_0}{y_n}\right)$. Inverting this gives the experimental damping ratio directly from an oscilloscope or accelerometer trace:

$$\zeta = \frac{\delta_{\text{log}}}{\sqrt{4\pi^2 + \delta_{\text{log}}^2}}$$

> [!tip] Quick fact
> An overdamped or critically damped system can still cross equilibrium **once** if given a sufficiently large initial velocity directed back toward $y = 0$ (so that $c_1$ and $c_2$ have opposite signs). It cannot cross equilibrium twice.

> [!example] Worked Example 2. Free underdamped motion and board IVP
> **(a)** Add viscous damping $\gamma = 1\ \text{lb}\cdot\text{s/ft}$ to the spring-mass system of Worked Example 1(a) ($m = \frac{1}{4}\ \text{slug}$, $k = 16\ \text{lb/ft}$, $y(0) = \frac{1}{4}\ \text{ft}$, $y'(0) = 0$). Determine $y(t)$, the damping ratio $\zeta$, the quasi-period $T_d$, and the logarithmic decrement $\delta_{\text{log}}$. *(Kohler & Johnson Sec. 3.6, Example 2, p. 150)*
>
> **(b)** The free oscillation of a factory machine is governed by $x'' + 2x' + 2x = 0$ with $x(0) = 0$ and $x'(0) = 1$. Find $x(t)$ and its damping ratio $\zeta$. *(Day 15 DE 2 Take Home Problems, item 35)*
>
> **Basis:** Standard viscous damping model $m y'' + \gamma y' + k y = 0$.
>
> **Part (a): Governing IVP and damping ratio**
> $$\frac{1}{4} y'' + (1) y' + 16 y = 0 \implies y'' + 4 y' + 64 y = 0, \qquad y(0) = \frac{1}{4}\ \text{ft}, \quad y'(0) = 0$$
> $$\gamma_c = 2\sqrt{mk} = 2\sqrt{\left(\frac{1}{4}\ \text{slug}\right)(16\ \text{lb/ft})} = 4\ \text{lb}\cdot\text{s/ft}$$
> $$\zeta = \frac{\gamma}{\gamma_c} = \frac{1\ \text{lb}\cdot\text{s/ft}}{4\ \text{lb}\cdot\text{s/ft}} = 0.25 < 1 \quad (\text{underdamped})$$
>
> **Part (a): Characteristic roots and IVP constants**
> Solving $r^2 + 4r + 64 = 0$ gives:
> $$r = \frac{-4 \pm \sqrt{16 - 256}}{2} = -2 \pm 2\sqrt{15}\,i$$
> So $\alpha = -2\ \text{s}^{-1}$ and $\omega_d = 2\sqrt{15} \approx 7.7460\ \text{rad/s}$ (slower than $\omega_0 = 8\ \text{rad/s}$).
> $$y(t) = e^{-2t}\left[c_1 \cos(2\sqrt{15}\,t) + c_2 \sin(2\sqrt{15}\,t)\right]$$
> At $t = 0$: $y(0) = c_1 = \frac{1}{4}\ \text{ft}$.
> Differentiating at $t = 0$: $y'(0) = -2 c_1 + 2\sqrt{15}\,c_2 = 0 \implies c_2 = \dfrac{2(1/4)}{2\sqrt{15}} = \dfrac{1}{4\sqrt{15}}\ \text{ft}$.
> $$y(t) = \frac{1}{4} e^{-2t}\left[\cos(2\sqrt{15}\,t) + \frac{1}{\sqrt{15}}\sin(2\sqrt{15}\,t)\right]\ \text{ft}$$
>
> **Part (a): Quasi-period and logarithmic decrement**
> $$T_d = \frac{2\pi}{\omega_d} = \frac{2\pi}{2\sqrt{15}\ \text{rad/s}} = \frac{\pi}{\sqrt{15}}\ \text{s} \approx 0.8112\ \text{s}$$
> $$\delta_{\text{log}} = \frac{2\pi\zeta}{\sqrt{1 - \zeta^2}} = \frac{2\pi(0.25)}{\sqrt{1 - 0.0625}} = \frac{2\pi}{\sqrt{15}} \approx 1.6223$$
>
> **Part (b): Factory machine oscillation**
> Characteristic equation $r^2 + 2r + 2 = 0$ gives $r = -1 \pm i$, so $\omega_0 = \sqrt{2}\ \text{rad/s}$, $\omega_d = 1\ \text{rad/s}$, and $\zeta = \dfrac{2}{2\sqrt{2}} = \dfrac{1}{\sqrt{2}} \approx 0.7071$.
> $$x(t) = e^{-t}(c_1 \cos t + c_2 \sin t)$$
> Applying $x(0) = 0$ gives $c_1 = 0$. Then $x'(t) = c_2 e^{-t}(\cos t - \sin t)$, so $x'(0) = c_2 = 1$.
>
> > [!success] Answer
> > **(a)** $y(t) = \dfrac{1}{4}e^{-2t}\left[\cos(2\sqrt{15}\,t) + \dfrac{1}{\sqrt{15}}\sin(2\sqrt{15}\,t)\right]\ \text{ft}$; $\zeta = 0.25$, $T_d = 0.8112\ \text{s}$, $\delta_{\text{log}} = 1.622$.
> > **(b)** $x(t) = e^{-t}\sin t$ (Choice C in Day 15 Take Home item 35), with $\zeta = 1/\sqrt{2} \approx 0.7071$.

> [!example] Worked Example 3. Critical damping design and overdamped equilibrium-crossing check
> A $2\ \text{kg}$ instrument carriage is mounted on a spring of stiffness $k = 50\ \text{N/m}$. It is displaced to $y(0) = 0.12\ \text{m}$ and struck toward equilibrium with initial velocity $y'(0) = -1.0\ \text{m/s}$.
> **(a)** Find the critical damping coefficient $\gamma_c$, solve the critically damped IVP, and determine whether the carriage overshoots $y = 0$ (and if so, the crossing time and peak overshoot).
> **(b)** Increase damping to $\gamma = 25\ \text{N}\cdot\text{s/m}$ (overdamped) with the same initial conditions. Solve for $y(t)$ and determine whether it still crosses $y = 0$.
>
> **Basis:** Standard SI units ($\text{kg}$, $\text{N/m}$, $\text{N}\cdot\text{s/m}$, $\text{m}$, $\text{s}$); downward positive.
>
> **Part (a): Critical damping coefficient and IVP**
> $$\gamma_c = 2\sqrt{mk} = 2\sqrt{(2\ \text{kg})(50\ \text{N/m})} = 20\ \text{N}\cdot\text{s/m}, \qquad \omega_0 = \sqrt{\frac{50}{2}} = 5\ \text{rad/s}$$
> The critically damped ODE is $2 y'' + 20 y' + 50 y = 0 \implies y'' + 10 y' + 25 y = 0$, with repeated root $r = -5$:
> $$y(t) = (c_1 + c_2 t)e^{-5t}$$
> Applying $y(0) = 0.12\ \text{m}$ gives $c_1 = 0.12\ \text{m}$.
> Differentiating gives $y'(t) = [c_2 - 5(c_1 + c_2 t)]e^{-5t}$. At $t = 0$:
> $$c_2 - 5(0.12) = -1.0 \implies c_2 = -1.0 + 0.60 = -0.40\ \text{m/s}$$
> Thus $y(t) = (0.12 - 0.40 t)e^{-5t}\ \text{m}$.
>
> **Part (a): Equilibrium crossing and maximum overshoot**
> Setting $y(t) = 0$ gives $0.12 - 0.40 t = 0 \implies t_0 = \dfrac{0.12}{0.40} = 0.30\ \text{s}$.
> Setting $y'(t) = (-1.0 + 2.0 t)e^{-5t} = 0$ gives $t_{\min} = 0.50\ \text{s}$:
> $$y(0.50) = [0.12 - 0.40(0.50)]e^{-5(0.50)} = (-0.08)e^{-2.5} \approx -0.00657\ \text{m}\ (-6.57\ \text{mm})$$
>
> **Part (b): Overdamped IVP ($\gamma = 25\ \text{N}\cdot\text{s/m}$)**
> Here $\zeta = 25/20 = 1.25 > 1$, and $2r^2 + 25r + 50 = (2r + 5)(r + 10) = 0$ gives $r_1 = -2.5\ \text{s}^{-1}$ and $r_2 = -10\ \text{s}^{-1}$:
> $$y(t) = c_1 e^{-2.5t} + c_2 e^{-10t}$$
> Initial conditions yield the linear system $c_1 + c_2 = 0.12$ and $-2.5 c_1 - 10 c_2 = -1.0$.
> Multiplying the first equation by $2.5$ and adding to the second gives $-7.5 c_2 = -0.70$, so:
> $$c_2 = \frac{0.70}{7.5} = \frac{7}{75}\ \text{m} \approx 0.09333\ \text{m}, \qquad c_1 = 0.12 - \frac{7}{75} = \frac{2}{75}\ \text{m} \approx 0.02667\ \text{m}$$
> Because both $c_1 > 0$ and $c_2 > 0$ and exponentials are strictly positive, $y(t) > 0$ for all $t \ge 0$; the carriage never crosses equilibrium.
>
> > [!success] Answer
> > **(a)** $\gamma_c = 20\ \text{N}\cdot\text{s/m}$; $y(t) = (0.12 - 0.40 t)e^{-5t}\ \text{m}$. It crosses $y = 0$ once at $t = 0.30\ \text{s}$ and reaches a peak overshoot of $-6.57\ \text{mm}$ at $t = 0.50\ \text{s}$.
> > **(b)** $y(t) = \dfrac{2}{75}e^{-2.5t} + \dfrac{7}{75}e^{-10t}\ \text{m}$; no equilibrium crossing occurs.

## 3. Forced mechanical vibrations and resonance

### 3.1 Governing equation and transient vs. steady-state decomposition

When an external time-varying force $f(t)$ acts on the mass (such as a rotating unbalanced rotor or a vibrating support), Newton's second law becomes the nonhomogeneous second-order linear ODE *(Kohler & Johnson Sec. 3.10, pp. 174-175)*:

$$m y'' + \gamma y' + k y = f(t)$$

For harmonic forcing $f(t) = F_0 \cos(\omega_1 t)$, dividing by $m$ gives the standard monic form with $F = F_0/m$ and $\delta = \gamma/(2m) = \zeta\omega_0$:

$$y'' + 2\delta y' + \omega_0^2 y = F \cos(\omega_1 t)$$

By [[Higher-Order Linear ODEs]] Section 3.1, the general solution splits into $y(t) = y_c(t) + y_p(t)$. In a damped physical system ($\gamma > 0$), these two mathematical pieces carry distinct physical roles *(Kohler & Johnson Sec. 3.10, pp. 180-181)*:
- **Transient response $y_c(t)$:** the complementary solution determined by the initial conditions $y(0), y'(0)$. Because every characteristic root has a negative real part when $\gamma > 0$, $y_c(t) \to 0$ exponentially as $t \to \infty$.
- **Steady-state response $y_p(t)$:** the particular solution oscillating at the **forcing frequency** $\omega_1$. After the transient dies out, the system vibrates at $\omega_1$ regardless of its initial conditions.

### 3.2 Undamped forced motion: beats and pure resonance

Setting $\gamma = 0$ isolates two distinct phenomena driven by the forcing frequency $\omega_1$ relative to the natural frequency $\omega_0$. Consider a mass starting from rest ($y(0) = 0$, $y'(0) = 0$) under $y'' + \omega_0^2 y = F \cos(\omega_1 t)$ *(Kohler & Johnson Sec. 3.10, pp. 175-179)*:

1. **Nonresonant forcing ($\omega_1 \neq \omega_0$) and beats:** Undetermined coefficients gives $y_p(t) = \dfrac{F}{\omega_0^2 - \omega_1^2}\cos(\omega_1 t)$. Imposing $y(0) = y'(0) = 0$ produces:
   $$y(t) = \frac{F}{\omega_1^2 - \omega_0^2}\big[\cos(\omega_0 t) - \cos(\omega_1 t)\big]$$
   Applying the sum-to-product identity with average frequency $\bar{\omega} = \dfrac{\omega_1 + \omega_0}{2}$ and difference (modulation) half-frequency $\beta = \dfrac{\omega_1 - \omega_0}{2}$ rewrites the motion as *(Kohler & Johnson Sec. 3.10, p. 177)*:
   $$y(t) = \left(\frac{F}{2\bar{\omega}\beta}\sin(\beta t)\right)\sin(\bar{\omega} t)$$
   When $\omega_1$ is close to $\omega_0$ ($|\beta| \ll \bar{\omega}$), the rapid oscillation $\sin(\bar{\omega} t)$ sits inside a slowly pulsing envelope $\pm \dfrac{F}{2\bar{\omega}\beta}\sin(\beta t)$. This periodic swelling and fading of amplitude is **beats**. The beat period (time between consecutive zero-amplitude nodes of the envelope) is $T_{\text{beat}} = \dfrac{\pi}{|\beta|} = \dfrac{2\pi}{|\omega_1 - \omega_0|}$.

2. **Pure resonance ($\omega_1 = \omega_0$):** When the forcing frequency matches the natural frequency exactly, $\cos(\omega_0 t)$ already solves the homogeneous equation. By the duplication rule of [[Higher-Order Linear ODEs]] Section 3.2, the particular solution multiplies by $t$, giving *(Kohler & Johnson Sec. 3.10, p. 178)*:
   $$y(t) = \frac{F}{2\omega_0} t \sin(\omega_0 t)$$
   The forcing pushes in phase with the mass's velocity on every cycle, feeding energy continuously so the oscillation amplitude grows linearly without bound until Hooke's law breaks down or the structure fails.

![[aho-03-beats-and-resonance.webp|560]]
*Undamped forced beats (a), pure resonance with linear envelope growth (b), and damped forced excitation at $\omega_1 = \omega_0$ approaching a finite steady-state amplitude (c). Computed from Kohler & Johnson Sec. 3.10, Examples 1-2 and Fig. 3.16, pp. 176-180.*

### 3.3 Damped forced motion and practical resonance

When damping is present ($\gamma > 0$), pure unbounded resonance cannot occur *(Kohler & Johnson Sec. 3.10, pp. 179-181)*. Substituting $y_p(t) = A\cos(\omega_1 t) + B\sin(\omega_1 t)$ into $m y'' + \gamma y' + k y = F_0\cos(\omega_1 t)$ yields the steady-state response in amplitude-phase form:

$$y_p(t) = R_{\text{ss}} \cos(\omega_1 t - \phi)$$

where the steady-state amplitude $R_{\text{ss}}$ and phase lag $\phi \in (0, \pi)$ are:

$$R_{\text{ss}}(\omega_1) = \frac{F_0}{\sqrt{(k - m\omega_1^2)^2 + (\gamma\omega_1)^2}}, \qquad \phi(\omega_1) = \text{atan2}\big(\gamma\omega_1,\; k - m\omega_1^2\big)$$

Dividing numerator and denominator by $k$ introduces the **static deflection** $y_{\text{st}} = F_0/k$ and the dimensionless **frequency ratio** $r = \omega_1/\omega_0$:

$$M(r) = \frac{R_{\text{ss}}}{F_0/k} = \frac{1}{\sqrt{(1 - r^2)^2 + (2\zeta r)^2}}, \qquad \tan\phi = \frac{2\zeta r}{1 - r^2}$$

> [!info] Dynamic magnification factor $M(r)$ and practical resonance
> The **dynamic magnification factor** $M(r)$ is the ratio of steady-state dynamic amplitude $R_{\text{ss}}$ to the static deflection $F_0/k$ that a constant force $F_0$ would produce.
>
> **Practical resonance** occurs at the forcing frequency $\omega_r$ that maximizes $R_{\text{ss}}(\omega_1)$ (equivalently minimizes $g(r) = (1 - r^2)^2 + (2\zeta r)^2$). Differentiating $g(r)$ with respect to $r^2$ gives $r_{\text{peak}}^2 = 1 - 2\zeta^2$.
>
> Formula: $\omega_r = \omega_0\sqrt{1 - 2\zeta^2}$ (exists only for $0 < \zeta < \dfrac{1}{\sqrt{2}} \approx 0.7071$), with $M_{\max} = \dfrac{1}{2\zeta\sqrt{1 - \zeta^2}}$
>
> Units: $M(r)$ and $r$ are dimensionless; $\omega_r$ in $\text{rad/s}$.

Notice the strict ordering of the three characteristic frequencies for any lightly damped oscillator ($0 < \zeta < 1/\sqrt{2}$):

$$\omega_r = \omega_0\sqrt{1 - 2\zeta^2} \;<\; \omega_d = \omega_0\sqrt{1 - \zeta^2} \;<\; \omega_0 = \sqrt{\frac{k}{m}}$$

When $\zeta \ge 1/\sqrt{2}$ (which includes part of the underdamped range, $0.7071 \le \zeta < 1$), $M(r)$ decreases monotonically from $M(0) = 1$ with **no resonant peak at all**. At exact frequency match $r = 1$ ($\omega_1 = \omega_0$), the phase lag is always exactly $\phi = 90^\circ$ ($\pi/2\ \text{rad}$) for every $\zeta > 0$, and $M(1) = \dfrac{1}{2\zeta}$ (the quality factor $Q$).

![[aho-04-magnification-curves.webp|560]]
*Dynamic magnification factor $M(r)$ with resonant peaks marked by circles for $\zeta < 1/\sqrt{2}$ (left), and steady-state phase lag $\phi(r)$ passing through $90^\circ$ at $r = 1$ for all damping ratios (right).*

> [!tip] Quick fact
> At high forcing frequency ($r \gg 1$), $M(r) \approx 1/r^2 \to 0$ and $\phi \to 180^\circ$: the mass moves almost completely out of phase with the driving force, which is the physical principle behind vibration isolation mounts ([[Vibrations]]).

> [!example] Worked Example 4. Undamped beats and pure resonance
> An undamped spring-mass system starting from rest satisfies $y'' + \omega_0^2 y = F \cos(\omega_1 t)$ with $y(0) = 0$, $y'(0) = 0$, and natural frequency $f_0 = 5\ \text{Hz}$ ($\omega_0 = 10\pi\ \text{rad/s}$).
> **(a)** Let the forcing frequency be $f_1 = 6\ \text{Hz}$ ($\omega_1 = 12\pi\ \text{rad/s}$) with $F = 2(\omega_1^2 - \omega_0^2)\ \text{cm/s}^2$. Find $y(t)$ in beat-envelope form, the maximum beat amplitude, and the beat period $T_{\text{beat}}$. *(Kohler & Johnson Sec. 3.10, Example 1, pp. 176-178)*
> **(b)** Now tune the forcing to exact resonance $\omega_1 = \omega_0 = 10\pi\ \text{rad/s}$ with $F = 8\pi\omega_0\ \text{cm/s}^2$. Find $y(t)$ and the oscillation envelope at $t = 2\ \text{s}$. *(Kohler & Johnson Sec. 3.10, Example 2, pp. 178-179)*
>
> **Basis:** Undamped forced oscillator ($\gamma = 0$), length in $\text{cm}$, time in $\text{s}$.
>
> **Part (a): Nonresonant IVP and beat-envelope identity**
> Since $\omega_1 \neq \omega_0$, substituting $y_p = A\cos\omega_1 t$ into $y'' + \omega_0^2 y = F\cos\omega_1 t$ gives $A(\omega_0^2 - \omega_1^2) = F$, so:
> $$y_p(t) = -\frac{F}{\omega_1^2 - \omega_0^2}\cos(\omega_1 t) = -2\cos(12\pi t)\ \text{cm}$$
> Imposing $y(0) = c_1 - 2 = 0$ and $y'(0) = 10\pi c_2 = 0$ yields $c_1 = 2$ and $c_2 = 0$:
> $$y(t) = 2\big[\cos(10\pi t) - \cos(12\pi t)\big]\ \text{cm}$$
> Compute average and half-difference frequencies:
> $$\bar{\omega} = \frac{12\pi + 10\pi}{2} = 11\pi\ \text{rad/s}, \qquad \beta = \frac{12\pi - 10\pi}{2} = \pi\ \text{rad/s}$$
> Using $\cos(\bar{\omega} t - \beta t) - \cos(\bar{\omega} t + \beta t) = 2\sin(\bar{\omega} t)\sin(\beta t)$:
> $$y(t) = 4\sin(\pi t)\sin(11\pi t)\ \text{cm}$$
> The envelope is $\pm 4\sin(\pi t)\ \text{cm}$ (maximum amplitude $4\ \text{cm}$), and the beat period between nodes is:
> $$T_{\text{beat}} = \frac{\pi}{\beta} = \frac{\pi}{\pi\ \text{rad/s}} = 1.00\ \text{s}$$
>
> **Part (b): Pure resonance ($\omega_1 = \omega_0 = 10\pi\ \text{rad/s}$)**
> Using the duplication trial $y_p(t) = A t \cos(\omega_0 t) + B t \sin(\omega_0 t)$ gives $2\omega_0 B = F$ and $-2\omega_0 A = 0$, so $A = 0$ and $B = \dfrac{F}{2\omega_0} = \dfrac{8\pi\omega_0}{2\omega_0} = 4\pi\ \text{cm/s}$.
> Imposing $y(0) = 0$ and $y'(0) = 0$ sets $c_1 = c_2 = 0$:
> $$y(t) = 4\pi t \sin(10\pi t)\ \text{cm}$$
> At $t = 2\ \text{s}$, the linear envelope amplitude is $4\pi(2) = 8\pi \approx 25.13\ \text{cm}$.
>
> > [!success] Answer
> > **(a)** $y(t) = 4\sin(\pi t)\sin(11\pi t)\ \text{cm}$; maximum beat amplitude $4.00\ \text{cm}$; beat period $T_{\text{beat}} = 1.00\ \text{s}$.
> > **(b)** $y(t) = 4\pi t \sin(10\pi t)\ \text{cm}$; envelope amplitude at $t = 2\ \text{s}$ is $25.13\ \text{cm}$.

> [!example] Worked Example 5. Damped forced steady-state amplitude and practical resonance
> A rotating machine of mass $m = 25\ \text{kg}$ rests on elastic mounts with total stiffness $k = 10{,}000\ \text{N/m}$ and viscous damping $\gamma = 200\ \text{N}\cdot\text{s/m}$. An unbalanced rotor applies a vertical harmonic force $f(t) = 120\cos(18t)\ \text{N}$.
> **(a)** Compute the steady-state vibration amplitude $R_{\text{ss}}$ and phase lag $\phi$ at $\omega_1 = 18\ \text{rad/s}$.
> **(b)** Determine whether practical resonance exists, and find the resonant forcing frequency $\omega_r$ and peak steady-state amplitude $R_{\max}$.
>
> **Basis:** Standard SI units; steady-state harmonic response $y_p(t) = R_{\text{ss}}\cos(\omega_1 t - \phi)$.
>
> **Step 1: Natural frequency, damping ratio, and frequency ratio**
> $$\omega_0 = \sqrt{\frac{k}{m}} = \sqrt{\frac{10{,}000\ \text{N/m}}{25\ \text{kg}}} = 20.0\ \text{rad/s}$$
> $$\gamma_c = 2\sqrt{mk} = 2\sqrt{(25)(10{,}000)} = 1{,}000\ \text{N}\cdot\text{s/m}, \qquad \zeta = \frac{200}{1{,}000} = 0.200$$
> $$r = \frac{\omega_1}{\omega_0} = \frac{18\ \text{rad/s}}{20\ \text{rad/s}} = 0.90, \qquad y_{\text{st}} = \frac{F_0}{k} = \frac{120\ \text{N}}{10{,}000\ \text{N/m}} = 0.0120\ \text{m}\ (12.0\ \text{mm})$$
>
> **Step 2: Steady-state amplitude and phase lag at $\omega_1 = 18\ \text{rad/s}$**
> $$M(0.90) = \frac{1}{\sqrt{(1 - 0.90^2)^2 + [2(0.200)(0.90)]^2}} = \frac{1}{\sqrt{(0.19)^2 + (0.36)^2}} = \frac{1}{\sqrt{0.0361 + 0.1296}} = \frac{1}{\sqrt{0.1657}} \approx 2.4566$$
> $$R_{\text{ss}} = y_{\text{st}} M(0.90) = (12.0\ \text{mm})(2.4566) = 29.48\ \text{mm}$$
> $$\phi = \arctan\left(\frac{2\zeta r}{1 - r^2}\right) = \arctan\left(\frac{0.36}{0.19}\right) = 1.0852\ \text{rad}\ (62.18^\circ)$$
>
> **Step 3: Practical resonance frequency and peak amplitude**
> Since $\zeta = 0.200 < 1/\sqrt{2} \approx 0.7071$, a practical resonance peak exists:
> $$\omega_r = \omega_0\sqrt{1 - 2\zeta^2} = (20.0\ \text{rad/s})\sqrt{1 - 2(0.200)^2} = 20.0\sqrt{0.92} = 19.18\ \text{rad/s}$$
> (Check ordering: $\omega_r = 19.18 < \omega_d = 20\sqrt{0.96} = 19.60 < \omega_0 = 20.0\ \text{rad/s}$.)
> $$M_{\max} = \frac{1}{2\zeta\sqrt{1 - \zeta^2}} = \frac{1}{2(0.200)\sqrt{1 - 0.04}} = \frac{1}{0.4\sqrt{0.96}} \approx 2.5516$$
> $$R_{\max} = (12.0\ \text{mm})(2.5516) = 30.62\ \text{mm}$$
>
> > [!success] Answer
> > **(a)** $R_{\text{ss}} = 29.48\ \text{mm}$ lagging the force by $\phi = 62.18^\circ$ ($1.085\ \text{rad}$).
> > **(b)** Practical resonance occurs at $\omega_r = 19.18\ \text{rad/s}$ with peak amplitude $R_{\max} = 30.62\ \text{mm}$ ($M_{\max} = 2.552$).

## 4. Electrical systems: RLC circuits and electromechanical analogies

### 4.1 Series RLC circuit via Kirchhoff's Voltage Law

A series RLC circuit connects an inductor $L$ (henrys, $\text{H}$), a resistor $R$ (ohms, $\Omega$), and a capacitor $C$ (farads, $\text{F}$) in a single closed loop with a voltage source $E(t)$ (volts, $\text{V}$). Around the loop, Kirchhoff's Voltage Law (KVL) equates the source rise $E(t)$ to the sum of the three element voltage drops: $L\dfrac{di}{dt}$ across the inductor, $Ri$ across the resistor, and $\dfrac{1}{C}q$ across the capacitor, where $i(t) = \dfrac{dq}{dt}$ is the loop current and $q(t)$ is the capacitor charge in coulombs ($\text{C}$) *(Kohler & Johnson Sec. 3.10, p. 182)*:

$$L q'' + R q' + \frac{1}{C} q = E(t)$$

Differentiating once with respect to $t$ gives the equivalent second-order ODE directly in terms of current $i(t)$:

$$L i'' + R i' + \frac{1}{C} i = E'(t)$$

Because this ODE is algebraically identical to $m y'' + \gamma y' + k y = f(t)$, every result from Sections 1 through 3 transfers directly to series RLC circuits:
- **Natural (resonant) radian frequency:** $\omega_0 = \dfrac{1}{\sqrt{LC}}$ (in $\text{rad/s}$), cyclic resonant frequency $f_0 = \dfrac{1}{2\pi\sqrt{LC}}$.
- **Critical resistance:** $R_c = 2\sqrt{\dfrac{L}{C}}$ (in $\Omega$). The circuit is overdamped if $R > R_c$, critically damped if $R = R_c$, and underdamped (ringing) if $R < R_c$.
- **Damping ratio:** $\zeta = \dfrac{R}{R_c} = \dfrac{R}{2}\sqrt{\dfrac{C}{L}}$.
- **AC steady-state current and impedance:** For sinusoidal voltage $E(t) = E_0 \cos(\omega t)$, the steady-state current is $i_p(t) = \dfrac{E_0}{Z}\cos(\omega t - \phi)$, where the **inductive reactance** is $X_L = \omega L$, the **capacitive reactance** is $X_C = \dfrac{1}{\omega C}$, the net reactance is $X = X_L - X_C$, the **impedance** is:

$$Z = \sqrt{R^2 + \left(\omega L - \frac{1}{\omega C}\right)^2}, \qquad \tan\phi = \frac{\omega L - \frac{1}{\omega C}}{R}$$

At electrical resonance $\omega = \omega_0 = 1/\sqrt{LC}$, $X_L = X_C$, so $X = 0$, impedance drops to its minimum $Z = R$, current is in phase with voltage ($\phi = 0$), and peak steady-state current reaches $I_{\max} = E_0/R$.

### 4.2 Parallel RLC circuit and electromechanical analogies

In a **parallel RLC circuit** driven by a current source $I_S(t)$, all three elements share the same node voltage $v(t)$. Kirchhoff's Current Law (KCL) sums the branch currents leaving the top node *(Kohler & Johnson Sec. 3.10, p. 183)*:

$$C v' + \frac{1}{R} v + \frac{1}{L}\int v\,dt = I_S(t) \implies C v'' + \frac{1}{R} v' + \frac{1}{L} v = I_S'(t)$$

Notice a critical reversal of the resistor's role: in a **series** RLC circuit, setting $R \to 0$ (short circuit) removes damping; in a **parallel** RLC circuit, the damping coefficient is $1/R$, so setting $R \to \infty$ (open circuit) removes damping *(Kohler & Johnson Sec. 3.10, p. 183)*. The parallel critical resistance is $R_{c,\text{par}} = \dfrac{1}{2}\sqrt{\dfrac{L}{C}}$, and the parallel damping ratio is $\zeta_{\text{par}} = \dfrac{1}{2R}\sqrt{\dfrac{L}{C}}$ (underdamped when $R > R_{c,\text{par}}$).

![[aho-05-rlc-and-analogy.webp|560]]
*Series RLC loop governed by KVL (a) and parallel RLC node governed by KCL (b), showing the exact second-order ODEs. Adapted from Kohler & Johnson Sec. 3.10, Figs. 3.18-3.19, pp. 182-183.*

Because mechanical vibration, series RLC, and parallel RLC obey the same mathematical operator, engineers use two standard **electromechanical analogies** to build electrical circuit simulators of mechanical systems:

| Mechanical quantity | Force-voltage (direct) analogy (Series RLC) | Force-current (dual) analogy (Parallel RLC) |
|---|---|---|
| Mass $m$ | Inductance $L$ | Capacitance $C$ |
| Damping coefficient $\gamma$ | Resistance $R$ | Conductance $1/R$ |
| Spring stiffness $k$ | Elastance $1/C$ | Inverse inductance $1/L$ |
| Displacement $y(t)$ | Charge $q(t)$ | Flux linkage $\int v\,dt$ |
| Velocity $v(t) = y'(t)$ | Current $i(t) = q'(t)$ | Node voltage $v(t)$ |
| Applied force $f(t)$ | Source voltage $E(t)$ | Source current $I_S(t)$ |

> [!tip] Quick fact
> In the force-voltage analogy, **capacitance $C$ corresponds to spring compliance ($1/k$), not stiffness $k$**. A stiff spring (large $k$) corresponds to a small capacitor (small $C$).

> [!example] Worked Example 6. Series RLC transient response and AC steady-state impedance
> A series RLC circuit has $L = 0.5\ \text{H}$, $R = 20\ \Omega$, and $C = \dfrac{1}{250}\ \text{F}$ ($4{,}000\ \mu\text{F}$).
> **(a)** The circuit is connected to a constant $100\ \text{V}$ DC source at $t = 0$ with zero initial charge and current ($q(0) = 0$, $i(0) = 0$). Find the charge $q(t)$, the transient current $i(t)$, the critical resistance $R_c$, and the damping ratio $\zeta$.
> **(b)** Replace the DC source with an AC source $E(t) = 100\cos(30t)\ \text{V}$. Compute the steady-state current amplitude $I_{\max}$, phase lag $\phi$, and the resonant frequency $\omega_0$ and resonant current amplitude.
>
> **Basis:** Series RLC KVL equation $L q'' + R q' + (1/C)q = E(t)$; SI electrical units ($\text{H}$, $\Omega$, $\text{F}$, $\text{V}$, $\text{C}$, $\text{A}$).
>
> **Part (a): Governing ODE, critical resistance, and general solution**
> $$0.5 q'' + 20 q' + 250 q = 100 \implies q'' + 40 q' + 500 q = 200$$
> $$R_c = 2\sqrt{\frac{L}{C}} = 2\sqrt{\frac{0.5\ \text{H}}{1/250\ \text{F}}} = 2\sqrt{125} = 10\sqrt{5} \approx 22.36\ \Omega$$
> $$\zeta = \frac{R}{R_c} = \frac{20}{22.3607} \approx 0.8944 < 1 \quad (\text{underdamped})$$
> Characteristic roots of $r^2 + 40r + 500 = 0$: $r = -20 \pm \sqrt{400 - 500} = -20 \pm 10i$.
> A constant forcing of $200$ gives $q_p = 200/500 = 0.40\ \text{C}$. Thus:
> $$q(t) = 0.40 + e^{-20t}(c_1 \cos 10t + c_2 \sin 10t)$$
>
> **Part (a): Applying initial conditions**
> At $t = 0$: $q(0) = 0.40 + c_1 = 0 \implies c_1 = -0.40\ \text{C}$.
> Differentiating: $i(t) = q'(t) = e^{-20t}[(-20 c_1 + 10 c_2)\cos 10t + (-10 c_1 - 20 c_2)\sin 10t]$.
> At $t = 0$: $i(0) = -20(-0.40) + 10 c_2 = 0 \implies 8 + 10 c_2 = 0 \implies c_2 = -0.80\ \text{C}$.
> Substituting $c_1 = -0.40$ and $c_2 = -0.80$ back into $i(t)$:
> $$-10(-0.40) - 20(-0.80) = 4 + 16 = 20\ \text{A} \implies i(t) = 20 e^{-20t}\sin(10t)\ \text{A}$$
>
> **Part (b): AC steady-state impedance at $\omega = 30\ \text{rad/s}$**
> $$X_L = \omega L = (30)(0.5) = 15.0\ \Omega, \qquad X_C = \frac{1}{\omega C} = \frac{250}{30} = 8.333\ \Omega$$
> $$X = X_L - X_C = 15.0 - 8.333 = 6.667\ \Omega$$
> $$Z = \sqrt{R^2 + X^2} = \sqrt{20^2 + 6.667^2} = \sqrt{444.44} = 21.08\ \Omega$$
> $$I_{\max} = \frac{E_0}{Z} = \frac{100\ \text{V}}{21.08\ \Omega} = 4.743\ \text{A}, \qquad \phi = \arctan\left(\frac{6.667}{20}\right) = 0.3218\ \text{rad}\ (18.43^\circ)$$
> At resonance: $\omega_0 = \dfrac{1}{\sqrt{LC}} = \sqrt{500} = 22.36\ \text{rad/s}$, giving $I_{\text{res}} = \dfrac{E_0}{R} = \dfrac{100}{20} = 5.00\ \text{A}$.
>
> > [!success] Answer
> > **(a)** $q(t) = 0.40 - e^{-20t}(0.40\cos 10t + 0.80\sin 10t)\ \text{C}$, $i(t) = 20 e^{-20t}\sin(10t)\ \text{A}$; $R_c = 22.36\ \Omega$, $\zeta = 0.8944$.
> > **(b)** $i_p(t) = 4.743\cos(30t - 0.3218)\ \text{A}$ (current lags voltage by $18.43^\circ$); electrical resonance occurs at $\omega_0 = 22.36\ \text{rad/s}$ with $I_{\text{res}} = 5.00\ \text{A}$.

## 5. Structural mechanics: Euler-Bernoulli beam deflection and Euler column buckling

### 5.1 Euler-Bernoulli elastic curve equation ($EI y^{(4)} = w(x)$)

Consider a horizontal, slender elastic beam of length $L$, Young's modulus $E$, and cross-sectional area moment of inertia $I$ carrying a transverse distributed load $w(x)$ (force per unit length, downward positive). The product $EI$ is the **flexural rigidity** of the beam. Under bending, the beam's neutral axis deforms into an **elastic curve** $y(x)$ (measured downward positive, matching Kohler & Johnson Ch. 3 Project 4, p. 210).

From beam bending mechanics ([[Deflection of Beams]]), the local curvature $\kappa$ of the neutral axis is proportional to the internal bending moment $M(x)$:

$$\kappa = \frac{y''}{\big[1 + (y')^2\big]^{3/2}} = -\frac{M(x)}{EI} \quad (\text{or } +\frac{M(x)}{EI} \text{ for } y \text{ upward})$$

For small slopes ($|y'| \ll 1$, typically $|y'| < 0.05\ \text{rad}$ in structural steel and concrete beams), $(y')^2 \approx 0$ linearizes the curvature to $\kappa \approx y''$. Differentiating twice using the static equilibrium relations $dM/dx = V(x)$ (shear force) and $dV/dx = -w(x)$ (downward load) yields the **fourth-order Euler-Bernoulli beam equation** *(Kohler & Johnson Ch. 3 Project 4, pp. 210-211)*:

$$EI \frac{d^4 y}{dx^4} = w(x)$$

Notice the complete derivative ladder linking deflection to load (with $y$ and $w$ downward positive):

| Derivative level | Relation | Physical quantity |
|---|---|---|
| 0th order | $y(x)$ | Transverse deflection ($\text{m}$ or $\text{mm}$) |
| 1st order | $y'(x) = \theta(x)$ | Slope of the elastic curve ($\text{rad}$) |
| 2nd order | $EI y''(x) = -M(x)$ | Internal bending moment ($\text{N}\cdot\text{m}$) |
| 3rd order | $EI y'''(x) = -V(x)$ | Internal transverse shear force ($\text{N}$) |
| 4th order | $EI y^{(4)}(x) = w(x)$ | Distributed load intensity ($\text{N/m}$) |

Because the ODE is fourth-order, integrating $EI y^{(4)} = w(x)$ introduces four integration constants ($C_1, C_2, C_3, C_4$) that must be fixed by **four boundary conditions**, two at each end of the beam *(Kohler & Johnson Ch. 3 Project 4, p. 211)*:

| End support type | Boundary conditions | Physical reason |
|---|---|---|
| **Fixed (clamped/embedded)** | $y = 0,\; y' = 0$ | Wall blocks both vertical motion and rotation |
| **Pinned (hinged/simply supported)** | $y = 0,\; y'' = 0$ | Pin blocks vertical motion but allows free rotation ($M = 0$) |
| **Free end (cantilever tip)** | $y'' = 0,\; y''' = 0$ | Free tip has zero bending moment ($M = 0$) and zero shear ($V = 0$) |

> [!tip] Quick fact
> Watch the sign convention between ODE textbooks and Strength of Materials textbooks: taking $y$ **downward positive** gives $EI y^{(4)} = +w(x)$ and $EI y'' = -M(x)$, whereas taking $y$ **upward positive** ([[Deflection of Beams]]) gives $EI y'' = +M(x)$ and $EI y^{(4)} = -w(x)$. Both conventions yield the exact same deflection magnitude and direction.

### 5.2 Two-point BVPs and Euler buckling of columns

Unlike initial value problems (IVPs), where existence and uniqueness of a solution are guaranteed by prescribing $y$ and its derivatives at one point $t_0$ ([[Higher-Order Linear ODEs]] Section 1.1), a **two-point boundary value problem (BVP)** specifies conditions at two different endpoints $x = 0$ and $x = L$. As Kohler & Johnson show in Chapter 3 Project 3, a linear two-point BVP may have a unique solution, no solution, or infinitely many solutions *(Kohler & Johnson Ch. 3 Project 3, pp. 209-210)*.

**Euler column buckling** is the classic engineering application where the "infinitely many solutions" condition determines structural failure. Consider a straight, slender vertical column of length $L$ and flexural rigidity $EI$, pinned at both ends ($x = 0$ and $x = L$), compressed by an axial load $P$. If the column deflects laterally by a small amount $y(x)$, the internal bending moment at height $x$ is $M(x) = -P y(x)$ (with $EI y'' = M(x)$), producing the homogeneous second-order BVP:

$$EI y'' + P y = 0 \implies y'' + \lambda^2 y = 0, \qquad \lambda = \sqrt{\frac{P}{EI}}, \qquad y(0) = 0, \quad y(L) = 0$$

The general solution is $y(x) = c_1 \cos(\lambda x) + c_2 \sin(\lambda x)$. Imposing $y(0) = 0$ forces $c_1 = 0$. Imposing $y(L) = 0$ yields:

$$c_2 \sin(\lambda L) = 0$$

For almost all loads $P$, $\sin(\lambda L) \neq 0$, forcing $c_2 = 0$ and leaving only the trivial straight configuration $y(x) \equiv 0$. A nonzero buckled shape ($c_2 \neq 0$) exists **only** at the discrete **eigenvalues** where $\sin(\lambda L) = 0$:

$$\lambda_n L = n\pi \quad (n = 1, 2, 3, \dots) \implies P_n = \frac{n^2 \pi^2 EI}{L^2}, \qquad y_n(x) = c_2 \sin\left(\frac{n\pi x}{L}\right)$$

The smallest eigenvalue ($n = 1$) gives **Euler's critical buckling load** for a pinned-pinned column, $P_{\text{cr}} = \dfrac{\pi^2 EI}{L^2}$. Changing the end supports modifies the boundary conditions and replaces $L$ with the **effective length** $L_e = K L$ ([[Columns and Struts]]):

$$P_{\text{cr}} = \frac{\pi^2 E I}{(K L)^2}, \qquad \sigma_{\text{cr}} = \frac{P_{\text{cr}}}{A} = \frac{\pi^2 E}{(K L / r_g)^2}$$

where $r_g = \sqrt{I/A}$ is the minimum radius of gyration and $KL/r_g$ is the **slenderness ratio**.

| Column end conditions | Effective-length factor $K$ | Critical buckling load $P_{\text{cr}}$ |
|---|---|---|
| **Pinned-pinned** (both ends hinged) | $K = 1.0$ | $\dfrac{\pi^2 EI}{L^2}$ |
| **Fixed-fixed** (both ends clamped) | $K = 0.5$ | $\dfrac{4\pi^2 EI}{L^2}$ |
| **Fixed-pinned** (one clamped, one hinged) | $K \approx 0.7$ ($1/\sqrt{2}$ theoretical $0.699$) | $\dfrac{2\pi^2 EI}{L^2}$ |
| **Fixed-free** (cantilever / flagpole) | $K = 2.0$ | $\dfrac{\pi^2 EI}{4 L^2}$ |

![[aho-06-beam-and-buckling-bvp.webp|560]]
*Cantilever beam elastic curve from fourth-order integration of $EI y^{(4)} = w_0$ (a, Worked Example 7), and the first three buckling eigenmodes $n = 1, 2, 3$ of a pinned-pinned column governed by $EI y'' + P y = 0$ (b).*

> [!tip] Quick fact
> Euler's formula is valid only for **elastic buckling**, where $\sigma_{\text{cr}} < \sigma_y$ (yield stress of the material). Always check $I_{\min}$ (the weak bending axis): a column always buckles about the axis of smallest area moment of inertia.

> [!example] Worked Example 7. Cantilever beam deflection via fourth-order ODE integration
> A steel cantilever beam of length $L = 3.0\ \text{m}$ is fixed at $x = 0$ and free at $x = L$. It has $E = 200\ \text{GPa}$, $I = 4.5 \times 10^{-5}\ \text{m}^4$, and carries a uniform downward distributed load $w_0 = 6.0\ \text{kN/m}$. Solve $EI y^{(4)} = w_0$ directly to derive the elastic curve $y(x)$, and compute the wall shear $V(0)$, wall moment $M(0)$, tip slope $\theta(L)$, and maximum tip deflection $y(L)$.
>
> **Basis:** Downward deflection $y(x)$ positive; boundary conditions $y(0) = 0$, $y'(0) = 0$, $y''(L) = 0$, $y'''(L) = 0$.
>
> **Step 1: Four successive integrations of $EI y^{(4)} = w_0$**
> $$EI y'''(x) = w_0 x + C_1$$
> $$EI y''(x) = \frac{1}{2} w_0 x^2 + C_1 x + C_2$$
> $$EI y'(x) = \frac{1}{6} w_0 x^3 + \frac{1}{2} C_1 x^2 + C_2 x + C_3$$
> $$EI y(x) = \frac{1}{24} w_0 x^4 + \frac{1}{6} C_1 x^3 + \frac{1}{2} C_2 x^2 + C_3 x + C_4$$
>
> **Step 2: Apply the four boundary conditions**
> At the free tip ($x = L$):
> $$y'''(L) = 0 \implies w_0 L + C_1 = 0 \implies C_1 = -w_0 L$$
> $$y''(L) = 0 \implies \frac{1}{2} w_0 L^2 - w_0 L^2 + C_2 = 0 \implies C_2 = \frac{1}{2} w_0 L^2$$
> At the fixed wall ($x = 0$): $y'(0) = 0 \implies C_3 = 0$, and $y(0) = 0 \implies C_4 = 0$.
> Substituting $C_1, C_2, C_3, C_4$ yields the elastic curve:
> $$y(x) = \frac{w_0}{24 EI}\big(x^4 - 4 L x^3 + 6 L^2 x^2\big)$$
>
> **Step 3: Numerical evaluation**
> $$EI = (200 \times 10^9\ \text{N/m}^2)(4.5 \times 10^{-5}\ \text{m}^4) = 9.00 \times 10^6\ \text{N}\cdot\text{m}^2$$
> Wall reactions (from $V(x) = -EI y'''$ and $M(x) = -EI y''$):
> $$V(0) = -C_1 = w_0 L = (6.0\ \text{kN/m})(3.0\ \text{m}) = 18.0\ \text{kN}$$
> $$M(0) = -C_2 = -\frac{1}{2} w_0 L^2 = -\frac{1}{2}(6.0\ \text{kN/m})(3.0\ \text{m})^2 = -27.0\ \text{kN}\cdot\text{m}$$
> Tip slope and tip deflection at $x = L$:
> $$\theta(L) = y'(L) = \frac{w_0 L^3}{6 EI} = \frac{(6{,}000\ \text{N/m})(3.0\ \text{m})^3}{6(9.00 \times 10^6\ \text{N}\cdot\text{m}^2)} = 0.00300\ \text{rad}\ (0.172^\circ)$$
> $$y(L) = \frac{w_0 L^4}{8 EI} = \frac{(6{,}000\ \text{N/m})(3.0\ \text{m})^4}{8(9.00 \times 10^6\ \text{N}\cdot\text{m}^2)} = 0.00675\ \text{m}\ (6.75\ \text{mm})$$
>
> > [!success] Answer
> > $y(x) = \dfrac{w_0}{24EI}(x^4 - 4Lx^3 + 6L^2x^2)$; $V(0) = 18.0\ \text{kN}$, $M(0) = -27.0\ \text{kN}\cdot\text{m}$, $\theta(L) = 0.00300\ \text{rad}$, and $y_{\max} = 6.75\ \text{mm}$ downward.

> [!example] Worked Example 8. Euler column buckling BVP across support conditions
> A solid circular steel column of diameter $d = 60\ \text{mm}$, length $L = 4.0\ \text{m}$, and Young's modulus $E = 200\ \text{GPa}$ (yield strength $\sigma_y = 250\ \text{MPa}$) carries a centric axial compressive load $P$.
> **(a)** Compute the Euler critical buckling load $P_{\text{cr}}$, critical stress $\sigma_{\text{cr}}$, and slenderness ratio $L_e/r_g$ when both ends are pinned ($K = 1.0$).
> **(b)** Repeat for fixed-free ($K = 2.0$) and fixed-fixed ($K = 0.5$) end conditions, and verify that all three buckle elastically.
>
> **Basis:** Euler buckling eigenvalue formula $P_{\text{cr}} = \pi^2 EI / (KL)^2$; SI units ($\text{m}$, $\text{N}$, $\text{Pa}$).
>
> **Step 1: Cross-sectional properties**
> $$A = \frac{\pi d^2}{4} = \frac{\pi (0.060\ \text{m})^2}{4} = 2.8274 \times 10^{-3}\ \text{m}^2\ (2{,}827.4\ \text{mm}^2)$$
> $$I = \frac{\pi d^4}{64} = \frac{\pi (0.060\ \text{m})^4}{64} = 6.3617 \times 10^{-7}\ \text{m}^4, \qquad r_g = \frac{d}{4} = 15.0\ \text{mm}$$
>
> **Step 2: Pinned-pinned column ($K = 1.0$, $L_e = 4.0\ \text{m}$)**
> $$P_{\text{cr}} = \frac{\pi^2 (200 \times 10^9\ \text{N/m}^2)(6.3617 \times 10^{-7}\ \text{m}^4)}{(4.0\ \text{m})^2} = 78{,}484\ \text{N} = 78.48\ \text{kN}$$
> $$\sigma_{\text{cr}} = \frac{P_{\text{cr}}}{A} = \frac{78{,}484\ \text{N}}{2.8274 \times 10^{-3}\ \text{m}^2} = 27.76\ \text{MPa} < 250\ \text{MPa}, \qquad \frac{L_e}{r_g} = \frac{4{,}000\ \text{mm}}{15.0\ \text{mm}} = 266.7$$
>
> **Step 3: Fixed-free ($K = 2.0$) and fixed-fixed ($K = 0.5$)**
> Scaling by $1/K^2$:
> - Fixed-free ($K = 2.0$, $L_e = 8.0\ \text{m}$): $P_{\text{cr}} = \dfrac{78.48\ \text{kN}}{4} = 19.62\ \text{kN}$, $\sigma_{\text{cr}} = 6.94\ \text{MPa}$, $L_e/r_g = 533.3$.
> - Fixed-fixed ($K = 0.5$, $L_e = 2.0\ \text{m}$): $P_{\text{cr}} = 4(78.48\ \text{kN}) = 313.94\ \text{kN}$, $\sigma_{\text{cr}} = 111.03\ \text{MPa} < 250\ \text{MPa}$.
>
> All three critical stresses lie well below $\sigma_y = 250\ \text{MPa}$; every case buckles elastically.
>
> > [!success] Answer
> > **(a)** Pinned-pinned: $P_{\text{cr}} = 78.48\ \text{kN}$, $\sigma_{\text{cr}} = 27.76\ \text{MPa}$, $L_e/r_g = 266.7$.
> > **(b)** Fixed-free: $P_{\text{cr}} = 19.62\ \text{kN}$ ($6.94\ \text{MPa}$); fixed-fixed: $P_{\text{cr}} = 313.94\ \text{kN}$ ($111.03\ \text{MPa}$).

## 6. Dynamics: simple and physical pendulums (small-angle linearization)

### 6.1 Simple pendulum and small-angle linearization

Consider a point mass $m$ suspended from a frictionless pivot $O$ by a massless rigid rod of length $l$. Displace the rod by an angle $\theta(t)$ counterclockwise from the downward vertical *(Kohler & Johnson Sec. 6.1, pp. 393-394)*. The weight $mg$ produces a restoring moment $\sum M_O = -mgl\sin\theta$ about $O$, and the mass moment of inertia about $O$ is $I_O = ml^2$. Applying rotational Newton's second law ($\sum M_O = I_O \theta''$) gives:

$$ml^2 \theta'' = -mgl\sin\theta \implies \theta'' + \frac{g}{l}\sin\theta = 0$$

This ODE is **nonlinear** because of $\sin\theta$, so it cannot be solved in elementary functions for arbitrary angles. However, expanding $\sin\theta = \theta - \dfrac{\theta^3}{6} + \dots$ shows that for small angles (measured in **radians**), $\sin\theta \approx \theta$. Replacing $\sin\theta$ by $\theta$ yields the linearized simple harmonic oscillator:

$$\theta'' + \frac{g}{l}\theta = 0 \implies \omega_0 = \sqrt{\frac{g}{l}}, \qquad T_0 = 2\pi\sqrt{\frac{l}{g}}$$

Two physical consequences follow immediately: for small swings, the period $T_0$ is independent of both the bob mass $m$ and the release amplitude $\theta_0$ (isochronism). For larger amplitudes, the exact nonlinear period lengthens according to the complete elliptic integral of the first kind $T_{\text{exact}} = T_0 \dfrac{2}{\pi} K\big(\sin(\theta_0/2)\big) \approx T_0\left(1 + \dfrac{\theta_0^2}{16}\right)$, so the linearized formula stays accurate within $1\%$ up to $\theta_0 \approx 23^\circ$ (error is $0.19\%$ at $10^\circ$, $0.76\%$ at $20^\circ$, and $6.82\%$ at $60^\circ$).

### 6.2 Physical (compound) pendulum and torsional pendulum

When the swinging object is an extended rigid body (such as a connecting rod, gear sector, or slender bar) rather than a point mass, let $m$ be its total mass, $G$ its center of mass located at distance $d$ from pivot $O$, and $I_O$ its mass moment of inertia about $O$. By the parallel-axis theorem ([[Rotational Motion, Static Equilibrium, Elasticity, and Gravitation]]), $I_O = I_G + m d^2$, where $I_G = m k_G^2$ ($k_G$ is the centroidal radius of gyration).

Applying $\sum M_O = I_O \theta''$ and linearizing $\sin\theta \approx \theta$ gives:

$$I_O \theta'' + mgd\,\theta = 0 \implies \omega_0 = \sqrt{\frac{mgd}{I_O}}, \qquad T_0 = 2\pi\sqrt{\frac{I_O}{mgd}}$$

Comparing with the simple pendulum $T_0 = 2\pi\sqrt{l/g}$ defines the **equivalent simple-pendulum length** (also called the distance to the **center of oscillation**):

$$l_{\text{eq}} = \frac{I_O}{md} = d + \frac{I_G}{md} = d + \frac{k_G^2}{d}$$

A related linear rotational oscillator is the **torsional pendulum** (a disk of inertia $I$ suspended from a shaft of torsional stiffness $\kappa = GJ/L$): $I\theta'' + \kappa\theta = 0$ is exact (no small-angle approximation is needed inside the elastic range of the shaft). Its natural frequency is $\omega_0 = \sqrt{\kappa/I}$ and its period is $T_0 = 2\pi\sqrt{I/\kappa}$.

![[aho-07-pendulum-linearization.webp|560]]
*Simple and physical pendulum geometry (a), and comparison of linearized small-angle trajectories against exact nonlinear numerical integration at $\theta_0 = 15^\circ$ and $\theta_0 = 60^\circ$ for $l = 1.2\ \text{m}$ (b).*

> [!tip] Quick fact
> For a physical pendulum, $l_{\text{eq}} = d + k_G^2/d$ is always **strictly greater than $d$** (the center of oscillation always lies farther from the pivot than the center of mass $G$). The minimum possible period occurs when the pivot is placed at $d = k_G$ and yields $l_{\text{eq,min}} = 2k_G$.

> [!example] Worked Example 9. Simple pendulum, slender-rod physical pendulum, and large-angle error
> Take $g = 9.81\ \text{m/s}^2$.
> **(a)** Find the small-angle natural frequency $\omega_0$ and period $T_0$ of a simple pendulum of length $l = 1.2\ \text{m}$, and write $\theta(t)$ if released from rest at $\theta(0) = 10^\circ$.
> **(b)** Replace the simple pendulum with a uniform slender rod of total length $L = 1.2\ \text{m}$ pivoted at one end. Find its equivalent length $l_{\text{eq}}$, natural frequency, and small-angle period $T_{\text{rod}}$.
> **(c)** Compare the linearized period $T_0$ of part (a) against the exact nonlinear period at release angles $\theta_0 = 10^\circ, 30^\circ, 60^\circ$.
>
> **Basis:** Small-angle linearization $\sin\theta \approx \theta$ (radians); for a uniform slender rod pivoted at one end, $I_O = \frac{1}{3} m L^2$ and $d = L/2$.
>
> **Part (a): Simple pendulum**
> $$\omega_0 = \sqrt{\frac{g}{l}} = \sqrt{\frac{9.81\ \text{m/s}^2}{1.2\ \text{m}}} = \sqrt{8.175\ \text{s}^{-2}} = 2.859\ \text{rad/s}$$
> $$T_0 = \frac{2\pi}{\omega_0} = \frac{2\pi}{2.859\ \text{rad/s}} = 2.198\ \text{s}$$
> Convert $\theta(0)$ to radians: $\theta_0 = 10^\circ \times \dfrac{\pi}{180^\circ} = 0.1745\ \text{rad}$. With $\theta'(0) = 0$:
> $$\theta(t) = 0.1745\cos(2.859 t)\ \text{rad}$$
>
> **Part (b): Uniform slender rod pivoted at one end**
> $$l_{\text{eq}} = \frac{I_O}{md} = \frac{\frac{1}{3} m L^2}{m (L/2)} = \frac{2}{3} L = \frac{2}{3}(1.2\ \text{m}) = 0.800\ \text{m}$$
> $$\omega_{\text{rod}} = \sqrt{\frac{g}{l_{\text{eq}}}} = \sqrt{\frac{9.81\ \text{m/s}^2}{0.800\ \text{m}}} = 3.502\ \text{rad/s}, \qquad T_{\text{rod}} = \frac{2\pi}{3.502} = 1.794\ \text{s}$$
> Because the rod's mass is distributed closer to the pivot than a bob concentrated at $L = 1.2\ \text{m}$, it swings faster ($1.794\ \text{s} < 2.198\ \text{s}$).
>
> **Part (c): Exact nonlinear period comparison**
> Using $T_{\text{exact}} = T_0 \dfrac{2}{\pi} K\big(\sin(\theta_0/2)\big)$:
> - At $\theta_0 = 10^\circ$: $T_{\text{exact}} = 2.202\ \text{s}$ (error $0.19\%$).
> - At $\theta_0 = 30^\circ$: $T_{\text{exact}} = 2.236\ \text{s}$ (error $1.71\%$).
> - At $\theta_0 = 60^\circ$: $T_{\text{exact}} = 2.358\ \text{s}$ (error $6.82\%$).
>
> > [!success] Answer
> > **(a)** $\omega_0 = 2.859\ \text{rad/s}$, $T_0 = 2.198\ \text{s}$, $\theta(t) = 0.1745\cos(2.859t)\ \text{rad}$.
> > **(b)** $l_{\text{eq}} = 0.800\ \text{m}$, $\omega_{\text{rod}} = 3.502\ \text{rad/s}$, $T_{\text{rod}} = 1.794\ \text{s}$.
> > **(c)** Linearization underpredicts the true period by $0.19\%$ at $10^\circ$, $1.71\%$ at $30^\circ$, and $6.82\%$ at $60^\circ$.

## 7. Self-checks

> [!question]- 1. A vertical spring stretches $9.8\ \text{cm}$ when an unknown mass is hung from it. Without knowing $m$ or $k$, what are its undamped natural frequency $\omega_0$ and period $T_0$? (Use $g = 9.8\ \text{m/s}^2$.)
> > [!success]- Answer
> > Because $k/m = g/\ell$, $\omega_0 = \sqrt{g/\ell} = \sqrt{9.8 / 0.098} = \sqrt{100} = 10\ \text{rad/s}$, and $T_0 = 2\pi/10 = 0.6283\ \text{s}$.

> [!question]- 2. Does a critically damped system ($\zeta = 1$) always return to equilibrium without crossing $y = 0$?
> > [!success]- Answer
> > No. Its solution $y(t) = (c_1 + c_2 t)e^{-\omega_0 t}$ crosses $y = 0$ once if $c_1$ and $c_2$ have opposite signs (which happens when the initial velocity is directed strongly enough toward equilibrium, specifically $v_0 / y_0 < -\omega_0$). It cannot cross equilibrium twice.

> [!question]- 3. An accelerometer trace of a free underdamped vibration shows a logarithmic decrement of $\delta_{\text{log}} = 0.50$. Compute the damping ratio $\zeta$.
> > [!success]- Answer
> > $\zeta = \dfrac{\delta_{\text{log}}}{\sqrt{4\pi^2 + \delta_{\text{log}}^2}} = \dfrac{0.50}{\sqrt{39.478 + 0.25}} = \dfrac{0.50}{6.303} \approx 0.0793$.

> [!question]- 4. A forced damped oscillator has damping ratio $\zeta = 0.80$. At what forcing frequency $\omega_1$ does its steady-state amplitude $R_{\text{ss}}(\omega_1)$ reach its maximum?
> > [!success]- Answer
> > At $\omega_1 = 0$ (static loading, $R_{\max} = F_0/k$). Practical resonance occurs only when $\zeta < 1/\sqrt{2} \approx 0.7071$; for $\zeta = 0.80$, $M(r)$ decreases monotonically for all $r > 0$.

> [!question]- 5. A series RLC circuit has $L = 0.2\ \text{H}$ and $C = 50\ \mu\text{F}$. Find its resonant frequency $f_0$ and its critical resistance $R_c$.
> > [!success]- Answer
> > $\omega_0 = 1/\sqrt{(0.2)(50 \times 10^{-6})} = 1/\sqrt{10^{-5}} = 316.23\ \text{rad/s}$, so $f_0 = 316.23/(2\pi) = 50.33\ \text{Hz}$. Critical resistance is $R_c = 2\sqrt{L/C} = 2\sqrt{0.2 / 50 \times 10^{-6}} = 2\sqrt{4{,}000} = 126.49\ \Omega$.

> [!question]- 6. If the unsupported length $L$ of a slender pinned-pinned steel column is doubled while keeping its cross section unchanged, how does its Euler critical buckling load $P_{\text{cr}}$ change?
> > [!success]- Answer
> > Because $P_{\text{cr}} = \pi^2 EI / L^2 \propto 1/L^2$, doubling $L$ reduces $P_{\text{cr}}$ to one-fourth ($25\%$) of its original value.

> [!question]- 7. A uniform slender rod of length $L$ is re-pivoted at a distance $d = L/4$ from its midpoint instead of at its end ($d = L/2$). Does its small-angle period increase or decrease?
> > [!success]- Answer
> > It decreases. With $I_G = \frac{1}{12}mL^2$, the parallel-axis theorem gives $I_O = mL^2\left(\frac{1}{12} + \frac{1}{16}\right) = \frac{7}{48}mL^2$, so $l_{\text{eq}} = \dfrac{I_O}{md} = \dfrac{(7/48)L^2}{L/4} = \dfrac{7}{12}L \approx 0.583L$, which is shorter than the end-pivoted value $\dfrac{2}{3}L \approx 0.667L$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Free Undamped or Damped Spring-Mass IVP
- **Spot it:** Weight $W$ (or mass $m$), static stretch $\ell$ (or stiffness $k$), optional damping $\gamma$ (or $c$), and initial displacement/velocity.
- **3-Minute Steps:**
  1. Standardize units first: in US customary, set $m = W/32$ (slugs), convert inches to feet, and find $k = W/\ell$. In SI, use $\text{kg}$, $\text{m}$, $\text{N/m}$.
  2. Write $m y'' + \gamma y' + k y = 0$ (gravity is already canceled). Compute $\omega_0 = \sqrt{k/m}$ and $\gamma_c = 2\sqrt{mk}$.
  3. Classify via $\zeta = \gamma/\gamma_c$: solve the characteristic equation ([[Higher-Order Linear ODEs]] Section 2.2), apply $y(0)$ and $y'(0)$, and convert to $R = \sqrt{c_1^2 + c_2^2}$ if max displacement is asked.
- **Traps & conventions:** Using $W$ directly as $m$ in US units (off by a factor of $32$), forgetting to convert $\text{lb/in.}$ to $\text{lb/ft}$, or keeping $mg$ in the ODE after measuring $y$ from static equilibrium.
- **Sanity check:** For damped oscillation, confirm $\omega_d < \omega_0$ and $T_d > T_0$.

### Pattern 2: Forced Harmonic Vibration, Steady-State Amplitude, and Practical Resonance
- **Spot it:** Spring-mass-dashpot with $F_0\cos(\omega_1 t)$ or $F_0\sin(\omega_1 t)$, asking for steady-state amplitude, phase angle, or resonant frequency.
- **3-Minute Steps:**
  1. Compute $\omega_0 = \sqrt{k/m}$, $\zeta = \gamma/(2\sqrt{mk})$, and $r = \omega_1/\omega_0$.
  2. Use the direct amplitude formula $R_{\text{ss}} = \dfrac{F_0/k}{\sqrt{(1 - r^2)^2 + (2\zeta r)^2}}$ without re-running undetermined coefficients.
  3. If resonant peak is asked, check $\zeta < 1/\sqrt{2}$ first; if true, $\omega_r = \omega_0\sqrt{1 - 2\zeta^2}$ and $M_{\max} = \dfrac{1}{2\zeta\sqrt{1-\zeta^2}}$.
- **Traps & conventions:** Confusing $\omega_r$ with $\omega_0$ or $\omega_d$, or using $F_0$ directly in the monic formula without dividing by $m$ (or $k$).
- **Sanity check:** At $r = 1$, $M(1) = 1/(2\zeta)$ and $\phi = 90^\circ$.

### Pattern 3: Series or Parallel RLC Circuit
- **Spot it:** $L$, $R$, $C$ values with DC step or AC voltage $E_0\cos(\omega t)$, asking for transient charge/current, critical resistance, resonant frequency, or AC steady-state current.
- **3-Minute Steps:**
  1. For series RLC, write $L q'' + R q' + (1/C)q = E(t)$; convert $\mu\text{F}$ to $\text{F}$ ($10^{-6}$) and $\text{mH}$ to $\text{H}$ ($10^{-3}$).
  2. For critical damping check, compute $R_c = 2\sqrt{L/C}$ (series) or $R_{c,\text{par}} = \frac{1}{2}\sqrt{L/C}$ (parallel).
  3. For AC steady-state current in series RLC, compute $X_L = \omega L$, $X_C = 1/(\omega C)$, $Z = \sqrt{R^2 + (X_L - X_C)^2}$, and $I_{\max} = E_0/Z$.
- **Traps & conventions:** Forgetting $1/C$ (writing $C q$ instead of $q/C$), or forgetting that $i(t) = q'(t)$ when the question asks for current rather than charge.
- **Sanity check:** At $\omega_0 = 1/\sqrt{LC}$, $X_L = X_C$ and $I_{\max} = E_0/R$.

### Pattern 4: Euler-Bernoulli Beam Deflection BVP
- **Spot it:** Beam of length $L$ with flexural rigidity $EI$ and distributed load $w(x)$, asking for elastic curve, slope, or maximum deflection.
- **3-Minute Steps:**
  1. Write $EI y^{(4)} = w(x)$ (downward positive) and integrate four times, keeping $C_1, C_2, C_3, C_4$.
  2. Match the four boundary conditions: fixed ($y = y' = 0$), pinned ($y = y'' = 0$), free ($y'' = y''' = 0$).
  3. Evaluate $y(x)$ at the free tip (cantilever) or midspan (symmetric simple beam), converting $E$ ($\text{GPa} \to \text{Pa}$) and $I$ ($\text{mm}^4 \to \text{m}^4$ via $10^{-12}$).
- **Traps & conventions:** Mixing $\text{kN/m}$ with $\text{Pa}$ without converting $\text{kN} \to 10^3\ \text{N}$, or applying $y'(L) = 0$ at a free cantilever tip (the slope is nonzero at a free tip; $y'' = y''' = 0$ there).
- **Sanity check:** Standard cantilever under uniform load always yields $y_{\max} = w_0 L^4 / (8EI)$; simply supported under uniform load yields $y_{\max} = 5 w_0 L^4 / (384 EI)$.

### Pattern 5: Euler Column Buckling Eigenvalue BVP
- **Spot it:** Slender column of length $L$, modulus $E$, cross-sectional dimensions, and end support types, asking for critical buckling load $P_{\text{cr}}$ or critical stress $\sigma_{\text{cr}}$.
- **3-Minute Steps:**
  1. Identify the weak-axis moment of inertia $I_{\min}$ (smallest $I$ of the cross section).
  2. Pick $K$ from end supports: pinned-pinned ($1.0$), fixed-fixed ($0.5$), fixed-pinned ($0.7$), fixed-free ($2.0$).
  3. Compute $P_{\text{cr}} = \dfrac{\pi^2 E I_{\min}}{(K L)^2}$ and verify $\sigma_{\text{cr}} = P_{\text{cr}}/A < \sigma_y$.
- **Traps & conventions:** Using $I_{\max}$ instead of $I_{\min}$ on a rectangular or I-beam section, or forgetting to square $K$ in the denominator.
- **Sanity check:** Fixed-fixed holds $4\times$ the pinned-pinned load; fixed-free holds $\frac{1}{4}$ of the pinned-pinned load.

### Pattern 6: Simple and Physical Pendulum
- **Spot it:** Swinging bob, rod, disk, or rigid body about a pivot $O$, asking for small-angle period $T$ or frequency.
- **3-Minute Steps:**
  1. For a simple pendulum, use $T_0 = 2\pi\sqrt{l/g}$ directly.
  2. For a physical pendulum, find $I_O = I_G + md^2$ via the parallel-axis theorem, compute $l_{\text{eq}} = I_O/(md)$, and plug into $T_0 = 2\pi\sqrt{l_{\text{eq}}/g}$.
  3. Convert initial angle $\theta_0$ from degrees to radians before writing $\theta(t)$.
- **Traps & conventions:** Using $I_G$ instead of $I_O$ about the pivot, or substituting $L$ instead of $d = L/2$ for the center-of-mass distance of a uniform rod.
- **Sanity check:** For any physical pendulum, $l_{\text{eq}} > d$ must hold.

## Appendix A. Formula sheet

### Mechanical vibrations (free and forced)
| Relation | Formula | Symbols and units |
|---|---|---|
| Static equilibrium (vertical spring) | $mg = k\ell \implies \omega_0 = \sqrt{\dfrac{k}{m}} = \sqrt{\dfrac{g}{\ell}}$ | $m$ ($\text{kg}$ or $\text{slug}$), $k$ ($\text{N/m}$ or $\text{lb/ft}$), $\ell$ ($\text{m}$ or $\text{ft}$) |
| Governing SDOF ODE | $m y'' + \gamma y' + k y = f(t)$ | $\gamma$ or $c$ ($\text{N}\cdot\text{s/m}$ or $\text{lb}\cdot\text{s/ft}$), $f(t)$ ($\text{N}$ or $\text{lb}$) |
| Critical damping and damping ratio | $\gamma_c = 2\sqrt{mk}$, $\quad \zeta = \dfrac{\gamma}{\gamma_c} = \dfrac{\gamma}{2\sqrt{mk}}$ | $\zeta < 1$ underdamped, $\zeta = 1$ critical, $\zeta > 1$ overdamped |
| Damped frequency and quasi-period | $\omega_d = \omega_0\sqrt{1 - \zeta^2}$, $\quad T_d = \dfrac{2\pi}{\omega_d}$ | $\omega_d$ ($\text{rad/s}$), $T_d$ ($\text{s}$) |
| Logarithmic decrement | $\delta_{\text{log}} = \dfrac{1}{n}\ln\left(\dfrac{y_0}{y_n}\right) = \dfrac{2\pi\zeta}{\sqrt{1-\zeta^2}}$ | $\zeta = \dfrac{\delta_{\text{log}}}{\sqrt{4\pi^2 + \delta_{\text{log}}^2}}$ |
| Undamped beats ($y(0)=y'(0)=0$) | $y(t) = \dfrac{F}{2\bar{\omega}\beta}\sin(\beta t)\sin(\bar{\omega} t)$ | $\bar{\omega} = \dfrac{\omega_1+\omega_0}{2}$, $\beta = \dfrac{\omega_1-\omega_0}{2}$, $T_{\text{beat}} = \dfrac{\pi}{|\beta|}$ |
| Pure resonance ($\gamma = 0, \omega_1 = \omega_0$) | $y(t) = \dfrac{F}{2\omega_0} t \sin(\omega_0 t)$ | $F = F_0/m$ |
| Dynamic magnification and phase | $M(r) = \dfrac{1}{\sqrt{(1-r^2)^2 + (2\zeta r)^2}}$, $\tan\phi = \dfrac{2\zeta r}{1-r^2}$ | $r = \omega_1/\omega_0$, $R_{\text{ss}} = (F_0/k)M(r)$ |
| Practical resonance ($0 < \zeta < 1/\sqrt{2}$) | $\omega_r = \omega_0\sqrt{1 - 2\zeta^2}$, $\quad M_{\max} = \dfrac{1}{2\zeta\sqrt{1-\zeta^2}}$ | No peak if $\zeta \ge 1/\sqrt{2}$ |

### RLC circuits
| Relation | Formula | Symbols and units |
|---|---|---|
| Series RLC (KVL) | $L q'' + R q' + \dfrac{1}{C} q = E(t)$, $\quad i = q'$ | $L$ ($\text{H}$), $R$ ($\Omega$), $C$ ($\text{F}$), $E$ ($\text{V}$), $q$ ($\text{C}$) |
| Parallel RLC (KCL) | $C v'' + \dfrac{1}{R} v' + \dfrac{1}{L} v = I_S'(t)$ | $v$ ($\text{V}$), $I_S$ ($\text{A}$) |
| Resonant frequency and critical $R$ | $\omega_0 = \dfrac{1}{\sqrt{LC}}$, $\quad R_{c,\text{ser}} = 2\sqrt{\dfrac{L}{C}}$, $\quad R_{c,\text{par}} = \dfrac{1}{2}\sqrt{\dfrac{L}{C}}$ | $f_0 = \dfrac{\omega_0}{2\pi}$ ($\text{Hz}$) |
| Series AC impedance | $Z = \sqrt{R^2 + \left(\omega L - \dfrac{1}{\omega C}\right)^2}$, $\quad I_{\max} = \dfrac{E_0}{Z}$ | $\tan\phi = \dfrac{\omega L - 1/(\omega C)}{R}$ |

### Structural mechanics and pendulums
| Relation | Formula | Symbols and units |
|---|---|---|
| Euler-Bernoulli beam ODE | $EI y^{(4)} = w(x)$, $\quad EI y'' = -M(x)$ ($y, w$ downward) | $E$ ($\text{Pa}$), $I$ ($\text{m}^4$), $w$ ($\text{N/m}$) |
| Euler critical buckling load | $P_{\text{cr}} = \dfrac{\pi^2 E I_{\min}}{(K L)^2}$, $\quad \sigma_{\text{cr}} = \dfrac{\pi^2 E}{(K L / r_g)^2}$ | $K \in \{1.0, 0.5, 0.7, 2.0\}$, $r_g = \sqrt{I/A}$ |
| Simple pendulum (small angle) | $\theta'' + \dfrac{g}{l}\theta = 0$, $\quad T_0 = 2\pi\sqrt{\dfrac{l}{g}}$ | $\theta$ ($\text{rad}$), $l$ ($\text{m}$), $g = 9.81\ \text{m/s}^2$ |
| Physical pendulum (small angle) | $I_O \theta'' + mgd\,\theta = 0$, $\quad l_{\text{eq}} = \dfrac{I_O}{md} = d + \dfrac{k_G^2}{d}$ | $I_O = I_G + md^2$, $T_0 = 2\pi\sqrt{\dfrac{l_{\text{eq}}}{g}}$ |

## Appendix B. Board traps

1. **Using pounds-force as mass in US customary spring problems:** Weight $W = 8\ \text{lb}$ gives $m = W/g = 8/32 = 0.25\ \text{slug}$, never $m = 8$.
2. **Mixing inches and feet in $k$ and $y(0)$:** If $W = 8\ \text{lb}$ stretches a spring $6\ \text{in.}$, $k = 8/6\ \text{lb/in.} = 16\ \text{lb/ft}$. Never pair $k$ in $\text{lb/in.}$ with $m$ in slugs (which uses feet).
3. **Leaving $+mg$ in the vertical spring ODE:** Once $y(t)$ is measured from static equilibrium, $mg - k\ell = 0$ cancels gravity out completely. Including $+mg$ double-counts the weight.
4. **Assuming critically damped or overdamped motion never crosses $y = 0$:** Both regimes can cross equilibrium once if the initial velocity pushes strongly enough toward $y = 0$.
5. **Confusing natural frequency $\omega_0$, damped frequency $\omega_d$, and practical resonance frequency $\omega_r$:** Always check $\omega_r < \omega_d < \omega_0$, and remember $\omega_r$ exists only when $\zeta < 1/\sqrt{2} \approx 0.7071$.
6. **Forgetting to divide by $m$ when using monic forced formulas:** In $y'' + 2\delta y' + \omega_0^2 y = F\cos\omega_1 t$, $F = F_0/m$ and $\delta = \gamma/(2m)$.
7. **Confusing capacitance $C$ with stiffness $k$ in the RLC analogy:** In $Lq'' + Rq' + (1/C)q = E(t)$, the stiffness analog is $1/C$, not $C$.
8. **Confusing series vs. parallel RLC damping limits:** Removing the resistor ($R \to \infty$) removes damping in a parallel RLC circuit, whereas shorting the resistor ($R \to 0$) removes damping in a series RLC circuit.
9. **Mixing up charge $q(t)$ and current $i(t)$ in RLC answers:** Read carefully whether the problem asks for capacitor charge $q(t)$ or loop current $i(t) = q'(t)$.
10. **Applying wrong boundary conditions at a cantilever free tip:** A free tip has zero moment ($y''(L) = 0$) and zero shear ($y'''(L) = 0$), never zero deflection or zero slope.
11. **Using $I_{\max}$ instead of $I_{\min}$ in Euler buckling:** A column buckles about its weakest axis (smallest moment of inertia $I_{\min}$), and $K$ must be squared in $P_{\text{cr}} = \pi^2 EI / (KL)^2$.
12. **Plugging degrees into pendulum ODEs or using $I_G$ instead of $I_O$:** Always convert $\theta_0$ to radians, and always apply the parallel-axis theorem $I_O = I_G + md^2$ about the pivot $O$.

## Appendix C. Source index

### Kohler and Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed.)
| Section | Book pages | PDF pages | Where used in this pack |
|---|---|---|---|
| Sec. 3.6: Unforced Mechanical Vibrations | 142-153 | 159-170 | Sections 1.1-1.2, 2.1-2.2, Worked Examples 1(a)-(b), 2(a), Fig. `aho-01` |
| Sec. 3.10: Forced Mechanical Vibrations, Electrical Networks, and Resonance | 174-187 | 191-204 | Sections 3.1-3.3, 4.1-4.2, Worked Examples 4(a)-(b), Figs. `aho-03`, `aho-05` |
| Ch. 3 Project 3: Linear Two-Point Boundary Value Problems | 209-210 | 226-227 | Section 5.2 (BVP existence/uniqueness motivation for column buckling) |
| Ch. 3 Project 4: Vibrations of a Clamped-End Beam | 210-211 | 227-228 | Section 5.1 (Euler-Bernoulli beam equation and clamped BCs) |
| Sec. 6.1: Nonlinear Systems (The Pendulum) | 393-397 | 410-414 | Section 6.1 (simple pendulum moment balance and nonlinear ODE) |

### Differential Equations 2 Take Home Problems, Day 15
| Item | Page | Content | Where used in this pack |
|---|---|---|---|
| Item 35 | p. 2 | Free damped machine oscillation $x'' + 2x' + 2x = 0$, $x(0) = 0$, $x'(0) = 1$ | Section 2.2, Worked Example 2(b) |
| All other items | pp. 1-4 | First-order ODEs, first-order applications, and pure higher-order ODE solving | Not used here (filed in [[First-Order ODEs]], [[Applications of First-Order ODEs]], and [[Higher-Order Linear ODEs]]) |

### Figure inventory
| Figure file | Section | Basis |
|---|---|---|
| `aho-01-spring-mass-equilibrium.webp` | Section 1 | Drawn from Kohler & Johnson Sec. 3.6, Figs. 3.7-3.9 (pp. 142-144) |
| `aho-02-free-damping-regimes.webp` | Section 2 | Computed from exact analytical solutions for $\omega_0 = 5\ \text{rad/s}$ across $\zeta = 0, 0.2, 1.0, 1.6$ |
| `aho-03-beats-and-resonance.webp` | Section 3 | Computed from Kohler & Johnson Sec. 3.10, Examples 1-2 and Fig. 3.16 (pp. 176-180) |
| `aho-04-magnification-curves.webp` | Section 3 | Computed from $M(r)$ and $\phi(r)$ across $\zeta = 0.1, 0.2, 0.4, 1/\sqrt{2}, 1.0$ |
| `aho-05-rlc-and-analogy.webp` | Section 4 | Drawn from Kohler & Johnson Sec. 3.10, Figs. 3.18-3.19 (pp. 182-183) |
| `aho-06-beam-and-buckling-bvp.webp` | Section 5 | Computed from Worked Example 7 cantilever elastic curve and pinned-pinned buckling modes $n = 1, 2, 3$ |
| `aho-07-pendulum-linearization.webp` | Section 6 | Drawn pendulum geometry and numerical integration (`scipy.integrate.solve_ivp`) vs. small-angle linearization |
