---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Calculus 2
semester: 1st Year - 2nd Semester
topic: "Infinite sequences & series"
subtopic: ["Convergence tests, power series & Taylor/Maclaurin series"]
board-subject: MESL
status: unread
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 7 (book p. 178: Infinite Series — Factorial, Maclaurin's Series, Taylor Series)"
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 10 (book pp. 265–270: Series of Constants and Miscellaneous Special Functions)"
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 8 Integral Calculus (book pp. 195–220; reviewed — no series section)"
  - "DAY 12 Integral Calculus 1, Lecture Problems (reviewed — no series items)"
  - "DAY 13 Integral Calculus 2, Lecture Problems (reviewed — no series items)"
tags:
  - Infinite-sequences-and-series
  - Convergence-tests
  - Power-series
  - Taylor-and-Maclaurin-series
  - Binomial-series
  - Non-elementary-integrals
needs:
  - "[[Limits and Continuity]]"
  - "[[Differentials, Newton-Raphson and Indeterminate Forms]]"
  - "[[Foundations of Integration]]"
---

# Sequences and infinite series

> [!abstract] Overview
> - **Section 1 (Sequences and infinite series fundamentals):** limit of a sequence $\{a_n\}$, Squeeze Theorem and Monotonic Sequence Theorem, partial sums $S_N$, and the four benchmark series families (geometric, telescoping, harmonic, and $p$-series).
> - **Section 2 (Convergence tests for positive-term series):** $n$-th Term Test for Divergence, Integral Test with remainder bounds, Direct Comparison Test, and Limit Comparison Test.
> - **Section 3 (Alternating series, absolute convergence, ratio and root tests):** Leibniz Alternating Series Test with $|R_N| \le b_{N+1}$, absolute versus conditional convergence, Riemann Rearrangement Theorem, and the Ratio and Root Tests.
> - **Section 4 (Power series, radius and interval of convergence):** finding the radius $R$ about a center $c$, testing both endpoints $c \pm R$ individually, and term-by-term differentiation and integration.
> - **Section 5 (Taylor and Maclaurin series, Lagrange remainder, and applications):** standard expansions ($e^x, \sin x, \cos x, \ln(1+x), \arctan x, \frac{1}{1-x}$), Lagrange Remainder error bounds, Binomial Series $(1+x)^k$, resolving indeterminate limits, and integrating non-elementary functions.
> - **Review tools:** 10 Python/SymPy-verified worked examples, 7 folded self-checks, the 3-Minute Solving Guide, Appendix A (formula sheet), Appendix B (board traps), and Appendix C (source index).

**Sources.** Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 7 (book p. 178, Section XVI: Infinite Series) and Chapter 10 (book pp. 265–270: Series of Constants and Miscellaneous Special Functions), cited as *Capote & Mandawe p. NN*. Capote and Mandawe Chapter 8 (book pp. 195–220) and the DAY 12 and DAY 13 Lecture Problem handouts contain integration and its geometric/mechanical applications with no infinite-series items. Standard collegiate calculus theory supplies the convergence proofs, test criteria, power-series theory, Lagrange remainder theorem, and binomial-series derivations, along with board-format worked examples built on those relations.

**How to read this pack.** Sections 1 through 3 build the test hierarchy for numerical series (constant terms). Sections 4 and 5 extend series to functions of $x$, covering intervals of convergence, Taylor approximations with error bounds, and series integration. Read the 3-Minute Solving Guide before Appendix A when drilling timed problems.

**Assumed background.** Limits at infinity and Squeeze Theorem ([[Limits and Continuity]]); higher-order derivatives ([[Differentiation Fundamentals and Techniques]]); L'Hôpital's rule and indeterminate forms ([[Differentials, Newton-Raphson and Indeterminate Forms]]); partial fraction decomposition and binomial theorem for positive integers ([[Algebra and Equations]]); finite arithmetic, geometric, and harmonic progressions ([[Sequences, Series, and Progressions]]).

---

## 1. Sequences and infinite series fundamentals

### 1.1 Infinite sequences, Squeeze Theorem, and monotonicity

An **infinite sequence** is a function whose domain is the set of positive integers $\{1, 2, 3, \dots\}$ (or $\{0, 1, 2, \dots\}$), written $\{a_n\}_{n=1}^\infty = (a_1, a_2, a_3, \dots)$ *(Capote & Mandawe p. 178; [[Sequences, Series, and Progressions]])*. Unlike a series, a sequence asks where the individual terms $a_n$ go as $n$ grows without bound, not what happens when those terms are added together.

> [!info] Limit and Convergence of a Sequence
> A sequence $\{a_n\}$ **converges** to a finite real number $L$, written $\lim_{n \to \infty} a_n = L$, if for every $\varepsilon > 0$ there exists an integer $N$ such that $|a_n - L| < \varepsilon$ whenever $n > N$.
>
> If no finite limit exists (because $a_n \to \pm\infty$ or oscillates without settling), the sequence **diverges**.

When $a_n = f(n)$ for a continuous function $f(x)$ defined on $[1, \infty)$, $\lim_{x \to \infty} f(x) = L$ implies $\lim_{n \to \infty} a_n = L$. That bridge lets you apply algebraic limit laws, dominant-term division, and L'Hôpital's rule directly to sequence formulas. Remember that the converse fails: $\sin(\pi n) = 0$ for every integer $n$, whereas $\lim_{x \to \infty} \sin(\pi x)$ does not exist.

Two structural theorems handle sequences whose limits cannot be taken by direct algebra or differentiation:

> [!info] Squeeze Theorem and Monotonic Sequence Theorem
> - **Squeeze (Sandwich) Theorem for Sequences:** If $b_n \le a_n \le c_n$ for all $n \ge N_0$ and $\lim_{n \to \infty} b_n = \lim_{n \to \infty} c_n = L$, then $\lim_{n \to \infty} a_n = L$.
> - **Monotonic Sequence Theorem:** A sequence $\{a_n\}$ is **monotonic** if it is either non-decreasing ($a_{n+1} \ge a_n$) or non-increasing ($a_{n+1} \le a_n$) for all $n$, and **bounded** if there exist constants $m, M$ such that $m \le a_n \le M$. Every bounded, monotonic sequence converges to a finite limit.

The Monotonic Sequence Theorem guarantees convergence even when an explicit formula for the limit is not yet known—most commonly for recursively defined sequences $a_{n+1} = g(a_n)$. Once boundedness and monotonicity establish that $L = \lim_{n \to \infty} a_n$ exists, taking the limit on both sides of $a_{n+1} = g(a_n)$ yields $L = g(L)$.

> [!tip] Quick fact
> - **Factorial notation:** $n! = 1 \cdot 2 \cdot 3 \cdots (n-1)\cdot n$ for integers $n \ge 1$, with $0! = 1$ by definition *(Capote & Mandawe p. 178)*.
> - **Growth-rate hierarchy for sequences ($n \to \infty$, $p, q > 0$, $b > 1$, $c > 1$):** $(\ln n)^p \ll n^q \ll c^n \ll n! \ll n^n$. Any ratio with a faster-growing denominator approaches $0$.
> - **Geometric sequence limit:** $\lim_{n \to \infty} r^n = 0$ if $|r| < 1$, equals $1$ if $r = 1$, and diverges if $r \le -1$ or $r > 1$.

![[c2-5-01.png|560]]
*(a) Squeeze Theorem trapping the oscillating sequence $a_n = \sin(n^2)/n$ between $-1/n$ and $+1/n$ as $n \to \infty$. (b) Partial sums $S_N$ of a convergent geometric series ($r = 1/2$, approaching $1$) versus the divergent harmonic series $H_N$ (growing without bound despite $a_n = 1/n \to 0$).*

> [!example] Worked Example 1. Sequence convergence by algebra, Squeeze Theorem, and monotonicity
> Determine whether each sequence converges or diverges, and find its limit if it converges:  
> **(a)** $a_n = \dfrac{3n^2 - 5n + 2}{2n^2 + 7n - 1}$;  
> **(b)** $a_n = \dfrac{\sin(n^2)}{n}$;  
> **(c)** $a_1 = 1$ and $a_{n+1} = \sqrt{2 + a_n}$ for $n \ge 1$.
>
> **Basis.** Divide by the highest power of $n$ in rational forms, bound bounded trig factors with $|\sin \theta| \le 1$, and use induction plus the Monotonic Sequence Theorem for recursive rules.
>
> **(a) Rational sequence $a_n = \dfrac{3n^2 - 5n + 2}{2n^2 + 7n - 1}$:**
> Divide numerator and denominator by $n^2$:
> $$a_n = \frac{3 - 5/n + 2/n^2}{2 + 7/n - 1/n^2}$$
> Take the limit as $n \to \infty$ (all $1/n$ and $1/n^2$ terms go to $0$):
> $$\lim_{n \to \infty} a_n = \frac{3 - 0 + 0}{2 + 0 - 0} = \frac{3}{2}$$
>
> **(b) Oscillating sequence $a_n = \dfrac{\sin(n^2)}{n}$:**
> Apply the sine bound $-1 \le \sin(n^2) \le 1$ and divide through by $n > 0$:
> $$-\frac{1}{n} \le \frac{\sin(n^2)}{n} \le \frac{1}{n}$$
> Evaluate the outer limits:
> $$\lim_{n \to \infty} \left(-\frac{1}{n}\right) = 0 \qquad \text{and} \qquad \lim_{n \to \infty} \left(\frac{1}{n}\right) = 0$$
> By the Squeeze Theorem, $\lim_{n \to \infty} \dfrac{\sin(n^2)}{n} = 0$ (verified numerically at $n = 1000$: $-0.000350$ inside $[-0.001, 0.001]$).
>
> **(c) Recursive sequence $a_1 = 1$, $a_{n+1} = \sqrt{2 + a_n}$:**
> Show $a_n < 2$ by induction: $a_1 = 1 < 2$; if $a_k < 2$, then $a_{k+1} = \sqrt{2 + a_k} < \sqrt{2 + 2} = 2$. Thus $\{a_n\}$ is bounded above by $2$ (and $a_n \ge 1$ below).
> Show $\{a_n\}$ is increasing by comparing $a_{n+1}^2 - a_n^2$:
> $$a_{n+1}^2 - a_n^2 = (2 + a_n) - a_n^2 = (2 - a_n)(1 + a_n) > 0 \quad (\text{since } 1 \le a_n < 2)$$
> Because $a_n$ and $a_{n+1}$ are positive, $a_{n+1} > a_n$. By the Monotonic Sequence Theorem, a finite limit $L = \lim_{n \to \infty} a_n$ exists with $1 \le L \le 2$.
> Take the limit of $a_{n+1} = \sqrt{2 + a_n}$:
> $$L = \sqrt{2 + L} \implies L^2 - L - 2 = 0 \implies (L - 2)(L + 1) = 0$$
> Reject $L = -1$ because every term is positive. That leaves $L = 2$ (iterates: $1.0, 1.7321, 1.9319, 1.9829, 1.9957, \dots \to 2$).
>
> > [!success] Answer
> > (a) Converges to $\boxed{\dfrac{3}{2}}$  
> > (b) Converges to $\boxed{0}$  
> > (c) Converges to $\boxed{2}$

---

### 1.2 Infinite series and partial sums

Given an infinite sequence $\{a_n\}_{n=1}^\infty$, adding its terms produces an **infinite series**:
$$\sum_{n=1}^{\infty} a_n = a_1 + a_2 + a_3 + \cdots + a_n + \cdots$$
Because an infinite addition cannot be executed directly, its value is defined as the limit of its **partial sums**.

> [!info] Partial Sums and Convergence of an Infinite Series
> For the series $\sum_{n=1}^{\infty} a_n$, the **$N$-th partial sum** $S_N$ is the finite sum of the first $N$ terms:
> $$S_N = \sum_{n=1}^{N} a_n = a_1 + a_2 + \cdots + a_N$$
> - If $\lim_{N \to \infty} S_N = S$ exists as a finite real number, the series **converges** and has **sum** $S$.
> - If $\lim_{N \to \infty} S_N$ does not exist (goes to $\pm\infty$ or oscillates), the series **diverges**.

Changing, adding, or dropping a **finite** number of terms at the beginning of a series changes the numerical value of the sum $S$ (if convergent), but never changes whether the series converges or diverges. Shifting the starting index (for example, from $n = 0$ to $n = 1$ or $n = 2$) leaves convergence status untouched.

> [!warning] Philippine MESL Board Convention vs. Rigorous Calculus
> As noted in [[Sequences, Series, and Progressions]], older Philippine MESL conceptual MCQs sometimes label a sequence whose "succeeding term is greater than the preceding term" a *divergent series*, and one whose "succeeding term is lesser than the preceding term" a *convergent series*. That rule fails mathematically on the harmonic series $\sum 1/n$ (terms decrease, yet the sum diverges to $\infty$). Use the strict $\lim_{N \to \infty} S_N$ definition and the tests in Sections 2–3 for every calculus series problem.[^board-conv-def]

---

### 1.3 Benchmark series: geometric, telescoping, harmonic, and p-series

Four fundamental series families have closed-form sums or immediate convergence rules. Nearly every comparison test in Section 2 compares an unfamiliar series against one of these benchmarks.

#### Geometric series

A **geometric series** multiplies each term by a constant common ratio $r$:
$$\sum_{n=1}^{\infty} a r^{n-1} = a + ar + ar^2 + \cdots = \sum_{n=0}^{\infty} a r^n \qquad (a \neq 0)$$
For $r \neq 1$, the $N$-th partial sum has the exact algebraic formula *(Capote & Mandawe p. 265)*:
$$S_N = \frac{a(1 - r^N)}{1 - r} = \frac{a - r a_N}{1 - r}$$
Letting $N \to \infty$, $r^N \to 0$ if and only if $|r| < 1$. Hence:
$$\sum_{n=0}^{\infty} a r^n = \frac{a}{1 - r} \qquad \text{if and only if } |r| < 1$$
If $|r| \ge 1$, the geometric series diverges because $a r^n$ does not approach $0$.[^capote-r-lt-1]

#### Telescoping series

A **telescoping series** is one whose partial sums cancel pairwise in adjacent terms after algebraic rewriting, most often via partial fraction decomposition *(see [[Algebra and Equations]])* or logarithmic identities. Write $a_n = b_n - b_{n+k}$, expand $S_N$ explicitly until the cancellation pattern is clear, and take $\lim_{N \to \infty} S_N$. Do not blindly assume only the first and last terms survive; when the index step is $k = 2$ (as in $\frac{1}{n} - \frac{1}{n+2}$), **two** terms survive at the front and **two** at the tail.

#### Harmonic series and p-series

The **harmonic series** $\sum_{n=1}^{\infty} \frac{1}{n} = 1 + \frac{1}{2} + \frac{1}{3} + \frac{1}{4} + \cdots$ diverges to $+\infty$ even though $\lim_{n\to\infty} \frac{1}{n} = 0$. Grouping terms in powers of $2$ proves divergence directly:
$$1 + \frac{1}{2} + \underbrace{\left(\frac{1}{3} + \frac{1}{4}\right)}_{> \frac{2}{4} = \frac{1}{2}} + \underbrace{\left(\frac{1}{5} + \frac{1}{6} + \frac{1}{7} + \frac{1}{8}\right)}_{> \frac{4}{8} = \frac{1}{2}} + \cdots > 1 + \frac{1}{2} + \frac{1}{2} + \frac{1}{2} + \cdots = \infty$$
The harmonic series is the $p = 1$ boundary case of the **$p$-series**:
$$\sum_{n=1}^{\infty} \frac{1}{n^p} = 1 + \frac{1}{2^p} + \frac{1}{3^p} + \cdots$$
As proved by the Integral Test in Section 2.2, a **$p$-series converges if $p > 1$ and diverges if $p \le 1$**.

> [!tip] Quick fact
> - **Geometric sum formula:** $S = \dfrac{\text{first term}}{1 - r}$, valid **only when $|r| < 1$** ($-1 < r < 1$). Always check the starting index to find the true first term.
> - **$p$-series threshold:** $\sum_{n=1}^{\infty} \dfrac{1}{n^p}$ **converges iff $p > 1$**, **diverges iff $p \le 1$**.
> - **Key values worth knowing:** $\sum_{n=1}^{\infty} \frac{1}{n^2} = \frac{\pi^2}{6} \approx 1.6449$, whereas $\sum_{n=1}^{\infty} \frac{1}{n}$ diverges slowly ($H_{30} \approx 3.995$, $H_{1000} \approx 7.485$).

> [!example] Worked Example 2. Exact sums of geometric and telescoping series
> Determine whether each series converges; if it converges, find its exact sum:  
> **(a)** $\sum_{n=0}^{\infty} 5\left(-\dfrac{2}{3}\right)^n$ and $\sum_{n=2}^{\infty} \dfrac{3^{n-1}}{4^n}$;  
> **(b)** $\sum_{n=1}^{\infty} \dfrac{1}{n(n + 2)}$.
>
> **Basis.** Identify $a$ and $r$ from the starting term for geometric series; use partial fractions and explicit $S_N$ cancellation for telescoping series.
>
> **(a) Geometric series:**
> For $\sum_{n=0}^{\infty} 5(-2/3)^n$, the first term ($n = 0$) is $a = 5$ and the ratio is $r = -\frac{2}{3}$. Since $|r| = \frac{2}{3} < 1$, it converges:
> $$S = \frac{5}{1 - (-2/3)} = \frac{5}{5/3} = 3$$
> For $\sum_{n=2}^{\infty} \dfrac{3^{n-1}}{4^n}$, evaluate the first term at $n = 2$ and extract the ratio $r$:
> $$a = \frac{3^{2-1}}{4^2} = \frac{3}{16}, \qquad r = \frac{3}{4}$$
> Since $|r| = \frac{3}{4} < 1$, it converges:
> $$S = \frac{3/16}{1 - 3/4} = \frac{3/16}{1/4} = \frac{3}{4}$$
>
> **(b) Telescoping series $\sum_{n=1}^{\infty} \dfrac{1}{n(n + 2)}$:**
> Decompose the $n$-th term into partial fractions:
> $$\frac{1}{n(n + 2)} = \frac{A}{n} + \frac{B}{n + 2} \implies 1 = A(n + 2) + Bn \implies A = \frac{1}{2},\; B = -\frac{1}{2}$$
> Write the $N$-th partial sum ($N \ge 2$) and display the overlapping cancellation:
> $$S_N = \frac{1}{2}\left[\left(1 - \frac{1}{3}\right) + \left(\frac{1}{2} - \frac{1}{4}\right) + \left(\frac{1}{3} - \frac{1}{5}\right) + \cdots + \left(\frac{1}{N-1} - \frac{1}{N+1}\right) + \left(\frac{1}{N} - \frac{1}{N+2}\right)\right]$$
> Cancel all interior pairs; two terms survive at the start and two at the end:
> $$S_N = \frac{1}{2}\left(1 + \frac{1}{2} - \frac{1}{N + 1} - \frac{1}{N + 2}\right) = \frac{3}{4} - \frac{1}{2(N + 1)} - \frac{1}{2(N + 2)}$$
> Take the limit as $N \to \infty$:
> $$S = \lim_{N \to \infty} S_N = \frac{3}{4} - 0 - 0 = \frac{3}{4}$$
>
> > [!success] Answer
> > (a) $\boxed{3}$ and $\boxed{\dfrac{3}{4}}$  
> > (b) Converges to $\boxed{\dfrac{3}{4}}$

---

## 2. Convergence tests for positive-term series

### 2.1 The n-th Term Test for Divergence

Before attempting any sophisticated test, inspect the limit of the $n$-th term $a_n$. If $\sum_{n=1}^{\infty} a_n$ converges to $S$, then $a_N = S_N - S_{N-1} \to S - S = 0$. Contrapositively, a series whose terms fail to approach $0$ cannot possibly have a finite sum.

> [!info] $n$-th Term Test for Divergence
> If $\lim_{n \to \infty} a_n \neq 0$ or $\lim_{n \to \infty} a_n$ does not exist, then the series $\sum_{n=1}^{\infty} a_n$ **diverges**.
>
> If $\lim_{n \to \infty} a_n = 0$, **the test is inconclusive**: the series may either converge ($\sum 1/n^2$) or diverge ($\sum 1/n$).

> [!tip] Quick fact
> - **Never conclude convergence from $\lim_{n\to\infty} a_n = 0$:** $\lim a_n = 0$ is a **necessary** condition for convergence, never a **sufficient** one.
> - **Immediate divergence triggers:** $\sum \frac{n}{2n+1}$ ($a_n \to \frac{1}{2} \neq 0$), $\sum (-1)^n$ ($a_n$ oscillates, DNE), and $\sum \left(1 + \frac{1}{n}\right)^n$ ($a_n \to e \neq 0$) all fail the $n$-th Term Test in one line.

---

### 2.2 The Integral Test and remainder bounds

When the terms $a_n = f(n)$ come from a continuous, positive, decreasing function $f(x)$, the series sum and the improper integral $\int_1^\infty f(x)\,dx$ bound each other via left and right Riemann rectangles.

> [!info] The Integral Test
> Suppose $f(x)$ is **continuous**, **positive** ($f(x) > 0$), and **decreasing** ($f'(x) \le 0$) on $[k, \infty)$ for some integer $k \ge 1$, with $a_n = f(n)$. Then:
> $$\sum_{n=k}^{\infty} a_n \quad \text{and} \quad \int_{k}^{\infty} f(x)\,dx$$
> **either both converge or both diverge.** (Note: the value of the integral is *not* equal to the sum of the series.)

As illustrated in Figure 2(a), comparing areas on $[1, \infty)$ gives:
$$\int_{1}^{N+1} f(x)\,dx \le \sum_{n=1}^{N} f(n) \le f(1) + \int_{1}^{N} f(x)\,dx$$
Applying the Integral Test to $f(x) = x^{-p}$ ($p > 0$) proves the **$p$-series rule**:
$$\int_{1}^{\infty} x^{-p}\,dx = \begin{cases} \dfrac{1}{p - 1} < \infty & \text{if } p > 1 \quad (\text{converges}) \\ \infty & \text{if } 0 < p \le 1 \quad (\text{diverges}) \end{cases}$$
(And for $p \le 0$, $n^{-p} \not\to 0$, so the $n$-th Term Test already gives divergence.)

When a series $\sum_{n=1}^\infty a_n$ converges by the Integral Test, the **remainder (tail error)** after $N$ terms is $R_N = S - S_N = \sum_{n=N+1}^{\infty} a_n$. Shifting the rectangle inequalities to $[N, \infty)$ traps $R_N$ between two improper integrals:

> [!info] Integral Test Remainder Estimate
> If $\sum_{n=1}^{\infty} a_n$ converges with $a_n = f(n)$ positive, continuous, and decreasing on $[N, \infty)$, then the remainder $R_N = S - S_N$ satisfies:
> $$\int_{N+1}^{\infty} f(x)\,dx \le R_N \le \int_{N}^{\infty} f(x)\,dx$$
> Adding $S_N$ across all three parts yields a tight bracket for the exact sum $S$:
> $$S_N + \int_{N+1}^{\infty} f(x)\,dx \le S \le S_N + \int_{N}^{\infty} f(x)\,dx$$

![[c2-5-02.png|560]]
*(a) Right-endpoint rectangles of area $\sum_{n=2}^6 a_n$ lie entirely below $y = 1/x^2$, which shows convergence when $\int_1^\infty f(x)\,dx$ is finite. (b) Exact remainder $R_N$ of $\sum 1/n^3$ trapped between $\frac{1}{2(N+1)^2}$ and $\frac{1}{2N^2}$ (Worked Example 3b).*

> [!tip] Quick fact
> - **Integral $\neq$ sum:** $\int_1^\infty x^{-2}\,dx = 1$, whereas $\sum_{n=1}^\infty n^{-2} = \frac{\pi^2}{6} \approx 1.6449$. The Integral Test tests **convergence** and bounds the **tail**; it does not evaluate the sum.
> - **Use the lower + upper remainder squeeze** when estimating a slow-converging positive series: the midpoint of $\left[S_N + \int_{N+1}^\infty f, \; S_N + \int_N^\infty f\right]$ cuts the worst-case error in half.

> [!example] Worked Example 3. Integral Test and remainder estimate
> **(a)** Test $\sum_{n=2}^{\infty} \dfrac{1}{n(\ln n)^2}$ for convergence.  
> **(b)** Approximate $S = \sum_{n=1}^{\infty} \dfrac{1}{n^3}$ using $S_4$, bound the remainder $R_4$, and give the improved bracket for $S$.
>
> **Basis.** Verify that $f(x)$ is continuous, positive, and decreasing before integrating; evaluate improper integrals as limits $\lim_{b \to \infty} \int^b$.
>
> **(a) Convergence of $\sum_{n=2}^{\infty} \dfrac{1}{n(\ln n)^2}$:**
> Let $f(x) = \dfrac{1}{x(\ln x)^2}$ on $[2, \infty)$. Since $x > 0$ and $\ln x > \ln 2 > 0$, $f$ is continuous and positive. Both $x$ and $(\ln x)^2$ are strictly increasing, so $f(x)$ is strictly decreasing on $[2, \infty)$.
> Evaluate the improper integral using $u = \ln x$, $du = \frac{1}{x}\,dx$:
> $$\int_{2}^{\infty} \frac{dx}{x(\ln x)^2} = \lim_{b \to \infty} \left[-\frac{1}{\ln x}\right]_{2}^{b} = \lim_{b \to \infty} \left(-\frac{1}{\ln b} + \frac{1}{\ln 2}\right) = \frac{1}{\ln 2} \approx 1.4427 < \infty$$
> Because the integral converges, the series converges by the Integral Test.
>
> **(b) Remainder bound and sum bracket for $S = \sum_{n=1}^{\infty} \dfrac{1}{n^3}$ at $N = 4$:**
> Compute $S_4$ exactly:
> $$S_4 = 1 + \frac{1}{8} + \frac{1}{27} + \frac{1}{64} = \frac{1728 + 216 + 64 + 27}{1728} = \frac{2035}{1728} \approx 1.177662$$
> Compute the lower and upper remainder integrals for $f(x) = x^{-3}$:
> $$\int_{5}^{\infty} x^{-3}\,dx = \left[-\frac{1}{2x^2}\right]_{5}^{\infty} = \frac{1}{2(25)} = \frac{1}{50} = 0.020000$$
> $$\int_{4}^{\infty} x^{-3}\,dx = \left[-\frac{1}{2x^2}\right]_{4}^{\infty} = \frac{1}{2(16)} = \frac{1}{32} = 0.031250$$
> Trap $S = S_4 + R_4$:
> $$1.177662 + 0.020000 \le S \le 1.177662 + 0.031250 \implies 1.197662 \le S \le 1.208912$$
> The midpoint of this bracket is $1.203287$ (within $0.00123$ of the true value $\zeta(3) \approx 1.202057$).
>
> > [!success] Answer
> > (a) $\boxed{\text{Converges}}$ (integral $= 1/\ln 2 \approx 1.4427$)  
> > (b) $S_4 = \boxed{\dfrac{2035}{1728} \approx 1.17766}$, $\boxed{0.02000 \le R_4 \le 0.03125}$, and $\boxed{1.19766 \le S \le 1.20891}$

---

### 2.3 Direct Comparison and Limit Comparison Tests

Integrals are often messy or non-elementary, whereas comparing the general term $a_n$ against a clean $p$-series or geometric series takes seconds.

> [!info] Direct Comparison Test (DCT)
> Let $0 \le a_n \le b_n$ for all $n \ge N_0$ (both series have eventually non-negative terms):
> - If $\sum b_n$ **converges**, then the smaller series $\sum a_n$ **converges**.
> - If $\sum a_n$ **diverges**, then the larger series $\sum b_n$ **diverges**.
>
> (Note: being smaller than a divergent series, or larger than a convergent series, proves **nothing**.)

When the inequality in DCT goes the wrong way (such as $\frac{1}{n^2 - 1} > \frac{1}{n^2}$ when trying to prove convergence), switch immediately to the **Limit Comparison Test**, which ignores lower-order terms and constants without needing inequality algebra.

> [!info] Limit Comparison Test (LCT)
> Let $a_n > 0$ and $b_n > 0$ for all $n \ge N_0$, and compute $L = \lim_{n \to \infty} \dfrac{a_n}{b_n}$:
> - **Main case ($0 < L < \infty$):** $\sum a_n$ and $\sum b_n$ **either both converge or both diverge**.
> - **Boundary case ($L = 0$):** if $\sum b_n$ **converges**, then $\sum a_n$ **converges**.
> - **Boundary case ($L = \infty$):** if $\sum b_n$ **diverges**, then $\sum a_n$ **diverges**.

To pick the comparison series $b_n$ for an algebraic fraction, keep only the **highest power of $n$** in the numerator and the **highest power of $n$** in the denominator.

> [!tip] Quick fact
> - **LCT shortcut for rational/radical terms:** $\dfrac{c_k n^k + \cdots}{d_m n^m + \cdots}$ behaves like $n^{k - m}$. Compare with $b_n = \dfrac{1}{n^{m - k}}$ ($p = m - k$); it converges iff $m - k > 1$.
> - **Trig/log small-argument comparison:** Since $\lim_{u\to 0}\frac{\sin u}{u} = 1$, $\sum \sin(1/n)$ and $\sum \tan(1/n)$ behave identically to $\sum (1/n)$ by LCT and therefore **diverge**.

> [!example] Worked Example 4. Direct Comparison and Limit Comparison Tests
> Test each series for convergence or divergence:  
> **(a)** $\sum_{n=1}^{\infty} \dfrac{\cos^2 n}{n^2 + 3}$;  
> **(b)** $\sum_{n=1}^{\infty} \dfrac{2n + 1}{\sqrt{n^5 + 4n + 1}}$;  
> **(c)** $\sum_{n=1}^{\infty} \sin\!\left(\dfrac{1}{n}\right)$.
>
> **Basis.** Use bounded inequalities ($0 \le \cos^2 n \le 1$) for DCT, and match dominant powers or small-angle limits for LCT.
>
> **(a) $\sum_{n=1}^{\infty} \dfrac{\cos^2 n}{n^2 + 3}$ (Direct Comparison Test):**
> Because $0 \le \cos^2 n \le 1$ and $n^2 + 3 > n^2 > 0$:
> $$0 \le \frac{\cos^2 n}{n^2 + 3} \le \frac{1}{n^2}$$
> The dominating series $\sum_{n=1}^{\infty} \dfrac{1}{n^2}$ is a convergent $p$-series ($p = 2 > 1$). By the Direct Comparison Test, $\sum \dfrac{\cos^2 n}{n^2 + 3}$ **converges**.
>
> **(b) $\sum_{n=1}^{\infty} \dfrac{2n + 1}{\sqrt{n^5 + 4n + 1}}$ (Limit Comparison Test):**
> Identify the dominant powers: numerator $\sim 2n^1$, denominator $\sim \sqrt{n^5} = n^{5/2}$, so the ratio scales as $\frac{n}{n^{5/2}} = n^{-3/2}$. Choose the convergent $p$-series $b_n = \dfrac{1}{n^{3/2}}$ ($p = \frac{3}{2} > 1$).
> Compute $L = \lim_{n \to \infty} \dfrac{a_n}{b_n}$:
> $$L = \lim_{n \to \infty} \frac{(2n + 1) n^{3/2}}{\sqrt{n^5 + 4n + 1}} = \lim_{n \to \infty} \frac{2n^{5/2} + n^{3/2}}{\sqrt{n^5 + 4n + 1}} = \lim_{n \to \infty} \frac{2 + n^{-1}}{\sqrt{1 + 4n^{-4} + n^{-5}}} = \frac{2}{1} = 2$$
> Since $0 < L = 2 < \infty$ and $\sum b_n$ converges, $\sum a_n$ **converges** by LCT.
>
> **(c) $\sum_{n=1}^{\infty} \sin\!\left(\dfrac{1}{n}\right)$ (Limit Comparison Test):**
> For $n \ge 1$, $0 < \frac{1}{n} \le 1 < \pi$, so $\sin(1/n) > 0$. Compare with the divergent harmonic series $b_n = \dfrac{1}{n}$ ($p = 1$):
> $$L = \lim_{n \to \infty} \frac{\sin(1/n)}{1/n} = \lim_{u \to 0^+} \frac{\sin u}{u} = 1$$
> Since $0 < L = 1 < \infty$ and $\sum \dfrac{1}{n}$ diverges, $\sum \sin\!\left(\dfrac{1}{n}\right)$ **diverges** by LCT.
>
> > [!success] Answer
> > (a) $\boxed{\text{Converges}}$ (DCT with $\sum 1/n^2$)  
> > (b) $\boxed{\text{Converges}}$ (LCT with $\sum 1/n^{3/2}$, $L = 2$)  
> > (c) $\boxed{\text{Diverges}}$ (LCT with $\sum 1/n$, $L = 1$)

---

## 3. Alternating series, absolute convergence, ratio and root tests

### 3.1 Alternating Series Test (Leibniz Criterion) and remainder bound

Series whose terms alternate strictly in sign take the form:
$$\sum_{n=1}^{\infty} (-1)^{n-1} b_n = b_1 - b_2 + b_3 - b_4 + \cdots \qquad \text{or} \qquad \sum_{n=1}^{\infty} (-1)^n b_n \qquad (b_n > 0)$$
Sign alternation causes consecutive terms to partially cancel, allowing series to converge even when $\sum b_n$ diverges (such as the alternating harmonic series).

> [!info] Alternating Series Test (Leibniz Criterion) and Error Bound
> An alternating series $\sum_{n=1}^{\infty} (-1)^{n-1} b_n$ with $b_n > 0$ **converges** if both conditions hold:
> 1. **Monotonic decrease (eventually):** $b_{n+1} \le b_n$ for all $n \ge N_0$.
> 2. **Zero limit:** $\lim_{n \to \infty} b_n = 0$.
>
> **Alternating Series Remainder Bound:** When both conditions hold for all $n \ge 1$, the partial sums oscillate around the exact sum $S$, and the error after $N$ terms is strictly bounded by the **first omitted term**:
> $$|R_N| = |S - S_N| \le b_{N+1}$$
> Moreover, the sign of $S - S_N$ matches the sign of the $(N+1)$-th term.

Verify $b_{n+1} \le b_n$ by checking either $b_{n+1} - b_n \le 0$ or $f'(x) \le 0$ for $f(n) = b_n$. If $\lim_{n\to\infty} b_n \neq 0$, the alternating series diverges by the $n$-th Term Test (not because the AST "failed," since $a_n = (-1)^{n-1}b_n$ itself fails to approach $0$).

> [!tip] Quick fact
> - **Error $\le$ first neglected term:** for any alternating series satisfying $b_{n+1} \le b_n$ and $b_n \to 0$, finding how many terms give error $< \varepsilon$ requires solving **$b_{N+1} < \varepsilon$** (not $b_N < \varepsilon$).
> - **Bracket property:** $S_1 > S > S_2$, $S_3 > S > S_4$, and so on—every odd partial sum is an upper bound and every even partial sum is a lower bound (when $b_1 > 0$ starts positive).

![[c2-5-03.png|560]]
*(a) Partial sums $S_N$ of the alternating harmonic series oscillating above and below $S = \ln 2$, with $|R_N| \le b_{N+1}$. (b) Log-scale error decay for $\sum (-1)^{n-1}/n^4$ (Worked Example 5b), where $b_7 = 1/2401 \approx 4.16 \times 10^{-4}$ drops below the $0.0005$ tolerance at $N = 6$ terms.*

---

### 3.2 Absolute convergence, conditional convergence, and rearrangement

When a series contains both positive and negative terms (whether strictly alternating or irregular, like $\sum \frac{\sin n}{n^2}$), testing the series of absolute values separates two fundamentally different types of convergence.

> [!info] Absolute and Conditional Convergence
> - A series $\sum a_n$ is **absolutely convergent** if $\sum |a_n|$ converges.
> - A series $\sum a_n$ is **conditionally convergent** if $\sum a_n$ converges, **but** $\sum |a_n|$ diverges.
> - **Absolute Convergence Theorem:** Every absolutely convergent series converges ($\sum |a_n| \text{ conv.} \implies \sum a_n \text{ conv.}$).

The difference between absolute and conditional convergence matters when terms are reordered:

> [!info] Riemann Rearrangement Theorem
> - **Absolutely convergent series:** Every rearrangement of the terms converges to the **exact same sum**.
> - **Conditionally convergent series:** Rearranging the order of summation can change the sum to **any prescribed real number**, or even make the series diverge.

For example, the alternating harmonic series $1 - \frac{1}{2} + \frac{1}{3} - \frac{1}{4} + \cdots = \ln 2$ is conditionally convergent (since $\sum 1/n$ diverges). Grouping two negative terms after each positive term gives $1 - \frac{1}{2} - \frac{1}{4} + \frac{1}{3} - \frac{1}{6} - \frac{1}{8} + \cdots = \frac{1}{2}\ln 2$. Never reorder terms of a conditionally convergent series.

> [!example] Worked Example 5. Conditional convergence and alternating-series error bound
> **(a)** Classify $\sum_{n=1}^{\infty} \dfrac{(-1)^{n-1}}{\sqrt{n + 1}}$ as absolutely convergent, conditionally convergent, or divergent.  
> **(b)** How many terms $N$ of $S = \sum_{n=1}^{\infty} \dfrac{(-1)^{n-1}}{n^4}$ are needed to approximate $S$ within an error strictly less than $0.0005$? Compute $S_N$.
>
> **Basis.** Test $\sum |a_n|$ first for absolute convergence; if $\sum |a_n|$ diverges, apply AST to $\sum a_n$ and solve $b_{N+1} < \varepsilon$ for the minimum $N$.
>
> **(a) Classification of $\sum_{n=1}^{\infty} \dfrac{(-1)^{n-1}}{\sqrt{n + 1}}$:**
> Check absolute convergence by testing $\sum_{n=1}^{\infty} \left|\dfrac{(-1)^{n-1}}{\sqrt{n + 1}}\right| = \sum_{n=1}^{\infty} \dfrac{1}{\sqrt{n + 1}}$:
> Compare with the $p$-series $\sum \dfrac{1}{n^{1/2}}$ ($p = \frac{1}{2} \le 1$, diverges) via LCT:
> $$\lim_{n \to \infty} \frac{1/\sqrt{n + 1}}{1/\sqrt{n}} = \lim_{n \to \infty} \sqrt{\frac{n}{n + 1}} = 1 > 0$$
> Thus $\sum |a_n|$ **diverges**, so the series is not absolutely convergent.
> Now apply AST to $b_n = \dfrac{1}{\sqrt{n + 1}} > 0$:
> 1. Decreasing: $\sqrt{n + 2} > \sqrt{n + 1} \implies b_{n+1} = \dfrac{1}{\sqrt{n + 2}} < \dfrac{1}{\sqrt{n + 1}} = b_n$.
> 2. Zero limit: $\lim_{n \to \infty} \dfrac{1}{\sqrt{n + 1}} = 0$.
> Both AST conditions hold, so the series converges. Because $\sum a_n$ converges while $\sum |a_n|$ diverges, it is **conditionally convergent**.
>
> **(b) Minimum $N$ for $\sum_{n=1}^{\infty} \dfrac{(-1)^{n-1}}{n^4}$ with $|R_N| < 0.0005$:**
> Here $b_n = \dfrac{1}{n^4}$ is positive, strictly decreasing, and $\to 0$, so $|R_N| \le b_{N+1} = \dfrac{1}{(N + 1)^4}$. Require:
> $$\frac{1}{(N + 1)^4} < 0.0005 = \frac{1}{2000} \implies (N + 1)^4 > 2000$$
> Test integer values: $6^4 = 1296 < 2000$, while $7^4 = 2401 > 2000$. Hence $N + 1 = 7 \implies N = 6$ terms suffice, with bound $b_7 = \frac{1}{2401} \approx 0.0004165 < 0.0005$.
> Compute $S_6$:
> $$S_6 = 1 - \frac{1}{16} + \frac{1}{81} - \frac{1}{256} + \frac{1}{625} - \frac{1}{1296} \approx 0.946768$$
> (Exact sum $S = \frac{7\pi^4}{720} \approx 0.947033$, so the actual error is $|S - S_6| \approx 0.000265 < 0.0004165 < 0.0005$.)
>
> > [!success] Answer
> > (a) $\boxed{\text{Conditionally convergent}}$  
> > (b) Minimum $\boxed{N = 6}$ terms, giving $S_6 \approx \boxed{0.946768}$ (error $\le 0.0004165$)

---

### 3.3 The Ratio Test and Root Test

Factorials ($n!$), exponentials ($c^n$), and $n$-th powers ($(f(n))^n$) cancel cleanly under term ratios or $n$-th roots. Both tests measure the asymptotic geometric ratio of $|a_n|$.

> [!info] The Ratio Test (d'Alembert) and Root Test (Cauchy)
> Let $\sum_{n=1}^{\infty} a_n$ be any series with nonzero terms (for Ratio Test), and compute:
> $$L = \lim_{n \to \infty} \left|\frac{a_{n+1}}{a_n}\right| \quad (\text{Ratio Test}) \qquad \text{or} \qquad L = \lim_{n \to \infty} \sqrt[n]{|a_n|} \quad (\text{Root Test})$$
> - If **$L < 1$**, the series **converges absolutely** (and therefore converges).
> - If **$L > 1$** (including $L = \infty$), the series **diverges**.
> - If **$L = 1$**, the test is **inconclusive**; switch to $p$-series, Integral Test, Comparison, or AST.

Notice why $L = 1$ is inconclusive: both $\sum \frac{1}{n}$ (divergent) and $\sum \frac{1}{n^2}$ (convergent) give $\lim_{n\to\infty} \frac{a_{n+1}}{a_n} = 1$ and $\lim_{n\to\infty} |a_n|^{1/n} = 1$. **Never apply the Ratio or Root Test to a pure rational function of $n$ or a $p$-series**, because it always returns $L = 1$ and wastes exam time.

> [!tip] Quick fact
> - **Ratio vs. Root choice:** Use the **Ratio Test** whenever $a_n$ contains **factorials** ($n!$, $(2n)!$) or mixed $n! \cdot c^n$. Use the **Root Test** whenever the entire term is raised to the $n$-th power (or $n^2$-th power), such as $\left(\frac{2n+3}{3n-1}\right)^n$ or $\frac{1}{(\ln n)^n}$.
> - **Key factorial identity:** $(2(n+1))! = (2n+2)! = (2n+2)(2n+1)(2n)!$. Never simplify $(2n+2)! / (2n)!$ as $2n+2$ alone.

> [!example] Worked Example 6. Ratio Test and Root Test
> Determine whether each series converges absolutely or diverges:  
> **(a)** $\sum_{n=1}^{\infty} \dfrac{n^2 \cdot 3^n}{n!}$;  
> **(b)** $\sum_{n=1}^{\infty} \dfrac{(2n)!}{(n!)^2 \cdot 5^n}$;  
> **(c)** $\sum_{n=1}^{\infty} \left(\dfrac{2n + 3}{3n - 1}\right)^n$ and $\sum_{n=2}^{\infty} \dfrac{1}{(\ln n)^n}$.
>
> **Basis.** Use the Ratio Test when factorials appear and the Root Test when the general term is an $n$-th power.
>
> **(a) $\sum_{n=1}^{\infty} \dfrac{n^2 \cdot 3^n}{n!}$ (Ratio Test):**
> Compute the consecutive ratio limit:
> $$L = \lim_{n \to \infty} \left|\frac{(n+1)^2 \cdot 3^{n+1}}{(n+1)!} \cdot \frac{n!}{n^2 \cdot 3^n}\right| = \lim_{n \to \infty} \left(\frac{n+1}{n}\right)^2 \frac{3}{n + 1} = 1^2 \cdot 0 = 0$$
> Since $L = 0 < 1$, the series **converges absolutely**.
>
> **(b) $\sum_{n=1}^{\infty} \dfrac{(2n)!}{(n!)^2 \cdot 5^n}$ (Ratio Test):**
> Expand $(2n+2)! = (2n+2)(2n+1)(2n)!$ and $((n+1)!)^2 = (n+1)^2 (n!)^2$:
> $$L = \lim_{n \to \infty} \frac{(2n+2)!}{((n+1)!)^2 \cdot 5^{n+1}} \cdot \frac{(n!)^2 \cdot 5^n}{(2n)!} = \lim_{n \to \infty} \frac{(2n+2)(2n+1)}{5(n+1)^2} = \lim_{n \to \infty} \frac{2(2n+1)}{5(n+1)} = \frac{4}{5}$$
> Since $L = \frac{4}{5} < 1$, the series **converges absolutely**.
>
> **(c) Root Test on two $n$-th-power series:**
> For $\sum_{n=1}^{\infty} \left(\dfrac{2n + 3}{3n - 1}\right)^n$:
> $$L = \lim_{n \to \infty} \sqrt[n]{\left|\frac{2n + 3}{3n - 1}\right|^n} = \lim_{n \to \infty} \frac{2n + 3}{3n - 1} = \frac{2}{3} < 1$$
> Since $L = \frac{2}{3} < 1$, it **converges absolutely**.
> For $\sum_{n=2}^{\infty} \dfrac{1}{(\ln n)^n}$:
> $$L = \lim_{n \to \infty} \sqrt[n]{\frac{1}{(\ln n)^n}} = \lim_{n \to \infty} \frac{1}{\ln n} = 0 < 1$$
> Since $L = 0 < 1$, it **converges absolutely**.
>
> > [!success] Answer
> > (a) $\boxed{\text{Converges absolutely}}$ ($L = 0$)  
> > (b) $\boxed{\text{Converges absolutely}}$ ($L = 4/5$)  
> > (c) Both $\boxed{\text{converge absolutely}}$ ($L = 2/3$ and $L = 0$)

---

## 4. Power series, radius and interval of convergence

### 4.1 Power series centered at x = c and radius of convergence

Replacing constant terms with powers of $(x - c)$ defines a **power series**—essentially an infinite polynomial centered at $x = c$:
$$\sum_{n=0}^{\infty} c_n (x - c)^n = c_0 + c_1(x - c) + c_2(x - c)^2 + \cdots$$
For each fixed real number $x$, the power series becomes a numerical series that either converges or diverges. The Ratio or Root Test proves a sharp trichotomy for the domain on which it converges:

> [!info] Convergence Trichotomy and Radius of Convergence ($R$)
> Every power series $\sum_{n=0}^{\infty} c_n (x - c)^n$ satisfies exactly one of three cases:
> 1. **Trivial convergence ($R = 0$):** Converges **only** at the center $x = c$.
> 2. **Everywhere convergent ($R = \infty$):** Converges absolutely for **all** $x \in (-\infty, \infty)$.
> 3. **Finite radius ($0 < R < \infty$):** There exists a **radius of convergence** $R > 0$ such that the series converges absolutely for $|x - c| < R$ (i.e., $c - R < x < c + R$) and diverges for $|x - c| > R$.
>
> When the limit exists, $R$ is given directly by:
> $$R = \lim_{n \to \infty} \left|\frac{c_n}{c_{n+1}}\right| \qquad \text{or} \qquad R = \frac{1}{\lim_{n \to \infty} \sqrt[n]{|c_n|}}$$

---

### 4.2 Testing the endpoints for the interval of convergence

The Ratio and Root Tests guarantee absolute convergence on the open interval $(c - R, c + R)$ and divergence outside $[c - R, c + R]$, **but return $L = 1$ at both endpoints $x = c - R$ and $x = c + R$**. Finding the full **interval of convergence** requires plugging each endpoint directly into the series and applying Section 2 or 3 tests.

Four endpoint combinations are possible when $0 < R < \infty$: $(c - R, c + R)$, $[c - R, c + R)$, $(c - R, c + R]$, or $[c - R, c + R]$. Do not guess the endpoint brackets from the center or from the other endpoint; check both endpoints individually.

> [!tip] Quick fact
> - **Four-step recipe for interval of convergence:** (1) Apply Ratio or Root Test to $|a_{n+1}/a_n| < 1$ to find $|x - c| < R$; (2) solve $c - R < x < c + R$; (3) substitute $x = c - R$ and test the resulting numerical series; (4) substitute $x = c + R$ and test the resulting numerical series.
> - **Gapped powers:** If a power series uses $(x - c)^{2n}$ or $(2x - 1)^n$, do **not** blind-apply $R = |c_n/c_{n+1}|$ without factoring out the coefficient of $x$: apply the Ratio Test directly to $|a_{n+1}/a_n| < 1$ and solve the resulting inequality for $x$.

![[c2-5-04.png|560]]
*Radius $R = 2$ around center $c = 3$ and full interval of convergence $[1, 5)$ for $\sum_{n=1}^\infty \frac{(x-3)^n}{n\cdot 2^n}$ (Worked Example 7): partial sums $S_N(x)$ lock onto the exact logarithmic curve on $[1, 5)$ and blow up at $x = 5$.*

> [!example] Worked Example 7. Radius and interval of convergence with endpoint testing
> Find the radius of convergence $R$ and the complete interval of convergence of:
> $$\sum_{n=1}^{\infty} \frac{(x - 3)^n}{n \cdot 2^n}$$
>
> **Basis.** Use the Ratio Test to isolate $|x - 3| < R$, then substitute $x = 3 - R$ and $x = 3 + R$ separately.
>
> **Step 1 — Apply the Ratio Test to $a_n = \dfrac{(x - 3)^n}{n \cdot 2^n}$:**
> $$L = \lim_{n \to \infty} \left|\frac{(x - 3)^{n+1}}{(n + 1) \cdot 2^{n+1}} \cdot \frac{n \cdot 2^n}{(x - 3)^n}\right| = \lim_{n \to \infty} \frac{n}{n + 1} \cdot \frac{|x - 3|}{2} = \frac{|x - 3|}{2}$$
> Require $L < 1$ for absolute convergence:
> $$\frac{|x - 3|}{2} < 1 \iff |x - 3| < 2 \iff -2 < x - 3 < 2 \iff 1 < x < 5$$
> Thus the radius of convergence is $R = 2$ (centered at $c = 3$).
>
> **Step 2 — Test the left endpoint $x = 1$:**
> Substitute $x = 1$ into the original series ($x - 3 = -2$):
> $$\sum_{n=1}^{\infty} \frac{(-2)^n}{n \cdot 2^n} = \sum_{n=1}^{\infty} \frac{(-1)^n}{n} = -1 + \frac{1}{2} - \frac{1}{3} + \frac{1}{4} - \cdots$$
> This is the alternating harmonic series: $b_n = 1/n > 0$ is strictly decreasing and $\lim_{n\to\infty} 1/n = 0$. By AST, the series **converges** (conditionally) at $x = 1$, so $x = 1$ is **included**.
>
> **Step 3 — Test the right endpoint $x = 5$:**
> Substitute $x = 5$ into the original series ($x - 3 = +2$):
> $$\sum_{n=1}^{\infty} \frac{2^n}{n \cdot 2^n} = \sum_{n=1}^{\infty} \frac{1}{n} = 1 + \frac{1}{2} + \frac{1}{3} + \cdots$$
> This is the harmonic series ($p = 1$), which **diverges**, so $x = 5$ is **excluded**.
>
> > [!success] Answer
> > Radius of convergence $\boxed{R = 2}$; interval of convergence $\boxed{[1, 5)}$

---

### 4.3 Term-by-term differentiation and integration of power series

Inside its open interval of convergence $(c - R, c + R)$, a power series $f(x) = \sum_{n=0}^{\infty} c_n (x - c)^n$ defines an infinitely differentiable function whose derivative and antiderivative are obtained just like ordinary polynomials:

> [!info] Term-by-Term Differentiation and Integration Theorem
> If $f(x) = \sum_{n=0}^{\infty} c_n (x - c)^n$ has radius of convergence $R > 0$, then on $(c - R, c + R)$:
> 1. **Differentiation:**
> $$f'(x) = \sum_{n=1}^{\infty} n c_n (x - c)^{n-1} = c_1 + 2c_2(x - c) + 3c_3(x - c)^2 + \cdots$$
> 2. **Integration:**
> $$\int f(x)\,dx = C + \sum_{n=0}^{\infty} c_n \frac{(x - c)^{n+1}}{n + 1}$$
> Both the differentiated series and the integrated series keep the **exact same radius of convergence $R$**, though **endpoint convergence can change** (differentiation may lose an endpoint; integration may gain an endpoint).

Notice how dividing by $n + 1$ during integration improves convergence at the boundary (turning $\sum (-1)^n = \text{div}$ into $\sum (-1)^n/(n+1) = \text{conv}$ for $\ln(1+x)$ at $x = 1$), whereas multiplying by $n$ during differentiation can destroy endpoint convergence.

> [!tip] Quick fact
> - **Power-series generation from $\frac{1}{1 - x}$:** Since $\frac{1}{1 - x} = \sum_{n=0}^{\infty} x^n$ ($|x| < 1$):
>   - Replacing $x \to -x^2$ and integrating gives $\arctan x = \sum_{n=0}^{\infty} \frac{(-1)^n x^{2n+1}}{2n + 1}$ ($|x| \le 1$).
>   - Differentiating gives $\frac{1}{(1 - x)^2} = \sum_{n=1}^{\infty} n x^{n-1}$, so $\sum_{n=1}^{\infty} n x^n = \frac{x}{(1 - x)^2}$ ($|x| < 1$).

> [!example] Worked Example 8. Generating series and summing numeric series by calculus
> **(a)** Starting from the geometric series $\dfrac{1}{1 + t} = \sum_{n=0}^{\infty} (-1)^n t^n$ ($|t| < 1$), integrate term-by-term to derive the Maclaurin series for $\ln(1 + x)$ and test its endpoints.  
> **(b)** Use term-by-term differentiation of $\dfrac{1}{1 - x} = \sum_{n=0}^{\infty} x^n$ ($|x| < 1$) to evaluate the exact sums $\sum_{n=1}^{\infty} n\left(\dfrac{1}{3}\right)^n$ and $\sum_{n=1}^{\infty} n^2\left(\dfrac{1}{2}\right)^n$.
>
> **Basis.** Integrate or differentiate the geometric power series inside $|x| < 1$, determine any integration constant at the center $x = 0$, and test endpoints separately after integrating.
>
> **(a) Deriving $\ln(1 + x)$ on $(-1, 1]$:**
> Integrate both sides from $t = 0$ to $t = x$ ($|x| < 1$):
> $$\ln(1 + x) = \int_{0}^{x} \frac{dt}{1 + t} = \int_{0}^{x} \left(\sum_{n=0}^{\infty} (-1)^n t^n\right) dt = \sum_{n=0}^{\infty} (-1)^n \frac{x^{n+1}}{n + 1} = x - \frac{x^2}{2} + \frac{x^3}{3} - \frac{x^4}{4} + \cdots$$
> Radius remains $R = 1$. Test endpoints:
> - At $x = 1$: $1 - \frac{1}{2} + \frac{1}{3} - \frac{1}{4} + \cdots$ converges by AST (by Abel's Theorem, its sum equals $\ln(1 + 1) = \ln 2 \approx 0.69315$).
> - At $x = -1$: $-1 - \frac{1}{2} - \frac{1}{3} - \cdots = -\sum \frac{1}{n}$, which diverges (negative harmonic series).
> Thus the interval of convergence for $\ln(1 + x)$ is $(-1, 1]$.
>
> **(b) Evaluating $\sum_{n=1}^{\infty} n\left(\dfrac{1}{3}\right)^n$ and $\sum_{n=1}^{\infty} n^2\left(\dfrac{1}{2}\right)^n$:**
> Differentiate $\dfrac{1}{1 - x} = \sum_{n=0}^{\infty} x^n$ ($|x| < 1$):
> $$\frac{1}{(1 - x)^2} = \sum_{n=1}^{\infty} n x^{n-1} \implies \frac{x}{(1 - x)^2} = \sum_{n=1}^{\infty} n x^n \qquad (|x| < 1)$$
> Substitute $x = \frac{1}{3}$ (inside $|x| < 1$):
> $$\sum_{n=1}^{\infty} n\left(\frac{1}{3}\right)^n = \frac{1/3}{(1 - 1/3)^2} = \frac{1/3}{4/9} = \frac{3}{4}$$
> For $\sum n^2 x^n$, differentiate $\dfrac{x}{(1 - x)^2} = \sum_{n=1}^{\infty} n x^n$ a second time and multiply by $x$:
> $$\frac{d}{dx}\left[\frac{x}{(1 - x)^2}\right] = \frac{(1 - x)^2 - x \cdot 2(1 - x)(-1)}{(1 - x)^4} = \frac{1 + x}{(1 - x)^3} = \sum_{n=1}^{\infty} n^2 x^{n-1}$$
> Multiply by $x$ and evaluate at $x = \frac{1}{2}$:
> $$\sum_{n=1}^{\infty} n^2 x^n = \frac{x(1 + x)}{(1 - x)^3} \implies \sum_{n=1}^{\infty} n^2\left(\frac{1}{2}\right)^n = \frac{\frac{1}{2}\left(\frac{3}{2}\right)}{\left(\frac{1}{2}\right)^3} = \frac{3/4}{1/8} = 6$$
>
> > [!success] Answer
> > (a) $\boxed{\ln(1+x) = \sum_{n=1}^{\infty} (-1)^{n-1}\dfrac{x^n}{n}}$ on $\boxed{(-1, 1]}$ (with $\sum \frac{(-1)^{n-1}}{n} = \ln 2$)  
> > (b) $\boxed{\dfrac{3}{4}}$ and $\boxed{6}$

---

## 5. Taylor and Maclaurin series, Lagrange remainder, and applications

### 5.1 Taylor and Maclaurin expansions

If a function $f(x)$ equals a power series $\sum_{n=0}^{\infty} c_n (x - a)^n$ on an open interval around $a$, differentiating $k$ times and setting $x = a$ isolates $f^{(k)}(a) = k!\,c_k$, so $c_k = \dfrac{f^{(k)}(a)}{k!}$.

> [!info] Taylor Series and Maclaurin Series
> Suppose $f$ has derivatives of all orders at $x = a$.
> - The **Taylor series** of $f$ centered at $x = a$ is *(Capote & Mandawe p. 178)*:
> $$f(x) = f(a) + f'(a)(x - a) + \frac{f''(a)}{2!}(x - a)^2 + \cdots + \frac{f^{(n)}(a)}{n!}(x - a)^n + \cdots = \sum_{n=0}^{\infty} \frac{f^{(n)}(a)}{n!}(x - a)^n$$
> - When centered at $a = 0$, it is called the **Maclaurin series** *(Capote & Mandawe p. 178)*:
> $$f(x) = f(0) + f'(0)x + \frac{f''(0)}{2!}x^2 + \cdots + \frac{f^{(n)}(0)}{n!}x^n + \cdots = \sum_{n=0}^{\infty} \frac{f^{(n)}(0)}{n!}x^n$$
> - Truncating after degree $n$ yields the **$n$-th degree Taylor polynomial** $T_n(x) = \sum_{k=0}^{n} \frac{f^{(k)}(a)}{k!}(x - a)^k$.

Six Maclaurin series appear constantly across engineering math, differential equations, and board calculations; memorize them together with their intervals of convergence:

| Function | Maclaurin Series | Interval of Convergence |
|---|---|---|
| $\dfrac{1}{1 - x}$ | $\displaystyle\sum_{n=0}^{\infty} x^n = 1 + x + x^2 + x^3 + \cdots$ | $(-1, 1)$, $R = 1$ |
| $e^x$ | $\displaystyle\sum_{n=0}^{\infty} \frac{x^n}{n!} = 1 + x + \frac{x^2}{2!} + \frac{x^3}{3!} + \cdots$ | $(-\infty, \infty)$, $R = \infty$ |
| $\sin x$ | $\displaystyle\sum_{n=0}^{\infty} \frac{(-1)^n x^{2n+1}}{(2n+1)!} = x - \frac{x^3}{3!} + \frac{x^5}{5!} - \frac{x^7}{7!} + \cdots$ | $(-\infty, \infty)$, $R = \infty$ |
| $\cos x$ | $\displaystyle\sum_{n=0}^{\infty} \frac{(-1)^n x^{2n}}{(2n)!} = 1 - \frac{x^2}{2!} + \frac{x^4}{4!} - \frac{x^6}{6!} + \cdots$ | $(-\infty, \infty)$, $R = \infty$ |
| $\ln(1 + x)$ | $\displaystyle\sum_{n=1}^{\infty} \frac{(-1)^{n-1} x^n}{n} = x - \frac{x^2}{2} + \frac{x^3}{3} - \frac{x^4}{4} + \cdots$ | $(-1, 1]$, $R = 1$ |
| $\arctan x$ | $\displaystyle\sum_{n=0}^{\infty} \frac{(-1)^n x^{2n+1}}{2n + 1} = x - \frac{x^3}{3} + \frac{x^5}{5} - \frac{x^7}{7} + \cdots$ | $[-1, 1]$, $R = 1$ |

*(Standard expansions; compare general formulas in Capote & Mandawe p. 178.)*

> [!tip] Quick fact
> - **Notice the parity and denominators:** $\sin x$ and $\arctan x$ contain only **odd** powers of $x$, while $\cos x$ contains only **even** powers. $\sin x$ and $\cos x$ divide by $(2n+1)!$ and $(2n)!$ (giving $R = \infty$), whereas $\ln(1+x)$ and $\arctan x$ divide by $n$ and $2n+1$ without factorials (giving $R = 1$).
> - **Substitute rather than differentiate:** To expand $e^{-x^2}$, $\sin(2x)$, or $x\cos(x^2)$, substitute directly into the known Maclaurin table instead of taking messy product/chain derivatives.

![[c2-5-05.png|560]]
*(a) Maclaurin polynomials $T_1, T_3, T_5, T_7$ converging globally to $\sin x$ ($R = \infty$). (b) Maclaurin polynomials of $\ln(1+x)$ ($R = 1$): accuracy improves inside $(-1, 1]$, whereas outside $x > 1$ higher-degree polynomials diverge rapidly.*

---

### 5.2 Taylor's Theorem and the Lagrange Remainder

Having a Taylor series does not automatically guarantee that the series converges to $f(x)$ everywhere—you must show that the remainder $R_n(x) = f(x) - T_n(x)$ goes to $0$ as $n \to \infty$, and for finite approximations you need an explicit upper bound on $|R_n(x)|$.

> [!info] Taylor's Theorem with Lagrange Remainder
> If $f$ has $n + 1$ continuous derivatives on an open interval containing $a$ and $x$, then:
> $$f(x) = T_n(x) + R_n(x)$$
> where the **Lagrange Remainder** is:
> $$R_n(x) = \frac{f^{(n+1)}(\xi)}{(n + 1)!}(x - a)^{n+1} \qquad \text{for some } \xi \text{ strictly between } a \text{ and } x$$
> **Lagrange Error Bound:** If $|f^{(n+1)}(t)| \le M$ for all $t$ between $a$ and $x$, then:
> $$|R_n(x)| \le \frac{M}{(n + 1)!}|x - a|^{n+1}$$

Notice the $n = 0$ case of Taylor's Theorem is the Mean Value Theorem ($f(x) - f(a) = f'(\xi)(x - a)$), and the $n = 1$ case gives the exact error of the linear approximation $L(x)$ from [[Differentials, Newton-Raphson and Indeterminate Forms]]: $|f(x) - L(x)| \le \frac{M}{2}|x - a|^2$.

> [!example] Worked Example 9. Taylor polynomial, approximation, and Lagrange error bound
> **(a)** Find the $3$rd-degree Taylor polynomial $T_3(x)$ for $f(x) = \sqrt{x}$ centered at $a = 4$, use it to approximate $\sqrt{4.2}$, and bound the error $|R_3(4.2)|$ using Taylor's Inequality.  
> **(b)** Find the smallest degree $n$ for the Maclaurin polynomial of $e^x$ so that $|R_n(0.5)| < 10^{-5}$, and compute $T_n(0.5)$.
>
> **Basis.** Evaluate derivatives at the center $a$, assemble $T_n(x)$, and maximize $|f^{(n+1)}(\xi)|$ over the closed interval between $a$ and $x$.
>
> **(a) $T_3(x)$ for $f(x) = x^{1/2}$ at $a = 4$:**
> Compute $f^{(k)}(x)$ and evaluate at $x = 4$:
> - $f(x) = x^{1/2} \implies f(4) = 2$
> - $f'(x) = \frac{1}{2}x^{-1/2} \implies f'(4) = \frac{1}{4}$
> - $f''(x) = -\frac{1}{4}x^{-3/2} \implies f''(4) = -\frac{1}{32}$
> - $f'''(x) = \frac{3}{8}x^{-5/2} \implies f'''(4) = \frac{3}{256}$
> - $f^{(4)}(x) = -\frac{15}{16}x^{-7/2}$ (needed for $R_3$)
>
> Assemble $T_3(x) = f(4) + f'(4)(x-4) + \frac{f''(4)}{2!}(x-4)^2 + \frac{f'''(4)}{3!}(x-4)^3$:
> $$T_3(x) = 2 + \frac{1}{4}(x - 4) - \frac{1}{64}(x - 4)^2 + \frac{1}{512}(x - 4)^3$$
> Evaluate at $x = 4.2$ ($x - 4 = 0.2$):
> $$T_3(4.2) = 2 + \frac{0.2}{4} - \frac{0.04}{64} + \frac{0.008}{512} = 2 + 0.05 - 0.000625 + 0.000015625 = 2.049390625$$
> Bound $|f^{(4)}(\xi)| = \frac{15}{16}\xi^{-7/2}$ on $[4, 4.2]$. Since $\xi^{-7/2}$ is decreasing, its maximum occurs at the left endpoint $\xi = 4$:
> $$M = \frac{15}{16}(4)^{-7/2} = \frac{15}{16 \cdot 128} = \frac{15}{2048}$$
> Apply the Lagrange bound with $n = 3$ and $|x - 4| = 0.2$:
> $$|R_3(4.2)| \le \frac{15/2048}{4!}(0.2)^4 = \frac{15}{2048 \cdot 24}(0.0016) = 4.883 \times 10^{-7}$$
> (Exact $\sqrt{4.2} \approx 2.0493901532$, so the actual error is $4.718 \times 10^{-7} \le 4.883 \times 10^{-7}$.)
>
> **(b) Degree $n$ for $e^{0.5}$ within $10^{-5}$:**
> For $f(x) = e^x$ centered at $a = 0$, $f^{(n+1)}(\xi) = e^\xi$. On $[0, 0.5]$, $e^\xi \le e^{0.5} < \sqrt{4} = 2$, so take $M = 2$:
> $$|R_n(0.5)| \le \frac{2}{(n + 1)!}(0.5)^{n+1} < 10^{-5}$$
> Test integer degrees:
> - $n = 5$: $\dfrac{2(0.5)^6}{6!} = \dfrac{2}{64 \cdot 720} \approx 4.340 \times 10^{-5} > 10^{-5}$
> - $n = 6$: $\dfrac{2(0.5)^7}{7!} = \dfrac{2}{128 \cdot 5040} \approx 3.100 \times 10^{-6} < 10^{-5}$
> Thus $n = 6$ guarantees error $< 10^{-5}$. Compute $T_6(0.5)$:
> $$T_6(0.5) = 1 + 0.5 + \frac{0.25}{2} + \frac{0.125}{6} + \frac{0.0625}{24} + \frac{0.03125}{120} + \frac{0.015625}{720} \approx 1.64871962$$
> (Exact $e^{0.5} \approx 1.64872127$; actual error $1.653 \times 10^{-6} < 3.100 \times 10^{-6}$.)
>
> > [!success] Answer
> > (a) $\boxed{T_3(x) = 2 + \frac{1}{4}(x-4) - \frac{1}{64}(x-4)^2 + \frac{1}{512}(x-4)^3}$, $\sqrt{4.2} \approx \boxed{2.0493906}$, $|R_3(4.2)| \le \boxed{4.883 \times 10^{-7}}$  
> > (b) $\boxed{n = 6}$, $T_6(0.5) \approx \boxed{1.648720}$

---

### 5.3 The Binomial Series

When $k$ is a positive integer, $(1 + x)^k$ expands into a finite polynomial *(see [[Algebra and Equations]])*. Newton generalized that expansion to arbitrary real exponents $k$ (negative integers, fractions, irrationals) as an infinite Maclaurin series.

> [!info] Binomial Series for Any Real Exponent $k$
> For any real number $k$ and $|x| < 1$:
> $$(1 + x)^k = \sum_{n=0}^{\infty} \binom{k}{n} x^n = 1 + kx + \frac{k(k - 1)}{2!}x^2 + \frac{k(k - 1)(k - 2)}{3!}x^3 + \cdots$$
> where the **generalized binomial coefficient** is defined by $\binom{k}{0} = 1$ and:
> $$\binom{k}{n} = \frac{k(k - 1)(k - 2)\cdots(k - n + 1)}{n!} \qquad (n \ge 1)$$
> - If $k \in \{0, 1, 2, \dots\}$, the series terminates at $x^k$ (valid for all $x$).
> - Otherwise, the series is infinite with radius of convergence **$R = 1$** (endpoint convergence at $x = \pm 1$ depends on the value of $k$).

For $(a + b)^k$ with $a > 0$, factor out $a^k$ first to rewrite it as $a^k \left(1 + \frac{b}{a}\right)^k$, which converges when $|b/a| < 1$ (i.e., $|b| < a$).

---

### 5.4 Evaluating limits and non-elementary integrals

Maclaurin series provide two high-speed problem-solving tools for Calculus 2 and engineering math:

1. **Resolving $0/0$ limits without repeated L'Hôpital:** Replace functions near $x = 0$ by their Maclaurin polynomials up to the lowest non-canceling power of $x$, cancel common powers, and set $x = 0$. This avoids five-fold product/quotient derivatives on expressions like $\frac{\sin x - x + x^3/6}{x^5}$ or $\frac{e^{x^2} - 1 - x^2}{x^4}$.
2. **Evaluating non-elementary definite integrals:** Integrals such as $\int e^{-x^2}\,dx$, $\int \frac{\sin x}{x}\,dx$, $\int \sin(x^2)\,dx$, and $\int \cos(x^2)\,dx$ have no elementary antiderivatives in finite form. Expand the integrand as a Maclaurin series, integrate term by term, and bound the truncation error (typically via the Alternating Series Remainder Bound).

Philippine board formula manuals tabulate several of these non-elementary series integrals under **Miscellaneous Special Functions** *(Capote & Mandawe pp. 268–270)*:

| Special Function | Integral Definition | Maclaurin / Asymptotic Series Expansion | Limiting Values |
|---|---|---|---|
| **Error function** $\operatorname{erf}(a)$ | $\dfrac{2}{\sqrt{\pi}}\displaystyle\int_{0}^{a} e^{-x^2}\,dx$ | $\dfrac{2}{\sqrt{\pi}}\left[a - \dfrac{a^3}{3 \cdot 1!} + \dfrac{a^5}{5 \cdot 2!} - \dfrac{a^7}{7 \cdot 3!} + \cdots\right]$[^capote-erf-prefactor] | $E(0) = 0$, $E(\infty) = 1$ |
| **Complementary error** $\operatorname{erfc}(a)$ | $\dfrac{2}{\sqrt{\pi}}\displaystyle\int_{a}^{\infty} e^{-x^2}\,dx$ | $1 - \operatorname{erf}(a)$ | $\operatorname{EC}(0) = 1$, $\operatorname{EC}(\infty) = 0$ |
| **Sine integral** $\operatorname{Si}(a)$ | $\displaystyle\int_{0}^{a} \frac{\sin x}{x}\,dx$ | $\dfrac{a}{1 \cdot 1!} - \dfrac{a^3}{3 \cdot 3!} + \dfrac{a^5}{5 \cdot 5!} - \dfrac{a^7}{7 \cdot 7!} + \cdots$ | $\operatorname{SI}(0) = 0$, $\operatorname{SI}(\infty) = \dfrac{\pi}{2}$ |
| **Fresnel sine** $\operatorname{FSI}(a)$ | $\sqrt{\dfrac{2}{\pi}}\displaystyle\int_{0}^{a} \sin(x^2)\,dx$ | $\sqrt{\dfrac{2}{\pi}}\left[\dfrac{a^3}{3 \cdot 1!} - \dfrac{a^7}{7 \cdot 3!} + \dfrac{a^{11}}{11 \cdot 5!} - \dfrac{a^{15}}{15 \cdot 7!} + \cdots\right]$ | $\operatorname{FSI}(0) = 0$, $\operatorname{FSI}(\infty) = \dfrac{1}{2}$ |
| **Fresnel cosine** $\operatorname{FCI}(a)$ | $\sqrt{\dfrac{2}{\pi}}\displaystyle\int_{0}^{a} \cos(x^2)\,dx$ | $\sqrt{\dfrac{2}{\pi}}\left[\dfrac{a}{1!} - \dfrac{a^5}{5 \cdot 2!} + \dfrac{a^9}{9 \cdot 4!} - \dfrac{a^{13}}{13 \cdot 6!} + \cdots\right]$ | $\operatorname{FCI}(0) = 0$, $\operatorname{FCI}(\infty) = \dfrac{1}{2}$ |
| **Exponential integral** $E_1(a)$ | $\displaystyle\int_{a}^{\infty} \frac{e^{-x}}{x}\,dx$ | $-\gamma - \ln a + \dfrac{a}{1 \cdot 1!} - \dfrac{a^2}{2 \cdot 2!} + \dfrac{a^3}{3 \cdot 3!} - \cdots$ ($a > 0$)[^capote-ei-ci] | $E_1(\infty) = 0$ |
| **Cosine integral** $-\operatorname{Ci}(a)$ | $\displaystyle\int_{a}^{\infty} \frac{\cos x}{x}\,dx$ | $-\gamma - \ln a + \dfrac{a^2}{2 \cdot 2!} - \dfrac{a^4}{4 \cdot 4!} + \dfrac{a^6}{6 \cdot 6!} - \cdots$ ($a > 0$)[^capote-ei-ci] | $\operatorname{CI}(\infty) = 0$ |

*(Capote & Mandawe pp. 268–270; corrected prefactor and Euler-Mascheroni constant $\gamma \approx 0.577216$ footnoted.)*

> [!tip] Quick fact
> - **Non-elementary integrals in Capote & Mandawe:** Watch the printed prefactor of $\operatorname{erf}(a)$ on p. 268—the integral carries $\frac{2}{\sqrt{\pi}}$, so the series bracket also carries **$\frac{2}{\sqrt{\pi}}$** (not $\frac{2}{\pi}$).
> - **Sign-check your truncated integral:** Since $\int_0^a e^{-x^2}\,dx$, $\int_0^a \frac{\sin x}{x}\,dx$, and $\int_0^a \sin(x^2)\,dx$ expand as alternating series for $0 < a \le 1$, the first omitted term immediately bounds the truncation error.

> [!example] Worked Example 10. Binomial series, series limits, and non-elementary integrals
> **(a)** Expand $(1 + 2x)^{-1/2}$ through the $x^3$ term and state its radius of convergence.  
> **(b)** Evaluate $\lim_{x \to 0} \dfrac{\sin x - x + x^3/6}{x^5}$ using Maclaurin series.  
> **(c)** Approximate $\displaystyle\int_{0}^{0.5} e^{-x^2}\,dx$ using the first four nonzero terms of its Maclaurin series, and bound the truncation error.
>
> **Basis.** Substitute $u = 2x$ into $(1 + u)^k$ for (a), substitute the Maclaurin expansion of $\sin x$ for (b), and integrate the Maclaurin series of $e^{-x^2}$ term-by-term for (c).
>
> **(a) Binomial expansion of $(1 + 2x)^{-1/2}$:**
> Use $k = -\frac{1}{2}$ and replace $x$ with $u = 2x$ (converges for $|2x| < 1 \iff |x| < \frac{1}{2}$, so $R = \frac{1}{2}$):
> $$(1 + 2x)^{-1/2} = 1 + \left(-\frac{1}{2}\right)(2x) + \frac{\left(-\frac{1}{2}\right)\left(-\frac{3}{2}\right)}{2!}(2x)^2 + \frac{\left(-\frac{1}{2}\right)\left(-\frac{3}{2}\right)\left(-\frac{5}{2}\right)}{3!}(2x)^3 + \cdots$$
> Simplify each coefficient carefully:
> - Linear term: $-\frac{1}{2}(2x) = -x$
> - Quadratic term: $\frac{3/4}{2}(4x^2) = \frac{3}{2}x^2$
> - Cubic term: $\frac{-15/8}{6}(8x^3) = -\frac{5}{2}x^3$
> $$(1 + 2x)^{-1/2} = 1 - x + \frac{3}{2}x^2 - \frac{5}{2}x^3 + \cdots \qquad \left(|x| < \frac{1}{2}\right)$$
>
> **(b) Limit $\lim_{x \to 0} \dfrac{\sin x - x + x^3/6}{x^5}$:**
> Substitute $\sin x = x - \frac{x^3}{3!} + \frac{x^5}{5!} - \frac{x^7}{7!} + \cdots$:
> $$\frac{\left(x - \frac{x^3}{6} + \frac{x^5}{120} - \frac{x^7}{5040} + \cdots\right) - x + \frac{x^3}{6}}{x^5} = \frac{\frac{x^5}{120} - \frac{x^7}{5040} + \cdots}{x^5} = \frac{1}{120} - \frac{x^2}{5040} + \cdots$$
> Let $x \to 0$:
> $$\lim_{x \to 0} \frac{\sin x - x + x^3/6}{x^5} = \frac{1}{120}$$
>
> **(c) Non-elementary integral $\displaystyle\int_{0}^{0.5} e^{-x^2}\,dx$:**
> Replace $t$ with $-x^2$ in $e^t = \sum_{n=0}^{\infty} \frac{t^n}{n!}$:
> $$e^{-x^2} = 1 - x^2 + \frac{x^4}{2!} - \frac{x^6}{3!} + \frac{x^8}{4!} - \cdots$$
> Integrate term-by-term from $0$ to $0.5$:
> $$\int_{0}^{0.5} e^{-x^2}\,dx = \left[x - \frac{x^3}{3} + \frac{x^5}{5 \cdot 2!} - \frac{x^7}{7 \cdot 3!} + \frac{x^9}{9 \cdot 4!} - \cdots\right]_{0}^{0.5}$$
> Evaluate the first four nonzero terms at $x = \frac{1}{2}$:
> $$I_4 = \frac{1}{2} - \frac{(1/2)^3}{3} + \frac{(1/2)^5}{10} - \frac{(1/2)^7}{42} = 0.5 - \frac{1}{24} + \frac{1}{320} - \frac{1}{5376} = \frac{4133}{8960} \approx 0.46127232$$
> Because the integrated series is alternating with terms decreasing to $0$, the error is bounded by the magnitude of the fifth term:
> $$|\text{Error}| \le \frac{(1/2)^9}{9 \cdot 4!} = \frac{1}{512 \cdot 216} = \frac{1}{110592} \approx 9.042 \times 10^{-6}$$
> (Compare with $\frac{\sqrt{\pi}}{2}\operatorname{erf}(0.5) \approx 0.46128101$; actual error is $8.685 \times 10^{-6} < 9.042 \times 10^{-6}$.)
>
> > [!success] Answer
> > (a) $\boxed{1 - x + \dfrac{3}{2}x^2 - \dfrac{5}{2}x^3 + \cdots}$ with $\boxed{R = \dfrac{1}{2}}$  
> > (b) $\boxed{\dfrac{1}{120}}$  
> > (c) $\boxed{\dfrac{4133}{8960} \approx 0.461272}$ (error $\le 9.04 \times 10^{-6}$)

---

## 6. Self-checks

> [!question]- 1. If $\lim_{n \to \infty} a_n = 0$, does $\sum_{n=1}^{\infty} a_n$ have to converge? Give one counterexample and explain how the $n$-th Term Test actually works.
> > [!success]- Answer
> > No. $\lim_{n \to \infty} a_n = 0$ is necessary for convergence, never sufficient. The harmonic series $\sum_{n=1}^\infty \frac{1}{n}$ has $a_n = \frac{1}{n} \to 0$ yet diverges to $+\infty$. The $n$-th Term Test can **only** prove divergence (when $\lim a_n \neq 0$ or does not exist); when $\lim a_n = 0$, the test is inconclusive.

> [!question]- 2. For the geometric series $\sum_{n=0}^{\infty} a r^n$, why is the condition printed as $r < 1$ in some reviewer handbooks incomplete, and what happens at $r = -1$ or $r = -2$?
> > [!success]- Answer
> > Convergence requires **$|r| < 1$** ($-1 < r < 1$), not merely $r < 1$. At $r = -1$, $a(-1)^n$ oscillates between $+a$ and $-a$ so partial sums alternate between $a$ and $0$ (diverges). At $r = -2$, $r < 1$ holds numerically yet $|r| = 2 > 1$, so the terms blow up in alternating sign and the series diverges.

> [!question]- 3. Why does the Ratio Test fail to distinguish between $\sum \frac{1}{n}$ and $\sum \frac{1}{n^2}$? Which test separates them?
> > [!success]- Answer
> > For any $p$-series $a_n = n^{-p}$, $\lim_{n \to \infty} \frac{a_{n+1}}{a_n} = \lim_{n \to \infty} \left(\frac{n}{n+1}\right)^p = 1$, which is the inconclusive $L = 1$ boundary of the Ratio Test. The **Integral Test** (comparing with $\int_1^\infty x^{-p}\,dx$) separates them: $p = 1$ gives $\ln x \to \infty$ (diverges), while $p = 2$ gives $1 < \infty$ (converges).

> [!question]- 4. Suppose $\sum_{n=1}^{\infty} a_n$ is conditionally convergent. What happens if you take $\sum_{n=1}^{\infty} |a_n|$, and why can rearranging the terms change the sum?
> > [!success]- Answer
> > $\sum |a_n|$ diverges to $+\infty$. In fact, both the positive sub-series and the negative sub-series separately diverge to $+\infty$ and $-\infty$; the original sum exists only because of a delicate cancellation in the given order. By the Riemann Rearrangement Theorem, reordering the terms to take more positive or negative terms early shifts the limit to any desired real number (or divergence).

> [!question]- 5. A power series centered at $c = -2$ converges at $x = 3$ and diverges at $x = -8$. Without knowing its formula, what can you conclude about convergence at $x = 0$ and $x = 5$?
> > [!success]- Answer
> > Convergence at $x = 3$ gives distance $|3 - (-2)| = 5$, so $R \ge 5$. Divergence at $x = -8$ gives distance $|-8 - (-2)| = 6$, so $R \le 6$. Because $x = 0$ is at distance $2 < 5 \le R$ from the center, the series **must converge absolutely** at $x = 0$. Because $x = 5$ is at distance $7 > 6 \ge R$, the series **must diverge** at $x = 5$.

> [!question]- 6. If $f(x) = \sum_{n=0}^\infty c_n (x - a)^n$ converges on $(-1, 5]$, what is the open interval of convergence guaranteed for $f'(x)$ and $\int f(x)\,dx$? Can you tell what happens at $x = -1$ and $x = 5$ after differentiating?
> > [!success]- Answer
> > Differentiation and integration preserve the radius $R = 3$ (centered at $a = 2$), so both $f'(x)$ and $\int f(x)\,dx$ converge on the open interval $(-1, 5)$. At the endpoints $x = -1$ and $x = 5$, differentiating multiplies coefficients by $n$ and can cause $x = 5$ to diverge (so endpoints must be re-tested).

> [!question]- 7. Using standard Maclaurin series without taking derivatives, what is the coefficient of $x^4$ in the Maclaurin expansion of $\cos(2x)$?
> > [!success]- Answer
> > Substitute $u = 2x$ into $\cos u = 1 - \frac{u^2}{2!} + \frac{u^4}{4!} - \cdots$: the $x^4$ term is $\frac{(2x)^4}{4!} = \frac{16}{24}x^4 = \frac{2}{3}x^4$, so the coefficient is **$\dfrac{2}{3}$**.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Convergence / divergence classification of a numerical series
- **Spot it:** "Determine whether $\sum a_n$ converges or diverges," "converges absolutely / conditionally," or an infinite geometric sum.
- **3-Minute Steps:**
  1. Check $\lim_{n\to\infty} a_n$: if $\neq 0$ (or DNE), stop immediately; the series **diverges** ($n$-th Term Test).
  2. Recognize fast forms: geometric ($|r| < 1$ gives $\frac{a}{1-r}$), $p$-series ($p > 1$ conv), or telescoping (partial fractions).
  3. Match the test to the algebraic structure: factorials/$c^n \to$ **Ratio Test**; $(\cdots)^n \to$ **Root Test**; rational/radical algebraic terms $\to$ **LCT** with dominant $n^{k-m}$; $(-1)^n b_n \to$ test $\sum b_n$ for absolute convergence first, then **AST** ($b_{n+1} \le b_n$ and $b_n \to 0$).
- **Traps & conventions:** Concluding convergence because $a_n \to 0$ (fails on $\sum 1/n$); applying Ratio Test to a $p$-series (gives $L = 1$); forgetting absolute value bars in $|r| < 1$ (*Capote & Mandawe p. 266* prints `r < 1`).
- **Sanity check:** Evaluate $a_{10}$ or $a_{100}$ mentally—if terms shrink slower than $1/n$, positive-term series diverge; if terms contain $c^n/n!$, Ratio Test must give $L = 0$.

### Pattern 2: Remainder / number of terms for a given error tolerance
- **Spot it:** "How many terms are needed so the error is less than $\varepsilon$?" or "estimate $R_N$."
- **3-Minute Steps:**
  1. Check sign: if **alternating** ($b_{n+1} \le b_n \to 0$), set $b_{N+1} < \varepsilon$ and solve for the smallest integer $N$.
  2. If **positive-term** ($a_n = f(n)$ decreasing), set the upper integral bound $\int_N^\infty f(x)\,dx < \varepsilon$ and solve for $N$.
  3. If estimating a Taylor polynomial error $|f(x) - T_n(x)|$, set $\frac{M}{(n+1)!}|x - a|^{n+1} < \varepsilon$ where $M = \max |f^{(n+1)}(\xi)|$ between $a$ and $x$.
- **Traps & conventions:** Solving $b_N < \varepsilon$ instead of $b_{N+1} < \varepsilon$ (off by one term); forgetting that $N$ is the count of terms starting from $n = 1$ (if the series starts at $n = 0$, count terms carefully).
- **Sanity check:** Plug your chosen $N$ back into $b_{N+1}$ (or the integral bound) and verify it is strictly smaller than $\varepsilon$, while $b_N \ge \varepsilon$.

### Pattern 3: Radius and interval of convergence of a power series
- **Spot it:** "Find the radius of convergence $R$" or "find the interval of convergence" for $\sum c_n (x - c)^n$.
- **3-Minute Steps:**
  1. Apply the Ratio Test (or Root Test) directly to $|a_{n+1}/a_n| < 1$ to isolate $|x - c| < R$ (watch for coefficients inside $(kx - b)^n$ or even powers $(x - c)^{2n}$).
  2. Write the open interval $(c - R, c + R)$.
  3. Substitute $x = c - R$ into the original series and test (usually AST vs. $p$-series); repeat for $x = c + R$.
- **Traps & conventions:** Stopping after finding $(c - R, c + R)$ without testing both endpoints; forgetting to divide $R$ by $|k|$ when the power is $(kx - b)^n$.
- **Sanity check:** The center $c$ must be the exact midpoint of the interval of convergence, and half the interval length must equal $R$.

### Pattern 4: Taylor / Maclaurin coefficients, series limits, and non-elementary integrals
- **Spot it:** "Find the coefficient of $x^k$," "find the $n$-th Maclaurin polynomial," "$\lim_{x\to 0} (\cdots)/x^k$," or definite integrals of $e^{-x^2}, \frac{\sin x}{x}, \sin(x^2), \cos(x^2)$.
- **3-Minute Steps:**
  1. Start from the six memorized Maclaurin tables ($e^x, \sin x, \cos x, \frac{1}{1-x}, \ln(1+x), \arctan x$) or Binomial Series $(1+u)^k$ whenever possible; compute $f^{(n)}(a)/n!$ directly only if no table form applies.
  2. For a single $x^k$ coefficient, write only the term matching power $k$ and check $c_k = f^{(k)}(a)/k!$.
  3. For $0/0$ limits or definite integrals, substitute the first 2–4 nonzero terms, cancel or integrate term-by-term, and bound the error with the first omitted alternating term.
- **Traps & conventions:** Dropping the $k!$ in $\frac{f^{(k)}(a)}{k!}$; forgetting the chain-rule factor $2^k$ when expanding $f(2x)$; using Capote & Mandawe's misprinted $\frac{2}{\pi}$ prefactor instead of $\frac{2}{\sqrt{\pi}}$ on $\operatorname{erf}(a)$.
- **Sanity check:** Plug $x = 0.1$ into both the original function (calculator in `RAD` mode) and your 3-term polynomial; the difference should be on the order of the first omitted term.

---

## Appendix A. Formula sheet

**Sequences and fundamental series** *(Capote & Mandawe pp. 178, 265–266)*:
- Factorial: $n! = 1 \cdot 2 \cdots n$ ($n \ge 1$), $0! = 1$.
- Sequence growth hierarchy ($n \to \infty$, $p, q > 0$, $c > 1$): $(\ln n)^p \ll n^q \ll c^n \ll n! \ll n^n$.
- $N$-th partial sum: $S_N = \sum_{n=1}^{N} a_n$; series converges iff $\lim_{N\to\infty} S_N = S$ is finite.
- Geometric series: $\sum_{n=0}^{\infty} a r^n = \dfrac{a}{1 - r}$ iff $|r| < 1$; diverges if $|r| \ge 1$.
- $p$-series: $\sum_{n=1}^{\infty} \dfrac{1}{n^p}$ converges iff $p > 1$; diverges iff $p \le 1$ (harmonic series $p = 1$ diverges).

**Convergence tests and remainder bounds**:
- $n$-th Term Test: if $\lim_{n\to\infty} a_n \neq 0$ (or DNE), $\sum a_n$ diverges.
- Integral Test ($a_n = f(n)$ continuous, positive, decreasing on $[k,\infty)$): $\sum_{n=k}^\infty a_n$ and $\int_k^\infty f(x)\,dx$ share the same fate; remainder $\int_{N+1}^\infty f(x)\,dx \le R_N \le \int_N^\infty f(x)\,dx$.
- Direct Comparison ($0 \le a_n \le b_n$): $\sum b_n$ conv $\implies \sum a_n$ conv; $\sum a_n$ div $\implies \sum b_n$ div.
- Limit Comparison ($a_n, b_n > 0$): $L = \lim_{n\to\infty} \dfrac{a_n}{b_n}$; if $0 < L < \infty$, both share the same fate.
- Alternating Series Test ($\sum (-1)^{n-1} b_n$, $b_n > 0$): converges if $b_{n+1} \le b_n$ eventually and $\lim_{n\to\infty} b_n = 0$; remainder $|R_N| = |S - S_N| \le b_{N+1}$.
- Absolute Convergence: $\sum |a_n|$ conv $\implies \sum a_n$ conv.
- Ratio Test ($L = \lim_{n\to\infty} |a_{n+1}/a_n|$) & Root Test ($L = \lim_{n\to\infty} \sqrt[n]{|a_n|}$): $L < 1$ abs. conv; $L > 1$ div; $L = 1$ inconclusive.

**Power series, Taylor/Maclaurin series, and Binomial series** *(Capote & Mandawe pp. 178, 268–270)*:
- Power series $\sum c_n (x - c)^n$: radius $R = \lim |c_n/c_{n+1}| = 1/\lim \sqrt[n]{|c_n|}$ (when limits exist); test $x = c \pm R$ separately.
- Taylor series at $x = a$: $f(x) = \sum_{n=0}^{\infty} \dfrac{f^{(n)}(a)}{n!}(x - a)^n$.
- Maclaurin series ($a = 0$): $f(x) = \sum_{n=0}^{\infty} \dfrac{f^{(n)}(0)}{n!} x^n$.
- Lagrange Remainder: $R_n(x) = \dfrac{f^{(n+1)}(\xi)}{(n + 1)!}(x - a)^{n+1}$ ($\xi$ between $a$ and $x$); $|R_n(x)| \le \dfrac{M}{(n+1)!}|x - a|^{n+1}$ where $M = \max |f^{(n+1)}|$.
- Standard Maclaurin expansions:
  - $\dfrac{1}{1 - x} = \sum_{n=0}^\infty x^n$ ($|x| < 1$)
  - $e^x = \sum_{n=0}^\infty \dfrac{x^n}{n!}$ (all $x$)
  - $\sin x = \sum_{n=0}^\infty \dfrac{(-1)^n x^{2n+1}}{(2n+1)!}$ (all $x$)
  - $\cos x = \sum_{n=0}^\infty \dfrac{(-1)^n x^{2n}}{(2n)!}$ (all $x$)
  - $\ln(1 + x) = \sum_{n=1}^\infty \dfrac{(-1)^{n-1} x^n}{n}$ ($-1 < x \le 1$)
  - $\arctan x = \sum_{n=0}^\infty \dfrac{(-1)^n x^{2n+1}}{2n + 1}$ ($-1 \le x \le 1$)
- Binomial series ($|x| < 1$, any real $k$): $(1 + x)^k = 1 + kx + \dfrac{k(k-1)}{2!}x^2 + \dfrac{k(k-1)(k-2)}{3!}x^3 + \cdots$.

---

## Appendix B. Board traps

1. **Assuming $\lim_{n\to\infty} a_n = 0$ proves convergence.** It never does; the harmonic series $\sum 1/n$ satisfies $a_n \to 0$ yet diverges.
2. **Reading Capote & Mandawe's geometric convergence condition `r < 1` literally.** Both geometric and arithmetic-geometric infinite sums require **$|r| < 1$** ($-1 < r < 1$); negative ratios with $r \le -1$ diverge *(Capote & Mandawe p. 266)*.
3. **Confusing sequence convergence with series convergence.** A sequence $\{a_n\}$ converges when $a_n \to L$; a series $\sum a_n$ converges when its partial sums $S_N \to S$, which forces $a_n \to 0$ (not to an arbitrary $L \neq 0$).
4. **Equating the Integral Test value with the series sum.** $\int_1^\infty x^{-2}\,dx = 1$, whereas $\sum_{n=1}^\infty n^{-2} = \pi^2/6 \approx 1.6449$.
5. **Reversing the Direct Comparison inequality.** Showing $a_n \le b_n$ with $\sum b_n$ divergent proves nothing; showing $a_n \ge b_n$ with $\sum b_n$ convergent proves nothing.
6. **Running the Ratio or Root Test on a $p$-series or rational term.** It always gives $L = 1$ (inconclusive). Use LCT or the Integral Test immediately.
7. **Forgetting to verify $b_{n+1} \le b_n$ in the Alternating Series Test.** Both $b_n \to 0$ and eventual decrease are required; an alternating series whose magnitudes fail to decrease monotonically can diverge.
8. **Solving $b_N < \varepsilon$ instead of $b_{N+1} < \varepsilon$ for alternating-series error.** The remainder $|S - S_N|$ is bounded by the **first omitted term** $b_{N+1}$, rather than the last included term $b_N$.
9. **Rearranging a conditionally convergent series.** Only absolutely convergent series keep the same sum under arbitrary term reordering.
10. **Omitting endpoint checks on a power series.** The Ratio/Root Test cannot decide $x = c \pm R$; every power series with finite $0 < R < \infty$ needs two separate numerical series tests at the endpoints.
11. **Forgetting to divide by $|k|$ in $(kx - b)^n$ when stating $R$.** For $\sum (2x - 6)^n / n$, $|2x - 6| < 1 \implies |x - 3| < \frac{1}{2}$, so $R = \frac{1}{2}$, not $1$.
12. **Assuming endpoints survive differentiation.** Integrating a power series can gain convergence at endpoints, while differentiating can destroy endpoint convergence.
13. **Dropping $n!$ in Taylor coefficients.** The $x^n$ coefficient of a Taylor series is $\frac{f^{(n)}(a)}{n!}$, not $f^{(n)}(a)$.
14. **Copying the misprinted $\frac{2}{\pi}$ prefactor for the Error Function series.** Capote & Mandawe (p. 268) prints $\frac{2}{\pi}[\cdots]$ on the right-hand side of $\operatorname{erf}(a)$, whereas the integral prefactor is $\frac{2}{\sqrt{\pi}}$.

---

## Appendix C. Source index

| Source | Location | Used in |
|---|---|---|
| Capote & Mandawe, *Engineering Mathematics & Sciences*, Ch. 7 | book p. 178 (PDF p. 100: Section XVI, Infinite Series — Factorial, Maclaurin's Series, Taylor Series) | Sections 1.1, 5.1; Appendix A |
| Capote & Mandawe, Ch. 8 Integral Calculus | book pp. 195–220 (PDF pp. 109–121) | not used here (integration techniques, areas, volumes, centroids, work, moments, multiple integrals; no series section) |
| Capote & Mandawe, Ch. 10 Advanced Engineering Mathematics | book pp. 265–266 (PDF p. 144: Series of Constants — Arithmetic, Geometric, Arithmetic-Geometric) | Section 1.3; Appendix A, B; footnote `[^capote-r-lt-1]` |
| Capote & Mandawe, Ch. 10 Advanced Engineering Mathematics | book pp. 267–268 (PDF p. 145: Power-sum examples & Error Function) | Section 5.4; Appendix A, B; footnote `[^capote-erf-prefactor]` |
| Capote & Mandawe, Ch. 10 Advanced Engineering Mathematics | book pp. 269–270 (PDF p. 146: Exponential, Sine, Cosine, and Fresnel Integrals) | Section 5.4; footnote `[^capote-ei-ci]` |
| DAY 12 Integral Calculus 1, Lecture Problems | PDF p. 1 | not used here (antiderivatives, basic integration, double/triple integrals, areas, centroids, arc length; no series items) |
| DAY 13 Integral Calculus 2, Lecture Problems | PDF pp. 1–2 | not used here (volumes, surface area, Pappus, moments of inertia, work, fluid force; no series items) |
| Standard collegiate calculus theory (Roadmap 6.5) | sequence theorems, Integral/Comparison/AST/Ratio/Root tests, power series, Lagrange remainder, Binomial series, limits & series integration | Sections 1–5; Examples 1–10; Self-checks 1–7; Solving Guide |

[^board-conv-def]: Older Philippine MESL review banks classify a sequence where each succeeding term is smaller than the preceding term as a "convergent series" and one where each succeeding term is larger as a "divergent series" (see [[Sequences, Series, and Progressions]]). Mathematically, term monotonicity does not determine convergence because $\sum 1/n$ has strictly decreasing terms yet diverges to $+\infty$.
[^capote-r-lt-1]: Capote & Mandawe (book p. 266, PDF p. 144) prints the convergence condition for both the infinite geometric series $\frac{a}{1 - r}$ and the infinite arithmetic-geometric series $\frac{a}{1 - r} + \frac{rd}{(1 - r)^2}$ as `where ; r < 1`. The required condition is $|r| < 1$ ($-1 < r < 1$); for example, $r = -2$ satisfies $r < 1$ yet causes $\sum a(-2)^n$ to diverge. *(Capote & Mandawe p. 266)*
[^capote-erf-prefactor]: Capote & Mandawe (book p. 268, PDF p. 145) defines the Error Function as $E = \frac{2}{\sqrt{\pi}} \int_0^a e^{-x^2}\,dx$ on the left side, then prints $\frac{2}{\pi}\left[a - \frac{a^3}{3\cdot 1!} + \frac{a^5}{5\cdot 2!} - \frac{a^7}{7\cdot 3!} + \cdots\right]$ on the right side (dropping the square root in the denominator). Integrating $e^{-x^2} = 1 - x^2 + \frac{x^4}{2!} - \frac{x^6}{3!} + \cdots$ and keeping the $\frac{2}{\sqrt{\pi}}$ factor gives $\operatorname{erf}(0.5) \approx 0.52050$, whereas the misprinted $\frac{2}{\pi}$ gives $0.29366$. *(Capote & Mandawe p. 268)*
[^capote-ei-ci]: Capote & Mandawe (book pp. 269–270, PDF p. 146) prints `-0.5770` (p. 269) and `-0.577` (p. 270) for the negative Euler-Mascheroni constant $-\gamma$ ($\gamma \approx 0.57721566$), and defines $\text{CI} = +\int_a^\infty \frac{\cos x}{x}\,dx$ (whereas the standard cosine integral $\operatorname{Ci}(a) = -\int_a^\infty \frac{\cos x}{x}\,dx$ carries the opposite sign and matches $\gamma + \ln a - \frac{a^2}{2\cdot 2!} + \cdots$). *(Capote & Mandawe pp. 269–270)*
