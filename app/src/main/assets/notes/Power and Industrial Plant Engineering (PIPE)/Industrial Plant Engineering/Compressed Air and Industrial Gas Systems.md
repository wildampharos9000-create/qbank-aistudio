---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Industrial Plant Engineering
topic: "Compressed air & gas compressors"
subtopic:
  - "Air systems & accessories"
board-subject: PIPE
semester: 4th Year - 2nd Semester
status: unread
needs:
  - "[[Air Compressors]]"
  - "[[Piping Systems]]"
sources:
  - "Capote & Mandawe, Industrial Plant Engineering, Ch. 2 Compressors (pp. II-1 to II-23)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 18 Piping System (pp. 625-626)"
  - "ASME Boiler and Pressure Vessel Code, Section VIII Div. 1 (UG-27)"
  - "ISO 8573-1:2010 Compressed air - Contaminants and purity classes"
  - "ANSI/ASME A13.1, PSME Code & PD 1096 pipe identification standards"
tags:
  - compressed-air
  - industrial-plant-engineering
  - air-systems-and-accessories
---

# Compressed Air and Industrial Gas Systems

> [!abstract] Overview
> - **Section 1** maps the full plant compressed-air train from intake louver to point-of-use FRL and works plant air demand estimation using load factors, diversity, leakage allowance, and site FAD conversion (Worked Example 1).
> - **Section 2** covers compressor selection and capacity control, air receiver functions and mandatory safety fittings, receiver storage sizing, Capote & Mandawe pump-up time, and ASME Section VIII Div. 1 shell thickness (Worked Example 2).
> - **Section 3** derives aftercooler moisture condensation from Dalton's law, compares refrigerated, desiccant, and membrane dryers, and sets out ISO 8573-1 air quality classes (Worked Example 3).
> - **Section 4** compares ring-main and dead-end distribution headers, pipe sloping, top-takeoff goosenecks, drip legs, pressure drop limits, and ANSI/ASME A13.1 vs. PSME pipe color codes.
> - **Section 5** summarizes industrial gas supply systems (nitrogen, oxygen, acetylene, ammonia, and fuel gases) and their material compatibility and pressure limits.
> - **Section 6** covers ultrasonic leak detection, choked orifice leak flow, and energy optimization levers including intake air cooling and pressure reduction (Worked Example 4).
> - **Section 7** gives seven folded self-checks, followed by the 3-Minute Solving Guide and Appendices A to C.

**Sources.** Compressor thermodynamics, staging, and reservoir charging problems come from Capote & Mandawe, *Industrial Plant Engineering*, Chapter 2 *Compressors*, cited as *(Capote & Mandawe, IPE, p. II-n)*. Piping definitions, industrial air pipe thickness, and Philippine pipe color codes come from Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 18 *Piping System*, cited as *(Capote & Mandawe, PPE, p. n)*, alongside the *PSME Code* and *PD 1096*. Vessel wall design follows *ASME BPVC Section VIII, Division 1 (UG-27)*, air purity classes follow *ISO 8573-1:2010*, and moisture thermodynamics follow standard psychrometric/steam relations.

**How to read this pack.** Read Sections 1 through 4 in sequence to follow the air physically from the compressor intake through cooling, storage, drying, and piping to the pneumatic tool. Sections 5 and 6 cover specialty industrial gases and plant energy audits. Use Section 7 and the Board-Exam Solving Guide for rapid numerical recall.

**Assumed background.** Reciprocating and multistage compressor work, volumetric efficiency, and free air delivered from [[Air Compressors]]; pipe schedules, valves, and industrial air pipe wall thickness from [[Piping Systems]]; thin-walled hoop stress from [[Pressure Vessels]]; and ideal-gas mixtures from [[Thermodynamic Properties and Processes of Gases and Vapors]].

---

## 1. Plant air system architecture and demand estimation

### 1.1 The plant air train

Walk into an industrial compressor room and you will not see a compressor discharging straight into a shop line. A bare compressor delivers hot ($150\text{--}180\ ^\circ\text{C}$), pulsating, oil-mist-laden, and moisture-saturated gas that damages pneumatic seals, rusts steel headers, fouls control valves, and trips instruments. Every plant air station therefore arranges equipment in a **wet side** (heat rejection and bulk liquid removal) followed by a **dry side** (fine filtration, drying, and pressure-buffered distribution).

![[ipe-air-01-plant-air-train.png|760]]
*Fig. 1. Plant compressed-air train from intake louver to point-of-use FRL, showing the wet-side condensate removal zone and dry-side distribution.*

1. **Intake filter and silencer.** Keeps dust (typically down to $5\ \mu\text{m}$) out of cylinder rings or screw rotors and cuts intake pulsation noise. Ducted from a cool, shaded exterior wall rather than hot compressor-room air.
2. **Air compressor.** Raises atmospheric air from $\sim 101\ \text{kPa}$ to plant pressure (usually $700\text{--}850\ \text{kPa(g)}$).
3. **Aftercooler.** A water-cooled or air-cooled heat exchanger right after the compressor discharge cools air down to within $5\text{--}10\ ^\circ\text{C}$ of the cooling medium ($\sim 30\text{--}40\ ^\circ\text{C}$) so bulk water vapor condenses *(Capote & Mandawe, IPE, p. II-7; standard plant practice)*.
4. **Moisture separator.** A centrifugal or baffle vessel bolted at the aftercooler outlet that spins liquid droplets out of the airstream before they reach the tank.
5. **Wet air receiver.** A vertical or horizontal steel pressure vessel that damps compressor pulsations, settles remaining water and entrained compressor oil, and provides storage buffer *(standard plant practice)*.
6. **Particulate and coalescing filters.** Pre-filters ($1\text{--}3\ \mu\text{m}$) protect the dryer from scale; coalescing filters ($0.01\ \mu\text{m}$) capture sub-micron oil aerosols so oil does not foul desiccant beds or downstream controls.
7. **Compressed air dryer.** Refrigerated, desiccant, or membrane unit that lowers the **pressure dew point (PDP)** below the coldest ambient temperature the plant pipe will see.
8. **Dry air receiver (optional in smaller plants).** Supplies sudden peak surges downstream of the dryer without overloading the dryer's flow rating.
9. **Distribution header and point-of-use FRL.** Sloped ring-main piping feeding each tool through a **Filter-Regulator-Lubricator (FRL)** assembly.

> [!tip] Quick fact
> Most plant air headers are maintained at **110 to 130 psig** ($\approx 760\text{ to }900\ \text{kPa(g)}$) so that pneumatic tools rated for **70 to 90 psig** ($\approx 480\text{ to }620\ \text{kPa(g)}$) still receive their full working pressure after dryer, filter, pipe, and flexible hose losses.

### 1.2 Estimating plant air demand and converting to site FAD

Adding up the nameplate air consumption of every pneumatic wrench, hoist, and blow gun in a factory always oversizes the compressor. Tools do not run continuously during a shift, and not every workstation triggers at the exact same second. Instead, plant air demand is built up in four stages: connected load, duty-cycle load, system simultaneity, and allowances for leaks and growth.

> [!info] Free Air Delivered (FAD)
> **Free Air Delivered (FAD)** is the actual volume flow rate of compressed air discharged by the compressor, restated at the **ambient pressure and temperature at the compressor intake** *(Capote & Mandawe, IPE, p. II-3)*.
>
> Formula: $Q_{\text{FAD,site}} = Q_{\text{std}}\left(\dfrac{P_{\text{std}}}{P_1}\right)\left(\dfrac{T_1}{T_{\text{std}}}\right)$
>
> Units: $\text{m}^3/\text{min}$ or $\text{L/s}$ ($\text{cfm}$); $P$ and $T$ must be **absolute**.

> [!info] Load factor and diversity (simultaneity) factor
> **Load factor ($LF$)** is the fraction of operating time an individual pneumatic tool actually consumes air during its work cycle (for example, an impact wrench drawing air 35% of the cycle has $LF = 0.35$).
>
> **Simultaneity (usage) factor ($u_{\text{sim}}$)** is the fraction of total load-factored tools expected to operate concurrently at peak plant production ($u_{\text{sim}} \le 1.0$).[^diversity-split]

Summing over all $k$ tool groups gives the base operating demand, to which **leakage allowance ($f_{\text{leak}}$)** (5–10% for a new or tight plant; 15–30% for an unmaintained plant) and **future expansion ($f_{\text{exp}}$)** (typically 10–25%) are applied:

$$Q_{\text{design,std}} = \left(\sum_{i=1}^{k} N_i \, Q_{\text{tool},i} \, LF_i\right) u_{\text{sim}} \,(1 + f_{\text{leak}})(1 + f_{\text{exp}})$$

Because tool catalogs quote consumption at **standard air** (commonly $101.325\ \text{kPa}$ and $20\ ^\circ\text{C}$, or $15\ ^\circ\text{C}$ under ISO 1217),[^std-air] the compressor must be sized for the **site intake FAD** at local barometric pressure $P_1$ and summer intake temperature $T_1$. Hot or high-altitude intake air is less dense, so the compressor must sweep a larger intake volume to deliver the same standard mass of air.

> [!example] Worked Example 1. Plant air demand estimation and site FAD correction (practice problem)
> A fabrication shop operates the following pneumatic equipment rated at standard conditions ($101.325\ \text{kPa}$, $20\ ^\circ\text{C}$): (a) 6 impact wrenches at $0.45\ \text{m}^3/\text{min}$ FAD each ($LF = 0.35$); (b) 3 rotary grinders at $0.85\ \text{m}^3/\text{min}$ FAD each ($LF = 0.60$); (c) 2 pneumatic clamping stations at $0.60\ \text{m}^3/\text{min}$ FAD each ($LF = 0.80$). Apply a simultaneity factor of $0.85$, a $10\%$ leakage allowance, and a $15\%$ future expansion margin. Determine (a) the design capacity at standard conditions and (b) the required compressor FAD at site intake conditions of $98.0\ \text{kPa}$ and $35\ ^\circ\text{C}$.
>
> **Basis.** Steady-state ideal-gas mass equivalence between standard air ($293.15\ \text{K}$) and site intake air ($308.15\ \text{K}$); allowances applied multiplicatively.
>
> **1. Load-factored demand by tool group**
>
> Impact wrenches: $Q_a = 6(0.45\ \text{m}^3/\text{min})(0.35) = 0.945\ \text{m}^3/\text{min}$
>
> Rotary grinders: $Q_b = 3(0.85\ \text{m}^3/\text{min})(0.60) = 1.530\ \text{m}^3/\text{min}$
>
> Clamping stations: $Q_c = 2(0.60\ \text{m}^3/\text{min})(0.80) = 0.960\ \text{m}^3/\text{min}$
>
> Sum of load-factored demands: $\sum N_i Q_i LF_i = 0.945 + 1.530 + 0.960 = 3.435\ \text{m}^3/\text{min}$ (out of $6.45\ \text{m}^3/\text{min}$ total connected load)
>
> **2. Simultaneity, leakage, and expansion allowances**
>
> $Q_{\text{sim}} = (3.435\ \text{m}^3/\text{min})(0.85) = 2.920\ \text{m}^3/\text{min}$
>
> $Q_{\text{design,std}} = (2.91975\ \text{m}^3/\text{min})(1 + 0.10)(1 + 0.15) = 3.6935\ \text{m}^3/\text{min}$
>
> **3. Site intake FAD conversion**
>
> $Q_{\text{FAD,site}} = Q_{\text{design,std}}\left(\dfrac{P_{\text{std}}}{P_1}\right)\left(\dfrac{T_1}{T_{\text{std}}}\right)$
>
> $Q_{\text{FAD,site}} = (3.6935\ \text{m}^3/\text{min})\left(\dfrac{101.325\ \text{kPa}}{98.0\ \text{kPa}}\right)\left(\dfrac{35 + 273.15\ \text{K}}{20 + 273.15\ \text{K}}\right) = 4.014\ \text{m}^3/\text{min}$
>
> > [!success] Answer
> > (a) Design capacity at standard conditions: **$3.69\ \text{m}^3/\text{min}$ FAD**; (b) Required site compressor capacity: **$4.01\ \text{m}^3/\text{min}$ FAD** (about $8.7\%$ larger than the standard rating because of warm, lower-pressure site air).

---

## 2. Compressor selection, capacity control and receiver sizing

### 2.1 Selecting the compressor and capacity control method

In [[Air Compressors]], reciprocating units reach the highest pressures ($> 10\ \text{bar}$) while dynamic centrifugal/axial units cover massive steady flows ($> 150\ \text{m}^3/\text{min}$). For general factory air at $700\text{--}850\ \text{kPa(g)}$ ($100\text{--}125\ \text{psig}$), **oil-flooded rotary screw compressors** dominate continuous 24/7 service because they have no suction or discharge valves and produce low pulsation; **oil-free rotary screw** or scroll compressors serve food, pharmaceutical, beverage, and electronics plants; **reciprocating** compressors remain common below $15\ \text{kW}$ or for intermittent high-pressure duty (such as diesel engine starting bottles at $30\ \text{bar}$).

Because plant demand swings over a shift, the compressor control strategy determines part-load electricity waste:

| Control method | How it regulates output | Part-load power & best use |
|---|---|---|
| **Start / Stop** | Pressure switch turns drive motor on at $P_{\min}$ and off at $P_{\max}$ | Zero idle power, but limited by motor thermal starts per hour ($\le 6\text{--}10/\text{h}$); small intermittent units ($< 15\ \text{kW}$) with generous receivers |
| **Load / Unload (Constant-speed)** | Unloader holds suction valves open (reciprocating) or closes inlet butterfly and blows down sump (screw) at $P_{\max}$ | Draws **$25\text{--}35\%$ of full-load power** while delivering $0\%$ air; needs a large receiver to prevent rapid short-cycling |
| **Inlet Modulation** | Throttling valve chokes compressor suction as header pressure rises | Poor efficiency: draws **$\sim 70\%$ power at zero flow**; suitable only near full load ($> 80\%$ demand) |
| **Variable Speed Drive (VFD)** | Inverter varies motor RPM to match air demand directly | Highest part-load efficiency: power tracks demand nearly linearly down to $\sim 20\text{--}25\%$ speed; ideal for trim compressors |

> [!info] Unloader
> An **unloader** is a control mechanism on an air compressor that relieves trapped cylinder pressure during startup and holds intake valves open (or closes the intake port) once receiver pressure reaches the upper setpoint, letting the compressor idle at low power without stopping the motor *(Capote & Mandawe, IPE; standard plant practice)*.

### 2.2 Air receiver functions and mandatory fittings

An **air receiver** is a vertical or horizontal cylindrical steel pressure vessel installed downstream of the compressor (and ideally after the aftercooler and separator). Without a receiver, every reciprocating piston stroke sends pressure spikes down the header, and every valve opening drops line pressure immediately; the compressor hunts and risks burning out its motor starter.

![[ipe-air-02-receiver-sizing-and-stress.png|760]]
*Fig. 2. (a) Sawtooth receiver pressure-time buffer cycle during load/unload operation; (b) ASME Section VIII Div. 1 UG-27 hoop-stress free body and mandatory safety appurtenances.*

An air receiver performs four physical jobs in the plant *(standard plant practice)*:
1. **Damps pressure pulsations** from reciprocating pistons or screw discharge ports.
2. **Stores pressurized air volume** to supply short peak surges and limit compressor load/unload or start/stop cycle frequency.
3. **Collects condensed water and entrained oil/grease** suspended in the air by slowing flow velocity so gravity settles liquid to the bottom dished head.
4. **Stabilizes pressure feedback** for the compressor pressure switch or transducer.

> [!tip] Quick fact
> Under ASME BPVC Section VIII and Philippine plant practice, every air receiver **must** be installed with a **safety (pressure relief) valve** set at or below the vessel Maximum Allowable Working Pressure (MAWP) with no shutoff valve between it and the tank, and a **drain valve** at the lowest point of the shell to blow out accumulated water and oil.

### 2.3 Storage volume and pump-up time

Treat the receiver of fixed volume $V$ as an isothermal rigid control volume at temperature $T_r \approx T_{\text{atm}}$ (valid when air enters from an aftercooler near ambient temperature). By the ideal gas law, the mass of air inside at absolute pressure $P$ is $m = \frac{P V}{R T_r}$. When the receiver supplies a net free-air drawdown flow $Q_{\text{net}} = Q_{\text{demand}} - Q_{\text{comp}}$ (measured at $P_{\text{atm}}, T_{\text{atm}}$) over time $t$, pressure falls from $P_{\max}$ to $P_{\min}$ ($\Delta P = P_{\max} - P_{\min}$):

$$\Delta m = \frac{(P_{\max} - P_{\min})\,V}{R T_r} = \frac{P_{\text{atm}}\,Q_{\text{net}}\,t}{R T_{\text{atm}}}$$

Canceling $R$ and $T_r \approx T_{\text{atm}}$ yields the standard receiver sizing equation:

$$V = \frac{Q_{\text{net}}\,P_{\text{atm}}\,t}{P_{\max} - P_{\min}} = \frac{Q_{\text{net}}\,P_{\text{atm}}\,t}{\Delta P}$$

where $V$ is receiver volume ($\text{m}^3$), $Q_{\text{net}}$ is net drawdown rate ($\text{m}^3/\text{min}$ FAD), $t$ is allowable hold time ($\text{min}$), and $P_{\text{atm}}$ and $\Delta P$ share the same pressure units ($\text{kPa}$ or $\text{bar}$). Note two immediate special cases:
- **Zero-delivery unload / power outage:** $Q_{\text{net}} = Q_{\text{demand}}$ (the full plant demand draws down the tank).
- **Pump-up (reservoir charging) time** *(Capote & Mandawe, IPE, Prob. 22, p. II-22)*: With all downstream valves shut, a compressor of capacity $Q_{\text{FAD}}$ raises a receiver of volume $V$ from $P_1$ to $P_2$ in time:

$$t_{\text{pump}} = \frac{V\,(P_2 - P_1)}{Q_{\text{FAD}}\,P_{\text{atm}}}$$

As a quick sizing rule of thumb for load/unload screw compressors, plant designers often pick $V$ in liters equal to $10\text{ to }15$ times the compressor FAD in $\text{L/s}$ (or in $\text{m}^3$, roughly $0.2\text{ to }0.3$ times the FAD in $\text{m}^3/\text{min}$).

### 2.4 Receiver shell wall thickness (ASME VIII vs. thin-wall hoop)

A cylindrical receiver under internal gauge design pressure $P$ tends to split lengthwise along a longitudinal seam (hoop stress, twice the longitudinal stress) as derived in [[Pressure Vessels]]. For welded unfired pressure vessels, **ASME Boiler and Pressure Vessel Code (BPVC), Section VIII, Division 1, Paragraph UG-27(c)(1)** governs the minimum required cylindrical shell thickness:

$$t = \frac{P\,R}{S\,E - 0.6\,P} + C = \frac{P\,D_i}{2\,S\,E - 1.2\,P} + C$$

where $R = D_i/2$ is the **inside radius** (mm), $P$ is internal design pressure (MPa or kPa), $S$ is the maximum allowable tensile stress of the plate at design temperature (MPa or kPa), $E$ is the longitudinal weld joint efficiency ($1.00$ for full radiography, $0.85$ for spot radiography, $0.70$ for no radiography), and $C$ is the corrosion allowance (typically $1.5\text{ to }3.0\ \text{mm}$ for air receivers because wet condensate corrodes carbon steel). The $-0.6P$ denominator term accounts for the non-uniform Lamé stress distribution across a finite wall when using the inside radius $R$ (valid for $t \le 0.5R$ or $P \le 0.385\,S\,E$).

> [!note] Authority & Convention Flag: ASME UG-27 vs. Thin-Wall Board Shortcut
> Some older Philippine board problems compute receiver wall thickness using the elementary thin-wall hoop formula $t = \frac{P D}{2 S}$ (or $\frac{P D}{2 S E}$) without the $-0.6P$ term or corrosion allowance. At typical air-receiver pressures ($P \approx 0.7\text{--}1.0\ \text{MPa}$) and steel allowable stresses ($S \approx 95\text{--}138\ \text{MPa}$), the $-0.6P$ correction adds under $1\%$ to the pressure thickness, whereas corrosion allowance $C$ adds $1.5\text{--}3.0\ \text{mm}$. Use **ASME UG-27** for code design; if a board MCQ states only $P$, $D$, and $S$ with no $E$ or $C$, check both $\frac{PD}{2S}$ and $\frac{PR}{S - 0.6P}$ against the rounded commercial plate thickness.

> [!example] Worked Example 2. Air receiver storage sizing and ASME shell thickness (practice problem)
> A compressed-air plant must bridge a peak demand drawdown where net outflow from the receiver is $Q_{\text{net}} = 9.0\ \text{m}^3/\text{min}$ FAD for $t = 1.5\ \text{min}$ while pressure drops from $750\ \text{kPa(g)}$ to $650\ \text{kPa(g)}$ ($P_{\text{atm}} = 101.325\ \text{kPa}$).
> (a) Find the required receiver storage volume $V$.
> (b) If the vessel is fabricated from SA-516 Grade 70 carbon steel ($S = 138\ \text{MPa}$) with inside diameter $D_i = 1500\ \text{mm}$, longitudinal weld joint efficiency $E = 0.85$, design pressure $P = 0.85\ \text{MPa}$ (gauge, above relief setting), and corrosion allowance $C = 1.5\ \text{mm}$, find the minimum shell thickness by ASME Section VIII Div. 1 (UG-27) and compare with the thin-wall hoop formula.
> (c) Check the pump-up time of a $22\ \text{m}^3$ high-pressure starting reservoir charged from $19\ \text{bar(g)}$ to $30\ \text{bar(g)}$ by a compressor delivering $4.306\ \text{m}^3/\text{min}$ FAD at $P_{\text{atm}} = 1.01\ \text{bar}$ *(Capote & Mandawe, IPE, Prob. 22, p. II-22)*.
>
> **Basis.** Isothermal receiver gas ($T_r \approx T_{\text{atm}}$); circumferential stress governs UG-27 ($P = 0.85\ \text{MPa} \le 0.385 \times 138 \times 0.85 = 45.16\ \text{MPa}$).
>
> **(a) Required receiver volume**
>
> $\Delta P = 750\ \text{kPa(g)} - 650\ \text{kPa(g)} = 100\ \text{kPa}$
>
> $V = \dfrac{Q_{\text{net}}\,P_{\text{atm}}\,t}{\Delta P} = \dfrac{(9.0\ \text{m}^3/\text{min})(101.325\ \text{kPa})(1.5\ \text{min})}{100\ \text{kPa}} = 13.68\ \text{m}^3$
>
> **(b) ASME UG-27 shell wall thickness**
>
> $R = \dfrac{D_i}{2} = \dfrac{1500\ \text{mm}}{2} = 750\ \text{mm}$
>
> $t_{\text{ASME}} = \dfrac{P\,R}{S\,E - 0.6\,P} + C = \dfrac{(0.85\ \text{MPa})(750\ \text{mm})}{(138\ \text{MPa})(0.85) - 0.6(0.85\ \text{MPa})} + 1.5\ \text{mm}$
>
> $t_{\text{ASME}} = \dfrac{637.5\ \text{MPa}\cdot\text{mm}}{117.30 - 0.51\ \text{MPa}} + 1.5\ \text{mm} = 5.458 + 1.5\ \text{mm} = 6.96\ \text{mm}$
>
> Thin-wall hoop check ($t = \frac{PD_i}{2SE} + C$): $t_{\text{thin}} = \dfrac{(0.85)(1500)}{2(138)(0.85)} + 1.5 = 5.435 + 1.5 = 6.93\ \text{mm}$ (select an $8\ \text{mm}$ or $5/16\ \text{in}$ commercial plate).
>
> **(c) High-pressure reservoir pump-up check (Capote & Mandawe Prob. 22)**
>
> $P_1 = 19 + 1.01 = 20.01\ \text{bar abs}$; $P_2 = 30 + 1.01 = 31.01\ \text{bar abs}$; $\Delta P = 11.00\ \text{bar}$
>
> Free air required: $\Delta V_{\text{free}} = \dfrac{V\,\Delta P}{P_{\text{atm}}} = \dfrac{(22\ \text{m}^3)(11.00\ \text{bar})}{1.01\ \text{bar}} = 239.60\ \text{m}^3$
>
> $t_{\text{pump}} = \dfrac{239.60\ \text{m}^3}{4.306\ \text{m}^3/\text{min}} = 55.64\ \text{min}$
>
> > [!success] Answer
> > (a) **$V = 13.68\ \text{m}^3$**; (b) **$t = 6.96\ \text{mm}$** by ASME UG-27 (use **$8\ \text{mm}$** standard plate; thin-wall hoop gives $6.93\ \text{mm}$); (c) **$55.6\ \text{min}$**.[^capote-prob22]

---

## 3. Moisture control: aftercoolers, dryers and ISO 8573-1

### 3.1 Why compressing air forces water to condense

Atmospheric air always carries water vapor at partial pressure $P_{v1} = \phi_1 P_{\text{sat}}(T_1)$. A common misconception is that squeezing air to 8 times atmospheric pressure raises the water vapor's saturation limit by 8 times. In thermodynamics, **the saturation vapor pressure $P_{\text{sat}}(T)$ of water depends solely on temperature** and is independent of total gas pressure.

When a compressor takes $8\ \text{m}^3$ of warm ambient air at $101.3\ \text{kPa}$ and $32\ ^\circ\text{C}$ and compresses it to $800\ \text{kPa}$, all that water vapor is crammed into $1\ \text{m}^3$ (at the same temperature). Its partial pressure tries to climb by a factor of $800 / 101.3 \approx 7.9$, which far exceeds $P_{\text{sat}}(T)$ once the hot discharge air cools down to plant temperature. Inside the hot compressor cylinder ($160\ ^\circ\text{C}$), $P_{\text{sat}}$ is huge ($618\ \text{kPa}$), so the water stays invisible as superheated vapor; as soon as it passes through the **aftercooler** and cools to $\sim 35\ ^\circ\text{C}$ ($P_{\text{sat}} = 5.63\ \text{kPa}$), the excess vapor condenses into liquid water.

![[ipe-air-03-dewpoint-iso8573.png|760]]
*Fig. 3. Saturated water vapor content versus Pressure Dew Point (PDP) temperature, showing ISO 8573-1 Water Classes 1 to 4 and dryer operating regimes.*

> [!tip] Quick fact
> An **aftercooler** on an air compressor is used primarily to **condense the moisture** in the compressed air right at the compressor house so the separator and receiver drain can remove it before it enters the distribution piping.

Using Dalton's law and the molar mass ratio $M_v / M_a = 18.015 / 28.97 = 0.622$, the humidity ratio $\omega$ (kg water vapor per kg dry air) at intake (1) and saturated aftercooler exit (2, $\phi_2 = 100\%$) is:

$$\omega_1 = 0.622\,\frac{\phi_1 P_{\text{sat}}(T_1)}{P_1 - \phi_1 P_{\text{sat}}(T_1)} \qquad \omega_2 = 0.622\,\frac{P_{\text{sat}}(T_2)}{P_2 - P_{\text{sat}}(T_2)}$$

With dry air mass flow $\dot{m}_a = \dfrac{(P_1 - P_{v1})\,Q_1}{R_a\,T_1}$ (where $R_a = 0.2870\ \text{kJ/kg}\cdot\text{K}$), the liquid water condensed in the aftercooler and trapped in the moisture separator is:

$$\dot{m}_{\text{cond}} = \dot{m}_a\,(\omega_1 - \omega_2)$$

> [!example] Worked Example 3. Moisture condensed in an aftercooler (practice problem)
> A compressor draws $15.0\ \text{m}^3/\text{min}$ of ambient air at $101.325\ \text{kPa}$, $32\ ^\circ\text{C}$, and $80\%$ relative humidity. It compresses the air to $800\ \text{kPa}$ absolute and passes it through a water-cooled aftercooler that cools the air to $35\ ^\circ\text{C}$ at $800\ \text{kPa}$ (saturation pressures: $P_{\text{sat}}(32\ ^\circ\text{C}) = 4.758\ \text{kPa}$; $P_{\text{sat}}(35\ ^\circ\text{C}) = 5.627\ \text{kPa}$; $P_{\text{sat}}(3\ ^\circ\text{C}) = 0.758\ \text{kPa}$). Find (a) the mass rate of moisture condensed in the aftercooler ($\text{kg/h}$), (b) the fraction of incoming water removed, and (c) the additional moisture removed if the air then passes through a refrigerated dryer to a $+3\ ^\circ\text{C}$ pressure dew point at $790\ \text{kPa}$.
>
> **Basis.** Ideal gas mixture with $R_a = 0.2870\ \text{kJ/(kg}\cdot\text{K)}$; air leaves both the aftercooler and refrigerated dryer saturated ($\phi = 100\%$).
>
> **1. Intake vapor pressure, dry air flow, and inlet humidity ratio**
>
> $P_{v1} = \phi_1 P_{\text{sat}}(32\ ^\circ\text{C}) = 0.80(4.758\ \text{kPa}) = 3.806\ \text{kPa}$
>
> $P_{a1} = P_1 - P_{v1} = 101.325 - 3.806 = 97.519\ \text{kPa}$
>
> $\dot{m}_a = \dfrac{P_{a1}\,Q_1}{R_a\,T_1} = \dfrac{(97.519\ \text{kPa})(15.0\ \text{m}^3/\text{min})}{(0.2870\ \text{kJ/kg}\cdot\text{K})(32 + 273.15\ \text{K})} = 16.703\ \text{kg dry air/min}$
>
> $\omega_1 = 0.622\,\dfrac{3.806\ \text{kPa}}{101.325 - 3.806\ \text{kPa}} = 0.02428\ \text{kg H}_2\text{O/kg dry air}$
>
> **2. Aftercooler exit humidity ratio and condensate rate**
>
> $\omega_2 = 0.622\,\dfrac{5.627\ \text{kPa}}{800.0 - 5.627\ \text{kPa}} = 0.004406\ \text{kg H}_2\text{O/kg dry air}$
>
> $\dot{m}_{\text{cond}} = \dot{m}_a(\omega_1 - \omega_2) = (16.703\ \text{kg/min})(0.02428 - 0.004406)(60\ \text{min/h}) = 19.91\ \text{kg/h}$
>
> Fraction removed: $\dfrac{0.02428 - 0.004406}{0.02428} = 81.9\%$ (about $159\ \text{L}$ of water per 8-hour shift).
>
> **3. Additional moisture removed in the refrigerated dryer ($+3\ ^\circ\text{C}$, $790\ \text{kPa}$)**
>
> $\omega_3 = 0.622\,\dfrac{0.758\ \text{kPa}}{790.0 - 0.758\ \text{kPa}} = 0.000597\ \text{kg H}_2\text{O/kg dry air}$
>
> $\dot{m}_{\text{dryer}} = (16.703)(0.004406 - 0.000597)(60) = 3.82\ \text{kg/h}$
>
> > [!success] Answer
> > (a) **$19.91\ \text{kg/h}$** condensed in the aftercooler; (b) **$81.9\%$** of incoming moisture removed; (c) **$3.82\ \text{kg/h}$** further condensed by the refrigerated dryer.

### 3.2 Compressed air dryers and condensate drains

Even after an aftercooler removes $\sim 80\%$ of the water, the leaving air is still at **$100\%$ relative humidity** at $35\ ^\circ\text{C}$. Any overnight cooling in plant pipes below $35\ ^\circ\text{C}$ produces fresh condensation. **Dryers** lower the **pressure dew point (PDP)** well below the lowest pipe temperature:

> [!info] Pressure Dew Point (PDP)
> **Pressure Dew Point (PDP)** is the temperature to which compressed air must be cooled, **at its elevated operating pressure**, before water vapor begins to condense into liquid. Expanding the same air to atmospheric pressure drops its dew point further (atmospheric dew point is always lower than PDP).

| Dryer type | Mechanism | Typical PDP | Key operating trade-off |
|---|---|---|---|
| **Refrigerated** | Air-to-air + air-to-refrigerant cooling coil chills air, drains liquid, reheats outlet | **$+2$ to $+3\ ^\circ\text{C}$** ($35\text{--}38\ ^\circ\text{F}$) | Lowest energy cost; **cannot go below $0\ ^\circ\text{C}$** because condensate ice blocks the evaporator |
| **Desiccant (Regenerative)** | Twin towers packed with solid **activated alumina**, **silica gel**, or **molecular sieve** adsorb vapor; towers alternate drying and regeneration | **$-40\ ^\circ\text{C}$** (alumina/silica gel) to **$-70\ ^\circ\text{C}$** (molecular sieve) | Heatless type purges $\sim 15\%$ of dry compressed air for regeneration; heated/blower-purge types cut air loss; requires oil-free coalescing pre-filtration |
| **Membrane** | Hollow semi-permeable polymer fibers selectively pass water vapor faster than $\text{N}_2/\text{O}_2$ | **$-20$ to $-40\ ^\circ\text{C}$** | No electricity or moving parts; uses sweep gas ($\sim 15\text{--}20\%$ purge); best for low-flow point-of-use |
| **Deliquescent** | Hygroscopic salt tablets dissolve as they absorb water into brine | $\sim 10\text{--}15\ ^\circ\text{C}$ below inlet $T$ | Simple, zero power, but media must be replenished and corrosive brine drained |

> [!note] Terminology Flag: Adsorption vs. Absorption in Desiccant Dryers
> Twin-tower regenerative dryers using activated alumina, silica gel, or molecular sieves remove water by **adsorption** (water molecules adhere physically to microscopic pores on a solid surface that stays solid and can be regenerated by pressure swing or heat). Some older Philippine board items refer to desiccant dryers as "absorbing moisture"; reserve **absorption** strictly for deliquescent or liquid desiccant processes where water dissolves chemically into the medium.

Condensate discharged from separators, receivers, and coalescing filters in oil-lubricated systems contains emulsified compressor oil and must pass through an **oil-water separator** before sewer discharge, using **zero-air-loss capacitive level drains** instead of continuously cracked manual valves or wasteful timed solenoid drains.

### 3.3 Filtration staging and ISO 8573-1 air quality classes

**ISO 8573-1:2010** specifies compressed air purity with three numbers **`[Solid : Water : Oil]`** (for example, `ISO 8573-1 Class 1.4.1` for critical instrumentation or food packaging).

| Class | Solid particles (max particles/$\text{m}^3$ by size, or mass) | Water (Pressure Dew Point, max) | Total oil (aerosol + liquid + vapor, $\text{mg/m}^3$) |
|---|---|---|---|
| **0** | As specified by user (stricter than Class 1) | As specified by user | As specified by user |
| **1** | $\le 20{,}000$ ($0.1\text{--}0.5\ \mu\text{m}$), $\le 400$ ($0.5\text{--}1\ \mu\text{m}$), $\le 10$ ($1\text{--}5\ \mu\text{m}$) | **$-70\ ^\circ\text{C}$** (molecular sieve) | **$\le 0.01\ \text{mg/m}^3$** (needs activated carbon) |
| **2** | $\le 400{,}000$ ($0.1\text{--}0.5\ \mu\text{m}$), $\le 6{,}000$ ($0.5\text{--}1\ \mu\text{m}$) | **$-40\ ^\circ\text{C}$** (standard desiccant) | **$\le 0.1\ \text{mg/m}^3$** |
| **3** | $\le 90{,}000$ ($0.5\text{--}1\ \mu\text{m}$), $\le 1{,}000$ ($1\text{--}5\ \mu\text{m}$) | **$-20\ ^\circ\text{C}$** | **$\le 1.0\ \text{mg/m}^3$** |
| **4** | $\le 10{,}000$ ($1\text{--}5\ \mu\text{m}$) | **$+3\ ^\circ\text{C}$** (refrigerated dryer) | **$\le 5.0\ \text{mg/m}^3$** |
| **5** | $\le 100{,}000$ ($1\text{--}5\ \mu\text{m}$) | **$+7\ ^\circ\text{C}$** | — |
| **6** | $\le 5\ \text{mg/m}^3$ | **$+10\ ^\circ\text{C}$** | — |

To protect filter media and avoid premature blinding, filters are staged coarse-to-fine: (1) **Particulate pre-filter** ($1\text{--}5\ \mu\text{m}$), (2) **Coalescing filter** ($0.01\ \mu\text{m}$, capturing liquid oil mist/aerosols), and (3) **Activated carbon adsorber** (capturing oil *vapor* to reach Class 1 oil). Replace elements when differential pressure reaches $\sim 35\text{--}50\ \text{kPa}$ ($5\text{--}7\ \text{psi}$).

---

## 4. Distribution piping, drip legs and color coding

### 4.1 Ring-main vs. dead-end headers and condensate drainage

A **dead-end header** sends all airflow down a single trunk pipe to the farthest workstation, concentrating friction loss ($\Delta P \propto L\,Q^2$) and starving the last tool whenever upstream branches open. A **ring-main (closed-loop) header** loops around the perimeter of the production floor so air reaches every takeoff from **two directions**. Splitting flow roughly into $Q/2$ per side cuts frictional pressure drop $\Delta P \propto (Q/2)^2$ by up to **75%** for the same pipe diameter, and placing sectional isolation valves around the ring lets maintenance repair one zone without shutting down the rest of the plant.

![[ipe-air-04-distribution-ring-vs-deadend.png|760]]
*Fig. 4. (a) Dead-end header versus closed ring-main loop; (b) 1:100 header slope, top-takeoff gooseneck branch to point-of-use FRL, and full-diameter condensate drip leg.*

Even with a dryer upstream, pipe headers must be installed as if residual water could appear during a dryer bypass or maintenance upset:
- **Slope headers 1:100 ($\approx 1\%$)** *in the direction of airflow* so gravity and air shear move any liquid droplets smoothly toward drain points rather than fighting counterflow.
- **Take every branch off the top of the header** with a $180^\circ$ **gooseneck (swan-neck)** bend. Water and rust scale travel along the bottom of the horizontal pipe; a bottom tap pours sludge straight into pneumatic valves.
- **Install full-diameter condensate drip legs** at every low point, riser base, and dead end, fitted with a Y-strainer and automatic drain valve/trap.
- **Velocity and pressure-drop limits:** Keep main header velocities around **$6\text{ to }10\ \text{m/s}$** (up to $15\ \text{m/s}$ in short drops) to minimize noise and erosion. Target **$\le 7\text{ to }15\ \text{kPa}$ ($1\text{--}2\ \text{psi}$)** pressure drop across the main header and **$< 10\%$ total drop** from compressor discharge to tool inlet. Pipe wall thickness for industrial air and gas lines up to $232\ ^\circ\text{C}$ follows $t_m = \frac{PD}{2S + 0.8P} + C$ as detailed in [[Piping Systems]].

### 4.2 Pipe identification color codes (PSME Code vs. ANSI/ASME A13.1)

Plant piping must be painted or banded at intervals and valve stations so operators never confuse a high-pressure air line with fuel gas or fire water. Philippine board exams test the **Capote & Mandawe / PSME Code** table, while international EPC projects use **ANSI/ASME A13.1**. Both are listed side by side so convention splits never cause a wrong exam key:

| Service / Fluid | Capote & Mandawe / PSME Code *(PPE, p. 625)* | ANSI/ASME A13.1 (2007–2020) | Notes & Philippine board keys |
|---|---|---|---|
| **Compressed Air** | **Light blue** | **Blue** (white text) | Board MCQs consistently key **Light blue** |
| **Water** | **Green** | **Green** (white text) | Potable, cooling, condenser water |
| **Steam** | **Silver-grey** | **Yellow** (if $> 150\ ^\circ\text{F}$ / hazardous) or **Green/Grey** legacy | Board MCQs consistently key **Silver-grey** |
| **Gases (gaseous or liquefied)** | **Yellow ochre** | **Yellow** (flammable/oxidizing) | General gas category in PSME table |
| **Acetylene** | **Orange** *(PD 1096 / board key)* | **Yellow** (flammable gas) | Follow **Orange** when Philippine code is cited |
| **Ammonia ($\text{NH}_3$)** | **Yellow** *(newer PSME Code key)* | **Yellow** (toxic/corrosive) | Older PSME gas table uses yellow ochre |
| **Oils (mineral, fuel, lube)** | **Brown** | **Brown** (combustible fluids) | Fuel oil and lube oil lines |
| **Fire Fighting** | **Safety red** | **Red** (white text) | Sprinklers, standpipes, $\text{CO}_2$ suppression |
| **Hazardous service** | **Safety yellow** | **Yellow** (black text) | General hazard band *(PSME Code)* |

---

## 5. Industrial gas systems

Factories rely on dedicated industrial gases beyond compressed air: **nitrogen ($\text{N}_2$)** for inert tank blanketing and purge, **oxygen ($\text{O}_2$)** for oxy-fuel cutting and furnace enrichment, **argon ($\text{Ar}$)** for welding shielding, **acetylene ($\text{C}_2\text{H}_2$)** for cutting/brazing, **ammonia ($\text{NH}_3$)** for refrigeration, and **LPG / natural gas** for boilers and ovens.

![[ipe-air-05-capacity-control-and-gases.png|760]]
*Fig. 5. (a) Compressor input power versus actual demand for major capacity control methods; (b) industrial gas piping color codes and material compatibility limits.*

1. **Supply architectures.** Small flows use high-pressure **cylinder manifolds** ($150\text{--}200\ \text{bar}$) with automatic changeover regulators; medium-to-large plants use **cryogenic liquid bulk tanks** ($\text{LN}_2$, $\text{LO}_2$, $\text{LAr}$) feeding ambient finned **vaporizers**; continuous moderate-purity $\text{N}_2$ ($95\text{--}99.9\%$) is increasingly generated on-site by **Pressure Swing Adsorption (PSA)** carbon-molecular-sieve skids or **hollow-fiber membrane** modules fed by plant compressed air.
2. **Oxygen ($\text{O}_2$) service.** All valves, pipes, fittings, and gauges must undergo **strict oxygen-service cleaning** to remove hydrocarbon oil and grease; at elevated pressure, oil autoignites violently in pure $\text{O}_2$. Use copper, brass, Monel, or stainless steel; keep velocities low in carbon steel to avoid particle-impact ignition.
3. **Acetylene ($\text{C}_2\text{H}_2$) service.** Never pipe acetylene through **unalloyed copper or alloys with $> 62\text{--}65\%$ copper** (some codes limit to $65\%$ or $70\%$); acetylene reacts with copper to form shock-sensitive, explosive **copper acetylide**. Keep free gaseous acetylene line pressure **below $15\ \text{psig}$ ($103\ \text{kPa(g)}$)** because pure acetylene decomposes explosively above $\sim 15\text{--}30\ \text{psig}$ even without oxygen.
4. **Ammonia ($\text{NH}_3$) and fuel gas rules.** As covered in [[Piping Systems]], ammonia with trace moisture rapidly corrodes copper, brass, and bronze, so **iron and steel** pipe and valves are mandatory. Under the Philippine Mechanical Code (*PSME Code*), piping carrying **propane, butane, or other gases heavier than air** must include **automatic shutoff devices** to stop leaks from pooling along floor trenches.

> [!tip] Quick fact
> **Never use unalloyed copper** for **acetylene** (forms explosive copper acetylide) or **ammonia** (rapid corrosion); **never allow oil or grease** in **oxygen** lines (violent autoignition).

---

## 6. Ultrasonic leak detection and energy optimization

### 6.1 Ultrasonic leak detection and choked orifice losses

Compressed air is one of the most expensive utilities in a plant because only about **$10\text{--}15\%$ of electrical input** to the compressor motor turns into useful mechanical work at the tool; the rest leaves as heat in the aftercooler and oil cooler. Leaks at worn quick-disconnects, cracked hoses, threaded fittings, and stuck condensate drains routinely waste **$20\text{--}30\%$ of compressor output** 24 hours a day.

> [!tip] Quick fact
> The modern method for finding compressed air leaks in a noisy plant is an **ultrasonic (acoustic) leak detector**, which senses high-frequency turbulence ($\sim 20\text{--}100\ \text{kHz}$, typically tuned around $40\ \text{kHz}$) above audible factory noise rather than relying on soap-and-water point checks.

Why does a tiny pinhole bleed so much air? For air ($k = 1.4$), sonic (choked) flow occurs whenever the downstream atmospheric pressure is below $0.5283\,P_{\text{line,abs}}$—that is, at **any gauge pressure above $90.5\ \text{kPa(g)}$ ($\approx 13.1\ \text{psig}$)**. Since every plant header runs at $600\text{--}850\ \text{kPa(g)}$, every leak is **choked** at Mach 1 in the hole throat, and its mass flow rate depends linearly on absolute line pressure $P_{\text{abs}}$ and leak orifice area $A = \frac{\pi}{4}d^2$:

$$\dot{m}_{\text{leak}} = C_d\,A\,P_{\text{abs}}\sqrt{\frac{k}{R\,T_{\text{line}}}\left(\frac{2}{k+1}\right)^{\frac{k+1}{k-1}}}$$

where $C_d \approx 0.61\text{--}0.65$ for a sharp-edged leak crack (up to $0.80$ for a rounded nozzle). Dividing $\dot{m}_{\text{leak}}$ by ambient density $\rho_{\text{atm}} = P_{\text{atm}}/(R\,T_{\text{atm}})$ gives the wasted **free air flow $Q_{\text{leak}}$ ($\text{m}^3/\text{min}$ FAD)**, which multiplies directly by the compressor's **specific power** ($\text{kW per m}^3/\text{min}$ FAD, typically $6.0\text{--}7.0\ \text{kW}/(\text{m}^3/\text{min})$ at $700\ \text{kPa(g)}$) to give wasted kW.

![[ipe-air-06-energy-leak-optimization.png|760]]
*Fig. 6. (a) Choked free-air leak rate versus equivalent orifice diameter at 600–800 kPa(g) ($C_d = 0.65$); (b) compressor power reduction from cooler intake air (1% per 3 °C drop rule vs. ideal-gas ratio).*

### 6.2 Four energy optimization levers

1. **Cooler compressor intake air (1% power drop per $3\ ^\circ\text{C}$):** Because steady-flow compression power at fixed mass flow rate $\dot{m}$ is proportional to absolute intake temperature $T_1$ ($W = \dot{m}\,c_p\,T_1[(P_2/P_1)^{(n-1)/n} - 1]$ for polytropic/isentropic flow, or $\dot{m}\,R\,T_1\ln(P_2/P_1)$), lowering $T_1$ from $309\ \text{K}$ ($36\ ^\circ\text{C}$) by $3\ ^\circ\text{C}$ reduces power by $3/309 \approx 0.97\% \approx \mathbf{1\%}$. Ducting intake air from outside the hot compressor room gives an immediate, zero-operating-cost saving.
2. **Reduce header pressure ("artificial demand"):** Every $1\ \text{bar}$ ($100\ \text{kPa}$) reduction in discharge pressure lowers compressor shaft power by about **$6\text{ to }8\%$** AND cuts flow through every unregulated leak and open blow nozzle proportionally to $P_{\text{abs}}$. Never raise the entire plant header to satisfy one high-pressure machine; install a small local booster instead.
3. **Eliminate leaks and inappropriate uses:** Fix leaks below $10\%$ of total capacity, replace open copper blow tubes with engineered air-amplifying venturi nozzles, and shut off air supply to idle zones with solenoid valves.
4. **Recover compression heat:** Roughly $80\text{--}90\%$ of input shaft energy appears as warm cooling air or $65\text{--}85\ ^\circ\text{C}$ cooling water from the oil cooler and aftercooler, which can preheat boiler makeup water or process wash water.

> [!tip] Quick fact
> For a fixed mass flow of compressed air, compressor power consumption **decreases by $1\%$ for every $3\ ^\circ\text{C}$ ($5\ ^\circ\text{F}$) drop** in intake air temperature.

> [!example] Worked Example 4. Ultrasonic leak loss, annual electricity cost, and intake cooling saving (practice problem)
> An ultrasonic leak survey at a plant operating $6000\ \text{h/yr}$ on a $700\ \text{kPa(g)}$ header ($T_{\text{line}} = 30\ ^\circ\text{C}$, $P_{\text{atm}} = 101.325\ \text{kPa}$, $T_{\text{atm}} = 25\ ^\circ\text{C}$) finds leaks equivalent to a single $d = 3.0\ \text{mm}$ sharp-edged orifice ($C_d = 0.65$). The compressor package consumes $6.5\ \text{kW per m}^3/\text{min}$ FAD and electricity costs $\text{PHP } 10.50/\text{kWh}$.
> (a) Find the leaked free-air flow ($\text{m}^3/\text{min}$), wasted electrical power ($\text{kW}$), and annual leak cost ($\text{PHP/yr}$).
> (b) If the plant also ducts its $150\ \text{kW}$ compressor intake from a $36\ ^\circ\text{C}$ machine room to a shaded $24\ ^\circ\text{C}$ outdoor louver, estimate the power saved using the $1\%$ per $3\ ^\circ\text{C}$ board rule and compare with the exact thermodynamic temperature ratio.
>
> **Basis.** Choked air flow ($k = 1.4$, $R = 287\ \text{J/(kg}\cdot\text{K)}$) since $P_{\text{atm}}/P_{\text{line,abs}} = 101.325/801.325 = 0.126 < 0.5283$.
>
> **(a) Orifice leak rate, wasted power, and annual cost**
>
> $A = \dfrac{\pi}{4}(0.0030\ \text{m})^2 = 7.0686 \times 10^{-6}\ \text{m}^2$; $P_{\text{abs}} = 700 + 101.325 = 801.325\ \text{kPa} = 801{,}325\ \text{Pa}$
>
> $\dot{m}_{\text{leak}} = (0.65)(7.0686 \times 10^{-6}\ \text{m}^2)(801{,}325\ \text{Pa})\sqrt{\dfrac{1.4}{(287)(303.15)}\left(\dfrac{2}{2.4}\right)^{6.0}} = 0.008546\ \text{kg/s}$
>
> $\rho_{\text{atm}} = \dfrac{101{,}325\ \text{Pa}}{(287\ \text{J/kg}\cdot\text{K})(298.15\ \text{K})} = 1.1841\ \text{kg/m}^3$
>
> $Q_{\text{leak}} = \dfrac{0.008546\ \text{kg/s}}{1.1841\ \text{kg/m}^3} \times 60\ \text{s/min} = 0.4331\ \text{m}^3/\text{min FAD}$
>
> $P_{\text{wasted}} = (0.4331\ \text{m}^3/\text{min})(6.5\ \text{kW}/(\text{m}^3/\text{min})) = 2.815\ \text{kW}$
>
> $\text{Annual Cost} = (2.815\ \text{kW})(6000\ \text{h/yr})(\text{PHP } 10.50/\text{kWh}) = \text{PHP } 177{,}341/\text{yr}$
>
> **(b) Intake air cooling savings ($\Delta T = 36 - 24 = 12\ ^\circ\text{C}$)**
>
> Board rule ($1\%$ per $3\ ^\circ\text{C}$): $\% \text{ saving} = \dfrac{12\ ^\circ\text{C}}{3\ ^\circ\text{C}} \times 1\% = 4.00\%$, saving $0.04 \times 150\ \text{kW} = 6.00\ \text{kW}$.
>
> Exact ideal-gas check: $\dfrac{\Delta T}{T_{1,\text{hot}}} = \dfrac{12\ \text{K}}{36 + 273.15\ \text{K}} = 3.88\%$ (saves $5.82\ \text{kW}$).
>
> > [!success] Answer
> > (a) **$0.433\ \text{m}^3/\text{min}$ FAD**, **$2.82\ \text{kW}$** wasted, costing **$\text{PHP } 177{,}340/\text{yr}$**; (b) **$4.0\%$** power reduction (**$6.0\ \text{kW}$**) by the board rule ($3.88\%$ exact).

---

## 7. Self-checks

> [!question]- 1. Why do plant air headers run at 110 to 130 psig when pneumatic tools only need 70 to 90 psig?
> > [!success]- Answer
> > Pressure drops sequentially across the aftercooler, coalescing filters, dryer, header piping, branch hose, and point-of-use FRL. Maintaining 110 to 130 psig at the compressor/receiver guarantees 70 to 90 psig arrives at the tool inlet during peak flow.

> [!question]- 2. Why does a refrigerated air dryer stop at a Pressure Dew Point of +2 to +3 °C instead of cooling to -20 °C?
> > [!success]- Answer
> > Water freezes at 0 °C. Cooling compressed air below 0 °C inside a refrigerated heat exchanger turns the condensed water into ice and blocks the evaporator passages. Reaching $-20\ ^\circ\text{C}$ to $-70\ ^\circ\text{C}$ requires a desiccant or membrane dryer.

> [!question]- 3. Why must branches leave from the top of a compressed air header in a gooseneck while the header slopes 1:100 in the flow direction?
> > [!success]- Answer
> > Residual condensate and pipe scale settle along the bottom of the horizontal header and flow downhill with the air toward drip legs and automatic drains. A top-takeoff gooseneck forces air upward against gravity so water stays in the main instead of entering pneumatic tools.

> [!question]- 4. What two safety and maintenance fittings are mandatory on every compressed air receiver, and why?
> > [!success]- Answer
> > A **safety (pressure relief) valve** set at or below the vessel MAWP (with no shutoff valve between tank and relief) to prevent overpressure rupture, and a **bottom drain valve** (manual or automatic) to remove condensed water and oil that otherwise cause internal corrosion and water carryover.

> [!question]- 5. In the ASME UG-27 wall thickness formula $t = \frac{PR}{SE - 0.6P} + C$, what does $R$ represent, and how does it differ from the board thin-wall shortcut $t = \frac{PD}{2S}$?
> > [!success]- Answer
> > $R$ is the **inside radius** (not outside radius). ASME UG-27 includes the weld joint efficiency $E$, the $-0.6P$ thick-wall correction, and corrosion allowance $C$, whereas the elementary thin-wall board shortcut sets $E = 1$, drops $-0.6P$, and omits $C$.

> [!question]- 6. Why does cooler intake air save compressor power for a fixed mass flow rate?
> > [!success]- Answer
> > Cooler intake air is denser ($\rho = P_1/RT_1$), so a given mass flow occupies less volume $V_1$ and requires proportionally less compression work ($W \propto T_1$). This gives the rule of thumb of **1% power drop per 3 °C reduction** in intake temperature.

> [!question]- 7. Which pipe materials are prohibited in oxygen, acetylene, and ammonia service?
> > [!success]- Answer
> > Pure oxygen forbids hydrocarbon oil or grease (autoignition hazard) and favors copper or stainless steel; acetylene forbids **unalloyed copper ($> 62\text{--}65\%$ Cu)** because it forms explosive copper acetylide; ammonia forbids **copper and brass** because moist ammonia corrodes them, so iron or steel piping is mandatory.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Plant air demand and site FAD conversion**
- **Spot it:** Tool list with quantities, load factor ($LF$), diversity/simultaneity, leakage %, and "site FAD" or "standard air" conditions.
- **3-Minute Steps:** 1) Compute $\sum N_i Q_i LF_i$. 2) Multiply by simultaneity $u_{\text{sim}}$ (if given $\le 1$; divide if power-plant $DF \ge 1$). 3) Multiply by $(1 + f_{\text{leak}})(1 + f_{\text{exp}})$. 4) Convert to site intake with $Q_{\text{site}} = Q_{\text{std}}(P_{\text{std}}/P_1)(T_1/T_{\text{std}})$.
- **Traps & conventions:** Always use **absolute** $P$ and $T$ (K or °R); check whether "diversity factor" is defined $< 1$ (air handbooks) or $> 1$ (power plants).
- **Sanity check:** Warm, high-altitude site FAD must be *larger* than standard FAD ($T_1 > T_{\text{std}}$, $P_1 < P_{\text{std}}$).

**Pattern 2. Receiver storage volume and pump-up time**
- **Spot it:** "air receiver volume", "pressure drops from $P_{\max}$ to $P_{\min}$", "time to pump up / charge reservoir".
- **3-Minute Steps:** 1) Find $\Delta P = P_{\max} - P_{\min}$ (gauge difference equals absolute difference). 2) For sizing: $V = \frac{Q_{\text{net}} P_{\text{atm}} t}{\Delta P}$. 3) For pump-up time: $t = \frac{V \Delta P}{Q_{\text{FAD}} P_{\text{atm}}}$.
- **Traps & conventions:** Match time units ($Q$ in $\text{m}^3/\text{min}$ gives $t$ in $\text{min}$; $\text{m}^3/\text{s}$ gives $\text{s}$); read whether $P_{\text{atm}}$ is $101.325\ \text{kPa}$ or $1.01\ \text{bar}$.
- **Sanity check:** Free air stored equals $V \cdot (\Delta P / P_{\text{atm}})$; for a $7\text{ bar}$ drop that is $\sim 7 \times V$.

**Pattern 3. Air receiver shell wall thickness (ASME UG-27 vs. thin-wall)**
- **Spot it:** "air receiver", "diameter", "pressure load", "design stress", "joint efficiency", "thickness".
- **3-Minute Steps:** 1) Convert diameter to inside radius $R = D_i/2$. 2) Check if $E$ and $C$ are given: use $t = \frac{PR}{SE - 0.6P} + C$. 3) If only $P, D, S$ are given, compute $t = \frac{PD}{2S}$ and round up to the nearest standard plate fraction (e.g., $1/4\ \text{in}$, $8\ \text{mm}$).
- **Traps & conventions:** Keep $P$ and $S$ in the same units ($\text{MPa}$ or $\text{psi}$); do not forget $R = D/2$ in ASME UG-27.
- **Sanity check:** For $120\ \text{psi}$, $D = 30\ \text{in}$, $S = 8000\ \text{psi}$: $t = 120(30)/(2 \times 8000) = 0.225\ \text{in} \to 1/4\ \text{in}$.

**Pattern 4. Aftercooler moisture condensation**
- **Spot it:** "aftercooler", "relative humidity", "saturation pressure", "moisture condensed" or "water drained".
- **3-Minute Steps:** 1) $P_{v1} = \phi_1 P_{\text{sat}}(T_1)$; $P_{a1} = P_1 - P_{v1}$; $\dot{m}_a = \frac{P_{a1} Q_1}{R_a T_1}$. 2) $\omega_1 = 0.622 \frac{P_{v1}}{P_1 - P_{v1}}$. 3) At aftercooler exit ($P_2, T_2$), $\omega_2 = 0.622 \frac{P_{\text{sat}}(T_2)}{P_2 - P_{\text{sat}}(T_2)}$. 4) $\dot{m}_{\text{cond}} = \dot{m}_a (\omega_1 - \omega_2)$.
- **Traps & conventions:** Never multiply $P_{\text{sat}}$ by the compression ratio; $P_{\text{sat}}$ depends only on temperature $T_2$.
- **Sanity check:** A well-sized aftercooler at $7\text{--}8\ \text{bar}$ typically knocks out $70\text{--}85\%$ of incoming ambient moisture.

**Pattern 5. Leak loss and intake air cooling**
- **Spot it:** "hole / orifice leak", "acoustic / ultrasonic detector", "3 °C drop in inlet air temperature".
- **3-Minute Steps:** 1) Intake cooling MCQ: **$1\%$ power drop per $3\ ^\circ\text{C}$** cooler inlet air (or check $\Delta T / T_{1,\text{hot}}$). 2) Leak flow: check $P_{\text{atm}}/P_{\text{abs}} < 0.5283$ (choked above $90.5\ \text{kPa(g)}$), compute $\dot{m}_{\text{leak}}$, divide by $\rho_{\text{atm}}$ for $Q_{\text{FAD}}$, multiply by specific power ($\sim 6.5\ \text{kW}/(\text{m}^3/\text{min})$) and tariff.
- **Traps & conventions:** Use **absolute** pressure in the choked-flow equation and convert $\text{mm}$ diameter to $\text{m}$ before squaring for $A$.
- **Sanity check:** A single $3\ \text{mm}$ leak at $700\ \text{kPa(g)}$ wastes roughly $0.43\ \text{m}^3/\text{min}$ ($\sim 2.8\ \text{kW}$, nearly $3.8\ \text{hp}$) nonstop.

---

## Appendix A. Formula sheet

| Quantity | Formula | Symbols and units |
|---|---|---|
| Site FAD conversion | $Q_{\text{site}} = Q_{\text{std}}\left(\dfrac{P_{\text{std}}}{P_1}\right)\left(\dfrac{T_1}{T_{\text{std}}}\right)$ | $Q$ ($\text{m}^3/\text{min}$), $P$ ($\text{kPa abs}$), $T$ ($\text{K}$) |
| Plant design demand | $Q_{\text{design}} = \left(\sum N_i Q_i LF_i\right)u_{\text{sim}}(1+f_{\text{leak}})(1+f_{\text{exp}})$ | $LF, u_{\text{sim}}, f_{\text{leak}}, f_{\text{exp}}$ dimensionless |
| Receiver sizing | $V = \dfrac{Q_{\text{net}}\,P_{\text{atm}}\,t}{P_{\max} - P_{\min}}$ | $V$ ($\text{m}^3$), $Q_{\text{net}}$ ($\text{m}^3/\text{min}$), $t$ ($\text{min}$), $P$ ($\text{kPa}$) |
| Receiver pump-up time | $t_{\text{pump}} = \dfrac{V\,(P_2 - P_1)}{Q_{\text{FAD}}\,P_{\text{atm}}}$ | $P_1, P_2$ absolute or gauge (difference identical) |
| ASME VIII UG-27 shell | $t = \dfrac{P\,R}{S\,E - 0.6\,P} + C$ | $t, R, C$ ($\text{mm}$); $P, S$ ($\text{MPa}$); $E$ weld eff. |
| Thin-wall hoop shortcut | $t = \dfrac{P\,D}{2\,S}$ | $D$ ($\text{mm}$); $P, S$ ($\text{MPa}$ or $\text{psi}$) |
| Industrial air pipe wall | $t_m = \dfrac{P\,D_o}{2\,S + 0.8\,P} + C$ | $t_m, D_o, C$ ($\text{mm}$); valid $\le 232\ ^\circ\text{C}$ |
| Humidity ratio (Dalton) | $\omega = 0.622\,\dfrac{P_v}{P - P_v}$, $P_v = \phi\,P_{\text{sat}}(T)$ | $\omega$ ($\text{kg H}_2\text{O/kg da}$); $P_v, P$ ($\text{kPa}$) |
| Aftercooler condensate | $\dot{m}_{\text{cond}} = \dot{m}_a\,(\omega_1 - \omega_2)$, $\dot{m}_a = \dfrac{(P_1 - P_{v1})Q_1}{R_a T_1}$ | $\dot{m}$ ($\text{kg/min}$ or $\text{kg/s}$); $R_a = 0.2870\ \text{kJ/(kg}\cdot\text{K)}$ |
| Choked leak mass flow | $\dot{m}_{\text{leak}} = C_d\,A\,P_{\text{abs}}\sqrt{\dfrac{k}{R\,T}\left(\dfrac{2}{k+1}\right)^{\frac{k+1}{k-1}}}$ | $k = 1.4$, $R = 287\ \text{J/(kg}\cdot\text{K)}$; $P_{\text{abs}}$ ($\text{Pa}$), $A$ ($\text{m}^2$) |
| Intake cooling rule | $\%\ \text{Power drop} \approx \dfrac{\Delta T_{\text{inlet}}}{3\ ^\circ\text{C}} \times 1\%$ | $\Delta T_{\text{inlet}}$ ($^\circ\text{C}$); exact $\approx \Delta T / T_{1,\text{hot}}$ |

---

## Appendix B. Board traps

1. **Absolute vs. gauge pressure in receiver sizing and choked flow:** Use **absolute** pressure for $P_{\text{atm}}$ and $P_{\text{abs}}$ in $V = Q_{\text{net}} P_{\text{atm}} t / \Delta P$ and $\dot{m}_{\text{leak}}$; only $\Delta P = P_{\max} - P_{\min}$ cancels gauge offsets.
2. **Inside radius $R$ vs. diameter $D$ in ASME UG-27:** $t = \frac{PR}{SE - 0.6P} + C$ uses inside **radius** $R$, whereas the thin-wall shortcut $\frac{PD}{2S}$ uses **diameter** $D$. Mixing them creates a 2x error.
3. **Outside diameter in piping vs. inside diameter in vessels:** Pipe wall thickness ($t_m = \frac{PD}{2S + 0.8P} + C$) uses **outside** diameter $D$, while ASME UG-27 pressure vessels use **inside** radius $R$.
4. **Diversity factor convention split:** Compressed air handbooks use a simultaneity factor $\le 1.0$ (multiplying total connected load down), whereas power plant economics defines Diversity Factor $\ge 1.0$ (dividing sum of maximum demands). Read whether the given number is $< 1$ or $> 1$.
5. **Saturation vapor pressure depends only on temperature:** Never multiply $P_{\text{sat}}$ by the pressure ratio $P_2/P_1$. Compressing air shrinks its volume and forces $P_v$ up against a fixed $P_{\text{sat}}(T_2)$, which is why aftercoolers condense water.
6. **Refrigerated dryer $+2$ to $+3\ ^\circ\text{C}$ freeze floor:** Refrigerated dryers cannot produce a negative Celsius PDP without icing the heat exchanger; sub-zero dew points ($-40\ ^\circ\text{C}$, $-70\ ^\circ\text{C}$) require desiccant or membrane dryers.
7. **Adsorption vs. absorption:** Solid twin-tower desiccants (activated alumina, silica gel, molecular sieve) work by **adsorption**; deliquescent salt tablets work by **absorption**.
8. **Header pressure vs. tool pressure:** Headers run at **$110\text{--}130\ \text{psig}$** so **$70\text{--}90\ \text{psig}$** reaches the tool after dryer, filter, pipe, and hose drops.
9. **Header slope and takeoff direction:** Sloping **1:100 in the flow direction** with **top-takeoff goosenecks** and **bottom drip legs** keeps liquid out of branches; never tap tools off the bottom of a header.
10. **Pipe color code conflicts:** PSME / Capote & Mandawe keys **Air = Light blue**, **Gases = Yellow ochre**, **Hazardous = Safety yellow**; Philippine PD 1096 keys **Acetylene = Orange**; newer PSME keys **Ammonia = Yellow** (versus ASME A13.1 Yellow for all flammable/toxic gases).
11. **Material bans in industrial gases:** No oil/grease in $\text{O}_2$ (autoignition); no unalloyed copper ($> 62\%\ \text{Cu}$) and $P < 15\ \text{psig}$ for $\text{C}_2\text{H}_2$; no copper or brass in $\text{NH}_3$ (use iron/steel).
12. **Intake temperature power rule:** **$1\%$ power drop per $3\ ^\circ\text{C}$** cooler intake air applies to a fixed **mass** flow of air; check absolute Kelvin temperatures when computing exact FAD shifts.

---

## Appendix C. Source index

| Source & page / clause | Content | Pack section |
|---|---|---|
| Capote & Mandawe, *IPE*, Ch. 2, pp. II-3, II-7 | Free air capacity, intake conditions, aftercooler function | §1, §3.1 |
| Capote & Mandawe, *IPE*, Ch. 2, Prob. 22, p. II-22 | High-pressure air reservoir charging / pump-up time | §2.3, Worked Ex. 2(c) |
| Capote & Mandawe, *PPE*, Ch. 18, pp. 625–626 | Pipe color coding table; industrial gas & air piping wall thickness | §4.1, §4.2 |
| ASME BPVC Section VIII, Div. 1, UG-27(c)(1) | Cylindrical shell wall thickness under internal pressure | §2.4, Worked Ex. 2(b) |
| ISO 8573-1:2010 | Compressed air purity classes (solid particles, water PDP, oil) | §3.3, Fig. 3 |
| ANSI/ASME A13.1; PSME Code; PD 1096 | Pipe color identification splits and fuel-gas automatic shutoff | §4.2, §5 |
| Standard plant engineering & thermodynamic texts | Load/diversity factors, receiver buffer sizing, Dalton moisture condensation, choked orifice leak flow, capacity control | §1.2, §2.1–2.3, §3.1–3.2, §4.1, §5, §6 |

[^diversity-split]: **Convention split on Diversity Factor:** In power-plant load curves, *Diversity Factor* is defined as $\text{DF} = \frac{\sum \text{individual maximum demands}}{\text{system maximum demand}} \ge 1$, so you *divide* by $\text{DF}$. In compressed-air and HVAC handbooks, a *diversity (simultaneity) factor* is written as a usage fraction $\le 1$ (e.g., $0.70\text{--}0.85$) that *multiplies* the connected load. Always check whether the given factor is below or above $1.0$.
[^std-air]: **Standard air reference variations:** ISO 1217 defines standard air at $100\ \text{kPa}$, $20\ ^\circ\text{C}$, $0\%$ RH; ASME/CAGI SCFM uses $14.696\ \text{psia}$ ($101.325\ \text{kPa}$), $68\ ^\circ\text{F}$ ($20\ ^\circ\text{C}$), $36\%$ RH; Capote & Mandawe problems use $100\ \text{kPa}$ and $20\ ^\circ\text{C}$ or $101.325\ \text{kPa}$ and $21.11\ ^\circ\text{C}$ ($70\ ^\circ\text{F}$). Always use the exact reference state specified in the problem statement.
[^capote-prob22]: Capote & Mandawe (*IPE*, Prob. 22, p. II-22) prints $55.306\ \text{min}$ as choice B by taking $\Delta V_{\text{free}} = 239.60\ \text{m}^3$ and dividing by $4.33\ \text{m}^3/\text{min}$ or intermediate rounding of $238.1\ \text{m}^3$; exact calculation with $V = 22\ \text{m}^3$, $\Delta P = 11.00\ \text{bar}$, $P_{\text{atm}} = 1.01\ \text{bar}$, and $Q_{\text{FAD}} = 4.306\ \text{m}^3/\text{min}$ gives $55.64\ \text{min}$.
