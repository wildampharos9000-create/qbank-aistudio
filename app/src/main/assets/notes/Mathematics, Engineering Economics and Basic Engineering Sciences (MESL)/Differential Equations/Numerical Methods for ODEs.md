---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Differential Equations
semester: 2nd Year - 1st Semester
topic: "Numerical methods & series solutions for ODEs"
subtopic:
  - "Euler, RK4 & power series / Frobenius methods"
concepts:
  - initial value problem discretization and uniform mesh
  - Euler's method (tangent-line, integral, finite-difference, and Taylor views)
  - Heun's method (improved Euler / predictor-corrector trapezoidal)
  - modified Euler's method (explicit midpoint method)
  - Taylor series methods of order p and total-derivative chain rule
  - local truncation error (LTE), global truncation error (GTE), and order of accuracy
  - Richardson error estimation and step-halving convergence test
  - Runge-Kutta methods (2-stage RK2 family, RK3, classical 4-stage RK4)
  - linear multistep and Adams-Bashforth-Moulton predictor-corrector methods
  - numerical integration of higher-order ODEs and first-order systems
  - Lipschitz convergence, absolute stability, stability regions, and stiffness basics
sources:
  - "Kohler & Johnson, Elementary Differential Equations with Boundary Value Problems (2nd ed.), Sec. 2.10 (book pp. 89-99, PDF pp. 106-116), Sec. 4.9 (book pp. 288-298, PDF pp. 305-315), Ch. 7 (book pp. 471-511, PDF pp. 488-528)"
  - "Standard numerical ODE analysis (Adams-Bashforth-Moulton multistep formulas, backward Euler implicit stability, and stiffness ratio)"
status: unread
board-subject: MESL
tags:
  - differential-equations
  - numerical-methods
  - euler-method
  - heun-method
  - midpoint-method
  - taylor-series-method
  - runge-kutta
  - rk4
  - predictor-corrector
  - truncation-error
  - stiffness
  - reading-pack
needs:
  - "[[ODE Fundamentals and Qualitative Analysis]]"
  - "[[Differentials, Newton-Raphson and Indeterminate Forms]]"
---

# Numerical Methods for ODEs

> [!abstract] Overview
> - **Section 1 (Discretization and Euler's method):** why most engineering ODEs require numerical marching, uniform meshes, four derivations of Euler's method (tangent line, integral equation, finite difference, Taylor truncation), and concavity bias (Worked Example 1).
> - **Section 2 (Second-order predictor-corrector and midpoint methods):** improving the integral approximation with the trapezoidal rule (Heun's method) and the midpoint rule (modified Euler's method), plus textbook naming conventions (Worked Example 2).
> - **Section 3 (Taylor series methods and error analysis):** computing higher derivatives from $y' = f(t, y)$ via the chain rule, $p$-th order Taylor methods, local versus global truncation error, Big-$O$ order of accuracy, step-halving convergence checks, and Richardson error estimation (Worked Example 3).
> - **Section 4 (Runge-Kutta methods):** matching Taylor expansions through nested slope evaluations, the two-stage RK2 family, three-stage RK3, and the classical four-stage fourth-order Runge-Kutta (RK4) algorithm (Worked Example 4).
> - **Section 5 (Multistep predictor-corrector methods):** Adams-Bashforth explicit predictors, Adams-Moulton implicit correctors, the PECE loop, and RK4 startup requirements (Worked Example 5).
> - **Section 6 (Systems of ODEs and numerical stability):** rewriting $m$-th order ODEs as first-order systems $\mathbf{y}' = \mathbf{f}(t, \mathbf{y})$, vector RK4 on a damped nonlinear pendulum, Lipschitz convergence, absolute stability regions, stiff ODEs, and implicit backward Euler stepping (Worked Examples 6 and 7).
> - **Practice and reference tools:** 7 folded self-checks (Section 7), the Board-Exam Solving Guide (Under 3 Minutes), Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index). Analytical ODE techniques belong to [[First-Order ODEs]] and [[Higher-Order Linear ODEs]]; qualitative slope fields and existence-uniqueness live in [[ODE Fundamentals and Qualitative Analysis]].

**Sources.** Werner E. Kohler and Lee W. Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed., Addison-Wesley), Section 2.10 (book pp. 89-99), Section 4.9 (book pp. 288-298), and Chapter 7 including Appendices 1 and 2 (book pp. 471-511), cited by section and book page as *(Kohler & Johnson Sec. 7.2, p. 474)*. Standard collegiate numerical analysis supplies the Adams-Bashforth-Moulton multistep formulas, Ralston's RK2 variant, backward Euler A-stability, and the stiffness ratio where Kohler & Johnson restrict Chapter 7 to explicit one-step methods.

**How to read this pack.** Sections 1, 2, and 4 cover the hand-computed algorithms (Euler, Heun, Modified Euler, and RK4) that appear most often in timed exams. Section 3 explains why higher-order methods beat Euler's method and how to estimate error without knowing the exact solution. Sections 5 and 6 extend these tools to multistep solvers, second-order mechanical systems, and stiff equations where step-size stability overrides accuracy.

**Assumed background.** Initial value problems, direction fields, Picard-Lindelöf uniqueness, finite-time blow-up, and concavity from slope fields ($y'' = f_t + f_y f$) from [[ODE Fundamentals and Qualitative Analysis]]; tangent-line linear approximation $L(x) = f(a) + f'(a)(x - a)$, differentials $dy = f'(x)\,dx$, and Newton-Raphson root-finding from [[Differentials, Newton-Raphson and Indeterminate Forms]]; and basic definite integration rules (Riemann sums, trapezoidal rule, and Simpson's rule).

## 1. Discretization and Euler's method

### 1.1 Numerical solutions and uniform meshes

Closed-form analytical methods from [[First-Order ODEs]] work only for narrow families of equations. Even a simple linear ODE such as $y' = 2ty + 1$ produces an integral with no elementary antiderivative, while nonlinear equations such as the damped pendulum $\theta'' + 0.2\theta' + \sin\theta = 0$ have no closed-form solution in terms of elementary functions at all *(Kohler & Johnson Sec. 2.10, pp. 89, 95)*. In engineering practice, almost every realistic initial value problem (IVP) is solved numerically.

Consider the scalar first-order initial value problem on a closed interval $[t_0, t_0 + T]$:
$$y' = f(t, y), \qquad y(t_0) = y_0, \qquad t_0 \le t \le t_0 + T$$
(In Philippine board problems, the independent variable is often written $x$ instead of $t$, giving $y' = f(x, y)$ with $y(x_0) = y_0$; every formula in this pack is identical under $t \leftrightarrow x$.)

A numerical solver does **not** return a formula for $y(t)$. Instead, it divides $[t_0, t_0 + T]$ into $N$ subintervals using discrete mesh points (grid points) $t_0 < t_1 < t_2 < \dots < t_N = t_0 + T$ and produces a table of discrete values $y_0, y_1, y_2, \dots, y_N$ that approximate the true solution values $y(t_0), y(t_1), \dots, y(t_N)$ *(Kohler & Johnson Sec. 7.1, pp. 471-472)*.

> [!info] Uniform mesh and step size ($h$)
> A **uniform partition** (or uniform mesh) of $[t_0, t_0 + T]$ into $N$ equal subintervals has **step size** (or step length):
> $$h = \frac{T}{N} = \frac{t_N - t_0}{N}$$
> and mesh points:
> $$t_n = t_0 + nh, \qquad n = 0, 1, 2, \dots, N$$
> The starting point $(t_0, y_0)$ is exact from the initial condition. Every subsequent value $y_n$ is a numerical approximation to the unknown exact value $y(t_n)$.
>
> *(Kohler & Johnson Sec. 7.1, pp. 471-472)*

> [!tip] Quick fact
> Keep $y(t_n)$ and $y_n$ strictly distinct in your notation: $y(t_n)$ is the **exact** solution evaluated at $t_n$, whereas $y_n$ is the **computed numerical approximation** at $t_n$. Only at $n = 0$ are they guaranteed equal ($y_0 = y(t_0)$).

### 1.2 Four derivations of Euler's method

Suppose we have already reached $(t_n, y_n)$ and want to advance one step of length $h$ to $(t_{n+1}, y_{n+1})$. Four distinct perspectives all lead to **Euler's method**, and each perspective later unlocks a different class of better algorithms *(Kohler & Johnson Sec. 2.10, pp. 90-91; Sec. 4.9, p. 289; Sec. 7.2, pp. 473-477)*:

1. **Direction-field / tangent-line view (geometry).** From [[ODE Fundamentals and Qualitative Analysis]], the ODE gives the slope of the solution curve passing through $(t_n, y_n)$ as $f(t_n, y_n)$. From [[Differentials, Newton-Raphson and Indeterminate Forms]], the tangent-line linearization through $(t_n, y_n)$ is $L(t) = y_n + f(t_n, y_n)(t - t_n)$. Walking along this tangent line for one step $t_{n+1} - t_n = h$ lands at $y_{n+1} = y_n + h f(t_n, y_n)$. Repeating this step traces a polygonal path through the slope field *(Kohler & Johnson Sec. 2.10, pp. 90-91)*.
2. **Integral-equation view (quadrature).** Integrating $y'(s) = f(s, y(s))$ from $t_n$ to $t_{n+1}$ gives the exact identity:
   $$y(t_{n+1}) = y(t_n) + \int_{t_n}^{t_{n+1}} f(s, y(s))\,ds$$
   Approximating the integral by a single left-endpoint rectangle of width $h$ and height $f(t_n, y_n)$ gives $y_{n+1} = y_n + h f(t_n, y_n)$. Replacing that rectangle with the trapezoidal rule or midpoint rule generates Heun's method and modified Euler's method in Section 2 *(Kohler & Johnson Sec. 7.2, pp. 473-474)*.
3. **Finite-difference view.** Replacing the derivative limit $y'(t_n) = \lim_{\Delta t \to 0}\frac{y(t_n + \Delta t) - y(t_n)}{\Delta t}$ with the forward difference quotient $\frac{y_{n+1} - y_n}{h} = f(t_n, y_n)$ and solving for $y_{n+1}$ yields Euler's formula. This view extends cleanly to vector systems in Section 6 *(Kohler & Johnson Sec. 4.9, p. 289)*.
4. **Taylor-series view.** Expanding $y(t_n + h) = y(t_n) + y'(t_n)h + \frac{y''(t_n)}{2!}h^2 + \dots$ and truncating after the linear term gives $y_{n+1} = y_n + h f(t_n, y_n)$. Keeping higher powers of $h$ leads directly to Taylor series methods (Section 3) and Runge-Kutta methods (Section 4) *(Kohler & Johnson Sec. 7.2, pp. 476-477)*.

> [!info] Euler's method (Forward Euler / Tangent-line method)
> For the IVP $y' = f(t, y)$, $y(t_0) = y_0$ with uniform step size $h$, **Euler's method** generates the sequence:
> $$y_{n+1} = y_n + h\,f(t_n, y_n), \qquad t_{n+1} = t_n + h, \qquad n = 0, 1, \dots, N - 1$$
> For a variable step size, replace $h$ by $(t_{n+1} - t_n)$.
>
> *(Kohler & Johnson Sec. 2.10, pp. 91-93)*

### 1.3 Concavity bias and step-size behavior

Because Euler's method walks along a straight tangent line on each subinterval, its error direction follows the same concavity rule proven in [[Differentials, Newton-Raphson and Indeterminate Forms]] *(Kohler & Johnson Sec. 2.10, p. 94; Sec. 7.1, p. 472)*:
- When the solution curve is **concave up** ($y'' > 0$), every tangent line lies **below** the curve, so Euler's method **underestimates** $y(t)$.
- When the solution curve is **concave down** ($y'' < 0$), every tangent line lies **above** the curve, so Euler's method **overestimates** $y(t)$.
- Shrinking $h$ samples the direction field more frequently and reduces the drift, but because Euler's method is only first order (Section 3.3), cutting $h$ in half cuts the error roughly in half while doubling the number of steps.

![[numode-01-euler-geometry-concavity.webp|560]]
*Figure 1.1. (a) Euler's polygonal path ($h = 0.1$) underestimating the concave-up exact solution of $y' = t^2 + y$, $y(2) = 1$ (Worked Example 1). (b) Step-size comparison ($h = 0.10$ vs. $h = 0.05$) on $y' = y^2$, $y(0) = 1$ approaching the vertical asymptote at $t = 1$ (reproduced from Kohler & Johnson Sec. 2.10 Ex. 1, p. 92, and Sec. 7.1 Fig. 7.1, p. 472).*

> [!tip] Quick fact
> Before computing a single step, check concavity using $y'' = f_t + f_y f$ from [[ODE Fundamentals and Qualitative Analysis]]. If $y'' > 0$ throughout the interval, your Euler answer **must** be smaller than the exact value; if it comes out larger, recheck your arithmetic.

> [!example] Worked Example 1. Three steps of Euler's method *(Kohler & Johnson Sec. 2.10 Ex. 1, p. 92)*
> Apply Euler's method to the initial value problem
> $$y' = t^2 + y, \qquad y(2) = 1$$
> with step size $h = 0.1$ to approximate $y(2.1)$, $y(2.2)$, and $y(2.3)$. Compare the approximations against the exact solution $y(t) = 11e^{t - 2} - (t^2 + 2t + 2)$ and verify the concavity bias.
>
> **Basis:** Euler's recursion $y_{k+1} = y_k + h\,f(t_k, y_k)$ with $f(t, y) = t^2 + y$, $t_0 = 2.0$, $y_0 = 1.0$, and $h = 0.1$.
>
> **Step 1. Advance from $t_0 = 2.0$ to $t_1 = 2.1$**
> Evaluate the starting slope at $(2.0, 1.0)$:
> $$f(2.0, 1.0) = (2.0)^2 + 1.0 = 5.0000$$
> Apply Euler's update:
> $$y_1 = y_0 + h\,f(t_0, y_0) = 1.0 + (0.1)(5.0000) = 1.5000$$
> Exact check: $y(2.1) = 11e^{0.1} - (2.1^2 + 4.2 + 2) = 1.5469$ (error $= +0.0469$).
>
> **Step 2. Advance from $t_1 = 2.1$ to $t_2 = 2.2$**
> Evaluate the slope at $(2.1, 1.5000)$:
> $$f(2.1, 1.5000) = (2.1)^2 + 1.5000 = 4.41 + 1.5000 = 5.9100$$
> Apply Euler's update:
> $$y_2 = y_1 + h\,f(t_1, y_1) = 1.5000 + (0.1)(5.9100) = 2.0910$$
> Exact check: $y(2.2) = 11e^{0.2} - (2.2^2 + 4.4 + 2) = 2.1954$ (error $= +0.1044$).
>
> **Step 3. Advance from $t_2 = 2.2$ to $t_3 = 2.3$**
> Evaluate the slope at $(2.2, 2.0910)$:
> $$f(2.2, 2.0910) = (2.2)^2 + 2.0910 = 4.84 + 2.0910 = 6.9310$$
> Apply Euler's update:
> $$y_3 = y_2 + h\,f(t_2, y_2) = 2.0910 + (0.1)(6.9310) = 2.7841$$
> Exact check: $y(2.3) = 11e^{0.3} - (2.3^2 + 4.6 + 2) = 2.9584$ (error $= +0.1743$).
>
> **Step 4. Concavity check**
> Differentiate $y' = t^2 + y$: $y'' = 2t + y' = t^2 + 2t + y$. On $t \ge 2$ with $y \ge 1$, $y'' > 0$ everywhere, so the curve is strictly concave up. As expected, every Euler approximation underestimates the exact value, and the gap grows at each step because each new tangent starts below the true curve.
>
> > [!success] Answer
> > $y_1 = \boxed{1.5000} \approx y(2.1)$, $y_2 = \boxed{2.0910} \approx y(2.2)$, and $y_3 = \boxed{2.7841} \approx y(2.3)$ (exact $y(2.3) = 2.9584$; error $= 0.1743$, underestimating due to $y'' > 0$).

## 2. Second-order predictor-corrector and midpoint methods

### 2.1 Improving the integral approximation

Euler's method drifts quickly because it holds the left-endpoint slope $f(t_n, y_n)$ frozen across the entire interval $[t_n, t_{n+1}]$. Returning to the exact integral equation from Section 1.2,
$$y(t_{n+1}) = y(t_n) + \int_{t_n}^{t_{n+1}} f(s, y(s))\,ds$$
we can improve accuracy without differentiating $f$ by replacing the left Riemann sum with a **second-order quadrature rule**: either the **trapezoidal rule** or the **midpoint rule** *(Kohler & Johnson Sec. 7.2, pp. 474-475)*.

Because the unknown future value $y(t_{n+1})$ (or midpoint value $y(t_n + h/2)$) appears inside $f$ on the right-hand side, both rules begin as **implicit** equations. Substituting a preliminary Euler estimate into the right-hand side converts each rule into an **explicit** two-stage algorithm *(Kohler & Johnson Sec. 7.2, pp. 474-475)*.

### 2.2 Heun's method (Improved Euler's method)

Applying the trapezoidal rule to the integral gives the implicit trapezoidal equation:
$$y_{n+1} \approx y_n + \frac{h}{2}\bigl[f(t_n, y_n) + f(t_{n+1}, y_{n+1})\bigr]$$
Using Euler's method as a **predictor** $y_{n+1}^* = y_n + h\,f(t_n, y_n)$ inside the right-hand slope and then averaging the start slope and predicted end slope as a **corrector** produces **Heun's method** *(Kohler & Johnson Sec. 7.2, pp. 474-475)*.

> [!info] Heun's method (Improved Euler's method)
> For $y' = f(t, y)$, $y(t_0) = y_0$ with step size $h$:
> $$K_1 = f(t_n, y_n), \qquad y_{n+1}^* = y_n + h K_1 \quad (\text{Euler predictor})$$
> $$K_2 = f(t_n + h, y_{n+1}^*) = f\bigl(t_{n+1}, y_n + h\,f(t_n, y_n)\bigr)$$
> $$y_{n+1} = y_n + \frac{h}{2}(K_1 + K_2) \quad (\text{trapezoidal corrector})$$
> Heun's method is an explicit one-step **second-order** method (local truncation error $O(h^3)$, global error $O(h^2)$) requiring **2 function evaluations per step**.
>
> *(Kohler & Johnson Sec. 7.2, p. 475; Sec. 7.4 Ex. 1, pp. 493-494)*

### 2.3 Modified Euler's method (Explicit midpoint method)

Applying the midpoint rule to the integral gives $y(t_{n+1}) \approx y(t_n) + h\,f\!\left(t_n + \frac{h}{2},\, y(t_n + \frac{h}{2})\right)$. Approximating the midpoint state by a half-step of Euler's method produces **modified Euler's method** *(Kohler & Johnson Sec. 7.2, p. 475)*.

> [!info] Modified Euler's method (Explicit midpoint method)
> For $y' = f(t, y)$, $y(t_0) = y_0$ with step size $h$:
> $$K_1 = f(t_n, y_n)$$
> $$K_2 = f\!\left(t_n + \frac{h}{2},\; y_n + \frac{h}{2}K_1\right)$$
> $$y_{n+1} = y_n + h K_2$$
> Modified Euler's method is also **second-order** (global error $O(h^2)$) and requires **2 function evaluations per step**.
>
> *(Kohler & Johnson Sec. 7.2, p. 475)*

> [!warning] Textbook naming conflict: "Improved Euler" vs. "Modified Euler"
> Authors do not agree on these two names *(Kohler & Johnson Sec. 7.2 footnote 1, p. 475)*:
> - **Kohler & Johnson (following Henrici):** **Heun's method** = **Improved Euler** = trapezoidal average $\frac{h}{2}(K_1 + K_2)$; **Modified Euler** = midpoint slope $h\,f(t_n + \frac{h}{2}, y_n + \frac{h}{2}K_1)$.
> - **Burden & Faires / some Philippine reviewers:** occasionally call the trapezoidal average "Modified Euler" and reserve "Midpoint method" for the half-step scheme.
>
> On an exam, read the formula if it is given; if only a name is given, use Heun = trapezoidal average and Midpoint = half-step slope, and state the formula at the top of your solution.

![[numode-02-heun-midpoint-comparison.webp|560]]
*Figure 2.1. (a) Geometric comparison of Euler, Heun (endpoint-slope average), and Modified Euler (midpoint slope) on a single step of $y' = y^2$, $y(0) = 1$. (b) Accuracy comparison at $h = 0.05$ over $0 \le t \le 0.95$: Heun and Modified Euler track the exact curve closely until near the blow-up at $t = 1$ (reproduced from Kohler & Johnson Sec. 7.2 Ex. 1 and Table 7.1, pp. 475-476).*

For the nonlinear benchmark $y' = y^2$, $y(0) = 1$ with $h = 0.05$ *(Kohler & Johnson Table 7.1, p. 476)*, the reduction in error over Euler's method is large:

| $t_n$ | Euler ($h=0.05$) | Heun ($h=0.05$) | Modified Euler ($h=0.05$) | Exact $y(t_n) = (1 - t_n)^{-1}$ |
|---:|---:|---:|---:|---:|
| $0.00$ | $1.0000$ | $1.0000$ | $1.0000$ | $1.0000$ |
| $0.25$ | $1.3104$ | $1.3326$ | $1.3323$ | $1.3333$ |
| $0.50$ | $1.8844$ | $1.9954$ | $1.9934$ | $2.0000$ |
| $0.75$ | $3.2614$ | $3.9488$ | $3.9289$ | $4.0000$ |
| $0.90$ | $5.5308$ | $9.2615$ | $9.0471$ | $10.0000$ |
| $0.95$ | $7.0603$ | $15.9962$ | $15.2001$ | $20.0000$ |

> [!tip] Quick fact
> When an ODE reduces to pure quadrature $y' = f(t)$ (no $y$ on the right-hand side), Euler's method becomes the **left Riemann sum**, Heun's method becomes the **trapezoidal rule**, and Modified Euler becomes the **midpoint rule** *(Kohler & Johnson Sec. 7.2, pp. 475-476)*.

> [!example] Worked Example 2. Comparing Euler, Heun, and Modified Euler *(Kohler & Johnson Sec. 7.2 Exercise 4, p. 477)*
> For the initial value problem
> $$y' = -y + t, \qquad y(0) = 0$$
> use step size $h = 0.1$ to compute $y_1$, $y_2$, and $y_3$ (approximating $y(0.1)$, $y(0.2)$, and $y(0.3)$) by (a) Euler's method, (b) Heun's method, and (c) Modified Euler's method. Compare against the exact solution $y(t) = t - 1 + e^{-t}$.
>
> **Basis:** $f(t, y) = -y + t$, $t_0 = 0$, $y_0 = 0$, $h = 0.1$.
>
> **Part (a) Euler's method ($y_{n+1} = y_n + 0.1(-y_n + t_n)$)**
> - Step 1 ($t_0 = 0 \to t_1 = 0.1$): $f(0, 0) = 0 \implies y_1 = 0 + 0.1(0) = 0.000000$
> - Step 2 ($t_1 = 0.1 \to t_2 = 0.2$): $f(0.1, 0) = 0.1 \implies y_2 = 0 + 0.1(0.1) = 0.010000$
> - Step 3 ($t_2 = 0.2 \to t_3 = 0.3$): $f(0.2, 0.01) = 0.19 \implies y_3 = 0.01 + 0.1(0.19) = 0.029000$
>
> **Part (b) Heun's method ($y_{n+1} = y_n + 0.05(K_1 + K_2)$)**
> - **Step 1 ($t_0 = 0 \to t_1 = 0.1$):**
>   $$K_1 = f(0, 0) = 0.000000, \qquad y_1^* = 0 + 0.1(0) = 0.000000$$
>   $$K_2 = f(0.1, 0.000000) = 0.100000$$
>   $$y_1 = 0 + 0.05(0 + 0.100000) = 0.005000$$
> - **Step 2 ($t_1 = 0.1 \to t_2 = 0.2$):**
>   $$K_1 = f(0.1, 0.005000) = -0.005000 + 0.1 = 0.095000$$
>   $$y_2^* = 0.005000 + 0.1(0.095000) = 0.014500$$
>   $$K_2 = f(0.2, 0.014500) = -0.014500 + 0.2 = 0.185500$$
>   $$y_2 = 0.005000 + 0.05(0.095000 + 0.185500) = 0.019025$$
> - **Step 3 ($t_2 = 0.2 \to t_3 = 0.3$):**
>   $$K_1 = f(0.2, 0.019025) = 0.180975, \qquad y_3^* = 0.019025 + 0.1(0.180975) = 0.037123$$
>   $$K_2 = f(0.3, 0.037123) = 0.262878$$
>   $$y_3 = 0.019025 + 0.05(0.180975 + 0.262878) = 0.041218$$
>
> **Part (c) Modified Euler's method ($y_{n+1} = y_n + 0.1 K_2$)**
> - **Step 1 ($t_0 = 0 \to t_1 = 0.1$):**
>   $$K_1 = f(0, 0) = 0, \qquad y_{\text{mid}} = 0 + 0.05(0) = 0$$
>   $$K_2 = f(0.05, 0) = 0.050000 \implies y_1 = 0 + 0.1(0.050000) = 0.005000$$
> - **Step 2 ($t_1 = 0.1 \to t_2 = 0.2$):**
>   $$K_1 = 0.095000, \qquad y_{\text{mid}} = 0.005000 + 0.05(0.095000) = 0.009750$$
>   $$K_2 = f(0.15, 0.009750) = 0.140250 \implies y_2 = 0.005000 + 0.1(0.140250) = 0.019025$$
> - **Step 3 ($t_2 = 0.2 \to t_3 = 0.3$):**
>   $$K_1 = 0.180975, \qquad y_{\text{mid}} = 0.019025 + 0.05(0.180975) = 0.028074$$
>   $$K_2 = f(0.25, 0.028074) = 0.221926 \implies y_3 = 0.019025 + 0.1(0.221926) = 0.041218$$
>
> **Comparison at $t_3 = 0.3$:** Exact $y(0.3) = 0.3 - 1 + e^{-0.3} = 0.040818$. Euler's error is $+0.011818$ (29% relative error), whereas both Heun and Modified Euler have error $-0.000399$ (under 1%, a 30-fold reduction). They match identically here because $f(t, y) = -y + t$ is linear in both $t$ and $y$, so all second-order Runge-Kutta methods simplify to the exact same quadratic polynomial update; on nonlinear ODEs such as $y' = y^2$ in Table 7.1, their third-order error terms differ slightly.
>
> > [!success] Answer
> > At $t = 0.3$: Euler $y_3 = \boxed{0.029000}$, Heun $y_3 = \boxed{0.041218}$, Modified Euler $y_3 = \boxed{0.041218}$ (exact $y(0.3) = 0.040818$).

## 3. Taylor series methods and error analysis

### 3.1 Extracting higher derivatives from $y' = f(t, y)$

Euler's method truncates the Taylor series of $y(t_n + h)$ after the $h^1$ term. To retain higher powers $h^2, h^3, \dots, h^p$, we need $y''(t_n), y'''(t_n), \dots, y^{(p)}(t_n)$ directly from the ODE without solving it. When $f(t, y)$ is **analytic** (expandable in a convergent two-variable power series) in an open rectangle containing $(t_0, y_0)$, **Theorem 7.1** guarantees that a unique analytic solution $y(t)$ exists on some interval $(t_0 - \delta, t_0 + \delta)$ *(Kohler & Johnson Sec. 7.3, p. 481)*.

Differentiating the identity $y'(t) = f(t, y(t))$ repeatedly with the multivariable chain rule (already used for slope-field concavity in [[ODE Fundamentals and Qualitative Analysis]]) generates all higher derivatives *(Kohler & Johnson Sec. 7.3, pp. 482-483)*:
$$y' = f$$
$$y'' = \frac{d}{dt}f(t, y(t)) = f_t + f_y\,y' = f_t + f_y f$$
$$y''' = \frac{d}{dt}(f_t + f_y f) = f_{tt} + 2 f_{ty} f + f_{yy} f^2 + f_y f_t + f_y^2 f$$
where subscripts denote partial derivatives evaluated at $(t, y)$.

### 3.2 Taylor series methods of order $p$

Truncating the Taylor expansion after the $h^p$ term and substituting the numerical estimate $y_n$ for $y(t_n)$ defines the **$p$-th order Taylor series method** *(Kohler & Johnson Sec. 7.3, p. 484)*:

> [!info] Taylor series method of order $p$
> $$y_{n+1} = y_n + h\,y'_n + \frac{h^2}{2!}y''_n + \frac{h^3}{3!}y'''_n + \dots + \frac{h^p}{p!}y^{(p)}_n, \qquad n = 0, 1, \dots, N - 1$$
> - **Order 1 ($p = 1$):** $y_{n+1} = y_n + h\,f(t_n, y_n)$ (identical to Euler's method).
> - **Order 2 ($p = 2$):** $y_{n+1} = y_n + h\,f + \dfrac{h^2}{2!}(f_t + f_y f)$.
> - **Order 3 ($p = 3$):** adds $\dfrac{h^3}{3!}\bigl(f_{tt} + 2f_{ty}f + f_{yy}f^2 + f_y f_t + f_y^2 f\bigr)$.
>
> *(Kohler & Johnson Sec. 7.3, p. 484)*

Taylor series methods can reach arbitrarily high accuracy, as shown on $y' = y^2, y(0) = 1$ with $h = 0.05$ where Order 4 reaches $y_{19} = 19.1273$ versus Order 1's $7.0603$ (exact $20.0000$) *(Kohler & Johnson Table 7.2, p. 485)*. Their practical drawback is that computing partial derivatives by hand becomes tedious for $p \ge 3$ and must be computed from scratch for every new ODE. That exact limitation motivates Runge-Kutta methods in Section 4 *(Kohler & Johnson Sec. 7.3, pp. 490-491)*.

### 3.3 One-step methods and truncation error

Every method in Sections 1 through 4 fits the general **explicit one-step form** *(Kohler & Johnson Sec. 7.3, pp. 486-487)*:
$$y_{n+1} = y_n + h\,\phi(t_n, y_n; h)$$
where $\phi(t_n, y_n; h)$ is the **increment function** (the effective average slope across $[t_n, t_{n+1}]$). For Euler's method, $\phi = f(t_n, y_n)$; for Heun's method, $\phi = \frac{1}{2}[f(t_n, y_n) + f(t_n + h, y_n + h f(t_n, y_n))]$.

To measure accuracy rigorously, numerical analysis separates two distinct errors *(Kohler & Johnson Sec. 7.3, pp. 487-489)*:

> [!info] Local truncation error (LTE) and order $p$
> The **local truncation error** $T_{n+1}$ is the error made in a **single step** assuming the step starts exactly on the true solution curve at $(t_n, y(t_n))$:
> $$T_{n+1} = y(t_{n+1}) - \bigl[y(t_n) + h\,\phi(t_n, y(t_n); h)\bigr]$$
> A one-step method has **order $p$** if there exist constants $K > 0$ and $h_0 > 0$ (independent of $n$) such that for all $0 < h \le h_0$:
> $$|T_{n+1}| \le K h^{p+1}, \qquad \text{written } T_{n+1} = O(h^{p+1})$$
> Equivalently, a $p$-th order one-step method replicates the Taylor expansion of $y(t_n + h)$ through the $h^p$ term.[^lte-def]
>
> *(Kohler & Johnson Sec. 7.3, pp. 487-489)*

> [!info] Global truncation error (GTE)
> The **global truncation error** $E_n$ is the total accumulated discrepancy at $t_n$ between the exact solution and the numerical sequence starting from $(t_0, y_0)$:
> $$E_n = y(t_n) - y_n, \qquad n = 0, 1, \dots, N$$
> Because advancing across a fixed interval $[t_0, t_0 + T]$ requires $N = T/h$ steps, each contributing a local error of size $O(h^{p+1})$, the global error loses **one power of $h$** (proven under Lipschitz continuity in Theorem 7.3, Section 6.3):
> $$\max_{0 \le n \le N} |y(t_n) - y_n| \le M h^p, \qquad \text{written } E_n = O(h^p)$$
>
> *(Kohler & Johnson Sec. 7.3, p. 489; Ch. 7 App. 1, p. 507)*

| Method | Function evals / step | Local error (LTE) | Global error (GTE) | Error factor when $h \to h/2$ |
|---|---:|---:|---:|---:|
| Euler (Taylor-1) | 1 | $O(h^2)$ | $O(h^1)$ | $\div 2$ |
| Heun / Modified Euler (RK2) | 2 | $O(h^3)$ | $O(h^2)$ | $\div 4$ |
| Taylor-3 / RK3 | 3 (RK3) | $O(h^4)$ | $O(h^3)$ | $\div 8$ |
| Classical RK4 | 4 | $O(h^5)$ | $O(h^4)$ | $\div 16$ |

![[numode-03-truncation-error-order.webp|560]]
*Figure 3.1. (a) Geometric distinction between local truncation error (stepping off a single integral curve) and global truncation error (accumulated drift across neighboring curves). (b) Log-log convergence plot of global error at $t = 1$ for $y' = t + y$, $y(0) = 1$. The four curves follow straight lines with slopes $1, 2, 3,$ and $4$.*

### 3.4 Step-halving convergence test and Richardson error estimation

In real engineering problems, the exact solution $y(t^*)$ is unknown. Because a $p$-th order method obeys $y(t^*) - y_h \approx C h^p$ for small $h$, running the same solver twice at step size $h$ (giving $y_h$) and step size $h/2$ (giving $y_{h/2}$) yields $y(t^*) - y_{h/2} \approx \frac{1}{2^p}[y(t^*) - y_h]$. Solving this relation for the unknown error $y(t^*) - y_{h/2}$ gives the **Richardson error estimator** *(Kohler & Johnson Sec. 7.2 Exercise 20, p. 479)*:
$$y(t^*) - y_{h/2} \approx \frac{y_{h/2} - y_h}{2^p - 1}$$
- For Euler ($p = 1$): $E_{h/2} \approx y_{h/2} - y_h$.
- For Heun / Modified Euler ($p = 2$): $E_{h/2} \approx \dfrac{y_{h/2} - y_h}{3}$.
- For RK4 ($p = 4$): $E_{h/2} \approx \dfrac{y_{h/2} - y_h}{15}$.

> [!tip] Quick fact
> Shrinking $h$ indefinitely does **not** drive total error to zero on a computer or calculator. Total numerical error is the sum of **truncation error** ($\propto h^p$, decreases as $h \to 0$) and **round-off error** ($\propto \epsilon_{\text{mach}}/h$, grows as step count $N = T/h$ increases). Extremely tiny $h$ wastes floating-point precision and increases total error.

> [!example] Worked Example 3. Second- and third-order Taylor methods and Richardson error check *(Part (a) from Kohler & Johnson Sec. 7.3 Exercise 4, p. 491; Part (b) from Sec. 7.2 Exercise 20, p. 479)*
> **(a)** For the IVP $y' = t^2 + y$, $y(0) = 1$ (exact solution $y(t) = 3e^t - t^2 - 2t - 2$), use $h = 0.1$ to compute two steps ($t = 0.1$ and $t = 0.2$) using the second-order and third-order Taylor series methods.
> **(b)** On $y' = y^2$, $y(0) = 1$, Heun's method at $t^* = 0.50$ gives $y_{h} = 1.995402$ for $h = 0.05$ and $y_{h/2} = 1.998799$ for $h = 0.025$. Estimate the error of $y_{h/2}$ without using the exact solution, then compare against the exact value $y(0.50) = 2.000000$.
>
> **Basis:** Multivariable chain rule for $y'', y'''$; Richardson error estimate $E_{h/2} \approx (y_{h/2} - y_h)/(2^p - 1)$ with $p = 2$ for Heun.
>
> **Part (a) Derive derivative formulas for $y' = t^2 + y$**
> $$y' = t^2 + y$$
> $$y'' = 2t + y' = t^2 + 2t + y$$
> $$y''' = 2 + y'' = t^2 + 2t + 2 + y$$
>
> **Step 1 ($t_0 = 0 \to t_1 = 0.1$ from $y_0 = 1.000000$):**
> Evaluate derivatives at $(0, 1)$: $y'_0 = 1$, $y''_0 = 1$, $y'''_0 = 3$.
> - Order 2:
>   $$y_1^{(2)} = 1 + (0.1)(1) + \frac{(0.1)^2}{2}(1) = 1 + 0.1 + 0.005 = 1.105000$$
> - Order 3:
>   $$y_1^{(3)} = 1.105000 + \frac{(0.1)^3}{6}(3) = 1.105000 + 0.000500 = 1.105500$$
> Exact check: $y(0.1) = 3e^{0.1} - 0.01 - 0.2 - 2 = 1.105513$.
>
> **Step 2 ($t_1 = 0.1 \to t_2 = 0.2$):**
> - Order 2 (from $y_1^{(2)} = 1.105000$):
>   $$y'_1 = (0.1)^2 + 1.105000 = 1.115000, \qquad y''_1 = 2(0.1) + 1.115000 = 1.315000$$
>   $$y_2^{(2)} = 1.105000 + (0.1)(1.115000) + \frac{(0.1)^2}{2}(1.315000) = 1.223075$$
> - Order 3 (from $y_1^{(3)} = 1.105500$):
>   $$y'_1 = 0.01 + 1.105500 = 1.115500, \qquad y''_1 = 0.2 + 1.115500 = 1.315500, \qquad y'''_1 = 2 + 1.315500 = 3.315500$$
>   $$y_2^{(3)} = 1.105500 + (0.1)(1.115500) + \frac{(0.1)^2}{2}(1.315500) + \frac{(0.1)^3}{6}(3.315500) = 1.224180$$
> Exact check: $y(0.2) = 3e^{0.2} - 0.04 - 0.4 - 2 = 1.224208$ (Order-2 error $+0.001133$; Order-3 error $+0.000028$).
>
> **Part (b) Richardson error estimate for Heun ($p = 2$)**
> $$E_{h/2} \approx \frac{y_{h/2} - y_h}{2^2 - 1} = \frac{1.998799 - 1.995402}{3} = \frac{0.003397}{3} = 0.001132$$
> Compare with the exact error: $y(0.50) - y_{h/2} = 2.000000 - 1.998799 = 0.001201$. The estimate predicts the true error within 6% without ever needing the exact solution.
>
> > [!success] Answer
> > - **(a)** At $t = 0.2$: Order-2 Taylor $y_2 = \boxed{1.223075}$; Order-3 Taylor $y_2 = \boxed{1.224180}$ (exact $1.224208$).
> > - **(b)** Richardson error estimate for Heun at $h = 0.025$: $\boxed{0.001132}$ (actual error $0.001201$).

## 4. Runge-Kutta methods

### 4.1 The Runge-Kutta idea: Taylor accuracy without partial derivatives

Runge-Kutta (RK) methods achieve the exact same order of accuracy as $p$-th order Taylor series methods **without computing a single partial derivative of $f(t, y)$**. Instead, an $R$-stage Runge-Kutta method samples the direction field $f(t, y)$ at $R$ carefully chosen points inside the vertical strip $t_n \le t \le t_{n+1}$ and takes a weighted average of those slopes *(Kohler & Johnson Sec. 7.4, pp. 494-497)*:
$$y_{n+1} = y_n + h\sum_{j=1}^{R} A_j K_j$$
where $K_1 = f(t_n, y_n)$ and each subsequent stage $K_j$ evaluates $f$ at a point predicted from earlier stages:
$$K_j = f\!\left(t_n + \alpha_j h,\; y_n + h\sum_{i=1}^{j-1} \beta_{ji} K_i\right), \qquad \sum_{i=1}^{j-1} \beta_{ji} = \alpha_j$$
The weights $A_j$ and stage offsets $\alpha_j, \beta_{ji}$ are chosen so that the two-variable Taylor expansion of the nested function evaluations matches the exact Taylor series of $y(t_n + h)$ through $h^p$ *(Kohler & Johnson Sec. 7.4, pp. 495-497)*.

### 4.2 General two-stage RK2 family

For $R = 2$ stages, let $K_1 = f(t_n, y_n)$ and sample a second slope along the Euler tangent line at fraction $\alpha \in (0, 1]$:
$$K_2 = f\bigl(t_n + \alpha h,\; y_n + \alpha h K_1\bigr), \qquad y_{n+1} = y_n + h(A_1 K_1 + A_2 K_2)$$
Expanding $K_2$ in a two-variable Taylor series about $(t_n, y_n)$ gives *(Kohler & Johnson Sec. 7.4, pp. 495-496)*:
$$y_{n+1} = y_n + h(A_1 + A_2)f + h^2(\alpha A_2)(f_t + f_y f) + O(h^3)$$
Matching this to the second-order Taylor series $y(t_n + h) = y_n + h f + \frac{h^2}{2}(f_t + f_y f) + O(h^3)$ yields **two equations in three unknowns**:
$$A_1 + A_2 = 1, \qquad \alpha A_2 = \frac{1}{2} \implies A_2 = \frac{1}{2\alpha}, \quad A_1 = 1 - \frac{1}{2\alpha}$$
Every choice of $\alpha \in (0, 1]$ defines a valid second-order Runge-Kutta method:
- **$\alpha = 1$ ($A_1 = \frac{1}{2}, A_2 = \frac{1}{2}$):** recovers **Heun's method** (trapezoidal average).
- **$\alpha = \frac{1}{2}$ ($A_1 = 0, A_2 = 1$):** recovers **Modified Euler's method** (explicit midpoint).
- **$\alpha = \frac{2}{3}$ ($A_1 = \frac{1}{4}, A_2 = \frac{3}{4}$):** **Ralston's method**, which minimizes the upper bound on the $O(h^3)$ local truncation error.

### 4.3 Three-stage RK3 and classical fourth-order Runge-Kutta (RK4)

Extending the same Taylor-matching algebra to three stages gives the **classic three-stage, third-order Runge-Kutta (RK3)** method *(Kohler & Johnson Sec. 7.4, p. 497)*:
$$K_1 = f(t_n, y_n), \qquad K_2 = f\!\left(t_n + \frac{h}{2},\, y_n + \frac{h}{2}K_1\right), \qquad K_3 = f(t_n + h,\, y_n - h K_1 + 2h K_2)$$
$$y_{n+1} = y_n + \frac{h}{6}(K_1 + 4K_2 + K_3)$$

The workhorse of general-purpose scientific computing and engineering coursework is the **classical four-stage, fourth-order Runge-Kutta (RK4)** method, which replicates the exact Taylor expansion through $\frac{h^4}{4!}y^{(4)}(t_n)$ using four slope evaluations per step *(Kohler & Johnson Sec. 2.10, p. 95; Sec. 7.4, pp. 497-498)*.

> [!info] Classical fourth-order Runge-Kutta method (RK4)
> For the IVP $y' = f(t, y)$, $y(t_0) = y_0$ with step size $h$:
> $$K_1 = f(t_n, y_n)$$
> $$K_2 = f\!\left(t_n + \frac{h}{2},\; y_n + \frac{h}{2}K_1\right)$$
> $$K_3 = f\!\left(t_n + \frac{h}{2},\; y_n + \frac{h}{2}K_2\right)$$
> $$K_4 = f\bigl(t_n + h,\; y_n + h K_3\bigr)$$
> $$y_{n+1} = y_n + \frac{h}{6}\bigl(K_1 + 2K_2 + 2K_3 + K_4\bigr)$$
> Local truncation error: $T_{n+1} = O(h^5)$. Global truncation error: $E_n = O(h^4)$. Cost: **4 function evaluations per step**.
>
> *(Kohler & Johnson Sec. 2.10, p. 95; Sec. 7.4, p. 497)*

Geometrically, RK4 probes four slopes across $[t_n, t_{n+1}]$ *(Kohler & Johnson Sec. 7.4, pp. 497-498)*:
1. $K_1$ is the slope at the start point $(t_n, y_n)$.
2. $K_2$ is a first midpoint slope found by stepping $h/2$ along $K_1$.
3. $K_3$ is a refined midpoint slope found by stepping $h/2$ from $(t_n, y_n)$ along $K_2$.
4. $K_4$ is the endpoint slope found by stepping a full $h$ from $(t_n, y_n)$ along $K_3$.
5. The weights $\frac{1}{6}(1, 2, 2, 1)$ give twice as much weight to the two midpoint slopes as to the endpoints.

> [!tip] Quick fact
> When $f(t, y) = f(t)$ depends only on $t$, $K_2 = K_3 = f(t_n + h/2)$, so RK4 reduces identically to **Simpson's $1/3$ rule**: $y_{n+1} = y_n + \frac{h}{6}[f(t_n) + 4f(t_n + h/2) + f(t_{n+1})]$. Notice also the stage-to-order threshold: for $R \le 4$ stages, an $R$-stage explicit RK method achieves order $p = R$; for $p = 5$, at least **6 stages** are required (Butcher barrier).

![[numode-04-rk4-stages-and-accuracy.webp|560]]
*Figure 4.1. (a) Geometric construction of the four RK4 stage slopes $K_1, K_2, K_3, K_4$ over a single interval $[t_n, t_{n+1}]$. (b) Performance comparison of Euler's method and RK4 ($h = 0.05$) on $y' = 2ty + 1$, $y(0) = 2$: at $t = 2.0$, RK4 lands at $157.3539$ against the exact $157.3563$, while Euler drifts to $113.2709$ (reproduced from Kohler & Johnson Sec. 2.10 Ex. 3 and Table 2.1, pp. 95-96).*

> [!example] Worked Example 4. Two hand-computed steps of classical RK4 *(standard board-format test IVP)*
> Apply classical RK4 with step size $h = 0.1$ to approximate $y(0.1)$ and $y(0.2)$ for the initial value problem
> $$y' = t + y, \qquad y(0) = 1$$
> Compare the results against the exact solution $y(t) = 2e^t - t - 1$.
>
> **Basis:** Classical RK4 with $f(t, y) = t + y$, $t_0 = 0$, $y_0 = 1$, $h = 0.1$, and $h/2 = 0.05$. Keep 8 decimal places during intermediate steps so round-off does not mask RK4's $O(h^4)$ accuracy.
>
> **Step 1. Advance from $t_0 = 0.0$ to $t_1 = 0.1$**
> $$K_1 = f(0.0, 1.0) = 0.0 + 1.0 = 1.00000000$$
> $$K_2 = f(0.05,\; 1.0 + 0.05(1.0)) = f(0.05, 1.05) = 1.10000000$$
> $$K_3 = f(0.05,\; 1.0 + 0.05(1.10)) = f(0.05, 1.055) = 1.10500000$$
> $$K_4 = f(0.10,\; 1.0 + 0.10(1.105)) = f(0.10, 1.1105) = 1.21050000$$
> Combine the four slopes:
> $$y_1 = 1.0 + \frac{0.1}{6}\bigl[1.00000000 + 2(1.10000000) + 2(1.10500000) + 1.21050000\bigr]$$
> $$y_1 = 1.0 + \frac{0.1}{6}(6.62050000) = 1.11034167$$
> Exact check: $y(0.1) = 2e^{0.1} - 1.1 = 1.11034184$ (error $= +1.69 \times 10^{-7}$).
>
> **Step 2. Advance from $t_1 = 0.1$ to $t_2 = 0.2$**
> $$K_1 = f(0.1, 1.11034167) = 1.21034167$$
> $$K_2 = f(0.15,\; 1.11034167 + 0.05(1.21034167)) = f(0.15, 1.17085875) = 1.32085875$$
> $$K_3 = f(0.15,\; 1.11034167 + 0.05(1.32085875)) = f(0.15, 1.17638460) = 1.32638460$$
> $$K_4 = f(0.20,\; 1.11034167 + 0.10(1.32638460)) = f(0.20, 1.24298013) = 1.44298013$$
> Combine the four slopes:
> $$y_2 = 1.11034167 + \frac{0.1}{6}\bigl[1.21034167 + 2(1.32085875) + 2(1.32638460) + 1.44298013\bigr]$$
> $$y_2 = 1.11034167 + \frac{0.1}{6}(7.94780850) = 1.24280514$$
> Exact check: $y(0.2) = 2e^{0.2} - 1.2 = 1.24280552$ (error $= +3.75 \times 10^{-7}$).
>
> > [!success] Answer
> > $y_1 = \boxed{1.11034167} \approx y(0.1)$ and $y_2 = \boxed{1.24280514} \approx y(0.2)$. Both approximations agree with the exact solution to six decimal places.

## 5. Multistep predictor-corrector methods (Adams-Bashforth-Moulton)

### 5.1 Why multistep methods exist

RK4 is **self-starting** (it needs only $(t_n, y_n)$ to compute $y_{n+1}$), which makes changing step size easy. However, RK4 discards all information from previous steps and pays **4 function evaluations** every single step. When evaluating $f(t, y)$ is computationally expensive (such as a multi-species chemical kinetics model or structural finite-element load step), throwing away previously computed slopes $f_{n-1}, f_{n-2}, f_{n-3}$ wastes work *(Kohler & Johnson Sec. 7.3, p. 487; standard numerical analysis)*.

**Linear multistep methods** achieve high order by fitting an interpolating polynomial through the **already-computed past slopes** $f_n, f_{n-1}, \dots, f_{n-k+1}$ and integrating that polynomial over $[t_n, t_{n+1}]$:
$$y(t_{n+1}) = y(t_n) + \int_{t_n}^{t_{n+1}} P(s)\,ds$$

### 5.2 Adams-Bashforth predictors and Adams-Moulton correctors

Two closely related Adams families pair together:
- **Adams-Bashforth (AB) methods** are **explicit**: $P(s)$ interpolates only past slopes $f_n, f_{n-1}, \dots, f_{n-k+1}$ and extrapolates forward across $[t_n, t_{n+1}]$.
- **Adams-Moulton (AM) methods** are **implicit**: $P(s)$ also includes the future slope $f_{n+1} = f(t_{n+1}, y_{n+1})$, turning extrapolation into interpolation and which shrinks the error constant by roughly an order of magnitude at the same order $p$.

> [!info] Adams-Bashforth-Moulton (ABM) formulas
> Denote $f_j = f(t_j, y_j)$ on a uniform mesh of step size $h$:
> - **2nd-order pair (AB2 predictor + AM2 trapezoidal corrector, $O(h^2)$ global):**
>   $$y_{n+1}^* = y_n + \frac{h}{2}(3f_n - f_{n-1}) \qquad (\text{AB2})$$
>   $$y_{n+1} = y_n + \frac{h}{2}\bigl(f(t_{n+1}, y_{n+1}^*) + f_n\bigr) \qquad (\text{AM2})$$
> - **4th-order pair (AB4 predictor + AM4 corrector, $O(h^4)$ global):**
>   $$y_{n+1}^* = y_n + \frac{h}{24}\bigl(55f_n - 59f_{n-1} + 37f_{n-2} - 9f_{n-3}\bigr) \qquad (\text{AB4})$$
>   $$y_{n+1} = y_n + \frac{h}{24}\bigl(9f(t_{n+1}, y_{n+1}^*) + 19f_n - 5f_{n-1} + f_{n-2}\bigr) \qquad (\text{AM4})$$
>
> *(Standard numerical ODE analysis)*

### 5.3 The PECE workflow and RK4 startup

Because a $k$-step method needs $k$ past slopes before its first step, it is **not self-starting**. The standard 4th-order workflow runs in two phases:
1. **Startup phase:** Starting from $(t_0, y_0)$, run **3 steps of classical RK4** to generate $(t_1, y_1)$, $(t_2, y_2)$, $(t_3, y_3)$ and store $f_0, f_1, f_2, f_3$. (Using a lower-order startup like Euler would pollute the entire fourth-order run.)
2. **PECE marching loop** (for $n = 3, 4, \dots, N - 1$):
   - **P (Predict):** compute $y_{n+1}^*$ explicitly with AB4 (0 new $f$-evaluations).
   - **E (Evaluate):** compute $f_{n+1}^* = f(t_{n+1}, y_{n+1}^*)$ (1st $f$-evaluation).
   - **C (Correct):** compute $y_{n+1}$ with AM4 using $f_{n+1}^*$ (0 new $f$-evaluations).
   - **E (Evaluate):** compute $f_{n+1} = f(t_{n+1}, y_{n+1})$ to store for the next step (2nd $f$-evaluation).

Each PECE step delivers **4th-order accuracy for only 2 function evaluations per step**. That halves the function-evaluation cost compared to RK4's 4 evaluations per step. Moreover, the gap $|y_{n+1} - y_{n+1}^*|$ provides a free built-in local error indicator.

![[numode-05-abm-multistep-workflow.webp|560]]
*Figure 5.1. Two-phase architecture of the 4th-order Adams-Bashforth-Moulton PECE solver: three RK4 startup steps populate the slope history $(f_0, f_1, f_2, f_3)$, after which each PECE cycle advances with only two function evaluations.*

> [!tip] Quick fact
> **Consistency check on Adams coefficients:** the weights inside any Adams-Bashforth or Adams-Moulton formula must always sum to **$1$** (after factoring out $h$). Check AB4: $\frac{55 - 59 + 37 - 9}{24} = \frac{24}{24} = 1$. Check AM4: $\frac{9 + 19 - 5 + 1}{24} = \frac{24}{24} = 1$. If your recalled signs do not sum to $1$, one coefficient is wrong.

> [!example] Worked Example 5. One PECE step of the 2-step Adams-Bashforth-Moulton method *(standard numerical ODE benchmark)*
> Consider the initial value problem
> $$y' = y - t^2 + 1, \qquad y(0) = 0.5$$
> with step size $h = 0.2$ (exact solution $y(t) = (t + 1)^2 - 0.5e^t$). Use one step of RK4 to generate the startup value $y_1 \approx y(0.2)$, then execute one PECE step of the AB2-AM2 predictor-corrector pair to approximate $y(0.4)$.
>
> **Basis:** $f(t, y) = y - t^2 + 1$, $t_0 = 0$, $y_0 = 0.5$, $h = 0.2$.
>
> **Step 1. Startup $y_1$ at $t_1 = 0.2$ via RK4**
> $$K_1 = f(0, 0.5) = 1.500000$$
> $$K_2 = f(0.1,\; 0.5 + 0.1(1.5)) = f(0.1, 0.65) = 1.640000$$
> $$K_3 = f(0.1,\; 0.5 + 0.1(1.64)) = f(0.1, 0.664) = 1.654000$$
> $$K_4 = f(0.2,\; 0.5 + 0.2(1.654)) = f(0.2, 0.8308) = 1.790800$$
> $$y_1 = 0.5 + \frac{0.2}{6}\bigl[1.5 + 2(1.64) + 2(1.654) + 1.7908\bigr] = 0.829293$$
> Exact check: $y(0.2) = 1.44 - 0.5e^{0.2} = 0.829299$.
>
> **Step 2. Store past slopes $f_0$ and $f_1$**
> $$f_0 = f(0, 0.5) = 1.500000$$
> $$f_1 = f(0.2, 0.829293) = 0.829293 - 0.04 + 1 = 1.789293$$
>
> **Step 3. Predict $y_2^*$ at $t_2 = 0.4$ (AB2)**
> $$y_2^* = y_1 + \frac{h}{2}(3f_1 - f_0) = 0.829293 + \frac{0.2}{2}\bigl[3(1.789293) - 1.500000\bigr]$$
> $$y_2^* = 0.829293 + 0.1(3.867879) = 1.216081$$
>
> **Step 4. Evaluate predicted slope $f_2^*$**
> $$f_2^* = f(0.4, 1.216081) = 1.216081 - (0.4)^2 + 1 = 2.056081$$
>
> **Step 5. Correct $y_2$ (AM2 trapezoidal corrector)**
> $$y_2 = y_1 + \frac{h}{2}(f_2^* + f_1) = 0.829293 + 0.1(2.056081 + 1.789293) = 1.213831$$
> Exact check: $y(0.4) = (1.4)^2 - 0.5e^{0.4} = 1.214088$. The AB2 predictor error was $-0.001994$; one AM2 correction cut the error by nearly a factor of $8$ to $+0.000257$.
>
> > [!success] Answer
> > Predicted $y_2^* = 1.216081$; corrected $y_2 = \boxed{1.213831} \approx y(0.4)$ (exact $1.214088$).

## 6. Systems of ODEs and numerical stability

### 6.1 Rewriting an $m$-th order ODE as a first-order system

All algorithms in Sections 1 through 5 appear to handle only first-order scalar ODEs, yet **every higher-order scalar ODE can be rewritten as an equivalent first-order system** simply by naming the dependent variable and its first $m - 1$ derivatives as state variables *(Kohler & Johnson Sec. 7.1, p. 472; Sec. 7.4, pp. 498-499)*:
$$y_1 = y, \qquad y_2 = y', \qquad y_3 = y'', \qquad \dots, \qquad y_m = y^{(m-1)}$$
For an explicit $m$-th order ODE $y^{(m)} = g(t, y, y', \dots, y^{(m-1)})$, differentiating each state variable gives the vector system $\mathbf{y}' = \mathbf{f}(t, \mathbf{y})$:
$$\begin{bmatrix} y_1 \\ y_2 \\ \vdots \\ y_{m-1} \\ y_m \end{bmatrix}' = \begin{bmatrix} y_2 \\ y_3 \\ \vdots \\ y_m \\ g(t, y_1, y_2, \dots, y_m) \end{bmatrix}, \qquad \mathbf{y}(t_0) = \begin{bmatrix} y(t_0) \\ y'(t_0) \\ \vdots \\ y^{(m-1)}(t_0) \end{bmatrix}$$

### 6.2 Vectorized Euler and RK4 for systems

Once the problem is written in vector form $\mathbf{y}' = \mathbf{f}(t, \mathbf{y})$, $\mathbf{y}(t_0) = \mathbf{y}_0$, every one-step formula carries over **symbol for symbol** with bold vectors replacing scalars *(Kohler & Johnson Sec. 4.9, p. 290; Sec. 7.4, p. 498)*:

> [!info] Vector Euler and Vector RK4 for first-order systems
> - **Vector Euler:** $\mathbf{y}_{n+1} = \mathbf{y}_n + h\,\mathbf{f}(t_n, \mathbf{y}_n)$.
> - **Vector RK4:**
>   $$\mathbf{K}_1 = \mathbf{f}(t_n, \mathbf{y}_n)$$
>   $$\mathbf{K}_2 = \mathbf{f}\!\left(t_n + \frac{h}{2},\; \mathbf{y}_n + \frac{h}{2}\mathbf{K}_1\right)$$
>   $$\mathbf{K}_3 = \mathbf{f}\!\left(t_n + \frac{h}{2},\; \mathbf{y}_n + \frac{h}{2}\mathbf{K}_2\right)$$
>   $$\mathbf{K}_4 = \mathbf{f}\bigl(t_n + h,\; \mathbf{y}_n + h\mathbf{K}_3\bigr)$$
>   $$\mathbf{y}_{n+1} = \mathbf{y}_n + \frac{h}{6}\bigl(\mathbf{K}_1 + 2\mathbf{K}_2 + 2\mathbf{K}_3 + \mathbf{K}_4\bigr)$$
> All components of $\mathbf{K}_1$ must be computed **before** any component of $\mathbf{K}_2$, and so on; never advance $y_1$ to $t_{n+1}$ before finishing the stages for $y_2$.
>
> *(Kohler & Johnson Sec. 7.4, p. 498)*

As a physical demonstration, consider the damped nonlinear pendulum $\theta'' + 0.2\theta' + \sin\theta = 0$ with $\theta(0) = 0\text{ rad}$ and $\theta'(0) = 3\text{ rad/s}$ *(Kohler & Johnson Sec. 7.4 Ex. 2, pp. 499-501)*. Setting $y_1 = \theta$ and $y_2 = \theta'$ converts it to:
$$\begin{bmatrix} y_1 \\ y_2 \end{bmatrix}' = \begin{bmatrix} y_2 \\ -\sin y_1 - 0.2 y_2 \end{bmatrix}, \qquad \mathbf{y}(0) = \begin{bmatrix} 0 \\ 3 \end{bmatrix}$$
Integrating with vector RK4 at $h = 0.05$ reveals physical behavior that linearized small-angle theory ($\sin\theta \approx \theta$) completely misses: the pendulum swings all the way past the inverted top position ($\theta = \pi$) to a peak angle of $\theta \approx 8.28\text{ rad}$ (one full $2\pi$ revolution plus $115^\circ$), then falls back and settles with decaying oscillations around the downward rest angle $\theta = 2\pi$ *(Kohler & Johnson Sec. 7.4, p. 500)*.

![[numode-06-damped-pendulum-system.webp|560]]
*Figure 6.1. System RK4 simulation ($h = 0.05$) of the damped nonlinear pendulum $\theta'' + 0.2\theta' + \sin\theta = 0$, $\theta(0) = 0$, $\theta'(0) = 3$: (a) angular displacement $\theta(t)$ completing one full turn before settling to $2\pi$; (b) angular velocity $\theta'(t)$ crossing zero at every turning point of $\theta(t)$ (reproduced from Kohler & Johnson Fig. 7.6, p. 500).*

> [!example] Worked Example 6. Converting a 2nd-order IVP to a system and taking one vector RK4 step *(Kohler & Johnson Sec. 7.4 Exercise 23, p. 504)*
> Rewrite the second-order initial value problem
> $$y'' + 2y' + 2y = -2, \qquad y(0) = 0, \qquad y'(0) = 1$$
> as a first-order system, execute one step of vector RK4 with $h = 0.1$ to approximate $y(0.1)$ and $y'(0.1)$, and compare against the exact solution $y(t) = e^{-t}(\cos t + 2\sin t) - 1$.
>
> **Basis:** State vector $\mathbf{y} = [y_1, y_2]^T = [y, y']^T$, $h = 0.1$, $h/2 = 0.05$.
>
> **Step 1. Write the equivalent first-order system**
> Solve for $y'' = -2 - 2y' - 2y$:
> $$\mathbf{y}' = \mathbf{f}(t, \mathbf{y}) = \begin{bmatrix} y_2 \\ -2 - 2y_2 - 2y_1 \end{bmatrix}, \qquad \mathbf{y}_0 = \begin{bmatrix} 0 \\ 1 \end{bmatrix}$$
>
> **Step 2. Compute the four vector stages**
> - **Stage 1:**
>   $$\mathbf{K}_1 = \mathbf{f}(0, [0, 1]^T) = \begin{bmatrix} 1 \\ -2 - 2(1) - 2(0) \end{bmatrix} = \begin{bmatrix} 1.000 \\ -4.000 \end{bmatrix}$$
> - **Stage 2:** $\mathbf{y}_0 + 0.05\mathbf{K}_1 = [0.05,\; 0.80]^T$:
>   $$\mathbf{K}_2 = \begin{bmatrix} 0.80 \\ -2 - 2(0.80) - 2(0.05) \end{bmatrix} = \begin{bmatrix} 0.800 \\ -3.700 \end{bmatrix}$$
> - **Stage 3:** $\mathbf{y}_0 + 0.05\mathbf{K}_2 = [0.04,\; 0.815]^T$:
>   $$\mathbf{K}_3 = \begin{bmatrix} 0.815 \\ -2 - 2(0.815) - 2(0.04) \end{bmatrix} = \begin{bmatrix} 0.815 \\ -3.710 \end{bmatrix}$$
> - **Stage 4:** $\mathbf{y}_0 + 0.1\mathbf{K}_3 = [0.0815,\; 0.629]^T$:
>   $$\mathbf{K}_4 = \begin{bmatrix} 0.629 \\ -2 - 2(0.629) - 2(0.0815) \end{bmatrix} = \begin{bmatrix} 0.629 \\ -3.421 \end{bmatrix}$$
>
> **Step 3. Combine stages to find $\mathbf{y}_1$**
> $$y_{1,1} = 0 + \frac{0.1}{6}\bigl[1.000 + 2(0.800) + 2(0.815) + 0.629\bigr] = \frac{0.1}{6}(4.859) = 0.0809833$$
> $$y_{2,1} = 1 + \frac{0.1}{6}\bigl[-4.000 + 2(-3.700) + 2(-3.710) - 3.421\bigr] = 1 + \frac{0.1}{6}(-22.241) = 0.6293167$$
> Exact check at $t = 0.1$: $y(0.1) = 0.0809830$ (error $-3.1 \times 10^{-7}$), $y'(0.1) = e^{-0.1}(\cos 0.1 - 3\sin 0.1) = 0.6293180$ (error $+1.3 \times 10^{-6}$).
>
> > [!success] Answer
> > $y(0.1) \approx \boxed{0.0809833}$ and $y'(0.1) \approx \boxed{0.6293167}$ (exact: $0.0809830$ and $0.6293180$).

### 6.3 Convergence (Lipschitz condition) vs. absolute stability

Convergence and stability answer two different questions:
- **Convergence (as $h \to 0$):** **Theorem 7.3** guarantees that if $f(t, y)$ is analytic and satisfies a **Lipschitz condition** $|f(t, y_1) - f(t, y_2)| \le K|y_1 - y_2|$ (for example, whenever $|\partial f/\partial y| \le K$ is bounded), then a $p$-th order one-step method converges with global error $\max_n |y(t_n) - y_n| = O(h^p)$ for all sufficiently small $h$ *(Kohler & Johnson Ch. 7 App. 1, pp. 506-507)*.
- **Absolute stability (for a fixed finite $h > 0$):** even for a convergent method, choosing $h$ slightly above a sharp threshold can cause the numerical solution to oscillate wildly and blow up while the exact solution decays smoothly to zero *(Kohler & Johnson Ch. 7 App. 2, pp. 507-509)*.

To locate that threshold, test any method on the **Dahlquist test equation** $y' = \lambda y$, $y(0) = y_0$ with $\operatorname{Re}(\lambda) < 0$ (whose exact solution $y(t) = y_0 e^{\lambda t} \to 0$ as $t \to \infty$). Every one-step method produces a geometric recurrence $y_{n+1} = R(z)\,y_n$ where $z = h\lambda$ and $R(z)$ is the **stability function**:

| Method | Stability function $R(z)$, $z = h\lambda$ | Real negative stability interval ($\lambda < 0$) | Critical step size $h_{\text{crit}}$ |
|---|---|---|---|
| Forward Euler | $1 + z$ | $-2 < h\lambda < 0$ | $h < \dfrac{2}{|\lambda|}$ |
| Heun / Modified Euler (RK2) | $1 + z + \dfrac{z^2}{2}$ | $-2 < h\lambda < 0$ | $h < \dfrac{2}{|\lambda|}$ |
| Classical RK4 | $1 + z + \dfrac{z^2}{2} + \dfrac{z^3}{6} + \dfrac{z^4}{24}$ | $-2.785 < h\lambda < 0$ | $h < \dfrac{2.785}{|\lambda|}$ |
| Backward Euler (implicit) | $\dfrac{1}{1 - z}$ | All $h\lambda < 0$ (A-stable) | Unconditionally stable (any $h > 0$) |

For a linear system $\mathbf{y}' = A\mathbf{y}$ with eigenvalues $\lambda_1, \dots, \lambda_m$ having $\operatorname{Re}(\lambda_j) < 0$, **every** eigenvalue must satisfy $|R(h\lambda_j)| < 1$ *(Kohler & Johnson Ch. 7 App. 2, pp. 508-509)*. Therefore, the **largest-magnitude eigenvalue** $|\lambda_{\max}|$ dictates the maximum stable step size for the entire system!

### 6.4 Stiff ODEs and implicit solvers

A system is called **stiff** when its decay modes operate on vastly different timescales, meaning its **stiffness ratio** $S = |\operatorname{Re}(\lambda_{\max})| / |\operatorname{Re}(\lambda_{\min})|$ is large (typically $S \gg 10$, and often $10^3$ to $10^9$ in chemical kinetics, thermal transients, and heavily damped vibration systems).

Stiffness creates a mismatch between accuracy and stability: the fast transient $e^{\lambda_{\max} t}$ dies out almost instantly and contributes nothing to the smooth long-term solution, yet an **explicit** solver (Euler, Heun, RK4) is still forced to take tiny steps $h < C/|\lambda_{\max}|$ for the entire simulation just to prevent numerical blow-up *(Kohler & Johnson Ch. 7 App. 2, pp. 508-509)*.

The cure is an **implicit method**, the simplest being **Backward Euler**:
$$y_{n+1} = y_n + h\,f(t_{n+1}, y_{n+1})$$
On $y' = \lambda y$, solving for $y_{n+1}$ gives $y_{n+1} = \frac{1}{1 - h\lambda} y_n$. Whenever $\operatorname{Re}(\lambda) < 0$, $|1 - h\lambda| > 1$ for **every** $h > 0$, so $|R(z)| < 1$ across the entire left half of the complex plane (**A-stability**). The price of A-stability is that when $f(t, y)$ is nonlinear, each step requires solving the algebraic equation $g(y_{n+1}) = y_{n+1} - y_n - h\,f(t_{n+1}, y_{n+1}) = 0$ for $y_{n+1}$ using **Newton-Raphson iteration** from [[Differentials, Newton-Raphson and Indeterminate Forms]].

![[numode-07-stability-stiffness.webp|560]]
*Figure 6.2. (a) Stability cliff for Forward Euler on the stiff forced system $y'' + 251y' + 250y = 500\cos(5t)$: $h = 1/130$ tracks the smooth response cleanly, whereas $h = 1/120$ crosses $h_{\text{crit}} = 1/125$ and explodes in alternating oscillations (reproduced from Kohler & Johnson Figs. 7.9-7.10, p. 508). (b) Complex absolute stability regions $|R(z)| \le 1$ in the $z = h\lambda$ plane.*

> [!example] Worked Example 7. Stiffness ratio and stability cliff *(Kohler & Johnson Ch. 7 App. 2, pp. 508-509)*
> Consider the heavily damped mechanical system
> $$y'' + 251y' + 250y = 0, \qquad y(0) = 10, \qquad y'(0) = 0$$
> (a) Write the system matrix $A$, find its eigenvalues $\lambda_1, \lambda_2$, and compute the stiffness ratio.
> (b) Find the critical step size $h_{\text{crit}}$ for Forward Euler and for RK4, and verify why $h = 1/130$ is stable while $h = 1/120$ blows up under Forward Euler.
> (c) Check the amplification factor of Backward Euler at a much larger step size $h = 0.1$.
>
> **Basis:** Characteristic equation $\det(A - \lambda I) = 0$; stability condition $|R(h\lambda_j)| < 1$ for every eigenvalue.
>
> **Part (a) System matrix, eigenvalues, and stiffness ratio**
> Set $y_1 = y$, $y_2 = y'$:
> $$A = \begin{bmatrix} 0 & 1 \\ -250 & -251 \end{bmatrix}$$
> Characteristic polynomial:
> $$\lambda^2 + 251\lambda + 250 = (\lambda + 250)(\lambda + 1) = 0 \implies \lambda_1 = -250, \quad \lambda_2 = -1$$
> Stiffness ratio:
> $$S = \frac{|\lambda_1|}{|\lambda_2|} = \frac{250}{1} = 250$$
> The fast mode $e^{-250t}$ vanishes in less than $0.03\text{ s}$, while the slow mode $e^{-t}$ governs the response for several seconds.
>
> **Part (b) Explicit critical step sizes**
> - **Forward Euler** requires $-2 < h\lambda_1 < 0$:
>   $$h_{\text{crit, Euler}} = \frac{2}{|\lambda_1|} = \frac{2}{250} = \frac{1}{125} = 0.008000$$
>   - At $h = \frac{1}{130} \approx 0.007692$: $R(h\lambda_1) = 1 - \frac{250}{130} = -0.9231 \implies |R| = 0.9231 < 1$ (**stable**).
>   - At $h = \frac{1}{120} \approx 0.008333$: $R(h\lambda_1) = 1 - \frac{250}{120} = -1.0833 \implies |R| = 1.0833 > 1$ (**unstable**: flips sign and grows by $8.3\%$ every step).
> - **Classical RK4** requires $h|\lambda_1| < 2.7853$:
>   $$h_{\text{crit, RK4}} = \frac{2.7853}{250} = 0.011141$$
>   Even RK4 is barely 39% more permissive on step size than Forward Euler.
>
> **Part (c) Backward Euler at $h = 0.1$**
> $$R_{\text{BE}}(h\lambda_1) = \frac{1}{1 - (0.1)(-250)} = \frac{1}{26} = 0.03846 < 1$$
> Backward Euler remains strictly stable at a step size $12.5$ times larger than Forward Euler's stability limit.
>
> > [!success] Answer
> > - **(a)** $\lambda_1 = -250$, $\lambda_2 = -1$; stiffness ratio $S = \boxed{250}$.
> > - **(b)** Forward Euler $h_{\text{crit}} = \boxed{1/125 = 0.008}$; RK4 $h_{\text{crit}} = \boxed{0.01114}$. At $h = 1/120$, $|1 + h\lambda_1| = 1.0833 > 1$ causes oscillatory blow-up.
> > - **(c)** Backward Euler amplification factor $= \boxed{0.03846 < 1}$ (unconditionally stable).

## 7. Self-checks

> [!question]- 1. Apply two steps of Euler's method with $h = 0.2$ to $y' = 2x - y$, $y(0) = 1$, to approximate $y(0.4)$.
> > [!success]- Answer
> > - Step 1 ($x_0 = 0 \to x_1 = 0.2$): $f(0, 1) = 0 - 1 = -1 \implies y_1 = 1 + 0.2(-1) = 0.8000$.
> > - Step 2 ($x_1 = 0.2 \to x_2 = 0.4$): $f(0.2, 0.8) = 2(0.2) - 0.8 = -0.4 \implies y_2 = 0.8 + 0.2(-0.4) = \mathbf{0.7200}$.
> > (Exact $y(x) = 2x - 2 + 3e^{-x}$ gives $y(0.4) = 0.8110$; Euler underestimates because $y'' = 3e^{-x} > 0$.)

> [!question]- 2. Perform one step of Heun's method with $h = 0.1$ on $y' = x + y^2$, $y(0) = 1$, to estimate $y(0.1)$.
> > [!success]- Answer
> > - Start slope: $K_1 = f(0, 1) = 0 + 1^2 = 1.0000$.
> > - Euler predictor: $y_1^* = 1 + 0.1(1) = 1.1000$.
> > - End slope: $K_2 = f(0.1, 1.1) = 0.1 + (1.1)^2 = 1.3100$.
> > - Corrector: $y_1 = 1 + \frac{0.1}{2}(1.0000 + 1.3100) = \mathbf{1.1155}$.

> [!question]- 3. A solver using classical RK4 has a global error of $0.0016$ at $t = 2$ when $h = 0.2$. Estimate the global error at $t = 2$ if the step size is reduced to $h = 0.1$ and then to $h = 0.05$.
> > [!success]- Answer
> > Classical RK4 has global order $p = 4$ ($E \propto h^4$), so halving $h$ divides the error by $2^4 = 16$:
> > - At $h = 0.1$: $E \approx 0.0016 / 16 = \mathbf{0.000100}$ ($1.0 \times 10^{-4}$).
> > - At $h = 0.05$: $E \approx 0.000100 / 16 = \mathbf{0.00000625}$ ($6.25 \times 10^{-6}$).

> [!question]- 4. Execute one step of classical RK4 with $h = 0.5$ on $y' = -2y$, $y(0) = 1$, and compare against $e^{-1} \approx 0.367879$.
> > [!success]- Answer
> > - $K_1 = -2(1) = -2.0$
> > - $K_2 = -2\bigl(1 + 0.25(-2.0)\bigr) = -2(0.5) = -1.0$
> > - $K_3 = -2\bigl(1 + 0.25(-1.0)\bigr) = -2(0.75) = -1.5$
> > - $K_4 = -2\bigl(1 + 0.5(-1.5)\bigr) = -2(0.25) = -0.5$
> > - $y_1 = 1 + \frac{0.5}{6}\bigl[-2.0 + 2(-1.0) + 2(-1.5) - 0.5\bigr] = 1 - \frac{3.75}{6} = \mathbf{0.375000}$ (exact $0.367879$; notice $0.375 = 1 - 1 + \frac{1}{2} - \frac{1}{6} + \frac{1}{24}$, the exact 4th-degree Maclaurin polynomial of $e^{-1}$).

> [!question]- 5. Compute one step of the 2nd-order Taylor series method with $h = 0.1$ for $y' = xy + 1$, $y(0) = 2$.
> > [!success]- Answer
> > - $y'(0) = (0)(2) + 1 = 1$.
> > - Differentiate: $y'' = y + xy' \implies y''(0) = 2 + (0)(1) = 2$.
> > - Update: $y_1 = 2 + (0.1)(1) + \frac{(0.1)^2}{2}(2) = 2 + 0.1 + 0.01 = \mathbf{2.1100}$.

> [!question]- 6. What is the maximum step size $h$ for which Forward Euler remains stable on $y' = -50y$, $y(0) = 1$? What happens at $h = 0.1$ under Forward Euler versus Backward Euler?
> > [!success]- Answer
> > - Forward Euler requires $h < 2/|\lambda| = 2/50 = \mathbf{0.04}$.
> > - At $h = 0.1$: Forward Euler gives $y_1 = 1 + 0.1(-50)(1) = \mathbf{-4.0}$ (sign flips and explodes as $(-4)^n$), whereas Backward Euler gives $y_1 = \frac{1}{1 + 50(0.1)} = \frac{1}{6} \approx \mathbf{0.1667}$ (stays positive and decays monotonically to $0$).

> [!question]- 7. Why can an Adams-Bashforth 4th-order (AB4) solver not start directly from $(t_0, y_0)$ alone?
> > [!success]- Answer
> > AB4 computes $y_{n+1}$ from **four** consecutive slopes $f_n, f_{n-1}, f_{n-2}, f_{n-3}$. At $n = 0$, only $(t_0, y_0)$ and $f_0$ exist, so a self-starting one-step method of matching order (typically three steps of RK4) must first generate $y_1, y_2, y_3$ before AB4 can take over at $n = 3$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Hand-stepping Euler's method
- **Spot it:** Given $y' = f(x, y)$, $y(x_0) = y_0$, step size $h$ (or number of steps $N$ from $x_0$ to $x_N$), asked for $y(x_N)$ using Euler's method.
- **3-Minute Steps:**
  1. Compute $h = (x_N - x_0)/N$ if $N$ is given instead of $h$.
  2. Set up a 3-column scratch table: $x_n$, $y_n$, $f(x_n, y_n)$.
  3. Repeat $y_{n+1} = y_n + h\,f(x_n, y_n)$ and $x_{n+1} = x_n + h$ until $x_n = x_N$.
- **Traps & conventions:** Never plug $x_{n+1}$ into $f$ during an Euler step; always evaluate $f$ at the **old** point $(x_n, y_n)$.
- **Sanity check:** If $y'' = f_x + f_y f > 0$, Euler must fall below the exact curve; if $y'' < 0$, it must sit above.

### Pattern 2: Heun (Improved Euler) vs. Modified Euler (Midpoint)
- **Spot it:** Asked for one or two steps using Heun's method, Improved Euler, or Midpoint method.
- **3-Minute Steps:**
  1. Compute $K_1 = f(x_n, y_n)$.
  2. For **Heun**: compute $y^* = y_n + h K_1$, then $K_2 = f(x_n + h, y^*)$, then $y_{n+1} = y_n + \frac{h}{2}(K_1 + K_2)$.
  3. For **Midpoint**: compute $K_2 = f(x_n + \frac{h}{2}, y_n + \frac{h}{2}K_1)$, then $y_{n+1} = y_n + h K_2$.
- **Traps & conventions:** Do not multiply Heun's $(K_1 + K_2)$ by $h$ without dividing by $2$; do not average $K_1$ and $K_2$ in the Midpoint method (Midpoint uses $K_2$ alone with weight $1$).
- **Sanity check:** On any linear ODE $y' = ax + by + c$, Heun and Midpoint must produce the exact same number.

### Pattern 3: Classical RK4 (one-step calculation)
- **Spot it:** Given $y' = f(x, y)$, $y(x_0) = y_0$, and $h$, asked for $y_1$ (or $K_1, K_2, K_3, K_4$) by 4th-order Runge-Kutta.
- **3-Minute Steps:**
  1. Compute $K_1 = f(x_0, y_0)$.
  2. Compute $K_2 = f(x_0 + \frac{h}{2},\, y_0 + \frac{h}{2}K_1)$.
  3. Compute $K_3 = f(x_0 + \frac{h}{2},\, y_0 + \frac{h}{2}K_2)$.
  4. Compute $K_4 = f(x_0 + h,\, y_0 + h K_3)$.
  5. Combine: $y_1 = y_0 + \frac{h}{6}(K_1 + 2K_2 + 2K_3 + K_4)$.
- **Traps & conventions:** Using $h$ instead of $h/2$ inside $K_2$ and $K_3$, or reusing $K_1$ instead of $K_2$ inside $K_3$, or forgetting the factor of $1/6$.
- **Sanity check:** The weighted slope $\frac{1}{6}(K_1 + 2K_2 + 2K_3 + K_4)$ must lie strictly between $\min(K_i)$ and $\max(K_i)$.

### Pattern 4: Order of accuracy, LTE vs. GTE, and step-halving
- **Spot it:** Conceptual MCQ asking for the local or global error order of Euler/Heun/RK4, or asking how the error changes when $h$ is halved or divided by $k$.
- **3-Minute Steps:**
  1. Recall global order $p$: Euler $p = 1$, Heun/Midpoint $p = 2$, RK4 $p = 4$.
  2. Local truncation error is always one power higher: $\text{LTE} = O(h^{p+1})$, $\text{GTE} = O(h^p)$.
  3. When $h \to h/k$, global error scales by $1/k^p$ (e.g., halving $h$ cuts RK4 error by $2^4 = 16$).
- **Traps & conventions:** Mixing up LTE ($O(h^{p+1})$) and GTE ($O(h^p)$) when an MCQ asks "What is the order of Euler's method?" (Order $= 1$; LTE $= O(h^2)$; GTE $= O(h)$).
- **Sanity check:** A higher-order method always drops faster when $h$ shrinks: $\frac{1}{2} > \frac{1}{4} > \frac{1}{8} > \frac{1}{16}$.

### Pattern 5: System conversion and stability step-size bound
- **Spot it:** Given a 2nd-order ODE $y'' + ay' + by = g(t)$ and asked for the equivalent 1st-order system or the maximum stable Euler step size.
- **3-Minute Steps:**
  1. Define $y_1 = y$ and $y_2 = y'$, so $y_1' = y_2$ and $y_2' = g(t) - ay_2 - by_1$.
  2. For stability, find the eigenvalues $\lambda_1, \lambda_2$ of $A$ (roots of $\lambda^2 + a\lambda + b = 0$).
  3. For negative real eigenvalues, compute $h_{\text{crit}} = 2 / \max_j |\lambda_j|$ (Euler) or $2.785 / \max_j |\lambda_j|$ (RK4).
- **Traps & conventions:** Using the smaller eigenvalue $|\lambda_{\min}|$ instead of $|\lambda_{\max}|$ to set $h_{\text{crit}}$; the fast-decaying mode always sets the stability ceiling.
- **Sanity check:** Substitute $h_{\text{crit}}$ into $|1 + h\lambda_{\max}|$; it must equal exactly $1$.

## Appendix A. Formula sheet

| Method / Concept | Formula | Order / Notes |
|---|---|---|
| Uniform mesh | $h = \dfrac{t_N - t_0}{N}$, $t_n = t_0 + nh$ | $N$ steps from $t_0$ to $t_N$ |
| Forward Euler | $y_{n+1} = y_n + h\,f(t_n, y_n)$ | Order $1$; LTE $O(h^2)$, GTE $O(h)$; 1 eval/step |
| Heun (Improved Euler) | $K_1 = f(t_n, y_n)$, $K_2 = f(t_n + h, y_n + h K_1)$, $y_{n+1} = y_n + \dfrac{h}{2}(K_1 + K_2)$ | Order $2$; LTE $O(h^3)$, GTE $O(h^2)$; 2 evals/step |
| Modified Euler (Midpoint) | $K_1 = f(t_n, y_n)$, $K_2 = f\!\left(t_n + \dfrac{h}{2}, y_n + \dfrac{h}{2}K_1\right)$, $y_{n+1} = y_n + h K_2$ | Order $2$; LTE $O(h^3)$, GTE $O(h^2)$; 2 evals/step |
| General 2-stage RK2 | $y_{n+1} = y_n + h(A_1 K_1 + A_2 K_2)$, $A_1 + A_2 = 1$, $\alpha A_2 = \frac{1}{2}$ | Heun $\alpha = 1$; Midpoint $\alpha = \frac{1}{2}$; Ralston $\alpha = \frac{2}{3}$ |
| Taylor method (order $p$) | $y_{n+1} = y_n + h y'_n + \dfrac{h^2}{2!}y''_n + \dots + \dfrac{h^p}{p!}y^{(p)}_n$ | $y'' = f_t + f_y f$; order $p$ |
| Classical RK4 | $y_{n+1} = y_n + \dfrac{h}{6}(K_1 + 2K_2 + 2K_3 + K_4)$ | $K_2, K_3$ at $t_n + \frac{h}{2}$; $K_4$ at $t_n + h$; order $4$; 4 evals/step |
| AB2 / AM2 pair | $y_{n+1}^* = y_n + \dfrac{h}{2}(3f_n - f_{n-1})$; $y_{n+1} = y_n + \dfrac{h}{2}(f_{n+1}^* + f_n)$ | Order $2$ PECE; 2 evals/step |
| AB4 / AM4 pair | $y_{n+1}^* = y_n + \dfrac{h}{24}(55f_n - 59f_{n-1} + 37f_{n-2} - 9f_{n-3})$; $y_{n+1} = y_n + \dfrac{h}{24}(9f_{n+1}^* + 19f_n - 5f_{n-1} + f_{n-2})$ | Order $4$ PECE; needs 3 RK4 startup steps; 2 evals/step |
| Richardson error estimate | $y(t^*) - y_{h/2} \approx \dfrac{y_{h/2} - y_h}{2^p - 1}$ | $p$: global order of the method |
| Backward Euler (implicit) | $y_{n+1} = y_n + h\,f(t_{n+1}, y_{n+1})$ | Order $1$; A-stable ($|R(z)| < 1$ for all $\operatorname{Re}(z) < 0$) |
| Explicit stability bounds | Euler/RK2: $h < \dfrac{2}{|\lambda_{\max}|}$; RK4: $h < \dfrac{2.785}{|\lambda_{\max}|}$ | For real $\lambda_j < 0$; stiffness ratio $S = |\operatorname{Re}(\lambda_{\max})|/|\operatorname{Re}(\lambda_{\min})|$ |

## Appendix B. Board traps

1. **Confusing local truncation error with global truncation error.** Euler's method has LTE $O(h^2)$ and GTE $O(h)$, so it is a **first-order** method, not second-order. Similarly, RK4 has LTE $O(h^5)$ and GTE $O(h^4)$.
2. **Evaluating $f(t_n, y_n)$ at $t_{n+1}$ inside Forward Euler.** Forward Euler always uses the start point $(t_n, y_n)$; evaluating at $t_{n+1}$ mixes up Forward and Backward Euler.
3. **Forgetting the $1/2$ factor on $h$ inside RK4's $K_2$ and $K_3$.** Both $K_2$ and $K_3$ evaluate at $t_n + h/2$ and $y_n + \frac{h}{2}K_{1,2}$; only $K_4$ uses a full step $t_n + h$ and $y_n + h K_3$.
4. **Using $K_1$ instead of $K_2$ when computing RK4's $K_3$.** Each stage feeds the next: $K_1 \to K_2 \to K_3 \to K_4$.
5. **Forgetting to divide by $6$ in RK4 (or by $2$ in Heun).** The weights in $\frac{1}{6}(1 + 2 + 2 + 1) = 1$ and $\frac{1}{2}(1 + 1) = 1$ must sum to $1$.
6. **Dropping the chain-rule term $f_y f$ in Taylor series methods.** For $y' = f(t, y)$, $y''$ is $f_t + f_y f$, **not** just $f_t$, because $y$ itself depends on $t$.
7. **Updating $y_1$ before $y_2$ in a coupled system.** In vector Euler or RK4, compute the entire vector $\mathbf{K}_j$ using the **same** stage state before updating any component.
8. **Rounding intermediate RK4 stages to 2 decimal places.** Heavy rounding destroys RK4's $O(h^4)$ advantage and turns a 6-digit answer into a 2-digit answer; carry at least 5 to 6 decimal places during hand steps.
9. **Assuming smaller $h$ always improves computer accuracy.** Below a threshold (around $h \sim 10^{-5}$ to $10^{-7}$ in double precision), accumulated round-off error ($\propto 1/h$) overtakes truncation error ($\propto h^p$).
10. **Using $|\lambda_{\min}|$ instead of $|\lambda_{\max}|$ for stability limits.** The fastest-decaying eigenvalue (largest $|\lambda|$) always sets the explicit stability ceiling $h_{\text{crit}}$.
11. **Starting a 4-step Adams-Bashforth solver with Euler's method.** Low-order startup injects $O(h)$ error into $y_1, y_2, y_3$ that persists throughout the entire AB4-AM4 run; always start with a matching-order one-step method (RK4).
12. **Assuming a smooth ODE cannot blow up during numerical marching.** Nonlinear ODEs like $y' = y^2$, $y(0) = 1$ blow up at finite $t = 1$; a fixed-step explicit solver can step straight past a vertical asymptote and produce meaningless finite numbers unless step-size or physical sanity checks are applied.

## Appendix C. Source index

### Kohler and Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed.)

| Section / Book pages (PDF pages) | Topic in source | Where it landed in this pack |
|---|---|---|
| Sec. 2.10, pp. 89-99 (PDF pp. 106-116) | Euler's method geometric derivation, Ex. 1 ($y' = t^2 + y$), Ex. 2 (logistic), RK4 preview, Ex. 3 ($y' = 2ty + 1$, Table 2.1) | Sections 1.1-1.3, 4.3, Worked Example 1, Figures 1.1 and 4.1 |
| Sec. 4.9, pp. 288-298 (PDF pp. 305-315) | Finite-difference derivation of Euler's method, extension to linear systems $\mathbf{y}' = P(t)\mathbf{y} + \mathbf{g}(t)$, system RK4 | Sections 1.2, 6.2 |
| Sec. 7.1, pp. 471-473 (PDF pp. 488-490) | Uniform mesh discretization, step-size effect on $y' = y^2$ (Fig. 7.1) | Sections 1.1, 1.3, Figure 1.1 |
| Sec. 7.2, pp. 473-479 (PDF pp. 490-496) | Integral-equation derivation, Heun's method, Modified Euler's method, Ex. 1 & Table 7.1, Exercises 4 & 20 (Richardson error) | Sections 1.2, 2.1-2.3, 3.4, Worked Examples 2 and 3(b), Figure 2.1 |
| Sec. 7.3, pp. 479-493 (PDF pp. 496-510) | Analytic solutions (Theorem 7.1), chain-rule derivatives, Taylor series methods (Table 7.2), one-step increment function, LTE, order $p$, GTE, Big-$O$, Ex. 6 | Sections 3.1-3.3, Worked Example 3(a), Figure 3.1 |
| Sec. 7.4, pp. 493-506 (PDF pp. 510-523) | Order of Heun (Ex. 1), general 2-stage RK2 family, $R$-stage RK, RK3, classical RK4, system RK4, damped nonlinear pendulum Ex. 2 (Fig. 7.6), Exercise 23 | Sections 4.1-4.3, 6.1-6.2, Worked Example 6, Figures 4.1 and 6.1 |
| Ch. 7 Appendix 1, pp. 506-507 (PDF pp. 523-524) | Lipschitz condition and convergence of one-step methods (Theorem 7.3) | Section 6.3 |
| Ch. 7 Appendix 2, pp. 507-509 (PDF pp. 524-526) | Stability of one-step methods, stiff forced system $y'' + 251y' + 250y = 500\cos(5t)$ (Figs. 7.9-7.10), eigenvalue bound $h < -2/\lambda_1$ | Sections 6.3-6.4, Worked Example 7, Figure 6.2 |

### Figures generated for this pack (stored in `Images/`)

| Figure | Filename | Content |
|---|---|---|
| Figure 1.1 | `numode-01-euler-geometry-concavity.webp` | Euler polygonal path on $y' = t^2 + y$ and step-size comparison on $y' = y^2$ |
| Figure 2.1 | `numode-02-heun-midpoint-comparison.webp` | Single-step slope geometry and Table 7.1 accuracy comparison of Euler, Heun, and Modified Euler |
| Figure 3.1 | `numode-03-truncation-error-order.webp` | Local vs. global truncation error schematic and log-log order-of-accuracy plot ($p = 1, 2, 3, 4$) |
| Figure 4.1 | `numode-04-rk4-stages-and-accuracy.webp` | Four-stage RK4 slope sampling geometry and Euler vs. RK4 comparison on $y' = 2ty + 1$ |
| Figure 5.1 | `numode-05-abm-multistep-workflow.webp` | Adams-Bashforth-Moulton 4th-order PECE architecture with RK4 startup |
| Figure 6.1 | `numode-06-damped-pendulum-system.webp` | System RK4 solution ($\theta(t)$ and $\theta'(t)$) of the damped nonlinear pendulum |
| Figure 6.2 | `numode-07-stability-stiffness.webp` | Stiff ODE stability cliff ($h = 1/130$ vs. $1/120$) and complex absolute stability regions |

[^lte-def]: Some textbooks define local truncation error per unit step as $\tau_{n+1} = T_{n+1}/h$, so $\tau_{n+1} = O(h^p)$ instead of $T_{n+1} = O(h^{p+1})$. Regardless of which definition is used, every author agrees on the **order $p$** of the method and on the global error $O(h^p)$ *(Kohler & Johnson Sec. 7.3 footnote 4, p. 487)*.
