---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Differential Equations
semester: 2nd Year - 1st Semester
topic: "Differential equations"
subtopic:
  - "Laplace transforms & systems"
concepts:
  - unilateral Laplace transform integral definition
  - piecewise continuity and exponential order
  - existence and uniqueness (Lerch theorem)
  - linearity and elementary Laplace transform pairs
  - Gamma function connection for fractional powers
  - first shifting theorem (s-shifting)
  - unit step (Heaviside) function and rectangular window functions
  - second shifting theorem (t-shifting)
  - transforms of derivatives and integrals
  - derivatives and integrals of transforms (multiplication and division by t)
  - initial value theorem and final value theorem
  - inverse Laplace transform and partial fraction decomposition
  - Heaviside cover-up method and completing the square
  - s-plane pole locations and time-domain modes
  - linear constant-coefficient IVPs with piecewise forcing
  - coupled linear ODE systems via Laplace transforms
  - Volterra integro-differential equations
  - Laplace transforms of periodic functions
  - system transfer function and black-box parameter identification
  - convolution integral and convolution theorem
  - Dirac delta function (unit impulse) and sifting property
  - impulse response and zero-state response
sources:
  - "Kohler & Johnson, Elementary Differential Equations with Boundary Value Problems (2nd ed.), Ch. 5, Sec. 5.1-5.7 (book pp. 317-384, PDF pp. 334-401)"
  - "Capote & Mandawe, Complete Engineering Mathematics & Sciences: Formulas & Principles, Ch. 10 Advanced Engineering Mathematics, Laplace Transform (book pp. 288-296, PDF pp. 156-160)"
  - "Day 16 Advance Engineering Mathematics Take Home Problems (item 40, p. 2)"
status: unread
board-subject: MESL
tags:
  - differential-equations
  - laplace-transforms
  - inverse-laplace
  - heaviside-step
  - shifting-theorems
  - partial-fractions
  - transfer-function
  - convolution
  - dirac-delta
  - reading-pack
needs:
  - "[[Techniques of Integration]]"
  - "[[Higher-Order Linear ODEs]]"
---

# Laplace Transforms

> [!abstract] Overview
> - **Section 1 (Integral definition and elementary pairs):** why integral transforms convert linear ODEs into algebra, piecewise continuity, exponential order, existence conditions, linearity, elementary transform pairs, and the Gamma function link for non-integer powers (Worked Example 1).
> - **Section 2 (Shifting theorems and operational properties):** the first shifting theorem ($s$-shifting), the unit step (Heaviside) function $u(t-a)$, the second shifting theorem ($t$-shifting), transforms of derivatives and integrals, multiplication by $t^n$, division by $t$, and the Initial and Final Value Theorems (Worked Example 2).
> - **Section 3 (Inverse Laplace transforms and partial fractions):** uniqueness up to null sets, the four partial-fraction denominator cases, Heaviside cover-up evaluation, completing the square for shifted quadratics, and reading time-domain stability from $s$-plane poles (Worked Examples 3 and 4).
> - **Section 4 (Solving linear IVPs and coupled systems):** solving second-order constant-coefficient IVPs with automatic initial-condition insertion, handling switch-on forcing, solving coupled linear ODE systems algebraically, and solving Volterra integro-differential equations directly (Worked Examples 5 and 6).
> - **Section 5 (Periodic functions and system transfer functions):** the periodic-function transform formula from a geometric series, square-wave transforms, and the system transfer function $\Phi(s) = Y(s)/F(s)$ for black-box parameter identification (Worked Example 7).
> - **Section 6 (Convolution and the Dirac delta function):** the convolution integral $(f * g)(t)$, the Convolution Theorem, Volterra integral equations, the Dirac delta function $\delta(t-t_0)$ as a pulse limit, and the impulse response $h(t) = \mathcal{L}^{-1}\{\Phi(s)\}$ (Worked Examples 8 and 9).
> - **Practice and reference tools:** 7 folded self-checks (Section 7), the Board-Exam Solving Guide (Under 3 Minutes), Appendix A (Formula sheet), Appendix B (Board traps), and Appendix C (Source index). Integration by parts, partial fractions, improper integrals, and the Gamma function are supplied by [[Techniques of Integration]]; characteristic polynomials and nonhomogeneous time-domain methods live in [[Higher-Order Linear ODEs]]; physical vibration and RLC models live in [[Applications of Higher-Order ODEs]]; feedback control design builds on this pack in [[Control systems]].

**Sources.** Werner E. Kohler and Lee W. Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed., Addison-Wesley), Chapter 5, Sections 5.1 to 5.7 (book pp. 317-384), cited by section and book page as *(Kohler & Johnson Sec. 5.2, p. 331)*; Roger S. Capote and Joel A. Mandawe, *Complete Engineering Mathematics & Sciences: Formulas & Principles*, Chapter 10, Laplace Transform (book pp. 288-296), cited as *(Capote & Mandawe p. 291)*; and Day 16 *Advance Engineering Mathematics Take Home Problems* (item 40, p. 2), cited as *(Day 16 Adv. Math THP, item 40)*. Standard engineering-mathematics theory supplies the Initial and Final Value Theorems and the fractional-power Gamma formula where the primary textbook omits them.

**How to read this pack.** Sections 1 through 3 build the transform dictionary, operational rules, and partial-fraction inversion machinery. Sections 4 through 6 apply that machinery to initial value problems, coupled systems, periodic inputs, transfer functions, convolution, and impulsive loads. Work through the nine examples in order because later sections reuse completing the square, Heaviside cover-up, and both shifting theorems. Use the Board-Exam Solving Guide right before Appendix A when drilling timed problems.

**Assumed background.** Integration by parts, partial fraction decomposition, Type 1 improper integrals, Leibniz differentiation under the integral sign, and the Gamma function $\Gamma(p)$ from [[Techniques of Integration]]; constant-coefficient linear ODEs, characteristic roots, and superposition from [[Higher-Order Linear ODEs]]; spring-mass-dashpot and series RLC equations from [[Applications of Higher-Order ODEs]]; and algebraic root-finding from [[Algebra and Equations]].

---

## 1. Integral definition and elementary transform pairs

### 1.1 Why move to the $s$-domain

The methods in [[Higher-Order Linear ODEs]] solve constant-coefficient equations such as $my'' + \gamma y' + ky = g(t)$ cleanly when $g(t)$ is a smooth exponential, polynomial, or sinusoid. Real mechanical and electrical systems rarely behave that politely. A valve snaps open at $t = 2\text{ s}$, a square-wave voltage switches on and off every period $T$, or a hammer delivers a sharp blow at $t = t_0$. Undetermined coefficients cannot represent a jump discontinuity directly, and solving interval by interval forces repeated matching of $y$ and $y'$ at every switching instant *(Kohler & Johnson Sec. 5.1, pp. 317-318)*.

The **Laplace transform** sidesteps those interval-by-interval calculations by changing the mathematical arena. Just as logarithms turn multiplication into addition, the Laplace transform maps a function of time $f(t)$ on $0 \le t < \infty$ to a function $F(s)$ of a transform variable $s$. Under this map, differentiation with respect to $t$ turns into multiplication by $s$, and initial conditions $y(0), y'(0), \dots$ enter the algebra automatically. Solving an initial value problem then reduces to three stages: transform the ODE into an algebraic equation for $Y(s)$, solve algebraically for $Y(s)$, and invert $Y(s)$ back to $y(t)$ *(Kohler & Johnson Sec. 5.1, pp. 318-320)*.

![[lt-01-transform-workflow.webp|560]]
*Figure 1. (a) Two-domain workflow converting a time-domain initial value problem into an algebraic equation in $s$. (b) Exponential order comparison showing $g(t) = te^t$ bounded by $2e^{1.5t}$, while $k(t) = e^{t^2}$ outgrows every exponential bound. Based on Kohler & Johnson Sec. 5.1, pp. 318-324.*

> [!info] Unilateral Laplace transform
> Let $f(t)$ be defined on the interval $0 \le t < \infty$. The **Laplace transform** of $f(t)$, written $\mathcal{L}\{f(t)\}$ or $F(s)$, is the improper integral
> $$\mathcal{L}\{f(t)\} = F(s) = \int_0^{\infty} e^{-st} f(t)\,dt = \lim_{T \to \infty} \int_0^{T} e^{-st} f(t)\,dt$$
> for all values of $s$ (real, or complex in advanced analysis) for which the limit exists.
>
> Convention: lowercase letters such as $f(t)$, $g(t)$, and $y(t)$ denote time-domain functions; matching capital letters $F(s)$, $G(s)$, and $Y(s)$ denote their Laplace transforms.
>
> *(Kohler & Johnson Sec. 5.1, p. 320; Capote & Mandawe p. 288)*

> [!tip] Quick fact
> The integral runs from $0$ to $\infty$, so the unilateral Laplace transform sees only $t \ge 0$ and ignores how $f(t)$ behaves for $t < 0$. That matches physical initial value problems that start at $t = 0$.

### 1.2 Piecewise continuity and exponential order

Because $F(s)$ is defined by a Type 1 improper integral ([[Techniques of Integration]], Section 5.1), not every function has a Laplace transform. Two failure modes exist: a function can blow up too fast at a finite point (such as $1/t$ near $t = 0$), or it can grow faster than any decaying exponential $e^{-st}$ can suppress as $t \to \infty$ (such as $e^{t^2}$). Two mild conditions rule out both failures *(Kohler & Johnson Sec. 5.1, pp. 321-323)*.

> [!info] Piecewise continuity and exponential order
> - A function $f(t)$ is **piecewise continuous** on $[0, \infty)$ if, on every finite subinterval $[0, b]$, it has at most finitely many discontinuities and both one-sided limits $\lim_{t \to c^-} f(t)$ and $\lim_{t \to c^+} f(t)$ exist and are finite at each discontinuity (jump discontinuities only, no vertical asymptotes).
> - A function $f(t)$ is of **exponential order** (exponentially bounded) on $[0, \infty)$ if there exist real constants $M > 0$, $a$, and $T \ge 0$ such that
> $$|f(t)| \le M e^{at} \quad \text{for all } t \ge T$$
>
> *(Kohler & Johnson Sec. 5.1, pp. 321-323)*

> [!info] Existence Theorem (Theorem 5.2)
> If $f(t)$ is piecewise continuous on $[0, \infty)$ and of exponential order with $|f(t)| \le M e^{at}$ for $t \ge T$, then its Laplace transform $F(s) = \mathcal{L}\{f(t)\}$ exists for all $s > a$. Furthermore, $\lim_{s \to \infty} F(s) = 0$.
>
> *(Kohler & Johnson Sec. 5.1, p. 323)*

The condition $|f(t)| \le M e^{at}$ explains why $\int_0^\infty e^{-st} f(t)\,dt$ converges for $s > a$: the integrand is bounded in magnitude by $M e^{-(s-a)t}$, whose integral from $T$ to $\infty$ is $\frac{M}{s-a}e^{-(s-a)T} < \infty$ whenever $s - a > 0$. By comparison ([[Techniques of Integration]], Section 5.1), the Laplace integral converges absolutely for every $s > a$.

The existence theorem gives **sufficient**, not necessary, conditions. A function can fail piecewise continuity at $t = 0$ and still possess a Laplace transform. For instance, $f(t) = t^{-1/2}$ has an infinite discontinuity at $t = 0$, yet $\int_0^\infty t^{-1/2} e^{-st}\,dt = \sqrt{\pi/s}$ converges for $s > 0$. By contrast, $f(t) = e^{t^2}$ is continuous everywhere but fails exponential order because $e^{t^2 - at} = e^{t(t-a)} \to \infty$ for every real $a$, so $\mathcal{L}\{e^{t^2}\}$ does not exist *(Kohler & Johnson Sec. 5.1, pp. 321, 324)*.

The theorem also yields a fast **necessary condition** on any valid Laplace transform of a piecewise continuous, exponentially bounded function: $\lim_{s \to \infty} F(s) = 0$. A rational function $N(s)/D(s)$ therefore represents an ordinary function only when $\deg(N) < \deg(D)$ (strictly proper). Constants such as $F(s) = 1$ correspond instead to generalized functions (the Dirac delta in Section 6.2).

### 1.3 Linearity and elementary transform pairs

Because integration is linear, the Laplace transform is a **linear operator**: for any constants $c_1, c_2$ and transformable functions $f_1(t), f_2(t)$,
$$\mathcal{L}\{c_1 f_1(t) + c_2 f_2(t)\} = c_1 \mathcal{L}\{f_1(t)\} + c_2 \mathcal{L}\{f_2(t)\}$$
for all $s$ where both transforms exist *(Kohler & Johnson Sec. 5.1, p. 324; Capote & Mandawe p. 291)*.

Every elementary transform in Table 1 follows directly from the integral definition using basic antiderivatives or integration by parts from [[Techniques of Integration]]:

- **Constant $1$:** $\int_0^\infty e^{-st}\,dt = \left[-\dfrac{e^{-st}}{s}\right]_0^\infty = \dfrac{1}{s}$ for $s > 0$.
- **Exponential $e^{at}$:** $\int_0^\infty e^{-(s-a)t}\,dt = \dfrac{1}{s - a}$ for $s > a$.
- **Power $t^n$ ($n = 0, 1, 2, \dots$) and fractional power $t^p$ ($p > -1$):** Substituting $u = st$ ($t = u/s$, $dt = du/s$) gives
$$\mathcal{L}\{t^p\} = \int_0^\infty \left(\frac{u}{s}\right)^p e^{-u}\,\frac{du}{s} = \frac{1}{s^{p+1}} \int_0^\infty u^p e^{-u}\,du = \frac{\Gamma(p+1)}{s^{p+1}}, \quad s > 0$$
where $\Gamma(p+1)$ is the Gamma function from [[Techniques of Integration]], Section 5.3. When $p = n$ is a nonnegative integer, $\Gamma(n+1) = n!$, so $\mathcal{L}\{t^n\} = \dfrac{n!}{s^{n+1}}$. When $p$ is a half-integer, $\Gamma(1/2) = \sqrt{\pi}$ and $\Gamma(z+1) = z\,\Gamma(z)$ give exact closed forms.
- **Sinusoids $\sin \omega t$ and $\cos \omega t$:** Applying cyclic integration by parts twice ([[Techniques of Integration]], Section 1.3) or taking the imaginary and real parts of $\mathcal{L}\{e^{j\omega t}\} = \dfrac{1}{s - j\omega} = \dfrac{s + j\omega}{s^2 + \omega^2}$ yields
$$\mathcal{L}\{\cos \omega t\} = \frac{s}{s^2 + \omega^2}, \qquad \mathcal{L}\{\sin \omega t\} = \frac{\omega}{s^2 + \omega^2}, \qquad s > 0$$
- **Hyperbolic functions $\cosh a t$ and $\sinh a t$:** Using $\cosh a t = \frac{1}{2}(e^{at} + e^{-at})$ and $\sinh a t = \frac{1}{2}(e^{at} - e^{-at})$ with linearity gives
$$\mathcal{L}\{\cosh a t\} = \frac{s}{s^2 - a^2}, \qquad \mathcal{L}\{\sinh a t\} = \frac{a}{s^2 - a^2}, \qquad s > |a|$$

| Time-domain function $f(t)$ ($t \ge 0$) | Laplace transform $F(s) = \mathcal{L}\{f(t)\}$ | Convergence domain |
|---|---|---|
| $1$ (or $u(t)$) | $\dfrac{1}{s}$ | $s > 0$ |
| $t^n$ ($n = 0, 1, 2, \dots$) | $\dfrac{n!}{s^{n+1}}$ | $s > 0$ |
| $t^p$ ($p > -1$) | $\dfrac{\Gamma(p+1)}{s^{p+1}}$ | $s > 0$ |
| $e^{at}$ | $\dfrac{1}{s - a}$ | $s > a$ |
| $\sin \omega t$ | $\dfrac{\omega}{s^2 + \omega^2}$ | $s > 0$ |
| $\cos \omega t$ | $\dfrac{s}{s^2 + \omega^2}$ | $s > 0$ |
| $\sinh a t$ | $\dfrac{a}{s^2 - a^2}$ | $s > |a|$ |
| $\cosh a t$ | $\dfrac{s}{s^2 - a^2}$ | $s > |a|$ |

*(Kohler & Johnson Sec. 5.2, pp. 329-331, 339; Capote & Mandawe pp. 288-291)*

> [!tip] Quick fact
> Remember the sign pairing in the denominator: circular functions ($\sin \omega t, \cos \omega t$) carry a **plus** sign ($s^2 + \omega^2$), while hyperbolic functions ($\sinh a t, \cosh a t$) carry a **minus** sign ($s^2 - a^2$). In both pairs, cosine puts $s$ in the numerator and sine puts the frequency constant in the numerator.

> [!example] Worked Example 1. Forward transforms by definition, linearity, identities, and Gamma function
> Find the Laplace transform of each function for $t \ge 0$:
> (a) $f(t) = e^{-6t}$ *(Day 16 Adv. Math THP, item 40)*
> (b) $p(t) = 2t^3 + 5t - 3$ and $q(t) = 4\cos^2 3t$ *(Kohler & Johnson Sec. 5.2, Example 1, p. 331)*
> (c) $r(t) = t^{1/2}$ and $w(t) = t^{-1/2}$ *(standard Gamma extension)*
>
> **Basis.** Unilateral Laplace transform table, linearity, half-angle trigonometric identity, and $\Gamma(1/2) = \sqrt{\pi}$.
>
> **Part (a): Exponential $f(t) = e^{-6t}$.**
> Match $e^{at}$ with $a = -6$:
> $$\mathcal{L}\{e^{-6t}\} = \frac{1}{s - (-6)} = \frac{1}{s + 6}, \quad s > -6$$
>
> **Part (b): Polynomial $p(t) = 2t^3 + 5t - 3$ and squared cosine $q(t) = 4\cos^2 3t$.**
> Apply linearity and $\mathcal{L}\{t^n\} = n!/s^{n+1}$ term by term:
> $$\mathcal{L}\{2t^3 + 5t - 3\} = 2\frac{3!}{s^4} + 5\frac{1!}{s^2} - 3\frac{1}{s} = \frac{12}{s^4} + \frac{5}{s^2} - \frac{3}{s} = \frac{12 + 5s^2 - 3s^3}{s^4}, \quad s > 0$$
> For $q(t) = 4\cos^2 3t$, products do not transform factor by factor ($\mathcal{L}\{f g\} \ne F G$). Rewrite $\cos^2 \theta = \frac{1 + \cos 2\theta}{2}$ first:
> $$4\cos^2 3t = 4\left(\frac{1 + \cos 6t}{2}\right) = 2 + 2\cos 6t$$
> Now apply linearity:
> $$\mathcal{L}\{4\cos^2 3t\} = 2\mathcal{L}\{1\} + 2\mathcal{L}\{\cos 6t\} = \frac{2}{s} + \frac{2s}{s^2 + 36} = \frac{4s^2 + 72}{s(s^2 + 36)}, \quad s > 0$$
>
> **Part (c): Fractional powers $t^{1/2}$ and $t^{-1/2}$.**
> Using $\mathcal{L}\{t^p\} = \Gamma(p+1)/s^{p+1}$ with $\Gamma(3/2) = \frac{1}{2}\Gamma(1/2) = \frac{\sqrt{\pi}}{2}$:
> $$\mathcal{L}\{t^{1/2}\} = \frac{\Gamma(3/2)}{s^{3/2}} = \frac{\sqrt{\pi}}{2s^{3/2}}, \quad s > 0$$
> For $p = -1/2$:
> $$\mathcal{L}\{t^{-1/2}\} = \frac{\Gamma(1/2)}{s^{1/2}} = \sqrt{\frac{\pi}{s}}, \quad s > 0$$
>
> > [!success] Answer
> > (a) $\dfrac{1}{s + 6}$ ($s > -6$)
> > (b) $\dfrac{12 + 5s^2 - 3s^3}{s^4}$ and $\dfrac{4s^2 + 72}{s(s^2 + 36)}$ ($s > 0$)
> > (c) $\dfrac{\sqrt{\pi}}{2s^{3/2}}$ and $\sqrt{\dfrac{\pi}{s}}$ ($s > 0$)

---

## 2. Shifting theorems and operational properties

### 2.1 First shifting theorem ($s$-shifting)

Multiplying a time-domain function $f(t)$ by an exponential $e^{at}$ combines directly with the transform kernel $e^{-st}$:
$$\mathcal{L}\{e^{at} f(t)\} = \int_0^\infty e^{-st} e^{at} f(t)\,dt = \int_0^\infty e^{-(s-a)t} f(t)\,dt = F(s - a)$$
Nothing more than a shift of the transform variable $s \to s - a$ occurs *(Kohler & Johnson Sec. 5.2, Theorem 5.4a, p. 332; Capote & Mandawe p. 291)*[^first-shift-delay].

> [!info] First shifting theorem ($s$-shifting)
> If $\mathcal{L}\{f(t)\} = F(s)$ for $s > c$, then for any real constant $a$:
> $$\mathcal{L}\{e^{at} f(t)\} = F(s - a), \quad s > c + a$$
> In inverse form:
> $$\mathcal{L}^{-1}\{F(s - a)\} = e^{at} f(t)$$
>
> *(Kohler & Johnson Sec. 5.2, p. 332)*

This single rule generates the damped-oscillation and exponentially weighted polynomial pairs that dominate second-order mechanical and electrical problems:
$$\mathcal{L}\{e^{at} t^n\} = \frac{n!}{(s - a)^{n+1}}, \qquad \mathcal{L}\{e^{at}\sin \omega t\} = \frac{\omega}{(s - a)^2 + \omega^2}, \qquad \mathcal{L}\{e^{at}\cos \omega t\} = \frac{s - a}{(s - a)^2 + \omega^2}$$

### 2.2 Unit step (Heaviside) function and the second shifting theorem ($t$-shifting)

To represent inputs that turn on at $t = a$ or switch between formulas on different intervals, we introduce the **unit step (Heaviside) function** $u(t - a)$[^heaviside-notation].

> [!info] Unit step (Heaviside) function $u(t - a)$
> For any constant $a \ge 0$, the **unit step function** shifted to $t = a$ is
> $$u(t - a) = \begin{cases} 0, & 0 \le t < a \\ 1, & t \ge a \end{cases}$$
> Its Laplace transform is
> $$\mathcal{L}\{u(t - a)\} = \int_a^\infty e^{-st}\,dt = \frac{e^{-as}}{s}, \quad s > 0$$
>
> *(Kohler & Johnson Sec. 5.2, pp. 329-330)*

A **rectangular window (pulse)** that equals $1$ on $[a, b)$ and $0$ everywhere else is built by subtracting two steps: $u(t - a) - u(t - b)$. Multiplying any piecewise expression by the matching window turns it on at $a$ and off at $b$. Thus a piecewise function
$$g(t) = \begin{cases} g_1(t), & 0 \le t < a \\ g_2(t), & a \le t < b \\ g_3(t), & t \ge b \end{cases}$$
can be written on one line:
$$g(t) = g_1(t) + [g_2(t) - g_1(t)]\,u(t - a) + [g_3(t) - g_2(t)]\,u(t - b)$$

![[lt-02-step-and-window-functions.webp|560]]
*Figure 2. Building piecewise forcing functions with unit steps: (a) delayed unit step $u(t-2)$, (b) rectangular window $u(t-2) - u(t-5)$, and (c) delayed ramp $(t-2)u(t-2)$ compared with windowed parabola $0.2t^2[u(t-2)-u(t-5)]$.*

Now suppose a signal $f(t)$ is delayed by $a > 0$ seconds so that it stays zero until $t = a$ and then traces $f(t - a)$ for $t \ge a$. Substituting $\tau = t - a$ into the Laplace integral produces the **Second Shifting Theorem** *(Kohler & Johnson Sec. 5.2, Theorem 5.4b, pp. 332-333)*:

> [!info] Second shifting theorem ($t$-shifting / delay theorem)
> If $\mathcal{L}\{f(t)\} = F(s)$ and $a > 0$, then:
> $$\mathcal{L}\{f(t - a)\,u(t - a)\} = e^{-as} F(s)$$
> When the factor multiplying $u(t - a)$ is written in terms of $t$ rather than $(t - a)$, use the **alternative forward form**:
> $$\mathcal{L}\{g(t)\,u(t - a)\} = e^{-as} \mathcal{L}\{g(t + a)\}$$
> In inverse form:
> $$\mathcal{L}^{-1}\{e^{-as} F(s)\} = f(t - a)\,u(t - a)$$
>
> *(Kohler & Johnson Sec. 5.2, pp. 332-333)*

> [!warning] The two shifting theorems are duals, not interchangeable
> - Exponential in $t$ ($e^{at} f(t)$) produces a shift in $s$ ($F(s - a)$).
> - Shift in $t$ ($f(t - a) u(t - a)$) produces an exponential in $s$ ($e^{-as} F(s)$).
>
> When taking the forward transform of $g(t)\,u(t - a)$, never write $e^{-as}\mathcal{L}\{g(t)\}$ unless $g$ is a constant. You must replace $t$ by $t + a$ inside $g$ first (or rewrite $g(t)$ in powers of $t - a$).

### 2.3 Transforms of derivatives and integrals

The mechanism that turns differential equations into algebra is integration by parts applied to $\mathcal{L}\{y'(t)\}$:
$$\mathcal{L}\{y'(t)\} = \int_0^\infty e^{-st} y'(t)\,dt = \Big[e^{-st} y(t)\Big]_0^\infty + s \int_0^\infty e^{-st} y(t)\,dt = sY(s) - y(0)$$
provided $y(t)$ is continuous on $[0, \infty)$ and of exponential order, and $y'(t)$ is piecewise continuous *(Kohler & Johnson Sec. 5.2, Theorem 5.5, pp. 334-335; Capote & Mandawe p. 292)*. Applying the same identity repeatedly yields the higher-order derivative rules and the integral rule.

> [!info] Transforms of derivatives and integrals
> Let $Y(s) = \mathcal{L}\{y(t)\}$. If $y, y', \dots, y^{(n-1)}$ are continuous and of exponential order on $[0, \infty)$ and $y^{(n)}$ is piecewise continuous, then:
> $$\mathcal{L}\{y'(t)\} = sY(s) - y(0)$$
> $$\mathcal{L}\{y''(t)\} = s^2 Y(s) - s y(0) - y'(0)$$
> $$\mathcal{L}\{y^{(n)}(t)\} = s^n Y(s) - s^{n-1} y(0) - s^{n-2} y'(0) - \dots - y^{(n-1)}(0)$$
> For integration from $0$ to $t$:
> $$\mathcal{L}\left\{\int_0^t f(\tau)\,d\tau\right\} = \frac{F(s)}{s}$$
>
> *(Kohler & Johnson Sec. 5.2, Theorem 5.5, pp. 334-335; Capote & Mandawe p. 292)*

> [!tip] Quick fact
> In $\mathcal{L}\{y^{(n)}\}$, the power of $s$ starts at $n$ on $Y(s)$ and steps down by $1$ on each term while the derivative order of the initial condition steps up by $1$, with **minus** signs on every initial-condition term.

### 2.4 Derivatives and integrals of transforms; Initial and Final Value Theorems

Differentiating or integrating $F(s) = \int_0^\infty e^{-st} f(t)\,dt$ with respect to the parameter $s$ (Leibniz integral rule from [[Techniques of Integration]], Section 5.2) produces two dual operational rules *(Capote & Mandawe pp. 293-295)*:

> [!info] Multiplication by $t^n$ and division by $t$
> If $\mathcal{L}\{f(t)\} = F(s)$, then:
> - **Frequency differentiation (multiplication by $t^n$):**
> $$\mathcal{L}\{t^n f(t)\} = (-1)^n \frac{d^n}{ds^n} F(s), \quad n = 1, 2, 3, \dots$$
> - **Frequency integration (division by $t$):** provided $\lim_{t \to 0^+} \dfrac{f(t)}{t}$ exists and is finite,
> $$\mathcal{L}\left\{\frac{f(t)}{t}\right\} = \int_s^\infty F(\sigma)\,d\sigma$$
>
> *(Capote & Mandawe pp. 293-295)*

Two boundary-limit theorems allow engineers to read the starting value $f(0^+)$ and the steady-state value $\lim_{t \to \infty} f(t)$ directly from $F(s)$ without computing the inverse transform. Both theorems are used heavily in [[Control systems]].

> [!info] Initial Value Theorem (IVT) and Final Value Theorem (FVT)
> - **Initial Value Theorem:** If $f(t)$ and $f'(t)$ are Laplace transformable and $F(s)$ is strictly proper (no impulse at $t = 0$), then
> $$f(0^+) = \lim_{t \to 0^+} f(t) = \lim_{s \to \infty} s F(s)$$
> - **Final Value Theorem:** If $f(t)$ and $f'(t)$ are Laplace transformable and **every pole of $s F(s)$ lies strictly in the open left half-plane** ($\operatorname{Re}(s) < 0$), then
> $$\lim_{t \to \infty} f(t) = \lim_{s \to 0} s F(s)$$

> [!warning] Do not apply the Final Value Theorem blindly
> The Final Value Theorem fails whenever $s F(s)$ has a pole on the imaginary axis ($\operatorname{Re}(s) = 0$) or in the right half-plane ($\operatorname{Re}(s) > 0$). For $f(t) = \cos t$, $F(s) = s/(s^2 + 1)$, so $\lim_{s \to 0} s F(s) = 0$, yet $\cos t$ oscillates forever and has no limit as $t \to \infty$. Always check the poles of $s F(s)$ before trusting $\lim_{s \to 0} s F(s)$.

> [!example] Worked Example 2. Shifting theorems, multiplication by $t^n$, and division by $t$
> Compute each Laplace transform:
> (a) $\mathcal{L}\{e^{2t} t^4\}$ and $\mathcal{L}\{e^{at} \cos \omega t\}$ *(Kohler & Johnson Sec. 5.2, Example 2, p. 333)*
> (b) $\mathcal{L}\{g(t)\}$ where $g(t) = t^2$ for $2 \le t < 5$ and $g(t) = 0$ otherwise
> (c) $\mathcal{L}\{t^2 \sin 2t\}$ and $\mathcal{L}\left\{\dfrac{\sin a t}{t}\right\}$ *(Capote & Mandawe pp. 294-295)*
>
> **Basis.** First and second shifting theorems, frequency differentiation, and frequency integration.
>
> **Part (a): First shifting theorem.**
> Since $\mathcal{L}\{t^4\} = 4!/s^5 = 24/s^5$, replacing $s$ with $s - 2$ gives:
> $$\mathcal{L}\{e^{2t} t^4\} = \frac{24}{(s - 2)^5}, \quad s > 2$$
> Since $\mathcal{L}\{\cos \omega t\} = s/(s^2 + \omega^2)$, replacing $s$ with $s - a$ gives:
> $$\mathcal{L}\{e^{at} \cos \omega t\} = \frac{s - a}{(s - a)^2 + \omega^2}, \quad s > a$$
>
> **Part (b): Piecewise window via alternative second shifting theorem.**
> Write $g(t)$ with a rectangular window:
> $$g(t) = t^2 [u(t - 2) - u(t - 5)] = t^2 u(t - 2) - t^2 u(t - 5)$$
> Apply $\mathcal{L}\{h(t)\,u(t - c)\} = e^{-cs}\mathcal{L}\{h(t + c)\}$ to each term:
> $$\mathcal{L}\{t^2 u(t - 2)\} = e^{-2s}\mathcal{L}\{(t + 2)^2\} = e^{-2s}\mathcal{L}\{t^2 + 4t + 4\} = e^{-2s}\left(\frac{2}{s^3} + \frac{4}{s^2} + \frac{4}{s}\right)$$
> $$\mathcal{L}\{t^2 u(t - 5)\} = e^{-5s}\mathcal{L}\{(t + 5)^2\} = e^{-5s}\mathcal{L}\{t^2 + 10t + 25\} = e^{-5s}\left(\frac{2}{s^3} + \frac{10}{s^2} + \frac{25}{s}\right)$$
> Subtract the second from the first:
> $$\mathcal{L}\{g(t)\} = e^{-2s}\left(\frac{2}{s^3} + \frac{4}{s^2} + \frac{4}{s}\right) - e^{-5s}\left(\frac{2}{s^3} + \frac{10}{s^2} + \frac{25}{s}\right), \quad s > 0$$
>
> **Part (c): Frequency differentiation and frequency integration.**
> For $\mathcal{L}\{t^2 \sin 2t\}$, start with $F(s) = \mathcal{L}\{\sin 2t\} = \dfrac{2}{s^2 + 4}$ and differentiate twice with $(-1)^2 = +1$:
> $$F'(s) = \frac{d}{ds}\left[2(s^2 + 4)^{-1}\right] = \frac{-4s}{(s^2 + 4)^2}$$
> $$F''(s) = \frac{-4(s^2 + 4)^2 - (-4s)\cdot 2(s^2 + 4)(2s)}{(s^2 + 4)^4} = \frac{-4(s^2 + 4) + 16s^2}{(s^2 + 4)^3} = \frac{12s^2 - 16}{(s^2 + 4)^3}$$
> For $\mathcal{L}\left\{\dfrac{\sin a t}{t}\right\}$ ($a > 0$), verify $\lim_{t \to 0^+} \dfrac{\sin a t}{t} = a$ (finite), then integrate $F(\sigma) = \dfrac{a}{\sigma^2 + a^2}$ from $s$ to $\infty$:
> $$\mathcal{L}\left\{\frac{\sin a t}{t}\right\} = \int_s^\infty \frac{a}{\sigma^2 + a^2}\,d\sigma = \left[\arctan\left(\frac{\sigma}{a}\right)\right]_s^\infty = \frac{\pi}{2} - \arctan\left(\frac{s}{a}\right) = \operatorname{arccot}\left(\frac{s}{a}\right) = \arctan\left(\frac{a}{s}\right), \quad s > 0$$
>
> > [!success] Answer
> > (a) $\dfrac{24}{(s - 2)^5}$ ($s > 2$) and $\dfrac{s - a}{(s - a)^2 + \omega^2}$ ($s > a$)
> > (b) $e^{-2s}\left(\dfrac{2}{s^3} + \dfrac{4}{s^2} + \dfrac{4}{s}\right) - e^{-5s}\left(\dfrac{2}{s^3} + \dfrac{10}{s^2} + \dfrac{25}{s}\right)$ ($s > 0$)
> > (c) $\dfrac{12s^2 - 16}{(s^2 + 4)^3}$ and $\arctan\left(\dfrac{a}{s}\right) = \operatorname{arccot}\left(\dfrac{s}{a}\right)$ ($s > 0$)

---

## 3. Inverse Laplace transforms and partial fraction decomposition

### 3.1 Uniqueness and partial fraction decomposition

Two functions that agree everywhere except at isolated points have the exact same Laplace integral, because changing a function at discrete points does not alter the area under its curve. **Lerch's Theorem** resolves this ambiguity: if two continuous functions on $[0, \infty)$ share the same Laplace transform, they are identical everywhere on $[0, \infty)$. In practice, we always select the unique continuous (or physically piecewise-continuous) function $f(t)$ matching $F(s)$ in the transform table *(Kohler & Johnson Sec. 5.1, pp. 325-326)*.

Like the forward transform, the inverse operator $\mathcal{L}^{-1}$ is linear:
$$\mathcal{L}^{-1}\{c_1 F_1(s) + c_2 F_2(s)\} = c_1 \mathcal{L}^{-1}\{F_1(s)\} + c_2 \mathcal{L}^{-1}\{F_2(s)\}$$

When solving linear constant-coefficient ODEs, $Y(s)$ almost always emerges as a strictly proper rational function $N(s)/D(s)$ (possibly multiplied by delay exponentials $e^{-as}$). Inverting $N(s)/D(s)$ uses the exact four-case **partial fraction decomposition** developed in [[Techniques of Integration]], Section 4, paired with the transform table *(Kohler & Johnson Sec. 5.3, Table 5.2, p. 345)*:

| Denominator factor in $D(s)$ | Partial fraction template | Time-domain mode produced |
|---|---|---|
| Simple real root $(s - a)$ | $\dfrac{A}{s - a}$ | $A e^{at}$ |
| Repeated real root $(s - a)^m$ | $\dfrac{A_1}{s - a} + \dfrac{A_2}{(s - a)^2} + \dots + \dfrac{A_m}{(s - a)^m}$ | $\left(A_1 + A_2 t + \dots + \dfrac{A_m}{(m-1)!} t^{m-1}\right) e^{at}$ |
| Distinct irreducible quadratic $(s - \alpha)^2 + \omega^2$ | $\dfrac{B(s - \alpha) + C \omega}{(s - \alpha)^2 + \omega^2}$ | $e^{\alpha t}(B \cos \omega t + C \sin \omega t)$ |
| Repeated irreducible quadratic $[(s - \alpha)^2 + \omega^2]^m$ | $\displaystyle\sum_{k=1}^{m} \frac{B_k s + C_k}{[(s - \alpha)^2 + \omega^2]^k}$ | Terms $t^{k-1} e^{\alpha t}\cos \omega t$ and $t^{k-1} e^{\alpha t}\sin \omega t$ (via convolution or $s$-differentiation) |

*(Kohler & Johnson Sec. 5.3, p. 345)*

### 3.2 Heaviside cover-up and completing the square

For every **simple real root** $(s - a)$, the **Heaviside cover-up rule** ([[Techniques of Integration]], Section 4.1) gives the residue in one line:
$$A = \lim_{s \to a} (s - a) F(s)$$
For a **repeated real root** $(s - a)^m$, cover-up immediately gives the highest-power coefficient $A_m = \lim_{s \to a} (s - a)^m F(s)$, while lower-power coefficients follow from differentiating $(s - a)^m F(s)$ or substituting convenient test values of $s$ after clearing denominators.

For an **irreducible quadratic** $s^2 + ps + q$ (where $p^2 - 4q < 0$), complete the square first:
$$s^2 + ps + q = \left(s + \frac{p}{2}\right)^2 + \left(q - \frac{p^2}{4}\right) = (s - \alpha)^2 + \omega^2$$
with $\alpha = -p/2$ and $\omega = \sqrt{q - p^2/4}$. Then rewrite the linear numerator $Bs + C$ in terms of $(s - \alpha)$:
$$Bs + C = B(s - \alpha) + (C + B\alpha)$$
Splitting the fraction isolates the cosine term $\dfrac{s - \alpha}{(s - \alpha)^2 + \omega^2}$ and the sine term $\dfrac{\omega}{(s - \alpha)^2 + \omega^2}$ directly *(Kohler & Johnson Sec. 5.3, pp. 347-348)*.

Notice the direct structural bridge to [[Higher-Order Linear ODEs]], Section 2.2: the roots of the denominator $D(s) = 0$ (called the **poles** of $F(s)$) are the characteristic roots of the ODE plus the poles of the forcing transform $G(s)$. Their location in the complex $s$-plane dictates the qualitative behavior of $f(t)$ immediately:

![[lt-03-pole-locations-time-response.webp|560]]
*Figure 3. (a) Pole locations in the complex $s$-plane and (b) their corresponding time-domain modes. Poles in the open left half-plane ($\operatorname{Re}(s) < 0$) decay to zero; poles on the imaginary axis sustain oscillation; poles in the right half-plane ($\operatorname{Re}(s) > 0$) grow without bound.*

> [!tip] Quick fact
> A simple pole at $s = -\alpha \pm j\omega$ gives $e^{-\alpha t}(B\cos\omega t + C\sin\omega t)$. The horizontal coordinate $-\alpha$ sets the decay rate (or growth rate if positive); the vertical coordinate $\omega$ sets the oscillation frequency in rad/s.

> [!example] Worked Example 3. Partial fractions with repeated and distinct linear factors
> Compute the inverse Laplace transform of:
> (a) $F(s) = \dfrac{s^2 + 12}{s^2(s^2 - 4)}$ *(Capote & Mandawe p. 296)*
> (b) $G(s) = \dfrac{s^2 + 4}{s^4 - s^2}$ *(Kohler & Johnson Sec. 5.3, Example 1, p. 345)*
>
> **Basis.** Partial fraction decomposition (Cases 1 and 2) and Heaviside cover-up.
>
> **Part (a): $F(s) = \dfrac{s^2 + 12}{s^2(s - 2)(s + 2)}$.**
> Set up the template for repeated root $s = 0$ and simple roots $s = 2, -2$:
> $$\frac{s^2 + 12}{s^2(s - 2)(s + 2)} = \frac{A}{s} + \frac{B}{s^2} + \frac{C}{s - 2} + \frac{D}{s + 2}$$
> Use cover-up for $B, C, D$:
> $$B = \left.\frac{s^2 + 12}{s^2 - 4}\right|_{s=0} = \frac{12}{-4} = -3$$
> $$C = \left.\frac{s^2 + 12}{s^2(s + 2)}\right|_{s=2} = \frac{16}{4(4)} = 1$$
> $$D = \left.\frac{s^2 + 12}{s^2(s - 2)}\right|_{s=-2} = \frac{16}{4(-4)} = -1$$
> Match the $s^3$ coefficient after clearing denominators ($0 = A + C + D$):
> $$A = -(C + D) = -(1 - 1) = 0$$
> Invert term by term:
> $$f(t) = \mathcal{L}^{-1}\left\{-\frac{3}{s^2} + \frac{1}{s - 2} - \frac{1}{s + 2}\right\} = -3t + e^{2t} - e^{-2t} = 2\sinh 2t - 3t, \quad t \ge 0$$
>
> **Part (b): $G(s) = \dfrac{s^2 + 4}{s^2(s - 1)(s + 1)}$.**
> Set up the matching template:
> $$\frac{s^2 + 4}{s^2(s - 1)(s + 1)} = \frac{A_1}{s} + \frac{A_2}{s^2} + \frac{B}{s - 1} + \frac{C}{s + 1}$$
> Evaluate $A_2, B, C$ by cover-up:
> $$A_2 = \left.\frac{s^2 + 4}{s^2 - 1}\right|_{s=0} = \frac{4}{-1} = -4$$
> $$B = \left.\frac{s^2 + 4}{s^2(s + 1)}\right|_{s=1} = \frac{5}{1(2)} = \frac{5}{2}$$
> $$C = \left.\frac{s^2 + 4}{s^2(s - 1)}\right|_{s=-1} = \frac{5}{1(-2)} = -\frac{5}{2}$$
> From the $s^3$ coefficient ($0 = A_1 + B + C$): $A_1 = 0$. Invert term by term:
> $$g(t) = \mathcal{L}^{-1}\left\{-\frac{4}{s^2} + \frac{5}{2}\frac{1}{s - 1} - \frac{5}{2}\frac{1}{s + 1}\right\} = -4t + \frac{5}{2}e^t - \frac{5}{2}e^{-t} = 5\sinh t - 4t, \quad t \ge 0$$
>
> > [!success] Answer
> > (a) $f(t) = -3t + e^{2t} - e^{-2t} = 2\sinh 2t - 3t$ ($t \ge 0$)
> > (b) $g(t) = -4t + \dfrac{5}{2}e^t - \dfrac{5}{2}e^{-t} = 5\sinh t - 4t$ ($t \ge 0$)

> [!example] Worked Example 4. Repeated linear factor plus shifted irreducible quadratic
> Find $f(t) = \mathcal{L}^{-1}\{F(s)\}$ where
> $$F(s) = \frac{s^2 + s - 1}{(s^2 + 4s + 4)(s^2 + 2s + 5)}$$
> *(Kohler & Johnson Sec. 5.3, Example 2, pp. 347-348)*
>
> **Basis.** Factoring the denominator, partial fractions (Cases 2 and 3), completing the square, and first shifting theorem.
>
> **Step 1. Factor and complete the square in the denominator.**
> $$s^2 + 4s + 4 = (s + 2)^2, \qquad s^2 + 2s + 5 = (s + 1)^2 + 4$$
> The second factor has discriminant $2^2 - 4(1)(5) = -16 < 0$, so it is irreducible over the reals.
>
> **Step 2. Set up the partial fraction expansion.**
> $$\frac{s^2 + s - 1}{(s + 2)^2[(s + 1)^2 + 4]} = \frac{A_2}{(s + 2)^2} + \frac{A_1}{s + 2} + \frac{Bs + C}{(s + 1)^2 + 4}$$
>
> **Step 3. Solve for $A_2, A_1, B, C$.**
> Multiply by $(s + 2)^2$ and set $s = -2$:
> $$A_2 = \left.\frac{s^2 + s - 1}{s^2 + 2s + 5}\right|_{s=-2} = \frac{4 - 2 - 1}{4 - 4 + 5} = \frac{1}{5}$$
> Differentiate $\phi(s) = \dfrac{s^2 + s - 1}{s^2 + 2s + 5}$ and evaluate at $s = -2$ to get $A_1$:
> $$A_1 = \phi'(-2) = \left.\frac{(2s + 1)(s^2 + 2s + 5) - (s^2 + s - 1)(2s + 2)}{(s^2 + 2s + 5)^2}\right|_{s=-2} = \frac{(-3)(5) - (1)(-2)}{25} = -\frac{13}{25}$$
> Substitute $s = 0$ into the partial fraction identity:
> $$-\frac{1}{20} = \frac{1/5}{4} - \frac{13/25}{2} + \frac{C}{5} \implies -\frac{1}{20} = \frac{1}{20} - \frac{13}{50} + \frac{C}{5} \implies \frac{C}{5} = \frac{4}{25} \implies C = \frac{4}{5}$$
> Match the $s^3$ coefficient ($0 = A_1 + B$):
> $$B = -A_1 = \frac{13}{25}$$
>
> **Step 4. Shift the quadratic numerator to match $(s + 1)$ and invert.**
> $$\frac{\frac{13}{25}s + \frac{4}{5}}{(s + 1)^2 + 4} = \frac{\frac{13}{25}(s + 1) + \left(\frac{4}{5} - \frac{13}{25}\right)}{(s + 1)^2 + 2^2} = \frac{13}{25}\frac{s + 1}{(s + 1)^2 + 2^2} + \frac{7}{50}\frac{2}{(s + 1)^2 + 2^2}$$
> Apply the first shifting theorem to every term:
> $$f(t) = \frac{1}{5} t e^{-2t} - \frac{13}{25} e^{-2t} + \frac{13}{25} e^{-t} \cos 2t + \frac{7}{50} e^{-t} \sin 2t, \quad t \ge 0$$
>
> > [!success] Answer
> > $f(t) = \dfrac{1}{5} t e^{-2t} - \dfrac{13}{25} e^{-2t} + \dfrac{13}{25} e^{-t} \cos 2t + \dfrac{7}{50} e^{-t} \sin 2t$ ($t \ge 0$)

---

## 4. Solving linear IVPs and coupled systems

### 4.1 Constant-coefficient IVPs and piecewise-continuous forcing

Consider the second-order linear constant-coefficient initial value problem from [[Higher-Order Linear ODEs]]:
$$a y'' + b y' + c y = g(t), \qquad y(0) = y_0, \qquad y'(0) = y_1$$
Taking the Laplace transform of both sides using Section 2.3 produces an algebraic equation in $Y(s)$:
$$(a s^2 + b s + c) Y(s) - a[s y_0 + y_1] - b y_0 = G(s)$$
Solving for $Y(s)$ separates the response cleanly into two physical pieces *(Kohler & Johnson Sec. 5.3, pp. 348-349)*:
$$Y(s) = \underbrace{\frac{(a s + b) y_0 + a y_1}{a s^2 + b s + c}}_{\text{zero-input response (ICs)}} + \underbrace{\frac{G(s)}{a s^2 + b s + c}}_{\text{zero-state response (forcing)}}$$
Notice that $P(s) = a s^2 + b s + c$ is the exact characteristic polynomial from [[Higher-Order Linear ODEs]], Section 2.1. When $g(t)$ switches on or off via unit step functions $u(t - c)$, $G(s)$ carries factors of $e^{-cs}$, and the second shifting theorem automatically produces a solution $y(t)$ that stays continuous across every switching instant $t = c$ while its highest derivative jumps to absorb the step in $g(t)$ *(Kohler & Johnson Sec. 5.2, p. 336)*.

> [!note] Non-zero initial time $t_0 \ne 0$
> Because $\mathcal{L}\{y'(t)\}$ requires $y(0)$, an IVP specified at $t = t_0 \ne 0$ must first be shifted to the origin by setting $\tau = t - t_0$ and $w(\tau) = y(\tau + t_0)$, so $w(0) = y(t_0)$ and $w'(0) = y'(t_0)$. Solve for $w(\tau)$ via Laplace transforms, then substitute $\tau = t - t_0$ back at the end.

![[lt-04-piecewise-ivp-response.webp|560]]
*Figure 4. (a) Forced component $y_f(t) = 2[e^{3(t-2)} - 1]u(t-2)$ of Worked Example 5b driven by the step input $g(t) = 6u(t-2)$: the displacement stays continuous at $t = 2$ while the slope jumps by $6$. (b) Solution $y(t) = \frac{1}{2}\sin t - \frac{1}{2}te^{-t}$ of the Volterra integro-differential equation in Worked Example 6b approaching the steady-state sinusoid.*

> [!example] Worked Example 5. Second-order IVP and piecewise-forced first-order IVP
> Solve each initial value problem by Laplace transforms:
> (a) $y'' + 4y = 4t + 8$, with $y(0) = 4$ and $y'(0) = -1$ *(Kohler & Johnson Sec. 5.3, Example 3, pp. 348-349)*
> (b) $y' - 3y = g(t)$, with $y(0) = 1$, where $g(t) = 0$ for $0 \le t < 2$ and $g(t) = 6$ for $t \ge 2$ *(Kohler & Johnson Sec. 5.2, Example 3, p. 336)*
>
> **Basis.** Transforms of derivatives, second shifting theorem, and partial fractions.
>
> **Part (a): Second-order IVP $y'' + 4y = 4t + 8$.**
> Transform both sides using $\mathcal{L}\{y''\} = s^2 Y - s y(0) - y'(0) = s^2 Y - 4s + 1$:
> $$(s^2 Y - 4s + 1) + 4Y = \frac{4}{s^2} + \frac{8}{s}$$
> Collect $Y(s)$ and divide by $(s^2 + 4)$:
> $$(s^2 + 4) Y(s) = 4s - 1 + \frac{8}{s} + \frac{4}{s^2}$$
> $$Y(s) = \frac{4s - 1}{s^2 + 4} + \frac{8}{s(s^2 + 4)} + \frac{4}{s^2(s^2 + 4)}$$
> Decompose the two compound terms:
> $$\frac{8}{s(s^2 + 4)} = \frac{2}{s} - \frac{2s}{s^2 + 4}, \qquad \frac{4}{s^2(s^2 + 4)} = \frac{1}{s^2} - \frac{1}{s^2 + 4}$$
> Combine like fractions in $Y(s)$:
> $$Y(s) = \frac{4s - 1 - 2s - 1}{s^2 + 4} + \frac{2}{s} + \frac{1}{s^2} = \frac{2s}{s^2 + 4} - \frac{2}{s^2 + 4} + \frac{2}{s} + \frac{1}{s^2}$$
> Invert term by term:
> $$y(t) = 2\cos 2t - \sin 2t + 2 + t, \quad t \ge 0$$
> Quick verification: $y(0) = 2 - 0 + 2 + 0 = 4$, $y'(0) = 0 - 2 + 1 = -1$, and $y'' + 4y = (-8\cos 2t + 4\sin 2t) + (8\cos 2t - 4\sin 2t + 8 + 4t) = 4t + 8$.
>
> **Part (b): Piecewise-forced IVP $y' - 3y = 6u(t - 2)$, $y(0) = 1$.**
> Transform both sides:
> $$[s Y(s) - 1] - 3Y(s) = \frac{6 e^{-2s}}{s}$$
> Solve for $Y(s)$ and expand $\dfrac{6}{s(s - 3)} = \dfrac{2}{s - 3} - \dfrac{2}{s}$:
> $$Y(s) = \frac{1}{s - 3} + e^{-2s}\left(\frac{2}{s - 3} - \frac{2}{s}\right), \quad s > 3$$
> Invert using the second shifting theorem ($\mathcal{L}^{-1}\{e^{-2s} F(s)\} = f(t - 2)u(t - 2)$):
> $$y(t) = e^{3t} + 2\left[e^{3(t - 2)} - 1\right] u(t - 2), \quad t \ge 0$$
> At $t = 2$, both the left limit and the right limit equal $e^6$, so the solution is continuous.
>
> > [!success] Answer
> > (a) $y(t) = t + 2 + 2\cos 2t - \sin 2t$ ($t \ge 0$)
> > (b) $y(t) = e^{3t} + 2\left[e^{3(t - 2)} - 1\right] u(t - 2)$ ($t \ge 0$)

### 4.2 Coupled linear systems and Volterra integro-differential equations

The Laplace transform extends component by component to coupled linear ODE systems with constant coefficients *(Kohler & Johnson Sec. 5.5, pp. 359-363)*. Transforming a $2 \times 2$ or $3 \times 3$ system of first-order (or mixed-order) ODEs converts the coupled derivatives directly into a linear algebraic system in $X(s), Y(s), \dots$ that can be solved by Cramer's rule or elimination without computing eigenvectors (matrix-eigenvalue methods are developed in [[Systems of ODEs]]).

Equally useful in electrical and mechanical modeling are **Volterra integro-differential equations**, where both a derivative and a definite integral of the unknown function appear in the same equation. A classic example is the series RLC loop from [[Applications of Higher-Order ODEs]], Section 4, written via Kirchhoff's Voltage Law for current $i(t)$:
$$L \frac{di}{dt} + R i(t) + \frac{1}{C} \int_0^t i(\tau)\,d\tau = v(t), \qquad i(0) = i_0$$
Rather than differentiating the equation first (which introduces $v'(t)$ and fails if $v(t)$ has a jump), taking the Laplace transform directly replaces $\int_0^t i(\tau)\,d\tau$ with $I(s)/s$ *(Kohler & Johnson Sec. 5.2, Example 4, p. 338)*:
$$\left(L s + R + \frac{1}{C s}\right) I(s) = L i_0 + V(s)$$

> [!example] Worked Example 6. Coupled linear ODE system and a Volterra integro-differential equation
> Use Laplace transforms to solve:
> (a) The coupled system $x' = 2x - 3y$, $y' = y - 2x$, with $x(0) = 8$ and $y(0) = 3$
> (b) The Volterra integro-differential equation $y'(t) + 2y(t) + \displaystyle\int_0^t y(\tau)\,d\tau = \sin t$, with $y(0) = 0$
>
> **Basis.** Componentwise Laplace transformation, algebraic elimination, and the integral transform rule $\mathcal{L}\{\int_0^t y(\tau)\,d\tau\} = Y(s)/s$.
>
> **Part (a): Coupled $2 \times 2$ linear system.**
> Transform both equations with $x(0) = 8$ and $y(0) = 3$:
> $$s X - 8 = 2X - 3Y \implies (s - 2) X + 3Y = 8$$
> $$s Y - 3 = Y - 2X \implies 2X + (s - 1) Y = 3$$
> Compute the system determinant $\Delta(s)$:
> $$\Delta(s) = (s - 2)(s - 1) - 6 = s^2 - 3s - 4 = (s - 4)(s + 1)$$
> Apply Cramer's rule to solve for $X(s)$ and $Y(s)$:
> $$X(s) = \frac{8(s - 1) - 9}{(s - 4)(s + 1)} = \frac{8s - 17}{(s - 4)(s + 1)} = \frac{3}{s - 4} + \frac{5}{s + 1}$$
> $$Y(s) = \frac{3(s - 2) - 16}{(s - 4)(s + 1)} = \frac{3s - 22}{(s - 4)(s + 1)} = -\frac{2}{s - 4} + \frac{5}{s + 1}$$
> Invert both transforms:
> $$x(t) = 3e^{4t} + 5e^{-t}, \qquad y(t) = -2e^{4t} + 5e^{-t}, \quad t \ge 0$$
>
> **Part (b): Volterra integro-differential equation.**
> Transform each term with $y(0) = 0$:
> $$s Y(s) + 2Y(s) + \frac{Y(s)}{s} = \frac{1}{s^2 + 1}$$
> Combine the left-hand factor over $s$:
> $$\frac{s^2 + 2s + 1}{s} Y(s) = \frac{(s + 1)^2}{s} Y(s) = \frac{1}{s^2 + 1}$$
> Solve for $Y(s)$ and expand by partial fractions:
> $$Y(s) = \frac{s}{(s + 1)^2 (s^2 + 1)} = \frac{A_1}{s + 1} + \frac{A_2}{(s + 1)^2} + \frac{Bs + C}{s^2 + 1}$$
> Cover-up gives $A_2 = \left.\dfrac{s}{s^2 + 1}\right|_{s=-1} = -\dfrac{1}{2}$. Setting $s = 0$ gives $0 = A_1 - \frac{1}{2} + C$. Equating coefficients of $s^3, s^2, s^1$ yields $A_1 = 0$, $B = 0$, $C = \frac{1}{2}$, so:
> $$Y(s) = -\frac{1}{2}\frac{1}{(s + 1)^2} + \frac{1}{2}\frac{1}{s^2 + 1}$$
> Invert term by term:
> $$y(t) = \frac{1}{2}\sin t - \frac{1}{2} t e^{-t}, \quad t \ge 0$$
>
> > [!success] Answer
> > (a) $x(t) = 3e^{4t} + 5e^{-t}$, $y(t) = -2e^{4t} + 5e^{-t}$ ($t \ge 0$)
> > (b) $y(t) = \dfrac{1}{2}\sin t - \dfrac{1}{2} t e^{-t}$ ($t \ge 0$)

---

## 5. Periodic functions and system transfer functions

### 5.1 Laplace transform of a periodic function

Many engineering inputs repeat with a fixed period $T > 0$, such as square-wave clock pulses, half-wave rectified AC voltages, and sawtooth ramps: $f(t + T) = f(t)$ for all $t \ge 0$. Splitting the Laplace integral into segments of length $T$ and substituting $\tau = t - nT$ on the $n$-th interval $[nT, (n+1)T]$ pulls out a geometric series *(Kohler & Johnson Sec. 5.4, Theorem 5.6, pp. 350-351)*:
$$\mathcal{L}\{f(t)\} = \sum_{n=0}^{\infty} \int_{nT}^{(n+1)T} e^{-st} f(t)\,dt = \sum_{n=0}^{\infty} e^{-nsT} \int_0^T e^{-s\tau} f(\tau)\,d\tau = \frac{1}{1 - e^{-sT}} \int_0^T e^{-st} f(t)\,dt$$
because $0 < e^{-sT} < 1$ for every $s > 0$, so $\sum_{n=0}^{\infty} (e^{-sT})^n = \dfrac{1}{1 - e^{-sT}}$.

> [!info] Laplace transform of a periodic function (Theorem 5.6)
> If $f(t)$ is piecewise continuous on $[0, \infty)$ and periodic with period $T > 0$ (meaning $f(t + T) = f(t)$ for all $t \ge 0$), then
> $$\mathcal{L}\{f(t)\} = \frac{1}{1 - e^{-sT}} \int_0^T e^{-st} f(t)\,dt, \quad s > 0$$
>
> *(Kohler & Johnson Sec. 5.4, p. 350)*

> [!tip] Quick fact
> You only ever integrate over **one single period** $[0, T]$, then divide by $1 - e^{-sT}$. If $f(t)$ is zero on part of the period (as in a half-wave rectifier or duty-cycle pulse), the integral stops where $f(t)$ drops to zero, while the denominator still uses the full period $T$.

### 5.2 System transfer functions and black-box identification

Consider a linear constant-coefficient physical system starting from rest (zero initial conditions: $y(0) = 0, y'(0) = 0$), such as the spring-mass-dashpot $my'' + \gamma y' + ky = f(t)$ from [[Applications of Higher-Order ODEs]]. Transforming both sides gives $(m s^2 + \gamma s + k) Y(s) = F(s)$, so
$$Y(s) = \Phi(s)\,F(s), \qquad \Phi(s) = \frac{Y(s)}{F(s)} = \frac{1}{m s^2 + \gamma s + k}$$
The ratio $\Phi(s)$ (often written $G(s)$ or $H(s)$ in [[Control systems]]) is the **system transfer function** *(Kohler & Johnson Sec. 5.4, pp. 352-354)*.

> [!info] System transfer function $\Phi(s)$
> For a linear time-invariant (LTI) system with **zero initial conditions** (an initially quiescent system), the **transfer function** is the ratio of the output Laplace transform to the input Laplace transform:
> $$\Phi(s) = \frac{Y(s)}{F(s)}$$
> It depends only on the internal system parameters ($m, \gamma, k$ or $R, L, C$), never on the choice of input $f(t)$.
>
> *(Kohler & Johnson Sec. 5.4, p. 353)*

Two practical engineering capabilities follow immediately from $\Phi(s) = Y(s)/F(s)$:
1. **Response prediction:** Once $\Phi(s)$ is known from one test experiment, the response $\tilde{y}(t)$ to any new input $\tilde{f}(t)$ is found by simple multiplication $\tilde{Y}(s) = \Phi(s)\tilde{F}(s)$ followed by inversion.
2. **System identification:** Recording a single input-output pair $(f(t), y(t))$ from an initially quiescent "black box" yields $\Phi(s) = Y(s)/F(s)$, whose denominator coefficients directly reveal the unknown mass $m$, damping $\gamma$, and stiffness $k$ *(Kohler & Johnson Sec. 5.1, Example 1, p. 319; Sec. 5.4, Example 3, p. 354)*.

![[lt-05-periodic-waveforms-and-transfer.webp|560]]
*Figure 5. (a) Periodic square wave of period $T$ from Worked Example 7a with the first-period integration window $[0, T]$ shaded. (b) Measured unit-step response $y(t)$ and transfer-function predicted response $\tilde{y}(t)$ to $\tilde{f}(t) = e^{-2t}$ from Worked Example 7b. Based on Kohler & Johnson Sec. 5.4, pp. 351-355.*

> [!example] Worked Example 7. Periodic square wave and black-box transfer-function identification
> (a) Find the Laplace transform of the square wave of period $T > 0$ defined on $[0, T)$ by $f(t) = 1$ for $0 \le t \le T/2$ and $f(t) = 0$ for $T/2 < t < T$, with $f(t + T) = f(t)$ *(Kohler & Johnson Sec. 5.4, Example 1, p. 351)*.
> (b) An initially quiescent spring-mass-dashpot system modeled by $my'' + \gamma y' + ky = f(t)$, $y(0) = y'(0) = 0$, produces the displacement $y(t) = -\frac{1}{2} e^{-t}\cos t - \frac{1}{2} e^{-t}\sin t + \frac{1}{2}$ when driven by a unit step force $f(t) = u(t)$ *(Kohler & Johnson Sec. 5.4, Example 3, p. 354)*[^kj-ex3-typo]. Identify $m, \gamma, k$ and predict the displacement $\tilde{y}(t)$ for a new force $\tilde{f}(t) = e^{-2t}$.
>
> **Basis.** Periodic transform theorem (Theorem 5.6), transfer function $\Phi(s) = Y(s)/F(s)$, and partial fractions.
>
> **Part (a): Square wave of period $T$.**
> Apply Theorem 5.6 over one period $[0, T]$ (the integrand is nonzero only on $[0, T/2]$):
> $$\mathcal{L}\{f(t)\} = \frac{1}{1 - e^{-sT}} \int_0^{T/2} e^{-st}\,dt = \frac{1}{1 - e^{-sT}} \left[-\frac{e^{-st}}{s}\right]_0^{T/2} = \frac{1 - e^{-sT/2}}{s(1 - e^{-sT})}$$
> Factor the denominator as a difference of squares, $1 - e^{-sT} = (1 - e^{-sT/2})(1 + e^{-sT/2})$, and cancel $(1 - e^{-sT/2})$:
> $$\mathcal{L}\{f(t)\} = \frac{1}{s\left(1 + e^{-sT/2}\right)}, \quad s > 0$$
>
> **Part (b): Transfer function, parameters, and response prediction.**
> Transform the test input $f(t) = u(t)$ and measured output $y(t)$:
> $$F(s) = \frac{1}{s}$$
> $$Y(s) = -\frac{1}{2}\frac{s + 1}{(s + 1)^2 + 1} - \frac{1}{2}\frac{1}{(s + 1)^2 + 1} + \frac{1}{2s} = -\frac{s + 2}{2(s^2 + 2s + 2)} + \frac{1}{2s} = \frac{1}{s(s^2 + 2s + 2)}$$
> Divide $Y(s)$ by $F(s)$ to isolate the transfer function:
> $$\Phi(s) = \frac{Y(s)}{F(s)} = \frac{1}{s^2 + 2s + 2}$$
> Comparing $\Phi(s) = \dfrac{1}{m s^2 + \gamma s + k}$ with $\dfrac{1}{s^2 + 2s + 2}$ identifies the system parameters directly:
> $$m = 1, \qquad \gamma = 2, \qquad k = 2$$
> For the new force $\tilde{f}(t) = e^{-2t}$, we have $\tilde{F}(s) = \dfrac{1}{s + 2}$, so:
> $$\tilde{Y}(s) = \Phi(s)\tilde{F}(s) = \frac{1}{(s^2 + 2s + 2)(s + 2)}$$
> Partial fractions give:
> $$\tilde{Y}(s) = \frac{1}{2}\frac{1}{s + 2} - \frac{1}{2}\frac{s}{(s + 1)^2 + 1} = \frac{1}{2}\frac{1}{s + 2} - \frac{1}{2}\frac{s + 1}{(s + 1)^2 + 1} + \frac{1}{2}\frac{1}{(s + 1)^2 + 1}$$
> Invert term by term:
> $$\tilde{y}(t) = \frac{1}{2} e^{-2t} - \frac{1}{2} e^{-t}\cos t + \frac{1}{2} e^{-t}\sin t, \quad t \ge 0$$
>
> > [!success] Answer
> > (a) $\mathcal{L}\{f(t)\} = \dfrac{1}{s\left(1 + e^{-sT/2}\right)}$ ($s > 0$)
> > (b) $m = 1$, $\gamma = 2$, $k = 2$; $\tilde{y}(t) = \dfrac{1}{2} e^{-2t} - \dfrac{1}{2} e^{-t}\cos t + \dfrac{1}{2} e^{-t}\sin t$ ($t \ge 0$)

---

## 6. Convolution and the Dirac delta function

### 6.1 The convolution integral and Convolution Theorem

Section 1.3 noted that the Laplace transform of a product is **not** the product of the transforms. What time-domain operation corresponds to multiplying $F(s)$ and $G(s)$ in the $s$-domain? The answer is **convolution** *(Kohler & Johnson Sec. 5.6, pp. 368-373)*.

> [!info] Convolution integral and Convolution Theorem (Theorem 5.7)
> For piecewise continuous functions $f(t)$ and $g(t)$ on $[0, \infty)$, their **convolution** $f * g$ is defined by
> $$(f * g)(t) = \int_0^t f(t - \tau)\,g(\tau)\,d\tau$$
> If $f$ and $g$ are piecewise continuous and of exponential order with transforms $F(s)$ and $G(s)$, then:
> $$\mathcal{L}\{(f * g)(t)\} = F(s)\,G(s) \qquad \Longleftrightarrow \qquad \mathcal{L}^{-1}\{F(s)\,G(s)\} = \int_0^t f(t - \tau)\,g(\tau)\,d\tau$$
>
> Algebraic properties: convolution is **commutative** ($f * g = g * f$), **associative** ($f * (g * h) = (f * g) * h$), and **distributive** ($f * (g + h) = f * g + f * h$). Note that $f * 1 \ne f$ (instead, $(f * 1)(t) = \int_0^t f(\tau)\,d\tau$).
>
> *(Kohler & Johnson Sec. 5.6, pp. 368-373)*

Convolution has two primary uses on engineering exams:
1. **Inverting a product without partial fractions:** Whenever $Y(s) = F(s)G(s)$ factors into two simple table transforms (especially repeated irreducible quadratics such as $1/(s^2 + \omega^2)^2$), evaluating $\int_0^t f(t - \tau)g(\tau)\,d\tau$ directly can be faster than a four-constant partial-fraction system.
2. **Solving Volterra integral equations of convolution type:** Equations of the form $y(t) + \int_0^t k(t - \tau) y(\tau)\,d\tau = g(t)$ transform immediately into $Y(s) + K(s)Y(s) = G(s)$, which solves to $Y(s) = \dfrac{G(s)}{1 + K(s)}$.

> [!example] Worked Example 8. Convolution inversion and a Volterra integral equation
> (a) Use the Convolution Theorem to evaluate $\mathcal{L}^{-1}\left\{\dfrac{1}{s^2(s + 1)}\right\}$ *(Kohler & Johnson Sec. 5.6, Examples 1 and 3, pp. 368, 373)*.
> (b) Solve the Volterra integral equation $y(t) + \displaystyle\int_0^t (t - \tau)\,y(\tau)\,d\tau = t$.
>
> **Basis.** Convolution Theorem $\mathcal{L}\{f * g\} = F(s)G(s)$ and integration by parts.
>
> **Part (a): Inverse transform by convolution.**
> Factor the transform as $F(s) G(s)$ with $F(s) = \dfrac{1}{s^2}$ ($f(t) = t$) and $G(s) = \dfrac{1}{s + 1}$ ($g(t) = e^{-t}$). Apply the convolution integral:
> $$\mathcal{L}^{-1}\left\{\frac{1}{s^2(s + 1)}\right\} = (t * e^{-t})(t) = \int_0^t (t - \tau) e^{-\tau}\,d\tau = t \int_0^t e^{-\tau}\,d\tau - \int_0^t \tau e^{-\tau}\,d\tau$$
> Evaluate each integral (using integration by parts on the second):
> $$t\left[-e^{-\tau}\right]_0^t = t(1 - e^{-t})$$
> $$\int_0^t \tau e^{-\tau}\,d\tau = \left[-\tau e^{-\tau} - e^{-\tau}\right]_0^t = 1 - t e^{-t} - e^{-t}$$
> Subtract the second result from the first:
> $$t(1 - e^{-t}) - (1 - t e^{-t} - e^{-t}) = t - 1 + e^{-t}, \quad t \ge 0$$
>
> **Part (b): Volterra integral equation.**
> Recognize $\int_0^t (t - \tau) y(\tau)\,d\tau = (t * y)(t)$. Take the Laplace transform of both sides:
> $$Y(s) + \mathcal{L}\{t\}\,Y(s) = \mathcal{L}\{t\} \implies Y(s) + \frac{1}{s^2} Y(s) = \frac{1}{s^2}$$
> Multiply through by $s^2$ and solve for $Y(s)$:
> $$(s^2 + 1) Y(s) = 1 \implies Y(s) = \frac{1}{s^2 + 1}$$
> Invert directly:
> $$y(t) = \sin t, \quad t \ge 0$$
>
> > [!success] Answer
> > (a) $t - 1 + e^{-t}$ ($t \ge 0$)
> > (b) $y(t) = \sin t$ ($t \ge 0$)

### 6.2 Dirac delta function (unit impulse) and impulse response

Mechanical impacts (a hammer striking a damped mass) and electrical lightning spikes deliver a finite total impulse $\int F(t)\,dt = I_0$ over an extremely short duration $\varepsilon$. To model this limit cleanly, define the **unit-area rectangular pulse** of duration $\varepsilon > 0$ starting at $t_0 \ge 0$ *(Kohler & Johnson Sec. 5.7, pp. 377-380)*:
$$p_\varepsilon(t - t_0) = \begin{cases} \dfrac{1}{\varepsilon}, & t_0 \le t \le t_0 + \varepsilon \\ 0, & \text{otherwise} \end{cases}$$
Every pulse has total area $\int_{-\infty}^{\infty} p_\varepsilon(t - t_0)\,dt = 1$. Letting $\varepsilon \to 0^+$ shrinks the pulse width to zero while its height grows without bound, and the area stays equal to $1$. The limiting generalized function (distribution) is the **Dirac delta function** $\delta(t - t_0)$[^dirac-convention].

> [!info] Dirac delta function $\delta(t - t_0)$ and sifting property
> The **Dirac delta function** (unit impulse) centered at $t_0 \ge 0$ is defined by its **sifting property** under integration against any continuous function $f(t)$:
> $$\int_0^\infty f(t)\,\delta(t - t_0)\,dt = f(t_0), \qquad t_0 \ge 0$$
> Taking $f(t) = e^{-st}$ gives its Laplace transform immediately:
> $$\mathcal{L}\{\delta(t - t_0)\} = e^{-s t_0} \qquad \text{and for } t_0 = 0: \qquad \mathcal{L}\{\delta(t)\} = 1$$
>
> *(Kohler & Johnson Sec. 5.7, p. 380)*

Applying a unit impulse $f(t) = \delta(t)$ to an initially quiescent linear system ($y(0) = y'(0) = 0$) gives $F(s) = 1$, so the output transform is $Y(s) = \Phi(s) \cdot 1 = \Phi(s)$. The resulting time-domain output $h(t) = \mathcal{L}^{-1}\{\Phi(s)\}$ is the **impulse response** of the system. By the Convolution Theorem, the zero-state response to **any** input $f(t)$ is the convolution of the input with the impulse response *(Kohler & Johnson Sec. 5.7, pp. 377-379)*:
$$y(t) = \mathcal{L}^{-1}\{\Phi(s)\,F(s)\} = (h * f)(t) = \int_0^t h(t - \tau)\,f(\tau)\,d\tau$$

Physically, an impulse $F_0 \delta(t - t_0)$ applied to a second-order system $my'' + \gamma y' + ky = F_0 \delta(t - t_0)$ keeps the displacement $y(t)$ continuous at $t = t_0$ but injects an instantaneous **velocity jump** $\Delta y' = y'(t_0^+) - y'(t_0^-) = F_0 / m$ (impulse-momentum theorem: $m \Delta v = F_0$).

![[lt-06-impulse-pulse-limit.webp|560]]
*Figure 6. (a) Unit-area rectangular pulses $p_\varepsilon(t)$ for $\varepsilon = 1.0, 0.5, 0.2$ narrowing toward $\delta(t)$ while keeping area $1$. (b) Impulse response $y(t) = u(t-\pi)e^{-(t-\pi)}\sin[2(t-\pi)]$ of Worked Example 9b showing the velocity jump $y'(\pi^+) - y'(\pi^-) = 2$ at $t = \pi$. Based on Kohler & Johnson Sec. 5.7, pp. 377-382.*

> [!tip] Quick fact
> The impulse response $h(t)$ is the inverse Laplace transform of the transfer function $\Phi(s)$: $h(t) = \mathcal{L}^{-1}\{\Phi(s)\}$. In a second-order mechanical system $my'' + \gamma y' + ky = F_0 \delta(t - t_0)$, the impulse acts identically to adding $F_0/m$ to the velocity at $t = t_0$.

> [!example] Worked Example 9. Impulsive forcing on first-order and second-order mechanical systems
> (a) A body of mass $m$ starts at the origin with initial velocity $v(0) = v_0$ and moves against linear drag $k v$. At $t = t_0 > 0$, an impulsive force $F_0 \delta(t - t_0)$ strikes it in the direction of motion, so $m v' + k v = F_0 \delta(t - t_0)$. Find $v(t)$ *(Kohler & Johnson Sec. 5.7, Example 1, pp. 380-381)*.
> (b) Solve the underdamped spring-mass-dashpot IVP $y'' + 2y' + 5y = 2\delta(t - \pi)$ with $y(0) = 0$ and $y'(0) = 0$.
>
> **Basis.** Transform of the Dirac delta $\mathcal{L}\{\delta(t - t_0)\} = e^{-st_0}$, first and second shifting theorems, and completing the square.
>
> **Part (a): First-order damped mass with impulsive blow.**
> Take the Laplace transform of $m v' + k v = F_0 \delta(t - t_0)$ with $v(0) = v_0$:
> $$m[s V(s) - v_0] + k V(s) = F_0 e^{-s t_0}$$
> Solve for $V(s)$:
> $$V(s) = \frac{v_0}{s + k/m} + \frac{F_0}{m}\frac{e^{-s t_0}}{s + k/m}$$
> Invert using the exponential pair and the second shifting theorem:
> $$v(t) = v_0 e^{-(k/m)t} + \frac{F_0}{m} e^{-(k/m)(t - t_0)} u(t - t_0), \quad t \ge 0$$
> At $t = t_0$, the velocity jumps upward by exactly $F_0 / m$, in agreement with the impulse-momentum relation $m \Delta v = F_0$.
>
> **Part (b): Second-order underdamped oscillator with delayed impulse.**
> Transform $y'' + 2y' + 5y = 2\delta(t - \pi)$ with $y(0) = 0$ and $y'(0) = 0$:
> $$(s^2 + 2s + 5) Y(s) = 2 e^{-\pi s}$$
> Complete the square in the denominator: $s^2 + 2s + 5 = (s + 1)^2 + 2^2$:
> $$Y(s) = e^{-\pi s}\frac{2}{(s + 1)^2 + 2^2}$$
> Since $\mathcal{L}^{-1}\left\{\dfrac{2}{(s + 1)^2 + 2^2}\right\} = e^{-t}\sin 2t$, apply the second shifting theorem:
> $$y(t) = e^{-(t - \pi)} \sin[2(t - \pi)]\,u(t - \pi), \quad t \ge 0$$
> Check the velocity jump at $t = \pi$: $y'(\pi^-) = 0$, while $y'(\pi^+) = 2\cos(0) = 2 = F_0 / m$.
>
> > [!success] Answer
> > (a) $v(t) = v_0 e^{-(k/m)t} + \dfrac{F_0}{m} e^{-(k/m)(t - t_0)} u(t - t_0)$ ($t \ge 0$)
> > (b) $y(t) = e^{-(t - \pi)} \sin[2(t - \pi)]\,u(t - \pi)$ ($t \ge 0$)

---

## 7. Self-checks

> [!question]- 1. Compute $\mathcal{L}\{e^{3t} \sin 4t\}$ and state its convergence domain.
> > [!success]- Answer
> > Start from $\mathcal{L}\{\sin 4t\} = \dfrac{4}{s^2 + 16}$ ($s > 0$) and apply the first shifting theorem ($s \to s - 3$):
> > $$\mathcal{L}\{e^{3t} \sin 4t\} = \frac{4}{(s - 3)^2 + 16}, \quad s > 3$$

> [!question]- 2. Find $\mathcal{L}^{-1}\left\{\dfrac{2s + 5}{s^2 + 4s + 13}\right\}$.
> > [!success]- Answer
> > Complete the square: $s^2 + 4s + 13 = (s + 2)^2 + 3^2$. Rewrite the numerator as $2(s + 2) + 1$:
> > $$\frac{2s + 5}{(s + 2)^2 + 9} = 2\frac{s + 2}{(s + 2)^2 + 3^2} + \frac{1}{3}\frac{3}{(s + 2)^2 + 3^2}$$
> > Invert via the first shifting theorem:
> > $$f(t) = 2 e^{-2t} \cos 3t + \frac{1}{3} e^{-2t} \sin 3t, \quad t \ge 0$$

> [!question]- 3. Given $F(s) = \dfrac{3s + 10}{s(s^2 + 4s + 5)}$, use the Initial and Final Value Theorems to find $f(0^+)$ and $\lim_{t \to \infty} f(t)$. Why is the Final Value Theorem valid here?
> > [!success]- Answer
> > Multiply by $s$: $s F(s) = \dfrac{3s + 10}{s^2 + 4s + 5}$. Its poles are $s = -2 \pm j$, which both lie strictly in the open left half-plane ($\operatorname{Re}(s) = -2 < 0$), so the Final Value Theorem applies.
> > $$f(0^+) = \lim_{s \to \infty} \frac{3s + 10}{s^2 + 4s + 5} = 0, \qquad \lim_{t \to \infty} f(t) = \lim_{s \to 0} \frac{3s + 10}{s^2 + 4s + 5} = \frac{10}{5} = 2$$

> [!question]- 4. Explain the difference between $\mathcal{L}\{(t - 3)^2 u(t - 3)\}$ and $\mathcal{L}\{t^2 u(t - 3)\}$, and compute both.
> > [!success]- Answer
> > In $(t - 3)^2 u(t - 3)$, the polynomial is already shifted by $3$, so the standard second shifting theorem gives $\dfrac{2 e^{-3s}}{s^3}$. In $t^2 u(t - 3)$, the factor $t^2$ is not shifted, so we must replace $t$ by $t + 3$ first:
> > $$\mathcal{L}\{t^2 u(t - 3)\} = e^{-3s} \mathcal{L}\{(t + 3)^2\} = e^{-3s}\left(\frac{2}{s^3} + \frac{6}{s^2} + \frac{9}{s}\right)$$

> [!question]- 5. Find $\mathcal{L}\{\sin^2 \omega t\}$ without using convolution.
> > [!success]- Answer
> > Apply the half-angle identity $\sin^2 \omega t = \dfrac{1 - \cos 2\omega t}{2}$ and linearity:
> > $$\mathcal{L}\{\sin^2 \omega t\} = \frac{1}{2}\left(\frac{1}{s} - \frac{s}{s^2 + 4\omega^2}\right) = \frac{2\omega^2}{s(s^2 + 4\omega^2)}, \quad s > 0$$

> [!question]- 6. Why can a student not apply the Final Value Theorem to $F(s) = \dfrac{5}{s(s^2 + 9)}$ even though $\lim_{s \to 0} s F(s) = 5/9$ is finite?
> > [!success]- Answer
> > The function $s F(s) = \dfrac{5}{s^2 + 9}$ has poles at $s = \pm 3j$ on the imaginary axis ($\operatorname{Re}(s) = 0$), which violates the strict left-half-plane condition. Indeed, $f(t) = \frac{5}{9}(1 - \cos 3t)$ oscillates between $0$ and $10/9$ forever and never settles to $5/9$.

> [!question]- 7. Use the Convolution Theorem to invert $Y(s) = \dfrac{1}{s(s^2 + 9)}$.
> > [!success]- Answer
> > Write $Y(s) = \dfrac{1}{s} \cdot \dfrac{1}{s^2 + 9} = \mathcal{L}\{1\} \cdot \mathcal{L}\left\{\dfrac{1}{3}\sin 3t\right\}$. Convolution with $1$ is integration from $0$ to $t$:
> > $$y(t) = \int_0^t \frac{1}{3}\sin 3\tau\,d\tau = \left[-\frac{1}{9}\cos 3\tau\right]_0^t = \frac{1 - \cos 3t}{9}, \quad t \ge 0$$

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Forward transforms of elementary and shifted expressions
- **Spot it:** "Find the Laplace transform of $e^{at} t^n$, $e^{at}\sin \omega t$, $\cos^2(\omega t)$, or $t^n f(t)$."
- **3-Minute Steps:**
  1. Rewrite any trig power ($\sin^2, \cos^2$) or product ($\sin A \cos B$) into linear sums using identities first.
  2. If $e^{at}$ multiplies $f(t)$, find $F(s) = \mathcal{L}\{f(t)\}$ and replace every $s$ by $s - a$.
  3. If $t^n$ multiplies $f(t)$, differentiate $F(s)$ $n$ times and multiply by $(-1)^n$.
  4. If $u(t - a)$ appears, pull out $e^{-as}$ and transform $g(t + a)$.
- **Traps & conventions:** Never multiply individual transforms ($\mathcal{L}\{fg\} \ne FG$). Remember $e^{-6t} \to \dfrac{1}{s + 6}$ (sign flips in $s - a$).
- **Sanity check:** Check $\lim_{s \to \infty} F(s) = 0$ (must hold for every ordinary function).

### Pattern 2: Inverse transform via partial fractions and completing the square
- **Spot it:** "Find $f(t)$ if $\mathcal{L}\{f(t)\} = N(s)/D(s)$" where $D(s)$ factors into linear and/or quadratic terms.
- **3-Minute Steps:**
  1. Confirm $\deg(N) < \deg(D)$. Factor $D(s)$ completely into linear factors and irreducible quadratics.
  2. Use Heaviside cover-up immediately for all simple linear roots and the highest power of any repeated root.
  3. For any irreducible quadratic $s^2 + ps + q$, complete the square to $(s + p/2)^2 + \omega^2$ and rewrite $Bs + C = B(s + p/2) + \text{const}$.
  4. Match each term to the table; combine $e^{at}$ and $e^{-at}$ into $\sinh$ or $\cosh$ if MCQ choices use hyperbolic form.
- **Traps & conventions:** Do not drop the lower-order terms $A_1/(s - a)$ for a repeated root $(s - a)^2$. Watch the missing factor of $\omega$ in $\dfrac{\omega}{(s - \alpha)^2 + \omega^2}$ when inverting sine terms.
- **Sanity check:** Test $f(0^+)$ against $\lim_{s \to \infty} s F(s)$ (Initial Value Theorem). If they disagree, a partial-fraction constant is wrong.

### Pattern 3: Second-order constant-coefficient IVP (smooth or piecewise forcing)
- **Spot it:** "$ay'' + by' + cy = g(t)$ with $y(0), y'(0)$ given" (especially when $g(t)$ uses $u(t - a)$ or $\delta(t - t_0)$).
- **3-Minute Steps:**
  1. Transform the ODE: replace $y'' \to s^2 Y - s y(0) - y'(0)$ and $y' \to s Y - y(0)$.
  2. Group all $Y(s)$ terms on the left; move initial-condition terms to the right with flipped signs.
  3. Divide by $P(s) = a s^2 + b s + c$; keep any $e^{-as}$ factor outside the partial fraction expansion of its multiplier.
  4. Invert the unshifted part directly and invert each $e^{-as} H(s)$ as $h(t - a) u(t - a)$.
- **Traps & conventions:** Keep minus signs on every initial-condition term inside $\mathcal{L}\{y''\}$. When inverting $e^{-as} H(s)$, replace **every** occurrence of $t$ in $h(t)$ with $(t - a)$.
- **Sanity check:** Plug $t = 0$ into your answer $y(t)$ and $y'(t)$ to verify $y(0)$ and $y'(0)$ immediately.

### Pattern 4: Periodic waveforms and transfer functions
- **Spot it:** Repeating wave ($f(t + T) = f(t)$) or "find the transfer function $\Phi(s) = Y(s)/F(s)$."
- **3-Minute Steps:**
  1. For periodic waves, integrate $e^{-st} f(t)$ over $[0, T]$ only, then divide by $1 - e^{-sT}$ and cancel any common factor $(1 - e^{-sT/2})$.
  2. For transfer functions, set all initial conditions to zero, transform the ODE, and solve for $Y(s)/F(s)$.
  3. To predict a new output $\tilde{y}(t)$, form $\tilde{Y}(s) = \Phi(s)\tilde{F}(s)$ and invert.
- **Traps & conventions:** Transfer functions require **zero initial conditions**. In periodic transforms, always use the full period $T$ in $1 - e^{-sT}$ even if the wave is zero on the second half of the period.
- **Sanity check:** For a unit step input $F(s) = 1/s$ into a stable system, the steady-state value must equal $\Phi(0)$ (DC gain).

### Pattern 5: Convolution and Volterra integral/integro-differential equations
- **Spot it:** $\int_0^t f(t - \tau) g(\tau)\,d\tau$, $\int_0^t y(\tau)\,d\tau$, or $\mathcal{L}^{-1}\{F(s)G(s)\}$ with repeated quadratic denominators.
- **3-Minute Steps:**
  1. Replace $\int_0^t y(\tau)\,d\tau \to Y(s)/s$ and $\int_0^t k(t - \tau) y(\tau)\,d\tau \to K(s) Y(s)$.
  2. Solve algebraically for $Y(s)$ and invert by table or by evaluating $(f * g)(t) = \int_0^t f(t - \tau) g(\tau)\,d\tau$.
  3. Put the simpler factor in $(t - \tau)$ and the exponential/trig factor in $\tau$ (using commutativity $f * g = g * f$) to shorten the integral.
- **Traps & conventions:** The upper limit of convolution is $t$, not $\infty$. Never confuse $\int_0^t y(\tau)\,d\tau$ ($Y(s)/s$) with $\int_0^\infty y(\tau)\,d\tau$ (a constant).
- **Sanity check:** Every convolution $(f * g)(0)$ equals $0$ at $t = 0$.

### Pattern 6: Initial Value and Final Value Theorems (fast MCQ shortcut)
- **Spot it:** "Find the initial value $f(0^+)$" or "find the steady-state value $\lim_{t \to \infty} f(t)$" from $F(s)$.
- **3-Minute Steps:**
  1. Form $s F(s)$ and cancel any factor of $s$ in the denominator.
  2. For $f(0^+)$, take $s \to \infty$ (only if $F(s)$ is strictly proper).
  3. For $f(\infty)$, first check that every remaining pole of $s F(s)$ has $\operatorname{Re}(s) < 0$; if so, evaluate at $s = 0$.
- **Traps & conventions:** Forgetting to multiply by $s$ before taking the limit, or applying FVT when $s F(s)$ has imaginary or right-half-plane poles.
- **Sanity check:** If $F(s) = K / [s(s + a)]$ with $a > 0$, $f(0^+) = 0$ and $f(\infty) = K/a$.

---

## Appendix A. Formula sheet

### Standard Laplace transform pairs

| $f(t)$ ($t \ge 0$) | $F(s) = \mathcal{L}\{f(t)\}$ | Domain |
|---|---|---|
| $1$ (or $u(t)$) | $\dfrac{1}{s}$ | $s > 0$ |
| $t^n$ ($n = 0, 1, 2, \dots$) | $\dfrac{n!}{s^{n+1}}$ | $s > 0$ |
| $t^p$ ($p > -1$) | $\dfrac{\Gamma(p+1)}{s^{p+1}}$ | $s > 0$ |
| $e^{at}$ | $\dfrac{1}{s - a}$ | $s > a$ |
| $t^n e^{at}$ | $\dfrac{n!}{(s - a)^{n+1}}$ | $s > a$ |
| $\sin \omega t$ | $\dfrac{\omega}{s^2 + \omega^2}$ | $s > 0$ |
| $\cos \omega t$ | $\dfrac{s}{s^2 + \omega^2}$ | $s > 0$ |
| $\sinh a t$ | $\dfrac{a}{s^2 - a^2}$ | $s > |a|$ |
| $\cosh a t$ | $\dfrac{s}{s^2 - a^2}$ | $s > |a|$ |
| $e^{at}\sin \omega t$ | $\dfrac{\omega}{(s - a)^2 + \omega^2}$ | $s > a$ |
| $e^{at}\cos \omega t$ | $\dfrac{s - a}{(s - a)^2 + \omega^2}$ | $s > a$ |
| $t \sin \omega t$ | $\dfrac{2\omega s}{(s^2 + \omega^2)^2}$ | $s > 0$ |
| $t \cos \omega t$ | $\dfrac{s^2 - \omega^2}{(s^2 + \omega^2)^2}$ | $s > 0$ |
| $u(t - a)$ ($a \ge 0$) | $\dfrac{e^{-as}}{s}$ | $s > 0$ |
| $\delta(t - t_0)$ ($t_0 \ge 0$) | $e^{-s t_0}$ ($\mathcal{L}\{\delta(t)\} = 1$) | all $s$ |

### Operational theorems

| Property / Theorem | Time domain | Transform domain |
|---|---|---|
| Linearity | $c_1 f_1(t) + c_2 f_2(t)$ | $c_1 F_1(s) + c_2 F_2(s)$ |
| First shifting ($s$-shift) | $e^{at} f(t)$ | $F(s - a)$ |
| Second shifting ($t$-shift) | $f(t - a)\,u(t - a)$ | $e^{-as} F(s)$ |
| Second shifting (alt. form) | $g(t)\,u(t - a)$ | $e^{-as} \mathcal{L}\{g(t + a)\}$ |
| Time scaling ($c > 0$) | $f(ct)$ | $\dfrac{1}{c} F\left(\dfrac{s}{c}\right)$ |
| First derivative | $y'(t)$ | $s Y(s) - y(0)$ |
| Second derivative | $y''(t)$ | $s^2 Y(s) - s y(0) - y'(0)$ |
| $n$-th derivative | $y^{(n)}(t)$ | $s^n Y(s) - \displaystyle\sum_{k=0}^{n-1} s^{n-1-k} y^{(k)}(0)$ |
| Time integral | $\displaystyle\int_0^t f(\tau)\,d\tau$ | $\dfrac{F(s)}{s}$ |
| Multiplication by $t^n$ | $t^n f(t)$ | $(-1)^n F^{(n)}(s)$ |
| Division by $t$ | $\dfrac{f(t)}{t}$ | $\displaystyle\int_s^\infty F(\sigma)\,d\sigma$ |
| Periodic function ($f(t+T)=f(t)$) | $f(t)$ | $\dfrac{1}{1 - e^{-sT}} \displaystyle\int_0^T e^{-st} f(t)\,dt$ |
| Convolution | $(f * g)(t) = \displaystyle\int_0^t f(t - \tau) g(\tau)\,d\tau$ | $F(s)\,G(s)$ |
| Initial Value Theorem | $f(0^+)$ ($F(s)$ strictly proper) | $\displaystyle\lim_{s \to \infty} s F(s)$ |
| Final Value Theorem | $\displaystyle\lim_{t \to \infty} f(t)$ (poles of $sF(s)$ in $\operatorname{Re}(s)<0$) | $\displaystyle\lim_{s \to 0} s F(s)$ |
| System transfer function | $my'' + \gamma y' + ky = f(t)$, zero ICs | $\Phi(s) = \dfrac{Y(s)}{F(s)} = \dfrac{1}{ms^2 + \gamma s + k}$ |

---

## Appendix B. Board traps

1. **Product fallacy:** $\mathcal{L}\{f(t) g(t)\} \ne F(s) G(s)$. Rewrite trigonometric products/powers as sums first, or use the first shifting theorem for exponentials and frequency differentiation for $t^n$.
2. **Sign flip in $e^{at}$:** $\mathcal{L}\{e^{-6t}\} = \dfrac{1}{s + 6}$, not $\dfrac{1}{s - 6}$. A negative exponent shifts $s$ to $s + |a|$.
3. **Unshifted factor with $u(t - a)$:** $\mathcal{L}\{t^2 u(t - 2)\}$ is **not** $e^{-2s} (2/s^3)$. You must evaluate $e^{-2s}\mathcal{L}\{(t + 2)^2\}$.
4. **Partial shift on inversion:** When inverting $e^{-as} F(s)$, replace **every** $t$ in $f(t)$ with $(t - a)$, not just $u(t - a)$. For example, $\mathcal{L}^{-1}\{e^{-2s}/(s - 3)\} = e^{3(t - 2)} u(t - 2)$, not $e^{3t} u(t - 2)$.
5. **Forgetting the factorial in $t^n$:** $\mathcal{L}^{-1}\{1/s^4\} = t^3 / 3! = t^3 / 6$, not $t^3$.
6. **Missing $\omega$ in sine inversion:** $\mathcal{L}^{-1}\left\{\dfrac{1}{(s + 1)^2 + 9}\right\} = \dfrac{1}{3} e^{-t}\sin 3t$, because $\omega = 3$ must be multiplied and divided.
7. **Swapping circular and hyperbolic signs:** $s^2 + a^2$ in the denominator produces $\sin a t / \cos a t$; $s^2 - a^2$ produces $\sinh a t / \cosh a t$ (or $e^{\pm at}$ via partial fractions).
8. **Wrong sign on initial conditions in $\mathcal{L}\{y''\}$:** Every initial-condition term carries a minus sign: $s^2 Y - s y(0) - y'(0)$. A plus sign flips the entire zero-input response.
9. **Omitting lower-order terms for repeated poles:** A denominator factor $(s + 2)^3$ requires three partial fractions: $\dfrac{A_1}{s + 2} + \dfrac{A_2}{(s + 2)^2} + \dfrac{A_3}{(s + 2)^3}$.
10. **Blindly applying the Final Value Theorem:** Checking $\lim_{s \to 0} s F(s)$ without verifying that every pole of $s F(s)$ lies strictly in the left half-plane gives bogus finite numbers for undamped sinusoids and unstable exponentials.
11. **Non-zero initial time $t_0 \ne 0$:** Applying $\mathcal{L}\{y'\} = s Y - y(t_0)$ directly is invalid when $t_0 \ne 0$; shift the independent variable to $\tau = t - t_0$ first.
12. **Mixing up unit step and impulse response symbols:** Kohler & Johnson write $h(t - \alpha)$ for the Heaviside step function, whereas most engineering and control texts write $u(t - a)$ for the unit step and $h(t)$ for the impulse response. Keep the two symbols distinct in every problem.

---

## Appendix C. Source index

### Kohler and Johnson, *Elementary Differential Equations with Boundary Value Problems* (2nd ed.)

| Section | Book pages (PDF pages) | Pack section(s) |
|---|---|---|
| Sec. 5.1 Introduction (black-box motivation, integral definition, piecewise continuity, exponential order, existence, uniqueness) | pp. 317-328 (PDF pp. 334-345) | Section 1 (1.1, 1.2), Section 3 (3.1), Figure 1 |
| Sec. 5.2 Laplace Transform Pairs (unit step, elementary pairs, linearity, first and second shifting theorems, derivatives, integrals, RLC IDE) | pp. 329-343 (PDF pp. 346-360) | Section 1 (1.3, WE 1b), Section 2 (2.1-2.3, WE 2a), Section 4 (4.1, 4.3, WE 5b), Figure 2 |
| Sec. 5.3 The Method of Partial Fractions (Table 5.2, repeated linear and shifted quadratic examples, second-order IVP) | pp. 344-349 (PDF pp. 361-366) | Section 3 (3.1, 3.2, WE 3b, WE 4), Section 4 (WE 5a) |
| Sec. 5.4 Periodic Functions and System Transfer Functions (Theorem 5.6, square wave, black-box transfer function identification) | pp. 350-358 (PDF pp. 367-375) | Section 5 (5.1, 5.2, WE 7a, WE 7b), Figure 5 |
| Sec. 5.5 Solving Systems of Differential Equations (vector/matrix Laplace transforms, coupled linear systems) | pp. 359-367 (PDF pp. 376-384) | Section 4 (4.2, WE 6a) |
| Sec. 5.6 Convolution (convolution integral, Theorem 5.7, multiple convolutions, Volterra equations) | pp. 368-376 (PDF pp. 385-393) | Section 6 (6.1, WE 8a, WE 8b) |
| Sec. 5.7 The Delta Function and Impulse Response (unit-area pulse limit, sifting property, impulsive mass-drag example) | pp. 377-384 (PDF pp. 394-401) | Section 6 (6.2, WE 9a), Figure 6 |

### Capote and Mandawe, *Complete Engineering Mathematics & Sciences: Formulas & Principles*

| Chapter / Topic | Book pages (PDF pages) | Pack section(s) |
|---|---|---|
| Ch. 10 Advanced Engineering Mathematics: Laplace Transform definition, elementary table, linearity | pp. 288-291 (PDF pp. 156-157) | Section 1 (1.1, 1.3), Appendix A |
| First shifting theorem, transforms of derivatives and integrals | pp. 291-293 (PDF pp. 157-158) | Section 2 (2.1, 2.3), Footnote `first-shift-delay` |
| Multiplication by $t^n$ ($t^2 \sin 2t$), division by $t$ ($\sin a t / t$) | pp. 293-295 (PDF pp. 158-159) | Section 2 (2.4, WE 2c) |
| Inverse Laplace transform via partial fractions | pp. 296-297 (PDF pp. 159-160) | Section 3 (WE 3a) |

### Day 16 Advance Engineering Mathematics Take Home Problems

| Item | Page | Pack section(s) |
|---|---|---|
| Item 40 ($\mathcal{L}\{e^{-6t}\}$) | p. 2 | Section 1 (WE 1a) |

### Figure inventory

| Figure file | Pack section | Basis / source |
|---|---|---|
| `lt-01-transform-workflow.webp` | Section 1 | Redrawn workflow and exponential-order curves (Kohler & Johnson Sec. 5.1, pp. 318-324) |
| `lt-02-step-and-window-functions.webp` | Section 2 | Redrawn step, window, and delayed signals (Kohler & Johnson Sec. 5.2, pp. 329-333) |
| `lt-03-pole-locations-time-response.webp` | Section 3 | Redrawn $s$-plane pole map and time-domain modes |
| `lt-04-piecewise-ivp-response.webp` | Section 4 | Computed solutions for Worked Examples 5b and 6b |
| `lt-05-periodic-waveforms-and-transfer.webp` | Section 5 | Computed square wave and black-box responses for Worked Examples 7a and 7b (Kohler & Johnson Sec. 5.4, pp. 351-355) |
| `lt-06-impulse-pulse-limit.webp` | Section 6 | Computed pulse limit $p_\varepsilon(t)$ and impulse response for Worked Example 9b (Kohler & Johnson Sec. 5.7, pp. 377-382) |

[^first-shift-delay]: Capote & Mandawe (p. 291) label an example of the First Shifting Theorem as "First Shifting (Delay) Theorem." In standard differential equations and signals terminology, the First Shifting Theorem ($\mathcal{L}\{e^{at}f(t)\} = F(s - a)$) is frequency shifting ($s$-shifting), whereas time delay ($\mathcal{L}\{f(t - a)u(t - a)\} = e^{-as}F(s)$) is the Second Shifting Theorem.

[^heaviside-notation]: Kohler & Johnson (Sec. 5.2, p. 329) denote the unit step function by $h(t - \alpha)$. This pack follows standard engineering and control-systems notation, writing $u(t - a)$ for the unit step function so that $h(t)$ remains reserved for the system impulse response in Section 6.2 and [[Control systems]].

[^kj-ex3-typo]: In Kohler & Johnson (Sec. 5.4, Example 3, p. 354), the printed ODE omits the stiffness symbol $k$ and writes $my'' + \gamma y' + y = f(t)$, even though part (b) of the same example asks for $m, \gamma, k$ and obtains $k = 2$ from $\Phi(s) = 1/(s^2 + 2s + 2)$. The corrected form $my'' + \gamma y' + ky = f(t)$ is used here.

[^dirac-convention]: Kohler & Johnson (Sec. 5.7, p. 380) define $\delta(t - t_0)$ as the right-sided limit of the pulse $p_\varepsilon$ on $[t_0, t_0 + \varepsilon]$, so $\int_0^\infty f(t)\delta(t)\,dt = f(0^+)$ and $\mathcal{L}\{\delta(t)\} = 1$. References that use a symmetric pulse on $[-\varepsilon/2, \varepsilon/2]$ integrate over $(0^-, \infty)$ in the unilateral Laplace transform to keep $\mathcal{L}\{\delta(t)\} = 1$.
