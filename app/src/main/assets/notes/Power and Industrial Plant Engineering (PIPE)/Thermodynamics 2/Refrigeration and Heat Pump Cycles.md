---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Thermodynamics 2
topic: "Vapor-compression cycle"
subtopic:
  - Cycle analysis & COP
  - Cycle modifications
  - Heat pumps & reversed cycles
  - Multi-stage, cascade & flash-tank cycles
  - Absorption & special systems
concepts:
  - Refrigerator and heat pump, COP, ton of refrigeration, EER, kW per ton
  - Reversed Carnot cycle and the upper bound on COP
  - Ideal vapor-compression cycle on T-s and P-h diagrams
  - Actual cycle: superheat, subcooling, pressure drops, compressor efficiency
  - Refrigerant requirements, numbering, ODP and GWP
  - Heat pump systems, reversing valve, heating COP
  - Cascade, two-stage with flash chamber, one compressor with two evaporators
  - Liquefaction of gases, Linde-Hampson yield
  - Gas refrigeration cycle (reversed Brayton) and regeneration
  - Absorption refrigeration and the COP of a reversible absorption system
sources:
  - "Cengel & Boles, Thermodynamics: An Engineering Approach, 8th ed., Ch. 11 Refrigeration Cycles, Sections 11-1 to 11-10: pp. 607-639"
status: unread
board-subject: PIPE
tags:
  - refrigeration
  - heat-pump
  - vapor-compression
  - cop
semester: 2nd Year - 2nd Semester
needs:
  - "[[The Second Law of Thermodynamics]]"
  - "[[Thermodynamic Properties and Processes of Gases and Vapors]]"
---

# Refrigeration and Heat Pump Cycles

> [!abstract] Overview
> - **Section 1:** refrigerators and heat pumps as cyclic devices, the two coefficients of performance, and the board units (ton of refrigeration, kW per ton, hp per ton, EER).
> - **Section 2:** the reversed Carnot cycle, the upper bound on COP, and why it is not built.
> - **Section 3:** the ideal vapor-compression cycle on the T-s and P-h planes, with the five equations that solve most board problems.
> - **Section 4:** the actual cycle: superheat, subcooling, pressure drops and an irreversible compressor, with a second-law efficiency.
> - **Section 5:** how a refrigerant is chosen, how the R-number is built, and what ODP and GWP mean.
> - **Section 6:** heat pump systems, the reversing valve and the heating COP.
> - **Section 7:** cascade systems, two-stage compression with a flash chamber, one compressor serving two evaporators, and the liquefaction of gases.
> - **Section 8:** gas refrigeration (reversed Brayton), with and without regeneration.
> - **Section 9:** absorption refrigeration and its reversible COP, with a note on thermoelectric cooling.
> - **Section 10:** the Philippine board conventions for this lesson.
> - **Worked examples:** fifteen examples built on the relations of Cengel and Boles Chapter 11. Every number was recomputed in Python; refrigerant properties come from CoolProp (R-134a), or the problem gives the enthalpies.

**Sources.** Yunus A. Cengel and Michael A. Boles, *Thermodynamics: An Engineering Approach*, 8th edition, Chapter 11, *Refrigeration Cycles*, cited by section as *(Cengel Sec. 11-n)*. Page numbers were not checked, so none are given. The worked examples are original numerical problems built on the equations of the section they sit in; they are not the book's own examples, and they do not reproduce the book's numbers.

**How to read this pack.** This pack is the thermodynamics of the cycles: states on a diagram, energy balances, COP and the ideal-versus-actual comparison. Sections 1 to 4 are the core and are needed for every later section. Sections 5 and 6 are descriptive with a few formulas. Sections 7 to 9 are the variations of the cycle, each reduced to the same steady-flow balance. Plant practice (compressor displacement and volumetric efficiency, chilled-water and condenser-water loads, product and ice-plant loads, subcooling and superheating in the field) is in [[Vapor Compression Refrigeration]], and the board treatment of multi-stage, cascade, air-cycle and absorption plants is in [[Multi-Stage, Cascade, and Absorption Refrigeration]]. This pack links to those instead of repeating their problem sets.

**Assumed background.** The first and second laws, the Carnot cycle and the thermodynamic temperature scale ([[The Second Law of Thermodynamics]]), entropy ([[Entropy]]), the steady-flow energy equation and throttling ([[First Law for Open Systems (Control Volumes)]]), the properties of pure substances and the saturation dome ([[Properties of Pure Compressible Substances]]), and the ideal-gas relations for the Brayton cycle ([[Gas Power Cycles]]).

**Property basis.** The refrigerant is R-134a unless a problem gives its own enthalpies. Values come from CoolProp (the Helmholtz-energy equation of state for R-134a) with the enthalpy and entropy zero set at saturated liquid at $-40$ deg C, the convention of Cengel's Tables A-11 to A-13. They agree with those tables to a fraction of a percent but are not guaranteed to match them to the last printed digit.[^coolprop] Only enthalpy and entropy differences enter the results, so the reference state does not matter for any answer. Air in Section 8 is an ideal gas with $c_p=1.005$ kJ/kg$\cdot$K and $k=1.4$.

---

## 1. Refrigerators and heat pumps

Heat flows spontaneously from a hot body to a cold one. Moving it the other way needs work. A **refrigerator** and a **heat pump** are the same kind of machine, a **cyclic device that takes heat $Q_L$ from a low-temperature region, receives work $W_{net,in}$, and rejects heat $Q_H$ to a high-temperature region**. The difference is the purpose *(Cengel Sec. 11-1)*.

> [!info] Refrigerator and heat pump
> A **refrigerator** exists to keep a space colder than its surroundings by removing $Q_L$ from it. A **heat pump** exists to keep a space warmer than its surroundings by delivering $Q_H$ to it. The working fluid is called the **refrigerant**.
>
> The first law applied to one cycle gives $Q_H=Q_L+W_{net,in}$ for both devices.
>
> *(Cengel Sec. 11-1)*

![[2.4-01-reversed-carnot-schematic-ts.png|420]]
*Fig. 1. A refrigerator or heat pump as a cyclic device between two reservoirs. Cengel Sec. 11-1.*

### 1.1 Coefficient of performance

The measure of performance is the **coefficient of performance**, the ratio of the desired effect to the work paid for it *(Cengel Sec. 11-1)*:

$$\text{COP}_R=\frac{Q_L}{W_{net,in}}=\frac{1}{Q_H/Q_L-1}\qquad\text{COP}_{HP}=\frac{Q_H}{W_{net,in}}=\frac{1}{1-Q_L/Q_H}$$

Subtracting the two definitions and using $Q_H=Q_L+W_{net,in}$ gives, for the same device between the same states,

$$\text{COP}_{HP}=\text{COP}_R+1$$

> [!tip] Quick fact
> - $\text{COP}_{HP}$ is always greater than 1. A heat pump never does worse than an electric resistance heater, which delivers 1 kJ of heat per kJ of electricity, $\text{COP}=1$.
> - $\text{COP}_R$ can be below or above 1; household refrigerators typically run near 1.5 to 2.5 (a typical range, not a fixed value).
> - The relation $\text{COP}_{HP}=\text{COP}_R+1$ holds for the **same cycle** (same states). A machine that runs as a refrigerator at one pair of temperatures and as a heat pump at another pair does not obey it.
> - COP is a ratio of energy flows. It is not an efficiency and may exceed 100 %.

> [!warning] Capacity and COP are different quantities
> **Capacity** (rate of heat removal, kW or tons) says how big the machine is. **COP** says how much work it spends per unit of capacity. Doubling the capacity of a refrigerator at the same COP doubles the power.

> [!example] Worked Example 1. Household refrigerator (built on Sec. 11-1)
> A refrigerator removes heat from the cold space at 45 kJ/min and has a COP of 1.6. Find the power input and the rate at which heat is rejected to the kitchen.
>
> **Basis:** steady operation, COP as defined above.
>
> $\dot W=\dot Q_L/\text{COP}_R=45/1.6=28.125\ \text{kJ/min}=0.469\ \text{kW}$
>
> $\dot Q_H=\dot Q_L+\dot W=45+28.125=73.125\ \text{kJ/min}=1.219\ \text{kW}$
>
> > [!success] Answer
> > Power input 0.469 kW (28.1 kJ/min); heat rejected to the kitchen 1.22 kW (73.1 kJ/min).

> [!example] Worked Example 2. Heat pump against resistance heating (built on Sec. 11-1)
> A house loses heat at 62,000 kJ/h in winter. A heat pump with $\text{COP}_{HP}=3.2$ holds it at 21 deg C with outdoor air at $-5$ deg C. Find the electric power, the heat drawn from outdoors, the power an electric resistance heater would need, and the COP of a Carnot heat pump between the same temperatures.
>
> **Basis:** steady state; the heating rate equals the loss.
>
> $\dot W=\dot Q_H/\text{COP}_{HP}=62{,}000/3.2=19{,}375\ \text{kJ/h}=5.382\ \text{kW}$
>
> $\dot Q_L=\dot Q_H-\dot W=62{,}000-19{,}375=42{,}625\ \text{kJ/h}=11.84\ \text{kW}$
>
> Resistance heater: $\dot W=62{,}000\ \text{kJ/h}=17.22\ \text{kW}$, so the heat pump saves $1-1/3.2=68.75\ \%$ of the electricity.
>
> Carnot limit: $\text{COP}_{HP,max}=T_H/(T_H-T_L)=294.15/(294.15-268.15)=11.31$.
>
> > [!success] Answer
> > 5.38 kW of electricity; 11.84 kW taken from outdoors; 17.22 kW for resistance heating; the Carnot limit is 11.31, so the real machine reaches 28 % of it.

### 1.2 The ton of refrigeration and the board units

Refrigeration capacity is quoted in **tons of refrigeration** (TR). The ton was defined by the heat needed to melt one ton of ice in a day, and it has been fixed in energy units:

| Unit | Value |
|---|---|
| 1 TR | 12,000 Btu/h |
| 1 TR | 200 Btu/min |
| 1 TR | 211 kJ/min (211.01 exactly) |
| 1 TR | 3.517 kW (3.5169 exactly; boards also use 3.516) |
| 1 TR | 50.4 kcal/min (3024 kcal/h) |
| 1 hp | 0.7457 kW (0.746 on the board) |

> [!info] Ton of refrigeration
> One **ton of refrigeration** is a cooling rate of 12,000 Btu/h, which equals 211 kJ/min or 3.517 kW. It is a board-fixed unit, not a physical law: the number comes from the latent heat of fusion of ice (about 288,000 Btu per short ton in a 24 h day, divided by 24).[^tr]
>
> *(Cengel Sec. 11-1)*

Three other quantities appear in problems *(Cengel Sec. 11-1 for EER; the others are the board's own forms)*:

> [!info] EER, kW per ton and hp per ton
> The **energy efficiency ratio** is the cooling rate in Btu/h per watt of electric input: $\text{EER}=3.412\,\text{COP}$, since 1 W = 3.412 Btu/h.
>
> **Power per ton** is the input power divided by the capacity in tons: $\text{kW/TR}=3.517/\text{COP}$ and $\text{hp/TR}=4.715/\text{COP}$.
>
> The factor 4.715 is $12{,}000\ \text{Btu/h}\div2545\ \text{Btu/h per hp}$; it equals $3.517/0.7457=4.716$ to the digits shown.

> [!example] Worked Example 3. Units on one problem (built on Sec. 11-1)
> A cooling load of 35 kW is carried by a unit rated at EER 11.5. Find the capacity in tons, the COP, the power per ton in kW and in hp, and the electric input.
>
> **Basis:** 1 TR = 3.5169 kW; EER in Btu/h per W.
>
> Capacity: $35/3.5169=9.952\ \text{TR}$ (with 3.516 or 3.517 the result is 9.954 or 9.952: no practical difference).
>
> $\text{COP}=\text{EER}/3.412=11.5/3.412=3.370$
>
> $\text{kW/TR}=3.5169/3.370=1.043$; $\text{hp/TR}=1.043/0.7457=1.399$ (and $4.715/3.370=1.399$)
>
> Electric input: $35/3.370=10.39\ \text{kW}$, which is $9.952\times1.043=10.39\ \text{kW}$.
>
> > [!success] Answer
> > 9.95 TR; COP 3.37; 1.04 kW/TR = 1.40 hp/TR; input 10.4 kW.

---

## 2. The reversed Carnot cycle

A reversible heat engine run backward is the reversed Carnot cycle. Its four processes in a refrigerator are *(Cengel Sec. 11-2)*:

| Process | Description |
|---|---|
| 1-2 | Reversible adiabatic (isentropic) compression from $T_L$ to $T_H$ |
| 2-3 | Isothermal heat rejection $Q_H$ at $T_H$ |
| 3-4 | Isentropic expansion from $T_H$ to $T_L$ |
| 4-1 | Isothermal heat absorption $Q_L$ at $T_L$ |

![[2.4-15-reversed-carnot-ts.png|460]]
*Fig. 2. The reversed Carnot cycle on the T-s plane, with the temperatures of Example 4 ($-10$ and 40 deg C). Cengel Sec. 11-2.*

On the T-s plane the cycle is a rectangle. Because the heat transfers are isothermal, $Q_H=T_H\Delta s$ and $Q_L=T_L\Delta s$ with the same $\Delta s$ on both isotherms, so

$$\text{COP}_{R,Carnot}=\frac{T_L}{T_H-T_L}\qquad\text{COP}_{HP,Carnot}=\frac{T_H}{T_H-T_L}$$

with absolute temperatures. These are the **largest COPs possible between two temperature limits**; every real cycle is below them *(Cengel Sec. 11-2)*.

> [!tip] Quick fact
> - $\text{COP}_{R,Carnot}$ rises as $T_L$ rises and as $T_H$ falls. **A small temperature lift is the cheapest cooling.**
> - The Carnot COP depends only on the two temperatures, not on the refrigerant.
> - Use kelvin. The most common slip is using deg C in $T_L/(T_H-T_L)$.
> - The temperature difference $T_H-T_L$ here is between the **refrigerant** in the evaporator and the refrigerant in the condenser, which are about 5 to 10 K inside the source and sink temperatures in a real plant.

> [!note] Why the reversed Carnot cycle is not built
> Process 1-2 would compress a two-phase mixture, which wears the compressor (liquid droplets) and is hard to control. Process 3-4 would need a turbine expanding a liquid and vapor mixture, whose small work output does not justify its cost. The practical cycle of Section 3 removes both problems *(Cengel Sec. 11-2, 11-3)*.

> [!example] Worked Example 4. Reversed Carnot refrigerator and heat pump (built on Sec. 11-2)
> A reversed Carnot cycle works between $-10$ deg C and 40 deg C. Find the COP as a refrigerator and as a heat pump. For a 10 TR refrigerator, find the power and the heat rejected, in kW per ton and hp per ton.
>
> **Basis:** $T_L=263.15$ K, $T_H=313.15$ K; 10 TR = 35.17 kW.
>
> $\text{COP}_R=263.15/(313.15-263.15)=263.15/50=5.263$
>
> $\text{COP}_{HP}=313.15/50=6.263=\text{COP}_R+1$
>
> $\dot W=35.17/5.263=6.682\ \text{kW}$, so $6.682/10=0.668\ \text{kW/TR}$ and $0.668/0.7457=0.896\ \text{hp/TR}$
>
> $\dot Q_H=35.17+6.682=41.85\ \text{kW}$
>
> > [!success] Answer
> > $\text{COP}_R=5.26$, $\text{COP}_{HP}=6.26$; 6.68 kW and 41.85 kW rejected, 0.668 kW/TR = 0.896 hp/TR.

---

## 3. The ideal vapor-compression cycle

The refrigerant is a fluid that evaporates at a low temperature and condenses at a high one, so the two isothermal heat transfers of the Carnot cycle happen at constant pressure inside the two-phase region. Four changes are made to the reversed Carnot cycle *(Cengel Sec. 11-3)*:

1. **The refrigerant is compressed in the superheated vapor region.** Compression starts from saturated vapor, never from a mixture.
2. **The condenser takes the refrigerant all the way to saturated liquid** (not part-way), so only liquid enters the expansion device.
3. **A throttling device replaces the turbine.** The expansion is isenthalpic, not isentropic.
4. **The evaporator brings the refrigerant to saturated vapor.**

![[2.4-02-vapor-compression-circuit.png|420]]
*Fig. 3. The four-component circuit. State numbers match Fig. 4. Cengel Sec. 11-3.*

![[2.4-03-ideal-cycle-ts-ph.png|660]]
*Fig. 4. The ideal vapor-compression cycle for R-134a between $-10$ deg C evaporation and 40 deg C condensation, from CoolProp. The dashed line 3-4 is the throttling process (irreversible, so the path is only a guide). Cengel Sec. 11-3.*

> [!info] The four processes of the ideal cycle
> | Process | Device | What happens |
> |---|---|---|
> | 1-2 | Compressor | Isentropic compression from saturated vapor at $P_e$ to superheated vapor at $P_c$ |
> | 2-3 | Condenser | Constant-pressure heat rejection: desuperheat, condense, leave as saturated liquid |
> | 3-4 | Expansion valve | Throttling at constant enthalpy, $h_4=h_3$; the fluid flashes to a low-quality mixture |
> | 4-1 | Evaporator | Constant-pressure, constant-temperature heat absorption to saturated vapor |
>
> *(Cengel Sec. 11-3)*

Applying the steady-flow energy equation to each device, with changes of kinetic and potential energy neglected, gives per kilogram of refrigerant:

$$q_L=h_1-h_4\qquad w_{in}=h_2-h_1\qquad q_H=h_2-h_3\qquad h_4=h_3$$

$$\text{COP}_R=\frac{h_1-h_4}{h_2-h_1}\qquad\text{COP}_{HP}=\frac{h_2-h_3}{h_2-h_1}$$

and, for a capacity $\dot Q_L$,

$$\dot m=\frac{\dot Q_L}{h_1-h_4}\qquad\dot W=\dot m(h_2-h_1)\qquad\dot Q_H=\dot m(h_2-h_3)=\dot Q_L+\dot W$$

The volume flow that a compressor must handle is $\dot V_1=\dot m v_1$ where $v_1$ is the specific volume at the **compressor inlet**; it sets the compressor size (see [[Vapor Compression Refrigeration]] for displacement).

> [!tip] Quick fact
> - The **refrigerating effect** is $h_1-h_4$ (kJ/kg), the heat absorbed per kg. The **latent heat the evaporator really uses** is $h_1-h_4$, not $h_{fg}$, because the fluid enters with quality $x_4>0$ after the valve.
> - The fraction of refrigerant that flashes in the valve, $x_4=(h_4-h_f)/(h_{fg})$ at evaporator pressure, is lost refrigerating effect. **Subcooling the liquid before the valve lowers $h_4$ and raises the effect.**
> - **Pressure-enthalpy diagram.** Heat and work are horizontal distances: compression $h_2-h_1$, condensation $h_2-h_3$, evaporation $h_1-h_4$. Evaporation and condensation are horizontal lines, throttling is vertical, and compression follows a constant-entropy line.
> - On the T-s diagram heat is an area; on the P-h diagram it is a length. Use P-h for calculations.

> [!example] Worked Example 5. Ideal R-134a cycle, 10 TR (built on Sec. 11-3)
> An ideal vapor-compression refrigerator uses R-134a, evaporating at $-10$ deg C and condensing at 40 deg C. The capacity is 10 TR. Find the compressor discharge temperature, the quality entering the evaporator, the refrigerant flow, compressor power, condenser heat, COP, the compressor inlet volume flow, and the ratio of COP to the Carnot COP.
>
> **Basis:** ideal cycle; CoolProp properties, enthalpy zero at saturated liquid at $-40$ deg C. $P_e=200.6$ kPa and $P_c=1016.6$ kPa are the saturation pressures at $-10$ and 40 deg C.
>
> | State | Condition | $h$ (kJ/kg) | Note |
> |---|---|---|---|
> | 1 | Saturated vapor, $-10$ deg C, 200.6 kPa | 244.52 | $s_1=0.9377$ kJ/kg$\cdot$K, $v_1=0.09959$ m$^3$/kg |
> | **2** | **1016.6 kPa, $s_2=s_1$** | **278.34** | **$T_2=46.3$ deg C** |
> | 3 | Saturated liquid, 40 deg C | 108.27 | |
> | 4 | Mixture at 200.6 kPa, $h_4=h_3$ | 108.27 | $x_4=0.338$ |
>
> $x_4=(108.27-38.55)/(244.52-38.55)=0.338$ (with $h_f=38.55$ and $h_g=244.52$ kJ/kg at $-10$ deg C)
>
> $q_L=h_1-h_4=244.52-108.27=136.26\ \text{kJ/kg}$
>
> $w_{in}=h_2-h_1=278.34-244.52=33.81\ \text{kJ/kg}$
>
> $q_H=h_2-h_3=278.34-108.27=170.07\ \text{kJ/kg}$
>
> $\text{COP}_R=136.26/33.81=4.029$
>
> Capacity $=10\times3.5169=35.17\ \text{kW}$, so $\dot m=35.17/136.26=0.2581\ \text{kg/s}$
>
> $\dot W=0.2581\times33.81=8.728\ \text{kW}$ ($0.873$ kW/TR, 1.17 hp/TR); $\dot Q_H=0.2581\times170.07=43.90\ \text{kW}=35.17+8.73$
>
> $\dot V_1=\dot mv_1=0.2581\times0.09959=0.02570\ \text{m}^3/\text{s}=25.7\ \text{L/s}$
>
> Carnot between the same two temperatures: $263.15/50=5.263$, so $\text{COP}/\text{COP}_{Carnot}=4.029/5.263=0.766$.
>
> > [!success] Answer
> > $T_2=46.3$ deg C; $x_4=0.338$; $\dot m=0.258$ kg/s; $\dot W=8.73$ kW; $\dot Q_H=43.9$ kW; COP 4.03; $\dot V_1=25.7$ L/s; 77 % of the Carnot COP.

### 3.1 How COP depends on the temperature limits

![[2.4-06-cop-vs-evaporating-temperature.png|520]]
*Fig. 5. Ideal cycle COP and Carnot COP against evaporator temperature at 40 deg C condensing (R-134a, CoolProp). Cengel Sec. 11-3.*

| Evaporator temperature (deg C) | $-40$ | $-30$ | $-20$ | $-10$ | 0 | 10 |
|---|---|---|---|---|---|---|
| Carnot COP | 2.91 | 3.47 | 4.22 | 5.26 | 6.83 | 9.44 |
| Ideal vapor-compression COP | 1.88 | 2.38 | 3.06 | 4.03 | 5.49 | 7.96 |

Lowering the evaporating temperature costs COP and raises the pressure ratio, and the compressor and the refrigerant both set a practical floor. Raising the condensing temperature does the same. **Each kelvin of extra lift costs about 3 % of COP** near $-10$ and 40 deg C: raising the evaporator by 1 K raises the ideal COP by 3.0 %, and raising the condensing temperature by 1 K lowers it by 2.7 % (R-134a, CoolProp). This is why condenser fouling and low evaporator airflow show up as higher power per ton.

> [!example] Worked Example 6. Ideal cycle from given enthalpies (board-style, built on Sec. 11-3)
> A refrigeration plant has a capacity of 50 kW. Its ideal cycle has enthalpies $h_1=402$ kJ/kg at the compressor inlet, $h_2=436$ kJ/kg at the compressor outlet and $h_3=248$ kJ/kg at the condenser outlet. Find the refrigerant flow, compressor power, COP, heat rejected, the capacity in tons, the EER, and the power per ton in kW and in hp.
>
> **Basis:** ideal cycle; $h_4=h_3$. The enthalpies are given data of the kind a board problem prints.
>
> $q_L=h_1-h_4=402-248=154\ \text{kJ/kg}$; $\dot m=50/154=0.3247\ \text{kg/s}$
>
> $\dot W=0.3247(436-402)=11.04\ \text{kW}$
>
> $\text{COP}=50/11.04=4.529$; $\dot Q_H=0.3247(436-248)=61.04\ \text{kW}=50+11.04$
>
> Capacity $=50/3.5169=14.22\ \text{TR}$
>
> $\text{EER}=3.412\times4.529=15.45$
>
> $\text{kW/TR}=11.04/14.22=0.776$; $\text{hp/TR}=4.715/4.529=1.041$ (and $0.776/0.7457=1.041$)
>
> > [!success] Answer
> > $\dot m=0.325$ kg/s; $\dot W=11.04$ kW; COP 4.53; $\dot Q_H=61.0$ kW; 14.2 TR; EER 15.5; 0.776 kW/TR = 1.04 hp/TR.

---

## 4. The actual vapor-compression cycle

The ideal cycle differs from a real one in four ways *(Cengel Sec. 11-4)*.

![[2.4-04-actual-vs-ideal-ts-ph.png|660]]
*Fig. 6. Actual cycle (solid) against the ideal cycle (dashed). The diagram draws small pressure drops in the evaporator, line and condenser to show their direction; Example 7 neglects them and keeps only superheat, subcooling and the compressor efficiency. Cengel Sec. 11-4.*

| Departure | Cause | Effect |
|---|---|---|
| **Superheat at the evaporator exit** | The evaporator is run so that no liquid reaches the compressor (liquid slugging damages it); the expansion valve is controlled by the superheat | State 1 is in the vapor region; compressor work and volume flow rise slightly, and some refrigerating effect is gained |
| **Pressure drops** in the evaporator, suction line, condenser and discharge line | Friction | The compressor must lift between a lower suction pressure and a higher discharge pressure, so $w_{in}$ rises |
| **Subcooling at the condenser exit** | The liquid is cooled a few kelvin below saturation so that it does not flash in the liquid line | $h_3$ falls, the refrigerating effect $h_1-h_4$ rises |
| **Irreversible compression** | Friction and heat transfer in the compressor | Entropy rises across the compressor; $h_2$ is higher than $h_{2s}$ |

The last item is described by the **isentropic efficiency of the compressor**:

$$\eta_C=\frac{w_s}{w_a}=\frac{h_{2s}-h_1}{h_2-h_1}\qquad\Rightarrow\qquad h_2=h_1+\frac{h_{2s}-h_1}{\eta_C}$$

where $h_{2s}$ is the enthalpy after isentropic compression from the actual inlet state to the discharge pressure *(Cengel Sec. 11-4)*.

> [!tip] Quick fact
> - **Superheating** the suction vapor raises the specific volume at the compressor inlet, so a given displacement moves less mass; it protects the compressor.
> - **Subcooling** the liquid is nearly free capacity: it lowers $h_3$, and $h_4=h_3$.
> - The **actual COP is lower** than the ideal COP mainly because of $\eta_C<1$ and the pressure drops.
> - The compressor discharge temperature rises with pressure ratio and with $1/\eta_C$; high discharge temperature breaks down the lubricating oil.

> [!example] Worked Example 7. Actual cycle, 10 TR (built on Sec. 11-4)
> The refrigerator of Example 5 operates between the same saturation pressures (200.6 and 1016.6 kPa) but the refrigerant leaves the evaporator superheated by 5 K, leaves the condenser subcooled by 4 K, and the compressor has $\eta_C=0.80$. Pressure drops in the lines are neglected. Find the discharge state, the flow, power, heat rejected, COP, the volume flow at the compressor inlet, and the second-law efficiency.
>
> **Basis:** CoolProp R-134a. State 1: 200.6 kPa and $-5$ deg C. State 3: 1016.6 kPa and 36 deg C.
>
> | State | Condition | $h$ (kJ/kg) |
> |---|---|---|
> | 1 | 200.6 kPa, $-5$ deg C | 248.78 |
> | 2s | 1016.6 kPa, $s_{2s}=s_1$ | 283.50 |
> | **2** | **actual, $\eta_C=0.80$** | **292.18** |
> | 3 | 1016.6 kPa, 36 deg C | 102.32 |
> | 4 | $h_4=h_3$ | 102.32 |
>
> $h_2=h_1+(h_{2s}-h_1)/\eta_C=248.78+(283.50-248.78)/0.80=292.18\ \text{kJ/kg}$, at $T_2=59.1$ deg C
>
> $q_L=h_1-h_4=248.78-102.32=146.46\ \text{kJ/kg}$; $w_{in}=292.18-248.78=43.39\ \text{kJ/kg}$
>
> $\text{COP}_R=146.46/43.39=3.375$
>
> $\dot m=35.17/146.46=0.2401\ \text{kg/s}$; $\dot W=0.2401\times43.39=10.42\ \text{kW}$; $\dot Q_H=0.2401(292.18-102.32)=45.59\ \text{kW}$
>
> $\dot V_1=\dot mv_1=24.5\ \text{L/s}$ at the superheated inlet state.
>
> **Second-law efficiency:** $\eta_{II}=\text{COP}/\text{COP}_{Carnot}=3.375/5.263=0.641$.
>
> > [!success] Answer
> > $T_2=59.1$ deg C; $\dot m=0.240$ kg/s; $\dot W=10.4$ kW; $\dot Q_H=45.6$ kW; COP 3.38 (down from 4.03); $\dot V_1=24.5$ L/s; $\eta_{II}=64$ %.

Superheat and subcooling are beneficial in the sense that they raise the refrigerating effect per kilogram, while the compressor efficiency is what lowers the COP. In this example the 16 % drop in COP (4.03 to 3.38) comes almost entirely from the compressor: $h_2-h_1$ rises 28 % while $h_1-h_4$ rises 7.5 %.

---

## 5. Selecting a refrigerant

The cycle diagrams are drawn for one refrigerant, but the choice of fluid sets the pressures, the compressor size, the safety class and the legal life of a plant. Cengel lists the properties a refrigerant should have *(Cengel Sec. 11-5)*:

| Requirement | Why it matters |
|---|---|
| Low normal boiling point, so that the **evaporator pressure is above atmospheric** | A pressure below 1 atm lets air leak into the system, which then must be purged |
| Moderate condensing pressure | High pressures mean heavy piping and compressors |
| **High enthalpy of vaporization** | Fewer kilograms of refrigerant per ton, so a smaller flow and smaller equipment |
| **High critical temperature** | The condenser must stay below the critical point, in the subcritical region where the cycle uses latent heat |
| Freezing point below the lowest evaporator temperature | Solid refrigerant would block the evaporator |
| Chemical stability, compatibility with oil and materials, non-corrosive | Long life without decomposition at the discharge temperature |
| Non-toxic, non-flammable | Safety; refrigerants are graded by the ASHRAE safety class |
| Low cost, and ozone-friendly with low global-warming potential | The reason the working fluids have been replaced three times |

![[2.4-05-refrigerant-vapor-pressure.png|520]]
*Fig. 7. Saturation pressure against temperature for common refrigerants, from CoolProp. A refrigerant whose pressure at the evaporator temperature is below the 1 atm line cannot operate there without air leaking in. Cengel Sec. 11-5.*

The table below gives CoolProp properties of ten refrigerants. The last columns are the ASHRAE safety class and the 100-year global-warming potential in the rounded values of the IPCC Fourth Assessment Report; later assessments give different GWP values, so the GWP column is only a ranking.[^gwp]

| Refrigerant | Normal boiling point (deg C) | Critical temp. (deg C) | $P_{sat}$ at $-10$ deg C (kPa) | $P_{sat}$ at 40 deg C (kPa) | ODP | GWP (AR4, approx.) | Safety class |
|---|---|---|---|---|---|---|---|
| R-12 (obsolete) | $-29.8$ | 112.0 | 218.8 | 958.8 | 1.0 | 10,900 | A1 |
| R-22 | $-40.8$ | 96.1 | 354.8 | 1533.6 | about 0.05 | 1,810 | A1 |
| R-134a | $-26.1$ | 101.1 | 200.6 | 1016.6 | 0 | 1,430 | A1 |
| R-410A | $-51.4$ | 71.3 | 572.7 | 2418.6 | 0 | 2,090 | A1 |
| R-32 | $-51.7$ | 78.1 | 582.6 | 2478.3 | 0 | 675 | A2L |
| R-1234yf | $-29.5$ | 94.7 | 221.8 | 1018.5 | 0 | below 1 | A2L |
| R-717 (ammonia) | $-33.3$ | 132.4 | 290.6 | 1554.5 | 0 | 0 | B2L |
| R-744 (CO$_2$) | sublimes at about $-78.5$ | 31.0 | 2648.7 | above critical | 0 | 1 | A1 |
| R-290 (propane) | $-42.1$ | 96.7 | 345.3 | 1369.4 | 0 | about 3 | A3 |
| R-600a (isobutane) | $-11.7$ | 134.7 | 108.5 | 531.2 | 0 | about 3 | A3 |

> [!tip] Quick fact
> - **Ammonia (R-717)** has by far the highest enthalpy of vaporization (about 1,300 kJ/kg at $-10$ deg C against about 200 kJ/kg for R-134a), so it needs a small mass flow. It is toxic and the standard industrial and cold-storage refrigerant. It attacks copper and copper alloys, so ammonia plants use steel and iron.
> - **Carbon dioxide (R-744)** has a critical temperature of 31 deg C, so condensation is impossible on a warm day; CO$_2$ plants run **transcritical** (gas cooler instead of condenser) or in the low stage of a cascade.
> - **R-12** (ODP 1) was banned under the Montreal Protocol; **R-22** (ODP about 0.05) is being phased out; **R-134a** has no ozone effect but a high GWP; R-32 and R-1234yf are low-GWP replacements and are mildly flammable (class A2L).
> - **Hydrocarbons** (R-290 propane, R-600a isobutane) have excellent thermodynamic properties and low GWP but are flammable (class A3), so their charge size is limited.
> - **R-600a** boils at $-11.7$ deg C, so at $-10$ deg C its pressure is just above atmospheric; this is why it suits only high-evaporating-temperature duty such as household refrigerators.

> [!info] Ozone depletion potential and global-warming potential
> **ODP** is the ozone destruction caused by 1 kg of a substance relative to 1 kg of R-11 (R-11 has ODP = 1). **GWP** is the warming effect of 1 kg relative to 1 kg of CO$_2$ over a stated horizon, usually 100 years. Chlorine in the molecule makes ODP non-zero; a molecule with no chlorine, such as R-134a, has ODP = 0 but may still have a high GWP.
>
> *(Cengel Sec. 11-5)*

### 5.1 The R-number

The ASHRAE designation encodes the molecular formula *(Cengel Sec. 11-5)*. For a saturated hydrocarbon derivative with the formula $\text{C}_m\text{H}_n\text{F}_p\text{Cl}_q$ the number is the three digits

$$R\text{-}(m-1)(n+1)(p)$$

and the number of chlorine atoms is whatever is needed to fill the carbon valences: $q=2m+2-n-p$. A first digit of zero is dropped. A suffix letter marks an isomer.

| R-number | Formula | Digits $(m-1)(n+1)(p)$ |
|---|---|---|
| R-11 | CCl$_3$F | 0, 1, 1 gives 11 |
| R-12 | CCl$_2$F$_2$ | 0, 1, 2 gives 12 |
| R-22 | CHClF$_2$ | 0, 2, 2 gives 22 |
| R-113 | C$_2$Cl$_3$F$_3$ | 1, 1, 3 gives 113 |
| R-134a | CH$_2$FCF$_3$ (C$_2$H$_2$F$_4$) | 1, 3, 4 gives 134, suffix a |
| R-290 | C$_3$H$_8$ | 2, 9, 0 gives 290 (propane) |

Other series: **R-4xx** are zeotropic blends (R-410A is a near-azeotropic blend of R-32 and R-125), **R-5xx** are azeotropic blends (R-502), the **R-6xx** series holds the other organics (R-600 butane, R-600a isobutane), and **R-7xx** are inorganic compounds numbered 700 plus the molar mass: **R-717** is ammonia ($M=17$), **R-718** water ($M=18$), **R-744** carbon dioxide ($M=44$). **R-1xxx** (R-1150, R-1234yf) are unsaturated compounds (ethylene, HFOs) *(Cengel Sec. 11-5 for the scheme)*.

> [!note] How to identify a refrigerant from its number
> To find the formula of R-$abc$ with three digits: carbons $=a+1$, hydrogens $=b-1$, fluorines $=c$, and chlorines fill the remaining valences. R-22: $a=0,b=2,c=2$ gives one carbon, one hydrogen, two fluorines, and $2(1)+2-1-2=1$ chlorine: CHClF$_2$.

> [!question] Theory check: is the GWP of R-134a "high"?
> Yes against the new generation (R-1234yf, R-290), but small against R-12, so sources written in different decades call R-134a both a "replacement" and a "problem". The Montreal Protocol (1987) targets ozone depletion; the Kigali Amendment (2016) adds a phase-down of HFCs for their warming effect. A board reviewer that calls R-134a "ozone-friendly" is right on ODP, and a recent text that calls it "phase-down" is right on GWP.

---

## 6. Heat pump systems

A heat pump is a refrigeration cycle whose useful output is the condenser heat. The cycle diagram is the one of Fig. 4, with the evaporator now extracting heat from the **cold source** (outdoor air, ground, well water) and the condenser heating the room *(Cengel Sec. 11-6)*.

![[2.4-07-heat-pump-reversing-valve.png|640]]
*Fig. 8. An air-source heat pump that heats in winter and cools in summer. A four-way reversing valve swaps the coil that acts as evaporator and the coil that acts as condenser. Cengel Sec. 11-6.*

**Heat sources.** The COP falls as the source temperature falls, because the lift $T_H-T_L$ grows *(Cengel Sec. 11-6)*:

| Source | Behavior |
|---|---|
| **Outdoor air** | Cheapest to install; capacity and COP fall in cold weather, just when the heating load is highest; the outdoor coil runs colder than the air and frosts at outdoor temperatures near or below about 5 deg C, which needs a defrost cycle |
| **Ground** (buried loop) | Ground below a few meters stays near the annual mean temperature, so the COP falls little in winter; higher installation cost |
| **Well or surface water** | Temperature stable and above freezing, so a good COP; availability and fouling limit its use |

> [!tip] Quick fact
> - **A heat pump heats when its evaporator is outdoors; it cools when the reversing valve swaps the coils.** The refrigerant flow through the compressor never reverses.
> - A heat pump pays when the electricity cost of one kWh of heat, $p_e/\text{COP}$, is below the cost of one kWh of useful heat from the competing fuel, $p_f$.
> - The seasonal COP of installed air-source units is typically about 2 to 4, lower in cold climates. The value depends on the climate, so it is not a board constant.
> - The major problem of the air-source heat pump is **frosting of the outdoor coil**, which blocks airflow and lowers the capacity.
> - Because the condenser must reach a higher temperature for a heating coil or a hot-water coil, the heating COP falls with the supply-temperature requirement; a low-temperature floor system suits a heat pump better than a high-temperature radiator system.

> [!example] Worked Example 8. Ideal R-134a heat pump (built on Sec. 11-6)
> An ideal vapor-compression heat pump uses R-134a with $-5$ deg C evaporation and 50 deg C condensation and must deliver 8 kW of heating. Find the flow, compressor power, the heat drawn from the source, the heating COP, the cooling COP of the same cycle, and the Carnot heating COP.
>
> **Basis:** ideal cycle, CoolProp. $P_e=243.3$ kPa, $P_c=1317.9$ kPa.
>
> $h_1=247.51$ kJ/kg (saturated vapor at $-5$ deg C); $s_1$ gives $h_2=282.72$ kJ/kg at 1317.9 kPa; $h_3=h_4=123.48$ kJ/kg (saturated liquid at 50 deg C)
>
> $\text{COP}_{HP}=(h_2-h_3)/(h_2-h_1)=(282.72-123.48)/(282.72-247.51)=159.24/35.21=4.523$
>
> $\dot m=8/159.24=0.05024\ \text{kg/s}$; $\dot W=0.05024\times35.21=1.769\ \text{kW}$
>
> $\dot Q_L=\dot m(h_1-h_4)=0.05024\times124.03=6.231\ \text{kW}=8-1.769$
>
> The same cycle as a refrigerator: $\text{COP}_R=124.03/35.21=3.523=\text{COP}_{HP}-1$.
>
> Carnot heating COP: $323.15/(323.15-268.15)=323.15/55=5.875$.
>
> > [!success] Answer
> > $\dot W=1.77$ kW; $\dot m=0.0502$ kg/s; 6.23 kW from the source; $\text{COP}_{HP}=4.52$ (ideal; 77 % of Carnot); resistance heating would use 8.00 kW, 4.5 times as much. A real unit with the losses of Section 4 would show a lower COP.

---

## 7. Innovative vapor-compression systems

The simple cycle works well for moderate temperature lifts. Three modifications handle low temperatures and several loads *(Cengel Sec. 11-7)*.

### 7.1 Cascade refrigeration

A single-stage cycle for a very low evaporator temperature faces a high pressure ratio, a high discharge temperature and a refrigerant whose evaporating pressure is far below atmospheric. Two or more complete cycles are run in series, each with its own refrigerant. The **lower loop** evaporates at the low temperature and rejects heat to the **cascade heat exchanger**, which is the evaporator of the **upper loop**. The upper loop rejects heat to the surroundings *(Cengel Sec. 11-7)*.

![[2.4-08-cascade-system.png|680]]
*Fig. 9. A two-loop cascade. States 1 to 4 are the upper loop and 5 to 8 the lower loop; the cascade heat exchanger evaporates the upper loop and condenses the lower. Right: both loops of Example 9 on one T-s plane (R-134a in both, for illustration). Cengel Sec. 11-7.*

The coupling condition is an energy balance on the cascade heat exchanger, with an adiabatic outer shell:

$$\dot m_H(h_1-h_4)=\dot m_L(h_6-h_7)$$

where states 1 and 4 are the upper loop leaving and entering the heat exchanger, and states 6 and 7 are the lower loop entering and leaving. The total power is $\dot W=\dot m_L(h_6-h_5)+\dot m_H(h_2-h_1)$ and

$$\text{COP}=\frac{\dot m_L(h_5-h_8)}{\dot W}$$

The condensing temperature of the lower loop must be **above** the evaporating temperature of the upper loop (a temperature difference of 5 to 10 K), or heat will not flow in the right direction.

> [!tip] Quick fact
> - Cascade systems are used for temperatures below about $-40$ deg C that single-stage plants cannot reach economically (low-temperature freezing, ultra-low freezers, gas liquefaction).
> - **Each loop can use the refrigerant best suited to its range**: a high-pressure fluid at the low-temperature end (so that it stays above atmospheric pressure) and a conventional fluid in the upper loop. This is the cascade's main advantage over a two-stage plant with one refrigerant.
> - The two loops are **in series** *(the board's usual answer)*.
> - Cascade plants cost more to build and need two circuits' controls; the saving is in compressor size and in discharge temperature.

> [!example] Worked Example 9. Two-loop cascade (built on Sec. 11-7)
> A cascade refrigerator uses R-134a in both loops. The lower loop evaporates at $-40$ deg C and condenses at $-5$ deg C, the upper loop evaporates at $-15$ deg C and condenses at 40 deg C, so the cascade heat exchanger has a 10 K temperature difference. The cooling load is 30 kW. Compare the COP with that of a single-stage cycle between $-40$ and 40 deg C.
>
> **Basis:** ideal cycles, CoolProp. Saturation pressures: 51.2 kPa at $-40$ deg C, 243.3 kPa at $-5$ deg C, 1016.6 kPa at 40 deg C.
>
> | State | Description | $h$ (kJ/kg) |
> |---|---|---|
> | 5 | lower loop, saturated vapor, $-40$ deg C | 225.86 |
> | 6 | after isentropic compression to the $-5$ deg C saturation pressure | 256.90 |
> | 7 = 8 | saturated liquid at $-5$ deg C; throttled | 45.17 |
> | 1 | upper loop, saturated vapor, $-15$ deg C | 241.48 |
> | 2 | after isentropic compression to 1016.6 kPa | 279.53 |
> | 3 = 4 | saturated liquid at 40 deg C; throttled | 108.27 |
>
> $\dot m_L=\dot Q_L/(h_5-h_8)=30/(225.86-45.17)=0.1660\ \text{kg/s}$
>
> Cascade heat exchanger balance: $\dot m_H=\dot m_L(h_6-h_7)/(h_1-h_4)=0.1660(256.90-45.17)/(241.48-108.27)=0.2639\ \text{kg/s}$, a flow ratio of 1.59.
>
> $\dot W_L=0.1660(256.90-225.86)=5.153\ \text{kW}$; $\dot W_H=0.2639(279.53-241.48)=10.04\ \text{kW}$
>
> $\text{COP}=30/(5.153+10.04)=30/15.19=1.974$
>
> Single stage, $-40$ to 40 deg C: pressure ratio $1016.6/51.2=19.9$, $T_2=55.6$ deg C, $\text{COP}=1.881$. The pressure ratios of the two loops are 4.75 and 6.20.
>
> > [!success] Answer
> > $\dot m_L=0.166$ kg/s, $\dot m_H=0.264$ kg/s; total power 15.2 kW; COP 1.97 against 1.88 for a single stage (5 % better); the pressure ratio per compressor falls from 19.9 to 4.75 and 6.20, and heat rejected at the condenser is $30+15.19=45.2$ kW.

The small COP gain is typical when both loops use the same refrigerant. The real benefit of a cascade is that each compressor works at a modest pressure ratio and that the lower loop can use a refrigerant that keeps its evaporator above atmospheric pressure. See [[Multi-Stage, Cascade, and Absorption Refrigeration]] for board problems on the cascade temperature split.

### 7.2 Multistage compression with a flash chamber

When the refrigerant must be compressed through a large pressure ratio and one refrigerant is used, compression is done in two stages with a **flash chamber** between them. The condenser liquid is throttled to an intermediate pressure $P_m$ in the first valve. In the **flash chamber** the saturated vapor separates from the saturated liquid. The vapor mixes with the superheated vapor leaving the low-pressure compressor (**mixing chamber**), which cools it, so the high-pressure compressor works on a cooler and denser vapor than it would otherwise *(Cengel Sec. 11-7)*. Only the liquid goes on to the second valve and the evaporator.

![[2.4-09-two-stage-flash-chamber.png|680]]
*Fig. 10. Two-stage compression with a flash chamber. The flash vapor (state 9) and the low-stage discharge (state 2) mix at state 3. Right: P-h diagram from Example 10. Cengel Sec. 11-7.*

Take **1 kg of refrigerant through the condenser and the high-pressure compressor**. State numbers follow Fig. 10: 5 condenser exit, 6 after the first valve ($h_6=h_5$), 7 saturated liquid at $P_m$, 9 saturated vapor at $P_m$, 8 after the second valve ($h_8=h_7$).

$$x=\frac{h_6-h_7}{h_9-h_7}\qquad\text{(mass fraction that flashes)}$$

The mass through the evaporator and low-pressure compressor is $(1-x)$. Mixing chamber:

$$h_3=(1-x)h_2+x\,h_9$$

$$q_L=(1-x)(h_1-h_8)\qquad w_{in}=(1-x)(h_2-h_1)+(h_4-h_3)\qquad\text{COP}=\frac{q_L}{w_{in}}$$

The intermediate pressure is often taken as the **geometric mean** of the evaporator and condenser pressures, $P_m=\sqrt{P_eP_c}$, which is the minimum-work choice for ideal-gas two-stage compression and a good approximation for a refrigerant *(standard result)*.

> [!tip] Quick fact
> - **The flash chamber removes the vapor produced by the first throttling before the evaporator**, so the evaporator and low-pressure compressor handle only the liquid fraction $(1-x)$, and the vapor is compressed from $P_m$, not $P_e$.
> - **The mixing chamber cools the high-pressure compressor suction**, the way an intercooler does in a gas turbine.
> - A **flash chamber** and a **subcooler (liquid-to-liquid heat exchanger)** both reduce the power of a two-stage plant; the board answer for the purpose of a subcooler in a two-stage system is "reduce the total power requirement".
> - The flash chamber is not a heat exchanger. It is a separator at one pressure.

> [!example] Worked Example 10. Two-stage cycle with a flash chamber (built on Sec. 11-7)
> R-134a is evaporated at $-30$ deg C and condensed at 40 deg C in a two-stage cycle with a flash chamber and a mixing chamber. Take the intermediate pressure as the geometric mean of the saturation pressures. Find the intermediate pressure, the flash fraction, and the COP, and compare with a single-stage cycle between the same temperatures.
>
> **Basis:** ideal cycle, CoolProp. $P_e=84.38$ kPa, $P_c=1016.6$ kPa.
>
> $P_m=\sqrt{84.38\times1016.6}=292.9\ \text{kPa}$ (saturation temperature 0.0 deg C)
>
> | State | Condition | $h$ (kJ/kg) |
> |---|---|---|
> | 1 | saturated vapor, $-30$ deg C | 232.17 |
> | 2 | isentropic from 1 to 292.9 kPa | 257.22 |
> | 9 | saturated vapor at 292.9 kPa | 250.46 |
> | 7 = 8 | saturated liquid at 292.9 kPa | 51.87 |
> | 5 = 6 | saturated liquid at 40 deg C | 108.27 |
>
> $x=(108.27-51.87)/(250.46-51.87)=0.2840$
>
> $h_3=(1-0.2840)(257.22)+0.2840(250.46)=255.30\ \text{kJ/kg}$
>
> State 4: isentropic from state 3 to 1016.6 kPa, $h_4=281.95$ kJ/kg.
>
> $q_L=(1-x)(h_1-h_8)=0.7160(232.17-51.87)=129.10\ \text{kJ/kg}$
>
> $w_{in}=0.7160(257.22-232.17)+(281.95-255.30)=17.93+26.65=44.58\ \text{kJ/kg}$ (computed from unrounded enthalpies)
>
> $\text{COP}=129.10/44.58=2.896$
>
> Single stage, $-30$ to 40 deg C: $\text{COP}=2.383$ and $T_2=51.6$ deg C.
>
> > [!success] Answer
> > $P_m=293$ kPa; flash fraction 0.284; COP 2.90 against 2.38 for one stage, a gain of 21.5 %; the high-stage discharge is 49.6 deg C against 51.6 deg C.

### 7.3 One compressor, several evaporators

A plant may need cold air at two or more temperatures, say 10 deg C for a cooling coil and $-5$ deg C for a display case. The cheapest scheme uses **one compressor** and **one condenser** with two evaporators at different pressures. A **back-pressure (evaporator-pressure-regulating) valve** at the outlet of the warmer evaporator throttles its vapor down to the pressure of the colder evaporator, and the two vapor streams mix ahead of the compressor *(Cengel Sec. 11-7)*.

![[2.4-10-single-compressor-two-evaporators.png|680]]
*Fig. 11. One compressor serving two evaporators. The vapor leaving evaporator A at its higher pressure is throttled in the back-pressure valve (BPV) to the pressure of B and mixed with B's vapor. Right: the P-h diagram of Example 11 (R-134a). Cengel Sec. 11-7.*

With subscripts A and B and a common condenser exit state 3:

$$\dot m_A=\frac{\dot Q_A}{h_A-h_3}\qquad\dot m_B=\frac{\dot Q_B}{h_B-h_3}$$

The throttling in the back-pressure valve is isenthalpic, so the vapor from A arrives at the pressure $P_B$ with $h=h_A$. The mixed suction state is

$$h_1=\frac{\dot m_Ah_A+\dot m_Bh_B}{\dot m_A+\dot m_B}\qquad\dot W=(\dot m_A+\dot m_B)(h_2-h_1)$$

where state 2 is isentropic from state 1 to the condenser pressure.

> [!tip] Quick fact
> - **The back-pressure valve is the price of the single compressor.** The warmer evaporator's vapor is compressed from the colder evaporator's pressure, so it wastes the pressure difference it could have kept. A separate compressor for each evaporator uses less power, but costs more.
> - The alternative that keeps the saving is a two-stage plant in which the warmer evaporator's vapor enters at the intermediate pressure; see [[Multi-Stage, Cascade, and Absorption Refrigeration]].
> - Each evaporator needs its own expansion valve.

> [!example] Worked Example 11. One compressor, two evaporators (built on Sec. 11-7)
> A plant has evaporator A at 10 deg C carrying 35 kW and evaporator B at $-5$ deg C carrying 70 kW. R-134a condenses at 35 deg C. A back-pressure valve reduces the pressure of the vapor from A to the pressure of B, and one ideal compressor handles the mixture. Find the total flow, the compressor power and the COP, and compare with using one compressor for each evaporator.
>
> **Basis:** ideal cycle, saturated vapor leaving each evaporator, saturated liquid leaving the condenser, CoolProp. $P_A=414.6$ kPa, $P_B=243.3$ kPa, $P_c=887.0$ kPa.
>
> | State | Condition | $h$ (kJ/kg) |
> |---|---|---|
> | 3 | saturated liquid, 35 deg C | 100.86 |
> | A | saturated vapor, 10 deg C (and after the BPV) | 256.17 |
> | B | saturated vapor, $-5$ deg C | 247.51 |
>
> $\dot m_A=35/(256.17-100.86)=0.2254\ \text{kg/s}$; $\dot m_B=70/(247.51-100.86)=0.4773\ \text{kg/s}$; total 0.7027 kg/s
>
> $h_1=(0.2254\times256.17+0.4773\times247.51)/0.7027=250.29\ \text{kJ/kg}$ at 243.3 kPa, $s_1=0.9447$ kJ/kg$\cdot$K
>
> Isentropic to 887.0 kPa: $h_2=277.64$ kJ/kg.
>
> $\dot W=0.7027(277.64-250.29)=19.22\ \text{kW}$; $\text{COP}=105/19.22=5.464$
>
> Separate compressors: A from saturated vapor at 10 deg C, $\dot W_A=3.551$ kW; B from $-5$ deg C, $\dot W_B=12.83$ kW; total 16.38 kW and $\text{COP}=6.409$.
>
> > [!success] Answer
> > Total flow 0.703 kg/s; $\dot W=19.2$ kW; COP 5.46. With separate compressors the power would be 16.4 kW (COP 6.41), so the single-compressor layout uses 17 % more power in exchange for one compressor.

### 7.4 Liquefaction of gases

Gases must be cooled below their critical temperature to be liquefied. Air, nitrogen, oxygen, helium and natural gas are liquefied commercially for transport, storage and rocket propellant. The **Linde-Hampson system** liquefies a gas by compression, cooling and throttling alone *(Cengel Sec. 11-7)*.

![[2.4-11-linde-hampson-liquefaction.png|560]]
*Fig. 12. The Linde-Hampson system. State 1 is the gas at the compressor inlet, 2 the compressed and cooled gas at ambient temperature, 3 the gas after the counterflow heat exchanger, 4 after the valve, f the liquid and g the cold vapor returned to the heat exchanger. Cengel Sec. 11-7.*

Gas at ambient temperature is compressed (states 1 to 2) and cooled to the ambient temperature again, then cooled further in a counterflow heat exchanger by the cold vapor returning from the separator, and expanded in a throttling valve into the two-phase region. The liquid fraction is drawn off and the unliquefied vapor is returned through the heat exchanger. Make-up gas replaces the liquid removed. An energy balance on the heat exchanger, valve and separator, per kilogram of compressed gas, with the liquid fraction $y$ drawn off at enthalpy $h_f$, gives

$$h_2=y\,h_f+(1-y)\,h_1\qquad\Rightarrow\qquad y=\frac{h_1-h_2}{h_1-h_f}$$

where $h_1$ is the gas at low pressure and ambient temperature and $h_2$ the gas at high pressure and the **same** ambient temperature.

> [!important] The yield is positive only if $h_1>h_2$
> For an ideal gas, $h$ depends on temperature only, so $h_1=h_2$ and nothing liquefies. The yield exists because a real gas below its **inversion temperature** has $\partial h/\partial P|_T<0$: enthalpy falls when the pressure rises. A gas with a low inversion temperature (hydrogen, helium) must be pre-cooled below it before the Linde-Hampson system will liquefy any of it. Precooling, and replacing the throttle with an expansion engine (the **Claude cycle**) improve the yield *(Cengel Sec. 11-7)*.

> [!example] Worked Example 12. Linde-Hampson yield (given enthalpies, built on Sec. 11-7)
> A Linde-Hampson plant has $h_1=462.0$ kJ/kg, $h_2=430.0$ kJ/kg and $h_f=29.0$ kJ/kg for its gas. The plant must produce 50 kg/h of liquid. Find the yield and the compressor flow.
>
> **Basis:** ideal heat exchanger, no heat leak; the enthalpies are illustrative given data.
>
> $y=(h_1-h_2)/(h_1-h_f)=(462.0-430.0)/(462.0-29.0)=32.0/433.0=0.0739$
>
> Compressor flow: $\dot m=\dot m_f/y=50/0.0739=676.6\ \text{kg/h}$, of which $676.6-50=626.6$ kg/h returns as cold vapor.
>
> > [!success] Answer
> > Yield 7.4 %; compressor flow 677 kg/h, 627 kg/h of it recirculated.

---

## 8. Gas refrigeration cycles

A refrigeration cycle can also use a gas that never condenses. Running the Brayton cycle backward gives the **ideal gas refrigeration cycle**, used for air-cycle cooling of aircraft cabins and, with regeneration, for reaching very low temperatures *(Cengel Sec. 11-8)*.

![[2.4-12-gas-refrigeration-cycle.png|640]]
*Fig. 13. The reversed Brayton (gas refrigeration) cycle. Air at $T_1$ leaves the cold space, is compressed to $T_2$, cooled to $T_3$ by the surroundings, expanded in a turbine to the low temperature $T_4$ and warmed in the cold space back to $T_1$. Example 13 data: pressure ratio 4, $T_1=-20$ deg C, $T_3=35$ deg C. Cengel Sec. 11-8.*

The four processes are 1-2 isentropic compression, 2-3 constant-pressure heat rejection to the surroundings, 3-4 isentropic expansion in a turbine, 4-1 constant-pressure heat absorption from the refrigerated space. For an ideal gas with constant specific heats

$$q_L=c_p(T_1-T_4)\qquad w_{net,in}=c_p(T_2-T_1)-c_p(T_3-T_4)$$

so that the turbine work offsets part of the compressor work, and with $T_2/T_1=T_3/T_4=r^{(k-1)/k}$ ($r$ the pressure ratio),

$$\text{COP}_R=\frac{q_L}{w_{net,in}}=\frac{1}{r^{(k-1)/k}-1}$$

> [!tip] Quick fact
> - **The COP of the ideal gas refrigeration cycle falls as the pressure ratio rises**, the opposite of what the Brayton thermal efficiency does as the ratio rises. A small pressure ratio gives a high COP but a small temperature drop and little cooling per kilogram.
> - The cycle is far less efficient than a vapor-compression cycle between the same limits, because the heat transfers are at changing temperature, away from the Carnot isotherms. For a pressure ratio of 5, air gives $\text{COP}=1.71$, while an ideal R-134a vapor-compression cycle between $-5$ and 21 deg C gives about 9.1 (CoolProp).
> - It needs **no phase change**, so it can use air (cheap, safe, free to vent) and a compact turbine-compressor set. Aircraft cooling is the standard application.
> - A turbine is essential: replacing it with a valve (throttling an ideal gas does not cool it) makes the cycle useless.
> - Component irreversibilities hit this cycle hard, because the turbine and compressor works are both large compared with the net work *(Cengel Sec. 11-8)*.

> [!example] Worked Example 13. Ideal and actual gas refrigeration (built on Sec. 11-8)
> A gas refrigeration cycle uses air at a pressure ratio of 4. Air enters the compressor at $-20$ deg C and leaves the heat exchanger at 35 deg C. Find the temperatures, the heat removed, the net work and the COP of the ideal cycle. Then find the COP when the compressor isentropic efficiency is 0.85 and the turbine isentropic efficiency is 0.90.
>
> **Basis:** air, $c_p=1.005$ kJ/kg$\cdot$K, $k=1.4$; $r^{(k-1)/k}=4^{0.2857}=1.486$. $T_1=253.15$ K, $T_3=308.15$ K.
>
> $T_2=T_1\,r^{(k-1)/k}=253.15\times1.486=376.2\ \text{K}\ (103.0\ ^\circ\text{C})$
>
> $T_4=T_3/r^{(k-1)/k}=308.15/1.486=207.4\ \text{K}\ (-65.8\ ^\circ\text{C})$
>
> $q_L=c_p(T_1-T_4)=1.005(253.15-207.37)=46.01\ \text{kJ/kg}$
>
> $w_c=c_p(T_2-T_1)=1.005(376.18-253.15)=123.64\ \text{kJ/kg}$; $w_t=c_p(T_3-T_4)=1.005(308.15-207.37)=101.28\ \text{kJ/kg}$
>
> $w_{net,in}=123.64-101.28=22.36\ \text{kJ/kg}$; $\text{COP}_R=46.01/22.36=2.058$, which equals $1/(1.486-1)=2.058$.
>
> **With component efficiencies:**
>
> $T_{2a}=T_1+(T_2-T_1)/\eta_C=253.15+(376.18-253.15)/0.85=397.9\ \text{K}$
>
> $T_{4a}=T_3-\eta_T(T_3-T_4)=308.15-0.90(308.15-207.37)=217.4\ \text{K}\ (-55.7\ ^\circ\text{C})$
>
> $q_L=1.005(253.15-217.45)=35.9\ \text{kJ/kg}$; $w_{net}=1.005[(397.89-253.15)-(308.15-217.45)]=54.3\ \text{kJ/kg}$; $\text{COP}=0.661$
>
> > [!success] Answer
> > Ideal: $T_2=103.0$ deg C, $T_4=-65.8$ deg C, $q_L=46.0$ kJ/kg, $w_{net}=22.4$ kJ/kg, COP 2.06. Actual: $T_{4a}=-55.7$ deg C and COP 0.66, so the irreversibilities remove two thirds of the COP.

### 8.1 Gas refrigeration with regeneration

To reach lower temperatures a **regenerative heat exchanger** is added. The gas leaving the heat exchanger (state 3) is cooled further, to $T_4$, by the cold gas coming back from the refrigerated space, and then expands in the turbine to a much lower temperature $T_5$. The cold gas leaves the cold space at $T_6$ and is warmed by the stream 3-4 to $T_1$ before it is compressed *(Cengel Sec. 11-8)*.

![[2.4-13-regenerative-gas-refrigeration.png|680]]
*Fig. 14. Gas refrigeration with regeneration, as a flow chain and on the T-s plane for Example 14. The purple lines mark the two sides of the regenerator. Cengel Sec. 11-8.*

The energy balance on the regenerator (equal flow rates and constant $c_p$) is $h_3-h_4=h_1-h_6$, that is,

$$T_3-T_4=T_1-T_6$$

and the cooling and work per kilogram are

$$q_L=c_p(T_6-T_5)\qquad w_{net,in}=c_p(T_2-T_1)-c_p(T_4-T_5)\qquad\text{COP}_R=\frac{q_L}{w_{net,in}}$$

where the turbine now expands from $T_4$ (not $T_3$) to $T_5$ and the compressor draws in the regenerated stream at $T_1$.

> [!tip] Quick fact
> - **Regeneration does not raise the COP; it lowers the lowest temperature that can be reached.** The compressor and turbine operate between the same pressures, but the turbine inlet is colder, so the turbine exit is much colder.
> - The cost is a larger compressor work, because the compressor inlet is warmer ($T_1>T_6$).
> - Regenerative gas cycles are used for cryogenic cooling and in the liquefaction of air *(Cengel Sec. 11-8)*.
> - The Stirling-type cryocooler is a gas refrigeration cycle that uses regeneration inside the machine.

> [!example] Worked Example 14. Gas refrigeration with a regenerator (built on Sec. 11-8)
> The refrigerated space is at $-20$ deg C, so air leaves it at $T_6=-20$ deg C. The gas leaves the heat rejection at $T_3=35$ deg C, is cooled in the regenerator to $T_4=-5$ deg C, then expands in an isentropic turbine. The pressure ratio is 5. Find the compressor inlet temperature, the lowest temperature, the heat removed, the net work and the COP, and compare with the cycle of the same pressure ratio without a regenerator.
>
> **Basis:** air, $c_p=1.005$ kJ/kg$\cdot$K, $k=1.4$, $5^{0.2857}=1.5838$, equal flow in both sides of the regenerator, isentropic compressor and turbine. $T_6=253.15$ K, $T_3=308.15$ K, $T_4=268.15$ K.
>
> Regenerator balance: $T_1=T_6+(T_3-T_4)=253.15+40=293.15\ \text{K}\ (20.0\ ^\circ\text{C})$
>
> $T_2=T_1\times1.5838=464.3\ \text{K}\ (191.1\ ^\circ\text{C})$; $T_5=T_4/1.5838=169.3\ \text{K}\ (-103.8\ ^\circ\text{C})$
>
> $q_L=c_p(T_6-T_5)=1.005(253.15-169.31)=84.26\ \text{kJ/kg}$
>
> $w_c=1.005(464.30-293.15)=172.00\ \text{kJ/kg}$; $w_t=1.005(268.15-169.31)=99.34\ \text{kJ/kg}$; $w_{net}=72.66\ \text{kJ/kg}$
>
> $\text{COP}_R=84.26/72.66=1.160$
>
> Without the regenerator (same pressure ratio, $T_1=253.15$ K, $T_3=308.15$ K): $T_4=308.15/1.5838=194.6\ \text{K}\ (-78.6\ ^\circ\text{C})$ and $\text{COP}=1/(1.5838-1)=1.713$.
>
> > [!success] Answer
> > Compressor inlet 20.0 deg C; lowest temperature $-103.8$ deg C against $-78.6$ deg C without regeneration; $q_L=84.3$ kJ/kg, $w_{net}=72.7$ kJ/kg, COP 1.16 against 1.71. Regeneration buys 25 K of extra cooling for a one-third lower COP.

---

## 9. Absorption refrigeration

Absorption refrigeration replaces the **work** of compression by **heat**. It is economical when a cheap heat source (waste heat, process steam, geothermal or solar heat) is available *(Cengel Sec. 11-9)*. The refrigerant is absorbed in a liquid and the solution is pumped, instead of the vapor being compressed. Pumping a liquid takes very little work, so the work input is negligible next to the heat input.

![[2.4-14-absorption-system.png|560]]
*Fig. 15. The absorption refrigeration system. The condenser, expansion valve and evaporator are those of the vapor-compression cycle. The compressor is replaced by the absorber, the pump, the generator and the heat exchanger. Cengel Sec. 11-9.*

The sequence, following the refrigerant:

1. **Evaporator.** Liquid refrigerant evaporates at the low pressure and absorbs $Q_L$.
2. **Absorber.** The vapor is absorbed by a weak (refrigerant-poor) liquid solution at the low pressure. Absorption releases heat, which cooling water carries off ($Q_{abs}$).
3. **Pump.** The strong (refrigerant-rich) solution is pumped to the high pressure, through a heat exchanger that preheats it with the weak solution going back.
4. **Generator.** Heat $Q_{gen}$ from the source at $T_s$ drives the refrigerant out of the solution as high-pressure vapor.
5. **Condenser and expansion valve.** The vapor condenses, rejects $Q_H$, and is throttled back to the evaporator pressure. The weak solution returns to the absorber through a pressure-reducing valve.

> [!info] Working pairs
> **Ammonia-water**: ammonia is the refrigerant, water the absorbent. It reaches below 0 deg C, so it serves refrigeration. Water vapor boils off with the ammonia in the generator, so a **rectifier** (and sometimes an analyzer) removes the water before the vapor reaches the condenser. **Lithium bromide-water**: water is the refrigerant and LiBr the absorbent; the evaporator stays above 0 deg C, so it serves air conditioning and chilled water.
>
> *(Cengel Sec. 11-9)*

> [!tip] Quick fact
> - **COP of an actual absorption system is below 1** for the single-effect cycle (typically about 0.5 to 0.7); multi-effect designs exceed 1.
> - The **absorber is cooled** and the **generator is heated**: the absorber and the condenser reject heat, the generator is the only large heat input.
> - The pump is the only moving part with significant power, and its work is a small fraction of the heat input.
> - The **regenerator** (solution heat exchanger) recovers heat between the strong and the weak solutions.

### 9.1 COP of a reversible absorption system

An absorption system exchanges heat with **three** reservoirs: the heat source at $T_s$ (heat $Q_{gen}$ in), the refrigerated space at $T_L$ (heat $Q_L$ in) and the surroundings at $T_0$ (heat $Q_H+Q_{abs}$ out). Its actual COP is

$$\text{COP}_{abs}=\frac{Q_L}{Q_{gen}+W_{pump}}\approx\frac{Q_L}{Q_{gen}}$$

For a **reversible** system, the entropy balance gives the maximum. A reversible heat engine between $T_s$ and $T_0$ drives a reversible refrigerator between $T_L$ and $T_0$ *(Cengel Sec. 11-9)*:

$$\text{COP}_{abs,rev}=\left(1-\frac{T_0}{T_s}\right)\left(\frac{T_L}{T_0-T_L}\right)=\eta_{Carnot}\times\text{COP}_{R,Carnot}$$

> [!example] Worked Example 15. Maximum absorption COP (built on Sec. 11-9)
> An absorption refrigerator is driven by a heat source at 120 deg C, rejects heat to surroundings at 30 deg C and cools a space at $-5$ deg C. Find the maximum COP, the minimum heat input for 100 kW of cooling, and the heat input when the actual COP is 0.7.
>
> **Basis:** $T_s=393.15$ K, $T_0=303.15$ K, $T_L=268.15$ K.
>
> $\eta_{Carnot}=1-303.15/393.15=0.2289$
>
> $\text{COP}_{R,Carnot}=268.15/(303.15-268.15)=268.15/35=7.661$
>
> $\text{COP}_{abs,rev}=0.2289\times7.661=1.754$
>
> Minimum heat input: $Q_{gen}=100/1.754=57.0\ \text{kW}$
>
> With $\text{COP}_{abs}=0.7$: $Q_{gen}=100/0.7=142.9\ \text{kW}$, and the actual machine reaches $0.7/1.754=40\ \%$ of the limit.
>
> > [!success] Answer
> > $\text{COP}_{max}=1.75$; at least 57.0 kW of heat for 100 kW of cooling; 142.9 kW for a machine with COP 0.7.

### 9.2 Thermoelectric refrigeration (brief)

A **thermoelectric refrigerator** passes a direct current through a junction of two dissimilar semiconductors. The Peltier effect moves heat from one junction to the other, so no refrigerant or moving part is needed. COPs are well below those of vapor-compression systems, so it is used for small, specialized cooling such as electronics and portable boxes *(Cengel Sec. 11-10)*.

---

## 10. Philippine board conventions for this lesson

The board treats refrigeration problems mostly as arithmetic on printed enthalpies, with a few definitions that must be remembered.

![[2.4-16-cop-eer-power-per-ton.png|520]]
*Fig. 16. Input power per ton (kW and hp) and EER as functions of COP, from the conversion factors of Section 1.2. Cengel Sec. 11-1 for EER; the power-per-ton forms are board usage.*

> [!note] Where the board departs from the textbook
> | Item | Textbook (Cengel) | Board usage | Rule |
> |---|---|---|---|
> | Ton of refrigeration | 211 kJ/min = 3.517 kW | 3.516 kW, 3.5167 kW or 3.5169 kW | Use the number the problem gives; the answers agree to better than 0.1 % |
> | Horsepower per ton | $3.517/(0.7457\,\text{COP})=4.716/\text{COP}$ | $4.715/\text{COP}$ or $4.713/\text{COP}$ with 0.746 kW/hp | Same difference, 0.05 % |
> | Properties | Tables A-11 to A-13 (R-134a) | Printed in the problem, or from the board's own R-12, R-22 or ammonia tables | Use the problem's enthalpies, never the book's |
> | EER | Btu/h per W, EER = 3.412 COP | Same | Check the unit: some problems give EER in kW/kW, which is the COP |
> | Heat pump quantity | COP, or "performance factor" | PF is the same as $\text{COP}_{HP}$ | $\text{COP}_{HP}=\text{COP}_R+1$ only for an ideal cycle between fixed states |
> | Refrigerants | R-134a, R-22 | R-12, R-22 and R-717 common in older problem sets; R-12 is obsolete | The physics is the same; use the printed enthalpies |
>
> The conflict is only one of rounding and of which refrigerants the problem sets still use, so the physics in Sections 1 to 9 is not in doubt.

**Board problem formats.** A typical item gives the evaporator and condenser temperatures or pressures, a capacity in TR or kW, and a list of enthalpies, then asks for one of the following: refrigerant flow; compressor power in kW or hp; COP; heat rejected; condenser water flow; or volume flow at the compressor inlet. Multi-part problems ask for the same system in two units (kW and hp, TR and kW). These are collected in the Solving Guide.

**Where the practical problems live.** Piston displacement, clearance volumetric efficiency, chilled-water and condenser-water balances, subcooling and superheating in the field, product loads, ice plants and cold storage are in [[Vapor Compression Refrigeration]]. Multi-stage, cascade, air-cycle, steam-jet and absorption plants are in [[Multi-Stage, Cascade, and Absorption Refrigeration]]. Room cooling loads and psychrometric processes are in [[P2A.5 Non-Reacting Gas Mixtures and Psychrometrics]] and [[Psychrometrics and Air Conditioning Processes]].

---

## 11. Self-checks

> [!question]- 1. A manufacturer claims a refrigerator that removes 5 kW from a $-10$ deg C space while rejecting heat at 40 deg C using only 0.5 kW of power. Is it possible?
> > [!success]- Answer
> > The Carnot limit is $263.15/50=5.26$. The claimed COP is $5/0.5=10$, which is above the limit, so it violates the second law. The minimum power is $5/5.26=0.95$ kW.

> [!question]- 2. Why is the ideal vapor-compression cycle drawn with a throttling valve and not a turbine, even though a turbine would give more cooling and recover work?
> > [!success]- Answer
> > The expansion would be of liquid into a two-phase mixture, and the small work available ($h_3-h_4$ is small) would not pay for the cost and maintenance of a turbine handling wet vapor. The price is the isenthalpic flash, which loses refrigerating effect $x_4h_{fg}$ and generates entropy.

> [!question]- 3. In Example 5 the compressor discharge is 46.3 deg C but the condensing temperature is 40 deg C. Why is the refrigerant at 46.3 deg C when it enters the condenser?
> > [!success]- Answer
> > State 2 is a superheated vapor: compression of a saturated vapor to a higher pressure raises the temperature above the new saturation temperature. The condenser first removes this superheat (a sensible-heat stage), then condenses at the constant 40 deg C.

> [!question]- 4. A technician reduces the evaporator temperature of a unit from $-10$ to $-20$ deg C without changing the condenser. What happens to the refrigerating effect, the compressor work, the COP and the suction volume flow?
> > [!success]- Answer
> > The refrigerating effect falls (more flash at the valve, less latent heat available), the compressor work per kg rises (higher pressure ratio), so the COP drops (from 4.03 to 3.06 for the ideal R-134a cycle at 40 deg C condensing). The suction specific volume rises, so the volume flow per ton rises and the compressor must be larger.

> [!question]- 5. Is subcooling the liquid ahead of the expansion valve useful? What about superheating the vapor at the evaporator exit?
> > [!success]- Answer
> > Subcooling lowers $h_3=h_4$ and raises $h_1-h_4$ with no extra compressor work, so it increases COP and capacity. Superheating the suction vapor raises the specific volume and the compressor work, and its main role is to protect the compressor from liquid; it raises the refrigerating effect only if the superheat happens inside the refrigerated space.

> [!question]- 6. In a cascade system, can the condensing temperature of the lower loop equal the evaporating temperature of the upper loop?
> > [!success]- Answer
> > No. Heat flows only down a temperature gradient, so the lower loop must condense **above** the upper loop's evaporating temperature, with a driving difference of about 5 to 10 K. The larger the difference, the smaller the heat exchanger and the larger the work, so it is an economic choice. In Example 9 the gap is 10 K.

> [!question]- 7. Why does a heat pump that heats a house from outdoor air at $-5$ deg C have a lower COP than one that draws from well water at 10 deg C, even if both heat to 21 deg C?
> > [!success]- Answer
> > The lift $T_H-T_L$ is larger for the air source, which raises the compressor work for the same heat delivered. The Carnot limit alone is $294.15/26=11.3$ for the air source against $294.15/11=26.7$ for the well water.

> [!question]- 8. An ideal-gas refrigeration cycle is changed from a pressure ratio of 4 to 8. What happens to the COP and to the lowest temperature?
> > [!success]- Answer
> > The COP falls, since $\text{COP}=1/(r^{0.2857}-1)$ is 2.06 at $r=4$ and 1.23 at $r=8$ ($8^{0.2857}=1.811$, so $1/0.811=1.23$). The turbine exit temperature $T_4=T_3/r^{0.2857}$ falls (from 207 K to 170 K for $T_3=308.15$ K), so the cooling reaches lower temperatures.

> [!question]- 9. An absorption refrigerator is heated at 150 deg C. A designer proposes to raise the generator temperature to 180 deg C to raise the COP. Does the maximum COP rise?
> > [!success]- Answer
> > Yes. $\eta_{Carnot}=1-T_0/T_s$ rises with $T_s$, so the limit rises. The real COP does not necessarily rise, because the working pair has temperature limits (LiBr crystallizes and ammonia-water solutions have their own limits) and the generator is never reversible.

> [!question]- 10. R-717 has a normal boiling point of $-33.3$ deg C and R-134a $-26.1$ deg C. Which can run an evaporator at $-30$ deg C above atmospheric pressure?
> > [!success]- Answer
> > Ammonia can and R-134a cannot. The saturation pressure of R-134a at $-30$ deg C is 84 kPa, below 101.3 kPa, so air would leak into the evaporator; ammonia at $-30$ deg C is at about 119 kPa, slightly above atmospheric. This is the low-normal-boiling-point requirement in the selection table.


## Board-Exam Solving Guide (Under 3 Minutes)

Every refrigeration item reduces to the same few lines: **find the three enthalpies ($h_1$, $h_2$, $h_3=h_4$), the refrigerating effect, the work, then convert units**. Check the units of the capacity first, since the item may give tons, kW, Btu/h or kcal/h.

**Pattern 1. Carnot COP and the limit on performance**

- **Spot it:** "reversed Carnot", "Carnot refrigerator", "maximum COP", "COP is three-quarters of Carnot", temperatures given, no enthalpies.
- **3-Minute Steps:**
  1. Convert both temperatures to kelvin.
  2. $\text{COP}_R=T_L/(T_H-T_L)$; $\text{COP}_{HP}=T_H/(T_H-T_L)=\text{COP}_R+1$.
  3. Power $=\dot Q_L/\text{COP}$; heat rejected $=\dot Q_L+\dot W$.
  4. If the item gives "actual COP is $f$ times Carnot", multiply by $f$ before finding the power.
- **Traps & conventions:** deg C instead of K; $T_L$ and $T_H$ swapped; capacity in tons (multiply by 3.517 for kW); "same engine run as a heat pump" has COP one greater than as a refrigerator.
- **Sanity check:** a real COP never exceeds the Carnot value; $\text{COP}_{Carnot}\approx$ 5 at $-10/40$ deg C and rises sharply as the lift falls.

**Pattern 2. Capacity (TR) and COP to power, heat rejected and condenser water**

- **Spot it:** "$n$ tons of refrigeration", "COP = ...", "compressor motor efficiency", "heat rejected", "kg/s of cooling water".
- **3-Minute Steps:**
  1. $\dot Q_L=n\times3.517$ kW.
  2. $\dot W_{comp}=\dot Q_L/\text{COP}$; electrical input $=\dot W_{comp}/(\eta_c\eta_m)$ if efficiencies are given.
  3. $\dot Q_H=\dot Q_L+\dot W_{comp}$ (use the compressor's work to the refrigerant, not the motor input, unless the item says the compressor loses heat to the surroundings).
  4. Condenser water: $\dot m_w=\dot Q_H/(c_p\Delta T)$ with $c_p=4.187$ kJ/kg$\cdot$K.
- **Traps & conventions:** the item may state "35 % of the power supplied is lost as heat"; then the refrigerant receives only 65 % of it. The COP may be defined on the motor input or the compressor work, so read which.
- **Sanity check:** the condenser heat is 1.2 to 1.3 times the capacity for a COP between 3 and 5.

**Pattern 3. Ideal cycle from given enthalpies**

- **Spot it:** "enthalpy at condenser inlet", "enthalpy of saturated liquid leaving the condenser", an R-12, R-22, ammonia or R-134a cycle with listed $h$ values, capacity in kW or TR.
- **3-Minute Steps:**
  1. Identify $h_1$ (evaporator exit), $h_2$ (compressor exit, "condenser entrance"), $h_3$ (condenser exit); set $h_4=h_3$.
  2. $q_L=h_1-h_4$; $\dot m=\dot Q_L/q_L$.
  3. $\dot W=\dot m(h_2-h_1)$; $\text{COP}=q_L/(h_2-h_1)$.
  4. $\dot Q_H=\dot m(h_2-h_3)$; volume flow $\dot m v_1$ if $v_1$ is given.
  5. Power in hp: divide kW by 0.746; hp/TR $=4.715/\text{COP}$.
- **Traps & conventions:** the enthalpy "of the condenser entrance" is state 2, "of the condenser exit" is state 3; with subcooling or superheat use the stated temperatures for $h_3$ and $h_1$; do not use the book's tables when the item prints enthalpies.
- **Sanity check:** $h_2-h_1$ is about 20 to 40 kJ/kg and $h_1-h_4$ about 100 to 200 kJ/kg for halocarbons near ambient conditions; ammonia has a refrigerating effect near 1,000 kJ/kg.

**Pattern 4. COP, EER, kW per ton and hp per ton conversions**

- **Spot it:** "EER = 12.6", "kW per ton", "hp per ton", "tons of refrigeration to Btu/hr", "energy efficiency ratio".
- **3-Minute Steps:**
  1. $\text{COP}=\text{EER}/3.412$; $\text{EER}=3.412\,\text{COP}$.
  2. $\text{kW/TR}=3.517/\text{COP}$; $\text{hp/TR}=4.715/\text{COP}$.
  3. Heat rejected per ton $=3.517(1+1/\text{COP})$ kW.
  4. $1\ \text{TR}=12{,}000$ Btu/h $=200$ Btu/min $=211$ kJ/min $=3.517$ kW.
- **Traps & conventions:** 3.516 or 3.517 kW per TR depending on the key; "EER" has units of Btu/h per W, while the COP is dimensionless; Btu/hr to kJ/min is $\times1.0551/60$.
- **Sanity check:** an EER of 10 to 12 corresponds to a COP of 2.9 to 3.5, about 1.0 to 1.2 kW per ton.

**Pattern 5. Heat pumps, performance factor and heating cost**

- **Spot it:** "heat pump", "performance factor", "heating a house", "compared with electric resistance heating", "money saved".
- **3-Minute Steps:**
  1. $\dot W=\dot Q_H/\text{COP}_{HP}$; $\dot Q_L=\dot Q_H-\dot W$.
  2. Energy ratio against resistance heating $=1/\text{COP}_{HP}$.
  3. Cost $=$ kWh of electricity $\times$ price; convert kJ to kWh by dividing by 3600.
  4. For an ideal cycle between fixed states, $\text{COP}_{HP}=\text{COP}_R+1$.
- **Traps & conventions:** a month's energy is the heat divided by COP; the heat to the house is $Q_H$, not $Q_L$; PF means COP of the heating mode.
- **Sanity check:** a COP of 3 delivers three units of heat per unit of electricity; the saving is two thirds.

**Pattern 6. Two evaporators, cascade and flash-chamber cycles**

- **Spot it:** "one compressor serves two evaporators", "back pressure valve", "cascade", "flash chamber", "intermediate pressure", "two-stage".
- **3-Minute Steps:**
  1. Find $\dot m$ for each evaporator from its own load, $\dot m_i=\dot Q_i/(h_{exit}-h_{liquid})$.
  2. Back-pressure valve: throttling is at constant $h$; the mixed suction enthalpy is the mass-weighted average.
  3. Cascade: $\dot m_H(h_1-h_4)=\dot m_L(h_6-h_7)$; add the two compressor works.
  4. Flash chamber: $x=(h_6-h_7)/(h_9-h_7)$; $h_3=(1-x)h_2+xh_9$; $w=(1-x)(h_2-h_1)+(h_4-h_3)$.
  5. $P_m=\sqrt{P_eP_c}$ if no intermediate pressure is given.
- **Traps & conventions:** the lower loop of a cascade condenses above the upper loop's evaporating temperature; the flash chamber passes only the liquid fraction on to the evaporator; the single-compressor layout uses more power than two compressors.
- **Sanity check:** the multi-stage COP exceeds the single-stage COP for the same temperature limits; the pressure ratio of each stage is smaller than the overall ratio.

**Pattern 7. Air (gas) refrigeration cycles**

- **Spot it:** "air refrigeration", "reversed Brayton", "turbine and compressor", "pressure ratio", "regenerator", "Bell-Coleman".
- **3-Minute Steps:**
  1. $T_2=T_1r^{(k-1)/k}$ and $T_4=T_3/r^{(k-1)/k}$ with $(k-1)/k=0.2857$ for air.
  2. $q_L=c_p(T_1-T_4)$; $w_{net}=c_p(T_2-T_1)-c_p(T_3-T_4)$.
  3. $\text{COP}=1/(r^{0.2857}-1)$ for the ideal cycle.
  4. With regeneration: $T_3-T_4=T_1-T_6$, then $q_L=c_p(T_6-T_5)$.
- **Traps & conventions:** all temperatures in kelvin; the board often prints $-5$ deg C or 268 K as $T_1$; with component efficiencies use $T_{2a}=T_1+(T_2-T_1)/\eta_C$ and $T_{4a}=T_3-\eta_T(T_3-T_4)$.
- **Sanity check:** the COP is below the vapor-compression COP for the same limits; an increase in the pressure ratio lowers the COP.

**Pattern 8. Absorption systems and refrigerant theory**

- **Spot it:** "absorption", "generator", "heat source at ...", "maximum COP of an absorption system", "R-number", "ozone depletion", "critical temperature".
- **3-Minute Steps:**
  1. $\text{COP}_{max}=(1-T_0/T_s)\,T_L/(T_0-T_L)$ in kelvin; heat input $=\dot Q_L/\text{COP}$.
  2. Refrigerant number: $(m-1)(n+1)(p)$ for $\text{C}_m\text{H}_n\text{F}_p$; inorganic $=700+M$.
  3. Theory items: ammonia-water has the rectifier, LiBr-water has water as the refrigerant.
- **Traps & conventions:** actual absorption COP is below 1; the absorber (not the evaporator) is cooled by water; the pump work is neglected.
- **Sanity check:** $\text{COP}_{abs,rev}$ is the product of a Carnot engine efficiency and a Carnot refrigerator COP.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| First law, any cycle | $Q_H=Q_L+W_{net,in}$ |
| Refrigerator COP | $\text{COP}_R=Q_L/W_{net,in}=1/(Q_H/Q_L-1)$ |
| Heat pump COP | $\text{COP}_{HP}=Q_H/W_{net,in}=1/(1-Q_L/Q_H)=\text{COP}_R+1$ |
| Reversed Carnot | $\text{COP}_R=T_L/(T_H-T_L)$; $\text{COP}_{HP}=T_H/(T_H-T_L)$ (kelvin) |
| Ton of refrigeration | 1 TR = 12,000 Btu/h = 200 Btu/min = 211 kJ/min = 3.517 kW |
| EER | $\text{EER}=3.412\,\text{COP}$ (Btu/h per W) |
| Power per ton | $\text{kW/TR}=3.517/\text{COP}$; $\text{hp/TR}=4.715/\text{COP}$ |
| Refrigerating effect (ideal) | $q_L=h_1-h_4=h_1-h_3$ |
| Compressor work (ideal) | $w=h_2-h_1$ |
| Condenser heat (ideal) | $q_H=h_2-h_3$ |
| Throttling | $h_4=h_3$ |
| Ideal cycle COP | $\text{COP}_R=(h_1-h_4)/(h_2-h_1)$; $\text{COP}_{HP}=(h_2-h_3)/(h_2-h_1)$ |
| Flow and power | $\dot m=\dot Q_L/(h_1-h_4)$; $\dot W=\dot m(h_2-h_1)$; $\dot Q_H=\dot Q_L+\dot W$ |
| Compressor inlet volume flow | $\dot V_1=\dot mv_1$ |
| Compressor efficiency | $\eta_C=(h_{2s}-h_1)/(h_2-h_1)$ |
| Second-law efficiency | $\eta_{II}=\text{COP}/\text{COP}_{rev}$ |
| Cascade coupling | $\dot m_H(h_1-h_4)=\dot m_L(h_6-h_7)$ |
| Flash chamber | $x=(h_6-h_7)/(h_9-h_7)$; $h_3=(1-x)h_2+xh_9$; $w=(1-x)(h_2-h_1)+(h_4-h_3)$; $q_L=(1-x)(h_1-h_8)$ |
| Intermediate pressure | $P_m\approx\sqrt{P_eP_c}$ |
| One compressor, two evaporators | $h_1=(\dot m_Ah_A+\dot m_Bh_B)/(\dot m_A+\dot m_B)$ |
| Linde-Hampson yield | $y=(h_1-h_2)/(h_1-h_f)$ |
| Gas refrigeration (ideal) | $T_2=T_1r^{(k-1)/k}$; $T_4=T_3/r^{(k-1)/k}$; $\text{COP}_R=1/(r^{(k-1)/k}-1)$ |
| Gas refrigeration with regenerator | $T_3-T_4=T_1-T_6$; $q_L=c_p(T_6-T_5)$ |
| Absorption COP (actual) | $\text{COP}_{abs}=Q_L/(Q_{gen}+W_{pump})$ |
| Absorption COP (reversible) | $\text{COP}_{abs,rev}=(1-T_0/T_s)\,T_L/(T_0-T_L)$ |
| R-number | $R\text{-}(m-1)(n+1)(p)$; inorganic $R\text{-}7MM$ with $M$ the molar mass |

Symbols: $h$ specific enthalpy (kJ/kg); $\dot m$ mass flow (kg/s); $\dot Q_L$ capacity (kW); $\dot W$ compressor power (kW); $x$ quality or flash fraction; $r$ pressure ratio; $T_s$, $T_0$, $T_L$ absolute temperatures of the heat source, surroundings and cold space (K).

## Appendix B. Board traps

1. **Kelvin in COP.** $T_L/(T_H-T_L)$ in deg C gives a wrong COP, often greater than 20.
2. **COP is not efficiency.** COP can exceed 1; a heat pump's COP is always above 1.
3. **$\text{COP}_{HP}=\text{COP}_R+1$** holds for one cycle at fixed states; a quoted refrigerator COP at $-10$ deg C cannot be turned into a heat pump COP at a different source temperature this way.
4. **State 2 against state 3.** "Condenser entrance" is the compressor exit, state 2; "condenser exit" is state 3. A swap changes both the effect and the work.
5. **$h_4=h_3$.** Throttling is isenthalpic. Using $h_4=h_f$ at the evaporator temperature overstates the refrigerating effect.
6. **Capacity units.** 1 TR is 3.517 kW (or 3.516), not 3.5 kW or 3.6 kW; a ton of refrigeration is not a ton of mass.
7. **hp and kW.** The board uses 0.746 kW/hp; with 4.715/COP the answers agree to 0.05 %.
8. **EER is not COP.** EER carries Btu/h per W; $\text{COP}=\text{EER}/3.412$.
9. **Superheat and subcooling** are stated relative to saturation at the cycle pressures; the enthalpy follows from the stated temperature and the pressure.
10. **Motor and compressor.** The refrigerant receives the compressor work, not the motor input; heat rejected is $\dot Q_L+\dot W_{compressor}$.
11. **Cascade coupling.** The lower loop condenses above the upper loop evaporator temperature; the mass flows differ, and the upper loop flow is the larger.
12. **Flash chamber.** The flow through the evaporator is $(1-x)$ per kilogram through the condenser; forgetting it overstates the capacity.
13. **Back-pressure valve** is a throttle (isenthalpic); the vapor is not compressed in it.
14. **Gas refrigeration COP falls as the pressure ratio rises**; the regenerator lowers the final temperature, not the work.
15. **Absorption COP** uses the heat input, not the pump work; $\text{COP}_{abs,rev}$ has three temperatures. The generator is the heated vessel, the absorber the cooled one.

## Appendix C. Source index

**Cengel and Boles, *Thermodynamics: An Engineering Approach*, 8th edition, Chapter 11 (Refrigeration Cycles).** Section start pages, from the book's table of contents: 11-1 Refrigerators and heat pumps p. 608; 11-2 Reversed Carnot cycle p. 609; 11-3 Ideal vapor-compression cycle p. 610; 11-4 Actual vapor-compression cycle p. 613; 11-5 Second-law analysis p. 615; 11-6 Selecting the right refrigerant p. 620; 11-7 Heat pump systems p. 622; 11-8 Innovative systems p. 623 (cascade p. 624, multistage p. 626, multipurpose single-compressor p. 628, liquefaction of gases p. 629); 11-9 Gas refrigeration cycles p. 630; 11-10 Absorption refrigeration p. 633. The chapter body was not read in the cloud, so the worked examples here are original numbers built on the book's relations, not the book's own examples.

| Section | Content | Pack section |
|---|---|---|
| 11-1 | Refrigerators and heat pumps; COP; EER; ton of refrigeration | 1 |
| 11-2 | The reversed Carnot cycle | 2 |
| 11-3 | The ideal vapor-compression refrigeration cycle | 3 |
| 11-4 | Actual vapor-compression refrigeration cycle | 4 |
| 11-5 | Selecting the right refrigerant; ODP and GWP | 5 |
| 11-6 | Heat pump systems | 6 |
| 11-7 | Innovative vapor-compression refrigeration systems: cascade, multistage with flash chamber, multipurpose single compressor, liquefaction of gases | 7 |
| 11-8 | Gas refrigeration cycles, with regeneration | 8 |
| 11-9 | Absorption refrigeration systems | 9 |
| 11-10 | Thermoelectric power generation and refrigeration (brief) | 9.2 |
| Summary and problems | | not used |

**Other sources.** Refrigerant properties were computed with CoolProp 8.1 (R-134a, ammonia, CO$_2$ and the other refrigerants in the Section 5 table); they differ from Cengel's Tables A-11 to A-13 in the third or fourth digit. The R-number scheme, ODP, GWP and ASHRAE safety classes are standard references and are restated from the textbook's coverage, with GWP values flagged in the footnote. Board practice (units, conventions) is described in Section 10 and in the two linked refrigeration packs. The packs [[Vapor Compression Refrigeration]] and [[Multi-Stage, Cascade, and Absorption Refrigeration]] hold the board problem sets from ALCO and Capote and Mandawe; this pack does not reproduce them.

[^coolprop]: R-134a values in this pack were computed with CoolProp 8.1 using the ASHRAE reference state (zero enthalpy and entropy for saturated liquid at $-40$ deg C). Cengel's Table A-11 gives, for example, a saturation pressure at $-10$ deg C of 200.74 kPa; CoolProp gives 200.60 kPa. Differences of this size, 0.1 % in pressure and a few tenths of a kJ/kg in enthalpy, change the final answers in the third digit. A worked example copied from the textbook with its tables will therefore differ slightly from the values here, and the textbook tables prevail for any problem that cites them. *(Cengel Tables A-11 to A-13)*

[^tr]: The ton of refrigeration is 12,000 Btu/h. In SI it is 3.5169 kW (12,000 Btu/h $\times$ 1.055056 kJ/Btu $\div$ 3600 s/h), which Cengel gives as 211 kJ/min (3.517 kW); Philippine board keys also use 3.516 kW and 3.5167 kW. The spread is 0.03 %. *(Cengel Sec. 11-1)*

[^gwp]: GWP values depend on the assessment report and the time horizon: the 100-year values of the IPCC Fourth Assessment Report are used here, and later reports give different numbers (R-134a is about 1,300 in the Fifth Assessment Report, for instance). The values are listed to rank refrigerants, not for calculation. ODP values are relative to R-11. ASHRAE safety classes: A1 non-toxic and non-flammable; A2L mildly flammable; A3 highly flammable; B2L toxic and mildly flammable.
