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
  - separable first-order ODEs and lost equilibrium solutions
  - homogeneous functions of degree n and radial substitution y = vx
  - linear-coefficient first-order ODEs and coordinate translation
  - exact differential equations and Clairaut exactness criterion
  - potential function construction by anti-partial-differentiation
  - exact differential groupings
  - integrating factors for non-exact equations (mu(x), mu(y), x^m y^n)
  - first-order linear ODEs and integrating factor e^(integral P dx)
  - linear equations in x as a function of y
  - Bernoulli equation and linearization v = y^(1-n)
  - Riccati equation and reduction via a known particular solution
  - Clairaut equation, tangent-line family, and singular envelope
  - Lagrange (d'Alembert) differential equation
sources:
  - "Kohler & Johnson, Elementary Differential Equations with Boundary Value Problems (2nd ed.), Sec. 2.2 (book pp. 19-30, PDF pp. 36-47), Sec. 2.5 (book pp. 52-53, PDF pp. 69-70), Sec. 2.6 (book pp. 54-62, PDF pp. 71-79), Sec. 2.7 (book pp. 63-69, PDF pp. 80-86)"
  - "AERC Mathematics Handout, Day 19 (Differential Equations, pp. 1-2)"
  - "Differential Equations 1 Lecture Problems, Day 14 (items 9-17, pp. 1-2)"
status: unread
board-subject: MESL
tags:
  - differential-equations
  - first-order-odes
  - separable-odes
  - homogeneous-odes
  - exact-odes
  - integrating-factors
  - linear-first-order-odes
  - bernoulli-equation
  - riccati-equation
  - clairaut-equation
  - reading-pack
needs:
  - "[[ODE Fundamentals and Qualitative Analysis]]"
  - "[[Techniques of Integration]]"
  - "[[Partial Differentiation]]"
---

# First-Order ODEs

> [!abstract] Overview
> - **Section 1 (Classification and solution strategy):** converting between derivative form $y' = f(x, y)$ and differential form $M(x, y)\,dx + N(x, y)\,dy = 0$, and applying a five-step recognition hierarchy to select the fastest exact method on sight.
> - **Section 2 (Separable differential equations):** reversing the chain rule to separate variables, handling implicit versus explicit solutions, tracking finite-time blow-up, and recovering constant equilibrium solutions lost during division (Worked Examples 1 and 2).
> - **Section 3 (Homogeneous equations and linear-coefficient substitutions):** testing homogeneity of degree $n$ via scaling, reducing homogeneous ODEs with $y = vx$ or $x = uy$, solving $v = ax + by + c$ equations, and removing constants from linear-coefficient equations via coordinate translation (Worked Examples 3 and 4).
> - **Section 4 (Exact equations and integrating factors):** linking exactness $\partial M/\partial y = \partial N/\partial x$ to total differentials and Clairaut's Theorem, constructing potential functions $H(x, y) = C$ by anti-partial-differentiation or differential grouping, and finding integrating factors $\mu(x)$, $\mu(y)$, and $x^m y^n$ for non-exact equations (Worked Examples 5 and 6).
> - **Section 5 (First-order linear differential equations):** solving homogeneous and nonhomogeneous linear ODEs with the integrating factor $\mu(x) = e^{\int P(x)\,dx}$, interpreting the $y = y_p + y_h$ decomposition and coefficient singularities, and spotting equations linear in $x$ as a function of $y$ (Worked Examples 7 and 8).
> - **Section 6 (Special nonlinear equations):** linearizing Bernoulli equations via $v = y^{1-n}$, reducing Riccati equations using a known particular solution $y_1(x)$, and finding both general tangent-line families and singular envelopes for Clairaut and Lagrange equations (Worked Examples 9, 10, and 11).
> - **Practice and reference tools:** 7 folded self-checks (Section 7), the Board-Exam Solving Guide (Under 3 Minutes), Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index). Foundations and qualitative phase-line tools live in [[ODE Fundamentals and Qualitative Analysis]], physical modeling in [[Applications of First-Order ODEs]], higher-order linear theory in [[Higher-Order Linear ODEs]], and Euler or Runge-Kutta schemes in [[Numerical Methods for ODEs]].

**Sources.** Werner E. Kohler and Lee W. Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed., Addison-Wesley), Section 2.2 (book pp. 19-30), Section 2.5 Bernoulli subsection (book pp. 52-53), Section 2.6 (book pp. 54-62), and Section 2.7 (book pp. 63-69), cited by section and book page as *(Kohler & Johnson Sec. 2.6, p. 55)*; Alcorcon Engineering Review Center (AERC) Mathematics Handout, Day 19 (pp. 1-2), cited as *(AERC Day 19, p. 1)*; and Differential Equations 1 Lecture Problems, Day 14 (items 9-17, pp. 1-2), cited as *(Day 14 DE 1 Lecture Problems, item 10)*. Standard collegiate ODE theory supplies homogeneous degree-$n$ substitutions, linear-coefficient shifts, power-product integrating factors, Riccati reduction, and Clairaut and Lagrange envelopes.

**How to read this pack.** Section 1 sets up the recognition order you use before touching any integration formula. Sections 2 through 5 cover the four core solvable families that account for nearly every Philippine ME board problem on first-order ODEs (separable, homogeneous, exact with integrating factors, and linear). Section 6 extends those linear and separable methods to the four classic nonlinear special forms (Bernoulli, Riccati, Clairaut, and Lagrange).

**Assumed background.** Classification, IVPs, singular solutions, and the linear and Picard-Lindelof existence-uniqueness theorems from [[ODE Fundamentals and Qualitative Analysis]]; integration by parts, trigonometric integrals, trigonometric substitution, and partial fractions from [[Techniques of Integration]]; and partial derivatives, total differentials, and Clairaut's Theorem ($F_{xy} = F_{yx}$) from [[Partial Differentiation]].

## 1. Classification and solution strategy for first-order ODEs

### 1.1 Standard forms: derivative form versus differential form

Every first-order ordinary differential equation that can be solved for its derivative takes one of two equivalent algebraic forms *(Kohler & Johnson Sec. 2.1, p. 15; Sec. 2.7, p. 63)*:

1. **Normal (derivative) form:**
$$\frac{dy}{dx} = f(x, y)$$
(with $t$ replacing $x$ when the independent variable is time, as in $y' = f(t, y)$). This form is native to separable, linear, Bernoulli, and Riccati methods.
2. **Differential form:**
$$M(x, y)\,dx + N(x, y)\,dy = 0$$
This form treats $x$ and $y$ symmetrically, making it native to exact equations, homogeneous equations of degree $n$, integrating factors, and equations linear in $x$ rather than $y$.

Converting between the two forms requires only multiplying through by $dx$ or dividing by $N(x, y)\,dx$:
$$M(x, y)\,dx + N(x, y)\,dy = 0 \iff \frac{dy}{dx} = -\frac{M(x, y)}{N(x, y)}$$
Watch the **sign** during conversion. If an equation is given as $M\,dx = N\,dy$, move both terms to the same side first to get $M\,dx - N\,dy = 0$ before reading $N(x, y)$ for the exactness test.

> [!tip] Quick fact
> A single first-order ODE often belongs to **more than one class**. Every separable equation is also exact; $(2x - y)\,dx - (x + 4y)\,dy = 0$ is both exact and homogeneous of degree 1; $y' + 5y = 0$ is both separable and linear. Always pick the method that requires the fewest algebraic steps.

### 1.2 The recognition hierarchy

Because no single closed-form formula solves every first-order ODE, solving speed depends on checking classes in order of **lowest algebraic cost** rather than guessing randomly:

1. **Separable?** Can $f(x, y)$ factor cleanly into $g(x)h(y)$? If yes, separate and integrate directly.
2. **Linear in $y$ (or linear in $x$)?** Does $y$ and $y'$ appear only to the first power with no $y \cdot y'$ products? If not linear in $y$, invert the derivative to $dx/dy$ and check whether $x$ and $dx/dy$ appear only to the first power.
3. **Exact?** In $M\,dx + N\,dy = 0$, compute $\partial M/\partial y$ and $\partial N/\partial x$ mentally. If they match, integrate directly to the potential function $H(x, y) = C$.
4. **Homogeneous of degree $n$?** Does every term in $M$ and $N$ have the same total degree in $x$ and $y$? If yes, substitute $y = vx$ (or $x = uy$) to reduce it to a separable equation.
5. **Special nonlinear or non-exact forms?** Check for a Bernoulli $y^n$ term, a single-variable integrating factor $\mu(x)$ or $\mu(y)$, linear-coefficient shifts $(a_1 x + b_1 y + c_1)$, a Riccati equation with a given $y_1(x)$, or a Clairaut/Lagrange form in $p = y'$.

![[fo-01-method-decision-tree.webp|540]]
*Five-step recognition hierarchy for selecting the fastest analytical solution method for a first-order ODE. Compiled from Kohler & Johnson Ch. 2 and standard collegiate ODE taxonomy.*

## 2. Separable differential equations

### 2.1 Structure and chain-rule derivation

> [!info] Separable first-order ODE
> A first-order ODE is **separable** if it can be written with all expressions involving $y$ multiplying $dy$ and all expressions involving $x$ (or $t$) multiplying $dx$ (or $dt$).
>
> Standard forms: $\frac{dy}{dx} = g(x)h(y)$ or $m(x)\,dx + n(y)\,dy = 0$.
>
> Solution: $\int \frac{dy}{h(y)} = \int g(x)\,dx + C$ (equivalently $\int m(x)\,dx + \int n(y)\,dy = C$).
>
> *(Kohler & Johnson Sec. 2.6, pp. 55-56; AERC Day 19, p. 1)*

Separating variables applies the **chain rule in reverse** *(Kohler & Johnson Sec. 2.6, p. 56)*. Consider $n(y)\frac{dy}{dt} + m(t) = 0$. Let $N(y)$ be an antiderivative of $n(y)$ and $M(t)$ be an antiderivative of $m(t)$. By the chain rule:
$$\frac{d}{dt}[N(y(t)) + M(t)] = N'(y)\frac{dy}{dt} + M'(t) = n(y)\frac{dy}{dt} + m(t) = 0$$
A differentiable function whose derivative is identically zero on an interval must be constant, yielding the one-parameter family
$$N(y) + M(t) = C$$
Only **one** arbitrary constant $C$ is needed because combining $C_1$ from the left integral and $C_2$ from the right integral gives $C = C_2 - C_1$.

> [!tip] Quick fact
> When both integrals produce logarithms, write the arbitrary constant as $\ln|C|$ (or absorb $e^{C_1}$ into a multiplicative constant $C$) so the solution simplifies algebraically without nested exponentials. For example, $\ln|y| = \ln|x| + \ln|C|$ simplifies to $y = Cx$.

### 2.2 Implicit solutions and nonlinear behavior

Separable equations reveal three nonlinear behaviors that never occur in first-order linear equations *(Kohler & Johnson Sec. 2.6, pp. 58-60)*:

1. **Lost constant (equilibrium) solutions.** Dividing $\frac{dy}{dt} = g(t)h(y)$ by $h(y)$ assumes $h(y) \neq 0$. Every real root $y = y^*$ of $h(y^*) = 0$ is a constant solution of the original ODE (because $dy/dt = 0$ and $g(t)h(y^*) = 0$). Always check whether each root $y = y^*$ is already included in the integrated family for some finite $C$; if not, list it explicitly.
2. **Solution-dependent interval of existence.** For linear ODEs, Theorem 2.1 in [[ODE Fundamentals and Qualitative Analysis]] fixes the interval of existence directly from where the coefficients are continuous. For nonlinear separable ODEs, the solution can blow up to $\pm\infty$ at a finite time determined by the **initial value** $y_0$, even when $f(t, y)$ is smooth everywhere.
3. **Unavoidable implicit solutions.** Even when both antiderivatives exist in closed form, solving $N(y) + M(t) = C$ explicitly for $y(t)$ is often algebraically impossible. In an IVP, substitute $(t_0, y_0)$ directly into the implicit equation to find $C = N(y_0) + M(t_0)$ without attempting to isolate $y$.

![[fo-02-separable-blowup-and-implicit.webp|560]]
*Nonlinear phenomena in separable ODEs: (a) finite-time blow-up at $t = \pm 1$ for $y' = 2ty^2$, $y(0) = 1$, alongside the lost equilibrium $y \equiv 0$; (b) level curve $2y - \cos y + t^2/2 = 1$ defining the implicit solution of $(2 + \sin y)y' + t = 0$, $y(2) = 0$. Based on Kohler & Johnson Sec. 2.6, Examples 1 and 3, pp. 55-59.*

> [!example] Worked Example 1. Separable IVP with finite-time blow-up *(Kohler & Johnson Sec. 2.6, Example 1, pp. 55-56)*
> Solve the initial value problem $y' = 2ty^2$, $y(0) = 1$, and determine the largest interval of existence of the solution.
>
> **Basis.** Separable form $h(y) = y^2$, $g(t) = 2t$. Note that $f(t, y) = 2ty^2$ and $\partial f/\partial y = 4ty$ are continuous on the entire $ty$-plane, so Picard-Lindelof guarantees a unique local solution through $(0, 1)$.
>
> **Step 1 (Check constant roots of $h(y) = 0$)**
> Setting $y^2 = 0$ gives $y \equiv 0$, which satisfies the ODE but does not pass through $(0, 1)$.
>
> **Step 2 (Separate variables and integrate)**
> $$\frac{dy}{y^2} = 2t\,dt$$
> $$\int y^{-2}\,dy = \int 2t\,dt$$
> $$-\frac{1}{y} = t^2 + C$$
>
> **Step 3 (Apply the initial condition $y(0) = 1$)**
> $$-\frac{1}{1} = 0^2 + C \implies C = -1$$
>
> **Step 4 (Solve explicitly for $y(t)$ and find the interval of existence)**
> $$-\frac{1}{y} = t^2 - 1 \implies y(t) = \frac{1}{1 - t^2}$$
> The denominator vanishes at $t = -1$ and $t = 1$. Since the initial point $t_0 = 0$ lies between them, the solution exists on the open interval $-1 < t < 1$.
>
> > [!success] Answer
> > $y(t) = \dfrac{1}{1 - t^2}$ on the interval $(-1, 1)$.

Notice that changing the initial condition to $y(0) = 0$ selects the constant solution $y(t) \equiv 0$, which is missing from the one-parameter formula $y(t) = -1/(t^2 + C)$ for every finite $C$ *(Kohler & Johnson Sec. 2.6, pp. 59-60)*.

> [!example] Worked Example 2. Board-exam separable problems *(Day 14 DE 1 Lecture Problems, items 10 and 17)*
> (a) Find the general solution of $\sin x \sin y\,dx + \cos x \cos y\,dy = 0$.
> (b) Solve $x(y - 1)\,dx + (x + 1)\,dy = 0$ given $y(1) = 2$, and evaluate $y(2)$.
>
> **Basis.** Separate variables by dividing by the product of the misplaced factors; use polynomial long division from [[Techniques of Integration]] in part (b).
>
> **Part (a): Divide by $\cos x \sin y$ (assuming $\cos x \neq 0$, $\sin y \neq 0$)**
> $$\frac{\sin x}{\cos x}\,dx + \frac{\cos y}{\sin y}\,dy = 0$$
> $$\tan x\,dx + \cot y\,dy = 0$$
> $$\int \frac{\sin x}{\cos x}\,dx + \int \frac{\cos y}{\sin y}\,dy = C_1$$
> $$-\ln|\cos x| + \ln|\sin y| = \ln|C|$$
> $$\ln\left|\frac{\sin y}{\cos x}\right| = \ln|C| \implies \sin y = C\cos x$$
>
> **Part (b): Divide by $(x + 1)(y - 1)$ (noting $y \equiv 1$ is a constant solution not matching $y(1)=2$)**
> $$\frac{x}{x + 1}\,dx + \frac{1}{y - 1}\,dy = 0$$
> Rewrite $\frac{x}{x + 1} = 1 - \frac{1}{x + 1}$:
> $$\int \left(1 - \frac{1}{x + 1}\right)dx + \int \frac{1}{y - 1}\,dy = C$$
> $$x - \ln|x + 1| + \ln|y - 1| = C$$
> Impose $x = 1$, $y = 2$:
> $$1 - \ln(2) + \ln(1) = C \implies C = 1 - \ln 2$$
> Evaluate at $x = 2$:
> $$2 - \ln(3) + \ln(y - 1) = 1 - \ln 2$$
> $$\ln(y - 1) = -1 + \ln\left(\frac{3}{2}\right)$$
> $$y - 1 = \frac{3}{2}e^{-1} \implies y(2) = 1 + \frac{3}{2e} \approx 1.5518$$
>
> > [!success] Answer
> > (a) $\sin y = C\cos x$.
> > (b) $y(2) = 1 + \dfrac{3}{2e} \approx 1.55$.

A standard board-exam separable IVP asks for $x(2)$ given $\frac{dx}{dt} + 4x = 0$ and $x(0) = 12$. Separating gives $x(t) = 12e^{-4t}$, so $x(2) = 12e^{-8} \approx 4.03 \times 10^{-3}$.[^aerc-exp]

## 3. Homogeneous first-order equations and linear-coefficient substitutions

### 3.1 Homogeneous functions of degree $n$ and the scaling test

> [!info] Homogeneous function of degree $n$ and homogeneous first-order ODE
> A function $F(x, y)$ is **homogeneous of degree $n$** if scaling both arguments by a nonzero parameter $t$ factors out $t^n$:
> $$F(tx, ty) = t^n F(x, y)$$
> A first-order ODE $M(x, y)\,dx + N(x, y)\,dy = 0$ is **homogeneous** if $M(x, y)$ and $N(x, y)$ are both homogeneous of the **same** degree $n$ (equivalently, $y' = f(x, y)$ satisfies $f(tx, ty) = f(x, y)$, so $y'$ depends only on the ratio $y/x$).
>
> *(AERC Day 19, p. 2; standard collegiate ODE theory)*

> [!warning] Terminology split: two meanings of "homogeneous"
> In [[ODE Fundamentals and Qualitative Analysis]], a **homogeneous linear ODE** means the right-hand forcing term is zero, as in $y' + P(x)y = 0$. In this section, a **homogeneous first-order ODE** means $M$ and $N$ share the same scaling degree $n$ (every polynomial term has the same sum of exponents in $x$ and $y$, or transcendental arguments depend only on $y/x$ or $x/y$). Always read the context: $y' = (x^2 + y^2)/(xy)$ is homogeneous of degree 2 in the scaling sense, even though it is nonlinear.[^homog-terminology]

Geometrically, $f(tx, ty) = f(x, y)$ means the slope $y'$ is **constant along every ray** $y = vx$ through the origin. Because the slope depends only on the ray parameter $v = y/x$, switching from $(x, y)$ to $(x, v)$ aligns one coordinate with the rays of symmetry and forces the equation to separate.

### 3.2 Reducing homogeneous ODEs via $y = vx$ or $x = uy$

Once $M(x, y)$ and $N(x, y)$ pass the degree-$n$ test, apply one of two equivalent substitutions *(AERC Day 19, p. 2)*:

- **Default choice ($y = vx$):** substitute $y = vx$ and $dy = v\,dx + x\,dv$. Use this whenever $N(x, y)$ has fewer terms than $M(x, y)$, because $N$ multiplies the expanded differential $v\,dx + x\,dv$.
- **Alternate choice ($x = uy$):** substitute $x = uy$ and $dx = u\,dy + y\,du$. Use this whenever $M(x, y)$ is simpler than $N(x, y)$, or when $x/y$ appears inside a transcendental function such as $e^{x/y}$ or $\sin(x/y)$.

After substitution, every term carries a common factor $x^n$ (or $y^n$). Divide it out, collect $dx$ and $dv$ terms, and the equation is guaranteed to be separable.

> [!tip] Quick fact
> When choosing between $y = vx$ and $x = uy$, expand the differential on the **simpler** coefficient. For $(x^2 + 6y^2)\,dx - 4xy\,dy = 0$, $N = -4xy$ is a single monomial while $M = x^2 + 6y^2$ has two terms, so $y = vx$ ($dy = v\,dx + x\,dv$) is markedly faster.

> [!example] Worked Example 3. Homogeneous ODE of degree 2 *(Day 14 DE 1 Lecture Problems, item 13)*
> Find the general solution of $(x^2 + 6y^2)\,dx - 4xy\,dy = 0$.
>
> **Basis.** Check degree: $x^2$ (degree 2), $6y^2$ (degree 2), $-4xy$ (degree $1+1=2$). Both $M$ and $N$ are homogeneous of degree 2. Since $N = -4xy$ is simpler, let $y = vx$.
>
> **Step 1 (Substitute $y = vx$ and $dy = v\,dx + x\,dv$)**
> $$(x^2 + 6v^2 x^2)\,dx - 4x(vx)(v\,dx + x\,dv) = 0$$
>
> **Step 2 (Divide out $x^2$ and collect differentials)**
> $$(1 + 6v^2)\,dx - 4v(v\,dx + x\,dv) = 0$$
> $$(1 + 2v^2)\,dx - 4vx\,dv = 0$$
>
> **Step 3 (Separate variables and integrate)**
> $$\frac{dx}{x} - \frac{4v}{1 + 2v^2}\,dv = 0$$
> Let $w = 1 + 2v^2$, so $dw = 4v\,dv$:
> $$\int \frac{dx}{x} - \int \frac{dw}{w} = \ln|C_1|$$
> $$\ln|x| - \ln(1 + 2v^2) = \ln|C_1|$$
> $$\frac{x}{1 + 2v^2} = C_1$$
>
> **Step 4 (Back-substitute $v = y/x$ and clear fractions)**
> $$\frac{x}{1 + 2(y^2/x^2)} = C_1 \implies \frac{x^3}{x^2 + 2y^2} = C_1$$
> Letting $C = 1/C_1$:
> $$2y^2 + x^2 = Cx^3$$
>
> > [!success] Answer
> > $2y^2 + x^2 = Cx^3$.

### 3.3 Equations reducible to separable or homogeneous form

Two common families fail the separable and homogeneous tests only because of linear combinations or additive constants:

1. **Linear-combination substitution $v = ax + by + c$.** An ODE of the form
$$\frac{dy}{dx} = F(ax + by + c)$$
becomes separable immediately under $v = ax + by + c$, which gives $\frac{dv}{dx} = a + b\frac{dy}{dx} = a + bF(v)$. Separating gives $\int \frac{dv}{a + bF(v)} = x + C$.
2. **Equations with linear coefficients:**
$$(a_1 x + b_1 y + c_1)\,dx + (a_2 x + b_2 y + c_2)\,dy = 0$$
Compute the coefficient determinant $\Delta = a_1 b_2 - a_2 b_1$:
   - **Case 1 (Intersecting lines, $\Delta \neq 0$):** Solve the linear system $a_1 h + b_1 k + c_1 = 0$ and $a_2 h + b_2 k + c_2 = 0$ for the intersection point $(h, k)$. Translate the origin to $(h, k)$ by setting $x = X + h$, $y = Y + k$ (so $dx = dX$, $dy = dY$). The constants $c_1, c_2$ vanish, leaving the degree-1 homogeneous equation $(a_1 X + b_1 Y)\,dX + (a_2 X + b_2 Y)\,dY = 0$.
   - **Case 2 (Parallel lines, $\Delta = 0$):** Here $a_2 x + b_2 y = \lambda(a_1 x + b_1 y)$ for some constant $\lambda$. Set $v = a_1 x + b_1 y$ (so $dy = (dv - a_1\,dx)/b_1$ if $b_1 \neq 0$); the equation reduces directly to separable form without needing a coordinate shift.

![[fo-03-homogeneous-rays-and-shift.webp|560]]
*Geometric structure of homogeneous and linear-coefficient ODEs: (a) constant slope along rays $y = vx$ for $(x^2 + 6y^2)\,dx - 4xy\,dy = 0$; (b) translating the intersection $(h, k) = (1, 2)$ of $x + y - 3 = 0$ and $x - y + 1 = 0$ to the origin $(X, Y) = (0, 0)$ to eliminate constants.*

> [!example] Worked Example 4. Linear-coefficient ODE via coordinate translation
> Find the general solution of $(x + y - 3)\,dx + (x - y + 1)\,dy = 0$.
>
> **Basis.** Compute $\Delta = (1)(-1) - (1)(1) = -2 \neq 0$, so the two lines intersect at a unique point $(h, k)$. (Note: $\partial M/\partial y = 1 = \partial N/\partial x$, so this equation is also exact; solving by translation demonstrates the general intersecting-lines workflow and provides a built-in cross-check.)
>
> **Step 1 (Find the intersection $(h, k)$)**
> $$h + k - 3 = 0$$
> $$h - k + 1 = 0$$
> Adding the two equations gives $2h - 2 = 0 \implies h = 1$, and $k = 3 - 1 = 2$.
>
> **Step 2 (Translate coordinates: $x = X + 1$, $y = Y + 2$, $dx = dX$, $dy = dY$)**
> $$(X + Y)\,dX + (X - Y)\,dY = 0$$
>
> **Step 3 (Solve the homogeneous equation with $Y = vX$, $dY = v\,dX + X\,dv$)**
> $$(X + vX)\,dX + (X - vX)(v\,dX + X\,dv) = 0$$
> $$(1 + v + v - v^2)\,dX + X(1 - v)\,dv = 0$$
> $$\frac{dX}{X} + \frac{1 - v}{1 + 2v - v^2}\,dv = 0$$
> Notice that $\frac{d}{dv}(1 + 2v - v^2) = 2(1 - v)$, so integrating gives:
> $$\ln|X| + \frac{1}{2}\ln|1 + 2v - v^2| = \ln|C_1|$$
> $$X^2(1 + 2v - v^2) = C$$
>
> **Step 4 (Back-substitute $v = Y/X$, then $X = x - 1$, $Y = y - 2$)**
> $$X^2 + 2XY - Y^2 = C$$
> $$(x - 1)^2 + 2(x - 1)(y - 2) - (y - 2)^2 = C$$
> Expanding and absorbing the constant $+1$ into $K = C - 1$:
> $$x^2 + 2xy - y^2 - 6x + 2y = K$$
>
> > [!success] Answer
> > $(x - 1)^2 + 2(x - 1)(y - 2) - (y - 2)^2 = C$ (equivalently $x^2 + 2xy - y^2 - 6x + 2y = K$).

Always check exactness **before** launching into a coordinate translation on a linear-coefficient equation: whenever $b_1 = a_2$, the equation is exact and integrates in two lines without shifting axes.

## 4. Exact differential equations and integrating factors

### 4.1 Total differentials and the exactness test

From [[Partial Differentiation]], the **total differential** of a smooth two-variable function $H(x, y)$ is
$$dH = \frac{\partial H}{\partial x}\,dx + \frac{\partial H}{\partial y}\,dy$$
Along any level curve $H(x, y) = C$, the total differential is identically zero: $dH = 0$. An exact ODE reverses this construction: given $M(x, y)\,dx + N(x, y)\,dy = 0$, we ask whether the left-hand side is already the total differential $dH$ of some scalar potential function $H(x, y)$ *(Kohler & Johnson Sec. 2.7, pp. 63-65)*.

If such a twice continuously differentiable $H$ exists, then $H_x = M$ and $H_y = N$. By **Clairaut's Theorem** on equality of mixed partial derivatives ([[Partial Differentiation]]), $H_{xy} = H_{yx}$ requires $M_y = N_x$. On any simply connected domain (such as an open rectangle $R$), that condition is both necessary and sufficient.

> [!info] Exact differential equation (Theorem 2.4)
> Let $M(x, y)$, $N(x, y)$, $\partial M/\partial y$, and $\partial N/\partial x$ be continuous on an open rectangle $R$ in the $xy$-plane. The equation $M(x, y)\,dx + N(x, y)\,dy = 0$ is **exact** in $R$ if and only if
> $$\frac{\partial M}{\partial y} = \frac{\partial N}{\partial x}$$
> for all $(x, y) \in R$. When exact, there exists a potential function $H(x, y)$ with $H_x = M$ and $H_y = N$, and the general implicit solution is $H(x, y) = C$.
>
> *(Kohler & Johnson Sec. 2.7, Theorem 2.4, p. 65)*

Geometrically, the gradient vector $\nabla H = (M, N)$ is perpendicular to every level curve $H(x, y) = C$ ([[Partial Differentiation]]). Solving an exact ODE therefore finds the family of curves orthogonal to the vector field $(M, N)$.

![[fo-04-exact-potential-contours.webp|520]]
*Potential contours $H(t, y) = y^2 + t\sin y = C$ for the exact equation $\sin y + (2y + t\cos y)y' = 0$, showing the gradient vectors $\nabla H = (M, N)$ everywhere orthogonal to the solution curves. Based on Kohler & Johnson Sec. 2.7, Example 1, pp. 65-66.*

### 4.2 Constructing the potential function $H(x, y)$

There are two reliable ways to build $H(x, y)$ once $M_y = N_x$ holds *(Kohler & Johnson Sec. 2.7, pp. 66-67; AERC Day 19, p. 2)*:

1. **Systematic anti-partial-differentiation (always works):**
   - Integrate $H_x = M(x, y)$ with respect to $x$, holding $y$ constant, and replace the constant of integration with an unknown function $g(y)$: $H(x, y) = \int M\,dx + g(y)$.
   - Differentiate this expression with respect to $y$ and set it equal to $N(x, y)$. Every term containing $x$ **must cancel** (a built-in error check: if any $x$ survives, recheck your exactness test or algebra).
   - Integrate $g'(y)$ with respect to $y$ and set $H(x, y) = C$. (You may equally start by integrating $H_y = N$ with respect to $y$ and adding $h(x)$.)
2. **Exact differential groupings (board-exam shortcut):**
   Separate terms that depend on a single variable, then group mixed terms into recognizable exact differentials:

| Mixed differential group | Exact differential |
|---|---|
| $y\,dx + x\,dy$ | $d(xy)$ |
| $\dfrac{x\,dy - y\,dx}{x^2}$ | $d\!\left(\dfrac{y}{x}\right)$ |
| $\dfrac{y\,dx - x\,dy}{y^2}$ | $d\!\left(\dfrac{x}{y}\right)$ |
| $\dfrac{x\,dy - y\,dx}{xy}$ | $d\!\left(\ln\left|\dfrac{y}{x}\right|\right)$ |
| $\dfrac{x\,dy - y\,dx}{x^2 + y^2}$ | $d\!\left(\arctan\dfrac{y}{x}\right)$ |
| $\dfrac{x\,dx + y\,dy}{x^2 + y^2}$ | $d\!\left(\dfrac{1}{2}\ln(x^2 + y^2)\right)$ |

> [!tip] Quick fact
> When integrating an exact polynomial equation like $(2x - y)\,dx - (x + 4y)\,dy = 0$, you can read $H(x, y)$ in five seconds: integrate $M$ with respect to $x$, integrate only the **$y$-only terms** of $N$ with respect to $y$, and add them. Never double-count the cross term $-xy$.

> [!example] Worked Example 5. Exact ODEs by anti-partial-differentiation and grouping *(Kohler & Johnson Sec. 2.7, Example 1, pp. 65-66; Day 14 DE 1 Lecture Problems, item 11)*
> (a) Find the general solution of $\sin y + (2y + t\cos y)y' = 0$.
> (b) Find the general solution of $(2x - y)\,dx - (x + 4y)\,dy = 0$.
>
> **Basis.** Confirm $M_y = N_t$ (or $M_y = N_x$), then construct $H$.
>
> **Part (a): $M(t, y) = \sin y$, $N(t, y) = 2y + t\cos y$**
> Check exactness:
> $$\frac{\partial M}{\partial y} = \cos y, \quad \frac{\partial N}{\partial t} = \cos y \implies \text{exact}$$
> Integrate $\partial H/\partial y = 2y + t\cos y$ with respect to $y$:
> $$H(t, y) = y^2 + t\sin y + g(t)$$
> Differentiate with respect to $t$ and match $M(t, y) = \sin y$:
> $$\frac{\partial H}{\partial t} = \sin y + g'(t) = \sin y \implies g'(t) = 0 \implies g(t) = C_1$$
> Set $H(t, y) = C$:
> $$y^2 + t\sin y = C$$
>
> **Part (b): $M(x, y) = 2x - y$, $N(x, y) = -(x + 4y) = -x - 4y$**
> Check exactness:
> $$\frac{\partial M}{\partial y} = -1, \quad \frac{\partial N}{\partial x} = -1 \implies \text{exact}$$
> Regroup into exact differentials:
> $$2x\,dx - (y\,dx + x\,dy) - 4y\,dy = 0$$
> $$d(x^2) - d(xy) - d(2y^2) = 0$$
> Integrate term by term:
> $$x^2 - xy - 2y^2 = C$$
>
> > [!success] Answer
> > (a) $y^2 + t\sin y = C$.
> > (b) $x^2 - 2y^2 - xy = C$.

### 4.3 Integrating factors for non-exact equations

When $M_y \neq N_x$, multiplying $M\,dx + N\,dy = 0$ by a nonzero function $\mu(x, y)$ can restore exactness. Requiring $(\mu M)_y = (\mu N)_x$ expands by the product rule to the linear PDE *(Kohler & Johnson Sec. 2.7, Exercise 22, p. 69)*:
$$M\mu_y - N\mu_x = (N_x - M_y)\mu$$
Solving that PDE in general is harder than the original ODE, so we restrict $\mu$ to three tractable special cases:

1. **Integrating factor depending on $x$ alone ($\mu_y = 0$):**
   If the quotient
   $$p(x) = \frac{M_y - N_x}{N}$$
   depends **only on $x$**, then $\mu'(x)/\mu(x) = p(x)$, giving
   $$\mu(x) = e^{\int p(x)\,dx}$$
2. **Integrating factor depending on $y$ alone ($\mu_x = 0$):**
   If the quotient
   $$q(y) = \frac{N_x - M_y}{M}$$
   depends **only on $y$**, then $\mu'(y)/\mu(y) = q(y)$, giving
   $$\mu(y) = e^{\int q(y)\,dy}$$
3. **Power-product integrating factor $\mu(x, y) = x^m y^n$:**
   When $M$ and $N$ are sums of monomials and neither single-variable quotient simplifies, multiply through by $x^m y^n$, apply the exactness condition $(\mu M)_y = (\mu N)_x$, and match coefficients of like powers of $x$ and $y$ to solve a $2 \times 2$ linear system for the exponents $m$ and $n$.

> [!tip] Quick fact
> Memorize the sign of the numerator by the denominator: divide by $N$ when $M_y$ comes **first** ($(M_y - N_x)/N \to \mu(x)$); divide by $M$ when $N_x$ comes **first** ($(N_x - M_y)/M \to \mu(y)$). The leading partial derivative always opposes the denominator.

> [!example] Worked Example 6. Non-exact ODE via single-variable integrating factor
> Find the general solution of $(3xy + y^2)\,dx + (x^2 + xy)\,dy = 0$.
>
> **Basis.** Test exactness first; if non-exact, test $(M_y - N_x)/N$ and $(N_x - M_y)/M$.
>
> **Step 1 (Test exactness)**
> $$M = 3xy + y^2 \implies M_y = 3x + 2y$$
> $$N = x^2 + xy \implies N_x = 2x + y$$
> Since $M_y \neq N_x$, the equation is not exact.
>
> **Step 2 (Compute the integrating factor)**
> $$\frac{M_y - N_x}{N} = \frac{(3x + 2y) - (2x + y)}{x^2 + xy} = \frac{x + y}{x(x + y)} = \frac{1}{x}$$
> Since the quotient depends only on $x$:
> $$\mu(x) = e^{\int (1/x)\,dx} = e^{\ln|x|} = x \quad (x > 0)$$
>
> **Step 3 (Multiply by $\mu(x) = x$ and verify exactness)**
> $$(3x^2 y + xy^2)\,dx + (x^3 + x^2 y)\,dy = 0$$
> $$\tilde{M}_y = 3x^2 + 2xy, \quad \tilde{N}_x = 3x^2 + 2xy \implies \text{exact}$$
>
> **Step 4 (Construct $H(x, y)$)**
> $$H(x, y) = \int (3x^2 y + xy^2)\,dx + g(y) = x^3 y + \frac{1}{2}x^2 y^2 + g(y)$$
> $$\frac{\partial H}{\partial y} = x^3 + x^2 y + g'(y) = x^3 + x^2 y \implies g'(y) = 0$$
>
> > [!success] Answer
> > $x^3 y + \dfrac{1}{2}x^2 y^2 = C$ (equivalently $2x^3 y + x^2 y^2 = K$).

## 5. First-order linear differential equations

### 5.1 Homogeneous linear equations and coefficient singularities

> [!info] First-order linear ODE
> A first-order ODE is **linear** if it can be written in standard normalized form as
> $$y' + p(x)y = g(x)$$
> where $p(x)$ and $g(x)$ depend only on the independent variable $x$. The equation is **homogeneous** if $g(x) \equiv 0$ and **nonhomogeneous** otherwise.
>
> *(Kohler & Johnson Sec. 2.2, p. 19)*

For the homogeneous case $y' + p(x)y = 0$, dividing by $y$ and integrating (or multiplying by $e^{P(x)}$ where $P'(x) = p(x)$) yields the complete general solution *(Kohler & Johnson Sec. 2.2, pp. 19-21)*:
$$y(x) = C e^{-\int p(x)\,dx}$$
Unlike nonlinear separable equations, this formula **includes** the zero solution $y \equiv 0$ (set $C = 0$). Furthermore, by Theorem 2.1 in [[ODE Fundamentals and Qualitative Analysis]], the solution is guaranteed to exist and remain unique on the entire open interval $(a, b)$ containing $x_0$ where $p(x)$ and $g(x)$ are continuous.

A discontinuity in $p(x)$ marks a potential singularity, though failure of Theorem 2.1 does not force every curve to blow up. For $ty' + 2y = 0$, normalizing gives $y' + (2/t)y = 0$, so $p(t) = 2/t$ is undefined at $t = 0$. Every nonzero solution $y(t) = C/t^2$ diverges as $t \to 0$, whereas the special initial condition $y(1) = 0$ produces $y(t) \equiv 0$, which stays smooth for all $t \in (-\infty, \infty)$ *(Kohler & Johnson Sec. 2.2, Example 3, pp. 21-22)*.

### 5.2 Nonhomogeneous linear equations and the integrating factor $\mu(x)$

Why does the integrating factor $\mu(x) = e^{\int p(x)\,dx}$ solve every linear equation $y' + p(x)y = g(x)$? Multiply both sides by an unknown multiplier $\mu(x)$ *(Kohler & Johnson Sec. 2.2, pp. 22-24)*:
$$\mu(x)y' + \mu(x)p(x)y = \mu(x)g(x)$$
We want the left-hand side to combine into the single product-rule derivative $\frac{d}{dx}[\mu(x)y] = \mu(x)y' + \mu'(x)y$. Matching the coefficients of $y$ forces $\mu'(x) = \mu(x)p(x)$, whose nonzero solution (taking the integration constant to be $0$, since any nonzero constant multiple cancels out) is:
$$\mu(x) = e^{\int p(x)\,dx}$$
With this multiplier in place, the ODE integrates in one step:
$$\frac{d}{dx}[\mu(x)y] = \mu(x)g(x) \implies y(x) = \frac{1}{\mu(x)}\left(\int \mu(x)g(x)\,dx + C\right)$$

Splitting the parentheses reveals the fundamental **superposition structure** of every linear ODE *(Kohler & Johnson Sec. 2.2, p. 25)*:
$$y(x) = \underbrace{\frac{1}{\mu(x)}\int \mu(x)g(x)\,dx}_{y_p(x)} + \underbrace{\frac{C}{\mu(x)}}_{y_h(x)}$$
Every general solution is the sum of **one particular solution** $y_p(x)$ of the nonhomogeneous equation plus the **general solution** $y_h(x) = C e^{-\int p(x)\,dx}$ of the associated homogeneous equation. This decomposition carries directly into [[Higher-Order Linear ODEs]].

> [!tip] Quick fact
> **Always normalize the coefficient of $y'$ to $1$** before reading $p(x)$. For $xy' + 2y = 4x^3$, $p(x) = 2/x$ (not $2$), so $\mu(x) = e^{\int (2/x)\,dx} = x^2$. When integrating $\int p(x)\,dx$ to form $\mu(x)$, omit $+C$ and drop the absolute-value sign in $e^{\ln|x|} = x$ on a single interval not crossing zero.

![[fo-05-linear-family-and-singularity.webp|560]]
*Behavior of first-order linear ODEs: (a) blow-up at the coefficient singularity $t = 0$ for nonzero curves of $ty' + 2y = 0$ versus the globally defined zero solution; (b) general solution family $y(t) = 2 + Ce^{-t^2}$ of $y' + 2ty = 4t$, showing transient homogeneous decay onto the steady particular solution $y_p = 2$. Based on Kohler & Johnson Sec. 2.2, Fig. 2.2 (p. 22) and Example 4 (pp. 24-25).*

> [!example] Worked Example 7. First-order linear general solution and IVP *(Day 14 DE 1 Lecture Problems, item 12; Kohler & Johnson Sec. 2.2, Example 4, pp. 24-25)*
> (a) Find the general solution of $y' = \dfrac{2y}{x} + 4x^3$ ($x > 0$).
> (b) Solve the IVP $y' + 2ty = 4t$, $y(0) = 5$.
>
> **Basis.** Write in normalized standard form $y' + p(x)y = g(x)$, compute $\mu = e^{\int p}$, rewrite the left side as $(\mu y)'$, and integrate.
>
> **Part (a): Standard form $y' - \frac{2}{x}y = 4x^3$**
> Identify $p(x) = -\frac{2}{x}$ and $g(x) = 4x^3$.
> Compute the integrating factor:
> $$\mu(x) = e^{\int (-2/x)\,dx} = e^{-2\ln x} = x^{-2}$$
> Multiply through and rewrite the left side as a product derivative:
> $$\frac{d}{dx}\left(x^{-2}y\right) = x^{-2}(4x^3) = 4x$$
> Integrate both sides:
> $$x^{-2}y = \int 4x\,dx = 2x^2 + C$$
> Multiply by $x^2$:
> $$y = 2x^4 + Cx^2$$
>
> **Part (b): Standard form $y' + 2ty = 4t$**
> Identify $p(t) = 2t$ and $g(t) = 4t$.
> Compute the integrating factor:
> $$\mu(t) = e^{\int 2t\,dt} = e^{t^2}$$
> Multiply through and rewrite the left side as a product derivative:
> $$\frac{d}{dt}\left(e^{t^2}y\right) = 4te^{t^2}$$
> Integrate (letting $u = t^2$, $du = 2t\,dt$):
> $$e^{t^2}y = 2e^{t^2} + C \implies y(t) = 2 + Ce^{-t^2}$$
> Impose $y(0) = 5$:
> $$5 = 2 + Ce^0 \implies C = 3 \implies y(t) = 2 + 3e^{-t^2}$$
>
> > [!success] Answer
> > (a) $y = 2x^4 + Cx^2$.
> > (b) $y(t) = 2 + 3e^{-t^2}$.

### 5.3 Linear in $x$ as a function of $y$

Board problems frequently disguise a simple linear equation by reversing the roles of $x$ and $y$. If $y$ appears nonlinearly (such as $y^3$, $e^y$, or $\sin y$) while $x$ appears **at most to the first power**, rewrite the equation as
$$\frac{dx}{dy} + P(y)x = Q(y)$$
with integrating factor $\mu(y) = e^{\int P(y)\,dy}$ and solution $\mu(y)x = \int \mu(y)Q(y)\,dy + C$.

> [!example] Worked Example 8. Equation linear in $x$
> Find the general solution of $(x + 2y^3)\frac{dy}{dx} = y$ ($y > 0$).
>
> **Basis.** The term $y^3$ makes the ODE nonlinear in $y$, but $x$ appears only to the first power. Invert the derivative to $dx/dy$.
>
> **Step 1 (Rewrite in standard linear form for $x(y)$)**
> $$\frac{dx}{dy} = \frac{x + 2y^3}{y} = \frac{1}{y}x + 2y^2$$
> $$\frac{dx}{dy} - \frac{1}{y}x = 2y^2$$
>
> **Step 2 (Compute $\mu(y)$ and integrate)**
> $$\mu(y) = e^{\int (-1/y)\,dy} = e^{-\ln y} = \frac{1}{y}$$
> $$\frac{d}{dy}\left(\frac{x}{y}\right) = \frac{1}{y}(2y^2) = 2y$$
> $$\frac{x}{y} = \int 2y\,dy = y^2 + C$$
>
> **Step 3 (Solve for $x$)**
> $$x = y^3 + Cy$$
>
> > [!success] Answer
> > $x = y^3 + Cy$.

## 6. Special nonlinear first-order equations

### 6.1 Bernoulli's equation

> [!info] Bernoulli differential equation
> A **Bernoulli equation** has the form
> $$y' + p(x)y = q(x)y^n$$
> where $n$ is any real number with $n \neq 0$ and $n \neq 1$ (since $n = 0$ and $n = 1$ are already linear).
>
> Linearizing substitution: $v = y^{1-n}$, which transforms the ODE into the first-order linear equation
> $$v' + (1 - n)p(x)v = (1 - n)q(x)$$
>
> *(Kohler & Johnson Sec. 2.5, pp. 52-53)*

The substitution $v = y^{1-n}$ works because dividing $y' + p(x)y = q(x)y^n$ by $y^n$ produces $y^{-n}y' + p(x)y^{1-n} = q(x)$. The derivative of the middle power $y^{1-n}$ is $(1-n)y^{-n}y'$, which matches the leading term up to the constant factor $(1 - n)$ *(Kohler & Johnson Sec. 2.5, p. 52)*. When $n > 0$, dividing by $y^n$ can discard the trivial constant solution $y \equiv 0$; always note it separately if needed.

> [!tip] Quick fact
> Never memorize the signs in the transformed Bernoulli equation blindly: write $v = y^{1-n}$, differentiate to get $v' = (1-n)y^{-n}y'$, and substitute directly. If $n = 3$, then $1 - n = -2$, so the signs of both $p(x)$ and $q(x)$ flip.

> [!example] Worked Example 9. Bernoulli's equation
> Find the general solution of $y' + \dfrac{1}{x}y = x^2 y^3$ for $x > 0$.
>
> **Basis.** Bernoulli form with $p(x) = 1/x$, $q(x) = x^2$, and $n = 3$. Note $y \equiv 0$ is a trivial solution lost upon dividing by $y^3$.
>
> **Step 1 (Set $v = y^{1-n} = y^{-2}$ and linearize)**
> $$v = y^{-2} \implies v' = -2y^{-3}y'$$
> Multiply the ODE by $-2y^{-3}$:
> $$-2y^{-3}y' - \frac{2}{x}y^{-2} = -2x^2$$
> $$v' - \frac{2}{x}v = -2x^2$$
>
> **Step 2 (Solve the linear ODE for $v$)**
> $$\mu(x) = e^{\int (-2/x)\,dx} = x^{-2}$$
> $$\frac{d}{dx}\left(x^{-2}v\right) = x^{-2}(-2x^2) = -2$$
> $$x^{-2}v = -2x + C \implies v = Cx^2 - 2x^3$$
>
> **Step 3 (Back-substitute $v = y^{-2}$)**
> $$y^{-2} = Cx^2 - 2x^3 \implies y = \pm\frac{1}{\sqrt{Cx^2 - 2x^3}}$$
>
> > [!success] Answer
> > $y^{-2} = Cx^2 - 2x^3$ (plus the trivial solution $y \equiv 0$).

### 6.2 Riccati's equation

> [!info] Riccati differential equation
> A **Riccati equation** is a first-order ODE quadratic in $y$:
> $$y' = P(x) + Q(x)y + R(x)y^2$$
> with $R(x) \not\equiv 0$ (if $R \equiv 0$ it is linear; if $P \equiv 0$ it is Bernoulli with $n = 2$).
>
> Reduction when one particular solution $y_1(x)$ is known: set $y = y_1(x) + \dfrac{1}{v(x)}$, which reduces the equation to the first-order linear ODE
> $$v' + [Q(x) + 2R(x)y_1(x)]v = -R(x)$$
>
> *(Kohler & Johnson Sec. 2.6, Exercise 31, p. 61; standard collegiate ODE theory)*

Why does knowing one solution $y_1$ yield the entire general solution? Writing $y = y_1 + u$ cancels the $P(x)$ term because $y_1' = P + Qy_1 + Ry_1^2$; the remainder is a Bernoulli equation $u' - (Q + 2Ry_1)u = Ru^2$ with $n = 2$. Applying the Bernoulli substitution $v = u^{1-2} = 1/u$ in one combined step $y = y_1 + 1/v$ lands straight on a linear ODE in $v$.

> [!example] Worked Example 10. Riccati's equation with a known particular solution
> Solve the Riccati equation $y' = 1 + x^2 - 2xy + y^2$, given that $y_1(x) = x$ is a particular solution.
>
> **Basis.** Verify $y_1 = x$: $y_1' = 1$ and $1 + x^2 - 2x(x) + x^2 = 1$. Apply $y = x + 1/v$.
>
> **Step 1 (Substitute $y = x + v^{-1}$ and $y' = 1 - v^{-2}v'$)**
> $$1 - \frac{v'}{v^2} = 1 + x^2 - 2x\left(x + \frac{1}{v}\right) + \left(x + \frac{1}{v}\right)^2$$
>
> **Step 2 (Expand and simplify the right-hand side)**
> $$1 - \frac{v'}{v^2} = 1 + x^2 - 2x^2 - \frac{2x}{v} + x^2 + \frac{2x}{v} + \frac{1}{v^2} = 1 + \frac{1}{v^2}$$
> Subtract $1$ from both sides and multiply by $-v^2$:
> $$v' = -1$$
>
> **Step 3 (Integrate for $v$ and back-substitute)**
> $$v = C - x$$
> $$y(x) = x + \frac{1}{C - x}$$
>
> > [!success] Answer
> > $y(x) = x + \dfrac{1}{C - x}$ (plus the particular solution $y_1(x) = x$, recovered as $C \to \infty$).

### 6.3 Clairaut's equation and Lagrange's (d'Alembert's) equation

When $y'$ appears nonlinearly inside a function $f(y')$, differentiating the ODE with respect to $x$ eliminates $y$ and produces a simpler equation in $p = y'$.

> [!info] Clairaut's equation and Lagrange's (d'Alembert's) equation
> Let $p = dy/dx$.
> - **Clairaut's equation:** $y = xp + f(p)$, where $f$ is differentiable.
>   - **General solution:** the one-parameter family of straight lines $y = Cx + f(C)$.
>   - **Singular solution (envelope):** obtained by eliminating $p$ between $y = xp + f(p)$ and $x + f'(p) = 0$.
> - **Lagrange's (d'Alembert's) equation:** $y = x\,g(p) + f(p)$ with $g(p) \not\equiv p$. Differentiating with respect to $x$ yields $p = g(p) + [x\,g'(p) + f'(p)]\frac{dp}{dx}$, which is **linear in $x$ as a function of $p$**:
> $$\frac{dx}{dp} + \frac{g'(p)}{g(p) - p}x = -\frac{f'(p)}{g(p) - p}$$
>
> *(Standard collegiate ODE theory; connects to singular solutions in [[ODE Fundamentals and Qualitative Analysis]])*

Differentiating Clairaut's equation $y = xp + f(p)$ with respect to $x$ gives $p = p + [x + f'(p)]\frac{dp}{dx}$, so
$$[x + f'(p)]\frac{dp}{dx} = 0$$
The product vanishes in two ways: either $dp/dx = 0$ (giving $p = C$, hence the straight-line family $y = Cx + f(C)$), or $x + f'(p) = 0$ (giving the parametric envelope curve that is tangent to every line in the general family at a distinct point). This is the exact geometric origin of the **singular solutions** introduced in [[ODE Fundamentals and Qualitative Analysis]].

![[fo-06-clairaut-envelope-and-bernoulli.webp|560]]
*Special nonlinear first-order ODEs: (a) Clairaut's equation $y = xy' - (y')^2$ showing the straight-line general family $y = Cx - C^2$ enveloping the singular parabola $y = x^2/4$; (b) Bernoulli solution curves of $y' + (1/x)y = x^2 y^3$ for $C = 2, 3, 4$, each approaching a vertical asymptote at $x = C/2$, alongside $y \equiv 0$.*

> [!example] Worked Example 11. Clairaut's equation and its singular envelope
> Find both the general solution and the singular solution of $y = xy' - (y')^2$.
>
> **Basis.** Clairaut form $y = xp + f(p)$ with $p = y'$ and $f(p) = -p^2$.
>
> **Step 1 (Differentiate with respect to $x$)**
> $$p = p + (x - 2p)\frac{dp}{dx} \implies (x - 2p)\frac{dp}{dx} = 0$$
>
> **Step 2 (General solution from $dp/dx = 0$)**
> $$p = C \implies y = Cx - C^2$$
>
> **Step 3 (Singular solution from $x - 2p = 0$)**
> $$p = \frac{x}{2}$$
> Substitute $p = x/2$ back into $y = xp - p^2$:
> $$y = x\left(\frac{x}{2}\right) - \left(\frac{x}{2}\right)^2 = \frac{x^2}{2} - \frac{x^2}{4} = \frac{x^2}{4}$$
> Verification: $y' = x/2$, and $x(x/2) - (x/2)^2 = x^2/4 = y$.
>
> > [!success] Answer
> > General solution: $y = Cx - C^2$. Singular solution (envelope): $y = \dfrac{x^2}{4}$.

## 7. Self-checks

> [!question]- 1. When solving $y' = y^2 - 4$ by separation of variables, what solutions are missed by the integrated formula, and how do they appear on the phase line?
> > [!success]- Answer
> > Dividing by $y^2 - 4$ excludes the roots $y \equiv 2$ and $y \equiv -2$. Both are constant equilibrium solutions of the autonomous ODE (on the phase line, $y = -2$ is a sink and $y = 2$ is a source).

> [!question]- 2. Is $(x^2 + y)\,dx + xy\,dy = 0$ a homogeneous first-order ODE? Explain using the scaling test.
> > [!success]- Answer
> > No. Replacing $(x, y)$ by $(tx, ty)$ gives $M(tx, ty) = t^2 x^2 + ty$, which does not factor out a single power $t^n$. The terms $x^2$ (degree 2) and $y$ (degree 1) have different degrees.

> [!question]- 3. Find an integrating factor depending on $y$ alone for $y\,dx + (2x - ye^y)\,dy = 0$, and solve the resulting exact equation.
> > [!success]- Answer
> > Here $M = y$ ($M_y = 1$) and $N = 2x - ye^y$ ($N_x = 2$). Compute $(N_x - M_y)/M = (2 - 1)/y = 1/y$, so $\mu(y) = e^{\int (1/y)\,dy} = y$. Multiplying by $y$ gives $y^2\,dx + (2xy - y^2 e^y)\,dy = 0$, which is exact ($\tilde{M}_y = 2y = \tilde{N}_x$). Integrating gives $H(x, y) = xy^2 - \int y^2 e^y\,dy = xy^2 - (y^2 - 2y + 2)e^y = C$ (using tabular integration by parts from [[Techniques of Integration]]).

> [!question]- 4. Solve the initial value problem $(1 + x^2)y' + 2xy = 4x$, $y(0) = 1$, and evaluate $y(1)$.
> > [!success]- Answer
> > Notice that the left-hand side is already an exact product-rule derivative: $\frac{d}{dx}[(1 + x^2)y] = 4x$ (equivalently, normalizing gives $p(x) = 2x/(1+x^2)$ and $\mu(x) = 1 + x^2$). Integrating gives $(1 + x^2)y = 2x^2 + C$. Using $y(0) = 1$ gives $C = 1$, so $y(x) = \frac{2x^2 + 1}{1 + x^2}$ and $y(1) = \frac{3}{2} = 1.5$.

> [!question]- 5. Transform the Bernoulli equation $y' - 2y = y^3$ into a linear ODE and find its general solution.
> > [!success]- Answer
> > Here $n = 3$, so $v = y^{1-3} = y^{-2}$ and $v' = -2y^{-3}y'$. Multiplying by $-2y^{-3}$ gives $v' + 4v = -2$. With $\mu(x) = e^{4x}$, $(e^{4x}v)' = -2e^{4x} \implies e^{4x}v = -\frac{1}{2}e^{4x} + C$, so $y^{-2} = -\frac{1}{2} + Ce^{-4x}$ (plus $y \equiv 0$).

> [!question]- 6. Solve $\frac{dy}{dx} = \frac{1}{x + e^y}$.
> > [!success]- Answer
> > Invert to $\frac{dx}{dy} = x + e^y \implies \frac{dx}{dy} - x = e^y$, which is linear in $x(y)$ with $\mu(y) = e^{-y}$. Then $(e^{-y}x)' = 1 \implies e^{-y}x = y + C$, so $x = (y + C)e^y$.

> [!question]- 7. Find the general solution and singular solution of the Clairaut equation $y = xy' + \frac{1}{4y'}$.
> > [!success]- Answer
> > Setting $p = y'$ gives the general straight-line family $y = Cx + \frac{1}{4C}$. Differentiating with respect to $x$ gives $\left(x - \frac{1}{4p^2}\right)\frac{dp}{dx} = 0$. From $x = \frac{1}{4p^2}$ ($x > 0$), $p = \pm\frac{1}{2\sqrt{x}}$; substituting into $y = xp + \frac{1}{4p}$ yields $y = \pm\sqrt{x}$, or $y^2 = x$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Separable ODE and numerical IVP evaluation
- **Spot it:** $M(x)N(y)\,dx + P(x)Q(y)\,dy = 0$ or $y' = g(x)h(y)$, often followed by "given $y(x_0) = y_0$, find $y(x_1)$."
- **3-Minute Steps:**
  1. Divide by the cross-factors so $x$ terms sit with $dx$ and $y$ terms sit with $dy$.
  2. Integrate both sides directly; use $\int_{x_0}^{x_1} g(x)\,dx = \int_{y_0}^{y_1} \frac{dy}{h(y)}$ (definite integral form) to skip solving for $C$ on numerical IVPs.
  3. Solve for the target value $y_1$ on the calculator.
- **Traps & conventions:** Never drop the negative sign when integrating $\int \tan x\,dx = -\ln|\cos x|$. Watch for polynomial division when the degree of the numerator in $x$ equals or exceeds the denominator (as in $x/(x+1) = 1 - 1/(x+1)$).
- **Sanity check:** Plug the computed $y(x_1)$ and $x_1$ back into the implicit equation and confirm both sides match the initial constant $C$.

### Pattern 2: Exact ODE and differential grouping
- **Spot it:** Polynomial or trigonometric $M(x, y)\,dx + N(x, y)\,dy = 0$ where $M$ and $N$ are not separable.
- **3-Minute Steps:**
  1. Move all terms to the left side with a $+$ sign between $M\,dx$ and $N\,dy$ (absorb any minus sign into $N$).
  2. Compute $M_y$ and $N_x$ mentally.
  3. If $M_y = N_x$, integrate $M$ with respect to $x$ and add only the $y$-only terms of $\int N\,dy$; set equal to $C$.
  4. If $M_y \neq N_x$, compute $(M_y - N_x)/N$ first; if it depends only on $x$, use $\mu(x) = e^{\int p(x)\,dx}$. Otherwise test $(N_x - M_y)/M$ for $\mu(y)$.
- **Traps & conventions:** Double-counting mixed terms (like $xy$) when adding $\int M\,dx$ and $\int N\,dy$. Always omit repeated cross terms.
- **Sanity check:** Differentiate your final $H(x, y) = C$ implicitly and verify $H_x = M$ and $H_y = N$.

### Pattern 3: First-order linear ODE (in $y$ or in $x$)
- **Spot it:** $y$ and $y'$ appear only to the first power, OR $x$ and $dx/dy$ appear only to the first power.
- **3-Minute Steps:**
  1. Divide through by the leading coefficient to normalize $y' + P(x)y = Q(x)$ (or $dx/dy + P(y)x = Q(y)$).
  2. Compute $\mu = e^{\int P}$ (drop $+C$ and absolute values).
  3. Write $\mu y = \int \mu Q + C$, integrate, and divide by $\mu$.
- **Traps & conventions:** Forgetting to normalize $a(x)y' + b(x)y = c(x)$ before reading $P(x) = b(x)/a(x)$, or forgetting to divide the constant $C$ by $\mu(x)$ at the end ($y = y_p + C/\mu$, never $y_p + C$).
- **Sanity check:** For $a(x)y' + a'(x)y = Q(x)$, spot the exact product rule $(a(x)y)' = Q(x)$ immediately without computing $\mu$.

### Pattern 4: Homogeneous degree-$n$ ODE
- **Spot it:** Every monomial in $M\,dx + N\,dy = 0$ has the same total degree $n$, or functions depend only on $y/x$.
- **3-Minute Steps:**
  1. Pick $y = vx$ if $N$ is simpler, or $x = uy$ if $M$ is simpler.
  2. Substitute and divide out $x^n$ (or $y^n$).
  3. Separate $dx/x$ from the $v$-terms, integrate, and substitute $v = y/x$ back.
- **Traps & conventions:** Algebra sign errors when expanding $N(x, vx)(v\,dx + x\,dv)$, especially when $N$ carries a leading minus sign.
- **Sanity check:** Every term in the final implicit relation must remain homogeneous (or scale cleanly with $C$) if $C$ carries the matching scaling dimension.

### Pattern 5: Bernoulli and special nonlinear substitutions
- **Spot it:** $y' + P(x)y = Q(x)y^n$ (Bernoulli), $y' = F(ax + by + c)$, or $y = xy' + f(y')$ (Clairaut).
- **3-Minute Steps:**
  1. For Bernoulli, set $v = y^{1-n}$ and multiply the normalized ODE by $(1 - n)y^{-n}$ to get $v' + (1-n)P(x)v = (1-n)Q(x)$.
  2. Solve the linear ODE for $v$, then substitute $v = y^{1-n}$.
  3. For Clairaut, read the general solution $y = Cx + f(C)$ on sight; eliminate $p$ from $x + f'(p) = 0$ only if the singular envelope is asked.
- **Traps & conventions:** Using $v = y^{n-1}$ instead of $v = y^{1-n}$, or forgetting the factor $(1 - n)$ on both $P(x)$ and $Q(x)$.
- **Sanity check:** Substitute $v = y^{1-n}$ back into the original ODE at a test point $(x, y)$.

### Pattern 6: Multiple-choice reverse verification (calculator check)
- **Spot it:** Any board MCQ asking "Find the general solution of..." with four explicit or implicit choices A, B, C, D.
- **3-Minute Steps:**
  1. Pick a clean non-special test point, such as $x = 2$, $y = 3$ (avoid $0$ and $1$, where distinct powers collide).
  2. Compute the ODE's required slope $y' = f(2, 3)$ directly from the given equation.
  3. For each choice, solve for $C$ at $(2, 3)$, then differentiate implicitly (or evaluate $(y(2.001) - y(2))/0.001$ on the calculator) and match $y'$.
- **Traps & conventions:** Using $(0, 0)$ or $(1, 1)$ can make two different choices yield the same slope by coincidence. Always test at $(2, 3)$ or $(1.5, 2.3)$.
- **Sanity check:** The unique matching choice must satisfy $f(2, 3)$ to at least 4 significant figures.

## Appendix A. Formula sheet

| Equation type | Standard form | Recognition test | Method / Formula |
|---|---|---|---|
| Separable | $\dfrac{dy}{dx} = g(x)h(y)$ or $m(x)\,dx + n(y)\,dy = 0$ | Factors cleanly into $x$-only and $y$-only parts | $\displaystyle\int \frac{dy}{h(y)} = \int g(x)\,dx + C$; check lost roots $h(y) = 0$ |
| Homogeneous (deg $n$) | $M(x, y)\,dx + N(x, y)\,dy = 0$ | $M(tx, ty) = t^n M$, $N(tx, ty) = t^n N$ | $y = vx$, $dy = v\,dx + x\,dv$ (or $x = uy$ if $M$ is simpler) |
| Linear-combination | $y' = F(ax + by + c)$ | RHS depends only on $ax + by + c$ | $v = ax + by + c \implies v' = a + bF(v)$ (separable) |
| Linear coefficients (intersecting) | $(a_1 x + b_1 y + c_1)\,dx + (a_2 x + b_2 y + c_2)\,dy = 0$ | $\Delta = a_1 b_2 - a_2 b_1 \neq 0$ | Shift $x = X + h$, $y = Y + k$ to intersection $(h, k)$ $\to$ homogeneous |
| Linear coefficients (parallel) | $(a_1 x + b_1 y + c_1)\,dx + (a_2 x + b_2 y + c_2)\,dy = 0$ | $\Delta = a_1 b_2 - a_2 b_1 = 0$ | Set $v = a_1 x + b_1 y$ $\to$ separable |
| Exact | $M(x, y)\,dx + N(x, y)\,dy = 0$ | $\dfrac{\partial M}{\partial y} = \dfrac{\partial N}{\partial x}$ | $H(x, y) = \displaystyle\int M\,dx + g(y) = C$ with $H_y = N$ |
| Integrating factor $\mu(x)$ | $M\,dx + N\,dy = 0$ (non-exact) | $p(x) = \dfrac{M_y - N_x}{N}$ depends only on $x$ | $\mu(x) = e^{\int p(x)\,dx}$; multiply through $\to$ exact |
| Integrating factor $\mu(y)$ | $M\,dx + N\,dy = 0$ (non-exact) | $q(y) = \dfrac{N_x - M_y}{M}$ depends only on $y$ | $\mu(y) = e^{\int q(y)\,dy}$; multiply through $\to$ exact |
| Integrating factor $x^m y^n$ | Monomial non-exact $M\,dx + N\,dy = 0$ | Single-variable IF tests fail | Multiply by $x^m y^n$; equate $(\mu M)_y = (\mu N)_x$ for $(m, n)$ |
| First-order linear (in $y$) | $y' + P(x)y = Q(x)$ | Linear in $y$ and $y'$ | $\mu(x) = e^{\int P(x)\,dx}$, $y = \dfrac{1}{\mu}\left(\displaystyle\int \mu Q\,dx + C\right)$ |
| First-order linear (in $x$) | $\dfrac{dx}{dy} + P(y)x = Q(y)$ | Linear in $x$ and $dx/dy$ | $\mu(y) = e^{\int P(y)\,dy}$, $x = \dfrac{1}{\mu}\left(\displaystyle\int \mu Q\,dy + C\right)$ |
| Bernoulli | $y' + P(x)y = Q(x)y^n$ ($n \neq 0, 1$) | Linear LHS, $y^n$ on RHS | $v = y^{1-n} \implies v' + (1-n)P(x)v = (1-n)Q(x)$ |
| Riccati | $y' = P(x) + Q(x)y + R(x)y^2$ | Quadratic in $y$; $y_1(x)$ known | $y = y_1 + \dfrac{1}{v} \implies v' + (Q + 2Ry_1)v = -R$ |
| Clairaut | $y = xp + f(p)$, $p = y'$ | Linear in $x$ with slope $p$ | General: $y = Cx + f(C)$; Singular: eliminate $p$ from $x + f'(p) = 0$ |
| Lagrange (d'Alembert) | $y = x\,g(p) + f(p)$, $p = y'$ | $g(p) \not\equiv p$ | Differentiate in $x$ $\to$ linear ODE in $x(p)$ |

## Appendix B. Board traps

1. **Forgetting to normalize $y'$ before finding $\mu(x)$.** In $xy' + 2y = x^3$, using $P(x) = 2$ instead of $P(x) = 2/x$ gives $\mu = e^{2x}$ instead of $\mu = x^2$. Always divide by the coefficient of $y'$ first.
2. **Dropping $1/\mu(x)$ on the arbitrary constant $C$.** From $\mu(x)y = \int \mu(x)Q(x)\,dx + C$, dividing by $\mu(x)$ gives $y = y_p(x) + C/\mu(x)$. Writing $y = y_p(x) + C$ fails to satisfy the homogeneous part.
3. **Sign error in $M\,dx - N\,dy = 0$ during the exactness test.** The exactness criterion $\partial M/\partial y = \partial N/\partial x$ applies to $M\,dx + N\,dy = 0$. If the equation has a minus sign before $dy$, include that minus sign inside $N(x, y)$.
4. **Double-counting cross terms in exact equations.** Adding $\int M\,dx$ and $\int N\,dy$ directly counts every mixed term $f(x, y)$ twice. Either use $H_y = N$ systematically or integrate only the $y$-only terms of $N$.
5. **Swapping the numerator sign in the integrating-factor formulas.** $(M_y - N_x)/N$ gives $\mu(x)$; $(N_x - M_y)/M$ gives $\mu(y)$. Reversing the numerator flips the sign of the exponent in $\mu$ and destroys exactness.
6. **Confusing "homogeneous linear" with "homogeneous of degree $n$."** A first-order linear equation $y' + P(x)y = 0$ is homogeneous in the linear-algebra sense (zero forcing); $(x^2 + y^2)\,dx - xy\,dy = 0$ is homogeneous of degree 2 in the scaling sense.
7. **Losing constant solutions when dividing by $h(y)$ or $y^n$.** Dividing by $y^2$ in $y' = 2ty^2$ or by $y^3$ in a Bernoulli equation removes $y \equiv 0$. Check every zero of the divisor against the original ODE.
8. **Assuming the interval of existence of a nonlinear ODE matches the domain of $f(t, y)$.** For $y' = 2ty^2$, $f(t, y)$ is smooth everywhere, yet $y(0) = 1$ blows up at $t = \pm 1$. Only linear ODEs inherit their interval directly from coefficient continuity.
9. **Missing the linear-in-$x$ disguise.** When $y$ appears inside $e^y$, $\sin y$, or $y^3$ while $x$ is linear, trying to solve for $y(x)$ stalls. Invert to $dx/dy$ and solve for $x(y)$ in three lines.
10. **Using $v = y^{n-1}$ instead of $v = y^{1-n}$ in Bernoulli's equation.** The exponent is $1 - n$, not $n - 1$. For $n = 3$, $v = y^{-2}$, and multiplying through flips the signs of both $P(x)$ and $Q(x)$.
11. **Forgetting the singular envelope in Clairaut's equation.** The straight-line family $y = Cx + f(C)$ is only the general solution; board questions on Clairaut equations often ask specifically for the singular solution obtained from $x + f'(p) = 0$.
12. **Printed exponent misprints in review handouts.** In AERC Day 19 p. 2, the IVP $dx/dt + 4x = 0$ with $x(0) = 12$ prints Choice B as $4.03 \times 10^{-4}$ instead of $4.03 \times 10^{-3}$ (compare Day 14 Lecture Problems item 16, which prints the correct $4.03 \times 10^{-3}$). Always recompute exponentials directly on the calculator.[^aerc-exp]

## Appendix C. Source index

### Kohler and Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed.)

| Section and book pages (PDF pages) | Content | Where placed in this pack |
|---|---|---|
| Sec. 2.2, pp. 19-22 (PDF pp. 36-39) | First-order homogeneous linear ODEs, $y = Ce^{-P(t)}$, singularity at $t = 0$ (Example 3, Fig. 2.2) | Section 5.1, Figure 5(a) |
| Sec. 2.2, pp. 22-26 (PDF pp. 39-43) | Nonhomogeneous linear ODEs, integrating factor $\mu(t) = e^{P(t)}$, $y = y_p + y_h$ (Example 4) | Section 5.2, Figure 5(b), Worked Example 7(b) |
| Sec. 2.2, pp. 26-30 (PDF pp. 43-47) | Discontinuous forcing (Example 5) and section exercises | Reference context; piecewise forcing covered in [[Laplace Transforms]] |
| Sec. 2.5, pp. 52-53 (PDF pp. 69-70) | Bernoulli differential equations, substitution $v = y^{1-n}$ | Section 6.1, Worked Example 9 |
| Sec. 2.6, pp. 54-57 (PDF pp. 71-74) | Separable equations, chain-rule derivation, Example 1 ($y' = 2ty^2$) | Section 2.1, Worked Example 1, Figure 2(a) |
| Sec. 2.6, pp. 58-62 (PDF pp. 75-79) | Implicit solutions (Example 3), blow-up, lost equilibria, Riccati Exercise 31 (p. 61) | Section 2.2, Section 6.2, Figure 2(b) |
| Sec. 2.7, pp. 63-69 (PDF pp. 80-86) | Exact ODEs, Theorem 2.4, anti-partial-differentiation (Example 1), integrating factors (Exercise 22, p. 69) | Sections 4.1-4.3, Figure 4, Worked Example 5(a) |

### AERC Mathematics Handout, Day 19 (Differential Equations)

| Page | Content | Where placed in this pack |
|---|---|---|
| p. 1 | Variable separable form $M(x)\,dx + N(y)\,dy = 0$ and sample IVP | Section 2.1 (volume of revolution items belong to [[Applications of Integration]]) |
| p. 2 | Separable IVP $dx/dt + 4x = 0$ (exponent misprint footnoted), homogeneous substitution $y = vx$, exact differential groupings | Sections 2.2, 3.1-3.2, 4.2, Appendix B, footnote `[^aerc-exp]` |
| p. 3 | Homogeneous linear equations with constant coefficients | Not used here; placed in [[Higher-Order Linear ODEs]] |

### Differential Equations 1 Lecture Problems, Day 14

| Items (pages) | Content | Where placed in this pack |
|---|---|---|
| Items 1-8 (pp. 1-2) | Order, degree, linearity, elimination of arbitrary constants | Covered in [[ODE Fundamentals and Qualitative Analysis]] |
| Items 9, 10, 14, 15, 16, 17 (pp. 1-2) | Separable ODEs and numerical IVPs | Section 2.2, Worked Example 2 (items 10, 17), footnote `[^aerc-exp]` (item 16) |
| Item 11 (p. 1) | Exact ODE $(2x - y)\,dx - (x + 4y)\,dy = 0$ | Worked Example 5(b) |
| Item 12 (p. 1) | First-order linear ODE $y' = 2y/x + 4x^3$ | Worked Example 7(a) |
| Item 13 (p. 1) | Homogeneous degree-2 ODE $(x^2 + 6y^2)\,dx - 4xy\,dy = 0$ | Worked Example 3, Figure 3(a) |
| Item 18 (p. 2) | Orthogonal trajectories | Covered in [[Applications of First-Order ODEs]] |

### Figure inventory

| Figure file | Section | Description and source basis |
|---|---|---|
| `fo-01-method-decision-tree.webp` | Section 1.2 | Five-step recognition and solution-method decision flowchart for first-order ODEs |
| `fo-02-separable-blowup-and-implicit.webp` | Section 2.2 | Finite-time blow-up and lost zero root of $y' = 2ty^2$; implicit solution curve of $(2 + \sin y)y' + t = 0$ (Kohler & Johnson Sec. 2.6, Examples 1 and 3) |
| `fo-03-homogeneous-rays-and-shift.webp` | Section 3.3 | Constant-slope rays $y = vx$ of $(x^2 + 6y^2)\,dx - 4xy\,dy = 0$; coordinate shift translating $(h, k) = (1, 2)$ to the origin |
| `fo-04-exact-potential-contours.webp` | Section 4.1 | Potential contours $H(t, y) = y^2 + t\sin y = C$ with orthogonal gradient vectors $\nabla H = (M, N)$ (Kohler & Johnson Sec. 2.7, Example 1) |
| `fo-05-linear-family-and-singularity.webp` | Section 5.2 | Singularity at $t = 0$ for $ty' + 2y = 0$ and $y = y_p + y_h$ family for $y' + 2ty = 4t$ (Kohler & Johnson Sec. 2.2, Fig. 2.2 and Example 4) |
| `fo-06-clairaut-envelope-and-bernoulli.webp` | Section 6.3 | Clairaut tangent-line family and parabolic envelope $y = x^2/4$; Bernoulli curves of $y' + (1/x)y = x^2 y^3$ with vertical asymptotes $x = C/2$ |

[^aerc-exp]: The AERC handout prints Choice B for $dx/dt + 4x = 0$, $x(0) = 12$, find $x(2)$ as "$4.03 \times 10^{-4}$." Evaluating $12e^{-8} = 0.00402555\dots$ gives $4.03 \times 10^{-3}$ (correctly printed as Choice B in Day 14 DE 1 Lecture Problems, item 16). *(AERC Day 19, p. 2)*

[^homog-terminology]: Several Philippine review handouts define a homogeneous differential equation solely as "a type of differential equation in which all the terms have the same degree." That definition describes first-order scaling homogeneity $M(tx, ty) = t^n M(x, y)$ and should not be confused with linear homogeneity ($g(x) \equiv 0$ in $y' + P(x)y = g(x)$ or $y'' + ay' + by = 0$). *(AERC Day 19, p. 2; Kohler & Johnson Sec. 2.2, p. 19)*
