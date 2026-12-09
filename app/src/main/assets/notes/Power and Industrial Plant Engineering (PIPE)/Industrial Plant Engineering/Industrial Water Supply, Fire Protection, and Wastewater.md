---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Industrial Plant Engineering
topic: "Plant utilities & water systems"
subtopic:
  - "Water supply & consumption"
  - "Water sources & treatment"
  - "Water quality & treatment"
  - "Sewage & waste"
board-subject: PIPE
semester: 4th Year - 2nd Semester
status: unread
needs:
  - "[[Piping Systems]]"
  - "[[Pumps]]"
  - "[[Water and Environmental Chemistry]]"
sources:
  - "Labra, Industrial Plant Engineering Reviewer, Pumps & Deep Well Pumps (pp. 6-8) and Fire Protection System (p. 31)"
  - "Capote & Mandawe, Industrial Plant Engineering Reviewer, Ch. 3 Pumps (pp. III-1 to III-6) and Ch. 7 Dictionary (p. VII-21)"
  - "PME Code PIPE Slides (Philippine Mechanical Engineering Code & Fire Code provisions, slides 31, 83-95)"
  - "Machine Design Reviewer, Water Pollution & Chemical Processes (p. 104)"
  - "NFPA 13, NFPA 14, NFPA 20, NFPA 22, RA 9514 (Revised Fire Code of the Philippines), and API Publication 421"
tags:
  - Plant-utilities-and-water-systems
  - Industrial-water-supply
  - Fire-protection
  - Wastewater-treatment
---

# Industrial Water Supply, Fire Protection, and Wastewater

> [!abstract] Overview
> - **Section 1 (Industrial Water Supply, Storage, and Treatment):** Covers aquifers, artesian wells, piezometric surfaces, wet-pit intakes, dead storage, deep-well pump types, overhead gravity tanks vs. hydropneumatic pressure tanks (Boyle's law sizing and the PME Code $2\times$ pressure rule), and plant water treatment (Jackson turbidimeter, filtration, softening, RO, demineralization). Worked Examples 1 and 2 size a hydropneumatic tank and an overhead tank with a deep-well pump.
> - **Section 2 (Fire Protection Engineering):** Covers fire and commodity classes, Philippine Fire Code (RA 9514 vs. PD 1185) rules, NFPA 13 sprinkler systems (wet-pipe, dry-pipe, pre-action, deluge, hazard densities), NFPA 14 standpipes (Class I, II, III and the $175\text{ psi}$ zone cap), NFPA 20 fire pumps (jockey, electric, diesel, churn and $150\%$ overload envelope), NFPA 22 reserve tanks, and Hazen-Williams fire main calculations. Worked Examples 3 and 4 size a fire reserve tank, fire pump envelope, and fire main head loss.
> - **Section 3 (Effluent, Storm Drainage, and Industrial Wastewater Treatment):** Covers Rational Method storm runoff ($Q = CiA$), API 421 and CPI oil-water gravity separators, grit chambers, primary/secondary biological treatment (activated sludge, trickling filters, intermittent sand filters), relative stability, anaerobic sludge digestion ($\text{CH}_4$), and effluent chlorination ($0\text{–}25\text{ ppm}$). Worked Examples 5 and 6 size storm drainage, an API separator, a grit chamber, and chlorination dosing.
> - **Section 4, Solving Guide, and Appendices:** Seven folded self-checks, a 3-minute board solving guide, formula sheet (Appendix A), twelve board traps (Appendix B), and source mapping (Appendix C).

**Sources.** Philippine board definitions, deep-well pump limits, and fire protection summaries come from Labra, *Industrial Plant Engineering Reviewer* (pp. 6–8, 31), Capote & Mandawe, *Industrial Plant Engineering Reviewer* (pp. III-1 to III-6, VII-21), the *PME Code PIPE Slides* (slides 31, 83–95), and the *Machine Design Reviewer* chapter on *Water Pollution & Chemical Processes* (p. 104). Design equations and code thresholds follow NFPA 13, NFPA 14, NFPA 20, NFPA 22, Republic Act No. 9514 (Revised Fire Code of the Philippines), and API Publication 421.

**How to read this pack.** Section 1 handles plant water intake, booster storage, and treatment trains. Section 2 shifts to life-safety hydraulics under NFPA standards and Philippine fire codes. Section 3 covers plant drainage and effluent treatment. Read each physical description before the sizing equation, then trace Worked Examples 1 to 6 in order.

**Assumed background.** Pipe materials, fittings, and valves live in [[Piping Systems]]; centrifugal pump heads, power, and cavitation live in [[Pumps]]; hardness equivalence ($\text{mg/L as CaCO}_3$), lime-soda stoichiometry, ion-exchange resin capacity, and $\text{BOD}/\text{COD}$ basics live in [[Water and Environmental Chemistry]]; pipe friction and Hazen-Williams theory sit in [[Pipe Flow, Losses and Networks]].

---

## 1. Industrial water supply and treatment

An industrial plant draws raw water from municipal mains, surface lakes or rivers, or deep boreholes drilled into subsurface rock. Because plant demand fluctuates while process equipment and boilers require steady pressure and low dissolved solids, water passes through intake structures, buffer storage (elevated tanks or pressurized hydropneumatic vessels), and a treatment train before reaching process headers.

### 1.1 Water sources and storage basins

Beneath the soil overburden, rainwater percolates downward through porous sand, gravel, or fractured rock until it meets an impermeable clay or bedrock floor. When a porous layer is capped above by a second impermeable clay layer, the trapped water sits under hydrostatic pressure generated by the higher elevation of its recharge zone.

![[ipe-water-01-well-piezometric-storage.png|680]]
*Fig. 1. (a) Confined aquifer, sloping piezometric surface, flowing vs. non-flowing artesian wells, and deep-well pump installation. (b) Plant storage basin showing active (live) storage above the outlet invert and dead storage below it.*

> [!info] Aquifer and ground water
> An **aquifer** is a water-bearing subsurface stratum of permeable sand, rock, or gravel capable of yielding usable quantities of water to wells or springs *(standard hydrogeology terminology)*.
>
> **Ground water** is water drawn from a well driven into a water-bearing subsurface stratum (aquifer), as distinct from surface water in rivers, lakes, or ponds *(standard water supply terminology)*.

> [!info] Artesian well and piezometric surface
> An **artesian well** penetrates a confined aquifer under pressure so water rises inside the casing above the top of the aquifer. If the ground surface lies below the pressure head level, water overflows without pumping (**flowing artesian well**).
>
> The **piezometric surface** (potentiometric surface) is the imaginary surface defined by the static water levels standing in a group of artesian wells tapping the same confined aquifer. Its unconfined counterpart, open to atmospheric pressure, is the **water table** *(standard hydrogeology terminology)*.

> [!info] Wet pit and dead storage
> A **wet pit** is a timber, concrete, or masonry enclosure having a screened inlet kept partially filled with water by an adjacent open body of water such as a pond, lake, or stream that serves as a pump suction sump *(standard plant utilities terminology)*.
>
> **Dead storage** is the lowest portion of a storage basin or reservoir lying below the lowest draw-off outlet, from which water cannot be drawn during normal operation. It provides space for settled silt and sediment so suspended grit is kept out of the plant supply line *(standard water supply terminology)*.

> [!tip] Quick fact
> **Water Demand & Fluid Properties (Board Anchors):**
> - **Per-capita water consumption:** Generally taken as **$150\text{–}300\text{ L/(person}\cdot\text{day)}$** for domestic and plant personnel allowances.
> - **Heaviest industrial process water user:** Among foundry, automobile, aluminum, and **paper mill** facilities, the **paper mill** (pulp and paper manufacturing) has the highest process water consumption per ton of product.
> - **Physical vs. chemical characteristics:** Turbidity, color, and total suspended/dissolved solids are **physical** characteristics of water; **hardness** (dissolved $\text{Ca}^{2+}$ and $\text{Mg}^{2+}$) is a **chemical** characteristic.
> - **Duhring's rule:** The boiling point of an aqueous solution is a linear function of the boiling point of pure water at the same pressure (used when concentrating process liquors and brines).
> - **Plant utility unit anchors:** $1\text{ long ton} = 2,240\text{ lb}$ (versus $2,000\text{ lb}$ short ton and $1,000\text{ kg} = 2,205\text{ lb}$ metric ton); water specific weight $\gamma = 9.81\text{ kN/m}^3 = 62.4\text{ lb/ft}^3$; $1\text{ ft}^3 = 7.48\text{ US gal}$; $1\text{ ft of water} = 0.4335\text{ psi}$ (note that some older local reviewer keys print $0.4138\text{ psi}$ for warm or corrected water column, whereas standard cold water at $62.4\text{ lb/ft}^3$ gives $62.4/144 = 0.4333\text{ psi/ft}$).

### 1.2 Deep-well and booster pumping systems

A centrifugal pump mounted at ground level relies on atmospheric pressure ($10.33\text{ m}$ of water at sea level) to push water up the suction pipe into the impeller eye. Once friction losses and vapor pressure margin (NPSH) are subtracted, practical suction lift at the surface cannot exceed roughly $7.6\text{ m}$ ($25\text{ ft}$). Deeper water tables require placing the pumping element or jet down inside the borehole *(Labra, pp. 7–8; Capote & Mandawe, p. III-1)*.

| Pump Type | Mechanism and Hardware Placement | Typical Lift / Capacity Limits | Best Application |
|---|---|---|---|
| **Shallow-well pump** | Surface centrifugal or jet pump drawing purely by suction vacuum | Lift up to **$25\text{ ft}$ ($7.6\text{ m}$)** | Cisterns, wet pits, shallow water tables |
| **Deep-well reciprocating (plunger)** | Surface drive rod strokes a submerged cylinder plunger down in the well | Lifts **$7.6\text{ m}$ ($25\text{ ft}$) or over** (up to $\sim 120\text{ ft}$ common); capacity up to **$190\text{ L/min}$** | Low-flow, high-lift rural or auxiliary boreholes |
| **Ejector-centrifugal (deep-well jet)** | Single-stage centrifugal pump at wellhead drives motive water down to a submerged Venturi ejector/jet | Lifts up to **$120\text{ ft}$ ($36.6\text{ m}$)**; small capacities | Small-diameter domestic or utility wells |
| **Deep-well vertical turbine** | Multi-stage diffuser impellers submerged below pumping level, driven by a long line shaft from a surface motor | High suction lift up to **$300\text{ ft}$ ($91\text{ m}$)** common, or up to **$305\text{ m}$ ($1,000\text{ ft}$)** in heavy multi-stage units | High-capacity municipal and plant supply wells |
| **Submersible pump** | Close-coupled multi-stage centrifugal pump and hermetically sealed motor submerged together | High heads and deep settings ($> 300\text{ ft}$) | Deep, crooked, or noise-sensitive boreholes |
| **Air-lift pump** | Compressed air injected near bottom of eductor pipe lowers mixture density so water rises | Low efficiency; no moving parts downhole | Sandy, corrosive, or silt-laden wells |

*(Labra, p. 7; Capote & Mandawe, p. III-1)*

> [!tip] Quick fact
> Labra's pump summary lists suction-lift limits as: **shallow well pump up to $25\text{ ft}$**, **deep well pump up to $120\text{ ft}$**, **turbine pump up to $300\text{ ft}$** (with multi-stage deep-well turbine pumps reaching up to **$305\text{ m}$**), and **submersible pump for high head** *(Labra, p. 7)*.

As developed in [[Pumps]], the hydraulic power delivered to water, the shaft brake power, and the electrical motor input power obey:

$$H = (Z_d - Z_s) + \frac{P_d - P_s}{\gamma} + \frac{V_d^2 - V_s^2}{2g} + h_f$$

$$P_w = \gamma Q H, \qquad P_b = \frac{P_w}{\eta_p}, \qquad P_{\text{in}} = \frac{P_b}{\eta_m}$$

where $\gamma = 9.81\text{ kN/m}^3$ for water, $Q$ is volume flow rate in $\text{m}^3/\text{s}$, $H$ is Total Dynamic Head (TDH) in $\text{m}$, $\eta_p$ is pump efficiency, and $\eta_m$ is motor efficiency *(Capote & Mandawe, pp. III-2 to III-4)*.

### 1.3 Overhead storage tanks and hydropneumatic pressure tanks

Plant distribution headers use two main methods to stabilize water pressure without running booster pumps continuously:

1. **Overhead (elevated) gravity storage tanks:** Water is pumped up into an elevated tank on a roof or steel tower to store potential energy as static elevation head ($P = \gamma h$). Every $10.2\text{ m}$ of elevation above a fixture supplies $100\text{ kPa}$ ($14.5\text{ psi}$) static pressure before pipe friction. Overhead tanks provide reliable storage during power outages and serve both domestic reserve and dead-storage settling, at the cost of heavy structural support.
2. **Hydropneumatic pressure tanks:** Where structural roof loads or height limits prohibit an elevated tower, a closed steel pressure vessel sits in the ground-floor pump room. A flexible bladder or diaphragm separates a captive cushion of air (or nitrogen) from the pumped water. As the booster pump forces water into the tank, the trapped air compresses and stores elastic energy. When fixtures open, the compressed air expands and pushes water out into the building until the pressure falls to the cut-in switch setting, which keeps the pump from short-cycling.

![[ipe-water-02-booster-hydropneumatic-tank.png|680]]
*Fig. 2. (a) Boyle's law compression states inside a hydropneumatic bladder tank from pre-charge ($P_{\text{pre}}$) through cut-in ($P_{\min}$) and cut-out ($P_{\max}$). (b) Drawdown factor ($V_d/V_t$) plotted against cut-out pressure for three cut-in settings, showing Worked Example 1.*

Because air compression and expansion inside the tank occur slowly near ambient room temperature, **Boyle's Law** ($P_{\text{abs}} V_{\text{air}} = \text{constant}$ at constant $T$) governs the usable **drawdown volume** $V_d$ delivered between pump cut-out ($P_{\max}$) and cut-in ($P_{\min}$):

$$P_{\text{pre,abs}} V_t = P_{\min,\text{abs}} V_{\text{air,max}} = P_{\max,\text{abs}} V_{\text{air,min}}$$

$$V_d = V_{\text{air,max}} - V_{\text{air,min}} = V_t \left(\frac{P_{\text{pre,abs}}}{P_{\min,\text{abs}}} - \frac{P_{\text{pre,abs}}}{P_{\max,\text{abs}}}\right)$$

Solving for the required **total tank volume $V_t$** from required drawdown $V_d = Q_{\text{pump}} \cdot t_{\text{run}}$:

$$V_t = \frac{V_d}{\dfrac{P_{\text{pre,abs}}}{P_{\min,\text{abs}}} - \dfrac{P_{\text{pre,abs}}}{P_{\max,\text{abs}}}}$$

When pre-charge equals the cut-in pressure ($P_{\text{pre,abs}} = P_{\min,\text{abs}}$), the drawdown factor simplifies to $1 - P_{\min,\text{abs}}/P_{\max,\text{abs}}$. In practice, technicians pre-charge the bladder $10\text{–}20\text{ kPa}$ ($2\text{ psi}$) below $P_{\min}$ so a small water heel remains at cut-in and prevents sudden pressure drops before the pump reaches full speed.

> [!warning] Philippine Mechanical Code Rule vs. Boyle's Law Sizing
> - **Boyle's Law sizing** strictly requires **absolute pressures** ($P_{\text{abs}} = P_{\text{gauge}} + P_{\text{atm}}$, where $P_{\text{atm}} = 101.325\text{ kPa} = 14.7\text{ psi}$). Using gauge pressures directly gives a badly undersized tank.
> - **PME Code design pressure rule:** Under Philippine Mechanical Engineering Code board items for building water pumping systems, the **pneumatic tank pressure rating** is designed for **twice ($2\times$) the maximum total dynamic pressure** required *(PME Code PIPE Slides, slide 31)*. Do not confuse the vessel structural design rating ($2 \times P_{\max}$) with the operating cut-in/cut-out pressure span used in Boyle's law volume sizing.

> [!example] Worked Example 1. Hydropneumatic Pressure Tank Sizing and PME Code Design Rating
> *(Board-format hydropneumatic sizing problem built on Section 1.3 and PME Code slide 31)*
>
> A building booster pump rated at $Q = 120\text{ L/min}$ discharges into a bladder-type hydropneumatic tank with a minimum pump run time of $t_{\text{run}} = 2.5\text{ min}$ per cycle. The pressure switch cuts the pump in at $P_{\min} = 280\text{ kPa(g)}$ and cuts out at $P_{\max} = 420\text{ kPa(g)}$, while the bladder is pre-charged to $P_{\text{pre}} = 265\text{ kPa(g)}$. Taking $P_{\text{atm}} = 101.325\text{ kPa}$, determine (a) the required drawdown volume $V_d$, (b) the total tank volume $V_t$ required, (c) the total tank volume if pre-charge equals cut-in pressure, and (d) the pneumatic tank design pressure rating under the Philippine Mechanical Engineering Code rule.
>
> **Basis:** Isothermal air compression/expansion ($T = \text{constant}$, Boyle's law); sea-level $P_{\text{atm}} = 101.325\text{ kPa}$.
>
> **Step 1. Compute required drawdown volume $V_d$.**
> $$V_d = Q \cdot t_{\text{run}} = (120\text{ L/min})(2.5\text{ min}) = 300\text{ L}\ (0.300\text{ m}^3)$$
>
> **Step 2. Convert all gauge pressures to absolute pressures.**
> $$P_{\text{pre,abs}} = 265\text{ kPa} + 101.325\text{ kPa} = 366.325\text{ kPa}$$
> $$P_{\min,\text{abs}} = 280\text{ kPa} + 101.325\text{ kPa} = 381.325\text{ kPa}$$
> $$P_{\max,\text{abs}} = 420\text{ kPa} + 101.325\text{ kPa} = 521.325\text{ kPa}$$
>
> **Step 3. Compute the drawdown factor and total tank volume $V_t$.**
> $$\text{DF} = \frac{P_{\text{pre,abs}}}{P_{\min,\text{abs}}} - \frac{P_{\text{pre,abs}}}{P_{\max,\text{abs}}} = \frac{366.325}{381.325} - \frac{366.325}{521.325} = 0.96066 - 0.70268 = 0.25798$$
> $$V_t = \frac{V_d}{\text{DF}} = \frac{300\text{ L}}{0.25798} = 1,162.9\text{ L} \approx 1.163\text{ m}^3$$
>
> **Step 4. Compare with $P_{\text{pre}} = P_{\min}$ ($280\text{ kPa(g)}$).**
> $$\text{DF}_{\text{eq}} = 1 - \frac{381.325}{521.325} = 0.26855$$
> $$V_{t,\text{eq}} = \frac{300\text{ L}}{0.26855} = 1,117.1\text{ L} \approx 1.117\text{ m}^3$$
>
> **Step 5. Determine PME Code vessel pressure rating ($2\times$ maximum total dynamic pressure).**
> $$P_{\text{design}} = 2 \times P_{\max,\text{g}} = 2(420\text{ kPa(g)}) = 840\text{ kPa(g)}\ (121.8\text{ psig})$$
>
> > [!success] Answer
> > (a) $V_d = 300\text{ L}$; (b) $V_t = 1,163\text{ L}$ ($1.16\text{ m}^3$); (c) $V_{t,\text{eq}} = 1,117\text{ L}$ ($1.12\text{ m}^3$); (d) $840\text{ kPa(g)}$ ($122\text{ psig}$).

> [!example] Worked Example 2. Overhead Storage Tank with Dead Storage and Deep-Well Pump Sizing
> *(Board-format plant water supply sizing problem built on Sections 1.1–1.3)*
>
> An industrial plant employs $400$ personnel with a domestic allowance of $200\text{ L/(person}\cdot\text{day)}$ and requires $140\text{ m}^3/\text{day}$ of process water. An elevated overhead storage tank is sized to hold an active (live) reserve equal to $12\text{ h}$ of total plant demand, plus a dead storage zone occupying $15\%$ of the gross tank volume below the outlet invert. A deep-well turbine pump refills the full daily demand during an $8\text{ h/day}$ pumping shift against a static lift of $42\text{ m}$ below grade to ground level, a tank inlet elevation of $18\text{ m}$ above grade, and $6.5\text{ m}$ of pipe friction and minor losses. Taking pump efficiency $\eta_p = 72\%$ and motor efficiency $\eta_m = 90\%$, find (a) the daily water demand ($\text{m}^3/\text{day}$), (b) active, dead, and gross tank volumes ($\text{m}^3$), (c) required pump flow rate ($\text{m}^3/\text{s}$ and $\text{L/min}$), and (d) water power, shaft brake power, and motor input power ($\text{kW}$).
>
> **Basis:** Water at ambient temperature ($\gamma = 9.81\text{ kN/m}^3$); open-tank discharge at atmospheric pressure.
>
> **Step 1. Total daily plant water demand.**
> $$V_{\text{dom}} = (400\text{ persons})\left(200\frac{\text{L}}{\text{person}\cdot\text{day}}\right)\left(\frac{1\text{ m}^3}{1,000\text{ L}}\right) = 80.0\text{ m}^3/\text{day}$$
> $$V_{\text{day}} = V_{\text{dom}} + V_{\text{proc}} = 80.0 + 140.0 = 220.0\text{ m}^3/\text{day}$$
>
> **Step 2. Active, gross, and dead storage volumes.**
> $$V_{\text{active}} = V_{\text{day}} \times \frac{12\text{ h}}{24\text{ h}} = 220.0 \times 0.5 = 110.0\text{ m}^3$$
> Since dead storage is $15\%$ of gross volume, active storage represents $85\%$ of gross volume:
> $$V_{\text{gross}} = \frac{V_{\text{active}}}{1 - 0.15} = \frac{110.0}{0.85} = 129.41\text{ m}^3$$
> $$V_{\text{dead}} = V_{\text{gross}} - V_{\text{active}} = 129.41 - 110.0 = 19.41\text{ m}^3$$
>
> **Step 3. Deep-well pump capacity for an $8\text{ h}$ pumping shift.**
> $$Q = \frac{V_{\text{day}}}{t_{\text{pump}}} = \frac{220.0\text{ m}^3}{8.0\text{ h}} = 27.50\text{ m}^3/\text{h} = \frac{27.50}{3,600} = 0.007639\text{ m}^3/\text{s} = 458.3\text{ L/min}$$
>
> **Step 4. Total Dynamic Head (TDH) and power chain.**
> $$H = H_{\text{static}} + h_f = (42.0\text{ m} + 18.0\text{ m}) + 6.5\text{ m} = 66.50\text{ m}$$
> $$P_w = \gamma Q H = (9.81\text{ kN/m}^3)(0.007639\text{ m}^3/\text{s})(66.50\text{ m}) = 4.983\text{ kW}$$
> $$P_b = \frac{P_w}{\eta_p} = \frac{4.983\text{ kW}}{0.72} = 6.921\text{ kW}\ (9.28\text{ hp})$$
> $$P_{\text{in}} = \frac{P_b}{\eta_m} = \frac{6.921\text{ kW}}{0.90} = 7.690\text{ kW}$$
>
> > [!success] Answer
> > (a) $220.0\text{ m}^3/\text{day}$; (b) $V_{\text{active}} = 110.0\text{ m}^3$, $V_{\text{dead}} = 19.4\text{ m}^3$, $V_{\text{gross}} = 129.4\text{ m}^3$; (c) $Q = 0.00764\text{ m}^3/\text{s}$ ($458.3\text{ L/min}$); (d) $P_w = 4.98\text{ kW}$, $P_b = 6.92\text{ kW}$, $P_{\text{in}} = 7.69\text{ kW}$.

### 1.4 Industrial water quality and treatment train

Raw ground and surface waters carry suspended clays, dissolved hardness ($\text{Ca}^{2+}, \text{Mg}^{2+}$), silica, and dissolved gases ($\text{O}_2, \text{CO}_2$). Rather than sending raw water straight into cooling jackets, membranes, or boilers, an industrial water treatment plant arranges unit operations in sequence so each stage protects the next (the underlying stoichiometry and $\text{mg/L as CaCO}_3$ calculations are covered in [[Water and Environmental Chemistry]]):

1. **Turbidity measurement:** Before chemical dosing, operators measure suspended cloudiness. While modern nephelometric instruments report NTU, the classic **Jackson candle turbidimeter** gives a **direct reading in parts per million (ppm)** (by viewing a standard candle flame down a calibrated glass tube until the image disappears as water depth increases; $1\text{ JTU} \approx 1\text{ ppm}$ silica turbidity).
2. **Coagulation and flocculation:** Aluminum sulfate (alum) or ferric salts neutralize the negative surface charge on fine colloidal clay particles (**coagulation**), and gentle paddling aggregates the microflocs into heavy settleable clumps (**flocculation**) prior to gravity clarification *(Machine Design Reviewer, p. 104)*.
3. **Media filtration (sand / anthracite / GAC):** Rapid sand or dual-media filters strain residual pin-floc down to sub-millimeter clarity. **Granular activated carbon (GAC)** filters adsorb dissolved organics, taste, odor, and residual free chlorine ahead of reverse osmosis membranes *(Machine Design Reviewer, p. 104)*.
4. **Ion-exchange softening (sodium-zeolite):** Swaps scale-forming $\text{Ca}^{2+}$ and $\text{Mg}^{2+}$ ions for soluble $\text{Na}^+$ ions using $\text{NaCl}$ brine regeneration. Total dissolved solids (TDS) stay nearly constant, so zeolite softening suits low-pressure boilers, cooling makeup, and process washing *(Water and Environmental Chemistry, Section 2.2)*.
5. **Reverse Osmosis (RO):** Applies feed pressure exceeding osmotic pressure ($\Delta P > \Pi$) across a semipermeable membrane, rejecting $95\text{–}99\%$ of dissolved salts and organics into a brine reject stream while passing low-TDS permeate.
6. **Two-bed or mixed-bed demineralization (deionization):** Strong-acid cation resin ($\text{H}^+$ form, regenerated with $\text{H}_2\text{SO}_4$ or $\text{HCl}$) followed by strong-base anion resin ($\text{OH}^-$ form, regenerated with $\text{NaOH}$) strips virtually all remaining cations, anions, and silica ($\text{SiO}_2$) for high-pressure boiler feedwater and electronics rinsing.

> [!tip] Quick fact
> **Swimming Pool Chlorination Sequence:** Swimming pool water undergoes **super-chlorination** (shock dosing to oxidize chloramines and combined chlorine) followed by **de-chlorination** (bringing free chlorine back down to a safe residual before swimmers enter). Both steps belong to the standard pool treatment sequence.

---

## 2. Fire protection engineering

Fire protection engineering designs detection, piping, storage, and pumping hardware so fire suppression operates automatically even when municipal mains drop in pressure or utility power fails. In the Philippines, design follows the **Revised Fire Code of the Philippines (Republic Act No. 9514)** and its Implementing Rules and Regulations (RIRR), which incorporate **NFPA 13** (sprinklers), **NFPA 14** (standpipes), **NFPA 20** (fire pumps), and **NFPA 22** (fire water tanks).

### 2.1 Fire classification and local code rules

Suppression agents must match the burning fuel: applying water to energized switchgear causes electrocution, and water on burning magnesium liberates explosive hydrogen gas.

| Fire Class | Fuel Involved | Primary Extinguishing Medium |
|---|---|---|
| **Class A** | Ordinary combustible materials (wood, cloth, paper, rubber, plastics) | Water (cooling effect), dry chemical |
| **Class B** | Flammable liquids, oils, greases, and flammable gases | Foam, $\text{CO}_2$, dry chemical, clean agent |
| **Class C** | Energized electrical equipment | Electrically non-conductive $\text{CO}_2$, clean agent, dry chemical |
| **Class D** | Combustible metals (magnesium, sodium, potassium, titanium) | Specialized dry powder (Class D), never water |

*(Labra, p. 31)*

> [!note] Authority & Conflict Flag: PD 1185 vs. RA 9514 and Halon 1301
> Older Philippine ME review sheets cite **Presidential Decree No. 1185 (PD 1185)** as the local Fire Code of the Philippines and list **Halon 1301** (bromotrifluoromethane, $\text{CBrF}_3$) as a clean gaseous agent *(Labra, p. 31)*.[^ra9514][^halon] Under current Philippine law, **Republic Act No. 9514 (RA 9514)** repealed and replaced PD 1185 in 2008, and **Halon 1301** has been phased out for new installations under the Montreal Protocol because bromine atoms deplete stratospheric ozone (replaced by HFC-227ea, FK-5-1-12, or inert gases). Know PD 1185 and Halon 1301 for historical board recall, and apply RA 9514 for current code design.

> [!info] Key fire-code and warehouse storage definitions
> - **Fire wall:** A wall that prevents the spread of fire, having a fire-resistance rating of **not less than $4\text{ hours}$** *(Labra, p. 31)*.
> - **Non-combustible material:** Material that will not ignite, burn, or liberate flammable gases when heated to **$745\ ^\circ\text{C}$ for $5\text{ minutes}$** *(Labra, p. 31)*.
> - **Means of egress:** A continuous and unobstructed route of exit from any point in a building to a public way *(Labra, p. 31)*.
> - **Occupant load:** The maximum number of persons allowed to occupy a particular building or floor area *(Labra, p. 31)*.
> - **Available height for storage:** Maximum height at which commodities can be stored above the floor while maintaining clearance to structural members and sprinkler deflectors *(Labra, p. 31)*.
> - **Horizontal channel:** Any uninterrupted space in excess of **$1,524\text{ mm}$ ($5\text{ ft}$ / $1.524\text{ m}$)** in length between horizontal layers of stored commodities *(Labra, p. 31)*.[^labra-channel]

For warehouse sprinkler design, stored goods and stacking geometry are categorized into **Commodity Classes 1 to 4** and **Storage Types 1 to 3** *(Labra, p. 31)*:

| Commodity Class | Contents and Packaging Description | Example |
|---|---|---|
| **Class 1** | Essentially non-combustible product on wood pallets, or in ordinary cartons/paper wrapping on wood pallets | Metal products, canned foods |
| **Class 2** | Products in slatted wooden crates, solid wooden boxes, or equivalent combustible packaging on wood pallets | Incandescent lamps; beer/wine up to $20\%$ alcohol |
| **Class 3** | Wood, paper, natural-fiber cloth, or products with a limited amount of plastics on wood pallets | Wood dressers with plastic drawers |
| **Class 4** | Products containing an appreciable amount of plastics in paperboard cartons on wood pallets | Small appliances with plastic housings |

| Storage Type | Pile Height Limits (Labra, p. 31) |
|---|---|
| **Type 1** | Stored **over $4,550\text{ mm}$ but not more than $6,400\text{ mm}$** high in solid piles; or **over $3,650\text{ mm}$ but not more than $6,400\text{ mm}$** high in piles containing horizontal channels |
| **Type 2** | Stored **not over $4,500\text{ mm}$** high in solid piles; or **not over $3,650\text{ mm}$** high in piles containing horizontal channels |
| **Type 3** | Stored commodities are non-combustible or contain only a small concentration of combustibles incapable of causing appreciable fire damage |

> [!tip] Quick fact
> **Philippine Fire Code & Extinguishing Agent Anchors (PME Code / RA 9514):**
> - **Business occupancy sprinkler trigger:** All business occupancy buildings **$15\text{ m}$ or more in height** must be protected throughout by an approved automatic sprinkler system *(PME Code PIPE Slides, slide 92; RA 9514 RIRR)*.
> - **Flexible / open-plan exit travel trigger:** Buildings where travel distance to exits **exceeds $46\text{ m}$ ($150\text{ ft}$)** require approved supervised sprinkler protection *(PME Code PIPE Slides, slide 90)*.
> - **Foam vs. Wet Chemical vs. Halogenated vs. $\text{CO}_2$:** Foam discharges mechanical/chemical concentrate blankets over Class B spills; **wet chemical** uses potassium carbonate or potassium acetate aqueous solutions (Class K kitchen hood fires); **$\text{CO}_2$ systems must never be installed in areas normally occupied by persons** due to asphyxiation risk *(PME Code PIPE Slides, slides 87–89, 95)*.
> - **Fire extinguisher mounting:** Mounted in plain view along exit routes at approximately **$1,200\text{ mm}$–$1,500\text{ mm}$** above the floor (portable extinguishers up to $18\text{ kg}$ top at $\le 1.5\text{ m}$ per NFPA 10 / RA 9514).

### 2.2 Automatic sprinkler systems (NFPA 13)

An **automatic sprinkler system** is an integrated network of underground and overhead piping connected to one or more reliable water supplies, terminating in heat-sensitive sprinkler heads (glass bulb or fusible link) or open deluge nozzles *(Labra, p. 31)*.

| NFPA 13 System Type | What Sits in the Overhead Pipes | Trigger Mechanism | Primary Application |
|---|---|---|---|
| **Wet-pipe** | Pressurized water at all times | Individual sprinkler bulb/link bursts from fire heat | Heated buildings and tropical climates (most common in the Philippines) |
| **Dry-pipe** | Pressurized air or nitrogen holding back a clapper dry-pipe valve | Heat bursts sprinkler $\to$ air bleeds $\to$ dry valve trips and floods piping | Unheated warehouses or cold-storage rooms exposed to freezing ($< 4\ ^\circ\text{C}$) |
| **Pre-action** | Air (supervised or non-supervised) behind a pre-action valve | **Two events required:** fire detector (smoke/heat) opens main valve **AND** sprinkler head fuses | Water-sensitive data centers, archives, museums (prevents accidental flooding) |
| **Deluge** | Empty atmospheric piping with **open spray heads** (no fusible elements) | Detection system opens deluge valve $\to$ **all heads discharge simultaneously** | High-hazard transformers, aircraft hangars, chemical tank farms |

*(Labra, p. 31; NFPA 13)*

Under NFPA 13's density/area method, a designer selects the hazard classification of the space, reads the minimum **design water density** ($\text{gpm/ft}^2$ or $\text{mm/min}$) over the **hydraulically most remote design area** ($\text{ft}^2$ or $\text{m}^2$), adds the **combined inside/outside hose stream allowance**, and sustains that total flow for the required **duration**:

| NFPA 13 Hazard Classification | Typical Industrial Occupancies | Min. Design Density | Design Area (Remote Area) | Hose Stream Allowance | Water Supply Duration |
|---|---|---|---|---|---|
| **Light Hazard** | Offices, control rooms, cafeterias | $0.10\text{ gpm/ft}^2$ ($4.1\text{ mm/min}$) | $1,500\text{ ft}^2$ ($139\text{ m}^2$) | $100\text{ gpm}$ ($380\text{ L/min}$) | $30\text{ min}$ |
| **Ordinary Hazard Group 1 (OH1)** | Beverage plants, laundries, bakeries | $0.15\text{ gpm/ft}^2$ ($6.1\text{ mm/min}$) | $1,500\text{ ft}^2$ ($139\text{ m}^2$) | $250\text{ gpm}$ ($950\text{ L/min}$) | $60\text{–}90\text{ min}$ |
| **Ordinary Hazard Group 2 (OH2)** | Machine shops, paper mills, light manufacturing | $0.20\text{ gpm/ft}^2$ ($8.2\text{ mm/min}$) | $1,500\text{ ft}^2$ ($139\text{ m}^2$) | $250\text{ gpm}$ ($950\text{ L/min}$) | $60\text{–}90\text{ min}$ |
| **Extra Hazard Group 1 (EH1)** | Die casting, plywood/sawmills, textile picking | $0.30\text{ gpm/ft}^2$ ($12.2\text{ mm/min}$) | $2,500\text{ ft}^2$ ($232\text{ m}^2$) | $500\text{ gpm}$ ($1,900\text{ L/min}$) | $90\text{–}120\text{ min}$ |
| **Extra Hazard Group 2 (EH2)** | Flammable liquid spraying, plastics processing | $0.40\text{ gpm/ft}^2$ ($16.3\text{ mm/min}$) | $2,500\text{ ft}^2$ ($232\text{ m}^2$) | $500\text{ gpm}$ ($1,900\text{ L/min}$) | $90\text{–}120\text{ min}$ |

*(NFPA 13)*

> [!tip] Quick fact
> **Sprinkler Pressure Zone Limit ($175\text{ psi}$):** Standard sprinkler systems are divided into vertical pressure zones (or fitted with listed pressure-reducing valves) so sprinkler heads and hose outlets are **never subjected to static or residual pressure exceeding $175\text{ psi}$ ($1,207\text{ kPa}$)** *(PME Code PIPE Slides, slide 94; NFPA 13/14)*.

### 2.3 Standpipe systems (NFPA 14) and fire pumps (NFPA 20)

A **standpipe system** is a vertical wet or dry riser running up building stairwells to deliver firefighting water to every floor without dragging hoses up flights of stairs.

| NFPA 14 Class | Outlet Valve Size | Intended User | Typical Requirement |
|---|---|---|---|
| **Class I** | **$2\frac{1}{2}\text{ in.}$ ($65\text{ mm}$)** hose valve | Fire department (BFP) and trained brigades | High-rise stairwells, warehouses |
| **Class II** | **$1\frac{1}{2}\text{ in.}$ ($40\text{ mm}$)** hose rack/cabinet | Building occupants (first-aid firefighting) | Assembly/commercial buildings (often waived if fully sprinklered) |
| **Class III** | **Both $2\frac{1}{2}\text{ in.}$ and $1\frac{1}{2}\text{ in.}$** (or $2\frac{1}{2}\text{ in.}$ with removable $1\frac{1}{2}\text{ in.}$ reducer) | Both BFP and trained occupants | Multi-storey industrial and commercial complexes, underground buildings |

*(NFPA 14; RA 9514; PME Code PIPE Slides, slides 83–85)*

> [!tip] Quick fact
> **Standpipe Rules in Philippine Board Items:**
> - **Dry standpipes** contain air rather than water until charged via a Fire Department Connection (FDC); dry standpipes (Class I or III) are restricted to lower buildings (typically **less than 8 storeys** or non-freezing low-rise structures under older local codes), while **wet standpipes** serve taller buildings and **underground buildings** require **Class III** (or Class I/III automatic wet) standpipes *(Labra, p. 31; PME Code PIPE Slides, slides 83–85)*.
> - **Outlet pressure cap:** Where standpipe static or residual pressure exceeds **$175\text{ psi}$**, listed pressure-regulating valves (PRVs) must be installed to protect hoses and firefighters from excessive nozzle reaction.

When municipal main pressure cannot satisfy the hydraulically most remote sprinkler or standpipe outlet, an **NFPA 20 fire pump station** draws from a dedicated **NFPA 22 fire water reserve tank**.

![[ipe-water-03-fire-pump-nfpa-system.png|680]]
*Fig. 3. (a) Integrated NFPA 20/13/14 fire pump station showing the NFPA 22 reserve tank, jockey pump, electric main fire pump, diesel backup fire pump, FDC, sprinkler riser, and standpipe classes. (b) NFPA 20 three-point pump curve envelope (churn $\le 140\%$, rated $100\%$, overload $150\%\ Q$ at $\ge 65\%\ H$).*

An NFPA 20 pump room pairs three distinct pumps in parallel:
1. **Jockey (pressure-maintenance) pump:** A small, high-head pump sized at roughly $1\%$ of main fire pump flow (typically $5\text{–}20\text{ gpm}$). It compensates for tiny valve drips and keeps system pressure slightly above the main fire pump start setpoint so the huge main pump does not slam on for minor leaks.
2. **Main electric fire pump:** Driven by an electric motor fed ahead of the plant main disconnect switch. Starts automatically when a large pressure drop signals an open sprinkler or hose valve.
3. **Diesel backup fire pump:** Required whenever a single electrical feed is not reliably redundant (standard for major industrial facilities). Driven by a compression-ignition engine with dedicated day-tank fuel and dual battery banks so suppression continues during total grid blackouts.

**NFPA 20 Three-Point Characteristic Curve Envelope:** Every listed centrifugal fire pump must satisfy three hard bounds on its head-flow ($H\text{–}Q$) curve *(NFPA 20)*:
- **Churn (Shutoff, $0\%$ flow):** Head must **not exceed $140\%$** of rated head ($H_{\text{churn}} \le 1.40\,H_{\text{rated}}$) so fittings and sprinkler heads do not see excess static overpressure.
- **Rated Point ($100\%$ flow):** Pump delivers **$100\%$** of rated head at **$100\%$** of rated flow.
- **Overload ($150\%$ flow):** At $1.50\,Q_{\text{rated}}$, head must remain **at least $65\%$** of rated head ($H_{150\%} \ge 0.65\,H_{\text{rated}}$) so adequate pressure holds during multi-hose demand surges.

**Fire Water Reserve Tank Sizing (NFPA 22):**
$$V_{\text{reserve}} = \left(Q_{\text{sprinkler}} + Q_{\text{hose}}\right) \times t_{\text{duration}}$$
where $Q_{\text{sprinkler}}$ is the total hydraulically calculated sprinkler demand (at least $\text{density} \times \text{area}$), $Q_{\text{hose}}$ is the NFPA 13 hose stream allowance, and $t_{\text{duration}}$ is the code-mandated duration in minutes.

> [!example] Worked Example 3. Fire Water Reserve Tank and NFPA 20 Fire Pump Envelope
> *(Board-format NFPA 13/20/22 sizing problem built on Sections 2.2–2.3)*
>
> A manufacturing warehouse is classified as **Ordinary Hazard Group 2 (OH2)** with a minimum design density of $0.20\text{ gpm/ft}^2$ over a $1,500\text{ ft}^2$ remote area, a combined hose stream allowance of $250\text{ gpm}$, and a required duration of $90\text{ min}$. Hydraulic balancing of the branch lines raises actual sprinkler flow to $340\text{ gpm}$ at the riser base. A standard **$750\text{ gpm}$ at $100\text{ psi}$** electric fire pump (with diesel backup) is selected. Determine (a) the minimum theoretical sprinkler flow and total fire water demand ($\text{gpm}$), (b) the minimum effective volume of the NFPA 22 fire water reserve tank in gallons and $\text{m}^3$, and (c) the NFPA 20 churn pressure ceiling and overload point bounds for the $750\text{ gpm}$ pump.
>
> **Basis:** NFPA 13 OH2 criteria; $1\text{ US gal} = 3.78541\text{ L} = 0.00378541\text{ m}^3$; NFPA 20 three-point envelope.
>
> **Step 1. Theoretical minimum sprinkler flow and total fire demand.**
> $$Q_{\text{sprink,min}} = (\text{density})(\text{area}) = (0.20\text{ gpm/ft}^2)(1,500\text{ ft}^2) = 300\text{ gpm}$$
> Using the actual balanced sprinkler flow ($340\text{ gpm}$) plus the OH2 hose allowance ($250\text{ gpm}$):
> $$Q_{\text{total}} = Q_{\text{sprink,act}} + Q_{\text{hose}} = 340\text{ gpm} + 250\text{ gpm} = 590\text{ gpm}$$
> *(Note: $590\text{ gpm}$ sits comfortably below the $750\text{ gpm}$ pump rating and leaves margin at $100\text{ psi}$.)*
>
> **Step 2. Effective volume of the fire water reserve tank ($90\text{ min}$ duration).**
> $$V_{\text{reserve}} = Q_{\text{total}} \cdot t_{\text{duration}} = (590\text{ gal/min})(90\text{ min}) = 53,100\text{ gal}$$
> $$V_{\text{reserve}} = (53,100\text{ gal})\left(0.00378541\frac{\text{m}^3}{\text{gal}}\right) = 201.0\text{ m}^3$$
>
> **Step 3. Verify NFPA 20 pump curve bounds for the $750\text{ gpm} \text{ @ } 100\text{ psi}$ pump.**
> $$P_{\text{churn,max}} = 1.40 \times P_{\text{rated}} = 1.40(100\text{ psi}) = 140\text{ psi}\ (< 175\text{ psi zone cap})$$
> $$Q_{\text{overload}} = 1.50 \times Q_{\text{rated}} = 1.50(750\text{ gpm}) = 1,125\text{ gpm}$$
> $$P_{\text{overload,min}} = 0.65 \times P_{\text{rated}} = 0.65(100\text{ psi}) = 65\text{ psi}$$
>
> > [!success] Answer
> > (a) $Q_{\text{sprink,min}} = 300\text{ gpm}$, $Q_{\text{total}} = 590\text{ gpm}$; (b) $V_{\text{reserve}} = 53,100\text{ gal}$ ($201.0\text{ m}^3$); (c) Churn $\le 140\text{ psi}$ (safe below $175\text{ psi}$), and at $1,125\text{ gpm}$ ($150\%$ flow) pressure must be $\ge 65\text{ psi}$.

### 2.4 Fire main hydraulic calculations (Hazen-Williams)

Fire protection codes specify **Hazen-Williams** rather than Darcy-Weisbach for routine sprinkler and standpipe sizing because water is near ambient temperature and the Hazen-Williams roughness factor $C$ avoids iterating Colebrook. Two forms appear in practice:

1. **SI Hydraulics Form** (used in [[Pipe Flow, Losses and Networks]] and Prime Pocket Reference):
   $$h_f = \frac{10.67\,L\,Q^{1.852}}{C^{1.852}\,D^{4.87}}, \qquad \Delta p = \gamma h_f$$
   with $L, D$ in $\text{m}$, $Q$ in $\text{m}^3/\text{s}$, $h_f$ in $\text{m}$, and $\gamma = 9.81\text{ kN/m}^3$.
2. **NFPA 13 English Form** (pressure loss per linear foot of pipe):
   $$p = \frac{4.52\,Q^{1.85}}{C^{1.85}\,d^{4.87}}\quad (\text{psi/ft}), \qquad \Delta p = p \cdot L_{\text{ft}}$$
   with $Q$ in $\text{gpm}$, inside diameter $d$ in $\text{in.}$, and length $L_{\text{ft}}$ in $\text{ft}$.[^hw-exp]

Typical NFPA 13 Hazen-Williams $C$ values: **$C = 120$** for wet-pipe black steel and galvanized steel systems, **$C = 100$** for dry-pipe and pre-action black steel systems (higher internal corrosion allowance), **$C = 140$** for cement-lined ductile iron underground mains, and **$C = 150$** for copper and CPVC/PVC piping.

> [!example] Worked Example 4. Fire Main Friction Loss by Hazen-Williams (SI and NFPA 13 Forms)
> *(Board-format hydraulic calculation built on Section 2.4)*
>
> A wet-pipe Schedule 40 black steel fire main ($D_i = 102.3\text{ mm} = 4.028\text{ in.}$, $C = 120$) carries $Q = 500\text{ gpm}$ ($0.03155\text{ m}^3/\text{s}$) over an equivalent length of $L = 120\text{ m}$ ($393.7\text{ ft}$). Calculate the friction head loss $h_f$ ($\text{m}$) and pressure drop $\Delta p$ ($\text{kPa}$ and $\text{psi}$) using (a) the SI Hazen-Williams formula and (b) the NFPA 13 English formula.
>
> **Basis:** Ambient water ($\gamma = 9.81\text{ kN/m}^3$); $1\text{ psi} = 6.89476\text{ kPa}$; $1\text{ US gal} = 3.78541\times 10^{-3}\text{ m}^3$.
>
> **Step 1. Velocity check and SI Hazen-Williams head loss ($1.852$ exponent).**
> $$V = \frac{Q}{\frac{\pi}{4}D_i^2} = \frac{0.03155\text{ m}^3/\text{s}}{\frac{\pi}{4}(0.1023\text{ m})^2} = 3.838\text{ m/s}$$
> $$h_f = \frac{10.67\,L\,Q^{1.852}}{C^{1.852}\,D_i^{4.87}} = \frac{10.67(120)(0.03155)^{1.852}}{(120)^{1.852}(0.1023)^{4.87}} = 19.89\text{ m}$$
> $$\Delta p_{\text{SI}} = \gamma h_f = (9.81\text{ kN/m}^3)(19.89\text{ m}) = 195.1\text{ kPa} = \frac{195.1}{6.89476} = 28.30\text{ psi}$$
>
> **Step 2. NFPA 13 English pressure drop ($1.85$ exponent).**
> $$p = \frac{4.52\,Q^{1.85}}{C^{1.85}\,d^{4.87}} = \frac{4.52(500)^{1.85}}{(120)^{1.85}(4.028)^{4.87}} = 0.07165\text{ psi/ft}$$
> $$\Delta p_{\text{NFPA}} = p \cdot L_{\text{ft}} = (0.07165\text{ psi/ft})(393.70\text{ ft}) = 28.21\text{ psi}\ (194.5\text{ kPa})$$
> *(Notice that the $1.852$ SI form and $1.85$ NFPA form agree within $0.3\%$.)*
>
> > [!success] Answer
> > (a) SI Hazen-Williams: $h_f = 19.89\text{ m}$, $\Delta p = 195.1\text{ kPa}$ ($28.30\text{ psi}$); (b) NFPA 13 English: $\Delta p = 28.21\text{ psi}$ ($194.5\text{ kPa}$).

---

## 3. Effluent and industrial wastewater

Industrial plants generate three distinct liquid waste streams that must never be mixed indiscriminately: clean **stormwater runoff** from roofs and paved yards, **oily process drainage** from machine shops, tank farms, and compressor skids, and **sanitary or high-BOD process sewage** carrying organic matter and grit.

### 3.1 Storm drainage and the Rational Method

When rain hits a roof or asphalt yard, some infiltrates or wets the surface while the rest runs off toward storm drains. The **Rational Method** relates peak storm runoff $Q$ directly to catchment area $A$, design rainfall intensity $i$ (evaluated at the watershed's **time of concentration $t_c$**), and a dimensionless **runoff coefficient $C$** representing the fraction of rainfall that becomes runoff:

$$Q = \frac{C\,i\,A}{3.6}\quad \text{with } i\text{ in mm/h},\; A\text{ in km}^2,\; Q\text{ in m}^3/\text{s}\qquad \left(\frac{1}{3.6} = 0.2778\right)$$

$$Q = 0.00278\,C\,i\,A_{\text{ha}}\quad \text{with } i\text{ in mm/h},\; A_{\text{ha}}\text{ in hectares } (1\text{ ha} = 10^4\text{ m}^2)$$

$$Q_{\text{US}} = C\,i\,A_{\text{acre}}\quad \text{with } i\text{ in in./h},\; A_{\text{acre}}\text{ in acres},\; Q_{\text{US}}\text{ in ft}^3/\text{s}\ (\text{since } 1\text{ acre}\cdot\text{in./h} = 1.008\text{ ft}^3/\text{s})$$

For mixed-surface plant sites, compute an area-weighted **composite runoff coefficient**:

$$C_{\text{comp}} = \frac{\sum C_j A_j}{\sum A_j}$$

Typical values of $C$: roofs and concrete/asphalt paving **$0.75\text{–}0.95$**, compacted gravel yards **$0.35\text{–}0.60$**, and landscaped lawns/grass **$0.10\text{–}0.35$**. Once peak $Q$ is known, circular storm sewers and open drainage trenches are sized by **Manning's equation** ($Q = \frac{1}{n} A R_h^{2/3} S^{1/2}$; see [[Open Channel Flow and Flow Measurement]] and [[Pipe Flow, Losses and Networks]]).

### 3.2 API and CPI oil-water gravity separators

Compressor condensate, washdown bays, and turbine lube-oil sumps discharge free oil droplets suspended in water. A gravity oil-water separator slows the horizontal flow long enough for buoyant oil droplets to rise to the top surface before the water exits beneath a retention baffle.

![[ipe-water-04-api-separator-wastewater-train.png|680]]
*Fig. 4. (a) API 421 gravity oil-water separator showing horizontal plug flow ($v_h$), Stokes rise trajectory ($v_t$) of a $150\ \mu\text{m}$ droplet, surface skimmer, and underflow retention baffle. (b) Five-stage industrial and municipal wastewater treatment train with anaerobic sludge digestion and biogas ($\text{CH}_4$) recovery.*

According to **API Publication 421**, an unassisted gravity separator is designed to capture free oil globules of diameter **$d = 0.015\text{ cm}$ ($150\ \mu\text{m}$)** or larger using **Stokes' Law** for terminal rise velocity $v_t$:

$$v_t = \frac{g\,d^2\,(\rho_w - \rho_o)}{18\,\mu_w} = \frac{g\,d^2\,\gamma_w (SG_w - SG_o)}{18\,\mu_w g} = \frac{g\,d^2\,(SG_w - SG_o)}{18\,\nu_w}$$

where $\rho_w, \rho_o$ are water and oil densities ($\text{kg/m}^3$), $\mu_w$ is water dynamic viscosity ($\text{Pa}\cdot\text{s}$), and $\nu_w = \mu_w/\rho_w$ ($\text{m}^2/\text{s}$).

To prevent turbulent eddies from re-entraining separated oil and to ensure plug flow, **API 421** enforces four design criteria:
1. **Maximum horizontal flow velocity:** $v_h \le \min\!\left(15\,v_t,\; 3\text{ ft/min} = 0.914\text{ m/min}\right)$.
2. **Minimum cross-sectional area:** $A_c = B\,d_s \ge Q / v_h$, where $B$ is channel width and $d_s$ is liquid depth ($0.9\text{–}2.4\text{ m}$, i.e., $3\text{–}8\text{ ft}$).
3. **Required horizontal plan surface area:** $A_h = B\,L = F\,\dfrac{Q}{v_t}$, where $F$ is the API turbulence and short-circuiting factor ($1.2\text{–}1.8$, increasing with $v_h/v_t$).
4. **Channel proportions:** Length-to-width ratio **$L/B \ge 5:1$**, and depth-to-width ratio **$d_s / B = 0.3\text{–}0.5$**.

**Corrugated Plate Interceptor (CPI) enhancement:** When plant footprint is tight, a **CPI separator** inserts packs of closely spaced, inclined ($45^\circ\text{–}60^\circ$) corrugated oleophilic plates inside the tank. Instead of rising through $1\text{–}2\text{ m}$ of full tank depth, an oil droplet only needs to rise a few centimeters to hit the underside of a plate, cutting required separator plan area by $60\text{–}80\%$ and capturing droplets down to $40\text{–}60\ \mu\text{m}$. Neither API nor CPI units break chemically stabilized oil-water emulsions; emulsions require dissolved air flotation (DAF) or chemical demulsification.

> [!example] Worked Example 5. Rational Method Storm Runoff and API 421 Oil-Water Separator Sizing
> *(Board-format drainage and oily effluent sizing problem built on Sections 3.1–3.2)*
>
> **(a)** An industrial plant site has a total area of $A = 2.4\text{ ha}$, consisting of $60\%$ roofs and asphalt paving ($C = 0.85$) and $40\%$ gravel/landscaped yard ($C = 0.30$). For a design storm intensity of $i = 110\text{ mm/h}$, calculate the composite runoff coefficient $C_{\text{comp}}$ and peak stormwater flow $Q_{\text{storm}}$ ($\text{m}^3/\text{s}$ and $\text{L/s}$).
> **(b)** The plant's washdown bay discharges $Q_w = 0.025\text{ m}^3/\text{s}$ ($1.50\text{ m}^3/\text{min}$) of oily wastewater at $25\ ^\circ\text{C}$ ($\rho_w = 1,000\text{ kg/m}^3$, $\mu_w = 0.890\times 10^{-3}\text{ Pa}\cdot\text{s}$, $SG_o = 0.86$). Using API 421 criteria for $d = 0.015\text{ cm}$ ($150\ \mu\text{m}$) droplets and turbulence factor $F = 1.35$, find the Stokes rise velocity $v_t$ ($\text{m/min}$), select channel width $B$ and depth $d_s$ satisfying $d_s/B \in [0.3, 0.5]$ and $v_h \le \min(15 v_t, 0.914\text{ m/min})$, and find the required separator length $L$.
>
> **Basis:** Rational Method ($1\text{ ha} = 10,000\text{ m}^2$); Stokes' law with $g = 9.81\text{ m/s}^2$; API Publication 421 bounds.
>
> **Step 1. Composite runoff coefficient and peak storm flow.**
> $$C_{\text{comp}} = 0.60(0.85) + 0.40(0.30) = 0.510 + 0.120 = 0.630$$
> $$Q_{\text{storm}} = C_{\text{comp}}\left(\frac{i}{3.6 \times 10^6}\right)(A_{\text{ha}} \times 10^4) = 0.630\left(\frac{110\text{ mm/h}}{3,600,000\text{ mm}\cdot\text{s/(m}\cdot\text{h)}}\right)(2.4 \times 10^4\text{ m}^2) = 0.4620\text{ m}^3/\text{s} = 462.0\text{ L/s}$$
>
> **Step 2. Stokes terminal rise velocity $v_t$ for $d = 1.5 \times 10^{-4}\text{ m}$.**
> $$\rho_o = SG_o \rho_w = 0.86(1,000\text{ kg/m}^3) = 860\text{ kg/m}^3$$
> $$v_t = \frac{g\,d^2\,(\rho_w - \rho_o)}{18\,\mu_w} = \frac{(9.81\text{ m/s}^2)(1.5\times 10^{-4}\text{ m})^2(1,000 - 860\text{ kg/m}^3)}{18(0.890\times 10^{-3}\text{ Pa}\cdot\text{s})} = 0.001929\text{ m/s} = 0.1157\text{ m/min}$$
>
> **Step 3. Check API 421 horizontal velocity cap and choose cross-section.**
> $$15\,v_t = 15(0.1157\text{ m/min}) = 1.736\text{ m/min}, \qquad \text{absolute limit} = 0.914\text{ m/min}$$
> So $v_h \le 0.914\text{ m/min}$ governs. Minimum cross-sectional area:
> $$A_{c,\min} = \frac{Q_w}{v_{h,\max}} = \frac{1.50\text{ m}^3/\text{min}}{0.914\text{ m/min}} = 1.641\text{ m}^2$$
> Choose width $B = 2.0\text{ m}$ and depth $d_s = 0.90\text{ m}$ ($A_c = 1.80\text{ m}^2$):
> $$d_s/B = 0.90/2.0 = 0.45\ (\text{within } 0.3\text{–}0.5), \qquad v_h = \frac{1.50}{1.80} = 0.8333\text{ m/min}\ (< 0.914\text{ m/min})$$
>
> **Step 4. Required plan area $A_h$ and length $L$.**
> $$A_h = F\,\frac{Q_w}{v_t} = 1.35\left(\frac{1.50\text{ m}^3/\text{min}}{0.1157\text{ m/min}}\right) = 17.50\text{ m}^2$$
> $$L_{\text{req}} = \frac{A_h}{B} = \frac{17.50\text{ m}^2}{2.0\text{ m}} = 8.75\text{ m}$$
> Check API 421 minimum length-to-width ratio ($L \ge 5B$):
> $$L_{\min} = 5(2.0\text{ m}) = 10.00\text{ m} > 8.75\text{ m} \implies \text{use } L = 10.0\text{ m}$$
>
> > [!success] Answer
> > (a) $C_{\text{comp}} = 0.630$, $Q_{\text{storm}} = 0.462\text{ m}^3/\text{s}$ ($462\text{ L/s}$); (b) $v_t = 0.1157\text{ m/min}$, channel $B = 2.0\text{ m} \times d_s = 0.90\text{ m}$ ($v_h = 0.833\text{ m/min}$), and $L = 10.0\text{ m}$ (governed by $L \ge 5B$).

### 3.3 Industrial and sewage wastewater treatment train

Sanitary and organic industrial wastewater undergoes physical, biological, and chemical unit processes before discharge (biological oxygen demand $\text{BOD}_5$, $\text{COD}$, and the Streeter-Phelps river sag balance are derived in [[Water and Environmental Chemistry]]):

1. **Preliminary treatment (Screening and Grit Chambers):** Coarse bar screens catch rags and plastics. **Grit chambers** slow the sewage just enough to settle heavy mineral sand and gravel while keeping lighter organic solids suspended for downstream biological treatment. In standard grit chamber design, the **maximum horizontal flow velocity is kept near $1\text{ ft/s}$ ($0.30\text{ m/s}$)** *(standard sanitary engineering design)*.
2. **Primary clarification and chemical sedimentation:** Settling basins retain sewage for $1.5\text{–}2.5\text{ h}$ to drop $50\text{–}65\%$ of suspended solids. When chemical precipitation is needed to speed sedimentation of sewage, **lime ($\text{Ca(OH)}_2$)** is the chemical most commonly added *(Machine Design Reviewer, p. 104; standard sanitary engineering)*.
3. **Secondary (biological) treatment:** Most of the bacteria active in sewage treatment are **saprophytic** (non-pathogenic microorganisms that feed on dead organic matter). Three aerobic biological reactors oxidize dissolved and colloidal organics:
   - **Activated sludge:** Suspended bacterial floc aerated in an aeration tank, followed by a secondary clarifier that returns active sludge (RAS) and wastes excess biomass (WAS) *(Machine Design Reviewer, p. 104)*.
   - **Biological (trickling) filters:** A packed bed of crushed rock or plastic media over which settled sewage is distributed so attached biofilm oxidizes the waste *(Machine Design Reviewer, p. 104)*.
   - **Intermittent sand filters:** Beds of graded sand dosed intermittently with settled sewage; they are primarily used to **oxidize putrescible organic matter** into stable nitrates and humus while straining fine solids *(standard sanitary engineering)*.
4. **Relative stability:** A measure of effluent condition, defined as the **ratio of oxygen available (as dissolved oxygen, nitrites, and nitrates) to the total oxygen required for complete stabilization of sewage** *(standard sanitary engineering)*. At $20\ ^\circ\text{C}$, an effluent retaining its methylene-blue indicator color for $4\text{ days}$ reaches roughly $60\%$ relative stability ($20\text{ days}$ corresponds to $\sim 99\%$).
5. **Sludge thickening, anaerobic digestion, and dewatering:** Sludge from primary and secondary clarifiers passes to **sludge concentrators (thickeners)**, then into sealed **anaerobic sludge digesters**, which stabilize volatile organic solids without oxygen and yield digester gas composed **mainly of methane ($\text{CH}_4$, typically $65\text{–}70\%$ by volume)** plus $\text{CO}_2$ *(Machine Design Reviewer, p. 104)*. Digested sludge is dewatered by **vacuum filtration** (most common mechanical method), centrifuges, or drying beds.
6. **Disinfection and industrial chemical polishing:** Secondary effluent passes into a **chlorination** contact tank; the quantity of chlorine required to satisfactorily chlorinate sewage is usually **$0\text{–}25\text{ ppm}$** (typically $5\text{–}20\text{ mg/L}$ depending on effluent quality) *(Capote & Mandawe, p. VII-21; standard sanitary engineering)*. Specialized industrial wastes also use **neutralization** to hold effluent pH between **$6\text{ and }8$**, **adsorption** on granular activated carbon (GAC), **dialysis / electrodialysis** for salt/chemical recovery, and **oxidation-reduction** for plating wastes *(Machine Design Reviewer, p. 104)*.

> [!tip] Quick fact
> **Wastewater Board Facts (Scan-Ready):**
> - **Grit chamber design velocity:** Maximum horizontal flow velocity $= \mathbf{1\text{ ft/s}\ (0.30\text{ m/s})}$.
> - **Chemical to speed sewage sedimentation:** **Lime**.
> - **Predominant bacteria in sewage:** **Saprophytic** (feed on dead organic matter).
> - **Intermittent sand filter purpose:** **Oxidize putrescible matter**.
> - **Sludge digestion gas:** Mainly **methane ($\text{CH}_4$)** ($\sim 65\text{–}70\%$).
> - **Chlorination dose for sewage:** **$0\text{–}25\text{ ppm}$**.
> - **Relative stability:** Ratio of **oxygen available to oxygen required** for stabilization of sewage.

> [!example] Worked Example 6. Grit Chamber Sizing, Effluent Chlorination, and Utility Tank Conversions
> *(Board-format wastewater and plant utility calculations built on Sections 1.1 and 3.3)*
>
> **(a)** A rectangular grit chamber treats a peak wastewater flow of $Q = 0.18\text{ m}^3/\text{s}$ at a design horizontal velocity of $v_h = 0.30\text{ m/s}$ ($\approx 1\text{ ft/s}$) and liquid depth $d = 0.75\text{ m}$. Find the required chamber width $W$.
> **(b)** Treated plant effluent of $Q_{\text{eff}} = 2,500\text{ m}^3/\text{day}$ is disinfected at a chlorine dosage of $12\text{ ppm}$ ($\text{mg/L}$) using commercial calcium hypochlorite ($\text{Ca(OCl)}_2$) rated at $65\%$ available chlorine. Calculate the daily mass of pure chlorine ($\text{kg/day}$) and commercial calcium hypochlorite ($\text{kg/day}$).
> **(c)** A double-purpose plant water tank $18\text{ ft}$ wide, $24\text{ ft}$ long, and $4\text{ ft}$ deep is filled with water ($\gamma = 62.4\text{ lb/ft}^3$). Find the weight of water in **long tons** ($1\text{ long ton} = 2,240\text{ lb}$). Also convert a channel flow of $200\text{ mm} \times 300\text{ mm}$ moving at $2\text{ m/s}$ into $\text{ft}^3/\text{s}$.
>
> **Basis:** Steady open-channel continuity $Q = A v_h$; dilute water $\rho = 1,000\text{ kg/m}^3$ so $1\text{ ppm} = 1\text{ mg/L} = 1\text{ g/m}^3$; $1\text{ ft} = 0.3048\text{ m}$.
>
> **Step 1. Grit chamber cross-sectional area and width.**
> $$A_c = \frac{Q}{v_h} = \frac{0.18\text{ m}^3/\text{s}}{0.30\text{ m/s}} = 0.600\text{ m}^2$$
> $$W = \frac{A_c}{d} = \frac{0.600\text{ m}^2}{0.75\text{ m}} = 0.80\text{ m}$$
>
> **Step 2. Pure chlorine and commercial calcium hypochlorite mass rates.**
> $$\dot{m}_{\text{Cl}_2} = Q_{\text{eff}} \times \text{dose} = (2,500\text{ m}^3/\text{day})\left(12\frac{\text{g}}{\text{m}^3}\right)\left(\frac{1\text{ kg}}{1,000\text{ g}}\right) = 30.0\text{ kg/day}$$
> $$\dot{m}_{\text{hypo}} = \frac{\dot{m}_{\text{Cl}_2}}{0.65} = \frac{30.0\text{ kg/day}}{0.65} = 46.15\text{ kg/day}$$
>
> **Step 3. Water tank weight in long tons and channel flow in $\text{ft}^3/\text{s}$.**
> $$V_{\text{tank}} = (18\text{ ft})(24\text{ ft})(4\text{ ft}) = 1,728\text{ ft}^3$$
> $$W_{\text{long tons}} = \frac{(1,728\text{ ft}^3)(62.4\text{ lb/ft}^3)}{2,240\text{ lb/long ton}} = \frac{107,827.2\text{ lb}}{2,240} = 48.14\text{ long tons}$$
> $$Q_{\text{chan}} = (0.200\text{ m})(0.300\text{ m})(2.0\text{ m/s}) = 0.120\text{ m}^3/\text{s}$$
> $$Q_{\text{chan,ft}^3/\text{s}} = \frac{0.120\text{ m}^3/\text{s}}{(0.3048\text{ m/ft})^3} = 4.238\text{ ft}^3/\text{s}$$
>
> > [!success] Answer
> > (a) Grit chamber width $W = 0.80\text{ m}$; (b) $30.0\text{ kg/day}$ pure $\text{Cl}_2$, $46.2\text{ kg/day}$ commercial $\text{Ca(OCl)}_2$; (c) $48.1\text{ long tons}$ of water; $4.24\text{ ft}^3/\text{s}$.

---

## 4. Self-checks

> [!question]- 1. Why does a surface centrifugal pump fail above roughly 7.6 m (25 ft) suction lift even if its impeller can generate 80 m of discharge head?
> > [!success]- Answer
> > Suction lift relies on atmospheric pressure ($10.33\text{ m}$ of water at sea level) pushing water up the suction pipe into a low-pressure eye. Once static lift, friction head, velocity head, and water vapor pressure plus $\text{NPSH}_R$ are subtracted, pressure at the impeller eye drops to vapor pressure above $\sim 7.6\text{ m}$ and causes cavitation. High discharge head only occurs *after* the impeller receives liquid; it cannot pull water higher on the suction side.

> [!question]- 2. An engineer sizes a hydropneumatic tank using gauge pressures ($P_{\min} = 280\text{ kPa}$, $P_{\max} = 420\text{ kPa}$) instead of absolute pressures, with $P_{\text{pre}} = P_{\min}$. Is the calculated tank volume too large or dangerously too small, and by how much?
> > [!success]- Answer
> > Dangerously too small. Using gauge pressures gives a false drawdown factor $\text{DF}_{\text{gauge}} = 1 - 280/420 = 0.3333$, whereas the true absolute-pressure drawdown factor is $\text{DF}_{\text{abs}} = 1 - 381.325/521.325 = 0.2686$. Dividing $V_d$ by $0.3333$ instead of $0.2686$ yields a tank $19.4\%$ smaller than required and forces the booster pump to short-cycle.

> [!question]- 3. Why must dead storage be preserved in a plant reservoir instead of placing the supply outlet flush with the tank floor?
> > [!success]- Answer
> > Placing the outlet above the bottom traps silt, rust flakes, and settled sludge inside the dead storage zone instead of drawing abrasive grit into booster pumps, heat exchangers, and RO cartridges. It also ensures pump suction nozzles stay submerged without vortex air entrainment.

> [!question]- 4. A data center server room contains energized racks worth millions of pesos. Why would a deluge sprinkler system be a poor choice compared with a pre-action system (or clean gaseous agent)?
> > [!success]- Answer
> > A deluge system uses open heads and floods the entire room the instant a detector trips. A **pre-action** sprinkler system keeps air in the overhead pipes behind a closed valve and requires *both* detector activation and thermal fusion of an individual sprinkler head (or uses a gaseous clean agent), preventing accidental water release on live electronics from a bumped head or false smoke alarm.

> [!question]- 5. A listed $1,000\text{ gpm}$ @ $100\text{ psi}$ fire pump delivers $152\text{ psi}$ at churn (closed discharge valve) and $70\text{ psi}$ at $1,500\text{ gpm}$. Does it pass NFPA 20?
> > [!success]- Answer
> > No. At $150\%$ flow ($1,500\text{ gpm}$), $70\text{ psi} \ge 65\text{ psi}$ passes, **but** at churn ($0\%$ flow), $152\text{ psi}$ exceeds the NFPA 20 maximum churn limit of $140\%$ of rated head ($140\text{ psi}$). High churn pressure risks overpressurizing valves and sprinkler fittings downstream.

> [!question]- 6. In an API 421 oil-water separator, why is horizontal velocity capped at $\min(15 v_t, 0.914\text{ m/min})$ even if making the tank longer would keep the detention time the same?
> > [!success]- Answer
> > Above $15 v_t$ or $0.914\text{ m/min}$ ($3\text{ ft/min}$), flow turbulence and shear eddies scour already-risen oil droplets back down into the bulk water stream and defeat gravity separation regardless of tank length.

> [!question]- 7. Why are grit chambers designed for a controlled velocity near $0.30\text{ m/s}$ ($1\text{ ft/s}$) rather than zero velocity like a primary clarifier?
> > [!success]- Answer
> > At $\sim 0.30\text{ m/s}$, dense inorganic sand and gravel ($\text{SG} \approx 2.65$) settle quickly to the bottom hopper while lighter organic solids ($\text{SG} \approx 1.02\text{–}1.2$) stay scoured in suspension and pass forward to the primary clarifier and biological reactors so the grit stays clean and non-putrescible for disposal.

---

## Board-Exam Solving Guide (Under 3 Minutes)

1. **Pattern 1: Hydropneumatic Pressure Tank Sizing & PME Rating**
   - **Spot it:** Gives booster flow $Q$, minimum run time $t_{\text{run}}$ (or drawdown $V_d$), cut-in $P_{\min}$, cut-out $P_{\max}$, and pre-charge $P_{\text{pre}}$ (or asks PME pneumatic tank design pressure).
   - **3-Minute Steps:**
     1. $V_d = Q \cdot t_{\text{run}}$.
     2. Add $P_{\text{atm}} = 101.325\text{ kPa}$ ($14.7\text{ psi}$) to *every* gauge pressure.
     3. $\text{DF} = P_{\text{pre,abs}}/P_{\min,\text{abs}} - P_{\text{pre,abs}}/P_{\max,\text{abs}}$ (reduces to $1 - P_{\min,\text{abs}}/P_{\max,\text{abs}}$ if $P_{\text{pre}} = P_{\min}$).
     4. $V_t = V_d / \text{DF}$. If asked for PME Code design pressure rating: $P_{\text{design}} = 2 \times P_{\max,\text{g}}$.
   - **Traps & conventions:** Never plug gauge pressures into Boyle's law. Keep PME Code design rating ($2\times$) separate from Boyle's law operating pressures.
   - **Sanity check:** $\text{DF}$ for typical building pressures ($250\text{–}450\text{ kPa(g)}$) lies between $0.20$ and $0.35$, so $V_t \approx 3\text{–}5 \times V_d$.

2. **Pattern 2: Overhead Tank with Dead Storage & Deep-Well Pump Power**
   - **Spot it:** Personnel count + per-capita rate ($150\text{–}300\text{ L/day}$), process flow, storage hours, dead storage $\%$, pumping shift hours, well lift + tank height + $h_f$.
   - **3-Minute Steps:**
     1. $V_{\text{day}} = (\text{pop} \times q_{\text{pc}})/1000 + V_{\text{proc}}$ in $\text{m}^3/\text{day}$.
     2. $V_{\text{active}} = V_{\text{day}} (t_{\text{reserve}}/24)$; $V_{\text{gross}} = V_{\text{active}} / (1 - f_{\text{dead}})$.
     3. $Q = V_{\text{day}} / (t_{\text{pump}} \times 3600)$ in $\text{m}^3/\text{s}$.
     4. $\text{TDH} = Z_{\text{lift}} + Z_{\text{tank}} + h_f$; $P_w = 9.81 Q (\text{TDH})$; divide by $\eta_p$ for $P_b$ and by $\eta_m$ for $P_{\text{in}}$.
   - **Traps & conventions:** Check whether dead storage $\%$ is given as $\%$ of **gross** volume ($V_{\text{gross}} = V_{\text{active}}/(1-f)$) or $\%$ of active volume ($V_{\text{gross}} = V_{\text{active}}(1+f)$). Verify pumping shift hours ($8\text{ h}$) vs. storage reserve hours ($12\text{ h}$).
   - **Sanity check:** $P_w \approx 10 Q H$ in $\text{kW}$; $P_{\text{in}} > P_b > P_w$.

3. **Pattern 3: NFPA 13/20/22 Fire Reserve Tank & Pump Curve Check**
   - **Spot it:** Hazard class (Light, OH1, OH2, EH1, EH2), density ($\text{gpm/ft}^2$), design area ($\text{ft}^2$), hose allowance, duration ($\text{min}$), or fire pump rated $Q_{\text{rated}}, H_{\text{rated}}$.
   - **3-Minute Steps:**
     1. $Q_{\text{sprink}} = \text{density} \times \text{area}$ (or use given balanced sprinkler flow).
     2. $Q_{\text{total}} = Q_{\text{sprink}} + Q_{\text{hose}}$.
     3. $V_{\text{reserve}} = Q_{\text{total}} \times t_{\text{duration}}$ (multiply gallons by $0.0037854$ for $\text{m}^3$).
     4. NFPA 20 bounds: $H_{\text{churn}} \le 1.40 H_{\text{rated}}$, $Q_{150\%} = 1.50 Q_{\text{rated}}$, $H_{150\%} \ge 0.65 H_{\text{rated}}$.
   - **Traps & conventions:** Do not forget to add the hose stream allowance ($100 / 250 / 500\text{ gpm}$) before multiplying by duration; check that churn pressure stays $\le 175\text{ psi}$ zone cap.
   - **Sanity check:** An OH2 system for $90\text{ min}$ lands around $45{,}000\text{–}60{,}000\text{ gal}$ ($170\text{–}230\text{ m}^3$).

4. **Pattern 4: Hazen-Williams Fire Main Head Loss**
   - **Spot it:** Pipe length $L$, internal diameter $D$, Hazen-Williams $C$ ($100, 120, 140, 150$), flow $Q$.
   - **3-Minute Steps:**
     1. Convert $Q$ to $\text{m}^3/\text{s}$ and $D, L$ to $\text{m}$ (or use $Q$ in $\text{gpm}$, $d$ in $\text{in.}$, $L$ in $\text{ft}$ for NFPA 13).
     2. SI: $h_f = 10.67 L Q^{1.852} / (C^{1.852} D^{4.87})$, then $\Delta p = 9.81 h_f$ ($\text{kPa}$).
     3. NFPA 13: $p/\text{ft} = 4.52 Q^{1.85} / (C^{1.85} d^{4.87})$, then $\Delta p = (p/\text{ft}) L_{\text{ft}}$ ($\text{psi}$).
   - **Traps & conventions:** Use inside diameter $D_i$, not nominal pipe size! Keep exponent pairs consistent ($10.67$ with $1.852$ in SI; $4.52$ with $1.85$ in NFPA English).
   - **Sanity check:** Fire main velocities typically fall in $2\text{–}5\text{ m/s}$; pressure loss is a few tenths of a psi per foot at $500\text{ gpm}$ in a $4\text{ in.}$ main.

5. **Pattern 5: Rational Method Runoff & API Oil-Water Separator**
   - **Spot it:** Areas with surface types ($C_j$), rainfall intensity $i$ ($\text{mm/h}$ or $\text{in./h}$), OR oily flow $Q_w$, $SG_o$, viscosity $\mu_w$, $150\ \mu\text{m}$ globules.
   - **3-Minute Steps:**
     1. $C_{\text{comp}} = \sum C_j A_j / \sum A_j$; $Q_{\text{storm}} = 0.00278\,C_{\text{comp}}\,i\,A_{\text{ha}}$ ($\text{m}^3/\text{s}$).
     2. Stokes rise: $v_t = g d^2 (\rho_w - \rho_o)/(18 \mu_w)$ ($\text{m/s}$, $\times 60$ for $\text{m/min}$).
     3. Cap $v_h \le \min(15 v_t, 0.914\text{ m/min})$; pick $B, d_s$ ($d_s/B \in [0.3, 0.5]$) so $Q_w/(B d_s) \le v_h$.
     4. $A_h = F Q_w / v_t$; $L = \max(A_h / B,\; 5B)$.
   - **Traps & conventions:** Convert $d = 0.015\text{ cm} = 1.5\times 10^{-4}\text{ m}$ before squaring in SI Stokes' law. Do not skip the $L \ge 5B$ geometric minimum.
   - **Sanity check:** Typical $v_t$ for $150\ \mu\text{m}$ crude/lube oil in ambient water is $0.08\text{–}0.15\text{ m/min}$ ($0.25\text{–}0.5\text{ ft/min}$).

6. **Pattern 6: Grit Chamber, Chlorination & Utility Tank Conversions**
   - **Spot it:** Grit chamber flow + $1\text{ ft/s}$ ($0.30\text{ m/s}$), sewage flow + ppm chlorine dose + $\%$ available $\text{Cl}_2$, or rectangular tank weight in long tons / channel $\text{ft}^3/\text{s}$.
   - **3-Minute Steps:**
     1. Grit width: $W = Q / (v_h d)$.
     2. Chlorine: $\dot{m}_{\text{Cl}_2} = Q_{\text{m}^3/\text{d}} \times \text{ppm} / 1000$ ($\text{kg/day}$); divide by purity fraction for commercial hypochlorite.
     3. Long tons: $(L \cdot W \cdot H\text{ in ft}^3) \times 62.4 / 2240$.
   - **Traps & conventions:** **Long ton $= 2,240\text{ lb}$**, **short ton $= 2,000\text{ lb}$**, **metric ton $= 1,000\text{ kg}$**. For chlorination, commercial $\text{Ca(OCl)}_2$ is only $65\text{–}70\%$ available chlorine, so always divide pure $\text{Cl}_2$ mass by available fraction.
   - **Sanity check:** $1\text{ m}^3$ of water weighs $1\text{ metric ton} \approx 0.984\text{ long ton}$; dividing pure $\text{Cl}_2$ by $0.65$ increases required chemical mass by $\sim 54\%$.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units & Notes |
|---|---|---|
| Total Dynamic Head (TDH) | $H = (Z_d - Z_s) + \dfrac{P_d - P_s}{\gamma} + \dfrac{V_d^2 - V_s^2}{2g} + h_f$ | $\text{m}$ ($\text{ft}$); $\gamma = 9.81\text{ kN/m}^3 = 62.4\text{ lb/ft}^3$ |
| Pump power chain | $P_w = \gamma Q H, \quad P_b = \dfrac{P_w}{\eta_p}, \quad P_{\text{in}} = \dfrac{P_b}{\eta_m}$ | $\text{kW}$ ($Q$ in $\text{m}^3/\text{s}$, $\gamma$ in $\text{kN/m}^3$) |
| Hydropneumatic tank (Boyle's law) | $V_t = \dfrac{V_d}{\dfrac{P_{\text{pre,abs}}}{P_{\min,\text{abs}}} - \dfrac{P_{\text{pre,abs}}}{P_{\max,\text{abs}}}}$ | $V_d = Q_{\text{pump}} t_{\text{run}}$; pressures MUST be absolute |
| PME Code pneumatic tank rating | $P_{\text{design}} = 2 \times P_{\max,\text{gauge}}$ | Vessel pressure rating $= 2\times$ max total dynamic pressure |
| Gross tank volume with dead storage | $V_{\text{gross}} = \dfrac{V_{\text{active}}}{1 - f_{\text{dead}}}$ | $f_{\text{dead}}$ = dead fraction of gross tank volume |
| NFPA 13/22 reserve tank | $V_{\text{reserve}} = (Q_{\text{sprink}} + Q_{\text{hose}}) \cdot t_{\text{duration}}$ | $Q_{\text{sprink}} \ge \text{density} \times \text{area}$; $1\text{ gal} = 3.7854\text{ L}$ |
| NFPA 20 pump curve bounds | $H_{\text{churn}} \le 1.40\,H_{\text{rated}}$; at $1.50\,Q_{\text{rated}}$, $H \ge 0.65\,H_{\text{rated}}$ | Sprinkler/standpipe pressure zone cap $= 175\text{ psi}$ |
| Hazen-Williams (SI) | $h_f = \dfrac{10.67\,L\,Q^{1.852}}{C^{1.852}\,D^{4.87}}$ | $L, D$ in $\text{m}$, $Q$ in $\text{m}^3/\text{s}$, $h_f$ in $\text{m}$ |
| Hazen-Williams (NFPA 13 English) | $p = \dfrac{4.52\,Q^{1.85}}{C^{1.85}\,d^{4.87}}$ | $p$ in $\text{psi/ft}$, $Q$ in $\text{gpm}$, $d$ in $\text{in.}$ |
| Rational Method (storm runoff) | $Q = 0.278\,C\,i\,A_{\text{km}^2} = 0.00278\,C\,i\,A_{\text{ha}}$ | $i$ in $\text{mm/h}$, $Q$ in $\text{m}^3/\text{s}$; US: $Q = C i A_{\text{acre}}$ ($\text{ft}^3/\text{s}$) |
| API 421 Stokes rise velocity | $v_t = \dfrac{g\,d^2\,(\rho_w - \rho_o)}{18\,\mu_w}$ | $d = 1.5\times 10^{-4}\text{ m}$ ($0.015\text{ cm}$), $\mu_w$ in $\text{Pa}\cdot\text{s}$ |
| API 421 separator plan area | $A_h = F\,\dfrac{Q}{v_t}$, $\quad v_h \le \min(15\,v_t,\; 0.914\text{ m/min})$ | $L \ge 5B$, $d_s/B = 0.3\text{–}0.5$, $d_s = 0.9\text{–}2.4\text{ m}$ |
| Grit chamber area | $A_c = \dfrac{Q}{v_h}$, $\quad v_h \approx 0.30\text{ m/s}\ (1\text{ ft/s})$ | Settling sand/grit while keeping organics suspended |
| Effluent chlorine dosing | $\dot{m}_{\text{Cl}_2} = \dfrac{Q_{\text{m}^3/\text{d}} \times \text{dose (ppm)}}{1,000}$ | $\text{kg/day}$; divide by available $\text{Cl}_2$ fraction for hypochlorite |

---

## Appendix B. Board traps

1. **Gauge pressures inside Boyle's law:** Plugging gauge pressures instead of $P_{\text{gauge}} + 101.325\text{ kPa}$ ($14.7\text{ psi}$) into the hydropneumatic drawdown equation under-sizes the tank by $15\text{–}25\%$.
2. **PME Code $2\times$ pressure rule vs. operating pressure:** The Philippine Mechanical Engineering Code $2\times$ factor defines the **vessel structural design pressure rating** rather than the operating cut-out switch pressure.
3. **Long ton vs. short ton vs. metric ton:** Water tank weight questions frequently ask for **long tons** ($2,240\text{ lb}$); using $2,000\text{ lb}$ (short ton) or $2,205\text{ lb}$ ($1,000\text{ kg}$) misses the keyed option.
4. **Physical vs. chemical water characteristics:** **Hardness** ($\text{Ca}^{2+}, \text{Mg}^{2+}$) is a **chemical** property; turbidity, color, and suspended/dissolved solids are **physical** properties.
5. **Piezometric surface vs. water table:** The water level across artesian (confined) wells defines the **piezometric surface**; the **water table** applies only to unconfined aquifers at atmospheric pressure.
6. **Jackson turbidimeter units:** The Jackson candle turbidimeter reads directly in **ppm** (JTU), whereas modern electronic nephelometers report NTU.
7. **PD 1185 vs. RA 9514 and Halon 1301:** Older reviewers cite PD 1185 and Halon 1301 ($\text{CBrF}_3$); current Philippine law is **RA 9514** and Halon 1301 is phased out for new installations under the Montreal Protocol.
8. **Horizontal channel typo ($1,524\text{ m}$ vs. $1,524\text{ mm}$):** Labra's summary sheet prints `1524 M` for horizontal channel length; the actual NFPA/Fire Code storage rule is **$1,524\text{ mm}$ ($5\text{ ft}$ / $1.524\text{ m}$)**.
9. **Forgetting hose stream allowance in fire reserve tanks:** Sizing an NFPA 22 fire tank from sprinkler density $\times$ area alone omits the mandatory **hose stream allowance** ($100 / 250 / 500\text{ gpm}$).
10. **Nominal pipe size vs. inside diameter in Hazen-Williams:** A $4\text{ in.}$ Schedule 40 pipe has $d_i = 4.026\text{–}4.028\text{ in.}$ ($102.3\text{ mm}$); using nominal size on Sch 80 or larger steel pipes shifts $d^{4.87}$ noticeably.
11. **Aeration vs. deaeration:** Raw-water **aeration** adds $\text{O}_2$ to strip $\text{CO}_2/\text{H}_2\text{S}$ and precipitate iron; boiler-feed **deaeration** strips $\text{O}_2$ to stop pitting corrosion.
12. **Commercial chlorine purity:** A $12\text{ ppm}$ $\text{Cl}_2$ dose refers to **available $\text{Cl}_2$**; dosing with $65\%$ calcium hypochlorite requires dividing $\dot{m}_{\text{Cl}_2}$ by $0.65$.

---

## Appendix C. Source index

| Source | Pages / Slides | Where Used in This Pack |
|---|---|---|
| **Labra, *Industrial Plant Engineering Reviewer*** | pp. 6–8 (Pumps, Deep Well Pumps, Suction Lift) | Section 1.2 (pump types, suction lift table, TDH) |
| **Labra, *Industrial Plant Engineering Reviewer*** | p. 31 (Fire Protection System) | Sections 2.1–2.3 (fire & commodity classes, storage types, sprinkler types, dry standpipe, Halon 1301, PD 1185) |
| **Capote & Mandawe, *Industrial Plant Engineering Reviewer*** | pp. III-1 to III-6 (Ch. 3 Pumps) | Section 1.2 (deep well pumps, heads, power chain) |
| **Capote & Mandawe, *Industrial Plant Engineering Reviewer*** | p. VII-21 (Ch. 7 Dictionary) | Section 3.3 (chlorination definition) |
| **PME Code PIPE Slides** | slides 31, 83–95 | Sections 1.3 ($2\times$ pneumatic tank pressure), 2.1–2.3 ($15\text{ m}$ business sprinkler, $46\text{ m}$ travel, $175\text{ psi}$ zone cap, standpipe limits, $\text{CO}_2$/foam/wet chemical) |
| **Machine Design Reviewer** | p. 104 (Water Pollution & Chemical Processes) | Sections 1.4 and 3.3 (coagulation, flocculation, GAC, trickling filter, activated sludge, anaerobic digestion, vacuum filtration, neutralization, dialysis) |
| **NFPA 13, 14, 20, 22; RA 9514; API 421** | Design standards & codes | Sections 1.3, 2.1–2.4, 3.1–3.2 (Boyle's law tank sizing, NFPA density/area & pump curve, Hazen-Williams, Rational Method, API separator) |

---

[^ra9514]: Older local review sheets *(Labra, p. 31)* cite Presidential Decree No. 1185 (PD 1185) as the Fire Code of the Philippines. PD 1185 was repealed and superseded by **Republic Act No. 9514** (*Revised Fire Code of the Philippines of 2008*).
[^halon]: Labra *(p. 31)* spells Halon 1301 as "BROMOTROFLOURROMETHANE." The correct chemical name is **bromotrifluoromethane ($\text{CBrF}_3$)**; Halon 1301 has been phased out for new fire-protection installations under the Montreal Protocol due to ozone depletion.
[^labra-channel]: Labra *(p. 31)* prints `1524 M` for the horizontal channel definition and `not under 3,650 mm` in some text transcripts of Storage Type 2. Direct inspection of the source sheet confirms Storage Type 2 is **not over $3,650\text{ mm}$** for piles with horizontal channels, and the standard NFPA/Fire Code horizontal channel threshold is **$1,524\text{ mm}$ ($5\text{ ft}$ / $1.524\text{ m}$)**, not $1,524\text{ m}$.
[^hw-exp]: Standard hydraulics textbooks *(Cengel & Cimbala; Prime Pocket Reference)* write the SI Hazen-Williams exponent as $1.852$ ($10.67 L Q^{1.852}/(C^{1.852} D^{4.87})$), whereas NFPA 13 prints $1.85$ in its English formula ($p = 4.52 Q^{1.85}/(C^{1.85} d^{4.87})$). The two expressions agree to within $0.3\%$ at typical fire main flows.
