---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Calculus 1
semester: 1st Year - 1st Semester
topic: "Differential calculus"
subtopic: ["Limits"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 7 Differential Calculus (book pp. 177-178: indeterminate forms, limits involving infinity)"
  - "DAY 10 Differential Calculus 1, Lecture Problems (problems 15-17, 94-100)"
  - "DAY 10 Differential Calculus 1, Take-Home Problems (limit problems 5, 6, 24, 30, 31, 33, 34, 54, 56-58, 98, 100)"
tags:
  - Differential-calculus
  - Limits
  - Continuity
---

# Limits and continuity

> [!abstract] Overview
> - **Section 1 (Concept of a limit):** numerical and graphical estimation, one-sided limits, and when a two-sided limit exists.
> - **Section 2 (Formal definition):** the $\varepsilon$-$\delta$ definition for finite limits, infinite limits, and limits at infinity, with three proofs.
> - **Section 3 (Evaluating limits):** limit laws, direct substitution, factoring, rationalizing, and a decision table for $0/0$ forms.
> - **Section 4 (Special limits):** the squeeze theorem, $\sin x / x$, $(1-\cos x)/x$, and the exponential and logarithmic limits that define $e$.
> - **Section 5 (Infinite limits and limits at infinity):** vertical, horizontal, and slant asymptotes; the degree rule for rational functions.
> - **Section 6 (Continuity):** the three-part test, four types of discontinuity, the Intermediate Value Theorem, and the bisection method.
> - **Worked examples and review tools:** 22 worked examples, 7 folded self-checks, the 3-Minute Solving Guide, Appendix A (formula sheet), Appendix B (board traps), and Appendix C (source index). L'Hôpital's rule and indeterminate powers belong to [[5. Differentials, Newton-Raphson, and Indeterminate Forms]]; the derivative definition belongs to [[M1B.2 Differentiation Fundamentals and Techniques]].

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 7 (book pp. 177–178, cited as Capote & Mandawe p. NN); DAY 10 *Differential Calculus 1* Lecture Problems and Take-Home Problems (cited by problem number). The theory follows the standard treatment of a first calculus course; the board problems fix the depth.

**How to read this pack.** Sections 1 and 2 define what a limit is. Sections 3 to 5 are the calculation sections and carry the board problem types. Section 6 uses limits to define continuity, which every derivative theorem later assumes. Use the 3-Minute Solving Guide before Appendix A when drilling timed problems.

**Assumed background.** Algebraic factoring, rational expressions and radicals ([[M1A.1 Algebra and Equations]]); trigonometric identities and radian measure ([[M1A.3 Plane and Spherical Trigonometry]]); the definitions of $e$, $\ln x$ and the hyperbolic and inverse trigonometric functions are in the Mathematics course.

---

## 1. The concept of a limit

### 1.1 Meaning of $\lim_{x\to a} f(x) = L$

> [!info] Limit of a function
> **$\lim_{x\to a} f(x) = L$** means that $f(x)$ can be made as close to the number $L$ as desired by taking $x$ close enough to $a$, **but not equal to $a$**.
>
> The value $f(a)$ plays no part: the function may be undefined at $a$, or defined with a different value. Only the behaviour of $f$ **near** $a$ matters.
>
> Example: $f(x) = \dfrac{\sqrt{x+9}-3}{x}$ is undefined at $x = 0$, yet its values approach $0.1667$ from both sides.

A limit is first estimated from a table of values on both sides of $a$. For $f(x) = (\sqrt{x+9}-3)/x$ the table below approaches $1/6 = 0.166667$:

| $x$ | $-0.1$ | $-0.01$ | $-0.001$ | $0.001$ | $0.01$ | $0.1$ |
|---|---|---|---|---|---|---|
| $f(x)$ | 0.167132 | 0.166713 | 0.166671 | 0.166662 | 0.166620 | 0.166206 |

> [!tip] Quick fact
> - A limit asks "where is $f$ **heading**", never "what is $f(a)$".
> - $\lim_{x\to a} f(x)$ is a single real number $L$ or it **does not exist** (DNE). "$= \infty$" is a description of the way it fails to exist: the values grow without bound.
> - A table or graph suggests a limit; only algebra or the formal definition proves it.

### 1.2 One-sided limits

> [!info] One-sided limits
> **$\lim_{x\to a^-} f(x)$** is the limit using only $x < a$ (the left-hand limit); **$\lim_{x\to a^+} f(x)$** uses only $x > a$ (the right-hand limit).
>
> Theorem: $\displaystyle\lim_{x\to a} f(x) = L \iff \lim_{x\to a^-} f(x) = L \text{ and } \lim_{x\to a^+} f(x) = L.$

![[c1-1-01-one-sided-limits.png|520]]
*Left and right limits at $x = 2$ are $3$ and $4$; the value $f(2) = 2$ is a third number. The two-sided limit does not exist.*

> [!example] Worked Example 1. One-sided limits from a piecewise function
> Let $f(x) = x + 1$ for $x < 2$, $f(2) = 2$, and $f(x) = \tfrac{1}{2}x + 3$ for $x > 2$. Find $\lim_{x\to 2^-} f$, $\lim_{x\to 2^+} f$, $\lim_{x\to 2} f$.
>
> **Basis.** Use the branch that applies on each side; ignore $f(2)$.
>
> **Left-hand limit** ($x < 2$):
> $$\lim_{x\to 2^-}(x+1) = 2+1 = 3$$
>
> **Right-hand limit** ($x > 2$):
> $$\lim_{x\to 2^+}\left(\tfrac{1}{2}x+3\right) = \tfrac{1}{2}(2)+3 = 4$$
>
> The one-sided limits differ ($3 \ne 4$).
>
> > [!success] Answer
> > $\lim_{x\to 2^-} f = 3$, $\lim_{x\to 2^+} f = 4$, and $\lim_{x\to 2} f(x)$ **does not exist**.

> [!example] Worked Example 2. An absolute value quotient
> Evaluate $\displaystyle\lim_{x\to 2}\frac{|x-2|}{x-2}$.
>
> **Basis.** Remove the absolute value on each side of $2$.
>
> For $x > 2$: $|x-2| = x-2$, so the quotient is $\dfrac{x-2}{x-2} = 1$ and $\lim_{x\to2^+} = 1$.
>
> For $x < 2$: $|x-2| = -(x-2)$, so the quotient is $-1$ and $\lim_{x\to2^-} = -1$.
>
> > [!success] Answer
> > The one-sided limits are $1$ and $-1$; the limit **does not exist**.

> [!example] Worked Example 3. A variable exponent
> Evaluate $\displaystyle\lim_{x\to 0} 4^{1/x}$ *(DAY 10 Take-Home #57)*.
>
> **Basis.** As $x \to 0$, the exponent $1/x$ is unbounded in both signs, so test each side.
>
> Right side ($x \to 0^+$): $1/x \to +\infty$, hence $4^{1/x} \to +\infty$.
>
> Left side ($x \to 0^-$): $1/x \to -\infty$, hence $4^{1/x} \to 0$.
>
> > [!success] Answer
> > The two sides disagree ($+\infty$ and $0$): **no limit**. The printed options "0", "1" and "$\pi$" are each wrong.

---

## 2. The formal ($\varepsilon$-$\delta$) definition

> [!info] Limit, formal definition
> **$\lim_{x\to a} f(x) = L$** if for every $\varepsilon > 0$ there is a $\delta > 0$ such that
> $$0 < |x - a| < \delta \implies |f(x) - L| < \varepsilon .$$
>
> Read: no matter how narrow a band of height $2\varepsilon$ is drawn around $L$, a strip of width $2\delta$ around $a$ puts the whole graph (except possibly at $x = a$) inside that band.

![[c1-1-02-epsilon-delta-band.png|520]]
*For $f(x) = x^2$ at $a = 3$ with $\varepsilon = 2$: the largest strip that works is $\delta = \sqrt{11} - 3 \approx 0.3166$, set by the right side.*

The same idea covers the other two kinds of limit:

| Statement | Formal definition |
|---|---|
| $\displaystyle\lim_{x\to a} f(x) = \infty$ | for every $M > 0$ there is $\delta > 0$ with $0 < \lvert x-a\rvert < \delta \implies f(x) > M$ |
| $\displaystyle\lim_{x\to \infty} f(x) = L$ | for every $\varepsilon > 0$ there is $N$ with $x > N \implies \lvert f(x) - L\rvert < \varepsilon$ |
| $\displaystyle\lim_{x\to a^+} f(x) = L$ | for every $\varepsilon > 0$ there is $\delta > 0$ with $a < x < a+\delta \implies \lvert f(x)-L\rvert < \varepsilon$ |

**Method of a proof.** Work backward from $|f(x)-L| < \varepsilon$ to find an inequality of the form $|x-a| < (\text{something in } \varepsilon)$; that something is $\delta$. When the factor multiplying $|x-a|$ is not constant, first restrict $x$ to a window such as $|x-a| < 1$ to bound it, then take $\delta$ as the **minimum** of the window and the $\varepsilon$ expression.

> [!example] Worked Example 4. Linear function
> Prove $\lim_{x\to 2}(3x - 5) = 1$.
>
> **Basis.** Let $\varepsilon > 0$. Find $\delta$ from $|f(x) - L| < \varepsilon$.
>
> $$|(3x-5) - 1| = |3x - 6| = 3\,|x - 2|$$
> $$3\,|x-2| < \varepsilon \iff |x-2| < \dfrac{\varepsilon}{3}$$
>
> Choose $\delta = \varepsilon/3$. Then $0 < |x-2| < \delta$ gives $|f(x) - 1| = 3|x-2| < 3\delta = \varepsilon$.
>
> > [!success] Answer
> > $\delta = \varepsilon/3$ works for every $\varepsilon$; the limit is $1$.

> [!example] Worked Example 5. A quadratic with a bounded factor
> Prove $\lim_{x\to 3} x^2 = 9$.
>
> **Basis.** Factor the difference: $|x^2 - 9| = |x-3|\,|x+3|$. The factor $|x+3|$ must be bounded.
>
> Restrict $|x - 3| < 1$, so $2 < x < 4$ and $5 < x+3 < 7$, hence $|x+3| < 7$.
>
> $$|x^2 - 9| = |x-3|\,|x+3| < 7\,|x-3|$$
> $$7\,|x-3| < \varepsilon \iff |x-3| < \dfrac{\varepsilon}{7}$$
>
> Choose $\delta = \min\left(1, \dfrac{\varepsilon}{7}\right)$.
>
> For $\varepsilon = 2$ (the figure above): $\delta = \min(1, 2/7) = 0.2857$, which is inside the largest possible value $0.3166$, as it must be.
>
> > [!success] Answer
> > $\delta = \min(1, \varepsilon/7)$.

> [!example] Worked Example 6. An infinite limit and a limit at infinity
> (a) Prove $\lim_{x\to 0} \dfrac{1}{x^2} = \infty$. (b) Prove $\lim_{x\to\infty}\dfrac{1}{x} = 0$.
>
> **(a)** Let $M > 0$. $\dfrac{1}{x^2} > M \iff x^2 < \dfrac{1}{M} \iff |x| < \dfrac{1}{\sqrt{M}}$. Choose $\delta = 1/\sqrt{M}$.
>
> **(b)** Let $\varepsilon > 0$. For $x > 0$: $\left|\dfrac{1}{x} - 0\right| = \dfrac{1}{x} < \varepsilon \iff x > \dfrac{1}{\varepsilon}$. Choose $N = 1/\varepsilon$.
>
> > [!success] Answer
> > (a) $\delta = 1/\sqrt{M}$. (b) $N = 1/\varepsilon$.

> [!tip] Quick fact
> - The board does not ask for $\varepsilon$-$\delta$ proofs; it asks for limit values. The definition justifies the laws in Section 3 and the continuity theorems in Section 6.
> - Smaller $\varepsilon$ forces smaller $\delta$. Any $\delta$ smaller than a working one also works.

---

## 3. Evaluating limits

### 3.1 Limit laws

> [!info] Limit laws
> If $\lim_{x\to a} f = L$ and $\lim_{x\to a} g = M$ both exist and $c$ is a constant, then
>
> | Law | Statement |
> |---|---|
> | Sum, difference | $\lim (f \pm g) = L \pm M$ |
> | Constant multiple | $\lim (c f) = cL$ |
> | Product | $\lim (f g) = LM$ |
> | Quotient | $\lim (f/g) = L/M$, provided $M \neq 0$ |
> | Power, root | $\lim f^n = L^n$; $\lim \sqrt[n]{f} = \sqrt[n]{L}$ ($L > 0$ if $n$ is even) |
> | Composition | $\lim f(g(x)) = f(M)$ if $f$ is continuous at $M$ |

The laws extend to any finite number of functions (the limit of a sum of several functions is the sum of their limits, and likewise for products). A limit law fails when a component limit does not exist, or when the quotient rule meets $M = 0$.

**Direct substitution.** For a polynomial, a rational function whose denominator is nonzero at $a$, and any function continuous at $a$:
$$\lim_{x\to a} f(x) = f(a).$$

> [!note] When substitution gives $0/0$
> The quotient rule does not apply when $M = 0$. A $\dfrac{0}{0}$ result means only that the form is **indeterminate**: the limit may be any number or may not exist. Rewrite the expression until the zero factor cancels, then substitute again.

### 3.2 Decision table for indeterminate forms of type $0/0$

| Look of the expression | Move | Result form |
|---|---|---|
| Polynomial over polynomial | factor numerator and denominator, cancel $(x - a)$ | $\dfrac{(x-a)p(x)}{(x-a)q(x)}$ |
| Square root plus or minus a number | multiply top and bottom by the **conjugate** | difference of squares removes the root |
| Fraction inside a fraction | combine over a common denominator | cancel the $(x-a)$ |
| $\sin$, $\tan$, $1-\cos$ | use identities and $\lim \dfrac{\sin x}{x} = 1$ (Section 4) | reduce to special limits |
| $e^{kx} - 1$, $\ln(1+kx)$ | use $\lim \dfrac{e^x - 1}{x} = 1$ (Section 4) | reduce to special limits |
| Absolute value or piecewise | split into left and right limits | compare the sides |

![[c1-1-03-removable-hole.png|480]]
*After cancelling $x - 2$ the function is the line $y = x + 2$ with a single point removed at $x = 2$.*

> [!example] Worked Example 7. Rational function, factor and cancel
> Evaluate $\displaystyle\lim_{x\to 1}\frac{x^2-1}{x^2+3x-4}$ *(DAY 10 Take-Home #5, #54)*.
>
> **Basis.** Direct substitution gives $\frac{0}{0}$; factor.
>
> $$\frac{x^2-1}{x^2+3x-4} = \frac{(x-1)(x+1)}{(x-1)(x+4)} = \frac{x+1}{x+4}\quad (x \neq 1)$$
> $$\lim_{x\to1}\frac{x+1}{x+4} = \frac{1+1}{1+4} = \frac{2}{5}$$
>
> > [!success] Answer
> > $\boxed{2/5}$

> [!example] Worked Example 8. A rational function whose factor does not cancel in the top
> Evaluate $\displaystyle\lim_{x\to 4}\frac{x-4}{x^2-x-12}$ *(DAY 10 Take-Home #6)*.
>
> **Basis.** At $x = 4$, $x^2 - x - 12 = 16 - 4 - 12 = 0$, so the form is $\frac{0}{0}$.
>
> $$x^2 - x - 12 = (x-4)(x+3)$$
> $$\frac{x-4}{(x-4)(x+3)} = \frac{1}{x+3}\quad (x \neq 4)$$
> $$\lim_{x\to4}\frac{1}{x+3} = \frac{1}{7}$$
>
> Numerical check: at $x = 4.001$ the quotient is $0.142837$, and $1/7 = 0.142857$.
>
> > [!success] Answer
> > $\boxed{1/7}$ (the inverted quotient $\dfrac{x^2-x-12}{x-4}$ would give $7$).

> [!example] Worked Example 9. Rationalize the numerator
> Evaluate $\displaystyle\lim_{x\to 0}\frac{\sqrt{x+9}-3}{x}$.
>
> **Basis.** Direct substitution gives $\frac{0}{0}$. Multiply by the conjugate $\sqrt{x+9}+3$.
>
> $$\frac{\sqrt{x+9}-3}{x}\cdot\frac{\sqrt{x+9}+3}{\sqrt{x+9}+3} = \frac{(x+9)-9}{x\left(\sqrt{x+9}+3\right)} = \frac{1}{\sqrt{x+9}+3}$$
> $$\lim_{x\to0}\frac{1}{\sqrt{x+9}+3} = \frac{1}{3+3} = \frac{1}{6}$$
>
> This matches the table of Section 1.1.
>
> > [!success] Answer
> > $\boxed{1/6 = 0.1667}$

---

## 4. Special limits and the squeeze theorem

> [!info] Squeeze (sandwich) theorem
> If $g(x) \le f(x) \le h(x)$ for all $x$ near $a$ (except possibly at $a$) and $\lim_{x\to a} g = \lim_{x\to a} h = L$, then $\lim_{x\to a} f(x) = L$.

![[c1-1-04-squeeze-theorem.png|520]]
*$x\sin(1/x)$ oscillates infinitely often near $0$ but is trapped between $-|x|$ and $|x|$, both of which tend to $0$.*

> [!example] Worked Example 10. A squeezed oscillation
> Evaluate $\lim_{x\to 0} x\sin\dfrac{1}{x}$.
>
> **Basis.** $\lim \sin(1/x)$ does not exist, so the product law cannot be used. Bound the function instead.
>
> $$-1 \le \sin\frac{1}{x} \le 1 \implies -|x| \le x\sin\frac{1}{x} \le |x|$$
> $$\lim_{x\to0}(-|x|) = 0 = \lim_{x\to0}|x|$$
>
> > [!success] Answer
> > By the squeeze theorem the limit is $\boxed{0}$.

> [!tip] Quick fact: the special limits
> - $\displaystyle\lim_{x\to0}\frac{\sin x}{x} = 1$ and $\displaystyle\lim_{x\to0}\frac{\tan x}{x} = 1$ ($x$ in **radians**).
> - $\displaystyle\lim_{x\to0}\frac{1-\cos x}{x} = 0$ and $\displaystyle\lim_{x\to0}\frac{1-\cos x}{x^2} = \frac{1}{2}$.
> - $\displaystyle\lim_{x\to\infty}\left(1+\frac{1}{x}\right)^x = e \approx 2.71828$, equivalently $\displaystyle\lim_{x\to0}(1+x)^{1/x} = e$.
> - $\displaystyle\lim_{x\to0}\frac{e^x-1}{x} = 1$, $\;\displaystyle\lim_{x\to0}\frac{\ln(1+x)}{x} = 1$, $\;\displaystyle\lim_{x\to0}\frac{a^x-1}{x} = \ln a$.

**Why $\sin x / x \to 1$.** For $0 < x < \pi/2$, the areas of the triangle, the sector and the larger triangle on the unit circle give $\sin x < x < \tan x$. Dividing by $\sin x$: $1 < \dfrac{x}{\sin x} < \dfrac{1}{\cos x}$. Since $\cos x \to 1$, the squeeze theorem gives $\dfrac{x}{\sin x} \to 1$, hence $\dfrac{\sin x}{x}\to 1$.

**Why $(1-\cos x)/x \to 0$.** Multiply by $1 + \cos x$:
$$\frac{1-\cos x}{x}\cdot\frac{1+\cos x}{1+\cos x} = \frac{\sin^2 x}{x(1+\cos x)} = \frac{\sin x}{x}\cdot\frac{\sin x}{1+\cos x} \to 1\cdot\frac{0}{2} = 0.$$
The same step gives $\dfrac{1-\cos x}{x^2} = \left(\dfrac{\sin x}{x}\right)^2\dfrac{1}{1+\cos x} \to \dfrac{1}{2}$.

**Scaling rule.** For a nonzero constant $k$: $\displaystyle\lim_{x\to0}\frac{\sin kx}{kx} = 1$ and $\displaystyle\lim_{x\to0}\frac{e^{kx}-1}{kx} = 1$. Multiply and divide by $k$ to put the expression in this form.

> [!example] Worked Example 11. Exponential limits
> Evaluate (a) $\lim_{x\to0}\dfrac{1-e^{3x}}{4x}$ *(DAY 10 Lecture #15)*, (b) $\lim_{x\to0}\dfrac{1-e^{5x}}{x}$ *(Take-Home #31)*, (c) $\lim_{x\to0}\dfrac{x}{1-e^{x}}$ *(Take-Home #58)*.
>
> **(a)** $\dfrac{1-e^{3x}}{4x} = -\dfrac{3}{4}\cdot\dfrac{e^{3x}-1}{3x}$
> $$\lim = -\frac{3}{4}(1) = -\frac{3}{4}$$
>
> **(b)** $\dfrac{1-e^{5x}}{x} = -5\cdot\dfrac{e^{5x}-1}{5x}$
> $$\lim = -5(1) = -5$$
>
> **(c)** $\dfrac{x}{1-e^{x}} = -\dfrac{x}{e^{x}-1} = -\dfrac{1}{(e^x-1)/x}$
> $$\lim = -\frac{1}{1} = -1$$
>
> > [!success] Answer
> > (a) $\boxed{-3/4}$ (b) $\boxed{-5}$ (c) $\boxed{-1}$

> [!example] Worked Example 12. Trigonometric limits
> Evaluate (a) $\lim_{x\to0}\dfrac{\tan x-\sin x}{\sin^3 x}$ *(DAY 10 Lecture #94)*, (b) $\lim_{x\to0}x\csc 2x$ *(Take-Home #56)*, (c) $\lim_{x\to0}\dfrac{1-\cos^2x}{x}$ *(Take-Home #30)*.
>
> **(a)** Write $\tan x - \sin x = \sin x\left(\dfrac{1}{\cos x}-1\right) = \dfrac{\sin x\,(1-\cos x)}{\cos x}$.
> $$\frac{\tan x-\sin x}{\sin^3x} = \frac{1-\cos x}{\sin^2x\cos x} = \frac{1-\cos x}{(1-\cos x)(1+\cos x)\cos x} = \frac{1}{(1+\cos x)\cos x}$$
> $$\lim_{x\to0}\frac{1}{(1+\cos x)\cos x} = \frac{1}{(1+1)(1)} = \frac{1}{2}$$
>
> **(b)** $x\csc 2x = \dfrac{x}{\sin 2x} = \dfrac{1}{2}\cdot\dfrac{2x}{\sin 2x}$
> $$\lim = \frac{1}{2}(1) = \frac{1}{2}$$
>
> **(c)** $\dfrac{1-\cos^2x}{x} = \dfrac{\sin^2x}{x} = \sin x\cdot\dfrac{\sin x}{x}$
> $$\lim = 0\cdot 1 = 0$$
>
> > [!success] Answer
> > (a) $\boxed{1/2}$ (b) $\boxed{1/2}$ (c) $\boxed{0}$

> [!example] Worked Example 13. A product of the form $0\cdot\infty$
> Evaluate $\displaystyle\lim_{x\to\pi/2}(\pi-2x)\tan x$ *(DAY 10 Lecture #17, Take-Home #33)*.
>
> **Basis.** As $x \to \pi/2$, $\pi - 2x \to 0$ while $\tan x \to \infty$. Substitute $u = \dfrac{\pi}{2} - x$, so $u \to 0$ and $\pi - 2x = 2u$.
>
> $$\tan x = \tan\left(\frac{\pi}{2}-u\right) = \cot u = \frac{\cos u}{\sin u}$$
> $$(\pi-2x)\tan x = 2u\cdot\frac{\cos u}{\sin u} = 2\cos u\cdot\frac{u}{\sin u}$$
> $$\lim_{u\to0}2\cos u\cdot\frac{u}{\sin u} = 2(1)(1) = 2$$
>
> > [!success] Answer
> > $\boxed{2}$

> [!example] Worked Example 14. The number $e$
> Evaluate (a) $\lim_{n\to\infty}\left(1+\dfrac{1}{n}\right)^n$ and (b) $\lim_{x\to\infty}\left(1+\dfrac{3}{x}\right)^x$ *(DAY 10 Take-Home #34)*.
>
> | $n$ | 1 | 10 | 100 | 1000 | $10^6$ |
> |---|---|---|---|---|---|
> | $(1+1/n)^n$ | 2.0000 | 2.5937 | 2.7048 | 2.7169 | 2.71828 |
>
> **(a)** The table settles at $e$; this is the definition of $e$.
>
> **(b)** Let $t = x/3$, so $x = 3t$ and $t\to\infty$:
> $$\left(1+\frac{3}{x}\right)^x = \left[\left(1+\frac{1}{t}\right)^t\right]^3 \to e^3 \approx 20.086$$
>
> > [!success] Answer
> > (a) $\boxed{e}$ (b) $\boxed{e^3}$. In the take-home the question is printed with $n \to 0$; the intended limit is $n \to \infty$, whose answer is $e$.[^n-limit]

---

## 5. Infinite limits and limits at infinity

### 5.1 Infinite limits and vertical asymptotes

> [!info] Vertical asymptote
> The line $x = a$ is a **vertical asymptote** of $y = f(x)$ if at least one of $\lim_{x\to a^\pm} f(x)$ equals $+\infty$ or $-\infty$.
>
> For a rational function $p(x)/q(x)$ in lowest terms, the vertical asymptotes are the zeros of $q(x)$. A zero of $q$ that cancels with $p$ leaves a **hole** (Section 3), not an asymptote.

A nonzero constant divided by a quantity that tends to zero grows without bound in size; its sign depends on the side *(Capote & Mandawe p. 177)*.[^c-over-u] For $\lim_{x\to a^+}$ and $\lim_{x\to a^-}$ decide the sign from the signs of numerator and denominator on each side.

### 5.2 Limits at infinity and horizontal asymptotes

> [!info] Horizontal asymptote
> The line $y = L$ is a **horizontal asymptote** if $\lim_{x\to\infty} f(x) = L$ or $\lim_{x\to-\infty} f(x) = L$.

> [!tip] Quick fact: rational functions at infinity
> For $f(x) = \dfrac{a_m x^m + \cdots}{b_n x^n + \cdots}$ with $a_m, b_n \ne 0$:
>
> | Degrees | $\displaystyle\lim_{x\to\pm\infty} f(x)$ | Asymptote |
> |---|---|---|
> | $m < n$ | $0$ | horizontal $y = 0$ |
> | $m = n$ | $\dfrac{a_m}{b_n}$ | horizontal $y = a_m/b_n$ |
> | $m = n + 1$ | $\pm\infty$ | slant (oblique) asymptote, found by long division |
> | $m > n + 1$ | $\pm\infty$ | none (the curve grows like a polynomial) |
>
> Constants: $\displaystyle\lim_{u\to\infty}\frac{c}{u} = 0$ and $\displaystyle\lim_{u\to\infty}u = \infty$ *(Capote & Mandawe p. 177)*.

The rule follows by dividing numerator and denominator by $x^n$, the highest power in the denominator, and using $1/x^k \to 0$.

> [!example] Worked Example 15. Equal degrees
> Evaluate $\displaystyle\lim_{x\to\infty}\frac{x^3-2x+9}{2x^3-8}$ *(DAY 10 Lecture #16, Take-Home #24, #29)*.
>
> **Basis.** Divide the numerator and denominator by $x^3$.
>
> $$\frac{x^3-2x+9}{2x^3-8} = \frac{1 - 2/x^2 + 9/x^3}{2 - 8/x^3}$$
> $$\lim_{x\to\infty} = \frac{1-0+0}{2-0} = \frac{1}{2}$$
>
> > [!success] Answer
> > $\boxed{1/2}$

> [!example] Worked Example 16. Numerator of higher degree
> Evaluate $\displaystyle\lim_{x\to\infty}\frac{3x^4-2x^2+7}{5x^3+x-3}$ *(DAY 10 Take-Home #98)*.
>
> **Basis.** Divide by $x^3$.
>
> $$\frac{3x^4-2x^2+7}{5x^3+x-3} = \frac{3x - 2/x + 7/x^3}{5 + 1/x^2 - 3/x^3}$$
> The numerator grows like $3x \to \infty$ while the denominator tends to $5$.
>
> > [!success] Answer
> > The limit is $\boxed{\infty}$ (it does not exist as a number). The options "undefined" and "$3/5$" are traps.

> [!example] Worked Example 17. Horizontal and vertical asymptotes together
> Find all horizontal and vertical asymptotes of $y = \dfrac{2x+1}{x-3}$.
>
> **Horizontal.** Equal degrees: $\displaystyle\lim_{x\to\pm\infty}\frac{2x+1}{x-3} = \frac{2}{1} = 2$, so $y = 2$.
>
> **Vertical.** The denominator vanishes at $x = 3$ and the numerator is $7 \ne 0$ there.
> $$\lim_{x\to3^+}\frac{2x+1}{x-3} = +\infty,\qquad \lim_{x\to3^-}\frac{2x+1}{x-3} = -\infty$$
> (numerator $\to 7 > 0$; denominator is a small positive number on the right and a small negative number on the left).
>
> > [!success] Answer
> > Horizontal asymptote $y = 2$; vertical asymptote $x = 3$.

![[c1-1-05-vertical-and-slant-asymptotes.png|500]]
*$y = (x^2+1)/(x-1)$ has a vertical asymptote at $x = 1$ and approaches the line $y = x + 1$ for large $|x|$.*

> [!example] Worked Example 18. Slant asymptote by long division
> Find the asymptotes of $f(x) = \dfrac{x^2+1}{x-1}$.
>
> **Basis.** Degree of numerator is one more than the denominator: divide.
>
> $$\frac{x^2+1}{x-1} = x + 1 + \frac{2}{x-1}$$
> $$\lim_{x\to\pm\infty}\left[f(x) - (x+1)\right] = \lim_{x\to\pm\infty}\frac{2}{x-1} = 0$$
>
> > [!success] Answer
> > Slant asymptote $y = x + 1$; vertical asymptote $x = 1$ (the numerator is $2 \ne 0$ at $x=1$).

### 5.3 The form $\infty - \infty$ and square roots

When a difference of two unbounded terms contains a square root, multiply by the conjugate; the difference of squares removes the leading terms.

> [!example] Worked Example 19. Conjugate at infinity
> Evaluate $\displaystyle\lim_{x\to\infty}\left(\sqrt{x^2+4x}-x\right)$.
>
> **Basis.** The form is $\infty - \infty$; multiply and divide by $\sqrt{x^2+4x}+x$.
>
> $$\sqrt{x^2+4x}-x = \frac{(x^2+4x)-x^2}{\sqrt{x^2+4x}+x} = \frac{4x}{\sqrt{x^2+4x}+x}$$
> Divide numerator and denominator by $x$ (for $x > 0$, $\sqrt{x^2+4x}/x = \sqrt{1+4/x}$):
> $$\frac{4}{\sqrt{1+4/x}+1}\;\to\;\frac{4}{1+1} = 2$$
> Check at $x = 100$: $\sqrt{10400}-100 = 1.9804$.
>
> > [!success] Answer
> > $\boxed{2}$

> [!example] Worked Example 20. An oscillating function at infinity
> Evaluate $\displaystyle\lim_{x\to\infty}\cos\frac{1}{x}$ *(DAY 10 Take-Home #100)* and $\displaystyle\lim_{x\to\infty}\frac{\sin x}{x}$.
>
> **Basis.** In the first, $1/x \to 0$ and cosine is continuous at $0$.
> $$\lim_{x\to\infty}\cos\frac{1}{x} = \cos 0 = 1$$
> In the second, $-1 \le \sin x \le 1$, so for $x > 0$:
> $$-\frac{1}{x} \le \frac{\sin x}{x} \le \frac{1}{x}\implies\lim_{x\to\infty}\frac{\sin x}{x} = 0$$
>
> > [!success] Answer
> > $\boxed{1}$ and $\boxed{0}$. Do not confuse $\cos(1/x)$ at infinity (limit $1$) with $\cos(1/x)$ at $0$ (no limit).

---

## 6. Continuity

### 6.1 Definition and tests

> [!info] Continuity at a point
> A function $f$ is **continuous at $x = a$** when all three conditions hold:
> 1. $f(a)$ is defined;
> 2. $\lim_{x\to a} f(x)$ exists;
> 3. $\lim_{x\to a} f(x) = f(a)$.
>
> $f$ is **continuous on an interval** when it is continuous at each point of it (at an end point that belongs to the interval, one-sided continuity is used: $\lim_{x\to a^+} f = f(a)$ at a left end, $\lim_{x\to b^-} f = f(b)$ at a right end).

> [!tip] Quick fact
> - Polynomials are continuous everywhere. Rational functions, $\sqrt[n]{x}$, $\sin x$, $\cos x$, $e^x$, $\ln x$ are continuous at every point of their **domains**.
> - Sums, differences, products, quotients (denominator $\neq 0$) and compositions of continuous functions are continuous.
> - Continuity at $a$ means $\lim_{x\to a} f(x) = f(\lim_{x\to a} x)$: the limit may be moved inside the function.

### 6.2 Types of discontinuity

| Type | What fails | Typical example at $x = 0$ |
|---|---|---|
| **Removable** | limit exists but $f(a)$ is undefined or $\ne$ the limit | $\dfrac{x^2-4}{x-2}$ at $x = 2$; redefine $f(a)$ to repair |
| **Jump** | both one-sided limits exist but differ | $\dfrac{\lvert x\rvert}{x}$; unit step |
| **Infinite** | one or both one-sided limits are $\pm\infty$ | $\dfrac{1}{x}$ (vertical asymptote) |
| **Oscillating** | the function does not settle on either side | $\sin\dfrac{1}{x}$ |

![[c1-1-06-types-of-discontinuity.png|560]]
*The four types of discontinuity, each at $x = 0$.*

> [!example] Worked Example 21. Making a piecewise function continuous
> Find the constant $k$ that makes
> $$f(x) = \begin{cases}\dfrac{x^2-9}{x-3}, & x < 3\\[2mm] kx - 3, & x \ge 3\end{cases}$$
> continuous at $x = 3$.
>
> **Basis.** Require left limit = right limit = $f(3)$.
>
> Left: $\displaystyle\lim_{x\to3^-}\frac{(x-3)(x+3)}{x-3} = \lim_{x\to3^-}(x+3) = 6$.
>
> Right and value: $\displaystyle\lim_{x\to3^+}(kx-3) = 3k-3 = f(3)$.
>
> $$3k - 3 = 6 \implies k = 3$$
>
> > [!success] Answer
> > $\boxed{k = 3}$

### 6.3 The Intermediate Value Theorem and bisection

> [!info] Intermediate Value Theorem (IVT)
> If $f$ is continuous on $[a, b]$ and $N$ is any number strictly between $f(a)$ and $f(b)$, then there is at least one $c$ in $(a, b)$ with $f(c) = N$.
>
> Consequence: if $f$ is continuous on $[a, b]$ and $f(a)$, $f(b)$ have **opposite signs**, then $f$ has a root in $(a, b)$.

The theorem guarantees a root; it does not say how many or where. The **bisection method** locates it: halve the interval, keep the half where the sign changes, and repeat. After $k$ halvings the root is in an interval of length $(b - a)/2^k$.

> [!example] Worked Example 22. A root by the IVT and bisection
> Show that $x^3 + x - 1 = 0$ has a root in $[0, 1]$ and locate it to two decimal places.
>
> **Basis.** $f(x) = x^3 + x - 1$ is a polynomial, hence continuous.
>
> $$f(0) = -1 < 0,\qquad f(1) = 1 > 0$$
> By the IVT there is a root in $(0, 1)$. Bisect:
>
> | Step | $a$ | $b$ | midpoint $m$ | $f(m)$ | keep |
> |---|---|---|---|---|---|
> | 1 | 0 | 1 | 0.5 | $-0.37500$ | $[0.5, 1]$ |
> | 2 | 0.5 | 1 | 0.75 | $+0.17188$ | $[0.5, 0.75]$ |
> | 3 | 0.5 | 0.75 | 0.625 | $-0.13086$ | $[0.625, 0.75]$ |
> | 4 | 0.625 | 0.75 | 0.6875 | $+0.01245$ | $[0.625, 0.6875]$ |
> | 5 | 0.625 | 0.6875 | 0.65625 | $-0.06113$ | $[0.65625, 0.6875]$ |
> | 6 | 0.65625 | 0.6875 | 0.67188 | $-0.02483$ | $[0.67188, 0.6875]$ |
> | 7 | 0.67188 | 0.6875 | 0.67969 | $-0.00631$ | $[0.67969, 0.6875]$ |
> | 8 | 0.67969 | 0.6875 | 0.68359 | $+0.00304$ | $[0.67969, 0.68359]$ |
>
> After 8 steps the root lies in an interval of length $1/2^8 = 0.0039$: between $0.6797$ and $0.6836$.
>
> > [!success] Answer
> > A root exists in $(0, 1)$; the root is $x \approx 0.68$ (more precisely $0.6823$).

---

## 7. Self-checks

> [!question]- 1. A function has $\lim_{x\to4^-}f(x) = 5$ and $\lim_{x\to4^+}f(x) = 5$ but $f(4) = 7$. What is $\lim_{x\to4} f(x)$, and is $f$ continuous at $4$?
> > [!success]- Answer
> > The limit is $5$ because both one-sided limits agree; $f(4)$ is irrelevant to the limit. $f$ is **not** continuous at $4$ because $\lim f \ne f(4)$; the discontinuity is removable.

> [!question]- 2. Substituting $x = 3$ into $\dfrac{x^2-9}{x-3}$ gives $0/0$. Does this mean the limit does not exist?
> > [!success]- Answer
> > No. $0/0$ is indeterminate, not "undefined limit". Cancel $x-3$ to get $x+3$, so the limit is $6$.

> [!question]- 3. Why does $\lim_{x\to0}\dfrac{|x|}{x}$ not exist while $\lim_{x\to0}\dfrac{x^2}{|x|}$ does?
> > [!success]- Answer
> > $|x|/x = +1$ for $x>0$ and $-1$ for $x<0$: unequal one-sided limits. $x^2/|x| = |x|$ for $x \ne 0$, which tends to $0$ from both sides.

> [!question]- 4. Find $\displaystyle\lim_{x\to\infty}\frac{5x^2+3x}{2x^2-7}$ and $\displaystyle\lim_{x\to\infty}\frac{5x+3}{2x^2-7}$.
> > [!success]- Answer
> > Equal degrees: $5/2$. Numerator of lower degree: $0$.

> [!question]- 5. Why can you not apply the product law to $\lim_{x\to0} x\sin(1/x)$?
> > [!success]- Answer
> > The product law needs both limits to exist. $\lim \sin(1/x)$ does not exist (oscillation), so the squeeze theorem with $-|x| \le x\sin(1/x) \le |x|$ is used; the limit is $0$.

> [!question]- 6. A student says "$\lim_{x\to0}\dfrac{\sin 3x}{x} = 1$ because $\sin x/x \to 1$". Correct this.
> > [!success]- Answer
> > The argument of the sine must match the denominator. $\dfrac{\sin 3x}{x} = 3\cdot\dfrac{\sin 3x}{3x} \to 3\cdot 1 = 3$.

> [!question]- 7. $f(x) = \dfrac{x^2-1}{x-1}$ for $x\neq1$. Which value of $f(1)$ makes $f$ continuous at $1$, and what happens if $f(1) = 5$?
> > [!success]- Answer
> > $\lim_{x\to1}(x+1) = 2$, so $f(1) = 2$ makes $f$ continuous. With $f(1) = 5$ the discontinuity is removable: the limit exists ($2$) but differs from the value.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: $0/0$ rational function (factor and cancel)
- **Spot it:** "evaluate $\lim_{x\to a}$" of a polynomial ratio; substitution gives $0/0$.
- **3-Minute Steps:**
  1. Substitute $x = a$. If the denominator is nonzero, stop.
  2. Factor top and bottom (look for $x^2 - a^2$, $x^2 + bx + c$, $x^3 - a^3$).
  3. Cancel $(x - a)$.
  4. Substitute again.
- **Traps & conventions:** the quotient may be printed upside down in the options (Example 8: $1/7$ against $7$); a surviving zero denominator means $\pm\infty$ or DNE, not $0$.
- **Sanity check:** evaluate the original at $x = a \pm 0.001$; it should be near your answer.

### Pattern 2: $0/0$ with a square root (conjugate)
- **Spot it:** $\sqrt{\ }$ plus or minus a constant (or another root) in the numerator or denominator.
- **3-Minute Steps:**
  1. Multiply top and bottom by the conjugate.
  2. Use $(A - B)(A + B) = A^2 - B^2$ to remove the root.
  3. Cancel the zero factor and substitute.
- **Traps & conventions:** conjugate the **top** if the root is in the top; the final value is a fraction such as $1/6$, never $0$.
- **Sanity check:** after rationalizing, the remaining expression has no $0/0$; substitute and compare with the original at $x = a \pm 0.001$.

### Pattern 3: Trigonometric and exponential limits at $0$
- **Spot it:** $\sin kx$, $\tan kx$, $1-\cos kx$, $e^{kx}-1$, $\ln(1+kx)$ at $x\to0$.
- **3-Minute Steps:**
  1. Rewrite so the **argument matches** the denominator (multiply and divide by $k$).
  2. Replace $\sin u/u$, $\tan u/u$, $(e^u-1)/u$, $\ln(1+u)/u$ by $1$ and $(1-\cos u)/u^2$ by $1/2$.
  3. Use identities ($\tan = \sin/\cos$, $1-\cos^2 = \sin^2$) when forms are mixed.
- **Traps & conventions:** radians only; $1 - e^{kx}$ carries a **minus sign** (Example 11); $(1-\cos x)/x \to 0$, not $1/2$.
- **Sanity check:** put $x = 0.01$ in a calculator, in radian mode.

### Pattern 4: Limits at infinity of rational and root expressions
- **Spot it:** $x \to \pm\infty$.
- **3-Minute Steps:**
  1. Compare the degrees of top and bottom (the table of Section 5.2).
  2. Equal degrees: ratio of leading coefficients. Lower degree on top: $0$. Higher on top: $\pm\infty$.
  3. For $\sqrt{\ } - x$ or $\sqrt{\ } - \sqrt{\ }$, multiply by the conjugate, then divide by the highest power.
- **Traps & conventions:** $\sqrt{x^2} = |x|$, so for $x\to-\infty$ the sign flips; $\lim \cos(1/x) = 1$ at infinity.
- **Sanity check:** evaluate at $x = 1000$.

### Pattern 5: Asymptotes
- **Spot it:** "find the asymptotes", "vertical asymptote", "horizontal asymptote".
- **3-Minute Steps:**
  1. Vertical: zeros of the denominator that do not cancel.
  2. Horizontal: limit at $\pm\infty$ by the degree rule.
  3. Slant: if top degree is bottom + 1, divide; the quotient is the line.
- **Traps & conventions:** a canceled zero is a hole, not an asymptote; a function can cross a horizontal asymptote.
- **Sanity check:** sketch the sign of $f$ on each side of each vertical asymptote.

### Pattern 6: Continuity with a parameter, and the IVT
- **Spot it:** "for what value of $k$ is $f$ continuous", "show a root exists".
- **3-Minute Steps:**
  1. Find the left limit, right limit and $f(a)$.
  2. Set all three equal and solve for $k$.
  3. For roots: compute $f(a)$ and $f(b)$; opposite signs plus continuity give a root; bisect to locate.
- **Traps & conventions:** the IVT proves existence only; the function must be continuous on the **closed** interval.
- **Sanity check:** substitute $k$ back into both branches at the join.

---

## Appendix A. Formula sheet

**Limit laws.** $\lim(f\pm g) = L\pm M$; $\lim(cf) = cL$; $\lim fg = LM$; $\lim f/g = L/M$ ($M\ne0$); $\lim f^n = L^n$.

**Definitions.** $\lim_{x\to a}f = L \iff \forall\varepsilon>0\;\exists\delta>0:\ 0<|x-a|<\delta\Rightarrow|f(x)-L|<\varepsilon$. Two-sided limit exists $\iff$ both one-sided limits exist and are equal.

**Special limits.**

| Limit | Value |
|---|---|
| $\lim_{x\to0}\dfrac{\sin x}{x}$, $\lim_{x\to0}\dfrac{\tan x}{x}$ | $1$ |
| $\lim_{x\to0}\dfrac{\sin kx}{kx}$ | $1$ |
| $\lim_{x\to0}\dfrac{1-\cos x}{x}$ | $0$ |
| $\lim_{x\to0}\dfrac{1-\cos x}{x^2}$ | $\dfrac12$ |
| $\lim_{x\to\infty}\left(1+\dfrac1x\right)^x$, $\lim_{x\to0}(1+x)^{1/x}$ | $e$ |
| $\lim_{x\to\infty}\left(1+\dfrac kx\right)^x$ | $e^k$ |
| $\lim_{x\to0}\dfrac{e^x-1}{x}$, $\lim_{x\to0}\dfrac{\ln(1+x)}{x}$ | $1$ |
| $\lim_{x\to0}\dfrac{a^x-1}{x}$ | $\ln a$ |

**Rational function at infinity.** degree top $<$ bottom: $0$; equal: $a_m/b_n$; top $=$ bottom $+1$: slant asymptote by division; larger: $\pm\infty$.

**Constants at infinity.** $\lim_{u\to\infty}c/u = 0$; $\lim_{u\to\infty}u=\infty$ *(Capote & Mandawe p. 177)*.

**Continuity.** $f(a)$ defined, $\lim_{x\to a}f$ exists, and $\lim_{x\to a}f = f(a)$.

**IVT.** $f$ continuous on $[a,b]$, $N$ between $f(a)$ and $f(b)$ $\Rightarrow$ $\exists c\in(a,b)$ with $f(c)=N$. Bisection: interval length after $k$ steps is $(b-a)/2^k$.

**Squeeze.** $g\le f\le h$ near $a$ and $\lim g=\lim h=L$ $\Rightarrow$ $\lim f=L$.

**Indeterminate forms** *(Capote & Mandawe p. 177)*: $\dfrac00$, $\dfrac{\infty}{\infty}$, $0\cdot\infty$, $\infty-\infty$, $0^0$, $\infty^0$, $1^\infty$. Methods for the last five are in [[5. Differentials, Newton-Raphson, and Indeterminate Forms]].

---

## Appendix B. Board traps

1. **$f(a)$ is not the limit.** The value at the point can be anything or undefined.
2. **$0/0$ is not "undefined limit".** It means "keep simplifying".
3. **Inverted quotient.** $\dfrac{x-4}{x^2-x-12}\to\dfrac17$ but $\dfrac{x^2-x-12}{x-4}\to7$; check which one is asked.
4. **Scaling in $\sin kx/x$.** $\dfrac{\sin 3x}{x}\to3$, not $1$.
5. **$1 - e^{kx}$ sign.** $\dfrac{1-e^{kx}}{x}\to-k$.
6. **$\dfrac{1-\cos x}{x}\to0$ but $\dfrac{1-\cos x}{x^2}\to\dfrac12$.** Count the powers.
7. **Radians.** $\sin x/x \to 1$ only when $x$ is in radians.
8. **$n\to0$ versus $n\to\infty$** in $(1+1/n)^n$: the first gives $1$, the second gives $e$.[^n-limit]
9. **Two sides.** $|x|/x$, $4^{1/x}$, $1/x$ at $0$ and $\tan x$ at $\pi/2$ need left and right limits separately.
10. **A canceled factor makes a hole, not an asymptote.**
11. **$\sqrt{x^2} = |x|$.** At $-\infty$ the conjugate trick changes sign.
12. **Higher degree on top** gives $\pm\infty$; it is not "undefined" or a ratio of coefficients.
13. **$\cos(1/x)$:** limit $1$ at $\infty$, **no limit** at $0$.
14. **IVT is an existence theorem** and needs continuity on the closed interval.
15. **"$\infty$ is not a number".** $\lim f = \infty$ says the limit does not exist as a real number; $\infty/\infty$ and $\infty-\infty$ are indeterminate, though $\dfrac{x-4000}{x}\to1$.

---

## Appendix C. Source index

| Source | Location | Used in |
|---|---|---|
| Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 7 | book p. 177 (indeterminate forms, L'Hôpital, limits involving infinity) | Sections 5.1, 5.2; Appendix A |
| Capote & Mandawe, Ch. 7 | book pp. 164-176, 178-184 | not used here (derivative formulas, applications; see packs 2 to 6) |
| DAY 10 Differential Calculus 1, Lecture Problems | problems 15, 16, 17, 94, 98, 100 | Examples 11, 12, 13, 15, 20 |
| DAY 10 Differential Calculus 1, Lecture Problems | problems 1-14, 18-28 | not used here (derivatives, inflection, Newton's method) |
| DAY 10 Differential Calculus 1, Take-Home Problems | problems 5, 6, 24, 29, 30, 31, 33, 34, 54, 56, 57, 58, 98, 100 | Examples 3, 7, 8, 11, 12, 13, 14, 15, 16, 20 |
| DAY 10 Differential Calculus 1, Take-Home Problems | remaining problems | not used here |

[^n-limit]: DAY 10 Take-Home #34 asks for $\lim (1+1/n)^n$ "as $n$ approaches $0$". Taken literally, $\lim_{n\to0^+}(1+1/n)^n = \lim\exp\left(n\ln(1+1/n)\right) = \exp(0) = 1$, and the left-hand limit is not defined for real values near $0^-$ because $1+1/n < 0$. The standard limit defining $e$ is as $n \to \infty$; the options list both $1$ and $e$, so the intended answer depends on the printing. *(DAY 10 Take-Home #34)*
[^c-over-u]: The shorthand "$c/u\to\infty$ as $u\to0$" is true in size only. Its sign depends on the side from which $u\to0$ and on the sign of $c$: $\lim_{x\to0^+}1/x = +\infty$ and $\lim_{x\to0^-}1/x = -\infty$. *(Capote & Mandawe p. 177)*
