---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Differential Equations
semester: 2nd Year - 1st Semester
topic: "Numerical methods & series solutions for ODEs"
subtopic:
  - "Euler, RK4 & power series / Frobenius methods"
concepts:
  - analytic functions and power series index shifting
  - ordinary points and singular points of linear ODEs
  - radius of convergence lower bound from complex singularities
  - power series method and recurrence relations near ordinary points
  - even and odd solution symmetry theorem
  - regular versus irregular singular points
  - method of Frobenius and indicial equation
  - three Frobenius root cases and logarithmic second solutions
  - Gamma function and generalized factorials
  - Bessel's equation, Bessel functions of the first and second kind, and modified Bessel functions
  - Legendre's equation, Legendre polynomials, and Rodrigues' formula
  - Chebyshev, Hermite, and Laguerre equations and polynomials
  - Sturm-Liouville boundary value problems, self-adjoint form, eigenvalues, and weighted orthogonality
sources:
  - "Kohler & Johnson, Elementary Differential Equations with Boundary Value Problems (2nd ed.), Sec. 8.1-8.2 (book pp. 515-535, PDF pp. 532-552), Sec. 8.4-8.5 (book pp. 542-560, PDF pp. 559-577), Ch. 8 Projects 1-2 (book pp. 561-564, PDF pp. 578-581)"
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 10 (book pp. 262-263, PDF pp. 142-143: Gamma Function)"
status: unread
board-subject: MESL
tags:
  - differential-equations
  - series-solutions
  - frobenius-method
  - bessel-functions
  - legendre-polynomials
  - special-functions
  - sturm-liouville
  - orthogonal-polynomials
  - reading-pack
needs:
  - "[[Sequences and Infinite Series]]"
  - "[[Higher-Order Linear ODEs]]"
---

# Series Solutions and Special Functions

> [!abstract] Overview
> - **Section 1 (Power series foundations, ordinary points, and singular points):** why variable-coefficient ODEs require infinite series, index shifting and the identity principle, classifying ordinary versus singular points, and computing the guaranteed lower bound on the radius of convergence from complex-plane singularities (Worked Example 1).
> - **Section 2 (Power series solutions near an ordinary point):** the four-step recurrence method, Airy's equation $y'' - xy = 0$, expanding about a nonzero ordinary point $x_0 \ne 0$, and the even/odd symmetry theorem (Worked Examples 2 and 3).
> - **Section 3 (Regular singular points and the method of Frobenius):** separating regular from irregular singular points, bridging from the Cauchy-Euler equation in [[Higher-Order Linear ODEs]] to the Frobenius trial $y = \sum_{n=0}^\infty a_n x^{r+n}$, solving the indicial equation $F(r) = 0$, and handling all three indicial-root cases including logarithmic second solutions (Worked Examples 4 and 5).
> - **Section 4 (Bessel's equation, Bessel functions, and the Gamma function):** the Gamma function $\Gamma(z)$ as a generalized factorial, deriving $J_\nu(x)$ and $Y_\nu(x)$ from Bessel's equation, half-integer elementary forms, recurrence and derivative identities, and modified Bessel functions $I_\nu(x), K_\nu(x)$ for radial heat transfer in annular fins (Worked Examples 6 and 7).
> - **Section 5 (Legendre, Chebyshev, Hermite, and Laguerre equations):** polynomial truncation of Legendre's equation to $P_n(x)$, Rodrigues' formula, generating function, orthogonality on $[-1, 1]$, and introductory properties of Chebyshev ($T_n$), Hermite ($H_n$), and Laguerre ($L_n$) polynomials (Worked Examples 8 and 9).
> - **Section 6 (Sturm-Liouville boundary value problems and orthogonality):** converting second-order linear ODEs into self-adjoint form via an integrating factor, regular versus singular Sturm-Liouville problems, real discrete eigenvalues, weighted orthogonality $\int_a^b y_m y_n w(x)\,dx = 0$, and unifying classical special functions as Sturm-Liouville eigenfunctions (Worked Example 10).
> - **Practice and reference tools:** 7 folded self-checks (Section 7), the Board-Exam Solving Guide (Under 3 Minutes), Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index). Constant-coefficient and Cauchy-Euler ODEs live in [[Higher-Order Linear ODEs]], convergence tests and Taylor expansions in [[Sequences and Infinite Series]], and PDE separation of variables in [[Fourier analysis, PDEs & numerical methods]].

**Sources.** Werner E. Kohler and Lee W. Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed., Addison-Wesley), Sections 8.1 and 8.2 (book pp. 515-535), Sections 8.4 and 8.5 (book pp. 542-560), and Chapter 8 Projects 1 and 2 (book pp. 561-564), cited by section and book page as *(Kohler & Johnson Sec. 8.2, p. 529)*; and Roger S. Capote and Joel A. Mandawe, *Engineering Mathematics & Sciences*, Chapter 10 (book pp. 262-263: Gamma Function), cited as *(Capote & Mandawe p. 262)*. Standard collegiate differential equations and boundary-value-problem theory supplies modified Bessel functions, Legendre Rodrigues/generating relations, Hermite polynomial properties, and Sturm-Liouville orthogonality theory. Throughout this pack, $x$ denotes the independent variable for consistency with [[Higher-Order Linear ODEs]] (Kohler and Johnson use $t$ for the same equations).

**How to read this pack.** Sections 1 through 3 build the general machinery for solving variable-coefficient second-order linear ODEs around ordinary and regular singular points. Sections 4 and 5 apply that machinery to the classical special functions of engineering physics (Bessel, Legendre, Chebyshev, Hermite, and Laguerre). Section 6 unifies all of those equations under Sturm-Liouville boundary value theory, which directly prepares you for Fourier-Bessel and Legendre expansions in heat transfer, vibrations, and partial differential equations.

**Assumed background.** Power series, ratio test, radius of convergence, termwise differentiation, and Taylor/Maclaurin series ([[Sequences and Infinite Series]]); linear independence, Wronskian, reduction of order, and Cauchy-Euler equations ([[Higher-Order Linear ODEs]]); two-point eigenvalue boundary value problems from column buckling ([[Applications of Higher-Order ODEs]]).

---

## 1. Power series foundations, ordinary points, and singular points

### 1.1 Why variable-coefficient ODEs require series solutions

In [[Higher-Order Linear ODEs]], every constant-coefficient linear equation and every Cauchy-Euler equation yielded a closed-form solution built from elementary functions ($e^{rx}$, $x^r$, $\cos\omega x$, $\sin\omega x$, and $\ln|x|$). Most linear ODEs with variable coefficients do not possess elementary closed-form solutions. Consider two equations that appear immediately when you solve heat conduction, wave propagation, or optical diffraction in non-Cartesian geometry:

$$y'' - x y = 0 \quad (\text{Airy's equation}), \qquad x^2 y'' + x y' + (x^2 - \nu^2)y = 0 \quad (\text{Bessel's equation})$$

Neither equation can be reduced to constant coefficients by a simple substitution. Yet from [[Sequences and Infinite Series]], an analytic function is completely specified by its convergent power series $\sum_{n=0}^\infty a_n (x - x_0)^n$, and a power series can be differentiated term by term inside its open interval of convergence. Substituting a power series directly into a variable-coefficient ODE converts the differential equation into an algebraic **recurrence relation** for the coefficients $a_n$ *(Kohler & Johnson Sec. 8.1, pp. 515, 522)*.

> [!tip] Quick fact
> Elementary functions such as $e^x$, $\sin x$, and $\cos x$ are themselves defined by convergent power series. Solving an ODE by power series produces the same kind of exact functional representation when no named elementary combination exists.

### 1.2 Index shifting, the identity principle, and analytic functions

Every series-solution calculation relies on three mechanical operations from [[Sequences and Infinite Series]] *(Kohler & Johnson Sec. 8.1, pp. 518-522)*:

1. **Termwise differentiation.** If $y(x) = \sum_{n=0}^\infty a_n (x - x_0)^n$ converges on $|x - x_0| < R$ with $R > 0$, then its first and second derivatives converge on the same open interval:

$$y'(x) = \sum_{n=1}^\infty n a_n (x - x_0)^{n-1}, \qquad y''(x) = \sum_{n=2}^\infty n(n - 1) a_n (x - x_0)^{n-2}$$

2. **Index shifting.** Because the summation index $n$ is a dummy variable, replacing $n$ by $n + k$ shifts the lower limit down by $k$ while leaving every term of the sum unchanged. For example, setting $m = n - 2$ (so $n = m + 2$) rewrites $y''(x)$ so that the exponent on $(x - x_0)$ is simply $m$:

$$\sum_{n=2}^\infty n(n - 1) a_n (x - x_0)^{n-2} = \sum_{m=0}^\infty (m + 2)(m + 1) a_{m+2} (x - x_0)^m$$

3. **Identity principle (uniqueness of power series).** If $\sum_{n=0}^\infty c_n (x - x_0)^n = 0$ for all $x$ in an open interval $|x - x_0| < R$, then every coefficient must vanish individually: $c_n = 0$ for all $n = 0, 1, 2, \dots$ *(Kohler & Johnson Sec. 8.1, p. 522)*. Setting each $c_n = 0$ produces the recurrence relation.

> [!info] Analytic Function
> A function $f(x)$ is **analytic at $x_0$** if it equals the sum of its Taylor series $\sum_{n=0}^\infty \frac{f^{(n)}(x_0)}{n!}(x - x_0)^n$ on some open interval $|x - x_0| < R$ with strictly positive radius of convergence $R > 0$.
>
> Sums, differences, and products of functions analytic at $x_0$ are analytic at $x_0$. A quotient $f(x)/g(x)$ of analytic functions is analytic at $x_0$ provided $g(x_0) \ne 0$. Polynomials are analytic everywhere; rational functions (in lowest terms) are analytic everywhere except at the real or complex zeros of their denominator.
>
> *(Kohler & Johnson Sec. 8.2, p. 527)*

### 1.3 Ordinary points, singular points, and the radius of convergence bound

Write any homogeneous second-order linear ODE in **standard monic form** by dividing through by the leading coefficient $a_2(x)$:

$$y'' + p(x) y' + q(x) y = 0$$

> [!info] Ordinary Point and Singular Point
> For the monic linear ODE $y'' + p(x)y' + q(x)y = 0$:
> - A point $x_0$ is an **ordinary point** if **both** $p(x)$ and $q(x)$ are analytic at $x_0$.
> - A point $x_0$ is a **singular point** if at least one of $p(x)$ or $q(x)$ fails to be analytic at $x_0$.
>
> *(Kohler & Johnson Sec. 8.2, p. 527)*

Always divide by $a_2(x)$ before testing a point. If $a_2(x_0) = 0$ and the factor $(x - x_0)$ does not cancel cleanly out of both $a_1(x)/a_2(x)$ and $a_0(x)/a_2(x)$, then $x_0$ is a singular point. A fractional power such as $x^{5/3}$ also fails to be analytic at $x_0 = 0$ because its second derivative is undefined at $x = 0$, even though the function itself is continuous there *(Kohler & Johnson Sec. 8.2, p. 528)*.

When $x_0$ is an ordinary point, you do not need to solve the ODE first to know how far its power series is guaranteed to converge.

> [!info] Existence and Convergence Near an Ordinary Point (Theorem 8.1)
> Let $x_0$ be an ordinary point of $y'' + p(x)y' + q(x)y = 0$, and let $R_p$ and $R_q$ be the radii of convergence of the Taylor series of $p(x)$ and $q(x)$ centered at $x_0$. Then the general solution can be written as a convergent power series
> $$y(x) = \sum_{n=0}^\infty a_n (x - x_0)^n = a_0 y_1(x) + a_1 y_2(x)$$
> where $a_0 = y(x_0)$ and $a_1 = y'(x_0)$ are arbitrary constants, and both linearly independent solutions $y_1(x)$ and $y_2(x)$ converge on at least the open interval $|x - x_0| < R$, where
> $$R = \min(R_p, R_q)$$
>
> *(Kohler & Johnson Sec. 8.2, Theorem 8.1 and Corollary, pp. 528-529)*

For rational coefficient functions $p(x)$ and $q(x)$ (reduced to lowest terms), $R_p$ is the Euclidean distance in the complex plane from $x_0$ to the nearest zero of the denominator of $p(x)$, and $R_q$ is the distance from $x_0$ to the nearest zero of the denominator of $q(x)$. **Complex singularities restrict real power series.** Even when a denominator like $x^2 - 4x + 5$ never vanishes on the real line, its complex roots $2 \pm i$ sit at distance $1$ from $x_0 = 2$ and limit the guaranteed convergence interval to $|x - 2| < 1$.

> [!tip] Quick fact
> Theorem 8.1 gives a **lower bound** on the radius of convergence, not necessarily the exact radius. The actual series solution can converge on a larger interval, for example when a series terminates into a polynomial (infinite radius of convergence) despite the ODE having finite singular points.

![[sf-01-ordinary-singular-convergence.webp|560]]
*Complex-plane singularity geometry for Worked Example 1 (left) and the point-classification decision workflow (right). Adapted from Kohler & Johnson Sec. 8.2, Fig. 8.1, p. 530.*

> [!example] Worked Example 1. Classifying points and finding the guaranteed radius of convergence *(Kohler & Johnson Sec. 8.2, Examples 1 and 2, pp. 528-530)*
> **Part (a).** Classify all ordinary and singular points of $(1 - x^2)y'' + (\tan x)y' + x^{5/3} y = 0$ on the open interval $-2 < x < 2$.
> **Part (b).** Find a guaranteed lower bound $R$ for the radius of convergence of the power series solution centered at $x_0 = 2$ for
> $$y'' + \frac{x + 1}{x^3 + x} y' + \frac{1}{x^2 - 4x + 5} y = 0$$
>
> **Basis.** Convert to monic form $y'' + p(x)y' + q(x)y = 0$ and test analyticity of $p(x)$ and $q(x)$ in the complex plane.
>
> **Step 1. Normalize Part (a) to monic form.**
> Divide by $1 - x^2$:
> $$p(x) = \frac{\tan x}{1 - x^2}, \qquad q(x) = \frac{x^{5/3}}{1 - x^2}$$
>
> **Step 2. Identify every point in $(-2, 2)$ where $p(x)$ or $q(x)$ fails to be analytic.**
> - Denominator zeros: $1 - x^2 = 0 \implies x = \pm 1$ (both inside $(-2, 2)$).
> - Vertical asymptotes of $\tan x$: $\cos x = 0 \implies x = \pm \frac{\pi}{2} \approx \pm 1.571$ (both inside $(-2, 2)$).
> - Non-analytic numerator in $q(x)$: $x^{5/3}$ has second derivative $\frac{10}{9} x^{-1/3}$, which does not exist at $x = 0$.
> Thus, the five singular points in $(-2, 2)$ are $x = 0, \pm 1, \pm \frac{\pi}{2}$; all other points in $(-2, 2)$ are ordinary points.
>
> **Step 3. Locate the singularities of $p(x)$ and $q(x)$ in Part (b).**
> The ODE is already in monic form with $p(x) = \frac{x + 1}{x(x^2 + 1)}$ and $q(x) = \frac{1}{x^2 - 4x + 5}$.
> - Poles of $p(x)$: $x(x^2 + 1) = 0 \implies x = 0, \, i, \, -i$.
> - Poles of $q(x)$: $x^2 - 4x + 5 = (x - 2)^2 + 1 = 0 \implies x = 2 + i, \, 2 - i$.
> Neither denominator vanishes at $x_0 = 2$, so $x_0 = 2$ is an ordinary point.
>
> **Step 4. Compute complex-plane distances from $x_0 = 2$ to each pole.**
> For $p(x)$:
> $$|2 - 0| = 2, \qquad |2 - (\pm i)| = \sqrt{2^2 + 1^2} = \sqrt{5} \approx 2.236$$
> Therefore $R_p = \min(2, \sqrt{5}) = 2$.
> For $q(x)$:
> $$|2 - (2 \pm i)| = |\mp i| = 1$$
> Therefore $R_q = 1$.
>
> **Step 5. Apply Theorem 8.1.**
> $$R = \min(R_p, R_q) = \min(2, 1) = 1$$
>
> > [!success] Answer
> > **(a)** Singular points in $(-2, 2)$: $x = 0, \, \pm 1, \, \pm \frac{\pi}{2}$; all other points in $(-2, 2)$ are ordinary points.
> > **(b)** The series solution about $x_0 = 2$ is guaranteed to converge for $|x - 2| < 1$ (guaranteed lower bound $R = 1$).

---

## 2. Power series solutions near an ordinary point

### 2.1 The four-step power series algorithm

Once you verify that $x_0$ is an ordinary point, construct the series solution $y(x) = \sum_{n=0}^\infty a_n (x - x_0)^n$ in four steps *(Kohler & Johnson Sec. 8.1-8.2, pp. 522-532)*:

1. **Substitute $y$, $y'$, and $y''$.** Multiply any polynomial coefficients into each summation so every term has the form $c \cdot (x - x_0)^{\text{power}}$. If $x_0 \ne 0$, shift variables via $u = x - x_0$ first so all polynomials are written in powers of $u$.
2. **Align powers of $(x - x_0)$ to a single dummy index $k$.** Shift each summation's index so every sum multiplies $(x - x_0)^k$.
3. **Align starting indices and combine.** Peel off any low-order terms ($k = 0, 1, \dots$) that appear in some sums but not others, then merge all remaining sums into a single series starting at the highest lower limit.
4. **Apply the identity principle.** Set the peeled-off coefficients and the general $k$-th coefficient to zero to obtain the **recurrence relation**. Express every $a_n$ ($n \ge 2$) in terms of the two free constants $a_0$ and $a_1$, then collect terms to display $y(x) = a_0 y_1(x) + a_1 y_2(x)$.

> [!tip] Quick fact
> At an ordinary point, the two arbitrary constants of a second-order ODE are always $a_0 = y(x_0)$ and $a_1 = y'(x_0)$. Setting $(a_0, a_1) = (1, 0)$ yields $y_1(x)$ and setting $(a_0, a_1) = (0, 1)$ yields $y_2(x)$, which automatically have Wronskian $W(y_1, y_2)(x_0) = 1 \ne 0$.

### 2.2 Airy's equation and turning-point physics

Airy's differential equation, $y'' - x y = 0$, arises in optics (diffraction near a caustic such as a rainbow edge), fluid mechanics, and quantum mechanics (a particle in a linear potential barrier). Its behavior flips at $x = 0$: for $x < 0$, the equation behaves locally like $y'' + |x|y = 0$ and its solutions oscillate; for $x > 0$, it behaves locally like $y'' - |x|y = 0$ and its solutions grow or decay monotonically. Because $p(x) = 0$ and $q(x) = -x$ are polynomials, every finite point is an ordinary point, and the Maclaurin series solutions converge for all $-\infty < x < \infty$ ($R = \infty$).

![[sf-02-airy-series-convergence.webp|560]]
*Exact Airy basis solutions $y_1(x)$ and $y_2(x)$ of $y'' - x y = 0$ compared with truncated Maclaurin series of 3, 6, and 12 nonzero terms, illustrating the transition from oscillatory ($x < 0$) to exponential ($x > 0$) behavior.*

> [!example] Worked Example 2. Power series solution of Airy's equation *(Standard Airy model; Kohler & Johnson Sec. 8.1 Ex. 38 variant, p. 527)*
> Find the general power series solution of Airy's equation $y'' - x y = 0$ about $x_0 = 0$ (display at least four nonzero terms in each basis solution $y_1$ and $y_2$). Then evaluate $y(0.5)$ for the initial value problem $y(0) = 1$, $y'(0) = 2$.
>
> **Basis.** $p(x) = 0$ and $q(x) = -x$ are polynomials, so $x_0 = 0$ is an ordinary point with guaranteed radius $R = \infty$.
>
> **Step 1. Substitute $y = \sum_{n=0}^\infty a_n x^n$ and $y'' = \sum_{n=2}^\infty n(n - 1) a_n x^{n-2}$.**
> $$\sum_{n=2}^\infty n(n - 1) a_n x^{n-2} - x \sum_{n=0}^\infty a_n x^n = 0$$
> $$\sum_{n=2}^\infty n(n - 1) a_n x^{n-2} - \sum_{n=0}^\infty a_n x^{n+1} = 0$$
>
> **Step 2. Shift indices so both sums carry $x^k$.**
> In the first sum, set $k = n - 2$ ($n = k + 2$, starting at $k = 0$). In the second sum, set $k = n + 1$ ($n = k - 1$, starting at $k = 1$):
> $$\sum_{k=0}^\infty (k + 2)(k + 1) a_{k+2} x^k - \sum_{k=1}^\infty a_{k-1} x^k = 0$$
>
> **Step 3. Peel off $k = 0$ and combine sums for $k \ge 1$.**
> $$2 a_2 + \sum_{k=1}^\infty \left[ (k + 2)(k + 1) a_{k+2} - a_{k-1} \right] x^k = 0$$
>
> **Step 4. Extract the recurrence relation.**
> By the identity principle, $2 a_2 = 0 \implies a_2 = 0$, and for $k = 1, 2, 3, \dots$:
> $$a_{k+2} = \frac{a_{k-1}}{(k + 2)(k + 1)}$$
> Because the index jumps by $3$, the coefficients split into three independent chains ($3m$, $3m + 1$, and $3m + 2$). Since $a_2 = 0$, the entire $3m + 2$ chain vanishes: $a_2 = a_5 = a_8 = \dots = 0$.
>
> **Step 5. Compute the $a_0$ chain ($k = 1, 4, 7$) and $a_1$ chain ($k = 2, 5, 8$).**
> - From $a_0$:
> $$a_3 = \frac{a_0}{3 \cdot 2} = \frac{a_0}{6}, \qquad a_6 = \frac{a_3}{6 \cdot 5} = \frac{a_0}{180}, \qquad a_9 = \frac{a_6}{9 \cdot 8} = \frac{a_0}{12{,}960}$$
> - From $a_1$:
> $$a_4 = \frac{a_1}{4 \cdot 3} = \frac{a_1}{12}, \qquad a_7 = \frac{a_4}{7 \cdot 6} = \frac{a_1}{504}, \qquad a_{10} = \frac{a_7}{10 \cdot 9} = \frac{a_1}{45{,}360}$$
>
> **Step 6. Evaluate the IVP $y(0) = 1$, $y'(0) = 2$ at $x = 0.5$.**
> Here $a_0 = y(0) = 1$ and $a_1 = y'(0) = 2$:
> $$y_1(0.5) \approx 1 + \frac{(0.5)^3}{6} + \frac{(0.5)^6}{180} + \frac{(0.5)^9}{12{,}960} = 1 + 0.02083333 + 0.00008681 + 0.00000015 = 1.02092029$$
> $$y_2(0.5) \approx 0.5 + \frac{(0.5)^4}{12} + \frac{(0.5)^7}{504} + \frac{(0.5)^{10}}{45{,}360} = 0.5 + 0.00520833 + 0.00001550 + 0.00000002 = 0.50522385$$
> $$y(0.5) = 1 \cdot y_1(0.5) + 2 \cdot y_2(0.5) = 1.02092029 + 2(0.50522385) = 2.03136800$$
> (This agrees with the exact Airy function evaluation to 9 decimal places.)
>
> > [!success] Answer
> > General solution (convergent for all $x \in \mathbb{R}$):
> > $$y(x) = a_0 \left(1 + \frac{x^3}{6} + \frac{x^6}{180} + \frac{x^9}{12{,}960} + \cdots\right) + a_1 \left(x + \frac{x^4}{12} + \frac{x^7}{504} + \frac{x^{10}}{45{,}360} + \cdots\right)$$
> > For $y(0) = 1$ and $y'(0) = 2$, $y(0.5) = 2.03136800$.

### 2.3 Even/odd symmetry and shifting to a nonzero center $x_0 \ne 0$

When initial conditions are prescribed at $x_0 \ne 0$ (or when $x = 0$ is a singular point and you expand about a nearby ordinary point $x_0$), never expand in raw powers of $x$ and try to match conditions at $x_0$. Instead, define the shifted variable $u = x - x_0$ so that $x = u + x_0$ and $\frac{d}{dx} = \frac{d}{du}$. The ODE transforms into a series problem centered at $u = 0$, where $a_0 = y(x_0)$ and $a_1 = y'(x_0)$ directly.

Furthermore, coefficient parity predicts solution parity before you compute a single coefficient:

> [!info] Even and Odd Solution Symmetry (Theorem 8.2)
> Consider $y'' + p(x)y' + q(x)y = 0$ with $p(x)$ and $q(x)$ analytic at $x = 0$ (common radius $R > 0$). If $p(x)$ is an **odd** function ($p(-x) = -p(x)$) and $q(x)$ is an **even** function ($q(-x) = q(x)$), then the ODE has a fundamental set consisting of one **even** solution $y_1(x)$ (even powers only) and one **odd** solution $y_2(x)$ (odd powers only), both analytic on $|x| < R$.
>
> *(Kohler & Johnson Sec. 8.2, Theorem 8.2, p. 530)*

Notice why this holds for Airy's equation vs. Legendre's equation: in Airy's equation $y'' - xy = 0$, $q(x) = -x$ is odd rather than even, so neither $y_1$ nor $y_2$ is purely even or odd (powers jump by 3). In Legendre's equation $(1 - x^2)y'' - 2xy' + n(n+1)y = 0$, $p(x) = \frac{-2x}{1-x^2}$ is odd and $q(x) = \frac{n(n+1)}{1-x^2}$ is even; Theorem 8.2 therefore guarantees purely even and purely odd basis solutions.

> [!example] Worked Example 3. Power series about a nonzero ordinary point $x_0 = 1$ *(Kohler & Johnson Sec. 8.2, Exercise 22, p. 534)*
> Find the recurrence relation and the first four nonzero terms of each linearly independent power series solution of $y'' + (x - 1)y' + y = 0$ centered at $x_0 = 1$. Identify the closed-form function represented by $y_1(x)$.
>
> **Basis.** $p(x) = x - 1$ and $q(x) = 1$ are polynomials, so $x_0 = 1$ is an ordinary point with $R = \infty$.
>
> **Step 1. Shift to $u = x - 1$.**
> Since $\frac{dy}{dx} = \frac{dy}{du}$ and $\frac{d^2 y}{dx^2} = \frac{d^2 y}{du^2}$, the ODE becomes:
> $$y''(u) + u y'(u) + y(u) = 0$$
> Notice that in $u$, $p(u) = u$ is odd and $q(u) = 1$ is even, so Theorem 8.2 guarantees one even series and one odd series in $u = x - 1$.
>
> **Step 2. Substitute $y(u) = \sum_{n=0}^\infty a_n u^n$ and align powers.**
> $$\sum_{n=2}^\infty n(n - 1) a_n u^{n-2} + \sum_{n=1}^\infty n a_n u^n + \sum_{n=0}^\infty a_n u^n = 0$$
> Shift the first sum via $k = n - 2$ ($n = k + 2$). Note that $n a_n u^n$ vanishes at $n = 0$, so the second sum can start at $k = 0$ without changing its value:
> $$\sum_{k=0}^\infty \left[ (k + 2)(k + 1) a_{k+2} + (k + 1) a_k \right] u^k = 0$$
>
> **Step 3. Solve for the recurrence relation.**
> Since $k + 1 \ge 1$ never vanishes, divide through by $(k + 1)$:
> $$a_{k+2} = -\frac{a_k}{k + 2}, \qquad k = 0, 1, 2, \dots$$
>
> **Step 4. Generate the even ($a_0$) and odd ($a_1$) chains.**
> - Even chain ($k = 0, 2, 4$):
> $$a_2 = -\frac{a_0}{2}, \qquad a_4 = -\frac{a_2}{4} = \frac{a_0}{8}, \qquad a_6 = -\frac{a_4}{6} = -\frac{a_0}{48}$$
> - Odd chain ($k = 1, 3, 5$):
> $$a_3 = -\frac{a_1}{3}, \qquad a_5 = -\frac{a_3}{5} = \frac{a_1}{15}, \qquad a_7 = -\frac{a_5}{7} = -\frac{a_1}{105}$$
>
> **Step 5. Recognize the closed form of $y_1(u)$.**
> The even coefficients satisfy $a_{2m} = \frac{(-1)^m}{2^m m!} a_0$, so:
> $$y_1(u) = \sum_{m=0}^\infty \frac{(-u^2/2)^m}{m!} = e^{-u^2/2} = e^{-(x - 1)^2 / 2}$$
>
> > [!success] Answer
> > Recurrence relation: $a_{k+2} = -\dfrac{a_k}{k + 2}$ for $k \ge 0$, convergent for all $x \in \mathbb{R}$.
> > $$y(x) = a_0 \left[1 - \frac{(x-1)^2}{2} + \frac{(x-1)^4}{8} - \frac{(x-1)^6}{48} + \cdots\right] + a_1 \left[(x-1) - \frac{(x-1)^3}{3} + \frac{(x-1)^5}{15} - \frac{(x-1)^7}{105} + \cdots\right]$$
> > In closed form, $y_1(x) = e^{-(x-1)^2/2}$.

---

## 3. Regular singular points and the method of Frobenius

### 3.1 Regular versus irregular singular points

At a singular point $x_0$, an ordinary Taylor series $\sum_{n=0}^\infty a_n (x - x_0)^n$ can fail completely because solutions may carry fractional powers (like $x^{1/2}$), negative powers (like $x^{-1}$), or logarithms (like $\ln|x|$). However, if the singularity in $p(x)$ is no worse than a simple pole $(x - x_0)^{-1}$ and the singularity in $q(x)$ is no worse than a double pole $(x - x_0)^{-2}$, the singularity is mild enough that a modified power series still works *(Kohler & Johnson Sec. 8.4, pp. 542-543)*.

> [!info] Regular Singular Point and Irregular Singular Point
> Let $x_0$ be a singular point of $y'' + p(x)y' + q(x)y = 0$.
> - $x_0$ is a **regular singular point** if **both** $(x - x_0)p(x)$ and $(x - x_0)^2 q(x)$ are analytic at $x_0$.
> - Otherwise, $x_0$ is an **irregular singular point**.
>
> For rational coefficient functions $p(x)$ and $q(x)$, analyticity at $x_0$ reduces to checking that both limits exist and are finite:
> $$p_0 = \lim_{x \to x_0} (x - x_0) p(x), \qquad q_0 = \lim_{x \to x_0} (x - x_0)^2 q(x)$$
>
> *(Kohler & Johnson Sec. 8.4, pp. 542-543)*

> [!warning] Rational-function trap on the limit test
> Checking finite limits $\lim_{x \to x_0} (x - x_0)p(x)$ and $\lim_{x \to x_0} (x - x_0)^2 q(x)$ is sufficient **only** when $p(x)$ and $q(x)$ are quotients of functions analytic at $x_0$ (such as rational functions). If a coefficient contains a non-analytic term like $x^{5/3}$ or $|x|$ at $x_0 = 0$, the limit $x^2 \cdot x^{5/3} = x^{11/3} \to 0$ exists, yet $x^{11/3}$ is still not analytic at $x = 0$ (its fourth derivative blows up); thus $x = 0$ is an irregular singular point *(Kohler & Johnson Sec. 8.4, Ex. 1(c), p. 544)*.

> [!example] Worked Example 4. Classifying regular and irregular singular points *(Kohler & Johnson Sec. 8.4, Example 1, pp. 543-544)*
> Identify and classify all singular points of the following equations:
> **(a)** Bessel's equation: $x^2 y'' + x y' + (x^2 - \nu^2)y = 0$
> **(b)** Associated Legendre's equation: $(1 - x^2)y'' - 2x y' + \left[\nu(\nu + 1) - \frac{\mu^2}{1 - x^2}\right]y = 0$
> **(c)** $(x - 1)y'' + \left(\tan \frac{\pi x}{2}\right)y' + x^{5/3} y = 0$ on $-2 < x < 2$
>
> **Basis.** Divide by the leading coefficient to get $p(x)$ and $q(x)$, locate non-analytic points, and test analyticity of $(x - x_0)p(x)$ and $(x - x_0)^2 q(x)$.
>
> **Step 1. Part (a) Bessel's equation.**
> $p(x) = \frac{1}{x}$ and $q(x) = \frac{x^2 - \nu^2}{x^2}$. The only singular point is $x = 0$. Both $p$ and $q$ are rational, and:
> $$x p(x) = 1 \quad (\text{analytic at } 0), \qquad x^2 q(x) = x^2 - \nu^2 \quad (\text{analytic at } 0)$$
> Therefore $x = 0$ is a **regular singular point** (with $p_0 = 1$, $q_0 = -\nu^2$).
>
> **Step 2. Part (b) Associated Legendre's equation.**
> $p(x) = \frac{-2x}{1 - x^2}$ and $q(x) = \frac{\nu(\nu + 1)}{1 - x^2} - \frac{\mu^2}{(1 - x^2)^2}$. The singular points are $x = 1$ and $x = -1$. At $x = 1$, write $1 - x^2 = -(x - 1)(x + 1)$:
> $$\lim_{x \to 1} (x - 1)p(x) = \lim_{x \to 1} \frac{2x}{1 + x} = 1, \qquad \lim_{x \to 1} (x - 1)^2 q(x) = \lim_{x \to 1} \frac{\nu(\nu + 1)(1 - x^2) - \mu^2}{(1 + x)^2} = -\frac{\mu^2}{4}$$
> Both limits are finite and the expressions are rational, so $x = 1$ is a **regular singular point**. By symmetry, $x = -1$ is also a **regular singular point**.
>
> **Step 3. Part (c) Non-rational equation on $(-2, 2)$.**
> $p(x) = \frac{\tan(\pi x / 2)}{x - 1}$ and $q(x) = \frac{x^{5/3}}{x - 1}$. In $(-2, 2)$, $p(x)$ fails to be analytic at $x = 1$ (both denominator and $\tan(\pi/2)$ blow up) and $x = -1$ (where $\tan(-\pi/2)$ blows up), while $q(x)$ fails to be analytic at $x = 0$ ($x^{5/3}$) and $x = 1$.
> - At $x = 0$: $x^2 q(x) = \frac{x^{11/3}}{x - 1}$ is not analytic at $x = 0$, so $x = 0$ is an **irregular singular point**.
> - At $x = 1$: $\lim_{x \to 1} (x - 1)p(x) = \lim_{x \to 1} \tan\left(\frac{\pi x}{2}\right)$ does not exist, so $x = 1$ is an **irregular singular point**.
> - At $x = -1$: $\lim_{x \to -1} (x + 1)p(x) = \lim_{x \to -1} \frac{(x+1)\sin(\pi x/2)}{(x-1)\cos(\pi x/2)} = \frac{-1}{-2} \cdot \frac{1}{\pi/2} = \frac{1}{\pi}$ (by L'Hopital's rule) and $(x+1)^2 q(x)$ is analytic at $x = -1$, so $x = -1$ is a **regular singular point**.[^ex1c-note]
>
> > [!success] Answer
> > **(a)** $x = 0$: regular singular point.
> > **(b)** $x = \pm 1$: both regular singular points.
> > **(c)** $x = 0$ and $x = 1$: irregular singular points; $x = -1$: regular singular point.

### 3.2 Bridging from the Cauchy-Euler equation to the Method of Frobenius

Suppose $x = 0$ is a regular singular point of $y'' + p(x)y' + q(x)y = 0$ (if $x_0 \ne 0$, shift via $u = x - x_0$). Because $x p(x)$ and $x^2 q(x)$ are analytic at $x = 0$, they admit convergent Maclaurin series on $|x| < R$:

$$x p(x) = p_0 + p_1 x + p_2 x^2 + \cdots, \qquad x^2 q(x) = q_0 + q_1 x + q_2 x^2 + \cdots$$

Multiplying the ODE by $x^2$ gives:

$$x^2 y'' + x(p_0 + p_1 x + \cdots) y' + (q_0 + q_1 x + \cdots) y = 0$$

Very close to $x = 0$, the higher-order terms $p_1 x, q_1 x, \dots$ are negligible compared with $p_0$ and $q_0$, so the equation reduces to the **Cauchy-Euler equation** $x^2 y'' + p_0 x y' + q_0 y = 0$ solved in [[Higher-Order Linear ODEs]] Section 6.1 *(Kohler & Johnson Sec. 8.4, p. 545)*. Since Cauchy-Euler solutions behave like $x^r$ near $x = 0$, Frobenius replaced the constant coefficient of $x^r$ with a power series:

> [!info] Frobenius Series and Indicial Equation
> Near a regular singular point $x = 0$ (for $x > 0$), the **Frobenius trial solution** is
> $$y(x) = x^r \sum_{n=0}^\infty a_n x^n = \sum_{n=0}^\infty a_n x^{r+n}, \qquad a_0 \ne 0$$
> Setting the coefficient of the lowest power $x^r$ equal to zero yields the quadratic **indicial equation** $F(r) = 0$:
> $$F(r) = r(r - 1) + p_0 r + q_0 = r^2 + (p_0 - 1)r + q_0 = 0$$
> Its two roots $r_1, r_2$ (ordered with $\text{Re}(r_1) \ge \text{Re}(r_2)$ when real or complex) are the **indicial roots** (or **exponents at the singularity**).
>
> *(Kohler & Johnson Sec. 8.4, pp. 545-546)*

For $n \ge 1$, the coefficient of $x^{r+n}$ has the general structure $F(r + n) a_n + (\text{linear combination of } a_0, \dots, a_{n-1}) = 0$, so:

$$a_n = -\frac{\text{linear combination of } a_0, \dots, a_{n-1}}{F(r + n)}$$

Because $F(r)$ is a quadratic whose only roots are $r_1$ and $r_2$, the denominator $F(r_1 + n)$ is **never zero** for any positive integer $n \ge 1$ when $r_1 \ge r_2$. That guarantees at least one Frobenius series solution $y_1(x)$ for the larger root $r_1$. Trouble arises only when you plug the *smaller* root $r_2$ into the recurrence and hit $r_2 + N = r_1$ for some integer $N \ge 0$ so that $F(r_2 + N) = F(r_1) = 0$.

### 3.3 The three Frobenius root cases

The entire Method of Frobenius splits cleanly into three cases determined by $r_1 - r_2$, mirroring the three root regimes of the Cauchy-Euler equation in [[Higher-Order Linear ODEs]] *(Kohler & Johnson Sec. 8.5, pp. 556-557)*:

| Case | Indicial root relation | First solution $y_1(x)$ ($x > 0$) | Second independent solution $y_2(x)$ ($x > 0$) | Logarithmic term? |
|---|---|---|---|---|
| **Case 1** | $r_1 - r_2 \notin \mathbb{Z}$ (distinct, non-integer difference; includes complex conjugates) | $x^{r_1} \sum_{n=0}^\infty a_n x^n$ ($a_0 \ne 0$) | $x^{r_2} \sum_{n=0}^\infty b_n x^n$ ($b_0 \ne 0$) | **Never** |
| **Case 2** | $r_1 = r_2$ (repeated root) | $x^{r_1} \sum_{n=0}^\infty a_n x^n$ ($a_0 \ne 0$) | $y_1(x) \ln x + x^{r_1} \sum_{n=1}^\infty c_n x^n$ | **Always** ($C = 1$) |
| **Case 3** | $r_1 - r_2 = N \in \mathbb{Z}^+$ (differ by positive integer $N$) | $x^{r_1} \sum_{n=0}^\infty a_n x^n$ ($a_0 \ne 0$) | $C y_1(x) \ln x + x^{r_2} \sum_{n=0}^\infty d_n x^n$ ($d_0 \ne 0$) | **Maybe** ($C = 0$ or $C \ne 0$) |

All series above converge on at least $0 < |x| < R$, where $R$ is the smaller of the radii of convergence of $x p(x)$ and $x^2 q(x)$ (replace $x$ by $|x|$ when extending to $x < 0$).

> [!tip] Quick fact
> In Case 3 ($r_1 - r_2 = N \in \mathbb{Z}^+$), test whether $C = 0$ by substituting $r = r_2$ into the recurrence relation at index $n = N$. If the equation reduces to $0 \cdot b_N = 0$ (so $b_N$ becomes a second free constant), then $C = 0$ and the smaller root produces **both** independent solutions with no logarithm (as in Bessel's equation for $\nu = 1/2$). If it reduces to $0 \cdot b_N = \text{nonzero}$, then $C \ne 0$ and a logarithmic term is mandatory (as in Bessel's equation for integer order $\nu = M \ge 1$).

![[sf-03-frobenius-cases.webp|560]]
*Left: Frobenius Case 1 solutions from Worked Example 5 ($r_1 = 1$, $r_2 = 1/2$), where $y_2$ has a vertical tangent at $x = 0^+$. Right: Case 2 logarithmic divergence ($Y_0$) versus Case 3 algebraic non-logarithmic divergence ($J_{-1/2}$).*

> [!example] Worked Example 5. Method of Frobenius, Case 1 ($r_1 - r_2 \notin \mathbb{Z}$) *(Kohler & Johnson Sec. 8.4, Example 2, pp. 547-548)*
> Use the method of Frobenius to find the general solution of $2x^2 y'' - x y' + (1 + x^2) y = 0$ for $x > 0$ (at least three nonzero terms in each basis solution).
>
> **Basis.** Monic form gives $p(x) = -\frac{1}{2x}$ and $q(x) = \frac{1 + x^2}{2x^2}$, so $x p(x) = -\frac{1}{2}$ ($p_0 = -\frac{1}{2}$) and $x^2 q(x) = \frac{1}{2} + \frac{1}{2} x^2$ ($q_0 = \frac{1}{2}$). Both are polynomials, so $x = 0$ is a regular singular point with $R = \infty$.
>
> **Step 1. Solve the indicial equation.**
> $$F(r) = 2r(r - 1) - r + 1 = 2r^2 - 3r + 1 = (2r - 1)(r - 1) = 0$$
> The indicial roots are $r_1 = 1$ and $r_2 = \frac{1}{2}$. Their difference is $r_1 - r_2 = \frac{1}{2} \notin \mathbb{Z}$, which is **Case 1** (two independent Frobenius series, no logarithm).
>
> **Step 2. Substitute $y = \sum_{n=0}^\infty a_n x^{r+n}$ into the ODE.**
> $$\sum_{n=0}^\infty \left[ 2(r + n)(r + n - 1) - (r + n) + 1 \right] a_n x^{r+n} + \sum_{n=0}^\infty a_n x^{r+n+2} = 0$$
> Notice the bracket equals $F(r + n) = 2(r + n)^2 - 3(r + n) + 1$. Shift the second sum via $k = n + 2$ ($n = k - 2$):
> $$F(r) a_0 x^r + F(r + 1) a_1 x^{r+1} + \sum_{n=2}^\infty \left[ F(r + n) a_n + a_{n-2} \right] x^{r+n} = 0$$
>
> **Step 3. Extract the recurrence relation.**
> For either root $r \in \{1, \frac{1}{2}\}$, $F(r + 1) \ne 0$, which forces $a_1 = 0$ and hence all odd-indexed coefficients vanish ($a_1 = a_3 = a_5 = \dots = 0$). For even $n \ge 2$:
> $$a_n = -\frac{a_{n-2}}{F(r + n)} = -\frac{a_{n-2}}{[2(r + n) - 1][(r + n) - 1]}$$
>
> **Step 4. Compute $y_1(x)$ for $r_1 = 1$ (take $a_0 = 1$).**
> Here $F(1 + n) = (2n + 1)n$, so $a_n = -\dfrac{a_{n-2}}{n(2n + 1)}$:
> $$a_2 = -\frac{1}{2(5)} = -\frac{1}{10}, \qquad a_4 = -\frac{-1/10}{4(9)} = \frac{1}{360}, \qquad a_6 = -\frac{1/360}{6(13)} = -\frac{1}{28{,}080}$$
> $$y_1(x) = x - \frac{1}{10} x^3 + \frac{1}{360} x^5 - \frac{1}{28{,}080} x^7 + \cdots$$
>
> **Step 5. Compute $y_2(x)$ for $r_2 = \frac{1}{2}$ (take $b_0 = 1$).**
> Here $F\left(\frac{1}{2} + n\right) = (2n)\left(n - \frac{1}{2}\right) = n(2n - 1)$, so $b_n = -\dfrac{b_{n-2}}{n(2n - 1)}$:
> $$b_2 = -\frac{1}{2(3)} = -\frac{1}{6}, \qquad b_4 = -\frac{-1/6}{4(7)} = \frac{1}{168}, \qquad b_6 = -\frac{1/168}{6(11)} = -\frac{1}{11{,}088}$$
> $$y_2(x) = x^{1/2} - \frac{1}{6} x^{5/2} + \frac{1}{168} x^{9/2} - \frac{1}{11{,}088} x^{13/2} + \cdots$$
>
> > [!success] Answer
> > For $x > 0$ (convergent on $0 < x < \infty$):
> > $$y(x) = c_1 \left(x - \frac{1}{10} x^3 + \frac{1}{360} x^5 - \frac{1}{28{,}080} x^7 + \cdots\right) + c_2 \left(x^{1/2} - \frac{1}{6} x^{5/2} + \frac{1}{168} x^{9/2} - \frac{1}{11{,}088} x^{13/2} + \cdots\right)$$


---

## 4. Bessel's equation, Bessel functions, and the Gamma function

### 4.1 The Gamma function: generalized factorial for non-integer orders

When Bessel's equation has a non-integer order $\nu$ (such as $\nu = 1/2$ or $\nu = 1/3$), the Frobenius denominator produces products of shifted non-integers like $(\nu + 1)(\nu + 2)\cdots(\nu + k)$. The **Gamma function** extends the factorial $n!$ smoothly to all real and complex numbers except zero and the negative integers *(Capote & Mandawe Ch. 10, pp. 262-263)*.

> [!info] Gamma Function $\Gamma(z)$
> For any real number $z > 0$, the **Gamma function** is defined by the convergent improper integral
> $$\Gamma(z) = \int_0^\infty t^{z - 1} e^{-t}\,dt, \qquad z > 0$$
> Integrating by parts yields the fundamental **recursion identity**:
> $$\Gamma(z + 1) = z\,\Gamma(z)$$
> For non-negative integers $n$, $\Gamma(n + 1) = n!$. For negative non-integer arguments ($z < 0$, $z \notin \{0, -1, -2, \dots\}$), reversing the recursion defines $\Gamma(z)$ analytically:
> $$\Gamma(z) = \frac{\Gamma(z + 1)}{z}$$
>
> *(Capote & Mandawe p. 262)*

Key benchmark values used repeatedly in Bessel functions and Laplace transforms *(Capote & Mandawe p. 262)*:
- $\Gamma(1) = 0! = 1$, $\Gamma(2) = 1! = 1$, $\Gamma(n + 1) = n!$.
- $\Gamma\left(\frac{1}{2}\right) = \sqrt{\pi}$ (derived from the Gaussian integral $\int_0^\infty e^{-u^2}\,du = \frac{\sqrt{\pi}}{2}$ via $t = u^2$).
- Half-integer recursion: $\Gamma\left(\frac{3}{2}\right) = \frac{1}{2}\sqrt{\pi}$, $\Gamma\left(\frac{5}{2}\right) = \frac{3}{4}\sqrt{\pi}$, and $\Gamma\left(-\frac{1}{2}\right) = \frac{\Gamma(1/2)}{-1/2} = -2\sqrt{\pi}$.
- **Euler's reflection formula:** $\Gamma(z)\Gamma(1 - z) = \dfrac{\pi}{\sin(\pi z)}$ for non-integer $z$ *(Capote & Mandawe p. 262)*.

> [!tip] Quick fact
> $\Gamma(z)$ has simple poles (blows up to $\pm\infty$) at $z = 0, -1, -2, -3, \dots$, which means $\dfrac{1}{\Gamma(z)} = 0$ at zero and every negative integer.

### 4.2 Bessel's equation and Bessel functions of the first and second kind

Whenever you separate variables in cylindrical coordinates $(r, \theta, z)$ for heat conduction in a circular pipe or solid cylinder, steady-state temperature in an annular fin, or transverse vibration of a circular drumhead, the radial factor satisfies **Bessel's differential equation of order $\nu$** *(Kohler & Johnson Sec. 8.5, pp. 550-558; Ch. 8 Project 2, pp. 562-564)*:

$$x^2 y'' + x y' + (x^2 - \nu^2) y = 0, \qquad \nu \ge 0$$

As established in Worked Example 4(a), $x = 0$ is a regular singular point with $p_0 = 1$ and $q_0 = -\nu^2$. Substituting $y(x) = \sum_{n=0}^\infty a_n x^{r + n}$ gives the indicial equation:

$$F(r) = r(r - 1) + r - \nu^2 = r^2 - \nu^2 = 0 \implies r_1 = \nu, \quad r_2 = -\nu$$

For the larger root $r_1 = \nu$, the coefficient of $x^{\nu + 1}$ gives $[( \nu + 1)^2 - \nu^2]a_1 = (2\nu + 1)a_1 = 0$, so $a_1 = 0$ (and all odd coefficients vanish). The even coefficients follow the two-step recurrence *(Kohler & Johnson Sec. 8.5, Eq. (3c), p. 550)*:

$$a_{2k} = \frac{-a_{2k - 2}}{(2k + \nu)^2 - \nu^2} = \frac{-a_{2k - 2}}{4k(k + \nu)}, \qquad k = 1, 2, 3, \dots$$

Choosing the standard normalization $a_0 = \dfrac{1}{2^\nu \Gamma(\nu + 1)}$ reduces the product of shifted factors to $\Gamma(k + \nu + 1)$ and defines the **Bessel function of the first kind of order $\nu$** *(Kohler & Johnson Sec. 8.5, pp. 551, 555)*:

> [!info] Bessel Functions of the First Kind $J_\nu(x)$ and Second Kind $Y_\nu(x)$
> For any order $\nu \ge 0$, the **Bessel function of the first kind of order $\nu$** is the convergent Frobenius series (radius $R = \infty$):
> $$J_\nu(x) = \sum_{k=0}^\infty \frac{(-1)^k}{k!\,\Gamma(k + \nu + 1)} \left(\frac{x}{2}\right)^{2k + \nu}$$
> For non-integer order $\nu \notin \mathbb{Z}$, replacing $\nu$ by $-\nu$ produces a second linearly independent Frobenius solution $J_{-\nu}(x)$, so the general solution is $y(x) = c_1 J_\nu(x) + c_2 J_{-\nu}(x)$.
>
> For integer order $\nu = n \in \{0, 1, 2, \dots\}$, $J_{-n}(x) = (-1)^n J_n(x)$ is linearly dependent on $J_n(x)$. The standard second linearly independent solution is the **Bessel function of the second kind (Weber or Neumann function)** $Y_\nu(x)$:
> $$Y_\nu(x) = \frac{J_\nu(x)\cos(\nu\pi) - J_{-\nu}(x)}{\sin(\nu\pi)} \quad (\nu \notin \mathbb{Z}), \qquad Y_n(x) = \lim_{\nu \to n} Y_\nu(x)$$
> For **every** real order $\nu$ (integer or non-integer), $\{J_\nu(x), Y_\nu(x)\}$ forms a fundamental set on $x > 0$:
> $$y(x) = c_1 J_\nu(x) + c_2 Y_\nu(x)$$
>
> *(Kohler & Johnson Sec. 8.5, pp. 551-556)*

Notice how Bessel's equation illustrates all three Frobenius cases at once *(Kohler & Johnson Sec. 8.5, pp. 551-555)*:
- **$\nu = 0$ (Case 2, $r_1 = r_2 = 0$):** $J_0(x) = 1 - \frac{x^2}{4} + \frac{x^4}{64} - \frac{x^6}{2304} + \cdots$ is finite at $x = 0$ with $J_0(0) = 1$, while $Y_0(x) = \frac{2}{\pi}\left(\gamma + \ln\frac{x}{2}\right)J_0(x) + \frac{2}{\pi}\sum_{k=1}^\infty \frac{(-1)^{k+1} H_k}{(k!)^2}\left(\frac{x}{2}\right)^{2k}$ diverges logarithmically as $x \to 0^+$ (here $\gamma \approx 0.57721566$ is the Euler-Mascheroni constant and $H_k = 1 + \frac{1}{2} + \cdots + \frac{1}{k}$).
- **$\nu = \frac{1}{2}$ (Case 3 with $C = 0$, $r_1 - r_2 = 1$):** The recurrence for $r_2 = -\frac{1}{2}$ yields $0 \cdot a_1 = 0$; $a_1$ stays arbitrary and no logarithm appears. Both solutions reduce to elementary damped sinusoids *(Kohler & Johnson Sec. 8.5, p. 553)*:

$$J_{1/2}(x) = \sqrt{\frac{2}{\pi x}}\,\sin x, \qquad J_{-1/2}(x) = \sqrt{\frac{2}{\pi x}}\,\cos x$$

- **$\nu = M \ge 1$ integer (Case 3 with $C \ne 0$, $r_1 - r_2 = 2M$):** The recurrence for $r_2 = -M$ breaks down with division by zero at $k = M$, forcing a logarithmic term plus an $x^{-M}$ pole inside $Y_M(x)$ *(Kohler & Johnson Sec. 8.5, p. 555)*.

> [!tip] Quick fact
> In any physical problem whose domain includes the centerline $r = 0$ (solid cylinder, full circular drumhead), temperature or displacement must stay finite at $r = 0$. Because $Y_\nu(r) \to -\infty$ as $r \to 0^+$, physical boundedness immediately forces $c_2 = 0$ and only $J_\nu$ remains.

### 4.3 Recurrence identities, asymptotic decay, and modified Bessel functions

For large $x \gg \nu$, Bessel functions oscillate like damped sine and cosine waves whose amplitude decays as $x^{-1/2}$ *(Kohler & Johnson Sec. 8.5, p. 556)*:

$$J_\nu(x) \approx \sqrt{\frac{2}{\pi x}} \cos\left(x - \frac{\nu\pi}{2} - \frac{\pi}{4}\right), \qquad Y_\nu(x) \approx \sqrt{\frac{2}{\pi x}} \sin\left(x - \frac{\nu\pi}{2} - \frac{\pi}{4}\right)$$

Because the series definition of $J_\nu(x)$ is differentiated term by term, two derivative identities and two algebraic recurrence relations hold for all orders $\nu$ (and identically for $Y_\nu$):

$$\frac{d}{dx}\left[x^\nu J_\nu(x)\right] = x^\nu J_{\nu - 1}(x), \qquad \frac{d}{dx}\left[x^{-\nu} J_\nu(x)\right] = -x^{-\nu} J_{\nu + 1}(x)$$

$$J_{\nu - 1}(x) + J_{\nu + 1}(x) = \frac{2\nu}{x} J_\nu(x), \qquad J_{\nu - 1}(x) - J_{\nu + 1}(x) = 2 J_\nu'(x)$$

Setting $\nu = 0$ in the second derivative identity gives the frequently used pair **$J_0'(x) = -J_1(x)$** and **$Y_0'(x) = -Y_1(x)$**.

When the sign of $x^2$ flips in Bessel's equation, we obtain the **modified Bessel differential equation**:

$$x^2 y'' + x y' - (x^2 + \nu^2) y = 0$$

Replacing $x$ by $ix$ converts this directly into standard Bessel's equation, turning damped oscillations into **monotonic exponential growth and decay** (just as $y'' + y = 0$ gives $\cos x, \sin x$ while $y'' - y = 0$ gives $\cosh x, \sinh x$). Its fundamental set on $x > 0$ consists of the **modified Bessel functions of the first and second kind**, $I_\nu(x)$ and $K_\nu(x)$:

$$I_\nu(x) = i^{-\nu} J_\nu(i x) = \sum_{k=0}^\infty \frac{1}{k!\,\Gamma(k + \nu + 1)} \left(\frac{x}{2}\right)^{2k + \nu}, \qquad K_\nu(x) = \frac{\pi}{2}\frac{I_{-\nu}(x) - I_\nu(x)}{\sin(\nu\pi)}$$

For $x > 0$, $I_\nu(x)$ is positive and grows exponentially ($I_0(0) = 1$, $I_0'(x) = I_1(x)$), while $K_\nu(x)$ is positive, blows up logarithmically at $x \to 0^+$, and decays exponentially to zero as $x \to \infty$ ($K_0'(x) = -K_1(x)$). In mechanical engineering, steady-state radial heat conduction in an annular fin attached to a hot pipe is governed by $r^2 \theta'' + r \theta' - m^2 r^2 \theta = 0$, whose general solution is $\theta(r) = C_1 I_0(mr) + C_2 K_0(mr)$.

![[sf-04-bessel-functions.webp|560]]
*Left: Bessel functions $J_0, J_1, J_2$ and $Y_0, Y_1$ inside the asymptotic envelope $\pm\sqrt{2/(\pi x)}$. Right: non-oscillatory modified Bessel functions $I_0, I_1$ (exponential growth) and $K_0, K_1$ (exponential decay).*

> [!example] Worked Example 6. Gamma values, $J_0(1)$ series accuracy, and $J_{1/2}$ verification *(Kohler & Johnson Sec. 8.5, pp. 551-553; Capote & Mandawe p. 262)*
> **(a)** Evaluate $\Gamma\left(\frac{5}{2}\right)$ and $\Gamma\left(-\frac{1}{2}\right)$ using $\Gamma\left(\frac{1}{2}\right) = \sqrt{\pi}$.
> **(b)** Approximate $J_0(1)$ using the first four nonzero terms of its Frobenius series and compare with the exact value $J_0(1) = 0.76519769$.
> **(c)** Verify that the general Frobenius series for $J_\nu(x)$ with $\nu = \frac{1}{2}$ reproduces $J_{1/2}(x) = \sqrt{\frac{2}{\pi x}} \sin x$, and evaluate $J_{1/2}(\pi/2)$.
>
> **Basis.** Gamma recursion $\Gamma(z+1) = z\Gamma(z)$ and the series definition $J_\nu(x) = \sum_{k=0}^\infty \frac{(-1)^k}{k!\,\Gamma(k+\nu+1)}(x/2)^{2k+\nu}$.
>
> **Step 1. Compute the Gamma values.**
> $$\Gamma\left(\frac{5}{2}\right) = \frac{3}{2}\,\Gamma\left(\frac{3}{2}\right) = \frac{3}{2}\cdot\frac{1}{2}\,\Gamma\left(\frac{1}{2}\right) = \frac{3\sqrt{\pi}}{4}$$
> $$\Gamma\left(-\frac{1}{2}\right) = \frac{\Gamma(1/2)}{-1/2} = -2\sqrt{\pi}$$
>
> **Step 2. Evaluate the 4-term partial sum for $J_0(1)$.**
> With $\nu = 0$, $\Gamma(k + 1) = k!$, so $J_0(x) = \sum_{k=0}^\infty \frac{(-1)^k x^{2k}}{2^{2k}(k!)^2}$:
> $$J_0(1) \approx 1 - \frac{1^2}{4(1!)^2} + \frac{1^4}{16(2!)^2} - \frac{1^6}{64(3!)^2} = 1 - \frac{1}{4} + \frac{1}{64} - \frac{1}{2304}$$
> $$J_0(1) \approx 1 - 0.25 + 0.015625 - 0.00043403 = 0.76519097$$
> By the Alternating Series remainder bound from [[Sequences and Infinite Series]], the truncation error is strictly less than the $k = 4$ term $\frac{1}{256(24)^2} = \frac{1}{147{,}456} \approx 6.78 \times 10^{-6}$. The actual error is $|0.76519097 - 0.76519769| = 6.71 \times 10^{-6}$.
>
> **Step 3. Simplify $J_{1/2}(x)$ via the Gamma function.**
> For $\nu = \frac{1}{2}$, $\Gamma\left(k + \frac{3}{2}\right) = \frac{(2k + 1)!}{2^{2k + 1} k!}\sqrt{\pi}$ (verified at $k = 0$: $\frac{1}{2}\sqrt{\pi}$; at $k = 1$: $\frac{6}{8}\sqrt{\pi} = \frac{3}{4}\sqrt{\pi}$). Substituting into $J_{1/2}(x)$:
> $$J_{1/2}(x) = \sum_{k=0}^\infty \frac{(-1)^k}{k!\,\frac{(2k+1)!}{2^{2k+1} k!}\sqrt{\pi}} \frac{x^{2k + 1/2}}{2^{2k + 1/2}} = \sqrt{\frac{2}{\pi x}} \sum_{k=0}^\infty \frac{(-1)^k x^{2k + 1}}{(2k + 1)!} = \sqrt{\frac{2}{\pi x}}\,\sin x$$
> Evaluating at $x = \frac{\pi}{2}$:
> $$J_{1/2}\left(\frac{\pi}{2}\right) = \sqrt{\frac{2}{\pi(\pi/2)}}\,\sin\left(\frac{\pi}{2}\right) = \frac{2}{\pi}(1) = \frac{2}{\pi} \approx 0.63661977$$
>
> > [!success] Answer
> > **(a)** $\Gamma(5/2) = \dfrac{3\sqrt{\pi}}{4}$ and $\Gamma(-1/2) = -2\sqrt{\pi}$.
> > **(b)** 4-term approximation $J_0(1) \approx 0.76519097$ (error $6.71 \times 10^{-6}$).
> > **(c)** $J_{1/2}(x) = \sqrt{\dfrac{2}{\pi x}}\,\sin x$ and $J_{1/2}(\pi/2) = \dfrac{2}{\pi} \approx 0.63661977$.

> [!example] Worked Example 7. Parametric Bessel substitution and annular-fin heat conduction *(Standard heat-transfer BVP on modified Bessel functions)*
> **(a)** Find the general solution of $x^2 y'' + x y' + (4x^2 - 9)y = 0$ for $x > 0$.
> **(b)** A uniform-thickness annular fin extends from base radius $r_1 = 0.02\text{ m}$ to insulated tip radius $r_2 = 0.06\text{ m}$ with fin parameter $m = 25\text{ m}^{-1}$. Its excess temperature $\theta(r) = T(r) - T_\infty$ obeys the modified Bessel ODE $r^2 \theta'' + r \theta' - m^2 r^2 \theta = 0$ with $\theta(r_1) = 80\text{ K}$ and $\theta'(r_2) = 0$. Using $I_0(0.5) = 1.063483$, $K_0(0.5) = 0.924419$, $I_0(1.5) = 1.646723$, $K_0(1.5) = 0.213806$, $I_1(1.5) = 0.981666$, and $K_1(1.5) = 0.277388$, determine the tip excess temperature $\theta(r_2)$.
>
> **Basis.** Scale the independent variable $z = \alpha x$ (or $z = mr$) to reduce parametric Bessel equations to canonical form.
>
> **Step 1. Solve Part (a) by scaling $z = 2x$.**
> By the chain rule, $x \frac{dy}{dx} = z \frac{dy}{dz}$ and $x^2 \frac{d^2 y}{dx^2} = z^2 \frac{d^2 y}{dz^2}$. Substituting $4x^2 = z^2$ gives:
> $$z^2 \frac{d^2 y}{dz^2} + z \frac{dy}{dz} + (z^2 - 3^2) y = 0$$
> This is Bessel's equation of integer order $\nu = 3$, so $y = c_1 J_3(z) + c_2 Y_3(z) = c_1 J_3(2x) + c_2 Y_3(2x)$.
>
> **Step 2. Write the general solution and derivative for the annular fin in Part (b).**
> Setting $z = mr$ yields $z^2 \theta_{zz} + z \theta_z - z^2 \theta = 0$, which is the modified Bessel equation of order $\nu = 0$:
> $$\theta(r) = C_1 I_0(mr) + C_2 K_0(mr)$$
> Differentiating with $I_0'(z) = I_1(z)$ and $K_0'(z) = -K_1(z)$:
> $$\theta'(r) = m \left[ C_1 I_1(mr) - C_2 K_1(mr) \right]$$
>
> **Step 3. Apply the boundary conditions at $z_1 = m r_1 = 25(0.02) = 0.5$ and $z_2 = m r_2 = 25(0.06) = 1.5$.**
> - Insulated tip $\theta'(r_2) = 0$: $C_1 I_1(1.5) - C_2 K_1(1.5) = 0 \implies C_1 = C_2 \dfrac{K_1(1.5)}{I_1(1.5)} = C_2 \dfrac{0.277388}{0.981666} = 0.282569\,C_2$.
> - Base temperature $\theta(r_1) = 80\text{ K}$:
> $$C_1 I_0(0.5) + C_2 K_0(0.5) = 80\text{ K}$$
> $$C_2 \left[ (0.282569)(1.063483) + 0.924419 \right] = 80\text{ K}$$
> $$C_2 (0.300507 + 0.924419) = 1.224926\,C_2 = 80\text{ K} \implies C_2 = 65.310081\text{ K}$$
> $$C_1 = 0.282569(65.310081\text{ K}) = 18.454558\text{ K}$$
>
> **Step 4. Evaluate the tip excess temperature $\theta(r_2)$.**
> $$\theta(r_2) = C_1 I_0(1.5) + C_2 K_0(1.5) = (18.454558)(1.646723) + (65.310081)(0.213806)$$
> $$\theta(r_2) = 30.3895 + 13.9637 = 44.3532\text{ K}$$
>
> > [!success] Answer
> > **(a)** $y(x) = c_1 J_3(2x) + c_2 Y_3(2x)$ for $x > 0$.
> > **(b)** $C_1 = 18.45\text{ K}$, $C_2 = 65.31\text{ K}$, and the fin tip excess temperature is $\theta(r_2) = 44.35\text{ K}$.

---

## 5. Legendre, Chebyshev, Hermite, and Laguerre equations

### 5.1 Legendre's equation, Legendre polynomials $P_n(x)$, and Rodrigues' formula

When Laplace's equation $\nabla^2 u = 0$ is separated in spherical coordinates $(r, \phi, \theta)$ with azimuthal symmetry (electrostatic potential around a charged sphere, steady-state temperature in a solid sphere, gravitational harmonics), substituting $x = \cos\phi \in [-1, 1]$ produces **Legendre's differential equation** *(Kohler & Johnson Sec. 8.2 Ex. 28, p. 534; Sec. 8.5 Ex. 17, p. 559)*:

$$(1 - x^2) y'' - 2x y' + \alpha(\alpha + 1) y = 0$$

The points $x = \pm 1$ (corresponding to the north and south poles $\phi = 0, \pi$) are regular singular points, and $x = 0$ is an ordinary point with guaranteed convergence interval $|x| < 1$. Because $p(x) = \frac{-2x}{1 - x^2}$ is odd and $q(x) = \frac{\alpha(\alpha + 1)}{1 - x^2}$ is even, Theorem 8.2 guarantees one even series and one odd series. Substituting $y = \sum_{k=0}^\infty a_k x^k$ yields the two-step recurrence:

$$a_{k + 2} = -\frac{(\alpha - k)(\alpha + k + 1)}{(k + 2)(k + 1)}\,a_k, \qquad k = 0, 1, 2, \dots$$

For generic non-integer $\alpha$, **both** infinite series diverge at the poles $x = \pm 1$. In any physical spherical problem, the solution must remain finite at the poles. That physical requirement forces the series to **terminate into a polynomial**, which happens if and only if $\alpha = n$ is a non-negative integer ($n = 0, 1, 2, \dots$). At $k = n$, the numerator factor $(n - k)$ vanishes, terminating the even series (if $n$ is even) or the odd series (if $n$ is odd) into a degree-$n$ polynomial analytic everywhere.

> [!info] Legendre Polynomials $P_n(x)$ and Rodrigues' Formula
> The **$n$-th Legendre polynomial** $P_n(x)$ is the polynomial solution of $(1 - x^2)y'' - 2xy' + n(n+1)y = 0$ normalized so that $P_n(1) = 1$ (which also gives $P_n(-1) = (-1)^n$).
>
> **Rodrigues' formula** generates $P_n(x)$ directly by $n$-fold differentiation:
> $$P_n(x) = \frac{1}{2^n n!} \frac{d^n}{dx^n}\left[(x^2 - 1)^n\right], \qquad n = 0, 1, 2, \dots$$
>
> First five polynomials:
> - $P_0(x) = 1$
> - $P_1(x) = x$
> - $P_2(x) = \frac{1}{2}(3x^2 - 1)$
> - $P_3(x) = \frac{1}{2}(5x^3 - 3x)$
> - $P_4(x) = \frac{1}{8}(35x^4 - 30x^2 + 3)$

### 5.2 Generating function, Bonnet's recurrence, and orthogonality on $[-1, 1]$

In electrostatics and gravity, the inverse distance $1/|\mathbf{r} - \mathbf{r}'|$ expands directly in Legendre polynomials through the **generating function**:

$$\frac{1}{\sqrt{1 - 2xt + t^2}} = \sum_{n=0}^\infty P_n(x) t^n, \qquad |t| < 1$$

Differentiating the generating function with respect to $t$ yields **Bonnet's three-term recurrence relation**, the fastest way to compute higher-degree Legendre polynomials by hand or code:

$$(n + 1) P_{n + 1}(x) = (2n + 1) x P_n(x) - n P_{n - 1}(x), \qquad n \ge 1$$

Legendre polynomials are **orthogonal on $[-1, 1]$ with weight function $w(x) = 1$**:

$$\int_{-1}^{1} P_m(x) P_n(x)\,dx = \begin{cases} 0, & m \ne n \\ \dfrac{2}{2n + 1}, & m = n \end{cases}$$

Any piecewise-smooth function $f(x)$ on $[-1, 1]$ therefore expands uniquely in a **Fourier-Legendre series** $f(x) = \sum_{n=0}^\infty c_n P_n(x)$ with coefficients:

$$c_n = \frac{2n + 1}{2} \int_{-1}^{1} f(x) P_n(x)\,dx$$

> [!tip] Quick fact
> Because $P_n(x)$ has the same parity as $n$ (even for even $n$, odd for odd $n$), any even function $f(x)$ on $[-1, 1]$ has $c_n = 0$ for all odd $n$, and any odd function has $c_n = 0$ for all even $n$.

### 5.3 Chebyshev, Hermite, and Laguerre equations

Three other classical polynomial families arise by the same polynomial-truncation mechanism as Legendre's equation. Each has a standard engineering or physics role:

- **Chebyshev polynomials of the first kind $T_n(x)$** solve $(1 - x^2)y'' - xy' + n^2 y = 0$ and satisfy $T_n(x) = \cos(n \arccos x)$ on $[-1, 1]$. Because $|T_n(x)| \le 1$ oscillates with equal peak amplitude across $[-1, 1]$ and grows rapidly for $|x| > 1$, $T_n(x)$ minimizes maximum approximation error and drives the power transfer function $\frac{1}{1 + \varepsilon T_n^2(f/f_c)}$ of Chebyshev low-pass electrical filters *(Kohler & Johnson Sec. 8.2 Ex. 3, pp. 531-533)*.
- **Hermite polynomials $H_n(x)$** solve $y'' - 2x y' + 2n y = 0$ on $(-\infty, \infty)$ and govern the stationary wavefunctions of the quantum harmonic oscillator as well as Gauss-Hermite numerical quadrature.
- **Laguerre polynomials $L_n(x)$** solve $x y'' + (1 - x) y' + n y = 0$ (which has a regular singular point at $x = 0$ with repeated indicial roots $r_1 = r_2 = 0$) on $[0, \infty)$ and appear in the radial hydrogen-atom wavefunction and Gauss-Laguerre quadrature *(Kohler & Johnson Sec. 8.5 Ex. 19, p. 559)*.

| Family | Differential equation | Domain & weight $w(x)$ | Normalization | First four polynomials ($n = 0, 1, 2, 3$) |
|---|---|---|---|---|
| **Legendre** $P_n(x)$ | $(1-x^2)y'' - 2xy' + n(n+1)y = 0$ | $[-1, 1]$, $w(x) = 1$ | $P_n(1) = 1$ | $1,\; x,\; \frac{1}{2}(3x^2-1),\; \frac{1}{2}(5x^3-3x)$ |
| **Chebyshev** $T_n(x)$ | $(1-x^2)y'' - xy' + n^2 y = 0$ | $[-1, 1]$, $w(x) = (1-x^2)^{-1/2}$ | $T_n(1) = 1$ | $1,\; x,\; 2x^2 - 1,\; 4x^3 - 3x$ |
| **Hermite** $H_n(x)$ | $y'' - 2xy' + 2n y = 0$ | $(-\infty, \infty)$, $w(x) = e^{-x^2}$ | Leading term $(2x)^n$ | $1,\; 2x,\; 4x^2 - 2,\; 8x^3 - 12x$ |
| **Laguerre** $L_n(x)$ | $x y'' + (1 - x)y' + n y = 0$ | $[0, \infty)$, $w(x) = e^{-x}$ | $L_n(0) = 1$ | $1,\; 1 - x,\; \frac{1}{2}(x^2 - 4x + 2),\; \frac{1}{6}(-x^3 + 9x^2 - 18x + 6)$ |

![[sf-05-legendre-chebyshev.webp|560]]
*Legendre polynomials $P_0(x)$ to $P_4(x)$ (left) and Chebyshev polynomials $T_0(x)$ to $T_4(x)$ (right) on $[-1, 1]$, showing $P_n(1) = T_n(1) = 1$ and the equal-ripple $\pm 1$ envelope of $T_n(x)$.*

> [!example] Worked Example 8. Rodrigues' formula and Fourier-Legendre expansion of $x^3$ *(Standard Legendre orthogonality calculation)*
> **(a)** Derive $P_3(x)$ using Rodrigues' formula and verify that $P_3(1) = 1$.
> **(b)** Expand $f(x) = x^3$ as a finite linear combination of Legendre polynomials on $[-1, 1]$.
>
> **Basis.** Rodrigues' formula $P_n(x) = \frac{1}{2^n n!}\frac{d^n}{dx^n}(x^2 - 1)^n$ and orthogonality $\int_{-1}^1 P_m(x) P_n(x)\,dx = \frac{2}{2n+1}\delta_{mn}$.
>
> **Step 1. Apply Rodrigues' formula for $n = 3$.**
> Expand $(x^2 - 1)^3 = x^6 - 3x^4 + 3x^2 - 1$ and differentiate three times:
> $$\frac{d}{dx}(x^6 - 3x^4 + 3x^2 - 1) = 6x^5 - 12x^3 + 6x$$
> $$\frac{d^2}{dx^2}(x^6 - 3x^4 + 3x^2 - 1) = 30x^4 - 36x^2 + 6$$
> $$\frac{d^3}{dx^3}(x^6 - 3x^4 + 3x^2 - 1) = 120x^3 - 72x$$
> Divide by $2^3 \cdot 3! = 8 \cdot 6 = 48$:
> $$P_3(x) = \frac{120x^3 - 72x}{48} = \frac{5x^3 - 3x}{2}$$
> Check normalization: $P_3(1) = \frac{5(1) - 3(1)}{2} = 1$.
>
> **Step 2. Compute the Fourier-Legendre coefficients of $f(x) = x^3$.**
> Because $x^3$ is a degree-3 odd polynomial, $c_n = 0$ for $n > 3$ and for all even $n$ ($c_0 = c_2 = 0$). Only $c_1$ and $c_3$ can be nonzero:
> $$c_1 = \frac{2(1) + 1}{2} \int_{-1}^{1} x^3 \cdot x\,dx = \frac{3}{2} \left[\frac{x^5}{5}\right]_{-1}^{1} = \frac{3}{2} \cdot \frac{2}{5} = \frac{3}{5}$$
> $$c_3 = \frac{2(3) + 1}{2} \int_{-1}^{1} x^3 \cdot \frac{5x^3 - 3x}{2}\,dx = \frac{7}{4} \int_{-1}^{1} (5x^6 - 3x^4)\,dx = \frac{7}{4} \cdot 2 \left(\frac{5}{7} - \frac{3}{5}\right) = \frac{7}{2} \cdot \frac{4}{35} = \frac{2}{5}$$
>
> **Step 3. Verify algebraically.**
> $$\frac{3}{5} P_1(x) + \frac{2}{5} P_3(x) = \frac{3}{5} x + \frac{2}{5}\left(\frac{5x^3 - 3x}{2}\right) = \frac{3}{5} x + x^3 - \frac{3}{5} x = x^3$$
>
> > [!success] Answer
> > **(a)** $P_3(x) = \dfrac{1}{2}(5x^3 - 3x)$, with $P_3(1) = 1$.
> > **(b)** $x^3 = \dfrac{3}{5} P_1(x) + \dfrac{2}{5} P_3(x)$.

> [!example] Worked Example 9. Chebyshev $T_4(x)$ and Laguerre $L_3(x)$ from recurrences *(Kohler & Johnson Sec. 8.2 Ex. 3, pp. 531-532; Sec. 8.5 Ex. 19, p. 559)*
> **(a)** Using the Chebyshev recurrence relation $a_{k+2} = \dfrac{k^2 - \mu^2}{(k+1)(k+2)} a_k$ with $\mu = 4$, construct the normalized Chebyshev polynomial $T_4(x)$.
> **(b)** Using the method of Frobenius at $x = 0$ on Laguerre's equation $x y'' + (1 - x) y' + 3 y = 0$, construct the normalized Laguerre polynomial $L_3(x)$ with $L_3(0) = 1$.
>
> **Basis.** Set $a_0$ so that $T_4(1) = 1$ for Chebyshev and $L_3(0) = 1$ for Laguerre.
>
> **Step 1. Compute $T_4(x)$ for $\mu = 4$ (even chain).**
> - $k = 0$: $a_2 = \dfrac{0^2 - 16}{(1)(2)} a_0 = -8 a_0$.
> - $k = 2$: $a_4 = \dfrac{2^2 - 16}{(3)(4)} a_2 = \dfrac{-12}{12}(-8 a_0) = 8 a_0$.
> - $k = 4$: $a_6 = \dfrac{4^2 - 16}{(5)(6)} a_4 = 0$, so $a_6 = a_8 = \cdots = 0$.
> Thus $y(x) = a_0(1 - 8x^2 + 8x^4)$. Imposing $T_4(1) = 1$ gives $a_0(1 - 8 + 8) = a_0 = 1$, so:
> $$T_4(x) = 8x^4 - 8x^2 + 1$$
>
> **Step 2. Set up the Frobenius recurrence for Laguerre's equation $x y'' + (1 - x) y' + N y = 0$ ($N = 3$).**
> Dividing by $x$ gives $p(x) = \frac{1 - x}{x}$ ($p_0 = 1$) and $q(x) = \frac{3}{x}$ ($q_0 = 0$). The indicial equation is $r(r - 1) + r = r^2 = 0$ with repeated roots $r_1 = r_2 = 0$. Substituting $y = \sum_{k=0}^\infty a_k x^k$ into $x y'' + (1 - x)y' + 3y = 0$:
> $$\sum_{k=0}^\infty \left[(k + 1)^2 a_{k+1} - (k - 3) a_k\right] x^k = 0 \implies a_{k+1} = \frac{k - 3}{(k + 1)^2} a_k$$
>
> **Step 3. Generate $L_3(x)$ with $a_0 = L_3(0) = 1$.**
> - $k = 0$: $a_1 = \dfrac{-3}{1^2}(1) = -3$.
> - $k = 1$: $a_2 = \dfrac{-2}{2^2}(-3) = \dfrac{3}{2}$.
> - $k = 2$: $a_3 = \dfrac{-1}{3^2}\left(\dfrac{3}{2}\right) = -\dfrac{1}{6}$.
> - $k = 3$: $a_4 = \dfrac{3 - 3}{4^2} a_3 = 0$ and the series terminates.
>
> > [!success] Answer
> > **(a)** $T_4(x) = 8x^4 - 8x^2 + 1$.
> > **(b)** $L_3(x) = 1 - 3x + \dfrac{3}{2} x^2 - \dfrac{1}{6} x^3 = \dfrac{1}{6}(-x^3 + 9x^2 - 18x + 6)$.

---

## 6. Sturm-Liouville boundary value problems and orthogonality

### 6.1 From initial value problems to eigenvalues and self-adjoint form

Why do sines and cosines on $[0, L]$, Legendre polynomials on $[-1, 1]$, Bessel functions on $[0, R]$, and Hermite polynomials on $(-\infty, \infty)$ all satisfy orthogonality integrals with specific weight functions $w(x)$? Every single one of them is a special case of a **Sturm-Liouville boundary value problem**.

In [[Applications of Higher-Order ODEs]] Section 5, Euler column buckling showed that a two-point boundary value problem $y'' + \lambda y = 0$ with $y(0) = 0$ and $y(L) = 0$ admits nontrivial solutions only for discrete **eigenvalues** $\lambda_n = (n\pi/L)^2$, with corresponding **eigenfunctions** $y_n(x) = \sin(n\pi x/L)$. Sturm-Liouville theory generalizes that exact structure to any linear second-order ODE containing a spectral parameter $\lambda$:

> [!info] Sturm-Liouville Differential Equation (Self-Adjoint Form)
> A second-order linear ODE is in **Sturm-Liouville (self-adjoint) form** on an interval $a < x < b$ when written as
> $$\frac{d}{dx}\left[p(x)\frac{dy}{dx}\right] + \left[q(x) + \lambda w(x)\right] y = 0$$
> where $p(x) > 0$ and the **weight function** $w(x) > 0$ on $(a, b)$, $p'(x)$ and $q(x)$ are continuous on $(a, b)$, and $\lambda$ is the eigenvalue parameter.

Any general second-order linear ODE $a_2(x) y'' + a_1(x) y' + [a_0(x) + \lambda b(x)] y = 0$ with $a_2(x) > 0$ can be converted into Sturm-Liouville self-adjoint form by multiplying through by the **Sturm-Liouville integrating factor**:

$$\mu(x) = \frac{1}{a_2(x)} \exp\left(\int \frac{a_1(x)}{a_2(x)}\,dx\right)$$

After multiplying by $\mu(x)$, the first two terms combine into $\frac{d}{dx}[\mu(x) a_2(x) y']$, so $p(x) = \mu(x) a_2(x) = \exp\left(\int \frac{a_1(x)}{a_2(x)}\,dx\right)$ and the weight function is $w(x) = \mu(x) b(x)$.

### 6.2 Regular vs. singular Sturm-Liouville problems and the Orthogonality Theorem

A Sturm-Liouville problem on $[a, b]$ is classified by how $p(x)$ and $w(x)$ behave at the endpoints:

1. **Regular Sturm-Liouville problem:** The interval $[a, b]$ is finite, $p(x) > 0$ and $w(x) > 0$ throughout the *closed* interval $[a, b]$, and $y(x)$ satisfies separated homogeneous boundary conditions at both ends:

$$\alpha_1 y(a) + \alpha_2 y'(a) = 0, \qquad \beta_1 y(b) + \beta_2 y'(b) = 0$$

(where $(\alpha_1, \alpha_2) \ne (0, 0)$ and $(\beta_1, \beta_2) \ne (0, 0)$).
2. **Singular Sturm-Liouville problem:** Either the interval is infinite (Hermite on $(-\infty, \infty)$, Laguerre on $[0, \infty)$), or $p(x)$ vanishes at one or both endpoints (Bessel at $x = 0$, Legendre and Chebyshev at $x = \pm 1$). At any endpoint where $p(x) = 0$, the separated boundary condition is replaced by requiring $y(x)$ and $y'(x)$ to remain **bounded**.

The proof of orthogonality takes three lines via **Lagrange's identity**. Take two eigenfunctions $y_m$ and $y_n$ with distinct eigenvalues $\lambda_m \ne \lambda_n$, multiply the $y_m$ equation by $y_n$ and the $y_n$ equation by $y_m$, subtract, and integrate from $a$ to $b$:

$$(\lambda_m - \lambda_n) \int_a^b y_m(x) y_n(x) w(x)\,dx = \Big[ p(x)\big(y_m(x) y_n'(x) - y_n(x) y_m'(x)\big) \Big]_a^b$$

The right-hand side vanishes automatically under separated homogeneous boundary conditions (regular case) or when $p(x) = 0$ with bounded eigenfunctions (singular case). Dividing by $(\lambda_m - \lambda_n) \ne 0$ proves orthogonality.

> [!info] Fundamental Sturm-Liouville Theorem
> For every regular Sturm-Liouville problem (and the classical singular problems with boundedness conditions):
> 1. **Real eigenvalues:** All eigenvalues $\lambda_1 < \lambda_2 < \lambda_3 < \cdots$ are real, countably infinite, and tend to $+\infty$ as $n \to \infty$.
> 2. **Simple eigenvalues and nodal count:** Each eigenvalue has one linearly independent eigenfunction $y_n(x)$ (up to a constant multiple), and $y_n(x)$ has exactly $n - 1$ zeros inside $(a, b)$.
> 3. **Weighted orthogonality:** Eigenfunctions belonging to distinct eigenvalues ($\lambda_m \ne \lambda_n$) are orthogonal with respect to the weight $w(x)$:
> $$\int_a^b y_m(x) y_n(x) w(x)\,dx = 0, \qquad m \ne n$$
> 4. **Generalized Fourier expansion:** Any piecewise-smooth function $f(x)$ on $(a, b)$ expands as $f(x) = \sum_{n=1}^\infty c_n y_n(x)$ with coefficients
> $$c_n = \frac{\int_a^b f(x) y_n(x) w(x)\,dx}{\int_a^b [y_n(x)]^2 w(x)\,dx}$$

### 6.3 Unifying classical special functions in Sturm-Liouville form

Every special function in Sections 4 and 5 is an eigenfunction of a Sturm-Liouville problem:

| Equation | Self-adjoint form $[p(x)y']' + [q(x) + \lambda w(x)]y = 0$ | $p(x)$ | $w(x)$ | Interval | Eigenvalues $\lambda_n$ |
|---|---|---|---|---|---|
| **Fourier (Regular)** | $y'' + \lambda y = 0$ | $1$ | $1$ | $[0, L]$ | $(n\pi/L)^2$ (Dirichlet) |
| **Bessel (Singular)** | $[x y']' + \left(-\frac{\nu^2}{x} + \lambda x\right) y = 0$ | $x$ | $x$ | $[0, R]$ | $(\alpha_{\nu,n}/R)^2$, $J_\nu(\alpha_{\nu,n})=0$ |
| **Legendre (Singular)** | $[(1-x^2)y']' + \lambda y = 0$ | $1 - x^2$ | $1$ | $[-1, 1]$ | $n(n + 1)$ |
| **Chebyshev (Singular)** | $\left[\sqrt{1-x^2}\,y'\right]' + \frac{\lambda}{\sqrt{1-x^2}} y = 0$ | $\sqrt{1 - x^2}$ | $(1 - x^2)^{-1/2}$ | $[-1, 1]$ | $n^2$ |
| **Hermite (Singular)** | $[e^{-x^2} y']' + \lambda e^{-x^2} y = 0$ | $e^{-x^2}$ | $e^{-x^2}$ | $(-\infty, \infty)$ | $2n$ |
| **Laguerre (Singular)** | $[x e^{-x} y']' + \lambda e^{-x} y = 0$ | $x e^{-x}$ | $e^{-x}$ | $[0, \infty)$ | $n$ |

> [!tip] Quick fact
> For the parametric Bessel problem $[r y']' + (-\frac{\nu^2}{r} + \lambda r)y = 0$ on $[0, R]$ with $y(R) = 0$, the radial modes $J_\nu(\alpha_{\nu,n} r/R)$ are orthogonal with weight $w(r) = r$ (not $1$), and their squared norm is $\int_0^R r [J_\nu(\alpha_{\nu,n} r/R)]^2\,dr = \dfrac{R^2}{2}[J_{\nu+1}(\alpha_{\nu,n})]^2$.

![[sf-06-sturm-liouville-modes.webp|560]]
*First three orthogonal eigenmodes of the regular Sturm-Liouville problem from Worked Example 10 (left, $w(x)=1$) compared with the singular radial Bessel modes $J_0(\alpha_{0,n} r/R)$ (right, $w(r)=r$). Each mode $n$ has $n - 1$ interior zeros.*

> [!example] Worked Example 10. Sturm-Liouville conversion and regular eigenvalue BVP *(Standard Sturm-Liouville problem)*
> **(a)** Convert Chebyshev's equation $(1 - x^2) y'' - x y' + \lambda y = 0$ on $(-1, 1)$ into Sturm-Liouville self-adjoint form and identify $p(x)$ and the weight function $w(x)$.
> **(b)** Find all eigenvalues $\lambda_n$, eigenfunctions $y_n(x)$, and squared norms $\|y_n\|^2 = \int_0^1 [y_n(x)]^2\,dx$ for the regular Sturm-Liouville BVP:
> $$y'' + \lambda y = 0, \qquad y(0) = 0, \quad y'(1) = 0$$
>
> **Basis.** Use the integrating factor $\mu(x) = \frac{1}{a_2(x)} \exp\left(\int \frac{a_1(x)}{a_2(x)}\,dx\right)$ for Part (a), and test $\lambda < 0$, $\lambda = 0$, $\lambda > 0$ for Part (b).
>
> **Step 1. Convert Chebyshev's equation to self-adjoint form.**
> Here $a_2(x) = 1 - x^2$, $a_1(x) = -x$, $a_0(x) = 0$, and $b(x) = 1$. Compute the exponential integral:
> $$\int \frac{a_1(x)}{a_2(x)}\,dx = \int \frac{-x}{1 - x^2}\,dx = \frac{1}{2}\ln(1 - x^2) = \ln\sqrt{1 - x^2}$$
> Therefore:
> $$p(x) = \exp\left(\ln\sqrt{1 - x^2}\right) = \sqrt{1 - x^2}, \qquad \mu(x) = \frac{\sqrt{1 - x^2}}{1 - x^2} = \frac{1}{\sqrt{1 - x^2}}$$
> Multiplying the ODE by $\mu(x)$ yields the self-adjoint form:
> $$\frac{d}{dx}\left[\sqrt{1 - x^2}\,y'\right] + \frac{\lambda}{\sqrt{1 - x^2}}\,y = 0$$
> Thus $p(x) = \sqrt{1 - x^2}$ and $w(x) = (1 - x^2)^{-1/2}$.
>
> **Step 2. Test $\lambda \le 0$ for the regular BVP $y'' + \lambda y = 0$, $y(0) = 0$, $y'(1) = 0$.**
> - If $\lambda = 0$: $y(x) = c_1 + c_2 x$. Then $y(0) = 0 \implies c_1 = 0$, and $y'(1) = c_2 = 0$ (trivial only).
> - If $\lambda = -\mu^2 < 0$ ($\mu > 0$): $y(x) = c_1 \cosh(\mu x) + c_2 \sinh(\mu x)$. Then $y(0) = c_1 = 0$, and $y'(1) = c_2 \mu \cosh(\mu) = 0 \implies c_2 = 0$ since $\cosh(\mu) \ge 1$ (trivial only).
>
> **Step 3. Solve $\lambda = \mu^2 > 0$ ($\mu > 0$).**
> The general solution is $y(x) = c_1 \cos(\mu x) + c_2 \sin(\mu x)$.
> - $y(0) = 0 \implies c_1 = 0$ so $y(x) = c_2 \sin(\mu x)$ and $y'(x) = c_2 \mu \cos(\mu x)$.
> - $y'(1) = 0 \implies c_2 \mu \cos(\mu) = 0$. For nontrivial solutions ($c_2 \ne 0$), $\cos(\mu) = 0$:
> $$\mu_n = \frac{(2n - 1)\pi}{2}, \qquad \lambda_n = \mu_n^2 = \left[\frac{(2n - 1)\pi}{2}\right]^2, \qquad n = 1, 2, 3, \dots$$
> Numerically, $\lambda_1 = \frac{\pi^2}{4} \approx 2.4674$, $\lambda_2 = \frac{9\pi^2}{4} \approx 22.2066$, and $\lambda_3 = \frac{25\pi^2}{4} \approx 61.6850$.
>
> **Step 4. Compute the squared norm $\|y_n\|^2$ (weight $w(x) = 1$).**
> $$\|y_n\|^2 = \int_0^1 \sin^2(\mu_n x)\,dx = \frac{1}{2} \int_0^1 \left[1 - \cos(2\mu_n x)\right]\,dx = \frac{1}{2}\left[x - \frac{\sin(2\mu_n x)}{2\mu_n}\right]_0^1 = \frac{1}{2}$$
> (Since $2\mu_n = (2n - 1)\pi$, $\sin((2n - 1)\pi) = 0$.)
>
> > [!success] Answer
> > **(a)** Self-adjoint form: $\dfrac{d}{dx}\left[\sqrt{1 - x^2}\,y'\right] + \dfrac{\lambda}{\sqrt{1 - x^2}}\,y = 0$, with $p(x) = \sqrt{1 - x^2}$ and weight $w(x) = (1 - x^2)^{-1/2}$.
> > **(b)** Eigenvalues $\lambda_n = \left[\dfrac{(2n - 1)\pi}{2}\right]^2$, eigenfunctions $y_n(x) = \sin\left[\dfrac{(2n - 1)\pi x}{2}\right]$ ($n = 1, 2, 3, \dots$), and squared norm $\|y_n\|^2 = \dfrac{1}{2}$.

---

## 7. Self-checks

> [!question]- 1. For $(x^2 + 4)y'' + x y' + y = 0$, what is the guaranteed minimum radius of convergence $R$ of a power series solution centered at $x_0 = 1$, even though $x^2 + 4$ never vanishes for any real $x$?
> > [!success]- Answer
> > Dividing by $x^2 + 4$ gives rational functions $p(x) = \frac{x}{x^2 + 4}$ and $q(x) = \frac{1}{x^2 + 4}$, whose complex poles sit at $x = \pm 2i$. The distance in the complex plane from $x_0 = 1$ to $\pm 2i$ is $|1 - (\pm 2i)| = \sqrt{1^2 + 2^2} = \sqrt{5} \approx 2.236$. Therefore $R \ge \sqrt{5}$.

> [!question]- 2. Is $x = 0$ a regular or irregular singular point of $x^3 y'' + x y' + y = 0$?
> > [!success]- Answer
> > Irregular singular point. In monic form, $p(x) = \frac{1}{x^2}$ and $q(x) = \frac{1}{x^3}$. Then $x p(x) = \frac{1}{x}$ and $x^2 q(x) = \frac{1}{x}$ both blow up at $x = 0$ and fail to be analytic there.

> [!question]- 3. Does the general solution of Bessel's equation of order $\nu = \frac{1}{3}$, namely $x^2 y'' + x y' + (x^2 - \frac{1}{9})y = 0$, contain a logarithmic $\ln x$ term near $x = 0^+$?
> > [!success]- Answer
> > No. The indicial equation is $r^2 - \frac{1}{9} = 0$ with roots $r_1 = \frac{1}{3}$ and $r_2 = -\frac{1}{3}$. Their difference is $r_1 - r_2 = \frac{2}{3} \notin \mathbb{Z}$ (Frobenius Case 1), so $y(x) = c_1 J_{1/3}(x) + c_2 J_{-1/3}(x)$ has two pure Frobenius series and no logarithm.

> [!question]- 4. Why does a solid cylindrical rod with radial heat conduction discard $Y_0(\lambda r)$ (or $K_0(mr)$), whereas a hollow annular fin between $r_1 > 0$ and $r_2 > r_1$ keeps both $I_0(mr)$ and $K_0(mr)$?
> > [!success]- Answer
> > Both $Y_0(z)$ and $K_0(z)$ diverge logarithmically as $z \to 0^+$. A solid cylinder includes $r = 0$, where temperature must stay finite; the coefficient of $Y_0$ or $K_0$ must be zero. An annular fin sits on $0 < r_1 \le r \le r_2$, excluding the singularity $r = 0$, so both functions are finite and needed to satisfy the two boundary conditions at $r_1$ and $r_2$.

> [!question]- 5. Without integrating by hand, what are the values of $\int_{-1}^{1} P_2(x) P_4(x)\,dx$ and $\int_{-1}^{1} [P_2(x)]^2\,dx$?
> > [!success]- Answer
> > By Legendre orthogonality on $[-1, 1]$ with $w(x) = 1$: $\int_{-1}^{1} P_2(x) P_4(x)\,dx = 0$ (distinct degrees $2 \ne 4$), and $\int_{-1}^{1} [P_2(x)]^2\,dx = \dfrac{2}{2(2) + 1} = \dfrac{2}{5}$.

> [!question]- 6. What weight function $w(x)$ makes the Hermite polynomials $H_n(x)$ (solutions of $y'' - 2x y' + 2n y = 0$) orthogonal on $(-\infty, \infty)$?
> > [!success]- Answer
> > $w(x) = e^{-x^2}$. Here $a_2(x) = 1$, $a_1(x) = -2x$, and $b(x) = 1$, so the Sturm-Liouville integrating factor is $\mu(x) = \exp\left(\int (-2x)\,dx\right) = e^{-x^2}$ and the self-adjoint equation is $[e^{-x^2} y']' + 2n e^{-x^2} y = 0$.

> [!question]- 7. Why can a Legendre polynomial $P_n(x)$ converge on all of $(-\infty, \infty)$ even though Legendre's equation has singular points at $x = \pm 1$?
> > [!success]- Answer
> > Theorem 8.1 guarantees convergence on *at least* $|x| < 1$ (a lower bound). When $\alpha = n$ is a non-negative integer, the recurrence relation terminates after finitely many terms; the resulting finite-degree polynomial is analytic everywhere ($R = \infty$). The second linearly independent solution $Q_n(x)$ still blows up logarithmically at $x = \pm 1$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Point classification and radius of convergence lower bound
- **Spot it:** Given $a_2(x)y'' + a_1(x)y' + a_0(x)y = 0$ and a center $x_0$, asked to classify $x_0$ (ordinary, regular singular, irregular singular) or find the guaranteed radius $R$.
- **3-Minute Steps:**
  1. Divide by $a_2(x)$ to write $p(x) = a_1/a_2$ and $q(x) = a_0/a_2$ in lowest terms.
  2. Find all real **and complex** zeros of the denominators of $p(x)$ and $q(x)$ (plus any non-analytic fractional powers or trig asymptotes).
  3. If $x_0$ is not among them, $x_0$ is **ordinary**, and $R \ge \min(|x_0 - z_j|)$ over all complex singularities $z_j$.
  4. If $x_0$ is singular, test whether $(x - x_0)p(x)$ and $(x - x_0)^2 q(x)$ are analytic at $x_0$ (for rational functions, check both limits are finite). Both analytic $\implies$ **regular singular**; otherwise **irregular singular**.
- **Traps & conventions:** Never forget complex conjugate roots of $x^2 + k^2 = 0$; never skip dividing by $a_2(x)$.
- **Sanity check:** For $a_2(x) = x^2 + c^2$ centered at $x_0 = 0$, $R = |c|$.

### Pattern 2: Power series recurrence near an ordinary point
- **Spot it:** "Find the recurrence relation / first three nonzero terms of $y_1, y_2$ about $x_0$."
- **3-Minute Steps:**
  1. If $x_0 \ne 0$, substitute $u = x - x_0$ first so every polynomial coefficient is in powers of $u$.
  2. Substitute $y = \sum a_n u^n$, $y' = \sum n a_n u^{n-1}$, $y'' = \sum n(n-1) a_n u^{n-2}$, and multiply coefficients inside.
  3. Shift each sum so the exponent is $u^k$; peel off any low-order terms ($k = 0, 1$) to match starting indices.
  4. Equate the coefficient of $u^k$ to zero, solve for the highest-index coefficient $a_{k+2}$, and generate $y_1$ ($a_0 = 1, a_1 = 0$) and $y_2$ ($a_0 = 0, a_1 = 1$).
- **Traps & conventions:** Check Theorem 8.2 parity ($p$ odd, $q$ even $\implies$ even/odd chains) as an immediate algebra check.
- **Sanity check:** $y_1(x_0) = 1, y_1'(x_0) = 0$ and $y_2(x_0) = 0, y_2'(x_0) = 1$.

### Pattern 3: Frobenius indicial equation and second-solution structure
- **Spot it:** Regular singular point at $x_0 = 0$; asked for indicial roots, whether $\ln x$ appears, or first terms of $y_1$.
- **3-Minute Steps:**
  1. Compute $p_0 = \lim_{x \to 0} x p(x)$ and $q_0 = \lim_{x \to 0} x^2 q(x)$.
  2. Solve $r^2 + (p_0 - 1)r + q_0 = 0$ and order $r_1 \ge r_2$.
  3. Classify by $r_1 - r_2$: not an integer $\implies$ two Frobenius series (no $\ln x$); $r_1 = r_2 \implies$ mandatory $y_1 \ln x$; positive integer $N \implies$ $C y_1 \ln x$ where $C$ may be $0$ (check if $r = r_2$ hits $0 \cdot b_N = 0$ or $0 \cdot b_N \ne 0$).
  4. Always compute $y_1(x)$ from the **larger** root $r_1$ first.
- **Traps & conventions:** Do not confuse $r(r - 1) + p_0 r + q_0 = 0$ with $r^2 + p_0 r + q_0 = 0$ (missing the $-r$ term from $r(r - 1)$).
- **Sanity check:** For Bessel's equation ($p_0 = 1, q_0 = -\nu^2$), $r^2 + (1 - 1)r - \nu^2 = r^2 - \nu^2 = 0 \implies r = \pm \nu$.

### Pattern 4: Identifying and scaling Bessel, Modified Bessel, and Legendre ODEs
- **Spot it:** Equation resembles $x^2 y'' + x y' + (\alpha^2 x^2 - \nu^2)y = 0$, $x^2 y'' + x y' - (\alpha^2 x^2 + \nu^2)y = 0$, or $(1 - x^2)y'' - 2x y' + n(n+1)y = 0$.
- **3-Minute Steps:**
  1. Read off the scaling factor $\alpha$ from $\pm \alpha^2 x^2$ and order $\nu = \sqrt{\nu^2}$.
  2. Plus sign ($+\alpha^2 x^2$) $\implies$ $c_1 J_\nu(\alpha x) + c_2 Y_\nu(\alpha x)$ (or $J_{-\nu}$ if $\nu \notin \mathbb{Z}$).
  3. Minus sign ($-\alpha^2 x^2$) $\implies$ $c_1 I_\nu(\alpha x) + c_2 K_\nu(\alpha x)$.
  4. For Legendre polynomials, use $P_0 = 1, P_1 = x$ and Bonnet's recurrence $(n+1)P_{n+1} = (2n+1)x P_n - n P_{n-1}$, or Rodrigues' formula.
- **Traps & conventions:** Recall $J_0'(x) = -J_1(x)$ (negative) and $K_0'(x) = -K_1(x)$ (negative), whereas $I_0'(x) = +I_1(x)$ (positive).
- **Sanity check:** Always check $P_n(1) = 1$ and $T_n(1) = 1$ after computing any Legendre or Chebyshev polynomial.

### Pattern 5: Converting an ODE to Sturm-Liouville form and finding $w(x)$
- **Spot it:** Given $a_2(x)y'' + a_1(x)y' + [a_0(x) + \lambda b(x)]y = 0$, asked for self-adjoint form or orthogonality weight $w(x)$.
- **3-Minute Steps:**
  1. Compute $p(x) = \exp\left(\int \frac{a_1(x)}{a_2(x)}\,dx\right)$.
  2. Compute integrating factor $\mu(x) = p(x) / a_2(x)$.
  3. Read off the weight function $w(x) = \mu(x) b(x)$ and self-adjoint form $[p(x)y']' + [\mu(x)a_0(x) + \lambda w(x)]y = 0$.
- **Traps & conventions:** Do not forget the $1/a_2(x)$ factor in $\mu(x)$ when computing $w(x) = \mu(x) b(x)$.
- **Sanity check:** Expand $[p(x)y']' = p(x)y'' + p'(x)y'$ and verify $p'(x)/p(x) = a_1(x)/a_2(x)$.

---

## Appendix A. Formula sheet

### Classification, ordinary points, and Frobenius method

| Relation | Formula | Notes / Scope |
|---|---|---|
| Standard monic ODE | $y'' + p(x)y' + q(x)y = 0$ | Divide by $a_2(x)$ first |
| Ordinary point condition | $p(x)$ and $q(x)$ both analytic at $x_0$ | Guaranteed $R \ge \min(R_p, R_q)$ |
| Regular singular point condition | $(x - x_0)p(x)$ and $(x - x_0)^2 q(x)$ analytic at $x_0$ | $p_0 = \lim (x-x_0)p(x)$, $q_0 = \lim (x-x_0)^2 q(x)$ |
| Frobenius ansatz ($x > 0$) | $y(x) = \sum_{n=0}^\infty a_n x^{r+n}$, $a_0 \ne 0$ | Replace $x$ by $x - x_0$ if $x_0 \ne 0$ |
| Indicial equation | $F(r) = r(r - 1) + p_0 r + q_0 = 0$ | Order roots $\text{Re}(r_1) \ge \text{Re}(r_2)$ |
| Case 1 ($r_1 - r_2 \notin \mathbb{Z}$) | $y_1 = x^{r_1}\sum a_n x^n$, $y_2 = x^{r_2}\sum b_n x^n$ | No logarithmic term |
| Case 2 ($r_1 = r_2$) | $y_2 = y_1(x)\ln x + x^{r_1}\sum_{n=1}^\infty c_n x^n$ | Logarithmic term always present |
| Case 3 ($r_1 - r_2 = N \in \mathbb{Z}^+$) | $y_2 = C y_1(x)\ln x + x^{r_2}\sum_{n=0}^\infty d_n x^n$ | $C$ may be $0$ or nonzero |

### Gamma function and Bessel functions

| Relation | Formula | Notes / Scope |
|---|---|---|
| Gamma definition | $\Gamma(z) = \int_0^\infty t^{z-1} e^{-t}\,dt$ | $z > 0$; $\Gamma(n+1) = n!$ |
| Gamma recursion & values | $\Gamma(z+1) = z\Gamma(z)$, $\Gamma(1/2) = \sqrt{\pi}$ | $\Gamma(z)\Gamma(1-z) = \pi / \sin(\pi z)$ |
| Bessel ODE (parametric) | $x^2 y'' + x y' + (\alpha^2 x^2 - \nu^2)y = 0$ | $y = c_1 J_\nu(\alpha x) + c_2 Y_\nu(\alpha x)$ |
| Bessel function $J_\nu(x)$ | $J_\nu(x) = \sum_{k=0}^\infty \dfrac{(-1)^k}{k!\,\Gamma(k+\nu+1)}\left(\dfrac{x}{2}\right)^{2k+\nu}$ | $J_{-n}(x) = (-1)^n J_n(x)$ for $n \in \mathbb{Z}$ |
| Half-integer Bessel | $J_{1/2}(x) = \sqrt{\dfrac{2}{\pi x}}\sin x$, $J_{-1/2}(x) = \sqrt{\dfrac{2}{\pi x}}\cos x$ | Elementary closed forms |
| Bessel derivative identities | $[x^\nu J_\nu]' = x^\nu J_{\nu-1}$, $[x^{-\nu} J_\nu]' = -x^{-\nu} J_{\nu+1}$ | $J_0'(x) = -J_1(x)$ |
| Bessel recurrence identities | $J_{\nu-1} + J_{\nu+1} = \dfrac{2\nu}{x}J_\nu$, $J_{\nu-1} - J_{\nu+1} = 2J_\nu'$ | Also holds for $Y_\nu$ |
| Modified Bessel ODE | $x^2 y'' + x y' - (\alpha^2 x^2 + \nu^2)y = 0$ | $y = c_1 I_\nu(\alpha x) + c_2 K_\nu(\alpha x)$ |
| Modified Bessel derivatives | $I_0'(x) = I_1(x)$, $K_0'(x) = -K_1(x)$ | Non-oscillatory; $I_0$ grows, $K_0$ decays |

### Orthogonal polynomials and Sturm-Liouville theory

| Relation | Formula | Notes / Scope |
|---|---|---|
| Legendre ODE & Rodrigues | $(1-x^2)y'' - 2xy' + n(n+1)y = 0$, $P_n(x) = \dfrac{1}{2^n n!}\dfrac{d^n}{dx^n}(x^2-1)^n$ | $P_n(1) = 1$, $P_n(-1) = (-1)^n$ |
| Bonnet's recurrence | $(n+1)P_{n+1}(x) = (2n+1)x P_n(x) - n P_{n-1}(x)$ | $P_0 = 1$, $P_1 = x$ |
| Legendre orthogonality | $\int_{-1}^{1} P_m(x) P_n(x)\,dx = \dfrac{2}{2n+1}\delta_{mn}$ | Weight $w(x) = 1$ |
| Chebyshev polynomial | $(1-x^2)y'' - xy' + n^2 y = 0$, $T_n(x) = \cos(n\arccos x)$ | Weight $(1-x^2)^{-1/2}$ on $[-1,1]$ |
| Sturm-Liouville form | $[p(x)y']' + [q(x) + \lambda w(x)]y = 0$ | $p(x) > 0, w(x) > 0$ on $(a, b)$ |
| SL integrating factor | $\mu(x) = \dfrac{1}{a_2(x)}\exp\left(\int \dfrac{a_1(x)}{a_2(x)}\,dx\right)$ | $p = \mu a_2$, $w = \mu b$ |
| Weighted orthogonality | $\int_a^b y_m(x) y_n(x) w(x)\,dx = 0$ ($\lambda_m \ne \lambda_n$) | $c_n = \dfrac{\int_a^b f y_n w\,dx}{\int_a^b y_n^2 w\,dx}$ |

---

## Appendix B. Board traps

1. **Skipping monic normalization before classifying points.** Testing $a_1(x)$ and $a_0(x)$ instead of $p(x) = a_1/a_2$ and $q(x) = a_0/a_2$ misses every singularity caused by zeros of $a_2(x)$.
2. **Ignoring complex singularities when computing $R$.** For $(x^2 + 4)y'' + y = 0$ about $x_0 = 0$, the denominator never vanishes on $\mathbb{R}$, yet the complex poles at $\pm 2i$ restrict convergence to $|x| < 2$.
3. **Treating the limit test as sufficient for non-rational coefficients.** At $x = 0$, $x^2 \cdot x^{5/3} = x^{11/3} \to 0$, but $x^{11/3}$ is still non-analytic at $x = 0$, so $x = 0$ is an irregular singular point.
4. **Assuming Theorem 8.1 gives the exact radius of convergence.** Theorem 8.1 gives a lower bound; polynomial solutions (Legendre $P_n$, Chebyshev $T_n$) converge on all of $\mathbb{R}$ even though the ODE has singular points at $x = \pm 1$.
5. **Forgetting to shift polynomial coefficients when $x_0 \ne 0$.** Expanding about $x_0 = 1$ requires rewriting coefficients like $x$ as $(x - 1) + 1 = u + 1$ before multiplying into $\sum a_n u^n$.
6. **Dropping the $-r$ term in the indicial equation.** The indicial equation is $r(r - 1) + p_0 r + q_0 = r^2 + (p_0 - 1)r + q_0 = 0$, not $r^2 + p_0 r + q_0 = 0$.
7. **Assuming Case 3 ($r_1 - r_2 = N \in \mathbb{Z}^+$) always requires a logarithm.** When $C = 0$ (as in Bessel $\nu = 1/2$), no $\ln x$ term appears and the smaller root $r_2$ generates both solutions.
8. **Using $J_n$ and $J_{-n}$ as a general solution for integer order $n$.** For integers, $J_{-n}(x) = (-1)^n J_n(x)$ is linearly dependent; you must pair $J_n(x)$ with $Y_n(x)$.
9. **Sign error on $I_0'(x)$ versus $J_0'(x)$ and $K_0'(x)$.** Remember $J_0'(x) = -J_1(x)$ and $K_0'(x) = -K_1(x)$ carry minus signs, while $I_0'(x) = +I_1(x)$ is positive.
10. **Dropping the $1/a_2(x)$ factor in the Sturm-Liouville weight function.** Writing $p(x) = \exp(\int a_1/a_2\,dx)$ is right, but the weight is $w(x) = \frac{p(x)}{a_2(x)} b(x)$, not $p(x) b(x)$.
11. **Forgetting the weight $w(r) = r$ in Bessel orthogonality.** Radial modes $J_0(\alpha_{0,n} r/R)$ are orthogonal with respect to $r\,dr$, not $dr$.
12. **Leaving $Y_\nu$ or $K_\nu$ inside a solid-centerline domain.** Whenever $r = 0$ is part of the physical region, boundedness requires setting the singular-solution constant to zero.

---

## Appendix C. Source index

### Kohler and Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed.)

| Section / Book pages | PDF pages | Coverage in this pack |
|---|---|---|
| Sec. 8.1 (pp. 515-526) | 532-543 | Section 1.1-1.2 (power series operations, index shifting, identity principle) |
| Sec. 8.2 (pp. 527-535) | 544-552 | Section 1.3 (ordinary/singular points, Theorems 8.1-8.2, WE 1); Section 2 (WE 2-3); Section 5.1 & 5.3 (Legendre Ex. 28, Chebyshev Ex. 3, WE 9) |
| Sec. 8.3 (pp. 536-541) | 553-558 | Cross-referenced to [[Higher-Order Linear ODEs]] Section 6.1 (Cauchy-Euler prototype for Frobenius) |
| Sec. 8.4 (pp. 542-549) | 559-566 | Section 3.1-3.2 (regular vs. irregular singular points, Frobenius ansatz, indicial equation, WE 4-5) |
| Sec. 8.5 (pp. 550-560) | 567-577 | Section 3.3 (three Frobenius cases); Section 4.2-4.3 (Bessel $J_0, Y_0, J_{\pm 1/2}, J_M, Y_M$, WE 6); Section 5.3 (Laguerre Ex. 19, WE 9) |
| Ch. 8 Projects 1-2 (pp. 561-564) | 578-581 | Section 4.2 context (cylindrical heat conduction and separation of variables) |

### Capote and Mandawe, *Engineering Mathematics & Sciences*

| Chapter / Book pages | PDF pages | Coverage in this pack |
|---|---|---|
| Ch. 10 (pp. 262-263) | 142-143 | Section 4.1 (Gamma function definition, recursion, negative arguments, reflection formula, WE 6) |

### Figure inventory

| Figure file | Section | Content / Data basis |
|---|---|---|
| `sf-01-ordinary-singular-convergence.webp` | Section 1.3 | Complex-plane singularities and convergence disk for Worked Example 1 (Kohler & Johnson Sec. 8.2 Fig. 8.1) + classification flowchart |
| `sf-02-airy-series-convergence.webp` | Section 2.2 | Exact Airy basis solutions $y_1(x), y_2(x)$ vs. 3-, 6-, and 12-term truncated Maclaurin series (Worked Example 2) |
| `sf-03-frobenius-cases.webp` | Section 3.3 | Frobenius Case 1 solutions from Worked Example 5 ($r_1 = 1, r_2 = 1/2$) vs. Case 2 ($J_0, Y_0$) and Case 3 ($J_{-1/2}$) singular behavior |
| `sf-04-bessel-functions.webp` | Section 4.3 | Bessel functions $J_0, J_1, J_2, Y_0, Y_1$ with asymptotic envelope $\pm\sqrt{2/(\pi x)}$, plus modified Bessel functions $I_0, I_1, K_0, K_1$ |
| `sf-05-legendre-chebyshev.webp` | Section 5.3 | Legendre polynomials $P_0$ to $P_4$ and equal-ripple Chebyshev polynomials $T_0$ to $T_4$ on $[-1, 1]$ |
| `sf-06-sturm-liouville-modes.webp` | Section 6.3 | Regular Sturm-Liouville modes $\sin((2n-1)\pi x/2)$ (Worked Example 10) vs. singular radial Bessel modes $J_0(\alpha_{0,n} r/R)$ |

[^ex1c-note]: Kohler and Johnson (Sec. 8.4, Ex. 1(c), p. 544) test only $x = 0$ and $x = 1$ in their solution, omitting the singular point $x = -1$ where $\cos(\pi x/2)$ also vanishes inside $(-2, 2)$. At $x = -1$, $(x+1)p(x) \to 1/\pi$ and $(x+1)^2 q(x)$ is analytic; therefore $x = -1$ is a regular singular point.
