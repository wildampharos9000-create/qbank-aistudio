---
type: reading-pack
area: Machine Design, Materials and Shop Practice
subject: Manufacturing and Industrial Processes
topic: "Forming, forging & other processes"
subtopic:
  - "Sheet-metal & press work"
semester: 4th Year - 2nd Semester
board-subject: MD
status: unread
concepts:
  - Production systems classification (job shop, batch, mass/flow, continuous)
  - Volume-variety relationship and plant layouts (fixed-position, process, cellular, product)
  - Manufacturing lead time, cycle time, production rate, capacity, utilization, and Little's Law WIP
  - Order fulfillment strategies (MTS, ATO, MTO, ETO) and Customer Order Decoupling Point
  - Process capability, dimensional tolerance, surface finish vs. relative cost, Cp and Cpk
  - Unit manufacturing cost buildup, scrap yield, and break-even quantity between processes
  - Design for Manufacturing and Assembly (DFMA), Boothroyd-Dewhurst minimum part count and design efficiency
  - Part consolidation, standardization, poka-yoke features, 3-2-1 datum selection, and tolerance stack-up
sources:
  - "Groover, Fundamentals of Modern Manufacturing, Ch. 1, 39, 40 (by chapter)"
  - "Kalpakjian & Schmid, Manufacturing Engineering and Technology, Ch. 1, 35, 36, 40 (by chapter)"
  - "DeGarmo, Materials and Processes in Manufacturing, Ch. 1, 2 (by chapter)"
  - "Boothroyd, Dewhurst & Knight, Product Design for Manufacture and Assembly, Ch. 1 to 3 (by chapter)"
tags:
  - manufacturing
  - production-systems
  - plant-layout
  - order-fulfillment
  - process-selection
  - break-even
  - dfma
  - poka-yoke
  - tolerances
needs:
  - "[[Engineering Materials and Corrosion]]"
---

# Production Systems and Process Selection

> [!abstract] Overview
> - **Section 1 (Production Systems and Layouts):** classifies manufacturing operations, maps annual quantity and product variety onto job-shop, batch, mass/flow, and continuous production, compares the four basic plant layouts, and derives cycle time, production rate, capacity, lead time, and WIP.
> - **Section 2 (Order Fulfillment Strategies):** defines the manufacturing-to-delivery lead-time gap ($P$-time vs. $D$-time) and positions the Customer Order Decoupling Point (CODP) across MTS, ATO, MTO, and ETO pipelines.
> - **Section 3 (Process Selection and Economics):** links material, geometry, IT tolerance grade, surface roughness ($R_a$), and process capability ($C_p, C_{pk}$) to exponential finishing cost, then builds full unit cost and multi-process break-even equations.
> - **Section 4 (Design for Manufacturing and Assembly):** applies the Boothroyd-Dewhurst minimum part count ($N_{\min}$) test and design efficiency ($E_{\text{ma}}$), poka-yoke error-proofing, 3-2-1 datum locating, and chain vs. baseline tolerance stack-up.
> - **Worked examples:** six quantitative problems covering batch lead time and Little's Law WIP, MTS vs. ATO holding cost, three-process break-even crossovers, scrap-adjusted unit cost buildup, DFA redesign efficiency, and worst-case vs. RSS tolerance stack-up, all checked in Python.

**Sources.** This pack synthesizes four standard manufacturing texts cited by chapter only (PDFs are not on disk, so page numbers are omitted): Mikell P. Groover, *Fundamentals of Modern Manufacturing* (Ch. 1, 39, 40); Serope Kalpakjian and Steven R. Schmid, *Manufacturing Engineering and Technology* (Ch. 1, 35, 36, 40); J. T. Black and Ronald A. Kohser, *DeGarmo's Materials and Processes in Manufacturing* (Ch. 1, 2); and Geoffrey Boothroyd, Peter Dewhurst, and Winston A. Knight, *Product Design for Manufacture and Assembly* (Ch. 1 to 3). Local shop-practice conventions and board traps align with [[Manufacturing and Industrial Processes Overview]].

**How to read this pack.** Sections 1.1 to 1.4 and 2.1 to 2.3 are classification and layout logic tested in conceptual board items; master the matching tables between production volume, layout, and decoupling point. Sections 1.5, 3.2 to 3.4, and 4.2 to 4.4 carry the quantitative models (lead time, capacity, break-even, unit cost, $C_{pk}$, $E_{\text{ma}}$, and tolerance stack-up), condensed into 3-minute templates in the Solving Guide.

**Assumed background.** Engineering materials selection from [[Materials Science and Engineering Overview]], limits, fits, and standard tolerance grades from [[Tolerances and Manufacturing Allowances]], engineering breakeven economics from [[Replacement, Breakeven and Risk]], and operations management fundamentals from [[Managing Engineering Operations and Innovation]].

> [!info] Notation used in this pack
> | Symbol | Meaning | Typical Units |
> |---|---|---|
> | $Q$ | Annual production quantity or batch size | $\text{units/yr}$ or $\text{parts/batch}$ |
> | $T_{su},\ T_o,\ T_{no}$ | Setup time, operation cycle time per part, non-operation time | $\text{h}$ or $\text{min}$ |
> | $T_c,\ T_p$ | Operation cycle time, average production time per part | $\text{min/part}$ or $\text{h/part}$ |
> | $R_p,\ PC$ | Production rate, weekly/monthly production capacity | $\text{parts/h}$ or $\text{parts/wk}$ |
> | $A,\ U$ | Equipment availability (uptime fraction), plant utilization | dimensionless ($0\text{--}1$) |
> | $MLT,\ WIP$ | Manufacturing lead time, work-in-process inventory | $\text{h}$ (or $\text{days}$), $\text{parts}$ |
> | $P\text{-time},\ D\text{-time}$ | Cumulative production lead time, customer delivery lead time | $\text{days}$ or $\text{wks}$ |
> | $C_f,\ C_v,\ C_u,\ TC$ | Fixed cost, variable unit cost, unit manufacturing cost, total cost | $\text{USD}$, $\text{USD/unit}$ |
> | $q$ | Scrap (defect) fraction ($0 \le q < 1$) | dimensionless |
> | $R_a$ | Arithmetic average surface roughness | $\mu\text{m}$ ($\mu\text{in}$) |
> | $C_p,\ C_{pk}$ | Process capability index, centered process capability index | dimensionless |
> | $N_{\min},\ t_m,\ E_{\text{ma}}$ | Theoretical minimum part count, manual assembly time, DFA efficiency | $\text{parts}$, $\text{s}$, $\%$ |
>
> *(Groover, Ch. 39, 40; Boothroyd et al., Ch. 1, 3)*

---

## 1. Production systems and plant layouts

Manufacturing converts raw materials into finished products of greater economic value through coordinated physical and organizational assets. Engineers separate the hardware physics of shaping a single workpiece from the factory-level logistics that schedule thousands of workpieces through machines *(Groover, Ch. 1)*.

> [!info] Manufacturing process vs. production system
> - A **manufacturing process** is a designed physical, chemical, or mechanical procedure that alters the geometry, properties, or appearance of a starting material (e.g., turning, forging, sand casting, arc welding).
> - A **production system** is the collection of people, equipment, facilities, and procedures organized to accomplish a company's manufacturing operations. It consists of two levels: **facilities** (the factory, machine tools, tooling, material handling, and plant layout) and **manufacturing support systems** (product design, process planning, production control, and quality assurance).
>
> *(Groover, Ch. 1, 39)*

### 1.1 Processing and assembly operations

Every discrete-part factory step falls into either **processing operations** (which transform a single work material from one state of completion toward a final desired part) or **assembly operations** (which join two or more components into a new entity) *(Groover, Ch. 1)*.

> [!tip] Quick fact
> Processing operations fall into three groups: **shaping operations** (solidification/casting, particulate processing, deformation, material removal), **property-enhancing operations** (heat treatments such as annealing, quenching, and tempering), and **surface processing operations** (cleaning, surface treatments, and coatings). *(Groover, Ch. 1)*

Assembly operations divide into **permanent joining processes** (fusion welding, solid-state welding, brazing, soldering, adhesive bonding) and **mechanical fastening** (threaded fasteners such as bolts, screws, and nuts; rivets; press fits; snap-fits). Permanent joints cost less to automate in high-volume production, whereas mechanical fasteners allow field disassembly for maintenance *(Kalpakjian & Schmid, Ch. 1)*.

### 1.2 Volume-variety relationship

The single strongest driver of factory design is the inverse relationship between **annual production quantity ($Q$)** and **product variety**. Groover classifies discrete manufacturing into three volume bands *(Groover, Ch. 1)*:

- **Low production ($Q = 1\text{ to }100\ \text{units/yr}$):** high product variety, custom or specialized items (aircraft, ship turbines, custom jigs, prototype dies).
- **Medium production ($Q = 100\text{ to }10{,}000\ \text{units/yr}$):** moderate variety, handled either by **batch production** (hard variety requiring changeover setups) or **cellular manufacturing** (soft variety within part families).
- **High production ($Q > 10{,}000\ \text{units/yr}$, up to millions):** low variety, dedicated equipment running standard products (automotive stampings, fasteners, electric motor shafts, beverage cans).

> [!info] Soft vs. hard product variety
> **Soft product variety** occurs when differences between product models are minor and parts share most manufacturing steps (for instance, two engine blocks with slightly different bore diameters or bracket hole patterns). **Hard product variety** occurs when products differ substantially in geometry, materials, and routing, sharing few common parts (such as a job shop building hydraulic cylinders on Monday and stainless food hoppers on Tuesday). *(Groover, Ch. 1)*

![[d4b-1-production-volume-variety.png|560]]
*Figure 1. (a) Volume-variety classification bands and (b) schematic flow paths of the four basic plant layouts. Based on Groover, Ch. 1 and Ch. 39.*

### 1.3 Production system types

Manufacturing facilities organize around four primary production modes along the volume-variety diagonal plotted in Figure 1(a) *(Groover, Ch. 1; DeGarmo, Ch. 1)*:

1. **Job Shop Production:** Produces one-of-a-kind or very small lots ($1\text{ to }100\ \text{units/yr}$) to customer order. Uses general-purpose machine tools (engine lathes, knee mills, radial drills) operated by highly skilled machinists. Routing varies with every job, so setup time ($T_{su}$) and material-handling queues dominate total lead time.
2. **Batch Production:** Produces medium quantities ($100\text{ to }10{,}000\ \text{units/yr}$) in discrete lots. When a batch finishes on a machine bank, tooling and fixtures are torn down and changed over for the next product batch. Batch production trades higher work-in-process (WIP) inventory and setup downtime for shared equipment flexibility.
3. **Mass (Flow) Production:** Produces high quantities ($> 10{,}000\ \text{units/yr}$) of standardized parts. Groover splits mass production into two sub-types *(Groover, Ch. 1)*:
   - Quantity production manufactures single parts on single pieces of equipment using dedicated tooling (e.g., automatic screw machines, multi-station stamping presses, plastic injection molding machines).
   - Flow-line production sequences multiple workstations linked by conveyors or transfer mechanisms so the product moves step-by-step past dedicated machines (e.g., automotive engine transfer lines and appliance assembly lines).
4. **Continuous Production:** Operates 24/7 on uninterrupted material streams (fluids, powders, continuous strip) rather than discrete parts, typical of petroleum refineries, cement kilns, paper mills, and continuous steel casting plants *(DeGarmo, Ch. 1)*.

> [!tip] Quick fact
> **Group Technology (GT)** groups parts with similar geometry or manufacturing routing into **part families** so a batch shop can assign each family to a dedicated **manufacturing cell**, recovering near-flow-line efficiency at medium production volumes ($100\text{ to }10{,}000\ \text{units/yr}$). *(Groover, Ch. 39)*

### 1.4 Plant layouts

Plant layout defines the physical arrangement of equipment and workstations on the factory floor. Each production mode pairs naturally with one of four classical layouts sketched in Figure 1(b) *(Groover, Ch. 1, 39; Kalpakjian & Schmid, Ch. 40)*:

| Feature | Fixed-Position Layout | Process (Functional) Layout | Cellular (GT) Layout | Product (Line) Layout |
|---|---|---|---|---|
| **Physical arrangement** | Product stays stationary; workers, tools, and cranes move to it | Machines grouped by function (lathe dept., mill dept., welding bay) | Dissimilar machines grouped into U-shaped cells for a part family | Machines sequenced strictly by operation order along a conveyor/line |
| **Best production mode** | Large job-shop / project | Job shop and hard-variety batch | Medium-volume soft-variety batch | Mass / flow-line and continuous |
| **Volume / variety** | Very low $Q$, very high variety | Low-to-medium $Q$, high variety | Medium $Q$, moderate variety | High $Q$, low variety |
| **Material handling & WIP** | High crane/rigging effort; low part travel | Long, jumbled routes; highest WIP and queue waiting | Short intra-cell travel; low WIP | Fixed mechanized flow; minimal WIP |
| **Setup & changeover** | Minimal machine teardown; custom scaffolding | Frequent setups; high setup time fraction | Low setup via family fixtures | Minimal changeover; long dedicated runs |
| **Vulnerability to breakdown** | Low (parallel trades work on site) | Low (jobs route to another machine in same department) | Moderate (backup cell or cross-trained operators) | High (one stalled station stops the entire line unless buffered) |
| **Typical industrial examples** | Ships, power-plant boilers, commercial aircraft, large turbines | Custom tool-and-die shop, repair machine shop | Pump housings, valve bodies, CNC shaft families | Automotive final assembly, engine blocks, bottling lines |

> [!tip] Quick fact
> In a **process (functional) layout**, parts typically spend **90% to 95%** of their total factory time moving and waiting in queues, and only **5% to 10%** actually on a machine being cut or formed. Cellular and product layouts target that non-value-added 90% wait time. *(Groover, Ch. 39)*

### 1.5 Quantitative production metrics

To compare layouts or size machine capacity, manufacturing engineers track cycle time, average production time, production rate, capacity, utilization, availability, manufacturing lead time, and work-in-process *(Groover, Ch. 39)*.

For a batch of $Q$ parts visiting $n_o$ sequential workstations (or machines), let station $i$ have setup time $T_{su,i}$, per-piece operation time $T_{o,i}$, and non-operation time $T_{no,i}$ (material handling, inspection wait, and queue delay). The **manufacturing lead time ($MLT$)** is the total time required to process one batch through all $n_o$ operations in the routing:
$$MLT = \sum_{i=1}^{n_o} \left(T_{su,i} + Q\, T_{o,i} + T_{no,i}\right)$$
When times are equal across all $n_o$ stations, this simplifies to $MLT = n_o (T_{su} + Q T_o + T_{no})$.

On a single machine or bottleneck station, setup time amortizes over batch quantity $Q$, giving the **average production time per part ($T_p$)**:
$$T_p = \frac{T_{su}}{Q} + T_o$$
As $Q \to \infty$, $T_p \to T_o$ (mass production limit). In a flow line with $n$ stations and cycle time $T_c$ (controlled by the slowest bottleneck station plus transfer time $T_r$, so $T_c = \max(T_{o,i}) + T_r$), one finished unit exits every $T_c$.

The **production rate ($R_p$)** is output per unit time, equal to the reciprocal of average production time (converting minutes to hours when needed):
$$R_p = \frac{1}{T_p} \quad \left(\text{or } R_p = \frac{60}{T_p\ [\text{min/part}]}\ \text{parts/h}\right)$$

Equipment **availability ($A$)** measures mechanical reliability from mean time between failures ($MTBF$) and mean time to repair ($MTTR$), whereas **utilization ($U$)** measures the fraction of scheduled plant hours $H$ during which the equipment actually operates ($U = \text{hours operated} / H$):
$$A = \frac{MTBF - MTTR}{MTBF}$$

For $n_m$ identical bottleneck machines running $S_w$ shifts/wk of $H_{sh}$ hours/shift (total scheduled hours $H = n_m S_w H_{sh}$), **nominal production capacity ($PC$)** and **actual weekly output ($R_{\text{actual}}$)** are:
$$PC_{\text{nominal}} = H\, R_p \qquad R_{\text{actual}} = H\, A\, U\, R_p$$

In steady-state multi-batch factory operation, **Little's Law** relates average **work-in-process ($WIP$)** inventory on the shop floor to the effective throughput rate $R_{\text{eff}}$ and manufacturing lead time $MLT$ (in matching time units):
$$WIP = R_{\text{eff}} \cdot MLT$$

> [!example] Worked Example 1. Batch Lead Time, Bottleneck Rate, Capacity, and WIP (Textbook Pattern, Groover Ch. 39)
> A batch of $Q = 400$ cast-iron pump brackets is routed sequentially through 4 workstations in a process-layout shop:
>
> | Station | Operation | Setup time $T_{su}$ (h) | Operation time $T_o$ (min/part) | Non-operation wait $T_{no}$ (h) |
> |---|---|---|---|---|
> | 1 | Face milling | $1.5$ | $3.0$ | $3.0$ |
> | 2 | CNC boring (bottleneck) | $2.0$ | $4.5$ | $4.0$ |
> | 3 | Multi-hole drilling | $1.0$ | $2.5$ | $3.0$ |
> | 4 | Deburr & inspect | $0.5$ | $2.0$ | $2.0$ |
>
> Determine: (a) the manufacturing lead time $MLT$ for the batch; (b) the average production time per part $T_p$ and nominal production rate $R_p$ at the bottleneck station (Station 2); (c) the nominal weekly capacity $PC$ and actual weekly output if Station 2 operates $H = 40\ \text{shift h/wk}$ with availability $A = 0.92$ and utilization $U = 0.85$; and (d) the average shop WIP across steady-state operation (assuming $MLT$ is measured in active shift hours).
>
> **Basis.** Sequential batch routing without overlapping (no lot splitting); Groover Ch. 39 equations.
>
> **Step 1. Compute Manufacturing Lead Time ($MLT$)**
> $$\sum T_{su,i} = 1.5 + 2.0 + 1.0 + 0.5 = 5.00\ \text{h}$$
> $$\sum T_{o,i} = 3.0 + 4.5 + 2.5 + 2.0 = 12.00\ \text{min/part} = \frac{12.00}{60} = 0.200\ \text{h/part}$$
> $$Q \sum T_{o,i} = (400\ \text{parts})(0.200\ \text{h/part}) = 80.00\ \text{h}$$
> $$\sum T_{no,i} = 3.0 + 4.0 + 3.0 + 2.0 = 12.00\ \text{h}$$
> $$MLT = 5.00 + 80.00 + 12.00 = 97.00\ \text{h}$$
>
> **Step 2. Compute Bottleneck Production Time $T_p$ and Nominal Rate $R_p$ (Station 2)**
> $$T_{su,2} = (2.0\ \text{h})(60\ \text{min/h}) = 120.0\ \text{min}$$
> $$T_p = \frac{T_{su,2}}{Q} + T_{o,2} = \frac{120.0\ \text{min}}{400\ \text{parts}} + 4.5\ \text{min/part} = 0.30 + 4.50 = 4.80\ \text{min/part}$$
> $$R_p = \frac{60\ \text{min/h}}{4.80\ \text{min/part}} = 12.50\ \text{parts/h}$$
>
> **Step 3. Compute Nominal Weekly Capacity and Actual Output**
> $$PC_{\text{nominal}} = H\, R_p = (40\ \text{h/wk})(12.50\ \text{parts/h}) = 500\ \text{parts/wk}$$
> $$H_{\text{eff}} = H\, A\, U = (40)(0.92)(0.85) = 31.28\ \text{effective h/wk}$$
> $$R_{\text{actual}} = H_{\text{eff}}\, R_p = (31.28\ \text{h/wk})(12.50\ \text{parts/h}) = 391.0\ \text{parts/wk}$$
>
> **Step 4. Compute Average Shop WIP via Little's Law**
> $$R_{\text{eff}} = \frac{391.0\ \text{parts/wk}}{40\ \text{shift h/wk}} = 9.775\ \text{parts/shift h}$$
> $$WIP = R_{\text{eff}} \cdot MLT = (9.775\ \text{parts/shift h})(97.00\ \text{shift h}) \approx 948\ \text{parts}$$
>
> > [!success] Answer
> > (a) $MLT = \mathbf{97.00\ \text{h}}$; (b) $T_p = \mathbf{4.80\ \text{min/part}}$, $R_p = \mathbf{12.50\ \text{parts/h}}$; (c) $PC_{\text{nominal}} = \mathbf{500\ \text{parts/wk}}$, actual output $= \mathbf{391\ \text{parts/wk}}$; (d) $WIP \approx \mathbf{948\ \text{parts}}$ (about 2.4 batches on the floor at any time).

---

## 2. Order fulfillment strategies and customer order decoupling

Production volume and plant layout govern *how* parts are made; order fulfillment strategy governs *when* work begins relative to the receipt of a customer purchase order *(Groover, Ch. 39; Kalpakjian & Schmid, Ch. 40)*.

### 2.1 The lead-time gap ($P$-time vs. $D$-time)

Every manufacturing enterprise faces a tension between two clocks:

> [!info] Customer Order Decoupling Point (CODP)
> The **Customer Order Decoupling Point (CODP)** is the exact stage in the value chain where production shifts from **forecast-driven** (pushing inventory into stock before an order exists) to **order-driven** (pulling work in response to a confirmed customer specification). Upstream of the CODP, activities follow demand forecasts; downstream of the CODP, activities wait on actual orders.

Let **$P$-time** denote cumulative production and procurement lead time (engineering + raw material purchase + fabrication + assembly + shipping), and let **$D$-time** denote the maximum delivery wait time the customer will accept. Whenever $P > D$, a factory cannot build from scratch after receiving an order. It must push the CODP downstream and hold buffered inventory at that point so the remaining order-driven operations finish inside $D$-time.

![[d4b-1-order-fulfillment-codp.png|560]]
*Figure 2. Position of the Customer Order Decoupling Point (CODP), buffer inventory location, and resulting customer wait time across MTS, ATO, MTO, and ETO strategies.*

### 2.2 Four order fulfillment strategies (MTS, ATO, MTO and ETO)

As Figure 2 maps across the five pipeline stages, moving the CODP upstream increases customization capability while lengthening delivery lead time and lowering finished-goods inventory risk *(Groover, Ch. 39; Kalpakjian & Schmid, Ch. 40)*:

| Strategy | CODP Location | Inventory Buffer Held | Delivery Lead Time ($D$-time) | Customization & Risk Profile | Typical Products |
|---|---|---|---|---|---|
| **Make-to-Stock (MTS)** | Shipping / finished warehouse | Finished goods | Shortest (hours to days; off-the-shelf) | Zero customization; high forecast error & obsolescence risk | Standard bolts, bearings, PVC pipes, consumer appliances |
| **Assemble-to-Order (ATO)** | Between fabrication and final assembly | Modular parts & standard subassemblies | Short (days to 1–2 weeks) | High external variety via modular combinations (**postponement**) | Industrial control panels, modular pumps, commercial vehicles, PCs |
| **Make-to-Order (MTO)** | Raw material / standard stock | Standard bar, plate, billets, purchased hardware | Medium (weeks) | Custom dimensions/alloys on proven designs; minimal finished stock | Custom CNC gears, job-shop shafts, special pressure-vessel nozzles |
| **Engineer-to-Order (ETO)** | Before design engineering | Minimal or zero dedicated stock | Longest (months to years) | Full custom engineering, tooling, and testing per contract | Industrial boilers, steam turbines, custom stamping dies, ships |

> [!tip] Quick fact
> **Postponement (delayed differentiation)** is the defining operational principle of **Assemble-to-Order (ATO)**: fabricate common generic modules to forecast, then delay final assembly, calibration, or voltage/paint configuration until the customer order arrives.

### 2.3 Selecting between strategies in plant practice

Choosing an order fulfillment strategy balances two competing costs: **inventory holding cost** (tied-up working capital, warehouse space, spoilage/obsolescence, which rises sharply as the CODP moves toward MTS) against **lost sales or expediting penalties** when delivery time exceeds the market's acceptable $D$-time. Philippine industrial plants frequently mix strategies across product lines: an industrial fan manufacturer keeps standard impeller blades and motor frames on **MTS/ATO** to deliver replacement blowers in 3 days, while building high-pressure induced-draft boiler fans on **MTO/ETO**.

> [!example] Worked Example 2. Evaluating MTS vs. ATO vs. MTO Lead Time and Inventory Holding Cost (Original Board-Style Problem)
> A manufacturer of industrial control valves supplies $2{,}400\ \text{units/yr}$ to process plants that demand delivery within $D_{\text{cust}} = 5\ \text{working days}$. Current pipeline lead times are: forged body procurement $= 12\ \text{days}$, CNC machining and inspection $= 6\ \text{days}$, and final assembly, trim selection, and hydro-testing $= 2\ \text{days}$.
>
> Two stocking policies meet the 5-day requirement:
> - **Policy 1 (ATO):** Stock machined valve bodies and standard trim kits at a WIP value of $\text{USD } 85/\text{unit}$ with an average cycle plus safety stock of $160\ \text{units}$.
> - **Policy 2 (MTS):** Stock fully assembled and tested valves at a finished value of $\text{USD } 140/\text{unit}$ with an average stock of $220\ \text{units}$ (higher safety stock needed across 6 trim variants).
>
> Using an annual inventory holding rate of $i = 22\%/\text{yr}$, evaluate ETO, MTO, ATO, and MTS for lead-time feasibility and compute the annual holding cost savings of ATO over MTS.
>
> **Basis.** Additive sequential stage lead times; annual holding cost $HC = N_{\text{avg}} \cdot c_{\text{unit}} \cdot i$.
>
> **Step 1. Check Cumulative Lead Time Against $D_{\text{cust}} = 5\ \text{days}$**
> $$P_{\text{MTO}} = 6 + 2 = 8\ \text{days} > 5\ \text{days} \quad (\text{misses customer window; ETO exceeds } 12+6+2 = 20\ \text{days})$$
> $$P_{\text{ATO}} = 2\ \text{days} \le 5\ \text{days} \quad (\text{feasible})$$
> $$P_{\text{MTS}} = 1\ \text{day (pick and ship)} \le 5\ \text{days} \quad (\text{feasible})$$
>
> **Step 2. Compute Annual Inventory Holding Cost for ATO and MTS**
> $$HC_{\text{ATO}} = (160\ \text{units})(\text{USD } 85/\text{unit})(0.22/\text{yr}) = \text{USD } 2{,}992.00/\text{yr}$$
> $$HC_{\text{MTS}} = (220\ \text{units})(\text{USD } 140/\text{unit})(0.22/\text{yr}) = \text{USD } 6{,}776.00/\text{yr}$$
>
> **Step 3. Compute Annual Holding Savings**
> $$\Delta HC = HC_{\text{MTS}} - HC_{\text{ATO}} = 6{,}776.00 - 2{,}992.00 = \text{USD } 3{,}784.00/\text{yr}$$
>
> > [!success] Answer
> > ETO ($\ge 20\ \text{days}$) and MTO ($8\ \text{days}$) fail the $5\text{-day}$ delivery window. Both **ATO** ($2\ \text{days}$) and **MTS** ($1\ \text{day}$) are feasible, and **ATO** saves **$\text{USD } 3{,}784.00/\text{yr}$** in inventory holding cost by postponing final trim assembly until orders arrive.

---

## 3. Process selection and manufacturing economics

Selecting the manufacturing process for a part requires simultaneous screening against **technical feasibility** (material, geometry, tolerance, surface finish) and **economic feasibility** (fixed tooling amortization vs. variable cycle cost at the target annual quantity $Q$) *(Kalpakjian & Schmid, Ch. 40; Groover, Ch. 1, 40)*.

### 3.1 Process selection matrix and capability ranges

No single process works for every alloy or geometry. High-melting-point superalloys resist die casting because steel dies thermally fatigue; thin complex enclosures cannot be machined economically from solid billet; brittle ceramics cannot undergo cold rolling. Engineers screen processes in five steps *(Kalpakjian & Schmid, Ch. 40; DeGarmo, Ch. 2)*:

1. **Material compatibility:** Castability, forgeability, machinability, and weldability (for example, gray cast iron excels in sand casting and machining but is brittle in forging and difficult to weld; 6061 aluminum extrudes and machines cleanly; high-silicon aluminum alloys suit high-pressure die casting).
2. **Part geometry, size, and wall thickness:** Thin-walled hollow shapes favor sheet-metal stamping, die casting, or injection molding; axisymmetric stepped shafts favor turning and cylindrical grinding; heavy irregular frames favor sand casting or welded fabrication.
3. **Dimensional tolerance and IT grade:** Every process exhibits natural dimensional scatter. Tighter tolerances than a process's natural band force secondary finishing operations (see [[Tolerances and Manufacturing Allowances]] for ANSI/ISO IT grades).
4. **Surface finish ($R_a$):** Bearing journals, hydraulic bores, and sealing faces require low arithmetic average roughness $R_a$, which drives process choice toward grinding, honing, or lapping.
5. **Production quantity ($Q$) and tooling lead time:** High-$Q$ hard-tooled processes (die casting, progressive press dies, closed-die forging) carry high upfront tooling expense and weeks of die-sinking lead time, justified only when unit variable cost savings recover the tooling investment.

Table 1 lists typical industrial process capabilities used during preliminary screening *(Groover, Ch. 1, 11, 22, 25; Kalpakjian & Schmid, Ch. 40)*.

| Process | Typical Surface Roughness $R_a$ ($\mu\text{m}$) | Typical Linear Tolerance ($\pm\ \text{mm}$) | ISO IT Grade Band | Typical Economic Volume |
|---|---|---|---|---|
| **Sand casting** | $6.3\text{--}25$ | $\pm 0.8\text{--}2.5$ | IT12–IT16 | Low to medium ($1\text{--}5{,}000$) |
| **Investment casting** | $1.6\text{--}3.2$ | $\pm 0.10\text{--}0.25$ | IT8–IT10 | Low to medium ($10\text{--}10{,}000$) |
| **High-pressure die casting** | $0.8\text{--}3.2$ | $\pm 0.08\text{--}0.20$ | IT7–IT10 | High ($> 10{,}000$) |
| **Hot closed-die forging** | $3.2\text{--}12.5$ | $\pm 0.4\text{--}1.5$ | IT11–IT14 | Medium to high ($1{,}000\text{--}100{,}000$) |
| **Sheet-metal stamping / blanking** | $0.8\text{--}3.2$ | $\pm 0.08\text{--}0.25$ | IT8–IT11 | High ($> 5{,}000\text{--}1{,}000{,}000$) |
| **Drilling (twist drill)** | $1.6\text{--}6.3$ | $\pm 0.08\text{--}0.25$ | IT9–IT12 | Any volume |
| **Milling (standard CNC)** | $0.8\text{--}6.3$ | $\pm 0.05\text{--}0.15$ | IT7–IT10 | Low to medium ($1\text{--}10{,}000$) |
| **Turning (finish lathe)** | $0.4\text{--}3.2$ | $\pm 0.025\text{--}0.08$ | IT6–IT9 | Low to high (manual vs. CNC/auto) |
| **Grinding (cylindrical / surface)** | $0.1\text{--}1.6$ | $\pm 0.005\text{--}0.025$ | IT5–IT7 | Secondary finish operation |
| **Honing / Lapping / Superfinish** | $0.025\text{--}0.8$ | $\pm 0.002\text{--}0.010$ | IT4–IT6 | Precision hydraulic / bearing bores |

### 3.2 Tolerance, surface finish and process capability ($C_p, C_{pk}$)

As dimensional tolerance narrows or specified surface roughness $R_a$ drops, relative manufacturing cost rises **exponentially** rather than linearly, as plotted in Figure 3(a) *(Kalpakjian & Schmid, Ch. 35, 40; DeGarmo, Ch. 2)*. Each order-of-magnitude tightening crosses a physical process boundary: moving from $\pm 0.25\ \text{mm}$ (rough turning) to $\pm 0.025\ \text{mm}$ (finish grinding) to $\pm 0.005\ \text{mm}$ (lapping) requires slower feed rates, multiple spring passes, temperature-controlled coolant, precision fixturing, and 100% metrology inspection. Those extra requirements multiply relative cost by $6\times$ to $30\times$.

![[d4b-1-tolerance-surface-cost.png|560]]
*Figure 3. (a) Exponential rise in relative machining cost with tighter dimensional tolerance, and (b) typical achievable surface roughness ($R_a$) ranges across manufacturing processes. Based on Kalpakjian & Schmid, Ch. 35 and Ch. 40.*

To check quantitatively whether a candidate machine can hold a drawing tolerance, engineers compute the **Process Capability Indices** ($C_p$ and $C_{pk}$) from sample measurements having mean $\mu$ and standard deviation $\sigma$ against Upper and Lower Specification Limits ($USL, LSL$) *(Kalpakjian & Schmid, Ch. 36)*:

$$C_p = \frac{USL - LSL}{6\sigma} \qquad C_{pk} = \min\left(\frac{USL - \mu}{3\sigma},\ \frac{\mu - LSL}{3\sigma}\right)$$

> [!tip] Quick fact
> $C_p$ measures **potential capability** (total tolerance width divided by $6\sigma$ natural process spread) and ignores centering. $C_{pk}$ measures **actual capability** accounting for mean shift $\mu$: for a centered process, $C_{pk} = C_p$; for an off-center process, $C_{pk} < C_p$. Industrial quality standards typically require $C_{pk} \ge 1.33$ ($4\sigma$ margin to the nearest limit). *(Kalpakjian & Schmid, Ch. 36)*

### 3.3 Manufacturing cost model and unit cost buildup

Total manufacturing cost ($TC$) over an annual or batch quantity $Q$ splits into **fixed costs ($C_f$)** independent of $Q$ (dies, molds, jigs, fixtures, CNC programming, machine setup cost $T_{su} C_o$) and **variable costs ($C_v$)** proportional to $Q$ (raw material per part $C_m$, direct machine-plus-operator running time $T_c C_o$, and consumable tooling wear per part $C_{\text{tool}}$) *(Groover, Ch. 40; DeGarmo, Ch. 2)*:

$$TC(Q) = C_f + C_v\, Q \qquad C_u(Q) = \frac{TC(Q)}{Q} = \frac{C_f}{Q} + C_v$$

When a process has a non-zero **scrap fraction ($q$)**, producing $Q$ **good** parts requires starting $Q_0 = \frac{Q}{1 - q}$ gross blanks. Raw material, cycle running cost, and tool wear occur on every gross blank started (so their cost per good part scales by $\frac{1}{1 - q}$), whereas fixed batch setup or die cost still spreads across the $Q$ good output units (assuming no scrap salvage credit):

$$C_u = \frac{C_f}{Q} + \frac{1}{1 - q}\left[C_m + \left(\frac{T_c}{60}\right) C_o + \frac{C_{\text{edge}} + (T_t / 60) C_o}{N_{\text{tool}}}\right]$$

where $T_c$ is cycle time in $\text{min/part}$, $C_o$ is the combined machine-and-operator burden rate in $\text{USD/h}$, $C_{\text{edge}}$ is cutting-edge replacement cost, $T_t$ is tool-change time in $\text{min}$, and $N_{\text{tool}}$ is tool life in $\text{parts/edge}$ *(Groover, Ch. 40)*.

> [!warning] Burden rate ($C_o$) vs. raw wage
> Machine-hour cost $C_o$ in manufacturing economics is the **burdened rate** (operator wage + benefits + machine depreciation + power + factory overhead), not raw hourly take-home pay. Leaving out machine overhead understates cycle-time savings when comparing manual vs. CNC processes. *(Groover, Ch. 40)*

### 3.4 Break-even analysis between competing processes

Given two candidate processes with cost functions $TC_1(Q) = C_{f1} + C_{v1} Q$ and $TC_2(Q) = C_{f2} + C_{v2} Q$, where Process 2 requires higher fixed tooling/setup investment ($C_{f2} > C_{f1}$) in exchange for lower unit variable cost ($C_{v2} < C_{v1}$), setting $TC_1 = TC_2$ gives the **break-even quantity ($Q_{\text{BE}}$)** *(DeGarmo, Ch. 2; Groover, Ch. 40)*:

$$Q_{\text{BE}} = \frac{C_{f2} - C_{f1}}{C_{v1} - C_{v2}}$$

Select Process 1 (lower fixed cost) when $Q < Q_{\text{BE}}$, and select Process 2 (lower variable cost) when $Q > Q_{\text{BE}}$. When evaluating **three or more processes** (such as Manual Machining, CNC Turning, and Die Casting), plot all lines and compute adjacent crossovers $Q_{12}$ and $Q_{23}$. Always verify that an intermediate process is not **dominated** (process $B$ is dominated when $Q_{AB} > Q_{BC}$ because Process $C$ becomes cheaper than $A$ before $B$ ever beats $A$).

![[d4b-1-breakeven-processes.png|560]]
*Figure 4. Break-even analysis of Worked Example 3 across Manual Machining, CNC Turning, and Die Casting: (a) total annual cost crossover points $Q_{AB} = 250$ and $Q_{BC} = 4{,}000$; (b) unit manufacturing cost curves showing the three optimal volume zones.*

> [!example] Worked Example 3. Three-Process Break-Even Analysis (Manual vs. CNC vs. Die Casting)
> An aluminum sensor mounting bracket can be produced by three candidate processes:
> - **Process A (Manual Milling & Drilling):** fixture and setup fixed cost $C_{f,A} = \text{USD } 450$, variable cost (billet + machining time) $C_{v,A} = \text{USD } 28.00/\text{unit}$.
> - **Process B (CNC Machining Center):** fixtures, CNC programming, and setup $C_{f,B} = \text{USD } 4{,}200$, variable cost $C_{v,B} = \text{USD } 13.00/\text{unit}$.
> - **Process C (High-Pressure Die Casting + Trim):** hardened H13 die and trim die $C_{f,C} = \text{USD } 42{,}000$, variable cost $C_{v,C} = \text{USD } 3.55/\text{unit}$.
>
> Determine: (a) the break-even quantities $Q_{AB}$ and $Q_{BC}$ and confirm CNC is not dominated; and (b) the lowest-cost process and its unit cost $C_u$ at annual quantities $Q = 180$, $Q = 1{,}500$, and $Q = 10{,}000\ \text{units}$.
>
> **Basis.** Annualized tooling/fixed cost model $TC = C_f + C_v Q$; DeGarmo Ch. 2.
>
> **Step 1. Compute Crossover Quantities $Q_{AB}$ and $Q_{BC}$**
> $$Q_{AB} = \frac{C_{f,B} - C_{f,A}}{C_{v,A} - C_{v,B}} = \frac{4{,}200 - 450}{28.00 - 13.00} = \frac{3{,}750}{15.00} = 250\ \text{units}$$
> $$Q_{BC} = \frac{C_{f,C} - C_{f,B}}{C_{v,B} - C_{v,C}} = \frac{42{,}000 - 4{,}200}{13.00 - 3.55} = \frac{37{,}800}{9.45} = 4{,}000\ \text{units}$$
> Because $Q_{AB} = 250 < Q_{BC} = 4{,}000$, CNC is **not dominated** and owns the optimal interval $250 < Q < 4{,}000$.
>
> **Step 2. Evaluate Total Cost and Unit Cost at $Q = 180\ \text{units}$ (Manual Zone)**
> $$TC_A = 450 + 28.00(180) = \text{USD } 5{,}490.00 \qquad C_{u,A} = \frac{5{,}490.00}{180} = \text{USD } 30.50/\text{unit}$$
> (Check CNC: $TC_B = 4{,}200 + 13.00(180) = \text{USD } 6{,}540.00 > TC_A$.)
>
> **Step 3. Evaluate Total Cost and Unit Cost at $Q = 1{,}500\ \text{units}$ (CNC Zone)**
> $$TC_B = 4{,}200 + 13.00(1{,}500) = \text{USD } 23{,}700.00 \qquad C_{u,B} = \frac{23{,}700.00}{1{,}500} = \text{USD } 15.80/\text{unit}$$
> (Check Manual: $\text{USD } 42{,}450$; Die Cast: $\text{USD } 47{,}325$.)
>
> **Step 4. Evaluate Total Cost and Unit Cost at $Q = 10{,}000\ \text{units}$ (Die Cast Zone)**
> $$TC_C = 42{,}000 + 3.55(10{,}000) = \text{USD } 77{,}500.00 \qquad C_{u,C} = \frac{77{,}500.00}{10{,}000} = \text{USD } 7.75/\text{unit}$$
> (Check CNC: $\text{USD } 134{,}200$.)
>
> > [!success] Answer
> > (a) $Q_{AB} = \mathbf{250\ \text{units}}$, $Q_{BC} = \mathbf{4{,}000\ \text{units}}$ (Manual optimal for $Q < 250$; CNC for $250 < Q < 4{,}000$; Die Casting for $Q > 4{,}000$); (b) at $Q = 180$: **Manual** ($\text{USD } 30.50/\text{unit}$); at $Q = 1{,}500$: **CNC** ($\text{USD } 15.80/\text{unit}$); at $Q = 10{,}000$: **Die Casting** ($\text{USD } 7.75/\text{unit}$).

> [!example] Worked Example 4. Detailed Unit Manufacturing Cost Buildup with Scrap (Textbook Pattern, Groover Ch. 40)
> A batch of $Q = 500$ good alloy-steel shaft collars is turned on a CNC lathe. Raw saw-cut blanks cost $C_m = \text{USD } 4.20/\text{blank}$. Batch setup time is $T_{su} = 1.5\ \text{h}$, per-piece machining cycle time is $T_c = 4.5\ \text{min/part}$, and the burdened machine-operator rate is $C_o = \text{USD } 72.00/\text{h}$. Each carbide insert cutting edge costs $C_{\text{edge}} = \text{USD } 12.00$, lasts $N_{\text{tool}} = 30\ \text{parts/edge}$, and requires $T_t = 3.0\ \text{min}$ to index/change. Historical shop scrap rate is $q = 4\%$ ($0.04$). Calculate the unit manufacturing cost $C_u$ per good collar and the total batch cost.
>
> **Basis.** Scrap occurs during machining (so $Q_0 = Q/(1-q)$ gross blanks must be started); setup occurs once per batch; zero salvage value for scrapped parts; Groover Ch. 40.
>
> **Step 1. Compute Gross Blanks Started and Material Cost per Good Part**
> $$Q_0 = \frac{Q}{1 - q} = \frac{500}{1 - 0.04} = 520.83\ \text{gross blanks}$$
> $$C_{\text{mat,good}} = \frac{C_m}{1 - q} = \frac{4.20}{0.96} = \text{USD } 4.3750/\text{good part}$$
>
> **Step 2. Compute Setup Cost per Good Part**
> $$C_{\text{setup,good}} = \frac{T_{su}\, C_o}{Q} = \frac{(1.5\ \text{h})(\text{USD } 72.00/\text{h})}{500\ \text{parts}} = \text{USD } 0.2160/\text{good part}$$
>
> **Step 3. Compute Machining Run Cost per Good Part**
> $$C_{\text{run,good}} = \frac{(T_c / 60)\, C_o}{1 - q} = \frac{(4.5 / 60\ \text{h})(\text{USD } 72.00/\text{h})}{0.96} = \frac{5.40}{0.96} = \text{USD } 5.6250/\text{good part}$$
>
> **Step 4. Compute Tooling and Tool-Change Cost per Good Part**
> $$C_{\text{tool,gross}} = \frac{C_{\text{edge}} + (T_t / 60)\, C_o}{N_{\text{tool}}} = \frac{12.00 + (3.0 / 60)(72.00)}{30} = \frac{12.00 + 3.60}{30} = \text{USD } 0.5200/\text{gross part}$$
> $$C_{\text{tool,good}} = \frac{0.5200}{0.96} = \text{USD } 0.5417/\text{good part}$$
>
> **Step 5. Sum Total Unit Cost and Batch Cost**
> $$C_u = 4.3750 + 0.2160 + 5.6250 + 0.5417 = \text{USD } 10.7577/\text{good part}$$
> $$TC = Q\, C_u = (500)(\text{USD } 10.7577) = \text{USD } 5{,}378.83$$
>
> > [!success] Answer
> > Unit manufacturing cost $C_u = \mathbf{\text{USD } 10.76/\text{good part}}$ (total batch cost $= \mathbf{\text{USD } 5{,}378.83}$).

---

## 4. Design for Manufacturing and Assembly (DFMA)

Process selection chooses how to make an existing part; **Design for Manufacturing and Assembly (DFMA)** redesigns the product itself so fewer parts exist and each remaining part is inexpensive to fabricate and foolproof to assemble *(Boothroyd, Dewhurst & Knight, Ch. 1; Kalpakjian & Schmid, Ch. 40)*.

### 4.1 DFM vs. DFA and Early Design Cost Commitment

> [!info] DFM vs. DFA
> - **Design for Manufacture (DFM):** optimizing individual component geometry, material, tolerances, and features for the chosen fabrication process (e.g., uniform wall thickness and draft angles for castings, generous internal corner radii for CNC pockets, standard hole diameters for twist drills).
> - **Design for Assembly (DFA):** simplifying product structure to minimize total part count, eliminate difficult handling/insertion operations, and shorten assembly time.

> [!tip] Quick fact
> While engineering design itself accounts for roughly **5%** of total product development outlay, design decisions (**material, tolerances, part count, and fastening method**) lock in approximately **70%** of the final manufacturing cost before a single production fixture is ordered. *(Boothroyd et al., Ch. 1; Kalpakjian & Schmid, Ch. 40)*

In practice, **DFA comes first**: eliminating unnecessary parts removes their fabrication cost, purchasing overhead, inspection, and assembly labor all at once. Only after part count is minimized should **DFM** optimize each surviving part.

### 4.2 Boothroyd-Dewhurst DFA Methodology

Boothroyd and Dewhurst developed a quantitative scoring system that evaluates every part in an assembly against two criteria: **theoretical necessity** and **handling/insertion time** *(Boothroyd et al., Ch. 1, 3)*.

To find the **Theoretical Minimum Part Count ($N_{\min}$)**, test each existing component (excluding the first base part) against three strict elimination questions. A part qualifies as theoretically necessary **only if the answer is YES to at least one question** *(Boothroyd et al., Ch. 3)*:

1. **Relative motion:** During normal operation of the product, does this part move relative to all other parts already assembled? (Thermal expansion or slight elastic compliance alone does not count.)
2. **Different material:** Must this part be made of a different material from, or be isolated from, all other parts already assembled (e.g., for electrical insulation, thermal barrier, sealing elastomer, or wear resistance)?
3. **Assembly / disassembly necessity:** Must this part be separate from all other assembled parts because otherwise assembly of other components or required field maintenance/disassembly would be impossible?

Once $N_{\min}$ is established and total manual assembly time $t_m$ is measured (or summed from Boothroyd-Dewhurst handling + insertion time tables, using a **$3\ \text{s}$ baseline** for an ideal easy-to-handle, easy-to-insert part), the **DFA Design Efficiency ($E_{\text{ma}}$)** is:

$$E_{\text{ma}} = \frac{3\ \text{s} \times N_{\min}}{t_m} \times 100\%$$

Manual handling penalties arise from **part asymmetry** ($\alpha + \beta$ total rotation angles needed to orient a part), **tangling or nesting** (open-ended helical springs, circlips), **flexibility** (loose rubber gaskets, wires), and **extreme size/weight**. Manual insertion penalties arise from **obstructed access or restricted vision**, **lack of self-locating chamfers**, **parts requiring holding down** while another fastener is driven, and **slow fastening processes** (threaded screws with separate washers and nuts take $8\text{ to }15\ \text{s}$, whereas integrated **snap-fits** take $2\text{ to }3\ \text{s}$) *(Boothroyd et al., Ch. 3)*.

![[d4b-1-dfma-poka-yoke-datum.png|560]]
*Figure 5. (a) DFMA redesign replacing 9 separate parts with 3 self-locating parts and an asymmetric poka-yoke pin (Worked Example 5); (b) chain vs. baseline datum dimensioning stack-up on a stepped shaft (Worked Example 6).*

### 4.3 Part consolidation, standardization and poka-yoke

DFMA teams drive $E_{\text{ma}}$ upward using four concrete design rules illustrated in Figure 5(a) *(Boothroyd et al., Ch. 2, 3; Kalpakjian & Schmid, Ch. 40)*:

1. Combine brackets, spacers, covers, and fasteners into single near-net-shape moldings, die castings, or sheet-metal stampings whenever the three $N_{\min}$ tests return NO (**part consolidation**).
2. Specify off-the-shelf hardware (standard ISO/Unified screw threads, common sheet gauges, Renard preferred sizes) and identical fastener heads across an entire machine so operators need one driver bit instead of four (**standardization**).
3. Add generous lead-in chamfers, tapered bosses, and snap-fits so every part drops straight down onto a horizontal datum without flipping the subassembly or holding parts manually (**self-locating z-axis assembly**).
4. Design physical geometry that makes incorrect assembly **impossible** rather than relying on operator vigilance (**poka-yoke**, or error-proofing). Standard poka-yoke techniques include asymmetric bolt hole spacing, offset locating pins/keys that block $180^\circ$ reversed installation, stepped shaft diameters that prevent backward bearing mounting, and deliberate symmetry so any orientation works.

> [!tip] Quick fact
> **Symmetry vs. deliberate asymmetry in DFA:** Either make a part **completely symmetric** (zero orientation time $\alpha = 0, \beta = 0$) or **exaggeratedly asymmetric** (obvious poka-yoke tab or offset pin). Near-symmetric parts (a plate with one slightly shifted hole) are the worst DFA trap because operators waste seconds inspecting orientation and still assemble them backward. *(Boothroyd et al., Ch. 3)*

### 4.4 Datum selection and tolerance stack-up

Every machined or assembled part requires an explicit **Datum Reference Frame** following the **3-2-1 locating principle** (primary datum plane contacts 3 non-collinear points removing 3 degrees of freedom, secondary plane contacts 2 points removing 2 DOFs, tertiary plane contacts 1 point removing the final 1 DOF) *(DeGarmo, Ch. 2; Kalpakjian & Schmid, Ch. 35)*.

Selecting where dimensions originate governs how manufacturing errors accumulate across features, as shown in Figure 5(b). Under **chain dimensioning**, dimensions step end-to-end ($A\to B$, $B\to C$, $C\to D$). Tight control holds between adjacent shoulders, but errors accumulate across every link in the chain. For $n$ independent dimensions with half-tolerances $\pm t_i$:
- **Worst-case stack-up** sums all limits ($T_{\text{wc}} = \sum_{i=1}^{n} t_i$), guaranteeing 100% interchangeability even when every link hits its extreme bound simultaneously.
- **Root-sum-square (RSS) statistical stack-up** combines variances ($T_{\text{rss}} = \sqrt{\sum_{i=1}^{n} t_i^2}$), assuming independent centered normal distributions with $t_i = 3\sigma_i$ to yield ~99.73% assembly conformance at wider, cheaper individual tolerances.

Under **baseline (datum) dimensioning**, all functional locations ($B, C, D$) are dimensioned directly from one functional **Datum $A$**. The critical overall span $AD$ carries only a single machining tolerance ($\pm t$), while any non-critical intermediate span ($BC$) absorbs the sum of two tolerances ($\pm 2t$).

> [!example] Worked Example 5. Boothroyd-Dewhurst DFA Efficiency Evaluation (Textbook Pattern, Boothroyd et al. Ch. 3)
> A pneumatic pressure-sensor housing currently consists of 9 parts: base housing (1), sensor module (1), rubber gasket (1), retaining clip (1), sheet-metal cover plate (1), and 4 M4 machine screws (4). Total manual assembly time is $t_m = 68\ \text{s}$.
>
> A DFMA redesign molds an integral elastomer seal groove and cantilever snap-fit arms into a plastic cover, integrates the sensor pocket and an asymmetric poka-yoke locating pin into the base, and eliminates the clip and 4 screws, leaving 3 parts (base, sensor, snap-fit cover) with total assembly time $t_m' = 19\ \text{s}$. At an assembly labor rate of $\text{USD } 36.00/\text{h}$ and annual volume $Q = 50{,}000\ \text{units/yr}$, compute: (a) $N_{\min}$, original $E_{\text{ma}}$, and redesigned $E_{\text{ma}}'$; and (b) annual assembly labor savings.
>
> **Basis.** Ideal manual part handling and insertion baseline $= 3\ \text{s}$ per minimum part; Boothroyd et al., Ch. 3.
>
> **Step 1. Apply the 3-Question Test for $N_{\min}$**
> - Base housing (1): base part (required).
> - Sensor module (1): different material / electronics (YES -> required).
> - Cover (1): required for field access/disassembly to replace sensor (YES -> required).
> - Gasket, clip, 4 screws (6 parts): sealing can be overmolded or grooved into cover; fastening can use integral snap-fits (NO to all 3 questions -> theoretically eliminable).
> $$N_{\min} = 3\ \text{parts}$$
>
> **Step 2. Compute Original and Redesigned DFA Design Efficiency**
> $$E_{\text{ma}} = \frac{3\ \text{s} \times N_{\min}}{t_m} \times 100\% = \frac{3 \times 3}{68} \times 100\% = 13.24\%$$
> $$E_{\text{ma}}' = \frac{3\ \text{s} \times N_{\min}}{t_m'} \times 100\% = \frac{3 \times 3}{19} \times 100\% = 47.37\%$$
>
> **Step 3. Compute Unit and Annual Assembly Labor Cost Savings**
> $$C_{\text{assy,orig}} = \left(\frac{68\ \text{s}}{3{,}600\ \text{s/h}}\right)(\text{USD } 36.00/\text{h}) = \text{USD } 0.6800/\text{unit}$$
> $$C_{\text{assy,new}} = \left(\frac{19\ \text{s}}{3{,}600\ \text{s/h}}\right)(\text{USD } 36.00/\text{h}) = \text{USD } 0.1900/\text{unit}$$
> $$\text{Annual Savings} = (0.6800 - 0.1900)(50{,}000) = \text{USD } 24{,}500.00/\text{yr}$$
>
> > [!success] Answer
> > (a) $N_{\min} = \mathbf{3\ \text{parts}}$; DFA efficiency rises from **$13.24\%$** to **$47.37\%$**; (b) direct assembly labor savings $= \mathbf{\text{USD } 24{,}500/\text{yr}}$ (before additional purchasing and molding savings).

> [!example] Worked Example 6. Chain vs. Baseline Datum Tolerance Stack-Up and $C_p$ Check (Original Board-Style Problem)
> A stepped shaft with faces $A, B, C, D$ (Figure 5b) requires an overall length $AD = 100.00 \pm 0.25\ \text{mm}$ to seat properly between two retaining rings. Standard CNC turning holds any single dimensioned cut to $\pm 0.12\ \text{mm}$ with a centered process standard deviation $\sigma = 0.035\ \text{mm}$.
>
> Compare: (a) **Chain dimensioning** ($AB = 30.00 \pm 0.12$, $BC = 40.00 \pm 0.12$, $CD = 30.00 \pm 0.12\ \text{mm}$) under worst-case and RSS stack-up; (b) **Baseline (Datum $A$) dimensioning** ($AB = 30.00 \pm 0.12$, $AC = 70.00 \pm 0.12$, $AD = 100.00 \pm 0.12\ \text{mm}$), finding worst-case tolerance on $AD$ and on intermediate span $BC$; and (c) the process capability index $C_p$ on the single baseline dimension $AD$.
>
> **Basis.** Independent tolerances; RSS assumes $t_i = 3\sigma_i$ normal distributions; Kalpakjian & Schmid, Ch. 35, 36.
>
> **Step 1. Evaluate Chain Dimensioning Stack-Up on $AD$**
> $$t_{\text{wc,chain}} = t_{AB} + t_{BC} + t_{CD} = 0.12 + 0.12 + 0.12 = \pm 0.360\ \text{mm} \quad (\text{exceeds } \pm 0.25\ \text{mm; FAILS worst-case})$$
> $$t_{\text{rss,chain}} = \sqrt{0.12^2 + 0.12^2 + 0.12^2} = \sqrt{3}(0.12) = \pm 0.208\ \text{mm} \quad (\text{passes statistically})$$
>
> **Step 2. Evaluate Baseline (Datum $A$) Dimensioning**
> $$t_{\text{wc,base}}(AD) = \pm 0.120\ \text{mm} \le \pm 0.25\ \text{mm} \quad (\text{PASSES worst-case directly})$$
> Because $BC = AC - AB$, subtracting two independent dimensions adds their tolerances:
> $$t_{\text{wc,base}}(BC) = t_{AC} + t_{AB} = 0.12 + 0.12 = \pm 0.240\ \text{mm}$$
>
> **Step 3. Compute Process Capability $C_p$ for Single-Cut Tolerance $\pm 0.12\ \text{mm}$**
> $$USL - LSL = 2(0.12\ \text{mm}) = 0.24\ \text{mm}$$
> $$C_p = \frac{USL - LSL}{6\sigma} = \frac{0.24\ \text{mm}}{6(0.035\ \text{mm})} = \frac{0.24}{0.21} = 1.143$$
> (Relative to the overall functional window $\pm 0.25\ \text{mm}$, $C_{p,\text{func}} = \frac{0.50}{0.21} = 2.381$.)
>
> > [!success] Answer
> > (a) Chain worst-case on $AD = \mathbf{\pm 0.360\ \text{mm}}$ (fails $\pm 0.25\ \text{mm}$); RSS $= \mathbf{\pm 0.208\ \text{mm}}$; (b) Baseline Datum $A$ worst-case on $AD = \mathbf{\pm 0.120\ \text{mm}}$ (passes), while non-critical span $BC$ widens to $\mathbf{\pm 0.240\ \text{mm}}$; (c) single-cut $C_p = \mathbf{1.14}$ (capable of holding $\pm 0.12$, though below $1.33$ if uncentered).

---

## 5. Self-checks

> [!question]- 1. A custom ship-propeller foundry produces 4 bronze propellers per year, each weighing 18 tons and requiring 6 weeks of hand molding, pouring, and grinding at one bay. Which production system and plant layout fit this operation?
> > [!success]- Answer
> > **Job-shop production** with a **fixed-position layout**. At $Q = 4\ \text{units/yr}$ and 18 tons per casting, moving the heavy workpiece between functional departments is impractical; workers, molding sand, cranes, and portable grinders move to the stationary mold/propeller.

> [!question]- 2. A plant manufactures modular centrifugal pumps. Impeller castings take 14 days, shaft machining takes 5 days, and final assembly/balancing/testing takes 3 days. Customers expect shipment within 4 days of placing an order. Which order fulfillment strategy minimizes finished-goods capital lockup while meeting delivery time?
> > [!success]- Answer
> > **Assemble-to-Order (ATO)** with the CODP placed between component fabrication and final assembly. Stocking machined shafts, casings, and trim-ready impellers leaves only the 3-day final assembly and test inside the 4-day customer delivery window, which avoids the higher holding cost of stocked finished pumps (MTS).

> [!question]- 3. Process 1 has fixed cost $C_{f1} = \text{USD } 600$ and variable cost $C_{v1} = \text{USD } 22/\text{unit}$. Process 2 has $C_{f2} = \text{USD } 5{,}400$ and $C_{v2} = \text{USD } 10/\text{unit}$. What is the break-even quantity $Q_{\text{BE}}$, and what happens to $Q_{\text{BE}}$ if the shop's hourly burden rate increases (raising $C_{v1}$ more than $C_{v2}$)?
> > [!success]- Answer
> > $Q_{\text{BE}} = (5{,}400 - 600)/(22 - 10) = 4{,}800 / 12 = \mathbf{400\ \text{units}}$. If a higher burden rate increases $C_{v1}$ (manual cycle time) more than $C_{v2}$ (faster automated cycle time), the denominator $C_{v1} - C_{v2}$ increases, **lowering $Q_{\text{BE}}$** and making Process 2 economical at smaller batch sizes.

> [!question]- 4. A CNC bore operation has specification limits $25.00 \pm 0.15\ \text{mm}$ ($LSL = 24.85$, $USL = 25.15\ \text{mm}$). Sample measurements give mean $\mu = 25.04\ \text{mm}$ and $\sigma = 0.04\ \text{mm}$. Compute $C_p$ and $C_{pk}$ and state what the gap between them means.
> > [!success]- Answer
> > $C_p = (25.15 - 24.85)/(6 \times 0.04) = 0.30 / 0.24 = \mathbf{1.250}$. $C_{pk} = \min\left(\frac{25.15 - 25.04}{3(0.04)},\ \frac{25.04 - 24.85}{3(0.04)}\right) = \min(0.917,\ 1.583) = \mathbf{0.917}$. Because $C_{pk} < 1.00$ while $C_p = 1.25$, the machine's scatter is capable of meeting tolerance, **but the tool offset is shifted $+0.04\ \text{mm}$ high** and will produce scrap near the upper limit until re-centered.

> [!question]- 5. Using the Boothroyd-Dewhurst three-question test, why does a plastic oil-seal lip pressed onto a rotating steel shaft qualify as a theoretically necessary part ($N_{\min}$), whereas an ordinary steel flat washer under a hex bolt does not?
> > [!success]- Answer
> > The oil seal must be an **elastomer (different material)** from the steel shaft and housing to flex and seal dynamically, which satisfies Question 2. A flat steel washer under a steel bolt does not move relative to the joint, requires no different material, and only compensates for an oversized clearance hole or soft surface; both issues are solved by using a flanged-head screw.

> [!question]- 6. On a drawing with 4 features aligned along one axis, why does switching from chain dimensioning to baseline (datum) dimensioning eliminate stack-up between each feature and Datum $A$, and what is the trade-off?
> > [!success]- Answer
> > Every feature is measured directly from Datum $A$ with one tolerance ($\pm t$), so errors do not accumulate along the chain toward Datum $A$. The trade-off is that the distance between any two non-datum features ($B$ and $C$) now equals the difference of two datum dimensions and carries a tolerance of $\pm 2t$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

In the MDSP question bank (`Manufacturing and Industrial Processes`), shop-floor process questions skew heavily toward definitions and process identification, while quantitative press-work and production economics problems test direct formula substitution and unit discipline. Each pattern below targets sub-3-minute execution.

### Pattern 0. Production system, layout and fulfillment matching

**Spot it:** Keywords such as *job shop*, *cellular*, *Group Technology*, *fixed-position*, *process layout*, *postponement*, *MTS/ATO/MTO/ETO*, *poka-yoke*.

| Trigger Phrase in Stem | Direct Answer |
|---|---|
| Very low volume, stationary heavy product (ship, turbine), tools move to work | **Fixed-position layout** |
| Machines grouped by function (all lathes together, all mills together); jumbled routing | **Process (functional) layout** |
| Part families grouped into U-shaped mixed-machine cells | **Cellular (Group Technology) layout** |
| High volume, sequence-ordered workstations along a conveyor/transfer line | **Product (line) layout** |
| Standard modular parts built to forecast; final configuration waits for order | **Assemble-to-Order (ATO) / Postponement** |
| Physical feature preventing wrong-way assembly (offset pin, asymmetric slot) | **Poka-yoke (error-proofing)** |

**3-Minute Steps:** (1) Check whether the question asks about *factory floor layout* (fixed/process/cellular/product) or *inventory decoupling point* (MTS/ATO/MTO/ETO). (2) Match the volume band ($<100$ job shop, $100\text{--}10{,}000$ batch/cellular, $>10{,}000$ mass/line).

**Traps & conventions:** Never confuse **process layout** (machines grouped by process type, e.g., milling department) with **product layout** (machines arranged for one product's sequence).

**Sanity check:** Higher variety always pushes toward job shop / process layout / MTO-ETO; higher volume always pushes toward product layout / MTS.

### Pattern 1. Batch lead time, production rate and WIP

**Spot it:** Givens include batch size $Q$, setup time $T_{su}$, operation time $T_o$, non-operation delay $T_{no}$, shifts/hours $H$, availability $A$, utilization $U$.

**3-Minute Steps:**
1. Sum station times carefully in **consistent units** (convert $\text{min}$ to $\text{h}$ by dividing by $60$): $MLT = \sum T_{su,i} + Q \sum T_{o,i} + \sum T_{no,i}$.
2. For single-station average time per piece: $T_p = T_{su}/Q + T_o$, then $R_p = 60 / T_{p,[\text{min}]}\ \text{parts/h}$.
3. Capacity and actual output: $PC = H R_p$; $R_{\text{actual}} = H A U R_p$.
4. WIP (Little's Law): $WIP = R_{\text{eff}} \cdot MLT$ (keep $R_{\text{eff}}$ and $MLT$ on the same shift-hour or calendar-hour clock).

**Traps & conventions:** Forgetting to multiply $T_o$ by $Q$ while keeping $T_{su}$ and $T_{no}$ *per batch*; mixing $\text{min/part}$ with $\text{h}$ inside $MLT$.

**Sanity check:** $T_p$ must always be slightly larger than $T_o$ (approaching $T_o$ as $Q$ grows large); actual output cannot exceed nominal capacity ($A \le 1, U \le 1$).

### Pattern 2. Break-Even Quantity and Unit Manufacturing Cost (with Scrap)

**Spot it:** Two or three processes with fixed tooling/setup costs $C_f$ and unit variable costs $C_v$; or batch cost with scrap rate $q$ and tool life $N_{\text{tool}}$.

**3-Minute Steps:**
1. Check $C_{f2} > C_{f1}$ and $C_{v1} > C_{v2}$, then compute $Q_{\text{BE}} = (C_{f2} - C_{f1}) / (C_{v1} - C_{v2})$.
2. For 3 processes ($A, B, C$), compute $Q_{AB}$ and $Q_{BC}$. If $Q_{AB} > Q_{BC}$, drop $B$ (dominated) and compute $Q_{AC}$.
3. For unit cost with scrap $q$: divide material, cycle run cost, and tool wear per gross part by $(1 - q)$; divide fixed setup cost $T_{su} C_o$ by good output $Q$.

**Traps & conventions:** Using raw operator wage instead of burdened machine-operator rate $C_o$; forgetting tool-change time $(T_t/60)C_o$ in tooling cost; multiplying by $(1+q)$ instead of dividing by $(1-q)$ for gross blanks ($4\%$ scrap gives $1/0.96 = 1.0417$, not $1.0400$).

**Sanity check:** $C_u(Q)$ must drop toward $C_v$ as $Q$ grows; at $Q = Q_{\text{BE}}$, verify $TC_1 = TC_2$.

### Pattern 3. Process capability ($C_p, C_{pk}$), DFA efficiency and tolerance stack-up

**Spot it:** Specification limits $USL/LSL$ with $\mu, \sigma$; part count $N_{\min}$ and manual assembly time $t_m$; chain vs. datum tolerances.

**3-Minute Steps:**
1. Capability: $C_p = (USL - LSL)/(6\sigma)$; $C_{pk} = \min[(USL - \mu)/(3\sigma),\ (\mu - LSL)/(3\sigma)]$.
2. DFA efficiency: count $N_{\min}$ using the 3 questions (motion, different material, disassembly/access); compute $E_{\text{ma}} = (3 N_{\min} / t_m) \times 100\%$.
3. Tolerance stack-up: worst-case adds half-tolerances ($T_{\text{wc}} = \sum t_i$); RSS takes square root of sum of squares ($T_{\text{rss}} = \sqrt{\sum t_i^2}$).

**Traps & conventions:** Using $6\sigma$ in the denominator of $C_{pk}$ instead of $3\sigma$ (one-sided distance from $\mu$); forgetting the $3\ \text{s}$ baseline constant in $E_{\text{ma}}$; summing tolerances linearly when RSS is asked.

**Sanity check:** Always $C_{pk} \le C_p$ and $T_{\text{rss}} < T_{\text{wc}}$ (for $n \ge 2$).

---

## Appendix A. Formula sheet

**Batch Production and Plant Capacity**

$$MLT = \sum_{i=1}^{n_o} \left(T_{su,i} + Q\, T_{o,i} + T_{no,i}\right) \qquad T_p = \frac{T_{su}}{Q} + T_o \qquad R_p = \frac{1}{T_p}$$

$$A = \frac{MTBF - MTTR}{MTBF} \qquad PC_{\text{nominal}} = H\, R_p \qquad R_{\text{actual}} = H\, A\, U\, R_p \qquad WIP = R_{\text{eff}} \cdot MLT$$

$Q$ batch size (parts); $T_{su,i}, T_{no,i}$ setup and non-operation time per batch (h); $T_{o,i}$ operation time (h/part); $H$ scheduled hours (h/wk); $A$ availability; $U$ utilization.

**Manufacturing Cost, Scrap, and Break-Even Analysis**

$$TC(Q) = C_f + C_v\, Q \qquad C_u(Q) = \frac{C_f}{Q} + C_v \qquad Q_{\text{BE}} = \frac{C_{f2} - C_{f1}}{C_{v1} - C_{v2}}$$

$$Q_0 = \frac{Q}{1 - q} \qquad C_u = \frac{C_f}{Q} + \frac{1}{1 - q}\left[C_m + \left(\frac{T_c}{60}\right) C_o + \frac{C_{\text{edge}} + (T_t / 60) C_o}{N_{\text{tool}}}\right]$$

$C_f$ fixed cost (USD); $C_v$ variable cost (USD/unit); $q$ scrap fraction; $C_m$ gross material cost (USD/blank); $T_c, T_t$ cycle and tool-change times (min); $C_o$ burdened rate (USD/h); $N_{\text{tool}}$ parts/edge.

**Process Capability, DFA Efficiency, and Tolerance Stack-Up**

$$C_p = \frac{USL - LSL}{6\sigma} \qquad C_{pk} = \min\left(\frac{USL - \mu}{3\sigma},\ \frac{\mu - LSL}{3\sigma}\right)$$

$$E_{\text{ma}} = \frac{3\ \text{s} \times N_{\min}}{t_m} \times 100\% \qquad T_{\text{wc}} = \sum_{i=1}^{n} t_i \qquad T_{\text{rss}} = \sqrt{\sum_{i=1}^{n} t_i^2}$$

$USL, LSL$ upper/lower spec limits; $\mu, \sigma$ process mean and standard deviation; $N_{\min}$ theoretical minimum parts; $t_m$ manual assembly time (s); $t_i$ half-tolerance of link $i$.

---

## Appendix B. Board traps

1. **Process layout vs. product layout:** Process layout groups identical machine types (all lathes in one bay) for high-variety batch work; product layout orders dissimilar machines along a conveyor for high-volume single products.
2. **MTS vs. ATO inventory location:** MTS stocks finished goods ready to ship; ATO stocks standard components/subassemblies and postpones final assembly until an order arrives.
3. **Batch vs. flow-line $MLT$:** In a sequential batch shop, each part waits for the entire batch of $Q$ parts at each station ($Q T_{o,i}$), whereas a flow line transfers one unit every cycle time $T_c$.
4. **Setup time amortization:** Setup cost $T_{su} C_o$ is fixed *per batch*, so per-part setup cost falls as $1/Q$; it does not stay constant when $Q$ doubles.
5. **Scrap factor direction:** Producing $Q$ good parts at scrap rate $q$ requires $Q / (1 - q)$ gross starts, **not** $Q(1 + q)$.
6. **Tool-change downtime inside tooling cost:** Dividing insert cost $C_{\text{edge}}$ by tool life $N_{\text{tool}}$ omits the burdened machine downtime $(T_t/60)C_o$ lost while indexing the insert.
7. **Dominated third process:** Never assume every listed process owns an optimal volume window. Always verify $Q_{AB} < Q_{BC}$; otherwise Process $B$ is never cheapest at any quantity.
8. **Tolerance cost slope:** Halving a tolerance from $\pm 0.05\ \text{mm}$ to $\pm 0.025\ \text{mm}$ does not double machining cost; crossing into grinding/honing multiplies cost nonlinearly.
9. **$C_p$ vs. $C_{pk}$ confusion:** A machine with $C_p = 1.50$ still produces defective parts if its mean $\mu$ is shifted off-center so $C_{pk} < 1.00$. Note also $C_p$ uses $6\sigma$, whereas each one-sided term in $C_{pk}$ uses $3\sigma$.
10. **Boothroyd-Dewhurst $N_{\min}$ false positives:** Fasteners (screws, nuts, washers, clips) and loose gaskets rarely pass the three $N_{\min}$ tests; keep only parts that move, require distinct materials, or enable assembly/disassembly.
11. **Baseline $3\ \text{s}$ in $E_{\text{ma}}$:** The numerator of Boothroyd-Dewhurst design efficiency uses $3\ \text{s} \times N_{\min}$ (not $3 \times N_{\text{actual}}$); adding unnecessary parts cannot artificially raise efficiency.
12. **Baseline dimensioning trade-off:** Switching from chain to datum dimensioning removes stack-up relative to Datum $A$, but pushes $\pm 2t$ stack-up onto pairs of non-datum features ($BC$).

---

## Appendix C. Source index

No textbook PDFs for this course are stored on disk; every textbook reference below is cited by chapter only and printed page numbers were not checked.

| Source | Chapters Used | Sections Fed | Notes |
|---|---|---|---|
| **Groover, *Fundamentals of Modern Manufacturing*** | Ch. 1 (Introduction & Overview) | Sections 1.1–1.4, 3.1 | Volume-variety classes, processing vs. assembly, four layouts |
| **Groover, *Fundamentals of Modern Manufacturing*** | Ch. 39 (Manufacturing Systems) | Sections 1.3–1.5, 2.1–2.2 | Batch $MLT$, $T_p$, $R_p$, $PC$, availability, utilization, Little's Law, CODP |
| **Groover, *Fundamentals of Modern Manufacturing*** | Ch. 40 (Manufacturing Planning & Economics) | Sections 3.3–3.4, Worked Ex. 4 | Unit cost buildup, scrap adjustment, tool cost, break-even analysis |
| **Kalpakjian & Schmid, *Manufacturing Engineering and Technology*** | Ch. 1, 35, 36, 40 | Sections 1.4, 3.1–3.2, 4.1 | Tolerance/$R_a$ capability bands, cost escalation curve, $C_p/C_{pk}$, DFMA cost lock-in |
| **DeGarmo (Black & Kohser), *Materials and Processes in Manufacturing*** | Ch. 1, 2 | Sections 1.3, 3.1, 3.4, 4.4 | Continuous production, 3-2-1 datum locating, 3-process break-even |
| **Boothroyd, Dewhurst & Knight, *Product Design for Manufacture and Assembly*** | Ch. 1–3 | Sections 4.1–4.3, Worked Ex. 5 | 70% design cost commitment, 3-question $N_{\min}$ test, $E_{\text{ma}}$, poka-yoke |
