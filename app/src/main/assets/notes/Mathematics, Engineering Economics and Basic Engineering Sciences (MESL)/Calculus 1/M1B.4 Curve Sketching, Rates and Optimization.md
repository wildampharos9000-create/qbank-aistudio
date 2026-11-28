---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Calculus 1
semester: 1st Year - 1st Semester
topic: "Differential calculus"
subtopic: ["Maxima, minima & applications"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 7 Differential Calculus (book pp. 179-194: maxima and minima, critical points, inflection points, time-rates, optimization relations)"
  - "DAY 10 Differential Calculus 1, Lecture Problems (problems 18-20, 23-27)"
  - "DAY 10 Differential Calculus 1, Take-Home Problems (problems 7, 17, 21-22, 32, 45-46, 55, 67, 82, 95, 97)"
  - "DAY 11 Differential Calculus 2, Lecture Problems (problems 4-25, 30-32)"
  - "DAY 11 Differential Calculus 2, Take-Home Problems (problems 3-5, 7-14, 16, 18-23, 26, 28-31, 35-36, 38-40, 42-43, 45, 48-56, 59, 61-66, 71-72, 74-75, 77-82, 85-89, 91-94, 96-100)"
tags:
  - Differential-calculus
  - Curve-sketching
  - Related-rates
  - Optimization
  - Maxima-minima
---

# Curve sketching, rates, and optimization

> [!abstract] Overview
> - **Section 1 (Critical numbers, extrema, and derivative tests):** critical numbers, local vs. absolute extrema, the Closed Interval Method, the First Derivative Test for monotonicity and local extrema, concavity, points of inflection, and the Second Derivative Test with its failure cases.
> - **Section 2 (Complete curve sketching):** the seven-step tracing procedure combining domain, intercepts, symmetry, vertical/horizontal/slant asymptotes, and derivative sign charts for rational and transcendental curves.
> - **Section 3 (Related rates):** implicit time differentiation for geometric expansion, cylindrical and conical fluid flow, similar-triangle shadows, Pythagorean kinematics, and angular rates.
> - **Section 4 (Optimization):** elimination by substitution and by comparison, endpoint checks, Capote and Mandawe optimization proportions, inscribed geometry, minimum-cost and maximum-profit models, beam strength, shortest distance, and minimum-path reflection problems.
> - **Worked examples and review tools:** 10 multi-part worked examples, 7 folded self-checks, the 3-Minute Solving Guide, Appendix A (formula sheet), Appendix B (board traps), and Appendix C (source index). Differentials, Newton-Raphson, and L'Hôpital's rule belong to Calculus 1 Pack 5; partial differentiation belongs to Pack 6.

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 7 (book pp. 179–194, cited as Capote & Mandawe p. NN); DAY 10 *Differential Calculus 1* Lecture and Take-Home Problems; and DAY 11 *Differential Calculus 2* Lecture and Take-Home Problems (cited by day and problem number). Sections 1.2, 2, 3.3–3.4, and 4.3 supply standard first-calculus-course theory and derivations where the Philippine reviewer prints only formulas or short examples.

**How to read this pack.** Sections 1 and 2 establish how the signs of $f'(x)$ and $f''(x)$ determine the complete geometry of a graph. Section 3 applies the chain rule with respect to time $t$ to coupled physical rates. Section 4 carries the heaviest board problem load and connects general calculus setup to verified shortcut proportions. Use the 3-Minute Solving Guide before Appendix A when drilling timed problems.

**Assumed background.** Infinite limits and horizontal/vertical/slant asymptotes ([[M1B.1 Limits and Continuity]]); explicit, implicit, and chain-rule differentiation and higher-order derivatives ([[M1B.2 Differentiation Fundamentals and Techniques]]); Extreme Value Theorem and Fermat's Theorem on stationary points ([[M1B.3 Differential Geometry of Plane Curves and Foundational Theorems]]).

---

## 1. Critical numbers, extrema, and derivative tests

### 1.1 Critical numbers, local extrema, and global extrema

By Fermat's Theorem from [[M1B.3 Differential Geometry of Plane Curves and Foundational Theorems]], an interior local extremum of $f$ can occur only where $f'(c) = 0$ or where $f'(c)$ fails to exist. Grouping those candidates defines the **critical numbers** of $f$.

> [!info] Critical number and extrema
> A number $c$ in the **domain** of $f$ is a **critical number** (or critical value of $x$) of $f$ if either:
> $$f'(c) = 0 \qquad \text{or} \qquad f'(c) \text{ does not exist}$$
> The corresponding point $(c, f(c))$ is a **critical point**.
>
> - **Local (relative) maximum:** $f(c) \ge f(x)$ for all $x$ in some open interval containing $c$.
> - **Local (relative) minimum:** $f(c) \le f(x)$ for all $x$ in some open interval containing $c$.
> - **Absolute (global) maximum on $D$:** $f(c) \ge f(x)$ for all $x \in D$.
> - **Absolute (global) minimum on $D$:** $f(c) \le f(x)$ for all $x \in D$.

> [!tip] Quick fact
> - **Domain check first:** a point where $f(x)$ itself is undefined (such as $x = 0$ for $y = x + 1/x$) is **not** a critical number, even though $f'(x)$ is also undefined there.
> - **Closed Interval Method (EVT):** if $f$ is continuous on a closed interval $[a, b]$, its absolute maximum and absolute minimum must occur either at an interior critical number $c \in (a, b)$ or at an endpoint $x = a$ or $x = b$.

To find the absolute extrema of a continuous function $f$ on $[a, b]$:
1. Find all critical numbers $c$ of $f$ inside $(a, b)$.
2. Evaluate $f(c)$ at every interior critical number and evaluate $f(a)$ and $f(b)$ at the endpoints.
3. The largest value is the absolute maximum; the smallest value is the absolute minimum.

When an interval is unbounded (for example, $x \ge 1$ in DAY 10 Take-Home #46) or open, an absolute extremum need not exist, so you must test monotonicity or asymptotic limits instead of relying on endpoints alone.

### 1.2 First Derivative Test and monotonicity

By the Mean Value Theorem ([[M1B.3 Differential Geometry of Plane Curves and Foundational Theorems]]), the sign of $f'(x)$ controls whether the curve rises or falls:
- If $f'(x) > 0$ on an open interval $I$, then $f$ is **strictly increasing** on $I$ *(DAY 10 Lecture #19)*.
- If $f'(x) < 0$ on an open interval $I$, then $f$ is **strictly decreasing** on $I$ *(DAY 10 Lecture #18)*.
- If $f'(c) = 0$, the curve has a horizontal tangent at $x = c$ *(DAY 10 Lecture #20)*.

> [!info] First Derivative Test
> Suppose $c$ is a critical number of a continuous function $f$ (so $f'(c) = 0$ or $f'(c)$ does not exist, while $f$ is continuous at $c$):
> 1. If $f'(x)$ changes sign from **positive to negative** ($+ \to -$) as $x$ increases through $c$, then $f(c)$ is a **local maximum**.
> 2. If $f'(x)$ changes sign from **negative to positive** ($- \to +$) as $x$ increases through $c$, then $f(c)$ is a **local minimum**.
> 3. If $f'(x)$ keeps the **same sign** ($+ \to +$ or $- \to -$) on both sides of $c$, then $f(c)$ is **neither** a local maximum nor a local minimum.

![[c1-4-01-extrema-first-derivative-test.png|540]]
*First Derivative Test and closed-interval extrema: (a) rising branches ($f' > 0$), falling branches ($f' < 0$), and sign reversals at local extrema; (b) global maximum at an endpoint and local minimum at a non-differentiable cusp.*

Unlike the Second Derivative Test, the First Derivative Test works even at sharp corners and vertical cusps where $f'(c)$ is undefined, provided $f$ remains continuous at $c$.

> [!example] Worked Example 1. Closed-interval extrema and First Derivative Test
> **(a)** Find the absolute minimum and absolute maximum values of $f(x) = 5x^3 - 2x^2 + 1$ on $[-2, 2]$ *(DAY 10 Lecture #23; DAY 11 Take-Home #7)*.[^open-interval-23]  
> **(b)** Find the maximum value of $y = -x^3 + 3x$ for $x \ge 1$ *(DAY 10 Take-Home #46)*.  
> **(c)** Find the local extrema and global extrema of $f(x) = x^{2/3}(5 - x)$ on $[-1, 5]$ *(standard board-format cusp case)*.
>
> **Basis.** Identify all interior critical numbers (both $f' = 0$ and $f'$ undefined), check monotonicity via $f'$, and compare values at critical numbers and endpoints.
>
> **(a) $f(x) = 5x^3 - 2x^2 + 1$ on $[-2, 2]$:**
> Differentiate:
> $$f'(x) = 15x^2 - 4x = x(15x - 4)$$
> Set $f'(x) = 0$:
> $$x = 0 \quad \text{and} \quad x = \frac{4}{15} \approx 0.267$$
> Both lie in $(-2, 2)$. Evaluate $f$ at critical numbers and endpoints:
> $$f(-2) = 5(-8) - 2(4) + 1 = -47$$
> $$f(0) = 1$$
> $$f\!\left(\frac{4}{15}\right) = 5\left(\frac{64}{3375}\right) - 2\left(\frac{16}{225}\right) + 1 = \frac{64}{675} - \frac{32}{225} + 1 = \frac{64 - 96 + 675}{675} = \frac{643}{675} \approx 0.953$$
> $$f(2) = 5(8) - 2(4) + 1 = 33$$
>
> **(b) $y = -x^3 + 3x$ for $x \ge 1$:**
> Differentiate:
> $$y' = -3x^2 + 3 = -3(x^2 - 1) = -3(x - 1)(x + 1)$$
> For $x > 1$, $(x - 1) > 0$ and $(x + 1) > 0$, so $y' < 0$ everywhere on $(1, \infty)$.
> Because $y$ is strictly decreasing on $[1, \infty)$, its maximum on $[1, \infty)$ occurs at the left endpoint $x = 1$:
> $$y(1) = -(1)^3 + 3(1) = 2$$
>
> **(c) $f(x) = x^{2/3}(5 - x) = 5x^{2/3} - x^{5/3}$ on $[-1, 5]$:**
> Differentiate for $x \neq 0$:
> $$f'(x) = \frac{10}{3}x^{-1/3} - \frac{5}{3}x^{2/3} = \frac{5(2 - x)}{3x^{1/3}}$$
> Critical numbers in $(-1, 5)$: $x = 2$ (where $f'(2) = 0$) and $x = 0$ (where $f'(0)$ does not exist, though $f(0) = 0$ is defined).
> Sign chart of $f'(x)$:
> - On $(-1, 0)$: $2 - x > 0$ and $x^{1/3} < 0 \implies f'(x) < 0$ (decreasing).
> - On $(0, 2)$: $2 - x > 0$ and $x^{1/3} > 0 \implies f'(x) > 0$ (increasing).
> - On $(2, 5)$: $2 - x < 0$ and $x^{1/3} > 0 \implies f'(x) < 0$ (decreasing).
> Thus $(0, 0)$ is a cusp local minimum ($- \to +$) and $(2, 2^{2/3}\cdot 3) = (2, 3\sqrt[3]{4})$ is a smooth local maximum ($+ \to -$).
> Compare endpoint and critical values:
> $$f(-1) = (-1)^{2/3}(5 - (-1)) = 1 \cdot 6 = 6$$
> $$f(0) = 0$$
> $$f(2) = 3\sqrt[3]{4} \approx 4.762$$
> $$f(5) = 5^{2/3}(0) = 0$$
>
> > [!success] Answer
> > (a) Absolute minimum $\boxed{-47}$ at $x = -2$; absolute maximum $\boxed{33}$ at $x = 2$  
> > (b) Maximum value $\boxed{2}$ at $x = 1$  
> > (c) Local minimum $\boxed{0}$ at $x = 0$ (cusp) and endpoint $x = 5$; local maximum $\boxed{3\sqrt[3]{4} \approx 4.762}$ at $x = 2$; absolute maximum $\boxed{6}$ at $x = -1$; absolute minimum $\boxed{0}$ at $x = 0$ and $x = 5$

### 1.3 Concavity, points of inflection, and the Second Derivative Test

While $f'$ measures slope, $f''$ measures how fast the slope itself changes, which determines whether the curve bends upward or downward *(Capote & Mandawe p. 181)*.

> [!info] Concavity and point of inflection
> Let $f$ be twice differentiable on an open interval $I$:
> - **Concave upward (CU):** $f''(x) > 0$ on $I$ ($f'$ is increasing; the graph lies above its tangent lines).
> - **Concave downward (CD):** $f''(x) < 0$ on $I$ ($f'$ is decreasing; the graph lies below its tangent lines).
> - **Point of inflection (IP):** a point $(c, f(c))$ on the continuous graph of $f$ where the **concavity changes** from upward to downward or from downward to upward *(Capote & Mandawe p. 181)*.

A point of inflection can occur only where $f''(c) = 0$ or $f''(c)$ does not exist, **and** $f''(x)$ actually reverses sign across $x = c$. Simply setting $f''(x) = 0$ without checking a sign change is a common error: for $y = x^4$, $y''(0) = 0$, yet $y''(x) = 12x^2 \ge 0$ on both sides of $0$, so $(0, 0)$ is a local minimum rather than an inflection point.

> [!info] Second Derivative Test
> Suppose $f''$ is continuous near $c$ and $f'(c) = 0$:
> 1. If $f''(c) < 0$ (concave downward), then $f(c)$ is a **local maximum** *(Capote & Mandawe p. 181)*.
> 2. If $f''(c) > 0$ (concave upward), then $f(c)$ is a **local minimum** *(Capote & Mandawe p. 181)*.
> 3. If $f''(c) = 0$, the test is **inconclusive**; $f(c)$ may be a local maximum ($-x^4$), a local minimum ($x^4$), or an inflection point ($x^3$). Fall back to the **First Derivative Test**.

![[c1-4-02-concavity-inflection-second-deriv-test.png|540]]
*Concavity and the Second Derivative Test: (a) $y = x^3 - 3x^2 + 6$ showing concave-down and concave-up regions separated by the inflection point $(1, 4)$; (b) three functions with $f'(0) = 0$ and $f''(0) = 0$ where the Second Derivative Test fails.*

> [!tip] Quick fact
> - Every non-degenerate cubic polynomial $y = ax^3 + bx^2 + cx + d$ ($a \neq 0$) has **exactly one** point of inflection at $x = -\dfrac{b}{3a}$ (since $y'' = 6ax + 2b = 0$).
> - A cubic's inflection point is always the **exact midpoint** between its local maximum and local minimum when both exist *(Capote & Mandawe pp. 181–182)*.

> [!example] Worked Example 2. Extrema and inflection points via the second derivative
> **(a)** Find the local maximum, local minimum, and point of inflection of $y = x^3 - 3x^2 + 6$ *(Capote & Mandawe pp. 181–182)*.[^capote-cubic-typo]  
> **(b)** Find the point of inflection of $y = x^3 - 6x^2 + 12$ *(DAY 10 Lecture #26)* and the $x$-coordinate of the inflection point of $y = x^3 + x^2 - 3$ *(DAY 10 Take-Home #67)*.  
> **(c)** Locate the points of inflection of $y = x^2 e^x$ *(DAY 10 Take-Home #82)* and determine whether $y = x - \ln x$ ($x > 0$) has any point of inflection *(DAY 10 Lecture #27)*.
>
> **Basis.** Find $y'$ and $y''$, solve $y' = 0$ for stationary points, test their sign with $y''$, and solve $y'' = 0$ while confirming a sign reversal across each candidate.
>
> **(a) $y = x^3 - 3x^2 + 6$:**
> First and second derivatives:
> $$y' = 3x^2 - 6x = 3x(x - 2)$$
> $$y'' = 6x - 6 = 6(x - 1)$$
> Critical points ($y' = 0$): $x = 0$ and $x = 2$.
> - At $x = 0$: $y(0) = 6$ and $y''(0) = -6 < 0 \implies (0, 6)$ is a **local maximum**.
> - At $x = 2$: $y(2) = 8 - 12 + 6 = 2$ and $y''(2) = +6 > 0 \implies (2, 2)$ is a **local minimum**.
> Inflection candidate ($y'' = 0$): $6(x - 1) = 0 \implies x = 1$. Since $y'' < 0$ for $x < 1$ and $y'' > 0$ for $x > 1$, concavity reverses at $x = 1$:
> $$y(1) = 1^3 - 3(1)^2 + 6 = 4 \implies \text{IP at } (1, 4)$$
>
> **(b) Two board cubics:**
> - For $y = x^3 - 6x^2 + 12$:
> $$y' = 3x^2 - 12x, \qquad y'' = 6x - 12 = 0 \implies x = 2$$
> Concavity changes from $-$ to $+$ at $x = 2$, and $y(2) = 8 - 24 + 12 = -4$. The inflection point is $(2, -4)$.
> - For $y = x^3 + x^2 - 3$:
> $$y' = 3x^2 + 2x, \qquad y'' = 6x + 2 = 0 \implies x = -\frac{1}{3}$$
> Concavity reverses at $x = -1/3$.
>
> **(c) Transcendental curves:**
> - For $y = x^2 e^x$:
> $$y' = (x^2 + 2x)e^x$$
> $$y'' = (2x + 2)e^x + (x^2 + 2x)e^x = (x^2 + 4x + 2)e^x$$
> Since $e^x > 0$ for all real $x$, set $x^2 + 4x + 2 = 0$:
> $$x = \frac{-4 \pm \sqrt{16 - 8}}{2} = -2 \pm \sqrt{2}$$
> Because $x^2 + 4x + 2$ is a quadratic with two distinct real roots, $y''$ changes sign at both $x = -2 - \sqrt{2} \approx -3.414$ and $x = -2 + \sqrt{2} \approx -0.586$.
> - For $y = x - \ln x$ ($x > 0$):
> $$y' = 1 - \frac{1}{x}, \qquad y'' = \frac{1}{x^2} > 0 \quad \text{for all } x > 0$$
> Because $y''$ is strictly positive throughout the domain $(0, \infty)$, the curve is always concave upward and has **no point of inflection**.
>
> > [!success] Answer
> > (a) Local maximum $\boxed{(0, 6)}$; local minimum $\boxed{(2, 2)}$; inflection point $\boxed{(1, 4)}$  
> > (b) Inflection point $\boxed{(2, -4)}$ for $y = x^3 - 6x^2 + 12$; $\boxed{x = -\dfrac{1}{3}}$ for $y = x^3 + x^2 - 3$  
> > (c) Inflection points at $\boxed{x = -2 \pm \sqrt{2}}$ for $y = x^2 e^x$; $\boxed{\text{no point of inflection}}$ for $y = x - \ln x$

---

## 2. Complete curve sketching for algebraic and transcendental functions

### 2.1 The seven-step curve-tracing workflow

Board problems often ask for individual features (asymptotes, extrema, or inflection points), while full curve sketching assembles all seven analytical checks into one consistent graph:

1. **Domain and discontinuities:** exclude denominators equal to zero, negative radicands of even roots, and non-positive arguments of logarithms. Note whether an excluded point is a hole (removable discontinuity) or a vertical asymptote.
2. **Intercepts:** set $x = 0$ for the $y$-intercept (if $0$ is in the domain) and solve $f(x) = 0$ for $x$-intercepts.
3. **Symmetry and periodicity:** check $f(-x) = f(x)$ (even, symmetric about the $y$-axis), $f(-x) = -f(x)$ (odd, symmetric about the origin), or periodicity $f(x + T) = f(x)$ for trigonometric terms.
4. **Asymptotes** (from [[M1B.1 Limits and Continuity]]):
   - **Vertical asymptotes (VA):** lines $x = a$ where $\lim_{x \to a^\pm} f(x) = \pm\infty$.
   - **Horizontal asymptotes (HA):** lines $y = L$ where $\lim_{x \to +\infty} f(x) = L$ or $\lim_{x \to -\infty} f(x) = L$ (always check $+\infty$ and $-\infty$ separately for exponentials and radicals).
   - **Slant (oblique) asymptotes (SA):** for a rational function $P(x)/Q(x)$ where $\deg(P) = \deg(Q) + 1$, divide $P(x)$ by $Q(x)$ to write $f(x) = (mx + b) + \dfrac{R(x)}{Q(x)}$; the line $y = mx + b$ is the slant asymptote.
5. **First derivative ($f'$) sign chart:** locate critical numbers, mark increasing ($f' > 0$) and decreasing ($f' < 0$) intervals, and classify local extrema.
6. **Second derivative ($f''$) sign chart:** locate points where $f'' = 0$ or $f''$ is undefined, mark concave-up ($f'' > 0$) and concave-down ($f'' < 0$) intervals, and identify points of inflection.
7. **Synthesis:** plot asymptotes as dashed lines, plot intercepts, extrema, and inflection points, and connect them smoothly obeying the sign charts.

> [!tip] Quick fact
> - A graph can **never** cross a vertical asymptote, because $x = a$ is outside the domain, **but it can cross** a horizontal or slant asymptote at finite $x$ (for example, $y = \dfrac{\sin x}{x}$ crosses its horizontal asymptote $y = 0$ infinitely often).
> - For **exponential** curves such as $x^2 e^x$, check $x \to +\infty$ and $x \to -\infty$ separately: $e^x \to \infty$ as $x \to +\infty$, whereas $e^x \to 0$ faster than any power of $x$ as $x \to -\infty$.

### 2.2 Tracing rational and transcendental curves

The two worked traces below pair a rational function with both a vertical and a slant asymptote against the transcendental curve $y = x^2 e^x$ *(DAY 10 Take-Home #82)*. A frequent simpler board rational curve is $y = x + \dfrac{1}{x} = \dfrac{x^2 + 1}{x}$ *(DAY 10 Lecture #25, Take-Home #55)*, which is odd, has VA $x = 0$, SA $y = x$, local maximum $(-1, -2)$, local minimum $(1, 2)$, and no inflection points.

![[c1-4-03-complete-curve-tracing.png|540]]
*Complete curve tracing: (a) rational curve $y = \frac{x^2 - 3}{x - 2}$ bounded by VA $x = 2$ and SA $y = x + 2$; (b) transcendental curve $y = x^2 e^x$ with HA $y = 0$ as $x \to -\infty$, two extrema, and two inflection points.*

> [!example] Worked Example 3. Complete curve tracing (rational and transcendental)
> Perform a complete curve analysis and trace:  
> **(a)** $f(x) = \dfrac{x^2 - 3}{x - 2}$ *(rational curve with slant asymptote)*;  
> **(b)** $g(x) = x^2 e^x$ *(DAY 10 Take-Home #82)*.
>
> **Basis.** Execute the seven-step tracing procedure and verify the derivatives, asymptotes, and sign intervals.
>
> **(a) Rational function $f(x) = \dfrac{x^2 - 3}{x - 2}$:**
> 1. *Domain:* all real $x \neq 2$.
> 2. *Intercepts:* $y$-intercept $f(0) = \dfrac{-3}{-2} = \dfrac{3}{2}$, so $(0, 1.5)$. $x$-intercepts: $x^2 - 3 = 0 \implies (\pm\sqrt{3}, 0) \approx (\pm 1.732, 0)$.
> 3. *Symmetry:* neither even nor odd.
> 4. *Asymptotes:*
>    - VA at $x = 2$: as $x \to 2^-$, $f(x) \to -\infty$; as $x \to 2^+$, $f(x) \to +\infty$.
>    - Polynomial division: $\dfrac{x^2 - 3}{x - 2} = x + 2 + \dfrac{1}{x - 2}$, so SA is $y = x + 2$.
> 5. *First derivative:*
> $$f'(x) = 1 - \frac{1}{(x - 2)^2} = \frac{(x - 2)^2 - 1}{(x - 2)^2} = \frac{(x - 1)(x - 3)}{(x - 2)^2}$$
> Critical numbers ($f' = 0$): $x = 1$ and $x = 3$ ($x = 2$ is excluded from the domain).
> Sign of $f'$: $+$ on $(-\infty, 1)$, $-$ on $(1, 2)$, $-$ on $(2, 3)$, $+$ on $(3, \infty)$.
> Thus $(1, 2)$ is a local maximum ($f(1) = (1 - 3)/(1 - 2) = 2$) and $(3, 6)$ is a local minimum ($f(3) = (9 - 3)/(3 - 2) = 6$).
> 6. *Second derivative:*
> $$f''(x) = \frac{2}{(x - 2)^3}$$
> Concave down ($f'' < 0$) on $(-\infty, 2)$ and concave up ($f'' > 0$) on $(2, \infty)$; no inflection point because $x = 2$ is not in the domain.
>
> **(b) Transcendental function $g(x) = x^2 e^x$:**
> 1. *Domain:* $(-\infty, \infty)$.
> 2. *Intercepts:* $(0, 0)$ only ($e^x > 0$).
> 3. *Symmetry:* neither even nor odd.
> 4. *Asymptotes:* no VA. As $x \to +\infty$, $g(x) \to +\infty$. As $x \to -\infty$, exponential decay dominates $x^2$, so $\lim_{x \to -\infty} x^2 e^x = 0$ (HA: $y = 0$ on the left only).
> 5. *First derivative:*
> $$g'(x) = x(x + 2)e^x$$
> Critical numbers: $x = -2$ and $x = 0$.
> Sign of $g'$: $+$ on $(-\infty, -2)$, $-$ on $(-2, 0)$, $+$ on $(0, \infty)$.
> Local maximum at $(-2, 4e^{-2}) \approx (-2, 0.541)$; local minimum (also global minimum, since $g(x) \ge 0$) at $(0, 0)$.
> 6. *Second derivative:*
> $$g''(x) = (x^2 + 4x + 2)e^x$$
> Roots at $x = -2 \pm \sqrt{2}$: CU on $(-\infty, -2 - \sqrt{2})$, CD on $(-2 - \sqrt{2}, -2 + \sqrt{2})$, CU on $(-2 + \sqrt{2}, \infty)$.
> Inflection points at $(-3.414, 0.384)$ and $(-0.586, 0.191)$.
>
> > [!success] Answer
> > (a) VA $\boxed{x = 2}$, SA $\boxed{y = x + 2}$, local max $\boxed{(1, 2)}$, local min $\boxed{(3, 6)}$, no inflection points  
> > (b) Left HA $\boxed{y = 0}$, local max $\boxed{(-2, 4e^{-2})}$, global min $\boxed{(0, 0)}$, inflection points at $\boxed{x = -2 \pm \sqrt{2}}$

---

## 3. Related rates (time-rates)

### 3.1 Implicit time-differentiation workflow

In a related-rates problem, two or more physical quantities vary together as functions of time $t$ *(Capote & Mandawe p. 183)*. Differentiating the geometric or physical constraint equation with respect to $t$ via the chain rule links their rates of change.

> [!info] Related rates (time-rates)
> If $F(x(t), y(t), \dots) = 0$ holds at every instant $t$, differentiating implicitly with respect to $t$ gives a linear relation among the instantaneous rates $\dfrac{dx}{dt}, \dfrac{dy}{dt}, \dots$:
> $$\frac{d}{dt}\left[F(x, y, \dots)\right] = 0$$

> [!tip] Quick fact
> **Never plug in snapshot numbers before differentiating.** A quantity that varies with time (such as water height $h$, rope length $s$, or horizontal distance $x$) must stay a symbol until **after** you take $\dfrac{d}{dt}$. Only true geometric constants (such as ladder length $L$ or tank height $H$) may be substituted early.

Follow this four-step procedure *(Capote & Mandawe p. 183)*:
1. **Draw and classify:** sketch the geometry and label **constants** vs. **time-varying** variables, noting the sign of each given rate (positive if increasing, negative if decreasing or draining).
2. **Write the governing relation:** express the target variable in terms of variables whose rates are known (use Pythagoras, Law of Cosines, volume/area formulas, similar triangles, or trigonometry).
3. **Differentiate with respect to $t$:** apply the chain rule to every time-varying variable.
4. **Substitute snapshot values and solve:** compute any missing snapshot dimension from the static geometry first, then substitute and solve with full units.

### 3.2 Fluid tanks, expanding solids, and particle kinematics

For cylinders, spheres, rectangles, and curves in the plane, the governing equation comes directly from mensuration or a trajectory formula *(Capote & Mandawe pp. 183–184; DAY 11 Lecture #12–15, #22–25)*.

- **Cylindrical tank** of constant radius $r$: $V = \pi r^2 h \implies \dfrac{dV}{dt} = \pi r^2 \dfrac{dh}{dt}$.
- **Sphere** of radius $r$: $V = \dfrac{4}{3}\pi r^3 \implies \dfrac{dV}{dt} = 4\pi r^2 \dfrac{dr}{dt}$, and surface area $S = 4\pi r^2 \implies \dfrac{dS}{dt} = 8\pi r \dfrac{dr}{dt}$. Dividing the two eliminates $\dfrac{dr}{dt}$ immediately:
$$\frac{dS}{dt} = \frac{2}{r}\,\frac{dV}{dt}$$
- **2D particle velocity and acceleration:** if $x(t)$ and $y(t)$ are given, or $y = f(x)$ with known $v_x = \dfrac{dx}{dt}$, then $v_y = \dfrac{dy}{dt} = f'(x)v_x$, resultant speed $v = \sqrt{v_x^2 + v_y^2}$, and acceleration components $a_x = \ddot{x}$, $a_y = \ddot{y}$ *(DAY 11 Lecture #22–24; Take-Home #3–5, #81, #89, #93, #98)*.

> [!example] Worked Example 4. Cylindrical tank, spherical balloon, changing rectangle, and parabolic motion
> **(a)** Water flows into a cylindrical tank of radius $2\text{ m}$ at $20\text{ m}^3/\text{s}$. How fast is the surface rising *(Capote & Mandawe pp. 183–184)*?  
> **(b)** A spherical balloon is filled with air at $1\text{ ft}^3/\text{s}$. Find $\dfrac{dS}{dt}$ when $V = 113.1\text{ ft}^3$ *(DAY 11 Lecture #13; Take-Home #80)*.[^balloon-unit-typo]  
> **(c)** A rectangle has width $w$ increasing at $3\text{ in/s}$ and length $l$ decreasing at $2\text{ in/s}$. At $t = 0$ it is a $20\text{ in} \times 20\text{ in}$ square. Find $\dfrac{dA}{dt}$ at $t = 3\text{ s}$ *(DAY 11 Take-Home #74)*.  
> **(d)** A point moves along $y = x^2 - 9x$ with constant horizontal velocity $v_x = 2\text{ units/s}$. Find its resultant speed $v$ and acceleration $a$ at $(9, 0)$ *(DAY 11 Lecture #24)*.
>
> **Basis.** Differentiate each governing geometric or trajectory relation with respect to $t$ before substituting instantaneous dimensions.
>
> **(a) Cylindrical tank ($r = 2\text{ m}$ constant):**
> $$V = \pi r^2 h = \pi (2)^2 h = 4\pi h$$
> Differentiate with respect to $t$:
> $$\frac{dV}{dt} = 4\pi \frac{dh}{dt} \implies 20 = 4\pi \frac{dh}{dt} \implies \frac{dh}{dt} = \frac{5}{\pi} \approx 1.592\text{ m/s}$$
>
> **(b) Spherical balloon ($dV/dt = 1\text{ ft}^3/\text{s}$):**
> Find the radius when $V = 113.1\text{ ft}^3$:
> $$\frac{4}{3}\pi r^3 = 113.1 \implies r = \left(\frac{3(113.1)}{4\pi}\right)^{1/3} \approx 3.000\text{ ft}$$
> Use $\dfrac{dS}{dt} = \dfrac{2}{r}\dfrac{dV}{dt}$ (from $dV/dt = 4\pi r^2 dr/dt$ and $dS/dt = 8\pi r\,dr/dt$):
> $$\frac{dS}{dt} = \frac{2}{3.000}(1) = 0.667\text{ ft}^2/\text{s}$$
>
> **(c) Changing rectangle at $t = 3\text{ s}$:**
> At $t = 3\text{ s}$:
> $$w(3) = 20 + 3(3) = 29\text{ in}, \qquad l(3) = 20 - 2(3) = 14\text{ in}$$
> Differentiate $A = wl$:
> $$\frac{dA}{dt} = l\frac{dw}{dt} + w\frac{dl}{dt} = (14)(3) + (29)(-2) = 42 - 58 = -16\text{ in}^2/\text{s}$$
>
> **(d) Particle on $y = x^2 - 9x$ with $v_x = 2$ (constant, so $a_x = 0$):**
> Differentiate $y = x^2 - 9x$ with respect to $t$:
> $$v_y = \frac{dy}{dt} = (2x - 9)\frac{dx}{dt}$$
> At $(9, 0)$ with $v_x = 2$:
> $$v_y = [2(9) - 9](2) = 18\text{ units/s}$$
> $$v = \sqrt{v_x^2 + v_y^2} = \sqrt{2^2 + 18^2} = \sqrt{328} \approx 18.11\text{ units/s}$$
> Differentiate $v_y = (2x - 9)v_x$ again with $dv_x/dt = 0$:
> $$a_y = \frac{dv_y}{dt} = 2\left(\frac{dx}{dt}\right)^2 = 2(2)^2 = 8\text{ units/s}^2$$
> Since $a_x = 0$, the resultant acceleration magnitude is $a = \sqrt{0^2 + 8^2} = 8\text{ units/s}^2$.
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{5}{\pi} \approx 1.592\text{ m/s}}$  
> > (b) $\boxed{0.67\text{ ft}^2/\text{s}}$  
> > (c) $\boxed{-16\text{ in}^2/\text{s}}$ (area decreasing at $16\text{ in}^2/\text{s}$)  
> > (d) $v = \boxed{18.11\text{ units/s}}$, $a = \boxed{8\text{ units/s}^2}$

### 3.3 Right-triangle kinematics: ladders, wharves, kites, and vehicles

When two paths meet at a right angle (wall and floor, wharf and water, vertical climb and horizontal run), $x^2 + y^2 = s^2$ differentiates cleanly to:
$$x\frac{dx}{dt} + y\frac{dy}{dt} = s\frac{ds}{dt}$$
(after dividing through by $2$). If two objects travel along paths separated by a non-right angle $\gamma$, replace Pythagoras with the Law of Cosines $s^2 = x^2 + y^2 - 2xy\cos\gamma$ before differentiating.

> [!example] Worked Example 5. Right-triangle kinematics (wharf, ladder, helicopter-jeep, and rocket radar)
> **(a)** A man on a wharf $4.2\text{ m}$ above water pulls a rope tied to a boat at $0.30\text{ m/s}$. How fast is the boat approaching the wharf when $7\text{ m}$ of rope are out *(DAY 11 Take-Home #64)*?  
> **(b)** A $32\text{ m}$ ladder leans against a vertical wall. Its foot is pushed toward the wall at $2\text{ m/min}$. How fast is the top rising when the foot is $10\text{ m}$ from the wall *(DAY 11 Take-Home #77)*?  
> **(c)** A helicopter rises vertically at $4.5\text{ m/s}$. When it is $75\text{ m}$ above the ground, a jeep passes beneath it at a constant $80\text{ km/h}$ along a straight level road. How fast is the distance between them changing $1\text{ s}$ later *(DAY 11 Take-Home #53)*?  
> **(d)** A radar station is $2000\text{ ft}$ from a launch site. A rocket rises vertically at $500\text{ ft/s}$. How fast is the radar-to-rocket distance changing $10\text{ s}$ after launch *(DAY 11 Take-Home #99)*?
>
> **Basis.** Set up $x^2 + y^2 = s^2$, keep all changing lengths symbolic during differentiation, convert mixed units (`km/h` $\to$ `m/s`), and solve for the unknown rate.
>
> **(a) Boat pulled toward wharf ($y = 4.2\text{ m}$ constant, $ds/dt = -0.30\text{ m/s}$):**
> When $s = 7\text{ m}$:
> $$x = \sqrt{7^2 - 4.2^2} = \sqrt{49 - 17.64} = \sqrt{31.36} = 5.6\text{ m}$$
> Differentiate $x^2 + 4.2^2 = s^2$:
> $$x\frac{dx}{dt} = s\frac{ds}{dt} \implies \frac{dx}{dt} = \frac{7}{5.6}(-0.30) = -0.375\text{ m/s}$$
>
> **(b) $32\text{ m}$ ladder ($s = 32\text{ m}$ constant, $dx/dt = -2\text{ m/min}$):**
> When $x = 10\text{ m}$:
> $$y = \sqrt{32^2 - 10^2} = \sqrt{1024 - 100} = \sqrt{924} \approx 30.397\text{ m}$$
> Differentiate $x^2 + y^2 = 32^2$:
> $$x\frac{dx}{dt} + y\frac{dy}{dt} = 0 \implies \frac{dy}{dt} = -\frac{10}{30.397}(-2) \approx +0.658\text{ m/min}$$
>
> **(c) Helicopter and jeep at $t = 1\text{ s}$:**
> Convert jeep speed to $\text{m/s}$:
> $$\frac{dx}{dt} = 80\text{ km/h} \times \frac{1000\text{ m/km}}{3600\text{ s/h}} = \frac{200}{9} \approx 22.222\text{ m/s}$$
> At $t = 1\text{ s}$ after the jeep passes underneath:
> $$h = 75 + 4.5(1) = 79.5\text{ m}, \qquad x = 22.222(1) = 22.222\text{ m}$$
> $$s = \sqrt{79.5^2 + 22.222^2} = \sqrt{6320.25 + 493.827} \approx 82.547\text{ m}$$
> Differentiate $s^2 = x^2 + h^2$:
> $$\frac{ds}{dt} = \frac{x(dx/dt) + h(dh/dt)}{s} = \frac{(22.222)(22.222) + (79.5)(4.5)}{82.547} = \frac{493.827 + 357.75}{82.547} \approx 10.316\text{ m/s}$$
>
> **(d) Radar and rising rocket at $t = 10\text{ s}$ ($x = 2000\text{ ft}$ constant):**
> At $t = 10\text{ s}$:
> $$h = 500(10) = 5000\text{ ft}, \qquad s = \sqrt{2000^2 + 5000^2} = 1000\sqrt{29} \approx 5385.16\text{ ft}$$
> Differentiate $2000^2 + h^2 = s^2$:
> $$\frac{ds}{dt} = \frac{h}{s}\frac{dh}{dt} = \frac{5000}{1000\sqrt{29}}(500) = \frac{2500}{\sqrt{29}} \approx 464.24\text{ ft/s}$$
>
> > [!success] Answer
> > (a) $\boxed{-0.375\text{ m/s}}$ (approaching at $0.375\text{ m/s}$)  
> > (b) $\boxed{0.658\text{ m/min}}$  
> > (c) $\boxed{10.32\text{ m/s}}$  
> > (d) $\boxed{464.2\text{ ft/s}}$

### 3.4 Similar triangles (conical vessels, shadows) and angular rates

Conical tanks, funnels, sand piles, and lamp-post shadows reduce from two variables ($r, h$ or $x, s$) to one variable **before** differentiating by using similar triangles. Angular rates link a horizontal distance $x$ and a perpendicular offset $H$ or $D$ through $\tan\theta$ or $\cot\theta$, where $d\theta/dt$ must always be expressed in **radians per unit time**.

![[c1-4-04-related-rates-conical-and-shadow.png|540]]
*Similar-triangle related-rates setups: (a) conical tank or funnel relating fluid radius $r(t)$ and depth $h(t)$ via $r/h = R/H$; (b) lamp-post shadow relating walker distance $x(t)$ and shadow length $s(t)$ via $s/h = (x+s)/H$.*

![[c1-4-05-related-rates-kinematics-angle.png|540]]
*Right-triangle and angular rate setups: (a) kite or radar elevation angle $\theta(t)$ with $\tan\theta = y/x$; (b) revolving lighthouse beam sweeping distance $x = D\tan\theta$ along a straight shore.*

> [!tip] Quick fact
> - **Convert $\text{rev/s}$ or $\text{rpm}$ to $\text{rad/s}$ first:** $\dfrac{d\theta}{dt} = 2\pi \times (\text{rev/s})$ when differentiating trigonometric functions.
> - **Read funnel water levels from the vertex, not the rim:** if an inverted cone of height $H = 8\text{ in}$ has its surface "$2\text{ in}$ from the top," the water depth measured from the bottom vertex is $h = 8 - 2 = 6\text{ in}$ *(DAY 11 Lecture #21, Take-Home #63)*.

> [!example] Worked Example 6. Conical flow, moving shadow, and angular rates
> **(a)** Water is pumped into a conical tank ($R = 5\text{ ft}$, $H = 20\text{ ft}$) at $100\text{ ft}^3/\text{min}$. How fast is the water rising when $h = 4\text{ ft}$ *(DAY 11 Lecture #19)*?  
> **(b)** Water runs out of a conical funnel ($R = 4\text{ in}$, $H = 8\text{ in}$) at $1\text{ in}^3/\text{s}$. Find the rate at which the water level is dropping when it is $2\text{ in}$ from the top *(DAY 11 Lecture #21, Take-Home #63)*.  
> **(c)** A boy $1.2\text{ m}$ tall walks directly away from a $6\text{ m}$ lamp post at $0.9\text{ m/s}$. Find the rate at which his shadow is lengthening *(DAY 11 Lecture #16, Take-Home #87)*.  
> **(d)** A kite is $100\text{ ft}$ high and moves horizontally at $10\text{ ft/s}$. How fast is the angle between the string and the horizontal changing when $300\text{ ft}$ of string are out *(DAY 11 Lecture #18, Take-Home #11)*?  
> **(e)** A lighthouse $200\text{ ft}$ from a straight shoreline revolves at $0.20\text{ rev/s}$. How fast does the beam move along the shore at a point $100\text{ ft}$ from the nearest shore point *(DAY 11 Take-Home #49)*?
>
> **Basis.** Eliminate $r$ in cones via similar triangles, keep angles in radians, and differentiate with respect to $t$.
>
> **(a) Filling conical tank ($R = 5\text{ ft}, H = 20\text{ ft}$):**
> By similar triangles, $\dfrac{r}{h} = \dfrac{5}{20} = \dfrac{1}{4}$, so $r = \dfrac{h}{4}$:
> $$V = \frac{1}{3}\pi r^2 h = \frac{1}{3}\pi\left(\frac{h}{4}\right)^2 h = \frac{\pi}{48}h^3$$
> Differentiate with respect to $t$:
> $$\frac{dV}{dt} = \frac{\pi}{16}h^2\frac{dh}{dt}$$
> At $h = 4\text{ ft}$ and $dV/dt = 100\text{ ft}^3/\text{min}$:
> $$100 = \frac{\pi}{16}(4)^2\frac{dh}{dt} = \pi\frac{dh}{dt} \implies \frac{dh}{dt} = \frac{100}{\pi} \approx 31.83\text{ ft/min}$$
>
> **(b) Draining conical funnel ($R = 4\text{ in}, H = 8\text{ in}, dV/dt = -1\text{ in}^3/\text{s}$):**
> By similar triangles, $\dfrac{r}{h} = \dfrac{4}{8} = \dfrac{1}{2}$, so $r = \dfrac{h}{2}$:
> $$V = \frac{1}{3}\pi\left(\frac{h}{2}\right)^2 h = \frac{\pi}{12}h^3 \implies \frac{dV}{dt} = \frac{\pi}{4}h^2\frac{dh}{dt}$$
> At $2\text{ in}$ from the top, $h = 8 - 2 = 6\text{ in}$:
> $$-1 = \frac{\pi}{4}(6)^2\frac{dh}{dt} = 9\pi\frac{dh}{dt} \implies \frac{dh}{dt} = -\frac{1}{9\pi}\text{ in/s}$$
>
> **(c) Moving shadow ($H = 6\text{ m}, h = 1.2\text{ m}, dx/dt = 0.9\text{ m/s}$):**
> By similar triangles:
> $$\frac{s}{1.2} = \frac{x + s}{6} \implies 6s = 1.2x + 1.2s \implies 4.8s = 1.2x \implies s = \frac{x}{4}$$
> Differentiate with respect to $t$:
> $$\frac{ds}{dt} = \frac{1}{4}\frac{dx}{dt} = \frac{1}{4}(0.9) = 0.225\text{ m/s}$$
> Notice that the rate depends neither on the boy's instantaneous position $x$ nor on how fast the tip moves ($dx/dt + ds/dt = 1.125\text{ m/s}$).
>
> **(d) Kite elevation angle ($y = 100\text{ ft}$ constant, $dx/dt = 10\text{ ft/s}$, $s = 300\text{ ft}$):**
> Relate $x$ and $\theta$ using $\cot\theta = \dfrac{x}{100}$:
> $$-\csc^2\theta\,\frac{d\theta}{dt} = \frac{1}{100}\frac{dx}{dt}$$
> When $s = 300\text{ ft}$, $\sin\theta = \dfrac{100}{300} = \dfrac{1}{3}$, so $\csc\theta = 3$ and $\csc^2\theta = 9$:
> $$-9\frac{d\theta}{dt} = \frac{10}{100} \implies \frac{d\theta}{dt} = -\frac{1}{90}\text{ rad/s}$$
>
> **(e) Revolving lighthouse beam ($D = 200\text{ ft}$, $d\theta/dt = 0.20(2\pi) = 0.4\pi\text{ rad/s}$, $x = 100\text{ ft}$):**
> From $x = 200\tan\theta$:
> $$\frac{dx}{dt} = 200\sec^2\theta\,\frac{d\theta}{dt}$$
> At $x = 100\text{ ft}$, $\tan\theta = \dfrac{100}{200} = \dfrac{1}{2}$, so $\sec^2\theta = 1 + \tan^2\theta = 1 + \dfrac{1}{4} = \dfrac{5}{4}$:
> $$\frac{dx}{dt} = 200\left(\frac{5}{4}\right)(0.4\pi) = 100\pi\text{ ft/s}$$
>
> > [!success] Answer
> > (a) $\boxed{31.83\text{ ft/min}}$  
> > (b) $\boxed{-\dfrac{1}{9\pi}\text{ in/s}}$  
> > (c) $\boxed{0.225\text{ m/s}}$  
> > (d) $\boxed{-\dfrac{1}{90}\text{ rad/s}}$  
> > (e) $\boxed{100\pi\text{ ft/s}}$

---

## 4. Optimization (maxima and minima applications)

### 4.1 Formulation: substitution vs. comparison and domain bounds

Optimization problems ask for the maximum or minimum of an **objective function** $Q$ subject to one or more **constraint equations** *(Capote & Mandawe pp. 179–181)*.

> [!info] Two algebraic routes to the stationary condition
> 1. **Elimination by substitution:** solve the constraint for one variable (say $y$ in terms of $x$), substitute into $Q(x, y)$ to obtain a single-variable function $Q(x)$, and solve $\dfrac{dQ}{dx} = 0$ *(Capote & Mandawe p. 179)*.
> 2. **Elimination by comparison (implicit differentiation):** differentiate **both** the objective $Q(x, y) = \text{ext}$ (setting $dQ/dx = 0$) and the constraint $g(x, y) = c$ with respect to $x$, equate the resulting expressions for $\dfrac{dy}{dx}$, and solve together with the constraint *(Capote & Mandawe pp. 179–181)*.

Comparison is faster when solving the constraint explicitly introduces ugly square roots (for example, $x^2 + y^2 = R^2$ or $x^2/a^2 + y^2/b^2 = 1$). Whichever route you use, **always check two things**:
1. Confirm the stationary point actually gives the requested direction (min vs. max) using the First or Second Derivative Test.
2. Check physical domain **endpoints** (for instance, $\theta = 0$ or $\theta = \pi/2$), because the optimum can lie at a boundary even when $Q' = 0$ yields a different interior critical point (see Worked Example 10d).

### 4.2 Number problems, geometry, and Capote & Mandawe proportions

Geometric optimization recurs constantly on the ME board. The table below collects the classic **Capote & Mandawe (pp. 184–194)** proportions verified by calculus, along with exact scope notes so you never apply a shortcut to the wrong boundary condition.

| Setup *(Capote & Mandawe ref.)* | Fixed constraint | Optimal proportion / result | Scope & caveat |
|---|---|---|---|
| Sum of two numbers $x + y = S$, max $xy$ *(p. 179)* | $x + y = S$ | $x = y = S/2$ | Classic symmetric product |
| Rectangle of fixed area $A$, min perimeter *(p. 186 #9)* | $xy = A$ | $x = y$ (square) | All 4 sides fenced |
| Rectangle along 1 wall, fixed area $A$, min fence *(p. 186 #13)* | $xy = A$, $L = x + 2y$ | $x = 2y$ (wall side $= 2\times$ width) | 3 sides fenced; DAY 11 TH #22, #35 |
| Rectangle with 1 middle divider, fixed $A$, min fence *(p. 187 #15)* | $xy = A$, $L = 2x + 3y$ | $y = \frac{2}{3}x$ | Minimizes fence[^capote-15-max] |
| Rectangle inscribed in right triangle *(p. 186 #3)* | Legs $a, b$ | $x = a/2,\; y = b/2$ | Corner on hypotenuse; $A_{\max} = ab/2$ |
| Rectangle on base $b$ of triangle of height $h$ *(p. 186 #8)* | Base $b$, height $h$ | $x = b/2,\; y = h/2$ | $A_{\max} = bh/2$ |
| Rectangle inscribed in semicircle $r$ *(p. 194 #37b)* | $x_{\text{half}}^2 + y^2 = r^2$ | $x_{\text{half}} = y = r/\sqrt{2}$, $A_{\max} = r^2$ | Full base is $2x_{\text{half}} = r\sqrt{2}$[^capote-37b-label] |
| Rectangle inscribed in ellipse $\frac{x^2}{a^2} + \frac{y^2}{b^2} = 1$ *(p. 189 #18)* | Semi-axes $a, b$ | $x = a/\sqrt{2},\; y = b/\sqrt{2}$, $A_{\max} = 2ab$ | $A_{\text{ellipse}}/A_{\text{rect}} = \pi/2$ *(p. 190 #19)*; DAY 11 TH #13 |
| Norman window (semicircle on rectangle), fixed $P$ *(p. 187 #10)* | $P = x + 2y + \frac{\pi x}{2}$ | Width $x = 2y$, total height $h = x$ | $y$ is vertical side height |
| Trapezoidal gutter of sheet width $w$, max area *(p. 188 #12)* | Base $+ 2$ sides $= w$ | $\theta = 60^\circ$, side $x = w/3$ | Half-regular hexagon |
| Ladder over wall or rod around $90^\circ$ corner *(p. 184 #1, p. 189 #21)* | Offsets $a, b$ (or $x, y$) | $L^{2/3} = a^{2/3} + b^{2/3}$ | Shortest ladder / longest rod |
| Open-top square-base box, fixed $V$, min area *(p. 191 #24)* | $x^2 y = V$, $A = x^2 + 4xy$ | $x^3 = 2V$ ($x = 2y$) | Open-top only[^capote-24-open]; DAY 11 TH #43 |
| Closed square-base box, fixed $V$, min area | $x^2 y = V$, $A = 2x^2 + 4xy$ | $x^3 = V$ ($x = y$, cube) | Closed box *(p. 190 #22)* |
| Open-top cylinder, fixed $V$, min area *(p. 191 #25)* | $\pi r^2 h = V$ | $h = r$ | Radius equals height |
| Closed cylinder, fixed $V$, min area *(p. 192 #26)* | $\pi r^2 h = V$ | $h = 2r$ ($r^3 = \frac{V}{2\pi}$) | Diameter equals height; DAY 11 Lec #9, TH #20, #62 |
| Right circular cone, fixed $V$, min lateral area *(p. 191 #28)* | $\frac{1}{3}\pi r^2 h = V$ | $h = \sqrt{2}\,r$ | Same ratio maximizes $V$ for fixed $S_{\text{lat}}$ *(p. 191 #29)* |
| Right circular cone, fixed slant height $s$, max $V$ *(p. 192 #30–31)* | $r^2 + h^2 = s^2$ | $h = s/\sqrt{3}$, $\tan\theta = \sqrt{2}$ | $\theta$ is half-apex angle |
| Cylinder inscribed in sphere $R$, max $V$ *(p. 192 #34)* | $r^2 + (h/2)^2 = R^2$ | $h = \frac{2R}{\sqrt{3}}$, $V_c = \frac{1}{\sqrt{3}}V_{\text{sphere}}$ | Maximizes $V_c$[^capote-34-min]; DAY 11 TH #94 |
| Cylinder inscribed in cone ($r, h$), max $V$ *(p. 193 #35)* | $\frac{x}{r} = \frac{h - y}{h}$ | $y = \frac{h}{3}$, $x = \frac{2}{3}r$, $V_{\text{cyl}} = \frac{4}{9}V_{\text{cone}}$ | DAY 11 TH #86 |
| Cone inscribed in sphere $R$, max $V$ or max $S_{\text{lat}}$ *(p. 194 #36–37)* | $r^2 = y(2R - y)$ | $y = \frac{4}{3}R$ | Maximizes **both** $V$ and $S_{\text{lat}}$[^capote-37-cone] |
| Cone circumscribing sphere $R$, min $V$ *(p. 193 #32)* | Sphere tangent inside | $\sin\theta = \frac{1}{3}$ | $\theta$ is half-apex angle |

![[c1-4-06-optimization-geometry-inscribed.png|560]]
*Geometric optimization prototypes: (a) folding an open-top box from a $12 \times 12\text{ in}$ square sheet; (b) largest rectangle inscribed in an ellipse; (c) maximum-volume cylinder inscribed in a sphere.*

> [!example] Worked Example 7. Number problems, fencing, open box, and poster margins
> **(a)** The sum of two positive numbers is $10$. Find the numbers that maximize their product *(Capote & Mandawe pp. 179–181, both methods)*, and find the minimum sum of the square of one number and the cube of the other *(DAY 11 Lecture #6)*.[^lec6-round]  
> **(b)** An $800\text{ m}^2$ rectangular lot is to be fenced on three sides along an existing straight wall. Find the optimal dimensions and minimum fence length *(DAY 11 Take-Home #22)*.  
> **(c)** An open box is formed from a $12\text{ in} \times 12\text{ in}$ square sheet by cutting equal $x \times x$ squares from the corners and folding up the sides. Find the cut $x$ and maximum volume *(DAY 11 Lecture #30)*.  
> **(d)** A poster contains $100\text{ in}^2$ of printed area surrounded by $4\text{ in}$ top/bottom margins and $2\text{ in}$ side margins. Find the overall poster dimensions that minimize total area *(DAY 11 Take-Home #39)*.
>
> **Basis.** Express the objective in one variable using the constraint (plus comparison in (a)), set the first derivative to zero, and verify the sign of the second derivative.
>
> **(a) Two positive numbers with $x + y = 10$:**
> *Maximize $P = xy$ by elimination by comparison:*
> Differentiate $P = xy$ with $dP/dx = 0$:
> $$0 = x\frac{dy}{dx} + y \implies \frac{dy}{dx} = -\frac{y}{x}$$
> Differentiate $x + y = 10$:
> $$1 + \frac{dy}{dx} = 0 \implies \frac{dy}{dx} = -1$$
> Equate $\dfrac{dy}{dx}$:
> $$-\frac{y}{x} = -1 \implies y = x \implies x = 5,\; y = 5,\; P_{\max} = 25$$
>
> *Minimize $S = x^2 + y^3$ with $x = 10 - y$ ($0 < y < 10$):*
> $$S(y) = (10 - y)^2 + y^3$$
> Differentiate:
> $$S'(y) = -2(10 - y) + 3y^2 = 3y^2 + 2y - 20 = 0$$
> Positive root:
> $$y = \frac{-2 + \sqrt{4 + 240}}{6} = \frac{-2 + \sqrt{244}}{6} \approx 2.2701$$
> Then $x = 10 - 2.2701 = 7.7299$, $S''(y) = 6y + 2 > 0$ (minimum), and:
> $$S_{\min} = (7.7299)^2 + (2.2701)^3 = 59.7514 + 11.6986 = 71.450$$
>
> **(b) Three-sided fence enclosing $A = 800\text{ m}^2$:**
> Let $x$ be the side parallel to the wall and $y$ the two perpendicular sides, so $xy = 800$ and $L = x + 2y$:
> $$L(y) = \frac{800}{y} + 2y \implies L'(y) = -\frac{800}{y^2} + 2 = 0 \implies y^2 = 400 \implies y = 20\text{ m}$$
> Then $x = \dfrac{800}{20} = 40\text{ m}$ (confirming $x = 2y$) and $L_{\min} = 40 + 2(20) = 80\text{ m}$.
>
> **(c) Open-top box from $12\text{ in} \times 12\text{ in}$ sheet ($0 < x < 6$):**
> $$V(x) = x(12 - 2x)^2 = 4x^3 - 48x^2 + 144x$$
> Differentiate:
> $$V'(x) = 12x^2 - 96x + 144 = 12(x - 2)(x - 6) = 0 \implies x = 2\text{ in} \quad (\text{since } x < 6)$$
> Verify $V''(2) = 24(2) - 96 = -48 < 0$ (maximum):
> $$V_{\max} = 2(12 - 4)^2 = 2(64) = 128\text{ in}^3$$
>
> **(d) Poster with $100\text{ in}^2$ picture and margins:**
> Let the printed area have width $w$ and height $h$, so $wh = 100 \implies h = 100/w$. Overall width is $w + 4$ and overall height is $h + 8$:
> $$A(w) = (w + 4)\left(\frac{100}{w} + 8\right) = 132 + 8w + \frac{400}{w}$$
> Differentiate:
> $$A'(w) = 8 - \frac{400}{w^2} = 0 \implies w^2 = 50 \implies w = 5\sqrt{2} \approx 7.071\text{ in}$$
> Then $h = \dfrac{100}{5\sqrt{2}} = 10\sqrt{2} \approx 14.142\text{ in}$. Overall poster dimensions:
> $$W = 7.071 + 4 = 11.07\text{ in}, \qquad H = 14.142 + 8 = 22.14\text{ in}$$
>
> > [!success] Answer
> > (a) Max product at $\boxed{x = 5,\; y = 5}$; min $x^2 + y^3$ is $\boxed{71.450}$ at $x \approx 7.730,\; y \approx 2.270$  
> > (b) Dimensions $\boxed{40\text{ m} \times 20\text{ m}}$, minimum fence $\boxed{80\text{ m}}$  
> > (c) Cut $\boxed{x = 2\text{ in}}$, maximum volume $\boxed{128\text{ in}^3}$  
> > (d) Overall dimensions $\boxed{11.07\text{ in} \times 22.14\text{ in}}$

> [!example] Worked Example 8. Inscribed figures and optimal pressure/storage vessels
> **(a)** Find the area of the largest rectangle inscribed in the ellipse $4x^2 + 9y^2 = 36$ *(DAY 11 Take-Home #13)*.  
> **(b)** Find the height of the right circular cylinder of maximum volume inscribed in a sphere of radius $10\text{ cm}$ *(DAY 11 Take-Home #94)*.  
> **(c)** A closed cylindrical container has volume $128\pi\text{ m}^3$. Find its minimum total surface area *(DAY 11 Take-Home #62)*.  
> **(d)** A $3000\text{ ft}^3$ storage tank consists of a cylindrical body of length $L$ and two hemispherical ends. Fabricating the hemispherical ends costs twice as much per square foot as the cylindrical wall. Find $L$ that minimizes total cost *(DAY 11 Lecture #32)*.
>
> **Basis.** Relate radius and height via the geometric or volume constraint, differentiate cost or volume, and verify the extremum.
>
> **(a) Rectangle in ellipse $4x^2 + 9y^2 = 36$:**
> Divide by $36$: $\dfrac{x^2}{9} + \dfrac{y^2}{4} = 1$, so $a = 3$, $b = 2$.
> Using the first-quadrant corner $(x, y)$, the rectangle has width $2x$ and height $2y$, so $A = 4xy$.
> From $\dfrac{x^2}{9} + \dfrac{y^2}{4} = 1$, maximize $A^2 = 16x^2 y^2 = 16x^2 \cdot 4\left(1 - \dfrac{x^2}{9}\right) = 64\left(x^2 - \dfrac{x^4}{9}\right)$:
> $$\frac{d(A^2)}{dx} = 64\left(2x - \frac{4x^3}{9}\right) = 0 \implies x^2 = \frac{9}{2} \implies x = \frac{3}{\sqrt{2}}$$
> Then $y = \dfrac{2}{\sqrt{2}}$, and $A_{\max} = 4\left(\dfrac{3}{\sqrt{2}}\right)\left(\dfrac{2}{\sqrt{2}}\right) = 12\text{ sq. units}$ (matching $2ab = 2(3)(2) = 12$).
>
> **(b) Cylinder in sphere ($R = 10\text{ cm}$):**
> From $r^2 + (h/2)^2 = R^2 = 100$, we have $r^2 = 100 - \dfrac{h^2}{4}$:
> $$V(h) = \pi r^2 h = \pi\left(100h - \frac{h^3}{4}\right)$$
> Differentiate:
> $$V'(h) = \pi\left(100 - \frac{3h^2}{4}\right) = 0 \implies h^2 = \frac{400}{3} \implies h = \frac{20}{\sqrt{3}} \approx 11.55\text{ cm}$$
>
> **(c) Closed cylinder ($V = 128\pi\text{ m}^3$):**
> For minimum area of a closed cylinder, $h = 2r$, or directly from $V = \pi r^2 h = 128\pi \implies h = 128/r^2$:
> $$S(r) = 2\pi r^2 + 2\pi r\left(\frac{128}{r^2}\right) = 2\pi r^2 + \frac{256\pi}{r}$$
> $$S'(r) = 4\pi r - \frac{256\pi}{r^2} = 0 \implies r^3 = 64 \implies r = 4\text{ m},\; h = 8\text{ m}$$
> $$S_{\min} = 2\pi(4)^2 + 2\pi(4)(8) = 32\pi + 64\pi = 96\pi\text{ m}^2$$
>
> **(d) Capsule tank ($V = 3000\text{ ft}^3$, end cost $= 2k$, wall cost $= k$ per $\text{ft}^2$):**
> Total volume is the cylinder plus one full sphere:
> $$V = \pi r^2 L + \frac{4}{3}\pi r^3 = 3000 \implies L = \frac{3000}{\pi r^2} - \frac{4}{3}r$$
> Total cost ($S_{\text{cyl}} = 2\pi r L$, $S_{\text{ends}} = 4\pi r^2$):
> $$C(r) = k(2\pi r L) + 2k(4\pi r^2) = k\left(\frac{6000}{r} - \frac{8}{3}\pi r^2 + 8\pi r^2\right) = k\left(\frac{6000}{r} + \frac{16}{3}\pi r^2\right)$$
> Differentiate and set $C'(r) = 0$:
> $$-\frac{6000}{r^2} + \frac{32}{3}\pi r = 0 \implies r^3 = \frac{18000}{32\pi} = \frac{1125}{2\pi} \approx 179.049 \implies r \approx 5.636\text{ ft}$$
> Substitute back into $L$:
> $$L = \frac{3000}{\pi(5.6363)^2} - \frac{4}{3}(5.6363) = 30.060 - 7.515 = 22.545\text{ ft}$$
> Notice the exact optimal proportion for $2\times$ end cost is $L = 4r$.
>
> > [!success] Answer
> > (a) $\boxed{12\text{ sq. units}}$  
> > (b) $\boxed{11.55\text{ cm}}$  
> > (c) $\boxed{96\pi\text{ m}^2}$  
> > (d) $\boxed{L = 22.55\text{ ft}}$ (choice $22.5\text{ ft}$)

### 4.3 Economics, beam strength, shortest distance, and minimum-time paths

Engineering and economics optimization problems often hide a unit mismatch (cost per hour vs. cost per mile), a sign reversal in a revenue/cost polynomial, or a geometric shortest-distance simplification:
- **Cost per unit distance or per item:** if hourly operating cost is $C_{\text{hr}}(v)$ in $\text{PHP/h}$ and speed is $v$ in $\text{mi/h}$, then **cost per mile** is $C_{\text{mi}}(v) = \dfrac{C_{\text{hr}}(v)}{v}$ *(DAY 11 Take-Home #19)*.
- **Beam strength and stiffness:** for a rectangular timber beam of breadth $b$ and depth $d$, flexural **strength** is proportional to $b d^2$ (section modulus $S = bd^2/6$), whereas **stiffness** (resistance to deflection) is proportional to $b d^3$ (moment of inertia $I = bd^3/12$). From a circular log of diameter $D$ ($b^2 + d^2 = D^2$), strongest gives $d = \sqrt{2}\,b$, while stiffest gives $d = \sqrt{3}\,b$ *(DAY 11 Take-Home #31; Capote & Mandawe p. 187 #14)*.
- **Shortest distance from $(x_0, y_0)$ to a curve $y = f(x)$:** minimize the **squared** distance $D^2 = (x - x_0)^2 + (y - y_0)^2$ to eliminate the square root; geometrically, the shortest segment meets the curve along its **normal line** *(DAY 11 Take-Home #14, #29–30)*. For a circle, the shortest distance from an external point $P$ is simply $|PC| - R$ along the line through center $C$.
- **Minimum wire / Fermat's principle (Snell's law):** minimizing total path length $L = \sqrt{h_1^2 + x^2} + \sqrt{h_2^2 + (a - x)^2}$ sets $\dfrac{x}{\sqrt{h_1^2 + x^2}} = \dfrac{a - x}{\sqrt{h_2^2 + (a - x)^2}}$ (equal angles, $\cos\alpha_1 = \cos\alpha_2$), giving $\dfrac{h_1}{x} = \dfrac{h_2}{a - x} \implies x = \dfrac{a h_1}{h_1 + h_2}$ *(DAY 11 Lecture #10, Take-Home #65; Capote & Mandawe p. 193 #33)*. When velocities $v_1 \neq v_2$ differ across two media, minimizing total travel time $T = L_1/v_1 + L_2/v_2$ yields **Snell's law** $\dfrac{\sin\theta_1}{v_1} = \dfrac{\sin\theta_2}{v_2}$.

![[c1-4-07-optimization-cost-beam-snell.png|560]]
*Applied optimization models: (a) locomotive cost per mile balancing fuel ($v/25$) and fixed overhead ($100/v$); (b) stiffest rectangular beam ($d = \sqrt{3}\,b$) cut from a circular log; (c) minimum wire path between two posts satisfying equal reflection angles.*

> [!example] Worked Example 9. Cost and profit optimization
> **(a)** The cost of fuel for a locomotive is proportional to the square of its speed $v$ and is PHP $25/\text{h}$ at $v = 25\text{ mph}$. Other fixed costs are PHP $100/\text{h}$ regardless of speed. Find the speed that minimizes cost per mile *(DAY 11 Take-Home #19)*.  
> **(b)** Production cost is $C(x) = x^2 - 4000x + 50$. Find the quantity $x$ for minimum cost *(DAY 11 Lecture #4, Take-Home #66; DAY 10 Take-Home #22)*.[^th79-sign]  
> **(c)** Given profit $P(x) = 200{,}000 - x - \left(\dfrac{1.1}{1 + x}\right)^8$ for production $x \ge 0$, find the maximum profit *(DAY 11 Take-Home #9)*.
>
> **Basis.** Build the exact per-mile cost function in (a), check $C'' > 0$ for convexity in (b), and solve $P'(x) = 0$ on $x \ge 0$ in (c).
>
> **(a) Locomotive minimum cost per mile:**
> Fuel cost per hour is $C_f = k v^2$. At $v = 25\text{ mph}$, $25 = k(25)^2 \implies k = \dfrac{1}{25}$.
> Total hourly cost is $\dfrac{v^2}{25} + 100$ ($\text{PHP/h}$). Divide by $v$ ($\text{mi/h}$) to get cost per mile:
> $$C_{\text{mi}}(v) = \frac{v}{25} + \frac{100}{v}$$
> Differentiate with respect to $v$:
> $$C_{\text{mi}}'(v) = \frac{1}{25} - \frac{100}{v^2} = 0 \implies v^2 = 2500 \implies v = 50\text{ mph}$$
> Since $C_{\text{mi}}''(50) = 200/50^3 > 0$, $v = 50\text{ mph}$ gives the minimum cost of $\text{PHP } 4/\text{mi}$.
>
> **(b) Quadratic cost $C(x) = x^2 - 4000x + 50$:**
> $$C'(x) = 2x - 4000 = 0 \implies x = 2000\text{ units}$$
> Since $C''(x) = 2 > 0$, this is a global minimum.
>
> **(c) Profit $P(x) = 200{,}000 - x - (1.1)^8(1 + x)^{-8}$ ($x \ge 0$):**
> Differentiate:
> $$P'(x) = -1 + 8\frac{(1.1)^8}{(1 + x)^9} = 0 \implies (1 + x)^9 = 8(1.1)^8 = 17.14871$$
> Solve for $x$:
> $$x = (17.14871)^{1/9} - 1 = 1.3713 - 1 = 0.3713$$
> Since $P''(x) = -72(1.1)^8 (1 + x)^{-10} < 0$, $x \approx 0.3713$ gives the global maximum:
> $$P_{\max} = 200{,}000 - 0.3713 - \left(\frac{1.1}{1.3713}\right)^8 = 200{,}000 - 0.3713 - 0.1714 = 199{,}999.46 \approx 200{,}000$$
>
> > [!success] Answer
> > (a) $\boxed{50\text{ mph}}$  
> > (b) $\boxed{2000\text{ units}}$  
> > (c) $\boxed{199{,}999.46}$ (board choice $\boxed{200{,}000}$)

> [!example] Worked Example 10. Beam stiffness, shortest distance, viewing angle, and minimum-time endpoint trap
> **(a)** The stiffness of a rectangular beam is proportional to $b d^3$. Find the depth-to-breadth ratio of the stiffest beam cut from a circular log of diameter $D$ *(DAY 11 Take-Home #31)*.  
> **(b)** Find the point on $x^2 = 2y$ nearest to $(4, 1)$ *(DAY 11 Take-Home #30)* and the shortest distance from $(6, 0)$ to $y^2 = 8x$ *(DAY 11 Take-Home #29)*.  
> **(c)** Two posts $8\text{ m}$ and $12\text{ m}$ high are $15\text{ m}$ apart. A wire runs from the top of the first post to a ground stake and up to the top of the second post. Where should the stake be placed to minimize wire length *(DAY 11 Take-Home #65; Lecture #10)*?  
> **(d)** A man at point $A$ on a circular lake of radius $1\text{ mi}$ wants to reach diametrically opposite point $B$. He can row at $3\text{ mph}$ and jog along the shore at $6\text{ mph}$. At what angle $\theta$ with the diameter $AB$ should he row to minimize total travel time *(DAY 11 Lecture #31)*?[^lake-typo]
>
> **Basis.** Optimize $b d^3$ under $b^2 + d^2 = D^2$, minimize $D^2$ for distance, use similar right triangles for reflection, and test both $T'(\theta) = 0$ and the endpoints $\theta \in [0, \pi/2]$ in (d).
>
> **(a) Stiffest beam ($S = k b d^3$ with $b^2 + d^2 = D^2$):**
> Substitute $d^2 = D^2 - b^2$, or maximize $S^2 = k^2 b^2 (D^2 - b^2)^3$:
> $$\frac{d(S^2)}{db} = k^2\left[2b(D^2 - b^2)^3 + b^2 \cdot 3(D^2 - b^2)^2(-2b)\right] = 2k^2 b(D^2 - b^2)^2\left[(D^2 - b^2) - 3b^2\right] = 0$$
> Setting $D^2 - 4b^2 = 0$ gives $b = D/2$, so:
> $$d^2 = D^2 - b^2 = 4b^2 - b^2 = 3b^2 \implies d = \sqrt{3}\,b$$
>
> **(b) Nearest point and shortest distance to parabolas:**
> - For $x^2 = 2y$ ($y = x^2/2$) and $(4, 1)$:
> $$D^2(x) = (x - 4)^2 + \left(\frac{x^2}{2} - 1\right)^2$$
> $$\frac{d(D^2)}{dx} = 2(x - 4) + 2\left(\frac{x^2}{2} - 1\right)x = x^3 - 8 = 0 \implies x = 2$$
> Thus $y = \dfrac{2^2}{2} = 2$, so the nearest point is $(2, 2)$.
> - For $y^2 = 8x$ and $(6, 0)$ ($x \ge 0$):
> $$D^2(x) = (x - 6)^2 + y^2 = (x - 6)^2 + 8x = x^2 - 4x + 36$$
> $$\frac{d(D^2)}{dx} = 2x - 4 = 0 \implies x = 2$$
> Minimum squared distance is $D^2(2) = (2 - 6)^2 + 8(2) = 16 + 16 = 32$, so $D_{\min} = \sqrt{32} = 4\sqrt{2} \approx 5.657$.
>
> **(c) Minimum wire between $8\text{ m}$ and $12\text{ m}$ posts $15\text{ m}$ apart:**
> Let $x$ be the ground distance from the $8\text{ m}$ post to the stake:
> $$L(x) = \sqrt{x^2 + 8^2} + \sqrt{(15 - x)^2 + 12^2}$$
> Differentiate and set $L'(x) = 0$:
> $$\frac{x}{\sqrt{x^2 + 64}} - \frac{15 - x}{\sqrt{(15 - x)^2 + 144}} = 0 \implies \frac{x}{8} = \frac{15 - x}{12}$$
> Solve for $x$:
> $$12x = 120 - 8x \implies 20x = 120 \implies x = 6\text{ m}$$
>
> **(d) Circular lake endpoint trap ($R = 1\text{ mi}$, $v_{\text{row}} = 3\text{ mph}$, $v_{\text{jog}} = 6\text{ mph}$):**
> If he rows at angle $\theta \in [0, \pi/2]$ from diameter $AB$ to shore point $C$, chord $AC$ has length $2R\cos\theta = 2\cos\theta$, and the central angle of remaining arc $CB$ is $2\theta$, giving arc length $2R\theta = 2\theta$:
> $$T(\theta) = \frac{2\cos\theta}{3} + \frac{2\theta}{6} = \frac{2}{3}\cos\theta + \frac{1}{3}\theta$$
> Differentiate:
> $$T'(\theta) = -\frac{2}{3}\sin\theta + \frac{1}{3} = 0 \implies \sin\theta = \frac{1}{2} \implies \theta = \frac{\pi}{6}\text{ rad } (30^\circ)$$
> Check the second derivative at $\theta = \pi/6$:
> $$T''\!\left(\frac{\pi}{6}\right) = -\frac{2}{3}\cos\frac{\pi}{6} = -\frac{\sqrt{3}}{3} < 0$$
> Thus $\theta = 30^\circ$ is a **local maximum** of travel time ($T(30^\circ) \approx 0.752\text{ h}$), **not** a minimum! Compare the endpoints of $[0, \pi/2]$:
> - Row straight across ($\theta = 0$): $T(0) = \dfrac{2}{3} \approx 0.667\text{ h}$.
> - Jog all the way around the shore ($\theta = \pi/2 = 90^\circ$): $T(\pi/2) = \dfrac{\pi}{6} \approx 0.524\text{ h}$.
> Because he jogs twice as fast as he rows, the shortest time is achieved at the endpoint $\theta = 90^\circ$ (jog the entire semicircle without rowing).
>
> > [!success] Answer
> > (a) $\boxed{d = \sqrt{3}\,b}$  
> > (b) Nearest point $\boxed{(2, 2)}$; shortest distance $\boxed{4\sqrt{2} \approx 5.657}$  
> > (c) $\boxed{x = 6\text{ m}}$ from the shorter ($8\text{ m}$) post  
> > (d) $\boxed{\theta = 90^\circ}$ (jog the entire shore path in $\pi/6 \approx 0.524\text{ h}$; $\theta = 30^\circ$ maximizes time)

---

## 5. Self-checks

> [!question]- 1. Why is $x = 0$ NOT a critical number of $y = x + \dfrac{1}{x}$, even though $y' = 1 - \dfrac{1}{x^2}$ is undefined at $x = 0$?
> > [!success]- Answer
> > A critical number $c$ must lie inside the **domain** of $f$. Because $y = x + 1/x$ has a vertical asymptote at $x = 0$ and $f(0)$ is undefined, $0$ is excluded from the domain and is not a critical number (though $x = 0$ must still be placed on the $f'$ and $f''$ sign charts as a boundary where sign changes can occur).

> [!question]- 2. Suppose $f'(2) = 0$ and $f''(2) = 0$. Can you conclude that $(2, f(2))$ is a point of inflection?
> > [!success]- Answer
> > **No.** $f''(2) = 0$ means the Second Derivative Test is inconclusive, and it does not automatically imply an inflection point. For example, $f(x) = (x - 2)^4$ has $f'(2) = 0$ and $f''(2) = 0$, yet $f''(x) = 12(x - 2)^2 > 0$ on both sides of $2$, so $(2, 0)$ is a local minimum. Always check whether $f'$ or $f''$ changes sign across $x = 2$.

> [!question]- 3. A rational function $f(x) = \dfrac{x^2 + 3x + 5}{x - 1}$ has $\deg(\text{num}) = 2$ and $\deg(\text{den}) = 1$. Does it have a horizontal asymptote? What asymptotes does it have?
> > [!success]- Answer
> > No horizontal asymptote ($\deg(\text{num}) > \deg(\text{den})$). Dividing gives $f(x) = x + 4 + \dfrac{9}{x - 1}$, so it has a vertical asymptote at $x = 1$ and a slant asymptote at $y = x + 4$.

> [!question]- 4. A $10\text{ m}$ ladder slides down a vertical wall while its foot is pulled outward at $1.5\text{ m/s}$. When finding $\dfrac{dy}{dt}$ at $x = 6\text{ m}$, why is substituting $x = 6$ before differentiating wrong?
> > [!success]- Answer
> > Substituting $x = 6$ before differentiating turns $6^2 + y^2 = 100$ into $y = 8$ (a constant) and forces $\dfrac{dy}{dt} = 0$. Only true constants (such as ladder length $10\text{ m}$) may be substituted before taking $\dfrac{d}{dt}$; changing quantities ($x$ and $y$) must remain variables until after differentiation.

> [!question]- 5. In a conical funnel of total height $8\text{ in}$ and top radius $4\text{ in}$, water drains so that the surface is $2\text{ in}$ from the top. What value of $h$ goes into $\dfrac{dV}{dt} = \dfrac{\pi}{4}h^2\dfrac{dh}{dt}$?
> > [!success]- Answer
> > $h = 8 - 2 = 6\text{ in}$, because $h$ in the volume formula $V = \frac{1}{3}\pi r^2 h$ measures water depth upward from the vertex at the bottom rather than distance downward from the open rim.

> [!question]- 6. DAY 11 Take-Home #79 prints cost $C(x) = 40x - 0.02x^2 - 600$ and asks how many units minimize cost. Why does setting $C'(x) = 0$ fail to give a minimum here?
> > [!success]- Answer
> > Setting $C'(x) = 40 - 0.04x = 0$ gives $x = 1000$, but $C''(x) = -0.04 < 0$, which is a **maximum** of the downward-opening parabola, not a minimum. The problem statement contains a sign typo in the quadratic term (likely intended $+0.02x^2$).

> [!question]- 7. What is the geometric difference between optimizing the strength ($b d^2$) and optimizing the stiffness ($b d^3$) of a rectangular beam cut from a circular log?
> > [!success]- Answer
> > Stiffness weights depth $d$ to the third power instead of the second, favoring an even taller, narrower cross-section: $b^2 + d^2 = D^2$ gives $d = \sqrt{2}\,b$ for **maximum strength**, whereas $d = \sqrt{3}\,b$ gives **maximum stiffness**.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Local extrema and inflection points of a given curve
- **Spot it:** "find the maximum/minimum point" or "locate the point of inflection of $y = f(x)$".
- **3-Minute Steps:**
  1. Compute $f'(x)$ and $f''(x)$ immediately.
  2. For extrema: solve $f'(x) = 0$ (and note domain points where $f'$ DNE), then plug each root into $f''(x)$ ($f'' < 0 \implies$ max, $f'' > 0 \implies$ min).
  3. For inflection: solve $f''(x) = 0$ (for cubics, $x = -b/(3a)$ directly) and verify $f''$ changes sign.
  4. Substitute $x$ back into the **original** $f(x)$ when coordinates $(x, y)$ are asked.
- **Traps & conventions:** reporting only $x$ when $(x, y)$ is asked; reporting a point where $f''(c) = 0$ without checking sign change ($y = x^4$ has no inflection); assuming $y' = 0$ at an inflection point.
- **Sanity check:** for a cubic with both extrema, confirm the inflection $x$-value equals the average $(x_{\max} + x_{\min})/2$.

### Pattern 2: Absolute (global) extrema on a closed interval $[a, b]$
- **Spot it:** "minimum and maximum values of $f(x)$ on $[a, b]$" (or loosely written "$(a, b)$" in board reviewers).
- **3-Minute Steps:**
  1. Solve $f'(x) = 0$ (and check $f'$ DNE) and keep **only** roots inside $(a, b)$.
  2. Evaluate $f(x)$ at those interior critical numbers **and** at both endpoints $x = a$ and $x = b$.
  3. Pick the smallest and largest numbers from that list.
- **Traps & conventions:** forgetting to evaluate endpoints $f(a)$ and $f(b)$; keeping a critical number outside $[a, b]$; forgetting that a function can have its maximum at a boundary when $f'$ has no sign change on the domain.
- **Sanity check:** verify $f(x_{\min}) \le f(x) \le f(x_{\max})$ at a quick test point inside $(a, b)$.

### Pattern 3: Related rates — conical vessels, cylinders, spheres, and shadows
- **Spot it:** "water pouring into/out of a conical tank/funnel", "sand pile", "spherical balloon/snowball", or "lamp post and shadow".
- **3-Minute Steps:**
  1. For cones: relate $r$ to $h$ via similar triangles ($r/h = R/H$), plug into $V = \frac{1}{3}\pi r^2 h$ to get $V = k h^3$, then differentiate $dV/dt = 3k h^2 (dh/dt)$.
  2. For spheres: remember $\dfrac{dS}{dt} = \dfrac{2}{r}\dfrac{dV}{dt}$ directly links surface-area rate and volume rate.
  3. For shadows: write $\dfrac{s}{h} = \dfrac{x + s}{H}$, solve $s = \dfrac{h}{H - h}x$, then differentiate ($\dfrac{ds}{dt}$ for shadow lengthening, $\dfrac{dx}{dt} + \dfrac{ds}{dt}$ for shadow tip speed).
- **Traps & conventions:** using distance from the **top** rim instead of water depth $h$ from the vertex; confusing shadow length rate $ds/dt$ with shadow tip speed $d(x+s)/dt$; negative sign missing when volume/radius is shrinking.
- **Sanity check:** check units ($\text{ft}^3/\text{min} \div \text{ft}^2 = \text{ft/min}$) and sign (draining $\implies dh/dt < 0$).

### Pattern 4: Related rates — right triangles, moving vehicles, and angular rates
- **Spot it:** "ladder leaning against wall", "boat pulled to wharf", "two vehicles/ships separating", "kite string angle", or "revolving light along shore".
- **3-Minute Steps:**
  1. Write $x^2 + y^2 = s^2$ (or Law of Cosines $s^2 = x^2 + y^2 - 2xy\cos\gamma$ for non-right angles) keeping **all** changing sides as variables.
  2. Differentiate: $x\dot{x} + y\dot{y} = s\dot{s}$ (or trig form $\dot{x} = D\sec^2\theta\,\dot{\theta}$).
  3. Convert mixed speeds (`km/h` $\to$ `m/s`, `rev/s` $\to$ `rad/s` via $\times 2\pi$), solve for the missing static side by Pythagoras, and solve for the target rate.
- **Traps & conventions:** forgetting `rev/s` $\times 2\pi = \text{rad/s}$; mixing `km/h` and `m/s`; plugging in instantaneous lengths before differentiating.
- **Sanity check:** when a constant-length ladder is pushed inward ($\dot{x} < 0$), the top must rise ($\dot{y} > 0$).

### Pattern 5: Geometric optimization (boxes, fences, and inscribed shapes)
- **Spot it:** "largest rectangle in semicircle/ellipse/triangle", "most economical fence", "open box from square sheet", or "cylinder/cone of max volume or min area".
- **3-Minute Steps:**
  1. Check if the geometry matches a verified board proportion from Section 4.2 (e.g., closed cylinder $h = 2r$; open cylinder $h = r$; 3-sided fence $x = 2y$; rectangle in ellipse $A = 2ab$; cylinder in sphere $h = 2R/\sqrt{3}$).
  2. If not (or if costs differ on faces/ends, as in DAY 11 Lecture #32), write the exact objective and constraint, eliminate one variable (or use comparison), and set $Q' = 0$.
- **Traps & conventions:** applying an open-top formula ($x^3 = 2V$) to a closed box ($x^3 = V$), or equal-cost formulas when ends/bases cost $2\times$ the walls; mistaking half-width $x$ for full width $2x$ in inscribed ellipse/semicircle rectangles.
- **Sanity check:** verify units and confirm $Q''$ has the right sign ($Q'' < 0$ for max, $Q'' > 0$ for min).

### Pattern 6: Cost per mile, beam strength/stiffness, shortest distance, and minimum-path problems
- **Spot it:** "cost per mile", "strongest/stiffest beam from log", "shortest distance from point to curve", "minimum wire between two poles", or "shortest time (row + jog)".
- **3-Minute Steps:**
  1. **Cost per mile:** divide hourly cost ($\text{PHP/h}$) by speed $v$ ($\text{mi/h}$) before differentiating.
  2. **Beams:** strongest uses $bd^2 \implies d = \sqrt{2}\,b$; stiffest uses $bd^3 \implies d = \sqrt{3}\,b$.
  3. **Shortest distance:** minimize $D^2 = (x - x_0)^2 + (f(x) - y_0)^2$ (skip the square root until the end); for a circle, compute $|PC| - R$.
  4. **Minimum wire / time:** set $L'(x) = 0$ (or $T'(\theta) = 0$) **and always check domain endpoints** $\theta = 0, \pi/2$!
- **Traps & conventions:** minimizing hourly cost instead of cost per mile; confusing strength ($bd^2$) with stiffness ($bd^3$); accepting an interior critical point that is actually a local **maximum** of travel time (circular lake problem).
- **Sanity check:** compare the objective value at your critical point against the domain endpoints to be certain it is the true optimum.

---

## Appendix A. Formula sheet

**Derivative tests and inflection** *(Capote & Mandawe pp. 181–182)*:
- Critical number $c$ in domain of $f$: $f'(c) = 0$ or $f'(c)$ DNE.
- First Derivative Test: $f'$ changes $+ \to -$ at $c \implies$ local max; $- \to + \implies$ local min.
- Second Derivative Test (when $f'(c) = 0$): $f''(c) < 0 \implies$ local max; $f''(c) > 0 \implies$ local min; $f''(c) = 0 \implies$ inconclusive.
- Inflection point: point where concavity changes ($f''$ reverses sign across $c$, usually $f''(c) = 0$ or DNE). Cubic $ax^3 + bx^2 + cx + d$ inflection: $x = -\dfrac{b}{3a}$.

**Asymptotes for curve sketching** *(from [[M1B.1 Limits and Continuity]])*:
- Vertical asymptote $x = a$: $\lim_{x \to a^\pm} f(x) = \pm\infty$.
- Horizontal asymptote $y = L$: $\lim_{x \to \pm\infty} f(x) = L$.
- Slant asymptote $y = mx + b$ for $P(x)/Q(x)$ when $\deg(P) = \deg(Q) + 1$: quotient of long division.

**Core related-rates formulas** *(Capote & Mandawe pp. 183–184)*:
- Cylinder ($r$ constant): $V = \pi r^2 h \implies \dfrac{dV}{dt} = \pi r^2\dfrac{dh}{dt}$.
- Sphere: $V = \dfrac{4}{3}\pi r^3$, $S = 4\pi r^2 \implies \dfrac{dV}{dt} = 4\pi r^2\dfrac{dr}{dt}$, $\dfrac{dS}{dt} = 8\pi r\dfrac{dr}{dt} = \dfrac{2}{r}\dfrac{dV}{dt}$.
- Cone ($r/h = R/H$): $V = \dfrac{1}{3}\pi\left(\dfrac{R}{H}\right)^2 h^3 \implies \dfrac{dV}{dt} = \pi\left(\dfrac{R}{H}\right)^2 h^2\dfrac{dh}{dt}$.
- Shadow ($H$ lamp, $h$ person): $s = \dfrac{h}{H - h}x \implies \dfrac{ds}{dt} = \dfrac{h}{H - h}\dfrac{dx}{dt}$, tip speed $= \dfrac{dx}{dt} + \dfrac{ds}{dt}$.
- Right triangle: $x^2 + y^2 = s^2 \implies x\dfrac{dx}{dt} + y\dfrac{dy}{dt} = s\dfrac{ds}{dt}$.
- Revolving beam at distance $D$: $x = D\tan\theta \implies \dfrac{dx}{dt} = D\sec^2\theta\,\dfrac{d\theta}{dt}$ ($\theta$ in radians).

**High-frequency optimization formulas** *(Capote & Mandawe pp. 184–194)*:
- Fencing 3 sides along wall (area $A$): $x = 2y$, $L_{\min} = 2\sqrt{2A}$.
- Open-top box from $a \times a$ sheet: $V(x) = x(a - 2x)^2$, optimal cut $x = a/6$.
- Open-top square-base box (fixed $V$): $x^3 = 2V$ ($x = 2y$). Closed square-base box: $x^3 = V$ (cube).
- Open cylinder (fixed $V$): $h = r$. Closed cylinder (fixed $V$): $h = 2r$ ($r^3 = V/(2\pi)$).
- Rectangle in semicircle ($R$): $A_{\max} = R^2$ (width $R\sqrt{2}$, height $R/\sqrt{2}$).
- Rectangle in ellipse ($\frac{x^2}{a^2} + \frac{y^2}{b^2} = 1$): $A_{\max} = 2ab$, $A_{\text{ellipse}}/A_{\text{rect}} = \pi/2$.
- Cylinder in sphere ($R$): $h = \dfrac{2R}{\sqrt{3}}$, $V_c = \dfrac{1}{\sqrt{3}}V_{\text{sphere}}$.
- Cylinder in cone ($r, h$): $h_c = \dfrac{h}{3}$, $r_c = \dfrac{2}{3}r$, $V_c = \dfrac{4}{9}V_{\text{cone}}$.
- Cone in sphere ($R$), max volume and max lateral area: $y = \dfrac{4}{3}R$.
- Beam from circular log ($D$): max strength ($bd^2$) $\implies d = \sqrt{2}\,b$; max stiffness ($bd^3$) $\implies d = \sqrt{3}\,b$.
- Minimum wire between posts $h_1, h_2$ spaced $a$ apart: $x = \dfrac{a h_1}{h_1 + h_2}$.
- Shortest rod around $90^\circ$ corner ($a, b$): $L^{2/3} = a^{2/3} + b^{2/3}$.
- Maximum viewing angle above eye ($h_1, h_2$): $x = \sqrt{h_1 h_2}$.

---

## Appendix B. Board traps

1. **Substituting snapshot numbers before differentiating in related rates.** Always differentiate the symbolic relation with respect to $t$ first; only true geometric constants may be plugged in beforehand.
2. **Reading funnel water depth from the rim instead of the vertex.** If an $8\text{ in}$ deep inverted cone has water "$2\text{ in}$ from the top," use $h = 6\text{ in}$ in $V = \frac{1}{3}\pi r^2 h$.
3. **Confusing shadow lengthening rate with shadow-tip speed.** Lengthening rate is $\dfrac{ds}{dt}$; tip speed relative to the lamp post is $\dfrac{dx}{dt} + \dfrac{ds}{dt}$.
4. **Using $\text{rev/s}$ or $\text{rpm}$ directly in $\sec^2\theta\,\frac{d\theta}{dt}$.** Convert revolutions to radians first by multiplying by $2\pi$ (and dividing by $60$ if in $\text{rpm}$).
5. **Assuming $f''(c) = 0$ always marks an inflection point.** Concavity must reverse across $c$; $y = x^4$ has $y''(0) = 0$ at a local minimum rather than an inflection point.
6. **Stopping when $f''(c) = 0$ in the Second Derivative Test.** That test is inconclusive when $f''(c) = 0$; use the First Derivative Test instead.
7. **Treating an undefined domain point as a critical number.** Vertical asymptotes like $x = 0$ for $y = x + 1/x$ are excluded from the domain and cannot be local extrema.
8. **Forgetting endpoints in closed-interval or restricted-domain extrema.** Functions like $y = -x^3 + 3x$ ($x \ge 1$) or the circular-lake rowing/jogging time attain their global optimum at a boundary endpoint instead of an interior $f' = 0$ root.
9. **Accepting a critical point without checking $Q''$ (min vs. max trap).** Setting $T'(\theta) = 0$ in the circular-lake problem gives $\theta = 30^\circ$, which is a **maximum** of travel time, while DAY 11 Take-Home #79 prints a downward cost parabola whose stationary point is also a maximum.
10. **Applying equal-cost or closed-vessel shortcuts to open or weighted-cost tanks.** An open square box obeys $x^3 = 2V$ (not $x^3 = V$), and a tank whose hemispherical ends cost $2\times$ the cylindrical shell obeys $L = 4r$ rather than $L = 0$.
11. **Confusing beam strength ($b d^2$) with beam stiffness ($b d^3$).** Strongest beam from a log has $d = \sqrt{2}\,b$; stiffest beam has $d = \sqrt{3}\,b$.
12. **Minimizing hourly cost instead of cost per mile.** Always divide total hourly cost ($\text{PHP/h}$) by speed $v$ ($\text{mi/h}$) when optimizing cost per mile.
13. **Mixing `km/h` with `m/s` or inches with feet.** Convert all lengths and rates to a consistent unit system before substituting into Pythagorean or volume rate equations.
14. **Capote & Mandawe printing slips on pp. 181–194.** Watch for the four printed slips footnoted in this pack: the stem $y = x^3 - 3x + 6$ vs. $x^3 - 3x^2 + 6$ (p. 181), "maximum" instead of "minimum" fence in #15 (p. 187), "minimum" instead of "maximum" cylinder volume in #34 (p. 192), and $y = \frac{5}{4}R$ instead of $y = \frac{4}{3}R$ for maximum cone lateral area in #37 (p. 194).

---

## Appendix C. Source index

| Source | Location | Used in |
|---|---|---|
| Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 7 | book pp. 179–194 (PDF pp. 101–108: Sections XVIII–XX and Optimization Relations) | Sections 1.3, 3.1–3.2, 4.1–4.3; Examples 2, 4, 7, 10; Appendices A, B |
| Capote & Mandawe, Ch. 7 | book pp. 164–178 (PDF pp. 93–100) | not used here (rules in Pack 2; differential geometry in Pack 3; differentials, Newton, L'Hôpital in Pack 5; series in Calculus 2; partials in Pack 6) |
| DAY 10 Differential Calculus 1, Lecture Problems | problems 18–20, 23–27 | Sections 1.1–1.3, 2.2; Examples 1, 2, 3 |
| DAY 10 Differential Calculus 1, Lecture Problems | remaining problems (1–17, 21–22, 28) | not used here (rules/partials/limits/Newton/slopes in Packs 1–3, 5–6) |
| DAY 10 Differential Calculus 1, Take-Home Problems | problems 7, 17, 21–22, 32, 45–46, 55, 67, 82, 95, 97 | Sections 1.1–1.3, 2.2, 4.2–4.3; Examples 2, 3, 9 |
| DAY 10 Differential Calculus 1, Take-Home Problems | remaining problems | not used here (limits, rules, slopes, partials in Packs 1–3, 5–6) |
| DAY 11 Differential Calculus 2, Lecture Problems | problems 4–25, 30–32 | Sections 1.1, 3.2–3.4, 4.2–4.3; Examples 4–8, 10 |
| DAY 11 Differential Calculus 2, Lecture Problems | problems 1–3, 26–29 | not used here (tangents/normals/curvature in Pack 3; differentials in Pack 5) |
| DAY 11 Differential Calculus 2, Take-Home Problems | problems 3–5, 7–14, 16, 18–23, 26, 28–31, 35–36, 38–40, 42–43, 45, 48–56, 59, 61–66, 71–72, 74–75, 77–82, 85–89, 91–94, 96–100 | Sections 1.1, 3.2–3.4, 4.2–4.3; Examples 1, 4–10 |
| DAY 11 Differential Calculus 2, Take-Home Problems | remaining problems (1–2, 6, 15, 17, 24–25, 27, 32–34, 37, 41, 44, 46–47, 57–58, 60, 67–70, 73, 76, 83–84, 90, 95) | not used here (limits, rules, tangents/normals/curvature in Packs 1–3; differentials in Pack 5) |
| Standard first-calculus-course theory | standard proofs and workflows | Sections 1.1–1.3, 2.1–2.2, 3.3–3.4, 4.1–4.3; Examples 1, 3, 5, 6, 8, 9, 10 |

[^open-interval-23]: DAY 10 Lecture #23 and DAY 11 Take-Home #7 print the interval as $(-2, 2)$ with parentheses while listing Option A as $-47, 33$ (which are $f(-2)$ and $f(2)$). Strictly on an open interval $(-2, 2)$, those endpoint bounds are infimum and supremum values that are never attained; the board problem treats the interval as closed $[-2, 2]$ per the Extreme Value Theorem. *(DAY 10 Lecture #23, DAY 11 Take-Home #7)*
[^capote-cubic-typo]: Capote & Mandawe (p. 181, bottom example) prints the curve equation as $y = x^3 - 3x + 6$ in the problem stem, then immediately differentiates and solves $y = x^3 - 3x^2 + 6$ on pp. 181–182 to obtain critical points $(0, 6)$, $(2, 2)$ and inflection point $(1, 4)$. *(Capote & Mandawe pp. 181–182)*
[^balloon-unit-typo]: DAY 11 Lecture #13 and Take-Home #80 print the answer choices for $dS/dt$ with units `ft3/sec` instead of `ft2/sec`; surface area rate has dimensions of area per unit time ($\text{ft}^2/\text{s}$). *(DAY 11 Lecture #13, Take-Home #80)*
[^capote-15-max]: Capote & Mandawe (p. 187, item #15) prints "For the total length of fence to be maximum when area is given: $y = \frac{2}{3}x$." With fixed area $xy = A$ and one internal divider ($L = 2x + 3y$), $y = \frac{2}{3}x$ gives the **minimum** total fence length ($L'' > 0$); total fence has no finite upper bound. *(Capote & Mandawe p. 187)*
[^capote-37b-label]: Capote & Mandawe (p. 194, second item numbered 37) labels the full bottom edge of the inscribed rectangle as $x$ in the sketch while printing $x = y = r/\sqrt{2}$ and $A = r^2$. For $A = r^2$ to hold, $x$ in the formula is the **half-base** ($2x = r\sqrt{2}$ is the full width). *(Capote & Mandawe p. 194)*
[^capote-24-open]: Capote & Mandawe (p. 191, item #24) prints $x^3 = 2V$ for a square-base rectangular box of given volume $V$ without stating that the top is open. An open-top box minimizes $x^2 + 4V/x$ at $x^3 = 2V$, whereas a closed square-base box minimizes $2x^2 + 4V/x$ at $x^3 = V$ (a cube). *(Capote & Mandawe p. 191)*
[^capote-34-min]: Capote & Mandawe (p. 192, item #34) prints "**Minimum** volume of a right circular cylinder inscribed in a sphere of radius $r$" next to $V_c = \frac{4}{\sqrt{27}}\pi R^3 = \frac{1}{\sqrt{3}}V_{\text{sphere}}$. That expression is the **maximum** inscribed cylinder volume (minimum volume approaches $0$). *(Capote & Mandawe p. 192)*
[^capote-37-cone]: Capote & Mandawe (p. 194, first item numbered 37) prints $y = \frac{5}{4}R$ for the altitude of a right circular cone of maximum convex (lateral) surface area inscribed in a sphere of radius $R$. Exact differentiation of $S_{\text{lat}} = \pi r s = \pi\sqrt{2R}\,y\sqrt{2R - y}$ gives $d[y^2(2R - y)]/dy = 4Ry - 3y^2 = 0 \implies y = \frac{4}{3}R$ (the same altitude that maximizes inscribed volume; total surface area $S_{\text{lat}} + \pi r^2$ peaks near $y \approx 1.180R$). *(Capote & Mandawe p. 194)*
[^lec6-round]: DAY 11 Lecture #6 prints Option C as `71.457`; solving $3y^2 + 2y - 20 = 0$ gives $y = (-1 + \sqrt{61})/3 \approx 2.27008$, $x \approx 7.72992$, and $S_{\min} = x^2 + y^3 \approx 71.4500$. *(DAY 11 Lecture #6)*
[^th79-sign]: DAY 11 Take-Home #79 prints $C = 40x - 0.02x^2 - 600$ and asks for minimum cost ($1000$ units in Option C). Because $C''(x) = -0.04 < 0$, $x = 1000$ is actually a **maximum** of the printed function (the quadratic term was likely intended to be $+0.02x^2$, or a revenue/profit curve). *(DAY 11 Take-Home #79)*
[^lake-typo]: DAY 11 Lecture #31 misprints the jogging speed as `g mi/hr` (standard board versions give `6 mi/hr`), and prints `73.23`, `45.12`, `35.12`, `23.45` as choices. At jogging speed $6\text{ mph}$ and rowing speed $3\text{ mph}$, $T'(\theta) = 0$ yields $\theta = 30^\circ$, which fails the Second Derivative Test ($T''(30^\circ) < 0$, a local maximum of time); the true minimum time occurs at the endpoint $\theta = 90^\circ$ (jogging the entire semicircle). *(DAY 11 Lecture #31)*
