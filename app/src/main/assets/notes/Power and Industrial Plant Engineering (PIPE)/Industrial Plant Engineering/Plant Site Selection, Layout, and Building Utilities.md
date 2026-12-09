---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Industrial Plant Engineering
topic: "Plant utilities & water systems"
subtopic:
  - "Plant utilities"
  - "Water supply & consumption"
  - "Water sources & treatment"
  - "Sewage & waste"
concepts:
  - Plant site selection factors; weighted factor-rating, cost-volume breakeven, center of gravity
  - Plant layout types; process, product, cellular, fixed-position
  - Flow process charts and ASME process symbols
  - Systematic Layout Planning (SLP); from-to travel charts and Muther's REL chart
  - Equipment clearances, aisle widths, overhead crane hook approach, and tube-pulling access
  - PSME Code boiler room, machine foundation, workroom, and vertical transport clearances
  - Building water utilities; aquifers, wet pits, screened water intakes, and hydropneumatic tanks
  - Industrial ventilation, drainage, and wastewater treatment basics
sources:
  - "Heizer & Render, Operations Management, Ch. 8 (Location Strategies) and Ch. 9 (Layout Strategies)"
  - "Groover, Fundamentals of Modern Manufacturing, Ch. 39 (Manufacturing Systems)"
  - "Muther, Systematic Layout Planning (SLP), REL and Flow Analysis"
  - "Capote & Mandawe, Industrial Plant Engineering Reviewer, Dictionary & Water/Fire Utilities"
  - "Philippine Society of Mechanical Engineers (PSME) Code & PME Code Reviewer (PME CODE PIPE)"
  - "IPE Elements & Reviewers (1427-1522, Elements.xlsx, listahan.xlsx)"
status: unread
board-subject: PIPE
tags:
  - Plant-utilities-and-water-systems
  - Plant-utilities
  - Water-supply-and-consumption
  - Water-sources-and-treatment
  - Sewage-and-waste
semester: 4th Year - 2nd Semester
needs:
  - "[[Managing Engineering Operations and Innovation]]"
  - "[[Production Systems and Process Selection]]"
---

# Plant Site Selection, Layout, and Building Utilities

> [!abstract] Overview
> - **Section 1 (Site selection):** physical and economic location drivers (utilities, logistics, zoning, environmental permits, labor, raw materials), plus weighted factor-rating, cost-volume crossover, and center-of-gravity scoring.
> - **Section 2 (Plant layout types):** physical-first descriptions, utility distribution geometry, and trade-offs across process, product, cellular, and fixed-position layouts.
> - **Section 3 (Flowcharts and SLP):** operation and flow process charts (ASME symbols), from-to travel charts with rectilinear load-distance minimization, and Muther's activity relationship (REL) chart.
> - **Section 4 (Clearances and maintenance access):** tube-bundle pulling space, overhead crane hook approach and headroom, forklift aisle widths, and Philippine Mechanical Engineering (PSME) Code room and equipment clearances.
> - **Section 5 (Building utilities and screened water intakes):** aquifers, wells, drawdown, coarse trash racks, traveling water screens, concrete wet pits, hydropneumatic tanks, drain strainers, and wastewater treatment basics.
> - **Worked examples:** five quantitative problems covering factor-rating site selection, travel-chart layout comparison, bay clearance and crane sizing, screened intake sizing, and hydropneumatic tank sizing, all checked in Python.

**Sources.** Facility location, layout classification, and Systematic Layout Planning follow Heizer and Render, *Operations Management* (Ch. 8 and Ch. 9), Groover, *Fundamentals of Modern Manufacturing* (Ch. 39), and Richard Muther, *Systematic Layout Planning* (cited by chapter/method since full PDFs are not on disk). Philippine industrial utilities, water sources, wastewater, and statutory building clearances come from Capote and Mandawe, *Industrial Plant Engineering Reviewer* (pp. VI-6, VII-1 to VII-64), *PME CODE PIPE* (slides 1 to 118), *IPE Reviewers 1427 to 1522* (slides 66 to 71), *IPE Elements* (rows 85 to 1368), and *Listahan* (rows 1492 to 2220).

**How to read this pack.** Sections 1 through 3 move from site choice outside the plant fence down to departmental arrangement on the factory floor. Sections 4 and 5 cover the physical dimensions, clearances, water intakes, and building utility rules tested on the Philippine ME board exam. Quantitative examples sit directly inside the sections that teach their formulas.

**Assumed background.** Basic operations layout and breakeven economics from [[Managing Engineering Operations and Innovation]]; production volume-variety classifications from [[Production Systems and Process Selection]]; concrete foundation sizing from [[Machine Foundations]]; and plant piping conventions from [[Piping Systems]].

---

## 1. Site selection factors and quantitative screening

Choosing a plant site commits a factory or utility station to twenty to forty years of freight ton-kilometers, electrical feeder capacity, raw water quality, and environmental compliance before any foundation is poured. Unlike a machine tool that can be unbolted and moved across a bay, a poorly sited plant pays a permanent penalty on every unit of fuel, water, and finished product crossing its gate.

### 1.1 Physical and regulatory site drivers

Industrial engineers screen candidate plots across six interacting factors *(Heizer & Render, Ch. 8; Capote & Mandawe, Ch. 8)*:

1. **Utilities and energy infrastructure:** Reliable three-phase grid voltage, transformer capacity, process water volume and hardness, fuel delivery (pipeline, bunker barge, or tanker truck access), and compressed-air or district steam tie-ins. Power-intensive plants (ice plants, steel mills, air separation units) weigh utility reliability and tariff rates highest.
2. **Logistics and transportation:** Proximity to seaports, rail spurs, and all-weather highways sized for gross vehicle axle loads. **Weight-losing processes** (ore smelting, cane sugar milling, lumber, cement clinkering) locate near raw-material sources because shipping waste rock or moisture is expensive; **weight-gaining or fragile-product processes** (beverage bottling, industrial gas cylinders, bakery, ice plants) locate near customer markets because adding water or bulk increases outbound freight cost.
3. **Zoning, geotechnical bearing, and flood elevation:** Land must carry industrial zoning clearance, adequate soil bearing capacity (verified by geotechnical boring), and elevation above 50-year or 100-year flood levels. Soft alluvial soils force deep pile foundations for heavy compressors and boilers ([[Machine Foundations]]).
4. **Environmental and statutory compliance:** Buffer distances to residential zones, prevailing wind direction for stack plumes and odors, receiving-water classification, and permits under Philippine environmental statutes: the Environmental Compliance Certificate (ECC), Philippine Clean Air Act (RA 8749), Philippine Clean Water Act (RA 9275), and Ecological Solid Waste Management Act (RA 9003) *(Capote & Mandawe, pp. VIII-1 to VIII-33)*.
5. **Labor availability and technical skill:** Local supply of machinists, licensed plant mechanics (CPM), boiler tenders, and registered mechanical engineers (RME), plus prevailing wage rates and commute access.
6. **Raw materials and by-product disposal:** Continuous bulk feedstock supply (limestone quarries for cement, cane fields for sugar mills) and a nearby outlet for slag, fly ash, or treated effluent.

> [!tip] Quick fact
> Weight-losing industries locate near **raw materials** (mining, sugar milling, clinker production); weight-gaining, perishable, or bulky-assembly industries locate near **markets** (soft-drink bottling, ice plants, corrugated boxes). *(Heizer & Render, Ch. 8)*

### 1.2 Quantitative screening methods

Three deterministic methods narrow candidate sites on board exams and feasibility studies *(Heizer & Render, Ch. 8; [[Managing Engineering Operations and Innovation]])*:

1. For the **weighted factor-rating method**, assign normalized weights $w_i$ ($\sum w_i = 1$) to each qualitative and quantitative criterion, score each site $R_{ij}$ on a common scale (such as 0 to 100 or 1 to 10), and select the site with the highest composite score:
$$S_j = \sum_{i=1}^{m} w_i R_{ij}$$
2. Under **locational cost-volume (breakeven) analysis**, express annual total cost at site $j$ as fixed annual cost $F_j$ (land lease, taxes, building depreciation) plus unit variable cost $v_j$ (power, water, freight, labor) times annual output $Q$:
$$TC_j = F_j + v_j Q$$
The crossover volume between sites $A$ and $B$ is:
$$Q^*_{AB} = \frac{F_B - F_A}{v_A - v_B}$$
3. With the **center-of-gravity method**, minimize outbound and inbound shipping cost by locating a distribution hub or plant at the load-weighted centroid of its suppliers and markets:
$$\bar{x} = \frac{\sum_{i} d_{ix} Q_i}{\sum_{i} Q_i}, \qquad \bar{y} = \frac{\sum_{i} d_{iy} Q_i}{\sum_{i} Q_i}$$
where $(d_{ix}, d_{iy})$ are map coordinates and $Q_i$ is the shipping volume or freight weight for destination $i$.

![[ipe-layout-01-site-cost-crossover.png|760]]
*Figure 1. (a) Locational cost-volume crossover curves showing cheapest site bands by annual volume; (b) Weighted factor-rating score breakdown for Worked Example 1. Computed from the equations of Section 1.2.*

> [!tip] Quick fact
> In cost-volume site comparison, a site with **higher fixed cost** only wins above its crossover volume $Q^*$, and only if its **unit variable cost $v$ is strictly lower** than the competing site. *(Heizer & Render, Ch. 8)*

> [!example] Worked Example 1. Weighted factor-rating site selection
> An industrial beverage bottler is evaluating three candidate plant sites: Site A (Batangas), Site B (Laguna), and Site C (Subic). Site ratings on a 0 to 100 scale and factor weights are listed below. Compute each site's weighted score and identify the preferred location. *(Method of Heizer & Render, Ch. 8)*
>
> | Factor | Weight $w_i$ | Site A | Site B | Site C |
> |---|---|---|---|---|
> | Utilities & Water Supply | 0.30 | 85 | 75 | 90 |
> | Logistics & Port Access | 0.25 | 70 | 92 | 78 |
> | Zoning & Flood Safety | 0.20 | 80 | 65 | 88 |
> | Skilled Labor Pool | 0.15 | 75 | 85 | 70 |
> | Effluent & Land Cost | 0.10 | 90 | 60 | 72 |
>
> **Basis.** $\sum w_i = 0.30 + 0.25 + 0.20 + 0.15 + 0.10 = 1.00$; linear weighted sum $S_j = \sum w_i R_{ij}$.
>
> **Step 1. Compute Site A score**
>
> $S_A = (0.30)(85) + (0.25)(70) + (0.20)(80) + (0.15)(75) + (0.10)(90)$
>
> $S_A = 25.50 + 17.50 + 16.00 + 11.25 + 9.00 = 79.25$
>
> **Step 2. Compute Site B score**
>
> $S_B = (0.30)(75) + (0.25)(92) + (0.20)(65) + (0.15)(85) + (0.10)(60)$
>
> $S_B = 22.50 + 23.00 + 13.00 + 12.75 + 6.00 = 77.25$
>
> **Step 3. Compute Site C score**
>
> $S_C = (0.30)(90) + (0.25)(78) + (0.20)(88) + (0.15)(70) + (0.10)(72)$
>
> $S_C = 27.00 + 19.50 + 17.60 + 10.50 + 7.20 = 81.80$
>
> > [!success] Answer
> > **Site C (Subic)** wins with a weighted score of **81.80** (ahead of Site A at 79.25 and Site B at 77.25).

---

## 2. Plant layout types and physical arrangement

Once the site is chosen, plant layout sets the physical floor arrangement of machines, workbenches, utility drops, storage racks, and material-handling aisles. A machine on a shop floor cannot operate in isolation: it sits inside a building bay connected to electrical feeders, compressed-air headers, chilled or cooling water loops, exhaust ducts, and crane runways. Choosing the wrong layout locks in excessive forklift traffic, congested work-in-process (WIP) pallets, and tangled utility piping *(Groover, Ch. 39; Heizer & Render, Ch. 9)*.

![[ipe-layout-02-four-plant-layouts.png|760]]
*Figure 2. Physical floor arrangement, material paths, and utility distribution spines for the four basic plant layouts. Drawn after Groover, Ch. 39 and Heizer & Render, Ch. 9.*

### 2.1 Four basic layout architectures

1. **Process (functional) layout:** Machines performing similar operations are grouped into dedicated departments (a lathe bay, a milling bay, a welding bay, a heat-treat bay). Workpieces travel on pallets or carts between departments along varied routes dictated by each job's routing sheet. Because any machine in a bay may run a different part next week, plant utilities (compressed air, 480 V busways, coolant returns) must be distributed as an **overhead grid** with drop stations across the entire floor. One machine breakdown rarely stops the plant because jobs reroute to an adjacent machine, at the cost of long travel distances and large WIP queues.
2. **Product (flow-line) layout:** Workstations are arranged strictly in the sequence of operations required by one standardized product, linked by belt conveyors, roller tracks, or transfer bars. Utilities run along a **linear spine** directly behind or above the line and feed fixed drops at each station. Material handling is mechanized and WIP stays low, yet a single stalled station stops the entire line unless buffer storage is placed between stages.
3. **Cellular (Group Technology) layout:** Dissimilar machines needed to complete a **part family** (parts sharing similar geometry or processing steps) are grouped into a compact U-shaped or L-shaped cell. One or two cross-trained operators walk inside the U and pass parts from station to station without forklift trips. Cells recover near-flow-line speed at medium batch volumes without locking the entire factory into a single product.
4. **Fixed-position layout:** The product is too massive, heavy, or fragile to move (a utility steam boiler drum, ship hull, hydro turbine scroll case, or commercial airframe). The workpiece stays anchored on heavy floor plates or cribbing while cranes, portable welders, compressed-air hoses, inspection crews, and subassemblies come to it. Clear floor staging zones and overhead bridge-crane coverage govern productivity.

> [!info] Group Technology (GT)
> **Group Technology** is a manufacturing philosophy that identifies and exploits similarities in part design or manufacturing routing, grouping parts into **part families** so each family can be produced inside a dedicated **manufacturing cell** *(Groover, Ch. 39)*.

### 2.2 Engineering trade-offs across layout types

| Criterion | Process (Functional) | Product (Flow-Line) | Cellular (GT) | Fixed-Position |
|---|---|---|---|---|
| **Volume / variety fit** | Low-to-medium volume, high variety | High volume, low variety | Medium volume, moderate variety | Very low volume (project), massive size |
| **Material handling** | Forklifts, pallet jacks; jumbled paths | Dedicated conveyors, chutes, transfer lines | Manual handoff or short chute inside U-cell | Overhead EOT cranes, jib cranes, rigging |
| **Utility distribution** | Full-floor overhead grid with multiple drops | Linear utility spine along conveyor | Compact manifold & busbar loop per cell | Perimeter drops + portable hoses/cables |
| **WIP inventory & lead time** | High WIP; long queue and move times | Minimal WIP; short, predictable cycle time | Low WIP; short intra-cell lead time | Low unit count; high staging footprint |
| **Breakdown vulnerability** | Low (alternate machines in same bay) | High (bottleneck halts downstream line) | Moderate (parallel cell or cross-training) | Low (trades work in parallel zones) |
| **Typical industrial plants** | Job machine shops, custom fabrication, repair | Bottling, automotive assembly, cement packing | Pump housings, valve bodies, CNC shafts | Boiler erection, shipbuilding, large turbines |

*(Groover, Ch. 39; Heizer & Render, Ch. 9; [[Production Systems and Process Selection]])*

> [!tip] Quick fact
> In a traditional **process layout**, workpieces typically spend **90 % to 95 %** of total shop time moving or waiting in queues and only **5 % to 10 %** actually undergoing processing. Eliminating cross-bay travel is the primary goal of cellular conversion and Systematic Layout Planning. *(Groover, Ch. 39)*

---

## 3. Flowcharts and Systematic Layout Planning (SLP)

Before drawing walls or pouring equipment pads, the plant engineer documents every step a material takes and measures how strongly departments pull on one another. Without flow quantification, layouts get drawn by guesswork and end up crossing heavy forklift lanes through quiet inspection rooms or placing noisy punch presses beside metrology labs.

### 3.1 Operation and flow process charts

> [!info] Operation process chart vs. flow process chart
> An **operation process chart** records only the productive **operations** and **inspections** along an assembly sequence and maps where components enter subassemblies. A **flow process chart** tracks a single material, part, or worker through **all five ASME activity classes** and adds **transportation**, **delay**, and **storage** with exact distances and times *(Groover, Ch. 39; standard industrial engineering practice)*.

| Symbol | Activity | Engineering meaning | Eliminated or reduced by |
|---|---|---|---|
| $\bigcirc$ | **Operation** | Intentional change in physical/chemical form or assembly | Tooling improvement, combined cuts |
| $\Rightarrow$ | **Transportation** | Movement of material or worker from one place to another | Adjacent layout, conveyors, cells |
| $\Box$ | **Inspection** | Verification of quantity, dimension, or quality | In-process gauging, poka-yoke |
| $D$ | **Delay** | Unplanned waiting in a queue or before a machine | Line balancing, batch reduction |
| $\nabla$ | **Storage** | Controlled retention in a warehouse or stockroom | JIT delivery, point-of-use staging |

### 3.2 From-to travel charts and load-distance scoring

For process-oriented shops with multiple product routings, flow intensity between departments $i$ and $j$ is assembled into a **from-to (travel) matrix** $W_{ij}$ (measured in pallet trips/day, tons/day, or container loads/week). When departments are placed at coordinates $(x_i, y_i)$ along orthogonal aisles, travel follows **rectilinear (Manhattan) distance**:
$$d_{ij} = |x_i - x_j| + |y_i - y_j|$$
(Use Euclidean distance $\sqrt{(x_i-x_j)^2 + (y_i-y_j)^2}$ only for straight-line overhead crane or diagonal conveyor runs.)

The total material-handling effort of a candidate block plan is the **load-distance ($LD$) score**:
$$LD = \sum_{i} \sum_{j} W_{ij}\, d_{ij}$$
The layout engineer swaps high-flow department pairs into adjacent bays (cutting $d_{ij}$) until $LD$ reaches a practical minimum while respecting structural columns, utilities, and safety separations.

### 3.3 Muther's Systematic Layout Planning (SLP) and REL chart

Quantitative tonnage alone misses non-flow reasons for keeping two rooms together or apart: an oily heat-treat quench tank needs separation from clean final assembly even if parts flow between them, whereas a boiler house and condensate return header belong close together for piping economy. **Richard Muther's Systematic Layout Planning (SLP)** combines flow data with qualitative constraints via five P-Q-R-S-T inputs (**Product**, **Quantity**, **Routing**, **Supporting services**, **Time**) and encodes pairwise closeness in an **Activity Relationship (REL) chart** *(Muther, SLP; Heizer & Render, Ch. 9)*.

| Rating | Closeness level | Layout action |
|---|---|---|
| **A** | **A**bsolutely necessary | Place directly adjacent (shared wall or zero-aisle transfer) |
| **E** | **E**specially important | Place adjacent or across a single main aisle |
| **I** | **I**mportant | Keep within short walking/forklift reach |
| **O** | **O**rdinary closeness | Place wherever floor space permits |
| **U** | **U**nimportant | No proximity preference |
| **X** | Undesirable | Keep strictly separated (noise, vibration, heat, fumes, fire hazard) |

> [!tip] Quick fact
> Muther's vowel sequence **A-E-I-O-U-X** ranks closeness from **A**bsolutely necessary down to **U**nimportant, with **X** flagging **separation** (for example, boiler/heat-treat fumes away from clean assembly or precision metrology). *(Muther, SLP)*

![[ipe-layout-03-slp-rel-and-travel.png|760]]
*Figure 3. (a) Muther's REL (activity relationship) chart with reason codes; (b) Block-layout comparison for Worked Example 2 showing how U-flow adjacency removes diagonal 22 m trips.*

> [!example] Worked Example 2. From-to travel chart and load-distance evaluation
> A metalworking plant has four equal-area departments, Receiving ($R$), Machining ($M$), Assembly ($A$), and Shipping ($S$), occupying four bays arranged on a $2 \times 2$ grid with center-to-center pitches of $12\ \text{m}$ horizontally and $10\ \text{m}$ vertically. Daily forklift trips $W_{ij}$ between departments are given below. Compare Layout 1 ($R=\text{NW}, A=\text{NE}, S=\text{SW}, M=\text{SE}$) against Layout 2 ($R=\text{NW}, M=\text{NE}, A=\text{SE}, S=\text{SW}$) using rectilinear distances. *(Method of Heizer & Render, Ch. 9)*
>
> | From / To | $R$ | $M$ | $A$ | $S$ |
> |---|---|---|---|---|
> | **$R$** | — | 35 | 10 | 0 |
> | **$M$** | 0 | — | 45 | 5 |
> | **$A$** | 0 | 10 | — | 40 |
> | **$S$** | 0 | 0 | 0 | — |
>
> **Basis.** Orthogonal aisle travel gives rectilinear distance $d_{ij} = |x_i - x_j| + |y_i - y_j|$: horizontal adjacent bays $= 12\ \text{m}$, vertical adjacent bays $= 10\ \text{m}$, diagonal bays $= 12 + 10 = 22\ \text{m}$.
>
> **Step 1. Evaluate Layout 1 ($R\text{ NW}, A\text{ NE}, S\text{ SW}, M\text{ SE}$)**
>
> - $R \to M$ (NW to SE, diagonal): $d = 22\ \text{m}$, $LD = 35 \times 22\ \text{m} = 770\ \text{trip-m/day}$
> - $R \to A$ (NW to NE, horizontal): $d = 12\ \text{m}$, $LD = 10 \times 12\ \text{m} = 120\ \text{trip-m/day}$
> - $M \to A$ (SE to NE, vertical): $d = 10\ \text{m}$, $LD = 45 \times 10\ \text{m} = 450\ \text{trip-m/day}$
> - $M \to S$ (SE to SW, horizontal): $d = 12\ \text{m}$, $LD = 5 \times 12\ \text{m} = 60\ \text{trip-m/day}$
> - $A \to M$ (NE to SE, vertical): $d = 10\ \text{m}$, $LD = 10 \times 10\ \text{m} = 100\ \text{trip-m/day}$
> - $A \to S$ (NE to SW, diagonal): $d = 22\ \text{m}$, $LD = 40 \times 22\ \text{m} = 880\ \text{trip-m/day}$
>
> $LD_1 = 770 + 120 + 450 + 60 + 100 + 880 = 2{,}380\ \text{trip-m/day}$
>
> **Step 2. Evaluate Layout 2 ($R\text{ NW}, M\text{ NE}, A\text{ SE}, S\text{ SW}$)**
>
> - $R \to M$ (NW to NE, horizontal): $d = 12\ \text{m}$, $LD = 35 \times 12\ \text{m} = 420\ \text{trip-m/day}$
> - $R \to A$ (NW to SE, diagonal): $d = 22\ \text{m}$, $LD = 10 \times 22\ \text{m} = 220\ \text{trip-m/day}$
> - $M \to A$ (NE to SE, vertical): $d = 10\ \text{m}$, $LD = 45 \times 10\ \text{m} = 450\ \text{trip-m/day}$
> - $M \to S$ (NE to SW, diagonal): $d = 22\ \text{m}$, $LD = 5 \times 22\ \text{m} = 110\ \text{trip-m/day}$
> - $A \to M$ (SE to NE, vertical): $d = 10\ \text{m}$, $LD = 10 \times 10\ \text{m} = 100\ \text{trip-m/day}$
> - $A \to S$ (SE to SW, horizontal): $d = 12\ \text{m}$, $LD = 40 \times 12\ \text{m} = 480\ \text{trip-m/day}$
>
> $LD_2 = 420 + 220 + 450 + 110 + 100 + 480 = 1{,}780\ \text{trip-m/day}$
>
> **Step 3. Savings**
>
> $\Delta LD = 2{,}380 - 1{,}780 = 600\ \text{trip-m/day}$
>
> $\% \text{ reduction} = \dfrac{600}{2{,}380} \times 100\% = 25.21\%$
>
> > [!success] Answer
> > **Layout 2 (U-flow)** wins with **$1{,}780\ \text{trip-m/day}$** and reduces daily forklift travel by **$600\ \text{trip-m/day}$ ($25.2\%$)**.

---

## 4. Equipment clearances, maintenance access, and PSME Code rules

A block plan that fits machines inside a room footprint without maintenance envelopes fails during commissioning. Shell-and-tube heat exchangers need room to slide out their tube bundles, overhead traveling cranes cannot hook loads flush against runway walls, and Philippine mechanical inspectors enforce strict statutory clearances inside boiler rooms, machinery rooms, and workrooms before issuing a Permit to Operate.

### 4.1 Maintenance envelopes, crane hook approach, and aisles

Every major equipment bay requires four physical clearance checks:

1. **Tube-pulling / bundle-pulling clearance:** A horizontal shell-and-tube heat exchanger, steam condenser, or fire-tube boiler requires unobstructed axial space in front of its channel cover (or fire-tube cleanout door) at least equal to the **tube length plus a working margin**:
$$L_{\text{pull}} = L_{\text{tube}} + c_{\text{buf}}$$
where $c_{\text{buf}} \approx 0.6\text{ to }1.0\ \text{m}$ lets riggers attach a crane sling or bundle extractor. On tight sites, engineers align the exchanger axis with a forklift aisle or place a removable roll-up door in the exterior wall so the bundle pulls outdoors.
2. **Overhead traveling crane (EOT) hook approach and headroom:** An EOT crane rides on two elevated runway rails spanning bay width $W_{\text{bay}}$. Because the trolley wheels, end-truck bumpers, and drum occupy physical width, the crane hook stops short of each runway wall by the **hook approach** $c_{\text{hook}}$ (typically $0.7\text{ to }1.2\ \text{m}$ on the hoist side and $0.8\text{ to }1.5\ \text{m}$ on the drive/cab side). The usable hook-coverage span is therefore:
$$W_{\text{eff}} = W_{\text{bay}} - c_{\text{hook,L}} - c_{\text{hook,R}} = W_{\text{bay}} - 2 c_{\text{hook}} \quad (\text{symmetric})$$
Vertically, the required clear truss/ceiling height $H_{\text{truss}}$ equals the sum of equipment height, lifted-load clearance, rigging sling height, hoist/trolley headroom, and bridge girder depth:
$$H_{\text{truss}} = h_{\text{equip}} + h_{\text{lift\_clr}} + h_{\text{sling}} + h_{\text{hoist}} + h_{\text{girder}}$$
3. **Aisle widths:**
   Pedestrian and personnel walkways require $0.9\text{ to }1.2\ \text{m}$ ($3\text{ to }4\ \text{ft}$) clear of columns and pipe racks. One-way pallet jacks or narrow-aisle stackers require $1.8\text{ to }2.4\ \text{m}$, while two-way counterbalanced forklift aisles require $3.5\text{ to }4.2\ \text{m}$ (typically twice the load width plus $0.9\text{ to }1.2\ \text{m}$ passing margin, or turning radius plus load length plus clearance for right-angle stacking).
4. **Machine foundation isolation and bedplate margin:** Reciprocating engines, compressors, and pumps sit on concrete blocks sized $3\text{ to }5\times$ machine weight with a $150\text{ to }300\ \text{mm}$ ($6\text{ to }12\ \text{in}$) top-face margin around the bedplate and a **$25\ \text{mm}$ isolation gap** separating the foundation from surrounding floor slabs or building footings *(Listahan R2218; [[Machine Foundations]])*.

![[ipe-layout-04-clearances-crane-tubes.png|760]]
*Figure 4. (a) Plan view of Worked Example 3 showing tube-pulling zones overlapping a 3.6 m forklift aisle and EOT crane hook coverage; (b) Elevation stack of bridge girder, hoist headroom, hook lift, and PSME Code boiler ceiling clearance.*

### 4.2 Philippine Mechanical Engineering (PSME) Code clearance rules

The board tests statutory Philippine clearances directly as multiple-choice and design-check items *(PME CODE PIPE; IPE Elements; Listahan)*:

| Facility / Equipment | PSME Code / Philippine Requirement | Source |
|---|---|---|
| **Boiler room exit doors** | At least **2 separate exit doors** | *PME CODE PIPE, slide 15* |
| **Boiler-to-wall clearance** | No part of the boiler closer than **1.0 m** from any wall | *PME CODE PIPE, slide 16* |
| **Boiler in non-fire-resistive building** | Located outside the building at least **3.0 m** from the outside wall | *PME CODE PIPE, slide 17* |
| **Boiler top-to-ceiling height** | Minimum **2,130 mm** between top of boiler proper and ceiling | *IPE Elements R1228; PME CODE PIPE, slide 97* |
| **Boiler valve stem-to-ceiling (single)** | Minimum **915 mm** ($36\ \text{in}$) from highest valve stem to ceiling | *PME CODE PIPE, slide 98* |
| **Unobstructed passageways around boiler** | Minimum **36 in** ($914\ \text{mm}$) around all sides[^boiler-aisle] | *PME CODE PIPE, slide 46* |
| **Workrooms (machine / maintenance shop)** | Minimum floor-to-ceiling height **3,000 mm** | *IPE Elements R1091; PME CODE PIPE, slide 112* |
| **Refrigeration machinery room walking space** | Unobstructed width $\ge \mathbf{3\ ft}$ ($0.91\ \text{m}$), height $\ge \mathbf{6\ ft\ 8\ in}$ ($2.03\ \text{m}$) | *PME CODE PIPE, slides 52–53* |
| **Refrigerant pipe over open passageway** | Minimum **2.2 m** above floor (unless against ceiling with AHJ approval) | *IPE Elements R85* |
| **Roof equipment guards & setbacks** | Guard/rail setback $\ge \mathbf{6\ ft}$ from roof edge; guard height $\ge \mathbf{42\ in}$ | *PME CODE PIPE, slides 3–4* |
| **Machine foundation isolation & bolt sleeves** | **25 mm** perimeter isolation gap; sleeve ID $\ge \mathbf{3\,d_{\text{bolt}}}$, length $\ge \mathbf{18\,d_{\text{bolt}}}$ | *Listahan R2218, R2220–2221; PME CODE PIPE, slides 117–118* |
| **Elevators ($\ge 4$ serving same zone)** | Located in **not less than 2 hoistways**; maximum **4 elevators** per hoistway | *PME CODE PIPE, slides 10–11* |
| **Escalator geometry & speed** | Angle $\le \mathbf{30^\circ}$ from horizontal; width **560 mm to 1.20 m**; rated speed $\le \mathbf{38\ m/min}$ | *PME CODE PIPE, slides 12–14* |

> [!tip] Quick fact
> Memorize the three headline PSME Code vertical clearances: **3,000 mm** floor-to-ceiling for industrial workrooms, **2,130 mm** from top of boiler proper to ceiling, and **2.2 m** above floor for refrigerant piping crossing a passageway. *(IPE Elements R85, R1091, R1228)*

> [!example] Worked Example 3. Equipment bay sizing, tube-pulling clearance, and crane headroom
> A utility bay ($W_{\text{bay}} = 14.0\ \text{m}$ wide) houses two parallel shell-and-tube heat exchangers ($\text{shell length } L_s = 4.80\ \text{m}$, $\text{tube bundle length } L_{\text{tube}} = 4.20\ \text{m}$) facing a $3.60\ \text{m}$ two-way forklift aisle, plus a $2.40\ \text{m}$ tall boiler skid. Rear wall clearance is $c_{\text{rear}} = 1.00\ \text{m}$, and the tube-pulling buffer beyond the tube bundle is $c_{\text{buf}} = 0.60\ \text{m}$ (shared with the aisle zone). The overhead crane has symmetric hook approach $c_{\text{hook}} = 0.90\ \text{m}$, bridge girder depth $h_{\text{girder}} = 0.80\ \text{m}$, hoist/trolley headroom $h_{\text{hoist}} = 1.40\ \text{m}$, rigging sling height $h_{\text{sling}} = 1.10\ \text{m}$, and required lift clearance $h_{\text{lift\_clr}} = 0.50\ \text{m}$ over the $2.40\ \text{m}$ boiler skid. Find: (a) required bay depth $D_{\text{bay}}$ and floor area $A_{\text{bay}}$, (b) effective crane hook coverage width $W_{\text{eff}}$, and (c) minimum truss height $H_{\text{truss}}$, verifying PSME Code boiler-ceiling clearance.
>
> **Basis.** Axial bay depth sums rear wall clearance, shell length, and full tube-pulling envelope; PSME Code requires $\ge 1.0\ \text{m}$ wall clearance and $\ge 2.13\ \text{m}$ ($2{,}130\ \text{mm}$) from boiler top to ceiling.
>
> **Step 1. Tube-pulling envelope, bay depth, and floor area**
>
> $L_{\text{pull}} = L_{\text{tube}} + c_{\text{buf}} = 4.20\ \text{m} + 0.60\ \text{m} = 4.80\ \text{m}$ (accommodates the $3.60\ \text{m}$ two-way aisle plus $1.20\ \text{m}$ front buffer)
>
> $D_{\text{bay}} = c_{\text{rear}} + L_s + L_{\text{pull}} = 1.00\ \text{m} + 4.80\ \text{m} + 4.80\ \text{m} = 10.60\ \text{m}$
>
> $A_{\text{bay}} = W_{\text{bay}} \times D_{\text{bay}} = (14.0\ \text{m})(10.60\ \text{m}) = 148.4\ \text{m}^2$
>
> **Step 2. Effective EOT crane hook coverage**
>
> $W_{\text{eff}} = W_{\text{bay}} - 2 c_{\text{hook}} = 14.0\ \text{m} - 2(0.90\ \text{m}) = 12.20\ \text{m}$
>
> **Step 3. Minimum truss height and PSME Code check**
>
> $H_{\text{truss}} = h_{\text{equip}} + h_{\text{lift\_clr}} + h_{\text{sling}} + h_{\text{hoist}} + h_{\text{girder}}$
>
> $H_{\text{truss}} = 2.40\ \text{m} + 0.50\ \text{m} + 1.10\ \text{m} + 1.40\ \text{m} + 0.80\ \text{m} = 6.20\ \text{m}$
>
> $\text{Max hook height} = H_{\text{truss}} - h_{\text{girder}} - h_{\text{hoist}} = 6.20 - 0.80 - 1.40 = 4.00\ \text{m}$
>
> $\text{Boiler-to-ceiling clearance} = 6.20\ \text{m} - 2.40\ \text{m} = 3.80\ \text{m} > 2.13\ \text{m}$ (PSME Code satisfied)
>
> > [!success] Answer
> > **(a)** $D_{\text{bay}} = \mathbf{10.60\ \text{m}}$, $A_{\text{bay}} = \mathbf{148.4\ \text{m}^2}$; **(b)** $W_{\text{eff}} = \mathbf{12.20\ \text{m}}$; **(c)** $H_{\text{truss}} = \mathbf{6.20\ \text{m}}$ (satisfies the $2.13\ \text{m}$ PSME boiler-to-ceiling rule).

---

## 5. Building utilities, water sources, and screened water intakes

Industrial plants depend on continuous raw and treated water for condenser cooling, boiler makeup, process washing, potable sanitation, and fire protection. Where a plant draws directly from a river, lake, pond, or aquifer, the intake structure and building distribution tanks bridge civil hydraulics and mechanical pumping.

### 5.1 Groundwater sources and well terms

> [!info] Aquifer, groundwater, and well water
> - **Aquifer:** an underground geological formation (sand, gravel, or fractured rock) containing sufficient saturated permeable material to yield significant quantities of water *(IPE Reviewers 1427–1522, slide 66; IPE Elements R814, R895)*.
> - **Specific yield:** the volume of water that drains freely from a saturated aquifer under gravity per unit volume of aquifer *(IPE Elements R144)*.
> - **Groundwater (well water):** water drawn from a well driven into a water-bearing subsurface stratum (aquifer) *(IPE Reviewers 1427–1522, slide 68)*.[^ground-well]
> - **Static water level (SWL)** vs. **Pumping water level (PWL):** SWL is the vertical distance from ground or pump centerline to the water surface when the pump is off; PWL (or operating water level) is the lowered level during steady pumping; **Drawdown ($DD$)** is the difference $DD = \text{PWL} - \text{SWL}$ *(IPE Reviewers 1427–1522, slides 69–71; Day 6 IPE, p. 8)*.

### 5.2 Screened surface water intakes and wet pits

When drawing water from an open river, pond, or lake, placing a pump suction pipe straight into open water invites two failures: floating logs or plastic smash the impeller, and fine silt or fish wedge into condenser tubes. Engineers therefore interpose a two-stage screening intake feeding a concrete sump called a **wet pit**.

> [!info] Wet pit and trash rack
> - **Wet pit:** a timber, concrete, or masonry enclosure having a **screened inlet**, kept partially filled with water by an open body of water such as a pond, lake, or stream *(IPE Reviewers 1427–1522, slide 67; IPE Elements R815)*.
> - **Trash rack:** a coarse grid or screen composed of parallel steel bars installed at an intake to catch floating debris (leaves, branches, logs) before water enters a penstock or fine screen *(IPE Elements R1368)*.

![[ipe-layout-05-screened-intake-wet-pit.png|760]]
*Figure 5. Cross-section of a screened surface water intake feeding a concrete wet pit and vertical turbine pump. Drawn after the definitions in IPE Reviewers 1427–1522, slide 67 and IPE Elements R815, R1368.*

In sequence from river to pump bell (Figure 5):
1. Water enters through an inclined **coarse trash rack** (bar spacing $25\text{ to }100\ \text{mm}$) that sheds logs and heavy branches.
2. Water passes a fine **traveling water screen** (vertical wire-mesh panels on endless chains, typical mesh opening $3\text{ to }10\ \text{mm}$). As debris collects on the upstream face, differential water head rises; a level switch rotates the screen upward past high-pressure wash sprays that flush debris into a disposal trough.
3. Clean water enters the quiet **wet pit** where vertical turbine pump suction bells sit at adequate submergence below low-water level to prevent surface air-entraining vortices.

For hydraulic sizing of a screened intake carrying volumetric flow $Q$:
$$A_{\text{gross}} = \frac{Q}{v_a}, \qquad A_{\text{net}} = A_{\text{gross}}\,\varepsilon_{\text{open}}\,(1 - f_{\text{clog}}), \qquad v_{\text{thru}} = \frac{Q}{A_{\text{net}}}$$
where $v_a$ is the design **approach velocity** based on gross submerged area (typically $0.15\text{ to }0.30\ \text{m/s}$ to limit debris impingement and aquatic entrainment), $\varepsilon_{\text{open}}$ is the screen's clean open-area fraction (typically $0.60\text{ to }0.75$ for traveling mesh), $f_{\text{clog}}$ is the design clogging/blinding allowance (typically $0.15\text{ to }0.30$), and $v_{\text{thru}}$ is the actual velocity through the open mesh slots (kept $\le 0.60\ \text{m/s}$). Given low-water submerged height $d_{\text{sub}}$, the required gross screen width is $B = A_{\text{gross}} / d_{\text{sub}}$.

> [!example] Worked Example 4. Screened water intake and wet pit sizing
> An industrial plant draws $Q = 1.80\ \text{m}^3/\text{s}$ of raw river water into a concrete wet pit through a traveling water screen having clean open-area fraction $\varepsilon_{\text{open}} = 0.72$. The low-water submerged screen height is $d_{\text{sub}} = 2.40\ \text{m}$. Size the screen width $B$ for a design approach velocity $v_a = 0.25\ \text{m/s}$, and check the through-screen velocity $v_{\text{thru}}$ when $f_{\text{clog}} = 20\%$ of the screen is blinded by leaves. *(Standard plant hydraulics application)*
>
> **Basis.** Continuity $Q = A v$; approach velocity uses gross submerged area $A_{\text{gross}} = B\,d_{\text{sub}}$, whereas through-screen velocity uses net unobstructed area $A_{\text{net}} = A_{\text{gross}}\varepsilon_{\text{open}}(1 - f_{\text{clog}})$.
>
> **Step 1. Gross submerged screen area and width**
>
> $A_{\text{gross}} = \dfrac{Q}{v_a} = \dfrac{1.80\ \text{m}^3/\text{s}}{0.25\ \text{m/s}} = 7.20\ \text{m}^2$
>
> $B = \dfrac{A_{\text{gross}}}{d_{\text{sub}}} = \dfrac{7.20\ \text{m}^2}{2.40\ \text{m}} = 3.00\ \text{m}$ (built as two $1.50\ \text{m}$ screen bays so one can be isolated for maintenance)
>
> **Step 2. Net open area and through-screen velocity at 20 % clogging**
>
> $A_{\text{net}} = (7.20\ \text{m}^2)(0.72)(1 - 0.20) = 4.147\ \text{m}^2$
>
> $v_{\text{thru}} = \dfrac{Q}{A_{\text{net}}} = \dfrac{1.80\ \text{m}^3/\text{s}}{4.147\ \text{m}^2} = 0.434\ \text{m/s} \le 0.60\ \text{m/s}$ (acceptable)
>
> > [!success] Answer
> > Gross screen area **$7.20\ \text{m}^2$**, total screen width **$3.00\ \text{m}$** (two $1.50\ \text{m}$ bays), and clogged through-screen velocity **$0.434\ \text{m/s}$**.

### 5.3 Building water supply, drainage, and wastewater utilities

Inside plant buildings, mechanical utility systems follow four recurring board principles:

1. **Hydropneumatic pressure tanks (booster systems):** A sealed pressure vessel holds an air cushion above water so booster pumps do not short-cycle on every small draw. By isothermal Boyle's law ($P_1 V_1 = P_2 V_2$ with **absolute pressures** $P = P_g + P_{\text{atm}}$):
   - For a **bladder / precharged tank** precharged to cut-in pressure $P_1$:
     $$V_{\text{tank}} = \frac{V_w\,P_2}{P_2 - P_1}$$
   - For a **conventional unprecharged tank** initially full of atmospheric air at $P_0$:
     $$V_{\text{tank}} = \frac{V_w\,P_1 P_2}{P_0\,(P_2 - P_1)}$$
   where $V_w$ is the usable water drawdown volume between pump cut-in ($P_1$) and cut-out ($P_2$). Under the **PSME Code**, a building pneumatic tank and its piping must be designed for **twice ($2\times$) the maximum total dynamic pressure (TDP)** required *(PME CODE PIPE, slide 31)*.
2. **Floor and roof drain strainers:** To ratproof building drainage, strainer plates on drain inlets must have **no opening greater than $\frac{1}{2}\ \text{in}$ ($12.7\ \text{mm}$)** in the least dimension *(PME CODE PIPE, slide 5)*.
3. **Condensate and steam line strainers:** Steam-line Y-strainers are installed **on their sides** (screen basket horizontal) rather than pointing straight down, preventing condensate pooling and water hammer inside the strainer pocket *(IPE Elements R1150)*.
4. **Industrial sewage and effluent treatment:** Most bacteria breaking down organic matter in sewage are **saprophytic** *(IPE Elements R1284)*; **lime** ($\text{Ca(OH)}_2$ or $\text{CaO}$) is the standard chemical used to speed sedimentation of sewage *(IPE Elements R1283)*; **microscreening** removes suspended algae from stabilization-pond effluents *(IPE Elements R128)*; and chlorination doses typically span **$0\text{ to }25\ \text{ppm}$** depending on effluent demand. Boiler feedwater hardness is held near **$0\text{ to }10\ \text{ppm}$** with boiler-water alkalinity around **pH 10 to 11** *(IPE Elements R1221)*.

> [!tip] Quick fact
> Under the **PSME Code**, a building hydropneumatic pressure tank is designed for **twice ($2\times$) the maximum total dynamic pressure** required, and drain inlet strainer plates must have no opening larger than **$\frac{1}{2}\ \text{in}$ ($12.7\ \text{mm}$)** in least dimension. *(PME CODE PIPE, slides 5 and 31)*

> [!example] Worked Example 5. Building hydropneumatic tank sizing and PSME design pressure
> A plant office and utility booster system operates between a cut-in gauge pressure of $280\ \text{kPa}$ and a cut-out gauge pressure of $420\ \text{kPa}$ (maximum total dynamic pressure $\text{TDP} = 420\ \text{kPa}$ gauge; $P_{\text{atm}} = 101.325\ \text{kPa}$). Each pump cycle requires a usable water drawdown of $V_w = 450\ \text{L}$. Find: (a) the required volume of a precharged diaphragm tank, (b) the volume if an unprecharged conventional tank is used instead, and (c) the required PSME Code design pressure of the vessel. *(Standard hydropneumatic Boyle's law model + PME CODE PIPE, slide 31)*
>
> **Basis.** Isothermal gas compression $PV = \text{const}$ using absolute pressures; PSME Code design pressure $= 2 \times \text{TDP}_{\max}$.
>
> **Step 1. Convert cut-in and cut-out pressures to absolute kPa**
>
> $P_1 = 280\ \text{kPa} + 101.325\ \text{kPa} = 381.325\ \text{kPa}$
>
> $P_2 = 420\ \text{kPa} + 101.325\ \text{kPa} = 521.325\ \text{kPa}$
>
> **Step 2. Precharged bladder tank volume**
>
> $V_{\text{tank,pre}} = \dfrac{V_w\,P_2}{P_2 - P_1} = \dfrac{(450\ \text{L})(521.325\ \text{kPa})}{521.325\ \text{kPa} - 381.325\ \text{kPa}} = \dfrac{234{,}596.25}{140} = 1{,}675.7\ \text{L}\ (1.68\ \text{m}^3)$
>
> **Step 3. Unprecharged conventional tank volume ($P_0 = 101.325\ \text{kPa}$)**
>
> $V_{\text{tank,unpre}} = \dfrac{V_w\,P_1 P_2}{P_0\,(P_2 - P_1)} = \dfrac{(450\ \text{L})(381.325)(521.325)}{(101.325)(140)} = \dfrac{89{,}457{,}253}{14{,}185.5} = 6{,}306.3\ \text{L}\ (6.31\ \text{m}^3)$
>
> **Step 4. PSME Code vessel design pressure**
>
> $P_{\text{design}} = 2 \times \text{TDP}_{\max} = 2 \times 420\ \text{kPa} = 840\ \text{kPa}\ \text{gauge}$
>
> > [!success] Answer
> > **(a)** **$1{,}676\ \text{L}$** ($1.68\ \text{m}^3$) precharged; **(b)** **$6{,}306\ \text{L}$** ($6.31\ \text{m}^3$) unprecharged; **(c)** **$840\ \text{kPa}$ gauge** design pressure. Notice how precharging cuts tank size by nearly fourfold.

---

## 6. Self-checks

> [!question]- 1. Why do sugar mills and cement clinker plants locate near raw-material sources, whereas soft-drink bottling plants locate near consumer markets?
> > [!success]- Answer
> > Sugar milling and cement clinkerization are **weight-losing** processes (removing bagasse moisture or driving off $\text{CO}_2$ and water from raw limestone), so shipping raw cane or wet stone costs far more per ton of finished product than shipping final sugar or cement. Beverage bottling is **weight-gaining** (adding purified municipal water and heavy glass/PET containers to concentrated syrup), so shipping finished bottles is far costlier than shipping syrup concentrate to a market-side plant.

> [!question]- 2. When evaluating a factory layout that uses an overhead bridge crane rather than floor forklifts, should the load-distance model use rectilinear or Euclidean distance?
> > [!success]- Answer
> > Forklifts and pallet jacks follow orthogonal aisles, so they require **rectilinear (Manhattan) distance** $d_{ij} = |x_i - x_j| + |y_i - y_j|$. Overhead bridge cranes, jib cranes, and straight pneumatic or belt conveyors can travel directly over equipment diagonally (if bridge and trolley travel simultaneously), which approaches **Euclidean distance** $\sqrt{(x_i - x_j)^2 + (y_i - y_j)^2}$.

> [!question]- 3. In Muther's REL chart, two departments exchange moderate material flow yet carry an `X` rating. Give an industrial plant example and explain how the layout resolves the conflict.
> > [!success]- Answer
> > A boiler house or heat-treat furnace room feeding steam or hardened parts to a precision clean-assembly or metrology room carries an **`X` (Undesirable)** rating because of heat, exhaust fumes, vibration, and fire risk. The layout separates them across a fire wall or outdoor courtyard and bridges the material transfer with an insulated steam header or an enclosed pass-through airlock.

> [!question]- 4. A bay is $12.0\ \text{m}$ wide and served by an EOT crane with a $1.0\ \text{m}$ hook approach on each runway wall. Can the crane lift a $1.2\ \text{m}$ wide pump skid directly out of a corner $0.5\ \text{m}$ from the wall?
> > [!success]- Answer
> > No. Effective hook coverage is $W_{\text{eff}} = 12.0 - 2(1.0) = 10.0\ \text{m}$. That leaves a $1.0\ \text{m}$ dead zone along each wall where the hook cannot center directly over the load. Lifting from $0.5\ \text{m}$ off the wall would cause dangerous side-pulling on the hoist rope; the skid must sit farther inward or be skated into the hook zone.

> [!question]- 5. Why must a steam-line Y-strainer be installed horizontally on its side rather than with its screen pocket pointing straight down?
> > [!success]- Answer
> > Pointing the strainer pocket downward traps condensed water in the lower body, causing corrosion and violent **water hammer** slugs when high-velocity steam sweeps past. Turning the strainer on its side keeps the screen flush with the pipe bottom so condensate drains cleanly through the line while dirt still collects in the basket *(IPE Elements R1150)*.

> [!question]- 6. Why does an unprecharged hydropneumatic tank need nearly four times the volume of a bladder tank precharged to the cut-in pressure $P_1$?
> > [!success]- Answer
> > An unprecharged tank starts filled with air at atmospheric pressure ($101.325\ \text{kPa}$), so most of its volume gets compressed and flooded just to reach the cut-in pressure $P_1$. A bladder tank precharged to $P_1$ keeps $100\%$ of its shell filled with air at the start of the pumping cycle, giving a usable water fraction of $(P_2 - P_1)/P_2$ instead of $P_0(P_2 - P_1)/(P_1 P_2)$.

> [!question]- 7. How do a coarse trash rack and a fine traveling water screen divide the protection job in a wet-pit intake?
> > [!success]- Answer
> > The **trash rack** uses widely spaced steel bars to intercept heavy floating logs, branches, and tires before they strike moving parts. Downstream, the **traveling water screen** uses fine wire mesh with automated spray-wash cleaning to capture leaves, weeds, and small aquatic debris while maintaining low approach velocity ($\le 0.25\text{ m/s}$) ahead of the pump suction bell.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Site Selection (Factor Rating, Cost-Volume Crossover, Center of Gravity)**
- **Spot it:** candidate sites with "weights" and "ratings", or "fixed cost" + "variable cost per unit", or $(x, y)$ coordinates + shipping loads.
- **3-Minute Steps:**
  1. Factor rating: verify $\sum w_i = 1$ (if weights do not sum to 1, divide by $\sum w_i$), then sum $w_i R_{ij}$ per site; highest wins.
  2. Cost-volume: $Q^*_{AB} = (F_B - F_A)/(v_A - v_B)$; evaluate $TC = F + vQ$ at the target $Q$ to confirm the cheapest site.
  3. Center of gravity: $\bar{x} = \sum x_i Q_i / \sum Q_i$, $\bar{y} = \sum y_i Q_i / \sum Q_i$.
- **Traps & conventions:** mixing monthly vs. annual fixed costs; forgetting to normalize weights if given as points (e.g., 1 to 5) instead of fractions.
- **Sanity check:** weighted score must sit between the lowest and highest raw ratings given to that site.

**Pattern 2. From-To Travel Chart and Load-Distance Layout Evaluation**
- **Spot it:** "from-to matrix", "trips per day", "rectilinear distance", "minimize material-handling cost".
- **3-Minute Steps:**
  1. Write the $(x, y)$ center of each bay on the grid.
  2. Compute $d_{ij} = |x_i - x_j| + |y_i - y_j|$ for every nonzero $W_{ij}$ entry (check both directions $i \to j$ and $j \to i$!).
  3. Sum $LD = \sum W_{ij} d_{ij}$ for each candidate layout; lower $LD$ wins.
- **Traps & conventions:** missing the lower triangle ($j \to i$ return or rework trips); using Euclidean distance when orthogonal aisles are specified.
- **Sanity check:** swapping the highest-flow pair into adjacent slots must strictly lower $LD$.

**Pattern 3. Equipment Bay, Clearances, and PSME Code Limits**
- **Spot it:** "tube bundle length", "hook approach", "effective crane span", "boiler room clearance", "work room height", "isolation gap".
- **3-Minute Steps:**
  1. Bay depth: $D_{\text{bay}} = c_{\text{rear}} + L_{\text{shell}} + (L_{\text{tube}} + c_{\text{buf}})$.
  2. Effective crane span: $W_{\text{eff}} = W_{\text{bay}} - 2 c_{\text{hook}}$.
  3. Truss height: sum equipment height + lift clearance + sling + hoist headroom + girder depth; verify PSME boiler-to-ceiling $\ge 2{,}130\ \text{mm}$.
- **Traps & conventions:** subtracting $c_{\text{hook}}$ once instead of twice; forgetting that a $3.6\ \text{m}$ forklift aisle can double as part of the tube-pulling envelope only if explicitly allowed.
- **Sanity check:** $W_{\text{eff}} < W_{\text{bay}}$, and $D_{\text{bay}}$ exceeds twice the shell length when full tube pulling is dedicated.

**Pattern 4. Screened Water Intake and Hydropneumatic Tank Sizing**
- **Spot it:** "wet pit", "traveling screen", "approach velocity", "clogging", "hydropneumatic / pneumatic tank", "cut-in / cut-out pressure", "total dynamic pressure".
- **3-Minute Steps:**
  1. Intake: $A_{\text{gross}} = Q / v_a$; $B = A_{\text{gross}} / d_{\text{sub}}$; $v_{\text{thru}} = Q / [A_{\text{gross}}\,\varepsilon_{\text{open}}\,(1 - f_{\text{clog}})]$.
  2. Hydropneumatic tank: convert gauge pressures to **absolute** ($+101.325\ \text{kPa}$ or $+14.7\ \text{psi}$). Precharged: $V_{\text{tank}} = V_w P_2 / (P_2 - P_1)$. Unprecharged: $V_{\text{tank}} = V_w P_1 P_2 / [P_0(P_2 - P_1)]$.
  3. PSME Code tank design pressure: $P_{\text{design}} = 2 \times \text{TDP}_{\max}$.
- **Traps & conventions:** plugging **gauge** pressures into Boyle's law; forgetting the clogging factor $(1 - f_{\text{clog}})$ when checking through-screen velocity.
- **Sanity check:** $v_{\text{thru}} > v_a$ always (open-area ratio $< 1$), and an unprecharged tank is roughly $P_1 / P_0 \approx 3\text{ to }5$ times larger than a precharged tank.

---

## Appendix A. Formula sheet

| Quantity | Formula | Symbols & Units |
|---|---|---|
| Weighted site score | $S_j = \sum_{i} w_i R_{ij}$ | $w_i$ weight ($\sum w_i = 1$), $R_{ij}$ rating |
| Total annual site cost | $TC_j = F_j + v_j Q$ | $F_j$ fixed cost/yr, $v_j$ unit variable cost, $Q$ units/yr |
| Site cost crossover | $Q^*_{AB} = \dfrac{F_B - F_A}{v_A - v_B}$ | $Q^*$ breakeven volume (units/yr) |
| Center of gravity | $\bar{x} = \dfrac{\sum d_{ix} Q_i}{\sum Q_i},\ \bar{y} = \dfrac{\sum d_{iy} Q_i}{\sum Q_i}$ | $d_{ix}, d_{iy}$ coordinates, $Q_i$ shipment load |
| Rectilinear distance | $d_{ij} = |x_i - x_j| + |y_i - y_j|$ | $d_{ij}$ orthogonal travel distance (m) |
| Load-distance score | $LD = \sum_{i} \sum_{j} W_{ij}\, d_{ij}$ | $W_{ij}$ flow intensity (trips/day or t/day) |
| Tube-pulling bay depth | $D_{\text{bay}} = c_{\text{rear}} + L_{\text{shell}} + (L_{\text{tube}} + c_{\text{buf}})$ | lengths in m |
| Effective EOT crane span | $W_{\text{eff}} = W_{\text{bay}} - c_{\text{hook,L}} - c_{\text{hook,R}}$ | $c_{\text{hook}}$ hook approach per wall (m) |
| Screened intake area & width | $A_{\text{gross}} = \dfrac{Q}{v_a},\quad B = \dfrac{A_{\text{gross}}}{d_{\text{sub}}}$ | $Q$ ($\text{m}^3/\text{s}$), $v_a$ ($\text{m/s}$), $d_{\text{sub}}$ (m) |
| Clogged through-screen velocity | $v_{\text{thru}} = \dfrac{Q}{A_{\text{gross}}\,\varepsilon_{\text{open}}\,(1 - f_{\text{clog}})}$ | $\varepsilon_{\text{open}}$ open-area ratio, $f_{\text{clog}}$ blinded fraction |
| Well drawdown | $DD = \text{PWL} - \text{SWL}$ | PWL, SWL depth (m or ft) |
| Hydropneumatic tank (precharged) | $V_{\text{tank}} = \dfrac{V_w\,P_2}{P_2 - P_1}$ | $P_1, P_2$ **absolute** cut-in/cut-out pressures |
| Hydropneumatic tank (unprecharged) | $V_{\text{tank}} = \dfrac{V_w\,P_1 P_2}{P_0\,(P_2 - P_1)}$ | $P_0$ atmospheric pressure (**absolute**) |
| PSME pneumatic tank design pressure | $P_{\text{design}} = 2\,\text{TDP}_{\max}$ | $\text{TDP}_{\max}$ max total dynamic pressure (kPa or psi) |

---

## Appendix B. Board traps

1. **Gauge vs. absolute pressure in Boyle's law:** Using gauge pressures $P_{1g}, P_{2g}$ in $V_{\text{tank}} = V_w P_2/(P_2 - P_1)$ understates tank size by $P_{\text{atm}}/(P_2 - P_1)$ (over $700\ \text{L}$ error in Worked Example 5). Always add $101.325\ \text{kPa}$ ($14.7\ \text{psi}$).
2. **Precharged vs. unprecharged hydropneumatic tank:** Board problems sometimes omit the word "precharged"; check whether the stem says "initially full of air at atmospheric pressure" (which requires the $P_1 P_2 / P_0$ formula).
3. **Double hook approach subtraction:** Subtract **both** left and right hook approaches from bay width ($W_{\text{eff}} = W_{\text{bay}} - 2c_{\text{hook}}$); subtracting a single hook approach leaves one wall zone uncounted.
4. **PSME Code boiler vs. workroom ceiling height:** $2{,}130\ \text{mm}$ is from the **top of the boiler proper** to the ceiling; $915\ \text{mm}$ is from the **highest valve stem** on a single boiler installation; $3{,}000\ \text{mm}$ is **floor-to-ceiling** height for commercial/industrial workrooms.
5. **Boiler passageway width split:** *PME CODE PIPE* (slide 46) lists $24\ \text{in}$ among options, whereas standard PSME Code reviewer compilations cite **$36\ \text{in}$ ($914\ \text{mm}$)** unobstructed passageways around all sides of a boiler; check local edition wording carefully.[^boiler-aisle]
6. **Groundwater vs. well water vs. aquifer:** In *IPE Reviewers 1427–1522* (slides 66–68), **Aquifer** is the permeable rock/sand formation, whereas **Ground water** is keyed for "water available from a well driven into water-bearing subsurface strata" (`Listahan R1495`), even though modern hydrology uses "well water" for pumped groundwater.[^ground-well]
7. **Wet pit vs. dry pit:** A **wet pit** holds water directly inside a concrete/masonry enclosure through a **screened inlet** from a river/pond; a dry pit houses centrifugal pumps in air next to a separate suction well.
8. **Approach velocity vs. through-screen velocity:** Approach velocity $v_a$ divides $Q$ by **gross** submerged area ($B \times d_{\text{sub}}$); through-screen velocity divides $Q$ by **net** open, unclogged area and is always higher.
9. **From-to matrix return flows:** Do not ignore entries below the main diagonal ($j \to i$ rework or scrap return trips) when computing total $LD$.
10. **Rectilinear vs. Euclidean distance:** Unless the problem specifies a straight-line crane or diagonal conveyor, floor layouts use rectilinear distance $|x_i - x_j| + |y_i - y_j|$.
11. **Machine foundation isolation gap vs. bedplate clearance:** $25\ \text{mm}$ is the **perimeter isolation gap** between the concrete foundation and surrounding building floor slab/footings; $150\text{ to }300\ \text{mm}$ ($6\text{ to }12\ \text{in}$) is the **top-face clearance** between bedplate edge and concrete block edge.
12. **Drain inlet strainers:** Maximum least-dimension opening on building drain strainer plates is **$\frac{1}{2}\ \text{in}$ ($12.7\ \text{mm}$)** for ratproofing, not $1\ \text{in}$ or $\frac{1}{4}\ \text{in}$.

---

## Appendix C. Source index

| Source | Pages / Slides / Rows | Pack section |
|---|---|---|
| Heizer & Render, *Operations Management* | Ch. 8 (Location Strategies: factors, factor rating, cost-volume, center of gravity) | 1.1, 1.2, WE 1 |
| Heizer & Render, *Operations Management* | Ch. 9 (Layout Strategies: types, travel charts, load-distance) | 2.1, 2.2, 3.2, WE 2 |
| Groover, *Fundamentals of Modern Manufacturing* | Ch. 39 (Manufacturing systems, GT cells, 90–95% queue/move time, process charts) | 2.1, 2.2, 3.1 |
| Muther, *Systematic Layout Planning (SLP)* | P-Q-R-S-T inputs, REL chart A-E-I-O-U-X codes, reason codes | 3.3 |
| *PME CODE PIPE* (Philippine Mechanical Code Reviewer) | Slides 3–4 (roof guards), 5 (drain strainers), 10–14 (elevators/escalators), 15–17, 46, 97–98 (boiler room), 31 (pneumatic tank), 52–53 (machinery room), 112 (workroom), 117–118 (foundation isolation & sleeves) | 4.2, 5.3, WE 3, WE 5 |
| *IPE Elements* (`Elements.xlsx`) | Rows 85 (2.2 m ref. pipe), 128 (microscreening), 144 (specific yield), 814–815, 895 (aquifer, wet pit), 1091 (3000 mm workroom), 1150 (steam strainer), 1221 (boiler feedwater), 1228 (2130 mm boiler), 1283–1284 (lime, saprophytic), 1368 (trash rack) | 4.2, 5.1, 5.2, 5.3 |
| *IPE Reviewers 1427–1522* & *Listahan* (`listahan.xlsx`) | Slides 66–71 (aquifer, wet pit, ground water, SWL, PWL, drawdown); Listahan R1492–1494, R2218 (25 mm), R2220–2221 (bolt sleeves 3d, 18d) | 4.1, 4.2, 5.1, 5.2 |
| Capote & Mandawe, *Industrial Plant Engineering Reviewer* | Ch. 8 RA 8749 (pp. VIII-1 to VIII-33); Dictionary & utilities definitions (pp. VII-1 to VII-64) | 1.1, 5.1, 5.3 |

[^boiler-aisle]: *PME CODE PIPE* slide 46 lists `24 in`, `18 in`, `12 in`, and `36 in` as choices for passageways around all sides of a boiler; standard PSME Code Boiler & Pressure Vessel rules specify $36\ \text{in}$ ($914\ \text{mm}$) unobstructed passageway around boilers (while some local fire-tube maintenance clearances cite $24\ \text{in}$). State the code edition if tested on a specific permit review.
[^ground-well]: In *IPE Reviewers 1427–1522* slide 68 and *Listahan* R1495, the question *"Water which is available from a well, driven into water bearing subsurface strata (aquifer)"* keys **Ground water** (`B`/`C`), distinguishing subsurface aquifer water from open surface water, even though "well water" is used colloquially.
