---
type: reading-pack
area: Mathematics, Engineering Economics and Basic Engineering Sciences
subject: Engineering Economics
semester: 3rd Year - 1st Semester
topic: "Engineering economy: costs & decisions"
subtopic:
  - Present worth, annual worth & B/C ratio
  - Rate of return (ROR / IRR) & MARR
  - Payback Period (simple and discounted)
  - Single-Project & Mutually Exclusive Comparisons
concepts:
  - MARR, mutually exclusive alternatives, study period
  - Present, future and annual worth; EUAC and capital recovery
  - Unequal lives by LCM and study period; capitalized cost
  - Rate of return, multiple roots, ERR and MIRR, incremental ROR
  - Simple and discounted payback
  - Conventional, modified and incremental B/C, disbenefits
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 12 Engineering Economics, basic methods, selection of alternatives and benefit-cost sections (book pp. 329-336; PDF pp. 176-179)"
  - "Blank & Tarquin, Engineering Economy, Ch. 5 to 9 (chapters only)"
  - "Sullivan, Wicks & Koelling, Engineering Economy, Ch. 5 and 6 (chapters only)"
  - "Sta. Maria, Engineering Economy (Philippine usage; chapter-level reference)"
status: unread
board-subject: MESL
tags:
  - Engineering-economics
  - Rate-of-return
  - Benefit-cost
needs:
  - "[[Time Value of Money, Interest and Cash Flow Equivalence]]"
---

# Evaluating Engineering Alternatives

> [!abstract] Overview
> - **Section 1:** MARR, types of alternatives, the selection rule of each method.
> - **Sections 2 to 4:** present worth (equal and unequal lives, study period) and future worth.
> - **Sections 5 and 6:** annual worth, EUAC, capital recovery with salvage, capitalized cost.
> - **Sections 7 to 9:** rate of return by interpolation and root finding, multiple roots, ERR and MIRR, incremental ROR.
> - **Sections 10 and 11:** simple and discounted payback; conventional, modified and incremental B/C with disbenefits.
> - **Worked examples:** twenty-four in board format (pesos), two on Mandawe's own investment problem and one on his benefit-cost layout. The Solving Guide and Appendices A to C close the pack.

**Sources.** The paged source is Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 12, the sections on basic methods, selection of alternatives and benefit-cost ratio, book pp. 329 to 336 (PDF pp. 176 to 179), cited *(Capote & Mandawe p. n)*. Incremental analysis, ERR, multiple roots, discounted payback, modified B/C and disbenefits come from standard texts (Blank and Tarquin; Sullivan, Wicks and Koelling; Sta. Maria), cited by chapter only. Worked examples are board-style problems on the relations of their section; the Mandawe example keeps its data and is re-solved.

**How to read this pack.** Sections 2 to 6 turn every alternative into one number on one date (PW, FW or AW). Sections 7 to 9 ask what rate a project earns, and show why that rate alone cannot rank mutually exclusive alternatives. Sections 10 and 11 cover payback and public works. Each section gives the rule, the reason, then examples with every step on its own line.

**Assumed background.** The factor symbols $(P/F,i,n)$ to $(A/G,i,n)$, cash-flow diagrams and equivalence from [[Time Value of Money, Interest and Cash Flow Equivalence]] (notation in its Section 2 and capitalized cost in its Section 10). Depreciation and taxes are in [[Depreciation, Depletion and Taxes]]; replacement, breakeven and risk are in [[Replacement, Breakeven and Risk]]; the cost of capital behind MARR is in [[Financial Accounting and Capital Financing]].

---

## 1. Framework for comparing alternatives

An **economic study** converts the cash flows of each alternative to a common measure and applies a stated decision rule. Four inputs fix the problem before any factor is used: the **cash-flow estimates**, the **service period** over which the alternatives are compared, the **minimum attractive rate of return**, and the **relationship between the alternatives** *(Blank & Tarquin Ch. 5; Sullivan et al. Ch. 5)*.

> [!info] Minimum attractive rate of return (MARR)
> The **minimum attractive rate of return** is the lowest return an organization will accept on a proposed investment. It is the rate $i$ used in every PW, FW and AW calculation, and the benchmark against which a rate of return is judged.
>
> It is frequently a **policy decision of management**, set from the cost of capital, risk and the returns available elsewhere. The discount rate and the "rate of return on money" in a problem statement play this role.
>
> *(Blank & Tarquin Ch. 1 and 5; Sullivan et al. Ch. 5)*

### 1.1 Types of alternatives

> [!info] Mutually exclusive, independent and do-nothing
> **Mutually exclusive** alternatives rule each other out (two machines for one job); **independent** projects are each judged against the MARR; **do nothing** is always an implicit alternative that a project must beat. A **revenue alternative** has income and cost; a **cost alternative** has only costs, and the lower equivalent cost wins.
>
> *(Blank & Tarquin Ch. 5; Sullivan et al. Ch. 5)*

### 1.2 Selection rule of each method

| Method | Measure | Single project accepted when | Mutually exclusive, choose |
|---|---|---|---|
| Present worth (PW) | Net PW at MARR | $PW\ge 0$ | largest PW; for costs, smallest PW of cost |
| Future worth (FW) | Net FW at MARR | $FW\ge 0$ | largest FW; for costs, smallest |
| Annual worth (AW, EUAC) | Net AW at MARR | $AW\ge 0$ | largest AW; for costs, smallest EUAC |
| Rate of return (ROR, IRR) | $i^*$ with $PW=0$ | $i^*\ge \text{MARR}$ | **incremental** ROR, not the largest $i^*$ |
| Benefit-cost (B/C) | benefits over costs | $B/C\ge 1$ | **incremental** B/C |
| Payback | years to recover cost | $n_p\le$ limit | screening only |

*Table 1. Decision rules. Capote & Mandawe pp. 329-336; Blank & Tarquin Ch. 5 to 9.*

![[15.2-01-method-map.png|560]]
*Fig. 1. Which method applies: lives, private or public, and where payback sits. Capote & Mandawe pp. 329-336.*

> [!tip] Quick fact
> - PW, FW and AW **always agree** on accept or reject and on ranking, because $FW=PW\,(F/P,i,n)$ and $AW=PW\,(A/P,i,n)$ multiply every alternative by the **same positive** factor, provided the alternatives are compared over the **same service period**.
> - Comparing PWs over **different time periods** is invalid (Sections 3 and 5). Two investments with equal PW and unequal lives have **different** equivalent uniform annual cash flows.

---

## 2. Present worth method

The **present worth** of an alternative is the sum of its cash flows moved to time $0$ at the MARR.

> [!info] Present worth
> $$PW=\sum_{t=0}^{n}\frac{C_t}{(1+i)^t}$$
>
> With revenues positive and costs negative, a **single project is acceptable if $PW\ge 0$ at the MARR**. For a series of equal flows, use $(P/A,i,n)$; for a salvage value $S$ at the end, $S\,(P/F,i,n)$. For cost alternatives, the one with the **smaller PW of costs** is chosen.
>
> Units: pesos at time $0$.
>
> *(Capote & Mandawe pp. 330-332; Blank & Tarquin Ch. 5)*

Mandawe states the test as two separate totals, the PW of the inflows and the PW of the outflows, and accepts the investment when the inflows are larger. The two statements are the same test.

> [!example] Worked Example 1. Present worth of a revenue project
> An investment of P270,000 can be made in a project that will produce a uniform annual revenue of P185,400 for 5 years and then have a salvage value of 10 % of the investment. Out-of-pocket costs for operation and maintenance will be P81,000 per year. Taxes and insurance will be 4 % of the first cost per year. The company expects capital to earn not less than 25 % before income taxes. Is this a desirable investment? *(Capote & Mandawe pp. 330-332)*
>
> **Basis.** $i=25\%$, $n=5$. The re-solution uses exact factors; the printed inflow total is footnoted.[^mandawe-pw]
>
> **Annual outflow and salvage**
>
> $S=0.10(270\,000)=27\,000$
>
> $\text{O\&M}+\text{taxes}=81\,000+0.04(270\,000)=81\,000+10\,800=91\,800$
>
> **Factors**
>
> $(P/A,25\%,5)=\dfrac{1-(1.25)^{-5}}{0.25}=2.68928$
>
> $(P/F,25\%,5)=(1.25)^{-5}=0.32768$
>
> **PW of the inflows**
>
> $PW_{\text{in}}=185\,400(2.68928)+27\,000(0.32768)=498\,592.51+8\,847.36=507\,439.87$
>
> **PW of the outflows**
>
> $PW_{\text{out}}=270\,000+91\,800(2.68928)=270\,000+246\,875.90=516\,875.90$
>
> **Net present worth**
>
> $NPW=507\,439.87-516\,875.90=-9\,436.03$
>
> > [!success] Answer
> > **PW of inflows P507,440 is less than PW of outflows P516,876 (net PW = -P9,436 at 25 %). The investment is not justified.**

![[15.2-02-mandawe-pw.png|520]]
*Fig. 2. Cash-flow diagrams of Example 1: inflows (top) and outflows (bottom). Capote & Mandawe pp. 331-332.*

For **equal lives** there is nothing more to do: compute each PW at the MARR over the common life and compare.

> [!example] Worked Example 2. Three ways to pay for equipment
> Plant maintenance equipment can be bought under three plans, all over 20 years, with the discount rate 11 %. **Plan A:** P50,000 down and P25,115.12 a year. **Plan B:** nothing down and P32,649.66 a year. **Plan C:** P100,000 down and P21,975.74 a year. Which is the least expensive?
>
> **Basis.** Own board-style example on *(Capote & Mandawe pp. 330-332)*; end-of-year payments, $i=11\%$, $n=20$, equal lives.
>
> **Factor**
>
> $(P/A,11\%,20)=\dfrac{1-(1.11)^{-20}}{0.11}=7.96333$
>
> **PW of each plan**
>
> $PW_A=50\,000+25\,115.12(7.96333)=50\,000+200\,000=250\,000$
>
> $PW_B=32\,649.66(7.96333)=260\,000$
>
> $PW_C=100\,000+21\,975.74(7.96333)=100\,000+175\,000=275\,000$
>
> > [!success] Answer
> > **Plan A (PW of cost P250,000) is the cheapest.** (If Plan B asked P30,138.15 a year, its PW would be P240,000 and B would win.)

![[15.2-03-plan-cash-flows.png|520]]
*Fig. 3. The three payment plans of Example 2, each equal in present worth to the figure shown at 11 %.*

---

## 3. Alternatives with unequal lives

A PW comparison is valid only when the alternatives **provide service for the same period**. Two repairs are used: put both on a **common service period**, or compare **annual equivalents**, which divide by each alternative's own life *(Blank & Tarquin Ch. 6; Sullivan et al. Ch. 5)*.

> [!info] Repeatability assumption
> The **repeatability assumption** states that the service is needed over a long period and that each alternative, at the end of its life, is replaced by an identical one with the **same cash flows**. Under it, the comparison period is the **least common multiple (LCM)** of the lives, and the annual worth of one life cycle equals the annual worth over any number of cycles.
>
> When the problem fixes a shorter service period (a project of known duration, a **study period**), the repeatability assumption is dropped and the alternatives are cut off at the study period with an estimated market value.
>
> *(Blank & Tarquin Ch. 6; Sullivan et al. Ch. 5)*

### 3.1 Least common multiple of the lives

Procedure: find the LCM of the lives; repeat each alternative, with **every replacement purchase** and salvage, to the LCM; compare the PWs of cost.

> [!example] Worked Example 3. Brick or wood over 20 years
> A structure can be finished in brick, life 20 years, first cost P1,800, maintenance P5 a year, or in wood, life 10 years, first cost P850, maintenance P30 a year. Interest is 7 %. Which is the better choice over 20 years?
>
> **Basis.** Own board-style example on *(Capote & Mandawe pp. 333-334, selection of alternatives)*. LCM of 20 and 10 is 20 years; the wood is renewed once, at year 10, with no salvage value.
>
> **Factors at 7 %**
>
> $(P/A,7\%,20)=10.59401$, $(P/A,7\%,10)=7.02358$, $(P/F,7\%,10)=0.50835$
>
> **PW of cost, brick**
>
> $PW_{\text{brick}}=1\,800+5(10.59401)=1\,800+52.97=1\,852.97$
>
> **PW of cost, wood** (first cost, renewal at year 10, maintenance for 20 years)
>
> $PW_{\text{wood}}=850+850(0.50835)+30(10.59401)=850+432.10+317.82=1\,599.92$
>
> **Check by annual cost**
>
> $AW_{\text{brick}}=1\,800(0.094393)+5=174.91$; $AW_{\text{wood}}=850(0.142378)+30=151.02$
>
> > [!success] Answer
> > **Wood is cheaper: PW of cost P1,599.92 against P1,852.97 for brick (annual cost P151.02 against P174.91).**

![[15.2-04-lcm-replacement.png|520]]
*Fig. 4. Replacement chains of Example 3 over the 20-year LCM (arrows not to scale). Capote & Mandawe pp. 333-334.*

> [!warning] Common slip
> Using $850+30(P/A,7\%,10)=1\,060.71$ for wood against $1\,852.97$ for brick is wrong: the wood would serve 10 years and the brick 20.

### 3.2 Annual worth avoids the LCM

When the lives are 7 and 13 the LCM is 91 years. The annual worth of **one** life cycle equals the annual worth over the whole LCM, so one cycle of each is enough. This is why annual cost is the method "most suited" to alternatives of different lives *(Blank & Tarquin Ch. 6)*.

> [!example] Worked Example 4. Two machines of 7 and 13 years
> An industrial firm compares two machines at a MARR of 8 %. **Machine X:** first cost P6,000, life 7 years, no salvage, maintenance P150 a year. **Machine Y:** first cost P12,000, life 13 years, salvage P4,000, maintenance P175 a year. Which machine is cheaper?
>
> **Basis.** Own board-style example on *(Capote & Mandawe pp. 333-334)*. Repeatability assumed. LCM $=7\times13=91$ years.
>
> **Factors at 8 %**
>
> $(A/P,8\%,7)=0.192072$, $(A/P,8\%,13)=0.126522$, $(A/F,8\%,13)=0.046522$
>
> **EUAC of X**
>
> $EUAC_X=6\,000(0.192072)+150=1\,152.43+150=1\,302.43$
>
> **EUAC of Y** (capital recovery with salvage, then maintenance)
>
> $EUAC_Y=12\,000(0.126522)-4\,000(0.046522)+175=1\,518.26-186.09+175=1\,507.17$
>
> **Check over the LCM:** $(P/A,8\%,91)=12.48864$, so $PW_X=1\,302.43(12.48864)=16\,265.64$ and $PW_Y=1\,507.17(12.48864)=18\,822.56$.
>
> > [!success] Answer
> > **Machine X: EUAC P1,302.43 against P1,507.17 for Y.** The 91-year PW ranks them the same way.

### 3.3 Study period

> [!info] Study period
> A **study period** is a fixed planning horizon shorter than the lives of the alternatives. Each alternative is evaluated over the study period only; what remains of it at the end is credited as an estimated **market value** (a cash inflow at the end of the study period). Replacements are not assumed.
>
> *(Blank & Tarquin Ch. 6; Sullivan et al. Ch. 5)*

> [!example] Worked Example 5. The same machines over a 5-year study period
> The two machines of Example 4 are needed for only 5 years. At the end of year 5 the market value of Machine X is P1,500 and that of Machine Y is P7,500. All other data are as before; MARR 8 %. Which machine is cheaper over the 5 years?
>
> **Basis.** Own board-style example built on the relations of Example 4; the market values are given data. $(P/A,8\%,5)=3.99271$, $(P/F,8\%,5)=0.68058$.
>
> **PW of cost, X**
>
> $PW_X=6\,000+150(3.99271)-1\,500(0.68058)=6\,000+598.91-1\,020.87=5\,578.03$
>
> **PW of cost, Y**
>
> $PW_Y=12\,000+175(3.99271)-7\,500(0.68058)=12\,000+698.72-5\,104.37=7\,594.35$
>
> > [!success] Answer
> > **Machine X again: PW of cost P5,578.03 against P7,594.35.**

![[15.2-05-study-period.png|520]]
*Fig. 5. Cash flows of Example 5 over the 5-year study period, market values at year 5. Own example after Blank & Tarquin Ch. 6.*

> [!tip] Quick fact
> **Equal lives:** PW directly. **Short LCM (20 and 10):** PW over the LCM with every replacement shown. **Long LCM (7 and 13):** annual cost. **Fixed horizon:** study period with market values. An "afford to pay" question sets the two **annual costs equal** (Example 6).

> [!example] Worked Example 6. How much can be paid for the longer-lived truck
> A truck costing P5,000 has a life of 2 years and a final salvage value of P800. How much could the corporation afford to pay for another truck of the same service, life 3 years and final salvage value P1,000? Money is worth 4 %.
>
> **Basis.** Repeatability assumed; the break-even price equates the annual costs. $(A/P,4\%,2)=0.530196$, $(A/F,4\%,2)=0.490196$, $(A/P,4\%,3)=0.360349$, $(A/F,4\%,3)=0.320349$.
>
> $AC_1=5\,000(0.530196)-800(0.490196)=2\,258.82$
>
> $AC_2=P(0.360349)-1\,000(0.320349)$; equating, $P=\dfrac{2\,258.82+320.35}{0.360349}=7\,157.44$
>
> > [!success] Answer
> > **About P7,157.** Any price below this makes the 3-year truck the cheaper choice.[^truck-key]

---

## 4. Future worth method

The **future worth** of an alternative is the sum of its cash flows moved to the end of the study period, usually the end of the last year, at the MARR. Mandawe lists it as the fourth basic method: the alternative whose future worth of cash **inflow** exceeds the future worth of cash **outflow** is chosen *(Capote & Mandawe pp. 333, 335)*.

> [!info] Future worth
> $$FW=\sum_{t=0}^{n}C_t(1+i)^{n-t}=PW\,(F/P,i,n)$$
>
> Uniform flows use $(F/A,i,n)$, a first cost $P$ is carried forward by $(F/P,i,n)$, and a salvage value at the end is added as it stands. The decision rule is the same as for PW: $FW\ge 0$ for a single project, largest FW among revenue alternatives, smallest FW of cost among cost alternatives.
>
> Units: pesos at time $n$.
>
> *(Capote & Mandawe pp. 332-333; Blank & Tarquin Ch. 5)*

FW is the natural measure when the question is how much will be accumulated by the end of the period. It never changes a PW decision.

> [!example] Worked Example 7. Future worth of Mandawe's investment
> Repeat Example 1 by the future worth method at 25 %. *(Capote & Mandawe pp. 332-333)*
>
> **Basis.** The data of Example 1. $(F/A,25\%,5)=\dfrac{(1.25)^5-1}{0.25}=8.20703$, $(F/P,25\%,5)=3.05176$.
>
> **FW of the inflows**
>
> $FW_{\text{in}}=185\,400(8.20703)+27\,000=1\,521\,583.59+27\,000=1\,548\,583.59$
>
> **FW of the outflows**
>
> $FW_{\text{out}}=91\,800(8.20703)+270\,000(3.05176)=753\,405.47+823\,974.61=1\,577\,380.08$
>
> **Net**
>
> $FW=1\,548\,583.59-1\,577\,380.08=-28\,796.48$
>
> > [!success] Answer
> > **FW of inflows P1,548,584 is less than FW of outflows P1,577,380 (net FW = -P28,796). The investment is not justified, as under PW.**[^mandawe-fw]

![[15.2-06-fw-mandawe.png|560]]
*Fig. 6. Net cash flow of Example 7 (left) and the two future worths at year 5 (right). Capote & Mandawe pp. 332-333.*

---

## 5. Annual worth and equivalent uniform annual cost

The **annual worth** method converts every cash flow of an alternative to an equal end-of-year amount over its own life. For cost alternatives the result is the **equivalent uniform annual cost (EUAC)**. Mandawe's annual cost is depreciation plus interest on capital plus operation and maintenance plus other out-of-pocket expenses *(Capote & Mandawe pp. 331, 334)*.

> [!info] Annual worth and EUAC
> $$AW=\text{annual revenue}-\text{EUAC},\qquad EUAC=CR+\text{annual operating costs}$$
>
> A **single project** is acceptable when $AW\ge 0$ at the MARR. Among mutually exclusive alternatives the one with the **largest AW** (revenue) or **smallest EUAC** (cost) is chosen. A different life for each alternative needs no adjustment under the repeatability assumption.
>
> Units: pesos per year.
>
> *(Capote & Mandawe pp. 331, 334; Blank & Tarquin Ch. 6)*

### 5.1 Capital recovery with salvage value

> [!info] Capital recovery (CR)
> The **capital recovery** amount is the uniform annual cost that recovers a first cost $P$, with a salvage value $S$ at the end of $n$ years, and pays interest at $i$ on the money invested. Three equal forms are used:
>
> $$CR=P\,(A/P,i,n)-S\,(A/F,i,n)$$
>
> $$CR=(P-S)(A/P,i,n)+S\,i$$
>
> $$CR=(P-S)(A/F,i,n)+P\,i$$
>
> The second form says: recover $P-S$ over $n$ years with interest, and pay interest on the salvage value that stays invested. The third is **sinking-fund depreciation** $(P-S)(A/F,i,n)$ plus interest $Pi$ on the full first cost. The three are algebraically identical because $(A/P)=(A/F)+i$.
>
> Units: pesos per year.
>
> *(Capote & Mandawe pp. 331, 334; Blank & Tarquin Ch. 6)*

![[15.2-07-capital-recovery.png|560]]
*Fig. 7. Capital recovery: a purchase P at time 0 with salvage S at year n is equivalent to a uniform cost CR at the end of each year.*

> [!example] Worked Example 8. Capital recovery by the three forms
> Equipment costs P20,000 and will be sold for P8,000 after 3 years. Money is worth 10 %. Find the capital recovery per year.
>
> **Basis.** Own board-style example on *(Capote & Mandawe pp. 331, 334)*. $(A/P,10\%,3)=0.402115$, $(A/F,10\%,3)=0.302115$.
>
> **Form 1**
>
> $CR=20\,000(0.402115)-8\,000(0.302115)=8\,042.30-2\,416.92=5\,625.38$
>
> **Form 2**
>
> $CR=(20\,000-8\,000)(0.402115)+8\,000(0.10)=4\,825.38+800.00=5\,625.38$
>
> **Form 3**
>
> $CR=(20\,000-8\,000)(0.302115)+20\,000(0.10)=3\,625.38+2\,000.00=5\,625.38$
>
> > [!success] Answer
> > **CR = P5,625.38 per year**, the same by all three forms.

> [!tip] Quick fact
> Without salvage, $CR=P(A/P,i,n)$: for P100,000 over 10 years at 10 %, 16,274.54 a year; with P30,000 salvage, $16\,274.54-30\,000(0.062745)=14\,392.18$. EUAC is capital recovery **plus** the operating costs; a salvage value never reduces the operating costs.

### 5.2 EUAC of a single alternative

> [!example] Worked Example 9. EUAC with maintenance
> A machine costs P100,000, has a salvage value of P10,000 after 10 years, and needs P4,000 a year maintenance. Interest is 10 %. Find the annual cost.
>
> $CR=100\,000(0.162745)-10\,000(0.062745)=16\,274.54-627.45=15\,647.09$; $EUAC=15\,647.09+4\,000=19\,647.09$
>
> > [!success] Answer
> > **Annual cost = P19,647.09.**

> [!example] Worked Example 10. Two offers of ice cans
> An ice plant is choosing between two offers. **Offer A:** cost P720,000, maintenance P60,000 a year, life 12 years. **Offer B:** cost P640,000, maintenance P90,000 a year, life 8 years. A sinking fund for replacement earns 16 % compounded annually. The money to buy is borrowed at 20 % a year, and the tax on the first cost is 2 % a year. Compute the annual cost of each offer.
>
> **Basis.** Own board-style example on *(Capote & Mandawe pp. 331, 334)*. No salvage value. Annual cost $=$ interest on capital $+$ sinking-fund deposit $+$ maintenance $+$ tax.
>
> **Offer A**
>
> $(A/F,16\%,12)=\dfrac{0.16}{(1.16)^{12}-1}=0.0324147$
>
> Interest $=0.20(720\,000)=144\,000$; deposit $=720\,000(0.0324147)=23\,338.61$; tax $=0.02(720\,000)=14\,400$
>
> $AC_A=144\,000+23\,338.61+60\,000+14\,400=241\,738.61$
>
> **Offer B**
>
> $(A/F,16\%,8)=\dfrac{0.16}{(1.16)^{8}-1}=0.0702243$
>
> Interest $=0.20(640\,000)=128\,000$; deposit $=640\,000(0.0702243)=44\,943.53$; tax $=0.02(640\,000)=12\,800$
>
> $AC_B=128\,000+44\,943.53+90\,000+12\,800=275\,743.53$
>
> > [!success] Answer
> > **Offer A: P241,738.61 a year; Offer B: P275,743.53 a year.** Offer A is cheaper by about P34,000 a year.[^ice-round]

![[15.2-08-euac-components.png|480]]
*Fig. 8. Components of the annual cost in Example 10: interest on the loan, sinking fund, maintenance and tax.*

> [!warning] Trap
> The money is **borrowed at 20 %**, so interest on capital uses 20 %; the **sinking fund earns 16 %**, so the deposit uses 16 %. Using $(A/P,20\%,n)$ on the whole cost, or 16 % for the interest, gives a different answer. Read each rate's role in the statement.

---

## 6. Capitalized cost for infinite lives

When the service is needed indefinitely (a dam, a bridge, a pipeline, a long-lived roof) the comparison period is unbounded. The measure is the **capitalized cost**, the present worth of the cost of providing the service forever *(Blank & Tarquin Ch. 5; Capote & Mandawe p. 322 for the perpetuity)*. The derivation of $A/i$ and of the renewal formula is in [[Time Value of Money, Interest and Cash Flow Equivalence#10. Perpetuity and capitalized cost|M5B.1 Section 10]]; only the use in a comparison is repeated here.

> [!info] Capitalized cost for comparison
> $$CC=P_0+\frac{A}{i}+\frac{R\,(A/F,i,k)}{i}$$
>
> $P_0$ is the first cost, $A$ the annual cost forever, and $R$ a renewal cost every $k$ years. **Equivalently, $CC=EUAC/i$**, so ranking by capitalized cost and ranking by EUAC always agree. A life long enough that $(A/P,i,n)\approx i$ (about 50 years at 10 %) makes the structure a perpetuity: $EUAC\approx Pi$.
>
> Units: pesos at time $0$.
>
> *(Blank & Tarquin Ch. 5; Capote & Mandawe p. 322)*

> [!example] Worked Example 11. Aluminum or shingle roof
> A small building can be reroofed with aluminum at P30,000 (life 50 years) or with shingles at P175,000 (life 15 years). Interest is 10 %. Find the equivalent uniform annual cost and the capitalized cost of each.
>
> **Basis.** Own board-style example; no salvage, repeatability for each roof. $(A/P,10\%,50)=0.100859$, $(A/P,10\%,15)=0.131474$, $(A/F,10\%,15)=0.031474$.
>
> **Aluminum**
>
> $EUAC=30\,000(0.100859)=3\,025.78$; $CC=\dfrac{3\,025.78}{0.10}=30\,257.75$
>
> **Shingles**
>
> $EUAC=175\,000(0.131474)=23\,007.91$; $CC=\dfrac{23\,007.91}{0.10}=230\,079.11$
>
> > [!success] Answer
> > **Aluminum: EUAC P3,025.78, capitalized cost P30,257.75. Shingles: EUAC P23,007.91, capitalized cost P230,079.11.** Aluminum is cheaper by a factor of $230\,079.11/30\,257.75=7.6$. Its capitalized cost is only 0.9 % above its first cost, because a 50-year renewal is worth almost nothing at 10 %.

![[15.2-09-capitalized-renewal.png|520]]
*Fig. 9. A shingle roof renewed every 15 years without end (Example 11). Blank & Tarquin Ch. 5.*

---

## 7. Rate of return

The **rate of return** answers a different question from PW: not "how much is the project worth at the MARR" but "**what rate does it earn**".

> [!info] Rate of return (ROR, IRR)
> The **internal rate of return** $i^*$ is the interest rate at which the net present worth of the project's cash flows is zero:
>
> $$\sum_{t=0}^{n}\frac{C_t}{(1+i^*)^t}=0$$
>
> Equivalently, it is the rate earned on the **unrecovered balance** of the investment while the project is running. A single project is acceptable when $i^*\ge\text{MARR}$.
>
> Units: percent per year.
>
> *(Blank & Tarquin Ch. 7; Sullivan et al. Ch. 7)*

> [!note] Two uses of the term
> Mandawe also defines the rate of return as **net profit over total investment** *(Capote & Mandawe p. 334)*, a ratio with no time value in it. A stem that gives an annual profit and no life asks for the ratio (P2 million profit on P8 million fixed capital plus [[Energy, Work, Heat, and the First Law for Closed Systems]] million working capital is $2/9.5=21.05\%$; working capital counts in the investment, and depreciation is not subtracted again when the profit is already net of it). A stem with a life, a salvage value and cash flows asks for the IRR.

### 7.1 Single uniform series: look up the factor

When the net cash flow is a first cost $P$ and a uniform series $A$ with no salvage value, the equation of value is $P=A\,(P/A,i,n)$, and the unknown is the **factor** $(P/A,i,n)=P/A$. The rate is found by locating that number between two tabulated rates and interpolating *(Blank & Tarquin Ch. 7)*.

> [!info] Board interpolation between two rates
> If the target factor $f$ lies between $f_1$ at $i_1$ and $f_2$ at $i_2$ (neighbouring tabulated rates), then
>
> $$i=i_1+(i_2-i_1)\,\frac{f_1-f}{f_1-f_2}$$
>
> With two trial rates the same formula applies to the PWs: $i=i_1+(i_2-i_1)\,PW_1/(PW_1-PW_2)$ (Section 7.2). The curve is assumed straight between the points, so use rates **one or two points apart**.
>
> *(Blank & Tarquin Ch. 7)*

> [!example] Worked Example 12. Equipment for rental
> Construction equipment costing P25,000 is bought for rental. Income is P3,100 a year and expenses are P700 a year for a useful life of 15 years; there is no salvage value. Neglecting taxes, what is the prospective rate of return?
>
> **Basis.** Own board-style example on *(Blank & Tarquin Ch. 7)*. Net annual cash flow $=3\,100-700=2\,400$.
>
> **Equation of value**
>
> $25\,000=2\,400\,(P/A,i,15)$
>
> $(P/A,i,15)=\dfrac{25\,000}{2\,400}=10.4167$
>
> **Bracket from the factor table**
>
> | $i$ | $(P/A,i,15)$ |
> |---|---|
> | 4 % | 11.1184 |
> | **target** | **10.4167** |
> | 5 % | 10.3797 |
>
> **Interpolate**
>
> $f=\dfrac{11.1184-10.4167}{11.1184-10.3797}=\dfrac{0.7017}{0.7387}=0.9499$
>
> $i=4\%+0.9499(1\%)=4.95\%$
>
> > [!success] Answer
> > **Rate of return = 4.95 %** (the exact root is 4.947 %). With no tax and no salvage this is below any usual MARR; the equipment earns little.

### 7.2 Trial and interpolation with a salvage value

With a salvage value or an uneven series there is no single factor. Pick a trial rate; compute the net PW; a positive PW means the true rate is **higher**, a negative one **lower**; try a second rate on the other side and interpolate. A good first guess ignores the salvage and solves $P=A(P/A,i,n)$.

> [!example] Worked Example 13. Small machine with salvage value
> A small machine costs P20,000, has a salvage value of P2,000 and a life of 10 years. Operating cost is P3,500 a year and revenue is P9,000 a year. Find the approximate rate of return.
>
> **Basis.** Own board-style example. Net annual cash flow $=9\,000-3\,500=5\,500$.
>
> **Equation of value**
>
> $-20\,000+5\,500\,(P/A,i,10)+2\,000\,(P/F,i,10)=0$
>
> **First guess** (no salvage): $(P/A,i,10)=3.636$, between 24 % (3.6819) and 25 % (3.5705); start at 24 %.
>
> **Trial 1, $i=24\%$:** $(P/A)=3.68186$, $(P/F)=0.11635$
>
> $PW_1=-20\,000+5\,500(3.68186)+2\,000(0.11635)=-20\,000+20\,250.21+232.71=+482.92$
>
> **Trial 2, $i=26\%$:** $(P/A)=3.46481$, $(P/F)=0.09915$
>
> $PW_2=-20\,000+5\,500(3.46481)+2\,000(0.09915)=-20\,000+19\,056.43+198.30=-745.27$
>
> **Interpolate** (the signs differ, so the root lies between)
>
> $i=24\%+2\%\,\dfrac{482.92}{482.92+745.27}=24\%+2\%(0.3932)=24.79\%$
>
> > [!success] Answer
> > **Rate of return = 24.8 %.** The exact root is 24.76 %.

![[15.2-10-interpolation.png|520]]
*Fig. 10. Net PW of Example 13 between the trial rates 24 % and 26 %: the chord crosses zero at 24.79 %, the curve at 24.76 %.*

> [!tip] Quick fact
> For the usual convex PW curve the chord lies above the curve, so the interpolated rate comes out slightly **higher** than the true rate (24.79 against 24.76).

![[15.2-11-pw-vs-i.png|480]]
*Fig. 11. PW versus interest rate for the net cash flow of Mandawe's investment (Example 1): the curve crosses zero at the IRR, 23.34 %, below the 25 % MARR, where PW is negative.*

### 7.3 Root finding in Python

A program replaces the table. **Bisection** (standard library only) finds a root in any interval where the PW changes sign and cannot fail to converge there.

```python
def npw(cf, i):
    return sum(c / (1 + i) ** t for t, c in enumerate(cf))

def irr(cf, lo=-0.9, hi=10.0, tol=1e-10):
    if npw(cf, lo) * npw(cf, hi) > 0:
        raise ValueError("no sign change between lo and hi")
    while hi - lo > tol:
        mid = (lo + hi) / 2
        if npw(cf, lo) * npw(cf, mid) <= 0:
            hi = mid
        else:
            lo = mid
    return (lo + hi) / 2

def scan(cf, lo=-0.9, hi=5.0, step=0.01):
    roots, x = [], lo
    while x < hi:
        if npw(cf, x) * npw(cf, x + step) < 0:
            roots.append(irr(cf, x, x + step))
        x += step
    return roots
```

`cf` lists the net cash flows for $t=0,1,2,\dots$, costs negative. `irr([-100000, -50000, 100000, 120000])` returns 0.18928, as does `numpy_financial.irr`. Run `scan` first when the cash flow changes sign more than once (Section 8), since it lists every root.

> [!example] Worked Example 14. Rate of return of a fleet purchase and of an uneven series
> (a) Five vans cost P75,000 in total. Net of operating cost, they add P20,000 a year to income for 8 years, after which they are sold for P10,000. Find the rate of return. (b) A project requires P100,000 now and P50,000 at the end of year 1, and returns P100,000 at the end of year 2 and P120,000 at the end of year 3. Find the rate of return.
>
> **(a) Trials**
>
> $PW(20\%)=-75\,000+20\,000(3.83716)+10\,000(0.23257)=+4\,068.88$
>
> $PW(22\%)=-75\,000+20\,000(3.61927)+10\,000(0.20376)=-577.04$
>
> $i=20\%+2\%\,\dfrac{4\,068.88}{4\,068.88+577.04}=21.75\%$
>
> **(b) Trials**
>
> | $i$ | $t=0$ | $t=1$ | $t=2$ | $t=3$ | PW |
> |---|---|---|---|---|---|
> | 18 % | $-100\,000$ | $-42\,372.88$ | $+71\,818.44$ | $+73\,035.70$ | **+2,481.27** |
> | 20 % | $-100\,000$ | $-41\,666.67$ | $+69\,444.44$ | $+69\,444.44$ | **-2,777.78** |
>
> $i=18\%+2\%\,\dfrac{2\,481.27}{2\,481.27+2\,777.78}=18.94\%$
>
> > [!success] Answer
> > **(a) 21.7 %. (b) 18.9 %** (Python: 18.93 %).

### 7.4 Mandawe's rate-of-return and annual-worth methods

Mandawe's first basic method divides the annual **net profit**, after sinking-fund depreciation at the MARR, by the investment *(Capote & Mandawe pp. 329-331)*.

> [!example] Worked Example 15. Mandawe's investment by the ROR and AW methods
> Test the P270,000 project of Example 1 by the rate-of-return method at a required return of 25 %. *(Capote & Mandawe pp. 330-331)*
>
> **Basis.** Data of Example 1; $(A/F,25\%,5)=0.121847$.
>
> $d=243\,000(0.121847)=29\,608.76$; expenses $=29\,608.76+81\,000+10\,800=121\,408.76$
>
> Net profit $=185\,400-121\,408.76=63\,991.24$; $\text{ROR}=63\,991.24/270\,000=0.2370$
>
> True IRR of the net flows ($-270\,000$; $+93\,600$ for 4 years; $+120\,600$ in year 5): 23.34 %
>
> > [!success] Answer
> > **ROR = 23.70 % is below the 25 % required: not justified.** The IRR, 23.34 %, leads to the same decision.[^mandawe-ror] By Mandawe's annual-worth method the annual cost is $29\,608.76+91\,800+0.25(270\,000)=188\,908.76$ against revenue 185,400 (AW $=-3\,508.76$), also not justified. *(Capote & Mandawe p. 331)*

---

## 8. Multiple roots, ERR and MIRR

The equation $PW(i)=0$ is a polynomial in $1/(1+i)$ of degree $n$, and it can have more than one root. Only one is meaningful for an ordinary investment, but a cash flow that changes sign **more than once** can have several, and a rate of return is then not safe to quote *(Blank & Tarquin Ch. 7)*.

> [!info] Sign rules for multiple roots
> - **Descartes' rule:** the number of positive roots of $PW(i)=0$ is at most the number of **sign changes** in the net cash flow sequence $C_0,C_1,\dots,C_n$.
> - **Norstrom's criterion:** if the **cumulative** cash flow changes sign only once (and starts negative), there is exactly one positive root.
> - A **conventional** (simple) cash flow has one sign change: costs first, then returns. Its IRR is unique, and "an investment followed by yearly dividends" is the standard case.
>
> *(Blank & Tarquin Ch. 7)*

> [!example] Worked Example 16. Two roots
> A project costs P1,000 now, returns P5,000 at the end of year 1, and requires a P6,000 clean-up at the end of year 2. The MARR is 15 %. Find the roots of the PW equation, and decide by ERR with the reinvestment and finance rate both equal to 15 %.
>
> **Basis.** Own board-style example on *(Blank & Tarquin Ch. 7)*. Net flows $-1\,000,+5\,000,-6\,000$: two sign changes, so up to two positive roots.
>
> **Roots.** With $x=1/(1+i)$ the equation is $-1\,000+5\,000x-6\,000x^2=0$, that is $6x^2-5x+1=0$, so $x=\tfrac12$ or $x=\tfrac13$:
>
> $i^*=100\%$ and $i^*=200\%$
>
> PW is positive only between these two rates; at the 15 % MARR it is negative:
>
> $PW(15\%)=-1\,000+\dfrac{5\,000}{1.15}-\dfrac{6\,000}{(1.15)^2}=-1\,000+4\,347.83-4\,536.86=-1\,189.04$
>
> **ERR** (costs discounted to $t=0$, receipts compounded to $t=2$, both at 15 %): $PV_{\text{costs}}=1\,000+4\,536.86=5\,536.86$; $FV_{\text{receipts}}=5\,000(1.15)=5\,750.00$
>
> $\text{ERR}=\left(\dfrac{5\,750.00}{5\,536.86}\right)^{1/2}-1=1.91\%$
>
> > [!success] Answer
> > **IRR is ambiguous (100 % and 200 %); ERR = 1.91 % is below the 15 % MARR, so the project is rejected, in agreement with PW(15 %) = -P1,189.**

![[15.2-12-multiple-roots.png|560]]
*Fig. 12. PW versus i for Example 16 (two roots, left) and for the uneven series of Example 14(b) (one root, right). Blank & Tarquin Ch. 7.*

> [!info] External rate of return (ERR) and MIRR
> The **external rate of return** assumes that receipts are **reinvested** at an external rate $\varepsilon$ (usually the MARR) and costs are financed at the same or another external rate. All net outflows are discounted to $t=0$, all net inflows are compounded to $t=n$, and the ERR is the single rate that equates them:
>
> $$\text{ERR}=\left[\frac{\sum_{\text{receipts}}R_t(1+\varepsilon)^{n-t}}{\sum_{\text{costs}}K_t(1+\varepsilon)^{-t}}\right]^{1/n}-1$$
>
> It has **one root** for any cash flow. The spreadsheet function MIRR is this ERR with separate finance and reinvestment rates. The project is accepted when $\text{ERR}\ge\text{MARR}$.
>
> *(Blank & Tarquin Ch. 7; Sullivan et al. Ch. 7)*

> [!tip] Quick fact
> - For a conventional cash flow, **IRR $\ge$ MARR if and only if PW(MARR) $\ge$ 0**, so the two methods agree on accept or reject.
> - A dividend stock bought once and paid every year is conventional; a mine with a closing cost or a mid-life overhaul is non-conventional.

---

## 9. Incremental rate of return

Ranking mutually exclusive alternatives by their own rates of return **can pick the wrong one**. The alternative with the highest IRR is often the smallest investment, and a smaller investment at a high rate may be worth less than a larger one at a lower rate that is still above the MARR. The extra money spent on the larger alternative must itself earn the MARR *(Blank & Tarquin Ch. 8; Sullivan et al. Ch. 7)*.

> [!info] Incremental rate of return ($\Delta$ROR)
> The **incremental rate of return** is the IRR of the **difference** between two alternatives' cash flows: the higher-cost alternative minus the lower-cost one. It is the return earned on the **extra** investment.
>
> **Procedure** (revenue alternatives, equal lives):
> 1. Order the alternatives by **increasing first cost**. Reject any whose own IRR is below the MARR (it loses to do-nothing). The cheapest survivor is the **defender**.
> 2. Take the next alternative as the **challenger**. Form the increment (challenger minus defender) and find its $\Delta$ROR.
> 3. If $\Delta\text{ROR}\ge\text{MARR}$, the challenger becomes the defender; if not, the defender stays.
> 4. Repeat to the last alternative. The final defender is the choice.
>
> For **cost alternatives** the cheapest is the defender with no do-nothing test; the increment's "return" is the saving that the extra investment produces.
>
> *(Blank & Tarquin Ch. 8; Sullivan et al. Ch. 7)*

> [!example] Worked Example 17. Three machines ranked by incremental analysis
> Three mutually exclusive machines each last 10 years with no salvage value. Alternative A costs P40,000 and nets P10,000 a year; B costs P70,000 and nets P16,000 a year; C costs P100,000 and nets P21,000 a year. The MARR is 12 %. Which should be chosen?
>
> **Basis.** Own board-style example on *(Blank & Tarquin Ch. 8)*. Equal lives, uniform nets, so each IRR is a factor lookup $(P/A,i,10)=P/A$. $(P/A,12\%,10)=5.65022$.
>
> **Step 1. Own IRR of each alternative** (interpolating between whole percents)
>
> | Alt | $P/A$ | bracket | IRR |
> |---|---|---|---|
> | A | 4.000 | 4.0541 (21 %), 3.9232 (22 %) | 21.41 % |
> | B | 4.375 | 4.4941 (18 %), 4.3389 (19 %) | 18.77 % |
> | C | 4.762 | 4.8332 (16 %), 4.6586 (17 %) | 16.41 % |
>
> The exact roots are 21.41 %, 18.76 % and 16.40 % (Fig. 13). All three exceed 12 %, so none is rejected. A, the cheapest, is the defender. **The highest IRR belongs to A, but that is not the test.**
>
> **Step 2. B against A** (increment: $70\,000-40\,000=30\,000$ extra, $16\,000-10\,000=6\,000$ a year extra)
>
> $(P/A,i,10)=\dfrac{30\,000}{6\,000}=5.000$, between 15 % (5.0188) and 16 % (4.8332):
>
> $\Delta i=15\%+\dfrac{5.0188-5.0000}{5.0188-4.8332}(1\%)=15.10\%$
>
> $15.10\%>12\%$: **B becomes the defender.**
>
> **Step 3. C against B** (increment: $30\,000$ extra, $21\,000-16\,000=5\,000$ a year extra)
>
> $(P/A,i,10)=\dfrac{30\,000}{5\,000}=6.000$, between 10 % (6.1446) and 11 % (5.8892):
>
> $\Delta i=10\%+\dfrac{6.1446-6.0000}{6.1446-5.8892}(1\%)=10.57\%$
>
> $10.57\%<12\%$: **C is rejected; B stays.**
>
> **Check by PW at 12 %**
>
> $PW_A=-40\,000+10\,000(5.65022)=16\,502$; $PW_B=-70\,000+16\,000(5.65022)=20\,404$; $PW_C=-100\,000+21\,000(5.65022)=18\,655$
>
> > [!success] Answer
> > **Choose B** (incremental ROR on the extra P30,000 over A is 15.10 %, above the 12 % MARR; the further P30,000 for C earns only 10.57 %). B also has the largest PW, P20,404.

![[15.2-13-incremental-ror.png|600]]
*Fig. 13. Example 17. Left: PW versus i. The curves of A and B cross at 15.10 %, those of B and C at 10.56 %. Right: overall and incremental rates against the MARR. Blank & Tarquin Ch. 8.*

> [!note] Why this works
> The $\Delta$ROR of B over A is the rate at which $PW_B=PW_A$, where the curves of Fig. 13 cross. For a MARR below 15.10 % B has the larger PW; above it, A does. PW at the MARR and incremental ROR therefore always select the same alternative.

> [!tip] Quick fact
> Never choose by the highest overall IRR. Form the increment **larger minus smaller**, so its first flow is a cost; $\Delta\text{ROR}\ge\text{MARR}$ means the larger alternative wins that pair. Equal lives are required; for unequal lives compare annual worths.

---

## 10. Payback period

The **payback period** is the time needed for the net cash flow of a project to recover its first cost. It measures liquidity and risk exposure; it does not measure profitability.

> [!info] Simple and discounted payback
> **Simple payback** is the time for the cumulative net annual cash flow to equal the investment: $n_p=\dfrac{\text{investment}}{\text{net annual cash flow}}$. For uneven flows, accumulate year by year and interpolate in the year the total crosses zero. Mandawe's **payout period** deducts the salvage value, $\dfrac{\text{investment}-\text{salvage}}{\text{net annual cash flow}}$, and the **shorter** period is chosen.[^mandawe-payout]
>
> **Discounted payback** accumulates each flow **discounted at the MARR**; it is always longer than simple payback. For a uniform flow $A$ and first cost $P$, $P=A(P/A,i,n)$ gives $n=-\dfrac{\ln[1-Pi/A]}{\ln(1+i)}$, exact for an integer answer; a year-by-year table differs in the second decimal.[^dpb-form]
>
> Units: years.
>
> *(Capote & Mandawe p. 334; Blank & Tarquin Ch. 5)*

> [!example] Worked Example 18. Simple payback, with and without the salvage deduction
> (a) Two new lifts cost P1,800,000. They raise annual gross revenue by P500,000 and add P50,000 a year in operating and maintenance expense. Find the payback. (b) An investment of P200,000 will have a salvage value of P30,000 and produces a net annual cash flow of P50,000; find the payout period by Mandawe's formula.
>
> **Basis.** Own board-style example on *(Capote & Mandawe p. 334)*.
>
> **(a)**
>
> $n_p=\dfrac{1\,800\,000}{500\,000-50\,000}=\dfrac{1\,800\,000}{450\,000}=4.0$ years
>
> **(b) Mandawe's form**
>
> $n_p=\dfrac{200\,000-30\,000}{50\,000}=3.4$ years; without the salvage deduction $200\,000/50\,000=4.0$ years
>
> > [!success] Answer
> > **(a) 4 years. (b) 3.4 years (Mandawe's form; 4.0 years without the salvage deduction).** Read the question: if it says payout period or gives a salvage value in a Mandawe-style review problem, the deduction is expected.

> [!example] Worked Example 19. Discounted payback
> A machine costing P25,000 saves P15,000 a year. At an effective rate of 18 %, find the discounted payback period.
>
> **Basis.** Own board-style example on *(Blank & Tarquin Ch. 5)*; end-of-year savings.
>
> **Discounted savings and running total**
>
> | Year | Saving $\times(1.18)^{-t}$ | Cumulative PW |
> |---|---|---|
> | 0 | $-25\,000.00$ | $-25\,000.00$ |
> | 1 | 12,711.86 | $-12\,288.14$ |
> | 2 | 10,772.77 | **-1,515.37** |
> | 3 | 9,129.46 | **+7,614.09** |
>
> **Interpolate in year 3**
>
> $n=2+\dfrac{1\,515.37}{9\,129.46}=2.17$ years
>
> **Closed form**
>
> $n=-\dfrac{\ln\left[1-25\,000(0.18)/15\,000\right]}{\ln 1.18}=-\dfrac{\ln 0.70}{\ln 1.18}=2.15$ years
>
> **Simple payback for comparison:** $25\,000/15\,000=1.67$ years.
>
> > [!success] Answer
> > **Discounted payback about 2.15 to 2.17 years (the nearest whole year is 3).** The two methods differ in the second decimal; both exceed the simple payback of 1.67 years.
>
> If the cost were P32,614, the running total would reach zero at the end of year 3 ($15\,000(2.17427)=32\,614.09$), so the discounted payback is exactly **3.00 years**, and the closed form gives 3.00 as well.

> [!example] Worked Example 20. Uneven flows, simple and discounted
> A project costs P60,000 and returns P15,000, P20,000, P25,000, P25,000 and P25,000 at the ends of years 1 to 5. The MARR is 10 %. Find the simple and the discounted payback.
>
> **Basis.** Own board-style example; end-of-year flows.
>
> | Year | Net flow | Cumulative | PW of flow at 10 % | Cumulative PW |
> |---|---|---|---|---|
> | 0 | $-60\,000$ | $-60\,000$ | $-60\,000.00$ | $-60\,000.00$ |
> | 1 | 15,000 | $-45\,000$ | 13,636.36 | $-46\,363.64$ |
> | 2 | 20,000 | $-25\,000$ | 16,528.93 | $-29\,834.71$ |
> | 3 | 25,000 | **0** | 18,782.87 | **-11,051.84** |
> | 4 | 25,000 | 25,000 | 17,075.34 | **+6,023.50** |
> | 5 | 25,000 | 50,000 | 15,523.03 | 21,546.53 |
>
> **Simple payback:** the running total reaches zero at the end of year 3: **3.00 years**.
>
> **Discounted payback:** between years 3 and 4:
>
> $n=3+\dfrac{11\,051.84}{17\,075.34}=3.65$ years
>
> > [!success] Answer
> > **Simple payback 3.00 years; discounted payback 3.65 years.**

![[15.2-14-payback.png|480]]
*Fig. 14. Cumulative cash flow and cumulative discounted cash flow for Example 20. Blank & Tarquin Ch. 5.*

> [!warning] Payback only screens
> Payback ignores every cash flow after the payback year and, when simple, the time value of money. Project 1 costs P10,000 and returns P5,000 at the end of years 1 and 2 only; Project 2 costs P10,000 and returns P3,000 a year for 5 years. Project 1 pays back in 2.0 years and Project 2 in 3.33 years, so payback prefers Project 1. At 10 %, $PW_1=-10\,000+5\,000(1.73554)=-1\,322.31$ and $PW_2=-10\,000+3\,000(3.79079)=+1\,372.36$: Project 1 loses money and Project 2 gains. Use payback to screen for risk and liquidity, then decide by PW, AW or incremental ROR.

---

## 11. Public projects and the benefit-cost ratio

Government projects are judged by the ratio of public benefits to government costs, in equivalent money terms at the government's interest rate *(Blank & Tarquin Ch. 9; Sullivan et al. Ch. 9)*.

> [!info] Benefits, disbenefits and costs
> **Benefits $B$** are advantages to the public; **disbenefits $D$** are negative consequences to the public (loss of farmland, added traffic), **not** costs to the government; **costs $C$** are the government's first cost and operation and maintenance, less salvage. $B$, $D$ and $C$ must be on the **same basis**: all present worths or all annual amounts.
>
> *(Blank & Tarquin Ch. 9)*

### 11.1 Conventional and modified B/C

> [!info] Benefit-cost ratios
> **Conventional B/C** puts all costs, including operation and maintenance, in the denominator and disbenefits in the numerator with a minus sign:
>
> $$\left(\frac{B}{C}\right)_{\text{conv}}=\frac{B-D}{C_{\text{cap}}+C_{\text{O\&M}}}$$
>
> **Modified B/C** moves the operation and maintenance cost to the numerator, so the denominator is the capital cost alone:
>
> $$\left(\frac{B}{C}\right)_{\text{mod}}=\frac{B-D-C_{\text{O\&M}}}{C_{\text{cap}}}$$
>
> Mandawe's ratio is of the modified type: $\dfrac{B-C_m}{C}$ with $B$ the annual benefits, $C_m$ the annual operation and maintenance cost and $C=C_o\,(A/P,i,n)-C_L\,(A/F,i,n)$ the annual capital recovery. A project is justified when the ratio exceeds 1.[^mandawe-bc]
>
> *(Capote & Mandawe pp. 335-336; Blank & Tarquin Ch. 9)*

> [!tip] Quick fact
> - **Both ratios accept or reject the same projects:** $\dfrac{B-D}{C_{\text{cap}}+C_{\text{O\&M}}}>1$ is the inequality $B-D-C_{\text{O\&M}}>C_{\text{cap}}$. They give **different values**, so two projects must never be ranked by the size of the ratio alone, and a ratio quoted without its type is ambiguous.
> - $B/C>1$ is the same as $B-D-C>0$. The one-line board definition is annual revenues over annual expenses.

> [!example] Worked Example 21. Two snowplows
> A county uses a 10 % interest rate to decide between two snowplows. **Plow A:** first cost P300,000, life 10 years, operation and maintenance P150 a year, annual benefits P150,000, no salvage. **Plow B:** first cost P400,000, life 10 years, operation and maintenance P175 a year, annual benefits P200,000, salvage P10,000. Find the conventional B/C of each, the incremental B/C, and the choice.
>
> **Basis.** Own board-style example on *(Blank & Tarquin Ch. 9)*. Annual basis; $(A/P,10\%,10)=0.162745$, $(A/F,10\%,10)=0.062745$.
>
> **Annual costs**
>
> $C_A=300\,000(0.162745)+150=48\,823.62+150=48\,973.62$
>
> $C_B=400\,000(0.162745)-10\,000(0.062745)+175=65\,098.16-627.45+175=64\,645.70$
>
> **Conventional B/C**
>
> $\left(\dfrac BC\right)_A=\dfrac{150\,000}{48\,973.62}=3.06$; $\left(\dfrac BC\right)_B=\dfrac{200\,000}{64\,645.70}=3.09$
>
> **Incremental B/C** (B over A)
>
> $\dfrac{\Delta B}{\Delta C}=\dfrac{200\,000-150\,000}{64\,645.70-48\,973.62}=\dfrac{50\,000}{15\,672.08}=3.19$
>
> > [!success] Answer
> > **Conventional B/C: A 3.06, B 3.09. The increment from A to B has $\Delta B/\Delta C=3.19>1$, so the extra investment is justified: buy Plow B.**

> [!note] Incremental B/C
> As with ROR, the costlier project is accepted if $\Delta B/\Delta C\ge 1$ on the same basis. Here B also has the larger net annual benefit ($135\,354.30$ against $101\,026.38$), but ratio and net benefit do not always agree (Example 24).

### 11.2 Disbenefits

> [!example] Worked Example 22. Benefits less disbenefits
> (a) A government project has annual benefits of P140,000, annual disbenefits of P40,000 and annual cost of P70,000. Find the B/C ratio. (b) A public works project has a first cost of P1,000,000, benefits with a present worth of P1,500,000 and disbenefits with a present worth of P300,000. Find the B/C ratio and the excess of net benefits over cost.
>
> **Basis.** Own board-style example on *(Blank & Tarquin Ch. 9)*. Disbenefits are subtracted from benefits (the usual convention); the placement is footnoted.[^disbenefit]
>
> **(a)**
>
> $\dfrac BC=\dfrac{140\,000-40\,000}{70\,000}=\dfrac{100\,000}{70\,000}=1.43$
>
> **(b)**
>
> $\dfrac BC=\dfrac{1\,500\,000-300\,000}{1\,000\,000}=1.20$
>
> $B-D-C=1\,500\,000-300\,000-1\,000\,000=200\,000$
>
> > [!success] Answer
> > **(a) B/C = 1.43. (b) B/C = 1.20 and net benefit = P200,000.** Placing the disbenefits in the denominator instead gives 1.27 in (a) and 1.15 in (b).

> [!example] Worked Example 23. One machine, conventional against Mandawe's ratio
> A machine costs P40,000, lasts 10 years and has a salvage value of P8,000. Operation and maintenance is P5,000 a year and the annual benefit is P16,000. The effective rate is 10 %. Find the benefit-cost ratio (a) by the conventional definition and (b) by Mandawe's form.
>
> **Basis.** Own board-style example on *(Capote & Mandawe pp. 335-336)*. $(A/P,10\%,10)=0.162745$, $(A/F,10\%,10)=0.062745$.
>
> **Annual capital recovery** (the $C$ of Mandawe)
>
> $C=40\,000(0.162745)-8\,000(0.062745)=6\,509.82-501.96=6\,007.85$
>
> **(a) Conventional, O&M $=5\,000$**
>
> $\dfrac BC=\dfrac{16\,000}{6\,007.85+5\,000}=\dfrac{16\,000}{11\,007.85}=1.45$
>
> **(b) Mandawe, O&M $=5\,000$**
>
> $\dfrac{B-C_m}{C}=\dfrac{16\,000-5\,000}{6\,007.85}=1.83$
>
> > [!success] Answer
> > **(a) 1.45. (b) 1.83.** Both exceed 1: the decision is the same although the numbers differ.

### 11.3 Incremental B/C among several alternatives

> [!example] Worked Example 24. Three mutually exclusive public projects
> Three designs for a project have present worths, in million pesos, of cost $C$, benefits $B$ and disbenefits $D$: **Alt 1:** $C=10$, $B=17$, $D=0$; **Alt 2:** $C=18$, $B=29$, $D=2$; **Alt 3:** $C=30$, $B=43$, $D=5$. Select the best by incremental B/C.
>
> **Basis.** Own board-style example on *(Blank & Tarquin Ch. 9)*. Disbenefits subtracted from benefits; alternatives ordered by cost.
>
> **Overall ratios**
>
> $\dfrac{17-0}{10}=1.70$; $\dfrac{29-2}{18}=1.50$; $\dfrac{43-5}{30}=1.27$
>
> All exceed 1, so Alt 1 (cheapest) is the defender against do-nothing.
>
> **Alt 2 against Alt 1**
>
> $\dfrac{\Delta(B-D)}{\Delta C}=\dfrac{27-17}{18-10}=\dfrac{10}{8}=1.25\ge1$: **Alt 2 becomes the defender.**
>
> **Alt 3 against Alt 2**
>
> $\dfrac{\Delta(B-D)}{\Delta C}=\dfrac{38-27}{30-18}=\dfrac{11}{12}=0.92<1$: **Alt 3 is rejected.**
>
> **Check by net benefit** $B-D-C$: Alt 1 $=7$, Alt 2 $=9$, Alt 3 $=8$.
>
> > [!success] Answer
> > **Alt 2.** It has the largest net benefit (P9 million) although Alt 1 has the highest overall ratio and Alt 3 the largest benefits.

![[15.2-15-incremental-bc.png|520]]
*Fig. 15. Example 24: cost against benefits less disbenefits. The slope of each step is its incremental B/C; a step steeper than the slope-1 line is worth taking.*

> [!tip] Quick fact
> Incremental B/C is the **slope** of the step from one alternative to the next; a step is taken when its slope is at least 1. The **highest ratio is not best**: Alt 1 has 1.70 and Alt 2, the choice, 1.50.

---

## 12. Self-checks

> [!question]- 1. Machine P has a PW of costs of P8,000 over its 4-year life and Machine Q a PW of costs of P10,000 over its 6-year life, both at 10 %. Is P the cheaper machine?
> > [!success]- Answer
> > Not on these figures: the lives differ. On an annual basis $AW_P=8\,000(0.315471)=2\,523.77$ and $AW_Q=10\,000(0.229607)=2\,296.07$. **Q is cheaper** by about P228 a year although its PW is larger.

> [!question]- 2. Alternative 1 has an IRR of 22 % and Alternative 2, which costs more, 18 %. The MARR is 15 %. Is Alternative 1 the choice?
> > [!success]- Answer
> > Not necessarily. The deciding figure is the incremental ROR on the extra investment in Alternative 2: at 15 % or more it is chosen despite its lower IRR (Example 17: A at 21.4 %, B at 18.8 %, B chosen because the increment earns 15.1 % against 12 %).

> [!question]- 3. A project has net cash flows of $-500$, $+1\,200$ and $-750$ at the ends of years 0, 1 and 2. How many rates of return does it have?
> > [!success]- Answer
> > With $x=1/(1+i)$ the equation is $750x^2-1\,200x+500=0$, with discriminant $1\,200^2-4(750)(500)=-60\,000<0$: **no real root**, so no rate of return exists. Decide by PW at the MARR or by ERR.

> [!question]- 4. An investment of P200,000 has a salvage value of P30,000 and a net annual cash flow of P50,000. Is the payback 3.4 or 4.0 years?
> > [!success]- Answer
> > Both are published. Mandawe's payout period deducts the salvage: $(200\,000-30\,000)/50\,000=3.4$. The plain ratio gives 4.0. Take Mandawe's form when a payout-period stem supplies a salvage value.

> [!question]- 5. A project's conventional B/C is 0.9. Could its modified B/C exceed 1?
> > [!success]- Answer
> > No. $\dfrac{B-D}{C_{\text{cap}}+C_{\text{O\&M}}}<1$ means $B-D-C_{\text{O\&M}}<C_{\text{cap}}$, which is $(B/C)_{\text{mod}}<1$. Only the size differs.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Recurring problem types in Philippine board and review material on this lesson. Check every answer against its sanity line before choosing an option. Factor symbols as in [[Time Value of Money, Interest and Cash Flow Equivalence]].

### Pattern 1. Capital recovery and EUAC of one machine

- **Spot it:** "capital recovery", "annual cost", "equivalent uniform annual cost"; first cost, salvage value, life, maintenance, tax on the first cost.
- **3-Minute Steps:**
  1. $CR=P(A/P,i,n)-S(A/F,i,n)$, or $(P-S)(A/P,i,n)+Si$.
  2. Add yearly costs: maintenance, power ($\text{hp}\times0.746/\text{efficiency}\times\text{hours}\times\text{rate}$), tax $=\text{rate}\times P$.
  3. $EUAC=CR+$ yearly costs; $AW=\text{revenue}-EUAC$.
- **Traps and conventions:** salvage reduces the capital recovery, never the operating cost. If money is **borrowed at one rate and the sinking fund earns another**, charge interest at the loan rate on $P$ plus $(P-S)(A/F,i_{sf},n)$ at the fund rate (Example 10).
- **Sanity check:** without salvage, $CR\approx0.16P$ for 10 years at 10 %.

### Pattern 2. Alternatives of unequal life, and "how much can be paid"

- **Spot it:** two machines, roofs or materials; "which is superior", "least expensive"; lives that differ.
- **3-Minute Steps:**
  1. EUAC of each over its **own** life; the smaller wins.
  2. Short LCM (20 and 10): PW over the LCM with every replacement gives the same ranking.
  3. "How much could be paid": set $EUAC_2(P)=EUAC_1$ and solve for $P$ (Example 6).
  4. Fixed horizon: PW over the horizon with market value at its end.
- **Traps and conventions:** never compare PWs over different lives; keep each replacement purchase inside the LCM.
- **Sanity check:** PW over the LCM equals $EUAC\times(P/A,i,\text{LCM})$.

### Pattern 3. Equal-life plans and capitalized cost

- **Spot it:** "plan A, B, C" with down payments and equal annual payments; or "permanent", "perpetual", a life of 50 years or more.
- **3-Minute Steps:**
  1. Plans: $PW=\text{down payment}+A(P/A,i,n)$; smallest wins.
  2. Permanent service: $CC=P_0+A/i$, or with renewals $CC=P_0+A/i+R(A/F,i,k)/i$; equivalently $CC=EUAC/i$.
- **Traps and conventions:** nothing down means no $t=0$ term. The first cost is **not** divided by $i$. A "93 % reduction" leaves 7 % of the loss.
- **Sanity check:** $CC\ge P_0$ and $EUAC=CC\times i$.

### Pattern 4. Rate of return of a single project

- **Spot it:** "find the rate of return", "prospective return"; first cost, net annual revenue, salvage.
- **3-Minute Steps:**
  1. Net annual flow $=$ revenue $-$ expenses.
  2. No salvage: $(P/A,i,n)=P/A$; bracket and interpolate (Example 12).
  3. With salvage or uneven flows: PW at two rates 1 to 2 points apart, interpolate (Example 13).
- **Traps and conventions:** with **no life given**, "rate of return on investment" is profit over investment (working capital included). The salvage joins the last year's flow.
- **Sanity check:** the answer lies between your two trial rates, and the interpolation runs slightly high.

### Pattern 5. Mutually exclusive alternatives by incremental ROR

- **Spot it:** two or more machines with different first costs, a MARR, "which should be chosen".
- **3-Minute Steps:**
  1. Order by first cost; test the cheapest against the MARR.
  2. Increment $=$ larger minus smaller; $(P/A,i,n)=\Delta P/\Delta A$; interpolate.
  3. $\Delta i\ge\text{MARR}$: take the larger; repeat. Check by PW at the MARR.
- **Traps and conventions:** the highest overall IRR is **not** the answer. Unequal lives: compare annual worths, or find the rate that equates the EUACs. Several sign changes: scan for roots or use ERR.
- **Sanity check:** the winner has the largest PW at the MARR.

### Pattern 6. Payback, simple and discounted

- **Spot it:** "payback", "payout period", "write-off period", "discounted payback".
- **3-Minute Steps:**
  1. Simple: investment over **net** annual cash flow (revenue minus expenses).
  2. Payout period with a salvage given: $(\text{investment}-\text{salvage})/\text{net annual cash flow}$.
  3. Discounted: $n=-\ln[1-Pi/A]/\ln(1+i)$, or accumulate $A(1+i)^{-t}$ by year.
  4. Among alternatives the shorter payback wins.
- **Traps and conventions:** table and formula differ in the second decimal; take the nearer option.
- **Sanity check:** discounted payback exceeds simple payback.

### Pattern 7. Benefit-cost ratio

- **Spot it:** government project, benefits, disbenefits, "benefit-cost ratio", "benefits over costs".
- **3-Minute Steps:**
  1. Put $B$, $D$, $C$ on one basis; $C=P(A/P,i,n)-S(A/F,i,n)+\text{O\&M}$.
  2. $B/C=(B-D)/C$; modified (Mandawe): $(B-D-\text{O\&M})/\text{capital recovery}$.
  3. "Benefits over costs" as an amount: $B-D-C$.
  4. Two projects: $\Delta B/\Delta C\ge1$ takes the costlier.
- **Traps and conventions:** disbenefits are subtracted from benefits. Conventional and modified differ in size (1.45 against 1.83, Example 23), not in verdict.
- **Sanity check:** $B/C>1\iff B-D-C>0$.

### Pattern 8. Definition questions

| Question about | Answer |
|---|---|
| MARR | a policy decision of management |
| NPW of projects of different life | invalid over different time periods |
| Equal PW, unequal lives | different equivalent uniform annual cash flows |
| Best method for unequal lives | equivalent uniform annual cost |
| Safe IRR | conventional cash flow: investment, then yearly receipts |
| Payback, payout | investment (less salvage by Mandawe) over net annual cash flow |
| Accounting rate of return | annual net profit over investment |
| Benefit-cost ratio | annual benefits over annual costs (revenues over expenses) |

---

## Appendix A. Formula sheet

**Notation.** As in [[Time Value of Money, Interest and Cash Flow Equivalence]]; also $S$ salvage, $CR$ capital recovery, $EUAC$ equivalent uniform annual cost, $CC$ capitalized cost, $B$, $D$, $C$ benefits, disbenefits and costs, $i^*$ internal rate of return, $\varepsilon$ external reinvestment rate.

| Quantity | Relation | Source |
|---|---|---|
| Present worth | $PW=\sum C_t(1+i)^{-t}$ | Capote & Mandawe pp. 330-332 |
| Future worth | $FW=\sum C_t(1+i)^{n-t}=PW(F/P,i,n)$ | Capote & Mandawe pp. 332-333 |
| Annual worth | $AW=PW(A/P,i,n)=FW(A/F,i,n)$ | Blank & Tarquin Ch. 6 |
| Capital recovery | $CR=P(A/P,i,n)-S(A/F,i,n)=(P-S)(A/P,i,n)+Si=(P-S)(A/F,i,n)+Pi$ | Capote & Mandawe pp. 331, 334 |
| EUAC | $CR+$ annual operating costs | Capote & Mandawe p. 334 |
| Capitalized cost | $CC=P_0+A/i+R(A/F,i,k)/i=EUAC/i$ | Blank & Tarquin Ch. 5 |
| IRR | $\sum C_t(1+i^*)^{-t}=0$ | Blank & Tarquin Ch. 7 |
| Interpolation | $i=i_1+(i_2-i_1)\dfrac{PW_1}{PW_1-PW_2}=i_1+(i_2-i_1)\dfrac{f_1-f}{f_1-f_2}$ | Blank & Tarquin Ch. 7 |
| Roots | at most the number of sign changes of $C_0,\dots,C_n$ | Blank & Tarquin Ch. 7 |
| ERR | $\left[\dfrac{\sum R_t(1+\varepsilon)^{n-t}}{\sum K_t(1+\varepsilon)^{-t}}\right]^{1/n}-1$ | Blank & Tarquin Ch. 7 |
| Accounting ROR | $\dfrac{\text{net annual profit}}{\text{total investment}}$ | Capote & Mandawe p. 334 |
| $\Delta$ROR | root of $PW_{\text{larger}}-PW_{\text{smaller}}=0$; unequal lives: rate equating the EUACs | Blank & Tarquin Ch. 8 |
| Simple payback | $\text{investment}/\text{net annual cash flow}$; Mandawe: $(\text{investment}-S)/\text{net annual cash flow}$ | Capote & Mandawe p. 334 |
| Discounted payback | $n=-\ln[1-Pi/A]/\ln(1+i)$ | Blank & Tarquin Ch. 5 |
| Conventional B/C | $\dfrac{B-D}{C_{\text{cap}}+C_{\text{O\&M}}}$ | Blank & Tarquin Ch. 9 |
| Modified B/C | $\dfrac{B-D-C_{\text{O\&M}}}{C_{\text{cap}}}$; Mandawe $\dfrac{B-C_m}{C}$ | Capote & Mandawe pp. 335-336 |
| Incremental B/C | $\dfrac{\Delta(B-D)}{\Delta C}\ge1$ | Blank & Tarquin Ch. 9 |

---

## Appendix B. Board traps

1. **Different lives:** PW over own lives is invalid; use annual cost, the LCM, or a study period with market values.
2. **Replacements inside the LCM:** the wood roof renewed at year 10 has two purchases in a 20-year PW.
3. **Salvage value** enters through $S(A/F,i,n)$, $S(P/F,i,n)$ or $+Si$; it never reduces maintenance.
4. **Two rates in one problem:** loan interest on the capital, sinking-fund rate for the deposit (Example 10).
5. **Rate of return, two meanings:** profit over investment (no life) against the rate that makes PW zero.
6. **Highest IRR** among mutually exclusive alternatives is not the answer; the increment decides, formed larger minus smaller.
7. **Several sign changes:** a root may not exist or may not be unique (Example 16 has two; self-check 3 none).
8. **Interpolation** between rates one or two points apart; the result runs slightly high.
9. **Payback with salvage:** Mandawe deducts it, the plain definition makes no deduction.[^mandawe-payout] Table and closed form of discounted payback differ in the second decimal.[^dpb-form]
10. **B/C type:** conventional and modified differ in size, never in verdict; Mandawe's is the modified type.[^mandawe-bc]
11. **Disbenefits** are subtracted from benefits, not added to costs.[^disbenefit]
12. **Ratio or difference:** "benefit-cost ratio" is a ratio; "benefits over costs" in some stems is $B-D-C$ (Example 22).
13. **Mandawe's ROR method** is a return on investment after sinking-fund depreciation, close to but not equal to the IRR.[^mandawe-ror]

---

## Appendix C. Source index

**Table 1. Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 12 (PDF pages of the staged copy; printed page in brackets).**

| PDF page | Content | Used in |
|---|---|---|
| 176 [329-330] | List of basic methods; start of the P270,000 example | Sections 1, 2; Example 1 |
| 177 [331-332] | ROR method (23.70 %), annual worth method, PW method with diagrams | Examples 1, 15 |
| 178 [333-334] | FW method; present economy, rate of return, payout period, annual cost | Sections 4, 5, 7, 10; Examples 7, 18 |
| 179 [335-336] | FW note; benefit-cost ratio | Section 11; Example 23 |
| 175, 179 [327-328, 335-336] | Depreciation methods; break-even analysis | Not used here ([[Depreciation, Depletion and Taxes]], [[Replacement, Breakeven and Risk]]) |

**Table 2. Standard texts** (chapter-level; page numbers were not checked in the cloud and chapter numbers may differ by edition). Blank & Tarquin, *Engineering Economy*, Ch. 5 to 9 (Sections 1 to 11). Sullivan, Wicks & Koelling, *Engineering Economy*, Ch. 5, 7, 9 (Sections 1, 3, 8, 9, 11). Sta. Maria, *Engineering Economy* (Philippine usage): rate of return, annual cost, benefit-cost, payback (Sections 5, 7, 10, 11).

[^mandawe-pw]: The printed PW of the inflows is P506,370; the correct value is $185\,400(2.68928)+27\,000(0.32768)=507\,439.87$, so the printed figure is 1,070 low. The printed outflow, P516,880, is correct to the nearest ten (516,875.90). The conclusion is unchanged. *(Capote & Mandawe pp. 331-332)*

[^truck-key]: Four-place factors give $P=7\,158$; a listed answer a few pesos from P7,157 is the same result under different rounding.

[^mandawe-fw]: The printed FW of the outflows is P1,577,390; the exact value is P1,577,380.08. The printed inflow formula reads "185,00" where 185,400 is meant; the printed total P1,548,580 agrees with the exact 1,548,583.59 to the nearest ten. *(Capote & Mandawe pp. 332-333)*

[^ice-round]: Rounded to whole pesos, the annual costs are P241,739 and P275,744.

[^mandawe-ror]: Mandawe's 23.70 % divides the net profit after sinking-fund depreciation at the required 25 % by the investment. The IRR (PW of the net flows equal to zero) is 23.34 %. Both are below 25 %, and the printed 23.70 % is correct for the method stated. *(Capote & Mandawe pp. 330-331)*

[^mandawe-payout]: Mandawe's payout period is $(\text{investment}-\text{salvage})/\text{net annual cash flow}$ *(Capote & Mandawe p. 334)*. The textbook definition (Blank & Tarquin Ch. 5) has no salvage deduction. Both forms appear in Philippine review material; this pack follows Mandawe when a payout-period stem states a salvage value and shows the plain figure beside it. A convention split, not a physics question.

[^dpb-form]: Interpolating within the payback year gives $2+1\,515.37/9\,129.46=2.17$ years in Example 19; the closed form $-\ln(0.70)/\ln(1.18)=2.15$ years spreads the flows continuously over each year. They agree when the payback falls at a year end. Where options are listed to two decimals, work both and take the nearer.

[^mandawe-bc]: Mandawe writes $B/C=(B-C_m)/C$ with $C$ the annual capital recovery and calls it the benefit-cost ratio *(Capote & Mandawe p. 336)*. In Blank and Tarquin's terms that is the **modified** ratio; the **conventional** ratio puts O&M in the denominator. The two agree on accept or reject and differ in size (Example 23). Use the type the stem names, and Mandawe's form when the stem uses his data layout (first cost, salvage, O&M, annual benefit).

[^disbenefit]: Blank and Tarquin subtract disbenefits from benefits; some texts add them to the costs. The ratios differ (1.43 against 1.27 in Example 22(a)) but the verdict agrees, since $(B-D)/C>1$ and $B/(C+D)>1$ are both the inequality $B-D>C$. This pack subtracts. Mandawe does not treat disbenefits.
