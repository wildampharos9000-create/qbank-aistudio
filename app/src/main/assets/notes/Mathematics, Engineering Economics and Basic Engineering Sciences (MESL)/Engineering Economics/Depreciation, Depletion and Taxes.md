---
type: reading-pack
area: Mathematics, Engineering Economics and Basic Engineering Sciences
subject: Engineering Economics
semester: 3rd Year - 1st Semester
topic: "Annuities, depreciation & valuation"
subtopic:
  - Depreciation
  - Straight-line & sinking-fund depreciation
  - Declining balance & sum-of-years-digits
  - Service-output & depletion methods
  - Depletion
  - After-Tax Cash Flow (ATCF)
concepts:
  - First cost, salvage value, book value, market value, useful life
  - Straight-line, sinking-fund, declining-balance, double-declining-balance, sum-of-years'-digits, service-output depreciation
  - MACRS with the half-year convention
  - Cost and percentage depletion
  - Tax shield, recapture, capital gain, after-tax cash flow, PW, AW and rate of return
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 12 Engineering Economics, depreciation (book pp. 325-328; PDF pp. 174-175) and the worked example on book pp. 330-333 (PDF pp. 176-178)"
  - "Blank & Tarquin, Engineering Economy, chapters on depreciation and on after-tax analysis (chapters only)"
  - "Sullivan, Wicks & Koelling, Engineering Economy, chapters on depreciation and income taxes (chapters only)"
  - "Sta. Maria, Engineering Economy (Philippine usage; chapter-level reference)"
status: unread
board-subject: MESL
tags:
  - Engineering-economics
  - Depreciation
  - Depletion
  - After-tax-cash-flow
  - MACRS
needs:
  - "[[Evaluating Engineering Alternatives]]"
---

# Depreciation, Depletion and Taxes

> [!abstract] Overview
> - **Section 1 (Concepts):** first cost, salvage value, book value against market value, useful life.
> - **Sections 2 to 7 (Methods):** straight line, sinking fund, declining balance (Matheson), double declining balance with the switch to straight line, sum of the years' digits, service output; each with its charge, depreciation to date and book value.
> - **Section 8 (MACRS):** the half-year convention and the computed rate table.
> - **Section 9 (Comparison):** one asset depreciated six ways; replacement reserves.
> - **Section 10 (Depletion):** cost and percentage depletion.
> - **Section 11 (After-tax analysis):** tax shield, recapture, gains and losses, after-tax PW, AW and rate of return.
> - **Worked examples:** thirteen examples in board format, one of them Mandawe's own. The Solving Guide and Appendices A to C close the pack.

**Sources.** The paged source is Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 12 *Engineering Economics*: the depreciation methods on book pp. 325 to 328 (PDF pp. 174 to 175 of the staged copy; two printed pages sit on each PDF page) and the worked rate-of-return example on book pp. 330 to 333 (PDF pp. 176 to 178), cited *(Capote & Mandawe p. n)* with the printed page. MACRS, depletion, after-tax analysis, recapture and capital gains come from standard engineering-economy texts (Blank and Tarquin; Sullivan, Wicks and Koelling; Sta. Maria) cited by chapter only. Worked examples are board-style problems built on the relations of the section they sit in.

**How to read this pack.** Section 1 is vocabulary. Sections 2 to 8 each give one method: the charge in year $n$, the **depreciation to date** $D_n$ and the **book value** $C_n$, then a worked example that finds all three. Section 9 puts the methods side by side. Section 11 is the only place where taxes enter; before it, depreciation is a bookkeeping charge and nothing else. Notation and factor symbols $(F/A,i,n)$ and so on are those of [[Time Value of Money, Interest and Cash Flow Equivalence]]; the use of after-tax cash flows in project comparison continues in [[Evaluating Engineering Alternatives]] and in [[Replacement, Breakeven and Risk]]. Plant-cost applications are in [[Power Plant Economics]].

**Assumed background.** The sinking-fund and series factors of [[Time Value of Money, Interest and Cash Flow Equivalence]] (Section 9 there), and powers and roots for the declining-balance rate.

---

## 1. Depreciation concepts

**Depreciation** is the accounting device that spreads the cost of an asset over the years in which it earns income, so that each year's cost of operation carries its share of the equipment. It does not set aside cash and it does not measure what the asset could be sold for (Section 1.2).

### 1.1 Terms

> [!info] First cost, basis and salvage value
> **First cost** (original cost, **basis**, $C_0$) is everything paid to put the asset into service: the purchase price **plus freight, installation, taxes and other charges to make it ready to use**. **Salvage value** (scrap value, $C_L$) is the estimated amount the asset will bring when it is retired at the end of its life, net of the cost of removing it. The **depreciable amount** is $C_0-C_L$.
>
> *(Capote & Mandawe p. 325; Blank & Tarquin, depreciation chapter)*

> [!info] Book value and accumulated depreciation
> **Book value** $C_n$ is the value of the asset on the books at the end of year $n$: the original cost less the depreciation charged to date,
>
> $C_n=C_0-D_n$
>
> where $D_n$ is the **accumulated depreciation** (depreciation to date, **depreciation reserve**) after $n$ years. At the end of the life $C_N=C_L$ and $D_N=C_0-C_L$. The depreciation charge of one year is $d_n=D_n-D_{n-1}=C_{n-1}-C_n$.
>
> *(Capote & Mandawe p. 325)*

> [!info] Useful life and recovery period
> **Useful life** $L$ (or $N$) is the number of years the asset is expected to serve the owner. For taxes, a statute may impose a different **recovery period** (the MACRS class in Section 8).

### 1.2 Book value and market value

**Book value** is a figure produced by a formula chosen in advance. **Market value** is what a buyer will pay now. The two agree only by accident. When a machine is sold before the end of its life, the difference between the selling price and the book value is a gain or loss for tax purposes (Section 11.4). The board uses this in two ways: a **"sold now at P...; find the loss"** problem compares $SP$ with $C_n$, and a **"selling price with no gain or loss"** problem sets $SP=C_n$.

![[15.3-01-book-vs-market-value.png|480]]
*Fig. 1. Straight-line book value (P500,000 first cost, P50,000 salvage, 5 years) against an illustrative market-value curve. Where market value is below book value, a sale produces a loss. Capote & Mandawe p. 325.*

> [!tip] Quick fact
> - **Depreciation is a charge, not a cash flow.** No money leaves the firm when depreciation is recorded.
> - **First cost includes freight and installation.** A salvage value stated as a percentage is a percentage of this first cost.
> - **Declining-balance methods cannot have zero salvage** ($k$ would equal 1); straight line, sinking fund and SYD can.

### 1.3 Kinds of depreciation and related terms

| Term | Meaning |
|---|---|
| **Physical depreciation** | Loss of ability to serve from wear, corrosion and age |
| **Functional depreciation** (obsolescence) | Loss of value because **demand for the service changes** or a better machine exists, not because the asset deteriorated |
| **Accrued (accumulated) depreciation** | Sum of the charges to date, $D_n$ |
| **Book value** | Original cost less accrued depreciation |
| **Depreciation recovery** | **Present worth of all depreciation over the economic life** of the item |
| **Scrap value** | Another name for salvage value |

*(Capote & Mandawe p. 325; Blank & Tarquin, depreciation chapter)*

**Depreciation recovery** is the idea behind Sections 9 and 11: a schedule that charges more depreciation **early** has a larger present worth, and when depreciation lowers a tax bill (Section 11) the larger present worth is a real saving.


---

## 2. Straight-line depreciation

The **straight-line (SL) method** charges the same amount every year. It is the reference against which every other method is judged and the only method for which the book value is a straight line against age.

> [!info] Straight-line depreciation
> $$d=\frac{C_0-C_L}{L}\qquad D_n=nd=\frac{n(C_0-C_L)}{L}\qquad C_n=C_0-nd$$
>
> The **depreciation rate** is $d/C_0$ (a fraction of the first cost) or $1/L$ (a fraction of the depreciable amount). With salvage given as a fraction $s$ of the first cost, the rate on the first cost is $(1-s)/L$.
>
> *(Capote & Mandawe p. 325)*

The book value falls by the same amount each year, so the **year in which the book value reaches a target** is found without a table: $n=(C_0-C_n)/d$.

![[15.3-16-straight-line-book-value.png|440]]
*Fig. 1b. Straight-line book value for the pump of Example 1: P54,000 off each year from P720,000 to P72,000. Capote & Mandawe p. 325.*

> [!example] Worked Example 1. Straight-line charge, book value and loss on sale
> A pump costs P640,000. Freight and installation add P80,000. Its life is 12 years and its salvage value is 10 % of the first cost. (a) Find the annual depreciation and the rate on the first cost. (b) Find the accumulated depreciation and the book value after 7 years. (c) In which year does the book value reach P396,000? (d) The pump is sold after 5 years for P400,000. Find the gain or loss.
>
> **Basis.** Straight line; first cost includes freight and installation. Own board-style example built on *(Capote & Mandawe p. 325)*.
>
> **First cost and salvage**
>
> $C_0=640\,000+80\,000=\text{P}720\,000$
>
> $C_L=0.10(720\,000)=\text{P}72\,000$
>
> **(a) Annual charge and rate**
>
> $d=\dfrac{C_0-C_L}{L}=\dfrac{720\,000-72\,000}{12}=\text{P}54\,000$
>
> Rate on first cost: $\dfrac{54\,000}{720\,000}=7.5\%$, equal to $(1-0.10)/12$.
>
> **(b) After 7 years**
>
> $D_7=7d=7(54\,000)=\text{P}378\,000$
>
> $C_7=C_0-D_7=720\,000-378\,000=\text{P}342\,000$
>
> **(c) Year when $C_n=396\,000$**
>
> $n=\dfrac{C_0-C_n}{d}=\dfrac{720\,000-396\,000}{54\,000}=6$
>
> **(d) Sale after 5 years**
>
> $C_5=720\,000-5(54\,000)=\text{P}450\,000$
>
> Loss $=C_5-SP=450\,000-400\,000=\text{P}50\,000$
>
> > [!success] Answer
> > (a) **P54,000 a year, 7.5 %.** (b) **$D_7=$ P378,000; $C_7=$ P342,000.** (c) **End of year 6.** (d) **Loss of P50,000** (the selling price is below the book value).


---

## 3. Sinking-fund depreciation

The **sinking-fund method** imagines a fund, real or imaginary, into which equal deposits are made at the end of each year at interest rate $i$ so that the fund equals the depreciable amount $C_0-C_L$ at the end of the life. The annual **deposit** is the depreciation charge, and the book value is the first cost less the **fund balance**.

> [!info] Sinking-fund depreciation
> $$d=(C_0-C_L)(A/F,i,L)=(C_0-C_L)\frac{i}{(1+i)^L-1}$$
>
> $$D_n=d\,(F/A,i,n)=d\,\frac{(1+i)^n-1}{i}\qquad C_n=C_0-D_n$$
>
> The charge of year $n$ is $d(1+i)^{n-1}$: **the fund pays interest, so each year's charge is larger** than the one before by the factor $(1+i)$. As $i\to0$ the method becomes straight line.
>
> *(Capote & Mandawe p. 325)*

Book value therefore falls **more slowly than straight line at first** and more quickly near the end (Fig. 2).

![[15.3-02-straight-line-vs-sinking-fund.png|520]]
*Fig. 2. Straight line against sinking fund at 8 % for a P250,000 asset with P25,000 salvage and a 10-year life (Example 2). Capote & Mandawe p. 325.*

> [!tip] Quick fact
> - Sinking-fund depreciation uses the **sinking-fund factor** $(A/F)$; straight line is its $i=0$ limit. The "annual depreciation charge equals capital recovery with return for an interest rate of **zero**" statement describes straight line.
> - The **depreciation rate** under the sinking-fund method is $d/C_0$, in the same way as for straight line.
> - Every charge is **below** the straight-line charge in the early years and **above** it in the late years.

> [!example] Worked Example 2. Sinking-fund charge, accumulated depreciation, book value and no-loss sale price
> A machine costs P250,000, has a life of 10 years and a salvage value of P25,000. Money earns 8 %. (a) Find the annual sinking-fund depreciation, its rate, and the charge of year 7. (b) Find the accumulated depreciation and the book value after 6 years. (c) A second machine costs P400,000, has a 10-year life and P40,000 salvage, and money earns 6 %. At what price must it be sold after 4 years for the owner to have neither gain nor loss?
>
> **Basis.** Deposits at the end of each year; the factor values are computed from the formulas of [[Time Value of Money, Interest and Cash Flow Equivalence]]. Own board-style example built on *(Capote & Mandawe p. 325)*.
>
> **(a) Charge**
>
> $(A/F,8\%,10)=\dfrac{0.08}{1.08^{10}-1}=0.069029$
>
> $d=(C_0-C_L)(A/F,8\%,10)=225\,000(0.069029)=\text{P}15\,531.63$
>
> Rate on first cost: $15\,531.63/250\,000=6.21\%$ (straight line would be 9.00 %, P22,500).
>
> Charge of year 7: $d(1+i)^{6}=15\,531.63(1.08)^6=\text{P}24\,646.75$
>
> **(b) After 6 years**
>
> $(F/A,8\%,6)=\dfrac{1.08^6-1}{0.08}=7.335929$
>
> $D_6=d(F/A,8\%,6)=15\,531.63(7.335929)=\text{P}113\,938.97$
>
> $C_6=250\,000-113\,938.97=\text{P}136\,061.03$
>
> **(c) No-gain, no-loss price**
>
> $d=360\,000(A/F,6\%,10)=360\,000(0.075868)=\text{P}27\,312.46$
>
> $D_4=d(F/A,6\%,4)=27\,312.46(4.374616)=\text{P}119\,481.55$
>
> $SP=C_4=400\,000-119\,481.55=\text{P}280\,518.45$
>
> > [!success] Answer
> > (a) **P15,531.63 a year (6.21 %);** year-7 charge **P24,646.75.** (b) **$D_6=$ P113,938.97; $C_6=$ P136,061.03.** (c) **P280,518.45.**

> [!example] Worked Example 3. Depreciation as an annual cost: Mandawe's rate-of-return example
> An investment of P270,000 produces a uniform annual revenue of P185,400 for 5 years and then has a salvage value of 10 % of the investment. Operation and maintenance cost P81,000 a year. Taxes and insurance are 4 % of the first cost per year. The company expects capital to earn at least 25 % before income taxes. Using sinking-fund depreciation at the 25 % rate, find the rate of return on the first cost and decide whether the investment is desirable. *(Capote & Mandawe pp. 330-331, Basic Methods for Making Economic Studies, rate-of-return method)*
>
> **Basis.** Depreciation is an annual expense by the sinking-fund formula at the required rate; "before income taxes" means no income tax is charged. The present-worth, annual-worth and future-worth treatments of this problem are in [[Evaluating Engineering Alternatives]].
>
> **Salvage and depreciation**
>
> $C_L=0.10(270\,000)=\text{P}27\,000$
>
> $d=(270\,000-27\,000)(A/F,25\%,5)=243\,000\,\dfrac{0.25}{1.25^5-1}=243\,000(0.121847)=\text{P}29\,608.76$
>
> **Annual expenses**
>
> Depreciation: P29,608.76
>
> Operation and maintenance: P81,000.00
>
> Taxes and insurance: $0.04(270\,000)=\text{P}10\,800.00$
>
> Total: $29\,608.76+81\,000+10\,800=\text{P}121\,408.76$
>
> **Net profit and rate of return**
>
> $185\,400-121\,408.76=\text{P}63\,991.24$
>
> $\text{ROR}=\dfrac{63\,991.24}{270\,000}=23.70\%$
>
> Since $23.70\%<25\%$, the investment is **not justified**.
>
> > [!success] Answer
> > Net annual profit **P63,991**; rate of return **23.70 %**, below the required 25 %: **not desirable.** The book's P29,609 and P121,409 are the same figures rounded.[^mandawe-pw]


---

## 4. Declining-balance (Matheson) depreciation

The **declining-balance method** charges each year a **fixed fraction $k$ of the book value at the beginning of that year**. Because the base shrinks, the charges decrease geometrically; the method is also called the **constant-percentage method** and, in Mandawe, the **Matheson formula**. It writes off most of the cost early.

> [!info] Declining-balance (Matheson) depreciation
> $$d_n=kC_0(1-k)^{n-1}\qquad C_n=C_0(1-k)^n\qquad D_n=C_0-C_n=C_0\left[1-(1-k)^n\right]$$
>
> When the **salvage value** $C_L$ at the end of the life is given, the rate is fixed by requiring $C_L=C_0(1-k)^L$:
>
> $$k=1-\left(\frac{C_L}{C_0}\right)^{1/L}$$
>
> The book value at any age can then be written without $k$: $C_n=C_0\,(C_L/C_0)^{n/L}$.
>
> *(Capote & Mandawe p. 325, Declining Balance Method or Matheson Formula)*

The rate $k$ comes from the salvage value **only** when the problem says the book value reaches $C_L$ at the end of the life. If instead the stem gives the rate ("depreciates 20 % of its value at the beginning of each year"), use that $k$ and ignore salvage.

> [!tip] Quick fact
> - $k=1-(C_L/C_0)^{1/L}$ needs **$C_L>0$**: with zero salvage $k=1$ and the first-year charge is the whole cost. Declining balance **cannot have a zero salvage value**.
> - The **first-year charge** is the largest, $kC_0$; each later charge is $(1-k)$ times the one before.
> - The book value is a **geometric** progression in age: equal ratios $C_n/C_{n-1}=1-k$.
> - "Constant percentage", "fixed percentage", "Matheson" and "declining balance" are the same method on the board.

![[15.3-03-declining-balance.png|520]]
*Fig. 3. Declining balance (Example 4): P360,000 asset, P36,000 salvage, 9 years, $k=0.2257$. The straight-line book value is the dashed line. Capote & Mandawe p. 325.*

> [!example] Worked Example 4. Rate from salvage, charge, accumulated depreciation and book value
> A machine costs P360,000, has a life of 9 years and a salvage value of P36,000. Using the declining-balance method find (a) the rate of depreciation, (b) the charge in year 5, (c) the accumulated depreciation and the book value after 5 years. (d) A machine costing P45,000 has a book value of P4,350 after 6 years under a constant-percentage method. Find the rate.
>
> **Basis.** Matheson formula. Own board-style example built on *(Capote & Mandawe p. 325)*; (d) follows the stem type that gives two book values.
>
> **(a) Rate**
>
> $k=1-\left(\dfrac{C_L}{C_0}\right)^{1/L}=1-\left(\dfrac{36\,000}{360\,000}\right)^{1/9}=1-(0.1)^{0.11111}=1-0.774264=0.225736$
>
> **(b) Charge in year 5**
>
> $d_5=kC_0(1-k)^{4}=0.225736(360\,000)(0.774264)^4=\text{P}29\,205.15$
>
> **(c) After 5 years**
>
> $C_5=C_0(1-k)^5=360\,000(0.774264)^5=\text{P}100\,172.14$
>
> $D_5=360\,000-100\,172.14=\text{P}259\,827.86$
>
> Check by the salvage form: $C_5=360\,000(0.1)^{5/9}=\text{P}100\,172.14$.
>
> **(d) Rate from a book value**
>
> $k=1-\left(\dfrac{4\,350}{45\,000}\right)^{1/6}=1-(0.096667)^{0.166667}=0.322547$, that is **32.25 %**.
>
> > [!success] Answer
> > (a) **$k=22.57\%$.** (b) **$d_5=$ P29,205.15.** (c) **$D_5=$ P259,827.86; $C_5=$ P100,172.14.** (d) **32.25 %.**

> [!warning] Declining balance on units
> A stem may apply the same rule to **output** (a copier with a trade value after 800,000 copies, book value wanted at 300,000 copies): replace $n/L$ by $q/T$. For P150,000, P15,000 and $q/T=300/800$, $C=150\,000(0.1)^{0.375}=\text{P}63\,254.48$.

---

## 5. Double-declining-balance depreciation and the switch to straight line

The **double-declining-balance (DDB) method** is declining balance with the rate fixed in advance at **twice the straight-line rate**, $k=2/L$. It does not use the salvage value in the rate.

> [!info] Double declining balance
> $$k=\frac{2}{L}\qquad d_n=\frac{2C_0}{L}\left(1-\frac{2}{L}\right)^{n-1}\qquad C_n=C_0\left(1-\frac{2}{L}\right)^n$$
>
> "The formulas of the declining-balance method become those of the double-declining-balance method if $k$ is replaced by $2/L$."
>
> *(Capote & Mandawe p. 326)*

Two practical rules, not in the printed formulas, govern DDB when the salvage value is not zero:

1. **The book value may not fall below the salvage value.** If a year's charge would take $C_n$ below $C_L$, the charge is cut back to $C_{n-1}-C_L$ and later charges are zero.
2. **Switch to straight line** (Blank and Tarquin's practice) in the first year in which the straight-line charge on the **remaining** depreciable amount, $(C_{n-1}-C_L)/(L-n+1)$, is at least the DDB charge $kC_{n-1}$. From then on the charges are equal and the book value reaches $C_L$ exactly at year $L$.

With zero salvage and $L=8$, DDB alone would leave $0.75^8=10\,\%$ of the cost; the switch is what brings the book value to zero.

![[15.3-04-ddb-switch.png|480]]
*Fig. 4. DDB charges for a P1,000,000 asset with P100,000 salvage and a 10-year life (Example 5): blue bars are DDB charges, green bars are straight-line charges after the switch in year 9. Capote & Mandawe p. 326; switching rule from Blank & Tarquin, depreciation chapter.*

> [!example] Worked Example 5. DDB schedule with the switch
> A plant costing P1,000,000 has a life of 10 years and a salvage value of P100,000. Depreciate it by the double-declining-balance method, switching to straight line when that gives a larger charge. (a) Find the schedule and the year of the switch. (b) A machine costing P7,000 with a life of 8 years and a salvage value of P350 is depreciated by DDB; find the book value at the end of year 4 and the charge in year 6.
>
> **Basis.** $k=2/10=0.20$. Switch test each year: compare $kC_{n-1}$ with $(C_{n-1}-C_L)/(L-n+1)$. Own board-style example built on *(Capote & Mandawe p. 326)*.
>
> **(a) Schedule**
>
> | Year $n$ | Beginning BV (P) | DDB $0.20\,C_{n-1}$ (P) | SL on remainder $(C_{n-1}-C_L)/(L-n+1)$ (P) | Charge used (P) | End BV (P) |
> |---|---|---|---|---|---|
> | 1 | 1,000,000 | 200,000 | 90,000 | 200,000 | 800,000 |
> | 2 | 800,000 | 160,000 | 77,778 | 160,000 | 640,000 |
> | 3 | 640,000 | 128,000 | 67,500 | 128,000 | 512,000 |
> | 4 | 512,000 | 102,400 | 58,857 | 102,400 | 409,600 |
> | 5 | 409,600 | 81,920 | 51,600 | 81,920 | 327,680 |
> | 6 | 327,680 | 65,536 | 45,536 | 65,536 | 262,144 |
> | 7 | 262,144 | 52,429 | 40,536 | 52,429 | 209,715 |
> | 8 | 209,715 | 41,943 | 36,572 | 41,943 | 167,772 |
> | 9 | 167,772 | 33,554 | **33,886** | **33,886** | 133,886 |
> | 10 | 133,886 | 26,777 | 33,886 | 33,886 | 100,000 |
>
> The straight-line charge first exceeds the DDB charge in **year 9** ($33\,886>33\,554$); the schedule switches there, and the book value ends at exactly P100,000. Total depreciation: P900,000.
>
> **(b) Machine of P7,000**
>
> $k=2/8=0.25$
>
> $C_4=7\,000(0.75)^4=\text{P}2\,214.84$
>
> $d_6=0.25(7\,000)(0.75)^5=\text{P}415.28$
>
> > [!success] Answer
> > (a) Charges **P200,000, 160,000, 128,000, 102,400, 81,920, 65,536, 52,429, 41,943, then P33,886 in years 9 and 10;** switch in **year 9**; final book value P100,000. (b) **$C_4=$ P2,214.84; $d_6=$ P415.28.**


---

## 6. Sum-of-the-years'-digits depreciation

The **sum-of-the-years'-digits (SYD or SOYD) method** charges each year a fraction of the depreciable amount $C_0-C_L$. The numerator of the fraction is the number of years of life **remaining at the start of the year** (the "reversed digit"); the denominator is the sum of the digits $1+2+\dots+L=L(L+1)/2$.

> [!info] Sum-of-the-years'-digits depreciation
> $$d_n=\frac{L-n+1}{L(L+1)/2}\,(C_0-C_L)\qquad D_n=\frac{n(2L-n+1)}{L(L+1)}\,(C_0-C_L)\qquad C_n=C_0-D_n$$
>
> For a life of 3 years the fractions are $3/6$, $2/6$ and $1/6$ of $C_0-C_L$. The charges fall by a **constant amount** $(C_0-C_L)/[L(L+1)/2]$ each year.
>
> *(Capote & Mandawe p. 327, Sum of the Years Digit Method)*

The charges form an arithmetic progression that ends at one "digit"; book value therefore falls along a parabola, below the straight line in the early years. Since $d_1=\dfrac{2}{L+1}(C_0-C_L)$, the first charge is **at most 20 % of the first cost** (for zero salvage) when $2/(L+1)\le0.20$, that is $L\ge9$.

![[15.3-05-sum-of-years-digits.png|520]]
*Fig. 5. SYD charges as fractions of $C_0-C_L$ and the resulting book value for the asset of Example 6 (P540,000, P60,000 salvage, 8 years). Capote & Mandawe p. 327.*

> [!example] Worked Example 6. SYD charge, book value, and the life from a depreciation limit
> An asset costs P540,000, has a life of 8 years and a salvage value of P60,000. (a) Find the charge in year 4 and the book value after 6 years. (b) A P250,000 asset with P25,000 salvage has a first-two-years depreciation of P66,346.15 under SYD. Find its life.
>
> **Basis.** $L(L+1)/2=36$. Own board-style example built on *(Capote & Mandawe pp. 327-328)*.
>
> **(a) Charge and book value**
>
> $C_0-C_L=540\,000-60\,000=\text{P}480\,000$
>
> Year 4: reversed digit $8-4+1=5$, so $d_4=\dfrac{5}{36}(480\,000)=\text{P}66\,666.67$
>
> $D_6=\dfrac{6(2\cdot8-6+1)}{8(9)}(480\,000)=\dfrac{66}{72}(480\,000)=\text{P}440\,000$
>
> $C_6=540\,000-440\,000=\text{P}100\,000$
>
> | Year | Digit | Fraction | Charge (P) | $D_n$ (P) | $C_n$ (P) |
> |---|---|---|---|---|---|
> | 1 | 8 | 8/36 | 106,667 | 106,667 | 433,333 |
> | 2 | 7 | 7/36 | 93,333 | 200,000 | 340,000 |
> | 3 | 6 | 6/36 | 80,000 | 280,000 | 260,000 |
> | 4 | 5 | 5/36 | 66,667 | 346,667 | 193,333 |
> | 5 | 4 | 4/36 | 53,333 | 400,000 | 140,000 |
> | 6 | 3 | 3/36 | 40,000 | 440,000 | 100,000 |
> | 7 | 2 | 2/36 | 26,667 | 466,667 | 73,333 |
> | 8 | 1 | 1/36 | 13,333 | 480,000 | 60,000 |
>
> **(b) Life from the depreciation of two years**
>
> The first two charges are $\dfrac{L+(L-1)}{L(L+1)/2}$ of the depreciable amount: $\dfrac{2(2L-1)}{L(L+1)}=\dfrac{66\,346.15}{225\,000}=0.294872$
>
> Test $L=12$: $\dfrac{2(23)}{12(13)}=\dfrac{46}{156}=0.294872$, which matches.
>
> > [!success] Answer
> > (a) **$d_4=$ P66,666.67; $C_6=$ P100,000.** (b) **12 years.**

> [!tip] Quick fact
> - The SYD **denominator is $L(L+1)/2$**: 15 for a 5-year life, 36 for 8, 55 for 10, 78 for 12.
> - "Book value during the first year" in the review keys means the book value after the first charge, $C_0-d_1$.

---

## 7. Service-output and working-hours depreciation

When wear follows use rather than time (a crusher, a lathe, a truck), the **service-output method** charges depreciation in proportion to the output of each year. The **working-hours method** is the same with hours in place of units.

> [!info] Service-output and working-hours methods
> $$d_n=\frac{Q_n}{T}\,(C_0-C_L)\qquad\text{(units of output)}$$
>
> $$d_n=\frac{H_n}{H}\,(C_0-C_L)\qquad\text{(working hours)}$$
>
> $Q_n$ (or $H_n$) is the output (hours) in year $n$, and $T$ (or $H$) is the total output (hours) expected over the whole life. The **depreciation per unit** $(C_0-C_L)/T$ is constant, so the book value is a straight line against **cumulative output**, not against time.
>
> *(Capote & Mandawe p. 328)*

![[15.3-06-service-output.png|480]]
*Fig. 6. Book value against cumulative output for the plant of Example 7(a); the line has slope $-(C_0-C_L)/T$. Capote & Mandawe p. 328.*

> [!example] Worked Example 7. Units of output and working hours
> (a) An aggregate mixing plant costs P3,000,000, has a scrap value of P150,000 and is expected to process 600,000 cu.m during its life. In one year it processes 75,000 cu.m. Find that year's depreciation and the depreciation per cubic metre. (b) A lathe costs P1,800,000, with salvage P120,000 and an expected 24,000 working hours over 5 years. It runs 3,200 hours in the first year. Find the depreciation for the year and the book value at its end.
>
> **Basis.** Own board-style example built on *(Capote & Mandawe p. 328)*.
>
> **(a) Output method**
>
> Depreciation per cu.m: $\dfrac{C_0-C_L}{T}=\dfrac{3\,000\,000-150\,000}{600\,000}=\text{P}4.75$ per cu.m
>
> $d=4.75(75\,000)=\text{P}356\,250$
>
> Book value after the year: $3\,000\,000-356\,250=\text{P}2\,643\,750$
>
> **(b) Working-hours method**
>
> Depreciation per hour: $\dfrac{1\,800\,000-120\,000}{24\,000}=\text{P}70$ per hour
>
> $d=70(3\,200)=\text{P}224\,000$
>
> $C_1=1\,800\,000-224\,000=\text{P}1\,576\,000$
>
> > [!success] Answer
> > (a) **P356,250 for the year (P4.75 per cu.m).** (b) **P224,000; book value P1,576,000.**


---

## 8. MACRS depreciation

The **Modified Accelerated Cost Recovery System (MACRS)** is the United States tax-depreciation system of Blank and Tarquin and of Sullivan, Wicks and Koelling. It is not a Philippine statutory method, but board-style problems name it. Three features set it apart from Sections 2 to 7.

1. **Salvage value is ignored.** The whole first cost is recovered.
2. **The recovery period is the property class** (3, 5, 7, 10, 15 or 20 years), not the physical life. Typical classes in the texts: special tools, **3 years**; automobiles, light trucks and computers, **5 years**; most manufacturing machinery and office furniture, **7 years**; land improvements, **15 years**; farm buildings, **20 years** (not checked against current regulations).
3. **The half-year convention.** Every asset is treated as placed in service **in the middle of its first tax year**, so only half a year's depreciation is taken in year 1 and the remaining half year is taken in year $N+1$. A 5-year class therefore spreads over **6 tax years**.

> [!info] MACRS rates (general depreciation system, half-year convention)
> For classes of 3, 5, 7 and 10 years the rate in each year is that of the **200 % declining-balance method** ($k=2/N$), with the first year's rate halved, switching to straight line over the remaining recovery period when that gives a larger charge. For the 15- and 20-year classes the declining-balance factor is 150 %.
>
> Charge in year $j$: $d_j=r_j\,C_0$, where $r_j$ is the tabulated rate; the book value after year $j$ is $C_j=C_0\left(1-\sum_{m=1}^{j}r_m\right)$.
>
> *(Blank & Tarquin, depreciation chapter; Sullivan, Wicks & Koelling, depreciation chapter)*

The rates can be computed rather than memorised. For $N=5$: year 1 is $\tfrac12(0.40)=20\,\%$; year 2 is $0.40(1-0.20)=32\,\%$; year 3 is $0.40(0.48)=19.2\,\%$; year 4 is $0.40(0.288)=11.52\,\%$, leaving $17.28\,\%$ of the cost. In year 5 the declining-balance charge would be $0.40(0.1728)=6.91\,\%$, but spreading the $17.28\,\%$ over the remaining 1.5 years gives $0.1728/1.5=11.52\,\%$, which is larger, so the schedule switches to straight line: $11.52\,\%$ in year 5 and the half-year remainder $5.76\,\%$ in year 6.

| Tax year | 3-year class (%) | 5-year class (%) | 7-year class (%) | 10-year class (%) |
|---|---|---|---|---|
| 1 | 33.333 | 20.000 | 14.286 | 10.000 |
| 2 | 44.444 | 32.000 | 24.490 | 18.000 |
| 3 | 14.815 | 19.200 | 17.493 | 14.400 |
| 4 | 7.407 | 11.520 | 12.495 | 11.520 |
| 5 |  | 11.520 | 8.925 | 9.216 |
| 6 |  | 5.760 | 8.925 | 7.373 |
| 7 |  |  | 8.925 | 6.554 |
| 8 |  |  | 4.462 | 6.554 |
| 9 |  |  |  | 6.554 |
| 10 |  |  |  | 6.554 |
| 11 |  |  |  | 3.277 |
| **Sum** | 100.000 | 100.000 | 100.000 | 100.000 |

*Table 2. MACRS half-year-convention rates, computed from the 200 % declining-balance rule with the switch to straight line.*[^macrs-rounding]

![[15.3-07-macrs-half-year.png|480]]
*Fig. 7. The half-year convention: a 5-year recovery period runs from mid-year 1 to mid-year 6 and touches six tax years; bars show the 5-year-class rates of Table 2. Blank & Tarquin, depreciation chapter.*

> [!tip] Quick fact
> - **No salvage value** in MACRS; the book value after the recovery period is zero, and the tax years number $N+1$.
> - **Board mapping:** a stem that says "MACRS" with a 5-year life uses the 5-year class; with a **10-year life** the review keys use the **10-year class** (10, 18, 14.4, 11.52, 9.22 %).

> [!example] Worked Example 8. MACRS charges and book values
> (a) A P500,000 machine in the 5-year class is depreciated by MACRS. Find the charge each year and the book value after year 3. (b) A machine with a first cost of P50,000 and a salvage value of P10,000 after 10 years is depreciated by MACRS with the 10-year class. Find the book value after 5 years.
>
> **Basis.** Rates from Table 2; salvage is ignored. Own board-style example built on *(Blank & Tarquin, depreciation chapter)*.
>
> **(a) Charges**
>
> | Year | Rate (%) | Charge (P) |
> |---|---|---|
> | 1 | 20.00 | 100,000 |
> | 2 | 32.00 | 160,000 |
> | 3 | 19.20 | 96,000 |
> | 4 | 11.52 | 57,600 |
> | 5 | 11.52 | 57,600 |
> | 6 | 5.76 | 28,800 |
>
> $C_3=500\,000\,(1-0.20-0.32-0.192)=500\,000(0.288)=\text{P}144\,000$
>
> **(b) 10-year class, 5 years**
>
> Rates to year 5: $10+18+14.4+11.52+9.216=63.136\,\%$
>
> $C_5=50\,000(1-0.63136)=50\,000(0.36864)=\text{P}18\,432$
>
> The salvage value of P10,000 plays no part. (The nearest listed option in the review set is P18,500.)
>
> > [!success] Answer
> > (a) **Charges P100,000, 160,000, 96,000, 57,600, 57,600, 28,800; $C_3=$ P144,000.** (b) **$C_5\approx$ P18,432.**

---

## 9. Comparing the methods

The same asset depreciated six ways makes the differences concrete. Take a machine with $C_0=\text{P}500\,000$, $C_L=\text{P}50\,000$ and $L=5$ years. Sinking fund uses 8 %; declining balance takes $k=1-(50/500)^{1/5}=0.3690$ from the salvage; DDB uses $k=0.40$ with the salvage floor; MACRS uses the 5-year class and ignores salvage.

| Method | Year 1 | Year 2 | Year 3 | Year 4 | Year 5 | Year 6 | Total (P) |
|---|---|---|---|---|---|---|---|
| SL | 90,000 | 90,000 | 90,000 | 90,000 | 90,000 | 0 | 450,000 |
| SF 8 % | 76,705 | 82,842 | 89,469 | 96,627 | 104,357 | 0 | 450,000 |
| DB (Matheson) | 184,521 | 116,425 | 73,459 | 46,350 | 29,245 | 0 | 450,000 |
| DDB | 200,000 | 120,000 | 72,000 | 43,200 | 14,800 | 0 | 450,000 |
| SYD | 150,000 | 120,000 | 90,000 | 60,000 | 30,000 | 0 | 450,000 |
| MACRS (5-year) | 100,000 | 160,000 | 96,000 | 57,600 | 57,600 | 28,800 | 500,000 |

*Table 3. Annual depreciation charges (P), P500,000 first cost, P50,000 salvage, 5-year life. The DDB charge in year 5 is cut back to $C_4-C_L=\text{P}14{,}800$; MACRS recovers P500,000 over six tax years. Book values at the end of year 4: P140,000 (SL), 154,357 (SF), 79,245 (DB), 64,800 (DDB), 80,000 (SYD), 86,400 (MACRS).*

![[15.3-08-book-value-comparison.png|520]]
*Fig. 8. Book-value curves for the schedules of Table 3 (MACRS reaches zero only after year 6). Sinking fund lies above straight line; DB, DDB, SYD and MACRS lie below it early on. Capote & Mandawe pp. 325-327; Blank & Tarquin, depreciation chapter.*

Two facts follow from the shape of the schedules:

- **Early book value:** at the end of year 1 the order is sinking fund $>$ straight line $>$ SYD $>$ DB $>$ DDB. MACRS, with its half-year first year, sits near straight line in year 1 and below it afterwards. The accelerated methods write the asset down faster.
- **Total depreciation** is the same, $C_0-C_L$, for every method except MACRS (which recovers $C_0$): the methods differ only in **timing**.

Timing matters because money has a time value. Table 5 gives the **depreciation recovery** (present worth of all depreciation) at 10 % with year-end charges, and its product with a 30 % tax rate, the present worth of the **tax saving** (Section 11.2).

| Method | PW of depreciation at 10 % (P) | PW of tax shield at $t=30\,\%$ (P) |
|---|---|---|
| SL | 341,171 | 102,351 |
| SF 8 % | 336,211 | 100,863 |
| DB (Matheson) | 368,973 | 110,692 |
| DDB | 373,782 | 112,135 |
| SYD | 362,764 | 108,829 |
| MACRS (5-year) | 386,630 | 115,989 |

*Table 5. Depreciation recovery and its tax effect, computed from Table 3.*

![[15.3-09-charges-and-pw-comparison.png|520]]
*Fig. 9. Left: annual charges by method. Right: present worth of each schedule at 10 %. Computed from Table 3.*

> [!tip] Quick fact
> - Same total, different timing: the method with more depreciation **early** has the larger present worth.
> - MACRS has the largest PW here partly because it recovers P500,000, not P450,000; it also front-loads the charges.
> - Sinking fund is the only method here with a present worth **below** straight line.


### 9.2 Depreciation as a replacement reserve

A replacement fund must grow to the cost of the **new** machine less the salvage of the old one, not to the old first cost; board problems add a price increase or an inflation rate.

> [!example] Worked Example 9. Replacement fund with a higher future price
> (a) A machine bought for P800,000 has a salvage value of P80,000 after 8 years. A new machine will cost 60 % more at that time. What yearly deposit into a fund paying 12 % accumulates the amount needed to buy it? (b) A machine costs P900,000 today and will have a scrap value of P90,000 in 6 years, both at current prices. Prices rise 4 % a year and money earns 8 %. What annual deposit replaces it with an identical machine?
>
> **Basis.** Deposits at year end; the old machine's salvage is applied to the new purchase. For (b) two conventions are shown: the scrap value also rises with prices, or it stays at its stated amount.[^scrap-inflation] Own board-style example.
>
> **(a) Price 60 % higher**
>
> Amount needed: $1.60(800\,000)-80\,000=1\,280\,000-80\,000=\text{P}1\,200\,000$
>
> $(A/F,12\%,8)=\dfrac{0.12}{1.12^8-1}=0.081303$
>
> $A=1\,200\,000(0.081303)=\text{P}97\,563.41$
>
> **(b) Inflation of 4 % a year**
>
> $(1.04)^6=1.265319$, $(A/F,8\%,6)=0.136315$
>
> Both rise: $(900\,000-90\,000)(1.265319)=\text{P}1\,024\,908.40$; $A=1\,024\,908.40(0.136315)=\text{P}139\,710.79$
>
> Scrap fixed: $900\,000(1.265319)-90\,000=\text{P}1\,048\,787.12$; $A=1\,048\,787.12(0.136315)=\text{P}142\,965.82$
>
> > [!success] Answer
> > (a) **P97,563.41 a year.** (b) **P139,710.79** if the scrap value is quoted at current prices and also inflates; **P142,965.82** if the scrap value is fixed in future pesos. Choose the convention the stem states.

---

## 10. Depletion

**Depletion** is the depreciation of a **natural resource** (a mine, quarry, oil or gas well, timber stand) as it is used up. The asset is consumed by production, so the charge follows output, as in the service-output method of Section 7.

> [!info] Depletion
> **Depletion** is the allowance for the exhaustion of a natural resource. It is computed by one of two methods.
>
> **Cost depletion.** The cost basis of the property is spread over the estimated recoverable units, and each year's charge is the unit rate times the units extracted (sold) in that year:
>
> $$\text{Cost depletion}=\frac{\text{basis}}{\text{estimated recoverable units}}\times\text{units produced in the year}$$
>
> The total cannot exceed the basis, and the unit rate is revised when the reserve estimate changes.
>
> **Percentage depletion** (a United States tax rule). The deduction is a **percentage of the gross income** from the property (for example 5 % for sand and gravel, 10 % for coal, 15 % for oil and gas), limited to **50 % of the taxable income before depletion**. It ignores the basis, so total deductions **can exceed the cost**. The taxpayer deducts the **larger** of the cost and percentage figures.
>
> *(Blank & Tarquin, depreciation and depletion chapter; rates and the 50 % limit not checked against the current code)*

> [!tip] Quick fact
> - **Cost depletion** is the unit-of-production formula; board problems on depletion use it almost exclusively.
> - The Philippine tax system allows cost depletion for oil and gas wells and mines *(PwC Worldwide Tax Summaries, Philippines, Corporate deductions)*; percentage depletion is a United States rule.
> - Cost depletion stops when the basis is used up; percentage depletion does not (Fig. 10).

![[15.3-10-depletion-cost-vs-percentage.png|480]]
*Fig. 10. Cumulative depletion deductions for the quarry of Example 10: cost depletion (P15 per tonne) stops at the P45 million basis; percentage depletion (15 % of P120 per tonne) continues past the estimated reserve. Blank & Tarquin, depreciation and depletion chapter.*

> [!example] Worked Example 10. Cost and percentage depletion
> A quarry is acquired and developed at a total cost of P45,000,000. Its recoverable reserve is estimated at 3,000,000 tonnes. Stone sells at P120 per tonne. (a) In a year in which 240,000 tonnes are produced and sold, find the cost depletion. (b) The percentage-depletion rate is 15 %; the taxable income before depletion is P6,000,000. Find the percentage depletion and the amount the owner deducts. (c) An oil well needs an investment of P30,000,000 to develop a reserve of 2,000,000 barrels; 400,000 barrels are produced in one year. Find the depletion charge.
>
> **Basis.** Cost depletion on units; percentage depletion with the 50 % limit. Own board-style example built on *(Blank & Tarquin, depreciation and depletion chapter)*.
>
> **(a) Cost depletion**
>
> Unit rate: $\dfrac{45\,000\,000}{3\,000\,000}=\text{P}15$ per tonne
>
> $15(240\,000)=\text{P}3\,600\,000$
>
> **(b) Percentage depletion, $TI=\text{P}6\,000\,000$**
>
> Gross income: $120(240\,000)=\text{P}28\,800\,000$
>
> $15\%$ of gross income: $0.15(28\,800\,000)=\text{P}4\,320\,000$
>
> Limit: $0.50(6\,000\,000)=\text{P}3\,000\,000$, so percentage depletion is **P3,000,000**.
>
> The larger of P3,600,000 and P3,000,000 is **P3,600,000** (cost depletion).
>
> **(c) Oil well**
>
> $\dfrac{30\,000\,000}{2\,000\,000}(400\,000)=15(400\,000)=\text{P}6\,000\,000$
>
> > [!success] Answer
> > (a) **P3,600,000.** (b) **Percentage P3,000,000 (limited); deduct P3,600,000 (cost).** (c) **P6,000,000.** With taxable income of P12,000,000 the limit would be P6,000,000, so the full P4,320,000 percentage figure would be deducted instead.

---

## 11. Income taxes and after-tax cash flow

Up to here depreciation was a bookkeeping charge. For a firm that pays income tax it has a cash effect: depreciation is **deducted before the tax is computed**, so it lowers the tax even though no money is paid for it. Every comparison in [[Evaluating Engineering Alternatives]] can be made **after tax** with the relations of this section.

### 11.1 Taxable income and after-tax cash flow

> [!info] Taxable income, tax and after-tax cash flow
> $$\text{BTCF}=GI-E\qquad TI=GI-E-D\ (-\text{depletion},-\text{interest})\qquad \text{Tax}=t\,(TI)$$
>
> $$\text{ATCF}=\text{BTCF}-\text{Tax}=\text{BTCF}-t\,(\text{BTCF}-D)$$
>
> $GI$ is gross income, $E$ is cash expenses (operation, maintenance, and any deductible cost other than depreciation), $D$ is the depreciation charge, $t$ is the tax rate as a decimal and $TI$ is **taxable income**. The **first cost** is a cash outflow at $t=0$; it is **not** deducted as an expense, only through depreciation. If $TI$ is **negative** the tax is negative (a saving), assuming the loss can be set against other income of the firm.
>
> *(Blank & Tarquin, after-tax chapter; Sullivan, Wicks & Koelling, income-tax chapter)*

![[15.3-11-atcf-structure.png|520]]
*Fig. 11. From gross income to after-tax cash flow. Depreciation enters the tax calculation but not the cash flow. Blank & Tarquin, after-tax chapter.*

> [!info] Tax rate
> A problem states $t$ and it is used as given. When two authorities tax the income and the lower-level tax is deductible by the higher, the **effective rate** is $t_e=t_s+(1-t_s)\,t_f$; for $t_s=8\%$ and $t_f=30\%$, $t_e=35.6\%$.
>
> In the Philippines the regular corporate income tax rate has been **25 %** since 1 July 2020 (RA 11534, CREATE), and **20 %** for domestic corporations with taxable income up to P5 million and total assets up to P100 million excluding land *(EY Global Tax News, 2021)*. These are context only; a stem's stated $t$ prevails.[^ph-tax]

> [!tip] Quick fact
> - **Depreciation is not a cash flow:** it enters $TI$ but not the cash flow. Each peso of depreciation saves $t$ pesos of tax.
> - Rough rule: $\text{MARR}_{\text{after}}\approx(1-t)\,\text{MARR}_{\text{before}}$.

### 11.2 The depreciation tax shield

The **depreciation tax shield** in year $j$ is $t\,d_j$. Its present worth, $\sum t\,d_j(P/F,i,j)$, is what the **"present worth of the after-tax depreciation recovery"** problems ask for. An accelerated schedule has the larger present worth (Table 5).

![[15.3-12-depreciation-tax-shield.png|520]]
*Fig. 12. Tax shield of Example 11: straight line over 20 years against the MACRS 7-year class, each as year-end cash flows. Blank & Tarquin, after-tax chapter.*

> [!example] Worked Example 11. Present worth of the depreciation tax shield
> A firm buys equipment for P1,200,000. Its tax rate is 35 % and its interest rate is 12 %. Find the present worth of the tax shield if the equipment is depreciated (a) by straight line over 20 years with zero salvage, (b) by the MACRS 7-year class.
>
> **Basis.** Year-end shield, no salvage value; MACRS rates from Table 2. Own board-style example built on *(Blank & Tarquin, after-tax chapter)*.
>
> **(a) Straight line**
>
> $d=1\,200\,000/20=\text{P}60\,000$ a year
>
> Shield: $t\,d=0.35(60\,000)=\text{P}21\,000$ a year
>
> $(P/A,12\%,20)=\dfrac{1-1.12^{-20}}{0.12}=7.469444$
>
> $PW=21\,000(7.469444)=\text{P}156\,858.32$
>
> **(b) MACRS 7-year**
>
> | Year $j$ | Rate (%) | Shield $0.35(1\,200\,000)r_j$ (P) | $(P/F,12\%,j)$ |
> |---|---|---|---|
> | 1 | 14.286 | 60,000.0 | 0.89286 |
> | 2 | 24.490 | 102,857.1 | 0.79719 |
> | 3 | 17.493 | 73,469.4 | 0.71178 |
> | 4 | 12.495 | 52,478.1 | 0.63552 |
> | 5 | 8.925 | 37,484.4 | 0.56743 |
> | 6 | 8.925 | 37,484.4 | 0.50663 |
> | 7 | 8.925 | 37,484.4 | 0.45235 |
> | 8 | 4.462 | 18,742.2 | 0.40388 |
>
> $PW=\sum \text{shield}_j(P/F,12\%,j)=\text{P}285\,999.46$
>
> > [!success] Answer
> > (a) **P156,858.** (b) **P285,999.** The MACRS schedule has the larger present worth by **P129,141** because the deductions come earlier.

### 11.3 Selling the asset: gain, loss and depreciation recapture

When an asset is sold for $SP$, the firm compares $SP$ with the **book value** $BV$ and the **first cost** $C_0$. There are three cases.

> [!info] Disposal of a depreciable asset
> | Case | Tax name | Amount |
> |---|---|---|
> | $SP<BV$ | **Loss** on disposal | $BV-SP$ (reduces tax) |
> | $BV<SP\le C_0$ | **Depreciation recapture** (taxed as ordinary income) | $SP-BV$ |
> | $SP>C_0$ | Recapture of **all** depreciation, plus **capital gain** | $C_0-BV$ and $SP-C_0$ |
>
> Recapture is taxed at the ordinary rate $t$. A **capital gain** is taxed at the rate $t_g$ the problem states, equal to $t$ unless the stem says otherwise. The tax effect of the sale is $t(SP-BV)$ in the first two cases (negative for a loss) and $t(C_0-BV)+t_g(SP-C_0)$ in the third.
>
> *(Blank & Tarquin, after-tax chapter; Sullivan, Wicks & Koelling, income-tax chapter)*

![[15.3-13-disposal-cases.png|480]]
*Fig. 13. The selling price $SP$ against the book value and first cost of Example 12. Blank & Tarquin, after-tax chapter.*

> [!example] Worked Example 12. Loss, recapture and capital gain on a sale
> A machine costing P800,000 is depreciated by straight line over 10 years to zero salvage and sold after 6 years. The ordinary tax rate is 30 %; assume a capital-gain rate of 15 % where one applies. Find the after-tax proceeds if it is sold for (a) P250,000, (b) P500,000, (c) P900,000.
>
> **Basis.** Own board-style example built on *(Blank & Tarquin, after-tax chapter)*.
>
> **Book value after 6 years**
>
> $D_6=6(80\,000)=\text{P}480\,000$; $BV=800\,000-480\,000=\text{P}320\,000$
>
> **(a) $SP=250\,000<BV$: loss**
>
> Loss $=320\,000-250\,000=\text{P}70\,000$; tax saving $=0.30(70\,000)=\text{P}21\,000$
>
> After-tax proceeds: $250\,000+21\,000=\text{P}271\,000$
>
> **(b) $BV<SP=500\,000\le C_0$: recapture**
>
> Recapture $=500\,000-320\,000=\text{P}180\,000$; tax $=0.30(180\,000)=\text{P}54\,000$
>
> After-tax proceeds: $500\,000-54\,000=\text{P}446\,000$
>
> **(c) $SP=900\,000>C_0$: recapture and capital gain**
>
> Recapture $=800\,000-320\,000=\text{P}480\,000$; tax $=0.30(480\,000)=\text{P}144\,000$
>
> Capital gain $=900\,000-800\,000=\text{P}100\,000$; tax $=0.15(100\,000)=\text{P}15\,000$
>
> After-tax proceeds: $900\,000-144\,000-15\,000=\text{P}741\,000$
>
> > [!success] Answer
> > (a) **P271,000** (loss, tax saving P21,000). (b) **P446,000** (recapture P180,000, tax P54,000). (c) **P741,000** (recapture P480,000, capital gain P100,000, taxes P159,000).

### 11.4 After-tax PW, AW and rate of return

An after-tax study uses the **after-tax cash flows** with the **after-tax MARR** and the ordinary factors of [[Time Value of Money, Interest and Cash Flow Equivalence]]:

- **After-tax PW** $=\sum_{j=0}^{N}\text{ATCF}_j(P/F,i,j)$ and **AW** $=\text{PW}\,(A/P,i,N)$, accepted when positive.
- **After-tax rate of return:** the rate $i^*$ at which the after-tax PW is zero (trial and interpolation), compared with the after-tax MARR.

The after-tax rate of return is **below** the before-tax rate, but by less than the factor $(1-t)$, because of the shield of Section 11.2.

> [!example] Worked Example 13. After-tax cash flow, PW, AW and rate of return
> A machine costs P1,500,000 and earns revenues of P650,000 a year against cash operating costs of P180,000 a year for 5 years. It is depreciated by MACRS (5-year class) and sold at the end of year 5 for P200,000. The tax rate is 30 % and the after-tax MARR is 10 %. Find (a) the depreciation charges and the book value at the sale, (b) the after-tax cash flows, (c) the after-tax PW and AW, (d) the before-tax and after-tax rates of return.
>
> **Basis.** Taxes paid at year end; a negative taxable income gives an equal tax saving; the sale produces recapture in year 5 and the 6th MACRS year is not reached. Own board-style example built on *(Blank & Tarquin, after-tax chapter)*.
>
> **(a) Depreciation and book value**
>
> Charges: $1\,500\,000\times(20,\,32,\,19.2,\,11.52,\,11.52)\%=300\,000,\ 480\,000,\ 288\,000,\ 172\,800,\ 172\,800$
>
> $C_5=1\,500\,000-1\,413\,600=\text{P}86\,400$ (the 5.76 % of year 6, which is never claimed)
>
> Recapture in year 5: $SP-C_5=200\,000-86\,400=\text{P}113\,600$
>
> **(b) Cash flows**
>
> Before-tax operating cash flow: $650\,000-180\,000=\text{P}470\,000$ a year.
>
> | Year | BTCF (P) | Depreciation (P) | Taxable income (P) | Tax at 30 % (P) | ATCF (P) |
> |---|---|---|---|---|---|
> | 0 | -1,500,000 | | | | -1,500,000 |
> | 1 | 470,000 | 300,000 | 170,000 | 51,000 | 419,000 |
> | 2 | 470,000 | 480,000 | -10,000 | -3,000 | 473,000 |
> | 3 | 470,000 | 288,000 | 182,000 | 54,600 | 415,400 |
> | 4 | 470,000 | 172,800 | 297,200 | 89,160 | 380,840 |
> | 5 | 670,000 | 172,800 | 410,800 | 123,240 | 546,760 |
>
> The year-5 BTCF includes the P200,000 sale; the taxable income includes the P113,600 recapture ($470\,000-172\,800+113\,600=410\,800$).
>
> **(c) PW and AW at 10 %**
>
> $PW=-1\,500\,000+419\,000(0.90909)+473\,000(0.82645)+415\,400(0.75131)+380\,840(0.68301)+546\,760(0.62092)$
>
> $PW=-1\,500\,000+380\,909+390\,909+312\,096+260\,119+339\,495=\text{P}183\,528$
>
> $(A/P,10\%,5)=0.263797$; $AW=183\,528(0.263797)=\text{P}48\,414$
>
> **(d) Rates of return**
>
> Before tax ($-1\,500\,000$, then $470\,000$ for 4 years and $670\,000$ in year 5), the PW is zero at **19.59 %**. After tax, the PW of P183,528 at 10 % falls to zero at **14.58 %**. The ratio $14.58/19.59=0.744$ exceeds $1-t=0.70$ because of the depreciation shield.
>
> > [!success] Answer
> > (a) Depreciation P300,000, 480,000, 288,000, 172,800, 172,800; **$C_5=$ P86,400**. (b) **ATCF: P419,000, 473,000, 415,400, 380,840, 546,760.** (c) **After-tax PW = P183,528; AW = P48,414 a year.** (d) **Before-tax ROR 19.59 %; after-tax ROR 14.58 %.** The machine is acceptable (positive PW; 14.58 % > 10 %).

![[15.3-14-atcf-cash-flow-diagram.png|480]]
*Fig. 14. Before-tax and after-tax cash-flow diagrams of Example 13 (thousand pesos). The after-tax inflows are lower in years 1, 3, 4 and 5 and higher in year 2, where depreciation exceeds BTCF.*

![[15.3-15-pw-vs-rate-after-tax.png|480]]
*Fig. 15. Present worth of Example 13 against the interest rate, before and after tax. The after-tax curve crosses zero at 14.58 %. Computed from the cash flows of Example 13.*

Depreciated instead by **straight line** ($d=\text{P}260{,}000$ a year, book value at the sale equal to the price of P200,000, so no recapture), the same machine has an after-tax PW of P167,034 and an after-tax rate of return of 14.03 %. MACRS is better by P16,494 of present worth because the same total tax is paid later.

> [!tip] Quick fact
> - **Order of work:** BTCF, depreciation, taxable income, tax, ATCF. In the sale year add $SP$ to the cash flow and the recapture, gain or loss to the taxable income.

---

## 12. Self-checks

> [!question]- 1. A machine costs P50,000 with a salvage value of P5,000 after 8 years. A student finds the DDB first-year charge as $2(50\,000-5\,000)/8$. What is wrong?
> > [!success]- Answer
> > DDB does **not** use the salvage in the rate. $d_1=2C_0/L=2(50\,000)/8=\text{P}12\,500$; the student's figure P11,250 is the SL charge doubled **on the depreciable amount**. The salvage matters only as the floor of the book value. (Matheson, with $k$ from the salvage, gives P12,505, a different method.)

> [!question]- 2. Why can the declining-balance method of Matheson never be used with a zero salvage value?
> > [!success]- Answer
> > $k=1-(C_L/C_0)^{1/L}$; with $C_L=0$ this is $k=1$, which writes off the whole cost in year 1. The book value falls toward zero without reaching it, so a positive salvage fixes the rate.

> [!question]- 3. After-tax rate of return is 14.58 % for a before-tax 19.59 % at $t=30\%$. Why is it not $0.70\times19.59=13.7\%$?
> > [!success]- Answer
> > The depreciation deduction is spread over the life while the tax is computed on income minus depreciation: the **depreciation tax shield** returns part of the first cost sooner. The factor $(1-t)$ would be exact only for income with no depreciation deduction.

> [!question]- 4. A 5-year-class MACRS asset costs P25,000 and has a salvage value of P6,000. Is the depreciation over the recovery period P19,000?
> > [!success]- Answer
> > No. MACRS ignores salvage: the total is the full P25,000 over six tax years, and the book value after year 3 is $25\,000(0.288)=\text{P}7\,200$.

> [!question]- 5. In a depletion problem the percentage figure is P4,320,000 but 50 % of taxable income before depletion is P3,000,000, and cost depletion is P3,600,000. What is deducted?
> > [!success]- Answer
> > The percentage deduction is capped at P3,000,000. The firm deducts the **larger** of the allowed percentage figure and the cost figure: **P3,600,000**.


---

## Board-Exam Solving Guide (Under 3 Minutes)

Recurring problem types, each with the shortest reliable route. Check every answer against its sanity line before choosing an option.

### Pattern 1. Straight line: charge, rate, accumulated depreciation, book value

- **Spot it:** "straight-line", "annual depreciation", "book value after $n$ years", "depreciation rate", "total depreciation in the first $n$ years".
- **3-Minute Steps:**
  1. $C_0=$ purchase price **+ freight + installation**; $C_L$ from the stem (a percentage is of $C_0$).
  2. $d=(C_0-C_L)/L$.
  3. $D_n=nd$; $C_n=C_0-nd$.
  4. Rate on first cost $=d/C_0$; on the depreciable amount $=1/L$.
  5. "Sold with no gain or loss": $SP=C_n$.
- **Traps and conventions:** **"depreciation rate" is $d/C_0$, not $1/L$** unless the stem says "of the depreciable amount"; the charge of any year is the same $d$; the book value "during" year $n$ is read as the end of that year.
- **Sanity check:** $C_n$ lies on the line from $C_0$ at age 0 to $C_L$ at age $L$; $C_{L}=C_L$.

### Pattern 2. Sinking-fund depreciation: charge, fund, book value

- **Spot it:** "sinking fund method", "money is worth $i$ %", "book value", "total depreciation after $n$ years".
- **3-Minute Steps:**
  1. $d=(C_0-C_L)(A/F,i,L)$.
  2. $D_n=d(F/A,i,n)$; $C_n=C_0-D_n$.
  3. Year-$n$ charge: $d(1+i)^{n-1}$.
  4. Rate $=d/C_0$.
  5. A "reverse" stem (book value after $n$ years equals that of straight line at P x a year): $C_n=C_0-nx$, then $d=(C_0-C_n)/(F/A,i,n)$.
- **Traps and conventions:** $(A/F)$ takes the **life**, $(F/A)$ the **age** $n$; a replacement fund (Pattern 8) is the same factor with a different target.
- **Sanity check:** $C_n$ is **above** the straight-line book value for $n<L$ at the same $C_0$ and $C_L$; $D_L=C_0-C_L$.

### Pattern 3. Declining balance, Matheson, constant percentage

- **Spot it:** "declining balance", "constant percentage", "fixed percentage", "Matheson", "depreciates X % of its value each year", "book value at the end of $n$ years" with a salvage value.
- **3-Minute Steps:**
  1. If the rate is **given**: $C_n=C_0(1-k)^n$; $d_n=kC_0(1-k)^{n-1}$; ignore salvage.
  2. If a **salvage** is given: $k=1-(C_L/C_0)^{1/L}$, or directly $C_n=C_0(C_L/C_0)^{n/L}$.
  3. Rate from two book values: $k=1-(C_m/C_0)^{1/m}$.
  4. $D_n=C_0-C_n$.
- **Traps and conventions:** the **charge of year $n$** has the exponent $n-1$, the **book value** has $n$; some stems measure $n/L$ in **output** (copies): use $q/T$; a rounded $k$ moves the fourth figure, so match the **nearest option**.
- **Sanity check:** $C_n$ lies **below** the straight-line book value in the early years, and the first-year charge $kC_0$ is the largest.

### Pattern 4. DDB and sum of the years' digits

- **Spot it:** "double declining balance", "$2/L$", "sum of the years digit", "SYD", "SOYD", "depreciation in the $n$th year".
- **3-Minute Steps:**
  1. DDB: $k=2/L$; $C_n=C_0(1-2/L)^n$; $d_n=(2/L)C_0(1-2/L)^{n-1}$; salvage only as the floor.
  2. SYD: digit sum $s=L(L+1)/2$; $d_n=\dfrac{L-n+1}{s}(C_0-C_L)$.
  3. SYD to date: $D_n=\dfrac{n(2L-n+1)}{L(L+1)}(C_0-C_L)$; $C_n=C_0-D_n$.
  4. Life from $D_2$: solve $2(2L-1)/[L(L+1)]=D_2/(C_0-C_L)$ and test integers.
- **Traps and conventions:** year 1 has the **largest** numerator $L$; $C_0$ includes installation; "book value during the first year" is $C_0-d_1$.
- **Sanity check:** SYD charges step down by a **constant amount**; the last is $(C_0-C_L)/s$.

### Pattern 5. MACRS, service output and working hours

- **Spot it:** "MACRS", "5-year class", "hours of operation", "units produced", "total output over its life".
- **3-Minute Steps:**
  1. MACRS: pick the **class** (5-year for a 5-year stem; **10-year class for a 10-year stem**); take the cumulative rates; $C_n=C_0(1-\sum r)$. **Ignore salvage.**
  2. Rates to remember: 5-year 20, 32, 19.2, 11.52, 11.52, 5.76; 10-year 10, 18, 14.4, 11.52, 9.22, 7.37, 6.55, 6.55, 6.55, 6.55, 3.28 (percent).
  3. Output method: unit rate $=(C_0-C_L)/T$; $d_n=(\text{unit rate})Q_n$. Hours: the same with $H$.
- **Traps and conventions:** MACRS **never subtracts salvage**; for service output the **years are irrelevant**.
- **Sanity check:** MACRS rates sum to 100 %; the book value after the last year of output is $C_L$.

### Pattern 6. Depletion

- **Spot it:** "oil well", "mine", "barrels", "tonnes of ore", "depletion charge".
- **3-Minute Steps:**
  1. Unit rate $=\text{basis}/\text{estimated reserve}$.
  2. Charge $=\text{unit rate}\times\text{output of the year}$.
  3. Percentage depletion only when the stem gives a percentage: $\min(\text{rate}\times GI,\ 0.5\,TI)$; deduct the larger of cost and percentage.
- **Traps and conventions:** the basis includes the **development cost**; percentage depletion is a **United States** rule, so a Philippine stem normally means **cost depletion**.
- **Sanity check:** charge $=$ basis $\times$ (fraction of the reserve produced).

### Pattern 7. Depreciation tax shield, tax on a sale and after-tax cash flow

- **Spot it:** "after-tax", "tax rate", "present worth of the depreciation tax shield (or after-tax depreciation recovery)", "recaptured depreciation", "capital gain".
- **3-Minute Steps:**
  1. Tax shield per year: $t\,d_j$. **Straight line, $L$ years:** $PW=t\dfrac{C_0}{L}(P/A,i,L)$.
  2. ATCF: $\text{BTCF}-t(\text{BTCF}-D)=(1-t)\text{BTCF}+tD$.
  3. At sale: $BV=C_0-D$; $SP<BV$: loss $BV-SP$; $BV<SP\le C_0$: recapture $SP-BV$; $SP>C_0$: recapture $C_0-BV$ plus gain $SP-C_0$.
  4. After-tax PW at the **after-tax MARR**; AW $=PW(A/P,i,N)$; ROR: the rate at which PW $=0$.
- **Traps and conventions:** the first cost is not an expense; depreciation is **non-cash**; a negative taxable income gives a tax **saving**.
- **Sanity check:** the total shield $=t(C_0-C_L)$ whichever method is used; an accelerated method has the **larger PW**; the after-tax ROR lies between $(1-t)\times$ before-tax ROR and the before-tax ROR.

### Pattern 8. Replacement fund with a higher future price

- **Spot it:** "set aside each year to replace", "new machine will cost $x$ % more", "inflation", "identical replacement".
- **3-Minute Steps:**
  1. Amount needed $=$ future price of the new machine $-$ salvage of the old.
  2. Future price: $C_0(1+f)^n$, or $(1+x)C_0$ for a stated increase.
  3. Deposit $=$ amount $\times(A/F,i,n)$.
- **Traps and conventions:** a salvage "at current prices" may or may not be inflated: match the **options**;[^scrap-inflation] the deposit uses the fund rate, not the inflation rate.
- **Sanity check:** the deposit exceeds the no-inflation deposit by about the factor $(1+f)^n$ on the cost part.

---

## Appendix A. Formula sheet

**Notation.** $C_0$ first cost (basis), $C_L$ salvage value, $L$ (or $N$) life in years, $n$ age in years, $d_n$ charge in year $n$, $D_n$ accumulated depreciation, $C_n$ book value, $i$ interest rate, $k$ rate of declining-balance depreciation, $t$ tax rate. Factors $(A/F,i,n)$ and $(F/A,i,n)$ are those of [[Time Value of Money, Interest and Cash Flow Equivalence]].

**A.1 General and straight line** *(Capote & Mandawe p. 325)*

| Quantity | Relation |
|---|---|
| Book value; charge | $C_n=C_0-D_n$; $d_n=D_n-D_{n-1}$ |
| Straight-line charge | $d=(C_0-C_L)/L$; $D_n=nd$; rate $d/C_0$ |

**A.2 Sinking fund** *(Capote & Mandawe p. 325)*

| Quantity | Relation |
|---|---|
| Annual deposit | $d=(C_0-C_L)\dfrac{i}{(1+i)^L-1}$ |
| To date | $D_n=d\dfrac{(1+i)^n-1}{i}$ |
| Charge in year $n$ | $d(1+i)^{n-1}$ |

**A.3 Declining balance (Matheson)** *(Capote & Mandawe pp. 325-326)*

| Quantity | Relation |
|---|---|
| Charge in year $n$ | $d_n=kC_0(1-k)^{n-1}$ |
| Book value | $C_n=C_0(1-k)^n$ |
| To date | $D_n=C_0-C_n$ |
| Rate from salvage | $k=1-(C_L/C_0)^{1/L}$ |
| Book value from salvage | $C_n=C_0(C_L/C_0)^{n/L}$ |

**A.4 Double declining balance** *(Capote & Mandawe p. 326)*

| Quantity | Relation |
|---|---|
| Rate | $k=2/L$ |
| Charge in year $n$ | $d_n=\dfrac{2C_0}{L}\left(1-\dfrac2L\right)^{n-1}$ |
| Book value | $C_n=C_0\left(1-\dfrac2L\right)^n$ |
| Switch to SL | when $\dfrac{C_{n-1}-C_L}{L-n+1}\ge\dfrac{2}{L}C_{n-1}$ |
| Floor | $C_n\ge C_L$ |

**A.5 Sum of the years' digits** *(Capote & Mandawe p. 327)*

| Quantity | Relation |
|---|---|
| Sum of digits | $s=L(L+1)/2$ |
| Charge in year $n$ | $d_n=\dfrac{L-n+1}{s}(C_0-C_L)$ |
| To date | $D_n=\dfrac{n(2L-n+1)}{L(L+1)}(C_0-C_L)$ |

**A.6 Service output and working hours** *(Capote & Mandawe p. 328)*

| Quantity | Relation |
|---|---|
| By output | $d_n=\dfrac{Q_n}{T}(C_0-C_L)$ |
| By hours | $d_n=\dfrac{H_n}{H}(C_0-C_L)$ |

**A.7 MACRS** *(Blank & Tarquin, depreciation chapter)*

| Quantity | Relation |
|---|---|
| Charge in year $j$ | $d_j=r_jC_0$ (salvage ignored) |
| Book value | $C_j=C_0(1-\sum_{m\le j}r_m)$ |
| 5-year class (%) | 20, 32, 19.2, 11.52, 11.52, 5.76 |
| 10-year class (%) | 10, 18, 14.4, 11.52, 9.22, 7.37, 6.55, 6.55, 6.55, 6.55, 3.28 |

**A.8 Depletion** *(Blank & Tarquin, depreciation and depletion chapter)*

| Quantity | Relation |
|---|---|
| Cost depletion | $\dfrac{\text{basis}}{\text{reserve}}\times\text{output}$ |
| Percentage depletion | $\min(\text{rate}\cdot GI,\ 0.5\,TI_{\text{before depletion}})$ |

**A.9 Taxes and after-tax cash flow** *(Blank & Tarquin, after-tax chapter)*

| Quantity | Relation |
|---|---|
| Taxable income | $TI=GI-E-D$ |
| Tax | $t\cdot TI$ |
| After-tax cash flow | $\text{ATCF}=\text{BTCF}-t(\text{BTCF}-D)$ |
| Depreciation tax shield | $t\,d_j$ |
| Effective rate | $t_e=t_s+(1-t_s)t_f$ |
| Loss on sale | $BV-SP$ when $SP<BV$ |
| Recapture | $SP-BV$ when $BV<SP\le C_0$ |
| Capital gain | $SP-C_0$ when $SP>C_0$ |
| After-tax AW | $\text{PW}_{\text{after tax}}(A/P,i,N)$ |

---

## Appendix B. Board traps

1. **First cost includes freight and installation.** Salvage given as a percentage is a percentage of that total.
2. **"Rate of depreciation":** straight line and sinking fund $d/C_0$; declining balance $k$.
3. **Book value "during" year $n$** is read as the end of year $n$ in the review keys; the start-of-year value differs by one charge.
4. **Matheson and DDB are different.** Matheson takes $k$ from the salvage; DDB uses $2/L$ and the salvage is only a floor.
5. **Declining balance cannot have zero salvage.**
6. **Exponent:** charge $n-1$, book value $n$.
7. **Sinking fund:** $(A/F)$ for the deposit, $(F/A)$ with the **age** for the accumulated depreciation; the charge itself grows as $(1+i)^{n-1}$.
8. **SYD numerator is the reversed digit**; digit sum $L(L+1)/2$; installation counts in $C_0$.
9. **MACRS ignores salvage; the class is the property class**, and the board maps a 10-year stem to the 10-year class (P50,000 machine: P18,432, with P18,500 the nearest option).
10. **MACRS:** $N+1$ tax years; published tables round differently in the third digit.[^macrs-rounding]
11. **Service output:** years do not enter; use $Q_n/T$.
12. **Depletion:** percentage depletion is a United States rule with the 50 % limit.
13. **Depreciation is non-cash;** the first cost is not an expense.
14. **Recapture vs capital gain:** a sale below the first cost produces **recapture** (or a loss); only the excess over $C_0$ is a capital gain.
15. **Scrap value in replacement funds:** inflated with the machine or stated in future pesos; the stem must show which.[^scrap-inflation]

---

## Appendix C. Source index

**Table 1. Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 12 (PDF pages of the staged copy; printed book pages in brackets).**

| PDF page | Content | Used in |
|---|---|---|
| 174 [325-326] | Depreciation: straight line, sinking fund, declining balance (Matheson), double declining balance | Sections 1 to 5, Appendix A.1 to A.4 |
| 175 [327-328] | Sum of the years' digits, service output, working hours; start of bonds | Sections 6 and 7, Appendix A.5 to A.6 (bonds: [[Financial Accounting and Capital Financing]]) |
| 176 to 178 [329-334] | Bonds; economic-study methods; rate-of-return example, then present- and future-worth methods | Example 3 and its footnote; remaining methods in [[Evaluating Engineering Alternatives]]; bonds in [[Financial Accounting and Capital Financing]] |
| 179 [335-336] | Break-even, benefit-cost ratio | Not used here ([[Replacement, Breakeven and Risk]]) |

**Table 2. Standard engineering-economy texts (chapter-level references; page numbers were not checked and chapter numbers may differ by edition).**

| Text | Chapters used | Used in |
|---|---|---|
| Blank & Tarquin, *Engineering Economy* | Depreciation and depletion chapter; after-tax chapter | Sections 1, 4, 5, 8 to 11 |
| Sullivan, Wicks & Koelling, *Engineering Economy* | Depreciation and income-tax chapters | Sections 8, 10, 11 |
| Sta. Maria, *Engineering Economy* | Depreciation chapter (Philippine usage) | Sections 2 to 7 (concept level) |

**Table 3. Online references for Philippine tax context (consulted 2026-11-30).**

| Source | Used for | Used in |
|---|---|---|
| PwC Worldwide Tax Summaries, Philippines, Corporate deductions (taxsummaries.pwc.com) | Cost depletion available for mines and oil and gas wells | Section 10 |
| EY Global Tax News, 31 March 2021, on RA 11534 (globaltaxnews.ey.com) | 25 % regular and 20 % small-corporation income tax rates from 1 July 2020 | Section 11.1 |

[^mandawe-pw]: The book works the same investment by the present-worth method on PDF p. 177-178 [332]. It prints the present worth of the inflows as P506,370. Recomputed: $185\,400(P/A,25\%,5)+27\,000(P/F,25\%,5)=185\,400(2.689280)+27\,000(0.327680)=498\,593+8\,847=\text{P}507\,440$, about 0.2 % above the printed figure. The outflow side, P516,880, and the future-worth values (P1,548,580 and P1,577,390) are correct to rounding, and the conclusion (outflows exceed inflows, not justified) is unchanged. *(Capote & Mandawe pp. 331-333)*
[^macrs-rounding]: Table 2 gives the unrounded rates. Published tables round to two decimals and adjust a digit so each column sums to 100: they print 44.45 and 7.41 for the 3-year class (computed 44.444 and 7.407) and 8.93, 8.92, 8.93 for years 5 to 7 of the 7-year class (computed 8.925). The effect on a book value is a few pesos; the published tables were not checked in this pack. *(Blank & Tarquin, depreciation chapter)*
[^scrap-inflation]: Replacement problems treat the scrap value in two ways: inflated with the machine, $(C_0-C_L)(1+f)^n$, or fixed at its stated amount while only the first cost inflates. Example 9(b) gives both; the options show which is meant.
[^ph-tax]: Rates and thresholds were read from the secondary sources in Table 3, not from the statute. The list of depreciation methods the Philippine tax code allows was not checked in this pack, so no statute is quoted for Sections 2 to 7.
