---
type: reading-pack
area: Mathematics, Engineering Economics and Basic Engineering Sciences
subject: Engineering Economics
semester: 3rd Year - 1st Semester
topic: "Interest & time value of money"
subtopic:
  - Simple & compound interest
  - Present & future worth
concepts:
  - Goods, supply and demand, diminishing returns, market structures
  - Fixed, variable, incremental, sunk and opportunity cost
  - Ordinary and exact simple interest, banker's rule, leap-year rule
  - Discount and rate of discount
  - Compound interest, single-payment factors, doubling time
  - Nominal, effective and continuous rates
  - Ordinary annuity, annuity due, deferred annuity
  - Perpetuity and capitalized cost
  - Arithmetic and geometric gradient series
  - Factor notation and cash-flow equivalence
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 12 Engineering Economics, interest and annuity sections (book pp. 317-325; PDF pp. 169-174), contents list PDF p. 5"
  - "Blank & Tarquin, Engineering Economy, Ch. 1 to 4 (chapters only)"
  - "Sullivan, Wicks & Koelling, Engineering Economy, Ch. 1, 2 and 4 (chapters only)"
  - "Sta. Maria, Engineering Economy (Philippine usage; chapter-level reference)"
status: unread
board-subject: MESL
tags:
  - Engineering-economics
  - Time-value-of-money
  - Interest
  - Annuities
  - Gradient-series
needs:
  - "[[Algebra and Equations]]"
  - "[[Sequences, Series, and Progressions]]"
---

# Time Value of Money, Interest and Cash Flow Equivalence

> [!abstract] Overview
> - **Section 1 (Economic concepts):** goods, supply and demand, diminishing returns, market structures and the five cost types.
> - **Section 2 (Notation):** the symbols and factor names $(F/P,i,n)$ to $(A/G,i,n)$ that [[Evaluating Engineering Alternatives]], [[Depreciation, Depletion and Taxes]], [[Replacement, Breakeven and Risk]] and [[Financial Accounting and Capital Financing]] reuse without redefining.
> - **Sections 3 to 6 (Interest):** simple interest (ordinary, exact, banker's rule, leap years), discount, compound interest, nominal, effective and continuous rates.
> - **Sections 7 and 8:** cash-flow diagrams, equivalence and the focal date.
> - **Sections 9 to 11 (Series):** ordinary annuity, sinking fund, amortization, annuity due, deferred annuity, perpetuity, capitalized cost, arithmetic and geometric gradients.
> - **Worked examples:** eighteen examples in board format (pesos, exact and ordinary interest), one of them Mandawe's own. The Solving Guide and Appendices A to C close the pack.

**Sources.** The paged source is Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 12 *Engineering Economics*, the interest, annuity and gradient sections on book pp. 317 to 325 (PDF pp. 169 to 174 of the staged copy), cited *(Capote & Mandawe p. n)* with the printed page. Economic concepts and cost types come from standard engineering-economy texts (Blank and Tarquin; Sullivan, Wicks and Koelling; Sta. Maria) cited by chapter only. Worked examples are board-style problems built on the relations of the section they sit in, and the one example taken from Mandawe keeps its wording.

**How to read this pack.** Sections 1 and 2 are description and vocabulary. From Section 3 on, every section follows the same pattern: the relation, why it holds, then examples with each calculation step on its own line. Every later problem in this course is a combination of three moves: **put the cash flows on a time axis**, **make the interest period and the payment period agree**, and **move every amount to one date with the right factor**. Sections 7 and 8 state those moves explicitly; Sections 9 to 11 add the series factors that shorten the work.

**Assumed background.** Powers, roots and logarithms ([[Limits and Continuity]] for the limit $(1+r/m)^m\to e^r$ used in Section 6) and the geometric series (used to derive the annuity factors in Section 9).

---

## 1. Economic concepts

**Engineering economy** is the part of engineering that compares alternatives in money terms over time. The cost definitions in Section 1.4 matter most: every later pack must decide which costs belong in an analysis *(Blank & Tarquin Ch. 1; Sullivan et al. Ch. 1 and 2)*.

### 1.1 Goods and services

> [!info] Goods
> **Goods** are the things that satisfy human wants. **Consumer goods** (food, clothing, a household appliance) are bought by the final user to satisfy a want directly. **Producer goods** (a lathe, a boiler, a pump) are bought to make other goods or services. A **necessity** is a good whose demand stays nearly constant when its price changes or incomes fall; a **luxury** is a good bought in larger quantities only when incomes rise.
>
> *(Blank & Tarquin Ch. 1; Sta. Maria, introductory chapter)*

### 1.2 Supply and demand

> [!info] Law of demand and law of supply
> **Law of demand:** at a higher price consumers buy a smaller quantity, other things equal. **Law of supply:** at a higher price producers offer a larger quantity, other things equal. The **equilibrium price** is the price at which the quantity demanded equals the quantity supplied.
>
> *(Sullivan, Wicks & Koelling Ch. 2; Blank & Tarquin Ch. 1)*

The demand curve slopes downward and the supply curve slopes upward on a price-quantity plot, so the two intersect once. If demand rises (the whole curve shifts right) against an unchanged supply curve, equilibrium price and quantity both rise.

> [!example] Worked Example 1. Equilibrium price and a demand shift
> The demand for a spare part is $Q_d=120-2p$ and the supply is $Q_s=-20+5p$, with $Q$ in units per month and $p$ in pesos per unit. (a) Find the equilibrium price and quantity. (b) A new contract raises demand to $Q_d=150-2p$. Find the new equilibrium.
>
> **Basis.** Linear curves, no other changes. Own board-style example built on Section 1.2.
>
> **(a) Equilibrium**
>
> $Q_d=Q_s$
>
> $120-2p=-20+5p$
>
> $140=7p \Rightarrow p=20$
>
> $Q=120-2(20)=80$ units
>
> **(b) After the shift**
>
> $150-2p=-20+5p$
>
> $170=7p \Rightarrow p=24.29$
>
> $Q=150-2(24.29)=101.43$ units
>
> > [!success] Answer
> > (a) **P20 per unit, 80 units per month.** (b) **P24.29 per unit, 101.4 units per month.** More demand against an unchanged supply curve raises both price and quantity.

![[15.1-01-supply-demand.png|480]]
*Fig. 1. Demand and supply of Example 1; E1 before and E2 after the demand shift.*

### 1.3 Diminishing returns and market structures

> [!info] Law of diminishing returns
> **Law of diminishing returns:** when units of one input are added to a fixed amount of the other inputs, the output added by each extra unit (the **marginal product**) eventually falls.
>
> *(Sullivan, Wicks & Koelling Ch. 2; Blank & Tarquin Ch. 1)*

The mechanism is physical: a plant has a fixed number of machines, so later workers share them and crowd the floor. Output keeps rising at a falling rate and eventually stops. In Table 1 the marginal product peaks at the third worker.

| Workers | Total output (units/day) | Marginal product | Average product |
|---|---|---|---|
| 1 | 10 | 10 | 10.0 |
| 2 | 24 | 14 | 12.0 |
| 3 | 39 | 15 | 13.0 |
| 4 | 52 | 13 | 13.0 |
| 5 | 61 | 9 | 12.2 |
| 6 | 67 | 6 | 11.2 |
| 7 | 70 | 3 | 10.0 |
| 8 | 70 | 0 | 8.8 |

*Table 1. Illustrative data (marginal product = change in total output; average product = output per worker).*

![[15.1-02-diminishing-returns.png|520]]
*Fig. 2. Total, marginal and average product for Table 1.*

> [!tip] Quick fact
> - Marginal product above average product pulls the average up; marginal product below average pulls it down. The two curves cross at the maximum of the average (here between workers 3 and 4).

**Market structures** describe how many sellers there are and how much control each has over price *(Sullivan et al. Ch. 2; Blank & Tarquin Ch. 1)*:

| Structure | Sellers | Product | Control over price | Typical case |
|---|---|---|---|---|
| Perfect competition | Very many | Identical | None; seller is a price taker | Agricultural commodities |
| Monopoly | One | No close substitute | Large, limited by demand and regulation | A franchised utility |
| Oligopoly | A few | Identical or differentiated | Shared; each firm reacts to the others | Cement, petroleum retailing |
| Monopolistic competition | Many | Differentiated | Small | Restaurants, retail brands |

*Table 2. Market structures (standard textbook classification). The course outline names perfect competition, monopoly and oligopoly; monopolistic competition is added for completeness.*

### 1.4 Cost types

Every analysis starts by deciding which costs matter. The five types below are the board's list *(Sullivan et al. Ch. 2; Blank & Tarquin Ch. 1)*.

> [!info] Cost types
> - **Fixed cost:** does not change with the quantity produced over the period considered (rent, insurance, salaries, depreciation of the plant).
> - **Variable cost:** changes in proportion to the quantity produced (raw material, direct labor, energy of the process).
> - **Incremental cost:** the additional cost of a **change**: one more unit, or one more alternative compared with another. Incremental cost is the difference between two cost totals.
> - **Sunk cost:** money already spent that no decision now can recover. It is **ignored** in comparing alternatives.
> - **Opportunity cost:** the benefit given up by committing a resource to one use instead of its best alternative use. It is a real cost of the chosen alternative even when no cash is paid.
>
> *(Sullivan et al. Ch. 2; Blank & Tarquin Ch. 1)*

Total cost is fixed cost plus variable cost. **Average (unit) cost** is total cost divided by quantity and falls as fixed cost is spread over more units; the **marginal** or incremental cost per extra unit is the variable cost per unit when fixed costs do not change.

> [!example] Worked Example 2. Fixed, variable, average and incremental cost
> A plant has fixed costs of P180,000 per year and a variable cost of P45 per unit. (a) Find the total and average cost at 3,000 units. (b) Find the incremental cost of raising output to 3,500 units and the average cost at 3,500 units.
>
> **Basis.** Fixed cost unchanged between 3,000 and 3,500 units. Own board-style example built on Section 1.4.
>
> **(a) At 3,000 units**
>
> $C=C_F+vq=180\,000+45(3000)=315\,000$
>
> $\bar C=315\,000/3000=105$ per unit
>
> **(b) At 3,500 units**
>
> $C=180\,000+45(3500)=337\,500$
>
> Incremental cost $=337\,500-315\,000=22\,500$ (equal to $45\times 500$)
>
> $\bar C=337\,500/3500=96.43$ per unit
>
> > [!success] Answer
> > (a) **P315,000 total; P105 per unit.** (b) **Incremental cost P22,500 (P45 per unit); average cost falls to P96.43 per unit.** The average is larger than the incremental cost because it carries a share of the fixed cost.

![[15.1-03-cost-behaviour.png|480]]
*Fig. 3. Fixed, variable and total cost of Example 2.*

> [!warning] Sunk cost and opportunity cost
> A machine bought two years ago for P600,000 (book value P350,000) can be sold today for P280,000. The P600,000 and P350,000 are **sunk** and never enter a keep-or-replace decision; the **opportunity cost** of keeping it is the P280,000 it would bring. Comparing a replacement against the P350,000 book value is the commonest sunk-cost error on the board.
>
> *(Sullivan et al. Ch. 2; own example)*

---

## 2. Notation and the factor symbols

Everything from here on uses one set of symbols, defined once. Later packs in this course use them without comment.

> [!info] Symbols
> | Symbol | Meaning | Unit |
> |---|---|---|
> | $P$ | Present amount, at time $0$ | pesos |
> | $F$ | Future amount, at the end of period $n$ | pesos |
> | $A$ | End-of-period uniform payment (annuity, annual worth) | pesos per period |
> | $G$ | Arithmetic gradient: the constant increase in the payment each period | pesos per period |
> | $g$ | Geometric gradient: the constant percentage change in the payment each period | decimal |
> | $i$ | Interest rate **per interest period** | decimal per period |
> | $n$ | Number of interest periods | periods |
> | $r$ | Nominal annual rate | decimal per year |
> | $m$ | Compounding periods per year | number |
> | $i_{\text{eff}}$ | Effective annual rate (Mandawe's ERI) | decimal per year |
> | $d$ | Rate of discount | decimal per period |
> | $I$, $D$ | Interest earned; discount | pesos |
>
> *(Capote & Mandawe pp. 317-323)*[^r-clash]

> [!info] Factor notation
> A factor is written $(X/Y,\,i,\,n)$ and read **"find $X$, given $Y$"**. The unknown is on top, the given below. For example $(F/P,\,8\%,\,10)$ means: find $F$ given $P$, at 8 % per period, over 10 periods. The six standard pairs and the two gradient factors are:
>
> | Factor | Name | Formula |
> |---|---|---|
> | $(F/P,i,n)$ | Single-payment compound amount | $(1+i)^n$ |
> | $(P/F,i,n)$ | Single-payment present worth | $(1+i)^{-n}$ |
> | $(F/A,i,n)$ | Uniform-series compound amount | $\dfrac{(1+i)^n-1}{i}$ |
> | $(A/F,i,n)$ | Sinking fund | $\dfrac{i}{(1+i)^n-1}$ |
> | $(P/A,i,n)$ | Uniform-series present worth | $\dfrac{1-(1+i)^{-n}}{i}$ |
> | $(A/P,i,n)$ | Capital recovery | $\dfrac{i}{1-(1+i)^{-n}}$ |
> | $(P/G,i,n)$ | Gradient present worth | $\dfrac{1}{i}\left[\dfrac{1-(1+i)^{-n}}{i}-\dfrac{n}{(1+i)^n}\right]$ |
> | $(A/G,i,n)$ | Gradient uniform series | $\dfrac1i-\dfrac{n}{(1+i)^n-1}$ |
>
> The geometric-gradient present worth has no tabulated factor; it is written out in Section 11.2.
>
> *(Capote & Mandawe pp. 318-323; Blank & Tarquin Ch. 2 and 3)*

The pairs are **reciprocals**: $(P/F)=1/(F/P)$, $(A/F)=1/(F/A)$, $(A/P)=1/(P/A)$. The series factors are linked by one more identity that the board uses constantly:

$$(A/P,i,n)=(A/F,i,n)+i$$

![[15.1-04-factor-map.png|520]]
*Fig. 4. Factor map: each arrow reads "given the tail, find the head"; the label is the factor to multiply by. Capote & Mandawe pp. 318-323.*

> [!tip] Quick fact
> - Time $0$ "now"; $t=n$ is the **end** of period $n$. Every payment is assumed to fall at the end of its period unless the problem says otherwise (annuity due, Section 9.3).

> [!tip] Quick fact
> The rate $i$ in a factor is always the **rate per period** of the payments or compounding in the problem: a nominal 12 % compounded monthly is $i=1\%$ with $n$ in months (Section 6).

A short computed factor table lets the reader check a calculator. Table 3 is at $i=10\%$.

| $n$ | $(F/P)$ | $(P/F)$ | $(F/A)$ | $(A/F)$ | $(P/A)$ | $(A/P)$ | $(P/G)$ | $(A/G)$ |
|---|---|---|---|---|---|---|---|---|
| 2 | 1.2100 | 0.8264 | 2.1000 | 0.4762 | 1.7355 | 0.5762 | 0.8264 | 0.4762 |
| 5 | 1.6105 | 0.6209 | 6.1051 | 0.1638 | 3.7908 | 0.2638 | 6.8618 | 1.8101 |
| 10 | 2.5937 | 0.3855 | 15.9374 | 0.0627 | 6.1446 | 0.1627 | 22.8913 | 3.7255 |
| 20 | 6.7275 | 0.1486 | 57.2750 | 0.0175 | 8.5136 | 0.1175 | 55.4069 | 6.5081 |

*Table 3. Interest factors at $i=10\%$, computed from the formulas above.*

---

## 3. Simple interest

**Interest** is the rent paid for the use of money. **Simple interest** is interest computed on the original principal only: the interest earned in each period is not added to the principal, so it earns nothing further *(Capote & Mandawe p. 317)*.

> [!info] Simple interest
> $$I=Pin \qquad F=P+I=P(1+in)$$
>
> $P$ is the principal (present worth), $i$ the rate **per year**, $n$ the time **in years**, $I$ the interest and $F$ the amount (future worth). Units: pesos; $in$ is dimensionless.
>
> Example: P10,000 at 12 % for 0.5 year: $I=10\,000(0.12)(0.5)=600$, $F=10\,600$.
>
> *(Capote & Mandawe p. 317)*

The only subtlety is $n$. When the time is stated in years or whole months, $n$ is the number of years ($n=\text{months}/12$). When it is stated by **dates**, $n$ is a number of days divided by a year length, and the year length is where the two names come from.

### 3.1 Ordinary and exact simple interest

> [!info] Ordinary and exact simple interest
> **Ordinary simple interest** takes the year as **360 days** (twelve months of 30 days): $n=d/360$.
>
> **Exact simple interest** takes the year as it is on the calendar: $n=d/365$ in an ordinary year and $n=d/366$ in a leap year.
>
> $d$ is the number of days of the loan. Units: days.
>
> *(Capote & Mandawe pp. 317-318)*

The 360-day year makes every month 30 days, so interest by months needs no calendar. For the same days, the ordinary method gives the **larger** interest, because it divides by 360 instead of 365 or 366.

**Counting the days.** Count from the date of borrowing to the date of payment, leaving out the first day and counting the last; $d$ is the difference of the two dates. Ordinary interest has two counts:

- **Actual days:** the true calendar count between the dates.
- **Approximate days:** each month counted as 30 days, so $d=360(y_2-y_1)+30(m_2-m_1)+(\text{day}_2-\text{day}_1)$.

> [!tip] Quick fact
> - **Exact interest** always uses the **actual days**, with 365 or 366 in the denominator.
> - **Ordinary interest** uses a 360-day year. When the problem **gives the number of days** ("130 days"), use that number over 360. When the problem gives dates and asks for "ordinary" interest, the board convention is not fixed (see the footnote[^ordinary-days] and Appendix B); compute the actual-day version and the approximate-day version and take the one that matches an option.
> - The **banker's rule** is a third combination: **actual days over 360**. It is the largest of the three bases, because it counts the true days against the shorter year.

> [!info] The leap-year rule
> A year is a **leap year** if it is divisible by 4, except that a century year is a leap year only if it is divisible by 400. A number is divisible by 4 when its last two digits are. Thus 1996 and 2000 are leap years; 1700, 1800, 1900 and 2100 are not.
>
> *(Capote & Mandawe p. 318)*

For exact interest the denominator is set by the year in which the interest is **earned** (the year of the loan period). A loan taken in January and repaid in November of a leap year is divided by 366.

![[15.1-07-day-count-bases.png|480]]
*Fig. 5. The same loan under four day-count conventions (Example 3).*

> [!example] Worked Example 3. Ordinary, exact and banker's interest (Sample Problem 1)
> Find the simple interest on P5,500 from January 10, 1996 to October 28, 1996 at 11 % per year, by (a) the exact method, (b) the banker's rule, (c) ordinary interest with approximate days, (d) ordinary interest with actual days.
>
> **Basis.** Own board-style example built on *(Capote & Mandawe pp. 317-318)*; 1996 is a leap year.
>
> **Days**
>
> Actual: in a leap year October 28 is day $274+28=302$ of the year and January 10 is day $10$, so $d=302-10=292$ days.
>
> Approximate: $d=30(10-1)+(28-10)=270+18=288$ days.
>
> **(a) Exact**
>
> $I=Pin=5500(0.11)(292/366)=482.68$
>
> **(b) Banker's rule (actual days over 360)**
>
> $I=5500(0.11)(292/360)=490.72$
>
> **(c) Ordinary, approximate days**
>
> $I=5500(0.11)(288/360)=484.00$
>
> **(d) Ordinary, actual days**
>
> The ordinary-actual combination is the same arithmetic as (b), $I=490.72$; the banker's rule is simply a name for it.
>
> > [!success] Answer
> > (a) Exact: **P482.68.** (b) Banker's rule: **P490.72.** (c) Ordinary with approximate days: **P484.00.** (d) Ordinary with actual days: **P490.72** (the banker's rule).

> [!example] Worked Example 4. Exact interest across a short period, and the principal from a maturity value (Sample Problem 2)
> (a) Find the exact simple interest on P2,000 at 15 % from January 23, 1995 to March 12, 1995. (b) A loan for 15 months at 16.8 % per year is repaid by P12,100. Find the principal.
>
> **Basis.** Own board-style example built on *(Capote & Mandawe pp. 317-318)*; 1995 is not a leap year; (b) uses time in years.
>
> **(a) Days and interest**
>
> January 23 to March 12: $(31-23)+28+12=48$ days
>
> $I=2000(0.15)(48/365)=39.45$
>
> **(b) Principal**
>
> $n=15/12=1.25$ years
>
> $F=P(1+in)\Rightarrow P=\dfrac{F}{1+in}=\dfrac{12\,100}{1+0.168(1.25)}=\dfrac{12\,100}{1.21}=10\,000$
>
> > [!success] Answer
> > (a) **P39.45** exact (P40.00 ordinary, using 48/360). (b) **P10,000.**

> [!warning] Two-year spans
> A loan that crosses a year end spans two year lengths; Mandawe does not say which applies. Use the year in which most of the period falls and state the assumption. Interest for **months or years** (not dates) needs no day count: $n=\text{months}/12$.

---

## 4. Discount and the rate of discount

Interest is paid at the **end** of a loan, on top of the amount borrowed. **Discount** is interest taken at the **start**: the lender deducts it from the face amount and hands over the rest.

> [!info] Discount and rate of discount
> **Discount** is the difference between the future worth and the present worth, $D=F-P$.
>
> The **rate of discount** is the discount per unit of the **future amount** (the face value) per period:
>
> $$d=\frac{D}{F}$$
>
> The relations to the interest rate $i$ for one period are
>
> $$d=1-(1+i)^{-1}=\frac{i}{1+i}\qquad i=\frac{d}{1-d}$$
>
> Units: $d$ and $i$ are decimals per period; $D$ is in pesos.
>
> *(Capote & Mandawe p. 320)*

The two rates differ in the base. Interest is a percentage of the amount **received** ($P$); discount is a percentage of the amount **repaid** ($F$). Because $P<F$, the same peso charge is a smaller rate of discount than of interest, $d<i$, and the borrower who "pays 10 % discount" is really paying more than 10 % interest.

![[15.1-08-discount-diagram.png|480]]
*Fig. 6. Discounted loan of Example 5(a). Capote & Mandawe p. 320.*

> [!example] Worked Example 5. Rate of discount and rate of interest (Sample Problem 3)
> (a) A bank discounts a P2,000 one-year loan and pays P1,950 in cash. Find the rate of discount and the equivalent rate of interest. (b) A one-year promissory note for P25,000 is discounted so that the borrower receives P21,915 after the bank also keeps a P85 inspection fee. Find the rate of discount and the rate of interest the bank collects in advance. (c) A 10 % rate of discount is applied for one year: what simple interest rate does it equal?
>
> **Basis.** Own board-style example built on *(Capote & Mandawe p. 320)*. In (b) the inspection fee is a separate charge, not part of the interest.
>
> **(a)**
>
> $D=F-P=2000-1950=50$
>
> $d=D/F=50/2000=0.025=2.5\%$
>
> $i=D/P=50/1950=0.02564=2.564\%$
>
> **(b)**
>
> Total deduction $=25\,000-21\,915=3\,085$; the interest is the deduction less the fee, $3085-85=3000$.
>
> $d=3000/25\,000=0.12=12\%$
>
> Cash actually available for use after the interest: $25\,000-3000=22\,000$.
>
> $i=3000/22\,000=0.1364=13.64\%$
>
> **(c)**
>
> $i=\dfrac{d}{1-d}=\dfrac{0.10}{0.90}=0.1111=11.11\%$
>
> > [!success] Answer
> > (a) **$d=2.5\%$; $i=2.564\%$.** (b) **$d=12\%$; $i=13.64\%$.** (c) **11.11 %.**

> [!tip] Quick fact
> - "Discount rate" in a loan problem usually means the rate $d$ on the **face amount**. In an investment analysis ("discount the cash flows at 12 %") it means the **interest rate** used to move money in time; the two meanings are unrelated. Read the stem.

---

## 5. Compound interest

**Compound interest** adds the interest of each period to the principal, so the next period's interest is computed on the larger amount: interest earns interest.

> [!info] Compound interest
> $$F=P(1+i)^n\qquad P=F(1+i)^{-n}$$
>
> $(1+i)^n$ is the **single-payment compound amount factor** $(F/P,i,n)$ and $(1+i)^{-n}$ the **single-payment present worth factor** $(P/F,i,n)$. $i$ is the rate per interest period and $n$ the number of interest periods. Units: pesos.
>
> Example: P25,000 at 9 % compounded annually for 12 years: $F=25\,000(1.09)^{12}=70\,316.62$.
>
> *(Capote & Mandawe p. 318)*

**Derivation.** After one period the amount is $P(1+i)$; the second period's interest is computed on that amount, giving $P(1+i)^2$, and after $n$ periods $P(1+i)^n$. Simple interest adds the same $Pi$ each period and reaches only $P(1+in)$; the two are equal at $n=1$ and compound interest is larger afterwards.

![[15.1-06-simple-vs-compound.png|480]]
*Fig. 7. One peso at 10 % per year, simple and compound. Capote & Mandawe pp. 317-318.*

![[15.1-09-single-payment-factors.png|520]]
*Fig. 8. The single-payment factors at i = 4, 8 and 12 per cent; they are reciprocals.*

### 5.1 Time to double or triple

Solving $F=P(1+i)^n$ for the time (doubling: $F/P=2$; tripling: $F/P=3$):

$$n=\frac{\ln(F/P)}{\ln(1+i)}$$

> [!tip] Quick fact
> - **Rule of 72:** the doubling time at $i\%$ per period is about $72/i$ periods. At 12 %: 6.0 periods against the exact 6.12; at 8 %: 9.0 against 9.01; at 6 %: 12.0 against 11.90; at 18 %: 4.0 against 4.19. The rule is accurate to about a tenth of a period between 6 and 12 % and serves as a check only.
> - Doubling time is for the rate **per period**: at 12 % compounded monthly it is $\ln 2/\ln 1.01=69.7$ months, not 72/12.

### 5.2 Worked examples

> [!example] Worked Example 6. Compound amount and tripling time (Sample Problem 4)
> (a) How much will P25,000 be after 12 years at 9 % compounded annually? (b) In how many years does money triple at 10 % compounded quarterly?
>
> **Basis.** Own board-style example built on *(Capote & Mandawe p. 318)*.
>
> **(a)**
>
> $F=P(1+i)^n=25\,000(1.09)^{12}$
>
> $(1.09)^{12}=2.81266$
>
> $F=25\,000(2.81266)=70\,316.62$
>
> **(b)**
>
> $i=0.10/4=0.025$ per quarter; $3=(1.025)^N$
>
> $N=\dfrac{\ln 3}{\ln 1.025}=\dfrac{1.098612}{0.024693}=44.49$ quarters
>
> $t=44.49/4=11.12$ years
>
> > [!success] Answer
> > (a) **P70,316.62.** (b) **44.5 quarters = 11.12 years.**

---

## 6. Nominal, effective and continuous rates

An interest rate is quoted with a **compounding period**. "12 % compounded monthly" means 1 % is added each month; the stated 12 % is the **nominal rate**, and the rate that actually results over a year is larger.

> [!info] Nominal rate and effective rate
> The **nominal rate** $r$ is the annual rate quoted without regard to compounding. With $m$ compounding periods per year the rate per period is
>
> $$i=\frac{r}{m}$$
>
> The **effective rate** $i_{\text{eff}}$ (Mandawe's ERI) is the actual annual rate that gives the same final amount as the nominal rate compounded $m$ times a year:
>
> $$i_{\text{eff}}=\left(1+\frac{r}{m}\right)^m-1$$
>
> Units: decimals per year. For two or more nominal rates to be equal, their effective rates must be equal.
>
> *(Capote & Mandawe pp. 318-319)*

Compounding more often raises the effective rate, with diminishing effect (Fig. 9).

![[15.1-10-effective-rate-vs-m.png|480]]
*Fig. 9. Effective rate of a nominal 18 % compounded m times a year, approaching $e^{0.18}-1=19.722\%$.*

### 6.1 Continuous compounding

Let $m\to\infty$. Since $(1+r/m)^m\to e^r$,

> [!info] Continuous compounding
> $$F=Pe^{rn}\qquad P=Fe^{-rn}\qquad i_{\text{eff}}=e^r-1$$
>
> $r$ is the nominal annual rate, $n$ the time in years, $e=2.71828$. Units: pesos, and $r n$ is dimensionless.
>
> *(Capote & Mandawe p. 320)*

For a payment period shorter or longer than a year, the effective rate **per payment period** is $e^{r/k}-1$ where $k$ is the number of payment periods per year (Example 9).

### 6.2 Equivalent rates and the rate per payment period

Two rates are **equivalent** when they give the same $i_{\text{eff}}$. To convert a nominal rate with compounding frequency $m_1$ into one with $m_2$:

$$\left(1+\frac{r_2}{m_2}\right)^{m_2}=\left(1+\frac{r_1}{m_1}\right)^{m_1}\;\Rightarrow\; r_2=m_2\left[\left(1+\frac{r_1}{m_1}\right)^{m_1/m_2}-1\right]$$

The rate **per payment period** $i_k$ when payments are made $k$ times a year and the effective annual rate is $i_{\text{eff}}$ is $i_k=(1+i_{\text{eff}})^{1/k}-1$.

> [!example] Worked Example 7. Effective rates for 18 % at several compounding frequencies (Sample Problem 5)
> Find the effective annual rate of a nominal 18 % compounded (a) semiannually, (b) quarterly, (c) monthly, (d) daily with 365 days, (e) continuously.
>
> **Basis.** Own board-style example built on *(Capote & Mandawe pp. 318-320)*.
>
> **Formula:** $i_{\text{eff}}=(1+r/m)^m-1$
>
> | $m$ | $i=r/m$ | $(1+i)^m$ | $i_{\text{eff}}$ |
> |---|---|---|---|
> | 2 | 0.09 | 1.18810 | **18.81 %** |
> | 4 | 0.045 | 1.19252 | **19.25 %** |
> | 12 | 0.015 | 1.19562 | **19.56 %** |
> | 365 | 0.00049315 | 1.19716 | **19.72 %** |
> | $\infty$ | | $e^{0.18}=1.19722$ | **19.72 %** |
>
> > [!success] Answer
> > Semiannual **18.81 %**, quarterly **19.25 %**, monthly **19.56 %**, daily **19.716 %**, continuous **19.722 %**. Daily compounding is already within 0.01 percentage point of continuous.

> [!example] Worked Example 8. Mandawe's equivalent-rate problem (Sample Problem 6)
> Find the nominal rate which, if converted quarterly, could be used instead of 15 % compounded monthly. *(EE Board, Capote & Mandawe p. 319, as printed.)*
>
> **Basis.** The effective rates must be equal, $i_{\text{eff,quarterly}}=i_{\text{eff,monthly}}$.
>
> **Effective rate of 15 % compounded monthly**
>
> $i_{\text{eff}}=\left(1+\dfrac{0.15}{12}\right)^{12}-1=(1.0125)^{12}-1=0.160755$
>
> **Quarterly rate with the same effective rate**
>
> $\left(1+\dfrac{r}{4}\right)^4=1.160755\Rightarrow 1+\dfrac r4=(1.160755)^{1/4}=1.037970$
>
> $\dfrac r4=0.037970$
>
> $r=4(0.037970)=0.151883$
>
> > [!success] Answer
> > **$r=15.19\%$** compounded quarterly (matches the printed result).[^eri-round]

> [!example] Worked Example 9. Nominal rate from growth; continuous compounding with semiannual payments (Sample Problem 7)
> (a) Money triples in 8 years when compounded monthly. Find the nominal and the effective rate. (b) P20,000 is borrowed at 8 % compounded continuously and repaid in equal semiannual payments for 5 years. Find each payment.
>
> **Basis.** Own board-style example built on *(Capote & Mandawe pp. 318-320)*; payments at the end of each half-year.
>
> **(a)**
>
> $3=(1+i)^{96}\Rightarrow 1+i=3^{1/96}=1.011510$, so $i=1.151\%$ per month
>
> $r=12(0.011510)=0.13812=13.81\%$
>
> $i_{\text{eff}}=(1.011510)^{12}-1=0.14720=14.72\%$
>
> **(b)**
>
> Rate per half-year: $i=e^{0.08/2}-1=e^{0.04}-1=0.040811$
>
> $A=P(A/P,i,n)=20\,000\,\dfrac{0.040811}{1-(1.040811)^{-10}}=20\,000(0.123789)=2\,475.78$
>
> > [!success] Answer
> > (a) **$r=13.81\%$ compounded monthly; $i_{\text{eff}}=14.72\%$.** (b) **P2,475.78 every six months.**

> [!warning] Compounding and the year length
> A problem that says "16 % compounded daily, 1 year = 360 days" uses $m=360$: $i_{\text{eff}}=(1+0.16/360)^{360}-1=17.35\%$. With $m=365$ the value is 17.3470 % against 17.3469 %, the same to two decimals, so the choice rarely matters; with a **leap-year** or 365-day stem, follow the stem.

---

## 7. Cash-flow diagrams

A **cash-flow diagram** is a picture of a problem on a time axis. Drawing it first catches most errors, because every later step (which factor, which $n$, which date) is read from it.

> [!info] Cash-flow diagram conventions
> - A **horizontal line** is the time axis, divided into **interest periods**. Time $0$ is the present; the mark labelled $t$ is the **end** of period $t$ (and the start of period $t+1$).
> - An **upward arrow** is a cash **receipt** (inflow); a **downward arrow** is a cash **disbursement** (outflow). Which is which depends on **whose** diagram it is: the lender's receipt is the borrower's disbursement.
> - Arrow length is roughly proportional to the amount; each arrow is labelled with its amount or symbol.
> - Cash flows at the same date are combined into a **net** flow for that date.
> - The unknown quantity is drawn with a label such as $F=?$ or $A=?$.
>
> *(Capote & Mandawe pp. 321-324 for the annuity and gradient diagrams; Blank & Tarquin Ch. 1 and 2)*

![[15.1-05-cash-flow-convention.png|520]]
*Fig. 10. A P100,000 loan repaid as P148,000 at year 5: lender (left) and borrower (right).*

**Reading the diagram.** An ordinary annuity has an arrow at each of the marks $1,\dots,n$ and none at $0$; a mistake in the number of arrows is a mistake in $n$. The **start** of period $t$ and the **end** of period $t-1$ are the same instant: "at the beginning of year 3" is the mark $2$.

---

## 8. Equivalence and the focal date

> [!info] Equivalence
> Two cash flows are **equivalent** at a given interest rate if they have the same value at one chosen date. Equivalence depends on the rate: P100 today and P112 a year from now are equivalent at 12 %, not at 10 %. Amounts at different dates are never added or compared directly; they are moved to the same date first.
>
> *(Capote & Mandawe pp. 318, 321; Blank & Tarquin Ch. 2)*

The moves are the two single-payment factors:

- **Forward in time** by $n$ periods: multiply by $(F/P,i,n)=(1+i)^n$.
- **Backward in time** by $n$ periods: multiply by $(P/F,i,n)=(1+i)^{-n}$.

The **focal date** is the date chosen for the comparison, and the **equation of value** states that the value of inflows equals the value of outflows at that date. **Any focal date gives the same answer** if the rate is the same, so choose the date that removes the unknown from the discounting: put the focal date **on the unknown payment**.

> [!example] Worked Example 10. A loan repaid in two payments (Sample Problem 8)
> A man borrows P100,000 at 12 % compounded annually. He pays P30,000 at the end of year 2 and clears the balance with one payment at the end of year 5. Find the final payment.
>
> **Basis.** Own board-style example built on *(Capote & Mandawe p. 318)*. Focal date at $t=5$, the date of the unknown.
>
> **Equation of value at $t=5$** (loan carried forward = payments carried forward)
>
> $100\,000(F/P,12\%,5)=30\,000(F/P,12\%,3)+x$
>
> $(1.12)^5=1.762342\qquad(1.12)^3=1.404928$
>
> $x=100\,000(1.762342)-30\,000(1.404928)$
>
> $x=176\,234.17-42\,147.84=134\,086.33$
>
> **Check at $t=0$**
>
> $PW=\dfrac{30\,000}{(1.12)^2}+\dfrac{134\,086.33}{(1.12)^5}=23\,915.82+76\,084.18=100\,000.00$
>
> > [!success] Answer
> > **Final payment P134,086.33** at the end of year 5.

![[15.1-11-equivalence-loan.png|520]]
*Fig. 11. Cash-flow diagram of Example 10, borrower's view.*

> [!warning] Equivalence traps
> Amounts at different dates are never added directly. Use the rate **per period** of the dates in the equation (monthly rate for monthly installments). A rate "per annum" with no compounding named is read as an annual effective rate (standard textbook practice); say so.

---

## 9. Uniform series

A **uniform series** (annuity) is a sequence of equal payments $A$ at equal intervals. Sections 5 to 8 handle single amounts; the series factors compress many single-payment calculations into one.

### 9.1 Ordinary annuity

An **ordinary annuity** is one whose payments are made at the **end** of each period *(Capote & Mandawe p. 321)*.

> [!info] Ordinary annuity
> $$P=A\,\frac{1-(1+i)^{-n}}{i}\qquad F=A\,\frac{(1+i)^n-1}{i}$$
>
> $A$ is the end-of-period payment, $i$ the rate per payment period, $n$ the number of payments. $P$ is the value **one period before the first payment** (at $t=0$) and $F$ the value **at the time of the last payment** ($t=n$). Units: pesos.
>
> $(P/A,i,n)=\dfrac{1-(1+i)^{-n}}{i}$ and $(F/A,i,n)=\dfrac{(1+i)^n-1}{i}$; the inverses are the capital recovery and sinking fund factors.
>
> *(Capote & Mandawe p. 321)*

**Derivation.** Bring each payment to $t=0$ and add: $P=A(1+i)^{-1}+\dots+A(1+i)^{-n}$, a geometric series of first term $A(1+i)^{-1}$ and ratio $(1+i)^{-1}$, with sum $A\,\dfrac{1-(1+i)^{-n}}{i}$. Carrying it forward to $t=n$ gives $F=P(1+i)^n=A\,\dfrac{(1+i)^n-1}{i}$.

![[15.1-12-ordinary-annuity.png|520]]
*Fig. 12. Ordinary annuity: P at t = 0, F at t = n. Capote & Mandawe p. 321.*

> [!tip] Quick fact
> - **$P$ sits one period before the first payment; $F$ sits on the last payment.** This one fact fixes every misplaced-date error.
> - **Sinking fund:** the equal end-of-period deposit $A$ that accumulates to a target $F$: $A=F\,(A/F,i,n)$.
> - **Capital recovery (loan amortization):** the equal end-of-period payment that repays a loan $P$: $A=P\,(A/P,i,n)$.
> - **Payment period and interest period must agree.** If they do not, convert the rate to one per payment period (Section 6.2).

> [!example] Worked Example 11. Present worth of an annuity and a sinking fund (Sample Problem 9)
> (a) What is the present worth of P15,000 paid at the end of each year for 12 years at 7 % per year? (b) What annual deposit at 8 % accumulates to P500,000 in 10 years?
>
> **Basis.** Own board-style example built on *(Capote & Mandawe p. 321)*.
>
> **(a)**
>
> $(P/A,7\%,12)=\dfrac{1-(1.07)^{-12}}{0.07}=7.94269$
>
> $P=15\,000(7.94269)=119\,140.29$
>
> **(b)**
>
> $(A/F,8\%,10)=\dfrac{0.08}{(1.08)^{10}-1}=0.0690295$
>
> $A=500\,000(0.0690295)=34\,514.74$
>
> > [!success] Answer
> > (a) **P119,140.29.** (b) **P34,514.74 per year.**

### 9.2 Loan amortization, and payment period against interest period

A loan repaid by equal payments $A$ at the end of each period is an annuity whose present worth is the loan, so $A=P(A/P,i,n)$. Each payment pays that period's interest on the **outstanding balance** and the rest reduces the principal. The balance after $k$ payments is the present worth of the remaining $n-k$ payments, $B_k=A\,(P/A,i,n-k)$.

![[15.1-15-amortization-split.png|480]]
*Fig. 13. Interest and principal in the 60 payments of Example 12.*

> [!example] Worked Example 12. Monthly amortization and quarterly payments on an effective rate (Sample Problem 10)
> (a) A P250,000 loan at 12 % compounded monthly is repaid by equal end-of-month payments over 5 years. Find the payment, the first three interest charges, the total interest and the balance after the 24th payment. (b) A P100,000 loan at 16 % **effective** annual rate is repaid by 20 equal end-of-quarter payments. Find the payment.
>
> **Basis.** Own board-style example built on *(Capote & Mandawe p. 321)*. In (a), $i=1\%$ per month, $n=60$. In (b), the payment period (quarter) differs from the interest period (year), so the rate is converted to a quarterly rate first.
>
> **(a) Payment**
>
> $(A/P,1\%,60)=\dfrac{0.01}{1-(1.01)^{-60}}=0.0222444$
>
> $A=250\,000(0.0222444)=5\,561.11$
>
> **First three payments**
>
> | Payment | Opening balance | Interest at 1 % | Principal repaid | Closing balance |
> |---|---|---|---|---|
> | 1 | 250,000.00 | 2,500.00 | 3,061.11 | 246,938.89 |
> | 2 | 246,938.89 | 2,469.39 | 3,091.72 | 243,847.17 |
> | 3 | 243,847.17 | 2,438.47 | 3,122.64 | 240,724.52 |
>
> **Total interest**
>
> $60(5\,561.11)-250\,000=333\,666.72-250\,000=83\,666.72$
>
> **Balance after the 24th payment** (36 payments remain)
>
> $B_{24}=A(P/A,1\%,36)=5\,561.11(30.10751)=167\,431.21$
>
> **(b) Quarterly rate from the effective annual rate**
>
> $i_q=(1.16)^{1/4}-1=0.037802$
>
> $A=100\,000\,\dfrac{0.037802}{1-(1.037802)^{-20}}=100\,000(0.0721568)=7\,215.68$
>
> > [!success] Answer
> > (a) **Payment P5,561.11 per month; first three interest charges P2,500.00, P2,469.39, P2,438.47; total interest P83,666.72; balance after payment 24 P167,431.21.** (b) **P7,215.68 per quarter.** (If 16 % were instead a nominal rate compounded quarterly, $i=4\%$ and the payment would be P7,358.18.)

### 9.3 Annuity due

An **annuity due** has its payments at the **beginning** of each period: the first payment is at $t=0$ and the last at $t=n-1$. Each payment is one period earlier than in the ordinary annuity, so each value is the ordinary-annuity value times $(1+i)$.

> [!info] Annuity due
> $$P_{\text{due}}=A\,(P/A,i,n)(1+i)=A\left[1+(P/A,i,n-1)\right]$$
>
> $$F_{\text{due}}=A\,(F/A,i,n)(1+i)=A\left[(F/A,i,n+1)-1\right]$$
>
> $P_{\text{due}}$ is at $t=0$, the date of the first payment. $F_{\text{due}}$ is at $t=n$, **one period after the last payment**. Units: pesos.
>
> *(Capote & Mandawe p. 321, ordinary annuity; due form by shifting the payments one period)*

![[15.1-13-annuity-due.png|480]]
*Fig. 14. Ordinary annuity (top) and annuity due (bottom): the series shifts one period earlier.*

> [!example] Worked Example 13. Annuity due (Sample Problem 11)
> (a) P50,000 is paid at the **beginning** of each year for 8 years, money worth 10 %. Find its present worth and its future worth at the end of year 8. (b) A P250,000 tractor is bought by 10 equal semiannual payments, the first due at once, at 12 % compounded semiannually. Find each payment.
>
> **Basis.** Own board-style example. $i=10\%$, $n=8$ in (a); $i=6\%$, $n=10$ in (b).
>
> **(a)**
>
> $(P/A,10\%,8)=5.33493$, $(F/A,10\%,8)=11.43589$
>
> $P_{\text{due}}=50\,000(5.33493)(1.10)=293\,420.94$
>
> Check: $50\,000\left[1+(P/A,10\%,7)\right]=50\,000(1+4.86842)=293\,420.94$
>
> $F_{\text{due}}=50\,000(11.43589)(1.10)=628\,973.85$
>
> **(b)**
>
> $P=A\left[1+(P/A,6\%,9)\right]\Rightarrow 250\,000=A(1+6.80169)$
>
> $A=250\,000/7.80169=32\,044.33$
>
> For comparison, ordinary payments would be $250\,000(A/P,6\%,10)=33\,966.99$.
>
> > [!success] Answer
> > (a) **PW P293,420.94; FW P628,973.85.** (b) **P32,044.33 per half-year** (P33,966.99 if payments were at the end of each half-year).

### 9.4 Deferred annuity

A **deferred annuity** is one whose first payment is made several periods after the start; the payments themselves are ordinary. If the first payment is at the end of period $m+1$, the annuity is **deferred $m$ periods**: its present worth is found one period before the first payment, at $t=m$, and then moved back $m$ periods *(Capote & Mandawe p. 321)*.

> [!info] Deferred annuity
> $$P=A\,\frac{1-(1+i)^{-n}}{i}\,(1+i)^{-m}=A\,(P/A,i,n)(P/F,i,m)$$
>
> $m$ is the number of periods of deferral (periods **before** the first payment's period), $n$ the number of payments. The first payment falls at $t=m+1$. Units: pesos.
>
> Equivalent form: $P=A\left[(P/A,i,m+n)-(P/A,i,m)\right]$.
>
> *(Capote & Mandawe p. 321)*

![[15.1-14-deferred-annuity.png|520]]
*Fig. 15. Deferred annuity of Example 14, first payment at t = 8. Capote & Mandawe p. 321.*

> [!tip] Quick fact
> - **Count $m$ from the first payment:** first payment at $t=8$ means $m=7$. "Payments start three years from now, semiannual" means first payment at period 6, so $m=5$.

> [!example] Worked Example 14. Deferred annuity with a down payment (Sample Problem 12)
> A lot is bought for P30,000 down and eight quarterly payments of P5,000, the first due 2 years from now (end of quarter 8). Interest is 12 % compounded quarterly. Find the cash-equivalent price.
>
> **Basis.** Own board-style example built on *(Capote & Mandawe p. 321)*. $i=3\%$ per quarter; first payment at $t=8$, so $m=7$, $n=8$.
>
> **Value at $t=7$**
>
> $(P/A,3\%,8)=\dfrac{1-(1.03)^{-8}}{0.03}=7.01969$
>
> $5000(7.01969)=35\,098.46$
>
> **Move back 7 periods**
>
> $(P/F,3\%,7)=(1.03)^{-7}=0.813092$
>
> $35\,098.46(0.813092)=28\,538.26$
>
> **Price**
>
> $PW=30\,000+28\,538.26=58\,538.26$
>
> **Check by the difference form**
>
> $5000\left[(P/A,3\%,15)-(P/A,3\%,7)\right]=5000(11.93794-6.23028)=28\,538.26$
>
> > [!success] Answer
> > **Cash-equivalent price P58,538.26.**

---

## 10. Perpetuity and capitalized cost

A **perpetuity** is an annuity whose payments continue indefinitely *(Capote & Mandawe p. 322)*. As $n\to\infty$, $(1+i)^{-n}\to 0$ in the annuity formula.

> [!info] Perpetuity
> $$P=\frac{A}{i}$$
>
> $A$ is the end-of-period payment, $i$ the rate per period. $P$ is the value one period before the first payment. A perpetuity has no future worth. Units: pesos.
>
> *(Capote & Mandawe p. 322)*

> [!tip] Quick fact
> - A perpetuity whose first payment is **now** (a perpetuity due) is worth $A/i+A$.
> - A perpetuity whose first payment is at the end of period $m+1$ is worth $\dfrac{A}{i}(1+i)^{-m}$.

> [!example] Worked Example 15. Perpetuities (Sample Problem 13)
> (a) A scholarship pays P30,000 at the end of each year indefinitely; money is worth 8 %. Find the amount to endow. (b) A gift of P12,000 per year starting **today** is to continue indefinitely at 6 %. Find its present worth. (c) A P20,000 yearly payment begins at the end of year 6 and continues forever at 8 %. Find its present worth.
>
> **Basis.** Own board-style example built on *(Capote & Mandawe p. 322)*.
>
> **(a)** $P=\dfrac{A}{i}=\dfrac{30\,000}{0.08}=375\,000$
>
> **(b)** $P=\dfrac{12\,000}{0.06}+12\,000=200\,000+12\,000=212\,000$
>
> **(c)** The first payment is at $t=6$, so the perpetuity formula gives the value at $t=5$:
>
> $P_5=\dfrac{20\,000}{0.08}=250\,000$
>
> $P_0=250\,000(P/F,8\%,5)=250\,000(0.6805832)=170\,145.80$
>
> > [!success] Answer
> > (a) **P375,000.** (b) **P212,000.** (c) **P170,145.80.**

### 10.1 Capitalized cost

> [!info] Capitalized cost
> **Capitalized cost** is the present worth of a project that is assumed to last forever: the first cost plus the present worth of all perpetual costs. For a first cost $FC$ renewed every $k$ years at replacement cost $RC$ with salvage $SV$ and an annual cost $OM$:
>
> $$CC=FC+\frac{OM}{i}+\frac{RC-SV}{(1+i)^k-1}$$
>
> $k$ is the life in years, $i$ the effective annual rate. The last term is the present worth of the perpetual series of net renewal costs $(RC-SV)$ at years $k,2k,3k,\dots$ and equals $(RC-SV)(A/F,i,k)/i$. Units: pesos. When the renewal cost equals the first cost, $RC=FC$.
>
> *(perpetuity term: Capote & Mandawe p. 322; capitalized-cost form: Blank & Tarquin Ch. 5)*

**Derivation of the renewal term.** The net renewal cost $(RC-SV)$ repeats at years $k,2k,\dots$. The sinking-fund payment that would accumulate to $(RC-SV)$ in $k$ years is $(RC-SV)(A/F,i,k)$, paid every year; as a perpetuity this is worth $(RC-SV)(A/F,i,k)/i$, and $(A/F,i,k)/i=1/[(1+i)^k-1]$.

![[15.1-16-capitalized-cost.png|520]]
*Fig. 16. Capitalized cost of Example 16.*

> [!example] Worked Example 16. Capitalized cost with renewals (Sample Problem 14)
> A pumping station costs P400,000, has a life of 12 years with a salvage value of P40,000, and costs P15,000 per year to maintain. The replacement costs the same as the first unit. Find the capitalized cost at 10 % per year.
>
> **Basis.** Own board-style example built on the perpetuity relation *(Capote & Mandawe p. 322)* and the capitalized-cost form of Section 10.1. $FC=RC=400\,000$.
>
> **Perpetual maintenance**
>
> $\dfrac{OM}{i}=\dfrac{15\,000}{0.10}=150\,000$
>
> **Renewals**
>
> $(1.10)^{12}=3.138428$
>
> $\dfrac{RC-SV}{(1+i)^k-1}=\dfrac{400\,000-40\,000}{3.138428-1}=\dfrac{360\,000}{2.138428}=168\,347.93$
>
> **Capitalized cost**
>
> $CC=400\,000+150\,000+168\,347.93=718\,347.93$
>
> **Check** by summing the renewals as single payments at years $12,24,36,\dots$: $360\,000\sum_{j\ge1}(1.10)^{-12j}=168\,347.93$.
>
> > [!success] Answer
> > **Capitalized cost P718,347.93.** The equivalent annual cost is $CC\cdot i=$ P71,834.79.

To compare two perpetual projects, compute $CC$ for each and choose the smaller ([[Evaluating Engineering Alternatives]]; plant applications in [[Power Plant Economics]]).

---

## 11. Gradient series

When the payments change by a **constant amount** each period, the series is an arithmetic gradient; when they change by a **constant percentage**, it is geometric.

### 11.1 Arithmetic gradient

> [!info] Uniform arithmetic gradient
> The payments are $A_1,\,A_1+G,\,A_1+2G,\dots,\,A_1+(n-1)G$ at the ends of periods $1$ to $n$. The series is the sum of a uniform series $A_1$ and a gradient series $0,G,2G,\dots,(n-1)G$ that starts at **zero in period 1**.
>
> $$P=A_1(P/A,i,n)+G(P/G,i,n)\qquad F=A_1(F/A,i,n)+G(F/G,i,n)$$
>
> $$(P/G,i,n)=\frac1i\left[\frac{1-(1+i)^{-n}}{i}-\frac{n}{(1+i)^n}\right]\qquad(F/G,i,n)=\frac1i\left[\frac{(1+i)^n-1}{i}-n\right]$$
>
> The equivalent **uniform** value of the gradient part is $A_G=G\,(A/G,i,n)$ with $(A/G,i,n)=\dfrac1i-\dfrac{n}{(1+i)^n-1}$. Total equivalent uniform payment: $A=A_1+G(A/G,i,n)$. $G$ is negative for a decreasing series. Units: pesos.
>
> *(Capote & Mandawe pp. 322-323)*

![[15.1-17-arithmetic-gradient.png|520]]
*Fig. 17. Arithmetic gradient split into base A1 = 8 and gradient G = 1.5 (thousand PHP). Capote & Mandawe pp. 322-323.*

**The gradient factor applies to the increments only.** The first payment $A_1$ is **not** part of the gradient; the gradient starts at zero in period 1, so the first increment appears in period 2 and the gradient present worth is located at $t=0$, **one period before the first (zero) gradient payment**. Every gradient factor $(P/G)$ and $(A/G)$ is a **conversion of the increments alone**.

**Derivation of $(P/G)$.** Each increment $G$ first appearing in period $k+1$ and continuing to period $n$ is a deferred annuity of $n-k$ payments of $G$; adding the $n-1$ such annuities gives the closed form above.

> [!example] Worked Example 17. Increasing and decreasing gradients (Sample Problem 15)
> (a) A machine costs P8,000 to maintain in year 1 and the cost rises by P1,500 each year for 10 years. At 12 % per year, find the present worth, the equivalent uniform annual cost and the future worth. (b) A revenue of P90,000 in year 1 falls by P8,000 each year for 8 years. Find its present worth and equivalent uniform annual value at 10 %.
>
> **Basis.** Own board-style example built on *(Capote & Mandawe pp. 322-323)*. Payments at the ends of the years; the cost in year 1 is $A_1$, and $G$ is the yearly increase.
>
> **(a) Factors at 12 %, $n=10$**
>
> $(P/A)=5.65022$, $(P/G)=20.25409$, $(A/G)=3.58465$, $(F/A)=17.54874$, $(F/G)=62.90613$
>
> **Present worth**
>
> $P=8000(5.650223)+1500(20.254089)=45\,201.784+30\,381.133=75\,582.917$
>
> **Equivalent uniform annual cost**
>
> $A=8000+1500(3.58465)=8000+5\,376.98=13\,376.98$
>
> **Future worth**
>
> $F=8000(17.548735)+1500(62.906126)=140\,389.88+94\,359.19=234\,749.07$
>
> Check by summing the ten payments individually at 12 %: $P=75\,582.92$.
>
> **(b) Factors at 10 %, $n=8$, $G=-8000$**
>
> $(P/A)=5.33493$, $(P/G)=16.02867$, $(A/G)=3.00448$
>
> $P=90\,000(5.334926)+(-8000)(16.028672)=480\,143.36-128\,229.37=351\,913.99$
>
> $A=90\,000-8000(3.00448)=90\,000-24\,035.83=65\,964.17$
>
> > [!success] Answer
> > (a) **P = P75,582.92; A = P13,376.98 per year; F = P234,749.07.** (b) **P = P351,913.99; A = P65,964.17 per year.**

### 11.2 Geometric gradient

A **geometric gradient** series starts at a first payment $A_1$ and each later payment is the previous one multiplied by $(1+g)$: $A_1,\,A_1(1+g),\,A_1(1+g)^2,\dots,\,A_1(1+g)^{n-1}$. It describes costs and revenues that follow a **rate** (energy prices, wages, a growing market) *(Capote & Mandawe pp. 323-324; the book writes the growth rate $r$ and the first payment $G$)*.

> [!info] Geometric gradient
> Let $w=\dfrac{1+g}{1+i}$. The present worth at $t=0$ is
>
> **Case I** ($g\ne i$, so $w\ne1$):
>
> $$P=\frac{A_1}{1+i}\cdot\frac{1-w^{\,n}}{1-w}=A_1\,\frac{1-\left(\dfrac{1+g}{1+i}\right)^{n}}{i-g}$$
>
> **Case II** ($g=i$, so $w=1$):
>
> $$P=\frac{nA_1}{1+i}$$
>
> $A_1$ is the first payment, at the end of period 1; $g$ the growth rate per period, $i$ the interest rate per period. The future worth is $F=P(1+i)^n$ and the equivalent uniform payment is $A=P\,(A/P,i,n)$. Units: pesos.
>
> *(Capote & Mandawe pp. 323-324)*

**Derivation.** The present worth of period $t$ is $A_1(1+g)^{t-1}(1+i)^{-t}=\dfrac{A_1}{1+i}\,w^{\,t-1}$, a geometric series of ratio $w$ with sum $\dfrac{A_1}{1+i}\dfrac{1-w^n}{1-w}$; $1-w=\dfrac{i-g}{1+i}$ gives the right-hand form. If $g=i$, $w=1$ and the $n$ terms are all $A_1/(1+i)$.

![[15.1-18-geometric-gradient.png|480]]
*Fig. 18. Geometric gradient of Example 18 and the present worth of each year's bill.*

> [!example] Worked Example 18. Geometric gradient (Sample Problem 16)
> A plant's electricity bill is P120,000 in year 1 and increases 6 % each year for 10 years. Money is worth 10 %. Find the present worth, the equivalent annual cost, the future worth and the year-10 bill; then find the present worth if the growth were also 10 %.
>
> **Basis.** Own board-style example built on *(Capote & Mandawe pp. 323-324)*. Payments at year ends.
>
> **Year-10 bill**
>
> $A_{10}=A_1(1+g)^{9}=120\,000(1.06)^9=202\,737.48$
>
> **Present worth ($g\ne i$)**
>
> $w=\dfrac{1.06}{1.10}=0.963636$, $w^{10}=0.690449$
>
> $P=120\,000\,\dfrac{1-0.690449}{0.10-0.06}=120\,000\,\dfrac{0.309551}{0.04}=928\,652.06$
>
> Check with the form $\dfrac{A_1}{1+i}\dfrac{1-w^n}{1-w}=\dfrac{120\,000}{1.10}\cdot\dfrac{0.309551}{0.036364}=928\,652.06$.
>
> **Equivalent annual cost and future worth**
>
> $A=928\,652.06(A/P,10\%,10)=928\,652.06(0.162745)=151\,133.85$
>
> $F=928\,652.06(1.10)^{10}=928\,652.06(2.593742)=2\,408\,684.29$
>
> **Case II, $g=i=10\%$**
>
> $P=\dfrac{nA_1}{1+i}=\dfrac{10(120\,000)}{1.10}=1\,090\,909.09$
>
> > [!success] Answer
> > **P = P928,652.06; A = P151,133.85 per year; F = P2,408,684.29; year-10 bill P202,737.48.** With $g=i=10\%$: **P1,090,909.09.**

> [!warning] Gradient date traps
> - $(P/G)$ places the present worth of the gradient **at $t=0$**, one period before the first (zero) gradient payment, and the gradient first shows in period 2. Using $(P/G)$ on a series whose first payment is already $G$ shifts the answer by one period; subtract the base first.
> - A series that begins **at the end of period 1 with the first increment** (for example P1,000, P2,000, P3,000, ...) is a gradient with $A_1=G$, not a pure gradient: use $P=G(P/A)+G(P/G)$, or note it equals $G\,(P/G,i,n+1)(1+i)$.
> - **Geometric gradient with $g=i$** is the case where the closed form divides by zero. Use $nA_1/(1+i)$.

---

## 12. Self-checks

> [!question]- 1. P8,000 is borrowed for 75 days at 12 % simple interest. One student gets P200.00 and another P197.26. Which convention did each use?
> > [!success]- Answer
> > $8000(0.12)(75/360)=200.00$ is ordinary interest (and, with 75 actual days, the banker's rule). $8000(0.12)(75/365)=197.26$ is exact interest in an ordinary year. The ordinary figure is larger because the divisor is smaller.

> [!question]- 2. A bank advertises "10 % discount" on a one-year note of P50,000. Is the borrower paying 10 % interest?
> > [!success]- Answer
> > No. The bank keeps P5,000 and releases P45,000, so $i=5000/45\,000=11.11\%=d/(1-d)$. Interest is charged on the amount **received**, discount on the amount **repaid**.

> [!question]- 3. Which is the better deposit: 12 % compounded monthly or 12.5 % compounded semiannually?
> > [!success]- Answer
> > Compare effective rates: $(1.01)^{12}-1=12.683\%$ and $(1.0625)^2-1=12.891\%$. The **12.5 % semiannual** deposit is better; nominal rates with different compounding cannot be compared.

> [!question]- 4. In an annuity-due problem a student uses $P=A(P/A,i,n)$ and is low by a factor $(1+i)$. Why?
> > [!success]- Answer
> > The ordinary-annuity present worth sits one period **before the first payment**. In an annuity due the first payment is at $t=0$, so that value sits at $t=-1$; moving it to $t=0$ multiplies by $(1+i)$. Equivalently $P=A[1+(P/A,i,n-1)]$.

> [!question]- 5. Quarterly payments of P6,000 run for 10 years, the first at the end of year 3. What are $m$ and $n$?
> > [!success]- Answer
> > The first payment is at quarter 12, so $m=11$; there are $n=40$ payments. $P=6000(P/A,i,40)(P/F,i,11)$ with $i$ the quarterly rate. Using $m=12$ is the usual slip.

> [!question]- 6. A series pays P5,000 in year 1 and rises P1,000 a year for 4 years. A student uses $P=1000(P/G,i,4)$. What is missing?
> > [!success]- Answer
> > The base series: $P=5000(P/A,i,4)+1000(P/G,i,4)$. At 15 %: $5000(2.85498)+1000(3.78644)=14\,274.9+3\,786.4=18\,061.3$, against P3,786 for the gradient alone.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Recurring problem types in the Philippine board and review material, with the shortest reliable route for each. Check every answer against its sanity line before choosing an option.

### Pattern 1. Simple interest by dates (exact, ordinary, banker's)

- **Spot it:** "simple interest", "exact", "ordinary", two calendar dates, or a number of days.
- **3-Minute Steps:**
  1. Count the days: date difference (leave out the start date).
  2. If **exact**: divide by 365, or **366 if the year is a leap year** (divisible by 4; centuries only if divisible by 400).
  3. If **ordinary** with a stated number of days: divide by 360.
  4. $I=Pin$ with $n=d/\text{denominator}$; $F=P+I$.
- **Traps and conventions:** the **banker's rule** is actual days over 360. Ordinary interest with **dates** may use 30-day months (approximate days); work both and match the option.[^ordinary-days] A leap year changes only the exact denominator.
- **Sanity check:** exact $\approx$ ordinary $\times\,360/365$ (about 1.4 % lower) for the same actual days.

### Pattern 2. Principal, rate or time from a maturity value; discount

- **Spot it:** "how much was the principal", "received only", "discounted", "rate of discount", "advance interest".
- **3-Minute Steps:**
  1. Simple interest: $P=F/(1+in)$, $i=(F/P-1)/n$, $n=(F/P-1)/i$.
  2. Discounted note: $D=F-P$; $d=D/F$; $i=D/P$ (or $i=d/(1-d)$).
  3. Subtract fees from the proceeds but **not** from the interest.
- **Traps and conventions:** discount is on the **face** amount, interest on the **proceeds**; "discount rate" in a cash-flow problem is an **interest** rate.
- **Sanity check:** $i>d$ always.

### Pattern 3. Compound amount, doubling or tripling time, equivalent payments

- **Spot it:** "compounded", "in how many years will it double or triple", "pays P x at the end of year y".
- **3-Minute Steps:**
  1. $F=P(1+i)^n$ with $i=r/m$ and $n=$ years $\times\,m$.
  2. Time: $n=\ln(F/P)/\ln(1+i)$. Rule of 72 for a check only.
  3. Several payments: choose the focal date on the **unknown**, carry every amount with $(1+i)^{\pm t}$, set inflows equal to outflows.
- **Traps and conventions:** $n$ in **periods**, not years, when compounding more often than yearly; a stem with "per annum" and no compounding named means annual.
- **Sanity check:** $F/P=2$ near $n\approx72/i\%$.

### Pattern 4. Nominal, effective and equivalent rates; continuous compounding

- **Spot it:** "nominal", "effective", "equivalent", "compounded continuously", "which rate is better".
- **3-Minute Steps:**
  1. $i_{\text{eff}}=(1+r/m)^m-1$; continuous: $i_{\text{eff}}=e^r-1$.
  2. Equivalent nominal rate with another $m_2$: $r_2=m_2[(1+i_{\text{eff}})^{1/m_2}-1]$.
  3. Unknown rate from a growth: $i=(F/P)^{1/n}-1$ per period, then $r=m\,i$ and $i_{\text{eff}}$.
  4. Continuous: $F=Pe^{rn}$, $n$ in **years**.
- **Traps and conventions:** never compare nominal rates with different $m$; a continuously compounded loan repaid in installments needs the rate **per payment period** $e^{r/k}-1$.
- **Sanity check:** $r<i_{\text{eff}}<e^r-1$ for any finite $m>1$.

### Pattern 5. Ordinary annuity: present worth, payment, sinking fund, balance

- **Spot it:** "equal payments at the end of each", "amortize", "sinking fund", "what must be deposited each year to get P x".
- **3-Minute Steps:**
  1. Convert the rate to one **per payment period**; set $n$ = number of payments.
  2. Present worth or loan: $P=A(P/A)$; payment: $A=P(A/P)$.
  3. Future value or target: $F=A(F/A)$; deposit: $A=F(A/F)$.
  4. Balance after $k$ payments: $B_k=A(P/A,i,n-k)$.
- **Traps and conventions:** $P$ is **one period before** the first payment, $F$ is **at the last payment**. Payment period $\ne$ interest period means converting $i$. $(A/P)=(A/F)+i$ is a check on a table value.
- **Sanity check:** total paid $nA>P$ for a loan; $A\ge P/n$.

### Pattern 6. Annuity due and deferred annuity

- **Spot it:** "at the beginning of each", "first payment is made now"; "starting three years from now", "deferred".
- **3-Minute Steps:**
  1. Annuity due: ordinary value $\times\,(1+i)$, or $A[1+(P/A,i,n-1)]$ for $P$.
  2. Deferred: find $m$ = (period of the first payment) $-\,1$; $P=A(P/A,i,n)(P/F,i,m)$.
  3. Add any down payment at $t=0$ without discounting.
- **Traps and conventions:** "starting three years from now" with semiannual payments is period 6, so $m=5$, not 6. In an annuity due the future worth is **one period after the last payment**.
- **Sanity check:** deferred PW is **less** than the same annuity not deferred; due PW is **more** than ordinary.

### Pattern 7. Perpetuity and capitalized cost

- **Spot it:** "perpetual", "indefinitely", "endowment", "capitalized cost".
- **3-Minute Steps:**
  1. Perpetuity: $P=A/i$ (one period before the first payment).
  2. Capitalized cost: $CC=FC+OM/i+(RC-SV)/[(1+i)^k-1]$.
  3. If the first cost is spread (a lump at year $x$), bring it back with $(P/F)$.
- **Traps and conventions:** the renewal term uses the **net** cost $(RC-SV)$ and the **life** $k$; do not divide the first cost by $i$. A perpetuity due adds one payment.
- **Sanity check:** $CC>FC+OM/i$ whenever $RC>SV$.

### Pattern 8. Gradient series

- **Spot it:** "increases by P x each year", "cost rises 6 % a year", "decreases by".
- **3-Minute Steps:**
  1. Identify the **base** $A_1$ (the first payment) and the **gradient** $G$ (change per period) or growth $g$.
  2. Arithmetic: $P=A_1(P/A)+G(P/G)$; $A=A_1+G(A/G)$. Decreasing: $G<0$.
  3. Geometric: $P=A_1\left[1-\left(\frac{1+g}{1+i}\right)^n\right]/(i-g)$; if $g=i$, $P=nA_1/(1+i)$.
- **Traps and conventions:** the gradient factors do **not** include the base; the first gradient payment is at period 2 (value zero at period 1). Mandawe calls the growth rate $r$; this pack writes $g$.
- **Sanity check:** $A$ between $A_1$ and $A_1+(n-1)G$; $(A/G)<n/2$.

---

## Appendix A. Formula sheet

**Notation.** $P$ present, $F$ future, $A$ end-of-period payment, $G$ arithmetic gradient, $g$ geometric growth rate, $i$ rate per period, $n$ periods, $r$ nominal annual rate, $m$ compounding periods per year, $i_{\text{eff}}$ effective annual rate, $d$ rate of discount. Factor $(X/Y,i,n)$: find $X$, given $Y$.

**A.1 Simple interest** *(Capote & Mandawe pp. 317-318)*

| Quantity | Relation |
|---|---|
| Interest, amount | $I=Pin$, $F=P+I=P(1+in)$ |
| Ordinary (360-day year) | $n=d/360$ |
| Exact | $n=d/365$ (ordinary year), $n=d/366$ (leap year) |
| Banker's rule | $n=d_{\text{actual}}/360$ |
| Leap year | divisible by 4; centuries only if divisible by 400 |

**A.2 Discount** *(Capote & Mandawe p. 320)*

| Quantity | Relation |
|---|---|
| Discount | $D=F-P$ |
| Rate of discount | $d=D/F$ |
| Interest and discount | $d=i/(1+i)$, $i=d/(1-d)$ |

**A.3 Compound interest and rates** *(Capote & Mandawe pp. 318-320)*

| Quantity | Relation |
|---|---|
| Compound amount, present worth | $F=P(1+i)^n$, $P=F(1+i)^{-n}$ |
| Rate per period | $i=r/m$ |
| Effective rate | $i_{\text{eff}}=(1+r/m)^m-1$ |
| Equivalent nominal rate | $r_2=m_2[(1+i_{\text{eff}})^{1/m_2}-1]$ |
| Rate per payment period | $i_k=(1+i_{\text{eff}})^{1/k}-1$ |
| Continuous compounding | $F=Pe^{rn}$, $P=Fe^{-rn}$, $i_{\text{eff}}=e^r-1$ |
| Time to grow | $n=\ln(F/P)/\ln(1+i)$ |

**A.4 Uniform series** *(Capote & Mandawe pp. 321-322)*

| Factor | Formula |
|---|---|
| $(F/P)$, $(P/F)$ | $(1+i)^n$, $(1+i)^{-n}$ |
| $(F/A)$, $(A/F)$ | $\dfrac{(1+i)^n-1}{i}$, $\dfrac{i}{(1+i)^n-1}$ |
| $(P/A)$, $(A/P)$ | $\dfrac{1-(1+i)^{-n}}{i}$, $\dfrac{i}{1-(1+i)^{-n}}$ |
| Identity | $(A/P)=(A/F)+i$ |
| Annuity due | $P=A(P/A,i,n)(1+i)$, $F=A(F/A,i,n)(1+i)$ |
| Deferred $m$ periods | $P=A(P/A,i,n)(P/F,i,m)$ |
| Perpetuity | $P=A/i$ |
| Capitalized cost | $CC=FC+OM/i+(RC-SV)/[(1+i)^k-1]$ |
| Loan balance after $k$ payments | $B_k=A(P/A,i,n-k)$ |

**A.5 Gradients** *(Capote & Mandawe pp. 322-324)*

| Quantity | Relation |
|---|---|
| Arithmetic, present worth | $P=A_1(P/A)+G(P/G)$, $(P/G)=\dfrac1i\left[\dfrac{1-(1+i)^{-n}}{i}-\dfrac{n}{(1+i)^n}\right]$ |
| Arithmetic, future worth | $F=A_1(F/A)+G(F/G)$, $(F/G)=\dfrac1i\left[\dfrac{(1+i)^n-1}{i}-n\right]$ |
| Arithmetic, uniform value | $A=A_1+G(A/G)$, $(A/G)=\dfrac1i-\dfrac{n}{(1+i)^n-1}$ |
| Geometric, $g\ne i$ | $P=A_1\dfrac{1-[(1+g)/(1+i)]^n}{i-g}$ |
| Geometric, $g=i$ | $P=nA_1/(1+i)$ |

**A.6 Cost relations** *(Sullivan et al. Ch. 2)*

| Quantity | Relation |
|---|---|
| Total cost | $C=C_F+vq$ |
| Average cost | $\bar C=C/q$ |
| Incremental cost | $\Delta C=C_2-C_1$ |

---

## Appendix B. Board traps

1. **Ordinary vs exact:** ordinary uses 360 days (larger interest); exact uses 365 or 366. A stated number of days is used as given.
2. **Leap year:** divisible by 4, but 1900 and 2100 are not leap years; 2000 is. Exact interest only.
3. **Approximate or actual days for "ordinary" interest with dates:** convention not fixed in the source; compute both.[^ordinary-days]
4. **Discount rate vs interest rate:** $d$ is on the face value, $i$ on the proceeds; $i>d$. In a cash-flow problem "discount rate" means an interest rate.
5. **Nominal vs effective:** compare effective rates; never nominal rates with different compounding.
6. **$n$ in periods:** 5 years compounded quarterly is $n=20$ and $i=r/4$.
7. **Payment period vs interest period:** convert to the rate per payment period before using a series factor.
8. **Date of $P$ and $F$:** $P$ one period before the first payment; $F$ at the last payment (annuity due: one period after).
9. **Deferred $m$:** count from the first payment, $m=$ (its period) $-\,1$.
10. **Gradient:** $(P/G)$ and $(A/G)$ apply to the increments only; add the base $A_1$ separately; the first increment is in period 2.
11. **Capitalized cost:** use the net renewal cost and the life $k$; the first cost is not divided by $i$; for geometric gradient with $g=i$ use $nA_1/(1+i)$.
12. **Mandawe symbols:** $r$ means the nominal rate and also the geometric growth rate; read the context.[^r-clash]

---

## Appendix C. Source index

**Table 1. Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 12 (PDF pages of the staged copy; printed book page in brackets).**

| PDF page | Content | Used in |
|---|---|---|
| 5 | Contents list with printed page numbers for the Engineering Economics headings | Scope |
| 169 [317] | Simple interest, ordinary and exact interest (Sections I to III) | Section 3, Appendix A.1 |
| 170 [318] | Leap-year rule, compound interest, nominal rate, ERI definition | Sections 3, 5, 6, Appendix A.1, A.3 |
| 171 [319-320] | Equivalent-rate example, continuous compounding, discount | Sections 4, 6, Example 8, Appendix A.2 |
| 172 [321-322] | Ordinary and deferred annuity, perpetuity, start of gradient | Sections 9, 10, 11.1, A.4 |
| 173 [323-324] | Gradient factors, geometric gradient (cases I and II) | Section 11, A.5 |
| 174 [325-326] | Depreciation methods | Not used here ([[Depreciation, Depletion and Taxes]]) |
| 175 to 179 [327-335] | Sum-of-years digits, valuation, rate-of-return and annual-worth methods, break-even | Not used here ([[Evaluating Engineering Alternatives]] to [[Replacement, Breakeven and Risk]]) |

**Table 2. Standard engineering-economy texts (chapter-level references; page numbers were not checked and chapter numbers may differ by edition).**

| Text | Chapters used | Used in |
|---|---|---|
| Blank & Tarquin, *Engineering Economy* | Ch. 1 (foundations), Ch. 2 to 3 (factors), Ch. 5 (capitalized cost) | Sections 1, 2, 7, 8, 10 |
| Sullivan, Wicks & Koelling, *Engineering Economy* | Ch. 1 to 2 (cost concepts, demand and supply), Ch. 4 (money-time relationships) | Section 1, Appendix A.6 |
| Sta. Maria, *Engineering Economy* | Introductory chapter (goods, demand and supply) | Section 1.1 |

[^r-clash]: Capote and Mandawe use the letter $r$ for the nominal interest rate (pp. 318-320) and again for the geometric growth rate (pp. 323-324), where the first payment is written $G$ and the ratio $W=(1+r)/(1+i)$. This pack keeps $r$ for the nominal rate and writes $g$ for the growth rate and $w$ for the ratio, and uses $A_1$ for the first payment so that $G$ always means the arithmetic gradient. *(Capote & Mandawe pp. 318-324)*

[^eri-round]: The printed solution shows the quarterly rate as 0.038 and the answer as 15.19 %. The exact quarterly rate is 0.037970, and $4(0.037970)=15.188\%\approx15.19\%$; $4(0.038)=15.20\%$. The printed answer is correct to two decimals. *(Capote & Mandawe p. 319)*

[^ordinary-days]: Capote and Mandawe give $n=d/360$ for ordinary simple interest and do not say whether $d$ is the actual or the 30-day-month count *(Capote & Mandawe p. 317)*. A stem that states the number of days is unambiguous; a stem that gives only dates and asks for "ordinary" interest is a convention question, not a physics one. This pack works both counts side by side (Example 3).
