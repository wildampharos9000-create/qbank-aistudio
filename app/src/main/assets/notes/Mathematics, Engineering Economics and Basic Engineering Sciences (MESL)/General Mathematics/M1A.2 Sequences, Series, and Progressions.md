---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: General Mathematics
semester: 1st Year - 1st Semester
topic: "Sequences, series & progressions"
subtopic: ["Progressions & series", "Sequences, series & progressions"]
board-subject: MESL
status: unread
sources: ["Capote & Mandawe, Engineering Mathematics Formulas, Ch. 1 (pp. 11-14)"]
tags: [general-mathematics, sequences, series, progressions, arithmetic-progression, geometric-progression, harmonic-progression, mesl]
---

# Sequences, Series, and Progressions

> [!abstract] Overview
> - **Section 1** defines sequences, series, partial sums, convergence versus divergence (including both rigorous calculus definitions and the Philippine MESL board MCQ convention), and special named sequences (Fibonacci, square, and pyramidal numbers).
> - **Section 2** develops arithmetic progressions (AP), derives the Gauss sum formula, covers arithmetic means and interval counting, and works three board-style examples.
> - **Section 3** develops finite and infinite geometric progressions (GP), proves the $|r| < 1$ convergence condition, models rebounding-ball paths, and works two full examples.
> - **Section 4** develops harmonic progressions (HP) through reciprocal arithmetic progressions, derives the harmonic mean, proves $GM^2 = AM \cdot HM$ and $AM \ge GM \ge HM$, and solves coupled AP–GP and HP problems.
> - **Section 5** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A–C.

**Sources.** Capote & Mandawe, *Engineering Mathematics Formulas*, Chapter 1: Algebra, Sections XII–XV (pp. 11–14; cited as *Capote & Mandawe p. NN*). Board-format worked examples are constructed from those governing relations.

**How to read this pack.** Section 1 sets up definitions and terminology tested in MESL conceptual multiple-choice questions. Sections 2 through 4 contain the derivations and calculation methods for progressions and means. Read the Solving Guide once before attempting timed drills.

**Assumed background.** Algebraic manipulation, linear and quadratic equations, exponents, and basic factoring from [[Algebra & equations]]. Topic index: [[Sequences, series & progressions]] under [[Mathematics, Engineering Economics and Basic Engineering Sciences (MESL)/General Mathematics/M1A.0 Course Overview]].

---

## 1. Sequences, series, and special number patterns

### 1.1 Sequence, series, and partial sums

A progression problem starts by distinguishing an ordered list of numbers from the sum of those numbers.

> [!info] Sequence
> A **sequence** is an ordered succession of numbers in which one number is designated as first ($a_1$), another as second ($a_2$), another as third ($a_3$), and so on according to a definite rule or pattern.
>
> Notation: $\{a_n\} = a_1, a_2, a_3, \dots, a_n, \dots$
>
> *(Capote & Mandawe pp. 11–14; standard algebra definition)*

> [!info] Series and Partial Sum
> A **series** is the indicated sum of the terms of a sequence. For an infinite sequence $\{a_n\}$, the $N$-th **partial sum** $S_N$ is the finite sum of its first $N$ terms.
>
> Formula: $S_N = a_1 + a_2 + a_3 + \dots + a_N = \sum_{n=1}^{N} a_n$
>
> *(Standard algebra definition)*

> [!tip] Quick fact
> Every term in a sequence sits at a positive integer position $n = 1, 2, 3, \dots$. Writing an explicit rule $a_n = f(n)$ lets you evaluate any term directly without listing all preceding terms.

When the terms follow an arithmetic progression, their sum is an **arithmetic series**; when they follow a geometric progression, their sum is a **geometric series**.

### 1.2 Convergence, divergence, and absolute convergence

In rigorous mathematics, convergence of a sequence and convergence of a series are distinct properties:

1. A **sequence** $\{a_n\}$ **converges** to a finite limit $L$ if $\lim_{n \to \infty} a_n = L$; otherwise it **diverges**.
2. An **infinite series** $\sum_{n=1}^{\infty} a_n$ **converges** to a finite sum $S$ if its sequence of partial sums $\{S_N\}$ approaches a finite limit as $N \to \infty$: $S = \lim_{N \to \infty} S_N$. If no finite limit exists (because $S_N$ grows without bound or oscillates), the series **diverges**.

> [!info] Absolute Convergence
> An infinite series $\sum_{n=1}^{\infty} a_n$ is **absolutely convergent** if the series formed by taking the absolute value of every term, $\sum_{n=1}^{\infty} |a_n|$, converges.
>
> Example: $\sum_{n=1}^{\infty} \frac{(-1)^{n+1}}{2^n} = \frac{1}{2} - \frac{1}{4} + \frac{1}{8} - \dots$ converges absolutely because $\sum_{n=1}^{\infty} \frac{1}{2^n} = 1$ converges.
>
> *(Standard calculus definition)*

A classic trap separates decreasing terms from a convergent series. In the **harmonic series** $\sum_{n=1}^{\infty} \frac{1}{n} = 1 + \frac{1}{2} + \frac{1}{3} + \frac{1}{4} + \dots$, every succeeding term is strictly smaller than the preceding term and $a_n \to 0$, yet the partial sums grow without bound ($H_N \to \infty$ as $N \to \infty$). By contrast, the factorial series $\sum_{n=1}^{\infty} \frac{1}{n!}$ shrinks fast enough that its partial sums converge rapidly to $e - 1$.

![[2-01-convergent-vs-divergent-series.png|480]]
*Factorial partial sums converging to $e - 1$ (left) versus the harmonic series diverging despite decreasing terms (right).*

> [!warning] Philippine MESL Board Convention: Convergent vs. Divergent Series
> Standard calculus defines convergence by whether $\lim_{N\to\infty} S_N$ is finite, whereas older Philippine MESL board reviewers phrase two conceptual MCQ items solely by term-to-term comparison:
> - A **divergent series** is described on those MCQs as a sequence where the **succeeding term is greater than the preceding term** (for example, $1, 2, 4, 8, \dots$).
> - A **convergent series** is described on those MCQs as a sequence of decreasing numbers where the **succeeding term is lesser than the preceding term**.
>
> On a conceptual board MCQ asking directly *"a sequence of numbers where the succeeding term is greater than the preceding term"*, the printed MESL answer key is **divergent series** (and for *"lesser than"*, **convergent series**). For any actual calculation or convergence test (such as infinite GP or harmonic series), apply the exact mathematical rules ($\lim S_N$ finite; $|r| < 1$ for GP).[^conv-def]

> [!example] Worked Example 1. Factorial Infinite Series Starting at $n = 1$ (Board-Format Example)
> Evaluate the infinite series $\frac{1}{1!} + \frac{1}{2!} + \frac{1}{3!} + \frac{1}{4!} + \dots$ and verify its value against the 6th partial sum $S_6$.
>
> **Basis.** Maclaurin series for $e^x$ evaluated at $x = 1$: $e^1 = \sum_{n=0}^{\infty} \frac{1}{n!}$.
>
> **Step 1. Expand the Maclaurin series for $e$ from $n = 0$.**
> $$e = \frac{1}{0!} + \frac{1}{1!} + \frac{1}{2!} + \frac{1}{3!} + \frac{1}{4!} + \dots = 1 + \left(\frac{1}{1!} + \frac{1}{2!} + \frac{1}{3!} + \frac{1}{4!} + \dots\right)$$
>
> **Step 2. Subtract the $n = 0$ term ($1/0! = 1$).**
> $$\sum_{n=1}^{\infty} \frac{1}{n!} = e - 1$$
>
> **Step 3. Check numerically using the first six terms.**
> $$S_6 = 1 + \frac{1}{2} + \frac{1}{6} + \frac{1}{24} + \frac{1}{120} + \frac{1}{720} = 1 + 0.5000 + 0.1667 + 0.0417 + 0.0083 + 0.0014 = 1.7181$$
> Since $e \approx 2.71828$, $e - 1 \approx 1.71828$, which agrees with $S_6$ within $0.0002$.
>
> > [!success] Answer
> > $e - 1$ ($\approx 1.7183$)

### 1.3 Special named sequences on the board

Several named integer sequences appear repeatedly as identification questions in MESL Elements:

> [!info] Fibonacci Numbers
> The **Fibonacci sequence** is the sequence in which every term after the first two equals the sum of the two preceding terms.
>
> Formula: $F_n = F_{n-1} + F_{n-2}$ with $F_1 = 1,\ F_2 = 1$ (Philippine board indexing)
>
> Sequence: $1, 1, 2, 3, 5, 8, 13, 21, 34, \dots$

> [!info] Square Numbers and Pyramidal Numbers
> **Square numbers** are the squares of the positive integers: $a_n = n^2$ ($1, 4, 9, 16, 25, \dots$).
>
> **Square pyramidal numbers** (often called simply **pyramidal numbers** in MESL reviewers) are the partial sums of the square numbers, representing the number of spheres stacked in a square-base pyramid of $n$ layers:
>
> Formula: $P_n = \sum_{k=1}^{n} k^2 = \frac{n(n+1)(2n+1)}{6}$
>
> Sequence: $1, 5, 14, 30, 55, 91, \dots$

| Sequence Name | Defining Rule | First Six Terms |
|---|---|---|
| Square numbers | $a_n = n^2$ | $1, 4, 9, 16, 25, 36$ |
| Triangular numbers | $T_n = \frac{n(n+1)}{2}$ | $1, 3, 6, 10, 15, 21$ |
| Square pyramidal numbers | $P_n = \sum_{k=1}^n k^2 = \frac{n(n+1)(2n+1)}{6}$ | $1, 5, 14, 30, 55, 91$ |
| Fibonacci numbers | $F_n = F_{n-1} + F_{n-2},\ F_1 = F_2 = 1$ | $1, 1, 2, 3, 5, 8$ |

> [!tip] Quick fact
> When a board MCQ asks for the sequence formed by "adding the squares of all preceding terms" ($1, 5, 14, 30, 55, \dots$), the answer is **pyramidal numbers** (whereas $1, 4, 9, 16, \dots$ are square numbers).

---

## 2. Arithmetic progression (AP)

### 2.1 Definition and $n$th-term formula

> [!info] Arithmetic Progression (AP)
> An **arithmetic progression** is a sequence of numbers in which each term after the first is obtained by adding a fixed constant, called the **common difference** ($d$), to the preceding term.
>
> Formula: $d = a_2 - a_1 = a_3 - a_2 = a_{k+1} - a_k$
>
> *(Capote & Mandawe p. 11)*

Each step adds the constant $d$, so moving from term $1$ to term $n$ adds $d$ exactly $(n - 1)$ times. More generally, moving from any known term $a_m$ to term $a_n$ adds $d$ exactly $(n - m)$ times *(Capote & Mandawe p. 11)*:

$$a_n = a_1 + (n - 1)d = a_2 + (n - 2)d = a_m + (n - m)d$$

The offset form $a_n = a_m + (n - m)d$ gives the common difference immediately whenever two non-adjacent terms are known:

$$d = \frac{a_n - a_m}{n - m}$$

> [!tip] Quick fact
> For any three consecutive terms $a_1, a_2, a_3$ in an AP, $a_3 - a_2 = a_2 - a_1$, which rearranges to $2a_2 = a_1 + a_3$ *(Capote & Mandawe p. 12)*.

### 2.2 Sum of a finite arithmetic series

To find the sum $S_n$ of the first $n$ terms of an AP, write the sum forward and backward and add corresponding pairs (Gauss's method):

$$S_n = a_1 + (a_1 + d) + \dots + (a_n - d) + a_n$$
$$S_n = a_n + (a_n - d) + \dots + (a_1 + d) + a_1$$

Each vertical pair sums to $(a_1 + a_n)$, and there are $n$ pairs, so $2S_n = n(a_1 + a_n)$. Dividing by $2$ and substituting $a_n = a_1 + (n - 1)d$ yields both standard sum formulas *(Capote & Mandawe p. 11)*:

$$S_n = \frac{n}{2}(a_1 + a_n) = \frac{n}{2}\left[2a_1 + (n - 1)d\right]$$

Use the first form when the first and last terms are known; use the second when $a_1$, $d$, and $n$ are given.

![[2-02-ap-vs-gp-growth.png|480]]
*Linear step growth of an AP ($+d$ per step) versus exponential growth of a GP ($\times r$ per step), and the arithmetic mean midpoint.*

### 2.3 Arithmetic mean and inserting $k$ means

> [!info] Arithmetic Mean (AM)
> The **arithmetic mean** of two numbers $a_1$ and $a_3$ is the single number $a_2$ placed between them so that $a_1, a_2, a_3$ form an arithmetic progression.
>
> Formula: $AM = a_2 = \frac{a_1 + a_3}{2}$
>
> *(Capote & Mandawe p. 12)*

When a problem asks to **insert $k$ arithmetic means** between $a$ and $b$, the resulting AP has $n = k + 2$ terms in total ($a_1 = a$ and $a_{k+2} = b$), which gives $k + 1$ equal intervals of width $d$:

$$d = \frac{b - a}{k + 1}$$

> [!tip] Quick fact
> When an AP problem states the sum of **three unknown terms**, write them symmetrically as $(m - d),\ m,\ (m + d)$. Adding them cancels $d$ at once: $3m = \text{sum}$, so the middle term $m$ is known immediately.

> [!example] Worked Example 2. AP Term and Sum from Two Given Terms (Board-Format Example)
> The 5th term of an arithmetic progression is $17$ and the 12th term is $52$. Find the 20th term and the sum of the first 20 terms.
>
> **Basis.** AP offset relation $a_n = a_m + (n - m)d$ and sum formula *(Capote & Mandawe p. 11)*.
>
> **Step 1. Solve for the common difference $d$.**
> $$d = \frac{a_{12} - a_5}{12 - 5} = \frac{52 - 17}{7} = \frac{35}{7} = 5$$
>
> **Step 2. Find the first term $a_1$ and the 20th term $a_{20}$.**
> $$a_1 = a_5 - 4d = 17 - 4(5) = -3$$
> $$a_{20} = a_{12} + (20 - 12)d = 52 + 8(5) = 92$$
>
> **Step 3. Compute the sum of the first 20 terms.**
> $$S_{20} = \frac{n}{2}(a_1 + a_{20}) = \frac{20}{2}(-3 + 92) = 10(89) = 890$$
>
> > [!success] Answer
> > $a_{20} = 92$, $S_{20} = 890$

> [!example] Worked Example 3. Sum of Integers Divisible by 7 in an Interval (Board-Format Example)
> Find the sum of all positive integers divisible by $7$ strictly between $100$ and $300$.
>
> **Basis.** Multiples of $7$ form an AP with $d = 7$ *(Capote & Mandawe p. 11)*.
>
> **Step 1. Find the first and last multiples inside $(100, 300)$.**
> Divide endpoints by $7$: $100 / 7 = 14.286 \implies a_1 = 15 \times 7 = 105$.
> $300 / 7 = 42.857 \implies a_n = 42 \times 7 = 294$.
>
> **Step 2. Count the number of terms $n$ (do not forget $+1$).**
> $$n = \frac{a_n - a_1}{d} + 1 = \frac{294 - 105}{7} + 1 = 27 + 1 = 28$$
>
> **Step 3. Compute the sum.**
> $$S_{28} = \frac{28}{2}(105 + 294) = 14(399) = 5586$$
>
> > [!success] Answer
> > $5586$

> [!example] Worked Example 4. Arithmetic Mean and Inserting $k$ Means (Capote & Mandawe p. 12 + Extension)
> **(a)** Find the arithmetic mean of $2$ and $6$ *(Capote & Mandawe p. 12)*.
> **(b)** Insert $4$ arithmetic means between $3$ and $23$.
>
> **Basis.** $AM = (a_1 + a_3)/2$ and $n = k + 2$ total terms when inserting $k$ means.
>
> **Part (a). Single arithmetic mean.**
> $$A_m = \frac{2 + 6}{2} = 4$$
>
> **Part (b). Inserting $k = 4$ means between $3$ and $23$.**
> Total terms: $n = k + 2 = 4 + 2 = 6$, so $a_1 = 3$ and $a_6 = 23$.
> $$d = \frac{23 - 3}{4 + 1} = \frac{20}{5} = 4$$
> Successive means: $3 + 4 = 7$, $7 + 4 = 11$, $11 + 4 = 15$, $15 + 4 = 19$.
>
> > [!success] Answer
> > **(a)** $4$; **(b)** $7, 11, 15, 19$

---

## 3. Geometric progression (GP) and infinite geometric series

### 3.1 Definition, common ratio, and $n$th term

> [!info] Geometric Progression (GP)
> A **geometric progression** is a sequence of nonzero numbers in which each term after the first is obtained by multiplying the preceding term by a fixed nonzero constant, called the **common ratio** ($r$).
>
> Formula: $r = \frac{a_2}{a_1} = \frac{a_3}{a_2} = \frac{a_{k+1}}{a_k}$
>
> *(Capote & Mandawe pp. 12–13)*

Multiplying by $r$ exactly $(n - 1)$ times from $a_1$, or $(n - m)$ times from any reference term $a_m$, gives the $n$th term *(Capote & Mandawe p. 12)*:

$$a_n = a_1 r^{n-1} = a_2 r^{n-2} = a_m r^{n-m}$$

From the offset form, the ratio between two known terms obeys:

$$r^{n-m} = \frac{a_n}{a_m}$$

> [!tip] Quick fact
> When $n - m$ is **even** (for example, $a_6 / a_2 = r^4$), the equation $r^{n-m} = a_n / a_m$ has **two real roots** ($\pm r$). Board problems usually imply the positive root unless an alternating-sign sequence is indicated.

### 3.2 Sum of a finite geometric series

Let $S_n = a_1 + a_1 r + a_1 r^2 + \dots + a_1 r^{n-1}$. Multiply by $r$ and subtract from $S_n$ so every interior term cancels:

$$S_n - r S_n = a_1 - a_1 r^n \implies S_n(1 - r) = a_1(1 - r^n)$$

Dividing by $(1 - r)$ for any $r \neq 1$, and noting $a_n = a_1 r^{n-1}$ so $r a_n = a_1 r^n$, gives the two equivalent forms *(Capote & Mandawe p. 13)*:

$$S_n = \frac{a_1(1 - r^n)}{1 - r} = \frac{a_1 - r a_n}{1 - r} \qquad (r \neq 1)$$

Multiplying numerator and denominator by $-1$ produces the alternate arrangement printed for $r > 1$ *(Capote & Mandawe p. 13)*:[^gp-sum-form]

$$S_n = \frac{a_1(r^n - 1)}{r - 1} = \frac{r a_n - a_1}{r - 1} \qquad (r \neq 1)$$

If $r = 1$, every term equals $a_1$, so the sum is simply $S_n = n a_1$.

### 3.3 Geometric mean and inserting $k$ geometric means

> [!info] Geometric Mean (GM)
> The **geometric mean** of two positive numbers $a_1$ and $a_3$ is the positive number $a_2$ placed between them so that $a_1, a_2, a_3$ form a geometric progression and $\frac{a_3}{a_2} = \frac{a_2}{a_1}$.
>
> Formula: $GM = a_2 = \sqrt{a_1 a_3}$
>
> *(Capote & Mandawe p. 13)*

To insert $k$ geometric means between $a$ and $b$, set $n = k + 2$ total terms with $a_1 = a$ and $a_{k+2} = b$, then solve $r^{k+1} = b / a$. For three unknown terms in a GP whose product is given, write them symmetrically as $m/r,\ m,\ mr$ so their product simplifies to $m^3$.

### 3.4 Infinite geometric series and rebounding-ball problems

Consider the finite sum $S_n = \frac{a_1(1 - r^n)}{1 - r}$. As $n \to \infty$, the term $r^n \to 0$ if and only if **$|r| < 1$** (that is, $-1 < r < 1$).[^inf-gp-cond] Under that condition, the **infinite geometric series** converges to:

$$S_{\infty} = \frac{a_1}{1 - r} \qquad (|r| < 1)$$

If $|r| \ge 1$ (including $r \le -1$, $r = 1$, or $r > 1$), the terms do not approach zero and the infinite series diverges.

> [!tip] Quick fact
> In a **dropped-ball infinite GP problem** (initial drop height $H$, rebound fraction $r < 1$), the initial drop $H$ occurs **once**, while every subsequent rebound height $r^k H$ ($k \ge 1$) is traveled **twice** (once up, once down):
> $$D_{\text{total}} = H + 2\left(\frac{r H}{1 - r}\right) = H\left(\frac{1 + r}{1 - r}\right)$$

![[2-03-bouncing-ball-infinite-gp.png|480]]
*Bouncing-ball trajectory for $H = 20\text{ m}$ and $r = 3/5$, showing the single initial drop ($20\text{ m}$) plus doubled rebound strokes ($60\text{ m}$).*

> [!example] Worked Example 5. Finite GP, Geometric Mean, and Inserting Means (Capote & Mandawe p. 13 + Extension)
> **(a)** Find the geometric mean of $2$ and $8$ *(Capote & Mandawe p. 13)*.
> **(b)** The 2nd term of a GP is $6$ and the 5th term is $162$. Find the common ratio, the first term, and the sum of the first $6$ terms.
> **(c)** Insert $3$ positive geometric means between $4$ and $324$.
>
> **Basis.** GP term ratio $a_n / a_m = r^{n-m}$ and finite GP sum *(Capote & Mandawe pp. 12–13)*.
>
> **Part (a). Single geometric mean.**
> $$GM = a_2 = \sqrt{(2)(8)} = \sqrt{16} = 4$$
>
> **Part (b). Two-term GP.**
> $$r^{5-2} = r^3 = \frac{a_5}{a_2} = \frac{162}{6} = 27 \implies r = 3$$
> $$a_1 = \frac{a_2}{r} = \frac{6}{3} = 2$$
> $$S_6 = \frac{a_1(r^6 - 1)}{r - 1} = \frac{2(3^6 - 1)}{3 - 1} = 3^6 - 1 = 729 - 1 = 728$$
>
> **Part (c). Inserting $k = 3$ positive means between $4$ and $324$.**
> Total terms: $n = 3 + 2 = 5$, so $a_1 = 4$ and $a_5 = 324$.
> $$r^4 = \frac{324}{4} = 81 \implies r = 3 \quad (\text{taking the positive ratio})$$
> Geometric means: $4(3) = 12$, $12(3) = 36$, $36(3) = 108$.
>
> > [!success] Answer
> > **(a)** $4$; **(b)** $r = 3$, $a_1 = 2$, $S_6 = 728$; **(c)** $12, 36, 108$

> [!example] Worked Example 6. Infinite GP Bouncing Ball Path (Board-Format Example)
> A rubber ball is dropped from a height of $20\text{ m}$. Each time it strikes the ground, it rebounds to $3/5$ of the height from which it fell. Find the total vertical distance traveled by the ball before coming to rest.
>
> **Basis.** Initial drop $H = 20\text{ m}$ occurs once; rebounds form an infinite GP with first rebound $h_1 = r H$ and ratio $r = 3/5 < 1$.
>
> **Step 1. Compute the first rebound height $h_1$.**
> $$h_1 = r H = \left(\frac{3}{5}\right)(20\text{ m}) = 12\text{ m}$$
>
> **Step 2. Sum the infinite upward strokes.**
> $$S_{\text{up}} = \frac{h_1}{1 - r} = \frac{12\text{ m}}{1 - 3/5} = \frac{12\text{ m}}{0.4} = 30\text{ m}$$
>
> **Step 3. Combine the single initial drop and both upward and downward rebound strokes.**
> $$D_{\text{total}} = H + 2 S_{\text{up}} = 20\text{ m} + 2(30\text{ m}) = 80\text{ m}$$
>
> *(Quick check via shortcut: $H\frac{1+r}{1-r} = 20 \times \frac{1.6}{0.4} = 80\text{ m}$.)*
>
> > [!success] Answer
> > $80\text{ m}$

---

## 4. Harmonic progression (HP) and the mean relationships

### 4.1 Harmonic progression via reciprocal arithmetic progressions

> [!info] Harmonic Progression (HP)
> A **harmonic progression** is a sequence of nonzero numbers whose reciprocals form an arithmetic progression.
>
> Relation: $h_1, h_2, h_3, \dots$ is an HP $\iff \frac{1}{h_1}, \frac{1}{h_2}, \frac{1}{h_3}, \dots$ is an AP.
>
> *(Capote & Mandawe p. 14)*

Unlike AP and GP, a harmonic progression has **no simple closed-form sum formula** $S_n$ in elementary algebra. Every HP term or mean problem is solved in three steps: invert the given terms into an AP, solve in AP space, and invert back at the end. Because reciprocals are taken, no term in an HP may equal zero (and if the underlying AP passes through $0$, the HP is undefined at that index).

> [!tip] Quick fact
> To find the $n$th term of an HP, invert two known terms to get $a_m = 1/h_m$ and $a_k = 1/h_k$, find $d$ and $a_n$ in the AP, and return $h_n = 1/a_n$. Never interpolate directly on the HP terms.

### 4.2 Harmonic Mean and the $AM$–$GM$–$HM$ Relations

> [!info] Harmonic Mean (HM)
> The **harmonic mean** of two nonzero numbers $a$ and $b$ is the number $HM$ placed between them so that $a, HM, b$ form a harmonic progression. Equivalently, $1/HM$ is the arithmetic mean of $1/a$ and $1/b$.
>
> Formula (two numbers): $HM = \frac{2ab}{a + b}$
>
> Formula ($n$ numbers): $HM = \frac{n}{\sum_{i=1}^{n} \frac{1}{x_i}}$
>
> *(Derived from Capote & Mandawe p. 14)*

From $\frac{1}{HM} = \frac{1}{2}\left(\frac{1}{a} + \frac{1}{b}\right) = \frac{a + b}{2ab}$, taking the reciprocal gives $HM = \frac{2ab}{a + b}$. Multiplying $AM = \frac{a+b}{2}$ by $HM = \frac{2ab}{a+b}$ cancels $(a+b)$ and $2$:

$$AM \cdot HM = \left(\frac{a + b}{2}\right)\left(\frac{2ab}{a + b}\right) = ab = GM^2$$

Thus, for any two positive numbers $a$ and $b$, their means form a geometric progression ($AM, GM, HM$) satisfying $GM^2 = AM \cdot HM$. Furthermore, since $(\sqrt{a} - \sqrt{b})^2 \ge 0 \implies \frac{a+b}{2} \ge \sqrt{ab}$, dividing by $GM$ shows $AM \ge GM \ge HM$, with equality if and only if $a = b$.

![[2-04-hp-reciprocals-and-means.png|480]]
*Reciprocal mapping between an HP and its underlying AP (left) and the $AM \ge GM \ge HM$ ordering for positive numbers (right).*

> [!example] Worked Example 7. Harmonic Progression Terms (Capote & Mandawe p. 14 + Board-Format Extension)
> **(a)** Find the 30th term of the harmonic progression $\frac{1}{2}, \frac{1}{4}, \frac{1}{6}, \dots$ *(Capote & Mandawe p. 14 sequence, extended to 30th term)*.
> **(b)** The 2nd and 5th terms of a harmonic progression are $\frac{1}{5}$ and $\frac{1}{14}$, respectively. Find the 8th term.
>
> **Basis.** Reciprocals of an HP form an AP *(Capote & Mandawe p. 14)*.
>
> **Part (a). Invert $\frac{1}{2}, \frac{1}{4}, \frac{1}{6}, \dots$ into an AP.**
> Reciprocal AP: $2, 4, 6, \dots$, so $a_1 = 2$ and $d = 4 - 2 = 2$.
> $$a_{30} = 2 + (30 - 1)(2) = 2 + 58 = 60 \implies h_{30} = \frac{1}{a_{30}} = \frac{1}{60}$$
>
> **Part (b). Two-term HP.**
> Invert the given terms: $a_2 = 5$ and $a_5 = 14$.
> $$d = \frac{a_5 - a_2}{5 - 2} = \frac{14 - 5}{3} = 3$$
> $$a_8 = a_5 + (8 - 5)d = 14 + 3(3) = 23 \implies h_8 = \frac{1}{23}$$
>
> > [!success] Answer
> > **(a)** $\frac{1}{60}$; **(b)** $\frac{1}{23}$

> [!example] Worked Example 8. Coupled AP–GP Three-Term System and $AM$–$GM$–$HM$ Check (Board-Format Example)
> **(a)** Three numbers form an arithmetic progression with a sum of $24$. If $1$, $4$, and $13$ are added to the first, second, and third numbers, respectively, the new numbers form a geometric progression. Find the original three numbers.
> **(b)** Verify $AM$, $GM$, $HM$, and $GM^2 = AM \cdot HM$ for $a = 4$ and $b = 16$.
>
> **Basis.** Symmetric AP setup $(m - d), m, (m + d)$ and GP middle-term relation $g_2^2 = g_1 g_3$ *(Capote & Mandawe pp. 11–13)*.
>
> **Part (a). Solve the coupled AP–GP system.**
> Step 1. Use the symmetric AP form: $(m - d) + m + (m + d) = 24 \implies 3m = 24 \implies m = 8$.
> The AP terms are $(8 - d),\ 8,\ (8 + d)$.
> Step 2. Form the GP terms by adding $1, 4, 13$: $(9 - d),\ 12,\ (21 + d)$.
> Step 3. Apply the GP middle-term relation $g_2^2 = g_1 g_3$:
> $$12^2 = (9 - d)(21 + d) \implies 144 = 189 - 12d - d^2 \implies d^2 + 12d - 45 = 0$$
> Factor: $(d - 3)(d + 15) = 0 \implies d = 3$ or $d = -15$.
> - For $d = 3$: original AP is $5, 8, 11$ (transformed GP: $6, 12, 24$, ratio $r = 2$).
> - For $d = -15$: original AP is $23, 8, -7$ (transformed GP: $24, 12, 6$, ratio $r = 1/2$).
>
> **Part (b). Mean verification for $a = 4, b = 16$.**
> $$AM = \frac{4 + 16}{2} = 10, \qquad GM = \sqrt{4 \times 16} = 8, \qquad HM = \frac{2(4)(16)}{4 + 16} = \frac{128}{20} = 6.4$$
> $$AM \cdot HM = 10 \times 6.4 = 64 = 8^2 = GM^2, \quad \text{and} \quad AM (10) > GM (8) > HM (6.4)$$
>
> > [!success] Answer
> > **(a)** $5, 8, 11$ (or $23, 8, -7$ in reverse order); **(b)** $AM = 10$, $GM = 8$, $HM = 6.4$, $GM^2 = AM \cdot HM = 64$

---

## 5. Self-checks

> [!question]- 1. An infinite geometric progression has $a_1 = 12$ and common ratio $r = -1/2$. Does it converge, and if so, what is its sum?
> > [!success]- Answer
> > Yes. Because $|r| = |-1/2| = 0.5 < 1$, the series converges: $S_{\infty} = \frac{12}{1 - (-1/2)} = \frac{12}{1.5} = 8$. Using $r < 1$ blindly is risky for negative ratios, because $r = -2$ also satisfies $r < 1$ yet diverges.

> [!question]- 2. The 5th term of an AP is $10$ and the 10th term is $25$. Find $S_{10}$ without writing out all 10 terms.
> > [!success]- Answer
> > $d = (25 - 10)/(10 - 5) = 3$; $a_1 = 10 - 4(3) = -2$; $S_{10} = \frac{10}{2}(-2 + 25) = 5(23) = 115$.

> [!question]- 3. Why does the harmonic series $1 + \frac{1}{2} + \frac{1}{3} + \frac{1}{4} + \dots$ diverge even though every succeeding term is strictly smaller than the preceding term?
> > [!success]- Answer
> > Having decreasing terms ($a_{n+1} < a_n$) or even $a_n \to 0$ is necessary for positive-term series convergence, not sufficient. Grouping the harmonic series by powers of two ($\frac{1}{3}+\frac{1}{4} > \frac{1}{2}$, $\frac{1}{5}+\dots+\frac{1}{8} > \frac{1}{2}$, and so on) shows the partial sums exceed $1 + k/2$ and grow to $\infty$. (Note the separate Philippine MESL MCQ naming convention in Section 1.2.)

> [!question]- 4. If 5 arithmetic means are inserted between $6$ and $30$, why is the common difference $d = 4$ rather than $24/5 = 4.8$?
> > [!success]- Answer
> > Inserting $k = 5$ means between two endpoints creates $n = k + 2 = 7$ total terms and $k + 1 = 6$ gaps. Thus $d = (30 - 6)/(5 + 1) = 24/6 = 4$.

> [!question]- 5. A ball dropped from $30\text{ m}$ rebounds to $2/3$ of its fall height on each bounce. What total vertical distance does it travel, and what wrong answer comes from forgetting the single first drop?
> > [!success]- Answer
> > Correct total distance: $D = 30 + 2\left(\frac{20}{1 - 2/3}\right) = 30 + 120 = 150\text{ m}$. Doubling the entire infinite series $2 \cdot \frac{30}{1 - 2/3} = 180\text{ m}$ mistakenly adds an extra upward stroke of $30\text{ m}$ before the first drop.

> [!question]- 6. The 3rd and 6th terms of a harmonic progression are $1/7$ and $1/16$. Find the 1st term of the HP.
> > [!success]- Answer
> > Invert to an AP: $a_3 = 7$ and $a_6 = 16$, so $d = (16 - 7)/3 = 3$ and $a_1 = 7 - 2(3) = 1$. Inverting back gives $h_1 = 1/1 = 1$.

> [!question]- 7. Two positive numbers have an arithmetic mean of $25$ and a harmonic mean of $16$. What is their geometric mean?
> > [!success]- Answer
> > Because $GM^2 = AM \cdot HM$ for any two positive numbers, $GM = \sqrt{25 \times 16} = 5 \times 4 = 20$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. AP Term, Unknown $x$, or Sum from Two Given Terms
- **Spot it.** Given two non-adjacent terms $a_m, a_k$, or three algebraic expressions in $x$ forming an AP, or asked for $S_n$ / $n$.
- **3-Minute Steps.**
  1. From two terms: compute $d = (a_m - a_k)/(m - k)$, then $a_1 = a_k - (k - 1)d$.
  2. From three expressions $A, B, C$ in $x$: set $2B = A + C$ and solve for $x$.
  3. Compute $a_n = a_1 + (n - 1)d$ and $S_n = \frac{n}{2}(a_1 + a_n)$ (or solve quadratic in $n$ if $S_n$ is given).
- **Traps & conventions.** If solving for $n$ from $S_n$ yields two positive integers, check whether later terms turn negative and cancel out; both values of $n$ are then valid. Reject non-integer or negative $n$.
- **Sanity check.** Verify $a_k + (m - k)d = a_m$, and check $S_n \approx n \times (\text{average of } a_1 \text{ and } a_n)$.

### Pattern 2. Multiples / Divisible Integers Inside an Interval
- **Spot it.** *"Find the sum of all integers divisible by $k$ between $L$ and $U$."*
- **3-Minute Steps.**
  1. Find $a_1$: smallest multiple of $k$ inside the interval ($> L$ if *"between"*, $\ge L$ if *"from ... to"*).
  2. Find $a_n$: largest multiple of $k$ inside the interval ($< U$ if *"between"*, $\le U$ if *"to"*).
  3. Count $n = \frac{a_n - a_1}{k} + 1$, then $S_n = \frac{n}{2}(a_1 + a_n)$.
- **Traps & conventions.** Dropping the $+1$ in $n = (a_n - a_1)/k + 1$ undercounts by one term; check inclusive vs. strict endpoints when $L$ or $U$ itself is divisible by $k$.
- **Sanity check.** Test the count formula on a tiny range (e.g., multiples of $5$ from $10$ to $20$: $(20-10)/5 + 1 = 3$ terms: $10, 15, 20$).

### Pattern 3. GP Unknowns, Inserting $k$ Means, and Exponential Salary / Growth
- **Spot it.** Given two GP terms $a_m, a_k$, or *"insert $k$ geometric means between $a$ and $b$"*, or constant percentage increase per step ($r = 1 + p$).
- **3-Minute Steps.**
  1. Compute $r^{m-k} = a_m / a_k$ (for $k$ inserted means, use $r^{k+1} = b / a$).
  2. Take the $(m - k)$-th root for $r$; check if $a_1 = a_k / r^{k-1}$.
  3. Compute $S_n = \frac{a_1(r^n - 1)}{r - 1}$ (for $r \neq 1$).
- **Traps & conventions.** Inserting $k$ means gives $n = k + 2$ terms, not $k + 1$ or $k$. On percentage-step problems, $5\%$ per level means $r = 1.05$, and level $5$ is $L_1 (1.05)^4$, not $L_1 (1.05)^5$.
- **Sanity check.** Multiply $a_1$ by $r$ repeatedly to confirm it lands on $a_m$.

### Pattern 4. Infinite GP & Rebounding-Ball Distance
- **Spot it.** Infinite sum $\sum a_1 r^{n-1}$ or a dropped ball rebounding to fraction $r$ of its fall height.
- **3-Minute Steps.**
  1. Confirm $|r| < 1$ (if $|r| \ge 1$, the sum diverges).
  2. For a plain infinite GP: $S_{\infty} = \frac{a_1}{1 - r}$.
  3. For a bouncing ball dropped from $H$: $D = H + 2\left(\frac{r H}{1 - r}\right) = H\left(\frac{1 + r}{1 - r}\right)$.
- **Traps & conventions.** Never use $2\frac{H}{1-r}$ (it counts the first drop twice). Capote & Mandawe prints "$r < 1$"; always verify $r > -1$ as well.
- **Sanity check.** For $r = 0.5$, a bouncing ball travels $H(1.5/0.5) = 3H$; for $r = 0$, $D = H$.

### Pattern 5. Harmonic Progression (HP) via Reciprocals
- **Spot it.** Terms listed as fractions ($1/2, 1/4, 1/6, \dots$ or $6/5, 4/3, 3/2, \dots$) labeled *"harmonic progression"*.
- **3-Minute Steps.**
  1. Invert every given HP term: $a_k = 1 / h_k$.
  2. Solve for $d = (a_m - a_k)/(m - k)$ and $a_n = a_k + (n - k)d$ in the AP.
  3. Invert the final answer: $h_n = 1 / a_n$.
- **Traps & conventions.** Do not forget the final inversion back from AP to HP, and do not subtract raw HP fractions thinking $h_2 - h_1$ is constant.
- **Sanity check.** Verify that $1/h_1, 1/h_2, \dots$ have equal differences.

### Pattern 6. Coupled AP–GP Three-Term & Mean Problems
- **Spot it.** *"Three numbers in AP have sum $S$; adding $c_1, c_2, c_3$ makes a GP"* or *"given $AM$ and $GM$ (or $HM$), find the numbers."*
- **3-Minute Steps.**
  1. Set AP terms as $(m - d), m, (m + d)$ so $m = S / 3$ immediately.
  2. Add the given shifts: $(m - d + c_1),\ (m + c_2),\ (m + d + c_3)$.
  3. Solve $(m + c_2)^2 = (m - d + c_1)(m + d + c_3)$ for $d$; pick the root matching any order condition (ascending vs. descending).
- **Traps & conventions.** Keep signs when $d < 0$; check both quadratic roots before rejecting one. For means of two positive numbers, use $GM^2 = AM \cdot HM$ directly.
- **Sanity check.** Plug the three numbers back into both the AP sum and the GP ratio check.

---

## Appendix A. Formula sheet

### A.1 Arithmetic Progression (AP)

| Quantity | Formula | Symbols & Conditions | Source |
|---|---|---|---|
| Common difference | $d = a_2 - a_1 = a_n - a_{n-1}$ | Constant additive step | Capote & Mandawe p. 11 |
| $n$th term | $a_n = a_1 + (n - 1)d = a_m + (n - m)d$ | $n, m \in \mathbb{Z}^+$ | Capote & Mandawe p. 11 |
| Sum of $n$ terms | $S_n = \frac{n}{2}(a_1 + a_n) = \frac{n}{2}[2a_1 + (n-1)d]$ | Finite $n$ terms | Capote & Mandawe p. 11 |
| Three consecutive terms | $a_3 - a_2 = a_2 - a_1 \iff 2a_2 = a_1 + a_3$ | Middle term is AM of neighbors | Capote & Mandawe p. 12 |
| Arithmetic mean (2 nums) | $AM = \frac{a + b}{2}$ | Mean of $a$ and $b$ | Capote & Mandawe p. 12 |
| Step for $k$ inserted AMs | $d = \frac{b - a}{k + 1}$ | $n = k + 2$ total terms | Derived |

### A.2 Geometric Progression (GP) & Infinite Series

| Quantity | Formula | Symbols & Conditions | Source |
|---|---|---|---|
| Common ratio | $r = \frac{a_2}{a_1} = \frac{a_n}{a_{n-1}}$ | $a_k \neq 0$ | Capote & Mandawe p. 13 |
| $n$th term | $a_n = a_1 r^{n-1} = a_m r^{n-m}$ | $r \neq 0$ | Capote & Mandawe p. 12 |
| Sum of $n$ terms | $S_n = \frac{a_1(1 - r^n)}{1 - r} = \frac{a_1 - r a_n}{1 - r}$ | Valid for all $r \neq 1$; $S_n = n a_1$ if $r = 1$ | Capote & Mandawe p. 13 |
| Geometric mean (2 nums) | $GM = \sqrt{a b}$ | $a, b > 0$; $\frac{a_3}{a_2} = \frac{a_2}{a_1}$ | Capote & Mandawe p. 13 |
| Ratio for $k$ inserted GMs | $r = \left(\frac{b}{a}\right)^{\frac{1}{k+1}}$ | $n = k + 2$ total terms | Derived |
| Infinite GP sum | $S_{\infty} = \frac{a_1}{1 - r}$ | Converges iff $\lvert r\rvert < 1$ ($-1 < r < 1$) | Capote & Mandawe p. 14[^inf-gp-cond] |
| Bouncing ball total path | $D = H + 2\left(\frac{r H}{1 - r}\right) = H\left(\frac{1+r}{1-r}\right)$ | Initial drop $H$, rebound ratio $0 < r < 1$ | Board application |
| Factorial series ($n \ge 1$) | $\sum_{n=1}^{\infty} \frac{1}{n!} = e - 1$ | $e = \sum_{n=0}^{\infty} \frac{1}{n!}$ starts at $n = 0$ with $1/0! = 1$ | Maclaurin series |

### A.3 Harmonic Progression (HP), Means & Special Sequences

| Quantity | Formula | Symbols & Conditions | Source |
|---|---|---|---|
| HP characterization | $h_n = \frac{1}{a_n}$ where $\{a_n\}$ is an AP | All $h_n, a_n \neq 0$ | Capote & Mandawe p. 14 |
| Harmonic mean (2 nums) | $HM = \frac{2 a b}{a + b}$ | $a + b \neq 0$ | Derived |
| Harmonic mean ($n$ nums) | $HM = \frac{n}{\sum_{i=1}^n (1/x_i)}$ | All $x_i \neq 0$ | Derived |
| Mean identity & ordering | $GM^2 = AM \cdot HM,\quad AM \ge GM \ge HM$ | For $a, b > 0$; equality iff $a = b$ | Derived |
| Fibonacci sequence | $F_n = F_{n-1} + F_{n-2},\ F_1 = F_2 = 1$ | $1, 1, 2, 3, 5, 8, \dots$ | Standard |
| Square pyramidal numbers | $P_n = \sum_{k=1}^n k^2 = \frac{n(n+1)(2n+1)}{6}$ | $1, 5, 14, 30, 55, \dots$ | Standard |

---

## Appendix B. Board traps

1. **Infinite GP condition "$r < 1$" vs. $|r| < 1$.** Capote & Mandawe p. 14 states that $r^n \to 0$ when $r < 1$, whereas negative ratios with $r \le -1$ (such as $r = -2$) satisfy $r < 1$ yet diverge; always require $-1 < r < 1$ ($|r| < 1$).
2. **Convergent/divergent series wording on MESL MCQs.** Standard calculus defines series convergence via $\lim_{N\to\infty} S_N$ (and the harmonic series $\sum 1/n$ diverges despite decreasing terms), whereas Philippine MESL conceptual MCQs define "divergent series" as succeeding term $>$ preceding term and "convergent series" as succeeding term $<$ preceding term. Read whether the item is a definition MCQ or a calculation problem.
3. **Factorial series starting at $1/1!$ equals $e - 1$, not $e$.** Because $e = \frac{1}{0!} + \frac{1}{1!} + \frac{1}{2!} + \dots$ starts at $n = 0$ with $1/0! = 1$, leaving out that first term reduces the sum to $e - 1 \approx 1.7183$.
4. **Doubling the initial drop on a bouncing ball.** Only the rebounds go up and down ($2 r^k H$); the initial drop $H$ occurs once. Computing $2H/(1 - r)$ overcounts by $H$.
5. **Off-by-one when inserting $k$ means.** Inserting $k$ arithmetic or geometric means between two endpoints creates $n = k + 2$ terms and $k + 1$ steps, so divide $(b - a)$ by $(k + 1)$ for AP or take the $(k + 1)$-th root of $(b/a)$ for GP.
6. **Off-by-one when counting multiples in an interval.** Between $a_1$ and $a_n$ with spacing $d$, the term count is $n = (a_n - a_1)/d + 1$, never $(a_n - a_1)/d$. Also check "between" (strict) vs. "from ... to" (inclusive).
7. **Forgetting to invert back in HP problems.** Calculating $a_n$ in the reciprocal AP gives $1/h_n$; failing to take the reciprocal at the final step is the single most common HP mistake.
8. **Summing an HP by taking $1/S_{\text{AP}}$.** The sum of reciprocals is **not** the reciprocal of the sum; HP terms must be inverted individually and summed directly (no closed-form AP-like sum exists).
9. **Even-root sign ambiguity in GP.** Solving $r^4 = 81/16$ gives $r = \pm 3/2$. Always check whether the problem specifies positive terms or allows alternating signs.
10. **Percentage growth / salary level index shift.** If level 1 is $L_1$ and each higher level increases by $p$, level $n$ is $L_1(1+p)^{n-1}$, not $L_1(1+p)^n$.
11. **Pyramidal numbers vs. square numbers.** $1, 4, 9, 16, \dots$ are square numbers; their cumulative sums $1, 5, 14, 30, 55, \dots$ are square pyramidal numbers.
12. **Harmonic mean is not the midpoint of $a$ and $b$.** The harmonic mean of $4$ and $16$ is $6.4$ (smaller than $GM = 8$ and $AM = 10$), never $10$.

---

## Appendix C. Source index

### Capote & Mandawe, *Engineering Mathematics Formulas*, Chapter 1 (pp. 11–14)

| Book Page | PDF Page | Content on Page | Pack Section |
|---|---|---|---|
| 11 | 17 (top) | XII. Arithmetic Progression definition, $n$th term ($a_n = a_1+(n-1)d$, $a_m+(n-m)d$), sum of AP, common difference | Section 2.1, 2.2 |
| 12 | 17 (bottom) | Relation between AP terms ($a_3-a_2=a_2-a_1$), Arithmetic Mean formula & Example (2 and 6), XIII. Geometric Progression definition & $n$th term | Section 2.1, 2.3, 3.1 |
| 13 | 18 (top) | Sum of GP ($r<1$ and $r>1$ forms), common ratio, term ratio relation, Geometric Mean formula & Example (2 and 8) | Section 3.1, 3.2, 3.3 |
| 14 | 18 (bottom) | XIV. Infinite Geometric Progression ($S = a_1/(1-r)$), XV. Harmonic Progression definition & Example ($1/2, 1/4, 1/6, \dots$) | Section 3.4, 4.1 |

[^conv-def]: Philippine MESL board reviewers (e.g., MESL Elements) define "divergent series" as a sequence where each succeeding term is greater than the preceding term, and "convergent series" as a decreasing sequence where each succeeding term is lesser than the preceding term. Mathematically, convergence of a series requires the sequence of partial sums $S_N$ to approach a finite limit; decreasing terms alone do not guarantee convergence (the harmonic series $\sum 1/n$ diverges).

[^gp-sum-form]: Capote & Mandawe p. 13 prints separate boxes for $r < 1$ and $r > 1$. Algebraically, $\frac{a_1(1-r^n)}{1-r} \equiv \frac{a_1(r^n-1)}{r-1}$ for every real or complex $r \neq 1$, including negative ratios; the split only keeps denominators positive when $r > 0$.

[^inf-gp-cond]: Capote & Mandawe p. 14 states "when $r < 1$ and $n = \infty$; $r^n = 0$." The exact convergence condition for $\lim_{n\to\infty} r^n = 0$ is $|r| < 1$ (i.e., $-1 < r < 1$). For $r \le -1$, $r < 1$ holds but $r^n$ fails to converge to $0$ and the infinite geometric series diverges.
