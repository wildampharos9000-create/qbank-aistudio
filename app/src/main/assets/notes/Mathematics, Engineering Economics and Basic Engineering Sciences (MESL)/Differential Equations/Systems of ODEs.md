---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Differential Equations
semester: 2nd Year - 1st Semester
topic: "Differential equations"
subtopic:
  - "Laplace transforms & systems"
  - "Higher-order linear equations"
concepts:
  - matrix formulation of first-order linear systems
  - reduction of nth-order scalar ODEs to first-order systems and companion matrix
  - linear system existence-uniqueness, superposition, Wronskian, and Abel's identity
  - differential operator D elimination method and redundant constant check
  - Laplace transform method for coupled linear systems and system transfer matrix
  - eigenvalue-eigenvector method (distinct real, complex conjugate, repeated defective)
  - algebraic vs geometric multiplicity and generalized eigenvector chains
  - fundamental matrix, matrix exponential e^{At}, and diagonalization decoupling
  - nonhomogeneous linear systems via undetermined coefficients and variation of parameters
  - autonomous planar systems, phase portraits, nullclines, and stability definitions
  - trace-determinant classification of 2D linear equilibria (nodes, saddles, spirals, centers)
  - Jacobian matrix linearization and Hartman-Grobman theorem for almost-linear systems
  - conservative and Hamiltonian systems, separatrices, and nonlinear pendulum
  - Lyapunov direct method for stability, limit cycles, and Poincare-Bendixson theorem
  - coupled spring-mass normal modes, multi-loop circuits, interconnected mixing tanks, and predator-prey models
sources:
  - "Kohler & Johnson, Elementary Differential Equations with Boundary Value Problems (2nd ed.), Ch. 4 (Sec. 4.1-4.8, 4.10; book pp. 213-287, 300-310; PDF pp. 230-304, 317-327), Sec. 5.5 (book pp. 359-367; PDF pp. 376-384), Ch. 6 (Sec. 6.1-6.7; book pp. 391-466; PDF pp. 408-483)"
status: unread
board-subject: MESL
tags:
  - differential-equations
  - systems-of-odes
  - eigenvalues-eigenvectors
  - matrix-exponential
  - phase-portraits
  - linearization
  - lyapunov-stability
  - reading-pack
needs:
  - "[[Higher-Order Linear ODEs]]"
---

# Systems of ODEs

> [!abstract] Overview
> - **Section 1 (Matrix formulation, reduction, and linear theory):** writing coupled ODEs as $\mathbf{y}' = P(t)\mathbf{y} + \mathbf{g}(t)$, converting any $n$-th order scalar ODE into a first-order companion system, existence-uniqueness intervals, superposition, and the matrix Wronskian (Worked Example 1).
> - **Section 2 (Operator elimination and Laplace transforms for systems):** solving $2 \times 2$ constant-coefficient systems by $D$-operator elimination while pruning redundant arbitrary constants, and solving forced initial value problems directly in the $s$-domain via $\mathbf{Y}(s) = (sI - A)^{-1}[\mathbf{y}_0 + \mathbf{G}(s)]$ (Worked Examples 2 and 3).
> - **Section 3 (Eigenvalue-eigenvector method):** deriving the exponential trial $\mathbf{y} = e^{\lambda t}\mathbf{x}$ for homogeneous constant-coefficient systems across all three spectral cases: distinct real eigenvalues, complex conjugate pairs, and repeated defective eigenvalues with generalized eigenvectors (Worked Examples 4, 5, and 6).
> - **Section 4 (Fundamental matrices, $e^{At}$, and nonhomogeneous systems):** constructing fundamental matrices $\Phi(t)$, computing the matrix exponential $e^{At}$ by diagonalization and decoupling transformations, and solving forced systems with undetermined coefficients and variation of parameters (Worked Examples 7 and 8).
> - **Section 5 (2D linear phase portraits and trace-determinant classification):** interpreting solution vectors as parameterized trajectories in the phase plane, distinguishing Lyapunov stability from asymptotic stability, and classifying every $2 \times 2$ linear equilibrium from trace $\tau$ and determinant $\Delta$.
> - **Section 6 (Nonlinear autonomous systems):** locating equilibrium points, linearizing via the Jacobian matrix (Theorem 6.4 and Hartman-Grobman), analyzing conservative Hamiltonian systems, proving stability on borderline cases with Lyapunov's direct method, and trapping periodic orbits with the Poincare-Bendixson theorem (Worked Examples 9 and 10).
> - **Section 7 (Engineering applications):** normal modes of coupled two-degree-of-freedom spring-mass systems, state-space modeling of multi-loop RL electrical networks, interconnected mixing tanks, and Lotka-Volterra predator-prey dynamics (Worked Examples 11 and 12).
> - **Practice and reference tools:** 7 folded self-checks (Section 8), the Board-Exam Solving Guide (Under 3 Minutes), Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index). Scalar linear methods live in [[Higher-Order Linear ODEs]], transform tables and convolution in [[Laplace Transforms]], numerical integrators for systems in [[Numerical Methods for ODEs]], and multi-DOF modal engineering in [[Vibrations]].

**Sources.** Werner E. Kohler and Lee W. Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed., Addison-Wesley), Chapter 4 (Sections 4.1 to 4.8 and 4.10, book pp. 213-287 and 300-310), Section 5.5 (book pp. 359-367), and Chapter 6 (Sections 6.1 to 6.7, book pp. 391-466), cited by section and book page as *(Kohler & Johnson Sec. 4.5, p. 248)*. Standard undergraduate engineering ODE theory supplies the $D$-operator elimination procedure, Lyapunov's direct method, limit cycles and the Poincare-Bendixson theorem, coupled spring-mass normal-mode analysis, and two-loop RL state-space formulation; outside material is labeled where introduced.

**How to read this pack.** Sections 1 through 4 build the exact algebraic and matrix machinery for linear systems, moving from setup and elimination to eigenvalues, matrix exponentials, and forcing. Sections 5 and 6 shift to geometric and qualitative analysis in the phase plane, first for linear systems and then for nonlinear systems where closed-form formulas rarely exist. Section 7 translates physical mechanical, electrical, chemical, and ecological systems into coupled equations.

**Assumed background.** This pack builds directly on [[Higher-Order Linear ODEs]] (characteristic equations, Wronskian determinants, $D$-operators, undetermined coefficients, variation of parameters), [[First-Order ODEs]] (integrating factors and direction fields), and [[Laplace Transforms]] (partial fractions and inverse transforms). Familiarity with $2 \times 2$ and $3 \times 3$ matrix multiplication, determinants, and row reduction from algebra is assumed.

## 1. Matrix formulation, reduction of higher-order ODEs, and linear system theory

Single scalar ODEs model isolated objects: one spring-mass block, one brine tank, or one RLC loop. Real engineering assemblies are coupled. When two brine tanks pump fluid back and forth, the salt concentration in Tank 1 depends on Tank 2 at the same instant that Tank 2 depends on Tank 1. Neither equation can be solved alone by the scalar methods of [[First-Order ODEs]], because each equation contains an unknown function governed by the other. Matrix notation packages all coupled equations into a single vector differential equation so that the entire theory of [[Higher-Order Linear ODEs]] carries over with one unified structure *(Kohler & Johnson Sec. 4.1, pp. 214-215)*.

### 1.1 Standard matrix form of a first-order linear system

A **system of $n$ first-order linear differential equations** in the unknown scalar functions $y_1(t), y_2(t), \dots, y_n(t)$ has the normal form:

$$y_i'(t) = p_{i1}(t)y_1(t) + p_{i2}(t)y_2(t) + \dots + p_{in}(t)y_n(t) + g_i(t), \quad i = 1, 2, \dots, n$$

Collecting the unknowns into a column vector $\mathbf{y}(t) = [y_1(t), y_2(t), \dots, y_n(t)]^T$, the coefficients into an $n \times n$ matrix function $P(t) = [p_{ij}(t)]$, and the forcing terms into a vector $\mathbf{g}(t) = [g_1(t), \dots, g_n(t)]^T$ condenses the entire system into one vector equation *(Kohler & Johnson Sec. 4.1, p. 219)*:

$$\mathbf{y}'(t) = P(t)\mathbf{y}(t) + \mathbf{g}(t), \quad a < t < b$$

Many engineering texts write the state vector as $\mathbf{x}(t)$ and a constant coefficient matrix as $A$ and write $\mathbf{x}' = A\mathbf{x} + \mathbf{g}(t)$. Both notations denote the exact same object. When $\mathbf{g}(t) = \mathbf{0}$ on $(a, b)$, the system is **homogeneous** ($\mathbf{y}' = P(t)\mathbf{y}$); otherwise it is **nonhomogeneous**.

> [!info] Matrix-valued and vector-valued calculus
> A **matrix function** $A(t) = [a_{ij}(t)]$ is differentiated or integrated **entry by entry**: $A'(t) = [a_{ij}'(t)]$ and $\int A(t)\,dt = [\int a_{ij}(t)\,dt]$. The product rule holds provided **matrix multiplication order is preserved**:
>
> $$\frac{d}{dt}[A(t)B(t)] = A'(t)B(t) + A(t)B'(t)$$
>
> *(Kohler & Johnson Sec. 4.1, pp. 216-220)*

> [!tip] Quick fact
> In the matrix product rule $\frac{d}{dt}(AB) = A'B + AB'$, never commute $A$ and $B$. Because $AB \ne BA$ in general, swapping the order breaks the derivative whenever $A$ and $B$ do not commute.

![[sys-01-method-roadmap.webp|560]]
*Classification of ODE systems and selection map across linear algebraic, spectral, transform, and nonlinear qualitative methods. Synthesized from Kohler & Johnson Chapters 4, 5, and 6.*

### 1.2 Converting an $n$-th order scalar ODE into a first-order system

Every $n$-th order linear scalar ODE from [[Higher-Order Linear ODEs]],

$$y^{(n)} + a_{n-1}(t)y^{(n-1)} + \dots + a_1(t)y' + a_0(t)y = f(t)$$

can be rewritten as an equivalent system of $n$ first-order linear equations by defining the **state variables** as successive derivatives of $y(t)$ *(Kohler & Johnson Sec. 4.2, pp. 225-226)*:

$$y_1 = y, \quad y_2 = y', \quad y_3 = y'', \quad \dots, \quad y_n = y^{(n-1)}$$

Differentiating each state variable yields $y_1' = y_2$, $y_2' = y_3$, ..., $y_{n-1}' = y_n$, while the last derivative $y_n' = y^{(n)}$ is read directly by solving the original ODE for its highest derivative. The resulting coefficient matrix has ones on the superdiagonal and the negated coefficients $[-a_0, -a_1, \dots, -a_{n-1}]$ across its bottom row; this structure is called the **companion matrix** of the scalar ODE.

> [!tip] Quick fact
> Reducing an $n$-th order scalar ODE to an $n \times n$ first-order system does not make hand calculation shorter than the scalar methods of [[Higher-Order Linear ODEs]]. Its primary engineering value is that every standard numerical ODE solver (Euler, Heun, RK4 in [[Numerical Methods for ODEs]]) and state-space controller operates exclusively on first-order vector systems $\mathbf{y}' = \mathbf{f}(t, \mathbf{y})$.

### 1.3 Existence-uniqueness, superposition, Wronskian, and fundamental matrices

Because scalar higher-order equations are special cases of first-order systems, the linear theory of [[Higher-Order Linear ODEs]] Section 1 generalizes verbatim to $n \times n$ systems.

> [!info] Existence and Uniqueness for First-Order Linear Systems (Theorem 4.1)
> Consider the initial value problem $\mathbf{y}'(t) = P(t)\mathbf{y}(t) + \mathbf{g}(t)$ with $\mathbf{y}(t_0) = \mathbf{y}_0$. If every entry $p_{ij}(t)$ of $P(t)$ and every component $g_i(t)$ of $\mathbf{g}(t)$ is **continuous** on an open interval $(a, b)$ containing $t_0$, then a **unique solution** $\mathbf{y}(t)$ exists on the entire interval $(a, b)$.
>
> *(Kohler & Johnson Sec. 4.2, p. 224)*

For the homogeneous system $\mathbf{y}' = P(t)\mathbf{y}$ on $(a, b)$:

1. **Principle of Superposition (Theorem 4.2):** If $\mathbf{y}_1(t), \dots, \mathbf{y}_r(t)$ are solutions, then any linear combination $c_1\mathbf{y}_1(t) + \dots + c_r\mathbf{y}_r(t)$ is also a solution *(Kohler & Johnson Sec. 4.3, p. 229)*.
2. **Wronskian and Abel's Identity (Theorems 4.3-4.4):** For $n$ solutions $\mathbf{y}_1(t), \dots, \mathbf{y}_n(t)$, assemble the $n \times n$ **solution matrix** $\Phi(t) = [\mathbf{y}_1(t), \mathbf{y}_2(t), \dots, \mathbf{y}_n(t)]$. Its determinant is the **Wronskian** $W(t) = \det \Phi(t)$. The Wronskian satisfies **Abel's identity for systems** *(Kohler & Johnson Sec. 4.3, pp. 231-234)*:
   $$W(t) = W(t_0)\exp\!\left(\int_{t_0}^{t} \text{tr}\,P(s)\,ds\right)$$
   where $\text{tr}\,P(s) = p_{11}(s) + p_{22}(s) + \dots + p_{nn}(s)$ is the trace of $P(s)$. Consequently, $W(t)$ is either identically zero on $(a, b)$ (solutions are linearly dependent) or never zero on $(a, b)$ (solutions are linearly independent).
3. **Fundamental Set and Fundamental Matrix (Theorem 4.5):** Any $n$ linearly independent solutions form a **fundamental set of solutions**, and placing them as columns creates a **fundamental matrix** $\Phi(t)$. Every solution of $\mathbf{y}' = P(t)\mathbf{y}$ has the form $\mathbf{y}(t) = \Phi(t)\mathbf{c}$ for a unique constant vector $\mathbf{c} \in \mathbb{R}^n$ *(Kohler & Johnson Sec. 4.3, pp. 234-235)*.

> [!tip] Quick fact
> To test whether $n$ solution vectors of $\mathbf{y}' = P(t)\mathbf{y}$ form a fundamental set on $(a, b)$, evaluate $W(t_0) = \det[\mathbf{y}_1(t_0), \dots, \mathbf{y}_n(t_0)]$ at **one convenient point** $t_0 \in (a, b)$ (typically $t_0 = 0$). If $W(t_0) \ne 0$, independence holds on the whole interval.

> [!example] Worked Example 1. Two-Tank Mixing Formulation and Scalar-to-System Reduction
> *(Kohler & Johnson Sec. 4.1, Example 1, pp. 214-215; Sec. 4.2, Example 2, p. 226)*
>
> **(a)** Two 500-gal tanks are connected in a closed loop with external inflows and outflows. Initially, Tank 1 holds 200 gal of fresh water ($Q_1(0) = 0\text{ lb}$), and Tank 2 holds 300 gal of brine containing $50\text{ lb}$ of salt ($Q_2(0) = 50\text{ lb}$). Brine enters Tank 1 from outside at $10\text{ gal/min}$ with concentration $0.5\text{ lb/gal}$, and fresh water enters Tank 2 from outside at $12\text{ gal/min}$. Interconnecting pipes pump $2\text{ gal/min}$ from Tank 1 to Tank 2 and $6\text{ gal/min}$ from Tank 2 to Tank 1. External drains remove $4\text{ gal/min}$ from Tank 1 and $8\text{ gal/min}$ from Tank 2. Write the coupled IVP in matrix form and find its valid time interval.
>
> **(b)** Rewrite the third-order scalar IVP $y''' - t^2 y'' + 3t y' + 5y = e^{-4t}$ with $y(0) = 1$, $y'(0) = 3$, $y''(0) = 7$ as a first-order linear matrix system.
>
> **Basis:** Well-stirred tanks (uniform concentration $C_i = Q_i / V_i$); flow halts when either tank overflows or empties.
>
> **Part (a) Step 1: Track liquid volumes and valid time interval.**
> Tank 1 receives $10 + 6 = 16\text{ gal/min}$ and loses $2 + 4 = 6\text{ gal/min}$, a net gain of $10\text{ gal/min}$:
>
> $$V_1(t) = 200 + 10t\ \text{gal}$$
>
> Tank 2 receives $12 + 2 = 14\text{ gal/min}$ and loses $6 + 8 = 14\text{ gal/min}$, so its volume stays constant:
>
> $$V_2(t) = 300\ \text{gal}$$
>
> Tank 1 reaches its $500\text{ gal}$ capacity when $200 + 10t = 500$ at $t = 30\text{ min}$. The valid physical interval is $0 \le t \le 30\text{ min}$.
>
> **Part (a) Step 2: Apply salt mass balance ($\text{rate in} - \text{rate out}$) to each tank.**
> External salt inflow to Tank 1 is $(10\text{ gal/min})(0.5\text{ lb/gal}) = 5\text{ lb/min}$. Total outflow from Tank 1 is $6\text{ gal/min}$ at concentration $Q_1/V_1$, while Tank 2 loses $14\text{ gal/min}$ at concentration $Q_2/V_2$:
>
> $$\frac{dQ_1}{dt} = 5 + 6\left(\frac{Q_2}{300}\right) - 6\left(\frac{Q_1}{200 + 10t}\right) = -\frac{6}{200 + 10t}Q_1 + \frac{1}{50}Q_2 + 5$$
>
> $$\frac{dQ_2}{dt} = 2\left(\frac{Q_1}{200 + 10t}\right) - 14\left(\frac{Q_2}{300}\right) = \frac{2}{200 + 10t}Q_1 - \frac{7}{150}Q_2$$
>
> **Part (b) Step 1: Define state variables and differentiate.**
> Set $y_1 = y$, $y_2 = y'$, and $y_3 = y''$. Then $y_1' = y_2$, $y_2' = y_3$, and from the ODE, $y_3' = y''' = -5y_1 - 3ty_2 + t^2 y_3 + e^{-4t}$.
>
> > [!success] Answer
> > **(a)** On $0 \le t \le 30\text{ min}$:
> > $$\begin{bmatrix} Q_1' \\ Q_2' \end{bmatrix} = \begin{bmatrix} -\frac{6}{200 + 10t} & \frac{1}{50} \\ \frac{2}{200 + 10t} & -\frac{7}{150} \end{bmatrix}\begin{bmatrix} Q_1 \\ Q_2 \end{bmatrix} + \begin{bmatrix} 5 \\ 0 \end{bmatrix}, \quad \mathbf{Q}(0) = \begin{bmatrix} 0 \\ 50 \end{bmatrix}\ \text{lb}$$
> >
> > **(b)** On $-\infty < t < \infty$:
> > $$\begin{bmatrix} y_1' \\ y_2' \\ y_3' \end{bmatrix} = \begin{bmatrix} 0 & 1 & 0 \\ 0 & 0 & 1 \\ -5 & -3t & t^2 \end{bmatrix}\begin{bmatrix} y_1 \\ y_2 \\ y_3 \end{bmatrix} + \begin{bmatrix} 0 \\ 0 \\ e^{-4t} \end{bmatrix}, \quad \mathbf{y}(0) = \begin{bmatrix} 1 \\ 3 \\ 7 \end{bmatrix}$$

## 2. Operator elimination method and Laplace transforms for linear systems

Before introducing matrix eigenvalues, two direct methods solve small constant-coefficient systems using tools already mastered in [[Higher-Order Linear ODEs]] and [[Laplace Transforms]]: **$D$-operator elimination** (best for quick $2 \times 2$ hand calculations) and **Laplace transforms** (best for forced initial value problems with known initial conditions or discontinuous inputs).

![[sys-02-elimination-vs-eigen-workflow.webp|560]]
*Comparison of the three exact algebraic pipelines for constant-coefficient linear systems: D-operator elimination, eigenvalue-eigenvector decomposition, and Laplace transform transfer matrices.*

### 2.1 Differential operator ($D$-operator) elimination

Write $D = d/dt$. As established in [[Higher-Order Linear ODEs]] Section 4, linear constant-coefficient differential operators commute ($L_1(D)L_2(D) = L_2(D)L_1(D)$) and obey ordinary polynomial algebra. A $2 \times 2$ constant-coefficient linear system:

$$\begin{aligned} L_1(D)x + L_2(D)y &= g_1(t) \\ L_3(D)x + L_4(D)y &= g_2(t) \end{aligned}$$

is decoupled just like two linear algebraic equations via Cramer's rule. Applying $L_4(D)$ to the first equation and $L_2(D)$ to the second, then subtracting, eliminates $y$:

$$\bigl[L_1(D)L_4(D) - L_2(D)L_3(D)\bigr]x = L_4(D)g_1(t) - L_2(D)g_2(t)$$

Similarly, eliminating $x$ yields the same operator determinant acting on $y$:

$$\bigl[L_1(D)L_4(D) - L_2(D)L_3(D)\bigr]y = L_1(D)g_2(t) - L_3(D)g_1(t)$$

**The critical rule on arbitrary constants:** The number of independent arbitrary constants in the general solution equals the **degree of the operator determinant** $\Delta(D) = L_1(D)L_4(D) - L_2(D)L_3(D)$ (provided $\Delta(D)$ is not identically zero). If you solve both scalar equations independently, you introduce $2n$ constants instead of $n$. You **must substitute back** into one of the original differential equations (or solve for the second variable directly from the original system without integrating a second time) to express the extra constants in terms of the $n$ independent ones. *(Standard ODE theory, extending [[Higher-Order Linear ODEs]] Sec. 4.)*

> [!tip] Quick fact
> Whenever an original equation gives $y$ algebraically in terms of $x$ and $x'$ (for example, $x' = 2x + 3y \Rightarrow y = \frac{1}{3}(x' - 2x)$), compute $y(t)$ directly from that equation instead of solving a second scalar ODE. That shortcut eliminates the redundant-constant trap completely.

> [!example] Worked Example 2. Solving a $2 \times 2$ Coupled System by $D$-Operator Elimination
> *(Board-format worked example)*
>
> Solve the initial value problem by operator elimination:
>
> $$x' = 2x + 3y, \qquad y' = 2x + y, \qquad x(0) = 1, \quad y(0) = 4$$
>
> **Basis:** Constant-coefficient homogeneous linear system; $D = d/dt$.
>
> **Step 1: Rewrite in $D$-operator form.**
>
> $$(D - 2)x - 3y = 0$$
>
> $$-2x + (D - 1)y = 0$$
>
> **Step 2: Compute the operator determinant and eliminate $y$.**
>
> $$\bigl[(D - 2)(D - 1) - (-3)(-2)\bigr]x = 0$$
>
> $$(D^2 - 3D + 2 - 6)x = (D^2 - 3D - 4)x = (D - 4)(D + 1)x = 0$$
>
> Because $\deg(\Delta(D)) = 2$, the general solution has **2** independent arbitrary constants.
>
> **Step 3: Solve the scalar ODE for $x(t)$.**
> The characteristic roots are $r_1 = 4$ and $r_2 = -1$:
>
> $$x(t) = c_1 e^{4t} + c_2 e^{-t}$$
>
> **Step 4: Recover $y(t)$ directly from the first original equation (no extra constants).**
> From $x' = 2x + 3y$, we have $y = \frac{1}{3}(x' - 2x)$:
>
> $$x'(t) = 4c_1 e^{4t} - c_2 e^{-t}$$
>
> $$y(t) = \frac{1}{3}\bigl[(4c_1 e^{4t} - c_2 e^{-t}) - 2(c_1 e^{4t} + c_2 e^{-t})\bigr] = \frac{1}{3}(2c_1 e^{4t} - 3c_2 e^{-t}) = \frac{2}{3}c_1 e^{4t} - c_2 e^{-t}$$
>
> **Step 5: Apply the initial conditions $x(0) = 1$, $y(0) = 4$.**
>
> $$c_1 + c_2 = 1$$
>
> $$\frac{2}{3}c_1 - c_2 = 4$$
>
> Adding the two equations gives $\frac{5}{3}c_1 = 5$, so $c_1 = 3$ and $c_2 = 1 - 3 = -2$.
>
> > [!success] Answer
> > $$x(t) = 3e^{4t} - 2e^{-t}, \qquad y(t) = 2e^{4t} + 2e^{-t}$$

### 2.2 Solving linear systems with Laplace transforms

For a constant-coefficient initial value problem $\mathbf{y}' = A\mathbf{y} + \mathbf{g}(t)$, $\mathbf{y}(0) = \mathbf{y}_0$ on $t \ge 0$, taking the Laplace transform component by component converts the coupled derivatives into a single linear algebraic matrix system *(Kohler & Johnson Sec. 5.5, pp. 360-363)*:

$$\mathcal{L}\{\mathbf{y}'(t)\} = s\mathbf{Y}(s) - \mathbf{y}_0 = A\mathbf{Y}(s) + \mathbf{G}(s)$$

Collecting $\mathbf{Y}(s)$ on the left yields:

$$(sI - A)\mathbf{Y}(s) = \mathbf{y}_0 + \mathbf{G}(s) \quad \Rightarrow \quad \mathbf{Y}(s) = (sI - A)^{-1}\bigl[\mathbf{y}_0 + \mathbf{G}(s)\bigr]$$

The matrix $(sI - A)^{-1}$ is the **system transfer matrix** (also called the resolvent matrix). Its denominator is $\det(sI - A)$, which is the characteristic polynomial of $A$; its poles in the $s$-plane are precisely the eigenvalues of $A$. Moreover, taking the Laplace transform of $\Phi' = A\Phi$, $\Phi(0) = I$ proves the identity *(Kohler & Johnson Sec. 5.5, p. 363)*:

$$\mathcal{L}\{e^{At}\} = (sI - A)^{-1}$$

> [!tip] Quick fact
> Laplace transforms shine on coupled IVPs when $\mathbf{g}(t)$ contains step functions, impulses, or mixed forcing terms, because initial conditions enter at Step 1 and never require a separate variation-of-parameters integral.

> [!example] Worked Example 3. Nonhomogeneous System IVP via Laplace Transforms
> *(Kohler & Johnson Sec. 5.5, Example 2, pp. 361-362)*
>
> Solve the initial value problem on $t \ge 0$:
>
> $$\mathbf{y}' = \begin{bmatrix} 1 & 2 \\ 2 & 1 \end{bmatrix}\mathbf{y} + \begin{bmatrix} e^{2t} \\ -2t \end{bmatrix}, \qquad \mathbf{y}(0) = \begin{bmatrix} 1 \\ -2 \end{bmatrix}$$
>
> **Basis:** Standard unilateral Laplace transform on $t \ge 0$; $\mathcal{L}\{e^{2t}\} = \frac{1}{s-2}$ and $\mathcal{L}\{-2t\} = -\frac{2}{s^2}$.
>
> **Step 1: Compute the transfer matrix $(sI - A)^{-1}$.**
>
> $$sI - A = \begin{bmatrix} s - 1 & -2 \\ -2 & s - 1 \end{bmatrix}$$
>
> $$\det(sI - A) = (s - 1)^2 - 4 = s^2 - 2s - 3 = (s + 1)(s - 3)$$
>
> $$(sI - A)^{-1} = \frac{1}{(s + 1)(s - 3)}\begin{bmatrix} s - 1 & 2 \\ 2 & s - 1 \end{bmatrix}$$
>
> **Step 2: Multiply $(sI - A)^{-1}$ by $\mathbf{y}_0 + \mathbf{G}(s)$.**
>
> $$\mathbf{y}_0 + \mathbf{G}(s) = \begin{bmatrix} 1 + \frac{1}{s - 2} \\ -2 - \frac{2}{s^2} \end{bmatrix} = \begin{bmatrix} \frac{s - 1}{s - 2} \\ \frac{-2s^2 - 2}{s^2} \end{bmatrix}$$
>
> $$Y_1(s) = \frac{1}{(s + 1)(s - 3)}\left[\frac{(s - 1)^2}{s - 2} - \frac{4s^2 + 4}{s^2}\right] = \frac{s^4 - 6s^3 + 9s^2 - 4s + 8}{s^2(s + 1)(s - 2)(s - 3)}$$
>
> $$Y_2(s) = \frac{1}{(s + 1)(s - 3)}\left[\frac{2(s - 1)}{s - 2} - \frac{2(s - 1)(s^2 + 1)}{s^2}\right] = \frac{-2s^4 + 8s^3 - 8s^2 + 6s - 4}{s^2(s + 1)(s - 2)(s - 3)}$$
>
> **Step 3: Decompose into partial fractions and invert term by term.**
>
> $$Y_1(s) = \frac{4}{3s^2} - \frac{8}{9s} + \frac{7}{3(s + 1)} - \frac{1}{3(s - 2)} - \frac{1}{9(s - 3)}$$
>
> $$Y_2(s) = -\frac{2}{3s^2} + \frac{10}{9s} - \frac{7}{3(s + 1)} - \frac{2}{3(s - 2)} - \frac{1}{9(s - 3)}$$
>
> Inverting each term (check at $t = 0$: $y_1(0) = -\frac{8}{9} + \frac{21}{9} - \frac{3}{9} - \frac{1}{9} = 1$, $y_2(0) = \frac{10}{9} - \frac{21}{9} - \frac{6}{9} - \frac{1}{9} = -2$):
>
> > [!success] Answer
> > $$y_1(t) = \frac{4}{3}t - \frac{8}{9} + \frac{7}{3}e^{-t} - \frac{1}{3}e^{2t} - \frac{1}{9}e^{3t}$$
> >
> > $$y_2(t) = -\frac{2}{3}t + \frac{10}{9} - \frac{7}{3}e^{-t} - \frac{2}{3}e^{2t} - \frac{1}{9}e^{3t}, \quad t \ge 0$$

## 3. Eigenvalue-eigenvector method for constant-coefficient homogeneous systems

Elimination becomes cumbersome past $n = 2$ and hides the geometric structure of the system. The **eigenvalue-eigenvector method** exposes the natural directions of motion in state space and extends cleanly to any dimension $n$.

### 3.1 The exponential ansatz and the algebraic eigenvalue problem

For a constant $n \times n$ matrix $A$, consider the homogeneous system $\mathbf{y}' = A\mathbf{y}$. Just as $y = e^{rt}$ reduced a scalar constant-coefficient ODE to an algebraic polynomial in [[Higher-Order Linear ODEs]] Section 2, we try a **straight-line exponential solution** $\mathbf{y}(t) = e^{\lambda t}\mathbf{x}$, where $\lambda$ is a scalar and $\mathbf{x} \ne \mathbf{0}$ is a constant $n \times 1$ vector *(Kohler & Johnson Sec. 4.4, pp. 239-240)*.

Differentiating gives $\mathbf{y}'(t) = \lambda e^{\lambda t}\mathbf{x}$. Substituting into $\mathbf{y}' = A\mathbf{y}$ and dividing by the nonzero scalar $e^{\lambda t}$ yields the **algebraic eigenvalue problem**:

$$A\mathbf{x} = \lambda\mathbf{x} \quad \iff \quad (A - \lambda I)\mathbf{x} = \mathbf{0}$$

A nontrivial vector $\mathbf{x} \ne \mathbf{0}$ exists if and only if $A - \lambda I$ is singular, meaning its determinant vanishes:

$$p(\lambda) = \det(A - \lambda I) = 0$$

> [!info] Eigenvalue, eigenvector, and eigenpair
> A root $\lambda$ of the **characteristic equation** $\det(A - \lambda I) = 0$ is an **eigenvalue** of $A$. Any nonzero vector $\mathbf{x}$ satisfying $(A - \lambda I)\mathbf{x} = \mathbf{0}$ is an **eigenvector** corresponding to $\lambda$, and $(\lambda, \mathbf{x})$ is called an **eigenpair**. Physically, an eigenvector defines an **invariant direction** in state space: a trajectory starting along $\mathbf{x}$ stays on the line spanned by $\mathbf{x}$ forever while its length scales as $e^{\lambda t}$.
>
> *(Kohler & Johnson Sec. 4.4, pp. 240-241)*

> [!tip] Quick fact
> For any $2 \times 2$ matrix $A = \begin{bmatrix} a & b \\ c & d \end{bmatrix}$, write the characteristic equation directly without expanding a determinant:
>
> $$\lambda^2 - \tau\lambda + \Delta = 0, \qquad \tau = \text{tr}(A) = a + d, \quad \Delta = \det(A) = ad - bc$$
>
> Quick arithmetic check: the eigenvalues always satisfy $\lambda_1 + \lambda_2 = \tau$ and $\lambda_1 \lambda_2 = \Delta$.

### 3.2 Case 1: Distinct real eigenvalues (and complete sets of eigenvectors)

If $A$ has $n$ **linearly independent** eigenvectors $\mathbf{x}_1, \dots, \mathbf{x}_n$ with corresponding eigenvalues $\lambda_1, \dots, \lambda_n$, then $\{e^{\lambda_1 t}\mathbf{x}_1, \dots, e^{\lambda_n t}\mathbf{x}_n\}$ is a fundamental set of solutions (Theorem 4.6), and the general solution is *(Kohler & Johnson Sec. 4.5, pp. 247-248)*:

$$\mathbf{y}(t) = c_1 e^{\lambda_1 t}\mathbf{x}_1 + c_2 e^{\lambda_2 t}\mathbf{x}_2 + \dots + c_n e^{\lambda_n t}\mathbf{x}_n$$

Two important guarantees give a full set of $n$ linearly independent eigenvectors immediately:
1. All $n$ eigenvalues of $A$ are **distinct** (eigenvectors for distinct eigenvalues are always linearly independent).
2. $A$ is a **real symmetric matrix** ($A^T = A$): all eigenvalues are real, and $A$ always has $n$ mutually orthogonal eigenvectors, even when eigenvalues repeat *(Kohler & Johnson Sec. 4.5, p. 248)*.

> [!example] Worked Example 4. Distinct Real Eigenvalues IVP
> *(Kohler & Johnson Sec. 4.5, Example 1, p. 248)*
>
> Solve the initial value problem:
>
> $$y_1' = y_1 - 3y_2, \qquad y_2' = y_1 + 5y_2, \qquad y_1(0) = 1, \quad y_2(0) = 1$$
>
> **Basis:** Constant-coefficient $2 \times 2$ homogeneous linear system with $A = \begin{bmatrix} 1 & -3 \\ 1 & 5 \end{bmatrix}$.
>
> **Step 1: Find eigenvalues from trace and determinant.**
>
> $$\tau = 1 + 5 = 6, \qquad \Delta = (1)(5) - (-3)(1) = 8$$
>
> $$\lambda^2 - 6\lambda + 8 = (\lambda - 4)(\lambda - 2) = 0 \quad \Rightarrow \quad \lambda_1 = 4, \quad \lambda_2 = 2$$
>
> **Step 2: Find eigenvectors for each eigenvalue.**
> For $\lambda_1 = 4$, $(A - 4I)\mathbf{x}_1 = \mathbf{0}$ gives:
>
> $$\begin{bmatrix} -3 & -3 \\ 1 & 1 \end{bmatrix}\begin{bmatrix} x_1 \\ x_2 \end{bmatrix} = \begin{bmatrix} 0 \\ 0 \end{bmatrix} \quad \Rightarrow \quad x_1 = -x_2 \quad \Rightarrow \quad \mathbf{x}_1 = \begin{bmatrix} -1 \\ 1 \end{bmatrix}$$
>
> For $\lambda_2 = 2$, $(A - 2I)\mathbf{x}_2 = \mathbf{0}$ gives:
>
> $$\begin{bmatrix} -1 & -3 \\ 1 & 3 \end{bmatrix}\begin{bmatrix} x_1 \\ x_2 \end{bmatrix} = \begin{bmatrix} 0 \\ 0 \end{bmatrix} \quad \Rightarrow \quad x_1 = -3x_2 \quad \Rightarrow \quad \mathbf{x}_2 = \begin{bmatrix} -3 \\ 1 \end{bmatrix}$$
>
> **Step 3: Assemble the general solution and impose $\mathbf{y}(0) = [1, 1]^T$.**
>
> $$\mathbf{y}(t) = c_1 e^{4t}\begin{bmatrix} -1 \\ 1 \end{bmatrix} + c_2 e^{2t}\begin{bmatrix} -3 \\ 1 \end{bmatrix}$$
>
> $$\begin{bmatrix} -1 & -3 \\ 1 & 1 \end{bmatrix}\begin{bmatrix} c_1 \\ c_2 \end{bmatrix} = \begin{bmatrix} 1 \\ 1 \end{bmatrix}$$
>
> Adding the two rows gives $-2c_2 = 2 \Rightarrow c_2 = -1$, and then $c_1 = 1 - c_2 = 2$.
>
> > [!success] Answer
> > $$\mathbf{y}(t) = \begin{bmatrix} -2e^{4t} + 3e^{2t} \\ 2e^{4t} - e^{2t} \end{bmatrix}$$

### 3.3 Case 2: Complex conjugate eigenvalues

When a real matrix $A$ has a complex eigenvalue $\lambda = \alpha + i\beta$ ($\beta \ne 0$) with complex eigenvector $\mathbf{x} = \mathbf{a} + i\mathbf{b}$, its complex conjugate $(\bar{\lambda}, \bar{\mathbf{x}}) = (\alpha - i\beta, \mathbf{a} - i\mathbf{b})$ is automatically also an eigenpair. To extract **two real-valued linearly independent solutions** without computing the conjugate eigenpair separately, apply Euler's formula to the single complex solution $\mathbf{y}(t) = e^{(\alpha + i\beta)t}(\mathbf{a} + i\mathbf{b})$ and separate its real and imaginary parts (Theorem 4.7) *(Kohler & Johnson Sec. 4.6, pp. 257-258)*:

$$\mathbf{y}(t) = e^{\alpha t}(\cos\beta t + i\sin\beta t)(\mathbf{a} + i\mathbf{b}) = \mathbf{u}(t) + i\mathbf{v}(t)$$

$$\mathbf{u}(t) = e^{\alpha t}\bigl(\mathbf{a}\cos\beta t - \mathbf{b}\sin\beta t\bigr), \qquad \mathbf{v}(t) = e^{\alpha t}\bigl(\mathbf{a}\sin\beta t + \mathbf{b}\cos\beta t\bigr)$$

Both $\mathbf{u}(t)$ and $\mathbf{v}(t)$ are real solutions of $\mathbf{y}' = A\mathbf{y}$, and they contribute $c_1 \mathbf{u}(t) + c_2 \mathbf{v}(t)$ to the general solution.

> [!tip] Quick fact
> You only need **one** complex eigenpair $(\alpha + i\beta, \mathbf{a} + i\mathbf{b})$ per conjugate pair. Expanding $\text{Re}[e^{(\alpha+i\beta)t}(\mathbf{a}+i\mathbf{b})]$ and $\text{Im}[e^{(\alpha+i\beta)t}(\mathbf{a}+i\mathbf{b})]$ supplies both real basis solutions immediately.

> [!example] Worked Example 5. Complex Conjugate Eigenvalues in a $3 \times 3$ System IVP
> *(Kohler & Johnson Sec. 4.6, Example 2, pp. 259-261)*
>
> Solve the $3 \times 3$ initial value problem $\mathbf{y}' = A\mathbf{y}$:
>
> $$A = \begin{bmatrix} 1 & 2 & -2 \\ 2 & 5 & -2 \\ 4 & 12 & -5 \end{bmatrix}, \qquad \mathbf{y}(0) = \begin{bmatrix} 1 \\ 1 \\ 0 \end{bmatrix}$$
>
> **Basis:** Real $3 \times 3$ constant matrix; cubic characteristic polynomial must have at least one real root.
>
> **Step 1: Find the characteristic polynomial and eigenvalues.**
> Expanding $\det(A - \lambda I)$ along the first row yields:
>
> $$p(\lambda) = -(\lambda^3 - \lambda^2 + 3\lambda + 5) = -(\lambda + 1)(\lambda^2 - 2\lambda + 5) = 0$$
>
> The eigenvalues are $\lambda_1 = -1$ and $\lambda_{2,3} = 1 \pm 2i$.
>
> **Step 2: Find the real eigenvector for $\lambda_1 = -1$.**
> Solving $(A + I)\mathbf{x}_1 = \mathbf{0}$ row-reduces to $x_1 - x_3 = 0$ and $x_2 = 0$, giving:
>
> $$\mathbf{x}_1 = \begin{bmatrix} 1 \\ 0 \\ 1 \end{bmatrix}, \qquad \mathbf{y}_1(t) = e^{-t}\begin{bmatrix} 1 \\ 0 \\ 1 \end{bmatrix}$$
>
> **Step 3: Find one complex eigenvector for $\lambda_2 = 1 + 2i$ and split real/imaginary parts.**
> Solving $[A - (1 + 2i)I]\mathbf{x}_2 = \mathbf{0}$ row-reduces to $x_1 = \frac{i}{2}x_3$ and $x_2 = \frac{1}{2}x_3$. Choosing $x_3 = 2$ clears fractions:
>
> $$\mathbf{x}_2 = \begin{bmatrix} i \\ 1 \\ 2 \end{bmatrix} = \begin{bmatrix} 0 \\ 1 \\ 2 \end{bmatrix} + i\begin{bmatrix} 1 \\ 0 \\ 0 \end{bmatrix} = \mathbf{a} + i\mathbf{b}$$
>
> Computing $e^{(1 + 2i)t}(\mathbf{a} + i\mathbf{b}) = e^t(\cos 2t + i\sin 2t)(\mathbf{a} + i\mathbf{b})$ gives the two real solutions:
>
> $$\mathbf{u}(t) = e^t\begin{bmatrix} -\sin 2t \\ \cos 2t \\ 2\cos 2t \end{bmatrix}, \qquad \mathbf{v}(t) = e^t\begin{bmatrix} \cos 2t \\ \sin 2t \\ 2\sin 2t \end{bmatrix}$$
>
> **Step 4: Impose the initial condition $\mathbf{y}(0) = [1, 1, 0]^T$.**
> Evaluating $\mathbf{y}(t) = c_1\mathbf{y}_1(t) + c_2\mathbf{u}(t) + c_3\mathbf{v}(t)$ at $t = 0$:
>
> $$\begin{bmatrix} 1 & 0 & 1 \\ 0 & 1 & 0 \\ 1 & 2 & 0 \end{bmatrix}\begin{bmatrix} c_1 \\ c_2 \\ c_3 \end{bmatrix} = \begin{bmatrix} 1 \\ 1 \\ 0 \end{bmatrix}$$
>
> Row 2 gives $c_2 = 1$; Row 3 gives $c_1 + 2(1) = 0 \Rightarrow c_1 = -2$; Row 1 gives $-2 + c_3 = 1 \Rightarrow c_3 = 3$.
>
> > [!success] Answer
> > $$\mathbf{y}(t) = \begin{bmatrix} -2e^{-t} + e^t(3\cos 2t - \sin 2t) \\ e^t(\cos 2t + 3\sin 2t) \\ -2e^{-t} + 2e^t(\cos 2t + 3\sin 2t) \end{bmatrix}$$

### 3.4 Case 3: Repeated defective eigenvalues and generalized eigenvectors

Suppose $\lambda = \alpha$ is a repeated root of $\det(A - \lambda I) = 0$ with **algebraic multiplicity** $m$ (its exponent in the characteristic polynomial). The number of linearly independent eigenvectors satisfying $(A - \alpha I)\mathbf{x} = \mathbf{0}$ is its **geometric multiplicity** $k = n - \text{rank}(A - \alpha I)$, which always satisfies $1 \le k \le m$ *(Kohler & Johnson Sec. 4.7, pp. 271-272)*.

- If $k = m$ (**complete / non-defective**), the eigenvalue supplies $m$ independent solutions $e^{\alpha t}\mathbf{x}_1, \dots, e^{\alpha t}\mathbf{x}_m$ with no $t$-multipliers needed (for example, $A = \alpha I$).
- If $k < m$ (**defective**), we are short $m - k$ solutions. In the standard $2 \times 2$ defective case ($m = 2, k = 1$), trying $\mathbf{y}_2(t) = t e^{\alpha t}\mathbf{v}_1$ alone fails unless we add a companion $e^{\alpha t}\mathbf{v}_2$ term. Substituting $\mathbf{y}_2(t) = (t\mathbf{v}_1 + \mathbf{v}_2)e^{\alpha t}$ into $\mathbf{y}' = A\mathbf{y}$ and equating coefficients of $te^{\alpha t}$ and $e^{\alpha t}$ produces the **generalized eigenvector chain** *(Kohler & Johnson Sec. 4.7, p. 269)*:

$$(A - \alpha I)\mathbf{v}_1 = \mathbf{0}, \qquad (A - \alpha I)\mathbf{v}_2 = \mathbf{v}_1$$

The vector $\mathbf{v}_2$ is called a **generalized eigenvector of order 2** (it satisfies $(A - \alpha I)^2\mathbf{v}_2 = \mathbf{0}$ while $(A - \alpha I)\mathbf{v}_2 \ne \mathbf{0}$). Even though $A - \alpha I$ is singular, $(A - \alpha I)\mathbf{v}_2 = \mathbf{v}_1$ always has infinitely many solutions for a $2 \times 2$ defective matrix; pick any convenient particular solution (setting the free component to $0$). For higher-order chains of length $r$, the pattern continues: $(A - \alpha I)\mathbf{v}_j = \mathbf{v}_{j-1}$ and yields $\mathbf{y}_j(t) = e^{\alpha t}\sum_{p=0}^{j-1} \frac{t^p}{p!}\mathbf{v}_{j-p}$ *(Kohler & Johnson Sec. 4.7, pp. 276-277)*.

![[sys-03-eigenvalue-solution-modes.webp|560]]
*Time-domain response signatures of the three eigenvalue regimes: (a) distinct real growth (Worked Example 4), (b) damped complex conjugate oscillation inside an exponential envelope, and (c) defective repeated eigenvalue showing a secular $te^{\lambda t}$ transient overshoot before decay.*

> [!example] Worked Example 6. Repeated Defective Eigenvalue IVP
> *(Kohler & Johnson Sec. 4.7, Example 1, pp. 269-270)*
>
> Solve the initial value problem:
>
> $$\mathbf{y}' = \begin{bmatrix} 2 & -1 \\ 1 & 4 \end{bmatrix}\mathbf{y}, \qquad \mathbf{y}(1) = \begin{bmatrix} 1 \\ 3 \end{bmatrix}$$
>
> **Basis:** Constant $2 \times 2$ matrix with initial condition at $t_0 = 1$.
>
> **Step 1: Compute eigenvalues.**
>
> $$\tau = 2 + 4 = 6, \qquad \Delta = (2)(4) - (-1)(1) = 9$$
>
> $$\lambda^2 - 6\lambda + 9 = (\lambda - 3)^2 = 0 \quad \Rightarrow \quad \lambda = 3 \text{ (algebraic multiplicity } m = 2\text{)}$$
>
> **Step 2: Find the ordinary eigenvector $\mathbf{v}_1$.**
>
> $$(A - 3I)\mathbf{v}_1 = \begin{bmatrix} -1 & -1 \\ 1 & 1 \end{bmatrix}\begin{bmatrix} x_1 \\ x_2 \end{bmatrix} = \begin{bmatrix} 0 \\ 0 \end{bmatrix} \quad \Rightarrow \quad x_1 = -x_2$$
>
> Only one independent eigenvector exists ($k = 1 < m = 2$, so $A$ is defective). Choose $\mathbf{v}_1 = \begin{bmatrix} -1 \\ 1 \end{bmatrix}$ so $\mathbf{y}_1(t) = e^{3t}\begin{bmatrix} -1 \\ 1 \end{bmatrix}$.
>
> **Step 3: Solve $(A - 3I)\mathbf{v}_2 = \mathbf{v}_1$ for a generalized eigenvector $\mathbf{v}_2$.**
>
> $$\begin{bmatrix} -1 & -1 \\ 1 & 1 \end{bmatrix}\begin{bmatrix} u_1 \\ u_2 \end{bmatrix} = \begin{bmatrix} -1 \\ 1 \end{bmatrix} \quad \Rightarrow \quad u_1 + u_2 = 1$$
>
> Choosing the free variable $u_2 = 0$ gives $u_1 = 1$, so $\mathbf{v}_2 = \begin{bmatrix} 1 \\ 0 \end{bmatrix}$. The second independent solution is:
>
> $$\mathbf{y}_2(t) = (t\mathbf{v}_1 + \mathbf{v}_2)e^{3t} = e^{3t}\begin{bmatrix} -t + 1 \\ t \end{bmatrix}$$
>
> **Step 4: Form the general solution and impose $\mathbf{y}(1) = [1, 3]^T$.**
>
> $$\mathbf{y}(t) = c_1 e^{3t}\begin{bmatrix} -1 \\ 1 \end{bmatrix} + c_2 e^{3t}\begin{bmatrix} 1 - t \\ t \end{bmatrix}$$
>
> At $t = 1$:
>
> $$\begin{bmatrix} -e^3 & 0 \\ e^3 & e^3 \end{bmatrix}\begin{bmatrix} c_1 \\ c_2 \end{bmatrix} = \begin{bmatrix} 1 \\ 3 \end{bmatrix}$$
>
> Row 1 gives $c_1 = -e^{-3}$. Row 2 gives $e^3(-e^{-3}) + e^3 c_2 = 3 \Rightarrow -1 + e^3 c_2 = 3 \Rightarrow c_2 = 4e^{-3}$.
>
> > [!success] Answer
> > $$\mathbf{y}(t) = \begin{bmatrix} (-4t + 5)e^{3(t - 1)} \\ (4t - 1)e^{3(t - 1)} \end{bmatrix}$$

## 4. Fundamental matrices, the matrix exponential $e^{At}$, and nonhomogeneous linear systems

### 4.1 Fundamental matrices and the matrix exponential $e^{At}$

For a homogeneous system $\mathbf{y}' = P(t)\mathbf{y}$, a **fundamental matrix** $\Phi(t) = [\mathbf{y}_1(t), \dots, \mathbf{y}_n(t)]$ satisfies the matrix ODE $\Phi'(t) = P(t)\Phi(t)$ and is invertible for every $t \in (a, b)$ *(Kohler & Johnson Sec. 4.8, p. 281)*. Because $\mathbf{y}(t) = \Phi(t)\mathbf{c}$ and $\mathbf{y}(t_0) = \Phi(t_0)\mathbf{c} = \mathbf{y}_0$, solving for $\mathbf{c} = \Phi^{-1}(t_0)\mathbf{y}_0$ gives the compact **state-transition (propagator) formula**:

$$\mathbf{y}(t) = \Phi(t)\Phi^{-1}(t_0)\mathbf{y}_0$$

For a constant-coefficient system $\mathbf{y}' = A\mathbf{y}$ with $t_0 = 0$, the unique fundamental matrix satisfying $\Psi'(t) = A\Psi(t)$ and $\Psi(0) = I$ is the **matrix exponential** $e^{At}$, defined by the convergent matrix power series *(Kohler & Johnson Sec. 4.10, pp. 300-301)*:

$$e^{At} = I + At + \frac{A^2 t^2}{2!} + \frac{A^3 t^3}{3!} + \dots = \sum_{m=0}^{\infty} \frac{t^m}{m!} A^m$$

> [!info] Key properties of the matrix exponential $e^{At}$
> 1. $\frac{d}{dt}(e^{At}) = A e^{At} = e^{At} A$, and $e^{A\cdot 0} = I$.
> 2. $e^{A(t + s)} = e^{At}e^{As}$ and $(e^{At})^{-1} = e^{-At}$ for all real $t, s$.
> 3. **Propagator identity:** For any fundamental matrix $\Phi(t)$ of $\mathbf{y}' = A\mathbf{y}$, $e^{At} = \Phi(t)\Phi^{-1}(0)$, and the IVP $\mathbf{y}' = A\mathbf{y}$, $\mathbf{y}(t_0) = \mathbf{y}_0$ has the unique solution $\mathbf{y}(t) = e^{A(t - t_0)}\mathbf{y}_0$.
> 4. **Non-commutativity warning:** In general, $e^{At}e^{Bt} \ne e^{(A + B)t}$ unless $AB = BA$.
>
> *(Kohler & Johnson Sec. 4.10, pp. 301-302, 307)*

### 4.2 Computing $e^{At}$: diagonalization, decoupling, and nilpotent splitting

Three practical methods compute $e^{At}$ in closed form without summing an infinite series:

1. **Via any fundamental matrix:** Find $\Phi(t)$ by Section 3, then compute $e^{At} = \Phi(t)\Phi^{-1}(0)$. This works for every matrix $A$, including defective and complex cases.
2. **Diagonalization ($A = TDT^{-1}$):** When $A$ has $n$ linearly independent eigenvectors, put them as columns of $T = [\mathbf{x}_1, \dots, \mathbf{x}_n]$. Then $T^{-1}AT = D = \text{diag}(\lambda_1, \dots, \lambda_n)$ (Theorem 4.11), and *(Kohler & Johnson Sec. 4.10, pp. 304-306)*:
   $$e^{At} = T e^{Dt} T^{-1} = T\,\text{diag}(e^{\lambda_1 t}, e^{\lambda_2 t}, \dots, e^{\lambda_n t})\,T^{-1}$$
   The same similarity matrix $T$ **decouples** a nonhomogeneous system $\mathbf{y}' = A\mathbf{y} + \mathbf{g}(t)$: setting $\mathbf{y} = T\mathbf{z}$ transforms it into $n$ independent scalar first-order ODEs $\mathbf{z}' = D\mathbf{z} + T^{-1}\mathbf{g}(t)$, which are solved one by one using integrating factors from [[First-Order ODEs]] *(Kohler & Johnson Sec. 4.10, pp. 306-307)*.
3. **Nilpotent splitting for repeated eigenvalues:** Write $A = \alpha I + N$, where $N = A - \alpha I$. Because $\alpha I$ commutes with $N$, $e^{At} = e^{\alpha t}e^{Nt}$. For any $2 \times 2$ defective matrix, $N^2 = 0$ (Cayley-Hamilton), so the series terminates after two terms: $e^{At} = e^{\alpha t}(I + tN)$ *(Kohler & Johnson Sec. 4.10, Example 2, pp. 302-303)*.

![[sys-04-matrix-exponential-and-vop.webp|560]]
*(a) Commutative diagram showing how diagonalization transforms coupled evolution $e^{At}$ into independent scalar exponentials $e^{Dt}$. (b) Exact trajectories from Worked Example 7 comparing coupled state variables $y_1, y_2$ against decoupled modal coordinates $z_1, z_2$.*

> [!example] Worked Example 7. Matrix Exponential via Diagonalization and Decoupling Transformation
> *(Kohler & Johnson Sec. 4.10, Examples 3 and 4, pp. 305-307)*
>
> Let $A = \begin{bmatrix} 1 & 2 \\ 2 & 1 \end{bmatrix}$. **(a)** Diagonalize $A$ and compute $e^{At}$. **(b)** Use the decoupling substitution $\mathbf{y} = T\mathbf{z}$ to solve:
>
> $$\mathbf{y}' = \begin{bmatrix} 1 & 2 \\ 2 & 1 \end{bmatrix}\mathbf{y} + \begin{bmatrix} 1 \\ t \end{bmatrix}, \qquad \mathbf{y}(0) = \begin{bmatrix} 1 \\ -1 \end{bmatrix}$$
>
> **Basis:** $A$ is real symmetric ($A^T = A$), so it is guaranteed diagonalizable with real eigenvalues.
>
> **Part (a) Step 1: Eigenpairs and modal matrix $T$.**
> $\tau = 2$, $\Delta = 1 - 4 = -3 \Rightarrow \lambda^2 - 2\lambda - 3 = (\lambda - 3)(\lambda + 1) = 0$, so $\lambda_1 = 3$ with $\mathbf{x}_1 = [1, 1]^T$ and $\lambda_2 = -1$ with $\mathbf{x}_2 = [1, -1]^T$.
>
> $$T = \begin{bmatrix} 1 & 1 \\ 1 & -1 \end{bmatrix}, \qquad T^{-1} = \frac{1}{2}\begin{bmatrix} 1 & 1 \\ 1 & -1 \end{bmatrix}, \qquad D = T^{-1}AT = \begin{bmatrix} 3 & 0 \\ 0 & -1 \end{bmatrix}$$
>
> **Part (a) Step 2: Compute $e^{At} = T e^{Dt} T^{-1}$.**
>
> $$e^{At} = \begin{bmatrix} 1 & 1 \\ 1 & -1 \end{bmatrix}\begin{bmatrix} e^{3t} & 0 \\ 0 & e^{-t} \end{bmatrix}\frac{1}{2}\begin{bmatrix} 1 & 1 \\ 1 & -1 \end{bmatrix} = \frac{1}{2}\begin{bmatrix} e^{3t} + e^{-t} & e^{3t} - e^{-t} \\ e^{3t} - e^{-t} & e^{3t} + e^{-t} \end{bmatrix}$$
>
> **Part (b) Step 1: Transform the nonhomogeneous IVP into $\mathbf{z}$-coordinates.**
>
> $$\mathbf{z}(0) = T^{-1}\mathbf{y}(0) = \frac{1}{2}\begin{bmatrix} 1 & 1 \\ 1 & -1 \end{bmatrix}\begin{bmatrix} 1 \\ -1 \end{bmatrix} = \begin{bmatrix} 0 \\ 1 \end{bmatrix}$$
>
> $$T^{-1}\mathbf{g}(t) = \frac{1}{2}\begin{bmatrix} 1 & 1 \\ 1 & -1 \end{bmatrix}\begin{bmatrix} 1 \\ t \end{bmatrix} = \begin{bmatrix} (1 + t)/2 \\ (1 - t)/2 \end{bmatrix}$$
>
> The decoupled scalar IVPs are:
>
> $$z_1' - 3z_1 = \frac{1 + t}{2}, \quad z_1(0) = 0; \qquad z_2' + z_2 = \frac{1 - t}{2}, \quad z_2(0) = 1$$
>
> **Part (b) Step 2: Solve each scalar ODE and transform back via $\mathbf{y} = T\mathbf{z}$.**
> Using integrating factors $e^{-3t}$ and $e^t$ from [[First-Order ODEs]]:
>
> $$z_1(t) = \frac{4e^{3t} - 3t - 4}{18}, \qquad z_2(t) = 1 - \frac{t}{2} = \frac{18 - 9t}{18}$$
>
> Recombining $y_1 = z_1 + z_2$ and $y_2 = z_1 - z_2$:
>
> > [!success] Answer
> > **(a)** $e^{At} = \frac{1}{2}\begin{bmatrix} e^{3t} + e^{-t} & e^{3t} - e^{-t} \\ e^{3t} - e^{-t} & e^{3t} + e^{-t} \end{bmatrix}$
> >
> > **(b)** $\mathbf{y}(t) = \frac{1}{18}\begin{bmatrix} 4e^{3t} - 12t + 14 \\ 4e^{3t} + 6t - 22 \end{bmatrix} = \frac{1}{9}\begin{bmatrix} 2e^{3t} - 6t + 7 \\ 2e^{3t} + 3t - 11 \end{bmatrix}$

### 4.3 Nonhomogeneous linear systems: undetermined coefficients and variation of parameters

Just as in [[Higher-Order Linear ODEs]] Section 3, the general solution of $\mathbf{y}' = P(t)\mathbf{y} + \mathbf{g}(t)$ decomposes as $\mathbf{y}(t) = \mathbf{y}_c(t) + \mathbf{y}_p(t) = \Phi(t)\mathbf{c} + \mathbf{y}_p(t)$ *(Kohler & Johnson Sec. 4.8, pp. 277-278)*.

1. **Method of Undetermined Coefficients (constant $A$, elementary $\mathbf{g}(t)$):** When $\mathbf{g}(t)$ consists of polynomials, exponentials, or sinusoids, assume a vector trial $\mathbf{y}_p(t)$ of the same family with unknown constant coefficient vectors. **Important resonance caveat:** if $e^{\lambda t}$ duplicates an eigenvalue of $A$, you must include **both** $t e^{\lambda t}\mathbf{a} + e^{\lambda t}\mathbf{b}$ in the trial (not just $t e^{\lambda t}\mathbf{a}$ alone), because the vector $\mathbf{b}$ is generally needed to balance the $(A - \lambda I)\mathbf{b} = \mathbf{a} - \mathbf{g}_0$ equation *(Kohler & Johnson Sec. 4.8, pp. 279-280)*.
2. **Method of Variation of Parameters (general $P(t)$ and any continuous $\mathbf{g}(t)$):** Replace the constant vector $\mathbf{c}$ in $\mathbf{y}_c = \Phi(t)\mathbf{c}$ with an unknown vector function $\mathbf{u}(t)$, so $\mathbf{y}_p(t) = \Phi(t)\mathbf{u}(t)$. Substituting into $\mathbf{y}' = P(t)\mathbf{y} + \mathbf{g}(t)$ cancels $\Phi'(t)\mathbf{u}(t) = P(t)\Phi(t)\mathbf{u}(t)$, leaving $\Phi(t)\mathbf{u}'(t) = \mathbf{g}(t) \Rightarrow \mathbf{u}'(t) = \Phi^{-1}(t)\mathbf{g}(t)$. Integrating yields the **variation of parameters formula for systems** *(Kohler & Johnson Sec. 4.8, pp. 283-284)*:

$$\mathbf{y}(t) = \Phi(t)\Phi^{-1}(t_0)\mathbf{y}_0 + \Phi(t)\int_{t_0}^{t} \Phi^{-1}(s)\mathbf{g}(s)\,ds$$

For constant $A$, substituting $\Phi(t) = e^{At}$ gives the classic **convolution (Duhamel) integral**:

$$\mathbf{y}(t) = e^{A(t - t_0)}\mathbf{y}_0 + \int_{t_0}^{t} e^{A(t - s)}\mathbf{g}(s)\,ds$$

> [!example] Worked Example 8. Nonhomogeneous System via Variation of Parameters
> *(Kohler & Johnson Sec. 4.8, Example 3, p. 284)*
>
> Solve the initial value problem using variation of parameters:
>
> $$\mathbf{y}' = \begin{bmatrix} 1 & 2 \\ 2 & 1 \end{bmatrix}\mathbf{y} + \begin{bmatrix} e^{2t} \\ -2t \end{bmatrix}, \qquad \mathbf{y}(0) = \begin{bmatrix} 0 \\ 0 \end{bmatrix}$$
>
> **Basis:** Same matrix $A$ as Worked Example 7 ($\lambda_1 = -1, \lambda_2 = 3$), with zero initial state $\mathbf{y}_0 = \mathbf{0}$.
>
> **Step 1: Form a fundamental matrix $\Phi(t)$ and its inverse $\Phi^{-1}(t)$.**
>
> $$\Phi(t) = \begin{bmatrix} e^{-t} & e^{3t} \\ -e^{-t} & e^{3t} \end{bmatrix}, \qquad \det\Phi(t) = 2e^{2t}$$
>
> $$\Phi^{-1}(t) = \frac{1}{2e^{2t}}\begin{bmatrix} e^{3t} & -e^{3t} \\ e^{-t} & e^{-t} \end{bmatrix} = \frac{1}{2}\begin{bmatrix} e^t & -e^t \\ e^{-3t} & e^{-3t} \end{bmatrix}$$
>
> **Step 2: Evaluate the integrand $\Phi^{-1}(s)\mathbf{g}(s)$.**
>
> $$\Phi^{-1}(s)\mathbf{g}(s) = \frac{1}{2}\begin{bmatrix} e^s & -e^s \\ e^{-3s} & e^{-3s} \end{bmatrix}\begin{bmatrix} e^{2s} \\ -2s \end{bmatrix} = \frac{1}{2}\begin{bmatrix} e^{3s} + 2s e^s \\ e^{-s} - 2s e^{-3s} \end{bmatrix}$$
>
> **Step 3: Integrate component by component from $s = 0$ to $s = t$.**
> Using integration by parts ($\int s e^s\,ds = (s - 1)e^s$ and $\int s e^{-3s}\,ds = -\frac{3s + 1}{9}e^{-3s}$):
>
> $$u_1(t) = \frac{1}{2}\left[\frac{1}{3}e^{3s} + 2(s - 1)e^s\right]_0^t = \frac{1}{6}e^{3t} + (t - 1)e^t + \frac{5}{6}$$
>
> $$u_2(t) = \frac{1}{2}\left[-e^{-s} + \frac{2(3s + 1)}{9}e^{-3s}\right]_0^t = -\frac{1}{2}e^{-t} + \frac{3t + 1}{9}e^{-3t} + \frac{7}{18}$$
>
> **Step 4: Multiply $\mathbf{y}(t) = \Phi(t)\mathbf{u}(t)$.**
>
> $$y_1(t) = e^{-t}u_1(t) + e^{3t}u_2(t) = \frac{7e^{3t} - 6e^{2t} + 15e^{-t} + 24t - 16}{18}$$
>
> $$y_2(t) = -e^{-t}u_1(t) + e^{3t}u_2(t) = \frac{7e^{3t} - 12e^{2t} - 15e^{-t} - 12t + 20}{18}$$
>
> > [!success] Answer
> > $$\mathbf{y}(t) = \frac{1}{18}\begin{bmatrix} 7e^{3t} - 6e^{2t} + 15e^{-t} + 24t - 16 \\ 7e^{3t} - 12e^{2t} - 15e^{-t} - 12t + 20 \end{bmatrix}$$

## 5. Phase portraits and equilibrium classification for 2D linear systems

When an ODE system does not depend explicitly on time $t$, it is **autonomous**: $\mathbf{y}' = \mathbf{f}(\mathbf{y})$. Instead of plotting $y_1(t)$ and $y_2(t)$ separately against $t$, we can plot the parameterized curve $(y_1(t), y_2(t))$ directly in the **phase plane**. Time $t$ becomes the parameter along the curve, and arrows indicate the direction of motion as $t$ increases. A collection of representative trajectories in the phase plane is called a **phase portrait** *(Kohler & Johnson Sec. 4.5, pp. 250-251; Sec. 6.2, pp. 402-405)*.

### 5.1 Equilibria, nullclines, and stability definitions

> [!info] Equilibrium point and nullclines
> A constant vector $\mathbf{y}_e$ is an **equilibrium solution** (or **critical point**) of $\mathbf{y}' = \mathbf{f}(\mathbf{y})$ if $\mathbf{f}(\mathbf{y}_e) = \mathbf{0}$. A trajectory starting at $\mathbf{y}_e$ remains there for all time. For a planar system $x' = f(x, y)$, $y' = g(x, y)$, the curve $f(x, y) = 0$ is the **$x$-nullcline** (where flow is purely vertical) and $g(x, y) = 0$ is the **$y$-nullcline** (where flow is purely horizontal). Equilibrium points lie at the **intersections** of the $x$-nullclines and $y$-nullclines.
>
> *(Kohler & Johnson Sec. 6.2, pp. 400-405)*

Because autonomous systems satisfy uniqueness (Theorem 6.1), **two distinct trajectories of an autonomous system can never cross** in the phase plane (they may only approach the same equilibrium point as $t \to \pm\infty$).

> [!info] Stability definitions (Lyapunov stability vs. asymptotic stability)
> Let $\mathbf{y}_e$ be an equilibrium point of $\mathbf{y}' = \mathbf{f}(\mathbf{y})$.
> - **Stable (Lyapunov / neutrally stable):** For every tolerance $\varepsilon > 0$, there exists a $\delta > 0$ such that any trajectory starting within $\|\mathbf{y}(0) - \mathbf{y}_e\| < \delta$ stays within $\|\mathbf{y}(t) - \mathbf{y}_e\| < \varepsilon$ for all $t \ge 0$.
> - **Asymptotically stable:** $\mathbf{y}_e$ is stable AND there exists $\delta_0 > 0$ such that $\|\mathbf{y}(0) - \mathbf{y}_e\| < \delta_0 \Rightarrow \lim_{t \to \infty} \mathbf{y}(t) = \mathbf{y}_e$.
> - **Unstable:** $\mathbf{y}_e$ is not stable (trajectories starting arbitrarily close to $\mathbf{y}_e$ eventually leave some fixed neighborhood).
>
> *(Kohler & Johnson Sec. 6.4, pp. 425-429)*

### 5.2 Complete classification in the trace-determinant $(\tau, \Delta)$ plane

For a $2 \times 2$ homogeneous linear system $\mathbf{y}' = A\mathbf{y}$ with $\det(A) \ne 0$, the origin $\mathbf{y}_e = \mathbf{0}$ is the unique equilibrium point. Because the characteristic equation is $\lambda^2 - \tau\lambda + \Delta = 0$, the eigenvalues depend solely on the **trace** $\tau = \text{tr}(A) = \lambda_1 + \lambda_2$, the **determinant** $\Delta = \det(A) = \lambda_1\lambda_2$, and the **discriminant** $D_{\text{disc}} = \tau^2 - 4\Delta$:

$$\lambda_{1,2} = \frac{\tau \pm \sqrt{\tau^2 - 4\Delta}}{2}$$

Every nondegenerate $2 \times 2$ linear phase portrait maps to a region or boundary curve in the $(\tau, \Delta)$ plane *(Kohler & Johnson Sec. 6.4, Theorem 6.3, p. 430; Sec. 6.6, pp. 448-455)*:

| Condition in $(\tau, \Delta)$ plane | Eigenvalues $\lambda_1, \lambda_2$ | Equilibrium Type | Stability |
|---|---|---|---|
| $\Delta < 0$ | Real, opposite signs ($\lambda_2 < 0 < \lambda_1$) | **Saddle point** | Unstable |
| $\Delta > 0$, $\tau < 0$, $\tau^2 - 4\Delta > 0$ | Real, distinct, both negative | **Stable node (sink)** | Asymptotically stable |
| $\Delta > 0$, $\tau > 0$, $\tau^2 - 4\Delta > 0$ | Real, distinct, both positive | **Unstable node (source)** | Unstable |
| $\Delta > 0$, $\tau < 0$, $\tau^2 - 4\Delta < 0$ | Complex conjugate, $\alpha = \tau/2 < 0$ | **Stable spiral (focus)** | Asymptotically stable |
| $\Delta > 0$, $\tau > 0$, $\tau^2 - 4\Delta < 0$ | Complex conjugate, $\alpha = \tau/2 > 0$ | **Unstable spiral (focus)** | Unstable |
| $\Delta > 0$, $\tau = 0$ | Purely imaginary ($\pm i\sqrt{\Delta}$) | **Center** | Stable (neutrally, not asympt.) |
| $\Delta = \tau^2/4 > 0$, $\tau < 0$ | Repeated negative ($\lambda = \tau/2 < 0$) | **Star node** ($k=2$) or **Improper node** ($k=1$) | Asymptotically stable |
| $\Delta = \tau^2/4 > 0$, $\tau > 0$ | Repeated positive ($\lambda = \tau/2 > 0$) | **Star node** ($k=2$) or **Improper node** ($k=1$) | Unstable |
| $\Delta = 0$ | At least one zero eigenvalue | **Non-isolated line of equilibria** | Degenerate (stable if $\tau < 0$) |

> [!tip] Quick fact
> **Rapid stability test for any $2 \times 2$ matrix $A$:** The origin is **asymptotically stable** if and only if **both** $\tau = \text{tr}(A) < 0$ AND $\Delta = \det(A) > 0$. You do not need to compute the eigenvalues to test stability in 2D.

![[sys-05-trace-determinant-plane.webp|560]]
*Complete $(\tau, \Delta)$ classification diagram for 2D linear systems $\mathbf{y}' = A\mathbf{y}$. The parabola $\Delta = \tau^2/4$ separates real nodes from complex spirals, the vertical half-axis ($\tau = 0, \Delta > 0$) holds centers, and the lower half-plane ($\Delta < 0$) holds saddles.*

To determine the **rotation direction** (clockwise vs. counterclockwise) of a spiral or center without plotting the full solution, pick the test point $(1, 0)$ on the positive $y_1$-axis and evaluate $y_2' = a_{21}(1) + a_{22}(0) = a_{21}$:
- $a_{21} > 0$: upward crossing at $(1, 0)$, so trajectories rotate **counterclockwise**.
- $a_{21} < 0$: downward crossing at $(1, 0)$, so trajectories rotate **clockwise**.

Similarly, for a **stable node** ($\lambda_2 < \lambda_1 < 0$), the fast mode $e^{\lambda_2 t}$ dies out first, so almost all trajectories approach the origin **tangent to the slow eigenvector** $\mathbf{x}_1$ (associated with the eigenvalue closest to zero). For an **unstable node** ($0 < \lambda_1 < \lambda_2$), trajectories leave the origin tangent to the slow eigenvector $\mathbf{x}_1$ and bend parallel to the fast eigenvector $\mathbf{x}_2$ as $t \to \infty$ *(Kohler & Johnson Sec. 4.5, p. 251; Sec. 6.6, pp. 449-453)*.

![[sys-06-linear-phase-portraits.webp|560]]
*Computed phase portraits for the six primary $2 \times 2$ linear equilibrium types, with dashed invariant eigenvector rays plotted for the saddle, stable node, and defective improper node.*

## 6. Nonlinear autonomous systems: linearization, conservative systems, Lyapunov stability, and limit cycles

Most real mechanical, thermal, and biological systems are nonlinear: pendulum restoring torque involves $\sin\theta$, aerodynamic drag scales with $v^2$, and predator-prey encounter rates scale with $P_1 P_2$. Closed-form general solutions rarely exist. Instead, we combine **local linearization** near each equilibrium point with **global energy or trapping arguments** across the phase plane *(Kohler & Johnson Sec. 6.1, pp. 391-395)*.

### 6.1 Jacobian linearization and the Hartman-Grobman theorem

Consider a smooth two-dimensional autonomous nonlinear system $x' = f(x, y)$, $y' = g(x, y)$ with an equilibrium point $(x_e, y_e)$ where $f(x_e, y_e) = g(x_e, y_e) = 0$. Introduce local perturbation coordinates $z_1 = x - x_e$ and $z_2 = y - y_e$. Expanding $f$ and $g$ in first-order Taylor series about $(x_e, y_e)$ yields the **linearized system** $\mathbf{z}' = J(x_e, y_e)\mathbf{z}$, where $J$ is the **Jacobian matrix** *(Kohler & Johnson Sec. 6.5, pp. 434-435)*:

$$J(x, y) = \begin{bmatrix} \dfrac{\partial f}{\partial x} & \dfrac{\partial f}{\partial y} \\[8pt] \dfrac{\partial g}{\partial x} & \dfrac{\partial g}{\partial y} \end{bmatrix}$$

> [!info] Almost-Linear Stability (Theorem 6.4) and Hartman-Grobman Theorem
> Let $(x_e, y_e)$ be an isolated equilibrium of a smooth planar system $\mathbf{y}' = \mathbf{f}(\mathbf{y})$ with Jacobian $A = J(x_e, y_e)$ and eigenvalues $\lambda_1, \lambda_2$.
> 1. **Hyperbolic equilibrium ($\text{Re}(\lambda_1) \ne 0$ and $\text{Re}(\lambda_2) \ne 0$):** The nonlinear phase portrait near $(x_e, y_e)$ is qualitatively equivalent to the linearized system $\mathbf{z}' = A\mathbf{z}$ (**Hartman-Grobman theorem**). Specifically:
>    - If $\text{Re}(\lambda_1) < 0$ and $\text{Re}(\lambda_2) < 0$, then $(x_e, y_e)$ is **asymptotically stable** (nonlinear sink).
>    - If at least one eigenvalue has $\text{Re}(\lambda_i) > 0$, then $(x_e, y_e)$ is **unstable** (nonlinear saddle or source).
> 2. **Non-hyperbolic / borderline cases ($\text{Re}(\lambda) = 0$):** If $A$ has **purely imaginary eigenvalues** (linear center) or a **zero eigenvalue**, higher-order nonlinear terms can tip the equilibrium into a stable spiral, an unstable spiral, or a true center. **Linearization is inconclusive** on centers and zero-eigenvalue boundaries.
>
> *(Kohler & Johnson Sec. 6.5, Theorem 6.4, pp. 438-441; Hartman-Grobman terminology from standard dynamical systems theory)*

> [!tip] Quick fact
> Linearization gives a **definite** stability verdict for saddles, nodes, and spirals (hyperbolic equilibria). It is **inconclusive** for centers ($\tau = 0, \Delta > 0$) and repeated-eigenvalue star/improper nodes (where a linear star node can perturb into a node or spiral, though its stability sign still holds if $\text{Re}(\lambda) \ne 0$).

> [!example] Worked Example 9. Jacobian Linearization of a Competing-Species System
> *(Kohler & Johnson Sec. 6.5, Examples 1 and 2, pp. 435-436, 439)*
>
> Find all equilibrium points of the competing-species model and determine the local type and stability of each equilibrium via Jacobian linearization:
>
> $$x' = \frac{1}{2}\left(1 - \frac{1}{2}x - \frac{1}{2}y\right)x, \qquad y' = \frac{1}{4}\left(1 - \frac{1}{3}x - \frac{2}{3}y\right)y$$
>
> **Basis:** Smooth polynomial autonomous system on $x \ge 0, y \ge 0$; Theorem 6.4 applies wherever $\text{Re}(\lambda_i) \ne 0$.
>
> **Step 1: Find all equilibria from $f(x, y) = 0$ and $g(x, y) = 0$.**
> - $x = 0, y = 0 \Rightarrow (0, 0)$.
> - $x = 0, 1 - \frac{2}{3}y = 0 \Rightarrow (0, \frac{3}{2})$.
> - $y = 0, 1 - \frac{1}{2}x = 0 \Rightarrow (2, 0)$.
> - Both parentheses zero: $x + y = 2$ and $x + 2y = 3 \Rightarrow y = 1, x = 1 \Rightarrow (1, 1)$.
>
> **Step 2: Compute the general Jacobian matrix $J(x, y)$.**
> Rewrite $f = \frac{1}{2}x - \frac{1}{4}x^2 - \frac{1}{4}xy$ and $g = \frac{1}{4}y - \frac{1}{12}xy - \frac{1}{6}y^2$:
>
> $$J(x, y) = \begin{bmatrix} \frac{1}{2} - \frac{1}{2}x - \frac{1}{4}y & -\frac{1}{4}x \\ -\frac{1}{12}y & \frac{1}{4} - \frac{1}{12}x - \frac{1}{3}y \end{bmatrix}$$
>
> **Step 3: Evaluate $J$ and its eigenvalues at each equilibrium.**
> - At $(0, 0)$: $J(0,0) = \begin{bmatrix} 1/2 & 0 \\ 0 & 1/4 \end{bmatrix} \Rightarrow \lambda = \frac{1}{2}, \frac{1}{4}$ (both positive: **unstable node**).
> - At $(0, \frac{3}{2})$: $J(0,\frac{3}{2}) = \begin{bmatrix} 1/8 & 0 \\ -1/8 & -1/4 \end{bmatrix} \Rightarrow \lambda = \frac{1}{8}, -\frac{1}{4}$ (opposite signs: **unstable saddle**).
> - At $(2, 0)$: $J(2,0) = \begin{bmatrix} -1/2 & -1/2 \\ 0 & 1/12 \end{bmatrix} \Rightarrow \lambda = -\frac{1}{2}, \frac{1}{12}$ (opposite signs: **unstable saddle**).
> - At $(1, 1)$: $J(1,1) = \begin{bmatrix} -1/4 & -1/4 \\ -1/12 & -1/6 \end{bmatrix}$. Here $\tau = -\frac{5}{12} < 0$ and $\Delta = \frac{1}{24} - \frac{1}{48} = \frac{1}{48} > 0$, with $\tau^2 - 4\Delta = \frac{25}{144} - \frac{12}{144} = \frac{13}{144} > 0$:
>
> $$\lambda_{1,2} = \frac{-5 \pm \sqrt{13}}{24} \approx -0.0581,\ -0.3586$$
>
> Both eigenvalues are real and negative: **asymptotically stable node** (coexistence).
>
> > [!success] Answer
> > - $(0, 0)$: unstable node ($\lambda = \frac{1}{2}, \frac{1}{4}$)
> > - $(0, \frac{3}{2})$: unstable saddle ($\lambda = \frac{1}{8}, -\frac{1}{4}$)
> > - $(2, 0)$: unstable saddle ($\lambda = -\frac{1}{2}, \frac{1}{12}$)
> > - $(1, 1)$: asymptotically stable node ($\lambda = \frac{-5 \pm \sqrt{13}}{24}$; both species coexist stably)

### 6.2 Conservative and Hamiltonian systems

When a physical system has no friction or damping, total mechanical energy stays constant along every trajectory. Formally, a planar autonomous system $x' = f(x, y)$, $y' = g(x, y)$ is a **Hamiltonian system** if there exists a smooth scalar function $H(x, y)$ (the **Hamiltonian**, typically total energy) such that *(Kohler & Johnson Sec. 6.3, pp. 417-419)*:

$$x' = \frac{\partial H}{\partial y}, \qquad y' = -\frac{\partial H}{\partial x}$$

Differentiating $H(x(t), y(t))$ along any trajectory via the chain rule gives:

$$\frac{dH}{dt} = \frac{\partial H}{\partial x}x' + \frac{\partial H}{\partial y}y' = \frac{\partial H}{\partial x}\frac{\partial H}{\partial y} + \frac{\partial H}{\partial y}\left(-\frac{\partial H}{\partial x}\right) = 0$$

Thus **trajectories lie directly on the level curves $H(x, y) = C$**. By Theorem 6.2, a smooth system on a simply connected domain is Hamiltonian if and only if its divergence vanishes: $\frac{\partial f}{\partial x} + \frac{\partial g}{\partial y} = 0$ *(Kohler & Johnson Sec. 6.3, p. 419)*. In particular, every undamped mechanical oscillator $x'' + v(x) = 0$ (written as $x' = y$, $y' = -v(x)$) is Hamiltonian with $H(x, y) = \frac{1}{2}y^2 + \int v(x)\,dx$. Because $H$ is conserved, a Hamiltonian system **cannot have asymptotically stable equilibria or limit cycles**; its nondegenerate equilibria are strictly **centers** (local extrema of $H$) and **saddles** (saddle points of $H$). Curves connecting saddles that divide closed oscillations from unbounded motion are called **separatrices**.

### 6.3 Lyapunov's direct method, limit cycles, and the Poincare-Bendixson theorem

*(Standard dynamical systems theory; outside Kohler & Johnson)*

When linearization is inconclusive (such as a borderline linear center with $\text{Re}(\lambda) = 0$) or when global stability is required away from $\mathbf{y}_e$, **Lyapunov's Direct Method** generalizes energy conservation to dissipative systems without solving the ODE.

> [!info] Lyapunov's Direct Method (Second Method of Lyapunov)
> Let $\mathbf{y}_e = \mathbf{0}$ be an equilibrium of $\mathbf{y}' = \mathbf{f}(\mathbf{y})$, and let $V(\mathbf{y})$ be a smooth scalar function on a neighborhood $U$ of $\mathbf{0}$ that is **positive definite**: $V(\mathbf{0}) = 0$ and $V(\mathbf{y}) > 0$ for all $\mathbf{y} \in U \setminus \{\mathbf{0}\}$. Compute its orbital derivative along trajectories:
>
> $$\dot{V}(\mathbf{y}) = \nabla V(\mathbf{y}) \cdot \mathbf{f}(\mathbf{y}) = \frac{\partial V}{\partial y_1}f_1 + \dots + \frac{\partial V}{\partial y_n}f_n$$
>
> - If $\dot{V}(\mathbf{y}) \le 0$ on $U$ (negative semidefinite), then $\mathbf{0}$ is **Lyapunov stable** (and $V$ is a weak Lyapunov function).
> - If $\dot{V}(\mathbf{y}) < 0$ for all $\mathbf{y} \in U \setminus \{\mathbf{0}\}$ (negative definite), then $\mathbf{0}$ is **asymptotically stable** (and $V$ is a strict Lyapunov function).
>
> *(Standard engineering control and ODE stability theory)*

Unlike linear systems (whose only periodic orbits are nested families of centers), nonlinear autonomous systems can possess an isolated closed trajectory called a **limit cycle** (for example, self-sustained oscillations in van der Pol oscillators, fluttering airfoils, or heartbeats). A limit cycle is **stable** if nearby trajectories both inside and outside spiral toward it as $t \to \infty$.

> [!info] Poincare-Bendixson Theorem (Planar Limit Cycles)
> Suppose $R$ is a closed, bounded, positively invariant **trapping region** in the plane $\mathbb{R}^2$ (meaning the vector field $\mathbf{f}$ points strictly inward across every boundary of $R$) that contains **no equilibrium points**. Then $R$ must contain at least one **closed periodic orbit (limit cycle)**.
>
> *(Standard planar dynamical systems theory)*

![[sys-07-nonlinear-pendulum-and-limit-cycle.webp|560]]
*(a) Conservative nonlinear pendulum phase portrait ($x' = y, y' = -\sin x$) showing centers at $(0, 0)$, saddles at $(\pm\pi, 0)$, closed librations ($H < 1$), the separatrix ($H = 1$), and continuous rotations ($H > 1$). (b) Polar nonlinear system $r' = r(1 - r^2), \theta' = 1$ demonstrating an unstable origin, a stable limit cycle at $r = 1$, and a Poincare-Bendixson trapping annulus ($0.5 \le r \le 1.5$).*

> [!example] Worked Example 10. Conservative Pendulum Hamiltonian and Lyapunov Stability on a Borderline Center
> *(Part (a): Kohler & Johnson Sec. 6.3, Example 1, p. 415; Part (b): Standard Lyapunov example)*
>
> **(a)** For the undamped nonlinear pendulum $x' = y$, $y' = -\sin x$ (with $g/\ell = 1$), verify that it is Hamiltonian, find the energy function $H(x, y)$, and determine the minimum initial angular speed $y(0) = \omega_0$ at $x(0) = 0$ required to swing over the top.
>
> **(b)** Determine the stability of the origin $(0, 0)$ for $x' = -y - x^3$, $y' = x - y^3$.
>
> **Basis:** Part (a) uses Theorem 6.2 and level curves of $H$; Part (b) tests Jacobian linearization first, then applies Lyapunov's direct method.
>
> **Part (a) Step 1: Check the Hamiltonian divergence condition and integrate.**
> Here $f(x, y) = y$ and $g(x, y) = -\sin x$, so $\frac{\partial f}{\partial x} + \frac{\partial g}{\partial y} = 0 + 0 = 0$ (Hamiltonian). Integrating $\frac{\partial H}{\partial y} = y$ and $-\frac{\partial H}{\partial x} = -\sin x$ gives:
>
> $$H(x, y) = \frac{1}{2}y^2 - \cos x$$
>
> **Part (a) Step 2: Evaluate $H$ at the upright saddle $(\pi, 0)$ to find the separatrix threshold.**
>
> $$H(\pi, 0) = \frac{1}{2}(0)^2 - \cos(\pi) = 1$$
>
> Starting from $(0, \omega_0)$, the energy is $H(0, \omega_0) = \frac{1}{2}\omega_0^2 - 1$. To cross the separatrix ($H > 1$):
>
> $$\frac{1}{2}\omega_0^2 - 1 > 1 \quad \Rightarrow \quad \omega_0^2 > 4 \quad \Rightarrow \quad |\omega_0| > 2\ \text{rad/s}$$
>
> **Part (b) Step 1: Linearize at $(0, 0)$.**
>
> $$J(x, y) = \begin{bmatrix} -3x^2 & -1 \\ 1 & -3y^2 \end{bmatrix} \quad \Rightarrow \quad J(0, 0) = \begin{bmatrix} 0 & -1 \\ 1 & 0 \end{bmatrix}$$
>
> The eigenvalues are $\lambda = \pm i$ (purely imaginary: linear center). Linearization is **inconclusive**.
>
> **Part (b) Step 2: Test the quadratic Lyapunov candidate $V(x, y) = \frac{1}{2}(x^2 + y^2)$.**
> $V(0, 0) = 0$ and $V(x, y) > 0$ for all $(x, y) \ne (0, 0)$ (positive definite). Differentiating along trajectories:
>
> $$\dot{V} = x x' + y y' = x(-y - x^3) + y(x - y^3) = -(x^4 + y^4)$$
>
> Because $\dot{V}(x, y) = -(x^4 + y^4) < 0$ for every $(x, y) \ne (0, 0)$, $\dot{V}$ is strictly negative definite.
>
> > [!success] Answer
> > **(a)** $H(x, y) = \frac{1}{2}y^2 - \cos x$; the pendulum swings over the top whenever $|\omega_0| > 2\ \text{rad/s}$ (for $g/\ell = 1$).
> >
> > **(b)** Linearization is inconclusive ($\lambda = \pm i$), but $V = \frac{1}{2}(x^2 + y^2)$ has $\dot{V} = -(x^4 + y^4) < 0$; therefore $(0, 0)$ is **globally asymptotically stable**.

## 7. Engineering applications of coupled ODE systems

Coupled ODEs connect directly to three core mechanical engineering domains: multi-degree-of-freedom vibrations, electrical networks, and coupled flow/population balances.

### 7.1 Coupled spring-mass systems and normal modes

*(Standard mechanical vibrations modeling; bridges [[Applications of Higher-Order ODEs]] and [[Vibrations]])*

Consider two masses $m_1, m_2$ sliding on a frictionless surface, anchored to fixed walls by outer springs $k_1, k_3$ and linked by a coupling spring $k_2$. Let $x_1(t)$ and $x_2(t)$ measure horizontal displacements to the right of static equilibrium. Applying Newton's second law to each mass yields two coupled second-order ODEs:

$$m_1 x_1'' = -k_1 x_1 + k_2(x_2 - x_1) = -(k_1 + k_2)x_1 + k_2 x_2$$

$$m_2 x_2'' = -k_3 x_2 - k_2(x_2 - x_1) = k_2 x_1 - (k_2 + k_3)x_2$$

In matrix form, $M\mathbf{x}'' + K\mathbf{x} = \mathbf{0}$, or $\mathbf{x}'' = -M^{-1}K\mathbf{x}$. Seeking synchronous harmonic **normal modes** $\mathbf{x}(t) = \mathbf{v}\cos(\omega t - \phi)$ gives $\mathbf{x}'' = -\omega^2 \mathbf{x}$, which reduces the coupled second-order system directly to an eigenvalue problem of half the size (without converting to a $4 \times 4$ first-order system):

$$(M^{-1}K)\mathbf{v} = \omega^2 \mathbf{v} \quad \iff \quad \det(K - \omega^2 M) = 0$$

Each eigenvalue $\mu_j = \omega_j^2 > 0$ yields a **natural circular frequency** $\omega_j = \sqrt{\mu_j}\text{ rad/s}$, and its eigenvector $\mathbf{v}_j$ defines the **mode shape** (the fixed amplitude ratio $x_1/x_2$ during pure modal oscillation).

> [!example] Worked Example 11. Normal Modes of a 2-DOF Coupled Spring-Mass System
> *(Standard engineering vibration problem)*
>
> Two equal blocks of mass $m_1 = m_2 = 1\text{ kg}$ are connected to fixed walls by springs $k_1 = k_3 = 2\text{ N/m}$ and to each other by a middle spring $k_2 = 3\text{ N/m}$. Find the two natural frequencies $\omega_1, \omega_2$ and mode shapes, and write the general free-vibration response.
>
> **Basis:** Frictionless horizontal surface; linear springs; no external forcing.
>
> **Step 1: Assemble the mass matrix $M$ and stiffness matrix $K$.**
>
> $$M = \begin{bmatrix} 1 & 0 \\ 0 & 1 \end{bmatrix}\ \text{kg}, \qquad K = \begin{bmatrix} k_1 + k_2 & -k_2 \\ -k_2 & k_2 + k_3 \end{bmatrix} = \begin{bmatrix} 5 & -3 \\ -3 & 5 \end{bmatrix}\ \text{N/m}$$
>
> **Step 2: Solve $\det(K - \mu M) = 0$ where $\mu = \omega^2$.**
>
> $$(5 - \mu)^2 - (-3)^2 = \mu^2 - 10\mu + 16 = (\mu - 2)(\mu - 8) = 0$$
>
> $$\mu_1 = 2\ \text{s}^{-2} \Rightarrow \omega_1 = \sqrt{2} \approx 1.414\ \text{rad/s}$$
>
> $$\mu_2 = 8\ \text{s}^{-2} \Rightarrow \omega_2 = 2\sqrt{2} \approx 2.828\ \text{rad/s}$$
>
> **Step 3: Find the mode shape eigenvectors from $(K - \mu_j M)\mathbf{v}_j = \mathbf{0}$.**
> For $\mu_1 = 2$: $\begin{bmatrix} 3 & -3 \\ -3 & 3 \end{bmatrix}\mathbf{v}_1 = \mathbf{0} \Rightarrow \mathbf{v}_1 = \begin{bmatrix} 1 \\ 1 \end{bmatrix}$ (**in-phase mode**: both blocks move together, so the middle spring $k_2$ never stretches and $\omega_1 = \sqrt{k_1/m} = \sqrt{2}$).
>
> For $\mu_2 = 8$: $\begin{bmatrix} -3 & -3 \\ -3 & -3 \end{bmatrix}\mathbf{v}_2 = \mathbf{0} \Rightarrow \mathbf{v}_2 = \begin{bmatrix} 1 \\ -1 \end{bmatrix}$ (**out-of-phase mode**: blocks move oppositely, strongly compressing and stretching $k_2$).
>
> > [!success] Answer
> > Natural frequencies: $\omega_1 = \sqrt{2}\ \text{rad/s}$ (in-phase mode $\mathbf{v}_1 = [1, 1]^T$) and $\omega_2 = 2\sqrt{2}\ \text{rad/s}$ (out-of-phase mode $\mathbf{v}_2 = [1, -1]^T$).
> >
> > General solution: $\mathbf{x}(t) = (A_1\cos\sqrt{2}t + B_1\sin\sqrt{2}t)\begin{bmatrix} 1 \\ 1 \end{bmatrix} + (A_2\cos 2\sqrt{2}t + B_2\sin 2\sqrt{2}t)\begin{bmatrix} 1 \\ -1 \end{bmatrix}\ \text{m}$

### 7.2 Multi-loop electrical networks

*(Standard engineering circuit modeling; extends [[Applications of Higher-Order ODEs]] Sec. 4)*

In a two-loop RL electrical network with source voltage $E(t)$, resistances $R_1, R_2$, and inductances $L_1, L_2$ (for example, $E(t)$ driving $R_1$ and $L_1$ in Loop 1, sharing $R_2$ with Loop 2 which contains $L_2$), Kirchhoff's Voltage Law (KVL) around each mesh produces a first-order linear system directly in the inductor currents $i_1(t), i_2(t)$:

$$L_1 \frac{di_1}{dt} + (R_1 + R_2)i_1 - R_2 i_2 = E(t), \qquad L_2 \frac{di_2}{dt} - R_2 i_1 + R_2 i_2 = 0$$

Dividing row 1 by $L_1$ and row 2 by $L_2$ puts the network immediately into standard state-space form $\mathbf{i}' = A\mathbf{i} + \mathbf{g}(t)$:

$$\begin{bmatrix} i_1' \\ i_2' \end{bmatrix} = \begin{bmatrix} -\dfrac{R_1 + R_2}{L_1} & \dfrac{R_2}{L_1} \\[8pt] \dfrac{R_2}{L_2} & -\dfrac{R_2}{L_2} \end{bmatrix}\begin{bmatrix} i_1 \\ i_2 \end{bmatrix} + \begin{bmatrix} \dfrac{E(t)}{L_1} \\ 0 \end{bmatrix}$$

Notice that $\tau = -\frac{R_1 + R_2}{L_1} - \frac{R_2}{L_2} < 0$ and $\Delta = \frac{R_1 R_2}{L_1 L_2} > 0$ for all positive $R_1, R_2, L_1, L_2$. By Section 5.2, the homogeneous circuit response is therefore always **asymptotically stable** (passive dissipation).

### 7.3 Interconnected mixing tanks and ecological models

Interconnected tanks (Worked Example 1) yield linear systems $\mathbf{Q}' = P(t)\mathbf{Q} + \mathbf{g}(t)$, which reduce to constant-coefficient systems $\mathbf{Q}' = A\mathbf{Q} + \mathbf{g}$ whenever every tank maintains constant liquid volume ($\sum Q_{\text{in}} = \sum Q_{\text{out}}$).

Ecological interactions are inherently nonlinear because encounter rates scale with the product of two populations. The **classical Lotka-Volterra predator-prey model** ($P_1' = (-a + bP_2)P_1$, $P_2' = (c - dP_1)P_2$) is a conservative system with a non-hyperbolic center at $(c/d, a/b)$ that produces neutral periodic oscillations. Adding realistic **resource limits (logistic self-limitation)** $\alpha_1, \alpha_2$ and predator harvesting $\mu$ turns the coexistence equilibrium into a hyperbolic stable spiral or node, or wipes out the predator completely once a critical threshold is crossed *(Kohler & Johnson Sec. 6.7, pp. 459-461)*.

![[sys-08-coupled-engineering-systems.webp|560]]
*(a) In-phase ($\omega_1 = \sqrt{2}\text{ rad/s}$) and out-of-phase ($\omega_2 = 2\sqrt{2}\text{ rad/s}$) normal modes of the 2-DOF spring-mass assembly in Worked Example 11. (b) Phase-plane trajectories of the resource-limited predator-prey model in Worked Example 12 showing stable coexistence at $\alpha_2 = 0$ versus predator extinction at $\alpha_2 = 1$.*

> [!example] Worked Example 12. Predator-Prey Coexistence Threshold and Stability Transitions
> *(Kohler & Johnson Sec. 6.7, pp. 459-461)*
>
> A harvested predator population $P_1(t)$ and resource-limited prey population $P_2(t)$ obey:
>
> $$\frac{dP_1}{dt} = (-2 - P_1 + P_2)P_1, \qquad \frac{dP_2}{dt} = (1 - P_1 - \alpha_2 P_2)P_2$$
>
> where $\alpha_2 \ge 0$ measures prey resource limitation. Find the coexistence equilibrium $(P_{1e}, P_{2e})$, determine the critical value of $\alpha_2$ below which coexistence is possible, and classify the stable outcome for $\alpha_2 = 0$, $\alpha_2 = \frac{9}{20}$, and $\alpha_2 = 1$.
>
> **Basis:** First quadrant ($P_1 \ge 0, P_2 \ge 0$); coexistence requires $P_{1e} > 0$ and $P_{2e} > 0$.
>
> **Step 1: Solve for the positive coexistence equilibrium.**
> Setting $-2 - P_{1e} + P_{2e} = 0$ and $1 - P_{1e} - \alpha_2 P_{2e} = 0$ gives $P_{2e} = 2 + P_{1e}$, and substituting into the second equation yields:
>
> $$1 - P_{1e} - \alpha_2(2 + P_{1e}) = 0 \quad \Rightarrow \quad P_{1e} = \frac{1 - 2\alpha_2}{1 + \alpha_2}, \qquad P_{2e} = \frac{3}{1 + \alpha_2}$$
>
> For $P_{1e} > 0$, we require $1 - 2\alpha_2 > 0$, so the coexistence threshold is $\alpha_2 < \frac{1}{2}$.
>
> **Step 2: Classify the three parameter regimes via the Jacobian.**
>
> $$J(P_1, P_2) = \begin{bmatrix} -2 - 2P_1 + P_2 & P_1 \\ -P_2 & 1 - P_1 - 2\alpha_2 P_2 \end{bmatrix}$$
>
> - **Case $\alpha_2 = 0$ (unlimited prey food):** Coexistence at $(1, 3)$. $J(1, 3) = \begin{bmatrix} -1 & 1 \\ -3 & 0 \end{bmatrix}$, $\tau = -1, \Delta = 3 \Rightarrow \lambda = -\frac{1}{2} \pm i\frac{\sqrt{11}}{2} \approx -0.5 \pm 1.658i$ (**asymptotically stable spiral**).
> - **Case $\alpha_2 = \frac{9}{20} = 0.45$ (moderate prey limit):** Coexistence at $(\frac{2}{29}, \frac{60}{29})$. Eigenvalues are $\lambda \approx -0.708, -0.292$ (**asymptotically stable node**).
> - **Case $\alpha_2 = 1 > \frac{1}{2}$ (severe prey limit):** No positive coexistence point exists ($P_{1e} < 0$). The prey-only equilibrium is $(0, 1)$, where $J(0, 1) = \begin{bmatrix} -1 & 0 \\ -1 & -1 \end{bmatrix}$ has $\lambda = -1, -1$ (**asymptotically stable node**: predators go extinct while prey stabilizes at $1$).
>
> > [!success] Answer
> > Coexistence equilibrium: $P_{1e} = \frac{1 - 2\alpha_2}{1 + \alpha_2}$, $P_{2e} = \frac{3}{1 + \alpha_2}$ (valid for $\alpha_2 < \frac{1}{2}$). At $\alpha_2 = 0$ trajectories spiral stably to $(1, 3)$; at $\alpha_2 = \frac{9}{20}$ they approach $(\frac{2}{29}, \frac{60}{29})$ monotonically as a stable node; at $\alpha_2 = 1$ predators die out and trajectories converge to $(0, 1)$.

## 8. Self-checks

> [!question]- 1. Rewrite the fourth-order scalar ODE $y^{(4)} + 3y'' - 2ty' + 7y = \cos t$ as a first-order linear system $\mathbf{y}' = P(t)\mathbf{y} + \mathbf{g}(t)$. What is the bottom row of $P(t)$?
> > [!success]- Answer
> > Define $y_1 = y, y_2 = y', y_3 = y'', y_4 = y'''$. Solving for $y_4' = y^{(4)} = -7y_1 + 2ty_2 - 3y_3 + 0\cdot y_4 + \cos t$ gives bottom row $[-7,\ 2t,\ -3,\ 0]$ and forcing vector $\mathbf{g}(t) = [0, 0, 0, \cos t]^T$.

> [!question]- 2. A student solves the $2 \times 2$ homogeneous system $x' = x + 2y$, $y' = 4x + 3y$ by elimination, obtaining $x(t) = c_1 e^{5t} + c_2 e^{-t}$ and $y(t) = c_3 e^{5t} + c_4 e^{-t}$. What error did the student make, and what are $c_3, c_4$ in terms of $c_1, c_2$?
> > [!success]- Answer
> > The operator determinant $(D - 1)(D - 3) - 8 = D^2 - 4D - 5$ has degree 2, so only 2 constants are independent. Substituting $x$ into $y = \frac{1}{2}(x' - x) = \frac{1}{2}(4c_1 e^{5t} - 2c_2 e^{-t}) = 2c_1 e^{5t} - c_2 e^{-t}$ yields $c_3 = 2c_1$ and $c_4 = -c_2$.

> [!question]- 3. Without computing the eigenvalues explicitly, classify the equilibrium $(0, 0)$ and stability of $\mathbf{y}' = \begin{bmatrix} -3 & 4 \\ -2 & 1 \end{bmatrix}\mathbf{y}$, and state whether trajectories rotate clockwise or counterclockwise.
> > [!success]- Answer
> > $\tau = -3 + 1 = -2 < 0$, $\Delta = (-3)(1) - (4)(-2) = 5 > 0$, and $\tau^2 - 4\Delta = 4 - 20 = -16 < 0$. Thus $(0, 0)$ is an **asymptotically stable spiral**. At $(1, 0)$, $y_2' = a_{21} = -2 < 0$, so trajectories rotate **clockwise**.

> [!question]- 4. True or False: Every $2 \times 2$ matrix with a repeated eigenvalue $\lambda = \alpha$ requires a $t e^{\alpha t}$ term in its general solution.
> > [!success]- Answer
> > **False.** Only **defective** matrices (geometric multiplicity $k = 1 < m = 2$) require $t e^{\alpha t}$. A scalar multiple of the identity, $A = \alpha I$, has repeated eigenvalue $\alpha$ with $k = 2$ independent eigenvectors and solution $\mathbf{y}(t) = e^{\alpha t}\mathbf{c}$ (a star node, no $t$ factor).

> [!question]- 5. For $A = \begin{bmatrix} 2 & 1 \\ 0 & 2 \end{bmatrix}$, compute $e^{At}$ in two lines using nilpotent splitting $A = 2I + N$.
> > [!success]- Answer
> > Here $N = A - 2I = \begin{bmatrix} 0 & 1 \\ 0 & 0 \end{bmatrix}$ satisfies $N^2 = 0$, so $e^{At} = e^{2t}(I + tN) = \begin{bmatrix} e^{2t} & t e^{2t} \\ 0 & e^{2t} \end{bmatrix}$.

> [!question]- 6. If the Jacobian of a nonlinear planar system at an equilibrium $(x_e, y_e)$ has $\tau = 0$ and $\Delta = 9$, does the nonlinear system necessarily have a center at $(x_e, y_e)$?
> > [!success]- Answer
> > **No.** $\tau = 0, \Delta = 9$ gives purely imaginary eigenvalues $\lambda = \pm 3i$ (a non-hyperbolic linear center). Higher-order nonlinear terms can convert it into a stable spiral, an unstable spiral, or a true center; you need a Lyapunov function or conserved Hamiltonian $H(x, y)$ to decide.

> [!question]- 7. A $2 \times 2$ linear system has Wronskian $W(0) = 5$ and constant coefficient matrix $A = \begin{bmatrix} 1 & 7 \\ -2 & -4 \end{bmatrix}$. Find $W(t)$ for all $t$ without solving the ODE.
> > [!success]- Answer
> > By Abel's identity, $\text{tr}(A) = 1 + (-4) = -3$, so $W(t) = W(0)e^{\text{tr}(A)\,t} = 5e^{-3t}$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Solve a $2 \times 2$ Homogeneous System ($\mathbf{y}' = A\mathbf{y}$)
- **Spot it:** Two coupled first-order linear ODEs with constant coefficients and zero forcing.
- **3-Minute Steps:**
  1. Read off $\tau = a_{11} + a_{22}$ and $\Delta = a_{11}a_{22} - a_{12}a_{21}$; solve $\lambda^2 - \tau\lambda + \Delta = 0$.
  2. For each real $\lambda$, plug into the first row $(a_{11} - \lambda)x_1 + a_{12}x_2 = 0$ to read off an eigenvector $[a_{12},\ -(a_{11}-\lambda)]^T$ (simplify integers).
  3. If $\lambda = \alpha \pm i\beta$, find one complex eigenvector $\mathbf{a} + i\mathbf{b}$ for $\alpha + i\beta$ and take $\text{Re}$ and $\text{Im}$ of $e^{\alpha t}(\cos\beta t + i\sin\beta t)(\mathbf{a} + i\mathbf{b})$.
  4. If $\lambda = \alpha$ repeats and $A \ne \alpha I$, solve $(A - \alpha I)\mathbf{v}_2 = \mathbf{v}_1$ (set one entry of $\mathbf{v}_2$ to $0$) and write $\mathbf{y}_2 = (t\mathbf{v}_1 + \mathbf{v}_2)e^{\alpha t}$.
- **Traps & conventions:** Never double-count constants in elimination; never drop the $\mathbf{v}_2 e^{\alpha t}$ term in a defective repeated case.
- **Sanity check:** Verify $\lambda_1 + \lambda_2 = \tau$, $\lambda_1\lambda_2 = \Delta$, and substitute $t = 0$ back into the initial condition.

### Pattern 2: Classify 2D Linear Stability and Equilibrium Type
- **Spot it:** "Classify the critical point / stability / phase portrait of $\mathbf{y}' = A\mathbf{y}$" or "find the range of parameter $k$ for stability."
- **3-Minute Steps:**
  1. Compute $\tau = \text{tr}(A)$, $\Delta = \det(A)$, and $\tau^2 - 4\Delta$.
  2. Check $\Delta < 0 \Rightarrow$ **saddle (unstable)** immediately.
  3. If $\Delta > 0$, sign of $\tau$ sets stability ($\tau < 0$ asympt. stable, $\tau = 0$ center, $\tau > 0$ unstable), and sign of $\tau^2 - 4\Delta$ splits **nodes** ($>0$) from **spirals** ($<0$).
  4. For rotation direction of spirals/centers, test the sign of $a_{21}$ ($>0$ CCW, $<0$ CW).
- **Traps & conventions:** Do not confuse "stable" (includes centers) with "asymptotically stable" (requires strictly $\tau < 0$ and $\Delta > 0$).
- **Sanity check:** For passive RLC/RL circuits and damped mechanical systems with positive $R, L, C, m, c, k$, eigenvalues must always satisfy $\text{Re}(\lambda) \le 0$.

### Pattern 3: Nonhomogeneous IVP with Known Initial Conditions ($\mathbf{y}(0) = \mathbf{y}_0$)
- **Spot it:** $\mathbf{y}' = A\mathbf{y} + \mathbf{g}(t)$ with $\mathbf{y}(0)$ given, especially if $\mathbf{g}(t)$ has polynomials, exponentials, steps, or impulses.
- **3-Minute Steps:**
  1. Transform directly: $(sI - A)\mathbf{Y}(s) = \mathbf{y}_0 + \mathbf{G}(s)$.
  2. Invert the $2 \times 2$ matrix $(sI - A)^{-1} = \frac{1}{\det(sI - A)}\text{adj}(sI - A)$.
  3. Multiply by $\mathbf{y}_0 + \mathbf{G}(s)$, apply partial fractions, and invert term by term.
- **Traps & conventions:** Remember the sign on the off-diagonals of $sI - A$ (they are $-a_{12}$ and $-a_{21}$).
- **Sanity check:** Evaluate your final $\mathbf{y}(t)$ at $t = 0$; it must reproduce $\mathbf{y}_0$ exactly.

### Pattern 4: Nonlinear Equilibrium and Local Stability Analysis
- **Spot it:** Nonlinear autonomous system $x' = f(x, y), y' = g(x, y)$ asking for critical points and stability.
- **3-Minute Steps:**
  1. Factor $f(x, y) = 0$ and $g(x, y) = 0$ to list **all** equilibrium intersections $(x_e, y_e)$.
  2. Compute $J(x, y)$ symbolically once, then plug in each $(x_e, y_e)$ one at a time.
  3. Apply the $(\tau, \Delta)$ test to each $J(x_e, y_e)$.
  4. Flag any point with $\tau = 0, \Delta > 0$ or $\Delta = 0$ as **inconclusive under linearization**; test a Lyapunov function $V = ax^2 + by^2$ or Hamiltonian $H$ if asked to settle it.
- **Traps & conventions:** Never evaluate $J(x, y)$ before differentiating; never drop boundary equilibria ($x = 0$ or $y = 0$) in population models.
- **Sanity check:** Check the signs of $f$ and $g$ near each equilibrium to confirm arrows agree with stable/unstable labels.

### Pattern 5: 2-DOF Undamped Spring-Mass Normal Modes
- **Spot it:** Two masses and two or three springs asking for natural frequencies $\omega_1, \omega_2$ and mode shapes.
- **3-Minute Steps:**
  1. Build $M = \text{diag}(m_1, m_2)$ and symmetric $K = \begin{bmatrix} k_1 + k_2 & -k_2 \\ -k_2 & k_2 + k_3 \end{bmatrix}$.
  2. Solve the quadratic $\det(K - \mu M) = 0$ for $\mu_1, \mu_2$, then take $\omega_j = \sqrt{\mu_j}$.
  3. Plug each $\mu_j$ into row 1 of $(K - \mu_j M)\mathbf{v}_j = \mathbf{0}$ for the mode shape ratio $v_{1}/v_{2}$.
- **Traps & conventions:** The off-diagonal entries of $K$ are **negative** ($-k_2$), while the diagonal entries are **sums** of all springs attached to that mass.
- **Sanity check:** Both $\mu_1, \mu_2$ must be real and positive; for symmetric systems ($m_1 = m_2, k_1 = k_3$), the lower mode is always in-phase $[1, 1]^T$ and the higher mode out-of-phase $[1, -1]^T$.

## Appendix A. Formula sheet

### Matrix formulation, Wronskian, and elimination
| Relation | Formula / Definition | Notes |
|---|---|---|
| Normal linear system | $\mathbf{y}'(t) = P(t)\mathbf{y}(t) + \mathbf{g}(t)$ | $\mathbf{y}, \mathbf{g} \in \mathbb{R}^n$, $P \in \mathbb{R}^{n \times n}$ |
| Companion reduction | $y_1 = y,\ y_2 = y',\ \dots,\ y_n = y^{(n-1)}$ | $y_n' = -a_0 y_1 - \dots - a_{n-1} y_n + f(t)$ |
| Matrix Wronskian | $W(t) = \det\Phi(t) = \det[\mathbf{y}_1, \dots, \mathbf{y}_n]$ | $W(t_0) \ne 0 \iff$ fundamental set |
| Abel's identity | $W(t) = W(t_0)\exp\!\left(\int_{t_0}^{t} \text{tr}\,P(s)\,ds\right)$ | $\text{tr}\,P = \sum p_{ii}$ |
| $2 \times 2$ $D$-elimination | $[L_1(D)L_4(D) - L_2(D)L_3(D)]x = L_4 g_1 - L_2 g_2$ | Independent constants $= \deg(\Delta(D))$ |

### Eigenvalues, matrix exponential, and nonhomogeneous systems
| Relation | Formula / Definition | Notes |
|---|---|---|
| $2 \times 2$ characteristic eq. | $\lambda^2 - \tau\lambda + \Delta = 0$ | $\tau = \text{tr}(A),\ \Delta = \det(A)$ |
| Distinct real eigenpairs | $\mathbf{y}(t) = \sum_{i=1}^n c_i e^{\lambda_i t}\mathbf{x}_i$ | $(A - \lambda_i I)\mathbf{x}_i = \mathbf{0}$ |
| Complex conjugate pair | $\mathbf{u} = e^{\alpha t}(\mathbf{a}\cos\beta t - \mathbf{b}\sin\beta t)$, $\mathbf{v} = e^{\alpha t}(\mathbf{a}\sin\beta t + \mathbf{b}\cos\beta t)$ | From $(\alpha + i\beta, \mathbf{a} + i\mathbf{b})$ |
| Defective repeated ($2 \times 2$) | $\mathbf{y}_1 = e^{\alpha t}\mathbf{v}_1$, $\mathbf{y}_2 = e^{\alpha t}(t\mathbf{v}_1 + \mathbf{v}_2)$ | $(A - \alpha I)\mathbf{v}_1 = \mathbf{0}$, $(A - \alpha I)\mathbf{v}_2 = \mathbf{v}_1$ |
| Matrix exponential | $e^{At} = \sum_{m=0}^\infty \frac{t^m}{m!}A^m = \Phi(t)\Phi^{-1}(0)$ | Unique solution of $\Psi' = A\Psi, \Psi(0) = I$ |
| Diagonalization form | $e^{At} = T e^{Dt} T^{-1}$ | $T = [\mathbf{x}_1, \dots, \mathbf{x}_n]$, $D = \text{diag}(\lambda_i)$ |
| $2 \times 2$ nilpotent split | $e^{At} = e^{\alpha t}(I + tN)$ | $N = A - \alpha I$ when $N^2 = 0$ |
| Variation of parameters | $\mathbf{y}(t) = \Phi(t)\Phi^{-1}(t_0)\mathbf{y}_0 + \Phi(t)\int_{t_0}^{t}\Phi^{-1}(s)\mathbf{g}(s)\,ds$ | Constant $A$: $e^{A(t-t_0)}\mathbf{y}_0 + \int_{t_0}^t e^{A(t-s)}\mathbf{g}(s)\,ds$ |
| Laplace transform IVP | $\mathbf{Y}(s) = (sI - A)^{-1}[\mathbf{y}_0 + \mathbf{G}(s)]$ | Transfer matrix $(sI - A)^{-1} = \mathcal{L}\{e^{At}\}$ |

### Nonlinear systems and engineering models
| Relation | Formula / Definition | Notes |
|---|---|---|
| Jacobian matrix | $J(x, y) = \begin{bmatrix} f_x & f_y \\ g_x & g_y \end{bmatrix}$ | Evaluated at $(x_e, y_e)$ |
| 2D asymptotic stability | $\tau < 0$ AND $\Delta > 0$ | Necessary and sufficient for linear $2 \times 2$ |
| Hamiltonian test & flow | $f_x + g_y = 0$; $x' = H_y$, $y' = -H_x$ | Trajectories lie on $H(x, y) = C$ |
| Lyapunov orbital derivative | $\dot{V}(\mathbf{y}) = \nabla V(\mathbf{y})\cdot\mathbf{f}(\mathbf{y})$ | $V > 0, \dot{V} < 0 \Rightarrow$ asympt. stable |
| 2-DOF normal modes | $\det(K - \omega^2 M) = 0$, $(K - \omega_j^2 M)\mathbf{v}_j = \mathbf{0}$ | $\omega_j$ in rad/s, $\mathbf{v}_j$ mode shape |

## Appendix B. Board traps

1. **Keeping redundant arbitrary constants in $D$-operator elimination:** Solving both eliminated scalar ODEs independently yields $2n$ constants instead of $n$; always substitute back into an original ODE (or solve algebraically for $y$ from $x, x'$) to eliminate the excess constants.
2. **Omitting the $\mathbf{v}_2 e^{\alpha t}$ vector in a defective repeated-eigenvalue solution:** Writing $\mathbf{y}_2 = t e^{\alpha t}\mathbf{v}_1$ alone fails to satisfy $\mathbf{y}' = A\mathbf{y}$ unless $(A - \alpha I)\mathbf{v}_2 = \mathbf{v}_1$ is included.
3. **Assuming every repeated eigenvalue is defective:** A scalar matrix $A = \alpha I$ or any real symmetric matrix with repeated eigenvalues has a full set of eigenvectors and no $t$-multiplier.
4. **Assuming $e^{At}e^{Bt} = e^{(A+B)t}$:** Matrix exponentials obey the product law **only when $AB = BA$**.
5. **Dropping the $\mathbf{b}e^{\lambda t}$ term in resonant undetermined coefficients:** When forcing $\mathbf{g}_0 e^{\lambda t}$ matches an eigenvalue $\lambda$ of $A$, the trial must be $(t\mathbf{a} + \mathbf{b})e^{\lambda t}$, not $t\mathbf{a}e^{\lambda t}$ alone.
6. **Sign errors when forming $sI - A$ in Laplace transforms:** The off-diagonal entries of $sI - A$ are negated ($-a_{ij}$), whereas $A - \lambda I$ keeps $+a_{ij}$ off-diagonal.
7. **Confusing Lyapunov stability with asymptotic stability:** A linear center ($\tau = 0, \Delta > 0$) is **stable** (neutrally), not asymptotically stable, because trajectories orbit without decaying to the origin.
8. **Trusting Jacobian linearization on a borderline center ($\tau = 0, \Delta > 0$):** Nonlinear terms can convert a linear center into a stable or unstable spiral; always verify with a Lyapunov function or conserved Hamiltonian.
9. **Missing boundary equilibria in population models:** Factoring $x' = x(\dots) = 0$ and $y' = y(\dots) = 0$ produces extinction equilibria on the axes ($x = 0$ or $y = 0$) in addition to the interior coexistence point.
10. **Using wrong signs in the 2-DOF stiffness matrix $K$:** Diagonal entries are positive sums of attached springs ($k_1 + k_2$), while coupling off-diagonal entries are negative ($-k_2$).
11. **Forgetting to invert $\Phi(t_0)$ in non-zero initial-time IVPs:** When $t_0 \ne 0$, the homogeneous propagator is $\Phi(t)\Phi^{-1}(t_0)\mathbf{y}_0 = e^{A(t - t_0)}\mathbf{y}_0$, not $e^{At}\mathbf{y}_0$.
12. **Reading rotation direction from the wrong matrix entry:** At $(1, 0)$, $y_2' = a_{21}$ (bottom-left entry, not top-right $a_{12}$); $a_{21} > 0$ means counterclockwise and $a_{21} < 0$ means clockwise.

## Appendix C. Source index

### Kohler and Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed.)

| Section | Book pages (PDF pages) | Used in | Notes |
|---|---|---|---|
| Sec. 4.1 Introduction & matrix calculus | pp. 213-222 (PDF pp. 230-239) | Sec. 1.1, Worked Ex. 1(a) | Two-tank mixing model (Ex. 1), matrix calculus rules |
| Sec. 4.2 Existence and uniqueness | pp. 223-228 (PDF pp. 240-245) | Sec. 1.2, 1.3, Worked Ex. 1(b) | Theorem 4.1, companion matrix reduction (Ex. 2) |
| Sec. 4.3 Homogeneous linear systems | pp. 228-238 (PDF pp. 245-255) | Sec. 1.3 | Superposition (Thm. 4.2), Wronskian & Abel's identity (Thm. 4.3-4.5) |
| Sec. 4.4 Constant-coeff systems; eigenvalues | pp. 238-246 (PDF pp. 255-263) | Sec. 3.1 | Exponential ansatz, characteristic equation, eigenpairs |
| Sec. 4.5 Real eigenvalues & phase plane | pp. 247-256 (PDF pp. 264-273) | Sec. 3.2, 5.2, Worked Ex. 4 | Theorem 4.6, symmetric matrix guarantee, Ex. 1 |
| Sec. 4.6 Complex eigenvalues | pp. 256-266 (PDF pp. 273-283) | Sec. 3.3, Worked Ex. 5 | Theorem 4.7 real/imaginary decomposition, $3 \times 3$ IVP (Ex. 2) |
| Sec. 4.7 Repeated eigenvalues | pp. 266-277 (PDF pp. 283-294) | Sec. 3.4, Worked Ex. 6 | Algebraic vs. geometric multiplicity, generalized eigenvectors (Ex. 1) |
| Sec. 4.8 Nonhomogeneous linear systems | pp. 277-287 (PDF pp. 294-304) | Sec. 4.1, 4.3, Worked Ex. 8 | Fundamental matrices, undetermined coefficients, variation of parameters (Ex. 3) |
| Sec. 4.9 Numerical methods for systems | pp. 288-299 (PDF pp. 305-316) | Not used here | Covered in [[Numerical Methods for ODEs]] |
| Sec. 4.10 Exponential matrix & diagonalization | pp. 300-310 (PDF pp. 317-327) | Sec. 4.1, 4.2, Worked Ex. 7 | Series definition, $e^{At} = Te^{Dt}T^{-1}$, decoupling (Ex. 3-4), non-commutativity |
| Sec. 5.5 Solving systems with Laplace transforms | pp. 359-367 (PDF pp. 376-384) | Sec. 2.2, Worked Ex. 3 | Transfer matrix $(sI - A)^{-1} = \mathcal{L}\{e^{At}\}$, Ex. 2 |
| Sec. 6.1-6.2 Nonlinear systems & equilibria | pp. 391-413 (PDF pp. 408-430) | Sec. 5.1, 6.1 | Theorem 6.1, equilibria, nullclines, phase plane trajectories |
| Sec. 6.3 Conservative systems | pp. 413-423 (PDF pp. 430-440) | Sec. 6.2, Worked Ex. 10(a) | Hamiltonian systems, Theorem 6.2, nonlinear pendulum (Ex. 1) |
| Sec. 6.4 Stability | pp. 424-433 (PDF pp. 441-450) | Sec. 5.1, 5.2 | Lyapunov vs. asymptotic stability, Theorem 6.3 |
| Sec. 6.5 Linearization & local picture | pp. 433-447 (PDF pp. 450-464) | Sec. 6.1, Worked Ex. 9 | Jacobian matrix, Theorem 6.4, competing species (Ex. 1-2) |
| Sec. 6.6 Two-dimensional linear systems | pp. 448-457 (PDF pp. 465-474) | Sec. 5.2 | Complete node/saddle/spiral/center phase portrait classification |
| Sec. 6.7 Predator-prey population models | pp. 458-466 (PDF pp. 475-483) | Sec. 7.3, Worked Ex. 12 | Harvested predator-prey coexistence threshold $\alpha_2 < 1/2$ |

### Outside engineering references (labeled in text)

- Standard undergraduate engineering ODE and vibrations theory: $D$-operator elimination (Sec. 2.1, Worked Ex. 2), Hartman-Grobman naming (Sec. 6.1), Lyapunov's direct method and Poincare-Bendixson limit cycles (Sec. 6.3, Worked Ex. 10(b)), 2-DOF coupled spring-mass normal modes (Sec. 7.1, Worked Ex. 11), and 2-loop RL state-space equations (Sec. 7.2).

### Figure inventory

| Figure file | Section | Content and basis |
|---|---|---|
| `sys-01-method-roadmap.webp` | Sec. 1.1 | Architectural flowchart of linear and nonlinear ODE system solution methods |
| `sys-02-elimination-vs-eigen-workflow.webp` | Sec. 2 | Side-by-side workflow comparison of $D$-elimination, eigenvalues, and Laplace transforms |
| `sys-03-eigenvalue-solution-modes.webp` | Sec. 3.4 | Computed time-domain trajectories for distinct real (WE 4), complex spiral, and defective repeated modes |
| `sys-04-matrix-exponential-and-vop.webp` | Sec. 4.2 | Diagonalization propagator diagram and WE 7 coupled vs. decoupled response plots |
| `sys-05-trace-determinant-plane.webp` | Sec. 5.2 | Complete $(\tau, \Delta)$ classification plane with parabola $\Delta = \tau^2/4$ and stability regions |
| `sys-06-linear-phase-portraits.webp` | Sec. 5.2 | 2x3 computed phase-portrait gallery (saddle, stable node, unstable spiral, center, improper node, star node) |
| `sys-07-nonlinear-pendulum-and-limit-cycle.webp` | Sec. 6.3 | Computed conservative pendulum phase portrait with separatrix and polar limit cycle trapping annulus |
| `sys-08-coupled-engineering-systems.webp` | Sec. 7.3 | 2-DOF spring-mass normal modes (WE 11) and predator-prey coexistence vs. extinction trajectories (WE 12) |
