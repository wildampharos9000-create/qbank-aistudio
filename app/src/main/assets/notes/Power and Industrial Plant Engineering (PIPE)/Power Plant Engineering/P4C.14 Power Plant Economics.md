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
---

# Power Plant Economics

> [!abstract] Overview
> - **Economic analysis** of a power project: total lifetime cost, comparison of alternatives, payback period.
> - **Economics of power generation:** fixed and operating costs, their proportions by plant type, and the six ways to reduce the cost per kWh; the trade-off between capital cost and efficiency.
> - **Factors affecting plant design.**
> - **Fixed cost:** initial cost, interest and amortization, and **depreciation** by the straight-line, diminishing value and sinking fund methods.
> - **Operating cost:** fuel, labor, maintenance, supervision, taxes; the effect of plant type on the fixed elements.
> - **Time value of money** and the comparison of projects by **net present value** and **levelized annual cost**.
> - **Cogeneration** and **energy management systems** (ISO 50001).
> - **Worked examples:** all six problems of the Module 10 handout, checked against the instructor's solution.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 10 Power Plant Economics* (NEUST ME 414, 35 slides; cited as Agulan L10), its *Problem Solving* handout (6 pages, problems 1 to 6; cited as Agulan L10 PS) and the *Solution* to those problems (9 pages; cited as Agulan L10 SOL). The load factor, capacity factor and the cost per kWh as a function of load factor, the depreciation table and the tariffs are in [[P4C.7 Variable Load Problems#8. Economics of power generation|9.7, Section 8]]; this pack builds on them.

**How to read this pack.** Sections 1 to 5 are the cost vocabulary, which is what the board asks in theory questions. Sections 6 and 7 are the time-value tools. Section 10 works the six problems. All of them reduce to one of two questions: **what does a kilowatt-hour cost** (sum the annual costs, divide by the annual energy), or **which alternative is cheaper** (put every cost on the same time basis, present or annual, and compare).

**Assumed background.** Load factor, capacity factor and annual energy ([[P4C.7 Variable Load Problems]]); heat rate ([[P4C.2 Steam Power Plant Layout, Circuits and Components]]); compound interest.

---

## 1. Economic analysis

> [!info] Economic analysis
> A calculation of the **total cost of a project over its lifetime**, which allows the cost of competing projects and technologies to be compared. It also gives the **payback period** of a project. The decision whether to implement a project rests on the economic analysis together with the technical analysis *(Agulan L10, slide 4; Agulan L10 PS, p. 1)*.

![[9.14-01-cash-flow-diagram.png|520]]
*Cash flow diagram of a project: the capital cost at time zero (down), annual cash flows such as O&M costs over the life (down), and the salvage value at the end of year n (up). Agulan L10, slide 5.*

> [!info] Payback period
> The time needed for the savings (or net income) of a project to repay its first cost. The **simple payback** ignores interest: first cost divided by annual savings. The **discounted payback** counts each year's saving at its present worth, and is longer.
>
> Example: a \$15,000 wind turbine saving \$3000 a year: simple payback $15{,}000/3000 = 5$ years; at 5 % interest the discounted savings pass \$15,000 during the sixth year (Worked Example 5).

---

## 2. Economics of power generation

**Economy is the main principle** of power plant design: power should be supplied to the consumer **at the lowest possible cost per kWh** *(Agulan L10, slide 6; Agulan L10 PS, p. 1)*.

> [!info] Fixed cost and operating cost
> The total cost of generation is the sum of **fixed cost** and **operating cost** *(Agulan L10, slide 6; Agulan L10 PS, p. 1)*.
>
> - **Fixed cost:** interest on capital, depreciation, taxes, insurance and management cost. It depends on the **capacity installed**, and is incurred whether or not the plant runs.
> - **Operating cost:** fuel, labor, repairs, stores and supervision. It depends on the **energy generated**.
>
> Cost per kWh $= \dfrac{\text{annual fixed cost}}{\text{annual kWh}} + \text{operating cost per kWh}$

**The cost of generation can be reduced by** *(Agulan L10, slide 6; Agulan L10 PS, p. 1)*:

1. Selecting equipment of **longer life** and proper capacities.
2. Running the station at a **high load factor**.
3. Increasing the **efficiency** of the plant.
4. Proper maintenance, to avoid breakdowns.
5. Good supervision, which is reflected in fewer breakdowns and longer plant life.
6. A plant of simple design that does not need highly skilled personnel.

**The cost structure depends on the plant type** *(Agulan L10, slide 7)*. In a **nuclear** plant, fuel costs are relatively low and fixed and O&M charges are high. In a **diesel** plant, fuel cost is high. In a **hydro** plant the fixed charges are **70 to 80 %** of the cost of generation. In a **steam** plant fuel is the heaviest operating item; a typical proportion is:

| Item | Share of generating cost (steam plant) |
|---|---|
| Fuel | 30 to 40 % |
| Fixed charges | 50 to 60 % |
| Operation and maintenance | 5 to 10 % |

*(Agulan L10, slide 7)*

**Units and efficiency** *(Agulan L10, slide 8)*. Generating units should run at about full load, or at the load where they are most efficient; the size and number of units are chosen to **fit the load curve as closely as possible**, while keeping the reliability and continuity of supply ([[P4C.7 Variable Load Problems#6. Selection of units and planning of the plant|9.7, Section 6]]). The capital cost of equipment rises with its efficiency; the benefit is lower fuel consumption. As the investment in efficiency rises, the fixed cost rises and the operating cost falls, so the **total annual cost has a minimum** at an optimum investment *(Agulan L10, slide 8)*.

![[9.14-02-cost-versus-investment-and-capacity.png|600]]
*(a) Annual fixed, operating and total cost against the investment in efficiency; the total has a minimum. (b) Cost against plant capacity for three plants A, B, C, and the unit cost, which falls as capacity rises. Agulan L10, slide 9.*

> [!tip] Quick fact
> - Fixed charges depend on kW installed; running costs on kWh generated.
> - Hydro: highest fixed-charge share (70 to 80 %). Diesel: highest fuel cost. Nuclear: low fuel, high fixed cost.

---

## 3. Factors affecting power plant design

*(Agulan L10, slide 10; Agulan L10 PS, p. 2)*

1. Location of the plant
2. Availability of water
3. Availability of labor near the plant
4. Land cost
5. Low operating cost
6. Low maintenance cost
7. Low cost of energy generated
8. Low capital cost

The factors for selecting among plant types (load, fuel, water, transport, land, environment and so on) are listed in [[P4C.12 Combined Cycle Power Plants#8. Comparison and selection of power plants|9.12, Section 8]].

---

## 4. Fixed cost

The cost of a plant depends on whether a new plant is set up, an existing plant is replaced, or a plant is extended. The analysis separates **fixed cost** (initial cost, interest, depreciation, taxes, insurance) from **operational cost** *(Agulan L10, slide 11; Agulan L10 PS, p. 2)*.

### 4.1 Initial cost

The initial cost of a power station includes *(Agulan L10, slide 12; Agulan L10 PS, p. 2)*: land; buildings; equipment; installation; and **overhead charges**, which include transportation, stores and storekeeping, and **interest during construction**.

The fixed elements of a plant are its land, buildings, equipment, the installation of machines, and design and planning. They are not movable, every one of them is added to the final cost of the product (the kilowatt-hour), and so they are the first things settled when a plant is established *(Agulan L10, slide 25)*.

### 4.2 Interest and amortization

> [!info] Interest
> The money invested in a plant is obtained as loans, through bonds and shares, or from the owners' own funds. **Interest** is the difference between money borrowed and money returned. It may be **simple** (a percentage per annum on the principal) or **compound** (added to the principal, so that it earns interest in later years). Even when owners invest their own capital, interest is charged, because they could otherwise have earned it in another investment or a bank deposit *(Agulan L10, slide 13; Agulan L10 PS, p. 2)*.
>
> **Amortization** is the periodic repayment of the principal as a uniform annual expense *(Agulan L10, slide 13)*.

### 4.3 Depreciation

> [!info] Depreciation
> The decrease in the value of equipment through **deterioration** (corrosion, weathering, wear and tear) and through **obsolescence**. With rapid improvements in design, obsolescence matters greatly: better models with a lower overall cost of generation make it necessary to replace old equipment before its useful life is spent, so the life assumed in the calculation is shorter than the plant could physically last *(Agulan L10, slide 14; Agulan L10 PS, p. 2)*.

The three methods *(Agulan L10, slides 14 to 19; Agulan L10 PS, p. 3)*, with $P$ = first cost, $S$ = salvage (scrap) value, $n$ = useful life in years, $r$ = annual interest rate:

> [!info] Straight-line method
> The simplest and most common method: a **constant charge every year**, equal to the total depreciation divided by the useful life. The book value falls linearly.
>
> Formula: $D = \dfrac{P - S}{n}$, $\qquad$ book value after $m$ years $= P - mD$
>
> Example: $P = ₱1{,}000{,}000$, $S = ₱100{,}000$, $n = 15$: $D = ₱60{,}000$ per year; book value after 5 years ₱700,000.

> [!info] Diminishing value (declining balance) method
> A charge is made every year at a **fixed rate on the diminished (book) value**: first on the initial cost, then on each year's remaining value. The charges are large in the early years and small later.
>
> Formula: $x = 1 - \left(\dfrac{S}{P}\right)^{1/n}$, $\qquad$ book value after $m$ years $= P(1 - x)^m$
>
> $x$ is the annual **rate** of depreciation (a fraction), chosen so that the value reaches $S$ after $n$ years. The method needs $S > 0$: with no salvage value the rate would be 100 %.
>
> Example: $P = ₱1{,}000{,}000$, $S = ₱100{,}000$, $n = 15$: $x = 1 - (0.1)^{1/15} = 0.14230$; book value after 5 years $= (1{,}000{,}000)(0.85770)^5 = ₱464{,}159$.

> [!info] Sinking fund method
> A **fixed annual charge** is deposited in a fund that earns **compound interest**; the deposits plus their interest accumulate to the cost of replacement, $P - S$, at the end of the useful life. The book value after $m$ years is the first cost less the amount in the fund.
>
> Formula: $A = \dfrac{(P - S)\,r}{(1 + r)^n - 1}$, $\qquad$ fund after $m$ years $= A\,\dfrac{(1 + r)^m - 1}{r}$, $\qquad$ book value $= P - \text{fund}$
>
> The deposit $A$ is always computed over the **full useful life** $n$; the fund is then evaluated at the year $m$ asked.
>
> Example: $P = ₱1{,}000{,}000$, $S = ₱100{,}000$, $n = 15$, $r = 6\ \%$: $A = (900{,}000)(0.06)/(2.39656 - 1) = ₱38{,}666$; fund after 5 years $= (38{,}666.49)(5.63709) = ₱217{,}967$; book value ₱782,033.

The three methods give three different book values for the same machine at the same age (Worked Example 4): the diminishing value method writes the plant down fastest, the sinking fund method slowest.

> [!tip] Quick fact
> - Straight line falls linearly; diminishing value writes down fastest early; sinking fund slowest early.
> - Sinking fund deposit uses the **full life $n$**, even when the value at an earlier age is asked.
> - Obsolescence shortens the useful life below the physical life.

---

## 5. Operating cost

The operating expenditure of a plant consists of *(Agulan L10, slide 20; Agulan L10 PS, p. 3)*: fuel; labor; maintenance and repairs; stores (other than fuel); supervision; taxes.

> [!info] Cost of fuel
> In a thermal station **fuel is the heaviest item of operating cost**, so the choice of fuel and economy in its use are important considerations in design; the highest practicable thermal efficiency keeps the fuel charges down. The cost of fuel includes its price at the source **and its transportation and handling**. Its cost per year varies with **the unit price of the fuel, the energy produced and the efficiency** of the plant *(Agulan L10, slide 21; Agulan L10 PS, p. 4)*. The absence of fuel cost is what makes the operating cost of a hydro plant low.
>
> Formula: $\text{fuel cost} = (\text{energy generated, kWh})(\text{heat rate, kJ/kWh})(\text{fuel price per kJ})$
>
> The plant heat rate can be improved by better fuel or better thermodynamic conditions in the design *(Agulan L10, slide 21)*.

**Labor.** The most labor is needed by a coal-fired thermal plant; a hydro or diesel plant of equal capacity needs fewer people; an automatic station needs fewer still, though never none *(Agulan L10, slide 22)*.

**Supervision.** The salaries of the supervising staff (superintendent, chief engineer, chemist, engineers, supervisors, stores and purchasing officers); good supervision shows in fewer breakdowns and longer plant life; coal-fired stations carry more of this cost than hydro stations *(Agulan L10, slide 23)*.

**Taxes** under the operating head: income tax, sales tax, social security and employees' security *(Agulan L10, slide 24; Agulan L10 PS, p. 4)*.

![[9.14-07-cost-per-kwh-against-load-factor.png|620]]
*Cost per kWh against load factor, schematic. The fixed cost is spread over the annual kWh and falls as the load factor rises; the operating cost per kWh stays nearly constant. Drawn for this pack from the cost relation of Section 2 (Agulan L10, slide 6).*

> [!tip] Quick fact
> Heat rate is per **gross** kWh, cost per **net** kWh: subtract the auxiliary power before dividing.

---

## 6. Time value of money

The value of money changes with time, through interest and inflation, and because money is always scarce relative to what people want to buy with it *(Agulan L10, slide 26; Agulan L10 PS, p. 4)*. A sum today is worth more than the same sum a year from now, because today's sum can earn interest in the meantime.

> [!info] Interest formulas (compound interest, end-of-year payments)
> $P$ = present value; $F$ = future value; $U$ = uniform series amount (equal end-of-year payments); $r$ = interest rate per period; $n$ = number of periods *(Agulan L10 PS, p. 4)*.
>
> | Find | Given | Formula | Factor name |
> |---|---|---|---|
> | $F$ | $P$ | $F = P(1 + r)^n$ | Compound amount |
> | $P$ | $F$ | $P = F/(1 + r)^n$ | Present worth |
> | $U$ | $P$ | $U = P\dfrac{r}{1 - (1 + r)^{-n}}$ | Capital recovery |
> | $P$ | $U$ | $P = U\dfrac{1 - (1 + r)^{-n}}{r}$ | Series present worth |
> | $U$ | $F$ | $U = F\dfrac{r}{(1 + r)^n - 1}$ | Sinking fund |
> | $F$ | $U$ | $F = U\dfrac{(1 + r)^n - 1}{r}$ | Series compound amount |
>
> Example: ₱100,000 at 10 % for 5 years: $F = (100{,}000)(1.10)^5 = ₱161{,}051$.

The sinking fund depreciation of Section 4.3 is the $U$-from-$F$ formula with $F = P - S$, and the capital recovery factor turns a first cost into an equivalent **uniform annual cost** of owning the equipment.

![[9.14-08-cash-flow-p-f-u.png|680]]
*Cash-flow diagram for the interest formulas: present value $P$ at period 0, equal end-of-period payments $U$ at periods 1 to $n$, future value $F$ at period $n$. Drawn for this pack after Agulan L10 PS, p. 4.*

> [!tip] Quick fact
> Uniform series formulas assume **end-of-year** payments.

---

## 7. Comparing projects: life-cycle cost analysis

> [!info] Net present value and levelized annual cost
> Two equivalent ways to compare technology options over their life *(Agulan L10, slide 27)*:
>
> - **Net present value (present worth) method:** every cost over the whole life of each option is brought to its value **at the present time**. The result is the investment needed today to carry out the project for its whole life. The method **requires equal lifetimes** for the options compared.
> - **Levelized annual cost method:** the total cost over the life is expressed as **equal annual payments**. The lifetimes **need not be equal**; an option with a shorter life is assumed to be replaced by an equivalent one at the end of its life.
>
> In both, the project with the **smallest total cost** is chosen; if the projects yield net benefits instead, the one with the **highest benefit**. Both methods point to the same project.

> [!tip] Quick fact
> Net present value needs equal lifetimes; levelized annual cost works with unequal lifetimes.

---

## 8. Cogeneration

> [!info] Cogeneration and trigeneration
> **Cogeneration** (combined heat and power, CHP) is the **simultaneous production of electricity and useful heat** from a single fuel. In an ordinary power plant the heat left after generation is rejected to the environment through cooling towers or cooling water; in a cogeneration plant it is recovered for homes, businesses and industry. Cogeneration plants can reach energy utilization of around **90 %**, and small plants can supply remote areas without expensive grid infrastructure *(Agulan L10, slide 28)*.
>
> A **trigeneration** plant (combined cooling, heat and power, CCHP) produces cooling as well, usually with an absorption chiller driven by the recovered heat *(Agulan L10, slide 28)*.

The plant arrangements and the utilization factor are in [[P4C.12 Combined Cycle Power Plants#4. Cogeneration|9.12, Section 4]].

---

## 9. Energy management systems

> [!info] Energy management system (EnMS)
> A framework through which industrial, commercial and public organizations **manage their energy use**. It helps identify opportunities to adopt energy-saving technologies, including measures that need little capital. According to the International Organization for Standardization (ISO), an energy management system involves **developing and implementing an energy policy, setting achievable targets for energy use, and designing action plans** to reach them and measure progress *(Agulan L10, slide 29)*.

**ISO 50001** (Energy management systems) is the applicable standard. It follows the management-system structure of standards such as ISO 14001 (environmental management), and aims at **continual improvement of energy performance**, including efficiency, use and consumption. It sets requirements for measurement, documentation and reporting, and for design and procurement practices for equipment, systems, processes and personnel that affect energy performance *(Agulan L10, slide 30)*.

**Why organizations need an EnMS** *(Agulan L10, slide 31)*: energy management is a systematic use of management and technology to improve energy performance; it reduces operating cost by raising process efficiency and minimizing losses.

![[9.14-06-energy-management-system-framework.png|440]]
*The EnMS framework as a plan-do-check-act cycle: energy policy, planning, implementation and operation, monitoring and measurement, checking and corrective action, internal audit, management review, and continual improvement. Agulan L10, slide 32.*

**Benefits** *(Agulan L10, slide 33)*: lower operating costs through more efficient energy use; a significant return on investment in equipment; awareness and participation of staff in managing resources; a standard process for energy management across the organization; a smaller carbon footprint.

---

## 10. Worked examples

> [!example] Worked Example 1. Cost of energy for a utility system (Sample Problem 1)
> A utility system has 1,000,000 kW of installed capacity. Because the plants were erected over a period of many years, the average cost is less than the current erection price and may be taken as \$108 per kW. The plants burn coal that costs \$0.33 per 10⁶ Btu, and there is a maintenance cost of \$0.04 per 10⁶ Btu. The average heat rate is 16,200 Btu per gross kWh at a capacity factor of 46 %; the investment charges are 12.5 %. Auxiliary power amounts to 6.1 %, and there is one plant employee per 1800 kW of capacity, with an average salary of \$3900 per year. Calculate the cost of electrical energy in \$ per kWh *(Agulan L10 PS, p. 5)*.
>
> **Basis.** The investment charges are 12.5 % of the capital per year; the heat rate is per **gross** kWh; the cost is charged to the **net** (sent-out) kWh, after the auxiliary power.
>
> **Gross energy generated**
>
> $E_g = (\text{capacity})(\text{CF})(8760) = (1{,}000{,}000\ \text{kW})(0.46)(8760\ \text{h}) = 4.0296\times10^{9}\ \text{kWh}$
>
> **Heat supplied**
>
> $Q = E_g \times \text{heat rate} = (4.0296\times10^9)(16{,}200) = 6.5280\times10^{13}\ \text{Btu}$
>
> **Annual costs**
>
> Investment: $(1{,}000{,}000\ \text{kW})(\$108/\text{kW})(0.125) = \$13{,}500{,}000$
>
> Fuel: $(6.5280\times10^{13}\ \text{Btu})(\$0.33/10^6\ \text{Btu}) = \$21{,}542{,}242$
>
> Maintenance: $(6.5280\times10^{13})(\$0.04/10^6) = \$2{,}611{,}181$
>
> Labor: $\dfrac{1{,}000{,}000\ \text{kW}}{1800\ \text{kW/employee}}(\$3900) = (555.6)(\$3900) = \$2{,}166{,}667$
>
> Total: $13{,}500{,}000 + 21{,}542{,}242 + 2{,}611{,}181 + 2{,}166{,}667 = \$39{,}820{,}090$
>
> **Net energy sent out**
>
> $E_n = E_g(1 - 0.061) = (4.0296\times10^9)(0.939) = 3.7838\times10^9\ \text{kWh}$
>
> **Cost per kWh**
>
> $\text{Cost} = \dfrac{\$39{,}820{,}090}{3.7838\times10^9\ \text{kWh}} = \$0.010524/\text{kWh}$
>
> > [!success] Answer
> > $\$0.0105$ per kWh (1.05 ¢/kWh).
>
> Fuel is 54 % of the total and the investment charges 34 %, close to the typical proportions of Section 2. The prices are those of the 1970s source problem; the method, not the magnitude, is the point.

> [!example] Worked Example 2. Diesel plant against steam plant (Sample Problem 2)
> Make a comparative analysis of the production cost per kWh of the two plants for which data are given. Annual production is $1\times10^6$ kWh. **Diesel plant:** engine and generator \$53,000; switchboard and wiring \$5600; miscellaneous \$8000; building \$10,500; labor \$350 per month; fixed charges 11 %; oil 4.1 ¢ per liter (0.621 g/mL); fuel economy 0.49 lb/kWh. **Steam plant:** turbogenerator and condenser \$24,000; boiler and stoker \$20,000; switchboard and wiring \$5600; miscellaneous \$10,000; building \$12,000; labor \$450 per month; fixed charges 12 %; coal \$3.5 per ton; fuel economy 1.72 lb/kWh *(Agulan L10 PS, p. 5)*.
>
> **Basis.** 1 kg = 2.20462 lb; 1 ton = 2000 lb (short ton); the oil density is taken as given.[^ps2-data]
>
> **Fixed charges**
>
> Diesel: $(0.11)(53{,}000 + 5600 + 8000 + 10{,}500) = (0.11)(77{,}100) = \$8481$
>
> Steam: $(0.12)(24{,}000 + 20{,}000 + 5600 + 10{,}000 + 12{,}000) = (0.12)(71{,}600) = \$8592$
>
> **Diesel operating cost**
>
> Labor: $(\$350)(12) = \$4200$
>
> Fuel mass: $\dfrac{(0.49\ \text{lb/kWh})(10^6\ \text{kWh})}{2.20462\ \text{lb/kg}} = 222{,}261\ \text{kg}$
>
> Fuel volume: $\dfrac{222{,}261\ \text{kg}}{0.621\ \text{kg/L}} = 357{,}907\ \text{L}$
>
> Fuel cost: $(357{,}907\ \text{L})(\$0.041/\text{L}) = \$14{,}674$
>
> Operating total: $4200 + 14{,}674 = \$18{,}874$
>
> **Steam operating cost**
>
> Labor: $(\$450)(12) = \$5400$
>
> Coal: $\dfrac{(1.72\ \text{lb/kWh})(10^6\ \text{kWh})}{2000\ \text{lb/ton}} = 860\ \text{tons}$; $\quad$ cost $= (860)(\$3.5) = \$3010$
>
> Operating total: $5400 + 3010 = \$8410$
>
> **Comparison**
>
> | | Diesel plant | Steam plant |
> |---|---|---|
> | Fixed charges | \$8481 | \$8592 |
> | Operating cost | \$18,874 | \$8410 |
> | Total | \$27,355 | \$17,002 |
> | Cost per kWh | 2.74 ¢ | 1.70 ¢ |
>
> > [!success] Answer
> > Diesel plant 2.74 ¢/kWh; steam plant 1.70 ¢/kWh: **the steam plant is more economical**.
>
> The fixed charges are almost equal; the difference is fuel, oil at about 4 ¢ per liter against coal at \$3.50 per ton. The diesel plant's fuel costs nearly five times the steam plant's for the same energy, even though the diesel engine uses less than a third of the fuel mass per kWh.

> [!example] Worked Example 3. Choosing a replacement motor (Sample Problem 3)
> A 30 hp condensate pump motor has burned out. Manufacturer A offers to replace it (the original was an A motor) for \$510. Manufacturer B offers a cheaper motor at \$400 but can guarantee only 87 % efficiency, whereas the A motor is guaranteed for 89 %. The installation operates 25 % of the time at full load and 75 % of the time at half load, where the two efficiencies become 85 % and 84 % respectively. Assume a comparison period of 5 years, interest at 8 %, and equal maintenance costs. Electric energy costs 1½ ¢ per kWh. (a) Which motor is the more economical to buy? (b) At what energy cost do they become equal alternatives? *(Agulan L10 PS, p. 5)*
>
> **Basis.** The half-load efficiencies follow the order in which the full-load figures were stated: B (87 %) becomes 85 %, A (89 %) becomes 84 %, as in the instructor's solution *(Agulan L10 SOL, p. 3)*. Operation 8760 h/yr; no salvage value; the annual capital cost is found with the capital recovery factor.
>
> **Average electrical input**
>
> Full-load output: $(30\ \text{hp})(0.746\ \text{kW/hp}) = 22.38\ \text{kW}$; half load 11.19 kW
>
> A: $\bar P_A = 0.25\dfrac{22.38}{0.89} + 0.75\dfrac{11.19}{0.84} = 0.25(25.146) + 0.75(13.321) = 6.2865 + 9.9911 = 16.2776\ \text{kW}$
>
> B: $\bar P_B = 0.25\dfrac{22.38}{0.87} + 0.75\dfrac{11.19}{0.85} = 0.25(25.724) + 0.75(13.165) = 6.4310 + 9.8735 = 16.3045\ \text{kW}$
>
> **Annual energy and energy cost**
>
> A: $E_A = (16.2776)(8760) = 142{,}592\ \text{kWh}$; $\quad (142{,}592)(\$0.015) = \$2138.88$
>
> B: $E_B = (16.3045)(8760) = 142{,}828\ \text{kWh}$; $\quad (142{,}828)(\$0.015) = \$2142.42$
>
> **Annual capital cost**
>
> $\text{CRF} = \dfrac{r(1 + r)^n}{(1 + r)^n - 1} = \dfrac{(0.08)(1.46933)}{0.46933} = 0.25046$
>
> A: $(510)(0.25046) = \$127.73$; $\quad$ B: $(400)(0.25046) = \$100.18$
>
> **(a) Total annual cost**
>
> A: $127.73 + 2138.88 = \$2266.61$; $\quad$ B: $100.18 + 2142.42 = \$2242.60$
>
> **(b) Break-even energy rate** $c$ (\$ per kWh)
>
> $127.73 + 142{,}592\,c = 100.18 + 142{,}828\,c$
>
> $c = \dfrac{127.73 - 100.18}{142{,}828 - 142{,}592} = \dfrac{27.55}{236.3} = \$0.1166/\text{kWh}$
>
> > [!success] Answer
> > (a) **Motor B**, by about \$24 a year (\$2242.60 against \$2266.61). (b) The two are equal at about **11.7 ¢/kWh**; above that rate motor A's lower energy use pays for its higher price.
>
> The handout's solution charges capital as straight-line depreciation plus average interest, $P/n + (r/2)\left(\frac{n+1}{n}\right)P$, which gives \$126.48 for A and \$99.20 for B, totals of \$2265.36 and \$2241.62, the same choice, and a break-even rate of 11.5 ¢/kWh.[^ps3-units] The decision is close enough to depend on the reading of "respectively": if A's half-load efficiency were 85 % and B's 84 %, A would cost \$2250 a year and B \$2257 by the handout's method (\$2251 and \$2258 with the capital recovery factor), and A would win.

> [!example] Worked Example 4. Depreciated value by three methods (Sample Problem 4)
> The equipment in a power station costs ₱10,619,544.00 and has a salvage value of ₱40,844.40 at the end of 25 years. Determine the depreciated value of the equipment at the end of 20 years by (a) the straight-line method, (b) the diminishing value method, (c) the sinking fund method at 5 % compound interest *(Agulan L10 PS, p. 5)*.
>
> **(a) Straight line**
>
> $D = \dfrac{P - S}{n} = \dfrac{10{,}619{,}544 - 40{,}844.40}{25} = \dfrac{10{,}578{,}699.60}{25} = ₱423{,}147.98$ per year
>
> $\text{BV}_{20} = P - 20D = 10{,}619{,}544 - (20)(423{,}147.98) = ₱2{,}156{,}584.32$
>
> **(b) Diminishing value**
>
> $\dfrac{S}{P} = \dfrac{40{,}844.40}{10{,}619{,}544} = 0.0038462$
>
> $x = 1 - (0.0038462)^{1/25} = 1 - 0.80057 = 0.19943$
>
> $\text{BV}_{20} = P(1 - x)^{20} = (10{,}619{,}544)(0.80057)^{20} = (10{,}619{,}544)(0.011696) = ₱124{,}202$[^ps4-round]
>
> **(c) Sinking fund**
>
> $(1.05)^{25} = 3.38635$
>
> $A = \dfrac{(P - S)\,r}{(1 + r)^n - 1} = \dfrac{(10{,}578{,}699.60)(0.05)}{3.38635 - 1} = \dfrac{528{,}934.98}{2.38635} = ₱221{,}649.75$ per year
>
> $(1.05)^{20} = 2.65330$
>
> $\text{Fund}_{20} = A\,\dfrac{(1 + r)^{20} - 1}{r} = (221{,}649.75)\dfrac{2.65330 - 1}{0.05} = (221{,}649.75)(33.06595) = ₱7{,}329{,}061$
>
> $\text{BV}_{20} = P - \text{Fund}_{20} = 10{,}619{,}544 - 7{,}329{,}061 = ₱3{,}290{,}483$
>
> > [!success] Answer
> > (a) ₱2,156,584; (b) ₱124,202; (c) ₱3,290,483.[^ps4-sinking]
>
> ![[9.14-04-depreciation-methods-worked-example.png|560]]
>
> The diminishing value method writes about 80 % of the value off in the first 7 years (78.9 %); the sinking fund method, whose deposits grow with interest, leaves the most value on the books until late in the life. All three reach the salvage value, ₱40,844.40, at 25 years.

> [!example] Worked Example 5. Wind turbine against a savings account (Sample Problem 5)
> Company A installs a wind turbine that costs \$15,000; it will save \$3000 a year in electricity for 10 years, and its salvage value at the end of the 10 years is \$1500. Company B instead invests \$15,000 in a savings account. Taking the inflation- and tax-adjusted interest rate for both to be 5 %, determine which company will have more money after 10 years *(Agulan L10 PS, p. 5)*.
>
> **Basis.** The savings are reinvested at 5 % as they occur (end of each year); O&M of the turbine neglected.
>
> **Company A**
>
> $F_{savings} = U\dfrac{(1 + r)^n - 1}{r} = (3000)\dfrac{(1.05)^{10} - 1}{0.05} = (3000)\dfrac{1.62889 - 1}{0.05} = (3000)(12.5779) = \$37{,}733.68$
>
> $F_A = 37{,}733.68 + 1500 = \$39{,}233.68$
>
> **Company B**
>
> $F_B = P(1 + r)^n = (15{,}000)(1.62889) = \$24{,}433.42$
>
> > [!success] Answer
> > Company A has \$39,233.68, **\$14,800.26 more** than company B's \$24,433.42.
>
> Simple payback: $15{,}000/3000 = 5$ years. Discounted at 5 %, the savings' present worth reaches \$12,988 after 5 years and \$15,227 after 6, so the discounted payback is just under 6 years.

> [!example] Worked Example 6. Three motors compared by net present value (Sample Problem 6)
> An electric motor is to be purchased for a renewable energy application; there are three options. Compare the total costs of a standard, a high-efficiency and a premium-efficiency motor by the net present value method. All three deliver 45 kW mechanical output; their efficiencies are 88, 91 and 94 %; their initial costs \$11,000, \$13,000 and \$14,500; life 10 years; operation 4000 h/yr at an average load factor of 65 %; electricity \$0.10/kWh; O&M \$500/yr; interest 8 %; no salvage value *(Agulan L10 PS, p. 6)*.
>
> **Series present worth factor**
>
> $\dfrac{1 - (1 + r)^{-n}}{r} = \dfrac{1 - (1.08)^{-10}}{0.08} = 6.71008$
>
> **O&M, all three motors**
>
> $P_{O\&M} = (500)(6.71008) = \$3355.04$
>
> **Standard motor (88 %)**
>
> $E = \dfrac{(45\ \text{kW})(0.65)(4000\ \text{h/yr})}{0.88} = 132{,}954.5\ \text{kWh/yr}$; $\quad$ cost $= (132{,}954.5)(0.10) = \$13{,}295.45$/yr
>
> $P_{elec} = (13{,}295.45)(6.71008) = \$89{,}213.58$
>
> $\text{NPV} = 11{,}000 + 3355.04 + 89{,}213.58 = \$103{,}568.62$
>
> **High-efficiency motor (91 %)**
>
> $E = \dfrac{117{,}000}{0.91} = 128{,}571.4\ \text{kWh/yr}$; $\quad$ cost $= \$12{,}857.14$/yr; $\quad P_{elec} = (12{,}857.14)(6.71008) = \$86{,}272.48$
>
> $\text{NPV} = 13{,}000 + 3355.04 + 86{,}272.48 = \$102{,}627.52$
>
> **Premium-efficiency motor (94 %)**
>
> $E = \dfrac{117{,}000}{0.94} = 124{,}468.1\ \text{kWh/yr}$; $\quad$ cost $= \$12{,}446.81$/yr; $\quad P_{elec} = (12{,}446.81)(6.71008) = \$83{,}519.10$
>
> $\text{NPV} = 14{,}500 + 3355.04 + 83{,}519.10 = \$101{,}374.14$
>
> > [!success] Answer
> > The **premium-efficiency motor** has the lowest lifetime cost, \$101,374, about \$1253 less than the high-efficiency motor and \$2194 less than the standard motor.
>
> ![[9.14-05-motor-npv-comparison.png|560]]
>
> The purchase price is only 11 to 14 % of the lifetime cost; the electricity is over 80 %. As a levelized annual cost ($\text{NPV}\times 0.14903$) the three are \$15,435, \$15,295 and \$15,108 a year, the same ranking. The extra \$3500 for the premium motor is repaid by its energy saving, \$848.65 a year against the standard motor, in about 4.1 years of simple payback.

---

## 11. Self-checks

> [!question]- 1. Why does running a station at a high load factor lower the cost per kWh, when the fuel per kWh is the same?
> > [!success]- Answer
> > The fixed charges (interest, depreciation, taxes, insurance) are the same each year whatever the output. Spread over more kilowatt-hours, they add less to each one. The fuel and other running costs per kWh stay nearly constant, so the total cost per kWh falls toward the running cost as the load factor rises.

> [!question]- 2. Rank hydro, nuclear, diesel and steam plants by the share of fixed charges in their cost of generation, and say which has the highest fuel cost.
> > [!success]- Answer
> > Hydro has the highest share of fixed charges (70 to 80 %) and no fuel cost; nuclear also has high fixed and O&M charges and low fuel cost; steam plants have about 50 to 60 % fixed charges with fuel 30 to 40 %; diesel plants have the lowest capital cost and the highest fuel cost.

> [!question]- 3. Why is the book value by the sinking fund method always above the straight-line book value before the end of the life?
> > [!success]- Answer
> > Both methods accumulate $P - S$ by the end of the life, but the sinking fund's deposits are smaller and earn compound interest, so the fund grows slowly at first and fast at the end. At any earlier age less has been accumulated than under straight-line charges, so the book value, $P$ less the accumulation, is higher.

> [!question]- 4. Why can the diminishing value method not be used when the salvage value is zero?
> > [!success]- Answer
> > The rate is $x = 1 - (S/P)^{1/n}$. With $S = 0$, $x = 1$: the whole value would be written off in the first year. A fixed percentage of a declining balance approaches zero but never reaches it, so the method needs a positive salvage value.

> [!question]- 5. Two options have lives of 8 and 12 years. Which comparison method should be used, and why?
> > [!success]- Answer
> > The levelized annual cost method. The net present value method requires equal lifetimes; the annual method expresses each option's life cost as equal yearly payments, assuming a shorter-lived option is replaced by an equivalent one, so options of different lives compare directly. (Alternatively, the net present values can be compared over a common 24-year period with replacements.)

> [!question]- 6. What is the present worth of ₱50,000 received at the end of each year for 8 years at 10 %?
> > [!success]- Answer
> > $P = U[1 - (1 + r)^{-n}]/r = (50{,}000)[1 - (1.10)^{-8}]/0.10 = (50{,}000)(5.33493) = ₱266{,}746$.

> [!question]- 7. What does ISO 50001 require an organization to set up, and what is its aim?
> > [!success]- Answer
> > An energy management system: an energy policy, achievable targets for energy use, action plans to reach them, and measurement, documentation and review of energy performance, in a plan-do-check-act cycle. Its aim is continual improvement of energy performance: efficiency, use and consumption.

---

## Appendix A. Formula sheet

**Cost of energy**

| Quantity | Formula |
|---|---|
| Annual energy | $E = (\text{capacity})(\text{CF})(8760)$ or $(\text{peak})(\text{LF})(8760)$ |
| Fuel cost | $E \times \text{heat rate} \times \text{fuel price per unit energy}$ |
| Net energy | $E_n = E_g(1 - \text{auxiliary fraction})$ |
| Cost per kWh | (fixed charges + operating costs) / net kWh |
| Fixed charges | (rate) × (capital cost) |

**Depreciation** ($P$ first cost, $S$ salvage, $n$ life, $m$ age, $r$ interest)

| Method | Annual charge | Book value at age $m$ |
|---|---|---|
| Straight line | $D = (P - S)/n$ | $P - mD$ |
| Diminishing value | rate $x = 1 - (S/P)^{1/n}$ | $P(1 - x)^m$ |
| Sinking fund | $A = (P - S)r/[(1 + r)^n - 1]$ | $P - A[(1 + r)^m - 1]/r$ |

**Time value of money**

| Find | Formula |
|---|---|
| $F$ from $P$ | $F = P(1 + r)^n$ |
| $P$ from $F$ | $P = F(1 + r)^{-n}$ |
| $U$ from $P$ (capital recovery) | $U = P\,r/[1 - (1 + r)^{-n}]$ |
| $P$ from $U$ | $P = U[1 - (1 + r)^{-n}]/r$ |
| $U$ from $F$ (sinking fund) | $U = F\,r/[(1 + r)^n - 1]$ |
| $F$ from $U$ | $F = U[(1 + r)^n - 1]/r$ |
| Straight line + average interest (approximate annual capital cost) | $P/n + (r/2)\left(\frac{n+1}{n}\right)P$ |

## Appendix B. Board traps

1. **Heat rate per gross kWh, cost per net kWh:** subtract the auxiliary power before dividing.
2. **Capacity factor multiplies the installed capacity;** load factor multiplies the peak load.
3. **Sinking fund deposit uses the full life $n$,** even when the question asks for the value at an earlier age.
4. **Diminishing value rate $x$ is a fraction of the remaining value,** not a fixed amount; it needs $S > 0$.
5. **Straight-line value falls linearly; diminishing value fastest early; sinking fund slowest early.**
6. **1 kg = 2.2046 lb; 1 short ton = 2000 lb; 1 metric ton = 1000 kg.** State which ton is used.
7. **Cents and dollars:** a rate in ¢/kWh is one hundredth of the same rate in \$/kWh.
8. **Uniform series formulas assume end-of-year payments.**
9. **Net present value needs equal lifetimes;** levelized annual cost does not.
10. **Fixed charges depend on kW installed; running costs on kWh generated.**
11. **Hydro: highest fixed-charge share (70 to 80 %); diesel: highest fuel cost; nuclear: low fuel, high fixed cost.**
12. **Obsolescence shortens the useful life** used in depreciation below the physical life.

---

## Appendix C. Source index

**Agulan, Lesson 10 Power Plant Economics (35 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 to 2 | Title; final topics | Not used (title and course outline) |
| 3 | Learning objectives | Overview |
| 4 to 5 | Introduction: economic analysis; cash flow diagram | §1 (figure 9.14-01) |
| 6 to 9 | Economics of power generation; cost structure by plant type; units and efficiency | §2 (figure 9.14-02) |
| 10 | Factors affecting power plant design | §3 |
| 11 | Effect of plant type on cost | §4 |
| 12 | Initial cost | §4.1 |
| 13 | Rate of interest; amortization | §4.2 |
| 14 to 19 | Depreciation; straight-line, diminishing value and sinking fund methods (figures) | §4.3; curves redrawn in figure 9.14-04 |
| 20 to 24 | Operational cost: fuel, labor, supervision, taxes | §5 |
| 25 | Effect of plant type on fixed elements | §4.1 |
| 26 | Time value of money | §6 |
| 27 | Comparison of projects by life-cycle cost | §7 |
| 28 | Cogeneration; trigeneration | §8 |
| 29 to 31 | Energy management system; ISO 50001; why organizations need an EnMS | §9 |
| 32 | EnMS framework | §9 (figure 9.14-06) |
| 33 | Benefits of an EnMS | §9 |
| 34 | Sample problems (title) | Not used; the problems are those of the handout |
| 35 | Closing slide | Not used |

**Agulan, Module 10 Problem Solving handout (6 pages)**

| Page | Content | Placed in |
|---|---|---|
| 1 | Objectives; economics of power generation; economic analysis | §1, §2 |
| 2 | Factors affecting design; fixed cost; initial cost; interest; depreciation | §3, §4 |
| 3 | Depreciation methods and formulas | §4.3 |
| 4 | Operational cost; time value of money | §5, §6 |
| 5 | Sample problems 1 to 5 | Worked Examples 1 to 5 |
| 6 | Sample problem 6 | Worked Example 6 |

**Agulan, Module 10 Solution (9 pages)**

| Page | Content | Placed in |
|---|---|---|
| 1 | Solution of problem 1 | Worked Example 1 (answer confirmed) |
| 2 to 3 | Solution of problem 2; start of problem 3 | Worked Examples 2 and 3; footnote ps2-data |
| 4 | Problem 3, comparison and break-even rate | Worked Example 3; footnote ps3-units |
| 5 | Solution of problem 4 | Worked Example 4; footnotes ps4-round, ps4-sinking |
| 6 | Solution of problem 5 | Worked Example 5 (answer confirmed) |
| 7 to 9 | Solution of problem 6 | Worked Example 6 (answer confirmed) |

---

[^ps2-data]: The solution (pp. 2 to 3) writes the conversion as "1 kg/2.05 lb," but its numbers (0.222 kg/kWh from 0.49 lb/kWh, and 0.78 kg/kWh from 1.72 lb/kWh) were computed with 2.205 lb/kg; 2.05 is a misprint. For the steam plant it converts pounds to kilograms and back to pounds before dividing by 2000 lb/ton, a round trip that changes nothing, and it prints the steam plant's operating total once as "\$58,409.825," a misprint for \$8409.825 (\$5400 + \$3009.825), which is the figure its comparison table uses. The oil density of 0.621 g/mL given in the problem is low for diesel oil (typically 0.82 to 0.86 g/mL); it is used as given, and with a realistic density the diesel plant's fuel cost would be about 25 % lower, still well above the steam plant's.

[^ps3-units]: The solution (p. 4) states the break-even energy cost as "x = \$11.545/kW-hr." The unknown in its equation was the energy rate in **cents**, since the operating costs were scaled from the 1.5 ¢ rate; the result is 11.5 **¢**/kWh (\$0.115/kWh), not \$11.545 per kWh.

[^ps4-round]: The solution (p. 5) rounds the rate to $x = 0.1994$ before raising $(1 - x)$ to the 20th power and obtains ₱124,284.68. Raised to the 20th power, the rounding of the fourth decimal changes the result by about 0.07 %; with the unrounded rate the value is ₱124,202 (equivalently $P(S/P)^{20/25}$).

[^ps4-sinking]: The solution (p. 5) computes the sinking fund deposit with $n = 20$ years, the age asked, instead of the useful life of 25 years. A fund built over 20 years accumulates the whole $P - S$ by year 20, so the solution's value at 20 years comes out equal to the salvage value, ₱40,844.40, as if the equipment were fully depreciated five years early. The deposit must be based on the 25-year life, ₱221,649.75 a year, which leaves a book value of ₱3,290,483 at 20 years.
