---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Gas turbine plants"
subtopic:
  - Gas turbine plants
concepts:
  - Gas turbine power plant; energy conversion; working principle
  - Fuels for gas turbines
  - Open and closed cycle gas turbines
  - Regeneration, intercooling and reheating in the plant
  - Components of the gas turbine plant; compressor, combustor, turbine
  - Types of gas turbine; heavy-duty and aeroderivative units
  - Combined cycle gas turbine plant
  - Actual-cycle performance with the fuel included; combustor efficiency
  - Back work ratio, work ratio, air rate, heat rate
  - Typical operating figures of gas turbines
  - Cold-air-standard and variable-specific-heat analysis; solution procedure
  - Regeneration; regenerator effectiveness; recuperator and periodic regenerator
  - Split-shaft (double-shaft) gas turbine cycle analysis
sources:
  - "Agulan, Lesson 5.0 Gas Turbine Power Plant (35 slides)"
  - "Agulan, Lesson 5.0 Gas Turbine Power Plant Problem Solving handout (12 pages, problems 1-4)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 5 Gas Turbine Plant: pp. 345-348"
  - "Mallare, 05 Gas Turbine Power Plant (37 slides)"
  - "ALCO PIPE problem-and-solution book, Gas Turbine Plant Nos. 1 to 13 (PDF pp. 98 to 102; printed pp. 188 to 198)"
  - "Labra, Power Plant Engineering Reviewer, Gas Turbine Power Plant: pp. 32-36"
  - "PIPE Reviewer - Summarized, Gas Turbine Power Plant: p. 22"
  - "ALCO Handouts, Power Plant Engineering Day 3 (Brayton cycle & 12 MW problem): pp. 2, 4"
status: unread
board-subject: PIPE
tags:
  - Gas-turbine-plants
semester: 4th Year - 1st Semester
needs:
  - "[[Gas Power Cycles]]"
  - "[[Compressors]]"
  - "[[Combustion and Flue Gas Analysis]]"
---

# Gas Turbine Power Plants

> [!abstract] Overview
> - **The gas turbine plant:** physical layout, energy conversion chain, continuous working principle, and fuel requirements.
> - **Open and closed cycles:** how each works, and the merits of each.
> - **Cycle improvements and plant hardware:** intercooler, regenerator, and reheater layouts with their effects on work and efficiency; principal components; single-shaft and split-shaft gas turbines.
> - **Applications and operating trade-offs:** grid duty (peaking vs. base load), plant comparisons, advantages, and disadvantages.
> - **The combined cycle gas turbine plant:** the gas turbine with a heat recovery steam generator and a steam turbine.
> - **Performance of the actual plant:** the air-standard analysis with the fuel included, the cold-air and variable-specific-heat bases and a step-by-step solution procedure, compressor and turbine efficiencies, combustor efficiency, back work ratio, work ratio, air rate and heat rate, and the typical figures of modern machines.
> - **Worked examples:** eleven worked problems covering Mallare's four sample problems (cold-air, air table, 80 % machines, regenerative), ALCO board problems (Nos. 1 to 13 plus the Day 3 12 MW turbine problem), and a split-shaft free power turbine plant. A textbook variant of problems 2 and 3 at 1400 K is worked in [[Gas Power Cycles]].

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 5.0 Gas Turbine Power Plant* (NEUST ME 414, 35 slides; cited as Agulan L5.0) and its *Problem Solving* handout (12 pages, problems 1 to 4; cited as Agulan L5.0 PS); Engr. Darren Efren D.C. Mallare, *05 Gas Turbine Power Plant* (37 slides; cited as Mallare Deck 5), which covers the same ground from the cycle side and works the same four sample problems in full; Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 5 *Gas Turbine Plant*, pp. 345 to 348 (cited as Capote & Mandawe); ALCO PIPE problem book, Gas Turbine Plant Nos. 1 to 13 (pp. 188 to 198) and ALCO Handouts PPE Day 3 (pp. 2, 4); Labra, *Power Plant Engineering Reviewer*, pp. 32 to 36 (cited as Labra); and *PIPE Reviewer - Summarized*, p. 22. The ideal Brayton cycle, the cycle with real compressor and turbine, regeneration, intercooling and reheating are analysed in [[Gas Power Cycles]], and the combined gas-steam cycle in [[Vapor and Combined Power Cycles]]; this pack builds on both and takes the plant view.

**How to read this pack.** Sections 1 to 6 are description; the definitions and the advantage and disadvantage lists are the source of most of the board's gas turbine questions. Section 7 is the performance calculation. It differs from the air-standard cycle of [[Gas Power Cycles]] in one respect: the fuel is included, so the gas through the turbine is heavier than the air through the compressor, and the heat comes from the fuel's heating value.

**Assumed background.** The Brayton cycle, isentropic ideal-gas relations, and Air Table A-17 relative pressure $P_r$ ([[Gas Power Cycles]]); axial and centrifugal compression, multistage intercooling, and surge ([[Compressors]]); and fuel heating values, air-fuel ratio, and excess air ([[Fuels and Their Properties]], [[Combustion and Flue Gas Analysis]]).

---

## 1. The gas turbine power plant

A stationary gas turbine generating unit sits inside an acoustic enclosure with a massive air-intake filter house on one end and an exhaust diffuser leading to a stack or waste-heat boiler on the other. Inside the horizontally split steel casing, a single central rotor shaft carries a multi-stage axial compressor at the front, surrounded by annular or can-annular combustion chambers around the midsection, and a heavy nickel-alloy turbine at the rear that drives both the compressor and the coupled electric generator. Because all four thermodynamic processes occur simultaneously in continuous steady flow through separate sections, the machine packs tens to hundreds of megawatts into a fraction of the footprint of a coal-fired boiler plant, though blade oxidation and compressor fouling set tight operating limits.

> [!info] Gas turbine power plant
> A power plant in which a gas turbine is used as the prime mover for the generation of electrical energy *(Agulan L5.0 PS, p. 1)*. The gas that drives the turbine may be air, the products of combustion of natural gas or oil, or another gas; the plant works on the **Brayton cycle** *(Agulan L5.0, slide 4)*.
>
> Example: a heavy-duty gas turbine of 100 to 300 MW burning natural gas, alone (simple cycle) or with a heat recovery steam generator and steam turbine (combined cycle).

The gas turbine is a combustion turbine used in applications from well below 10 MW to the largest units; Capote & Mandawe put large units at 100 to about 230 MW *(p. 345)*.[^capote-size] Its overall efficiency in simple cycle is about 35 %, comparable with that of a conventional steam plant *(Agulan L5.0, slide 4; Agulan L5.0 PS, p. 1)*, and gas-fired plants generate about a quarter of the world's electricity *(Agulan L5.0, slide 4)*.

**Energy conversion** *(Agulan L5.0, slide 6; Agulan L5.0 PS, p. 1; Mallare Deck 5, slide 3)*:

$$\text{Fuel (chemical energy)} \rightarrow \text{heat energy} \rightarrow \text{mechanical energy (gas turbine)} \rightarrow \text{electrical energy (generator)}$$

![[9.9-01-gas-turbine-cutaway.webp|550]]
*Gas turbine: air enters at the inlet, is compressed by the rotor and stator blades of the compressor, is heated by the fuel burned in the combustor, expands through the turbine blades and leaves through the exhaust. Agulan L5.0, slide 5.*

**Working principle** *(Agulan L5.0, slide 7; Agulan L5.0 PS, p. 1)*. Like a diesel or gasoline engine, the gas turbine is an internal combustion engine that executes intake, compression, continuous combustion with expansion, and exhaust. The difference is the motion: a gas turbine rotates continuously, whereas a reciprocating engine moves back and forth, and in the turbine the four processes take place **simultaneously in different components**, instead of one after another in the same cylinder. Atmospheric air is compressed in the compressor;[^mixture-compressed] the compressed air enters the combustion chamber, where fuel is burned continuously at nearly constant pressure; the hot gas expands through the turbine and delivers rotational shaft work. Part of that energy drives the compressor, usually on the same shaft, and the rest is delivered to the generator.

![[9.9-02-gas-turbine-vs-piston-engine.webp|480]]
*The same four processes in a gas turbine (intake, compression, combustion, exhaust, each in its own component) and in a four-stroke piston engine (each in turn in the same cylinder). Agulan L5.0, slide 8.*

**Fuels** *(Agulan L5.0, slides 9 and 28)*. Gas turbines burn **natural gas**, the preferred fuel; **fuel oils** (distillate, and heavy oil in some industrial units after treatment); and **synthetic fuels** (coal gas, gasified biomass, refinery gases). Natural gas burns cleanly, leaves no ash to foul the blades, and needs no fuel preparation, which is why most power generation gas turbines use it.

> [!tip] Quick fact
> - A gas turbine executes intake, compression, combustion, and exhaust **simultaneously in separate components** on a continuous Brayton cycle (also called the Joule cycle, *Labra p. 32*).
> - Simple-cycle thermal efficiency is about **34 to 36 %** (board figure) and **38 to 44 %** in modern heavy-duty units; **natural gas** is the preferred fuel because it leaves no ash on the blades.

---

## 2. Open and closed cycle gas turbines

In the field, the physical difference between an open-cycle and a closed-cycle plant shows up immediately in the ducting and heat exchangers. An open-cycle unit draws ambient air through an inlet filter house and exhausts hot combustion gas directly to the atmosphere or an HRSG; the layout stays compact and needs no cooling water. A closed-cycle unit seals pressurized air, helium, or nitrogen inside a heavy pressure loop with an external fired heater and a large water-cooled precooler. That loop sacrifices compactness so the internal blades stay clean and part-load efficiency remains steady.

### 2.1 Open cycle

> [!info] Open cycle gas turbine
> Fresh air enters the compressor at ambient temperature, where its pressure and temperature are increased. The high-pressure air enters the combustion chamber, where the fuel is burned at constant pressure. The high-temperature, high-pressure gas enters the turbine, where it expands to ambient pressure and produces work, and is then exhausted to the atmosphere *(Agulan L5.0, slide 12; Agulan L5.0 PS, p. 4; Mallare Deck 5, slide 4)*.
>
> Example: nearly all power generation gas turbines are of the open cycle type.

![[9.9-03-open-cycle-gas-turbine.webp|480]]
*Open cycle gas turbine: 1, atmospheric air; 2, compressed air; 3, combustion gas after the combustor; 4, exhaust gases. Agulan L5.0, slide 13.*

| Advantages of the open cycle | Disadvantages of the open cycle |
|---|---|
| Very short warm-up time | Part-load efficiency falls rapidly, since a large share of the turbine power drives the compressor |
| Low weight and size | Sensitive to the efficiency of the components, particularly the compressor |
| Almost any hydrocarbon fuel can be used | Sensitive to changes in the atmospheric temperature, pressure and humidity |
| Occupies comparatively little space | High air rate compared with the other cycles |
| Economical compared with other plants | Dust must be kept out of the compressor |
| Needs no separate cooling medium | Deposits of carbon and ash on the turbine blades reduce the efficiency |

*(Agulan L5.0, slides 14 to 15; Agulan L5.0 PS, p. 4)*

### 2.2 Closed cycle

> [!info] Closed cycle gas turbine
> The working fluid (air or another suitable gas, such as helium or nitrogen) leaving the compressor is heated at constant pressure in a heater by an external source (a furnace, a nuclear reactor or a solar receiver). The high-temperature, high-pressure fluid passes through the turbine; the fluid leaving the turbine is cooled to its original temperature in a cooler, by an external cooling medium, before it returns to the compressor. The same working fluid circulates continuously without change of phase *(Agulan L5.0, slide 16; Agulan L5.0 PS, p. 5; Mallare Deck 5, slide 5)*.
>
> Example: closed cycle gas turbines have been built with coal-fired or nuclear heaters; they are rare in power generation.

![[9.9-04-closed-cycle-gas-turbine.webp|480]]
*Closed cycle gas turbine: the compressor, the heat exchanger that adds heat $Q_H$, the turbine, and the heat exchanger that rejects heat $Q_L$. Agulan L5.0, slide 17.[^closed-fig]*

| Advantages of the closed cycle | Disadvantages of the closed cycle |
|---|---|
| Not sensitive to changes in atmospheric temperature, pressure and humidity | Needs a large quantity of cooling water for the pre-cooler |
| No erosion of turbine blades by contaminated gas, and no fouling of the compressor by dust | High internal pressures complicate the design and need high-quality materials, which raise the cost |
| No filtration of intake air needed | Poor response to load changes compared with the open cycle |
| Load varied by changing the pressure and mass of the circulating fluid, with the pressure ratio, temperatures and velocities nearly constant, so the part-load efficiency is maintained | Very large heat exchangers, since the fluid is heated indirectly |
| High density of the working fluid (high internal pressure) makes the compressor and turbine smaller, and improves heat transfer in the heat exchangers | |
| Inferior oil or solid fuel can be burned in the external furnace | |
| Low maintenance cost and high reliability; long useful life | |

*(Agulan L5.0, slides 18 to 19; Agulan L5.0 PS, p. 5)*

Mallare abbreviates the closed cycle gas turbine as **CCGT**; in this pack, as in plant practice, CCGT means the combined cycle of Section 6.[^ccgt-closed]

> [!tip] Quick fact
> Open cycle: part-load efficiency falls rapidly. Closed cycle: load set by the pressure level, efficiency maintained.

---

## 3. Cycle improvements in the plant

When a plant engineer modifies a simple-cycle gas turbine for higher specific work or lower fuel burn, three physical pieces of hardware are added to the flow path: a water-cooled **intercooler** plumbed between the low-pressure and high-pressure compressor casings, a **regenerator** (recuperator) heat exchanger bridging the hot turbine exhaust duct to the compressor discharge pipe, and a **reheater** combustor bolted between the high-pressure and low-pressure turbine casings. All three cycle modifications are derived in [[Gas Power Cycles]], Section 6 *(Agulan L5.0, slides 20 to 22 and 27 to 29; Labra pp. 33 to 35)*:

| Addition | What it does | Effect |
|---|---|---|
| Regenerator (recuperator) | A counter-flow heat exchanger in which the turbine exhaust heats the compressed air before the combustor | Less fuel for the same work; higher efficiency, as long as the exhaust is hotter than the compressed air |
| Intercooler | Cools the air between the low-pressure and high-pressure compressors, with cooling water | Less compressor work; more net work |
| Reheater | A second combustion chamber between the high-pressure and low-pressure turbines, where fuel is added to reheat the gas | More turbine work; more net work |

![[9.9-05-gas-turbine-plant-layout.webp|650]]
*Layout of a gas turbine plant with the three improvements: starting motor, low-pressure compressor, intercooler, high-pressure compressor, heat exchanger (regenerator), combustion chambers (CC) before each turbine, high-pressure and low-pressure turbines, electric generator, and exhaust chimney. Agulan L5.0, slide 22.*

Intercooling reduces compressor work by keeping the air denser entering the second compression stage; for two-stage compression with equal stage pressure ratios, the optimum intercooler pressure is $P_i = \sqrt{P_1 P_{\max}}$ *(Labra p. 33; [[Compressors]], Section 4)*. Reheating raises turbine work by restoring the gas temperature between expansion stages. Taken alone, either intercooling or reheating **lowers** thermal efficiency because it increases the required heat input or leaves hotter exhaust gas. Pairing them with a regenerator recovers that exhaust heat and raises both net work and thermal efficiency *(Labra p. 35)*:

| Cycle modification | Compressor work | Back work ratio | Thermal efficiency |
|---|---|---|---|
| Multistage compression (intercooling) | Decreases | Decreases | Decreases |
| Reheat | Stays the same | Decreases | Decreases |
| Multistage compression with reheat | Decreases | Decreases | Decreases |
| Multistage compression, reheat, and regeneration | Decreases | Decreases | Increases |

*(Labra p. 35)*

> [!tip] Quick fact
> Intercooling and reheating raise the work; with regeneration they raise the efficiency.

### 3.1 Regeneration

*(Mallare Deck 5, slides 29 to 30; Agulan L5.0, slides 20 to 21)*

The compressed air leaving the compressor (2) is preheated in the regenerator to 5 by the turbine exhaust (4), which leaves the regenerator at 6 for the stack. The fuel then only has to heat the air from 5 to 3, so the same work is obtained with less fuel.

![[9.9-13-regenerative-plant-schematic-and-ts.webp|620]]
*(a) Regenerative gas turbine plant: compressor, regenerator, combustion chamber, turbine and generator on one shaft. (b) Its T–s diagram: the exhaust 4–6 heats the air 2–5; 5′ is the limit of an ideal regenerator, at the exhaust temperature $T_4$. Mallare Deck 5, slide 29.*

Heat added in the combustor:

$Q_A = \dot m_a c_{pa}(T_3 - T_5)$

Heat balance of the regenerator, with equal flows and specific heats:

$\dot m_a c_{pa}(T_5 - T_2) = \dot m_a c_{pa}(T_4 - T_6)$

Regenerator effectiveness:

$e_{rg} = \dfrac{T_5 - T_2}{T_4 - T_2}$

States 5 and 6 are the $x$ and $y$ of Section 7.4 and Worked Example 4. In a cycle with real machines, $T_2$ and $T_4$ are the actual temperatures $T_2'$ and $T_4'$.

**Regeneration needs the exhaust to be hotter than the compressed air**, $T_4 > T_2$, and therefore suits **low** pressure ratios. As the pressure ratio rises, $T_2$ rises and $T_4$ falls, until there is nothing left to recover.[^regen-rp]

**Recuperator and regenerator.** The two names are used interchangeably in gas turbine work, but strictly they are different exchangers. A **recuperator** is a surface heat exchanger: the exhaust and the air flow continuously on the two sides of a wall. A **regenerator** in the strict sense is **periodic**: a matrix of metal or ceramic is heated by the exhaust in one half-cycle and gives the heat up to the air in the next, either by switching the two flows or by rotating the matrix between the two ducts. Most stationary gas turbine regenerators are recuperators; rotating-matrix regenerators have been used mainly in small vehicle turbines.

![[9.9-14-periodic-regenerator-temperature-profiles.webp|560]]
*Periodic regenerator in a gas turbine cycle: in the first half-cycle the exhaust (4 to 6) heats the matrix; in the second the matrix heats the compressed air (2 to 5), which flows the other way. A temperature difference ΔT is needed across each transfer, which is why $T_5$ stays below $T_4$ and the effectiveness below 1. Mallare Deck 5, slide 30.*

> [!tip] Quick fact
> Regeneration requires $T_4 > T_2$, so it is effective at **low** pressure ratios and loses its temperature margin as $r_p$ rises.

---

## 4. Components of the gas turbine plant

Walking along a stationary gas turbine train from front to back, air enters through multi-stage dry filters and variable inlet guide vanes, passes through 12 to 20 alternating rows of rotating and stationary axial compressor blades that raise its pressure 10- to 30-fold, enters refractory-lined or air-cooled combustor cans where fuel nozzles sustain a continuous flame, and expands across 3 to 5 turbine stages before exiting to the exhaust diffuser. Every material and clearance choice in this train is dictated by high rotational speeds, centrifugal blade pull, and gas temperatures exceeding the melting point of bare steel *(Agulan L5.0, slides 25 to 29; Agulan L5.0 PS, p. 3)*.

| Component | Function |
|---|---|
| Starting motor | Gas turbines are not self-starting: a starting motor brings the unit up to the minimum speed at which the turbine can drive the compressor and fire (the "coming-in" speed). Large units use the generator itself as a motor, fed through a static frequency converter |
| Low-pressure compressor (LPC) | Compresses the atmospheric air drawn in through the air filter. Axial and centrifugal compressors are used. The compressor absorbs a large share of the turbine power, about two-thirds in simple units; compressing in two stages with an intercooler reduces it |
| Intercooler | Cools the air leaving the LPC with circulating water, to minimize the power needed in the higher stage |
| High-pressure compressor (HPC) | Compresses the cooled air further |
| Regenerator | Preheats the air from the HPC with the exhaust gas from the low-pressure turbine, before it enters the combustion chamber, to reduce the fuel consumption |
| Combustion chamber (combustor) | Where the fuel (natural gas, coal gas, kerosene, gasoline or fuel oil) is injected and burned in the air, producing high-temperature, high-pressure gas for the turbine |
| Gas turbine (HPT and LPT) | The gas expands first in the high-pressure turbine, then in the low-pressure turbine. Part of the work drives the compressor; the rest, about a third in simple units, drives the generator |
| Reheating unit | A combustion chamber between the HP and LP turbines, in which fuel is added to reheat the gas and increase the output |
| Generator | Converts the mechanical energy into electrical energy |

![[9.9-06-gas-turbine-plant-components.webp|650]]
*Main components of a gas turbine plant: oil storage and natural gas line, air intake, compressor, combustion chambers, turbine, exhaust, generator and transformer. Agulan L5.0, slide 26.*

**The compressor.** Large gas turbines use multi-stage **axial** compressors, which handle very large air flows at high efficiency; small units use **centrifugal** compressors. The compressor must be kept out of **surge**, the unstable flow reversal that occurs when the pressure ratio is too high for the flow. Its intake air is filtered, and in hot climates such as the Philippines it is often cooled by evaporative coolers or fogging, since the output of a gas turbine falls as the intake air gets warmer and less dense.

**The combustor.** Combustors are of the can, can-annular or annular type. Only part of the air enters the flame zone (primary air); the rest (secondary or dilution air) mixes with the hot gas downstream to bring it to the temperature the turbine can accept, which is why the overall air-fuel ratio of a gas turbine is 50 to 80 or more, about three to five times the theoretical ([[Combustion and Flue Gas Analysis]]). Modern dry low-NOx combustors burn a lean premixed flame to limit thermal NOx; older units inject water or steam into the flame for the same purpose.

**The turbine.** The first turbine stages meet the hottest gas in the plant. Their blades are made of nickel-based superalloys, protected by thermal barrier coatings, and cooled internally by air bled from the compressor, which allows gas temperatures at the turbine inlet well above the melting point of the blade metal. The turbine inlet temperature is the single most important design parameter: it sets the work per kilogram of air and, with the pressure ratio, the efficiency (Section 7.6).

### 4.1 Types of gas turbine

![[9.9-09-types-of-gas-turbine.webp|620]]
*Types of gas turbine: (1) turbojet engine, (2) turbofan engine, (3) single-shaft gas turbine, (4) double-shaft gas turbine with a gas generator turbine and a separate power turbine. Agulan L5.0, slide 30.*

| Type | Description | Use |
|---|---|---|
| Turbojet | All the turbine work drives the compressor; the exhaust leaves as a high-velocity jet that produces thrust | Aircraft |
| Turbofan | A large fan driven by the turbine moves a bypass flow of air around the core, producing most of the thrust | Commercial aircraft |
| Single-shaft | Compressor, turbine and load on one shaft, running at constant speed | Generator drive; most heavy-duty power units |
| Double-shaft (two-shaft) | A gas generator turbine drives the compressor; a separate free power turbine drives the load at its own speed | Mechanical drives (pumps, compressors); aeroderivative generating sets |
| Heavy-duty (industrial) | Rugged, large, single-shaft machines built for long continuous service | Utility power generation, 30 to over 500 MW |
| Aeroderivative | Adapted from aircraft engines; light, high pressure ratio, quick starting, high efficiency | Peaking and mobile power, offshore platforms, units up to about 100 MW |

**Split-shaft (double-shaft) gas turbine energy balance** *(Labra p. 36)*. In a double-shaft unit, the high-pressure turbine (compressor-driving or gas-generator turbine, states 3 to 4) is mechanically coupled only to the compressor, while a separate free power turbine (states 4 to 5) drives the generator or mechanical load at its own speed. Because no external load sits on the gas-generator shaft, the high-pressure turbine work equals the compressor work:

$$W_{\text{CT}}' = W_C' \qquad \Longrightarrow \qquad T_3 - T_4' = T_2' - T_1 \quad (\text{fuel mass neglected, constant } c_p)$$

The gas leaving the gas-generator turbine at intermediate state $(P_4, T_4')$ then expands across the free power turbine to ambient pressure $P_5$, and the free power turbine delivers the entire net output of the plant:

$$W_{\text{net}}' = W_{\text{PT}}' = \dot m_g c_p (T_4' - T_5'), \qquad e_t = \frac{W_{\text{PT}}'}{Q_A}$$

This split arrangement lets the compressor spool run at its best aerodynamic speed even when the driven pump, pipeline compressor, or variable-speed load slows down (Worked Example 11).

> [!tip] Quick fact
> - Gas turbines are **not self-starting**; a starting motor or static frequency converter must spin the shaft to coming-in speed before ignition sustains itself.
> - In a **split-shaft** unit, the gas-generator turbine drives only the compressor ($W_{\text{CT}}' = W_C'$), and the free power turbine delivers all of $W_{\text{net}}'$. 

---

## 5. Plant applications and operating trade-offs

In utility grids and industrial facilities, gas turbines occupy a distinct operating niche defined by their compact footprint, rapid cold start, and high exhaust temperature. Where a coal-fired steam plant requires four to eight hours to warm a drum boiler and steam headers safely, an aeroderivative gas turbine reaches full load in 5 to 15 minutes and a heavy-duty simple-cycle unit in 15 to 30 minutes, and needs little or no cooling water.

![[9.9-15-gas-turbine-vs-other-plants.webp|650]]
*Thermal efficiency ranges and typical cold-start times to full load for simple-cycle gas turbines, combined-cycle gas turbines (CCGT), diesel plants, and coal-fired steam plants.*

**Applications** *(Agulan L5.0, slide 31; Agulan L5.0 PS, p. 4)*: aircraft propulsion (jet engines), trains, marine propulsion (ships), utility and industrial electrical generators, fast-start standby plants for hydroelectric systems, pipeline pumps, and natural-gas pipeline compressors.

**Advantages of the gas turbine plant** *(Agulan L5.0, slide 32; Agulan L5.0 PS, p. 3)*:

- Eliminating the steam boiler, condenser, and cooling-water circuit keeps the **initial capital cost** and building footprint well below an equivalent steam plant.
- Purely rotary motion in one direction removes reciprocating pistons and crank mechanisms, so the machine has fewer moving parts, minimal vibration, lighter foundations, and a high **power-to-weight ratio**.
- Units start quickly and reach full load in minutes while using little or no cooling water, which suits arid or urban sites.
- Natural gas burns cleanly with smoke-free exhaust, and high rotational speeds allow compact turbomachinery.[^speed-rpm]

**Disadvantages** *(Agulan L5.0, slide 33; Agulan L5.0 PS, p. 3)*:

- Roughly 50 to 75 % (often cited as ~65 %) of the gross turbine power drives the compressor, so a simple-cycle unit has a **high back work ratio** and a modest thermal efficiency (34 to 36 % on board conventions).
- Continuous exposure to high gas temperatures and centrifugal blade loads requires nickel-based superalloys and thermal coatings, and hot-section parts have a **shorter service life** than a steam turbine.[^temp-2000]
- **Part-load efficiency is poor** on a constant-speed single-shaft unit because net output falls much faster than compressor work when fuel is throttled, and high-velocity intake and exhaust flows make the plant **noisy** without silencers.

In the grid classification of [[Variable Load Problems]], the simple-cycle gas turbine is a **peak-load and standby plant** (low capital cost, fast start, high fuel cost), whereas the combined-cycle gas turbine (CCGT) is a **base-load and intermediate-load plant**.

> [!tip] Quick fact
> - Simple-cycle gas turbines are **peak-load / standby plants** (low capital cost, fast start, high heat rate); CCGT plants are **base-load / intermediate-load plants** (55 to 60 %+ efficiency).
> - Roughly **65 %** (50 to 75 % range) of the gross turbine power goes straight back into driving the compressor.

---

## 6. The combined cycle gas turbine plant

In a simple-cycle plant, the exhaust diffuser vents gas at 450 to 600 °C straight up the stack and rejects roughly 60 % of the fuel energy. A **combined cycle gas turbine (CCGT) plant** bolts a large insulated rectangular duct directly onto that exhaust flange and routes the hot gas across finned tube banks (superheater, evaporator, and economizer) inside a **heat recovery steam generator (HRSG)** to boil high-pressure steam for a conventional steam turbine. The gas turbine operates as the high-temperature **topping cycle** and the Rankine steam plant as the lower-temperature **bottoming cycle** *(Agulan L5.0, slides 23 to 24)*.

![[9.9-07-combined-cycle-process.webp|560]]
*Combined cycle generation: natural gas and filtered air feed the gas turbine; its exhaust heat raises high-pressure steam in the heat recovery steam generator for the steam turbine; both turbines drive generators; the steam is condensed and returned as water, with a cooling tower rejecting the heat. Agulan L5.0, slide 23.*

![[9.9-08-combined-cycle-lng-plant.webp|650]]
*Combined cycle system (conceptual diagram): liquefied natural gas from the tanker is stored, pumped and vaporized; the gas turbine exhaust passes through the heat recovery boiler, which contains an exhaust gas denitrizer; the steam turbine, condenser (cooled by seawater), generators, transformer and transmission line complete the plant. Agulan L5.0, slide 24.*

If all the heat rejected by the gas turbine reached the steam cycle, the combined efficiency would be

$$e_{cc} = e_{GT} + e_{ST}\,(1 - e_{GT})$$

where $e_{GT}$ is the gas turbine efficiency and $e_{ST}$ the efficiency of the steam cycle on the heat it receives. With $e_{GT} = 0.38$ and $e_{ST} = 0.35$: $e_{cc} = 0.38 + (0.35)(0.62) = 0.597$. The gas leaves the HRSG stack at about 90 to 150 °C, so the actual figure is lower, but modern CCGT plants exceed 55 to 60 %, the highest efficiency of any thermal plant. The HRSG energy balance and a worked combined cycle are in [[Vapor and Combined Power Cycles]], Section 9.3.

**Arrangements.** A CCGT block is described by the numbers of gas and steam turbines: a **1+1** block has one gas turbine, one HRSG and one steam turbine, often on a single shaft with one generator; a **2+1** block has two gas turbines with their HRSGs feeding one steam turbine. HRSGs have one, two or three pressure levels, and some have supplementary (duct) firing to raise the steam output.

In the Philippines the natural-gas combined cycle plants of Batangas (Ilijan, about 1200 MW; Santa Rita, about 1000 MW; San Lorenzo, about 500 MW) were built to burn gas from the Malampaya field and now also burn imported LNG ([[Fuels and Their Properties]], Section 5). Mallare lists the same plants, with the **Malampaya Onshore Gas Plant** at Tabangao, Batangas, as their fuel source; it is the processing plant that receives and treats the gas piped from the offshore field, not a generating station *(Mallare Deck 5, slide 36)*.

> [!tip] Quick fact
> Combined cycle: gas turbine topping, steam bottoming, HRSG between them.

---
## 7. Performance of the gas turbine plant

### 7.1 The analysis with the fuel included

The air-standard cycle of [[Gas Power Cycles]] treats the working fluid as air throughout and the heat as supplied from outside. In the plant, fuel is burned in the air, so the gas through the turbine is the air plus the fuel, $\dot m_g = \dot m_a + \dot m_f = \dot m_a(1 + F/A)$, and the heat comes from the fuel *(Agulan L5.0 PS, pp. 6 to 7; Mallare Deck 5, slides 6 and 9)*:

| Process | Device | Energy equation |
|---|---|---|
| 1–2, compression ($s = C$ ideally) | Compressor (air side) | $W_C = \dot m_a(h_2 - h_1)$ |
| 2–3, heat addition ($P = C$) | Combustion chamber (fuel side) | $Q_A = \dot m_f Q_h = \dot m_a\left(\dfrac{F}{A}\right)Q_h$; heat taken up by the gas $= e_{cc}\,\dot m_a\left(\dfrac{F}{A}\right)Q_h$ |
| 2–3 | Combustion chamber (air and fuel side) | $Q_A = \dot m_g h_3 - \dot m_a h_2 = \dot m_a\left[\left(1 + \dfrac{F}{A}\right)h_3 - h_2\right]$ |
| 3–4, expansion ($s = C$ ideally) | Gas turbine (gas side) | $W_T = \dot m_g(h_3 - h_4) = \dot m_a\left(1 + \dfrac{F}{A}\right)(h_3 - h_4)$ |
| Net | | $W_{\text{net}} = W_T - W_C$; $\ e_t = \dfrac{W_{\text{net}}}{Q_A}$ |

With the air table (Table A-17) the isentropic states are found from the **relative pressure**:[^pr-name]

$$P_{r2} = P_{r1}\left(\frac{P_2}{P_1}\right) = P_{r1}\,r_p, \qquad P_{r4} = P_{r3}\left(\frac{P_4}{P_3}\right) = \frac{P_{r3}}{r_p}$$

On the **cold-air-standard** basis (constant $c_p = 1.005\ \text{kJ/kg·K}$, $k = 1.4$), those relations simplify to $W_C = \dot m_a c_{pa}(T_2 - T_1)$, $Q_A = \dot m_a c_{pa}(T_3 - T_2)$, and $W_T = \dot m_a c_{pa}(T_3 - T_4)$, using $T_2 = T_1 r_p^{(k-1)/k}$, $T_4 = T_3/r_p^{(k-1)/k}$, and $e_t = 1 - 1/r_p^{(k-1)/k}$ for the ideal cycle *(Agulan L5.0 PS, pp. 8 to 10; Capote & Mandawe pp. 345 to 346; Mallare Deck 5, slide 8)*. Section 7.2 compares both bases side by side.

> [!tip] Quick fact
> - The gas through the turbine includes the fuel: $\dot m_g = \dot m_a(1 + F/A)$.
> - Heat supplied is the fuel's heating value times the fuel flow.

### 7.2 Cold-air standard and variable specific heats

Two bases of analysis are used, and the problem statement says which applies *(Mallare Deck 5, slides 7 to 9)*:

| | Cold-air standard (constant specific heats) | Air standard (variable specific heats) |
|---|---|---|
| Specific heats | $c_p = 1.005\ \text{kJ/kg·K}$, $k = 1.4$, taken at room temperature for the whole cycle | vary with temperature; read from the air table (Table A-17) |
| Isentropic states | $T_2 = T_1 r_p^{(k-1)/k}$; $T_4 = T_3/r_p^{(k-1)/k}$ | $P_{r2} = P_{r1} r_p$; $P_{r4} = P_{r3}/r_p$; $h$ read at the new $P_r$ |
| Work and heat | $c_p\,\Delta T$ | $\Delta h$ |
| Accuracy | simplest; departs from the real gas at high temperature | more accurate |
| Wording of the problem | "assume constant specific heats" | "consider the variation of specific heat with temperature" |

The specific heat of air rises with temperature, from 1.005 kJ/kg·K at 300 K to 1.142 kJ/kg·K at 1000 K, and $k$ falls from 1.400 to 1.336. Two consequences follow. At a fixed turbine inlet temperature the hot gas gives up more enthalpy per kelvin in the turbine, so the **work** is larger than the cold-air value. And with a smaller $k$ the temperature ratio for a given pressure ratio is smaller, so the exhaust is relatively hotter and the **efficiency** is lower.

![[9.9-12-constant-vs-variable-specific-heat.webp|480]]
*Efficiency against net specific work of a simple cycle, calculated with constant and with variable specific heats, for turbine inlet temperatures (TIT) of 1200, 1400 and 1600 (solid lines) and pressure ratios of 10 to 60 (dashed lines). At the same TIT and pressure ratio the variable-specific-heat analysis gives more work and a lower efficiency. Mallare Deck 5, slide 7.*

When the **heat input** is fixed instead of the turbine inlet temperature, as in Worked Examples 1 and 2 where the fuel-air ratio is given, the larger specific heat means the same heat raises the gas to a lower temperature (1153 K against 1237 K), and both the work and the efficiency come out lower (308.07 against 318.89 kJ/kg; 46.6 % against 48.2 %).

**Closed cycle on the cold-air standard** *(Mallare Deck 5, slide 10)*. The fluid is heated in one heat exchanger and cooled in the other:

$Q_A = \dot m c_p(T_3 - T_2)$

$Q_R = \dot m c_p(T_4 - T_1)$

$W_{\text{net}} = Q_A - Q_R$

$e_t = 1 - \dfrac{Q_R}{Q_A} = 1 - \dfrac{T_1}{T_2} = 1 - \dfrac{1}{r_p^{(k-1)/k}}$

The middle step uses $T_2/T_1 = T_3/T_4 = r_p^{(k-1)/k}$, which makes $(T_4 - T_1)/(T_3 - T_2) = T_1/T_2$. The same efficiency holds for the ideal open cycle. There the constant-pressure heat rejection 4–1 does not take place in the plant: the exhaust leaves to the atmosphere and fresh air at state 1 replaces it, which closes the cycle thermodynamically.

> [!tip] Quick fact
> "Assume constant specific heats" means the cold-air standard; "consider the variation of specific heat" means the air table. The same unit gives 48.2 % and 46.6 %.

### 7.3 Solution procedure

Mallare sets out one procedure for every gas turbine problem *(Mallare Deck 5, slide 11)*:

1. **List the given data and basis:** record $T_1$, $P_1$, $r_p$, $T_3$, $e_C$, $e_T$, $F/A$, and $Q_h$, and identify whether the problem specifies constant or variable specific heats.
2. **Draw the schematic and the T–s diagram**, number the states (1 to 4; 5 and 6 with a regenerator), and mark the work and heat arrows.
3. **Evaluate the properties at each state** (below).
4. **Compute the ideal component work and heat:** $W_C$, $W_T$, $Q_A$.
5. **Apply the machine efficiencies** if the cycle is not ideal: $W_C' = W_C/e_C$; $W_T' = e_T W_T$.
6. **Compute the performance:** $W_{\text{net}} = W_T' - W_C'$; $e_t = W_{\text{net}}/Q_A$; $\text{BWR} = W_C'/W_T'$; work ratio $= W_{\text{net}}/W_T'$.

**Properties on the cold-air standard** *(Mallare Deck 5, slide 12)*: with $c_p = 1.005\ \text{kJ/kg·K}$ and $k = 1.4$, $T_2 = T_1 r_p^{(k-1)/k}$ and $T_4 = T_3 (1/r_p)^{(k-1)/k}$.

**Properties from the air table** *(Mallare Deck 5, slide 13)*:

| Step | Operation |
|---|---|
| 1 | Read $h_1$ and $P_{r1}$ at $T_1$ |
| 2 | $P_{r2} = P_{r1}\,r_p$ |
| 3 | Read $h_2$ at $P_{r2}$, interpolating |
| 4 | Read $h_3$ and $P_{r3}$ at $T_3$; or, when $F/A$ is given instead of $T_3$, find $h_3$ from the combustor balance and read $T_3$ and $P_{r3}$ at it |
| 5 | $P_{r4} = P_{r3}/r_p$ |
| 6 | Read $h_4$ at $P_{r4}$ |
| 7 | $W_C = \dot m_a(h_2 - h_1)$; $Q_A = \dot m_a[(1 + F/A)h_3 - h_2]$; $W_T = \dot m_a(1 + F/A)(h_3 - h_4)$ |

> [!note] Actual states
> With real machines the actual states follow from the ideal ones: $h_2' = h_1 + (h_2 - h_1)/e_C$ and $h_4' = h_3 - e_T(h_3 - h_4)$. When the fuel-air ratio is fixed, state 3 is found from the **actual** compressor exit $h_2'$, and the isentropic turbine exit from that state 3 (Worked Example 3).

> [!warning] Convention flag: $c_p = 1.0$ and $k = 1.4$
> Philippine board reviewers use three slightly different constant-$c_p$ values with $k = 1.4$: ALCO uses $c_p = 1.0\ \text{kJ/kg}\cdot\text{K}$, Çengel and Mallare use $c_p = 1.005\ \text{kJ/kg}\cdot\text{K}$ (at 300 K), and *PIPE Reviewer - Summarized* (p. 22) uses $c_p = 1.0062\ \text{kJ/kg}\cdot\text{K}$ ($0.24\ \text{Btu/lbm}\cdot{}^\circ\text{R}$). By contrast, the air-table basis lets $c_p$ vary with temperature (about $1.14\ \text{kJ/kg}\cdot\text{K}$ near 1000 K). The effect:
>
> - **Temperatures and every efficiency are unchanged** by $c_p$, since it cancels in a ratio of works and heats; the choice of $k = 1.4$ fixes $T_2$ and $T_4$.
> - **Works, heat added and flows change by 0.5 %.** ALCO No. 3 gives 373.2 kJ/kg of net work with $c_p = 1.0$ and 375.1 kJ/kg with 1.005.
> - **Variable specific heats move the efficiency by one to two points,** as Section 7.2 shows.
>
> On the board, the choices are spaced well beyond 0.5 %, so use whichever is given and do not worry about the third digit.

> [!tip] Quick fact (ideal Brayton shortcuts and mass flow)
> - For the ideal Brayton cycle, $T_2/T_1 = T_3/T_4$, so $\eta = 1 - T_1/T_2 = 1 - T_4/T_3$: two temperatures from any one side of the cycle are enough *(ALCO No. 2)*. The cycle efficiency depends on $r_p$ only, not on $T_3$ *(ALCO No. 9)*.
> - Mass flow from net power: $\dot m = P_{net}/w_{net}$; from heat input: $\dot m = Q_A/(c_p(T_3 - T_2))$; from a volume flow: $\dot m = PV/(RT)$ with $R = 0.287$ kJ/kg·K *(ALCO Nos. 4, 7, 8, 13)*.

### 7.4 The actual plant

*(Agulan L5.0 PS, pp. 10 to 12; Capote & Mandawe pp. 346 to 348; Mallare Deck 5, slides 11 and 23)*

> [!info] Compressor and turbine efficiencies
> Formula: $e_C = \dfrac{\text{ideal compressor work}}{\text{actual compressor work}} = \dfrac{T_2 - T_1}{T_2' - T_1}$; $\quad e_T = \dfrac{\text{actual turbine work}}{\text{ideal turbine work}} = \dfrac{T_3 - T_4'}{T_3 - T_4}$
>
> Actual works: $W_C' = \dfrac{W_C}{e_C} = \dot m_a c_{pa}(T_2' - T_1)$; $\quad W_T' = \dot m_a\left(1 + \dfrac{F}{A}\right)c_{pg}(T_3 - T_4') = e_T\,W_T$
>
> Units: dimensionless; $T_2'$ and $T_4'$ are the actual exit temperatures.
>
> Example: $e_C = 0.84$, $T_1 = 305.15\ \text{K}$, $T_2 = 529.89\ \text{K}$: $T_2' = 305.15 + 224.74/0.84 = 572.70\ \text{K}$.

> [!info] Heat supplied, net work and efficiencies
> Formula: heat supplied by the fuel $Q_f = \dot m_f Q_h = \dot m_a (F/A) Q_h$; actual net work $W_{\text{net}}' = W_T' - W_C' - W_{\text{aux}}$; actual thermal efficiency $e_t' = \dfrac{W_T' - W_C' - W_{\text{aux}}}{Q_f}$; overall thermal efficiency $e_o = \dfrac{EP}{Q_f}$
>
> Units: kW; efficiencies dimensionless. $W_{\text{aux}}$ is the power of the plant auxiliaries; $EP$ the generator output.
>
> Example: a unit with $Q_f = 100\ \text{MW}$ and $EP = 36\ \text{MW}$ has $e_o = 36\ \%$.

> [!info] Combustor efficiency
> The ratio of the heat taken up by the air (the working fluid) to the heat supplied by the fuel *(Agulan L5.0 PS, p. 11; Capote & Mandawe p. 348)*.
>
> Formula: $e_{cc} = \dfrac{\text{heat absorbed by the air}}{\text{heat supplied by the fuel}} = \dfrac{Q_{\text{air}}}{Q_{\text{fuel}}}$
>
> Units: dimensionless; modern combustors reach 98 to 99.5 %.
>
> Example: 444.38 kJ/kg of air absorbed with 90 % combustor efficiency needs $444.38/0.90 = 493.75\ \text{kJ}$ of fuel energy per kg of air.

> [!example] Worked Example 8. Combustor efficiency with kinetic energy (ALCO, Gas Turbine No. 12, ME Board April 1996, pp. 196 to 197)
> Air enters a combustion chamber at 550 kPa, 227 °C and 43 m/s. The products leave at 511 kPa, 1004 °C and 140 m/s. The liquid fuel has a heating value of 43,000 kJ/kg and the fuel-air ratio is 0.0229. Find the combustor efficiency.
>
> **Basis.** Steady flow, no work, $c_p = 1.0$ kJ/kg·K, per kg of air. The heat absorbed is the enthalpy rise plus the kinetic-energy rise; the heat supplied is the fuel energy per kg of air.
>
> $q_{abs} = c_p(T_{out} - T_{in}) + \dfrac{V_2^2 - V_1^2}{2(1000)} = (1.0)(1004 - 227) + \dfrac{140^2 - 43^2}{2000} = 777 + 8.9 = 785.9\ \text{kJ/kg air}$
>
> $q_{fuel} = (F/A)\,Q_h = 0.0229(43{,}000) = 984.7\ \text{kJ/kg air}$
>
> $\eta_{cc} = \dfrac{785.9}{984.7} = 0.798$
>
> > [!success] Answer
> > $\eta_{cc} = 79.8\ \%$. The kinetic-energy term adds only 8.9 kJ/kg (1.1 %).[^gt12]

> [!info] Back work ratio, work ratio and air rate
> **Back work ratio:** the fraction of the turbine work used by the compressor. **Work ratio:** the fraction of the turbine work delivered as net work. **Air rate:** the mass of air per unit of net work *(Agulan L5.0 PS, p. 11)*.
>
> Formula: $\text{BWR} = \dfrac{W_C'}{W_T'}$; $\quad \text{work ratio} = \dfrac{W_{\text{net}}}{W_T} = 1 - \text{BWR}$; $\quad \text{air rate} = \dfrac{3600}{w_{\text{net}}}$
>
> Units: BWR and work ratio dimensionless; air rate in kg/kWh with $w_{\text{net}}$ in kJ per kg of air.
>
> Example: $w_{\text{net}} = 125.72\ \text{kJ/kg}$: air rate $= 3600/125.72 = 28.63\ \text{kg/kWh}$.

> [!info] Net plant heat rate
> The heat supplied per kWh of net output *(Capote & Mandawe p. 348)*.
>
> Formula: $\text{NHR} = \dfrac{3600}{e_o}$
>
> Units: kJ/kWh.
>
> Example: $e_o = 36\ \%$: NHR $= 3600/0.36 = 10{,}000\ \text{kJ/kWh}$.

> [!info] Regenerator effectiveness
> The ratio of the heat actually transferred to the air in the regenerator to the heat that could be transferred reversibly, that is, if the air were heated to the turbine exhaust temperature *(Agulan L5.0 PS, p. 12; Capote & Mandawe p. 348)*.
>
> Formula: $e_{rg} = \dfrac{T_x - T_2}{T_4 - T_2}$, with the heat balance $T_x - T_2 = T_4 - T_y$ (equal flows and specific heats); heat added in the combustor $Q_A = \dot m_a c_{pa}(T_3 - T_x)$
>
> Units: dimensionless; $x$ is the air leaving the regenerator, $y$ the gas leaving it; in the actual cycle $T_2$ and $T_4$ are the actual temperatures $T_2'$ and $T_4'$.
>
> Example: $T_2' = 572.70\ \text{K}$, $T_4' = 696.51\ \text{K}$, $e_{rg} = 0.60$: $T_x = 572.70 + 0.60(123.81) = 646.98\ \text{K}$.

> [!tip] Quick fact
> - Compressor efficiency divides the ideal work; turbine efficiency multiplies it.
> - Back work ratio = compressor work / turbine work; work ratio = net / turbine work; they add to 1.
> - Air rate = $3600/w_{\text{net}}$, kg of air per kWh.
> - Actual compressor work given: the actual exit temperature is $T_2' = T_1 + w_C'/c_p$, and $e_C = w_C/w_C'$ *(ALCO Nos. 5 and 6)*.

### 7.5 Worked examples

The four sample problems are one unit analysed four ways: on the cold-air standard, with the air table, with real compressor and turbine, and, in a separate plant, with a regenerator.

> [!example] Worked Example 1. Gas turbine on the cold-air standard (Sample Problem 1)
> A gas turbine unit produces 600 kW while operating under the following conditions: the inlet pressure and temperature are 100 kPa and 300 K; the pressure ratio is 10. The fuel is similar to $\text{C}_{12}\text{H}_{26}$ with a heating value of 44,102 kJ/kg, and the fuel-air ratio is 0.015. The products of combustion are similar to 400 % theoretical air. Calculate the air flow rate, the total turbine work, the work of the compressor and the thermal efficiency. Assume constant specific heats *(Mallare Deck 5, slide 14; Agulan L5.0 PS, p. 12, problem 1)*.[^ps12-basis]
>
> **Basis.** Cold-air standard, $c_p = 1.005\ \text{kJ/kg·K}$ and $k = 1.4$; ideal compressor and turbine; the fuel mass is neglected in the turbine flow, and the heat added per kg of air is $(F/A)Q_h$.
>
> **State 1.** $T_1 = 300\ \text{K}$
>
> **State 2 (isentropic)**
>
> $r_p^{(k-1)/k} = 10^{0.2857} = 1.93070$
>
> $T_2 = T_1 r_p^{(k-1)/k} = (300)(1.93070) = 579.21\ \text{K}$
>
> **State 3 (heat addition at constant pressure)**
>
> $q_A = \dfrac{F}{A}Q_h = (0.015)(44{,}102) = 661.53\ \text{kJ/kg of air}$
>
> $q_A = c_p(T_3 - T_2)$
>
> $T_3 = T_2 + \dfrac{q_A}{c_p} = 579.21 + \dfrac{661.53}{1.005} = 579.21 + 658.24 = 1237.45\ \text{K}$
>
> **State 4 (isentropic)**
>
> $T_4 = \dfrac{T_3}{r_p^{(k-1)/k}} = \dfrac{1237.45}{1.93070} = 640.93\ \text{K}$
>
> **Work per kg of air**
>
> $w_C = c_p(T_2 - T_1) = (1.005)(579.21 - 300) = 280.61\ \text{kJ/kg}$
>
> $w_T = c_p(T_3 - T_4) = (1.005)(1237.45 - 640.93) = 599.50\ \text{kJ/kg}$
>
> $w_{\text{net}} = 599.50 - 280.61 = 318.89\ \text{kJ/kg of air}$
>
> **Air flow and powers**
>
> $\dot m_a = \dfrac{\dot W_{\text{net}}}{w_{\text{net}}} = \dfrac{600\ \text{kW}}{318.89\ \text{kJ/kg}} = 1.8815\ \text{kg/s}$
>
> $W_T = (1.8815)(599.50) = 1128.0\ \text{kW}$; $\quad W_C = (1.8815)(280.61) = 528.0\ \text{kW}$
>
> **Thermal efficiency**
>
> $e_t = \dfrac{w_{\text{net}}}{q_A} = \dfrac{318.89}{661.53}$
>
> > [!success] Answer
> > $\dot m_a = 1.882\ \text{kg/s}$; $W_T = 1128.0\ \text{kW}$; $W_C = 528.0\ \text{kW}$; $e_t = 48.2\ \%$.
>
> The efficiency is the ideal Brayton value, $1 - 1/1.93070 = 48.21\ \%$: on the cold-air standard the efficiency depends on the pressure ratio alone, and the fuel-air ratio only sets the turbine inlet temperature and the work per kilogram. The back work ratio is $280.61/599.50 = 46.8\ \%$. The deck carries $\dot m_a = 1.881\ \text{kg/s}$ and prints 1127.7 kW and 527.8 kW.

> [!example] Worked Example 2. Gas turbine with the fuel included, air table (Sample Problem 2)
> A gas turbine unit produces 600 kW while operating under the following conditions: inlet pressure and temperature 100 kPa and 300 K; pressure ratio 10. The fuel is similar to $\text{C}_{12}\text{H}_{26}$ with a heating value of 44,102 kJ/kg, and the fuel-air ratio is 0.015. The products of combustion are similar to 400 % theoretical air. Calculate the air flow rate, the total turbine work, the work of the compressor and the thermal efficiency. Consider the variation of specific heat with temperature *(Mallare Deck 5, slide 18; Agulan L5.0 PS, p. 12, problems 1 and 2)*.[^ps1-fuel]
>
> **Basis.** With 400 % theoretical air the products are mostly air, so their properties are taken from the air table (Table A-17); compressor and turbine are ideal.
>
> **State 1.** $T_1 = 300\ \text{K}$: $h_1 = 300.19\ \text{kJ/kg}$, $P_{r1} = 1.3860$
>
> **State 2 (isentropic)**
>
> $P_{r2} = P_{r1}r_p = (1.3860)(10) = 13.860$
>
> | $T$ (K) | $h$ (kJ/kg) | $P_r$ |
> |---|---|---|
> | 570 | 575.59 | 13.50 |
> | **574.1** | **579.87** | **13.86** |
> | 580 | 586.04 | 14.38 |
>
> $f = \dfrac{13.86 - 13.50}{14.38 - 13.50} = 0.4091$; $\quad h_2 = 575.59 + (0.4091)(10.45) = 579.87\ \text{kJ/kg}$
>
> **State 3, from the combustor energy balance**
>
> $\left(1 + \dfrac{F}{A}\right)h_3 = h_2 + \dfrac{F}{A}Q_h$
>
> $\dfrac{F}{A}Q_h = (0.015)(44{,}102) = 661.53\ \text{kJ/kg of air}$
>
> $h_3 = \dfrac{579.87 + 661.53}{1.015} = \dfrac{1241.40}{1.015} = 1223.05\ \text{kJ/kg}$
>
> | $T$ (K) | $h$ (kJ/kg) | $P_r$ |
> |---|---|---|
> | 1140 | 1207.57 | 193.1 |
> | **1153.3** | **1223.05** | **202.45** |
> | 1160 | 1230.92 | 207.2 |
>
> $f = \dfrac{1223.05 - 1207.57}{1230.92 - 1207.57} = 0.6629$; $\quad P_{r3} = 193.1 + (0.6629)(14.1) = 202.45$
>
> **State 4 (isentropic)**
>
> $P_{r4} = \dfrac{P_{r3}}{r_p} = \dfrac{202.45}{10} = 20.245$
>
> | $T$ (K) | $h$ (kJ/kg) | $P_r$ |
> |---|---|---|
> | 630 | 638.63 | 19.84 |
> | **635.1** | **643.99** | **20.245** |
> | 640 | 649.22 | 20.64 |
>
> $f = \dfrac{20.245 - 19.84}{20.64 - 19.84} = 0.5059$; $\quad h_4 = 638.63 + (0.5059)(10.59) = 643.99\ \text{kJ/kg}$
>
> **Work per kg of air**
>
> $w_C = h_2 - h_1 = 579.87 - 300.19 = 279.68\ \text{kJ/kg}$
>
> $w_T = \left(1 + \dfrac{F}{A}\right)(h_3 - h_4) = (1.015)(1223.05 - 643.99) = 587.75\ \text{kJ/kg}$
>
> $w_{\text{net}} = 587.75 - 279.68 = 308.07\ \text{kJ/kg of air}$
>
> **Air flow and powers**
>
> $\dot m_a = \dfrac{600\ \text{kW}}{308.07\ \text{kJ/kg}} = 1.9476\ \text{kg/s}$
>
> $W_T = (1.9476)(587.75) = 1144.7\ \text{kW}$; $\quad W_C = (1.9476)(279.68) = 544.7\ \text{kW}$
>
> **Thermal efficiency**
>
> $e_t = \dfrac{w_{\text{net}}}{(F/A)Q_h} = \dfrac{308.07}{661.53}$
>
> > [!success] Answer
> > $\dot m_a = 1.948\ \text{kg/s}$; $W_T = 1144.7\ \text{kW}$; $W_C = 544.7\ \text{kW}$; $e_t = 46.6\ \%$.
>
> The turbine inlet temperature, 1153 K, is not given: it follows from the fuel-air ratio. The fuel flow is $(0.015)(1.9476) = 0.0292\ \text{kg/s}$, and the back work ratio $279.68/587.75 = 47.6\ \%$. An air-only cycle through the same four states gives $1 - (643.99 - 300.19)/(1223.05 - 579.87) = 46.55\ \%$, so the extra mass of the fuel in the turbine adds only 0.02 percentage point. The ideal air-table value of 45.7 % in [[Gas Power Cycles]], Problem 2, is for the same $r_p = 10$ but a turbine inlet temperature of 1400 K; with variable specific heats the efficiency at a fixed pressure ratio falls slightly as the turbine inlet temperature rises. Against Worked Example 1, the same fuel heats the gas only to 1153 K instead of 1237 K, because the specific heat of the hot gas is larger (Section 7.2 and self-check 8).

> [!example] Worked Example 3. The same unit with real compressor and turbine (Sample Problem 3)
> Reconsider Worked Example 2, but include in the analysis that the turbine and the compressor each have an isentropic efficiency of 80 %. Determine for the modified cycle (a) the thermal efficiency, (b) the back work ratio, (c) the net power developed, kW *(Mallare Deck 5, slide 24; Agulan L5.0 PS, p. 12, problem 3)*.
>
> **Basis.** Air table (Table A-17); $F/A$ and $Q_h$ unchanged, so the heat supplied is again 661.53 kJ per kg of air; the air flow of Worked Example 2, 1.9476 kg/s, is kept.[^sp3-flow]
>
> **Compressor.** Ideal work from Worked Example 2: $w_C = h_2 - h_1 = 279.68\ \text{kJ/kg}$
>
> $w_C' = \dfrac{w_C}{e_C} = \dfrac{279.68}{0.80} = 349.60\ \text{kJ/kg}$
>
> $h_2' = h_1 + w_C' = 300.19 + 349.60 = 649.79\ \text{kJ/kg}$
>
> | $T$ (K) | $h$ (kJ/kg) |
> |---|---|
> | 640 | 649.22 |
> | **640.5** | **649.79** |
> | 650 | 659.84 |
>
> $f = \dfrac{649.79 - 649.22}{659.84 - 649.22} = 0.0537$; $\quad T_2' = 640 + (0.0537)(10) = 640.5\ \text{K}$
>
> **State 3, from the combustor energy balance with the actual $h_2'$**
>
> $h_3 = \dfrac{h_2' + (F/A)Q_h}{1 + F/A} = \dfrac{649.79 + 661.53}{1.015} = \dfrac{1311.32}{1.015} = 1291.94\ \text{kJ/kg}$
>
> | $T$ (K) | $h$ (kJ/kg) | $P_r$ |
> |---|---|---|
> | 1200 | 1277.79 | 238.0 |
> | **1212.0** | **1291.94** | **248.05** |
> | 1220 | 1301.31 | 254.7 |
>
> $f = \dfrac{1291.94 - 1277.79}{1301.31 - 1277.79} = 0.6016$; $\quad P_{r3} = 238.0 + (0.6016)(16.7) = 248.05$; $\quad T_3 = 1200 + (0.6016)(20) = 1212.0\ \text{K}$
>
> **State 4 (isentropic)**
>
> $P_{r4} = \dfrac{P_{r3}}{r_p} = \dfrac{248.05}{10} = 24.805$
>
> | $T$ (K) | $h$ (kJ/kg) | $P_r$ |
> |---|---|---|
> | 670 | 681.14 | 24.46 |
> | **672.5** | **683.79** | **24.805** |
> | 680 | 691.82 | 25.85 |
>
> $f = \dfrac{24.805 - 24.46}{25.85 - 24.46} = 0.2482$; $\quad h_4 = 681.14 + (0.2482)(10.68) = 683.79\ \text{kJ/kg}$
>
> **Turbine**
>
> $w_T = \left(1 + \dfrac{F}{A}\right)(h_3 - h_4) = (1.015)(1291.94 - 683.79) = 617.27\ \text{kJ/kg}$
>
> $w_T' = e_T w_T = (0.80)(617.27) = 493.82\ \text{kJ/kg}$
>
> **Net work**
>
> $w_{\text{net}} = w_T' - w_C' = 493.82 - 349.60 = 144.22\ \text{kJ/kg of air}$
>
> **(a) Thermal efficiency**
>
> $e_t = \dfrac{w_{\text{net}}}{(F/A)Q_h} = \dfrac{144.22}{661.53} = 21.80\ \%$
>
> **(b) Back work ratio**
>
> $\text{BWR} = \dfrac{w_C'}{w_T'} = \dfrac{349.60}{493.82} = 0.708$
>
> **(c) Net power**
>
> $\dot W_{\text{net}} = \dot m_a w_{\text{net}} = (1.9476)(144.22) = 280.9\ \text{kW}$
>
> > [!success] Answer
> > (a) $e_t = 21.8\ \%$; (b) BWR = 0.708; (c) $\dot W_{\text{net}} = 280.9\ \text{kW}$.
>
> Two 80 % machines cut the net work from 308.07 to 144.22 kJ/kg, 53 % less, and raise the back work ratio from 0.476 to 0.708: the net work is the small difference of two large works, and a loss on each is a large fraction of it. The actual turbine exhaust is $h_4' = h_3 - w_T'/(1 + F/A) = 1291.94 - 486.52 = 805.42\ \text{kJ/kg}$, about 785 K (Table A-17: 800.03 kJ/kg at 780 K, 821.95 at 800 K), some 144 K hotter than the compressed air, so this unit would gain from a regenerator (self-check 9). The same comparison at a turbine inlet temperature of 1400 K is in [[Gas Power Cycles]], Problems 2 and 3.

> [!example] Worked Example 4. Regenerative gas turbine plant (Sample Problem 4)
> In an open cycle regenerative gas turbine plant, air enters the compressor at 1 bar and 32 °C and leaves at 6.9 bar. The temperature at the end of the combustion chamber is 816 °C. The isentropic efficiencies of the compressor and the turbine are 0.84 and 0.85. The combustion efficiency is 90 % and the regenerator effectiveness 60 %. Determine (a) the thermal efficiency, (b) the air rate, (c) the work ratio *(Mallare Deck 5, slide 31; Agulan L5.0 PS, p. 12)*.
>
> **Basis.** Cold-air standard, $c_p = 1.005\ \text{kJ/kg·K}$ and $k = 1.4$ for air and gas; the fuel mass is neglected.
>
> **Given:** $T_1 = 305.15\ \text{K}$; $r_p = 6.9$; $T_3 = 1089.15\ \text{K}$; $e_C = 0.84$; $e_T = 0.85$; $e_{cc} = 0.90$; $e_{rg} = 0.60$
>
> $r_p^{(k-1)/k} = 6.9^{0.2857} = 1.73649$[^sp4-deck]
>
> **Compressor**
>
> $T_2 = T_1 r_p^{(k-1)/k} = (305.15)(1.73649) = 529.89\ \text{K}$
>
> $T_2' = T_1 + \dfrac{T_2 - T_1}{e_C} = 305.15 + \dfrac{224.74}{0.84} = 572.70\ \text{K}$
>
> **Turbine**
>
> $T_4 = \dfrac{T_3}{r_p^{(k-1)/k}} = \dfrac{1089.15}{1.73649} = 627.22\ \text{K}$
>
> $T_4' = T_3 - e_T(T_3 - T_4) = 1089.15 - (0.85)(461.93) = 696.51\ \text{K}$
>
> **Regenerator**
>
> $T_x = T_2' + e_{rg}(T_4' - T_2') = 572.70 + (0.60)(696.51 - 572.70) = 646.98\ \text{K}$
>
> $T_y = T_4' - (T_x - T_2') = 696.51 - 74.29 = 622.22\ \text{K}$
>
> **Work and heat per kg of air**
>
> $w_C' = c_p(T_2' - T_1) = (1.005)(572.70 - 305.15) = 268.88\ \text{kJ/kg}$
>
> $w_T' = c_p(T_3 - T_4') = (1.005)(1089.15 - 696.51) = 394.61\ \text{kJ/kg}$
>
> $w_{\text{net}} = 394.61 - 268.88 = 125.72\ \text{kJ/kg}$
>
> $q_{\text{air}} = c_p(T_3 - T_x) = (1.005)(1089.15 - 646.98) = 444.38\ \text{kJ/kg}$
>
> $q_{\text{fuel}} = \dfrac{q_{\text{air}}}{e_{cc}} = \dfrac{444.38}{0.90} = 493.75\ \text{kJ/kg of air}$
>
> **(a) Thermal efficiency**
>
> $e_t = \dfrac{w_{\text{net}}}{q_{\text{fuel}}} = \dfrac{125.72}{493.75} = 25.46\ \%$
>
> **(b) Air rate**
>
> $\text{Air rate} = \dfrac{3600}{w_{\text{net}}} = \dfrac{3600}{125.72} = 28.63\ \text{kg/kWh}$
>
> **(c) Work ratio**
>
> $\text{Work ratio} = \dfrac{w_{\text{net}}}{w_T'} = \dfrac{125.72}{394.61} = 0.3186$
>
> > [!success] Answer
> > (a) $e_t = 25.5\ \%$; (b) air rate = 28.63 kg/kWh; (c) work ratio = 0.319.
>
> ![[9.9-10-regenerative-cycle-ts-worked-example.webp|600]]
> *The cycle of this example on the T–s diagram: actual compression 1–2′ and expansion 3–4′ beside the isentropic 1–2s and 3–4s; the regenerator heats the air 2′–x with the exhaust 4′–y; the fuel heats the air x–3.*
>
> Without the regenerator the fuel would have to heat the air from 572.70 K: $q_{\text{fuel}} = (1.005)(1089.15 - 572.70)/0.90 = 576.70\ \text{kJ/kg}$, and $e_t = 125.72/576.70 = 21.8\ \%$. The regenerator of 60 % effectiveness raises the efficiency by 3.7 points without changing the work. The heat rate is $3600/0.2546 = 14{,}140\ \text{kJ/kWh}$, and the back work ratio $1 - 0.3186 = 68.1\ \%$, typical of a low-temperature, low-pressure-ratio machine.

> [!example] Worked Example 5. Ideal Brayton cycle from a few temperatures (ALCO, Gas Turbine Nos. 1 to 4, 7 to 9, pp. 188 to 194)
> **Basis.** Air-standard, $c_p = 1.0$ kJ/kg·K, $k = 1.4$, so $(k-1)/k = 0.2857$ and $T_2/T_1 = T_3/T_4 = r_p^{0.2857}$.
>
> **No. 1.** Pressure ratio 12. $\eta = 1 - r_p^{-0.2857} = 1 - 12^{-0.2857} = 0.5083$ (choice B, 50.83 %).
>
> **No. 2.** The air leaves the high-temperature exchanger at 850 °C and the turbine at 310 °C. With $T_3 = 1123$ K and $T_4 = 583$ K:
>
> $\eta = 1 - \dfrac{T_4}{T_3} = 1 - \dfrac{583}{1123} = 0.4808$
>
> The key finds $r_p = (1123/583)^{3.5} = 9.919$ first and then $\eta = 1 - 9.919^{-0.2857} = 0.4808$; the shortcut $1 - T_4/T_3$ gives the same figure in one line (choice C, 48.08 %).
>
> **No. 3.** $r_p = 8$, $T_1 = 298$ K, $T_3 = 1373$ K. $T_2 = 298(8)^{0.2857} = 539.8$ K; $T_4 = 1373/8^{0.2857} = 758.0$ K.
>
> $w_C = 539.8 - 298 = 241.8$; $\quad w_T = 1373 - 758.0 = 615.0$; $\quad w_{net} = 615.0 - 241.8 = 373.2\ \text{kJ/kg}$ (choice A, 373.24).
>
> **No. 4.** Net power 100 kW; $T_1 = 303$ K, $T_3 = 1023$ K, $T_4 = 573$ K. From $T_2/T_1 = T_3/T_4$: $T_2 = 303(1023/573) = 541.0$ K.
>
> $w_{net} = (1023 - 573) - (541.0 - 303) = 450 - 238.0 = 212.0\ \text{kJ/kg}$; $\quad \dot m = \dfrac{100}{212.0} = 0.4716\ \text{kg/s} = 1698\ \text{kg/h}$
>
> **Nos. 7 and 8.** No. 7: $r_p = 8$, 20 °C to 1000 °C, heat input 200 kW: $T_2 = 293(8)^{0.2857} = 530.8$ K, $\dot m = 200/(1273 - 530.8) = 0.2695\ \text{kg/s} = 970\ \text{kg/h}$. No. 8: turbine inlet 1167 K at $r_p = 10$, turbine output 11,190 kW: $T_4 = 1167/10^{0.2857} = 604.4$ K, $\dot m = 11{,}190/(1167 - 604.4) = 19.89\ \text{kg/s}$.
>
> **No. 9.** $r_p = 10$, $T_1 = 300$ K, $T_3 = 1350$ K: the ideal efficiency is $1 - 10^{-0.2857} = 48.2\ \%$, regardless of $T_3$.
>
> > [!success] Answer
> > No. 1: 50.83 %. No. 2: 48.08 %. No. 3: 373.2 kJ/kg. No. 4: 1698 kg/h. No. 7: 970 kg/h. No. 8: 19.9 kg/s. No. 9: 48.2 % (choice A).[^gt9]

> [!example] Worked Example 6. Compressor efficiency from its actual work (ALCO, Gas Turbine Nos. 5 and 6, p. 191)
> An actual compressor requires 300 kJ/kg of work to quadruple the inlet pressure; the inlet temperature is 100 °C ($T_1 = 373$ K). Find the exit temperature and the compressor efficiency.
>
> **Exit temperature.** The actual work sets the actual rise: $w_C' = c_p(T_2' - T_1)$, so $T_2' = 373 + 300/1.0 = 673\ \text{K}$ (choice D).
>
> **Efficiency.** $T_{2s} = 373(4)^{0.2857} = 554.3\ \text{K}$; $\quad w_C = 554.3 - 373 = 181.3\ \text{kJ/kg}$
>
> $\eta_C = \dfrac{w_C}{w_C'} = \dfrac{181.3}{300} = 0.6043$
>
> > [!success] Answer
> > $T_2' = 673$ K (No. 5); $\eta_C = 60.4\ \%$ (No. 6, choice C).

> [!example] Worked Example 7. Real Brayton cycle with a pressure drop (ALCO, Gas Turbine No. 10, p. 194)
> Air enters the compressor at 27 °C and 100 kPa; $r_p = 10$; the maximum temperature is 1350 K. The compressor and turbine efficiencies are 85 % each, and there is a 27 kPa drop between the compressor discharge and the turbine inlet. Find the cycle efficiency per kilogram of air.
>
> **Compressor.** $T_{2s} = 300(10)^{0.2857} = 579.2\ \text{K}$; $\quad T_2' = 300 + \dfrac{579.2 - 300}{0.85} = 628.5\ \text{K}$; $\quad w_C' = 328.5\ \text{kJ/kg}$
>
> **Turbine.** The turbine inlet is at $P_3 = 1000 - 27 = 973$ kPa, so the turbine pressure ratio is 9.73, not 10:
>
> $T_{4s} = 1350\left(\dfrac{100}{973}\right)^{0.2857} = 704.7\ \text{K}$; $\quad T_4' = 1350 - 0.85(1350 - 704.7) = 801.5\ \text{K}$; $\quad w_T' = 548.5\ \text{kJ/kg}$
>
> **Cycle.** $w_{net} = 548.5 - 328.5 = 220.0\ \text{kJ/kg}$; $\quad q_A = 1350 - 628.5 = 721.5\ \text{kJ/kg}$ (heat is added from the **actual** compressor exit)
>
> $\eta = \dfrac{220.0}{721.5} = 0.3049$
>
> > [!success] Answer
> > $\eta = 30.5\ \%$: choice C (30.50 %). The key prints 30.38 %, from a subtraction slip.[^gt10]

> [!example] Worked Example 9. Real cycle from a volume flow, with the key's slip corrected (ALCO, Gas Turbine No. 13, ME Board October 1995, pp. 197 to 198)
> Air enters a gas turbine compressor at 100 kPa and 300 K at 5 m³/s. The compressor pressure ratio is 10 and its isentropic efficiency 85 %. The turbine inlet is at 950 kPa and 1400 K; the turbine efficiency is 88 % and the exit pressure 100 kPa. Find the cycle thermal efficiency.
>
> **Mass flow.** $\dot m = \dfrac{PV}{RT} = \dfrac{(100)(5)}{(0.287)(300)} = 5.807\ \text{kg/s}$
>
> **Compressor.** $T_{2s} = 579.2$ K; $\quad \dot W_C' = \dfrac{5.807(579.2 - 300)}{0.85} = 1907.6\ \text{kW}$; $\quad T_2' = 300 + \dfrac{279.2}{0.85} = 628.5\ \text{K}$
>
> **Turbine.** $T_{4s} = 1400\left(\dfrac{100}{950}\right)^{0.2857} = 735.8\ \text{K}$; $\quad \dot W_T' = 0.88(5.807)(1400 - 735.8) = 3394\ \text{kW}$
>
> **Net work and heat added**
>
> $\dot W_{net} = 3394 - 1908 = 1487\ \text{kW}$; $\quad \dot Q_A = \dot m\,c_p(T_3 - T_2') = 5.807(1400 - 628.5) = 4480\ \text{kW}$
>
> $\eta = \dfrac{1487}{4480} = 0.332$
>
> > [!success] Answer
> > $\eta = 33.2\ \%$. The key prints 31.19 % because it computes $Q_A$ from the isentropic exit $T_2 = 579$ K; none of the printed choices (42.06, 60.20, 31.89, 25.15) is 33.2 %; the nearest to the key's 31.19 % is C.[^gt13]

> [!example] Worked Example 10. Air flow rate from gross turbine power (ALCO Handouts PPE Day 3, p. 4)
> In an air-standard Brayton cycle the inlet temperature and pressure are 20 °C and 101.325 kPa. The turbine inlet conditions are 1200 kPa and 900 °C. Determine the air flow rate if the turbine produces 12 MW *(ALCO Handouts PPE Day 3, p. 4)*.
>
> **Basis.** Ideal air-standard Brayton cycle, ALCO constants $c_p = 1.0\ \text{kJ/kg}\cdot\text{K}$ and $k = 1.4$. Note the wording: "the turbine produces 12 MW" refers to the **gross turbine power** $\dot W_T = 12{,}000\ \text{kW}$, rather than net plant output $\dot W_{\text{net}}$.
>
> **Pressure ratio and isentropic turbine exit**
>
> $r_p = \dfrac{P_3}{P_4} = \dfrac{1200}{101.325} = 11.8431$
>
> $T_3 = 900 + 273 = 1173\ \text{K}$
>
> $T_4 = \dfrac{T_3}{r_p^{(k-1)/k}} = \dfrac{1173}{11.8431^{0.285714}} = \dfrac{1173}{2.02629} = 578.89\ \text{K}$
>
> **Turbine specific work and air mass flow rate**
>
> $w_T = c_p(T_3 - T_4) = (1.0)(1173 - 578.89) = 594.11\ \text{kJ/kg}$
>
> $\dot m_a = \dfrac{\dot W_T}{w_T} = \dfrac{12{,}000\ \text{kW}}{594.11\ \text{kJ/kg}} = 20.20\ \text{kg/s}$
>
> > [!success] Answer
> > $\dot m_a = 20.20\ \text{kg/s}$ (Choice B in ALCO Day 3; using $c_p = 1.005$ gives $20.10\ \text{kg/s}$). Had the 12 MW been net cycle power instead of gross turbine power, $w_{\text{net}} = 293.41\ \text{kJ/kg}$ would have required $40.90\ \text{kg/s}$ (more than double) because the compressor absorbs half of the turbine work.

> [!example] Worked Example 11. Split-shaft (double-shaft) gas turbine with a free power turbine (based on Labra p. 36)
> A double-shaft gas turbine plant draws 25 kg/s of air at 100 kPa and 300 K and compresses it through a pressure ratio of 8 with a compressor isentropic efficiency of 85 %. Combustion heats the gas to 1250 K at constant pressure (800 kPa). The gas-generator turbine ($e_{\text{CT}} = 88\%$) drives only the compressor, and the separate free power turbine ($e_{\text{PT}} = 88\%$) expands the gas to 100 kPa to drive the load. Neglecting fuel mass and pressure drops ($c_p = 1.005\ \text{kJ/kg}\cdot\text{K}$, $k = 1.4$), determine (a) the pressure and temperature entering the free power turbine, (b) the net power output, and (c) the cycle thermal efficiency.
>
> **Basis.** Cold-air standard ($c_p = 1.005\ \text{kJ/kg}\cdot\text{K}$, $k = 1.4$); gas-generator shaft balance $w_{\text{CT}}' = w_C'$; free power turbine delivers $w_{\text{net}}' = w_{\text{PT}}'$.
>
> **Compressor (states 1 to 2')**
>
> $T_{2s} = T_1 r_p^{(k-1)/k} = (300)(8^{0.285714}) = (300)(1.81145) = 543.43\ \text{K}$
>
> $T_2' = T_1 + \dfrac{T_{2s} - T_1}{e_C} = 300 + \dfrac{543.43 - 300}{0.85} = 586.39\ \text{K}$
>
> $w_C' = c_p(T_2' - T_1) = (1.005)(586.39 - 300) = 287.83\ \text{kJ/kg}$
>
> **(a) Gas-generator turbine (states 3 to 4')**
>
> Because $w_{\text{CT}}' = w_C'$ and $c_p$ is constant, the actual temperature drop across the gas-generator turbine equals the actual compressor temperature rise:
>
> $T_4' = T_3 - (T_2' - T_1) = 1250 - 286.39 = 963.61\ \text{K}$
>
> From the gas-generator turbine efficiency $e_{\text{CT}} = (T_3 - T_4')/(T_3 - T_{4s})$:
>
> $T_{4s} = T_3 - \dfrac{T_3 - T_4'}{e_{\text{CT}}} = 1250 - \dfrac{286.39}{0.88} = 924.55\ \text{K}$
>
> $P_4 = P_3\left(\dfrac{T_{4s}}{T_3}\right)^{k/(k-1)} = (800)\left(\dfrac{924.55}{1250}\right)^{3.5} = (800)(0.34800) = 278.40\ \text{kPa}$
>
> **(b) Free power turbine (states 4' to 5') and net power**
>
> $T_{5s} = T_4'\left(\dfrac{P_5}{P_4}\right)^{(k-1)/k} = (963.61)\left(\dfrac{100}{278.40}\right)^{0.285714} = (963.61)(0.74636) = 719.20\ \text{K}$
>
> $T_5' = T_4' - e_{\text{PT}}(T_4' - T_{5s}) = 963.61 - (0.88)(963.61 - 719.20) = 748.53\ \text{K}$
>
> $w_{\text{net}}' = w_{\text{PT}}' = c_p(T_4' - T_5') = (1.005)(963.61 - 748.53) = 216.15\ \text{kJ/kg}$
>
> $\dot W_{\text{net}}' = \dot m_a w_{\text{net}}' = (25)(216.15) = 5403.7\ \text{kW} = 5.40\ \text{MW}$
>
> **(c) Thermal efficiency**
>
> $q_A = c_p(T_3 - T_2') = (1.005)(1250 - 586.39) = 666.92\ \text{kJ/kg}$
>
> $e_t = \dfrac{w_{\text{net}}'}{q_A} = \dfrac{216.15}{666.92} = 32.41\%$
>
> > [!success] Answer
> > (a) $P_4 = 278.4\ \text{kPa}$, $T_4' = 963.6\ \text{K}$; (b) $\dot W_{\text{net}}' = 5.40\ \text{MW}$; (c) $e_t = 32.4\%$.

### 7.6 Pressure ratio and turbine inlet temperature

![[9.9-11-efficiency-and-work-vs-pressure-ratio.webp|750]]
*Thermal efficiency and net work per kilogram of air of a simple-cycle gas turbine with real compressor and turbine, against pressure ratio, for three turbine inlet temperatures; the dots mark the maxima. The dashed line is the ideal Brayton efficiency.*

Two governing design trade-offs stand out in the plot above:

1. **With real machines the efficiency has a maximum** at a finite pressure ratio, unlike the ideal Brayton cycle, whose efficiency rises without limit. At high pressure ratios the compressor work grows until the net work, a small difference between two large works, shrinks to nothing.
2. **A higher turbine inlet temperature raises both the efficiency and the work**, and moves both optima to higher pressure ratios. The net work per kilogram doubles between 1100 K and 1500 K, which halves the air flow, and the size of the machine, for a given output. This is why the history of the gas turbine is largely a history of turbine inlet temperature, raised by better alloys, coatings and blade cooling.

The pressure ratio of maximum work is lower than that of maximum efficiency. Heavy-duty units are designed between the two, at pressure ratios of about 12 to 24; aeroderivatives, at 25 to 40, favour efficiency.

> [!tip] Quick fact
> With real machines, efficiency has a maximum at a finite pressure ratio; a higher turbine inlet temperature raises both efficiency and work.

### 7.7 Typical figures

Capote & Mandawe give nine figures to remember for gas turbines *(p. 348)*; they are set out below with the values of current machines.

| | Capote & Mandawe | Current heavy-duty machines |
|---|---|---|
| 1. Temperature of the gas entering the expander (turbine inlet) | 1200 to 1290 °C | about 1300 to 1600 °C (F-, H- and J-class units) |
| 2. Exhaust temperature | 540 to 590 °C | about 550 to 650 °C |
| 3. Exhaust flow of heavy-duty turbines per 100 MW | 240 to 250 kg/s | about 180 to 250 kg/s |
| 4. Share of turbine power used by the compressor | 50 to 75 % | about 50 to 60 % |
| 5. Temperature of the air entering the turbine | 650 to 1000 °C; maximum by metallurgy 1700 K[^lucky-5] | |
| 6. Simple-cycle efficiency, heavy-duty | 34 to 36 % | about 38 to 44 % |
| 7. Efficiency of aeroderivative units | up to 42 % | up to about 45 % |
| 8. Back work ratio | 50 to 75 % | same as item 4 |
| 9. Actual regenerator effectiveness | rarely above 75 % | recuperators in small units reach about 85 to 90 % |

*The values in the last column are approximate ranges for machines in service in the 2020s and are given for orientation; board answers use Capote & Mandawe's figures.*

**Effect of the ambient temperature.** Since the compressor draws a fixed volume of air, a hot day lowers the air density and the mass flow, and raises the compressor work per kilogram. A simple-cycle gas turbine loses roughly 0.5 to 1 % of its output for each degree Celsius rise in intake temperature (self-check 4), which is why the rated (ISO) output is quoted at 15 °C and why plants in the tropics cool their intake air.

> [!tip] Quick fact
> Output falls on a hot day: less dense air and more compressor work per kilogram.

---
## 8. Self-checks

> [!question]- 1. Why does a gas turbine need a starting motor, when a steam turbine does not?
> > [!success]- Answer
> > A steam turbine receives its working fluid already at high pressure from the boiler. A gas turbine must make its own high-pressure air with its own compressor, which absorbs most of the turbine's output. Until the shaft turns fast enough for the compressor to deliver air at the design pressure (the coming-in speed), the turbine cannot produce enough work to drive the compressor, so an outside source must turn the shaft first.

> [!question]- 2. Why does the efficiency of an open-cycle gas turbine fall so quickly at part load?
> > [!success]- Answer
> > A single-shaft generator unit runs at constant speed, so its compressor draws nearly the same air and absorbs nearly the same work at all loads. The load is reduced by burning less fuel, which lowers the turbine inlet temperature and the turbine work. The net work, the small difference between turbine and compressor work, falls much faster than the fuel, and the efficiency drops.

> [!question]- 3. A gas turbine of 36 % efficiency exhausts to an HRSG that recovers 80 % of the heat it rejects, for a steam cycle of 33 % efficiency. What is the combined efficiency?
> > [!success]- Answer
> > $e_{cc} = e_{GT} + e_{ST}\,e_{HRSG}(1 - e_{GT}) = 0.36 + (0.33)(0.80)(0.64) = 0.36 + 0.169 = 52.9\ \%$.

> [!question]- 4. The plant of Worked Example 4 takes in air at 15 °C instead of 32 °C, with the same volume flow and the same turbine inlet temperature. By how much does its output change?
> > [!success]- Answer
> > $T_2' = 288.15 + (288.15)(0.73649)/0.84 = 540.79\ \text{K}$; $w_C' = (1.005)(252.64) = 253.90\ \text{kJ/kg}$; $w_T'$ is unchanged at 394.61 kJ/kg; $w_{\text{net}} = 140.71\ \text{kJ/kg}$. The air density rises from $101.325/(0.287 \times 305.15) = 1.1570$ to $1.2252\ \text{kg/m}^3$. Output ratio $= (140.71)(1.2252)/[(125.72)(1.1570)] = 1.185$: 18.5 % more output for 17 °C cooler air, about 1.1 % per degree.

> [!question]- 5. In Worked Example 4, what efficiency would an ideal regenerator (effectiveness 1) give?
> > [!success]- Answer
> > $T_x = T_4' = 696.51\ \text{K}$; $q_{\text{fuel}} = (1.005)(1089.15 - 696.51)/0.90 = 438.45\ \text{kJ/kg}$; $e_t = 125.72/438.45 = 28.7\ \%$, against 25.5 % with 60 % effectiveness and 21.8 % with none.

> [!question]- 6. Why does a closed-cycle gas turbine keep its efficiency at part load, when an open-cycle one does not?
> > [!success]- Answer
> > The closed cycle reduces its load by lowering the pressure level (and so the mass) of the circulating gas, while the pressure ratio, the temperatures and the velocities stay nearly the same. Every kilogram of gas then goes through the same cycle as at full load, with the same efficiency. The open cycle must reduce its turbine inlet temperature instead, which moves the whole cycle away from its design point.

> [!question]- 7. A heavy-duty gas turbine has a back work ratio of 55 % and a turbine output of 600 MW. What is its net output, and what would it become if the compressor efficiency fell so that the compressor needed 5 % more work?
> > [!success]- Answer
> > Compressor $= (0.55)(600) = 330\ \text{MW}$; net $= 270\ \text{MW}$. With 5 % more compressor work: $346.5\ \text{MW}$, net $253.5\ \text{MW}$, 6.1 % less. A small loss in the compressor becomes a larger loss in the net output, which is why compressor washing (removing fouling) is a routine gas turbine maintenance task.

> [!question]- 8. Worked Examples 1 and 2 burn the same fuel at the same fuel-air ratio. Why is the turbine inlet temperature about 84 K lower in Example 2, and why is its efficiency lower too?
> > [!success]- Answer
> > The fuel supplies 661.53 kJ per kg of air in both. With the air table this raises the enthalpy from 579.87 to about 1223 kJ/kg, but the average specific heat between 574 K and 1153 K is $(1223.05 - 579.87)/(1153.26 - 574.09) = 1.11\ \text{kJ/kg·K}$, not 1.005, so the temperature rise is smaller: 1153 K against 1237 K. The ratio $k$ is also smaller at high temperature, so the expansion through the same pressure ratio cools the gas less in proportion, the exhaust carries a larger share of the heat, and the efficiency falls from 48.2 % to 46.6 %.

> [!question]- 9. Would a regenerator help the unit of Worked Example 3? And the ideal unit of Worked Example 2?
> > [!success]- Answer
> > In Example 3 the compressed air leaves at 640.5 K and the exhaust at about 785 K, a difference of about 144 K, so a regenerator can return a useful amount of heat. In Example 2 the ideal compressor delivers air at 574.1 K and the ideal turbine exhausts at 635.1 K, only 61 K hotter, so the gain is much smaller. Poorer machines raise the exhaust temperature and lower the efficiency, which also makes regeneration more worthwhile; a higher pressure ratio does the opposite.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Every quantitative gas turbine problem on the Philippine ME board falls into one of five calculation patterns. Identify the pattern in the first 10 seconds, then run the matching calculator sequence.

### Pattern 1: Ideal Brayton Cycle Shortcuts (Cold-Air Standard)

**Spot it.** Ideal air-standard cycle, constant $c_p$ and $k = 1.4$, asking for $\eta$, $r_p$, $w_{\text{net}}$, or $\dot m_a$ from only two or three temperatures (ALCO Nos. 1 to 4, 7 to 9; Day 3 problem).

**3-Minute Steps.**
  1. Convert all temperatures to **Kelvin** ($\text{K} = {}^\circ\text{C} + 273$ or $+ 273.15$).
  2. If $r_p$ is given, compute the temperature ratio factor $x = r_p^{(k-1)/k} = r_p^{0.285714}$ once and store it in calculator memory.
  3. Find missing temperatures using $T_2 = T_1 x$ and $T_4 = T_3 / x$, or directly from $T_2/T_1 = T_3/T_4$.
  4. Efficiency in one line: $\eta = 1 - 1/x = 1 - T_1/T_2 = 1 - T_4/T_3$.
  5. Mass flow from power: $\dot m = \dot W_{\text{net}} / w_{\text{net}}$ (or $\dot W_T / w_T$ if **gross turbine power** is stated); from volume flow: $\dot m = P\dot V/(RT)$ with $R = 0.287\ \text{kJ/kg}\cdot\text{K}$.

**Traps & conventions.** ALCO uses $c_p = 1.0$, Çengel/Mallare use $1.005$, and Summarized uses $1.0062\ \text{kJ/kg}\cdot\text{K}$; efficiencies are unaffected and works shift by $\le 0.5\%$. Watch whether given MW is net plant power or gross turbine power (Worked Example 10).

**Sanity check.** Ideal Brayton efficiency for $r_p = 8$ to $12$ lies between **45 % and 51 %**; back work ratio lies between **35 % and 55 %**.

### Pattern 2: Actual Cycle with Machine Efficiencies and Combustor Pressure Drop

**Spot it.** Compressor efficiency $e_C$, turbine efficiency $e_T$, and optionally a combustor pressure loss $\Delta P$ or given turbine inlet pressure $P_3 < P_2$ (ALCO Nos. 5, 6, 10, 13).

**3-Minute Steps.**
  1. Compressor: $T_{2s} = T_1 r_p^{0.285714}$, then **divide** by $e_C$: $T_2' = T_1 + (T_{2s} - T_1)/e_C$, and $w_C' = c_p(T_2' - T_1)$.
  2. Turbine pressure ratio: if $\Delta P$ is given, set $P_3 = r_p P_1 - \Delta P$ and $r_{p,T} = P_3/P_4$ (smaller than $r_p$).
  3. Turbine: $T_{4s} = T_3 / r_{p,T}^{0.285714}$, then **multiply** by $e_T$: $T_4' = T_3 - e_T(T_3 - T_{4s})$, and $w_T' = c_p(T_3 - T_4')$.
  4. Heat added from the **actual** compressor exit: $q_A = c_p(T_3 - T_2')$ (or $q_{\text{fuel}} = q_A / e_{cc}$ if combustor efficiency is given).
  5. Thermal efficiency: $e_t = (w_T' - w_C') / q_{\text{fuel}}$.

**Traps & conventions.** Never divide by $e_T$ or multiply by $e_C$; never compute $q_A$ from the isentropic $T_{2s}$ (ALCO No. 13 key error). If actual compressor work $w_C'$ is given directly, $T_2' = T_1 + w_C'/c_p$ immediately.

**Sanity check.** Actual simple-cycle efficiency with 80 to 88 % machines drops sharply to **20 to 35 %**, and BWR climbs to **55 to 75 %**.

### Pattern 3: Variable Specific Heats (Air Table A-17) with Fuel Mass Included

**Spot it.** Prompt states "consider the variation of specific heat with temperature" and gives $F/A$ and $Q_h$ (Mallare Sample Problems 2 and 3; Worked Examples 2 and 3).

**3-Minute Steps.**
  1. Look up $h_1$ and $P_{r1}$ at $T_1$; compute $P_{r2} = P_{r1} r_p$ and interpolate $h_2$ (and $h_2' = h_1 + (h_2 - h_1)/e_C$ if actual).
  2. Combustor balance with fuel mass: $h_3 = [h_2' + e_{cc}(F/A)Q_h] / (1 + F/A)$. Interpolate $T_3$ and $P_{r3}$ from $h_3$.
  3. Turbine expansion: $P_{r4} = P_{r3}/r_p$, interpolate $h_4$, then $w_T' = (1 + F/A)\,e_T(h_3 - h_4)$.
  4. Net work per kg of air: $w_{\text{net}}' = w_T' - w_C'$; air flow $\dot m_a = \dot W_{\text{net}}'/w_{\text{net}}'$; efficiency $e_t = w_{\text{net}}'/[(F/A)Q_h]$.

**Traps & conventions.** $P_r$ is **relative pressure** (dimensionless), never critical pressure. When $F/A$ is fixed in a real cycle, state 3 MUST be computed from $h_2'$, not $h_2$.

**Sanity check.** For the same fuel input, Air Table A-17 gives a lower $T_3$ (by ~80 K) and 1 to 2 points lower efficiency than cold-air standard.

### Pattern 4: Regenerative and Split-Shaft Gas Turbine Cycles

**Spot it.** Mentions regenerator/recuperator effectiveness $e_{rg}$ (Worked Example 4), or a double-shaft / gas-generator + free power turbine arrangement (Worked Example 11).

**3-Minute Steps.**
  - *Regenerative:* First verify $T_4' > T_2'$. Compute preheated air exit $T_x = T_2' + e_{rg}(T_4' - T_2')$. Work terms $w_C'$ and $w_T'$ do not change; only heat added shrinks to $q_{\text{air}} = c_p(T_3 - T_x)$ and $q_{\text{fuel}} = q_{\text{air}}/e_{cc}$.
  - *Split-shaft:* Set $T_3 - T_4' = T_2' - T_1$ (from $W_{\text{CT}}' = W_C'$), back-solve $T_{4s} = T_3 - (T_3 - T_4')/e_{\text{CT}}$ and $P_4 = P_3(T_{4s}/T_3)^{k/(k-1)}$, then expand from $(P_4, T_4')$ to $P_5$ in the free power turbine to get $w_{\text{net}}' = w_{\text{PT}}'$.

**Traps & conventions.** Air rate is $3600/w_{\text{net}}$ (kg/kWh) and heat rate is $3600/e_t$ (kJ/kWh). Regeneration **hurts** efficiency if $T_2' > T_4'$ (high $r_p$).

**Sanity check.** A 60 to 75 % effective regenerator at low $r_p$ ($6$ to $8$) lifts efficiency by **3 to 6 percentage points** with zero change in net work.

### Pattern 5: Combustor Efficiency with Kinetic Energy and Combined-Cycle Efficiency

**Spot it.** Combustor inlet/exit velocities $V_1, V_2$ given in m/s (Worked Example 8), or gas turbine + steam turbine efficiencies given for a CCGT plant (Section 6, Self-check 3).

**3-Minute Steps.**
  - *Combustor with KE:* $\eta_{cc} = \dfrac{c_p(T_2 - T_1) + (V_2^2 - V_1^2)/2000}{(F/A)\,Q_h}$. Divide $\Delta V^2$ by **2000** (not 2) to convert $\text{m}^2/\text{s}^2$ to $\text{kJ/kg}$.
  - *Combined cycle:* $e_{cc} = e_{GT} + e_{ST}\,e_{HRSG}(1 - e_{GT})$ (set $e_{HRSG} = 1$ when full exhaust recovery is assumed).

**Traps & conventions.** Forgetting the factor of 1000 in the kinetic energy term produces an absurd efficiency over 1000 %. Watch for the ALCO No. 12 misprint ($227\ ^\circ\text{C}$ vs. $277\ ^\circ\text{C}$).

**Sanity check.** Modern combustors run 98 to 99.5 % (older board items ~80 to 90 %); CCGT efficiency sits between **50 % and 62 %** (always higher than either standalone cycle).

---

## Appendix A. Formula sheet

| Quantity | Formula | Units |
|---|---|---|
| Pressure ratio | $r_p = P_2/P_1 = P_3/P_4$ | |
| Isentropic temperatures (cold air) | $T_2 = T_1 r_p^{(k-1)/k}$; $T_4 = T_3/r_p^{(k-1)/k}$ | K |
| Isentropic states (air table) | $P_{r2} = P_{r1}r_p$; $P_{r4} = P_{r3}/r_p$ | |
| Gas flow | $\dot m_g = \dot m_a + \dot m_f = \dot m_a(1 + F/A)$ | kg/s |
| Compressor work | $W_C = \dot m_a(h_2 - h_1) = \dot m_a c_{pa}(T_2 - T_1)$; actual $W_C/e_C$ | kW |
| Heat supplied by fuel | $Q_f = \dot m_f Q_h = \dot m_a (F/A) Q_h$ | kW |
| Combustor balance | $\dot m_a[(1 + F/A)h_3 - h_2] = e_{cc}\,\dot m_f Q_h$ | kW |
| Turbine work | $W_T = \dot m_g(h_3 - h_4) = \dot m_a(1 + F/A)c_{pg}(T_3 - T_4)$; actual $e_T W_T$ | kW |
| Compressor efficiency | $e_C = (T_2 - T_1)/(T_2' - T_1)$ | |
| Turbine efficiency | $e_T = (T_3 - T_4')/(T_3 - T_4)$ | |
| Net work | $W_{\text{net}}' = W_T' - W_C' - W_{\text{aux}}$ | kW |
| Thermal efficiency | $e_t' = W_{\text{net}}'/Q_f$; overall $e_o = EP/Q_f$ | |
| Ideal Brayton efficiency | $1 - 1/r_p^{(k-1)/k}$ | |
| Combustor efficiency | $e_{cc} = Q_{\text{air}}/Q_{\text{fuel}}$ | |
| Back work ratio | $\text{BWR} = W_C'/W_T'$ | |
| Work ratio | $W_{\text{net}}/W_T = 1 - \text{BWR}$ | |
| Air rate | $3600/w_{\text{net}}$ | kg/kWh |
| Net plant heat rate | $3600/e_o$ | kJ/kWh |
| Regenerator effectiveness | $e_{rg} = (T_x - T_2)/(T_4 - T_2)$; $T_x - T_2 = T_4 - T_y$ (Mallare: $x = 5$, $y = 6$) | |
| Closed cycle, cold air | $Q_A = \dot m c_p(T_3 - T_2)$; $Q_R = \dot m c_p(T_4 - T_1)$; $W_{\text{net}} = Q_A - Q_R$ | kW |
| Actual states, air table | $h_2' = h_1 + (h_2 - h_1)/e_C$; $h_4' = h_3 - e_T(h_3 - h_4)$ | kJ/kg |
| Combined cycle | $e_{cc} = e_{GT} + e_{ST}(1 - e_{GT})$ (all rejected heat recovered); with HRSG recovery $e_{HRSG}$: $e_{GT} + e_{ST}e_{HRSG}(1 - e_{GT})$ | |
| Optimum pressure ratio (max net work) | $r_{p,\text{opt}} = (T_3/T_1)^{k/[2(k-1)]}$, giving $T_2 = T_4 = \sqrt{T_1 T_3}$ | |
| Optimum two-stage intercooler pressure | $P_i = \sqrt{P_1 P_{\max}}$ (equal stage ratios $\sqrt{r_p}$) | kPa |
| Split-shaft (double-shaft) balance | $W_{\text{CT}}' = W_C'$; $W_{\text{net}}' = W_{\text{PT}}'$; $e_t = W_{\text{PT}}'/Q_A$ | kW |
| Combustor efficiency with kinetic energy | $\eta_{cc} = \dfrac{c_p(T_{\text{out}} - T_{\text{in}}) + (V_{\text{out}}^2 - V_{\text{in}}^2)/2000}{(F/A)\,Q_h}$ | |

Constants: air $c_p = 1.005\ \text{kJ/kg·K}$, $c_v = 0.718\ \text{kJ/kg·K}$, $k = 1.4$, $R = 0.287\ \text{kJ/kg·K}$ (Capote & Mandawe and ALCO take $c_p = 1.0$; *PIPE Reviewer - Summarized* takes $c_p = 1.0062$).

> [!tip] Pressure drop between compressor and turbine
> With a combustor pressure drop $\Delta P$, the turbine pressure ratio is $(r_p P_1 - \Delta P)/P_4$, smaller than $r_p$ *(ALCO No. 10)*.

---

## Appendix B. Board traps

1. **The gas through the turbine includes the fuel:** $\dot m_g = \dot m_a(1 + F/A)$.
2. **Compressor efficiency divides the ideal work; turbine efficiency multiplies it.**
3. **Heat supplied is the fuel's heating value times the fuel flow;** the air receives $e_{cc}$ of it.
4. **$P_r$ is the relative pressure,** read from the air table against temperature.
5. **Back work ratio is compressor work over turbine work;** work ratio is net over turbine work; they add to 1.
6. **Air rate is kg of air per kWh of net work,** $3600/w_{\text{net}}$.
7. **Open cycle: part-load efficiency falls rapidly; closed cycle: load by pressure level, efficiency maintained.**
8. **Regeneration needs the exhaust hotter than the compressed air ($T_4 > T_2$);** it is effective at low pressure ratios and loses its margin as $r_p$ rises.
9. **Intercooling and reheating raise the work; with regeneration they raise the efficiency.**
10. **Gas turbines are not self-starting.**
11. **With real machines, efficiency has a maximum at a finite pressure ratio;** a higher turbine inlet temperature raises both efficiency and work.
12. **Output falls on a hot day:** less dense air and more compressor work per kilogram.
13. **Combined cycle: gas turbine topping, steam bottoming, HRSG between them.**
14. **State the basis.** "Assume constant specific heats" means the cold-air standard; "consider the variation of specific heat" means the air table. The same unit gives 48.2 % and 46.6 %.
15. **With the fuel-air ratio fixed, find state 3 from the actual compressor exit $h_2'$,** not the isentropic one; a poorer compressor raises the turbine inlet temperature.
16. **CCGT** normally means combined cycle gas turbine; Mallare's deck uses it for the closed cycle.
17. **Symbols:** $e_t$ is the thermal efficiency in Agulan and Mallare; the turbine efficiency is $e_T$ in Capote & Mandawe and $\eta_t$ in Mallare.
18. **ALCO uses $c_p = 1.0$ and $k = 1.4$** in every item; results agree with the $1.005$ cold-air basis to 0.5 % in works and exactly in efficiencies.
19. **Heat is added from the actual compressor exit $T_2'$,** not the isentropic $T_2$. ALCO No. 13's key forgets this and understates the efficiency (Worked Example 9).
20. **The pressure drop changes the turbine pressure ratio** (No. 10: 9.73, not 10) and so the turbine work.
21. **The statement of No. 12 prints 277 °C** for the combustor inlet but its key and its figure use 227 °C; with 277 °C the efficiency would be 74.7 %, which is not among the choices.
22. **A rounded or slipped $T_2$ moves a three-figure answer.** ALCO Nos. 9 and 10 use $T_2 = 579.6$ K where 579.2 K is correct; No. 9 reaches 48.06 % where the ideal-cycle formula gives 48.20 % at once.
23. **Gross turbine power vs. net plant power:** When a problem says "the turbine produces 12 MW" (ALCO Day 3, Worked Example 10), divide by $w_T$ rather than $w_{\text{net}}$; confusing the two doubles the mass flow rate.
24. **Split-shaft gas turbine balance:** The gas-generator turbine produces only the compressor work ($W_{\text{CT}}' = W_C'$), so the net plant output equals the free power turbine work alone ($W_{\text{net}}' = W_{\text{PT}}'$).

---

## Appendix C. Source index

**Agulan, Lesson 5.0 Gas Turbine Power Plant (35 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 to 2 | Title; final topics | Not used (title and course outline) |
| 3 | Learning objectives | Overview |
| 4 | Gas turbine power plant | §1 |
| 5 | Gas turbine (figure) | §1 (figure 9.9-01) |
| 6 | Basic principle (energy conversion) | §1 |
| 7 | Working principle | §1; footnote mixture-compressed |
| 8 | Gas turbine and piston engine (figure) | §1 (figure 9.9-02) |
| 9 | Fuels used | §1 |
| 10 to 11 | Brayton cycle (text and figure) | §7.1; cycle in [[Gas Power Cycles]] (figure 2.2-08) |
| 12 to 15 | Open cycle gas turbine; advantages and disadvantages | §2.1 (figure 9.9-03); footnote closed-fig |
| 16 to 19 | Closed cycle gas turbine; advantages and disadvantages | §2.2 (figure 9.9-04); footnote closed-fig |
| 20 to 21 | Regeneration | §3; analysis in [[Gas Power Cycles]] (figures 2.2-09, 2.2-10) |
| 22 | Layout of the gas turbine plant | §3 (figure 9.9-05) |
| 23 to 24 | Combined cycle gas turbine plant | §6 (figures 9.9-07, 9.9-08) |
| 25 to 29 | Main components | §4 (figure 9.9-06 from slide 26) |
| 30 | Types of gas turbine | §4.1 (figure 9.9-09) |
| 31 | Applications | §5 |
| 32 to 33 | Advantages and disadvantages | §5; footnotes speed-rpm, temp-2000 |
| 34 | Sample problems (title) | Not used; the problems are those of the handout |
| 35 | Closing slide | Not used |

**Agulan, Lesson 5.0 Problem Solving handout (12 pages)**

| Page | Content | Placed in |
|---|---|---|
| 1 | Objectives; introduction; basic and working principle | §1 |
| 2 | Typical layout; Brayton cycle | §1, §7.1 |
| 3 | Major components; advantages and disadvantages | §4, §5; footnotes speed-rpm, temp-2000 |
| 4 | Applications; open cycle, advantages and disadvantages | §2.1, §5 |
| 5 | Closed cycle, advantages and disadvantages | §2.2 |
| 6 to 7 | Air-standard analysis of the open cycle with the air table | §7.1; footnote pr-name |
| 8 to 9 | Cold-air-standard analysis | §7.1, §7.2 |
| 9 to 10 | Closed cycle analysis | §7.2; [[Gas Power Cycles]] |
| 10 to 11 | Actual cycle: compressor and turbine work, heat by fuel, net work, efficiencies, combustor efficiency, back work ratio | §7.4 |
| 11 to 12 | Ideal cycle with regenerator; regenerator effectiveness | §3, §7.4; [[Gas Power Cycles]] |
| 12 | Sample problems 1 to 4 | Problems 1 and 2: Worked Examples 1 and 2 (footnotes ps12-basis, ps1-fuel); problem 3: Worked Example 3; problem 4: Worked Example 4; textbook variant of problems 2 and 3 in [[Gas Power Cycles]] |

**Capote & Mandawe, Chapter 5 (pp. 345 to 348)**

| Page | Content | Placed in |
|---|---|---|
| 345 | Gas turbine sizes; air-standard plant and T–s diagram; isentropic relations | §1 (footnote capote-size); [[Gas Power Cycles]] |
| 346 | Compressor work, heat added, turbine work, net work, cycle efficiency; actual-cycle T–s diagram | §7.1; [[Gas Power Cycles]] |
| 347 | Actual cycle: ideal and actual compressor and turbine work, heat supplied, net work, thermal and overall efficiency, compressor efficiency | §7.4 |
| 348 | Combustor efficiency; net plant heat rate; nine points to remember | §7.4, §7.7; footnote lucky-5 |

**Mallare, 05 Gas Turbine Power Plant (37 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 | Title | Not used (title) |
| 2 | Presentation outline | Overview |
| 3 | Working principle; energy conversion; key characteristics | §1, §5 |
| 4 | Open cycle gas turbine, layout and components | §2.1 |
| 5 | Closed cycle gas turbine, layout and components | §2.2; footnote ccgt-closed |
| 6 | Brayton cycle, ideal and actual, on T–s and P–v diagrams | §7.1, §7.2; cycle in [[Gas Power Cycles]] |
| 7 | Analysis methods: constant and variable specific heats | §7.2 (figure 9.9-12) |
| 8 | Cold-air-standard equations | §7.1, §7.2 |
| 9 | Air-standard (variable specific heat) equations | §7.1 |
| 10 | Closed cycle analysis | §7.2 |
| 11 | General problem-solving framework | §7.3, §7.4 |
| 12 to 13 | Property evaluation, cold-air standard and air table | §7.3 |
| 14 to 17 | Sample Problem 1 and solution | Worked Example 1; footnote ps12-basis |
| 18 to 22 | Sample Problem 2 and solution | Worked Example 2 |
| 23 | Performance of the actual cycle | §7.4 |
| 24 to 28 | Sample Problem 3 and solution | Worked Example 3; footnote sp3-flow |
| 29 | Regeneration (recuperation) | §3.1 (figure 9.9-13); footnote regen-rp |
| 30 | Ideal cycle with regenerator; periodic regenerator temperature profiles | §3.1 (figure 9.9-14), §7.4 |
| 31 to 35 | Sample Problem 4 and solution | Worked Example 4; footnote sp4-deck |
| 36 | Real-life examples in the Philippines | §6 |
| 37 | Closing slide | Not used (closing slide) |

**ALCO, PIPE ALCO Book, Gas Turbine Plant (printed pp. 188 to 198)**

| Printed pages | ALCO items | Placed in |
|---|---|---|
| 188 to 194 | Gas Turbine Nos. 1 to 4, 7 to 9 (ideal Brayton shortcuts) | §7.5 Worked Example 5, §7.3 Quick facts |
| 191 | Nos. 5 and 6 (compressor efficiency from actual work) | §7.5 Worked Example 6, §7.4 Quick fact |
| 194 | No. 10 (real cycle with pressure drop) | §7.5 Worked Example 7 |
| 196 to 197 | No. 12 (combustor efficiency with kinetic energy) | §7.4 Worked Example 8 |
| 197 to 198 | No. 13 (real cycle from volume flow) | §7.5 Worked Example 9 |

**Labra, Power Plant Engineering Reviewer (pp. 32 to 36)**

| Pages | Content | Placed in |
|---|---|---|
| 32 | Brayton/Joule cycle overview, ideal/actual T–s, maximum net work condition $T_2 = T_4 = \sqrt{T_1 T_3}$ | §1, Appendix A |
| 33 | Actual cycle equations, multistage compression with intercooling, optimum intercooler pressure $P_i = \sqrt{P_1 P_{\max}}$ | §3, §7.4, Appendix A |
| 34 to 35 | Reheat, multistage + reheat + regeneration, effects of gas turbine improvements table | §3 |
| 36 | Typical gas turbine figures; split-shaft (free power turbine) schematic and energy balance ($W_{\text{CT}} = W_C$, $W_{\text{net}} = W_{\text{PT}}$) | §4.1, §7.5 Worked Example 11, §7.7, Appendix A |

**PIPE Reviewer - Summarized (p. 22) and ALCO Handouts PPE Day 3 (pp. 2, 4)**

| Source & pages | Content | Placed in |
|---|---|---|
| PIPE Reviewer - Summarized, p. 22 | Cold-air $c_p = 1.0062\ \text{kJ/kg}\cdot\text{K}$, power-consuming vs. power-producing efficiency forms, regenerator and reheater equations | §7.3 convention flag, Appendix A |
| ALCO Handouts PPE Day 3, pp. 2, 4 | Brayton cycle summary; 12 MW turbine air-flow problem | §7.5 Worked Example 10, Solving Guide Pattern 1 |

**Figure inventory (all `.webp` in `Images/`)**

| File | Section | Basis |
|---|---|---|
| `9.9-01-gas-turbine-cutaway.webp` | §1 | Agulan L5.0, slide 5 |
| `9.9-02-gas-turbine-vs-piston-engine.webp` | §1 | Agulan L5.0, slide 8 |
| `9.9-03-open-cycle-gas-turbine.webp` | §2.1 | Agulan L5.0, slide 13 |
| `9.9-04-closed-cycle-gas-turbine.webp` | §2.2 | Agulan L5.0, slide 17 |
| `9.9-05-gas-turbine-plant-layout.webp` | §3 | Agulan L5.0, slide 22 |
| `9.9-13-regenerative-plant-schematic-and-ts.webp` | §3.1 | Mallare Deck 5, slide 29 |
| `9.9-14-periodic-regenerator-temperature-profiles.webp` | §3.1 | Mallare Deck 5, slide 30 |
| `9.9-06-gas-turbine-plant-components.webp` | §4 | Agulan L5.0, slide 26 |
| `9.9-09-types-of-gas-turbine.webp` | §4.1 | Agulan L5.0, slide 30 |
| `9.9-15-gas-turbine-vs-other-plants.webp` | §5 | Generated comparison chart (efficiency & start-up speed) |
| `9.9-07-combined-cycle-process.webp` | §6 | Agulan L5.0, slide 23 |
| `9.9-08-combined-cycle-lng-plant.webp` | §6 | Agulan L5.0, slide 24 |
| `9.9-12-constant-vs-variable-specific-heat.webp` | §7.2 | Mallare Deck 5, slide 7 |
| `9.9-10-regenerative-cycle-ts-worked-example.webp` | §7.5 (WE 4) | Computed T–s diagram for Worked Example 4 |
| `9.9-11-efficiency-and-work-vs-pressure-ratio.webp` | §7.6 | Computed performance curves ($T_3 = 1100, 1300, 1500\ \text{K}$) |

---

[^capote-size]: Capote & Mandawe (p. 345) describe the gas turbine as a combustion engine "in applications much above 10 MW," with large units "in 100 MW to approximately 230 MW." Gas turbines are built in all sizes, from microturbines of a few tens of kilowatts through industrial and aeroderivative units of 1 to 100 MW; the largest heavy-duty units now exceed 500 MW in simple cycle.

[^mixture-compressed]: Slide 7 says that "the air-fuel mixture is pressurized, burned, passed through a gas turbine, and discharged." Only air is compressed; the fuel is injected into the compressed air in the combustion chamber, as the rest of the slide and the handout (p. 1) describe.

[^closed-fig]: The legend of the closed-cycle figure (slide 17) describes state 3 as "Fuel + working fluid mixture at high pressure and temperature." In a closed cycle no fuel enters the working fluid: the fluid is heated indirectly in the heat exchanger, and state 3 is the working fluid alone at high pressure and temperature. Likewise, in the open-cycle figure (slide 13), state 3 is the hot combustion gas leaving the combustor rather than a "fuel air mixture after compression."

[^speed-rpm]: The slide and handout give "high operation speeds (40,000 to 100,000 rpm)." Such speeds belong to small gas turbines (microturbines and the high-pressure spools of small engines). Large generating units run at the synchronous speed of the generator, 3600 rpm on a 60 Hz system, and aeroderivative gas generators at roughly 5000 to 15,000 rpm.

[^temp-2000]: The slide gives the operating temperature as 2000 °C, and the handout (p. 3) prints "20000 °C," a misprint. Flame temperatures in the combustor reach about 2000 °C locally, but the gas entering the turbine is diluted to about 1300 to 1600 °C in current heavy-duty units, and lower in older and smaller ones. The speed of 100,000 rpm applies only to small machines, as in the note above.

[^pr-name]: The handout (p. 6) calls $P_r$ the "critical pressure." It is the **relative pressure** of Table A-17, a function of temperature only, defined so that along an isentrope $P_{r2}/P_{r1} = P_2/P_1$. The critical pressure is the pressure at the critical point of a substance (about 3.77 MPa for air) and has no part in this calculation.

[^ps1-fuel]: The handout and Mallare's deck (slides 14 and 18) print the fuel as "C₁₂H₂₈," which is not possible for a hydrocarbon: twelve carbon atoms carry at most 26 hydrogen atoms ($\text{C}_{12}\text{H}_{26}$, dodecane), and the formula is not needed in the solution. The fuel-air ratio of 0.015 also corresponds to about 446 % theoretical air for dodecane (theoretical A/F 14.94, [[Combustion and Flue Gas Analysis]], self-check 4), not exactly 400 %; the given ratio is used, and "400 % theoretical air" is taken as the statement that the products have the properties of air.

[^lucky-5]: Point 5 gives the temperature of the gas entering the turbine as 650 to 1000 °C, which contradicts point 1 (1200 to 1290 °C). The lower range is that of early and small uncooled gas turbines, such as the 816 °C of Worked Example 4; current heavy-duty units operate at about 1300 to 1600 °C. The 1700 K figure is roughly the limit of present turbine inlet temperatures achieved with blade cooling and coatings; the blade metal itself is held to about 1150 to 1250 K.

[^ccgt-closed]: Slide 5 is titled "Closed Cycle Gas Turbine (CCGT)." In power plant practice, and in Section 6 of this pack, CCGT stands for the **combined cycle gas turbine** plant; the closed cycle has no standard abbreviation. Read CCGT as combined cycle unless the context says otherwise. *(Mallare Deck 5, slide 5)*

[^regen-rp]: Slide 29 gives the condition for effective regeneration as "a high pressure ratio and a temperature difference between exhaust and compressed air." The second part is right; the first is reversed. A higher pressure ratio raises the compressor exit temperature and lowers the turbine exhaust temperature, so the temperature difference the regenerator works on shrinks, and at the pressure ratio where $T_2 = T_4$ it vanishes ([[Gas Power Cycles]], Section 6.1). Regeneration is effective at **low** pressure ratios, as in Worked Example 4 ($r_p = 6.9$). *(Mallare Deck 5, slide 29)*

[^ps12-basis]: In the Lesson 5.0 handout, problems 1 and 2 are printed with the same statement and no basis. Mallare's deck, which carries the same four problems, separates them: Sample Problem 1 "assume constant specific heats," Sample Problem 2 "consider the variation of specific heat with temperature." That reading is followed here, as Worked Examples 1 and 2. *(Mallare Deck 5, slides 14 and 18; Agulan L5.0 PS, p. 12)*

[^sp3-flow]: The problem does not say whether the unit still delivers 600 kW. The deck keeps the air flow of Sample Problem 2, 1.9476 kg/s, which is the reading taken here: the same machine, with the same air flow, fitted with less efficient components. If the unit had to deliver 600 kW instead, the air flow would have to rise to $600/144.22 = 4.160\ \text{kg/s}$; the efficiency and back work ratio are the same either way. *(Mallare Deck 5, slide 28)*

[^sp4-deck]: Mallare's solution takes $6.9^{0.2857} = 1.7335$; the value is 1.73649. The slip carries through to $T_{2s} = 528.98\ \text{K}$, $T_2 = 571.61\ \text{K}$, $T_{4s} = 628.29\ \text{K}$, $T_4 = 697.42\ \text{K}$ and $T_5 = 647.10\ \text{K}$, and to printed answers of 25.51 %, 28.59 kg/kWh and 0.3198, against 25.46 %, 28.63 kg/kWh and 0.3186 here. The differences are below 0.4 %, so either set points to the same board choice. The deck names the regenerator exit states 5 (air) and 6 (gas), which are $x$ and $y$ here. *(Mallare Deck 5, slides 32 to 35)*

[^gt9]: The key of No. 9 works through the works and reaches 48.06 % with $T_2 = 579.6$ K and $T_4 = 698.8$ K. The correct values are $T_2 = 579.2$ K and $T_4 = 699.2$ K ($10^{0.2857} = 1.9306$); the net work is 371.6 kJ/kg, the heat added 770.8 kJ/kg and the efficiency 48.21 %, which is choice A (48.20 %). The formula $1 - r_p^{-0.2857}$ gives it in one step.

[^gt10]: The key uses $T_{2s} = 579.6$ K (it should be 579.2 K), $T_2' = 628.9$ K, $T_{4s} = 704.3$ K and $T_4' = 801.0$ K, and then writes $Q_A = 1350 - 628.9 = 724.5$ kJ/kg, which is an arithmetic slip (the difference is 721.1). Its 30.38 % follows from the 724.5; with 721.1 it would be 30.52 %, and the unrounded calculation gives 30.49 %. The printed choices are 34.23, 43.23, 30.50 and 47.23 %, so C is the intended letter.

[^gt12]: The problem prints the inlet temperature as 277 °C, while the key and its figure use 227 °C (the figure reads 227 °C beside the combustor inlet). The worked answer is with 227 °C, the only one that reproduces the key's 79.8 %. The choices printed are not shown on the page; take 79.8 %.

[^gt13]: With the key's own numbers the corrected heat added is $5.81(1400 - 628.5) = 4482$ kW and $\eta = 1488/4482 = 33.2\ \%$. The printed choice C, 31.89 %, is not the key's 31.19 % either, so the page carries two different figures for one answer. The physics is the 33.2 % above; a board key built on the printed solution would show 31.19 % or choice C.
