---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Differential Equations
semester: 2nd Year - 1st Semester
topic: "Differential equations"
subtopic:
  - "Types, order & solution methods"
  - "Higher-order linear equations"
concepts:
  - higher-order linear ODE existence and uniqueness theorem
  - principle of superposition and fundamental set of solutions
  - linear dependence, linear independence, and Wronskian determinant
  - Abel's identity (Abel's theorem)
  - reduction of order for second-order linear ODEs
  - characteristic (auxiliary) equation for constant-coefficient homogeneous ODEs
  - distinct real, repeated real, complex conjugate, and repeated complex roots
  - complementary and particular solution decomposition y = y_c + y_p
  - method of undetermined coefficients (superposition and annihilator approaches)
  - method of variation of parameters (second-order and nth-order Wronskian form)
  - differential operator D and inverse operator 1/f(D) shortcut methods
  - Cauchy-Euler (equidimensional) equations and x = e^t transformation
  - reducible nonlinear higher-order ODEs (missing y and missing x)
sources:
  - "Kohler & Johnson, Elementary Differential Equations with Boundary Value Problems (2nd ed.), Sec. 3.1-3.5 (book pp. 108-141, PDF pp. 125-158), Sec. 3.7-3.9 (book pp. 154-174, PDF pp. 171-191), Sec. 3.11-3.13 (book pp. 188-205, PDF pp. 205-222), Sec. 8.3 (book pp. 536-541, PDF pp. 553-558)"
  - "AERC Mathematics Handout, Day 19 (Differential Equations, Sec. V, pp. 2-3)"
  - "Differential Equations 2 Lecture Problems, Day 15 (items 1-11, p. 1)"
  - "Differential Equations 2 Take Home Problems, Day 15 (items 5, 8, 11, 14, 23, 27, 28, 35, 56, 63, 66, 71, 73, 77, 84, 88, 92, 96, 97, pp. 1-4)"
status: unread
board-subject: MESL
tags:
  - differential-equations
  - higher-order-linear-odes
  - wronskian
  - characteristic-equation
  - undetermined-coefficients
  - variation-of-parameters
  - differential-operators
  - cauchy-euler
  - reduction-of-order
  - reading-pack
needs:
  - "[[First-Order ODEs]]"
---

# Higher-Order Linear ODEs

> [!abstract] Overview
> - **Section 1 (Linear theory, Wronskian, and reduction of order):** standard monic form of an $n$-th order linear ODE, existence-uniqueness intervals, the Principle of Superposition, linear independence via the Wronskian and Abel's identity, and reduction of order to build a second independent solution from one known solution (Worked Example 1).
> - **Section 2 (Homogeneous constant-coefficient ODEs):** the exponential trial $y = e^{rx}$, the characteristic polynomial $P(r) = 0$, the three second-order root regimes (distinct real, repeated real, complex conjugate with amplitude-phase form), and higher-order repeated real and complex multiplicities (Worked Examples 2 and 3).
> - **Section 3 (Nonhomogeneous structure and undetermined coefficients):** the $y = y_c + y_p$ decomposition, superposition of forcing terms, trial-form tables, the duplication (modification) rule $x^s$, and the annihilator approach (Worked Examples 4 and 5).
> - **Section 4 (Differential operator $D$ and inverse operator $1/f(D)$ methods):** operator algebra, the exponential shift theorem, and four board-exam shortcut rules for exponentials, sinusoids, polynomials, and exponential products along with their zero-denominator fallbacks (Worked Example 6).
> - **Section 5 (Variation of parameters):** deriving the second-order integral formulas from the auxiliary constraint $u_1' y_1 + u_2' y_2 = 0$, enforcing monic normalization, and extending to $n$-th order ODEs through Cramer's rule and Wronskian determinants (Worked Examples 7 and 8).
> - **Section 6 (Cauchy-Euler and reducible nonlinear higher-order ODEs):** solving equidimensional equations by $y = x^r$ and $x = e^t$, and reducing nonlinear second-order equations with missing $y$ or missing $x$ to first-order equations from [[First-Order ODEs]] (Worked Examples 9 and 10).
> - **Practice and reference tools:** 7 folded self-checks (Section 7), the Board-Exam Solving Guide (Under 3 Minutes), Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index). Physical modeling of vibrations, RLC circuits, and beam deflection lives in [[Applications of Higher-Order ODEs]], transform methods in [[Laplace Transforms]], coupled equations in [[Systems of ODEs]], and power-series solutions in [[Series Solutions and Special Functions]].

**Sources.** Werner E. Kohler and Lee W. Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed., Addison-Wesley), Sections 3.1 to 3.5 (book pp. 108-141), Sections 3.7 to 3.9 (book pp. 154-174), Sections 3.11 to 3.13 (book pp. 188-205), and Section 8.3 (book pp. 536-541), cited by section and book page as *(Kohler & Johnson Sec. 3.3, p. 124)*; Alcorcon Engineering Review Center (AERC) Mathematics Handout, Day 19 (Section V, pp. 2-3), cited as *(AERC Day 19, p. 2)*; Differential Equations 2 Lecture Problems, Day 15 (items 1-11, p. 1), cited as *(Day 15 DE 2 Lecture Problems, item 6)*; and Differential Equations 2 Take Home Problems, Day 15 (higher-order items across pp. 1-4), cited as *(Day 15 DE 2 Take Home Problems, item 23)*. Standard collegiate ODE theory supplies annihilator tables, inverse $D$-operator rules, and reducible missing-variable nonlinear substitutions.

**How to read this pack.** Section 1 develops the linear-algebraic foundation that explains why an $n$-th order linear ODE has exactly $n$ independent solutions. Sections 2, 3, and 4 cover constant-coefficient homogeneous and nonhomogeneous equations, which account for the bulk of Philippine ME board items on higher-order ODEs. Sections 5 and 6 handle non-UC forcing functions, variable-coefficient Cauchy-Euler equations, and reducible nonlinear second-order forms.

**Assumed background.** Separable, exact, and first-order linear ODEs (especially the $y = y_h + y_p$ structure and integrating factor $\mu(x) = e^{\int P(x)\,dx}$) from [[First-Order ODEs]]; classification, IVPs, and BVPs from [[ODE Fundamentals and Qualitative Analysis]]; and integration by parts, partial fractions, and trigonometric integrals from [[Techniques of Integration]].

## 1. Linear theory: existence-uniqueness, superposition, Wronskian, and reduction of order

### 1.1 Standard form and the $n$-th order existence-uniqueness theorem

A first-order linear ODE $y' + P(x)y = g(x)$ had a single derivative and therefore needed one initial condition $y(x_0) = y_0$ to pin down a unique curve *(First-Order ODEs, Sec. 5)*. When a physical system involves inertia or curvature, such as Newton's second law $m x'' = F$ or beam bending $EI y'''' = w(x)$, higher derivatives enter the equation. An **$n$-th order linear ordinary differential equation** has the general form *(Kohler & Johnson Sec. 3.1, p. 108; Sec. 3.11, p. 188)*:

$$a_n(x) y^{(n)} + a_{n-1}(x) y^{(n-1)} + \dots + a_1(x) y' + a_0(x) y = G(x)$$

Dividing through by the leading coefficient $a_n(x)$ (on any interval where $a_n(x) \neq 0$) puts the equation in **monic standard form**:

$$y^{(n)} + p_{n-1}(x) y^{(n-1)} + \dots + p_1(x) y' + p_0(x) y = g(x)$$

where $p_k(x) = a_k(x)/a_n(x)$ and $g(x) = G(x)/a_n(x)$. Defining the **linear differential operator** $L$ by

$$L[y] = y^{(n)} + p_{n-1}(x) y^{(n-1)} + \dots + p_1(x) y' + p_0(x) y$$

compresses the equation to $L[y] = g(x)$. Because differentiation is linear, $L$ satisfies $L[c_1 y_1 + c_2 y_2] = c_1 L[y_1] + c_2 L[y_2]$ for any constants $c_1, c_2$ and $n$-times differentiable functions $y_1, y_2$. The equation is **homogeneous** when $g(x) \equiv 0$ and **nonhomogeneous** when $g(x)$ is not identically zero.

> [!info] Existence and Uniqueness Theorem for $n$-th Order Linear IVPs
> **Theorem.** Suppose $p_0(x), p_1(x), \dots, p_{n-1}(x)$, and $g(x)$ are all continuous on an open interval $I = (a, b)$ containing $x_0$. Then for any choice of real initial values $y_0, y_1, \dots, y_{n-1}$, the initial value problem
>
> $$L[y] = g(x), \quad y(x_0) = y_0,\; y'(x_0) = y_1,\; \dots,\; y^{(n-1)}(x_0) = y_{n-1}$$
>
> has a **unique** solution $y(x)$ defined on the entire interval $(a, b)$.
>
> *(Kohler & Johnson Sec. 3.1, Theorem 3.1, p. 110; Sec. 3.11, Theorem 3.7, p. 188)*

> [!tip] Quick fact
> To find the guaranteed existence interval of a linear IVP, divide by the leading coefficient $a_n(x)$ first, list every discontinuity of all coefficients $p_k(x)$ and $g(x)$, and pick the largest open interval around $x_0$ that excludes those points.

![[ho-01-method-roadmap.webp|560]]
*Higher-order ODE classification and method selection roadmap, from checking linearity through homogeneous solvers, nonhomogeneous methods, and IVP/BVP evaluation.*

### 1.2 Principle of superposition, linear independence, and the Wronskian

Why does the general solution of an $n$-th order homogeneous linear ODE $L[y] = 0$ always look like a sum of $n$ building-block functions $C_1 y_1(x) + \dots + C_n y_n(x)$? Because $L$ is a linear map on a vector space of functions, its null space (the set of all solutions to $L[y] = 0$) is a vector space of dimension $n$.

- **Principle of Superposition (homogeneous case):** If $y_1, y_2, \dots, y_k$ are solutions of $L[y] = 0$ on an interval $I$, then any linear combination $y(x) = C_1 y_1(x) + C_2 y_2(x) + \dots + C_k y_k(x)$ is also a solution on $I$ *(Kohler & Johnson Sec. 3.2, Theorem 3.2, p. 116)*.
- **Linear independence:** Functions $y_1, y_2, \dots, y_n$ are **linearly independent** on $I$ if $c_1 y_1(x) + \dots + c_n y_n(x) = 0$ for all $x \in I$ forces $c_1 = c_2 = \dots = c_n = 0$. Otherwise they are **linearly dependent** (at least one function is a linear combination of the others). For two functions, linear dependence simply means one is a constant multiple of the other.

To satisfy arbitrary initial conditions $y(x_0) = y_0, y'(x_0) = y_1, \dots, y^{(n-1)}(x_0) = y_{n-1}$ with $y = C_1 y_1 + \dots + C_n y_n$, we must solve an $n \times n$ linear algebraic system for $C_1, \dots, C_n$. That system has a unique solution if and only if its coefficient matrix is invertible (its determinant is nonzero). That determinant is the **Wronskian**.

> [!info] Wronskian and Fundamental Set of Solutions
> The **Wronskian** of $n$ functions $y_1, y_2, \dots, y_n$ (each $(n-1)$-times differentiable on $I$) is the $n \times n$ determinant
>
> $$W(y_1, \dots, y_n)(x) = \begin{vmatrix} y_1 & y_2 & \dots & y_n \\ y_1' & y_2' & \dots & y_n' \\ \vdots & \vdots & \ddots & \vdots \\ y_1^{(n-1)} & y_2^{(n-1)} & \dots & y_n^{(n-1)} \end{vmatrix}$$
>
> For $n = 2$, $W(y_1, y_2) = y_1 y_2' - y_2 y_1'$. A set of $n$ solutions $\{y_1, \dots, y_n\}$ of $L[y] = 0$ on $I$ is a **fundamental set of solutions** if and only if $W(x) \neq 0$ on $I$. Every solution of $L[y] = 0$ on $I$ is then uniquely expressible as $y(x) = C_1 y_1(x) + \dots + C_n y_n(x)$.
>
> *(Kohler & Johnson Sec. 3.2, Theorem 3.3, p. 118; Sec. 3.11, Theorem 3.8, p. 189)*

Computing $W(x)$ at every point of $I$ is unnecessary when $y_1, \dots, y_n$ are solutions of a monic linear homogeneous ODE $L[y] = 0$ with continuous coefficients. Differentiating $W(x)$ row by row and substituting $y_k^{(n)} = -p_{n-1} y_k^{(n-1)} - \dots - p_0 y_k$ yields a separable first-order ODE for $W(x)$ itself: $W'(x) + p_{n-1}(x) W(x) = 0$. Solving it gives **Abel's identity** *(Kohler & Johnson Sec. 3.2, p. 119; Sec. 3.11, Theorem 3.9, p. 191)*:

$$W(x) = W(x_0) \exp\!\left( -\int_{x_0}^{x} p_{n-1}(s)\,ds \right)$$

Because the exponential factor is strictly positive everywhere on $I$, **the Wronskian of solutions to $L[y] = 0$ is either identically zero on $I$ or never zero on $I$**. Testing $W(x_0)$ at one convenient point $x_0 \in I$ settles linear independence across the entire interval.

> [!tip] Quick fact
> Abel's identity depends only on the coefficient $p_{n-1}(x)$ of $y^{(n-1)}$ in **monic** form. If $p_{n-1}(x) \equiv 0$ (as in $y'' + \omega^2 y = 0$), the Wronskian is constant everywhere.

### 1.3 Reduction of order

Suppose you already know one nontrivial solution $y_1(x)$ of a second-order monic homogeneous equation $y'' + p(x)y' + q(x)y = 0$, and you need a second linearly independent solution $y_2(x)$. A constant multiple $c y_1(x)$ is dependent, so **allow the multiplier to vary with $x$** *(Kohler & Johnson Sec. 3.4, pp. 128-129)*:

$$y_2(x) = v(x) y_1(x)$$

Differentiating gives $y_2' = v' y_1 + v y_1'$ and $y_2'' = v'' y_1 + 2 v' y_1' + v y_1''$. Substituting into $y_2'' + p y_2' + q y_2 = 0$ groups the $v$ terms together:

$$y_1 v'' + (2 y_1' + p y_1) v' + \underbrace{(y_1'' + p y_1' + q y_1)}_{=\,0} v = 0$$

The $v$ term vanishes identically because $y_1$ solves the ODE. Setting $w = v'$ reduces the equation to a separable first-order linear ODE in $w$:

$$\frac{w'}{w} = -2\frac{y_1'}{y_1} - p(x) \implies \ln|w| = -\ln(y_1^2) - \int p(x)\,dx \implies v'(x) = \frac{e^{-\int p(x)\,dx}}{[y_1(x)]^2}$$

Integrating once more (and setting integration constants to produce the simplest independent $y_2$) gives the **reduction-of-order formula**:

$$y_2(x) = y_1(x) \int \frac{e^{-\int p(x)\,dx}}{[y_1(x)]^2}\,dx$$

> [!note] Why this formula matters
> Reduction of order is more than a variable-coefficient technique: it is the mechanism that generates the extra factor of $x$ for repeated roots ($y_2 = x e^{rx}$) in constant-coefficient equations and the factor of $\ln x$ for repeated roots ($y_2 = x^r \ln x$) in Cauchy-Euler equations.

> [!example] Worked Example 1. Existence interval, Wronskian, and reduction of order *(Kohler & Johnson Sec. 3.1, Example 1, p. 111; Sec. 3.4, Example 2, p. 129)*
> **(a)** Find the largest $t$-interval on which the IVP $t y'' + (\cos t) y' + t^2 y = t$, $y(-1) = -1$, $y'(-1) = 2$ is guaranteed a unique solution.
> **(b)** Given that $y_1(t) = t$ solves $t^2 y'' - t y' + y = 0$ on $t > 0$, use reduction of order to find a second linearly independent solution $y_2(t)$ and verify its Wronskian against Abel's identity.
>
> **Basis:** Standard monic normalization; Theorem 3.1; reduction-of-order integral formula.
>
> **Part (a): Normalize to monic form and locate discontinuities**
> Divide by $a_2(t) = t$:
> $$y'' + \frac{\cos t}{t}\,y' + t y = 1$$
> Here $p_1(t) = (\cos t)/t$ is discontinuous only at $t = 0$, while $p_0(t) = t$ and $g(t) = 1$ are continuous everywhere.
> The initial point is $t_0 = -1$, which lies to the left of $t = 0$.
> Therefore the largest guaranteed existence-uniqueness interval is $(-\infty, 0)$.
>
> **Part (b): Normalize and apply reduction of order**
> Divide $t^2 y'' - t y' + y = 0$ by $t^2$ (valid for $t > 0$):
> $$y'' - \frac{1}{t}\,y' + \frac{1}{t^2}\,y = 0 \implies p(t) = -\frac{1}{t}$$
> Compute the exponential factor:
> $$e^{-\int p(t)\,dt} = e^{-\int (-1/t)\,dt} = e^{\ln t} = t$$
> Substitute $y_1(t) = t$ into the reduction-of-order integral:
> $$y_2(t) = t \int \frac{t}{t^2}\,dt = t \int \frac{1}{t}\,dt = t \ln t$$
>
> **Verify Wronskian and Abel's identity**
> $$W(t, t\ln t) = \begin{vmatrix} t & t\ln t \\ 1 & \ln t + 1 \end{vmatrix} = t(\ln t + 1) - t\ln t = t$$
> Since $W(t) = t > 0$ on $(0, \infty)$, $\{t, t\ln t\}$ is a fundamental set. Checking Abel's identity from $t_0 = 1$ where $W(1) = 1$:
> $$W(t) = W(1) \exp\!\left(-\int_1^t \left(-\frac{1}{s}\right)ds\right) = 1 \cdot e^{\ln t} = t$$
>
> > [!success] Answer
> > **(a)** Largest guaranteed interval: $(-\infty, 0)$.
> > **(b)** $y_2(t) = t\ln t$; general solution $y(t) = C_1 t + C_2 t\ln t$ on $(0, \infty)$, with $W(t) = t$.

## 2. Homogeneous linear ODEs with constant coefficients

### 2.1 The exponential ansatz and characteristic (auxiliary) equation

Consider a second-order homogeneous linear ODE with real constants $a \neq 0$, $b$, and $c$:

$$a y'' + b y' + c y = 0$$

Why do we try $y = e^{rx}$? A solution must satisfy a linear cancellation between itself, its first derivative, and its second derivative at every $x$. The exponential function $y = e^{rx}$ is the unique elementary function whose derivatives are constant multiples of itself ($y' = r e^{rx}$, $y'' = r^2 e^{rx}$). Substituting $y = e^{rx}$ into the ODE factors out $e^{rx}$ *(Kohler & Johnson Sec. 3.3, p. 122; AERC Day 19, p. 2)*:

$$(a r^2 + b r + c)\,e^{rx} = 0$$

Because $e^{rx} \neq 0$ for every finite $x$, the differential equation reduces to an algebraic polynomial equation:

$$a r^2 + b r + c = 0$$

> [!info] Characteristic (Auxiliary) Equation
> For the $n$-th order constant-coefficient homogeneous ODE $a_n y^{(n)} + \dots + a_1 y' + a_0 y = 0$, substituting $y = e^{rx}$ produces the **characteristic equation** (also called the **auxiliary equation**):
>
> $$P(r) = a_n r^n + a_{n-1} r^{n-1} + \dots + a_1 r + a_0 = 0$$
>
> Finding the $n$ roots (counted with multiplicity) of $P(r) = 0$ completely determines the general homogeneous solution $y_c(x)$.
>
> *(Kohler & Johnson Sec. 3.3, p. 122; Sec. 3.12, p. 195; AERC Day 19, p. 2)*

### 2.2 The three second-order root cases and geometric behavior

For $a r^2 + b r + c = 0$, the discriminant $\Delta = b^2 - 4ac$ splits the roots into three regimes *(Kohler & Johnson Sec. 3.3-3.5, pp. 122-138; AERC Day 19, pp. 2-3)*:

| Case | Discriminant $\Delta = b^2 - 4ac$ | Roots of $a r^2 + b r + c = 0$ | General solution $y_c(x)$ | Qualitative behavior as $x \to \infty$ |
|---|---|---|---|---|
| **1. Distinct real** | $\Delta > 0$ | $r_1, r_2 \in \mathbb{R}$, $r_1 \neq r_2$ | $C_1 e^{r_1 x} + C_2 e^{r_2 x}$ | Pure exponential decay (if both $r_i < 0$) or growth |
| **2. Repeated real** | $\Delta = 0$ | $r_1 = r_2 = r = -\dfrac{b}{2a}$ | $(C_1 + C_2 x) e^{rx}$ | Single-humped decay ($r < 0$) or growth ($r > 0$) |
| **3. Complex conjugate** | $\Delta < 0$ | $r = \alpha \pm \beta i$ ($\beta > 0$) | $e^{\alpha x}(C_1 \cos\beta x + C_2 \sin\beta x)$ | Damped ($\alpha < 0$), undamped ($\alpha = 0$), or growing ($\alpha > 0$) oscillation |

Two derivations justify Cases 2 and 3 without memorizing rules blindly:
1. **Why $x e^{rx}$ appears in Case 2:** When $b^2 = 4ac$, $r = -b/(2a)$ gives $y_1 = e^{rx}$, and the monic coefficient is $p = b/a = -2r$. Plugging $y_1$ and $p$ into reduction of order (Section 1.3) gives $e^{-\int (-2r)\,dx} / (e^{rx})^2 = e^{2rx}/e^{2rx} = 1$, so $y_2 = e^{rx}\int 1\,dx = x e^{rx}$ *(Kohler & Johnson Sec. 3.4, p. 127)*.
2. **Why real sinusoids appear in Case 3:** By Euler's formula, $e^{(\alpha + i\beta)x} = e^{\alpha x}(\cos\beta x + i\sin\beta x)$. Because $a, b, c$ are real, the real and imaginary parts $u(x) = e^{\alpha x}\cos\beta x$ and $v(x) = e^{\alpha x}\sin\beta x$ are individually real solutions with Wronskian $W(u, v) = \beta e^{2\alpha x} \neq 0$ *(Kohler & Johnson Sec. 3.5, pp. 133-135)*.

For engineering interpretation of Case 3 (especially vibration analysis in [[Applications of Higher-Order ODEs]]), combine $A\cos\beta t + B\sin\beta t$ into **amplitude-phase form** *(Kohler & Johnson Sec. 3.5, pp. 137-138)*:

$$y(t) = R e^{\alpha t}\cos(\beta t - \delta), \quad R = \sqrt{A^2 + B^2}, \quad \cos\delta = \frac{A}{R},\; \sin\delta = \frac{B}{R}$$

Watch the quadrant of $\delta$: $\tan\delta = B/A$ alone leaves a $\pi$-radian ambiguity, so always check the signs of both $A$ and $B$ (or use $\text{atan2}(B, A)$).

![[ho-02-characteristic-root-regimes.webp|560]]
*Time-domain response shapes for all four constant-coefficient characteristic root regimes: distinct real, repeated real, complex conjugate, and repeated complex conjugate.*

> [!tip] Quick fact
> For a pure imaginary pair $r = \pm \beta i$ (from $y'' + \beta^2 y = 0$), $\alpha = 0$ and the general solution is $y = C_1 \cos\beta x + C_2 \sin\beta x$ (period $T = 2\pi/\beta$). For $y'' - k^2 y = 0$, the roots are real $r = \pm k$, so $y = C_1 e^{kx} + C_2 e^{-kx}$ (or $A\cosh kx + B\sinh kx$).

### 2.3 Higher-order ($n \ge 3$) roots and repeated multiplicities

The Fundamental Theorem of Algebra guarantees that an $n$-th degree real polynomial $P(r) = 0$ has exactly $n$ roots in $\mathbb{C}$ counted with multiplicity, and any non-real roots occur in conjugate pairs $\alpha \pm \beta i$ *(Kohler & Johnson Sec. 3.12, pp. 195-199)*. Each distinct root or conjugate pair contributes independent terms equal to its multiplicity $k$:

- **Real root $r$ of multiplicity $k$:** contributes $k$ independent solutions:
  $$(C_1 + C_2 x + C_3 x^2 + \dots + C_k x^{k-1})\,e^{rx}$$
  When $r = 0$ has multiplicity $k$, $e^{0x} = 1$, so the block reduces to the polynomial $C_1 + C_2 x + \dots + C_k x^{k-1}$.
- **Complex conjugate pair $\alpha \pm \beta i$ of multiplicity $k$:** contributes $2k$ independent real solutions:
  $$e^{\alpha x}\Big[(C_1 + C_2 x + \dots + C_k x^{k-1})\cos\beta x + (D_1 + D_2 x + \dots + D_k x^{k-1})\sin\beta x\Big]$$

> [!warning] Multiplicity-merging trap in factored equations
> Philippine board problems frequently give factored operator equations like $D^2(D^2 + 2D + 1)^3(D^2 + 3D + 2)y = 0$. Factor every quadratic completely and **pool identical roots across different factors** before writing $y_c$. Here $(D^2+2D+1)^3 = (D+1)^6$ and $(D^2+3D+2) = (D+1)(D+2)$, so $r = -1$ has total multiplicity $6 + 1 = 7$, not $6$ and $1$ separately!

> [!example] Worked Example 2. Second-order constant-coefficient equations and IVPs *(Kohler & Johnson Sec. 3.3, Example 2, p. 124; Sec. 3.5, Example 2, p. 136; Day 15 DE 2 Lecture Problems, items 2 and 3)*
> Solve each equation:
> **(a)** $y'' + 4y' + 3y = 0$, $y(0) = 7$, $y'(0) = -17$.
> **(b)** $y'' - 8y' + 16y = 0$.
> **(c)** $2y'' - 4y' + 4y = 0$.
> **(d)** $y'' + 2y' + 5y = 0$, $y(0) = 2$, $y'(0) = 2$, and write the result in amplitude-phase form.
>
> **Basis:** Characteristic polynomial $P(r) = 0$ and the three second-order root cases.
>
> **Part (a): Distinct real roots with IVP**
> Characteristic equation:
> $$r^2 + 4r + 3 = (r + 1)(r + 3) = 0 \implies r_1 = -1,\; r_2 = -3$$
> General solution and derivative:
> $$y(t) = C_1 e^{-t} + C_2 e^{-3t}, \quad y'(t) = -C_1 e^{-t} - 3C_2 e^{-3t}$$
> Apply $y(0) = 7$ and $y'(0) = -17$:
> $$C_1 + C_2 = 7, \quad -C_1 - 3C_2 = -17$$
> Adding the two equations gives $-2C_2 = -10 \implies C_2 = 5$, and $C_1 = 7 - 5 = 2$.
>
> **Part (b): Repeated real root**
> $$r^2 - 8r + 16 = (r - 4)^2 = 0 \implies r_1 = r_2 = 4$$
> General solution: $y(x) = (C_1 + C_2 x) e^{4x}$.
>
> **Part (c): Complex conjugate roots**
> Divide $2r^2 - 4r + 4 = 0$ by 2:
> $$r^2 - 2r + 2 = 0 \implies r = \frac{2 \pm \sqrt{4 - 8}}{2} = 1 \pm i \quad (\alpha = 1,\; \beta = 1)$$
> General solution: $y(x) = e^x(C_1 \cos x + C_2 \sin x)$ (matches Choice D in Day 15 Lecture item 2).
>
> **Part (d): Complex IVP and amplitude-phase form**
> $$r^2 + 2r + 5 = 0 \implies r = \frac{-2 \pm \sqrt{4 - 20}}{2} = -1 \pm 2i \quad (\alpha = -1,\; \beta = 2)$$
> General solution and derivative:
> $$y(t) = e^{-t}(A\cos 2t + B\sin 2t)$$
> $$y'(t) = e^{-t}[(-A + 2B)\cos 2t + (-2A - B)\sin 2t]$$
> At $t = 0$: $y(0) = A = 2$, and $y'(0) = -A + 2B = 2 \implies -2 + 2B = 2 \implies B = 2$.
> Thus $y(t) = 2e^{-t}(\cos 2t + \sin 2t)$.
> For amplitude-phase form: $R = \sqrt{2^2 + 2^2} = 2\sqrt{2}$, with $\cos\delta = 1/\sqrt{2} > 0$ and $\sin\delta = 1/\sqrt{2} > 0$, so $\delta = \pi/4$.
>
> > [!success] Answer
> > **(a)** $y(t) = 2e^{-t} + 5e^{-3t}$.
> > **(b)** $y(x) = (C_1 + C_2 x)e^{4x}$.
> > **(c)** $y(x) = e^x(C_1 \cos x + C_2 \sin x)$.
> > **(d)** $y(t) = 2e^{-t}(\cos 2t + \sin 2t) = 2\sqrt{2}\,e^{-t}\cos\!\left(2t - \dfrac{\pi}{4}\right)$.

> [!example] Worked Example 3. Higher-order equations and repeated multiplicities *(Day 15 DE 2 Lecture Problems, items 5, 6, and 7; Day 15 DE 2 Take Home Problems, items 23 and 73)*
> Find the general solution of each higher-order homogeneous ODE:
> **(a)** $\dfrac{d^4 y}{dx^4} - 2\dfrac{d^3 y}{dx^3} + \dfrac{d^2 y}{dx^2} = 0$ *(Day 15 Lecture item 6)*.
> **(b)** $(D^2 - 2D + 5)^2 y = 0$ *(Day 15 Take Home item 23)*.
> **(c)** $(D^2 + 4D + 5)^2 y = 0$ *(Day 15 Lecture item 7, corrected)*[^day15-l7].
> **(d)** $D^2(D^2 + 2D + 1)^3(D^2 + 3D + 2)y = 0$ *(Day 15 Take Home item 73)*.
>
> **Basis:** Complete factorization of $P(r) = 0$ and multiplicity rules.
>
> **Part (a): Repeated zero root and repeated real root**
> $$r^4 - 2r^3 + r^2 = r^2(r - 1)^2 = 0 \implies r = 0, 0, 1, 1$$
> Root $r = 0$ (mult. 2) gives $C_1 + C_2 x$; root $r = 1$ (mult. 2) gives $(C_3 + C_4 x)e^x$ (Choice A).
>
> **Part (b): Repeated complex conjugate pair**
> $$r^2 - 2r + 5 = 0 \implies r = \frac{2 \pm \sqrt{4 - 20}}{2} = 1 \pm 2i \quad (\text{multiplicity } 2)$$
> Since $\alpha = 1$ and $\beta = 2$ repeat twice:
> $$y(x) = (C_1 + C_2 x)e^x\cos 2x + (C_3 + C_4 x)e^x\sin 2x$$
> (Matches Choice A in Day 15 Take Home item 23.)
>
> **Part (c): Corrected repeated complex pair**
> $$r^2 + 4r + 5 = 0 \implies r = \frac{-4 \pm \sqrt{16 - 20}}{2} = -2 \pm i \quad (\text{multiplicity } 2)$$
> With $\alpha = -2$ and $\beta = 1$:
> $$y(x) = e^{-2x}\big[(C_1 + C_2 x)\cos x + (C_3 + C_4 x)\sin x\big]$$
>
> **Part (d): Pooling multiplicities across factors**
> Factor every term in $r^2(r^2 + 2r + 1)^3(r^2 + 3r + 2) = 0$:
> $$r^2 \cdot [(r+1)^2]^3 \cdot (r+1)(r+2) = r^2 (r + 1)^7 (r + 2) = 0$$
> Roots: $r = 0$ (mult. 2), $r = -1$ (mult. 7), $r = -2$ (mult. 1).
> Total arbitrary constants: $2 + 7 + 1 = 10$ (matches Choice B in Day 15 Take Home item 73).
>
> > [!success] Answer
> > **(a)** $y = (C_1 + C_2 x) + (C_3 + C_4 x)e^x$.
> > **(b)** $y = (C_1 + C_2 x)e^x\cos 2x + (C_3 + C_4 x)e^x\sin 2x$.
> > **(c)** $y = e^{-2x}\big[(C_1 + C_2 x)\cos x + (C_3 + C_4 x)\sin x\big]$.
> > **(d)** $y = C_1 + C_2 x + (C_3 + C_4 x + C_5 x^2 + C_6 x^3 + C_7 x^4 + C_8 x^5 + C_9 x^6)e^{-x} + C_{10} e^{-2x}$.

## 3. Nonhomogeneous linear ODEs: structure and the method of undetermined coefficients

### 3.1 Structure of the general solution ($y = y_c + y_p$) and superposition of forcing terms

In [[First-Order ODEs]] (Section 5.2), every solution of a nonhomogeneous first-order linear ODE split into $y = y_h + y_p$. The same linear-algebraic geometry holds for every $n$-th order linear ODE $L[y] = g(x)$. If $y$ and $y_p$ are any two solutions of $L[y] = g(x)$, then by linearity:

$$L[y - y_p] = L[y] - L[y_p] = g(x) - g(x) = 0$$

Therefore the difference $y - y_p$ must be a solution of the associated homogeneous equation $L[y] = 0$ *(Kohler & Johnson Sec. 3.7, Theorem 3.4, p. 154; Sec. 3.13, p. 201)*. Writing $y_c$ (the **complementary solution**, identical in meaning to $y_h$ in [[First-Order ODEs]]) for the general homogeneous solution yields:

$$y(x) = y_c(x) + y_p(x) = C_1 y_1(x) + \dots + C_n y_n(x) + y_p(x)$$

In addition, the **Superposition Principle for Nonhomogeneous Equations** states that if $g(x) = g_1(x) + g_2(x)$, and $y_{p1}$ solves $L[y] = g_1$ while $y_{p2}$ solves $L[y] = g_2$, then $y_p = y_{p1} + y_{p2}$ solves $L[y] = g_1 + g_2$ *(Kohler & Johnson Sec. 3.7, Theorem 3.5, p. 156)*. You can split a messy right-hand side into separate pieces, solve each piece independently, and add the particular solutions at the end.

> [!warning] Never apply initial conditions to $y_c$ alone
> For a nonhomogeneous IVP, find $y_c$, find $y_p$, form the **complete** general solution $y = y_c + y_p$, and **only then** impose $y(x_0), y'(x_0), \dots$ to solve for $C_1, \dots, C_n$. Solving for $C_k$ from $y_c$ before adding $y_p$ always gives the wrong constants unless $y_p(x_0) = y_p'(x_0) = \dots = 0$.

### 3.2 Method of undetermined coefficients (superposition approach)

When $L$ has **constant coefficients** and $g(x)$ is a sum or product of polynomials, exponentials, sines, and cosines, repeated differentiation of $g(x)$ generates only a finite family of similar functions. The **method of undetermined coefficients** constructs a trial form $y_p(x)$ containing unknown constant coefficients, substitutes $y_p$ into $L[y] = g(x)$, and matches like terms *(Kohler & Johnson Sec. 3.8, Table 3.1, p. 163)*.

| Forcing term $g_i(x)$ | Initial trial form $y_{pi}(x)$ (before duplication check) |
|---|---|
| Constant $k$ | $A$ |
| Polynomial $P_m(x)$ of degree $m$ | $A_m x^m + A_{m-1} x^{m-1} + \dots + A_1 x + A_0$ |
| Exponential $k e^{\alpha x}$ | $A e^{\alpha x}$ |
| Sinusoid $a\cos\beta x$ or $b\sin\beta x$ | $A\cos\beta x + B\sin\beta x$ (always include **both**!) |
| Product $P_m(x) e^{\alpha x}$ | $(A_m x^m + \dots + A_0) e^{\alpha x}$ |
| Product $P_m(x) e^{\alpha x}\cos\beta x$ or $\sin\beta x$ | $e^{\alpha x}\big[(A_m x^m + \dots + A_0)\cos\beta x + (B_m x^m + \dots + B_0)\sin\beta x\big]$ |

**The Duplication (Modification) Rule:** Always find $y_c(x)$ **first**. If any term in a trial block $y_{pi}(x)$ duplicates a term already present in $y_c(x)$, $L$ will send that term to zero and make matching $g_i(x)$ impossible. Multiply that **entire** trial block $y_{pi}(x)$ by $x^s$, where $s$ is the smallest positive integer such that no term in $x^s y_{pi}(x)$ appears in $y_c(x)$ *(Kohler & Johnson Sec. 3.8, pp. 162-163)*. Equivalently, $s$ equals the multiplicity of the forcing root ($\alpha$, or $\alpha \pm i\beta$, or $0$ for a polynomial) in the characteristic equation $P(r) = 0$.

![[ho-03-superposition-and-duplication.webp|560]]
*Left: non-resonant forcing ($s = 0$) where $y_p$ mirrors $g(t)$ while $y_c$ decays as a transient. Right: multiplicity-2 duplication ($s = 2$) in $y'' + 2y' + y = 2e^{-t}$, where $e^{-t}$ and $t e^{-t}$ are annihilated by $L$ so $y_p = t^2 e^{-t}$ is required.*

### 3.3 The annihilator approach

Why does the duplication rule multiply by $x^s$? The **annihilator approach** turns that rule into pure algebra using the differential operator $D = d/dx$. A constant-coefficient operator $A(D)$ **annihilates** $g(x)$ if $A(D)[g(x)] = 0$:

| Function $g(x)$ | Lowest-order annihilator $A(D)$ |
|---|---|
| $1, x, x^2, \dots, x^{m}$ | $D^{m+1}$ |
| $e^{\alpha x}, x e^{\alpha x}, \dots, x^{m} e^{\alpha x}$ | $(D - \alpha)^{m+1}$ |
| $e^{\alpha x}\cos\beta x$, $e^{\alpha x}\sin\beta x$ (and up to $x^m$ times them) | $\big[(D - \alpha)^2 + \beta^2\big]^{m+1}$ |

Applying $A(D)$ to both sides of $P(D)[y] = g(x)$ converts the nonhomogeneous equation into a higher-order **homogeneous** equation $A(D) P(D)[y] = 0$. Writing down the general solution of $A(D) P(D)[y] = 0$ and deleting the terms that already belong to $y_c$ (from $P(D)[y] = 0$) leaves the exact, duplication-corrected form of $y_p(x)$ automatically.

> [!tip] Quick fact
> Undetermined coefficients applies **only** to constant-coefficient linear ODEs whose forcing $g(x)$ has a finite-order constant-coefficient annihilator (polynomials, $e^{\alpha x}$, $\cos\beta x$, $\sin\beta x$, and their finite sums/products). For $\ln x$, $1/x$, $\tan x$, or $\sec x$, no such annihilator exists; use Variation of Parameters (Section 5).

> [!example] Worked Example 4. Undetermined coefficients for polynomial and sinusoidal forcing *(Day 15 DE 2 Take Home Problems, item 5; Kohler & Johnson Sec. 3.8, Example 3, p. 161)*
> Find the general solution of:
> **(a)** $(D^2 + 3D + 2)y = 1 + 3x + x^2$ *(Day 15 Take Home item 5)*.
> **(b)** $y'' - y' - 2y = -20\sin 2t$ *(Kohler & Johnson Sec. 3.8, Example 3, p. 161)*.
>
> **Basis:** Complementary solution first, then trial form for $y_p$ after a duplication check.
>
> **Part (a): Polynomial forcing**
> Characteristic equation: $r^2 + 3r + 2 = (r + 1)(r + 2) = 0 \implies r = -1, -2$.
> Complementary solution: $y_c(x) = C_1 e^{-x} + C_2 e^{-2x}$.
> Since $r = 0$ is not a characteristic root ($s = 0$), try $y_p = A x^2 + B x + C$:
> $$y_p' = 2Ax + B, \quad y_p'' = 2A$$
> Substitute into $y_p'' + 3y_p' + 2y_p = x^2 + 3x + 1$:
> $$2A + 3(2Ax + B) + 2(Ax^2 + Bx + C) = 2A x^2 + (6A + 2B)x + (2A + 3B + 2C)$$
> Equate coefficients of $x^2$, $x^1$, and $x^0$:
> $$2A = 1 \implies A = \frac{1}{2}$$
> $$6\left(\frac{1}{2}\right) + 2B = 3 \implies 3 + 2B = 3 \implies B = 0$$
> $$2\left(\frac{1}{2}\right) + 3(0) + 2C = 1 \implies 1 + 2C = 1 \implies C = 0$$
> Thus $y_p = \dfrac{1}{2}x^2$ (matches Choice A in Day 15 Take Home item 5).
>
> **Part (b): Sinusoidal forcing**
> Characteristic equation: $r^2 - r - 2 = (r + 1)(r - 2) = 0 \implies y_c(t) = C_1 e^{-t} + C_2 e^{2t}$.
> Since $\pm 2i$ are not characteristic roots ($s = 0$), try $y_p = A\cos 2t + B\sin 2t$:
> $$y_p' = -2A\sin 2t + 2B\cos 2t, \quad y_p'' = -4A\cos 2t - 4B\sin 2t$$
> Substitute into $y_p'' - y_p' - 2y_p = -20\sin 2t$:
> $$(-6A - 2B)\cos 2t + (2A - 6B)\sin 2t = -20\sin 2t$$
> Equating coefficients: $-6A - 2B = 0 \implies B = -3A$, and $2A - 6(-3A) = 20A = -20 \implies A = -1$, $B = 3$.
>
> > [!success] Answer
> > **(a)** $y(x) = C_1 e^{-x} + C_2 e^{-2x} + \dfrac{1}{2}x^2$.
> > **(b)** $y(t) = C_1 e^{-t} + C_2 e^{2t} + 3\sin 2t - \cos 2t$.

> [!example] Worked Example 5. Duplication rule and nonhomogeneous IVP *(Kohler & Johnson Sec. 3.8, Example 5, p. 162; Day 15 DE 2 Lecture Problems, item 11)*
> **(a)** Find the general solution of $y'' + 2y' + y = 2e^{-t}$ *(Kohler & Johnson Sec. 3.8, Example 5)*.
> **(b)** Solve the IVP $\dfrac{1}{2}\dfrac{d^2 x}{dt^2} + 4\dfrac{dx}{dt} + 8x = 5$ with $x(0) = 1$ and $x'(0) = 0$ *(Day 15 Lecture item 11)*.
>
> **Basis:** Check multiplicity of forcing root in $P(r) = 0$; apply initial conditions to $x = x_c + x_p$.
>
> **Part (a): Multiplicity-2 duplication ($s = 2$)**
> Characteristic equation: $r^2 + 2r + 1 = (r + 1)^2 = 0 \implies r_1 = r_2 = -1$.
> Complementary solution: $y_c(t) = (C_1 + C_2 t)e^{-t}$.
> The forcing $2e^{-t}$ has $\alpha = -1$, which is a root of multiplicity $s = 2$ in $P(r) = 0$.
> Multiply the naive trial $A e^{-t}$ by $t^2$: $y_p(t) = A t^2 e^{-t}$.
> Differentiate:
> $$y_p' = A(2t - t^2)e^{-t}, \quad y_p'' = A(2 - 4t + t^2)e^{-t}$$
> Substitute into $y_p'' + 2y_p' + y_p = 2e^{-t}$:
> $$A\big[(2 - 4t + t^2) + 2(2t - t^2) + t^2\big]e^{-t} = 2A e^{-t} = 2e^{-t} \implies A = 1$$
>
> **Part (b): Nonhomogeneous IVP**
> Multiply $\dfrac{1}{2}x'' + 4x' + 8x = 5$ by 2:
> $$x'' + 8x' + 16x = 10$$
> Characteristic equation: $r^2 + 8r + 16 = (r + 4)^2 = 0 \implies r = -4$ (double root).
> Complementary solution: $x_c(t) = (C_1 + C_2 t)e^{-4t}$.
> For constant forcing $10$, $r = 0$ is not a root, so $x_p = A \implies 16A = 10 \implies A = \dfrac{5}{8}$.
> Complete general solution and derivative:
> $$x(t) = (C_1 + C_2 t)e^{-4t} + \frac{5}{8}$$
> $$x'(t) = (-4C_1 + C_2 - 4C_2 t)e^{-4t}$$
> Impose $x(0) = 1$:
> $$C_1 + \frac{5}{8} = 1 \implies C_1 = \frac{3}{8}$$
> Impose $x'(0) = 0$:
> $$-4\left(\frac{3}{8}\right) + C_2 = 0 \implies C_2 = \frac{3}{2}$$
> (Matches Choice D in Day 15 Lecture item 11.)
>
> > [!success] Answer
> > **(a)** $y(t) = (C_1 + C_2 t)e^{-t} + t^2 e^{-t}$.
> > **(b)** $x(t) = \dfrac{3}{8}e^{-4t} + \dfrac{3}{2}t e^{-4t} + \dfrac{5}{8}$.

## 4. Differential operator ($D$-operator) and inverse operator ($1/f(D)$) methods

### 4.1 Algebra of the differential operator $D$

Write $D = \dfrac{d}{dx}$, $D^2 = \dfrac{d^2}{dx^2}$, and $f(D) = a_n D^n + \dots + a_1 D + a_0$. For **constant coefficients**, differential operators commute and factor just like ordinary polynomials: $(D - r_1)(D - r_2)y = (D - r_2)(D - r_1)y$. (Warning: with *variable* coefficients, $D(x y) \neq x D(y)$, so operators do not commute!)

One identity powers almost every fast operator calculation: the **Exponential Shift Theorem**. By the product rule, $(D - a)[e^{ax} V(x)] = e^{ax} D[V(x)]$, or equivalently $D[e^{ax} V(x)] = e^{ax}(D + a)[V(x)]$. Repeating this $k$ times and summing gives:

$$f(D)\big[e^{ax} V(x)\big] = e^{ax}\,f(D + a)\big[V(x)\big]$$

### 4.2 Inverse operator shortcuts for board exams

Writing $f(D) y = g(x)$ symbolically as $y_p = \dfrac{1}{f(D)}\,g(x)$ lets you compute $y_p$ in a fraction of the time needed for undetermined coefficients. Because we only want *one* particular solution $y_p$, drop every integration constant generated by $1/D = \int (\cdot)\,dx$.

1. **Exponential $g(x) = e^{ax}$:**
   $$\frac{1}{f(D)}\,e^{ax} = \frac{1}{f(a)}\,e^{ax} \quad \text{provided } f(a) \neq 0$$
   If $f(a) = 0$ with multiplicity $s$, factor $f(D) = (D - a)^s h(D)$ with $h(a) \neq 0$; by the exponential shift theorem:
   $$\frac{1}{(D - a)^s h(D)}\,e^{ax} = \frac{e^{ax}}{h(a)}\,\frac{1}{D^s}(1) = \frac{x^s}{s!\,h(a)}\,e^{ax}$$
2. **Sinusoid $g(x) = \sin(ax)$ or $\cos(ax)$:** Because $D^2\sin(ax) = -a^2\sin(ax)$ and $D^2\cos(ax) = -a^2\cos(ax)$, **replace every $D^2$ by $-a^2$** (and $D^4$ by $(-a^2)^2 = a^4$, while leaving any single $D$ untouched):
   $$\frac{1}{f(D^2)}\sin(ax) = \frac{1}{f(-a^2)}\sin(ax) \quad \text{provided } f(-a^2) \neq 0$$
   If a first-order denominator $cD + d$ remains, multiply numerator and denominator by the conjugate $(cD - d)$ so the denominator becomes $c^2 D^2 - d^2 \to -c^2 a^2 - d^2$. If the denominator vanishes ($f(-a^2) = 0$), multiply by $x$ and differentiate $f(D)$: $x\,\dfrac{1}{f'(D)}\sin(ax)$.
3. **Polynomial $g(x) = P_m(x)$ of degree $m$:** Expand $\dfrac{1}{f(D)}$ in **ascending powers of $D$** (using the geometric series $\dfrac{1}{1 + u} = 1 - u + u^2 - \dots$ or polynomial long division), keep terms up to $D^m$, and discard all $D^{m+1}$ and higher terms because $D^{m+1}[P_m(x)] = 0$.
4. **Product $g(x) = e^{ax} V(x)$:** Apply the inverse **Exponential Shift Theorem**:
   $$\frac{1}{f(D)}\big[e^{ax} V(x)\big] = e^{ax}\,\frac{1}{f(D + a)}\,V(x)$$
   Then evaluate $\dfrac{1}{f(D+a)} V(x)$ using Rule 2 or Rule 3.

![[ho-04-inverse-operator-cheatsheet.webp|560]]
*The four inverse-operator $1/f(D)$ shortcut pathways and their zero-denominator fallbacks for constant-coefficient nonhomogeneous ODEs.*

> [!tip] Quick fact
> For a constant right-hand side $g(x) = k = k e^{0x}$, Rule 1 with $a = 0$ immediately gives $y_p = k / a_0$ whenever $a_0 \neq 0$.

> [!example] Worked Example 6. Fast particular solutions by inverse operators *(Day 15 DE 2 Lecture Problems, items 8, 9, and 10)*
> Find the general solution of each equation using $1/f(D)$ shortcuts:
> **(a)** $y'' + 4y' + 4y = 12$ *(Day 15 Lecture item 8)*.
> **(b)** $(D^2 - 4D + 4)y = e^x$ *(Day 15 Lecture item 9)*[^day15-th71].
> **(c)** $(D^4 - 81)y = 27x^3$ *(Day 15 Lecture item 10)*.
> **(d)** $(D^2 - 3D + 2)y = 4e^{2x}$ *(resonant fallback illustration)*.
>
> **Basis:** Characteristic roots for $y_c$; inverse operator Rules 1 and 3 for $y_p$.
>
> **Part (a): Constant forcing**
> $(D + 2)^2 y = 12 \implies y_c = (A + Bx)e^{-2x}$.
> Using $a = 0$ in $f(D) = D^2 + 4D + 4$:
> $$y_p = \frac{1}{0^2 + 4(0) + 4}(12) = \frac{12}{4} = 3$$
> (Matches Choice A in Day 15 Lecture item 8.)
>
> **Part (b): Non-resonant exponential**
> $(D - 2)^2 y = e^x \implies y_c = (C_1 + C_2 x)e^{2x}$.
> Here $a = 1$ and $f(1) = (1 - 2)^2 = 1 \neq 0$:
> $$y_p = \frac{1}{(1 - 2)^2}\,e^x = e^x$$
> (Matches Choice A in Day 15 Lecture item 9.)
>
> **Part (c): Fourth-order polynomial forcing in two lines**
> Characteristic equation: $r^4 - 81 = (r^2 - 9)(r^2 + 9) = 0 \implies r = \pm 3, \pm 3i$.
> Complementary solution: $y_c = C_1 e^{3x} + C_2 e^{-3x} + C_3\cos 3x + C_4\sin 3x$.
> Expand $\dfrac{1}{D^4 - 81}$ in ascending powers of $D$:
> $$y_p = \frac{1}{-81\left(1 - \frac{D^4}{81}\right)}(27x^3) = -\frac{1}{81}\left(1 + \frac{D^4}{81} + \dots\right)(27x^3)$$
> Since $D^4(x^3) = 0$, every term from $D^4$ onward vanishes:
> $$y_p = -\frac{27}{81}x^3 = -\frac{1}{3}x^3$$
> (Matches Choice A in Day 15 Lecture item 10.)
>
> **Part (d): Resonant exponential ($f(a) = 0$)**
> $(D - 1)(D - 2)y = 4e^{2x} \implies y_c = C_1 e^x + C_2 e^{2x}$.
> At $a = 2$, $f(2) = 0$ with multiplicity $s = 1$ and $h(D) = D - 1$, so $h(2) = 1$:
> $$y_p = 4\cdot\frac{x^1}{1!\,(2 - 1)}\,e^{2x} = 4x e^{2x}$$
>
> > [!success] Answer
> > **(a)** $y = (A + Bx)e^{-2x} + 3$.
> > **(b)** $y = (C_1 + C_2 x)e^{2x} + e^x$.
> > **(c)** $y = C_1 e^{3x} + C_2 e^{-3x} + C_3\cos 3x + C_4\sin 3x - \dfrac{1}{3}x^3$.
> > **(d)** $y = C_1 e^x + C_2 e^{2x} + 4x e^{2x}$.


## 5. Method of variation of parameters

### 5.1 Second-order derivation and integral formulas

When $g(x)$ is $\sec x$, $\tan x$, $\ln x$, $e^{x^2}$, or $1/x$, or when the ODE has variable coefficients $p(x)$ and $q(x)$, undetermined coefficients and $1/f(D)$ do not apply. **Variation of parameters** works for *any* continuous $g(x)$ once a fundamental set $\{y_1, y_2\}$ of the homogeneous equation is known *(Kohler & Johnson Sec. 3.9, pp. 168-171)*.

First, **normalize the ODE to monic form** (divide by $a_2(x)$):

$$y'' + p(x)y' + q(x)y = g(x)$$

Just as reduction of order replaced a constant with a function $v(x)$, replace the two constants $C_1, C_2$ in $y_c = C_1 y_1 + C_2 y_2$ with two unknown functions $u_1(x)$ and $u_2(x)$:

$$y_p(x) = u_1(x) y_1(x) + u_2(x) y_2(x)$$

Because we introduced two unknown functions to satisfy one ODE, we have freedom to impose one simplifying constraint. Differentiating gives $y_p' = (u_1 y_1' + u_2 y_2') + (u_1' y_1 + u_2' y_2)$. Imposing the **auxiliary constraint**

$$u_1' y_1 + u_2' y_2 = 0$$

eliminates all second derivatives $u_1'', u_2''$ when we differentiate again: $y_p'' = u_1 y_1'' + u_2 y_2'' + u_1' y_1' + u_2' y_2'$. Substituting $y_p, y_p', y_p''$ into the monic ODE cancels all $u_1$ and $u_2$ terms (since $L[y_1] = L[y_2] = 0$), leaving the $2 \times 2$ linear algebraic system:

$$\begin{cases} u_1' y_1 + u_2' y_2 = 0 \\ u_1' y_1' + u_2' y_2' = g(x) \end{cases}$$

The determinant of this system is precisely the Wronskian $W(x) = y_1 y_2' - y_2 y_1' \neq 0$. Solving by Cramer's rule gives the **second-order variation-of-parameters formulas** *(Kohler & Johnson Sec. 3.9, Eq. (10), p. 170)*:

$$u_1'(x) = \frac{-y_2(x)\,g(x)}{W(x)}, \qquad u_2'(x) = \frac{y_1(x)\,g(x)}{W(x)}$$

$$y_p(x) = -y_1(x)\int \frac{y_2(x)\,g(x)}{W(x)}\,dx + y_2(x)\int \frac{y_1(x)\,g(x)}{W(x)}\,dx$$

> [!warning] The monic-form requirement
> Always divide by $a_2(x)$ **before** plugging $g(x)$ into $u_1'$ and $u_2'$. If the equation is $2y'' + 2y = \sec x$, the right-hand side for Variation of Parameters is $g(x) = \frac{1}{2}\sec x$, not $\sec x$. Forgetting to divide by $a_2(x)$ scales $y_p$ by the wrong factor!

### 5.2 Extension to $n$-th order linear ODEs (Wronskian-Cramer form)

For a monic $n$-th order linear ODE $y^{(n)} + p_{n-1}(x)y^{(n-1)} + \dots + p_0(x)y = g(x)$ with fundamental set $\{y_1, \dots, y_n\}$, set $y_p = \sum_{k=1}^{n} u_k(x) y_k(x)$ and impose $n - 1$ zero-sum auxiliary constraints $\sum_{k=1}^{n} u_k' y_k^{(j)} = 0$ for $j = 0, 1, \dots, n - 2$ *(Kohler & Johnson Sec. 3.13, pp. 202-203)*. The last equation is $\sum_{k=1}^{n} u_k' y_k^{(n-1)} = g(x)$. By Cramer's rule:

$$u_k'(x) = \frac{W_k(x)}{W(x)}, \qquad k = 1, 2, \dots, n$$

where $W(x)$ is the $n \times n$ Wronskian and $W_k(x)$ is formed by replacing column $k$ of $W(x)$ with the column vector $[0, 0, \dots, 0, g(x)]^T$.

![[ho-05-variation-of-parameters-workflow.webp|560]]
*Four-step workflow for Variation of Parameters, with the mandatory monic normalization step before Cramer determinants.*

> [!tip] Quick fact
> Any arbitrary constant of integration produced when integrating $u_k'(x)$ simply adds a multiple of $y_k(x)$ to $y_p$, which is already absorbed into $y_c$. Drop all integration constants during the $u_k$ integrals.

> [!example] Worked Example 7. Second-order variation of parameters *(Kohler & Johnson Sec. 3.9, Example 1, p. 170; standard board problem)*
> Find the general solution of:
> **(a)** $y'' - 2y' + y = e^t \ln t$, $t > 0$ *(Kohler & Johnson Sec. 3.9, Example 1)*.
> **(b)** $y'' + y = \sec x$, $-\pi/2 < x < \pi/2$.
>
> **Basis:** Monic form, fundamental set $\{y_1, y_2\}$, Wronskian $W$, and integration of $u_1', u_2'$.
>
> **Part (a): $y'' - 2y' + y = e^t \ln t$**
> Equation is already monic with $g(t) = e^t \ln t$.
> Characteristic equation: $(r - 1)^2 = 0 \implies y_1(t) = e^t$, $y_2(t) = t e^t$.
> Compute the Wronskian:
> $$W(t) = \begin{vmatrix} e^t & t e^t \\ e^t & (1 + t)e^t \end{vmatrix} = (1 + t)e^{2t} - t e^{2t} = e^{2t}$$
> Compute $u_1'$ and $u_2'$:
> $$u_1'(t) = \frac{-(t e^t)(e^t \ln t)}{e^{2t}} = -t\ln t, \qquad u_2'(t) = \frac{(e^t)(e^t \ln t)}{e^{2t}} = \ln t$$
> Integrate both by parts (dropping integration constants):
> $$u_1(t) = -\int t\ln t\,dt = -\left(\frac{t^2}{2}\ln t - \frac{t^2}{4}\right) = -\frac{t^2}{2}\ln t + \frac{t^2}{4}$$
> $$u_2(t) = \int \ln t\,dt = t\ln t - t$$
> Assemble $y_p = u_1 y_1 + u_2 y_2$:
> $$y_p(t) = \left(-\frac{t^2}{2}\ln t + \frac{t^2}{4}\right)e^t + (t\ln t - t)(t e^t) = \frac{1}{2}t^2 e^t\left(\ln t - \frac{3}{2}\right)$$
>
> **Part (b): $y'' + y = \sec x$**
> Equation is already monic with $g(x) = \sec x$.
> Characteristic equation: $r^2 + 1 = 0 \implies y_1(x) = \cos x$, $y_2(x) = \sin x$.
> Compute the Wronskian:
> $$W(x) = \begin{vmatrix} \cos x & \sin x \\ -\sin x & \cos x \end{vmatrix} = \cos^2 x + \sin^2 x = 1$$
> Compute $u_1'$ and $u_2'$:
> $$u_1'(x) = \frac{-\sin x \sec x}{1} = -\tan x, \qquad u_2'(x) = \frac{\cos x \sec x}{1} = 1$$
> Integrate:
> $$u_1(x) = -\int \tan x\,dx = \ln|\cos x|, \qquad u_2(x) = \int 1\,dx = x$$
> Assemble $y_p$:
> $$y_p(x) = \cos x\ln|\cos x| + x\sin x$$
>
> > [!success] Answer
> > **(a)** $y(t) = (C_1 + C_2 t)e^t + \dfrac{1}{2}t^2 e^t\!\left(\ln t - \dfrac{3}{2}\right)$.
> > **(b)** $y(x) = C_1\cos x + C_2\sin x + \cos x\ln|\cos x| + x\sin x$.

> [!example] Worked Example 8. Third-order variation of parameters *(Kohler & Johnson Sec. 3.13, Example 2, p. 203)*
> Given that $\{y_1, y_2, y_3\} = \{t, t^2, t^3\}$ is a fundamental set for $t^3 y''' - 3t^2 y'' + 6t y' - 6y = 0$ on $t > 0$, find the general solution of
> $$t^3 y''' - 3t^2 y'' + 6t y' - 6y = t, \quad t > 0$$
>
> **Basis:** Normalize to monic form, compute $3 \times 3$ Wronskian $W$ and Cramer determinants $W_1, W_2, W_3$.
>
> **Step 1: Normalize to monic form**
> Divide by $a_3(t) = t^3$:
> $$y''' - \frac{3}{t}y'' + \frac{6}{t^2}y' - \frac{6}{t^3}y = \frac{1}{t^2} \implies g(t) = \frac{1}{t^2}$$
>
> **Step 2: Compute $W(t)$ and $W_1, W_2, W_3$**
> $$W(t) = \begin{vmatrix} t & t^2 & t^3 \\ 1 & 2t & 3t^2 \\ 0 & 2 & 6t \end{vmatrix} = t(12t^2 - 6t^2) - 1(6t^3 - 2t^3) = 6t^3 - 4t^3 = 2t^3$$
> Expanding each $W_k$ along the column $[0, 0, g(t)]^T$:
> $$W_1 = g(t)\begin{vmatrix} t^2 & t^3 \\ 2t & 3t^2 \end{vmatrix} = \frac{1}{t^2}(3t^4 - 2t^4) = t^2 \implies u_1'(t) = \frac{t^2}{2t^3} = \frac{1}{2t}$$
> $$W_2 = -g(t)\begin{vmatrix} t & t^3 \\ 1 & 3t^2 \end{vmatrix} = -\frac{1}{t^2}(3t^3 - t^3) = -2t \implies u_2'(t) = \frac{-2t}{2t^3} = -\frac{1}{t^2}$$
> $$W_3 = g(t)\begin{vmatrix} t & t^2 \\ 1 & 2t \end{vmatrix} = \frac{1}{t^2}(2t^2 - t^2) = 1 \implies u_3'(t) = \frac{1}{2t^3}$$
>
> **Step 3: Integrate and assemble $y_p$**
> $$u_1(t) = \frac{1}{2}\ln t, \qquad u_2(t) = \frac{1}{t}, \qquad u_3(t) = -\frac{1}{4t^2}$$
> $$y_p(t) = \left(\frac{1}{2}\ln t\right)t + \left(\frac{1}{t}\right)t^2 + \left(-\frac{1}{4t^2}\right)t^3 = \frac{1}{2}t\ln t + \frac{3}{4}t$$
> Because $\frac{3}{4}t$ is a constant multiple of $y_1(t) = t$, it merges into $C_1 t$ in the general solution.
>
> > [!success] Answer
> > $y(t) = C_1 t + C_2 t^2 + C_3 t^3 + \dfrac{1}{2}t\ln t$ on $(0, \infty)$.

## 6. Cauchy-Euler (equidimensional) equations and reducible nonlinear higher-order ODEs

### 6.1 Cauchy-Euler equations: $y = x^r$ trial and the $x = e^t$ transformation

Not every variable-coefficient linear ODE requires series methods. A **Cauchy-Euler (equidimensional) equation** pairs each $k$-th derivative with the $k$-th power of the independent variable *(Kohler & Johnson Sec. 8.3, p. 536)*:

$$a_n x^n y^{(n)} + a_{n-1} x^{n-1} y^{(n-1)} + \dots + a_1 x y' + a_0 y = G(x), \quad x > 0$$

For the second-order homogeneous case $a x^2 y'' + b x y' + c y = 0$, every term is **scale-invariant**: differentiating $y = x^r$ lowers the power of $x$ by one while multiplying by $x$ restores it. Substituting $y = x^r$ ($x > 0$), $y' = r x^{r-1}$, and $y'' = r(r - 1)x^{r-2}$ factors out $x^r$ and produces the **indicial (characteristic) equation** *(Kohler & Johnson Sec. 8.3, p. 537)*:

$$a r(r - 1) + b r + c = 0 \iff a r^2 + (b - a)r + c = 0$$

Notice the critical $(b - a)$ shift on the linear term! For a third-order Cauchy-Euler equation $a_3 x^3 y''' + a_2 x^2 y'' + a_1 x y' + a_0 y = 0$, the indicial equation is $a_3 r(r-1)(r-2) + a_2 r(r-1) + a_1 r + a_0 = 0$.

Alternatively, substituting **$x = e^t$** (so $t = \ln x$ for $x > 0$) transforms *every* Cauchy-Euler equation into a **constant-coefficient** linear ODE in $Y(t) = y(e^t)$ *(Kohler & Johnson Sec. 8.3, p. 539)*:

$$x \frac{dy}{dx} = \frac{dY}{dt}, \qquad x^2 \frac{d^2 y}{dx^2} = \frac{d^2 Y}{dt^2} - \frac{dY}{dt}, \qquad x^3 \frac{d^3 y}{dx^3} = \frac{d^3 Y}{dt^3} - 3\frac{d^2 Y}{dt^2} + 2\frac{dY}{dt}$$

Because $x = e^t$ maps $e^{rt} \mapsto x^r$, $t e^{rt} \mapsto x^r \ln x$, and $e^{\alpha t}\cos(\beta t) \mapsto x^\alpha \cos(\beta \ln x)$, all three root cases mirror Section 2 directly (for $x < 0$, replace $x$ with $|x|$):

| Indicial roots of $a r^2 + (b - a)r + c = 0$ | Homogeneous solution $y_c(x)$ on $x > 0$ |
|---|---|
| **Distinct real** $r_1 \neq r_2$ | $C_1 x^{r_1} + C_2 x^{r_2}$ |
| **Repeated real** $r_1 = r_2 = r$ | $(C_1 + C_2 \ln x)\,x^r$ |
| **Complex conjugate** $r = \alpha \pm \beta i$ | $x^\alpha\big[C_1 \cos(\beta\ln x) + C_2 \sin(\beta\ln x)\big]$ |

For a **nonhomogeneous** Cauchy-Euler equation $a x^2 y'' + b x y' + c y = G(x)$, you have two clean paths:
1. Substitute $x = e^t$ so the left-hand side has constant coefficients and $G(x)$ becomes $G(e^t)$; if $G(e^t)$ is a polynomial/exponential/sinusoid in $t$ (for example $G(x) = x + \ln x \mapsto e^t + t$), solve by undetermined coefficients in $t$ and back-substitute $t = \ln x$ *(Kohler & Johnson Sec. 8.3, p. 540)*.
2. Otherwise, normalize to monic form by dividing by $a x^2$ and apply Variation of Parameters (Section 5).

![[ho-06-cauchy-euler-behavior.webp|560]]
*Cauchy-Euler solution behaviors on $t > 0$: distinct real powers, repeated root with $\ln t$ factor, and complex conjugate log-periodic oscillation approaching the singular point $t = 0$.*

> [!tip] Quick fact
> In a Cauchy-Euler equation $a x^2 y'' + b x y' + c y = 0$, the coefficient of $r$ in the indicial equation is **$(b - a)$**, not $b$. Forgetting to subtract $a$ is the number-one mistake on Cauchy-Euler problems.

### 6.2 Reducible nonlinear higher-order ODEs (missing $y$ and missing $x$)

Second-order ODEs that are **nonlinear** (or missing a variable) cannot use characteristic equations, but two classic special forms reduce immediately to first-order ODEs solvable by the methods of [[First-Order ODEs]]:

1. **Direct repeated integration ($y^{(n)} = f(x)$):** Integrate $n$ times with respect to $x$ and add one arbitrary constant per integration.
2. **Type I: Dependent variable $y$ is missing, $F(x, y', y'') = 0$:**
   Set $p = y'$, so $y'' = \dfrac{dp}{dx}$. The equation becomes a first-order ODE $F(x, p, dp/dx) = 0$ in $(x, p)$. Solve for $p(x)$ using [[First-Order ODEs]], then integrate $y(x) = \int p(x)\,dx + C_2$.
3. **Type II: Independent variable $x$ is missing (autonomous second-order), $F(y, y', y'') = 0$:**
   Set $p = y'$. By the chain rule, express $y''$ with $y$ as the new independent variable:
   $$y'' = \frac{dp}{dx} = \frac{dp}{dy}\frac{dy}{dx} = p\frac{dp}{dy}$$
   The equation becomes a first-order ODE $F\!\left(y, p, p\frac{dp}{dy}\right) = 0$ in $(y, p)$. Solve for $p = \frac{dy}{dx}$ as a function of $y$, then separate variables $\frac{dy}{p(y)} = dx$ and integrate.

> [!example] Worked Example 9. Homogeneous and nonhomogeneous Cauchy-Euler equations *(Kohler & Johnson Sec. 8.3, Example 1, p. 538, and Example 2, p. 540)*
> Solve on $t > 0$:
> **(a)** $t^2 y'' - 2t y' + 2y = 0$.
> **(b)** $t^2 y'' + 5t y' + 4y = 0$.
> **(c)** $t^2 y'' + 3t y' + 5y = 0$.
> **(d)** $4t^2 y'' + 8t y' + y = t + \ln t$.
>
> **Basis:** Indicial equation $a r(r-1) + b r + c = 0$ for (a)-(c); substitution $t = e^z$ for (d).
>
> **Part (a): Distinct real roots**
> Indicial equation: $r(r - 1) - 2r + 2 = r^2 - 3r + 2 = (r - 1)(r - 2) = 0 \implies r = 1, 2$.
> Solution: $y(t) = C_1 t + C_2 t^2$.
>
> **Part (b): Repeated real root**
> Indicial equation: $r(r - 1) + 5r + 4 = r^2 + 4r + 4 = (r + 2)^2 = 0 \implies r = -2, -2$.
> Solution: $y(t) = (C_1 + C_2 \ln t)t^{-2}$.
>
> **Part (c): Complex conjugate roots**
> Indicial equation: $r(r - 1) + 3r + 5 = r^2 + 2r + 5 = 0 \implies r = -1 \pm 2i$ ($\alpha = -1, \beta = 2$).
> Solution: $y(t) = t^{-1}\big[C_1\cos(2\ln t) + C_2\sin(2\ln t)\big]$.
>
> **Part (d): Nonhomogeneous Cauchy-Euler via $t = e^z$**
> Let $t = e^z$ ($z = \ln t$) and $Y(z) = y(e^z)$. Using $t y' = Y'$ and $t^2 y'' = Y'' - Y'$:
> $$4(Y'' - Y') + 8Y' + Y = e^z + z \implies 4Y'' + 4Y' + Y = e^z + z$$
> Homogeneous part: $4r^2 + 4r + 1 = (2r + 1)^2 = 0 \implies r = -\frac{1}{2}$ (double), so $Y_c(z) = (C_1 + C_2 z)e^{-z/2}$.
> Particular trial: $Y_p(z) = A e^z + B z + C$ (no duplication):
> $$4(A e^z) + 4(A e^z + B) + (A e^z + B z + C) = 9A e^z + B z + (4B + C) = e^z + z$$
> Matching coefficients: $9A = 1 \implies A = \frac{1}{9}$; $B = 1$; $4(1) + C = 0 \implies C = -4$.
> Back-substitute $z = \ln t$ and $e^z = t$:
> $$y(t) = (C_1 + C_2\ln t)t^{-1/2} + \frac{1}{9}t + \ln t - 4$$
>
> > [!success] Answer
> > **(a)** $y(t) = C_1 t + C_2 t^2$.
> > **(b)** $y(t) = (C_1 + C_2\ln t)t^{-2}$.
> > **(c)** $y(t) = t^{-1}\big[C_1\cos(2\ln t) + C_2\sin(2\ln t)\big]$.
> > **(d)** $y(t) = (C_1 + C_2\ln t)t^{-1/2} + \dfrac{1}{9}t + \ln t - 4$.

> [!example] Worked Example 10. Reducible higher-order ODEs: direct integration, missing $y$, and missing $x$ *(Day 15 DE 2 Take Home Problems, item 8; standard collegiate examples)*
> Solve each second-order equation:
> **(a)** $\dfrac{d^2 y}{dx^2} = 1$, given that $y(x)$ passes through $(0, 2)$ and $(1, 4)$ *(Day 15 Take Home item 8)*.
> **(b)** $x y'' + y' = 4x$ on $x > 0$ (missing $y$).
> **(c)** $y y'' + (y')^2 = 0$ (missing $x$).
>
> **Basis:** Direct integration for (a); $p = y'$ with $y'' = p'$ for (b); $p = y'$ with $y'' = p\,dp/dy$ for (c).
>
> **Part (a): Direct integration with boundary conditions**
> Integrate twice:
> $$y'(x) = x + C_1, \qquad y(x) = \frac{1}{2}x^2 + C_1 x + C_2$$
> Apply $y(0) = 2$: $C_2 = 2$.
> Apply $y(1) = 4$: $\dfrac{1}{2} + C_1 + 2 = 4 \implies C_1 = \dfrac{3}{2}$.
> Thus $y(x) = \dfrac{1}{2}(x^2 + 3x) + 2$ (matches Choice B in Day 15 Take Home item 8).
>
> **Part (b): Missing $y$**
> Set $p = y'$ and $y'' = dp/dx$:
> $$x\frac{dp}{dx} + p = 4x \implies \frac{d}{dx}(x p) = 4x$$
> Integrate: $x p = 2x^2 + C_1 \implies y' = p = 2x + \dfrac{C_1}{x}$.
> Integrate again: $y(x) = x^2 + C_1\ln x + C_2$.
>
> **Part (c): Missing $x$**
> Set $p = y'$ and $y'' = p\dfrac{dp}{dy}$:
> $$y\left(p\frac{dp}{dy}\right) + p^2 = 0 \implies p\left(y\frac{dp}{dy} + p\right) = 0$$
> The factor $p = 0$ gives constant solutions $y = C$. For $p \neq 0$, separate variables:
> $$\frac{dp}{p} = -\frac{dy}{y} \implies \ln|p| = -\ln|y| + k \implies y p = C_1$$
> Replace $p = dy/dx$ and integrate:
> $$y\,dy = C_1\,dx \implies \frac{1}{2}y^2 = C_1 x + C_2 \implies y^2 = 2C_1 x + 2C_2$$
> (Notice that constant solutions $y = C$ are already included by taking $C_1 = 0$.)
>
> > [!success] Answer
> > **(a)** $y(x) = \dfrac{1}{2}(x^2 + 3x) + 2$.
> > **(b)** $y(x) = x^2 + C_1\ln x + C_2$.
> > **(c)** $y^2 = 2C_1 x + 2C_2$ (equivalently $y = \pm\sqrt{2C_1 x + 2C_2}$).

## 7. Self-checks

> [!question]- 1. Two solutions $y_1, y_2$ of $y'' + \dfrac{2}{t}y' + 4y = 0$ satisfy $W(1) = 3$ on $t > 0$. What is $W(2)$ without finding $y_1$ or $y_2$?
> > [!success]- Answer
> > By Abel's identity with $p(t) = 2/t$: $W(t) = W(1)\exp\!\left(-\int_1^t \frac{2}{s}\,ds\right) = 3\,e^{-2\ln t} = \dfrac{3}{t^2}$. Therefore $W(2) = \dfrac{3}{4}$.

> [!question]- 2. Why does the characteristic equation $r^2 + 4r + 4 = 0$ give $(C_1 + C_2 x)e^{-2x}$ instead of $C_1 e^{-2x} + C_2 e^{-2x}$?
> > [!success]- Answer
> > Writing $C_1 e^{-2x} + C_2 e^{-2x} = (C_1 + C_2)e^{-2x}$ merges into a single arbitrary constant because $\{e^{-2x}, e^{-2x}\}$ has Wronskian $W \equiv 0$ (linearly dependent). Reduction of order supplies the second independent solution $y_2 = x e^{-2x}$, which has Wronskian $W(e^{-2x}, x e^{-2x}) = e^{-4x} \neq 0$.

> [!question]- 3. Write the correct undetermined-coefficients trial form (do not solve for coefficients) for $y'' - 4y' + 4y = 3e^{2x} + 5\sin 2x$.
> > [!success]- Answer
> > Here $P(r) = (r - 2)^2 = 0$, so $r = 2$ has multiplicity $2$ and $y_c = (C_1 + C_2 x)e^{2x}$. For $3e^{2x}$, $\alpha = 2$ has multiplicity $s = 2$, so its trial is $A x^2 e^{2x}$. For $5\sin 2x$, $\pm 2i$ are not roots ($s = 0$), so its trial is $B\cos 2x + C\sin 2x$. Total trial: $y_p = A x^2 e^{2x} + B\cos 2x + C\sin 2x$.

> [!question]- 4. A student applies $1/f(D)$ to $(D^2 + 9)y = \cos 3x$ by replacing $D^2 \to -9$ and gets $y_p = \dfrac{1}{0}\cos 3x$. What went wrong, and what is the true $y_p$?
> > [!success]- Answer
> > Because $\pm 3i$ are roots of $D^2 + 9 = 0$, direct substitution gives a zero denominator (resonance). Use the fallback $y_p = x\dfrac{1}{f'(D)}\cos 3x = x\dfrac{1}{2D}\cos 3x = \dfrac{x}{2}\int \cos 3x\,dx = \dfrac{x}{6}\sin 3x$.

> [!question]- 5. In Variation of Parameters for $3y'' + 12y = \csc 2x$, what value of $g(x)$ must be inserted into $u_1' = -y_2 g / W$ and $u_2' = y_1 g / W$?
> > [!success]- Answer
> > Normalize to monic form first by dividing by $3$: $y'' + 4y = \dfrac{1}{3}\csc 2x$. Thus $g(x) = \dfrac{1}{3}\csc 2x$ (not $\csc 2x$).

> [!question]- 6. What is the indicial equation and general solution of $x^2 y'' + x y' + 9y = 0$ on $x > 0$?
> > [!success]- Answer
> > With $a = 1$, $b = 1$, $c = 9$, the indicial equation is $r(r - 1) + r + 9 = r^2 + 9 = 0 \implies r = \pm 3i$ ($\alpha = 0, \beta = 3$). Therefore $y(x) = C_1\cos(3\ln x) + C_2\sin(3\ln x)$.

> [!question]- 7. Why do we write $y'' = p\dfrac{dp}{dy}$ instead of $y'' = \dfrac{dp}{dx}$ when $x$ is missing from a nonlinear ODE $F(y, y', y'') = 0$?
> > [!success]- Answer
> > Because $x$ does not appear in the equation, expressing $y''$ in terms of $y$ and $p = y'$ via the chain rule $y'' = \frac{dp}{dx} = \frac{dp}{dy}\frac{dy}{dx} = p\frac{dp}{dy}$ eliminates $x$ completely and yields a first-order ODE in $(y, p)$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Homogeneous constant-coefficient ODE (2nd order or factored higher order)
- **Spot it:** $a y'' + b y' + c y = 0$ or factored $D$-operator product $P(D)y = 0$ with $0$ on the right-hand side.
- **3-Minute Steps:**
  1. Replace $y^{(k)}$ or $D^k$ with $r^k$ to write $P(r) = 0$.
  2. Factor completely (or use calculator quadratic/cubic solver) and **pool repeated roots across all factors**.
  3. Map each root block: real $r$ (mult. $k$) $\to (C_1 + \dots + C_k x^{k-1})e^{rx}$; complex $\alpha \pm \beta i$ (mult. $k$) $\to e^{\alpha x}[(C_1 + \dots + C_k x^{k-1})\cos\beta x + (D_1 + \dots + D_k x^{k-1})\sin\beta x]$.
- **Traps & conventions:** Never leave $(D^2 + 2D + 1)^3(D^2 + 3D + 2)$ unmerged; $r = -1$ has multiplicity $7$, not $6$ and $1$. Watch for sign flips on $\alpha$ in $r = -b/(2a)$.
- **Sanity check:** Count arbitrary constants: the total must equal the order $n$ of the ODE.

### Pattern 2: Nonhomogeneous constant-coefficient ODE via $1/f(D)$ or Undetermined Coefficients
- **Spot it:** $f(D)y = g(x)$ where $g(x)$ is a constant, polynomial, exponential, sine, cosine, or their product.
- **3-Minute Steps:**
  1. Solve $f(r) = 0$ first to get $y_c$ (often eliminates 2 or 3 MCQ distractors immediately).
  2. For $g(x) = k$, test $a_0 \neq 0 \implies y_p = k/a_0$. For $g(x) = k e^{ax}$, test $f(a) \neq 0 \implies y_p = (k/f(a))e^{ax}$. For $g(x) = P_m(x)$, expand $1/f(D)$ in ascending powers of $D$ up to $D^m$.
  3. If $f(a) = 0$ (duplication of multiplicity $s$), multiply the trial by $x^s$ (or use $y_p = \frac{x^s}{s!\,h(a)}e^{ax}$).
- **Traps & conventions:** Always include *both* $\cos\beta x$ and $\sin\beta x$ when forcing contains either one. Check if $g(x)$ overlaps $y_c$ before computing coefficients.
- **Sanity check:** Plug $y_p$ back into $f(D)y_p$ and confirm it reproduces $g(x)$ identically.

### Pattern 3: Nonhomogeneous IVP ($x(0), x'(0)$ given)
- **Spot it:** Constant-coefficient ODE with $g(t) \neq 0$ plus initial values $x(0)$ and $x'(0)$ (for example Day 15 Lecture item 11).
- **3-Minute Steps:**
  1. Normalize if convenient (e.g., clear leading fraction $\frac{1}{2}$).
  2. Find $x_c(t)$ and $x_p(t)$, then form the **complete** solution $x(t) = x_c(t) + x_p(t)$.
  3. Differentiate $x(t)$ to get $x'(t)$, then substitute $t = 0$ into both $x(0)$ and $x'(0)$ to solve the $2 \times 2$ linear system for $C_1, C_2$.
- **Traps & conventions:** Applying $x(0), x'(0)$ to $x_c$ before adding $x_p$ gives a classic board distractor (like Choice C in Day 15 Lecture item 11).
- **Sanity check:** Evaluate your final MCQ choice at $t = 0$: both $x(0)$ and $x'(0)$ must match the given conditions, and $x(\infty)$ (when roots have negative real parts) must approach $x_p$.

### Pattern 4: Variation of Parameters
- **Spot it:** $g(x)$ contains $\sec x$, $\tan x$, $\csc x$, $\ln x$, or $1/x$, or the ODE has variable coefficients with known $\{y_1, y_2\}$.
- **3-Minute Steps:**
  1. Divide by $a_2(x)$ to enforce **monic form** $y'' + p y' + q y = g(x)$.
  2. Compute $W = y_1 y_2' - y_2 y_1'$.
  3. Integrate $u_1 = -\int (y_2 g / W)\,dx$ and $u_2 = \int (y_1 g / W)\,dx$ (drop constants), then write $y = y_c + u_1 y_1 + u_2 y_2$.
- **Traps & conventions:** Dropping the minus sign on $u_1'$ or forgetting to divide by $a_2(x)$ before setting $g(x)$.
- **Sanity check:** Verify $u_1' y_1 + u_2' y_2 = 0$ and $u_1' y_1' + u_2' y_2' = g(x)$ before integrating.

### Pattern 5: Cauchy-Euler (Equidimensional) Equation
- **Spot it:** Every derivative $y^{(k)}$ is multiplied by $x^k$ (e.g., $a x^2 y'' + b x y' + c y = G(x)$).
- **3-Minute Steps:**
  1. Write the indicial equation $a r(r - 1) + b r + c = a r^2 + (b - a)r + c = 0$.
  2. Map roots to $x^{r_1}, x^{r_2}$ (distinct), $(C_1 + C_2\ln x)x^r$ (repeated), or $x^\alpha[C_1\cos(\beta\ln x) + C_2\sin(\beta\ln x)]$ (complex).
  3. If $G(x) \neq 0$, substitute $x = e^t$ ($t = \ln x$) to convert to constant coefficients, or divide by $a x^2$ and use Variation of Parameters.
- **Traps & conventions:** Using $a r^2 + b r + c = 0$ instead of $a r^2 + (b - a)r + c = 0$.
- **Sanity check:** For $r$ a root, check $a r(r-1) + b r + c = 0$ directly.

### Pattern 6: Reducible Nonlinear Second-Order ODE
- **Spot it:** Nonlinear $y''$ equation where either $y$ is completely absent or $x$ is completely absent.
- **3-Minute Steps:**
  1. Missing $y$: set $p = y'$, $y'' = dp/dx$; solve first-order ODE for $p(x)$; integrate $y = \int p(x)\,dx + C_2$.
  2. Missing $x$: set $p = y'$, $y'' = p\,dp/dy$; solve first-order ODE for $p(y)$; separate $dy/p(y) = dx$ and integrate.
- **Traps & conventions:** Forgetting to check the singular factor $p = 0$ (constant solutions $y = C$) when dividing by $p$ in missing-$x$ equations.
- **Sanity check:** Count two arbitrary constants $C_1, C_2$ in the general solution of any second-order ODE.

## Appendix A. Formula sheet

### Linear theory, Wronskian, and reduction of order
| Relation | Formula | Notes / domain |
|---|---|---|
| Monic $n$-th order linear ODE | $y^{(n)} + p_{n-1}(x)y^{(n-1)} + \dots + p_0(x)y = g(x)$ | Divide by $a_n(x) \neq 0$ first |
| 2nd-order Wronskian | $W(y_1, y_2) = y_1 y_2' - y_2 y_1'$ | Fundamental set iff $W \neq 0$ |
| Abel's identity | $W(x) = W(x_0)\exp\!\left(-\int_{x_0}^{x} p_{n-1}(s)\,ds\right)$ | $p_{n-1}$ from monic form |
| Reduction of order ($n = 2$) | $y_2(x) = y_1(x)\int \dfrac{e^{-\int p(x)\,dx}}{[y_1(x)]^2}\,dx$ | Needs one known $y_1(x) \neq 0$ |

### Constant-coefficient homogeneous ODEs ($P(r) = 0$)
| Root type (multiplicity $k$) | Term in $y_c(x)$ |
|---|---|
| Distinct real $r_1, r_2$ | $C_1 e^{r_1 x} + C_2 e^{r_2 x}$ |
| Repeated real $r$ (mult. $k$) | $(C_1 + C_2 x + \dots + C_k x^{k-1})e^{rx}$ |
| Complex pair $\alpha \pm \beta i$ (mult. $1$) | $e^{\alpha x}(C_1\cos\beta x + C_2\sin\beta x) = R e^{\alpha x}\cos(\beta x - \delta)$ |
| Complex pair $\alpha \pm \beta i$ (mult. $k$) | $e^{\alpha x}\big[(C_1 + \dots + C_k x^{k-1})\cos\beta x + (D_1 + \dots + D_k x^{k-1})\sin\beta x\big]$ |
| Amplitude-phase conversion | $R = \sqrt{A^2 + B^2}$, $\cos\delta = A/R$, $\sin\delta = B/R$ |

### Nonhomogeneous methods ($y = y_c + y_p$)
| Method | Governing formula | Condition |
|---|---|---|
| Exponential shift | $f(D)[e^{ax} V(x)] = e^{ax} f(D+a)[V(x)]$ | Constant coefficients |
| Inverse operator (exp) | $\dfrac{1}{f(D)}e^{ax} = \dfrac{1}{f(a)}e^{ax}$; if mult. $s$: $\dfrac{x^s}{s!\,h(a)}e^{ax}$ | $f(D) = (D-a)^s h(D)$, $h(a) \neq 0$ |
| Inverse operator (trig) | $\dfrac{1}{f(D^2)}\sin(ax) = \dfrac{1}{f(-a^2)}\sin(ax)$ | $f(-a^2) \neq 0$; else $x\frac{1}{f'(D)}\sin(ax)$ |
| Variation of parameters ($n=2$) | $u_1' = -\dfrac{y_2 g}{W}$, $u_2' = \dfrac{y_1 g}{W}$, $y_p = u_1 y_1 + u_2 y_2$ | Monic form $y'' + p y' + q y = g$ |
| Variation of parameters ($n \ge 2$) | $u_k' = \dfrac{W_k}{W}$, $y_p = \sum_{k=1}^{n} u_k y_k$ | Col. $k$ of $W_k$ is $[0,\dots,0,g]^T$ |

### Cauchy-Euler and reducible nonlinear ODEs
| Equation type | Transformation / indicial formula |
|---|---|
| 2nd-order Cauchy-Euler ($a x^2 y'' + b x y' + c y = 0$) | $a r^2 + (b - a)r + c = 0$; $x = e^t \implies x y' = Y',\; x^2 y'' = Y'' - Y'$ |
| 3rd-order Cauchy-Euler | $a_3 r(r-1)(r-2) + a_2 r(r-1) + a_1 r + a_0 = 0$ |
| Missing $y$: $F(x, y', y'') = 0$ | $p = y'$, $y'' = dp/dx$ |
| Missing $x$: $F(y, y', y'') = 0$ | $p = y'$, $y'' = p\,dp/dy$ |

## Appendix B. Board traps

1. **Forgetting to normalize to monic form before Variation of Parameters or Abel's identity.** Both $u_k' = W_k/W$ and $W(x) = W(x_0)\exp(-\int p_{n-1}\,ds)$ require a leading coefficient of $1$. Always divide by $a_n(x)$ first.
2. **Applying initial conditions to $y_c$ before adding $y_p$.** In any nonhomogeneous IVP, $C_1, \dots, C_n$ must be determined from the full solution $y = y_c + y_p$.
3. **Unmerged root multiplicities in factored $D$-operator equations.** In $D^2(D^2+2D+1)^3(D^2+3D+2)y = 0$, the root $r = -1$ appears $6$ times in the middle factor and $1$ time in the last factor, so its total multiplicity is $7$ ($e^{-x}$ through $x^6 e^{-x}$).
4. **Writing $(C_1 + C_2 x)e^{\alpha x}(C_3\cos\beta x + C_4\sin\beta x)$ for a repeated complex pair.** Multiplying two pairs of constants together creates nonlinear products of constants rather than a linear combination of four independent basis functions. The correct form is $e^{\alpha x}[(C_1 + C_2 x)\cos\beta x + (C_3 + C_4 x)\sin\beta x]$.
5. **Omitting $\cos\beta x$ or $\sin\beta x$ in Undetermined Coefficients.** Even when $g(x) = -20\sin 2t$ contains only sine, the trial must include both $A\cos 2t + B\sin 2t$ because $y'$ mixes sine and cosine (unless the ODE has only even-order derivatives).
6. **Forgetting the duplication factor $x^s$ in Undetermined Coefficients.** Whenever the forcing root matches a characteristic root of multiplicity $s$, multiply the *entire* corresponding trial block by $x^s$.
7. **Using Undetermined Coefficients on $\sec x$, $\tan x$, $\ln x$, or $1/x$.** Those functions have no finite constant-coefficient annihilator; switch immediately to Variation of Parameters.
8. **Substituting $D \to -a^2$ instead of $D^2 \to -a^2$ in sinusoidal inverse operators.** Only even powers $D^2$ become $-a^2$; any leftover first power $D$ stays as differentiation or gets rationalized by its conjugate $(cD - d)$.
9. **Using $a r^2 + b r + c = 0$ for Cauchy-Euler equations.** Because $y'' = r(r-1)x^{r-2}$, the indicial equation is $a r^2 + (b - a)r + c = 0$, with $(b - a)$ on the $r$ term.
10. **Applying the $x = e^t$ Cauchy-Euler log terms on $x < 0$ without absolute value.** On $x < 0$, write $\ln|x|$ and $|x|^r$; the origin $x = 0$ is a singular point that splits the domain into $(-\infty, 0)$ and $(0, \infty)$.
11. **Quadrant error in amplitude-phase form.** Computing $\delta = \arctan(B/A)$ fails whenever $A < 0$ (which requires adding $\pi$). Always check the signs of both $\cos\delta = A/R$ and $\sin\delta = B/R$.
12. **Forgetting the minus sign in $u_1' = -y_2 g / W$.** In second-order Variation of Parameters, $u_1'$ carries a negative sign while $u_2'$ carries a positive sign; swapping them flips the sign of the entire particular solution.

## Appendix C. Source index

### Kohler and Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed.)
| Book pages (PDF pages) | Section | Where used in this pack |
|---|---|---|
| pp. 108-114 (PDF pp. 125-131) | Sec. 3.1 Introduction, Theorem 3.1, Example 1 | Section 1.1, Worked Example 1(a) |
| pp. 115-120 (PDF pp. 132-137) | Sec. 3.2 General Solution of Homogeneous Equations, Wronskian, Abel's Theorem | Section 1.2 |
| pp. 121-126 (PDF pp. 138-143) | Sec. 3.3 Constant Coefficient Homogeneous Equations, Example 2 | Section 2.1, 2.2, Worked Example 2(a) |
| pp. 127-131 (PDF pp. 144-148) | Sec. 3.4 Real Repeated Roots; Reduction of Order, Example 2 | Section 1.3, 2.2, Worked Example 1(b) |
| pp. 132-141 (PDF pp. 149-158) | Sec. 3.5 Complex Roots, Example 2, amplitude-phase form | Section 2.2, Worked Example 2(d) |
| pp. 154-157 (PDF pp. 171-174) | Sec. 3.7 General Solution of a Linear Nonhomogeneous Equation | Section 3.1 |
| pp. 158-167 (PDF pp. 175-184) | Sec. 3.8 Method of Undetermined Coefficients, Table 3.1, Examples 3 and 5 | Section 3.2, Worked Examples 4(b) and 5(a) |
| pp. 168-174 (PDF pp. 185-191) | Sec. 3.9 Method of Variation of Parameters, Example 1 | Section 5.1, Worked Example 7(a) |
| pp. 188-194 (PDF pp. 205-211) | Sec. 3.11 Higher Order Linear Homogeneous ODEs, Theorems 3.7-3.9 | Section 1.1, 1.2 |
| pp. 195-200 (PDF pp. 212-217) | Sec. 3.12 Higher Order Homogeneous Constant Coefficient ODEs | Section 2.3 |
| pp. 201-205 (PDF pp. 218-222) | Sec. 3.13 Higher Order Linear Nonhomogeneous ODEs, Example 2 | Section 3.1, 5.2, Worked Example 8 |
| pp. 536-541 (PDF pp. 553-558) | Sec. 8.3 The Euler Equation, Examples 1 and 2 | Section 6.1, Worked Example 9 |
| pp. 142-153, 175-187 | Sec. 3.6 Unforced Vibrations, Sec. 3.10 Forced Vibrations & Resonance | Not used here (filed in [[Applications of Higher-Order ODEs]]) |

### AERC Mathematics Handout, Day 19 (Differential Equations)
| Page | Content | Where used in this pack |
|---|---|---|
| p. 1, p. 2 (Sec. II-IV) | Volume of revolution; separable, homogeneous, exact ODEs | Not used here (covered in [[First-Order ODEs]]) |
| pp. 2-3 (Sec. V) | Homogeneous equation with constant coefficients (three discriminant cases, Problems 2-4) | Section 2.1, 2.2, Worked Example 2(b) |

### Differential Equations 2 Lecture Problems, Day 15
| Items | Content | Where used in this pack |
|---|---|---|
| Items 1-4 | Second-order constant-coefficient homogeneous ODEs | Section 2.2, Worked Example 2(b)-(c) |
| Items 5-7 | Higher-order constant-coefficient homogeneous ODEs (factored & repeated) | Section 2.3, Worked Example 3(a), 3(c), footnotes |
| Items 8-10 | Nonhomogeneous constant-coefficient ODEs ($1/f(D)$ and UC) | Section 4.2, Worked Example 6(a)-(c) |
| Item 11 | Second-order nonhomogeneous IVP | Section 3.2, Worked Example 5(b) |
| Items 12-26 | Growth, cooling, mixing, mechanics, circuits, escape velocity | Not used here (filed in [[Applications of First-Order ODEs]]) |

### Differential Equations 2 Take Home Problems, Day 15
| Items | Content | Where used in this pack |
|---|---|---|
| Items 5, 66, 71, 88, 92 | Nonhomogeneous constant-coefficient ODEs and IVPs | Worked Examples 4(a), 5(b), 6(a)-(c) |
| Items 8 | Second-order BVP $y'' = 1$ | Worked Example 10(a) |
| Items 11, 14, 23, 27, 28, 35, 56, 63, 73, 77, 84, 96, 97 | Homogeneous 2nd- and higher-order constant-coefficient ODEs | Section 2.2, 2.3, Worked Examples 2 and 3 |
| All other items | First-order ODEs and first-order applications | Not used here (filed in [[First-Order ODEs]] and [[Applications of First-Order ODEs]]) |

### Figure inventory
| Figure file | Section | Basis |
|---|---|---|
| `ho-01-method-roadmap.webp` | Section 1 | Drawn from linear/nonlinear classification hierarchy (Roadmap 7.4) |
| `ho-02-characteristic-root-regimes.webp` | Section 2 | Computed from exact analytical curves of all four root regimes |
| `ho-03-superposition-and-duplication.webp` | Section 3 | Computed from Worked Examples 4(b) and 5(a) |
| `ho-04-inverse-operator-cheatsheet.webp` | Section 4 | Drawn from the four $1/f(D)$ shortcut rules and fallbacks |
| `ho-05-variation-of-parameters-workflow.webp` | Section 5 | Drawn from Kohler & Johnson Sec. 3.9 and 3.13 Cramer workflow |
| `ho-06-cauchy-euler-behavior.webp` | Section 6 | Computed from Worked Example 9(a)-(c) analytical curves on $t > 0$ |

[^day15-l7]: Day 15 DE 2 Lecture Problems item 7 prints the equation as $(d^2y/dx^2 + 4\,dy/dx + 5y)^2 = 0$ (an informal notation for the linear operator equation $(D^2 + 4D + 5)^2 y = 0$) and prints Choice A as "$(C_1 + C_2) e^{2x}(C_3 \cos x + C_4 \sin x)$" (and similarly in Take Home item 56 for $(D^2 - 4D + 5)^2 y = 0$). Both the sign of the exponent for $+4D$ (which gives $\alpha = -2$, not $+2$) and the multiplicative grouping of arbitrary constants are incorrect. The correct general solution of $(D^2 + 4D + 5)^2 y = 0$ is $y = e^{-2x}[(C_1 + C_2 x)\cos x + (C_3 + C_4 x)\sin x]$; compare Take Home item 23, which prints the linear structure correctly as $(C_1 + C_2 x)e^x\cos 2x + (C_3 + C_4 x)e^x\sin 2x$. *(Day 15 DE 2 Lecture Problems, item 7; Day 15 DE 2 Take Home Problems, items 23 and 56)*

[^day15-th71]: Day 15 DE 2 Take Home Problems item 71 prints the equation as $(D^2 - 4D + 4)t = e^x$ with choices in $y$; the dependent variable $t$ is a misprint for $y$; compare Day 15 Lecture Problems item 9, which prints $(D^2 - 4D + 4)y = e^x$. Similarly, Day 15 Lecture item 5 omits the plus sign before $2y$ in the second factor, which is printed correctly as $(D^2 + 5D + 4)(2D^2 + 5D + 2)y = 0$ in Take Home item 14. *(Day 15 DE 2 Lecture Problems, items 5 and 9; Day 15 DE 2 Take Home Problems, items 14 and 71)*
