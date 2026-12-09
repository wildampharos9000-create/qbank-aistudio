---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Control Engineering
semester: 4th Year - 1st Semester
topic: "Modeling, stability & PID controllers"
subtopic:
  - "Transfer functions, block diagrams & state-space"
  - "Time/frequency response, Routh-Hurwitz, Root Locus & Bode"
  - "PID tuning, instrumentation & final control elements"
concepts:
  - state-space representation (A, B, C, D) and phase-variable canonical form
  - state-space to transfer function conversion and hidden pole-zero cancellation
  - Jacobian linearization of nonlinear plants around an operating point
  - state transition matrix Phi(t) = e^(At), zero-input and zero-state response
  - internal asymptotic stability vs. BIBO stability
  - Kalman controllability and observability rank tests and state-feedback pole placement
  - Routh-Hurwitz stability array, cubic shortcut, and Special Cases 1 and 2
  - stability gain range (K_min, K_max) and jw-axis oscillation frequency
  - Root Locus angle and magnitude conditions, asymptotes, breakaway points, and pole-zero shaping
  - Bode straight-line magnitude and phase plots, corner frequencies, and resonant peak
  - Gain Margin (GM), Phase Margin (PM), crossover frequencies, and Nyquist stability criterion
  - standard (ISA) vs. parallel PID transfer functions and Ziegler-Nichols Methods 1 and 2
  - integrator anti-windup, derivative-on-measurement, and derivative filtering
  - fail-safe control valve selection (FO/FC/FL), Cv and Kv sizing, and inherent flow characteristics
  - self-acting thermal plant temperature control loops and over-temperature protection
sources:
  - "Katsuhiko Ogata, Modern Control Engineering (5th ed., Prentice Hall), Ch. 2, 5-10"
  - "Norman S. Nise, Control Systems Engineering (8th ed., Wiley), Ch. 3, 6, 8-12"
  - "Richard C. Dorf & Robert H. Bishop, Modern Control Systems (13th ed., Pearson), Ch. 3, 6-9, 11"
  - "Dale E. Seborg, Thomas F. Edgar, Duncan A. Mellichamp & Francis J. Doyle III, Process Dynamics and Control (4th ed., Wiley), Ch. 8-12"
  - "CHED Memorandum Order No. 97, s. 2017 (BSME Control Engineering course syllabus)"
status: unread
board-subject: PIPE
tags:
  - control-engineering
  - state-space
  - routh-hurwitz
  - root-locus
  - bode-plot
  - nyquist
  - pid-tuning
  - control-valves
  - reading-pack
needs:
  - "[[Control systems]]"
  - "[[Systems of ODEs]]"
---

# Modeling, stability & PID controllers

> [!abstract] Overview
> - **Section 1 (State-space modeling and conversion with transfer functions):** Extending $\mathbf{y}' = P\mathbf{y} + \mathbf{g}$ from [[Systems of ODEs]] to $\dot{\mathbf{x}} = A\mathbf{x} + B\mathbf{u}$ and $\mathbf{y} = C\mathbf{x} + D\mathbf{u}$, controllable and observable canonical forms, state-space-to-transfer-function conversion with hidden pole-zero cancellation, and Jacobian linearization (Worked Example 1).
> - **Section 2 (State-space time response, controllability, and observability):** State transition matrix $\Phi(t) = e^{At} = \mathcal{L}^{-1}\{(sI - A)^{-1}\}$, zero-input vs. zero-state response, internal vs. BIBO stability, Kalman controllability and observability rank tests, and state-feedback pole placement (Worked Example 2).
> - **Section 3 (Routh-Hurwitz stability criterion and gain bounds):** Full Routh array construction, cubic stability shortcut, Special Case 1 ($\varepsilon$-method), Special Case 2 (all-zero row and auxiliary polynomial), and solving for stability gain limits $K_{\max}$ and oscillation frequency $\omega_{\text{osc}}$ (Worked Example 3).
> - **Section 4 (Root Locus analysis and pole-zero design):** Angle and magnitude conditions, complete sketching rules (real-axis segments, asymptotes, breakaway points, $j\omega$-axis crossings), damping-ratio design, and lead/lag compensation effects (Worked Example 4).
> - **Section 5 (Frequency response: Bode plots, Nyquist criterion, and stability margins):** Decibel magnitude and phase asymptotes, Gain Margin ($GM$), Phase Margin ($PM$), crossover frequencies, and the Nyquist criterion $Z = N + P$ (Worked Example 5).
> - **Section 6 (PID controller tuning and practical implementation):** Standard (ISA) vs. parallel PID forms, FOPDT process reaction curves, Ziegler-Nichols Method 1 (open-loop) and Method 2 (closed-loop ultimate gain), anti-windup, derivative kick, and derivative filtering (Worked Example 6).
> - **Section 7 (Industrial instrumentation, control valves, and final control elements):** Fail-safe valve action (FO/FC/FL), liquid $C_v$ and $K_v$ valve sizing, inherent vs. installed flow characteristics, pneumatic actuators with positioners, and self-acting thermal plant temperature loops with over-temperature protection (Worked Example 7).
> - **Practice and reference tools:** Seven folded self-checks (Section 8), the Board-Exam Solving Guide (Under 3 Minutes), Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index and figure inventory).

**Sources.** This pack continues directly from [[Control systems]] using standard undergraduate control and process-control references cited by chapter: Katsuhiko Ogata, *Modern Control Engineering* (5th ed., Prentice Hall, Ch. 2, 5-10), cited as *(Ogata Ch. n)*; Norman S. Nise, *Control Systems Engineering* (8th ed., Wiley, Ch. 3, 6, 8-12), cited as *(Nise Ch. n)*; Richard C. Dorf and Robert H. Bishop, *Modern Control Systems* (13th ed., Pearson, Ch. 3, 6-9, 11), cited as *(Dorf & Bishop Ch. n)*; Dale E. Seborg, Thomas F. Edgar, Duncan A. Mellichamp, and Francis J. Doyle III, *Process Dynamics and Control* (4th ed., Wiley, Ch. 8-12), cited as *(Seborg et al. Ch. n)*; and CHED Memorandum Order No. 97, Series of 2017 (BSME curriculum), cited as *(CHED CMO 97 s. 2017)*.

**How to read this pack.** Sections 1 and 2 build modern time-domain state-space analysis on top of [[Systems of ODEs]]. Sections 3, 4, and 5 develop the three classical stability and design tools (Routh-Hurwitz, Root Locus, and Bode/Nyquist frequency response) on top of the transfer-function models from [[Control systems]]. Sections 6 and 7 bring the theory down to plant hardware: tuning industrial PID loops and sizing or selecting control valves and self-acting thermal regulators. Work through Sections 3 and 5 before Section 6, because Ziegler-Nichols closed-loop tuning uses the exact Routh boundary ($K_{\text{crit}}, \omega_{\text{osc}}$) and phase crossover frequency ($\omega_{pc}$).

**Assumed background.** Transfer functions $G(s) = C(s)/R(s)$, canonical closed-loop reduction $T(s) = G/(1 + GH)$, first- and second-order step specifications ($\tau, \zeta, \omega_n, \%OS, t_s$), BIBO stability, and basic P/PI/PID actions from [[Control systems]]; first-order vector ODEs $\mathbf{y}' = P\mathbf{y} + \mathbf{g}$, companion matrices, eigenvalues, the matrix exponential $e^{At}$, and Jacobian linearization from [[Systems of ODEs]]. Sensor electronics and signal conditioning continue in [[Sensors, encoders & signal conditioning]]; electromechanical drives continue in [[Actuators, power electronics & drives]].

## 1. State-space modeling and conversion with transfer functions

Consider a steam boiler drum feeding a superheater, or a two-mass vehicle suspension moving over a rough road. A transfer function $G(s) = C(s)/R(s)$ from [[Control systems]] connects one scalar input to one scalar output under **zero initial conditions**. Inside that boiler or suspension, however, multiple energy-storage elements interact at once: drum water level, steam pressure, and metal temperature in the boiler, or sprung-mass position, unsprung-mass position, and both velocities in the suspension. If a controller only watches the single input-output transfer function, it cannot track nonzero initial states, handle multi-input multi-output (MIMO) coupling, or detect an internal variable that is growing toward a mechanical limit while the measured output stays calm. **State-space modeling** keeps every internal energy-storage variable visible in one compact matrix system *(Ogata Ch. 2; Nise Ch. 3)*.

> [!tip] Quick fact
> Transfer functions work only for **linear, time-invariant (LTI), single-input single-output (SISO)** systems with **zero initial conditions**. State-space equations handle **nonzero initial conditions**, **multi-input multi-output (MIMO)** plants, **time-varying** parameters, and **internal mode visibility** *(Ogata Ch. 2; Nise Ch. 3)*.

### 1.1 State variables and standard LTI state-space equations

In [[Systems of ODEs]], we rewrote an $n$-th order scalar ODE as a first-order vector system $\mathbf{y}'(t) = P(t)\mathbf{y}(t) + \mathbf{g}(t)$. Control engineering uses the exact same structure with standard letters: $\mathbf{x}(t)$ for the internal state vector, $\mathbf{u}(t)$ for the control input vector, and $\mathbf{y}(t)$ for the measured output vector *(Ogata Ch. 2; Dorf & Bishop Ch. 3)*.

> [!info] State, state variables, and LTI state-space model
> The **state** of a dynamic system is the smallest set of variables $x_1(t), x_2(t), \dots, x_n(t)$ (the **state variables**) whose values at $t = t_0$, together with the input $\mathbf{u}(t)$ for $t \ge t_0$, completely determine the future behavior of the system for all $t \ge t_0$.
>
> For a continuous-time LTI system with $n$ states, $r$ inputs, and $m$ outputs, the **state equation** and **output equation** are:
>
> $$\dot{\mathbf{x}}(t) = A\mathbf{x}(t) + B\mathbf{u}(t), \qquad \mathbf{y}(t) = C\mathbf{x}(t) + D\mathbf{u}(t)$$
>
> where $A$ ($n \times n$) is the **system (state) matrix**, $B$ ($n \times r$) is the **input matrix**, $C$ ($m \times n$) is the **output matrix**, and $D$ ($m \times r$) is the **direct transmission (feedthrough) matrix**. For most physical mechanical and thermal plants (strictly proper transfer functions), $D = 0$.
>
> *(Ogata Ch. 2; Nise Ch. 3)*

In physical modeling, the number of state variables $n$ equals the number of **independent energy-storage elements** in the plant: each independent mass (kinetic energy) or spring (potential energy) contributes one state, each independent capacitor (electric field) or inductor (magnetic field) contributes one state, and each independent thermal capacitance or hydraulic tank contributes one state *(Nise Ch. 3)*.

![[ce-pid-01-state-space-architecture.webp|580]]
*(a) Vector state-space block diagram showing the integrator bank and matrices $A, B, C, D$. (b) Controllable canonical (phase-variable) realization of $G(s) = (2s+10)/(s^3+6s^2+11s+6)$ from Worked Example 1a. Synthesized from Ogata Ch. 2 and Nise Ch. 3.*

### 1.2 Converting transfer functions to state-space (canonical forms)

A single transfer function has infinitely many valid state-space representations (related by any invertible coordinate change $\mathbf{x} = P\mathbf{z}$). Two standard forms let you write $(A, B, C, D)$ directly by inspection from a strictly proper $n$-th order transfer function *(Ogata Ch. 2; Nise Ch. 3)*:

$$G(s) = \frac{Y(s)}{U(s)} = \frac{b_{n-1}s^{n-1} + b_{n-2}s^{n-2} + \dots + b_1 s + b_0}{s^n + a_{n-1}s^{n-1} + \dots + a_1 s + a_0}$$

1. **Controllable canonical (phase-variable) form:** Introduce an intermediate signal $X_1(s)$ such that $X_1(s)/U(s) = 1/(s^n + a_{n-1}s^{n-1} + \dots + a_0)$ and $Y(s) = (b_{n-1}s^{n-1} + \dots + b_0)X_1(s)$. Setting $x_1 = x_1$, $x_2 = \dot{x}_1$, ..., $x_n = x_1^{(n-1)}$ yields the **companion matrix** from [[Systems of ODEs]] Section 1.2:
   $$A = \begin{bmatrix} 0 & 1 & 0 & \dots & 0 \\ 0 & 0 & 1 & \dots & 0 \\ \vdots & \vdots & \vdots & \ddots & \vdots \\ 0 & 0 & 0 & \dots & 1 \\ -a_0 & -a_1 & -a_2 & \dots & -a_{n-1} \end{bmatrix}, \quad B = \begin{bmatrix} 0 \\ 0 \\ \vdots \\ 0 \\ 1 \end{bmatrix}, \quad C = \begin{bmatrix} b_0 & b_1 & \dots & b_{n-1} \end{bmatrix}, \quad D = 0$$
2. **Observable canonical form:** Take the dual transpose of the controllable form: $A_{\text{obs}} = A_{\text{ctrl}}^T$, $B_{\text{obs}} = C_{\text{ctrl}}^T$, and $C_{\text{obs}} = B_{\text{ctrl}}^T$.
3. **Proper (non-strictly-proper) transfer functions ($m = n$):** If the numerator and denominator have the same degree $n$, perform **polynomial long division** first to split off the constant $b_n$: $G(s) = b_n + G_{\text{sp}}(s)$. Set $D = b_n$, then build $(A, B, C)$ from the strictly proper remainder $G_{\text{sp}}(s)$ *(Ogata Ch. 2)*.

> [!tip] Quick fact
> Before reading off the companion matrix rows $[-a_0, -a_1, \dots, -a_{n-1}]$, always divide numerator and denominator by the leading coefficient so the denominator is **monic** (coefficient of $s^n$ equals $1$). Missing powers of $s$ get $0$ in their slots *(Nise Ch. 3)*.

### 1.3 Converting state-space to transfer function and hidden cancellations

Taking the unilateral Laplace transform of $\dot{\mathbf{x}} = A\mathbf{x} + B\mathbf{u}$ and $\mathbf{y} = C\mathbf{x} + D\mathbf{u}$ with **zero initial conditions** ($\mathbf{x}(0) = \mathbf{0}$) gives $s\mathbf{X}(s) = A\mathbf{X}(s) + B\mathbf{U}(s)$, so $(sI - A)\mathbf{X}(s) = B\mathbf{U}(s)$ and $\mathbf{X}(s) = (sI - A)^{-1}B\mathbf{U}(s)$. Substituting into $\mathbf{Y}(s) = C\mathbf{X}(s) + D\mathbf{U}(s)$ yields the **transfer matrix** (or scalar transfer function for SISO) *(Ogata Ch. 2; Nise Ch. 3)*:

$$G(s) = \frac{Y(s)}{U(s)} = C(sI - A)^{-1}B + D = \frac{C\,\text{adj}(sI - A)\,B}{\det(sI - A)} + D$$

Notice the denominator: $\det(sI - A) = 0$ is the exact **characteristic equation** of matrix $A$ from [[Systems of ODEs]] Section 3. Every pole of $G(s)$ is therefore an **eigenvalue of $A$**. The converse, however, is not always true: if a factor $(s - \lambda_k)$ appears in both $C\,\text{adj}(sI - A)\,B$ and $\det(sI - A)$, it cancels out of $G(s)$. That mode $e^{\lambda_k t}$ disappears from the input-output transfer function even though it still exists inside the physical state $\mathbf{x}(t)$ *(Ogata Ch. 2; Dorf & Bishop Ch. 3)*.

### 1.4 Linearizing nonlinear physical plants via Jacobians

Real mechanical and thermal systems are nonlinear: valve flow varies with $\sqrt{\Delta P}$, radiation heat transfer varies with $T^4$, and pendulum restoring torque varies with $\sin\theta$. To apply linear control design around a steady operating point $(\mathbf{x}_0, \mathbf{u}_0)$ where $\mathbf{f}(\mathbf{x}_0, \mathbf{u}_0) = \mathbf{0}$, define small deviations $\delta\mathbf{x} = \mathbf{x} - \mathbf{x}_0$ and $\delta\mathbf{u} = \mathbf{u} - \mathbf{u}_0$. Expanding $\dot{\mathbf{x}} = \mathbf{f}(\mathbf{x}, \mathbf{u})$ and $\mathbf{y} = \mathbf{h}(\mathbf{x}, \mathbf{u})$ in a first-order Taylor series (generalizing the autonomous Jacobian linearization in [[Systems of ODEs]] Section 6.2) yields *(Ogata Ch. 2; Seborg et al. Ch. 4)*:

$$\delta\dot{\mathbf{x}} = A\,\delta\mathbf{x} + B\,\delta\mathbf{u}, \qquad \delta\mathbf{y} = C\,\delta\mathbf{x} + D\,\delta\mathbf{u}$$

where the four constant matrices are the **Jacobian matrices** evaluated at $(\mathbf{x}_0, \mathbf{u}_0)$:

$$A = \left.\frac{\partial \mathbf{f}}{\partial \mathbf{x}}\right|_{(\mathbf{x}_0, \mathbf{u}_0)}, \quad B = \left.\frac{\partial \mathbf{f}}{\partial \mathbf{u}}\right|_{(\mathbf{x}_0, \mathbf{u}_0)}, \quad C = \left.\frac{\partial \mathbf{h}}{\partial \mathbf{x}}\right|_{(\mathbf{x}_0, \mathbf{u}_0)}, \quad D = \left.\frac{\partial \mathbf{h}}{\partial \mathbf{u}}\right|_{(\mathbf{x}_0, \mathbf{u}_0)}$$

> [!example] Worked Example 1. Canonical State-Space Realization and Transfer-Function Recovery
> *(Adapted from Ogata Ch. 2 and Nise Ch. 3)*
>
> **(a)** Write the controllable canonical (phase-variable) state-space representation for the third-order plant:
>
> $$G(s) = \frac{2s + 10}{s^3 + 6s^2 + 11s + 6}$$
>
> **(b)** A second-order system has state matrices:
>
> $$A = \begin{bmatrix} 0 & 1 \\ -8 & -6 \end{bmatrix}, \quad B = \begin{bmatrix} 0 \\ 1 \end{bmatrix}, \quad C = \begin{bmatrix} 4 & 1 \end{bmatrix}, \quad D = 0$$
>
> Find the eigenvalues of $A$ and the transfer function $G(s) = C(sI - A)^{-1}B + D$, and explain what happens to the poles.
>
> **Basis:** Both systems are continuous-time LTI SISO plants; transfer functions assume zero initial conditions.
>
> **Part (a) Step 1: Identify monic denominator and numerator coefficients.**
> Order $n = 3$. Denominator: $a_2 = 6$, $a_1 = 11$, $a_0 = 6$. Numerator: $b_2 = 0$, $b_1 = 2$, $b_0 = 10$. Because $\deg(\text{num}) < \deg(\text{den})$, $D = 0$.
>
> **Part (a) Step 2: Assemble the controllable canonical matrices.**
>
> $$A = \begin{bmatrix} 0 & 1 & 0 \\ 0 & 0 & 1 \\ -6 & -11 & -6 \end{bmatrix}, \quad B = \begin{bmatrix} 0 \\ 0 \\ 1 \end{bmatrix}, \quad C = \begin{bmatrix} 10 & 2 & 0 \end{bmatrix}, \quad D = 0$$
>
> **Part (b) Step 1: Form $(sI - A)$ and compute its determinant (eigenvalues).**
>
> $$sI - A = \begin{bmatrix} s & -1 \\ 8 & s + 6 \end{bmatrix}$$
>
> $$\det(sI - A) = s(s + 6) - (-1)(8) = s^2 + 6s + 8 = (s + 2)(s + 4) = 0$$
>
> Eigenvalues of $A$: $\lambda_1 = -2$, $\lambda_2 = -4$.
>
> **Part (b) Step 2: Invert $(sI - A)$ using the $2 \times 2$ adjugate formula.**
>
> $$(sI - A)^{-1} = \frac{1}{(s + 2)(s + 4)} \begin{bmatrix} s + 6 & 1 \\ -8 & s \end{bmatrix}$$
>
> **Part (b) Step 3: Compute $G(s) = C(sI - A)^{-1}B + D$.**
>
> $$G(s) = \frac{1}{(s + 2)(s + 4)} \begin{bmatrix} 4 & 1 \end{bmatrix} \begin{bmatrix} s + 6 & 1 \\ -8 & s \end{bmatrix} \begin{bmatrix} 0 \\ 1 \end{bmatrix} = \frac{1}{(s + 2)(s + 4)} \begin{bmatrix} 4 & 1 \end{bmatrix} \begin{bmatrix} 1 \\ s \end{bmatrix} = \frac{s + 4}{(s + 2)(s + 4)} = \frac{1}{s + 2}$$
>
> > [!success] Answer
> > **(a)** $A = \begin{bmatrix} 0 & 1 & 0 \\ 0 & 0 & 1 \\ -6 & -11 & -6 \end{bmatrix}$, $B = \begin{bmatrix} 0 \\ 0 \\ 1 \end{bmatrix}$, $C = \begin{bmatrix} 10 & 2 & 0 \end{bmatrix}$, $D = 0$.
> > **(b)** Eigenvalues of $A$ are $\lambda_1 = -2$ and $\lambda_2 = -4$, while the transfer function simplifies to **$G(s) = \dfrac{1}{s + 2}$** because the factor $(s + 4)$ cancels. The internal mode $e^{-4t}$ still decays inside $\mathbf{x}(t)$ when excited by nonzero initial conditions, even though it is invisible in $G(s)$.

## 2. State-space response and structural properties

Writing $\dot{\mathbf{x}} = A\mathbf{x} + B\mathbf{u}$ is only half the job. An engineer next needs to predict how the state evolves from a nonzero starting point, check whether the actuator can actually steer every internal mode, and check whether the sensors can detect every internal mode.

### 2.1 State transition matrix $\Phi(t)$ and complete time response

In [[Systems of ODEs]] Section 4, we showed that the matrix exponential $e^{At}$ propagates any constant-coefficient linear system forward in time. In control engineering, $e^{At}$ is called the **state transition matrix** $\Phi(t)$ *(Ogata Ch. 9; Nise Ch. 4)*.

> [!info] State transition matrix $\Phi(t)$ and complete state response
> For $\dot{\mathbf{x}}(t) = A\mathbf{x}(t) + B\mathbf{u}(t)$ with initial state $\mathbf{x}(0)$, the **state transition matrix** is:
>
> $$\Phi(t) = e^{At} = \mathcal{L}^{-1}\!\left\{(sI - A)^{-1}\right\}$$
>
> Applying the Laplace transform $\mathbf{X}(s) = (sI - A)^{-1}\mathbf{x}(0) + (sI - A)^{-1}B\mathbf{U}(s)$ and inverting gives the complete time-domain solution:
>
> $$\mathbf{x}(t) = \underbrace{e^{At}\mathbf{x}(0)}_{\text{zero-input response}} + \underbrace{\int_0^t e^{A(t-\tau)}B\mathbf{u}(\tau)\,d\tau}_{\text{zero-state response}}$$
>
> *(Ogata Ch. 9; Dorf & Bishop Ch. 3)*

The **zero-input response** $e^{At}\mathbf{x}(0)$ is the free decay from stored initial energy with $\mathbf{u}(t) = \mathbf{0}$. The **zero-state response** is the forced motion driven by $\mathbf{u}(t)$ starting from $\mathbf{x}(0) = \mathbf{0}$. For hand calculations on $2 \times 2$ or $3 \times 3$ matrices, computing $\Phi(t) = \mathcal{L}^{-1}\{(sI - A)^{-1}\}$ via partial fractions is usually faster than diagonalization.

### 2.2 Internal (asymptotic) stability vs. BIBO stability

In [[Control systems]] Section 6.1, a transfer function $G(s)$ is **BIBO stable** if all its poles lie strictly in the open left-half $s$-plane (LHP). A state-space model is **internally (asymptotically) stable** if **every eigenvalue of $A$** has a strictly negative real part ($\text{Re}(\lambda_i) < 0$ for all $i = 1, \dots, n$), so that $e^{At}\mathbf{x}(0) \to \mathbf{0}$ for every initial state $\mathbf{x}(0)$ *(Ogata Ch. 9; Dorf & Bishop Ch. 6)*.

> [!tip] Quick fact
> **Internal (asymptotic) stability implies BIBO stability**, because every pole of $G(s)$ is an eigenvalue of $A$. The reverse fails whenever an **unstable RHP eigenvalue** cancels a zero in $C(sI - A)^{-1}B$: $G(s)$ looks BIBO-stable while an internal state grows exponentially to saturation or failure *(Ogata Ch. 9)*.

### 2.3 Controllability, observability, and pole placement

Suppose a two-tank thermal system has one heater and one temperature sensor. Can that single heater steer *both* tank temperatures independently to any desired values? Can that single sensor let us reconstruct *both* tank temperatures from its output history? Rudolf Kalman answered both questions with two algebraic rank tests *(Ogata Ch. 9; Nise Ch. 12)*.

> [!info] Kalman controllability and observability criteria
> For an $n$-th order LTI system $\dot{\mathbf{x}} = A\mathbf{x} + B\mathbf{u}$, $\mathbf{y} = C\mathbf{x} + D\mathbf{u}$:
>
> - **Controllability matrix:** $\mathcal{C} = \begin{bmatrix} B & AB & A^2 B & \dots & A^{n-1}B \end{bmatrix}$. The system is **completely state controllable** if and only if $\text{rank}(\mathcal{C}) = n$ (for SISO where $\mathcal{C}$ is $n \times n$, this reduces to $\det(\mathcal{C}) \ne 0$).
> - **Observability matrix:** $\mathcal{O} = \begin{bmatrix} C \\ CA \\ CA^2 \\ \vdots \\ CA^{n-1} \end{bmatrix}$. The system is **completely observable** if and only if $\text{rank}(\mathcal{O}) = n$ (for SISO where $\mathcal{O}$ is $n \times n$, this reduces to $\det(\mathcal{O}) \ne 0$).
>
> *(Ogata Ch. 9; Nise Ch. 12)*

Why do these rank tests matter? If a system is **completely state controllable**, full-state feedback $u = -K\mathbf{x} + r$ (where $K = [k_1, k_2, \dots, k_n]$ is a constant gain row vector) turns the closed-loop state matrix into $A_{\text{cl}} = A - BK$. Because $\text{rank}(\mathcal{C}) = n$, you can choose $K$ to place the closed-loop eigenvalues $\det(sI - (A - BK)) = 0$ at **any** desired locations in the $s$-plane (complex poles in conjugate pairs). This is called **pole placement** *(Ogata Ch. 10; Nise Ch. 12)*.

![[ce-pid-02-state-response-and-eigenvalues.webp|580]]
*(a) Computed zero-input, zero-state, and total trajectories for $x_1(t)$ in Worked Example 2. (b) Shifting open-loop eigenvalues $(-1, -2)$ to desired closed-loop poles $(-4 \pm j4)$ via full-state feedback $K = [30, 5]$.*

> [!example] Worked Example 2. State Transition Matrix, Controllability, and Pole Placement
> *(Adapted from Ogata Ch. 9-10 and Nise Ch. 12)*
>
> A mechanical plant is modeled by:
>
> $$A = \begin{bmatrix} 0 & 1 \\ -2 & -3 \end{bmatrix}, \quad B = \begin{bmatrix} 0 \\ 1 \end{bmatrix}, \quad C = \begin{bmatrix} 1 & 0 \end{bmatrix}, \quad D = 0$$
>
> **(a)** Find the state transition matrix $\Phi(t) = e^{At}$ and the total response $x_1(t)$ for $\mathbf{x}(0) = [1, 0]^T$ and a unit step input $u(t) = 1$.
> **(b)** Test the system for controllability and observability.
> **(c)** Design a state-feedback gain $K = [k_1, k_2]$ ($u = -K\mathbf{x}$) to place the closed-loop poles at $s = -4 \pm j4$.
>
> **Basis:** LTI SISO system with $n = 2$. All signals are in consistent SI units.
>
> **Part (a) Step 1: Compute $(sI - A)^{-1}$ and invert to get $\Phi(t)$.**
>
> $$sI - A = \begin{bmatrix} s & -1 \\ 2 & s + 3 \end{bmatrix}, \qquad \det(sI - A) = s^2 + 3s + 2 = (s + 1)(s + 2)$$
>
> $$(sI - A)^{-1} = \frac{1}{(s + 1)(s + 2)} \begin{bmatrix} s + 3 & 1 \\ -2 & s \end{bmatrix}$$
>
> Partial-fraction expansion of each entry:
> $\dfrac{s + 3}{(s + 1)(s + 2)} = \dfrac{2}{s + 1} - \dfrac{1}{s + 2}$, $\quad \dfrac{1}{(s + 1)(s + 2)} = \dfrac{1}{s + 1} - \dfrac{1}{s + 2}$, $\quad \dfrac{s}{(s + 1)(s + 2)} = \dfrac{-1}{s + 1} + \dfrac{2}{s + 2}$.
>
> $$\Phi(t) = e^{At} = \begin{bmatrix} 2e^{-t} - e^{-2t} & e^{-t} - e^{-2t} \\ -2e^{-t} + 2e^{-2t} & -e^{-t} + 2e^{-2t} \end{bmatrix}$$
>
> **Part (a) Step 2: Zero-input and zero-state responses for $x_1(t)$.**
> Zero-input response: $x_{1,\text{zi}}(t) = \Phi_{11}(t)(1) + \Phi_{12}(t)(0) = 2e^{-t} - e^{-2t}$.
> Zero-state response in $s$-domain: $X_{1,\text{zs}}(s) = \dfrac{1}{(s + 1)(s + 2)} \cdot \dfrac{1}{s} = \dfrac{1/2}{s} - \dfrac{1}{s + 1} + \dfrac{1/2}{s + 2}$.
> Inverting: $x_{1,\text{zs}}(t) = \frac{1}{2} - e^{-t} + \frac{1}{2}e^{-2t}$.
> Total response: $x_1(t) = x_{1,\text{zi}}(t) + x_{1,\text{zs}}(t) = \frac{1}{2} + e^{-t} - \frac{1}{2}e^{-2t}$.
>
> **Part (b) Step 3: Controllability and observability matrices.**
>
> $$AB = \begin{bmatrix} 0 & 1 \\ -2 & -3 \end{bmatrix}\begin{bmatrix} 0 \\ 1 \end{bmatrix} = \begin{bmatrix} 1 \\ -3 \end{bmatrix} \implies \mathcal{C} = \begin{bmatrix} B & AB \end{bmatrix} = \begin{bmatrix} 0 & 1 \\ 1 & -3 \end{bmatrix}, \quad \det(\mathcal{C}) = -1 \ne 0$$
>
> $$CA = \begin{bmatrix} 1 & 0 \end{bmatrix}\begin{bmatrix} 0 & 1 \\ -2 & -3 \end{bmatrix} = \begin{bmatrix} 0 & 1 \end{bmatrix} \implies \mathcal{O} = \begin{bmatrix} C \\ CA \end{bmatrix} = \begin{bmatrix} 1 & 0 \\ 0 & 1 \end{bmatrix}, \quad \det(\mathcal{O}) = 1 \ne 0$$
>
> Both matrices have full rank $2$, so the system is completely controllable and completely observable.
>
> **Part (c) Step 4: Match closed-loop characteristic polynomials.**
> Desired characteristic polynomial: $(s + 4 - j4)(s + 4 + j4) = (s + 4)^2 + 16 = s^2 + 8s + 32$.
> Actual closed-loop state matrix:
>
> $$A - BK = \begin{bmatrix} 0 & 1 \\ -2 & -3 \end{bmatrix} - \begin{bmatrix} 0 \\ 1 \end{bmatrix}\begin{bmatrix} k_1 & k_2 \end{bmatrix} = \begin{bmatrix} 0 & 1 \\ -(2 + k_1) & -(3 + k_2) \end{bmatrix}$$
>
> $$\det(sI - (A - BK)) = s^2 + (3 + k_2)s + (2 + k_1)$$
>
> Equating coefficients: $3 + k_2 = 8 \implies k_2 = 5$, and $2 + k_1 = 32 \implies k_1 = 30$.
>
> > [!success] Answer
> > **(a)** $\Phi(t) = \begin{bmatrix} 2e^{-t} - e^{-2t} & e^{-t} - e^{-2t} \\ -2e^{-t} + 2e^{-2t} & -e^{-t} + 2e^{-2t} \end{bmatrix}$ and **$x_1(t) = 0.5 + e^{-t} - 0.5e^{-2t}$**.
> > **(b)** **Completely controllable** ($\det\mathcal{C} = -1$) and **completely observable** ($\det\mathcal{O} = 1$).
> > **(c)** State-feedback gain **$K = \begin{bmatrix} 30 & 5 \end{bmatrix}$**.

## 3. Routh-Hurwitz stability criterion and gain-margin bounds

In [[Control systems]] Section 6.1, we saw that checking whether every coefficient of a characteristic polynomial $a_n s^n + a_{n-1} s^{n-1} + \dots + a_0 = 0$ is positive is both necessary and sufficient for stability when $n = 1$ or $n = 2$, but only **necessary** for $n \ge 3$. Factoring a 4th- or 5th-degree polynomial containing an unknown controller gain $K$ by hand is impractical during an exam or design sweep. The **Routh-Hurwitz criterion** determines the exact number of unstable right-half-plane (RHP) poles using only simple arithmetic on the polynomial coefficients, without ever solving for a single root *(Ogata Ch. 5; Nise Ch. 6)*.

### 3.1 Constructing the Routh array and reading stability

Write the closed-loop characteristic polynomial in descending powers of $s$ (with $a_n > 0$):

$$P(s) = a_n s^n + a_{n-1} s^{n-1} + a_{n-2} s^{n-2} + \dots + a_1 s + a_0 = 0$$

Fill the first two rows ($s^n$ and $s^{n-1}$) with alternating coefficients, then compute each subsequent row by cross-multiplying the two rows immediately above it *(Ogata Ch. 5; Nise Ch. 6)*:

| Row | Col 1 | Col 2 | Col 3 | ... |
|---|---|---|---|---|
| $s^n$ | $a_n$ | $a_{n-2}$ | $a_{n-4}$ | ... |
| $s^{n-1}$ | $a_{n-1}$ | $a_{n-3}$ | $a_{n-5}$ | ... |
| $s^{n-2}$ | $b_1$ | $b_2$ | $b_3$ | ... |
| $s^{n-3}$ | $c_1$ | $c_2$ | $c_3$ | ... |
| $\vdots$ | $\vdots$ | | | |
| $s^0$ | $a_0$ | | | |

where the entries are negative $2 \times 2$ determinants divided by the pivot directly above:

$$b_1 = \frac{a_{n-1}a_{n-2} - a_n a_{n-3}}{a_{n-1}}, \qquad b_2 = \frac{a_{n-1}a_{n-4} - a_n a_{n-5}}{a_{n-1}}, \qquad c_1 = \frac{b_1 a_{n-3} - a_{n-1} b_2}{b_1}$$

> [!info] Routh-Hurwitz stability criterion
> A polynomial $P(s)$ has **all roots in the open left-half $s$-plane** (strictly stable) if and only if **every entry in the first column of the Routh array is strictly positive** (all the same sign, with no zeros). When no special case occurs, the **number of roots in the open right-half plane** equals the **number of sign changes** in the first column *(Ogata Ch. 5; Dorf & Bishop Ch. 6)*.

You may multiply or divide any **entire row** by a positive constant at any step to simplify arithmetic without altering the signs in the first column *(Nise Ch. 6)*.

> [!tip] Quick fact
> **Fast cubic stability shortcut ($n = 3$):** For $a_3 s^3 + a_2 s^2 + a_1 s + a_0 = 0$ with all $a_i > 0$, the system is strictly stable if and only if **$a_2 a_1 > a_3 a_0$** (the product of the two inner coefficients exceeds the product of the two outer coefficients). At the boundary $a_2 a_1 = a_3 a_0$, the system oscillates at $\omega_{\text{osc}} = \sqrt{a_1 / a_3} = \sqrt{a_0 / a_2}$ *(Nise Ch. 6)*.

### 3.2 Special Case 1 and Special Case 2

Two degenerate situations can halt the standard Routh algorithm *(Ogata Ch. 5; Nise Ch. 6)*:

1. **Special Case 1 (zero in the first column, at least one nonzero entry in that row):** Division by zero blocks the next row. Replace the zero in the first column with a tiny positive number $\varepsilon > 0$, complete the array algebraically in terms of $\varepsilon$, and evaluate the sign of each first-column entry in the limit $\varepsilon \to 0^+$. Count sign changes as usual.
2. **Special Case 2 (entire row of zeros):** This happens only when the polynomial contains **symmetric roots** about the origin (conjugate pairs $\pm j\omega$ on the $j\omega$-axis, opposite real roots $\pm \sigma$, or a four-root quad $\pm \sigma \pm j\omega$). Form the **auxiliary polynomial** $A(s)$ from the **row immediately above** the all-zero row (using every second power of $s$ down from that row's power). Differentiate $A(s)$ with respect to $s$, substitute the coefficients of $dA/ds$ into the all-zero row, and finish the array. Crucially, the roots of $A(s) = 0$ are **exact roots of the original characteristic polynomial** $P(s) = 0$ *(Ogata Ch. 5; Dorf & Bishop Ch. 6)*.

![[ce-pid-03-routh-stability-boundary.webp|580]]
*(a) Step responses of the unity-feedback loop $G(s) = K/[s(s+2)(s+4)]$ from Worked Example 3a below, at, and above $K_{\text{crit}} = 48$. (b) Real part of the rightmost closed-loop pole versus loop gain $K$, crossing zero at the exact Routh boundary.*

> [!example] Worked Example 3. Routh-Hurwitz Gain Bounds and Both Special Cases
> *(Adapted from Ogata Ch. 5 and Nise Ch. 6)*
>
> **(a)** A unity-feedback system has open-loop transfer function $G(s) = \dfrac{K}{s(s+2)(s+4)}$ with $K > 0$. Find the range of $K$ for closed-loop stability, and find the oscillation frequency $\omega_{\text{osc}}$ at the stability boundary.
> **(b)** Determine the number of RHP roots of $P_1(s) = s^4 + 2s^3 + 3s^2 + 6s + 5 = 0$ (Special Case 1).
> **(c)** Determine the root distribution of $P_2(s) = s^4 + 2s^3 + 11s^2 + 18s + 18 = 0$ (Special Case 2).
>
> **Basis:** Standard Routh-Hurwitz array; all polynomials have real coefficients.
>
> **Part (a) Step 1: Characteristic equation and Routh array.**
> $1 + G(s) = 0 \implies s(s+2)(s+4) + K = s^3 + 6s^2 + 8s + K = 0$.
>
> | Row | Col 1 | Col 2 |
> |---|---|---|
> | $s^3$ | $1$ | $8$ |
> | $s^2$ | $6$ | $K$ |
> | $s^1$ | $(48 - K)/6$ | $0$ |
> | $s^0$ | $K$ | |
>
> **Part (a) Step 2: Enforce positivity of the first column and solve the auxiliary polynomial.**
> First column $> 0$ requires $K > 0$ and $(48 - K)/6 > 0 \implies 0 < K < 48$.
> At $K = 48$, the $s^1$ row becomes all zeros. From the $s^2$ row above it:
>
> $$A(s) = 6s^2 + 48 = 0 \implies s^2 = -8 \implies s = \pm j\sqrt{8} = \pm j2.828\text{ rad/s}$$
>
> Oscillation period: $T_{\text{osc}} = \dfrac{2\pi}{2.828\text{ rad/s}} = 2.221\text{ s}$.
>
> **Part (b) Step 3: Special Case 1 ($\varepsilon$-method) on $s^4 + 2s^3 + 3s^2 + 6s + 5 = 0$.**
>
> | Row | Col 1 | Col 2 | Col 3 |
> |---|---|---|---|
> | $s^4$ | $1$ | $3$ | $5$ |
> | $s^3$ | $2$ | $6$ | $0$ |
> | $s^2$ | $\frac{2(3)-1(6)}{2} = 0 \to \varepsilon$ | $5$ | $0$ |
> | $s^1$ | $\frac{6\varepsilon - 10}{\varepsilon} = 6 - \frac{10}{\varepsilon}$ | $0$ | |
> | $s^0$ | $5$ | | |
>
> As $\varepsilon \to 0^+$, $6 - 10/\varepsilon \to -\infty$ (negative). First-column signs: $(+, +, +, -, +)$, which gives **2 sign changes** $\implies$ **2 RHP roots** (exact roots are $+0.300 \pm j1.625$ and $-1.300 \pm j0.375$).
>
> **Part (c) Step 4: Special Case 2 (all-zero row) on $s^4 + 2s^3 + 11s^2 + 18s + 18 = 0$.**
>
> | Row | Col 1 | Col 2 | Col 3 |
> |---|---|---|---|
> | $s^4$ | $1$ | $11$ | $18$ |
> | $s^3$ | $2$ | $18$ | $0$ |
> | $s^2$ | $\frac{2(11)-18}{2} = 2$ | $18$ | $0$ |
> | $s^1$ | $\frac{2(18)-2(18)}{2} = 0 \to 4$ | $0$ | |
> | $s^0$ | $18$ | | |
>
> Auxiliary polynomial from the $s^2$ row: $A(s) = 2s^2 + 18 = 0 \implies s = \pm j3$. Its derivative $dA/ds = 4s$ replaces the $s^1$ row with $[4, 0]$. First-column signs $(1, 2, 2, 4, 18)$ have **0 sign changes**, so there are **0 RHP roots**, **2 $j\omega$-axis roots** ($\pm j3$), and **2 LHP roots** (marginally stable; exact LHP roots are $-1 \pm j1$).
>
> > [!success] Answer
> > **(a)** Strictly stable for **$0 < K < 48$**; marginal oscillation at **$\omega_{\text{osc}} = 2.83\text{ rad/s}$** ($T_{\text{osc}} = 2.22\text{ s}$).
> > **(b)** Unstable with **2 RHP roots** (2 sign changes in the first column).
> > **(c)** Marginally stable with **0 RHP roots, 2 $j\omega$-axis roots ($\pm j3$), and 2 LHP roots**.

## 4. Root Locus analysis and pole-zero design

Routh-Hurwitz tells you *whether* a closed-loop system is stable as gain $K$ varies, but it does not tell you how fast the response settles or how much it overshoots. The **Root Locus** (invented by Walter Evans in 1948) plots the exact paths of **all closed-loop poles** in the $s$-plane as a single loop gain $K$ sweeps from $0$ to $+\infty$. Reading those paths lets you pick a gain $K$ directly for a target damping ratio $\zeta$ or settling time $t_s$, and shows immediately where to place a compensator pole or zero if gain adjustment alone cannot meet the specification *(Ogata Ch. 6; Nise Ch. 8)*.

### 4.1 Angle and magnitude conditions

Start from the canonical closed-loop characteristic equation $1 + K G(s)H(s) = 0$, which rearranges to $K G(s)H(s) = -1$. Since $-1$ has magnitude $1$ and angle $\pm 180^\circ(2k + 1)$ for any integer $k = 0, 1, 2, \dots$, a test point $s$ in the $s$-plane lies on the Root Locus if and only if it satisfies two geometric conditions *(Ogata Ch. 6; Nise Ch. 8)*:

> [!info] Root Locus Angle and Magnitude Conditions
> For $1 + K G(s)H(s) = 0$ with $K \ge 0$ and $G(s)H(s) = \dfrac{\prod_{i=1}^{m}(s - z_i)}{\prod_{j=1}^{n}(s - p_j)}$:
>
> - **Angle condition** (determines whether point $s$ lies on the locus):
>   $$\angle G(s)H(s) = \sum_{i=1}^{m} \angle(s - z_i) - \sum_{j=1}^{n} \angle(s - p_j) = \pm 180^\circ(2k + 1), \quad k = 0, 1, 2, \dots$$
> - **Magnitude condition** (gives the exact gain $K$ at any point $s$ already on the locus):
>   $$K = \frac{1}{|G(s)H(s)|} = \frac{\prod_{j=1}^{n} |s - p_j|}{\prod_{i=1}^{m} |s - z_i|}$$
>
> *(Ogata Ch. 6; Dorf & Bishop Ch. 7)*

### 4.2 Complete Root Locus sketching rules

Every sketching rule follows directly from the angle and magnitude conditions. Let $n$ be the number of open-loop poles ($p_j$) and $m$ be the number of open-loop zeros ($z_i$) of $G(s)H(s)$ *(Ogata Ch. 6; Nise Ch. 8)*:

| Rule | Statement / Formula | Engineering check |
|---|---|---|
| **1. Branches & symmetry** | Number of branches $= n$ (assuming $n \ge m$); symmetric about the real axis | Complex roots always occur in conjugate pairs |
| **2. Start & end points** | Branches start at open-loop poles ($K = 0$); $m$ branches end at finite open-loop zeros and $n - m$ branches go to $\infty$ ($K \to \infty$) | Count arrows: $n$ start, $m$ end finitely |
| **3. Real-axis segments** | A point on the real axis belongs to the locus if the **total count of real poles + real zeros to its right is odd** | Complex conjugate pairs cancel each other's angles on the real axis |
| **4. Asymptotes** | The $n - m$ infinite branches approach straight lines intersecting the real axis at **centroid** $\sigma_a$ with **angles** $\theta_a$: $\sigma_a = \dfrac{\sum p_j - \sum z_i}{n - m}$, $\quad \theta_a = \dfrac{(2k + 1)180^\circ}{n - m}$ ($k = 0, 1, \dots, n - m - 1$) | For $n - m = 3$, asymptotes are at $\pm 60^\circ, 180^\circ$ (two cross into RHP!) |
| **5. Breakaway / break-in** | Real-axis points where branches leave or enter satisfy $\dfrac{dK}{ds} = 0$, where $K(s) = -\dfrac{1}{G(s)H(s)}$ | Keep only real roots lying on a valid real-axis locus segment (where $K > 0$) |
| **6. $j\omega$-axis crossings** | Substitute $s = j\omega$ into $1 + K G(s)H(s) = 0$ (or use the Routh array auxiliary polynomial from Section 3) | Gives exact $K_{\max}$ and $\omega_{\text{osc}}$ |
| **7. Departure / arrival angles** | Near a complex pole $p_k$: $\theta_{\text{dep}} = 180^\circ - \sum \angle(p_k - p_j) + \sum \angle(p_k - z_i)$; near a complex zero $z_k$: $\theta_{\text{arr}} = 180^\circ + \sum \angle(z_k - p_j) - \sum \angle(z_k - z_i)$ | Needed only when open-loop poles or zeros are complex |

> [!tip] Quick fact
> **Effect of adding poles vs. zeros:** Adding an open-loop **pole** shifts the centroid $\sigma_a$ to the **right** (toward the RHP); this reduces relative stability and slows settling. Adding an open-loop **zero** shifts $\sigma_a$ to the **left** (deeper into the LHP), which pulls the locus away from the $j\omega$-axis and improves stability. This is why **PD / lead compensation** (adds a dominant zero) stabilizes a loop, whereas **PI / lag compensation** (adds a pole at the origin) must place its zero close to the origin to avoid destabilizing the transient response *(Ogata Ch. 6; Nise Ch. 9)*.

![[ce-pid-04-root-locus-and-design.webp|580]]
*Exact computed Root Locus of $G(s)H(s) = K/[s(s+2)(s+4)]$ from Worked Example 4, showing real-axis segments, asymptotes from $\sigma_a = -2$, breakaway point at $s = -0.845$, $j\omega$-crossing at $K = 48$, and the $\zeta = 0.5$ design point at $K = 8.30$.*

> [!example] Worked Example 4. Root Locus Sketching and Damping-Ratio Design
> *(Adapted from Nise Ch. 8 and Dorf & Bishop Ch. 7)*
>
> For the unity-feedback plant from Worked Example 3a, $G(s)H(s) = \dfrac{K}{s(s+2)(s+4)}$ ($K \ge 0$):
> **(a)** Determine the real-axis segments, asymptotes, exact breakaway point, and $j\omega$-axis crossings.
> **(b)** Find the gain $K$ that places the dominant closed-loop poles on the constant damping-ratio ray $\zeta = 0.5$, and check whether the third real pole validates the second-order approximation.
>
> **Basis:** Standard Root Locus rules; second-order dominant-pole approximation is accurate when the third real pole lies at least $5\times$ farther left than the dominant complex pair *(Nise Ch. 4)*.
>
> **Step 1: Poles, zeros, and real-axis segments.**
> Open-loop poles: $p_1 = 0$, $p_2 = -2$, $p_3 = -4$ ($n = 3$). Finite zeros: none ($m = 0$). Excess poles: $n - m = 3$.
> Real-axis segments (odd count to the right): **$(-2, 0)$** (1 pole to the right) and **$(-\infty, -4)$** (3 poles to the right).
>
> **Step 2: Asymptote centroid and angles.**
>
> $$\sigma_a = \frac{(0 - 2 - 4) - 0}{3 - 0} = -2.00$$
>
> $$\theta_a = \frac{(2k + 1)180^\circ}{3} = 60^\circ,\; 180^\circ,\; 300^\circ\; (-60^\circ)$$
>
> **Step 3: Exact breakaway point.**
> From $K(s) = -(s^3 + 6s^2 + 8s)$, set $dK/ds = 0$:
>
> $$\frac{dK}{ds} = -(3s^2 + 12s + 8) = 0 \implies s = \frac{-12 \pm \sqrt{144 - 96}}{6} = -2 \pm \frac{2}{\sqrt{3}}$$
>
> Roots: $s = -0.8453$ and $s = -3.1547$. Only **$s_{\text{ba}} = -0.8453$** lies on the valid real-axis segment $(-2, 0)$ (at $s = -3.1547$, $K < 0$). Gain at breakaway: $K_{\text{ba}} = -[(-0.8453)^3 + 6(-0.8453)^2 + 8(-0.8453)] = 3.079$.
>
> **Step 4: $j\omega$-axis crossings.**
> From Worked Example 3a (Routh array): **$s = \pm j2.828\text{ rad/s}$** at **$K_{\max} = 48$**.
>
> **Step 5: Gain $K$ for $\zeta = 0.5$ and third-pole check.**
> On the $\zeta = 0.5$ ray, $\theta = \cos^{-1}(0.5) = 60^\circ$, so any point on the upper ray has the form $s = -a + j\sqrt{3}\,a$ ($a > 0$). Substituting into $s^3 + 6s^2 + 8s + K = 0$ and setting the imaginary part to zero:
>
> $$\text{Im}\!\left[(-a + j\sqrt{3}\,a)^3 + 6(-a + j\sqrt{3}\,a)^2 + 8(-a + j\sqrt{3}\,a)\right] = \sqrt{3}\,a(-12a + 8) = 0 \implies a = \frac{2}{3} = 0.6667$$
>
> Dominant closed-loop poles: $s_{\text{dom}} = -0.6667 \pm j1.1547$, with $\omega_n = |s_{\text{dom}}| = 1.333\text{ rad/s}$.
> From the real part (or magnitude condition $K = |s||s+2||s+4|$):
>
> $$K = -\text{Re}(s_{\text{dom}}^3 + 6s_{\text{dom}}^2 + 8s_{\text{dom}}) = \frac{224}{27} = 8.296$$
>
> Because the sum of all closed-loop poles equals $-a_2 = -6$, the third real pole is $p_3 = -6 - 2(-0.6667) = -4.667$. Its distance ratio to the dominant pair is $|-4.667| / |-0.6667| = 7.0 > 5$, so the second-order approximation holds ($\%OS \approx 16.3\%$, $t_s(2\%) \approx 4 / 0.6667 = 6.00\text{ s}$).
>
> > [!success] Answer
> > **(a)** Real-axis segments: $(-2, 0)$ and $(-\infty, -4)$; asymptotes from **$\sigma_a = -2$** at **$60^\circ, 180^\circ, 300^\circ$**; breakaway at **$s = -0.845$** ($K = 3.08$); $j\omega$-crossings at **$\pm j2.83\text{ rad/s}$** ($K_{\max} = 48$).
> > **(b)** Required gain **$K = 8.30$** ($s_{\text{dom}} = -0.667 \pm j1.155$, $p_3 = -4.67$, ratio $7.0 > 5$; this confirms second-order dominance).

## 5. Frequency response: Bode and Nyquist analysis

In a working chemical plant or wind-turbine pitch actuator, you rarely know the exact analytical transfer function $G(s)$ from first principles alone. What you *can* do on live hardware is inject a small sinusoidal test signal $u(t) = A\sin(\omega t)$ at a sweep of frequencies $\omega$ and measure the steady-state output $y_{\text{ss}}(t) = A|G(j\omega)|\sin(\omega t + \angle G(j\omega))$. For any stable LTI system, the **frequency response** $G(j\omega)$ is simply the transfer function evaluated along the imaginary axis $s = j\omega$ *(Ogata Ch. 7; Nise Ch. 10)*. Frequency-response methods also handle **pure time delays** $e^{-Ls}$ (pipe transport lag, conveyor delay) exactly, whereas Routh-Hurwitz and Root Locus apply only to rational polynomials.

### 5.1 Bode plots and straight-line asymptotic building blocks

A **Bode diagram** consists of two graphs plotted against logarithmic frequency $\omega$ (rad/s): **magnitude in decibels**, $|G(j\omega)|_{\text{dB}} = 20\log_{10}|G(j\omega)|$, and **phase angle in degrees**, $\angle G(j\omega)$. Because logarithms turn multiplication into addition, you first rewrite $G(j\omega)$ in **Bode (time-constant) form** (every factor normalized to $(1 + j\omega/\omega_c)$) and add the individual magnitude and phase curves *(Ogata Ch. 7; Nise Ch. 10)*:

| Factor in $G(j\omega)$ | Magnitude asymptote (dB) | High-freq slope | Phase $\angle$ (deg) | Corner / key note |
|---|---|---|---|---|
| Constant gain $K > 0$ | $20\log_{10} K$ (flat) | $0\text{ dB/dec}$ | $0^\circ$ ($-180^\circ$ if $K < 0$) | Shifts magnitude up/down; no phase change for $K > 0$ |
| Integrator $(j\omega)^{-N}$ | $-20N\log_{10}\omega$ | $-20N\text{ dB/dec}$ | $-90^\circ N$ | Crosses $0\text{ dB}$ at $\omega = 1\text{ rad/s}$ (for $K=1$) |
| Differentiator $(j\omega)^{+N}$ | $+20N\log_{10}\omega$ | $+20N\text{ dB/dec}$ | $+90^\circ N$ | Crosses $0\text{ dB}$ at $\omega = 1\text{ rad/s}$ (for $K=1$) |
| First-order pole $(1 + j\omega/\omega_c)^{-1}$ | $0\text{ dB}$ for $\omega < \omega_c$; drops above $\omega_c$ | $-20\text{ dB/dec}$ | $0^\circ \to -45^\circ \to -90^\circ$ | Exact error at $\omega_c$ is **$-3.01\text{ dB}$**; phase slope $-45^\circ/\text{dec}$ from $0.1\omega_c$ to $10\omega_c$ |
| First-order zero $(1 + j\omega/\omega_c)$ | $0\text{ dB}$ for $\omega < \omega_c$; rises above $\omega_c$ | $+20\text{ dB/dec}$ | $0^\circ \to +45^\circ \to +90^\circ$ | Exact error at $\omega_c$ is **$+3.01\text{ dB}$** |
| Quadratic pole $[1 + j2\zeta(\omega/\omega_n) - (\omega/\omega_n)^2]^{-1}$ | $0\text{ dB}$ for $\omega < \omega_n$; drops above $\omega_n$ | $-40\text{ dB/dec}$ | $0^\circ \to -90^\circ \to -180^\circ$ | Resonant peak $M_r = \dfrac{1}{2\zeta\sqrt{1-\zeta^2}}$ at $\omega_r = \omega_n\sqrt{1 - 2\zeta^2}$ (exists only for $\zeta < 0.707$) |
| Pure time delay $e^{-j\omega L}$ | $0\text{ dB}$ (all $\omega$) | $0\text{ dB/dec}$ | $-\omega L\text{ rad} = -57.3\,\omega L\text{ deg}$ | Adds unbounded phase lag without attenuating magnitude |

> [!tip] Quick fact
> **Decibel benchmarks to memorize:** $0\text{ dB} = 1$, $+6\text{ dB} \approx 2$, $+20\text{ dB} = 10$, $-3\text{ dB} = 1/\sqrt{2} \approx 0.707$ (the **half-power / bandwidth** point), and $-20\text{ dB/dec} = -6\text{ dB/octave}$ *(Ogata Ch. 7)*.

### 5.2 Stability margins and closed-loop bandwidth

In a negative-feedback loop $1 + G(j\omega)H(j\omega) = 0$, instability occurs when the open-loop transfer function hits $G(j\omega)H(j\omega) = -1$ (magnitude $1 = 0\text{ dB}$ and phase $-180^\circ$ simultaneously). **Stability margins** measure how far the open-loop curve stays away from that critical point *(Ogata Ch. 7; Nise Ch. 10)*:

> [!info] Gain Margin ($GM$) and Phase Margin ($PM$)
> Let $L(j\omega) = G(j\omega)H(j\omega)$ be a minimum-phase open-loop transfer function:
>
> - **Phase crossover frequency ($\omega_{pc}$):** the frequency where $\angle L(j\omega_{pc}) = -180^\circ$.
> - **Gain Margin ($GM$):** the factor by which open-loop gain can be multiplied before reaching instability:
>   $$GM = \frac{1}{|L(j\omega_{pc})|}, \qquad GM_{\text{dB}} = -20\log_{10}|L(j\omega_{pc})|$$
> - **Gain crossover frequency ($\omega_{gc}$):** the frequency where $|L(j\omega_{gc})| = 1$ ($0\text{ dB}$).
> - **Phase Margin ($PM$):** the additional phase lag (in degrees) tolerated at $\omega_{gc}$ before reaching $-180^\circ$:
>   $$PM = 180^\circ + \angle L(j\omega_{gc})$$
>
> For a minimum-phase system, closed-loop stability requires **both $GM_{\text{dB}} > 0\text{ dB}$ ($GM > 1$) and $PM > 0^\circ$** (equivalently, $\omega_{gc} < \omega_{pc}$). Typical industrial design targets are **$GM \ge 6\text{ dB}$** and **$PM = 30^\circ\text{ to }60^\circ$**, with the rule-of-thumb link **$PM \approx 100\zeta$** (degrees, accurate for $\zeta \le 0.7$).
>
> *(Ogata Ch. 7; Dorf & Bishop Ch. 9)*

The **closed-loop bandwidth** $\omega_{BW}$ is the frequency where the closed-loop magnitude $|T(j\omega)|$ drops $3\text{ dB}$ below its DC value. Larger bandwidth means faster rise time ($t_r \propto 1/\omega_{BW}$), but admits more high-frequency sensor noise *(Nise Ch. 10)*.

![[ce-pid-05-bode-and-margins.webp|580]]
*Computed Bode magnitude and phase plots (solid exact curve and dashed straight-line asymptotes) for $G(s) = 1.5/[s(s+1)(0.5s+1)]$ in Worked Example 5, showing $\omega_{gc} = 0.97\text{ rad/s}$, $\omega_{pc} = \sqrt{2} = 1.41\text{ rad/s}$, $GM = +6.02\text{ dB}$, and $PM = +20.0^\circ$.*

### 5.3 The Nyquist stability criterion

Bode gain and phase margins work cleanly only for open-loop stable, minimum-phase plants. When an open-loop plant is itself unstable (an inverted pendulum, a magnetic levitation bearing, or an exothermic chemical reactor) or contains a non-minimum-phase RHP zero or time delay, you need the **Nyquist stability criterion** *(Ogata Ch. 7; Nise Ch. 10)*.

> [!info] Nyquist Stability Criterion
> Plot $L(j\omega) = G(j\omega)H(j\omega)$ in the complex plane as $\omega$ sweeps from $-\infty$ to $+\infty$ (the **Nyquist plot**). Let:
> - $P =$ number of open-loop poles of $L(s)$ in the open right-half $s$-plane (RHP),
> - $N =$ net number of **clockwise** encirclements of the critical point **$-1 + j0$** by the Nyquist contour (counterclockwise encirclements count as negative),
> - $Z =$ number of closed-loop poles (zeros of $1 + L(s)$) in the open RHP.
>
> By Cauchy's argument principle:
>
> $$Z = N + P$$
>
> For closed-loop stability, we require **$Z = 0$**, which means **$N = -P$** (exactly $P$ **counterclockwise** encirclements of $-1 + j0$). When the open-loop plant is stable ($P = 0$), the closed-loop system is stable if and only if the Nyquist plot makes **zero encirclements** of $-1 + j0$ ($N = 0$).
>
> *(Ogata Ch. 7; Dorf & Bishop Ch. 9)*

![[ce-pid-06-nyquist-stability.webp|520]]
*Computed Nyquist polar plot for $G(s) = 1.5/[s(s+1)(0.5s+1)]$ (Worked Example 5). The curve crosses the negative real axis at $-1/GM = -0.50$ and the unit circle at $PM = 20.0^\circ$ without encircling $-1 + j0$, so $Z = N + P = 0 + 0 = 0$ (closed-loop stable).*

> [!example] Worked Example 5. Bode Asymptotes, Stability Margins, and Phase-Margin Gain Design
> *(Adapted from Ogata Ch. 7 and Nise Ch. 10)*
>
> A unity-feedback plant has open-loop transfer function (already in Bode time-constant form):
>
> $$G(s) = \frac{K}{s(s + 1)(0.5s + 1)}$$
>
> **(a)** For $K = 1.5$, determine the Bode corner frequencies, asymptotic slopes, exact phase crossover frequency $\omega_{pc}$, Gain Margin ($GM$ in dB), exact gain crossover frequency $\omega_{gc}$, and Phase Margin ($PM$). Confirm stability via Nyquist.
> **(b)** What gain $K$ achieves a Phase Margin of exactly $PM = 45^\circ$?
>
> **Basis:** Unity feedback ($H(s) = 1$); minimum-phase Type 1 plant with $P = 0$ RHP open-loop poles.
>
> **Part (a) Step 1: Corner frequencies and asymptotic slopes.**
> $G(j\omega) = \dfrac{1.5}{j\omega(1 + j\omega)(1 + j0.5\omega)}$.
> Corner frequencies: $\omega_1 = 1/1 = 1\text{ rad/s}$ and $\omega_2 = 1/0.5 = 2\text{ rad/s}$.
> Asymptotic magnitude slopes: **$-20\text{ dB/dec}$** for $\omega < 1\text{ rad/s}$ (single integrator), **$-40\text{ dB/dec}$** for $1 < \omega < 2\text{ rad/s}$, and **$-60\text{ dB/dec}$** for $\omega > 2\text{ rad/s}$.
>
> **Part (a) Step 2: Phase crossover frequency $\omega_{pc}$ and Gain Margin $GM$.**
> Phase expression: $\angle G(j\omega) = -90^\circ - \tan^{-1}(\omega) - \tan^{-1}(0.5\omega)$.
> Set $\angle G(j\omega_{pc}) = -180^\circ$:
>
> $$\tan^{-1}(\omega_{pc}) + \tan^{-1}(0.5\omega_{pc}) = 90^\circ \implies \omega_{pc}(0.5\omega_{pc}) = 1 \implies \omega_{pc} = \sqrt{2} = 1.414\text{ rad/s}$$
>
> Magnitude at $\omega_{pc} = \sqrt{2}$:
>
> $$|G(j\sqrt{2})| = \frac{1.5}{\sqrt{2}\sqrt{1 + 2}\sqrt{1 + 0.5}} = \frac{1.5}{\sqrt{2}\sqrt{3}\sqrt{1.5}} = \frac{1.5}{3} = 0.500$$
>
> $$GM = \frac{1}{0.500} = 2.00, \qquad GM_{\text{dB}} = 20\log_{10}(2.00) = +6.02\text{ dB}$$
>
> **Part (a) Step 3: Gain crossover frequency $\omega_{gc}$ and Phase Margin $PM$.**
> Set $|G(j\omega_{gc})| = 1$: $\dfrac{1.5}{\omega_{gc}\sqrt{1 + \omega_{gc}^2}\sqrt{1 + 0.25\omega_{gc}^2}} = 1$.
> Solving numerically (checking $\omega = 1$: $|G(j1)| = 1.5/(\sqrt{2}\sqrt{1.25}) = 0.949$, so $\omega_{gc}$ lies just below $1$): **$\omega_{gc} = 0.969\text{ rad/s}$**.
> Phase at $\omega_{gc}$:
>
> $$\angle G(j0.969) = -90^\circ - \tan^{-1}(0.969) - \tan^{-1}(0.4845) = -90^\circ - 44.10^\circ - 25.85^\circ = -159.95^\circ$$
>
> $$PM = 180^\circ + (-159.95^\circ) = +20.05^\circ$$
>
> Because $GM_{\text{dB}} = +6.02\text{ dB} > 0$, $PM = +20.05^\circ > 0$, and the Nyquist plot crosses the negative real axis at $-0.50$ (right of $-1 + j0$, so $N = 0$ with $P = 0 \implies Z = 0$), the closed-loop system is **stable** (though underdamped, since $\zeta \approx PM/100 \approx 0.20$).
>
> **Part (b) Step 4: Gain $K$ for $PM = 45^\circ$.**
> Need $\angle G(j\omega_{gc}) = -180^\circ + 45^\circ = -135^\circ$, so $\tan^{-1}(\omega_{gc}) + \tan^{-1}(0.5\omega_{gc}) = 45^\circ$.
> Using $\tan(\alpha + \beta) = \dfrac{\tan\alpha + \tan\beta}{1 - \tan\alpha\tan\beta} = \tan 45^\circ = 1$:
>
> $$\frac{\omega_{gc} + 0.5\omega_{gc}}{1 - 0.5\omega_{gc}^2} = 1 \implies 0.5\omega_{gc}^2 + 1.5\omega_{gc} - 1 = 0 \implies \omega_{gc}^2 + 3\omega_{gc} - 2 = 0$$
>
> Positive root: $\omega_{gc} = \dfrac{-3 + \sqrt{9 + 8}}{2} = 0.5616\text{ rad/s}$.
> Enforce $|G(j\omega_{gc})| = 1$ to find $K$:
>
> $$K = \omega_{gc}\sqrt{1 + \omega_{gc}^2}\sqrt{1 + (0.5\omega_{gc})^2} = 0.5616\sqrt{1 + 0.3154}\sqrt{1 + 0.0788} = 0.5616(1.1469)(1.0387) = 0.669$$
>
> > [!success] Answer
> > **(a)** Corners at $1\text{ rad/s}$ and $2\text{ rad/s}$; slopes $-20, -40, -60\text{ dB/dec}$; $\omega_{pc} = 1.414\text{ rad/s}$, **$GM = +6.02\text{ dB}$**; $\omega_{gc} = 0.969\text{ rad/s}$, **$PM = +20.0^\circ$**; closed-loop **stable** ($Z = N + P = 0$).
> > **(b)** For $PM = 45^\circ$, $\omega_{gc} = 0.562\text{ rad/s}$ and required gain **$K = 0.669$**.

## 6. PID controller tuning and practical implementation

Over $90\%$ of industrial process loops (boiler drum level, heat-exchanger outlet temperature, compressed-air header pressure, chiller flow) run on a **PI or PID controller** *(Seborg et al. Ch. 8)*. In [[Control systems]] Section 6.2, we saw what each term does physically: **P** reacts to present error, **I** eliminates steady-state offset by integrating past error, and **D** adds damping by anticipating error rate of change. Now we answer the practical plant question: **how do you pick the numbers for $K_p$, $T_i$, and $T_d$ without destabilizing the process?**

### 6.1 Standard (ISA) vs. parallel PID forms

Industrial DCS and PLC faceplates use two algebraically equivalent forms of the ideal PID controller *(Ogata Ch. 8; Seborg et al. Ch. 8)*:

> [!info] Standard (ISA) and Parallel PID Transfer Functions
> - **Standard (ISA / ideal) form** (most common on industrial controllers and in Ziegler-Nichols tables):
>   $$G_c(s) = K_p\!\left(1 + \frac{1}{T_i s} + T_d s\right)$$
> - **Parallel (independent-gains) form**:
>   $$G_c(s) = K_p + \frac{K_i}{s} + K_d s$$
>
> **Conversion relations:** $K_i = \dfrac{K_p}{T_i}$ (units: $\text{s}^{-1}$ or $\text{min}^{-1}$) and $K_d = K_p T_d$ (units: $\text{s}$ or $\text{min}$), where $T_i$ is the **integral (reset) time** and $T_d$ is the **derivative (rate) time**. The **Proportional Band** is $PB(\%) = \dfrac{100\%}{K_p}$ (for dimensionless normalized gain $K_p$).
>
> *(Ogata Ch. 8; Seborg et al. Ch. 8)*

> [!tip] Quick fact
> **Reset rate vs. reset time:** Smaller $T_i$ means **stronger** integral action (faster reset, more oscillation risk). Some legacy controllers enter **reset rate** $R_i = 1/T_i$ in *repeats per minute*, which is the exact reciprocal of $T_i$ *(Seborg et al. Ch. 8)*.

### 6.2 Ziegler-Nichols Method 1 (Open-Loop Process Reaction Curve)

When a plant cannot safely be pushed into sustained oscillation (a steam boiler or chemical reactor), engineers perform a small open-loop step test: put the controller in **Manual**, step the valve output by $\Delta u$ (typically $5\%$ to $10\%$), and record the **S-shaped process reaction curve** $y(t)$. Fitting a tangent line at the curve's steepest slope (inflection point) approximates the plant as a **First-Order Plus Dead Time (FOPDT)** model *(Ogata Ch. 8; Seborg et al. Ch. 12)*:

$$G_p(s) = \frac{K\,e^{-Ls}}{Ts + 1}$$

where $K = \Delta y / \Delta u$ is the **process static gain**, $L$ is the **apparent dead time (delay)** (time from the step to where the tangent crosses the initial baseline), and $T$ is the **apparent time constant** (time from where the tangent leaves the baseline to where it reaches the final steady-state value). Ziegler and Nichols (1942) developed tuning rules for $K_p, T_i, T_d$ targeting a **quarter-decay ratio** (each oscillation peak is $1/4$ the height of the previous peak, giving fast disturbance rejection with roughly $25\%$ to $50\%$ step overshoot) *(Ogata Ch. 8)*:

| Controller | $K_p$ (Method 1: Open-Loop FOPDT) | $T_i$ (Method 1) | $T_d$ (Method 1) |
|---|---|---|---|
| **P** | $\dfrac{T}{K L}$ | $\infty$ | $0$ |
| **PI** | $0.9\,\dfrac{T}{K L}$ | $\dfrac{L}{0.3} = 3.33\,L$ | $0$ |
| **PID** | $1.2\,\dfrac{T}{K L}$ | $2L$ | $0.5L$ |

*(Note: Ogata Ch. 8 writes the FOPDT parameters as $K$ absorbed into the tangent slope $R = K/T$, which gives the identical formula $K_p = 1.2/(RL) = 1.2\,T/(KL)$ for PID.)*

### 6.3 Ziegler-Nichols Method 2 (Closed-Loop Ultimate Gain / Continuous Cycling)

When a plant can tolerate brief, bounded oscillation (or when you already have its transfer function $G_p(s)$), set the controller to **P-only** ($T_i = \infty$, $T_d = 0$) and increase $K_p$ until the closed-loop output sustains constant-amplitude oscillations. Record the **ultimate gain** $K_u$ (identical to the Routh boundary $K_{\text{crit}}$ from Section 3) and the **ultimate period** $P_u = 2\pi / \omega_u$ (identical to $2\pi / \omega_{pc}$ from Section 5) *(Ogata Ch. 8; Seborg et al. Ch. 12)*:

| Controller | $K_p$ (Method 2: Closed-Loop) | $T_i$ (Method 2) | $T_d$ (Method 2) |
|---|---|---|---|
| **P** | $0.5\,K_u$ | $\infty$ | $0$ |
| **PI** | $0.45\,K_u$ | $\dfrac{P_u}{1.2} = 0.833\,P_u$ | $0$ |
| **PID** | $0.6\,K_u$ | $0.5\,P_u$ | $0.125\,P_u$ |

> [!tip] Quick fact
> Ziegler-Nichols settings are an **aggressive starting point**, not a final answer: they frequently produce $40\%$ to $60\%$ step overshoot. In real plants, engineers either detune $K_p$ down by $20\%$ to $40\%$ (or use gentler rules like **Tyreus-Luyben** or **Internal Model Control [IMC]**) when smooth, low-overshoot setpoint tracking is required *(Ogata Ch. 8; Seborg et al. Ch. 12)*.

![[ce-pid-07-ziegler-nichols-and-pid-tuning.webp|580]]
*(a) Open-loop FOPDT reaction curve and inflection-tangent construction ($K = 2.0\ {}^\circ\text{C}/\%$, $L = 12\text{ s}$, $T = 60\text{ s}$) for Worked Example 6b. (b) Closed-loop step responses for Worked Example 6a ($G_p(s) = 1/[s(s+1)(s+5)]$) comparing Z-N P, Z-N PID, and detuned PID.*

### 6.4 Practical industrial PID safeguards

Ideal textbook PID equations fail on real plant hardware unless three practical modifications are built into the PLC or DCS algorithm *(Ogata Ch. 8; Seborg et al. Ch. 8)*:

1. **Integrator windup and anti-windup:** If a control valve hits its physical stop ($0\%$ closed or $100\%$ fully open) during a large disturbance, error persists while the valve cannot move any further. An unprotected integrator keeps accumulating that error to a large internal value ("winding up"), which produces severe overshoot and slow recovery once the error reverses. **Anti-windup** (clamping or back-calculation) freezes or bleeds off the integral accumulator whenever the actuator saturates.
2. **Derivative kick and derivative-on-measurement:** When an operator changes the setpoint $r(t)$ in a step, the error $e(t) = r(t) - c(t)$ jumps discontinuously, so $de/dt$ becomes a huge spike ("derivative kick") that slams the control valve. Industrial PID blocks differentiate the **measured process variable** instead ($-K_p T_d \dot{c}$ rather than $+K_p T_d \dot{e}$), keeping full damping against plant disturbances while eliminating setpoint spikes.
3. **High-frequency noise amplification and derivative filtering:** Pure differentiation $T_d s$ has infinite gain at high frequency and amplifies millivolt transmitter noise into violent valve chatter. Every commercial PID controller adds a first-order **derivative filter**:
   $$G_D(s) = \frac{K_p T_d s}{1 + (T_d / N)s}, \qquad N = 8\text{ to }20$$
   capping high-frequency derivative gain at $N K_p$ *(Seborg et al. Ch. 8)*.

> [!example] Worked Example 6. Ziegler-Nichols Closed-Loop and Open-Loop PID Tuning
> *(Part (a) adapted from Ogata Ch. 8, Example 8-1; Part (b) standard FOPDT process tuning from Seborg et al. Ch. 12)*
>
> **(a) Closed-loop (Method 2):** A unity-feedback plant has transfer function $G_p(s) = \dfrac{1}{s(s+1)(s+5)}$. Find the ultimate gain $K_u$, ultimate period $P_u$, and the Ziegler-Nichols PID parameters ($K_p, T_i, T_d$ and parallel gains $K_i, K_d$).
> **(b) Open-loop (Method 1):** During a manual step test on a steam-heated shell-and-tube water heater, opening the steam valve by $\Delta u = +10\%$ (from $40\%$ to $50\%$) raises the outlet water temperature from $55.0\ {}^\circ\text{C}$ to $75.0\ {}^\circ\text{C}$. The tangent at the inflection point gives dead time $L = 12\text{ s}$ and time constant $T = 60\text{ s}$. Calculate the Z-N PID settings ($K_p, T_i, T_d$) and the proportional band $PB$.
>
> **Basis:** Standard ISA PID form $G_c(s) = K_p(1 + 1/(T_i s) + T_d s)$; FOPDT tangent model for Part (b).
>
> **Part (a) Step 1: Find $K_u$ and $\omega_u$ via the cubic Routh shortcut.**
> With P-only control ($G_c = K_p$), the characteristic equation is $s(s+1)(s+5) + K_p = s^3 + 6s^2 + 5s + K_p = 0$.
> Cubic boundary ($a_2 a_1 = a_3 a_0$): $(6)(5) = (1)(K_u) \implies K_u = 30.0$.
> Auxiliary polynomial $A(s) = 6s^2 + 30 = 0 \implies s^2 = -5 \implies \omega_u = \sqrt{5} = 2.236\text{ rad/s}$.
> Ultimate period:
>
> $$P_u = \frac{2\pi}{\omega_u} = \frac{2\pi}{2.236\text{ rad/s}} = 2.810\text{ s}$$
>
> **Part (a) Step 2: Apply Z-N Method 2 PID formulas.**
>
> $$K_p = 0.6\,K_u = 0.6(30.0) = 18.0$$
>
> $$T_i = 0.5\,P_u = 0.5(2.810\text{ s}) = 1.405\text{ s}$$
>
> $$T_d = 0.125\,P_u = 0.125(2.810\text{ s}) = 0.351\text{ s}$$
>
> Parallel gains: $K_i = K_p / T_i = 18.0 / 1.405\text{ s} = 12.81\text{ s}^{-1}$ and $K_d = K_p T_d = 18.0(0.3512\text{ s}) = 6.32\text{ s}$.
>
> **Part (b) Step 3: Compute FOPDT static gain $K$ and apply Z-N Method 1 PID formulas.**
>
> $$K = \frac{\Delta y}{\Delta u} = \frac{75.0\ {}^\circ\text{C} - 55.0\ {}^\circ\text{C}}{10\%} = 2.0\ {}^\circ\text{C}/\%$$
>
> $$K_p = 1.2\,\frac{T}{KL} = 1.2\,\frac{60\text{ s}}{(2.0\ {}^\circ\text{C}/\%)(12\text{ s})} = 3.00\ \%/{}^\circ\text{C}$$
>
> $$T_i = 2L = 2(12\text{ s}) = 24.0\text{ s}, \qquad T_d = 0.5L = 0.5(12\text{ s}) = 6.0\text{ s}$$
>
> Proportional band (on a $100\ {}^\circ\text{C}$ transmitter span, dimensionless gain equals $K_p \times 100/100 = 3.00$): $PB = 100\% / 3.00 = 33.3\%$.
>
> > [!success] Answer
> > **(a)** $K_u = 30.0$, $P_u = 2.81\text{ s}$; Z-N PID settings: **$K_p = 18.0$, $T_i = 1.41\text{ s}$, $T_d = 0.351\text{ s}$** ($K_i = 12.81\text{ s}^{-1}$, $K_d = 6.32\text{ s}$).
> > **(b)** $K = 2.0\ {}^\circ\text{C}/\%$; Z-N PID settings: **$K_p = 3.00\ \%/{}^\circ\text{C}$, $T_i = 24.0\text{ s}$, $T_d = 6.0\text{ s}$**, **$PB = 33.3\%$**.

## 7. Industrial control valves and final control elements

Look down into a mechanical room or power-plant pipe rack where the controller's $4\text{ to }20\text{ mA}$ signal finally turns into physical work. The cable lands on an **I/P (current-to-pressure) transducer** bolted to the yoke of a **pneumatic globe control valve**. The transducer converts $4\text{ to }20\text{ mA}$ into $3\text{ to }15\text{ psig}$ instrument air pressing on a rubber diaphragm against a heavy steel return spring. As air pressure changes, the valve stem slides up or down, moving a contoured metal **plug** inside a machined **seat** to throttle steam, chilled water, or fuel flow. Every control theory calculation in Sections 1 through 6 succeeds or fails on how well this **final control element** is selected and sized *(Seborg et al. Ch. 9)*.

### 7.1 Safety-first selection: fail-safe valve position

Before calculating accuracy, valve port count, or PID tuning, the **very first consideration** when selecting a plant control system is **fail-safe action**: *in the event of electrical power failure or loss of instrument air, must the valve fail open or fail closed?* *(Seborg et al. Ch. 9; Spirax Sarco Steam Engineering Principles)*

> [!tip] Quick fact
> **Fail-safe selection rule:**
> - **Fail-Closed (FC) / Air-to-Open (ATO):** Spring pushes the plug shut when air/power fails. Mandatory for **steam supply to heaters**, **fuel gas/oil to boilers**, and **acid/caustic dosing** so a utility outage stops energy or hazardous chemical input.
> - **Fail-Open (FO) / Air-to-Close (ATC):** Spring pushes the plug open when air/power fails. Mandatory for **cooling water to exothermic reactors**, **turbine lube-oil bypass/cooling**, and **boiler emergency vent valves** so a utility outage maximizes cooling or relieves pressure.
> - **Fail-Last (FL):** Electric motor-actuated valves hold their last position on power loss (acceptable only where holding steady flow is safe).
>
> *(Seborg et al. Ch. 9)*

### 7.2 Control valve sizing ($C_v$ and $K_v$) and valve authority

To size a liquid control valve so it neither starves the process at peak load nor operates barely cracked open (causing wire-drawing erosion and poor controllability), engineers use the **valve flow coefficient** $C_v$ (US customary) or $K_v$ (SI metric) *(Seborg et al. Ch. 9)*:

> [!info] Valve Flow Coefficient ($C_v$ and $K_v$)
> **$C_v$** is the volumetric flow rate of water at $60\ {}^\circ\text{F}$ (in **US gpm**) that passes through a fully open valve with a pressure drop of **$1\text{ psi}$**. For non-choked, turbulent, incompressible liquid flow:
>
> $$Q = C_v \sqrt{\frac{\Delta P}{SG}} \qquad \Longleftrightarrow \qquad C_v = Q \sqrt{\frac{SG}{\Delta P}}$$
>
> where $Q$ is volumetric flow rate (gpm), $\Delta P = P_1 - P_2$ is pressure drop across the valve (psi), and $SG$ is liquid specific gravity relative to water ($SG = 1.0$ for water).
>
> In SI metric units ($Q$ in $\text{m}^3/\text{h}$, $\Delta P$ in $\text{bar}$), the **metric flow factor $K_v$** satisfies $Q = K_v \sqrt{\Delta P / SG}$, with the exact conversion **$K_v = 0.865\,C_v$** (or $C_v = 1.156\,K_v$).
>
> *(Seborg et al. Ch. 9)*

If downstream pressure $P_2$ drops below the liquid's vapor pressure at the vena contracta, vapor bubbles form and collapse violently (**cavitation**, which destroys valve trim) or stay vaporized (**flashing**), causing **choked flow** where further reductions in $P_2$ no longer increase $Q$. Good piping design also maintains a **valve authority** $N = \Delta P_{\text{valve}} / \Delta P_{\text{total}} \ge 0.25\text{ to }0.50$ at design flow so the valve actually controls the line rather than losing control to pipe friction *(Seborg et al. Ch. 9)*.

### 7.3 Inherent vs. installed valve flow characteristics

The **inherent flow characteristic** is the curve of fractional flow capacity $C_v(x)/C_{v,\max}$ versus fractional stem lift $x \in [0, 1]$ measured at **constant $\Delta P$** across the valve *(Seborg et al. Ch. 9)*:

| Characteristic | Governing relation | Where to use it |
|---|---|---|
| **Quick-opening** | $f(x) \approx \sqrt{x}$ (steep gain near closed) | On-off isolation, safety relief, or batch dumping; poor for throttling |
| **Linear** | $f(x) = x$ (constant slope) | Liquid-level loops and systems where $\Delta P$ across the valve stays nearly constant (high valve authority) |
| **Equal-percentage** | $f(x) = R^{x - 1}$ ($R = 30\text{ to }50$, rangeability) | Heat exchangers, temperature loops, and long piping runs where $\Delta P$ across the valve drops sharply at high flow; **an equal-percentage inherent trim compensates for piping friction to produce a nearly linear installed flow curve** |

### 7.4 Self-acting temperature control systems in thermal plants

Not every thermal loop needs a PLC, a $4\text{ to }20\text{ mA}$ transmitter, and compressed instrument air. Many steam water heaters, calorifiers, and oil preheaters use a **self-acting (self-operated) temperature control system**, which runs entirely on the thermal expansion of a sealed liquid fill *(Spirax Sarco Steam Engineering Principles)*:

> [!info] Components and Over-Temperature Protection of a Self-Acting Temperature Control System
> A self-acting liquid-filled temperature control system consists of **four linked mechanical components** forming one closed hydraulic circuit:
> 1. **Sensor bulb** submerged in the heated fluid,
> 2. **Capillary tube** transmitting liquid expansion pressure from the bulb to the actuator,
> 3. **Bellows (or piston) actuator** converting fluid volume expansion into linear stem thrust,
> 4. **Control valve** throttling the heating medium (steam or hot water).
>
> **Purpose of over-temperature protection:** If the process temperature rises far above the setpoint after the valve is already fully seated, the sealed liquid continues expanding. A spring-loaded **over-temperature protection** capsule inside the actuator absorbs that excess volume expansion to **protect the control system itself from irreversible mechanical damage** (such as bursting the bellows or bending the valve stem).
>
> *(Spirax Sarco Steam Engineering Principles)*

> [!tip] Quick fact
> **Valve positioners:** On large valves, high-pressure-drop steam lines, or sticky packing glands, stem friction causes **hysteresis (deadband)** that makes a PID loop hunt around setpoint. Bolting a **valve positioner** (a fast local mechanical/digital feedback loop measuring actual stem position) onto the actuator forces stem lift to match the controller command precisely and speeds up valve response *(Seborg et al. Ch. 9)*.

![[ce-pid-08-control-valve-and-self-acting-loop.webp|580]]
*(a) Inherent valve flow characteristics (quick-opening, linear, and equal-percentage with $R = 50$) showing Worked Example 7 operating points. (b) Four-component self-acting thermal plant temperature control loop (control valve, bellows actuator with over-temperature protection, capillary tube, and sensor bulb).*

> [!example] Worked Example 7. Control Valve Sizing ($C_v, K_v$), Stem Lift, and Fail-Safe Selection
> *(Adapted from Seborg et al. Ch. 9)*
>
> A chilled-water cooling coil for a server-room air-handling unit requires a design flow rate of $Q = 120\text{ gpm}$ of water ($SG = 1.0$) with an available pressure drop across the control valve of $\Delta P = 16\text{ psi}$.
> **(a)** Calculate the required flow coefficient $C_v$ and metric flow factor $K_v$.
> **(b)** A commercial equal-percentage valve with $C_{v,\max} = 40.0$ and rangeability $R = 50$ is selected. Assuming $\Delta P = 16\text{ psi}$ stays constant, find the stem lift $x$ (%) at design flow ($120\text{ gpm}$) and at minimum turndown flow ($24\text{ gpm}$).
> **(c)** Specify whether the actuator should be fail-open (FO) or fail-closed (FC) for server-room cooling protection.
>
> **Basis:** Non-choked turbulent liquid flow; equal-percentage trim $C_v(x) = C_{v,\max} R^{x - 1}$.
>
> **Step 1: Required $C_v$ and $K_v$.**
>
> $$C_v = Q \sqrt{\frac{SG}{\Delta P}} = (120\text{ gpm})\sqrt{\frac{1.0}{16\text{ psi}}} = 120(0.25) = 30.0$$
>
> $$K_v = 0.865\,C_v = 0.865(30.0) = 25.95\text{ m}^3/\text{h}\cdot\text{bar}^{-1/2}$$
>
> **Step 2: Stem lift $x$ at design flow ($C_v = 30.0$) and turndown ($Q_{\min} = 24\text{ gpm}$).**
> Inverting $C_v(x)/C_{v,\max} = R^{x - 1}$ gives $x = 1 + \dfrac{\ln(C_v / C_{v,\max})}{\ln R}$.
> At design flow ($C_v = 30.0$):
>
> $$x_{\text{design}} = 1 + \frac{\ln(30.0 / 40.0)}{\ln 50} = 1 + \frac{-0.2877}{3.9120} = 0.9265 = 92.7\%$$
>
> At turndown flow ($Q_{\min} = 24\text{ gpm}$): $C_{v,\min} = 24\sqrt{1.0 / 16} = 6.00$.
>
> $$x_{\min} = 1 + \frac{\ln(6.00 / 40.0)}{\ln 50} = 1 + \frac{-1.8971}{3.9120} = 0.5151 = 51.5\%$$
>
> Notice how well the equal-percentage valve behaves: even when flow drops by $5:1$ (to $20\%$ of design), the stem stays comfortably near mid-stroke ($51.5\%$) rather than riding near the seat where erosion and deadband ruin control.
>
> **Step 3: Fail-safe action.**
> Loss of cooling in a high-heat-density server room causes rapid thermal shutdown or hardware damage. The chilled-water control valve should be specified **Fail-Open (FO / Air-to-Close)** so full cooling continues if instrument air or control power fails.
>
> > [!success] Answer
> > **(a)** **$C_v = 30.0$**, **$K_v = 25.95$**.
> > **(b)** Stem lift **$x = 92.7\%$** at design flow ($120\text{ gpm}$) and **$x = 51.5\%$** at turndown ($24\text{ gpm}$).
> > **(c)** Specify **Fail-Open (FO / Air-to-Close)** to maintain cooling during power or air loss.

## 8. Self-checks

> [!question]- 1. A state-space model has eigenvalues $\lambda_1 = -3$ and $\lambda_2 = +2$, yet its transfer function simplifies to $G(s) = \frac{1}{s + 3}$. Is the physical plant stable?
> > [!success]- Answer
> > **No.** Although $G(s) = 1/(s+3)$ is BIBO-stable because the factor $(s - 2)$ cancelled between numerator and denominator, the plant is **internally unstable**: the hidden eigenvalue $\lambda_2 = +2$ produces a growing mode $e^{+2t}$ inside $\mathbf{x}(t)$ whenever excited by nonzero initial conditions or internal disturbances.

> [!question]- 2. A second-order system has $A = \begin{bmatrix} -1 & 0 \\ 0 & -4 \end{bmatrix}$ and $B = \begin{bmatrix} 1 \\ 0 \end{bmatrix}$. Is it controllable? Explain physically without even computing $\det(\mathcal{C})$.
> > [!success]- Answer
> > **No.** The equations decouple into $\dot{x}_1 = -x_1 + u$ and $\dot{x}_2 = -4x_2$. The input $u$ never enters the $x_2$ equation, so no control signal can ever move $x_2$. Algebraically, $\mathcal{C} = \begin{bmatrix} 1 & -1 \\ 0 & 0 \end{bmatrix}$ has $\text{rank}(\mathcal{C}) = 1 < 2$.

> [!question]- 3. Use the cubic Routh shortcut to find the exact stability range of $K > 0$ and the oscillation frequency $\omega_{\text{osc}}$ for $s^3 + 5s^2 + 4s + K = 0$.
> > [!success]- Answer
> > Inner product $>$ outer product: $a_2 a_1 > a_3 a_0 \implies (5)(4) > (1)(K) \implies \mathbf{0 < K < 20}$. At $K = 20$, $A(s) = 5s^2 + 20 = 0 \implies \mathbf{\omega_{\text{osc}} = 2.0\text{ rad/s}}$.

> [!question]- 4. Adding a pure integrator $1/s$ (PI control) eliminates steady-state step error, but what does that extra pole at $s = 0$ do to the Root Locus asymptote centroid $\sigma_a$?
> > [!success]- Answer
> > Adding an open-loop pole increases $n - m$ by $1$ while adding $0$ to $\sum p_j$, which pulls the asymptote centroid $\sigma_a$ **to the right** (closer to the RHP) and reduces the asymptote angle (for example, from $\pm 90^\circ$ to $\pm 60^\circ$). That shift reduces relative stability unless paired with a stabilizing zero.

> [!question]- 5. A minimum-phase system has $G(s) = \frac{100}{s(0.1s + 1)}$. What is its Bode asymptotic magnitude (in dB) at $\omega = 100\text{ rad/s}$, and what is its high-frequency phase limit as $\omega \to \infty$?
> > [!success]- Answer
> > Corner frequency $\omega_c = 1/0.1 = 10\text{ rad/s}$. At $\omega = 10\text{ rad/s}$, the low-frequency asymptote is $20\log_{10}(100/10) = +20\text{ dB}$. Above $10\text{ rad/s}$, the slope steepens from $-20$ to $-40\text{ dB/dec}$. Moving one decade from $10$ to $100\text{ rad/s}$ drops magnitude by $40\text{ dB}$ to **$-20\text{ dB}$** (exact: $-20.04\text{ dB}$). As $\omega \to \infty$, $\angle G(j\omega) \to -90^\circ - 90^\circ = \mathbf{-180^\circ}$.

> [!question]- 6. An operator steps a PID controller's setpoint from $60\ {}^\circ\text{C}$ to $70\ {}^\circ\text{C}$ and the steam control valve immediately slams to $100\%$ open for one second before settling back. Which PID issue caused the spike, and how is it fixed?
> > [!success]- Answer
> > **Derivative kick**, caused by differentiating the step change in error $e(t) = r(t) - c(t)$. Fix it by switching the controller to **derivative-on-measurement** ($-K_p T_d \dot{c}$ instead of $+K_p T_d \dot{e}$).

> [!question]- 7. Why is an equal-percentage control valve preferred over a linear valve on a heat-exchanger steam or chilled-water line with long piping runs?
> > [!success]- Answer
> > In a long piping run, friction drop grows as $Q^2$, leaving much less pressure drop $\Delta P$ across the valve at high flow than at low flow. A linear valve loses sensitivity at high flow, whereas an **equal-percentage** valve's exponentially rising $C_v$ offsets the falling $\Delta P$, yielding an approximately **linear installed flow characteristic** so one PID tuning stays stable across all loads.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: State-space to transfer function, controllability, and pole placement
- **Spot it:** Given matrices $(A, B, C, D)$ and asked for $G(s)$, eigenvalues, controllability/observability, or feedback gain $K$.
- **3-Minute Steps:**
  1. Write $sI - A$ and compute $\det(sI - A)$ (the eigenvalues are its roots).
  2. For $2 \times 2$, invert directly: $\begin{bmatrix} a & b \\ c & d \end{bmatrix}^{-1} = \frac{1}{ad-bc}\begin{bmatrix} d & -b \\ -c & a \end{bmatrix}$, then multiply $C(sI - A)^{-1}B + D$.
  3. For controllability, build $\mathcal{C} = [B \;\; AB]$ and check $\det(\mathcal{C}) \ne 0$; for observability, build $\mathcal{O} = [C; \; CA]$ and check $\det(\mathcal{O}) \ne 0$.
  4. For pole placement, expand $\det(sI - (A - BK))$ and equate coefficients to the desired polynomial $(s - p_1)(s - p_2)$.
- **Traps & conventions:** Never forget to flip signs on the off-diagonals of $sI - A$ (subtract $A$ from $sI$). Always check for pole-zero cancellation before declaring internal stability from $G(s)$.
- **Sanity check:** For controllable canonical form, $\det(sI - A)$ must reproduce the monic denominator directly, and $\mathcal{C}$ is always full rank.

### Pattern 2: Routh-Hurwitz stability range ($K_{\max}$) and oscillation frequency ($\omega_{\text{osc}}$)
- **Spot it:** Characteristic polynomial of degree $n \ge 3$ with unknown gain $K$, asking for stability limits or number of RHP poles.
- **3-Minute Steps:**
  1. Screen coefficients first: any missing or negative term (when $a_n > 0$) means immediately unstable.
  2. If $n = 3$ (cubic), skip the array: enforce $a_i > 0$ and **$a_2 a_1 > a_3 a_0$**. At equality, $\omega_{\text{osc}} = \sqrt{a_1 / a_3}$.
  3. If $n \ge 4$, build the Routh array row by row; set every first-column expression $> 0$ and intersect the inequalities.
  4. If a row becomes all zeros at $K = K_{\text{crit}}$, form $A(s)$ from the row above and solve $A(s) = 0$ for $\pm j\omega_{\text{osc}}$.
- **Traps & conventions:** Do not confuse Special Case 1 (single zero in Col 1 $\to$ use $\varepsilon$) with Special Case 2 (entire row of zeros $\to$ use $dA/ds$). Never divide a row by a **negative** number.
- **Sanity check:** At $K = K_{\text{crit}}$, plugging $s = j\omega_{\text{osc}}$ into the characteristic polynomial must make both real and imaginary parts zero.

### Pattern 3: Root Locus asymptotes and breakaway points
- **Spot it:** Open-loop $G(s)H(s)$ with gain $K$, asking for centroid $\sigma_a$, asymptote angles, real-axis segments, or breakaway point.
- **3-Minute Steps:**
  1. Count poles $n$ and finite zeros $m$; mark real-axis segments where the count of real poles + zeros to the right is **odd**.
  2. Compute $\sigma_a = (\sum p_j - \sum z_i)/(n - m)$ and $\theta_a = (2k+1)180^\circ/(n - m)$.
  3. For breakaway, write $K(s) = -1/[G(s)H(s)]$, differentiate $dK/ds = 0$, and keep only real roots on a valid real-axis segment.
- **Traps & conventions:** Complex conjugate poles/zeros still enter $\sum p_j$ and $\sum z_i$ (their imaginary parts cancel, leaving $2\sigma$), even though they do not affect real-axis odd/even counting.
- **Sanity check:** If $n - m \ge 3$, asymptotes always enter the RHP, so the loop has a finite upper gain limit $K_{\max}$.

### Pattern 4: Bode slopes, Gain Margin ($GM$), and Phase Margin ($PM$)
- **Spot it:** Transfer function $G(s)$ asking for dB magnitude, high-frequency slope, $GM$, or $PM$.
- **3-Minute Steps:**
  1. Convert every factor to Bode form $(1 + s/\omega_c)$ before reading DC gain $K$ or corner frequencies $\omega_c$.
  2. Write phase $\angle G(j\omega) = -90^\circ N - \sum \tan^{-1}(\omega/\omega_{p_i}) + \sum \tan^{-1}(\omega/\omega_{z_j})$.
  3. Solve $\angle G(j\omega_{pc}) = -180^\circ$ for $\omega_{pc}$, then compute $GM_{\text{dB}} = -20\log_{10}|G(j\omega_{pc})|$.
  4. Solve $|G(j\omega_{gc})| = 1$ for $\omega_{gc}$, then compute $PM = 180^\circ + \angle G(j\omega_{gc})$.
- **Traps & conventions:** Forgetting to factor out $p$ from $(s + p) = p(1 + s/p)$ corrupts the DC gain $K$! Remember $GM$ is positive in dB when $|G(j\omega_{pc})| < 1$.
- **Sanity check:** For a stable minimum-phase plant, $\omega_{gc}$ must be strictly smaller than $\omega_{pc}$.

### Pattern 5: Ziegler-Nichols PID tuning (Methods 1 and 2)
- **Spot it:** Given either FOPDT step-test numbers ($K, L, T$) or a plant transfer function / ultimate cycling data ($K_u, P_u$).
- **3-Minute Steps:**
  1. For Method 2 from $G_p(s)$, find $K_u = K_{\text{crit}}$ and $\omega_u = \omega_{\text{osc}}$ via Routh (Pattern 2), then $P_u = 2\pi / \omega_u$.
  2. Plug into the Z-N table (PID: $K_p = 0.6 K_u$, $T_i = 0.5 P_u$, $T_d = 0.125 P_u$; Method 1 PID: $K_p = 1.2 T/(KL)$, $T_i = 2L$, $T_d = 0.5L$).
  3. Convert to parallel form if requested: $K_i = K_p / T_i$, $K_d = K_p T_d$, $PB = 100\% / K_p$.
- **Traps & conventions:** Mixing up $T_i$ (seconds) with $K_i = K_p/T_i$ ($\text{s}^{-1}$), or using $\omega_u$ (rad/s) where the table requires $P_u = 2\pi/\omega_u$ (seconds).
- **Sanity check:** For Z-N Method 2 PID, $T_i$ is always $4\times$ larger than $T_d$ ($0.5 P_u$ vs. $0.125 P_u$); the same $4:1$ ratio holds for Method 1 ($2L$ vs. $0.5L$).

### Pattern 6: Control valve sizing ($C_v, K_v$) and fail-safe / self-acting selection
- **Spot it:** Liquid flow rate $Q$, pressure drop $\Delta P$, specific gravity $SG$, or thermal plant valve/safety MCQ.
- **3-Minute Steps:**
  1. Check units: $C_v = Q\sqrt{SG / \Delta P}$ uses **gpm** and **psi**; $K_v = 0.865\,C_v$ uses $\text{m}^3/\text{h}$ and **bar**.
  2. For equal-percentage lift: $x = 1 + \ln(C_v / C_{v,\max}) / \ln R$.
  3. For safety/theory MCQs: fail-safe position comes first (fuel/steam $\to$ FC; cooling $\to$ FO); self-acting temperature loop has 4 parts (bulb, capillary, actuator, valve) and over-temperature protection prevents irreversible actuator damage.
- **Traps & conventions:** Putting $SG$ in the denominator instead of numerator of $C_v = Q\sqrt{SG/\Delta P}$ (denser fluid needs a *larger* $C_v$ for the same $\Delta P$).
- **Sanity check:** For water ($SG = 1$) at $\Delta P = 16\text{ psi}$, $\sqrt{1/16} = 0.25$, so $C_v = Q / 4$.

## Appendix A. Formula sheet

### State-space modeling and response

| Relation | Formula | Symbols & units |
|---|---|---|
| LTI state-space model | $\dot{\mathbf{x}} = A\mathbf{x} + B\mathbf{u}, \quad \mathbf{y} = C\mathbf{x} + D\mathbf{u}$ | $\mathbf{x} \in \mathbb{R}^n$, $\mathbf{u} \in \mathbb{R}^r$, $\mathbf{y} \in \mathbb{R}^m$ |
| State-space to transfer function | $G(s) = C(sI - A)^{-1}B + D$ | Poles $\subseteq$ eigenvalues of $A$ ($\det(sI - A) = 0$) |
| State transition matrix | $\Phi(t) = e^{At} = \mathcal{L}^{-1}\{(sI - A)^{-1}\}$ | Propagates $\mathbf{x}(t)$ forward in time |
| Complete state response | $\mathbf{x}(t) = e^{At}\mathbf{x}(0) + \int_0^t e^{A(t-\tau)}B\mathbf{u}(\tau)\,d\tau$ | Zero-input + zero-state response |
| Controllability matrix | $\mathcal{C} = [B \;\; AB \;\; \dots \;\; A^{n-1}B]$ | Controllable iff $\text{rank}(\mathcal{C}) = n$ |
| Observability matrix | $\mathcal{O} = [C^T \;\; (CA)^T \;\; \dots \;\; (CA^{n-1})^T]^T$ | Observable iff $\text{rank}(\mathcal{O}) = n$ |
| State-feedback pole placement | $u = -K\mathbf{x} \implies \det(sI - (A - BK)) = 0$ | $K = [k_1, \dots, k_n]$ |

### Classical stability and frequency response

| Relation | Formula | Symbols & units |
|---|---|---|
| Cubic stability condition | $a_3, a_2, a_1, a_0 > 0 \;\text{and}\; a_2 a_1 > a_3 a_0$ | Boundary: $\omega_{\text{osc}} = \sqrt{a_1/a_3}$ |
| Root Locus angle & magnitude | $\angle G(s)H(s) = \pm 180^\circ(2k+1), \quad K = 1/|G(s)H(s)|$ | $k = 0, 1, 2, \dots$; $K \ge 0$ |
| Root Locus asymptotes | $\sigma_a = \dfrac{\sum p_j - \sum z_i}{n - m}, \quad \theta_a = \dfrac{(2k+1)180^\circ}{n - m}$ | $n$ poles, $m$ finite zeros |
| Breakaway / break-in | $\dfrac{dK}{ds} = 0$, where $K(s) = -\dfrac{1}{G(s)H(s)}$ | Keep real roots on valid real-axis segments |
| Gain & Phase Margins | $GM_{\text{dB}} = -20\log_{10}|L(j\omega_{pc})|, \quad PM = 180^\circ + \angle L(j\omega_{gc})$ | Stable (min-phase) if $GM_{\text{dB}} > 0$ and $PM > 0^\circ$ |
| Resonant peak & frequency | $M_r = \dfrac{1}{2\zeta\sqrt{1-\zeta^2}}, \quad \omega_r = \omega_n\sqrt{1 - 2\zeta^2}$ | Exists only for $\zeta < 1/\sqrt{2} \approx 0.707$ |
| Nyquist stability criterion | $Z = N + P$ | Stable iff $Z = 0 \iff N = -P$ ($N$ CW encirclements of $-1$) |

### PID tuning and control valves

| Relation | Formula | Symbols & units |
|---|---|---|
| ISA vs. parallel PID | $G_c(s) = K_p(1 + \frac{1}{T_i s} + T_d s) = K_p + \frac{K_i}{s} + K_d s$ | $K_i = K_p/T_i$, $K_d = K_p T_d$, $PB = 100\%/K_p$ |
| Z-N Method 1 (FOPDT PID) | $K_p = 1.2\dfrac{T}{KL}, \quad T_i = 2L, \quad T_d = 0.5L$ | $K = \Delta y/\Delta u$, $L$ dead time, $T$ time constant |
| Z-N Method 2 (Ultimate PID) | $K_p = 0.6 K_u, \quad T_i = 0.5 P_u, \quad T_d = 0.125 P_u$ | $K_u$ ultimate gain, $P_u = 2\pi/\omega_u$ (s) |
| Liquid valve sizing | $Q = C_v\sqrt{\Delta P / SG}, \quad K_v = 0.865\,C_v$ | $Q$ (gpm), $\Delta P$ (psi); $K_v$ ($\text{m}^3/\text{h}$, bar) |
| Equal-percentage trim | $\dfrac{C_v(x)}{C_{v,\max}} = R^{x - 1}$ | $x \in [0, 1]$ stem lift, $R = 30\text{ to }50$ |

## Appendix B. Board traps

1. **Declaring internal stability from a cancelled transfer function:** Always check the eigenvalues of $A$, not just the simplified poles of $G(s)$. An unstable RHP pole-zero cancellation hides an exponentially growing internal state.
2. **Non-monic denominator in canonical forms:** Reading $[-a_0, -a_1, \dots]$ into the companion matrix without first dividing by the leading coefficient $a_n$ produces completely wrong eigenvalues.
3. **Confusing Special Case 1 and Special Case 2 in Routh:** A single zero in the first column with nonzero entries to its right requires the $\varepsilon$-method; an entire row of zeros requires forming the auxiliary polynomial $A(s)$ from the row above and substituting $dA/ds$.
4. **Scaling a Routh row by a negative number:** Dividing a row by a positive constant is valid; multiplying or dividing by a negative constant flips first-column signs and ruins the stability count.
5. **Keeping invalid breakaway roots on the Root Locus:** Solving $dK/ds = 0$ produces candidate points for both $K > 0$ and $K < 0$. Discard any root that does not lie on a valid real-axis locus segment (odd count of real poles + zeros to its right).
6. **Forgetting to normalize factors to Bode form $(1 + s/\omega_c)$:** Writing $G(s) = 10 / [s(s + 2)]$ and calling the DC gain $10$ instead of $10/2 = 5$ shifts the entire Bode magnitude plot by $+6\text{ dB}$ and ruins $GM$ and $\omega_{gc}$.
7. **Reading $GM$ in dB with the wrong sign:** When $|G(j\omega_{pc})| = 0.5$ ($-6\text{ dB}$), the Gain Margin is **$+6\text{ dB}$** (positive = stable), not $-6\text{ dB}$.
8. **Using $PM \approx 100\zeta$ above $\zeta = 0.7$:** The linear approximation breaks down for heavily damped systems ($\zeta > 0.7$, where $PM$ approaches $76^\circ$ to $90^\circ$).
9. **Using $\omega_u$ instead of $P_u$ in Ziegler-Nichols Method 2:** $T_i = 0.5 P_u$ and $T_d = 0.125 P_u$ use the **period** $P_u = 2\pi / \omega_u$ in seconds, never the angular frequency $\omega_u$ in rad/s.
10. **Confusing integral time $T_i$ with integral gain $K_i$:** Increasing $T_i$ **weakens** integral action ($K_i = K_p / T_i$ decreases).
11. **Inverting $SG$ in the control valve sizing formula:** $C_v = Q\sqrt{SG / \Delta P}$, not $Q\sqrt{\Delta P / SG}$. Higher fluid density requires a larger $C_v$ to pass the same volumetric flow at a given $\Delta P$.
12. **Misidentifying the purpose of over-temperature protection in self-acting controls:** Its purpose is to protect the **control system itself** (the bellows and actuator) from irreversible mechanical damage caused by excess expansion of the sealed liquid fill.

## Appendix C. Source index and figure specifications

### Source index

| Reference | Chapters / Scope used | Pack sections |
|---|---|---|
| Katsuhiko Ogata, *Modern Control Engineering* (5th ed., Prentice Hall) | Ch. 2 (pp. 13-62, State-space modeling & linearization), Ch. 5 (pp. 159-268, Routh-Hurwitz), Ch. 6 (pp. 269-397, Root Locus), Ch. 7 (pp. 398-566, Bode & Nyquist), Ch. 8 (pp. 567-647, PID tuning, Ex. 8-1), Ch. 9-10 (pp. 648-796, State-space analysis & pole placement) | Sections 1-6, Worked Examples 1-6 |
| Norman S. Nise, *Control Systems Engineering* (8th ed., Wiley) | Ch. 3 (State-space), Ch. 4 (State transition), Ch. 6 (Routh-Hurwitz special cases), Ch. 8-9 (Root Locus & compensation), Ch. 10 (Frequency response), Ch. 12 (Controllability, observability, pole placement) | Sections 1-5, Worked Examples 1-5 |
| Richard C. Dorf & Robert H. Bishop, *Modern Control Systems* (13th ed., Pearson) | Ch. 3 (State variables), Ch. 6 (Stability), Ch. 7 (Root Locus), Ch. 8-9 (Bode & Nyquist), Ch. 11 (State-space design) | Sections 1-5, Worked Examples 1, 3, 4 |
| Dale E. Seborg, Thomas F. Edgar, Duncan A. Mellichamp & Francis J. Doyle III, *Process Dynamics and Control* (4th ed., Wiley) | Ch. 4 (Linearization), Ch. 8 (PID forms, anti-windup, derivative filtering), Ch. 9 (Control valves, $C_v$, inherent/installed characteristics, fail-safe action, positioners), Ch. 12 (FOPDT & Ziegler-Nichols tuning) | Sections 1.4, 6-7, Worked Examples 6b, 7 |
| Spirax Sarco, *The Steam and Condensate Loop / Steam Engineering Principles* | Self-acting temperature control loops (bulb, capillary, actuator, valve), fail-safe selection, over-temperature protection | Section 7.1, 7.4 |
| CHED Memorandum Order No. 97, Series of 2017 | BSME Control Engineering course description and topic scope | Course framing, Sections 1-7 |

### Figure inventory (`Images/`)

| File | Section | Description and data basis |
|---|---|---|
| `ce-pid-01-state-space-architecture.webp` | Section 1.1 | Vector state-space block diagram ($\dot{\mathbf{x}} = A\mathbf{x} + B\mathbf{u}$, $\mathbf{y} = C\mathbf{x} + D\mathbf{u}$) and controllable canonical integrator chain for Worked Example 1a |
| `ce-pid-02-state-response-and-eigenvalues.webp` | Section 2.3 | Computed zero-input, zero-state, and total state trajectories for $x_1(t)$ and $s$-plane eigenvalue placement ($-1, -2 \to -4 \pm j4$) for Worked Example 2 |
| `ce-pid-03-routh-stability-boundary.webp` | Section 3.2 | Computed closed-loop step responses at $K = 16, 48, 60$ and rightmost pole $\max(\text{Re}\,s_i)$ versus $K$, which crosses zero at $K_{\text{crit}} = 48$ (Worked Example 3a) |
| `ce-pid-04-root-locus-and-design.webp` | Section 4.2 | Exact computed Root Locus of $G(s)H(s) = K/[s(s+2)(s+4)]$ showing real-axis segments, asymptotes from $\sigma_a = -2$, breakaway at $s = -0.845$, $j\omega$-crossing at $K = 48$, and $\zeta = 0.5$ design point at $K = 8.30$ (Worked Example 4) |
| `ce-pid-05-bode-and-margins.webp` | Section 5.2 | Computed Bode magnitude and phase plots (exact + straight-line asymptotes) for $G(s) = 1.5/[s(s+1)(0.5s+1)]$ annotating $\omega_{gc}, \omega_{pc}, GM = +6.02\text{ dB}, PM = +20.0^\circ$ (Worked Example 5) |
| `ce-pid-06-nyquist-stability.webp` | Section 5.3 | Computed Nyquist polar plot for $G(s) = 1.5/[s(s+1)(0.5s+1)]$ showing $-1 + j0$, unit circle intersection ($PM$), negative real-axis crossing ($-1/GM = -0.50$), and $Z = N + P = 0$ |
| `ce-pid-07-ziegler-nichols-and-pid-tuning.webp` | Section 6.3 | Computed FOPDT open-loop reaction curve ($K = 2.0, L = 12\text{ s}, T = 60\text{ s}$) for Worked Example 6b and closed-loop Z-N P, Z-N PID, and detuned PID step responses for Worked Example 6a |
| `ce-pid-08-control-valve-and-self-acting-loop.webp` | Section 7.4 | Inherent control valve flow characteristics (quick-opening, linear, equal-percentage $R = 50$) with Worked Example 7 operating points, and four-component self-acting thermal plant temperature control loop schematic |
