---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: "Renewable Energy and Energy Management"
topic: "Energy storage & grid integration"
subtopic:
  - "Storage Technologies"
  - "Grid Integration"
semester: "3rd Year - 2nd Semester"
board-subject: PIPE
status: unread
concepts:
  - Grid energy storage taxonomy, power-to-energy ratio, and discharge duration
  - Round-trip efficiency, usable capacity, self-discharge, cycle life, and Levelized Cost of Storage (LCOS)
  - Containerized Battery Energy Storage Systems (BESS), BMS, and bidirectional Power Conversion Systems (PCS)
  - C-rate, State of Charge (SoC), Depth of Discharge (DoD), Peukert's law, and LFP vs. NMC vs. VRFB chemistries
  - Off-grid and microgrid battery bank series-parallel string sizing with autonomy and derating factors
  - Pumped Hydro Storage (PHS) head balance, reversible Francis pump-turbines, and Kalayaan PHS practice
  - Flywheel Energy Storage (FES) kinetic energy, speed-window utilization, and rotor hoop-stress limits
  - Compressed Air Energy Storage (diabatic vs. adiabatic CAES) and Thermal Energy Storage (chilled water, ice, molten salt)
  - Green hydrogen power-to-gas-to-power chain, electrolyzer specific energy consumption, and HHV vs. LHV efficiency
  - Net load, the solar duck curve, evening ramp rates, and renewable curtailment
  - Synchronous inertia constant H, the swing equation, Rate of Change of Frequency (RoCoF), and frequency nadir
  - Primary governor droop, AGC, Philippine NGCP Ancillary Services, and Grid-Following vs. Grid-Forming inverters
  - Radial distribution feeder reverse power flow, voltage rise, Volt-VAR smart inverter control, and R/X sensitivity
  - IEEE 1547-2018 ride-through and anti-islanding, Philippine Grid and Distribution Codes, and microgrid PCC operation
sources:
  - "Masters, Renewable and Efficient Electric Power Systems (2nd ed.), Chs. 6, 8, 9"
  - "Huggins, Energy Storage: Fundamentals, Materials and Applications (2nd ed.), Chs. 2, 4, 5, 11, 14"
  - "Kundur, Power System Stability and Control, Ch. 3 (pp. 128-138) & Ch. 11 (pp. 581-615)"
  - "Boyle (ed.), Renewable Energy: Power for a Sustainable Future (3rd ed.), Ch. 10 (Grid Integration)"
  - "IEEE Std 1547-2018 (DER Interconnection) & IEEE Std 519-2014 (Harmonic Control)"
  - "Philippine Grid Code (PGC 2016), Philippine Distribution Code (PDC 2017), and NGCP Ancillary Services Guidelines"
tags:
  - energy-storage
  - grid-integration
  - bess
  - pumped-hydro
  - green-hydrogen
  - frequency-stability
  - microgrids
  - renewable-energy-and-energy-management
  - reading-pack
needs:
  - "[[Power transmission & distribution]]"
  - "[[Electrochemistry and Corrosion]]"
---

# Energy storage & grid integration

> [!abstract] Overview
> - **Section 1** establishes why AC grids require storage to decouple generation from demand, classifies storage technologies by physical domain and discharge duration, and defines round-trip efficiency, usable capacity, and Levelized Cost of Storage (Worked Example 1).
> - **Section 2** examines Battery Energy Storage Systems (BESS) from cell racks and BMS to bidirectional PCS inverters, compares LFP, NMC, lead-acid, sodium-ion, and vanadium flow chemistries, and applies Peukert's law and series-parallel string sizing (Worked Example 2).
> - **Section 3** analyzes mechanical and thermal storage: Pumped Hydro Storage head balances and reversible Francis units, flywheel rotational energy and hoop-stress limits, diabatic versus adiabatic CAES, and chilled-water/ice thermal storage (Worked Examples 3 and 4).
> - **Section 4** traces the green hydrogen power-to-gas-to-power chain from electrolyzer specific energy consumption to compression losses and fuel-cell reconversion on HHV and LHV bases (Worked Example 5).
> - **Section 5** develops grid-level renewable integration: the solar duck curve, net-load ramping, synchronous inertia ($H$) and the swing equation ($\text{RoCoF}$), governor droop, NGCP Ancillary Services, and Grid-Following versus Grid-Forming inverters (Worked Example 6).
> - **Section 6** extends distribution feeder physics to reverse power flow voltage rise, Volt-VAR smart inverter control, IEEE 1547 and Philippine Grid/Distribution Code interconnection limits, and islanded microgrid operation (Worked Example 7).
> - **Section 7, Solving Guide, and Appendices** supply seven folded self-checks, a 3-minute board solving guide, a consolidated formula sheet, twelve board traps, and the source index.

**Sources.** Battery engineering, storage sizing, and distributed renewable integration follow Gilbert M. Masters, *Renewable and Efficient Electric Power Systems* (2nd ed., cited as *Masters*), Robert A. Huggins, *Energy Storage: Fundamentals, Materials and Applications* (2nd ed., cited as *Huggins*), and Godfrey Boyle (ed.), *Renewable Energy: Power for a Sustainable Future* (3rd ed., cited as *Boyle*). Grid inertia, swing-equation dynamics, and governor droop follow Prabha Kundur, *Power System Stability and Control* (cited as *Kundur*). Interconnection standards and Philippine grid operating limits follow *IEEE Std 1547-2018*, *IEEE Std 519-2014*, the *Philippine Grid Code (PGC 2016)*, the *Philippine Distribution Code (PDC 2017)*, and *NGCP Ancillary Services* rules.

**How to read this pack.** Sections 1 through 4 cover the storage hardware itself, moving from system-level metrics to batteries, mechanical/thermal plants, and hydrogen. Sections 5 and 6 shift to the grid side, showing how variable solar and wind plants affect bulk frequency stability and local feeder voltage. Work through all seven examples in sequence, because round-trip efficiency, head-loss signs, and per-unit voltage approximations recur across the Solving Guide.

**Assumed background.** Galvanic versus electrolytic polarity, Nernst potentials, Faraday's laws of water electrolysis ($F = 96{,}485\ \text{C/mol }e^-$), and battery/fuel-cell half-reactions come from [[Electrochemistry and Corrosion]]. Philippine 60 Hz grid voltage tiers ($500\text{ kV}$ down to $230\text{ V}$), three-phase power ($P = \sqrt{3}\,V_L I_L \cos\phi$), radial feeders, and short-line voltage drops come from [[Power transmission & distribution]]. Hydroelectric head calculations connect to [[Hydroelectric Power Plants]], solar PV and molten-salt storage connect to [[Solar energy engineering]], and levelized cost discounting connects to [[Power Plant Economics]].

## 1. Storage fundamentals and performance metrics

An alternating-current electric grid has almost zero intrinsic energy buffer. Every megawatt drawn by motors, chillers, and lighting must be generated at that exact instant, or the rotational speed of every synchronous turbine-generator on the network changes within milliseconds *(Kundur Ch. 11, p. 581; Masters Ch. 9, p. 485)*. Historically, utilities maintained this balance by throttling fuel valves on dispatchable coal, diesel, and gas plants. When variable renewable energy (VRE) such as solar PV and wind supplies a large share of generation, output follows cloud passage and diurnal cycles instead of consumer demand. **Energy storage** breaks that rigid simultaneity by absorbing surplus electrical energy during low-demand or high-solar hours, holding it in chemical, mechanical, or thermal form, and injecting it back onto the grid when demand rises or a generator trips *(Boyle Ch. 10, pp. 420-426)*.

### 1.1 Taxonomy by physical domain and discharge duration

Storage technologies do not compete on a single metric. A grid operator chooses a technology by matching two independent dimensions: **rated power** ($P_{\text{rated}}$, in kW or MW, which sets how fast energy enters or leaves) and **discharge duration** ($h = E_{\text{nom}} / P_{\text{rated}}$, in seconds, hours, or days, which sets how long rated power can be sustained) *(Huggins Ch. 2, pp. 18-24; Masters Ch. 9, pp. 488-492)*.

![[re-es-01-storage-power-duration-map.webp|540]]
*Grid energy storage technologies mapped by rated power ($P_{\text{rated}}$) and discharge duration ($E/P$), with diagonal iso-energy lines and grid-service domains. Adapted from Huggins Ch. 2 and DOE/EPRI storage taxonomy.*

| Physical domain | Representative technologies | Typical power scale | Discharge duration | Typical AC-AC RTE | Primary grid role |
|---|---|---|---|---|---|
| **Electrical / Magnetic** | Supercapacitors (EDLC), SMES | $10\text{ kW}\text{--}10\text{ MW}$ | Seconds to $1\text{ min}$ | $85\%\text{--}95\%$ | Power quality, voltage sag ride-through |
| **Mechanical (Kinetic)** | Flywheels (FES) | $100\text{ kW}\text{--}20\text{ MW}$ | $15\text{ s}\text{--}15\text{ min}$ | $80\%\text{--}90\%$ | Fast frequency regulation, UPS bridging |
| **Electrochemical (Closed)** | Li-ion (LFP, NMC), Lead-acid, Na-ion | $10\text{ kW}\text{--}500\text{ MW}$ | $0.5\text{ h}\text{--}6\text{ h}$ | $80\%\text{--}90\%$ | Diurnal solar shifting, peak shaving, FFR |
| **Electrochemical (Flow)** | Vanadium Redox Flow (VRFB) | $200\text{ kW}\text{--}50\text{ MW}$ | $4\text{ h}\text{--}12\text{ h}$ | $65\%\text{--}75\%$ | Multi-hour shifting, high cycle count |
| **Thermal (TES)** | Chilled water, ice, molten salt | $500\text{ kW}_{\text{th}}\text{--}300\text{ MW}_{\text{th}}$ | $4\text{ h}\text{--}12\text{ h}$ | $70\%\text{--}95\%$ (thermal) | HVAC peak shaving, CSP dispatch |
| **Mechanical (Potential / Pressure)** | Pumped Hydro (PHS), CAES | $50\text{ MW}\text{--}3\text{ GW}$ | $6\text{ h}\text{--}24\text{ h}$ | $70\%\text{--}80\%$ (PHS); $45\%\text{--}65\%$ (CAES) | Bulk load leveling, spinning reserve |
| **Chemical (Power-to-Gas)** | Green $\text{H}_2$ (Electrolyzer + Storage + FC/GT) | $5\text{ MW}\text{--}1\text{ GW}$ | Days to months | $28\%\text{--}42\%$ | Seasonal storage, industrial decarbonization |

> [!tip] Quick fact
> **Power-to-energy decoupling:** In closed batteries (Li-ion, lead-acid), energy and power scale together because both live inside the same sealed cells. In **Pumped Hydro**, **Flow Batteries (VRFB)**, **Thermal Storage**, and **Green Hydrogen**, energy capacity (reservoir volume or tank size) scales independently of power capacity (turbine, cell stack, or electrolyzer rating).

### 1.2 Core performance and economic metrics

Every storage sizing or economic problem rests on four definitions *(Masters Ch. 9, pp. 490-494; Huggins Ch. 2, pp. 20-26)*:

> [!info] Round-trip efficiency ($\eta_{\text{RTE}}$)
> **Round-trip efficiency** is the ratio of net AC electrical energy delivered back to the grid during discharge to the total AC electrical energy drawn from the grid during charging over one complete cycle; both power conversion and auxiliary (HVAC/pump) losses are included.
>
> Formula: $\eta_{\text{RTE}} = \dfrac{E_{\text{out}}}{E_{\text{in}}} = \eta_{\text{charge}} \cdot \eta_{\text{storage}} \cdot \eta_{\text{discharge}}$
>
> Units: dimensionless or $\%$
>
> Example: A BESS that draws $100\text{ MWh}$ to deliver $86\text{ MWh}$ has $\eta_{\text{RTE}} = 86\%$.
>
> *(Masters Ch. 9, p. 491; Huggins Ch. 2, p. 22)*

> [!info] Usable energy capacity and discharge duration
> **Usable energy capacity** ($E_{\text{usable}}$) is the nameplate energy capacity ($E_{\text{nom}}$) multiplied by the allowable Depth of Discharge ($\text{DoD}$). **Discharge duration** ($h$) is the time a storage plant can deliver its rated power continuously.
>
> Formula: $E_{\text{usable}} = E_{\text{nom}} \cdot \text{DoD} \qquad\text{and}\qquad h = \dfrac{E_{\text{nom}}}{P_{\text{rated}}}$
>
> Units: $E$ in $\text{kWh}$ or $\text{MWh}$; $P_{\text{rated}}$ in $\text{kW}$ or $\text{MW}$; $h$ in $\text{h}$.
>
> *(Masters Ch. 9, pp. 490-492)*

To compare storage technologies on an equal economic footing, engineers compute the **Levelized Cost of Storage (LCOS)**, the storage counterpart to the Levelized Cost of Energy (LCOE) from [[Power Plant Economics]]. LCOS equals the annualized total cost (capital recovery, fixed O&M, and charging electricity cost) divided by the annual discharged electrical energy *(Masters Ch. 9; Lazard LCOS methodology)*:

$$\text{LCOS} = \frac{C_{\text{capex}} \cdot \text{CRF} + C_{\text{O\&M}} + c_{\text{charge}} \cdot E_{\text{in,yr}}}{E_{\text{out,yr}}}$$

where the Capital Recovery Factor is $\text{CRF} = \dfrac{r(1+r)^n}{(1+r)^n - 1}$, $r$ is the annual discount rate, $n$ is the project life in years, $c_{\text{charge}}$ is the charging electricity price, and $E_{\text{in,yr}} = E_{\text{out,yr}} / \eta_{\text{RTE}}$. Notice that lower round-trip efficiency increases LCOS directly because you must buy $1/\eta_{\text{RTE}}$ units of charging energy for every unit you sell back.

> [!tip] Quick fact
> **Self-discharge** is the gradual loss of stored energy while idle (no external load). Typical rates: Li-ion $1\%\text{--}3\%$/month, lead-acid $3\%\text{--}10\%$/month, pumped hydro evaporation $< 1\%$/month, and flywheels $3\%\text{--}20\%$/hour due to bearing and windage drag (making flywheels unsuitable for multi-day holding).

> [!example] Worked Example 1. Utility BESS Energy Throughput, Round-Trip Efficiency, and LCOS
> *(Board-format storage economics example aligned to Masters Ch. 9 and [[Power Plant Economics]])*
>
> A utility-scale lithium-ion BESS is rated at $20\text{ MW} / 80\text{ MWh}$ ($4\text{-hour}$ duration) with an installed capital cost of $\$280/\text{kWh}$ of nameplate capacity, fixed O&M of $\$10/\text{kW}\cdot\text{yr}$, an allowable $\text{DoD}$ of $85\%$, and an AC-to-AC round-trip efficiency of $86\%$. The plant executes $300\text{ full usable cycles per year}$ over a $15\text{-year}$ life at an $8\%$ annual discount rate. Off-peak solar charging electricity costs $\$0.05/\text{kWh}$. Calculate (a) the annual discharged energy and annual charging energy drawn from the grid, and (b) the Levelized Cost of Storage (LCOS) in $\text{USD/kWh}$ and $\text{USD/MWh}$.
>
> **Basis:** Constant annual cycles and constant charging price; no salvage value; degradation augmentation neglected for first-order LCOS.
>
> **Step 1. Compute usable energy per cycle and annual energy throughput (Part a).**
> $$E_{\text{usable}} = E_{\text{nom}} \cdot \text{DoD} = (80\text{ MWh})(0.85) = 68.00\text{ MWh/cycle}$$
> $$E_{\text{out,yr}} = (68.00\text{ MWh/cycle})(1{,}000\ \text{kWh/MWh})(300\text{ cycles/yr}) = 20{,}400{,}000\text{ kWh/yr} = 20.40\text{ GWh/yr}$$
> $$E_{\text{in,yr}} = \frac{E_{\text{out,yr}}}{\eta_{\text{RTE}}} = \frac{20{,}400{,}000\text{ kWh/yr}}{0.86} = 23{,}720{,}930\text{ kWh/yr} \approx 23.72\text{ GWh/yr}$$
>
> **Step 2. Compute total capital cost and Capital Recovery Factor (CRF).**
> $$C_{\text{capex}} = (80{,}000\text{ kWh})(\text{USD }280/\text{kWh}) = \text{USD }22{,}400{,}000$$
> $$\text{CRF} = \frac{r(1+r)^n}{(1+r)^n - 1} = \frac{0.08(1.08)^{15}}{(1.08)^{15} - 1} = \frac{0.08(3.17217)}{2.17217} = 0.116830\text{ yr}^{-1}$$
> $$C_{\text{capex,yr}} = (\text{USD }22{,}400{,}000)(0.116830\text{ yr}^{-1}) = \text{USD }2{,}616{,}982/\text{yr}$$
>
> **Step 3. Compute annual fixed O&M and charging electricity costs.**
> $$C_{\text{O\&M}} = (20{,}000\text{ kW})(\text{USD }10/\text{kW}\cdot\text{yr}) = \text{USD }200{,}000/\text{yr}$$
> $$C_{\text{charge,yr}} = (23{,}720{,}930\text{ kWh/yr})(\text{USD }0.05/\text{kWh}) = \text{USD }1{,}186{,}047/\text{yr}$$
>
> **Step 4. Sum annual costs and divide by annual discharged energy (Part b).**
> $$C_{\text{total,yr}} = 2{,}616{,}982 + 200{,}000 + 1{,}186{,}047 = \text{USD }4{,}003{,}028/\text{yr}$$
> $$\text{LCOS} = \frac{\text{USD }4{,}003{,}028/\text{yr}}{20{,}400{,}000\text{ kWh/yr}} = \text{USD }0.1962/\text{kWh} = \text{USD }196.23/\text{MWh}$$
>
> > [!success] Answer
> > (a) $E_{\text{out,yr}} = 20.40\text{ GWh/yr}$ discharged, $E_{\text{in,yr}} = 23.72\text{ GWh/yr}$ charged; (b) $\text{LCOS} = \$0.1962/\text{kWh}$ ($\$196.23/\text{MWh}$).

## 2. Battery Energy Storage Systems (BESS)

A utility-scale Battery Energy Storage System sits inside standard 20-foot or 40-foot weatherproof steel enclosures mounted on a concrete pad next to a substation. Inside each enclosure, thousands of individual electrochemical cells are wired in series into **modules** to raise voltage, stacked into vertical **racks** (reaching $800\text{ V}$ to $1{,}500\text{ V DC}$), and paralleled onto a DC busbar. Each rack carries a **Battery Management System (BMS)** that monitors cell voltages and temperatures, balances charge across series cells, and opens DC contactors before any cell overcharges or enters thermal runaway. Outside the enclosure, a **Power Conversion System (PCS)** (a four-quadrant bidirectional IGBT or SiC inverter) converts DC to three-phase 60 Hz AC and feeds a step-up transformer connected to the utility grid *(Masters Ch. 9, pp. 495-504; Huggins Ch. 11)*.

![[re-es-02-bess-architecture-and-discharge.webp|540]]
*Utility-scale containerized BESS electrical and control architecture (left) and Peukert capacity derating curves comparing LFP lithium-ion ($k \approx 1.03$) against lead-acid ($k = 1.20$) across discharge C-rates (right). Computed from Peukert's relation and Masters Ch. 9.*

### 2.1 Electrochemical operating metrics and Peukert's law

The underlying redox half-reactions, cell potentials, and galvanic-versus-electrolytic polarity reversal during discharge and charge are established in [[Electrochemistry and Corrosion]]. At the BESS engineering level, four operational quantities govern sizing and control *(Masters Ch. 9, pp. 494-500; Huggins Ch. 11, pp. 185-195)*:

> [!info] State of Charge (SoC), Depth of Discharge (DoD), and C-rate
> **State of Charge ($\text{SoC}$)** is the fraction of remaining available charge relative to nominal capacity ($100\%$ when fully charged, $0\%$ when empty). **Depth of Discharge ($\text{DoD}$)** is the fraction removed from a full state: $\text{DoD} = 1 - \text{SoC}$.
>
> **C-rate** normalizes charge or discharge current $I$ to the battery's nominal ampere-hour capacity $C_{\text{nom}}$: a $1\text{C}$ rate discharges the full nominal capacity in $1\text{ hour}$, while $0.25\text{C}$ ($C/4$) discharges it in $4\text{ hours}$.
>
> Formula: $\text{C-rate} = \dfrac{I}{C_{\text{nom}}} = \dfrac{1}{t_{\text{nom}}}$
>
> Units: $\text{SoC}$ and $\text{DoD}$ dimensionless or $\%$; $\text{C-rate}$ in $\text{h}^{-1}$.
>
> *(Masters Ch. 9, pp. 495-496)*

Because every real battery has internal resistance ($R_{\text{int}}$) and activation/concentration overpotentials, its charging voltage exceeds its open-circuit voltage ($V_{\text{ch}} = E_{\text{oc}} + I R_{\text{int}}$) while its discharging voltage falls below it ($V_{\text{dis}} = E_{\text{oc}} - I R_{\text{int}}$). Battery energy efficiency therefore splits into two factors *(Huggins Ch. 11, p. 192)*:

$$\eta_E = \eta_C \cdot \eta_V = \left(\frac{Q_{\text{dis}}}{Q_{\text{ch}}}\right)\left(\frac{\bar{V}_{\text{dis}}}{\bar{V}_{\text{ch}}}\right)$$

where $\eta_C$ is **coulombic efficiency** (above $99\%$ in Li-ion; $85\%\text{--}92\%$ in flooded lead-acid due to gassing side reactions) and $\eta_V$ is **voltaic efficiency** (typically $88\%\text{--}95\%$ depending on C-rate).

In lead-acid batteries, fast discharging depletes sulfuric acid inside the porous lead plates faster than fresh acid can diffuse in from the bulk electrolyte. That diffusion lag cuts deliverable ampere-hours sharply. **Peukert's law** models this rate-dependent capacity loss *(Masters Ch. 9, pp. 496-498)*:

$$t_{\text{actual}} = t_{\text{ref}} \left(\frac{I_{\text{ref}}}{I}\right)^k \qquad\text{and}\qquad C_{\text{eff}} = I \cdot t_{\text{actual}} = C_{\text{ref}} \left(\frac{I_{\text{ref}}}{I}\right)^{k-1}$$

where $C_{\text{ref}}$ is the manufacturer's rated capacity at reference discharge time $t_{\text{ref}}$ (commonly $20\text{ h}$, giving $I_{\text{ref}} = C_{20}/20$), and $k$ is the **Peukert exponent** ($k = 1.15\text{--}1.30$ for lead-acid; $k \approx 1.02\text{--}1.05$ for lithium-ion, meaning Li-ion retains over $90\%$ of its capacity even at $1\text{C}\text{--}2\text{C}$).

> [!tip] Quick fact
> **Why grid BESS uses LFP over NMC:** Lithium iron phosphate ($\text{LiFePO}_4$, LFP) has lower gravimetric energy density than nickel manganese cobalt (NMC), which matters in aircraft and electric cars but not in stationary shipping containers. LFP wins stationary grid projects because its strong $\text{P-O}$ covalent bond resists oxygen release at high temperature (thermal runaway onset $\sim 270\ ^\circ\text{C}$ versus $\sim 180\text{--}210\ ^\circ\text{C}$ for NMC), uses no cobalt, and delivers $4{,}000\text{--}8{,}000$ deep cycles.

### 2.2 Grid battery chemistries and flow batteries

| Chemistry | Nominal cell voltage | Specific energy ($\text{Wh/kg}$) | Typical DoD | Cycle life (at rated DoD) | AC-AC RTE | Key engineering trade-off |
|---|---|---|---|---|---|---|
| **Lead-acid (VRLA / Flooded)** | $2.0\text{ V}$ | $30\text{--}50$ | $50\%$ | $500\text{--}1{,}500$ | $75\%\text{--}82\%$ | Lowest upfront cost; heavy, severe Peukert loss, sulfation below $50\%$ SoC |
| **Li-ion LFP ($\text{LiFePO}_4$)** | $3.2\text{ V}$ | $120\text{--}180$ | $80\%\text{--}90\%$ | $4{,}000\text{--}8{,}000$ | $85\%\text{--}90\%$ | Dominant stationary grid chemistry; flat voltage plateau, high thermal stability |
| **Li-ion NMC** | $3.6\text{--}3.7\text{ V}$ | $180\text{--}260$ | $80\%\text{--}90\%$ | $2{,}000\text{--}4{,}000$ | $85\%\text{--}90\%$ | Compact footprint; higher thermal-runaway risk, cobalt supply cost |
| **Sodium-ion ($\text{Na}^+$)** | $3.0\text{--}3.2\text{ V}$ | $100\text{--}160$ | $80\%\text{--}90\%$ | $3{,}000\text{--}6{,}000$ | $82\%\text{--}88\%$ | Abundant sodium; zero lithium/cobalt, safe shipping at $0\text{ V}$ |
| **Vanadium Redox Flow (VRFB)** | $1.25\text{--}1.4\text{ V}$ | $15\text{--}25$ | $100\%$ | $15{,}000\text{--}20{,}000$ | $65\%\text{--}75\%$ | Decoupled power/energy; non-flammable aqueous acid, pump parasitic loss |

In a **Vanadium Redox Flow Battery (VRFB)**, energy is stored in two external fiberglass tanks holding liquid vanadium sulfate electrolyte ($\text{V}^{2+}/\text{V}^{3+}$ on the negative side; $\text{VO}^{2+}/\text{VO}_2^+$ on the positive side). Centrifugal pumps circulate both liquids through a proton-exchange membrane cell stack where electron transfer happens *(Huggins Ch. 14, pp. 245-254)*. Because both half-cells use vanadium ions, cross-membrane mixing causes no permanent capacity degradation and can be rebalanced chemically. Doubling storage duration from $4\text{ h}$ to $8\text{ h}$ requires only larger electrolyte tanks while the membrane stack stays unchanged.

### 2.3 Battery bank sizing and series-parallel string design

Sizing an off-grid or microgrid battery bank requires matching both energy capacity and DC bus voltage *(Masters Ch. 9, pp. 500-505)*:

$$E_{\text{req}} = \frac{E_{\text{load,day}} \cdot N_{\text{aut}}}{\text{DoD}_{\max} \cdot \eta_{\text{inv}} \cdot \eta_{\text{derate}}} \qquad\text{and}\qquad C_{\text{Ah,req}} = \frac{1{,}000\,E_{\text{req}}}{V_{\text{bus}}}$$

The number of cells in series sets the nominal DC bus voltage ($N_s = V_{\text{bus}} / V_{\text{cell}}$), and the number of parallel strings meets the required ampere-hour capacity ($N_p = \lceil C_{\text{Ah,req}} / C_{\text{cell}} \rceil$).

> [!example] Worked Example 2. Microgrid LFP Bank Sizing and Lead-Acid Peukert Check
> *(Board-format battery sizing example aligned to Masters Ch. 9, pp. 496-505)*
>
> (a) A remote Philippine telecom and weather station draws an average AC load of $18.0\text{ kWh/day}$. Design a nominal $51.2\text{ V DC}$ lithium iron phosphate (LFP) battery bank for $2.0\text{ days}$ of autonomy using $3.2\text{ V}$, $200\text{ Ah}$ prismatic LFP cells. Assume maximum allowable $\text{DoD} = 80\%$, inverter efficiency $\eta_{\text{inv}} = 94\%$, and combined wiring/temperature derating factor $\eta_{\text{derate}} = 95\%$. Determine the series-parallel configuration ($N_s \times N_p$), total cell count, and installed capacity in $\text{kWh}$.
> (b) A separate backup cabinet uses a single $200\text{ Ah}$ ($C_{20}$) lead-acid battery with Peukert exponent $k = 1.20$. If discharged continuously at $50\text{ A}$, find its actual runtime and effective ampere-hour capacity compared with the ideal $4.0\text{ h}$ rating.
>
> **Basis:** Nominal LFP cell voltage $3.2\text{ V}$; Peukert reference time $t_{\text{ref}} = 20\text{ h}$.
>
> **Step 1. Compute required battery bank energy and ampere-hour capacity (Part a).**
> $$E_{\text{req}} = \frac{E_{\text{load,day}} \cdot N_{\text{aut}}}{\text{DoD}_{\max} \cdot \eta_{\text{inv}} \cdot \eta_{\text{derate}}} = \frac{(18.0\text{ kWh/day})(2.0\text{ days})}{(0.80)(0.94)(0.95)} = \frac{36.0\text{ kWh}}{0.7144} = 50.392\text{ kWh}$$
> $$C_{\text{Ah,req}} = \frac{(50.392\text{ kWh})(1{,}000\text{ Wh/kWh})}{51.2\text{ V}} = 984.22\text{ Ah}$$
>
> **Step 2. Determine series cells, parallel strings, and installed bank capacity.**
> $$N_s = \frac{V_{\text{bus}}}{V_{\text{cell}}} = \frac{51.2\text{ V}}{3.2\text{ V/cell}} = 16\text{ cells in series}$$
> $$N_p = \left\lceil \frac{984.22\text{ Ah}}{200\text{ Ah/string}} \right\rceil = \lceil 4.921 \rceil = 5\text{ parallel strings}$$
> $$N_{\text{total}} = N_s \cdot N_p = (16)(5) = 80\text{ cells}$$
> $$C_{\text{inst}} = (5)(200\text{ Ah}) = 1{,}000\text{ Ah} \implies E_{\text{inst}} = \frac{(1{,}000\text{ Ah})(51.2\text{ V})}{1{,}000\text{ Wh/kWh}} = 51.20\text{ kWh}$$
>
> **Step 3. Apply Peukert's law to the $200\text{ Ah}$ lead-acid battery at $50\text{ A}$ (Part b).**
> $$I_{\text{ref}} = \frac{C_{20}}{t_{\text{ref}}} = \frac{200\text{ Ah}}{20\text{ h}} = 10.0\text{ A}$$
> $$t_{\text{actual}} = t_{\text{ref}}\left(\frac{I_{\text{ref}}}{I}\right)^k = (20\text{ h})\left(\frac{10.0\text{ A}}{50.0\text{ A}}\right)^{1.20} = (20\text{ h})(0.20)^{1.20} = (20\text{ h})(0.14496) = 2.899\text{ h}$$
> $$C_{\text{eff}} = I \cdot t_{\text{actual}} = (50.0\text{ A})(2.899\text{ h}) = 144.96\text{ Ah} \quad (72.5\%\text{ of }C_{20})$$
>
> > [!success] Answer
> > (a) $16\text{S}5\text{P}$ configuration ($80\text{ cells}$ total), installed capacity $1{,}000\text{ Ah}$ ($51.20\text{ kWh}$); (b) Lead-acid actual runtime $2.90\text{ h}$ (vs. $4.00\text{ h}$ ideal), effective capacity $145.0\text{ Ah}$ ($72.5\%$ of rated).

## 3. Mechanical and thermal energy storage

When a grid needs hundreds of megawatts for $6$ to $12\text{ hours}$, or when a commercial building needs to shift afternoon chiller loads, mechanical and thermal plants outlast electrochemical cells by decades.

### 3.1 Pumped Hydro Storage (PHS)

A **Pumped Hydro Storage** plant consists of two water reservoirs separated by a vertical elevation difference ($H_{\text{gross}}$), linked by a steel-lined tunnel or penstock feeding a powerhouse equipped with a **reversible Francis pump-turbine** coupled to a synchronous motor-generator. During off-peak hours (or midday solar surplus), the electrical machine runs as a motor, driving the Francis runner backward as a centrifugal pump to lift water from the lower reservoir to the upper reservoir. During peak demand, the penstock valves open in reverse and water drops through the same runner to drive the machine as a synchronous generator *(Huggins Ch. 4, pp. 49-54; [[Hydroelectric Power Plants]])*.

![[re-es-03-phs-and-mechanical-storage.webp|540]]
*Pumped Hydro Storage gross and net head balance during generating and pumping modes (left) and flywheel usable kinetic energy fraction versus speed ratio $\omega_{\min}/\omega_{\max}$ (right). Data matches Worked Examples 3 and 4.*

Friction in the penstock acts against the flow in **both** directions, which creates an asymmetric head penalty *(Huggins Ch. 4, p. 52)*:
- **Generating mode (downward flow):** Friction reduces the effective head driving the turbine, so $H_{\text{net},g} = H_{\text{gross}} - h_{f,g}$.
- **Pumping mode (upward flow):** The pump must overcome both gravity and pipe friction, so $H_{\text{net},p} = H_{\text{gross}} + h_{f,p}$.

For an active water volume $V$ (density $\rho = 1{,}000\ \text{kg/m}^3$), turbine-generator efficiency $\eta_t$, and pump-motor efficiency $\eta_p$, the generated energy, pumping energy, and overall round-trip efficiency are:

$$E_{\text{gen}} = \rho g V H_{\text{net},g}\,\eta_t \qquad\qquad E_{\text{pump}} = \frac{\rho g V H_{\text{net},p}}{\eta_p} \qquad\qquad \eta_{\text{PHS}} = \frac{E_{\text{gen}}}{E_{\text{pump}}} = \eta_t \eta_p \left(\frac{H_{\text{net},g}}{H_{\text{net},p}}\right)$$

> [!tip] Quick fact
> **Philippine PHS benchmark:** The **Kalayaan Pumped Storage Power Plant** in Laguna (commissioned 1982, expanded to $4 \times 184\text{ MW} = 736\text{ MW}$) pumps water from Laguna de Bay up roughly $286\text{ m}$ into Lake Caliraya during off-peak hours and is the Luzon grid's primary bulk peaking and black-start reserve.

> [!example] Worked Example 3. Pumped Hydro Storage Sizing, Power Output, and Round-Trip Efficiency
> *(Board-format PHS calculation aligned to Huggins Ch. 4 and [[Hydroelectric Power Plants]])*
>
> A pumped hydro storage plant operates between an upper and lower reservoir with a gross head $H_{\text{gross}} = 280\text{ m}$ and an active water volume $V = 2.40 \times 10^6\text{ m}^3$. Penstock friction head loss is $h_{f,g} = 6.0\text{ m}$ during a $6.0\text{-hour}$ generating cycle ($\eta_t = 90\%$) and $h_{f,p} = 7.5\text{ m}$ during a $7.0\text{-hour}$ pumping cycle ($\eta_p = 88\%$). Calculate (a) net generating energy ($\text{MWh}$) and average generating power ($\text{MW}$), (b) electrical energy required for pumping ($\text{MWh}$) and average pumping power ($\text{MW}$), and (c) overall round-trip efficiency $\eta_{\text{PHS}}$.
>
> **Basis:** Water density $\rho = 1{,}000\ \text{kg/m}^3$; $g = 9.81\ \text{m/s}^2$; $1\text{ MWh} = 3.6 \times 10^9\text{ J}$.
>
> **Step 1. Compute net heads for generating and pumping.**
> $$H_{\text{net},g} = H_{\text{gross}} - h_{f,g} = 280.0\text{ m} - 6.0\text{ m} = 274.0\text{ m}$$
> $$H_{\text{net},p} = H_{\text{gross}} + h_{f,p} = 280.0\text{ m} + 7.5\text{ m} = 287.5\text{ m}$$
>
> **Step 2. Compute generating energy and average power (Part a).**
> $$E_{\text{gen}} = \rho g V H_{\text{net},g}\,\eta_t = (1{,}000\ \text{kg/m}^3)(9.81\ \text{m/s}^2)(2.40 \times 10^6\text{ m}^3)(274.0\text{ m})(0.90) = 5.8059 \times 10^{12}\text{ J}$$
> $$E_{\text{gen,MWh}} = \frac{5.8059 \times 10^{12}\text{ J}}{3.6 \times 10^9\text{ J/MWh}} = 1{,}612.76\text{ MWh}$$
> $$P_{\text{gen}} = \frac{1{,}612.76\text{ MWh}}{6.0\text{ h}} = 268.79\text{ MW}$$
>
> **Step 3. Compute pumping energy and average pumping power (Part b).**
> $$E_{\text{pump}} = \frac{\rho g V H_{\text{net},p}}{\eta_p} = \frac{(1{,}000\ \text{kg/m}^3)(9.81\ \text{m/s}^2)(2.40 \times 10^6\text{ m}^3)(287.5\text{ m})}{0.88} = 7.6919 \times 10^{12}\text{ J}$$
> $$E_{\text{pump,MWh}} = \frac{7.6919 \times 10^{12}\text{ J}}{3.6 \times 10^9\text{ J/MWh}} = 2{,}136.65\text{ MWh}$$
> $$P_{\text{pump}} = \frac{2{,}136.65\text{ MWh}}{7.0\text{ h}} = 305.24\text{ MW}$$
>
> **Step 4. Compute round-trip efficiency and verify with the head-ratio form (Part c).**
> $$\eta_{\text{PHS}} = \frac{E_{\text{gen,MWh}}}{E_{\text{pump,MWh}}} = \frac{1{,}612.76\text{ MWh}}{2{,}136.65\text{ MWh}} = 0.7548 = 75.48\%$$
> Check: $\eta_t \eta_p (H_{\text{net},g}/H_{\text{net},p}) = (0.90)(0.88)(274.0/287.5) = 75.48\%$.
>
> > [!success] Answer
> > (a) $E_{\text{gen}} = 1{,}612.8\text{ MWh}$, $P_{\text{gen}} = 268.8\text{ MW}$; (b) $E_{\text{pump}} = 2{,}136.7\text{ MWh}$, $P_{\text{pump}} = 305.2\text{ MW}$; (c) $\eta_{\text{PHS}} = 75.48\%$.

### 3.2 Flywheel Energy Storage (FES) and Compressed Air (CAES)

A modern grid **Flywheel Energy Storage** unit encloses a hollow carbon-fiber composite cylinder inside an evacuated steel containment vessel (to eliminate aerodynamic windage drag), levitated on active magnetic bearings (to eliminate mechanical friction) and spun at $15{,}000\text{--}50{,}000\text{ rpm}$ by a permanent-magnet motor-generator *(Huggins Ch. 4, pp. 55-61)*. Stored kinetic energy is:

$$E = \frac{1}{2} I \omega^2 \qquad\text{where } I = \frac{1}{2} m (r_o^2 + r_i^2)\text{ for a hollow cylinder}$$

Because the motor-generator's back-EMF voltage drops linearly with speed $\omega$, power electronics cannot practically extract energy down to zero rpm. Operating between $\omega_{\max}$ and $\omega_{\min}$ yields a usable energy fraction of:

$$\frac{E_{\text{usable}}}{E_{\max}} = 1 - \left(\frac{\omega_{\min}}{\omega_{\max}}\right)^2$$

A $2:1$ speed ratio ($\omega_{\min} = 0.5\,\omega_{\max}$) already extracts $75\%$ of total kinetic energy, and a $3:1$ ratio extracts $88.9\%$. The maximum energy per unit mass is limited by centrifugal hoop stress at the rim, $\sigma_{\max} \propto \rho v_{\text{tip}}^2$:

$$\frac{E_{\max}}{m} = K \left(\frac{\sigma_{\max}}{\rho}\right)$$

where $K$ is the geometric shape factor ($K = 0.5$ for a thin rim, $0.606$ for a uniform solid disc). That ratio $\sigma_{\max}/\rho$ explains why **carbon-fiber composites** (high strength, low density) store roughly $5\text{--}10$ times more energy per kilogram than high-strength alloy steel, even though steel is heavier *(Huggins Ch. 4, pp. 58-60)*.

**Compressed Air Energy Storage (CAES)** uses off-peak electricity to compress ambient air to $40\text{--}70\text{ bar}$ into an underground salt cavern or lined rock cavity, then expands the air through a gas turbine during peak hours *(Huggins Ch. 4, pp. 62-67)*:
- **Diabatic CAES (D-CAES):** Intercoolers reject the heat of compression to atmosphere; during expansion, natural gas is burned in a combustor to reheat the cold air before the turbine (preventing icing and increasing work) for an equivalent round-trip efficiency of $\sim 42\%\text{--}54\%$.
- **Adiabatic CAES (A-CAES):** Heat of compression is captured in a packed-bed thermal storage unit and returned to the air during discharge, eliminating fossil fuel combustion and lifting round-trip efficiency to $\sim 60\%\text{--}70\%$.

### 3.3 Thermal Energy Storage (TES)

**Thermal Energy Storage** stores heat or coolness directly rather than converting back and forth to electricity, so thermal efficiency reaches $70\%\text{--}95\%$ *(Huggins Ch. 5, pp. 71-84)*. Three mechanisms serve distinct applications:

1. **Sensible heat storage:** $Q = m c_p \Delta T$. Used in **stratified chilled-water tanks** for commercial HVAC peak shaving ($\Delta T \approx 6\text{--}9\ ^\circ\text{C}$; cold $5.5\ ^\circ\text{C}$ water stays at the bottom beneath warm $12.5\ ^\circ\text{C}$ return water across a thin thermocline) and in **two-tank molten-salt TES** ($290\ ^\circ\text{C}$ to $565\ ^\circ\text{C}$) for Concentrating Solar Power plants (covered in [[Solar energy engineering]]).
2. **Latent heat storage (Phase Change Materials, PCM):** $Q = m h_{sf}$ (plus sensible subcooling/superheating). **Ice-on-coil** storage exploits water's high latent heat of fusion ($h_{sf} = 333.5\text{ kJ/kg}$), shrinking tank volume by roughly $75\%\text{--}85\%$ compared to chilled water for the same cooling tonnage, at the penalty of lower chiller COP because the evaporator must run at $-5\ ^\circ\text{C}$ to $-8\ ^\circ\text{C}$ instead of $+4\ ^\circ\text{C}$.
3. **Thermochemical storage:** Reversible endothermic/exothermic chemical reactions (high energy density, negligible standby loss; still largely pre-commercial).

> [!example] Worked Example 4. Carbon-Fiber Flywheel Energy and Stratified Chilled-Water TES Sizing
> *(Board-format mechanical and thermal storage example aligned to Huggins Chs. 4-5)*
>
> (a) A hollow cylindrical carbon-fiber flywheel rotor has mass $m = 120\text{ kg}$, outer radius $r_o = 0.35\text{ m}$, and inner radius $r_i = 0.25\text{ m}$. It operates between $N_{\max} = 24{,}000\text{ rpm}$ and $N_{\min} = 12{,}000\text{ rpm}$. Calculate its moment of inertia $I$, tip speed $v_{\text{tip}}$ at maximum rpm, total stored energy $E_{\max}$, and usable energy $E_{\text{usable}}$ in $\text{MJ}$ and $\text{kWh}$.
> (b) A commercial mall in Metro Manila installs a stratified chilled-water TES tank to shift $1{,}200\text{ ton-hours}$ ($\text{TR}\cdot\text{h}$) of daytime cooling load to off-peak night hours. With a temperature difference $\Delta T = 7.0\ ^\circ\text{C}$ ($5.5\ ^\circ\text{C}$ supply, $12.5\ ^\circ\text{C}$ return) and a tank Figure of Merit (thermal efficiency) $\eta_{\text{FOM}} = 90\%$, determine the required water volume in $\text{m}^3$.
>
> **Basis:** $1\text{ TR} = 3.517\text{ kW}$; $c_p = 4.186\ \text{kJ/kg}\cdot\text{K}$; $\rho_w = 1{,}000\ \text{kg/m}^3$.
>
> **Step 1. Compute flywheel moment of inertia, angular velocity, and tip speed (Part a).**
> $$I = \frac{1}{2} m (r_o^2 + r_i^2) = \frac{1}{2}(120\text{ kg})\left[(0.35\text{ m})^2 + (0.25\text{ m})^2\right] = (60\text{ kg})(0.1850\text{ m}^2) = 11.100\text{ kg}\cdot\text{m}^2$$
> $$\omega_{\max} = \frac{2\pi N_{\max}}{60} = \frac{2\pi(24{,}000\text{ rpm})}{60\text{ s/min}} = 2{,}513.27\text{ rad/s}$$
> $$v_{\text{tip}} = \omega_{\max} r_o = (2{,}513.27\text{ rad/s})(0.35\text{ m}) = 879.6\text{ m/s}$$
>
> **Step 2. Compute maximum and usable flywheel energy.**
> $$E_{\max} = \frac{1}{2} I \omega_{\max}^2 = \frac{1}{2}(11.100\text{ kg}\cdot\text{m}^2)(2{,}513.27\text{ rad/s})^2 = 35.057 \times 10^6\text{ J} = 35.06\text{ MJ} = 9.74\text{ kWh}$$
> $$E_{\text{usable}} = E_{\max}\left[1 - \left(\frac{N_{\min}}{N_{\max}}\right)^2\right] = (35.057\text{ MJ})\left[1 - \left(\frac{12{,}000}{24{,}000}\right)^2\right] = (35.057\text{ MJ})(0.75) = 26.29\text{ MJ} = 7.30\text{ kWh}$$
>
> **Step 3. Convert shifted cooling load to thermal energy and size the water tank (Part b).**
> $$Q_{\text{shift}} = (1{,}200\text{ TR}\cdot\text{h})(3.517\text{ kW/TR})(3{,}600\text{ s/h}) = 15{,}193{,}440\text{ kJ} = 15.19\text{ GJ}$$
> $$m_w = \frac{Q_{\text{shift}}}{c_p \Delta T\,\eta_{\text{FOM}}} = \frac{15{,}193{,}440\text{ kJ}}{(4.186\ \text{kJ/kg}\cdot\text{K})(7.0\text{ K})(0.90)} = \frac{15{,}193{,}440}{26.3718} = 576{,}124\text{ kg}$$
> $$V_w = \frac{m_w}{\rho_w} = \frac{576{,}124\text{ kg}}{1{,}000\ \text{kg/m}^3} = 576.1\text{ m}^3$$
>
> > [!success] Answer
> > (a) $I = 11.10\text{ kg}\cdot\text{m}^2$, $v_{\text{tip}} = 879.6\text{ m/s}$, $E_{\max} = 35.06\text{ MJ}$ ($9.74\text{ kWh}$), $E_{\text{usable}} = 26.29\text{ MJ}$ ($7.30\text{ kWh}$); (b) Required chilled-water tank volume $V_w = 576.1\text{ m}^3$.

## 4. Green hydrogen and chemical energy storage (Power-to-Gas-to-Power)

Batteries become prohibitively expensive when a grid needs to store energy across weeks of monsoon cloud cover or seasonal wind lulls, because every extra megawatt-hour requires buying more lithium cells. **Green hydrogen** decouples power and energy completely: surplus renewable electricity splits water into $\text{H}_2$ and $\text{O}_2$ in an **electrolyzer**, the hydrogen gas is compressed into steel/composite tanks or underground salt caverns for weeks or months with near-zero self-discharge, and a **fuel cell** or $\text{H}_2$-ready gas turbine converts it back into electricity when needed *(Masters Ch. 9; Huggins Ch. 14; [[Electrochemistry and Corrosion]])*.

![[re-es-04-hydrogen-energy-chain.webp|540]]
*Green hydrogen Power-to-Gas-to-Power energy cascade (left, matching Worked Example 5) contrasted with typical AC-to-AC round-trip efficiencies of competing grid storage technologies (right).*

### 4.1 Electrolyzer thermodynamics and specific energy consumption

From [[Electrochemistry and Corrosion]], water electrolysis ($2\text{H}_2\text{O}(l) \to 2\text{H}_2(g) + \text{O}_2(g)$) requires $2\text{ mol }e^-$ per mole of $\text{H}_2$ ($M_{\text{H}_2} = 2.016\text{ g/mol}$). Two thermodynamic voltages define electrolyzer efficiency *(Huggins Ch. 14; Masters Ch. 9)*:

- **Reversible cell voltage:** $E^\circ_{\text{rev}} = \dfrac{\Delta G^\circ}{nF} = \dfrac{237.13\text{ kJ/mol}}{(2)(96{,}485\text{ C/mol})} = 1.229\text{ V}$ at $25\ ^\circ\text{C}$.
- **Thermoneutral voltage:** $E^\circ_{\text{tn}} = \dfrac{\Delta H^\circ}{nF} = \dfrac{285.83\text{ kJ/mol}}{(2)(96{,}485\text{ C/mol})} = 1.481\text{ V}$ at $25\ ^\circ\text{C}$, which corresponds to the **Higher Heating Value (HHV)** of hydrogen ($141.8\text{ MJ/kg} = 39.39\text{ kWh/kg}$). Below $1.481\text{ V}$, the cell must absorb heat from its surroundings to stay isothermal; above $1.481\text{ V}$, it generates waste heat.

Real electrolyzers run at $1.7\text{--}2.1\text{ V/cell}$ because of activation overpotential, ohmic membrane resistance, and balance-of-plant (rectifier, water purification, cooling) loads. Industry reports electrolyzer performance as **Specific Energy Consumption (SEC)** in $\text{kWh/kg H}_2$ (typically $50\text{--}58\text{ kWh/kg H}_2$ at system level):

$$\eta_{\text{elec,LHV}} = \frac{\text{LHV}_{\text{H}_2}}{\text{SEC}} = \frac{33.33\text{ kWh/kg}}{\text{SEC}} \qquad\text{and}\qquad \eta_{\text{elec,HHV}} = \frac{\text{HHV}_{\text{H}_2}}{\text{SEC}} = \frac{39.39\text{ kWh/kg}}{\text{SEC}}$$

| Electrolyzer type | Electrolyte | Operating temperature | System SEC ($\text{kWh/kg H}_2$) | Dynamic ramp response | Best-fit application |
|---|---|---|---|---|---|
| **Alkaline (AEL)** | Liquid $\text{KOH}$ ($25\%\text{--}30\%$) | $60\text{--}80\ ^\circ\text{C}$ | $50\text{--}56$ | Moderate (minutes) | Lowest capital cost; steady baseload or hydro |
| **PEM Electrolyzer** | Solid Nafion polymer membrane | $50\text{--}80\ ^\circ\text{C}$ | $50\text{--}58$ | Fast (seconds) | Direct coupling to variable solar PV and wind |
| **Solid Oxide (SOEC)** | Ceramic YSZ ($\text{O}^{2-}$ conductor) | $700\text{--}850\ ^\circ\text{C}$ | $38\text{--}45$ (electrical + steam) | Slow (thermal inertia) | Industrial waste-heat or nuclear steam integration |

> [!tip] Quick fact
> **Hydrogen heating values and round-trip penalty:** Hydrogen carries $\text{LHV} = 120.0\text{ MJ/kg}$ ($33.33\text{ kWh/kg}$) and $\text{HHV} = 141.8\text{ MJ/kg}$ ($39.39\text{ kWh/kg}$). Because electrolysis ($60\%\text{--}70\%$ LHV), compression ($88\%\text{--}92\%$), and fuel-cell or turbine reconversion ($50\%\text{--}60\%$ LHV) multiply together, Power-to-$\text{H}_2$-to-Power achieves only $28\%\text{--}42\%$ round-trip efficiency. Use batteries for daily shifting and reserve green hydrogen for multi-day/seasonal storage or direct chemical/industrial feedstock.

### 4.2 Compression and reconversion losses

Storing hydrogen is energy-intensive because $\text{H}_2$ has an exceptionally low volumetric density ($0.0899\text{ kg/m}^3$ at STP):
- **Compressed gas ($350\text{ bar}$ to $700\text{ bar}$):** Multistage reciprocating or diaphragm compression consumes $8\%\text{--}12\%$ of hydrogen's LHV ($\sim 3\text{--}4\text{ kWh/kg}$).
- **Liquid hydrogen ($\text{LH}_2$ at $-253\ ^\circ\text{C}$ / $20\text{ K}$):** Cryogenic liquefaction consumes $30\%\text{--}35\%$ of hydrogen's LHV ($\sim 10\text{--}12\text{ kWh/kg}$), plus boil-off losses during storage.
- **Reconversion:** PEM fuel cells ($\sim 50\%\text{--}58\%$ LHV electrical efficiency) and hydrogen-capable combined-cycle gas turbines ($\sim 55\%\text{--}60\%$ LHV) reject the remaining $40\%\text{--}50\%$ as heat.

> [!example] Worked Example 5. Green Hydrogen Electrolyzer Production and Power-to-Power Round-Trip Efficiency
> *(Board-format green hydrogen energy chain example aligned to Masters Ch. 9 and [[Electrochemistry and Corrosion]])*
>
> A $10.0\text{ MW}$ PEM electrolyzer plant absorbs surplus midday solar power for $8.0\text{ hours}$ at a system efficiency of $65.0\%$ on an LHV basis ($\text{LHV}_{\text{H}_2} = 33.33\text{ kWh/kg}$, $\text{HHV}_{\text{H}_2} = 39.39\text{ kWh/kg}$). The produced hydrogen is compressed to $350\text{ bar}$ (net storage efficiency $\eta_{\text{comp}} = 90.0\%$) and later reconverted to AC electricity in a PEM fuel-cell plant operating at $\eta_{\text{FC,LHV}} = 55.0\%$. Calculate (a) the electrolyzer Specific Energy Consumption ($\text{kWh/kg H}_2$) and HHV efficiency, (b) total mass of hydrogen produced in $\text{kg}$, and (c) net AC energy delivered by the fuel cell and overall Power-to-$\text{H}_2$-to-Power round-trip efficiency.
>
> **Basis:** Consistent LHV basis across electrolyzer, compression penalty, and fuel cell; auxiliary loads included in stated system efficiencies.
>
> **Step 1. Compute electrolyzer Specific Energy Consumption and HHV efficiency (Part a).**
> $$\text{SEC} = \frac{\text{LHV}_{\text{H}_2}}{\eta_{\text{elec,LHV}}} = \frac{33.33\text{ kWh/kg}}{0.650} = 51.28\text{ kWh/kg H}_2$$
> $$\eta_{\text{elec,HHV}} = \frac{\text{HHV}_{\text{H}_2}}{\text{SEC}} = \frac{39.39\text{ kWh/kg}}{51.28\text{ kWh/kg}} = 0.7682 = 76.82\%$$
>
> **Step 2. Compute electrical input and total hydrogen mass produced (Part b).**
> $$E_{\text{in}} = (10.0\text{ MW})(1{,}000\text{ kW/MW})(8.0\text{ h}) = 80{,}000\text{ kWh} = 80.0\text{ MWh}$$
> $$m_{\text{H}_2} = \frac{E_{\text{in}}}{\text{SEC}} = \frac{80{,}000\text{ kWh}}{51.28\text{ kWh/kg H}_2} = 1{,}560.2\text{ kg H}_2$$
>
> **Step 3. Compute fuel-cell electrical output and overall round-trip efficiency (Part c).**
> $$E_{\text{out}} = m_{\text{H}_2} \cdot \text{LHV}_{\text{H}_2} \cdot \eta_{\text{comp}} \cdot \eta_{\text{FC,LHV}} = (1{,}560.2\text{ kg})(33.33\text{ kWh/kg})(0.900)(0.550) = 25{,}740\text{ kWh} = 25.74\text{ MWh}$$
> $$\eta_{\text{P2P}} = \frac{E_{\text{out}}}{E_{\text{in}}} = \frac{25.74\text{ MWh}}{80.00\text{ MWh}} = 0.3218 = 32.18\%$$
> Check: $\eta_{\text{elec,LHV}} \cdot \eta_{\text{comp}} \cdot \eta_{\text{FC,LHV}} = (0.650)(0.900)(0.550) = 0.32175 = 32.18\%$.
>
> > [!success] Answer
> > (a) $\text{SEC} = 51.28\text{ kWh/kg H}_2$, $\eta_{\text{elec,HHV}} = 76.82\%$; (b) $m_{\text{H}_2} = 1{,}560\text{ kg H}_2$; (c) $E_{\text{out}} = 25.74\text{ MWh}$, overall Power-to-Power $\text{RTE} = 32.18\%$.

## 5. Grid dynamics and frequency stability

Connecting hundreds of megawatts of solar PV and wind to a bulk transmission system changes how the grid behaves during both normal daily operation and sudden faults.

### 5.1 Net load and the solar duck curve

Grid operators dispatch thermal and hydro plants to serve **net load**, defined as total consumer demand minus non-dispatchable variable renewable generation *(Boyle Ch. 10; Masters Ch. 9)*:

$$P_{\text{net}}(t) = P_{\text{gross}}(t) - P_{\text{PV}}(t) - P_{\text{wind}}(t)$$

When solar PV penetration grows, midday net load hollows out into a deep belly while evening demand peaks right as the sun sets (16:00 to 19:00). That midday dip and steep evening climb form the **duck curve**. Two operational stresses follow:
1. **Midday overgeneration and curtailment:** Conventional steam and coal units have minimum stable generation levels ($\sim 30\%\text{--}50\%$ of rated capacity) and cannot shut down for four hours and restart cleanly. Without storage to absorb midday surplus, operators must **curtail** (waste) solar output.
2. **Steep evening ramp rate ($\Delta P_{\text{net}} / \Delta t$, in $\text{MW/min}$):** Dispatchable generators must ramp upward by thousands of megawatts in three hours as PV drops to zero. Charging BESS at midday lifts the belly of the duck curve, and discharging during the evening peak shaves the ramp rate directly.

![[re-es-05-duck-curve-and-frequency-response.webp|540]]
*Diurnal solar duck curve with midday BESS charging and evening peak shaving (left), and 60 Hz post-contingency frequency response comparing high inertia, 40% IBR low inertia, and 200 MW BESS Fast Frequency Response (right, matching Worked Example 6).*

### 5.2 Synchronous inertia and the swing equation

On a conventional 60 Hz grid, every steam turbine, gas turbine, hydro runner, and alternator rotor spins locked in electromagnetic synchronism with the network frequency (3,600 rpm for a 2-pole machine; 1,800 rpm for a 4-pole machine, as established in [[DC & AC machinery]]). That massive spinning steel holds kinetic energy $E_{\text{kin}} = \frac{1}{2} J \omega_m^2$. Whenever a large generator trips offline, creating a sudden power deficit $\Delta P = P_m - P_e < 0$, the remaining rotors decelerate immediately and release their stored kinetic energy into the grid. Those stored megajoules give turbine governors a few seconds to open steam valves *(Kundur Ch. 3, pp. 128-136; Ch. 11, pp. 581-592)*.

> [!info] Inertia constant ($H$) and Rate of Change of Frequency ($\text{RoCoF}$)
> The **inertia constant** $H$ is the stored rotational kinetic energy of a synchronous generator (or entire grid) at synchronous speed divided by its rated apparent power $S_{\text{base}}$; it equals the number of seconds the machine could supply rated power solely from its rotor kinetic energy before stopping.
>
> Formula: $H = \dfrac{E_{\text{kin}}}{S_{\text{base}}} \qquad\text{and}\qquad \text{RoCoF} = \dfrac{df}{dt} = \dfrac{f_0\,\Delta P}{2 H_{\text{sys}} S_{\text{sys}}}$
>
> Units: $H$ in $\text{s}$ ($\text{MW}\cdot\text{s/MVA}$); $\text{RoCoF}$ in $\text{Hz/s}$; $f_0 = 60\text{ Hz}$ (Philippines).
>
> *(Kundur Ch. 3, pp. 129-131; Ch. 11, p. 585)*

Standard utility solar PV and Type-4 wind turbines connect through power-electronic inverters (**Inverter-Based Resources, IBRs**) with no rotating mass electromagnetically coupled to the grid ($H = 0$). As IBRs displace synchronous coal or gas units, total system kinetic energy ($E_{\text{kin,sys}} = \sum H_i S_i$) shrinks. For the exact same megawatt generator trip $\Delta P$, the initial $\text{RoCoF}$ steepens and the **frequency nadir** (the lowest frequency reached before governors arrest the fall) plunges closer to **Under-Frequency Load Shedding (UFLS)** relays (which begin disconnecting customer feeders around $59.2\text{ Hz}$ on the Philippine 60 Hz grid to prevent total blackout) *(PGC 2016; Kundur Ch. 11)*.

### 5.3 Frequency control and NGCP Ancillary Services

Restoring a 60 Hz grid after a disturbance proceeds in four sequential time tiers *(Kundur Ch. 11, pp. 585-608; NGCP Ancillary Services Guidelines)*:

1. **Inertial response ($0\text{--}2\text{ s}$):** Uncontrolled physical release of rotor kinetic energy (or sub-second **Fast Frequency Response, FFR** from BESS in $< 200\text{ ms}$).
2. **Primary frequency control / Governor droop ($2\text{--}30\text{ s}$):** Turbine speed governors sense $\Delta f$ and adjust mechanical power proportionally according to their **percent droop** $R$ (typically $4\%\text{--}5\%$):
   $$\Delta f = -R \cdot f_0 \cdot \frac{\Delta P}{P_{\text{rated}}}$$
   A $5\%$ droop means a $5\%$ frequency drop ($3.0\text{ Hz}$ on a $60\text{ Hz}$ grid) commands a $100\%$ power increase. Primary control arrests the frequency fall but leaves a small steady-state frequency error.
3. **Secondary control / AGC ($30\text{ s}\text{--}15\text{ min}$):** Automatic Generation Control at the grid control center sends dispatch setpoints to **Regulating Reserve** units (increasingly BESS) to drive frequency back to exactly $60.00\text{ Hz}$.
4. **Tertiary control ($15\text{ min}\text{--}\text{hours}$):** Economic dispatch replaces fast reserves with lower-cost generators (**Dispatchable Reserve**).

> [!tip] Quick fact
> **Philippine Grid Code (PGC) frequency band & NGCP Ancillary Services:** Normal operating frequency in the Philippines is **$59.7\text{ Hz}$ to $60.3\text{ Hz}$** (nominal $60.0\text{ Hz}$). NGCP procures five Ancillary Services: **Regulating Reserve** (AGC second-to-second balancing), **Contingency Reserve** (spinning reserve sized to cover the largest single online generating unit, e.g., $600\text{ MW}$ in Luzon), **Dispatchable Reserve** (15-minute replenishment), **Reactive Power Support**, and **Black Start** capability.

### 5.4 Grid-Following (GFL) vs. Grid-Forming (GFM) inverters

Conventional renewable inverters operate in **Grid-Following (GFL)** mode: a Phase-Locked Loop (PLL) measures the existing grid voltage angle and frequency, and the inverter injects regulated AC current synchronized to that waveform. If the grid becomes very weak (low short-circuit ratio) or disconnects entirely, a GFL inverter loses its voltage reference and trips offline.

**Grid-Forming (GFM)** inverters (deployed on modern utility BESS) control their own internal voltage magnitude and phase angle directly, emulating a synchronous voltage source behind an impedance (**virtual synchronous machine**). GFM inverters provide **synthetic inertia** within milliseconds, stabilize weak low-inertia grids, and can **black-start** an islanded microgrid without a synchronous generator present *(IEEE 1547-2018; NREL/EPRI GFM guidelines)*.

> [!example] Worked Example 6. System Inertia, RoCoF, and BESS Fast Frequency Response
> *(Board-format grid stability example aligned to Kundur Ch. 11 and PGC 2016)*
>
> A $60\text{ Hz}$ bulk power grid (comparable to Luzon) has $S_{\text{base}} = 12{,}000\text{ MVA}$ of online generation with an average synchronous inertia constant $H_{\text{sys}} = 4.2\text{ s}$. A $600\text{ MW}$ coal unit suddenly trips offline ($\Delta P = -600\text{ MW}$).
> (a) Calculate the total stored synchronous kinetic energy ($\text{MJ}$), the initial $\text{RoCoF}$ ($\text{Hz/s}$), and the time to reach the $59.2\text{ Hz}$ UFLS threshold if $\text{RoCoF}$ remained constant.
> (b) At midday, inverter-based solar PV ($H = 0$) displaces $40\%$ of online synchronous capacity so only $7{,}200\text{ MVA}$ of synchronous units remain at $H = 4.2\text{ s}$. Recompute the effective system inertia $H_{\text{eff}}$, initial $\text{RoCoF}$, and time to $59.2\text{ Hz}$.
> (c) If a utility BESS injects $200\text{ MW}$ of Fast Frequency Response almost instantaneously ($< 200\text{ ms}$) in Case (b), determine the reduced net power deficit and resulting $\text{RoCoF}$.
>
> **Basis:** Nominal frequency $f_0 = 60.0\text{ Hz}$; load damping neglected for conservative initial $\text{RoCoF}$ bound.
>
> **Step 1. Compute kinetic energy, initial RoCoF, and time to UFLS for the high-inertia grid (Part a).**
> $$E_{\text{kin}} = H_{\text{sys}} S_{\text{base}} = (4.2\text{ s})(12{,}000\text{ MVA}) = 50{,}400\text{ MW}\cdot\text{s} = 50{,}400\text{ MJ}$$
> $$\text{RoCoF}_a = \frac{f_0\,\Delta P}{2 H_{\text{sys}} S_{\text{base}}} = \frac{(60.0\text{ Hz})(-600\text{ MW})}{2(50{,}400\text{ MW}\cdot\text{s})} = -0.3571\text{ Hz/s}$$
> $$t_{\text{UFLS},a} = \frac{59.2\text{ Hz} - 60.0\text{ Hz}}{-0.3571\text{ Hz/s}} = 2.24\text{ s}$$
>
> **Step 2. Recompute effective inertia and RoCoF at $40\%$ IBR penetration (Part b).**
> $$H_{\text{eff}} = H_{\text{sys}}\left(\frac{S_{\text{sync}}}{S_{\text{base}}}\right) = (4.2\text{ s})\left(\frac{7{,}200\text{ MVA}}{12{,}000\text{ MVA}}\right) = 2.52\text{ s}$$
> $$\text{RoCoF}_b = \frac{(60.0\text{ Hz})(-600\text{ MW})}{2(2.52\text{ s})(12{,}000\text{ MVA})} = \frac{-36{,}000}{60{,}480} = -0.5952\text{ Hz/s}$$
> $$t_{\text{UFLS},b} = \frac{-0.8\text{ Hz}}{-0.5952\text{ Hz/s}} = 1.34\text{ s}$$
>
> **Step 3. Apply $200\text{ MW}$ BESS Fast Frequency Response to Case (b) (Part c).**
> $$\Delta P_{\text{net}} = -600\text{ MW} + 200\text{ MW} = -400\text{ MW}$$
> $$\text{RoCoF}_c = \frac{(60.0\text{ Hz})(-400\text{ MW})}{60{,}480\text{ MW}\cdot\text{s}} = -0.3968\text{ Hz/s}$$
> (The $200\text{ MW}$ BESS restores the initial RoCoF nearly back to the all-synchronous grid value of $-0.357\text{ Hz/s}$ and keeps the frequency nadir well above the $59.2\text{ Hz}$ UFLS trip point.)
>
> > [!success] Answer
> > (a) $E_{\text{kin}} = 50{,}400\text{ MJ}$, $\text{RoCoF} = -0.357\text{ Hz/s}$, $t_{\text{UFLS}} = 2.24\text{ s}$; (b) $H_{\text{eff}} = 2.52\text{ s}$, $\text{RoCoF} = -0.595\text{ Hz/s}$, $t_{\text{UFLS}} = 1.34\text{ s}$; (c) $\Delta P_{\text{net}} = -400\text{ MW}$, $\text{RoCoF} = -0.397\text{ Hz/s}$.

## 6. Distribution integration and microgrids

Bulk transmission lines operate at $230\text{ kV}\text{--}500\text{ kV}$ with inductive reactance far larger than resistance ($X \gg R$). Local distribution feeders ($13.8\text{ kV}$ and $34.5\text{ kV}$ in the Philippines, covered in [[Power transmission & distribution]]) use smaller conductors where resistance is comparable to or larger than reactance ($R/X \ge 1$). That difference in $R/X$ ratio creates the most common local barrier to rooftop and commercial solar PV integration: **feeder overvoltage** *(Masters Ch. 9; Boyle Ch. 10)*.

### 6.1 Reverse power flow and voltage rise on radial feeders

A conventional radial distribution feeder was engineered for one-way power flow from the substation outward to customers, so voltage drops along the line. When distributed solar PV at the end of a feeder generates more active power than local loads consume ($P_{\text{net}} = P_{\text{PV}} - P_{\text{load}} > 0$), power reverses back toward the substation. Adapting the short-line voltage drop formula from [[Power transmission & distribution]] to reverse injection gives the per-unit voltage rise at the Point of Common Coupling (PCC):

$$\frac{\Delta V}{V_{\text{nom}}} \approx \frac{P_{\text{net}}\,R + Q_{\text{net}}\,X}{V_{\text{nom}}^2}$$

where $P_{\text{net}}$ ($\text{MW}$) and $Q_{\text{net}}$ ($\text{MVAR}$) are net three-phase active and reactive power injected into the feeder at the PCC, $R$ and $X$ ($\Omega/\text{phase}$) are the feeder resistance and reactance from the substation to the PCC, and $V_{\text{nom}}$ ($\text{kV}$) is nominal line-to-line voltage[^unit-consistency].

Because $R$ is large on rural $13.8\text{ kV}$ feeders, pure active-power export at unity power factor ($Q_{\text{net}} = 0$) pushes $V_{\text{PCC}}$ above the **Philippine Distribution Code (PDC)** steady-state upper limit of **$+5\%$ ($1.05\text{ pu}$)** *(PDC 2017)*. Engineers mitigate overvoltage in four ways:
1. **Volt-VAR smart inverter control:** Commanding the PV or BESS inverter to **absorb reactive power** ($Q_{\text{net}} < 0$, inductive/under-excited operation) creates a negative $Q_{\text{net}} X$ term that pulls $V_{\text{PCC}}$ down without wasting solar energy.
2. **BESS local peak shaving:** Charging an on-site battery at midday reduces $P_{\text{net}}$ directly.
3. **On-Load Tap Changer (OLTC) transformers** and line voltage regulators at the substation.
4. **Volt-Watt curtailment:** As a last resort above $\sim 1.06\text{ pu}$, the inverter throttles active power output to prevent tripping.

![[re-es-06-feeder-voltage-rise-and-microgrid.webp|540]]
*Computed voltage profile along a 9 km, 13.8 kV radial distribution feeder under night load, midday PV export, and Volt-VAR mitigation (left, Worked Example 7), alongside a microgrid topology with PCC static switch and Grid-Forming BESS (right).*

### 6.2 Interconnection standards and Philippine codes

Connecting distributed energy resources (DERs) to utility lines requires strict compliance with interconnection standards *(IEEE 1547-2018; IEEE 519-2014; PGC 2016; PDC 2017)*:

| Requirement | Governing standard | Core technical rule | Engineering purpose |
|---|---|---|---|
| **Voltage operating band** | PDC 2017 / ANSI C84.1 | $\pm 5\%$ steady-state ($0.95\text{--}1.05\text{ pu}$) at customer service | Protects motors and consumer electronics from over/under-voltage |
| **Voltage & frequency ride-through (LVRT / HVRT)** | IEEE 1547-2018 / PGC 2016 | DERs must stay connected during brief grid sags/swells instead of tripping immediately | Prevents cascading loss of GW of solar during a minor transmission fault |
| **Anti-islanding protection** | IEEE 1547-2018 | Detect unintentional grid outage and cease energizing within $2.0\text{ s}$ | Protects utility lineworkers from back-fed live conductors |
| **Harmonic distortion (THD)** | IEEE 519-2014 / PDC | Current Total Demand Distortion (TDD) $< 5\%$ at PCC (below $69\text{ kV}$) | Prevents transformer overheating and capacitor resonance from inverter switching |
| **Philippine Net Metering** | RA 9513 (RE Act) | Eligible RE systems up to $100\text{ kW}$ export surplus to distribution utility via bi-directional meter | Credits exported kWh at the utility's blended generation charge |

> [!tip] Quick fact
> **The shift from IEEE 1547-2003 to IEEE 1547-2018:** Older inverters were required to trip offline immediately on any voltage or frequency disturbance. Under **IEEE 1547-2018** and modern **PGC** rules, smart inverters must **ride through** short faults and actively support the grid via Volt-VAR and Frequency-Watt curves, while still disconnecting within $2\text{ s}$ during a true unintentional island.

### 6.3 Microgrids: grid-connected and islanded operation

A **microgrid** is a localized group of distributed generators (solar PV, diesel/gas gensets), energy storage (BESS), and controllable loads that connects to the utility distribution feeder through a single **Point of Common Coupling (PCC)** static switch or breaker *(Masters Ch. 9; IEEE 2030.7)*. It operates in two modes:
- **Grid-connected mode:** The utility sets bus voltage and 60 Hz frequency; the microgrid imports or exports power to minimize electricity bills or provide demand-response services.
- **Islanded mode:** When a typhoon or utility fault disrupts the main feeder, the microgrid controller opens the PCC switch in milliseconds, sheds non-critical loads if necessary, and switches the **Grid-Forming BESS** (or synchronous diesel generator) to set local voltage and 60 Hz frequency for critical loads (hospitals, industrial processes, telecom hubs). Once utility power stabilizes, the controller matches voltage magnitude, frequency, and phase angle across the PCC before resynchronizing and closing the breaker.

> [!example] Worked Example 7. Radial 13.8 kV Feeder Voltage Rise and Volt-VAR Mitigation
> *(Board-format distribution integration example aligned to Masters Ch. 9, PDC 2017, and [[Power transmission & distribution]])*
>
> A $3.5\text{ MW}$ solar PV plant connects at the end of a $9.0\text{ km}$, $13.8\text{ kV}$ three-phase radial distribution feeder whose total line impedance from the substation (held at $1.00\text{ pu}$) to the PCC is $R = 3.6\ \Omega/\text{phase}$ and $X = 2.7\ \Omega/\text{phase}$. At midday, local feeder load at the PCC is $0.5\text{ MW}$ (resistive). Net reverse active power export is therefore $P_{\text{net}} = 3.0\text{ MW}$.
> (a) At unity power factor ($Q_{\text{net}} = 0$), compute the percentage voltage rise and PCC line-to-line voltage, and check compliance with the PDC $+5\%$ upper limit.
> (b) Determine the reactive power $Q_{\text{absorb}}$ ($\text{MVAR}$) the solar inverter must absorb under Volt-VAR control to bring the voltage rise down to $+4.0\%$ ($1.04\text{ pu}$), and compute the required inverter apparent power rating ($S_{\text{inv}}$) and operating power factor.
>
> **Basis:** Balanced three-phase feeder; standard linear voltage-rise approximation $\Delta V / V_{\text{nom}} \approx (P_{\text{net}} R + Q_{\text{net}} X) / V_{\text{nom}}^2$; substation bus fixed at $13.80\text{ kV}$.
>
> **Step 1. Compute midday voltage rise at unity power factor (Part a).**
> $$\frac{\Delta V}{V_{\text{nom}}} = \frac{P_{\text{net}} R}{V_{\text{nom}}^2} = \frac{(3.0\text{ MW})(3.6\ \Omega)}{(13.8\text{ kV})^2} = \frac{10.8}{190.44} = +0.05671 = +5.67\%$$
> $$V_{\text{PCC}} = (13.8\text{ kV})(1 + 0.05671) = 14.583\text{ kV}$$
> Since the PDC $+5\%$ upper limit is $(13.8\text{ kV})(1.05) = 14.490\text{ kV}$, unity-PF operation **violates** the distribution code by $0.67\%$.
>
> **Step 2. Solve for reactive power absorption required to cap voltage rise at $+4.0\%$ (Part b).**
> Set $Q_{\text{net}} = -Q_{\text{absorb}}$ and $\Delta V / V_{\text{nom}} = 0.040$:
> $$0.040 = \frac{P_{\text{net}} R - Q_{\text{absorb}} X}{V_{\text{nom}}^2}$$
> $$Q_{\text{absorb}} = \frac{P_{\text{net}} R - (0.040) V_{\text{nom}}^2}{X} = \frac{(3.0)(3.6) - (0.040)(190.44)}{2.7} = \frac{10.800 - 7.6176}{2.7} = 1.179\text{ MVAR}$$
>
> **Step 3. Compute required inverter apparent power and operating power factor.**
> $$S_{\text{inv}} = \sqrt{P_{\text{PV}}^2 + Q_{\text{absorb}}^2} = \sqrt{(3.5\text{ MW})^2 + (1.179\text{ MVAR})^2} = \sqrt{12.25 + 1.389} = 3.693\text{ MVA}$$
> $$\text{PF} = \frac{P_{\text{PV}}}{S_{\text{inv}}} = \frac{3.5\text{ MW}}{3.693\text{ MVA}} = 0.948\text{ (absorbing / under-excited)}$$
>
> > [!success] Answer
> > (a) $\Delta V = +5.67\%$ ($V_{\text{PCC}} = 14.58\text{ kV}$), which violates the $+5\%$ ($14.49\text{ kV}$) PDC limit; (b) Inverter must absorb $Q_{\text{absorb}} = 1.18\text{ MVAR}$ ($S_{\text{inv}} = 3.69\text{ MVA}$, $\text{PF} = 0.948$ absorbing).

## 7. Self-checks

> [!question]- 1. A $10\text{ MW} / 40\text{ MWh}$ BESS operates at $90\%$ DoD and $88\%$ AC-to-AC round-trip efficiency. How much usable energy does it deliver per cycle, and how much grid energy must it draw to recharge?
> > [!success]- Answer
> > Usable discharged energy $E_{\text{usable}} = (40\text{ MWh})(0.90) = 36.0\text{ MWh}$. Required charging energy $E_{\text{in}} = E_{\text{usable}} / \eta_{\text{RTE}} = 36.0 / 0.88 = 40.91\text{ MWh}$ (meaning $4.91\text{ MWh}$ is lost as heat in the cells, inverter, and HVAC per cycle).

> [!question]- 2. Why does increasing storage duration from $4\text{ h}$ to $10\text{ h}$ raise capital cost almost linearly for a Li-ion BESS, but much more slowly for a Vanadium Redox Flow Battery (VRFB) or Pumped Hydro plant?
> > [!success]- Answer
> > In a sealed Li-ion battery, energy and power are coupled inside the same cells, so $2.5\times$ the duration requires $2.5\times$ as many battery racks. In VRFB and PHS, power capacity is fixed by the membrane stack or pump-turbine, while energy capacity depends only on cheaper electrolyte tanks or reservoir volume.

> [!question]- 3. Why does a flywheel operating over a $2:1$ speed window ($\omega_{\min} = 0.5\,\omega_{\max}$) still deliver $75\%$ of its maximum stored kinetic energy instead of $50\%$?
> > [!success]- Answer
> > Kinetic energy scales with the **square** of angular velocity ($E = \frac{1}{2}I\omega^2$). At half speed only $(0.5)^2 = 25\%$ of $E_{\max}$ remains in the rotor, so $75\%$ has been extracted.

> [!question]- 4. Why does green hydrogen Power-to-Power storage achieve only $\sim 30\%\text{--}35\%$ round-trip efficiency, and when is it still preferred over Li-ion BESS?
> > [!success]- Answer
> > It suffers three cascaded conversion losses: electrolysis ($\sim 65\%$ LHV), compression/liquefaction ($\sim 90\%$ at $350\text{ bar}$), and fuel-cell or turbine reconversion ($\sim 55\%$ LHV); the product is $0.65 \times 0.90 \times 0.55 \approx 32\%$. It wins only for **multi-day or seasonal storage** where cheap bulk gas tanks beat the massive cell cost of batteries, or when $\text{H}_2$ is used directly as an industrial fuel/feedstock without reconversion.

> [!question]- 5. A $60\text{ Hz}$ grid with $10{,}000\text{ MVA}$ of synchronous generation and $H = 5.0\text{ s}$ suffers a sudden $500\text{ MW}$ generator trip. What is the initial $\text{RoCoF}$?
> > [!success]- Answer
> > $\text{RoCoF} = \dfrac{f_0\,\Delta P}{2 H S_{\text{base}}} = \dfrac{(60)(-500)}{2(5.0)(10{,}000)} = \dfrac{-30{,}000}{100{,}000} = -0.300\text{ Hz/s}$.

> [!question]- 6. A $100\text{ MW}$ synchronous generator on a $60\text{ Hz}$ grid has a $5\%$ governor droop ($R = 0.05$). If it operates isolated and picks up a $50\text{ MW}$ load step, what steady-state frequency drop occurs before secondary (AGC) control acts?
> > [!success]- Answer
> > $\Delta f = -R \cdot f_0 \cdot (\Delta P / P_{\text{rated}}) = -(0.05)(60\text{ Hz})(50/100) = -1.50\text{ Hz}$, so frequency settles at $58.50\text{ Hz}$ until AGC resets the speed changer.

> [!question]- 7. Why does exporting active power ($P_{\text{net}} > 0$) from a rooftop solar array cause a much larger percentage voltage rise on a rural $13.8\text{ kV}$ distribution feeder than on a $230\text{ kV}$ transmission line?
> > [!success]- Answer
> > Two reasons from $\Delta V / V_{\text{nom}} \approx (P_{\text{net}} R + Q_{\text{net}} X) / V_{\text{nom}}^2$: first, $V_{\text{nom}}^2$ in the denominator is $278\times$ smaller at $13.8\text{ kV}$ than at $230\text{ kV}$; second, distribution conductors have a much higher $R/X$ ratio, so active power $P_{\text{net}}$ couples directly into voltage magnitude through $R$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: BESS sizing and LCOS
- **Spot it:** Given daily load ($\text{kWh/day}$), autonomy days, DoD, inverter efficiency, cell voltage/Ah; or C20 lead-acid rating with Peukert exponent $k$; or Capex, O&M, cycles, discount rate $r$, charging price.
- **3-Minute Steps:**
  1. Bank energy: $E_{\text{req}} = (E_{\text{day}} \cdot N_{\text{aut}}) / (\text{DoD} \cdot \eta_{\text{inv}} \cdot \eta_{\text{derate}})$, then $C_{\text{Ah}} = 1{,}000\,E_{\text{req}} / V_{\text{bus}}$.
  2. Strings: $N_s = V_{\text{bus}} / V_{\text{cell}}$, $N_p = \lceil C_{\text{Ah}} / C_{\text{cell}} \rceil$.
  3. Peukert runtime: $I_{\text{ref}} = C_{20}/20$; $t_{\text{actual}} = 20\,(I_{\text{ref}}/I)^k$; $C_{\text{eff}} = I \cdot t_{\text{actual}}$.
  4. LCOS: compute $\text{CRF}$, annualize Capex, add O&M and $c_{\text{charge}}(E_{\text{out,yr}}/\eta_{\text{RTE}})$, divide by $E_{\text{out,yr}}$.
- **Traps & conventions:** Never divide by $\text{DoD}$ in charging energy for LCOS; $E_{\text{in,yr}}$ uses $E_{\text{out,yr}} / \eta_{\text{RTE}}$. Always round $N_p$ **up** to the next integer.
- **Sanity check:** Utility BESS LCOS typically lands between $\$0.12$ and $\$0.30/\text{kWh}$; lead-acid Peukert runtime at $0.25\text{C}$ is always $20\%\text{--}30\%$ shorter than ideal $C_{20}/I$.

### Pattern 2: Pumped Hydro Storage (PHS) head and round-trip efficiency
- **Spot it:** Upper/lower reservoir volume $V$, gross head $H_{\text{gross}}$, friction losses $h_{f,g}$ and $h_{f,p}$, efficiencies $\eta_t$ and $\eta_p$.
- **3-Minute Steps:**
  1. Compute $H_{\text{net},g} = H_{\text{gross}} - h_{f,g}$ (subtract) and $H_{\text{net},p} = H_{\text{gross}} + h_{f,p}$ (add).
  2. $E_{\text{gen}} = \rho g V H_{\text{net},g}\,\eta_t / (3.6 \times 10^9)\text{ MWh}$; $E_{\text{pump}} = \rho g V H_{\text{net},p} / (3.6 \times 10^9\,\eta_p)\text{ MWh}$.
  3. $\eta_{\text{PHS}} = \eta_t \eta_p (H_{\text{net},g} / H_{\text{net},p})$.
- **Traps & conventions:** Multiplying by $\eta_p$ instead of dividing when computing pumping input, or subtracting $h_{f,p}$ instead of adding it to $H_{\text{gross}}$.
- **Sanity check:** Modern PHS round-trip efficiency falls in the $70\%\text{--}80\%$ range; $P_{\text{pump}}$ is always higher than $P_{\text{gen}}$ for equal operating hours.

### Pattern 3: Flywheel rotor energy and chilled-water/ice TES
- **Spot it:** Rotor mass, radii ($r_o, r_i$), $N_{\max}$ and $N_{\min}$ in rpm; or cooling load in $\text{TR}\cdot\text{h}$ with $\Delta T$ and Figure of Merit.
- **3-Minute Steps:**
  1. Convert rpm to $\text{rad/s}$: $\omega = 2\pi N / 60$. Compute $I = \frac{1}{2} m (r_o^2 + r_i^2)$ (hollow) or $\frac{1}{2} m r^2$ (solid).
  2. $E_{\text{usable}} = \frac{1}{2} I (\omega_{\max}^2 - \omega_{\min}^2)$; divide Joules by $3.6 \times 10^6$ for $\text{kWh}$.
  3. Chilled-water TES: $Q_{\text{kJ}} = (\text{TR}\cdot\text{h})(3.517)(3{,}600)$, then $m_w = Q_{\text{kJ}} / (c_p \Delta T\,\eta_{\text{FOM}})$ and $V_w = m_w / 1{,}000$.
- **Traps & conventions:** Using rpm directly instead of $\text{rad/s}$, or forgetting to convert $\text{TR}$ to $\text{kW}$ ($1\text{ TR} = 3.517\text{ kW}$, or $12{,}000\text{ BTU/h}$).
- **Sanity check:** A $2:1$ flywheel speed drop always yields $75\%$ of $E_{\max}$; a chilled-water tank needs roughly $0.40\text{--}0.55\text{ m}^3$ per $\text{TR}\cdot\text{h}$ at $\Delta T = 7\ ^\circ\text{C}$.

### Pattern 4: Green hydrogen electrolyzer mass and Power-to-Power RTE
- **Spot it:** Electrolyzer MW, operating hours, LHV or HHV efficiency (or SEC in $\text{kWh/kg}$), compression and fuel-cell efficiencies.
- **3-Minute Steps:**
  1. Match heating-value basis: $\text{LHV} = 33.33\text{ kWh/kg}$ ($120.0\text{ MJ/kg}$); $\text{HHV} = 39.39\text{ kWh/kg}$ ($141.8\text{ MJ/kg}$).
  2. $\text{SEC} = \text{LHV} / \eta_{\text{elec,LHV}}$; $m_{\text{H}_2} = E_{\text{in,kWh}} / \text{SEC}$.
  3. $\eta_{\text{P2P}} = \eta_{\text{elec}} \cdot \eta_{\text{comp}} \cdot \eta_{\text{FC}}$ (all on the same heating-value basis).
- **Traps & conventions:** Mixing an HHV electrolyzer efficiency with an LHV fuel-cell efficiency (inflates RTE artificially by $39.39/33.33 = 1.182\times$).
- **Sanity check:** Commercial PEM/alkaline SEC is $50\text{--}58\text{ kWh/kg H}_2$; full Power-to-Power RTE is $28\%\text{--}42\%$.

### Pattern 5: Grid inertia and feeder voltage rise
- **Spot it:** Grid frequency $f_0 = 60\text{ Hz}$, $S_{\text{base}}$ ($\text{MVA}$), inertia $H$ ($\text{s}$), unit trip $\Delta P$ ($\text{MW}$); or radial feeder $V_{\text{nom}}$ ($\text{kV}$), $R, X$ ($\Omega$), PV export $P_{\text{net}}$ ($\text{MW}$).
- **3-Minute Steps:**
  1. $\text{RoCoF} = (f_0\,\Delta P) / (2 H_{\text{sys}} S_{\text{base}})$; with IBR fraction $\alpha$, $H_{\text{eff}} = (1 - \alpha) H_{\text{sync}}$.
  2. Droop steady-state shift: $\Delta f = -R \cdot f_0 \cdot (\Delta P / P_{\text{rated}})$.
  3. Feeder voltage rise: $\Delta V / V_{\text{nom}} = (P_{\text{net}} R + Q_{\text{net}} X) / V_{\text{nom}}^2$ (with $P$ in $\text{MW}$, $Q$ in $\text{MVAR}$, $R, X$ in $\Omega$, $V_{\text{nom}}$ in $\text{kV}$). Solve for $Q_{\text{absorb}} = -Q_{\text{net}}$ if exceeding $+0.05\text{ pu}$.
- **Traps & conventions:** Forgetting the factor of $2$ in the denominator of $\text{RoCoF}$, or using line-to-neutral voltage with three-phase MW in the voltage-rise formula.
- **Sanity check:** Large-grid $\text{RoCoF}$ for a $5\%$ unit trip is roughly $-0.3$ to $-0.8\text{ Hz/s}$; distribution voltage rise must stay within $\pm 5\%$ ($0.95\text{--}1.05\text{ pu}$).

## Appendix A. Formula sheet

### Storage metrics and economics
| Quantity | Formula | Units / Constants |
|---|---|---|
| Usable energy & duration | $E_{\text{usable}} = E_{\text{nom}} \cdot \text{DoD}$, $\quad h = E_{\text{nom}} / P_{\text{rated}}$ | $\text{kWh}$ or $\text{MWh}$; $\text{h}$ |
| Round-trip efficiency | $\eta_{\text{RTE}} = E_{\text{out}} / E_{\text{in}} = \eta_{\text{ch}} \eta_{\text{stor}} \eta_{\text{dis}}$ | dimensionless or $\%$ |
| Capital Recovery Factor | $\text{CRF} = \dfrac{r(1+r)^n}{(1+r)^n - 1}$ | $\text{yr}^{-1}$ |
| Levelized Cost of Storage | $\text{LCOS} = \dfrac{C_{\text{capex}}\cdot\text{CRF} + C_{\text{O\&M}} + c_{\text{charge}}(E_{\text{out,yr}}/\eta_{\text{RTE}})}{E_{\text{out,yr}}}$ | $\text{USD/kWh}$ or $\text{PHP/kWh}$ |

### Battery Energy Storage Systems (BESS)
| Quantity | Formula | Units / Constants |
|---|---|---|
| C-rate & DoD | $\text{C-rate} = I / C_{\text{nom}}$, $\quad \text{DoD} = 1 - \text{SoC}$ | $\text{h}^{-1}$; dimensionless |
| Battery energy efficiency | $\eta_E = \eta_C \cdot \eta_V = (Q_{\text{dis}}/Q_{\text{ch}})(\bar{V}_{\text{dis}}/\bar{V}_{\text{ch}})$ | dimensionless |
| Peukert's law | $t_{\text{actual}} = t_{\text{ref}}(I_{\text{ref}}/I)^k$, $\quad C_{\text{eff}} = I \cdot t_{\text{actual}}$ | $k \approx 1.15\text{--}1.30$ (Pb-acid), $1.02\text{--}1.05$ (Li-ion) |
| Battery bank sizing | $E_{\text{req}} = \dfrac{E_{\text{load,day}}\,N_{\text{aut}}}{\text{DoD}_{\max}\,\eta_{\text{inv}}\,\eta_{\text{derate}}}$, $\quad C_{\text{Ah}} = \dfrac{1{,}000\,E_{\text{req}}}{V_{\text{bus}}}$ | $\text{kWh}$; $\text{Ah}$ |

### Mechanical and thermal/hydrogen storage
| Quantity | Formula | Units / Constants |
|---|---|---|
| PHS net heads & RTE | $H_{\text{net},g} = H_{\text{gross}} - h_{f,g}$, $\; H_{\text{net},p} = H_{\text{gross}} + h_{f,p}$, $\; \eta_{\text{PHS}} = \eta_t\eta_p(H_{\text{net},g}/H_{\text{net},p})$ | $\text{m}$; dimensionless |
| PHS energy | $E_{\text{gen}} = \rho g V H_{\text{net},g}\,\eta_t$, $\quad E_{\text{pump}} = \rho g V H_{\text{net},p} / \eta_p$ | $\text{J}$ ($\div 3.6 \times 10^9$ for $\text{MWh}$) |
| Flywheel usable energy | $E_{\text{usable}} = \frac{1}{2}I(\omega_{\max}^2 - \omega_{\min}^2) = E_{\max}[1 - (\omega_{\min}/\omega_{\max})^2]$ | $I = \frac{1}{2}m(r_o^2+r_i^2)$ (hollow cyl.) |
| Flywheel hoop-stress limit | $E_{\max}/m = K(\sigma_{\max}/\rho)$ | $\text{J/kg}$; $K = 0.5$ (thin rim) |
| Sensible & latent TES | $Q_{\text{sens}} = m c_p \Delta T\,\eta_{\text{FOM}}$, $\quad Q_{\text{lat}} = m h_{sf}$ | $c_{p,w} = 4.186\ \text{kJ/kg}\cdot\text{K}$; $h_{sf,\text{ice}} = 333.5\text{ kJ/kg}$ |
| Electrolyzer SEC & $\text{H}_2$ mass | $\text{SEC} = \text{LHV}_{\text{H}_2}/\eta_{\text{elec,LHV}}$, $\quad m_{\text{H}_2} = E_{\text{in}}/\text{SEC}$ | $\text{LHV} = 33.33$, $\text{HHV} = 39.39\text{ kWh/kg}$ |

### Grid stability and distribution integration
| Quantity | Formula | Units / Constants |
|---|---|---|
| Net load | $P_{\text{net}}(t) = P_{\text{gross}}(t) - P_{\text{PV}}(t) - P_{\text{wind}}(t)$ | $\text{MW}$ |
| System inertia & RoCoF | $H = E_{\text{kin}}/S_{\text{base}}$, $\quad \text{RoCoF} = \dfrac{df}{dt} = \dfrac{f_0\,\Delta P}{2 H_{\text{sys}} S_{\text{sys}}}$ | $H$ in $\text{s}$; $f_0 = 60\text{ Hz}$ (PH) |
| Effective inertia with IBRs | $H_{\text{eff}} = H_{\text{sync}}(S_{\text{sync}}/S_{\text{base}})$ | $\text{s}$ |
| Governor droop response | $\Delta f = -R \cdot f_0 \cdot (\Delta P / P_{\text{rated}})$ | $R \approx 0.04\text{--}0.05$ ($4\%\text{--}5\%$) |
| Radial feeder voltage rise | $\dfrac{\Delta V}{V_{\text{nom}}} \approx \dfrac{P_{\text{net}} R + Q_{\text{net}} X}{V_{\text{nom}}^2}$ | $P$ ($\text{MW}$), $Q$ ($\text{MVAR}$), $R,X$ ($\Omega$), $V_{\text{nom}}$ ($\text{kV}$) |

## Appendix B. Board traps

1. **Confusing nameplate capacity ($E_{\text{nom}}$) with usable capacity ($E_{\text{usable}}$):** Dividing annual LCOS costs by $E_{\text{nom}} \times \text{cycles}$ ignores $\text{DoD}$ and understates LCOS.
2. **Applying $\eta_{\text{RTE}}$ in the wrong direction:** Charging energy drawn from the grid is always **larger** than delivered energy ($E_{\text{in}} = E_{\text{out}} / \eta_{\text{RTE}}$), never smaller.
3. **Ignoring Peukert's law on lead-acid banks:** A $200\text{ Ah}$ ($C_{20}$) lead-acid battery discharged at $50\text{ A}$ runs for $\sim 2.9\text{ h}$, not $4.0\text{ h}$.
4. **Subtracting friction head during PHS pumping:** Pipe friction always opposes flow, so $H_{\text{net},g} = H_{\text{gross}} - h_{f,g}$ while $H_{\text{net},p} = H_{\text{gross}} + h_{f,p}$.
5. **Multiplying by $\eta_p$ instead of dividing for PHS pump power:** Pump electrical input must be **larger** than hydraulic power: $P_{\text{pump}} = \rho g Q H_{\text{net},p} / \eta_p$.
6. **Assuming flywheel usable energy scales linearly with speed:** Energy scales with $\omega^2$, so halving rotor speed extracts $75\%$ of stored energy, not $50\%$.
7. **Mixing HHV and LHV in hydrogen round-trip efficiency:** Multiplying an HHV electrolyzer efficiency ($\sim 77\%$) by an LHV fuel-cell efficiency ($\sim 55\%$) is thermodynamically inconsistent and overstates RTE by $18\%$.
8. **Using $50\text{ Hz}$ instead of $60\text{ Hz}$ in Philippine grid problems:** Foreign textbooks (*Boyle*, European standards) use $50\text{ Hz}$; the Philippine Grid Code (PGC) operates at **$60\text{ Hz}$** (normal band $59.7\text{--}60.3\text{ Hz}$).
9. **Dropping the factor of $2$ in the swing equation:** $\text{RoCoF} = f_0 \Delta P / (2 H S_{\text{base}})$, because kinetic energy is $\frac{1}{2}J\omega^2$.
10. **Assuming Grid-Following (GFL) inverters can black-start an islanded microgrid:** GFL inverters require an external voltage reference for their PLL; only **Grid-Forming (GFM)** inverters or synchronous generators can establish voltage and frequency in island mode.
11. **Getting the sign of Volt-VAR reactive power backwards:** To **lower** feeder voltage during midday solar export, the inverter must **absorb** reactive power ($Q_{\text{net}} < 0$, inductive/under-excited) instead of injecting it.
12. **Mixing phase voltage with three-phase power in feeder voltage rise:** The formula $\Delta V / V_{\text{nom}} = (P R + Q X) / V_{\text{nom}}^2$ works directly with three-phase $P$ ($\text{MW}$), $Q$ ($\text{MVAR}$), line-to-line $V_{\text{nom}}$ ($\text{kV}$), and per-phase $R, X$ ($\Omega$) because the $\sqrt{3}$ factors cancel automatically.

## Appendix C. Source index

### Textbook and standard mapping

| Source | Chapters / Sections / Pages | Where used in this pack |
|---|---|---|
| Masters, *Renewable and Efficient Electric Power Systems* (2nd ed.) | Ch. 6 (pp. 310-335), Ch. 8 (pp. 415-450), Ch. 9 (pp. 485-525) | Sections 1, 2, 4, 5, 6 (storage metrics, BESS sizing, Peukert's law, hydrogen chain, feeder voltage rise, microgrids) |
| Huggins, *Energy Storage: Fundamentals, Materials and Applications* (2nd ed.) | Ch. 2 (pp. 18-26), Ch. 4 (pp. 49-67), Ch. 5 (pp. 71-84), Ch. 11 (pp. 185-198), Ch. 14 (pp. 245-260) | Sections 1, 2, 3, 4 (taxonomy, battery efficiency, PHS, flywheels, CAES, TES, VRFB, hydrogen) |
| Kundur, *Power System Stability and Control* | Ch. 3 (pp. 128-138), Ch. 11 (pp. 581-615) | Section 5 (inertia constant $H$, swing equation, RoCoF, primary governor droop, AGC) |
| Boyle (ed.), *Renewable Energy: Power for a Sustainable Future* (3rd ed.) | Ch. 10 (pp. 420-455) | Sections 1, 5, 6 (grid integration, duck curve, curtailment, distribution impacts) |
| *IEEE Std 1547-2018* & *IEEE Std 519-2014* | DER interconnection; harmonic limits | Section 6 (LVRT/HVRT ride-through, anti-islanding, Volt-VAR, THD/TDD limits) |
| *Philippine Grid Code (PGC 2016)*, *Philippine Distribution Code (PDC 2017)*, *NGCP ASPA* | Frequency band, voltage limits, ancillary services | Sections 3, 5, 6 (60 Hz band, $\pm 5\%$ voltage limit, Kalayaan PHS, NGCP reserve tiers, RA 9513 Net Metering) |
| Prerequisites: [[Power transmission & distribution]] & [[Electrochemistry and Corrosion]] | Feeder voltage drops, 60 Hz voltage tiers; Faraday's law, water electrolysis, battery/fuel-cell half-reactions | Sections 2, 4, 5, 6 (direct notation and physics continuity) |

### Figure inventory

| Figure file | Section | Description & data basis |
|---|---|---|
| `re-es-01-storage-power-duration-map.webp` | Section 1 | Log-log map of grid storage technologies by rated power ($P_{\text{rated}}$) vs. discharge duration ($E/P$) with iso-energy lines |
| `re-es-02-bess-architecture-and-discharge.webp` | Section 2 | Containerized BESS electrical/control block diagram and computed Peukert capacity derating curves (LFP vs. lead-acid, Worked Example 2) |
| `re-es-03-phs-and-mechanical-storage.webp` | Section 3 | Pumped Hydro Storage head balance schematic (Worked Example 3) and flywheel usable kinetic energy vs. speed ratio (Worked Example 4) |
| `re-es-04-hydrogen-energy-chain.webp` | Section 4 | Green hydrogen Power-to-Power energy cascade (Worked Example 5) contrasted with typical AC-to-AC round-trip efficiencies across storage classes |
| `re-es-05-duck-curve-and-frequency-response.webp` | Section 5 | Diurnal solar duck curve with BESS load shifting and 60 Hz post-contingency frequency nadir comparing high/low inertia and BESS FFR (Worked Example 6) |
| `re-es-06-feeder-voltage-rise-and-microgrid.webp` | Section 6 | Computed voltage profile along a 9 km, 13.8 kV radial feeder with Volt-VAR mitigation (Worked Example 7) and microgrid PCC architecture |

[^unit-consistency]: In three-phase AC circuits, $P_{\text{net}} = 3 V_{\text{ph}} I \cos\phi = \sqrt{3}\,V_L I \cos\phi$. The per-phase voltage rise is $\Delta V_{\text{ph}} \approx I(R\cos\phi + X\sin\phi) = \dfrac{P_{\text{net}} R + Q_{\text{net}} X}{3 V_{\text{ph}}}$. Dividing by $V_{\text{ph}}$ and substituting $3 V_{\text{ph}}^2 = V_L^2$ gives $\dfrac{\Delta V_{\text{ph}}}{V_{\text{ph}}} = \dfrac{\Delta V_L}{V_L} \approx \dfrac{P_{\text{net}} R + Q_{\text{net}} X}{V_L^2}$. With $P$ in $\text{MW}$ ($10^6\text{ W}$), $Q$ in $\text{MVAR}$ ($10^6\text{ VAR}$), $R,X$ in $\Omega$, and $V_L$ in $\text{kV}$ ($10^3\text{ V}$), the $10^6$ factors in numerator and denominator cancel cleanly.
