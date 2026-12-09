---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Calculus 2
semester: 1st Year - 2nd Semester
topic: "Multiple integrals & parametric/polar calculus"
subtopic: ["Double/triple integrals & polar/parametric areas"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 8 Integral Calculus (PDF pp. 115-121, book pp. 207-220: Wallis formula, polar plane area, arc length, ellipse/parabola arc formulas, Pappus First Proposition)"
  - "DAY 12 Integral Calculus 1, Lecture Problems (Double Integration Sample Problems 3-4; Polar Sample Problems 1-3; problems 17-18, 21)"
  - "DAY 12 Integral Calculus 1, Take-Home Problems (problems 9-10, 15, 18, 50, 58, 81, 89, 92)"
  - "DAY 13 Integral Calculus 2, Lecture Problems (problem 8) and Take-Home Problems (problems 15, 50, 58, 99)"
tags:
  - Integral-calculus
  - Parametric-curves
  - Polar-coordinates
  - Arc-length
  - Surface-area
needs:
  - "[[Differentiation Fundamentals and Techniques]]"
  - "[[Foundations of Integration]]"
---

# Parametric and polar calculus

> [!abstract] Overview
> - **Section 1 (Parametric derivatives and tangents):** first and second derivatives $dy/dx$ and $d^2y/dx^2$, locating horizontal and vertical tangents, and resolving cusp indeterminacies with L'Hôpital's rule.
> - **Section 2 (Area, arc length, and surface area of parametric curves):** signed parametric integrals $\int y(t)x'(t)\,dt$, the parametric arc-length element $ds = \sqrt{\dot{x}^2 + \dot{y}^2}\,dt$, ellipse perimeter approximations, and parametric surfaces of revolution.
> - **Section 3 (Polar coordinates and tangent lines):** converting $r = f(\theta)$ into parametric form for $dy/dx$, the radius-to-tangent angle $\psi$, horizontal and vertical tangents, and tangent rays at the pole.
> - **Section 4 (Polar areas):** the sector integral $\frac{1}{2}\int r^2\,d\theta$, avoiding double counting by checking tracing periods, and area between two polar curves including intersections at the pole.
> - **Section 5 (Polar arc length and surface area of revolution):** the polar differential $ds = \sqrt{r^2 + (r')^2}\,d\theta$, exact cardioid perimeter $8a$, logarithmic spiral length, and revolving polar arcs about $\theta = 0$ or $\theta = \pi/2$.
> - **Practice and reference tools:** 9 Python-verified worked examples, 6 folded self-checks, the 3-Minute Solving Guide, Appendix A (formula sheet), Appendix B (board traps), and Appendix C (source index). Rectangular areas, volumes of revolution, centroids, and Cartesian surface area belong to Calculus 2 Pack 3; multiple integrals belong to Pack 6.

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 8 (PDF pp. 115–121, book pp. 207–220, cited as Capote & Mandawe p. NN); DAY 12 *Integral Calculus 1* Lecture Problems and Take-Home Problems, and DAY 13 *Integral Calculus 2* Lecture and Take-Home Problems (cited by day and problem number). Standard derivations for parametric tangents, polar tangents, polar arc length, and parametric/polar surfaces of revolution follow collegiate calculus theory where the Philippine reviewer lists only summary formulas; the board problem sets fix the calculation depth.

**How to read this pack.** Sections 1 and 3 cover differentiation and tangent geometry (the direct bridge from [[Differentiation Fundamentals and Techniques]] and [[Differential Geometry of Plane Curves and Foundational Theorems]]). Sections 2, 4, and 5 carry the integral calculus load: parametric integrals, polar areas inside one or between two curves, and arc lengths and surfaces of revolution. Use the 3-Minute Solving Guide before Appendix A to drill setup decisions under time pressure.

**Assumed background.** Polar coordinate conversions ($x = r\cos\theta$, $y = r\sin\theta$), standard polar curves (circles, cardioids, limaçons, rose curves, lemniscates), and cycloid equations ([[Analytic Geometry]]); double-angle, half-angle, and power-reducing trigonometric identities ([[Plane and Spherical Trigonometry]]); parametric derivatives and L'Hôpital's rule ([[Differentiation Fundamentals and Techniques]]); curvature and Pappus's First Theorem ([[Differential Geometry of Plane Curves and Foundational Theorems]]).

---

## 1. Parametric curves: derivatives and tangents

### 1.1 First and second parametric derivatives

A plane curve traced by a moving point is often written as a pair of **parametric equations** $x = f(t)$ and $y = g(t)$ on a parameter interval $\alpha \le t \le \beta$, rather than as a single explicit relation $y = F(x)$. This representation handles curves that fail the vertical line test (circles, cycloids, loops) and keeps track of **orientation**, the direction the point moves as $t$ increases.

Using Newton's dot shorthand $\dot{x} = dx/dt$ and $\dot{y} = dy/dt$, the chain rule $dy/dt = (dy/dx)(dx/dt)$ gives the tangent slope directly whenever $\dot{x} \neq 0$, as introduced in [[Differentiation Fundamentals and Techniques]].

> [!info] Parametric first and second derivatives
> Let $x = f(t)$ and $y = g(t)$ be twice-differentiable functions of $t$ with $\dot{x} = dx/dt \neq 0$.
>
> - **First derivative (tangent slope):**
> $$\frac{dy}{dx} = \frac{dy/dt}{dx/dt} = \frac{\dot{y}}{\dot{x}}$$
> - **Second derivative (concavity):** differentiate $y' = dy/dx$ with respect to $t$ and divide by $\dot{x}$ again:
> $$\frac{d^2y}{dx^2} = \frac{d}{dx}\left(\frac{dy}{dx}\right) = \frac{\dfrac{d}{dt}\left(\dfrac{dy}{dx}\right)}{\dfrac{dx}{dt}} = \frac{\dot{x}\ddot{y} - \dot{y}\ddot{x}}{\left(\dot{x}\right)^3}$$
>
> Units: $dy/dx$ carries $\dfrac{\text{units of } y}{\text{units of } x}$ (dimensionless in geometric $xy$-coordinates); $d^2y/dx^2$ carries $\dfrac{\text{units of } y}{(\text{units of } x)^2}$.

> [!tip] Quick fact
> - **Never divide second derivatives directly:** $\dfrac{d^2y}{dx^2} \neq \dfrac{\ddot{y}}{\ddot{x}}$. The extra factor $\dfrac{1}{\dot{x}}$ from the chain rule is mandatory; dividing $\ddot{y}$ by $\ddot{x}$ omits both the quotient-rule subtraction and the $(\dot{x})^3$ denominator.
> - **Concavity check:** at any parameter $t_0$ with $\dot{x}(t_0) \neq 0$, the curve is concave upward when $d^2y/dx^2 > 0$ and concave downward when $d^2y/dx^2 < 0$.

### 1.2 Horizontal tangents, vertical tangents, and cusps

Tangent behavior at any point $(x(t), y(t))$ follows from examining $\dot{x}$ and $\dot{y}$ separately:

| Condition at $t = t_0$ | Tangent classification | Geometric check |
|---|---|---|
| $\dot{y}(t_0) = 0$ and $\dot{x}(t_0) \neq 0$ | **Horizontal tangent** | $dy/dx = 0$; tangent line is $y = y(t_0)$ |
| $\dot{x}(t_0) = 0$ and $\dot{y}(t_0) \neq 0$ | **Vertical tangent** | $dx/dy = 0$; tangent line is $x = x(t_0)$ |
| $\dot{x}(t_0) = 0$ and $\dot{y}(t_0) = 0$ | **Singular point** (often a cusp) | $dy/dx$ is $0/0$; evaluate $\lim_{t \to t_0} \dot{y}/\dot{x}$ via L'Hôpital's rule |

![[c2-4-01.png|560]]
*One arch of the cycloid $x = a(t - \sin t)$, $y = a(1 - \cos t)$ for $0 \le t \le 2\pi$: horizontal tangent at $t = \pi$ ($\dot{y} = 0$, concave down with $d^2y/dx^2 = -1/(4a)$), slope $dy/dx = 1$ at $t = \pi/2$, and vertical cusp tangents at $t = 0$ and $t = 2\pi$ where $\dot{x} = \dot{y} = 0$.*

> [!example] Worked Example 1. Parametric derivatives, concavity, and cycloid tangents
> **(a)** For $x = t^2 + 1$ and $y = t^3 - 3t$, find $\dfrac{dy}{dx}$ and $\dfrac{d^2y}{dx^2}$, and evaluate both at $t = 2$ *(board-format example)*.  
> **(b)** On one arch of the cycloid $x = a(t - \sin t)$, $y = a(1 - \cos t)$ ($a > 0$, $0 \le t \le 2\pi$), locate all horizontal and vertical tangents and verify the tangent behavior at the endpoints $t = 0$ and $t = 2\pi$ *(board-format example)*.
>
> **Basis.** Compute $\dot{x}$ and $\dot{y}$, apply $dy/dx = \dot{y}/\dot{x}$, differentiate that ratio with respect to $t$, and divide by $\dot{x}$ again; at $0/0$ points use one-sided limits.
>
> **(a) Polynomial parametric curve at $t = 2$:**
> $$\dot{x} = \frac{dx}{dt} = 2t, \qquad \dot{y} = \frac{dy}{dt} = 3t^2 - 3$$
> $$\frac{dy}{dx} = \frac{3t^2 - 3}{2t} = \frac{3}{2}\left(t - t^{-1}\right)$$
> Evaluate at $t = 2$:
> $$\left.\frac{dy}{dx}\right|_{t=2} = \frac{3(2^2 - 1)}{2(2)} = \frac{9}{4} = 2.25$$
> Differentiate $dy/dx$ with respect to $t$, then divide by $\dot{x} = 2t$:
> $$\frac{d}{dt}\left(\frac{3}{2}t - \frac{3}{2}t^{-1}\right) = \frac{3}{2} + \frac{3}{2t^2} = \frac{3(t^2 + 1)}{2t^2}$$
> $$\frac{d^2y}{dx^2} = \frac{\dfrac{3(t^2 + 1)}{2t^2}}{2t} = \frac{3(t^2 + 1)}{4t^3}$$
> Evaluate at $t = 2$:
> $$\left.\frac{d^2y}{dx^2}\right|_{t=2} = \frac{3(2^2 + 1)}{4(2^3)} = \frac{15}{32} \approx 0.4688 > 0 \quad (\text{concave upward})$$
>
> **(b) Cycloid $x = a(t - \sin t)$, $y = a(1 - \cos t)$ on $[0, 2\pi]$:**
> $$\dot{x} = a(1 - \cos t), \qquad \dot{y} = a\sin t$$
> $$\frac{dy}{dx} = \frac{a\sin t}{a(1 - \cos t)} = \frac{\sin t}{1 - \cos t}$$
> Check $\dot{y} = 0$ inside $(0, 2\pi)$: $\sin t = 0 \implies t = \pi$, where $\dot{x}(\pi) = a(1 - (-1)) = 2a \neq 0$. Thus a **horizontal tangent** occurs at $t = \pi$, i.e., at $(\pi a, 2a)$.
> Check concavity at $t = \pi$:
> $$\frac{d}{dt}\left(\frac{\sin t}{1 - \cos t}\right) = \frac{\cos t(1 - \cos t) - \sin t(\sin t)}{(1 - \cos t)^2} = \frac{\cos t - 1}{(1 - \cos t)^2} = -\frac{1}{1 - \cos t}$$
> $$\frac{d^2y}{dx^2} = \frac{-1/(1 - \cos t)}{a(1 - \cos t)} = -\frac{1}{a(1 - \cos t)^2} \implies \left.\frac{d^2y}{dx^2}\right|_{t=\pi} = -\frac{1}{4a}$$
> Check $\dot{x} = 0$ on $[0, 2\pi]$: $1 - \cos t = 0 \implies t = 0$ and $t = 2\pi$. At both endpoints, $\dot{y}$ is also $0$, so $dy/dx$ has the $0/0$ form. Apply L'Hôpital's rule as $t \to 0^+$:
> $$\lim_{t \to 0^+} \frac{\sin t}{1 - \cos t} = \lim_{t \to 0^+} \frac{\cos t}{\sin t} = +\infty$$
> Similarly, as $t \to 2\pi^-$, $\sin t < 0$ while $1 - \cos t > 0$, so $dy/dx \to -\infty$. Both endpoints $(0, 0)$ and $(2\pi a, 0)$ are **cusps with vertical tangent lines** $x = 0$ and $x = 2\pi a$.
>
> > [!success] Answer
> > (a) $\dfrac{dy}{dx} = \boxed{\dfrac{3(t^2 - 1)}{2t}}$ ($= \boxed{\dfrac{9}{4}}$ at $t=2$); $\dfrac{d^2y}{dx^2} = \boxed{\dfrac{3(t^2 + 1)}{4t^3}}$ ($= \boxed{\dfrac{15}{32}}$ at $t=2$)  
> > (b) Horizontal tangent at $\boxed{(\pi a, 2a)}$ ($t = \pi$, with $d^2y/dx^2 = -\dfrac{1}{4a}$); vertical cusp tangents at $\boxed{(0, 0)}$ and $\boxed{(2\pi a, 0)}$ ($t = 0, 2\pi$)

---

## 2. Area, arc length, and surface area of parametric curves

### 2.1 Area under a parametric curve and parametric integrals

In rectangular coordinates, the signed area between $y = F(x) \ge 0$ and the $x$-axis over $[a, b]$ is $A = \int_a^b y\,dx$. If the curve is parameterized by $x = f(t)$, $y = g(t)$ with $x(\alpha) = a$ and $x(\beta) = b$, substituting $y = g(t)$ and $dx = f'(t)\,dt$ converts the integral to parameter $t$.

> [!info] Area under a parametric curve
> If a smooth curve $x = f(t)$, $y = g(t)$ lies above the $x$-axis ($g(t) \ge 0$) and traces a simple region from $x = a$ to $x = b$ **without retracing itself** as $t$ goes from $\alpha$ to $\beta$, the area between the curve and the $x$-axis is:
> $$A = \int_a^b y\,dx = \int_{\alpha}^{\beta} g(t) f'(t)\,dt \qquad \text{(or } \left|\int_{\alpha}^{\beta} g(t) f'(t)\,dt\right| \text{ if } f'(t) < 0\text{)}$$
>
> **Horizontal-strip form** (between the curve and the $y$-axis from $y = c$ to $y = d$):
> $$A = \int_c^d x\,dy = \int_{\alpha}^{\beta} f(t) g'(t)\,dt$$

> [!tip] Quick fact
> - **Reverse-orientation check:** when $x(\alpha) = b$ (right endpoint) and $x(\beta) = a$ (left endpoint), as on an ellipse $x = a\cos t, y = b\sin t$ over $t \in [0, \pi]$, $x'(t) = -a\sin t < 0$, so integrating from $0$ to $\pi$ produces $-A$. Swap the limits to $[\pi, 0]$ or take the absolute value.
> - **Board parametric line integrals:** expressions written as $\int_{t_1}^{t_2} xy\,dx$ or $\int_{t_1}^{t_2} xy\,dy$ subject to $x(t), y(t)$ in board problem sets *(DAY 12 Lecture Double Integration Sample Problems 3–4)* use the limits directly as **$t$-limits**; substitute $dx = \dot{x}\,dt$ or $dy = \dot{y}\,dt$ directly. Always verify from the context whether the printed numbers are $t$-values or $x, y$-values.

![[c2-4-02.png|580]]
*(a) Parametric vertical area strip $dA = y(t)\,x'(t)\,dt$ and arc-length triangle $ds = \sqrt{(dx)^2 + (dy)^2} = \sqrt{\dot{x}^2 + \dot{y}^2}\,dt$; (b) revolving the arc about the $x$-axis sweeps each element $ds$ around a circle of radius $y(t)$ and generates differential surface band $dS = 2\pi y(t)\,ds$.*

> [!example] Worked Example 2. Parametric integrals and area under one cycloid arch
> **(a)** Evaluate $\displaystyle\int_0^2 xy\,dx$ subject to $x = t^3$ and $y = 7t^2$ *(DAY 12 Lecture Double Integration Sample 3)*.[^param-limits]  
> **(b)** Evaluate $\displaystyle\int_0^2 xy\,dy$ subject to $x = t^3$ and $y = 7t^2$ *(DAY 12 Lecture Double Integration Sample 4)*.  
> **(c)** Find the area bounded by one arch of the cycloid $x = a(t - \sin t)$, $y = a(1 - \cos t)$ ($0 \le t \le 2\pi$) and the $x$-axis *(board-format example)*.
>
> **Basis.** Express $dx = \dot{x}\,dt$ or $dy = \dot{y}\,dt$ in terms of $t$ and integrate between the $t$-limits; in (c) use the half-angle identity $\cos^2 t = \frac{1}{2}(1 + \cos 2t)$.
>
> **(a) Integral $\int_0^2 xy\,dx$ with $t \in [0, 2]$:**
> $$dx = \frac{dx}{dt}\,dt = 3t^2\,dt$$
> $$\int_0^2 xy\,dx = \int_0^2 (t^3)(7t^2)(3t^2\,dt) = 21\int_0^2 t^7\,dt = 21\left[\frac{t^8}{8}\right]_0^2 = 21\left(\frac{256}{8}\right) = 21(32) = 672$$
>
> **(b) Integral $\int_0^2 xy\,dy$ with $t \in [0, 2]$:**
> $$dy = \frac{dy}{dt}\,dt = 14t\,dt$$
> $$\int_0^2 xy\,dy = \int_0^2 (t^3)(7t^2)(14t\,dt) = 98\int_0^2 t^6\,dt = 98\left[\frac{t^7}{7}\right]_0^2 = 14(128) = 1792$$
>
> **(c) Area under one arch of the cycloid:**
> Since $\dot{x} = a(1 - \cos t) \ge 0$ and $y = a(1 - \cos t) \ge 0$ on $[0, 2\pi]$:
> $$A = \int_0^{2\pi} y(t)\dot{x}(t)\,dt = \int_0^{2\pi} a(1 - \cos t) \cdot a(1 - \cos t)\,dt = a^2\int_0^{2\pi} (1 - 2\cos t + \cos^2 t)\,dt$$
> Substitute $\cos^2 t = \frac{1}{2}(1 + \cos 2t)$:
> $$A = a^2\int_0^{2\pi} \left(\frac{3}{2} - 2\cos t + \frac{1}{2}\cos 2t\right)dt = a^2\left[\frac{3}{2}t - 2\sin t + \frac{1}{4}\sin 2t\right]_0^{2\pi} = a^2(3\pi - 0) = 3\pi a^2$$
>
> > [!success] Answer
> > (a) $\boxed{672}$ (Option A)  
> > (b) $\boxed{1792}$ (Option C)  
> > (c) $\boxed{3\pi a^2}$ (exactly three times the area $\pi a^2$ of the rolling circle)

### 2.2 Arc length of a parametric curve

Applying the Pythagorean theorem to the differential right triangle in Figure 2(a) gives the arc-length differential $ds = \sqrt{(dx)^2 + (dy)^2}$. Factoring out $dt > 0$ expresses $ds$ in parameter $t$ *(cf. Capote & Mandawe pp. 217–218 for the rectangular projections $ds = \sqrt{1 + (y')^2}\,dx$ and $ds = \sqrt{1 + (x')^2}\,dy$)*.[^cm-p218]

> [!info] Parametric arc length
> If $x = f(t)$ and $y = g(t)$ have continuous derivatives on $[\alpha, \beta]$ and the curve is traversed **exactly once** as $t$ increases from $\alpha$ to $\beta$, its arc length is:
> $$L = \int_{\alpha}^{\beta} ds = \int_{\alpha}^{\beta} \sqrt{\left(\frac{dx}{dt}\right)^2 + \left(\frac{dy}{dt}\right)^2}\,dt = \int_{\alpha}^{\beta} \sqrt{\left[f'(t)\right]^2 + \left[g'(t)\right]^2}\,dt$$
>
> Units: length units ($\text{m}$, $\text{cm}$, $\text{ft}$, or linear units).

> [!tip] Quick fact
> - **Ellipse perimeter is non-elementary:** for an ellipse $x = a\cos t$, $y = b\sin t$ ($a > b$, eccentricity $e = \sqrt{a^2 - b^2}/a$), the exact perimeter is $P = 4a\int_0^{\pi/2}\sqrt{1 - e^2\sin^2 t}\,dt = 4a\,E(e)$, a complete elliptic integral of the second kind. Capote & Mandawe (p. 218) lists $P \approx 2\pi\sqrt{\dfrac{a^2 + b^2}{2}}$, which is a **root-mean-square approximation** that overestimates the exact perimeter when $a \neq b$.[^ellipse-approx]
> - **Watch the square root sign:** when $\sqrt{\dot{x}^2 + \dot{y}^2}$ simplifies to $\sqrt{k^2 \sin^2(t/2)} = |k\sin(t/2)|$, keep absolute-value bars and split the integral wherever the expression inside changes sign.

> [!example] Worked Example 3. Arc length of parametric curves
> **(a)** Determine the arc length of the curve $x = 2(2t + 3)^{3/2}$, $y = 3(3 + t)^2$ from $t = -1$ to $t = 3$ *(DAY 12 Lecture #21; Take-Home #10, #81)*.  
> **(b)** Find the arc length of one arch of the cycloid $x = a(t - \sin t)$, $y = a(1 - \cos t)$ ($0 \le t \le 2\pi$) *(board-format example)*.
>
> **Basis.** Compute $\dot{x}$ and $\dot{y}$, simplify $\sqrt{\dot{x}^2 + \dot{y}^2}$, and integrate over the parameter interval; in (a) complete the square under the radical and use the standard $\int\sqrt{u^2 - c^2}\,du$ form, and in (b) use $1 - \cos t = 2\sin^2(t/2)$.
>
> **(a) Parametric algebraic curve from $t = -1$ to $t = 3$:**
> $$\dot{x} = 2\cdot\frac{3}{2}(2t + 3)^{1/2}\cdot 2 = 6\sqrt{2t + 3}, \qquad \dot{y} = 3\cdot 2(3 + t) = 6(t + 3)$$
> Square and sum:
> $$\dot{x}^2 + \dot{y}^2 = 36(2t + 3) + 36(t + 3)^2 = 36\left(2t + 3 + t^2 + 6t + 9\right) = 36\left(t^2 + 8t + 12\right)$$
> Complete the square inside the radical:
> $$t^2 + 8t + 12 = (t + 4)^2 - 4$$
> Thus $ds = 6\sqrt{(t + 4)^2 - 4}\,dt$. Let $u = t + 4$, so $du = dt$, with limits $t = -1 \implies u = 3$ and $t = 3 \implies u = 7$:
> $$L = 6\int_3^7 \sqrt{u^2 - 2^2}\,du = 6\left[\frac{u}{2}\sqrt{u^2 - 4} - \frac{4}{2}\ln\left(u + \sqrt{u^2 - 4}\right)\right]_3^7$$
> $$L = 3\left[7\sqrt{45} - 4\ln\left(7 + 3\sqrt{5}\right) - \left(3\sqrt{5} - 4\ln\left(3 + \sqrt{5}\right)\right)\right]$$
> $$L = 3\left[21\sqrt{5} - 3\sqrt{5} - 4\ln\left(\frac{7 + 3\sqrt{5}}{3 + \sqrt{5}}\right)\right] = 54\sqrt{5} - 12\ln\left(\frac{7 + 3\sqrt{5}}{3 + \sqrt{5}}\right) \approx 120.7477 - 11.5491 = 109.1986$$
>
> **(b) Arc length of one cycloid arch ($0 \le t \le 2\pi$):**
> $$\dot{x} = a(1 - \cos t), \qquad \dot{y} = a\sin t$$
> $$\dot{x}^2 + \dot{y}^2 = a^2\left[(1 - \cos t)^2 + \sin^2 t\right] = a^2\left(1 - 2\cos t + \cos^2 t + \sin^2 t\right) = 2a^2(1 - \cos t)$$
> Apply the half-angle identity $1 - \cos t = 2\sin^2(t/2)$:
> $$\sqrt{\dot{x}^2 + \dot{y}^2} = \sqrt{4a^2\sin^2\frac{t}{2}} = 2a\left|\sin\frac{t}{2}\right|$$
> On $0 \le t \le 2\pi$, $0 \le t/2 \le \pi$, so $\sin(t/2) \ge 0$ everywhere and the absolute-value bars drop:
> $$L = \int_0^{2\pi} 2a\sin\frac{t}{2}\,dt = 2a\left[-2\cos\frac{t}{2}\right]_0^{2\pi} = -4a\left(\cos\pi - \cos 0\right) = -4a(-1 - 1) = 8a$$
>
> > [!success] Answer
> > (a) $\boxed{109.2}$ (exact $54\sqrt{5} - 12\ln\dfrac{7 + 3\sqrt{5}}{3 + \sqrt{5}} \approx 109.1986$, Option D)  
> > (b) $\boxed{8a}$ (independent of $\pi$)

### 2.3 Surface area of revolution for parametric curves

Revolving a smooth differential arc of length $ds$ around an axis that does not intersect the interior of the arc sweeps out a narrow conical frustum of circumference $2\pi R$ and slant width $ds$, where $R$ is the perpendicular distance from the arc element to the axis of revolution. This matches Pappus's First Proposition ($A = 2\pi \bar{y} S$ in Capote & Mandawe p. 219) when written in differential form.

> [!info] Parametric surface area of revolution
> Let a smooth parametric curve $x = f(t)$, $y = g(t)$ ($\alpha \le t \le \beta$) be traversed once without retracing, with $ds = \sqrt{\dot{x}^2 + \dot{y}^2}\,dt$.
>
> - **Revolved about the $x$-axis** (assuming $g(t) \ge 0$ on $[\alpha, \beta]$):
> $$S_x = \int_{\alpha}^{\beta} 2\pi\,g(t)\,\sqrt{\left[f'(t)\right]^2 + \left[g'(t)\right]^2}\,dt$$
> - **Revolved about the $y$-axis** (assuming $f(t) \ge 0$ on $[\alpha, \beta]$):
> $$S_y = \int_{\alpha}^{\beta} 2\pi\,f(t)\,\sqrt{\left[f'(t)\right]^2 + \left[g'(t)\right]^2}\,dt$$
> - **Revolved about an arbitrary line $y = c$ or $x = c$** (non-intersecting): replace the radius $g(t)$ or $f(t)$ by $|g(t) - c|$ or $|f(t) - c|$.
>
> Units: square length units ($\text{m}^2$, $\text{cm}^2$, $\text{ft}^2$, or square units).

> [!tip] Quick fact
> - **Swap the radius factor when switching axes:** revolving around the $x$-axis uses radius $y(t)$; revolving around the $y$-axis uses radius $x(t)$. Both formulas use the **same** arc-length element $ds = \sqrt{\dot{x}^2 + \dot{y}^2}\,dt$ (not $dx$ or $dy$ alone).

> [!example] Worked Example 4. Surface area of revolution of parametric arcs
> **(a)** Parameterize the first-quadrant arc of the circle $x^2 + y^2 = 100$ as $x = 10\cos t$, $y = 10\sin t$ ($0 \le t \le \pi/2$), and find the surface area generated when this arc is revolved about the $x$-axis *(DAY 13 Lecture #8; Take-Home #15, cf. #58)*.  
> **(b)** Find the surface area generated when one arch of the cycloid $x = a(t - \sin t)$, $y = a(1 - \cos t)$ ($0 \le t \le 2\pi$) is revolved about the $x$-axis *(board-format example)*.
>
> **Basis.** Evaluate $ds = \sqrt{\dot{x}^2 + \dot{y}^2}\,dt$ and integrate $2\pi y(t)\,ds$ over the parameter range.
>
> **(a) First-quadrant circular arc $x = 10\cos t$, $y = 10\sin t$ ($0 \le t \le \pi/2$):**
> $$\dot{x} = -10\sin t, \qquad \dot{y} = 10\cos t$$
> $$ds = \sqrt{(-10\sin t)^2 + (10\cos t)^2}\,dt = 10\,dt$$
> Since $y(t) = 10\sin t \ge 0$ on $[0, \pi/2]$:
> $$S_x = \int_0^{\pi/2} 2\pi(10\sin t)(10\,dt) = 200\pi\int_0^{\pi/2} \sin t\,dt = 200\pi\left[-\cos t\right]_0^{\pi/2} = 200\pi(0 - (-1)) = 200\pi \approx 628.32$$
> *(Geometric check: revolving a quarter-circle of radius $10$ about the $x$-axis generates a hemisphere of radius $10$, whose area is $\frac{1}{2}(4\pi R^2) = 2\pi(10)^2 = 200\pi$.)*
>
> **(b) One arch of the cycloid about the $x$-axis ($0 \le t \le 2\pi$):**
> From Worked Example 3(b), $ds = 2a\sin(t/2)\,dt$ on $[0, 2\pi]$, and $y = a(1 - \cos t) = 2a\sin^2(t/2) \ge 0$:
> $$S_x = \int_0^{2\pi} 2\pi\left(2a\sin^2\frac{t}{2}\right)\left(2a\sin\frac{t}{2}\,dt\right) = 8\pi a^2\int_0^{2\pi} \sin^3\frac{t}{2}\,dt$$
> Substitute $u = t/2$, $dt = 2\,du$, with limits $u = 0$ to $u = \pi$:
> $$S_x = 16\pi a^2\int_0^{\pi} \sin^3 u\,du = 16\pi a^2\int_0^{\pi} (1 - \cos^2 u)\sin u\,du$$
> Let $w = \cos u$, $dw = -\sin u\,du$ ($w = 1$ at $u = 0$ to $w = -1$ at $u = \pi$):
> $$S_x = 16\pi a^2\int_{-1}^{1} (1 - w^2)\,dw = 16\pi a^2\left[w - \frac{w^3}{3}\right]_{-1}^{1} = 16\pi a^2\left(\frac{4}{3}\right) = \frac{64}{3}\pi a^2$$
>
> > [!success] Answer
> > (a) $\boxed{200\pi \approx 628.32\text{ sq. units}}$ (Option A in Take-Home #15)  
> > (b) $\boxed{\dfrac{64}{3}\pi a^2}$

---

## 3. Polar coordinates and tangent lines

### 3.1 Polar tangent slope and the angle $\psi$

A polar curve $r = f(\theta)$ defines Cartesian coordinates parametrically with parameter $\theta$:
$$x = r\cos\theta = f(\theta)\cos\theta, \qquad y = r\sin\theta = f(\theta)\sin\theta$$

Differentiating both equations with respect to $\theta$ (with $r' = dr/d\theta$) gives the tangent slope directly by the parametric rule $\dfrac{dy}{dx} = \dfrac{dy/d\theta}{dx/d\theta}$.

> [!info] Slope of a polar tangent line and radius-tangent angle $\psi$
> For a differentiable polar curve $r = f(\theta)$ with $r' = dr/d\theta$:
> - **Slope of the tangent line** (when $dx/d\theta \neq 0$):
> $$\frac{dy}{dx} = \frac{\dfrac{dy}{d\theta}}{\dfrac{dx}{d\theta}} = \frac{r'\sin\theta + r\cos\theta}{r'\cos\theta - r\sin\theta}$$
> - **Angle $\psi$ between the radius vector and the tangent line** (measured counterclockwise from the extended radius ray to the tangent line):
> $$\tan\psi = \frac{r}{dr/d\theta} = \frac{r}{r'}$$
>
> The tangent inclination $\phi$ (so $\tan\phi = dy/dx$) satisfies $\phi = \theta + \psi$ modulo $\pi$.

Dividing both numerator and denominator of $dy/dx$ by $r'\cos\theta$ confirms $\tan\phi = \dfrac{\tan\theta + r/r'}{1 - (r/r')\tan\theta} = \tan(\theta + \psi)$ whenever $\psi$ is defined by $\tan\psi = r/r'$.

> [!tip] Quick fact
> - **Do not mistake $dr/d\theta$ for the tangent slope:** $r'$ is the rate of change of radius with angle, not $dy/dx$. Only when $r = 0$ at $\theta = \theta_0$ (with $r'(\theta_0) \neq 0$) does the tangent line lie along the ray $\theta = \theta_0$ itself with slope $\tan\theta_0$.
> - **Radius-tangent shortcut:** when $r'(\theta) = 0$ and $r(\theta) \neq 0$ (extremal distance from the pole, such as a petal tip or a circle $r = a$), $\tan\psi \to \infty$, so $\psi = 90^\circ$: the tangent is perpendicular to the radius vector.

### 3.2 Horizontal, vertical, and pole tangents

Just as in Section 1.2, treat $x(\theta) = r(\theta)\cos\theta$ and $y(\theta) = r(\theta)\sin\theta$ as parametric equations in $\theta$:
- **Horizontal tangents:** solve $\dfrac{dy}{d\theta} = r'\sin\theta + r\cos\theta = 0$ where $\dfrac{dx}{d\theta} \neq 0$.
- **Vertical tangents:** solve $\dfrac{dx}{d\theta} = r'\cos\theta - r\sin\theta = 0$ where $\dfrac{dy}{d\theta} \neq 0$.
- **Simultaneous zeros ($dx/d\theta = 0$ and $dy/d\theta = 0$):** test the limit of $dy/dx$ as $\theta \to \theta_0$ (for example, at a cusp like $\theta = \pi$ on $r = a(1 + \cos\theta)$).
- **Tangents at the pole:** if $r(\theta_0) = 0$ and $r'(\theta_0) \neq 0$, then $dx/d\theta = r'(\theta_0)\cos\theta_0$ and $dy/d\theta = r'(\theta_0)\sin\theta_0$, so $dy/dx = \tan\theta_0$: the line $\theta = \theta_0$ is tangent to the curve at the origin.

![[c2-4-03.png|520]]
*Cardioid $r = 2(1 + \cos\theta)$ showing horizontal tangents at $\theta = \pi/3, 5\pi/3$, vertical tangents at $\theta = 0, 2\pi/3, 4\pi/3$, the cusp at the pole ($\theta = \pi$), and the tangent at $\theta = \pi/2$ where slope $dy/dx = 1$ and $\psi = 45^\circ$.*

> [!example] Worked Example 5. Tangent slope, horizontal/vertical tangents, and cusp check on a cardioid
> Consider the cardioid $r = 2(1 + \cos\theta)$ for $0 \le \theta < 2\pi$ *(board-format example)*.  
> **(a)** Find the tangent slope $dy/dx$ and angle $\psi$ at $\theta = \pi/2$.  
> **(b)** Find all points $(r, \theta)$ where the tangent line is horizontal or vertical.  
> **(c)** Determine the tangent direction at the pole ($\theta = \pi$).
>
> **Basis.** Express $x = r\cos\theta$ and $y = r\sin\theta$, differentiate both with respect to $\theta$, and check where $dy/d\theta = 0$ or $dx/d\theta = 0$.
>
> **Differentiate $x$ and $y$ with respect to $\theta$:**
> $$r = 2 + 2\cos\theta \implies r' = -2\sin\theta$$
> $$\frac{dy}{d\theta} = r'\sin\theta + r\cos\theta = -2\sin^2\theta + 2(1 + \cos\theta)\cos\theta = 2\cos\theta + 2\left(\cos^2\theta - \sin^2\theta\right) = 2(\cos\theta + \cos 2\theta)$$
> $$\frac{dx}{d\theta} = r'\cos\theta - r\sin\theta = -2\sin\theta\cos\theta - 2(1 + \cos\theta)\sin\theta = -2\sin\theta - 2\sin 2\theta = -2(\sin\theta + \sin 2\theta)$$
>
> **(a) Slope and angle $\psi$ at $\theta = \pi/2$:**
> At $\theta = \pi/2$, $r = 2$ and $r' = -2$:
> $$\left.\frac{dy}{dx}\right|_{\theta=\pi/2} = \frac{2(\cos(\pi/2) + \cos\pi)}{-2(\sin(\pi/2) + \sin\pi)} = \frac{2(0 - 1)}{-2(1 + 0)} = \frac{-2}{-2} = 1$$
> $$\tan\psi = \frac{r}{r'} = \frac{2}{-2} = -1 \implies \psi = 135^\circ \text{ (acute angle } 45^\circ \text{ to the inward radius vector)}$$
>
> **(b) Horizontal and vertical tangents:**
> For **horizontal tangents**, set $dy/d\theta = 0$ using $\cos 2\theta = 2\cos^2\theta - 1$:
> $$2\left(2\cos^2\theta + \cos\theta - 1\right) = 2(2\cos\theta - 1)(\cos\theta + 1) = 0$$
> This gives $\cos\theta = \frac{1}{2}$ ($\theta = \pi/3, 5\pi/3$) or $\cos\theta = -1$ ($\theta = \pi$).
> At $\theta = \pi/3$ and $5\pi/3$, $r = 3$ and $dx/d\theta = \mp 2\sqrt{3} \neq 0$, giving horizontal tangents at $\left(3, \frac{\pi}{3}\right)$ and $\left(3, \frac{5\pi}{3}\right)$.
> At $\theta = \pi$, $dx/d\theta = 0$ as well, so check $\theta = \pi$ separately in part (c).
>
> For **vertical tangents**, set $dx/d\theta = 0$ using $\sin 2\theta = 2\sin\theta\cos\theta$:
> $$-2\sin\theta(1 + 2\cos\theta) = 0$$
> This gives $\sin\theta = 0$ ($\theta = 0, \pi$) or $\cos\theta = -\frac{1}{2}$ ($\theta = 2\pi/3, 4\pi/3$).
> At $\theta = 0$ ($r = 4$), $dy/d\theta = 4 \neq 0$; at $\theta = 2\pi/3$ and $4\pi/3$ ($r = 1$), $dy/d\theta = -2 \neq 0$. Vertical tangents occur at $(4, 0)$, $\left(1, \frac{2\pi}{3}\right)$, and $\left(1, \frac{4\pi}{3}\right)$.
>
> **(c) Behavior at the pole $\theta = \pi$:**
> At $\theta = \pi$, both $r(\pi) = 0$ and $r'(\pi) = 0$, so both $dx/d\theta$ and $dy/d\theta$ vanish. Take the limit using L'Hôpital's rule:
> $$\lim_{\theta \to \pi} \frac{dy}{dx} = \lim_{\theta \to \pi} \frac{\cos\theta + \cos 2\theta}{-\sin\theta - \sin 2\theta} = \lim_{\theta \to \pi} \frac{-\sin\theta - 2\sin 2\theta}{-\cos\theta - 2\cos 2\theta} = \frac{0 - 0}{-(-1) - 2(1)} = \frac{0}{-1} = 0$$
> Thus the cardioid has a **cusp at the pole** with horizontal cusp tangent $y = 0$ (along the polar axis).
>
> > [!success] Answer
> > (a) $\left.\dfrac{dy}{dx}\right|_{\pi/2} = \boxed{1}$, acute radius-tangent angle $\boxed{45^\circ}$ ($\tan\psi = -1$)  
> > (b) Horizontal tangents at $\boxed{\left(3, \dfrac{\pi}{3}\right)}$ and $\boxed{\left(3, \dfrac{5\pi}{3}\right)}$; vertical tangents at $\boxed{(4, 0)}$, $\boxed{\left(1, \dfrac{2\pi}{3}\right)}$, and $\boxed{\left(1, \dfrac{4\pi}{3}\right)}$  
> > (c) Horizontal cusp tangent $\boxed{y = 0}$ at the pole $(0, \pi)$

---

## 4. Polar areas: inside one curve and between two curves

### 4.1 Area inside a single polar curve

Polar area is built from narrow circular sectors radiating from the pole, not vertical rectangular strips. A sector of radius $r$ and infinitesimal central angle $d\theta$ has area $dA = \frac{1}{2} r^2\,d\theta$. Summing these sectors from ray $\theta = \alpha$ to ray $\theta = \beta$ produces the standard polar area integral *(Capote & Mandawe p. 209, Section XVI)*.[^cm-p209]

> [!info] Area enclosed by a polar curve
> If $r = f(\theta)$ is continuous and nonnegative (or does not overlap itself) on $[\alpha, \beta]$ with $0 < \beta - \alpha \le 2\pi$, the area swept by the radius vector from $\theta = \alpha$ to $\theta = \beta$ is:
> $$A = \frac{1}{2}\int_{\alpha}^{\beta} r^2\,d\theta = \frac{1}{2}\int_{\alpha}^{\beta} \left[f(\theta)\right]^2\,d\theta$$
>
> Units: square units ($\text{m}^2$, $\text{cm}^2$, etc.).

> [!tip] Quick fact: closed-form polar areas frequently tested on the board
> - **Circle through the pole** $r = 2a\cos\theta$, $r = 2a\sin\theta$, or $r = a(\sin\theta + \cos\theta)$: traced **once** in an interval of length **$\pi$**, not $2\pi$. Integrating from $0$ to $2\pi$ doubles the true area.
> - **Rose curves $r = a\cos n\theta$ or $r = a\sin n\theta$ ($n \ge 2$):**
>   - **$n$ odd ($n$ petals):** traced **once** in $[0, \pi]$; total area $= \dfrac{1}{4}\pi a^2$ (one petal $= \dfrac{\pi a^2}{4n}$).
>   - **$n$ even ($2n$ petals):** traced **once** in $[0, 2\pi]$; total area $= \dfrac{1}{2}\pi a^2$ (one petal $= \dfrac{\pi a^2}{4n}$).
> - **Lemniscate of Bernoulli** $r^2 = a^2\cos 2\theta$ or $r^2 = a^2\sin 2\theta$: two symmetric loops, defined only where $\cos 2\theta \ge 0$ (or $\sin 2\theta \ge 0$); total area $= a^2$ (no $\pi$).
> - **Cardioid** $r = a(1 \pm \cos\theta)$ or $a(1 \pm \sin\theta)$: traced once in $[0, 2\pi]$; total area $= \dfrac{3}{2}\pi a^2$.

![[c2-4-04.png|580]]
*(a) Four-petal rose $r = 8\cos 2\theta$ with one half-petal $[0, \pi/4]$ shaded and differential sector $dA = \frac{1}{2}r^2\,d\theta$; (b) region inside $r = 3\cos\theta$ and outside $r = 1 + \cos\theta$ bounded between intersection rays $\theta = -\pi/3$ and $\theta = \pi/3$.*

> [!example] Worked Example 6. Area inside a single polar curve
> Find the total area enclosed by each polar curve:  
> **(a)** $r = 8\cos 2\theta$ *(DAY 12 Lecture Polar Sample 2; Take-Home #92)*;  
> **(b)** $r = 2(\sin\theta + \cos\theta)$ *(DAY 12 Lecture Polar Sample 3; Take-Home #58)*;[^th58-double]  
> **(c)** $r^2 = 16\cos\theta$ *(DAY 12 Lecture #17)* and $r^2 = 2a^2\cos\theta$ *(DAY 12 Take-Home #18)*;  
> **(d)** $r^2 = 2a^2\cos 2\theta$ *(DAY 12 Lecture #18; cf. Take-Home #15, #50)*.
>
> **Basis.** Determine the exact angular interval on which $r^2 \ge 0$ and the curve is traced once without overlap, exploit symmetry, and integrate $\frac{1}{2}r^2\,d\theta$.
>
> **(a) Four-petal rose $r = 8\cos 2\theta$:**
> Here $n = 2$ (even), so the rose has $2n = 4$ petals and is traced once on $[0, 2\pi]$, or use $8$ identical half-petals with the first half-petal from $\theta = 0$ ($r = 8$) to $\theta = \pi/4$ ($r = 0$):
> $$A = 8\cdot\frac{1}{2}\int_0^{\pi/4} (8\cos 2\theta)^2\,d\theta = 256\int_0^{\pi/4} \frac{1 + \cos 4\theta}{2}\,d\theta = 128\left[\theta + \frac{\sin 4\theta}{4}\right]_0^{\pi/4} = 128\left(\frac{\pi}{4}\right) = 32\pi$$
> *(Check by closed form: $\frac{1}{2}\pi a^2 = \frac{1}{2}\pi(8^2) = 32\pi$.)*
>
> **(b) Off-center circle $r = 2(\sin\theta + \cos\theta)$:**
> Rewrite using $\sin\theta + \cos\theta = \sqrt{2}\sin(\theta + \pi/4)$, so $r = 2\sqrt{2}\sin(\theta + \pi/4)$. This is a circle through the pole of diameter $2\sqrt{2}$ (radius $R = \sqrt{2}$), traced **once** as $\theta$ runs over any interval of length $\pi$ where $r \ge 0$, namely $[-\pi/4, 3\pi/4]$:
> $$A = \frac{1}{2}\int_{-\pi/4}^{3\pi/4} 4(\sin\theta + \cos\theta)^2\,d\theta = 2\int_{-\pi/4}^{3\pi/4} (1 + \sin 2\theta)\,d\theta = 2\left[\theta - \frac{\cos 2\theta}{2}\right]_{-\pi/4}^{3\pi/4} = 2\left[\left(\frac{3\pi}{4} - 0\right) - \left(-\frac{\pi}{4} - 0\right)\right] = 2\pi$$
> *(Check: $\pi R^2 = \pi(\sqrt{2})^2 = 2\pi$. Integrating from $0$ to $2\pi$ traces the circle twice and yields $4\pi$, which is the trap printed in Take-Home #58.)*
>
> **(c) Single-loop curve $r^2 = 16\cos\theta$ and $r^2 = 2a^2\cos\theta$:**
> Real points exist only where $\cos\theta \ge 0$, i.e., $-\pi/2 \le \theta \le \pi/2$ (a single loop symmetric about the polar axis, since $r \to 0$ at $\theta = \pm\pi/2$):
> $$A_{16} = 2\cdot\frac{1}{2}\int_0^{\pi/2} 16\cos\theta\,d\theta = 16\left[\sin\theta\right]_0^{\pi/2} = 16(1 - 0) = 16$$
> Replacing $16$ by $2a^2$ in Take-Home #18 gives:
> $$A_{2a^2} = 2\cdot\frac{1}{2}\int_0^{\pi/2} 2a^2\cos\theta\,d\theta = 2a^2\left[\sin\theta\right]_0^{\pi/2} = 2a^2$$
>
> **(d) Lemniscate $r^2 = 2a^2\cos 2\theta$ (and $r^2 = a^2\cos 2\theta$, $r^2 = 4\cos 2\theta$):**
> Here $\cos 2\theta \ge 0$ gives two symmetric loops: the right loop lies in $-\pi/4 \le \theta \le \pi/4$, and by symmetry the total area is $4$ times the first-quadrant half-loop $[0, \pi/4]$:
> $$A = 4\cdot\frac{1}{2}\int_0^{\pi/4} 2a^2\cos 2\theta\,d\theta = 4a^2\left[\frac{\sin 2\theta}{2}\right]_0^{\pi/4} = 2a^2(1 - 0) = 2a^2$$
> By the same formula, $r^2 = a^2\cos 2\theta$ *(Take-Home #15)* has area $a^2$, and $r^2 = 4\cos 2\theta$ *(Take-Home #50)* has area $4$.
>
> > [!success] Answer
> > (a) $\boxed{32\pi}$ (Option B)  
> > (b) $\boxed{2\pi}$ (Option C in Lecture Sample 3)  
> > (c) $\boxed{16}$ for $r^2 = 16\cos\theta$; $\boxed{2a^2}$ for $r^2 = 2a^2\cos\theta$ (Option B in Take-Home #18)  
> > (d) $\boxed{2a^2}$ for $r^2 = 2a^2\cos 2\theta$ ($\boxed{a^2}$ in Take-Home #15; $\boxed{4}$ in Take-Home #50)

### 4.2 Area between two polar curves

When a region lies inside an outer curve $r_{\text{outer}}(\theta)$ and outside an inner curve $r_{\text{inner}}(\theta)$ across rays $\alpha \le \theta \le \beta$, subtracting the inner sector from the outer sector at each angle $\theta$ gives the differential annular sector $dA = \frac{1}{2}\left(r_{\text{outer}}^2 - r_{\text{inner}}^2\right)\,d\theta$.

> [!info] Area between two polar curves
> If $0 \le r_{\text{inner}}(\theta) \le r_{\text{outer}}(\theta)$ on $[\alpha, \beta]$, the area bounded between the two curves from $\theta = \alpha$ to $\theta = \beta$ is:
> $$A = \frac{1}{2}\int_{\alpha}^{\beta} \left(\left[r_{\text{outer}}(\theta)\right]^2 - \left[r_{\text{inner}}(\theta)\right]^2\right)\,d\theta$$

> [!tip] Quick fact
> - **Pole intersections can happen at different $\theta$ values:** solving $r_1(\theta) = r_2(\theta)$ finds points where both curves meet at the **same** $\theta$, but both curves can also pass through the pole $r = 0$ at **different** angles (for example, $r = 2\sin\theta$ hits the pole at $\theta = 0$, while $r = 2\cos\theta$ hits it at $\theta = \pi/2$). Always check $r_1 = 0$ and $r_2 = 0$ separately and sketch the curves before writing limits.
> - **Overlapping region vs. difference region:** for a region **common to** (inside both) two curves, you usually add separate single-curve integrals split at the intersection ray $\theta^*$, whereas for a region **inside one and outside the other**, you subtract $r_{\text{outer}}^2 - r_{\text{inner}}^2$ over the active ray interval.

> [!example] Worked Example 7. Area between two intersecting polar curves
> **(a)** Find the area that lies inside the circle $r = 3\cos\theta$ and outside the cardioid $r = 1 + \cos\theta$ *(DAY 12 Take-Home #89)*.  
> **(b)** Find the area common to the two circles $r = 2\sin\theta$ and $r = 2\cos\theta$ *(board-format example)*.
>
> **Basis.** Solve $r_1(\theta) = r_2(\theta)$ and $r_i(\theta) = 0$ to identify all boundary rays, determine which curve is outer on each subinterval, and integrate using symmetry.
>
> **(a) Inside $r = 3\cos\theta$, outside $r = 1 + \cos\theta$ (Figure 4(b)):**
> Equate the two radii to find the intersection rays:
> $$3\cos\theta = 1 + \cos\theta \implies 2\cos\theta = 1 \implies \cos\theta = \frac{1}{2} \implies \theta = -\frac{\pi}{3},\ \frac{\pi}{3}$$
> At $\theta = 0$, $r_{\text{circle}} = 3 > r_{\text{cardioid}} = 2$, so the circle is outer on $[-\pi/3, \pi/3]$. Using symmetry across $\theta = 0$:
> $$A = 2\cdot\frac{1}{2}\int_0^{\pi/3} \left[(3\cos\theta)^2 - (1 + \cos\theta)^2\right]\,d\theta = \int_0^{\pi/3} \left(9\cos^2\theta - 1 - 2\cos\theta - \cos^2\theta\right)\,d\theta$$
> $$A = \int_0^{\pi/3} \left(8\cos^2\theta - 2\cos\theta - 1\right)\,d\theta = \int_0^{\pi/3} \left[4(1 + \cos 2\theta) - 2\cos\theta - 1\right]\,d\theta$$
> $$A = \int_0^{\pi/3} \left(3 + 4\cos 2\theta - 2\cos\theta\right)\,d\theta = \left[3\theta + 2\sin 2\theta - 2\sin\theta\right]_0^{\pi/3}$$
> $$A = 3\left(\frac{\pi}{3}\right) + 2\left(\frac{\sqrt{3}}{2}\right) - 2\left(\frac{\sqrt{3}}{2}\right) - 0 = \pi$$
>
> **(b) Area common to $r = 2\sin\theta$ and $r = 2\cos\theta$:**
> First solve $2\sin\theta = 2\cos\theta \implies \tan\theta = 1 \implies \theta = \pi/4$ in the first quadrant (where both radii are nonnegative). Both circles also pass through the pole, but at different angles ($r = 2\sin\theta = 0$ at $\theta = 0$; $r = 2\cos\theta = 0$ at $\theta = \pi/2$).
> - From $\theta = 0$ to $\theta = \pi/4$, the inner boundary of the common lens is $r = 2\sin\theta$ (rising from $0$ to $\sqrt{2}$).
> - From $\theta = \pi/4$ to $\theta = \pi/2$, the inner boundary switches to $r = 2\cos\theta$ (falling from $\sqrt{2}$ to $0$).
> By symmetry across the ray $\theta = \pi/4$:
> $$A = 2\cdot\frac{1}{2}\int_0^{\pi/4} (2\sin\theta)^2\,d\theta = 4\int_0^{\pi/4} \frac{1 - \cos 2\theta}{2}\,d\theta = 2\left[\theta - \frac{\sin 2\theta}{2}\right]_0^{\pi/4} = 2\left(\frac{\pi}{4} - \frac{1}{2}\right) = \frac{\pi}{2} - 1 \approx 0.5708$$
>
> > [!success] Answer
> > (a) $\boxed{\pi}$ (Option A in Take-Home #89)  
> > (b) $\boxed{\dfrac{\pi}{2} - 1 \approx 0.5708}$

---

## 5. Polar arc length and surface area of revolution

### 5.1 Polar arc length

To derive the polar arc-length element $ds$, differentiate $x = r\cos\theta$ and $y = r\sin\theta$ with respect to $\theta$ and substitute into $(ds)^2 = (dx)^2 + (dy)^2$:
$$\left(\frac{dx}{d\theta}\right)^2 + \left(\frac{dy}{d\theta}\right)^2 = (r'\cos\theta - r\sin\theta)^2 + (r'\sin\theta + r\cos\theta)^2 = (r')^2(\cos^2\theta + \sin^2\theta) + r^2(\sin^2\theta + \cos^2\theta) = r^2 + (r')^2$$

Notice that the cross terms $\pm 2rr'\sin\theta\cos\theta$ cancel identically.

> [!info] Polar arc length
> If $r = f(\theta)$ has a continuous derivative $r' = dr/d\theta$ on $[\alpha, \beta]$ and the curve is traced **exactly once** over $[\alpha, \beta]$, its arc length is:
> $$L = \int_{\alpha}^{\beta} ds = \int_{\alpha}^{\beta} \sqrt{r^2 + \left(\frac{dr}{d\theta}\right)^2}\,d\theta$$
>
> Units: length units ($\text{m}$, $\text{cm}$, $\text{ft}$, or linear units).

> [!tip] Quick fact
> - **Cardioid perimeter has no $\pi$:** every cardioid $r = a(1 \pm \cos\theta)$ or $r = a(1 \pm \sin\theta)$ has total perimeter **$8a$** (for $a = 4$, $L = 32$, not $8\pi$).
> - **Logarithmic spiral self-similarity:** for $r = a e^{k\theta}$, $r' = k r$, so $\sqrt{r^2 + (r')^2} = r\sqrt{1 + k^2}$; the radical turns into a constant factor $\sqrt{1 + k^2}$ and reduces the integral to an elementary exponential.

![[c2-4-05.png|580]]
*(a) Cardioid $r = 4(1 - \sin\theta)$ with cusp at the pole ($\theta = \pi/2$), differential arc element $ds = \sqrt{r^2 + (r')^2}\,d\theta$, and exact perimeter $8a = 32$; (b) upper half ($0 \le \theta \le \pi$) of $r = a(1 + \cos\theta)$ revolved about the polar axis ($\theta = 0$) with revolution radius $y = r\sin\theta$.*

> [!example] Worked Example 8. Polar arc length of a cardioid and a logarithmic spiral
> **(a)** Find the perimeter of the cardioid $r = 4(1 - \sin\theta)$ *(DAY 12 Lecture Polar Sample 1; Take-Home #9)*.[^cardioid-pi]  
> **(b)** Find the arc length of the logarithmic spiral $r = e^{2\theta}$ from $\theta = 0$ to $\theta = \pi/2$ *(board-format example)*.
>
> **Basis.** Compute $r' = dr/d\theta$ and simplify $\sqrt{r^2 + (r')^2}$; in (a) start from the cusp at $\theta = \pi/2$ and use symmetry across the $y$-axis so the integrand does not change sign inside the square root.
>
> **(a) Cardioid $r = 4(1 - \sin\theta)$:**
> Differentiate with respect to $\theta$:
> $$r' = -4\cos\theta$$
> $$r^2 + (r')^2 = 16(1 - 2\sin\theta + \sin^2\theta) + 16\cos^2\theta = 16(2 - 2\sin\theta) = 32(1 - \sin\theta)$$
> Because the cardioid is symmetric about the vertical axis ($\theta = \pi/2$ to $\theta = 3\pi/2$), rewrite $1 - \sin\theta = 1 - \cos(\pi/2 - \theta) = 2\sin^2\left(\frac{\pi}{4} - \frac{\theta}{2}\right)$:
> $$ds = \sqrt{64\sin^2\left(\frac{\pi}{4} - \frac{\theta}{2}\right)}\,d\theta = 8\left|\sin\left(\frac{\pi}{4} - \frac{\theta}{2}\right)\right|\,d\theta$$
> Use the right half of the cardioid from $\theta = -\pi/2$ (bottom point, $r = 8$) to $\theta = \pi/2$ (cusp at pole, $r = 0$). On $[-\pi/2, \pi/2]$, the argument $\frac{\pi}{4} - \frac{\theta}{2}$ lies in $[0, \pi/2]$, so $\sin\left(\frac{\pi}{4} - \frac{\theta}{2}\right) \ge 0$ throughout:
> $$L = 2\int_{-\pi/2}^{\pi/2} 8\sin\left(\frac{\pi}{4} - \frac{\theta}{2}\right)\,d\theta = 16\left[2\cos\left(\frac{\pi}{4} - \frac{\theta}{2}\right)\right]_{-\pi/2}^{\pi/2} = 32\left(\cos 0 - \cos\frac{\pi}{2}\right) = 32(1 - 0) = 32$$
>
> **(b) Logarithmic spiral $r = e^{2\theta}$ on $[0, \pi/2]$:**
> $$r' = 2e^{2\theta}$$
> $$ds = \sqrt{\left(e^{2\theta}\right)^2 + \left(2e^{2\theta}\right)^2}\,d\theta = \sqrt{5e^{4\theta}}\,d\theta = \sqrt{5}\,e^{2\theta}\,d\theta$$
> $$L = \int_0^{\pi/2} \sqrt{5}\,e^{2\theta}\,d\theta = \frac{\sqrt{5}}{2}\left[e^{2\theta}\right]_0^{\pi/2} = \frac{\sqrt{5}}{2}\left(e^{\pi} - 1\right) \approx 24.754$$
>
> > [!success] Answer
> > (a) $\boxed{32}$ (exact $8a$ with $a = 4$; none of the $\pi$-multiples printed in Lecture Sample 1 or Take-Home #9 is correct)  
> > (b) $\boxed{\dfrac{\sqrt{5}}{2}\left(e^{\pi} - 1\right) \approx 24.754}$

### 5.2 Polar surface area of revolution

Combining the polar arc-length element $ds = \sqrt{r^2 + (r')^2}\,d\theta$ with the rectangular revolution distances $y = r\sin\theta$ (distance to the polar axis $\theta = 0$) and $x = r\cos\theta$ (distance to the vertical axis $\theta = \pi/2$) yields the polar surface-area formulas.

> [!info] Polar surface area of revolution
> Let $r = f(\theta)$ be smooth on $[\alpha, \beta]$ and assume the generating arc lies entirely on one side of the axis of revolution without overlapping itself.
>
> - **Revolved about the polar axis ($\theta = 0$, the $x$-axis)**, with $r\sin\theta \ge 0$:
> $$S_{\text{polar axis}} = \int_{\alpha}^{\beta} 2\pi(r\sin\theta)\,\sqrt{r^2 + \left(\frac{dr}{d\theta}\right)^2}\,d\theta$$
> - **Revolved about the line $\theta = \pi/2$ (the $y$-axis)**, with $r\cos\theta \ge 0$:
> $$S_{\theta=\pi/2} = \int_{\alpha}^{\beta} 2\pi(r\cos\theta)\,\sqrt{r^2 + \left(\frac{dr}{d\theta}\right)^2}\,d\theta$$
>
> Units: square length units ($\text{m}^2$, $\text{cm}^2$, etc.).

> [!tip] Quick fact
> - **Integrate over only one half of a symmetric closed curve:** revolving the **entire** cardioid $r = a(1 + \cos\theta)$ ($0 \le \theta \le 2\pi$) about its symmetry axis $\theta = 0$ covers the solid's surface twice (and cancels algebraically if signed $y = r\sin\theta$ is used). Always restrict to the half that stays in the upper half-plane ($0 \le \theta \le \pi$).

> [!example] Worked Example 9. Surface area generated by revolving polar curves
> **(a)** Find the surface area generated by revolving the cardioid $r = a(1 + \cos\theta)$ ($a > 0$) about the polar axis ($\theta = 0$) *(board-format example; Figure 5(b))*.  
> **(b)** Find the surface area generated by revolving the full circle $r = 2a\cos\theta$ ($a > 0$) about the line $\theta = \pi/2$ ($y$-axis), and verify with Pappus's First Proposition *(Capote & Mandawe p. 219; board-format example)*.
>
> **Basis.** Choose the half-plane interval where the radius of revolution ($r\sin\theta$ or $r\cos\theta$) is nonnegative and traces the surface once, compute $ds$, and integrate.
>
> **(a) Cardioid $r = a(1 + \cos\theta)$ about the polar axis ($0 \le \theta \le \pi$):**
> The upper half of the cardioid corresponds to $0 \le \theta \le \pi$, where $y = r\sin\theta \ge 0$.
> $$r' = -a\sin\theta$$
> $$ds = \sqrt{a^2(1 + \cos\theta)^2 + a^2\sin^2\theta}\,d\theta = a\sqrt{2(1 + \cos\theta)}\,d\theta = 2a\cos\frac{\theta}{2}\,d\theta \quad \left(\text{since } \cos\frac{\theta}{2} \ge 0 \text{ on } [0, \pi]\right)$$
> Substitute $r = 2a\cos^2(\theta/2)$ and $\sin\theta = 2\sin(\theta/2)\cos(\theta/2)$:
> $$S = \int_0^{\pi} 2\pi\left[2a\cos^2\frac{\theta}{2}\cdot 2\sin\frac{\theta}{2}\cos\frac{\theta}{2}\right]\left(2a\cos\frac{\theta}{2}\,d\theta\right) = 16\pi a^2\int_0^{\pi} \cos^4\frac{\theta}{2}\sin\frac{\theta}{2}\,d\theta$$
> Let $u = \cos(\theta/2)$, so $du = -\frac{1}{2}\sin(\theta/2)\,d\theta$, with limits $\theta = 0 \implies u = 1$ and $\theta = \pi \implies u = 0$:
> $$S = 32\pi a^2\int_0^1 u^4\,du = 32\pi a^2\left[\frac{u^5}{5}\right]_0^1 = \frac{32}{5}\pi a^2$$
>
> **(b) Circle $r = 2a\cos\theta$ about the $y$-axis ($\theta = \pi/2$):**
> The circle lies entirely in the right half-plane $x = r\cos\theta \ge 0$ and is traced once over $-\pi/2 \le \theta \le \pi/2$.
> $$r' = -2a\sin\theta \implies ds = \sqrt{4a^2\cos^2\theta + 4a^2\sin^2\theta}\,d\theta = 2a\,d\theta$$
> Integrate over $[-\pi/2, \pi/2]$ using even symmetry:
> $$S = 2\int_0^{\pi/2} 2\pi(2a\cos^2\theta)(2a\,d\theta) = 16\pi a^2\int_0^{\pi/2} \cos^2\theta\,d\theta = 16\pi a^2\left(\frac{\pi}{4}\right) = 4\pi^2 a^2$$
> *(Pappus check: the circle has radius $a$, circumference $L = 2\pi a$, and centroid at distance $\bar{x} = a$ from the $y$-axis, so $S = 2\pi\bar{x}L = 2\pi(a)(2\pi a) = 4\pi^2 a^2$.)*
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{32}{5}\pi a^2}$  
> > (b) $\boxed{4\pi^2 a^2}$

---

## 6. Self-checks

> [!question]- 1. For the astroid $x = \cos^3 t$, $y = \sin^3 t$, find $dy/dx$ and $d^2y/dx^2$ at $t = \pi/4$. Why does dividing $\ddot{y}$ by $\ddot{x}$ give the wrong second derivative?
> > [!success]- Answer
> > Compute $\dot{x} = -3\cos^2 t\sin t$ and $\dot{y} = 3\sin^2 t\cos t$, so $\dfrac{dy}{dx} = -\tan t$, which equals $\boxed{-1}$ at $t = \pi/4$. Differentiating $-\tan t$ with respect to $t$ gives $-\sec^2 t$, and dividing by $\dot{x}$ yields $\dfrac{d^2y}{dx^2} = \dfrac{-\sec^2 t}{-3\cos^2 t\sin t} = \dfrac{1}{3\sin t\cos^4 t}$; at $t = \pi/4$, this equals $\boxed{\dfrac{4\sqrt{2}}{3} \approx 1.886}$ (concave upward). Computing $\ddot{y}/\ddot{x}$ drops the chain-rule factor $1/\dot{x}$ and misses the quotient structure, so it yields $-1$ instead of $+4\sqrt{2}/3$.

> [!question]- 2. Find the total perimeter of the astroid $x = a\cos^3 t$, $y = a\sin^3 t$ ($a > 0$, $0 \le t \le 2\pi$). What happens if you drop the absolute-value bars in $\sqrt{\dot{x}^2 + \dot{y}^2}$ and integrate directly from $0$ to $2\pi$?
> > [!success]- Answer
> > $\dot{x}^2 + \dot{y}^2 = 9a^2\sin^2 t\cos^2 t(\cos^2 t + \sin^2 t) = 9a^2\sin^2 t\cos^2 t$, so $ds = 3a|\sin t\cos t|\,dt$. By four-quadrant symmetry, integrate over $[0, \pi/2]$ where $\sin t\cos t \ge 0$:
> > $L = 4\int_0^{\pi/2} 3a\sin t\cos t\,dt = 6a\left[\sin^2 t\right]_0^{\pi/2} = \boxed{6a}$.
> > Dropping the absolute-value bars gives $\int_0^{2\pi} 3a\sin t\cos t\,dt = 0$ because $\sin t\cos t$ alternates signs across quadrants.

> [!question]- 3. A curve has polar equation $r = 2(1 + \cos\theta)$. At $\theta = \pi$, both $dx/d\theta$ and $dy/d\theta$ equal $0$. Does the curve have no tangent line at the pole, a vertical tangent, or a horizontal tangent?
> > [!success]- Answer
> > It has a **horizontal cusp tangent** ($y = 0$). When both $dx/d\theta = 0$ and $dy/d\theta = 0$, $dy/dx$ takes the indeterminate form $0/0$ and must be evaluated as a limit; L'Hôpital's rule gives $\lim_{\theta\to\pi} dy/dx = 0$ (Section 3.2, Worked Example 5(c)).

> [!question]- 4. Find the total area enclosed by the 3-petal rose $r = 6\sin 3\theta$. What wrong result do you get if you blindly integrate $\frac{1}{2}\int_0^{2\pi} r^2\,d\theta$?
> > [!success]- Answer
> > Because $n = 3$ is odd, the entire 3-petal rose is traced once on $[0, \pi]$ (each petal spans $\pi/3$ radians):
> > $A = 3\cdot\frac{1}{2}\int_0^{\pi/3} 36\sin^2(3\theta)\,d\theta = 54\cdot\frac{\pi}{6} = \boxed{9\pi}$ (matching $\frac{1}{4}\pi a^2 = \frac{1}{4}\pi(36) = 9\pi$). Integrating from $0$ to $2\pi$ traces every petal twice and gives $18\pi$.

> [!question]- 5. For the limaçon with an inner loop $r = 1 + 2\cos\theta$, set up and evaluate the area of the inner loop alone and the area between the outer and inner loops.
> > [!success]- Answer
> > Setting $r = 0$ gives $\cos\theta = -1/2$, so the inner loop is traced for $\theta \in [2\pi/3, 4\pi/3]$ (where $r \le 0$). Using symmetry on $[2\pi/3, \pi]$:
> > $A_{\text{inner}} = \int_{2\pi/3}^{\pi} (1 + 2\cos\theta)^2\,d\theta = \left[3\theta + 4\sin\theta + \sin 2\theta\right]_{2\pi/3}^{\pi} = \boxed{\pi - \dfrac{3\sqrt{3}}{2} \approx 0.5435}$.
> > The outer loop (including the interior of the inner loop) is traced on $[-2\pi/3, 2\pi/3]$: $A_{\text{outer}} = 2\pi + \frac{3\sqrt{3}}{2}$. Subtracting gives the area **between** the two loops: $\boxed{\pi + 3\sqrt{3} \approx 8.338}$.

> [!question]- 6. If you revolve the upper semicircle of $r = 2a\cos\theta$ ($0 \le \theta \le \pi/2$) about the polar axis ($\theta = 0$), what solid surface is generated and what is its area?
> > [!success]- Answer
> > $r = 2a\cos\theta$ is a circle of radius $a$ centered at $(a, 0)$. Revolving its upper semicircle ($0 \le \theta \le \pi/2$) about the $x$-axis generates a **sphere of radius $a$**:
> > $S = \int_0^{\pi/2} 2\pi(2a\cos\theta\sin\theta)(2a\,d\theta) = 4\pi a^2\int_0^{\pi/2} \sin 2\theta\,d\theta = \boxed{4\pi a^2}$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Parametric derivatives ($dy/dx$, $d^2y/dx^2$) and tangents
- **Spot it:** Equations give $x = f(t)$, $y = g(t)$ and ask for slope, concavity, horizontal/vertical tangents, or $d^2y/dx^2$ at a given $t$.
- **3-Minute Steps:**
  1. Differentiate $x(t)$ and $y(t)$ separately to get $\dot{x}$ and $\dot{y}$.
  2. Form $dy/dx = \dot{y}/\dot{x}$. Set $\dot{y} = 0$ ($\dot{x} \neq 0$) for horizontal tangents; set $\dot{x} = 0$ ($\dot{y} \neq 0$) for vertical tangents.
  3. For $d^2y/dx^2$, differentiate the simplified $dy/dx$ with respect to $t$, then divide by $\dot{x}$ once more.
- **Traps & conventions:** Never divide $\ddot{y}$ by $\ddot{x}$. If $\dot{x} = \dot{y} = 0$, use L'Hôpital's rule on $\dot{y}/\dot{x}$ instead of declaring the slope undefined.
- **Sanity check:** For a circle $x = R\cos t, y = R\sin t$, verify $dy/dx = -\cot t$ and $d^2y/dx^2 = -1/(R\sin^3 t)$.

### Pattern 2: Parametric area, arc length, and surface area
- **Spot it:** Given $x(t), y(t)$ and $t \in [\alpha, \beta]$; asked for $\int xy\,dx$, $\int xy\,dy$, area under the curve, arc length $L$, or surface area $S$.
- **3-Minute Steps:**
  1. Compute $\dot{x}$ and $\dot{y}$. Check if the curve is traced once without sign flips on $[\alpha, \beta]$.
  2. For parametric integrals/area: substitute $dx = \dot{x}\,dt$ (or $dy = \dot{y}\,dt$) directly with the $t$-limits.
  3. For arc length: simplify $ds = \sqrt{\dot{x}^2 + \dot{y}^2}\,dt$ (complete the square or apply $1 - \cos t = 2\sin^2(t/2)$).
  4. For surface area: multiply $ds$ by $2\pi y(t)$ (about $x$-axis) or $2\pi x(t)$ (about $y$-axis).
- **Traps & conventions:** Board items writing $\int_0^2 xy\,dx$ with parametric $x(t), y(t)$ use $[0, 2]$ as **$t$-limits**. Always take $|\sin(t/2)|$ or restrict to a half-interval where the integrand is nonnegative.
- **Sanity check:** Compare $L$ against the straight chord distance $\sqrt{\Delta x^2 + \Delta y^2}$; arc length must strictly exceed the chord for curved arcs.

### Pattern 3: Polar areas (single curve and between two curves)
- **Spot it:** Equation $r = f(\theta)$ or $r^2 = g(\theta)$ asking for enclosed area or area inside one curve and outside another.
- **3-Minute Steps:**
  1. Check the **minimum period** that traces the curve once without overlap: $\pi$ for $r = a\cos\theta$ or odd-$n$ roses; $2\pi$ for cardioids, limaçons, and even-$n$ roses; only where $r^2 \ge 0$ for $r^2 = g(\theta)$ forms.
  2. Use closed-form templates if applicable (rose $\frac{1}{4}\pi a^2$ odd / $\frac{1}{2}\pi a^2$ even; cardioid $\frac{3}{2}\pi a^2$; lemniscate $r^2 = a^2\cos 2\theta \to a^2$).
  3. For two curves, solve $r_1(\theta) = r_2(\theta)$ AND $r_i(\theta) = 0$ separately; integrate $\frac{1}{2}\int_\alpha^\beta (r_{\text{outer}}^2 - r_{\text{inner}}^2)\,d\theta$ (for "inside A, outside B") or add split single integrals (for "common to A and B").
- **Traps & conventions:** Double counting $[0, 2\pi]$ on $r = 2(\sin\theta + \cos\theta)$ gives $4\pi$ instead of $2\pi$. Distinguish $r^2 = a^2\cos 2\theta$ (2 loops, area $a^2$) from $r^2 = a^2\cos\theta$ (1 loop on $[-\pi/2, \pi/2]$, area $a^2$).
- **Sanity check:** For $r = a\cos n\theta$, a single petal sits inside a wedge of width $\pi/n$ and radius $a$, so total area must be less than $\pi a^2$.

### Pattern 4: Polar tangents, arc length, and surface area
- **Spot it:** Given $r = f(\theta)$, asked for tangent slope, horizontal/vertical tangents, perimeter/arc length, or surface area of revolution.
- **3-Minute Steps:**
  1. Compute $r' = dr/d\theta$.
  2. For tangent slope: use $dy/dx = \dfrac{r'\sin\theta + r\cos\theta}{r'\cos\theta - r\sin\theta}$, or use $r(\theta_0) = 0$ for pole tangents $\theta = \theta_0$.
  3. For arc length: compute $ds = \sqrt{r^2 + (r')^2}\,d\theta$. For cardioids, use $8a$ directly or integrate twice over the half-interval from the pole cusp to the opposite vertex.
  4. For surface area: integrate $2\pi(r\sin\theta)\,ds$ (polar axis) or $2\pi(r\cos\theta)\,ds$ ($\theta = \pi/2$) over **one half** of a symmetric curve.
- **Traps & conventions:** Cardioid perimeter is $8a$ (no $\pi$). On the calculator, switch to **radian mode** before evaluating any trig integral or slope numerically.
- **Sanity check:** A cardioid $r = a(1 + \cos\theta)$ fits inside a circle of radius $2a$ (circumference $4\pi a \approx 12.57a$) and wraps around a circle of radius $a$ (circumference $2\pi a \approx 6.28a$), so $L = 8a$ sits cleanly between them.

---

## Appendix A. Formula sheet

### Parametric calculus ($x = f(t)$, $y = g(t)$)

| Quantity | Formula | Conditions / units |
|---|---|---|
| First derivative | $\dfrac{dy}{dx} = \dfrac{\dot{y}}{\dot{x}}$ | $\dot{x} \neq 0$; dimensionless slope in $(x, y)$ |
| Second derivative | $\dfrac{d^2y}{dx^2} = \dfrac{\frac{d}{dt}(dy/dx)}{\dot{x}} = \dfrac{\dot{x}\ddot{y} - \dot{y}\ddot{x}}{(\dot{x})^3}$ | $\dot{x} \neq 0$; $\text{units}(y)/\text{units}(x)^2$ |
| Horizontal / vertical tangent | Horizontal: $\dot{y} = 0,\ \dot{x} \neq 0$; Vertical: $\dot{x} = 0,\ \dot{y} \neq 0$ | If both $= 0$, take $\lim \dot{y}/\dot{x}$ |
| Area under curve | $A = \displaystyle\int_{\alpha}^{\beta} y(t)\dot{x}(t)\,dt$ | $y(t) \ge 0$, $\dot{x}(t) \ge 0$, single pass; sq. units |
| Arc-length element | $ds = \sqrt{\dot{x}^2 + \dot{y}^2}\,dt$ | Length units |
| Arc length | $L = \displaystyle\int_{\alpha}^{\beta} \sqrt{\dot{x}^2 + \dot{y}^2}\,dt$ | Curve traversed once; length units |
| Surface area about $x$-axis | $S_x = \displaystyle\int_{\alpha}^{\beta} 2\pi\,y(t)\sqrt{\dot{x}^2 + \dot{y}^2}\,dt$ | $y(t) \ge 0$, single pass; sq. units |
| Surface area about $y$-axis | $S_y = \displaystyle\int_{\alpha}^{\beta} 2\pi\,x(t)\sqrt{\dot{x}^2 + \dot{y}^2}\,dt$ | $x(t) \ge 0$, single pass; sq. units |

### Polar calculus ($r = f(\theta)$, $r' = dr/d\theta$)

| Quantity | Formula | Conditions / units |
|---|---|---|
| Cartesian bridge | $x = r\cos\theta,\quad y = r\sin\theta$ | $\theta$ in radians |
| Tangent slope | $\dfrac{dy}{dx} = \dfrac{r'\sin\theta + r\cos\theta}{r'\cos\theta - r\sin\theta}$ | $dx/d\theta \neq 0$ |
| Radius-tangent angle $\psi$ | $\tan\psi = \dfrac{r}{r'}$, $\quad\phi = \theta + \psi$ | $r' \neq 0$ |
| Tangent at the pole | Ray $\theta = \theta_0$ where $r(\theta_0) = 0$ and $r'(\theta_0) \neq 0$ | Slope $= \tan\theta_0$ |
| Area (single curve) | $A = \dfrac{1}{2}\displaystyle\int_{\alpha}^{\beta} r^2\,d\theta$ | Single non-overlapping trace; sq. units |
| Area (between curves) | $A = \dfrac{1}{2}\displaystyle\int_{\alpha}^{\beta} \left(r_{\text{outer}}^2 - r_{\text{inner}}^2\right)\,d\theta$ | $0 \le r_{\text{inner}} \le r_{\text{outer}}$; sq. units |
| Polar arc-length element | $ds = \sqrt{r^2 + (r')^2}\,d\theta$ | Length units |
| Polar arc length | $L = \displaystyle\int_{\alpha}^{\beta} \sqrt{r^2 + (r')^2}\,d\theta$ | Single trace; length units |
| Surface area about $\theta = 0$ | $S_x = \displaystyle\int_{\alpha}^{\beta} 2\pi(r\sin\theta)\sqrt{r^2 + (r')^2}\,d\theta$ | $r\sin\theta \ge 0$, single pass; sq. units |
| Surface area about $\theta = \pi/2$ | $S_y = \displaystyle\int_{\alpha}^{\beta} 2\pi(r\cos\theta)\sqrt{r^2 + (r')^2}\,d\theta$ | $r\cos\theta \ge 0$, single pass; sq. units |

### Closed-form board curves (memorized checks)

| Curve | Equation | Single-trace domain | Total area | Total perimeter |
|---|---|---|---|---|
| Polar circle | $r = 2a\cos\theta$ or $2a\sin\theta$ | Length $\pi$ | $\pi a^2$ | $2\pi a$ |
| Cardioid | $r = a(1 \pm \cos\theta)$ or $a(1 \pm \sin\theta)$ | $[0, 2\pi]$ | $\dfrac{3}{2}\pi a^2$ | $8a$ |
| Rose ($n$ odd) | $r = a\cos n\theta$ or $a\sin n\theta$ | $[0, \pi]$ ($n$ petals) | $\dfrac{1}{4}\pi a^2$ | — |
| Rose ($n$ even) | $r = a\cos n\theta$ or $a\sin n\theta$ | $[0, 2\pi]$ ($2n$ petals) | $\dfrac{1}{2}\pi a^2$ | — |
| Lemniscate | $r^2 = a^2\cos 2\theta$ or $a^2\sin 2\theta$ | Two loops (where $\ge 0$) | $a^2$ | — |
| Cycloid (1 arch) | $x = a(t - \sin t),\ y = a(1 - \cos t)$ | $[0, 2\pi]$ | $3\pi a^2$ | $8a$ |
| Astroid | $x = a\cos^3 t,\ y = a\sin^3 t$ | $[0, 2\pi]$ | $\dfrac{3}{8}\pi a^2$ | $6a$ |

---

## Appendix B. Board traps

1. **Cardioid perimeter printed with $\pi$.** The perimeter of $r = 4(1 - \sin\theta)$ is $8a = 32$ (not $8\pi$ or $2\pi$), even though several printed reviewers list only multiples of $\pi$ among the choices *(DAY 12 Lecture Polar Sample 1; Take-Home #9)*.
2. **Double counting circles and odd-petal roses over $[0, 2\pi]$.** Both $r = 2a\cos\theta$ (and $r = 2(\sin\theta + \cos\theta)$) and odd-petal roses $r = a\sin 3\theta$ trace their entire graph in an interval of length $\pi$. Integrating from $0$ to $2\pi$ doubles the area ($4\pi$ instead of $2\pi$ in *DAY 12 Take-Home #58*).
3. **Confusing $r^2 = 2a^2\cos\theta$ with $r^2 = 2a^2\cos 2\theta$.** $r^2 = 2a^2\cos 2\theta$ is a two-loop lemniscate ($\theta \in [-\pi/4, \pi/4]$ doubled), whereas $r^2 = 2a^2\cos\theta$ is a single-loop curve ($\theta \in [-\pi/2, \pi/2]$). Both evaluate to $2a^2$, so verify the domain of nonnegativity before setting limits.
4. **Computing $d^2y/dx^2$ as $\ddot{y}/\ddot{x}$.** Always compute $\dfrac{d}{dt}(dy/dx)$ and divide by $\dot{x}$ again; $\ddot{y}/\ddot{x}$ omits the chain factor $1/\dot{x}$.
5. **Treating $dr/d\theta$ as the polar tangent slope.** The tangent slope is $dy/dx = \dfrac{r'\sin\theta + r\cos\theta}{r'\cos\theta - r\sin\theta}$, not $r'$.
6. **Missing pole intersections at different angles.** Two polar curves can cross at the origin at different values of $\theta$ (e.g., $r = 2\sin\theta$ and $r = 2\cos\theta$). Check $r_1 = 0$ and $r_2 = 0$ separately in addition to $r_1(\theta) = r_2(\theta)$.
7. **Forgetting absolute-value bars in arc length.** When $\sqrt{\dot{x}^2 + \dot{y}^2}$ or $\sqrt{r^2 + (r')^2}$ simplifies to $\sqrt{f(t)^2} = |f(t)|$, integrating across a sign change cancels positive and negative segments (giving $0$ for the astroid on $[0, 2\pi]$). Split at the zeros or integrate one symmetric piece.
8. **Revolving an entire symmetric polar curve in surface area.** Integrating $2\pi(r\sin\theta)\,ds$ over $[0, 2\pi]$ on $r = a(1 + \cos\theta)$ cancels or double-counts the surface. Integrate only over $[0, \pi]$ (upper half) or $[-\pi/2, \pi/2]$ (right half for $\theta = \pi/2$).
9. **Fixed $0$ to $\pi/2$ limits printed in Capote & Mandawe's polar area box.** Book p. 209 writes $A = \frac{1}{2}\int_0^{\pi/2} r^2\,d\theta$ as a generic formula box; those limits apply only to the drawn first-quadrant wedge, whereas general polar curves require tracing non-overlapping bounds $\alpha \le \theta \le \beta$.
10. **Ellipse perimeter approximation vs. exact length.** Capote & Mandawe p. 218 prints $P = 2\pi\sqrt{(a^2 + b^2)/2}$ without flagging that it is an approximation; the exact ellipse perimeter is the elliptic integral $4a\,E(e)$.
11. **Parameter vs. coordinate limits in $\int_a^b xy\,dx$.** In *DAY 12 Lecture Double Integration Sample Problems 3–4*, the printed limits $0$ to $2$ are values of $t$, not $x$ or $y$.
12. **Degree mode on the calculator.** Every trig differentiation, polar slope, and definite integral in radians fails numerically if the calculator is left in DEG mode.

---

## Appendix C. Source index

| Source | Location | Used in |
|---|---|---|
| Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 8 | PDF p. 115 (book p. 207: Definite Integrals, Wallis Formula) | Sections 4.1, 5.2 (referenced in closed-form trig integrals) |
| Capote & Mandawe, Ch. 8 | PDF p. 116 (book p. 209: XVI. Plane Areas in Polar Form) | Section 4.1; Appendix B; Figure `c2-4-04.png` |
| Capote & Mandawe, Ch. 8 | PDF pp. 115–119 (book pp. 208, 210–216: Cartesian areas, volumes, pumping work, spring work, centroids) | not used here (belongs to Calculus 2 Pack 3) |
| Capote & Mandawe, Ch. 8 | PDF p. 120 (book pp. 217–218: Length of the Curve, Parabolic Segment, Perimeter of Ellipse) | Section 2.2; Appendix B; Figure `c2-4-02.png` |
| Capote & Mandawe, Ch. 8 | PDF p. 121 (book p. 219: Pappus First Proposition; p. 220: Double/Triple Integrals) | Sections 2.3, 5.2; Example 9; Figure `c2-4-05.png` (Double/Triple Integrals belong to Pack 6) |
| DAY 12 Integral Calculus 1, Lecture Problems | Double Integration Sample (3)–(4) | Section 2.1; Example 2(a)–(b); Appendix B |
| DAY 12 Integral Calculus 1, Lecture Problems | Polar Sample (1)–(3); problems 17–18, 21 | Examples 3(a), 6(a)–(d), 8(a); Appendix B |
| DAY 12 Integral Calculus 1, Lecture Problems | problems 1–16, 19–20, remaining Sample Problems | not used here (integration techniques in Packs 1–2; Cartesian area/arc length/centroids in Pack 3; double/triple integrals in Pack 6) |
| DAY 12 Integral Calculus 1, Take-Home Problems | problems 9–10, 15, 18, 50, 58, 81, 89, 92 | Examples 3(a), 6(a)–(d), 7(a), 8(a); Appendix B |
| DAY 12 Integral Calculus 1, Take-Home Problems | remaining problems (1–8, 11–14, 16–17, 19–49, 51–57, 59–80, 82–88, 90–91, 93–100) | not used here (integration techniques in Packs 1–2; Cartesian applications in Pack 3; double integral in Pack 6) |
| DAY 13 Integral Calculus 2, Lecture & Take-Home Problems | Lecture #8; Take-Home #15, #50, #58, #99 (surface area & Pappus First Proposition) | Example 4(a) (parametric circle revolution), Section 5.2 (Pappus check); remaining Cartesian surface-area, volume, work, hydrostatic, centroid, and moment-of-inertia items belong to Pack 3 |

[^param-limits]: DAY 12 Lecture Double Integration Sample Problems (3) and (4) write $\int_0^2 xy\,dx$ and $\int_0^2 xy\,dy$ for $x = t^3$, $y = 7t^2$. Evaluating the limits as $t = 0$ to $t = 2$ gives $672$ (Option A) and $1792$ (Option C), whereas interpreting $0$ to $2$ as $x$-limits or $y$-limits produces irrational fractional powers absent from the printed options. *(DAY 12 Lecture Double Integration Sample Problems 3–4)*
[^cm-p218]: Capote & Mandawe (p. 218) prints `Note: dy/dy = y'` below the rectangular arc-length boxes; the intended differential notation is $dy/dx = y'$. *(Capote & Mandawe p. 218)*
[^ellipse-approx]: Capote & Mandawe (p. 218) lists $P = 2\pi\sqrt{(a^2 + b^2)/2}$ as the perimeter of an ellipse without marking it as an approximation. For an ellipse with $a = 5$ and $b = 3$, the formula gives $2\pi\sqrt{17} \approx 25.906$, whereas the exact elliptic integral $4a\,E(e)$ gives $25.527$ ($+1.49\%$ error). *(Capote & Mandawe p. 218)*
[^cm-p209]: Capote & Mandawe (p. 209, Section XVI) displays $A = \frac{1}{2}\int_0^{\pi/2} r^2\,d\theta$ in its general polar-area box and labels the top axis intercept $(r, \pi/2)$. Those fixed limits apply only to the illustrated first-quadrant sector; the general polar area formula uses arbitrary non-overlapping rays $\theta = \alpha$ and $\theta = \beta$. *(Capote & Mandawe p. 209)*
[^th58-double]: DAY 12 Lecture Polar Sample (3) correctly lists $2\pi$ as Option C for the area enclosed by $r = 2(\sin\theta + \cos\theta)$. DAY 12 Take-Home #58 repeats the same question but prints Option C as $4\pi$ (the double-counted value obtained from integrating over $[0, 2\pi]$ instead of a single period $\pi$) and omits $2\pi$. *(DAY 12 Lecture Polar Sample 3; Take-Home #58)*
[^cardioid-pi]: Both DAY 12 Lecture Polar Sample (1) and DAY 12 Take-Home #9 ask for the perimeter of $r = 4(1 - \sin\theta)$ and print the options $2\pi$, $\pi$, $8\pi$, and $3\pi$. Because a cardioid $r = a(1 - \sin\theta)$ has exact perimeter $8a$, the true value is $32$ (with no $\pi$ factor); all four printed options are erroneous. *(DAY 12 Lecture Polar Sample 1; Take-Home #9)*
