---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Calculus 2
semester: 1st Year - 2nd Semester
topic: "Integral calculus"
subtopic: ["Integral calculus — fundamentals", "Integration methods & theorems"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 8 Integral Calculus (book pp. 195-203, PDF pp. 109-113: general properties, power, logarithm, exponential, trigonometric, hyperbolic, inverse trigonometric, and inverse hyperbolic integral formulas)"
  - "DAY 12 Integral Calculus 1, Lecture Problems (problems 1-5)"
  - "DAY 12 Integral Calculus 1, Take-Home Problems (problems 5-7, 11-12, 17, 19-22, 24, 27-30, 35, 45, 49, 51, 53, 57, 59, 65, 69, 76-77, 90, 94, 99)"
  - "MESL Math_3 Summary Sheet (p. 1: mean/average value mv and root-mean-square RMS integral definitions)"
tags:
  - Integral-calculus
  - Antiderivatives
  - Riemann-sums
  - Fundamental-theorem-of-calculus
  - U-substitution
  - Average-value
needs:
  - "[[Differentiation Fundamentals and Techniques]]"
  - "[[Differentials, Newton-Raphson and Indeterminate Forms]]"
---

# Foundations of integration

> [!abstract] Overview
> - **Section 1 (Antiderivatives and the indefinite integral):** reversing differentiation, the constant of integration $C$, family of integral curves, linearity, the power and logarithm rules, algebraic rewriting, and solving initial-value problems.
> - **Section 2 (Standard integral formulas):** exponential, trigonometric, half-angle, inverse trigonometric, hyperbolic, and inverse hyperbolic antiderivatives, with domain restrictions and source errata flagged.
> - **Section 3 (Sigma notation, Riemann sums, and the definite integral):** closed-form power sums, Left, Right, and Midpoint Riemann sums, Darboux upper and lower sums, definition of the Riemann integral, signed versus total area, and definite-integral properties.
> - **Section 4 (Fundamental Theorem of Calculus, Net Change, and Mean Value Theorem):** FTC Parts 1 and 2 (differentiating variable-limit integrals and evaluating definite integrals), the Net Change Theorem for motion and cost, Mean Value Theorem for Integrals, average value, and root-mean-square (RMS) value.
> - **Section 5 (Integration by $u$-substitution and symmetry rules):** indefinite and definite $u$-substitution with limit changes, algebraic back-substitution, and even/odd symmetry on symmetric intervals $[-a, a]$.
> - **Worked examples and review tools:** 10 multi-part worked examples verified in SymPy, 7 folded self-checks, the 3-Minute Solving Guide, Appendix A (formula sheet), Appendix B (board traps), and Appendix C (source index). Integration by parts, trigonometric powers, trigonometric substitution, partial fractions, improper integrals, and numerical quadrature belong to Calculus 2 Pack 2; areas, volumes, arc length, work, fluid pressure, centroids, and moments of inertia belong to Pack 3; parametric/polar calculus, infinite series, and multiple integrals belong to Packs 4 through 6.

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 8 (book pp. 195–203, cited as Capote & Mandawe p. NN); DAY 12 *Integral Calculus 1* Lecture Problems and Take-Home Problems (cited by day and problem number); and the MESL `Math_3` formula summary (p. 1, cited as Math_3 p. 1). Standard theorems and Riemann-sum definitions follow a collegiate integral calculus sequence where the Philippine reviewers print only formula tables and problem sets.

**How to read this pack.** Sections 1 and 2 reverse the derivative table from [[Differentiation Fundamentals and Techniques]] and cover every elementary integration item in DAY 12. Section 3 builds the definite integral from finite sums before Section 4 connects summation to antiderivatives via the Fundamental Theorem of Calculus. Section 5 teaches $u$-substitution and symmetry shortcuts, which resolve nearly half of all timed board integrals.

**Assumed background.** Algebraic factoring, rational exponents, and logarithm laws ([[Algebra and Equations]]); Pythagorean and half-angle trigonometric identities ([[Plane and Spherical Trigonometry]]); derivative rules for algebraic, trigonometric, exponential, inverse trigonometric, and hyperbolic functions ([[Differentiation Fundamentals and Techniques]]); continuity and the Mean Value Theorem for derivatives ([[Differential Geometry of Plane Curves and Foundational Theorems]]); differentials $du = g'(x)\,dx$ ([[Differentials, Newton-Raphson and Indeterminate Forms]]).

---

## 1. Antiderivatives and the indefinite integral

### 1.1 Antiderivatives and the constant of integration

Integration begins as the inverse of differentiation: given a rate of change or slope function $f(x)$, find a function $F(x)$ whose derivative returns $f(x)$.

> [!info] Antiderivative and indefinite integral
> A function $F$ is an **antiderivative** (or **primitive function**) of $f$ on an interval $I$ if $F'(x) = f(x)$ for every $x$ in $I$.
>
> Because any constant $C$ differentiates to zero, if $F(x)$ is one antiderivative of $f(x)$ on an interval $I$, then every antiderivative of $f$ on $I$ has the form $F(x) + C$. The **indefinite integral** (or **primitive integral**) is the family of all such antiderivatives:
> $$\int f(x)\,dx = F(x) + C \iff \frac{d}{dx}\bigl[F(x) + C\bigr] = f(x)$$
> Here $\int$ is the integral sign, $f(x)$ is the **integrand**, $dx$ identifies the variable of integration, and $C$ is the **constant of integration**.

> [!tip] Quick fact
> - **Terminology:** "primitive integral" and "antiderivative" refer to the indefinite integral $\int f(x)\,dx = F(x) + C$, where no numeric limits are imposed on $x$.
> - **Differential check:** if $y' = f(x)$ and $y = \phi(x)$, then $\phi(x) = \int f(x)\,dx + C$ *(DAY 12 Lecture #1)*. Any proposed integral answer can be checked on the board by differentiating it back to the integrand.
> - **Vertical-shift geometry:** changing $C$ shifts the graph of $F(x)$ vertically without changing its slope at any $x$. The result is a family of parallel curves.

![[c2-1-01.png|480]]
*(a) Family of antiderivatives $y(x) = \frac{1}{2}e^{2x} - x^2 + C$ separated vertically by $\Delta C$; the condition $y(1) = 1$ selects $C^* = 2 - \frac{1}{2}e^2$ (DAY 12 Lecture #2). (b) Slope field of $y' = e^{2x} - 2x$ showing identical slopes along every vertical line $x = x_0$.*

### 1.2 Linearity, power rule, and logarithm rule

Integration inherits linearity directly from differentiation *(Capote & Mandawe p. 195)*:

$$\int a\,f(x)\,dx = a \int f(x)\,dx \qquad (a \text{ is any constant})$$

$$\int \bigl[u(x) \pm v(x)\bigr]\,dx = \int u(x)\,dx \pm \int v(x)\,dx$$

Two rules handle every power of $u$:

- **Power rule ($n \neq -1$):**
  $$\int u^n\,du = \frac{u^{n+1}}{n+1} + C \qquad (n \neq -1)$$
- **Logarithm rule ($n = -1$):**[^abs-log]
  $$\int \frac{du}{u} = \int u^{-1}\,du = \ln|u| + C \qquad (u \neq 0)$$

> [!note] No general product or quotient rule for integrals
> Unlike differentiation, the integral of a product is **not** the product of the integrals, and the integral of a quotient is **not** the quotient of the integrals. For expressions such as $\dfrac{x^3 + x + 4}{x^2}$ or $\dfrac{x + 1}{\sqrt{x}}$, divide each numerator term by the single-term denominator first to rewrite the integrand as a sum of powers $x^n$.

### 1.3 Initial-value problems (finding $C$)

When an indefinite integral models a physical curve, velocity, or cost function, a single known condition $(x_0, y_0)$ fixes $C$ uniquely. Integrate first with $+C$, substitute $x = x_0$ and $y = y_0$, and solve for $C$.

> [!example] Worked Example 1. Power rule, algebraic rewrite, and finding the constant $C$
> Evaluate each integral or determine the constant of integration:  
> **(a)** $\displaystyle\int \frac{x^3 + x + 4}{x^2}\,dx$ *(DAY 12 Lecture #3; Take-Home #19)*;  
> **(b)** $\displaystyle\int \frac{x + 1}{\sqrt{x}}\,dx$ *(DAY 12 Take-Home #29)* and $\displaystyle\int x\sqrt{x}\,dx$ *(DAY 12 Take-Home #99)*;  
> **(c)** Find $C$ if $y(x) = \displaystyle\int (e^{2x} - 2x)\,dx$ and $y = 1$ when $x = 1$ *(DAY 12 Lecture #2)*.
>
> **Basis.** Split single-term denominators into fractional powers before applying $\int x^n\,dx = \frac{x^{n+1}}{n+1} + C$ ($n \neq -1$) and $\int x^{-1}\,dx = \ln|x| + C$.
>
> **(a) $\displaystyle\int \frac{x^3 + x + 4}{x^2}\,dx$:**
> Split term by term ($x \neq 0$):
> $$\frac{x^3 + x + 4}{x^2} = x + \frac{1}{x} + 4x^{-2}$$
> Integrate each term:
> $$\int \left(x + \frac{1}{x} + 4x^{-2}\right)dx = \frac{x^2}{2} + \ln|x| + 4\frac{x^{-1}}{-1} + C = \frac{x^2}{2} + \ln|x| - \frac{4}{x} + C$$
>
> **(b) $\displaystyle\int \frac{x + 1}{\sqrt{x}}\,dx$ and $\displaystyle\int x\sqrt{x}\,dx$:**
> Rewrite the first integrand using $x^{1/2}$:
> $$\frac{x + 1}{x^{1/2}} = x^{1/2} + x^{-1/2}$$
> $$\int \left(x^{1/2} + x^{-1/2}\right)dx = \frac{x^{3/2}}{3/2} + \frac{x^{1/2}}{1/2} + C = \frac{2}{3}x^{3/2} + 2x^{1/2} + C$$
> Rewrite the second integrand as $x^{3/2}$:
> $$\int x\sqrt{x}\,dx = \int x^{3/2}\,dx = \frac{x^{5/2}}{5/2} + C = \frac{2}{5}x^{5/2} + C$$
>
> **(c) Constant of integration for $y(x) = \displaystyle\int (e^{2x} - 2x)\,dx$ with $y(1) = 1$:**
> Integrate term by term (using $\int e^{kx}\,dx = \frac{1}{k}e^{kx} + C$):
> $$y(x) = \frac{1}{2}e^{2x} - x^2 + C$$
> Substitute $x = 1$ and $y = 1$:
> $$1 = \frac{1}{2}e^{2(1)} - (1)^2 + C$$
> Solve for $C$:
> $$C = 1 + 1 - \frac{1}{2}e^2 = 2 - \frac{1}{2}e^2 = \frac{1}{2}\left(4 - e^2\right)$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{x^2}{2} + \ln|x| - \dfrac{4}{x} + C}$  
> > (b) $\boxed{\dfrac{2}{3}x^{3/2} + 2x^{1/2} + C}$ and $\boxed{\dfrac{2}{5}x^{5/2} + C}$  
> > (c) $\boxed{C = \dfrac{1}{2}(4 - e^2) \approx -1.6945}$

---

## 2. Standard integral formulas

Every basic derivative formula from [[Differentiation Fundamentals and Techniques]] reverses directly into a standard integral formula. When the inner argument is a linear function $u = kx + b$ ($k \neq 0$), substitute $dx = du/k$ so the antiderivative picks up a factor of $1/k$.

### 2.1 Exponential integrals

$$\int e^u\,du = e^u + C \qquad \text{and} \qquad \int a^u\,du = \frac{a^u}{\ln a} + C \quad (a > 0,\; a \neq 1)$$

*(Capote & Mandawe pp. 195–196)*

> [!tip] Quick fact
> - **Natural vs. general base:** $\int e^u\,du$ keeps the factor $1$ because $\ln e = 1$; for any other positive base $a \neq 1$, divide by $\ln a$ (never multiply by $\ln a$).
> - **Linear inner argument:** $\int e^{kx}\,dx = \dfrac{1}{k}e^{kx} + C$ and $\int a^{kx}\,dx = \dfrac{a^{kx}}{k\ln a} + C$.

### 2.2 Trigonometric and half-angle integrals

The six trigonometric antiderivatives and basic squared forms reverse standard derivatives or use Pythagorean and half-angle identities *(Capote & Mandawe pp. 196–197)*:

| Integral | Antiderivative | Source / identity used |
|---|---|---|
| $\displaystyle\int \sin u\,du$ | $-\cos u + C$ | Derivative of $-\cos u$ [^sin-typo] |
| $\displaystyle\int \cos u\,du$ | $\sin u + C$ | Derivative of $\sin u$ |
| $\displaystyle\int \tan u\,du$ | $-\ln\lvert\cos u\rvert + C = \ln\lvert\sec u\rvert + C$ | $\tan u = \sin u / \cos u$ [^abs-log] |
| $\displaystyle\int \cot u\,du$ | $\ln\lvert\sin u\rvert + C = -\ln\lvert\csc u\rvert + C$ | $\cot u = \cos u / \sin u$ |
| $\displaystyle\int \sec u\,du$ | $\ln\lvert\sec u + \tan u\rvert + C = \ln\left\lvert\tan\left(\dfrac{u}{2} + \dfrac{\pi}{4}\right)\right\rvert + C$ | Multiply by $\frac{\sec u + \tan u}{\sec u + \tan u}$ |
| $\displaystyle\int \csc u\,du$ | $\ln\lvert\csc u - \cot u\rvert + C = \ln\left\lvert\tan\dfrac{u}{2}\right\rvert + C$ | Multiply by $\frac{\csc u - \cot u}{\csc u - \cot u}$ |
| $\displaystyle\int \sec^2 u\,du$ | $\tan u + C$ | Derivative of $\tan u$ |
| $\displaystyle\int \csc^2 u\,du$ | $-\cot u + C$ | Derivative of $-\cot u$ |
| $\displaystyle\int \sec u \tan u\,du$ | $\sec u + C$ | Derivative of $\sec u$ |
| $\displaystyle\int \csc u \cot u\,du$ | $-\csc u + C$ | Derivative of $-\csc u$ |
| $\displaystyle\int \tan^2 u\,du$ | $\tan u - u + C$ | $\tan^2 u = \sec^2 u - 1$ |
| $\displaystyle\int \cot^2 u\,du$ | $-\cot u - u + C$ | $\cot^2 u = \csc^2 u - 1$ |
| $\displaystyle\int \sin^2 u\,du$ | $\dfrac{u}{2} - \dfrac{\sin 2u}{4} + C = \dfrac{1}{2}(u - \sin u\cos u) + C$ | $\sin^2 u = \dfrac{1 - \cos 2u}{2}$ |
| $\displaystyle\int \cos^2 u\,du$ | $\dfrac{u}{2} + \dfrac{\sin 2u}{4} + C = \dfrac{1}{2}(u + \sin u\cos u) + C$ | $\cos^2 u = \dfrac{1 + \cos 2u}{2}$ |

> [!tip] Quick fact
> - **Half-angle shortcut for squared sines and cosines:** $\int \sin^2(kx)\,dx = \dfrac{x}{2} - \dfrac{\sin(2kx)}{4k} + C$ and $\int \cos^2(kx)\,dx = \dfrac{x}{2} + \dfrac{\sin(2kx)}{4k} + C$. Both formulas double the angle from $kx$ to $2kx$ and carry a $4k$ denominator on the sine term.
> - **Never integrate $\tan^2 u$ as $\frac{1}{3}\tan^3 u$:** $\sec^2 u\,du$ is missing, so rewrite $\tan^2 u = \sec^2 u - 1$ first *(DAY 12 Take-Home #65)*.

> [!example] Worked Example 2. Trigonometric identities and half-angle forms
> Evaluate each indefinite integral:  
> **(a)** $\displaystyle\int \tan^2 x\,dx$ *(DAY 12 Take-Home #65)*;  
> **(b)** $\displaystyle\int \cos^2(2x)\,dx$ *(DAY 12 Take-Home #12)*;  
> **(c)** $\displaystyle\int \sqrt{1 - \cos x}\,dx$ *(DAY 12 Lecture #5; Take-Home #11)*.
>
> **Basis.** Convert $\tan^2 x$ with the Pythagorean identity, reduce $\cos^2(2x)$ with the power-reducing identity, and simplify $\sqrt{1 - \cos x}$ with the half-angle identity $\sin^2(x/2) = \frac{1 - \cos x}{2}$.
>
> **(a) $\displaystyle\int \tan^2 x\,dx$:**
> Substitute $\tan^2 x = \sec^2 x - 1$:
> $$\int (\sec^2 x - 1)\,dx = \tan x - x + C$$
>
> **(b) $\displaystyle\int \cos^2(2x)\,dx$:**
> Apply $\cos^2 \theta = \dfrac{1 + \cos(2\theta)}{2}$ with $\theta = 2x$:
> $$\int \cos^2(2x)\,dx = \int \frac{1 + \cos(4x)}{2}\,dx$$
> Integrate term by term:
> $$\frac{1}{2}x + \frac{1}{2}\cdot\frac{\sin(4x)}{4} + C = \frac{1}{2}x + \frac{1}{8}\sin(4x) + C$$
>
> **(c) $\displaystyle\int \sqrt{1 - \cos x}\,dx$:**
> Use $1 - \cos x = 2\sin^2(x/2)$:
> $$\sqrt{1 - \cos x} = \sqrt{2\sin^2(x/2)} = \sqrt{2}\,\left|\sin\left(\frac{x}{2}\right)\right|$$
> On the principal interval $0 \le x \le 2\pi$, $\sin(x/2) \ge 0$, so $|\sin(x/2)| = \sin(x/2)$:
> $$\int \sqrt{2}\sin\left(\frac{x}{2}\right)dx = \sqrt{2}\cdot\frac{-\cos(x/2)}{1/2} + C = -2\sqrt{2}\cos\left(\frac{x}{2}\right) + C$$
> (When $2\pi < x < 4\pi$, $\sin(x/2) < 0$, so the antiderivative becomes $+2\sqrt{2}\cos(x/2) + C$; Philippine board keys take the principal branch $0 \le x \le 2\pi$.)
>
> > [!success] Answer
> > (a) $\boxed{\tan x - x + C}$  
> > (b) $\boxed{\dfrac{1}{2}x + \dfrac{1}{8}\sin(4x) + C}$  
> > (c) $\boxed{-2\sqrt{2}\cos\left(\dfrac{x}{2}\right) + C}$ (on $0 \le x \le 2\pi$)

![[c2-1-02.png|480]]
*(a) Bounded integrand $f(x) = \frac{4}{8 + 2x^2} = \frac{2}{4 + x^2}$ and its antiderivative $\arctan(x/2)$ approaching $\pm \pi/2$ (DAY 12 Take-Home #20). (b) Half-angle integrand $\sqrt{1 - \cos x} = \sqrt{2}\,|\sin(x/2)|$ matching $\sqrt{2}\sin(x/2)$ on $[0, 2\pi]$ before flipping sign at $x = 2\pi$ (DAY 12 Lecture #5).*

### 2.3 Inverse trigonometric and inverse hyperbolic forms

Three quadratic denominator patterns produce inverse trigonometric functions directly ($a > 0$) *(Capote & Mandawe pp. 200–201)*:

$$\int \frac{du}{\sqrt{a^2 - u^2}} = \arcsin\frac{u}{a} + C \qquad (|u| < a)$$

$$\int \frac{du}{a^2 + u^2} = \frac{1}{a}\arctan\frac{u}{a} + C$$

$$\int \frac{du}{u\sqrt{u^2 - a^2}} = \frac{1}{a}\operatorname{arcsec}\frac{|u|}{a} + C \qquad (|u| > a)$$

> [!note] Sign convention in $\int \frac{du}{u\sqrt{u^2 - a^2}}$ and source errata
> Capote & Mandawe (p. 201) write $\frac{1}{a}\operatorname{arcsec}\frac{u}{a} + C$, which holds for $u > a$; writing $|u|$ makes the formula valid for $u < -a$ as well when $\operatorname{arcsec}$ uses the standard principal range $[0, \pi]$. The inverse-trig antiderivatives $\int \arcsin(u/a)\,du$ through $\int \operatorname{arccsc}(u/a)\,du$ listed on Capote & Mandawe pp. 201–202 come from integration by parts (Pack 2) and contain a misprint in formula VIII.8.[^arcsec-typo]

Hyperbolic derivatives reverse in the same way, and three related quadratic denominators produce inverse hyperbolic or logarithmic forms *(Capote & Mandawe pp. 199–200, 202–203)*:

| Integral | Antiderivative | Domain / notes |
|---|---|---|
| $\displaystyle\int \sinh u\,du$ | $\cosh u + C$ | all real $u$ |
| $\displaystyle\int \cosh u\,du$ | $\sinh u + C$ | all real $u$ |
| $\displaystyle\int \tanh u\,du$ | $\ln(\cosh u) + C$ | all real $u$ ($\cosh u \ge 1$) |
| $\displaystyle\int \coth u\,du$ | $\ln\lvert\sinh u\rvert + C$ | $u \neq 0$ [^abs-log] |
| $\displaystyle\int \operatorname{sech} u\,du$ | $\arcsin(\tanh u) + C = 2\arctan(e^u) + C$ | all real $u$ |
| $\displaystyle\int \operatorname{csch} u\,du$ | $\ln\left\lvert\tanh\dfrac{u}{2}\right\rvert + C = -2\operatorname{arccoth}(e^u) + C$ | $u \neq 0$ [^csch-typo] |
| $\displaystyle\int \operatorname{sech}^2 u\,du$ | $\tanh u + C$ | all real $u$ |
| $\displaystyle\int \operatorname{csch}^2 u\,du$ | $-\coth u + C$ | $u \neq 0$ |
| $\displaystyle\int \operatorname{sech} u\tanh u\,du$ | $-\operatorname{sech} u + C$ | all real $u$ |
| $\displaystyle\int \operatorname{csch} u\coth u\,du$ | $-\operatorname{csch} u + C$ | $u \neq 0$ |
| $\displaystyle\int \frac{du}{\sqrt{u^2 + a^2}}$ | $\operatorname{arcsinh}\frac{u}{a} + C = \ln\left(u + \sqrt{u^2 + a^2}\right) + C$ | $a > 0$, all real $u$ |
| $\displaystyle\int \frac{du}{a^2 - u^2}$ | $\dfrac{1}{a}\operatorname{arctanh}\frac{u}{a} + C \;\;(|u|<a) = \dfrac{1}{2a}\ln\left\lvert\dfrac{a+u}{a-u}\right\rvert + C$ | $u \neq \pm a$ |
| $\displaystyle\int \frac{du}{u^2 - a^2}$ | $-\dfrac{1}{a}\operatorname{arccoth}\frac{u}{a} + C \;\;(|u|>a) = \dfrac{1}{2a}\ln\left\lvert\dfrac{u-a}{u+a}\right\rvert + C$ | $u \neq \pm a$ [^inv-hyp-typo] |

> [!tip] Quick fact
> - **Match $a^2$ and $u^2$ carefully:** in $\int \frac{dx}{a^2 + k^2 x^2}$, let $u = kx$ so $du = k\,dx$; never read $a$ as the coefficient of $x^2$ when the coefficient is not $1$.
> - **Log vs. $\arctan$ distinction:** $\int \frac{x\,dx}{a^2 + x^2}$ uses $u = a^2 + x^2$ to give $\frac{1}{2}\ln(a^2 + x^2) + C$, whereas $\int \frac{dx}{a^2 + x^2}$ (constant numerator) gives $\frac{1}{a}\arctan\frac{x}{a} + C$.

> [!example] Worked Example 3. Inverse trigonometric and general exponential integrals
> Evaluate each indefinite integral:  
> **(a)** $\displaystyle\int \frac{4}{8 + 2x^2}\,dx$ *(DAY 12 Take-Home #20)*;[^lec4-typo]  
> **(b)** $\displaystyle\int \frac{dx}{\sqrt{9 - 4x^2}}$;  
> **(c)** $\displaystyle\int 2^{3x}\,dx$.
>
> **Basis.** Factor out leading constants to match $\frac{1}{a^2 + u^2}$, $\frac{1}{\sqrt{a^2 - u^2}}$, and $a^u$, and scale $du$ by the derivative of the inner linear term.
>
> **(a) $\displaystyle\int \frac{4}{8 + 2x^2}\,dx$:**
> Factor $2$ from the denominator and simplify the constant ratio:
> $$\int \frac{4}{2(4 + x^2)}\,dx = \int \frac{2}{2^2 + x^2}\,dx = 2\int \frac{dx}{2^2 + x^2}$$
> Apply $\int \frac{du}{a^2 + u^2} = \frac{1}{a}\arctan\frac{u}{a} + C$ with $a = 2$ and $u = x$:
> $$2\left(\frac{1}{2}\arctan\frac{x}{2}\right) + C = \arctan\frac{x}{2} + C$$
>
> **(b) $\displaystyle\int \frac{dx}{\sqrt{9 - 4x^2}}$:**
> Identify $a = 3$ and $u = 2x$, so $du = 2\,dx \implies dx = \frac{1}{2}du$:
> $$\int \frac{dx}{\sqrt{3^2 - (2x)^2}} = \frac{1}{2}\int \frac{du}{\sqrt{3^2 - u^2}} = \frac{1}{2}\arcsin\left(\frac{2x}{3}\right) + C \qquad \left(|x| < \frac{3}{2}\right)$$
>
> **(c) $\displaystyle\int 2^{3x}\,dx$:**
> Let $u = 3x$, so $du = 3\,dx \implies dx = \frac{1}{3}du$:
> $$\int 2^{3x}\,dx = \frac{1}{3}\int 2^u\,du = \frac{1}{3}\cdot\frac{2^u}{\ln 2} + C = \frac{2^{3x}}{3\ln 2} + C$$
>
> > [!success] Answer
> > (a) $\boxed{\arctan\left(\dfrac{x}{2}\right) + C}$  
> > (b) $\boxed{\dfrac{1}{2}\arcsin\left(\dfrac{2x}{3}\right) + C}$  
> > (c) $\boxed{\dfrac{2^{3x}}{3\ln 2} + C}$

---

## 3. Sigma notation, Riemann sums, and the definite integral

### 3.1 Sigma notation and closed-form power sums

> [!info] Sigma notation
> For any indexed sequence $a_m, a_{m+1}, \dots, a_n$ with integers $m \le n$, **sigma notation** writes the finite sum compactly as:
> $$\sum_{i=m}^{n} a_i = a_m + a_{m+1} + \cdots + a_n$$
> where $i$ is the dummy index of summation, $m$ is the lower limit, and $n$ is the upper limit.

Four power-sum identities evaluate Riemann sums of polynomials in closed form:

$$\sum_{i=1}^{n} c = c\,n \qquad \sum_{i=1}^{n} i = \frac{n(n+1)}{2}$$

$$\sum_{i=1}^{n} i^2 = \frac{n(n+1)(2n+1)}{6} \qquad \sum_{i=1}^{n} i^3 = \left[\frac{n(n+1)}{2}\right]^2$$

> [!tip] Quick fact
> - **Leading-term shortcut for limits:** as $n \to \infty$, $\sum_{i=1}^n i^k = \dfrac{n^{k+1}}{k+1} + O(n^k)$. Dividing by $n^{k+1}$ immediately yields $\dfrac{1}{k+1}$.
> - **Index independence:** $\sum_{i=1}^n a_i$ and $\sum_{k=1}^n a_k$ represent the same sum; constant factors pull outside ($\sum c\,a_i = c\sum a_i$), and sums split term by term.

### 3.2 Partitions, Riemann sums, and Darboux sums

Divide a closed interval $[a, b]$ into $n$ subintervals by choosing partition points $a = x_0 < x_1 < \cdots < x_n = b$. The $i$-th subinterval $[x_{i-1}, x_i]$ has width $\Delta x_i = x_i - x_{i-1}$, and the **mesh** (or norm) of the partition is $\|P\| = \max_{1 \le i \le n} \Delta x_i$. For a regular (equal-width) partition:

$$\Delta x = \frac{b - a}{n}, \qquad x_i = a + i\,\Delta x \quad (i = 0, 1, \dots, n)$$

> [!info] Riemann sum and Darboux sums
> Choose one sample point $x_i^* \in [x_{i-1}, x_i]$ in each subinterval. The **Riemann sum** of $f$ for the partition $P$ is:
> $$S(P, f) = \sum_{i=1}^{n} f(x_i^*)\,\Delta x_i$$
> Three standard choices on a uniform partition are:
> - **Left Riemann sum ($L_n$):** $x_i^* = x_{i-1} = a + (i-1)\Delta x$
> - **Right Riemann sum ($R_n$):** $x_i^* = x_i = a + i\,\Delta x$
> - **Midpoint Riemann sum ($M_n$):** $x_i^* = \bar{x}_i = \frac{1}{2}(x_{i-1} + x_i)$
>
> For a bounded function $f$ on $[a, b]$, let $m_i = \inf_{x \in [x_{i-1}, x_i]} f(x)$ and $M_i = \sup_{x \in [x_{i-1}, x_i]} f(x)$. The **lower Darboux sum** $L(P, f) = \sum_{i=1}^n m_i\,\Delta x_i$ and **upper Darboux sum** $U(P, f) = \sum_{i=1}^n M_i\,\Delta x_i$ bracket every Riemann sum: $L(P, f) \le S(P, f) \le U(P, f)$.

![[c2-1-03.png|540]]
*Left ($L_4 = 3.75$), Right ($R_4 = 5.75$), and Midpoint ($M_4 = 4.625$) Riemann sums for $f(x) = x^2 + 1$ on $[0, 2]$ compared with the exact integral $14/3 \approx 4.667$.*

### 3.3 The Riemann integral and definite-integral properties

> [!info] Definite integral (Riemann integral)
> If the limit of all Riemann sums exists as the mesh $\|P\| \to 0$ (equivalently, $\sup_P L(P, f) = \inf_P U(P, f)$), then $f$ is **Riemann integrable** on $[a, b]$, and its **definite integral** from $a$ to $b$ is:
> $$\int_a^b f(x)\,dx = \lim_{\|P\| \to 0} \sum_{i=1}^{n} f(x_i^*)\,\Delta x_i$$
> Here $a$ is the **lower limit**, $b$ is the **upper limit**, and $x$ is a dummy variable ($\int_a^b f(x)\,dx = \int_a^b f(t)\,dt$).

**Integrability theorem.** Every function that is **continuous** on $[a, b]$, or **bounded with at most finitely many jump discontinuities** on $[a, b]$, is Riemann integrable on $[a, b]$.

**Algebraic properties of definite integrals:**

| Property | Identity | Geometric / physical meaning |
|---|---|---|
| Zero-width interval | $\displaystyle\int_a^a f(x)\,dx = 0$ | Zero interval width gives zero net area |
| Reversing limits | $\displaystyle\int_b^a f(x)\,dx = -\int_a^b f(x)\,dx$ | Reversing orientation flips the sign |
| Constant function | $\displaystyle\int_a^b c\,dx = c(b - a)$ | Rectangle of height $c$ and base $b - a$ |
| Linearity | $\displaystyle\int_a^b \bigl[c\,f(x) \pm d\,g(x)\bigr]\,dx = c\int_a^b f(x)\,dx \pm d\int_a^b g(x)\,dx$ | Scaling and superposition of areas |
| Interval additivity | $\displaystyle\int_a^b f(x)\,dx = \int_a^c f(x)\,dx + \int_c^b f(x)\,dx$ | Adjacent intervals combine (valid for any order of $a, b, c$ where $f$ is integrable) |
| Non-negativity & comparison | $f(x) \ge g(x)$ on $[a, b] \implies \displaystyle\int_a^b f(x)\,dx \ge \int_a^b g(x)\,dx$ | Preserves inequalities when $a \le b$ |
| Bounds | $m \le f(x) \le M$ on $[a, b] \implies m(b-a) \le \displaystyle\int_a^b f(x)\,dx \le M(b-a)$ | Bracketed between min and max rectangles |
| Triangle inequality | $\displaystyle\left\lvert\int_a^b f(x)\,dx\right\rvert \le \int_a^b \lvert f(x)\rvert\,dx \quad (a \le b)$ | Net signed area cannot exceed total area |

> [!tip] Quick fact
> - **Signed area vs. total area:** $\int_a^b f(x)\,dx$ counts regions below the $x$-axis as **negative** (net signed area), whereas total geometric area between $y = f(x)$ and the $x$-axis equals $\int_a^b |f(x)|\,dx$. On $[0, 2\pi]$, $\int_0^{2\pi} \sin x\,dx = 0$, while total area equals $\int_0^{2\pi} |\sin x|\,dx = 4$ *(DAY 12 Take-Home #17)*.
> - **Read the limit order literally:** if a problem says "from $-6$ to $-10$", the lower limit is $-6$ and the upper limit is $-10$, which reverses the standard left-to-right orientation and flips the sign *(DAY 12 Take-Home #94)*.

> [!example] Worked Example 4. Computing Riemann sums and the exact integral limit
> Consider $f(x) = x^2 + 1$ on $[0, 2]$.  
> **(a)** Compute $L_4$, $R_4$, and $M_4$ using $n = 4$ equal subintervals.  
> **(b)** Evaluate the exact definite integral $\displaystyle\int_0^2 (x^2 + 1)\,dx = \lim_{n \to \infty} R_n$ from the Riemann-sum definition.
>
> **Basis.** Partition $[0, 2]$ uniformly with $\Delta x = \frac{b - a}{n}$ and apply $\sum_{i=1}^n i^2 = \frac{n(n+1)(2n+1)}{6}$.
>
> **(a) Finite Riemann sums for $n = 4$:**
> Subinterval width:
> $$\Delta x = \frac{2 - 0}{4} = 0.5$$
> Partition points: $x_0 = 0,\; x_1 = 0.5,\; x_2 = 1.0,\; x_3 = 1.5,\; x_4 = 2.0$.
> Left sum $L_4$ (sample at $0, 0.5, 1.0, 1.5$):
> $$L_4 = 0.5\bigl[(0^2 + 1) + (0.5^2 + 1) + (1.0^2 + 1) + (1.5^2 + 1)\bigr] = 0.5(1 + 1.25 + 2 + 3.25) = 0.5(7.5) = 3.75$$
> Right sum $R_4$ (sample at $0.5, 1.0, 1.5, 2.0$):
> $$R_4 = 0.5\bigl[(0.5^2 + 1) + (1.0^2 + 1) + (1.5^2 + 1) + (2.0^2 + 1)\bigr] = 0.5(1.25 + 2 + 3.25 + 5) = 0.5(11.5) = 5.75$$
> Midpoint sum $M_4$ (sample at $0.25, 0.75, 1.25, 1.75$):
> $$M_4 = 0.5\bigl[(0.25^2 + 1) + (0.75^2 + 1) + (1.25^2 + 1) + (1.75^2 + 1)\bigr] = 0.5(1.0625 + 1.5625 + 2.5625 + 4.0625) = 0.5(9.25) = 4.625$$
>
> **(b) Exact limit $\lim_{n\to\infty} R_n$:**
> For $n$ subintervals, $\Delta x = \dfrac{2}{n}$ and right endpoints are $x_i = 0 + i\Delta x = \dfrac{2i}{n}$:
> $$R_n = \sum_{i=1}^{n} \left[\left(\frac{2i}{n}\right)^2 + 1\right]\frac{2}{n} = \frac{8}{n^3}\sum_{i=1}^{n} i^2 + \frac{2}{n}\sum_{i=1}^{n} 1$$
> Substitute the power-sum formulas:
> $$R_n = \frac{8}{n^3}\cdot\frac{n(n+1)(2n+1)}{6} + \frac{2}{n}\cdot n = \frac{4}{3}\left(1 + \frac{1}{n}\right)\left(2 + \frac{1}{n}\right) + 2$$
> Take the limit as $n \to \infty$:
> $$\int_0^2 (x^2 + 1)\,dx = \lim_{n \to \infty} R_n = \frac{4}{3}(1)(2) + 2 = \frac{8}{3} + 2 = \frac{14}{3} \approx 4.667$$
>
> > [!success] Answer
> > (a) $\boxed{L_4 = 3.75,\quad R_4 = 5.75,\quad M_4 = 4.625}$  
> > (b) $\boxed{\int_0^2 (x^2 + 1)\,dx = \dfrac{14}{3} \approx 4.667}$

> [!example] Worked Example 5. Signed area, total geometric area, and reversed limits
> **(a)** Evaluate $\displaystyle\int_{\pi/2}^{\pi} \sin(2x)\,dx$ *(DAY 12 Take-Home #57)*, and contrast the signed integral $\displaystyle\int_0^{2\pi} \sin x\,dx$ with the total area bounded by $y = \sin x$ on $[0, 2\pi]$ *(DAY 12 Take-Home #17)*.  
> **(b)** Evaluate $\displaystyle\int_{-6}^{-10} \frac{dx}{x + 2}$ *(DAY 12 Take-Home #94)*.
>
> **Basis.** Apply antiderivatives with exact signed limits for definite integrals; split at zeros of the integrand to compute total geometric area $\int_a^b |f(x)|\,dx$.
>
> **(a) $\displaystyle\int_{\pi/2}^{\pi} \sin(2x)\,dx$ and signed vs. total area of $\sin x$:**
> $$\int_{\pi/2}^{\pi} \sin(2x)\,dx = \left[-\frac{1}{2}\cos(2x)\right]_{\pi/2}^{\pi} = -\frac{1}{2}\cos(2\pi) - \left(-\frac{1}{2}\cos\pi\right) = -\frac{1}{2}(1) + \frac{1}{2}(-1) = -1$$
> For $y = \sin x$ on $[0, 2\pi]$:
> $$\int_0^{2\pi} \sin x\,dx = \bigl[-\cos x\bigr]_0^{2\pi} = (-1) - (-1) = 0 \quad (\text{net signed area})$$
> Because $\sin x \ge 0$ on $[0, \pi]$ and $\sin x \le 0$ on $[\pi, 2\pi]$, total geometric area equals:
> $$\int_0^{2\pi} |\sin x|\,dx = \int_0^{\pi} \sin x\,dx - \int_{\pi}^{2\pi} \sin x\,dx = \bigl[-\cos x\bigr]_0^{\pi} - \bigl[-\cos x\bigr]_{\pi}^{2\pi} = (1 - (-1)) - ((-1) - 1) = 2 + 2 = 4$$
>
> **(b) Reversed limits $\displaystyle\int_{-6}^{-10} \frac{dx}{x + 2}$:**
> Note that $x + 2$ stays strictly negative across $[-10, -6]$, so $1/(x+2)$ is continuous on the interval (the singularity $x = -2$ lies outside it). Using $\int \frac{du}{u} = \ln|u| + C$:
> $$\int_{-6}^{-10} \frac{dx}{x + 2} = \Bigl[\ln|x + 2|\Bigr]_{-6}^{-10} = \ln|-10 + 2| - \ln|-6 + 2| = \ln 8 - \ln 4 = \ln\frac{8}{4} = \ln 2$$
> (By contrast, integrating left-to-right from $-10$ to $-6$ gives $\int_{-10}^{-6} \frac{dx}{x+2} = -\ln 2$; the phrase "from $-6$ to $-10$" sets the lower limit to $-6$ and upper limit to $-10$.)
>
> > [!success] Answer
> > (a) $\displaystyle\int_{\pi/2}^{\pi} \sin(2x)\,dx = \boxed{-1}$; $\displaystyle\int_0^{2\pi} \sin x\,dx = \boxed{0}$ (signed) vs. total area $= \boxed{4}$  
> > (b) $\boxed{\ln 2}$

---

## 4. Fundamental Theorem of Calculus, Net Change, and Mean Value Theorem

### 4.1 Fundamental Theorem of Calculus (Parts 1 and 2)

The Fundamental Theorem of Calculus (FTC) links differentiation (rates) and definite integration (accumulation) into inverse operations.

> [!info] Fundamental Theorem of Calculus (FTC)
> Let $f$ be continuous on $[a, b]$.
> - **Part 1 (Differentiating an accumulation function):** If $g(x) = \displaystyle\int_a^x f(t)\,dt$ for $x \in [a, b]$, then $g$ is continuous on $[a, b]$, differentiable on $(a, b)$, and:
> $$g'(x) = \frac{d}{dx}\int_a^x f(t)\,dt = f(x)$$
> When both limits are differentiable functions $u(x)$ and $v(x)$ whose values remain in the domain where $f$ is continuous, the Chain Rule and interval additivity give the **Leibniz variable-limit form**:
> $$\frac{d}{dx}\int_{u(x)}^{v(x)} f(t)\,dt = f\bigl(v(x)\bigr)\,v'(x) - f\bigl(u(x)\bigr)\,u'(x)$$
> - **Part 2 (Evaluation Theorem):** If $F$ is any antiderivative of $f$ on $[a, b]$ ($F'(x) = f(x)$), then:
> $$\int_a^b f(x)\,dx = F(b) - F(a) = \Bigl[F(x)\Bigr]_a^b$$

![[c2-1-04.png|480]]
*(a) FTC Part 1: adding a narrow strip of width $\Delta x$ increases the accumulated area $A(x)$ by $\Delta A \approx f(x)\,\Delta x$, so $A'(x) = f(x)$. (b) Mean Value Theorem for Integrals: on $[1, 4]$, the area under $f(x) = x^2$ equals $21$, matching the rectangle of width $3$ and mean height $f_{\text{avg}} = 7 = f(\sqrt{7})$.*

### 4.2 Net Change Theorem

Writing $f(t) = F'(t)$ inside FTC Part 2 yields the **Net Change Theorem**: the integral of a rate of change over $[a, b]$ equals the net change in the quantity itself:

$$\int_a^b F'(t)\,dt = F(b) - F(a)$$

Key engineering interpretations:
- **Kinematics:** $\int_{t_1}^{t_2} v(t)\,dt = s(t_2) - s(t_1)$ is **net displacement**, whereas $\int_{t_1}^{t_2} |v(t)|\,dt$ is **total distance traveled**. Similarly, $\int_{t_1}^{t_2} a(t)\,dt = v(t_2) - v(t_1)$ is net change in velocity.
- **Fluid flow:** if $Q'(t)$ is volumetric flow rate ($\text{m}^3/\text{s}$), then $\int_{t_1}^{t_2} Q'(t)\,dt$ is net volume accumulated ($\text{m}^3$).
- **Economics / cost:** if $C'(x)$ is marginal cost ($\text{PHP/unit}$), then total cost at production $x$ is $C(x) = C(0) + \int_0^x C'(t)\,dt$.

### 4.3 Mean Value Theorem for Integrals, average value, and RMS value

> [!info] Mean Value Theorem for Integrals, average value, and RMS value
> If $f$ is continuous on $[a, b]$ ($a < b$), there exists at least one point $c \in (a, b)$ such that:
> $$\int_a^b f(x)\,dx = f(c)(b - a) \iff f(c) = \frac{1}{b - a}\int_a^b f(x)\,dx$$
> - The **mean (or average) value** of $f$ on $[a, b]$ is *(Math_3 p. 1)*:
> $$mv = f_{\text{avg}} = \frac{1}{b - a}\int_a^b f(x)\,dx$$
> - The **root-mean-square (RMS) value** of $f$ on $[a, b]$ is *(Math_3 p. 1)*:
> $$\text{RMS} = f_{\text{rms}} = \sqrt{\frac{1}{b - a}\int_a^b \bigl[f(x)\bigr]^2\,dx}$$
>
> Units: $f_{\text{avg}}$ and $f_{\text{rms}}$ carry the same units as $f(x)$.

> [!tip] Quick fact
> - **Never drop the derivative factors in FTC Part 1:** $\frac{d}{dx}\int_a^{x^2} f(t)\,dt = f(x^2)\cdot(2x)$, not $f(x^2)$; when the variable $x$ is in the **lower** limit $\int_x^b f(t)\,dt$, the derivative carries a minus sign: $-f(x)$.
> - **Continuity requirement for FTC Part 2:** FTC Part 2 requires $f$ to be continuous on the entire closed interval $[a, b]$ (or integrable with a continuous antiderivative). Applying $[-1/x]_{-1}^1 = -2$ to $\int_{-1}^1 x^{-2}\,dx$ is invalid because $x^{-2}$ blows up at $x = 0$ and the integral diverges to $+\infty$.
> - **RMS vs. average of a sinusoid:** over a full period $[0, 2\pi]$, a pure AC wave $V_m\sin(\omega t)$ has average value $0$, half-cycle average value $\frac{2}{\pi}V_m \approx 0.6366\,V_m$, and RMS value $\frac{V_m}{\sqrt{2}} \approx 0.7071\,V_m$.

> [!example] Worked Example 6. FTC Part 1 and Net Change Theorem
> **(a)** Find $\dfrac{d}{dx}\displaystyle\int_x^{x^2} \sqrt{t^3 + 1}\,dt$.  
> **(b)** The velocity of a body is $v(t) = \sin(\pi t)\text{ m/s}$, where $t$ is in seconds. Find the distance covered between $t = \frac{1}{4}\text{ s}$ and $t = \frac{1}{2}\text{ s}$ *(DAY 12 Take-Home #59)*.  
> **(c)** A company's marginal cost function is $C'(x) = 125 + 10x - \frac{x^2}{9}$ pesos/unit, with fixed cost $C(0) = 250\text{ pesos}$. Find the total cost $C(15)$ of producing $15$ units.
>
> **Basis.** Apply the variable-limit FTC Part 1 in (a) and the Net Change Theorem $\Delta F = \int_a^b F'(t)\,dt$ in (b) and (c).
>
> **(a) Differentiating $\displaystyle\int_x^{x^2} \sqrt{t^3 + 1}\,dt$:**
> Here $f(t) = \sqrt{t^3 + 1}$, upper limit $v(x) = x^2$ ($v'(x) = 2x$), and lower limit $u(x) = x$ ($u'(x) = 1$):
> $$\frac{d}{dx}\int_x^{x^2} \sqrt{t^3 + 1}\,dt = f(x^2)\cdot(2x) - f(x)\cdot(1)$$
> Substitute $t = x^2$ and $t = x$:
> $$\frac{d}{dx}\int_x^{x^2} \sqrt{t^3 + 1}\,dt = 2x\sqrt{(x^2)^3 + 1} - \sqrt{x^3 + 1} = 2x\sqrt{x^6 + 1} - \sqrt{x^3 + 1}$$
>
> **(b) Distance traveled from $t = \frac{1}{4}\text{ s}$ to $t = \frac{1}{2}\text{ s}$:**
> On $\left[\frac{1}{4}, \frac{1}{2}\right]$, $\pi t \in \left[\frac{\pi}{4}, \frac{\pi}{2}\right]$, so $v(t) = \sin(\pi t) > 0$ (no reversal of direction) and distance equals displacement:
> $$s = \int_{1/4}^{1/2} \sin(\pi t)\,dt = \left[-\frac{1}{\pi}\cos(\pi t)\right]_{1/4}^{1/2}$$
> Evaluate at the limits:
> $$s = -\frac{1}{\pi}\cos\left(\frac{\pi}{2}\right) - \left(-\frac{1}{\pi}\cos\left(\frac{\pi}{4}\right)\right) = 0 + \frac{1}{\pi}\left(\frac{\sqrt{2}}{2}\right) = \frac{\sqrt{2}}{2\pi}\text{ m} \approx 0.2251\text{ m}$$
>
> **(c) Total cost at $x = 15$ units:**
> By the Net Change Theorem:
> $$C(15) = C(0) + \int_0^{15} \left(125 + 10x - \frac{x^2}{9}\right)dx = 250 + \left[125x + 5x^2 - \frac{x^3}{27}\right]_0^{15}$$
> Substitute $x = 15$:
> $$C(15) = 250 + 125(15) + 5(15^2) - \frac{15^3}{27} = 250 + 1875 + 1125 - 125 = 3125\text{ pesos}$$
>
> > [!success] Answer
> > (a) $\boxed{2x\sqrt{x^6 + 1} - \sqrt{x^3 + 1}}$  
> > (b) $\boxed{\dfrac{\sqrt{2}}{2\pi}\text{ m} \approx 0.2251\text{ m}}$  
> > (c) $\boxed{3125\text{ pesos}}$

> [!example] Worked Example 7. Average value, RMS value, and the Mean Value Theorem for Integrals
> **(a)** Find the half-cycle average value and RMS value of the alternating voltage $v(t) = V_m \sin(\omega t)$ over $[0, \pi/\omega]$.  
> **(b)** Find the average value of $f(x) = x^2$ on $[1, 4]$, and find the point $c \in (1, 4)$ guaranteed by the Mean Value Theorem for Integrals.
>
> **Basis.** Apply $f_{\text{avg}} = \frac{1}{b-a}\int_a^b f(x)\,dx$ and $f_{\text{rms}} = \sqrt{\frac{1}{b-a}\int_a^b [f(x)]^2\,dx}$.
>
> **(a) Average and RMS values of $v(t) = V_m\sin(\omega t)$ on $[0, \pi/\omega]$:**
> Interval width: $b - a = \dfrac{\pi}{\omega} - 0 = \dfrac{\pi}{\omega}$.
> Average value:
> $$v_{\text{avg}} = \frac{\omega}{\pi}\int_0^{\pi/\omega} V_m \sin(\omega t)\,dt = \frac{\omega V_m}{\pi}\left[-\frac{\cos(\omega t)}{\omega}\right]_0^{\pi/\omega} = \frac{V_m}{\pi}\bigl(-\cos\pi + \cos 0\bigr) = \frac{2V_m}{\pi} \approx 0.6366\,V_m$$
> Mean-square value (using $\sin^2(\omega t) = \frac{1 - \cos(2\omega t)}{2}$):
> $$\overline{v^2} = \frac{\omega}{\pi}\int_0^{\pi/\omega} V_m^2 \frac{1 - \cos(2\omega t)}{2}\,dt = \frac{\omega V_m^2}{2\pi}\left[t - \frac{\sin(2\omega t)}{2\omega}\right]_0^{\pi/\omega} = \frac{\omega V_m^2}{2\pi}\left(\frac{\pi}{\omega} - 0\right) = \frac{V_m^2}{2}$$
> Take the square root:
> $$v_{\text{rms}} = \sqrt{\frac{V_m^2}{2}} = \frac{V_m}{\sqrt{2}} \approx 0.7071\,V_m$$
>
> **(b) Average value and MVT point $c$ for $f(x) = x^2$ on $[1, 4]$:**
> $$f_{\text{avg}} = \frac{1}{4 - 1}\int_1^4 x^2\,dx = \frac{1}{3}\left[\frac{x^3}{3}\right]_1^4 = \frac{1}{9}(64 - 1) = \frac{63}{9} = 7$$
> Solve $f(c) = f_{\text{avg}}$ with $c \in (1, 4)$:
> $$c^2 = 7 \implies c = \sqrt{7} \approx 2.646 \in (1, 4)$$
>
> > [!success] Answer
> > (a) $\boxed{v_{\text{avg}} = \dfrac{2V_m}{\pi} \approx 0.6366\,V_m,\quad v_{\text{rms}} = \dfrac{V_m}{\sqrt{2}} \approx 0.7071\,V_m}$  
> > (b) $\boxed{f_{\text{avg}} = 7,\quad c = \sqrt{7} \approx 2.646}$

---

## 5. Integration by $u$-substitution and symmetry rules

### 5.1 Indefinite $u$-substitution

$u$-substitution reverses the Chain Rule of differentiation by replacing a composite inner expression $g(x)$ and its differential $g'(x)\,dx$ with a single variable $u$ and $du$.

> [!info] Integration by $u$-substitution (indefinite form)
> If $u = g(x)$ is differentiable with continuous derivative $g'(x)$, and $F$ is an antiderivative of $f$, then $du = g'(x)\,dx$ gives:
> $$\int f\bigl(g(x)\bigr)\,g'(x)\,dx = \int f(u)\,du = F(u) + C = F\bigl(g(x)\bigr) + C$$

**Four-step board workflow for indefinite $u$-substitution:**
1. **Pick $u = g(x)$:** look for an "inside" expression (under a radical, inside a trig/exponential/hyperbolic argument, in an exponent, or in a denominator) whose derivative $g'(x)$ matches the remaining factor outside up to a constant multiple.
2. **Compute $du = g'(x)\,dx$** and isolate the matching factor (e.g., $x\,dx = \frac{1}{4}\,du$).
3. **Substitute completely into $u$:** no $x$ may remain in the integrand; if an extra linear $x$ remains (as in $\int x\sqrt{x+1}\,dx$), express $x$ in terms of $u$ ($x = u - 1$) before integrating.
4. **Integrate in $u$ and back-substitute $u = g(x)$** at the end; include $+C$.

> [!tip] Quick fact
> - **Logarithmic quotient rule:** whenever the numerator is a constant multiple $k$ of the denominator's derivative, $\int \frac{k\,g'(x)}{g(x)}\,dx = k\ln|g(x)| + C$ directly without writing out $u$.
> - **Never pull a variable factor outside the integral sign:** constants ($4$, $1/2$, $a$) pull across $\int$; variables ($x$, $e^x$, $\cos x$) never do.

> [!example] Worked Example 8. Indefinite $u$-substitution across algebraic, trig, hyperbolic, and exponential forms
> Evaluate each indefinite integral:  
> **(a)** $\displaystyle\int x\sin(2x^2 + 7)\,dx$ *(DAY 12 Take-Home #30)* and $\displaystyle\int x\cos(2x^2 + 7)\,dx$ *(DAY 12 Take-Home #69)*;  
> **(b)** $\displaystyle\int \frac{\ln x}{x}\,dx$ *(DAY 12 Take-Home #51)*;  
> **(c)** $\displaystyle\int \cosh(2x)\sinh^2(2x)\,dx$ *(DAY 12 Take-Home #6)*;  
> **(d)** $\displaystyle\int e^{x + e^x}\,dx$ *(DAY 12 Take-Home #77)*;  
> **(e)** $\displaystyle\int \frac{\sin(4x)}{\cos^5(4x)}\,dx$ *(DAY 12 Take-Home #90)* and $\displaystyle\int \cot^3(ax)\csc^2(ax)\,dx$ *(DAY 12 Take-Home #76)*.
>
> **Basis.** Identify the composite inner function $u = g(x)$, verify that $du = g'(x)\,dx$ absorbs the remaining factor up to a constant, integrate with respect to $u$, and back-substitute.
>
> **(a) $\displaystyle\int x\sin(2x^2 + 7)\,dx$ and $\displaystyle\int x\cos(2x^2 + 7)\,dx$:**
> Let $u = 2x^2 + 7 \implies du = 4x\,dx \implies x\,dx = \frac{1}{4}\,du$:
> $$\int x\sin(2x^2 + 7)\,dx = \frac{1}{4}\int \sin u\,du = -\frac{1}{4}\cos u + C = -\frac{1}{4}\cos(2x^2 + 7) + C$$
> $$\int x\cos(2x^2 + 7)\,dx = \frac{1}{4}\int \cos u\,du = \frac{1}{4}\sin u + C = \frac{1}{4}\sin(2x^2 + 7) + C$$
>
> **(b) $\displaystyle\int \frac{\ln x}{x}\,dx$:**
> Let $u = \ln x \implies du = \frac{1}{x}\,dx$ ($x > 0$):
> $$\int \frac{\ln x}{x}\,dx = \int u\,du = \frac{1}{2}u^2 + C = \frac{1}{2}\ln^2 x + C$$
>
> **(c) $\displaystyle\int \cosh(2x)\sinh^2(2x)\,dx$:**
> Let $u = \sinh(2x) \implies du = 2\cosh(2x)\,dx \implies \cosh(2x)\,dx = \frac{1}{2}\,du$:
> $$\int \cosh(2x)\sinh^2(2x)\,dx = \frac{1}{2}\int u^2\,du = \frac{1}{2}\cdot\frac{u^3}{3} + C = \frac{1}{6}\sinh^3(2x) + C$$
>
> **(d) $\displaystyle\int e^{x + e^x}\,dx$:**
> Split the exponent using $e^{A + B} = e^A e^B$: $e^{x + e^x} = e^{e^x} e^x$. Let $u = e^x \implies du = e^x\,dx$:
> $$\int e^{x + e^x}\,dx = \int e^{e^x}\,e^x\,dx = \int e^u\,du = e^u + C = e^{e^x} + C$$
>
> **(e) $\displaystyle\int \frac{\sin(4x)}{\cos^5(4x)}\,dx$ and $\displaystyle\int \cot^3(ax)\csc^2(ax)\,dx$:**
> First integral: let $u = \cos(4x) \implies du = -4\sin(4x)\,dx \implies \sin(4x)\,dx = -\frac{1}{4}\,du$:
> $$\int \cos^{-5}(4x)\sin(4x)\,dx = -\frac{1}{4}\int u^{-5}\,du = -\frac{1}{4}\left(\frac{u^{-4}}{-4}\right) + C = \frac{1}{16}u^{-4} + C = \frac{1}{16}\sec^4(4x) + C$$
> Second integral ($a \neq 0$): let $u = \cot(ax) \implies du = -a\csc^2(ax)\,dx \implies \csc^2(ax)\,dx = -\frac{1}{a}\,du$:
> $$\int \cot^3(ax)\csc^2(ax)\,dx = -\frac{1}{a}\int u^3\,du = -\frac{1}{4a}u^4 + C = -\frac{1}{4a}\cot^4(ax) + C$$
>
> > [!success] Answer
> > (a) $\boxed{-\dfrac{1}{4}\cos(2x^2 + 7) + C}$ and $\boxed{\dfrac{1}{4}\sin(2x^2 + 7) + C}$  
> > (b) $\boxed{\dfrac{1}{2}\ln^2 x + C}$  
> > (c) $\boxed{\dfrac{1}{6}\sinh^3(2x) + C}$  
> > (d) $\boxed{e^{e^x} + C}$  
> > (e) $\boxed{\dfrac{1}{16}\sec^4(4x) + C}$ and $\boxed{-\dfrac{1}{4a}\cot^4(ax) + C}$

### 5.2 Definite $u$-substitution (changing limits)

When evaluating a definite integral by $u$-substitution, update the limits of integration directly to $u$-values:

$$\int_a^b f\bigl(g(x)\bigr)\,g'(x)\,dx = \int_{g(a)}^{g(b)} f(u)\,du$$

Once $a$ and $b$ are converted to $g(a)$ and $g(b)$, do not back-substitute $x$. Evaluate the $u$-antiderivative directly between $u = g(a)$ and $u = g(b)$.

> [!example] Worked Example 9. Definite $u$-substitution with limit change and algebraic rewrite
> Evaluate each definite integral:  
> **(a)** $\displaystyle\int_0^2 x^2\sqrt{1 + x^3}\,dx$ *(DAY 12 Take-Home #35)*;  
> **(b)** $\displaystyle\int_0^1 \frac{x}{x^2 + 2}\,dx$ *(DAY 12 Take-Home #5)*;  
> **(c)** $\displaystyle\int_0^{\pi/2} \sin^7 x \cos x\,dx$ *(DAY 12 Take-Home #7)*;  
> **(d)** $\displaystyle\int_0^1 \frac{e^x - 1}{e^x + 1}\,dx$ *(DAY 12 Take-Home #49)*;[^th49-typo]  
> **(e)** $\displaystyle\int_0^2 \frac{dx}{3x + 4}$ *(DAY 12 Take-Home #53)*.
>
> **Basis.** Change the limits $x \mapsto u(x)$ alongside $dx \mapsto du/u'(x)$, or rewrite rational exponential integrands before applying $\int \frac{du}{u} = \ln|u| + C$.
>
> **(a) $\displaystyle\int_0^2 x^2\sqrt{1 + x^3}\,dx$:**
> Let $u = 1 + x^3 \implies du = 3x^2\,dx \implies x^2\,dx = \frac{1}{3}\,du$.
> Limits: $x = 0 \implies u = 1$; $x = 2 \implies u = 1 + 8 = 9$.
> $$\int_1^9 \frac{1}{3}u^{1/2}\,du = \frac{1}{3}\left[\frac{2}{3}u^{3/2}\right]_1^9 = \frac{2}{9}\left(9^{3/2} - 1^{3/2}\right) = \frac{2}{9}(27 - 1) = \frac{52}{9}$$
>
> **(b) $\displaystyle\int_0^1 \frac{x}{x^2 + 2}\,dx$:**
> Let $u = x^2 + 2 \implies du = 2x\,dx \implies x\,dx = \frac{1}{2}\,du$.
> Limits: $x = 0 \implies u = 2$; $x = 1 \implies u = 3$.
> $$\frac{1}{2}\int_2^3 \frac{du}{u} = \frac{1}{2}\Bigl[\ln u\Bigr]_2^3 = \frac{1}{2}\ln\frac{3}{2} \approx 0.2027$$
>
> **(c) $\displaystyle\int_0^{\pi/2} \sin^7 x \cos x\,dx$:**
> Let $u = \sin x \implies du = \cos x\,dx$.
> Limits: $x = 0 \implies u = 0$; $x = \pi/2 \implies u = 1$.
> $$\int_0^1 u^7\,du = \left[\frac{u^8}{8}\right]_0^1 = \frac{1}{8}$$
>
> **(d) $\displaystyle\int_0^1 \frac{e^x - 1}{e^x + 1}\,dx$:**
> Rewrite the numerator by adding and subtracting $e^x$ (or divide by $1$):
> $$\frac{e^x - 1}{e^x + 1} = \frac{2e^x - (e^x + 1)}{e^x + 1} = \frac{2e^x}{e^x + 1} - 1$$
> Integrate using $u = e^x + 1$ ($du = e^x\,dx$; $x=0 \to u=2$, $x=1 \to u=e+1$):
> $$\int_0^1 \left(\frac{2e^x}{e^x + 1} - 1\right)dx = \Bigl[2\ln(e^x + 1) - x\Bigr]_0^1 = \bigl(2\ln(e + 1) - 1\bigr) - \bigl(2\ln 2 - 0\bigr) = 2\ln\left(\frac{e + 1}{2}\right) - 1 \approx 0.2402$$
>
> **(e) $\displaystyle\int_0^2 \frac{dx}{3x + 4}$:**
> Let $u = 3x + 4 \implies du = 3\,dx$; $x = 0 \implies u = 4$, $x = 2 \implies u = 10$:
> $$\frac{1}{3}\int_4^{10} \frac{du}{u} = \frac{1}{3}\ln\frac{10}{4} = \frac{1}{3}\ln(2.5) \approx 0.3054$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{52}{9}}$  
> > (b) $\boxed{\dfrac{1}{2}\ln\dfrac{3}{2} \approx 0.203}$  
> > (c) $\boxed{\dfrac{1}{8}}$  
> > (d) $\boxed{2\ln\left(\dfrac{e + 1}{2}\right) - 1 \approx 0.2402}$  
> > (e) $\boxed{\dfrac{1}{3}\ln\left(\dfrac{5}{2}\right) \approx 0.305}$

### 5.3 Symmetry rules on $[-a, a]$

When the integration interval $[-a, a]$ is symmetric about the origin, check parity before integrating:

> [!info] Even and odd symmetry rules
> Let $f$ be continuous on the symmetric interval $[-a, a]$.
> - **Even function** ($f(-x) = f(x)$):
> $$\int_{-a}^{a} f(x)\,dx = 2\int_0^a f(x)\,dx$$
> - **Odd function** ($f(-x) = -f(x)$):
> $$\int_{-a}^{a} f(x)\,dx = 0$$

![[c2-1-05.png|480]]
*(a) Even function $f(x) = 3x^2 - 1$ on $[-2, 2]$: equal signed areas on $[-2, 0]$ and $[0, 2]$ double the half-interval integral. (b) Odd function $g(x) = x^3 + x^5 + \sin x$ on $[-1, 1]$: opposite signed areas $-A$ and $+A$ cancel to zero.*

> [!tip] Quick fact
> - **Parity algebra:** odd $\times$ odd $=$ even, even $\times$ even $=$ even, and odd $\times$ even $=$ odd. Odd powers ($x, x^3, x^5$), $\sin x$, and $\tan x$ are odd; even powers ($1, x^2, x^4$), $|x|$, and $\cos x$ are even.
> - **Split mixed sums:** break $\int_{-a}^a (\text{odd terms} + \text{even terms})\,dx$ so the odd terms vanish immediately and the remaining even terms integrate over $[0, a]$ with factor $2$.

> [!example] Worked Example 10. Symmetry on symmetric intervals $[-a, a]$
> Evaluate each definite integral using parity:  
> **(a)** $\displaystyle\int_{-1}^{1} (x^3 + x^5 + \sin x)\,dx$;  
> **(b)** $\displaystyle\int_{-2}^{2} (x^3\cos x + 3x^2 - 1)\,dx$.
>
> **Basis.** Verify $f(-x) = \pm f(x)$ on $[-a, a]$; drop odd terms to $0$ and double even terms over $[0, a]$.
>
> **(a) $\displaystyle\int_{-1}^{1} (x^3 + x^5 + \sin x)\,dx$:**
> Test parity:
> $$g(-x) = (-x)^3 + (-x)^5 + \sin(-x) = -(x^3 + x^5 + \sin x) = -g(x)$$
> Because $g$ is continuous and odd on $[-1, 1]$, the integral equals $0$ immediately.
>
> **(b) $\displaystyle\int_{-2}^{2} (x^3\cos x + 3x^2 - 1)\,dx$:**
> Check each term:
> - $x^3\cos x$: $(-x)^3\cos(-x) = -x^3\cos x$ (odd $\times$ even $=$ odd), so $\int_{-2}^2 x^3\cos x\,dx = 0$.
> - $3x^2 - 1$: $3(-x)^2 - 1 = 3x^2 - 1$ (even).
> Double the even part over $[0, 2]$:
> $$\int_{-2}^{2} (x^3\cos x + 3x^2 - 1)\,dx = 0 + 2\int_0^2 (3x^2 - 1)\,dx = 2\Bigl[x^3 - x\Bigr]_0^2 = 2(8 - 2) = 12$$
>
> > [!success] Answer
> > (a) $\boxed{0}$  
> > (b) $\boxed{12}$

---

## 6. Self-checks

> [!question]- 1. Why is $\int \frac{du}{u} = \ln|u| + C$ rather than $\ln u + C$, and when can the absolute-value bars be omitted?
> > [!success]- Answer
> > For $u < 0$, $\ln u$ is undefined as a real number, whereas $\frac{d}{du}\ln(-u) = \frac{-1}{-u} = \frac{1}{u}$ holds on $(-\infty, 0)$. Writing $\ln|u| + C$ covers both $u > 0$ and $u < 0$ (on one connected interval at a time). The bars may be omitted only when the argument is guaranteed strictly positive everywhere on the domain, such as $u^2 + a^2$ ($a \neq 0$), $e^x + 1$, or $\cosh u$.

> [!question]- 2. Compute $\dfrac{d}{dx}\displaystyle\int_1^{\sin x} t^2\,dt$ without integrating first.
> > [!success]- Answer
> > By FTC Part 1 with $f(t) = t^2$, upper limit $v(x) = \sin x$ ($v'(x) = \cos x$), and constant lower limit $1$: $\dfrac{d}{dx}\int_1^{\sin x} t^2\,dt = (\sin x)^2\cos x = \sin^2 x\cos x$.

> [!question]- 3. For a continuous strictly increasing, concave-up function $f$ on $[a, b]$, how do $L_n$, $R_n$, $M_n$, and the exact integral $\int_a^b f(x)\,dx$ rank in size?
> > [!success]- Answer
> > Because $f$ is increasing, each left endpoint holds the subinterval minimum and each right endpoint holds the subinterval maximum, so $L_n < \int_a^b f(x)\,dx < R_n$. Because $f$ is concave up, the tangent line at each midpoint lies below the curve, making the midpoint rectangle (equal in area to the tangent trapezoid) strictly less than the area under the curve: $L_n < M_n < \int_a^b f(x)\,dx < R_n$. (Compare Example 4: $3.75 < 4.625 < 4.667 < 5.75$.)

> [!question]- 4. Evaluate $\displaystyle\int_{-3}^{3} \left(x^5\sec^2 x + \sqrt{9 - x^2}\right)dx$ by inspection and geometry.
> > [!success]- Answer
> > Both terms are continuous on $[-3, 3]$ except for $\sec x$, which has vertical asymptotes at $\pm\pi/2 \approx \pm 1.571 \in (-3, 3)$, so $x^5\sec^2 x$ is unbounded on $[-3, 3]$ and odd symmetry cannot be applied blindly! If the integrand is continuous on $[-3, 3]$—for instance $x^5\cos^2 x + \sqrt{9 - x^2}$—then $x^5\cos^2 x$ is odd ($\int_{-3}^3 = 0$) and $\sqrt{9 - x^2}$ traces the upper semicircle of radius $3$, so its integral is $\frac{1}{2}\pi(3^2) = \frac{9\pi}{2}$. Always verify continuity across $[-a, a]$ before applying the odd-function shortcut.

> [!question]- 5. A student evaluates $\int_0^{\pi} \cos x\,dx$ using $u = \sin x$, gets $u(0) = 0$ and $u(\pi) = 0$, and concludes the integral is $0$. Is the conclusion right, and is the $u$-substitution valid?
> > [!success]- Answer
> > The conclusion $\int_0^\pi \cos x\,dx = [\sin x]_0^\pi = 0$ is numerically right, and $\int_0^\pi 1\cdot\cos x\,dx = \int_{u(0)}^{u(\pi)} 1\,du = \int_0^0 1\,du = 0$ is valid because $u = \sin x$ is continuously differentiable on $[0, \pi]$ (FTC Part 2 does not require $g$ to be one-to-one in $\int_a^b f(g(x))g'(x)\,dx = \int_{g(a)}^{g(b)} f(u)\,du$). Trying to invert $x = \arcsin u$ on $[0, \pi]$ would fail because $\sin x$ is not one-to-one there, which gives a practical reason to change limits directly instead of inverting $u$.

> [!question]- 6. Evaluate $\displaystyle\int_0^1 x\sqrt{x + 1}\,dx$ by algebraic $u$-substitution.
> > [!success]- Answer
> > Let $u = x + 1 \implies x = u - 1$ and $du = dx$; limits $x=0 \to u=1$ and $x=1 \to u=2$. Then $\int_1^2 (u - 1)u^{1/2}\,du = \int_1^2 (u^{3/2} - u^{1/2})\,du = \left[\frac{2}{5}u^{5/2} - \frac{2}{3}u^{3/2}\right]_1^2 = \left(\frac{8\sqrt{2}}{5} - \frac{4\sqrt{2}}{3}\right) - \left(\frac{2}{5} - \frac{2}{3}\right) = \frac{4\sqrt{2} + 4}{15} \approx 0.6438$.

> [!question]- 7. Why is $\displaystyle\int_{-1}^{1} \frac{1}{x^2}\,dx = \left[-\frac{1}{x}\right]_{-1}^{1} = -1 - 1 = -2$ wrong?
> > [!success]- Answer
> > The integrand $1/x^2$ is positive everywhere it is defined, so its integral cannot be negative. It has an infinite discontinuity at $x = 0 \in [-1, 1]$, violating the continuity hypothesis of FTC Part 2; as an improper integral (Pack 2), $\int_{-1}^1 x^{-2}\,dx$ diverges to $+\infty$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Algebraic rewrite, power rule, and initial-value constant $C$
- **Spot it:** single-term denominator ($\frac{x^3+x+4}{x^2}$, $\frac{x+1}{\sqrt{x}}$), fractional powers ($x\sqrt{x}$), or "find $C$ given $y(x_0) = y_0$" *(DAY 12 Lecture #2–#3; Take-Home #19, #21, #27, #29, #99)*.
- **3-Minute Steps:**
  1. Divide each numerator term by the denominator and write every root as $x^{p/q}$.
  2. Integrate term by term: $x^n \to \frac{x^{n+1}}{n+1}$ ($n \neq -1$) and $x^{-1} \to \ln|x|$.
  3. If an initial point $(x_0, y_0)$ is given, plug it into $y(x) = F(x) + C$ and solve for $C$.
- **Traps & conventions:** integrating $x^{-1}$ with the power rule (division by zero); forgetting to check $y(x_0) = y_0$ by plugging $x_0$ into the derivative $f(x)$ instead of the antiderivative $F(x)$.
- **Sanity check:** differentiate your antiderivative mentally and confirm every term matches the original integrand.

### Pattern 2: Standard trig, half-angle, inverse-trig, and exponential forms
- **Spot it:** $\tan^2(kx)$, $\sin^2(kx)$, $\cos^2(kx)$, $\sqrt{1-\cos x}$, $\frac{A}{B + Cx^2}$, $\frac{A}{\sqrt{B - Cx^2}}$, or $a^{kx}$ *(DAY 12 Lecture #4–#5; Take-Home #11–#12, #20, #22, #45, #65)*.
- **3-Minute Steps:**
  1. For $\tan^2 u$ or $\cot^2 u$, replace with $\sec^2 u - 1$ or $\csc^2 u - 1$; for $\sin^2(kx)$ or $\cos^2(kx)$, use $\frac{1 \mp \cos(2kx)}{2}$.
  2. For $\frac{1}{B + Cx^2}$, factor out $C$ to put it into $\frac{1}{C}\cdot\frac{1}{a^2 + x^2} \to \frac{1}{Ca}\arctan\frac{x}{a}$.
  3. For $a^{kx}$, divide by $k\ln a$.
- **Traps & conventions:** dropping the factor $\frac{1}{k}$ from $du = k\,dx$; mixing up $\frac{1}{a}\arctan\frac{u}{a}$ (has $\frac{1}{a}$ in front) with $\arcsin\frac{u}{a}$ (no $\frac{1}{a}$ in front); forgetting principal-branch sign on $\sqrt{1 - \cos x} = \sqrt{2}|\sin(x/2)|$.
- **Sanity check:** for $\int \frac{dx}{a^2 + x^2}$, check dimensions: if $x$ and $a$ have units of length, $\frac{dx}{a^2+x^2}$ has units of $1/\text{length}$, which matches $\frac{1}{a}\arctan(x/a)$.

### Pattern 3: $u$-substitution (indefinite and definite with limit change)
- **Spot it:** composite function $f(g(x))$ sitting next to $g'(x)$ up to a constant ($x\sin(2x^2+7)$, $\frac{\ln x}{x}$, $x^2\sqrt{1+x^3}$, $\cosh 2x\sinh^2 2x$, $e^{x+e^x}$) *(DAY 12 Take-Home #5–#7, #24, #28, #30, #35, #51, #53, #69, #76–#77, #90)*.
- **3-Minute Steps:**
  1. Set $u =$ the inside expression (exponent, radicand, trig argument, or denominator) and write $du = g'(x)\,dx$.
  2. Replace $g'(x)\,dx$ with $\frac{1}{k}du$; for definite integrals, immediately compute $u_{\text{low}} = g(a)$ and $u_{\text{high}} = g(b)$.
  3. Integrate in $u$; evaluate between $u_{\text{low}}$ and $u_{\text{high}}$ directly (or back-substitute $u = g(x)$ if indefinite).
- **Traps & conventions:** forgetting the reciprocal constant $\frac{1}{k}$ from $du = k\,g'(x)\,dx$; plugging original $x$-limits into the $u$-antiderivative without changing limits or back-substituting.
- **Sanity check:** on a board MCQ with a definite integral, run the calculator's built-in numerical integral ($\int_a^b$) in radians to verify your exact fraction or logarithm to 4 significant digits.

### Pattern 4: FTC Part 1, Net Change, average value, and RMS value
- **Spot it:** $\frac{d}{dx}\int_{u(x)}^{v(x)} f(t)\,dt$, "distance/cost from rate $v(t)$ or $C'(x)$", "mean/average value", or "RMS value" *(DAY 12 Take-Home #59; Math_3 p. 1)*.
- **3-Minute Steps:**
  1. For $\frac{d}{dx}\int_{u(x)}^{v(x)} f(t)\,dt$: compute $f(v(x))v'(x) - f(u(x))u'(x)$ directly without integrating.
  2. For Net Change: integrate the rate from $t_1$ to $t_2$ (check whether total distance requires $|v(t)|$ or if $v(t)$ stays one sign).
  3. For $f_{\text{avg}}$ or RMS: evaluate $\int_a^b f(x)\,dx$ (or $\int_a^b f(x)^2\,dx$), divide by $(b - a)$, and take the square root for RMS.
- **Traps & conventions:** forgetting to divide by $(b - a)$ in $f_{\text{avg}}$ and RMS; setting calculator to degrees instead of radians for $\sin(\pi t)$ or $\cos(2x)$.
- **Sanity check:** $f_{\text{avg}}$ must lie between $\min f$ and $\max f$ on $[a, b]$, and $\text{RMS} \ge |f_{\text{avg}}|$ always holds by Cauchy-Schwarz.

### Pattern 5: Definite-integral parity, total area, and reversed limits
- **Spot it:** symmetric limits $[-a, a]$, "total area" of an oscillating curve, or "from $a$ to $b$" with $a > b$ *(DAY 12 Take-Home #17, #57, #94)*.
- **3-Minute Steps:**
  1. If limits are $[-a, a]$ and integrand is continuous, delete all odd terms ($= 0$) and double all even terms over $[0, a]$.
  2. If "total area" is requested, find where $f(x) = 0$ inside $[a, b]$ and sum $\left|\int_{x_k}^{x_{k+1}} f(x)\,dx\right|$ across subintervals.
  3. Keep the stated lower and upper limits in order; "from $-6$ to $-10$" puts $-6$ at bottom and $-10$ on top.
- **Traps & conventions:** applying odd symmetry when the integrand has an infinite discontinuity inside $[-a, a]$; answering $0$ for the total area of $\sin x$ on $[0, 2\pi]$ instead of $4$.
- **Sanity check:** sketch the sign of $f(x)$ across $[a, b]$; a non-negative total area must be strictly positive unless $f \equiv 0$.

---

## Appendix A. Formula sheet

**General properties and basic algebraic rules** *(Capote & Mandawe p. 195)*:
- Constant & linearity: $\int dx = x + C$; $\int a\,f(x)\,dx = a\int f(x)\,dx$; $\int [u(x) \pm v(x)]\,dx = \int u(x)\,dx \pm \int v(x)\,dx$.
- Power rule ($n \neq -1$): $\displaystyle\int u^n\,du = \frac{u^{n+1}}{n+1} + C$.
- Logarithm rule ($u \neq 0$): $\displaystyle\int \frac{du}{u} = \ln|u| + C$.

**Exponential integrals** *(Capote & Mandawe pp. 195–196)*:
- $\displaystyle\int e^u\,du = e^u + C$
- $\displaystyle\int a^u\,du = \frac{a^u}{\ln a} + C \quad (a > 0,\; a \neq 1)$

**Trigonometric integrals** *(Capote & Mandawe pp. 196–197)*:
- $\int \sin u\,du = -\cos u + C$; $\quad\int \cos u\,du = \sin u + C$
- $\int \tan u\,du = -\ln|\cos u| + C = \ln|\sec u| + C$; $\quad\int \cot u\,du = \ln|\sin u| + C$
- $\int \sec u\,du = \ln|\sec u + \tan u| + C = \ln\left|\tan\left(\frac{u}{2} + \frac{\pi}{4}\right)\right| + C$
- $\int \csc u\,du = \ln|\csc u - \cot u| + C = \ln\left|\tan\frac{u}{2}\right| + C$
- $\int \sec^2 u\,du = \tan u + C$; $\quad\int \csc^2 u\,du = -\cot u + C$
- $\int \sec u \tan u\,du = \sec u + C$; $\quad\int \csc u \cot u\,du = -\csc u + C$
- $\int \tan^2 u\,du = \tan u - u + C$; $\quad\int \cot^2 u\,du = -\cot u - u + C$
- $\int \sin^2 u\,du = \dfrac{u}{2} - \dfrac{\sin 2u}{4} + C$; $\quad\int \cos^2 u\,du = \dfrac{u}{2} + \dfrac{\sin 2u}{4} + C$

**Inverse trigonometric integrals ($a > 0$)** *(Capote & Mandawe pp. 200–201)*:
- $\displaystyle\int \frac{du}{\sqrt{a^2 - u^2}} = \arcsin\frac{u}{a} + C \quad (|u| < a)$
- $\displaystyle\int \frac{du}{a^2 + u^2} = \frac{1}{a}\arctan\frac{u}{a} + C$
- $\displaystyle\int \frac{du}{u\sqrt{u^2 - a^2}} = \frac{1}{a}\operatorname{arcsec}\frac{|u|}{a} + C \quad (|u| > a)$

**Hyperbolic and inverse hyperbolic integrals** *(Capote & Mandawe pp. 199–200, 202)*:
- $\int \sinh u\,du = \cosh u + C$; $\quad\int \cosh u\,du = \sinh u + C$
- $\int \tanh u\,du = \ln(\cosh u) + C$; $\quad\int \coth u\,du = \ln|\sinh u| + C$
- $\int \operatorname{sech} u\,du = \arcsin(\tanh u) + C = 2\arctan(e^u) + C$; $\quad\int \operatorname{csch} u\,du = \ln\left|\tanh\frac{u}{2}\right| + C = -2\operatorname{arccoth}(e^u) + C$
- $\int \operatorname{sech}^2 u\,du = \tanh u + C$; $\quad\int \operatorname{csch}^2 u\,du = -\coth u + C$
- $\int \operatorname{sech} u\tanh u\,du = -\operatorname{sech} u + C$; $\quad\int \operatorname{csch} u\coth u\,du = -\operatorname{csch} u + C$
- $\int \sinh^2 u\,du = \dfrac{\sinh 2u}{4} - \dfrac{u}{2} + C$; $\quad\int \cosh^2 u\,du = \dfrac{\sinh 2u}{4} + \dfrac{u}{2} + C$
- $\int \tanh^2 u\,du = u - \tanh u + C$; $\quad\int \coth^2 u\,du = u - \coth u + C$
- $\displaystyle\int \frac{du}{\sqrt{u^2 + a^2}} = \operatorname{arcsinh}\frac{u}{a} + C = \ln\left(u + \sqrt{u^2 + a^2}\right) + C$
- $\displaystyle\int \frac{du}{a^2 - u^2} = \frac{1}{2a}\ln\left|\frac{a+u}{a-u}\right| + C$; $\quad\displaystyle\int \frac{du}{u^2 - a^2} = \frac{1}{2a}\ln\left|\frac{u-a}{u+a}\right| + C$

**Sigma sums, Riemann integrals, FTC, MVT, and symmetry** *(Math_3 p. 1)*:
- $\sum_{i=1}^n c = cn$; $\quad\sum_{i=1}^n i = \dfrac{n(n+1)}{2}$; $\quad\sum_{i=1}^n i^2 = \dfrac{n(n+1)(2n+1)}{6}$; $\quad\sum_{i=1}^n i^3 = \left[\dfrac{n(n+1)}{2}\right]^2$
- Riemann integral: $\displaystyle\int_a^b f(x)\,dx = \lim_{\|P\|\to 0} \sum_{i=1}^n f(x_i^*)\,\Delta x_i$ (uniform: $\Delta x = \dfrac{b-a}{n},\; x_i = a + i\Delta x$)
- FTC Part 1 (variable limits): $\dfrac{d}{dx}\displaystyle\int_{u(x)}^{v(x)} f(t)\,dt = f(v(x))v'(x) - f(u(x))u'(x)$
- FTC Part 2 & Net Change: $\displaystyle\int_a^b F'(t)\,dt = F(b) - F(a)$
- Average value & MVT: $f_{\text{avg}} = f(c) = \dfrac{1}{b-a}\displaystyle\int_a^b f(x)\,dx$
- Root-mean-square value: $\text{RMS} = \sqrt{\dfrac{1}{b-a}\displaystyle\int_a^b [f(x)]^2\,dx}$
- Definite $u$-substitution: $\displaystyle\int_a^b f(g(x))g'(x)\,dx = \int_{g(a)}^{g(b)} f(u)\,du$
- Parity on $[-a, a]$: $\int_{-a}^a f(x)\,dx = 2\int_0^a f(x)\,dx$ (even); $\quad\int_{-a}^a f(x)\,dx = 0$ (odd)

---

## Appendix B. Board traps

1. **Omitting absolute value bars in $\ln|u|$.** Negative definite limits such as $\int_{-6}^{-10} \frac{dx}{x+2}$ give real logarithms $\ln 8 - \ln 4 = \ln 2$ only when $|x+2|$ is kept inside the logarithm *(Capote & Mandawe p. 195; DAY 12 Take-Home #94)*.
2. **Spurious `du` and wrong coefficients in printed reviewer tables.** Capote & Mandawe print $\int \sin u\,du = -\cos u\,du + C$ (p. 195), $\int \operatorname{csch} u\,du = -\operatorname{arccoth} e^u + C$ missing the factor of $2$ (p. 200), $\int \operatorname{arcsec}(u/a)\,du$ with $\arcsin(u/a)$ (p. 201), and $\int \operatorname{arccoth}(u/a)\,du$ with $\operatorname{arccoth} u$ (p. 203). Always verify unfamiliar formulas by differentiating.
3. **Splitting a denominator across two separate terms.** $\frac{x^3 + x + 4}{x^2}$ splits cleanly into $x + x^{-1} + 4x^{-2}$, whereas $\frac{x^2}{x^3 + x + 4}$ cannot be split by denominator terms.
4. **Integrating $\tan^2 x$ or $\sin^2 x$ with the power rule.** $\int \tan^2 x\,dx \neq \frac{1}{3}\tan^3 x + C$ because $\sec^2 x\,dx$ is absent; use $\sec^2 x - 1$ for $\tan^2 x$ and $\frac{1 \mp \cos 2x}{2}$ for $\sin^2 x, \cos^2 x$ *(DAY 12 Take-Home #12, #65)*.
5. **Forgetting $\frac{1}{a}$ in $\arctan(u/a)$ vs. adding it to $\arcsin(u/a)$.** $\int \frac{du}{a^2 + u^2}$ carries $\frac{1}{a}$, while $\int \frac{du}{\sqrt{a^2 - u^2}}$ has coefficient $1$.
6. **Setting a scientific calculator to degrees during calculus.** Every trigonometric integral formula assumes radians; computing $\int_{\pi/2}^\pi \sin(2x)\,dx$ or $\int_{1/4}^{1/2} \sin(\pi t)\,dt$ in degree mode produces wrong decimals *(DAY 12 Take-Home #57, #59)*.
7. **Confusing net signed area with total geometric area.** $\int_0^{2\pi} \sin x\,dx = 0$, whereas total area between $y = \sin x$ and the $x$-axis on $[0, 2\pi]$ equals $\int_0^{2\pi} |\sin x|\,dx = 4$ *(DAY 12 Take-Home #17)*.
8. **Using old $x$-limits with the $u$-antiderivative.** Either change $a \to g(a)$ and $b \to g(b)$ immediately, or back-substitute $u = g(x)$ before evaluating; never mix $u$ with $x$-limits.
9. **Applying FTC Part 2 across an infinite discontinuity.** Evaluating $\int_{-1}^1 x^{-2}\,dx$ as $[-1/x]_{-1}^1 = -2$ fails because $x^{-2}$ is unbounded at $x = 0$; check continuity on $[a, b]$ before applying FTC Part 2 or odd symmetry.
10. **Dropping $v'(x)$ or the lower-limit minus sign in FTC Part 1.** $\frac{d}{dx}\int_x^{x^2} f(t)\,dt$ equals $2x f(x^2) - f(x)$, never $f(x^2) - f(x)$.
11. **Forgetting $\frac{1}{b-a}$ in average value and RMS.** Without dividing by the interval width $(b - a)$, $\int_a^b f(x)\,dx$ gives total area, not the mean height $f_{\text{avg}}$ *(Math_3 p. 1)*.
12. **Reading "from $-6$ to $-10$" backward.** Literal wording sets the lower limit to $-6$ and upper limit to $-10$. That reverses the sign relative to $\int_{-10}^{-6}$ *(DAY 12 Take-Home #94)*.

---

## Appendix C. Source index

| Source | Pages / items | Used in |
|---|---|---|
| Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 8 | book pp. 195–197 (PDF pp. 109–110: Sections I–V, general, power, log, exponential, trig formulas) | Sections 1.2, 2.1, 2.2; Appendix A, B |
| Capote & Mandawe, Ch. 8 | book pp. 197–199 (PDF pp. 110–111: Section VI, trig power transformations) | not used here (belongs to Pack 2, Techniques of Integration) |
| Capote & Mandawe, Ch. 8 | book pp. 199–203 (PDF pp. 111–113: Sections VII–IX, hyperbolic, inverse trig, inverse hyperbolic) | Section 2.3; Appendix A, B; footnotes (antiderivatives of inverse trig/hyperbolic by parts flagged to Pack 2) |
| Capote & Mandawe, Ch. 8 | book pp. 204–206 (PDF pp. 113–114: Sections X–XII, integration by parts, trig sub, partial fractions) | not used here (belongs to Pack 2, Techniques of Integration) |

| Source | Problems | Used in |
|---|---|---|
| DAY 12 Integral Calculus 1, Lecture Problems | problems 1–5 | Sections 1.1, 1.3, 2.2, 2.3; Examples 1, 2, 3; Appendix B |
| DAY 12 Integral Calculus 1, Lecture Problems | problems 6–21, double/parametric samples | not used here (trig powers/partial fractions in Pack 2; areas/centroids/arc length in Pack 3; parametric/double in Packs 4, 6) |
| DAY 12 Integral Calculus 1, Take-Home Problems | problems 5–7, 11–12, 17, 19–22, 24, 27–30, 35, 45, 49, 51, 53, 57, 59, 65, 69, 76–77, 90, 94, 99 | Sections 1.2, 2.2, 2.3, 3.3, 4.2, 5.1, 5.2; Examples 1, 2, 3, 5, 6, 8, 9; Appendix B |
| DAY 12 Integral Calculus 1, Take-Home Problems | remaining problems (1–4, 8–10, 13–16, 18, 23, 25–26, 31–34, 36–44, 46–48, 50, 52, 54–56, 58, 60–64, 66–68, 70–75, 78–89, 91–93, 95–98, 100) | not used here (by parts, trig powers, Wallis, partial fractions in Pack 2; areas, centroids, arc length in Pack 3; polar/multiple integrals in Packs 4, 6) |
| MESL `Math_3.pdf` | p. 1 (Mean/average value `mv`, `RMS` value) | Section 4.3; Example 7; Appendix A, B |
| MESL `Math_3.pdf` | p. 1 (Statistics, Wallis's formula, polar coords, probability, transportation) | not used here (Wallis/polar in Packs 2, 4; stats/transpo in Engineering Data Analysis / CE review) |

---

[^abs-log]: Capote & Mandawe (pp. 195–196, 200, 202) omit absolute-value bars in $\int \frac{du}{u} = \ln u + C$ and in the logarithmic integrals of $\tan u$, $\cot u$, $\sec u$, $\csc u$, $\coth u$, $\frac{du}{a^2 - u^2}$, and $\frac{du}{u^2 - a^2}$. Absolute-value bars are required on negative domains (such as $x < -2$ in DAY 12 Take-Home #94). *(Capote & Mandawe pp. 195–196, 200, 202)*

[^sin-typo]: Capote & Mandawe (p. 195, Section V.1) print $\int \sin u\,du = -\cos u\,du + C$ with a spurious differential $du$ on the right-hand side. The correct antiderivative is $-\cos u + C$. *(Capote & Mandawe p. 195)*

[^arcsec-typo]: Capote & Mandawe (p. 201, Section VIII.8) print $\int \operatorname{arcsec}\frac{u}{a}\,du = u\arcsin\frac{u}{a} \pm a\ln(u + \sqrt{u^2 - a^2})$, erroneously substituting $\arcsin$ for $\operatorname{arcsec}$ on the right-hand side and omitting $+C$ and absolute-value bars. The corrected integration-by-parts result is $u\operatorname{arcsec}\frac{u}{a} - a\ln\left|u + \sqrt{u^2 - a^2}\right| + C$ for $u > a$ (plus sign for $u < -a$). *(Capote & Mandawe p. 201)*

[^csch-typo]: Capote & Mandawe (p. 200, Section VII.6) print $\int \operatorname{csch} u\,du = \ln\tanh\frac{u}{2} + C = -\operatorname{arccoth} e^u + C$. Differentiating $-\operatorname{arccoth}(e^u)$ gives $\frac{e^u}{e^{2u}-1} = \frac{1}{2}\operatorname{csch} u$, missing a factor of $2$; the corrected equivalence is $-2\operatorname{arccoth}(e^u) + C$ (with $|\tanh(u/2)|$ in the logarithmic form). *(Capote & Mandawe p. 200)*

[^inv-hyp-typo]: Capote & Mandawe (p. 203, Section IX.7) print $\int \operatorname{arccoth}\frac{u}{a}\,du = u\operatorname{arccoth} u + \frac{a}{2}\ln(u^2 - a^2)$, where `/a` inside $\operatorname{arccoth}(u/a)$ and `+C` are omitted. The corrected formula is $u\operatorname{arccoth}\frac{u}{a} + \frac{a}{2}\ln(u^2 - a^2) + C$ for $|u| > a$. *(Capote & Mandawe p. 203)*

[^lec4-typo]: DAY 12 Lecture #4 prints $\int \frac{4}{8 + x^2}\,dx$ with choices `4 ln|8+2x^2|+C` and `Arc tan(x/2)+C`. The exact companion item in DAY 12 Take-Home #20 prints $\int \frac{4}{8 + 2x^2}\,dx$, which simplifies to $\int \frac{2}{4 + x^2}\,dx = \arctan(x/2) + C$ and matches the intended choices; the lecture sheet omitted the factor `2` in front of $x^2$. *(DAY 12 Lecture #4; Take-Home #20)*

[^th49-typo]: DAY 12 Take-Home #49 asks for the definite integral $\int_0^1 \frac{e^x - 1}{e^x + 1}\,dx$ (exact value $2\ln\bigl((e+1)/2\bigr) - 1 \approx 0.2402$), while the printed multiple-choice options A–D list un-evaluated indefinite forms containing a misprint `x - 2x` in place of `-x`. *(DAY 12 Take-Home #49)*
