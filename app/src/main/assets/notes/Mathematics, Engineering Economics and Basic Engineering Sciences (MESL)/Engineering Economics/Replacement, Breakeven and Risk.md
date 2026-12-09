---
type: reading-pack
area: Mathematics, Engineering Economics and Basic Engineering Sciences
subject: Engineering Economics
semester: 3rd Year - 1st Semester
topic: "Engineering economy: costs & decisions"
subtopic:
  - Cost concepts
  - Alternatives & rate of return
concepts:
  - Defender, challenger, sunk cost, outsider viewpoint, trade-in value
  - Economic service life by minimum EUAC, one-year-later marginal cost
  - Cost-volume-profit analysis, breakeven units and sales, margin of safety
  - Breakeven between two alternatives, make or buy, breakeven in time
  - One-variable sensitivity, spider plot, tornado diagram, scenarios
  - Real and actual dollars, combined rate i_f = i + f + if, deflating cash flows
  - Expected value, decision trees, Monte Carlo simulation
sources:
  - "Capote & Mandawe, Engineering Mathematics & Sciences, Ch. 12 Engineering Economics, break-even analysis (book pp. 335-336; PDF p. 179)"
  - "Blank & Tarquin, Engineering Economy, chapters on replacement analysis, breakeven analysis, effects of inflation and risk (chapters only)"
  - "Sullivan, Wicks & Koelling, Engineering Economy, chapters on replacement, inflation, sensitivity and risk (chapters only)"
  - "Sta. Maria, Engineering Economy (Philippine usage; chapter-level reference)"
status: unread
board-subject: MESL
tags:
  - Engineering-economics
  - Replacement-analysis
  - Breakeven
  - Sensitivity
  - Inflation
  - Risk
needs:
  - "[[Evaluating Engineering Alternatives]]"
  - "[[Depreciation, Depletion and Taxes]]"
---

# Replacement, Breakeven and Risk

> [!abstract] Overview
> - **Section 1 (Replacement):** defender, challenger, sunk cost, outsider viewpoint, trade-in, economic service life by minimum EUAC, one-year-later marginal cost.
> - **Section 2 (Cost-volume-profit):** breakeven units and sales, margin of safety, profit at a given output, "minimum number of units" problems.
> - **Section 3:** breakeven between alternatives, make or buy, breakeven in time.
> - **Section 4 (Sensitivity):** one-variable sensitivity, spider plot, tornado diagram, scenarios.
> - **Section 5 (Inflation):** real and actual pesos, $i_f=i+f+if$, the two board readings of "adjusted for inflation".
> - **Section 6 (Uncertainty):** expected value, drawn decision tree, seeded Monte Carlo simulation.
> - **Worked examples:** twenty-one, in pesos. The Solving Guide and Appendices A to C close the pack.

**Sources.** The paged source is Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 12 *Engineering Economics*, whose break-even page (book pp. 335 to 336, PDF p. 179 of the staged copy) is cited *(Capote & Mandawe p. 335)*. The reviewer treats break-even in a few lines and has nothing on replacement, sensitivity, inflation or risk, so those sections follow standard engineering-economy texts (Blank and Tarquin; Sullivan, Wicks and Koelling; Sta. Maria) cited by chapter only. Worked examples are board-style problems built on the relations of the section they sit in.

**How to read this pack.** Section 1 needs a table computed year by year. Sections 2 and 3 are single-equation problems whose difficulty is choosing which costs are fixed and which vary with output. Sections 4 to 6 treat a number that is estimated badly (sensitivity), stated in the wrong money (inflation) or really a probability distribution (risk). Notation and factor symbols are those of [[Time Value of Money, Interest and Cash Flow Equivalence]]: $P$, $F$, $A$, $G$, $g$, $i$, $n$ and factors written $(X/Y,i,n)$.

**Assumed background.** The factors $(F/P)$, $(P/F)$, $(A/P)$, $(A/F)$, $(P/A)$, $(F/A)$, $(A/G)$ and the geometric-series present worth of [[Time Value of Money, Interest and Cash Flow Equivalence]]; the comparison methods (present worth, annual worth, rate of return) of [[Evaluating Engineering Alternatives]]; book value and salvage value from [[Depreciation, Depletion and Taxes]]; and elementary probability ([[Engineering Data Analysis Overview]]). Power-plant uses of the same ideas are in [[Power Plant Economics]].

---

## 1. Replacement analysis

A **replacement study** asks whether an asset already owned should be kept in service or retired in favor of a new one. The question is a comparison of alternatives, so everything in [[Evaluating Engineering Alternatives]] applies. What is new is the treatment of the asset already owned, whose history tempts the analyst into the wrong numbers *(Blank & Tarquin, replacement analysis chapter; Sullivan et al., replacement chapter)*.

### 1.1 Defender, challenger and the outsider viewpoint

> [!info] Defender and challenger
> The **defender** is the asset currently in service. The **challenger** is the best available replacement. A replacement study decides between continuing with the defender and buying the challenger. Either alternative may be compared on its own remaining or full life, whichever the data allow.
>
> *(Blank & Tarquin, replacement analysis chapter)*

> [!info] Sunk cost and the outsider viewpoint
> A **sunk cost** is money already spent and unrecoverable by any decision made now. In a replacement study the sunk cost of the defender is the difference between its book value and what it can actually be sold for today. The **outsider viewpoint** treats the analyst as a stranger who owns neither machine and must buy either one: the defender's first cost is its **current market value**, not its purchase price and not its book value.
>
> Formula: $\text{sunk cost}=\text{book value}-\text{market value}$ (positive when the asset is worth less than its books say)
>
> Units: pesos.
>
> *(Blank & Tarquin, replacement analysis chapter; Sullivan et al., replacement chapter)*

The reason is simple arithmetic of the future. The choice is between two **future** streams of cost. Keeping the defender means giving up the cash it would bring today; that cash is its opportunity cost and is the investment made in keeping it. The original price and the accumulated depreciation changed nothing that is still to come, so they are excluded.

> [!tip] Quick fact
> - Defender first cost for the analysis = **market value now** (not book value, not original price).
> - Sunk cost = book value $-$ market value, **ignored**.

**Trade-in value.** A dealer's trade-in allowance is a **price concession** and may exceed the market value of the defender. The excess is a discount on the challenger and is not extra value in the defender. The defender is still valued at what the open market would pay, and the challenger is charged at its list price less that discount, so the difference in investment between the alternatives is the same whichever way the allowance is split *(Sullivan et al., replacement chapter)*.

> [!example] Worked Example 1. Sunk cost, trade-in and the outsider viewpoint
> A machine bought four years ago has a book value of P350,000 and could be sold on the open market today for P220,000. It will serve five more years with operating cost of P95,000 per year and a salvage value of P40,000 at the end of year 5. A challenger lists at P900,000 and the dealer offers a trade-in allowance of P300,000 for the old machine. The challenger lasts 10 years, with operating cost of P40,000 per year and a salvage value of P120,000. Money is worth 12 %. (a) What is the sunk cost, and what is the true price of the challenger? (b) Compare the equivalent uniform annual costs, assuming each alternative can be repeated. (c) Show what the comparison would be if the book value were wrongly used.
>
> **Basis.** Outsider viewpoint. Own board-style example built on the relations of Section 1.1 and the factors of [[Time Value of Money, Interest and Cash Flow Equivalence]]; equal-life comparison by repetition of each alternative (EUAC over its own life).
>
> **(a) Sunk cost and true price**
>
> Sunk cost $=350\,000-220\,000=130\,000$
>
> Allowance in excess of market value $=300\,000-220\,000=80\,000$
>
> True challenger price $=900\,000-80\,000=820\,000$ (cash paid $600\,000$ plus the P220,000 the defender could have brought)
>
> **(b) EUAC of the defender** ($n=5$)
>
> $(A/P,12\%,5)=0.277410$ and $(A/F,12\%,5)=0.157410$
>
> $\text{EUAC}_D=220\,000(0.277410)-40\,000(0.157410)+95\,000$
>
> $\text{EUAC}_D=61\,030.14-6\,296.39+95\,000=149\,733.75$
>
> **EUAC of the challenger** ($n=10$)
>
> $(A/P,12\%,10)=0.176984$ and $(A/F,12\%,10)=0.056984$
>
> $\text{EUAC}_C=820\,000(0.176984)-120\,000(0.056984)+40\,000$
>
> $\text{EUAC}_C=145\,127.01-6\,838.10+40\,000=178\,288.91$
>
> **(c) The book-value error**
>
> $\text{EUAC}_D=350\,000(0.277410)-6\,296.39+95\,000=185\,797.02$
>
> This exceeds $178\,288.91$, so the wrong first cost would reverse the decision.
>
> > [!success] Answer
> > (a) **Sunk cost P130,000; true challenger price P820,000.** (b) **EUAC of the defender P149,733.75 against P178,288.91 for the challenger: keep the defender.** (c) Using the P350,000 book value gives P185,797.02 for the defender and wrongly selects the challenger.

![[15.4-01-replacement-viewpoints.png|520]]
*Fig. 1. Cash flows of Example 1 from the outsider viewpoint, in P thousand. The defender is charged its P220,000 market value at $t=0$; the challenger its net price of P820,000.*

> [!note] What the board tests
> The board asks the vocabulary directly (the existing equipment is the **defender**, the new one the **challenger**) and the sunk-cost arithmetic: a machine bought for P120,000, depreciated straight line to a salvage value of P10,000 over 10 years, and sold now for P30,000 after 5 years has book value $120\,000-5(11\,000)=65\,000$ and a sunk cost of $65\,000-30\,000=35\,000$.

### 1.2 Economic service life

Replacement studies compare a defender against a challenger whose **life is a choice**. A machine that is kept longer spreads its first cost over more years, but its operating cost rises and its resale value falls. There is a holding period at which the equivalent annual cost is smallest, and it is the right life to assume for the challenger.

> [!info] Economic service life (ESL)
> The **economic service life** of an asset is the number of years $k^*$ that minimizes its equivalent uniform annual cost. At $k^*$ the cost per year of owning and operating the asset is the lowest the asset can achieve, and that minimum $\text{EUAC}^*$ is the cost used when it is a challenger.
>
> Formula: $\text{EUAC}_k=(P-S_k)(A/P,i,k)+iS_k+\text{AOC}_k$, equivalently $P(A/P,i,k)-S_k(A/F,i,k)+\text{AOC}_k$
>
> Units: pesos per year.
>
> *(Blank & Tarquin, replacement analysis chapter; Sullivan et al., replacement chapter)*

Here $P$ is the first cost, $S_k$ the market (salvage) value at the end of year $k$, and $\text{AOC}_k$ the equivalent annual operating cost over the first $k$ years. When operating cost grows by a constant increment $G$ from a first-year value $M_1$, $\text{AOC}_k=M_1+G(A/G,i,k)$. The first term of the formula, **capital recovery**, falls with $k$; the second, the **average operating cost**, rises with $k$; their sum is U-shaped.

> [!example] Worked Example 2. Economic service life of a machine
> A machine costs P600,000. Its market value at the end of years 1 to 8 is P420,000, P330,000, P260,000, P200,000, P150,000, P100,000, P60,000 and P30,000. The operating cost is P50,000 in year 1 and rises by P20,000 each year. Money is worth 10 %. Find the economic service life and its EUAC.
>
> **Basis.** Own board-style example on the formula above; end-of-year flows, operating cost increasing by a uniform gradient $G=20\,000$ from $M_1=50\,000$.
>
> **Worked value at $k=6$**
>
> $(A/P,10\%,6)=0.229607$, $(A/F,10\%,6)=0.129607$, $(A/G,10\%,6)=2.223557$
>
> Capital recovery $=600\,000(0.229607)-100\,000(0.129607)=137\,764.43-12\,960.74=124\,803.69$
>
> Average operating cost $=50\,000+20\,000(2.223557)=94\,471.14$
>
> $\text{EUAC}_6=124\,803.69+94\,471.14=219\,274.83$
>
> **Table for every holding period**
>
> | $k$ | $S_k$ | Operating cost in year $k$ | Capital recovery | Average operating cost | $\text{EUAC}_k$ |
> |---|---|---|---|---|---|
> | 1 | 420,000 | 50,000 | 240,000.00 | 50,000.00 | 290,000.00 |
> | 2 | 330,000 | 70,000 | 188,571.43 | 59,523.81 | 248,095.24 |
> | 3 | 260,000 | 90,000 | 162,719.03 | 68,731.12 | 231,450.15 |
> | 4 | 200,000 | 110,000 | 146,188.32 | 77,623.36 | 223,811.68 |
> | 5 | 150,000 | 130,000 | 133,708.87 | 86,202.52 | 219,911.39 |
> | **6** | **100,000** | **150,000** | **124,803.69** | **94,471.14** | **219,274.83** |
> | 7 | 60,000 | 170,000 | 116,918.97 | 102,432.30 | 219,351.27 |
> | 8 | 30,000 | 190,000 | 109,843.09 | 110,089.57 | 219,932.66 |
>
> > [!success] Answer
> > **Economic service life 6 years; $\text{EUAC}^*=$ P219,274.83 per year.** The curve is very flat: keeping the machine 5 or 7 years costs less than 0.3 % more per year.

![[15.4-02-esl-euac-curves.png|520]]
*Fig. 2. Capital recovery, average operating cost and total EUAC for Example 2. The minimum is at $k=6$.*

### 1.3 The one-year-later marginal cost method

The table of Example 2 needs one EUAC per holding period. The **marginal cost** method reaches the same $k^*$ with one number per year, and it is the form used when the defender is kept for a single year at a time.

> [!info] Marginal cost of keeping an asset one more year
> The **marginal cost** of year $k$ is the extra cost of holding the asset from the end of year $k-1$ to the end of year $k$: the loss in market value, the interest forgone on the money tied up in the asset, and the year's operating cost.
>
> Formula: $\text{MC}_k=(S_{k-1}-S_k)+iS_{k-1}+M_k$, with $S_0=P$ for a new asset
>
> Units: pesos for the year.
>
> *(Blank & Tarquin, replacement analysis chapter; Sullivan et al., replacement chapter)*

**Why it finds the ESL.** The $\text{EUAC}_k$ is the annual equivalent of the first $k$ marginal costs: $\text{EUAC}_k=\left[\sum_{t=1}^{k}\text{MC}_t(1+i)^{-t}\right](A/P,i,k)$. A running average falls while the new item is below it and rises when the new item is above it, so $\text{EUAC}$ is smallest where $\text{MC}_k$ crosses it from below. In Example 2 that is between years 6 and 7.

**Rule.** Keep the asset while $\text{MC}_{k+1}<\text{EUAC}_k$, and retire it at the first year in which $\text{MC}_{k+1}$ exceeds $\text{EUAC}_k$.

> [!example] Worked Example 3. Marginal costs for the machine of Example 2
> Compute the marginal cost of each year for the machine of Example 2 and confirm the economic service life.
>
> **Basis.** $P=600\,000$, $i=10\%$, the market values and operating costs of Example 2.
>
> **Years 1 and 7** (with $S_0=P=600\,000$)
>
> $\text{MC}_1=(600\,000-420\,000)+0.10(600\,000)+50\,000=290\,000$
>
> $\text{MC}_7=(S_6-S_7)+0.10S_6+M_7=(100\,000-60\,000)+0.10(100\,000)+170\,000=220\,000$
>
> | Year $k$ | $S_{k-1}-S_k$ | $iS_{k-1}$ | $M_k$ | $\text{MC}_k$ | $\text{EUAC}_k$ |
> |---|---|---|---|---|---|
> | 1 | 180,000 | 60,000 | 50,000 | 290,000 | 290,000.00 |
> | 2 | 90,000 | 42,000 | 70,000 | 202,000 | 248,095.24 |
> | 3 | 70,000 | 33,000 | 90,000 | 193,000 | 231,450.15 |
> | 4 | 60,000 | 26,000 | 110,000 | 196,000 | 223,811.68 |
> | 5 | 50,000 | 20,000 | 130,000 | 200,000 | 219,911.39 |
> | 6 | 50,000 | 15,000 | 150,000 | 215,000 | 219,274.83 |
> | 7 | 40,000 | 10,000 | 170,000 | 220,000 | 219,351.27 |
> | 8 | 30,000 | 6,000 | 190,000 | 226,000 | 219,932.66 |
>
> $\text{MC}_6=215\,000<\text{EUAC}_5=219\,911$ and $\text{MC}_7=220\,000>\text{EUAC}_6=219\,275$, so the minimum is at $k=6$.
>
> > [!success] Answer
> > **The marginal cost first exceeds the running EUAC in year 7, so the economic service life is 6 years, matching Example 2.**

![[15.4-03-marginal-cost-vs-euac.png|520]]
*Fig. 3. One-year-later marginal cost against EUAC for Example 3. The marginal cost crosses the EUAC curve at its minimum.*

### 1.4 Keeping or replacing the defender

When the defender has only a short remaining life, or its costs rise from year to year, the comparison is made year by year against the challenger's best cost.

> [!info] Replacement rule
> Let $\text{EUAC}^*_C$ be the minimum EUAC of the challenger (at its ESL). The defender's marginal cost in each additional year of service is computed from its **current market value** with the formula of Section 1.3. Keep the defender while its marginal cost is below $\text{EUAC}^*_C$; replace it at the end of the last year in which that is true.
>
> *(Blank & Tarquin, replacement analysis chapter; Sullivan et al., replacement chapter)*

The rule assumes that the challenger, or an equal successor, is available at the same cost and performance whenever wanted.

> [!example] Worked Example 4. How many more years to keep the defender
> The machine of Example 2 is the challenger ($\text{EUAC}^*_C=219\,274.83$ at 6 years). The existing machine can be sold for P200,000 now, and for P150,000, P105,000, P70,000, P40,000 and P20,000 at the end of the next five years. Its operating cost in those years is P130,000, P150,000, P190,000, P215,000 and P245,000. Money is worth 10 %. For how long should it be kept?
>
> **Basis.** Outsider viewpoint: the defender is charged its P200,000 market value. The challenger or an equal one is available at any time.
>
> **Marginal cost of each additional year**
>
> $\text{MC}_1=(200\,000-150\,000)+0.10(200\,000)+130\,000=50\,000+20\,000+130\,000=200\,000$
>
> $\text{MC}_2=(150\,000-105\,000)+0.10(150\,000)+150\,000=45\,000+15\,000+150\,000=210\,000$
>
> $\text{MC}_3=(105\,000-70\,000)+0.10(105\,000)+190\,000=35\,000+10\,500+190\,000=235\,500$
>
> $\text{MC}_4=(70\,000-40\,000)+0.10(70\,000)+215\,000=252\,000$
>
> $\text{MC}_5=(40\,000-20\,000)+0.10(40\,000)+245\,000=269\,000$
>
> **Compare each with $\text{EUAC}^*_C=219\,274.83$**
>
> | Additional year | $\text{MC}$ | Against $219\,275$ | Decision |
> |---|---|---|---|
> | 1 | 200,000 | below | keep |
> | 2 | 210,000 | below | keep |
> | 3 | 235,500 | above | replace |
>
> **Check by EUAC of keeping two years**
>
> $\left[200\,000(1.10)^{-1}+210\,000(1.10)^{-2}\right](A/P,10\%,2)=355\,371.90(0.576190)=204\,761.90$
>
> which is below $219\,274.83$.
>
> > [!success] Answer
> > **Keep the defender for 2 more years and replace it at the end of year 2.** Its marginal cost rises above the challenger's best annual cost in the third year.

![[15.4-04-defender-marginal-cost.png|520]]
*Fig. 4. Marginal cost of each additional defender year against the challenger's $\text{EUAC}^*$ (Example 4), in P thousand.*

---

## 2. Cost-volume-profit (breakeven) analysis

**Breakeven analysis** finds the output at which income equals cost. Below it the operation loses money, above it the operation earns a profit. The method needs one simplification: costs are split into those that do **not** change with output over the period considered and those that change **in proportion to** it, as defined in Section 1.4 of [[Time Value of Money, Interest and Cash Flow Equivalence]] *(Capote & Mandawe p. 335; Blank & Tarquin, breakeven analysis chapter)*.

### 2.1 The breakeven point

> [!info] Break-even point
> The **break-even point** is the value of a variable for which the costs of two alternatives are equal. In a single operation it is the output at which income equals expenses.
>
> Income: $I=px$, with $p$ the selling price per unit and $x$ the number of units.
>
> Expenses: $E=C_F+vx$, with $v=$ material cost per unit $+$ labor cost per unit $+$ variable overhead per unit, and $C_F$ the fixed cost.
>
> Break-even: $I=E$, so $x_{BE}=\dfrac{C_F}{p-v}$
>
> Units: units per period; pesos per period for sales.
>
> *(Capote & Mandawe p. 335, break-even point, income and expenses)*

The quantity $p-v$ is the **contribution margin** per unit: each unit sold contributes that much toward covering the fixed cost, and once the fixed cost is covered it is profit. Equivalent forms are the **contribution margin ratio** $\text{CM}=(p-v)/p$ and the break-even sales $S_{BE}=px_{BE}=C_F/\text{CM}$. When variable cost is stated as a fraction $r$ of sales, $S_{BE}=C_F/(1-r)$.

![[15.4-05-breakeven-chart.png|520]]
*Fig. 5. Break-even chart of Example 6: income, fixed cost, variable cost and total cost against output. The shaded wedge left of the intersection is loss; right of it, profit.*

> [!tip] Quick fact
> - $x_{BE}=C_F/(p-v)$; $S_{BE}=C_F/\text{CM}$ with $\text{CM}=(p-v)/p$.
> - Profit at output $x$: $\text{Profit}=(p-v)x-C_F$.
> - **Margin of safety** $=x-x_{BE}$ units, or $(x-x_{BE})/x$ as a fraction of actual sales.
> - **Fixed**: rent, insurance, property taxes, supervision, depreciation. **Variable**: direct material, direct labor, supplies.

> [!example] Worked Example 5. Profit, margin of safety and target profit
> A plant has an annual capacity of 6,000 units, sells at P380 per unit, has a variable cost of P140 per unit and fixed costs of P600,000 per year. It is running at 75 % of capacity. Find (a) the break-even units, sales and percentage of capacity, (b) the profit now, (c) the margin of safety, and (d) the output for a profit of P300,000.
>
> **Basis.** Linear costs; everything produced is sold. Own board-style example.
>
> **(a) Break-even**
>
> $p-v=380-140=240$ per unit
>
> $x_{BE}=\dfrac{600\,000}{240}=2\,500$ units
>
> $S_{BE}=2\,500(380)=950\,000$ per year, or $\dfrac{2\,500}{6\,000}=41.7\ \%$ of capacity
>
> **(b) Profit at 75 % of capacity**
>
> $x=0.75(6\,000)=4\,500$ units
>
> $\text{Profit}=240(4\,500)-600\,000=480\,000$
>
> **(c) Margin of safety**
>
> $4\,500-2\,500=2\,000$ units, or $\dfrac{2\,000}{4\,500}=44.4\ \%$ of sales; in pesos $380(4\,500)-950\,000=760\,000$
>
> **(d) Target profit of P300,000**
>
> $x=\dfrac{600\,000+300\,000}{240}=3\,750$ units
>
> > [!success] Answer
> > (a) **2,500 units, P950,000 of sales, 41.7 % of capacity.** (b) **P480,000 profit.** (c) **2,000 units (44.4 %).** (d) **3,750 units.**

![[15.4-06-profit-line-margin-of-safety.png|520]]
*Fig. 6. Profit against units sold for Example 5. The line starts at $-C_F$ and crosses zero at the break-even output.*

> [!example] Worked Example 6. Break-even from unit costs (Capote and Mandawe form)
> A product sells for P95. Material costs P35, labor P22 and variable overhead P13 per unit; fixed costs are P840,000 per year. Find the break-even output and sales, the profit at 40,000 units and the result at 25,000 units.
>
> **Basis.** The relations $I=px$ and $E=Mx+Lx+Vx+C_F$ of *(Capote & Mandawe p. 335)*, with the numbers of this example.
>
> **Variable cost and margin**
>
> $v=35+22+13=70$ per unit
>
> $p-v=95-70=25$ per unit
>
> **Break-even**
>
> $x_{BE}=\dfrac{840\,000}{25}=33\,600$ units
>
> $S_{BE}=33\,600(95)=3\,192\,000$
>
> **At 40,000 and 25,000 units**
>
> $\text{Profit}=25(40\,000)-840\,000=160\,000$
>
> $\text{Result}=25(25\,000)-840\,000=-215\,000$
>
> > [!success] Answer
> > **Break-even 33,600 units (P3,192,000 of sales); profit P160,000 at 40,000 units; loss P215,000 at 25,000 units.**

> [!note] Variable cost as a fraction of sales
> With variable costs at 62 % of sales and fixed costs of P340,000, $S_{BE}=340\,000/(1-0.62)=894\,736.84$, and sales of P1,100,000 give a profit of $1\,100\,000(0.38)-340\,000=78\,000$.

### 2.2 Cost data given at two output levels

The board often states total cost at two outputs and asks for the fixed cost or the cost per unit. The two points define a line: the **slope** is the **incremental (variable) cost per unit** and the intercept is the fixed cost.

> [!example] Worked Example 7. Fixed and incremental cost from two outputs
> The total cost of producing 400 units is P14,500 and of producing 650 units is P19,500. Find the incremental cost per unit, the fixed cost, the average cost at 650 units, and the output that costs P10,000.
>
> **Basis.** Linear total cost over the range, $C=C_F+vx$.
>
> $v=\dfrac{19\,500-14\,500}{650-400}=\dfrac{5\,000}{250}=20$ per unit
>
> $C_F=14\,500-20(400)=6\,500$
>
> Average cost at 650 units $=\dfrac{19\,500}{650}=30.00$
>
> Output for P10,000: $x=\dfrac{10\,000-6\,500}{20}=175$ units
>
> > [!success] Answer
> > **Incremental cost P20 per unit; fixed cost P6,500; average cost P30 per unit at 650 units; 175 units cost P10,000.**

### 2.3 The "minimum number of units" problems

A common board form lists several fixed items and asks for the **minimum** number of units to sell. Three conventions decide the answer.

1. **Add every item that does not change with volume**, including salaries, rent, utilities and depreciation, into one fixed cost.
2. **A conditional cost** (a bonus or overtime that applies only if sales reach a stated level) is added only if the break-even sales exceed that level. Test it after computing.
3. **Round up.**[^round-up] A fractional unit cannot be sold, so the minimum number is the next whole unit, unless every option is the same rounded value (a reviewer's tolerance of one or two units), in which case choose the option nearest the calculated value.

> [!example] Worked Example 8. Minimum number of units with a conditional bonus
> A small dairy has fixed expenses (rent, utilities and so on) of P60,000 per year. Its two full-time employees earn P24,000 each per year, and a part-time employee earns P12,000 plus a bonus of P5,000 if annual sales reach P150,000. The product costs P5 per liter to produce and sells for P9. What is the minimum number of liters to sell per year to break even?
>
> **Basis.** Own board-style example, the same structure as the board's ice-cream-store problems. Costs per liter are variable; the wage items are fixed.
>
> **Fixed cost without the bonus**
>
> $C_F=60\,000+2(24\,000)+12\,000=120\,000$
>
> **Trial**
>
> $x=\dfrac{120\,000}{9-5}=30\,000$ liters, whose sales are $30\,000(9)=270\,000$, above $150\,000$, so the bonus applies.
>
> **Fixed cost with the bonus**
>
> $C_F=120\,000+5\,000=125\,000$
>
> $x_{BE}=\dfrac{125\,000}{4}=31\,250$ liters
>
> Check: sales $=31\,250(9)=281\,250>150\,000$, so the bonus applies and the result stands.
>
> > [!success] Answer
> > **31,250 liters per year.** Leaving out the bonus gives 30,000 liters, which would lose P5,000 at that volume.

> [!note] What the board tests
> Steel-drum, chair, forging, gear, motor and ice-cream-store problems share one structure: fixed cost divided by $(p-v)$, for example $10\,000/(4-2)=5\,000$. Problems that give **capacity and efficiency** ask for the profit at that output, not for the break-even.

---

## 3. Breakeven between alternatives, make or buy, and breakeven in time

The break-even **point of two alternatives** is the value of one variable at which their costs are equal *(Capote & Mandawe p. 335)*. For two alternatives with fixed and variable costs, set the total costs equal and solve for the output.

### 3.1 Two cost lines

$$C_1=C_{F1}+v_1x\qquad C_2=C_{F2}+v_2x\qquad x^*=\dfrac{C_{F1}-C_{F2}}{v_2-v_1}$$

The alternative with the lower fixed cost wins at low volume; the one with the lower variable cost wins above $x^*$.

> [!example] Worked Example 9. Two machines compared by annual cost
> Company A has fixed expenses of P24,000 per year and a variable cost of P0.03 per unit. Company B has fixed expenses of P9,000 per year and a variable cost of P0.06 per unit. At what annual output do they cost the same?
>
> **Basis.** Own numbers for a board form (the board states it for two companies producing the same unit).
>
> $24\,000+0.03x=9\,000+0.06x$
>
> $x=\dfrac{24\,000-9\,000}{0.06-0.03}=500\,000$ units per year
>
> Each costs $24\,000+0.03(500\,000)=39\,000$
>
> > [!success] Answer
> > **500,000 units per year at a cost of P39,000;** above it Company A (lower variable cost) is cheaper.

When the alternatives involve **capital**, the fixed cost of each is its annual capital recovery plus fixed operating cost, so that the two are on the same annual basis. This is the annual-worth method of [[Evaluating Engineering Alternatives]] applied to a cost line instead of a single point.

> [!example] Worked Example 10. Break-even volume between a semi-automatic and a manual process
> Process 1 costs P900,000, lasts 8 years, has a salvage value of P100,000, fixed operating cost of P60,000 per year and a variable cost of P14 per unit. Process 2 costs P250,000, lasts 8 years, has a salvage value of P20,000, fixed operating cost of P25,000 per year and a variable cost of P38 per unit. Money is worth 12 %. At what annual volume are they equal, and which is better at 5,000 and at 8,000 units?
>
> **Basis.** Equivalent annual cost with capital recovery in the fixed cost; own board-style example.
>
> $(A/P,12\%,8)=0.201303$ and $(A/F,12\%,8)=0.081303$
>
> **Process 1 annual fixed cost**
>
> $A_1=900\,000(0.201303)-100\,000(0.081303)+60\,000=181\,172.56-8\,130.28+60\,000=233\,042.27$
>
> **Process 2 annual fixed cost**
>
> $A_2=250\,000(0.201303)-20\,000(0.081303)+25\,000=50\,325.71-1\,626.06+25\,000=73\,699.65$
>
> **Break-even volume**
>
> $233\,042.27+14x=73\,699.65+38x$
>
> $x=\dfrac{233\,042.27-73\,699.65}{38-14}=\dfrac{159\,342.62}{24}=6\,639$ units per year
>
> **At the two volumes**
>
> | Units per year | Process 1 | Process 2 | Cheaper |
> |---|---|---|---|
> | 5,000 | 303,042 | 263,700 | Process 2 |
> | 6,639 | 325,992 | 325,992 | equal |
> | 8,000 | 345,042 | 377,700 | Process 1 |
>
> > [!success] Answer
> > **6,639 units per year.** Process 2 is cheaper below it, Process 1 above it.

![[15.4-07-two-alternative-breakeven.png|520]]
*Fig. 7. Annual cost of the two processes of Example 10 against volume.*

### 3.2 Make or buy

> [!info] Make or buy
> A **make-or-buy** decision compares the cost of producing an item with the price of buying it. The costs to count are only those that **change with the decision**: the variable cost of making, any fixed cost that would be incurred only if the firm makes the item (set-up, tooling, dedicated machine time), against the purchase price per unit. Sunk and unavoidable fixed costs are excluded.
>
> Break-even volume: $x^*=\dfrac{C_{F,\text{make}}}{p_{\text{buy}}-v_{\text{make}}}$
>
> *(Blank & Tarquin, breakeven analysis chapter; Sullivan et al., economic decisions chapter)*

Above $x^*$ the firm makes; below it, it buys. The highest price the firm could afford to pay for an item is the **full cost of making it**, per unit.

> [!example] Worked Example 11. Make or buy over a year, with capital
> A firm could make a part on a machine costing P500,000 with a 10-year life, a salvage value of P50,000 and fixed operating cost of P60,000 per year; the variable cost is P18 per unit. The part can be bought for P30. Money is worth 12 %. At what annual volume is the firm indifferent, and what should it do at 14,000 and at 20,000 units?
>
> **Basis.** Capital recovery at 12 % over 10 years; own board-style example.
>
> $(A/P,12\%,10)=0.176984$, $(A/F,12\%,10)=0.056984$
>
> **Annual fixed cost of making**
>
> $C_F=500\,000(0.176984)-50\,000(0.056984)+60\,000=88\,492.08-2\,849.21+60\,000=145\,642.87$
>
> **Break-even**
>
> $x^*=\dfrac{145\,642.87}{30-18}=12\,137$ units per year
>
> **Annual costs**
>
> | Units | Make: $145\,643+18x$ | Buy: $30x$ | Choose |
> |---|---|---|---|
> | 14,000 | 397,643 | 420,000 | make |
> | 20,000 | 505,643 | 600,000 | make |
>
> > [!success] Answer
> > **Indifferent at about 12,137 units per year; make at 14,000 and at 20,000 units** (savings of P22,357 and P94,357 per year).

![[15.4-08-make-or-buy.png|520]]
*Fig. 8. Annual cost of making and of buying against volume for Example 11.*

**The "highest price we can pay" problem.** For an **order** of $N$ units made on a machine with a set-up charge, an output rate and a daily fixed cost, the make cost is the set-up cost plus the daily fixed cost for the days the machine is occupied plus $N$ times the variable cost; the buy price must stay below this total divided by $N$.

> [!example] Worked Example 12. Highest price worth paying for a bought item
> An order for 300 units is made on a machine with a P1,200 set-up, an output of 8 items per hour and a daily fixed cost of P6,000. The variable cost is P35 per unit. What is the highest price per unit the firm could afford to pay instead of making the item?
>
> **Basis.** An 8-hour shift and whole days of machine time. The stem does not state either; they are the reading that reproduces the printed keys of the board's two versions of this problem.[^make-days]
>
> **Machine time**
>
> $\dfrac{300}{8}=37.5$ hours $=\dfrac{37.5}{8}=4.69$ days, charged as 5 days
>
> **Total cost of making**
>
> $1\,200+5(6\,000)+300(35)=1\,200+30\,000+10\,500=41\,700$
>
> **Per unit**
>
> $\dfrac{41\,700}{300}=139.00$
>
> > [!success] Answer
> > **P139.00 per unit.** (With a fractional 4.69 days the cost would be P132.75 per unit.)

### 3.3 Breakeven in time

Sometimes the unknown is not a quantity but a **time**: after how many years does deferring an outlay stop paying? Set the present worths equal.

> [!example] Worked Example 13. When does deferring the second outlay stop paying
> Plan A requires P6,000,000 now. Plan B requires P4,500,000 now and a further P2,500,000 later. At 10 % interest, in what year must the second payment fall for the two plans to cost the same?
>
> **Basis.** Present worth at 10 %, equal cost at break-even; own numbers for a board form.
>
> **Equal present worth**
>
> $6\,000\,000=4\,500\,000+2\,500\,000(1.10)^{-n}$
>
> $1\,500\,000=2\,500\,000(1.10)^{-n}$
>
> $(1.10)^{n}=\dfrac{2\,500\,000}{1\,500\,000}=1.6667$
>
> $n=\dfrac{\ln 1.6667}{\ln 1.10}=\dfrac{0.510826}{0.095310}=5.36\ \text{years}$
>
> **Check**
>
> $2\,500\,000(1.10)^{-5}=1\,552\,303$ and $2\,500\,000(1.10)^{-6}=1\,411\,185$, bracketing P1,500,000.
>
> > [!success] Answer
> > **5.36 years.** If the second outlay falls later than that, Plan B is cheaper; earlier, Plan A.

![[15.4-09-timing-breakeven.png|520]]
*Fig. 9. Present worth of the deferred P2.5 million against the year of payment, and the two plans as cash-flow diagrams (Example 13).*

---

## 4. Sensitivity analysis

Every input to an economy study is an estimate. **Sensitivity analysis** shows how much the answer moves when one input changes, so that the estimates that matter can be checked first *(Blank & Tarquin, sensitivity analysis chapter; Sullivan et al., risk and sensitivity chapter)*.

> [!info] Sensitivity analysis
> **One-variable sensitivity analysis** changes one input at a time, over a range such as $\pm10$, $\pm20$, $\pm30$ percent, holds the others at their base values, and records the measure of worth (present worth, annual worth or rate of return) at each value. The **breakeven value** of an input is the value at which the measure of worth reaches its decision threshold (PW $=0$ for a single project).
>
> *(Blank & Tarquin, sensitivity analysis chapter)*

**Spider plot.** The measure of worth is plotted against the **percent change** of each input, one line per input, all through the base case at 0 %. The steeper the line, the more sensitive the answer. Where a line crosses the zero level, the horizontal intercept is the percent change that makes the project break even.

**Tornado diagram.** For one fixed swing (say $\pm20$ %) in each input, a horizontal bar shows the range of the measure of worth. The bars are sorted from the widest at the top to the narrowest at the bottom, which gives the funnel shape. The tornado ranks inputs; the spider plot also shows direction and breakeven.

> [!example] Worked Example 14. One-variable sensitivity, spider plot and tornado
> A project costs P2,000,000, earns P900,000 per year, costs P350,000 per year to operate, has a salvage value of P300,000 and a life of 10 years. The minimum attractive rate of return is 12 %. Find the base present worth, the present worth when each input is moved by $\pm20$ %, the breakeven value of each input, and rank the inputs.
>
> **Basis.** Present worth $\text{PW}=-P_0+(R-C)(P/A,12\%,10)+S(P/F,12\%,10)$. Own board-style example; the life is moved by $\pm2$ years (a 20 % change) and the MARR by 2.4 points.
>
> **Base case**
>
> $(P/A,12\%,10)=5.650223$ and $(P/F,12\%,10)=0.321973$
>
> $\text{PW}=-2\,000\,000+(900\,000-350\,000)(5.650223)+300\,000(0.321973)$
>
> $\text{PW}=-2\,000\,000+3\,107\,622.67+96\,591.97=1\,204\,214.64$
>
> **Present worth (P) when each input changes**
>
> | Input | $-30\ \%$ | $-20\ \%$ | $-10\ \%$ | Base | $+10\ \%$ | $+20\ \%$ | $+30\ \%$ |
> |---|---|---|---|---|---|---|---|
> | First cost | 1,804,215 | 1,604,215 | 1,404,215 | 1,204,215 | 1,004,215 | 804,215 | 604,215 |
> | Annual revenue | $-321{,}346$ | 187,174 | 695,695 | 1,204,215 | 1,712,735 | 2,221,255 | 2,729,775 |
> | Annual O&M | 1,797,488 | 1,599,730 | 1,401,972 | 1,204,215 | 1,006,457 | 808,699 | 610,941 |
> | Salvage value | 1,175,237 | 1,184,896 | 1,194,555 | 1,204,215 | 1,213,874 | 1,223,533 | 1,233,192 |
> | Life | 645,771 | 853,367 | 1,038,720 | 1,204,215 | 1,351,977 | 1,483,908 | 1,601,704 |
> | MARR | 1,758,791 | 1,558,328 | 1,374,000 | 1,204,215 | 1,047,557 | 902,773 | 768,742 |
>
> Life is moved to 7, 8, 9, 10, 11, 12 and 13 years.
>
> **Ranking by swing for $\pm20$ %** (the tornado)
>
> | Input | PW at $-20\ \%$ | PW at $+20\ \%$ | Swing |
> |---|---|---|---|
> | Annual revenue | 187,174 | 2,221,255 | 2,034,080 |
> | First cost | 1,604,215 | 804,215 | 800,000 |
> | Annual O&M | 1,599,730 | 808,699 | 791,031 |
> | MARR | 1,558,328 | 902,773 | 655,555 |
> | Life | 853,367 | 1,483,908 | 630,542 |
> | Salvage value | 1,184,896 | 1,223,533 | 38,637 |
>
> **Breakeven value of each input** (PW $=0$, others at base)
>
> Revenue: $R=350\,000+\dfrac{2\,000\,000-96\,591.97}{5.650223}=686\,873$, a change of $-23.7\ \%$
>
> First cost: $P_0=3\,204\,215$, a change of $+60.2\ \%$
>
> O&M: $C=563\,127$, a change of $+60.9\ \%$
>
> MARR: $i=24.9\ \%$, a change of $+107.8\ \%$
>
> Life: PW $=0$ at $n=4.46$ years, a change of $-55.4\ \%$
>
> Salvage value: PW stays positive even at zero salvage ($\text{PW}=1\,107\,623$), so there is no breakeven.
>
> > [!success] Answer
> > **Base PW P1,204,215. Annual revenue dominates: a 23.7 % fall in revenue wipes out the project, while first cost, O&M and MARR each need a rise of 60 % or more, and salvage value hardly matters.** Order of sensitivity: revenue, first cost, O&M, MARR, life, salvage.

![[15.4-10-spider-plot.png|520]]
*Fig. 10. Spider plot for Example 14. First cost and O&M lines nearly coincide because a 1 % change moves PW by P20,000 and P19,776 respectively.*

![[15.4-11-tornado-diagram.png|520]]
*Fig. 11. Tornado diagram for Example 14, each input moved by $-20\ \%$ (red) and $+20\ \%$ (blue). The widest bar is annual revenue.*

### 4.1 Scenario analysis

A **scenario** changes several inputs together to describe a coherent future: pessimistic, most likely, optimistic. It handles the correlation that one-variable analysis hides, since low demand tends to arrive with low price and low volume at once.

> [!example] Worked Example 15. Three scenarios, with probabilities
> For the project of Example 14, a pessimistic scenario has a first cost of P2,300,000, revenue of P750,000, O&M of P400,000, salvage P200,000 and an 8-year life. An optimistic scenario has a first cost of P1,900,000, revenue of P1,000,000, O&M of P320,000, salvage P350,000 and a 12-year life. The probabilities are 0.25, 0.50 and 0.25. Find the present worth of each scenario at 12 %, the expected value and the standard deviation.
>
> **Basis.** Same present-worth formula as Example 14; $\text{E}[\text{PW}]=\sum p_j\text{PW}_j$ and $\sigma=\sqrt{\sum p_j(\text{PW}_j-\text{E})^2}$.
>
> **Pessimistic** ($n=8$: $(P/A,12\%,8)=4.967640$, $(P/F,12\%,8)=0.403883$)
>
> $\text{PW}=-2\,300\,000+(750\,000-400\,000)(4.967640)+200\,000(0.403883)=-480\,549$
>
> **Optimistic** ($n=12$: $(P/A,12\%,12)=6.194374$, $(P/F,12\%,12)=0.256675$)
>
> $\text{PW}=-1\,900\,000+(1\,000\,000-320\,000)(6.194374)+350\,000(0.256675)=2\,402\,011$
>
> **Expected value**
>
> $\text{E}[\text{PW}]=0.25(-480\,549)+0.50(1\,204\,215)+0.25(2\,402\,011)=1\,082\,473$
>
> **Standard deviation**
>
> $\sigma=1\,026\,385$ (deviations $-1\,563\,022$, $121\,742$ and $1\,319\,538$)
>
> > [!success] Answer
> > **PW of P$-480{,}549$, P1,204,215 and P2,402,011 for the three scenarios; expected PW P1,082,473 with a standard deviation of P1,026,385.** The pessimistic scenario loses money.

---

## 5. Inflation

**Inflation** is a rise in the general price level, so that a peso buys less than it did. The same project can be analyzed in two kinds of money *(Blank & Tarquin, effects of inflation chapter; Sullivan et al., inflation chapter)*.

> [!info] Actual and real (constant-value) pesos
> **Actual (then-current, inflated) pesos** are the pesos actually paid or received in the year of the flow. **Real (constant-value) pesos** are measured in the purchasing power of a base year, usually year 0. A flow of $F_t$ actual pesos in year $t$ is worth
>
> $$F_t^{\text{real}}=\dfrac{F_t^{\text{actual}}}{(1+f)^t}\qquad F_t^{\text{actual}}=F_t^{\text{real}}(1+f)^t$$
>
> where $f$ is the inflation rate per year, taken as constant.
>
> *(Blank & Tarquin, effects of inflation chapter)*

![[15.4-12-real-vs-actual.png|520]]
*Fig. 12. The same P300,000 saving in constant pesos and in actual pesos at 6 % inflation (Example 16), in P thousand.*

> [!info] Real interest rate and combined (inflation-adjusted) rate
> The **real interest rate** $i$ is the rate of return on money measured in constant pesos, the rate with the effect of inflation removed. The **combined rate** $i_f$ (the market, nominal or inflation-adjusted rate) is the rate earned on actual pesos.
>
> Formula: $i_f=i+f+if$, equivalently $1+i_f=(1+i)(1+f)$
>
> Real rate from the combined rate: $i=\dfrac{i_f-f}{1+f}$
>
> Units: fractions or percent per year.
>
> *(Blank & Tarquin, effects of inflation chapter; MESL Roadmap 15.4)*

> [!tip] Quick fact
> - Constant pesos go with the **real** rate $i$; actual pesos go with the **combined** rate $i_f$. **Never mix them.**
> - For $i=8\ \%$ and $f=6\ \%$, $i_f=14.48\ \%$, not 14 %.
> - Real rate $=(1+i_f)/(1+f)-1$, not $i_f-f$ (which is the approximation).
> - Both methods give the **same** present worth.

![[15.4-13-combined-rate.png|480]]
*Fig. 13. The combined rate $i_f=i+f+if$ against inflation for three real rates. The marked point is Example 16.*

> [!example] Worked Example 16. Same project in constant and in actual pesos
> A machine costs P1,000,000 and saves P300,000 per year, **in today's pesos**, for 6 years. Inflation is 6 % per year, and the real rate required is 8 %. Find the present worth (a) in constant pesos at the real rate, and (b) in actual pesos at the combined rate. (c) What happens if the constant P300,000 is discounted at the combined rate?
>
> **Basis.** Savings rise with inflation; end-of-year flows; own board-style example.
>
> **(a) Constant pesos, real rate $i=8\%$**
>
> $(P/A,8\%,6)=4.622880$
>
> $\text{PW}=-1\,000\,000+300\,000(4.622880)=386\,863.90$
>
> **(b) Actual pesos, combined rate**
>
> $i_f=0.08+0.06+0.08(0.06)=0.1448$
>
> Actual savings $300\,000(1.06)^t$: 318,000.00; 337,080.00; 357,304.80; 378,743.09; 401,467.67; 425,555.73
>
> $\text{PW}=-1\,000\,000+\sum_{t=1}^{6}\dfrac{300\,000(1.06)^t}{(1.1448)^t}=-1\,000\,000+1\,386\,863.90=386\,863.90$
>
> **(c) The mixing error**
>
> $(P/A,14.48\%,6)=3.838089$
>
> $\text{PW}=-1\,000\,000+300\,000(3.838089)=151\,426.68$
>
> > [!success] Answer
> > (a) and (b) **P386,863.90 each.** (c) Discounting constant pesos at the combined rate gives P151,426.68, which understates the project by P235,437.

### 5.1 Purchasing power and deflating a flow

The factor $(1+f)^{-n}$ is the **purchasing power** of one peso after $n$ years. A sum invested at the combined rate $i_f$ grows in real terms at the real rate: P1,000,000 at 12 % for 5 years becomes P1,762,341.68 in actual pesos, which is $1\,762\,341.68/(1.06)^5=1\,316\,924.23$ in today's pesos when inflation is 6 %, a real rate of $1.12/1.06-1=5.66\ \%$.

### 5.2 Two readings of "adjusted for inflation"

Board stems differ in what the stated interest rate means, and the answer changes by a large factor. The words of the stem decide.[^inflation-readings]

| Stem wording | The stated rate is | Method | Result |
|---|---|---|---|
| "in terms of **year-zero** (today's) dollars" | the **market** (combined) rate | $P(1+i_f)^n/(1+f)^n$ | a smaller number |
| "**adjusted for inflation**" for the price of a machine or building, with an interest rate and an inflation rate | the **real** rate | $P\left[(1+i)(1+f)\right]^n=P(1+i_f)^n$ | a larger number |
| "what is the **actual (effective) rate** received" | market rate, find the real rate | $(1+i_f)/(1+f)-1$ | the real rate |

> [!example] Worked Example 17. The two readings with the same numbers
> Interest is 12 % and inflation 6 %. (a) P10,000 is invested for 5 years and the value is wanted in year-zero pesos. (b) A machine costs P40,000 today; find its inflation-adjusted price in 6 years, with the 12 % a real rate.
>
> **Basis.** (a) The 12 % is the market rate, so the result is deflated. (b) The 12 % is the real rate, so the combined rate is formed and the price compounds at it.
>
> **(a)**
>
> $F^{\text{real}}=10\,000\left(\dfrac{1.12}{1.06}\right)^5=13\,169.24$
>
> **(b)**
>
> $i_f=0.12+0.06+0.12(0.06)=0.1872$
>
> $F=40\,000(1.1872)^6=111\,996.21$
>
> For comparison, the price rising at inflation alone would be $40\,000(1.06)^6=56\,740.76$.
>
> > [!success] Answer
> > (a) **P13,169.24 in year-zero pesos.** (b) **P111,996.21.**

### 5.3 Setting aside money to replace an asset

Replacement funds illustrate both ideas: the **price** of the new machine rises with inflation, and the fund is invested at the actual rate.

> [!example] Worked Example 18. Sinking fund for an inflating replacement price
> A machine costs P500,000 and will have a scrap value of P50,000 in 8 years. Inflation is 7 % per year and money earns 9 %. What yearly deposit will replace the machine with an identical new one in 8 years?
>
> **Basis.** The new price rises at the inflation rate; the scrap value is taken as stated (P50,000 at the end of year 8). The fund earns 9 %.
>
> **Future price**
>
> $500\,000(1.07)^8=500\,000(1.718186)=859\,093.09$
>
> **Needed from the fund**
>
> $859\,093.09-50\,000=809\,093.09$
>
> **Deposit**
>
> $(A/F,9\%,8)=0.090674$
>
> $A=809\,093.09(0.090674)=73\,364.01$
>
> > [!success] Answer
> > **P73,364.01 per year.** If the scrap value were also inflated to P85,909.31 the deposit would be P70,107.96; ignoring inflation altogether gives only P40,803.47.

---

## 6. Uncertainty and risk

The analysis so far uses single-point estimates. **Risk** exists when the outcomes of a decision can be listed and their probabilities estimated *(Blank & Tarquin, risk analysis chapter; Sullivan et al., risk chapter)*.

### 6.1 Expected value

> [!info] Expected value and standard deviation
> The **expected value** of a measure of worth $X$ that takes values $x_j$ with probabilities $p_j$ (with $\sum p_j=1$) is
>
> $$\text{E}[X]=\sum_j p_jx_j$$
>
> The **variance** is $\sigma^2=\sum_j p_j(x_j-\text{E}[X])^2$ and the **standard deviation** is $\sigma$.
>
> Units: those of $X$ (pesos for a present worth).
>
> *(Blank & Tarquin, risk analysis chapter; Sullivan et al., risk chapter)*

The expected value is the long-run average of a repeated decision. For a single project it does not show how bad the bad outcome is, so the standard deviation and the probability of a loss accompany it.

> [!example] Worked Example 19. Expected present worth and risk
> A project's present worth, in P million, is $-0.4$, $1.2$ and $2.6$ for low, medium and high demand, with probabilities 0.3, 0.5 and 0.2. A safe alternative has a certain PW of 0.9. Which is preferred on expected value, and what is the risk of the project?
>
> **Basis.** Probabilities as stated; decide by expected PW and report the dispersion.
>
> $\text{E}[\text{PW}]=0.3(-0.4)+0.5(1.2)+0.2(2.6)=-0.12+0.60+0.52=1.00$
>
> $\sigma^2=0.3(-1.4)^2+0.5(0.2)^2+0.2(1.6)^2=0.588+0.020+0.512=1.120$
>
> $\sigma=\sqrt{1.12}=1.058$
>
> Probability of a loss $=0.3$
>
> > [!success] Answer
> > **Expected PW P1.00 million against a certain P0.90 million: the project is preferred on expected value, but with a standard deviation of P1.06 million and a 30 % chance of a loss.** The choice depends on how much risk the owner can bear.

### 6.2 Decision trees

A **decision tree** lays out decisions and uncertain events in time order. A **decision node** (square) is where the decision-maker chooses; a **chance node** (circle) is where nature chooses, with a probability on each branch; the end of each path carries a payoff, usually a present worth. The tree is **folded back** from the right: at a chance node take the expected value, at a decision node take the best branch *(Blank & Tarquin, decision tree analysis; Sullivan et al.)*.

![[15.4-14-decision-tree.png|560]]
*Fig. 14. Decision tree of Example 20, payoffs in P million of present worth.*

> [!example] Worked Example 20. Large plant or small plant with an expansion option
> A firm can build a large plant, a small plant, or do nothing. Demand is high with probability 0.6 and low with probability 0.4. The large plant has a present worth of P5.0 million at high demand and P$-1.5$ million at low. The small plant has a present worth of P1.0 million at low demand; at high demand the firm can then expand, for a present worth of P3.8 million, or not expand, for P2.5 million. What should be done, and what is the value of perfect information on demand?
>
> **Basis.** Present worths already include the cost of any expansion; probabilities as stated.
>
> **Fold back the decision node D2** (expand against do not expand)
>
> $\max(3.8,\ 2.5)=3.8$, so expand
>
> **Chance nodes**
>
> $\text{EV}_{\text{large}}=0.6(5.0)+0.4(-1.5)=3.00-0.60=2.40$
>
> $\text{EV}_{\text{small}}=0.6(3.8)+0.4(1.0)=2.28+0.40=2.68$
>
> **Decision node D1**
>
> $\max(2.40,\ 2.68,\ 0)=2.68$
>
> **Value of perfect information**
>
> With perfect information the firm would pick the best plant after seeing demand: high demand, large plant (5.0); low demand, small plant (1.0).
>
> $\text{EV}_{\text{perfect}}=0.6(5.0)+0.4(1.0)=3.40$
>
> $\text{EVPI}=3.40-2.68=0.72$
>
> > [!success] Answer
> > **Build the small plant and expand if demand is high (EV P2.68 million against P2.40 million for the large plant). Perfect information on demand is worth at most P0.72 million.**

### 6.3 Monte Carlo simulation

When several inputs are uncertain, and each has a probability distribution rather than two or three values, the distribution of the present worth cannot be summed by hand. **Monte Carlo simulation** draws a random value for each input from its distribution, computes the present worth, and repeats many times; the results approximate the distribution of the present worth *(Blank & Tarquin, simulation; Sullivan et al., risk chapter)*.

The steps are:

1. Assign a distribution to each uncertain input (triangular for minimum, most likely and maximum; normal for mean and standard deviation; uniform for a range).
2. Draw one random value of each input and compute the present worth.
3. Repeat a few thousand times.
4. Report the mean, standard deviation, percentiles and the proportion of trials below zero.

> [!example] Worked Example 21. Monte Carlo on the project of Example 14
> For the project of Example 14, let the annual revenue follow a triangular distribution with minimum P700,000, most likely P900,000 and maximum P1,050,000; the first cost be normal with mean P2,000,000 and standard deviation P150,000; and the annual O&M be uniform between P300,000 and P420,000. Salvage value (P300,000), life (10 years) and MARR (12 %) are fixed. Simulate 20,000 trials and report the mean present worth and the probability of a loss.
>
> **Basis.** Python with a seeded generator, so the numbers repeat. The inputs are drawn independently.
>
> ```python
> import numpy as np
> rng = np.random.default_rng(2026)
> N = 20000
> R  = rng.triangular(700000, 900000, 1050000, N)
> P0 = rng.normal(2000000, 150000, N)
> C  = rng.uniform(300000, 420000, N)
> pw = -P0 + (R - C) * 5.650223 + 300000 * 0.321973
> print(pw.mean(), pw.std(ddof=1), (pw < 0).mean())
> ```
>
> **Check against the means.** PW is linear in the three drawn inputs, so the expected PW equals the PW at the mean inputs: mean revenue $=(700\,000+900\,000+1\,050\,000)/3=883\,333$, mean O&M $=360\,000$, mean first cost $=2\,000\,000$.
>
> $\text{PW}=-2\,000\,000+(883\,333-360\,000)(5.650223)+96\,592=1\,053\,542$
>
> **Simulation result** (20,000 trials)
>
> | Statistic | Value (P) |
> |---|---|
> | Mean PW | 1,056,932 |
> | Standard deviation | 472,826 |
> | 5th, 50th, 95th percentile | 268,314; 1,064,200; 1,827,841 |
> | Minimum, maximum | $-583{,}003$; 2,537,239 |
> | Probability PW $<0$ | 1.16 % |
>
> > [!success] Answer
> > **Mean PW about P1.06 million (the analytical value is P1.054 million); standard deviation about P0.47 million; the chance of a loss is about 1.2 %.** The base-case PW of P1.204 million sits above the simulated mean because the triangular revenue has a mean of P883,333 against its most likely value of P900,000, and the O&M mean is P360,000 against the base P350,000.

![[15.4-15-monte-carlo-histogram.png|520]]
*Fig. 15. Distribution of the present worth from 20,000 trials of Example 21. The red line marks PW $=0$.*


---

## 7. Self-checks

> [!question]- 1. A machine bought for P800,000 now has a book value of P350,000 and sells on the open market for P220,000. A challenger is available. What first cost belongs to the defender in the replacement study, and what is the sunk cost?
> > [!success]- Answer
> > The first cost is the **market value, P220,000** (outsider viewpoint). The sunk cost is $350\,000-220\,000=130\,000$ and is ignored. The original P800,000 is also ignored.

> [!question]- 2. In an economic-life table, capital recovery falls with the holding period while the average operating cost rises. Why does the EUAC have a minimum rather than keep falling?
> > [!success]- Answer
> > Capital recovery falls at a decreasing rate (the first cost is already spread over many years), while the average operating cost keeps climbing when operating costs rise each year. Once the decrease in capital recovery is smaller than the increase in average operating cost the total turns up. The marginal cost of the year crosses the EUAC from below at that point.

> [!question]- 3. The marginal costs of an asset in years 1 to 4 are 290,000; 202,000; 193,000; 196,000 and its EUAC for 3 years is 231,450. Does EUAC for 4 years rise or fall?
> > [!success]- Answer
> > It **falls**. The year-4 marginal cost (196,000) is below the running EUAC (231,450), so the average is pulled down; $\text{EUAC}_4=223\,811.68$.

> [!question]- 4. Why is discounting constant-peso flows at the combined rate $i_f$ wrong, and in which direction does the error go?
> > [!success]- Answer
> > The combined rate contains the inflation effect and the constant-peso flows do not, so the inflation is removed twice. Present worth of benefits is **understated** (Example 16: P151,427 instead of P386,864).

> [!question]- 5. When is a trade-in allowance larger than the market value of the defender a reason to replace?
> > [!success]- Answer
> > Never by itself. The excess over market value is a **discount on the challenger**, so the challenger is charged list price less that excess and the defender is still valued at market value. The decision follows the EUACs.

> [!question]- 6. A decision tree has a chance node whose branch leads to a later decision. What is done first when valuing the tree?
> > [!success]- Answer
> > The later decision node is **folded back first**: take its best branch, then take the expected value at the chance node using that value.

---

## Board-Exam Solving Guide (Under 3 Minutes)

The patterns below are the recurring problem types in the Philippine board and review material on these topics. Check every answer against its sanity line.

### Pattern 1. Break-even units or sales

- **Spot it:** "break even", "minimum number of units", "break-even sales volume", fixed cost per year, cost per unit, selling price.
- **3-Minute Steps:**
  1. Add **all** fixed items: rent, utilities, salaries, maintenance, depreciation (only if stated).
  2. $v=$ sum of material, labor and other per-unit costs.
  3. $x_{BE}=C_F/(p-v)$; sales $=px_{BE}$, or $C_F/(1-r)$ when variable cost is a fraction $r$ of sales.
  4. If a conditional cost applies (bonus, overtime at a sales level), test the level at $x_{BE}$ and add it if reached; recompute.
  5. Round **up** to the next whole unit.
- **Traps and conventions:** a stem that excludes capital and return means depreciation is added to fixed cost with no interest; "per month" fixed cost with "per month" capacity; the monthly answer is not annual. Some printed keys round to the nearest option rather than up; choose the option closest to the calculated value.
- **Sanity check:** at $x_{BE}$, income equals total cost; check $px=C_F+vx$. $x_{BE}$ must be below capacity.

### Pattern 2. Profit, loss, margin of safety, target profit

- **Spot it:** "capacity", "efficiency", "running at 80 %", "current profit", "annual profit or loss".
- **3-Minute Steps:**
  1. Output $x=$ capacity $\times$ efficiency (or the stated volume).
  2. Profit $=(p-v)x-C_F$; if variable cost is a fraction of sales, profit $=(1-r)S-C_F$.
  3. Margin of safety $=x-x_{BE}$ (units) or $(x-x_{BE})/x$.
  4. Target profit $T$: $x=(C_F+T)/(p-v)$.
- **Traps and conventions:** all production is assumed sold; "efficiency" scales the units, not the price; a negative result is a loss, report its size and sign.
- **Sanity check:** profit is zero at $x_{BE}$ and rises by $(p-v)$ per unit beyond it.

### Pattern 3. Two alternatives, two-point cost data, make or buy, highest price

- **Spot it:** "same overall cost", "at what output do they cost the same", "buy instead of produce", "highest price", "total cost of producing 240 and 360 units".
- **3-Minute Steps:**
  1. Two-point data: $v=\Delta C/\Delta x$ (the incremental cost per unit), $C_F=C_1-vx_1$. Write each cost as fixed $+$ variable $\times x$; with capital, fixed $=$ capital recovery $+$ fixed operating cost ($P(A/P)-S(A/F)+$ operating).
  2. Set equal: $x^*=(C_{F1}-C_{F2})/(v_2-v_1)$; for make or buy, $x^*=C_{F,\text{make}}/(p_{\text{buy}}-v_{\text{make}})$.
  3. Lower fixed cost wins below $x^*$; lower variable cost wins above.
  4. Order-size problem: highest price $=$ (set-up $+$ days $\times$ daily fixed $+$ $N\times v$)$/N$.
- **Traps and conventions:** the days of machine time are rounded **up** and an 8-hour day is assumed in the printed keys of these problems, though the stem does not say so;[^make-days] sunk costs are left out of "make".
- **Sanity check:** the two costs agree at $x^*$; the "highest price" cannot be below the variable cost per unit.

### Pattern 4. Breakeven in time and simple payback

- **Spot it:** "breakeven point on the timing", "years to break even", Plan A against Plan B with a later payment.
- **3-Minute Steps:**
  1. Timing: equal present worth, $\text{saving now}=\text{deferred}\times(1+i)^{-n}$, so $n=\ln(\text{deferred}/\text{saving})/\ln(1+i)$.
  2. Simple payback: extra first cost $\div$ yearly saving.
- **Traps and conventions:** the timing problem uses interest; simple payback ignores interest. Choose the method the stem names.

### Pattern 5. Replacement: defender or challenger, sunk cost

- **Spot it:** "replace the existing", "trade-in", "book value", "salvage", "sold now for".
- **3-Minute Steps:**
  1. Defender first cost $=$ **market value now**; sunk cost $=$ book value $-$ market value (ignored).
  2. EUAC of each: $P(A/P,i,n)-S(A/F,i,n)+\text{annual cost}$.
  3. Lowest EUAC wins; for a challenger whose life is a choice, use its minimum EUAC (economic service life).
  4. Year-by-year: $\text{MC}_k=(S_{k-1}-S_k)+iS_{k-1}+M_k$; keep the defender while $\text{MC}<\text{EUAC}^*_C$.
- **Traps and conventions:** book value in the capital recovery; a trade-in allowance above the market value counted as a gain of the defender; unequal lives without stating repeatability.
- **Sanity check:** EUAC of a defender must fall between its marginal costs over the same years.

### Pattern 6. Inflation: real or actual

- **Spot it:** "inflation", "year-zero dollars", "adjusted for inflation", "actual rate", replacement fund.
- **3-Minute Steps:**
  1. Decide what the stated rate is. "In year-zero dollars" with a market rate: $F(1+i)^n/(1+f)^n$.
  2. "Adjusted for inflation" price of an asset, with $i$ real: $P[(1+i)(1+f)]^n$, i.e. $i_f=i+f+if$.
  3. Actual rate received: $(1+i_f)/(1+f)-1$.
  4. Replacement fund: inflate the future price, subtract scrap, multiply by $(A/F,i,n)$.
  5. Constant pesos with $i$; actual pesos with $i_f$.
- **Traps and conventions:** the two readings of "adjusted for inflation" differ by a large factor; the wording decides. A mixed-money answer is wrong in either reading.
- **Sanity check:** with $f>0$ the result in year-zero pesos is smaller than the actual amount; the inflation-adjusted price is larger than the price today.

### Pattern 7. Expected value, decision tree, sensitivity

- **Spot it:** probabilities, "expected", "decision tree", "most sensitive".
- **3-Minute Steps:**
  1. Expected value $=\sum p_jx_j$; check $\sum p_j=1$.
  2. Tree: fold back from the right; the best branch at squares, the expected value at circles.
  3. Sensitivity: vary one input; the steeper line (or widest tornado bar) is the more sensitive.
- **Traps and conventions:** expected value hides the spread, so give $\sigma$ or the loss probability when the question asks about risk.

---

## Appendix A. Formula sheet

**Notation.** $P$ present, $F$ future, $A$ end-of-period amount, $G$ arithmetic gradient, $i$ interest rate per period (real rate in Section 5), $n$ periods, $f$ inflation rate, $i_f$ combined rate. Factors $(X/Y,i,n)$ as in [[Time Value of Money, Interest and Cash Flow Equivalence]].

**A.1 Replacement and economic service life** *(Blank & Tarquin; Sullivan et al., replacement chapters)*

| Quantity | Relation |
|---|---|
| Sunk cost | book value $-$ market value |
| Defender first cost | market value now (outsider viewpoint) |
| EUAC over $k$ years | $P(A/P,i,k)-S_k(A/F,i,k)+\text{AOC}_k$ |
| Average operating cost, gradient $G$ | $\text{AOC}_k=M_1+G(A/G,i,k)$ |
| Marginal cost of year $k$ | $\text{MC}_k=(S_{k-1}-S_k)+iS_{k-1}+M_k$ |
| EUAC from marginal costs | $\text{EUAC}_k=\left[\sum_{t=1}^{k}\text{MC}_t(1+i)^{-t}\right](A/P,i,k)$ |
| Economic service life | $k^*$ with minimum $\text{EUAC}_k$ |
| Replace when | $\text{MC}_{\text{defender}}>\text{EUAC}^*_C$ |

**A.2 Breakeven and cost-volume-profit** *(Capote & Mandawe p. 335; Blank & Tarquin)*

| Quantity | Relation |
|---|---|
| Income, expenses | $I=px$; $E=C_F+vx$, $v=$ material $+$ labor $+$ variable overhead |
| Break-even units | $x_{BE}=C_F/(p-v)$ |
| Contribution margin, ratio | $p-v$; $\text{CM}=(p-v)/p$ |
| Break-even sales | $S_{BE}=px_{BE}=C_F/\text{CM}$; with variable cost $=rS$, $S_{BE}=C_F/(1-r)$ |
| Profit | $(p-v)x-C_F$ |
| Margin of safety | $x-x_{BE}$; $(x-x_{BE})/x$ |
| Target profit $T$ | $x=(C_F+T)/(p-v)$ |
| Two points $(x_1,C_1)$, $(x_2,C_2)$ | $v=(C_2-C_1)/(x_2-x_1)$, $C_F=C_1-vx_1$ |
| Two alternatives | $x^*=(C_{F1}-C_{F2})/(v_2-v_1)$ |
| Make or buy | $x^*=C_{F,\text{make}}/(p_{\text{buy}}-v_{\text{make}})$ |
| Annual fixed cost with capital | $P(A/P,i,n)-S(A/F,i,n)+C_{F,\text{operating}}$ |
| Timing breakeven | $n=\ln(D/s)/\ln(1+i)$, $D$ deferred, $s$ saving now |
| Simple payback | extra first cost $/$ yearly saving |

**A.3 Sensitivity and risk** *(Blank & Tarquin; Sullivan et al.)*

| Quantity | Relation |
|---|---|
| Breakeven value of an input | value giving PW $=0$ |
| Expected value | $\text{E}[X]=\sum p_jx_j$ |
| Variance, standard deviation | $\sigma^2=\sum p_j(x_j-\text{E})^2$ |
| Decision-tree fold-back | chance node: $\sum p_jV_j$; decision node: $\max V_j$ |
| Value of perfect information | $\text{EV}_{\text{perfect}}-\text{EV}_{\text{best}}$ |

**A.4 Inflation** *(Blank & Tarquin, effects of inflation chapter)*

| Quantity | Relation |
|---|---|
| Actual from constant | $F^{\text{actual}}=F^{\text{real}}(1+f)^t$ |
| Constant from actual | $F^{\text{real}}=F^{\text{actual}}/(1+f)^t$ |
| Combined rate | $i_f=i+f+if$ |
| Real rate | $i=(i_f-f)/(1+f)$ |
| Replacement fund | $A=\left[C(1+f)^n-S\right](A/F,i_m,n)$, $i_m$ the rate the fund earns |

---

## Appendix B. Board traps

1. **Book value in a replacement study.** The defender is charged its market value; book value is sunk.
2. **Trade-in allowance.** It is a discount on the challenger, not extra value of the defender; count it once.
3. **Repeatability.** EUAC comparison of unequal lives assumes each can be repeated; otherwise use a study period.
4. **Marginal cost includes interest on the market value.** $iS_{k-1}$ is a cost of keeping the asset.
5. **Forgetting a fixed item.** Salaries, rent and depreciation are fixed; sum them all.
6. **Conditional bonus.** Test the sales level before adding it.
7. **Rounding.** Break-even units are rounded up; some printed keys round to the nearest option.
8. **Make-or-buy days.** Printed keys assume an 8-hour day and whole days of machine time; the stems do not say so.[^make-days]
9. **Mixed money.** Constant pesos with $i$, actual pesos with $i_f$.
10. **Two readings of "adjusted for inflation".** The stem decides whether the rate is real (multiply) or market (deflate).[^inflation-readings]
11. **$i_f\ne i+f$.** The cross term $if$ is part of the formula; $i=i_f-f$ is only an approximation.
12. **Expected value alone.** It hides risk; quote the spread when the question asks about risk.

---

## Appendix C. Source index

**Table 1. Capote and Mandawe, *Engineering Mathematics & Sciences*, Chapter 12 (PDF pages of the staged copy; printed book page in brackets).**

| PDF page | Content | Used in |
|---|---|---|
| 179 [335] | Break-even point definition, income $I=P(x)$ and expenses $E=M(x)+L(x)+V(x)+F_c$ with the break-even chart | Sections 2.1 and 2.3, Example 6, Appendix A.2 |
| 179 [336] | Break-even condition (income equals expenses); start of the benefit-cost ratio | Section 2.1; benefit-cost ratio in [[Evaluating Engineering Alternatives]] |
| 169 to 178 | Interest, annuities, depreciation, rate of return, annual worth | Not used here ([[Time Value of Money, Interest and Cash Flow Equivalence]] to [[Depreciation, Depletion and Taxes]]) |

**Table 2. Standard engineering-economy texts (chapter-level references; page numbers were not checked in the cloud, and chapter numbers may differ by edition).**

| Text | Chapters used | Used in |
|---|---|---|
| Blank & Tarquin, *Engineering Economy* | replacement analysis, breakeven analysis, effects of inflation, sensitivity and risk analysis | Sections 1 to 6 |
| Sullivan, Wicks & Koelling, *Engineering Economy* | replacement, inflation, sensitivity and risk chapters | Sections 1, 4 to 6 |
| Sta. Maria, *Engineering Economy* | breakeven and cost concepts (Philippine usage) | Sections 2 and 3 |

[^make-days]: The board's order-of-units problems do not say how many hours make a day or whether a part of a day is charged. The printed keys of the two versions that were checked agree only with an 8-hour day and whole days of machine time (4.69 days charged as 5). Taking the fractional 4.69 days gives P132.75 per unit in Example 12 instead of P139.00. A stem that states the hours or the rounding rule overrides it.

[^round-up]: For example $100\,000/30=3\,333.33$: at 3,333 units the contribution is P10 short of the fixed cost, so 3,334 units are needed.

[^inflation-readings]: The board uses two meanings for the stated interest rate when a stem gives both an interest rate and an inflation rate. When the stem asks for value in year-zero (today's) dollars, the interest rate is the market rate and the amount is deflated, $F(1+i)^n/(1+f)^n$. When the stem asks for the inflation-adjusted price of an asset, the printed keys compound at $(1+i)(1+f)$, which treats $i$ as the real rate (for P40,000, 12 %, 6 % and 6 years this gives P111,996). Blank and Tarquin define $i_f=i+f+if$ for a **real** rate $i$, so multiplying is correct only when $i$ is real; if the stated rate were the market rate, the price of an asset that rises only with inflation would be $40\,000(1.06)^6=56\,741$ and the interest rate would not enter. Where the stem is ambiguous, its own words ("in year-zero dollars", "adjusted for inflation", "price of the machine") decide. *(Blank & Tarquin, effects of inflation chapter)*
