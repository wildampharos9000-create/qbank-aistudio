---
type: reading-pack
area: "Mathematics, Engineering Economics and Basic Engineering Sciences"
subject: Engineering Data Analysis
topic: "Probability & statistics"
subtopic:
  - Permutations & combinations
  - Probability
  - Conditional probability & Bayes' theorem
  - Random variables & discrete distributions
  - Continuous distributions & the normal curve
  - Joint distributions & correlation
  - Data acquisition & graphical summaries
  - Descriptive statistics
concepts:
  - fundamental counting principle
  - linear, repeated-element and circular permutations
  - combinations and committee selection
  - set operations and Venn diagrams
  - sample space, events and Kolmogorov axioms
  - addition, complement and multiplication rules
  - odds in favor, odds against and mathematical expectation
  - conditional probability, total probability and Bayes' theorem
  - discrete and continuous random variables (PMF, PDF, CDF)
  - binomial, hypergeometric, Poisson and geometric distributions
  - uniform, exponential and normal distributions (z-score)
  - joint, marginal and conditional distributions
  - measurement scales and graphical data summaries
  - mean, median, mode, RMS and weighted mean
  - range, IQR, population vs sample variance and standard deviation
  - coefficient of variation and Pearson correlation coefficient
sources:
  - "AERC Mathematics (Algebra) Day 03, pp. 4-5 (Permutations)"
  - "AERC Mathematics (Algebra) Day 04, pp. 1-4 (Combinations, Probability, Binomial, Statistics, Venn Diagrams)"
  - "Capote & Mandawe, Complete Engineering Mathematics & Sciences, Ch. 1 (pp. 14-20) & Ch. 11 (pp. 305-316)"
  - "Day 4 Algebra 4 Lecture Problems (items 8-34, 37-39)"
  - "Day 5 Probability & Statistics Lecture Problems (items 1-43) & Take Home Problems (items 1-30)"
  - "Walpole, Myers, Myers & Ye, Probability & Statistics for Engineers & Scientists, 9th ed., Ch. 1-6"
  - "Montgomery & Runger, Applied Statistics and Probability for Engineers, 7th ed., Ch. 2-6"
status: unread
board-subject: MESL
tags:
  - engineering-data-analysis
  - probability-and-statistics
  - reading-pack
semester: 2nd Year - 2nd Semester
needs:
  - "[[Algebra and Equations]]"
  - "[[Sequences, Series, and Progressions]]"
---
# Probability and statistics

> [!abstract] Overview
> - **Section 1** builds counting from the Fundamental Counting Principle through linear, repeated-element, and circular permutations, combinations, subsets, and 3-set Venn diagrams (Worked Examples 1 and 2).
> - **Section 2** establishes probability axioms, classical and geometric probability, the complement rule, mutually exclusive vs. overlapping addition rules, and odds translation (Worked Examples 3 and 4).
> - **Section 3** covers conditional probability, independent vs. dependent draws (with and without replacement), the Law of Total Probability, Bayes' theorem, system reliability, and the birthday problem (Worked Examples 5 and 6).
> - **Section 4** introduces discrete random variables, expected value, variance, and the four core discrete models: Binomial, Hypergeometric, Poisson, and Geometric (Worked Examples 7 and 8).
> - **Section 5** covers continuous random variables (Uniform, Exponential, and Normal distributions), standardization via the $Z$-score, the empirical rule, and normal table lookups (Worked Example 9).
> - **Section 6** develops joint, marginal, and conditional probability distributions, statistical independence, covariance, and Pearson's correlation coefficient $r$ (Worked Example 10).
> - **Section 7** classifies data acquisition, sampling methods, the four measurement scales, frequency distributions, and graphical summaries (histograms, frequency polygons, ogives, and box-and-whisker plots).
> - **Section 8** computes measures of central tendency (mean, median, mode, RMS, weighted, geometric, and harmonic means) and dispersion (range, IQR, population vs. sample variance and standard deviation, and coefficient of variation) (Worked Examples 11 and 12).
> - **Section 9** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** Alcorcon Engineering Review Center handouts *Mathematics (Algebra) Day 03* (pp. 4 to 5) and *Day 04* (pp. 1 to 4), cited as *(AERC Day 03, p. n)* and *(AERC Day 04, p. n)*; Roger S. Capote and Joel A. Mandawe, *Complete Engineering Mathematics & Sciences: Formulas & Principles* (Ch. 1 pp. 14 to 20, Ch. 11 pp. 305 to 316), cited as *(Capote & Mandawe p. n)*; *Day 4 Algebra 4 Lecture Problems* (items 8 to 34, 37 to 39), cited as *(Day 4 Lec #n)*; *Day 5 Probability and Statistics Lecture Problems* (items 1 to 43) and *Take Home Problems* (items 1 to 30), cited as *(Day 5 Lec #n)* and *(Day 5 TH #n)*; Walpole, Myers, Myers and Ye, *Probability & Statistics for Engineers & Scientists* (9th ed., Ch. 1 to 6), cited as *(Walpole Ch. n)*; and Montgomery and Runger, *Applied Statistics and Probability for Engineers* (7th ed., Ch. 2 to 6), cited as *(Montgomery Ch. n)*.

**How to read this pack.** Sections 1 through 3 build the combinatorial and event-probability engine that drives most MESL board questions. Sections 4 and 5 extend that engine to random variables and standard distributions. Sections 6 through 8 move from probability models to observed engineering data, covering correlation, graphical summaries, and descriptive statistics.

**Assumed background.** Algebraic manipulation, factorials, and set notation from [[Algebra and Equations]], plus summation notation and binomial expansion from [[Sequences, Series, and Progressions]]. Confidence intervals, hypothesis testing, linear regression, ANOVA, and statistical quality control continue in [[Statistical inference, regression & DOE]].

## 1. Counting principles, permutations and combinations

Probability on finite sample spaces begins with counting: if every outcome is equally likely, finding a probability reduces to counting favorable outcomes and dividing by total possible outcomes. Before touching formulas, classify every counting problem by one structural question: **does swapping two selected items produce a different outcome?** If yes, order matters and the count is a **permutation**. If no, order is irrelevant and the count is a **combination**. *(Walpole Ch. 2; Capote & Mandawe pp. 14-16)*

> [!tip] Quick fact
> - $0! = 1$ by definition, so $P(n, n) = n!/0! = n!$ and $C(n, n) = C(n, 0) = 1$. *(AERC Day 03, p. 4; Capote & Mandawe p. 16)*
> - Officers of a club (president, vice president, secretary) are a **permutation**; an unranked committee of 3 members is a **combination**.
> - Total non-empty subsets of $n$ distinct items ("at least one", "one or more friends"): $2^n - 1$. *(AERC Day 04, p. 1)*

### 1.1 Fundamental Counting Principle

When an operation is performed in $k$ sequential stages such that stage 1 has $n_1$ choices, stage 2 has $n_2$ choices for each choice in stage 1, and so on up to $n_k$ choices for stage $k$, the total number of distinct sequences is the product of the stage counts:

$$N = n_1 \times n_2 \times \cdots \times n_k$$

Every permutation formula is a direct consequence of this principle applied when each stage reduces the remaining pool by one item. For example, forming a 4-digit number from the 8 digits $\{1, 2, 3, 4, 5, 6, 7, 8\}$ yields $8^4 = 4{,}096$ numbers when repetition is allowed, and $8 \times 7 \times 6 \times 5 = 1{,}680$ numbers when digits cannot repeat. *(Walpole Ch. 2; Day 4 Lec #10)*

### 1.2 Permutations (linear, repeated elements and circular)

> [!info] Permutation
> A **permutation** is an ordered arrangement of all or part of a set of objects. Swapping any two distinct objects creates a new arrangement.
>
> Formula (linear, $r$ distinct objects from $n$): $P(n, r) = {}_nP_r = \frac{n!}{(n - r)!}$
>
> Example: arranging 3 letters from $\{A, B, C\}$ gives $P(3, 3) = 3! = 6$ ways ($ABC, ACB, BAC, BCA, CAB, CBA$).
>
> *(AERC Day 03, p. 4; Capote & Mandawe p. 14)*

Three structural variations appear repeatedly on the board exam:

1. **Permutations with identical (repeated) objects.** If $n$ objects contain $n_1$ identical items of type 1, $n_2$ of type 2, ..., $n_k$ of type $k$, then permuting identical items among themselves does not create a new arrangement. Dividing $n!$ by each internal permutation count removes the overcount:

$$P = \frac{n!}{n_1!\, n_2!\, \cdots\, n_k!}$$

*(AERC Day 03, p. 4; Capote & Mandawe p. 15)*

2. **Circular (cyclic) permutations.** Around a round table with no numbered chairs, rotating everyone one seat clockwise preserves the relative order. Fixing one person as the reference anchor leaves $n - 1$ people to arrange in a line:

$$P_{\text{circle}} = (n - 1)!$$

If the ring can also be flipped over in 3D space (beads on a necklace or keys on a plain keyring), clockwise and counterclockwise mirror images are identical, halving the count:

$$P_{\text{necklace}} = \frac{(n - 1)!}{2} \qquad (n \ge 3)$$

*(AERC Day 03, p. 5; Capote & Mandawe p. 15; Day 4 Lec #23)*

3. **Grouped or restricted arrangements.** When $k$ specific people must sit together, bind them into a single block, arrange the reduced number of units, and multiply by the internal arrangements $k!$ of the block. When two people must **not** sit together, subtract the "together" count from the unrestricted total. *(Day 4 Lec #17, #19, #26)*

> [!example] Worked Example 1. Repeated-Element and Circular Permutations (AERC Day 03 Prob. 1 & Day 4 Lec #25)
> **(a)** How many distinct permutations can be made from the letters of the word `ENGINEERING`?
> **(b)** In how many ways can 5 boys and 5 girls form a circle so that boys and girls alternate?
>
> **Basis:** Standard combinatorial counting; rotations of the circle are equivalent, reflections are distinct (people facing inward).
>
> **Part (a): Letter counts for `ENGINEERING`**
> Total letters: $n = 11$, with $3\text{ E's}$, $3\text{ N's}$, $2\text{ G's}$, $2\text{ I's}$, and $1\text{ R}$.
> $P = \frac{n!}{n_E!\, n_N!\, n_G!\, n_I!\, n_R!}$
> $P = \frac{11!}{3!\, 3!\, 2!\, 2!\, 1!} = \frac{39{,}916{,}800}{(6)(6)(2)(2)(1)} = \frac{39{,}916{,}800}{144} = 277{,}200$
>
> **Part (b): Alternating circular arrangement of 5 boys and 5 girls**
> Fix the 5 boys around the circle first: $(5 - 1)! = 4! = 24\text{ ways}$.
> Five distinct gaps now exist between the seated boys. Place the 5 girls into those 5 distinct positions: $5! = 120\text{ ways}$.
> $N = (5 - 1)! \times 5! = 24 \times 120 = 2{,}880\text{ ways}$
>
> > [!success] Answer
> > **(a)** $277{,}200\text{ permutations}$ (Option A)
> > **(b)** $2{,}880\text{ ways}$ (Option C)
>
> In Part (b), once the boys are seated, the circular symmetry is already broken, so the girls are placed into 5 distinguishable seats ($5!$, not $4!$). *(AERC Day 03, p. 5; Day 4 Lec #25)*

### 1.3 Combinations, subsets and Venn diagrams

> [!info] Combination
> A **combination** is an unordered selection of $r$ objects from $n$ distinct objects. Because each subset of size $r$ can be ordered in $r!$ ways, dividing $P(n, r)$ by $r!$ removes order dependence.
>
> Formula: $C(n, r) = {}_nC_r = \binom{n}{r} = \frac{P(n, r)}{r!} = \frac{n!}{r!(n - r)!}$
>
> Example: choosing 4 survivors out of 6 people for 4 lifejackets gives $C(6, 4) = \frac{6!}{4!\,2!} = 15$ combinations.
>
> *(AERC Day 04, p. 1; Capote & Mandawe p. 16)*

When a problem asks for the number of ways to select **at least one** (one or more) item from $n$ distinct items, sum all combinations from $r = 1$ to $n$:

$$\sum_{r=1}^{n} \binom{n}{r} = 2^n - 1$$

For example, inviting one or more of 5 friends to a party gives $2^5 - 1 = 31$ ways. *(AERC Day 04, p. 1; Day 4 Lec #32)*

For overlapping sets, the **Inclusion-Exclusion Principle** prevents double-counting elements shared by two or three categories:

$$|A \cup B| = |A| + |B| - |A \cap B|$$

$$|A \cup B \cup C| = |A| + |B| + |C| - |A \cap B| - |A \cap C| - |B \cap C| + |A \cap B \cap C|$$

When solving a 3-set Venn diagram by regions, always fill the **innermost triple intersection** $|A \cap B \cap C|$ first, then subtract it from each pairwise overlap, and finally subtract those regions from each single-set total. *(Capote & Mandawe pp. 19-20; AERC Day 04, p. 4)*

![[eda-01-counting-decision-tree.webp|480]]
*Figure 1.1: (a) Decision flowchart for selecting between the Fundamental Counting Principle, permutations, and combinations; (b) 3-set Venn diagram region breakdown for the 500-piece inspection lot in Worked Example 2. (Walpole Ch. 2; Day 4 Lec #39)*

> [!example] Worked Example 2. Committee Selection and 3-Set Defect Venn Diagram (AERC Day 04 Prob. 1 & Day 4 Lec #39)
> **(a)** How many different committees of 6 can be formed from 12 boys and 8 girls if each committee must consist of 4 boys and 2 girls? *(ME Board, April 2007)*
> **(b)** In a lot of 500 machined parts, 19 have insufficient tensile strength ($T$), 17 have a burr ($B$), and 11 have unacceptable diameter ($D$). Further, 12 have both $T$ and $B$, 7 have $T$ and $D$, 5 have $B$ and $D$, and 2 have all three defects. How many parts have no defects?
>
> **Basis:** Unordered committee selection (combinations multiplied by FCP); 3-set inclusion-exclusion.
>
> **Part (a): Independent subgroup selections**
> Ways to choose 4 boys from 12: $C(12, 4) = \frac{12!}{4!\, 8!} = \frac{12 \times 11 \times 10 \times 9}{24} = 495$
> Ways to choose 2 girls from 8: $C(8, 2) = \frac{8!}{2!\, 6!} = \frac{8 \times 7}{2} = 28$
> Total committees: $N = 495 \times 28 = 13{,}860$
>
> **Part (b): Inclusion-exclusion for at least one defect**
> $|T \cup B \cup D| = |T| + |B| + |D| - |T \cap B| - |T \cap D| - |B \cap D| + |T \cap B \cap D|$
> $|T \cup B \cup D| = 19 + 17 + 11 - 12 - 7 - 5 + 2 = 25\text{ defective parts}$
> Parts with no defects: $N_{\text{good}} = 500 - 25 = 475\text{ parts}$
>
> **Region verification (matching Figure 1.1b)**
> All three: $2$. Pairwise-only: $T\cap B = 12 - 2 = 10$, $T\cap D = 7 - 2 = 5$, $B\cap D = 5 - 2 = 3$. Single-defect only: $T = 19 - 10 - 5 - 2 = 2$, $B = 17 - 10 - 3 - 2 = 2$, $D = 11 - 5 - 3 - 2 = 1$. Sum: $2 + 10 + 5 + 3 + 2 + 2 + 1 = 25$.
>
> > [!success] Answer
> > **(a)** $13{,}860\text{ committees}$ (Option B)
> > **(b)** $475\text{ parts with no defects}$ (Option C)
>
> *(AERC Day 04, p. 1; Day 4 Lec #33, #39)*

## 2. Probability fundamentals, addition rules and odds

Probability assigns a numerical measure between $0$ and $1$ to the likelihood that an event occurs in a random experiment. A **sample space** $S$ is the set of all possible outcomes of the experiment, and an **event** $E$ is any subset of $S$. *(Walpole Ch. 2; AERC Day 04, p. 1)*

### 2.1 Kolmogorov axioms, classical probability and the complement rule

Every valid probability assignment satisfies three **Kolmogorov axioms**:
1. **Non-negativity:** $0 \le P(E) \le 1$ for every event $E$.
2. **Normalization:** $P(S) = 1$ (certain event) and $P(\emptyset) = 0$ (impossible event).
3. **Countable additivity:** If events $E_1, E_2, \dots$ are mutually exclusive ($E_i \cap E_j = \emptyset$ for $i \ne j$), then $P(E_1 \cup E_2 \cup \cdots) = P(E_1) + P(E_2) + \cdots$. *(Walpole Ch. 2; Montgomery Ch. 2)*

> [!info] Classical (Laplace) Probability
> When a finite sample space $S$ consists of $n(S)$ equally likely outcomes and event $E$ contains $n(E)$ favorable outcomes, the probability of $E$ is the ratio of favorable to total outcomes.
>
> Formula: $P(E) = \frac{n(E)}{n(S)}$
>
> Units: dimensionless (expressed as a fraction, decimal in $[0, 1]$, or percentage)
>
> Example: rolling a prime number $\{2, 3, 5\}$ on a fair 6-sided die gives $P = 3/6 = 1/2$.
>
> *(AERC Day 04, p. 1; Capote & Mandawe p. 305; Day 5 Lec #1)*

The **complement rule** follows directly from $E \cup E' = S$ and $E \cap E' = \emptyset$:

$$P(E) = 1 - P(E')$$

Whenever a question asks for the probability of **"at least one"** occurrence across multiple trials, compute $1 - P(\text{none})$ instead of summing every positive case. *(AERC Day 04, p. 2; Capote & Mandawe p. 305)*

> [!tip] Quick fact
> - **Standard 52-card deck:** 4 suits (hearts, diamonds = 26 red; spades, clubs = 26 black), 13 ranks per suit (Ace, 2 to 10, Jack, Queen, King). Face cards = 12 (J, Q, K in 4 suits); Aces are **not** face cards.
> - **Two fair dice:** 36 equally likely ordered pairs $(d_1, d_2)$. The number of ways to roll a sum $s$ rises linearly from 1 way ($s=2$) to 6 ways ($s=7$), then falls symmetrically to 1 way ($s=12$): count $= 6 - |s - 7|$.
> - **Geometric probability:** for continuous uniform outcomes over length, area, or volume, $P(E) = \frac{\text{favorable measure}}{\text{total measure}}$.

### 2.2 Addition rules: mutually exclusive vs. overlapping events

Two events $A$ and $B$ are **mutually exclusive** (disjoint) if they cannot occur at the same time ($A \cap B = \emptyset$, so $P(A \cap B) = 0$). For mutually exclusive events:

$$P(A \cup B) = P(A) + P(B)$$

For **non-mutually exclusive** (overlapping) events, adding $P(A)$ and $P(B)$ counts their intersection $A \cap B$ twice, so the overlap must be subtracted once:[^total-prob-mislabel]

$$P(A \cup B) = P(A) + P(B) - P(A \cap B)$$

*(Capote & Mandawe pp. 305-307; Walpole Ch. 2)*

![[eda-02-probability-events-and-dice.webp|480]]
*Figure 2.1: (a) Comparison of mutually exclusive vs. overlapping events in the addition rule; (b) complete 36-outcome sample space for two fair dice highlighting sums divisible by 5 (Worked Example 3). (Capote & Mandawe pp. 305-307; Day 5 Lec #3)*

> [!example] Worked Example 3. Non-Mutually Exclusive Union and Two-Dice Sums (AERC Day 04 Prob. 1 & Day 5 Lec #3)
> **(a)** A bag contains 100 balls numbered 1 to 100. One ball is drawn at random. Find the probability that its number is odd or greater than 80.
> **(b)** Two fair dice are thrown. Find the probability that the sum shown is divisible by 5.
>
> **Basis:** Equally likely outcomes; general addition rule for Part (a), mutually exclusive sums for Part (b).
>
> **Part (a): Odd ($A$) or greater than 80 ($B$)**
> $P(A) = \frac{50}{100} = 0.50$ (fifty odd numbers from 1 to 99)
> $P(B) = \frac{20}{100} = 0.20$ (twenty numbers from 81 to 100)
> Overlap $A \cap B$: odd numbers in $\{81, 83, 85, 87, 89, 91, 93, 95, 97, 99\}$ (10 numbers), so $P(A \cap B) = \frac{10}{100} = 0.10$.
> $P(A \cup B) = P(A) + P(B) - P(A \cap B)$
> $P(A \cup B) = 0.50 + 0.20 - 0.10 = 0.60$
>
> **Part (b): Two-dice sum divisible by 5**
> Possible sums range from 2 to 12; those divisible by 5 are $s = 5$ and $s = 10$ (mutually exclusive).
> From Figure 2.1b: $n(s=5) = 6 - |5 - 7| = 4$ outcomes; $n(s=10) = 6 - |10 - 7| = 3$ outcomes.
> $P(s \in \{5, 10\}) = \frac{4 + 3}{36} = \frac{7}{36} \approx 0.1944$
>
> > [!success] Answer
> > **(a)** $0.60$ (Option C)
> > **(b)** $7/36 \approx 0.1944$ (Option A)
>
> *(AERC Day 04, p. 2; Day 5 Lec #3, #12)*

### 2.3 Odds in favor and odds against

Odds express probability as a ratio of favorable outcomes $a$ to unfavorable outcomes $b$, rather than favorable to total outcomes ($a + b$):

- **Odds in favor of $E$ are $a : b$** means $P(E) = \frac{a}{a + b}$ and $P(E') = \frac{b}{a + b}$.
- **Odds against $E$ are $b : a$** means $P(E') = \frac{b}{a + b}$ and $P(E) = \frac{a}{a + b}$.

Notice that $a : b$ in favor is identical to $b : a$ against; always check the preposition ("in favor" vs. "against") before forming the fraction. *(Walpole Ch. 2; Day 5 TH #25)*

> [!example] Worked Example 4. Odds Translation and the Complement Rule (AERC Day 04 Prob. 2 & Day 5 TH #25)
> **(a)** A marksman hits a bull's-eye with probability $3/4$ on each independent shot. Find the probability of hitting the bull's-eye with at least one of the next three shots.
> **(b)** The odds against Student A solving a problem are $3 : 2$, and the odds in favor of Student B solving it are $2 : 1$. Working independently, what is the probability that the problem will be solved?
>
> **Basis:** Independent trials; complement rule $P(\text{at least one}) = 1 - P(\text{none})$.
>
> **Part (a): Marksman (3 shots)**
> Probability of missing one shot: $q = 1 - \frac{3}{4} = \frac{1}{4}$.
> Probability of missing all three shots: $P(\text{0 hits}) = \left(\frac{1}{4}\right)^3 = \frac{1}{64}$.
> $P(\text{at least 1 hit}) = 1 - \frac{1}{64} = \frac{63}{64} \approx 0.9844$
>
> **Part (b): Two independent students given in odds**[^odds-choices]
> Student A (odds against $3:2$): $P(A) = \frac{2}{3 + 2} = \frac{2}{5}$, so $P(A') = \frac{3}{5}$.
> Student B (odds in favor $2:1$): $P(B) = \frac{2}{2 + 1} = \frac{2}{3}$, so $P(B') = \frac{1}{3}$.
> Probability neither solves it: $P(A' \cap B') = \left(\frac{3}{5}\right)\left(\frac{1}{3}\right) = \frac{1}{5}$.
> $P(\text{problem solved}) = 1 - \frac{1}{5} = \frac{4}{5} = 0.80$
>
> > [!success] Answer
> > **(a)** $63/64 \approx 0.9844$ (Option D)
> > **(b)** $4/5 = 0.80$
>
> *(AERC Day 04, p. 2; Day 5 TH #25)*

## 3. Conditional probability, independence, total probability and Bayes' theorem

When partial information becomes known, the sample space shrinks to the conditioning event. Conditional probability quantifies how that updated knowledge changes the likelihood of a target event. *(Walpole Ch. 2; Montgomery Ch. 2)*

### 3.1 Conditional probability and the multiplication rule

> [!info] Conditional Probability
> The **conditional probability** of event $B$ given that event $A$ has occurred (with $P(A) > 0$) is the ratio of their joint probability to the probability of the reduced sample space $A$.
>
> Formula: $P(B \mid A) = \frac{P(A \cap B)}{P(A)}$
>
> Example: if $P(\text{both missile stages work}) = 0.95$ and $P(\text{stage 1 works}) = 0.98$, then $P(\text{stage 2 works} \mid \text{stage 1 works}) = 0.95 / 0.98 = 0.9694$.
>
> *(Capote & Mandawe p. 307; Walpole Ch. 2; Day 5 Lec #15)*

Rearranging the definition gives the **general multiplication rule** for the joint occurrence of two events:

$$P(A \cap B) = P(A)\, P(B \mid A) = P(B)\, P(A \mid B)$$

Two events $A$ and $B$ are **statistically independent** if knowing one occurred does not change the probability of the other, $P(B \mid A) = P(B)$, which reduces the multiplication rule to:

$$P(A \cap B) = P(A)\, P(B)$$

> [!warning] Independence vs. Mutual Exclusivity
> Students frequently confuse **mutually exclusive** ($P(A \cap B) = 0$) with **independent** ($P(A \cap B) = P(A)P(B)$). For two events with nonzero probabilities, they are opposites: if $A$ and $B$ are mutually exclusive, knowing $A$ occurred guarantees $B$ did **not** occur ($P(B \mid A) = 0 \ne P(B)$), so they are strongly **dependent**. *(Walpole Ch. 2)*

In mechanical reliability, a **series system** of $n$ independent components with reliabilities $R_1, R_2, \dots, R_n$ works only if all components work:

$$R_{\text{series}} = R_1 R_2 \cdots R_n$$

A **parallel (redundant) system** works if at least one component works (using the complement rule):

$$R_{\text{parallel}} = 1 - (1 - R_1)(1 - R_2) \cdots (1 - R_n)$$

*(Montgomery Ch. 2)*

### 3.2 Law of Total Probability and Bayes' theorem

Suppose events $B_1, B_2, \dots, B_k$ partition the sample space $S$ (they are mutually exclusive and exhaustive, so $\sum P(B_i) = 1$). Any event $A$ can occur through one and only one of these pathways, yielding the **Law of Total Probability**:

$$P(A) = \sum_{i=1}^{k} P(B_i)\, P(A \mid B_i)$$

Reversing the conditioning to find the posterior probability of cause $B_j$ given observed effect $A$ gives **Bayes' Theorem**:

$$P(B_j \mid A) = \frac{P(B_j)\, P(A \mid B_j)}{\sum_{i=1}^{k} P(B_i)\, P(A \mid B_i)}$$

*(Walpole Ch. 2; Montgomery Ch. 2)*

![[eda-03-probability-tree-and-bayes.webp|480]]
*Figure 3.1: (a) Probability tree for two consecutive draws without replacement from an urn of 4 black and 6 white balls (Worked Example 6); (b) Law of Total Probability tree for the master-key entry problem (Worked Example 5). (Day 5 Lec #11, #34)*

> [!example] Worked Example 5. Conditional Probability, Bayes' Reversal and Total Probability (Day 5 Lec #13, #14, #34)
> **(a)** The probability that a married man watches a television show is $0.40$, and the probability that a married woman watches it is $0.50$. The probability that a man watches the show given that his wife does is $0.70$. Find: (i) the probability that both watch the show, and (ii) the probability that a wife watches the show given that her husband does.
> **(b)** An agent has 8 master keys, only 1 of which opens a specific house. If $40\%$ of houses are usually left unlocked, find the probability that the agent can enter the house after selecting 3 keys at random.
>
> **Basis:** General multiplication rule and Bayes' reversal for Part (a); Law of Total Probability over $\{U = \text{unlocked}, L = \text{locked}\}$ for Part (b).
>
> **Part (a)(i): Joint probability $P(M \cap W)$**
> $P(M \cap W) = P(W)\, P(M \mid W)$
> $P(M \cap W) = (0.50)(0.70) = 0.35$
>
> **Part (a)(ii): Reversed conditional probability $P(W \mid M)$**
> $P(W \mid M) = \frac{P(M \cap W)}{P(M)}$
> $P(W \mid M) = \frac{0.35}{0.40} = 0.875$
>
> **Part (b): Total probability of entry (Figure 3.1b)**
> Partition: $P(U) = 0.40$, $P(L) = 1 - 0.40 = 0.60$.
> Conditional entry probabilities: $P(\text{Enter} \mid U) = 1$; if locked, choosing 3 of 8 keys gives $P(\text{Enter} \mid L) = \frac{3}{8} = 0.375$.
> $P(\text{Enter}) = P(U)\, P(\text{Enter} \mid U) + P(L)\, P(\text{Enter} \mid L)$
> $P(\text{Enter}) = (0.40)(1) + (0.60)\left(\frac{3}{8}\right) = 0.40 + 0.225 = 0.625 = \frac{5}{8}$
>
> > [!success] Answer
> > **(a)(i)** $0.35$ (Option A); **(a)(ii)** $0.875$ (Option B)
> > **(b)** $5/8 = 0.625$ (Option A)
>
> *(Day 5 Lec #13, #14, #34; Day 5 TH #2)*

### 3.3 Sampling without replacement and the birthday problem

When items are drawn **without replacement**, the pool shrinks by one after each draw, making consecutive draws **dependent**. Either trace a probability tree (summing all valid orderings) or use combinations directly:

$$P(\text{exact composition}) = \frac{\text{product of subgroup combinations}}{\binom{N}{n}}$$

In the classic **birthday problem** for $k$ people (assuming 365 equally likely days, ignoring leap years), the probability that **no two people share a birthday** multiplies decreasing ratios:

$$P(\text{all distinct}) = \frac{365}{365} \times \frac{364}{365} \times \frac{363}{365} \times \cdots \times \frac{365 - k + 1}{365} = \frac{P(365, k)}{365^k}$$

The probability that **at least two** share a birthday is the complement $1 - P(\text{all distinct})$. *(Walpole Ch. 2; Day 5 Lec #16)*

> [!example] Worked Example 6. Drawing Without Replacement and the Birthday Problem (Day 5 Lec #11, #16, #20)
> **(a)** An urn contains 4 black balls and 6 white balls. Find the probability of drawing 1 black ball and 1 white ball in two consecutive draws without replacement.
> **(b)** Two cards are drawn at random from a 52-card deck without replacement. Find the probability of drawing one Ace and one King.
> **(c)** Find the probability that no two people in a group of 7 share the same birthday.
>
> **Basis:** Without-replacement dependent draws; 365 equally likely birthdays per year.
>
> **Part (a): One black and one white ball (Figure 3.1a)**
> Two disjoint orderings exist: $(B, W)$ or $(W, B)$.
> $P(1B, 1W) = \left(\frac{4}{10}\right)\left(\frac{6}{9}\right) + \left(\frac{6}{10}\right)\left(\frac{4}{9}\right) = \frac{24}{90} + \frac{24}{90} = \frac{48}{90} = \frac{8}{15} \approx 0.5333$
> *(Check by combinations: $\frac{C(4,1)\,C(6,1)}{C(10,2)} = \frac{4 \times 6}{45} = \frac{24}{45} = \frac{8}{15}$.)*
>
> **Part (b): One Ace and one King from 52 cards**
> $P(\text{Ace and King}) = \frac{C(4, 1)\, C(4, 1)}{C(52, 2)} = \frac{4 \times 4}{1{,}326} = \frac{16}{1{,}326} = \frac{8}{663} \approx 0.0121$
>
> **Part (c): No shared birthday among 7 people**
> $P(\text{all distinct}) = \frac{365 \times 364 \times 363 \times 362 \times 361 \times 360 \times 359}{365^7}$
> $P(\text{all distinct}) = 1 \times 0.99726 \times 0.99452 \times 0.99178 \times 0.98904 \times 0.98630 \times 0.98356 \approx 0.9438$
>
> > [!success] Answer
> > **(a)** $8/15 \approx 0.5333$ (Option D, rounded to $0.53$)
> > **(b)** $8/663 \approx 0.0121$ (Option C)
> > **(c)** $0.9438 \approx 0.94$ (Option D)
>
> *(Day 5 Lec #11, #16, #20)*

## 4. Random variables, expected value and discrete distributions

A **random variable** $X$ maps each outcome in a sample space to a real number, turning qualitative events ("two defective bolts in a batch") into quantitative values that can be summed, averaged, and modeled. If $X$ takes countable isolated values ($0, 1, 2, \dots$), it is **discrete**; if $X$ can take any value in a continuous interval (length, mass, time to failure), it is **continuous**. *(Walpole Ch. 3; Montgomery Ch. 3)*

### 4.1 Probability mass function, expected value and variance

> [!info] Probability Mass Function (PMF) and Expected Value
> For a discrete random variable $X$, the **probability mass function** $p(x) = P(X = x)$ satisfies $p(x) \ge 0$ for all $x$ and $\sum_{\text{all } x} p(x) = 1$. The **cumulative distribution function** (CDF) is $F(x) = P(X \le x) = \sum_{t \le x} p(t)$.
>
> The **expected value** (mathematical expectation, or population mean $\mu$) is the probability-weighted average of all possible values:
>
> Formula: $E[X] = \mu = \sum_{\text{all } x} x\, p(x)$
>
> Variance: $\text{Var}(X) = \sigma^2 = \sum_{\text{all } x} (x - \mu)^2 p(x) = E[X^2] - \mu^2$
>
> Example: in a fair game, $E[\text{net winning}] = 0$.
>
> *(Walpole Ch. 3-4; AERC Day 04, p. 2-3)*

> [!tip] Quick fact
> - **Linearity of expectation:** $E[aX + b] = aE[X] + b$ for any constants $a, b$.
> - **Variance scaling:** $\text{Var}(aX + b) = a^2\text{Var}(X)$ (shifting data by a constant $b$ shifts the mean while leaving the spread unchanged).
> - **A fair game** has mathematical expectation $E[\text{gain}] = 0$; positive expectation favors the player, negative favors the house. *(AERC Day 04, p. 2-3)*

> [!example] Worked Example 7. Expected Value of a Dice Game and a Cost Distribution (AERC Day 04 Prob. 5 & 7)
> **(a)** In a dice game using one fair die, a player wins Php 10 if a 1 or 6 is rolled, and loses Php 5 on any other face. Find the expected winning for one roll.
> **(b)** A product's unit cost $X$ has the discrete probability distribution below. Find the expected cost $E[X]$ and standard deviation $\sigma$.
>
> | Cost $x$ | $1$ | $2$ | $3$ | $4$ | $5$ | $6$ |
> |---|---|---|---|---|---|---|
> | $p(x)$ | $0.07$ | $0.23$ | $0.46$ | $0.17$ | $0.04$ | $0.03$ |
>
> **Basis:** Discrete expectation $E[X] = \sum x\, p(x)$ and variance $\sigma^2 = E[X^2] - \mu^2$.
>
> **Part (a): Expected winning per roll**
> $P(\text{win } 10) = \frac{2}{6} = \frac{1}{3}$; $P(\text{lose } 5) = \frac{4}{6} = \frac{2}{3}$.
> $E[X] = (10)\left(\frac{1}{3}\right) + (-5)\left(\frac{2}{3}\right) = \frac{10}{3} - \frac{10}{3} = 0\text{ PHP}$
>
> **Part (b): Expected cost and standard deviation**
> Check normalization: $0.07 + 0.23 + 0.46 + 0.17 + 0.04 + 0.03 = 1.00$.
> $E[X] = 1(0.07) + 2(0.23) + 3(0.46) + 4(0.17) + 5(0.04) + 6(0.03)$
> $E[X] = 0.07 + 0.46 + 1.38 + 0.68 + 0.20 + 0.18 = 2.97$
> $E[X^2] = 1^2(0.07) + 2^2(0.23) + 3^2(0.46) + 4^2(0.17) + 5^2(0.04) + 6^2(0.03)$
> $E[X^2] = 0.07 + 0.92 + 4.14 + 2.72 + 1.00 + 1.08 = 9.93$
> $\sigma^2 = E[X^2] - (E[X])^2 = 9.93 - (2.97)^2 = 9.93 - 8.8209 = 1.1091$
> $\sigma = \sqrt{1.1091} \approx 1.0531$
>
> > [!success] Answer
> > **(a)** $\text{Php } 0.00$ (fair game; Option A)
> > **(b)** $E[X] = 2.97$, $\sigma = 1.0531$
>
> *(AERC Day 04, p. 3; Day 5 Lec #23, #24)*

### 4.2 Core discrete probability distributions

Four discrete distributions cover virtually all finite-count engineering problems:

| Distribution | Physical setup | PMF $P(X = x)$ | Mean $\mu$ | Variance $\sigma^2$ |
|---|---|---|---|---|
| **Binomial** | $n$ independent Bernoulli trials, constant success prob. $p$, $q = 1 - p$ | $\binom{n}{x} p^x q^{n-x}$ | $np$ | $npq$ |
| **Hypergeometric** | $n$ draws **without replacement** from finite lot $N$ with $K$ successes | $\frac{\binom{K}{x}\binom{N-K}{n-x}}{\binom{N}{n}}$ | $n\frac{K}{N}$ | $n\frac{K}{N}\left(1-\frac{K}{N}\right)\frac{N-n}{N-1}$ |
| **Poisson** | Count of rare events in fixed time/space at average rate $\lambda$ | $\frac{\lambda^x e^{-\lambda}}{x!}$ | $\lambda$ | $\lambda$ |
| **Geometric** | Number of independent trials until the **first** success | $q^{x-1} p$ ($x \ge 1$) | $\frac{1}{p}$ | $\frac{q}{p^2}$ |

*(Walpole Ch. 5; Montgomery Ch. 3; AERC Day 04, p. 2; Capote & Mandawe p. 309)*

> [!note] Choosing Between Binomial, Hypergeometric and Poisson
> - Use **Binomial** when draws are independent (with replacement, or from an effectively infinite process with constant defect rate $p$).
> - Use **Hypergeometric** when sampling **without replacement** from a small finite lot $N$ (rule of thumb: sample exceeds $5\%$ of the lot, $n > 0.05 N$).
> - Use **Poisson** either for arrival/defect rates per unit time or area ($\lambda$), or as a fast approximation to the Binomial when $n$ is large ($n \ge 20$) and $p$ is small ($p \le 0.05$), setting $\lambda = np$. *(Walpole Ch. 5; Montgomery Ch. 3)*

![[eda-04-discrete-distributions.webp|480]]
*Figure 4.1: (a) Binomial PMF for $n = 7, p = 0.48$ highlighting $P(X = 2) = 0.1840$; (b) close agreement between Binomial ($n = 200, p = 0.001$) and Poisson ($\lambda = 0.20$) for rare bolt defects in Worked Example 8. (AERC Day 04, p. 3; Day 5 Lec #7, #32)*

> [!example] Worked Example 8. Binomial Repeated Trials and Poisson Rare-Defect Approximation (AERC Day 04 Prob. 4 & Day 5 Lec #8, #32)
> **(a)** A cat has a litter of 7 kittens. If the probability that any kitten is female is $0.52$, find the probability that exactly 2 of the 7 kittens are male.
> **(b)** On a 10-question multiple-choice test with 4 choices per item (only 1 correct), find the probability of getting exactly 7 correct by pure guesswork.
> **(c)** A machine averages 1 defective bolt per 1,000 produced. Find the probability that an order of 200 bolts contains one or more defective bolts, using both Binomial and Poisson models.
>
> **Basis:** Independent Bernoulli trials; $\lambda = np$ for the Poisson approximation in Part (c).
>
> **Part (a): Binomial with $n = 7$, $p = P(\text{male}) = 1 - 0.52 = 0.48$, $q = 0.52$, $x = 2$**
> $P(X = 2) = \binom{7}{2} (0.48)^2 (0.52)^5$
> $P(X = 2) = (21)(0.2304)(0.0380204) = 0.18396 \approx 0.184$
>
> **Part (b): Binomial with $n = 10$, $p = 1/4 = 0.25$, $q = 0.75$, $x = 7$**
> $P(X = 7) = \binom{10}{7} (0.25)^7 (0.75)^3$
> $P(X = 7) = (120)(6.1035 \times 10^{-5})(0.421875) = 0.003090 \approx 0.0031$
>
> **Part (c): At least one defective bolt in $n = 200$ with $p = 1/1{,}000 = 0.001$**
> *Exact Binomial:*
> $P(X \ge 1) = 1 - P(X = 0) = 1 - (0.999)^{200} = 1 - 0.818649 = 0.18135 \approx 0.181$
> *Poisson approximation ($\lambda = np = 200 \times 0.001 = 0.20$):*
> $P(X \ge 1) = 1 - e^{-0.20} = 1 - 0.818731 = 0.18127 \approx 0.181$
>
> > [!success] Answer
> > **(a)** $0.184$ (Option B, rounded to $0.18$)
> > **(b)** $0.0031$ (Option C)
> > **(c)** $0.181$ (Option C; Binomial and Poisson agree to 3 significant figures)
>
> *(AERC Day 04, p. 3; Day 5 Lec #7, #8, #32)*

## 5. Continuous distributions and the normal curve

For a continuous random variable $X$ (machined shaft diameter, bearing lifetime, tensile strength), there are uncountably many possible values, so the probability of hitting any exact single number is zero: $P(X = c) = 0$. Consequently, $P(a \le X \le b) = P(a < X < b)$, and probability is computed as the **area under the probability density function (PDF)** $f(x)$:

$$P(a \le X \le b) = \int_{a}^{b} f(x)\, dx, \qquad \int_{-\infty}^{\infty} f(x)\, dx = 1, \qquad f(x) \ge 0$$

The cumulative distribution function is $F(x) = P(X \le x) = \int_{-\infty}^{x} f(t)\, dt$, so $P(a \le X \le b) = F(b) - F(a)$. *(Walpole Ch. 3, 6; Montgomery Ch. 4)*

### 5.1 Uniform and exponential distributions

1. **Continuous Uniform Distribution $U(a, b)$:** Constant density $f(x) = \frac{1}{b - a}$ on $[a, b]$ and $0$ elsewhere.
   - Mean: $\mu = \frac{a + b}{2}$; Variance: $\sigma^2 = \frac{(b - a)^2}{12}$; Probability: $P(c \le X \le d) = \frac{d - c}{b - a}$.
2. **Exponential Distribution $\text{Exp}(\lambda)$:** Models the waiting time between Poisson events (such as time between equipment failures at constant hazard rate $\lambda$, where $\text{MTBF} = 1/\lambda$).
   - PDF: $f(x) = \lambda e^{-\lambda x}$ for $x \ge 0$; CDF: $F(x) = 1 - e^{-\lambda x}$; Reliability (survival function): $R(t) = P(T > t) = e^{-\lambda t}$.
   - Mean: $\mu = \frac{1}{\lambda}$; Variance: $\sigma^2 = \frac{1}{\lambda^2}$.
   - **Memoryless property:** $P(T > s + t \mid T > s) = P(T > t)$. *(Walpole Ch. 6; Montgomery Ch. 4)*

### 5.2 Normal distribution, Z-score and empirical rule

The **normal (Gaussian) distribution** $N(\mu, \sigma^2)$ models sums of many small independent errors and dominates engineering tolerances and measurement noise:

$$f(x) = \frac{1}{\sigma\sqrt{2\pi}} \exp\left[-\frac{1}{2}\left(\frac{x - \mu}{\sigma}\right)^2\right], \qquad -\infty < x < \infty$$

Because the normal PDF has no elementary antiderivative, every normal variable $X \sim N(\mu, \sigma^2)$ is converted to the **standard normal variable** $Z \sim N(0, 1)$ by subtracting the mean and dividing by the standard deviation:

> [!info] Standard Score ($Z$-Score)
> The **$Z$-score** measures how many standard deviations an observation $x$ lies above (positive) or below (negative) the population mean $\mu$.
>
> Formula: $Z = \frac{x - \mu}{\sigma}$
>
> Units: dimensionless (number of standard deviations)
>
> Example: for $\mu = 780, \sigma = 40$, the score $x = 835$ has $Z = (835 - 780)/40 = +1.375$.
>
> *(Capote & Mandawe p. 316; Walpole Ch. 6)*

> [!tip] Quick fact
> **Empirical Rule (68-95-99.7 Rule) for any Normal distribution:**
> - Within $\mu \pm 1\sigma$: **$68.27\%$** (board approximation: $68\%$)
> - Within $\mu \pm 2\sigma$: **$95.45\%$** (board approximation: $95\%$)
> - Within $\mu \pm 3\sigma$: **$99.73\%$** (board approximation: $99.7\%$)
> - Because the curve is symmetric about $Z = 0$, $P(Z \le -z) = P(Z \ge z) = 1 - \Phi(z)$. *(Walpole Ch. 6; Montgomery Ch. 4)*

Compact reference table of standard normal cumulative probabilities $\Phi(z) = P(Z \le z)$ frequently tested on engineering exams:

| $z$ | $0.00$ | $0.50$ | $1.00$ | $1.28$ | $1.375$ | $1.50$ | $1.645$ | $1.96$ | $2.00$ | $2.33$ | $2.58$ | $3.00$ |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| $\Phi(z) = P(Z \le z)$ | $0.5000$ | $0.6915$ | $0.8413$ | $0.8997$ | $0.9154$ | $0.9332$ | $0.9500$ | $0.9750$ | $0.9772$ | $0.9901$ | $0.9951$ | $0.9987$ |
| Right tail $1 - \Phi(z)$ | $0.5000$ | $0.3085$ | $0.1587$ | $0.1003$ | $0.0846$ | $0.0668$ | $0.0500$ | $0.0250$ | $0.0228$ | $0.0099$ | $0.0049$ | $0.0013$ |

*(Walpole Table A.3; Montgomery Appendix Table III)*

When $n$ is large and both $np \ge 5$ and $nq \ge 5$, a Binomial variable $X \sim \text{Bin}(n, p)$ is approximated by $N(\mu = np, \sigma^2 = npq)$ using the **continuity correction** $\pm 0.5$ (for example, $P(X \le k) \approx P\left(Z \le \frac{k + 0.5 - np}{\sqrt{npq}}\right)$). *(Walpole Ch. 6)*

![[eda-05-normal-curve-and-zscore.webp|480]]
*Figure 5.1: (a) Standard normal distribution with the $\pm 1\sigma$, $\pm 2\sigma$, and $\pm 3\sigma$ Empirical Rule bands; (b) shaded cumulative and right-tail areas at $Z = 1.375$ for Worked Example 9. (Capote & Mandawe p. 316; Walpole Ch. 6)*

> [!example] Worked Example 9. Z-Score Standardization and Manufacturing Tolerance Yield (Capote & Mandawe p. 316 & Board Application)
> **(a)** An examination distribution has mean $\mu = 780$ and standard deviation $\sigma = 40$. Find the $Z$-score of a student scoring $x = 835$, and the probability that a randomly selected student scores above $835$.
> **(b)** A CNC lathe turns shafts with normally distributed diameters having $\mu = 50.00\text{ mm}$ and $\sigma = 0.04\text{ mm}$. Find: (i) the percentage of shafts falling within the specification $50.00 \pm 0.08\text{ mm}$, and (ii) the probability that a shaft exceeds $50.06\text{ mm}$.
>
> **Basis:** Standard normal transformation $Z = (x - \mu)/\sigma$ and standard normal CDF $\Phi(z)$.
>
> **Part (a): $Z$-score and upper-tail probability (Figure 5.1b)**
> $Z = \frac{x - \mu}{\sigma} = \frac{835 - 780}{40} = \frac{55}{40} = 1.375$
> From the standard normal table: $\Phi(1.375) = 0.9154$.
> $P(X > 835) = 1 - \Phi(1.375) = 1 - 0.9154 = 0.0846\ (8.46\%)$
>
> **Part (b)(i): Yield within $50.00 \pm 0.08\text{ mm}$ (i.e., $49.92\text{ mm}$ to $50.08\text{ mm}$)**
> $Z_{\text{lower}} = \frac{49.92 - 50.00}{0.04} = -2.00$; $Z_{\text{upper}} = \frac{50.08 - 50.00}{0.04} = +2.00$.
> $P(49.92 \le X \le 50.08) = \Phi(2.00) - \Phi(-2.00) = 0.9772 - 0.0228 = 0.9545\ (95.45\%)$
>
> **Part (b)(ii): Probability of exceeding $50.06\text{ mm}$**
> $Z = \frac{50.06 - 50.00}{0.04} = +1.50$
> $P(X > 50.06) = 1 - \Phi(1.50) = 1 - 0.9332 = 0.0668\ (6.68\%)$
>
> > [!success] Answer
> > **(a)** $Z = 1.375$; $P(X > 835) = 0.0846\ (8.46\%)$
> > **(b)(i)** $95.45\%$ within specification ($4.55\%$ scrap); **(b)(ii)** $0.0668\ (6.68\%)$
>
> *(Capote & Mandawe p. 316; Walpole Ch. 6)*

## 6. Joint distributions, covariance and linear correlation

When an engineering test records two random variables simultaneously on each unit (such as shaft diameter $X$ and surface roughness $Y$, or temperature $X$ and pressure $Y$), their simultaneous behavior is governed by a **joint distribution**. *(Walpole Ch. 3-4; Montgomery Ch. 5)*

### 6.1 Joint, marginal and conditional distributions

For discrete random variables $(X, Y)$, the **joint PMF** $p(x, y) = P(X = x, Y = y)$ satisfies $p(x, y) \ge 0$ and $\sum_x \sum_y p(x, y) = 1$. Summing across one variable recovers the **marginal PMFs**:

$$p_X(x) = \sum_y p(x, y), \qquad p_Y(y) = \sum_x p(x, y)$$

The **conditional PMF** of $Y$ given $X = x$ is $p_{Y \mid X}(y \mid x) = \frac{p(x, y)}{p_X(x)}$ (for $p_X(x) > 0$). Variables $X$ and $Y$ are **statistically independent** if and only if the joint PMF factors into the product of the marginals for every $(x, y)$:

$$p(x, y) = p_X(x)\, p_Y(y)$$

For continuous $(X, Y)$, sums are replaced by integrals over the joint PDF $f(x, y)$. *(Walpole Ch. 3; Montgomery Ch. 5)*

### 6.2 Covariance and Pearson correlation coefficient

**Covariance** measures the direction of linear co-movement between $X$ and $Y$:

$$\text{Cov}(X, Y) = E[(X - \mu_X)(Y - \mu_Y)] = E[XY] - \mu_X \mu_Y$$

If $X$ and $Y$ are independent, $\text{Cov}(X, Y) = 0$ (the converse is not always true for nonlinear relationships). Because covariance carries the product of the units of $X$ and $Y$, dividing by the standard deviations produces the dimensionless **Pearson product-moment correlation coefficient** $r$ (population symbol $\rho$):

> [!info] Pearson Correlation Coefficient ($r$)
> The **sample correlation coefficient** $r$ measures the strength and direction of the **linear** relationship between paired observations $(x_1, y_1), \dots, (x_n, y_n)$.
>
> Formula: $r = \frac{S_{xy}}{\sqrt{S_{xx}\, S_{yy}}} = \frac{\sum xy - \frac{(\sum x)(\sum y)}{n}}{\sqrt{\left[\sum x^2 - \frac{(\sum x)^2}{n}\right]\left[\sum y^2 - \frac{(\sum y)^2}{n}\right]}}$
>
> Units: dimensionless, bounded by $-1 \le r \le +1$
>
> *(Capote & Mandawe p. 316; Walpole Ch. 11; Day 5 Lec #42)*

> [!tip] Quick fact
> - $r = +1$: exact positive linear fit; $r = -1$: exact negative linear fit; $r = 0$: no linear correlation (a quadratic curve like $y = x^2$ symmetric about $0$ can have $r = 0$).
> - The **coefficient of determination** $r^2$ gives the fraction of variance in $Y$ explained by a linear relation with $X$. Correlation does not prove causation. *(Montgomery Ch. 11)*

![[eda-07-correlation-scatter-and-r.webp|480]]
*Figure 6.1: (a) Scatter plot and best-fit line for Worked Example 10 ($r = 0.9217$); (b) reference scatter patterns for $r = +1$, $r = 0$ (nonlinear parabola), and $r = -1$. (Capote & Mandawe p. 316; Montgomery Ch. 11)*

> [!example] Worked Example 10. Pearson Correlation Coefficient (EE Board Oct. 1999; Capote & Mandawe p. 316 & Day 5 Lec #42)
> Calculate the Pearson correlation coefficient $r$ between $x$ and $y$ for the six paired measurements below:
>
> | $x$ | $80$ | $84$ | $88$ | $92$ | $98$ | $104$ |
> |---|---|---|---|---|---|---|
> | $y$ | $4$ | $8$ | $10$ | $8$ | $12$ | $14$ |
>
> **Basis:** Computational Pearson $r$ formula with $n = 6$ pairs.
>
> **Step 1: Summation table**
> | $i$ | $x_i$ | $y_i$ | $x_i^2$ | $y_i^2$ | $x_i y_i$ |
> |---|---|---|---|---|---|
> | 1 | $80$ | $4$ | $6{,}400$ | $16$ | $320$ |
> | 2 | $84$ | $8$ | $7{,}056$ | $64$ | $672$ |
> | 3 | $88$ | $10$ | $7{,}744$ | $100$ | $880$ |
> | 4 | $92$ | $8$ | $8{,}464$ | $64$ | $736$ |
> | 5 | $98$ | $12$ | $9{,}604$ | $144$ | $1{,}176$ |
> | 6 | $104$ | $14$ | $10{,}816$ | $196$ | $1{,}456$ |
> | **Sum** | **$546$** | **$56$** | **$50{,}084$** | **$584$** | **$5{,}240$** |
>
> **Step 2: Corrected sums of squares and cross-products**
> $S_{xy} = \sum xy - \frac{(\sum x)(\sum y)}{n} = 5{,}240 - \frac{(546)(56)}{6} = 5{,}240 - 5{,}096 = 144.0$
> $S_{xx} = \sum x^2 - \frac{(\sum x)^2}{n} = 50{,}084 - \frac{(546)^2}{6} = 50{,}084 - 49{,}686 = 398.0$
> $S_{yy} = \sum y^2 - \frac{(\sum y)^2}{n} = 584 - \frac{(56)^2}{6} = 584 - 522.6667 = 61.3333$
>
> **Step 3: Correlation coefficient $r$**
> $r = \frac{S_{xy}}{\sqrt{S_{xx}\, S_{yy}}} = \frac{144.0}{\sqrt{(398.0)(61.3333)}} = \frac{144.0}{\sqrt{24{,}410.6667}} = \frac{144.0}{156.2391} = 0.9217$
>
> > [!success] Answer
> > $r = 0.9217$ (strong positive linear correlation; Option A; $r^2 = 84.95\%$)
>
> *(Capote & Mandawe p. 316; Day 5 Lec #42)*

## 7. Data acquisition, measurement scales and graphical summaries

Before computing summary numbers, an engineer must distinguish what kind of data was collected and how it was sampled. A **population** is the entire collection of units of interest (summarized by **parameters** such as $\mu, \sigma$), while a **sample** is a subset drawn from the population (summarized by **statistics** such as $\bar{x}, s$). *(Walpole Ch. 1; Montgomery Ch. 1, 6)*

### 7.1 Sampling methods and levels of measurement

Four probability sampling designs appear in conceptual questions:
- **Simple random sampling:** Every subset of size $n$ has an equal chance of selection.
- **Stratified sampling:** Divide the population into homogeneous strata (for example, by shift or machine line) and take a random sample from each stratum.
- **Systematic sampling:** Select every $k$-th item from an ordered production stream after a random start.
- **Cluster sampling:** Divide the population into natural groups (pallets or cartons), randomly select whole clusters, and inspect every item inside the chosen clusters. *(Montgomery Ch. 1)*

Data are classified into **qualitative (categorical)** and **quantitative (discrete or continuous)** variables, and refined into **four levels of measurement** (Stevens' scales):

| Scale | Property | Meaningful operations | Engineering example |
|---|---|---|---|
| **Nominal** | Categories only, no order | Mode, counts, proportions | Material grade (AISI 1020, 4140), defect type |
| **Ordinal** | Ranked categories, unequal gaps | Mode, median, percentiles | Mohs hardness, surface-finish visual rating |
| **Interval** | Equal intervals, arbitrary zero | Mean, SD, differences ($+$ and $-$) | Temperature in $^\circ\text{C}$ or $^\circ\text{F}$, calendar year |
| **Ratio** | Equal intervals, true absolute zero | All operations including ratios ($\times$ and $\div$) | Temperature in $\text{K}$, mass ($\text{kg}$), pressure ($\text{kPa}$ absolute) |

*(Walpole Ch. 1; Montgomery Ch. 6)*

> [!tip] Quick fact
> $40^\circ\text{C}$ is **not** twice as hot as $20^\circ\text{C}$ because Celsius is an **interval** scale ($0^\circ\text{C}$ is an arbitrary zero). Kelvin is a **ratio** scale because $0\text{ K}$ represents true zero thermal energy.

### 7.2 Frequency distributions and graphical summaries

Raw measurements are grouped into $k$ class intervals (commonly guided by **Sturges' rule**, $k \approx 1 + 3.322 \log_{10} n$, or $k \approx \sqrt{n}$) with class width $w \approx \frac{\text{Range}}{k}$. Five standard plots summarize engineering data visually:

- **Histogram:** Adjacent vertical bars over continuous class intervals whose heights represent frequency or relative frequency density. Reveals shape, center, spread, and modality.
- **Frequency polygon:** Line graph connecting class midpoints at each class frequency, closed to zero at one class below and above the data.
- **Ogive (cumulative frequency curve):** Plots cumulative frequency (or cumulative relative frequency) against **upper class boundaries**. Read the median directly at the $50\%$ cumulative level.
- **Stem-and-leaf plot:** Splits each value into leading digits (stem) and trailing digit (leaf), displaying distribution shape while retaining every exact data value.
- **Box-and-whisker plot (boxplot):** Displays the **five-number summary** ($\text{Min}, Q_1, Q_2, Q_3, \text{Max}$) and flags **outliers** outside the Tukey fences $[Q_1 - 1.5\,\text{IQR},\ Q_3 + 1.5\,\text{IQR}]$, where $\text{IQR} = Q_3 - Q_1$. *(Walpole Ch. 1; Montgomery Ch. 6)*

![[eda-06-graphical-summaries-and-boxplot.webp|480]]
*Figure 7.1: (a) Right-skewed histogram and frequency polygon illustrating the ordering Mean $>$ Median $>$ Mode; (b) annotated box-and-whisker plot with quartiles, IQR, whiskers, and the $Q_3 + 1.5\,\mathrm{IQR}$ outlier fence. (Walpole Ch. 1; Montgomery Ch. 6)*

## 8. Descriptive statistics: central tendency and dispersion

Descriptive statistics compress an observed dataset $x_1, x_2, \dots, x_n$ into numerical measures of **location** (where the center sits) and **spread** (how tightly or widely values scatter around that center). *(AERC Day 04, pp. 3-4; Capote & Mandawe pp. 310-315)*

### 8.1 Measures of central tendency

> [!info] Mean, Median and Mode
> - **Arithmetic mean** ($\bar{x}$ or $\mu$): sum of all observations divided by the count, $\bar{x} = \frac{1}{n}\sum_{i=1}^{n} x_i$. Sensitive to extreme outliers.
> - **Median** ($\tilde{x}$ or $Q_2$): the middle value of the **sorted** dataset. For odd $n$, it is the $\frac{n+1}{2}$-th entry; for even $n$, it is the average of the $\frac{n}{2}$-th and $(\frac{n}{2} + 1)$-th entries. Resistant to extreme outliers.[^median-outlier]
> - **Mode**: the most frequently occurring value (unimodal = one mode, bimodal = two, multimodal = more than two; if all values occur once, no mode). The only location measure valid for nominal data.
>
> *(AERC Day 04, p. 3; Capote & Mandawe pp. 310-312)*

Four additional means appear in engineering and MESL board problems:
- **Weighted mean:** $\bar{x}_w = \frac{\sum w_i x_i}{\sum w_i}$ (used for grouped data with class midpoints $x_i$ and frequencies $w_i$, or combined group averages).
- **Root Mean Square (RMS) value:** $x_{\text{rms}} = \sqrt{\frac{x_1^2 + x_2^2 + \cdots + x_n^2}{n}}$ (standard for AC voltage/current and vibration amplitude). *(AERC Day 04, p. 3)*
- **Geometric mean (GM):** $\text{GM} = (x_1 x_2 \cdots x_n)^{1/n}$ (used for multiplicative growth rates and ratios).
- **Harmonic mean (HM):** $\text{HM} = \frac{n}{\sum_{i=1}^{n} (1/x_i)}$ (used for averaging speeds over equal distances).

For any positive dataset, the ordering inequality holds: $\text{HM} \le \text{GM} \le \text{AM} \le \text{RMS}$, with equality only when all observations are identical.

For skewed unimodal distributions (Figure 7.1a):
- **Symmetric:** $\text{Mean} = \text{Median} = \text{Mode}$
- **Right-skewed (positively skewed, long right tail):** $\text{Mean} > \text{Median} > \text{Mode}$
- **Left-skewed (negatively skewed, long left tail):** $\text{Mean} < \text{Median} < \text{Mode}$

> [!example] Worked Example 11. Central Tendency, RMS Value and 100-Sample Summary (AERC Day 04 p. 3-4 & Day 5 Lec #37-40)
> **(a)** For the numbers $4, 5, 6, 6, 6, 8, 7, 7, 9$, find the mode, median, arithmetic mean, and RMS value.
> **(b)** In 100 random measurements of a part dimension, 45 values lie in $[0.859, 0.900]$, $0.901$ occurs once, $0.902$ occurs 3 times, $0.903$ occurs twice, $0.904$ occurs 4 times, and 45 values lie in $[0.905, 0.958]$. The smallest value is $0.859$, the largest is $0.958$, the sum of all 100 values is $91.170$, and no other value occurs more than twice. Find the mean, median, mode, and range.
>
> **Basis:** Sort data before locating the median; for $n = 100$ (even), the median averages the 50th and 51st sorted values.
>
> **Part (a): Dataset $n = 9$, sorted: $4, 5, 6, 6, 6, 7, 7, 8, 9$**
> - **Mode:** $6$ (occurs 3 times).
> - **Median:** position $\frac{9 + 1}{2} = 5\text{th entry} = 6$.
> - **Arithmetic mean:** $\bar{x} = \frac{4 + 5 + 6 + 6 + 6 + 7 + 7 + 8 + 9}{9} = \frac{58}{9} = 6.4444$.
> - **RMS value:**
> $x_{\text{rms}} = \sqrt{\frac{4^2 + 5^2 + 6^2 + 6^2 + 6^2 + 7^2 + 7^2 + 8^2 + 9^2}{9}} = \sqrt{\frac{16 + 25 + 36 + 36 + 36 + 49 + 49 + 64 + 81}{9}} = \sqrt{\frac{392}{9}} = 6.5997$
>
> **Part (b): 100-sample summary**
> - **Mean:** $\bar{x} = \frac{91.170}{100} = 0.9117$.
> - **Median:** Cumulative positions: ranks 1 to 45 are in $[0.859, 0.900]$; rank 46 is $0.901$; ranks 47 to 49 are $0.902$; ranks 50 and 51 are $0.903$. Thus $\tilde{x} = \frac{0.903 + 0.903}{2} = 0.903$.
> - **Mode:** $0.904$ (occurs 4 times; no other value exceeds frequency 3).
> - **Range:** $R = 0.958 - 0.859 = 0.099$.
>
> > [!success] Answer
> > **(a)** Mode $= 6$, Median $= 6$, Mean $= 6.4444$, RMS $= 6.5997$
> > **(b)** Mean $= 0.9117$ (D), Median $= 0.903$ (D), Mode $= 0.904$ (A), Range $= 0.099$ (A)
>
> *(AERC Day 04, pp. 3-4; Day 5 Lec #37-40)*

### 8.2 Measures of dispersion and relative variability

Spread measures how far observations scatter from the center:

1. **Range:** $R = x_{\max} - x_{\min}$ (simple, but governed solely by the two extreme values). *(Capote & Mandawe p. 313)*
2. **Interquartile Range:** $\text{IQR} = Q_3 - Q_1$ (span of the middle $50\%$, resistant to outliers).
3. **Population Variance ($\sigma^2$) and Population Standard Deviation ($\sigma$):** Used when the dataset is the **entire population** of size $N$:

$$\sigma^2 = \frac{1}{N}\sum_{i=1}^{N} (x_i - \mu)^2, \qquad \sigma = \sqrt{\sigma^2}$$

4. **Sample Variance ($s^2$) and Sample Standard Deviation ($s$):** Used when the dataset is a **sample** of size $n$ estimating an unknown population variance. Dividing by $n - 1$ (**Bessel's correction**) removes the downward bias caused by measuring deviations from the sample mean $\bar{x}$ instead of the true population mean $\mu$:

$$s^2 = \frac{1}{n - 1}\sum_{i=1}^{n} (x_i - \bar{x})^2 = \frac{\sum x_i^2 - \frac{(\sum x_i)^2}{n}}{n - 1}, \qquad s = \sqrt{s^2}$$

*(AERC Day 04, p. 4; Capote & Mandawe pp. 313-314; Walpole Ch. 1)*

5. **Coefficient of Variation (Relative Variability, CV):** Expresses standard deviation as a percentage of the mean so datasets with different units or scales can be compared directly:

$$\text{CV} = \frac{\sigma}{\mu} \times 100\% \quad \text{(population)} \qquad \text{or} \qquad \text{CV} = \frac{s}{\bar{x}} \times 100\% \quad \text{(sample)}$$

*(Capote & Mandawe p. 315)*

> [!warning] Board Convention Trap: Population ($\div n$) vs. Sample ($\div (n-1)$)
> Philippine board questions are strict when they explicitly state **"sample variance"** or **"sample standard deviation"** (always divide by $n - 1$). However, when a question asks only for **"standard deviation"** without the word "sample", older board keys frequently use the **population** divisor $n$ (for example, Day 5 TH #27 below).[^sd-convention] On the exam, compute both $\sigma$ and $s$ in your calculator's STAT mode and verify which matches the problem wording and options.

![[eda-08-dispersion-and-spread.webp|480]]
*Figure 8.1: (a) Two distributions with the same mean ($\mu = 75$) and different standard deviations; (b) deviations from the mean for Worked Example 12 comparing $\bar{x} \pm \sigma$ and $\bar{x} \pm s$. (Day 5 Lec #41; Walpole Ch. 1)*

> [!example] Worked Example 12. Population vs. Sample Variance, Standard Deviation and CV (Day 5 Lec #41 & Day 5 TH #27)
> **(a)** For the five measurements $71.3,\ 74.0,\ 74.25,\ 78.54,\ 80.6$, compute: mean, population variance, population standard deviation, sample variance, sample standard deviation, and sample coefficient of variation.
> **(b)** Find the standard deviation of the set of numbers $2,\ 9,\ 11,\ 22$.
>
> **Basis:** Exact sum of squared deviations $SS = \sum (x_i - \bar{x})^2$; compare divisors $n$ and $n - 1$.
>
> **Part (a): $n = 5$ measurements**
> **Mean:** $\bar{x} = \frac{71.3 + 74.0 + 74.25 + 78.54 + 80.6}{5} = \frac{378.69}{5} = 75.7380$
> **Sum of squared deviations:**
> $SS = (71.3 - 75.738)^2 + (74.0 - 75.738)^2 + (74.25 - 75.738)^2 + (78.54 - 75.738)^2 + (80.6 - 75.738)^2$
> $SS = 19.695844 + 3.020644 + 2.214144 + 7.851204 + 23.639044 = 56.420880$
> **Population variance & SD ($\div 5$):**
> $\sigma^2 = \frac{56.420880}{5} = 11.2842$; $\sigma = \sqrt{11.2842} = 3.3592$
> **Sample variance & SD ($\div 4$):**
> $s^2 = \frac{56.420880}{4} = 14.1052$; $s = \sqrt{14.1052} = 3.7557$
> **Sample CV:** $\text{CV} = \frac{3.7557}{75.7380} \times 100\% = 4.96\%$
>
> **Part (b): Set $\{2, 9, 11, 22\}$ ($n = 4$)**
> $\bar{x} = \frac{2 + 9 + 11 + 22}{4} = \frac{44}{4} = 11.0$
> $SS = (2 - 11)^2 + (9 - 11)^2 + (11 - 11)^2 + (22 - 11)^2 = 81 + 4 + 0 + 121 = 206.0$
> Population SD ($\div 4$): $\sigma = \sqrt{\frac{206}{4}} = \sqrt{51.5} = 7.1764$
> Sample SD ($\div 3$): $s = \sqrt{\frac{206}{3}} = \sqrt{68.6667} = 8.2865$
>
> > [!success] Answer
> > **(a)** $\bar{x} = 75.7380$; $\sigma^2 = 11.2842$, $\sigma = 3.3592$; $s^2 = 14.1052$, $s = 3.7557$; $\text{CV}_{\text{sample}} = 4.96\%$
> > **(b)** Population SD $\sigma = 7.176$ (Option C in Day 5 TH #27); Sample SD $s = 8.287$
>
> *(Day 5 Lec #41; Day 5 TH #27)*

## 9. Self-checks

> [!question]- 1. Six engineers sit around a round conference table. If two particular engineers insist on sitting next to each other, how many circular seating arrangements are possible?
> > [!success]- Answer
> > Bind the two engineers into one block, leaving $5$ units around the circle: $(5 - 1)! = 24$ circular arrangements. Inside the block, the two engineers can swap in $2! = 2$ ways. Total $= 24 \times 2 = 48$ ways.

> [!question]- 2. One card is drawn at random from a standard 52-card deck. What is the probability of drawing either a King or a Diamond?
> > [!success]- Answer
> > Non-mutually exclusive (the King of Diamonds belongs to both): $P(K \cup D) = \frac{4}{52} + \frac{13}{52} - \frac{1}{52} = \frac{16}{52} = \frac{4}{13} \approx 0.3077$. *(Day 5 TH #6)*

> [!question]- 3. Three light bulbs are drawn without replacement from a box of 15 bulbs, of which 10 are defective and 5 are good. What is the probability that none of the three chosen bulbs is defective?
> > [!success]- Answer
> > Hypergeometric (without replacement): $P(\text{all 3 good}) = \frac{C(5, 3)}{C(15, 3)} = \frac{10}{455} = \frac{2}{91} \approx 0.0220$. *(Check by sequential multiplication: $\frac{5}{15}\times\frac{4}{14}\times\frac{3}{13} = \frac{2}{91}$.)*[^bulb-misprint]

> [!question]- 4. Three trainees fire independently at a target with hit probabilities $0.30$, $0.40$, and $0.45$. What is the probability that **exactly one** trainee hits the target?
> > [!success]- Answer
> > Sum the three disjoint "one hit, two misses" outcomes:
> > $P = (0.30)(0.60)(0.55) + (0.70)(0.40)(0.55) + (0.70)(0.60)(0.45) = 0.099 + 0.154 + 0.189 = 0.442$. *(Day 5 Lec #28)*

> [!question]- 5. The probability that a patient recovers from a disease is $1/2$. If 5 patients are treated independently, what is the probability that at least 3 recover?
> > [!success]- Answer
> > Binomial ($n = 5, p = 0.5$): $P(X \ge 3) = \frac{C(5,3) + C(5,4) + C(5,5)}{2^5} = \frac{10 + 5 + 1}{32} = \frac{16}{32} = \frac{1}{2}$. *(By symmetry of $p = 0.5$, $P(X \ge 3) = P(X \le 2) = 1/2$.)* *(Day 5 TH #10)*

> [!question]- 6. Test scores are normally distributed with $\mu = 100$ and $\sigma = 15$. Using the Empirical Rule, approximately what percentage of scores fall below $85$?
> > [!success]- Answer
> > $Z = \frac{85 - 100}{15} = -1.00$. Since $68.27\%$ lies within $\pm 1\sigma$, the remaining $31.73\%$ splits equally into the two tails: $P(X < 85) = \frac{1 - 0.6827}{2} = 0.1587 \approx 15.9\%$.

> [!question]- 7. Given the sample of $n = 5$ measurements $\{2, 1, 1, 3, 5\}$, compute the sample variance $s^2$. Why is it larger than the population variance $\sigma^2$?
> > [!success]- Answer
> > $\bar{x} = \frac{12}{5} = 2.4$. $SS = (-0.4)^2 + (-1.4)^2 + (-1.4)^2 + (0.6)^2 + (2.6)^2 = 0.16 + 1.96 + 1.96 + 0.36 + 6.76 = 11.2$.
> > $s^2 = \frac{11.2}{5 - 1} = 2.8$ (whereas $\sigma^2 = \frac{11.2}{5} = 2.24$). Dividing by $n - 1$ corrects the downward bias of measuring deviations from the sample mean $\bar{x}$. *(Day 5 TH #12)*

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Counting, Permutations and Combinations
- **Spot it:** Keywords "in how many ways", "arrangements", "words/letters", "round table/necklace", "committee/hand/selection".
- **3-Minute Steps:**
  1. Ask: *does swapping two chosen items change the outcome?* Yes -> Permutation; No -> Combination.
  2. For permutations: distinct line -> `${}_nP_r$`; repeated items -> $n! / (n_1! n_2! \cdots)$; round table -> $(n-1)!$; necklace/keyring -> $(n-1)!/2$.
  3. For "must sit together": treat block of $k$ as 1 unit, then multiply by $k!$. For "not together": $\text{Total} - \text{Together}$.
  4. For "one or more" from $n$ distinct items: $2^n - 1$.
- **Traps & conventions:** In alternating round-table seating of $n$ boys and $n$ girls, only the **first** group gets $(n-1)!$; the second group gets $n!$.
- **Sanity check:** $C(n, r)$ is always smaller than $P(n, r)$ by exactly $r!$, and every valid count is a positive integer.

### Pattern 2: Union, Complement and Conditional Probability
- **Spot it:** Keywords "or", "at least one", "given that", "without replacement", "odds in favor / against".
- **3-Minute Steps:**
  1. For **"at least one"**: compute $1 - P(\text{none})$ immediately.
  2. For **"A or B"**: compute $P(A) + P(B) - P(A \cap B)$; verify whether $A$ and $B$ can happen simultaneously.
  3. For **"B given A"**: write $P(B \mid A) = P(A \cap B) / P(A)$. If $P(A \mid B)$ is given instead, find $P(A \cap B) = P(B)P(A \mid B)$ first, then divide by $P(A)$.
  4. For **without replacement** of $n$ items from a lot of $N$: use combinations $\frac{C(K,x)\,C(N-K,n-x)}{C(N,n)}$ to avoid missing orderings.
- **Traps & conventions:** Never assume $P(A \cap B) = P(A)P(B)$ unless events are independent; never forget both orderings $(B,W)$ and $(W,B)$ when using sequential fractions.
- **Sanity check:** Every probability must lie in $[0, 1]$. For "at least one", the result must exceed the largest single-trial probability.

### Pattern 3: Repeated Trials (Binomial) and Rare Defects (Poisson)
- **Spot it:** Fixed number of independent trials $n$, constant probability $p$, asking for "exactly $r$", "at least $r$", or "defective rate per 1,000".
- **3-Minute Steps:**
  1. Identify $n$, $p$ (matching the **target** event), $q = 1 - p$, and $r$.
  2. Compute $P(X = r) = {}_nC_r\, p^r q^{n-r}$ directly on the scientific calculator.
  3. If $n$ is large and $p$ is tiny ($np$ moderate), check $1 - (1-p)^n$ or Poisson $1 - e^{-np}$ for "at least one".
- **Traps & conventions:** Problems often give $P(\text{female}) = 0.52$ and ask for **males** ($p = 0.48$). Flip $p$ before substituting.
- **Sanity check:** For $p = 0.5$, the Binomial distribution is symmetric about $n/2$.

### Pattern 4: Expected Value and Odds
- **Spot it:** Keywords "expected winning", "expected cost", "fair game", "odds in favor/against".
- **3-Minute Steps:**
  1. Convert odds $a : b$ in favor to $P = \frac{a}{a+b}$; convert odds $b : a$ against to $P = \frac{a}{a+b}$.
  2. List every signed payout $x_i$ (losses are **negative**) alongside its probability $p_i$.
  3. Confirm $\sum p_i = 1$, then compute $E[X] = \sum x_i p_i$.
- **Traps & conventions:** Forgetting the minus sign on a loss turns a fair game ($E = 0$) into a positive expectation.
- **Sanity check:** $E[X]$ must lie strictly between $\min(x_i)$ and $\max(x_i)$.

### Pattern 5: Normal Distribution and Z-Score
- **Spot it:** Keywords "normally distributed", "mean $\mu$", "standard deviation $\sigma$", "$Z$-score", "within $\pm k\sigma$".
- **3-Minute Steps:**
  1. Compute $Z = (x - \mu)/\sigma$, keeping the sign.
  2. Sketch the bell curve and shade the requested region (left tail, right tail, or between two bounds).
  3. Read $\Phi(z)$ from the memorized anchors ($Z = 1 \to 0.8413$, $1.645 \to 0.95$, $1.96 \to 0.975$, $2 \to 0.9772$, $3 \to 0.9987$) or calculator `DIST` mode.
- **Traps & conventions:** Tables usually give **left-tail** area $P(Z \le z)$; subtract from $1$ for "greater than" or "exceeds".
- **Sanity check:** If $x > \mu$, then $Z > 0$ and $P(X \le x) > 0.50$.

### Pattern 6: Descriptive Statistics and Pearson Correlation $r$
- **Spot it:** Raw list of numbers asking for mean, median, mode, RMS, variance, SD, or paired $(X, Y)$ table asking for correlation $r$.
- **3-Minute Steps:**
  1. **Sort the list first** if median is asked; count $n$ carefully.
  2. Enter data into calculator `STAT` mode (`1-VAR` for single list; `A+BX` for paired $(X, Y)$).
  3. Read $\bar{x}$, $\sigma_x$ (population, $\div n$), $s_x$ (sample, $\div (n-1)$), and $r$ directly; square $\sigma_x$ or $s_x$ for variance.
- **Traps & conventions:** Always check whether the question specifies **sample** ($\div (n-1)$) or generic **standard deviation** (check both $\sigma_x$ and $s_x$ against the options).
- **Sanity check:** $\text{Median}$ and $\text{Mean}$ lie between $x_{\min}$ and $x_{\max}$; $s > \sigma$ always; $-1 \le r \le 1$.

## Appendix A. Formula Sheet

### Counting and Sets
| Quantity | Formula | Notes |
|---|---|---|
| Fundamental Counting Principle | $N = n_1 n_2 \cdots n_k$ | Sequential independent choices |
| Linear Permutation | $P(n, r) = \frac{n!}{(n-r)!}$ | Order matters; $P(n,n) = n!$ |
| Repeated-Element Permutation | $P = \frac{n!}{n_1!\, n_2!\, \cdots\, n_k!}$ | $n_1 + \cdots + n_k = n$ |
| Circular / Necklace Permutation | $P_{\text{circle}} = (n-1)!$, $P_{\text{neck}} = \frac{(n-1)!}{2}$ | Necklace allows 3D flip ($n \ge 3$) |
| Combination | $C(n, r) = \frac{n!}{r!(n-r)!}$ | Order does not matter |
| Non-empty Subsets ("at least one") | $N = 2^n - 1$ | From $n$ distinct items |
| 2-Set Inclusion-Exclusion | $\|A \cup B\| = \|A\| + \|B\| - \|A \cap B\|$ | Subtracts overlap once |
| 3-Set Inclusion-Exclusion | $\|A \cup B \cup C\| = \sum\|A\| - \sum\|A \cap B\| + \|A \cap B \cap C\|$ | Fill triple overlap first |

### Probability Rules and Distributions
| Quantity | Formula | Notes |
|---|---|---|
| Classical Probability | $P(E) = \frac{n(E)}{n(S)}$ | Equally likely outcomes |
| Complement Rule | $P(E) = 1 - P(E')$ | Key for "at least one" |
| General Addition Rule | $P(A \cup B) = P(A) + P(B) - P(A \cap B)$ | $P(A \cap B) = 0$ if mutually exclusive |
| Conditional Probability | $P(B \mid A) = \frac{P(A \cap B)}{P(A)}$ | $P(A) > 0$ |
| Multiplication Rule | $P(A \cap B) = P(A)P(B \mid A)$ | $P(A)P(B)$ if independent |
| Law of Total Probability | $P(A) = \sum_{i=1}^{k} P(B_i)P(A \mid B_i)$ | $\{B_i\}$ partitions $S$ |
| Bayes' Theorem | $P(B_j \mid A) = \frac{P(B_j)P(A \mid B_j)}{\sum_i P(B_i)P(A \mid B_i)}$ | Posterior from prior & likelihood |
| Odds Translation | In favor $a:b \implies P = \frac{a}{a+b}$; Against $b:a \implies P = \frac{a}{a+b}$ | Check preposition carefully |
| Expected Value & Variance | $\mu = E[X] = \sum x p(x)$, $\sigma^2 = E[X^2] - \mu^2$ | Continuous: replace $\sum$ with $\int$ |
| Binomial Distribution | $P(X=x) = \binom{n}{x}p^x q^{n-x}$; $\mu = np$, $\sigma^2 = npq$ | Independent trials, $q = 1 - p$ |
| Hypergeometric Distribution | $P(X=x) = \frac{\binom{K}{x}\binom{N-K}{n-x}}{\binom{N}{n}}$ | Finite lot $N$, without replacement |
| Poisson Distribution | $P(X=x) = \frac{\lambda^x e^{-\lambda}}{x!}$; $\mu = \sigma^2 = \lambda$ | Rare events; $\lambda = np$ approx. |
| Geometric Distribution | $P(X=x) = q^{x-1}p$; $\mu = 1/p$, $\sigma^2 = q/p^2$ | Trials until 1st success |
| Uniform Distribution $U(a,b)$ | $f(x) = \frac{1}{b-a}$; $\mu = \frac{a+b}{2}$, $\sigma^2 = \frac{(b-a)^2}{12}$ | $a \le x \le b$ |
| Exponential Distribution | $f(x) = \lambda e^{-\lambda x}$, $R(t) = e^{-\lambda t}$; $\mu = 1/\lambda$ | $x \ge 0$; memoryless |
| Normal $Z$-Score | $Z = \frac{x - \mu}{\sigma}$ | $\pm 1\sigma: 68.27\%$, $\pm 2\sigma: 95.45\%$, $\pm 3\sigma: 99.73\%$ |

### Descriptive Statistics and Correlation
| Quantity | Formula | Notes |
|---|---|---|
| Arithmetic Mean | $\bar{x} = \frac{1}{n}\sum x_i$ | Sensitive to outliers |
| Root Mean Square (RMS) | $x_{\text{rms}} = \sqrt{\frac{1}{n}\sum x_i^2}$ | $\text{HM} \le \text{GM} \le \text{AM} \le \text{RMS}$ |
| Range & IQR | $R = x_{\max} - x_{\min}$; $\text{IQR} = Q_3 - Q_1$ | Outlier fences: $Q_1 - 1.5\,\text{IQR}$, $Q_3 + 1.5\,\text{IQR}$ |
| Population Variance & SD | $\sigma^2 = \frac{1}{N}\sum(x_i - \mu)^2$, $\sigma = \sqrt{\sigma^2}$ | Divisor $N$ |
| Sample Variance & SD | $s^2 = \frac{1}{n-1}\sum(x_i - \bar{x})^2$, $s = \sqrt{s^2}$ | Bessel's correction ($n - 1$) |
| Coefficient of Variation | $\text{CV} = \frac{\sigma}{\mu}\times 100\%$ or $\frac{s}{\bar{x}}\times 100\%$ | Dimensionless relative spread |
| Pearson Correlation $r$ | $r = \frac{\sum xy - (\sum x)(\sum y)/n}{\sqrt{[\sum x^2 - (\sum x)^2/n][\sum y^2 - (\sum y)^2/n]}}$ | $-1 \le r \le +1$ |

## Appendix B. Board Traps

1. **Confusing permutations and combinations.** Ask whether swapping two chosen items changes the outcome. Officers (President, VP, Secretary) require $P(n, r)$; committees require $C(n, r)$.
2. **Applying $(n-1)!$ twice in alternating circular seating.** Seating 5 boys and 5 girls alternately around a table gives $(5-1)! \times 5! = 2{,}880$, not $(4!)(4!)$. Once the first group is placed, the remaining seats are distinguishable.
3. **Forgetting the reflection factor $1/2$ on necklaces and keyrings.** A round table has $(n-1)!$ arrangements; a bead necklace or plain keyring that can be flipped in 3D has $(n-1)!/2$.
4. **Assuming $P(A \cap B) = P(A)P(B)$ for dependent or overlapping events.** That factorization holds only for independent events. For "odd or greater than 80" on balls 1 to 100, count the actual overlap ($10/100$), never guess.
5. **Confusing mutually exclusive with independent.** Nonzero mutually exclusive events have $P(A \cap B) = 0$, so knowing one occurred forces the other to have probability zero (complete dependence).
6. **Counting Aces as face cards.** A 52-card deck has 12 face cards (J, Q, K across 4 suits), not 16.
7. **Inverting "odds in favor" and "odds against".** Odds against $3:2$ means $P(\text{success}) = 2/5$, not $3/5$.
8. **Missing the second ordering in sequential without-replacement draws.** Drawing 1 black and 1 white ball from an urn without replacement requires adding $P(B,W) + P(W,B)$ (or using Hypergeometric combinations directly).
9. **Using the wrong $p$ in Binomial problems.** When given $P(\text{female}) = 0.52$ and asked for exactly 2 males, set $p = 0.48$, not $0.52$.
10. **Finding median without sorting the dataset first.** Unsorted board lists (such as `13, 18, 13, 14, 13, 16, 14, 21, 13`) deliberately place a distractor at the middle index.
11. **Population ($\div n$) vs. sample ($\div (n-1)$) standard deviation.** Use $n - 1$ whenever "sample variance" or "sample standard deviation" is stated; when a board item says only "standard deviation", check both $\sigma$ and $s$ against the printed choices.
12. **Reading a left-tail $Z$-table as a right-tail probability.** Standard tables give $\Phi(z) = P(Z \le z)$. For "greater than $x$", always compute $1 - \Phi(z)$.

## Appendix C. Source Index and Figure Specifications

### Source Index

**AERC Mathematics (Algebra) Day 03 (pp. 4 to 5)**
| Pages | Topic in source | Where it landed |
|---|---|---|
| pp. 1 to 3 | Clock, geometric, investment, variation, binomial theorem, partial fractions | Outside scope ([[Algebra and Equations]]) |
| p. 4 | Section V: Permutations (linear, repeated elements) and `ABC` example | Section 1.2 |
| p. 5 | `BANANA` example, Circular Permutations, Problems 1 to 3 (`ENGINEERING`, 4-person table, 4 flags) | Section 1.2, Worked Example 1 |

**AERC Mathematics (Algebra) Day 04 (pp. 1 to 4)**
| Pages | Topic in source | Where it landed |
|---|---|---|
| p. 1 | Section I: Combinations + Problems 1 to 4; Section II: Probability definition & Mutually Exclusive | Sections 1.3, 2.1, 2.2, Worked Example 2 |
| p. 2 | Independent & dependent events, Problems 1 to 4; Section III: Laws of Probability & Expectation; Section IV: Binomial + Problems 1 to 2 | Sections 2.1, 2.2, 3.1, 4.1, 4.2, Worked Examples 3, 4, footnote `[^total-prob-mislabel]` |
| p. 3 | Binomial & Expectation Problems 3 to 10; Section V: Measures of Central Tendency (Mode, Median, Mean, RMS) + Example | Sections 4.1, 4.2, 8.1, Worked Examples 7, 8, 11, footnote `[^ticket-typo]` |
| p. 4 | Section VI: Measures of Dispersion (SD, Sample SD, Variance) + Problems 1 to 2; Venn Diagram Problems 1 to 2 | Sections 1.3, 8.1, 8.2, Worked Example 11 |

**Capote & Mandawe, *Complete Engineering Mathematics & Sciences* (Ch. 1 & Ch. 11)**
| Pages (Book / PDF) | Topic in source | Where it landed |
|---|---|---|
| pp. 14 to 16 (PDF pp. 18 to 19) | Ch. 1 XVI: Permutations, repeated objects (`MISSISSIPPI`), cyclic permutations, combinations | Sections 1.1 to 1.3 |
| pp. 19 to 20 (PDF p. 21) | Ch. 1: Set operations and 2-set / 3-set Venn diagram board examples | Section 1.3 |
| pp. 305 to 307 (PDF pp. 164 to 165) | Ch. 11: Probability definition, complement, mutually exclusive & non-mutually exclusive joint probability | Sections 2.1, 2.2 |
| pp. 307 to 310 (PDF pp. 165 to 166) | Ch. 11: Conditional, independent, and repeated-trials (Binomial) probability | Sections 3.1, 4.2 |
| pp. 310 to 315 (PDF pp. 166 to 168) | Ch. 11 Statistics: Median, Mode, Mean, Range, Variance, Standard Deviation, Relative Variability | Sections 8.1, 8.2, footnote `[^median-outlier]` |
| p. 316 (PDF p. 169) | Ch. 11: $Z$-score example ($x=835$) and Pearson Correlation Coefficient $r$ (EE Board Oct. 1999) | Sections 5.2, 6.2, Worked Examples 9, 10 |

**Day 4 & Day 5 Review Problem Sets and Textbooks**
| Source | Items / Chapters used | Where it landed |
|---|---|---|
| Day 4 Algebra 4 Lecture Problems | Items 8 to 34 (counting, permutations, circular, combinations), 37 to 39 (sets & Venn) | Sections 1.1 to 1.3, Worked Examples 1, 2 |
| Day 5 Prob. & Stat. Lecture Problems | Items 1 to 43 (dice, binomial, balls, conditional/Bayes, birthday, cards, expected value, stats, Pearson $r$) | Sections 2 to 4, 6, 8, Worked Examples 3, 5 to 8, 10 to 12, Self-Check 4 |
| Day 5 Prob. & Stat. Take Home Problems | Items 1 to 30 (odds #25, sample variance #12, pop. SD #27, bulbs #28, recovery #10, cards #6) | Worked Examples 4, 5, 12, Self-Checks 2, 3, 5, 7, footnotes `[^odds-choices]`, `[^sd-convention]`, `[^bulb-misprint]` |
| Walpole et al. (9e) & Montgomery & Runger (7e) | Ch. 1 to 6 (axioms, Bayes, discrete/continuous distributions, joint distributions, data scales, boxplots) | Sections 2.1, 3.1 to 3.3, 4.1 to 4.2, 5.1 to 5.2, 6.1 to 6.2, 7.1 to 7.2 |

### Figure Specifications (`Images/`)

| Filename | Section | Basis and Content |
|---|---|---|
| `eda-01-counting-decision-tree.webp` | Section 1.3 | Two-panel schematic: (a) counting method selection flowchart (FCP, linear/repeated/circular permutation, combination); (b) 3-set Venn diagram for Worked Example 2 ($U = 500$, all 8 region counts). |
| `eda-02-probability-events-and-dice.webp` | Section 2.2 | Two-panel schematic: (a) mutually exclusive vs. overlapping Venn diagrams for the addition rule; (b) $6 \times 6$ two-dice sum matrix highlighting sums divisible by 5 ($7/36$) and sum 7 ($6/36$). |
| `eda-03-probability-tree-and-bayes.webp` | Section 3.2 | Two-panel probability trees: (a) without-replacement urn draws (4B, 6W -> $8/15$); (b) Law of Total Probability for the master-key problem ($0.40 \times 1 + 0.60 \times 3/8 = 5/8$). |
| `eda-04-discrete-distributions.webp` | Section 4.2 | Two-panel matplotlib PMF plots: (a) Binomial($n=7, p=0.48$) highlighting $P(X=2) = 0.1840$; (b) Binomial($n=200, p=0.001$) vs. Poisson($\lambda=0.20$) side-by-side comparison. |
| `eda-05-normal-curve-and-zscore.webp` | Section 5.2 | Two-panel matplotlib normal plots: (a) standard normal curve with $\pm 1\sigma, \pm 2\sigma, \pm 3\sigma$ Empirical Rule bands; (b) shaded $Z = 1.375$ cumulative ($0.9154$) and right-tail ($0.0846$) areas. |
| `eda-06-graphical-summaries-and-boxplot.webp` | Section 7.2 | Two-panel matplotlib plots: (a) right-skewed histogram and frequency polygon marking Mode, Median, and Mean; (b) annotated box-and-whisker plot showing $Q_1, Q_2, Q_3$, IQR, whiskers, and $1.5\,\text{IQR}$ outlier fence. |
| `eda-07-correlation-scatter-and-r.webp` | Section 6.2 | Two-panel matplotlib scatter plots: (a) Worked Example 10 paired data with best-fit line ($r = 0.9217$); (b) reference scatter patterns for $r = +1$, nonlinear $r = 0$, and $r = -1$. |
| `eda-08-dispersion-and-spread.webp` | Section 8.2 | Two-panel matplotlib plots: (a) tight ($\sigma = 4$) vs. wide ($\sigma = 10$) distributions sharing $\mu = 75$; (b) Worked Example 12 deviations comparing population $\sigma$ and sample $s$ bands. |

[^total-prob-mislabel]: AERC Day 04 (p. 2, Section III-B) labels the formula $P(A + B) = P(A) + P(B) - P(A) \times P(B)$ as the "Law of Total Probability." That equation is actually the **General Addition Rule** for the union of two events, and writing $P(A \cap B) = P(A) \times P(B)$ holds only when $A$ and $B$ are **independent**. In general, $P(A \cup B) = P(A) + P(B) - P(A \cap B)$, whereas the true Law of Total Probability is the partition formula $P(A) = \sum P(B_i)P(A \mid B_i)$ covered in Section 3.2. *(AERC Day 04, p. 2; Walpole Ch. 2)*

[^odds-choices]: In Day 5 Take Home Problem #25 ("odds against student A are 3:2 and odds in favor of student B are 2:1"), exact computation gives $P(A) = 2/5$, $P(B) = 2/3$, and $P(A \cup B) = 1 - (3/5)(1/3) = 4/5 = 0.80$. None of the printed choices (`2/13`, `3/7`, `4/15`, `5/6`) equals $4/5$; Option D (`5/6`) would result only if $P(A)$ were $1/2$ instead of $2/5$. *(Day 5 TH #25)*

[^ticket-typo]: AERC Day 04 (p. 3, Section IV Problem 8) prints "A total of 90 tickets, numbered 1-190, are sold. Find the probability that the winning number is between 79 and 179." Numbering 1 to 190 contains 190 integers (not 90), making the problem statement internally inconsistent as printed. *(AERC Day 04, p. 3)*

[^median-outlier]: Capote & Mandawe (p. 311) states that "Median is not affected by the values of the data." More precisely, the median is **resistant to extreme values (outliers)**, though it still depends on the ordering and values of the middle one or two observations. *(Capote & Mandawe p. 311)*

[^sd-convention]: Day 5 Take Home Problem #27 asks for "the standard deviation of the set of numbers 2, 9, 11 and 22" and prints `7.176` as Option C, which is the **population** standard deviation $\sigma = \sqrt{206/4} = 7.1764$, whereas the sample standard deviation is $s = \sqrt{206/3} = 8.2865$. By contrast, Day 5 Take Home Problem #12 explicitly asks for "sample variance ($s^2$)" of `{2, 1, 1, 3, 5}` and uses the sample divisor $n - 1 = 4$ to obtain $2.8$. *(Day 5 TH #12, #27)*

[^bulb-misprint]: Day 5 Take Home Problem #28 states "Three light bulbs are chosen from 15 bulbs of which 10 are defective. What is the probability that none is defective?" With 10 defective and 5 good bulbs, $P(\text{all 3 good}) = C(5,3)/C(15,3) = 10/455 = 2/91$. The printed choice `24/91` corresponds to 5 defective and 10 good bulbs ($C(10,3)/C(15,3) = 120/455 = 24/91$), indicating a reversed count in the handout stem. *(Day 5 TH #28)*
