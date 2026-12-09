---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Differential Equations
semester: 2nd Year - 1st Semester
topic: "Differential equations"
subtopic:
  - "Types, order & solution methods"
  - "First-order equations"
concepts:
  - ODE vs PDE classification
  - order, degree, linearity and homogeneity
  - general, particular and singular solutions
  - explicit and implicit solutions
  - elimination of arbitrary constants and family of curves
  - initial value problems (IVPs) and boundary value problems (BVPs)
  - direction fields (slope fields) and isoclines
  - Picard-Lindelof existence and uniqueness theorem
  - autonomous equations, equilibrium solutions, phase lines and stability
  - saddle-node, transcritical and pitchfork bifurcations
sources:
  - "Kohler & Johnson, Elementary Differential Equations with Boundary Value Problems (2nd ed.), Ch. 1 (book pp. 1-14, PDF pp. 18-31), Sec. 2.1 (book pp. 15-18, PDF pp. 32-35), Sec. 2.5 (book pp. 48-51, PDF pp. 65-68), Sec. 2.8 (book pp. 70-73, PDF pp. 87-90)"
  - "Capote & Mandawe, Complete Engineering Mathematics & Sciences, Ch. 9 Differential Equations (book pp. 221-222, PDF p. 122)"
  - "AERC Mathematics Handout, Day 19 (Differential Equations, pp. 1-3: context cross-reference)"
status: unread
board-subject: MESL
tags:
  - differential-equations
  - ode-fundamentals
  - direction-fields
  - existence-and-uniqueness
  - autonomous-odes
  - phase-lines
  - reading-pack
needs:
  - "[[Differentiation Fundamentals and Techniques]]"
  - "[[Foundations of Integration]]"
---

# ODE Fundamentals and Qualitative Analysis

> [!abstract] Overview
> - **Section 1 (Differential equations and classification):** physical origins of differential equations, ODE versus PDE, notation conventions, order, degree (including radical clearing and undefined degree), linearity, and homogeneity (Worked Example 1).
> - **Section 2 (Solutions, verification, and elimination of arbitrary constants):** explicit, implicit, general, particular, and singular solutions, checking candidate functions against an ODE, and forming the differential equation of a family of curves by eliminating essential arbitrary constants (Worked Examples 2 and 3).
> - **Section 3 (Initial value problems, boundary value problems, and existence-uniqueness):** contrasting IVPs and BVPs, the linear existence-uniqueness interval theorem, the Picard-Lindelöf theorem for nonlinear first-order ODEs, finite-time blow-up, and non-uniqueness (Worked Examples 4 and 5).
> - **Section 4 (Direction fields and isoclines):** reading slopes geometrically from $y' = f(t, y)$, sketching slope fields by the method of isoclines, and locating straight-line solutions and nullclines (Worked Example 6).
> - **Section 5 (Autonomous equations, phase lines, stability, and bifurcations):** time-translation invariance, equilibrium solutions, phase-line sign charts, sinks, sources, and semi-stable nodes, logistic dynamics with out-migration, and saddle-node, transcritical, and pitchfork bifurcations (Worked Examples 7 and 8).
> - **Practice and reference tools:** 7 folded self-checks (Section 6), the Board-Exam Solving Guide (Under 3 Minutes), Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index). Full first-order solution techniques belong to [[First-Order ODEs]], first-order physical applications to [[Applications of First-Order ODEs]], higher-order linear methods to [[Higher-Order Linear ODEs]], and Euler or Runge-Kutta schemes to [[Numerical Methods for ODEs]].

**Sources.** Werner E. Kohler and Lee W. Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed., Addison-Wesley), Chapter 1 (book pp. 1-14) and Sections 2.1, 2.5, and 2.8 (book pp. 15-18, 48-51, 70-73), cited by section and book page as *(Kohler & Johnson Sec. 1.2, p. 4)*; Roger S. Capote and Joel A. Mandawe, *Complete Engineering Mathematics & Sciences*, Chapter 9 (book pp. 221-222), cited as *(Capote & Mandawe p. 221)*; and Alcorcon Engineering Review Center (AERC) Mathematics Handout, Day 19 (pp. 1-3), cited for scope context as *(AERC Day 19, pp. 1-3)*. Standard collegiate ODE theory supplies elimination of arbitrary constants, BVP multiplicity examples, phase-line classification, and 1D bifurcation normal forms.

**How to read this pack.** Sections 1 and 2 build the vocabulary and algebraic mechanics tested most frequently on the Philippine ME board exam (classification and elimination of arbitrary constants). Section 3 establishes when an ODE problem has a unique solution and where that solution lives. Sections 4 and 5 develop qualitative tools (direction fields, isoclines, phase lines, and bifurcations) that predict how a system behaves without finding a closed-form formula.

**Assumed background.** Derivative rules, implicit differentiation, and higher-order derivatives from [[Differentiation Fundamentals and Techniques]]; basic antiderivatives and constants of integration from [[Foundations of Integration]]; and partial derivatives $\partial f/\partial y$ for checking uniqueness criteria.

## 1. Differential equations and classification

### 1.1 Why physical laws take the form of differential equations

Physical laws rarely give the state of a system directly as a formula in time. Instead, they state how the **rate of change** of a quantity depends on the current state and the applied inputs *(Kohler & Johnson Sec. 1.1, p. 1)*.

Two elementary models from mechanics and physics illustrate this structure:

1. **Free fall under constant gravity.** Let $y(t)$ be the upward height of a body of mass $m$ above the ground. Newton's second law $ma = F$ with downward weight $-mg$ gives $m y''(t) = -mg$, so
$$y''(t) = -g$$
Integrating twice yields velocity $y'(t) = -gt + C_1$ and height $y(t) = -\frac{1}{2}gt^2 + C_1 t + C_2$, leaving two undetermined constants that require the initial velocity $y'(0) = v_0$ and initial height $y(0) = y_0$ *(Kohler & Johnson Sec. 1.2, pp. 2-3)*.

2. **Radioactive decay.** The instantaneous rate of decay of a radioactive sample $Q(t)$ is proportional to the amount currently present:
$$\frac{dQ}{dt} = -kQ, \quad k > 0$$
Unlike $y'' = -g$, this equation cannot be solved by integrating the right-hand side directly because the unknown function $Q(t)$ appears on the right-hand side. Any function of the form $Q(t) = Ce^{-kt}$ satisfies the relation, and an initial amount $Q(0) = Q_0$ fixes $C = Q_0$ *(Kohler & Johnson Sec. 1.2, pp. 3-5)*.

> [!info] Differential equation
> A **differential equation** is an equation containing one or more derivatives or differentials of an unknown dependent variable with respect to one or more independent variables.
>
> Example: $y'' + \frac{1}{t}y' + t^3 y = 5$ relates $y(t)$ and its first two derivatives.
>
> *(Kohler & Johnson Sec. 1.2, pp. 3-4; Capote & Mandawe p. 221)*

### 1.2 ODE versus PDE and notation conventions

The first classification step counts how many independent variables appear in the equation *(Kohler & Johnson Sec. 1.2, p. 4)*.

> [!info] Ordinary vs. partial differential equation
> - An **ordinary differential equation (ODE)** involves derivatives of one or more dependent variables with respect to a **single** independent variable (typically $t$ or $x$). General implicit form for an $n$-th order ODE: $G(t, y, y', y'', \dots, y^{(n)}) = 0$.
> - A **partial differential equation (PDE)** involves partial derivatives with respect to **two or more** independent variables, such as the one-dimensional wave equation $\frac{\partial^2 u}{\partial x^2} - \frac{\partial^2 u}{\partial t^2} = 0$ where $u = u(x, t)$.
>
> *(Kohler & Johnson Sec. 1.2, p. 4)*

Four derivative notations appear across textbooks and Philippine ME board problems:

| Notation | First derivative | Second derivative | $n$-th derivative | Typical context |
|---|---|---|---|---|
| Leibniz | $\dfrac{dy}{dx}$ | $\dfrac{d^2y}{dx^2}$ | $\dfrac{d^n y}{dx^n}$ | General ODEs, separable and exact forms |
| Lagrange (prime) | $y'$ | $y''$ | $y^{(n)}$ | Compact textbook writing, IVPs |
| Newton (dot) | $\dot{x}$ | $\ddot{x}$ | rarely above $\dddot{x}$ | Time derivatives in mechanics and vibrations |
| Differential form | $M(x,y)\,dx + N(x,y)\,dy = 0$ | N/A | N/A | First-order separable, homogeneous, exact ODEs |

> [!tip] Quick fact
> In Lagrange notation, $y^{(4)}$ with parentheses denotes the **fourth derivative** $\frac{d^4y}{dx^4}$, whereas $y^4$ without parentheses denotes the **fourth power** $(y)^4$.

### 1.3 Order and degree

Once an equation is identified as an ODE, two integer labels describe its derivative structure: **order** and **degree** *(Kohler & Johnson Sec. 1.2, p. 4; Capote & Mandawe pp. 221-222)*.

> [!info] Order of a differential equation
> The **order** of a differential equation is the order of the **highest-order derivative** appearing in the equation.
>
> Example: $(y')^5 + y'' = 3x$ has order $2$ because $y''$ is the highest derivative present, even though $y'$ is raised to the fifth power.
>
> *(Kohler & Johnson Sec. 1.2, p. 4; Capote & Mandawe p. 221)*

> [!info] Degree of a differential equation
> When a differential equation can be written as a **polynomial in all derivatives** (cleared of radicals, fractional exponents, and negative powers on every derivative), its **degree** is the positive integer exponent of the **highest-order derivative** in that polynomial form.[^cm-degree-poly]
>
> If any derivative appears inside a transcendental function (such as $\sin(y')$, $e^{y''}$, or $\ln(y')$) so that no polynomial form in the derivatives exists, the **degree is undefined** (often answered "not defined" on exams).
>
> Example: $\sqrt[3]{y''} = \sqrt{1 + (y')^2}$ becomes $(y'')^2 = \left(1 + (y')^2\right)^3$ after raising both sides to the $6$-th power, so it has order $2$ and degree $2$.
>
> *(Capote & Mandawe p. 222)*

> [!tip] Quick fact
> Radicals or fractional powers on the **independent variable $x$** or **dependent variable $y$** (such as $\sqrt{x}\,y' + y^{1/2} = 0$) do **not** affect the degree, because degree depends only on polynomial structure in the derivatives.

### 1.4 Linearity and homogeneity

Linearity is the single most consequential division in ODE theory. Linear equations obey superposition and admit general closed-form solution methods; nonlinear equations do not *(Kohler & Johnson Sec. 2.1, p. 16; Sec. 2.5, p. 48)*.

> [!info] Linear $n$-th order ODE
> An $n$-th order ODE is **linear** if it can be written in the standard form:
> $$a_n(x)\frac{d^n y}{dx^n} + a_{n-1}(x)\frac{d^{n-1} y}{dx^{n-1}} + \dots + a_1(x)\frac{dy}{dx} + a_0(x)y = g(x)$$
> where the coefficients $a_0(x), a_1(x), \dots, a_n(x)$ and the forcing term $g(x)$ depend **only on the independent variable $x$** (with $a_n(x) \not\equiv 0$).
>
> Equivalently, two conditions must hold simultaneously:
> 1. The dependent variable $y$ and all its derivatives $y', y'', \dots, y^{(n)}$ appear only to the **first power** (degree $1$).
> 2. No products of $y$ with any derivative (like $yy'$ or $y'y''$) and no nonlinear functions of $y$ or its derivatives (like $\sin y$, $e^y$, $y^2$, or $\ln y'$) appear.
>
> If $g(x) \equiv 0$, the linear ODE is **homogeneous**; if $g(x) \not\equiv 0$, it is **nonhomogeneous**.
>
> *(Kohler & Johnson Sec. 2.1, p. 16)*

![[ode-01-classification-decision-tree.webp|540]]
*Figure 1.1. Four-step classification pipeline from ODE/PDE identification through order, degree, and linearity (synthesized from Kohler & Johnson Sec. 1.2, 2.1 and Capote & Mandawe pp. 221-222).*

> [!warning] Two meanings of "homogeneous"
> In differential equations, the word **homogeneous** carries two unrelated meanings depending on context:
> 1. **Linear homogeneous ODE:** a linear equation with zero forcing term, $a_n(x)y^{(n)} + \dots + a_0(x)y = 0$ *(Kohler & Johnson Sec. 2.1, p. 16)*.
> 2. **First-order homogeneous ODE (homogeneous of degree $k$):** a first-order equation $M(x,y)\,dx + N(x,y)\,dy = 0$ where $M(tx, ty) = t^k M(x,y)$ and $N(tx, ty) = t^k N(x,y)$ (covered in [[First-Order ODEs]]).
>
> Always check whether the question refers to a linear ODE or a first-order differential form.

> [!example] Worked Example 1. Classifying six differential equations *(adapted from Kohler & Johnson Sec. 2.1 Ex. 1, p. 16, and standard board items)*
> Classify each equation by type (ODE/PDE), order, degree, and linearity (plus homogeneous/nonhomogeneous if linear):
> (a) $y' = ty^2$
> (b) $(\cos t)y' + e^t y = \sin t$
> (c) $\dfrac{y'}{y} + t^3 = \sin t$
> (d) $\left(1 + (y')^2\right)^{3/2} = k y''$
> (e) $y'' + \sin(y') + y = 0$
> (f) $\dfrac{\partial^2 T}{\partial x^2} + \dfrac{\partial^2 T}{\partial y^2} = 0$
>
> **Basis:** Standard classification definitions (Kohler & Johnson Sec. 1.2, 2.1; Capote & Mandawe pp. 221-222).
>
> **(a) $y' = ty^2$**
> Single independent variable $t$, highest derivative $y'$ (order $1$), polynomial exponent of $y'$ is $1$ (degree $1$).
> The $y^2$ term violates linearity in $y$.
>
> **(b) $(\cos t)y' + e^t y = \sin t$**
> Divide by $\cos t$ (where $\cos t \neq 0$):
> $y' + \frac{e^t}{\cos t}y = \tan t$
> Coefficients depend only on $t$; $y$ and $y'$ are first power; forcing term $\tan t \not\equiv 0$.
>
> **(c) $\frac{y'}{y} + t^3 = \sin t$**
> Multiply both sides by $y$ (for $y \neq 0$):
> $y' + (t^3 - \sin t)y = 0$
> After algebraic rearrangement, $y'$ and $y$ appear linearly with $t$-only coefficients and zero right-hand side.
>
> **(d) $\left(1 + (y')^2\right)^{3/2} = k y''$**
> Clear the $3/2$ fractional exponent by squaring both sides:
> $\left(1 + (y')^2\right)^3 = k^2 (y'')^2$
> Highest derivative is $y''$ (order $2$), and its exponent in polynomial form is $2$ (degree $2$). Because $(y'')^2$ and $(y')^2$ appear, it is nonlinear.
>
> **(e) $y'' + \sin(y') + y = 0$**
> Highest derivative is $y''$ (order $2$).
> Because $y'$ sits inside the transcendental function $\sin(\cdot)$, the equation cannot be written as a polynomial in its derivatives, so the degree is undefined. The $\sin(y')$ term also makes it nonlinear.
>
> **(f) $\frac{\partial^2 T}{\partial x^2} + \frac{\partial^2 T}{\partial y^2} = 0$**
> Two independent variables ($x$ and $y$) give a PDE. Highest partial derivative is second order, exponent $1$, linear and homogeneous (Laplace's equation).
>
> > [!success] Answer
> > - **(a)** ODE, order $1$, degree $1$, nonlinear
> > - **(b)** ODE, order $1$, degree $1$, linear, nonhomogeneous
> > - **(c)** ODE, order $1$, degree $1$, linear, homogeneous (after multiplying by $y$)
> > - **(d)** ODE, order $2$, degree $2$, nonlinear
> > - **(e)** ODE, order $2$, degree undefined, nonlinear
> > - **(f)** PDE, order $2$, degree $1$, linear, homogeneous

Part (c) of Worked Example 1 demonstrates a recurring exam test: an equation can look nonlinear before algebraic clearing, so always test whether multiplying through puts it into standard linear form *(Kohler & Johnson Sec. 2.1, p. 16)*.

## 2. Solutions, verification, and elimination of arbitrary constants

### 2.1 Explicit, implicit, general, particular, and singular solutions

A **solution** of an $n$-th order ODE $G(t, y, y', \dots, y^{(n)}) = 0$ on an open interval $I$ is a function $y = \phi(t)$ that has at least $n$ continuous derivatives on $I$ and reduces the equation to an identity $G(t, \phi(t), \phi'(t), \dots, \phi^{(n)}(t)) = 0$ for every $t \in I$ *(Kohler & Johnson Sec. 1.2, p. 4)*.

- An **explicit solution** isolates the dependent variable as $y = \phi(t)$ (for example, $y = 2e^{-3t} + 2t + 1$).
- An **implicit solution** defines $y$ indirectly via a relation $F(t, y) = C$ (for example, $x^2 + y^2 = C$), where implicit differentiation recovers the ODE.

Solutions are further grouped by how they relate to arbitrary constants:

> [!info] General, particular, and singular solutions
> - **General solution:** a family of solutions of an $n$-th order ODE containing **$n$ independent (essential) arbitrary constants** $C_1, C_2, \dots, C_n$ *(Kohler & Johnson Sec. 1.2, p. 5; Capote & Mandawe p. 221)*.[^cm-general-singular]
> - **Particular solution:** a specific solution obtained from the general solution by assigning fixed numerical values to the arbitrary constants (usually determined by initial or boundary conditions) *(Capote & Mandawe p. 221)*.
> - **Singular solution:** a solution of a nonlinear ODE that **cannot** be obtained from the general solution for any finite choice of the arbitrary constants. Geometrically, a singular solution is often the **envelope** tangent to every curve in the general solution family *(Capote & Mandawe p. 221)*.

> [!tip] Quick fact
> Linear ODEs have **no singular solutions** on any interval where their coefficients are continuous. Singular solutions occur only in nonlinear equations (for example, the Clairaut equation $y = xy' - (y')^2$ has general solution $y = Cx - C^2$ and singular envelope solution $y = x^2/4$).

### 2.2 Verifying a solution and selecting an IVP curve

Verifying a proposed solution does not require solving the ODE. Compute the required derivatives of the candidate function, substitute them into the left-hand side, and confirm that it simplifies identically to the right-hand side *(Kohler & Johnson Sec. 1.2, p. 5)*.

Geometrically, a one-parameter general solution $y = \phi(t, C)$ sweeps out a **family of integral curves** across the $ty$-plane. Imposing an initial condition $y(t_0) = y_0$ selects the single curve from that family passing through the point $(t_0, y_0)$.

![[ode-02-solution-family-ivp.webp|500]]
*Figure 2.1. Integral curves of $y = Ce^{-3t} + 2t + 1$ for $C \in \{-3, -1, 0, 2, 3\}$; the initial condition $y(0) = 3$ selects the curve $C = 2$, and all curves approach the line $y = 2t + 1$ as $t \to \infty$ (redrawn from Kohler & Johnson Fig. 1.2, p. 6).*

> [!example] Worked Example 2. Verifying solutions and solving an IVP *(Kohler & Johnson Sec. 1.2 Ex. 3, p. 5, and Ex. 15, p. 7)*
> (a) Show that $y(t) = Ce^{-3t} + 2t + 1$ satisfies $y' + 3y = 6t + 5$ for any constant $C$, and find the particular solution satisfying $y(0) = 3$.
> (b) For $t > 0$, find all real values of $r$ for which $y(t) = t^r$ is a solution of $t^2 y'' - 2t y' + 2y = 0$.
>
> **Basis:** Direct substitution and differentiation (Kohler & Johnson Sec. 1.2, pp. 5-7).
>
> **Part (a) Verification**
> Differentiate $y(t) = Ce^{-3t} + 2t + 1$:
> $y'(t) = -3Ce^{-3t} + 2$
> Substitute $y$ and $y'$ into $y' + 3y$:
> $y' + 3y = (-3Ce^{-3t} + 2) + 3(Ce^{-3t} + 2t + 1)$
> $y' + 3y = -3Ce^{-3t} + 2 + 3Ce^{-3t} + 6t + 3 = 6t + 5$
> The identity holds for every constant $C$.
>
> **Part (a) Initial condition $y(0) = 3$**
> Evaluate at $t = 0$:
> $y(0) = Ce^{0} + 2(0) + 1 = C + 1 = 3$
> $C = 3 - 1 = 2$
> Particular solution: $y(t) = 2e^{-3t} + 2t + 1$.
>
> **Part (b) Power-law trial $y(t) = t^r$ ($t > 0$)**
> Compute first and second derivatives:
> $y'(t) = r t^{r-1}$
> $y''(t) = r(r - 1)t^{r-2}$
> Substitute into $t^2 y'' - 2t y' + 2y = 0$:
> $t^2 \cdot r(r - 1)t^{r-2} - 2t \cdot r t^{r-1} + 2 t^r = 0$
> Factor out $t^r$ (nonzero since $t > 0$):
> $t^r \left[ r(r - 1) - 2r + 2 \right] = 0$
> $r^2 - 3r + 2 = (r - 1)(r - 2) = 0$
> $r = 1$ or $r = 2$
>
> > [!success] Answer
> > - **(a)** Verified for all $C$; IVP solution is $y(t) = 2e^{-3t} + 2t + 1$
> > - **(b)** $r = 1$ and $r = 2$ (giving solutions $y = t$ and $y = t^2$)

### 2.3 Elimination of arbitrary constants and families of curves

The reverse problem is a staple of the Philippine ME board exam: given a family of curves $F(x, y, C_1, C_2, \dots, C_n) = 0$ containing **$n$ essential arbitrary constants**, find the differential equation of lowest order that has this family as its general solution.

**Why order equals the count of essential constants:** Each differentiation introduces one new equation relating $x, y, y', \dots, y^{(k)}$ to the $n$ constants. Starting with $1$ original equation, differentiating $n$ times produces $n + 1$ equations in the $n$ unknown constants, which is the minimum system needed to eliminate all $n$ constants and leave a single $n$-th order ODE free of constants.

**Standard four-step elimination procedure:**

1. **Combine redundant constants first.** Check whether two or more written constants can be combined into a single constant using algebra, exponent laws, or logarithm laws (for example, $C_1 e^{x + C_2} = (C_1 e^{C_2})e^x = K e^x$ has only **one** essential constant).
2. **Isolate a constant before differentiating** whenever possible. If $F(x, y) = C$ isolates $C$ on one side, one differentiation eliminates $C$ directly because $\frac{d}{dx}(C) = 0$.
3. **For linear combinations of exponentials or sinusoids**, use either sequential differentiation with elimination or the characteristic-root shortcut:
   - $y = C_1 e^{r_1 x} + C_2 e^{r_2 x}$ comes from $(D - r_1)(D - r_2)y = 0$, that is, $y'' - (r_1 + r_2)y' + r_1 r_2 y = 0$.
   - $y = C_1 \cos(\omega x) + C_2 \sin(\omega x)$ comes from $y'' + \omega^2 y = 0$.
   - $y = e^{\alpha x}(C_1 \cos \beta x + C_2 \sin \beta x)$ comes from $y'' - 2\alpha y' + (\alpha^2 + \beta^2)y = 0$.
4. **Verify** that the final ODE contains no arbitrary constants and has order equal to the number of essential constants.

> [!tip] Quick fact
> Common geometric families on the PRC ME board exam:
> - All straight lines in the plane ($y = mx + b$, 2 constants): $y'' = 0$.
> - All circles centered at the origin ($x^2 + y^2 = r^2$, 1 constant): $x\,dx + y\,dy = 0$.
> - All circles of fixed radius $r$ with center on the $x$-axis ($(x - h)^2 + y^2 = r^2$, 1 constant $h$): $y^2(y')^2 + y^2 = r^2$.
> - All circles in the plane ($(x - h)^2 + (y - k)^2 = r^2$, 3 constants): third-order ODE $(1 + (y')^2)y''' - 3y'(y'')^2 = 0$.

> [!example] Worked Example 3. Eliminating arbitrary constants
> Find the lowest-order ODE for each family of curves:
> (a) All circles with centers on the $x$-axis that pass through the origin.
> (b) $y = C_1 e^{2x} + C_2 e^{-x}$.
> (c) $y = C_1 e^{x + C_2}$.
>
> **Basis:** Standard elimination of essential arbitrary constants.
>
> **Part (a) Circles centered on the $x$-axis through $(0, 0)$**
> Center $(a, 0)$ and radius $|a|$ give one essential constant $a$:
> $(x - a)^2 + y^2 = a^2$
> Expand and cancel $a^2$:
> $x^2 - 2ax + y^2 = 0$
> Isolate $2a$ (for $x \neq 0$):
> $\frac{x^2 + y^2}{x} = 2a$
> Differentiate both sides with respect to $x$ using the quotient rule:
> $\frac{x(2x + 2y y') - (x^2 + y^2)(1)}{x^2} = 0$
> Set the numerator to zero and simplify:
> $2x^2 + 2xy y' - x^2 - y^2 = 0$
> $x^2 - y^2 + 2xy \frac{dy}{dx} = 0$
> Multiply by $dx$ for differential form:
> $(x^2 - y^2)\,dx + 2xy\,dy = 0$
>
> **Part (b) Two-parameter exponential family $y = C_1 e^{2x} + C_2 e^{-x}$**
> Two independent constants ($e^{2x}$ and $e^{-x}$ are linearly independent) require order $2$.
> Differentiate once and twice:
> $y' = 2C_1 e^{2x} - C_2 e^{-x}$
> $y'' = 4C_1 e^{2x} + C_2 e^{-x}$
> Add $y$ and $y'$ to eliminate $C_2 e^{-x}$:
> $y' + y = 3C_1 e^{2x}$
> Add $y'$ and $y''$ to eliminate $C_2 e^{-x}$ again:
> $y'' + y' = 6C_1 e^{2x}$
> Substitute $3C_1 e^{2x} = y' + y$ into $y'' + y' = 2(3C_1 e^{2x})$:
> $y'' + y' = 2(y' + y)$
> $y'' - y' - 2y = 0$
> *(Check by characteristic shortcut: roots $r_1 = 2, r_2 = -1$ give $(r - 2)(r + 1) = r^2 - r - 2 = 0$; this matches $y'' - y' - 2y = 0$.)*
>
> **Part (c) Redundant constants $y = C_1 e^{x + C_2}$**
> Rewrite using exponent laws:
> $y = (C_1 e^{C_2}) e^x = K e^x$
> Only **one** essential constant $K = C_1 e^{C_2}$ is present, so the ODE is first order.
> Differentiate once:
> $y' = K e^x = y$
> $y' - y = 0$
>
> > [!success] Answer
> > - **(a)** $(x^2 - y^2)\,dx + 2xy\,dy = 0$ (or $y' = \dfrac{y^2 - x^2}{2xy}$)
> > - **(b)** $y'' - y' - 2y = 0$
> > - **(c)** $y' - y = 0$ (order $1$, since $C_1 e^{C_2}$ combines into one essential constant)

## 3. Initial value problems, boundary value problems, and existence-uniqueness

### 3.1 IVPs versus BVPs

An $n$-th order ODE has $n$ arbitrary constants in its general solution, so fixing a specific solution requires $n$ auxiliary conditions. Where those conditions are specified determines whether the problem is an **IVP** or a **BVP**.

> [!info] Initial Value Problem (IVP) vs. Boundary Value Problem (BVP)
> - **Initial Value Problem (IVP):** an $n$-th order ODE together with $n$ conditions on $y$ and its first $n - 1$ derivatives specified at a **single point** $t = t_0$:
> $$y(t_0) = y_0, \quad y'(t_0) = y_1, \quad \dots, \quad y^{(n-1)}(t_0) = y_{n-1}$$
> - **Boundary Value Problem (BVP):** an ODE of order $n \ge 2$ together with $n$ conditions specified at **two or more distinct points** (such as $x = a$ and $x = b$ along a beam or rod, e.g., $y(a) = y_a$ and $y(b) = y_b$).
>
> *(Kohler & Johnson Sec. 1.2, p. 5)*

| Feature | Initial Value Problem (IVP) | Boundary Value Problem (BVP) |
|---|---|---|
| Minimum ODE order | $n \ge 1$ | $n \ge 2$ |
| Location of conditions | All at one point $t = t_0$ | Split across two or more points $a, b$ |
| Typical engineering setting | Time-evolution systems (motion, cooling, circuits) | Spatial systems (beam deflection, column buckling, steady heat conduction) |
| Existence and uniqueness | Guaranteed locally (and globally for linear ODEs) under continuity | Not guaranteed by continuity alone; can have $0$, $1$, or $\infty$ solutions |

### 3.2 Existence and uniqueness for linear first-order ODEs

Before solving an IVP, two questions matter: **Does a solution exist?** and **Is it the only solution?** For first-order linear ODEs written in standard form $y' + p(t)y = g(t)$, the answer is global across the entire continuity interval *(Kohler & Johnson Sec. 2.1, p. 17)*.

> [!info] Existence and Uniqueness Theorem for Linear First-Order ODEs (Theorem 2.1)
> Let $p(t)$ and $g(t)$ be continuous on an open interval $(a, b)$, and let $t_0 \in (a, b)$. Then the initial value problem
> $$y' + p(t)y = g(t), \qquad y(t_0) = y_0$$
> has a **unique solution** defined on the **entire** interval $(a, b)$.
>
> *(Kohler & Johnson Sec. 2.1, Theorem 2.1, p. 17)*

> [!tip] Quick fact
> To find the **largest guaranteed interval** for a linear first-order IVP:
> 1. Divide by the leading coefficient $a_1(t)$ to get standard form $y' + p(t)y = g(t)$.
> 2. List all discontinuities of $p(t)$ and $g(t)$ (including zeros of $a_1(t)$ and domain boundaries of $\ln$, $\sqrt{\cdot}$, or $\tan$).
> 3. Pick the single open interval $(a, b)$ between consecutive discontinuities that **contains $t_0$**.

### 3.3 Picard-Lindelöf Existence and Uniqueness Theorem (nonlinear first-order ODEs)

Nonlinear ODEs of the form $y' = f(t, y)$ do not generally survive across the full continuity domain of $f$. Solutions can escape to infinity in finite time, or multiple solutions can branch out from the same initial point if $\partial f / \partial y$ blows up *(Kohler & Johnson Sec. 2.5, pp. 49-50)*.

> [!info] Picard-Lindelöf Existence and Uniqueness Theorem (Theorem 2.2)
> Let $R$ be an open rectangle $a < t < b$, $\alpha < y < \beta$ containing the initial point $(t_0, y_0)$.
> 1. **Existence (Peano):** If $f(t, y)$ is continuous on $R$, then the IVP $y' = f(t, y)$, $y(t_0) = y_0$ has **at least one** solution on some open subinterval $(c, d) \subseteq (a, b)$ containing $t_0$.
> 2. **Uniqueness (Picard-Lindelöf):** If **both** $f(t, y)$ and $\dfrac{\partial f}{\partial y}(t, y)$ are continuous on $R$, then there exists a **unique** solution on some open subinterval $(c, d) \subseteq (a, b)$ containing $t_0$.
>
> *(Kohler & Johnson Sec. 2.5, Theorem 2.2, p. 49)*

Two geometric consequences separate nonlinear theory from linear theory *(Kohler & Johnson Sec. 2.5, p. 50)*:

1. **Local interval only (finite-time blow-up).** Even when $f(t, y)$ and $\partial f/\partial y$ are continuous on the entire $ty$-plane (such as $f(t, y) = y^2$), the theorem guarantees a unique solution only on a local subinterval $(c, d)$ around $t_0$. A nonlinear solution can hit a vertical asymptote at a finite time that depends on the initial value $y_0$.
2. **No crossing of integral curves.** Where both $f$ and $\partial f/\partial y$ are continuous, two distinct solution curves can **never intersect or touch**, because any shared point $(t_0, y_0)$ would violate uniqueness.

![[ode-03-picard-rectangle-and-blowup.webp|560]]
*Figure 3.1. (a) Open rectangle $R$ containing $(t_0, y_0)$ and guaranteed local interval $(c, d)$ of Picard-Lindelöf (redrawn from Kohler & Johnson Fig. 2.8, p. 49); (b) finite-time blow-up of $y' = y^2, y(0) = 2$ at $t = 1/2$ contrasted with non-unique branching of $y' = 3y^{2/3}, y(0) = 0$ where $\partial f/\partial y = 2y^{-1/3}$ is undefined at $y = 0$.*

> [!example] Worked Example 4. Guaranteed existence intervals, nonlinear blow-up, and non-uniqueness *(Part (a) from Kohler & Johnson Sec. 2.1 Ex. 2, p. 17)*
> (a) Find the largest open interval $(a, b)$ on which Theorem 2.1 guarantees a unique solution to
> $$y' + \frac{1}{t(t + 2)}y = \frac{1}{t - 5}, \qquad y(3) = 1$$
> (b) Verify that $y(t) = \dfrac{2}{1 - 2t}$ solves the nonlinear IVP $y' = y^2$, $y(0) = 2$, and determine its actual maximal interval of existence.
> (c) Check the Picard-Lindelöf hypotheses at $(0, 0)$ for $y' = 3y^{2/3}$, $y(0) = 0$, and exhibit two distinct solutions.
>
> **Basis:** Theorems 2.1 and 2.2 (Kohler & Johnson pp. 17, 49-50).
>
> **Part (a) Linear guaranteed interval**
> The equation is already in standard form with $p(t) = \frac{1}{t(t+2)}$ and $g(t) = \frac{1}{t-5}$.
> Discontinuities of $p(t)$: $t = -2$ and $t = 0$.
> Discontinuity of $g(t)$: $t = 5$.
> These three points partition the real line into $(-\infty, -2)$, $(-2, 0)$, $(0, 5)$, and $(5, \infty)$.
> The initial time $t_0 = 3$ lies in $(0, 5)$.
>
> **Part (b) Nonlinear finite-time blow-up**
> Check $f(t, y) = y^2$ and $\frac{\partial f}{\partial y} = 2y$: both are continuous everywhere in $\mathbb{R}^2$, so a unique local solution exists around $t_0 = 0$.
> Differentiate $y(t) = 2(1 - 2t)^{-1}$:
> $y'(t) = 2(-1)(1 - 2t)^{-2}(-2) = \frac{4}{(1 - 2t)^2} = \left(\frac{2}{1 - 2t}\right)^2 = y^2$
> Check initial condition: $y(0) = \frac{2}{1 - 0} = 2$.
> Vertical asymptote occurs at $1 - 2t = 0 \implies t = \frac{1}{2}$.
> Since $t_0 = 0 < \frac{1}{2}$, the maximal open interval containing $t_0 = 0$ is $(-\infty, \frac{1}{2})$.
>
> **Part (c) Failure of uniqueness**
> Here $f(t, y) = 3y^{2/3}$ is continuous everywhere on $\mathbb{R}^2$, so at least one solution exists.
> Compute the partial derivative:
> $\frac{\partial f}{\partial y} = 3 \cdot \frac{2}{3} y^{-1/3} = \frac{2}{y^{1/3}}$
> At $y = 0$, $\frac{\partial f}{\partial y}$ is undefined (infinite), so the uniqueness condition fails at $(0, 0)$.
> Two distinct solutions passing through $(0, 0)$:
> 1. $y_1(t) = 0$ gives $y_1' = 0 = 3(0)^{2/3}$ and $y_1(0) = 0$.
> 2. $y_2(t) = t^3$ gives $y_2' = 3t^2 = 3(t^3)^{2/3}$ and $y_2(0) = 0$.
> *(In fact, infinitely many piecewise solutions stay at $0$ until any time $c \ge 0$ and then follow $(t - c)^3$.)*
>
> > [!success] Answer
> > - **(a)** Largest guaranteed interval is $(0, 5)$
> > - **(b)** Verified; maximal interval of existence is $(-\infty, 1/2)$ despite $f$ being smooth everywhere
> > - **(c)** $f$ is continuous (existence holds) but $\partial f/\partial y = 2y^{-1/3}$ is undefined at $y = 0$ (uniqueness fails); both $y = 0$ and $y = t^3$ solve the IVP

> [!example] Worked Example 5. Why BVPs can have one, zero, or infinitely many solutions
> The general solution of $y'' + 4y = 0$ is $y(x) = C_1 \cos(2x) + C_2 \sin(2x)$. Solve each boundary value problem:
> (a) $y(0) = 1,\; y(\pi/4) = 3$
> (b) $y(0) = 1,\; y(\pi/2) = 0$
> (c) $y(0) = 0,\; y(\pi/2) = 0$
>
> **Basis:** Direct substitution of boundary values into the verified general solution ($y'' = -4C_1\cos 2x - 4C_2\sin 2x = -4y$).
>
> **Part (a) $y(0) = 1,\; y(\pi/4) = 3$**
> At $x = 0$: $C_1 \cos 0 + C_2 \sin 0 = C_1 = 1$.
> At $x = \pi/4$: $C_1 \cos(\pi/2) + C_2 \sin(\pi/2) = C_2 = 3$.
> Both constants are uniquely determined.
>
> **Part (b) $y(0) = 1,\; y(\pi/2) = 0$**
> At $x = 0$: $C_1 = 1$.
> At $x = \pi/2$: $C_1 \cos(\pi) + C_2 \sin(\pi) = -C_1 = 0 \implies C_1 = 0$.
> Since $C_1$ cannot equal both $1$ and $0$, the system is inconsistent.
>
> **Part (c) $y(0) = 0,\; y(\pi/2) = 0$**
> At $x = 0$: $C_1 = 0$.
> At $x = \pi/2$: $-C_1 = 0$ (automatically satisfied for every $C_2$).
> Thus $C_2$ remains completely arbitrary.
>
> > [!success] Answer
> > - **(a)** Unique solution: $y(x) = \cos(2x) + 3\sin(2x)$
> > - **(b)** No solution (boundary conditions are contradictory)
> > - **(c)** Infinitely many solutions: $y(x) = C_2 \sin(2x)$ for any real $C_2$

Case (c) of Worked Example 5 is the mathematical basis of **Euler column buckling** and **vibration mode shapes** in mechanical engineering: nontrivial solutions exist only at discrete critical lengths or eigenvalues.

## 4. Direction fields and isoclines

### 4.1 Geometric meaning of a first-order ODE

Most nonlinear first-order ODEs $y' = f(t, y)$ have no closed-form elementary antiderivative. Even without an algebraic formula, the equation itself specifies the **exact tangent slope** $m = f(t, y)$ of any solution curve passing through every point $(t, y)$ in the plane *(Kohler & Johnson Sec. 1.3, pp. 8-9)*.

> [!info] Direction field (slope field)
> A **direction field** (or **slope field**) for the first-order ODE $y' = f(t, y)$ is a plot in the $ty$-plane that draws a short line segment (lineal element) of slope $m = f(t, y)$ centered at each grid point $(t, y)$. Any integral curve $y(t)$ must stay tangent to these segments everywhere along its path.
>
> *(Kohler & Johnson Sec. 1.3, pp. 8-9)*

When reading a direction field on a test or in software, check four quick geometric features:
1. **Slopes depend only on $y$ (constant along horizontal lines):** the ODE is **autonomous**, $y' = f(y)$.
2. **Slopes depend only on $t$ (constant along vertical lines):** the ODE is a direct antiderivative problem, $y' = f(t)$.
3. **Horizontal segments ($y' = 0$):** points on the **nullcline** $f(t, y) = 0$, where solution curves have horizontal tangents (local extrema or inflection points, or equilibrium lines if the nullcline is horizontal).
4. **Concavity:** differentiating $y' = f(t, y)$ implicitly with respect to $t$ gives the chain-rule concavity formula:
$$y'' = \frac{\partial f}{\partial t} + \frac{\partial f}{\partial y} \cdot f(t, y)$$
Curves bend upward where $y'' > 0$ and downward where $y'' < 0$.

### 4.2 The method of isoclines

Drawing a direction field by hand at dozens of random points is tedious. Grouping points that share the same slope cuts the work drastically *(Kohler & Johnson Sec. 1.3, pp. 9-10)*.

> [!info] Isocline
> An **isocline** (Greek for "equal slope") of the ODE $y' = f(t, y)$ is the level curve defined by setting the slope equal to a constant $c$:
> $$f(t, y) = c$$
> Every direction-field segment placed along the curve $f(t, y) = c$ is drawn with the same slope $c$. The special isocline $c = 0$ is the **nullcline**.
>
> *(Kohler & Johnson Sec. 1.3, pp. 9-10)*

> [!tip] Quick fact
> An isocline $f(t, y) = c$ is **usually not a solution curve**. It becomes an exact solution curve only when the curve's own geometric slope $\frac{dy}{dt}$ equals $c$ at every point along it (for example, a horizontal line $y = \beta$ where $c = 0$, or a straight line $y = ct + b$ whose slope matches its isocline constant $c$).

![[ode-04-direction-field-isoclines.webp|560]]
*Figure 4.1. (a) Isoclines $y = t + c$ with constant-slope segments for $y' = y - t$; (b) full direction field with the exact linear solution $y = t + 1$ and integral curves through $(-1, 1/2)$ and $(-1, -1/2)$ (redrawn from Kohler & Johnson Fig. 1.5, p. 10).*

> [!example] Worked Example 6. Direction field, isoclines, and linear solution of $y' = y - t$ *(Kohler & Johnson Sec. 1.3 Ex. 2, p. 10)*
> Consider the first-order ODE $y' = y - t$ on the square $-2 \le t \le 2$, $-2 \le y \le 2$.
> (a) Find the equation of the isoclines for $c = -2, -1, 0, 1, 2, 3$.
> (b) Identify which isocline is itself an exact solution curve of the ODE.
> (c) Using the verified general solution $y(t) = Ce^t + t + 1$, determine the exact solutions passing through $(-1, 1/2)$ and $(-1, -1/2)$, and describe how $y = t + 1$ separates them.
>
> **Basis:** Method of isoclines (Kohler & Johnson Sec. 1.3, p. 10).
>
> **Part (a) Isocline equations**
> Set $f(t, y) = c$:
> $y - t = c \implies y = t + c$
> Each isocline is a straight line of slope $1$ and $y$-intercept $c$.
> Along $y = t + 0$ (the nullcline), tick marks are horizontal ($m = 0$); along $y = t + 1$, tick marks have slope $m = 1$; along $y = t - 1$, tick marks have slope $m = -1$.
>
> **Part (b) Identifying the exact linear solution**
> Every isocline $y = t + c$ has geometric slope $\frac{dy}{dt} = 1$.
> For an isocline to be a solution curve, its geometric slope must match its prescribed slope $c$:
> $c = 1 \implies y = t + 1$
> Check: if $y = t + 1$, then $y' = 1$ and $y - t = (t + 1) - t = 1$, so $y' = y - t$ holds identically.
>
> **Part (c) Specific integral curves and separation behavior**
> Check general solution $y = Ce^t + t + 1$: $y' = Ce^t + 1 = (Ce^t + t + 1) - t = y - t$.
> Curve 1 through $(-1, 1/2)$:
> $\frac{1}{2} = Ce^{-1} + (-1) + 1 = Ce^{-1} \implies C = \frac{e}{2} \approx 1.3591$
> $y_1(t) = \frac{e}{2}e^t + t + 1 = \frac{1}{2}e^{t+1} + t + 1$
> Curve 2 through $(-1, -1/2)$:
> $-\frac{1}{2} = Ce^{-1} + (-1) + 1 = Ce^{-1} \implies C = -\frac{e}{2} \approx -1.3591$
> $y_2(t) = -\frac{e}{2}e^t + t + 1 = -\frac{1}{2}e^{t+1} + t + 1$
> By uniqueness, no solution can cross $y = t + 1$. Curves starting above $y = t + 1$ (like $y_1$, with $C > 0$) diverge upward to $+\infty$ as $t \to \infty$; curves starting below $y = t + 1$ (like $y_2$, with $C < 0$) turn around at the nullcline $y = t$ and diverge downward to $-\infty$.
>
> > [!success] Answer
> > - **(a)** Isoclines are parallel lines $y = t + c$ for $c \in \{-2, -1, 0, 1, 2, 3\}$
> > - **(b)** Exact linear solution is $y = t + 1$ (where isocline slope $1$ equals $c = 1$)
> > - **(c)** $y_1(t) = \frac{1}{2}e^{t+1} + t + 1$ (diverges to $+\infty$) and $y_2(t) = -\frac{1}{2}e^{t+1} + t + 1$ (diverges to $-\infty$); $y = t + 1$ is an unstable separatrix

## 5. Autonomous equations, phase lines, stability, and bifurcations

### 5.1 Autonomous ODEs and time-translation invariance

When a physical law does not change with clock time, its governing first-order ODE contains no explicit $t$ on the right-hand side *(Kohler & Johnson Sec. 1.3, p. 11; Sec. 2.5, pp. 50-51)*.

> [!info] Autonomous differential equation
> A first-order ODE is **autonomous** if it has the form:
> $$\frac{dy}{dt} = f(y)$$
> where the right-hand side depends only on the dependent variable $y$ (not explicitly on $t$).
>
> **Geometric properties:**
> 1. Every horizontal line $y = b$ is an isocline of slope $f(b)$.
> 2. **Time-translation invariance (Theorem 2.3):** If $y_1(t)$ solves $y' = f(y)$ with $y_1(0) = y_0$, then the shifted curve $y_2(t) = y_1(t - t_0)$ is the unique solution with $y_2(t_0) = y_0$. Shifting any integral curve horizontally produces another valid integral curve.
>
> *(Kohler & Johnson Sec. 1.3, p. 11; Sec. 2.5, Theorem 2.3, p. 51)*

### 5.2 Equilibrium solutions, phase lines, and stability

Because slopes depend only on $y$, the entire qualitative dynamics of $y' = f(y)$ reduces to a single vertical axis called the **phase line**.

> [!info] Equilibrium solution (critical point)
> A real number $y^*$ satisfying $f(y^*) = 0$ defines a constant solution $y(t) \equiv y^*$ of $y' = f(y)$, called an **equilibrium solution** (or **critical point** or **stationary solution**).
>
> *(Kohler & Johnson Sec. 1.3, p. 12)*

**Constructing a phase line and classifying stability:**
1. Solve $f(y) = 0$ to find all equilibria $y_1^* < y_2^* < \dots < y_k^*$ and mark them on a vertical $y$-axis.
2. Test the sign of $f(y)$ in each open interval between consecutive equilibria:
   - Where $f(y) > 0$, $y(t)$ is increasing (draw an **upward** arrow $\uparrow$).
   - Where $f(y) < 0$, $y(t)$ is decreasing (draw a **downward** arrow $\downarrow$).
3. Classify each equilibrium $y^*$ by the arrows immediately above and below it:

| Equilibrium type | Sign of $f(y)$ below $y^*$ | Sign of $f(y)$ above $y^*$ | Phase-line arrows | Derivative test (when $f'(y^*) \neq 0$) | Long-term behavior near $y^*$ |
|---|---|---|---|---|---|
| **Asymptotically stable (sink / attractor)** | $+$ ($\uparrow$) | $-$ ($\downarrow$) | Point **toward** $y^*$ from both sides | $f'(y^*) < 0$ | Nearby solutions converge to $y^*$ as $t \to \infty$ |
| **Unstable (source / repeller)** | $-$ ($\downarrow$) | $+$ ($\uparrow$) | Point **away** from $y^*$ on both sides | $f'(y^*) > 0$ | Nearby solutions move away from $y^*$ as $t \to \infty$ |
| **Semi-stable (node / shunt)** | Same sign on both sides ($+,+$ or $-,-$) | Same sign on both sides | Point **toward** on one side, **away** on the other | $f'(y^*) = 0$ (even-multiplicity root; test signs directly) | Converges from one side, diverges from the other |

> [!tip] Quick fact
> When $f'(y^*) = 0$, the derivative test is **inconclusive**. Always check the sign of $f(y)$ immediately below and above $y^*$:
> - Odd multiplicity root (e.g., $f(y) = -(y-1)^3$): sign changes, so it is a sink or source.
> - Even multiplicity root (e.g., $f(y) = (y-2)^2$): sign stays the same, so it is **semi-stable (node)**.

> [!note] Concavity of autonomous solutions
> For $y' = f(y)$, the chain rule gives $y'' = f'(y) y' = f'(y) f(y)$. Therefore, inflection points of solution curves occur along horizontal lines where $f'(y) = 0$ (the local extrema of $f(y)$ between equilibria).

![[ode-05-autonomous-phase-line.webp|560]]
*Figure 5.1. Qualitative analysis of $y' = y(y - 2)^2(3 - y)$: (a) rate function $f(y)$ showing sign regions; (b) vertical phase line with source at $y = 0$, semi-stable node at $y = 2$, and sink at $y = 3$; (c) numerical trajectories in the $ty$-plane.*

> [!example] Worked Example 7. Complete phase-line analysis of an autonomous ODE
> Consider the autonomous ODE $y' = y(y - 2)^2(3 - y)$.
> (a) Find all equilibrium solutions and classify each as a sink, source, or semi-stable node.
> (b) Without solving the ODE, determine $\lim_{t \to \infty} y(t)$ for initial values $y(0) = -0.5$, $y(0) = 1$, $y(0) = 2.5$, and $y(0) = 4$.
>
> **Basis:** Phase-line sign chart and uniqueness (non-crossing of equilibria).
>
> **Part (a) Equilibria and sign chart**
> Set $f(y) = y(y - 2)^2(3 - y) = 0$:
> Equilibria: $y^* = 0$, $y^* = 2$ (multiplicity $2$), and $y^* = 3$.
> Test signs in each open interval:
> - For $y < 0$ (test $y = -1$): $f(-1) = (-1)(-3)^2(4) = -36 < 0$ ($\downarrow$).
> - For $0 < y < 2$ (test $y = 1$): $f(1) = (1)(-1)^2(2) = +2 > 0$ ($\uparrow$).
> - For $2 < y < 3$ (test $y = 2.5$): $f(2.5) = (2.5)(0.5)^2(0.5) = +0.3125 > 0$ ($\uparrow$).
> - For $y > 3$ (test $y = 4$): $f(4) = (4)(2)^2(-1) = -16 < 0$ ($\downarrow$).
>
> Verify with derivative $f'(y)$:
> - At $y^* = 0$: arrows go $\downarrow$ below and $\uparrow$ above ($f'(0) = 12 > 0$) $\implies$ **unstable (source)**.
> - At $y^* = 2$: arrows go $\uparrow$ below and $\uparrow$ above ($f'(2) = 0$, even multiplicity) $\implies$ **semi-stable (node)**.
> - At $y^* = 3$: arrows go $\uparrow$ below and $\downarrow$ above ($f'(3) = -3 < 0$) $\implies$ **asymptotically stable (sink)**.
>
> **Part (b) Long-term limits by uniqueness**
> Because $f(y)$ is a polynomial, $f$ and $f'$ are continuous everywhere, so integral curves cannot cross the horizontal equilibrium lines $y = 0, 2, 3$.
> - $y(0) = -0.5 < 0$: $y' < 0$ with no lower equilibrium, so $y(t) \to -\infty$ (in finite time, since $f(y) \sim -y^4$).
> - $y(0) = 1 \in (0, 2)$: $y' > 0$ and bounded above by $y = 2$, so $\lim_{t \to \infty} y(t) = 2$.
> - $y(0) = 2.5 \in (2, 3)$: $y' > 0$ and bounded above by $y = 3$, so $\lim_{t \to \infty} y(t) = 3$.
> - $y(0) = 4 > 3$: $y' < 0$ and bounded below by $y = 3$, so $\lim_{t \to \infty} y(t) = 3$.
>
> > [!success] Answer
> > - **(a)** $y^* = 0$ is a source (unstable); $y^* = 2$ is a semi-stable node; $y^* = 3$ is a sink (asymptotically stable)
> > - **(b)** Limits as $t \to \infty$: $-\infty$ (for $y_0 = -0.5$), $2$ (for $y_0 = 1$), $3$ (for $y_0 = 2.5$), and $3$ (for $y_0 = 4$)

### 5.3 Bifurcation basics

Engineering models contain adjustable physical parameters (harvesting rate, load, damping, gain). Writing the autonomous ODE as $y' = f(y, \mu)$ where $\mu$ is a real control parameter, a **bifurcation** occurs at a critical value $\mu = \mu_c$ where the **number or stability** of equilibrium solutions changes qualitatively.

A **bifurcation diagram** plots the equilibrium values $y^*$ on the vertical axis against the parameter $\mu$ on the horizontal axis, using **solid curves** for stable equilibria (sinks) and **dashed curves** for unstable equilibria (sources). Three canonical one-dimensional bifurcations govern nearly all elementary applications:

| Bifurcation type | Normal form | Equilibria for $\mu < 0$ | Equilibria for $\mu > 0$ | Qualitative transition at $\mu_c = 0$ |
|---|---|---|---|---|
| **Saddle-node (fold)** | $y' = \mu - y^2$ | None | Two: $y^* = +\sqrt{\mu}$ (sink), $y^* = -\sqrt{\mu}$ (source) | Creation or annihilation of a sink-source pair |
| **Transcritical** | $y' = \mu y - y^2$ | $y^* = 0$ (sink), $y^* = \mu$ (source) | $y^* = 0$ (source), $y^* = \mu$ (sink) | Two equilibria collide and **exchange stability** |
| **Supercritical pitchfork** | $y' = \mu y - y^3$ | $y^* = 0$ (sink) | $y^* = 0$ (source), $y^* = \pm\sqrt{\mu}$ (two sinks) | One sink splits into a source flanked by two symmetric sinks |
| **Subcritical pitchfork** | $y' = \mu y + y^3$ | $y^* = 0$ (sink), $y^* = \pm\sqrt{-\mu}$ (two sources) | $y^* = 0$ (source) | Two sources collide with a sink, leaving a single unstable branch |

![[ode-06-bifurcation-diagrams.webp|560]]
*Figure 5.2. Canonical one-dimensional bifurcation diagrams: (a) saddle-node, (b) transcritical, and (c) supercritical pitchfork. Solid teal curves mark stable equilibria (sinks); dashed red curves mark unstable equilibria (sources); dark dots mark the bifurcation point $\mu_c = 0$.*

> [!tip] Quick fact
> At any bifurcation point $(y_c, \mu_c)$ of $y' = f(y, \mu)$, **two conditions** hold simultaneously:
> $$f(y_c, \mu_c) = 0 \qquad \text{and} \qquad \frac{\partial f}{\partial y}(y_c, \mu_c) = 0$$
> Geometrically, the curve $z = f(y, \mu_c)$ is **tangent** to the $y$-axis at $y = y_c$.

> [!example] Worked Example 8. Logistic population with out-migration and saddle-node bifurcation *(Part (a) from Kohler & Johnson Sec. 2.8 Ex. 1, p. 73)*
> A colony's population $P(t)$ (in units of $100{,}000$ individuals, with $t$ in years) obeys the logistic model with constant out-migration rate $h > 0$:
> $$\frac{dP}{dt} = (1 - P)P - h$$
> (a) For $h = \frac{2}{9}$ and $P(0) = 2$, find all equilibrium populations, classify their stability, and determine $\lim_{t \to \infty} P(t)$ without solving the ODE.
> (b) Find the critical out-migration rate $h_c$ at which a bifurcation occurs, and explain what happens to the population when $h > h_c$.
>
> **Basis:** Autonomous equilibrium analysis and quadratic discriminant (Kohler & Johnson Sec. 2.8, pp. 70-73).
>
> **Part (a) Equilibria and long-term behavior for $h = 2/9$**
> Set $f(P) = (1 - P)P - \frac{2}{9} = 0$:
> $-P^2 + P - \frac{2}{9} = 0 \implies 9P^2 - 9P + 2 = 0$
> Factor: $(3P - 1)(3P - 2) = 0$
> Equilibria: $P_1^* = \frac{1}{3}$ and $P_2^* = \frac{2}{3}$ (both nonnegative, hence valid equilibrium populations).
> Compute $f'(P) = 1 - 2P$:
> - At $P_1^* = \frac{1}{3}$: $f'\!\left(\frac{1}{3}\right) = 1 - \frac{2}{3} = +\frac{1}{3} > 0 \implies$ **unstable (source, extinction threshold)**.
> - At $P_2^* = \frac{2}{3}$: $f'\!\left(\frac{2}{3}\right) = 1 - \frac{4}{3} = -\frac{1}{3} < 0 \implies$ **asymptotically stable (sink, carrying capacity)**.
> Evaluate initial slope at $P(0) = 2$:
> $P'(0) = (1 - 2)(2) - \frac{2}{9} = -2 - \frac{2}{9} = -\frac{20}{9} < 0$
> Since $P(0) = 2 > \frac{2}{3}$ and $f(P) < 0$ for all $P > \frac{2}{3}$, the population decreases monotonically and cannot cross the equilibrium line $P = \frac{2}{3}$. Therefore, $\lim_{t \to \infty} P(t) = \frac{2}{3}$ (or $66{,}667$ individuals).
>
> **Part (b) Critical bifurcation value $h_c$**
> Solve $f(P, h) = -P^2 + P - h = 0$ by the quadratic formula:
> $P^* = \frac{1 \pm \sqrt{1 - 4h}}{2}$
> Equilibria coalesce when the discriminant vanishes (equivalently, when $f = 0$ and $\partial f/\partial P = 1 - 2P = 0 \implies P_c = \frac{1}{2}$):
> $1 - 4h_c = 0 \implies h_c = \frac{1}{4} = 0.25$
> - For $0 < h < \frac{1}{4}$: two equilibria exist (one sink above $\frac{1}{2}$, one source below $\frac{1}{2}$).
> - At $h = h_c = \frac{1}{4}$: one semi-stable equilibrium at $P^* = \frac{1}{2}$ (saddle-node bifurcation).
> - For $h > \frac{1}{4}$: $f(P) = -(P - \frac{1}{2})^2 - (h - \frac{1}{4}) < 0$ for all $P$, so no equilibria exist and every population decreases to extinction ($P \to 0$) in finite time.
>
> > [!success] Answer
> > - **(a)** Equilibria $P^* = \frac{1}{3}$ (source) and $P^* = \frac{2}{3}$ (sink); with $P(0) = 2$, $\lim_{t \to \infty} P(t) = \frac{2}{3}$
> > - **(b)** Saddle-node bifurcation at $h_c = \frac{1}{4}$ ($P_c = \frac{1}{2}$); for $h > \frac{1}{4}$, no equilibrium exists and the population declines to extinction

## 6. Self-checks

> [!question]- 1. Find the order and degree of $\left(\dfrac{d^2y}{dx^2}\right)^{1/3} = \sqrt{1 + \left(\dfrac{dy}{dx}\right)^2}$.
> > [!success]- Answer
> > Raise both sides to the $6$-th power (the least common multiple of denominators $3$ and $2$) to clear all fractional exponents on derivatives:
> > $$\left(\frac{d^2y}{dx^2}\right)^2 = \left(1 + \left(\frac{dy}{dx}\right)^2\right)^3$$
> > The highest-order derivative is $y''$ (order $2$), and its exponent in this polynomial form is $2$. **Order $2$, degree $2$.**

> [!question]- 2. What is the lowest order of the ODE whose general solution is $y = A e^{2x + B} + C$, and what is that ODE?
> > [!success]- Answer
> > Rewrite $A e^{2x + B} = (A e^B) e^{2x} = K_1 e^{2x}$. The expression $y = K_1 e^{2x} + C$ has only **two** essential arbitrary constants ($K_1$ and $C$), not three, so the lowest-order ODE is **second order**. Differentiating gives $y' = 2K_1 e^{2x}$ and $y'' = 4K_1 e^{2x} = 2y'$ and gives **$y'' - 2y' = 0$**.

> [!question]- 3. Determine the largest open interval on which Theorem 2.1 guarantees a unique solution to $(t^2 - 9)y' + (\ln t)y = \dfrac{1}{t - 1}$ with $y(2) = 5$.
> > [!success]- Answer
> > Divide by $t^2 - 9 = (t - 3)(t + 3)$ to reach standard form:
> > $$y' + \frac{\ln t}{(t - 3)(t + 3)}y = \frac{1}{(t - 1)(t - 3)(t + 3)}$$
> > The logarithm $\ln t$ restricts the domain to $t > 0$, and the denominators vanish at $t = 1$ and $t = 3$ (plus $t = -3$ outside $t > 0$). The continuous intervals on $t > 0$ are $(0, 1)$, $(1, 3)$, and $(3, \infty)$. Since $t_0 = 2 \in (1, 3)$, the largest guaranteed interval is **$(1, 3)$**.

> [!question]- 4. The Clairaut equation $y = xy' - (y')^2$ has general solution $y = Cx - C^2$. Find its singular solution and verify that it cannot be produced by any constant $C$.
> > [!success]- Answer
> > Differentiate the family $y = Cx - C^2$ with respect to the parameter $C$ to find its envelope: $0 = x - 2C \implies C = \frac{x}{2}$. Substituting back gives $y = \frac{x^2}{2} - \frac{x^2}{4} = \frac{x^2}{4}$. Check: $y' = \frac{x}{2}$, so $xy' - (y')^2 = \frac{x^2}{2} - \frac{x^2}{4} = \frac{x^2}{4} = y$. Because $y = \frac{x^2}{4}$ is a parabola while every member of $y = Cx - C^2$ is a straight line, no constant $C$ can produce **$y = \frac{x^2}{4}$**.

> [!question]- 5. For the autonomous ODE $y' = \sin y$ with $y(0) = 2$, find $\lim_{t \to \infty} y(t)$ without integrating.
> > [!success]- Answer
> > Equilibria satisfy $\sin y = 0 \implies y^* = n\pi$ ($n \in \mathbb{Z}$). The initial value $y(0) = 2$ lies in the open interval $(0, \pi)$ (since $\pi \approx 3.1416$). On $(0, \pi)$, $\sin y > 0$, so $y(t)$ increases monotonically and cannot cross the upper equilibrium $y^* = \pi$ (a sink, since $f'(\pi) = \cos\pi = -1 < 0$). Therefore, **$\lim_{t \to \infty} y(t) = \pi$**.

> [!question]- 6. Describe the isocline corresponding to slope $c = 3$ for the ODE $y' = x^2 + y^2 - 1$.
> > [!success]- Answer
> > Set $f(x, y) = c$: $x^2 + y^2 - 1 = 3 \implies x^2 + y^2 = 4$. The isocline is a **circle centered at the origin with radius $2$**, and every direction-field segment on that circle has slope $3$.

> [!question]- 7. Describe how the equilibria and their stability change across $\mu_c = 0$ for the supercritical pitchfork equation $y' = \mu y - y^3$.
> > [!success]- Answer
> > Factor $f(y, \mu) = y(\mu - y^2) = 0$.
> > - For $\mu \le 0$: the only real equilibrium is $y^* = 0$, which is **asymptotically stable (sink)** ($f'(0) = \mu < 0$ for $\mu < 0$, and $y' = -y^3$ changes sign from $+$ to $-$ at $\mu = 0$).
> > - For $\mu > 0$: $y^* = 0$ becomes **unstable (source)** ($f'(0) = \mu > 0$), and two symmetric **stable equilibria (sinks)** appear at $y^* = \pm\sqrt{\mu}$ ($f'(\pm\sqrt{\mu}) = \mu - 3\mu = -2\mu < 0$).

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Order, degree, and linearity classification
- **Spot it:** Given a single ODE (often containing radicals, fractional powers, or trigonometric terms) and asked for its order, degree, or whether it is linear.
- **Rule:** Order = highest derivative index. Degree = exponent of highest derivative **after** clearing all radicals/fractional powers on derivatives (undefined if any derivative is inside $\sin, \cos, e^{(\cdot)}, \ln$). Linear = $y$ and all $y^{(k)}$ appear to power $1$ with $x$-only coefficients and no products $y^{(j)} y^{(k)}$.
- **Fast path:** (1) Read highest derivative for order. (2) Clear derivative radicals using the LCM of fractional denominators; read the exponent on the highest derivative. (3) Scan for $y^2$, $yy'$, $(y')^2$, or $\sin y$ to rule out linearity.
- **Trap:** Taking the degree from a lower-order derivative with a higher exponent, or forgetting to multiply out a denominator like $y'/y$.

### Pattern 2: Elimination of arbitrary constants (algebraic or transcendental families)
- **Spot it:** Given $y = F(x, C_1, \dots, C_n)$ and asked for "the differential equation of the family."
- **Rule:** Count **essential** constants ($n$) first; the answer must have order $n$.
- **Fast path:** For $n = 1$, isolate $C$ on one side and differentiate once. For $y = C_1 e^{r_1 x} + C_2 e^{r_2 x}$, build $(D - r_1)(D - r_2)y = 0$ directly. For $y = A\cos\omega x + B\sin\omega x$, write $y'' + \omega^2 y = 0$ immediately.
- **Trap:** Treating redundant constants like $C_1 e^{x + C_2}$ or $\ln(C_1 x) + C_2$ as two constants instead of one.

### Pattern 3: Geometric family of curves (lines, circles, parabolas)
- **Spot it:** Word problem asking for the ODE of "all circles passing through the origin with centers on the $y$-axis" or "all parabolas with vertex at the origin and axis along the $x$-axis."
- **Rule:** Write the standard conic equation from [[Analytic Geometry]], apply the geometric constraints to eliminate fixed parameters, count the remaining free parameters, then differentiate and eliminate them.
- **Fast path:** Isolate the single free parameter on one side (e.g., $\frac{x^2 + y^2}{y} = 2b$) before differentiating so the quotient-rule numerator immediately yields the ODE.
- **Trap:** Keeping a fixed radius $r$ as an arbitrary constant when the problem specifies "of fixed radius $r$" (fixed constants stay in the ODE; only arbitrary parameters are eliminated).

### Pattern 4: Largest interval of existence and uniqueness (linear IVP)
- **Spot it:** First-order linear ODE with an initial condition $y(t_0) = y_0$ asking for the "largest interval on which a unique solution is guaranteed."
- **Rule:** Theorem 2.1 requires standard form $y' + p(t)y = g(t)$ and continuity of both $p(t)$ and $g(t)$.
- **Fast path:** Divide by the coefficient of $y'$, mark every pole and domain boundary on a number line, and select the open interval containing $t_0$.
- **Trap:** Forgetting to divide by the leading coefficient $a_1(t)$ first (missing zeros of $a_1(t)$), or picking an interval that does not contain $t_0$.

### Pattern 5: Autonomous equilibria and long-term limit
- **Spot it:** $y' = f(y)$ with an initial value $y(0) = y_0$, asking for equilibrium stability or $\lim_{t \to \infty} y(t)$.
- **Rule:** Equilibria solve $f(y) = 0$; trajectories move monotonically toward the adjacent equilibrium in the direction of the sign of $f(y_0)$ and never cross it.
- **Fast path:** Factor $f(y) = 0$, locate which interval $(y_k^*, y_{k+1}^*)$ contains $y_0$, check the sign of $f(y_0)$ (if $+$, limit is $y_{k+1}^*$; if $-$, limit is $y_k^*$).
- **Trap:** Using $f'(y^*) = 0$ to call an equilibrium "unstable" without checking signs on both sides (it may be semi-stable, or even a sink like $y' = -y^3$).

## Appendix A. Formula sheet

| Topic | Formula / Condition | Symbols and notes |
|---|---|---|
| Explicit $n$-th order ODE | $y^{(n)} = f(t, y, y', \dots, y^{(n-1)})$ | $t$: independent variable; $y$: dependent variable |
| Standard $n$-th order linear ODE | $a_n(x)y^{(n)} + \dots + a_1(x)y' + a_0(x)y = g(x)$ | Linear homogeneous if $g(x) \equiv 0$; $a_n(x) \not\equiv 0$ |
| Standard 1st-order linear ODE | $y' + p(t)y = g(t)$ | Unique solution on $(a, b) \ni t_0$ where $p, g$ are continuous |
| Picard-Lindelöf conditions | $f(t, y)$ and $\dfrac{\partial f}{\partial y}$ continuous on $R \ni (t_0, y_0)$ | Guarantees unique local solution on $(c, d) \subseteq (a, b)$ |
| Isocline equation | $f(t, y) = c$ | Constant-slope curve ($c = 0$ is the nullcline) |
| Concavity from slope field | $y'' = \dfrac{\partial f}{\partial t} + \dfrac{\partial f}{\partial y}\,f(t, y)$ | For autonomous $y' = f(y)$: $y'' = f'(y)f(y)$ |
| Autonomous time shift | $y_2(t) = y_1(t - t_0)$ | Solves $y' = f(y),\; y(t_0) = y_0$ from $y_1(0) = y_0$ |
| Equilibrium stability test | $f(y^*) = 0$; $f'(y^*) < 0$ (sink), $f'(y^*) > 0$ (source) | Check signs directly when $f'(y^*) = 0$ |
| Bifurcation condition | $f(y_c, \mu_c) = 0$ and $\dfrac{\partial f}{\partial y}(y_c, \mu_c) = 0$ | Tangency of $f(y, \mu_c)$ with the $y$-axis |
| 2-root exponential elimination | $y = C_1 e^{r_1 x} + C_2 e^{r_2 x} \iff y'' - (r_1 + r_2)y' + r_1 r_2 y = 0$ | Distinct real roots $r_1 \neq r_2$ |
| Sinusoidal elimination | $y = C_1 \cos\omega x + C_2 \sin\omega x \iff y'' + \omega^2 y = 0$ | Constant angular frequency $\omega > 0$ |
| Clairaut singular envelope | $y = xy' + \psi(y')$; general $y = Cx + \psi(C)$ | Eliminate $C$ between $y = Cx + \psi(C)$ and $x + \psi'(C) = 0$ |

## Appendix B. Board traps

1. **Confusing degree with the largest exponent in the equation.** In $(y')^4 + y'' = 0$, the order is $2$ and the degree is **$1$** (exponent of $y''$), not $4$.
2. **Reading degree before clearing fractional powers on derivatives.** In $(y'')^{1/2} = 1 + y'$, squaring gives $y'' = (1 + y')^2$, which has degree **$1$** (not $1/2$ and not $2$).
3. **Assigning a degree when a derivative is inside a transcendental function.** Equations containing $\sin(y')$, $\cos(y'')$, $e^{y'}$, or $\ln(y')$ have **undefined degree**.
4. **Assuming degree $1$ implies linear.** Every linear ODE has degree $1$, but $y' + y^2 = 0$ and $yy'' + x = 0$ have degree $1$ and are **nonlinear**.
5. **Declaring an ODE nonlinear before algebraic clearing.** Always check whether multiplying by $y$ or $x$ reduces the equation to linear form (as in $\frac{y'}{y} + t^3 = \sin t$).
6. **Counting redundant constants as essential constants.** In $y = C_1 e^{x + C_2}$, $y = \ln(C_1 x) + C_2$, or $y = C_1 + C_2 + C_3 x$, combine algebraically redundant constants before determining the order.
7. **Eliminating fixed geometric parameters.** In "all circles of fixed radius $5$," $r = 5$ is a fixed constant that remains in the ODE; only the free center coordinates $(h, k)$ are eliminated.
8. **Forgetting to normalize $a_1(t)y' + a_0(t)y = g(t)$ before finding the existence interval.** Zeros of $a_1(t)$ create discontinuities in $p(t) = a_0(t)/a_1(t)$ and $g(t)/a_1(t)$ that split the interval.
9. **Assuming smooth nonlinear ODEs exist for all $t$.** Even for $y' = y^2$ (smooth everywhere), solutions blow up at $t = t_0 + 1/y_0$.
10. **Treating an isocline as a solution curve.** An isocline $f(t, y) = c$ is a solution curve only if its own geometric slope equals $c$ everywhere along it.
11. **Confusing the two meanings of "homogeneous."** Linear homogeneous means $g(x) = 0$; first-order degree-homogeneous means $M(tx, ty) = t^k M(x, y)$ and $N(tx, ty) = t^k N(x, y)$.
12. **Assuming $f'(y^*) = 0$ always means semi-stable.** Check the signs of $f(y)$ on both sides of $y^*$: $y' = -y^3$ has $f'(0) = 0$ yet $y^* = 0$ is a sink, whereas $y' = y^2$ has $f'(0) = 0$ and $y^* = 0$ is semi-stable.

## Appendix C. Source index

### Kohler and Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed.)

| Section / Book pages (PDF pages) | Topic in source | Where it landed in this pack |
|---|---|---|
| Sec. 1.1, p. 1 (PDF p. 18) | Physical modeling introduction | Section 1.1 |
| Sec. 1.2, pp. 1-7 (PDF pp. 18-24) | Free fall, radioactive decay, ODE vs. PDE, order, IVP, general solution, Ex. 1-3, Ex. 15 | Sections 1.1-1.3, 2.1-2.2, 3.1, Worked Examples 2, Figure 2.1 |
| Sec. 1.3, pp. 8-14 (PDF pp. 25-31) | Direction fields, isoclines, autonomous ODEs, equilibrium solutions, Ex. 1-3 | Sections 4.1-4.2, 5.1-5.2, Worked Example 6, Figure 4.1 |
| Sec. 2.1, pp. 15-18 (PDF pp. 32-35) | First-order linear vs. nonlinear, homogeneous vs. nonhomogeneous, Theorem 2.1, Ex. 1-2 | Sections 1.4, 3.2, Worked Examples 1 and 4(a) |
| Sec. 2.5, pp. 48-51 (PDF pp. 65-68) | Nonlinear ODEs, Picard-Lindelöf Theorem 2.2, autonomous time-shift Theorem 2.3 | Sections 3.3, 5.1, Worked Example 4(b)-(c), Figure 3.1 |
| Sec. 2.8, pp. 70-73 (PDF pp. 87-90) | Logistic model, equilibrium populations, out-migration Ex. 1 | Section 5.3, Worked Example 8(a) |

### Capote and Mandawe, *Complete Engineering Mathematics & Sciences*, Chapter 9

| Book pages (PDF page) | Topic in source | Where it landed in this pack |
|---|---|---|
| pp. 221-222 (PDF p. 122) | Definition of DE; general, particular, and singular solutions; order and degree | Sections 1.1, 1.3, 2.1, footnotes `[^cm-degree-poly]` and `[^cm-general-singular]` |
| p. 222 bottom (PDF p. 122) | Variable separable ODEs (Section III) | Deferred to [[First-Order ODEs]] |

### AERC Mathematics Handout, Day 19

| Pages | Topic in source | Where it landed in this pack |
|---|---|---|
| pp. 1-3 | Volumes of revolution (p. 1); variable separable, homogeneous, exact, and constant-coefficient ODEs (pp. 1-3) | Volumes in [[Applications of Integration]]; first-order methods in [[First-Order ODEs]]; constant-coefficient linear ODEs in [[Higher-Order Linear ODEs]] |

### Figure inventory

| Figure | File | Source / Data basis |
|---|---|---|
| Figure 1.1 | `ode-01-classification-decision-tree.webp` | Synthesized schematic from Kohler & Johnson Sec. 1.2, 2.1 and Capote & Mandawe pp. 221-222 |
| Figure 2.1 | `ode-02-solution-family-ivp.webp` | Computed family $y = Ce^{-3t} + 2t + 1$ ($C \in \{-3, -1, 0, 2, 3\}$), modeled after Kohler & Johnson Fig. 1.2, p. 6 |
| Figure 3.1 | `ode-03-picard-rectangle-and-blowup.webp` | Panel (a) redrawn from Kohler & Johnson Fig. 2.8, p. 49; Panel (b) computed from $y = 2/(1 - 2t)$ and $y = t^3, (t - 0.6)^3$ |
| Figure 4.1 | `ode-04-direction-field-isoclines.webp` | Computed isoclines $y = t + c$ and direction field for $y' = y - t$, modeled after Kohler & Johnson Fig. 1.5, p. 10 |
| Figure 5.1 | `ode-05-autonomous-phase-line.webp` | Computed rate function, phase line, and RK4 trajectories for $y' = y(y - 2)^2(3 - y)$ |
| Figure 5.2 | `ode-06-bifurcation-diagrams.webp` | Computed equilibrium branches for $y' = \mu - y^2$, $y' = \mu y - y^2$, and $y' = \mu y - y^3$ |

[^cm-degree-poly]: Capote & Mandawe (p. 222) defines degree simply as "the degree of the highest ordered derivative" without stating the polynomial prerequisite. In standard ODE theory, degree is defined only after the equation is cleared of radicals and fractional powers in all derivatives; if a derivative appears inside a transcendental function such as $\sin(y')$ or $e^{y'}$, the degree is undefined. *(Capote & Mandawe p. 222)*

[^cm-general-singular]: Capote & Mandawe (p. 221) writes that "General Solution is the set of all possible solutions, which includes the particular and singular solutions," then defines a singular solution two sentences later as one "not deducible from the general solution by giving particular values to the arbitrary constants in it." The standard mathematical definition resolves this contradiction: the general solution contains $n$ arbitrary constants and generates all particular solutions, whereas a singular solution (such as an envelope curve of a nonlinear ODE) lies outside the general solution family. *(Capote & Mandawe p. 221)*
