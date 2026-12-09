---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Plant load, capacity & economics"
subtopic:
  - Power plant economics
  - Depreciation
  - Time value of money
  - Energy management
concepts:
  - Economic analysis; payback period; life-cycle cost
  - Fixed and operating costs; cost proportions by plant type; means of reducing the cost of generation
  - Factors affecting power plant design
  - Initial cost, interest, amortization
  - Depreciation; straight-line, diminishing value and sinking fund methods
  - Cost of fuel, labor, supervision, taxes
  - Time value of money; present worth, future worth, uniform series
  - Net present value and levelized annual cost comparisons
  - Cogeneration and trigeneration
  - Energy management systems; ISO 50001
sources:
  - "Agulan, Lesson 10 Power Plant Economics (35 slides)"
  - "Agulan, Module 10 Power Plant Economics Problem Solving handout (6 pages, problems 1-6)"
  - "Agulan, Module 10 Power Plant Economics Solution (9 pages)"
status: unread
board-subject: PIPE
tags:
  - Plant-load-capacity-and-economics
  - Power-plant-economics
semester: 4th Year - 1st Semester
needs:
  - "[[Variable Load Problems]]"
  - "[[Evaluating Engineering Alternatives]]"
  - "[[Depreciation, Depletion and Taxes]]"
---

# Power Plant Economics

> [!abstract] Overview
> - **Economic analysis** of a power project: total lifetime cost, comparison of competing technologies, and simple versus discounted payback period.
> - **Economics of power generation:** fixed and operating costs, their proportions by plant type, the six ways to reduce the cost per kWh, and the trade-off between capital cost and efficiency.
> - **Factors affecting plant design:** siting, water, labor, land, and cost constraints that govern plant layout and technology selection.
> - **Fixed cost:** initial cost, interest and amortization, and **depreciation** by the straight-line, diminishing value and sinking fund methods.
> - **Operating cost:** fuel, labor, maintenance, supervision, taxes, and gross-versus-net energy accounting.
> - **Time value of money** and life-cycle comparison of projects by **net present value (NPV)** and **levelized annual cost (LAC)**.
> - **Cogeneration (CHP), trigeneration (CCHP)** and **energy management systems (ISO 50001)**.
> - **Worked examples and Solving Guide:** all six problems of the Module 10 handout, verified against the instructor's solution with corrections footnoted, plus a 3-minute board solving guide.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 10 Power Plant Economics* (NEUST ME 414, 35 slides; cited as Agulan L10), its *Problem Solving* handout (6 pages, problems 1 to 6; cited as Agulan L10 PS) and the *Solution* to those problems (9 pages; cited as Agulan L10 SOL). The load factor, capacity factor, generation cost as a function of load factor, and tariffs are introduced in [[Variable Load Problems#8. Economics of power generation|Variable Load Problems, Section 8]]; this pack builds directly on them.

**How to read this pack.** Sections 1 to 5 establish the plant cost structure and vocabulary tested in board theory items. Sections 6 and 7 apply compound interest to life-cycle project comparisons, building on [[Evaluating Engineering Alternatives]] and [[Depreciation, Depletion and Taxes]]. Sections 8 and 9 cover cogeneration and ISO 50001 energy management. Section 10 works all six problems in full. Every calculation in this lesson reduces to one of two questions: **what does one net kilowatt-hour cost** (sum all annual costs, divide by net annual energy), or **which alternative is cheaper over its life** (move every cash flow to the same time basis, present or annual, and compare).

**Assumed background.** Load factor, capacity factor, utilization factor, annual energy and two-part tariffs ([[Variable Load Problems]]); plant heat rate and thermal efficiency ([[Steam Power Plant Layout, Circuits and Components]]); compound interest factors, present worth, annual worth and payback ([[Evaluating Engineering Alternatives]]); depreciation concepts and book value ([[Depreciation, Depletion and Taxes]]).

**Notation bridge.** Agulan L10 uses plant-economics symbols that map directly onto the Engineering Economics symbols in [[Evaluating Engineering Alternatives]] and [[Depreciation, Depletion and Taxes]]:

| Quantity | This pack (Agulan L10) | Engineering Economics packs |
|---|---|---|
| First cost / present value | $P$ | $C_0$ (depreciation), $P$ (cash flow) |
| Salvage / scrap value | $S$ | $C_L$ or $S$ |
| Uniform annual series | $U$ (or $A$ for sinking fund) | $A$ (EUAC / AW) |
| Interest rate per period | $r$ | $i$ (or MARR) |
| Useful life / total periods | $n$ | $N$ or $L$ |
| Age / evaluation year | $m$ | $n$ |
| Annual declining-balance rate | $x$ | $k$ |

## 1. Economic analysis

When a utility plans a new 300 MW generating unit or a factory replaces a 30 hp pump motor, the purchase price on the invoice is only a small fraction of what the machine will cost over its working life. Over 10 to 25 years of continuous operation, fuel or electricity bills, operator wages, scheduled overhauls and financing charges accumulate to several times the initial outlay. A technical study confirms that the turbine, boiler or motor can meet the required load safely; an economic analysis determines whether the project is worth building and which equipment option delivers the lowest total lifetime cost.

> [!info] Economic analysis
> A calculation of the **total cost of a project over its lifetime**, which allows competing projects and technologies to be compared on a common financial basis. It also gives the **payback period** of a project. The decision to implement a project rests on both the technical analysis and the economic analysis *(Agulan L10, slide 4; Agulan L10 PS, p. 1)*.

![[9.14-01-cash-flow-diagram.webp|520]]
*Cash flow diagram of a project: the capital cost at time zero (down), annual cash flows such as O&M costs over the life (down), and the salvage value at the end of year n (up). Agulan L10, slide 5.*

On a cash-flow diagram, time runs horizontally from year $0$ (installation) to year $n$ (retirement). Cash outflows (first cost, annual fuel and O&M) point downward; cash inflows (revenues, electricity savings, and salvage value at year $n$) point upward.

> [!info] Payback period
> The time needed for the savings (or net income) of a project to repay its first cost. The **simple payback** ignores interest: first cost divided by annual savings. The **discounted payback** counts each year's saving at its present worth, and is therefore longer (see [[Evaluating Engineering Alternatives]]).
>
> Formula: $n_{\text{simple}} = \dfrac{\text{First cost}}{\text{Annual net savings}}$
>
> Units: years
>
> Example: a \$15,000 wind turbine saving \$3000 a year has a simple payback of $15{,}000/3000 = 5$ years; at 5 % interest the discounted savings pass \$15,000 during the sixth year (Worked Example 5).

> [!tip] Quick fact
> - Implementing a power project requires **both** a technical analysis (can it meet the load?) and an economic analysis (is it the lowest-cost option over its life?).
> - **Simple payback** ignores the time value of money; **discounted payback** accounts for interest and is always longer for $r > 0$.

## 2. Economics of power generation

Inside any generating station, two different meters run simultaneously. The first is the financial clock on the physical plant itself: land, civil foundations, boilers, turbines, alternators, switchgear and transmission interconnections represent borrowed capital that incurs interest, depreciation, property taxes and insurance every hour of the year whether the generator produces power or sits idle. The second is the fuel and consumables meter: coal belts, oil flowmeters, chemical dosing pumps and wear parts consume money only in proportion to the kilowatt-hours generated.

**Economy is the main principle** of power plant design: electrical power should be supplied to the consumer **at the lowest possible cost per kWh** *(Agulan L10, slide 6; Agulan L10 PS, p. 1)*.

> [!info] Fixed cost and operating cost
> The total cost of generation is the sum of **fixed cost** and **operating cost** *(Agulan L10, slide 6; Agulan L10 PS, p. 1)*.
>
> - **Fixed cost:** interest on capital, depreciation, taxes, insurance and management cost. It depends on the **capacity installed** (kW) and is incurred whether or not the plant runs.
> - **Operating cost:** fuel, labor, repairs, stores and supervision. It depends on the **energy generated** (kWh).
>
> Formula: $\text{Cost per kWh} = \dfrac{\text{Annual fixed cost}}{\text{Annual net kWh}} + \text{Operating cost per kWh}$
>
> Units: PHP/kWh or \$/kWh (or cents/kWh)

Because annual fixed cost is a constant numerator while annual net kWh sits in the denominator, spreading the fixed charges over more kilowatt-hours directly reduces the unit cost of electricity.

**The cost of generation can be reduced by** *(Agulan L10, slide 6; Agulan L10 PS, p. 1)*:

1. Selecting equipment of **longer life** and proper capacities, so capital is amortized over more years without carrying idle oversizing.
2. Running the station at a **high load factor**, spreading fixed charges over more kWh per year.
3. Increasing the **efficiency** of the plant, cutting fuel burned per kWh.
4. Proper maintenance, avoiding unscheduled breakdowns and forced-outage replacement costs.
5. Good supervision, which translates into fewer breakdowns and longer equipment life.
6. A plant of simple design that does not require excessively specialized personnel.

**Cost structure by plant type** *(Agulan L10, slide 7)*. Different prime movers trade capital cost against fuel cost because of their physical hardware. A **hydroelectric** plant requires massive civil works (dam, spillway, penstock, powerhouse) but pays nothing for water, so fixed charges make up **70 to 80 %** of its generating cost. A **nuclear** plant needs heavy containment, shielding and safety systems (high fixed and O&M charges) while uranium fuel cost per kWh is relatively low. A **diesel** plant has a compact engine-generator set with low capital cost per kW, but burns refined distillate oil, giving it the highest fuel cost per kWh. In a **steam** plant, fuel is the heaviest operating item; a typical breakdown is:

| Item | Share of generating cost (steam plant) |
|---|---|
| Fixed charges | 50 to 60 % |
| Fuel | 30 to 40 % |
| Operation and maintenance | 5 to 10 % |

*(Agulan L10, slide 7)*

**Units and efficiency trade-off** *(Agulan L10, slide 8)*. Generating units should run near full load, or at the load where their efficiency peaks; the size and number of units are chosen to **fit the load curve as closely as possible** while preserving reliability and continuity of supply ([[Variable Load Problems#6. Selection of units and planning of the plant|Variable Load Problems, Section 6]]). Raising plant efficiency requires additional hardware (economizers, air preheaters, reheaters, higher-alloy tubing, premium-efficiency motors), which increases capital investment and annual fixed charges while lowering annual fuel cost. Because fixed cost rises and operating cost falls as efficiency investment increases, the **total annual cost passes through a minimum** at an optimum investment *(Agulan L10, slide 8)*. Beyond that point, each extra peso spent on efficiency hardware saves less than one peso in fuel.

![[9.14-02-cost-versus-investment-and-capacity.webp|600]]
*(a) Annual fixed, operating and total cost against the investment in efficiency; the total has a minimum. (b) Cost against plant capacity for three plants A, B, C, and the unit cost, which falls as capacity rises. Agulan L10, slide 9.*

> [!tip] Quick fact
> - Fixed charges depend on **kW installed**; running costs depend on **kWh generated**.
> - **Hydro:** highest fixed-charge share (70 to 80 %), zero fuel cost. **Diesel:** lowest capital cost, highest fuel cost. **Nuclear:** low fuel cost, high fixed and O&M cost. **Steam:** 50 to 60 % fixed, 30 to 40 % fuel, 5 to 10 % O&M.
> - Total annual cost versus efficiency investment is U-shaped and has a **minimum** at the optimum capital outlay.

## 3. Factors affecting power plant design

Before a single boiler tube or foundation bolt is sized, site conditions fix a large share of both capital cost and lifetime operating cost. A thermal station needs continuous cooling water for its condenser (hundreds of kilograms of cooling water per kilogram of steam condensed), rail or barge access for bulk fuel delivery, load-bearing soil for heavy turbine pedestals, and proximity to load centers to limit transmission losses and line construction costs. Poor siting locks in permanent fuel-hauling, pumping or maintenance penalties that cannot be engineered away later.

The eight principal factors affecting power plant design are *(Agulan L10, slide 10; Agulan L10 PS, p. 2)*:

1. **Location of the plant:** proximity to the load center (to reduce transmission losses and line cost) and to fuel supply routes (coal rail/port or gas pipeline).
2. **Availability of water:** adequate, reliable supply for condenser cooling, boiler feedwater makeup and ash handling (or hydraulic head and flow for hydro stations).
3. **Availability of labor near the plant:** access to skilled operators, maintenance technicians and engineers without excessive housing or relocation overhead.
4. **Land cost:** affordable land with room for fuel storage, ash disposal, switchyards and future capacity expansion.
5. **Low operating cost:** high thermal efficiency and economical fuel selection to minimize recurring expenditure per kWh.
6. **Low maintenance cost:** accessible layout, reliable equipment and standardized spare parts to cut outage hours and repair bills.
7. **Low cost of energy generated:** balancing capital and running costs so the combined PHP/kWh stays competitive.
8. **Low capital cost:** keeping civil works, equipment procurement and installation expenditure within the project budget.

The full criteria for selecting among plant types (load characteristics, fuel, water, transport, land, environment) are detailed in [[Combined Cycle Power Plants#8. Comparison and selection of power plants|Combined Cycle Power Plants, Section 8]].

> [!tip] Quick fact
> - The eight design factors group into **four site factors** (location, water, labor, land cost) and **four cost targets** (low capital, operating, maintenance and generated-energy cost).

## 4. Fixed cost

Setting up a brand-new station, replacing aging units in an existing powerhouse, or extending a plant with an extra bay all change how capital is committed. Economic analysis separates **fixed cost** (initial cost, interest, depreciation, taxes, insurance) from **operational cost** *(Agulan L10, slide 11; Agulan L10 PS, p. 2)*.

### 4.1 Initial cost

The initial cost of a power station covers every expenditure required to bring the plant to commercial operation *(Agulan L10, slide 12; Agulan L10 PS, p. 2)*:

- **Land:** site purchase, grading and right-of-way.
- **Buildings:** powerhouse, control room, administrative offices, workshops and civil foundations.
- **Equipment:** boilers, turbines, generators, transformers, switchgear, condensers and auxiliaries.
- **Installation:** erection, rigging, piping, wiring, instrumentation and commissioning tests.
- **Overhead charges:** transportation of equipment, stores and storekeeping, engineering supervision, and **interest during construction** (financing charges paid on borrowed money while the plant is still being built and earning no revenue).

These fixed elements (land, buildings, equipment, machine installation, and design and planning) are permanently anchored to the site. Every peso spent on them is rolled into the final cost of the kilowatt-hour, so they are the first items settled when a plant is planned *(Agulan L10, slide 25)*.

### 4.2 Interest and amortization

Power plants are capital-intensive projects financed through bank loans, bonds, equity shares or internal company reserves. Because money has earning power over time, capital tied up in concrete and turbines carries a financing cost even if the utility pays cash from its own treasury.

> [!info] Interest and amortization
> **Interest** is the difference between the money borrowed and the money returned. It may be **simple** (a fixed percentage per annum on the original principal only) or **compound** (added to the principal at the end of each period so that it earns interest in later periods). Even when owners invest their own capital, interest is charged as an opportunity cost, because those funds could otherwise have earned interest in another investment or bank deposit *(Agulan L10, slide 13; Agulan L10 PS, p. 2)*.
>
> **Amortization** is the periodic repayment of the principal as a uniform annual expense *(Agulan L10, slide 13)*.

### 4.3 Depreciation

Turbine blades erode from wet steam, boiler tubes corrode and scale, generator insulation ages thermally, and newer combined-cycle units achieve higher efficiency at lower cost per kWh. Even with good maintenance, every machine loses value over time and must eventually be replaced. Setting aside an annual depreciation charge spreads the equipment's capital cost over its working years so that each kilowatt-hour pays its share of the hardware wearing out to produce it (full accounting and tax-shield treatment is in [[Depreciation, Depletion and Taxes]]).

> [!info] Depreciation
> The decrease in the value of equipment through **deterioration** (corrosion, weathering, wear and tear) and through **obsolescence**. With rapid improvements in design, obsolescence often governs: newer models with a lower overall cost of generation make it economical to replace old equipment before it physically fails, so the **useful life** assumed in calculations is shorter than the physical life *(Agulan L10, slide 14; Agulan L10 PS, p. 2)*.

The three depreciation methods used in power plant economics *(Agulan L10, slides 14 to 19; Agulan L10 PS, p. 3)* use $P$ = first cost, $S$ = salvage (scrap) value, $n$ = useful life in years, $m$ = age in years, and $r$ = annual interest rate:

> [!info] Straight-line method
> A **constant charge every year**, equal to the total depreciable amount divided by the useful life. The book value falls linearly from $P$ to $S$.
>
> Formula: $D = \dfrac{P - S}{n}$, $\qquad \text{BV}_m = P - mD$
>
> Units: PHP/yr (or \$/yr) for $D$; PHP (or \$) for $\text{BV}_m$
>
> Example: $P = 1{,}000{,}000\ \text{PHP}$, $S = 100{,}000\ \text{PHP}$, $n = 15$: $D = 60{,}000\ \text{PHP/yr}$; book value after 5 years is ₱700,000.

> [!info] Diminishing value (declining balance) method
> A charge is taken every year at a **fixed rate on the remaining (book) value**: first on the initial cost, then on each year's diminished balance. Charges are heavy in early years (matching rapid early loss of resale value) and small in later years.
>
> Formula: $x = 1 - \left(\dfrac{S}{P}\right)^{1/n}$, $\qquad \text{BV}_m = P(1 - x)^m = P\left(\dfrac{S}{P}\right)^{m/n}$
>
> $x$ is the annual **rate** of depreciation (dimensionless fraction), chosen so the book value reaches $S$ at year $n$. The method requires $S > 0$: if $S = 0$, then $x = 1$ (100 % write-off in year 1).
>
> Example: $P = 1{,}000{,}000\ \text{PHP}$, $S = 100{,}000\ \text{PHP}$, $n = 15$: $x = 1 - (0.1)^{1/15} = 0.14230$; book value after 5 years $= (1{,}000{,}000)(0.85770)^5 = 464{,}159\ \text{PHP}$ (₱464,159).

> [!info] Sinking fund method
> A **fixed annual deposit** $A$ is placed in an interest-bearing fund earning **compound interest** at rate $r$; the deposits plus accumulated interest equal the replacement cost $P - S$ at the end of year $n$. The book value after $m$ years is the first cost minus the accumulated fund.
>
> Formula: $A = \dfrac{(P - S)\,r}{(1 + r)^n - 1}$, $\qquad \text{Fund}_m = A\,\dfrac{(1 + r)^m - 1}{r}$, $\qquad \text{BV}_m = P - \text{Fund}_m$
>
> The deposit $A$ is always computed over the **full useful life** $n$; the fund is then evaluated at the age $m$ requested.
>
> Example: $P = 1{,}000{,}000\ \text{PHP}$, $S = 100{,}000\ \text{PHP}$, $n = 15$, $r = 6\ \%$: $A = (900{,}000)(0.06)/(2.39656 - 1) = 38{,}666.49\ \text{PHP/yr}$; fund after 5 years $= (38{,}666.49)(5.63709) = 217{,}967\ \text{PHP}$; book value is ₱782,033.

For the same machine at any intermediate age $0 < m < n$, the three methods always rank in one fixed order (Worked Example 4): **diminishing value** gives the lowest book value (writes down fastest early), **straight line** sits in the middle, and **sinking fund** gives the highest book value (writes down slowest early, because compound interest does more of the work in later years).

> [!tip] Quick fact
> - At any mid-life age $m$: $\text{BV}_{\text{diminishing}} < \text{BV}_{\text{straight-line}} < \text{BV}_{\text{sinking-fund}}$.
> - Sinking fund deposit $A$ always uses the **full life $n$**, never the evaluation age $m$.
> - Diminishing value requires $S > 0$; setting $S = 0$ forces $x = 1$.
> - Obsolescence shortens the useful life below the physical life.

## 5. Operating cost

Once the plant is built and synchronized to the grid, daily operation consumes fuel, water-treatment chemicals, lubricating oil, shift-operator wages, supervisory salaries, spare parts and statutory taxes. Unlike fixed charges, the largest operating item (fuel) scales directly with how much energy the plant delivers to the busbar.

The operating expenditure of a plant consists of *(Agulan L10, slide 20; Agulan L10 PS, p. 3)*: fuel, labor, maintenance and repairs, stores (other than fuel), supervision, and taxes.

> [!info] Cost of fuel
> In a thermal station **fuel is the heaviest item of operating cost**, so fuel selection and thermal efficiency dominate operating economics. Fuel cost includes the purchase price at the source **plus transportation and handling** (rail, barge, unloading and coal-yard handling). Annual fuel expenditure varies with **unit fuel price, energy produced and plant efficiency** *(Agulan L10, slide 21; Agulan L10 PS, p. 4)*. The absence of fuel cost is why hydro stations have the lowest operating cost.
>
> Formula: $\text{Annual fuel cost} = (\text{Gross energy generated, kWh})(\text{Heat rate, kJ/kWh})(\text{Fuel price per kJ})$
>
> The plant heat rate is lowered by higher-grade fuel or improved thermodynamic cycle conditions *(Agulan L10, slide 21)*.

**Gross versus net energy.** A thermal station consumes 5 to 8 % of its own electrical output internally to drive boiler feed pumps, forced- and induced-draft fans, coal pulverizers, circulating water pumps and cooling-tower fans. Heat rate is typically stated per **gross** kWh at the generator terminals, whereas electricity is sold and costed per **net** (sent-out) kWh leaving the switchyard:

$$E_n = E_g(1 - f_{\text{aux}}), \qquad \text{Cost per net kWh} = \frac{\text{Total annual cost}}{E_n}$$

**Labor.** Coal-fired thermal stations need the largest workforce (coal handling, ash disposal, boiler and turbine operators, maintenance crews); hydro and diesel plants of equal capacity need fewer staff; automated stations need fewer still, though never zero *(Agulan L10, slide 22)*.

**Supervision.** Salaries of the supervising staff (station superintendent, chief engineer, chemist, shift engineers, supervisors, stores and purchasing officers). Effective supervision reduces forced outages and extends equipment life; coal-fired stations carry higher supervision costs than hydro stations *(Agulan L10, slide 23)*.

**Taxes** under the operating head include income tax, sales tax, social security and employees' security contributions *(Agulan L10, slide 24; Agulan L10 PS, p. 4)*.

![[9.14-07-cost-per-kwh-against-load-factor.webp|620]]
*Cost per kWh against load factor, schematic. The fixed cost is spread over the annual kWh and falls as the load factor rises; the operating cost per kWh stays nearly constant. Drawn for this pack from the cost relation of Section 2 (Agulan L10, slide 6).*

> [!tip] Quick fact
> - **Heat rate** is per **gross** kWh; **cost of energy** is per **net** (sent-out) kWh: always multiply gross energy by $(1 - f_{\text{aux}})$ before dividing total annual cost.
> - Fuel cost includes both **purchase price at the source** and **transportation and handling**.
> - Coal-fired thermal stations require the most labor and supervision; hydro and diesel stations require less.

## 6. Time value of money

A power station spends capital in year $0$, buys fuel and maintenance every year from year $1$ to year $n$, and recovers salvage value in year $n$. Adding raw pesos from year $0$ and year $15$ directly is wrong because a peso available today can be invested to earn interest over those 15 years. Moving every cash flow to a single reference date using compound interest factors puts all costs and savings on an equivalent basis (full derivation and gradient factors are in [[Time Value of Money, Interest and Cash Flow Equivalence]]).

The value of money changes with time through interest and inflation, and because money is scarce relative to competing uses *(Agulan L10, slide 26; Agulan L10 PS, p. 4)*.

> [!info] Interest formulas (compound interest, end-of-year payments)
> With $P$ = present value, $F$ = future value, $U$ = uniform series amount (equal end-of-year payments), $r$ = interest rate per period, and $n$ = number of periods *(Agulan L10 PS, p. 4)*:
>
> | Find | Given | Formula | Factor name | Standard symbol |
> |---|---|---|---|---|
> | $F$ | $P$ | $F = P(1 + r)^n$ | Compound amount | $(F/P, r, n)$ |
> | $P$ | $F$ | $P = F/(1 + r)^n$ | Present worth | $(P/F, r, n)$ |
> | $U$ | $P$ | $U = P\dfrac{r}{1 - (1 + r)^{-n}}$ | Capital recovery (CRF) | $(A/P, r, n)$ |
> | $P$ | $U$ | $P = U\dfrac{1 - (1 + r)^{-n}}{r}$ | Series present worth | $(P/A, r, n)$ |
> | $U$ | $F$ | $U = F\dfrac{r}{(1 + r)^n - 1}$ | Sinking fund | $(A/F, r, n)$ |
> | $F$ | $U$ | $F = U\dfrac{(1 + r)^n - 1}{r}$ | Series compound amount | $(F/A, r, n)$ |
>
> Example: ₱100,000 at 10 % for 5 years: $F = (100{,}000)(1.10)^5 = 161{,}051\ \text{PHP}$ (₱161,051).

Notice how the depreciation and project-comparison formulas are direct applications of this table: the **sinking fund** deposit of Section 4.3 is the $U$-from-$F$ formula with $F = P - S$, and the **capital recovery factor (CRF)** converts a lump-sum first cost $P$ into an equivalent **uniform annual cost** of owning the equipment. Note the identity $\text{CRF} = \text{SFF} + r$, meaning capital recovery equals sinking-fund repayment of principal plus annual interest on the full first cost.

![[9.14-08-cash-flow-p-f-u.webp|680]]
*Cash-flow diagram for the interest formulas: present value $P$ at period 0, equal end-of-period payments $U$ at periods 1 to $n$, future value $F$ at period $n$. Drawn for this pack after Agulan L10 PS, p. 4.*

> [!tip] Quick fact
> - All uniform series formulas assume **end-of-year** payments.
> - Capital recovery factor: $\text{CRF} = \dfrac{r}{1 - (1+r)^{-n}} = \dfrac{r(1+r)^n}{(1+r)^n - 1} = \dfrac{r}{(1+r)^n - 1} + r$.

## 7. Comparing projects: life-cycle cost analysis

Suppose a plant engineer must choose between two replacement motors or two competing generating technologies: one with a lower sticker price and higher electricity draw, the other with a higher sticker price and lower electricity draw. Comparing first costs alone misses 80 % of the lifetime bill (Worked Example 6). Life-cycle cost analysis combines capital, O&M, fuel and salvage into a single figure at one reference basis, following the mutually exclusive comparison rules of [[Evaluating Engineering Alternatives]].

> [!info] Net present value and levelized annual cost
> Two equivalent methods for comparing technology options over their life *(Agulan L10, slide 27)*:
>
> - **Net present value (present worth) method:** every cost over the entire life of each option is discounted back to **time zero**. The result is the lump sum needed today to build, run and maintain the project over its life. This method **requires equal lifetimes** for the options compared (or a common study period such as the least common multiple of lives).
> - **Levelized annual cost (EUAC) method:** the total lifetime cost is converted into **equal annual payments** using the capital recovery factor. Lifetimes **need not be equal**; a shorter-lived option is implicitly assumed to be replaced by an identical unit at the end of its life.
>
> For cost-only alternatives, choose the option with the **smallest total cost**. For revenue-generating projects, choose the option with the **highest net benefit**. When lifetimes are equal, both methods always select the exact same project because $\text{LAC} = \text{NPV} \times \text{CRF}(r, n)$.

![[9.14-10-lifecycle-npv-vs-lac-timeline.webp|580]]
*Life-cycle comparison basis: (a) Net Present Value discounts all cash flows to time 0 and requires equal lifetimes $n_1 = n_2$; (b) Levelized Annual Cost converts each project into an equivalent uniform annual series $U$, permitting direct comparison when $n_1 \ne n_2$. Drawn for this pack after Agulan L10, slide 27.*

> [!tip] Quick fact
> - **Net present value (NPV / PW)** requires **equal lifetimes**; **levelized annual cost (LAC / EUAC)** handles **unequal lifetimes** directly.
> - For equal lifetimes, $\text{LAC} = \text{NPV} \times \text{CRF}(r, n)$, so NPV and LAC always produce the same ranking.

## 8. Cogeneration

In a conventional condensing steam power plant, 55 to 65 % of the fuel's heating value is rejected as low-temperature latent heat to a river, sea or cooling tower so the turbine can exhaust into a deep vacuum. Meanwhile, nearby factories, hospitals, refineries and sugar mills burn separate fuel in package boilers just to make low-pressure process steam or hot water. A cogeneration plant eliminates this double fuel burn by extracting or exhausting steam from the turbine at a slightly higher pressure (say 200 to 600 kPa) and piping that steam directly to the industrial process heater, turning waste heat into a paid thermal product.

> [!info] Cogeneration and trigeneration
> **Cogeneration** (combined heat and power, CHP) is the **simultaneous production of electricity and useful heat** from a single fuel source. Instead of rejecting exhaust heat through cooling towers or condenser water, the plant recovers it for homes, commercial buildings and industrial processes. Cogeneration plants can reach overall energy utilization of around **90 %**, and small modular CHP units can serve remote areas without expensive grid infrastructure *(Agulan L10, slide 28)*.
>
> A **trigeneration** plant (combined cooling, heat and power, CCHP) adds space or process **cooling** to the output, typically by feeding recovered waste heat into an **absorption chiller** *(Agulan L10, slide 28)*.

![[9.14-09-cogeneration-vs-conventional-sankey.webp|600]]
*Energy utilization comparison: a conventional condensing power plant rejects 55 to 65 % of fuel energy to the condenser, whereas a cogeneration (CHP) plant recovers exhaust heat for process steam or heating (and an absorption chiller in CCHP), raising total energy utilization toward 90 %. Drawn for this pack after Agulan L10, slide 28.*

Detailed turbine extraction arrangements (back-pressure vs. extraction-condensing) and the utilization factor calculation are covered in [[Combined Cycle Power Plants#4. Cogeneration|Combined Cycle Power Plants, Section 4]].

> [!tip] Quick fact
> - **Cogeneration (CHP)** = electricity + useful heat from one fuel; energy utilization reaches **about 90 %**.
> - **Trigeneration (CCHP)** = electricity + useful heat + cooling (via an **absorption chiller** driven by recovered heat).

## 9. Energy management systems

Buying high-efficiency boilers and premium motors does not keep energy bills low if steam traps leak, compressed-air lines hiss, chillers run unloaded overnight, and operators have no baseline meter readings to spot drift. An energy management system puts continuous metering, accountability and periodic audits around plant energy use so savings from capital upgrades do not erode over time.

> [!info] Energy management system (EnMS)
> A structured framework through which industrial, commercial and public organizations **manage their energy use**. It identifies opportunities to adopt energy-saving technologies, including low-capital operational measures. According to the International Organization for Standardization (ISO), an EnMS involves **developing and implementing an energy policy, setting achievable targets for energy use, and designing action plans** to reach those targets and measure progress *(Agulan L10, slide 29)*.

**ISO 50001** (*Energy management systems*) is the international standard governing EnMS implementation. It follows the management-system architecture of standards such as ISO 14001 (environmental management) and targets **continual improvement of energy performance**, spanning energy efficiency, energy use and energy consumption. It establishes requirements for metering and measurement, documentation and reporting, and design and procurement practices for equipment, systems, processes and personnel affecting energy performance *(Agulan L10, slide 30)*.

**Why organizations adopt an EnMS** *(Agulan L10, slide 31)*: energy management systematically combines management discipline and engineering technology to improve energy performance, cutting operating costs by raising process efficiency and minimizing avoidable losses.

![[9.14-06-energy-management-system-framework.webp|440]]
*The EnMS framework as a plan-do-check-act cycle: energy policy, planning, implementation and operation, monitoring and measurement, checking and corrective action, internal audit, management review, and continual improvement. Agulan L10, slide 32.*

**Key benefits of an EnMS** *(Agulan L10, slide 33)*:

- Lower operating costs through more efficient energy use.
- Stronger return on investment in energy-efficient equipment.
- Greater staff awareness and active participation in managing plant resources.
- A standardized, repeatable process for energy management across facilities.
- A smaller carbon footprint and lower emissions.

> [!tip] Quick fact
> - **ISO 50001** is the international standard for **Energy Management Systems (EnMS)**, structured on a **Plan-Do-Check-Act (PDCA)** cycle for continual improvement of energy performance (efficiency, use and consumption).

## 10. Worked examples

> [!example] Worked Example 1. Cost of energy for a utility system (Sample Problem 1)
> A utility system has 1,000,000 kW of installed capacity. Because the plants were erected over a period of many years, the average cost is less than the current erection price and may be taken as \$108 per kW. The plants burn coal that costs \$0.33 per $10^6$ Btu, and there is a maintenance cost of \$0.04 per $10^6$ Btu. The average heat rate is 16,200 Btu per gross kWh at a capacity factor of 46 %; the investment charges are 12.5 %. Auxiliary power amounts to 6.1 %, and there is one plant employee per 1800 kW of capacity, with an average salary of \$3900 per year. Calculate the cost of electrical energy in \$ per kWh *(Agulan L10 PS, p. 5)*.
>
> **Basis.** Investment charges are 12.5 % of total capital per year; heat rate is per **gross** kWh; unit energy cost is charged to **net** (sent-out) kWh after subtracting 6.1 % auxiliary power; 8760 h/yr.
>
> **Gross energy generated**
>
> $E_g = (\text{capacity})(\text{CF})(8760\ \text{h/yr}) = (1{,}000{,}000\ \text{kW})(0.46)(8760\ \text{h/yr}) = 4.0296\times10^{9}\ \text{kWh/yr}$
>
> **Annual heat supplied**
>
> $Q = E_g \times \text{heat rate} = (4.0296\times10^9\ \text{kWh})(16{,}200\ \text{Btu/kWh}) = 6.5280\times10^{13}\ \text{Btu/yr}$
>
> **Annual costs**
>
> Investment: $(1{,}000{,}000\ \text{kW})(\$108/\text{kW})(0.125) = \$13{,}500{,}000$
>
> Fuel: $(6.5280\times10^{13}\ \text{Btu})(\$0.33/10^6\ \text{Btu}) = \$21{,}542{,}242$
>
> Maintenance: $(6.5280\times10^{13}\ \text{Btu})(\$0.04/10^6\ \text{Btu}) = \$2{,}611{,}181$
>
> Labor: $\dfrac{1{,}000{,}000\ \text{kW}}{1800\ \text{kW/employee}}(\$3900/\text{employee}) = (555.56)(\$3900) = \$2{,}166{,}667$
>
> Total annual cost: $13{,}500{,}000 + 21{,}542{,}242 + 2{,}611{,}181 + 2{,}166{,}667 = \$39{,}820{,}090$
>
> **Net energy sent out**
>
> $E_n = E_g(1 - 0.061) = (4.0296\times10^9\ \text{kWh})(0.939) = 3.7838\times10^9\ \text{kWh/yr}$
>
> **Cost per net kWh**
>
> $\text{Cost} = \dfrac{\$39{,}820{,}090}{3.7838\times10^9\ \text{kWh}} = \$0.010524/\text{kWh}$
>
> > [!success] Answer
> > $\$0.0105$ per kWh (1.05 ¢/kWh).
>
> Fuel accounts for 54 % of the total annual cost and investment charges 34 %, consistent with the steam-plant proportions of Section 2. The dollar figures reflect the 1970s textbook source; the accounting sequence is identical for modern Philippine peso problems.

> [!example] Worked Example 2. Diesel plant against steam plant (Sample Problem 2)
> Make a comparative analysis of the production cost per kWh of the two plants for which data are given. Annual production is $1\times10^6$ kWh. **Diesel plant:** engine and generator \$53,000; switchboard and wiring \$5600; miscellaneous \$8000; building \$10,500; labor \$350 per month; fixed charges 11 %; oil 4.1 ¢ per liter (0.621 g/mL); fuel economy 0.49 lb/kWh. **Steam plant:** turbogenerator and condenser \$24,000; boiler and stoker \$20,000; switchboard and wiring \$5600; miscellaneous \$10,000; building \$12,000; labor \$450 per month; fixed charges 12 %; coal \$3.5 per ton; fuel economy 1.72 lb/kWh *(Agulan L10 PS, p. 5)*.
>
> **Basis.** 1 kg = 2.20462 lb; 1 ton = 2000 lb (short ton); the oil density is taken as given.[^ps2-data]
>
> **Fixed charges**
>
> Diesel: $(0.11)(\$53{,}000 + \$5600 + \$8000 + \$10{,}500) = (0.11)(\$77{,}100) = \$8481$
>
> Steam: $(0.12)(\$24{,}000 + \$20{,}000 + \$5600 + \$10{,}000 + \$12{,}000) = (0.12)(\$71{,}600) = \$8592$
>
> **Diesel operating cost**
>
> Labor: $(\$350/\text{mo})(12\ \text{mo/yr}) = \$4200$
>
> Fuel mass: $\dfrac{(0.49\ \text{lb/kWh})(10^6\ \text{kWh})}{2.20462\ \text{lb/kg}} = 222{,}261\ \text{kg}$
>
> Fuel volume: $\dfrac{222{,}261\ \text{kg}}{0.621\ \text{kg/L}} = 357{,}907\ \text{L}$
>
> Fuel cost: $(357{,}907\ \text{L})(\$0.041/\text{L}) = \$14{,}674$
>
> Operating total: $\$4200 + \$14{,}674 = \$18{,}874$
>
> **Steam operating cost**
>
> Labor: $(\$450/\text{mo})(12\ \text{mo/yr}) = \$5400$
>
> Coal mass: $\dfrac{(1.72\ \text{lb/kWh})(10^6\ \text{kWh})}{2000\ \text{lb/ton}} = 860\ \text{tons}$
>
> Coal cost: $(860\ \text{tons})(\$3.5/\text{ton}) = \$3010$
>
> Operating total: $\$5400 + \$3010 = \$8410$
>
> **Comparison**
>
> | Cost item | Diesel plant | Steam plant |
> |---|---|---|
> | Fixed charges | \$8481 | \$8592 |
> | Operating cost | \$18,874 | \$8410 |
> | Total annual cost | \$27,355 | \$17,002 |
> | Cost per kWh | 2.74 ¢ | 1.70 ¢ |
>
> > [!success] Answer
> > Diesel plant 2.74 ¢/kWh; steam plant 1.70 ¢/kWh: **the steam plant is more economical**.
>
> Fixed charges are nearly identical; fuel decides the comparison. Even though the diesel engine burns less than a third of the fuel mass per kWh, refined oil costs nearly five times as much as coal for the same annual energy.

> [!example] Worked Example 3. Choosing a replacement motor (Sample Problem 3)
> A 30 hp condensate pump motor has burned out. Manufacturer A offers to replace it (the original was an A motor) for \$510. Manufacturer B offers a cheaper motor at \$400 but can guarantee only 87 % efficiency, whereas the A motor is guaranteed for 89 %. The installation operates 25 % of the time at full load and 75 % of the time at half load, where the two efficiencies become 85 % and 84 % respectively. Assume a comparison period of 5 years, interest at 8 %, and equal maintenance costs. Electric energy costs 1½ ¢ per kWh. (a) Which motor is the more economical to buy? (b) At what energy cost do they become equal alternatives? *(Agulan L10 PS, p. 5)*
>
> **Basis.** The half-load efficiencies follow the order in which the full-load figures were stated: B (87 %) becomes 85 %, A (89 %) becomes 84 %, matching the instructor's solution *(Agulan L10 SOL, p. 3)*. Operation is 8760 h/yr; salvage value is zero; annual capital cost uses the capital recovery factor.
>
> **Average electrical input**
>
> Full-load output: $(30\ \text{hp})(0.746\ \text{kW/hp}) = 22.38\ \text{kW}$; half load $= 11.19\ \text{kW}$
>
> Motor A: $\bar P_A = 0.25\dfrac{22.38\ \text{kW}}{0.89} + 0.75\dfrac{11.19\ \text{kW}}{0.84} = 6.2865 + 9.9911 = 16.2776\ \text{kW}$
>
> Motor B: $\bar P_B = 0.25\dfrac{22.38\ \text{kW}}{0.87} + 0.75\dfrac{11.19\ \text{kW}}{0.85} = 6.4310 + 9.8735 = 16.3045\ \text{kW}$
>
> **Annual energy and energy cost**
>
> Motor A: $E_A = (16.2776\ \text{kW})(8760\ \text{h/yr}) = 142{,}592\ \text{kWh/yr}$; $\quad (142{,}592)(\$0.015) = \$2138.88/\text{yr}$
>
> Motor B: $E_B = (16.3045\ \text{kW})(8760\ \text{h/yr}) = 142{,}828\ \text{kWh/yr}$; $\quad (142{,}828)(\$0.015) = \$2142.42/\text{yr}$
>
> **Annual capital cost**
>
> $\text{CRF} = \dfrac{r(1 + r)^n}{(1 + r)^n - 1} = \dfrac{(0.08)(1.46933)}{0.46933} = 0.25046$
>
> Motor A: $(\$510)(0.25046) = \$127.73/\text{yr}$; $\quad$ Motor B: $(\$400)(0.25046) = \$100.18/\text{yr}$
>
> **(a) Total annual cost**
>
> Motor A: $\$127.73 + \$2138.88 = \$2266.61/\text{yr}$; $\quad$ Motor B: $\$100.18 + \$2142.42 = \$2242.60/\text{yr}$
>
> **(b) Break-even energy rate** $c$ (\$ per kWh)
>
> $127.73 + 142{,}592\,c = 100.18 + 142{,}828\,c$
>
> $c = \dfrac{127.73 - 100.18}{142{,}828 - 142{,}592} = \dfrac{27.55}{236.3} = \$0.1166/\text{kWh}$
>
> > [!success] Answer
> > (a) **Motor B**, by about \$24 a year (\$2242.60 against \$2266.61). (b) The two are equal at **11.7 ¢/kWh**; above that rate motor A's lower energy use pays for its higher price.
>
> The handout's solution uses the approximate capital-charge formula (straight-line depreciation plus average interest), $P/n + (r/2)\left(\frac{n+1}{n}\right)P$, giving \$126.48/yr for A and \$99.20/yr for B, totals of \$2265.36 and \$2241.62 (the same choice), and a break-even rate of 11.5 ¢/kWh.[^ps3-units] The margin is tight enough to depend on the reading of "respectively": if A's half-load efficiency were 85 % and B's 84 %, A would cost \$2250/yr against B's \$2257/yr by the handout's method (\$2251 against \$2258 with CRF), reversing the decision to A.

> [!example] Worked Example 4. Depreciated value by three methods (Sample Problem 4)
> The equipment in a power station costs ₱10,619,544.00 and has a salvage value of ₱40,844.40 at the end of 25 years. Determine the depreciated value of the equipment at the end of 20 years by (a) the straight-line method, (b) the diminishing value method, (c) the sinking fund method at 5 % compound interest *(Agulan L10 PS, p. 5)*.
>
> **Basis.** $P = 10{,}619{,}544.00\ \text{PHP}$, $S = 40{,}844.40\ \text{PHP}$, $n = 25\ \text{yr}$, $m = 20\ \text{yr}$, $r = 0.05$.
>
> **(a) Straight line**
>
> $D = \dfrac{P - S}{n} = \dfrac{10{,}619{,}544.00 - 40{,}844.40}{25} = \dfrac{10{,}578{,}699.60}{25} = 423{,}147.98\ \text{PHP/yr}$
>
> $\text{BV}_{20} = P - 20D = 10{,}619{,}544.00 - (20)(423{,}147.98) = 2{,}156{,}584.32\ \text{PHP}$
>
> **(b) Diminishing value**
>
> $\dfrac{S}{P} = \dfrac{40{,}844.40}{10{,}619{,}544.00} = 0.0038462$
>
> $x = 1 - (0.0038462)^{1/25} = 1 - 0.80057 = 0.19943$
>
> $\text{BV}_{20} = P(1 - x)^{20} = (10{,}619{,}544.00)(0.80057)^{20} = (10{,}619{,}544.00)(0.011696) = 124{,}202\ \text{PHP}$[^ps4-round]
>
> **(c) Sinking fund**
>
> $(1.05)^{25} = 3.38635$
>
> $A = \dfrac{(P - S)\,r}{(1 + r)^n - 1} = \dfrac{(10{,}578{,}699.60)(0.05)}{3.38635 - 1} = \dfrac{528{,}934.98}{2.38635} = 221{,}649.75\ \text{PHP/yr}$
>
> $(1.05)^{20} = 2.65330$
>
> $\text{Fund}_{20} = A\,\dfrac{(1 + r)^{20} - 1}{r} = (221{,}649.75)\dfrac{2.65330 - 1}{0.05} = (221{,}649.75)(33.06595) = 7{,}329{,}061\ \text{PHP}$
>
> $\text{BV}_{20} = P - \text{Fund}_{20} = 10{,}619{,}544.00 - 7{,}329{,}061 = 3{,}290{,}483\ \text{PHP}$
>
> > [!success] Answer
> > (a) ₱2,156,584; (b) ₱124,202; (c) ₱3,290,483.[^ps4-sinking]
>
> ![[9.14-04-depreciation-methods-worked-example.webp|560]]
> *Book value against age for Worked Example 4 ($P = \text{PHP } 10.62\text{ M}$, $S = \text{PHP } 40{,}844$, $n = 25\ \text{yr}$, $r = 5\ \%$): diminishing value writes down fastest early, sinking fund slowest, and all three meet at $S$ at year 25. Drawn for this pack from Agulan L10 PS, p. 5.*
>
> Diminishing value writes off 78.9 % of the equipment value in the first 7 years; sinking fund, whose deposits compound with interest, keeps the highest book value until late in the service life. All three curves converge to the salvage value, ₱40,844.40, at year 25.

> [!example] Worked Example 5. Wind turbine against a savings account (Sample Problem 5)
> Company A installs a wind turbine that costs \$15,000; it will save \$3000 a year in electricity for 10 years, and its salvage value at the end of the 10 years is \$1500. Company B instead invests \$15,000 in a savings account. Taking the inflation- and tax-adjusted interest rate for both to be 5 %, determine which company will have more money after 10 years *(Agulan L10 PS, p. 5)*.
>
> **Basis.** Annual savings are reinvested at 5 % at the end of each year; turbine O&M is neglected.
>
> **Company A (wind turbine)**
>
> $F_{\text{savings}} = U\dfrac{(1 + r)^n - 1}{r} = (\$3000)\dfrac{(1.05)^{10} - 1}{0.05} = (\$3000)\dfrac{1.62889 - 1}{0.05} = (\$3000)(12.5779) = \$37{,}733.68$
>
> $F_A = \$37{,}733.68 + \$1500 = \$39{,}233.68$
>
> **Company B (savings account)**
>
> $F_B = P(1 + r)^n = (\$15{,}000)(1.62889) = \$24{,}433.42$
>
> > [!success] Answer
> > Company A has \$39,233.68, **\$14,800.26 more** than Company B's \$24,433.42.
>
> Simple payback is $15{,}000/3000 = 5$ years. Discounted at 5 %, the present worth of savings reaches \$12,988 after 5 years and \$15,227 after 6 years, so the discounted payback is just under 6 years.

> [!example] Worked Example 6. Three motors compared by net present value (Sample Problem 6)
> An electric motor is to be purchased for a renewable energy application; there are three options. Compare the total costs of a standard, a high-efficiency and a premium-efficiency motor by the net present value method. All three deliver 45 kW mechanical output; their efficiencies are 88, 91 and 94 %; their initial costs \$11,000, \$13,000 and \$14,500; life 10 years; operation 4000 h/yr at an average load factor of 65 %; electricity \$0.10/kWh; O&M \$500/yr; interest 8 %; no salvage value *(Agulan L10 PS, p. 6)*.
>
> **Basis.** Equal 10-year lives allow direct NPV comparison; mechanical energy delivered is $(45\ \text{kW})(0.65)(4000\ \text{h/yr}) = 117{,}000\ \text{kWh/yr}$; electrical input equals mechanical output divided by motor efficiency.
>
> **Series present worth factor**
>
> $(P/A, 8\%, 10) = \dfrac{1 - (1 + r)^{-n}}{r} = \dfrac{1 - (1.08)^{-10}}{0.08} = 6.71008$
>
> **Present worth of O&M (identical for all three motors)**
>
> $P_{\text{O\&M}} = (\$500/\text{yr})(6.71008) = \$3355.04$
>
> **Standard motor (88 %)**
>
> $E = \dfrac{117{,}000\ \text{kWh/yr}}{0.88} = 132{,}954.5\ \text{kWh/yr}$; $\quad \text{Annual electricity} = (132{,}954.5)(\$0.10) = \$13{,}295.45/\text{yr}$
>
> $P_{\text{elec}} = (\$13{,}295.45)(6.71008) = \$89{,}213.58$
>
> $\text{NPV} = \$11{,}000 + \$3355.04 + \$89{,}213.58 = \$103{,}568.62$
>
> **High-efficiency motor (91 %)**
>
> $E = \dfrac{117{,}000\ \text{kWh/yr}}{0.91} = 128{,}571.4\ \text{kWh/yr}$; $\quad \text{Annual electricity} = \$12{,}857.14/\text{yr}$; $\quad P_{\text{elec}} = (\$12{,}857.14)(6.71008) = \$86{,}272.48$
>
> $\text{NPV} = \$13{,}000 + \$3355.04 + \$86{,}272.48 = \$102{,}627.52$
>
> **Premium-efficiency motor (94 %)**
>
> $E = \dfrac{117{,}000\ \text{kWh/yr}}{0.94} = 124{,}468.1\ \text{kWh/yr}$; $\quad \text{Annual electricity} = \$12{,}446.81/\text{yr}$; $\quad P_{\text{elec}} = (\$12{,}446.81)(6.71008) = \$83{,}519.10$
>
> $\text{NPV} = \$14{,}500 + \$3355.04 + \$83{,}519.10 = \$101{,}374.14$
>
> > [!success] Answer
> > The **premium-efficiency motor** has the lowest lifetime cost, \$101,374, saving \$1253 against the high-efficiency motor and \$2194 against the standard motor.
>
> ![[9.14-05-motor-npv-comparison.webp|560]]
> *Stacked NPV cost breakdown for the three 45 kW motors in Worked Example 6: initial purchase price is only 11 to 14 % of lifetime cost, whereas electricity exceeds 80 %. Drawn for this pack from Agulan L10 PS, p. 6.*
>
> As a levelized annual cost ($\text{NPV} \times \text{CRF} = \text{NPV} \times 0.14903$), the three options cost \$15,435, \$15,295 and \$15,108 per year, giving the same ranking. The extra \$3500 spent on the premium motor over the standard motor is recovered by its \$848.65/yr electricity saving in 4.1 years of simple payback.

## 11. Self-checks

> [!question]- 1. Why does running a station at a high load factor lower the cost per kWh when the fuel per kWh stays the same?
> > [!success]- Answer
> > Fixed charges (interest, depreciation, taxes and insurance) remain constant each year regardless of output. Spreading them over more annual kWh lowers the fixed charge per kWh, while running cost per kWh stays nearly constant, pulling the total cost per kWh down toward the running cost.

> [!question]- 2. Rank hydro, nuclear, diesel and steam plants by the share of fixed charges in their cost of generation, and state which has the highest fuel cost.
> > [!success]- Answer
> > Hydro has the highest share of fixed charges (70 to 80 %) and zero fuel cost; nuclear also carries high fixed and O&M charges with low fuel cost; steam plants carry about 50 to 60 % fixed charges and 30 to 40 % fuel; diesel plants have the lowest capital share and the highest fuel cost.

> [!question]- 3. Why is the book value by the sinking fund method always above the straight-line book value before the end of the life?
> > [!success]- Answer
> > Both methods accumulate $P - S$ by year $n$, but sinking-fund deposits are smaller and rely on compound interest, so the fund grows slowly in early years and accelerates near the end. At any age $m < n$, less has accumulated in the fund than under straight-line charges, leaving $P - \text{Fund}_m$ higher.

> [!question]- 4. Why can the diminishing value method not be used when the salvage value is zero?
> > [!success]- Answer
> > The annual rate is $x = 1 - (S/P)^{1/n}$. When $S = 0$, $x = 1$, writing off 100 % of the asset in year 1. A fixed percentage of a remaining balance approaches zero asymptotically and never reaches it, so $S$ must be strictly positive.

> [!question]- 5. Two competing power equipment options have lives of 8 and 12 years. Which comparison method should be used, and why?
> > [!success]- Answer
> > Levelized annual cost (EUAC). Net present value requires equal lifetimes; levelized annual cost expresses each option's lifetime cost as equal yearly payments (assuming replacement with an equivalent unit at the end of the shorter life), allowing direct comparison. (Alternatively, NPV can be computed over a common 24-year least-common-multiple study period.)

> [!question]- 6. What is the present worth of ₱50,000 received at the end of each year for 8 years at 10 %?
> > [!success]- Answer
> > $P = U[1 - (1 + r)^{-n}]/r = (50{,}000)[1 - (1.10)^{-8}]/0.10 = (50{,}000)(5.33493) = 266{,}746\ \text{PHP}$ (₱266,746).

> [!question]- 7. What does ISO 50001 require an organization to establish, and what is its aim?
> > [!success]- Answer
> > An energy management system comprising an energy policy, achievable energy targets, action plans, metering and measurement, documentation, internal audits and management review in a Plan-Do-Check-Act cycle. Its aim is continual improvement of energy performance (efficiency, use and consumption).

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1. Cost of electrical energy per net kWh

- **Spot it:** Gives installed capacity (kW or MW), capital cost per kW, fixed charge rate (%), capacity factor (or load factor + MD), heat rate (Btu/kWh or kJ/kWh), fuel price, maintenance, labor and auxiliary power (%) (Sample Problem 1).
- **3-Minute Steps:**
  1. Compute gross annual energy: $E_g = (\text{Capacity})(\text{CF})(8760)$ (or $(\text{MD})(\text{LF})(8760)$).
  2. Compute annual heat input $Q = E_g \times \text{Heat rate}$, then fuel and maintenance costs from $Q$.
  3. Sum all annual costs: fixed investment charges + fuel + maintenance + labor.
  4. Compute net energy $E_n = E_g(1 - f_{\text{aux}})$ and divide: $\text{Unit cost} = \text{Total annual cost} / E_n$.
- **Traps & conventions:** Heat rate is per **gross** kWh, whereas unit cost is per **net** kWh. Dividing by $E_g$ instead of $E_n$ understates the cost by the auxiliary percentage.
- **Sanity check:** In a thermal plant, fixed charges and fuel together should represent roughly 80 to 90 % of the total annual cost.

### Pattern 2. Comparative production cost of two plant types (Diesel vs. Steam)

- **Spot it:** Lists itemized capital costs, fixed charge rates, monthly labor, fuel price (per liter or per ton) and fuel economy (lb/kWh or kg/kWh) for two stations at the same annual kWh (Sample Problem 2).
- **3-Minute Steps:**
  1. Sum all capital items for each plant and multiply by its fixed charge rate.
  2. Annualize labor ($\times 12$ if monthly) and convert fuel economy $\times$ annual kWh into the pricing unit (L via density for oil; short tons of 2000 lb or metric tons of 1000 kg for coal).
  3. Add fixed charges + labor + fuel for each plant and divide by annual kWh.
- **Traps & conventions:** Watch cents versus dollars (1 ¢ = \$0.01), `1 kg = 2.20462 lb`, `1 short ton = 2000 lb`, and `1 metric ton = 1000 kg`. Density in g/mL equals kg/L numerically.
- **Sanity check:** Diesel fuel mass per kWh is much smaller than coal mass per kWh, but liquid fuel cost per unit mass is far higher.

### Pattern 3. Equipment replacement and break-even energy rate

- **Spot it:** Two machines (typically motors) with different first costs and full/part-load efficiencies, operating fractions, service life $n$, interest rate $r$, and electricity rate $c$; asks which is cheaper and the break-even rate (Sample Problem 3).
- **3-Minute Steps:**
  1. Compute weighted average electrical input power: $\bar P = \sum f_k (P_{\text{out},k} / \eta_k)$, then annual energy $E = \bar P \times \text{hours/yr}$.
  2. Convert each first cost to annual capital cost using $\text{CRF} = r/[1 - (1+r)^{-n}]$ (or straight line + average interest if specified).
  3. Compare $\text{Total}_A = U_A + c E_A$ versus $\text{Total}_B = U_B + c E_B$.
  4. Set $\text{Total}_A = \text{Total}_B$ and solve $c_{\text{BE}} = (U_A - U_B)/(E_B - E_A)$.
- **Traps & conventions:** Divide output power by efficiency (never multiply) to get electrical input. Keep break-even $c$ in \$/kWh before converting to cents/kWh ($\times 100$). Check whether the problem uses CRF or the approximate average-interest formula.
- **Sanity check:** Break-even rate $c_{\text{BE}}$ must be positive only when the more expensive motor uses less annual energy ($U_A > U_B$ and $E_A < E_B$).

### Pattern 4. Depreciation charge and book value at age $m$

- **Spot it:** Gives first cost $P$, salvage value $S$, useful life $n$, evaluation age $m$ (with $m < n$), and interest rate $r$ (for sinking fund); asks for annual charge or book value by straight line, diminishing value, or sinking fund (Sample Problem 4).
- **3-Minute Steps:**
  1. **Straight line:** $D = (P - S)/n$, then $\text{BV}_m = P - mD$.
  2. **Diminishing value:** compute $\text{BV}_m = P(S/P)^{m/n}$ directly (or $x = 1 - (S/P)^{1/n}$ without early rounding, then $P(1-x)^m$).
  3. **Sinking fund:** compute deposit $A = (P - S)r/[(1+r)^n - 1]$ using the **full life $n$**, accumulate to year $m$ with $\text{Fund}_m = A[(1+r)^m - 1]/r$, and subtract $\text{BV}_m = P - \text{Fund}_m$.
- **Traps & conventions:** Never plug $m$ into the denominator of $A$ for sinking fund (that forces $\text{BV}_m = S$). Do not round $x$ to 3 decimals before raising $(1 - x)^m$.
- **Sanity check:** At any $0 < m < n$, verify $S < \text{BV}_{\text{diminishing}} < \text{BV}_{\text{straight-line}} < \text{BV}_{\text{sinking-fund}} < P$.

### Pattern 5. Future worth comparison and payback period

- **Spot it:** Compares buying energy-saving equipment (first cost $P$, annual savings $U$, salvage $S$) against investing $P$ at interest rate $r$ for $n$ years (Sample Problem 5).
- **3-Minute Steps:**
  1. Equipment future worth: $F_A = U[(1+r)^n - 1]/r + S$.
  2. Bank/alternative future worth: $F_B = P(1+r)^n$.
  3. Simple payback $= P / U$; discounted payback is the smallest $k$ where $U[1 - (1+r)^{-k}]/r \ge P$.
- **Traps & conventions:** Add salvage value $S$ directly at year $n$ without compounding it again (it already sits at year $n$).
- **Sanity check:** Discounted payback must always exceed simple payback whenever $r > 0$.

### Pattern 6. Multi-option selection by NPV and levelized annual cost

- **Spot it:** Three or more motors or plant options with identical service life $n$, rated output, load factor, operating hours, efficiencies, first costs, O&M and electricity price (Sample Problem 6).
- **3-Minute Steps:**
  1. Compute mechanical energy delivered: $E_{\text{mech}} = (P_{\text{rated}})(\text{LF})(\text{hours/yr})$.
  2. Compute the single series present worth factor $(P/A, r, n) = [1 - (1+r)^{-n}]/r$.
  3. For each option: $E_{\text{elec}} = E_{\text{mech}}/\eta$, annual energy cost $= E_{\text{elec}} \times c$, then $\text{NPV} = P_0 + (\text{O\&M} + \text{Annual energy cost})(P/A, r, n) - S(1+r)^{-n}$.
  4. Choose the smallest NPV; multiply by $\text{CRF}(r, n)$ if LAC is asked.
- **Traps & conventions:** Remember to include the load factor when computing $E_{\text{mech}}$, and divide by $\eta$ to get electrical input. Subtract salvage present worth if $S > 0$.
- **Sanity check:** For continuous-duty industrial motors, electricity NPV is typically 75 to 90 % of total lifetime cost, so a 2 to 3 percentage point efficiency gain usually outweighs a moderate first-cost premium.

## Appendix A. Formula sheet

**Cost of energy**

| Quantity | Formula | Units |
|---|---|---|
| Gross annual energy | $E_g = (\text{Capacity})(\text{CF})(8760) = (\text{MD})(\text{LF})(8760)$ | kWh/yr |
| Net (sent-out) annual energy | $E_n = E_g(1 - f_{\text{aux}})$ | kWh/yr |
| Annual fuel cost | $E_g \times (\text{Heat rate}) \times (\text{Fuel price per unit heat})$ | PHP/yr or \$/yr |
| Annual fixed charges | $(\text{Fixed charge rate}) \times (\text{Capital cost})$ | PHP/yr or \$/yr |
| Unit cost of energy | $\dfrac{\text{Fixed charges} + \text{Operating costs}}{E_n}$ | PHP/kWh or \$/kWh |

**Depreciation** ($P$ first cost, $S$ salvage value, $n$ useful life, $m$ age, $r$ annual interest rate)

| Method | Annual charge | Book value at age $m$ |
|---|---|---|
| Straight line | $D = \dfrac{P - S}{n}$ | $\text{BV}_m = P - mD$ |
| Diminishing value | Rate $x = 1 - \left(\dfrac{S}{P}\right)^{1/n}$ | $\text{BV}_m = P(1 - x)^m = P\left(\dfrac{S}{P}\right)^{m/n}$ |
| Sinking fund | $A = \dfrac{(P - S)\,r}{(1 + r)^n - 1}$ | $\text{BV}_m = P - A\,\dfrac{(1 + r)^m - 1}{r}$ |

**Time value of money and life-cycle cost** ($P$ present, $F$ future, $U$ uniform annual series, $r$ interest rate, $n$ periods)

| Find | Formula | Factor name |
|---|---|---|
| $F$ from $P$ | $F = P(1 + r)^n$ | Compound amount $(F/P, r, n)$ |
| $P$ from $F$ | $P = F(1 + r)^{-n}$ | Present worth $(P/F, r, n)$ |
| $U$ from $P$ | $U = P\dfrac{r}{1 - (1 + r)^{-n}}$ | Capital recovery $(A/P, r, n)$ |
| $P$ from $U$ | $P = U\dfrac{1 - (1 + r)^{-n}}{r}$ | Series present worth $(P/A, r, n)$ |
| $U$ from $F$ | $U = F\dfrac{r}{(1 + r)^n - 1}$ | Sinking fund $(A/F, r, n)$ |
| $F$ from $U$ | $F = U\dfrac{(1 + r)^n - 1}{r}$ | Series compound amount $(F/A, r, n)$ |
| Approximate annual capital cost | $\dfrac{P}{n} + \dfrac{r}{2}\left(\dfrac{n+1}{n}\right)P$ | Straight line + average interest |
| Simple payback period | $n_{\text{simple}} = \dfrac{P}{\text{Annual net savings}}$ | Years (ignores interest) |
| Net present value (cost) | $\text{NPV} = P_0 + (\text{Annual O\&M + Energy})(P/A, r, n) - S(P/F, r, n)$ | PHP or \$ (equal lives) |
| Levelized annual cost (EUAC) | $\text{LAC} = \text{NPV} \times \text{CRF}(r, n)$ | PHP/yr or \$/yr (any lives) |

## Appendix B. Board traps

1. **Heat rate per gross kWh, cost per net kWh:** subtract auxiliary power ($E_n = E_g(1 - f_{\text{aux}})$) before dividing total annual cost.
2. **Capacity factor multiplies installed capacity;** load factor multiplies maximum demand (peak load).
3. **Sinking fund deposit uses the full useful life $n$,** never the intermediate age $m$ at which book value is asked.
4. **Diminishing value rate $x$ is applied to the remaining book value,** not the original cost, and requires $S > 0$.
5. **Mid-life book value ranking:** diminishing value $<$ straight line $<$ sinking fund at any $0 < m < n$.
6. **Mass and ton conversions:** $1\ \text{kg} = 2.20462\ \text{lb}$; $1\ \text{short ton} = 2000\ \text{lb}$; $1\ \text{metric ton} = 1000\ \text{kg}$. Always verify which ton the problem uses.
7. **Cents versus dollars:** a rate in ¢/kWh is $0.01$ times the rate in \$/kWh; never confuse 11.5 ¢/kWh with \$11.5/kWh.
8. **Uniform series formulas assume end-of-year payments.**
9. **Net present value requires equal lifetimes;** levelized annual cost (EUAC) compares unequal lifetimes directly.
10. **Fixed charges depend on kW installed;** operating (running) costs depend on kWh generated.
11. **Cost proportions by plant type:** hydro has the highest fixed-charge share (70 to 80 %); diesel has the highest fuel cost; nuclear has low fuel and high fixed/O&M cost.
12. **Obsolescence shortens the useful life** used in depreciation below the physical life of the machine.
13. **Motor electrical input divides by efficiency:** $P_{\text{elec}} = P_{\text{mech}} / \eta$, never $P_{\text{mech}} \times \eta$.
14. **Capital recovery vs. approximate average interest (convention split):** Agulan L10 SOL uses straight-line depreciation plus average interest $P/n + (r/2)\frac{n+1}{n}P$ in Sample Problem 3, whereas exact engineering economy uses the capital recovery factor $P\,\text{CRF}(r, n)$. Both are shown in Worked Example 3; use CRF unless the problem specifies straight-line plus average interest.

## Appendix C. Source index

**Agulan, Lesson 10 Power Plant Economics (35 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 to 2 | Title; final topics | Not used (title and course outline) |
| 3 | Learning objectives | Overview |
| 4 to 5 | Introduction: economic analysis; cash flow diagram | §1 (figure `9.14-01-cash-flow-diagram.webp`) |
| 6 to 9 | Economics of power generation; cost structure by plant type; units and efficiency | §2 (figure `9.14-02-cost-versus-investment-and-capacity.webp`) |
| 10 | Factors affecting power plant design | §3 |
| 11 | Effect of plant type on cost | §4 |
| 12 | Initial cost | §4.1 |
| 13 | Rate of interest; amortization | §4.2 |
| 14 to 19 | Depreciation; straight-line, diminishing value and sinking fund methods (figures) | §4.3; curves redrawn in `9.14-04-depreciation-methods-worked-example.webp` |
| 20 to 24 | Operational cost: fuel, labor, supervision, taxes | §5 (schematic `9.14-07-cost-per-kwh-against-load-factor.webp`) |
| 25 | Effect of plant type on fixed elements | §4.1 |
| 26 | Time value of money | §6 (schematic `9.14-08-cash-flow-p-f-u.webp`) |
| 27 | Comparison of projects by life-cycle cost | §7 (schematic `9.14-10-lifecycle-npv-vs-lac-timeline.webp`) |
| 28 | Cogeneration; trigeneration | §8 (schematic `9.14-09-cogeneration-vs-conventional-sankey.webp`) |
| 29 to 31 | Energy management system; ISO 50001; why organizations need an EnMS | §9 |
| 32 | EnMS framework | §9 (figure `9.14-06-energy-management-system-framework.webp`) |
| 33 | Benefits of an EnMS | §9 |
| 34 | Sample problems (title) | Not used; problems are in the handout |
| 35 | Closing slide | Not used |

**Agulan, Module 10 Problem Solving handout (6 pages)**

| Page | Content | Placed in |
|---|---|---|
| 1 | Objectives; economics of power generation; economic analysis | §1, §2 |
| 2 | Factors affecting design; fixed cost; initial cost; interest; depreciation | §3, §4 |
| 3 | Depreciation methods and formulas | §4.3 |
| 4 | Operational cost; time value of money | §5, §6 |
| 5 | Sample problems 1 to 5 | Worked Examples 1 to 5 |
| 6 | Sample problem 6 | Worked Example 6 (chart `9.14-05-motor-npv-comparison.webp`) |

**Agulan, Module 10 Solution (9 pages)**

| Page | Content | Placed in |
|---|---|---|
| 1 | Solution of problem 1 | Worked Example 1 (answer confirmed) |
| 2 to 3 | Solution of problem 2; start of problem 3 | Worked Examples 2 and 3; footnote `ps2-data` |
| 4 | Problem 3, comparison and break-even rate | Worked Example 3; footnote `ps3-units` |
| 5 | Solution of problem 4 | Worked Example 4; footnotes `ps4-round`, `ps4-sinking` |
| 6 | Solution of problem 5 | Worked Example 5 (answer confirmed) |
| 7 to 9 | Solution of problem 6 | Worked Example 6 (answer confirmed) |

**Figure asset index (`.webp` in `Images/`, see `Images/FIGURES-SPEC.md`)**

| Filename | Section | Basis |
|---|---|---|
| `9.14-01-cash-flow-diagram.webp` | §1 | Convert existing `9.14-01-cash-flow-diagram.png` (Agulan L10, slide 5) |
| `9.14-02-cost-versus-investment-and-capacity.webp` | §2 | Convert existing `9.14-02-cost-versus-investment-and-capacity.png` (Agulan L10, slide 9) |
| `9.14-07-cost-per-kwh-against-load-factor.webp` | §5 | Convert existing `9.14-07-cost-per-kwh-against-load-factor.png` (Agulan L10, slide 6) |
| `9.14-08-cash-flow-p-f-u.webp` | §6 | Convert existing `9.14-08-cash-flow-p-f-u.png` (Agulan L10 PS, p. 4) |
| `9.14-10-lifecycle-npv-vs-lac-timeline.webp` | §7 | Generate new timeline schematic (Agulan L10, slide 27) |
| `9.14-09-cogeneration-vs-conventional-sankey.webp` | §8 | Generate new energy-flow schematic (Agulan L10, slide 28) |
| `9.14-06-energy-management-system-framework.webp` | §9 | Convert existing `9.14-06-energy-management-system-framework.png` (Agulan L10, slide 32) |
| `9.14-04-depreciation-methods-worked-example.webp` | §10 (WE 4) | Convert existing `9.14-04-depreciation-methods-worked-example.png` (Agulan L10 PS, p. 5) |
| `9.14-05-motor-npv-comparison.webp` | §10 (WE 6) | Convert existing `9.14-05-motor-npv-comparison.png` (Agulan L10 PS, p. 6) |

[^ps2-data]: The solution (pp. 2 to 3) writes the conversion as "1 kg/2.05 lb," but its numbers (0.222 kg/kWh from 0.49 lb/kWh, and 0.78 kg/kWh from 1.72 lb/kWh) were computed with 2.205 lb/kg; 2.05 is a misprint. For the steam plant it converts pounds to kilograms and back to pounds before dividing by 2000 lb/ton, a round trip that changes nothing, and it prints the steam plant's operating total once as "\$58,409.825," a misprint for \$8409.825 (\$5400 + \$3009.825), which is the figure its comparison table uses. The oil density of 0.621 g/mL given in the problem is low for diesel oil (typically 0.82 to 0.86 g/mL); it is used as given, and with a realistic density the diesel plant's fuel cost would be about 25 % lower, still well above the steam plant's.

[^ps3-units]: The solution (p. 4) states the break-even energy cost as "x = \$11.545/kW-hr." The unknown in its equation was the energy rate in **cents**, since the operating costs were scaled from the 1.5 ¢ rate; the result is 11.5 **¢**/kWh (\$0.115/kWh), not \$11.545 per kWh.

[^ps4-round]: The solution (p. 5) rounds the rate to $x = 0.1994$ before raising $(1 - x)$ to the 20th power and obtains ₱124,284.68. Raised to the 20th power, the rounding of the fourth decimal changes the result by about 0.07 %; with the unrounded rate the value is ₱124,202 (equivalently $P(S/P)^{20/25}$).

[^ps4-sinking]: The solution (p. 5) computes the sinking fund deposit with $n = 20$ years, the age asked, instead of the useful life of 25 years. A fund built over 20 years accumulates the whole $P - S$ by year 20, so the solution's value at 20 years comes out equal to the salvage value, ₱40,844.40, as if the equipment were fully depreciated five years early. The deposit must be based on the 25-year life, ₱221,649.75 a year, which leaves a book value of ₱3,290,483 at 20 years.
