---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Industrial Plant Engineering
topic: "Steam distribution, piping & steam traps"
subtopic:
  - "Pipes & fittings"
  - "Materials handling & industrial equipment"
concepts:
  - Energy audit levels 1, 2, and 3 (ASHRAE Standard 211)
  - Philippine Energy Efficiency and Conservation Act (RA 11285)
  - ISO 50001 Energy Management System (PDCA, EnB, EnPI, SEU)
  - Steam pipe warm-up condensate load
  - Condensate return and steam trap optimization
  - Flash steam recovery fraction
  - Boiler continuous blowdown heat recovery
  - Waste heat recovery: recuperators, regenerators, heat pipes, and economizers
  - Breakdown, preventive (PM), and predictive maintenance (PdM)
  - P-F interval curve and PdM diagnostics (vibration, IR thermography, ultrasound, oil analysis)
  - Reliability-Centered Maintenance (RCM)
  - Total Productive Maintenance (TPM) and Six Big Losses
  - Overall Equipment Effectiveness (OEE = A x P x Q)
  - MTBF, MTTR, failure rate, and inherent vs. operational availability
  - Computerized Maintenance Management Systems (CMMS)
sources:
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 18 Piping System, pp. 623-627"
  - "Capote & Mandawe, Industrial Plant Engineering, Ch. 1 Heat Transfer, pp. 1-42 to 1-46"
  - "Republic Act No. 11285 (Energy Efficiency and Conservation Act), Sec. 19-22; DOE DC2023-12-0037"
  - "ASHRAE Standard 211-2018 (Commercial Building Energy Audits) & ISO 50001:2018 (EnMS Clauses 4-10)"
  - "Cengel & Boles, Thermodynamics: An Engineering Approach, 8e SI, Ch. 5 & Table A-5 (IAPWS-IF97)"
  - "Spirax Sarco, The Steam and Condensate Loop; US DOE Improving Steam System Performance & Waste Heat Recovery"
  - "Heizer & Render, Operations Management, Ch. 17; Moubray, RCM II; Nakajima, Introduction to TPM"
status: unread
board-subject: PIPE
tags:
  - Steam-distribution-piping-and-steam-traps
  - Pipes-and-fittings
  - Materials-handling-and-industrial-equipment
  - energy-management
  - plant-maintenance
semester: 4th Year - 2nd Semester
needs:
  - "[[Piping Systems]]"
  - "[[Steam Power Plant Layout, Circuits and Components]]"
  - "[[Managing Engineering Operations and Innovation]]"
---

# Industrial Energy Management and Maintenance Engineering

> [!abstract] Overview
> - **Section 1** covers industrial energy management frameworks: ASHRAE Levels 1, 2, and 3 energy audits, Philippine RA 11285 compliance, and the ISO 50001 PDCA cycle, with Worked Example 1 on plant energy baselines and payback.
> - **Section 2** treats steam system optimization: pipe warm-up condensate loads (Worked Example 2), condensate return recovery, flash steam recovery (Worked Example 3), and boiler blowdown heat recovery (Worked Example 4).
> - **Section 3** classifies waste heat recovery equipment: recuperators, regenerators, heat pipes, and economizers, with Worked Example 5 on recuperator sizing and acid dew-point limits.
> - **Section 4** covers maintenance strategies from breakdown and preventive maintenance to predictive diagnostics (vibration, infrared thermography, ultrasound, oil analysis), the P-F interval curve, and Reliability-Centered Maintenance (RCM).
> - **Section 5** develops TPM, the Six Big Losses, Overall Equipment Effectiveness ($\text{OEE} = A \times P \times Q$), MTBF/MTTR/Availability distinctions, and CMMS workflows, with Worked Example 6.
> - **Sections 6 and following** provide folded self-checks, the 3-Minute Board-Exam Solving Guide, and Appendices A to C.

**Sources.** Steam piping definitions and heat-transfer problem styles follow Capote & Mandawe, *Power Plant Engineering Reviewer*, Ch. 18 (pp. 623–627) and *Industrial Plant Engineering*, Ch. 1 (pp. 1-42 to 1-46). Steam properties come from IAPWS-IF97 (matching Cengel & Boles, *Thermodynamics*, 8e SI, Table A-5). Energy audit tiers, ISO 50001, and Philippine statutory rules follow ASHRAE Standard 211-2018, ISO 50001:2018 (Clauses 4–10), and Republic Act No. 11285 (Sec. 19–22). Maintenance strategies, RCM, TPM, OEE, and steam-trap recovery equations follow Heizer & Render (*Operations Management*, Ch. 17), Moubray (*RCM II*), Nakajima (*TPM*), and Spirax Sarco / US DOE steam engineering manuals.

**How to read this pack.** Sections 1 and 4 are conceptual and procedural, built around comparison tables and diagnostic rules. Sections 2, 3, and 5 carry the core board calculations: pipe warm-up condensation, flash-steam mass fraction, blowdown heat recovery, recuperator effectiveness/LMTD, and OEE/availability arithmetic. Work through each physical picture before memorizing its equation.

**Assumed background.** Pipe schedules, valves, and steam traps from [[Piping Systems]]; boiler, economizer, and deaerator placement from [[Steam Power Plant Layout, Circuits and Components]]; basic exponential reliability ($R = e^{-\lambda t}$), series/parallel availability, and introductory OEE from [[Managing Engineering Operations and Innovation]].

---

## 1. Energy audits, RA 11285 and ISO 50001

In an industrial facility, fuel bills, electric utility meters, and steam flow gauges sit across separate cost centers, so energy waste hides inside routine production costs. An **energy management program** measures where energy enters, tracks how much useful product leaves per gigajoule spent, and sets systematic engineering controls to cut losses without hurting output or safety.

### 1.1 Energy audit levels (ASHRAE Standard 211 / RA 11285)

> [!info] Energy audit
> An **energy audit** is a systematic inspection, survey, and engineering analysis of energy flows in a facility to identify where energy is consumed, quantify losses, and recommend economically justified **Energy Conservation Measures (ECMs)** *(ASHRAE Standard 211-2018, Sec. 3–5; RA 11285, Sec. 4)*.

Audits progress through three standardized depths so plant management does not pay for detailed metering and simulation until a preliminary check proves the savings potential exists.

| Audit Level | Common Name | Data & Field Work | Deliverables & Cost Accuracy | Typical Use |
|---|---|---|---|---|
| **Level 1** | Walk-Through Analysis (Preliminary) | 12–36 months of utility bills; floor-area/production benchmarking; brief visual tour & operator interviews | Energy Use Intensity (EUI) baseline; list of no-cost/low-cost operational fixes; rough order-of-magnitude costs ($\pm 20\text{--}30\%$) | Screening multiple plants; quick operational wins *(ASHRAE 211, Sec. 5.1)* |
| **Level 2** | Energy Survey & Engineering Analysis | Detailed end-use breakdown (motors, boilers, HVAC, lighting, compressed air); spot measurements (clamp meters, flue gas analyzer, IR gun) | Prioritized ECM list with engineering savings calculations, simple payback period (SPP), ROI, and life-cycle cost ($\pm 10\text{--}15\%$) | Annual capital budgeting; statutory compliance audits *(ASHRAE 211, Sec. 5.2)* |
| **Level 3** | Investment-Grade Audit (IGA) / Detailed Capital Analysis | Extended temporary sub-metering and data logging over weeks; calibrated computer energy simulation; vendor/contractor bids | Bankable savings projections, sensitivity and risk analysis, detailed engineering scope ($\pm 5\%$ uncertainty) | Major boiler/chiller retrofits, cogeneration, ESCO performance contracts *(ASHRAE 211, Sec. 5.3)* |

![[ipe-energy-01-audit-levels-iso50001.png|700]]
*Figure 1. Left: progressive scope and precision across ASHRAE Levels 1, 2, and 3 energy audits. Right: ISO 50001 Plan-Do-Check-Act continual improvement loop. Drawn for this pack after ASHRAE Standard 211-2018 and ISO 50001:2018.*

> [!tip] Quick fact
> - **Energy Use Intensity (EUI)** normalizes annual energy consumption by gross floor area ($\text{kWh/m}^2\cdot\text{yr}$ or $\text{MJ/m}^2\cdot\text{yr}$); **Specific Energy Consumption (SEC)** normalizes by physical output ($\text{GJ/tonne}$ or $\text{kWh/unit}$).
> - **Simple Payback Period (SPP)** $= \dfrac{\text{Capital Cost (CAPEX)}}{\text{Annual Net Cost Savings}}$; industrial plants typically target $\text{SPP} \le 2\text{--}3\ \text{years}$ for Level 2 retrofits.

### 1.2 Philippine Energy Efficiency and Conservation Act (RA 11285)

In the Philippines, industrial energy management is governed by **Republic Act No. 11285** (enacted 2019), enforced by the Department of Energy (DOE). Under RA 11285 and its initial Implementing Rules and Regulations (IRR), energy-intensive facilities are classified as **Designated Establishments (DEs)** *(RA 11285, Sec. 19–22)*:

1. **Type 1 Designated Establishments:** Under the original statutory text, facilities consuming **500,000 to 4,000,000 kWh equivalent** per year must submit annual energy consumption and conservation reports, undergo periodic energy audits, and appoint a **Certified Energy Conservation Officer (CECO)** *(RA 11285, Sec. 19–20)*.
2. **Type 2 Designated Establishments:** Facilities consuming **more than 4,000,000 kWh equivalent** per year must implement a formal Energy Management System (ISO 50001 or equivalent), submit regular energy audits, and employ a **Certified Energy Manager (CEM)** *(RA 11285, Sec. 19–20)*.

> [!note] Statutory vs. updated DOE circular tiers
> The statutory text of RA 11285 specifies the 500,000–4,000,000 kWh (Type 1) and $> 4{,}000{,}000\ \text{kWh}$ (Type 2) thresholds. Subsequent DOE issuances (such as *DOE DC2023-12-0037*) adjusted operational reporting tiers by sector. On board-law questions citing RA 11285 directly, use the statutory thresholds and the CECO (Type 1) vs. CEM (Type 2) distinction unless the problem states a newer circular.

### 1.3 ISO 50001 Energy Management System (EnMS)

> [!info] ISO 50001 EnMS
> **ISO 50001** specifies requirements for establishing, implementing, maintaining, and improving an **Energy Management System (EnMS)** using the **Plan-Do-Check-Act (PDCA)** cycle *(ISO 50001:2018, Clauses 4–10)*.

Three core ISO 50001 metrics anchor every plant energy review *(ISO 50001:2018, Clauses 3.4 & 6.3–6.5)*:
- **Significant Energy Use (SEU):** Equipment or processes accounting for substantial energy consumption and offering considerable potential for improvement (for example, steam boilers, compressed-air headers, or chillers).
- **Energy Baseline (EnB):** A quantitative reference period against which post-ECM performance is compared, normalized for relevant variables such as production volume or ambient weather.
- **Energy Performance Indicator (EnPI):** A measurable value of energy efficiency or intensity (such as $\text{kWh/tonne}$ clinker or $\text{kg steam}/\text{kg fuel}$) tracked to verify improvement.

> [!tip] Quick fact
> **Conversion factors for plant energy audits:** $1\ \text{kWh} = 3{,}600\ \text{kJ} = 0.0036\ \text{GJ}$; $1\ \text{tonne of oil equivalent (toe)} = 41.868\ \text{GJ} \approx 11{,}630\ \text{kWh}$ (IEA standard).

> [!example] Worked Example 1. Plant Energy Baseline, RA 11285 Tier, and ECM Payback
> An industrial food-processing plant with $4{,}500\ \text{m}^2$ floor area produces $18{,}000\ \text{tonnes/yr}$ of product. Annual utility records show $3{,}200{,}000\ \text{kWh}$ of grid electricity at $\text{PHP } 8.50/\text{kWh}$ and $420{,}000\ \text{L}$ of Bunker C fuel oil ($\rho = 0.96\ \text{kg/L}$, $\text{HHV} = 41{,}800\ \text{kJ/kg}$) at $\text{PHP } 48.00/\text{L}$. A Level 2 audit proposes VFD fan/pump retrofits and steam-trap rehabilitation costing $\text{PHP } 4{,}200{,}000$ that cut electricity use by $12\%$ and fuel use by $8\%$. Determine: (a) total annual energy in $\text{GJ}$ and $\text{kWh}_{\text{eq}}$, (b) EUI and SEC, (c) RA 11285 statutory tier, and (d) annual cost savings and simple payback period.
>
> **Basis.** $1\ \text{kWh} = 0.0036\ \text{GJ}$; RA 11285 statutory DE thresholds *(ASHRAE 211; RA 11285 Sec. 19)*.
>
> **1. Annual energy consumption by source**
>
> $E_{\text{elec}} = (3{,}200{,}000\ \text{kWh})(0.0036\ \text{GJ/kWh}) = 11{,}520.0\ \text{GJ}$
>
> $m_{\text{fuel}} = (420{,}000\ \text{L})(0.96\ \text{kg/L}) = 403{,}200\ \text{kg}$
>
> $E_{\text{fuel}} = \dfrac{(403{,}200\ \text{kg})(41{,}800\ \text{kJ/kg})}{10^6\ \text{kJ/GJ}} = 16{,}853.76\ \text{GJ}$
>
> $E_{\text{total}} = 11{,}520.0 + 16{,}853.76 = 28{,}373.76\ \text{GJ/yr}$
>
> $E_{\text{kWh,eq}} = \dfrac{28{,}373.76\ \text{GJ}}{0.0036\ \text{GJ/kWh}} = 7{,}881{,}600\ \text{kWh}_{\text{eq}}/\text{yr}$
>
> **2. Energy Use Intensity and Specific Energy Consumption**
>
> $\text{EUI} = \dfrac{7{,}881{,}600\ \text{kWh}_{\text{eq}}/\text{yr}}{4{,}500\ \text{m}^2} = 1{,}751.5\ \text{kWh}_{\text{eq}}/\text{m}^2\cdot\text{yr}$
>
> $\text{SEC} = \dfrac{28{,}373.76\ \text{GJ/yr}}{18{,}000\ \text{tonnes/yr}} = 1.576\ \text{GJ/tonne}$
>
> **3. RA 11285 classification**
>
> $7{,}881{,}600\ \text{kWh}_{\text{eq}}/\text{yr} > 4{,}000{,}000\ \text{kWh/yr} \implies \text{Type 2 Designated Establishment (requires CEM and EnMS)}$
>
> **4. Annual savings and simple payback**
>
> $\Delta C_{\text{elec}} = (0.12)(3{,}200{,}000\ \text{kWh})(\text{PHP } 8.50/\text{kWh}) = \text{PHP } 3{,}264{,}000/\text{yr}$
>
> $\Delta C_{\text{fuel}} = (0.08)(420{,}000\ \text{L})(\text{PHP } 48.00/\text{L}) = \text{PHP } 1{,}612{,}800/\text{yr}$
>
> $\text{Annual Savings} = 3{,}264{,}000 + 1{,}612{,}800 = \text{PHP } 4{,}876{,}800/\text{yr}$
>
> $\text{SPP} = \dfrac{\text{PHP } 4{,}200{,}000}{\text{PHP } 4{,}876{,}800/\text{yr}} = 0.86\ \text{yr} \text{ (about } 10.3\ \text{months)}$
>
> > [!success] Answer
> > (a) **$28{,}373.8\ \text{GJ/yr}$** (**$7{,}881{,}600\ \text{kWh}_{\text{eq}}/\text{yr}$**); (b) $\text{EUI} = \mathbf{1{,}751.5\ \text{kWh}_{\text{eq}}/\text{m}^2\cdot\text{yr}}$, $\text{SEC} = \mathbf{1.576\ \text{GJ/tonne}}$; (c) **Type 2 Designated Establishment** (must appoint a CEM); (d) **$\text{PHP } 4{,}876{,}800/\text{yr}$** savings, simple payback **$0.86\ \text{yr}$**.

---

## 2. Steam system optimization

In a process plant, steam leaves the boiler drum at high pressure ($P_1$), travels through insulated steel headers to heat exchangers or jacketed kettles, gives up its latent heat of vaporization ($h_{fg}$), and collects as hot liquid **condensate** at the bottom of the coil. A **steam trap** sits on the outlet of every heating coil and header drip leg: it opens to discharge condensate, air, and non-condensable gases while closing tight against live steam *(Capote & Mandawe, Power Plant Engineering Reviewer, p. 624; Spirax Sarco, Ch. 11)*. If traps fail open, live steam blows straight into the return line; if condensate is dumped to drain instead of returned, the plant wastes both treated water and roughly $15\text{--}25\%$ of the boiler's sensible heat input.

![[ipe-energy-02-flash-steam-condensate-loop.png|720]]
*Figure 2. Integrated steam-system recovery loop: high-pressure condensate discharges through a steam trap into a lower-pressure flash vessel, sending flash steam to the LP header and returning $(1-x)\dot m_c$ condensate to the deaerator; continuous boiler blowdown passes through a parallel flash tank and makeup-water heat exchanger.*

### 2.1 Pipe warm-up condensate load

When steam is admitted to a cold steel steam main during startup, the cold pipe wall absorbs heat until its metal temperature reaches the steam saturation temperature $T_{\text{sat}}$. Because the steam gives up almost purely its latent heat $h_{fg}$ at line pressure, the **warm-up condensate mass** formed equals the sensible heat absorbed by the pipe metal divided by $h_{fg}$ *(Spirax Sarco, Ch. 11; US DOE Steam Tip Sheet)*:

$$m_{\text{cond}} = \frac{m_{\text{pipe}}\,c_{p,\text{pipe}}\,(T_{\text{sat}} - T_{\text{init}})}{h_{fg}}$$

where $m_{\text{pipe}} = w_{\text{pipe}} L$ is the total mass of the pipe ($\text{kg}$), $w_{\text{pipe}}$ is the pipe mass per unit length ($\text{kg/m}$), $c_{p,\text{pipe}}$ is the specific heat of steel ($\text{kJ/kg}\cdot{}^\circ\text{C}$), $T_{\text{init}}$ is the initial pipe temperature (${}^\circ\text{C}$), and $h_{fg}$ is the latent heat of vaporization at line pressure ($\text{kJ/kg}$). Dividing $m_{\text{cond}}$ by the warm-up duration $t_{\text{wu}}$ gives the average warm-up condensation rate $\dot m_{\text{wu}} = m_{\text{cond}}/t_{\text{wu}}$ used to size drip-leg steam traps (typically multiplied by a startup safety factor of $2\times$ to $3\times$ over steady-state radiation losses).

> [!note] Convention flag: specific heat of steel and reviewer typos
> Standard engineering handbooks give carbon steel $c_p \approx 0.46\text{--}0.50\ \text{kJ/kg}\cdot{}^\circ\text{C}$ (for example, $0.49\ \text{kJ/kg}\cdot{}^\circ\text{C}$). Many Philippine board problems explicitly state $c_p = 0.6\ \text{kJ/kg}\cdot{}^\circ\text{C}$; always use the value given in the problem stem. Watch also for printed typos in unit mass such as `28 g/m` where a real NPS 6 Sch 40 pipe is about **$28.3\ \text{kg/m}$**.[^warmup-typo]

> [!example] Worked Example 2. Pipe Warm-Up Condensate Load and Trap Sizing Rate
> A $160\ \text{m}$ header of NPS 6 Schedule 40 carbon steel pipe ($w = 28.3\ \text{kg/m}$, $c_p = 0.49\ \text{kJ/kg}\cdot{}^\circ\text{C}$) is warmed from $25\ ^\circ\text{C}$ using dry saturated steam at $0.80\ \text{MPa}$ abs over a $15\text{-min}$ startup period. Neglecting insulation heat loss during warm-up, compute: (a) total condensate formed in $\text{kg}$, and (b) average warm-up condensate rate in $\text{kg/h}$.
>
> **Basis.** Saturated steam at $0.80\ \text{MPa}$ abs from IAPWS-IF97 (*Cengel & Boles, Table A-5*): $T_{\text{sat}} = 170.41\ ^\circ\text{C}$, $h_{fg} = 2{,}047.28\ \text{kJ/kg}$.
>
> **1. Total pipe mass**
>
> $m_{\text{pipe}} = (160\ \text{m})(28.3\ \text{kg/m}) = 4{,}528.0\ \text{kg}$
>
> **2. Sensible heat absorbed by the steel wall**
>
> $Q_{\text{wu}} = m_{\text{pipe}}\,c_{p,\text{pipe}}\,(T_{\text{sat}} - T_{\text{init}}) = (4{,}528.0\ \text{kg})(0.49\ \text{kJ/kg}\cdot{}^\circ\text{C})(170.41 - 25)\ ^\circ\text{C} = 322{,}631.9\ \text{kJ}$
>
> **3. Condensate formed and rate**
>
> $m_{\text{cond}} = \dfrac{322{,}631.9\ \text{kJ}}{2{,}047.28\ \text{kJ/kg}} = 157.59\ \text{kg}$
>
> $\dot m_{\text{wu}} = \dfrac{157.59\ \text{kg}}{15/60\ \text{h}} = 630.4\ \text{kg/h}$
>
> > [!success] Answer
> > (a) **$157.6\ \text{kg}$** of condensate forms during warm-up; (b) average trap load is **$630.4\ \text{kg/h}$**.

### 2.2 Condensate return and flash steam recovery

> [!info] Flash steam
> **Flash steam** is low-pressure vapor formed instantaneously when high-pressure, high-temperature saturated condensate (or blowdown water) is throttled across a steam trap or orifice into a vessel at a lower pressure $P_2 < P_1$ *(Spirax Sarco, Ch. 14; US DOE Steam Tip Sheet)*.

Physically, throttling is isenthalpic ($h_1 = h_2$). Because the enthalpy of saturated liquid at the lower pressure ($h_{f2}$) is strictly smaller than the incoming liquid enthalpy ($h_{f1}$), the excess enthalpy $h_{f1} - h_{f2}$ cannot remain in the liquid phase; it vaporizes a mass fraction $x$ of the condensate at $P_2$:

$$h_{f1} = (1 - x)\,h_{f2} + x\,h_{g2} = h_{f2} + x\,h_{fg2} \implies x = \frac{h_{f1} - h_{f2}}{h_{fg2}}$$

where $x$ is the **flash steam mass fraction**, $h_{f1}$ is saturated liquid enthalpy at upstream pressure $P_1$ ($\text{kJ/kg}$), $h_{f2}$ is saturated liquid enthalpy at flash vessel pressure $P_2$ ($\text{kJ/kg}$), and $h_{fg2} = h_{g2} - h_{f2}$ is the latent heat of vaporization at $P_2$ ($\text{kJ/kg}$).

For an incoming condensate flow $\dot m_c$ ($\text{kg/s}$), the **flash steam mass flow rate** is $\dot m_f = x\,\dot m_c$ and the **remaining low-pressure condensate** is $\dot m_{c2} = (1 - x)\,\dot m_c$. When the flash steam displaces live steam raised from makeup water at $h_{\text{mu}}$, the thermal power saved is:

$$\dot Q_{\text{flash}} = \dot m_f\,(h_{g2} - h_{\text{mu}})$$

(If a problem asks only for the latent heat delivered to a low-pressure heating coil, evaluate $\dot m_f\,h_{fg2}$.) Returning the remaining condensate to the feedwater tank instead of replacing it with cold makeup water saves an additional:

$$\dot Q_{\text{cond}} = \dot m_{c2}\,(h_{f2} - h_{\text{mu}})$$

Notice the exact First-Law conservation identity:
$$\dot Q_{\text{flash}} + \dot Q_{\text{cond}} = \dot m_f(h_{g2} - h_{\text{mu}}) + \dot m_{c2}(h_{f2} - h_{\text{mu}}) = \dot m_c\,(h_{f1} - h_{\text{mu}})$$
Splitting condensate into flash steam and low-pressure condensate conserves 100% of its available enthalpy above makeup water; the benefit is **practical utilization** (routing clean flash vapor directly to a low-pressure header or deaerator instead of venting clouds of steam out of an atmospheric condensate receiver).

> [!tip] Quick fact
> - Every $6\ ^\circ\text{C}$ ($11\ ^\circ\text{F}$) rise in boiler feedwater temperature from returned condensate saves roughly **$1\%$ of boiler fuel** *(US DOE / Spirax Sarco rule of thumb)*.
> - Returning hot condensate also slashes makeup water consumption, chemical water-treatment costs, and sewer thermal discharge fees.
> - **Steam-trap failure modes:** failed *open* (blow-through) wastes live steam continuously; failed *closed* (blocked) causes **waterlogging**, drops heat-exchanger capacity, and triggers **water hammer** in steam lines *(Piping Systems; Spirax Sarco)*.

> [!example] Worked Example 3. Flash Steam Recovery and Annual Fuel Savings
> A process plant collects $\dot m_c = 2.5\ \text{kg/s}$ ($9{,}000\ \text{kg/h}$) of saturated condensate at $P_1 = 1.0\ \text{MPa}$ abs and flashes it into a recovery vessel at $P_2 = 0.15\ \text{MPa}$ abs. Makeup water enters the feedwater system at $25\ ^\circ\text{C}$ ($h_{\text{mu}} = 104.93\ \text{kJ/kg}$). The boiler operates $7{,}200\ \text{h/yr}$ at thermal efficiency $\eta_b = 85\%$ burning oil with $\text{HHV} = 42{,}000\ \text{kJ/kg}$. Find: (a) flash fraction $x$ and flash steam flow rate $\dot m_f$, (b) latent heating capacity $\dot m_f h_{fg2}$ and total boiler heat displaced by flash steam above makeup water, (c) additional heat saved by returning the $(1-x)\dot m_c$ condensate, and (d) annual fuel mass saved by the flash steam alone.
>
> **Basis.** Steady-flow throttling ($h_1 = h_2$); saturated properties from IAPWS-IF97 (*Cengel & Boles, Table A-5*):
> - At $1.0\ \text{MPa}$: $T_{\text{sat},1} = 179.89\ ^\circ\text{C}$, $h_{f1} = 762.68\ \text{kJ/kg}$.
> - At $0.15\ \text{MPa}$: $T_{\text{sat},2} = 111.35\ ^\circ\text{C}$, $h_{f2} = 467.08\ \text{kJ/kg}$, $h_{g2} = 2{,}693.11\ \text{kJ/kg}$, $h_{fg2} = 2{,}226.03\ \text{kJ/kg}$.
>
> **1. Flash steam fraction and mass flows**
>
> $x = \dfrac{h_{f1} - h_{f2}}{h_{fg2}} = \dfrac{762.68 - 467.08}{2{,}226.03} = \dfrac{295.60}{2{,}226.03} = 0.13279 \text{ (or } 13.28\%)$
>
> $\dot m_f = x\,\dot m_c = (0.13279)(2.5\ \text{kg/s}) = 0.3320\ \text{kg/s} = 1{,}195.1\ \text{kg/h}$
>
> $\dot m_{c2} = (1 - 0.13279)(2.5\ \text{kg/s}) = 2.1680\ \text{kg/s}$
>
> **2. Thermal power from flash steam**
>
> $\dot Q_{\text{latent}} = \dot m_f\,h_{fg2} = (0.3320\ \text{kg/s})(2{,}226.03\ \text{kJ/kg}) = 739.0\ \text{kW}$
>
> $\dot Q_{\text{flash}} = \dot m_f\,(h_{g2} - h_{\text{mu}}) = (0.3320\ \text{kg/s})(2{,}693.11 - 104.93)\ \text{kJ/kg} = 859.2\ \text{kW}$
>
> **3. Thermal power from returning LP condensate**
>
> $\dot Q_{\text{cond}} = \dot m_{c2}\,(h_{f2} - h_{\text{mu}}) = (2.1680\ \text{kg/s})(467.08 - 104.93)\ \text{kJ/kg} = 785.2\ \text{kW}$
>
> *(Check: $859.2 + 785.2 = 1{,}644.4\ \text{kW}$, which matches $\dot m_c(h_{f1} - h_{\text{mu}}) = 2.5(762.68 - 104.93) = 1{,}644.4\ \text{kW}$.)*
>
> **4. Annual fuel saved by flash steam**
>
> $\dot m_{\text{fuel,saved}} = \dfrac{\dot Q_{\text{flash}}}{\eta_b\,\text{HHV}} = \dfrac{859.2\ \text{kJ/s}}{(0.85)(42{,}000\ \text{kJ/kg})} = 0.02407\ \text{kg/s} = 86.65\ \text{kg/h}$
>
> $m_{\text{fuel,yr}} = (86.65\ \text{kg/h})(7{,}200\ \text{h/yr}) = 623{,}848\ \text{kg/yr} \approx 623.8\ \text{tonnes/yr}$
>
> > [!success] Answer
> > (a) **$13.28\%$** flash ($0.332\ \text{kg/s}$ or $1{,}195\ \text{kg/h}$); (b) **$739.0\ \text{kW}$** latent duty, **$859.2\ \text{kW}$** boiler heat displaced; (c) **$785.2\ \text{kW}$** saved from condensate return; (d) **$623.8\ \text{tonnes/yr}$** fuel saved by flash recovery alone.

### 2.3 Boiler blowdown heat recovery

As steam leaves a boiler drum as pure $\text{H}_2\text{O}$ vapor, dissolved solids remain behind in the boiler water. Left unchecked, high Total Dissolved Solids (TDS) cause **foaming**, **carryover** into superheaters/turbines, and **scale** on heat-transfer tubes. **Blowdown** purges a controlled fraction of drum water to cap TDS at safe limits. **Bottom (intermittent) blowdown** opens a mud-drum valve briefly to flush settled sludge, whereas **continuous (surface) blowdown** skims water steadily near the upper drum surface where dissolved solids concentrate; its steady flow makes heat recovery practical.

Because pure steam leaves the drum with virtually zero dissolved solids, every kilogram of dissolved salt entering with the feedwater ($\dot m_{fw} = \dot m_s + \dot m_{bd}$) must leave through the blowdown stream ($\dot m_{fw}\,C_{fw} = \dot m_{bd}\,C_{\text{max}}$). Solving for the **blowdown ratio** on either a feedwater or steam-output basis gives *(US DOE Improving Steam System Performance; Spirax Sarco)*:

$$\frac{\dot m_{bd}}{\dot m_{fw}} = \frac{C_{fw}}{C_{\text{max}}} \qquad \text{and} \qquad \frac{\dot m_{bd}}{\dot m_s} = \frac{C_{fw}}{C_{\text{max}} - C_{fw}}$$

where $C_{fw}$ is feedwater TDS ($\text{ppm}$) and $C_{\text{max}}$ is maximum allowable boiler drum water TDS ($\text{ppm}$). Increasing **condensate return** cuts $C_{fw}$, which drops the required blowdown rate directly.

For heat recovery from continuous blowdown at drum pressure $P_1$ ($h_{f1}$):
1. **Stage 1 (Flash Vessel at $P_2$):** Flash steam fraction $x = (h_{f1} - h_{f2})/h_{fg2}$ goes directly to the **deaerator** or LP steam header.
2. **Stage 2 (Blowdown Heat Exchanger):** Remaining brine $(1-x)\dot m_{bd}$ at $h_{f2}$ passes through a stainless-steel or plate heat exchanger, cooling to drain temperature $T_{\text{drain}}$ ($35\text{--}45\ ^\circ\text{C}$, $h_{\text{drain}}$) while preheating cold makeup water entering the deaerator.

> [!warning] Authority & Conflict Flag: Blowdown in Boiler Thermal Efficiency
> In **energy management and ASME PTC 4**, unrecovered continuous blowdown leaving the drum at $h_{f1}$ is an **energy loss** (losing $\dot m_{bd}(h_{f1} - h_{\text{mu}})$), and installing a flash tank + blowdown HX recovers up to $80\text{--}95\%$ of that loss. However, certain Philippine board problems on *overall boiler thermal efficiency* add the blowdown sensible rise $\dot m_{bd}(h_{f,\text{drum}} - h_{fw})$ to the useful steam output $\dot m_s(h_s - h_{fw})$ when computing heat absorbed inside the pressure vessel.[^blowdown-eff] Read the problem stem carefully to see whether blowdown is treated as absorbed output or a waste loss.

> [!example] Worked Example 4. Two-Stage Continuous Boiler Blowdown Heat Recovery
> A boiler operating at $P_1 = 2.0\ \text{MPa}$ abs generates $10.0\ \text{kg/s}$ of steam with continuous blowdown $\dot m_{bd} = 0.50\ \text{kg/s}$. The blowdown enters a flash vessel at $P_2 = 0.20\ \text{MPa}$ abs, whose flash steam feeds the deaerator. The remaining saturated brine cools in a counterflow heat exchanger to $40\ ^\circ\text{C}$ ($h_{\text{drain}} = 167.62\ \text{kJ/kg}$) while preheating $\dot m_{\text{mu}} = 2.0\ \text{kg/s}$ of cold makeup water from $25\ ^\circ\text{C}$ ($h_{\text{mu}} = 104.93\ \text{kJ/kg}$, $c_p = 4.184\ \text{kJ/kg}\cdot\text{K}$). Determine: (a) flash steam and brine mass flow rates, (b) heat recovered in the flash tank and in the heat exchanger (above $25\ ^\circ\text{C}$), (c) overall percentage of blowdown enthalpy recovered, and (d) exit temperature of the preheated makeup water.
>
> **Basis.** Steady-flow energy balance; saturated water properties from IAPWS-IF97 (*Cengel & Boles, Table A-5*):
> - At $2.0\ \text{MPa}$: $T_{\text{sat},1} = 212.38\ ^\circ\text{C}$, $h_{f1} = 908.62\ \text{kJ/kg}$.
> - At $0.20\ \text{MPa}$: $T_{\text{sat},2} = 120.21\ ^\circ\text{C}$, $h_{f2} = 504.68\ \text{kJ/kg}$, $h_{g2} = 2{,}706.24\ \text{kJ/kg}$, $h_{fg2} = 2{,}201.56\ \text{kJ/kg}$.
>
> **1. Flash steam and brine flow rates**
>
> $x = \dfrac{908.62 - 504.68}{2{,}201.56} = \dfrac{403.94}{2{,}201.56} = 0.18348 \text{ (or } 18.35\%)$
>
> $\dot m_f = (0.18348)(0.50\ \text{kg/s}) = 0.0917\ \text{kg/s}$
>
> $\dot m_{\text{brine}} = (1 - 0.18348)(0.50\ \text{kg/s}) = 0.4083\ \text{kg/s}$
>
> **2. Heat recovered in each stage**
>
> $\dot Q_{\text{flash}} = \dot m_f\,(h_{g2} - h_{\text{mu}}) = (0.0917\ \text{kg/s})(2{,}706.24 - 104.93)\ \text{kJ/kg} = 238.64\ \text{kW}$
>
> $\dot Q_{\text{HX}} = \dot m_{\text{brine}}\,(h_{f2} - h_{\text{drain}}) = (0.4083\ \text{kg/s})(504.68 - 167.62)\ \text{kJ/kg} = 137.61\ \text{kW}$
>
> $\dot Q_{\text{rec}} = 238.64 + 137.61 = 376.25\ \text{kW}$
>
> **3. Recovery efficiency vs. total blowdown energy above 25 °C**
>
> $\dot Q_{\text{avail}} = \dot m_{bd}\,(h_{f1} - h_{\text{mu}}) = (0.50\ \text{kg/s})(908.62 - 104.93)\ \text{kJ/kg} = 401.85\ \text{kW}$
>
> $\eta_{\text{rec}} = \dfrac{376.25}{401.85} = 93.6\%$
>
> **4. Preheated makeup water temperature**
>
> $T_{\text{mu,out}} = 25\ ^\circ\text{C} + \dfrac{137.61\ \text{kW}}{(2.0\ \text{kg/s})(4.184\ \text{kJ/kg}\cdot\text{K})} = 25 + 16.44 = 41.44\ ^\circ\text{C}$
>
> > [!success] Answer
> > (a) $\dot m_f = \mathbf{0.0917\ \text{kg/s}}$, $\dot m_{\text{brine}} = \mathbf{0.4083\ \text{kg/s}}$; (b) $\dot Q_{\text{flash}} = \mathbf{238.6\ \text{kW}}$, $\dot Q_{\text{HX}} = \mathbf{137.6\ \text{kW}}$ (total **$376.3\ \text{kW}$**); (c) **$93.6\%$** recovered; (d) makeup water leaves at **$41.4\ ^\circ\text{C}$**.

---

## 3. Waste heat recovery equipment

Every furnace, boiler, kiln, gas turbine, and reciprocating engine rejects hot exhaust gases or cooling streams to the environment. **Waste heat recovery (WHR)** captures thermal energy from those exhaust streams and returns it to a colder plant stream (combustion air, boiler feedwater, process fluid, or an Organic Rankine Cycle).

> [!info] Waste heat temperature grades
> Industrial waste heat is grouped by source temperature *(US DOE, Waste Heat Recovery, Ch. 1–2)*:
> - **High-grade ($> 650\ ^\circ\text{C}$):** steel furnaces, glass melting tanks, cement kilns, gas turbine exhausts; strong radiation heat transfer, suited to ceramic/metallic **recuperators** and **regenerators**.
> - **Medium-grade ($230\text{--}650\ ^\circ\text{C}$):** boiler stacks, diesel engine exhausts, heat-treating ovens; suited to **economizers**, **waste heat boilers**, and metallic **recuperators**.
> - **Low-grade ($< 230\ ^\circ\text{C}$):** compressor cooling water, dryer exhaust, process condensate; suited to **heat pipes**, **run-around coils**, **plate HXs**, and **heat pumps**.

![[ipe-energy-03-waste-heat-recovery.png|740]]
*Figure 3. Three primary waste heat recovery heat exchangers: (A) continuous-wall counterflow recuperator, (B) cyclic rotating-matrix regenerator, and (C) passive two-phase wick heat pipe.*

### 3.1 Recuperators, regenerators, heat pipes and economizers

| Equipment | Physical Mechanism | Flow & Cross-Leakage | Strengths & Typical Application |
|---|---|---|---|
| **Recuperator** | Stationary metal or ceramic wall (shell-and-tube, plate-fin, radiation tube) separates hot exhaust and cold air continuously *(Figure 3A)* | Counterflow or cross-flow; **zero intentional mixing** | Simple, no moving parts, handles high pressure differences; industrial furnace combustion-air preheating |
| **Regenerator** | Porous solid matrix (ceramic checkerwork or rotating **Ljungström wheel**) alternately absorbs heat from hot exhaust and releases it to cold air *(Figure 3B)* | Cyclic storage; small **seal carryover leakage** ($1\text{--}3\%$) | Very high heat-transfer surface area per unit volume; glass/steel refractory furnaces and large power-boiler air preheaters |
| **Heat pipe** | Sealed tube containing a capillary **wick** and working fluid; liquid boils in the **evaporator** (hot duct), vapor travels through the **adiabatic** zone, condenses in the **condenser** (cold duct), and liquid returns via capillary action *(Figure 3C)* | Zero cross-contamination; passive two-phase isothermal transport | Effective thermal conductivity orders of magnitude above solid copper; HVAC ERVs and corrosive/dusty exhaust ducts |
| **Economizer** | Finned-tube gas-to-liquid bank placed in boiler flue-gas uptake after the superheater/evaporator | Hot flue gas outside tubes heats pressurized boiler **feedwater** inside | Cuts boiler fuel consumption directly: roughly **$1\%$ fuel saved per $20\ ^\circ\text{C}$ flue-gas drop** (or ~$6\ ^\circ\text{C}$ feedwater rise) *(Steam Power Plant Layout, Circuits and Components)* |

### 3.2 Governing equations and acid dew-point limit

For any steady-flow waste heat exchanger with heat capacity rates $C_h = \dot m_h c_{p,h}$ and $C_c = \dot m_c c_{p,c}$ ($\text{kW/K}$), let $C_{\min} = \min(C_h, C_c)$ and $C_r = C_{\min}/C_{\max}$:

$$\dot Q_{\max} = C_{\min}\,(T_{h,\text{in}} - T_{c,\text{in}}), \qquad \dot Q = \varepsilon\,\dot Q_{\max} = C_h\,(T_{h,\text{in}} - T_{h,\text{out}}) = C_c\,(T_{c,\text{out}} - T_{c,\text{in}})$$

$$\dot Q = U\,A\,\Delta T_{\text{lm}}, \qquad \Delta T_{\text{lm,counterflow}} = \frac{\Delta T_1 - \Delta T_2}{\ln(\Delta T_1 / \Delta T_2)}$$

where $\Delta T_1 = T_{h,\text{in}} - T_{c,\text{out}}$ and $\Delta T_2 = T_{h,\text{out}} - T_{c,\text{in}}$ *(Capote & Mandawe, Industrial Plant Engineering, pp. 1-42 to 1-43; Cengel & Boles, Heat Transfer)*.

> [!warning] Trap: Sulfuric Acid Dew Point ($T_{h,\text{out}}$ floor)
> You cannot cool boiler or furnace flue gas down to ambient temperature without destroying the heat exchanger. Fuels containing sulfur form $\text{SO}_3$ and sulfuric acid vapor ($\text{H}_2\text{SO}_4$), which condenses on cold tube walls and rapidly corrodes carbon steel. Keep minimum metal surface temperatures above **$135\text{--}160\ ^\circ\text{C}$** for heavy fuel oil / high-sulfur coal (and above the water dew point ~$55\text{--}65\ ^\circ\text{C}$ for natural gas unless using **condensing** stainless-steel exchangers).

> [!example] Worked Example 5. Counterflow Recuperator Sizing and Acid Dew-Point Check
> A furnace rejects $\dot m_g = 6.0\ \text{kg/s}$ of flue gas ($c_{p,g} = 1.08\ \text{kJ/kg}\cdot\text{K}$) at $T_{h,\text{in}} = 520\ ^\circ\text{C}$. A metallic counterflow recuperator with effectiveness $\varepsilon = 0.65$ preheats $\dot m_a = 5.5\ \text{kg/s}$ of combustion air ($c_{p,a} = 1.01\ \text{kJ/kg}\cdot\text{K}$) entering at $T_{c,\text{in}} = 30\ ^\circ\text{C}$. Before retrofit, furnace fuel input was $8{,}500\ \text{kW}$. Compute: (a) heat recovery rate $\dot Q$, (b) exit temperatures $T_{c,\text{out}}$ and $T_{h,\text{out}}$ (and verify against a $150\ ^\circ\text{C}$ acid dew-point limit), (c) counterflow LMTD and required $UA$, and (d) percentage fuel saving.
>
> **Basis.** Ideal steady-flow counterflow heat exchanger, negligible casing loss *(Capote & Mandawe, IPE, p. 1-42; US DOE WHR)*.
>
> **1. Heat capacity rates and maximum possible heat transfer**
>
> $C_h = (6.0\ \text{kg/s})(1.08\ \text{kJ/kg}\cdot\text{K}) = 6.480\ \text{kW/K}$
>
> $C_c = (5.5\ \text{kg/s})(1.01\ \text{kJ/kg}\cdot\text{K}) = 5.555\ \text{kW/K} = C_{\min}$
>
> $\dot Q_{\max} = C_{\min}\,(T_{h,\text{in}} - T_{c,\text{in}}) = (5.555\ \text{kW/K})(520 - 30)\ \text{K} = 2{,}721.95\ \text{kW}$
>
> **2. Actual heat recovered and outlet temperatures**
>
> $\dot Q = \varepsilon\,\dot Q_{\max} = (0.65)(2{,}721.95\ \text{kW}) = 1{,}769.3\ \text{kW}$
>
> $T_{c,\text{out}} = 30\ ^\circ\text{C} + \dfrac{1{,}769.3\ \text{kW}}{5.555\ \text{kW/K}} = 348.50\ ^\circ\text{C}$
>
> $T_{h,\text{out}} = 520\ ^\circ\text{C} - \dfrac{1{,}769.3\ \text{kW}}{6.480\ \text{kW/K}} = 246.96\ ^\circ\text{C}$
>
> *(Check: $246.96\ ^\circ\text{C} > 150\ ^\circ\text{C}$, safely above the acid dew-point floor.)*
>
> **3. Counterflow LMTD and required $UA$**
>
> $\Delta T_1 = 520 - 348.50 = 171.50\ ^\circ\text{C}$
>
> $\Delta T_2 = 246.96 - 30 = 216.96\ ^\circ\text{C}$
>
> $\Delta T_{\text{lm}} = \dfrac{171.50 - 216.96}{\ln(171.50 / 216.96)} = 193.34\ ^\circ\text{C}$
>
> $UA = \dfrac{\dot Q}{\Delta T_{\text{lm}}} = \dfrac{1{,}769.3\ \text{kW}}{193.34\ \text{K}} = 9.15\ \text{kW/K}$
>
> **4. Fuel saving**
>
> $\text{Fuel saving} = \dfrac{1{,}769.3\ \text{kW}}{8{,}500\ \text{kW}} \times 100\% = 20.8\%$
>
> > [!success] Answer
> > (a) $\dot Q = \mathbf{1{,}769.3\ \text{kW}}$; (b) $T_{c,\text{out}} = \mathbf{348.5\ ^\circ\text{C}}$, $T_{h,\text{out}} = \mathbf{247.0\ ^\circ\text{C}}$ (safe above $150\ ^\circ\text{C}$); (c) $\text{LMTD} = \mathbf{193.3\ ^\circ\text{C}}$, $UA = \mathbf{9.15\ \text{kW/K}}$; (d) **$20.8\%$** fuel reduction.

---

## 4. Maintenance strategies, diagnostics and RCM

Equipment reliability is half the energy-efficiency battle: fouled heat exchangers, worn pump wear rings, and misaligned compressor couplings consume excess power long before they seize. Plant maintenance engineering chooses the right intervention strategy for each failure mode rather than applying one schedule to every asset.

### 4.1 Breakdown, preventive and predictive maintenance

| Strategy | Trigger | Physical Rationale | When It Wins / Fails |
|---|---|---|---|
| **Breakdown (Reactive / Run-to-Failure)** | Functional failure occurs | Accept failure without prior action; repair or replace on demand | Wins for cheap, non-critical, redundant items (light bulbs); fails catastrophically for critical rotating or pressure equipment *(Heizer & Render, Ch. 17)* |
| **Preventive Maintenance (PM)** | Calendar time, operating hours, or cycle count | Overhaul or replace components at fixed intervals before expected wear-out | Wins for age-related **wear-out** modes ($\beta > 1$ on the bathtub curve: belts, filters, lube oil); wastes useful life or fails to prevent random failures ($\beta = 1$) *(Managing Engineering Operations and Innovation)* |
| **Predictive Maintenance (PdM / Condition-Based)** | Measured physical symptom crossing an alarm threshold | Monitor condition non-intrusively and intervene only when degradation begins | Eliminates unnecessary teardowns, catches random/early defects, and provides lead time to order spares *(Heizer & Render, Ch. 17; Moubray, RCM II)* |

> [!tip] Quick fact
> **First step in planning a PM program:** make an **equipment inventory** (register, tag, and rank criticality of every asset). You cannot schedule tasks, intervals, or spare parts for machines that have not been cataloged *(Heizer & Render, Ch. 17)*.

### 4.2 The P-F interval curve and PdM technologies

Most mechanical and electrical failures do not happen instantaneously; they progress from a tiny physical defect to complete breakdown along a measurable **P-F curve** *(Moubray, RCM II, Ch. 6)*.

> [!info] P-F interval
> The **P-F interval** is the elapsed time (or operating hours) between **Point $P$** (when a **potential failure**, an identifiable physical condition indicating failure is about to occur, first becomes detectable) and **Point $F$** (**functional failure**, when the asset can no longer perform its required function at rated output) *(Moubray, RCM II, Ch. 6)*.
>
> **Inspection spacing rule:** To catch a defect before Point $F$, the PdM inspection interval must be **at most half the P-F interval** ($\Delta t_{\text{inspect}} \le \frac{1}{2}\,\text{P-F}$).

![[ipe-energy-04-pf-interval-pdm-pm.png|700]]
*Figure 4. The P-F interval curve showing sequential detection windows from high-frequency ultrasound down to audible noise and functional failure, contrasted against fixed calendar PM.*

Each PdM technology probes a different physical symptom along the P-F curve:

| PdM Technology | Physical Quantity Measured | Earliest / Primary Faults Detected | Typical Industrial Application |
|---|---|---|---|
| **Vibration Analysis** | Displacement ($\mu\text{m}$), velocity ($\text{mm/s}$ RMS), acceleration ($g$) via piezoelectric accelerometers + FFT spectrum | Unbalance ($1\times\ \text{RPM}$), misalignment ($2\times\ \text{RPM}$, axial), looseness, bent shaft, rolling-element bearing race defects, gear mesh wear | Centrifugal pumps, fans, compressors, turbines, motors (severity limits per **ISO 10816-3 / ISO 20816-3**) |
| **Infrared (IR) Thermography** | Surface infrared radiation converted to temperature maps | Loose/corroded electrical lugs, overloaded breakers, motor hot spots, failed steam traps (hot downstream vs. blocked cold), refractory loss | Switchgear, MCC panels, transformers, steam traps, boiler/kiln insulation |
| **Ultrasonic Testing (Airborne & Structure-borne)** | High-frequency acoustic waves ($20\text{--}100\ \text{kHz}$) beyond human hearing | Early micro-spalling in bearings (often months before vibration velocity rises), compressed-air/steam leaks, steam trap blow-through, electrical corona/arcing | Compressed-air leak surveys, steam-trap audits, high-voltage cabinets, slow-speed bearings |
| **Lubricating Oil Analysis** | Viscosity, acid number (TAN), water contamination, wear-metal **spectrometry** ($\text{ppm}$ Fe, Cu, Pb), **ferrography** | Boundary lubrication breakdown, coolant/water ingress, early gear/bearing scuffing and fatigue spalling particles | Gearboxes, diesel engines, large hydraulic systems, steam turbine lube sumps |

### 4.3 Reliability-centered maintenance (RCM)

> [!info] Reliability-Centered Maintenance (RCM)
> **RCM** is a structured engineering process used to determine what must be done to ensure that any physical asset continues to do what its users want it to do in its present operating context *(Moubray, RCM II, Ch. 1–2)*.

An RCM study answers **seven core questions** in strict sequence for every critical system *(Moubray, RCM II, Ch. 2)*:
1. What are the **functions** and associated performance standards of the asset?
2. In what ways can it **fail** to fulfill its functions (**functional failures**)?
3. What causes each functional failure (**failure modes**)?
4. What happens when each failure occurs (**failure effects**)?
5. In what way does each failure matter (**failure consequences**: hidden, safety/environmental, operational, non-operational)?
6. What can be done to predict or prevent each failure (**proactive tasks**: on-condition PdM, scheduled restoration, scheduled discard)?
7. What should be done if a suitable proactive task cannot be found (**default actions**: failure-finding tests for hidden protective devices, redesign, or run-to-failure)?

> [!tip] Quick fact
> **Hidden failures** (such as a stuck boiler safety relief valve, backup fire-pump starter, or standby trip switch) cause no immediate effect during normal operation, so operators do not notice them until an emergency occurs. RCM assigns scheduled **failure-finding (functional) tests** specifically to hidden protective functions *(Moubray, RCM II, Ch. 7)*.

---

## 5. TPM, OEE, availability and CMMS

Whereas RCM focuses on engineering failure modes of critical assets, **Total Productive Maintenance (TPM)** attacks chronic day-to-day production losses on the shop floor by unifying operators and maintenance technicians.

### 5.1 Total productive maintenance (TPM) and the six big losses

> [!info] Total Productive Maintenance (TPM)
> **TPM** is a plant-wide maintenance system founded by Seiichi Nakajima that seeks **zero breakdowns, zero defects, and zero accidents** by involving every employee from operators to plant managers *(Nakajima, Introduction to TPM; Heizer & Render, Ch. 17)*.

TPM rests on **autonomous maintenance** (operators perform daily cleaning, lubrication, bolting checks, and sensory inspection on their own machines so technicians can focus on complex diagnostics and overhauls). Seven supporting pillars complete the system: planned maintenance, focused improvement (*kobetsu kaizen*), quality maintenance, early equipment management, training and education, safety/health/environment, and office TPM *(Nakajima)*.

TPM classifies all equipment inefficiencies into the **Six Big Losses**, grouped under three performance dimensions:

| OEE Dimension | Big Loss Category | Physical Plant Examples |
|---|---|---|
| **Availability ($A$)** | 1. **Equipment Failure / Breakdowns** | Motor burnout, pump seal leak, seized conveyor bearing stopping the line |
| **Availability ($A$)** | 2. **Setup & Adjustments** | Die changes, product changeover, boiler/oven warm-up waiting |
| **Performance ($P$)** | 3. **Idling & Minor Stops** | Sensor jams, blocked chutes, brief operator resets ($< 5\text{--}10\ \text{min}$, often unlogged) |
| **Performance ($P$)** | 4. **Reduced Speed** | Running a bottling line or compressor slower than design nameplate rate due to wear or vibration |
| **Quality ($Q$)** | 5. **Startup / Yield Losses** | Off-spec scrap produced during machine warm-up or after changeover |
| **Quality ($Q$)** | 6. **Process Defects & Rework** | Out-of-tolerance parts, damaged packaging, off-spec chemical batches during steady production |

### 5.2 Overall equipment effectiveness (OEE)

> [!info] Overall Equipment Effectiveness (OEE)
> **OEE** measures the fraction of **Planned Production Time** that actually produces good parts at the ideal design speed *(Nakajima; Heizer & Render, Ch. 17)*:
>
> $$\text{OEE} = A \times P \times Q$$
>
> where:
> - **Availability:** $A = \dfrac{\text{Operating Time}}{\text{Planned Production Time}}$, with $\text{Operating Time} = \text{PPT} - \text{Unplanned Downtime}$
> - **Performance:** $P = \dfrac{\text{Ideal Cycle Time} \times \text{Total Units Produced}}{\text{Operating Time}} = \dfrac{\text{Actual Output Rate}}{\text{Ideal Design Rate}}$
> - **Quality:** $Q = \dfrac{\text{Good Units Produced}}{\text{Total Units Produced}}$

Algebraically, multiplying $A \times P \times Q$ cancels intermediate terms and leaves:

$$\text{OEE} = \frac{\text{Ideal Cycle Time} \times \text{Good Units}}{\text{Planned Production Time}} = \frac{\text{Fully Productive Time}}{\text{Planned Production Time}}$$

![[ipe-energy-05-oee-waterfall.png|720]]
*Figure 5. OEE waterfall showing how Planned Production Time (450 min) shrinks through Availability, Performance, and Quality losses down to Fully Productive Time (326.8 min, OEE = 72.62%) in Worked Example 6.*

> [!tip] Quick fact
> - **World-class OEE benchmark:** roughly **$85\%$** overall ($A \approx 90\%$, $P \approx 95\%$, $Q \approx 99\%$) *(Nakajima; Heizer & Render, Ch. 17)*.
> - **Planned stops** (scheduled breaks, preventive maintenance windows outside production schedule, lack of orders) are subtracted from Total Shift Time to obtain **Planned Production Time (PPT)**; they do **not** penalize OEE Availability $A$.

### 5.3 MTBF, MTTR and availability distinctions

Three reliability metrics measure repairable plant equipment over an operating log of total operating time $T_{\text{op}}$, number of failures $N_f$, and total corrective repair time $T_{\text{rep}}$ *(Managing Engineering Operations and Innovation, §6; ISO 14224)*:

$$\text{MTBF} = \frac{T_{\text{op}}}{N_f}, \qquad \lambda = \frac{1}{\text{MTBF}} = \frac{N_f}{T_{\text{op}}}, \qquad \text{MTTR} = \frac{T_{\text{rep}}}{N_f}$$

> [!warning] Three Availability Definitions (Do Not Confuse on Exams)
> 1. **Inherent Availability ($A_i$):** uses corrective repair time only, excluding preventive maintenance and administrative/parts delays:
>    $$A_i = \frac{\text{MTBF}}{\text{MTBF} + \text{MTTR}}$$
> 2. **Operational Availability ($A_o$):** uses actual total uptime and total downtime (including PM, waiting for spares, and administrative delays):
>    $$A_o = \frac{\text{Total Uptime}}{\text{Total Uptime} + \text{Total Downtime}} = \frac{\text{MTBM}}{\text{MTBM} + \text{MDT}}$$
> 3. **OEE Availability ($A$):** uses Operating Time divided by Planned Production Time (excluding planned shutdowns).

### 5.4 Computerized maintenance management systems (CMMS) and spares control

A **Computerized Maintenance Management System (CMMS)** is the software backbone that converts maintenance policy into daily execution. Its core modules track:
1. **Asset Registry & Hierarchy:** equipment tags, nameplate ratings, BOMs, P&ID references, and failure histories.
2. **Work Order (WO) Management:** automated PM/PdM triggers, corrective WOs, labor-hour logging, root-cause failure codes, and **backlog** tracking (measured in crew-weeks).
3. **MRO Inventory & Spares Classification:** spare parts controlled by **ABC** (annual usage value: A high value, C low value), **VED** (criticality: **V**ital, **E**ssential, **D**esirable), and **FSN** (movement speed: **F**ast, **S**low, **N**on-moving) *(Managing Engineering Operations and Innovation, §7)*.

> [!tip] Quick fact
> **Key plant maintenance KPIs:** **Schedule compliance** (PMs completed on time vs. scheduled, target $> 90\%$), **Planned vs. Reactive work ratio** (world-class $> 80\%$ planned), **Maintenance backlog** ($2\text{--}4\ \text{weeks}$ healthy range), and **MTBF / MTTR trends** *(Heizer & Render, Ch. 17)*.

> [!example] Worked Example 6. OEE, Six Big Losses, and Reliability Metrics
> An automated bottling line operates an $8\text{-h}$ ($480\text{-min}$) shift that includes a $30\text{-min}$ scheduled maintenance and cleaning window. During production, two unplanned breakdowns take $28\ \text{min}$ and product changeover takes $17\ \text{min}$. Ideal cycle time is $0.40\ \text{min/unit}$ ($150\ \text{units/h}$). Actual total output is $860\ \text{units}$, of which $18$ are startup rejects and $25$ are in-process defects. Over a separate 30-day reliability log, the line recorded $680\ \text{h}$ of operating time with $14$ failures and $35\ \text{h}$ of total corrective repair time. Compute: (a) $A$, $P$, $Q$, and OEE for the shift, (b) equivalent time of each loss category, and (c) MTBF, MTTR, failure rate $\lambda$, and inherent availability $A_i$.
>
> **Basis.** Standard TPM OEE equations *(Nakajima; Heizer & Render, Ch. 17)* and constant-hazard repairable system metrics *(ISO 14224)*.
>
> **1. Planned Production Time and Operating Time**
>
> $\text{PPT} = 480 - 30 = 450.0\ \text{min}$
>
> $\text{Availability Loss} = 28 + 17 = 45.0\ \text{min}$
>
> $\text{Operating Time} = 450.0 - 45.0 = 405.0\ \text{min}$
>
> $A = \dfrac{405.0}{450.0} = 0.9000 = 90.00\%$
>
> **2. Net Operating Time and Performance**
>
> $\text{Net Operating Time} = (0.40\ \text{min/unit})(860\ \text{units}) = 344.0\ \text{min}$
>
> $\text{Performance Loss} = 405.0 - 344.0 = 61.0\ \text{min}$
>
> $P = \dfrac{344.0}{405.0} = 0.8494 = 84.94\%$
>
> **3. Fully Productive Time, Quality, and OEE**
>
> $\text{Good Units} = 860 - (18 + 25) = 817\ \text{units}$
>
> $Q = \dfrac{817}{860} = 0.9500 = 95.00\%$
>
> $\text{Quality Loss} = (0.40\ \text{min/unit})(43\ \text{units}) = 17.2\ \text{min}$
>
> $\text{Fully Productive Time} = (0.40)(817) = 326.8\ \text{min}$
>
> $\text{OEE} = (0.9000)(0.8494)(0.9500) = 0.7262 = 72.62\%$
>
> *(Check: $326.8 / 450.0 = 0.7262 = 72.62\%$.)*
>
> **4. 30-day MTBF, MTTR, and inherent availability**
>
> $\text{MTBF} = \dfrac{680\ \text{h}}{14} = 48.57\ \text{h}$
>
> $\text{MTTR} = \dfrac{35\ \text{h}}{14} = 2.50\ \text{h}$
>
> $\lambda = \dfrac{14}{680\ \text{h}} = 0.02059\ \text{failures/h}$
>
> $A_i = \dfrac{48.57}{48.57 + 2.50} = 0.9510 = 95.10\%$
>
> > [!success] Answer
> > (a) $A = \mathbf{90.00\%}$, $P = \mathbf{84.94\%}$, $Q = \mathbf{95.00\%}$, $\text{OEE} = \mathbf{72.62\%}$; (b) losses: Availability **$45.0\ \text{min}$**, Performance **$61.0\ \text{min}$**, Quality **$17.2\ \text{min}$** (the largest gap is reduced speed / minor stops); (c) $\text{MTBF} = \mathbf{48.57\ \text{h}}$, $\text{MTTR} = \mathbf{2.50\ \text{h}}$, $\lambda = \mathbf{0.0206\ \text{h}^{-1}}$, $A_i = \mathbf{95.10\%}$.

---

## 6. Self-checks

> [!question]- 1. Why does a Level 3 Investment-Grade Audit cost much more than a Level 1 Walk-Through, and when is Level 3 strictly necessary?
> > [!success]- Answer
> > Level 1 uses only historical utility bills and a visual tour ($\pm 20\text{--}30\%$ accuracy), whereas Level 3 installs temporary sub-meters/data loggers over weeks, builds calibrated simulation models, and obtains contractor quotes ($\pm 5\%$ accuracy). Level 3 is required before committing major capital or signing bankable ESCO performance guarantees.

> [!question]- 2. When 1.0 MPa saturated condensate flashes to 0.15 MPa, why does the total enthalpy above 25 °C equal the sum of flash steam and remaining condensate enthalpies, and why bother flashing it?
> > [!success]- Answer
> > Throttling is isenthalpic ($h_1 = h_2$), so total energy above a reference state is unchanged. Flashing inside a dedicated flash vessel separates clean low-pressure vapor for process heating or deaeration instead of letting it blow away uselessly from an open condensate tank vent.

> [!question]- 3. Why must flue gas exit temperatures in an economizer or recuperator stay above roughly 135–160 °C when burning sulfur-bearing fuel?
> > [!success]- Answer
> > Sulfur oxidizes to $\text{SO}_3$ and combines with combustion water vapor to form sulfuric acid vapor. If the cold-end tube wall drops below the acid dew point, corrosive sulfuric acid condenses on the metal and rapidly destroys economizer tubes and air-preheater baskets.

> [!question]- 4. A critical pump bearing has an estimated P-F interval of 60 days from first ultrasonic/vibration onset to seizure. What is the maximum PdM inspection interval?
> > [!success]- Answer
> > At most half the P-F interval, so **$30\ \text{days}$** (monthly or shorter), guaranteeing at least one measurement detects the defect inside the P-F window with time to plan repairs.

> [!question]- 5. Why does fixed-interval calendar preventive replacement fail to improve reliability for electronic components or random-overload failures?
> > [!success]- Answer
> > Random failures have a constant hazard rate ($\beta = 1$, memoryless exponential model): a surviving unit is statistically as good as a new one, so scheduled replacement wastes remaining life and can even introduce infant-mortality defects from assembly disturbance.

> [!question]- 6. A machine has 480 min total shift time, 40 min scheduled break, 40 min unplanned breakdown, ideal cycle 0.5 min/unit, 720 units made, 684 good. Does the 40 min scheduled break reduce OEE Availability $A$?
> > [!success]- Answer
> > No. Scheduled breaks reduce Total Shift Time to Planned Production Time ($\text{PPT} = 440\ \text{min}$). Availability is $A = (440 - 40)/440 = 90.91\%$, $P = 0.5(720)/400 = 90.00\%$, $Q = 684/720 = 95.00\%$, and $\text{OEE} = 77.73\%$.

> [!question]- 7. Why is a boiler blowdown flash tank paired with a heat exchanger instead of using a flash tank alone?
> > [!success]- Answer
> > At $0.20\ \text{MPa}$ flash pressure, over $80\%$ of the blowdown mass remains as hot saturated brine at $120\ ^\circ\text{C}$. Without a liquid-to-liquid heat exchanger to cool that brine against cold makeup water, most of the sensible heat in the remaining brine would still go down the drain.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Steam pipe warm-up condensate load**
- **Spot it:** "warm-up", "minutes", "length of pipe", "specific weight kg/m", "specific heat", "$h_{fg}$".
- **3-Minute Steps:**
  1. Pipe mass $m_{\text{pipe}} = w\,L$.
  2. Sensible heat $Q = m_{\text{pipe}}\,c_p\,(T_{\text{sat}} - T_{\text{init}})$.
  3. Condensate mass $m_{\text{cond}} = Q / h_{fg}$.
  4. If asked for rate ($\text{kg/h}$), divide by warm-up time in hours ($t_{\text{min}}/60$).
- **Traps & conventions:** Reviewer stems sometimes print `28 g/m` for steel pipe; real pipe is `28 kg/m`. Use the problem's stated $c_p$ (often $0.6$ in local reviewers vs. $0.49\ \text{kJ/kg}\cdot{}^\circ\text{C}$ in handbooks).
- **Sanity check:** $150\text{--}180\ \text{m}$ of NPS 6 pipe warming through $\sim 150\text{--}190\ ^\circ\text{C}$ produces roughly $150\text{--}300\ \text{kg}$ of condensate.

**Pattern 2. Flash steam fraction and condensate recovery**
- **Spot it:** "condensate", "flash tank / flash vessel", "pressure drops from $P_1$ to $P_2$", "makeup water temperature".
- **3-Minute Steps:**
  1. Read $h_{f1}$ at $P_1$, and $h_{f2}, h_{fg2}, h_{g2}$ at $P_2$ from saturated steam tables.
  2. Flash fraction $x = (h_{f1} - h_{f2})/h_{fg2}$.
  3. Flash mass $\dot m_f = x\,\dot m_c$; remaining condensate $\dot m_{c2} = (1-x)\dot m_c$.
  4. Boiler heat saved: $\dot Q_{\text{flash}} = \dot m_f(h_{g2} - h_{\text{mu}})$ (or $\dot m_f h_{fg2}$ for LP coil latent duty); fuel saved $= \dot Q / (\eta_b\,\text{HHV})$.
- **Traps & conventions:** Always use **absolute pressure** for steam table lookups; watch gauge vs. abs. Do not confuse $h_{f1}$ (liquid enthalpy) with $h_{g1}$.
- **Sanity check:** Industrial flash fractions typically fall between **$8\%$ and $22\%$**; $x > 0.35$ signals a wrong enthalpy lookup.

**Pattern 3. Boiler continuous blowdown heat recovery**
- **Spot it:** "continuous blowdown", "TDS / ppm", "flash steam", "heat exchanger", "boiler efficiency with blowdown".
- **3-Minute Steps:**
  1. If TDS values are given, $\dot m_{bd} = \dot m_{fw}(C_{fw}/C_{\text{max}}) = \dot m_s\,[C_{fw}/(C_{\text{max}} - C_{fw})]$.
  2. Flash fraction $x = (h_{f,\text{drum}} - h_{f2})/h_{fg2}$.
  3. $\dot Q_{\text{flash}} = x\,\dot m_{bd}(h_{g2} - h_{\text{mu}})$; $\dot Q_{\text{HX}} = (1-x)\dot m_{bd}(h_{f2} - h_{\text{drain}})$.
  4. Total recovery efficiency $= (\dot Q_{\text{flash}} + \dot Q_{\text{HX}}) / [\dot m_{bd}(h_{f,\text{drum}} - h_{\text{mu}})]$.
- **Traps & conventions:** Check whether a boiler-efficiency problem treats $\dot m_{bd}(h_{f,\text{drum}} - h_{fw})$ as absorbed heat or waste loss.
- **Sanity check:** Combined flash + HX recovery typically captures **$85\text{--}95\%$** of blowdown energy above cold makeup water.

**Pattern 4. Waste heat recovery (recuperator / economizer)**
- **Spot it:** "flue gas", "preheat combustion air / feedwater", "effectiveness $\varepsilon$", "LMTD", "$UA$".
- **3-Minute Steps:**
  1. Compute $C_h = \dot m_h c_{p,h}$ and $C_c = \dot m_c c_{p,c}$; find $C_{\min} = \min(C_h, C_c)$.
  2. $\dot Q = \varepsilon\,C_{\min}(T_{h,\text{in}} - T_{c,\text{in}})$.
  3. Find $T_{c,\text{out}} = T_{c,\text{in}} + \dot Q/C_c$ and $T_{h,\text{out}} = T_{h,\text{in}} - \dot Q/C_h$.
  4. Compute counterflow $\Delta T_{\text{lm}}$ and $UA = \dot Q / \Delta T_{\text{lm}}$.
- **Traps & conventions:** $\dot Q_{\max}$ uses **$C_{\min}$**, never $C_{\max}$ or average $C$. Verify $T_{h,\text{out}}$ stays above acid dew point ($\sim 150\ ^\circ\text{C}$ for oil/coal).
- **Sanity check:** $T_{c,\text{out}} < T_{h,\text{in}}$ and $T_{h,\text{out}} > T_{c,\text{in}}$; counterflow LMTD lies strictly between $\Delta T_1$ and $\Delta T_2$.

**Pattern 5. OEE, Six Big Losses, and Availability**
- **Spot it:** "shift time", "planned stop", "breakdowns", "setup", "ideal cycle time", "good/defective units", "MTBF", "MTTR".
- **3-Minute Steps:**
  1. $\text{PPT} = \text{Shift} - \text{Planned Stop}$; $\text{OpTime} = \text{PPT} - (\text{Breakdowns} + \text{Setup})$; $A = \text{OpTime}/\text{PPT}$.
  2. $P = (\text{Ideal Cycle} \times N_{\text{total}}) / \text{OpTime}$.
  3. $Q = N_{\text{good}} / N_{\text{total}}$; $\text{OEE} = A \times P \times Q$.
  4. Cross-check: $\text{OEE} = (\text{Ideal Cycle} \times N_{\text{good}})/\text{PPT}$.
  5. Reliability: $\text{MTBF} = T_{\text{op}}/N_f$, $\text{MTTR} = T_{\text{rep}}/N_f$, $A_i = \text{MTBF}/(\text{MTBF} + \text{MTTR})$.
- **Traps & conventions:** Never include planned stops in Availability downtime; use **total** units (not good units) in Performance $P$ so quality defects are not double-counted.
- **Sanity check:** $A, P, Q \le 1.0$; $\text{OEE}$ is smaller than each individual factor.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units / Notes |
|---|---|---|
| Energy conversion | $1\ \text{kWh} = 3{,}600\ \text{kJ} = 0.0036\ \text{GJ}$; $1\ \text{toe} = 41.868\ \text{GJ}$ | IEA convention |
| Energy Use Intensity | $\text{EUI} = E_{\text{annual}} / A_{\text{floor}}$ | $\text{kWh/m}^2\cdot\text{yr}$ or $\text{GJ/m}^2\cdot\text{yr}$ |
| Specific Energy Consumption | $\text{SEC} = E_{\text{annual}} / \text{Production}$ | $\text{GJ/tonne}$ or $\text{kWh/unit}$ |
| Simple Payback Period | $\text{SPP} = \text{CAPEX} / \text{Annual Net Savings}$ | $\text{years}$ |
| Pipe warm-up condensate | $m_{\text{cond}} = \dfrac{m_{\text{pipe}}\,c_p\,(T_{\text{sat}} - T_{\text{init}})}{h_{fg}}$ | $\text{kg}$; $m_{\text{pipe}} = wL$ |
| Flash steam mass fraction | $x = \dfrac{h_{f1} - h_{f2}}{h_{fg2}}$ | dimensionless; $P_1, P_2$ absolute |
| Flash steam & return rates | $\dot m_f = x\,\dot m_c$, $\quad \dot m_{c2} = (1-x)\,\dot m_c$ | $\text{kg/s}$ or $\text{kg/h}$ |
| Flash heat recovered | $\dot Q_{\text{flash}} = \dot m_f\,(h_{g2} - h_{\text{mu}})$ | $\text{kW}$ (above makeup enthalpy) |
| Blowdown mass ratio | $\dfrac{\dot m_{bd}}{\dot m_{fw}} = \dfrac{C_{fw}}{C_{\text{max}}}$, $\quad \dfrac{\dot m_{bd}}{\dot m_s} = \dfrac{C_{fw}}{C_{\text{max}} - C_{fw}}$ | $C$ in $\text{ppm}$ TDS |
| WHR heat transfer | $\dot Q = \varepsilon\,C_{\min}\,(T_{h,\text{in}} - T_{c,\text{in}}) = U\,A\,\Delta T_{\text{lm}}$ | $\text{kW}$; $C = \dot m c_p$ in $\text{kW/K}$ |
| Counterflow LMTD | $\Delta T_{\text{lm}} = \dfrac{\Delta T_1 - \Delta T_2}{\ln(\Delta T_1 / \Delta T_2)}$ | $\Delta T_1 = T_{h,\text{in}} - T_{c,\text{out}}$, $\Delta T_2 = T_{h,\text{out}} - T_{c,\text{in}}$ |
| PdM inspection spacing | $\Delta t_{\text{inspect}} \le \frac{1}{2}\,(\text{P-F interval})$ | same time units as P-F |
| OEE & factors | $\text{OEE} = A \times P \times Q = \dfrac{t_{\text{ideal}} N_{\text{good}}}{\text{PPT}}$ | $A = \frac{t_{\text{op}}}{\text{PPT}}$, $P = \frac{t_{\text{ideal}} N_{\text{tot}}}{t_{\text{op}}}$, $Q = \frac{N_{\text{good}}}{N_{\text{tot}}}$ |
| MTBF, MTTR, failure rate | $\text{MTBF} = \dfrac{T_{\text{op}}}{N_f}$, $\quad \text{MTTR} = \dfrac{T_{\text{rep}}}{N_f}$, $\quad \lambda = \dfrac{1}{\text{MTBF}}$ | $\text{h}$; $\lambda$ in $\text{h}^{-1}$ |
| Inherent Availability | $A_i = \dfrac{\text{MTBF}}{\text{MTBF} + \text{MTTR}}$ | corrective repair only |

---

## Appendix B. Board traps

1. **Gauge vs. absolute pressure in flash steam:** Steam tables are indexed by absolute pressure. Add $101.325\ \text{kPa}$ (or $14.7\ \text{psi}$) to gauge readings before looking up $h_{f1}$, $h_{f2}$, and $h_{fg2}$.
2. **Pipe warm-up unit mass (`g/m` vs. `kg/m`):** Older reviewer reprints sometimes state `28 g/m` for steel pipe; steel NPS 6 Sch 40 weighs $28.3\ \text{kg/m}$, not $28\ \text{g/m}$.
3. **Pipe warm-up specific heat:** Local board items often specify $c_p = 0.6\ \text{kJ/kg}\cdot{}^\circ\text{C}$ for pipe steel, whereas ASME/textbook tables use $0.46\text{--}0.50\ \text{kJ/kg}\cdot{}^\circ\text{C}$. Follow the stem value when given.
4. **Flash steam denominator is $h_{fg2}$, not $h_{fg1}$:** Flashing occurs at the downstream pressure $P_2$, so latent heat is evaluated at $P_2$.
5. **Double-counting quality losses in OEE:** Performance $P$ uses **total** units produced ($N_{\text{good}} + N_{\text{reject}}$), and Quality $Q$ divides $N_{\text{good}}$ by $N_{\text{total}}$; using $N_{\text{good}}$ in both penalizes rejects twice.
6. **Planned stops in OEE Availability:** Scheduled breaks, planned PM outside shift runs, and idle no-order periods are subtracted before Planned Production Time (PPT); only unplanned stops and changeovers count in $A$.
7. **Inherent vs. Operational Availability:** $A_i = \text{MTBF}/(\text{MTBF}+\text{MTTR})$ counts corrective repair only; $A_o$ includes planned maintenance and logistics delays, so $A_o \le A_i$.
8. **Using $C_{\max}$ in $\varepsilon$-NTU:** $\dot Q_{\max}$ is always governed by $C_{\min} = \min(\dot m_h c_{p,h}, \dot m_c c_{p,c})$, because only the smaller-capacity stream can swing through the full $T_{h,\text{in}} - T_{c,\text{in}}$ span.
9. **Acid dew-point violation in WHR:** A theoretically high $\varepsilon$ that drives $T_{h,\text{out}}$ below $\sim 150\ ^\circ\text{C}$ on oil/coal flue gas causes rapid sulfuric acid corrosion in the cold end.
10. **Blowdown in boiler thermal efficiency:** Some Philippine reviewer items credit $\dot m_{bd}(h_{f,\text{drum}} - h_{fw})$ as absorbed boiler heat, whereas ASME PTC 4 and energy audits treat unrecovered blowdown as a heat loss.
11. **RA 11285 officer titles:** Type 1 DEs ($500{,}000\text{--}4{,}000{,}000\ \text{kWh/yr}$ statutory) require a **CECO**; Type 2 DEs ($> 4{,}000{,}000\ \text{kWh/yr}$ statutory) require a **CEM** and an EnMS.
12. **Keenan-Keyes vs. IAPWS-IF97 steam properties:** Philippine board books based on Keenan-Keyes differ from IAPWS-IF97 / Cengel 8e by $0.1\text{--}0.3\%$ in enthalpy; expect third-digit rounding tolerance.

---

## Appendix C. Source index

| Source | Pages / Clauses / Sections | Placed in |
|---|---|---|
| ASHRAE Standard 211-2018 | Sec. 3, 5.1–5.3 (Level 1, 2, 3 Energy Audits) | §1.1, Figure 1A |
| Republic Act No. 11285 (Philippines) | Sec. 4, 19–22; DOE DC2023-12-0037 (DE Tiers, CECO/CEM) | §1.2, Worked Example 1 |
| ISO 50001:2018 | Clauses 3.4, 4–10 (EnMS PDCA, EnB, EnPI, SEU) | §1.3, Figure 1B |
| Capote & Mandawe, *Power Plant Engineering Reviewer* | Ch. 18, pp. 623–627 (piping, steam traps, water hammer) | §2, §2.2 |
| Capote & Mandawe, *Industrial Plant Engineering* | Ch. 1, pp. 1-42 to 1-46 (LMTD, heat exchangers, furnace wall heat) | §3.2, Worked Example 5 |
| Cengel & Boles, *Thermodynamics* (8e SI / IAPWS-IF97) | Ch. 5, Table A-5 (saturated steam/water properties) | §2.1–2.3, Worked Examples 2–4 |
| Spirax Sarco / US DOE *Improving Steam System Performance* | Ch. 11, 14 (warm-up condensate, flash steam, blowdown recovery) | §2.1–2.3, Figure 2, Worked Examples 2–4 |
| US DOE *Waste Heat Recovery* | Ch. 1–3 (temperature grades, recuperators, regenerators, heat pipes, economizers) | §3.1–3.2, Figure 3, Worked Example 5 |
| Heizer & Render, *Operations Management* | Ch. 17 (Maintenance & Reliability, PM inventory, OEE, TPM) | §4.1, §5.1–5.4, Worked Example 6 |
| Moubray, *RCM II* & Nakajima, *Introduction to TPM* | RCM Ch. 1–2, 6–7 (P-F curve, 7 RCM questions, hidden failures); TPM Six Big Losses | §4.2–4.3, §5.1–5.2, Figures 4–5 |

---

[^warmup-typo]: Board-review compilations frequently reprint the pipe unit mass as `28 g/m` instead of `28 kg/m` (which would yield $\sim 0.3\ \text{kg}$ of condensate instead of $\sim 300\ \text{kg}$ for a $180\ \text{m}$ line) and specify $c_p = 0.6\ \text{kJ/kg}\cdot{}^\circ\text{C}$. Standard Schedule 40 NPS 6 steel pipe has $w = 28.26\ \text{kg/m}$ and carbon steel $c_p \approx 0.49\ \text{kJ/kg}\cdot{}^\circ\text{C}$.
[^blowdown-eff]: Under ASME PTC 4 (*Fired Steam Generators*) and industrial energy audit practice, unrecovered continuous blowdown leaving the drum at $h_{f1}$ represents a heat loss relative to makeup water. In contrast, certain Philippine board problems define boiler heat absorbed as $\dot m_s(h_s - h_{fw}) + \dot m_{bd}(h_{f,\text{drum}} - h_{fw})$, crediting the boiler for heating the blowdown water from feedwater temperature to drum saturation.
