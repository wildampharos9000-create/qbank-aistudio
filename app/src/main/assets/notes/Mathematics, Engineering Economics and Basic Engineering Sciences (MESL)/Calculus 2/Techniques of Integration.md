---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Calculus 2
semester: 1st Year - 2nd Semester
topic: "Integral calculus"
subtopic: ["Integration methods & theorems"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 8 Integral Calculus (book pp. 195-207 / PDF pp. 109-115: Sections I-XIV)"
  - "DAY 12 Integral Calculus 1, Lecture Problems (problems 4-7)"
  - "DAY 12 Integral Calculus 1, Take-Home Problems (problems 6, 11-12, 20, 22, 25, 36, 41-42, 45, 49, 61, 65, 71, 74, 76, 78, 87-88, 90, 95)"
  - "AERC Day 18 Mathematics (Integral Calculus) Handout (pp. 2-3: basic formulas and integration problems 1, 3)"
tags:
  - Integral-calculus
  - Techniques-of-integration
  - Wallis-formula
  - Partial-fractions
  - Numerical-integration
needs:
  - "[[Foundations of Integration]]"
---

# Techniques of Integration

> [!abstract] Overview
> - **Section 1 (Integration by parts):** reversing the product rule, choosing $u$ via the LIATE heuristic, tabular integration for polynomial-transcendental products, cyclic integration by parts, and reduction formulas.
> - **Section 2 (Trigonometric integrals and Wallis's formula):** evaluating powers of $\sin x$ and $\cos x$, powers of $\sec x$ and $\tan x$ (plus $\csc x$ and $\cot x$), product-to-sum integrals, and rapid definite integration on $[0, \pi/2]$ via Wallis's formula.
> - **Section 3 (Trigonometric, Weierstrass, and rationalizing substitutions):** eliminating $\sqrt{a^2 - x^2}$, $\sqrt{a^2 + x^2}$, and $\sqrt{x^2 - a^2}$ (including completing the square), hyperbolic forms, Weierstrass $t = \tan(x/2)$ for rational trig expressions, and algebraic/Euler substitutions.
> - **Section 4 (Partial fraction decomposition):** polynomial long division for improper rational integrands, all four factor cases (distinct linear, repeated linear, distinct irreducible quadratic, repeated irreducible quadratic), and the Heaviside cover-up shortcut.
> - **Section 5 (Improper integrals, Leibniz rule, special functions, and numerical integration):** Type 1 and Type 2 improper integrals, Cauchy principal value, comparison tests, differentiation under the integral sign, Gamma/Beta/elliptic integrals, and composite quadrature rules (Midpoint, Trapezoidal, Simpson's $1/3$ and $3/8$) with error bounds.
> - **Worked examples and review tools:** 12 Python-verified multi-part worked examples, 7 folded self-checks, the 3-Minute Solving Guide, Appendix A (formula sheet), Appendix B (board traps), and Appendix C (source index). Antiderivative foundations and $u$-substitution belong to Calculus 2 Pack 1; plane areas, volumes, arc length, and centroids belong to Pack 3; parametric/polar calculus belongs to Pack 4; multiple integrals belong to Pack 6.

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 8 (book pp. 195–207, PDF pp. 109–115, cited as Capote & Mandawe p. NN); DAY 12 *Integral Calculus 1* Lecture Problems and Take-Home Problems (cited by day and problem number); AERC Day 18 *Mathematics (Integral Calculus)* Handout (pp. 2–3, cited as AERC Day 18 p. NN). Standard convergence proofs, error bounds, and special-function identities follow a standard second calculus course; the board problem sets fix the exam depth.

**How to read this pack.** Sections 1 through 4 teach the algebraic and trigonometric machinery that reduces unfamiliar integrands to standard table forms. Section 5 covers limits at infinity or discontinuities, parameter differentiation, non-elementary special functions, and numerical quadrature when closed-form antiderivatives do not exist or take too long. Use the 3-Minute Solving Guide before Appendix A for timed exam execution.

**Assumed background.** Partial fraction algebra ([[Algebra and Equations]]); trigonometric, inverse trigonometric, and hyperbolic identities ([[Plane and Spherical Trigonometry]]); derivative rules and inverse-trig differentiation ([[Differentiation Fundamentals and Techniques]]); differentials and L'Hôpital's rule for indeterminate forms in improper limits ([[Differentials, Newton-Raphson and Indeterminate Forms]]).

---

## 1. Integration by parts, tabular method, and reduction formulas

### 1.1 The integration-by-parts formula and LIATE

Integration by parts reverses the product rule of differentiation. Differentiating $u(x)\,v(x)$ gives $d(uv) = u\,dv + v\,du$, and integrating both sides rearranges to the governing formula *(Capote & Mandawe p. 204, Section X)*.

> [!info] Integration by parts (IBP)
> For differentiable functions $u = u(x)$ and $v = v(x)$ whose derivatives are continuous:
> $$\int u\,dv = uv - \int v\,du$$
> For definite integrals on $[a, b]$:
> $$\int_a^b u\,dv = \Big[uv\Big]_a^b - \int_a^b v\,du$$
> The method succeeds when $\int v\,du$ is simpler to evaluate than $\int u\,dv$, or when a second application returns the original integral with a different coefficient.

> [!tip] Quick fact: LIATE priority for choosing $u$
> Choose $u$ from the first category that appears in the integrand (reading left to right), and set $dv$ equal to everything else including $dx$:
> - **L** — Logarithmic ($\ln x$, $\log_a x$)
> - **I** — Inverse trigonometric or inverse hyperbolic ($\arcsin x$, $\arctan x$, $\sinh^{-1} x$)
> - **A** — Algebraic ($x^n$, polynomials)
> - **T** — Trigonometric ($\sin ax$, $\cos ax$, $\sec^2 x$)
> - **E** — Exponential ($e^{ax}$, $a^x$)
>
> Always verify that the remaining factor $dv$ can actually be integrated in one step.

![[c2-2-01.png|540]]
*Geometric interpretation of integration by parts as complementary areas in the $uv$-plane (a), and the growing cyclic integrand $y = e^x \sin x$ bounded by $\pm e^x$ (b).*

Geometrically, Figure (a) shows why $\int_{v_1}^{v_2} u\,dv + \int_{u_1}^{u_2} v\,du = u_2 v_2 - u_1 v_1$: the two integrals together fill the L-shaped region obtained by subtracting the inner rectangle $u_1 v_1$ from the outer rectangle $u_2 v_2$.

Single-function integrands such as $\int \ln u\,du = u\ln u - u + C$ *(AERC Day 18 p. 2, #8)* or $\int \arcsin(u/a)\,du = u\arcsin(u/a) + \sqrt{a^2 - u^2} + C$ *(Capote & Mandawe p. 201, VIII.4)* are evaluated by setting $u$ equal to the transcendental function and $dv = dx$ (so $v = x$). When applying Capote and Mandawe's table of inverse-trig and inverse-hyperbolic integrals (pp. 201–203), check the formula carefully: p. 201 misprints $\arcsin(u/a)$ in the $\operatorname{arcsec}(u/a)$ formula[^mc-arcsec-typo].

### 1.2 Tabular integration

When the integrand has the form $P(x)\,g(x)$, where $P(x)$ is a polynomial of degree $m$ and $g(x)$ can be integrated repeatedly ($e^{ax}$, $\sin ax$, $\cos ax$), **tabular integration** organizes $m + 1$ applications of integration by parts into a single table:

1. **Column $D$ (differentiate):** start with $u = P(x)$ and differentiate down until you reach $0$.
2. **Column $I$ (integrate):** start with $g(x)$ and integrate down the same number of rows.
3. **Alternating signs:** pair each row $k$ of $D$ diagonally with row $k + 1$ of $I$ using alternating signs $+1, -1, +1, -1, \dots$ starting at $+$.

> [!example] Worked Example 1. Integration by parts, LIATE, and tabular integration
> Evaluate:  
> (a) $\displaystyle\int_1^e x\ln x\,dx$ *(DAY 12 Take-Home #36)*;  
> (b) $\displaystyle\int_0^1 \int_0^{\pi/2} z\sin z\,dz\,dr$ *(DAY 12 Take-Home #88)*;  
> (c) $\displaystyle\int x^2 e^{3x}\,dx$ by tabular integration *(board-format example)*.
>
> **Basis.** In (a), logarithmic beats algebraic in LIATE, so $u = \ln x$. In (b), evaluate the inner $z$-integral by IBP with $u = z$, then integrate the constant result over $r \in [0, 1]$. In (c), use tabular integration with $P(x) = x^2$.
>
> **(a) $\int_1^e x\ln x\,dx$:**
> Set $u = \ln x$ and $dv = x\,dx$, giving $du = \dfrac{1}{x}\,dx$ and $v = \dfrac{x^2}{2}$:
> $$\int_1^e x\ln x\,dx = \left[\frac{x^2}{2}\ln x\right]_1^e - \int_1^e \frac{x^2}{2}\cdot\frac{1}{x}\,dx = \left(\frac{e^2}{2}\ln e - \frac{1}{2}\ln 1\right) - \frac{1}{2}\int_1^e x\,dx$$
> $$\frac{e^2}{2} - \left[\frac{x^2}{4}\right]_1^e = \frac{e^2}{2} - \left(\frac{e^2}{4} - \frac{1}{4}\right) = \frac{1}{4}e^2 + \frac{1}{4} \approx 2.097$$
>
> **(b) $\int_0^1 \int_0^{\pi/2} z\sin z\,dz\,dr$:**[^th88-misprint]
> For the inner integral, set $u = z$ and $dv = \sin z\,dz$, so $du = dz$ and $v = -\cos z$:
> $$\int_0^{\pi/2} z\sin z\,dz = \Big[-z\cos z\Big]_0^{\pi/2} + \int_0^{\pi/2} \cos z\,dz = (0 - 0) + \Big[\sin z\Big]_0^{\pi/2} = 1 - 0 = 1$$
> Integrate the constant $1$ over $r \in [0, 1]$:
> $$\int_0^1 1\,dr = \Big[r\Big]_0^1 = 1$$
>
> **(c) $\int x^2 e^{3x}\,dx$ by tabular integration:**
>
> | Sign | $D$ (differentiate $u$) | $I$ (integrate $dv$) | Diagonal product |
> |---|---|---|---|
> | $+$ | $x^2$ | $e^{3x}$ | $+x^2 \cdot \frac{1}{3}e^{3x}$ |
> | $-$ | $2x$ | $\frac{1}{3}e^{3x}$ | $-2x \cdot \frac{1}{9}e^{3x}$ |
> | $+$ | $2$ | $\frac{1}{9}e^{3x}$ | $+2 \cdot \frac{1}{27}e^{3x}$ |
> | | $0$ | $\frac{1}{27}e^{3x}$ | (stops at $D = 0$) |
>
> Factor out $\dfrac{e^{3x}}{27}$:
> $$\int x^2 e^{3x}\,dx = \frac{e^{3x}}{27}\left(9x^2 - 6x + 2\right) + C$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{1}{4}e^2 + \dfrac{1}{4}}$  
> > (b) $\boxed{1}$ *(see footnote for the printed source misprint)*  
> > (c) $\boxed{\dfrac{e^{3x}}{27}\left(9x^2 - 6x + 2\right) + C}$

### 1.3 Cyclic integration by parts and reduction formulas

When neither factor in $u\,dv$ terminates under differentiation—most commonly $e^{ax}\sin(bx)$, $e^{ax}\cos(bx)$, or odd powers of $\sec x$—applying integration by parts **twice** produces the original integral $I$ on the right-hand side. Solving the resulting linear equation for $I$ yields the closed-form antiderivative.

> [!info] Reduction formula
> A **reduction formula** expresses an integral $I_n$ depending on an integer parameter $n$ in terms of a non-integral algebraic/trigonometric term plus a simpler integral $I_{n-1}$ or $I_{n-2}$ of the same family (also called a **recursion formula** in board MCQs).

Standard board-tested reduction formulas, each derived by one integration by parts and a Pythagorean identity:
$$\int \sin^n x\,dx = -\frac{1}{n}\sin^{n-1}x\cos x + \frac{n - 1}{n}\int \sin^{n-2} x\,dx \qquad (n \ge 2)$$
$$\int \cos^n x\,dx = \frac{1}{n}\cos^{n-1}x\sin x + \frac{n - 1}{n}\int \cos^{n-2} x\,dx \qquad (n \ge 2)$$
$$\int \sec^n x\,dx = \frac{1}{n - 1}\sec^{n-2}x\tan x + \frac{n - 2}{n - 1}\int \sec^{n-2} x\,dx \qquad (n \ge 2)$$
$$\int x^n e^{ax}\,dx = \frac{x^n e^{ax}}{a} - \frac{n}{a}\int x^{n-1} e^{ax}\,dx \qquad (a \neq 0)$$

> [!tip] Quick fact: closed-form cyclic exponential-trig integrals
> For constants $a, b$ not both zero:
> - $\displaystyle\int e^{ax}\sin(bx)\,dx = \frac{e^{ax}}{a^2 + b^2}\big(a\sin bx - b\cos bx\big) + C$
> - $\displaystyle\int e^{ax}\cos(bx)\,dx = \frac{e^{ax}}{a^2 + b^2}\big(a\cos bx + b\sin bx\big) + C$

> [!example] Worked Example 2. Cyclic integration by parts and secant reduction
> Evaluate:  
> (a) $\displaystyle\int e^x \sin x\,dx$ *(AERC Day 18 p. 3, Integral Calculus #3)*;  
> (b) $\displaystyle\int \sec^3 x\,dx$ using cyclic IBP / the secant reduction formula *(board-format example)*.
>
> **Basis.** Apply integration by parts twice in (a) keeping the same choice type ($u = e^x$ or $u = \sin x$ both times), and once in (b) splitting $\sec^3 x = \sec x \cdot \sec^2 x$.
>
> **(a) $I = \int e^x \sin x\,dx$:**
> First IBP: let $u = e^x$, $dv = \sin x\,dx \implies du = e^x\,dx$, $v = -\cos x$:
> $$I = -e^x \cos x + \int e^x \cos x\,dx$$
> Second IBP on $\int e^x \cos x\,dx$: let $u = e^x$, $dv = \cos x\,dx \implies du = e^x\,dx$, $v = \sin x$:
> $$I = -e^x \cos x + \left(e^x \sin x - \int e^x \sin x\,dx\right) = e^x(\sin x - \cos x) - I$$
> Add $I$ to both sides and divide by $2$ (adding $C$ once):
> $$2I = e^x(\sin x - \cos x) \implies I = \frac{1}{2}e^x(\sin x - \cos x) + C$$
>
> **(b) $I = \int \sec^3 x\,dx$:**
> Split as $\sec x \cdot \sec^2 x$ and set $u = \sec x$, $dv = \sec^2 x\,dx \implies du = \sec x\tan x\,dx$, $v = \tan x$:
> $$I = \sec x \tan x - \int \sec x \tan^2 x\,dx$$
> Substitute $\tan^2 x = \sec^2 x - 1$:
> $$I = \sec x \tan x - \int \sec x(\sec^2 x - 1)\,dx = \sec x \tan x - I + \int \sec x\,dx$$
> Using $\int \sec x\,dx = \ln\lvert \sec x + \tan x \rvert + C_1$:
> $$2I = \sec x \tan x + \ln\lvert \sec x + \tan x \rvert \implies I = \frac{1}{2}\sec x \tan x + \frac{1}{2}\ln\lvert \sec x + \tan x \rvert + C$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{1}{2}e^x(\sin x - \cos x) + C}$  
> > (b) $\boxed{\dfrac{1}{2}\big(\sec x\tan x + \ln\lvert\sec x + \tan x\rvert\big) + C}$

---

## 2. Trigonometric integrals and Wallis's formula

### 2.1 Powers of sine and cosine; secant and tangent

All integrals of products $\sin^m u \cos^n u$, $\tan^m u \sec^n u$, and $\cot^m u \csc^n u$ depend on splitting off a derivative factor ($du$ of the remaining function) and converting the remaining even power via a Pythagorean or half-angle identity *(Capote & Mandawe pp. 197–199, Section VI)*.

| Integrand family | Parity condition | Factor to strip for $du$ | Identity for remaining factor | Substitution |
|---|---|---|---|---|
| $\int \sin^m u \cos^n u\,du$ | $m$ positive odd | $\sin u\,du$ | $\sin^2 u = 1 - \cos^2 u$ | $w = \cos u$ |
| $\int \sin^m u \cos^n u\,du$ | $n$ positive odd | $\cos u\,du$ | $\cos^2 u = 1 - \sin^2 u$ | $w = \sin u$ |
| $\int \sin^m u \cos^n u\,du$ | $m, n$ both even $\ge 0$ | none (reduce degree) | $\sin^2 u = \frac{1 - \cos 2u}{2}$, $\cos^2 u = \frac{1 + \cos 2u}{2}$ | half-angle |
| $\int \tan^m u \sec^n u\,du$ | $n$ positive even | $\sec^2 u\,du$ | $\sec^2 u = 1 + \tan^2 u$ | $w = \tan u$ |
| $\int \tan^m u \sec^n u\,du$ | $m$ positive odd ($n \ge 1$) | $\sec u\tan u\,du$ | $\tan^2 u = \sec^2 u - 1$ | $w = \sec u$ |
| $\int \tan^n u\,du$ | any integer $n \ge 2$ | none (peel $\tan^2 u$) | $\tan^2 u = \sec^2 u - 1$ | repeat / $\ln\lvert\sec u\rvert$ |
| $\int \cot^m u \csc^n u\,du$ | $n$ positive even | $\csc^2 u\,du$ | $\csc^2 u = 1 + \cot^2 u$ | $w = \cot u$ |
| $\int \cot^m u \csc^n u\,du$ | $m$ positive odd ($n \ge 1$) | $\csc u\cot u\,du$ | $\cot^2 u = \csc^2 u - 1$ | $w = \csc u$ |

For **hyperbolic powers**, the exact parallel rules apply using $\cosh^2 u - \sinh^2 u = 1$ (notice the minus sign) and $\sinh^2 u = \frac{\cosh 2u - 1}{2}$, $\cosh^2 u = \frac{\cosh 2u + 1}{2}$ *(Capote & Mandawe p. 200, Section VII.9–14)*.

> [!tip] Quick fact: fundamental trig antiderivatives (with absolute values)
> Modern calculus texts include absolute-value bars inside logarithms so the antiderivative holds on all intervals of continuity:
> - $\displaystyle\int \tan u\,du = \ln\lvert\sec u\rvert + C = -\ln\lvert\cos u\rvert + C$
> - $\displaystyle\int \cot u\,du = \ln\lvert\sin u\rvert + C$
> - $\displaystyle\int \sec u\,du = \ln\lvert\sec u + \tan u\rvert + C = \ln\left\lvert\tan\left(\frac{u}{2} + \frac{\pi}{4}\right)\right\rvert + C$
> - $\displaystyle\int \csc u\,du = \ln\lvert\csc u - \cot u\rvert + C = \ln\left\lvert\tan\frac{u}{2}\right\rvert + C$
> *(Philippine formula sheets often omit the $\lvert\cdot\rvert$ bars;[^abs-log] keep them when evaluating definite integrals across negative regions.)*

> [!example] Worked Example 3. Trigonometric and hyperbolic power integrals
> Evaluate:  
> (a) $\displaystyle\int \cos^2(2x)\,dx$ *(DAY 12 Take-Home #12)* and $\displaystyle\int \sin^2 x\,dx$ *(DAY 12 Take-Home #45)*;  
> (b) $\displaystyle\int \sin^3\theta \cos^4\theta\,d\theta$ *(DAY 12 Take-Home #25)*;  
> (c) $\displaystyle\int \sec^4 x \tan^4 x\,dx$ *(DAY 12 Take-Home #71)*, $\displaystyle\int \cot^3(ax)\csc^2(ax)\,dx$ *(DAY 12 Take-Home #76)*, and $\displaystyle\int \frac{\sin 4x}{\cos^5 4x}\,dx$ *(DAY 12 Take-Home #90)*;  
> (d) $\displaystyle\int \cosh(2x)\sinh^2(2x)\,dx$ *(DAY 12 Take-Home #6)*.
>
> **Basis.** Use half-angle identities for even powers in (a), strip one odd factor for $du$ in (b), (c), and (d).
>
> **(a) Even powers:**
> $$\int \cos^2(2x)\,dx = \int \frac{1 + \cos(4x)}{2}\,dx = \frac{1}{2}x + \frac{1}{8}\sin(4x) + C$$
> $$\int \sin^2 x\,dx = \int \frac{1 - \cos(2x)}{2}\,dx = \frac{1}{2}x - \frac{1}{4}\sin(2x) + C$$
>
> **(b) $\int \sin^3\theta \cos^4\theta\,d\theta$:**[^th25-var]
> Split off $\sin\theta\,d\theta$ and set $w = \cos\theta$, $dw = -\sin\theta\,d\theta$:
> $$\int (1 - \cos^2\theta)\cos^4\theta\sin\theta\,d\theta = -\int (w^4 - w^6)\,dw = \frac{1}{7}\cos^7\theta - \frac{1}{5}\cos^5\theta + C$$
>
> **(c) Secant-tangent, cotangent-cosecant, and disguised secant-tangent:**
> - For $\int \sec^4 x \tan^4 x\,dx$: strip $\sec^2 x\,dx$ and set $w = \tan x$, $dw = \sec^2 x\,dx$:
> $$\int (1 + \tan^2 x)\tan^4 x\sec^2 x\,dx = \int (w^4 + w^6)\,dw = \frac{1}{5}\tan^5 x + \frac{1}{7}\tan^7 x + C$$
> - For $\int \cot^3(ax)\csc^2(ax)\,dx$: set $w = \cot(ax)$, $dw = -a\csc^2(ax)\,dx$:
> $$-\frac{1}{a}\int w^3\,dw = -\frac{1}{4a}\cot^4(ax) + C$$
> - For $\int \dfrac{\sin 4x}{\cos^5 4x}\,dx$: rewrite as $\int \sec^4(4x)\cdot \sec(4x)\tan(4x)\,dx$ (or set $w = \cos 4x$, $dw = -4\sin 4x\,dx$):
> $$-\frac{1}{4}\int w^{-5}\,dw = -\frac{1}{4}\left(\frac{w^{-4}}{-4}\right) + C = \frac{1}{16}\sec^4(4x) + C$$
>
> **(d) $\int \cosh(2x)\sinh^2(2x)\,dx$:**
> Set $w = \sinh(2x)$, $dw = 2\cosh(2x)\,dx$:
> $$\frac{1}{2}\int w^2\,dw = \frac{1}{6}\sinh^3(2x) + C$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{1}{2}x + \dfrac{1}{8}\sin(4x) + C}$; $\boxed{\dfrac{1}{2}x - \dfrac{1}{4}\sin(2x) + C}$  
> > (b) $\boxed{\dfrac{1}{7}\cos^7\theta - \dfrac{1}{5}\cos^5\theta + C}$  
> > (c) $\boxed{\dfrac{1}{5}\tan^5 x + \dfrac{1}{7}\tan^7 x + C}$; $\boxed{-\dfrac{1}{4a}\cot^4(ax) + C}$; $\boxed{\dfrac{1}{16}\sec^4(4x) + C}$  
> > (d) $\boxed{\dfrac{1}{6}\sinh^3(2x) + C}$

### 2.2 Product-to-sum integrals and Wallis's formula

When integrating products with **different angular frequencies** ($\sin mx \cos nx$, $\sin mx \sin nx$, $\cos mx \cos nx$), convert the product to a sum before integrating:
$$\sin A \cos B = \frac{1}{2}\big[\sin(A + B) + \sin(A - B)\big]$$
$$\sin A \sin B = \frac{1}{2}\big[\cos(A - B) - \cos(A + B)\big]$$
$$\cos A \cos B = \frac{1}{2}\big[\cos(A - B) + \cos(A + B)\big]$$

For definite integrals of $\sin^m u \cos^n u$ over the **first quadrant** $[0, \pi/2]$, **Wallis's formula** evaluates the answer directly by double-factorial products without finding an antiderivative *(Capote & Mandawe p. 207, Section XIV)*.

> [!info] Wallis's formula
> For non-negative integers $m, n$ (not both zero, or with empty product defined as $1$ when $m \le 1$ or $n \le 1$):
> $$\int_0^{\pi/2} \sin^m u \cos^n u\,du = \frac{\big[(m - 1)(m - 3)\cdots (2\text{ or }1)\big]\big[(n - 1)(n - 3)\cdots (2\text{ or }1)\big]}{(m + n)(m + n - 2)\cdots (2\text{ or }1)}\cdot \alpha$$
> where:
> - $\alpha = \dfrac{\pi}{2}$ if **$m$ and $n$ are both even** (including $0$, such as $\int_0^{\pi/2}\cos^8 u\,du$ where $m = 0, n = 8$);
> - $\alpha = 1$ **otherwise** (whenever at least one of $m, n$ is odd).
>
> Note: if $m = 0$ or $m = 1$ (or $n = 0, 1$), the bracket for that exponent equals $1$.

![[c2-2-02.png|520]]
*Wallis integrands $\sin^m x \cos^n x$ on $[0, \pi/2]$; higher exponent sums concentrate near the peak and sharply shrink the area.*

> [!tip] Quick fact: scaling limits into Wallis's formula
> If a definite integral has argument $ku$ and limits $0$ to $\dfrac{\pi}{2k}$ (for example, $\int_0^{\pi/6} \cos^8(3A)\,dA$), substitute $u = kA$, $du = k\,dA$, so the limits become $0$ to $\dfrac{\pi}{2}$ and the integral picks up a factor $\dfrac{1}{k}$ in front of Wallis's formula.

> [!example] Worked Example 4. Product-to-sum integrals and Wallis's formula
> Evaluate:  
> (a) $\displaystyle\int \sin(3x)\cos(5x)\,dx$ *(board-format example)*;  
> (b) $\displaystyle\int_0^{\pi/2} \sin^4 x \cos^6 x\,dx$ *(DAY 12 Take-Home #41)*;  
> (c) $\displaystyle\int_0^{\pi/2} \sin^6 x \cos^5 x\,dx$ *(DAY 12 Take-Home #42)*;  
> (d) $\displaystyle\int_0^{\pi/6} \cos^8(3A)\,dA$ *(DAY 12 Take-Home #74, #87)*;  
> (e) $\displaystyle\int_0^{\pi/2} 5\cos^6 x \sin^2 x\,dx$ *(DAY 12 Lecture #6, Take-Home #95)*;  
> (f) $\displaystyle\int_0^{\pi/2} 12\sin^5\theta \cos^5\theta\,d\theta$ *(DAY 12 Take-Home #78)*.
>
> **Basis.** Use the product-to-sum identity in (a) and Wallis's formula in (b)–(f); use $\alpha = \pi/2$ only when both exponents are even.
>
> **(a) $\int \sin(3x)\cos(5x)\,dx$:**
> $$\sin(3x)\cos(5x) = \frac{1}{2}\big[\sin(8x) + \sin(-2x)\big] = \frac{1}{2}\big(\sin 8x - \sin 2x\big)$$
> $$\int \sin(3x)\cos(5x)\,dx = \frac{1}{2}\left(-\frac{\cos 8x}{8} + \frac{\cos 2x}{2}\right) + C = \frac{\cos 2x}{4} - \frac{\cos 8x}{16} + C$$
>
> **(b) $m = 4, n = 6$ (both even, $\alpha = \pi/2$):**
> $$\int_0^{\pi/2} \sin^4 x \cos^6 x\,dx = \frac{(3\cdot 1)(5\cdot 3\cdot 1)}{10\cdot 8\cdot 6\cdot 4\cdot 2}\cdot \frac{\pi}{2} = \frac{45}{3840}\cdot\frac{\pi}{2} = \frac{3\pi}{512}$$
>
> **(c) $m = 6, n = 5$ ($n$ odd, $\alpha = 1$):**
> $$\int_0^{\pi/2} \sin^6 x \cos^5 x\,dx = \frac{(5\cdot 3\cdot 1)(4\cdot 2)}{11\cdot 9\cdot 7\cdot 5\cdot 3\cdot 1}\cdot 1 = \frac{8}{11\cdot 9\cdot 7} = \frac{8}{693}$$
>
> **(d) $\int_0^{\pi/6} \cos^8(3A)\,dA$:**
> Substitute $u = 3A$, $dA = \frac{1}{3}\,du$; limits $A = 0 \to u = 0$ and $A = \pi/6 \to u = \pi/2$, with $m = 0, n = 8$ (both even, $\alpha = \pi/2$):
> $$\frac{1}{3}\int_0^{\pi/2} \cos^8 u\,du = \frac{1}{3}\cdot\frac{(1)(7\cdot 5\cdot 3\cdot 1)}{8\cdot 6\cdot 4\cdot 2}\cdot\frac{\pi}{2} = \frac{1}{3}\cdot\frac{105\pi}{768} = \frac{35\pi}{768}$$
>
> **(e) $\int_0^{\pi/2} 5\cos^6 x \sin^2 x\,dx$:**[^lec6-typo]
> With $m = 2, n = 6$ (both even, $\alpha = \pi/2$):
> $$5\cdot\frac{(1)(5\cdot 3\cdot 1)}{8\cdot 6\cdot 4\cdot 2}\cdot\frac{\pi}{2} = 5\cdot\frac{15\pi}{768} = \frac{25\pi}{256} \approx 0.30680$$
>
> **(f) $\int_0^{\pi/2} 12\sin^5\theta \cos^5\theta\,d\theta$:**
> With $m = 5, n = 5$ (odd, $\alpha = 1$):
> $$12\cdot\frac{(4\cdot 2)(4\cdot 2)}{10\cdot 8\cdot 6\cdot 4\cdot 2}\cdot 1 = 12\cdot\frac{64}{3840} = \frac{12}{60} = \frac{1}{5} = 0.2$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{\cos 2x}{4} - \dfrac{\cos 8x}{16} + C}$  
> > (b) $\boxed{\dfrac{3\pi}{512}}$  
> > (c) $\boxed{\dfrac{8}{693}}$  
> > (d) $\boxed{\dfrac{35\pi}{768}}$  
> > (e) $\boxed{\dfrac{25\pi}{256} \approx 0.30680}$  
> > (f) $\boxed{0.2}$

---

## 3. Trigonometric, Weierstrass, and rationalizing substitutions

### 3.1 Trigonometric substitution and completing the square

When an algebraic integrand contains a quadratic radical $\sqrt{a^2 - u^2}$, $\sqrt{a^2 + u^2}$, or $\sqrt{u^2 - a^2}$ (with $a > 0$) and no $u\,du$ factor is available in the numerator for ordinary $u$-substitution, a **trigonometric substitution** replaces the radical with a single trigonometric function *(Capote & Mandawe p. 204, Section XI)*.

| Radical in integrand | Substitution | Restricted $\theta$ domain | Differential $du$ | Simplified radical |
|---|---|---|---|---|
| $\sqrt{a^2 - u^2}$ | $u = a\sin\theta$ | $-\dfrac{\pi}{2} \le \theta \le \dfrac{\pi}{2}$ | $a\cos\theta\,d\theta$ | $a\cos\theta$ ($\ge 0$) |
| $\sqrt{a^2 + u^2}$ | $u = a\tan\theta$ | $-\dfrac{\pi}{2} < \theta < \dfrac{\pi}{2}$ | $a\sec^2\theta\,d\theta$ | $a\sec\theta$ ($> 0$) |
| $\sqrt{u^2 - a^2}$ | $u = a\sec\theta$ | $0 \le \theta < \dfrac{\pi}{2}$ ($u \ge a$) or $\pi \le \theta < \dfrac{3\pi}{2}$ ($u \le -a$) | $a\sec\theta\tan\theta\,d\theta$ | $a\tan\theta$ ($\ge 0$ on these intervals) |

![[c2-2-03.png|600]]
*Reference right triangles for the three standard trigonometric substitutions ($\sqrt{a^2-x^2}$, $\sqrt{a^2+x^2}$, $\sqrt{x^2-a^2}$) used to back-substitute $\theta$ into $x$, and the unit-circle projection for Weierstrass substitution $t = \tan(x/2)$.*

When the quadratic inside the radical or denominator has a linear $x$-term ($ax^2 + bx + c$), **complete the square first** to rewrite it as $a\big[(x + \frac{b}{2a})^2 \pm k^2\big]$, then set $u = x + \frac{b}{2a}$.

> [!tip] Quick fact: direct inverse-trig and inverse-hyperbolic radical forms
> Before drawing a triangle, check whether the integral already matches a standard table entry *(Capote & Mandawe pp. 200–202, Sections VIII.1–3, IX.1–3)*:
> - $\displaystyle\int \frac{du}{\sqrt{a^2 - u^2}} = \arcsin\frac{u}{a} + C$
> - $\displaystyle\int \frac{du}{a^2 + u^2} = \frac{1}{a}\arctan\frac{u}{a} + C$
> - $\displaystyle\int \frac{du}{u\sqrt{u^2 - a^2}} = \frac{1}{a}\operatorname{arcsec}\frac{\lvert u \rvert}{a} + C$
> - $\displaystyle\int \frac{du}{\sqrt{u^2 + a^2}} = \sinh^{-1}\frac{u}{a} + C = \ln\left(u + \sqrt{u^2 + a^2}\right) + C$
> - $\displaystyle\int \frac{du}{\sqrt{u^2 - a^2}} = \ln\left\lvert u + \sqrt{u^2 - a^2}\right\rvert + C$ *(equals $\cosh^{-1}(u/a) + C$ for $u > a$)*

> [!example] Worked Example 5. Trigonometric substitution and completing the square
> Evaluate:  
> (a) $\displaystyle\int \frac{dx}{(4 - x^2)^{3/2}}$ *(board-format example)*;  
> (b) $\displaystyle\int \frac{dx}{\sqrt{x^2 + 4x + 13}}$ *(board-format example)*;  
> (c) $\displaystyle\int \frac{dx}{x^2\sqrt{x^2 - 9}}$ for $x > 3$ *(board-format example)*;  
> (d) $\displaystyle\int \frac{4}{8 + 2x^2}\,dx$ *(DAY 12 Take-Home #20; AERC Day 18 p. 3 #1; DAY 12 Lecture #4)*.[^lec4-typo]
>
> **Basis.** Use the three trigonometric substitution triangles in (a)–(c), completing the square in (b), and factor out the leading coefficient of $x^2$ in (d) to match $\frac{du}{a^2 + u^2}$.
>
> **(a) $\int \dfrac{dx}{(4 - x^2)^{3/2}}$:**
> Let $x = 2\sin\theta$, $dx = 2\cos\theta\,d\theta$, and $\sqrt{4 - x^2} = 2\cos\theta$:
> $$\int \frac{2\cos\theta\,d\theta}{(2\cos\theta)^3} = \frac{1}{4}\int \sec^2\theta\,d\theta = \frac{1}{4}\tan\theta + C$$
> From the Case 1 triangle ($\sin\theta = x/2$, opposite $= x$, adjacent $= \sqrt{4 - x^2}$):
> $$\tan\theta = \frac{x}{\sqrt{4 - x^2}} \implies \int \frac{dx}{(4 - x^2)^{3/2}} = \frac{x}{4\sqrt{4 - x^2}} + C$$
>
> **(b) $\int \dfrac{dx}{\sqrt{x^2 + 4x + 13}}$:**
> Complete the square: $x^2 + 4x + 13 = (x + 2)^2 + 3^2$. Set $u = x + 2 = 3\tan\theta$, $dx = 3\sec^2\theta\,d\theta$, and $\sqrt{u^2 + 9} = 3\sec\theta$:
> $$\int \frac{3\sec^2\theta\,d\theta}{3\sec\theta} = \int \sec\theta\,d\theta = \ln\lvert\sec\theta + \tan\theta\rvert + C$$
> From the Case 2 triangle ($\tan\theta = \frac{x+2}{3}$, $\sec\theta = \frac{\sqrt{x^2+4x+13}}{3}$):
> $$\ln\left\lvert\frac{\sqrt{x^2 + 4x + 13} + (x + 2)}{3}\right\rvert + C_1 = \ln\left(x + 2 + \sqrt{x^2 + 4x + 13}\right) + C$$
> (absorbing $-\ln 3$ into $C$; since $x + 2 + \sqrt{(x+2)^2 + 9} > 0$, the absolute value is redundant).
>
> **(c) $\int \dfrac{dx}{x^2\sqrt{x^2 - 9}}$ ($x > 3$):**
> Let $x = 3\sec\theta$, $dx = 3\sec\theta\tan\theta\,d\theta$, and $\sqrt{x^2 - 9} = 3\tan\theta$:
> $$\int \frac{3\sec\theta\tan\theta\,d\theta}{(9\sec^2\theta)(3\tan\theta)} = \frac{1}{9}\int \cos\theta\,d\theta = \frac{1}{9}\sin\theta + C$$
> From the Case 3 triangle ($\sec\theta = x/3$, opposite $= \sqrt{x^2 - 9}$, hypotenuse $= x$):
> $$\sin\theta = \frac{\sqrt{x^2 - 9}}{x} \implies \int \frac{dx}{x^2\sqrt{x^2 - 9}} = \frac{\sqrt{x^2 - 9}}{9x} + C$$
>
> **(d) $\int \dfrac{4}{8 + 2x^2}\,dx$:**
> Divide numerator and denominator by $2$ to isolate $x^2 + a^2$:
> $$\int \frac{2}{4 + x^2}\,dx = 2\cdot\frac{1}{2}\arctan\left(\frac{x}{2}\right) + C = \arctan\left(\frac{x}{2}\right) + C$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{x}{4\sqrt{4 - x^2}} + C}$  
> > (b) $\boxed{\ln\left(x + 2 + \sqrt{x^2 + 4x + 13}\right) + C}$  
> > (c) $\boxed{\dfrac{\sqrt{x^2 - 9}}{9x} + C}$  
> > (d) $\boxed{\arctan\left(\dfrac{x}{2}\right) + C}$

### 3.2 Weierstrass, half-angle, and rationalizing substitutions

When an integrand is a **rational function of $\sin x$ and $\cos x$** (for instance $\frac{1}{1 + \sin x + \cos x}$ or $\frac{1}{3 + 5\cos x}$) that resists ordinary $u$-substitution, the **Weierstrass (half-angle tangent) substitution** converts it into an ordinary rational function of $t$ that can be solved by partial fractions.

> [!info] Weierstrass substitution
> Setting $t = \tan\dfrac{x}{2}$ for $-\pi < x < \pi$ yields three algebraic replacements:
> $$\sin x = \frac{2t}{1 + t^2}, \qquad \cos x = \frac{1 - t^2}{1 + t^2}, \qquad dx = \frac{2}{1 + t^2}\,dt$$
> (Any rational expression in $\sin x$ and $\cos x$ becomes a rational function of $t$.)

For **irrational algebraic integrands** and **Euler substitutions**:
- **Root substitution:** if the integrand contains $\sqrt[n]{ax + b}$ (or fractional powers $(ax+b)^{p/q}$ and $(ax+b)^{r/s}$), set $u = (ax + b)^{1/L}$ where $L = \operatorname{lcm}(q, s)$ to eliminate all fractional exponents.
- **Euler substitutions (for $\sqrt{ax^2 + bx + c}$ when avoiding trig sub):**
  1. First Euler substitution ($a > 0$): $\sqrt{ax^2 + bx + c} = t - \sqrt{a}\,x$.
  2. Second Euler substitution ($c > 0$): $\sqrt{ax^2 + bx + c} = xt + \sqrt{c}$.
  3. Third Euler substitution (real roots $r_1, r_2$): $\sqrt{a(x - r_1)(x - r_2)} = t(x - r_1)$.

> [!tip] Quick fact: half-angle identity sign for $\sqrt{1 - \cos x}$
> $\sqrt{1 - \cos x} = \sqrt{2\sin^2(x/2)} = \sqrt{2}\left\lvert\sin\dfrac{x}{2}\right\rvert$. On $[0, 2\pi]$, $\sin(x/2) \ge 0$, so the antiderivative is $-2\sqrt{2}\cos(x/2) + C$; on $[-2\pi, 0]$, $\sin(x/2) \le 0$ and the sign flips.

> [!example] Worked Example 6. Weierstrass, half-angle, exponential, and rationalizing substitutions
> Evaluate:  
> (a) $\displaystyle\int \sqrt{1 - \cos x}\,dx$ on $(0, 2\pi)$ *(DAY 12 Lecture #5, Take-Home #11)*;  
> (b) $\displaystyle\int \frac{dx}{1 + \sin x + \cos x}$ *(board-format example)*;  
> (c) $\displaystyle\int_0^1 \frac{e^x - 1}{e^x + 1}\,dx$ *(DAY 12 Take-Home #49)*;[^th49-def]  
> (d) $\displaystyle\int \frac{x\,dx}{\sqrt[3]{x + 1}}$ *(board-format example)*.
>
> **Basis.** Use the half-angle identity in (a), Weierstrass substitution $t = \tan(x/2)$ in (b), rewrite the numerator or substitute $u = e^x + 1$ in (c), and set $u = \sqrt[3]{x + 1}$ in (d).
>
> **(a) $\int \sqrt{1 - \cos x}\,dx$ ($0 < x < 2\pi$):**
> Using $1 - \cos x = 2\sin^2(x/2)$ and $\sin(x/2) > 0$ on $(0, 2\pi)$:
> $$\int \sqrt{2}\sin\left(\frac{x}{2}\right)dx = \sqrt{2}\left(-2\cos\frac{x}{2}\right) + C = -2\sqrt{2}\cos\left(\frac{x}{2}\right) + C$$
>
> **(b) $\int \dfrac{dx}{1 + \sin x + \cos x}$:**
> Substitute $\sin x = \dfrac{2t}{1+t^2}$, $\cos x = \dfrac{1-t^2}{1+t^2}$, $dx = \dfrac{2\,dt}{1+t^2}$:
> $$\int \frac{2/(1 + t^2)}{1 + \frac{2t}{1 + t^2} + \frac{1 - t^2}{1 + t^2}}\,dt = \int \frac{2}{(1 + t^2) + 2t + (1 - t^2)}\,dt = \int \frac{2}{2 + 2t}\,dt = \int \frac{dt}{1 + t}$$
> $$\ln\lvert 1 + t \rvert + C = \ln\left\lvert 1 + \tan\frac{x}{2}\right\rvert + C$$
>
> **(c) $\int_0^1 \dfrac{e^x - 1}{e^x + 1}\,dx$:**
> Rewrite the fraction as $\dfrac{2e^x - (e^x + 1)}{e^x + 1} = \dfrac{2e^x}{e^x + 1} - 1$ (or substitute $u = e^x$):
> $$\int_0^1 \left(\frac{2e^x}{e^x + 1} - 1\right)dx = \Big[2\ln(e^x + 1) - x\Big]_0^1 = \big(2\ln(e + 1) - 1\big) - \big(2\ln 2 - 0\big)$$
> $$2\ln\left(\frac{e + 1}{2}\right) - 1 \approx 0.2402$$
>
> **(d) $\int \dfrac{x\,dx}{\sqrt[3]{x + 1}}$:**
> Let $u = (x + 1)^{1/3}$, so $x = u^3 - 1$ and $dx = 3u^2\,du$:
> $$\int \frac{u^3 - 1}{u}\cdot 3u^2\,du = 3\int (u^4 - u)\,du = 3\left(\frac{u^5}{5} - \frac{u^2}{2}\right) + C = \frac{3}{5}(x + 1)^{5/3} - \frac{3}{2}(x + 1)^{2/3} + C$$
>
> > [!success] Answer
> > (a) $\boxed{-2\sqrt{2}\cos\left(\dfrac{x}{2}\right) + C}$ on $(0, 2\pi)$  
> > (b) $\boxed{\ln\left\lvert 1 + \tan\dfrac{x}{2}\right\rvert + C}$  
> > (c) $\boxed{2\ln\left(\dfrac{e + 1}{2}\right) - 1 \approx 0.2402}$  
> > (d) $\boxed{\dfrac{3}{5}(x + 1)^{5/3} - \dfrac{3}{2}(x + 1)^{2/3} + C}$

---

## 4. Rational functions and partial fraction decomposition

### 4.1 Long division and the four decomposition cases

A rational function $R(x) = \dfrac{P(x)}{Q(x)}$ is **proper** when $\deg P < \deg Q$ and **improper** when $\deg P \ge \deg Q$. **Always check degrees first:** if $\deg P \ge \deg Q$, perform polynomial long division to write $R(x) = S(x) + \dfrac{r(x)}{Q(x)}$ with $\deg r < \deg Q$ before decomposing $\dfrac{r(x)}{Q(x)}$.

Every real polynomial $Q(x)$ factors over $\mathbb{R}$ into powers of linear factors $(ax + b)^m$ and irreducible quadratic factors $(ax^2 + bx + c)^k$ (where $b^2 - 4ac < 0$). Those factors give the **four partial-fraction cases** *(Capote & Mandawe pp. 204–206, Section XII)*:

| Case | Factor in denominator $Q(x)$ | Partial-fraction template terms | Antiderivative tools needed |
|---|---|---|---|
| **1. Distinct linear** | $(ax + b)$ | $\dfrac{A}{ax + b}$ | $\ln\lvert ax + b \rvert$ |
| **2. Repeated linear** | $(ax + b)^m$ | $\dfrac{A_1}{ax + b} + \dfrac{A_2}{(ax + b)^2} + \cdots + \dfrac{A_m}{(ax + b)^m}$ | $\ln$ for $k=1$; power rule for $k \ge 2$ |
| **3. Distinct irreducible quadratic** | $(ax^2 + bx + c)$ | $\dfrac{Bx + C}{ax^2 + bx + c}$ (or $\dfrac{B(2ax + b) + C}{ax^2 + bx + c}$) | $\ln(ax^2+bx+c)$ + $\arctan$ |
| **4. Repeated irreducible quadratic** | $(ax^2 + bx + c)^k$ | $\displaystyle\sum_{j=1}^{k} \frac{B_j x + C_j}{(ax^2 + bx + c)^j}$ | $\ln$/power rule + trig sub for $j \ge 2$ |

![[c2-2-04.png|520]]
*Partial fraction decomposition of $f(x) = \frac{x}{(x+1)(x+2)} = \frac{2}{x+2} - \frac{1}{x+1}$, isolating the simple poles at $x = -2$ and $x = -1$ and evaluating the shaded integral over $[2, 4]$.*

> [!tip] Quick fact: Heaviside cover-up shortcut (distinct linear factors)
> To find the coefficient $A_i$ over a **non-repeated** linear factor $(x - r_i)$ in $\dfrac{P(x)}{(x - r_1)(x - r_2)\cdots(x - r_n)}$, cover up $(x - r_i)$ in the denominator and evaluate the rest at $x = r_i$:
> $$A_i = \left.\frac{P(x)}{\prod_{j \neq i}(x - r_j)}\right|_{x = r_i}$$
> *(Do not use cover-up directly for intermediate powers $(x - r)^{k}$ with $k < m$ in Case 2; only the highest power $A_m$ comes from plugging in $x = r$.)*

> [!note] Capote and Mandawe derivative-splitting template for Cases 3 and 4
> Capote and Mandawe (pp. 205–206, Section XII.3–4) writes the numerator over $x^2 + 6x + 18$ as $B(2x + 6) + C$ instead of $Bx + C$. Because $2x + 6 = \frac{d}{dx}(x^2 + 6x + 18)$, splitting the fraction immediately isolates a $\frac{du}{u}$ logarithm term $B\ln(x^2 + 6x + 18)$ plus an $\arctan$ term from $\frac{C}{(x+3)^2 + 9}$. Note that book p. 206 prints the Case 4 template with constants $A, B, C, D, E$ and then misprints "solve for A,B, & C," omitting $D$ and $E$[^mc-case4-typo].

> [!example] Worked Example 7. Long division and linear partial fractions (Cases 1 and 2)
> Evaluate:  
> (a) $\displaystyle\int_2^4 \frac{x}{(x + 1)(x + 2)}\,dx$ *(DAY 12 Lecture #7)*;  
> (b) $\displaystyle\int \frac{3\,dx}{x(x + 3)}$ *(DAY 12 Take-Home #61)*;  
> (c) $\displaystyle\int \frac{x^3 + 2x + 5}{(x - 1)^2}\,dx$ *(board-format example: long division + Case 2)*.
>
> **Basis.** Use the Heaviside cover-up rule for the distinct linear poles in (a) and (b). In (c), divide the cubic numerator by $x^2 - 2x + 1$ first, then decompose the proper remainder.
>
> **(a) $\int_2^4 \dfrac{x}{(x+1)(x+2)}\,dx$:**
> Write $\dfrac{x}{(x+1)(x+2)} = \dfrac{A}{x+1} + \dfrac{B}{x+2}$. By cover-up:
> $$A = \left.\frac{x}{x + 2}\right|_{x=-1} = \frac{-1}{1} = -1, \qquad B = \left.\frac{x}{x + 1}\right|_{x=-2} = \frac{-2}{-1} = 2$$
> Integrate from $2$ to $4$:
> $$\int_2^4 \left(\frac{2}{x + 2} - \frac{1}{x + 1}\right)dx = \Big[2\ln(x + 2) - \ln(x + 1)\Big]_2^4 = \left[\ln\frac{(x + 2)^2}{x + 1}\right]_2^4$$
> $$\ln\frac{36}{5} - \ln\frac{16}{3} = \ln\left(\frac{36}{5}\cdot\frac{3}{16}\right) = \ln\frac{27}{20} \approx 0.3001$$
>
> **(b) $\int \dfrac{3\,dx}{x(x + 3)}$:**
> $$\frac{3}{x(x + 3)} = \frac{A}{x} + \frac{B}{x + 3}, \qquad A = \frac{3}{3} = 1, \quad B = \frac{3}{-3} = -1$$
> $$\int \left(\frac{1}{x} - \frac{1}{x + 3}\right)dx = \ln\lvert x \rvert - \ln\lvert x + 3 \rvert + C = \ln\left\lvert\frac{x}{x + 3}\right\rvert + C$$
>
> **(c) $\int \dfrac{x^3 + 2x + 5}{(x - 1)^2}\,dx$:**
> Polynomial long division of $x^3 + 2x + 5$ by $x^2 - 2x + 1$ gives quotient $x + 2$ and remainder $5x + 3$:
> $$\frac{x^3 + 2x + 5}{(x - 1)^2} = x + 2 + \frac{5x + 3}{(x - 1)^2}$$
> Decompose the proper fraction (Case 2):
> $$\frac{5x + 3}{(x - 1)^2} = \frac{A}{x - 1} + \frac{B}{(x - 1)^2} \implies 5x + 3 = A(x - 1) + B$$
> Setting $x = 1$ gives $B = 8$; matching the $x$-coefficient gives $A = 5$:
> $$\int \left(x + 2 + \frac{5}{x - 1} + \frac{8}{(x - 1)^2}\right)dx = \frac{x^2}{2} + 2x + 5\ln\lvert x - 1 \rvert - \frac{8}{x - 1} + C$$
>
> > [!success] Answer
> > (a) $\boxed{\ln\dfrac{27}{20} \approx 0.300}$  
> > (b) $\boxed{\ln\left\lvert\dfrac{x}{x + 3}\right\rvert + C}$  
> > (c) $\boxed{\dfrac{x^2}{2} + 2x + 5\ln\lvert x - 1 \rvert - \dfrac{8}{x - 1} + C}$

### 4.2 Irreducible quadratic factors (Cases 3 and 4)

For an irreducible quadratic factor $ax^2 + bx + c$ ($b^2 - 4ac < 0$), split the linear numerator into a multiple of the denominator's derivative $2ax + b$ plus a constant, complete the square in the denominator, and use $\int \frac{du}{u^2 + k^2} = \frac{1}{k}\arctan\frac{u}{k}$ when the power is $1$, or trigonometric substitution $u = k\tan\theta$ when the power is $j \ge 2$ *(Capote & Mandawe p. 206, Note b–c)*.

> [!example] Worked Example 8. Irreducible quadratic partial fractions (Cases 3 and 4)
> Evaluate:  
> (a) $\displaystyle\int \frac{x^2 + 2x + 3}{x(x^2 + 6x + 18)}\,dx$ *(board-format example on Capote & Mandawe p. 205 template)*;  
> (b) $\displaystyle\int \frac{2x^3 + 3x}{(x^2 + 1)^2}\,dx$ *(board-format example, Case 4)*.
>
> **Basis.** Use the derivative-splitting template $B(2x + 6) + C$ in (a) and equate polynomial coefficients in (b).
>
> **(a) $\int \dfrac{x^2 + 2x + 3}{x(x^2 + 6x + 18)}\,dx$ (note discriminant $6^2 - 4(1)(18) = -36 < 0$):**
> $$\frac{x^2 + 2x + 3}{x(x^2 + 6x + 18)} = \frac{A}{x} + \frac{B(2x + 6) + C}{x^2 + 6x + 18}$$
> Multiply through by $x(x^2 + 6x + 18)$:
> $$x^2 + 2x + 3 = A(x^2 + 6x + 18) + (2Bx + 6B + C)x$$
> Setting $x = 0$ gives $18A = 3 \implies A = \dfrac{1}{6}$. Equating $x^2$ and $x$ coefficients:
> - $x^2$: $A + 2B = 1 \implies 2B = \dfrac{5}{6} \implies B = \dfrac{5}{12}$
> - $x^1$: $6A + 6B + C = 2 \implies 1 + \dfrac{5}{2} + C = 2 \implies C = -\dfrac{3}{2}$
>
> Complete the square: $x^2 + 6x + 18 = (x + 3)^2 + 3^2$:
> $$\int \left[\frac{1/6}{x} + \frac{5}{12}\cdot\frac{2x + 6}{x^2 + 6x + 18} - \frac{3}{2}\cdot\frac{1}{(x + 3)^2 + 3^2}\right]dx$$
> $$\frac{1}{6}\ln\lvert x \rvert + \frac{5}{12}\ln(x^2 + 6x + 18) - \frac{3}{2}\cdot\frac{1}{3}\arctan\left(\frac{x + 3}{3}\right) + C$$
>
> **(b) $\int \dfrac{2x^3 + 3x}{(x^2 + 1)^2}\,dx$ (Case 4):**
> Write the Case 4 decomposition:
> $$\frac{2x^3 + 3x}{(x^2 + 1)^2} = \frac{Ax + B}{x^2 + 1} + \frac{Cx + D}{(x^2 + 1)^2}$$
> Clear denominators:
> $$2x^3 + 3x = (Ax + B)(x^2 + 1) + Cx + D = Ax^3 + Bx^2 + (A + C)x + (B + D)$$
> Equating coefficients gives $A = 2$, $B = 0$, $2 + C = 3 \implies C = 1$, and $D = 0$:
> $$\int \left(\frac{2x}{x^2 + 1} + \frac{x}{(x^2 + 1)^2}\right)dx$$
> Let $u = x^2 + 1$, $du = 2x\,dx$:
> $$\ln(x^2 + 1) + \frac{1}{2}\int u^{-2}\,du = \ln(x^2 + 1) - \frac{1}{2(x^2 + 1)} + C$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{1}{6}\ln\lvert x \rvert + \dfrac{5}{12}\ln(x^2 + 6x + 18) - \dfrac{1}{2}\arctan\left(\dfrac{x + 3}{3}\right) + C}$  
> > (b) $\boxed{\ln(x^2 + 1) - \dfrac{1}{2(x^2 + 1)} + C}$

---

## 5. Improper integrals, special functions, and numerical integration

### 5.1 Improper integrals (Types 1 and 2) and comparison tests

A definite integral $\int_a^b f(x)\,dx$ is **proper** only when $[a, b]$ is finite and $f$ is bounded on $[a, b]$. When either condition fails, the integral is **improper** and is defined by a limit.

> [!info] Improper integrals (Types 1 and 2)
> - **Type 1 (infinite interval):**
>   $$\int_a^{\infty} f(x)\,dx = \lim_{t \to \infty} \int_a^t f(x)\,dx, \qquad \int_{-\infty}^b f(x)\,dx = \lim_{t \to -\infty} \int_t^b f(x)\,dx$$
>   For $\int_{-\infty}^{\infty} f(x)\,dx = \int_{-\infty}^c f(x)\,dx + \int_c^{\infty} f(x)\,dx$, **both** pieces must converge independently.
> - **Type 2 (infinite discontinuity):** if $f$ has a vertical asymptote at $x = b^-$ (or $a^+$), replace the singular endpoint with a one-sided limit ($t \to b^-$ or $t \to a^+$). If the discontinuity lies at an interior point $c \in (a, b)$, split at $c$ into $\int_a^c f(x)\,dx + \int_c^b f(x)\,dx$; **both** must converge.
> - If the defining limit exists as a finite real number, the integral **converges**; otherwise it **diverges**.

**Cauchy Principal Value (PV).** For a symmetric doubly infinite integral $\int_{-\infty}^{\infty} f(x)\,dx$, $\operatorname{PV}\int_{-\infty}^{\infty} f(x)\,dx = \lim_{R \to \infty}\int_{-R}^{R} f(x)\,dx$. Because the two tails cancel symmetrically, $\operatorname{PV}\int_{-\infty}^{\infty} x\,dx = 0$ even though the improper integral $\int_{-\infty}^{\infty} x\,dx$ **diverges**. An improper integral converges only when the two limits are taken independently.

> [!tip] Quick fact: $p$-integral convergence thresholds
> - **Infinite tail ($[1, \infty)$):** $\displaystyle\int_1^{\infty} \frac{dx}{x^p}$ **converges** to $\dfrac{1}{p - 1}$ if **$p > 1$**, and **diverges** if **$p \le 1$**.
> - **Origin singularity ($(0, 1]$):** $\displaystyle\int_0^1 \frac{dx}{x^p}$ **converges** to $\dfrac{1}{1 - p}$ if **$p < 1$**, and **diverges** if **$p \ge 1$**.
> - Notice the reversal: large $p$ helps at $\infty$, whereas small $p$ helps at $0$.

When an improper integral cannot be integrated in closed form, test convergence against a known benchmark ($p$-integral or $e^{-ax}$) for $f(x), g(x) \ge 0$ on $[a, \infty)$:
- **Direct Comparison Test:** if $0 \le f(x) \le g(x)$ and $\int_a^\infty g(x)\,dx$ converges, then $\int_a^\infty f(x)\,dx$ converges. If $0 \le g(x) \le f(x)$ and $\int_a^\infty g(x)\,dx$ diverges, then $\int_a^\infty f(x)\,dx$ diverges.
- **Limit Comparison Test:** if $f(x) \ge 0$, $g(x) > 0$, and $\lim_{x \to \infty} \dfrac{f(x)}{g(x)} = L$ with $0 < L < \infty$, then $\int_a^\infty f(x)\,dx$ and $\int_a^\infty g(x)\,dx$ either both converge or both diverge.

![[c2-2-05.png|560]]
*Comparison of Type 1 $p$-integrals showing finite area $1$ under $1/x^2$ versus divergent area under $1/x$ (a), and Trapezoidal ($T_6$) versus Midpoint ($M_6$) approximations of $\int_0^3 \frac{dx}{x+1} = \ln 4$ (b).*

> [!example] Worked Example 9. Improper integrals and comparison tests
> Determine convergence or evaluate:  
> (a) $\displaystyle\int_1^{\infty} \frac{dx}{x^2}$ versus $\displaystyle\int_1^{\infty} \frac{dx}{x}$;  
> (b) $\displaystyle\int_0^4 \frac{dx}{\sqrt{4 - x}}$;  
> (c) $\displaystyle\int_{-1}^1 \frac{dx}{x^2}$;  
> (d) Test convergence of $\displaystyle\int_1^{\infty} \frac{\cos^2 x}{x^2 + 1}\,dx$ *(all board-format examples)*.
>
> **Basis.** Replace every infinite bound or vertical asymptote with an explicit limit, and split at any interior singularity.
>
> **(a) Type 1 $p$-integrals:**
> $$\int_1^{\infty} \frac{dx}{x^2} = \lim_{t \to \infty}\left[-\frac{1}{x}\right]_1^t = \lim_{t \to \infty}\left(-\frac{1}{t} + 1\right) = 1 \quad (\text{converges})$$
> $$\int_1^{\infty} \frac{dx}{x} = \lim_{t \to \infty}\Big[\ln x\Big]_1^t = \lim_{t \to \infty} \ln t = \infty \quad (\text{diverges})$$
>
> **(b) Type 2 endpoint discontinuity at $x = 4^-$:**
> $$\int_0^4 \frac{dx}{\sqrt{4 - x}} = \lim_{t \to 4^-}\Big[-2\sqrt{4 - x}\Big]_0^t = \lim_{t \to 4^-}\left(-2\sqrt{4 - t} + 4\right) = 4 \quad (\text{converges})$$
>
> **(c) Type 2 interior discontinuity at $x = 0$:**
> Never apply the Fundamental Theorem blindly across $x = 0$ (which falsely yields $[-1/x]_{-1}^1 = -2 < 0$ for a positive integrand). Split at $x = 0$:
> $$\int_0^1 \frac{dx}{x^2} = \lim_{t \to 0^+}\left(-\frac{1}{1} + \frac{1}{t}\right) = \infty \implies \int_{-1}^1 \frac{dx}{x^2}\text{ diverges}$$
>
> **(d) Direct Comparison Test for $\int_1^{\infty} \dfrac{\cos^2 x}{x^2 + 1}\,dx$:**
> For all $x \ge 1$, $0 \le \dfrac{\cos^2 x}{x^2 + 1} \le \dfrac{1}{x^2 + 1} < \dfrac{1}{x^2}$. Since $\int_1^{\infty} \dfrac{dx}{x^2} = 1$ converges, $\int_1^{\infty} \dfrac{\cos^2 x}{x^2 + 1}\,dx$ **converges** (and is bounded above by $\int_1^{\infty} \frac{dx}{x^2 + 1} = \frac{\pi}{4} \approx 0.785$).
>
> > [!success] Answer
> > (a) $\boxed{1}$ (converges); $\boxed{\text{diverges}}$  
> > (b) $\boxed{4}$ (converges)  
> > (c) $\boxed{\text{diverges}}$ (interior pole at $x = 0$)  
> > (d) $\boxed{\text{converges}}$ by Direct Comparison with $1/x^2$

### 5.2 Leibniz integral rule (differentiation under the integral sign)

When an integral depends on an external parameter $x$ through its limits, its integrand, or both, the **Leibniz integral rule** differentiates directly without evaluating the antiderivative first.

> [!info] Leibniz integral rule
> If $f(x, t)$ and $\dfrac{\partial f}{\partial x}(x, t)$ are continuous, and $a(x), b(x)$ are differentiable:
> $$\frac{d}{dx}\int_{a(x)}^{b(x)} f(x, t)\,dt = f\big(x, b(x)\big)\,b'(x) - f\big(x, a(x)\big)\,a'(x) + \int_{a(x)}^{b(x)} \frac{\partial f}{\partial x}(x, t)\,dt$$
> When the limits $a$ and $b$ are constants, the boundary terms vanish and $\dfrac{d}{dx}\int_a^b f(x, t)\,dt = \int_a^b \dfrac{\partial f}{\partial x}(x, t)\,dt$ (**Feynman's trick**).

> [!example] Worked Example 10. Leibniz integral rule and parameter differentiation
> **(a)** Find $\dfrac{d}{dx}\displaystyle\int_x^{x^2} \frac{\sin t}{t}\,dt$ for $x > 0$.  
> **(b)** Evaluate $I(a) = \displaystyle\int_0^{\infty} \frac{e^{-x} - e^{-ax}}{x}\,dx$ for $a > 0$ using Feynman's trick *(both board-format examples)*.
>
> **Basis.** In (a), the integrand does not depend on $x$, so only the two variable-limit terms appear. In (b), differentiate $I(a)$ with respect to $a$ to cancel the $1/x$ factor, then integrate $I'(a)$ back with $I(1) = 0$.
>
> **(a) Variable limits $a(x) = x$, $b(x) = x^2$:**
> $$\frac{d}{dx}\int_x^{x^2} \frac{\sin t}{t}\,dt = \frac{\sin(x^2)}{x^2}\cdot(2x) - \frac{\sin x}{x}\cdot(1) + 0 = \frac{2\sin(x^2) - \sin x}{x}$$
>
> **(b) Parameter integral $I(a) = \int_0^{\infty} \dfrac{e^{-x} - e^{-ax}}{x}\,dx$ ($a > 0$):**
> Differentiate under the integral sign with respect to $a$:
> $$I'(a) = \int_0^{\infty} \frac{\partial}{\partial a}\left(\frac{e^{-x} - e^{-ax}}{x}\right)dx = \int_0^{\infty} \frac{x e^{-ax}}{x}\,dx = \int_0^{\infty} e^{-ax}\,dx = \left[-\frac{e^{-ax}}{a}\right]_0^{\infty} = \frac{1}{a}$$
> Integrate with respect to $a$:
> $$I(a) = \ln a + C$$
> Evaluate the boundary condition at $a = 1$: $I(1) = \int_0^{\infty} \frac{e^{-x} - e^{-x}}{x}\,dx = 0 = \ln(1) + C \implies C = 0$.
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{2\sin(x^2) - \sin x}{x}}$  
> > (b) $\boxed{\ln a}$

### 5.3 Gamma, Beta, and introductory elliptic integrals

Many engineering integrals in Laplace transforms, probability, and heat transfer cannot be written in terms of elementary functions and instead define the **Gamma**, **Beta**, and **elliptic** functions.

> [!info] Gamma and Beta functions
> - **Gamma function** (converges for $n > 0$):
>   $$\Gamma(n) = \int_0^{\infty} x^{n - 1} e^{-x}\,dx$$
> - **Beta function** (converges for $m > 0, n > 0$):
>   $$B(m, n) = \int_0^1 x^{m - 1}(1 - x)^{n - 1}\,dx = 2\int_0^{\pi/2} \sin^{2m - 1}\theta \cos^{2n - 1}\theta\,d\theta$$

Key identities linking Gamma, Beta, factorials, and Wallis's formula:
1. **Recursion:** $\Gamma(n + 1) = n\,\Gamma(n)$, which gives $\Gamma(n + 1) = n!$ for non-negative integers $n = 0, 1, 2, \dots$ (with $\Gamma(1) = 0! = 1$).
2. **Half-integer anchor:** $\Gamma\!\left(\dfrac{1}{2}\right) = \sqrt{\pi}$ (from the Gaussian integral $\int_0^{\infty} e^{-t^2}\,dt = \dfrac{\sqrt{\pi}}{2}$).
3. **Euler's reflection formula:** $\Gamma(z)\,\Gamma(1 - z) = \dfrac{\pi}{\sin(\pi z)}$ for $0 < z < 1$.
4. **Beta–Gamma identity:** $B(m, n) = \dfrac{\Gamma(m)\,\Gamma(n)}{\Gamma(m + n)}$, which extends Wallis's formula to non-integer exponents:
   $$\int_0^{\pi/2} \sin^p\theta \cos^q\theta\,d\theta = \frac{1}{2}B\!\left(\frac{p + 1}{2},\, \frac{q + 1}{2}\right) = \frac{\Gamma\!\left(\frac{p+1}{2}\right)\Gamma\!\left(\frac{q+1}{2}\right)}{2\,\Gamma\!\left(\frac{p+q+2}{2}\right)}$$

> [!info] Elliptic integrals (first and second kind)
> Integrals containing square roots of third- or fourth-degree polynomials—most famously the arc length of an ellipse $\frac{x^2}{a^2} + \frac{y^2}{b^2} = 1$ with eccentricity $k = e = \sqrt{1 - b^2/a^2} \in (0, 1)$—are **non-elementary** (no finite combination of polynomials, logs, exponentials, or trig functions gives their antiderivative). In Legendre form:
> - **Incomplete elliptic integral of the first kind:** $F(\phi, k) = \displaystyle\int_0^{\phi} \frac{d\theta}{\sqrt{1 - k^2\sin^2\theta}}$; complete form $K(k) = F(\pi/2, k)$.
> - **Incomplete elliptic integral of the second kind:** $E(\phi, k) = \displaystyle\int_0^{\phi} \sqrt{1 - k^2\sin^2\theta}\,d\theta$; complete form $E(k) = E(\pi/2, k)$.
> - **Ellipse perimeter:** $P = 4a\,E(k)$ *(board-style approximations include Ramanujan's formula $P \approx \pi\big[3(a+b) - \sqrt{(3a+b)(a+3b)}\big]$).*

> [!tip] Quick fact: non-elementary board integrals ("non-integrability functions")
> Board theory MCQs refer to functions without elementary antiderivatives as **non-integrability functions**: $\int e^{-x^2}\,dx$, $\int \frac{\sin x}{x}\,dx$, $\int \sin(x^2)\,dx$, $\int \frac{e^x}{x}\,dx$, and $\int \sqrt{1 - k^2\sin^2\theta}\,d\theta$ ($0 < k < 1$). Watch for the trick option in an "except one" question such as $\int \sin x \cos(2x)\,dx$, which *is* elementary via product-to-sum.

> [!example] Worked Example 11. Gamma, Beta, and complete elliptic integrals
> Evaluate or express in closed/standard form:  
> (a) $\displaystyle\int_0^{\infty} x^4 e^{-2x}\,dx$;  
> (b) $\displaystyle\int_0^{\pi/2} \sqrt{\tan\theta}\,d\theta$;  
> (c) Find the perimeter of the ellipse $\dfrac{x^2}{25} + \dfrac{y^2}{9} = 1$ in terms of $E(k)$ and compute its numerical value *(all board-format examples)*.
>
> **Basis.** Scale the exponential argument to $e^{-u}$ in (a), rewrite $\sqrt{\tan\theta}$ as $\sin^{1/2}\theta \cos^{-1/2}\theta$ for Beta/Gamma and the reflection formula in (b), and parameterize the ellipse by $x = 5\sin\theta$, $y = 3\cos\theta$ in (c).
>
> **(a) $\int_0^{\infty} x^4 e^{-2x}\,dx$:**
> Let $u = 2x$, so $x = u/2$ and $dx = du/2$:
> $$\int_0^{\infty} \left(\frac{u}{2}\right)^4 e^{-u}\,\frac{du}{2} = \frac{1}{32}\int_0^{\infty} u^{5 - 1} e^{-u}\,du = \frac{\Gamma(5)}{32} = \frac{4!}{32} = \frac{24}{32} = \frac{3}{4}$$
>
> **(b) $\int_0^{\pi/2} \sqrt{\tan\theta}\,d\theta$:**
> Rewrite as $\int_0^{\pi/2} \sin^{1/2}\theta \cos^{-1/2}\theta\,d\theta$. Match $p = 1/2$, $q = -1/2$:
> $$\frac{p + 1}{2} = \frac{3}{4}, \qquad \frac{q + 1}{2} = \frac{1}{4}, \qquad \frac{p + q + 2}{2} = 1$$
> Using the Beta–Gamma identity and $\Gamma(1) = 1$:
> $$\frac{\Gamma(3/4)\,\Gamma(1/4)}{2\,\Gamma(1)} = \frac{1}{2}\Gamma\!\left(\frac{1}{4}\right)\Gamma\!\left(1 - \frac{1}{4}\right)$$
> Apply Euler's reflection formula with $z = 1/4$:
> $$\frac{1}{2}\cdot\frac{\pi}{\sin(\pi/4)} = \frac{\pi}{2(1/\sqrt{2})} = \frac{\pi}{\sqrt{2}} \approx 2.2214$$
>
> **(c) Perimeter of $\dfrac{x^2}{25} + \dfrac{y^2}{9} = 1$ ($a = 5, b = 3$):**
> Eccentricity $k = \sqrt{1 - \dfrac{b^2}{a^2}} = \sqrt{1 - \dfrac{9}{25}} = \dfrac{4}{5} = 0.8$. Using $x = 5\sin\theta$, $y = 3\cos\theta$:
> $$ds = \sqrt{(5\cos\theta)^2 + (-3\sin\theta)^2}\,d\theta = \sqrt{25 - 16\sin^2\theta}\,d\theta = 5\sqrt{1 - 0.64\sin^2\theta}\,d\theta$$
> By fourfold symmetry:
> $$P = 4\int_0^{\pi/2} 5\sqrt{1 - 0.8^2\sin^2\theta}\,d\theta = 20\,E(0.8) \approx 25.5270$$
> (Ramanujan's algebraic approximation gives $\pi[3(8) - \sqrt{18\cdot 14}] \approx 25.5270$, which agrees to six significant digits.)
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{3}{4}}$  
> > (b) $\boxed{\dfrac{\pi}{\sqrt{2}} \approx 2.2214}$  
> > (c) $\boxed{P = 20\,E(0.8) \approx 25.527}$

### 5.4 Numerical integration and error bounds

When a definite integral $\int_a^b f(x)\,dx$ has no elementary antiderivative or is given only as tabulated measurements at $n + 1$ equally spaced nodes $x_i = a + i h$ ($h = \dfrac{b - a}{n}$, $y_i = f(x_i)$), approximate it using composite quadrature rules:

| Method | Subinterval requirement | Composite formula ($h = \dfrac{b - a}{n}$) | Error bound ($\lvert E \rvert \le \dots$) | Exact for polynomials up to degree |
|---|---|---|---|---|
| **Midpoint ($M_n$)** | any $n \ge 1$ | $h\displaystyle\sum_{i=1}^{n} f\!\left(\frac{x_{i-1} + x_i}{2}\right)$ | $\dfrac{K_2(b - a)^3}{24 n^2}$ | $1$ (linear) |
| **Trapezoidal ($T_n$)** | any $n \ge 1$ | $\dfrac{h}{2}\big(y_0 + 2y_1 + 2y_2 + \cdots + 2y_{n-1} + y_n\big)$ | $\dfrac{K_2(b - a)^3}{12 n^2}$ | $1$ (linear) |
| **Simpson's $1/3$ ($S_n$)** | **$n$ even** | $\dfrac{h}{3}\big(y_0 + 4y_1 + 2y_2 + 4y_3 + \cdots + 4y_{n-1} + y_n\big)$ | $\dfrac{K_4(b - a)^5}{180 n^4}$ | $3$ (cubic) |
| **Simpson's $3/8$** | **$n$ divisible by $3$** | $\dfrac{3h}{8}\big(y_0 + 3y_1 + 3y_2 + 2y_3 + 3y_4 + \cdots + 3y_{n-1} + y_n\big)$ | $\dfrac{K_4(b - a)^5}{80 n^4}$ | $3$ (cubic) |

Here $K_2 = \max_{x \in [a,b]}\lvert f''(x) \rvert$ and $K_4 = \max_{x \in [a,b]}\lvert f^{(4)}(x) \rvert$. Notice two structural facts:
1. $M_n$ has **half** the error bound of $T_n$ (with opposite sign when $f''$ keeps constant sign, because the tangent at the midpoint undercuts a concave-up curve by half as much as the secant chord overshoots it).
2. Both Simpson's $1/3$ and $3/8$ rules are exact for **cubic** polynomials despite fitting quadratics ($1/3$) or cubics ($3/8$), giving $O(n^{-4})$ convergence; Simpson's $1/3$ has a smaller error constant ($1/180$ vs. $1/80$) at the same step $h$.

> [!tip] Quick fact: memorizing Simpson's weight patterns
> - **Simpson's $1/3$ ($n$ even):** endpoints weight $1$, odd interior indices ($y_1, y_3, \dots$) weight **$4$**, even interior indices ($y_2, y_4, \dots$) weight **$2$**, multiplied by $\dfrac{h}{3}$.
> - **Simpson's $3/8$ ($n$ multiple of $3$):** endpoints weight $1$, indices divisible by $3$ ($y_3, y_6, \dots$) weight **$2$**, all other interior indices weight **$3$**, multiplied by $\dfrac{3h}{8}$.

> [!example] Worked Example 12. Numerical integration and error bounds
> Approximate $\displaystyle\int_0^3 \frac{dx}{x + 1}$ (exact value $\ln 4 \approx 1.386294$) using $n = 6$ subintervals ($h = 0.5$) by:  
> (a) Midpoint rule $M_6$;  
> (b) Trapezoidal rule $T_6$;  
> (c) Simpson's $1/3$ rule $S_6$;  
> (d) Simpson's $3/8$ rule; and  
> (e) Compute the theoretical error bounds for $T_6$ and $S_6$ *(board-format example)*.
>
> **Basis.** With $a = 0, b = 3, n = 6$, the step size is $h = (3 - 0)/6 = 0.5$. Tabulate the nodes and midpoints of $f(x) = 1/(x + 1)$ to six decimal places.
>
> | $i$ | $x_i$ | $y_i = \frac{1}{x_i + 1}$ | Midpoint $\bar{x}_i$ | $f(\bar{x}_i)$ |
> |---|---|---|---|---|
> | $0$ | $0.0$ | $1.000000$ | $0.25$ | $0.800000$ |
> | $1$ | $0.5$ | $0.666667$ | $0.75$ | $0.571429$ |
> | $2$ | $1.0$ | $0.500000$ | $1.25$ | $0.444444$ |
> | $3$ | $1.5$ | $0.400000$ | $1.75$ | $0.363636$ |
> | $4$ | $2.0$ | $0.333333$ | $2.25$ | $0.307692$ |
> | $5$ | $2.5$ | $0.285714$ | $2.75$ | $0.266667$ |
> | $6$ | $3.0$ | $0.250000$ | — | — |
>
> **(a) Midpoint rule $M_6$:**
> $$M_6 = 0.5\big(0.800000 + 0.571429 + 0.444444 + 0.363636 + 0.307692 + 0.266667\big) = 1.376934 \quad (\text{error } 0.009360)$$
>
> **(b) Trapezoidal rule $T_6$:**
> $$T_6 = \frac{0.5}{2}\big[1 + 2(0.666667 + 0.500000 + 0.400000 + 0.333333 + 0.285714) + 0.25\big] = 1.405357 \quad (\text{error } 0.019063)$$
>
> **(c) Simpson's $1/3$ rule $S_6$:**
> $$S_6 = \frac{0.5}{3}\big[1 + 4(0.666667 + 0.400000 + 0.285714) + 2(0.500000 + 0.333333) + 0.25\big] = 1.387698 \quad (\text{error } 0.001404)$$
>
> **(d) Simpson's $3/8$ rule ($n = 6$, two blocks of $3$):**
> $$S_{3/8} = \frac{3(0.5)}{8}\big[1 + 3(0.666667 + 0.500000) + 2(0.400000) + 3(0.333333 + 0.285714) + 0.25\big] = 1.388839 \quad (\text{error } 0.002545)$$
>
> **(e) Theoretical error bounds:**
> Differentiate $f(x) = (x + 1)^{-1}$ on $[0, 3]$:
> $$f''(x) = \frac{2}{(x + 1)^3} \implies K_2 = \lvert f''(0) \rvert = 2, \qquad f^{(4)}(x) = \frac{24}{(x + 1)^5} \implies K_4 = \lvert f^{(4)}(0) \rvert = 24$$
> $$\lvert E_T \rvert \le \frac{2(3)^3}{12(6)^2} = \frac{54}{432} = 0.125, \qquad \lvert E_S \rvert \le \frac{24(3)^5}{180(6)^4} = \frac{5832}{233280} = 0.025$$
>
> > [!success] Answer
> > (a) $M_6 = \boxed{1.376934}$  
> > (b) $T_6 = \boxed{1.405357}$  
> > (c) $S_6\text{ }(1/3) = \boxed{1.387698}$  
> > (d) $S_{3/8} = \boxed{1.388839}$  
> > (e) $\lvert E_T \rvert \le \boxed{0.125}$, $\lvert E_S \rvert \le \boxed{0.025}$

---

## 6. Self-checks

> [!question]- 1. Why does LIATE place $\ln x$ and $\arctan x$ ahead of $x^2$, even though differentiating $x^2$ eventually reaches zero?
> > [!success]- Answer
> > You cannot set $dv = \ln x\,dx$ or $dv = \arctan x\,dx$ unless you already know their antiderivatives (which themselves require IBP). Placing them as $u$ turns them into rational algebraic derivatives ($1/x$ or $1/(1+x^2)$), which combine cleanly with $v = x^3/3$.

> [!question]- 2. When evaluating $\int_0^{\pi/2} \cos^6 x\,dx$ with Wallis's formula, should you use $\alpha = \pi/2$ or $\alpha = 1$?
> > [!success]- Answer
> > Use $\alpha = \frac{\pi}{2}$. Here $m = 0$ (from $\sin^0 x$) and $n = 6$, and $0$ is an **even** integer. Both $m$ and $n$ are even, giving $\frac{5 \cdot 3 \cdot 1}{6 \cdot 4 \cdot 2}\cdot\frac{\pi}{2} = \frac{5\pi}{32}$.

> [!question]- 3. Why does $\int \frac{dx}{\sqrt{x^2 - 9}}$ require splitting cases $x > 3$ and $x < -3$ under $x = 3\sec\theta$, whereas $\int \frac{dx}{\sqrt{x^2 + 9}}$ does not?
> > [!success]- Answer
> > For $x = 3\tan\theta$, $\sqrt{x^2 + 9} = 3\lvert\sec\theta\rvert = 3\sec\theta$ holds for all $\theta \in (-\pi/2, \pi/2)$ because $\sec\theta > 0$ throughout that interval. For $x = 3\sec\theta$, $\sqrt{x^2 - 9} = 3\lvert\tan\theta\rvert$: $\tan\theta \ge 0$ on $[0, \pi/2)$ ($x \ge 3$) and on $[\pi, 3\pi/2)$ ($x \le -3$), whereas on $(\pi/2, \pi]$ it would be negative.

> [!question]- 4. A rational integrand has denominator $x(x^2 + 4)(x - 2)^3$. How many undetermined constants appear in its partial-fraction template, and how many of them can be found by the Heaviside cover-up shortcut?
> > [!success]- Answer
> > Six constants: $\frac{A}{x} + \frac{Bx + C}{x^2 + 4} + \frac{D_1}{x - 2} + \frac{D_2}{(x - 2)^2} + \frac{D_3}{(x - 2)^3}$. Only **two** ($A$ at $x = 0$, and $D_3$ at $x = 2$) come directly from cover-up; $D_1, D_2, B, C$ come from clearing denominators and matching coefficients (or extra test values).

> [!question]- 5. A student evaluates $\int_{-2}^2 \frac{dx}{x^3}$ by observing that $1/x^3$ is an odd function on a symmetric interval and writes $0$. Is the integral convergent with value $0$?
> > [!success]- Answer
> > **No.** The integrand has an infinite discontinuity at $x = 0 \in [-2, 2]$. Splitting gives $\int_0^2 x^{-3}\,dx = \lim_{t\to 0^+}[-\frac{1}{2}x^{-2}]_t^2 = +\infty$, so the improper integral **diverges**. Zero is only the Cauchy Principal Value; the improper integral itself diverges.

> [!question]- 6. If you want to halve the error bound of the Trapezoidal rule versus halving the error bound of Simpson's $1/3$ rule, how must you scale the number of subintervals $n$?
> > [!success]- Answer
> > In $T_n$, $\lvert E_T \rvert \propto n^{-2}$, so doubling $n$ cuts the error bound by $4$ (and increasing $n$ by $\sqrt{2}$ halves it). In $S_n$, $\lvert E_S \rvert \propto n^{-4}$, so doubling $n$ cuts the error bound by **$16$**.

> [!question]- 7. Why does $\Gamma(n + 1) = n\,\Gamma(n)$ hold for every $n > 0$?
> > [!success]- Answer
> > Integrate $\Gamma(n + 1) = \int_0^\infty x^n e^{-x}\,dx$ by parts with $u = x^n$ and $dv = e^{-x}\,dx$: $\big[-x^n e^{-x}\big]_0^\infty + n\int_0^\infty x^{n-1}e^{-x}\,dx = 0 + n\,\Gamma(n)$ because $x^n e^{-x} \to 0$ as $x \to \infty$ and as $x \to 0^+$ for $n > 0$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Definite integrals on $[0, \pi/2]$ or $[0, \pi/(2k)]$ (Wallis's formula)
- **Spot it:** Definite integral of $\sin^m(kx)\cos^n(kx)$ with limits $0$ to $\frac{\pi}{2k}$ (or single power $\sin^m(kx)$ / $\cos^n(kx)$).
- **3-Minute Steps:**
  1. If argument is $kx$, write the factor $\frac{1}{k}$ in front immediately and reset limits to $[0, \pi/2]$.
  2. Write the numerator descending by $2$ from $(m - 1)$ down to $2$ or $1$, times descending by $2$ from $(n - 1)$ down to $2$ or $1$ (use $1$ if an exponent is $0$ or $1$).
  3. Write the denominator descending by $2$ from $(m + n)$ down to $2$ or $1$.
  4. Multiply by $\alpha = \frac{\pi}{2}$ **only if both $m$ and $n$ are even**; otherwise multiply by $1$.
- **Traps & conventions:** Treating $m = 0$ (missing $\sin$ or $\cos$) as odd ($0$ is **even**, so $\int_0^{\pi/2}\cos^8 x\,dx$ still gets $\frac{\pi}{2}$).
- **Sanity check:** Every $\sin^m x\cos^n x$ curve on $[0, \pi/2]$ is strictly $\le 1$ (and $\le 2^{-(m+n)/2}$ near $\pi/4$), so the value without external multipliers must be small ($< \pi/2$, usually $< 0.5$).

### Pattern 2: Calculator check for any indefinite or definite integral
- **Spot it:** Any symbolic MCQ asking to evaluate $\int f(x)\,dx$ or numerical MCQ asking for $\int_a^b f(x)\,dx$.
- **3-Minute Steps:**
  1. For a **definite integral**, use the scientific calculator's $\int_a^b$ key in **radian mode** directly.
  2. For an **indefinite integral** with four MCQ options $F_A(x), \dots, F_D(x)$, pick a clean test point inside the domain (such as $x = 1.2$, avoiding poles and branch endpoints) and compute the central difference $\dfrac{F(1.2001) - F(1.1999)}{0.0002}$ for each option; match against $f(1.2)$.
- **Traps & conventions:** Degree mode destroys every trig/inverse-trig integral; never pick $x = 0$ or $x = 1$ as the test point because $0$ and $1$ often cause accidental ties between wrong options.
- **Sanity check:** For a definite integral over $[a, b]$ where $f(x) > 0$, verify the answer lies between $(b - a)\min f$ and $(b - a)\max f$.

### Pattern 3: Integration by parts (LIATE and tabular shortcut)
- **Spot it:** Product of two unlike families ($x\ln x$, $x^2 e^{3x}$, $e^x\sin x$, $\arctan x$).
- **3-Minute Steps:**
  1. Choose $u$ by LIATE.
  2. If $u$ is a polynomial $P(x)$ and $dv$ integrates easily ($e^{ax}$, $\sin ax$, $\cos ax$), skip writing $\int u\,dv$ and build the two-column $D / I$ table directly.
  3. If $e^{ax}\sin bx$ or $e^{ax}\cos bx$ appears, use the closed-form formula $\frac{e^{ax}}{a^2 + b^2}(a\sin bx - b\cos bx)$ or two-pass cyclic IBP.
- **Traps & conventions:** Dropping the minus sign in $\int v\,du$ on the second pass of cyclic IBP, or forgetting to divide by $a$ during each row of column $I$ in tabular integration.
- **Sanity check:** Differentiate the result mentally (product rule) to confirm the unwanted derivative terms cancel cleanly.

### Pattern 4: Rational functions and trigonometric substitutions
- **Spot it:** $\dfrac{P(x)}{Q(x)}$ with factorable or quadratic denominator, or $\sqrt{a^2 \pm x^2}$, $\sqrt{x^2 - a^2}$.
- **3-Minute Steps:**
  1. **Check degree first:** if $\deg P \ge \deg Q$, do long division before anything else.
  2. Check if the numerator is already a constant multiple of $Q'(x)$ ($\frac{du}{u}$ log shortcut) or if completing the square gives $\arctan$ directly ($\int \frac{4}{8 + 2x^2}\,dx = \arctan(x/2)$).
  3. Use Heaviside cover-up for all distinct linear roots; draw the right triangle before back-substituting $\theta$.
- **Traps & conventions:** Starting partial fractions on an improper fraction (like $\frac{x^3}{x^2 - 1}$) without long division loses the polynomial quotient; forgetting $\frac{1}{a}$ in $\frac{1}{a}\arctan(u/a)$.
- **Sanity check:** Check pole signs or test a point numerically via Pattern 2.

### Pattern 5: Improper integrals and Gamma/Beta shortcuts
- **Spot it:** Limits containing $\infty$, $-\infty$, or a vertical asymptote inside/at an endpoint of $[a, b]$; or $\int_0^\infty x^k e^{-ax}\,dx$.
- **3-Minute Steps:**
  1. Scan $[a, b]$ for denominator zeros **before** integrating; split at any interior pole.
  2. Check $p$-integral thresholds: $p > 1$ converges on $[1, \infty)$; $p < 1$ converges on $(0, 1]$.
  3. For $\int_0^\infty x^n e^{-ax}\,dx$, substitute $u = ax$ immediately to read off $\dfrac{\Gamma(n + 1)}{a^{n + 1}} = \dfrac{n!}{a^{n + 1}}$.
- **Traps & conventions:** Blindly applying FTC across an interior pole (e.g., $\int_{-1}^1 x^{-2}\,dx = -2$, impossible for a positive integrand).
- **Sanity check:** A non-negative integrand cannot converge to a negative number.

### Pattern 6: Numerical quadrature ($T_n$, $M_n$, Simpson's $1/3$ and $3/8$)
- **Spot it:** Tabulated $(x_i, y_i)$ data or "approximate using Trapezoidal / Simpson's rule with $n = \dots$".
- **3-Minute Steps:**
  1. Compute $h = \dfrac{b - a}{n}$ and check parity: $n$ must be even for $1/3$, divisible by $3$ for $3/8$.
  2. Sum interior points with the exact weight pattern ($T_n$: $1, 2, \dots, 2, 1$ times $h/2$; $S_{1/3}$: $1, 4, 2, 4, \dots, 4, 1$ times $h/3$; $S_{3/8}$: $1, 3, 3, 2, 3, \dots, 1$ times $3h/8$).
  3. For error bounds, find $K_2 = \max\lvert f'' \rvert$ or $K_4 = \max\lvert f^{(4)} \rvert$ at endpoints/critical points and plug into $\frac{K_2(b-a)^3}{12n^2}$ or $\frac{K_4(b-a)^5}{180n^4}$.
- **Traps & conventions:** Using $n$ as the number of *points* instead of *subintervals* ($n$ subintervals have $n + 1$ points); confusing the $h/3$ prefactor of $1/3$ rule with the $3h/8$ prefactor of $3/8$ rule.
- **Sanity check:** Sum the weights in the bracket—for $T_n$ they sum to $2n$, for $S_{1/3}$ to $3n$, and for $S_{3/8}$ to $\frac{8}{3}n$ (so multiplying by the prefactor always gives total interval length $b - a$ for $f \equiv 1$).

---

## Appendix A. Formula sheet

**Integration by parts & cyclic forms** *(Capote & Mandawe p. 204)*:
- $\displaystyle\int u\,dv = uv - \int v\,du$, $\quad\displaystyle\int \ln u\,du = u\ln u - u + C$.
- $\displaystyle\int e^{ax}\sin(bx)\,dx = \frac{e^{ax}(a\sin bx - b\cos bx)}{a^2 + b^2} + C$, $\quad\displaystyle\int e^{ax}\cos(bx)\,dx = \frac{e^{ax}(a\cos bx + b\sin bx)}{a^2 + b^2} + C$.

**Reduction formulas**:
- $\displaystyle\int \sin^n x\,dx = -\frac{1}{n}\sin^{n-1}x\cos x + \frac{n - 1}{n}\int \sin^{n-2} x\,dx$.
- $\displaystyle\int \cos^n x\,dx = \frac{1}{n}\cos^{n-1}x\sin x + \frac{n - 1}{n}\int \cos^{n-2} x\,dx$.
- $\displaystyle\int \sec^n x\,dx = \frac{1}{n - 1}\sec^{n-2}x\tan x + \frac{n - 2}{n - 1}\int \sec^{n-2} x\,dx$.

**Trigonometric & Wallis forms** *(Capote & Mandawe pp. 196–199, 207)*:
- $\displaystyle\int \sin^2 u\,du = \frac{u}{2} - \frac{\sin 2u}{4} + C$, $\quad\displaystyle\int \cos^2 u\,du = \frac{u}{2} + \frac{\sin 2u}{4} + C$.
- $\displaystyle\int \tan u\,du = \ln\lvert\sec u\rvert + C$, $\quad\displaystyle\int \cot u\,du = \ln\lvert\sin u\rvert + C$.
- $\displaystyle\int \sec u\,du = \ln\lvert\sec u + \tan u\rvert + C$, $\quad\displaystyle\int \csc u\,du = \ln\lvert\csc u - \cot u\rvert + C$.
- Wallis: $\displaystyle\int_0^{\pi/2} \sin^m u \cos^n u\,du = \frac{\big[(m-1)(m-3)\cdots\big]\big[(n-1)(n-3)\cdots\big]}{(m+n)(m+n-2)\cdots}\cdot \alpha$, with $\alpha = \dfrac{\pi}{2}$ if both $m, n$ even, else $\alpha = 1$.

**Algebraic, trig-sub, inverse-trig/hyperbolic, & Weierstrass** *(Capote & Mandawe pp. 200–204)*:
- $\sqrt{a^2 - u^2} \to u = a\sin\theta$; $\;\sqrt{a^2 + u^2} \to u = a\tan\theta$; $\;\sqrt{u^2 - a^2} \to u = a\sec\theta$.
- $\displaystyle\int \frac{du}{\sqrt{a^2 - u^2}} = \arcsin\frac{u}{a} + C$, $\quad\displaystyle\int \frac{du}{a^2 + u^2} = \frac{1}{a}\arctan\frac{u}{a} + C$, $\quad\displaystyle\int \frac{du}{u\sqrt{u^2 - a^2}} = \frac{1}{a}\operatorname{arcsec}\frac{\lvert u\rvert}{a} + C$.
- $\displaystyle\int \frac{du}{a^2 - u^2} = \frac{1}{2a}\ln\left\lvert\frac{a + u}{a - u}\right\rvert + C$, $\quad\displaystyle\int \frac{du}{\sqrt{u^2 \pm a^2}} = \ln\left\lvert u + \sqrt{u^2 \pm a^2}\right\rvert + C$.
- Weierstrass ($t = \tan(x/2)$): $\sin x = \dfrac{2t}{1+t^2}$, $\cos x = \dfrac{1-t^2}{1+t^2}$, $dx = \dfrac{2\,dt}{1+t^2}$.

**Improper $p$-integrals, Leibniz, Gamma/Beta, & Numerical ($h = \frac{b-a}{n}$)**:
- $\int_1^\infty x^{-p}\,dx$ converges iff $p > 1$; $\int_0^1 x^{-p}\,dx$ converges iff $p < 1$.
- Leibniz: $\dfrac{d}{dx}\displaystyle\int_{a(x)}^{b(x)} f(x, t)\,dt = f(x, b)\,b'(x) - f(x, a)\,a'(x) + \int_{a(x)}^{b(x)} \frac{\partial f}{\partial x}\,dt$.
- $\Gamma(n) = \displaystyle\int_0^\infty x^{n-1}e^{-x}\,dx$, $\;\Gamma(n+1) = n\Gamma(n)$, $\;\Gamma(1/2) = \sqrt{\pi}$, $\;B(m,n) = \dfrac{\Gamma(m)\Gamma(n)}{\Gamma(m+n)}$.
- $T_n = \dfrac{h}{2}(y_0 + 2y_1 + \cdots + 2y_{n-1} + y_n)$, $\;\lvert E_T\rvert \le \dfrac{K_2(b-a)^3}{12n^2}$; $\;\lvert E_M\rvert \le \dfrac{K_2(b-a)^3}{24n^2}$.
- $S_{1/3} = \dfrac{h}{3}(y_0 + 4y_1 + 2y_2 + \cdots + 4y_{n-1} + y_n)$, $\;\lvert E_S\rvert \le \dfrac{K_4(b-a)^5}{180n^4}$ ($n$ even).
- $S_{3/8} = \dfrac{3h}{8}(y_0 + 3y_1 + 3y_2 + 2y_3 + \cdots + 3y_{n-1} + y_n)$, $\;\lvert E_{3/8}\rvert \le \dfrac{K_4(b-a)^5}{80n^4}$ ($3 \mid n$).

---

## Appendix B. Board traps

1. **Applying Wallis's formula when $m = 0$ without $\pi/2$.** Zero is even, so $\int_0^{\pi/2}\cos^8 x\,dx$ ($m = 0, n = 8$) takes $\alpha = \pi/2$, not $\alpha = 1$.
2. **Forgetting the chain factor $1/k$ in Wallis limits $[0, \pi/(2k)]$.** In $\int_0^{\pi/6}\cos^8(3A)\,dA$, substituting $u = 3A$ multiplies the Wallis result by $1/3$.
3. **Splitting $\int u\,dv$ backward in IBP.** Setting $u = e^x, dv = x^2 dx$ raises the polynomial power instead of lowering it; follow LIATE.
4. **Omitting absolute values inside $\ln$ before definite substitution.** In $\int \tan u\,du = \ln\lvert\sec u\rvert + C$ and partial-fraction logs, omitting $\lvert\cdot\rvert$ causes domain errors on negative intervals.
5. **Decomposing an improper rational fraction without long division.** If $\deg P \ge \deg Q$, polynomial long division must precede partial fractions; otherwise the constant and polynomial quotient terms vanish.
6. **Using Heaviside cover-up on intermediate repeated linear terms.** In $\frac{P(x)}{(x-1)^3}$, plugging in $x = 1$ gives only the highest-power coefficient over $(x-1)^3$, never the $(x-1)^{-1}$ or $(x-1)^{-2}$ coefficients.
7. **Forgetting the $1/a$ factor in $\int \frac{du}{a^2 + u^2} = \frac{1}{a}\arctan\frac{u}{a} + C$.** Also factor out any coefficient on $x^2$ (e.g., $\frac{4}{8 + 2x^2} = \frac{2}{4 + x^2}$, so $a = 2$ and $\frac{2}{2}\arctan(x/2)$).
8. **Ignoring interior discontinuities in definite integrals.** Integrating $1/x^2$ from $-1$ to $1$ directly gives $-2$, which misses the divergence at $x = 0$.
9. **Reversing the $p$-integral threshold between $0$ and $\infty$.** $\int_1^\infty x^{-p}\,dx$ converges for $p > 1$, whereas $\int_0^1 x^{-p}\,dx$ converges for $p < 1$; at $p = 1$, **both** diverge.
10. **Confusing Cauchy Principal Value with convergence.** $\operatorname{PV}\int_{-\infty}^\infty x\,dx = 0$ exists by symmetry, yet $\int_{-\infty}^\infty x\,dx$ diverges.
11. **Confusing $n$ subintervals with $n$ data points in Simpson's rules.** $n = 6$ subintervals requires $7$ points ($y_0, \dots, y_6$), and Simpson's $1/3$ requires $n$ even (odd number of points).
12. **Mixing up Simpson's $1/3$ ($h/3$) and $3/8$ ($3h/8$) coefficients.** Check that for $f(x) = 1$, the weighted sum times the prefactor equals $b - a$.
13. **Evaluating $\sqrt{1 - \cos x}$ without checking the sign of $\sin(x/2)$.** $\sqrt{1 - \cos x} = \sqrt{2}\lvert\sin(x/2)\rvert$; on $[0, 2\pi]$ it equals $\sqrt{2}\sin(x/2)$, whereas on $[-2\pi, 0]$ it flips sign to $-\sqrt{2}\sin(x/2)$.
14. **Source misprints in printed reviewers.** Capote & Mandawe p. 201 prints $\arcsin$ inside the $\operatorname{arcsec}$ integral formula and p. 206 drops $D, E$ in Case 4; DAY 12 Lecture #4 and #6 alter coefficients/operators relative to Take-Home #20 and #95.

---

## Appendix C. Source index

| Source | Location | Used in |
|---|---|---|
| Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 8 | book pp. 195–196 (PDF p. 109: Sections I–V.9) | Section 2.1; Appendix A |
| Capote & Mandawe, Ch. 8 | book pp. 197–200 (PDF pp. 110–111: Sections V.10–14, VI, VII, VIII.1) | Section 2.1, Section 3.1; Appendix A |
| Capote & Mandawe, Ch. 8 | book pp. 201–203 (PDF pp. 112–113: Sections VIII.2–9, IX) | Section 1.1, Section 3.1; Appendix A, Appendix B |
| Capote & Mandawe, Ch. 8 | book pp. 204–207 (PDF pp. 113–115: Sections X–XIV) | Sections 1.1, 2.2, 3.1, 4.1, 4.2; Figure 2, Figure 3, Figure 4; Appendices A, B |
| Capote & Mandawe, Ch. 8 | book p. 208 (PDF p. 115: Section XV Plane Areas) | not used here (belongs to Calculus 2 Pack 3) |

| Source | Problems | Used in |
|---|---|---|
| DAY 12 Integral Calculus 1, Lecture Problems | #4, #5, #6, #7 | Examples 4e, 5d, 6a, 7a; Appendix B |
| DAY 12 Integral Calculus 1, Lecture Problems | #1–3, #8–21, sample double & parametric problems | not used here (#1–3 in Pack 1; #10–21 in Pack 3; parametric in Pack 4; double in Pack 6) |
| DAY 12 Integral Calculus 1, Take-Home Problems | #6, #11–12, #20, #22, #25, #36, #41–42, #45, #49, #61, #65, #71, #74, #76, #78, #87–88, #90, #95 | Examples 1a, 1b, 3, 4, 5d, 6a, 6c, 7b; Figure 2; Appendix B |
| DAY 12 Integral Calculus 1, Take-Home Problems | remaining problems | not used here (Pack 1 basic integration; Pack 3 areas/centroids/arc lengths; Pack 6 double integration) |
| AERC Day 18 Mathematics Handout | p. 2 (Integral formulas #1–18), p. 3 (Integral Problems #1, #3) | Sections 1.1, 1.3, 2.1; Examples 2a, 5d; Figure 1; Appendix A |
| AERC Day 18 Mathematics Handout | pp. 1–2 top (Maxima & Minima, Time Rates), p. 3 #2, pp. 3–4 (Plane Areas) | not used here (Calculus 1 Pack 4; Calculus 2 Pack 1 and Pack 3) |

[^mc-arcsec-typo]: Capote & Mandawe (p. 201, Section VIII.8) misprints $\int \operatorname{arcsec}\frac{u}{a}\,du = u\arcsin\frac{u}{a} \pm a\ln(u + \sqrt{u^2 - a^2})$ with $\arcsin$ instead of $\operatorname{arcsec}$ (and omits $+ C$ and absolute-value bars). For $u > a > 0$ on the principal branch $[0, \pi/2)$, the correct antiderivative is $u\operatorname{arcsec}(u/a) - a\ln\lvert u + \sqrt{u^2 - a^2}\rvert + C$ (and $+a\ln\lvert\dots\rvert$ for $u < -a$). *(Capote & Mandawe p. 201)*
[^th88-misprint]: DAY 12 Take-Home #88 states "integral of $z\sin z$ with respect to $z$, then $r$ with respect to $r$ from $r = 0$ to $r = 1$ and from $z = 0$ to $z = \pi/2$," which evaluates to $\int_0^1 1\,dr = 1$, yet its printed choices are $1/2, 4/5, 1/4, 2/3$. Integrating $r\,z\sin z$ over the same rectangle gives $\int_0^1 r\,dr \int_0^{\pi/2} z\sin z\,dz = \frac{1}{2}(1) = \frac{1}{2}$, which matches option A. *(DAY 12 Take-Home #88)*
[^abs-log]: Capote & Mandawe (p. 196, Section V.3–6) and AERC Day 18 (p. 2, #15–18) omit the absolute-value bars inside $\ln(\sec u + \tan u)$ and related trigonometric logarithms; similarly Capote & Mandawe (pp. 202–203, Section IX.3, 6, 7) omits bars in $\ln\frac{u-a}{u+a}$. *(Capote & Mandawe pp. 196, 202–203; AERC Day 18 p. 2)*
[^th25-var]: DAY 12 Take-Home #25 states the integral in $\theta$ ($\int \sin^3\theta \cos^4\theta\,d\theta$) while printing all four multiple-choice options in $x$ instead of $\theta$; the correct coefficient pattern is $\frac{1}{7}\cos^7\theta - \frac{1}{5}\cos^5\theta + C$ (matching choice C's coefficients). *(DAY 12 Take-Home #25)*
[^lec6-typo]: DAY 12 Lecture #6 prints $\int_2^{\pi/2}(5\cos^6 x + \sin^2 x)\,dx$ (lower limit $2$, plus sign instead of product), which evaluates to $-0.4055$ and matches none of its printed options ($0.3067$, $3/43$, $1/35$, $0.61354$). The matching Take-Home #95 corrects both the lower limit and the integrand to $\int_0^{\pi/2} 5\cos^6 x \sin^2 x\,dx = \frac{25\pi}{256} \approx 0.306796$. *(DAY 12 Lecture #6, Take-Home #95)*
[^lec4-typo]: DAY 12 Lecture #4 prints $\int \frac{4}{8 + x^2}\,dx$, which evaluates to $\frac{\sqrt{2}}{2}\arctan\frac{\sqrt{2}\,x}{4} + C$, while printing option C as $\arctan(x/2) + C$. Both AERC Day 18 (p. 3, #1) and DAY 12 Take-Home #20 print the intended integrand $\int \frac{4}{8 + 2x^2}\,dx = \arctan(x/2) + C$. *(DAY 12 Lecture #4, Take-Home #20; AERC Day 18 p. 3)*
[^th49-def]: DAY 12 Take-Home #49 prints definite limits $\int_0^1 \frac{e^x - 1}{e^x + 1}\,dx$ while listing algebraic antiderivative expressions ($x - 2x + 2\ln(e^x + 1)$ in option D) rather than the evaluated number $2\ln\left(\frac{e + 1}{2}\right) - 1 \approx 0.2402$. *(DAY 12 Take-Home #49)*
[^mc-case4-typo]: Capote & Mandawe (p. 206, Section XII.4) sets up five constants $A, B, C, D, E$ for $\frac{ax^2 + bx + c}{x(x^2 + 6x + 18)^2}$, then prints "then, solve for A,B, & C," omitting $D$ and $E$. *(Capote & Mandawe p. 206)*
