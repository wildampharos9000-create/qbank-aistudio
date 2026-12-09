---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: "Renewable Energy and Energy Management"
topic: "Energy resources & Philippine framework"
subtopic:
  - "RA 9513, RA 11285 & energy metrics"
  - "Philippine Energy Statutes"
  - "Resource & Economic Metrics"
semester: "3rd Year - 2nd Semester"
board-subject: PIPE
status: unread
concepts:
  - Primary, secondary, final, and useful energy accounting
  - Energy unit conversions (J, kWh, toe, BOE, Btu) and thermal vs. electrical equivalence
  - Renewable vs. non-renewable and conventional vs. non-conventional classification
  - Philippine electric power sector architecture under EPIRA (RA 9136)
  - Renewable Energy Act of 2008 (RA 9513): FIT, RPS, REM, GEOP, Net Metering, GEAP
  - RA 9513 fiscal and non-fiscal incentives and NREP 2020-2040 targets
  - Energy Efficiency and Conservation Act (RA 11285): Designated Establishments, CECO, CEM, CEA, MEP, PELP
  - Capacity factor, availability factor, and equivalent full-load hours (EFLH)
  - Levelized Cost of Energy (LCOE) and Capital Recovery Factor (CRF)
  - Philippine grid generation mix, weighted grid emission factor, and carbon intensity
  - Life-Cycle Assessment (ISO 14040/14044), IPCC AR5 emission factors, EROI, and EPBT
sources:
  - "Republic Act No. 9513 (Renewable Energy Act of 2008), Chapters I to VIII, Sections 1 to 40"
  - "DOE Department Circulars implementing RA 9513 (DC2009-05-0008, DC2022-09-0030, DC2022-10-0031, DC2022-11-0034; ERC Res. No. 08 s. 2021)"
  - "Republic Act No. 11285 (Energy Efficiency and Conservation Act of 2019) and DOE DC2023-12-0037 (Industrial DE Reclassification)"
  - "DOE National Renewable Energy Program (NREP) 2020-2040 and DOE 2025 Power Statistics"
  - "Republic Act No. 9136 (EPIRA of 2001), Republic Act No. 7638 (DOE Act of 1992), and Republic Act No. 9367 (Biofuels Act of 2006)"
  - "Masters, Renewable and Efficient Electric Power Systems (2nd ed.), Ch. 1 and Ch. 9; Boyle, Renewable Energy (3rd ed.), Ch. 1"
  - "IPCC Fifth Assessment Report (AR5, Annex III) Lifecycle GHG Emission Factors; ISO 14040/14044 LCA Framework"
tags:
  - energy-resources-and-philippine-framework
  - renewable-energy-and-energy-management
  - RA-9513
  - RA-11285
  - LCOE
  - capacity-factor
  - carbon-intensity
  - reading-pack
needs:
  - "[[Introduction to Power Plants]]"
---

# Energy resources & Philippine framework

> [!abstract] Overview
> - **Section 1** builds energy accounting from primary resources through secondary carriers, final metered deliveries, and useful end-use work, covering SI and fuel-equivalence units (`J`, `kWh`, `toe`, `BOE`, `Btu`) and the accounting gap between thermal and direct renewable generation (Worked Example 1).
> - **Section 2** maps the Philippine electric power sector under EPIRA (RA 9136), separating Generation, Transmission, Distribution, and Supply and placing DOE, ERC, NGCP, IEMOP/WESM, NREB, and NPC-SPUG in their statutory roles.
> - **Section 3** covers the Renewable Energy Act of 2008 (RA 9513), its four core market mechanisms (FIT, RPS/REM, GEOP, Net Metering), fiscal incentives, recent DOE circulars (2.52% RPS increment, preferential dispatch, 100% foreign equity), and NREP 2020-2040 targets (Worked Example 2).
> - **Section 4** covers the Energy Efficiency and Conservation Act (RA 11285), including Designated Establishment thresholds (both the 2019 statutory bands and the updated 2024 DOE DC2023-12-0037 industrial bands), CECO/CEM/CEA roles, Minimum Energy Performance (MEP), and PELP labeling (Worked Example 3).
> - **Section 5** develops capacity factor, availability factor, and equivalent full-load hours (EFLH) to compare intermittent renewables against baseload thermal and geothermal plants (Worked Example 4).
> - **Section 6** derives the Levelized Cost of Energy (LCOE) using the Capital Recovery Factor (CRF) and compares capital-intensive zero-fuel renewables against fuel-dominated thermal generation (Worked Example 5).
> - **Section 7** covers the Philippine grid generation mix (DOE 2025 Power Statistics), weighted-average grid emission factors, Life-Cycle Assessment (ISO 14040/14044 and IPCC AR5), Energy Return on Investment (EROI), and Energy Payback Time (EPBT) (Worked Example 6).
> - **Section 8, Solving Guide, and Appendices** provide seven folded self-checks, a 3-minute board solving guide, a consolidated formula sheet, twelve board traps, and the source index. Plant-level thermodynamic analyses of solar, wind, hydro, geothermal, and nuclear units live in [[Non-conventional and Nuclear Power Plants]], [[Hydroelectric Power Plants]], and [[Geothermal Power Plants]].

**Sources.** Statutory provisions come directly from *Republic Act No. 9513* (Renewable Energy Act of 2008, Secs. 1 to 40), *Republic Act No. 11285* (Energy Efficiency and Conservation Act of 2019, Secs. 1 to 39), *Republic Act No. 9136* (EPIRA of 2001), *Republic Act No. 7638* (DOE Act of 1992), and *Republic Act No. 9367* (Biofuels Act of 2006), together with implementing issuances (*DOE DC2009-05-0008*, *DC2022-09-0030*, *DC2022-10-0031*, *DC2022-11-0034*, *DC2023-12-0037*, and *ERC Res. No. 08 s. 2021*). Grid generation statistics and renewable targets come from *DOE 2025 Power Statistics* and *DOE National Renewable Energy Program (NREP) 2020-2040*. Engineering economics, primary energy accounting, and lifecycle metrics follow Gilbert M. Masters, *Renewable and Efficient Electric Power Systems* (2nd ed., Ch. 1 and Ch. 9), Godfrey Boyle, *Renewable Energy: Power for a Sustainable Future* (3rd ed., Ch. 1), *ISO 14040/14044*, and *IPCC AR5 (Annex III, p. 1335)*.

**How to read this pack.** Sections 1 through 4 establish the vocabulary, energy accounting rules, and Philippine statutory framework that board theory questions test directly. Sections 5 through 7 carry the quantitative tools: capacity-factor sizing, LCOE with CRF, weighted grid emission factors, and EROI/EPBT. Read the physical and institutional setup in each section before working its numbered example.

**Assumed background.** Basic power-plant classifications, prime movers, and overall thermal efficiency from [[Introduction to Power Plants]]; load factor and plant factor definitions from [[Variable Load Problems]]; and compound interest fundamentals from [[Power Plant Economics]]. Detailed energy auditing procedures and steam-system conservation continue in [[Energy management & auditing]] and [[Industrial Energy Management and Maintenance Engineering]], while RA 8495 professional practice lives in [[ME laws, codes & professional practice]].

---

## 1. Primary and secondary energy accounting

Before comparing two power technologies or reading a national energy balance, an engineer must know *where along the conversion chain* energy is being measured. A coal-fired power station burns raw coal in a boiler, rejects roughly two-thirds of that chemical energy as waste heat in the condenser and stack, sends the remaining electricity through step-up transformers and transmission lines that lose another 8% to 10%, and finally powers a factory motor that delivers mechanical shaft work. Measuring energy at the coal mine, at the generator busbar, at the factory meter, or at the motor shaft produces four different numbers for the exact same physical service.

> [!info] Primary energy
> **Primary energy** is energy embodied in natural resources prior to any human-engineered conversion or transformation. Examples include raw coal, crude oil, natural gas, uranium ore, falling water, wind, solar radiation, geothermal heat, and unprocessed biomass *(Boyle Ch. 1, pp. 4-10; Masters Ch. 1, pp. 1-8)*.

> [!info] Secondary, final, and useful energy
> **Secondary energy** is an energy carrier produced by converting primary energy in a power plant or refinery, such as busbar electricity, gasoline, diesel, or district steam. **Final energy** is the energy delivered to the consumer's meter or fuel tank after transmission, distribution, and transport losses. **Useful energy** is the end-use service actually produced by the consumer's device, such as shaft torque, room cooling, or lumens of light *(Boyle Ch. 1, pp. 6-12)*.

> [!tip] Quick fact
> Electricity is always a **secondary energy carrier**, never a primary energy source, because it must be generated from a primary resource (fuel, hydro head, solar irradiance, wind, or geothermal steam).

![[re-fw-01-energy-conversion-chain.webp|540]]
*Energy accounting chain comparing a 36% net coal steam plant against a direct renewable generator delivering the same 29.5 units of useful shaft work. Data basis: standard IEA direct-equivalent accounting and typical Philippine T&D loss (~9%).*

### 1.1 Energy units and fuel-equivalence conversions

National energy statistics (DOE Philippine Energy Plan, IEA World Energy Balances) combine fuels sold by mass or volume with electricity sold in kilowatt-hours by expressing all flows in a common thermal unit, usually the **tonne of oil equivalent (toe)** or the **gigajoule (GJ)** *(Boyle Ch. 1, pp. 6-12)*.

| Unit | Symbol | Exact or Standard SI Equivalent | Common Engineering Context |
|---|---|---|---|
| Joule | $\text{J}$ | $1\ \text{N}\cdot\text{m} = 1\ \text{W}\cdot\text{s}$ | Base SI unit of energy |
| Kilowatt-hour | $\text{kWh}$ | $3.6\ \text{MJ} = 3{,}600\ \text{kJ}$ | Utility billing and plant generation |
| Megawatt-hour | $\text{MWh}$ | $3.6\ \text{GJ} = 1{,}000\ \text{kWh}$ | Grid dispatch, RECs, power statistics |
| Tonne of oil equivalent | $\text{toe}$ | $41.868\ \text{GJ} = 11{,}630\ \text{kWh}_{\text{th}}$ | National energy balances (IEA / DOE)[^toe-def] |
| Barrel of oil equivalent | $\text{BOE}$ | $6.118\ \text{GJ} \approx 1{,}700\ \text{kWh}_{\text{th}}$ | Petroleum reserves ($1\ \text{toe} \approx 6.84\text{--}7.33\ \text{BOE}$) |
| British thermal unit | $\text{Btu}$ | $1.05506\ \text{kJ}$ | Heat rate ($\text{Btu/kWh}$), HVAC ($1\ \text{kWh} = 3{,}412.14\ \text{Btu}$) |
| Quad | $\text{quad}$ | $10^{15}\ \text{Btu} = 1.055\ \text{EJ}$ | Large national/global annual energy flows |

> [!tip] Quick fact
> Memorize three anchor conversions for PIPE exams: $1\ \text{kWh} = 3.6\ \text{MJ} = 3{,}412\ \text{Btu}$, $1\ \text{MWh} = 3.6\ \text{GJ}$, and $1\ \text{toe} = 41.868\ \text{GJ} = 11{,}630\ \text{kWh}_{\text{th}}$ *(IEA standard; Masters Ch. 1, p. 9)*.

### 1.2 Thermal versus electrical energy accounting

A persistent source of error in energy reports is mixing **thermal kilowatt-hours ($\text{kWh}_{\text{th}}$)** with **electrical kilowatt-hours ($\text{kWh}_{\text{e}}$)**. Converting fuel heat into electricity in a Rankine or Brayton cycle is bounded by the Second Law of Thermodynamics, so generating $1\ \text{kWh}_{\text{e}}$ in a $36\%$ efficient coal plant consumes $1 / 0.36 = 2.78\ \text{kWh}_{\text{th}}$ of primary fuel energy.

For non-thermal renewables (hydro, wind, solar PV), there is no boiler and no Carnot heat-rejection step. The **IEA physical energy content method** therefore sets the primary energy of hydro, wind, and solar PV equal to their net electrical output ($1\ \text{MWh}_{\text{e}} = 3.6\ \text{GJ}$ primary, a 1:1 direct equivalent). By contrast, **geothermal electricity** is assigned a $10\%$ thermal-conversion convention under IEA rules ($1\ \text{MWh}_{\text{e}} \to 10\ \text{MWh}_{\text{th}}$ primary) and **nuclear electricity** is assigned $33\%$ ($1\ \text{MWh}_{\text{e}} \to 3.03\ \text{MWh}_{\text{th}}$ primary) when actual reactor or reservoir heat is not reported.

### 1.3 Resource classification

Two distinct axes classify energy resources *(Boyle Ch. 1; [[Introduction to Power Plants]])*:

1. **Replenishment rate (Renewable vs. Non-renewable):** Renewable resources replenish continuously on a human timescale (solar, wind, hydro, geothermal, ocean, sustainably harvested biomass). Non-renewable resources exist as finite geological stocks (coal, petroleum, natural gas, uranium).
2. **Commercial maturity (Conventional vs. Non-conventional):** Conventional technologies have long-established utility grids and supply chains (coal, oil, natural gas, large hydro, nuclear). Non-conventional (or emerging) technologies include solar PV, concentrating solar power (CSP), wind, tidal, wave, OTEC, and modern bioenergy. Note that large hydropower is **renewable and conventional**, whereas nuclear is **non-renewable and conventional**.

> [!example] Worked Example 1. Primary energy accounting: coal plant versus hydropower
> A regional utility requires $120.0\ \text{GWh}$ of net electrical energy per year at the generator busbar. Compare the annual primary energy input (in $\text{GJ}$ and $\text{toe}$) required to supply this electricity from:
> (a) a subcritical coal-fired power plant with net thermal efficiency $\eta_{\text{coal}} = 36\%$ burning coal with $\text{HHV} = 25.0\ \text{MJ/kg}$ (also find the annual coal mass in metric tonnes); and
> (b) a hydroelectric plant with hydraulic-to-electrical efficiency $\eta_{\text{hydro}} = 85\%$, evaluated under both the physical potential-energy input and the IEA 1:1 direct-equivalent convention.
>
> **Basis:** $1\ \text{MWh} = 3.6\ \text{GJ}$; $1\ \text{toe} = 41.868\ \text{GJ}$; $1\ \text{MJ/kg} = 1\ \text{GJ/t}$.
>
> **Step 1 (Convert electrical output to GJ)**
> $$E_{\text{elec}} = E_{\text{GWh}} \times 1{,}000\ \frac{\text{MWh}}{\text{GWh}} \times 3.6\ \frac{\text{GJ}}{\text{MWh}}$$
> $E_{\text{elec}} = 120.0\ \text{GWh} \times 1{,}000 \times 3.6\ \text{GJ/MWh} = 432{,}000.0\ \text{GJ}$
>
> **Step 2 (Coal primary energy and coal mass)**
> $$E_{\text{prim,coal}} = \frac{E_{\text{elec}}}{\eta_{\text{coal}}}$$
> $E_{\text{prim,coal}} = \frac{432{,}000.0\ \text{GJ}}{0.36} = 1{,}200{,}000.0\ \text{GJ}$
> $E_{\text{prim,coal,toe}} = \frac{1{,}200{,}000.0\ \text{GJ}}{41.868\ \text{GJ/toe}} = 28{,}661.51\ \text{toe}$
> $m_{\text{coal}} = \frac{E_{\text{prim,coal}}}{\text{HHV}} = \frac{1{,}200{,}000.0\ \text{GJ}}{25.0\ \text{GJ/t}} = 48{,}000.0\ \text{t}$
>
> **Step 3 (Hydropower primary energy under both conventions)**
> Physical hydraulic potential input:
> $E_{\text{prim,hydro,phys}} = \frac{432{,}000.0\ \text{GJ}}{0.85} = 508{,}235.29\ \text{GJ}$
> $E_{\text{prim,hydro,phys,toe}} = \frac{508{,}235.29\ \text{GJ}}{41.868\ \text{GJ/toe}} = 12{,}138.99\ \text{toe}$
> IEA 1:1 direct-equivalent primary convention:
> $E_{\text{prim,hydro,IEA}} = 432{,}000.0\ \text{GJ} \div 41.868\ \text{GJ/toe} = 10{,}318.14\ \text{toe}$
>
> **Step 4 (Primary energy ratio)**
> $\frac{E_{\text{prim,coal,toe}}}{E_{\text{prim,hydro,IEA}}} = \frac{28{,}661.51\ \text{toe}}{10{,}318.14\ \text{toe}} = 2.778$
>
> > [!success] Answer
> > **(a) Coal plant:** $1{,}200{,}000\ \text{GJ}$ ($28{,}661.5\ \text{toe}$); annual coal consumption is **$48{,}000\ \text{t/yr}$**.
> > **(b) Hydro plant:** $508{,}235\ \text{GJ}$ ($12{,}139.0\ \text{toe}$) physical hydraulic input, or **$432{,}000\ \text{GJ}$ ($10{,}318.1\ \text{toe}$)** under IEA 1:1 accounting (coal requires **$2.78\times$** more primary energy per $\text{kWh}_{\text{e}}$).

---

## 2. Philippine power sector architecture and statutory foundation

In a modern power system, electricity is generated at remote power stations, stepped up to high voltage ($69\text{--}500\ \text{kV}$) for long-distance transmission, stepped down at substations, and delivered across medium- and low-voltage distribution feeders to end-users. Before 2001, the state-owned National Power Corporation (NPC) vertically integrated generation and transmission across the Philippines. **Republic Act No. 9136**, the **Electric Power Industry Reform Act of 2001 (EPIRA)**, restructured that monopoly by unbundling the industry into four distinct sectors and establishing a competitive wholesale market *(RA 9136, Secs. 5–6)*.

![[re-fw-02-ph-power-sector-architecture.webp|560]]
*Philippine electric power sector architecture under EPIRA (RA 9136), showing policy/regulatory bodies, the four unbundled industry sectors, WESM/REM market layers, and NPC-SPUG missionary areas. Data basis: RA 9136, RA 9513, and DOE organizational charter.*

### 2.1 The four unbundled sectors under EPIRA (RA 9136)

| Sector | Legal Status under EPIRA | Key Philippine Entities | Role in the Grid |
|---|---|---|---|
| **Generation** | Competitive and open (not a public utility) | Private IPPs, AboitizPower, San Miguel, First Gen, ACEN, EDC | Converts primary resources into electrical power; sells via bilateral PSAs or WESM |
| **Transmission** | Regulated common-carrier monopoly | **TransCo** (state asset owner), **NGCP** (private concessionaire/system operator) | Moves bulk power across high-voltage backbone; maintains $60\ \text{Hz}$ grid frequency and reserves |
| **Distribution** | Regulated franchise monopoly | Private DUs (Meralco, VECO, DLPC) and Electric Cooperatives (ECs) | Delivers electricity from grid substations to residential, commercial, and industrial meters |
| **Supply** | Competitive (for contestable customers) | Retail Electricity Suppliers (RES), Local RES, GEOP RE Suppliers | Aggregates and sells electricity to eligible end-users under Retail Competition and Open Access (RCOA) or GEOP |

> [!tip] Quick fact
> Under EPIRA (RA 9136, Sec. 6), **power generation is NOT a public utility** and does not require a congressional franchise; only transmission and distribution remain regulated franchise monopolies.

### 2.2 Key Philippine energy institutions and statutes

- **Department of Energy (DOE):** Created under **RA 7638** (DOE Act of 1992). Formulates the Philippine Energy Plan (PEP) and National Renewable Energy Program (NREP), awards Renewable Energy Service/Operating Contracts, sets RPS and Designated Establishment rules, and oversees energy efficiency programs *(RA 7638, Sec. 5)*.
- **Energy Regulatory Commission (ERC):** Independent quasi-judicial economic regulator created by EPIRA. Approves generation/distribution tariffs, FIT rates, Net Metering rules, GEOP rules, and enforces the Philippine Grid Code and Distribution Code *(RA 9136, Sec. 38)*.
- **PEMC and IEMOP:** The Philippine Electricity Market Corporation (PEMC) governs the **Wholesale Electricity Spot Market (WESM)**, while the Independent Electricity Market Operator of the Philippines (IEMOP) operates real-time 5-minute dispatch across the interconnected Luzon, Visayas, and Mindanao grids and administers the Renewable Energy Market (REM).
- **National Renewable Energy Board (NREB):** Multi-sector advisory body created under RA 9513 (Sec. 27) that recommends FIT rates, RPS rules, and NREP targets to the DOE and ERC.
- **NPC-SPUG (Small Power Utilities Group):** Operates missionary electrification in off-grid islands and remote areas not connected to the main transmission backbone, funded through the Universal Charge for Missionary Electrification (UC-ME) *(RA 9136, Sec. 70)*.

| Statute | Short Title and Year | Core Engineering & Policy Scope |
|---|---|---|
| **RA 7638** | Department of Energy Act (1992) | Establishes DOE as lead agency for national energy planning and resource development |
| **RA 9136** | EPIRA (2001) | Unbundles power into 4 sectors; creates ERC, TransCo, PSALM, WESM, and RCOA |
| **RA 9367** | Biofuels Act (2006) | Mandates bioethanol blending in gasoline (E10) and biodiesel (CME) blending in diesel (B2, scaling to B3–B5) |
| **RA 9513** | Renewable Energy Act (2008) | Establishes FIT, RPS, REM, GEOP, Net Metering, NREB, and 7-year ITH / fiscal incentives |
| **RA 11285** | Energy Efficiency & Conservation Act (2019) | Mandates Designated Establishment reporting/audits, CECO/CEM/CEA, MEP standards, and PELP labeling |

---

## 3. Renewable Energy Act of 2008 (RA 9513) and NREP 2020-2040

Signed on December 16, 2008, **Republic Act No. 9513** is the cornerstone Philippine statute for accelerating renewable energy exploration, development, and commercialization *(RA 9513, Secs. 1–2)*. It pairs **policy market mechanisms** (which guarantee market access and demand for renewable electricity) with **fiscal and non-fiscal incentives** (which lower the capital cost of renewable plants).

![[re-fw-03-ra9513-mechanisms-nrep.webp|560]]
*Left: RA 9513 policy mechanisms arranged by system scale from rooftop Net Metering to utility-scale RPS and Green Energy Auctions. Right: NREP 2020-2040 RE generation share targets compared with 2020 national baseline and 2025 Luzon grid RE share. Data basis: RA 9513, DOE NREP 2020-2040, and DOE 2025 Power Statistics.*

### 3.1 Core policy mechanisms of RA 9513

> [!info] Feed-In Tariff (FIT) system (RA 9513, Sec. 7)
> The **Feed-In Tariff** is a guaranteed fixed price per kilowatt-hour paid to eligible utility-scale renewable energy developers (wind, solar, ocean, run-of-river hydro, biomass) for a fixed period (set at **20 years** under ERC rules), paired with priority connection, purchase, and transmission. FIT payments are funded by all on-grid electricity consumers through the **FIT-All** (Feed-In Tariff Allowance) surcharge on monthly bills *(RA 9513, Sec. 7)*.

In recent Philippine practice, as solar and wind capital costs dropped below fixed FIT rates, the DOE transitioned new utility-scale RE procurement from fixed FITs to the competitive **Green Energy Auction Program (GEAP)**, where developers bid below ERC-set Green Energy Auction Reserve (GEAR) price caps *(DOE RE Act Status Report, 2023)*.

> [!info] Renewable Portfolio Standards (RPS) and Renewable Energy Market (REM) (RA 9513, Secs. 6 & 8)
> **RPS** is a market-based policy requiring mandated participants (Distribution Utilities, Retail Electricity Suppliers, and directly connected customers) to source a minimum percentage of their annual electricity supply from eligible renewable energy resources. Compliance is tracked through **Renewable Energy Certificates (RECs)**, where **$1\ \text{REC} = 1\ \text{MWh}$** of eligible RE generation, traded in the **Renewable Energy Market (REM)** *(RA 9513, Secs. 6, 8)*.

Under **DOE DC2022-09-0030**, the annual on-grid RPS percentage increment was raised from $1.0\%$ per year to **$2.52\%$ per year** starting in 2023 to put the Philippines on track for its NREP targets[^rps-increment].

> [!info] Green Energy Option Program (GEOP) (RA 9513, Sec. 9)
> **GEOP** empowers eligible end-users to voluntarily choose **100% renewable energy** from a DOE-permitted Renewable Energy Supplier rather than remaining on their distribution utility's standard captive generation mix. Under *ERC Resolution No. 08, Series of 2021*, all end-users with a **monthly average peak demand of $100\ \text{kW}$ and above** over the past 12 months qualify to switch to GEOP *(ERC Res. 08 s. 2021, Sec. 4.1)*.

> [!info] Net Metering (RA 9513, Sec. 10)
> **Net Metering** allows qualified end-users (residential, commercial, or small industrial) to install an on-site renewable energy system up to **$100\ \text{kW}$** capacity connected to the distribution grid via a bi-directional meter. Surplus electricity exported to the grid earns **bill credits** (not cash payouts) valued at the distribution utility's **blended generation charge**, which offset the customer's imported electricity charges *(RA 9513, Sec. 10)*.

> [!tip] Quick fact
> Distinguish the two **$100\ \text{kW}$ thresholds** under RA 9513: **Net Metering** caps the customer's *installed RE generator capacity* at **$\le 100\ \text{kW}$**, whereas **GEOP** sets the customer's *monthly average peak load demand* floor at **$\ge 100\ \text{kW}$**[^geop-vs-nm].

Two additional DOE circulars reshaped Philippine RE deployment in 2022:
- **Preferential Dispatch (DOE DC2022-10-0031):** Declared all renewable energy generating units (not only FIT-eligible VRE) as preferential dispatch units in the WESM. Clean power therefore dispatches ahead of higher-marginal-cost fossil plants.
- **100% Foreign Ownership (DOE DC2022-11-0034):** Amended Sec. 19 of the RA 9513 IRR to remove the 40% foreign equity cap on solar, wind, hydro, and ocean energy projects so that **100% foreign ownership** is permitted for these developments[^foreign-equity].

### 3.2 Fiscal and non-fiscal incentives (RA 9513, Chapter VII, Sec. 15)

Registered RE Developers (holding a DOE RE Service/Operating Contract) receive statutory incentives to offset high upfront capital costs *(RA 9513, Sec. 15)*:

| Incentive | Statutory Terms under RA 9513 (Sec. 15) |
|---|---|
| **Income Tax Holiday (ITH)** | **7 years** of full income tax exemption from the start of commercial operations |
| **Corporate Income Tax (post-ITH)** | Preferential **10%** corporate income tax rate on net taxable income after ITH expires |
| **Duty-Free Importation** | **10 years** exemption from tariff duties on imported RE machinery, equipment, and materials |
| **Special Realty Tax Rate** | Real property tax capped at **1.5%** of the original cost less accumulated normal depreciation (net book value) |
| **NOLCO** | Net Operating Loss Carry-Over during the first **3 years** of commercial operations carried over for the next **7 consecutive years** |
| **Zero-Rated VAT** | **0% Value-Added Tax** on the sale of fuel or power generated from RE sources and on purchases of local supplies and services |
| **Accelerated Depreciation** | Plant and machinery may be depreciated at up to **twice the normal rate** if the project fails to receive an ITH |
| **Tax Exemption on Carbon Credits** | All proceeds from the sale of carbon emission credits are exempt from all taxes |
| **Cash Incentive (Missionary)** | Cash incentive of **50% of the Universal Charge** for power needed to service missionary areas |

### 3.3 National Renewable Energy Program (NREP 2020-2040)

The **NREP 2020-2040** sets the Philippine government's long-term clean energy transition targets: raising the renewable energy share in gross power generation to **35% by 2030** and **50% by 2040** *(DOE NREP 2020-2040, p. 8)*. Achieving the 2040 target requires roughly $102\ \text{GW}$ of new total capacity additions, led by solar ($\sim 27\ \text{GW}$), wind ($\sim 17\ \text{GW}$), hydro ($\sim 6\ \text{GW}$), and geothermal ($\sim 2.5\ \text{GW}$).

> [!example] Worked Example 2. RA 9513 Net Metering bill credit and DU RPS obligation
> **(a)** A small manufacturing shop installs a $60\ \text{kW}$ rooftop solar PV array under RA 9513 Net Metering. In one billing month, the shop consumes $11{,}500\ \text{kWh}$ total electricity while the PV array generates $7{,}800\ \text{kWh}$. Exactly $70\%$ of the PV output is consumed directly on site and $30\%$ is exported to the distribution utility. The DU's all-in retail tariff is $\text{PHP } 11.80/\text{kWh}$ and its blended generation charge (export credit rate) is $\text{PHP } 6.20/\text{kWh}$. Compute the net monthly electricity bill and the monthly savings compared with having no PV system.
> **(b)** A Philippine distribution utility recorded $850{,}000\ \text{MWh}$ of net electricity sales in the preceding compliance year. Under DOE DC2022-09-0030 ($2.52\%$ annual RPS increment), how many additional Renewable Energy Certificates (RECs) must it procure for the current year?
>
> **Basis:** RA 9513 Sec. 10 (Net Metering export credited at blended generation rate); RA 9513 Sec. 6 & 8 ($1\ \text{REC} = 1\ \text{MWh}$); DOE DC2022-09-0030 ($2.52\%/\text{yr}$).
>
> **Part (a) Step 1 (Split PV generation into self-consumed and exported energy)**
> $E_{\text{self}} = 0.70 \times 7{,}800\ \text{kWh} = 5{,}460.0\ \text{kWh}$
> $E_{\text{export}} = 7{,}800\ \text{kWh} - 5{,}460.0\ \text{kWh} = 2{,}340.0\ \text{kWh}$
>
> **Part (a) Step 2 (Compute grid import and baseline bill without PV)**
> $E_{\text{import}} = E_{\text{load}} - E_{\text{self}} = 11{,}500\ \text{kWh} - 5{,}460.0\ \text{kWh} = 6{,}040.0\ \text{kWh}$
> $\text{Bill}_{\text{no PV}} = 11{,}500\ \text{kWh} \times \text{PHP } 11.80/\text{kWh} = \text{PHP } 135{,}700.00$
>
> **Part (a) Step 3 (Compute import charge, export credit, net bill, and savings)**
> $\text{Charge}_{\text{import}} = 6{,}040.0\ \text{kWh} \times \text{PHP } 11.80/\text{kWh} = \text{PHP } 71{,}272.00$
> $\text{Credit}_{\text{export}} = 2{,}340.0\ \text{kWh} \times \text{PHP } 6.20/\text{kWh} = \text{PHP } 14{,}508.00$
> $\text{Bill}_{\text{net}} = \text{PHP } 71{,}272.00 - \text{PHP } 14{,}508.00 = \text{PHP } 56{,}764.00$
> $\text{Savings} = \text{PHP } 135{,}700.00 - \text{PHP } 56{,}764.00 = \text{PHP } 78{,}936.00$
>
> **Part (b) Step 4 (Annual incremental RPS REC obligation)**
> $\Delta \text{RECs} = 0.0252 \times 850{,}000\ \text{MWh} \times \frac{1\ \text{REC}}{1\ \text{MWh}} = 21{,}420\ \text{RECs}$
>
> > [!success] Answer
> > **(a)** Net monthly bill = **$\text{PHP } 56{,}764.00$**; monthly savings = **$\text{PHP } 78{,}936.00$**.
> > **(b)** Additional annual RPS obligation = **$21{,}420\ \text{RECs}$** ($21{,}420\ \text{MWh}$ of eligible RE).

Notice why self-consumed solar is worth $\text{PHP } 11.80/\text{kWh}$ (avoiding full retail tariff including transmission, distribution, and taxes), whereas exported solar earns only $\text{PHP } 6.20/\text{kWh}$ (blended generation charge). Maximizing daytime self-consumption therefore improves rooftop PV payback more strongly than exporting surplus to the grid.

---

## 4. Energy Efficiency and Conservation Act (RA 11285)

Signed on April 12, 2019, **Republic Act No. 11285** institutionalizes energy efficiency and conservation across Philippine commercial, industrial, transport, and government facilities, making energy reporting, energy audits, and energy management personnel legally mandatory under the Department of Energy *(RA 11285, Sec. 3)*.

### 4.1 Designated Establishments (DEs) and statutory threshold updates

A **Designated Establishment (DE)** is any private or public facility whose total annual energy consumption in the previous calendar year (electricity plus all fuels converted to $\text{kWh}_{\text{equiv}}$) exceeds the DOE threshold *(RA 11285, Sec. 4(c))*:

$$E_{\text{total}} = E_{\text{electricity}} + E_{\text{fuel,equiv}} \qquad (\text{in kWh}_{\text{equiv}}/\text{yr})$$

Under Section 19 of RA 11285, the DOE is authorized to review and adjust consumption thresholds periodically. In December 2023 (effective January 2024), the DOE issued **DC2023-12-0037** (industrial sector) and companion circulars for commercial and transport sectors. Those circulars lowered the entry threshold and added a **Type 3** tier[^de-reclass]. Because board review materials may still cite the original 2019 statutory numbers while current DOE compliance enforces the 2024 bands, both are tabulated side by side below.

| Classification | Original RA 11285 (2019 Statute) | Updated Industrial Bands (DOE DC2023-12-0037, eff. 2024) | Required Energy Personnel & Core Obligations |
|---|---|---|---|
| **Other / Below DE** | $100{,}000$ to $499{,}999\ \text{kWh/yr}$ | $\le 50{,}000\ \text{kWh/yr}$ | Voluntary / simplified reporting; encouraged to adopt energy conservation |
| **Type 1 DE** | $500{,}000$ to $4{,}000{,}000\ \text{kWh/yr}$ | $50{,}001$ to $1{,}000{,}000\ \text{kWh/yr}$ | Designate a **Certified Energy Conservation Officer (CECO)**; submit annual energy consumption & conservation reports; conduct energy audit every 3 years |
| **Type 2 DE** | $> 4{,}000{,}000\ \text{kWh/yr}$ | $1{,}000{,}001$ to $8{,}000{,}000\ \text{kWh/yr}$ | Appoint a **Certified Energy Manager (CEM)**; integrate an Energy Management System (**ISO 50001** or equivalent); conduct energy audit every 3 years |
| **Type 3 DE** | *(Not in original 2019 text)* | $> 8{,}000{,}000\ \text{kWh/yr}$ | Appoint a **CEM** (full-time/dedicated); mandatory **ISO 50001** EnMS certification and triennial energy audits by a DOE-certified **CEA** |

> [!tip] Quick fact
> Under RA 11285, **CECO** serves **Type 1** establishments, **CEM** serves **Type 2 (and Type 3)** establishments, and a **Certified Energy Auditor (CEA)** or DOE-accredited ESCO performs the mandatory triennial energy audits. Always add **both electricity and fuel** (converted to $\text{kWh}_{\text{equiv}}$) before checking the threshold.

### 4.2 Minimum Energy Performance (MEP) and PELP

Beyond facility reporting, RA 11285 regulates equipment and buildings directly *(RA 11285, Secs. 14–18)*:

- **Minimum Energy Performance (MEP / MEED):** Mandatory minimum efficiency standards set by the DOE (with DTI-BPS) for energy-consuming products (air conditioners, refrigerators, lighting, electric motors, industrial machinery, and vehicles). Products failing MEP cannot be legally manufactured, imported, or sold in the Philippines *(RA 11285, Sec. 14)*.
- **Philippine Energy Labeling Program (PELP):** Mandatory star-rating and monthly energy-consumption labels affixed to regulated appliances and vehicles so buyers can compare lifecycle operating cost *(RA 11285, Sec. 14)*.
- **Guidelines on Energy Conserving Design of Buildings:** Requires new buildings and major retrofits to comply with DOE building envelope, lighting power density, and HVAC efficiency standards (aligned with the Philippine Green Building Code and PSVARE standards).
- **Government Energy Management Program (GEMP):** Requires all national government agencies, LGUs, and GOCCs to reduce electricity and fuel consumption by at least $10\%$ relative to baseline and adopt LED lighting and inverter HVAC systems.

Detailed audit levels (ASHRAE Levels 1 to 3) and ISO 50001 PDCA implementation are covered in [[Energy management & auditing]] and [[Industrial Energy Management and Maintenance Engineering]], while RA 8495 plant-staffing capacity tiers ($\text{kW}$) are covered in [[ME laws, codes & professional practice]].

> [!example] Worked Example 3. RA 11285 Designated Establishment classification
> A food-processing plant in Central Luzon consumed $720{,}000\ \text{kWh}$ of grid electricity and $48{,}000\ \text{L}$ of automotive diesel (for standby generators and process boilers) during the preceding calendar year. Taking the heating value of diesel as $38.6\ \text{MJ/L}$, compute the plant's total annual energy consumption in $\text{kWh}_{\text{equiv}}$ and classify the facility under:
> (a) the original RA 11285 (2019) statutory bands; and
> (b) the updated industrial bands under DOE DC2023-12-0037 (effective 2024).
>
> **Basis:** $1\ \text{kWh} = 3.6\ \text{MJ}$; RA 11285 Sec. 19; DOE DC2023-12-0037.
>
> **Step 1 (Convert annual diesel fuel consumption to $\text{kWh}_{\text{equiv}}$)**
> $$E_{\text{fuel}} = \frac{V_{\text{fuel}} \times \text{HV}_{\text{fuel}}}{3.6\ \text{MJ/kWh}}$$
> $E_{\text{fuel}} = \frac{48{,}000\ \text{L} \times 38.6\ \text{MJ/L}}{3.6\ \text{MJ/kWh}} = \frac{1{,}852{,}800\ \text{MJ}}{3.6\ \text{MJ/kWh}} = 514{,}666.67\ \text{kWh}_{\text{equiv}}$
>
> **Step 2 (Sum electricity and fuel energy)**
> $E_{\text{total}} = E_{\text{elec}} + E_{\text{fuel}} = 720{,}000\ \text{kWh} + 514{,}666.67\ \text{kWh}_{\text{equiv}} = 1{,}234{,}666.67\ \text{kWh}_{\text{equiv}}$
>
> **Step 3 (Compare against both statutory tables)**
> - Original RA 11285 (2019): $500{,}000 \le 1{,}234{,}667 \le 4{,}000{,}000\ \text{kWh/yr} \implies$ **Type 1 DE** (requires a **CECO**).
> - Updated Industrial DC2023-12-0037 (2024): $1{,}000{,}001 \le 1{,}234{,}667 \le 8{,}000{,}000\ \text{kWh/yr} \implies$ **Type 2 DE** (requires a **CEM** and ISO 50001-aligned EnMS).
>
> > [!success] Answer
> > Total annual energy consumption = **$1{,}234{,}667\ \text{kWh}_{\text{equiv}}/\text{yr}$**.
> > **(a) Original RA 11285 (2019):** **Type 1 DE** (CECO required).
> > **(b) DOE DC2023-12-0037 (2024 Industrial):** **Type 2 DE** (CEM and EnMS required).

---

## 5. Capacity factor and plant availability

Nameplate capacity (in $\text{MW}$) tells an engineer the maximum power a generating station can deliver under rated conditions, not how much energy (in $\text{MWh}$) it actually produces over a year. A $100\ \text{MW}$ geothermal plant runs near full output day and night except during scheduled maintenance, whereas a $100\ \text{MW}$ solar PV plant produces zero power at night and peaks only near solar noon. Comparing plants on equal energy footing requires **capacity factor** and **availability factor** *(Masters Ch. 1, p. 16; [[Variable Load Problems]])*.

> [!info] Capacity factor ($\text{CF}$)
> The **capacity factor** is the ratio of the actual electrical energy generated over a period (usually one year, $8{,}760\ \text{h}$) to the maximum energy the plant could have produced if it ran continuously at its rated nameplate capacity $P_{\text{rated}}$ *(Masters Ch. 1, p. 16; [[Variable Load Problems]])*.
>
> Formula: $\text{CF} = \frac{E_{\text{actual}}}{P_{\text{rated}} \times T} = \frac{P_{\text{avg}}}{P_{\text{rated}}}$
>
> Units: dimensionless (expressed as a decimal or percentage, $0\%$ to $100\%$).
>
> Example: a $25\ \text{MW}$ solar farm generating $41{,}610\ \text{MWh/yr}$ has $\text{CF} = 41{,}610 / (25 \times 8{,}760) = 0.190 = 19.0\%$.

> [!info] Availability factor ($\text{AF}$) and Equivalent Full-Load Hours ($\text{EFLH}$)
> **Availability factor** is the fraction of total time in a period that a plant is mechanically and electrically ready to generate power (whether or not it is dispatched): $\text{AF} = t_{\text{avail}} / T$.
> **Equivalent Full-Load Hours ($\text{EFLH}$)** is the number of hours per year the plant would have to run at $100\%$ rated capacity to produce its actual annual energy: $\text{EFLH} = 8{,}760 \times \text{CF}$ (in $\text{h/yr}$) *(Masters Ch. 1, p. 17)*.

> [!tip] Quick fact
> A solar PV array can have an **availability factor of 98% to 99%** (hardware is healthy for nearly all 8,760 hours in a year) while having a **capacity factor of only 16% to 21%** (limited by nighttime darkness and cloud cover). Never confuse equipment availability with resource capacity factor.

| Technology (Philippine Utility Context) | Typical Capacity Factor ($\text{CF}$) | Equivalent Full-Load Hours ($\text{h/yr}$) | Primary Limiting Factor |
|---|---|---|---|
| **Geothermal (baseload)** | $75\%\text{--}90\%$ | $6{,}570\text{--}7{,}884$ | Well decline, silica scaling, scheduled turbine overhaul |
| **Coal thermal (baseload)** | $65\%\text{--}80\%$ | $5{,}694\text{--}7{,}008$ | Forced boiler/tube outages, planned maintenance, dispatch |
| **Natural gas (CCGT)** | $55\%\text{--}75\%$ | $4{,}818\text{--}6{,}570$ | Mid-merit/baseload dispatch and fuel supply |
| **Hydropower (reservoir / run-of-river)** | $35\%\text{--}55\%$ | $3{,}066\text{--}4{,}818$ | Dry-season rainfall (El Nino) and irrigation releases |
| **Onshore wind (Ilocos / Rizal / Guimaras)** | $25\%\text{--}38\%$ | $2{,}190\text{--}3{,}329$ | Amihan/Habagat monsoon seasonality and wind shear |
| **Utility solar PV (fixed tilt)** | $16\%\text{--}21\%$ | $1{,}402\text{--}1{,}840$ | Diurnal cycle, monsoon cloud cover, cell temperature derating |

> [!example] Worked Example 4. Equivalent installed capacity for equal annual energy
> A provincial grid needs $150.0\ \text{GWh/yr}$ of clean electricity. Compute the required installed nameplate capacity (in $\text{MW}$) and equivalent full-load hours ($\text{EFLH}$) if the energy is supplied by:
> (a) utility-scale solar PV with $\text{CF}_{\text{PV}} = 18\%$; or
> (b) a baseload geothermal power plant with $\text{CF}_{\text{geo}} = 85\%$.
> Also find the ratio of required solar PV capacity to geothermal capacity.
>
> **Basis:** Standard non-leap year $T = 8{,}760\ \text{h/yr}$; $1\ \text{GWh} = 1{,}000\ \text{MWh}$.
>
> **Step 1 (Solar PV EFLH and installed capacity)**
> $$\text{EFLH}_{\text{PV}} = 8{,}760\ \text{h/yr} \times \text{CF}_{\text{PV}}$$
> $\text{EFLH}_{\text{PV}} = 8{,}760\ \text{h/yr} \times 0.18 = 1{,}576.8\ \text{h/yr}$
> $$P_{\text{PV}} = \frac{E_{\text{annual}}}{\text{EFLH}_{\text{PV}}}$$
> $P_{\text{PV}} = \frac{150{,}000\ \text{MWh/yr}}{1{,}576.8\ \text{h/yr}} = 95.13\ \text{MW}$
>
> **Step 2 (Geothermal EFLH and installed capacity)**
> $\text{EFLH}_{\text{geo}} = 8{,}760\ \text{h/yr} \times 0.85 = 7{,}446.0\ \text{h/yr}$
> $P_{\text{geo}} = \frac{150{,}000\ \text{MWh/yr}}{7{,}446.0\ \text{h/yr}} = 20.15\ \text{MW}$
>
> **Step 3 (Capacity ratio)**
> $\frac{P_{\text{PV}}}{P_{\text{geo}}} = \frac{95.13\ \text{MW}}{20.15\ \text{MW}} = \frac{0.85}{0.18} = 4.72$
>
> > [!success] Answer
> > **(a) Solar PV:** $\text{EFLH} = 1{,}576.8\ \text{h/yr}$, required capacity = **$95.13\ \text{MW}$**.
> > **(b) Geothermal:** $\text{EFLH} = 7{,}446.0\ \text{h/yr}$, required capacity = **$20.15\ \text{MW}$**.
> > Solar PV requires **$4.72\times$** the nameplate capacity of geothermal to produce the same annual energy.

---

## 6. Levelized Cost of Energy (LCOE) and renewable project economics

Comparing a solar farm against a diesel generator solely by upfront capital cost ($\text{PHP/kW}$) is misleading because the solar farm buys all of its energy equipment upfront and pays zero fuel for 25 years, whereas the diesel plant costs less to build initially but burns expensive fuel every hour it runs. **Levelized Cost of Energy (LCOE)** places all technologies on a single life-cycle basis by converting every capital, operating, and fuel expenditure over the plant's lifetime into an equivalent constant cost per kilowatt-hour generated *(Masters Ch. 9, pp. 421-432; [[Power Plant Economics]])*.

> [!info] Levelized Cost of Energy ($\text{LCOE}$)
> **LCOE** is the net present value of all lifetime plant costs (capital, fixed and variable O&M, and fuel) divided by the discounted lifetime electrical energy output *(Masters Ch. 9, p. 425)*:
>
> $$\text{LCOE} = \frac{\sum_{t=0}^{n} \frac{I_t + M_t + F_t}{(1+i)^t}}{\sum_{t=1}^{n} \frac{E_t}{(1+i)^t}}$$
>
> When annual energy output $E_t = E_{\text{annual}}$, fixed O&M, and fuel costs are constant each year (in real terms), the discounted sum simplifies cleanly through the **Capital Recovery Factor ($\text{CRF}$)**:
>
> $$\text{LCOE} = \frac{\text{CAPEX} \cdot \text{CRF} + \text{FOM}}{8{,}760 \cdot \text{CF}} + \text{VOM} + \text{Fuel Cost per kWh}$$
>
> where $\text{CRF} = \frac{i(1+i)^n}{(1+i)^n - 1}$, $\text{CAPEX}$ is specific overnight capital cost ($\text{PHP/kW}$), $\text{FOM}$ is annual fixed O&M ($\text{PHP/kW}\cdot\text{yr}$), $\text{VOM}$ is variable O&M ($\text{PHP/kWh}$), $i$ is the real discount rate (decimal), $n$ is project life (years), and $\text{Fuel Cost per kWh} = \text{HR} \times C_{\text{fuel}} = \frac{3.6\ \text{MJ/kWh}}{\eta_{\text{th}}} \times C_{\text{fuel}}$.
>
> Units: $\text{PHP/kWh}$ (or $\text{USD/MWh}$).

> [!tip] Quick fact
> For zero-fuel renewables (solar PV, wind, hydro), $\text{VOM}$ and fuel cost are near zero, so **$\text{LCOE}$ scales inversely with capacity factor ($\text{LCOE} \propto 1/\text{CF}$)**. Doubling the capacity factor of a solar or wind site cuts its LCOE nearly in half.

![[re-fw-04-lcoe-sensitivity-cf.webp|540]]
*LCOE sensitivity to capacity factor at an 8% real discount rate for utility solar PV, onshore wind, geothermal, coal thermal, and diesel generation. Zero-fuel renewables drop steeply with higher CF, while diesel remains pinned near its high fuel-cost floor.*

> [!example] Worked Example 5. LCOE comparison: utility solar PV versus missionary diesel plant
> Compare the real Levelized Cost of Energy (in $\text{PHP/kWh}$) at a real discount rate of $i = 8\%$ for two Philippine power options:
> **(a) Utility-scale Solar PV:** $\text{CAPEX} = \text{PHP } 48{,}000/\text{kW}$, $\text{FOM} = \text{PHP } 750/(\text{kW}\cdot\text{yr})$, $\text{VOM} = 0$, fuel cost $= 0$, lifetime $n = 25\ \text{yr}$, capacity factor $\text{CF} = 19\%$.
> **(b) Off-grid Diesel Generator Plant:** $\text{CAPEX} = \text{PHP } 55{,}000/\text{kW}$, $\text{FOM} = \text{PHP } 1{,}500/(\text{kW}\cdot\text{yr})$, $\text{VOM} = \text{PHP } 0.65/\text{kWh}$, lifetime $n = 20\ \text{yr}$, $\text{CF} = 50\%$, net plant heat rate $\text{HR} = 9.5\ \text{MJ/kWh}$, diesel price $= \text{PHP } 58.00/\text{L}$ with heating value $38.6\ \text{MJ/L}$.
>
> **Basis:** Constant real annual cash flows and energy output; $T = 8{,}760\ \text{h/yr}$.
>
> **Part (a) Utility Solar PV**
> $$\text{CRF}_{\text{PV}} = \frac{i(1+i)^n}{(1+i)^n - 1}$$
> $\text{CRF}_{\text{PV}} = \frac{0.08(1.08)^{25}}{(1.08)^{25} - 1} = \frac{0.08(6.848475)}{5.848475} = 0.093679\ \text{yr}^{-1}$
> $E_{\text{ann,PV}} = 8{,}760\ \text{h/yr} \times 0.19 = 1{,}664.4\ \text{kWh}/(\text{kW}\cdot\text{yr})$
> $\text{LCOE}_{\text{PV,cap}} = \frac{\text{PHP } 48{,}000/\text{kW} \times 0.093679\ \text{yr}^{-1}}{1{,}664.4\ \text{kWh}/(\text{kW}\cdot\text{yr})} = \text{PHP } 2.702/\text{kWh}$
> $\text{LCOE}_{\text{PV,FOM}} = \frac{\text{PHP } 750/(\text{kW}\cdot\text{yr})}{1{,}664.4\ \text{kWh}/(\text{kW}\cdot\text{yr})} = \text{PHP } 0.451/\text{kWh}$
> $\text{LCOE}_{\text{PV}} = 2.702 + 0.451 = \text{PHP } 3.15/\text{kWh}$
>
> **Part (b) Off-grid Diesel Plant**
> $\text{CRF}_{\text{d}} = \frac{0.08(1.08)^{20}}{(1.08)^{20} - 1} = \frac{0.08(4.660957)}{3.660957} = 0.101852\ \text{yr}^{-1}$
> $E_{\text{ann,d}} = 8{,}760\ \text{h/yr} \times 0.50 = 4{,}380.0\ \text{kWh}/(\text{kW}\cdot\text{yr})$
> $C_{\text{fuel}} = \frac{\text{PHP } 58.00/\text{L}}{38.6\ \text{MJ/L}} = \text{PHP } 1.5026/\text{MJ}$
> $\text{Fuel Cost per kWh} = 9.5\ \text{MJ/kWh} \times \text{PHP } 1.5026/\text{MJ} = \text{PHP } 14.275/\text{kWh}$
> $\text{LCOE}_{\text{d,cap}} = \frac{\text{PHP } 55{,}000/\text{kW} \times 0.101852\ \text{yr}^{-1}}{4{,}380.0\ \text{kWh}/(\text{kW}\cdot\text{yr})} = \text{PHP } 1.279/\text{kWh}$
> $\text{LCOE}_{\text{d,FOM}} = \frac{\text{PHP } 1{,}500/(\text{kW}\cdot\text{yr})}{4{,}380.0\ \text{kWh}/(\text{kW}\cdot\text{yr})} = \text{PHP } 0.342/\text{kWh}$
> $\text{LCOE}_{\text{d}} = 1.279 + 0.342 + 0.650 + 14.275 = \text{PHP } 16.55/\text{kWh}$
> $\text{Fuel share of diesel LCOE} = \frac{14.275}{16.546} \times 100\% = 86.3\%$
>
> > [!success] Answer
> > **(a) Utility Solar PV LCOE:** **$\text{PHP } 3.15/\text{kWh}$** ($85.7\%$ capital recovery, $14.3\%$ fixed O&M).
> > **(b) Off-grid Diesel LCOE:** **$\text{PHP } 16.55/\text{kWh}$** (**$86.3\%$** driven by fuel cost alone).

Note that LCOE measures **busbar generation cost** and does not include grid firming, battery storage, or transmission expansion costs needed to make intermittent solar dispatchable 24 hours a day.

---

## 7. Grid mix and Life-Cycle Assessment (LCA)

Environmental evaluation of power systems tracks both **operational emissions** (direct stack $\text{CO}_2$ per $\text{kWh}$ generated) and **full life-cycle emissions** (including mining, silicon/steel manufacturing, construction, operation, and end-of-life disposal). In the Philippines, coal still supplies over half of gross electricity generation, which gives the national grid a high operational carbon intensity and creates large $\text{CO}_2$ abatement per megawatt-hour of newly added renewable power.

![[re-fw-05-grid-mix-lca-emissions.webp|560]]
*Left: Luzon grid gross generation mix in 2025 showing coal (56.9%), natural gas (24.2%), and renewable energy (18.7% combined). Right: IPCC AR5 median lifecycle GHG emission intensities across power technologies. Data basis: DOE 2025 Power Statistics and IPCC AR5 Annex III.*

### 7.1 Philippine grid generation mix and carbon intensity

According to **DOE 2025 Power Statistics** for the Luzon grid (which accounts for over $70\%$ of Philippine electricity demand), coal supplied **$56.9\%$**, natural gas **$24.2\%$**, oil-based plants **$0.2\%$**, and renewable energy **$18.7\%$** combined (hydro $7.9\%$, geothermal $4.8\%$, solar $4.1\%$, wind $1.2\%$, biomass $0.7\%$) *(DOE 2025 Power Statistics)*.

> [!info] Carbon intensity and weighted-average grid emission factor ($I_{\text{CO}_2}$, $\text{EF}_{\text{grid}}$)
> **Carbon intensity** is the mass of carbon dioxide (or $\text{CO}_2$-equivalent greenhouse gases) emitted per unit of electrical energy produced. For a multi-technology grid, the **weighted-average grid emission factor** is the sum of each technology's generation share $w_k$ multiplied by its emission factor $\text{EF}_k$:
>
> $$\text{EF}_{\text{grid}} = \sum_{k} w_k \cdot \text{EF}_k$$
>
> Units: $\text{tCO}_2/\text{MWh}$, which is numerically identical to $\text{kg CO}_2/\text{kWh}$ ($1\ \text{tCO}_2/\text{MWh} = 1{,}000\ \text{kg}/1{,}000\ \text{kWh} = 1\ \text{kg CO}_2/\text{kWh}$).

> [!tip] Quick fact
> Published DOE Philippine National Grid Emission Factors (operating margin / combined margin benchmarks) sit near **$0.71\text{--}0.72\ \text{tCO}_2\text{e/MWh}$** for the **Luzon-Visayas grid** and **$0.78\text{--}0.82\ \text{tCO}_2\text{e/MWh}$** for the **Mindanao grid** (reflecting coal share in grid dispatch) *(DOE NGEF)*.

### 7.2 Life-Cycle Assessment (LCA) and net energy metrics

A wind turbine or solar panel emits zero $\text{CO}_2$ during operation, yet manufacturing steel towers, concrete foundations, and silicon wafers consumes energy and releases upstream greenhouse gases. **Life-Cycle Assessment (LCA)**, standardized under **ISO 14040 and ISO 14044**, quantifies environmental impacts from cradle to grave across four structured phases *(ISO 14040)*:

1. **Goal and Scope Definition:** Sets the system boundary (cradle-to-gate vs. cradle-to-grave) and functional unit (typically $1\ \text{kWh}$ of electricity delivered).
2. **Life-Cycle Inventory (LCI):** Catalogs all raw material inputs, energy inputs, and pollutant outputs across extraction, manufacturing, transport, operation, and decommissioning.
3. **Life-Cycle Impact Assessment (LCIA):** Converts inventory flows into impact categories such as Global Warming Potential ($\text{gCO}_2\text{e/kWh}$).
4. **Interpretation:** Evaluates sensitivity, uncertainty, and design improvements.

| Power Technology | IPCC AR5 Median Lifecycle GHG ($\text{gCO}_2\text{e/kWh}$) | Typical EROI | Typical EPBT (yr) |
|---|---|---|---|
| Coal (pulverized, without CCS) | $820$ | $15\text{--}30$ | $< 0.5$ |
| Natural Gas (CCGT, without CCS) | $490$ | $15\text{--}30$ | $< 0.5$ |
| Biomass (dedicated co-firing/standalone) | $230$ | $3\text{--}10$ | $0.5\text{--}2$ |
| Solar PV (utility-scale crystalline Si) | $48$ | $10\text{--}20$ | $1.0\text{--}2.5$ |
| Geothermal | $38$ | $10\text{--}20$ | $1.0\text{--}2.0$ |
| Hydropower | $24$ | $40\text{--}100+$ | $0.3\text{--}1.0$ |
| Nuclear | $12$ | $50\text{--}75$ | $0.5\text{--}1.0$ |
| Wind (onshore) | $11$ | $18\text{--}35$ | $0.5\text{--}1.0$ |

> [!info] Energy Return on Investment ($\text{EROI}$) and Energy Payback Time ($\text{EPBT}$)
> **EROI** is the ratio of total useful energy delivered by a system over its operating lifetime $n$ to the total embodied energy invested to manufacture, install, maintain, and decommission it:
>
> $$\text{EROI} = \frac{E_{\text{out,lifetime}}}{E_{\text{invested}}} = \frac{E_{\text{annual}} \times n}{E_{\text{invested}}}$$
>
> **Energy Payback Time ($\text{EPBT}$)** is the time required for the system to generate an amount of energy equal to its embodied energy investment:
>
> $$\text{EPBT} = \frac{E_{\text{invested}}}{E_{\text{annual}}} = \frac{n}{\text{EROI}} \qquad (\text{in years})$$

> [!example] Worked Example 6. Grid carbon intensity, displaced $\text{CO}_2$, EROI, and EPBT
> A regional grid has the following annual generation mix and direct operational emission factors: Coal $57\%$ ($0.950\ \text{tCO}_2/\text{MWh}$), Natural Gas $24\%$ ($0.420\ \text{tCO}_2/\text{MWh}$), Geothermal $5\%$ ($0.038\ \text{tCO}_2/\text{MWh}$), and Hydro/Solar/Wind combined $14\%$ ($0\ \text{tCO}_2/\text{MWh}$).
> (a) Compute the weighted-average operational grid emission factor (in $\text{tCO}_2/\text{MWh}$ and $\text{kg CO}_2/\text{kWh}$).
> (b) A new $25\ \text{MW}$ utility solar PV plant ($\text{CF} = 19\%$, lifetime $n = 25\ \text{yr}$) displaces average grid generation. Compute the annual $\text{CO}_2$ displaced (in $\text{tCO}_2/\text{yr}$).
> (c) If the solar plant's total cradle-to-grave embodied energy is $2.2\ \text{MWh}_{\text{e}}\text{-equiv}$ per $\text{kW}$ installed, compute its Energy Payback Time ($\text{EPBT}$) and Energy Return on Investment ($\text{EROI}$).
>
> **Basis:** $T = 8{,}760\ \text{h/yr}$; $1\ \text{tCO}_2/\text{MWh} = 1\ \text{kg CO}_2/\text{kWh}$.
>
> **Step 1 (Weighted-average grid emission factor)**
> $$\text{EF}_{\text{grid}} = \sum w_k \cdot \text{EF}_k$$
> $\text{EF}_{\text{grid}} = (0.57)(0.950) + (0.24)(0.420) + (0.05)(0.038) + (0.14)(0)$
> $\text{EF}_{\text{grid}} = 0.5415 + 0.1008 + 0.0019 + 0 = 0.6442\ \text{tCO}_2/\text{MWh} = 0.6442\ \text{kg CO}_2/\text{kWh}$
>
> **Step 2 (Solar PV annual generation and displaced $\text{CO}_2$)**
> $E_{\text{annual}} = 25\ \text{MW} \times 8{,}760\ \text{h/yr} \times 0.19 = 41{,}610.0\ \text{MWh/yr}$
> $m_{\text{CO}_2,\text{displaced}} = E_{\text{annual}} \times \text{EF}_{\text{grid}} = 41{,}610.0\ \text{MWh/yr} \times 0.6442\ \text{tCO}_2/\text{MWh} = 26{,}805.2\ \text{tCO}_2/\text{yr}$
>
> **Step 3 (Embodied energy, EPBT, and EROI)**
> $E_{\text{invested}} = 25{,}000\ \text{kW} \times 2.2\ \text{MWh/kW} = 55{,}000.0\ \text{MWh}$
> $\text{EPBT} = \frac{E_{\text{invested}}}{E_{\text{annual}}} = \frac{55{,}000.0\ \text{MWh}}{41{,}610.0\ \text{MWh/yr}} = 1.32\ \text{yr}$
> $\text{EROI} = \frac{E_{\text{annual}} \times n}{E_{\text{invested}}} = \frac{41{,}610.0 \times 25}{55{,}000.0} = \frac{25}{1.3218} = 18.91$
>
> > [!success] Answer
> > **(a)** Weighted grid emission factor = **$0.6442\ \text{tCO}_2/\text{MWh}$** ($0.6442\ \text{kg CO}_2/\text{kWh}$).
> > **(b)** Annual $\text{CO}_2$ displaced = **$26{,}805\ \text{tCO}_2/\text{yr}$**.
> > **(c)** $\text{EPBT} = \mathbf{1.32\ \text{yr}}$; $\text{EROI} = \mathbf{18.91}$.

---

## 8. Self-checks

> [!question]- 1. Why is $1\ \text{toe}$ equal to $11{,}630\ \text{kWh}_{\text{th}}$, and why does burning $1\ \text{toe}$ of fuel oil in a $35\%$ efficient power plant yield far less than $11{,}630\ \text{kWh}_{\text{e}}$?
> > [!success]- Answer
> > By IEA convention, $1\ \text{toe} = 41.868\ \text{GJ} = 41{,}868\ \text{MJ}$. Dividing by $3.6\ \text{MJ/kWh}$ gives $41{,}868 / 3.6 = 11{,}630\ \text{kWh}_{\text{th}}$ of thermal chemical energy. A $35\%$ efficient thermal plant converts only $0.35 \times 11{,}630 = 4{,}070.5\ \text{kWh}_{\text{e}}$ into busbar electricity; the remaining $65\%$ is rejected as waste heat in the condenser and stack.

> [!question]- 2. Under EPIRA (RA 9136), which two of the four power-industry sectors remain regulated monopolies and which two are competitive?
> > [!success]- Answer
> > **Transmission** (NGCP/TransCo) and **Distribution** (Meralco, private DUs, Electric Cooperatives) remain regulated franchise monopolies because duplicating parallel wires is economically wasteful. **Generation** and **Supply** (for contestable/GEOP customers) are competitive sectors; generation is explicitly declared not a public utility under Sec. 6.

> [!question]- 3. A commercial mall has a monthly average peak demand of $250\ \text{kW}$ and installs an $80\ \text{kW}$ rooftop solar PV system. Can it participate in RA 9513 Net Metering, GEOP, or both?
> > [!success]- Answer
> > It qualifies for **Net Metering** because its on-site RE capacity ($80\ \text{kW}$) is within the $100\ \text{kW}$ cap, and it also meets the **$100\ \text{kW}$ average peak demand floor** for **GEOP** to source its remaining imported electricity from a licensed RE Supplier (subject to ERC/DU interconnection and metering rules).

> [!question]- 4. An industrial plant uses $900{,}000\ \text{kWh/yr}$ of electricity and $20{,}000\ \text{L/yr}$ of diesel ($\text{HV} = 38.6\ \text{MJ/L}$). Why would an engineer who checks only the electric utility bill misclassify this facility under DOE DC2023-12-0037?
> > [!success]- Answer
> > On electricity alone ($900{,}000\ \text{kWh/yr}$), the plant looks like a **Type 1 DE** ($\le 1{,}000{,}000\ \text{kWh/yr}$ under DC2023-12-0037). Adding the diesel energy ($20{,}000 \times 38.6 / 3.6 = 214{,}444\ \text{kWh}_{\text{equiv}}$) brings the total to $1{,}114{,}444\ \text{kWh}_{\text{equiv}}/\text{yr}$. That total places the plant in **Type 2 DE** and requires a **CEM** instead of a CECO.

> [!question]- 5. A solar PV plant has an LCOE of $\text{PHP } 3.15/\text{kWh}$ at $\text{CF} = 19\%$ with zero variable and fuel costs. What happens to its LCOE if the same hardware is moved to a site with double the capacity factor ($38\%$)?
> > [!success]- Answer
> > Because $\text{VOM} = 0$ and fuel cost $= 0$, $\text{LCOE} = (\text{CAPEX}\cdot\text{CRF} + \text{FOM}) / (8{,}760 \cdot \text{CF})$. Doubling $\text{CF}$ cuts the LCOE exactly in half, from $\text{PHP } 3.15/\text{kWh}$ to **$\text{PHP } 1.58/\text{kWh}$**.

> [!question]- 6. What is the Capital Recovery Factor ($\text{CRF}$) at $i = 10\%$ over $n = 20\ \text{years}$, and what does a higher discount rate $i$ do to solar PV relative to a diesel generator?
> > [!success]- Answer
> > $\text{CRF} = \frac{0.10(1.10)^{20}}{(1.10)^{20} - 1} = 0.11746\ \text{yr}^{-1}$. A higher discount rate increases $\text{CRF}$, penalizing **capital-intensive zero-fuel plants** (solar PV, wind, hydro, geothermal) much more heavily than fuel-dominated diesel plants whose LCOE is governed mostly by ongoing fuel purchases.

> [!question]- 7. A wind turbine has an Energy Payback Time ($\text{EPBT}$) of $2.0\ \text{yr}$ and an operating lifetime of $25\ \text{yr}$. What is its Energy Return on Investment ($\text{EROI}$)?
> > [!success]- Answer
> > $\text{EROI} = n / \text{EPBT} = 25\ \text{yr} / 2.0\ \text{yr} = \mathbf{12.5}$. Over its lifetime, the turbine returns $12.5$ units of electrical energy for every $1$ unit of energy invested to manufacture, install, and decommission it.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Primary energy and fuel-equivalence conversions
- **Spot it:** Gives $\text{GWh}$ or $\text{MWh}$ of electricity plus plant thermal efficiency $\eta_{\text{th}}$ and asks for primary energy in $\text{GJ}$, $\text{toe}$, $\text{BOE}$, or fuel mass (tonnes).
- **3-Minute Steps:**
  1. Convert electrical energy to $\text{GJ}$: $E_{\text{elec,GJ}} = E_{\text{MWh}} \times 3.6$.
  2. Divide by net plant efficiency $\eta_{\text{th}}$ to get primary fuel energy $E_{\text{prim,GJ}}$.
  3. Divide by $41.868\ \text{GJ/toe}$ for $\text{toe}$, or divide by $\text{HHV}$ ($\text{GJ/t}$) for fuel mass.
- **Traps & conventions:** Never divide by $\eta_{\text{th}}$ when applying IEA 1:1 accounting to hydro, wind, or solar PV; keep $\text{kWh}_{\text{e}}$ and $\text{kWh}_{\text{th}}$ separate.
- **Sanity check:** For a $33\%\text{--}40\%$ thermal plant, primary energy must be $2.5\times$ to $3.0\times$ the electrical energy output.

### Pattern 2: RA 9513 Net Metering and RPS REC obligations
- **Spot it:** Rooftop PV $\le 100\ \text{kW}$ with retail tariff vs. blended generation credit, or DU annual sales ($\text{MWh}$) with RPS annual increment ($1\%$ or $2.52\%$).
- **3-Minute Steps:**
  1. Split PV generation into $E_{\text{self}}$ (avoids full retail rate) and $E_{\text{export}}$ (credited at blended generation rate).
  2. Compute $E_{\text{import}} = E_{\text{load}} - E_{\text{self}}$, then $\text{Bill}_{\text{net}} = E_{\text{import}} \cdot R_{\text{retail}} - E_{\text{export}} \cdot R_{\text{gen}}$.
  3. For RPS: $\text{RECs} = \text{RPS\%} \times E_{\text{sales,MWh}}$ ($1\ \text{REC} = 1\ \text{MWh}$).
- **Traps & conventions:** Exported Net Metering power is credited at the **blended generation charge**, not the all-in retail rate; GEOP ($100\ \text{kW}$) is a peak-demand floor rather than a generator cap.
- **Sanity check:** Net bill must be lower than baseline bill, and export credit per $\text{kWh}$ must be lower than retail tariff.

### Pattern 3: RA 11285 Designated Establishment classification
- **Spot it:** Annual electricity ($\text{kWh}$) plus diesel, bunker oil, or LPG consumption ($\text{L}$ or $\text{kg}$), asking for Type 1 / Type 2 / Type 3 and required officer (CECO vs. CEM).
- **3-Minute Steps:**
  1. Convert all fuel volumes/masses to $\text{MJ}$, then divide by $3.6\ \text{MJ/kWh}$ to get $E_{\text{fuel,kWh}}$.
  2. Add $E_{\text{total}} = E_{\text{elec}} + E_{\text{fuel,kWh}}$.
  3. Check the active band (2019 statute: $500\text{k}\text{--}4\text{M}$ Type 1, $>4\text{M}$ Type 2; 2024 industrial DC2023-12-0037: $50\text{k}\text{--}1\text{M}$ Type 1, $1\text{M}\text{--}8\text{M}$ Type 2, $>8\text{M}$ Type 3).
- **Traps & conventions:** Omitting standby generator or boiler fuel from $E_{\text{total}}$; confusing RA 11285 ($\text{kWh/yr}$) with RA 8495 plant staffing ($\text{kW}$ installed).
- **Sanity check:** $1\ \text{L}$ of diesel equals roughly $10.7\ \text{kWh}_{\text{equiv}}$, so $10{,}000\ \text{L}$ adds about $107{,}000\ \text{kWh}_{\text{equiv}}$.

### Pattern 4: Capacity factor and equivalent plant sizing
- **Spot it:** Target annual energy ($\text{GWh/yr}$ or $\text{MWh/yr}$) and capacity factor $\text{CF}$, asking for installed $\text{MW}$ or ratio of capacities.
- **3-Minute Steps:**
  1. Compute $\text{EFLH} = 8{,}760 \times \text{CF}$.
  2. Compute $P_{\text{rated}} = E_{\text{annual}} / \text{EFLH}$ (matching $\text{MWh}$ to $\text{MW}$).
  3. For two plants delivering equal annual energy: $P_1 / P_2 = \text{CF}_2 / \text{CF}_1$.
- **Traps & conventions:** Using $8{,}760\ \text{h/yr}$ (standard year) vs. $8{,}784$ (leap year); confusing $\text{kW}$ with $\text{kWh}$.
- **Sanity check:** For solar PV ($\text{CF} \approx 18\%\text{--}20\%$), $1\ \text{MW}$ yields roughly $1{,}600\text{--}1{,}750\ \text{MWh/yr}$.

### Pattern 5: LCOE and grid carbon intensity
- **Spot it:** CAPEX ($\text{PHP/kW}$), FOM, VOM, discount rate $i$, lifetime $n$, $\text{CF}$, and heat rate $\text{HR}$; or grid mix shares with emission factors.
- **3-Minute Steps:**
  1. Compute $\text{CRF} = \frac{i(1+i)^n}{(1+i)^n - 1}$.
  2. Divide $(\text{CAPEX}\cdot\text{CRF} + \text{FOM})$ by $(8{,}760 \cdot \text{CF})$, then add $\text{VOM}$ and $\text{HR} \cdot C_{\text{fuel}}$.
  3. For grid emissions: $\text{EF}_{\text{grid}} = \sum w_k \text{EF}_k$; displaced $\text{CO}_2 = E_{\text{annual}} \cdot \text{EF}_{\text{grid}}$; $\text{EPBT} = E_{\text{inv}} / E_{\text{annual}}$; $\text{EROI} = n / \text{EPBT}$.
- **Traps & conventions:** Mixing $\text{PHP/MWh}$ with $\text{PHP/kWh}$; putting $\text{CAPEX}$ directly without multiplying by $\text{CRF}$; forgetting that $1\ \text{tCO}_2/\text{MWh} = 1\ \text{kg CO}_2/\text{kWh}$.
- **Sanity check:** Utility solar LCOE in the Philippines sits near $\text{PHP } 3\text{--}5/\text{kWh}$, diesel near $\text{PHP } 15\text{--}20/\text{kWh}$, and Philippine grid $\text{EF}$ near $0.65\text{--}0.80\ \text{tCO}_2/\text{MWh}$.

---

## Appendix A. Formula sheet

| Category | Relation | Symbols & Units |
|---|---|---|
| **Energy conversions** | $1\ \text{kWh} = 3.6\ \text{MJ} = 3{,}412.14\ \text{Btu}$ | $\text{kWh}$, $\text{MJ}$, $\text{Btu}$ |
| **Fuel equivalence** | $1\ \text{toe} = 41.868\ \text{GJ} = 11{,}630\ \text{kWh}_{\text{th}}$ | $\text{toe}$ (tonne of oil equivalent) |
| **Primary thermal input** | $E_{\text{prim}} = E_{\text{elec}} / \eta_{\text{th}}$ | $E$ ($\text{GJ}$ or $\text{MWh}$), $\eta_{\text{th}}$ (decimal) |
| **RA 9513 Net Metering bill** | $\text{Bill}_{\text{net}} = (E_{\text{load}} - E_{\text{self}})R_{\text{retail}} - E_{\text{export}}R_{\text{gen}}$ | $E$ ($\text{kWh}$), $R$ ($\text{PHP/kWh}$) |
| **RA 9513 RPS RECs** | $\Delta\text{RECs} = \text{RPS}_{\text{inc}} \times E_{\text{sales,MWh}}$ | $1\ \text{REC} = 1\ \text{MWh}$ |
| **RA 11285 DE total energy** | $E_{\text{total}} = E_{\text{elec}} + \frac{V_{\text{fuel}}\cdot\text{HV}_{\text{fuel}}}{3.6}$ | $E$ ($\text{kWh}_{\text{equiv}}/\text{yr}$), $\text{HV}$ ($\text{MJ/L}$) |
| **Capacity factor** | $\text{CF} = \frac{E_{\text{actual}}}{P_{\text{rated}} \times 8{,}760} = \frac{P_{\text{avg}}}{P_{\text{rated}}}$ | $E$ ($\text{MWh/yr}$), $P$ ($\text{MW}$) |
| **Availability factor** | $\text{AF} = t_{\text{avail}} / T$ | $t_{\text{avail}}, T$ ($\text{h}$) |
| **Equivalent full-load hours** | $\text{EFLH} = 8{,}760 \times \text{CF}$ | $\text{EFLH}$ ($\text{h/yr}$) |
| **Capital Recovery Factor** | $\text{CRF} = \frac{i(1+i)^n}{(1+i)^n - 1}$ | $i$ (discount rate), $n$ ($\text{yr}$), $\text{CRF}$ ($\text{yr}^{-1}$) |
| **Annualized LCOE** | $\text{LCOE} = \frac{\text{CAPEX}\cdot\text{CRF} + \text{FOM}}{8{,}760\cdot\text{CF}} + \text{VOM} + \text{HR}\cdot C_{\text{fuel}}$ | $\text{CAPEX}$ ($\text{PHP/kW}$), $\text{FOM}$ ($\text{PHP/kW}\cdot\text{yr}$), $\text{LCOE}$ ($\text{PHP/kWh}$) |
| **Weighted grid emission factor** | $\text{EF}_{\text{grid}} = \sum_k w_k \cdot \text{EF}_k$ | $w_k$ (share), $\text{EF}_k$ ($\text{tCO}_2/\text{MWh}$) |
| **Displaced $\text{CO}_2$** | $m_{\text{CO}_2} = E_{\text{RE}} \times \text{EF}_{\text{grid}}$ | $m_{\text{CO}_2}$ ($\text{tCO}_2/\text{yr}$), $E_{\text{RE}}$ ($\text{MWh/yr}$) |
| **Energy Payback Time** | $\text{EPBT} = E_{\text{invested}} / E_{\text{annual}}$ | $\text{EPBT}$ ($\text{yr}$) |
| **Energy Return on Investment** | $\text{EROI} = (E_{\text{annual}} \times n) / E_{\text{invested}} = n / \text{EPBT}$ | dimensionless |

---

## Appendix B. Board traps

1. **Treating electricity as primary energy.** Electricity is always a secondary energy carrier; primary energy is the raw coal, natural gas, solar radiation, wind, or hydraulic head before conversion.
2. **Mixing $\text{kWh}_{\text{th}}$ and $\text{kWh}_{\text{e}}$.** Converting $1\ \text{toe} = 11{,}630\ \text{kWh}_{\text{th}}$ does not mean $1\ \text{toe}$ yields $11{,}630\ \text{kWh}$ of electricity; you must multiply by thermal plant efficiency ($\approx 35\%\text{--}40\%$).
3. **Assuming generation is a public utility under EPIRA.** Section 6 of RA 9136 explicitly declares generation competitive and not a public utility; only transmission and distribution are franchise monopolies.
4. **Confusing FIT with Net Metering.** FIT pays a fixed 20-year rate to utility-scale RE developers funded by FIT-All; residential/commercial rooftop solar ($\le 100\ \text{kW}$) uses Net Metering bill credits at the DU's blended generation rate.
5. **Swapping the two $100\ \text{kW}$ RA 9513 limits.** Net Metering caps *on-site generator capacity* at $\le 100\ \text{kW}$; GEOP sets a *monthly average peak demand* floor of $\ge 100\ \text{kW}$.
6. **Using the old 1% RPS increment when current DOE rules apply.** DOE DC2022-09-0030 raised the annual on-grid RPS increment from $1.0\%$ to $2.52\%$ starting in 2023.
7. **Forgetting fuel consumption in RA 11285 DE classification.** Total annual energy consumption sums grid electricity *and* all petroleum/boiler fuels converted to $\text{kWh}_{\text{equiv}}$.
8. **Mixing 2019 RA 11285 bands with 2024 DOE DC2023-12-0037 bands.** Under the 2019 text, $1.2\ \text{GWh/yr}$ is Type 1 (CECO); under the 2024 industrial circular, it is Type 2 (CEM). State which table governs.
9. **Confusing RA 11285 ($\text{kWh/yr}$) with RA 8495 ($\text{kW}$).** RA 11285 classifies facilities by annual energy consumption ($\text{kWh/yr}$); RA 8495 staffs mechanical plants by installed power capacity ($\text{kW}$ or $\text{hp}$).
10. **Confusing availability factor with capacity factor.** A solar plant can have $99\%$ hardware availability yet only $19\%$ capacity factor because the sun does not shine at night.
11. **Dividing CAPEX by lifetime $n$ instead of multiplying by CRF.** Ignoring the time value of money ($i > 0$) severely understates the LCOE of capital-intensive renewables (at $i = 8\%$ and $n = 25\ \text{yr}$, $\text{CRF} = 0.0937$ vs. $1/25 = 0.0400$).
12. **Assuming zero lifecycle emissions for solar or wind.** Operational stack emissions are zero, but cradle-to-grave IPCC AR5 medians are $48\ \text{gCO}_2\text{e/kWh}$ for utility solar PV and $11\ \text{gCO}_2\text{e/kWh}$ for onshore wind.

---

## Appendix C. Source index

### Statutory and textbook mapping

| Source | Scope / Sections Cited | Pack Section(s) |
|---|---|---|
| **RA 7638** (DOE Act of 1992) | Sec. 5 (DOE mandate and planning) | Section 2.2 |
| **RA 9136** (EPIRA of 2001) | Secs. 5, 6, 38, 70 (4 sectors, ERC, NPC-SPUG) | Sections 2.1, 2.2 |
| **RA 9367** (Biofuels Act of 2006) | Bioethanol / biodiesel blending mandates | Section 2.2 |
| **RA 9513** (Renewable Energy Act of 2008) | Secs. 1–2, 6–10, 15, 27 (FIT, RPS, REM, GEOP, Net Metering, incentives, NREB) | Sections 3.1, 3.2; Worked Example 2 |
| **DOE DC2022-09-0030, DC2022-10-0031, DC2022-11-0034; ERC Res. 08 s. 2021** | RPS $2.52\%$ increment, preferential dispatch, $100\%$ foreign equity, GEOP $100\ \text{kW}$ rule | Section 3.1; Footnotes |
| **DOE NREP 2020-2040 & 2025 Power Statistics** | $35\%$ (2030) / $50\%$ (2040) targets; Luzon 2025 generation mix; NGEF | Sections 3.3, 7.1 |
| **RA 11285** (EEC Act of 2019) & **DOE DC2023-12-0037** | Secs. 3, 4, 14–19, 21; DE bands (2019 vs. 2024), CECO/CEM/CEA, MEP, PELP | Sections 4.1, 4.2; Worked Example 3 |
| **Masters (2e) Ch. 1, 9; Boyle (3e) Ch. 1** | Primary/secondary energy, units, CF, EFLH, CRF, LCOE | Sections 1, 5, 6; Worked Examples 1, 4, 5 |
| **ISO 14040/14044; IPCC AR5 (Annex III, p. 1335)** | LCA four phases, lifecycle GHG medians, EROI, EPBT | Section 7.2; Worked Example 6 |

### Figure inventory

| Figure File | Section | Source / Data Basis |
|---|---|---|
| `re-fw-01-energy-conversion-chain.webp` | Section 1 | Drawn from IEA primary-to-useful energy accounting chain (36% coal vs. direct renewable) |
| `re-fw-02-ph-power-sector-architecture.webp` | Section 2 | Drawn from EPIRA (RA 9136, Sec. 5), RA 9513, and DOE/ERC institutional mandates |
| `re-fw-03-ra9513-mechanisms-nrep.webp` | Section 3 | Drawn from RA 9513 (Secs. 6–10), DOE NREP 2020-2040, and DOE 2025 Power Statistics |
| `re-fw-04-lcoe-sensitivity-cf.webp` | Section 6 | Computed in Python at $i = 8\%$ real discount rate from Worked Example 5 parameters |
| `re-fw-05-grid-mix-lca-emissions.webp` | Section 7 | Drawn from DOE 2025 Power Statistics (Luzon grid) and IPCC AR5 Annex III medians |

[^toe-def]: The International Energy Agency (IEA) defines $1\ \text{toe} = 10^7\ \text{kcal}_{\text{IT}} = 41.868\ \text{GJ} = 11{,}630\ \text{kWh}_{\text{th}}$ by convention. Older petroleum tables occasionally use $42.0\ \text{GJ/toe}$ or $41.87\ \text{GJ/toe}$, which changes $\text{toe}$ figures by less than $0.3\%$.
[^rps-increment]: The original 2017 DOE RPS On-Grid Rules (DC2017-12-0015) set the minimum annual RPS increment at $1.0\%$ per year. DOE Department Circular **DC2022-09-0030** raised the annual increment to **$2.52\%$** starting in 2023 to align utility procurement with the NREP 2030 ($35\%$) target.
[^geop-vs-nm]: Under RA 9513 Sec. 10, Net Metering applies to distributed RE facilities with installed capacity **up to $100\ \text{kW}$**. Under ERC Resolution No. 08, Series of 2021 (implementing RA 9513 Sec. 9), GEOP eligibility begins at a **monthly average peak demand of $100\ \text{kW}$ and above** over the preceding 12 months.
[^foreign-equity]: Previously, Sec. 19 of the RA 9513 IRR (DC2009-05-0008) capped foreign equity in RE projects at $40\%$ under the 1987 Constitution's natural-resource rule. Following a September 2022 Department of Justice opinion distinguishing kinetic/radiant resources from exhaustible minerals, **DOE DC2022-11-0034** amended the IRR to allow **$100\%$ foreign ownership** in solar, wind, hydro, and ocean energy projects (geothermal steam fields retain separate constitutional treatment).
[^de-reclass]: The original **RA 11285 (2019)** defined Type 1 DEs as $500{,}000$ to $4{,}000{,}000\ \text{kWh/yr}$ and Type 2 DEs as $>4{,}000{,}000\ \text{kWh/yr}$. Pursuant to its statutory adjustment authority, the DOE issued **DC2023-12-0037** (industrial sector, effective January 2024), reclassifying industrial facilities into Others ($\le 50{,}000\ \text{kWh/yr}$), Type 1 ($50{,}001$ to $1{,}000{,}000\ \text{kWh/yr}$), Type 2 ($1{,}000{,}001$ to $8{,}000{,}000\ \text{kWh/yr}$), and Type 3 ($>8{,}000{,}000\ \text{kWh/yr}$). Board questions drawn from 2019–2023 review notes may expect the original bands; current plant compliance follows the 2024 circulars.
