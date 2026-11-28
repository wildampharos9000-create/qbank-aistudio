---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Calculus 1
semester: 1st Year - 1st Semester
topic: "Differential calculus"
subtopic: ["Derivatives & rules", "Limits", "Maxima, minima & applications"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 7 Differential Calculus (book pp. 173, 176-177: the differential, Newton's method, indeterminate forms, L'Hospital's rule, limits involving infinity)"
  - "DAY 10 Differential Calculus 1, Lecture Problems (problems 15-17, 28)"
  - "DAY 10 Differential Calculus 1, Take-Home Problems (problems 5-6, 24, 29-31, 33-34, 54, 56-58, 61, 74, 80, 94, 96, 98, 100)"
  - "DAY 11 Differential Calculus 2, Lecture Problems (problems 25-27)"
  - "DAY 11 Differential Calculus 2, Take-Home Problems (problems 1-2, 6, 40-41, 70-71, 76, 84)"
tags:
  - Differential-calculus
  - Differentials
  - Linear-approximation
  - Error-propagation
  - Newton-Raphson
  - Indeterminate-forms
  - LHopital-rule
---

# Differentials, Newton-Raphson, and indeterminate forms

> [!abstract] Overview
> - **Section 1 (Differentials, linear approximation, and error propagation):** definition of $dy = f'(x)\,dx$, geometric gap between $\Delta y$ and $dy$, tangent-line linearization $L(x)$, and absolute, relative, and maximum error bounds in mensuration formulas.
> - **Section 2 (Newton-Raphson method for root-finding):** tangent-line derivation of $x_{n+1} = x_n - f(x_n)/f'(x_n)$, step-counted board iterations, multi-step root finding, and convergence failures ($f'(x_n) = 0$, poor starting values, cycling, and divergence).
> - **Section 3 (L'Hôpital's rule for $0/0$ and $\infty/\infty$):** statement and Cauchy Mean Value Theorem justification (without Taylor series), repeated differentiation, growth hierarchy at infinity, and common misapplication pitfalls.
> - **Section 4 (Transforming other indeterminate forms):** reciprocal rewrites for $0 \cdot \infty$, common-denominator and conjugate reductions for $\infty - \infty$, and logarithmic transformations for $0^0$, $1^\infty$, and $\infty^0$.
> - **Worked examples and review tools:** 11 multi-part worked examples, 7 folded self-checks, the 3-Minute Solving Guide, Appendix A (formula sheet), Appendix B (board traps), and Appendix C (source index). Taylor series belong to Calculus 2 (roadmap 6.5); convergence order and general numerical solvers belong to Advanced Engineering Mathematics (roadmap 8.7).

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 7 (book pp. 173, 176–177, cited as Capote & Mandawe p. NN); DAY 10 *Differential Calculus 1* Lecture and Take-Home Problems; and DAY 11 *Differential Calculus 2* Lecture and Take-Home Problems (cited by day and problem number). Standard first-calculus-course derivations supply the Cauchy Mean Value Theorem proof, Newton-Raphson convergence analysis, and transformation rules for indeterminate products, differences, and powers where the Philippine reviewer prints only summary formulas.

**How to read this pack.** Sections 1 and 2 use the tangent line at a point to approximate function increments and locate roots numerically. Sections 3 and 4 extend the limit tools from [[M1B.1 Limits and Continuity]] using derivatives to resolve all seven indeterminate forms. Read the 3-Minute Solving Guide before Appendix A when drilling timed problems.

**Assumed background.** Limit laws, special trigonometric/exponential limits, and one-sided limits ([[M1B.1 Limits and Continuity]]); algebraic, trigonometric, exponential, and logarithmic derivatives ([[M1B.2 Differentiation Fundamentals and Techniques]]); tangent lines and Cauchy's Generalized Mean Value Theorem ([[M1B.3 Differential Geometry of Plane Curves and Foundational Theorems]]); concavity and local extrema ([[M1B.4 Curve Sketching, Rates and Optimization]]).

---

## 1. Differentials, linear approximation, and error propagation

### 1.1 Definition and geometric meaning of differentials

In [[M1B.2 Differentiation Fundamentals and Techniques]], the symbol $\dfrac{dy}{dx}$ acted as a single notation for the derivative $f'(x)$. Separating $dx$ and $dy$ into individual quantities defines the **differential**, which turns the tangent line at a point into an explicit calculator for small increments *(Capote & Mandawe p. 173, Section X)*.

> [!info] Differentials ($dx$ and $dy$)
> Let $y = f(x)$ be differentiable on an open interval containing $x$.
> - The **differential of the independent variable**, $dx$, is any nonzero real increment $\Delta x$:
> $$dx = \Delta x$$
> - The **differential of the dependent variable**, $dy$, is the linear rise along the tangent line over the run $dx$:
> $$dy = f'(x)\,dx \qquad \text{or} \qquad dy = \left(\frac{dy}{dx}\right)dx$$
> - The **exact increment** of the function is $\Delta y = f(x + \Delta x) - f(x)$.
>
> *(Capote & Mandawe p. 173)*

Geometrically, at $P(a, f(a))$, both the curve $y = f(x)$ and its tangent line pass through $P$. When $x$ shifts from $a$ to $a + \Delta x$:
- $\Delta y = f(a + \Delta x) - f(a)$ measures the vertical change **along the curve**.
- $dy = f'(a)\,dx$ measures the vertical change **along the tangent line**.

Because the tangent line stays close to a smooth curve near $P$, $dy$ approximates $\Delta y$ when $|\Delta x|$ is small relative to the curvature of $f$. The approximation error is $|\Delta y - dy|$, which vanishes faster than $\Delta x$ as $\Delta x \to 0$:
$$\lim_{\Delta x \to 0} \frac{\Delta y - dy}{\Delta x} = \lim_{\Delta x \to 0} \left(\frac{f(a + \Delta x) - f(a)}{\Delta x} - f'(a)\right) = f'(a) - f'(a) = 0$$

> [!tip] Quick fact
> - **Exact vs. differential change:** $\Delta y = dy$ holds identically for all $\Delta x$ when $f(x) = mx + b$ is linear, because $f''(x) = 0$ everywhere.
> - **Concavity determines the sign of the error:** if $f$ is concave up ($f''(a) > 0$), the curve bends above its tangent line, so $dy < \Delta y$ (the tangent underestimates $f$). If $f$ is concave down ($f''(a) < 0$), $dy > \Delta y$ (the tangent overestimates $f$).
> - **Large steps break $dy \approx \Delta y$:** when a question asks for the exact increase over a large interval (such as $\Delta x = 1$ near a turning point) without saying "approximate" or "using differentials," compute $\Delta y = f(x_2) - f(x_1)$ directly.

![[c1-5-01.png|560]]
*(a) Geometric gap between exact change $\Delta y$ along $y = f(x)$ and linear differential $dy = f'(a)\,dx$ along the tangent line. (b) On $f(x) = (3\sqrt{x} - 4)^2$ from $x = 2$ to $x = 3$ (DAY 11 Take-Home #6), the large step $\Delta x = 1$ near the vertex $(16/9, 0)$ causes $df(2) = 0.515$ to miss the exact increase $\Delta f = 1.372$ by more than a factor of two.*

> [!example] Worked Example 1. Exact change $\Delta y$ versus differential $dy$
> Compute the requested change in each case:  
> **(a)** Find the change in $y$ if $y = 2x - 3$ as $x$ changes from $3.3$ to $3.5$ *(DAY 10 Take-Home #96)*.  
> **(b)** A point moves along the parabola $y^2 = 3x$. Find the approximate change in its distance from the origin as $x$ changes from $1$ to $1.1$ *(DAY 11 Take-Home #84)*.  
> **(c)** If $f(x) = (3\sqrt{x} - 4)^2$, find how much $f(x)$ increases as $x$ goes from $2$ to $3$ *(DAY 11 Take-Home #6)*.
>
> **Basis.** Use $dy = f'(x)\,dx$ when the function is linear or when an approximate change over a small step is requested; compute exact $\Delta f = f(b) - f(a)$ when $\Delta x$ is large and no differential approximation is asked.
>
> **(a) Linear function $y = 2x - 3$ from $x_1 = 3.3$ to $x_2 = 3.5$:**
> Compute the increment $dx = \Delta x$:
> $$dx = 3.5 - 3.3 = 0.2$$
> Differentiate and multiply by $dx$:
> $$\frac{dy}{dx} = 2 \implies dy = 2(0.2) = 0.4$$
> Check exact change: $\Delta y = [2(3.5) - 3] - [2(3.3) - 3] = 4.0 - 3.6 = 0.4$. Both agree identically because $y$ is linear.
>
> **(b) Distance to origin along $y^2 = 3x$ from $x = 1$ to $x = 1.1$:**
> Express distance $D$ from $(0, 0)$ to $(x, y)$ as a function of $x$ alone using $y^2 = 3x$:
> $$D(x) = \sqrt{x^2 + y^2} = \sqrt{x^2 + 3x}$$
> Differentiate with respect to $x$:
> $$\frac{dD}{dx} = \frac{2x + 3}{2\sqrt{x^2 + 3x}}$$
> Evaluate at $x = 1$ with $dx = 1.1 - 1 = 0.1$:
> $$dD = \frac{2(1) + 3}{2\sqrt{1^2 + 3(1)}}(0.1) = \frac{5}{2\sqrt{4}}(0.1) = \frac{5}{4}(0.1) = 0.125$$
> For comparison, the exact change is $\Delta D = \sqrt{1.1^2 + 3.3} - \sqrt{4} = \sqrt{4.51} - 2 \approx 0.1237$.
>
> **(c) Exact increase of $f(x) = (3\sqrt{x} - 4)^2$ from $x = 2$ to $x = 3$:**
> Evaluate $f(2)$ and $f(3)$ directly because $\Delta x = 1$ is large relative to $x = 2$ and the vertex $(16/9, 0)$ sits nearby:
> $$f(2) = (3\sqrt{2} - 4)^2 = (4.24264 - 4)^2 = 0.058875$$
> $$f(3) = (3\sqrt{3} - 4)^2 = (5.19615 - 4)^2 = 1.430781$$
> Subtract to find the exact increase:
> $$\Delta f = f(3) - f(2) = 1.430781 - 0.058875 = 1.3719 \approx 1.372$$
>
> > [!success] Answer
> > (a) $\boxed{\Delta y = dy = 0.4}$  
> > (b) $\boxed{dD = 0.125}$  
> > (c) $\boxed{\Delta f \approx 1.372}$ (exact increase; $df(2) \approx 0.515$ fails because $\Delta x = 1$ is too large)

---

### 1.2 Linear approximation

Rewriting $f(a + dx) \approx f(a) + dy$ in terms of $x = a + dx$ produces the **linearization** (tangent-line approximation) of $f$ centered at $a$.

> [!info] Linearization (Linear Approximation)
> If $f$ is differentiable at $x = a$, the **linearization** of $f$ at $a$ is the tangent line function:
> $$L(x) = f(a) + f'(a)(x - a)$$
> The **linear approximation** near $a$ is:
> $$f(x) \approx L(x) = f(a) + f'(a)(x - a)$$

For manual calculation without a scientific calculator, pick the anchor $a$ as the closest point to $x$ where both $f(a)$ and $f'(a)$ evaluate to exact, simple numbers. When $f$ is a trigonometric or inverse trigonometric function, $x - a = dx$ must be converted to **radians**, because all standard derivative formulas ($\frac{d}{dx}\sin x = \cos x$, $\frac{d}{dx}\cos x = -\sin x$) hold only in radian measure.

> [!tip] Quick fact
> - **Standard small-angle linearizations around $a = 0$** (for $|x| \ll 1$, $x$ in radians):
>   - $\sin x \approx x$
>   - $\cos x \approx 1$ (tangent slope is $0$ at $a = 0$)
>   - $\tan x \approx x$
>   - $e^x \approx 1 + x$
>   - $\ln(1 + x) \approx x$
>   - $(1 + x)^k \approx 1 + kx$ (binomial linearization; e.g. $\sqrt{1 + x} \approx 1 + \frac{x}{2}$)
> - **Degree-to-radian conversion for differentials:** $1^\circ = \dfrac{\pi}{180} \approx 0.017453\text{ rad}$. Never multiply $f'(a)$ by $\Delta\theta$ in degrees.

> [!example] Worked Example 2. Linear approximations of radicals and trigonometric values
> Use linear approximation $L(x) = f(a) + f'(a)(x - a)$ to estimate:  
> **(a)** $\sqrt{25.4}$ and $\sqrt[3]{8.12}$;  
> **(b)** $\cos 59^\circ$.
>
> **Basis.** Choose a nearby exact value $a$, compute $f(a)$ and $f'(a)$, and keep angles in radians.
>
> **(a) Radicals $\sqrt{25.4}$ and $\sqrt[3]{8.12}$:**
> - For $f(x) = \sqrt{x}$ near $a = 25$ ($dx = 25.4 - 25 = 0.4$):
> $$f(25) = \sqrt{25} = 5, \qquad f'(x) = \frac{1}{2\sqrt{x}} \implies f'(25) = \frac{1}{2(5)} = 0.1$$
> $$\sqrt{25.4} \approx 5 + 0.1(0.4) = 5.04$$
> Exact check: $\sqrt{25.4} = 5.03984$, and because $f''(x) = -\frac{1}{4}x^{-3/2} < 0$, the tangent overestimates slightly ($5.04 > 5.03984$).
> - For $g(x) = x^{1/3}$ near $a = 8$ ($dx = 8.12 - 8 = 0.12$):
> $$g(8) = 2, \qquad g'(x) = \frac{1}{3x^{2/3}} \implies g'(8) = \frac{1}{3(4)} = \frac{1}{12}$$
> $$\sqrt[3]{8.12} \approx 2 + \frac{1}{12}(0.12) = 2.01$$
> Exact check: $\sqrt[3]{8.12} = 2.00995$.
>
> **(b) Trigonometric value $\cos 59^\circ$:**
> Choose anchor $a = 60^\circ = \dfrac{\pi}{3}\text{ rad}$ and convert the step $\Delta x = -1^\circ$ to radians:
> $$dx = -1^\circ \times \frac{\pi\text{ rad}}{180^\circ} = -\frac{\pi}{180}\text{ rad} \approx -0.017453\text{ rad}$$
> Evaluate $f(x) = \cos x$ and $f'(x) = -\sin x$ at $a = \pi/3$:
> $$f\!\left(\frac{\pi}{3}\right) = \cos\frac{\pi}{3} = 0.5, \qquad f'\!\left(\frac{\pi}{3}\right) = -\sin\frac{\pi}{3} = -\frac{\sqrt{3}}{2} \approx -0.866025$$
> Apply the linear approximation:
> $$\cos 59^\circ \approx 0.5 + \left(-\frac{\sqrt{3}}{2}\right)\left(-\frac{\pi}{180}\right) = 0.5 + 0.015115 = 0.5151$$
> Exact check: $\cos 59^\circ = 0.51504$.
>
> > [!success] Answer
> > (a) $\sqrt{25.4} \approx \boxed{5.04}$, $\sqrt[3]{8.12} \approx \boxed{2.01}$  
> > (b) $\cos 59^\circ \approx \boxed{0.5151}$

---

### 1.3 Error propagation: absolute, relative, and percentage error

In laboratory and surveying measurements, an instrument gives an observed dimension $x$ with a tolerance $\pm dx$. Differentials convert input measurement tolerances into approximate output error bounds for computed areas, volumes, stresses, or flow rates.

> [!info] Absolute, relative, and percentage error
> If a quantity $Q = f(x)$ is computed from a measured value $x$ having error $\Delta x \approx dx$:
> - **Approximate absolute error:** $dQ = f'(x)\,dx$ (carries the same units as $Q$).
> - **Relative (fractional) error:** $\dfrac{dQ}{Q} = \dfrac{f'(x)\,dx}{f(x)}$ (dimensionless ratio).
> - **Percentage error:** $\dfrac{dQ}{Q} \times 100\%$ (expresses relative error as a percent).

For formulas built from products, quotients, and powers, taking the natural logarithm before differentiating turns powers into constant multipliers and avoids messy product rules:
$$Q = c\,x^m y^n z^{-p} \implies \ln Q = \ln c + m\ln x + n\ln y - p\ln z$$
Differentiating gives the **relative error propagation identity**:
$$\frac{dQ}{Q} = m\frac{dx}{x} + n\frac{dy}{y} - p\frac{dz}{z}$$
When each measured variable $x_i$ has an independent tolerance $\pm |\Delta x_i|$ whose signs are unknown, the **worst-case (maximum) error bound** adds the absolute values of every term so negative signs cannot cancel positive errors:
$$|dQ|_{\max} = \sum_{i} \left|\frac{\partial Q}{\partial x_i}\right| |\Delta x_i|, \qquad \left|\frac{dQ}{Q}\right|_{\max} = |m|\left|\frac{dx}{x}\right| + |n|\left|\frac{dy}{y}\right| + |p|\left|\frac{dz}{z}\right|$$

> [!tip] Quick fact
> - **Radius vs. diameter relative error:** because $r = D/2$, $dr/r = dD/D$ identically. Thus for a sphere ($V = \frac{4}{3}\pi r^3 = \frac{1}{6}\pi D^3$), $\dfrac{dV}{V} = 3\dfrac{dr}{r} = 3\dfrac{dD}{D}$: a $1\%$ error in radius or diameter causes a **$3\%$** error in volume and a **$2\%$** error in surface area.
> - **Unit consistency in mensuration error:** if box edges are given in feet and the tolerance is given in inches (such as $\pm 1/16\text{ in}$), convert the tolerance to feet ($\div 12$) before multiplying by the face areas in $\text{ft}^2$.
> - **Relative vs. percentage wording trap:** a relative error of $0.006$ equals a percentage error of $0.6\%$. Always verify whether an exam option prints a decimal fraction or a percent.

![[c1-5-02.png|560]]
*(a) Geometric interpretation of first-order error: expanding side $x$ by $dx$ adds thin slabs $dA = 2x\,dx$ (or $dV = 3x^2\,dx$ for a cube) while dropping second-order corner terms $(dx)^2$. (b) Power-law magnification in a sphere: relative error in volume scales at $3\times$ the relative radius error; the marked point shows DAY 11 Lecture #26 ($0.4\% \to 1.2\%$, $r = 5\text{ in}$, $dr = 0.02\text{ in}$).*

> [!example] Worked Example 3. Single-variable error propagation and tolerance limits
> Solve the following board problems using differentials:  
> **(a)** The radius of a sphere is measured as $5\text{ in}$ with a possible error of $0.02\text{ in}$. Find the approximate error and percentage error in the computed volume *(DAY 11 Lecture #26)*.  
> **(b)** If there is an error of $\pm 0.04\text{ cm}$ in measuring the **diameter** of a sphere, find the approximate percentage error in its volume when the radius is $10\text{ cm}$ *(DAY 11 Take-Home #2)*.  
> **(c)** Find the allowable error in measuring the edge of a cube intended to hold $8\text{ m}^3$ if the error in the computed volume must not exceed $0.03\text{ m}^3$ *(DAY 11 Take-Home #76)*.  
> **(d)** If $x$ increases uniformly at $0.001$ per unit time, find the rate of increase of $(1 + x)^3$ when $x = 9$ *(DAY 11 Lecture #25, Take-Home #40)*; repeat when $dx/dt = 0.002\text{ ft/s}$ at $x = 8\text{ ft}$ *(DAY 11 Take-Home #71)*.[^th71-units]
>
> **Basis.** Express $V$ (or $y$) in terms of the single measured variable, differentiate, and separate absolute error ($dV$) from relative/percentage error ($dV/V$).
>
> **(a) Sphere volume error ($r = 5\text{ in}$, $dr = \pm 0.02\text{ in}$):**
> Write the volume formula and differentiate with respect to $r$:
> $$V = \frac{4}{3}\pi r^3 \implies dV = 4\pi r^2\,dr$$
> Substitute $r = 5\text{ in}$ and $dr = \pm 0.02\text{ in}$:
> $$dV = 4\pi (5\text{ in})^2 (\pm 0.02\text{ in}) = \pm 2\pi\text{ in}^3 \approx \pm 6.283\text{ in}^3$$
> Compute relative and percentage error:
> $$\frac{dV}{V} = 3\frac{dr}{r} = 3\left(\frac{\pm 0.02\text{ in}}{5\text{ in}}\right) = \pm 0.012 \implies \pm 1.2\%$$
>
> **(b) Sphere percentage error from diameter tolerance ($dD = \pm 0.04\text{ cm}$, $r = 10\text{ cm}$):**
> Convert radius to diameter so $D$ and $dD$ match:
> $$D = 2r = 2(10\text{ cm}) = 20\text{ cm}$$
> Apply the logarithmic differential of $V = \frac{1}{6}\pi D^3$:
> $$\frac{dV}{V} = 3\frac{dD}{D} = 3\left(\frac{\pm 0.04\text{ cm}}{20\text{ cm}}\right) = \pm 0.006$$
> Multiply by $100\%$ for percentage error:
> $$\text{Percentage error} = \pm 0.006 \times 100\% = \pm 0.6\%$$
>
> **(c) Allowable cube edge error ($V = 8\text{ m}^3$, $|dV| \le 0.03\text{ m}^3$):**
> Find the nominal edge $x$ of the cube:
> $$x = V^{1/3} = (8\text{ m}^3)^{1/3} = 2\text{ m}$$
> Differentiate $V = x^3$ and solve for $|dx|$:
> $$dV = 3x^2\,dx \implies |dx| = \frac{|dV|}{3x^2} = \frac{0.03\text{ m}^3}{3(2\text{ m})^2} = \frac{0.03}{12}\text{ m} = 0.0025\text{ m}$$
>
> **(d) Rate of change via differentials ($y = (1 + x)^3$):**
> Divide $dy = 3(1 + x)^2\,dx$ by $dt$ to get $\dfrac{dy}{dt} = 3(1 + x)^2\dfrac{dx}{dt}$:
> - At $x = 9$ with $\dfrac{dx}{dt} = 0.001$:
> $$\frac{dy}{dt} = 3(1 + 9)^2(0.001) = 3(100)(0.001) = 0.3\text{ per unit time}$$
> - At $x = 8\text{ ft}$ with $\dfrac{dx}{dt} = 0.002\text{ ft/s}$:
> $$\frac{dy}{dt} = 3(1 + 8)^2(0.002) = 3(81)(0.002) = 0.486$$
>
> > [!success] Answer
> > (a) $\boxed{dV = \pm 2\pi \approx \pm 6.283\text{ in}^3}$, percentage error $\boxed{\pm 1.2\%}$  
> > (b) $\boxed{\pm 0.6\%}$ (note: $\pm 0.006$ is the relative error, not the percent)  
> > (c) $\boxed{|dx| \le 0.0025\text{ m}}$  
> > (d) $\boxed{0.3}$ at $x = 9$; $\boxed{0.486}$ at $x = 8$

> [!example] Worked Example 4. Multi-variable maximum error in rectangular solids
> Estimate the error in volume for a rectangular box with independent edge tolerances:  
> **(a)** The dimensions of a closed rectangular box are measured as $3\text{ ft}$, $4\text{ ft}$, and $5\text{ ft}$, with a possible error of $\pm \frac{1}{16}\text{ in}$ in each measurement. Approximate the maximum error in the calculated volume in $\text{ft}^3$ *(DAY 11 Lecture #27)*.  
> **(b)** A rectangular parallelepiped is measured with length $5\text{ cm}$, width $3\text{ cm}$, and thickness $2\text{ cm}$, with errors of $0.01\text{ cm}$, $0.002\text{ cm}$, and $0.001\text{ cm}$, respectively. Find the relative and percentage error in the computed volume *(DAY 11 Take-Home #41)*.[^th41-pct]
>
> **Basis.** For $V = xyz$, apply the total differential $dV = yz\,dx + xz\,dy + xy\,dz$ and take absolute values of each term for the maximum error bound.
>
> **(a) Box $3\text{ ft} \times 4\text{ ft} \times 5\text{ ft}$ with $\pm \frac{1}{16}\text{ in}$ edge tolerance:**
> Convert the edge tolerance from inches to feet:
> $$|dx| = |dy| = |dz| = \frac{1}{16}\text{ in} \times \frac{1\text{ ft}}{12\text{ in}} = \frac{1}{192}\text{ ft}$$
> Substitute $x = 3\text{ ft}$, $y = 4\text{ ft}$, $z = 5\text{ ft}$ into the maximum volume differential:
> $$|dV|_{\max} = (yz + xz + xy)|dx| = \bigl((4)(5) + (3)(5) + (3)(4)\bigr)\text{ ft}^2 \left(\frac{1}{192}\text{ ft}\right)$$
> $$|dV|_{\max} = (20 + 15 + 12)\left(\frac{1}{192}\right)\text{ ft}^3 = \frac{47}{192}\text{ ft}^3 \approx 0.2448\text{ ft}^3$$
>
> **(b) Parallelepiped $5\text{ cm} \times 3\text{ cm} \times 2\text{ cm}$ with errors $0.01, 0.002, 0.001\text{ cm}$:**
> Apply the logarithmic relative-error identity for $V = LWT$:
> $$\frac{dV}{V} = \frac{dL}{L} + \frac{dW}{W} + \frac{dT}{T} = \frac{0.01\text{ cm}}{5\text{ cm}} + \frac{0.002\text{ cm}}{3\text{ cm}} + \frac{0.001\text{ cm}}{2\text{ cm}}$$
> Compute each term:
> $$\frac{dV}{V} = 0.002 + 0.000667 + 0.0005 = 0.003167 \approx 0.0032$$
> Multiply by $100\%$ for the percentage error:
> $$\text{Percentage error} = 0.003167 \times 100\% \approx 0.32\%$$
>
> > [!success] Answer
> > (a) $\boxed{\pm \dfrac{47}{192}\text{ ft}^3 \approx \pm 0.2448\text{ ft}^3}$  
> > (b) Relative error $\boxed{0.0032}$; percentage error $\boxed{0.32\%}$

---

## 2. Newton-Raphson method for root-finding

### 2.1 Tangent-line derivation and iteration formula

Analytical algebra solves linear and quadratic equations directly, but higher-degree polynomials and transcendental equations such as $\cos x - x = 0$ have no elementary root formulas. The **Newton-Raphson method** (or Newton's method) replaces the curve $y = f(x)$ near an initial estimate $x_1$ with its tangent line and uses the $x$-intercept of that tangent line as the next approximation *(Capote & Mandawe p. 176, Section XIV)*.

Let $x_1$ be a starting trial value near a root of $f(x) = 0$, with $f'(x_1) \neq 0$. The tangent line to $y = f(x)$ at $(x_1, f(x_1))$ is:
$$y - f(x_1) = f'(x_1)(x - x_1)$$
Setting $y = 0$ locates where this tangent line crosses the $x$-axis at $x = x_2$:
$$0 - f(x_1) = f'(x_1)(x_2 - x_1) \implies x_2 = x_1 - \frac{f(x_1)}{f'(x_1)}$$
Repeating the same tangent-line projection from $x_2$ gives $x_3$, and in general from step $n$ to $n + 1$:

> [!info] Newton-Raphson Iteration Formula
> To approximate a root of $f(x) = 0$ starting from a trial value $x_1$:
> $$x_{n+1} = x_n - \frac{f(x_n)}{f'(x_n)} \qquad \bigl(f'(x_n) \neq 0\bigr)$$
> Specifically:
> $$x_2 = x_1 - \frac{f(x_1)}{f'(x_1)}, \qquad x_3 = x_2 - \frac{f(x_2)}{f'(x_2)}$$
> *(Capote & Mandawe p. 176)*

> [!tip] Quick fact
> - **Indexing convention:** Capote & Mandawe and Philippine board problems label the initial trial value **$x_1$**, the second approximation $x_2$, and the third approximation **$x_3$**. Many international textbooks label the initial guess $x_0$ instead; always count iterations explicitly from the wording ("if $9.33$ is chosen as the first approximation, find the third approximation" means compute $x_2$, then stop at $x_3$).
> - **Quadratic convergence near a simple root:** when $f'(r) \neq 0$ and $x_1$ is sufficiently close to $r$, the number of correct decimal digits roughly doubles on every step. Formal convergence-order proofs, stopping tolerances, and alternative solvers (bisection, secant, fixed-point) belong to Advanced Engineering Mathematics (roadmap 8.7).

![[c1-5-03.png|560]]
*(a) Newton-Raphson tangent iterations on $f(x) = x^3 - 2x - 5$ starting from $x_1 = 2.6$ and moving to $x_2 = 2.20$ and $x_3 = 2.100$ near the root $r \approx 2.0946$. (b) Two failure modes on $f(x) = x^3 - 2x + 2$: starting at $x_1 = 0$ enters an endless $0 \leftrightarrow 1$ cycle, while hitting the local minimum at $c = \sqrt{2/3}$ produces a horizontal tangent $f'(c) = 0$ with no $x$-intercept.*

---

### 2.2 Worked iterations and root-finding

> [!example] Worked Example 5. Step-counted board iteration (DAY 10 Lecture #28)
> Newton's method is used to find the roots of $f(x) = (x - 2)^2 - 1$. What is the **third approximation** of the root if $9.33$ is chosen as the first approximation? *(DAY 10 Lecture #28)*
>
> **Basis.** Using Philippine board indexing, $x_1 = 9.33$ is the first approximation; apply $x_{n+1} = x_n - f(x_n)/f'(x_n)$ twice to obtain $x_3$.
>
> **Step 1 — Differentiate $f(x)$:**
> $$f(x) = (x - 2)^2 - 1 \implies f'(x) = 2(x - 2)$$
>
> **Step 2 — Compute the second approximation $x_2$ from $x_1 = 9.33$:**
> $$f(9.33) = (9.33 - 2)^2 - 1 = (7.33)^2 - 1 = 53.7289 - 1 = 52.7289$$
> $$f'(9.33) = 2(7.33) = 14.66$$
> $$x_2 = 9.33 - \frac{52.7289}{14.66} = 9.33 - 3.596787 = 5.733213$$
>
> **Step 3 — Compute the third approximation $x_3$ from $x_2 = 5.733213$:**
> $$f(5.733213) = (3.733213)^2 - 1 = 13.936879 - 1 = 12.936879$$
> $$f'(5.733213) = 2(3.733213) = 7.466426$$
> $$x_3 = 5.733213 - \frac{12.936879}{7.466426} = 5.733213 - 1.732674 = 4.000539 \approx 4$$
>
> Note that the exact roots of $(x - 2)^2 - 1 = 0$ are $x = 3$ and $x = 1$. Selecting $x_3 \approx 4$ rather than the converged root $3$ is the point of the problem: $x_1 = 9.33$ was tuned so the third iterate lands at $4.0005$.
>
> > [!success] Answer
> > $\boxed{x_3 \approx 4}$ ($4.0005$)

> [!example] Worked Example 6. Solving polynomial and transcendental equations to four decimals
> Use Newton-Raphson iteration to find the specified root to four decimal places:  
> **(a)** The real root of $x^3 - 2x - 5 = 0$ starting from $x_1 = 2.0$;  
> **(b)** The root of $\cos x - x = 0$ starting from $x_1 = 0.7$ (radian mode).
>
> **Basis.** Set $f(x) = 0$, compute $f'(x)$, and iterate $x_{n+1} = x_n - f(x_n)/f'(x_n)$ until successive iterates agree to more than four decimal places.
>
> **(a) Cubic equation $f(x) = x^3 - 2x - 5 = 0$, $f'(x) = 3x^2 - 2$, $x_1 = 2.0$:**
>
> | $n$ | $x_n$ | $f(x_n)$ | $f'(x_n)$ | $x_{n+1} = x_n - \dfrac{f(x_n)}{f'(x_n)}$ |
> |---|---|---|---|---|
> | 1 | $2.000000$ | $-1.000000$ | $10.000000$ | $2.100000$ |
> | 2 | $2.100000$ | $0.061000$ | $11.230000$ | $2.094568$ |
> | 3 | $2.094568$ | $0.000186$ | $11.161647$ | $2.094551$ |
> | 4 | $2.094551$ | $0.000000$ | $11.161438$ | $2.094551$ |
>
> By $x_4$, the root stabilizes at $2.0946$.
>
> **(b) Transcendental equation $f(x) = \cos x - x = 0$, $f'(x) = -\sin x - 1$, $x_1 = 0.7\text{ rad}$:**
>
> | $n$ | $x_n$ | $f(x_n)$ | $f'(x_n)$ | $x_{n+1} = x_n - \dfrac{f(x_n)}{f'(x_n)}$ |
> |---|---|---|---|---|
> | 1 | $0.700000$ | $0.064842$ | $-1.644218$ | $0.739436$ |
> | 2 | $0.739436$ | $-0.000588$ | $-1.673872$ | $0.739085$ |
> | 3 | $0.739085$ | $-0.000000$ | $-1.673612$ | $0.739085$ |
>
> Notice how $f'(x) = -\sin x - 1$ requires radian mode; degree mode would scale $\sin x$ incorrectly and fail to converge to the fixed point $\cos r = r$.
>
> > [!success] Answer
> > (a) $\boxed{x \approx 2.0946}$  
> > (b) $\boxed{x \approx 0.7391}$

---

### 2.3 Convergence conditions and failure modes

Newton-Raphson is fast when $x_1$ is near a simple root, because tangent lines hug smooth curves closely. However, four distinct geometric failures can break convergence:

1. **Zero derivative ($f'(x_n) = 0$):** at a horizontal tangent, the iteration divides by zero; geometrically, a horizontal tangent is parallel to the $x$-axis and never intersects it. Avoid critical points of $f$ when choosing $x_1$.
2. **Poor initial guess jumping to a distant root or across an asymptote:** if $|f'(x_1)|$ is small (a nearly flat slope), the tangent line shoots far away from the local region and may converge to an unintended root or enter a region where $f$ is undefined (for example, $x < 0$ for $\ln x$). Use the Intermediate Value Theorem from [[M1B.1 Limits and Continuity]] to bracket the desired root first.
3. **Periodic oscillation (cycling):** for $f(x) = x^3 - 2x + 2$ (Figure `c1-5-03(b)`), starting at $x_1 = 0$ gives $f(0) = 2$ and $f'(0) = -2$, so $x_2 = 0 - 2/(-2) = 1$. At $x_2 = 1$, $f(1) = 1$ and $f'(1) = 1$, so $x_3 = 1 - 1/1 = 0$. The iterates alternate forever between $0$ and $1$ and never reach the real root $r \approx -1.7693$.
4. **Divergence at a vertical tangent or inflection:** for $f(x) = x^{1/3}$ (root at $r = 0$), $f'(x) = \frac{1}{3}x^{-2/3}$, so:
   $$x_{n+1} = x_n - \frac{x_n^{1/3}}{\frac{1}{3}x_n^{-2/3}} = x_n - 3x_n = -2x_n$$
   Every step doubles the distance from the root ($|x_{n+1}| = 2|x_n|$) and flips signs.

---

## 3. L'Hôpital's rule for $0/0$ and $\infty/\infty$

### 3.1 Statement and Cauchy MVT justification (without Taylor series)

Direct substitution in a quotient $\lim_{x \to a} \dfrac{f(x)}{g(x)}$ sometimes yields $\dfrac{0}{0}$ or $\dfrac{\infty}{\infty}$. Neither symbol is a number; they are **indeterminate forms** because the limit can be any real number, $\pm\infty$, or nonexistent depending on how fast $f(x)$ and $g(x)$ approach their targets *(Capote & Mandawe p. 177, Section XV)*. Factoring and special limits from [[M1B.1 Limits and Continuity]] resolve simple algebraic cases, while **L'Hôpital's rule** resolves general differentiable quotients by comparing their derivatives.

> [!info] L'Hôpital's Rule
> Suppose $f$ and $g$ are differentiable on an open interval $I$ containing $a$ (except possibly at $a$ itself), and $g'(x) \neq 0$ on $I \setminus \{a\}$. If $\lim_{x \to a} \dfrac{f(x)}{g(x)}$ produces an indeterminate form of type **$\dfrac{0}{0}$** or **$\dfrac{\infty}{\infty}$**, then:
> $$\lim_{x \to a} \frac{f(x)}{g(x)} = \lim_{x \to a} \frac{f'(x)}{g'(x)}$$
> provided the limit on the right-hand side exists (as a finite number, $+\infty$, or $-\infty$). The same rule holds for one-sided limits ($x \to a^+$, $x \to a^-$) and limits at infinity ($x \to +\infty$, $x \to -\infty$).
>
> *(Capote & Mandawe p. 177, printed as "L'Hospital's Rule")*

**Justification for the $0/0$ case via Cauchy's MVT (without Taylor series).** Assume $f$ and $g$ are continuous at $a$ with $f(a) = g(a) = 0$, differentiable near $a$, and $g'(x) \neq 0$ near $a$. For any $x \neq a$ in that neighborhood, $f$ and $g$ satisfy **Cauchy's Generalized Mean Value Theorem** from [[M1B.3 Differential Geometry of Plane Curves and Foundational Theorems]] on the interval between $a$ and $x$. Therefore, there exists a number $c$ strictly between $a$ and $x$ such that:
$$\frac{f(x) - f(a)}{g(x) - g(a)} = \frac{f'(c)}{g'(c)}$$
Because $f(a) = g(a) = 0$, the left-hand side simplifies directly to $\dfrac{f(x)}{g(x)}$:
$$\frac{f(x)}{g(x)} = \frac{f'(c)}{g'(c)}$$
As $x \to a$, the point $c$ trapped between $a$ and $x$ is squeezed toward $a$ ($c \to a$). Hence, whenever $\lim_{c \to a}\dfrac{f'(c)}{g'(c)}$ exists, $\lim_{x \to a}\dfrac{f(x)}{g(x)}$ exists and equals the same value.

![[c1-5-04.png|560]]
*(a) Parametric visualization of Cauchy's MVT for $0/0$: on $(g(t), f(t))$ starting at $(0, 0)$, the chord slope $f(x)/g(x)$ equals the tangent slope $f'(c)/g'(c)$ at an intermediate $c \in (a, x)$, which approaches $f'(a)/g'(a)$ as $x \to a$. (b) In DAY 10 Lecture #15, $1 - e^{3x}$ and $4x$ both vanish at $x = 0$, so their ratio near $0$ equals the ratio of their tangent slopes $-3/4$.*

> [!tip] Quick fact
> - **Verify the form before every differentiation:** L'Hôpital's rule applies **only** when direct substitution produces $\dfrac{0}{0}$ or $\dfrac{\infty}{\infty}$. If a single step leaves a new quotient that is still $\dfrac{0}{0}$ or $\dfrac{\infty}{\infty}$, apply the rule again: $\lim \dfrac{f}{g} = \lim \dfrac{f'}{g'} = \lim \dfrac{f''}{g''}$ *(Capote & Mandawe p. 177)*.
> - **Algebra first often beats brute-force repeated derivatives:** factoring out common roots (such as $x - 4$ in rational functions) or using trigonometric identities (like $\tan x - \sin x = \tan x(1 - \cos x)$) cuts three-step differentiations down to one line.

> [!example] Worked Example 7. Evaluating $\dfrac{0}{0}$ forms with L'Hôpital's rule
> Evaluate each limit, noting where algebraic simplification shortens repeated differentiation:  
> **(a)** $\lim_{x \to 0}\dfrac{1 - e^{3x}}{4x}$ *(DAY 10 Lecture #15)* and $\lim_{x \to 0}\dfrac{x}{1 - e^x}$ *(DAY 10 Take-Home #58)*;  
> **(b)** $\lim_{x \to 1}\dfrac{x^2 - 1}{x^2 + 3x - 4}$ *(DAY 10 Take-Home #5, #54)* and $\lim_{x \to 4}\dfrac{x - 4}{x^2 - x - 12}$ *(DAY 10 Take-Home #6, #80)*;  
> **(c)** $\lim_{x \to 0}\dfrac{1 - \cos^2 x}{x}$ *(DAY 10 Take-Home #30)*;  
> **(d)** $\lim_{x \to 0}\dfrac{\tan x - \sin x}{\sin^3 x}$ *(DAY 10 Take-Home #94)*.
>
> **Basis.** Confirm the $0/0$ form by direct substitution first, then differentiate numerator and denominator separately (repeating only if $0/0$ persists).
>
> **(a) Exponential $0/0$ limits:**
> - Substituting $x = 0$ into $\dfrac{1 - e^{3x}}{4x}$ gives $\dfrac{1 - 1}{0} = \dfrac{0}{0}$. Apply L'Hôpital once:
> $$\lim_{x \to 0}\frac{1 - e^{3x}}{4x} = \lim_{x \to 0}\frac{-3e^{3x}}{4} = \frac{-3(1)}{4} = -\frac{3}{4}$$
> By the same single step, $\lim_{x \to 0}\dfrac{1 - e^{5x}}{x} = \lim_{x \to 0}\dfrac{-5e^{5x}}{1} = -5$ *(DAY 10 Take-Home #31)*.
> - For $\lim_{x \to 0}\dfrac{x}{1 - e^x}$, substitution gives $\dfrac{0}{0}$. Apply L'Hôpital once:
> $$\lim_{x \to 0}\frac{x}{1 - e^x} = \lim_{x \to 0}\frac{1}{-e^x} = \frac{1}{-1} = -1$$
>
> **(b) Rational $0/0$ limits (L'Hôpital cross-check against factoring):**
> - At $x = 1$, $\dfrac{x^2 - 1}{x^2 + 3x - 4} \to \dfrac{0}{0}$. Applying L'Hôpital once:
> $$\lim_{x \to 1}\frac{x^2 - 1}{x^2 + 3x - 4} = \lim_{x \to 1}\frac{2x}{2x + 3} = \frac{2(1)}{2(1) + 3} = \frac{2}{5}$$
> - At $x = 4$, $\dfrac{x - 4}{x^2 - x - 12} \to \dfrac{0}{0}$. Applying L'Hôpital once:
> $$\lim_{x \to 4}\frac{x - 4}{x^2 - x - 12} = \lim_{x \to 4}\frac{1}{2x - 1} = \frac{1}{2(4) - 1} = \frac{1}{7}$$
>
> **(c) $\lim_{x \to 0}\dfrac{1 - \cos^2 x}{x}$:**
> Substitution gives $\dfrac{1 - 1}{0} = \dfrac{0}{0}$. Apply L'Hôpital once:
> $$\lim_{x \to 0}\frac{1 - \cos^2 x}{x} = \lim_{x \to 0}\frac{2\cos x \sin x}{1} = 2(1)(0) = 0$$
> (Alternatively, $1 - \cos^2 x = \sin^2 x$, and $\frac{\sin x}{x}\cdot \sin x \to 1 \cdot 0 = 0$.)
>
> **(d) Repeated L'Hôpital vs. identity rewrite on $\lim_{x \to 0}\dfrac{\tan x - \sin x}{\sin^3 x}$:**
> Substitution gives $\dfrac{0 - 0}{0} = \dfrac{0}{0}$. Direct repeated differentiation works, but rewriting $\tan x - \sin x = \sin x\left(\dfrac{1}{\cos x} - 1\right) = \dfrac{\sin x(1 - \cos x)}{\cos x}$ avoids messy quotient powers:
> $$\frac{\tan x - \sin x}{\sin^3 x} = \frac{1 - \cos x}{\cos x \sin^2 x} = \frac{1 - \cos x}{\cos x(1 - \cos^2 x)} = \frac{1}{\cos x(1 + \cos x)}$$
> Taking $x \to 0$ gives $\dfrac{1}{1(1 + 1)} = \dfrac{1}{2}$.
> To verify by repeated L'Hôpital on $\lim_{x \to 0}\dfrac{1 - \cos x}{\cos x \sin^2 x}$ ($\frac{0}{0}$), note $\cos x \to 1$ separates out, leaving $\lim_{x \to 0}\dfrac{1 - \cos x}{\sin^2 x}$ ($\frac{0}{0}$):
> $$\lim_{x \to 0}\frac{1 - \cos x}{\sin^2 x} \stackrel{\text{L'H}}{=} \lim_{x \to 0}\frac{\sin x}{2\sin x\cos x} = \lim_{x \to 0}\frac{1}{2\cos x} = \frac{1}{2}$$
> (If $\sin x$ is not canceled after the first step, a second L'Hôpital step gives $\dfrac{\cos x}{2\cos^2 x - 2\sin^2 x} \to \dfrac{1}{2}$.)
>
> > [!success] Answer
> > (a) $\boxed{-\dfrac{3}{4}}$ and $\boxed{-1}$ (and $-5$ for #31)  
> > (b) $\boxed{\dfrac{2}{5}}$ and $\boxed{\dfrac{1}{7}}$  
> > (c) $\boxed{0}$  
> > (d) $\boxed{\dfrac{1}{2}}$

---

### 3.2 Infinite forms ($\infty/\infty$) and relative growth rates

L'Hôpital's rule also holds when both numerator and denominator grow without bound ($\pm\infty/\pm\infty$). In practice, $\infty/\infty$ problems divide into two families:
1. **Polynomial / rational quotients at infinity:** repeated L'Hôpital reduces $a_m x^m / b_n x^n$ down to constants if $m = n$, to $0$ if $m < n$, and to $\pm\infty$ if $m > n$. This matches the degree rule from [[M1B.1 Limits and Continuity]].
2. **Mixed transcendental growth ($\ln x$, $x^p$, $e^{kx}$):** algebraic dividing by $x^n$ cannot separate logarithms from exponentials, so L'Hôpital is essential.

> [!tip] Quick fact
> - **Standard growth hierarchy as $x \to +\infty$** (for any $p > 0$, $q > 0$, and $a > 1$):
> $$(\ln x)^p \;\ll\; x^q \;\ll\; a^x$$
> Logarithms grow slower than any positive power of $x$, and any positive power of $x$ grows slower than any exponential $a^x$ ($a > 1$).
> - **Limits involving infinity** *(Capote & Mandawe p. 177, Section XV.c)*: for a nonzero constant $c \neq 0$, $\lim_{u \to \infty} u = \infty$, $\lim_{u \to \infty} \dfrac{u}{c} = \pm\infty$ (sign matches $c$), and $\lim_{u \to \infty} \dfrac{c}{u} = 0$.[^capote-c-over-u]

> [!example] Worked Example 8. Evaluating $\dfrac{\infty}{\infty}$ forms
> Evaluate each limit at infinity:  
> **(a)** $\lim_{x \to \infty}\dfrac{\ln x}{x}$ *(DAY 10 Take-Home #61)* and $\lim_{x \to \infty}\dfrac{x^2}{e^x}$;  
> **(b)** $\lim_{x \to \infty}\dfrac{x^3 - 2x + 9}{2x^3 - 8}$ *(DAY 10 Lecture #16, Take-Home #24, #29)*, $\lim_{x \to \infty}\dfrac{x + 2}{x - 2}$ *(DAY 11 Take-Home #70)*, and $\lim_{x \to \infty}\dfrac{3x^4 - 2x^2 + 7}{5x^3 + x - 3}$ *(DAY 10 Take-Home #98)*.
>
> **Basis.** Confirm the $\infty/\infty$ form, apply L'Hôpital (repeatedly when positive powers remain), and verify against the growth hierarchy or degree rule.
>
> **(a) Logarithmic and exponential quotients:**
> - For $\lim_{x \to \infty}\dfrac{\ln x}{x}$, both top and bottom approach $+\infty$ ($\frac{\infty}{\infty}$). Apply L'Hôpital once:
> $$\lim_{x \to \infty}\frac{\ln x}{x} = \lim_{x \to \infty}\frac{1/x}{1} = 0$$
> - For $\lim_{x \to \infty}\dfrac{x^2}{e^x}$ ($\frac{\infty}{\infty}$), apply L'Hôpital twice:
> $$\lim_{x \to \infty}\frac{x^2}{e^x} \stackrel{\text{L'H}}{=} \lim_{x \to \infty}\frac{2x}{e^x} \stackrel{\text{L'H}}{=} \lim_{x \to \infty}\frac{2}{e^x} = 0$$
>
> **(b) Rational quotients at infinity:**
> - For $\lim_{x \to \infty}\dfrac{x^3 - 2x + 9}{2x^3 - 8}$ ($\frac{\infty}{\infty}$), three L'Hôpital steps (or dividing by $x^3$) yield:
> $$\lim_{x \to \infty}\frac{x^3 - 2x + 9}{2x^3 - 8} = \lim_{x \to \infty}\frac{3x^2 - 2}{6x^2} = \lim_{x \to \infty}\frac{6x}{12x} = \frac{1}{2}$$
> - For $\lim_{x \to \infty}\dfrac{x + 2}{x - 2}$ ($\frac{\infty}{\infty}$), one L'Hôpital step gives $\lim_{x \to \infty}\dfrac{1}{1} = 1$.
> - For $\lim_{x \to \infty}\dfrac{3x^4 - 2x^2 + 7}{5x^3 + x - 3}$ ($\frac{\infty}{\infty}$), three L'Hôpital steps leave $\lim_{x \to \infty}\dfrac{72x}{30} = +\infty$ (matching $\deg(\text{num}) = 4 > \deg(\text{den}) = 3$).
>
> > [!success] Answer
> > (a) $\boxed{0}$ and $\boxed{0}$  
> > (b) $\boxed{\dfrac{1}{2}}$, $\boxed{1}$, and $\boxed{+\infty}$ (limit grows without bound)

---

### 3.3 Common pitfalls when applying L'Hôpital's rule

L'Hôpital's rule fails or misleads in four recurring board situations:

1. **Non-indeterminate quotients (false positives):**
   - Consider $\lim_{x \to 0}\dfrac{1 - \cos x}{x^3}$. Direct substitution gives $0/0$. One L'Hôpital step yields $\lim_{x \to 0}\dfrac{\sin x}{3x^2}$ (still $0/0$), and differentiating a second time produces $\lim_{x \to 0}\dfrac{\cos x}{6x}$. At this stage the form is **$\dfrac{1}{0}$**, which is **not** $0/0$! Stopping here shows the left limit is $-\infty$ and the right limit is $+\infty$, so the two-sided limit **does not exist**. Applying a third illegal L'Hôpital step would falsely compute $\lim_{x \to 0}\dfrac{-\sin x}{6} = 0$.
   - Similarly, $\lim_{x \to \infty}\cos\!\left(\dfrac{1}{x}\right) = \cos(0) = 1$ *(DAY 10 Take-Home #100)* is directly continuous and not an indeterminate quotient, and $\lim_{x \to \infty}\dfrac{\sin x}{x} = 0$ by the Squeeze Theorem (bounded over $\infty$), whereas blind differentiation produces $\lim_{x \to \infty}\cos x$, which oscillates and does not exist.
2. **Using the Quotient Rule instead of differentiating top and bottom separately:** L'Hôpital uses $\dfrac{f'(x)}{g'(x)}$, never $\dfrac{g(x)f'(x) - f(x)g'(x)}{[g(x)]^2}$.
3. **Infinite cycling / oscillation:** consider $\lim_{x \to \infty}\dfrac{x}{\sqrt{x^2 + 1}}$ ($\frac{\infty}{\infty}$). Applying L'Hôpital once produces:
   $$\lim_{x \to \infty}\frac{1}{\frac{x}{\sqrt{x^2 + 1}}} = \lim_{x \to \infty}\frac{\sqrt{x^2 + 1}}{x}$$
   Applying it a second time returns $\lim_{x \to \infty}\dfrac{x}{\sqrt{x^2 + 1}}$ and loops without converging. Divide numerator and denominator by $x = \sqrt{x^2}$ (for $x > 0$) instead:
   $$\lim_{x \to \infty}\frac{x}{\sqrt{x^2 + 1}} = \lim_{x \to \infty}\frac{1}{\sqrt{1 + 1/x^2}} = 1$$
4. **Circular proof of $\lim_{\theta \to 0}\dfrac{\sin \theta}{\theta} = 1$ *(DAY 11 Take-Home #1)*:** although L'Hôpital gives $\lim_{\theta \to 0}\frac{\cos \theta}{1} = 1$, differentiating $\sin \theta$ in the first place relied on $\lim_{h \to 0}\frac{\sin h}{h} = 1$ (proved geometrically via the Squeeze Theorem in [[M1B.1 Limits and Continuity]]). Use L'Hôpital on compound expressions containing $\sin \theta$, never to prove $\frac{d}{d\theta}\sin\theta = \cos\theta$.

---

## 4. Transforming other indeterminate forms

Direct L'Hôpital applies **only** to $\dfrac{0}{0}$ and $\dfrac{\infty}{\infty}$. Five additional indeterminate forms exist *(Capote & Mandawe p. 177, Section XV.a)*, and each must be transformed into $\dfrac{0}{0}$ or $\dfrac{\infty}{\infty}$ before differentiating.

| Form | Status | First Move | Target Quotient |
|---|---|---|---|
| $\dfrac{0}{0},\ \dfrac{\infty}{\infty}$ | Indeterminate | Apply L'Hôpital directly (or factor/cancel) | — |
| $0 \cdot \infty$ | Indeterminate | Rewrite $f\cdot g = \dfrac{f}{1/g}$ or $\dfrac{g}{1/f}$ | $\dfrac{0}{0}$ or $\dfrac{\infty}{\infty}$ |
| $\infty - \infty$ | Indeterminate | Common denominator, factor dominant term, or conjugate | $\dfrac{0}{0}$ or $\dfrac{\infty}{\infty}$ |
| $0^0,\ 1^\infty,\ \infty^0$ | Indeterminate | Set $y = f^{g}$, take $\ln y = g\ln f$ | $0 \cdot \infty \to \dfrac{0}{0}$ or $\dfrac{\infty}{\infty}$ |
| $0^\infty,\ \infty^\infty,\ \dfrac{c}{0^\pm}$ ($c \neq 0$) | **Determinate** | Do **not** differentiate; read limit directly ($0$, $\infty$, $\pm\infty$) | — |

### 4.1 Indeterminate products ($0 \cdot \infty$)

When $f(x) \to 0$ and $g(x) \to \pm\infty$, the product $f(x)g(x)$ is indeterminate because the shrinking factor and growing factor compete. Rewrite the product as a quotient by inverting one factor:
$$f(x)\,g(x) = \frac{f(x)}{1/g(x)} \;\left(\text{type }\frac{0}{0}\right) \qquad \text{or} \qquad f(x)\,g(x) = \frac{g(x)}{1/f(x)} \;\left(\text{type }\frac{\infty}{\infty}\right)$$

**Choosing which factor to invert:** put the factor whose reciprocal is simpler to differentiate in the denominator. For $x^2 \ln x$ as $x \to 0^+$, inverting $x^2$ gives $\dfrac{\ln x}{x^{-2}}$ (clean derivative $-2x^{-3}$), whereas inverting $\ln x$ creates $-1/[x(\ln x)^2]$ and makes the algebra worse. For $(\pi - 2x)\tan x$, inverting $\tan x$ gives $\cot x$ in the denominator (derivative $-\csc^2 x$), which is cleaner than differentiating $1/(\pi - 2x)$.

> [!example] Worked Example 9. Resolving indeterminate products ($0 \cdot \infty$)
> Evaluate each limit:  
> **(a)** $\lim_{x \to \pi/2} (\pi - 2x)\tan x$ *(DAY 10 Lecture #17, Take-Home #33)*;  
> **(b)** $\lim_{x \to 0} x \csc(2x)$ *(DAY 10 Take-Home #56)*;  
> **(c)** $\lim_{x \to 0^+} x^2 \ln x$.
>
> **Basis.** Confirm the $0 \cdot \infty$ form, move the easier-to-invert factor to the denominator, and apply L'Hôpital once the quotient is $0/0$ or $\infty/\infty$.
>
> **(a) $\lim_{x \to \pi/2} (\pi - 2x)\tan x$:**
> As $x \to \pi/2$, $\pi - 2x \to 0$ and $\tan x \to \pm\infty$ ($0 \cdot \infty$). Rewrite $\tan x = \dfrac{1}{\cot x}$:
> $$\lim_{x \to \pi/2} (\pi - 2x)\tan x = \lim_{x \to \pi/2} \frac{\pi - 2x}{\cot x} \;\left(\frac{0}{0}\right)$$
> Apply L'Hôpital:
> $$\lim_{x \to \pi/2} \frac{-2}{-\csc^2 x} = \frac{-2}{-(1)^2} = 2$$
>
> **(b) $\lim_{x \to 0} x \csc(2x)$:**
> As $x \to 0$, $x \to 0$ and $\csc(2x) = \dfrac{1}{\sin(2x)} \to \pm\infty$ ($0 \cdot \infty$). Rewrite $\csc(2x)$ as $\dfrac{1}{\sin(2x)}$:
> $$\lim_{x \to 0} x \csc(2x) = \lim_{x \to 0} \frac{x}{\sin(2x)} \;\left(\frac{0}{0}\right)$$
> Apply L'Hôpital:
> $$\lim_{x \to 0} \frac{1}{2\cos(2x)} = \frac{1}{2(1)} = \frac{1}{2}$$
>
> **(c) $\lim_{x \to 0^+} x^2 \ln x$:**
> As $x \to 0^+$, $x^2 \to 0$ and $\ln x \to -\infty$ ($0 \cdot (-\infty)$). Move $x^2$ to the denominator as $x^{-2}$:
> $$\lim_{x \to 0^+} x^2 \ln x = \lim_{x \to 0^+} \frac{\ln x}{x^{-2}} \;\left(\frac{-\infty}{+\infty}\right)$$
> Apply L'Hôpital and simplify before evaluating:
> $$\lim_{x \to 0^+} \frac{1/x}{-2x^{-3}} = \lim_{x \to 0^+} \left(-\frac{x^2}{2}\right) = 0$$
>
> > [!success] Answer
> > (a) $\boxed{2}$  
> > (b) $\boxed{\dfrac{1}{2}}$  
> > (c) $\boxed{0}$

---

### 4.2 Indeterminate differences ($\infty - \infty$)

When $f(x) \to +\infty$ and $g(x) \to +\infty$, the difference $f(x) - g(x)$ is indeterminate. Three algebraic tools convert $\infty - \infty$ into a single quotient:
1. **Combine fractions over a common denominator** (for trig/rational differences like $\frac{1}{\sin x} - \frac{1}{x}$).
2. **Multiply by the conjugate** (for radical differences like $\sqrt{x^2 + 4x} - x$, as in [[M1B.1 Limits and Continuity]]).
3. **Factor out the dominant growing term** (when one infinity dominates and reduces the expression to $\infty \cdot (1 - 0) = \infty$).

> [!example] Worked Example 10. Resolving indeterminate differences ($\infty - \infty$)
> Evaluate each limit:  
> **(a)** $\lim_{x \to 0^+}\left(\dfrac{1}{\sin x} - \dfrac{1}{x}\right)$;  
> **(b)** $\lim_{x \to \infty}\left(\sqrt{x^2 + 4x} - x\right)$.
>
> **Basis.** Convert the difference into a single fraction via common denominator or conjugate rationalization before checking for L'Hôpital.
>
> **(a) $\lim_{x \to 0^+}\left(\dfrac{1}{\sin x} - \dfrac{1}{x}\right)$ ($\infty - \infty$):**
> Combine over the common denominator $x\sin x$:
> $$\lim_{x \to 0^+}\frac{x - \sin x}{x\sin x} \;\left(\frac{0}{0}\right)$$
> Apply L'Hôpital twice (checking $0/0$ after the first step):
> $$\lim_{x \to 0^+}\frac{1 - \cos x}{\sin x + x\cos x} \;\left(\frac{0}{0}\right) \stackrel{\text{L'H}}{=} \lim_{x \to 0^+}\frac{\sin x}{\cos x + \cos x - x\sin x} = \frac{0}{1 + 1 - 0} = 0$$
>
> **(b) $\lim_{x \to \infty}\left(\sqrt{x^2 + 4x} - x\right)$ ($\infty - \infty$):**
> Multiply numerator and denominator by the conjugate $\sqrt{x^2 + 4x} + x$:
> $$\lim_{x \to \infty}\frac{(\sqrt{x^2 + 4x} - x)(\sqrt{x^2 + 4x} + x)}{\sqrt{x^2 + 4x} + x} = \lim_{x \to \infty}\frac{4x}{\sqrt{x^2 + 4x} + x} \;\left(\frac{\infty}{\infty}\right)$$
> Divide numerator and denominator by $x = \sqrt{x^2}$ (since $x > 0$):
> $$\lim_{x \to \infty}\frac{4}{\sqrt{1 + 4/x} + 1} = \frac{4}{\sqrt{1 + 0} + 1} = 2$$
>
> > [!success] Answer
> > (a) $\boxed{0}$  
> > (b) $\boxed{2}$

---

### 4.3 Indeterminate powers ($0^0$, $1^\infty$, $\infty^0$)

When both the base $f(x)$ and the exponent $g(x)$ vary, three combinations are indeterminate: **$0^0$**, **$1^\infty$**, and **$\infty^0$** *(Capote & Mandawe p. 177)*. Taking the natural logarithm pulls the exponent down into a product $g(x)\ln f(x)$ of type $0 \cdot (\pm\infty)$:

> [!info] Logarithmic Transformation for Indeterminate Powers
> To evaluate $L_{\text{pow}} = \lim_{x \to a} [f(x)]^{g(x)}$ when direct substitution yields $0^0$, $1^\infty$, or $\infty^0$ (with $f(x) > 0$ near $a$):
> 1. Set $y = [f(x)]^{g(x)}$, so $\ln y = g(x)\ln f(x)$ (an indeterminate product $0 \cdot \infty$).
> 2. Rewrite $\ln y$ as a quotient and evaluate $L = \lim_{x \to a} \ln y$ using L'Hôpital's rule.
> 3. Exponentiate back using continuity of $e^u$:
> $$\lim_{x \to a} [f(x)]^{g(x)} = e^L$$

For the **$1^\infty$** case ($f(x) \to 1$ and $g(x) \to \pm\infty$), write $f(x) = 1 + u(x)$ with $u(x) \to 0$ so that $\ln f(x) = \ln(1 + u(x))$. Because $\lim_{u \to 0}\dfrac{\ln(1 + u)}{u} = 1$ (by L'Hôpital on $\frac{0}{0}$), $\ln y = g(x)\ln(1 + u(x))$ has the same limit as $g(x)[f(x) - 1]$:
$$\lim_{x \to a} [f(x)]^{g(x)} = \exp\!\Bigl(\lim_{x \to a} g(x)\,[f(x) - 1]\Bigr) \qquad \text{(valid only for } 1^\infty \text{ forms)}$$
This identity reproduces $\lim_{x \to \infty}(1 + k/x)^x = e^k$ in one line and speeds up board calculations.

> [!tip] Quick fact
> - **Not every changing power is indeterminate:** $0^\infty = 0$ (small positive numbers raised to huge powers vanish), $\infty^\infty = \infty$, and $0^{-\infty} = \infty$. Only $0^0$, $1^\infty$, and $\infty^0$ require the $\ln y$ transformation.
> - **Forgetting to exponentiate back ($e^L$)** is the number-one error on power limits: if $\lim \ln y = 0$, the final answer is $e^0 = 1$, not $0$; if $\lim \ln y = 4$, the final answer is $e^4$, not $4$.

![[c1-5-05.png|580]]
*Decision workflow routing direct substitution through determinate exits, direct L'Hôpital ($0/0$ and $\infty/\infty$), algebraic rewrites ($0\cdot\infty$ and $\infty-\infty$), and logarithmic transformation ($0^0$, $1^\infty$, $\infty^0$).*

> [!example] Worked Example 11. Indeterminate powers and non-indeterminate traps
> Evaluate each exponential limit:  
> **(a)** $\lim_{x \to \infty}\left(1 + \dfrac{1}{x}\right)^x$ *(DAY 10 Take-Home #74)*;  
> **(b)** $\lim_{n \to 0^+}\left(1 + \dfrac{1}{n}\right)^n$ *(DAY 10 Take-Home #34)*;[^th34-n0]  
> **(c)** $\lim_{x \to 0^+} x^x$;  
> **(d)** $\lim_{x \to \infty} x^{1/x}$;  
> **(e)** $\lim_{x \to 0} (1 + \sin 4x)^{\cot x}$;  
> **(f)** $\lim_{x \to 0} 4^{1/x}$ *(DAY 10 Take-Home #57)*.
>
> **Basis.** Identify the form first; use $\ln y = g(x)\ln f(x)$ only for $0^0$, $1^\infty$, or $\infty^0$, and evaluate one-sided limits directly when the form is not indeterminate.
>
> **(a) $\lim_{x \to \infty}\left(1 + \dfrac{1}{x}\right)^x$ (form $1^\infty$):**
> Set $y = (1 + 1/x)^x$, so $\ln y = x\ln(1 + 1/x) = \dfrac{\ln(1 + 1/x)}{1/x}$ ($\frac{0}{0}$). Let $u = 1/x \to 0^+$:
> $$L = \lim_{u \to 0^+}\frac{\ln(1 + u)}{u} \stackrel{\text{L'H}}{=} \lim_{u \to 0^+}\frac{1/(1 + u)}{1} = 1 \implies \lim_{x \to \infty}\left(1 + \frac{1}{x}\right)^x = e^1 = e$$
>
> **(b) $\lim_{n \to 0^+}\left(1 + \dfrac{1}{n}\right)^n$ (form $\infty^0$):**
> As $n \to 0^+$, $1 + 1/n \to +\infty$ and the exponent $n \to 0^+$, so the form is $\infty^0$. Take $\ln y$:
> $$\ln y = n\ln\!\left(1 + \frac{1}{n}\right) = \frac{\ln(1 + 1/n)}{1/n} \;\left(\frac{\infty}{\infty}\right)$$
> Apply L'Hôpital with respect to $n$:
> $$L = \lim_{n \to 0^+}\frac{\frac{-1/n^2}{1 + 1/n}}{-1/n^2} = \lim_{n \to 0^+}\frac{1}{1 + 1/n} = 0 \implies \lim_{n \to 0^+}\left(1 + \frac{1}{n}\right)^n = e^0 = 1$$
>
> **(c) $\lim_{x \to 0^+} x^x$ (form $0^0$):**
> Take $\ln y = x\ln x = \dfrac{\ln x}{1/x}$ ($\frac{-\infty}{+\infty}$):
> $$L = \lim_{x \to 0^+}\frac{1/x}{-1/x^2} = \lim_{x \to 0^+}(-x) = 0 \implies \lim_{x \to 0^+} x^x = e^0 = 1$$
>
> **(d) $\lim_{x \to \infty} x^{1/x}$ (form $\infty^0$):**
> Take $\ln y = \dfrac{\ln x}{x}$ ($\frac{\infty}{\infty}$):
> $$L = \lim_{x \to \infty}\frac{1/x}{1} = 0 \implies \lim_{x \to \infty} x^{1/x} = e^0 = 1$$
>
> **(e) $\lim_{x \to 0}(1 + \sin 4x)^{\cot x}$ (form $1^\infty$):**
> Use the $1^\infty$ identity $\lim g(x)[f(x) - 1]$ (or $\ln y = \cot x \ln(1 + \sin 4x)$):
> $$L = \lim_{x \to 0} \cot x \cdot \sin 4x = \lim_{x \to 0}\frac{\cos x \sin 4x}{\sin x} = \lim_{x \to 0} \cos x \cdot \frac{\sin 4x}{\sin x}$$
> Apply L'Hôpital on $\dfrac{\sin 4x}{\sin x}$ ($\frac{0}{0}$):
> $$L = 1 \cdot \lim_{x \to 0}\frac{4\cos 4x}{\cos x} = 4 \implies \lim_{x \to 0}(1 + \sin 4x)^{\cot x} = e^4$$
>
> **(f) $\lim_{x \to 0} 4^{1/x}$ (NOT indeterminate):**
> Here the base $4$ is constant while the exponent $1/x$ splits by side:
> - As $x \to 0^+$, $1/x \to +\infty$, so $4^{1/x} \to +\infty$ ($4^{+\infty}$).
> - As $x \to 0^-$, $1/x \to -\infty$, so $4^{1/x} \to 0$ ($4^{-\infty}$).
> Because the left and right limits disagree, the two-sided limit **does not exist**.
>
> > [!success] Answer
> > (a) $\boxed{e}$  
> > (b) $\boxed{1}$ (for $n \to 0^+$)  
> > (c) $\boxed{1}$  
> > (d) $\boxed{1}$  
> > (e) $\boxed{e^4}$  
> > (f) $\boxed{\text{No limit (DNE)}}$

---

## 5. Self-checks

> [!question]- 1. Why does $L(x) = 1 - \frac{1}{2}x$ approximate $f(x) = \dfrac{1}{\sqrt{1 + x}}$ near $x = 0$, and is $L(0.04) = 0.98$ an overestimate or an underestimate?
> > [!success]- Answer
> > $f(0) = 1$ and $f'(x) = -\frac{1}{2}(1 + x)^{-3/2}$, so $f'(0) = -\frac{1}{2}$; hence $L(x) = 1 - \frac{1}{2}x$ and $L(0.04) = 0.98$. Because $f''(x) = \frac{3}{4}(1 + x)^{-5/2} > 0$ near $0$, the curve is concave up, so the tangent line sits below the curve and $0.98$ is a slight **underestimate** (exact value: $1/\sqrt{1.04} \approx 0.98058$).

> [!question]- 2. A spherical tank's diameter is measured with a $\pm 0.5\%$ error. Without knowing the nominal diameter, what is the approximate percentage error in its computed surface area and in its computed volume?
> > [!success]- Answer
> > Surface area $S = \pi D^2$ gives $\dfrac{dS}{S} = 2\dfrac{dD}{D} = \pm 1.0\%$. Volume $V = \frac{1}{6}\pi D^3$ gives $\dfrac{dV}{V} = 3\dfrac{dD}{D} = \pm 1.5\%$. Relative error percentages depend solely on the power of $D$ and are independent of the tank's size.

> [!question]- 3. Suppose you apply Newton-Raphson to $f(x) = x^3 - 3x + 2$ starting at $x_1 = 1$. What happens at the very first step, and why?
> > [!success]- Answer
> > $f(1) = 0$ and $f'(1) = 3(1)^2 - 3 = 0$. You happened to land on a double root where the tangent line is horizontal ($f'(1) = 0$), so $x_2 = 1 - \frac{0}{0}$ is undefined in the iteration formula. (If $f(x_1) \neq 0$ and $f'(x_1) = 0$, such as $x_1 = -1$ here where $f(-1) = 4$, the horizontal tangent never hits the $x$-axis and Newton-Raphson fails outright.)

> [!question]- 4. Evaluate $\lim_{x \to 0}\dfrac{1 + x}{1 + 2x}$ and explain what goes wrong if someone applies L'Hôpital's rule to it.
> > [!success]- Answer
> > Direct substitution gives $\dfrac{1 + 0}{1 + 0} = 1$, which is **not** an indeterminate form. Applying L'Hôpital illegally would give $\lim_{x \to 0}\dfrac{1}{2} = \dfrac{1}{2}$, which is false.

> [!question]- 5. Why does L'Hôpital's rule cycle endlessly on $\lim_{x \to \infty}\dfrac{x}{\sqrt{x^2 + 1}}$, and how do you solve it in one line?
> > [!success]- Answer
> > Differentiating $\dfrac{x}{\sqrt{x^2 + 1}}$ gives $\dfrac{1}{x/\sqrt{x^2 + 1}} = \dfrac{\sqrt{x^2 + 1}}{x}$, and differentiating a second time returns $\dfrac{x}{\sqrt{x^2 + 1}}$. Instead, divide numerator and denominator by $x = \sqrt{x^2}$ (for $x > 0$): $\lim_{x \to \infty}\dfrac{1}{\sqrt{1 + 1/x^2}} = 1$.

> [!question]- 6. What is the difference between $\lim_{n \to \infty}\left(1 + \dfrac{1}{n}\right)^n$ and $\lim_{n \to 0^+}\left(1 + \dfrac{1}{n}\right)^n$?
> > [!success]- Answer
> > As $n \to \infty$, the form is **$1^\infty$**, and $\ln y = n\ln(1 + 1/n) \to 1$, which yields $e^1 = e$. As $n \to 0^+$, $1 + 1/n \to +\infty$, so the form is **$\infty^0$**, and $\ln y = \dfrac{\ln(1 + 1/n)}{1/n} \to 0$, which yields $e^0 = 1$.

> [!question]- 7. Which of the following forms are NOT indeterminate: $0/0$, $0 \cdot \infty$, $0^\infty$, $\infty^0$, $1^\infty$, $\infty/\infty$, $\infty + \infty$?
> > [!success]- Answer
> > **$0^\infty$** (equals $0$) and **$\infty + \infty$** (equals $+\infty$) are determinate; the other five ($0/0$, $0\cdot\infty$, $\infty^0$, $1^\infty$, $\infty/\infty$) are indeterminate forms.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Differentials and error propagation in mensuration
- **Spot it:** "possible error of $\pm dx$", "allowable error", "approximate change/error in volume or area", or "percentage error".
- **3-Minute Steps:**
  1. Write the exact geometric formula (e.g., $V = \frac{4}{3}\pi r^3$, $V = xyz$, $V = \frac{1}{4}\pi h^3$ if $h = 2r$).
  2. Convert any mixed units first (e.g., inches $\div 12 \to$ feet; diameter $D = 2r$ if $dD$ is given).
  3. For absolute error: compute $dQ = \sum \left|\frac{\partial Q}{\partial x_i}\right| |\Delta x_i|$. For percentage error on products/powers: use $\frac{dQ}{Q} = \sum |m_i|\frac{|\Delta x_i|}{x_i}$ and multiply by $100\%$.
- **Traps & conventions:** mixing inches with feet; using radius $r$ when tolerance is on diameter $dD$; reporting relative decimal $0.006$ instead of $0.6\%$ (or vice versa when choices omit $\%$); applying $df$ over a huge step $\Delta x = 1$ when exact $\Delta f$ is asked.
- **Sanity check:** check units of $dQ$ ($\text{in}^3$ or $\text{ft}^3$ for volume) and verify sphere volume percentage error equals $3\times$ the radius/diameter percentage error.

### Pattern 2: Linear approximation of a number or trig value
- **Spot it:** "use differentials / linear approximation to estimate $\sqrt{N}$, $\sqrt[3]{N}$, or $\cos\theta$".
- **3-Minute Steps:**
  1. Pick the closest exact anchor $a$ where $f(a)$ is an integer or standard radical.
  2. Compute $dx = x - a$ (convert degrees to radians via $\times \pi/180$ for trig functions).
  3. Compute $L(x) = f(a) + f'(a)\,dx$.
- **Traps & conventions:** forgetting degree-to-radian conversion on $\sin$ or $\cos$; dropping the negative sign when $x < a$.
- **Sanity check:** verify $L(x)$ lies on the right side of $f(a)$ and close to a coarse mental bound (e.g., $\sqrt{25.4}$ must be slightly above $5$).

### Pattern 3: Newton-Raphson root-finding
- **Spot it:** "Newton's method", "third approximation", "initial guess $x_1$", or solving a root equation numerically.
- **3-Minute Steps:**
  1. Write $f(x) = 0$ and compute $f'(x)$ (use radians for trig terms).
  2. Evaluate $x_2 = x_1 - \dfrac{f(x_1)}{f'(x_1)}$, then $x_3 = x_2 - \dfrac{f(x_2)}{f'(x_2)}$ (keep 5–6 decimals during intermediate steps).
  3. Stop at the requested index ($x_3$ for "third approximation") or when two consecutive iterates match to the required decimals.
- **Traps & conventions:** Philippine board indexing starts at $x_1$, so "third approximation" means $x_3$ (two updates, not three); reporting the exact root instead of $x_3$ when $x_3$ is explicitly asked; using degree mode for trig derivatives.
- **Sanity check:** $|f(x_{n+1})|$ should shrink sharply toward $0$ on each convergent step, and $x_{n+1}$ moves left when $f(x_n)$ and $f'(x_n)$ share the same sign.

### Pattern 4: L'Hôpital's rule for $0/0$ and $\infty/\infty$
- **Spot it:** $\lim_{x \to a} \frac{f(x)}{g(x)}$ that yields $\frac{0}{0}$ or $\frac{\infty}{\infty}$ under direct substitution.
- **3-Minute Steps:**
  1. Plug in $x \to a$ first to confirm $\frac{0}{0}$ or $\frac{\infty}{\infty}$; if determinate (e.g., $\frac{1}{0}$, $\cos 0$), stop immediately.
  2. Simplify algebraically if a common factor cancels or trig identities reduce powers.
  3. Differentiate numerator and denominator **independently** ($\frac{f'}{g'}$), re-check the form, and repeat only while $\frac{0}{0}$ or $\frac{\infty}{\infty}$ persists.
- **Traps & conventions:** differentiating via the Quotient Rule; continuing to differentiate after the form stops being indeterminate; looping infinitely on $\frac{x}{\sqrt{x^2 + 1}}$ instead of dividing by $x$.
- **Sanity check:** plug a number $0.001$ away from $a$ (or $x = 1000$ for $x \to \infty$) into the original quotient to confirm the sign and magnitude.

### Pattern 5: Products ($0\cdot\infty$), differences ($\infty-\infty$), and powers ($0^0, 1^\infty, \infty^0$)
- **Spot it:** product approaching $0\cdot\infty$, subtraction approaching $\infty-\infty$, or variable base with variable exponent ($x^x$, $(1+u)^v$).
- **3-Minute Steps:**
  1. For $0\cdot\infty$: invert one factor ($f/(1/g)$ or $g/(1/f)$) and apply L'Hôpital.
  2. For $\infty-\infty$: combine fractions or multiply by the conjugate before applying L'Hôpital or dividing by the highest power.
  3. For powers ($0^0, 1^\infty, \infty^0$): find $L = \lim g(x)\ln f(x)$ (or $L = \lim g(x)[f(x) - 1]$ directly for $1^\infty$), then return $e^L$.
- **Traps & conventions:** forgetting the final exponentiation $e^L$ (returning $L$ instead of $e^L$); applying $\ln y$ to non-indeterminate $4^{1/x}$ or $0^\infty$.
- **Sanity check:** for $1^\infty$, if $f(x) > 1$ and $g(x) > 0$, the limit must be $\ge 1$; for $(1 + k/x)^x$ as $x \to \infty$, verify against $e^k$.

---

## Appendix A. Formula sheet

**Differentials and linear approximation** *(Capote & Mandawe p. 173)*:
- Differential: $dx = \Delta x$, $dy = f'(x)\,dx = \left(\dfrac{dy}{dx}\right)dx$.
- Linearization at $a$: $L(x) = f(a) + f'(a)(x - a)$, with $f(x) \approx L(x)$ for $x$ near $a$.
- Common small-$x$ linearizations ($x$ in radians near $0$): $\sin x \approx x$, $\tan x \approx x$, $e^x \approx 1 + x$, $\ln(1 + x) \approx x$, $(1 + x)^k \approx 1 + kx$.

**Error propagation and maximum error bounds**:
- Single variable $Q = f(x)$: absolute error $dQ = f'(x)\,dx$; relative error $\dfrac{dQ}{Q}$; percentage error $\dfrac{dQ}{Q} \times 100\%$.
- Multi-variable maximum error ($Q = f(x_1, \dots, x_k)$): $|dQ|_{\max} = \displaystyle\sum_{i=1}^k \left|\frac{\partial Q}{\partial x_i}\right| |\Delta x_i|$.
- Power-law product ($Q = c x^m y^n z^{-p}$): $\dfrac{dQ}{Q} = m\dfrac{dx}{x} + n\dfrac{dy}{y} - p\dfrac{dz}{z}$ (use absolute values of each term for max bound).
- Mensuration error shortcuts:
  - Sphere ($V = \frac{4}{3}\pi r^3 = \frac{1}{6}\pi D^3$): $dV = 4\pi r^2\,dr$, $\dfrac{dV}{V} = 3\dfrac{dr}{r} = 3\dfrac{dD}{D}$, $\dfrac{dS}{S} = 2\dfrac{dr}{r}$.
  - Cube ($V = x^3$): $dV = 3x^2\,dx$, $\dfrac{dV}{V} = 3\dfrac{dx}{x}$.
  - Rectangular box ($V = xyz$): $|dV|_{\max} = yz|\Delta x| + xz|\Delta y| + xy|\Delta z|$.

**Newton-Raphson method** *(Capote & Mandawe p. 176)*:
- Iteration ($x_1$ initial guess): $x_{n+1} = x_n - \dfrac{f(x_n)}{f'(x_n)}$ ($f'(x_n) \neq 0$).
- Explicit first two updates: $x_2 = x_1 - \dfrac{f(x_1)}{f'(x_1)}$, $x_3 = x_2 - \dfrac{f(x_2)}{f'(x_2)}$.

**L'Hôpital's rule and indeterminate forms** *(Capote & Mandawe p. 177)*:
- Seven indeterminate forms: $\dfrac{0}{0}$, $\dfrac{\infty}{\infty}$, $0 \cdot \infty$, $\infty - \infty$, $0^0$, $\infty^0$, $1^\infty$.
- L'Hôpital's rule (for $\dfrac{0}{0}$ or $\dfrac{\infty}{\infty}$ only): $\displaystyle\lim_{x \to a}\frac{f(x)}{g(x)} = \lim_{x \to a}\frac{f'(x)}{g'(x)} = \lim_{x \to a}\frac{f''(x)}{g''(x)}$ (while indeterminate form holds).
- Growth hierarchy ($x \to +\infty$, $p, q > 0$, $a > 1$): $(\ln x)^p \ll x^q \ll a^x$.
- Indeterminate power transformation: $\displaystyle\lim_{x \to a}[f(x)]^{g(x)} = \exp\!\left(\lim_{x \to a} g(x)\ln f(x)\right)$.
- $1^\infty$ fast formula ($f \to 1$, $g \to \pm\infty$): $\displaystyle\lim_{x \to a}[f(x)]^{g(x)} = \exp\!\left(\lim_{x \to a} g(x)[f(x) - 1]\right)$.
- Limits involving infinity ($c \neq 0$): $\lim_{u \to \infty} u = \infty$, $\lim_{u \to \infty} \frac{c}{u} = 0$, $\lim_{u \to 0^\pm} \frac{c}{u} = \pm\infty$ (two-sided $\lim_{u \to 0} \frac{c}{u}$ DNE).

---

## Appendix B. Board traps

1. **Using degrees instead of radians in linear approximation or Newton-Raphson.** Always convert $\Delta\theta$ to radians ($\times \pi/180$) in $L(x)$ and keep calculators in `RAD` mode when differentiating $\sin x$, $\cos x$, or $\tan x$.
2. **Mixing inches and feet in box volume errors.** A $\pm \frac{1}{16}\text{ in}$ tolerance on a $3\text{ ft} \times 4\text{ ft} \times 5\text{ ft}$ box must be divided by $12$ to get $\frac{1}{192}\text{ ft}$ before computing $dV$ in $\text{ft}^3$.
3. **Confusing diameter error with radius error.** If $dD = \pm 0.04\text{ cm}$ and $r = 10\text{ cm}$, divide $dD$ by $D = 20\text{ cm}$ (not by $10\text{ cm}$) when computing $3\,dD/D$.
4. **Confusing relative error ($0.006$) with percentage error ($0.6\%$).** Check whether the choices express the answer as a decimal fraction (DAY 11 Take-Home #41) or as a percentage (DAY 11 Take-Home #2).
5. **Applying $dy \approx \Delta y$ over a large step $\Delta x$.** When $\Delta x = 1$ near a turning point (DAY 11 Take-Home #6), linear approximation has huge curvature error; compute exact $f(x_2) - f(x_1)$ instead.
6. **Subscript off-by-one in Newton-Raphson ("third approximation").** Under Capote & Mandawe's $x_1$-indexed convention, $x_1$ is the first approximation, $x_2$ is the second, and $x_3$ is the third (two formula evaluations, stopping at $x_3$ even before reaching the exact root, as in DAY 10 Lecture #28).
7. **Starting Newton-Raphson at a horizontal tangent ($f'(x_1) = 0$) or cycle point.** Check $f'(x_1) \neq 0$ and bracket the desired root with the IVT first.
8. **Applying L'Hôpital when the form is NOT $\frac{0}{0}$ or $\frac{\infty}{\infty}$.** Always test direct substitution before every derivative step; a non-indeterminate step like $\frac{1}{0}$ or $\cos(0) = 1$ stops L'Hôpital immediately.
9. **Using the Quotient Rule instead of $f'(x)/g'(x)$.** L'Hôpital differentiates numerator and denominator separately; it never takes $(f/g)'$.
10. **Looping forever with L'Hôpital on $\frac{x}{\sqrt{x^2 + 1}}$.** Algebraic division by $x$ resolves radical $\infty/\infty$ quotients in one step without oscillation.
11. **Treating $0^\infty$, $\infty^\infty$, or $4^{1/x}$ at $x \to 0$ as indeterminate.** $0^\infty = 0$ and $\infty^\infty = \infty$ are determinate, and $4^{1/x}$ splits to $+\infty$ on $0^+$ and $0$ on $0^-$ (DNE).
12. **Forgetting to exponentiate back ($e^L$) in $0^0$, $1^\infty$, and $\infty^0$ limits.** After computing $L = \lim g(x)\ln f(x)$, the limit of the original power is $e^L$, not $L$.
13. **Confusing $\lim_{n\to\infty}(1 + 1/n)^n = e$ with $\lim_{n\to 0^+}(1 + 1/n)^n = 1$.** Read whether the variable approaches $\infty$ ($1^\infty \to e$) or $0^+$ ($\infty^0 \to 1$).
14. **Reading Capote & Mandawe's $\lim_{u\to 0} c/u = \infty$ as a signed two-sided limit.** The two-sided limit fails to exist because left and right limits have opposite signs; only $|c/u| \to +\infty$.

---

## Appendix C. Source index

| Source | Location | Used in |
|---|---|---|
| Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 7 | book p. 173 (PDF p. 98: Section X, The Differential) | Section 1.1; Appendix A |
| Capote & Mandawe, Ch. 7 | book p. 176 (PDF p. 99: Section XIV, Newton's Method) | Sections 2.1, 2.2; Appendix A |
| Capote & Mandawe, Ch. 7 | book p. 177 (PDF p. 100: Section XV, Indeterminate Forms, L'Hospital's Rule, Limits Involving Infinity) | Sections 3.1, 3.2, 4.1–4.3; Appendix A, B |
| Capote & Mandawe, Ch. 7 | book pp. 164–172, 174–175, 178–184 (PDF pp. 93–99, 100–103) | not used here (rules in Pack 2; tangents/normals/curvature in Pack 3; series in Calculus 2; partials in Pack 6; extrema/rates in Pack 4) |

| Source | Problems | Used in |
|---|---|---|
| DAY 10 Differential Calculus 1, Lecture Problems | problems 15–17, 28 | Sections 2.2, 3.1–3.2, 4.1; Examples 5, 7, 8, 9 |
| DAY 10 Differential Calculus 1, Lecture Problems | problems 1–14, 18–27 | not used here (rules in Pack 2; partials in Pack 6; curve sketching/slopes in Packs 3–4) |
| DAY 10 Differential Calculus 1, Take-Home Problems | problems 5–6, 24, 29–31, 33–34, 54, 56–58, 61, 74, 80, 94, 96, 98, 100 | Sections 1.1, 3.1–3.3, 4.1, 4.3; Examples 1, 7, 8, 9, 11 |
| DAY 10 Differential Calculus 1, Take-Home Problems | remaining problems | not used here (rules/derivatives in Pack 2; slopes/curvature/extrema in Packs 3–4; partials in Pack 6) |
| DAY 11 Differential Calculus 2, Lecture Problems | problems 25–27 | Section 1.3; Examples 3, 4 |
| DAY 11 Differential Calculus 2, Lecture Problems | problems 1–24, 28–32 | not used here (tangents/curvature in Pack 3; rates/optimization in Pack 4) |
| DAY 11 Differential Calculus 2, Take-Home Problems | problems 1–2, 6, 40–41, 70–71, 76, 84 | Sections 1.1, 1.3, 3.2–3.3; Examples 1, 3, 4, 8 |
| DAY 11 Differential Calculus 2, Take-Home Problems | remaining problems | not used here (rates/extrema/optimization/curvature in Packs 3–4; rules in Pack 2) |
| Standard first-calculus-course theory | Cauchy MVT proof of L'Hôpital, linearization, error bounds, Newton failure modes | Sections 1.2–1.3, 2.1, 2.3, 3.1, 3.3, 4.1–4.3; Examples 2, 6, 10, 11 |

[^th71-units]: DAY 11 Take-Home #71 gives $dx/dt = 0.002\text{ ft/s}$ at $x = 8\text{ ft}$ and labels the options for $d[(1+x)^3]/dt$ in `cfs` ($\text{ft}^3/\text{s}$), treating $(1+x)^3$ as a volume-like quantity with $1$ carrying units of $\text{ft}$; the numerical value is $3(9)^2(0.002) = 0.486$. *(DAY 11 Take-Home #71)*
[^th41-pct]: DAY 11 Take-Home #41 asks for the "percentage error in the computed volume" of a $5\text{ cm} \times 3\text{ cm} \times 2\text{ cm}$ parallelepiped with errors $0.01, 0.002, 0.001\text{ cm}$ and prints Option A as `0.0032` (alongside `0.0045`, `0.0065`, `0.0054`). The exact relative (fractional) error is $0.003167 \approx 0.0032$, which corresponds to $0.317\% \approx 0.32\%$ when multiplied by $100\%$. *(DAY 11 Take-Home #41)*
[^capote-c-over-u]: Capote & Mandawe (p. 177, Section XV.c, item 3) prints $\lim_{u \to 0} \frac{c}{u} = \infty$. That statement describes magnitude only: for $c > 0$, $\lim_{u \to 0^+} \frac{c}{u} = +\infty$ while $\lim_{u \to 0^-} \frac{c}{u} = -\infty$, so the two-sided limit does not exist. *(Capote & Mandawe p. 177)*
[^th34-n0]: DAY 10 Take-Home #34 prints $\lim (1 + 1/n)^n$ "as $n$ approaches $0$" while listing both $1$ and $e$ among the choices. As $n \to 0^+$, $(1 + 1/n)^n \to 1$ ($\infty^0$ form); for $n \to 0^-$ near $0$, $1 + 1/n < 0$, so $(1 + 1/n)^n$ is not real-valued for general real exponents. The standard limit giving $e$ is as $n \to \infty$ (DAY 10 Take-Home #74). *(DAY 10 Take-Home #34)*
