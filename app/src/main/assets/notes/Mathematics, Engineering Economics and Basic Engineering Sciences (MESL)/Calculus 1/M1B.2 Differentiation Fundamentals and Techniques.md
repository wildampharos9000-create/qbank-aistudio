---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Calculus 1
semester: 1st Year - 1st Semester
topic: "Differential calculus"
subtopic: ["Derivatives & rules"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 7 Differential Calculus (book pp. 164-173: algebraic, trigonometric, inverse trigonometric, logarithmic, exponential, variable-exponent, hyperbolic, inverse hyperbolic, parametric, and higher-order derivatives)"
  - "DAY 10 Differential Calculus 1, Lecture Problems (problems 1-6, 10-14, 22)"
  - "DAY 10 Differential Calculus 1, Take-Home Problems (problems 1-4, 9-14, 16, 18-20, 25-26, 36-38, 41, 44, 47-53, 58-59, 63-66, 68-73, 75-78, 83, 85-88, 90-93, 99, 101)"
  - "DAY 11 Differential Calculus 2, Lecture Problems (problem 15)"
  - "DAY 11 Differential Calculus 2, Take-Home Problems (problems 34, 36-37, 58, 67, 73, 85, 89, 95-96, 98)"
tags:
  - Differential-calculus
  - Derivatives
  - Differentiation-rules
---

# Differentiation fundamentals and techniques

> [!abstract] Overview
> - **Section 1 (Foundations):** the limit definition of the derivative, the four-step rule, tangent slope, instantaneous rate of change, and why differentiability fails at discontinuities, corners, cusps, and vertical tangents.
> - **Section 2 (Basic algebraic rules):** constant, power, constant multiple, sum, difference, product, and quotient rules, including the three-factor product and constant-numerator shortcuts.
> - **Section 3 (Chain, implicit, and logarithmic differentiation):** differentiating composite functions, implicit relations $F(x, y) = 0$, and variable-exponent forms $u^v$.
> - **Section 4 (Transcendental derivatives):** trigonometric, inverse trigonometric, exponential ($e^u, a^u$), logarithmic ($\ln u, \log_a u$), hyperbolic, and inverse hyperbolic derivatives.
> - **Section 5 (Parametric, higher-order, and Leibniz formulas):** first and second derivatives of parametric curves, standard $n$-th derivative formulas ($x^n$, $xe^x$, $\sin ax$, $\cos ax$, $\ln x$), and Leibniz's product formula $(uv)^{(n)}$.
> - **Worked examples and review tools:** 15 multi-part worked examples, 7 folded self-checks, the 3-Minute Solving Guide, Appendix A (formula sheet), Appendix B (board traps), and Appendix C (source index). Tangent and normal equations and curvature belong to Calculus 1 Pack 3; curve sketching, related rates, and optimization belong to Pack 4; differentials, Newton-Raphson, and L'Hôpital's rule belong to Pack 5; partial derivatives belong to Pack 6.

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 7 (book pp. 164–173, cited as Capote & Mandawe p. NN); DAY 10 *Differential Calculus 1* Lecture Problems and Take-Home Problems, and DAY 11 *Differential Calculus 2* Lecture and Take-Home Problems (cited by day and problem number). Standard definitions, branch conventions, and differentiability criteria follow a standard first calculus course; the board problems fix the depth.

**How to read this pack.** Section 1 connects limits from [[M1B.1 Limits and Continuity]] to slopes and rates of change. Sections 2 through 5 teach every differentiation rule tested on the board, ordered from polynomials to transcendental and parametric forms. Use the 3-Minute Solving Guide before Appendix A for timed calculation practice.

**Assumed background.** Limit laws and indeterminate $0/0$ algebra ([[M1B.1 Limits and Continuity]]); factoring, rationalizing, and exponent/logarithm laws ([[M1A.1 Algebra and Equations]]); radian measure and trigonometric identities ([[M1A.3 Plane and Spherical Trigonometry]]); line slopes ([[M1A.5 Analytic Geometry]]).

---

## 1. Foundations: the derivative, rate of change, and differentiability

### 1.1 Limit definition of the derivative

> [!info] Derivative of a function
> The **derivative** of $f$ at $x$, denoted $f'(x)$, $\dfrac{dy}{dx}$, $y'$, or $D_x y$, is the limit of the difference quotient as the increment $h = \Delta x$ tends to zero:
> $$f'(x) = \lim_{h \to 0} \frac{f(x + h) - f(x)}{h} = \lim_{\Delta x \to 0} \frac{f(x + \Delta x) - f(x)}{\Delta x}$$
> provided this limit exists as a finite real number. The function $f$ is **differentiable** at $a$ when $f'(a)$ exists, and differentiable on an open interval when it is differentiable at every point in that interval.
>
> At a specific point $x = a$, the equivalent point form is:
> $$f'(a) = \lim_{x \to a} \frac{f(x) - f(a)}{x - a}$$
>
> Units: $\dfrac{\text{units of } y}{\text{units of } x}$ (for example, $\text{m/s}$ when $y$ is position in $\text{m}$ and $x$ is time in $\text{s}$).

> [!tip] Quick fact
> - **Differential coefficient** is an older synonym for the derivative that still appears in Philippine board MCQs.
> - **$\dfrac{dy}{dx}$** is Leibniz notation: read it as "the derivative of $y$ with respect to $x$," not as an algebraic fraction (the separate quantities $dy$ and $dx$ are defined as differentials in Pack 5).
> - **The four-step rule** evaluates the limit definition directly: (1) write $y + \Delta y = f(x + \Delta x)$, (2) subtract $y = f(x)$ to get $\Delta y$, (3) divide by $\Delta x$, and (4) take the limit as $\Delta x \to 0$.

![[c1-2-01-secant-to-tangent.png|520]]
*As $\Delta x = h$ shrinks toward zero, the secant line through $P(a, f(a))$ and $Q(a + h, f(a + h))$ rotates into the tangent line at $P$.*

Every difference quotient begins as $0/0$ when $h = 0$ is substituted directly. Canceling the factor $h$ in the denominator requires factoring polynomials, clearing fractions inside a fraction, or multiplying by a conjugate, using the exact methods from [[M1B.1 Limits and Continuity]].

> [!example] Worked Example 1. Computing derivatives by the four-step rule
> Use the limit definition to find $f'(x)$ for (a) $f(x) = \sqrt{x + 2}$, and (b) $f(x) = x^2$ at $P(2, 4)$ *(DAY 10 Take-Home #62)*.
>
> **Basis.** Apply the four-step rule; in (a) rationalize the numerator with its conjugate to cancel $h$.
>
> **(a) Square root function:**
> $$\frac{f(x+h) - f(x)}{h} = \frac{\sqrt{x + h + 2} - \sqrt{x + 2}}{h}$$
> Multiply top and bottom by $\sqrt{x + h + 2} + \sqrt{x + 2}$:
> $$\frac{(x + h + 2) - (x + 2)}{h\left(\sqrt{x + h + 2} + \sqrt{x + 2}\right)} = \frac{h}{h\left(\sqrt{x + h + 2} + \sqrt{x + 2}\right)} = \frac{1}{\sqrt{x + h + 2} + \sqrt{x + 2}}$$
> Take the limit as $h \to 0$:
> $$f'(x) = \frac{1}{2\sqrt{x + 2}} \quad (x > -2)$$
>
> **(b) Parabola at $P(2, 4)$:**
> $$\frac{f(2 + h) - f(2)}{h} = \frac{(2 + h)^2 - 4}{h} = \frac{4 + 4h + h^2 - 4}{h} = \frac{h(4 + h)}{h} = 4 + h$$
> $$\lim_{h \to 0}(4 + h) = 4$$
>
> > [!success] Answer
> > (a) $\boxed{f'(x) = \dfrac{1}{2\sqrt{x + 2}}}$  
> > (b) $\boxed{f'(2) = 4}$

### 1.2 Geometric and physical interpretations

Geometrically, the quotient $\dfrac{f(a+h) - f(a)}{h}$ is the **slope of the secant line** joining $P(a, f(a))$ and $Q(a+h, f(a+h))$. Its limit $f'(a)$ is the **slope of the tangent line** to $y = f(x)$ at $x = a$. The full equations of tangent and normal lines belong to Calculus 1 Pack 3; here we compute the slope $m = f'(a)$ at a given point.

Physically, whenever a quantity $y$ depends on $x$, the difference quotient is the **average rate of change** over $[a, a+h]$, and $f'(a)$ is the **instantaneous rate of change** at $x = a$:

- **Rectilinear motion:** if $s(t)$ is position along a line, average velocity over $[t_1, t_2]$ is $\dfrac{s(t_2) - s(t_1)}{t_2 - t_1}$, and instantaneous velocity is $v(t) = s'(t) = \dfrac{ds}{dt}$. Acceleration is $a(t) = v'(t) = s''(t)$.
- **Electrical current:** if $Q(t)$ is net electric charge in coulombs passing a cross-section by time $t$ seconds, average current is $\dfrac{\Delta Q}{\Delta t}$ and instantaneous current is $I(t) = \dfrac{dQ}{dt}$ in amperes ($\text{C/s}$).

> [!example] Worked Example 2. Average versus instantaneous rates of change
> **(a)** A bicycle travels along a straight road so that at $t$ o'clock its distance from the end of the road is $s(t) = t^2$ miles. Find its average velocity from $1{:}00$ to $4{:}00$ *(DAY 11 Lecture #15, Take-Home #85)* and its instantaneous velocity at $3{:}00$ *(DAY 11 Take-Home #96)*.  
> **(b)** The charge in coulombs through a wire after $t$ seconds is $Q(t) = t^3 - 2t^2 + 5t + 2$. Find the average current during the first $2\text{ s}$ *(DAY 11 Take-Home #36)*.  
> **(c)** A body travels a distance $x(t) = 18t + 9t^2$. Find its velocity at $t = 2$ *(DAY 11 Take-Home #89)*.
>
> **Basis.** Average rate uses the secant slope $\Delta y / \Delta t$ over the interval; instantaneous rate uses the derivative evaluated at the instant.
>
> **(a) Bicycle motion:**
> $$v_{\text{avg}} = \frac{s(4) - s(1)}{4 - 1} = \frac{4^2 - 1^2}{3} = \frac{15}{3} = 5\text{ mi/h}$$
> $$v(t) = \frac{ds}{dt} = 2t \implies v(3) = 2(3) = 6\text{ mi/h}$$
>
> **(b) Average current over $t \in [0, 2]$:**
> $$Q(0) = 0 - 0 + 0 + 2 = 2\text{ C}, \qquad Q(2) = 2^3 - 2(2^2) + 5(2) + 2 = 12\text{ C}$$
> $$I_{\text{avg}} = \frac{Q(2) - Q(0)}{2 - 0} = \frac{12 - 2}{2} = 5\text{ A}$$
>
> **(c) Instantaneous velocity at $t = 2$:**
> $$v(t) = \frac{dx}{dt} = 18 + 18t \implies v(2) = 18 + 18(2) = 54$$
>
> > [!success] Answer
> > (a) Average velocity $= \boxed{5\text{ mi/h}}$; instantaneous velocity at $3{:}00$ $= \boxed{6\text{ mi/h}}$  
> > (b) $\boxed{5\text{ A}}$ (contrast with instantaneous current at $t = 2$, which would be $Q'(2) = 9\text{ A}$)  
> > (c) $\boxed{54}$ (in consistent length-per-time units)

### 1.3 Differentiability versus continuity

> [!info] Differentiability implies continuity
> **Theorem.** If $f$ is differentiable at $x = a$, then $f$ is **continuous** at $x = a$.
>
> Proof: for $x \neq a$, $f(x) - f(a) = \dfrac{f(x) - f(a)}{x - a}(x - a)$. As $x \to a$, the first factor approaches $f'(a)$ and $(x - a) \to 0$, so $\lim_{x \to a}[f(x) - f(a)] = f'(a)\cdot 0 = 0$. Therefore $\lim_{x \to a} f(x) = f(a)$.
>
> **The converse is false:** continuity at $a$ does **not** guarantee differentiability at $a$.

A derivative $f'(a)$ fails to exist in four standard ways:

1. **Discontinuity:** by the contrapositive of the theorem above, if $f$ has any jump, removable, infinite, or oscillating discontinuity at $a$, then $f'(a)$ does not exist.
2. **Corner (sharp bend):** the left-hand and right-hand derivatives exist as finite numbers, but they are unequal: $f'_-(a) \neq f'_+(a)$.
3. **Cusp:** the curve is continuous at $a$, and one-sided slopes approach opposite infinities ($-\infty$ on one side and $+\infty$ on the other).
4. **Vertical tangent:** the curve is continuous at $a$, and both one-sided difference quotients tend to $+\infty$ (or both to $-\infty$), so the slope is undefined even though a vertical tangent line $x = a$ exists.

![[c1-2-02-non-differentiable-cases.png|560]]
*Four failures of differentiability at $x = 1$: (a) corner, (b) cusp, (c) vertical tangent, and (d) jump discontinuity.*

> [!tip] Quick fact
> - **Differentiable $\implies$ continuous** (always true).
> - **Continuous $\implies$ differentiable** (false: $f(x) = |x|$ is continuous everywhere, yet not differentiable at $x = 0$).
> - One-sided derivatives use the same difference quotient restricted to $h \to 0^-$ and $h \to 0^+$.

> [!example] Worked Example 3. Testing differentiability at a corner
> Determine whether $f(x) = |x - 2|$ is continuous and differentiable at $x = 2$.
>
> **Basis.** Check the three continuity conditions from [[M1B.1 Limits and Continuity]], then compute left-hand and right-hand difference quotients at $x = 2$.
>
> **Continuity at $x = 2$:** $f(2) = 0$, and $\lim_{x\to 2}|x - 2| = 0 = f(2)$, so $f$ is continuous at $x = 2$.
>
> **Right-hand derivative ($h > 0$):** $|(2 + h) - 2| = |h| = h$:
> $$f'_+(2) = \lim_{h \to 0^+} \frac{h - 0}{h} = +1$$
>
> **Left-hand derivative ($h < 0$):** $|(2 + h) - 2| = |h| = -h$:
> $$f'_-(2) = \lim_{h \to 0^-} \frac{-h - 0}{h} = -1$$
>
> Since $f'_-(2) \neq f'_+(2)$, the two-sided limit defining $f'(2)$ does not exist.
>
> > [!success] Answer
> > $f(x) = |x - 2|$ is **continuous** at $x = 2$, but **not differentiable** at $x = 2$ because of a corner where the slope jumps from $-1$ to $+1$.

---

## 2. Basic differentiation rules (algebraic functions)

### 2.1 Constant, power, constant multiple, and sum rules

Differentiating every function from the limit definition is slow; the basic algebraic rules turn limits into mechanical algebra *(Capote & Mandawe pp. 164–165, Section I)*.

| Rule | Formula | Condition / notes |
|---|---|---|
| **Constant rule** | $\dfrac{d}{dx}(c) = 0$ | $c$ is any real constant |
| **Identity rule** | $\dfrac{d}{dx}(x) = 1$ | Special case of power rule with $n = 1$ |
| **Constant multiple** | $\dfrac{d}{dx}(cu) = c\dfrac{du}{dx}$, $\;\dfrac{d}{dx}\left(\dfrac{u}{c}\right) = \dfrac{1}{c}\dfrac{du}{dx}$ | Pull constants outside $d/dx$ |
| **Sum and difference** | $\dfrac{d}{dx}(u \pm v \pm w) = \dfrac{du}{dx} \pm \dfrac{dv}{dx} \pm \dfrac{dw}{dx}$ | Term-by-term differentiation |
| **Power rule** | $\dfrac{d}{dx}(x^n) = n x^{n-1}$ | Valid for any real exponent $n$ (integer, negative, fractional, irrational) |
| **Square-root shortcut** | $\dfrac{d}{dx}\left(\sqrt{x}\right) = \dfrac{1}{2\sqrt{x}}$ | Power rule with $n = 1/2$ |

> [!tip] Quick fact
> - **Constant in disguise:** expressions like $4\sqrt{5}$, $\pi^3$, $e^2$, or $\sin(\pi/6)$ contain no variable $x$, so their derivative is **zero**.
> - **Rewrite before differentiating:** convert radicals to fractional powers ($\sqrt[3]{x^2} = x^{2/3}$) and single-term denominators to negative powers ($1/x^2 = x^{-2}$), and expand simple binomials before applying the power rule.

> [!example] Worked Example 4. Constant, power, and simplify-first algebraic derivatives
> Differentiate with respect to $x$:  
> (a) $y = x^a$, where $a$ is a constant *(DAY 10 Lecture #1)*;  
> (b) $g(x) = 4\sqrt{5}$ *(DAY 11 Take-Home #67)*;  
> (c) $y = (x + 1)^3 - x^3$ *(DAY 10 Take-Home #101)*.
>
> **Basis.** Apply the constant and power rules; in (c) expand $(x+1)^3$ first to eliminate the $x^3$ term.
>
> **(a) Constant exponent $a$:**
> $$\frac{dy}{dx} = a x^{a - 1}$$
> (Do not confuse $x^a$ with the exponential $a^x$, whose derivative is $a^x \ln a$.)
>
> **(b) Constant expression:**
> $$g'(x) = \frac{d}{dx}(4\sqrt{5}) = 0$$
>
> **(c) Expand and cancel first:**
> $$y = (x^3 + 3x^2 + 3x + 1) - x^3 = 3x^2 + 3x + 1$$
> $$\frac{dy}{dx} = 6x + 3$$
>
> > [!success] Answer
> > (a) $\boxed{a x^{a-1}}$  
> > (b) $\boxed{0}$  
> > (c) $\boxed{6x + 3}$

### 2.2 Product and quotient rules

> [!info] Product and quotient rules
> If $u$, $v$, and $w$ are differentiable functions of $x$:
>
> - **Two-factor product rule:**
> $$\frac{d}{dx}(uv) = u\frac{dv}{dx} + v\frac{du}{dx} = uv\left[\frac{1}{u}\frac{du}{dx} + \frac{1}{v}\frac{dv}{dx}\right]$$
> - **Three-factor product rule:**
> $$\frac{d}{dx}(uvw) = uv\frac{dw}{dx} + uw\frac{dv}{dx} + vw\frac{du}{dx} = uvw\left[\frac{1}{u}\frac{du}{dx} + \frac{1}{v}\frac{dv}{dx} + \frac{1}{w}\frac{dw}{dx}\right]$$
> - **Quotient rule** (for $v \neq 0$):
> $$\frac{d}{dx}\left(\frac{u}{v}\right) = \frac{v\dfrac{du}{dx} - u\dfrac{dv}{dx}}{v^2}$$
> - **Constant-numerator shortcut** (for $c$ constant, $v \neq 0$):
> $$\frac{d}{dx}\left(\frac{c}{v}\right) = -\frac{c}{v^2}\frac{dv}{dx}$$
> *(Capote & Mandawe pp. 164–165, Section I.5–7, I.11)*

![[c1-2-03-product-rule-geometry.png|480]]
*Geometric origin of the product rule: a rectangle of sides $u$ and $v$ gains strips $v\,\Delta u$ and $u\,\Delta v$ plus a corner $\Delta u\,\Delta v$ that vanishes relative to $\Delta x$ in the limit.*

In the product rule, terms are added, so order does not affect the sign. In the **quotient rule**, the subtraction in $v u' - u v'$ is fixed: start with the denominator $v$ times the derivative of the numerator $u'$, then subtract $u v'$. When the numerator is a constant $c$, rewriting $c/v$ as $c v^{-1}$ or using $-c v'/v^2$ avoids a full quotient rule and eliminates sign errors.

> [!example] Worked Example 5. Product rule and radical products
> Differentiate:  
> (a) $y = x\sqrt{1 + x^3}$, and evaluate $y'$ at $x = 2$ *(DAY 10 Take-Home #49)*;  
> (b) $y = \dfrac{2}{3}(x - 1)^{1/2}(x + 2)$ *(DAY 10 Take-Home #16)*.
>
> **Basis.** Use $\dfrac{d}{dx}(uv) = u v' + v u'$; combine over a common radical denominator.
>
> **(a) $u = x$, $v = (1 + x^3)^{1/2}$:**
> $$u' = 1, \qquad v' = \frac{3x^2}{2\sqrt{1 + x^3}}$$
> $$\frac{dy}{dx} = x\left(\frac{3x^2}{2\sqrt{1+x^3}}\right) + \sqrt{1+x^3}\,(1) = \frac{3x^3 + 2(1 + x^3)}{2\sqrt{1 + x^3}} = \frac{5x^3 + 2}{2\sqrt{1 + x^3}}$$
> Evaluate at $x = 2$:
> $$\left.\frac{dy}{dx}\right|_{x=2} = \frac{5(8) + 2}{2\sqrt{1 + 8}} = \frac{42}{2(3)} = 7$$
>
> **(b) Pull out $\dfrac{2}{3}$; let $u = (x-1)^{1/2}$ and $v = x + 2$:**
> $$\frac{dy}{dx} = \frac{2}{3}\left[(x - 1)^{1/2}(1) + (x + 2)\frac{1}{2(x - 1)^{1/2}}\right]$$
> Factor out $\dfrac{1}{2\sqrt{x-1}}$ inside the brackets:
> $$\frac{dy}{dx} = \frac{2}{3}\cdot\frac{2(x - 1) + (x + 2)}{2\sqrt{x - 1}} = \frac{2}{3}\cdot\frac{3x}{2\sqrt{x - 1}} = \frac{x}{\sqrt{x - 1}}$$
>
> > [!success] Answer
> > (a) $y' = \dfrac{5x^3 + 2}{2\sqrt{1+x^3}}$, so $y'(2) = \boxed{7}$  
> > (b) $\boxed{\dfrac{x}{\sqrt{x - 1}}}$

> [!example] Worked Example 6. Quotient rule and algebraic simplification
> Differentiate:  
> (a) $y = \dfrac{x + 5}{x^2 - 1}$ *(DAY 10 Lecture #3)*;  
> (b) $y = \dfrac{x^2}{x + 1}$ *(DAY 10 Take-Home #19, #87)*;  
> (c) $y = \dfrac{(x + 1)^3}{x}$ *(DAY 10 Take-Home #38)*.
>
> **Basis.** Apply $\left(\dfrac{u}{v}\right)' = \dfrac{v u' - u v'}{v^2}$; match the algebraic form asked by the problem options.
>
> **(a) $u = x + 5$, $v = x^2 - 1$:**
> $$\frac{dy}{dx} = \frac{(x^2 - 1)(1) - (x + 5)(2x)}{(x^2 - 1)^2} = \frac{x^2 - 1 - 2x^2 - 10x}{(x^2 - 1)^2} = \frac{-x^2 - 10x - 1}{(x^2 - 1)^2}$$
> (Note: DAY 10 Take-Home #83 prints $(x^2-1)^2$ in the stem's denominator while giving this Lecture #3 expression as option A; differentiating $\frac{x+5}{(x^2-1)^2}$ directly yields $\frac{-3x^2 - 20x - 1}{(x^2-1)^3}$.)[^th83-typo]
>
> **(b) $u = x^2$, $v = x + 1$:**
> $$\frac{dy}{dx} = \frac{(x + 1)(2x) - x^2(1)}{(x + 1)^2} = \frac{2x^2 + 2x - x^2}{(x + 1)^2} = \frac{x^2 + 2x}{(x + 1)^2}$$
>
> **(c) $u = (x+1)^3$, $v = x$:**
> $$\frac{dy}{dx} = \frac{x\cdot 3(x + 1)^2 - (x + 1)^3(1)}{x^2} = \frac{3(x + 1)^2}{x} - \frac{(x + 1)^3}{x^2}$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{-x^2 - 10x - 1}{(x^2 - 1)^2}}$  
> > (b) $\boxed{\dfrac{x^2 + 2x}{(x + 1)^2}}$  
> > (c) $\boxed{\dfrac{3(x + 1)^2}{x} - \dfrac{(x + 1)^3}{x^2}}$

---

## 3. Chain rule, implicit differentiation, and logarithmic differentiation

### 3.1 The chain rule and inverse-function reciprocal

> [!info] Chain rule
> If $y = f(u)$ is differentiable at $u = g(x)$ and $g$ is differentiable at $x$, then the composite $y = f(g(x))$ is differentiable at $x$ with:
> $$\frac{dy}{dx} = \frac{dy}{du}\cdot\frac{du}{dx} = f'(g(x))\,g'(x)$$
>
> **Inverse-function rule:** if $y = f(x)$ has a differentiable inverse $x = f^{-1}(y)$ with $dx/dy \neq 0$, then:
> $$\frac{dy}{dx} = \frac{1}{\dfrac{dx}{dy}}$$
>
> **Generalized power and square-root rules** *(Capote & Mandawe p. 165, Section I.8–9, I.12–13)*:
> $$\frac{d}{dx}(u^n) = n u^{n-1}\frac{du}{dx}, \qquad \frac{d}{dx}\left(\sqrt{u}\right) = \frac{\dfrac{du}{dx}}{2\sqrt{u}}$$

Think of the chain rule as peeling layers from outside to inside: differentiate the outer function at the unchanged inner argument, then multiply by the derivative of the inner expression. For three nested layers $f(g(h(x)))$, multiply three derivatives in sequence: $\dfrac{dy}{dx} = \dfrac{dy}{du}\cdot\dfrac{du}{dw}\cdot\dfrac{dw}{dx}$.

> [!example] Worked Example 7. Chain rule on single and nested compositions
> Differentiate:  
> (a) $y = (t^2 + 2)^2$ where $t = x^{1/2}$ *(DAY 10 Take-Home #1, #51)*;  
> (b) $f(x) = \sqrt{2x^2 + 4x + 1}$ *(DAY 10 Lecture #2)*;  
> (c) $y = \sqrt{ax^2 + b}$ *(DAY 10 Take-Home #58)*;  
> (d) $f(x) = \left[x^3 - (x - 1)^3\right]^3$ *(DAY 10 Take-Home #92)*.
>
> **Basis.** Multiply outer derivative by inner derivative; factor common constants where board options simplify.
>
> **(a) Linked chain:**
> $$\frac{dy}{dt} = 2(t^2 + 2)(2t) = 4t(t^2 + 2), \qquad \frac{dt}{dx} = \frac{1}{2}x^{-1/2} = \frac{1}{2t}$$
> $$\frac{dy}{dx} = \frac{dy}{dt}\cdot\frac{dt}{dx} = 4t(t^2 + 2)\cdot\frac{1}{2t} = 2(t^2 + 2) = 2(x + 2)$$
> (Equivalently, substituting $t^2 = x$ first gives $y = (x + 2)^2$, whose derivative is immediately $2(x + 2)$.)
>
> **(b) Square-root chain:**
> $$f'(x) = \frac{4x + 4}{2\sqrt{2x^2 + 4x + 1}} = \frac{2x + 2}{\sqrt{2x^2 + 4x + 1}}$$
>
> **(c) Constant parameters $a, b$:**
> $$\frac{dy}{dx} = \frac{2ax}{2\sqrt{ax^2 + b}} = \frac{ax}{\sqrt{ax^2 + b}}$$
> (Printed options sometimes misprint the denominator exponent as $-1/2$ instead of $+1/2$.)[^th58-exp]
>
> **(d) Nested power of a difference of cubes:**
> $$f'(x) = 3\left[x^3 - (x - 1)^3\right]^2 \cdot \frac{d}{dx}\left[x^3 - (x - 1)^3\right]$$
> $$f'(x) = 3\left[x^3 - (x - 1)^3\right]^2 \cdot \left[3x^2 - 3(x - 1)^2\right] = 9\left[x^3 - (x - 1)^3\right]^2\left[x^2 - (x - 1)^2\right]$$
>
> > [!success] Answer
> > (a) $\boxed{2(x + 2)}$  
> > (b) $\boxed{\dfrac{2x + 2}{\sqrt{2x^2 + 4x + 1}}}$  
> > (c) $\boxed{\dfrac{ax}{\sqrt{ax^2 + b}}}$  
> > (d) $\boxed{9\left[x^3 - (x - 1)^3\right]^2\left[x^2 - (x - 1)^2\right]}$

### 3.2 Implicit differentiation

When a curve is given by an equation $F(x, y) = 0$ that cannot be solved cleanly for $y$ in terms of $x$ (such as $x^2 + y^2 = 25$ or $x^2 y - e^{2x} = \sin y$), **implicit differentiation** finds $dy/dx$ directly:

1. Treat $y$ as a differentiable function $y(x)$ and differentiate both sides with respect to $x$.
2. By the chain rule, any function of $y$ picks up a factor $y' = \dfrac{dy}{dx}$ (for example, $\dfrac{d}{dx}(y^2) = 2y\,y'$, and $\dfrac{d}{dx}(x^2 y) = x^2 y' + 2xy$).
3. Group all terms containing $y'$ on one side, factor out $y'$, and divide.

![[c1-2-04-implicit-circle-tangent.png|480]]
*On the circle $x^2 + y^2 = 25$, implicit differentiation gives $dy/dx = -x/y$ for both branches at once: $-3/4$ at $(3, 4)$ and $+3/4$ at $(3, -4)$, with vertical tangents where $y = 0$.*

> [!tip] Quick fact
> - If a problem asks only for the numerical slope at $(x_1, y_1)$, substitute $(x_1, y_1)$ **immediately after differentiating** instead of solving symbolically for $y'$ first.
> - Before evaluating at a point, check that $(x_1, y_1)$ actually satisfies the curve equation; board stems occasionally contain misprinted coordinates or equations.

> [!example] Worked Example 8. Implicit differentiation
> **(a)** Find the slope of $x^2 + y^2 = 25$ at $(3, 4)$ *(DAY 10 Lecture #22)*.  
> **(b)** Find $\dfrac{dy}{dx}$ for $x^2 y - e^{2x} = \sin y$ *(DAY 10 Lecture #10, Take-Home #47)*.  
> **(c)** Find the slope of $x^2 y = 8$ at $(2, 2)$ *(DAY 10 Take-Home #71)*.
>
> **Basis.** Differentiate term by term with respect to $x$; apply the product and chain rules to every $y$-term.
>
> **(a) Circle at $(3, 4)$:**
> $$2x + 2y\frac{dy}{dx} = 0 \implies \frac{dy}{dx} = -\frac{x}{y}$$
> At $(3, 4)$: $\dfrac{dy}{dx} = -\dfrac{3}{4}$.
>
> **(b) Mixed exponential and trigonometric relation:**
> $$\left(x^2\frac{dy}{dx} + 2xy\right) - 2e^{2x} = \cos y\,\frac{dy}{dx}$$
> Collect $dy/dx$ terms on the left:
> $$\left(x^2 - \cos y\right)\frac{dy}{dx} = 2e^{2x} - 2xy$$
> $$\frac{dy}{dx} = \frac{2e^{2x} - 2xy}{x^2 - \cos y}$$
>
> **(c) $x^2 y = 8$ at $(2, 2)$:**
> $$x^2\frac{dy}{dx} + 2xy = 0 \implies \left.4\frac{dy}{dx} + 2(2)(2)\right|_{(2,2)} = 0 \implies \frac{dy}{dx} = -2$$
>
> > [!success] Answer
> > (a) $\boxed{-3/4}$  
> > (b) $\boxed{\dfrac{2e^{2x} - 2xy}{x^2 - \cos y}}$  
> > (c) $\boxed{-2}$

### 3.3 Logarithmic differentiation and variable exponents ($u^v$)

When both the base $u(x)$ and the exponent $v(x)$ depend on $x$ (such as $x^x$ or $(xy)^x$), neither the power rule (which requires a constant exponent) nor the exponential rule (which requires a constant base) applies alone.

> [!info] Variable-exponent rule and logarithmic differentiation
> For $u(x) > 0$ and differentiable functions $u, v$:
> $$\frac{d}{dx}\left(u^v\right) = v u^{v-1}\frac{du}{dx} + u^v \ln u\,\frac{dv}{dx}$$
> *(Capote & Mandawe p. 168, Section VI.1)*
>
> **Logarithmic differentiation method** (works for $u^v$ and for heavy products, quotients, and roots):
> 1. Take the natural logarithm of both sides: $\ln y = v\ln u$.
> 2. Expand products into sums and powers into multipliers using $\ln(AB) = \ln A + \ln B$ and $\ln(A^p) = p\ln A$.
> 3. Differentiate implicitly: $\dfrac{1}{y}\dfrac{dy}{dx} = \cdots$, then multiply through by $y$.

Notice why the $u^v$ formula has two terms: the first term $v u^{v-1} u'$ differentiates as if $v$ were constant (power rule), and the second term $u^v \ln u \, v'$ differentiates as if $u$ were constant (exponential rule). Taking $\ln$ of both sides avoids memorizing the combined formula and prevents dropping either term.

> [!example] Worked Example 9. Variable exponents and logarithmic differentiation
> Find $\dfrac{dy}{dx}$ for:  
> (a) $(xy)^x = e$ *(DAY 10 Lecture #6, Take-Home #69)*;  
> (b) $y = (2x)^x$ *(DAY 10 Take-Home #26)*.
>
> **Basis.** Take natural logarithms on both sides before differentiating so the variable exponent $x$ comes down as a multiplier.
>
> **(a) Implicit variable exponent $(xy)^x = e$:**
> Take $\ln$ of both sides ($\ln e = 1$):
> $$x\ln(xy) = 1 \implies x(\ln x + \ln y) = 1$$
> Differentiate with respect to $x$:
> $$1\cdot(\ln x + \ln y) + x\left(\frac{1}{x} + \frac{1}{y}\frac{dy}{dx}\right) = 0$$
> $$\ln(xy) + 1 + \frac{x}{y}\frac{dy}{dx} = 0 \implies \frac{x}{y}\frac{dy}{dx} = -\left(1 + \ln(xy)\right)$$
> $$\frac{dy}{dx} = -\frac{y\left(1 + \ln(xy)\right)}{x}$$
> (Note: using $x\ln(xy) = 1$, this can also be written $-y(1 + 1/x)/x$.)
>
> **(b) Explicit variable exponent $y = (2x)^x$ ($x > 0$):**
> $$\ln y = x\ln(2x)$$
> Differentiate implicitly with respect to $x$:
> $$\frac{1}{y}\frac{dy}{dx} = 1\cdot\ln(2x) + x\cdot\frac{2}{2x} = \ln(2x) + 1$$
> $$\frac{dy}{dx} = y(1 + \ln 2x) = (2x)^x(1 + \ln 2x)$$
>
> > [!success] Answer
> > (a) $\boxed{-\dfrac{y\left(1 + \ln(xy)\right)}{x}}$  
> > (b) $\boxed{(2x)^x(1 + \ln 2x)}$

---

## 4. Transcendental derivatives

### 4.1 Trigonometric functions

All calculus derivative formulas for trigonometric functions require the angle $u$ to be measured in **radians**, because the underlying proof uses $\lim_{h \to 0}\dfrac{\sin h}{h} = 1$ from [[M1B.1 Limits and Continuity]]. If $x$ were in degrees, every derivative would carry an extra factor of $\pi/180$.

> [!info] Derivatives of trigonometric functions
> For any differentiable function $u(x)$ measured in radians *(Capote & Mandawe p. 166, Section II)*:
>
> | Function | Derivative | Co-function / sign note |
> |---|---|---|
> | $\dfrac{d}{dx}(\sin u)$ | $\cos u\,\dfrac{du}{dx}$ | positive |
> | $\dfrac{d}{dx}(\cos u)$ | $-\sin u\,\dfrac{du}{dx}$ | negative (co-function) |
> | $\dfrac{d}{dx}(\tan u)$ | $\sec^2 u\,\dfrac{du}{dx}$ | positive |
> | $\dfrac{d}{dx}(\cot u)$ | $-\csc^2 u\,\dfrac{du}{dx}$ | negative (co-function) |
> | $\dfrac{d}{dx}(\sec u)$ | $\sec u\tan u\,\dfrac{du}{dx}$ | positive |
> | $\dfrac{d}{dx}(\csc u)$ | $-\csc u\cot u\,\dfrac{du}{dx}$ | negative (co-function) |

Every "co-" function ($\cos$, $\cot$, $\csc$) carries a **minus sign**; the other three ($\sin$, $\tan$, $\sec$) are positive.

![[c1-2-05-trig-and-exp-derivatives.png|560]]
*Left: $\cos x$ matches the slope of $\sin x$ at every $x$ when $x$ is in radians ($1$ at $x=0$, $0$ at $x=\pi/2$). Right: for $y = e^x$, the tangent slope equals the $y$-coordinate at every point.*

> [!example] Worked Example 10. Trigonometric derivatives with products, quotients, and chains
> Differentiate:  
> (a) $y = e^x \cos(x^2)$ *(DAY 10 Lecture #4, Take-Home #3, #13)*;  
> (b) $y = \sec(x^2 + 2)$ *(DAY 10 Take-Home #14, #25)*;  
> (c) $y = \dfrac{\sin x}{1 - 2\cos x}$ *(DAY 10 Take-Home #44)*;  
> (d) $y = \dfrac{1}{7}\sin^7 x - \dfrac{1}{9}\sin^9 x$ *(DAY 10 Take-Home #20)*.
>
> **Basis.** Apply product, quotient, and chain rules; in (c) use $\cos^2 x + \sin^2 x = 1$ to simplify the numerator.
>
> **(a) Product of $e^x$ and $\cos(x^2)$:**
> $$\frac{dy}{dx} = e^x\left(-\sin(x^2)\cdot 2x\right) + \cos(x^2)\,e^x = e^x\left(\cos x^2 - 2x\sin x^2\right)$$
>
> **(b) Chain rule on secant:**
> $$\frac{dy}{dx} = \sec(x^2 + 2)\tan(x^2 + 2)\cdot 2x = 2x\sec(x^2 + 2)\tan(x^2 + 2)$$
>
> **(c) Quotient rule + Pythagorean identity:**
> $$\frac{dy}{dx} = \frac{(1 - 2\cos x)(\cos x) - \sin x\,(2\sin x)}{(1 - 2\cos x)^2} = \frac{\cos x - 2(\cos^2 x + \sin^2 x)}{(1 - 2\cos x)^2} = \frac{\cos x - 2}{(1 - 2\cos x)^2}$$
>
> **(d) Factor and substitute $1 - \sin^2 x = \cos^2 x$:**
> $$\frac{dy}{dx} = \sin^6 x\cos x - \sin^8 x\cos x = \sin^6 x\cos x\left(1 - \sin^2 x\right) = \sin^6 x\cos^3 x$$
>
> > [!success] Answer
> > (a) $\boxed{e^x(\cos x^2 - 2x\sin x^2)}$  
> > (b) $\boxed{2x\sec(x^2 + 2)\tan(x^2 + 2)}$  
> > (c) $\boxed{\dfrac{\cos x - 2}{(1 - 2\cos x)^2}}$  
> > (d) $\boxed{\sin^6 x\cos^3 x}$

### 4.2 Exponential and logarithmic functions

> [!info] Exponential and logarithmic derivatives
> For $a > 0$, $a \neq 1$, and differentiable $u(x)$ *(Capote & Mandawe p. 168, Sections IV–V)*:
>
> | Function | Derivative | Notes |
> |---|---|---|
> | $\dfrac{d}{dx}(e^u)$ | $e^u\dfrac{du}{dx}$ | Natural exponential ($a = e$, $\ln e = 1$) |
> | $\dfrac{d}{dx}(a^u)$ | $a^u \ln a\,\dfrac{du}{dx}$ | General base $a > 0$ |
> | $\dfrac{d}{dx}(\ln u)$ | $\dfrac{1}{u}\dfrac{du}{dx}$ | Natural logarithm ($u > 0$, or $u \neq 0$ for $\ln\|u\|$) |
> | $\dfrac{d}{dx}(\log_a u)$ | $\dfrac{1}{u\ln a}\dfrac{du}{dx} = \dfrac{\log_a e}{u}\dfrac{du}{dx}$ | Base-$a$ logarithm |
> | $\dfrac{d}{dx}(\log_{10} u)$ | $\dfrac{\log_{10} e}{u}\dfrac{du}{dx} = \dfrac{M}{u}\dfrac{du}{dx}$ | $M = \log_{10} e = \dfrac{1}{\ln 10} \approx 0.43429$ |

Note the conversion identity $\log_a e = \dfrac{1}{\ln a}$, so Capote & Mandawe's $\dfrac{\log_a e}{u}u'$ is identical to the modern textbook form $\dfrac{1}{u\ln a}u'$. Whenever an expression contains $\ln(A B^p / C^q)$ or $e^{\ln f(x)}$, simplify with logarithm rules **before** differentiating.

> [!example] Worked Example 11. Logarithmic and exponential derivatives
> Differentiate:  
> (a) $y = x\ln x - x$ *(DAY 10 Take-Home #4, #18)*;  
> (b) $y = \ln(\cos x)$ *(DAY 10 Take-Home #36, #85)*;  
> (c) $y = \log_{10}(x^2 + 1)^2$ *(DAY 10 Take-Home #72)*;  
> (d) $y = \left(e^{\ln x}\right)^2$ *(DAY 10 Take-Home #73)*.
>
> **Basis.** Use $\frac{d}{dx}\ln u = \frac{u'}{u}$ and simplify logs/exponentials first where possible.
>
> **(a) Product rule on $x\ln x$:**
> $$\frac{dy}{dx} = \left(x\cdot\frac{1}{x} + \ln x\right) - 1 = 1 + \ln x - 1 = \ln x$$
>
> **(b) Chain rule on $\ln(\cos x)$:**
> $$\frac{dy}{dx} = \frac{-\sin x}{\cos x} = -\tan x$$
>
> **(c) Bring the exponent $2$ forward first: $y = 2\log_{10}(x^2 + 1)$:**
> $$\frac{dy}{dx} = 2\cdot\frac{\log_{10} e}{x^2 + 1}\cdot 2x = \frac{4x\log_{10} e}{x^2 + 1} = \frac{4x}{(x^2 + 1)\ln 10}$$
>
> **(d) Simplify $e^{\ln x} = x$ ($x > 0$) before differentiating:**
> $$y = x^2 \implies \frac{dy}{dx} = 2x$$
>
> > [!success] Answer
> > (a) $\boxed{\ln x}$  
> > (b) $\boxed{-\tan x}$  
> > (c) $\boxed{\dfrac{4x\log_{10} e}{x^2 + 1}}$  
> > (d) $\boxed{2x}$

### 4.3 Inverse trigonometric functions

Trigonometric functions are periodic, so inverting them requires restricting their domains. Differentiating $y = \arcsin u$ implicitly via $\sin y = u$ gives $\cos y\,y' = u'$, where $\cos y = +\sqrt{1 - u^2}$ on the principal range $[-\pi/2, \pi/2]$.

> [!info] Derivatives of inverse trigonometric functions
> For differentiable $u(x)$ within the interior of each inverse domain:
>
> | Function | Modern textbook formula | Domain condition |
> |---|---|---|
> | $\dfrac{d}{dx}(\arcsin u)$ | $\dfrac{1}{\sqrt{1 - u^2}}\dfrac{du}{dx}$ | $\lvert u \rvert < 1$ |
> | $\dfrac{d}{dx}(\arccos u)$ | $-\dfrac{1}{\sqrt{1 - u^2}}\dfrac{du}{dx}$ | $\lvert u \rvert < 1$ |
> | $\dfrac{d}{dx}(\arctan u)$ | $\dfrac{1}{1 + u^2}\dfrac{du}{dx}$ | all real $u$ |
> | $\dfrac{d}{dx}(\operatorname{arccot} u)$ | $-\dfrac{1}{1 + u^2}\dfrac{du}{dx}$ | all real $u$ |
> | $\dfrac{d}{dx}(\operatorname{arcsec} u)$ | $\dfrac{1}{\lvert u\rvert\sqrt{u^2 - 1}}\dfrac{du}{dx}$ | $\lvert u \rvert > 1$ |
> | $\dfrac{d}{dx}(\operatorname{arccsc} u)$ | $-\dfrac{1}{\lvert u\rvert\sqrt{u^2 - 1}}\dfrac{du}{dx}$ | $\lvert u \rvert > 1$ |

> [!warning] Sign convention on $\operatorname{arcsec} u$ and $\operatorname{arccsc} u$
> Capote & Mandawe (p. 167, Section III.5–6) writes $u\sqrt{u^2 - 1}$ without absolute value bars. On the standard principal branch $\operatorname{arcsec} u \in [0, \pi/2) \cup (\pi/2, \pi]$, $\operatorname{arcsec} u$ is strictly increasing on both $(-\infty, -1)$ and $(1, \infty)$, so its derivative is positive everywhere; this requires $\lvert u \rvert\sqrt{u^2 - 1}$ in the denominator.[^arcsec-abs]

> [!example] Worked Example 12. Inverse trigonometric and hyperbolic derivatives
> Evaluate or differentiate:  
> (a) $y = \arctan(\ln x)$ at $x = 2/e$ *(DAY 10 Lecture #5)* and at $x = 1/e$ *(DAY 10 Take-Home #50, #76)*;  
> (b) $y = \arccos(4x)$ *(DAY 10 Take-Home #37, #86)*;  
> (c) $y = \arcsin(\cos x)$ on $(0, \pi)$ *(DAY 10 Take-Home #66)*;  
> (d) $y = \sinh^{-1}(2x)$ and $y = \cosh(3x^2)$ *(board-format hyperbolic practice)*.
>
> **Basis.** Apply the chain rule with the inverse trig and hyperbolic formulas; track signs carefully in (c).
>
> **(a) $\arctan(\ln x)$:**
> $$\frac{dy}{dx} = \frac{1}{1 + (\ln x)^2}\cdot\frac{1}{x} = \frac{1}{x\left[1 + (\ln x)^2\right]}$$
> At $x = 2/e$, $\ln(2/e) = \ln 2 - 1 \approx -0.30685$:
> $$y'(2/e) = \frac{e}{2\left[1 + (\ln 2 - 1)^2\right]} = \frac{2.71828}{2(1 + 0.09416)} \approx 1.242 \approx 1.24$$
> At $x = 1/e$, $\ln(1/e) = -1$:
> $$y'(1/e) = \frac{e}{1\cdot(1 + (-1)^2)} = \frac{e}{2} \approx 1.359 \approx 1.36$$
>
> **(b) $\arccos(4x)$:**
> $$\frac{dy}{dx} = -\frac{4}{\sqrt{1 - (4x)^2}} = -\frac{4}{\sqrt{1 - 16x^2}}$$
>
> **(c) $\arcsin(\cos x)$:**
> $$\frac{dy}{dx} = \frac{-\sin x}{\sqrt{1 - \cos^2 x}} = \frac{-\sin x}{\lvert\sin x\rvert}$$
> On $(0, \pi)$, $\sin x > 0$, so $\lvert\sin x\rvert = \sin x$ and $y' = -1$ (indeed, $\arcsin(\cos x) = \frac{\pi}{2} - x$ on $[0, \pi]$). On $(\pi, 2\pi)$, $\sin x < 0$, so $y' = +1$.
>
> **(d) Hyperbolic and inverse hyperbolic:**
> $$\frac{d}{dx}\sinh^{-1}(2x) = \frac{2}{\sqrt{1 + (2x)^2}} = \frac{2}{\sqrt{1 + 4x^2}}$$
> $$\frac{d}{dx}\cosh(3x^2) = \sinh(3x^2)\cdot 6x = 6x\sinh(3x^2)$$
>
> > [!success] Answer
> > (a) $\boxed{1.24}$ at $x = 2/e$; $\boxed{e/2 \approx 1.36}$ at $x = 1/e$  
> > (b) $\boxed{-\dfrac{4}{\sqrt{1 - 16x^2}}}$  
> > (c) $\boxed{-1}$ on $(0, \pi)$ (more generally $-\operatorname{sgn}(\sin x)$)  
> > (d) $\boxed{\dfrac{2}{\sqrt{1 + 4x^2}}}$ and $\boxed{6x\sinh(3x^2)}$

### 4.4 Hyperbolic and inverse hyperbolic functions

Hyperbolic functions are defined from exponentials: $\sinh x = \dfrac{e^x - e^{-x}}{2}$ and $\cosh x = \dfrac{e^x + e^{-x}}{2}$, with $\tanh x = \dfrac{\sinh x}{\cosh x}$, $\coth x = \dfrac{1}{\tanh x}$, $\operatorname{sech} x = \dfrac{1}{\cosh x}$, and $\operatorname{csch} x = \dfrac{1}{\sinh x}$. Unlike circular trig functions, $\cosh^2 x - \sinh^2 x = 1$, and **neither $\sinh u$ nor $\cosh u$ flips sign when differentiated**.

> [!info] Derivatives of hyperbolic and inverse hyperbolic functions
> For differentiable $u(x)$ *(Capote & Mandawe pp. 169–170, Sections VII–VIII)*:
>
> | Hyperbolic | Derivative | Inverse hyperbolic | Derivative (principal branch) |
> |---|---|---|---|
> | $\dfrac{d}{dx}(\sinh u)$ | $\cosh u\,\dfrac{du}{dx}$ | $\dfrac{d}{dx}(\sinh^{-1} u)$ | $\dfrac{1}{\sqrt{1 + u^2}}\dfrac{du}{dx}$ |
> | $\dfrac{d}{dx}(\cosh u)$ | $\sinh u\,\dfrac{du}{dx}$ | $\dfrac{d}{dx}(\cosh^{-1} u)$ | $\dfrac{1}{\sqrt{u^2 - 1}}\dfrac{du}{dx} \quad (u > 1)$ |
> | $\dfrac{d}{dx}(\tanh u)$ | $\operatorname{sech}^2 u\,\dfrac{du}{dx}$ | $\dfrac{d}{dx}(\tanh^{-1} u)$ | $\dfrac{1}{1 - u^2}\dfrac{du}{dx} \quad (\lvert u \rvert < 1)$ |
> | $\dfrac{d}{dx}(\coth u)$ | $-\operatorname{csch}^2 u\,\dfrac{du}{dx}$ | $\dfrac{d}{dx}(\coth^{-1} u)$ | $\dfrac{1}{1 - u^2}\dfrac{du}{dx} \quad (\lvert u \rvert > 1)$ |
> | $\dfrac{d}{dx}(\operatorname{sech} u)$ | $-\operatorname{sech} u\tanh u\,\dfrac{du}{dx}$ | $\dfrac{d}{dx}(\operatorname{sech}^{-1} u)$ | $-\dfrac{1}{u\sqrt{1 - u^2}}\dfrac{du}{dx} \quad (0 < u < 1)$ |
> | $\dfrac{d}{dx}(\operatorname{csch} u)$ | $-\operatorname{csch} u\coth u\,\dfrac{du}{dx}$ | $\dfrac{d}{dx}(\operatorname{csch}^{-1} u)$ | $-\dfrac{1}{\lvert u\rvert\sqrt{1 + u^2}}\dfrac{du}{dx} \quad (u \neq 0)$ |

Notice that $\tanh^{-1} u$ and $\coth^{-1} u$ share the exact same algebraic derivative $\dfrac{1}{1 - u^2}$, separated only by their domains ($\lvert u \rvert < 1$ vs. $\lvert u \rvert > 1$). For $\cosh^{-1} u$ and $\operatorname{sech}^{-1} u$, Capote & Mandawe prints $\pm$ to cover both positive and negative values of the inverse relation, using the principal branch ($+$ for $\cosh^{-1} u > 0$, $-$ for $\operatorname{sech}^{-1} u > 0$) by default; for $\operatorname{csch}^{-1} u$, Capote & Mandawe omits the absolute value bars around $u$.[^hyp-branch]

---

## 5. Parametric differentiation, higher-order derivatives, and Leibniz's formula

### 5.1 Parametric first and second derivatives

> [!info] Parametric derivatives
> When a plane curve is defined parametrically by $x = g(t)$ and $y = f(t)$ with differentiable components and $dx/dt \neq 0$:
> $$\frac{dy}{dx} = \frac{\dfrac{dy}{dt}}{\dfrac{dx}{dt}} = \frac{f'(t)}{g'(t)}$$
> *(Capote & Mandawe p. 171, Section IX; corrected for printed variable typo)*[^param-typo]
>
> For the **second derivative**, apply the chain rule again with respect to $t$:
> $$\frac{d^2y}{dx^2} = \frac{d}{dx}\left(\frac{dy}{dx}\right) = \frac{\dfrac{d}{dt}\left(\dfrac{dy}{dx}\right)}{\dfrac{dx}{dt}} = \frac{x'(t)y''(t) - y'(t)x''(t)}{\left[x'(t)\right]^3}$$

**Do not divide second derivatives directly:** $\dfrac{d^2y}{dx^2} \neq \dfrac{d^2y/dt^2}{d^2x/dt^2}$. Because $d/dx = (1/\dot{x})\,d/dt$, you must differentiate $dy/dx$ with respect to $t$ and divide once more by $dx/dt$.

![[c1-2-06-parametric-curve-derivatives.png|520]]
*Parametric curve $x = 4 - t^2$, $y = t^2 + 4t$: horizontal tangent at $t = -2$ ($\dot{y} = 0$), vertical tangent at $t = 0$ ($\dot{x} = 0$), and tangent slope $dy/dx = -3$ with downward concavity $d^2y/dx^2 = -1$ at $t = 1$.*

> [!example] Worked Example 13. Parametric first and second derivatives
> **(a)** Find $\dfrac{dy}{dx}$ for $x = 2t^2 - t$, $y = t^3 - 2t + 1$ *(DAY 10 Lecture #11)*.  
> **(b)** Find the slope of the line $x = 4t + 6$, $y = t - 1$ *(DAY 10 Take-Home #63)*.  
> **(c)** Given $x = 4 - t^2$ and $y = t^2 + 4t$, find $\dfrac{d^2y}{dx^2}$ *(board problem)*.
>
> **Basis.** Compute $\dot{x} = dx/dt$ and $\dot{y} = dy/dt$; for the second derivative differentiate $dy/dx$ with respect to $t$ and divide by $\dot{x}$.
>
> **(a) First derivative:**
> $$\frac{dx}{dt} = 4t - 1, \qquad \frac{dy}{dt} = 3t^2 - 2 \implies \frac{dy}{dx} = \frac{3t^2 - 2}{4t - 1}$$
>
> **(b) Parametric line:**
> $$\frac{dx}{dt} = 4, \qquad \frac{dy}{dt} = 1 \implies \frac{dy}{dx} = \frac{1}{4}$$
>
> **(c) Parametric second derivative:**
> $$\frac{dx}{dt} = -2t, \qquad \frac{dy}{dt} = 2t + 4$$
> $$\frac{dy}{dx} = \frac{2t + 4}{-2t} = -1 - \frac{2}{t}$$
> Differentiate $\dfrac{dy}{dx}$ with respect to $t$, then divide by $\dfrac{dx}{dt} = -2t$:
> $$\frac{d}{dt}\left(-1 - 2t^{-1}\right) = \frac{2}{t^2}$$
> $$\frac{d^2y}{dx^2} = \frac{2/t^2}{-2t} = -\frac{1}{t^3}$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{3t^2 - 2}{4t - 1}}$  
> > (b) $\boxed{\dfrac{1}{4}}$  
> > (c) $\boxed{-\dfrac{1}{t^3}}$

### 5.2 Higher-order derivatives

Differentiating $y' = dy/dx$ again with respect to $x$ produces the second derivative $y'' = \dfrac{d^2y}{dx^2}$, differentiating again produces $y''' = \dfrac{d^3y}{dx^3}$, and repeating $n$ times gives the **$n$-th derivative** $y^{(n)} = \dfrac{d^ny}{dx^n} = D^n y$ *(Capote & Mandawe p. 171, Section IX.1–3)*.

For **implicit** second derivatives $y''$: differentiate once to find $y'$ in terms of $x$ and $y$, differentiate a second time using the chain rule on every $y$ (which brings in $y'$ again), substitute the expression for $y'$, and substitute the original curve equation $F(x, y) = 0$ to simplify the numerator.

> [!example] Worked Example 14. Explicit and implicit second derivatives
> Find $\dfrac{d^2y}{dx^2}$ for:  
> (a) $y = x\sqrt{1 + x^2}$ *(DAY 10 Lecture #13)*;  
> (b) $y = x\cos x$, and evaluate at $x = 5\text{ rad}$ *(DAY 10 Lecture #14, Take-Home #48)*;  
> (c) $4x^2 + 8y^2 = 36$ by implicit differentiation *(DAY 10 Take-Home #88)*;  
> (d) $y = \ln(x^x)$ *(DAY 10 Take-Home #78)*.
>
> **Basis.** Differentiate twice; in (c) substitute $y'$ and $4x^2 + 8y^2 = 36$ to eliminate $x$.
>
> **(a) $y = x(1 + x^2)^{1/2}$:**
> $$y' = x\cdot\frac{x}{\sqrt{1 + x^2}} + \sqrt{1 + x^2} = \frac{2x^2 + 1}{(1 + x^2)^{1/2}}$$
> Differentiate with the quotient rule:
> $$y'' = \frac{(1 + x^2)^{1/2}(4x) - (2x^2 + 1)\cdot\dfrac{x}{(1 + x^2)^{1/2}}}{1 + x^2} = \frac{4x(1 + x^2) - x(2x^2 + 1)}{(1 + x^2)^{3/2}} = \frac{x(2x^2 + 3)}{(1 + x^2)^{3/2}}$$
>
> **(b) $y = x\cos x$:**
> $$y' = -x\sin x + \cos x$$
> $$y'' = (-x\cos x - \sin x) - \sin x = -x\cos x - 2\sin x$$
> Evaluate at $x = 5\text{ rad}$ ($\cos 5 = 0.28366$, $\sin 5 = -0.95892$):
> $$y''(5) = -5(0.28366) - 2(-0.95892) = -1.4183 + 1.9178 = 0.4995 \approx 0.50$$
>
> **(c) Implicit ellipse $4x^2 + 8y^2 = 36$ (divide by $4$: $x^2 + 2y^2 = 9$):**
> $$2x + 4y\,y' = 0 \implies y' = -\frac{x}{2y}$$
> Differentiate $y' = -\dfrac{x}{2y}$ using the quotient rule:
> $$y'' = -\frac{y(1) - x\,y'}{2y^2} = -\frac{y - x\left(-\dfrac{x}{2y}\right)}{2y^2} = -\frac{2y^2 + x^2}{4y^3}$$
> Since $x^2 + 2y^2 = 9$:
> $$y'' = -\frac{9}{4y^3}$$
>
> **(d) Simplify $y = \ln(x^x) = x\ln x$ ($x > 0$):**
> $$y' = x\cdot\frac{1}{x} + \ln x = 1 + \ln x \implies y'' = \frac{1}{x}$$
>
> > [!success] Answer
> > (a) $\boxed{\dfrac{x(2x^2 + 3)}{(1 + x^2)^{3/2}}}$  
> > (b) $y'' = \boxed{-x\cos x - 2\sin x}$; at $x = 5\text{ rad}$, $y''(5) \approx \boxed{0.50}$  
> > (c) $\boxed{-\dfrac{9}{4y^3}}$  
> > (d) $\boxed{\dfrac{1}{x}}$

### 5.3 $n$-th derivative formulas and Leibniz's formula

Board problems regularly ask for the 10th, 60th, or 65th derivative of a structured function. Never compute 60 derivatives one by one; either match a closed-form $n$-th derivative pattern or apply **Leibniz's formula** to a product whose polynomial factor vanishes after a few steps.

> [!tip] Quick fact: standard $n$-th derivative formulas
> For a positive integer $n$:
> - $\dfrac{d^n}{dx^n}(x^n) = n!$ *(Capote & Mandawe p. 172)*; for a monomial $x^k$, $\dfrac{d^n}{dx^n}(x^k) = \dfrac{k!}{(k-n)!}x^{k-n}$ if $n \le k$, and **$0$** if $n > k$.
> - $\dfrac{d^n}{dx^n}(e^{ax}) = a^n e^{ax}$, and $\dfrac{d^n}{dx^n}(xe^x) = (x + n)e^x$ *(Capote & Mandawe p. 172)*.
> - $\dfrac{d^n}{dx^n}(\sin ax) = a^n \sin\left(ax + \dfrac{n\pi}{2}\right)$, and $\dfrac{d^n}{dx^n}(\cos ax) = a^n \cos\left(ax + \dfrac{n\pi}{2}\right)$ (derivatives cycle every 4 orders).
> - $\dfrac{d^n}{dx^n}(\ln x) = (-1)^{n-1}\dfrac{(n - 1)!}{x^n}$.

> [!info] Leibniz's formula for the $n$-th derivative of a product
> If $u$ and $v$ are $n$-times differentiable functions of $x$, the $n$-th derivative of $uv$ mirrors the binomial expansion *(Capote & Mandawe p. 171, Section IX.4)*:
> $$(uv)^{(n)} = D^n(uv) = \sum_{k=0}^{n} \binom{n}{k} u^{(n-k)} v^{(k)} = u^{(n)}v + \binom{n}{1} u^{(n-1)}v' + \binom{n}{2} u^{(n-2)}v'' + \cdots + u\,v^{(n)}$$
> where $\binom{n}{k} = \dfrac{n!}{k!(n - k)!}$.
>
> For $n = 2$ and $n = 3$ *(Capote & Mandawe p. 172)*:
> $$(uv)'' = u'' v + 2 u' v' + u v'', \qquad (uv)''' = u''' v + 3 u'' v' + 3 u' v'' + u v'''$$

When applying Leibniz's formula to a product of a polynomial $P(x)$ of degree $m$ and a transcendental function $g(x)$ (such as $x^2 e^{3x}$ or $x\cos x$), **set $v = P(x)$** and $u = g(x)$ so that $v^{(k)} = 0$ for all $k > m$. Only $m + 1$ terms survive regardless of how large $n$ is.

> [!example] Worked Example 15. $n$-th derivatives and Leibniz's formula
> **(a)** Find the $60^{\text{th}}$ derivative of $y = x^{60}$ *(Capote & Mandawe p. 172)*.  
> **(b)** Find the $65^{\text{th}}$ derivative of $y = xe^x$ *(Capote & Mandawe p. 173)*.  
> **(c)** Using Leibniz's formula, find the $10^{\text{th}}$ derivative of $y = x^2 e^{3x}$ *(board-format example)*.  
> **(d)** Evaluate $\left.\dfrac{d^7}{dx^7}(\sin 2x)\right|_{x=0}$ *(board-format example)*.
>
> **Basis.** Use the closed-form $n$-th derivative patterns in (a), (b), and (d), and Leibniz's formula with $v = x^2$ in (c) so the expansion stops at $k = 2$.
>
> **(a) $60^{\text{th}}$ derivative of $x^{60}$:**
> $$\frac{d^{60}}{dx^{60}}\left(x^{60}\right) = 60!$$
>
> **(b) $65^{\text{th}}$ derivative of $xe^x$:**
> $$\frac{d^{65}}{dx^{65}}\left(xe^x\right) = (x + 65)e^x$$
>
> **(c) $10^{\text{th}}$ derivative of $x^2 e^{3x}$ ($n = 10$, $u = e^{3x}$, $v = x^2$):**
> Here $u^{(m)} = 3^m e^{3x}$, while $v = x^2$, $v' = 2x$, $v'' = 2$, and $v^{(k)} = 0$ for $k \ge 3$:
> $$y^{(10)} = \binom{10}{0} u^{(10)} v + \binom{10}{1} u^{(9)} v' + \binom{10}{2} u^{(8)} v''$$
> $$y^{(10)} = 1\cdot\left(3^{10} e^{3x}\right) x^2 + 10\cdot\left(3^9 e^{3x}\right)(2x) + 45\cdot\left(3^8 e^{3x}\right)(2)$$
> Factor out $3^8 e^{3x}$:
> $$y^{(10)} = 3^8 e^{3x}\left(9x^2 + 60x + 90\right) = 3^9 e^{3x}\left(3x^2 + 20x + 30\right) = 19{,}683\left(3x^2 + 20x + 30\right)e^{3x}$$
>
> **(d) $7^{\text{th}}$ derivative of $\sin(2x)$ at $x = 0$:**
> $$\frac{d^7}{dx^7}(\sin 2x) = 2^7 \sin\left(2x + \frac{7\pi}{2}\right)$$
> At $x = 0$, $\sin(7\pi/2) = \sin(3\pi/2) = -1$:
> $$\left.\frac{d^7}{dx^7}(\sin 2x)\right|_{x=0} = 128(-1) = -128$$
>
> > [!success] Answer
> > (a) $\boxed{60!}$  
> > (b) $\boxed{(x + 65)e^x}$  
> > (c) $\boxed{3^9\left(3x^2 + 20x + 30\right)e^{3x}}$  
> > (d) $\boxed{-128}$

---

## 6. Self-checks

> [!question]- 1. A function $f$ is continuous at $x = 3$, with $f(3) = 5$. Does $f'(3)$ have to exist? What if instead you know $f'(3) = 5$?
> > [!success]- Answer
> > If $f$ is continuous at $3$, $f'(3)$ need not exist (for example, $f(x) = |x - 3| + 5$ has a corner at $x = 3$). Conversely, if $f'(3) = 5$ exists, then $f$ **must** be continuous at $x = 3$.

> [!question]- 2. Why is $\dfrac{d}{dx}(x^x)$ equal to neither $x\cdot x^{x-1}$ nor $x^x \ln x$?
> > [!success]- Answer
> > The power rule $n x^{n-1}$ assumes a constant exponent, and the exponential rule $a^x \ln a$ assumes a constant base. When both base and exponent vary, logarithmic differentiation gives $x^x(1 + \ln x)$, which is the sum of both contributions.

> [!question]- 3. A student differentiates $y = \cos x$ in degree mode on a calculator and gets $\cos'(30^\circ) \approx -0.5$. Is that correct?
> > [!success]- Answer
> > Numerically $-\sin 30^\circ = -0.5$ is the value of $-\sin(30^\circ)$, **not** the derivative of $\cos(x^\circ)$ with respect to $x$ in degrees. In degrees, $\cos(x^\circ) = \cos(\pi x / 180)$, whose derivative is $-(\pi/180)\sin(x^\circ) \approx -0.00873$. The standard trig derivative formulas hold only in **radians**.

> [!question]- 4. Given parametric equations $x = t^2$ and $y = t^3$, why is $\dfrac{d^2y}{dx^2}$ not equal to $\dfrac{\ddot{y}}{\ddot{x}} = \dfrac{6t}{2} = 3t$?
> > [!success]- Answer
> > First, $\dfrac{dy}{dx} = \dfrac{3t^2}{2t} = \dfrac{3}{2}t$. Differentiating with respect to $x$ requires dividing by $\dot{x} = 2t$ again: $\dfrac{d^2y}{dx^2} = \dfrac{\frac{d}{dt}(\frac{3}{2}t)}{2t} = \dfrac{3/2}{2t} = \dfrac{3}{4t}$, which differs from $3t$.

> [!question]- 5. What is the $12^{\text{th}}$ derivative of $y = 4x^9 - 7x^5 + 12x - 8$?
> > [!success]- Answer
> > $0$. Every differentiation lowers the degree of a polynomial by $1$; a degree-$9$ polynomial vanishes on the $10^{\text{th}}$ and every higher derivative.

> [!question]- 6. Which choice of $u$ and $v$ makes Leibniz's formula terminate fastest for $y = x^3 \cos(2x)$, and how many nonzero terms remain in $y^{(20)}$?
> > [!success]- Answer
> > Set $v = x^3$ and $u = \cos(2x)$. Since $v^{(k)} = 0$ for $k \ge 4$, only the $k = 0, 1, 2, 3$ terms survive ($4$ terms total).

> [!question]- 7. Why do $\tanh^{-1} x$ and $\operatorname{coth}^{-1} x$ both differentiate to $\dfrac{1}{1 - x^2}$?
> > [!success]- Answer
> > Their domains are disjoint: $\tanh^{-1} x$ is defined on $\lvert x \rvert < 1$ (where $1 - x^2 > 0$, positive slope) and $\operatorname{coth}^{-1} x$ is defined on $\lvert x \rvert > 1$ (where $1 - x^2 < 0$, negative slope). The same expression $\dfrac{1}{1 - x^2}$ captures both signs automatically on their respective domains.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Direct, chain, and transcendental differentiation
- **Spot it:** "differentiate $f(x)$", "find $y'$ at $x = c$", or an MCQ with algebraic/trig options.
- **3-Minute Steps:**
  1. Simplify algebraically first ($e^{\ln x} = x$, $\ln(x^k) = k\ln x$, expand low-degree binomials, rewrite $c/v$ as $c v^{-1}$).
  2. Peel layers from outside to inside and multiply by each inner derivative $u'$.
  3. If a numerical value $y'(c)$ is requested, check whether $x$ is in **radians** (all trig/inverse-trig problems) and verify with the finite difference $\dfrac{f(c + 10^{-5}) - f(c - 10^{-5})}{2 \times 10^{-5}}$ on your calculator.
- **Traps & conventions:** co-functions ($\cos, \cot, \csc, \arccos, \operatorname{arccot}, \operatorname{arccsc}$) carry minus signs; $\frac{d}{dx}(c) = 0$ even for $4\sqrt{5}$ or $\pi^2$; MCQ options sometimes disguise $-\sin x$ as $-\tan x \cos x$.
- **Sanity check:** plug a test value like $x = 1.2$ (radian mode) into $[f(1.2001) - f(1.1999)]/0.0002$ and compare with the four MCQ choices at $x = 1.2$.

### Pattern 2: Implicit differentiation at a point $(x_1, y_1)$ or symbolically
- **Spot it:** mixed $x$ and $y$ terms in one equation ($x^2 y - e^{2x} = \sin y$, $x^2 + y^2 = 25$).
- **3-Minute Steps:**
  1. Differentiate term by term with respect to $x$ and attach $y'$ to every $y$-derivative.
  2. If a point $(x_1, y_1)$ is given, substitute $(x_1, y_1)$ immediately and solve the linear equation for $y'$.
  3. If a symbolic formula is asked, group $y'$ terms on one side and divide.
- **Traps & conventions:** forgetting the product rule on $x^2 y$ or $xy$; differentiating a constant on the right side to something nonzero instead of $0$.
- **Sanity check:** check that $(x_1, y_1)$ satisfies the original equation; for $x^2 + y^2 = R^2$ in quadrant I, $y' = -x/y$ must be negative.

### Pattern 3: Variable exponents $u(x)^{v(x)}$
- **Spot it:** $x$ appears in both the base and the exponent ($(2x)^x$, $(xy)^x = e$, $x^{\sin x}$).
- **3-Minute Steps:**
  1. Take $\ln$ of both sides: $\ln y = v\ln u$.
  2. Differentiate implicitly: $\dfrac{y'}{y} = v'\ln u + v\dfrac{u'}{u}$.
  3. Multiply by $y = u^v$.
- **Traps & conventions:** using the power rule alone ($x\cdot (2x)^{x-1}$) or exponential rule alone drops half the answer.
- **Sanity check:** test at $x = 1$ with a central difference on your calculator.

### Pattern 4: Parametric first and second derivatives
- **Spot it:** $x = g(t)$ and $y = f(t)$ given separately; asks for $dy/dx$ or $d^2y/dx^2$.
- **3-Minute Steps:**
  1. Compute $\dot{x} = dx/dt$ and $\dot{y} = dy/dt$; then $dy/dx = \dot{y}/\dot{x}$.
  2. For $d^2y/dx^2$, differentiate your simplified $dy/dx$ with respect to $t$, then divide by $\dot{x}$ again.
- **Traps & conventions:** computing $\ddot{y}/\ddot{x}$ instead of $\dfrac{\frac{d}{dt}(dy/dx)}{\dot{x}}$ is the #1 parametric board trap.
- **Sanity check:** pick two nearby $t$ values (e.g., $t = 1$ and $t = 1.01$) to check the sign and approximate magnitude of $\Delta y / \Delta x$.

### Pattern 5: High-order derivatives and Leibniz's formula
- **Spot it:** asks for $y^{(n)}$ with large $n$ (such as $y^{(60)}$ or $y^{(10)}$) or a product like $x^2 e^{3x}$.
- **3-Minute Steps:**
  1. Check if it is a polynomial of degree $< n$ (answer $0$) or matches $x^n \to n!$, $xe^x \to (x+n)e^x$, $e^{ax} \to a^n e^{ax}$, or $\sin ax \to a^n \sin(ax + n\pi/2)$.
  2. For $P(x)g(x)$, set $v = P(x)$ in Leibniz's formula so the sum ends at the degree of $P$.
- **Traps & conventions:** forgetting $\binom{n}{k}$ binomial coefficients or multiplying by $(1/a)^n$ instead of $a^n$.
- **Sanity check:** test your formula structure on $n = 1$ and $n = 2$ by direct differentiation.

---

## Appendix A. Formula sheet

**Definition & rates.**
$$f'(x) = \lim_{h\to 0}\frac{f(x+h)-f(x)}{h}, \qquad v_{\text{avg}} = \frac{s(t_2)-s(t_1)}{t_2-t_1}, \qquad v(t) = \frac{ds}{dt}$$

**Algebraic rules** *(Capote & Mandawe pp. 164–165)*:
- $(c)' = 0$, $(x)' = 1$, $(cu)' = c u'$, $(u \pm v)' = u' \pm v'$.
- $(u^n)' = n u^{n-1} u'$, $(\sqrt{u})' = \dfrac{u'}{2\sqrt{u}}$, $\left(\dfrac{c}{v}\right)' = -\dfrac{c v'}{v^2}$.
- $(uv)' = u v' + v u'$, $(uvw)' = uv w' + uw v' + vw u'$, $\left(\dfrac{u}{v}\right)' = \dfrac{v u' - u v'}{v^2}$.
- Chain & inverse: $\dfrac{dy}{dx} = \dfrac{dy}{du}\dfrac{du}{dx}$, $\;\dfrac{dy}{dx} = \dfrac{1}{dx/dy}$.

**Trigonometric & inverse trigonometric** *(radians; Capote & Mandawe pp. 166–167)*:
- $(\sin u)' = \cos u\,u'$, $(\cos u)' = -\sin u\,u'$, $(\tan u)' = \sec^2 u\,u'$.
- $(\cot u)' = -\csc^2 u\,u'$, $(\sec u)' = \sec u\tan u\,u'$, $(\csc u)' = -\csc u\cot u\,u'$.
- $(\arcsin u)' = \dfrac{u'}{\sqrt{1-u^2}}$, $(\arccos u)' = -\dfrac{u'}{\sqrt{1-u^2}}$, $(\arctan u)' = \dfrac{u'}{1+u^2}$, $(\operatorname{arccot} u)' = -\dfrac{u'}{1+u^2}$.
- $(\operatorname{arcsec} u)' = \dfrac{u'}{\lvert u\rvert\sqrt{u^2-1}}$, $(\operatorname{arccsc} u)' = -\dfrac{u'}{\lvert u\rvert\sqrt{u^2-1}}$.

**Logarithmic, exponential, & variable exponent** *(Capote & Mandawe p. 168)*:
- $(\ln u)' = \dfrac{u'}{u}$, $(\log_a u)' = \dfrac{\log_a e}{u}u' = \dfrac{u'}{u\ln a}$, $(\log_{10} u)' = \dfrac{M}{u}u'$ ($M = \log_{10} e \approx 0.43429$).
- $(e^u)' = e^u u'$, $(a^u)' = a^u \ln a\,u'$.
- $(u^v)' = v u^{v-1} u' + u^v \ln u\,v'$.

**Hyperbolic & inverse hyperbolic** *(Capote & Mandawe pp. 169–170)*:
- $(\sinh u)' = \cosh u\,u'$, $(\cosh u)' = \sinh u\,u'$, $(\tanh u)' = \operatorname{sech}^2 u\,u'$.
- $(\coth u)' = -\operatorname{csch}^2 u\,u'$, $(\operatorname{sech} u)' = -\operatorname{sech} u\tanh u\,u'$, $(\operatorname{csch} u)' = -\operatorname{csch} u\coth u\,u'$.
- $(\sinh^{-1} u)' = \dfrac{u'}{\sqrt{1+u^2}}$, $(\cosh^{-1} u)' = \dfrac{u'}{\sqrt{u^2-1}}$ ($u > 1$), $(\tanh^{-1} u)' = \dfrac{u'}{1-u^2}$ ($\lvert u \rvert < 1$).
- $(\operatorname{coth}^{-1} u)' = \dfrac{u'}{1-u^2}$ ($\lvert u \rvert > 1$), $(\operatorname{sech}^{-1} u)' = -\dfrac{u'}{u\sqrt{1-u^2}}$ ($0 < u < 1$), $(\operatorname{csch}^{-1} u)' = -\dfrac{u'}{\lvert u\rvert\sqrt{1+u^2}}$ ($u \neq 0$).

**Parametric, higher-order, & Leibniz** *(Capote & Mandawe pp. 171–173)*:
- $\dfrac{dy}{dx} = \dfrac{\dot{y}}{\dot{x}}$, $\;\dfrac{d^2y}{dx^2} = \dfrac{\frac{d}{dt}(dy/dx)}{\dot{x}} = \dfrac{\dot{x}\ddot{y} - \dot{y}\ddot{x}}{(\dot{x})^3}$.
- $(x^n)^{(n)} = n!$, $(xe^x)^{(n)} = (x+n)e^x$, $(e^{ax})^{(n)} = a^n e^{ax}$, $(\sin ax)^{(n)} = a^n\sin(ax + n\pi/2)$, $(\cos ax)^{(n)} = a^n\cos(ax + n\pi/2)$.
- Leibniz: $(uv)^{(n)} = \displaystyle\sum_{k=0}^{n}\binom{n}{k} u^{(n-k)} v^{(k)}$.

---

## Appendix B. Board traps

1. **Confusing $x^a$ with $a^x$.** $\frac{d}{dx}(x^a) = a x^{a-1}$, whereas $\frac{d}{dx}(a^x) = a^x \ln a$.
2. **Differentiating a constant radical as a variable.** $g(x) = 4\sqrt{5}$ or $\pi^2$ has derivative $0$, not $2/\sqrt{5}$.
3. **Degree mode on the calculator.** All calculus trig derivatives hold only in **radians** (e.g., $y''(5)$ for $x\cos x$ is $0.50$ in radians, not $-5.16$).
4. **Reversed quotient-rule numerator.** $(u/v)' = (v u' - u v')/v^2$, never $(u v' - v u')/v^2$.
5. **Treating $u^v$ with only the power rule or exponential rule.** Both base and exponent vary, so both terms of $v u^{v-1} u' + u^v \ln u\,v'$ are required.
6. **Parametric second derivative as $\ddot{y}/\ddot{x}$.** Always divide $\frac{d}{dt}(dy/dx)$ by $\dot{x}$ again; $\ddot{y}/\ddot{x}$ omits the chain factor $1/\dot{x}$ and drops the $\dot{x}\ddot{y} - \dot{y}\ddot{x}$ structure.
7. **Capote & Mandawe parametric typo.** Book p. 171 prints $f'(x)/g'(x)$ instead of $f'(t)/g'(t)$ for $y = f(t)$, $x = g(t)$.
8. **Missing $\lvert u \rvert$ in $\operatorname{arcsec} u$, $\operatorname{arccsc} u$, and $\operatorname{csch}^{-1} u$.** Capote & Mandawe (pp. 167, 170) prints $u$ instead of $\lvert u \rvert$; for $u < 0$ on the principal branch, omitting the absolute value flips the sign.
9. **Continuous $\implies$ differentiable.** False: corners ($\lvert x \rvert$), cusps ($x^{2/3}$), and vertical tangents ($x^{1/3}$) are continuous yet nondifferentiable.
10. **Average vs. instantaneous rate.** Average rate over $[t_1, t_2]$ is $\frac{f(t_2)-f(t_1)}{t_2-t_1}$ (secant slope); instantaneous rate is $f'(t_0)$ (tangent slope).
11. **Missing $y'$ in implicit differentiation.** Every derivative of a $y$-term carries $\frac{dy}{dx}$ by the chain rule, and $x^2 y$ requires the product rule.
12. **Forgetting the sign change in $\arcsin(\cos x)$.** $\sqrt{1 - \cos^2 x} = \lvert\sin x\rvert$, not $\sin x$; the derivative is $-1$ when $\sin x > 0$ and $+1$ when $\sin x < 0$.
13. **Algebraically disguised MCQ answers.** Board options sometimes write $-\sin x$ as $-\tan x \cos x$ or leave $\frac{4x\log_{10} e}{x^2+1}$ instead of $\frac{4x}{(x^2+1)\ln 10}$.
14. **Plus sign on $\cosh x$ derivative.** Unlike $\frac{d}{dx}(\cos x) = -\sin x$, $\frac{d}{dx}(\cosh x) = +\sinh x$.

---

## Appendix C. Source index

| Source | Location | Used in |
|---|---|---|
| Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 7 | book pp. 164–173 (PDF pp. 93–98: Sections I–IX) | Sections 2, 3, 4, 5; Example 15; Appendices A, B |
| Capote & Mandawe, Ch. 7 | book pp. 173–184 (differentials, tangents/normals, curvature, L'Hôpital, series, partials, maxima/minima, time rates) | not used here (belongs to Calculus 1 Packs 3–6 and Calculus 2) |
| DAY 10 Differential Calculus 1, Lecture Problems | problems 1–6, 10–14, 22 | Examples 4, 6, 7, 8, 9, 10, 12, 13, 14 |
| DAY 10 Differential Calculus 1, Lecture Problems | problems 7–9, 15–21, 23–28 | not used here (limits in Pack 1; curve applications/partials in Packs 3–6) |
| DAY 10 Differential Calculus 1, Take-Home Problems | problems 1–4, 9–14, 16, 18–20, 25–26, 36–38, 41, 44, 47–53, 58–59, 62–66, 68–73, 75–78, 83, 85–88, 90–93, 99, 101 | Examples 1, 4–14; Appendix B |
| DAY 10 Differential Calculus 1, Take-Home Problems | remaining problems | not used here (limits in Pack 1; applications/partials in Packs 3–6) |
| DAY 11 Differential Calculus 2, Lecture & Take-Home Problems | Lecture #15; Take-Home #34, #36–37, #58, #67, #73, #85, #89, #95–96, #98 | Examples 2, 4, 7, 13; Appendix B |
| DAY 11 Differential Calculus 2, Lecture & Take-Home Problems | remaining problems | not used here (tangents/normals, curvature, rates, optimization in Packs 3–5) |

[^th83-typo]: DAY 10 Take-Home #83 prints the function as $y = \dfrac{x+5}{(x^2-1)^2}$, whose actual derivative is $\dfrac{-3x^2 - 20x - 1}{(x^2-1)^3}$; its option A matches Lecture #3 for $\dfrac{x+5}{x^2-1}$. *(DAY 10 Lecture #3, Take-Home #83)*
[^th58-exp]: DAY 10 Take-Home #58 and `calc1_brief.md` note that some printings show $(ax^2 + b)^{-1/2}$ in the denominator of option C; the true derivative has $+1/2$ in the denominator, $\dfrac{ax}{(ax^2+b)^{1/2}}$. *(DAY 10 Take-Home #58)*
[^arcsec-abs]: Capote & Mandawe (p. 167, Section III.5–6) writes $\dfrac{d}{dx}(\operatorname{arcsec} u) = \dfrac{du/dx}{u\sqrt{u^2-1}}$ and $\dfrac{d}{dx}(\operatorname{arccsc} u) = -\dfrac{du/dx}{u\sqrt{u^2-1}}$ without absolute value bars. Standard calculus texts (using the principal range $[0, \pi/2) \cup (\pi/2, \pi]$ for $\operatorname{arcsec} u$) place $\lvert u \rvert$ in the denominator so the sign stays correct for $u < -1$; the unbarred formula only holds if the third-quadrant branch $[\pi, 3\pi/2)$ is chosen for $u < -1$. *(Capote & Mandawe p. 167)*
[^hyp-branch]: Capote & Mandawe (pp. 169–170, Section VIII.2, 5, 6) prints $\pm$ for $\cosh^{-1} u$ and $\operatorname{sech}^{-1} u$ to account for both positive and negative inverse branches, and omits $\lvert u \rvert$ in $\dfrac{d}{dx}(\operatorname{csch}^{-1} u) = -\dfrac{du/dx}{u\sqrt{1+u^2}}$. Because the principal $\operatorname{csch}^{-1} u$ is strictly decreasing on both $u > 0$ and $u < 0$, modern texts write $\lvert u \rvert\sqrt{1+u^2}$ in the denominator. *(Capote & Mandawe pp. 169–170)*
[^param-typo]: Capote & Mandawe (p. 171, Section IX) defines $y = f(t)$ and $x = g(t)$ but misprints $\dfrac{dy}{dx} = \dfrac{f'(x)}{g'(x)}$ with $x$ instead of $t$; the correct derivative ratio is $\dfrac{f'(t)}{g'(t)}$. *(Capote & Mandawe p. 171)*
