---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Renewable Energy and Energy Management
topic: "Energy management & auditing"
subtopic:
  - Energy audits, ISO 50001 & PSVARE
  - Industrial & building energy conservation
concepts:
  - ASHRAE Standard 211 energy audit levels (Level 1, Level 2, Level 3)
  - Philippine Energy Efficiency and Conservation Act (RA 11285) and DOE DC2023-12-0037
  - ISO 50001:2018 Energy Management System (PDCA, EnB, EnPI, SEU, CUSUM)
  - Energy Use Intensity (EUI) and Specific Energy Consumption (SEC)
  - Financial evaluation of ECMs (SPP, ROI, NPV, IRR, SIR, LCC, IPMVP M&V)
  - Building envelope thermal performance (OTTV, RTTV, U-value, SHGC, WWR)
  - PSVARE and Philippine Green Building Code lighting (LPD) and HVAC efficiency
  - VFD retrofits on centrifugal pumps and fans (affinity laws)
  - High-efficiency electric motors (IEC 60034-30-1 IE1 to IE4) and motor loading
  - Power factor correction (kVAR capacitor sizing) and electrical demand management
  - Compressed air leak losses, discharge pressure reduction and intake cooling
  - Thermal utility conservation (steam traps, condensate return and flash steam recovery)
  - Cogeneration (CHP) and trigeneration (CCHP) efficiency and Fuel Energy Saving Ratio
sources:
  - "Republic Act No. 11285 (Energy Efficiency and Conservation Act of 2019), Sec. 4, 19-22; DOE DC2023-12-0037"
  - "ASHRAE Standard 211-2018, Standard for Commercial Building Energy Audits, Sec. 3-5"
  - "ISO 50001:2018, Energy Management Systems: Requirements with Guidance for Use, Clauses 4-10"
  - "DPWH Philippine Green Building Code (PD 1096 Referral Code, 2015) & 2010 PSVARE Standards"
  - "Turner, W. C. & Doty, S., Energy Management Handbook, 8th ed., Ch. 3, 5, 11, 13, 18"
  - "Capehart, B. L., Turner, W. C. & Kennedy, W. J., Guide to Energy Management, 8th ed., Ch. 2, 4, 6, 8, 10"
  - "Cengel, Y. A. & Boles, M. A., Thermodynamics: An Engineering Approach, 8e SI, Ch. 10 & Table A-5 (IAPWS-IF97)"
  - "US DOE Advanced Manufacturing Office, Improving Motor, Pumping, Fan, Compressed Air and Steam System Performance"
status: unread
board-subject: PIPE
tags:
  - renewable-energy-and-energy-management
  - energy-management-and-auditing
  - reading-pack
semester: 3rd Year - 2nd Semester
needs:
  - "[[Power Plant Economics]]"
  - "[[Vapor Compression Refrigeration]]"
  - "[[Psychrometrics and Air Conditioning Processes]]"
---

# Energy management and auditing

> [!abstract] Overview
> - **Section 1** establishes the regulatory and management framework for energy auditing: ASHRAE Standard 211 Levels 1, 2, and 3, the Philippine Energy Efficiency and Conservation Act (RA 11285) and its DOE DC2023-12-0037 industrial reclassification, and ISO 50001:2018 (PDCA, EnB, EnPI, SEU, and CUSUM tracking).
> - **Section 2** defines facility energy metrics (EUI, SEC, and fuel-to-kWh-equivalent conversions), economic screening methods for Energy Conservation Measures (SPP, ROI, NPV, SIR, and LCC), and Measurement and Verification under IPMVP Options A through D (Worked Example 1).
> - **Section 3** covers building envelope heat gain (U-value, WWR, SHGC, OTTV, and RTTV), lighting efficiency and 2010 PSVARE / Philippine Green Building Code LPD limits, lighting-to-HVAC interactive cooling savings, and chiller plant efficiency metrics (COP, EER, kW/TR, and AHRI 550/590 IPLV) (Worked Examples 2 and 3).
> - **Section 4** develops electric motor efficiency classes (IEC 60034-30-1 IE1 to IE4), motor loading effects, centrifugal pump and fan affinity laws, and VFD speed control versus damper or valve throttling (Worked Examples 4 and 5).
> - **Section 5** treats electrical power factor correction, capacitor bank kVAR sizing, kVA demand reduction, distribution $I^2R$ line-loss savings, and utility tariff management (Worked Example 6).
> - **Section 6** analyzes compressed air conservation (choked orifice leak losses, discharge pressure reduction, and intake air cooling) and thermal utility conservation (steam traps, condensate return, and flash steam recovery) (Worked Examples 7 and 8).
> - **Section 7** presents cogeneration (CHP) and trigeneration (CCHP), comparing topping and bottoming cycles via Energy Utilization Factor (EUF), Power-to-Heat Ratio (PHR), and Fuel Energy Saving Ratio (FESR) (Worked Example 9).
> - **Section 8** provides seven folded self-checks, followed by the **Board-Exam Solving Guide (Under 3 Minutes)** and Appendices A through C.

**Sources.** Philippine statutory requirements follow Republic Act No. 11285 (Sec. 4 and 19 to 22) and DOE Department Circular No. DC2023-12-0037, cited as *(RA 11285, Sec. n)* and *(DOE DC2023-12-0037)*. Building envelope, lighting, and HVAC codes follow the DPWH Philippine Green Building Code (PD 1096 Referral Code, 2015) and 2010 PSVARE Standards, cited as *(PGBC 2015, Sec. n)* and *(PSVARE 2010)*. Audit tiers and management systems follow ASHRAE Standard 211-2018 *(ASHRAE 211, Sec. n)* and ISO 50001:2018 *(ISO 50001, Cl. n)*. Engineering conservation methods and equations follow Turner and Doty, *Energy Management Handbook* (8th ed., Ch. 3, 5, 11, 13, 18), Capehart, Turner, and Kennedy, *Guide to Energy Management* (8th ed., Ch. 2, 4, 6, 8, 10), US DOE Advanced Manufacturing Office sourcebooks *(US DOE AMO)*, and Cengel and Boles, *Thermodynamics: An Engineering Approach* (8e SI, Table A-5, IAPWS-IF97).

**How to read this pack.** Sections 1 and 2 set the legal, organizational, and economic structure of an audit. Sections 3 through 7 carry the core mechanical and electrical conservation calculations: building OTTV and chiller IPLV, motor and VFD savings, power factor capacitor sizing, compressed air orifice leaks, flash steam recovery, and CHP fuel savings. For deeper industrial steam-loop warm-up loads, continuous boiler blowdown, recuperator LMTD sizing, and plant maintenance (RCM, TPM, OEE), continue into [[Industrial Energy Management and Maintenance Engineering]].

**Assumed background.** Time value of money, payback, and load/capacity factors from [[Power Plant Economics]]; refrigeration COP, tons of refrigeration, and chiller cycles from [[Vapor Compression Refrigeration]]; sensible/latent cooling loads and enthalpy balances from [[Psychrometrics and Air Conditioning Processes]].

## 1. Energy auditing frameworks, RA 11285 and ISO 50001

An energy management program treats electricity, fuel, steam, and compressed air as measurable production inputs rather than fixed overhead. Before modifying equipment, an engineer establishes where energy enters the facility, which end-uses dominate consumption, and which legal standards govern compliance.

### 1.1 Energy audit levels (ASHRAE Standard 211)

> [!info] Energy audit
> An **energy audit** is a systematic inspection, survey, and engineering analysis of energy flows in a building or industrial plant to establish an energy balance, identify energy losses, and quantify economically feasible **Energy Conservation Measures (ECMs)**.
>
> *(ASHRAE 211, Sec. 3; RA 11285, Sec. 4)*

Audits are tiered into three depths so facility owners screen low-cost opportunities first before paying for extended data logging and calibrated simulations *(ASHRAE 211, Sec. 5; Capehart et al., Ch. 2)*.

| Audit level | Common name | Scope and field work | Economic output and accuracy | Primary use |
|---|---|---|---|---|
| **Level 1** | Walk-through (preliminary) audit | 12 to 36 months of utility bills, EUI/SEC benchmarking, brief site walk-through, operator interviews | Order-of-magnitude costs and savings; $\pm 20\%$ to $30\%$ uncertainty | Identifying no-cost and low-cost operational fixes; deciding whether deeper study is justified |
| **Level 2** | Energy survey and engineering analysis | System-by-system survey, spot measurements (power analyzer, flue gas analyzer, IR thermometer, ultrasonic leak detector), end-use breakdown | Engineering calculations, Simple Payback Period (SPP), and Life-Cycle Cost (LCC); $\pm 10\%$ to $15\%$ uncertainty | Standard compliance audit under RA 11285 and annual capital budgeting |
| **Level 3** | Capital-intensive / Investment-Grade Audit (IGA) | Extended sub-metering and data logging, dynamic building or process simulation calibrated to utility bills, firm contractor bids | Bankable financial analysis (NPV, IRR, sensitivity, risk); $\pm 5\%$ uncertainty | Major capital retrofits and guaranteed-savings **ESCO** (Energy Service Company) contracts |

> [!tip] Quick fact
> **Audit instrumentation:** A Level 2 field kit typically includes a **clamp-on power quality analyzer** (kW, kVAR, kVA, PF, harmonics), **combustion/flue-gas analyzer** ($\text{O}_2$, $\text{CO}$, stack temperature), **infrared thermography camera** (insulation voids, hot electrical connections, failed steam traps), **ultrasonic leak detector** (compressed air and steam traps), **lux meter** (illuminance), and **anemometer/pitot tube** (duct airflow) *(Turner & Doty, Ch. 3)*.

![[reem-ema-01-audit-levels-iso50001.webp|480]]
*Figure 1. Energy audit hierarchy under ASHRAE Standard 211 and RA 11285 alongside the ISO 50001:2018 PDCA continual improvement cycle.*

### 1.2 Philippine Energy Efficiency and Conservation Act (RA 11285)

Republic Act No. 11285 (signed April 2019) institutionalizes energy efficiency and conservation across the Philippine commercial, industrial, transport, and public sectors under the Department of Energy (DOE) *(RA 11285, Sec. 19 to 22)*. Facilities whose annual energy consumption exceeds statutory thresholds are classified as **Designated Establishments (DEs)**.

> [!info] Designated Establishment (DE)
> A **Designated Establishment** is a private or public entity in the commercial, industrial, transport, power, agriculture, or public works sector whose total annual energy consumption (electricity plus fuel converted to $\text{kWh}$ equivalent) meets or exceeds the DOE threshold for mandatory reporting, energy management staffing, and periodic auditing.
>
> Formula: $E_{\text{annual}} = E_{\text{electricity}} + E_{\text{fuel, kWh-eq}}$
>
> Units: $\text{kWh}_{\text{eq}}/\text{yr}$
>
> *(RA 11285, Sec. 4 and 19; DOE DC2023-12-0037)*

Because board exam questions may quote either the original 2019 statutory bands in RA 11285 Sec. 19 or the updated industrial bands issued in DOE Department Circular No. DC2023-12-0037 (effective January 11, 2024), both classifications are compared below.[^ra11285-bands]

| Classification | RA 11285 Sec. 19 (2019 statutory bands) | DOE DC2023-12-0037 (2024 industrial reclassification) | Mandatory energy professional | Core DOE compliance duties |
|---|---|---|---|---|
| **Other Establishments** | $100{,}000$ to $500{,}000\ \text{kWh/yr}$ | $\le 50{,}000\ \text{kWh/yr}$ | None required | Annual consumption reporting (voluntary audit) |
| **Type 1 DE** | $500{,}000$ to $4{,}000{,}000\ \text{kWh/yr}$ | $50{,}001$ to $1{,}000{,}000\ \text{kWh/yr}$ | **CECO** (Certified Energy Conservation Officer) | ISO 50001-based EnMS, annual AEUR/AEECR by April 15, energy audit every 3 years |
| **Type 2 DE** | $> 4{,}000{,}000\ \text{kWh/yr}$ | $1{,}000{,}001$ to $8{,}000{,}000\ \text{kWh/yr}$ | **CEM** (Certified Energy Manager) | Same as Type 1, managed by a licensed engineer certified as CEM |
| **Type 3 DE** | Not defined in 2019 statute | $> 8{,}000{,}000\ \text{kWh/yr}$ | **CEM** (with CECO support staff) | Strictest SEC targets, ISO 50001 EnMS, AEUR/AEECR by April 15, mandatory audit every 3 years |

> [!tip] Quick fact
> **Key RA 11285 statutory deadlines and credentials:**
> - **Annual reports:** Submit the Annual Energy Utilization Report (AEUR) and Annual Energy Efficiency and Conservation Report (AEECR) to the DOE on or before **April 15** of every year *(RA 11285, Sec. 20)*.
> - **Periodic audit:** Conduct a validated energy audit **once every three (3) years** through a **Certified Energy Auditor (CEA)** or a DOE-accredited **ESCO** *(RA 11285, Sec. 20)*.
> - **Personnel notice:** Notify the DOE within **10 working days** of appointing or separating a CECO or CEM *(RA 11285, Sec. 20)*.
> - **Public sector and appliances:** The **Government Energy Management Program (GEMP)** mandates at least 10% electricity and fuel reduction in government offices; the **Philippine Energy Labeling Program (PELP)** enforces Minimum Energy Performance Standards (MEPS) on air conditioners, refrigerators, lighting, and motors *(RA 11285, Sec. 14 and 25)*.

### 1.3 ISO 50001:2018 Energy Management System (EnMS)

A one-time audit identifies savings, but savings decay as filters foul, traps leak, and setpoints drift. **ISO 50001:2018** embeds energy performance into continuous operations through the **Plan-Do-Check-Act (PDCA)** cycle *(ISO 50001, Cl. 4 to 10)*:

1. **Plan (Energy Review):** Analyze utility bills and equipment loads to identify **Significant Energy Uses (SEUs)**, establish the quantitative **Energy Baseline (EnB)**, define measurable **Energy Performance Indicators (EnPIs)**, and set targets and action plans.
2. **Do:** Execute ECM action plans, enforce operational and maintenance controls on SEUs, and apply energy-efficient procurement specifications.
3. **Check:** Meter and monitor key characteristics of SEUs, compare actual EnPIs against the normalized EnB, and run internal EnMS audits.
4. **Act:** Conduct top-management reviews, correct nonconformities, and revise baselines when major production or facility changes occur.

> [!info] CUSUM (Cumulative Sum of Differences)
> A **CUSUM chart** plots the running cumulative sum of the difference between actual energy consumption and baseline-predicted consumption over consecutive periods.
>
> Formula: $\text{CUSUM}_n = \sum_{k=1}^{n} \left(E_{\text{actual},k} - E_{\text{baseline},k}\right)$
>
> A flat horizontal trend (slope near zero) means the facility matches its baseline; an upward slope signals excess consumption or equipment degradation; a sustained downward slope confirms verified energy savings after an ECM is commissioned.
>
> *(ISO 50001, Cl. 6.5 and 9.1; Turner & Doty, Ch. 3)*

## 2. Energy metrics, baselines and economic evaluation of ECMs

### 2.1 Energy Use Intensity (EUI) and Specific Energy Consumption (SEC)

To compare a facility against peer benchmarks or against its own past performance, total energy from electricity and fuels must first be converted into a single consistent unit ($\text{GJ}$ or $\text{kWh}_{\text{eq}}$).

$$1\ \text{kWh} = 3{,}600\ \text{kJ} = 3.6\ \text{MJ} = 0.0036\ \text{GJ}$$

$$E_{\text{fuel}}\ (\text{kWh}_{\text{eq}}) = \frac{m_{\text{fuel}} \cdot \text{HHV}}{3{,}600\ \text{kJ/kWh}}$$

> [!info] Energy Use Intensity (EUI) and Specific Energy Consumption (SEC)
> **Energy Use Intensity (EUI)** normalizes annual facility energy use by gross conditioned floor area (standard for commercial buildings), whereas **Specific Energy Consumption (SEC)** normalizes energy use by physical production output (standard for industrial plants).
>
> Formula: $\text{EUI} = \dfrac{E_{\text{annual}}}{A_{\text{floor}}}$ and $\text{SEC} = \dfrac{E_{\text{annual}}}{M_{\text{production}}}$
>
> Units: $\text{EUI}$ in $\text{kWh}_{\text{eq}}/(\text{m}^2\cdot\text{yr})$ or $\text{GJ}/(\text{m}^2\cdot\text{yr})$; $\text{SEC}$ in $\text{GJ/tonne}$ or $\text{kWh/unit}$
>
> *(ASHRAE 211, Sec. 4; RA 11285, Sec. 20)*

> [!tip] Quick fact
> **Site energy vs. source (primary) energy:** **Site energy** is metered directly at the building boundary ($1\ \text{kWh}_e = 3.6\ \text{MJ}$). **Source energy** accounts for power-plant generation and transmission losses (roughly $2.5$ to $3.0\ \text{MJ}_{\text{fuel}}$ per $\text{MJ}_e$ at $33\%$ to $40\%$ grid efficiency). Under RA 11285 DE threshold calculations, electricity and fuel are summed on a **site $\text{kWh}_{\text{eq}}$** basis using DOE heating value factors *(DOE DC2023-12-0037)*.

### 2.2 Financial screening and Measurement and Verification (IPMVP)

Auditors evaluate ECMs using both simple screening metrics and discounted cash-flow indicators from [[Power Plant Economics]] *(Capehart et al., Ch. 4)*:

$$\text{SPP} = \frac{C_0}{S_{\text{annual}}} \qquad \text{ROI} = \frac{S_{\text{annual}} - D}{C_0} \times 100\%$$

$$\text{NPV} = \sum_{t=1}^{n} \frac{S_t}{(1+i)^t} - C_0 = S_{\text{annual}} \left[\frac{1 - (1+i)^{-n}}{i}\right] - C_0 \quad (\text{uniform } S_{\text{annual}})$$

$$\text{SIR} = \frac{\text{PV}(\text{Savings})}{C_0} \qquad \text{LCC} = C_0 + \text{PV}(\text{Energy}) + \text{PV}(\text{O\&M}) - \text{PV}(\text{Salvage})$$

where $C_0$ is initial capital cost (CAPEX), $S_{\text{annual}}$ is annual net cost savings, $i$ is the discount rate (MARR), $n$ is project life in years, and **SIR** is the Savings-to-Investment Ratio (economically attractive when $\text{SIR} > 1$ and $\text{NPV} > 0$). **Life-Cycle Costing (LCC)** compares mutually exclusive alternatives (such as an IE1 motor versus an IE3 motor) by summing initial price and present-valued operating energy over the asset's full service life.

To prove that projected savings actually materialized after installation, the **International Performance Measurement and Verification Protocol (IPMVP)** defines four verification options *(Capehart et al., Ch. 4; Turner & Doty, Ch. 18)*:

| IPMVP Option | Method | Typical application |
|---|---|---|
| **Option A** | Retrofit isolation: key parameter measurement (other parameters stipulated) | Lighting retrofit (measure fixture wattage; stipulate operating hours) |
| **Option B** | Retrofit isolation: all parameter measurement (continuous metering) | VFD retrofit on a variable-load pump or fan (meter kW and flow continuously) |
| **Option C** | Whole-facility utility meter analysis (regression baseline model) | Multiple interacting building retrofits (envelope + HVAC + lighting) |
| **Option D** | Calibrated building or process energy simulation | New construction or facilities lacking pre-retrofit baseline meters |

![[reem-ema-02-cusum-and-lcc-payback.webp|480]]
*Figure 2. Left: CUSUM tracking chart distinguishing baseline operation, equipment drift, and verified ECM savings. Right: Undiscounted payback versus discounted cash-flow curve for Worked Example 1.*

> [!example] Worked Example 1. Facility energy baseline, RA 11285 tier and ECM economics
> A food-processing plant with $6{,}000\ \text{m}^2$ gross floor area produces $24{,}000\ \text{tonnes/yr}$. Annual utility records show $2{,}800{,}000\ \text{kWh}$ of electricity at PHP 9.50/kWh and $180{,}000\ \text{L}$ of diesel fuel ($\rho = 0.85\ \text{kg/L}$, $\text{HHV} = 45{,}500\ \text{kJ/kg}$) at PHP 58.00/L. A Level 2 audit proposes a PHP 4,800,000 ECM package that cuts electricity by $10\%$ and diesel by $8\%$ over an 8-year life at a $10\%$ discount rate. Determine: (a) total annual energy in $\text{GJ}$ and $\text{kWh}_{\text{eq}}$, (b) EUI and SEC, (c) the plant's RA 11285 classification, and (d) SPP, NPV, and SIR of the ECM package. *(Adapted from DOE DC2023-12-0037; Capehart et al., Ch. 4)*
>
> **Basis.** Site energy basis; $1\ \text{kWh} = 3{,}600\ \text{kJ} = 0.0036\ \text{GJ}$; uniform annual savings; zero salvage value.
>
> **(a) Total annual energy consumption**
>
> $E_{\text{elec}} = (2{,}800{,}000\ \text{kWh})(0.0036\ \text{GJ/kWh}) = 10{,}080.00\ \text{GJ}$
>
> $m_{\text{diesel}} = V\rho = (180{,}000\ \text{L})(0.85\ \text{kg/L}) = 153{,}000.0\ \text{kg}$
>
> $E_{\text{fuel}} = \dfrac{(153{,}000.0\ \text{kg})(45{,}500\ \text{kJ/kg})}{10^6\ \text{kJ/GJ}} = 6{,}961.50\ \text{GJ}$
>
> $E_{\text{fuel, kWh-eq}} = \dfrac{6{,}961.50\ \text{GJ}}{0.0036\ \text{GJ/kWh}} = 1{,}933{,}750.00\ \text{kWh}_{\text{eq}}$
>
> $E_{\text{tot}} = 10{,}080.00 + 6{,}961.50 = 17{,}041.50\ \text{GJ/yr}$
>
> $E_{\text{tot, kWh-eq}} = 2{,}800{,}000 + 1{,}933{,}750 = 4{,}733{,}750\ \text{kWh}_{\text{eq}}/\text{yr}$
>
> **(b) EUI and SEC**
>
> $\text{EUI} = \dfrac{4{,}733{,}750\ \text{kWh}_{\text{eq}}/\text{yr}}{6{,}000\ \text{m}^2} = 788.96\ \text{kWh}_{\text{eq}}/(\text{m}^2\cdot\text{yr}) = 2.840\ \text{GJ}/(\text{m}^2\cdot\text{yr})$
>
> $\text{SEC} = \dfrac{17{,}041.50\ \text{GJ/yr}}{24{,}000\ \text{tonnes/yr}} = 0.7101\ \text{GJ/tonne}$
>
> **(c) RA 11285 classification**
>
> Because $E_{\text{tot}} = 4{,}733{,}750\ \text{kWh}_{\text{eq}}/\text{yr}$ lies above $4{,}000{,}000\ \text{kWh/yr}$ (2019 statute) and between $1{,}000{,}001$ and $8{,}000{,}000\ \text{kWh/yr}$ (DOE DC2023-12-0037), the plant is a **Type 2 Designated Establishment** under both rules and must employ a Certified Energy Manager (CEM).
>
> **(d) Simple Payback Period, NPV and SIR**
>
> $S_{\text{annual}} = (0.10)(2{,}800{,}000\ \text{kWh})(\text{PHP } 9.50/\text{kWh}) + (0.08)(180{,}000\ \text{L})(\text{PHP } 58.00/\text{L})$
>
> $S_{\text{annual}} = \text{PHP } 2{,}660{,}000 + \text{PHP } 835{,}200 = \text{PHP } 3{,}495{,}200/\text{yr}$
>
> $\text{SPP} = \dfrac{\text{PHP } 4{,}800{,}000}{\text{PHP } 3{,}495{,}200/\text{yr}} = 1.373\ \text{yr}$
>
> $(P/A,\, 10\%,\, 8) = \dfrac{1 - (1.10)^{-8}}{0.10} = 5.33493$
>
> $\text{PV}(\text{Savings}) = (\text{PHP } 3{,}495{,}200)(5.33493) = \text{PHP } 18{,}646{,}634$
>
> $\text{NPV} = \text{PHP } 18{,}646{,}634 - \text{PHP } 4{,}800{,}000 = \text{PHP } 13{,}846{,}634$
>
> $\text{SIR} = \dfrac{\text{PHP } 18{,}646{,}634}{\text{PHP } 4{,}800{,}000} = 3.885$
>
> > [!success] Answer
> > (a) $E_{\text{tot}} = 17{,}041.5\ \text{GJ/yr}$ ($4{,}733{,}750\ \text{kWh}_{\text{eq}}/\text{yr}$); (b) $\text{EUI} = 789.0\ \text{kWh}_{\text{eq}}/(\text{m}^2\cdot\text{yr})$, $\text{SEC} = 0.710\ \text{GJ/tonne}$; (c) **Type 2 Designated Establishment** (requires CEM); (d) $\text{SPP} = 1.37\ \text{yr}$, $\text{NPV} = \text{PHP } 13.85\ \text{million}$, $\text{SIR} = 3.89$.

## 3. Building envelope, lighting and HVAC conservation (PSVARE and Philippine Green Building Code)

In tropical commercial buildings in the Philippines, space cooling typically accounts for $50\%$ to $65\%$ of total electricity consumption, followed by lighting at $15\%$ to $25\%$. Reducing solar heat gain through the building envelope and cutting internal lighting wattage lowers the cooling load twice: once at the lamp or facade, and again at the chiller plant *(PGBC 2015; PSVARE 2010)*.

### 3.1 Building envelope thermal performance (OTTV, RTTV, WWR and SHGC)

Heat enters an air-conditioned tropical building across its exterior walls and roof by three paths: conduction through opaque walls, conduction through fenestration (glazing), and direct solar radiation transmitted through glass. The **Overall Thermal Transfer Value (OTTV)** combines all three into a single average heat flux per square meter of gross exterior wall area *(PSVARE 2010; Turner & Doty, Ch. 11)*:

$$\text{OTTV} = (1 - \text{WWR})\, U_w\, \text{TD}_{\text{eq}} + \text{WWR}\, U_f\, \Delta T + \text{WWR}\, (\text{SF})(\text{SC})$$

where $\text{WWR} = A_{\text{glass}} / A_{\text{gross wall}}$ is the **Window-to-Wall Ratio**, $U_w$ and $U_f$ are the opaque-wall and fenestration overall heat transfer coefficients ($\text{W}/(\text{m}^2\cdot\text{K})$), $\text{TD}_{\text{eq}}$ is the equivalent temperature difference accounting for solar absorption on the opaque wall ($\text{K}$), $\Delta T$ is the outdoor-to-indoor air temperature difference ($\text{K}$), $\text{SF}$ is the orientation-specific solar factor ($\text{W/m}^2$), and $\text{SC} = \text{SHGC} / 0.87$ is the **Shading Coefficient** (related to the **Solar Heat Gain Coefficient**, $\text{SHGC}$, which is the fraction of incident solar radiation entering through the glazing).

> [!info] Overall Thermal Transfer Value (OTTV) and Roof Thermal Transfer Value (RTTV)
> **OTTV** is the area-weighted average thermal heat gain rate per unit gross exterior wall area under standard design conditions; **RTTV** is the corresponding metric for roofs with skylights.
>
> Units: $\text{W/m}^2$
>
> *(PSVARE 2010; ASHRAE 90.1)*

> [!tip] Quick fact
> **Philippine Green Building Code (PD 1096 Referral Code, 2015) envelope rules:**
> - **WWR and SHGC balance:** Higher Window-to-Wall Ratio requires strictly lower glass SHGC (low-SHGC glazing, $< 0.40$, is preferred in tropical climates) *(PGBC 2015, Sec. 10.3)*.
> - **Roof insulation:** Buildings must provide roof insulation achieving a minimum thermal resistance of **R-8** ($\text{ft}^2\cdot^\circ\text{F}\cdot\text{h/Btu}$, roughly $1.41\ \text{m}^2\cdot\text{K/W}$), paired with high Solar Reflectance Index (SRI) cool-roof finishes *(PGBC 2015, Sec. 10.4, p. 9)*.
> - **Natural ventilation:** Operable window area must be at least **10%** of floor area in naturally ventilated spaces *(PGBC 2015, Sec. 10.2)*.

### 3.2 Lighting efficiency, PSVARE LPD limits and HVAC interaction

Lighting energy performance is measured by **luminous efficacy** ($\text{lm/W}$, lumens produced per electrical watt) and **Lighting Power Density (LPD)**, the total installed lighting wattage divided by conditioned floor area ($\text{W/m}^2$).

$$\text{LPD} = \frac{\sum P_{\text{luminaires}}}{A_{\text{floor}}} \quad (\text{W/m}^2)$$

| Building occupancy (PGBC 2015 Table 11 / 2010 PSVARE Standards) | Maximum allowed average LPD ($\text{W/m}^2$) |
|---|---|
| Business / Office | $10.8$ |
| Residential Dwelling / Condominium | $10.8$ |
| Hotel / Resort | $10.8$ |
| Educational / School | $12.9$ |
| Institutional / Hospital | $12.9$ |
| Mercantile / Mall (excluding accent lighting) | $16.1$ |
| Covered parking / Open parking | $3.2$ / $1.6$ |

Under PGBC Sec. 10.6, fixtures inside perimeter daylight zones require **photoelectric sensors** placed at roughly **half ($1/2$) the depth of the daylight zone** for automatic switching or dimming, overridden by occupancy sensors when the space is vacant *(PGBC 2015, Sec. 10.6, p. 26)*.

Every watt of lighting installed inside an air-conditioned room eventually becomes thermal heat that the HVAC plant must remove. When a lighting retrofit cuts electrical demand by $\Delta P_{\text{light}}$, the cooling load drops by $f_c \Delta P_{\text{light}}$ (where $f_c \approx 0.8$ to $1.0$ is the fraction of lamp heat entering the conditioned space), yielding an additional HVAC electrical reduction:

$$\Delta P_{\text{HVAC}} = \frac{f_c \, \Delta P_{\text{light}}}{\text{COP}_{\text{system}}} \qquad \Delta P_{\text{total}} = \Delta P_{\text{light}} \left(1 + \frac{f_c}{\text{COP}_{\text{system}}}\right)$$

> [!example] Worked Example 2. Facade OTTV and LED lighting retrofit with HVAC interaction
> (a) An air-conditioned office building has a $600\ \text{m}^2$ west-facing gross wall with $\text{WWR} = 0.40$, opaque wall $U_w = 1.80\ \text{W}/(\text{m}^2\cdot\text{K})$, $\text{TD}_{\text{eq}} = 15.0\ \text{K}$, glazing $U_f = 3.20\ \text{W}/(\text{m}^2\cdot\text{K})$, $\Delta T = 5.0\ \text{K}$, solar factor $\text{SF} = 190\ \text{W/m}^2$, and shading coefficient $\text{SC} = 0.45$. Calculate the facade OTTV and total envelope heat gain in $\text{kW}$.
> (b) Inside a $2{,}000\ \text{m}^2$ office floor operating $3{,}000\ \text{h/yr}$, $400$ twin-tube fluorescent luminaires ($72\ \text{W}$ each including ballast) are replaced with $32\ \text{W}$ LED luminaires. Check compliance with the 2010 PSVARE office LPD limit ($10.8\ \text{W/m}^2$) and calculate total annual electrical and cost savings at PHP 10.50/kWh if the air-conditioning plant operates at $\text{COP} = 3.50$ and $100\%$ of lighting heat enters the conditioned space. *(Adapted from PSVARE 2010; PGBC 2015, Sec. 10.6)*
>
> **Basis.** Steady-state OTTV equation; $f_c = 1.0$ for space-mounted luminaires; continuous cooling during occupied hours.
>
> **(a) Facade OTTV and envelope heat gain**
>
> $\text{OTTV}_{\text{wall}} = (1 - \text{WWR})\, U_w\, \text{TD}_{\text{eq}} = (1 - 0.40)(1.80\ \text{W}/(\text{m}^2\cdot\text{K}))(15.0\ \text{K}) = 16.20\ \text{W/m}^2$
>
> $\text{OTTV}_{\text{fen, cond}} = \text{WWR}\, U_f\, \Delta T = (0.40)(3.20\ \text{W}/(\text{m}^2\cdot\text{K}))(5.0\ \text{K}) = 6.40\ \text{W/m}^2$
>
> $\text{OTTV}_{\text{fen, solar}} = \text{WWR}\, (\text{SF})(\text{SC}) = (0.40)(190\ \text{W/m}^2)(0.45) = 34.20\ \text{W/m}^2$
>
> $\text{OTTV} = 16.20 + 6.40 + 34.20 = 56.80\ \text{W/m}^2$
>
> $\dot{Q}_{\text{env}} = \text{OTTV} \cdot A_{\text{gross}} = (56.80\ \text{W/m}^2)(600\ \text{m}^2)\left(\dfrac{1\ \text{kW}}{1{,}000\ \text{W}}\right) = 34.08\ \text{kW}$
>
> **(b) LPD compliance and interactive lighting + HVAC savings**
>
> $P_{\text{old}} = (400)(72\ \text{W}) = 28{,}800\ \text{W} = 28.80\ \text{kW} \implies \text{LPD}_{\text{old}} = \dfrac{28{,}800\ \text{W}}{2{,}000\ \text{m}^2} = 14.40\ \text{W/m}^2 \quad (\text{exceeds } 10.8\ \text{W/m}^2)$
>
> $P_{\text{new}} = (400)(32\ \text{W}) = 12{,}800\ \text{W} = 12.80\ \text{kW} \implies \text{LPD}_{\text{new}} = \dfrac{12{,}800\ \text{W}}{2{,}000\ \text{m}^2} = 6.40\ \text{W/m}^2 \quad (\text{complies})$
>
> $\Delta E_{\text{light}} = (28.80 - 12.80\ \text{kW})(3{,}000\ \text{h/yr}) = 48{,}000\ \text{kWh/yr}$
>
> $\Delta E_{\text{HVAC}} = \dfrac{\Delta E_{\text{light}}}{\text{COP}} = \dfrac{48{,}000\ \text{kWh/yr}}{3.50} = 13{,}714.29\ \text{kWh/yr}$
>
> $\Delta E_{\text{tot}} = 48{,}000 + 13{,}714.29 = 61{,}714.29\ \text{kWh/yr}$
>
> $\text{Annual Savings} = (61{,}714.29\ \text{kWh/yr})(\text{PHP } 10.50/\text{kWh}) = \text{PHP } 648{,}000/\text{yr}$
>
> > [!success] Answer
> > (a) $\text{OTTV} = 56.80\ \text{W/m}^2$, $\dot{Q}_{\text{env}} = 34.08\ \text{kW}$ (solar glazing gain is $60.2\%$ of the total); (b) $\text{LPD}$ drops from $14.40$ to $6.40\ \text{W/m}^2$ (compliant with $10.8\ \text{W/m}^2$ limit); total electricity saved is $61{,}714\ \text{kWh/yr}$ worth **PHP 648,000/yr**.

### 3.3 HVAC plant efficiency metrics and conservation measures

Chiller and air-conditioning efficiency is quoted in three interchangeable metrics derived from $1\ \text{TR} = 3.51685\ \text{kW}_{\text{th}} = 12{,}000\ \text{Btu/h}$ and $1\ \text{W} = 3.41214\ \text{Btu/h}$ *(ASHRAE; [[Vapor Compression Refrigeration]])*:

$$\text{COP} = \frac{\dot{Q}_L}{\dot{W}_{\text{in}}} \qquad \text{EER} = 3.41214\,\text{COP}\ \left(\frac{\text{Btu/h}}{\text{W}}\right) \qquad \frac{\text{kW}}{\text{TR}} = \frac{3.51685}{\text{COP}} = \frac{12}{\text{EER}}$$

Because chillers operate at part load for most of the year, **AHRI Standard 550/590** defines the **Integrated Part-Load Value (IPLV)** using weighted performance at $100\%$ ($A$), $75\%$ ($B$), $50\%$ ($C$), and $25\%$ ($D$) load:

$$\text{IPLV}_{\text{COP or EER}} = 0.01 A + 0.42 B + 0.45 C + 0.12 D$$

$$\text{IPLV}_{\text{kW/TR}} = \frac{1}{\dfrac{0.01}{A} + \dfrac{0.42}{B} + \dfrac{0.45}{C} + \dfrac{0.12}{D}}$$

Notice the harmonic mean when working in $\text{kW/TR}$: taking an arithmetic weighted average of $\text{kW/TR}$ values gives the wrong result because $\text{kW/TR}$ is inversely proportional to COP.

> [!tip] Quick fact
> **High-impact HVAC conservation measures in tropical buildings:**
> - **Chilled-water supply reset:** Raising chilled-water supply temperature by $1\ ^\circ\text{C}$ (for example, $6.7\ ^\circ\text{C}$ to $7.7\ ^\circ\text{C}$ at light loads) lowers chiller lift and saves roughly **$2\%$ to $3\%$** of chiller power *(Turner & Doty, Ch. 11)*.
> - **Condenser-water temperature reset and VSD cooling towers:** Lowering entering condenser water temperature by $1\ ^\circ\text{C}$ saves roughly **$2\%$ to $3\%$** of chiller power. PGBC Sec. 10.5 mandates variable-speed drives and high-efficiency motors on all cooling tower fans *(PGBC 2015, Sec. 10.5, p. 23)*.
> - **Enthalpy recovery wheels:** Centralized air supply systems under PGBC Sec. 10.5 require enthalpy recovery wheels with at least **$60\%$ effectiveness** on **$90\%$ of exhaust air** to precool and dehumidify hot, humid outdoor makeup air *(PGBC 2015, Sec. 10.5, p. 23)*.

![[reem-ema-03-building-envelope-hvac-balance.webp|480]]
*Figure 3. Left: Facade OTTV heat-gain breakdown from Worked Example 2 showing solar glazing dominance. Right: Inverse kW/TR versus COP relationship showing the IPLV shift from Worked Example 3.*

> [!example] Worked Example 3. Chiller plant upgrade using AHRI 550/590 IPLV
> A $300\ \text{TR}$ constant-speed water-cooled chiller delivering $2{,}400$ equivalent full-load hours per year has part-load specific power inputs of $0.78$, $0.72$, $0.76$, and $0.92\ \text{kW/TR}$ at $100\%$, $75\%$, $50\%$, and $25\%$ load, respectively. A proposed VSD centrifugal chiller costing PHP 5,500,000 has part-load inputs of $0.62$, $0.50$, $0.44$, and $0.52\ \text{kW/TR}$ at the same load points. At PHP 10.00/kWh, compute: (a) the IPLV in $\text{kW/TR}$ and COP for both chillers, and (b) annual electricity savings, annual cost savings, and Simple Payback Period. *(AHRI Standard 550/590; Turner & Doty, Ch. 11)*
>
> **Basis.** AHRI 550/590 harmonic IPLV formula for $\text{kW/TR}$; $1\ \text{TR} = 3.51685\ \text{kW}_{\text{th}}$; annual cooling output $= 300\ \text{TR} \times 2{,}400\ \text{h} = 720{,}000\ \text{TR}\cdot\text{h/yr}$.
>
> **(a) IPLV for existing and proposed chillers**
>
> $\text{IPLV}_{\text{old}} = \dfrac{1}{\dfrac{0.01}{0.78} + \dfrac{0.42}{0.72} + \dfrac{0.45}{0.76} + \dfrac{0.12}{0.92}} = \dfrac{1}{0.01282 + 0.58333 + 0.59211 + 0.13043} = \dfrac{1}{1.31869} = 0.7583\ \text{kW/TR}$
>
> $\text{COP}_{\text{IPLV, old}} = \dfrac{3.51685}{0.75833} = 4.638$
>
> $\text{IPLV}_{\text{new}} = \dfrac{1}{\dfrac{0.01}{0.62} + \dfrac{0.42}{0.50} + \dfrac{0.45}{0.44} + \dfrac{0.12}{0.52}} = \dfrac{1}{0.01613 + 0.84000 + 1.02273 + 0.23077} = \dfrac{1}{2.10963} = 0.4740\ \text{kW/TR}$
>
> $\text{COP}_{\text{IPLV, new}} = \dfrac{3.51685}{0.47402} = 7.419$
>
> **(b) Annual energy savings, cost savings and payback**
>
> $E_{\text{old}} = (720{,}000\ \text{TR}\cdot\text{h/yr})(0.75833\ \text{kW/TR}) = 545{,}995\ \text{kWh/yr}$
>
> $E_{\text{new}} = (720{,}000\ \text{TR}\cdot\text{h/yr})(0.47402\ \text{kW/TR}) = 341{,}293\ \text{kWh/yr}$
>
> $\Delta E = 545{,}995 - 341{,}293 = 204{,}702\ \text{kWh/yr}$
>
> $S_{\text{annual}} = (204{,}702\ \text{kWh/yr})(\text{PHP } 10.00/\text{kWh}) = \text{PHP } 2{,}047{,}020/\text{yr}$
>
> $\text{SPP} = \dfrac{\text{PHP } 5{,}500{,}000}{\text{PHP } 2{,}047{,}020/\text{yr}} = 2.69\ \text{yr}$
>
> > [!success] Answer
> > (a) Old chiller $\text{IPLV} = 0.758\ \text{kW/TR}$ ($\text{COP} = 4.64$); new VSD chiller $\text{IPLV} = 0.474\ \text{kW/TR}$ ($\text{COP} = 7.42$); (b) $\Delta E = 204{,}702\ \text{kWh/yr}$, annual savings = **PHP 2,047,020/yr**, $\text{SPP} = 2.69\ \text{yr}$.

## 4. Electric motor efficiency and Variable Frequency Drives (VFDs)

Electric motors consume roughly $60\%$ to $70\%$ of industrial electrical energy across pumps, fans, compressors, and conveyors *(US DOE AMO; Capehart et al., Ch. 8)*. Two mechanisms dominate motor-system conservation: raising conversion efficiency inside the motor itself (IE3/IE4 replacement and right-sizing) and cutting unnecessary hydraulic or aerodynamic power demand with Variable Frequency Drives (VFDs).

### 4.1 IEC 60034-30-1 motor efficiency classes and loading

> [!info] Motor electrical input power and efficiency
> A motor converts electrical input power $P_{\text{in}}$ into mechanical shaft output power $P_{\text{shaft}} = L_f P_{\text{rated}}$, where $L_f$ is the fractional load factor ($0 < L_f \le 1$) and $\eta_m$ is the motor efficiency at that load.
>
> Formula: $P_{\text{in}} = \dfrac{P_{\text{shaft}}}{\eta_m} = \dfrac{L_f P_{\text{rated}}}{\eta_m}$
>
> Units: $\text{kW}$ (or $\text{hp}$, with $1\ \text{hp} = 0.7457\ \text{kW}$)
>
> *(IEC 60034-30-1; US DOE AMO)*

International standard **IEC 60034-30-1** groups line-operated AC induction motors into four efficiency tiers:

| IEC Class | Name | Typical 4-pole 75 kW efficiency | Audit guidance |
|---|---|---|---|
| **IE1** | Standard Efficiency | $\approx 90\%$ to $92\%$ | Legacy motors; prime candidates for replacement on burnout |
| **IE2** | High Efficiency | $\approx 93\%$ to $94\%$ | Minimum baseline in many markets; upgrade to IE3 on high-hour duty |
| **IE3** | Premium Efficiency | $\approx 94.5\%$ to $95.5\%$ | Standard specification for new industrial and PGBC installations |
| **IE4** | Super Premium Efficiency | $\approx 95.5\%$ to $96.5\%$ | Permanent-magnet or synchronous reluctance designs for continuous 24/7 loads |

When replacing an existing motor of efficiency $\eta_{\text{old}}$ with a higher-efficiency motor of efficiency $\eta_{\text{new}}$ at the same shaft load $P_{\text{shaft}}$, the electrical demand reduction is:

$$\Delta P = P_{\text{shaft}}\left(\frac{1}{\eta_{\text{old}}} - \frac{1}{\eta_{\text{new}}}\right) \qquad \Delta E = \Delta P \cdot t_{\text{annual}}$$

> [!tip] Quick fact
> **Motor loading rule:** Induction motor efficiency remains nearly flat between **$50\%$ and $100\%$ load** (peaking near $75\%$), then drops sharply below **$40\%$ load** because constant core (iron) and friction/windage losses dominate. Replacing a severely oversized motor (running under $40\%$ load) with a right-sized IE3 motor improves both efficiency and power factor *(US DOE AMO; Turner & Doty, Ch. 13)*.

> [!example] Worked Example 4. High-efficiency motor replacement (IE1 to IE3)
> A $75\ \text{kW}$ (shaft-rated) IE1 induction motor drives a continuous process pump at $80\%$ load for $6{,}000\ \text{h/yr}$. Its efficiency at $80\%$ load is $90.5\%$. Replacing it upon burnout with an IE3 premium-efficiency motor ($\eta = 95.0\%$ at $80\%$ load) carries an incremental purchase cost of PHP 145,000. At PHP 9.00/kWh, compute: (a) electrical power saved, (b) annual energy and cost savings, and (c) Simple Payback Period on the incremental cost. *(Adapted from US DOE AMO; Capehart et al., Ch. 8)*
>
> **Basis.** Constant shaft load $P_{\text{shaft}} = L_f P_{\text{rated}}$; neglect minor slip-speed change between IE1 and IE3 motors.
>
> **(a) Shaft power and electrical demand reduction**
>
> $P_{\text{shaft}} = (0.80)(75\ \text{kW}) = 60.00\ \text{kW}$
>
> $P_{\text{in, old}} = \dfrac{60.00\ \text{kW}}{0.905} = 66.2983\ \text{kW}$
>
> $P_{\text{in, new}} = \dfrac{60.00\ \text{kW}}{0.950} = 63.1579\ \text{kW}$
>
> $\Delta P = 66.2983 - 63.1579 = 3.1404\ \text{kW}$
>
> **(b) Annual energy and cost savings**
>
> $\Delta E = (3.1404\ \text{kW})(6{,}000\ \text{h/yr}) = 18{,}842.7\ \text{kWh/yr}$
>
> $S_{\text{annual}} = (18{,}842.7\ \text{kWh/yr})(\text{PHP } 9.00/\text{kWh}) = \text{PHP } 169{,}584/\text{yr}$
>
> **(c) Simple Payback Period**
>
> $\text{SPP} = \dfrac{\text{PHP } 145{,}000}{\text{PHP } 169{,}584/\text{yr}} = 0.855\ \text{yr} \approx 10.3\ \text{months}$
>
> > [!success] Answer
> > (a) $\Delta P = 3.14\ \text{kW}$; (b) $\Delta E = 18{,}843\ \text{kWh/yr}$ worth **PHP 169,584/yr**; (c) $\text{SPP} = 0.86\ \text{yr}$.

### 4.2 Centrifugal pump and fan affinity laws and VFD retrofits

When a centrifugal fan or pump runs at constant speed and flow is reduced by closing a discharge damper or throttling valve, the machine moves back along its head-flow curve to a higher pressure and dissipates that excess head across the valve or damper. A **Variable Frequency Drive (VFD)** lowers motor speed $N$ by reducing supply frequency $f$ ($N_s = 120 f / p$). In a **purely friction-dominated system** (zero static head, such as closed-loop chilled water or ductwork), the **affinity laws** govern flow $Q$, head $H$, and shaft power $P$ *(Turner & Doty, Ch. 13; US DOE AMO)*:

$$\frac{Q_2}{Q_1} = \frac{N_2}{N_1} \qquad \frac{H_2}{H_1} = \left(\frac{N_2}{N_1}\right)^2 \qquad \frac{P_2}{P_1} = \left(\frac{N_2}{N_1}\right)^3 = \left(\frac{Q_2}{Q_1}\right)^3$$

Accounting for VFD conversion efficiency $\eta_{\text{VFD}}$ (typically $95\%$ to $98\%$ near full speed), electrical input power is:

$$P_{\text{in, VFD}} = \frac{P_{\text{design}}}{\eta_{\text{VFD}}}\left(\frac{Q}{Q_{\text{design}}}\right)^3$$

> [!warning] Static head limitation on the cubic law
> The cubic power law $P \propto Q^3$ holds strictly only when system head is purely frictional ($H_{\text{sys}} = k Q^2$). In open pumping systems with a large fixed **static elevation or pressure head** $H_{\text{static}}$, the pump cannot slow down below the speed needed to overcome $H_{\text{static}}$, so actual VFD savings are smaller than the ideal cubic curve predicts. At $100\%$ design flow, a VFD also adds a $2\%$ to $4\%$ inverter loss compared to direct-on-line operation *(US DOE AMO)*.

![[reem-ema-04-vfd-affinity-vs-throttling.webp|480]]
*Figure 4. Normalized electrical power versus volumetric flow rate comparing outlet damper throttling, inlet guide vanes, VFD with 30% static head, and pure-friction VFD control from Worked Example 5.*

> [!example] Worked Example 5. Centrifugal fan VFD retrofit versus outlet damper throttling
> A $50\ \text{kW}$ (full-flow electrical input) centrifugal HVAC supply fan operates $6{,}000\ \text{h/yr}$ in a purely friction-dominated duct system with the following duty cycle: $20\%$ of the time at $100\%$ flow, $50\%$ at $75\%$ flow, and $30\%$ at $50\%$ flow. Under the existing outlet damper, input power fractions are $100\%$, $88\%$, and $74\%$ of design power at $100\%$, $75\%$, and $50\%$ flow, respectively. A PHP 420,000 VFD retrofit ($\eta_{\text{VFD}} = 97\%$) is proposed. At PHP 9.50/kWh, compute: (a) annual energy consumption with the damper and with the VFD, (b) percentage energy reduction, and (c) annual cost savings and Simple Payback Period. *(Adapted from US DOE AMO; Capehart et al., Ch. 8)*
>
> **Basis.** Pure friction system ($H_{\text{static}} = 0$), so $P_{\text{VFD}} = P_{\text{design}}(Q/Q_{\text{design}})^3 / \eta_{\text{VFD}}$; constant $\eta_{\text{VFD}} = 0.97$ across the speed range.
>
> **(a) Power and annual energy across the three operating bins**
>
> - At $100\%$ flow ($t_1 = 0.20 \times 6{,}000 = 1{,}200\ \text{h}$):
>   $P_{\text{damper},1} = (50\ \text{kW})(1.00) = 50.00\ \text{kW}$
>   $P_{\text{VFD},1} = \dfrac{(50\ \text{kW})(1.00)^3}{0.97} = 51.546\ \text{kW}$
> - At $75\%$ flow ($t_2 = 0.50 \times 6{,}000 = 3{,}000\ \text{h}$):
>   $P_{\text{damper},2} = (50\ \text{kW})(0.88) = 44.00\ \text{kW}$
>   $P_{\text{VFD},2} = \dfrac{(50\ \text{kW})(0.75)^3}{0.97} = 21.746\ \text{kW}$
> - At $50\%$ flow ($t_3 = 0.30 \times 6{,}000 = 1{,}800\ \text{h}$):
>   $P_{\text{damper},3} = (50\ \text{kW})(0.74) = 37.00\ \text{kW}$
>   $P_{\text{VFD},3} = \dfrac{(50\ \text{kW})(0.50)^3}{0.97} = 6.443\ \text{kW}$
>
> $E_{\text{damper}} = (50.00)(1{,}200) + (44.00)(3{,}000) + (37.00)(1{,}800) = 60{,}000 + 132{,}000 + 66{,}600 = 258{,}600\ \text{kWh/yr}$
>
> $E_{\text{VFD}} = (51.546)(1{,}200) + (21.746)(3{,}000) + (6.443)(1{,}800) = 61{,}856 + 65{,}238 + 11{,}598 = 138{,}692\ \text{kWh/yr}$
>
> **(b) Energy savings and percentage reduction**
>
> $\Delta E = 258{,}600 - 138{,}692 = 119{,}908\ \text{kWh/yr}$
>
> $\%\text{ Reduction} = \dfrac{119{,}908}{258{,}600} \times 100\% = 46.37\%$
>
> **(c) Annual cost savings and Simple Payback Period**
>
> $S_{\text{annual}} = (119{,}908\ \text{kWh/yr})(\text{PHP } 9.50/\text{kWh}) = \text{PHP } 1{,}139{,}126/\text{yr}$
>
> $\text{SPP} = \dfrac{\text{PHP } 420{,}000}{\text{PHP } 1{,}139{,}126/\text{yr}} = 0.369\ \text{yr} \approx 4.4\ \text{months}$
>
> > [!success] Answer
> > (a) $E_{\text{damper}} = 258{,}600\ \text{kWh/yr}$, $E_{\text{VFD}} = 138{,}692\ \text{kWh/yr}$; (b) $119{,}908\ \text{kWh/yr}$ saved ($46.4\%$ reduction); (c) **PHP 1,139,126/yr**, $\text{SPP} = 0.37\ \text{yr}$.

## 5. Power factor correction and electrical tariff management

### 5.1 Active, reactive and apparent power; utility tariff structure

Inductive loads (induction motors, transformers, welding sets, magnetic ballasts) draw magnetizing current that lags line voltage by phase angle $\theta$. This creates three quantities linked by the right-angled **power triangle** *(Capehart et al., Ch. 6; Turner & Doty, Ch. 5)*:

$$S = \sqrt{P^2 + Q^2} \qquad \text{PF} = \cos\theta = \frac{P}{S} \qquad Q = P\tan\theta$$

where $P$ is **active (real) power** ($\text{kW}$, does useful work), $Q$ is **reactive power** ($\text{kVAR}$, sustains magnetic fields), and $S$ is **apparent power** ($\text{kVA}$, sizes transformers, cables, and switchgear).

> [!info] Power factor correction
> **Power factor correction** adds shunt capacitor banks (which supply leading reactive power $Q_c$) in parallel with inductive loads to cancel lagging magnetizing $\text{kVAR}$, shrinking apparent power $S$ and line current $I$ while keeping real power $P$ unchanged.
>
> Formula: $Q_c = P\left(\tan\theta_1 - \tan\theta_2\right) = P\left(\tan(\arccos\text{PF}_1) - \tan(\arccos\text{PF}_2)\right)$
>
> Units: $\text{kVAR}$
>
> *(Capehart et al., Ch. 6; Turner & Doty, Ch. 5)*

Because feeder line current drops in inverse proportion to power factor ($I_2 / I_1 = \text{PF}_1 / \text{PF}_2$ at constant $P$ and $V$), resistive distribution losses $P_{\text{loss}} = 3 I^2 R$ fall with the square of the power factor ratio:

$$\frac{\Delta P_{\text{loss}}}{P_{\text{loss},1}} = 1 - \left(\frac{\text{PF}_1}{\text{PF}_2}\right)^2$$

> [!tip] Quick fact
> **Philippine utility billing and demand charges:** Industrial electricity bills (such as Meralco and electric cooperative industrial tariffs) have three main components: (1) **energy charge** ($\text{PHP/kWh}$), (2) **peak demand charge** ($\text{PHP/kW}$ or $\text{PHP/kVA}$ based on the highest 15- or 30-minute average demand in the billing month, often subject to a **ratchet clause**), and (3) **power factor penalty** when monthly average PF falls below a threshold (typically **$0.85$ lagging**). Raising PF above $0.95$ eliminates penalties and frees transformer $\text{kVA}$ capacity, but over-correcting past unity into leading PF can cause voltage rise and harmonic resonance with VFDs *(Capehart et al., Ch. 6)*.

### 5.2 Load factor, peak shaving and Time-of-Use (TOU) load shifting

A plant's **load factor** ($\text{LF} = P_{\text{avg}} / P_{\text{peak}} = E_{\text{period}} / (P_{\text{peak}} \cdot t_{\text{period}})$) measures how evenly electrical demand is spread over time (see [[Power Plant Economics]]). A low load factor means high monthly demand charges per $\text{kWh}$ consumed. **Peak shaving** (staggering batch equipment starts, running standby generators during 15-minute utility peaks, or discharging thermal/battery storage) lowers $P_{\text{peak}}$ without changing total $\text{kWh}$. **Load shifting** moves flexible loads (chilled-water ice storage, water pumping, batch curing) into off-peak hours under **Time-of-Use (TOU)** tariffs to capture lower $\text{PHP/kWh}$ rates *(Turner & Doty, Ch. 5)*.

![[reem-ema-05-power-triangle-pf-correction.webp|480]]
*Figure 5. Left: Power triangle before and after installing 221.3 kVAR of shunt capacitance in Worked Example 6. Right: Required kVAR per kW multiplier as a function of initial power factor for three target power factors.*

> [!example] Worked Example 6. Industrial power factor correction and demand savings
> A manufacturing plant has a peak active load of $400\ \text{kW}$ at $0.75$ lagging power factor. Its utility bills peak demand on apparent power at PHP 450/(kVA$\cdot$month). Management installs an automatic capacitor bank costing PHP 1,800/kVAR to raise the power factor to $0.95$ lagging. Determine: (a) required capacitor bank rating $Q_c$ in $\text{kVAR}$, (b) apparent power reduction $\Delta S$ in $\text{kVA}$, (c) percentage reduction in plant feeder $I^2R$ line losses, and (d) annual demand-charge savings and Simple Payback Period. *(Adapted from Capehart et al., Ch. 6)*
>
> **Basis.** Constant active load $P = 400\ \text{kW}$ and constant bus voltage; sinusoidal steady state.
>
> **(a) Phase angles and required capacitor bank rating**
>
> $\theta_1 = \arccos(0.75) = 41.4096^\circ \implies \tan\theta_1 = 0.88192$
>
> $\theta_2 = \arccos(0.95) = 18.1949^\circ \implies \tan\theta_2 = 0.32868$
>
> $Q_c = P(\tan\theta_1 - \tan\theta_2) = (400\ \text{kW})(0.88192 - 0.32868) = 221.29\ \text{kVAR}$
>
> **(b) Apparent power reduction**
>
> $S_1 = \dfrac{P}{\text{PF}_1} = \dfrac{400\ \text{kW}}{0.75} = 533.33\ \text{kVA}$
>
> $S_2 = \dfrac{P}{\text{PF}_2} = \dfrac{400\ \text{kW}}{0.95} = 421.05\ \text{kVA}$
>
> $\Delta S = S_1 - S_2 = 533.33 - 421.05 = 112.28\ \text{kVA}$
>
> **(c) Feeder $I^2R$ line-loss reduction**
>
> $\%\text{ Loss Reduction} = \left[1 - \left(\dfrac{0.75}{0.95}\right)^2\right] \times 100\% = (1 - 0.62327) \times 100\% = 37.67\%$
>
> **(d) Annual demand savings and Simple Payback Period**
>
> $S_{\text{annual}} = (112.28\ \text{kVA})(\text{PHP } 450/(\text{kVA}\cdot\text{mo}))(12\ \text{mo/yr}) = \text{PHP } 606{,}316/\text{yr}$
>
> $C_0 = (221.29\ \text{kVAR})(\text{PHP } 1{,}800/\text{kVAR}) = \text{PHP } 398{,}328$
>
> $\text{SPP} = \dfrac{\text{PHP } 398{,}328}{\text{PHP } 606{,}316/\text{yr}} = 0.657\ \text{yr} \approx 7.9\ \text{months}$
>
> > [!success] Answer
> > (a) $Q_c = 221.3\ \text{kVAR}$ (specify a standard $225\ \text{kVAR}$ bank); (b) $\Delta S = 112.3\ \text{kVA}$; (c) $37.7\%$ feeder $I^2R$ loss reduction; (d) **PHP 606,316/yr** demand savings, $\text{SPP} = 0.66\ \text{yr}$.

## 6. Compressed air, steam systems and waste heat recovery

### 6.1 Compressed air system conservation

Compressed air is one of the most expensive utilities in an industrial plant: roughly **$80\%$ of compressor electrical input is rejected as heat** in intercoolers, aftercoolers, and motor windings; only about $10\%$ to $12\%$ reaches the tool as useful pneumatic work *(US DOE AMO)*. Four audit measures deliver the largest savings:

1. **Ultrasonic leak detection and repair:** Because plant header pressure ($600$ to $800\ \text{kPa}$ gauge) exceeds the critical pressure ratio ($P_{\text{abs}} / P_{\text{atm}} > 1.893$ for air, $k = 1.4$), air escaping through a pinhole or loose fitting reaches sonic (choked) velocity. The mass flow rate through an orifice of area $A = \pi d^2 / 4$ and discharge coefficient $C_d$ (typically $0.60$ to $0.65$ for sharp-edged leaks) is:

$$\dot{m}_{\text{leak}} = C_d\, A\, P_{\text{abs}} \sqrt{\frac{k}{R T}} \left(\frac{2}{k+1}\right)^{\frac{k+1}{2(k-1)}}$$

   Converting to Free Air Delivery ($\dot{V}_{\text{FAD}} = \dot{m}_{\text{leak}} / \rho_{\text{amb}}$) and multiplying by compressor specific power (typically $5.5$ to $7.0\ \text{kW}$ per $\text{m}^3/\text{min}$ FAD at $700\ \text{kPa}$ gauge) yields the wasted electrical power.

2. **Discharge pressure reduction:** Lowering compressor discharge pressure by **$14\ \text{kPa}$ ($2\ \text{psi}$)** reduces compressor electrical power by roughly **$1\%$** and also cuts leak flow rate in direct proportion to $P_{\text{abs}}$ *(US DOE AMO)*.
3. **Intake air cooling:** Because ideal compression work per unit mass is proportional to absolute inlet temperature $T_1$ ($\text{K}$), drawing cooler outdoor air instead of hot compressor-room air reduces power by:

$$\frac{\Delta P}{P_1} = \frac{T_{1,\text{old}} - T_{1,\text{new}}}{T_{1,\text{old}}}$$

   Near $300\ \text{K}$, every **$3\ ^\circ\text{C}$ ($5.4\ ^\circ\text{F}$) drop** in intake air temperature saves approximately **$1\%$** of compressor power.[^intake-rule]

4. **Compressor control and VSD trim:** Standard load/unload compressors still draw $25\%$ to $35\%$ of full-load power while running unloaded. Sequencing base-load compressors at full load and assigning a single **VSD trim compressor** to absorb load swings cuts part-load waste substantially *(Turner & Doty, Ch. 13)*.

![[reem-ema-06-compressed-air-loss-breakdown.webp|480]]
*Figure 6. Left: Typical electrical energy distribution in an industrial compressed air system. Right: Choked orifice leak power loss versus equivalent orifice diameter at 600, 700, and 800 kPa gauge (Worked Example 7 marked at 3 mm).*

> [!example] Worked Example 7. Compressed air leak audit and intake air cooling
> (a) An ultrasonic audit of a factory air header at $700\ \text{kPa}$ gauge ($P_{\text{atm}} = 101.325\ \text{kPa}$, $T = 25\ ^\circ\text{C}$) identifies $12$ leaks with an average equivalent orifice diameter of $3.0\ \text{mm}$ ($C_d = 0.65$). The plant compressor has a specific power of $6.2\ \text{kW}/(\text{m}^3/\text{min})$ FAD and runs $6{,}000\ \text{h/yr}$ at PHP 9.00/kWh. Compute the total leak flow rate ($\text{m}^3/\text{min}$ FAD), wasted power, and annual leak cost.
> (b) The same compressor averages $110\ \text{kW}$ while drawing $40\ ^\circ\text{C}$ indoor air. Ducting the intake to shaded outdoor air at $28\ ^\circ\text{C}$ lowers $T_1$. Estimate the percentage power reduction, $\text{kW}$ saved, and annual cost savings. *(Adapted from US DOE AMO; Turner & Doty, Ch. 13)*
>
> **Basis.** Choked ideal-gas orifice flow ($k = 1.4$, $R = 287.05\ \text{J}/(\text{kg}\cdot\text{K})$); FAD referenced to ambient air at $101.325\ \text{kPa}$ and $298.15\ \text{K}$; compressor power proportional to absolute inlet temperature $T_1$.
>
> **(a) Choked orifice leak flow and annual cost**
>
> $P_{\text{abs}} = 700 + 101.325 = 801.325\ \text{kPa} = 801{,}325\ \text{Pa}$
>
> $A = \dfrac{\pi d^2}{4} = \dfrac{\pi (0.003\ \text{m})^2}{4} = 7.0686 \times 10^{-6}\ \text{m}^2$
>
> $\left(\dfrac{2}{k+1}\right)^{\frac{k+1}{2(k-1)}} = \left(\dfrac{2}{2.4}\right)^{3.0} = 0.57870$
>
> $\dot{m}_{\text{leak},1} = (0.65)(7.0686 \times 10^{-6}\ \text{m}^2)(801{,}325\ \text{Pa})\sqrt{\dfrac{1.4}{(287.05\ \text{J}/(\text{kg}\cdot\text{K}))(298.15\ \text{K})}}(0.57870) = 0.008618\ \text{kg/s}$
>
> $\rho_{\text{amb}} = \dfrac{P_{\text{atm}}}{R T} = \dfrac{101{,}325\ \text{Pa}}{(287.05\ \text{J}/(\text{kg}\cdot\text{K}))(298.15\ \text{K})} = 1.1839\ \text{kg/m}^3$
>
> $\dot{V}_{\text{FAD},1} = \dfrac{0.008618\ \text{kg/s}}{1.1839\ \text{kg/m}^3} \times 60\ \text{s/min} = 0.4367\ \text{m}^3/\text{min}$
>
> $\dot{V}_{\text{FAD, tot}} = (12)(0.4367\ \text{m}^3/\text{min}) = 5.241\ \text{m}^3/\text{min}$
>
> $P_{\text{leak}} = (5.241\ \text{m}^3/\text{min})(6.2\ \text{kW}/(\text{m}^3/\text{min})) = 32.49\ \text{kW}$
>
> $E_{\text{leak}} = (32.492\ \text{kW})(6{,}000\ \text{h/yr}) = 194{,}953\ \text{kWh/yr}$
>
> $\text{Annual Leak Cost} = (194{,}953\ \text{kWh/yr})(\text{PHP } 9.00/\text{kWh}) = \text{PHP } 1{,}754{,}576/\text{yr}$
>
> **(b) Intake air cooling savings**
>
> $T_{1,\text{old}} = 40 + 273.15 = 313.15\ \text{K} \qquad T_{1,\text{new}} = 28 + 273.15 = 301.15\ \text{K}$
>
> $\%\text{ Power Saved} = \dfrac{313.15 - 301.15}{313.15} \times 100\% = 3.832\%$
>
> $\Delta P_{\text{cool}} = (0.03832)(110\ \text{kW}) = 4.22\ \text{kW}$
>
> $\Delta E_{\text{cool}} = (4.215\ \text{kW})(6{,}000\ \text{h/yr}) = 25{,}291\ \text{kWh/yr}$
>
> $S_{\text{cool}} = (25{,}291\ \text{kWh/yr})(\text{PHP } 9.00/\text{kWh}) = \text{PHP } 227{,}623/\text{yr}$
>
> > [!success] Answer
> > (a) $\dot{V}_{\text{FAD, tot}} = 5.24\ \text{m}^3/\text{min}$, $P_{\text{leak}} = 32.5\ \text{kW}$, costing **PHP 1,754,576/yr**; (b) intake cooling saves $3.83\%$ ($4.22\ \text{kW}$, $25{,}291\ \text{kWh/yr}$) worth **PHP 227,623/yr**.

### 6.2 Steam trap audits, condensate return and flash steam recovery

In industrial steam plants, failed-open steam traps blow live steam directly into condensate return lines, while unrecovered hot condensate wastes both sensible heat and treated boiler feedwater. When high-pressure saturated condensate at $P_1$ (enthalpy $h_{f1}$) is discharged across a steam trap into a lower-pressure flash vessel at $P_2$ (saturation liquid enthalpy $h_{f2}$ and latent heat $h_{fg2}$), an adiabatic throttling balance ($h_1 = h_2$) gives the **flash steam mass fraction** $x_f$ *(Cengel & Boles, Ch. 5; US DOE AMO)*:

$$x_f = \frac{h_{f1} - h_{f2}}{h_{fg2}}$$

Routing that flash steam ($\dot{m}_f = x_f \dot{m}_c$) to a low-pressure deaerator or space heater displaces boiler steam production relative to cold makeup water ($h_{\text{mu}}$):

$$\dot{Q}_{\text{flash}} = \dot{m}_f \left(h_{g2} - h_{\text{mu}}\right) \qquad \dot{Q}_{\text{fuel, saved}} = \frac{\dot{Q}_{\text{flash}}}{\eta_{\text{boiler}}}$$

For full derivations of steam-pipe warm-up condensate loads, boiler continuous blowdown heat recovery, and waste heat recovery heat exchangers (recuperators, regenerators, heat pipes, economizers, and acid dew-point limits), see [[Industrial Energy Management and Maintenance Engineering]].

> [!tip] Quick fact
> **Boiler combustion audit rule:** Every **$20\ ^\circ\text{C}$ reduction** in boiler flue-gas stack temperature (via economizer or air preheater recovery, staying above the sulfur acid dew point of roughly $130\ ^\circ\text{C}$ to $150\ ^\circ\text{C}$ for fuel oils) raises boiler thermal efficiency by approximately **$1\%$** *(US DOE AMO; Turner & Doty, Ch. 5)*.

> [!example] Worked Example 8. Flash steam recovery from high-pressure condensate
> An audited textile mill discharges $3{,}600\ \text{kg/h}$ ($1.0\ \text{kg/s}$) of saturated condensate at $1.0\ \text{MPa}$ abs to a flash tank operating at $0.20\ \text{MPa}$ abs. Recovered flash steam replaces low-pressure steam otherwise raised in an $82\%$-efficient boiler from $25\ ^\circ\text{C}$ makeup water. Fuel costs PHP 1,150/GJ and the plant runs $5{,}000\ \text{h/yr}$. Determine: (a) flash steam mass fraction and flow rate, (b) thermal power recovered and fuel power saved, and (c) annual fuel cost savings. *(Steam properties from Cengel & Boles, 8e SI, Table A-5, IAPWS-IF97)*
>
> **Basis.** Adiabatic throttling ($h_1 = h_2$); IAPWS-IF97 saturated water properties: at $1.0\ \text{MPa}$ abs, $h_{f1} = 762.51\ \text{kJ/kg}$; at $0.20\ \text{MPa}$ abs, $h_{f2} = 504.71\ \text{kJ/kg}$, $h_{fg2} = 2{,}201.6\ \text{kJ/kg}$, $h_{g2} = 2{,}706.3\ \text{kJ/kg}$; makeup water at $25\ ^\circ\text{C}$, $h_{\text{mu}} = 104.83\ \text{kJ/kg}$.[^steam-table-diff]
>
> **(a) Flash steam mass fraction and flow rate**
>
> $x_f = \dfrac{h_{f1} - h_{f2}}{h_{fg2}} = \dfrac{762.51 - 504.71\ \text{kJ/kg}}{2{,}201.6\ \text{kJ/kg}} = \dfrac{257.80}{2{,}201.6} = 0.11710\ (11.71\%)$
>
> $\dot{m}_f = x_f \dot{m}_c = (0.11710)(3{,}600\ \text{kg/h}) = 421.55\ \text{kg/h} = 0.11710\ \text{kg/s}$
>
> **(b) Thermal power recovered and boiler fuel power saved**
>
> $\dot{Q}_{\text{flash}} = \dot{m}_f (h_{g2} - h_{\text{mu}}) = (0.11710\ \text{kg/s})(2{,}706.3 - 104.83\ \text{kJ/kg}) = 304.62\ \text{kW}$
>
> $\dot{Q}_{\text{fuel, saved}} = \dfrac{\dot{Q}_{\text{flash}}}{\eta_{\text{boiler}}} = \dfrac{304.62\ \text{kW}}{0.82} = 371.49\ \text{kW}$
>
> **(c) Annual fuel energy and cost savings**
>
> $E_{\text{fuel, saved}} = (371.49\ \text{kJ/s})(5{,}000\ \text{h/yr})(3{,}600\ \text{s/h})\left(\dfrac{1\ \text{GJ}}{10^6\ \text{kJ}}\right) = 6{,}686.86\ \text{GJ/yr}$
>
> $S_{\text{annual}} = (6{,}686.86\ \text{GJ/yr})(\text{PHP } 1{,}150/\text{GJ}) = \text{PHP } 7{,}689{,}884/\text{yr}$
>
> > [!success] Answer
> > (a) $x_f = 11.71\%$, $\dot{m}_f = 421.6\ \text{kg/h}$; (b) $\dot{Q}_{\text{flash}} = 304.6\ \text{kW}$, $\dot{Q}_{\text{fuel, saved}} = 371.5\ \text{kW}$; (c) **PHP 7,689,884/yr** fuel savings.

## 7. Cogeneration (CHP) and trigeneration (CCHP)

### 7.1 Topping cycles, bottoming cycles and trigeneration

Conventional thermal power plants reject $55\%$ to $65\%$ of fuel energy to cooling towers or the atmosphere. **Cogeneration**, or **Combined Heat and Power (CHP)**, generates electricity and useful process heat sequentially from a single fuel source and raises overall fuel utilization to $70\%$ to $85\%$ *(Cengel & Boles, Ch. 10; Turner & Doty, Ch. 18)*. Adding a thermally driven **absorption chiller** to convert recovered exhaust heat into chilled water creates **trigeneration**, or **Combined Cooling, Heat, and Power (CCHP)**, which fits tropical industrial parks, hospitals, and commercial complexes with year-round cooling demand.

| Configuration | Energy sequence | Typical prime movers | Typical application |
|---|---|---|---|
| **Topping cycle** | Fuel produces **electricity first**; rejected exhaust or extraction steam supplies process heat | Gas turbine + HRSG, back-pressure or extraction steam turbine, reciprocating IC engine | Food processing, paper mills, hospitals, district cooling (CCHP) |
| **Bottoming cycle** | Fuel supplies **high-temperature process heat first**; waste exhaust generates electricity via an HRSG or ORC | Waste-heat steam turbine or Organic Rankine Cycle (ORC) | Cement kilns, glass furnaces, steel reheating furnaces |

### 7.2 CHP performance metrics and Fuel Energy Saving Ratio (FESR)

Four dimensionless ratios evaluate a CHP plant's thermodynamic and energy-conservation performance *(Cengel & Boles, Ch. 10; Capehart et al., Ch. 10)*:

$$\eta_e = \frac{\dot{W}_e}{\dot{Q}_f} \qquad \eta_q = \frac{\dot{Q}_u}{\dot{Q}_f} \qquad \text{EUF} = \frac{\dot{W}_e + \dot{Q}_u}{\dot{Q}_f} = \eta_e + \eta_q$$

$$\text{PHR} = \frac{\dot{W}_e}{\dot{Q}_u} = \frac{\eta_e}{\eta_q}$$

where $\dot{W}_e$ is net electrical power output, $\dot{Q}_u$ is useful thermal heat recovered, $\dot{Q}_f$ is primary fuel input rate, **EUF** is the **Energy Utilization Factor** (overall CHP efficiency), and **PHR** is the **Power-to-Heat Ratio** (electricity-to-heat ratio).

Because electricity is higher-grade energy than low-temperature heat, EUF alone does not prove primary fuel savings over separate generation. The **Fuel Energy Saving Ratio (FESR)**, also called **Primary Energy Savings (PES)**, compares CHP fuel input $\dot{Q}_{f,\text{CHP}}$ against the fuel that **Separate Heat and Power (SHP)** would burn using a reference grid power plant ($\eta_{e,\text{ref}}$) and a reference standalone boiler ($\eta_{q,\text{ref}}$):

$$\dot{Q}_{f,\text{SHP}} = \frac{\dot{W}_e}{\eta_{e,\text{ref}}} + \frac{\dot{Q}_u}{\eta_{q,\text{ref}}}$$

$$\text{FESR} = \text{PES} = \frac{\dot{Q}_{f,\text{SHP}} - \dot{Q}_{f,\text{CHP}}}{\dot{Q}_{f,\text{SHP}}} = 1 - \frac{1}{\dfrac{\eta_e}{\eta_{e,\text{ref}}} + \dfrac{\eta_q}{\eta_{q,\text{ref}}}}$$

A CHP system saves primary energy only when $\text{FESR} > 0$.

![[reem-ema-07-chp-vs-shp-energy-balance.webp|480]]
*Figure 7. Primary fuel energy comparison between Separate Heat and Power and Gas-Turbine CHP for Worked Example 9, showing 3.97 MW (24.1%) primary fuel savings.*

> [!example] Worked Example 9. Gas-turbine CHP performance and Fuel Energy Saving Ratio
> A gas-turbine topping CHP plant burns natural gas at a rate of $12.50\ \text{MW}$ (fuel LHV basis) to produce $4.00\ \text{MW}$ of net electricity and $5.50\ \text{MW}$ of process steam through a Heat Recovery Steam Generator (HRSG) for $7{,}500\ \text{h/yr}$. Separate generation uses a reference grid power plant at $\eta_{e,\text{ref}} = 40\%$ and an on-site boiler at $\eta_{q,\text{ref}} = 85\%$. Determine: (a) $\eta_e$, $\eta_q$, EUF, and PHR of the CHP unit, (b) separate heat and power fuel input $\dot{Q}_{f,\text{SHP}}$, and (c) FESR and annual primary fuel energy saved in $\text{MWh}_{\text{th}}/\text{yr}$. *(Adapted from Cengel & Boles, Ch. 10; Capehart et al., Ch. 10)*
>
> **Basis.** Steady-state energy balance; same electrical ($4.00\ \text{MW}$) and thermal ($5.50\ \text{MW}$) outputs for both CHP and SHP.
>
> **(a) CHP efficiencies, EUF and Power-to-Heat Ratio**
>
> $\eta_e = \dfrac{\dot{W}_e}{\dot{Q}_f} = \dfrac{4.00\ \text{MW}}{12.50\ \text{MW}} = 0.3200\ (32.0\%)$
>
> $\eta_q = \dfrac{\dot{Q}_u}{\dot{Q}_f} = \dfrac{5.50\ \text{MW}}{12.50\ \text{MW}} = 0.4400\ (44.0\%)$
>
> $\text{EUF} = \eta_e + \eta_q = 32.0\% + 44.0\% = 76.0\%$
>
> $\text{PHR} = \dfrac{\dot{W}_e}{\dot{Q}_u} = \dfrac{4.00\ \text{MW}}{5.50\ \text{MW}} = 0.7273$
>
> **(b) Reference Separate Heat and Power (SHP) fuel input**
>
> $\dot{Q}_{f,\text{SHP}} = \dfrac{4.00\ \text{MW}}{0.40} + \dfrac{5.50\ \text{MW}}{0.85} = 10.000 + 6.4706 = 16.4706\ \text{MW}$
>
> **(c) Fuel Energy Saving Ratio and annual primary fuel saved**
>
> $\text{FESR} = \dfrac{16.4706 - 12.50}{16.4706} = \dfrac{3.9706}{16.4706} = 0.2411\ (24.11\%)$
>
> $\text{Check: } \text{PES} = 1 - \dfrac{1}{\dfrac{0.32}{0.40} + \dfrac{0.44}{0.85}} = 1 - \dfrac{1}{0.8000 + 0.51765} = 0.2411\ (24.11\%)$
>
> $E_{\text{fuel, saved}} = (3.9706\ \text{MW})(7{,}500\ \text{h/yr}) = 29{,}779\ \text{MWh}_{\text{th}}/\text{yr}$
>
> > [!success] Answer
> > (a) $\eta_e = 32.0\%$, $\eta_q = 44.0\%$, $\text{EUF} = 76.0\%$, $\text{PHR} = 0.727$; (b) $\dot{Q}_{f,\text{SHP}} = 16.47\ \text{MW}$; (c) $\text{FESR} = 24.1\%$, saving **$29{,}779\ \text{MWh}_{\text{th}}/\text{yr}$** of primary fuel.

## 8. Self-checks

> [!question]- 1. An industrial facility consumes $600{,}000\ \text{kWh/yr}$ of electricity and $80{,}000\ \text{L/yr}$ of diesel ($\text{HHV} \approx 10.7\ \text{kWh}_{\text{eq}}/\text{L}$). Is it a Type 1 or Type 2 Designated Establishment under RA 11285 Sec. 19 and under DOE DC2023-12-0037?
> > [!success]- Answer
> > Total annual energy is $600{,}000 + (80{,}000)(10.7) = 1{,}456{,}000\ \text{kWh}_{\text{eq}}/\text{yr}$. Under the original 2019 RA 11285 Sec. 19 bands ($500{,}000$ to $4{,}000{,}000\ \text{kWh/yr}$), it is **Type 1** (CECO). Under the 2024 DOE DC2023-12-0037 industrial reclassification ($1{,}000{,}001$ to $8{,}000{,}000\ \text{kWh/yr}$), it moves up to **Type 2** (CEM). Always convert fuel to $\text{kWh}_{\text{eq}}$ and add it to electricity before classifying.

> [!question]- 2. A centrifugal fan in a purely friction-dominated duct system is fitted with a VFD and slowed to $80\%$ of its rated speed. By what percentage does ideal shaft power drop, and why would a boiler feedwater pump show a smaller percentage drop at $80\%$ flow?
> > [!success]- Answer
> > By the affinity law $P_2 / P_1 = (0.80)^3 = 0.512$, so ideal shaft power drops by **$48.8\%$**. A boiler feedwater pump works against a large fixed static boiler drum pressure ($H_{\text{static}}$), so its head cannot fall as $Q^2$ and speed stays much closer to rated speed; VFD savings therefore fall well below the cubic law.

> [!question]- 3. Why does a lighting retrofit in a tropical office building produce a larger electricity reduction than the lamp wattage drop alone, and what happens to that interactive effect in a heated winter climate?
> > [!success]- Answer
> > In a cooled space, every watt removed from lighting also removes $f_c$ watts of internal cooling load and cuts HVAC electrical input by an additional $f_c / \text{COP}$ watts. In a heated winter climate, the opposite occurs (a heating penalty): removing lamp heat forces the building heating system to supply slightly more heat.

> [!question]- 4. A $500\ \text{kW}$ plant improves its lagging power factor from $0.80$ to $0.96$. How many $\text{kVAR}$ of capacitors are required, and by what percentage do feeder $I^2R$ losses fall?
> > [!success]- Answer
> > $\tan(\arccos 0.80) = 0.7500$; $\tan(\arccos 0.96) = 0.29167$. $Q_c = 500(0.7500 - 0.29167) = 229.2\ \text{kVAR}$. Feeder $I^2R$ losses drop by $[1 - (0.80 / 0.96)^2] \times 100\% = 30.56\%$.

> [!question]- 5. A water-cooled chiller operates at $\text{COP} = 5.50$. Convert this performance to $\text{kW/TR}$ and $\text{EER}$ ($\text{Btu}/(\text{h}\cdot\text{W})$).
> > [!success]- Answer
> > $\text{kW/TR} = 3.51685 / 5.50 = 0.639\ \text{kW/TR}$; $\text{EER} = 3.41214 \times 5.50 = 18.77\ \text{Btu}/(\text{h}\cdot\text{W})$.

> [!question]- 6. Ducting an air compressor's intake from a $38\ ^\circ\text{C}$ mechanical room to $26\ ^\circ\text{C}$ outdoor air lowers intake temperature by $12\ ^\circ\text{C}$. Estimate the percentage compressor power saved using absolute temperatures.
> > [!success]- Answer
> > $(311.15 - 299.15) / 311.15 \times 100\% = 3.86\%$ (closely matching the $1\%$ per $3\ ^\circ\text{C}$ audit rule of thumb, which predicts $4.0\%$).

> [!question]- 7. A CHP plant has $\eta_e = 35\%$ and $\eta_q = 45\%$. Compared against a reference grid at $\eta_{e,\text{ref}} = 42\%$ and a standalone boiler at $\eta_{q,\text{ref}} = 82\%$, calculate its EUF and Primary Energy Savings (FESR).
> > [!success]- Answer
> > $\text{EUF} = 35\% + 45\% = 80.0\%$. $\text{FESR} = 1 - 1 / (0.35 / 0.42 + 0.45 / 0.82) = 1 - 1 / (0.8333 + 0.5488) = 27.65\%$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Facility Energy Baseline, EUI, SEC and Payback
- **Given:** Annual $\text{kWh}$, annual fuel volume or mass ($\rho$, $\text{HHV}$), floor area $A$, production $M$, CAPEX, and % savings.
- **Fast path:** Multiply $\text{kWh} \times 0.0036$ to get $\text{GJ}$; multiply $m_{\text{fuel}} \times \text{HHV} / 10^6$ to get $\text{GJ}$; divide total $\text{GJ}$ by $0.0036$ to get $\text{kWh}_{\text{eq}}$ for RA 11285 classification. Then $\text{EUI} = E / A$, $\text{SEC} = E / M$, and $\text{SPP} = C_0 / S_{\text{annual}}$.
- **Watch out for:** Forgetting to convert fuel volume ($\text{L}$) to mass ($\text{kg}$) using density $\rho$, or omitting fuel $\text{kWh}_{\text{eq}}$ when classifying a Designated Establishment.

### Pattern 2: Building OTTV, Lighting LPD and HVAC Interaction
- **Given:** $\text{WWR}$, $U_w$, $\text{TD}_{\text{eq}}$, $U_f$, $\Delta T$, $\text{SF}$, $\text{SC}$; or lamp count, wattage drop, hours, and HVAC $\text{COP}$.
- **Fast path:** $\text{OTTV} = (1 - \text{WWR}) U_w \text{TD}_{\text{eq}} + \text{WWR}\, U_f \Delta T + \text{WWR}(\text{SF})(\text{SC})$. For LED retrofits in air-conditioned rooms, multiply direct lighting savings by $(1 + f_c / \text{COP})$.
- **Watch out for:** Using $\text{WWR}$ instead of $(1 - \text{WWR})$ on the opaque wall term, or forgetting the $1000\ \text{W/kW}$ conversion.

### Pattern 3: Chiller COP, EER, kW/TR and IPLV
- **Given:** Part-load $\text{kW/TR}$ or COP at $100\%, 75\%, 50\%, 25\%$ load and annual $\text{TR}\cdot\text{h}$.
- **Fast path:** Use $\text{kW/TR} = 3.51685 / \text{COP} = 12 / \text{EER}$. For IPLV in $\text{kW/TR}$, take the **harmonic** weighted average: $1 / (0.01/A + 0.42/B + 0.45/C + 0.12/D)$.
- **Watch out for:** Taking an arithmetic average of $\text{kW/TR}$ values (only COP and EER use the linear $0.01 A + 0.42 B + 0.45 C + 0.12 D$ form).

### Pattern 4: Motor Efficiency Upgrade and VFD Affinity Laws
- **Given:** Rated $\text{kW}$, load factor $L_f$, $\eta_{\text{old}}$, $\eta_{\text{new}}$; or fan/pump duty cycle with flow fractions $Q/Q_d$.
- **Fast path:** Motor savings $\Delta P = L_f P_{\text{rated}}(1/\eta_{\text{old}} - 1/\eta_{\text{new}})$. VFD power in pure friction $= P_d (Q/Q_d)^3 / \eta_{\text{VFD}}$.
- **Watch out for:** Computing $\Delta P = P_{\text{shaft}}(\eta_{\text{new}} - \eta_{\text{old}})$ instead of dividing by each efficiency (the $1/\eta_{\text{old}} - 1/\eta_{\text{new}}$ form is always larger).

### Pattern 5: Power Factor Correction and Line-Loss Reduction
- **Given:** Active power $P$ ($\text{kW}$), initial $\text{PF}_1$, target $\text{PF}_2$, utility $\text{kVA}$ demand rate.
- **Fast path:** $Q_c = P(\tan\theta_1 - \tan\theta_2)$; $\Delta S = P(1/\text{PF}_1 - 1/\text{PF}_2)$; $I^2R$ loss reduction $= 1 - (\text{PF}_1 / \text{PF}_2)^2$.
- **Watch out for:** Changing $P$ when capacitors are added (capacitors change $Q$ and $S$, never $P$).

### Pattern 6: Flash Steam, Compressed Air and CHP FESR
- **Given:** Condensate pressures $P_1, P_2$; compressor intake temperatures $T_{1,\text{old}}, T_{1,\text{new}}$; or CHP $\dot{W}_e, \dot{Q}_u, \dot{Q}_f$ with reference efficiencies.
- **Fast path:** Flash fraction $x_f = (h_{f1} - h_{f2}) / h_{fg2}$ using **absolute** pressures. Intake cooling saves $(T_{\text{old}} - T_{\text{new}}) / T_{\text{old}}$ in **kelvin**. CHP $\text{FESR} = 1 - 1 / (\eta_e/\eta_{e,\text{ref}} + \eta_q/\eta_{q,\text{ref}})$.
- **Watch out for:** Plugging Celsius instead of kelvin into the compressor intake-cooling ratio, or using gauge pressures in steam tables.

## Appendix A. Formula Sheet

### Energy Auditing, Baselines and Economics

| Quantity | Formula | Units |
|---|---|---|
| Energy conversion | $1\ \text{kWh} = 3{,}600\ \text{kJ} = 0.0036\ \text{GJ}$ | $\text{kJ}$, $\text{GJ}$ |
| Energy Use Intensity | $\text{EUI} = E_{\text{annual}} / A_{\text{floor}}$ | $\text{kWh}_{\text{eq}}/(\text{m}^2\cdot\text{yr})$ |
| Specific Energy Consumption | $\text{SEC} = E_{\text{annual}} / M_{\text{production}}$ | $\text{GJ/tonne}$ |
| CUSUM variance | $\text{CUSUM}_n = \sum_{k=1}^{n}(E_{\text{actual},k} - E_{\text{baseline},k})$ | $\text{kWh}$ or $\text{GJ}$ |
| Simple Payback Period | $\text{SPP} = C_0 / S_{\text{annual}}$ | $\text{yr}$ |
| Net Present Value (uniform $S$) | $\text{NPV} = S_{\text{annual}}\left[\dfrac{1 - (1+i)^{-n}}{i}\right] - C_0$ | $\text{PHP}$ |
| Savings-to-Investment Ratio | $\text{SIR} = \text{PV}(\text{Savings}) / C_0$ | dimensionless |

### Building Envelope, Lighting and HVAC

| Quantity | Formula | Units |
|---|---|---|
| Overall Thermal Transfer Value | $\text{OTTV} = (1 - \text{WWR}) U_w \text{TD}_{\text{eq}} + \text{WWR}\, U_f \Delta T + \text{WWR}(\text{SF})(\text{SC})$ | $\text{W/m}^2$ |
| Lighting Power Density | $\text{LPD} = \sum P_{\text{luminaires}} / A_{\text{floor}}$ | $\text{W/m}^2$ |
| Lighting + HVAC total savings | $\Delta P_{\text{total}} = \Delta P_{\text{light}}\left(1 + \dfrac{f_c}{\text{COP}}\right)$ | $\text{kW}$ |
| Chiller efficiency conversions | $\text{kW/TR} = \dfrac{3.51685}{\text{COP}} = \dfrac{12}{\text{EER}}$; $\text{EER} = 3.41214\,\text{COP}$ | $\text{kW/TR}$, $\text{Btu}/(\text{h}\cdot\text{W})$ |
| AHRI 550/590 IPLV (COP / EER) | $\text{IPLV} = 0.01 A + 0.42 B + 0.45 C + 0.12 D$ | COP or EER |
| AHRI 550/590 IPLV ($\text{kW/TR}$) | $\text{IPLV}_{\text{kW/TR}} = \left(\dfrac{0.01}{A} + \dfrac{0.42}{B} + \dfrac{0.45}{C} + \dfrac{0.12}{D}\right)^{-1}$ | $\text{kW/TR}$ |

### Motors, VFDs and Power Factor Correction

| Quantity | Formula | Units |
|---|---|---|
| Motor efficiency upgrade savings | $\Delta P = L_f P_{\text{rated}}\left(\dfrac{1}{\eta_{\text{old}}} - \dfrac{1}{\eta_{\text{new}}}\right)$ | $\text{kW}$ |
| Centrifugal affinity laws | $\dfrac{Q_2}{Q_1} = \dfrac{N_2}{N_1}$, $\dfrac{H_2}{H_1} = \left(\dfrac{N_2}{N_1}\right)^2$, $\dfrac{P_2}{P_1} = \left(\dfrac{N_2}{N_1}\right)^3$ | dimensionless |
| VFD electrical input (pure friction) | $P_{\text{in, VFD}} = \dfrac{P_{\text{design}}}{\eta_{\text{VFD}}}\left(\dfrac{Q}{Q_{\text{design}}}\right)^3$ | $\text{kW}$ |
| Power triangle | $S = \sqrt{P^2 + Q^2}$, $\text{PF} = \cos\theta = P / S$, $Q = P\tan\theta$ | $\text{kVA}$, $\text{kW}$, $\text{kVAR}$ |
| Capacitor bank sizing | $Q_c = P(\tan\theta_1 - \tan\theta_2)$ | $\text{kVAR}$ |
| Feeder $I^2R$ loss reduction | $\dfrac{\Delta P_{\text{loss}}}{P_{\text{loss},1}} = 1 - \left(\dfrac{\text{PF}_1}{\text{PF}_2}\right)^2$ | dimensionless |

### Compressed Air, Steam Recovery and Cogeneration

| Quantity | Formula | Units |
|---|---|---|
| Choked air leak mass flow | $\dot{m}_{\text{leak}} = C_d A P_{\text{abs}}\sqrt{\dfrac{k}{R T}}\left(\dfrac{2}{k+1}\right)^{\frac{k+1}{2(k-1)}}$ | $\text{kg/s}$ |
| Compressor intake air cooling | $\dfrac{\Delta P}{P_1} = \dfrac{T_{1,\text{old}} - T_{1,\text{new}}}{T_{1,\text{old}}}$ ($T$ in $\text{K}$) | dimensionless |
| Flash steam mass fraction | $x_f = \dfrac{h_{f1} - h_{f2}}{h_{fg2}}$ | $\text{kg steam/kg cond}$ |
| Flash steam fuel savings | $\dot{Q}_{\text{fuel, saved}} = \dfrac{\dot{m}_f(h_{g2} - h_{\text{mu}})}{\eta_{\text{boiler}}}$ | $\text{kW}$ |
| CHP Energy Utilization Factor | $\text{EUF} = \dfrac{\dot{W}_e + \dot{Q}_u}{\dot{Q}_f} = \eta_e + \eta_q$ | dimensionless |
| CHP Power-to-Heat Ratio | $\text{PHR} = \dfrac{\dot{W}_e}{\dot{Q}_u} = \dfrac{\eta_e}{\eta_q}$ | dimensionless |
| Fuel Energy Saving Ratio (PES) | $\text{FESR} = 1 - \dfrac{1}{\dfrac{\eta_e}{\eta_{e,\text{ref}}} + \dfrac{\eta_q}{\eta_{q,\text{ref}}}}$ | dimensionless |

## Appendix B. Board Traps

1. **RA 11285 fuel exclusion:** Omitting diesel, bunker oil, or LPG (converted to $\text{kWh}_{\text{eq}}$) when checking whether a plant exceeds Type 1 or Type 2 Designated Establishment thresholds undercounts total energy and assigns the wrong compliance tier.
2. **2019 statute vs. 2024 DOE industrial bands:** Older review questions use the 2019 statutory Type 1 band ($500{,}000$ to $4{,}000{,}000\ \text{kWh/yr}$), whereas DOE DC2023-12-0037 lowered industrial Type 1 to $50{,}001$ to $1{,}000{,}000\ \text{kWh/yr}$ and added Type 3 ($> 8{,}000{,}000\ \text{kWh/yr}$). Read the stem for the year or circular cited.
3. **Arithmetic average for IPLV in $\text{kW/TR}$:** The AHRI 550/590 weights ($0.01, 0.42, 0.45, 0.12$) combine linearly for COP and EER, but **harmonically** for $\text{kW/TR}$.
4. **Motor efficiency subtraction error:** Writing $\Delta P = P_{\text{shaft}}(\eta_{\text{new}} - \eta_{\text{old}})$ underestimates savings; the exact expression is $P_{\text{shaft}}(1/\eta_{\text{old}} - 1/\eta_{\text{new}})$.
5. **Forgetting motor load factor $L_f$:** Multiplying rated nameplate $\text{kW}$ directly without $L_f$ assumes the motor runs at $100\%$ load continuously and overstates savings.
6. **Applying $P \propto Q^3$ with high static head:** In open pumping systems with large elevation or boiler pressure head, actual VFD power stays well above the cubic affinity curve.
7. **Assuming capacitors reduce active power $P$:** Shunt capacitors cut reactive power $Q$, apparent power $S$, and line current $I$, reducing utility demand charges and feeder $I^2R$ losses, but the motor's active shaft load $P$ stays constant.
8. **Using Celsius in the compressor intake-cooling ratio:** Writing $(40 - 28)/40 = 30\%$ instead of $(313.15 - 301.15)/313.15 = 3.83\%$ produces an error of nearly an order of magnitude.
9. **Gauge pressure in steam tables and choked orifice equations:** Always add $P_{\text{atm}} = 101.325\ \text{kPa}$ before looking up $h_f$ and $h_{fg}$ or computing choked air leak flow.
10. **Ignoring HVAC cooling interaction in tropical lighting retrofits:** Cutting $1\ \text{kW}$ of office lighting saves $1 + f_c / \text{COP}$ kilowatts of total building electrical demand during cooling hours.
11. **Confusing EUF with FESR in cogeneration:** A high EUF ($75\%$) compares total output to CHP fuel input, but only $\text{FESR} > 0$ proves that CHP burns less primary fuel than separate grid power plus a standalone boiler.
12. **Simple Payback ignoring project life:** Two ECMs with the same 2-year SPP have very different economic value if one lasts 3 years and the other lasts 15 years; use NPV or LCC for capital selection.

## Appendix C. Source Index and Figure Specifications

### Source Index

| Source | Sections / Pages Used | Where Placed in Pack |
|---|---|---|
| Republic Act No. 11285 (Energy Efficiency and Conservation Act of 2019) | Sec. 4, 14, 19 to 22, 25 | Sections 1.1, 1.2, 2.1, Worked Example 1, Self-check 1, Appendix B |
| DOE Department Circular No. DC2023-12-0037 (Industrial DE Reclassification) | Industrial thresholds & $\text{kWh}_{\text{eq}}$ rule | Section 1.2, Worked Example 1, Footnote `[^ra11285-bands]` |
| ASHRAE Standard 211-2018 (Commercial Building Energy Audits) | Sec. 3 to 5 (Levels 1, 2, 3; EUI) | Sections 1.1, 2.1, Figure 1 |
| ISO 50001:2018 (Energy Management Systems) | Clauses 4 to 10 (PDCA, EnB, EnPI, SEU) | Section 1.3, Figure 1, Figure 2 |
| DPWH Philippine Green Building Code (2015) & 2010 PSVARE Standards | Sec. 10.2 to 10.6; Table 11 LPD limits | Sections 3.1, 3.2, 3.3, Worked Example 2 |
| AHRI Standard 550/590 | IPLV part-load weighting (100/75/50/25%) | Section 3.3, Worked Example 3, Appendix A |
| Turner & Doty, *Energy Management Handbook* (8th ed.) | Ch. 3, 5, 11, 13, 18 | Sections 1.1, 1.3, 2.2, 3.1, 3.3, 4.2, 5.1, 5.2, 6.1, 6.2, 7.1 |
| Capehart, Turner & Kennedy, *Guide to Energy Management* (8th ed.) | Ch. 2, 4, 6, 8, 10 | Sections 1.1, 2.2, 4.1, 5.1, 7.2, Worked Examples 1, 4, 5, 6, 9 |
| US DOE Advanced Manufacturing Office Sourcebooks | Motors, Pumps/Fans, Compressed Air, Steam | Sections 4.1, 4.2, 6.1, 6.2, Worked Examples 4, 5, 7 |
| Cengel & Boles, *Thermodynamics* (8e SI) | Ch. 5, Ch. 10 (CHP), Table A-5 (IAPWS-IF97) | Sections 6.2, 7.1, 7.2, Worked Examples 8, 9, Footnote `[^steam-table-diff]` |

### Figure Specifications (`Images/`)

| Filename (`.webp`) | Section | Content and Data Basis |
|---|---|---|
| `reem-ema-01-audit-levels-iso50001.webp` | Section 1.1 | Two-panel diagram: ASHRAE 211 / RA 11285 Level 1 to 3 audit depth and accuracy alongside ISO 50001:2018 PDCA cycle |
| `reem-ema-02-cusum-and-lcc-payback.webp` | Section 2.2 | Two-panel plot: CUSUM cumulative energy variance tracking chart and Worked Example 1 undiscounted vs. 10% discounted cash-flow curve |
| `reem-ema-03-building-envelope-hvac-balance.webp` | Section 3.3 | Two-panel plot: Worked Example 2 facade OTTV breakdown (60.2% solar) and Worked Example 3 chiller $\text{kW/TR} = 3.517/\text{COP}$ IPLV shift |
| `reem-ema-04-vfd-affinity-vs-throttling.webp` | Section 4.2 | Normalized electrical input power vs. flow (%) comparing outlet damper, inlet guide vanes, VFD with 30% static head, and pure-friction VFD (Worked Example 5) |
| `reem-ema-05-power-triangle-pf-correction.webp` | Section 5.2 | Two-panel plot: Worked Example 6 power triangle ($400\ \text{kW}$, $\text{PF}\ 0.75 \to 0.95$, $Q_c = 221.3\ \text{kVAR}$) and $\text{kVAR/kW}$ sizing curves |
| `reem-ema-06-compressed-air-loss-breakdown.webp` | Section 6.1 | Two-panel plot: Industrial compressed air electrical input split (80/10/10%) and choked orifice leak power vs. diameter at 600, 700, 800 kPa gauge (Worked Example 7) |
| `reem-ema-07-chp-vs-shp-energy-balance.webp` | Section 7.2 | Horizontal stacked energy balance comparing Separate Heat & Power ($16.47\ \text{MW}$ fuel) vs. Gas-Turbine CHP ($12.50\ \text{MW}$ fuel, $\text{FESR} = 24.1\%$) from Worked Example 9 |

[^ra11285-bands]: Republic Act No. 11285 Sec. 19 (2019) originally defined Type 1 Designated Establishments at $500{,}000$ to $4{,}000{,}000\ \text{kWh/yr}$ and Type 2 at $> 4{,}000{,}000\ \text{kWh/yr}$. On December 18, 2023 (effective January 11, 2024), DOE issued Department Circular No. DC2023-12-0037 reclassifying industrial DEs into Type 1 ($50{,}001$ to $1{,}000{,}000\ \text{kWh/yr}$), Type 2 ($1{,}000{,}001$ to $8{,}000{,}000\ \text{kWh/yr}$), and Type 3 ($> 8{,}000{,}000\ \text{kWh/yr}$). Both sets are retained because Philippine ME board items may still reference the 2019 statutory figures. *(RA 11285, Sec. 19; DOE DC2023-12-0037)*

[^intake-rule]: The widely quoted industrial rule of thumb ("$1\%$ compressor power saved per $3\ ^\circ\text{C}$ drop in intake air temperature") is the linearization of $\Delta T / T_1$ near $T_1 \approx 300\ \text{K}$ ($3 / 300 = 1.0\%$). At higher compressor-room temperatures ($40\ ^\circ\text{C} = 313.15\ \text{K}$), the exact ratio gives $3 / 313.15 = 0.96\%$ per $3\ ^\circ\text{C}$. *(US DOE AMO)*

[^steam-table-diff]: Saturated water enthalpies in Worked Example 8 follow IAPWS-IF97 (Cengel & Boles, 8e SI, Table A-5). Older Philippine board reviewers quoting Keenan and Keyes steam tables list $h_f \approx 762.8\ \text{kJ/kg}$ at $1.0\ \text{MPa}$ and $h_{fg} \approx 2{,}201.9\ \text{kJ/kg}$ at $0.20\ \text{MPa}$, which changes the flash fraction by less than $0.02$ percentage points. *(Cengel & Boles, Table A-5, p. 916)*
