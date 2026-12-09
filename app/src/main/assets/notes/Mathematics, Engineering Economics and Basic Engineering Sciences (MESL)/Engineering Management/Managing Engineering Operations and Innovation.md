---
type: reading-pack
area: Mathematics, Engineering Economics and Basic Engineering Sciences
subject: Engineering Management
topic: "Management & organization"
subtopic:
  - Production & Operations Management
  - Quality & Reliability Management
  - Technology & Innovation Management
concepts:
  - Productivity, capacity, layout, line balancing, location
  - Inventory models (EOQ, quantity discounts, production lot size, reorder point, safety stock, ABC)
  - MRP, bill-of-materials explosion, JIT, kanban, lean
  - TQM, Deming's 14 points, Juran, Crosby, cost of quality
  - Control charts, process capability, six sigma, FMEA
  - Reliability, availability, maintenance management, OEE
  - Innovation, R&D, stage-gate
  - Intellectual property under RA 8293
sources:
  - "Heizer & Render, Operations Management, chapters on productivity, layout, inventory, MRP, JIT and lean, quality, maintenance and reliability, cited by chapter only"
  - "Stevenson, Operations Management, chapters on inventory, MRP, quality control, reliability, cited by chapter only"
  - "Morse & Babcock, Managing Engineering and Technology, chapters on operations, quality, technology and innovation, cited by chapter only"
  - "Republic Act No. 8293, Intellectual Property Code of the Philippines, by section"
status: unread
board-subject: MESL
tags:
  - engineering-management
  - operations
  - inventory
  - quality
  - reliability
  - ip-code
semester: 2nd Year - 2nd Semester
needs:
  - "[[Controlling and Project Management]]"
---

# [[Managing Engineering Operations and Innovation]] Managing Engineering Operations and Innovation

> [!abstract] Overview
> - **Section 1:** productivity, capacity, layouts, line balancing, location.
> - **Section 2:** inventory: EOQ, quantity discounts, production lot size, reorder point and safety stock, ABC.
> - **Sections 3 and 4:** MRP with BOM explosion; JIT, kanban and lean.
> - **Section 5:** quality: Deming's 14 points, Juran, Crosby, TQM, cost of quality, control charts, Cp and Cpk, six sigma, FMEA.
> - **Sections 6 and 7:** reliability, availability, maintenance, OEE, age replacement.
> - **Sections 8 and 9:** innovation and R&D; intellectual property under RA 8293 with the term of each right.
> - **Related packs:** [[Decision Making and Planning]] (forecasting, queuing), [[Organizing, Staffing and Leading]], [[Controlling and Project Management]].

**Sources.** The course has no assigned textbook text in this collection, so the pack is taught from standard references cited by chapter only: Heizer and Render, *Operations Management*; Stevenson, *Operations Management*; Morse and Babcock, *Managing Engineering and Technology*. Control-chart constants and reliability models follow Montgomery and Ebeling. Intellectual property is cited from RA 8293 by section. Appendix C lists them.

**How to read this pack.** Sections 1 to 4, 6 and 7 are calculation, each method with a worked example. Section 5 mixes names (recognition) with charts and indices (calculation). Sections 8 and 9 are recognition and fixed numbers. Money is in pesos (PHP); example numbers are illustrative.

**Assumed background.** Interest and cost language from [[Time Value of Money, Interest and Cash Flow Equivalence]] and [[Replacement, Breakeven and Risk]]; the normal distribution from Engineering Data Analysis; Deming's place in history from [[Foundations of Engineering Management]].

---

## 1. Operations management and productivity

### 1.1 The operations system

> [!info] Operations management
> **Operations management** designs, runs and improves the system that converts inputs (materials, labor, capital, energy, information) into goods and services. Decisions fall in three horizons: **strategic** (capacity, location, process, layout), **tactical** (aggregate plan, inventory policy, workforce) and **operational** (scheduling, control).
>
> *(Heizer & Render, introduction; Stevenson, introduction)*

![[16.5-01-operations-system.png|600]]
*Figure 1. The operations system and its three decision horizons. Drawn for this pack.*

> [!tip] Quick fact
> - **Competitive priorities:** cost, quality, delivery (speed and dependability), flexibility.
> - **Process types** by volume: project, job shop (low volume, high variety), batch, assembly line, continuous flow.
> - Goods can be stored; services cannot.

### 1.2 Productivity and capacity

> [!info] Productivity
> **Productivity** $=\text{output}/\text{input}$. **Partial** productivity uses one input (units per labor-hour). **Multifactor** productivity divides output value by the total value of all inputs. Growth $=(P_2-P_1)/P_1$.
>
> *(Heizer & Render, productivity)*

> [!example] Worked Example 1. Partial and multifactor productivity
> Month 1: 8,400 units from 2,100 labor-hours at PHP 180, materials PHP 252,000, energy and overhead PHP 84,000. Month 2: 9,100 units from 2,170 labor-hours, materials PHP 273,000, energy and overhead PHP 92,000. Price PHP 95 per unit in both months. Find the growth in labor and multifactor productivity.
>
> **Basis.** Constant prices. *(Heizer & Render, productivity)*
>
> **Month 1:** output $8{,}400(95)=798{,}000$; inputs $378{,}000+252{,}000+84{,}000=714{,}000$. $P_{\text{lab}}=4.000$ units/h; $P_{\text{MF}}=1.1176$.
>
> **Month 2:** output $864{,}500$; inputs $390{,}600+273{,}000+92{,}000=755{,}600$. $P_{\text{lab}}=4.194$; $P_{\text{MF}}=1.1441$.
>
> **Growth:** labor $(4.1935-4.0)/4.0=+4.84\ \%$; multifactor $(1.1441-1.1176)/1.1176=+2.37\ \%$.
>
> > [!success] Answer
> > Labor productivity **+4.84 %**, multifactor **+2.37 %**. Labor alone overstates the gain because materials productivity did not move.

> [!info] Capacity measures
> **Design capacity** is the ideal maximum output; **effective capacity** allows for product mix, maintenance and scheduling. **Utilization** $=\text{actual}/\text{design}$; **efficiency** $=\text{actual}/\text{effective}$. For design 1,000, effective 850 and actual 765 units per day: utilization $76.5\ \%$, efficiency $90\ \%$.
>
> *(Heizer & Render, capacity planning)*

### 1.3 Facility layout

![[16.5-02-layout-types.png|700]]
*Figure 2. The four basic layouts. Drawn for this pack after the standard classification.*

| Layout | Used when | Strength | Weakness |
|---|---|---|---|
| Process | low volume, high variety | flexible machines | high WIP, complex routing |
| Product (line) | high volume, low variety | low unit cost | inflexible; one stoppage halts the line |
| Cellular (group technology) | families of similar parts | short flow, less handling | needs stable part families |
| Fixed-position | one large product (ship, bridge) | product stays still | crews and parts must be brought in |

> [!tip] Quick fact
> **Line balancing** belongs to the product layout; **load-distance** and **from-to** matrices to the process layout. **Group technology** classifies parts so similar parts share a cell.

### 1.4 Line balancing

Tasks have times and **precedence**. Balancing assigns tasks to the fewest stations without exceeding the **cycle time** $CT=\text{available time}/\text{demand}$. Minimum stations $N_{\min}=\lceil\sum t/CT\rceil$; efficiency $=\sum t/(N\,CT)$. The **largest-candidate rule** fills a station with the longest available task that fits, then opens a new station. *(Heizer & Render, layout strategies)*

> [!example] Worked Example 2. Balancing an eight-task line
> A line works 420 min per day for 300 units per day. Tasks (min, predecessors): A 0.9 (none), B 0.6 (A), C 0.5 (A), D 1.2 (B), E 0.8 (C), F 0.7 (D, E), G 0.9 (F), H 0.7 (G). Find $CT$, $N_{\min}$, an assignment and the efficiency.
>
> $CT=420/300=1.40$ min. $\sum t=6.3$ min. $N_{\min}=\lceil6.3/1.40\rceil=\lceil4.50\rceil=5$.
>
> | Station | Tasks | Time, min | Idle, min |
> |---|---|---|---|
> | 1 | A, C | 1.40 | 0.00 |
> | 2 | E, B | 1.40 | 0.00 |
> | 3 | D | 1.20 | 0.20 |
> | 4 | F | 0.70 | 0.70 |
> | 5 | G | 0.90 | 0.50 |
> | 6 | H | 0.70 | 0.70 |
>
> $\text{Efficiency}=6.3/(6\times1.40)=0.750$.
>
> > [!success] Answer
> > $CT=1.40$ min; theoretical minimum 5 stations; the assignment needs **6**, efficiency **75 %**.[^six-stations] The longest station time sets the real output: $420/1.40=300$ units per day.

![[16.5-03-line-balance.png|640]]
*Figure 3. Precedence diagram and stations for Worked Example 2 (times in minutes).*

### 1.5 Location and aggregate planning

**Location.** The **factor-rating method** takes the site with the highest weighted score $\sum w_ix_i$. **Cost-volume analysis** gives each site $TC=F+vQ$; the crossover between sites is $Q^*=(F_j-F_i)/(v_i-v_j)$. The **center of gravity** method places the site at $\bar x=\sum w_ix_i/\sum w_i$.

> [!example] Worked Example 3. Location by cost-volume
> Sites X, Y, Z have fixed cost and variable cost per unit of PHP 1,200,000 and PHP 95; PHP 1,800,000 and PHP 70; PHP 2,600,000 and PHP 52. Find the crossovers and the cheapest site at 40,000 units per year.
>
> $Q_{XY}=(1{,}800{,}000-1{,}200{,}000)/(95-70)=24{,}000$; $Q_{YZ}=(2{,}600{,}000-1{,}800{,}000)/(70-52)=44{,}444$.
>
> $TC_X=1{,}200{,}000+95(40{,}000)=5{,}000{,}000$; $TC_Y=1{,}800{,}000+70(40{,}000)=4{,}600{,}000$; $TC_Z=2{,}600{,}000+52(40{,}000)=4{,}680{,}000$.
>
> > [!success] Answer
> > X is cheapest below 24,000 units, Y from 24,000 to 44,444, Z above. At 40,000 units **Y** wins at **PHP 4,600,000**.

**Aggregate planning** sets output rate, workforce and inventory over 3 to 18 months. The **level strategy** holds output constant and lets inventory absorb demand swings (holding cost); the **chase strategy** matches output to demand by changing the workforce (hiring and layoff cost). For demand 400, 500, 700, 600 (holding PHP 2.50 per unit-period; rate increases PHP 12 and decreases PHP 8 per unit, starting from a rate of 400), level output is 550 per period: ending inventories 150, 200, 50, 0 give holding cost $(400)(2.50)=\text{PHP }1{,}000$, against chase change costs of $100(12)+200(12)+100(8)=\text{PHP }4{,}400$ Which is cheaper depends on the cost rates.

---
## 2. Inventory management

### 2.1 Costs and types

> [!info] Inventory
> **Inventory** is the stock of materials, work in process (WIP), finished goods and maintenance, repair and operating (MRO) supplies held to decouple supply from demand. **Safety stock** absorbs uncertainty in demand or lead time.
>
> *(Heizer & Render, inventory management; Stevenson, inventory management)*

Three costs drive the models: **ordering (setup) cost** $S$ per order, falling as order size $Q$ rises; **holding cost** $H$ per unit per year (capital, storage, insurance, obsolescence), often $H=ic$ for a fraction $i$ of the unit cost $c$, rising with $Q$; and **shortage cost**.

> [!tip] Quick fact
> - **Independent demand** (finished goods, spares) uses EOQ and reorder-point models; **dependent demand** (components) uses MRP (Section 3).
> - **Inventory turnover** $=\text{cost of goods sold}/\text{average inventory}$.

### 2.2 The economic order quantity

> [!info] Economic order quantity (EOQ)
> The order size that minimizes annual ordering plus holding cost. Assumptions: constant known demand $D$; constant lead time; the whole order arrives at once; no shortages; no quantity discounts.
>
> $Q^*=\sqrt{2DS/H}$
>
> *(Heizer & Render, inventory management)*

**Derivation.** Average stock is $Q/2$, so $TC(Q)=DS/Q+QH/2$. Setting $dTC/dQ=-DS/Q^2+H/2=0$ gives $Q^{*2}=2DS/H$. At the optimum the two cost terms are **equal** and $TC^*=\sqrt{2DSH}$. Purchase cost $Dc$ is the same for every $Q$ and drops out.

![[16.5-04-eoq-sawtooth.png|520]]
*Figure 4. Inventory saw-tooth with the numbers of Worked Example 4.*

![[16.5-05-eoq-cost-curves.png|520]]
*Figure 5. Holding, ordering and total cost against order quantity, Worked Example 4.*

> [!tip] Quick fact
> - At the EOQ, **ordering cost = holding cost**. $Q^*$ rises with demand and ordering cost and **falls with holding cost**; doubling $D$ raises $Q^*$ by $\sqrt2$.
> - An order of $kQ^*$ costs $\tfrac12(k+1/k)$ times the minimum: 8.3 % more for $k=1.5$.

> [!example] Worked Example 4. EOQ
> A firm uses 12,000 units a year of an item costing PHP 30. An order costs PHP 450; holding is 20 % of unit cost per year. Find the EOQ, orders per year, cycle length, annual costs, and the cost of ordering 2,000.
>
> $H=0.20(30)=6.00$. $Q^*=\sqrt{2(12{,}000)(450)/6}=\sqrt{1{,}800{,}000}=1{,}341.6\approx1{,}342$.
>
> $N=12{,}000/1{,}341.6=8.94$ orders; $T=1{,}341.6/12{,}000\times365=40.8$ days.
>
> Ordering $=8.944(450)=4{,}024.92$; holding $=1{,}341.6(6)/2=4{,}024.92$; $TC^*=\sqrt{2(12{,}000)(450)(6)}=8{,}049.84$.
>
> $TC(2{,}000)=12{,}000(450)/2{,}000+2{,}000(6)/2=2{,}700+6{,}000=8{,}700$ (+8.1 %).
>
> > [!success] Answer
> > $Q^*=$ **1,342 units**, **8.94 orders** a year, every **40.8 days**; ordering and holding **PHP 4,024.92** each, $TC^*=$ **PHP 8,049.84**. Adding purchase cost, the annual total is PHP 368,049.84.

### 2.3 EOQ with quantity discounts

With an all-units price break the price enters: $TC=Dc+DS/Q+Q\,ic/2$. **Procedure:** (1) compute each level's EOQ with its own $H=ic$; (2) an EOQ **inside** its range is a candidate, one **below** the range moves up to the range minimum, one **above** is dropped (cost is still falling at the top of the range and the cheaper level does better); (3) compare **total cost including $Dc$**.

> [!example] Worked Example 5. Quantity discounts
> $D=10{,}000$, $S=200$, $i=25\ \%$. Prices: PHP 20.00 for 1 to 499, PHP 19.00 for 500 to 999, PHP 18.50 for 1,000 or more.
>
> **PHP 20.00:** $H=5.00$; EOQ $=894$, outside range, use 499. $TC=200{,}000+4{,}008.02+1{,}247.50=205{,}255.52$.
>
> **PHP 19.00:** $H=4.75$; EOQ $=917.7$, in range. $TC=190{,}000+2{,}179.45+2{,}179.45=194{,}358.90$.
>
> **PHP 18.50:** $H=4.625$; EOQ $=930$, below range, use 1,000. $TC=185{,}000+2{,}000+2{,}312.50=189{,}312.50$.
>
> > [!success] Answer
> > Order **1,000 units** at PHP 18.50: **PHP 189,312.50**.

![[16.5-06-quantity-discount.png|540]]
*Figure 6. Total cost of each price level (solid where feasible), Worked Example 5.*

> [!warning] Trap
> Compare **total cost with purchase**. The lowest price does not always win when the holding fraction is large.

### 2.4 Production lot size

For an item made in-house at rate $p$ and used at rate $d=D/\text{working days}$, stock builds at $p-d$ during the run:

$Q_p^*=\sqrt{\dfrac{2DS}{H(1-d/p)}},\quad I_{\max}=Q_p(1-d/p),\quad TC=\sqrt{2DSH(1-d/p)}$

with $S$ the **setup cost** per run. $Q_p^*$ exceeds the EOQ and reduces to it when $p\to\infty$. *(Stevenson, inventory management)*

> [!example] Worked Example 6. Production lot size
> $D=18{,}000$ per year (250 days), $p=300$ per day, $S=1{,}200$, $H=8$.
>
> $d=72$. $Q_p^*=\sqrt{2(18{,}000)(1{,}200)/[8(1-0.24)]}=\sqrt{43{,}200{,}000/6.08}=2{,}665.6$.
>
> $I_{\max}=2{,}665.6(0.76)=2{,}025.8$; run $=2{,}665.6/300=8.89$ days; cycle $=2{,}665.6/72=37.0$ days; $TC=\sqrt{2(18{,}000)(1{,}200)(8)(0.76)}=16{,}206.67$.
>
> > [!success] Answer
> > Lot **2,666 units**, maximum stock **2,026**, run **8.9 days** in a **37.0-day** cycle, cost **PHP 16,206.67**. The plain EOQ (2,324) would be too small.

![[16.5-07-epq-sawtooth.png|540]]
*Figure 7. Inventory in the production lot model, Worked Example 6.*

### 2.5 Reorder point and safety stock

$\text{ROP}=dL+SS$, $SS=z\sigma_L$, with $z$ from the **cycle service level**. $\sigma_L=\sigma_d\sqrt L$ for variable demand with constant lead time $L$; $\sigma_L=\sqrt{L\sigma_d^2+d^2\sigma_{LT}^2}$ when the lead time also varies.[^safety-forms]

> [!tip] Quick fact
> $z$: **90 % 1.28; 95 % 1.645; 97.5 % 1.96; 99 % 2.33.** Safety stock grows with $\sqrt L$ and linearly with $z$.

> [!example] Worked Example 7. Safety stock and reorder point
> Demand averages 40 per day, $\sigma_d=6$ per day, lead time 9 days. Find SS and ROP at 90, 95 and 99 %; then ROP at 95 % if the lead time has $\sigma_{LT}=2$ days.
>
> $dL=360$; $\sigma_L=6\sqrt9=18$.
>
> | Service | $z$ | $SS=z\sigma_L$ | ROP |
> |---|---|---|---|
> | 90 % | 1.2816 | 23.07 | 383.07 |
> | **95 %** | **1.6449** | **29.61** | **389.61** |
> | 99 % | 2.3263 | 41.87 | 401.87 |
>
> Variable lead time: $\sigma_L=\sqrt{9(36)+1{,}600(4)}=\sqrt{6{,}724}=82.0$; $SS=1.6449(82.0)=134.88$; ROP $=494.88$.
>
> > [!success] Answer
> > At 95 %: **SS 29.6, ROP 389.6**. With variable lead time **ROP 494.9**: lead-time variation dominates because it multiplies the daily demand.

![[16.5-08-rop-safety-stock.png|540]]
*Figure 8. Reorder point and safety stock, Worked Example 7 at 95 %.*

### 2.6 ABC classification

**ABC analysis** ranks items by annual usage value ($D\times c$) and cumulates: class **A** (about 10 to 20 % of items, 65 to 80 % of value) gets tight control; **B** moderate; **C** (half the items or more, 5 to 10 % of value) simple control. The cut-offs are conventions. **VED** (vital, essential, desirable) classifies spares by criticality.

> [!example] Worked Example 8. ABC classification
> Ten items have annual values (PHP) I2 60,000; I1 36,000; I4 30,000; I6 18,000; I5 10,000; I3 9,000; I9 9,000; I7 8,000; I8 2,500; I10 1,000 (from demand times cost, for example I2: $300\times200$). Classify 3-3-4.
>
> Total $=183{,}500$. Cumulative shares: I2 32.70 %, I1 52.32 %, I4 68.66 %, I6 78.47 %, I5 83.92 %, I3 88.83 %.
>
> > [!success] Answer
> > **A:** I2, I1, I4: 30 % of items, **68.7 %** of value. **B:** I6, I5, I3: **20.2 %**. **C:** I9, I7, I8, I10: 40 % of items, **11.2 %**. I3 has the largest volume (18,000 units) but ranks sixth: value ranks, not volume.

![[16.5-09-abc-pareto.png|540]]
*Figure 9. ABC analysis of Worked Example 8: bars are shares of annual value, the line is cumulative.*

---
## 3. Material requirements planning

> [!info] Material requirements planning (MRP)
> **MRP** plans **dependent-demand** items (components, subassemblies, materials) from the schedule of the end product: what is needed, how many, and when. Inputs: the **master production schedule (MPS)**, the **bill of materials (BOM)** and **inventory records** (on hand, scheduled receipts, lead time). Output: **planned order releases**.
>
> *(Heizer & Render, MRP; Stevenson, MRP and ERP)*

The BOM is a tree: the end item is **level 0**, its components level 1, and so on, with the **quantity per parent** on each branch. An item used at several levels takes its **lowest** level (low-level code) so its demands are totalled before netting. **Lot-for-lot** orders exactly the net requirement. **MRP II** adds capacity and money; **ERP** integrates MRP with finance, purchasing and sales.

> [!tip] Quick fact
> - **Net** $=\text{gross}-(\text{on hand}+\text{scheduled receipts})$, floored at zero. The **planned release** is the net requirement moved **one lead time earlier**; a parent's release times the quantity per parent is the child's gross requirement.
> - MRP is a **push** system. Its weak points are fixed lead times, infinite capacity and dependence on accurate records.

![[16.5-10-bom-tree.png|520]]
*Figure 10. Product structure of end item P (quantity per parent on the branches, lead time in the boxes). Worked Examples 9 and 10.*

> [!example] Worked Example 9. BOM explosion
> P needs 1 A and 2 B; each A needs 2 C and 1 D; each B needs 3 C. How many of each are needed for 50 P?
>
> $A=50$; $B=2(50)=100$; $C=2(50)+3(100)=100+300=400$; $D=50$.
>
> > [!success] Answer
> > 50 A, 100 B, **400 C**, 50 D. Per P: 1 A, 2 B, **8 C**, 1 D.

> [!example] Worked Example 10. Netting and lead-time offset
> The MPS is **60 P in week 6** and **40 P in week 8**. Lead times (weeks): P 1, A 2, B 1, C 1, D 2. On hand: P 10, A 20, B 30, C 60, D 0. Scheduled receipts: B 40 in week 4, C 100 in week 3. Lot-for-lot. Plan weeks 1 to 8.
>
> **P:** week 6 net $60-10=50$; week 8 net 40. **A:** gross from P releases; week 5 net $50-20=30$; week 7 net 40. **B:** gross $2\times$ P releases (100, 80); stock $30+40=70$ by week 4, so week 5 net 30; week 7 net 80. **C:** gross $2\times$A releases plus $3\times$B releases; stock $60+100-60=100$ after week 3, $100-90=10$ after week 4. **D:** gross equals A releases.
>
> | Item | Row | Wk 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 |
> |---|---|---|---|---|---|---|---|---|---|
> | P | Net | | | | | | 50 | | 40 |
> | P | **Release** | | | | | **50** | | **40** | |
> | A | Gross | | | | | 50 | | 40 | |
> | A | **Release** | | | **30** | | **40** | | | |
> | B | Gross | | | | | 100 | | 80 | |
> | B | **Release** | | | | **30** | | **80** | | |
> | C | Gross | | | 60 | 90 | 80 | 240 | | |
> | C | **Release** | | | | **70** | **240** | | | |
> | D | Gross | | | 30 | | 40 | | | |
> | D | **Release** | **30** | | **40** | | | | | |
>
> > [!success] Answer
> > Releases: **P** 50 (wk 5), 40 (wk 7); **A** 30 (wk 3), 40 (wk 5); **B** 30 (wk 4), 80 (wk 6); **C** 70 (wk 4), 240 (wk 5); **D** 30 (wk 1), 40 (wk 3). The earliest release is week 1, so the plan is feasible.

---

## 4. Just-in-time and lean

> [!info] Just-in-time (JIT) and lean production
> **JIT** makes and moves only what is needed, when it is needed, in the quantity needed. **Lean production**, the Toyota Production System of Taiichi Ohno and Shigeo Shingo, removes **waste (muda)**, creates flow and **pulls** work by demand instead of pushing it by schedule.
>
> *(Heizer & Render, JIT and lean; Stevenson, lean operations)*

> [!tip] Quick fact
> - **Seven wastes:** overproduction, waiting, transportation, over-processing, inventory, motion, defects.
> - **Kanban** card signals production or movement; **heijunka** level scheduling; **jidoka** stop on a defect; **poka-yoke** mistake-proofing; **kaizen** continuous improvement; **SMED** fast changeover; **andon** stop signal.
> - **5S:** sort, set in order, shine, standardize, sustain.
> - **Takt time** $=\text{available time}/\text{demand}$ (customer pace); **cycle time** is the process pace.

![[16.5-11-kanban-loop.png|520]]
*Figure 11. A two-card kanban loop. The empty container with its card is the signal to produce.*

Containers in a loop must cover demand during replenishment: $k=DL(1+\alpha)/C$, rounded **up**.

> [!example] Worked Example 11. Kanban count and takt time
> A cell uses 120 units per hour; replenishment takes 0.5 h; safety factor 10 %; a container holds 20. A line has 7.5 h available and demand of 450 units per day.
>
> $k=120(0.5)(1.10)/20=3.3\to4$. Takt $=7.5(3600)/450=27{,}000/450=60$ s.
>
> > [!success] Answer
> > **4 kanbans**; takt time **60 s**.

---
## 5. Quality management

### 5.1 Quality and its gurus

> [!info] Quality
> Accepted definitions: **fitness for use** (Juran); **conformance to requirements** (Crosby); the totality of features that bear on the ability to satisfy stated or implied needs (ISO, ASQ); **loss imparted to society** (Taguchi). **Common-cause** variation belongs to the system; **special-cause** (assignable) variation comes from a specific event and shows on a control chart.
>
> *(Heizer & Render, managing quality; Robbins & Coulter, quality)*

![[16.5-27-pdca-cycle.png|380]]
*Figure 12. The plan-do-check-act cycle (Shewhart, popularized by Deming). Drawn for this pack.*

- **Shewhart:** control charts (1924, Bell Laboratories). **Deming:** quality in postwar Japan, the 14 points, PDCA, variation; the **Deming Prize** (1951, JUSE).
- **Juran:** fitness for use; the **quality trilogy** (planning, control, improvement); the **Pareto principle** of the vital few and trivial many.
- **Crosby:** **zero defects**, *Quality Is Free* (1979). Four absolutes: quality is **conformance to requirements**; the system is **prevention**; the standard is **zero defects**; the measure is the **price of nonconformance**.
- **Feigenbaum:** total quality control (1951). **Ishikawa:** quality circles and the **fishbone diagram**. **Taguchi:** loss function $L=k(y-m)^2$ and robust design. **Shingo:** poka-yoke and SMED.

**Deming's 14 points** (*Out of the Crisis*, 1986):[^deming-wording]

1. Create **constancy of purpose** toward improvement.
2. Adopt the **new philosophy**.
3. **Cease dependence on mass inspection.**
4. End awarding business on **price tag alone**; minimize total cost.
5. **Improve constantly and forever** the system.
6. Institute **training on the job**.
7. Institute **leadership**.
8. **Drive out fear.**
9. **Break down barriers** between departments.
10. Eliminate **slogans, exhortations and targets**.
11. Eliminate **numerical quotas** and management by objectives.
12. Remove barriers to **pride of workmanship**.
13. Institute **education and self-improvement**.
14. Put **everybody to work** on the transformation.

Deming's **seven deadly diseases** include lack of constancy of purpose, emphasis on short-term profit, performance appraisal, mobility of management, running on visible figures alone, excessive medical costs and excessive warranty costs.

> [!tip] Quick fact
> **Deming:** 14 points, PDCA, variation. **Juran:** fitness for use, trilogy, vital few. **Crosby:** zero defects, quality is free. **Shewhart:** control chart. **Ishikawa:** fishbone. **Garvin's eight dimensions:** performance, features, reliability, conformance, durability, serviceability, aesthetics, perceived quality.

### 5.2 TQM, ISO 9001, QFD and FMEA

> [!info] Total quality management (TQM)
> **TQM** makes quality the responsibility of everyone, with **customer focus, continuous improvement (kaizen), employee involvement, process orientation, supplier partnership and decisions based on data**.
>
> *(Heizer & Render, managing quality; Robbins & Coulter, quality)*

- **ISO 9001** sets requirements for a **quality management system**, not for products. Its seven principles: customer focus, leadership, engagement of people, process approach, improvement, evidence-based decision making, relationship management. Certification is by an accredited body.[^iso-edition]
- **QFD** relates customer requirements ("whats") to engineering characteristics ("hows") in the **house of quality**.
- **FMEA** scores each failure mode for **severity, occurrence and detection** (1 to 10) and ranks by $RPN=S\times O\times D$ (Worked Example 16). **Root cause** tools: the **5 whys** and the fishbone diagram.
- **Benchmarking** compares a process with the best performers.

### 5.3 Cost of quality

> [!info] Cost of quality (COQ)
> Four categories: **prevention** (training, planning), **appraisal** (inspection, testing), **internal failure** (scrap, rework found before shipment) and **external failure** (warranty, returns, recalls). Prevention plus appraisal are **costs of conformance**; the two failures are **costs of nonconformance**.
>
> *(Juran; Heizer & Render, managing quality)*

The **1-10-100 rule** (a defect costs 1 to prevent, 10 to find at inspection, 100 after delivery) is a teaching heuristic, not a measured law.[^qoc-rule]

> [!example] Worked Example 12. Cost of quality
> Sales are PHP 8,000,000. Annual costs: prevention 120,000; appraisal 180,000; internal failure 260,000; external failure 340,000. A program adds 100,000 to prevention and cuts internal failure by 130,000 and external failure by 150,000.
>
> Before: $120+180+260+340=900$ thousand, $900/8{,}000=11.25\ \%$ of sales; nonconformance $600$ thousand.
>
> After: $220+180+130+190=720$ thousand, $9.0\ \%$ of sales.
>
> > [!success] Answer
> > COQ falls from **PHP 900,000 (11.25 %)** to **PHP 720,000 (9.0 %)**: a saving of **PHP 180,000**.

![[16.5-12-cost-of-quality.png|500]]
*Figure 13. Cost of quality by category before and after, Worked Example 12.*

### 5.4 The basic quality tools

The **seven basic tools:** check sheet, histogram, **Pareto chart**, **cause-and-effect (fishbone) diagram**, scatter diagram, **control chart**, and flow chart or stratification.[^qc-tools] The fishbone groups causes under the **6 M's**: machine, method, material, man, measurement, mother nature (environment).

![[16.5-13-fishbone.png|580]]
*Figure 14. A fishbone diagram for a surface-finish defect. Causes are illustrative.*

![[16.5-14-defect-pareto.png|500]]
*Figure 15. A Pareto chart of 240 defects: the first two categories are 67 % of the total. Illustrative counts.*

### 5.5 Control charts

A **control chart** plots a sample statistic against time with a center line and control limits at **three standard deviations**. A point outside the limits signals a **special cause**. Control limits come from the data; **specification limits** come from the customer. For $k$ subgroups of size $n$, with $\bar{\bar x}$ the grand mean and $\bar R$ the mean range:

$\text{x-bar: }\bar{\bar x}\pm A_2\bar R;\quad\text{R: }UCL=D_4\bar R,\ LCL=D_3\bar R;\quad\hat\sigma=\bar R/d_2$

| $n$ | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 10 |
|---|---|---|---|---|---|---|---|---|
| $A_2$ | 1.880 | 1.023 | 0.729 | 0.577 | 0.483 | 0.419 | 0.373 | 0.308 |
| $D_3$ | 0 | 0 | 0 | 0 | 0 | 0.076 | 0.136 | 0.223 |
| $D_4$ | 3.267 | 2.574 | 2.282 | 2.114 | 2.004 | 1.924 | 1.864 | 1.777 |
| $d_2$ | 1.128 | 1.693 | 2.059 | 2.326 | 2.534 | 2.704 | 2.847 | 3.078 |

*(Montgomery, control charts for variables; Heizer & Render, statistical process control)*

**Attribute charts:** **p chart** (fraction defective) $\bar p\pm3\sqrt{\bar p(1-\bar p)/n}$; **np** (number defective); **c chart** (defects per unit) $\bar c\pm3\sqrt{\bar c}$; **u chart** (defects per unit, varying size). A negative LCL is set to zero.

> [!tip] Quick fact
> - **Out-of-control signals:** a point beyond a limit; eight points in a row on one side of the center line; a trend of six points; two of three beyond 2 sigma. Rule sets vary; the first is universal.
> - **Read the R chart first**: if the spread is out of control, the mean chart cannot be read.

> [!example] Worked Example 13. x-bar and R chart
> A shaft journal is sampled in 12 subgroups of $n=5$. Subgroup means (mm): 25.012, 25.018, 25.009, 25.021, 25.015, 25.006, 25.024, 25.017, 25.011, 25.019, 25.052, 25.013. Ranges (mm): 0.041, 0.052, 0.038, 0.060, 0.047, 0.044, 0.055, 0.049, 0.036, 0.058, 0.050, 0.045. Find the trial limits and judge the process.
>
> **Basis.** $n=5$: $A_2=0.577$, $D_4=2.114$, $d_2=2.326$. *(Heizer & Render, statistical process control)*
>
> $\bar{\bar x}=300.217/12=25.0181$; $\bar R=0.575/12=0.04792$.
>
> $UCL_{\bar x}=25.0181+0.577(0.04792)=25.0457$; $LCL_{\bar x}=24.9904$; $UCL_R=2.114(0.04792)=0.1013$; $LCL_R=0$.
>
> Subgroup 11 (25.052) is above 25.0457. Removing it: $\bar{\bar x}=25.0150$, $\bar R=0.04773$; limits $24.9875$ to $25.0425$; $UCL_R=0.1009$; $\hat\sigma=0.04773/2.326=0.02052$.
>
> > [!success] Answer
> > Trial limits **24.9904 to 25.0457 mm** (R: 0 to 0.1013). Subgroup 11 is **out of control**. Revised limits **24.9875 to 25.0425 mm**, $\hat\sigma=$ **0.0205 mm**.

![[16.5-15-xbar-r-chart.png|560]]
*Figure 16. The x-bar and R charts of Worked Example 13, trial limits.*

> [!example] Worked Example 14. p chart
> A line inspects 200 brackets a day for 15 days. Defectives: 9, 12, 8, 14, 10, 7, 11, 13, 9, 26, 10, 8, 12, 11, 9. Set up the p chart.
>
> $\bar p=169/3{,}000=0.05633$; $\sigma_p=\sqrt{0.05633(0.94367)/200}=0.01630$.
>
> $UCL=0.05633+3(0.01630)=0.1052$; $LCL=0.0074$. Day 10: $26/200=0.130>UCL$. Without day 10: $\bar p=143/2{,}800=0.05107$, limits 0.0044 to 0.0978.
>
> > [!success] Answer
> > Trial limits **0.0074 to 0.1052**; day 10 is out of control. Revised limits **0.0044 to 0.0978**.

![[16.5-16-p-chart.png|520]]
*Figure 17. The p chart of Worked Example 14, trial limits.*

### 5.6 Process capability

> [!info] Process capability indices
> $C_p=\dfrac{USL-LSL}{6\sigma}$ (spread against specification). $C_{pk}=\min(C_{pu},C_{pl})$ with $C_{pu}=\dfrac{USL-\mu}{3\sigma}$, $C_{pl}=\dfrac{\mu-LSL}{3\sigma}$ (penalizes off-center). $C_{pk}\le C_p$, equal when centered. Normal distribution assumed.
>
> *(Montgomery, process capability)*

> [!tip] Quick fact
> $C_{pk}=1.00$: limit at $3\sigma$, 1,350 ppm one side. **1.33:** $4\sigma$, 32 ppm. **1.67:** $5\sigma$, 0.29 ppm. 1.33 is the usual minimum and 1.67 the critical-characteristic threshold; these are conventions.

> [!example] Worked Example 15. Cp and Cpk
> The journal of Worked Example 13 is specified $25.00\pm0.08$ mm (LSL 24.92, USL 25.08). Use mean 25.015 and $\hat\sigma=0.02052$ mm. Find $C_p$, $C_{pk}$ and the fraction nonconforming, and the effect of centering.
>
> $C_p=0.16/(6\times0.02052)=1.30$. $C_{pu}=0.065/0.06156=1.056$; $C_{pl}=0.095/0.06156=1.543$; $C_{pk}=1.056$.
>
> $z_U=0.065/0.02052=3.168$, $z_L=4.630$: $P=0.000767+0.000002=0.00077$ (770 ppm).
>
> Centered at 25.00: $C_{pk}=1.30$, $z=3.899$, $P=2[1-\Phi(3.899)]\approx97$ ppm.
>
> > [!success] Answer
> > $C_p=$ **1.30**, $C_{pk}=$ **1.06**, about **770 ppm** nonconforming, almost all above the USL. Centering lifts $C_{pk}$ to 1.30 and cuts defects to about **97 ppm**.

![[16.5-17-capability.png|600]]
*Figure 18. Capability of Worked Example 15: centered (left) and actual off-center process (right).*

### 5.7 Six sigma

> [!info] Six sigma
> A data-driven program to cut defects to no more than **3.4 defects per million opportunities (DPMO)**. Improvement method **DMAIC** (define, measure, analyze, improve, control); new-process method **DMADV**. Staff hold **belts** (green, black, master black). It began at **Motorola** in the 1980s.
>
> *(Heizer & Render, managing quality)*

The 3.4 DPMO figure is the tail beyond a limit at $6\sigma$ when the mean is allowed to drift **1.5 sigma**; with a centered process the two-tailed rate is 0.002 ppm.[^sigma-shift]

![[16.5-18-six-sigma-shift.png|520]]
*Figure 19. A six sigma process with a 1.5 sigma mean shift. Drawn for this pack.*

| Sigma level (1.5 shift) | DPMO | Yield, % |
|---|---|---|
| 3 | 66,807 | 93.32 |
| 4 | 6,210 | 99.379 |
| 5 | 233 | 99.9767 |
| 6 | 3.4 | 99.99966 |

$\text{DPMO}=\dfrac{\text{defects}}{\text{units}\times\text{opportunities}}\times10^6$; sigma level $=\Phi^{-1}(1-\text{DPMO}/10^6)+1.5$; **rolled throughput yield** $RTY=\prod y_i$. Six sigma has $C_p=2.0$ and, with the shift, $C_{pk}=1.5$.

> [!example] Worked Example 16. DPMO, yield and FMEA
> (a) 5,000 units, 8 opportunities each, 12 defects. (b) Five steps with yields 0.99, 0.97, 0.95, 0.98, 0.98. (c) FMEA scores: seal leak (S 7, O 5, D 4), bearing seizure (9, 3, 6), sensor drift (5, 6, 7).
>
> (a) $\text{DPMO}=12/(5{,}000\times8)\times10^6=300$; level $=\Phi^{-1}(0.9997)+1.5=3.432+1.5=4.93$.
>
> (b) $RTY=0.99(0.97)(0.95)(0.98)(0.98)=0.8762$.
>
> (c) $RPN=140,\ 162,\ 210$.
>
> > [!success] Answer
> > (a) DPMO **300**, about **4.93 sigma**. (b) RTY **87.6 %**. (c) Sensor drift (210), bearing seizure (162), seal leak (140). Severity 9 or 10 is addressed first whatever the RPN.

---
## 6. Reliability engineering

> [!info] Reliability
> **Reliability** $R(t)$ is the probability that an item performs its required function, under stated conditions, for a stated time; unreliability is $F=1-R$. The **failure rate** $\lambda$ is the rate of failure among survivors. **MTTF** is the mean life of a non-repairable item; **MTBF** is the mean operating time between failures of a repairable one; **MTTR** is the mean repair time. For constant $\lambda$, $\text{MTBF}=1/\lambda$.[^mtbf-mttf] **Availability** $A=\text{MTBF}/(\text{MTBF}+\text{MTTR})$.
>
> *(Ebeling, reliability engineering; Heizer & Render, maintenance and reliability)*

Estimating from a test: $\lambda=\text{failures}/\text{total unit-hours}$.

> [!tip] Quick fact
> - **Exponential model:** $R=e^{-\lambda t}$. At $t=\text{MTBF}$, $R=0.368$: **63.2 % have failed** by the mean life.
> - **Constant failure rate is memoryless**: an old unit is as good as a new one while it works.

### 6.1 The bathtub curve and the Weibull model

| Phase | Failure rate | Cause | Remedy |
|---|---|---|---|
| **Infant mortality** | decreasing | assembly and manufacturing defects | burn-in, commissioning tests |
| **Useful life** | constant | random overloads | design margin, redundancy |
| **Wear-out** | increasing | fatigue, corrosion, wear | preventive replacement |

![[16.5-19-bathtub-curve.png|540]]
*Figure 20. The bathtub curve with the Weibull shape parameter of each phase. Drawn for this pack.*

Weibull: $R=\exp[-(t/\eta)^\beta]$, $\text{MTTF}=\eta\,\Gamma(1+1/\beta)$. $\beta<1$: infant mortality; $\beta=1$: exponential; $\beta>1$: wear-out. At $t=\eta$, $R=0.368$ for every $\beta$.

### 6.2 System reliability

For independent components: **series** $R_s=\prod R_i$ (below the weakest part); **parallel** $R_p=1-\prod(1-R_i)$ (above the best); **2-out-of-3** of identical units $3R^2-2R^3$; **standby** pair with perfect switch $e^{-\lambda t}(1+\lambda t)$. For exponential series systems $\lambda_s=\sum\lambda_i$. Collapse parallel groups first, then multiply the series.

![[16.5-20-reliability-block-diagrams.png|640]]
*Figure 21. Reliability block diagrams: series, parallel, mixed (Worked Example 17) and 2-out-of-3.*

> [!example] Worked Example 17. Exponential reliability and systems
> (a) A pump has $\lambda=0.0002$ per hour: find MTBF, $R(1{,}000)$ and the time for $R=0.90$. (b) A test runs 20 units 500 h each with 8 failures. (c) Series $R=0.95,0.98,0.92$; two parallel units of 0.90; the mixed system of Figure 21 (A 0.97, B 0.90 parallel C 0.85, D 0.92); a 2-out-of-3 of 0.90 units. (d) Two identical units, $\lambda=0.001$ per hour, run 500 h: single, active parallel, standby.
>
> (a) $\text{MTBF}=5{,}000$ h; $R=e^{-0.2}=0.8187$; $t_{90}=-\ln0.90/0.0002=526.8$ h.
>
> (b) $\lambda=8/10{,}000=0.0008$; $\text{MTBF}=1{,}250$ h.
>
> (c) Series $0.95(0.98)(0.92)=0.8565$; parallel $1-0.10^2=0.9900$; mixed $R_{BC}=1-(0.10)(0.15)=0.985$, $R=0.97(0.985)(0.92)=0.8790$; 2-out-of-3 $3(0.81)-2(0.729)=0.9720$.
>
> (d) Single $e^{-0.5}=0.6065$; active parallel $1-(1-0.6065)^2=0.8452$; standby $e^{-0.5}(1.5)=0.9098$.
>
> > [!success] Answer
> > (a) **5,000 h**, **0.819**, **526.8 h**. (b) **0.0008 per hour**, **1,250 h**. (c) **0.857**, **0.990**, **0.879**, **0.972**. (d) **0.607**, **0.845**, **0.910**. Series (0.857) is below its weakest member (0.92).

![[16.5-21-reliability-curves.png|540]]
*Figure 22. Reliability against time for one unit, two in series, active parallel and standby, $\lambda=0.001$ per hour.*

> [!example] Worked Example 18. Availability and Weibull life
> (a) MTBF 400 h and MTTR 8 h: availability and yearly downtime (8,760 h). (b) That machine in series with two others of availability 0.97 and 0.95. (c) The MTTR for $A=0.99$ at MTBF 500 h. (d) A Weibull bearing with $\beta=2$, $\eta=1{,}000$ h: $R(500)$ and mean life.
>
> (a) $A=400/408=0.9804$; downtime $8{,}760(0.0196)=171.8$ h. (b) $0.9804(0.97)(0.95)=0.9034$.
>
> (c) $500/(500+\text{MTTR})=0.99$, $\text{MTTR}=500(0.01)/0.99=5.05$ h.
>
> (d) $R(500)=e^{-0.25}=0.7788$; $\text{MTTF}=1000\,\Gamma(1.5)=886.2$ h.
>
> > [!success] Answer
> > (a) **0.980**, **171.8 h per year**. (b) **0.903**. (c) **5.05 h**. (d) **0.779**, **886 h**.

![[16.5-22-availability-cycle.png|580]]
*Figure 23. The uptime and repair cycle behind MTBF, MTTR and availability. Drawn for this pack.*

---

## 7. Maintenance management

> [!info] Maintenance
> **Maintenance** keeps equipment in, or restores it to, a condition in which it can perform its function, to maximize availability and life-cycle value at acceptable cost and safety.
>
> *(Heizer & Render, maintenance and reliability; Stevenson, maintenance)*

| Strategy | Trigger | Suits |
|---|---|---|
| **Breakdown** (run to failure) | the failure | cheap, non-critical, redundant items |
| **Preventive** | calendar, hours or cycles | wear-out modes, safety items |
| **Predictive** (condition-based) | monitored condition: vibration, oil analysis, thermography | costly failures with a measurable warning |
| **Reliability-centered (RCM)** | analysis of function and failure consequence | critical systems |
| **Total productive maintenance (TPM)** | operators share routine care | lean plants |

> [!tip] Quick fact
> - The **first step in planning a preventive maintenance program** is an **inventory of the equipment** (list, identify and rank criticality); schedules, procedures and spares follow.
> - Preventive replacement helps only when failure is **wear-out** ($\beta>1$).
> - Spares are classified by **ABC** (value), **VED** (criticality) and **FSN** (usage). TPM targets zero breakdowns, defects and accidents.
> - Plant indicators: availability, MTBF, MTTR, planned-work percentage, backlog, cost per unit of output.

> [!info] Overall equipment effectiveness (OEE)
> $\text{OEE}=A\times P\times Q$: $A=\text{operating}/\text{planned time}$; $P=\text{ideal cycle}\times\text{units}/\text{operating time}$; $Q=\text{good}/\text{total units}$. A well-run plant is often quoted at about 85 %.
>
> *(Heizer & Render, maintenance and reliability)*

> [!example] Worked Example 19. OEE
> Planned time 480 min, downtime 60 min, ideal cycle 0.5 min per unit, 700 units made, 665 good.
>
> $A=420/480=0.875$; $P=0.5(700)/420=0.8333$; $Q=665/700=0.950$; $\text{OEE}=0.875(0.8333)(0.950)=0.6927$.
>
> > [!success] Answer
> > A 87.5 %, P 83.3 %, Q 95.0 %, OEE **69.3 %**.

**Age replacement.** For a wear-out item, replacement at age $T$ costs $C_p$ and a failure in service costs $C_f>C_p$. The long-run cost per unit time is

$C(T)=\dfrac{C_pR(T)+C_f[1-R(T)]}{\int_0^TR(t)\,dt}$

Run to failure costs $C_f/\text{MTTF}$. An interior minimum exists only for an increasing failure rate; for constant $\lambda$ the cost is $C_f\lambda$ for every $T$, so age replacement changes nothing.

> [!example] Worked Example 20. Optimum replacement age
> A Weibull component ($\beta=3$, $\eta=1{,}000$ h) costs PHP 6,000 to replace on schedule and PHP 40,000 to fail in service. Compare run to failure, replacement at 600 h and the optimum.
>
> Run to failure: $\text{MTTF}=1000\,\Gamma(4/3)=892.98$ h; $40{,}000/892.98=44.79$ per h.
>
> At 600 h: $R=e^{-0.216}=0.8057$, $C=22.13$ per h. Numerical minimization of $C(T)$ gives $T\approx447$ h, $C=20.37$ per h.
>
> | $T$, h | 400 | 447 | 600 | 800 | 1,000 |
> |---|---|---|---|---|---|
> | $C(T)$, PHP/h | 20.59 | 20.37 | 22.13 | 27.60 | 34.05 |
>
> > [!success] Answer
> > Run to failure **PHP 44.79/h**; at 600 h **22.13**; optimum about **450 h** at **PHP 20.4/h**. The minimum is flat, so the exact age matters little.

![[16.5-23-age-replacement.png|520]]
*Figure 24. Cost per hour of age replacement against replacement age, Worked Example 20.*

---
## 8. Technology and innovation management

> [!info] Technology, invention, innovation
> **Technology** is the knowledge, tools and methods used to make goods or deliver services. An **invention** is a new idea or device; an **innovation** is its **first commercial use**, and an invention that never reaches the market remains only an invention.
>
> *(Morse & Babcock, technology and innovation; Robbins & Coulter, innovation)*

- **Product** innovation (new or improved product), **process** innovation (new way of making), **business-model** innovation.
- **Incremental** (small improvements), **radical** (a new technology replacing an old one), **architectural** (new arrangement of existing parts).
- **Sustaining** (better performance for existing customers) against **disruptive** (simpler or cheaper, enters a low-end or new market and then rises: Christensen, *The Innovator's Dilemma*, 1997).
- **Closed** (internal R&D only) against **open** innovation (Chesbrough).

> [!tip] Quick fact
> - **Technology push** (a capability seeks a market) against **market pull** (a need drives development).
> - **Technology readiness levels:** TRL 1 basic principles observed; 6 prototype demonstrated in a relevant environment; 9 actual system proven in operation.

### 8.1 S-curves, life cycles and adoption

Technology performance against cumulative R&D effort follows an **S-curve** (Foster): slow, rapid, then flattening near physical limits. A successor technology starts a new curve that begins below the mature one and overtakes it. Stages of the **technology life cycle**: emerging, growth, maturity (a **dominant design** emerges; competition shifts to process and cost), decline. The **product life cycle** has **introduction** (low sales, negative profit), **growth**, **maturity** (peak sales, cost pressure) and **decline**.

![[16.5-24-s-curve-adopters.png|680]]
*Figure 25. Left: a successor technology overtakes the mature one. Right: Rogers' adopter categories. Drawn for this pack.*

**Diffusion of innovation** (Rogers, 1962): **innovators 2.5 %, early adopters 13.5 %, early majority 34 %, late majority 34 %, laggards 16 %**, which add to 100 % because they cut a normal curve at one and two standard deviations.

### 8.2 R&D management

> [!info] R&D
> Three kinds (OECD Frascati): **basic research** (new knowledge, no specific application), **applied research** (knowledge directed at a practical aim) and **experimental development** (producing new or improved products and processes, including prototypes). **R&D intensity** is R&D spending over sales.
>
> *(Morse & Babcock, R&D management)*

- **Budgeting:** percent of sales, competitive parity, affordability, or objective-and-task.
- **Project selection:** scoring models, NPV (see [[Evaluating Engineering Alternatives]]) and **expected commercial value**.
- **Stage-gate (Cooper):** stages of work (discovery, scoping, business case, development, testing, launch) separated by **gates** that decide go, kill, hold or recycle. Early gates are cheap; later stages cost much more.
- **Technology transfer:** licensing, joint venture, subcontracting, turnkey projects, spin-offs.
- **Product lifecycle management (PLM)** manages product data from concept through design, manufacture and service to disposal.

![[16.5-25-stage-gate.png|620]]
*Figure 26. The stage-gate process. Stage names follow the usual textbook list. Drawn for this pack.*

> [!example] Worked Example 21. Expected commercial value
> A development project costs PHP 1.0 million. If it succeeds technically ($P_t=0.70$), launch costs PHP 3.0 million, and if it then succeeds commercially ($P_c=0.50$) the present value of earnings is PHP 12.0 million. Find the ECV and test the probabilities. Also find the R&D intensity of a firm spending PHP 96 million on sales of PHP 3,000 million.
>
> **Basis.** $\text{ECV}=[(PV\,P_c-C)P_t]-D$. *(Morse & Babcock, R&D evaluation)*
>
> $\text{ECV}=[(12.0(0.50)-3.0)(0.70)]-1.0=2.10-1.0=1.10$ million.
>
> $P_t=0.50$: $[(6.0-3.0)(0.50)]-1.0=0.50$. $P_c=0.30$: $[(3.6-3.0)(0.70)]-1.0=-0.58$.
>
> $96/3{,}000=3.2\ \%$.
>
> > [!success] Answer
> > ECV **PHP +1.10 million**: fund it. The result is more sensitive to $P_c$ than to $P_t$: at $P_c=0.30$ the ECV is **-0.58 million**. R&D intensity **3.2 %**.

---

## 9. Intellectual property in the Philippines (RA 8293)

**Republic Act No. 8293**, the **Intellectual Property Code of the Philippines** (1997), created the **Intellectual Property Office of the Philippines (IPOPHL)**, which registers patents, utility models, industrial designs and trademarks. RA 10372 (2013) later amended parts of it, notably on copyright. Section 4 lists the rights: copyright and related rights, trademarks and service marks, geographic indications, industrial designs, patents, layout-designs of integrated circuits, and protection of undisclosed information (trade secrets).

> [!info] The five main rights
> A **patent** protects a technical solution to a problem; a **utility model** a new technical device; an **industrial design** the ornamental look of an article; a **trademark** a sign that distinguishes goods or services; **copyright** the expression of a literary or artistic work.
>
> *(RA 8293, Sec. 4 and the Parts on patents, trademarks and copyright)*

![[16.5-26-ip-terms.png|600]]
*Figure 27. Term of protection of each right under RA 8293.*

| Right | Requirements | Term | Renewal |
|---|---|---|---|
| **Patent** (Sec. 21 to 24, 54) | **novelty, inventive step, industrial applicability** | **20 years from filing** | **none** |
| **Utility model** (Sec. 109) | **novelty, industrial applicability** (no inventive step) | **7 years from filing** | **none** |
| **Industrial design** (Sec. 112 to 118) | new or original ornamental design | **5 years from filing** | **two renewals of 5 years: 15 in all** |
| **Trademark** (Sec. 121, 145, 146) | distinctive sign | **10 years from registration** | **renewable by 10 years, no limit** |
| **Copyright** (Part IV) | originality; arises on creation | **life of the author plus 50 years** | none |

**Special copyright terms:** anonymous or pseudonymous works, 50 years from first publication; photographic and audiovisual works, 50 years from publication; **applied art, 25 years from making**.[^ip-terms]

- **Trademark use:** a **declaration of actual use** is due **within 3 years from filing** (Sec. 124.2) and again **within one year from the fifth anniversary of registration** (Sec. 145), or the mark is removed.
- **Patents:** **first to file** decides between inventors. **Not patentable** (Sec. 22): discoveries, scientific theories, mathematical methods, business and mental-act schemes, computer programs as such, methods of treatment, plant varieties and animal breeds, aesthetic creations. **Prior art** (Sec. 24) is everything public anywhere before the filing date, so publishing first destroys novelty.
- **Employee inventions** (Sec. 30): an invention made in the performance of regularly assigned duties belongs to the employer unless the contract says otherwise.
- **Trade secrets** have no fixed term; protection lasts while the information stays secret.

> [!tip] Quick fact
> **20 / 7 / 5+5+5 / 10 / life+50:** patent, utility model, industrial design, trademark (renewable), copyright. A utility model needs no inventive step but lasts only 7 years. Only the **trademark** can last indefinitely. Copyright needs no registration. Patents are **intangible assets** on a company's books.

> [!example] Worked Example 22. Dates of expiry
> A patent, a utility model and an industrial design are filed on 15 March 2024; a trademark is registered on 1 June 2024; an author dies in 2010; an anonymous pamphlet is first published in 2020. Find the last year of protection.
>
> Patent $2024+20=2044$. Utility model $2024+7=2031$. Design $2024+5=2029$, then 2034, then **2039** at most. Trademark $2024+10=2034$, renewable. Novel $2010+50=2060$. Pamphlet $2020+50=2070$.
>
> > [!success] Answer
> > Patent **2044**; utility model **2031**; design **2029, extendable to 2039**; trademark **2034 (renewable)**; novel **2060**; pamphlet **2070**. Exact end dates, including the treatment of the final calendar year of copyright, follow the statute.[^ip-terms]

---
## 10. Self-checks

> [!question]- 1. Demand doubles and nothing else in an EOQ problem changes. By what factor do the EOQ, the orders per year and the total variable cost change?
> > [!success]- Answer
> > $Q^*=\sqrt{2DS/H}$ rises by $\sqrt2$; orders per year $D/Q^*$ rise by $2/\sqrt2=\sqrt2$; $TC^*=\sqrt{2DSH}$ rises by $\sqrt2$. Nothing doubles.

> [!question]- 2. At the current order size annual holding cost is PHP 6,000 and ordering cost PHP 3,000. Is the order above or below the EOQ?
> > [!success]- Answer
> > At the EOQ the two are **equal**. Holding is larger, so the order is **too large**: reduce $Q$.

> [!question]- 3. Why is safety stock for a 16-day lead time four times, not sixteen times, that for one day?
> > [!success]- Answer
> > Independent daily variations add as variances: $\sigma_L=\sigma_d\sqrt L$, and $\sqrt{16}=4$.

> [!question]- 4. An x-bar chart shows every point inside the limits, yet 12 % of the parts fail the specification. Explain, and say what to compute.
> > [!success]- Answer
> > **Control limits are not specification limits.** The process is stable but not capable. Compute $C_p$ and $C_{pk}$: low $C_{pk}$ with acceptable $C_p$ means off-center; low $C_p$ means too much spread.

> [!question]- 5. Three machines in series have reliability 0.95, 0.90 and 0.92. A duplicate of the 0.90 machine is added in parallel. New line reliability, and the limit of the improvement?
> > [!success]- Answer
> > Before $0.7866$; after $0.95(0.99)(0.92)=0.8653$. No matter how many duplicates are added the line cannot exceed $0.95(0.92)=0.874$: the other series stages cap it.

> [!question]- 6. A pump with a constant failure rate is replaced every 500 h to prevent failure. Does it help?
> > [!success]- Answer
> > **No.** A constant failure rate is memoryless; replacement only adds cost. Preventive replacement pays for wear-out ($\beta>1$).

> [!question]- 7. A machine is patented on 1 March 2024 and its brand registered as a trademark in 2024. Which protection can still exist in 2050?
> > [!success]- Answer
> > The patent expired in **2044** (20 years from filing, no renewal). The **trademark** can still exist because 10-year registrations are renewable without limit while the mark is in use.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Numeric items repeat a few types: EOQ and its relatives, reorder point, ABC and BOM arithmetic, control-chart limits, $C_p$ and $C_{pk}$, and simple-system reliability. The rest are recognition items.

> [!note] What the question bank holds for this lesson
> The question bank filed under this course has few cards here: **EOQ computations** (a batch size from monthly demand, setup and yearly carrying cost; a unit count with setup cost plus insurance and storage), **EOQ concept items** (assumptions, what raises the lot size, the stock that guards against demand and lead-time surprises), a **series-reliability** item (product of two stage reliabilities), a **patent-as-intangible-asset** item and one **preventive-maintenance** item. No filed card names Deming, Juran, Crosby, TQM, control charts, six sigma, JIT or the terms of RA 8293, so those patterns rest on the standard board treatment.

### Pattern 1. Productivity, capacity, line balance

**Spot it.** Output and input in two periods; design, effective and actual capacity; task times with a required output.

**3-Minute Steps.** (1) Output and input in one common unit. (2) $P=\text{output}/\text{input}$; growth $=(P_2-P_1)/P_1$; multifactor divides by **total** input. (3) Utilization $=\text{actual}/\text{design}$; efficiency $=\text{actual}/\text{effective}$. (4) $CT=\text{time}/\text{demand}$; $N=\lceil\sum t/CT\rceil$; efficiency $=\sum t/(N\,CT)$.

**Traps and conventions.** Constant prices in both periods; read which capacity base is asked.

**Sanity check.** Efficiency $\ge$ utilization when effective capacity $\le$ design capacity.

### Pattern 2. EOQ, discounts and production lot size

**Spot it.** Annual demand, cost per order or setup, holding cost per unit-year or percent; price breaks; a production rate per day.

**3-Minute Steps.** (1) $D$ per year, $S$, $H=ic$ if a percent. (2) $Q^*=\sqrt{2DS/H}$, $N=D/Q^*$, $TC=\sqrt{2DSH}$. (3) Discounts: EOQ at each price, push up an EOQ below its range, drop one above, compare **total cost with $Dc$**. (4) Production lot: $d=D/\text{days}$, $Q_p=\sqrt{2DS/[H(1-d/p)]}$.

**Traps and conventions.** Convert monthly demand to yearly (200 a month is 2,400). Insurance and taxes quoted as a percent of **average inventory value** add $0.12c$ to $H$.

**Sanity check.** At the EOQ ordering cost equals holding cost; $Q_p>Q^*$; total cost is flat near the optimum.

### Pattern 3. Reorder point and safety stock

**Spot it.** Lead time, service level, standard deviation of demand.

**3-Minute Steps.** (1) $dL$. (2) $\sigma_L=\sigma_d\sqrt L$ (or $\sqrt{L\sigma_d^2+d^2\sigma_{LT}^2}$). (3) $z$: 1.28, 1.645, 1.96, 2.33; $SS=z\sigma_L$; $\text{ROP}=dL+SS$.

**Traps and conventions.** $\sqrt L$, not $L$; do not scale again if the stem gives the deviation over the whole lead time.[^safety-forms]

**Sanity check.** ROP exceeds mean lead-time demand; a higher service level means a larger $z$.

### Pattern 4. ABC, BOM and MRP

**Spot it.** Items with demand and cost; a tree with quantities per parent; weeks and lead times.

**3-Minute Steps.** (1) ABC: rank $D\times c$, cumulate, class A holds 65 to 80 % of value. (2) Explosion: multiply down each branch and **add** an item on two branches. (3) MRP: gross $-$ (on hand + receipts) = net; release one lead time earlier; parent releases times quantity per parent give the child's gross.

**Traps and conventions.** Rank by **value**, not volume. Use on-hand stock once.

**Sanity check.** Component total $=$ quantity per parent $\times$ number of end items.

### Pattern 5. JIT and lean

**Spot it.** Waste, cards, pull, changeover, 5S, takt.

**3-Minute Steps.** (1) Match the term: kanban card, jidoka stop on defect, poka-yoke mistake-proofing, SMED changeover, heijunka level schedule, kaizen improvement. (2) $k=DL(1+\alpha)/C$, **round up**. (3) Takt $=\text{time}/\text{demand}$.

**Traps and conventions.** Takt is customer-paced, cycle time is process-paced. Seven wastes: overproduction, waiting, transportation, over-processing, inventory, motion, defects.

**Sanity check.** Kanbans are whole numbers.

### Pattern 6. Quality gurus, tools and cost of quality

**Spot it.** A name with a contribution, or a number (14 points, zero defects, trilogy).

**3-Minute Steps.** (1) Deming: 14 points, PDCA, variation. Juran: fitness for use, trilogy, vital few. Crosby: zero defects, conformance, quality is free. Shewhart: control chart. Ishikawa: fishbone. Taguchi: loss function. (2) COQ: prevention + appraisal (conformance); internal + external failure (nonconformance). (3) Ranked bars with a cumulative line: Pareto. Branches by machine, method, material, man, measurement, environment: fishbone.

**Traps and conventions.** Wording of Deming's points and the seven-tool list varies by book; match the name to the idea.

**Sanity check.** The four COQ categories add to the total.

### Pattern 7. Control charts, capability and six sigma

**Spot it.** Subgroup means and ranges; USL and LSL; defects per million.

**3-Minute Steps.** (1) $\bar{\bar x}$, $\bar R$. (2) $\bar{\bar x}\pm A_2\bar R$; $D_3\bar R$, $D_4\bar R$ ($n=5$: 0.577, 2.114); p chart $\bar p\pm3\sqrt{\bar p(1-\bar p)/n}$. (3) $\hat\sigma=\bar R/d_2$; $C_p=(USL-LSL)/6\sigma$; $C_{pk}=\min$ of the one-sided indices; $z=3C_{pk}$. (4) $\text{DPMO}=\text{defects}/(\text{units}\times\text{opportunities})\times10^6$; six sigma is **3.4 DPMO**.

**Traps and conventions.** $n$ selects the constants; negative LCL becomes zero; $C_{pk}\le C_p$. The 3.4 figure includes the 1.5 sigma shift.[^sigma-shift]

**Sanity check.** $C_p=1.00$ gives 2,700 ppm two-sided; 1.33 about 63 ppm.

### Pattern 8. Reliability, availability, maintenance

**Spot it.** Failure rate per hour, MTBF, blocks in series and parallel, planned time and good units.

**3-Minute Steps.** (1) $R=e^{-\lambda t}$, $\text{MTBF}=1/\lambda=\text{unit-hours}/\text{failures}$. (2) Series: **multiply** $R$ (or add $\lambda$); parallel: $1-\prod(1-R)$; collapse parallel groups first. (3) $A=\text{MTBF}/(\text{MTBF}+\text{MTTR})$; series availability multiplies. (4) OEE $=A\times P\times Q$. (5) First step of a PM program: equipment inventory.

**Traps and conventions.** $R=0.368$ at $t=\text{MTBF}$, not 0.5. Convert $\lambda$ and $t$ to the same unit. MTBF and MTTF are often used as equals.[^mtbf-mttf] Performance uses operating, not planned, time.

**Sanity check.** Series is below the lowest $R$; parallel above the highest; OEE is below the smallest of A, P, Q.

### Pattern 9. Innovation and intellectual property

**Spot it.** "How many years," "can it be renewed," invention against innovation, adopter shares.

**3-Minute Steps.** (1) **Patent 20 years from filing, no renewal; utility model 7 years from filing, no renewal; industrial design 5 years plus two renewals of 5 (15); trademark 10 years from registration, renewable by 10; copyright life + 50.** (2) Requirements: patent (novelty, inventive step, industrial applicability); utility model (novelty, industrial applicability); design (new or original); trademark (distinctive); copyright (original, on creation). (3) Innovation $=$ commercialized invention; adopters 2.5, 13.5, 34, 34, 16 %.

**Traps and conventions.** Applied art has 25 years from making. "Inventive step" separates patent from utility model. "Disruptive" does not mean dramatic.

**Sanity check.** Registered terms from longest to shortest: patent 20, design 15 at most, trademark 10 at a time, utility model 7.

---

## Appendix A. Formula sheet

| Quantity | Relation | Symbols and units |
|---|---|---|
| Productivity | $P=\text{output}/\text{input}$ | multifactor: output value over total input cost |
| Utilization, efficiency | $\text{actual}/\text{design}$; $\text{actual}/\text{effective}$ | units per period |
| Line balance | $CT=\text{time}/\text{demand}$; $N=\lceil\sum t/CT\rceil$; eff. $=\sum t/(N\,CT)$ | min |
| Site crossover | $Q^*=(F_j-F_i)/(v_i-v_j)$ | PHP, PHP per unit |
| EOQ | $Q^*=\sqrt{2DS/H}$; $TC^*=\sqrt{2DSH}$ | $D$ per year, $S$ per order, $H$ per unit-year |
| Cost at $kQ^*$ | $TC/TC^*=\tfrac12(k+1/k)$ | |
| With discounts | $TC=Dc+DS/Q+Q\,ic/2$ | |
| Production lot | $Q_p=\sqrt{2DS/[H(1-d/p)]}$; $I_{\max}=Q_p(1-d/p)$ | $d=D/\text{days}$ |
| Reorder point | $\text{ROP}=dL+z\sigma_L$ | $\sigma_L=\sigma_d\sqrt L$ |
| MRP | net $=$ gross $-$ (on hand + receipts) | release $=$ need week $-$ lead time |
| Kanban, takt | $k=DL(1+\alpha)/C$; takt $=\text{time}/\text{demand}$ | |
| Cost of quality | $\text{COQ}=P+A+IF+EF$ | |
| x-bar and R | $\bar{\bar x}\pm A_2\bar R$; $D_3\bar R$, $D_4\bar R$; $\hat\sigma=\bar R/d_2$ | |
| p, c charts | $\bar p\pm3\sqrt{\bar p(1-\bar p)/n}$; $\bar c\pm3\sqrt{\bar c}$ | |
| Capability | $C_p=(USL-LSL)/6\sigma$; $C_{pk}=\min(C_{pu},C_{pl})$ | |
| Six sigma | DPMO; $RTY=\prod y_i$; level $=\Phi^{-1}(1-\text{DPMO}/10^6)+1.5$ | |
| FMEA, Taguchi | $RPN=S\times O\times D$; $L=k(y-m)^2$ | |
| Exponential | $R=e^{-\lambda t}$; $\text{MTBF}=1/\lambda$; $t_p=-\ln p/\lambda$ | |
| Weibull | $R=\exp[-(t/\eta)^\beta]$; $\text{MTTF}=\eta\Gamma(1+1/\beta)$ | |
| Systems | $R_s=\prod R_i$; $R_p=1-\prod(1-R_i)$; 2-of-3 $3R^2-2R^3$; standby $e^{-\lambda t}(1+\lambda t)$ | |
| Availability, OEE | $A=\text{MTBF}/(\text{MTBF}+\text{MTTR})$; $\text{OEE}=A\,P\,Q$ | |
| Age replacement | $C(T)=[C_pR+C_f(1-R)]/\int_0^TR\,dt$ | |
| ECV | $[(PV\,P_c-C)P_t]-D$ | PHP |

**Counts to memorize.** Deming 14 points; Crosby 4 absolutes; Juran trilogy 3; seven basic tools; seven wastes; PDCA 4; DMAIC 5; Garvin 8 dimensions; COQ 4 categories; Rogers 5 adopter groups; ISO 9001 7 principles.

---

## Appendix B. Board traps

1. **Efficiency against utilization.** Effective capacity against design capacity.
2. **EOQ units.** Demand, holding and ordering cost on the same yearly base.
3. **EOQ balance.** If the two annual costs differ, the order is not the EOQ.
4. **Discounts.** Compare total cost with purchase price.
5. **Safety stock.** $\sqrt L$, not $L$.[^safety-forms]
6. **Takt against cycle time.** Customer pace against process pace.
7. **Gurus.** Zero defects is Crosby; fitness for use is Juran; 14 points are Deming; control charts are Shewhart.
8. **Control against specification limits.** Capability connects them.
9. **Cp against Cpk.** $C_{pk}\le C_p$.
10. **Six sigma 3.4 ppm** includes a 1.5 sigma shift.[^sigma-shift]
11. **MTBF.** At $t=\text{MTBF}$, 63.2 % have failed.
12. **Series against parallel.** Series is below the weakest part, parallel above the best.
13. **Preventive replacement** does not help a constant failure rate.
14. **Patent against utility model.** Inventive step and 20 years against none and 7 years; neither is renewable.
15. **Copyright** arises at creation; registration is not a condition.

---

## Appendix C. Source index

No engineering management textbook text is available in this collection; the material is taught from standard references and cited by chapter or section. **Page numbers were not checked in the cloud**; citations are chapter-level only, and RA 8293 is cited by section.

| Source | Used in sections |
|---|---|
| Heizer and Render, *Operations Management*, chapters on productivity, location, layout, inventory, MRP, JIT and lean, quality, statistical process control, maintenance and reliability | 1 to 7 |
| Stevenson, *Operations Management*, chapters on inventory, MRP, lean, quality control | 1 to 5 |
| Morse and Babcock, *Managing Engineering and Technology*, chapters on quality, technology, innovation and R&D | 5, 8 |
| Robbins and Coulter, *Management*, chapters on quality and innovation | 5, 8 |
| Montgomery, *Introduction to Statistical Quality Control* (constants $A_2$, $D_3$, $D_4$, $d_2$) | 5.5, 5.6 |
| Ebeling, *Introduction to Reliability and Maintainability Engineering* | 6, 7 |
| Deming (1986); Crosby (1979); Juran; Feigenbaum (1951); Christensen (1997); Rogers (1962); Foster (1986); Cooper | 5, 8 |
| RA 8293, Sec. 4, 21 to 24, 30, 54, 109, 112 to 118, 121, 124, 145, 146, and Part IV (copyright term) | 9 |

Figure basis: Figures 1 to 27 are drawn for this pack; the numbers of Figures 3 to 9, 13, 16 to 18, 21 to 24 and 27 are those of the worked examples, computed in Python.

[^six-stations]: The theoretical minimum is 5. The precedence structure prevents it: F, G and H cannot share a station (F plus G is 1.60 min, G plus H is 1.60 min, and F plus H would need G between them), D (1.20 min) cannot join F (1.90 min together), so D, F, G and H take four stations and A, B, C, E (2.80 min) need two more. Six is the true minimum. *(Heizer & Render, layout strategies)*
[^safety-forms]: Safety-stock forms differ. $z\sigma_d\sqrt L$ is for variable demand and constant lead time; $z\sqrt{L\sigma_d^2+d^2\sigma_{LT}^2}$ adds a variable lead time; some books give the deviation over the lead time directly. The **cycle service level** (no stockout in a cycle) differs from the **fill rate** (fraction of demand met from stock). *(Heizer & Render, inventory management)*
[^deming-wording]: The wording of the 14 points differs between editions and summaries; the numbering and the ideas are stable. *(Deming, Out of the Crisis, 1986)*
[^iso-edition]: The text follows the 2015 edition of ISO 9001; check the current edition before quoting a clause or year. *(ISO 9001)*
[^qoc-rule]: The 1-10-100 ratio is a teaching heuristic; published ratios differ. *(Heizer & Render, managing quality)*
[^qc-tools]: Ishikawa's seven tools end with stratification; many books use the flow chart or run chart instead. The first six are stable. *(Heizer & Render, managing quality)*
[^sigma-shift]: Six sigma practice allows a 1.5 standard deviation drift of the mean, giving 3.4 ppm. A centered process at $\pm6\sigma$ gives 0.002 ppm for both tails. The drift is an empirical convention from Motorola, not a derived constant. *(Heizer & Render, managing quality)*
[^mtbf-mttf]: **MTTF** is for items not repaired; **MTBF** for repairable items, excluding repair time. For a constant failure rate both equal $1/\lambda$, and board problems often call both MTBF. *(Ebeling)*
[^ip-terms]: Terms follow RA 8293: patent Sec. 54, utility model Sec. 109, industrial design Sec. 118, trademark Sec. 145 and 146, copyright Part IV. The Part IV term provisions and the treatment of the final calendar year of copyright, and any amendment after the text read here, were not checked against the current statute. *(RA 8293)*
