---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Boilers & steam generators"
subtopic:
  - Steam power plant layout
  - Four main circuits
  - Major components and their functions
  - Heat recovery equipment
concepts:
  - Energy conversion chain
  - Overall plant efficiency and heat rate
  - Coal and ash circuit
  - Air and flue gas circuit
  - Feedwater and steam circuit
  - Cooling water circuit
  - Boiler, superheater, reheater
  - Steam turbine
  - Generator speed and poles
  - Condenser and condenser efficiency
  - Cooling tower range and approach
  - Boiler feed pump
  - Draught system (FD, ID, balanced)
  - Economizer and air preheater
  - Deaerator
  - Advantages and disadvantages of steam plants
sources:
  - "Agulan, Lesson 2.0 Steam Power Plant (37 slides): slides 1-37"
  - "Agulan, Lesson 2.0 Problem Solving handout: pp. 1-4 (introduction, circuits, major components)"
  - "Mallare, 02_Steam Power Plant v1.1: slides 2-23 (carried over from the superseded 3-Day and 5-Day packs)"
  - "ALCO, PIPE ALCO Book, Steam Cycles Nos. 1 to 33 (PDF pp. 53 to 64, printed pp. 97 to 122)"
status: unread
board-subject: PIPE
tags:
  - Boilers-and-steam-generators
  - Condensers-feedwater-and-cooling-towers
  - Steam-engines-and-turbines
semester: 4th Year - 1st Semester
needs:
  - "[[Introduction to Power Plants]]"
  - "[[Piping Systems]]"
---

# Steam Power Plant Layout, Circuits and Components

> [!abstract] Overview
> - **What a steam power plant does:** converts fuel chemical energy into electrical energy through combustion heat, high-pressure steam, and turbine shaft work on a modified Rankine cycle.
> - **Overall plant efficiency and heat rate:** the product of the stage efficiencies, and the fuel energy spent per kilowatt-hour.
> - **Layout:** the typical plant layout, the general layout of a coal-fired unit with its 27 labelled parts, and the flow diagram.
> - **The four main circuits:** coal and ash, air and flue gas, feedwater and steam, cooling water; what enters and leaves each and the order of equipment along each path.
> - **The major components and their functions:** boiler, superheater and reheater, steam turbine, generator, condenser, cooling tower, boiler feed pump, draught system, economizer, air preheater, deaerator, feedwater heaters.
> - **Board-level quantities met here:** generator speed $N = 120f/p$, condenser efficiency, cooling tower range and approach, and coal and cooling-water flow estimates.
> - **Advantages and disadvantages** of the steam power plant against other plant types.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 2.0 Steam Power Plant* (NEUST ME 414, 37 slides) and pages 1 to 4 of its *Problem Solving* handout (cited as L2.0 PS); Engr. Darren Efren D.C. Mallare, *02 Steam Power Plant v1.1*, slides 2 to 23 (cited as Mallare Deck 2). The boiler-performance half of the Mallare deck (slides 25 to 59) and the boiler part of the L2.0 PS handout are in [[Steam Generators (Boilers)]].

**How to read this pack.** This pack is the map for the steam plant. Sections 1 to 3 describe the plant as a whole and as four circuits; Section 4 takes each component in turn, gives its function and its main types, and states the one relation the board attaches to it. The full quantitative treatment of each component is in the packs that follow:

| Component | Where it is analyzed |
|---|---|
| Rankine, reheat and regenerative cycles | [[Vapor and Combined Power Cycles]] |
| Boiler, superheater, economizer, air preheater, boiler performance | [[Steam Generators (Boilers)]] |
| Steam nozzles, turbines, steam engines, generator efficiency | [[Steam Prime Movers (Nozzles, Turbines and Engines)]] |
| Condenser, cooling tower, feedwater pump | [[Condensers, Cooling Towers and Feedwater Pumps]] |
| Draught fans and chimney | [[Draft Systems and Chimneys]], [[Fans and Blowers]] |
| Coal, combustion, flue gas | [[Fuels and Their Properties]], [[Combustion and Flue Gas Analysis]] |

**Assumed background.** Prime movers, overall energy conversion efficiency $\eta_{\text{overall}}$, and plant-type duty comparisons ([[Introduction to Power Plants]]); steam distribution headers, pipe schedules, gate/globe/check/relief valves, steam traps, and pipe color codes ([[Piping Systems]]); the simple Rankine cycle and open feedwater heater ([[Vapor and Combined Power Cycles]]); saturation properties from the steam tables ([[Properties of Pure Compressible Substances]]); and $\dot Q = \dot m c_p \Delta T$ for a liquid stream.

---

## 1. The steam power plant

> [!info] Steam power plant
> A **steam power plant** (thermal power plant) is a power plant in which the working fluid is pressurized steam. It converts the chemical energy of a fossil fuel into electrical energy. Coal is the usual fuel; oil, natural gas, biomass and waste are also burned *(Agulan L2.0 PS, p. 1)*.
>
> The same plant with a nuclear reactor in place of the furnace is a nuclear steam plant, and with a geothermal well field in place of the boiler it is a geothermal plant; the turbine, condenser and feed train are the same equipment ([[Introduction to Power Plants]]).

### 1.1 Purpose

A steam power plant is built for one or both of two products *(Agulan L2.0, slide 5)*:

1. **Electric power** for utility grid generation.
2. **Process steam** for industries such as textiles, food manufacturing, and paper mills; a plant that delivers both electricity and process heat from the same steam is a cogeneration plant (analyzed in [[Vapor and Combined Power Cycles]]).

### 1.2 Working principle

A steam power plant works on the **Rankine cycle**. Steam is raised in a boiler by burning fuel and drives a steam turbine; the turbine converts the heat energy of the steam into mechanical energy, and the generator converts that into electricity. The steam leaving the turbine is condensed in the condenser, and the condensate is returned to the boiler by the feed pump *(Agulan L2.0 PS, p. 2)*. More specifically, modern stations run on the **modified Rankine cycle**, which adds superheating, reheating, and regenerative feedwater heating to the simple Rankine cycle *(Mallare Deck 2, slide 2)*.

![[9.2-02-principle-of-steam-power-plant.webp|700]]
*Principle of the steam power plant: fuel supply, steam generation plant (boiler), electricity generation plant (turbine, generator, condenser) and cooling tower. Agulan L2.0, slide 6.*

Reading the figure from left to right: fuel and air enter the furnace; the water in the tube coils is evaporated and the steam collects in the drum at the top of the boiler; the steam passes to the turbine, which turns the generator; the turbine exhaust is condensed in the condenser below the turbine, and the condensate is pumped back into the boiler tubes. The second loop on the right is the cooling water, pumped from the cooling tower basin through the condenser and back to the tower spray.

### 1.3 The energy conversion chain

Energy passes through five forms in a fixed order, and each change of form is done by one piece of equipment *(Agulan L2.0, slide 4; Agulan L2.0 PS, p. 1; Mallare Deck 2, slide 2)*:

| Stage | Energy form | Process | Equipment |
|---|---|---|---|
| 1 | Chemical energy of the fuel | Combustion: fuel + air → hot gas | Furnace |
| 2 | Thermal energy of the gas | Heat transfer to the water: water + heat → high-pressure steam | Boiler (steam generator) |
| 3 | Enthalpy of the steam | Expansion of the steam | Steam turbine (or steam engine) |
| 4 | Mechanical energy of the shaft | Rotation of the rotor | Turbine shaft and coupling |
| 5 | Electrical energy | Electromagnetic induction | Generator |

![[9.2-01-energy-conversion-chain.webp|450]]
*Energy conversion chain from fuel combustion in the boiler to electrical output at the generator terminals. Agulan L2.0 PS, p. 1.*

$$\text{Fuel} + \text{Air} \xrightarrow{\text{furnace}} \text{Heat} \xrightarrow{\text{boiler}} \text{Steam} \xrightarrow{\text{turbine}} \text{Shaft work} \xrightarrow{\text{generator}} \text{Electricity}$$

Every stage loses part of the energy passed to it, so the fraction of the fuel energy that reaches the busbar is the product of the stage efficiencies.

> [!info] Overall (station) efficiency
> The **overall efficiency** of the plant is the electrical energy delivered divided by the chemical energy of the fuel burned in the same time. It is the product of the boiler efficiency, the cycle (thermal) efficiency, the turbine mechanical efficiency and the generator efficiency.
>
> Formula: $\eta_o = \dfrac{P_e}{\dot m_f \,\text{HV}} = \eta_b\, \eta_{\text{cycle}}\, \eta_m\, \eta_g$
>
> Units: dimensionless (quoted in %); $P_e$ in kW, $\dot m_f$ in kg/s, HV in kJ/kg.
>
> Example: a modern subcritical coal unit has $\eta_o$ of about 33 to 38 %; supercritical and ultra-supercritical units reach about 40 to 45 %.

> [!info] Heat rate
> The **heat rate** is the fuel energy spent per kilowatt-hour of electricity. It is the reciprocal of the overall efficiency, scaled by $3600\ \text{kJ} = 1\ \text{kWh}$. A lower heat rate means a more efficient plant.
>
> Formula: $\text{HR} = \dfrac{3600}{\eta_o}$
>
> Units: kJ/kWh (or Btu/kWh, where $3412\ \text{Btu} = 1\ \text{kWh}$).
>
> Example: $\eta_o = 36\ \%$ gives $\text{HR} = 3600/0.36 = 10{,}000\ \text{kJ/kWh}$.

The cycle efficiency and the boiler efficiency are different ratios with different denominators, and board items trade on the similarity of the names. The cycle efficiency $w_{\text{net}}/q_A$ treats the heat that reaches the steam as the input and says nothing about the fuel; the boiler efficiency asks what fraction of the fuel energy reached the steam at all. The overall efficiency is the only one of the three whose denominator is the fuel.

> [!example] Worked Example 1. Overall efficiency and heat rate
> A coal-fired unit has a boiler efficiency of 88 %, an actual cycle thermal efficiency of 42 %, a turbine mechanical efficiency of 98 % and a generator efficiency of 98 %. The coal has a heating value of 25,000 kJ/kg. Find the overall efficiency, the plant heat rate, and the specific coal consumption per kWh.
>
> **Given:** $\eta_b = 0.88$, $\eta_{\text{cycle}} = 0.42$, $\eta_m = 0.98$, $\eta_g = 0.98$, $\text{HV} = 25{,}000\ \text{kJ/kg}$
>
> **Overall efficiency**
>
> $\eta_o = \eta_b\,\eta_{\text{cycle}}\,\eta_m\,\eta_g$
>
> $\eta_o = (0.88)(0.42)(0.98)(0.98)$
>
> $\eta_o = 0.35496$
>
> **Heat rate**
>
> $\text{HR} = \dfrac{3600\ \text{kJ/kWh}}{\eta_o}$
>
> $\text{HR} = \dfrac{3600\ \text{kJ/kWh}}{0.35496}$
>
> $\text{HR} = 10{,}142\ \text{kJ/kWh}$
>
> **Coal per kWh**
>
> $\dfrac{\dot m_f}{P_e} = \dfrac{\text{HR}}{\text{HV}}$
>
> $\dfrac{\dot m_f}{P_e} = \dfrac{10{,}142\ \text{kJ/kWh}}{25{,}000\ \text{kJ/kg}}$
>
> $\dfrac{\dot m_f}{P_e} = 0.4057\ \text{kg/kWh}$
>
> > [!success] Answer
> > $\eta_o = 35.50\ \%$; $\text{HR} = 10{,}142\ \text{kJ/kWh}$; coal consumption $0.406\ \text{kg/kWh}$.
>
> The boiler loses 12 % of the fuel energy and the cycle rejects 58 % of what remains to the condenser; the mechanical and generator losses together remove only about 4 % of the shaft work. The condenser, not the machinery, is where most of the fuel energy leaves the plant.

> [!tip] Quick fact
> Three efficiencies use two denominators: cycle efficiency divides by the heat reaching the steam, boiler efficiency divides by the fuel energy for the boiler alone, and overall efficiency divides by the fuel energy for the entire station.

---

## 2. Plant layout

### 2.1 Typical layout

On a utility station site, the plant splits into three adjoining zones: a tall steel-framed boiler house on one side, an indoor turbine hall housing the turbine-generator shaft and condenser beneath it, and an outdoor cooling tower or river intake structure beside the yard. Heavy insulated steam mains carry high-pressure steam from the boiler roof to the turbine throttle, while large-diameter circulating-water pipes loop underground between the condenser and the cooling towers. If any single link in that layout (fuel feed, draught path, condensate return, or cooling water) plugs or trips, the unit loses load or trips offline.

A steam power plant arranges these interconnected systems to maximize heat transfer and minimize energy loss. The continuous feedwater and steam loop is supported by external inputs of fuel and air and outputs of flue gas, cooling water, and ash *(Mallare Deck 2, slide 3)*.

> [!tip] Quick fact
> Every utility steam station is organized around four interacting streams: coal and ash, air and flue gas, feedwater and steam, and cooling water.

![[9.2-03-typical-plant-layout.webp|750]]
*Typical layout of a steam power plant showing coal and ash handling on the left, heat recovery exchangers in the boiler gas path at the top, the turbine-generator on the right, and the condenser, cooling tower, extraction pump, LP heater, and boiler feed pump below. Mallare Deck 2, slide 3; also Agulan L2.0 PS, p. 2.*

The colours in this figure separate the four streams: red for coal and ash, green for flue gas, yellow for steam and feedwater, and blue for cooling water. The same four streams become the four circuits of Section 3.

### 2.2 General layout of a coal-fired power plant

![[9.2-04-coal-fired-plant-general-layout.webp|800]]
*General layout of a coal-fired power plant. Agulan L2.0, slide 28.*

The numbered parts in the figure, grouped by the circuit each belongs to:

| No. | Part | Circuit | Function |
|---|---|---|---|
| 14 | Coal conveyor | Coal and ash | Carries coal from the yard to the bunkers |
| 15 | Coal hopper | Coal and ash | Holds coal above the mill |
| 16 | Pulverised fuel mill | Coal and ash | Grinds coal to powder for suspension firing |
| 18 | Ash hopper | Coal and ash | Collects bottom ash below the furnace |
| 22 | Air intake | Air and flue gas | Draws combustion air from the atmosphere |
| 20 | Forced draught fan | Air and flue gas | Pushes air through the air preheater into the furnace |
| 24 | Air preheater | Air and flue gas | Heats combustion air with outgoing flue gas |
| 23 | Economiser | Air and flue gas / feedwater | Heats feedwater with flue gas |
| 25 | Precipitator | Air and flue gas | Removes fly ash from the flue gas |
| 26 | Induced draught fan | Air and flue gas | Draws flue gas out of the boiler and discharges it to the stack |
| 27 | Chimney stack | Air and flue gas | Discharges flue gas at height |
| 17 | Boiler drum | Feedwater and steam | Separates steam from boiler water |
| 19 | Superheater | Feedwater and steam | Raises steam above saturation temperature |
| 21 | Reheater | Feedwater and steam | Reheats steam returned from the HP turbine |
| 10 | Steam governor | Feedwater and steam | Control valve regulating steam flow to the turbine |
| 11 | High pressure turbine | Feedwater and steam | First expansion stage |
| 9 | Intermediate pressure turbine | Feedwater and steam | Expansion of the reheated steam |
| 6 | Low pressure turbine | Feedwater and steam | Final expansion to condenser pressure |
| 8 | Condenser | Feedwater and steam / cooling water | Condenses turbine exhaust |
| 7 | Boiler feed pump[^bfp-label] | Feedwater and steam | Returns condensate to the feed train |
| 12 | Deaerator | Feedwater and steam | Removes dissolved gases; open feedwater heater |
| 13 | Feed heater | Feedwater and steam | Heats feedwater with bled steam |
| 1 | Cooling tower | Cooling water | Rejects condenser heat to the atmosphere |
| 2 | Cooling water pump | Cooling water | Circulates water between tower and condenser |
| 5 | Generator | Electrical | Converts shaft work to electricity |
| 4 | Unit transformer | Electrical | Steps up generator voltage |
| 3 | Pylon (termination tower) | Electrical | Connects the plant to the transmission line |

### 2.3 Flow diagram

![[9.2-05-thermal-plant-flow-diagram.webp|700]]
*Flow diagram of a coal-fired (thermal) power plant. Agulan L2.0, slide 29.*

The flow diagram shows the same plant as blocks and arrows. Two details in it are worth locating. First, the electrical side: the alternator carries an **exciter** on its shaft, which supplies the DC field current, and the output passes through the transformer, circuit breakers (CB) and isolators to the **bus-bars** (R, Y, B phases). Second, the water side: a **condensate extraction pump** takes water from the condenser and a separate **feed water pump** delivers it through the **feed water heater** to the boiler, while a **water treatment chamber** supplies make-up water drawn from the river, the same river that supplies the circulating (cooling) water.

### 2.4 Division into four circuits

![[9.2-06-four-circuit-layout.webp|600]]
*Layout of a steam (thermal) power plant with the four circuits drawn in distinct line styles: heavy line for coal and ash, dashed for air and flue gas, solid for water and steam, and dash-dot for cooling water. Agulan L2.0, slide 30.*

This is the figure to reproduce from memory. Every piece of equipment in the plant sits on one of the four lines, and two pieces sit where two lines meet: the **boiler**, where the flue gas line gives up its heat to the water and steam line, and the **condenser**, where the water and steam line gives up its heat to the cooling water line. The economizer and air preheater are further meeting points of the flue gas line with the feedwater line and the air line.

---

## 3. The four main circuits

The plant is easier to hold as four loops than as one diagram. Each loop carries one stream and does one job *(Agulan L2.0 PS, pp. 2 to 3; Mallare Deck 2, slide 5)*.

| Circuit | Stream | Purpose | Enters the plant | Leaves the plant |
|---|---|---|---|---|
| Coal and ash | Coal, then ash | Deliver fuel to the furnace; remove the incombustible residue | Coal | Bottom ash, fly ash |
| Air and flue gas | Air, then flue gas | Supply oxygen for combustion; carry the hot gas across the heating surfaces and out of the stack | Atmospheric air | Flue gas through the chimney |
| Feedwater and steam | Water and steam | The working-fluid loop of the Rankine cycle | Make-up water only | Blowdown and leakage only |
| Cooling water | Circulating water | Remove the latent heat of the exhaust steam in the condenser and hold the condenser vacuum | Make-up water (tower) or river, lake or sea water | Heat to the atmosphere or to the water body |

![[9.2-07-four-circuits-overview.webp|600]]
*The plant as four circuits. Mallare Deck 2, slide 5.*

### 3.1 Coal and ash circuit

Outside the boiler house, an open coal yard feeds inclined belt conveyors that lift crushed coal into overhead bunkers inside the plant. From the bunkers, gravimetric feeders drop coal into pulverizing mills that grind it to talcum-powder fineness before primary air blows it into the furnace burners. Bottom ash drops into a water-filled hopper beneath the furnace, while fine fly ash travels with the gas stream until electrostatic precipitators or baghouses trap it before the stack.

> [!tip] Quick fact
> A 400 MW coal-fired plant burns roughly 5,000 to 6,000 tonnes of coal per day and produces ash at a rate that fills about 10 hectares per year to a depth of 6.5 m *(Agulan L2.0, slide 31)*.

> [!info] Coal and ash circuit
> The circuit that feeds the boiler with coal from storage and removes the ash produced by combustion to ash storage *(Agulan L2.0 PS, p. 2)*.
>
> Coal path: coal delivery → coal yard (stack) and bunkers → coal feeders → pulverizing mills → burners in the boiler furnace.
>
> Ash path: bottom ash falls to the ash hopper below the furnace; fly ash leaves with the flue gas and is caught by the electrostatic precipitators (ESPs); both go by the ash handling system to ash disposal *(Mallare Deck 2, slide 6)*.

Coal is taken from the storage area (the stack) to the boiler by coal handling equipment such as belt conveyors and bucket elevators. It is pulverized and burned in the furnace, where the flame reaches roughly 1500 to 2000 °C. The ash collects in the ash pit and is removed by ash handling equipment such as belt and screw conveyors *(Agulan L2.0, slide 31)*.

![[9.2-08-coal-and-ash-circuit-flowchart.webp|450]]
*Fuel (coal) and ash circuit: coal delivery, unloading, preparation, transfer, storage, in-plant handling, boiler furnace, ash handling, ash storage. Mallare Deck 2, slide 6.*

![[9.2-09-coal-storage-yard.webp|450]]
*A coal storage yard with reclaiming equipment.*

![[9.2-10-fly-ash-handling-system.webp|500]]
*Ash removal: the submerged bottom ash conveyor below the furnace, and the fly ash collection hoppers, conveyor and storage silo. Mallare Deck 2, slide 6.*

**Why the coal is pulverized.** A fine particle has a much larger surface area per unit mass, so it ignites and burns quickly while suspended in the air stream. Most of the ash from a well-pulverized coal is therefore carried out of the furnace as fly ash, and only a small fraction falls to the hopper as bottom ash. Unburned carbon left in either stream is a boiler loss, taken up in the boiler heat balance of [[Steam Generators (Boilers)]].

The lesson gives two sizing figures for a 400 MW plant *(Agulan L2.0, slide 31)*:

- it burns **5000 to 6000 tons of coal per day**;
- if the ash is dumped to a height of 6.5 m, it needs **10 hectares of land per year** for ash disposal.

Both follow from an energy balance and a mass balance, as the next example shows.

> [!example] Worked Example 2. Coal and ash quantities for a 400 MW plant
> A 400 MW coal-fired plant has an overall efficiency of 35 %. (a) Find the daily coal consumption for a coal of heating value 20,000 kJ/kg. (b) Find the heating values implied by the lesson's figure of 5000 to 6000 t/day. (c) The lesson states that the ash of a 400 MW plant covers 10 ha per year when dumped 6.5 m high. For a coal rate of 5500 t/day and an ash bulk density of 1.0 t/m³, find the ash content of the coal that this implies.
>
> **Given:** $P_e = 400{,}000\ \text{kW}$, $\eta_o = 0.35$
>
> **(a) Coal consumption**
>
> $\dot Q_f = \dfrac{P_e}{\eta_o}$
>
> $\dot Q_f = \dfrac{400{,}000\ \text{kW}}{0.35}$
>
> $\dot Q_f = 1{,}142{,}857\ \text{kW}$
>
> $\dot m_f = \dfrac{\dot Q_f}{\text{HV}}$
>
> $\dot m_f = \dfrac{1{,}142{,}857\ \text{kJ/s}}{20{,}000\ \text{kJ/kg}}$
>
> $\dot m_f = 57.143\ \text{kg/s}$
>
> $m_{f,\text{day}} = (57.143\ \text{kg/s})(86{,}400\ \text{s/day})$
>
> $m_{f,\text{day}} = 4{,}937{,}000\ \text{kg/day} = 4937\ \text{t/day}$
>
> **(b) Heating value implied by 5000 and 6000 t/day**
>
> $\dot m_f = \dfrac{5{,}000{,}000\ \text{kg/day}}{86{,}400\ \text{s/day}} = 57.870\ \text{kg/s}$
>
> $\text{HV} = \dfrac{\dot Q_f}{\dot m_f} = \dfrac{1{,}142{,}857\ \text{kJ/s}}{57.870\ \text{kg/s}} = 19{,}749\ \text{kJ/kg}$
>
> $\dot m_f = \dfrac{6{,}000{,}000\ \text{kg/day}}{86{,}400\ \text{s/day}} = 69.444\ \text{kg/s}$
>
> $\text{HV} = \dfrac{1{,}142{,}857\ \text{kJ/s}}{69.444\ \text{kg/s}} = 16{,}457\ \text{kJ/kg}$
>
> **(c) Ash content implied by 10 ha per year**
>
> $V_{\text{ash}} = A\,H$
>
> $V_{\text{ash}} = (10\ \text{ha})(10{,}000\ \text{m}^2/\text{ha})(6.5\ \text{m})$
>
> $V_{\text{ash}} = 650{,}000\ \text{m}^3/\text{yr}$
>
> $m_{\text{ash}} = \rho_b V_{\text{ash}} = (1.0\ \text{t/m}^3)(650{,}000\ \text{m}^3/\text{yr}) = 650{,}000\ \text{t/yr}$
>
> $m_{\text{coal}} = (5500\ \text{t/day})(365\ \text{day/yr}) = 2{,}007{,}500\ \text{t/yr}$
>
> $\text{ash fraction} = \dfrac{650{,}000\ \text{t/yr}}{2{,}007{,}500\ \text{t/yr}}$
>
> $\text{ash fraction} = 0.324$
>
> > [!success] Answer
> > (a) $\dot m_f = 57.14\ \text{kg/s} = 4937\ \text{t/day}$.
> > (b) 5000 t/day implies $\text{HV} = 19{,}750\ \text{kJ/kg}$; 6000 t/day implies $\text{HV} = 16{,}460\ \text{kJ/kg}$.
> > (c) The ash figure implies an ash content of about 32 %.
>
> The lesson's two figures describe a plant burning low-grade, high-ash coal (heating value about 16 to 20 MJ/kg, ash about 30 %). A good bituminous coal of 25 to 28 MJ/kg and 10 % ash would need about 3500 to 4000 t/day and roughly one third of the ash area. The figures are not constants to memorize; they are the result of $\dot m_f = P_e/(\eta_o\,\text{HV})$ for one particular coal.

### 3.2 Air and flue gas circuit

> [!info] Air and flue gas circuit
> The circuit that supplies combustion air to the furnace and carries the products of combustion across the heating surfaces and out of the chimney. It is also called the **draught circuit** *(Agulan L2.0 PS, p. 2; Mallare Deck 2, slide 7)*.
>
> Air path: atmosphere → forced draught (FD) fan → air preheater (APH) → furnace.
>
> Gas path: furnace → superheater and reheater → economizer → air preheater → dust collector (ESP) → induced draught (ID) fan → chimney → atmosphere.

The lesson describes the circuit in this order *(Agulan L2.0, slide 32)*:

1. Air from the atmosphere is heated in the air preheater by the hot flue gases on their way to the chimney.
2. The hot air enters the boiler and supports the combustion of the fuel.
3. The flue gases leave the furnace, pass around the boiler tubes and heat the water in them.
4. The gases pass through a dust collector, which removes dust and solid particles.[^flue-order]
5. The cleaned gas passes through the economizer and the air preheater and is discharged through the chimney by the draught fan.

The handout adds that the air is moved by the forced draught fan or the induced draught fan, that dust is removed from the air before it enters the furnace, and that the exhaust gases heat the incoming air in a heat exchanger before they are let off to the atmosphere *(Agulan L2.0 PS, p. 2)*.

![[9.2-11-air-and-flue-gas-circuit.webp|750]]
*Air and flue gas path of a pulverized-coal unit: mill, burners, furnace, superheater and economizer banks, air preheater, precipitator, induced draught fan. Mallare Deck 2, slide 7.*

![[9.2-12-air-and-flue-gas-block-diagram.webp|450]]
*Air and flue gas circuit as a block diagram: FD fan, air preheater, boiler, superheater, economiser, dust collector, ID fan, chimney.*

![[9.2-13-balanced-draft-gas-path-with-esp.webp|550]]
*Gas path of a balanced-draught unit with the ESP placed after the air preheater: FD fan, furnace, air preheater, ESP, ID fan, chimney. Agulan L2.0 PS, p. 14.*

**The flue gas gives up its heat in stages.** Leaving the furnace at about 1000 to 1200 °C, the gas heats the superheater and reheater first, then the economizer, then the air preheater, and reaches the stack at about 120 to 180 °C. The order is set by the temperature each heat sink needs: superheated steam is the hottest fluid in the plant and needs the hottest gas; feedwater comes next; combustion air enters at ambient temperature and can still absorb heat from the coolest gas before the stack. Whatever heat remains at the stack is the dry flue gas loss, usually the largest single loss in the boiler heat balance.

> [!tip] Quick fact
> - Gas path: furnace, superheater and reheater, economizer, air preheater, precipitator, ID fan, chimney.
> - Air path: FD fan, air preheater, furnace.

### 3.3 Feedwater and steam circuit

> [!info] Feedwater and steam circuit
> The working-fluid loop of the Rankine cycle *(Mallare Deck 2, slide 8)*.
>
> Feedwater path: condenser hotwell → condensate extraction pump → low-pressure feedwater heaters → deaerator → boiler feed pump → high-pressure feedwater heaters → economizer → boiler drum.
>
> Steam path: boiler drum → superheater → HP turbine → reheater → IP and LP turbines → condenser.

The lesson traces the circuit as follows *(Agulan L2.0, slide 33)*:

1. Superheated steam from the boiler enters the steam turbine. For a large modern unit, main steam conditions run roughly 540 to 600 °C and 16 to 30 MPa according to boiler class.[^steam-cond]
2. The steam expands in the turbine and turns the blades. After doing work, its pressure is low and it is wet.
3. The wet steam is condensed completely in the condenser. The condensate, at 30 to 40 °C, collects in the **hot well**.
4. Water from the hot well is pumped back to the boiler through the feedwater heaters and the economizer.
5. The economizer preheats the feedwater with the flue gases leaving the boiler. Preheating raises the boiler efficiency and shortens the time to raise steam.

The handout adds two points *(Agulan L2.0 PS, pp. 2 to 3)*: the condensate is forced through the **feed water heaters**, where it is heated by steam bled from different points of the turbine; and the steam and water lost by leakage and blowdown are replaced by **make-up water** from an external source, treated before it enters the cycle.

![[9.2-14-feedwater-steam-circuit-and-ts.webp|400]]
*Feedwater and steam circuit (boiler, HP and LP turbines, generator, condenser, feed pumps, feedwater heater) and its T-s diagram. Mallare Deck 2, slide 8.*

This line is the heater train of a reheat-regenerative plant in the order the equipment stands: closed low-pressure heaters, the deaerator as the one open heater, the boiler feed pump immediately after it, closed high-pressure heaters, and the economizer last before the drum. The state-by-state analysis of the same loop, with extraction fractions and cases 1 to 4, is in [[Vapor and Combined Power Cycles]].

> [!note]
> The feed pump is placed **after** the deaerator for two reasons. The deaerator works at a low pressure (a few hundred kPa to about 1 MPa), so the condensate pump only has to lift the water to that pressure; and the storage tank under the deaerator is elevated above the feed pump, so the pump suction has enough head of saturated water above it to avoid cavitation.

> [!tip] Quick fact
> The **condensate (extraction) pump** lifts water from the hot well to the deaerator; the **boiler feed pump** delivers it from the deaerator to the boiler.

### 3.4 Cooling water circuit

Beneath the low-pressure turbine sits a massive horizontal shell packed with thousands of small-diameter brass, cupronickel, or titanium tubes. Large circulating-water pumps push cold river, lake, or cooling-tower water through the inside of those tubes while turbine exhaust steam condenses on the outside of the tube bundle. Without continuous cooling-water flow, condenser pressure climbs within seconds, back-pressure rises on the last turbine blades, and the protection system trips the unit.

> [!tip] Quick fact
> Condenser cooling water rejects roughly 1.5 times the plant's electrical output as low-grade heat, requiring about 36 kg/s per MW generated (around 250 times the coal mass flow rate).

> [!info] Cooling water circuit
> The circuit that circulates cooling water through the condenser tubes to condense the turbine exhaust, and then rejects that heat to a river, lake or sea, or to the atmosphere through a cooling tower *(Mallare Deck 2, slide 9)*.
>
> Path: cooling water pump → condenser tubes → cooling tower (or natural water body) → back to the pump.

Plenty of water is needed to condense the exhaust steam, so the water is taken from a natural source such as a river or lake. It passes through screens that remove particles that could plug the condenser tubes, flows through the condenser, and is returned to the source. Where water is scarce, the circuit is closed: the warm water is cooled in cooling towers and reused *(Agulan L2.0 PS, p. 3)*. The lesson gives cooling water inlet and outlet temperatures of 10 to 15 °C and 20 to 25 °C *(Agulan L2.0, slide 34)*; these belong to a temperate climate. In the Philippines the water enters at about 28 to 32 °C.[^cw-temp]

| Arrangement | Description | Where used |
|---|---|---|
| Once-through (open) | Water drawn from a river, lake or sea, passed once through the condenser, returned warmer | Sites on large water bodies, including most coastal plants |
| Closed (recirculating) | Water cooled in a cooling tower or spray pond and reused; only evaporation, drift and blowdown are replaced | Inland sites with limited water |

![[9.2-15-cooling-water-circuit.webp|650]]
*Cooling water circuit: LP steam condensed in the condenser, warm water sprayed over the packing of the tower, basin, make-up and blowdown. Mallare Deck 2, slide 9.*

The circuit is described as maintaining the **vacuum** at the turbine exhaust, and that is its main job. The saturation pressure of the condensing steam is fixed by the temperature at which the condenser can reject heat. Cooler water gives a lower condensing temperature, a lower back pressure, and more work from every kilogram of steam. If the cooling water circuit fails, the condenser pressure rises and the turbine must be unloaded.

> [!example] Worked Example 3. Condenser heat load and cooling water flow
> The 400 MW plant of Example 2 ($\eta_o = 35\ \%$) has a boiler efficiency of 88 %. Neglect the generator losses and the pump work. Find the heat rejected in the condenser and the cooling water flow for a 10 °C temperature rise. Take $c_p = 4.187\ \text{kJ/kg·°C}$.
>
> **Given:** $\dot Q_f = 1{,}142{,}857\ \text{kW}$ (Example 2), $\eta_b = 0.88$, $P_e = 400{,}000\ \text{kW}$, $\Delta T = 10\ \text{°C}$
>
> **Heat to the steam**
>
> $\dot Q_A = \eta_b\,\dot Q_f$
>
> $\dot Q_A = (0.88)(1{,}142{,}857\ \text{kW})$
>
> $\dot Q_A = 1{,}005{,}714\ \text{kW}$
>
> **Heat rejected in the condenser** (energy balance on the steam loop)
>
> $\dot Q_R = \dot Q_A - P_e$
>
> $\dot Q_R = 1{,}005{,}714\ \text{kW} - 400{,}000\ \text{kW}$
>
> $\dot Q_R = 605{,}714\ \text{kW}$
>
> **Cooling water flow**
>
> $\dot m_{cw} = \dfrac{\dot Q_R}{c_p\,\Delta T}$
>
> $\dot m_{cw} = \dfrac{605{,}714\ \text{kJ/s}}{(4.187\ \text{kJ/kg·°C})(10\ \text{°C})}$
>
> $\dot m_{cw} = 14{,}467\ \text{kg/s}$
>
> $V_{\text{day}} = \dfrac{(14{,}467\ \text{kg/s})(86{,}400\ \text{s/day})}{1000\ \text{kg/m}^3}$
>
> $V_{\text{day}} = 1.25 \times 10^6\ \text{m}^3/\text{day}$
>
> > [!success] Answer
> > $\dot Q_R = 605.7\ \text{MW}$; $\dot m_{cw} = 14{,}470\ \text{kg/s}$ (about $14.5\ \text{m}^3/\text{s}$, or $1.25$ million m³ per day).
>
> The condenser rejects 1.5 times the electrical output, and the cooling water flow is about 36 kg/s for every megawatt generated, roughly 250 times the coal flow by mass. This large water demand explains why steam plants are sited beside rivers, lakes, or coasts, or use closed-loop cooling towers where natural water is scarce.

### 3.5 Steam cycle problems from the board

The thermodynamic cycle theory and derivations sit in [[Vapor and Combined Power Cycles]]. This section collects the Rankine, reheat, regenerative and cogeneration calculations as asked in the Power Plant Engineering board problems.

> [!info] Steam cycle problem, in five steps
> *(standard textbook result)*
>
> 1. Fix state 1 (turbine inlet) from the throttle pressure and temperature. Read $h_1$ and $s_1$.
> 2. Isentropic expansion to the condenser pressure: $s_2 = s_1$, quality $x_2 = (s_1 - s_f)/s_{fg}$, $h_2 = h_f + x_2 h_{fg}$.
> 3. State 3 is saturated liquid at the condenser pressure: $h_3 = h_f$.
> 4. Pump: $h_4 = h_3 + v_f(P_4 - P_3)$ with $P$ in kPa and $v_f$ in m³/kg.
> 5. $\eta = \dfrac{(h_1 - h_2) - (h_4 - h_3)}{h_1 - h_4}$.
>
> **Reheat:** a second expansion starts at the reheat state; add $(h_3 - h_2)$ to the heat added and $(h_3 - h_4)$ to the turbine work. **Regenerative (open heater):** the bled fraction is $m = (h_6 - h_5)/(h_2 - h_5)$ and the turbine and pump flows downstream are $(1-m)$. **Cogeneration:** useful energy is turbine work plus the heat delivered to the process, over the heat added.

> [!example] Worked Example A1. Simple Rankine cycle with pump work (ALCO)
> In an ideal Rankine cycle the steam throttle condition is 4.10 MPa and 440 °C and the turbine exhaust is 0.105 MPa. Determine the pump work and the thermal efficiency. *(ALCO, Steam Cycles No. 2 and No. 4, pp. 97 to 99)*
>
> **Table values printed in the book**
>
> At 4.10 MPa and 440 °C: $h_1 = 3305.7\ \text{kJ/kg}$, $s_1 = 6.8911\ \text{kJ/kg·K}$.
>
> At 0.105 MPa: $s_f = 1.3181$, $s_{fg} = 6.0249$, $h_f = 423.24$, $h_{fg} = 2254.4$, $v_f = 0.0010443\ \text{m}^3/\text{kg}$.
>
> **Turbine exhaust (isentropic)**
>
> $x_2 = \dfrac{6.8911 - 1.3181}{6.0249} = 0.9250$
>
> $h_2 = 423.24 + (0.9250)(2254.4) = 2508.55\ \text{kJ/kg}$
>
> **Pump**
>
> $h_3 = 423.24\ \text{kJ/kg}$
>
> $W_P = v_f(P_4 - P_3) = 0.0010443\,(4100 - 105) = 4.172\ \text{kJ/kg}$
>
> $h_4 = 423.24 + 4.172 = 427.41\ \text{kJ/kg}$
>
> **Cycle**
>
> $Q_A = h_1 - h_4 = 3305.7 - 427.41 = 2878.29\ \text{kJ/kg}$
>
> $W_T = h_1 - h_2 = 3305.7 - 2508.55 = 797.15\ \text{kJ/kg}$
>
> $W_{net} = 797.15 - 4.172 = 792.98\ \text{kJ/kg}$
>
> $\eta = \dfrac{792.98}{2878.29} = 0.2755$
>
> > [!success] Answer
> > Pump work 4.172 kJ/kg; thermal efficiency 27.55 %.
>
> The pump work is under 1 % of the turbine work, so an efficiency found without it comes out 0.1 point higher. The board asks for it both ways; read whether the stem says "net".

> [!example] Worked Example A2. Fuel burned per day by a two-unit station (ALCO, ME Board Oct. 1989)
> A steam generating plant has two 20 MW turbo-generators. Steam is supplied at 1.7 MPa and 320 °C. Exhaust is at 0.006 MPa. The daily average load factor is 80 %. The steam generating units operate at 70 % efficiency using bunker fuel of heating value 31,150 kJ/kg and an average steam rate of 5 kg steam per kWh. Find the tons of fuel oil required per 24 hours. *(ALCO, Steam Cycles No. 6, p. 101)*
>
> **Average load and steam flow**
>
> $\text{Average load} = (0.80)(2 \times 20{,}000) = 32{,}000\ \text{kW}$
>
> $\dot m_s = (5\ \text{kg/kWh})(32{,}000\ \text{kW}) = 160{,}000\ \text{kg/h}$
>
> **Boiler heat per kg of steam.** Feedwater leaves the pump: $h_3 = 151.53$ (saturated liquid at 0.006 MPa), $v_3 = 0.0010064\ \text{m}^3/\text{kg}$, $h_1 = 3077\ \text{kJ/kg}$.
>
> $h_4 = 151.53 + 0.0010064\,(1700 - 6) = 153.23\ \text{kJ/kg}$
>
> $\eta_b = \dfrac{\dot m_s(h_1 - h_4)}{\dot m_f Q_h} \Rightarrow \dot m_f = \dfrac{160{,}000\,(3077 - 153.23)}{(0.70)(31{,}150)}$
>
> $\dot m_f = 21{,}454\ \text{kg/h}$
>
> **Per day**
>
> $\dfrac{(21{,}454)(24)}{1000} = 514.9\ \text{metric tons}$
>
> > [!success] Answer
> > 514.9 tons of fuel per day (choice A, 515).
>
> The 5 kg/kWh steam rate is given, so the turbine states are not needed beyond $h_1$. The 20 MW rating enters only through the load factor.

> [!example] Worked Example A3. Ideal reheat cycle (ALCO)
> In an ideal reheat cycle the steam throttle condition is 8 MPa and 480 °C. The steam is then reheated to 2 MPa and 460 °C. If the turbine exhaust is 60 °C, determine the cycle efficiency. *(ALCO, Steam Cycles No. 12, pp. 106 to 107)*[^reheat-temp]
>
> **Table values printed in the book**
>
> 8 MPa, 480 °C: $h_1 = 3348.4$, $s_1 = 6.6586$.
>
> 2 MPa (superheated): $s = 6.6388 \to h = 2952.3$ and $s = 6.6828 \to h = 2976.4$.
>
> 2 MPa, 460 °C: $h_3 = 3379.5$, $s_3 = 7.3147$.
>
> 60 °C (19.94 kPa): $s_f = 0.8312$, $s_{fg} = 7.0784$, $h_f = 251.13$, $h_{fg} = 2358.5$; $v_f = 0.0010172$.
>
> **High-pressure expansion to 2 MPa (isentropic).** Interpolating on $s_1 = 6.6586$:
>
> $h_2 = 2952.3 + \dfrac{6.6586 - 6.6388}{6.6828 - 6.6388}(2976.4 - 2952.3) = 2963.15\ \text{kJ/kg}$
>
> **Low-pressure expansion to 60 °C**
>
> $x_4 = \dfrac{7.3147 - 0.8312}{7.0784} = 0.9160$; $\quad h_4 = 251.13 + (0.9160)(2358.5) = 2411.41\ \text{kJ/kg}$
>
> **Pump** (8 MPa from 19.94 kPa)
>
> $h_5 = 251.13$; $\quad h_6 = 251.13 + 0.0010172\,(8000 - 19.94) = 259.25\ \text{kJ/kg}$
>
> **Cycle**
>
> $Q_A = (h_1 - h_6) + (h_3 - h_2) = (3348.4 - 259.25) + (3379.5 - 2963.15) = 3505.51\ \text{kJ/kg}$
>
> $W_T = (h_1 - h_2) + (h_3 - h_4) = 385.25 + 968.09 = 1353.34\ \text{kJ/kg}$
>
> $W_P = 259.25 - 251.13 = 8.12\ \text{kJ/kg}$
>
> $\eta = \dfrac{1353.34 - 8.12}{3505.51} = 0.3837$
>
> > [!success] Answer
> > 38.37 %, the choice "38.3 %".
>
> Without the reheat the same 8 MPa steam expanding straight to 60 °C gives $x = 0.823$ and an efficiency of 37.1 %. Reheat adds about 1.2 points here and dries the exhaust to $x = 0.916$.

> [!example] Worked Example A4. Reheat cycle with 75 % engine efficiency in each stage (ALCO, ME Board Apr. 1991)
> A reheat steam cycle has a 13,850 kPa throttle pressure at the turbine inlet and a 2800 kPa reheat pressure. The throttle and reheat temperature is 540 °C, the condenser pressure is 3.4 kPa, and the engine efficiency of the high and low pressure turbines is 75 %. Find the cycle thermal efficiency. *(ALCO, Steam Cycles No. 13, pp. 107 to 108)*[^sc13]
>
> **Table values printed in the book** (13.85 MPa value interpolated by the book)
>
> $h_1 = 3434.1$, $s_1 = 6.5355$; at 2.8 MPa and $s = s_1$: $h_{2s} = 2974.91$.
>
> 2.8 MPa, 540 °C: $h_3 = 3548.5$, $s_3 = 7.3810$.
>
> 3.4 kPa: $s_f = 0.384$, $s_{fg} = 8.1488$, $h_f = 109.84$, $h_{fg} = 2439.5$, $v_f = 0.0010032$.
>
> **Low-pressure isentropic end state**
>
> $x_{4s} = \dfrac{7.3810 - 0.384}{8.1488} = 0.8587$; $\quad h_{4s} = 109.84 + (0.8587)(2439.5) = 2204.53\ \text{kJ/kg}$
>
> **Actual end states** (engine efficiency applies to the isentropic drop)
>
> $h_{2a} = 3434.1 - 0.75\,(3434.1 - 2974.91) = 3089.71\ \text{kJ/kg}$
>
> $h_{4a} = 3548.5 - 0.75\,(3548.5 - 2204.53) = 2540.52\ \text{kJ/kg}$
>
> **Pump**
>
> $h_6 = 109.84 + 0.0010032\,(13{,}850 - 3.4) = 123.73\ \text{kJ/kg}$; $\quad W_P = 13.89\ \text{kJ/kg}$
>
> **Cycle.** The steam goes back to the reheater at the *actual* state $h_{2a}$.
>
> $W_T = (3434.1 - 3089.71) + (3548.5 - 2540.52) = 1352.37\ \text{kJ/kg}$
>
> $Q_A = (h_1 - h_6) + (h_3 - h_{2a}) = 3310.37 + 458.79 = 3769.16\ \text{kJ/kg}$
>
> $\eta = \dfrac{1352.37 - 13.89}{3769.16} = 0.3551$
>
> > [!success] Answer
> > 35.51 %. The book prints 34.46 %.[^sc13]

> [!example] Worked Example A5. Ideal regenerative cycle with one open feedwater heater (ALCO)
> Steam is delivered to a turbine at 5.4 MPa and 600 °C. Before condensation at 31 °C, steam is extracted for feedwater heating at 0.6 MPa. For an ideal regenerative cycle, find the thermal efficiency. *(ALCO, Steam Cycles No. 14, pp. 108 to 110)*
>
> **Table values printed in the book**
>
> 5.4 MPa, 600 °C: $h_1 = 3663.3$, $s_1 = 7.2206$.
>
> 0.6 MPa: $s = 7.1816 \to h = 2957.2$ and $s = 7.2214 \to h = 2978.2$; saturated liquid $h_6 = 670.56$.
>
> 31 °C: $s_f = 0.4507$, $s_{fg} = 7.9822$, $h_f = 129.97$, $h_{fg} = 2428.1$, $v_f = 0.0010046$, $P_{sat} = 4.496\ \text{kPa}$.
>
> **Extraction state (0.6 MPa) and exhaust**
>
> $h_2 = 2957.2 + \dfrac{7.2206 - 7.1816}{7.2214 - 7.1816}(2978.2 - 2957.2) = 2977.78\ \text{kJ/kg}$
>
> $x_3 = \dfrac{7.2206 - 0.4507}{7.9822} = 0.8481$; $\quad h_3 = 129.97 + (0.8481)(2428.1) = 2189.30\ \text{kJ/kg}$
>
> **Pumps.** $h_4 = 129.97$. Pump 1 (to 0.6 MPa) and pump 2 (to 5.4 MPa, from saturated liquid at 0.6 MPa, $v_6 = 0.0011006$):
>
> $h_5 = 129.97 + 0.0010046\,(600 - 4.496) = 130.57\ \text{kJ/kg}$
>
> $h_7 = 670.56 + 0.0011006\,(5400 - 600) = 675.84\ \text{kJ/kg}$
>
> **Heater balance** (per kg entering the turbine): $m h_2 + (1-m)h_5 = h_6$
>
> $m = \dfrac{h_6 - h_5}{h_2 - h_5} = \dfrac{670.56 - 130.57}{2977.78 - 130.57} = 0.1897$
>
> **Cycle**
>
> $Q_A = h_1 - h_7 = 3663.3 - 675.84 = 2987.46\ \text{kJ/kg}$
>
> $W_T = (h_1 - h_2) + (1-m)(h_2 - h_3) = 685.52 + (0.8103)(788.48) = 1324.46\ \text{kJ/kg}$
>
> $W_P = (1-m)(h_5 - h_4) + (h_7 - h_6) = 0.46 + 5.28 = 5.77\ \text{kJ/kg}$
>
> $\eta = \dfrac{1324.46 - 5.77}{2987.46} = 0.4414$
>
> > [!success] Answer
> > 44.14 % (choice D).
>
> Without the heater the same steam (5.4 MPa, 600 °C, 31 °C condenser) gives 41.6 %. The heater lifts the feedwater from 31 °C to about 159 °C (saturation at 0.6 MPa), so less of the heat is added at low temperature.

> [!example] Worked Example A6. Cogeneration efficiency (ALCO, ME Board Oct. 1995)
> A steam plant operates with initial pressure of 1.70 MPa and 370 °C and exhausts to a heating system at 0.17 MPa. The condensate from the heating system is returned to the boiler at 65.5 °C, and the heating system uses 90 % of the energy transferred from the steam it receives for its intended purpose. The turbine efficiency is 70 %. If the boiler efficiency is 80 %, what is the cogeneration efficiency of the system? Neglect pump work. *(ALCO, Steam Cycles No. 10, pp. 104 to 105)*
>
> **Table values printed in the book**
>
> 1.70 MPa, 370 °C: $h_1 = 3187.1$, $s_1 = 7.1081$. At 0.17 MPa: $h_f = 483.20$, $h_{fg} = 2216.0$, $s_f = 1.4752$, $s_{fg} = 5.7062$. At 65.5 °C: $h_f = 274.14$.
>
> **Isentropic exhaust and actual turbine work**
>
> $x_2 = \dfrac{7.1081 - 1.4752}{5.7062} = 0.9872$; $\quad h_2 = 483.20 + (0.9872)(2216.0) = 2670.73\ \text{kJ/kg}$
>
> $W_T = \eta_T(h_1 - h_2) = 0.70\,(3187.1 - 2670.73) = 361.46\ \text{kJ/kg}$
>
> **Process heat.** The heating system receives the isentropic exhaust enthalpy less the condensate enthalpy:
>
> $Q_R = 0.90\,(h_2 - h_3) = 0.90\,(2670.73 - 274.14) = 2156.93\ \text{kJ/kg}$
>
> **Heat added to the steam** (boiler efficiency 80 %, pump work neglected so $h_4 = h_3$)
>
> $Q_A = \dfrac{h_1 - h_4}{\eta_b} = \dfrac{3187.1 - 274.14}{0.80} = 3641.20\ \text{kJ/kg}$
>
> **Cogeneration efficiency** = useful energy over the heat added
>
> $\eta_{cog} = \dfrac{W_T + Q_R}{Q_A} = \dfrac{361.46 + 2156.93}{3641.20} = 0.6916$
>
> > [!success] Answer
> > 69.16 %.[^sc10]

**Short checks** *(ALCO Steam Cycles)*

| ALCO item (page) | Question in brief | Answer | Note |
|---|---|---|---|
| Steam Cycles No. 1 (p. 97) | Rankine, 2.5 MPa saturated vapor, 50 kPa condenser; efficiency | 25.55 % | [^sc1] |
| No. 3 (p. 98) | 5 MW plant, 300 kW auxiliaries, 13,000 kJ/s fuel heat; net thermal efficiency | $(5000 - 300)/13{,}000 = 36.15$ % | |
| No. 5 (p. 100) | Rankine, 15 MPa and 750 K, condenser 1 bar; efficiency | 34.24 % | Isentropic pump work 15.54 kJ/kg |
| No. 8 (pp. 102 to 103) | 1000 MW gross, 9 % auxiliaries, 9800 tons coal/day at 6388.9 kcal/kg; net station efficiency | 33.07 % | [^sc8] |
| No. 9 (pp. 103 to 104) | Pump work, 17.5 MPa plus 1.5 MPa line loss, 7 kPa, pump efficiency 0.7 | $0.001\,(19{,}000 - 7)/0.7 = 27.13$ kJ/kg | Book 27.1; the choice list shows 27.3 |
| No. 11 (pp. 105 to 106) | Cogeneration, 4 MPa and 400 °C, 1/4 of 30 kg/s extracted at 600 kPa; process heat | $7.5\,(2756.9 - 670.56) = 15{,}647$ kW | [^sc11] |
| No. 15 (p. 110) | Condenser: 10 kg/s steam, 2570 to 160 kJ/kg; water 13 to 24 °C | 523.3 kg/s | Heat balance with $c_p = 4.187$ |
| No. 16 (pp. 110 to 111) | Open heater, 90 % efficiency, 0.865 kg/s subcooled liquid | 2.719 kg/s | [^sc16] |
| No. 17 (pp. 111 to 112) | Effectiveness, 2000 kPa and 400 °C to 400 kPa and 250 °C, sink 15 °C | 79.63 % | Work 283.4, lost work $T_0\Delta s$ = 72.52 kJ/kg; book 79.60 % |
| No. 18 (p. 112) | Superheater heat, 25 bar, $x = 0.98$ to 370 °C | $3171.8 - 2766.3 = 405.5$ kJ/kg | |
| No. 19 (pp. 113 to 114) | Cogeneration, 7 MPa and 500 °C, 7.6 kg/s extracted at 600 kPa, 10 kPa; efficiency | about 79.7 % | [^sc19] |
| No. 20 (p. 114) | Gas cooler, 0.5 kg/s gas ($M$ = 28, $k$ = 1.32) 150 to 80 °C; water at 12 °C, 0.30 kg/s | 46.13 °C | $c_p = kR/(k-1) = 1.2248$ |
| No. 21 (p. 115) | Pump work 15 kJ/kg, water 958 kg/m³, condenser 100 kPa; turbine inlet pressure | 14.47 MPa | $P = 958(15) + 100$ |
| No. 22 (p. 115) | Turbine work 1000, pump 13, heat 2800 kJ/kg | 35.25 % | |
| No. 23 (pp. 115 to 116) | Two reheat stages, drops 550 and 750 kJ/kg, 92 % each, 3000 kJ/kg heat | 39.87 % | |
| No. 24 (p. 116) | Pump 75 kW, 180 °C saturated liquid to 10 MPa; mass flow | 7.39 kg/s | |
| No. 25 (pp. 116 to 117) | Condenser, 15 kPa, 90 % quality, 240 m/s; extra cooling water, rise 12 °C | 21.78 kg/s | With and without the kinetic energy: 1637.1 and 1615.4 kg/s |
| No. 26 (pp. 117 to 118) | Heat lost between boiler and turbine, 10 kg/s, 3195.7 to 3000 kJ/kg | $-1957$ kW | Negative sign: heat leaving |
| No. 27 (p. 118) | Turbine 800 kJ/kg, pump 10 kJ/kg, 5 kg/s | 3950 kW | |
| No. 28 (pp. 118 to 119) | Regenerative, extraction at 2 MPa and 250 °C, condensate pumped from 30 kPa | 0.2365 | [^sc28] |
| No. 29 (p. 119) | Adiabatic turbine, 7 MPa and 550 °C to 20 kPa, 15 and 300 m/s, 3 m height | 1196.3 kJ/kg | [^sc29] |
| No. 30 (p. 120) | Rankine, 7 MPa and 550 °C, 30 and 90 m/s, 37.8 kg/s; net work | 46.51 MW | [^sc29] |
| No. 31 (p. 121) | Carnot, 7 MPa and 7 kPa; efficiency | $1 - 312/558.88 = 44.17$ % | $T_{sat}$ 285.88 and 39 °C |
| No. 32 (pp. 121 to 122) | Supercritical, 25 MPa, 7 kPa; exit quality | 74.26 % | [^sc32] |
| No. 33 (p. 122) | Turbine 1.4 MPa, 320 °C, efficiency 70 %, 800 kW, exhaust 175 kPa; steam flow | 2.62 kg/s | |

Item No. 7 (the back-pressure turbine heat rate, p. 102) is omitted because its printed solution divides the whole boiler heat by the turbine work and labels the result the incremental heat rate.

> [!tip] Quick fact
> - **Efficiency of a stage goes on the isentropic drop.** Work is $\eta(h_1 - h_{2s})$; the actual exit state is $h_{2a} = h_1 - \eta(h_1 - h_{2s})$. Heat added after the stage (reheat) uses the *actual* state.
> - **Net or gross?** "Net thermal efficiency" subtracts the pump work, or the auxiliary power in a plant item (No. 3).
> - **Open heater fraction:** $m = (h_{\text{liquid out}} - h_{\text{pump out}})/(h_{\text{bled steam}} - h_{\text{pump out}})$, and everything after the heater is multiplied by $(1 - m)$.
> - **Cogeneration efficiency** counts the useful process heat as well as the work, so it is far above any condensing cycle efficiency (about 69 % to 80 % in the ALCO items).
> - **Pump work:** $v\,\Delta P$ in kJ/kg with $v$ in m³/kg and $\Delta P$ in kPa. Divide by the pump efficiency when one is given; the same data may call it "polytropic efficiency" (No. 9).
> - **Saturated-vapor entry that is not quite saturated:** when $s_1$ is slightly above $s_g$ at the extraction pressure, the isentropic state is slightly superheated, not $x > 1$ (Nos. 11 and 19).

**Convention flags:** (1) ALCO uses Keenan-Keyes style steam tables (e.g. $h_f = 340.49$ and $h_{fg} = 2305.4$ at 50 kPa), while IAPWS-IF97 tables (Çengel) differ by 0.01 to 0.1 percentage point on an efficiency (footnote [^sc1]); (2) ALCO No. 8 uses the short ton (907 kg) while No. 6 uses metric tons (1000 kg); (3) linear interpolation on entropy $s$ in superheated steam tables should be carried to four decimal places.

---

## 4. Major components and their functions

The lesson divides the equipment into main parts and heat recovery parts *(Agulan L2.0, slide 7)*; the handout adds the superheater and the feedwater heaters *(Agulan L2.0 PS, pp. 3 to 4)*.

| Group | Component | Function in one line |
|---|---|---|
| Main parts | Boiler (steam generator) | Converts water into superheated steam with the heat of the burning fuel |
| | Steam turbine | Converts the energy of the steam into rotary motion of the shaft |
| | Draught system | Moves combustion air in and flue gas out against the resistance of the gas path |
| | Boiler feed pump | Delivers feedwater to the boiler at boiler pressure |
| | Condenser | Condenses the turbine exhaust below atmospheric pressure and recovers pure condensate |
| | Cooling tower | Cools the circulating water leaving the condenser |
| | Generator | Converts shaft work into electrical energy |
| Heat recovery parts | Economizer | Heats feedwater with flue gas leaving the boiler |
| | Air preheater | Heats combustion air with flue gas leaving the economizer |
| | Deaerator | Removes dissolved gases from the feedwater; is the open feedwater heater |
| Also listed in the handout | Superheater | Raises the steam above its saturation temperature |
| | Feedwater heaters | Heat the feedwater with steam bled from the turbine |

### 4.1 Boiler (steam generator)

> [!info] Steam boiler (steam generator)
> A closed vessel, or an assembly of drums, tubes and headers, in which the heat released by burning fuel is transferred to water until it becomes hot water or steam *(Agulan L2.0 PS, p. 3)*.
>
> In a power plant the boiler converts water into steam. The water in the tubes is heated by the burning fuel; combustion is carried on continuously in the combustion chamber (furnace) with fuel and air supplied from outside; the steam delivered is superheated, at high temperature and pressure *(Agulan L2.0, slide 8)*.

Radiant heat from the flame boils the water in the tubes that line the furnace walls (the water walls). The steam-water mixture rises to the steam drum, where the steam separates from the water, and the saturated steam passes on to the superheater *(Mallare Deck 2, slide 11)*.

![[9.2-16-packaged-fire-tube-boiler.webp|550]]
*A packaged fire-tube boiler with its forced-draught burner (red, right) and flue outlet. Agulan L2.0, slide 9. Units of this kind supply process steam in factories; utility plants use water-tube boilers.*

The two basic types differ in which fluid is inside the tubes *(Mallare Deck 2, slide 11)*:

| | Fire-tube boiler | Water-tube boiler |
|---|---|---|
| Inside the tubes | Hot combustion gases | Water and steam |
| Outside the tubes | Water, held in a large shell | Hot combustion gases |
| Pressure and capacity | Low pressure, small capacity | High pressure, large capacity |
| Typical use | Older plants, small industrial and heating plants | All modern utility power plants |

![[9.2-17-water-tube-vs-fire-tube.webp|600]]
*Water-tube boiler (left) and fire-tube boiler (right). Mallare Deck 2, slide 11.*

The pressure limit of the fire-tube boiler comes from the shell. The hoop stress in a cylinder is $\sigma = PD/2t$, so a shell of large diameter needs a very thick wall to hold high pressure. A water-tube boiler puts the high-pressure fluid inside many small tubes, each of which holds the pressure with a thin wall, so it can reach the pressures a large turbine needs. Boiler classification and construction are covered in [[Steam Generators (Boilers)]].

**Subcritical and supercritical boilers.** A **subcritical** boiler works below the critical pressure of water, 22.06 MPa. Heat addition at constant pressure crosses the vapor dome, with a constant-temperature boiling segment, and a drum separates the saturated steam from the water. A **supercritical** boiler works above the critical pressure. There is no liquid-vapor phase change: the fluid passes continuously from compressed liquid to superheated vapor, so there is nothing for a drum to separate, and supercritical boilers are once-through units without a drum.[^flash] Because the heat is added at a continuously rising temperature, the mean temperature of heat addition is higher, and a supercritical unit is a few percentage points more efficient than a subcritical one *(Mallare Deck 2, slide 11)*.

![[9.2-18-subcritical-vs-supercritical-ts.webp|550]]
*Subcritical cycle (heat added across the vapor dome) and supercritical cycle (heat added above the critical point C, 374.1 °C). Mallare Deck 2, slide 11.*

> [!tip] Quick fact
> **Supercritical boilers have no drum.** Above 22.06 MPa there is no phase change to separate.

### 4.2 Superheater and reheater

Hanging in the upper furnace and the first convective pass of the boiler are serpentined alloy-steel tube banks exposed to the hottest combustion gas. Wet or saturated steam leaving the boiler drum enters these thick-walled tubes, absorbs high-temperature heat at nearly constant pressure, and exits to the main steam header as dry superheated vapor. If steam flow stops while firing continues, the tube metal quickly overheats and creeps or ruptures because steam cools the tube wall far less effectively than boiling water.

> [!tip] Quick fact
> Superheating raises the mean temperature of heat addition and reduces moisture in the last turbine stages, so the LP blades avoid water-droplet erosion *(Agulan L2.0 PS, p. 3)*.

> [!info] Superheater
> A bank of tubes in the boiler gas path through which the saturated steam from the drum passes, and in which it is heated above its saturation temperature at nearly constant pressure.[^superheater]
>
> Superheating raises the mean temperature of heat addition and keeps the steam dry through most of the turbine, so moisture at the last stages stays low *(Agulan L2.0 PS, p. 3)*.

> [!info] Reheater
> A second bank of tubes in the boiler gas path to which the steam is returned after partial expansion in the HP turbine. The steam is reheated, usually to about the main steam temperature, and then expands in the IP and LP turbines. Its thermodynamic effect is the reheat cycle of [[Vapor and Combined Power Cycles]].

![[9.2-33-superheater-and-reheater-ts.webp|680]]
*Superheater and reheater placement in the T-s cycle and along the boiler flue-gas path.*

### 4.3 Steam turbine

Inside a heavy split-casing steel shell on the turbine floor, a forged alloy-steel rotor carries dozens of rings of precision-machined blades whose diameters grow larger from the high-pressure inlet to the low-pressure exhaust. High-pressure steam enters through governor control valves, accelerates through stationary nozzles, and pushes against the moving rotor blades to spin the shaft at 1800 or 3600 rpm. Blade-tip erosion from wet steam at the exhaust end and thermal distortion during rapid start-ups are the main mechanical limits on turbine life.

> [!tip] Quick fact
> Impulse turbines drop steam pressure only across the stationary nozzles; reaction turbines drop pressure across both stationary and moving blades *(Mallare Deck 2, slide 13)*.

> [!info] Steam turbine
> A rotary engine that converts the energy of a moving stream of steam into mechanical energy. Its basic element is a wheel or rotor with blades or buckets arranged on its circumference, shaped so that the moving steam exerts a tangential force that turns the wheel *(Agulan L2.0 PS, p. 3)*.
>
> Steam at high pressure and temperature is directed onto the turbine blades mounted on the shaft, and the shaft rotates. The steam then flows to the condenser, while the rotary power turns the generator *(Agulan L2.0, slide 10)*.

![[9.2-19-steam-turbine-cutaway.webp|650]]
*Cutaway of a steam turbine casing with the blade rows mounted on the rotor. Agulan L2.0, slide 11.*

The steam turbine replaced the reciprocating **steam engine** for power generation. In the engine, steam pressure pushes a piston back and forth in a cylinder, and a crankshaft turns the reciprocating motion into rotation. The engine works mainly on the pressure of the steam; it is bulky, heavy and speed-limited, and its efficiency is lower. The turbine first converts the enthalpy of the steam into kinetic energy in nozzles, and the high-velocity jets act on curved blades on the rotor, giving continuous high-speed rotation in a compact machine *(Mallare Deck 2, slide 12)*.

![[9.2-20-steam-turbine-rotor.webp|500]]
*A large steam turbine rotor with its blade rows, with a technician for scale. Mallare Deck 2, slide 12.*

The two ways of extracting work from the steam *(Mallare Deck 2, slide 13)*:

| | Impulse turbine | Reaction turbine |
|---|---|---|
| Where the pressure drops | In the stationary nozzles only | Across both the fixed (stator) and the moving (rotor) blades |
| Moving blades | Bucket-shaped; they turn the jet without further expansion | Airfoil-shaped; they act as moving nozzles |
| Pressure across a moving blade row | Equal on both sides | Falls through the row |
| Force on the rotor | Change of momentum of the jet only | Momentum change plus the reaction of the steam accelerating through the blades |

High-pressure steam enters the HP turbine, is usually returned to the boiler for reheating, and then passes through the IP and LP turbines before it is exhausted to the condenser. Along the way steam is bled from several stages to the feedwater heaters. The performance measure of the turbine is its **isentropic efficiency** $\eta_T$ *(Mallare Deck 2, slide 13)*. Nozzles, blade types, steam engines and turbine performance are in [[Steam Prime Movers (Nozzles, Turbines and Engines)]].

### 4.4 Generator

> [!info] Electrical generator
> A device that converts mechanical energy into electrical energy, generally by electromagnetic induction *(Agulan L2.0, slide 20)*.
>
> The turbine drives the magnetized rotor (field) inside the stationary stator windings, and the rotating magnetic field induces an alternating current in the stator by Faraday's law *(Mallare Deck 2, slide 14)*.

![[9.2-21-generator-cutaway.webp|650]]
*Cutaway of a turbine-driven generator: rotor (field winding), stator core and windings, and the exciter end. Agulan L2.0, slide 21.*

The frequency of the generated voltage is fixed by the speed of the rotor and its number of poles. Since the grid frequency is fixed, the speed of the turbine-generator shaft is fixed as well.

> [!info] Synchronous speed
> The speed at which a generator with $p$ poles must turn to deliver alternating current at frequency $f$.
>
> Formula: $N = \dfrac{120 f}{p}$
>
> Units: $N$ in rpm, $f$ in Hz, $p$ = number of poles (always even).
>
> Example: at 60 Hz a 2-pole machine turns at 3600 rpm and a 4-pole machine at 1800 rpm *(Mallare Deck 2, slide 14)*.

> [!example] Worked Example 4. Generator speed and number of poles
> The Philippine grid runs at 60 Hz. (a) Find the speed of a 2-pole and of a 4-pole turbine generator. (b) A hydroelectric generator on the same grid turns at 300 rpm; find the number of poles. (c) Find the speed of a 2-pole generator on a 50 Hz grid.
>
> **(a) 60 Hz, 2 and 4 poles**
>
> $N = \dfrac{120 f}{p}$
>
> $N_2 = \dfrac{(120)(60\ \text{Hz})}{2} = 3600\ \text{rpm}$
>
> $N_4 = \dfrac{(120)(60\ \text{Hz})}{4} = 1800\ \text{rpm}$
>
> **(b) Poles for 300 rpm**
>
> $p = \dfrac{120 f}{N}$
>
> $p = \dfrac{(120)(60\ \text{Hz})}{300\ \text{rpm}}$
>
> $p = 24\ \text{poles}$
>
> **(c) 50 Hz, 2 poles**
>
> $N = \dfrac{(120)(50\ \text{Hz})}{2} = 3000\ \text{rpm}$
>
> > [!success] Answer
> > (a) 3600 rpm and 1800 rpm. (b) 24 poles. (c) 3000 rpm.
>
> A steam turbine is most efficient at high blade speed, so fossil-fuel turbine generators are 2-pole machines at 3600 rpm (60 Hz). The large LP stages of nuclear units, which handle a very large volume of low-pressure steam, are often run as 4-pole machines at 1800 rpm. A water turbine runs slowly, so a hydro generator needs many poles.

Generators are cooled according to size *(Mallare Deck 2, slide 14)*:

| Cooling | Used for | Reason |
|---|---|---|
| Air | Small units | Simple; adequate at low heat load |
| Hydrogen | Medium to large units | Hydrogen has about one fourteenth the density of air, so windage (gas friction) loss is lower, and about seven times the thermal conductivity, so heat removal is better |
| Water (stator windings) | The largest units | Liquid cooling of the stator conductors is needed to carry the heat away; the rotor is still hydrogen-cooled |

![[9.2-22-generator-installation.webp|450]]
*A large turbine generator installed on its foundation. Mallare Deck 2, slide 14.*

The generator efficiency $\eta_g$ enters the combined turbine-generator efficiencies of [[Steam Prime Movers (Nozzles, Turbines and Engines)]].

> [!tip] Quick fact
> - $N = 120f/p$, with $f = 60$ Hz in the Philippines: 2 poles, 3600 rpm; 4 poles, 1800 rpm. Poles come in pairs.
> - Hydrogen cooling: low density (less windage loss) and high thermal conductivity (better heat removal).

### 4.5 Condenser

> [!info] Steam condenser
> A heat exchanger in which the exhaust steam from the turbine is condensed by cooling water. In the usual (surface) type the cooling water flows through the tubes; the exhaust steam from the LP turbine enters the shell, flows over the tubes, and is cooled and condensed *(Agulan L2.0 PS, p. 3)*.

The condenser serves two purposes *(Agulan L2.0, slide 16)*:

1. It **raises the efficiency** of the plant by lowering the exhaust pressure of the turbine below atmospheric pressure. The steam then expands through a larger enthalpy drop and does more work per kilogram.
2. The condensed steam is **recovered as pure feedwater** for the boiler. This greatly reduces the load on the water softening (treatment) plant, which would otherwise have to treat all the feedwater.

When the exhaust steam condenses, its specific volume falls by a factor of more than ten thousand at typical condenser pressures. The condensation itself holds the shell at the low saturation pressure corresponding to the cooling-water temperature; air ejectors or vacuum pumps remove the air that leaks in and the non-condensable gases, which would otherwise accumulate and raise the pressure *(Mallare Deck 2, slide 15)*.

![[9.2-23-surface-condenser.webp|600]]
*Surface condenser: exhaust steam enters at the top, cooling water passes through the tube bundle between the water boxes, and the condensate leaves at the bottom. Agulan L2.0, slide 17.*

| | Surface condenser | Jet condenser |
|---|---|---|
| Contact | Steam and cooling water separated by the tube wall | Steam and cooling water sprayed together and mixed |
| Condensate | Pure; returned to the boiler | Mixed with cooling water; not fit for a high-pressure boiler |
| Use | Standard in modern power plants | Rarely used today |

The surface condenser is a closed heat exchanger and the jet condenser is a direct-contact one, the same distinction as between closed and open feedwater heaters. The deaerator can mix steam and water directly because both are already boiler-quality water; the jet condenser would mix the exhaust steam with raw cooling water.

> [!info] Condenser efficiency
> The ratio of the actual temperature rise of the cooling water to the largest rise it could have, which is heating to the saturation temperature of the condensing steam *(Mallare Deck 2, slide 15)*.
>
> Formula: $\eta_{\text{cond}} = \dfrac{T_{cw,\text{out}} - T_{cw,\text{in}}}{T_{\text{sat}} - T_{cw,\text{in}}}$
>
> Units: dimensionless; all temperatures in °C (differences).
>
> Example: see Worked Example 5.

The condenser efficiency is the effectiveness of the condenser as a heat exchanger. Vacuum efficiency, heat balance, and condenser sizing are covered in [[Condensers, Cooling Towers and Feedwater Pumps]].

> [!tip] Quick fact
> - The condenser's first purpose is a **low back pressure** (more turbine work); recovering pure condensate is the second.
> - Surface condenser: condensate kept pure and returned to the boiler. Jet condenser: condensate mixed with the cooling water.

### 4.6 Cooling tower

> [!info] Cooling tower
> A structure in which the warm cooling water from the condenser is cooled by contact with atmospheric air, so that it can be returned to the condenser *(Agulan L2.0, slide 18)*.
>
> The warm water is sprayed over fill (packing or baffles) that spreads it into a large surface. Air flows through the fill, a small part of the water evaporates, and the latent heat of that evaporation cools the rest of the water, which collects in the basin *(Mallare Deck 2, slide 16)*.

The tower is needed when the cooling water circuit is closed: the water that has condensed the steam is hot and must be cooled before it is used again *(Agulan L2.0, slide 18)*.

![[9.2-24-cooling-towers.webp|600]]
*A row of natural-draught hyperbolic cooling towers. Agulan L2.0, slide 19.*

| | Natural draught | Mechanical draught |
|---|---|---|
| Air movement | Chimney effect: warm, moist air inside the tall hyperbolic shell rises and draws cool air in at the base | Fans, either forcing air in at the base or inducing it out at the top |
| Capital cost | Very high | Lower |
| Running cost | No fan power | Fan power is an auxiliary load |

> [!info] Range and approach
> **Range** is the drop in water temperature across the tower. **Approach** is how far the cold water stays above the wet-bulb temperature of the entering air, which is the lowest temperature an evaporative cooler can reach *(Mallare Deck 2, slide 16)*.
>
> Formula: $\text{Range} = T_{\text{hot}} - T_{\text{cold}}$, $\quad \text{Approach} = T_{\text{cold}} - T_{wb}$
>
> Units: °C.
>
> Example: design approaches are usually 3 to 8 °C; a smaller approach needs a larger and more expensive tower.

> [!example] Worked Example 5. Range, approach and condenser efficiency
> A condenser works at 10 kPa. The cooling water enters from the tower at 30 °C and leaves the condenser at 38 °C; the wet-bulb temperature of the air is 26 °C. (a) Find the range, the approach and the condenser efficiency. (b) On a humid afternoon the wet-bulb temperature rises to 29 °C. The tower keeps the same approach, and the heat load, the water flow and the condenser efficiency stay the same. Find the new condenser pressure.
>
> **Saturation temperature at 10 kPa** (Table A-5): $T_{\text{sat}} = 45.81\ \text{°C}$
>
> **(a) Range, approach, efficiency**
>
> $\text{Range} = T_{\text{hot}} - T_{\text{cold}} = 38\ \text{°C} - 30\ \text{°C} = 8\ \text{°C}$
>
> $\text{Approach} = T_{\text{cold}} - T_{wb} = 30\ \text{°C} - 26\ \text{°C} = 4\ \text{°C}$
>
> $\eta_{\text{cond}} = \dfrac{T_{cw,\text{out}} - T_{cw,\text{in}}}{T_{\text{sat}} - T_{cw,\text{in}}}$
>
> $\eta_{\text{cond}} = \dfrac{38 - 30}{45.81 - 30}$
>
> $\eta_{\text{cond}} = 0.5060$
>
> **(b) New condenser pressure**
>
> $T_{cw,\text{in}} = T_{wb} + \text{Approach} = 29\ \text{°C} + 4\ \text{°C} = 33\ \text{°C}$
>
> Same heat load and flow, so the same rise: $T_{cw,\text{out}} = 33\ \text{°C} + 8\ \text{°C} = 41\ \text{°C}$
>
> $T_{\text{sat}} = T_{cw,\text{in}} + \dfrac{T_{cw,\text{out}} - T_{cw,\text{in}}}{\eta_{\text{cond}}}$
>
> $T_{\text{sat}} = 33\ \text{°C} + \dfrac{8\ \text{°C}}{0.5060}$
>
> $T_{\text{sat}} = 48.81\ \text{°C}$
>
> Saturation pressure from Table A-4:
>
> | $T$ (°C) | $P_{\text{sat}}$ (kPa) |
> |---|---|
> | 45 | 9.5953 |
> | **48.81** | **11.696** |
> | 50 | 12.352 |
>
> Interpolation factor: $f = \dfrac{48.81 - 45}{50 - 45} = 0.762$
>
> $P_{\text{sat}} = 9.5953 + (0.762)(12.352 - 9.5953)$
>
> $P_{\text{sat}} = 11.70\ \text{kPa}$
>
> > [!success] Answer
> > (a) Range $= 8\ \text{°C}$; approach $= 4\ \text{°C}$; $\eta_{\text{cond}} = 50.6\ \%$.
> > (b) The condenser pressure rises from 10 kPa to $11.70\ \text{kPa}$.
>
> The condenser efficiency did not change, yet the back pressure rose by 17 %. The condenser efficiency measures the heat exchanger; the vacuum is set by the temperature of the water the tower can deliver, and that follows the wet-bulb temperature of the air. This is the reason a steam plant produces less power on hot, humid days.

> [!tip] Quick fact
> **Approach is measured from the wet-bulb temperature**, not the dry-bulb. Range is the cooling of the water.

### 4.7 Boiler feed pump

On the ground floor directly beneath the elevated deaerator tank sits a heavy multistage centrifugal pump built with a thick barrel casing and an electric motor or auxiliary steam turbine drive. It draws hot saturated water from the deaerator storage tank and boosts it past the high-pressure heaters to full boiler drum pressure to overcome both boiler pressure and piping friction. Because the suction water is near saturation, losing suction head causes flashing and cavitation inside the first impeller stage.

> [!tip] Quick fact
> The boiler feed pump takes suction from the deaerator and is normally the largest single auxiliary power consumer in a steam plant (roughly 1 to 2 % of turbine work in a subcritical unit).

> [!info] Boiler feed pump
> The pump that delivers the feedwater to the boiler at boiler pressure. The condensate from the condenser and the make-up water from the water treatment plant together form the total feedwater *(Agulan L2.0, slide 14)*. The feed pump takes the feedwater from the deaerator storage tank and delivers it, through the high-pressure heaters, to the boiler *(Agulan L2.0 PS, p. 4)*.

![[9.2-25-boiler-feed-pump.webp|450]]
*A multistage centrifugal boiler feed pump with its drive motor. Agulan L2.0, slide 15.*

Boiler feed pumps are almost always **multistage centrifugal pumps**. Each impeller adds head, and several stages in series build up the full boiler pressure. They are driven either by an electric motor (motor-driven, MDBFP) or by a small steam turbine of their own supplied with bled steam (turbine-driven, TDBFP) *(Mallare Deck 2, slide 17)*. A turbine drive avoids converting shaft work to electricity in the generator and back to shaft work in the motor, with the losses of both conversions, so large units usually use it.

The ideal work of the pump is $w_p = v\,\Delta P$ per kilogram of water *(Mallare Deck 2, slide 17)*. It is small against the turbine work, about 1 to 2 % of it for a subcritical unit, but it is taken from a very large output: the feed pump is usually the largest single auxiliary load in the plant, on the order of 10 MW in a 600 MW unit. The pump with efficiency and pressure losses is worked in [[Condensers, Cooling Towers and Feedwater Pumps]].

A plant has two sets of pumps on the feedwater line, and the board distinguishes them: the **condensate (extraction) pump** takes the water from the condenser hot well at a pressure below atmospheric and delivers it through the LP heaters to the deaerator; the **boiler feed pump** takes it from the deaerator and delivers it to the boiler.

### 4.8 Draught system

> [!info] Draught (draft) system
> The fans and chimney that produce the pressure difference needed to move the combustion air and flue gas through the plant against the resistance of the pipelines, air ducts, fuel bed, dampers, heat exchangers and chimney *(Agulan L2.0, slide 12)*.
>
> The forced draught (FD) fan supplies air from the atmosphere to the boiler at positive pressure; the induced draught (ID) fan, together with the chimney, draws the air and flue gas from the boiler and discharges them to the atmosphere *(Agulan L2.0, slide 12)*.

![[9.2-26-draught-system-schematic.webp|600]]
*Draught system: boiler, economiser, air preheater, fan and chimney along the gas path. Agulan L2.0, slide 13.*

| Arrangement | Fans | Furnace pressure | Notes |
|---|---|---|---|
| Natural draught | None; chimney only | Below atmospheric | Draught limited by chimney height and gas temperature |
| Forced draught | FD fan before the furnace | Above atmospheric | Clean cold air; high-efficiency backward-curved centrifugal fan |
| Induced draught | ID fan after the boiler, at the stack base | Below atmospheric | Fan handles hot, dusty, corrosive gas; built for robustness |
| Balanced draught | FD and ID fans together | Slightly below atmospheric (about $-1$ to $-5$ mm of water) | Standard for large plants; flame and flue gas cannot leak out of the furnace |

*(Mallare Deck 2, slide 19)*

The balanced-draught setting is a safety measure. With the furnace slightly below atmospheric pressure, any leak through a door or casing crack draws air in instead of pushing flame and carbon monoxide out into the boiler house. Draught calculations, fan power and chimney sizing are in [[Draft Systems and Chimneys]] and [[Fans and Blowers]].

> [!tip] Quick fact
> Forced draught: furnace above atmospheric. Induced: below. Balanced: slightly below, about $-1$ to $-5$ mm of water.

### 4.9 Economizer

Positioned in the cooler rear pass of the boiler downstream of the superheater and reheater, the economizer consists of horizontal banks of steel tubes carrying high-pressure feedwater upward while hot flue gas sweeps downward across the outside. It warms liquid feedwater close to saturation temperature before the water enters the boiler drum, cutting thermal shock at the drum and recovering heat that would otherwise exit the stack. If dissolved oxygen remains in the feedwater, internal pitting attacks these tubes first.

> [!tip] Quick fact
> Every 6 °C rise in feedwater temperature through the economizer improves boiler efficiency by roughly 1 % *(Mallare Deck 2, slide 21)*.

> [!info] Economizer
> A feedwater heater that takes its heat from the flue gases leaving the boiler *(Agulan L2.0, slide 22)*. It preheats the feedwater before it enters the boiler drum *(Agulan L2.0 PS, p. 3)*.
>
> The cost of an economizer is justified by the gain in efficiency it gives, and that gain depends on the flue gas temperature leaving the boiler and on the feedwater inlet temperature *(Agulan L2.0, slide 22)*.

The economizer lowers the flue gas temperature, and every degree taken out of the gas before the stack is heat that would otherwise have been lost. The usual rule of thumb is a gain of **about 1 % in boiler efficiency for every 6 °C rise in feedwater temperature** through the economizer *(Mallare Deck 2, slide 21)*.

| Type | Construction | Used with |
|---|---|---|
| Bare tube | Plain steel tubes | Coal and other dirty fuels: plain tubes resist clogging with ash and are cleaned easily by soot blowers |
| Finned tube | Tubes with extended metal fins for more surface | Clean fuels such as natural gas, including the heat recovery steam generators of combined-cycle plants |

*(Mallare Deck 2, slide 21)*

![[9.2-27-economizer-bare-tube.webp|500]]
*Bare-tube economizer coils. Mallare Deck 2, slide 21.*

![[9.2-28-economizer-finned-tube.webp|450]]
*Finned-tube economizer section. Mallare Deck 2, slide 21.*

The economizer and the regenerative feedwater heaters do the same thing at different points: both raise the feedwater temperature before it reaches the boiler. The heaters take the heat from steam bled out of the turbine; the economizer takes it from flue gas on its way to the stack. A real plant has both.

### 4.10 Air preheater

> [!info] Air preheater
> A heat exchanger that uses the flue gases leaving the economizer to preheat the combustion air before it is supplied to the furnace *(Agulan L2.0, slide 24)*.
>
> The preheated air is used for combustion and also to dry the coal before and during pulverizing *(Agulan L2.0, slide 24)*.

The air preheater recovers the last useful heat in the flue gas. Hot air speeds ignition and combustion, dries the pulverized coal, and lowers the stack loss. Raising the combustion air temperature by about 20 °C improves the boiler efficiency by about 1 %; a utility air preheater heats the air from ambient to about 250 to 350 °C.[^aph-20]

| Type | Construction | Notes |
|---|---|---|
| Recuperative (tubular or plate) | Flue gas on one side of a tube or plate wall, air on the other; heat passes through the wall | No moving parts; bulky |
| Regenerative (rotary, Ljungström) | A slowly rotating wheel packed with corrugated metal plates; each part of the wheel is heated in the gas stream, then turns into the air stream and gives the heat up | Compact and efficient; some air leaks to the gas side at the seals |

*(Mallare Deck 2, slide 22)*

![[9.2-29-air-preheater-recuperative.webp|550]]
*Recuperative (tubular) air preheater: flue gas through the tubes, air across them, guided by baffles. Mallare Deck 2, slide 22.*

![[9.2-30-air-preheater-regenerative.webp|400]]
*Regenerative (rotary) air preheater: incoming hot gas and fresh air pass through opposite halves of the rotating matrix. Mallare Deck 2, slide 22.*

**The acid dew point sets a limit.** Coal and oil contain sulfur, which burns to SO₂ and partly to SO₃. If a metal surface in the gas path, usually the cold end of the air preheater, falls below the acid dew point of the gas (roughly 120 to 150 °C for typical fuels), sulfuric acid condenses on it and corrodes it. This is why flue gas is not cooled to ambient temperature, even though the stack loss is the largest loss in the boiler.

> [!tip] Quick fact
> Economizer: heats feedwater, with flue gas. Air preheater: heats combustion air, with flue gas. Feedwater heaters: heat feedwater, with bled steam.

### 4.11 Deaerator

> [!info] Deaerator
> A device that removes oxygen and other dissolved gases (mainly CO₂) from the feedwater of a boiler. Dissolved oxygen in boiler feedwater causes serious corrosion in steam systems: it attacks the walls of pipes and other metal equipment and forms oxides (rust) *(Agulan L2.0, slide 26; Agulan L2.0 PS, p. 3)*.
>
> Deaerators are used wherever a boiler raises steam from feedwater, in power plants and throughout the process industries *(Agulan L2.0, slide 26)*.

![[9.2-31-deaerator-cutaway.webp|650]]
*Deaerator: the heater (deaerating) section on top, where the feedwater meets the heating steam and the gases are vented, and the storage tank below, from which the boiler feed pumps draw. Agulan L2.0, slide 27.*

The deaerator is an **open feedwater heater**. Steam bled from the turbine is mixed directly with the incoming condensate and heats it to the saturation temperature at the deaerator pressure. At that condition the dissolved gases leave the water and are vented from the top of the vessel.[^henry] The deaerator therefore does two jobs at once: it is one stage of regenerative feedwater heating, and it protects the boiler tubes from oxygen corrosion *(Mallare Deck 2, slide 23)*.

| Type | How the water is spread out |
|---|---|
| Spray type | The feedwater is sprayed (atomized) into a steam space |
| Tray type | The feedwater cascades down over staggered trays in thin films while the steam flows up through them |

*(Mallare Deck 2, slide 23)*

![[9.2-32-deaerator-tray-type.webp|450]]
*Tray-type deaerator: water enters at the top and falls over the trays; steam enters and rises; the non-condensable gases leave at the vent. Mallare Deck 2, slide 23.*

In the cycle analysis of [[Vapor and Combined Power Cycles]], the open heater is assumed to deliver saturated liquid. For a deaerator, reaching saturation is a physical requirement rather than a modeling simplification, because dissolved gases escape only at saturation temperature.

> [!tip] Quick fact
> **The deaerator is the open feedwater heater**, and it stands immediately ahead of the boiler feed pump.

### 4.12 Feedwater heaters

Arranged along the turbine hall floor in a cascade of increasing pressure, feedwater heaters are cylindrical steel shells that intercept steam bled partway through the turbine and use its latent heat to warm the returning condensate before it reaches the boiler. Low-pressure heaters sit between the condensate extraction pump and the deaerator, while thick-walled high-pressure heaters sit after the boiler feed pump. Without regenerative heaters, the boiler would have to burn extra fuel just to bring cold condensate up to saturation.

> [!tip] Quick fact
> Open feedwater heaters mix bled steam and feedwater at the same pressure (requiring a pump after each heater); closed heaters keep the two streams separated by tubes so one feed pump can serve several stages.

> [!info] Feedwater heater
> A heat exchanger that raises the temperature of the feedwater with steam extracted (bled) from various stages of the turbine. The condensate pump delivers the condensate through the low-pressure heaters; the feed pump delivers it through the high-pressure heaters *(Agulan L2.0 PS, p. 4)*.

Feedwater heaters are either **open** (direct contact, the deaerator) or **closed** (shell-and-tube, with the bled steam condensing on the outside of the tubes). Heating the feedwater with bled steam raises the mean temperature of heat addition in the boiler and is the regenerative cycle; the mass balances and the heater arrangements are in [[Vapor and Combined Power Cycles]].

![[9.2-34-open-vs-closed-feedwater-heater.webp|680]]
*Comparison of an open (direct-contact) feedwater heater and a closed (shell-and-tube) feedwater heater.*

---

## 5. Advantages and disadvantages of the steam power plant

*(Agulan L2.0, slides 35 to 36; Agulan L2.0 PS, p. 3)*

When utilities decide how to meet continuous grid demand, a coal-fired steam plant trades lower fuel cost per kilowatt-hour and siting flexibility against heavy water demand, long start-up times, and stack emissions. Because boilers take hours to warm up without thermal shock, steam stations operate best as continuous base-load units rather than peaking plants.

> [!tip] Quick fact
> Steam plants dominate base-load duty where cheap solid fuel and abundant cooling water are available, whereas diesel and gas-turbine plants serve isolated grids or peak loads.

![[9.2-35-steam-plant-tradeoffs.webp|640]]
*Typical overall efficiency ranges and grid dispatch roles of steam power plants compared with other prime-mover plants.*

| Advantages | Disadvantages |
|---|---|
| The fuel (coal) is cheap, and the cost of generation is lower than that of a diesel plant. | It pollutes the atmosphere with smoke, fumes, fly ash, SO₂, NOₓ and CO₂. |
| The initial cost is lower than that of hydroelectric and nuclear plants.[^initial-cost] | Maintenance and operating costs are high. |
| It needs less space than a hydroelectric plant. | The cost of the plant rises with steam pressure and temperature. |
| It can be built anywhere, whether or not coal is found there; coal is brought to the site by rail, road or sea. | Erection and commissioning take a long time. |
| It can be located near the load centre or the industries it serves, which reduces transmission cost and losses. | Transport and handling of the fuel are a major difficulty for plants far from the coal fields. |
| Part of the steam can be supplied as process steam to industry. | The plant life is about 30 to 40 years, shorter than that of a hydroelectric plant.[^hydro-life] |
| Generation is continuous; it does not depend on weather, season or water flow. | The fuel is non-renewable. |
| It can follow moderate changes in load within its running range.[^load-follow] | The overall efficiency (about 30 to 40 %) is lower than that of diesel and combined-cycle plants, and the cost of generation is higher than that of hydroelectric plants. |
| | It needs a large and reliable supply of cooling water (Worked Example 3). |

---

## 6. Self-checks

> [!question]- 1. Why is the boiler feed pump placed after the deaerator, and not directly after the condenser?
> > [!success]- Answer
> > The deaerator works at low pressure (a few hundred kPa to about 1 MPa), so the condensate extraction pump only has to lift the water from the condenser hot well to that pressure. The deaerator storage tank is set high above the feed pump, and the saturated water in it gives the feed pump enough suction head to avoid cavitation. Placing the deaerator ahead of the feed pump also removes the oxygen before the water reaches the high-pressure heaters, the economizer and the boiler, where corrosion is most damaging.

> [!question]- 2. A boiler is rated at 24 MPa and 566 °C. Would you expect it to have a steam drum?
> > [!success]- Answer
> > No. 24 MPa is above the critical pressure of water (22.06 MPa). There is no liquid-vapor phase change and no saturated steam to separate from saturated water, so the boiler is a once-through (drumless) supercritical unit.

> [!question]- 3. The lesson says a 400 MW plant burns 5000 to 6000 t of coal per day. How much would a 400 MW unit with an overall efficiency of 38 % burn if it fired imported bituminous coal of 27,000 kJ/kg?
> > [!success]- Answer
> > $\dot Q_f = P_e/\eta_o = 400{,}000\ \text{kW}/0.38 = 1{,}052{,}632\ \text{kW}$
> >
> > $\dot m_f = \dot Q_f/\text{HV} = 1{,}052{,}632\ \text{kJ/s} / 27{,}000\ \text{kJ/kg} = 38.99\ \text{kg/s}$
> >
> > $m_{f,\text{day}} = (38.99\ \text{kg/s})(86{,}400\ \text{s/day}) = 3368\ \text{t/day}$
> >
> > About 3400 t/day: the lesson's figure is for a lower-grade coal.

> [!question]- 4. Fouling of the fill raises a cooling tower's approach from 4 °C to 9 °C while the wet-bulb temperature, heat load, water flow and condenser stay the same. The condenser was at 10 kPa. What happens to the condenser pressure, the condenser efficiency and the turbine output?
> > [!success]- Answer
> > The water returns to the condenser 5 °C warmer. With the same load and flow the range is unchanged, and with the same condenser the efficiency $\eta_{\text{cond}}$ is unchanged, so $T_{\text{sat}} - T_{cw,\text{in}}$ is unchanged and the condensing temperature rises by the same 5 °C, from 45.81 °C to 50.81 °C.
> >
> > From Table A-4 between 50 °C (12.352 kPa) and 55 °C (15.763 kPa): $f = 0.162$, $P_{\text{sat}} = 12.352 + (0.162)(3.411) = 12.90\ \text{kPa}$.
> >
> > The condenser pressure rises from 10 to about 12.9 kPa, the condenser efficiency does not change, and the turbine output falls because the enthalpy drop to the higher back pressure is smaller.

> [!question]- 5. Why is the jet condenser rarely used in power plants, when the deaerator, which also mixes steam and water directly, is standard?
> > [!success]- Answer
> > The deaerator mixes bled steam with condensate that is already boiler-quality water, so direct contact costs nothing in purity. A jet condenser mixes the turbine exhaust with raw cooling water, so the condensate is contaminated and cannot be returned to a high-pressure boiler without full treatment. Direct contact itself is acceptable in a deaerator; a jet condenser is avoided because raw cooling water contaminates the boiler feedwater.

> [!question]- 6. A furnace designed for balanced draught is found running slightly above atmospheric pressure. What is the hazard, and what would you check first?
> > [!success]- Answer
> > Flame and flue gas, including carbon monoxide, can be pushed out through doors, inspection ports and casing cracks into the boiler house. The furnace pressure is set by the balance between the FD fan pushing air in and the ID fan drawing gas out, so the first check is that balance: the ID fan (damper position, speed, or a blocked gas path such as a choked air preheater or precipitator) against the FD fan loading.

> [!question]- 7. Why is the air preheater the last heat exchanger in the gas path, and why is the flue gas not cooled to near ambient temperature in it?
> > [!success]- Answer
> > Each heat sink is matched to the gas temperature it needs. Superheated steam requires the highest gas temperature, feedwater takes intermediate-temperature gas, and ambient combustion air can still absorb heat from the coolest gas before the stack. The gas is not cooled much below about 120 to 150 °C because the cold end of the preheater would then fall below the acid dew point, and sulfuric acid would condense on it and corrode it.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Overall plant efficiency, heat rate, and daily fuel or ash mass
- **Spot it:** Given stage efficiencies ($\eta_b$, $\eta_{\text{cycle}}$, $\eta_m$, $\eta_g$), electrical output $P_e$, and fuel heating value $\text{HV}$; asked for $\eta_o$, heat rate, or fuel/ash rate per day.
- **3-Minute Steps:**
  1. Multiply all series efficiencies: $\eta_o = \eta_b\,\eta_{\text{cycle}}\,\eta_m\,\eta_g$.
  2. Compute heat rate: $\text{HR} = 3600 / \eta_o$ (kJ/kWh).
  3. Find fuel heat input rate $\dot Q_f = P_e / \eta_o$ (kW), then mass rate $\dot m_f = \dot Q_f / \text{HV}$ (kg/s), and multiply by $86{,}400 / 1000 = 86.4$ for tonnes per day.
- **Traps & conventions:** Never average efficiencies; always multiply them. Check whether $\eta_b$ already includes combustion efficiency.
- **Sanity check:** Coal steam plants land between 28 % and 42 % overall efficiency (heat rate roughly 8,500 to 12,800 kJ/kWh).

### Pattern 2: Condenser heat load, cooling-water flow, range, approach, and condenser efficiency
- **Spot it:** Given plant output $P_e$, $\eta_o$ and $\eta_b$ (or steam flow $\dot m_s$ and exhaust enthalpy $h_2$), plus cooling-water temperatures $T_{cw,\text{in}}$, $T_{cw,\text{out}}$, and $T_{wb}$.
- **3-Minute Steps:**
  1. Find condenser heat rejection: either $\dot Q_R = \eta_b(P_e/\eta_o) - P_e$ (from plant balance) or $\dot Q_R = \dot m_s(h_2 - h_f)$.
  2. Solve cooling-water flow: $\dot m_{cw} = \dot Q_R / (c_p\,\Delta T_{cw})$ with $c_p = 4.187\ \text{kJ/kg}\cdot\text{°C}$.
  3. Evaluate tower and condenser metrics: $\text{Range} = T_{cw,\text{out}} - T_{cw,\text{in}}$, $\text{Approach} = T_{cw,\text{in}} - T_{wb}$, and $\eta_{\text{cond}} = (T_{cw,\text{out}} - T_{cw,\text{in}}) / (T_{\text{sat}} - T_{cw,\text{in}})$.
- **Traps & conventions:** Approach uses the cold water leaving the tower ($T_{cw,\text{in}}$ to the condenser), minus wet-bulb temperature $T_{wb}$. Always look up $T_{\text{sat}}$ at the condenser absolute pressure.
- **Sanity check:** $\dot Q_R$ is typically 1.3 to 1.6 times $P_e$, and $\dot m_{cw}$ is around 35 to 40 kg/s per MW generated.

### Pattern 3: Generator synchronous speed and pole count
- **Spot it:** Given grid frequency $f$ (60 Hz in the Philippines) and either speed $N$ (rpm) or number of poles $p$.
- **3-Minute Steps:**
  1. Use $N = 120f / p$ or solve for $p = 120f / N$.
- **Traps & conventions:** Number of poles $p$ must always be an even integer (2, 4, 6, ...). Use 60 Hz for Philippine board problems unless 50 Hz is explicitly stated.
- **Sanity check:** At 60 Hz, a 2-pole turbo-alternator turns at 3,600 rpm and a 4-pole unit at 1,800 rpm.

### Pattern 4: Rankine and reheat cycle efficiency (ALCO board items)
- **Spot it:** Given boiler/reheat/condenser pressures and temperatures, plus turbine stage efficiency $\eta_T$ if non-ideal.
- **3-Minute Steps:**
  1. Find isentropic exhaust quality $x = (s_{\text{in}} - s_f)/s_{fg}$ and enthalpy $h_s = h_f + x h_{fg}$ (or interpolate in superheat table for intermediate reheat pressure).
  2. If $\eta_T < 1$, compute actual exit enthalpy $h_a = h_{\text{in}} - \eta_T(h_{\text{in}} - h_s)$ before computing reheat heat added.
  3. Compute pump work $w_p = v_f(P_{\text{high}} - P_{\text{low}})$ (with $P$ in kPa for kJ/kg), then $\eta = (w_T - w_p) / q_A$.
- **Traps & conventions:** When reheat has an actual HP stage efficiency $\eta_T$, the reheater receives steam at $h_{2a}$ (not $h_{2s}$), so $q_{\text{reheat}} = h_3 - h_{2a}$.
- **Sanity check:** Ideal Rankine efficiencies land around 25 to 35 %; reheat cycles reach 35 to 42 %.

### Pattern 5: Open feedwater heater bleed fraction and cogeneration efficiency
- **Spot it:** Given turbine inlet, extraction (bleed) state $h_2$, condenser state $h_3$, and open FWH outlet $h_6$ (saturated liquid at bleed pressure); or process heat fraction in a back-pressure cogeneration unit.
- **3-Minute Steps:**
  1. For an open FWH: $h_5 = h_f(\text{cond}) + v_f(P_{\text{bleed}} - P_{\text{cond}})$, then bleed fraction $m = (h_6 - h_5) / (h_2 - h_5)$.
  2. Compute total turbine work $w_T = (h_1 - h_2) + (1 - m)(h_2 - h_3)$ and heat added $q_A = h_1 - h_7$.
  3. For cogeneration: $\eta_{\text{cog}} = (w_T + q_{\text{process}}) / q_{\text{fuel}}$, where $q_{\text{fuel}} = (h_1 - h_{\text{return}}) / \eta_b$.
- **Traps & conventions:** In cogeneration problems, check whether process heat uses the actual turbine exhaust enthalpy $h_{2a}$ or the isentropic $h_{2s}$ (verify the problem's convention).
- **Sanity check:** Single-heater bleed fraction $m$ is typically 0.15 to 0.25; cogeneration utilization $\eta_{\text{cog}}$ typically reaches 65 to 80 %.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units |
|---|---|---|
| Overall (station) efficiency | $\eta_o = \dfrac{P_e}{\dot m_f\,\text{HV}} = \eta_b\,\eta_{\text{cycle}}\,\eta_m\,\eta_g$ | dimensionless |
| Heat rate | $\text{HR} = \dfrac{3600}{\eta_o}$ | kJ/kWh |
| Fuel rate | $\dot m_f = \dfrac{P_e}{\eta_o\,\text{HV}}$ | kg/s (with $P_e$ in kW, HV in kJ/kg) |
| Specific fuel consumption | $\dfrac{\dot m_f}{P_e} = \dfrac{\text{HR}}{\text{HV}}$ | kg/kWh |
| Heat to the steam | $\dot Q_A = \eta_b\,\dot m_f\,\text{HV}$ | kW |
| Condenser heat load (neglecting pump work and generator loss) | $\dot Q_R = \dot Q_A - P_e$ | kW |
| Cooling water flow | $\dot m_{cw} = \dfrac{\dot Q_R}{c_p\,(T_{cw,\text{out}} - T_{cw,\text{in}})}$ | kg/s |
| Synchronous speed | $N = \dfrac{120 f}{p}$ | rpm |
| Condenser efficiency | $\eta_{\text{cond}} = \dfrac{T_{cw,\text{out}} - T_{cw,\text{in}}}{T_{\text{sat}} - T_{cw,\text{in}}}$ | dimensionless |
| Cooling tower range | $\text{Range} = T_{\text{hot}} - T_{\text{cold}}$ | °C |
| Cooling tower approach | $\text{Approach} = T_{\text{cold}} - T_{wb}$ | °C |
| Ideal pump work | $w_p = v\,\Delta P$ | kJ/kg (with $v$ in m³/kg, $\Delta P$ in kPa) |

Constants: $1\ \text{kWh} = 3600\ \text{kJ}$; $c_{p,\text{water}} = 4.187\ \text{kJ/kg·°C}$; critical point of water 22.06 MPa, 373.95 °C; $1\ \text{kgf/cm}^2 = 98.0665\ \text{kPa}$; Philippine grid frequency 60 Hz.

---

## Appendix B. Board traps

1. **Condensate pump and boiler feed pump are separate machines:** the condensate extraction pump lifts water from the hot well to the deaerator, whereas the boiler feed pump delivers it from the deaerator to the boiler.
2. **Three efficiencies use two denominators:** cycle efficiency divides by the heat reaching the steam, boiler efficiency divides by the fuel energy for the boiler alone, and overall efficiency divides by the fuel energy for the whole station (and only the overall efficiency gives the heat rate $3600/\eta_o$).
3. **What each heat exchanger heats.** Economizer: feedwater, with flue gas. Air preheater: combustion air, with flue gas. Superheater: saturated steam from the drum. Reheater: steam returned from the HP turbine. Feedwater heaters: feedwater, with bled steam.
4. **Order along the gas path:** furnace, superheater and reheater, economizer, air preheater, precipitator, ID fan, chimney. The air path: FD fan, air preheater, furnace.
5. **Supercritical boilers have no drum.** Above 22.06 MPa there is no phase change to separate.
6. **The deaerator is the open feedwater heater,** and it stands immediately ahead of the boiler feed pump.
7. **Surface condenser:** condensate kept pure and returned to the boiler. **Jet condenser:** condensate mixed with cooling water.
8. **Approach is measured from the wet-bulb temperature,** not the dry-bulb temperature. Range is the cooling of the water; approach is how close it comes to the wet bulb.
9. **Generator poles come in pairs;** $N = 120f/p$ with $f = 60\ \text{Hz}$ in the Philippines: 2 poles, 3600 rpm; 4 poles, 1800 rpm.
10. **Draught and furnace pressure:** forced draught, above atmospheric; induced draught, below; balanced draught, slightly below (about $-1$ to $-5$ mm of water).
11. **Hydrogen cooling of generators:** chosen for low density (less windage loss) and high thermal conductivity (better heat removal).
12. **A constant condenser efficiency does not mean a constant vacuum.** Warmer cooling water raises the condenser pressure even when the condenser performs exactly as before.
13. **The condenser's first purpose is a low back pressure** (more turbine work); recovering pure condensate is the second.
14. **Reheat heat uses the actual exit of the high-pressure stage,** not the isentropic one, whenever a stage efficiency is given. The book's No. 13 misses this.
15. **Tons of coal.** ALCO No. 8 uses short tons (907 kg). "Tons" in a Philippine board item with kcal/kg data may be short or metric; check which the choices match.
16. **A distractor can sit in the stem.** No. 8 gives a boiler efficiency (86 %) that the station efficiency does not use, since the heating value of the coal already defines the heat input.
17. **Isentropic exhaust quality $x$ cannot pass 1.** If the formula gives $x > 1$ the steam is superheated at that pressure; read $h$ from the superheat table.
18. **Rounding $x$ moves $h$.** $x$ to three decimals shifts $h_2$ by about 0.8 kJ/kg when $h_{fg}$ is 2358; board choices follow the rounded work (Nos. 29 and 30).
19. **Units in a mixed stem.** Heating values in kcal/kg need 4.187 kJ/kcal; pressures in kPa and MPa in the same stem need one unit before $v\,\Delta P$.
20. **Mass flows through a bleed cycle:** the condenser carries $(1 - m)$, the boiler feed pump carries 1, and the turbine work after the extraction point uses $(1 - m)$.

---

## Appendix C. Source index

**Agulan, Lesson 2.0 Steam Power Plant (37 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 | Title | Not used (title slide) |
| 2 | Midterm topics | Not used (course outline) |
| 3 | Learning objectives | Overview |
| 4 | Energy conversion chain | §1.3 |
| 5 | Purpose of the steam power plant | §1.1 |
| 6 | Principle of the steam power plant (figure) | §1.2 |
| 7 | Main components and heat recovery parts | §4, component table |
| 8 to 9 | Steam boiler function | §4.1 |
| 10 to 11 | Steam turbine function | §4.3 |
| 12 to 13 | Draught system function | §4.8 |
| 14 to 15 | Boiler feed pump function | §4.7 |
| 16 to 17 | Condenser function | §4.5 |
| 18 to 19 | Cooling tower function | §4.6 |
| 20 to 21 | Electrical generator function | §4.4 |
| 22 to 23 | Economizer function | §4.9 |
| 24 to 25 | Air heater function | §4.10, footnote aph-20 |
| 26 to 27 | Deaerator function | §4.11 |
| 28 | General layout of a coal-fired plant | §2.2 |
| 29 | Flow diagram of a coal-fired plant | §2.3 |
| 30 | Division of a coal-fired plant (four circuits) | §2.4 |
| 31 | Coal and ash circuit | §3.1, Worked Example 2 |
| 32 | Air and flue gas circuit | §3.2, footnote flue-order |
| 33 | Feedwater and steam circuit | §3.3, footnote steam-cond |
| 34 | Cooling water circuit | §3.4, footnote cw-temp |
| 35 | Advantages | §5, footnote initial-cost |
| 36 | Disadvantages | §5, footnote hydro-life |
| 37 | Closing ("Next meeting: Steam Boiler") | Not used (closing slide) |

**Agulan, Lesson 2.0 Problem Solving handout**

| Pages | Content | Placed in |
|---|---|---|
| 1 | Learning objectives; introduction; basic principle; energy chain figure | §1, §1.3 |
| 2 | Working principle; typical layout; four circuits (1 to 3) | §1.2, §2.1, §3.1 to §3.3 |
| 3 | Cooling water circuit; advantages and disadvantages; major components 1 to 6 | §3.4, §5 (footnote load-follow), §4 (footnote superheater) |
| 4, items 7 to 9 | Feed water pump, feed water heater, generator | §4.7, §4.12, §4.4 |
| 4 (§2.4) onward | Steam boilers, prime movers, condensers, pumps, draft | [[Steam Generators (Boilers)]] to [[Draft Systems and Chimneys]] |
| 14 (figure) | Balanced-draught gas path with ESP after the air preheater | §3.2 |

**Mallare, 02 Steam Power Plant v1.1 (slides 1 to 24 of 60)**

| Slides | Content | Placed in |
|---|---|---|
| 1 | Title | Not used (title slide) |
| 2 | Introduction: core principle, modified Rankine cycle, key conversions | §1.2, §1.3 |
| 3 | Typical layout | §2.1 |
| 4 | Section divider | Not used |
| 5 | The four circuits | §3 |
| 6 | Coal and ash circuit | §3.1 |
| 7 | Air and gas circuit | §3.2 |
| 8 | Feedwater and steam circuit | §3.3 |
| 9 | Cooling water circuit | §3.4 |
| 10 | Section divider | Not used |
| 11 | Boiler: fire-tube, water-tube, subcritical, supercritical | §4.1, footnote flash |
| 12 | Steam prime mover: engine and turbine | §4.3 |
| 13 | Impulse and reaction turbines; HP, IP, LP; isentropic efficiency | §4.3 |
| 14 | Generator: poles, speed, cooling | §4.4 |
| 15 | Condenser: surface and jet; condenser efficiency | §4.5 |
| 16 | Cooling tower: natural and mechanical draught; range and approach | §4.6 |
| 17 | Boiler feed pump: MDBFP, TDBFP; pump work | §4.7 |
| 18 | Section divider | Not used |
| 19 | Draught fans: FD, ID, balanced | §4.8 |
| 20 | Section divider | Not used |
| 21 | Economizer: bare and finned tube | §4.9 |
| 22 | Air preheater: recuperative and regenerative | §4.10 |
| 23 | Deaerator: spray and tray type | §4.11, footnote henry |
| 24 | Section divider | Not used |
| 25 to 59 | Boiler performance and energy balance | [[Steam Generators (Boilers)]] |

**ALCO, PIPE ALCO Book, Steam Cycles (printed pp. 97 to 122)**

| Printed pages | ALCO items | Placed in |
|---|---|---|
| 97 to 99 | Steam Cycles No. 1 to 4 | §3.5 Worked Example A1, short checks |
| 100 to 101 | No. 5, No. 6 | §3.5 short checks, Worked Example A2 |
| 102 to 104 | No. 7 to 9 | §3.5 short checks (No. 7 omitted) |
| 104 to 106 | No. 10, No. 11 | §3.5 Worked Example A6, short checks |
| 106 to 110 | No. 12 to 14 | §3.5 Worked Examples A3, A4, A5 |
| 110 to 122 | No. 15 to 33 | §3.5 short checks |

---

### Generated diagrams added during retrofit

| Figure | Section | Description |
|---|---|---|
| `9.2-33-superheater-and-reheater-ts.webp` | §4.2 | T-s diagram and boiler flue-gas path order showing radiant/convective superheater and reheater |
| `9.2-34-open-vs-closed-feedwater-heater.webp` | §4.12 | Comparison of open (direct-contact) and closed (shell-and-tube) feedwater heaters |
| `9.2-35-steam-plant-tradeoffs.webp` | §5 | Overall efficiency ranges and grid dispatch roles of steam plants vs. competing prime movers |

[^bfp-label]: The figure labels part 7, the pump directly after the condenser, "boiler feed pump." In a plant with a deaerator, the pump that takes water from the condenser hot well is the condensate extraction pump; the boiler feed pump is downstream of the deaerator (part 12) and delivers to the boiler. This diagram depicts the feed train with a single pump.

[^flue-order]: The slide, following the textbook figure of slide 30, places the dust collector directly after the boiler, ahead of the economizer and the air preheater. That arrangement (a hot-side precipitator) exists, but in most pulverized-coal units the electrostatic precipitator or fabric filter stands after the air preheater, where the gas is cooler and smaller in volume, and ahead of the ID fan, which it protects from ash erosion. The gas path in the callout follows the usual modern order, which is also the order shown in the L2.0 PS handout (p. 14).

[^steam-cond]: The slide gives the main steam condition as "about 600 °C at a pressure of 30 MPa (300 kg/cm²)." That is an ultra-supercritical condition, found only in the newest units, and 300 kgf/cm² is 29.4 MPa rather than 30 MPa. Typical main steam conditions: subcritical drum units about 16 to 18 MPa and 538 to 540 °C; supercritical units about 24 to 25 MPa and 540 to 570 °C; ultra-supercritical units about 25 to 30 MPa and 600 °C or more.

[^cw-temp]: The slide gives cooling water entering at 10 to 15 °C and leaving at 20 to 25 °C. Those temperatures describe a temperate climate. For a Philippine plant the river, sea or tower water is at about 28 to 32 °C and leaves the condenser some 8 to 10 °C warmer; the condensing temperature is then about 40 to 48 °C and the condenser pressure about 7 to 11 kPa.

[^flash]: The slide says that in a supercritical boiler "water flashes directly to steam." Flashing is the sudden partial evaporation of a liquid when its pressure falls, and nothing of that kind occurs here. Above the critical pressure there is no phase change at all: the density and the other properties change continuously, though steeply near the pseudo-critical temperature, as the fluid is heated from a liquid-like to a vapor-like state.

[^superheater]: The handout defines the superheater as "a device in a steam engine that heats the steam generated by the boiler again." The superheater is part of the steam generator, not of the engine or turbine. It is a bank of tubes in the boiler gas path, and it heats the saturated steam leaving the drum above its saturation temperature for the first time. Heating the steam again after it has partly expanded in the turbine is the job of the reheater.

[^aph-20]: The slide says "an increase in air temperature of 20 degrees can be achieved by this method." That understates what an air preheater does. The figure of 20 °C belongs to the usual rule that every 20 °C rise in combustion air temperature improves boiler efficiency by about 1 %. The air preheater of a utility boiler raises the air temperature by some 200 to 300 °C, to about 250 to 350 °C.

[^henry]: The slide says that heating the water to its boiling point "lowers gas solubility to zero." A higher temperature does lower the solubility of oxygen and CO₂, but the gases leave the water because of Henry's law: the equilibrium concentration of a dissolved gas is proportional to the partial pressure of that gas above the liquid. At saturation the space above the water is almost pure steam, the partial pressures of O₂ and CO₂ there are close to zero, and the dissolved gases come out of solution and are vented. A well-operated deaerator reduces dissolved oxygen to about 7 ppb (0.005 cm³/L) rather than exact zero.

[^initial-cost]: The slide says the initial cost is "less as compared to other generating plants." It is less than that of hydroelectric and nuclear plants of the same capacity, which is how the handout states it. Diesel and gas turbine plants cost less per kilowatt to build than a coal-fired steam plant.

[^hydro-life]: The slide gives the life of a hydroelectric plant as 1 to 2 centuries. Hydroelectric plants are usually given a design or economic life of 50 to 100 years; the dam and civil works can last longer, but the turbines and generators are refurbished or replaced within that period. The oldest plants still in service have run for somewhat over a century.

[^load-follow]: The handout lists "it can respond to rapidly changing loads" as an advantage. A large coal-fired steam plant takes several hours to start from cold, and the rate at which it can change load is limited by the thermal stresses in its thick-walled drum, headers and turbine casing. It can follow moderate load changes within its running range, but it is normally run on base load; diesel, gas turbine and hydroelectric units respond much faster ([[Variable Load Problems]]).

[^reheat-temp]: The stem says 480 °C, the solution heading reads "485 °C (Table 3)" and the sketch says 400 °C. The numbers used ($h_1 = 3348.4$, $s_1 = 6.6586$) are those of 8 MPa and 480 °C, so 480 °C is the throttle temperature. The 2 MPa entries the book interpolates ($s$ = 6.6388 and 6.6828) belong to its own table and differ from Cengel's table A-6 rows at the same pressure, which is the old-table split noted above.

[^sc13]: The book's solution finds $h_2$ at the *isentropic* end of the high-pressure stage, applies the 75 % engine efficiency to the work, and then adds the reheat heat as $h_3 - h_2$ with the isentropic $h_2$. With a 75 % stage efficiency the steam leaves the high-pressure stage hotter than the isentropic state, at $h_{2a} = 3089.71$, so the reheater adds only $3548.5 - 3089.71 = 458.79$ kJ/kg, not 573.59. The book therefore overstates the heat added and gets $W_{net}/Q_A = 1338.51/3883.97 = 34.46$ %. The work (1352.4 kJ/kg) and the pump work (13.89 kJ/kg) agree with the corrected values. The corrected efficiency is 35.51 %. If the exam key shows 34.46 %, the key follows the book.

[^sc10]: The book obtains $W_T = 361.55$ and $Q_R = 2156.81$ because it rounds $x_2$ to 0.9871 before computing $h_2$; the efficiency is 69.16 % either way. "Process heat equals 90 % of ($h_2 - h_3$)" uses the isentropic exhaust enthalpy for the steam going to the heating system, which is the book's reading; with the actual exhaust state (higher enthalpy) the process heat would be somewhat larger.

[^sc1]: The same arithmetic with Cengel's 50 kPa row ($h_f = 340.54$, $h_{fg} = 2304.7$, $s_f = 1.0912$, $s_{fg} = 6.5019$; *standard textbook result*) and the book's state 1 gives 25.56 %, against 25.55 % from the book's table. State 1 is also read to the book's table (2.5 MPa saturated vapor, $h_g = 2803.1$), so the comparison covers only the condenser row.

[^sc8]: The book computes the heat input as $\dfrac{(9800)(907)}{(24)(3600)}(6388.9 \times 4.187) = 2{,}752{,}001$ kW and then writes 2,755,001 in the efficiency line; the 33.07 % answer is from 2,752,001. With metric tons (1000 kg) the efficiency would be 29.99 %, choice A (30 %). The choices include both 30 % and 33 %; the book's key is 33.07 %, with 907 kg to the ton.

[^sc11]: With $s_1 = 6.7690$ and $s_g(600\ \text{kPa}) = 4.8288 + 1.9312 = 6.7600$, the isentropic state at 600 kPa is slightly superheated ($x = 1.0019$ by the formula, which cannot be). The book takes $x = 1.00$ and $h_2 = 2756.9$. Using $x = 1.0019$ would give $h_2 = 2760.7$ and 15,676 kW. The choice list has 15,646.8, the book's value.

[^sc16]: The book's answer line reads 2.725 kg/s (choice A). Computing $0.90 \times 0.865 \times (2763.5 - 697.22)/(697.22 - 105.5)$ gives 2.7185 kg/s. The two differ by 0.2 %.

[^sc19]: The book finds $x_2 = 1.0077$ from $s = 6.7976$, caps it at 1.0 and uses $h_2 = 2756.86$, which gives 79.81 %. At 600 kPa the saturated vapor has $s_g = 6.7600$, so the isentropic state is superheated; the formula extrapolated past saturation gives $h_2 \approx 2773$ kJ/kg and an efficiency near 79.7 %. The book itself notes that no choice fits (60, 50, 65, 55). The method (turbine work from both flows, plus condenser-side process heat, over the boiler heat) is what the item tests.

[^sc28]: The book's fraction is 0.2364 ($h_5 = 289.23 + 0.0010223\,(2000 - 30) = 291.24$; $h_6 = 908.79$). The choice list has 0.23464, which is 0.8 % lower; take the computed value.

[^sc29]: The book rounds $x$ to 0.864 before computing $h_2$ (2288.9 instead of 2289.78), and in No. 29 it types 3530 for 3530.9 in the work line yet prints 1197.10 kJ/kg. The unrounded value is 1196.3 kJ/kg; the printed choice is the book's. In No. 30 the same rounding gives 46.54 MW in the book and 46.51 MW unrounded. Both differences are under 0.1 %.

[^sc32]: The stem says 560 °C; the work uses $h = 3430.5$ and $s = 6.2897$ labelled "25 MPa and 580 °C". The 74.26 % exit quality follows from the printed $s$. Treat 560 versus 580 °C as a misprint in the book.
