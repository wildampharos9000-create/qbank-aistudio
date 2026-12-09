---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Diesel & gas engine power plants"
subtopic:
  - "Engine types & construction"
  - "Engine auxiliaries & systems"
  - "Fuel injection & ignition"
  - "Performance: MEP, power & efficiency"
concepts:
  - Diesel power plant; energy conversion; applications
  - Compression ignition; four-stroke and two-stroke engines
  - Engine classification and parts
  - Fuel, air intake, exhaust, cooling, lubrication, starting and governing systems
  - Fuel injection; combustion in the CI engine; diesel knock
  - Heat supplied, air-fuel ratio, displacement, piston speed
  - Indicated, brake and friction power; mean effective pressures; Morse test
  - Mechanical, generator, thermal and engine efficiencies; volumetric efficiency
  - Specific fuel consumption and heat rate
  - Heat balance; closed cooling system; waste heat recovery boiler
  - Engine operation at altitude
sources:
  - "Agulan, Lesson 4.0 Diesel Power Plant (31 slides)"
  - "Agulan, Lesson 4.0 Diesel Power Plant Problem Solving handout (10 pages, problems 1-10)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 4 Diesel Power Plant: pp. 303-324"
  - "Mallare, 04 Diesel Power Plant Performance Analysis Problems (the same ten problems)"
  - "Superseded Variable Load and Diesel 1-Day Reading Pack, afternoon (carried over and corrected)"
  - "ALCO PIPE problem-and-solution book, Diesel Power Plant Nos. 1 to 51 (PDF pp. 83 to 97; printed pp. 158 to 187)"
  - "Labra, Power Plant Engineering Reviewer, pp. 27-31"
  - "AERC Day 15 Power Plant Engineering Handout, pp. 1-4"
  - "PIPE Reviewer Lesson Day 8 (Diesel Power Plant), pp. 11-25"
  - "PIPE Reviewer - Summarized, p. 23"
status: unread
board-subject: PIPE
tags:
  - Diesel-and-gas-engine-power-plants
  - Engine-types-and-construction
  - Engine-auxiliaries-and-systems
  - Fuel-injection-and-ignition
  - Performance-MEP-power-and-efficiency
semester: 4th Year - 1st Semester
needs:
  - "[[Gas Power Cycles]]"
  - "[[Combustion and Flue Gas Analysis]]"
  - "[[Conduction, Convection, Radiation and Heat Exchangers]]"
---

# Diesel Power Plants

> [!abstract] Overview
> - **The diesel power plant:** physical setup, energy conversion chain, and where diesel units fit in a grid.
> - **The engine:** compression ignition, four-stroke and two-stroke operation, classification, and principal parts.
> - **The plant systems:** fuel supply, air intake and supercharging, exhaust, cooling, lubrication, starting, governing, and the alternator.
> - **Fuel injection and combustion:** injection systems, the phases of combustion, diesel knock, combustion chambers.
> - **Advantages and disadvantages** of the diesel plant.
> - **Performance:** heat supplied, air-fuel ratio, displacement, indicated, brake and friction power, mean effective pressures, the Morse test, the efficiencies, specific fuel consumption and heat rate.
> - **Heat balance:** where the fuel energy goes, the closed cooling system, and the waste heat recovery boiler.
> - **Operation at altitude:** what stays constant, and the correction of power for pressure and temperature.
> - **Worked examples:** all ten problems of the Lesson 4.0 handout, Capote & Mandawe board problems, ALCO board items, and Day 8 motoring and gear-ratio problems.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 4.0 Diesel Power Plant* (NEUST ME 414, 31 slides; cited as Agulan L4.0) and its *Problem Solving* handout (10 pages, problems 1 to 10; cited as Agulan L4.0 PS); Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 4 *Diesel Power Plant*, pp. 303 to 324 (cited as Capote & Mandawe); Engr. Darren Efren D.C. Mallare, *04 Diesel Power Plant Performance Analysis Problems*, which works the same ten problems; ALCO PIPE problem book, Diesel Power Plant Nos. 1 to 51; Labra, *Power Plant Engineering* (pp. 27 to 31); AERC Day 15 handout (pp. 1 to 4); PIPE Reviewer Lesson Day 8 (pp. 11 to 25); and *PIPE Reviewer - Summarized* (p. 23). The air-standard Diesel cycle is analysed in [[Gas Power Cycles]], combustion stoichiometry and acid dew point in [[Combustion and Flue Gas Analysis]], heat exchanger balances in [[Conduction, Convection, Radiation and Heat Exchangers]], and fuel-oil heating values in [[Fuels and Their Properties]].

**How to read this pack.** Sections 1 to 6 cover engine hardware, plant auxiliaries, injection, and combustion; board definition questions draw heavily from the tables in Sections 3 to 5. Section 7 is the performance core: keep Figure 9.8-13 in view because every efficiency, specific fuel consumption, and heat rate is a ratio of two levels in that cascade. Sections 8 and 9 cover the heat balance, waste heat recovery, and altitude derating.

**Assumed background.** Air-standard Diesel cycle efficiency and cut-off ratio ([[Gas Power Cycles]]); theoretical air, air-fuel ratio, and exhaust acid dew point ([[Combustion and Flue Gas Analysis]]); sensible heat-exchanger energy balances ([[Conduction, Convection, Radiation and Heat Exchangers]]); heating value, API gravity, and specific gravity of fuel oil ([[Fuels and Their Properties]]); and steam tables for the waste heat boiler.

---

## 1. The diesel power plant

Walk into a diesel power house and you see one or more heavy cast-iron or welded-steel engine-generator sets bolted onto isolated concrete foundations, surrounded by overhead fuel day tanks, intake air filters, insulated exhaust silencers, and shell-and-tube jacket-water coolers. Each engine shaft bolts directly to a synchronous alternator on a common skid or baseplate so reciprocating combustion torque turns straight into three-phase AC power without boilers, condensers, or large cooling reservoirs. Because the engine has no boiler water inventory to warm up, a diesel set can go from cold standstill to full load in a few minutes, which makes it the standard choice when an island grid or hospital cannot wait hours for steam.

> [!info] Diesel power plant (diesel power station)
> A generating station in which a diesel engine is used as the prime mover for the generation of electrical energy *(Agulan L4.0, slide 4; Agulan L4.0 PS, p. 1)*.
>
> Example: a plant of several medium-speed engine-generator sets burning heavy fuel oil to supply an island grid.

The mechanical power that drives the alternator comes from the combustion of the fuel in the engine cylinders. Because diesel fuel is expensive, the diesel plant is not used for large-scale generation where cheaper alternatives exist; it is used for small-scale generation, and where no other source of power is readily available *(Agulan L4.0, slide 4)*.

**Energy conversion** *(Agulan L4.0, slide 5; Agulan L4.0 PS, p. 1)*:

$$\text{Chemical energy of the fuel} \rightarrow \text{heat energy} \rightarrow \text{mechanical energy (engine)} \rightarrow \text{electrical energy (generator)}$$

![[9.8-10-engine-generator-schematic.webp|600]]
*Diesel engine-generator: air and fuel enter the engine, where the indicated power is developed; cooling water carries heat from the jackets; the exhaust gases leave to the atmosphere; the shaft drives the generator. Capote & Mandawe p. 303.*

The design of a diesel electric plant includes the stationary diesel engine, the fuel system, the lubricating system, the cooling system, the intake and exhaust systems, the starting system and the governing system *(Capote & Mandawe p. 303)*.

**Applications** *(Agulan L4.0, slide 26; Agulan L4.0 PS, p. 4; Labra p. 28)*:

- Standby and emergency supply for hospitals, commercial buildings, theatres, and factories when the utility feeder fails.
- Peak-load and low-load-factor service, where diesel sets pick up short evening peaks without boiler standby losses ([[Variable Load Problems]]).
- Mobile, remote, and black-start duty using skid-mounted or barge-mounted sets for off-grid islands, mines, and steam-plant startup auxiliaries.

In the Philippines, diesel plants supply most off-grid island networks through the National Power Corporation Small Power Utilities Group (NPC-SPUG). On the main Luzon, Visayas, and Mindanao grids, diesel stations and power barges handle peaking and reserve duty.

> [!tip] Quick fact
> - Stationary diesel generating sets are widely applied from roughly 100 hp to 5000+ hp per unit, with multiple units paralleled for larger island grids *(Labra p. 28)*.
> - Energy chain: chemical energy of fuel $\to$ thermal energy $\to$ mechanical shaft work $\to$ electrical energy *(Agulan L4.0, slide 5)*.

---

## 2. Working principle

Inside each thick-walled cast-iron cylinder, a tight-fitting piston travels upward inside a water-cooled liner and squeezes a trapped charge of pure air into a clearance space only one-twelfth to one-twenty-second of its original volume. Compressing air that hard raises cylinder temperature to roughly 500 to 700 °C (well above diesel auto-ignition temperature) and pressure to 500 to 1000 psi *(Labra p. 31)*; if compression rings wear out or valves leak, the air never gets hot enough and the cylinder misfires or refuses to start cold. Because fuel enters only near top dead centre, the diesel engine cannot suffer pre-ignition during compression, which is why it safely runs at roughly double the compression ratio of a gasoline engine.

The diesel engine is a **compression ignition (CI) engine**. Only air is drawn into the cylinder and compressed, to a high pressure and a temperature well above the ignition temperature of the fuel. Near the end of compression the fuel is injected as a very fine spray, at a controlled rate, and it ignites on contact with the hot air, so that no spark plug is needed; in the ideal cycle the combustion proceeds at constant pressure *(Agulan L4.0, slide 6; Agulan L4.0 PS, p. 1)*.[^air-spray] The burning gases expand and push the piston, which turns the crankshaft and flywheel; the engine is directly coupled to the generator; the exhaust gases leave through a silencer *(Agulan L4.0, slide 15; Agulan L4.0 PS, p. 1)*.

![[9.8-02-compression-ignition-engine.webp|480]]
*A compression ignition engine: air enters through the intake, fuel is injected into the compressed air near top dead centre, and the gases leave through the exhaust; the dial shows the phases of intake, compression, fuel injection and combustion, and exhaust. Agulan L4.0, slide 9.*

| | Compression ignition (diesel) engine | Spark ignition (gasoline) engine |
|---|---|---|
| Charge drawn in | Air only | Air-fuel mixture (or air, with fuel injected into the port or cylinder) |
| Ignition | By the heat of compression | By an electric spark |
| Compression ratio | High, about 12 to 22 | Lower, about 8 to 12 |
| Load control | Quantity of fuel injected (quality governing); the air is not throttled | Quantity of mixture, by a throttle |
| Ideal cycle | Diesel (constant-pressure) cycle | Otto (constant-volume) cycle |
| Fuel quality required | High cetane number (ready self-ignition) | High octane number (resistance to self-ignition) |
| Efficiency | Higher | Lower |
| Weight and cost per kW | Higher | Lower |

The ideal **Diesel cycle** has four processes: isentropic compression, constant-pressure heat addition, isentropic expansion and constant-volume heat rejection *(Agulan L4.0, slide 8)*. Its analysis, with the compression and cut-off ratios, is in [[Gas Power Cycles]].

### 2.1 The four-stroke engine

A four-stroke engine completes its cycle in four strokes of the piston, two revolutions of the crankshaft *(Agulan L4.0, slide 7; Agulan L4.0 PS, p. 2)*:

| Stroke | Valves | What happens |
|---|---|---|
| 1. Intake (suction) | Intake open, exhaust closed | The piston moves down and only air enters the cylinder |
| 2. Compression | Both closed | The piston moves up and compresses the air, raising its temperature |
| 3. Power (expansion) | Both closed | Fuel is injected as the piston nears top dead centre; the heat of compression ignites it; the burning gases push the piston down |
| 4. Exhaust | Exhaust open, intake closed | The piston moves up and pushes the burned gases out |

![[9.8-03-four-stroke-cycle.webp|700]]
*The four strokes of a four-stroke engine: intake, compression, ignition (power) and exhaust. Agulan L4.0, slide 10.[^si-figures]*

### 2.2 The two-stroke engine

A two-stroke engine completes its cycle in two strokes, one revolution: every downward stroke is a power stroke. Near the bottom of the power stroke the exhaust ports (or valves) open, and the cylinder is swept of exhaust gas and filled with fresh air blown in through the scavenge ports, a process called **scavenging**. In small engines the air is compressed in the crankcase by the underside of the piston (crankcase scavenging); in large diesel engines it is supplied by a scavenge blower or the turbocharger *(Agulan L4.0, slide 11; Capote & Mandawe p. 307)*.

![[9.8-04-two-stroke-cycle.webp|650]]
*The strokes of a two-stroke engine: compression, power and exhaust with scavenging through the ports. Agulan L4.0, slide 11.*

| | Two-stroke engine | Four-stroke engine |
|---|---|---|
| Power strokes | One per revolution | One per two revolutions |
| Power for the same size and speed | Greater (in theory twice; in practice about 1.5 to 1.8 times) | Smaller |
| Valves | Ports, or exhaust valves only; simpler | Intake and exhaust valves with a valve gear |
| Scavenging | Needs a scavenge blower or crankcase compression; some loss of fresh air with the exhaust | Positive, by the piston strokes |
| Thermal efficiency | Somewhat lower in small engines | Higher in small and medium engines |
| Typical use in power generation | Large, slow-speed engines (ships, some large stationary plants) | Medium- and high-speed generating sets, the majority of diesel power plants |

*(Agulan L4.0, slides 10 to 12; Agulan L4.0 PS, pp. 2 to 3)*[^two-stroke-favored]

> [!tip] Quick fact
> - Four-stroke engine: 4 piston strokes = 2 crankshaft revolutions per power stroke ($N/2$ power strokes per second). Two-stroke engine: 2 piston strokes = 1 crankshaft revolution per power stroke ($N$ power strokes per second).
> - Compression ratios in diesel engines typically run from 12:1 to 22:1 (board reviewers often quote an average range of 14:1 to 16:1; *Labra p. 31*).

---

## 3. Engine types and construction

A stationary power-plant diesel engine is built far heavier than an automotive engine because it must run continuously at high cylinder pressures for tens of thousands of hours between overhauls. A rigid cast-iron bedplate and frame hold the crankshaft in alignment, while replaceable wet cylinder liners sit inside water jackets so worn bores can be swapped without scrapping the block. In medium- and high-speed sets, the piston skirt absorbs connecting-rod side thrust directly (**trunk-piston** design); in very large slow-speed two-stroke engines, a separate **crosshead** sliding on guides takes the side thrust so the piston rings seal cleanly and combustion soot stays out of the crankcase oil.

**Classification of diesel engines**

| Basis | Types |
|---|---|
| Working cycle | Four-stroke; two-stroke |
| Speed | Low speed (below about 300 rpm), medium speed (about 300 to 1000 rpm), high speed (above about 1000 rpm) |
| Action | Single-acting (combustion on one side of the piston); double-acting (on both sides) |
| Cylinder arrangement | In-line (vertical); V-type; opposed-piston; horizontal; radial |
| Piston connection | Trunk-piston (the piston carries the side thrust; most medium- and high-speed engines); crosshead (a crosshead and guide carry the thrust; large slow-speed engines) |
| Air supply | Naturally aspirated; supercharged (blower driven by the engine); turbocharged (turbine driven by the exhaust) |
| Fuel | Light diesel oil; heavy fuel oil; dual-fuel (gas with a pilot injection of oil); gas engines (spark-ignited, burning natural gas or biogas) |
| Service | Stationary; marine; automotive; locomotive |

**Principal parts of the engine**

| Part | Function |
|---|---|
| Cylinder block (frame) and crankcase | Carry the cylinders and the crankshaft bearings |
| Cylinder liner | Replaceable sleeve in which the piston moves; cooled by the jacket water |
| Cylinder head | Closes the cylinder; carries the valves and the injector |
| Piston | Receives the gas pressure and transmits it to the connecting rod |
| Piston rings | Compression rings seal the gas; oil (scraper) rings control the oil on the liner |
| Piston (gudgeon) pin | Connects the piston to the connecting rod |
| Connecting rod | Converts the reciprocating motion of the piston into rotation of the crank |
| Crankshaft | Turns the connecting-rod thrust into torque |
| Main bearings | Support the crankshaft |
| Flywheel | Stores energy and smooths the speed between power strokes |
| Camshaft and valve gear | Open and close the intake and exhaust valves, and drive the fuel pumps, at the right moments |
| Fuel injection pump and injector | Meter the fuel and inject it into the cylinder (Section 5) |
| Governor | Holds the speed constant by adjusting the fuel delivery (Section 4) |
| Turbocharger and intercooler | Raise the density of the air supplied to the cylinders (Section 4) |

![[9.8-08-marine-diesel-engine-parts.webp|650]]
*A marine diesel engine and its systems, lettered: valves, rockers, camshaft, timing gear, injector, fuel pump, lift pump, fuel filters, heat exchanger, thermostat, piston, connecting rod, crankshaft, oil cooler, oil pump, fresh-water and raw-water pumps, bypass valve, oil filter, air blower. Agulan L4.0, slide 27.*

![[9.8-05-diesel-generator-set.webp|450]]
*A packaged diesel generator set: engine, generator and control panel on a common base frame. Agulan L4.0, slide 16.*

**Plant instruments and test devices frequently tested on the board** *(Labra p. 31)*:

| Device | What it measures or does |
|---|---|
| Engine indicator | Traces the actual cylinder pressure-volume ($P$-$V$) diagram (indicator card) |
| Planimeter | Measures the enclosed area of the indicator card to find IMEP |
| Dynamometer (Prony or hydraulic brake) | Measures shaft brake torque and brake power |
| Tachometer | Measures engine rotational speed (rpm) |
| Bridge gauge | Checks radial wear and alignment of crankshaft main bearings |
| Thermocouple | Two dissimilar metal wires welded at one junction to measure exhaust or bearing temperature |
| Purifier / centrifuge | Separates water and solid sludge from fuel oil and lubricating oil |
| Unloader | Keeps starting-air compressor pressure constant by holding the suction valve open |

> [!tip] Quick fact
> - Trunk pistons are used in medium- and high-speed generating sets; crosshead engines are used in large low-speed two-stroke units to keep side thrust off the liner.
> - Typical power-cylinder working temperature runs around 800 to 1000 °F (425 to 540 °C mean gas temperature range) and working pressure around 500 to 1000 psi *(Labra p. 31)*.

---
## 4. Plant layout and systems

A bare diesel engine cannot run for more than a few minutes on its own; it depends on seven auxiliary circuits piped around the engine room to feed clean fuel and air, reject roughly 60 % of the fuel heat, lubricate heavily loaded bearings, crank the flywheel at startup, and hold synchronous speed as plant load swings. If any one circuit fails (such as a clogged fuel filter, a tripped jacket-water pump, or a starved lube-oil gallery), the engine either shuts down on protective trip or seizes within seconds.

![[9.8-01-diesel-plant-layout.webp|750]]
*Layout of a diesel power plant: fuel day tank, pump and filter to the injectors; air filter and compressor (supercharger) to the air intake; exhaust through the silencer; generator on the engine shaft; jacket cooling water through the surge tank, water pump, heat exchanger and cooling tower; lubricating oil tank, pump, filter and oil cooler. Agulan L4.0, slide 13; Agulan L4.0 PS, p. 2.[^layout-condenser]*

The essential components of a diesel power plant are the diesel engine and its fuel supply, air intake, exhaust, cooling, lubrication and starting systems, and the AC or DC generator *(Agulan L4.0, slide 14)*, to which Capote & Mandawe add the governing system *(p. 303)*.

### 4.1 Fuel supply system

The fuel supply system consists of the storage tank, strainers or filters, the fuel transfer pump, the day tank, heaters and connecting pipes *(Agulan L4.0, slide 18; Agulan L4.0 PS, p. 3)*. Fuel delivered by road, rail or sea is stored in the main storage tank. The transfer pump draws it through a strainer and delivers it to the **day tank**, which holds the fuel needed for about 24 hours of operation; overflow from the day tank returns to storage. From the day tank the fuel is filtered again and delivered by the fuel injection pump to the injectors.

![[9.8-06-fuel-supply-system.webp|480]]
*Fuel supply system: fuel storage tank supplied by road or rail, fuel filter or strainer, fuel transfer pump, day tank with overflow return, and the engine's fuel filter, fuel pump and injector. Agulan L4.0, slide 19.*

Plants burning **heavy fuel oil** add heaters, to reduce the viscosity for pumping and atomization, and centrifugal **purifiers**, which separate the water and solids from the oil before it reaches the engine ([[Fuels and Their Properties]], Section 4.3).

### 4.2 Air intake system and supercharging

The air intake system consists of air filters, the air tank, a compressor and connecting pipes *(Agulan L4.0, slide 20; Agulan L4.0 PS, p. 3)*. The filters supply clean air, since dust entering the engine wears the valves, cylinders and pistons. A **compressor or supercharger** raises the pressure of the air supplied to the engine, which increases the mass of air in each cylinder, allows more fuel to be burned, and increases the output.

| Arrangement | Description |
|---|---|
| Naturally aspirated | Air drawn in at atmospheric pressure by the piston |
| Supercharged | Air compressed by a blower driven mechanically from the crankshaft |
| Turbocharged | Air compressed by a compressor driven by a turbine running on the exhaust gas; uses exhaust energy that would otherwise be lost |
| Intercooled (aftercooled) | The compressed air is cooled before it enters the cylinders, raising its density further |

Almost all large generating engines are turbocharged and intercooled; supercharging raises the brake mean effective pressure, and therefore the output of an engine of given size, to two or three times that of a naturally aspirated engine.

![[9.8-07-air-intake-and-starting-system.webp|520]]
*Air intake and starting: the air filter supplies combustion air to the engine; the air compressor charges the air tank, which supplies air for starting. Agulan L4.0, slide 21.*

### 4.3 Exhaust system

The exhaust system consists of the silencer (muffler) and the connecting ducts, and carries the exhaust gas from the engine to the atmosphere *(Agulan L4.0, slide 22; Agulan L4.0 PS, p. 3)*. The silencer reduces the noise of the engine. Because the exhaust gas is hot, it can be used to heat the fuel oil or the air supplied to the engine, or to raise steam in a waste heat recovery boiler (Section 8.3).

### 4.4 Cooling system

The cooling system consists of the coolant pumps, the cooling tower or spray pond, the water treatment or filtration plant and the connecting pipes *(Agulan L4.0, slide 23; Agulan L4.0 PS, p. 3)*. About 30 % of the heat of the fuel passes into the cylinder walls, heads and pistons; without cooling, the metal would lose its strength and the lubricating oil film would break down. The pump circulates water through the cylinder jackets and heads; the hot water is cooled in the cooling tower and returned. **Small engines are cooled by air; large stationary engines by water** *(Agulan L4.0 PS, p. 3)*.

Large engines use a **closed cooling system**: treated fresh water circulates in a closed loop through the engine jackets and a heat exchanger, and a separate raw-water circuit carries the heat from the heat exchanger to a cooling tower (Section 8.2). The engine is thereby kept free of scale and corrosion from untreated water.

### 4.5 Lubrication system

The lubrication system consists of the lubricating oil pumps, oil tanks, filters, coolers, purifiers and connecting pipes *(Agulan L4.0, slide 24; Agulan L4.0 PS, p. 3)*. Oil is drawn from the tank by the oil pump, passed through filters to remove impurities, and delivered to the bearings, pistons, cylinder walls and valve gear, where it reduces friction and wear and carries away heat. The oil is cooled in an oil cooler, a heat exchanger cooled by water, before it returns to the engine.

### 4.6 Starting system

The starting system brings the engine from standstill to a speed at which firing begins and the engine runs on its own power *(Agulan L4.0, slide 17; Agulan L4.0 PS, p. 3)*:

| Method | Used for |
|---|---|
| By hand | Small engines |
| Auxiliary engine | A small engine started by hand and geared to the main engine until it fires, then disengaged |
| Electric motor and batteries | Small and medium sets; an overrunning clutch disengages the starter pinion as the engine picks up speed |
| Compressed air | Large engines (above about 75 kW); air from storage tanks, charged by an air compressor, is admitted to the cylinders in firing order and turns the engine over |

### 4.7 Governing system

The governor holds the engine speed, and so the frequency of the generator, constant as the load changes. When the load increases, the speed begins to fall; the governor senses it and moves the fuel racks of the injection pumps to deliver more fuel per stroke, and the reverse when the load decreases. Governors are mechanical, hydraulic or electronic; units running in parallel are given a small speed **droop** so that they share load changes in proportion to their ratings. Because the load is controlled by the quantity of fuel alone, the diesel engine keeps a high efficiency at part load.

### 4.8 Generator

The generator converts the mechanical energy of the engine into electrical energy *(Agulan L4.0, slide 25)*. It is an alternator coupled directly to the engine shaft, with an exciter supplying the field current, and its speed is fixed by the frequency and the number of poles (Section 7.10).

![[9.8-09-generator.webp|600]]
*Generator: cut-away of an alternator and the arrangement of stator, rotor, exciter, rectifier and automatic voltage regulator (AVR). Agulan L4.0, slide 25.*

> [!tip] Quick fact
> - **Day tank:** holds roughly 24 hours of fuel inside the engine room, with an overflow line returning excess fuel to main storage *(Agulan L4.0, slide 18)*.
> - **Starting air:** engines above roughly 75 kW are too heavy for electric cranking and use compressed air from receiver tanks admitted to cylinders in firing order *(Agulan L4.0, slide 17)*.
> - **Supercharging** raises intake air density to reduce weight-to-power ratio and compensate for high-altitude air thinning; types are engine-driven blower, exhaust-driven turbocharger, and separately driven compressor *(Labra p. 31)*.

---

## 5. Fuel injection and combustion

Because a diesel cylinder holds compressed air at 35 to 70 bar near top dead centre, the fuel injector must force liquid oil through microscopic nozzle orifices at several hundred to over 2000 bar so the jet breaks into a fine mist that evaporates and burns in a few milliseconds. If nozzle holes wear oversized or carbon deposits foul the spray cone, droplets grow too large to vaporize in time, causing black exhaust smoke, high exhaust temperatures, and carbon buildup on piston crowns.

### 5.1 Fuel injection

The fuel injection system must **meter** the right quantity of fuel for the load, **time** the injection correctly in the cycle, **atomize** the fuel into fine droplets, give the spray enough **penetration** to reach the air in the far parts of the chamber, and **distribute** it through the air.

| System | Description |
|---|---|
| Air injection | Fuel blown into the cylinder by high-pressure air; used in early engines, now obsolete |
| Solid (airless, mechanical) injection | Fuel forced through the nozzle by the pressure of the liquid alone; all modern engines |
| Individual pump (jerk pump) | One cam-driven plunger pump per cylinder, delivering a timed charge to its injector |
| Common rail | A high-pressure pump keeps a common rail at constant pressure; electronically controlled injectors open for the required time |
| Unit injector | Pump and nozzle combined in one unit on each cylinder, driven by the camshaft |
| Distributor pump | One pump serving all cylinders through a rotating distributor; small high-speed engines |

The **injector nozzle** is a spring-loaded needle valve that opens when the fuel pressure exceeds the spring setting and sprays the fuel through one or more small holes. Injection pressures range from several hundred bar in older jerk-pump systems to above 2000 bar in modern common-rail systems.

### 5.2 Combustion in the CI engine

Combustion in a diesel engine takes place in four phases:

| Phase | What happens |
|---|---|
| Ignition delay | The time between the start of injection and the start of combustion, during which the first droplets evaporate, mix with air and reach their ignition temperature |
| Rapid (uncontrolled) combustion | The fuel injected during the delay, now mixed with air, ignites almost at once; the pressure rises rapidly |
| Controlled combustion | The fuel injected after ignition burns as it enters, at a rate controlled by the injection rate; the pressure stays roughly constant |
| After-burning | Unburned fuel continues to burn during expansion |

![[9.8-15-pressure-crank-angle-ignition-delay.webp|650]]
*Cylinder pressure against crank angle, schematic: injection starts before TDC, combustion starts after the ignition delay, and the rapid, controlled and after-burning phases of the table above follow. Drawn for this pack.*

> [!info] Diesel knock
> The rough, noisy running caused by a very rapid pressure rise at the start of combustion, when a long ignition delay allows a large quantity of fuel to accumulate in the cylinder and then ignite at once.
>
> Example: a fuel of low cetane number, a cold engine, or a low compression temperature lengthens the delay and produces knock.

**Diesel knock and spark-ignition knock have opposite causes.** To suppress diesel knock, shorten the ignition delay by using high-cetane fuel, raising compression ratio or intake-air temperature, and increasing chamber turbulence. In a gasoline engine, knock is auto-ignition of the end gas ahead of the flame front, so engineers counter it with high-octane fuel that resists self-ignition and a lower compression ratio. This is why a good diesel fuel makes a poor gasoline ([[Fuels and Their Properties]], Section 4.3).

> [!tip] Quick fact
> - **Diesel knock** comes from a **long ignition delay**; shorten it with high cetane number, higher compression ratio or intake temperature, and strong turbulence.
> - Early **air-injection** systems used compressed air at 600 to 1000 psi to blast fuel into the cylinder; all modern engines use **solid (airless) injection** *(Labra p. 31)*.

**Combustion chambers.**

| Type | Description |
|---|---|
| Open (direct injection) | Fuel injected directly into a chamber formed in the piston crown; multi-hole nozzle; lowest heat loss and best efficiency; the usual type for large engines |
| Pre-combustion chamber (indirect injection) | Fuel injected into a small chamber in the head, where combustion starts and blows the burning mixture into the main chamber |
| Swirl chamber (indirect injection) | Air forced into a spherical chamber during compression acquires a strong swirl, into which the fuel is injected |
| Air cell | A separate cell stores air that returns to the main chamber during expansion |

Indirect-injection engines tolerate poorer fuels and run more quietly, but lose more heat and need glow plugs for cold starting.

---

## 6. Advantages and disadvantages

Choosing between a diesel station, a steam plant, and a gas turbine comes down to fuel cost per kilowatt-hour, how fast the unit must start, and how large the load is. Diesel engines beat small steam turbines on thermal efficiency and startup speed because combustion happens directly inside the cylinder with no boiler warm-up, yet their reciprocating moving parts wear faster and liquid diesel fuel costs far more per gigajoule than coal.

![[9.8-16-diesel-vs-steam-comparison.webp|720]]
*Comparison of diesel, steam, and simple-cycle gas turbine power plants across typical full-load thermal efficiency, cold-start time, and plant capacity range. Synthesized from Agulan L4.0 (slides 28 to 29) and Capote & Mandawe (p. 303).*

**Advantages of the diesel power plant** *(Agulan L4.0, slide 28; Agulan L4.0 PS, p. 3; Capote & Mandawe p. 303)*:

- The plant layout stays compact because there is no boiler house, coal yard, or ash-handling equipment; units can sit close to the load centre and use far less cooling water than a steam station.
- An engine starts from cold and picks up full load in minutes. It burns fuel only while generating and tracks variable loads easily.
- Thermal efficiency stays higher than that of an equal-sized steam plant and remains nearly uniform across small and medium unit ratings.
- Modular controls and straightforward fuel oil handling require fewer operators than a solid-fuel steam plant.

**Disadvantages** *(Agulan L4.0, slide 29; Agulan L4.0 PS, p. 3)*:

- Individual engines are far smaller than utility steam turbines,[^capacity-50] and refined diesel oil costs much more per unit of heat than coal.[^capote-cheaper]
- Reciprocating pistons, rings, and bearings demand frequent overhaul and lubricating oil makeup, while exhaust pulsations create heavy noise.
- High cyclic mechanical and thermal stresses shorten engine life compared with a steam turbine, and diesel sets are not rated for continuous overload.[^overload-25]

> [!tip] Quick fact
> - Diesel plants win on **startup speed (minutes), zero standby loss, small water demand, and high part-load efficiency**.
> - Diesel plants lose to coal steam plants on **fuel cost per kWh, maximum single-unit capacity, maintenance/lube cost, and noise**.

---
## 7. Performance of the diesel power plant

![[9.8-13-engine-power-flow.webp|750]]
*Power flow through a diesel engine-generator, with typical full-load shares of the fuel energy: the fuel energy becomes indicated power in the cylinders (the rest leaving with the cooling water and the exhaust), brake power at the shaft (less the friction power), and electrical power at the generator terminals.*

Every performance quantity belongs to one level of this flow, or is the ratio of two levels *(Agulan L4.0 PS, pp. 4 to 7; Capote & Mandawe pp. 304 to 321)*:

$$\dot m_f Q_h \ \xrightarrow{\ e_{ti}\ }\ IP \ \xrightarrow{\ -FP\ }\ BP \ \xrightarrow{\ \times e_g\ }\ EP$$

### 7.1 Heat supplied by the fuel

> [!info] Heat supplied (energy chargeable)
> The total energy available to the engine from the chemical energy of the fuel *(Agulan L4.0 PS, p. 4; Capote & Mandawe p. 304)*.
>
> Formula: $Q_s = E_c = \dot m_f Q_h$
>
> Units: kW with $\dot m_f$ in kg/s and $Q_h$ in kJ/kg.
>
> Example: 39 kg/h of diesel fuel of heating value 43,912 kJ/kg: $Q_s = (39/3600)(43{,}912) = 475.71\ \text{kW}$ *(Capote & Mandawe p. 304)*.

The higher heating value is used unless the problem states otherwise. When it is not given it is found from the gravity of the oil: $Q_h = 41{,}130 + 139.6\,(°\text{API})$ (ASME) or $Q_h = 51{,}716 - 8{,}793.8\,(SG)^2$ (Bureau of Standards), with $°\text{API} = 141.5/SG_{15.6} - 131.5$ and $SG_t = SG_{15.6}[1 - 0.00072(t - 15.6)]$; the lower heating value is $Q_L = Q_h - 2442\,[9(0.26 - 0.15\,SG)]$ *(Agulan L4.0 PS, pp. 4 to 5)*. The derivations, and two misprints in the handout's versions, are in [[Fuels and Their Properties]], Sections 4.2 and 6.4.[^ps-fuel]

> [!tip] Quick fact (fuel bought by volume)
> $m_f = V\,SG\,\rho_w$, with 1 bbl = 42 gal = 159 L and 1 gal = 3.785 L. A fuel measured warm is corrected to 15.6 °C before it is priced *(ALCO Nos. 20, 39, 41, 48 and 49)*.

> [!warning] Convention flag: mixed units in one problem
> The ALCO diesel items mix SI and English units in one problem (psi with kPa, Btu with kJ, gallons with litres, hp with kW). The conversions the key uses are $1\ \text{hp} = 0.746\ \text{kW}$ (the exact value is 0.7457), $1\ \text{hp} = 2545\ \text{Btu/h}$, $1\ \text{bbl} = 42\ \text{gal}$, $1\ \text{gal} = 3.785\ \text{L}$, $14.7\ \text{psi} = 101.325\ \text{kPa}$ and $1\ \text{kg-cm} = 0.00981\ \text{kN-m}$ per kg of force. Using 0.7457 instead of 0.746 changes the fourth figure only.

### 7.2 Air-fuel ratio

> [!info] Air-fuel ratio
> The mass of air supplied per unit mass of fuel *(Agulan L4.0 PS, p. 5; Capote & Mandawe p. 304)*.
>
> Formula: $\dfrac{A}{F} = \dfrac{\dot m_a}{\dot m_f}$, with $\dot m_a = \rho_a \dot V_a = \dfrac{P\dot V_a}{RT}$
>
> Units: kg air/kg fuel.
>
> Example: air at 1.19 kg/m³ and 0.51 m³/s, fuel 121.38 kg/h: $\dot m_a = 0.6069\ \text{kg/s}$, $\dot m_f = 0.03372\ \text{kg/s}$, $A/F = 18.0$ *(Capote & Mandawe pp. 304 to 305)*.

Diesel engines run with much more air than the theoretical (about 14.5 kg/kg for diesel fuel; [[Combustion and Flue Gas Analysis]]); full-load air-fuel ratios of about 18 to 30 are usual, and more at part load, since the air is not throttled.

### 7.3 Piston displacement and piston speed

> [!info] Piston displacement (volume displacement)
> The volume swept by the pistons as they move from top dead centre to bottom dead centre, per unit time *(Agulan L4.0 PS, p. 5; Capote & Mandawe p. 305)*.
>
> Formula: $V_D = \dfrac{\pi}{4}D^2 L\,N\,n_c\,n_p$, with $N$ the number of power strokes per second of each cylinder: $N$ = engine speed for a two-stroke engine, engine speed ÷ 2 for a four-stroke engine; $n_c$ = number of cylinders; $n_p$ = 1 for single-acting, 2 for double-acting
>
> Units: m³/s with $D$ and $L$ in m and $N$ in rev/s.
>
> Example: 35 cm × 45 cm, four-stroke, 1200 rpm, 8 cylinders: $V_D = (\pi/4)(0.35)^2(0.45)(1200/120)(8) = 3.46\ \text{m}^3/\text{s}$ *(Capote & Mandawe p. 305)*.[^vd-typo]

> [!info] Piston speed
> The total distance travelled by a piston per unit time; the piston travels $2L$ in each revolution *(Agulan L4.0 PS, p. 5; Capote & Mandawe p. 306)*.
>
> Formula: $\text{Piston speed} = 2LN$
>
> Units: m/s with $N$ in rev/s.
>
> Example: 30 cm × 35 cm at 1100 rpm: $2(0.35)(1100/60) = 12.83\ \text{m/s}$ *(Capote & Mandawe p. 306)*.

**Bore × stroke.** An engine described as "35 cm × 45 cm" has a bore (cylinder diameter) of 35 cm and a stroke of 45 cm; the bore always comes first.

> [!tip] Quick fact
> - Four-stroke: $N/2$; two-stroke: $N$ in the displacement; double-acting (rod neglected): multiply by 2.
> - Double-acting with piston rod diameter $d$ considered: $V_D = \dfrac{\pi}{4}D^2 L N n_c + \dfrac{\pi}{4}(D^2 - d^2) L N n_c$ *(AERC Day 15, p. 1)*.
> - Bore first, then stroke in "D × L".

### 7.4 Indicated power and indicated mean effective pressure

> [!info] Indicated mean effective pressure (IMEP)
> The constant pressure which, acting on the piston through one stroke, would do the same work as the actual varying pressure of the cycle. It is measured with an engine indicator, which traces the pressure-volume diagram (the indicator card); the area of the card is measured with a planimeter *(Agulan L4.0 PS, p. 5; Capote & Mandawe p. 306)*.
>
> Formula: $p_{mi} = \dfrac{A_c\,S_c}{L_c}$, with $A_c$ the area of the card, $L_c$ its length and $S_c$ the spring scale. For a two-stroke engine with crankcase compression: $p_{mi} = \left(\dfrac{A S}{L}\right)_{\text{working cylinder}} - \left(\dfrac{A S}{L}\right)_{\text{crankcase}}$ *(Capote & Mandawe p. 307)*
>
> Units: kPa with $A_c$ in mm², $L_c$ in mm and $S_c$ in kPa/mm.
>
> Example: card area 390 mm², length 70 mm, and spring scale 80 kPa/mm give $p_{mi} = (390/70)(80) = 445.71\ \text{kPa}$ *(Capote & Mandawe p. 307)*.

> [!info] Indicated power
> The power developed by the gas on the pistons within the cylinders, so named because it is measured with an indicator *(Capote & Mandawe p. 306)*.
>
> Formula: $IP = p_{mi}\,V_D = p_{mi}\,L\,A\,N\,n_c\,n_p$
>
> Units: kW with $p_{mi}$ in kPa and $V_D$ in m³/s.
>
> Example: eight-cylinder, single-acting, four-stroke, 750 mm × 1125 mm, $p_{mi} = 586\ \text{kPa}$, 110 rpm: $IP = 586(1.125)(\pi/4)(0.75)^2(110/120)(8) = 2135.8\ \text{kW}$. With the card above, four cylinders of 150 mm × 200 mm, four-stroke, at 5.5 rev/s: $IP = 445.71(0.2)(\pi/4)(0.15)^2(5.5/2)(4) = 17.33\ \text{kW}$ *(Capote & Mandawe p. 307)*.

> [!tip] Quick fact (cut-off ratio and IMEP unit conversion)
> - Cut-off ratio from injection data: with the clearance volume $V_c = 0.10\,V_D$ and fuel injected at 6.5 % of the stroke, $r_c = \dfrac{V_c + 0.065V_D}{V_c} = 1.65$ *(ALCO No. 29, standard textbook result for the Diesel cycle)*.
> - Mean effective pressure in psi from kPa: $p_{mi} = \dfrac{p_{mb}}{e_m}\cdot\dfrac{14.7}{101.325}$; 750 kPa brake at $e_m = 0.80$ is 136 psi indicated *(ALCO No. 1)*.

### 7.5 Brake power and brake mean effective pressure

> [!info] Brake power (shaft power)
> The power delivered at the shaft. It is less than the indicated power, because part of the work of the cylinders is spent overcoming the friction of the engine. It is measured with a brake (Prony or rope brake) or a dynamometer *(Agulan L4.0 PS, p. 5; Capote & Mandawe p. 308)*.
>
> Formula: $BP = 2\pi T N$, with $T = F\,R$ the brake torque; for a rope brake $F = W - S$ (the loads on the two ends of the rope) and $R = (D_{\text{wheel}} + d_{\text{rope}})/2$; in English units $BP = \dfrac{2\pi T N}{33{,}000}$ hp with $T$ in ft·lb and $N$ in rpm
>
> Units: kW with $T$ in kN·m and $N$ in rev/s.
>
> Example: rope brake on a 1.22 m flywheel with a 24 mm rope, loads 480 N and 84 N, 250 rpm: $F = 396\ \text{N}$, $R = 0.622\ \text{m}$, $T = 246.31\ \text{N·m}$, $BP = 2\pi(246.31)(250/60) = 6.448\ \text{kW}$ *(Capote & Mandawe p. 308)*.

> [!info] Brake mean effective pressure (BMEP)
> The mean effective pressure that would produce the brake power *(Agulan L4.0 PS, p. 5; Capote & Mandawe p. 309)*.
>
> Formula: $BP = p_{mb}\,V_D$
>
> Units: kPa.
>
> Example: eight-cylinder four-stroke, 142.10 mm × 210.45 mm, 1200 rpm, brake load 150 kg on a 1 m arm: $T = 1.4715\ \text{kN·m}$, $BP = 184.91\ \text{kW}$, $V_D = 0.267\ \text{m}^3/\text{s}$, $p_{mb} = 692.55\ \text{kPa}$ *(Capote & Mandawe p. 309)*.

The BMEP is the best single measure of how hard an engine is worked, independent of its size: naturally aspirated diesel engines run at roughly 600 to 800 kPa, turbocharged generating engines at about 1500 to 3000 kPa.

### 7.6 Friction power and the Morse test

> [!info] Friction power
> The power dissipated in the engine by friction (and in driving the engine's own pumps) *(Agulan L4.0 PS, p. 6; Capote & Mandawe p. 310)*.
>
> Formula: $FP = IP - BP$
>
> Units: kW.
>
> Example: $IP = 570\ \text{kW}$, $BP = 500\ \text{kW}$: $FP = 70\ \text{kW}$.

**The Morse test** finds the indicated power of a multi-cylinder engine without an indicator. The engine runs at constant speed; the brake power is measured with all cylinders firing, and again with each cylinder cut out in turn (its fuel shut off) while the speed is restored by reducing the brake load. The friction power is assumed the same whether a cylinder fires or not, so the drop in brake power when one cylinder is cut out equals that cylinder's indicated power *(Capote & Mandawe p. 310)*:[^morse]

$$IP_{(1)} = BP_{(\text{all})} - BP_{(\text{one cut})}; \qquad IP_{(\text{total})} = \sum IP_{(1)} = n_c\,[BP_{(\text{all})} - BP_{(\text{one cut})}]\ \text{if all cylinders are alike}$$

> [!tip] Quick fact
> - IP > BP > EP; $FP = IP - BP$; generator losses $= BP - EP$.
> - Morse test: the friction power is the same with a cylinder cut out, so the drop in brake power is that cylinder's indicated power.

### 7.7 Efficiencies

> [!info] Mechanical efficiency
> The ratio of the brake power to the indicated power *(Agulan L4.0 PS, p. 6; Capote & Mandawe p. 311)*.
>
> Formula: $e_m = \dfrac{BP}{IP} = \dfrac{p_{mb}}{p_{mi}}$
>
> Units: dimensionless.
>
> Example: 0.5 MW brake power with 70 kW of friction: $e_m = 500/570 = 87.72\ \%$ *(Capote & Mandawe p. 311)*.

> [!info] Generator (electrical) efficiency
> The ratio of the generator output to the brake power *(Agulan L4.0 PS, p. 6; Capote & Mandawe pp. 311 to 312)*.
>
> Formula: $e_g = \dfrac{EP}{BP}$
>
> Units: dimensionless.
>
> Example: a 3/4 MW generator driven by 833.33 kW brake power: $e_g = 750/833.33 = 90\ \%$ *(Capote & Mandawe p. 312)*.

> [!info] Thermal efficiencies
> The ratio of the power at a given level to the heat supplied by the fuel *(Agulan L4.0 PS, p. 6; Capote & Mandawe pp. 312 to 314)*.
>
> Formula: indicated $e_{ti} = \dfrac{IP}{\dot m_f Q_h}$; brake $e_{tb} = \dfrac{BP}{\dot m_f Q_h}$; combined (overall) $e_{tc} = \dfrac{EP}{\dot m_f Q_h}$; and $e_{tc} = e_{ti}\,e_m\,e_g$
>
> Units: dimensionless.
>
> Example: a 1 MW generator with 2.5 MW of heat supplied: $e_{tc} = 1/2.5 = 40\ \%$ *(Capote & Mandawe p. 314)*.[^ith-3500]

> [!info] Engine efficiencies (relative efficiencies)
> The ratio of an actual thermal efficiency to the thermal efficiency of the ideal cycle (the Diesel cycle with the same compression and cut-off ratios) *(Capote & Mandawe pp. 314 to 316)*.
>
> Formula: indicated $e_{ei} = \dfrac{e_{ti}}{e}$; brake $e_{eb} = \dfrac{e_{tb}}{e}$; combined $e_{ec} = \dfrac{e_{tc}}{e}$; with the Diesel cycle efficiency $e = 1 - \dfrac{1}{r_k^{\,k-1}}\left[\dfrac{r_c^{\,k} - 1}{k\,(r_c - 1)}\right]$ ([[Gas Power Cycles]])
>
> Units: dimensionless.
>
> Example: $e_{ti} = 35\ \%$ and $e = 45\ \%$: $e_{ei} = 77.78\ \%$; $e_{tc} = 33\ \%$ and $e = 49\ \%$: $e_{ec} = 67.35\ \%$ *(Capote & Mandawe pp. 315 to 316)*.

> [!tip] Quick fact
> - Thermal efficiency divides by the fuel energy (HHV unless stated). Engine efficiency divides the thermal efficiency by the ideal cycle efficiency.
> - Blast-furnace gas engine: 50 bhp at 10 ft³ of gas per bhp-hour on gas of 33,500 kJ/m³ gives $e_{tb} = \dfrac{50(0.746)}{(500/3.281^3)(33{,}500)/3600} = 28.3\ \%$ *(ALCO No. 14)*.

### 7.8 Volumetric efficiency

> [!info] Volumetric efficiency
> The ratio of the volume of air drawn into the cylinders, measured at the intake conditions, to the piston displacement *(Agulan L4.0 PS, p. 6; Capote & Mandawe p. 316)*.
>
> Formula: $e_v = \dfrac{V_a}{V_D}$, with $V_a = \dfrac{\dot m_a R T}{P}$ at the intake pressure and temperature[^ve-formula]
>
> Units: dimensionless.
>
> Example: 3 m³/s of air drawn into the 3.46 m³/s engine of Section 7.3: $e_v = 3/3.46 = 86.7\ \%$ *(Capote & Mandawe pp. 316 to 317)*.

A naturally aspirated four-stroke engine fills its cylinders to roughly 80 to 90 % of their displacement; a supercharged engine, whose air enters above atmospheric pressure, shows a volumetric efficiency above 100 % when $V_a$ is referred to the ambient conditions.

### 7.9 Specific fuel consumption and heat rate

> [!info] Specific fuel consumption
> The mass of fuel consumed per unit of energy output, per kWh at the indicated, brake or generator level *(Agulan L4.0 PS, p. 6; Capote & Mandawe pp. 317 to 319)*.
>
> Formula: $\text{ISFC} = \dfrac{3600\,\dot m_f}{IP}$; $\ \text{BSFC} = \dfrac{3600\,\dot m_f}{BP}$; $\ \text{CSFC} = \dfrac{3600\,\dot m_f}{EP}$
>
> Units: kg/kWh with $\dot m_f$ in kg/s and power in kW.
>
> Example: 12.2 kg/h of fuel with 38.33 kW indicated: ISFC = 0.318 kg/kWh. Eight-cylinder four-stroke 9 in × 12 in, 950 rpm, BMEP 164 psi, 468.55 lb/h of fuel: $BP = 1201.4\ \text{hp}$, BSFC = 0.39 lb/hp·h *(Capote & Mandawe pp. 317 to 318)*.

> [!info] Heat rate
> The heat supplied per unit of energy output: the specific fuel consumption times the heating value *(Agulan L4.0 PS, p. 7; Capote & Mandawe pp. 319 to 320)*.
>
> Formula: $\text{HR} = \dfrac{3600\,\dot m_f Q_h}{\text{power}} = (\text{SFC})(Q_h)$; and $\text{HR} = \dfrac{3600}{e}$, with $e$ the thermal efficiency at the same level
>
> Units: kJ/kWh.
>
> Example: BSFC 0.26 kg/kWh of fuel of 43,912 kJ/kg: brake heat rate $= (0.26)(43{,}912) = 11{,}417\ \text{kJ/kWh}$, a brake thermal efficiency of $3600/11{,}417 = 31.5\ \%$ *(Capote & Mandawe p. 320)*.[^hr-samples]

**A heat rate is only possible above 3600 kJ/kWh**, since 3600 kJ/kWh corresponds to 100 % efficiency. Good diesel generating sets reach combined heat rates of about 8000 to 9000 kJ/kWh (40 to 45 %).

> [!tip] Quick fact
> - SI heat rate: $\text{HR} = 3600 / e$ (kJ/kWh); below 3600 kJ/kWh is impossible.
> - English heat rate: $\text{HR} = 2545 / e$ (Btu/hp·h) or $3412 / e$ (Btu/kWh) *(Labra p. 27; PIPE Reviewer - Summarized, p. 23)*.

### 7.10 Generator speed and mass balance

> [!info] Generator speed
> The synchronous speed of an alternator is fixed by the frequency and the number of poles *(Agulan L4.0 PS, p. 7; Capote & Mandawe p. 320)*.
>
> Formula: $N = \dfrac{120 f}{P}$; the engine runs at this speed when directly coupled
>
> Units: rpm, with $f$ in Hz (60 Hz in the Philippines) and $P$ the number of poles.
>
> Example: a 24-pole, 60 Hz alternator directly coupled to an eight-cylinder two-stroke engine: $N = 120(60)/24 = 300\ \text{rpm}$ *(Capote & Mandawe p. 321)*.

**Mass balance in the engine:** $\dot m_a + \dot m_f = \dot m_g$, the exhaust gas being the sum of the air and the fuel *(Agulan L4.0 PS, p. 7)*.

> [!tip] Quick fact
> Synchronous speed $N = 120f/P$; 60 Hz in the Philippines.

### 7.11 Worked examples

> [!example] Worked Example 1. Brake thermal efficiency from a fuel test (Sample Problem 1)
> An engine on test developed 154 bhp steadily for 30 min and consumed 15.34 kg of fuel. The same fuel, tested at 23.9 °C with a hydrometer calibrated at 15.6 °C, showed $SG = 0.905$. Calculate the thermal efficiency based on the brake power and $Q_h$ *(Agulan L4.0 PS, p. 9)*.
>
> **Specific gravity at 15.6 °C.** The reading of 0.905 is the specific gravity at 23.9 °C:
>
> $SG_{15.6} = \dfrac{SG_t}{1 - 0.00072\,(t - 15.6)} = \dfrac{0.905}{1 - 0.00072\,(23.9 - 15.6)} = \dfrac{0.905}{0.99402}$
>
> $SG_{15.6} = 0.91044$
>
> **Heating value**
>
> $°\text{API} = \dfrac{141.5}{0.91044} - 131.5 = 23.92$
>
> $Q_h = 41{,}130 + 139.6\,(23.92) = 44{,}469\ \text{kJ/kg}$
>
> **Brake power and fuel rate**
>
> $BP = (154\ \text{hp})(0.746\ \text{kW/hp}) = 114.88\ \text{kW}$
>
> $\dot m_f = \dfrac{15.34\ \text{kg}}{1800\ \text{s}} = 0.0085222\ \text{kg/s}$
>
> **Brake thermal efficiency**
>
> $e_{tb} = \dfrac{BP}{\dot m_f Q_h} = \dfrac{114.88}{(0.0085222)(44{,}469)} = \dfrac{114.88}{378.98}$
>
> > [!success] Answer
> > $e_{tb} = 30.31\ \%$.[^ps1-old]

> [!example] Worked Example 2. BMEP from the generator rating (Sample Problem 2)
> A 39.37 cm × 55.88 cm × 327 rpm, 16-cylinder, four-stroke stationary diesel engine is connected to a 3125 kVA (80 % power factor) generator. It also drives a 30 kW exciter. Assuming a generator efficiency of 92 %, determine the BMEP at rated load *(Agulan L4.0 PS, p. 9)*.
>
> **Brake power.** The engine drives both the generator and the exciter:
>
> $EP = (3125\ \text{kVA})(0.80) = 2500\ \text{kW}$
>
> $BP = \dfrac{EP}{e_g} + P_{\text{exciter}} = \dfrac{2500}{0.92} + 30 = 2717.39 + 30 = 2747.39\ \text{kW}$
>
> **Displacement** (four-stroke: $N/2$)
>
> $V_D = \dfrac{\pi}{4}(0.3937)^2(0.5588)\left(\dfrac{327}{120}\right)(16) = (0.12174)(0.5588)(2.725)(16)$
>
> $V_D = 2.9659\ \text{m}^3/\text{s}$
>
> **BMEP**
>
> $p_{mb} = \dfrac{BP}{V_D} = \dfrac{2747.39}{2.9659}$
>
> > [!success] Answer
> > $p_{mb} = 926.3\ \text{kPa}$.

> [!example] Worked Example 3. Generator output from the IMEP (Sample Problem 3)
> The specifications of a four-cylinder, four-stroke gas engine are 10.16 cm × 15.24 cm, 900 rpm, mechanical efficiency 86 %. Find the kW output of a direct-connected generator of 90 % efficiency when the IMEP is 7.73 kg/cm² *(Agulan L4.0 PS, p. 9)*.
>
> $p_{mi} = (7.73\ \text{kgf/cm}^2)(98.0665\ \text{kPa per kgf/cm}^2) = 758.05\ \text{kPa}$
>
> $V_D = \dfrac{\pi}{4}(0.1016)^2(0.1524)\left(\dfrac{900}{120}\right)(4) = 0.037067\ \text{m}^3/\text{s}$
>
> $IP = p_{mi}V_D = (758.05)(0.037067) = 28.10\ \text{kW}$
>
> $BP = e_m\,IP = (0.86)(28.10) = 24.16\ \text{kW}$
>
> $EP = e_g\,BP = (0.90)(24.16)$
>
> > [!success] Answer
> > $EP = 21.75\ \text{kW}$.

> [!example] Worked Example 4. Generator speed and BMEP from the line current (Sample Problem 4)
> An engine-type generator with 30 poles generates three-phase, 60 Hz current at 600 V; its rated output is 400 kW; the engine is 40.64 cm × 50.8 cm. Find the BMEP when the line current is 360 A at a power factor of 0.8 *(Agulan L4.0 PS, p. 9)*.[^ps4-data]
>
> **Speed**
>
> $N = \dfrac{120f}{P} = \dfrac{120(60)}{30} = 240\ \text{rpm} = 4\ \text{rev/s}$
>
> **Electrical power**
>
> $EP = \sqrt{3}\,V_L I_L\,\text{pf} = \sqrt{3}(600)(360)(0.8) = 299.3\ \text{kW}$, 74.8 % of the rating
>
> **Brake power**, with the generator losses neglected: $BP = 299.3\ \text{kW}$
>
> **Displacement of one cylinder**, four-stroke:
>
> $V_{D,1} = \dfrac{\pi}{4}(0.4064)^2(0.508)\left(\dfrac{4}{2}\right) = 0.13179\ \text{m}^3/\text{s}$
>
> **BMEP**, for $n_c$ cylinders:
>
> $p_{mb} = \dfrac{BP}{n_c V_{D,1}} = \dfrac{299.3}{0.13179\,n_c} = \dfrac{2271}{n_c}\ \text{kPa}$
>
> > [!success] Answer
> > $N = 240$ rpm; $p_{mb} = 2271/n_c$ kPa for a four-stroke engine of $n_c$ cylinders (1136/$n_c$ kPa for a two-stroke engine); for four cylinders, four-stroke, $p_{mb} = 568\ \text{kPa}$.
>
> Mallare's deck titles this problem "Generator Synchronous Speed"; the speed is the part the data fix completely.

> [!example] Worked Example 5. Torque, mechanical efficiency and ISFC (Sample Problem 9)
> A six-cylinder, two-stroke marine diesel engine with 100 mm bore and 120 mm stroke delivers 200 bhp at 2000 rpm and uses 100 kg of fuel per hour. If the ihp is 240, determine (a) the torque, (b) the mechanical efficiency, (c) the indicated specific fuel consumption *(Agulan L4.0 PS, p. 10)*.
>
> **(a) Torque**
>
> $BP = (200)(0.746) = 149.2\ \text{kW}$; $\ N = 2000/60 = 33.33\ \text{rev/s}$
>
> $T = \dfrac{BP}{2\pi N} = \dfrac{149.2}{2\pi(33.33)} = 0.7124\ \text{kN·m}$
>
> **(b) Mechanical efficiency**
>
> $e_m = \dfrac{BP}{IP} = \dfrac{200}{240} = 83.33\ \%$
>
> **(c) ISFC**
>
> $IP = (240)(0.746) = 179.04\ \text{kW}$
>
> $\text{ISFC} = \dfrac{100\ \text{kg/h}}{179.04\ \text{kW}} = 0.5585\ \text{kg/kWh}$
>
> > [!success] Answer
> > (a) $T = 712.4\ \text{N·m}$; (b) $e_m = 83.33\ \%$; (c) ISFC = 0.559 kg/kWh.
>
> The displacement is $V_D = (\pi/4)(0.1)^2(0.12)(33.33)(6) = 0.1885\ \text{m}^3/\text{s}$ (two-stroke, full speed), so $p_{mi} = 179.04/0.1885 = 950\ \text{kPa}$ and $p_{mb} = 149.2/0.1885 = 792\ \text{kPa}$.

> [!example] Worked Example 6. IHP, mechanical efficiency and SFC from the air flow (Sample Problem 10)
> A diesel engine develops 200 hp to overcome friction and delivers 1000 bhp. The air consumption is 90 kg per minute and the air-fuel ratio is 15 to 1. Find (a) the ihp, (b) the mechanical efficiency, (c) the specific fuel consumption *(Agulan L4.0 PS, p. 10)*.
>
> **(a)** $IHP = BHP + FHP = 1000 + 200 = 1200\ \text{hp}$
>
> **(b)** $e_m = \dfrac{1000}{1200} = 83.33\ \%$
>
> **(c)** $\dot m_f = \dfrac{\dot m_a}{A/F} = \dfrac{90}{15} = 6\ \text{kg/min} = 360\ \text{kg/h}$
>
> $BP = (1000)(0.746) = 746\ \text{kW}$
>
> $\text{BSFC} = \dfrac{360}{746} = 0.4826\ \text{kg/kWh}$
>
> > [!success] Answer
> > (a) 1200 hp; (b) 83.33 %; (c) BSFC = 0.483 kg/kWh (0.36 kg/hp·h).

> [!example] Worked Example 7. Indicated power by the Morse test (Capote & Mandawe board problem)
> A six-cylinder, four-stroke diesel engine with 76 mm bore × 89 mm stroke was run in the laboratory at 2000 rpm; the engine torque was 153.5 N·m with all cylinders firing, and 123 N·m with one cylinder cut out. The engine consumed 12.2 kg of fuel per hour. Determine the indicated power, the friction power, the mechanical efficiency and the ISFC *(Capote & Mandawe p. 310)*.[^morse]
>
> $N = 2000/60 = 33.33\ \text{rev/s}$
>
> $BP_{(6)} = 2\pi(0.1535)(33.33) = 32.149\ \text{kW}$
>
> $BP_{(5)} = 2\pi(0.123)(33.33) = 25.761\ \text{kW}$
>
> $IP_{(1)} = BP_{(6)} - BP_{(5)} = 6.388\ \text{kW}$
>
> $IP = 6(6.388) = 38.33\ \text{kW}$
>
> $FP = IP - BP_{(6)} = 38.33 - 32.15 = 6.18\ \text{kW}$
>
> $e_m = \dfrac{32.15}{38.33} = 83.9\ \%$; $\ \text{ISFC} = \dfrac{12.2}{38.33} = 0.318\ \text{kg/kWh}$
>
> > [!success] Answer
> > $IP = 38.33\ \text{kW}$; $FP = 6.18\ \text{kW}$; $e_m = 83.9\ \%$; ISFC = 0.318 kg/kWh.

> [!example] Worked Example 8. Brake thermal efficiency of a supercharged engine (Capote & Mandawe board problem)
> A supercharged six-cylinder, four-stroke diesel engine of 10.48 cm bore and 12.7 cm stroke has a compression ratio of 15. On a dynamometer with a 53.34 cm arm at 2500 rpm, the scale reads 81.65 kg; 2.86 kg of fuel of 45,822.20 kJ/kg heating value is burned in a 6 min test, and air is metered to the cylinders at 0.182 kg/s. Find the brake thermal efficiency *(Capote & Mandawe pp. 313 to 314)*, and also the BMEP, the BSFC and the air-fuel ratio.
>
> $T = (81.65)(0.00981)(0.5334) = 0.42725\ \text{kN·m}$
>
> $BP = 2\pi T N = 2\pi(0.42725)(2500/60) = 111.85\ \text{kW}$
>
> $\dot m_f = \dfrac{2.86}{360} = 0.0079444\ \text{kg/s}$
>
> $e_{tb} = \dfrac{111.85}{(0.0079444)(45{,}822.20)} = \dfrac{111.85}{364.03} = 30.73\ \%$
>
> $V_D = \dfrac{\pi}{4}(0.1048)^2(0.127)\left(\dfrac{2500}{120}\right)(6) = 0.13694\ \text{m}^3/\text{s}$; $\ p_{mb} = \dfrac{111.85}{0.13694} = 816.8\ \text{kPa}$
>
> $\text{BSFC} = \dfrac{(0.0079444)(3600)}{111.85} = 0.2557\ \text{kg/kWh}$; $\ A/F = \dfrac{0.182}{0.0079444} = 22.9$
>
> > [!success] Answer
> > $e_{tb} = 30.73\ \%$; $p_{mb} = 817\ \text{kPa}$; BSFC = 0.256 kg/kWh; $A/F = 22.9$.

> [!example] Worked Example 9. Brake engine efficiency (Capote & Mandawe sample problem)
> A 500 kW diesel engine has a heat rate of 12,000 kJ/kWh. The compression ratio is 16 and the cut-off ratio 2.3; take $k = 1.32$. Calculate the engine efficiency based on the 500 kW output *(Capote & Mandawe pp. 315 to 316)*.
>
> **Brake thermal efficiency**
>
> $e_{tb} = \dfrac{3600}{\text{HR}} = \dfrac{3600}{12{,}000} = 0.300$
>
> **Diesel cycle efficiency**
>
> $e = 1 - \dfrac{1}{r_k^{\,k-1}}\left[\dfrac{r_c^{\,k} - 1}{k(r_c - 1)}\right] = 1 - \dfrac{1}{16^{0.32}}\left[\dfrac{2.3^{1.32} - 1}{1.32(2.3 - 1)}\right]$
>
> $e = 1 - \dfrac{1}{2.4284}\left[\dfrac{3.0025 - 1}{1.716}\right] = 1 - \dfrac{1.1669}{2.4284} = 0.5195$
>
> **Brake engine efficiency**
>
> $e_{eb} = \dfrac{e_{tb}}{e} = \dfrac{0.300}{0.5195}$
>
> > [!success] Answer
> > $e_{eb} = 57.75\ \%$.[^ebe]

> [!example] Worked Example 15. Brake power of a double-acting two-stroke engine (ALCO, Diesel Power Plant No. 44, ME Board October 1998, pp. 181 and 183)
> A double-acting, two-stroke compression-ignition engine has 8 cylinders, bore 700 mm, stroke 1350 mm and piston rod diameter 250 mm. At 108 rpm the indicated mean effective pressures above and below the pistons are 5.80 bar and 4.90 bar. The mechanical efficiency is 80 %. Find the brake power.
>
> **Basis.** A two-stroke cylinder has one power stroke per revolution, so $N = 108/60 = 1.8$ rev/s counts directly. The head end has the full piston area; the crank end loses the rod area.
>
> **Head end**
>
> $V_D = \dfrac{\pi}{4}D^2 L N n_c = \dfrac{\pi}{4}(0.70)^2(1.35)(1.8)(8) = 7.481\ \text{m}^3/\text{s}$
>
> $IP_h = p_{mi}V_D = (580\ \text{kPa})(7.481) = 4339\ \text{kW}$
>
> **Crank end**
>
> $V_D = \dfrac{\pi}{4}(D^2 - d^2)LNn_c = \dfrac{\pi}{4}(0.70^2 - 0.25^2)(1.35)(1.8)(8) = 6.527\ \text{m}^3/\text{s}$
>
> $IP_c = (490\ \text{kPa})(6.527) = 3198\ \text{kW}$
>
> **Brake power**
>
> $IP = 4339 + 3198 = 7537\ \text{kW}$; $\quad BP = e_m IP = 0.80(7537) = 6030\ \text{kW}$
>
> > [!success] Answer
> > $BP = 6030$ kW: choice B.

> [!example] Worked Example 16. Indicated thermal efficiency from fuel bought by the barrel (ALCO, Diesel Power Plant No. 39, ME Board October 1995, p. 178)
> A 2000 kW diesel engine unit uses 1 bbl of oil per 525 kWh produced. The oil is 25 °API. The generator efficiency is 93 % and the mechanical efficiency of the engine is 80 %. Find the thermal efficiency of the engine based on the indicated power.
>
> **Basis.** $Q_h = 41{,}130 + 139.6\,(°\text{API})$ as in §7.1; 1 bbl = 42 gal; 1 gal = 3.785 L.
>
> **Fuel**
>
> $SG = \dfrac{141.5}{131.5 + 25} = 0.9042$; $\quad m_f = (42)(3.785)(0.9042) = 143.7\ \text{kg per bbl}$; $\quad Q_h = 41{,}130 + 139.6(25) = 44{,}620\ \text{kJ/kg}$
>
> **Indicated output per barrel**
>
> $\dfrac{525}{(0.93)(0.80)} = 705.6\ \text{kWh}$
>
> **Efficiency**
>
> $e_{ti} = \dfrac{(705.6)(3600)}{(143.7)(44{,}620)} = 0.396$
>
> > [!success] Answer
> > $e_{ti} = 39.6\ \%$: choice C.
>
> No. 49 is the same type (3 MW plant, 3700 gal in 24 h, 25 °API, generator 90 %). The key divides the output by $0.90 \times 0.85$ and reaches 60 %, but the problem states a mechanical efficiency of 95 %.[^d49]

> [!example] Worked Example 17. Cost of fuel per kilowatt-hour with a temperature correction (ALCO, Diesel Power Plant No. 41, ME Board October 1995, pp. 179 to 181)
> A diesel-electric plant used 200 gal of fuel at 28 °C in 24 h and produced 3930 kWh. The fuel is 28 °API and was bought at P5.50 per litre measured at 15.6 °C. Find the fuel cost per kWh.
>
> **Basis.** The oil expands with temperature, so the 200 gal measured at 28 °C is less liquid at 15.6 °C; $SG_t = SG_{15.6}[1 - 0.0007(t - 15.6)]$ (the key uses 0.0007; §7.1 uses 0.00072).
>
> $SG_{15.6} = \dfrac{141.5}{131.5 + 28} = 0.8871$; $\quad SG_{28} = 0.8871[1 - 0.0007(12.4)] = 0.8794$
>
> $V_{15.6} = V_{28}\dfrac{SG_{28}}{SG_{15.6}} = 200\left(\dfrac{0.8794}{0.8871}\right) = 198.3\ \text{gal} = (198.3)(3.785) = 750.4\ \text{L}$
>
> $\text{cost per kWh} = \dfrac{(750.4\ \text{L})(\text{P}5.50/\text{L})}{3930\ \text{kWh}} = \text{P}1.05$
>
> > [!success] Answer
> > P1.05 per kWh: choice A. The key's 198.196 gal comes from $SG$ rounded to 0.887 and 0.879, while the unrounded ratio gives 198.26 gal; the cost is P1.05 with either.

> [!example] Worked Example 21. Speed reduction gear ratio for an alternator (PIPE Reviewer Day 8, p. 24)
> A 500 kW diesel engine develops a torque of 2 kN·m. The engine drives an alternating-current generator with 8 poles producing current at 60 Hz. Find the speed ratio of the speed reduction gear *(PIPE Reviewer Day 8, p. 24)*.
>
> **Engine speed from torque and brake power**
>
> $N_{\text{eng}} = \dfrac{BP}{2\pi T} = \dfrac{500\ \text{kW}}{2\pi(2\ \text{kN}\cdot\text{m})} = 39.789\ \text{rev/s} = 2387.3\ \text{rpm}$
>
> **Generator synchronous speed**
>
> $N_{\text{gen}} = \dfrac{120f}{P} = \dfrac{120(60)}{8} = 900\ \text{rpm}$
>
> **Speed reduction ratio**
>
> $\text{Speed ratio} = \dfrac{N_{\text{eng}}}{N_{\text{gen}}} = \dfrac{2387.3\ \text{rpm}}{900\ \text{rpm}} = 2.65$
>
> > [!success] Answer
> > Speed ratio $= 2.65$ (printed as 2.6 in the source).[^day8-gear]

> [!example] Worked Example 22. Motoring friction test on a single-cylinder engine (PIPE Reviewer Day 8, p. 25)
> During a trial of a four-stroke, single-cylinder engine, the load on the dynamometer is 20 kg at a radius of 50 cm and the speed is 3000 rpm. The bore and stroke are 20 cm and 30 cm. Fuel of calorific value 43 MJ/kg is supplied at 0.15 kg/min. After the test, fuel is cut off and an electric motor requires 5 kW to rotate the engine at the same speed. Determine the brake power, indicated power, mechanical efficiency, brake thermal efficiency, indicated thermal efficiency, BMEP, and IMEP *(PIPE Reviewer Day 8, p. 25)*.
>
> **Basis.** The motoring power at the same speed equals the friction power, $FP = 5\ \text{kW}$.
>
> **Brake power, indicated power, and mechanical efficiency**
>
> $T = (20\ \text{kg})(0.00981\ \text{kN/kg})(0.50\ \text{m}) = 0.0981\ \text{kN}\cdot\text{m}$
>
> $BP = 2\pi T N = 2\pi(0.0981)(3000/60) = 30.82\ \text{kW}$
>
> $IP = BP + FP = 30.82 + 5 = 35.82\ \text{kW}$
>
> $e_m = \dfrac{BP}{IP} = \dfrac{30.82}{35.82} = 86.04\ \%$
>
> **Thermal efficiencies**
>
> $Q_s = \dot m_f Q_h = \left(\dfrac{0.15\ \text{kg/min}}{60\ \text{s/min}}\right)(43{,}000\ \text{kJ/kg}) = 107.50\ \text{kW}$
>
> $e_{tb} = \dfrac{30.82}{107.50} = 28.67\ \%$; $\quad e_{ti} = \dfrac{35.82}{107.50} = 33.32\ \%$
>
> **Displacement and mean effective pressures** (four-stroke, single-cylinder)
>
> $V_D = \dfrac{\pi}{4}(0.20)^2(0.30)\left(\dfrac{3000}{120}\right)(1) = 0.23562\ \text{m}^3/\text{s}$
>
> $p_{mb} = \dfrac{30.82}{0.23562} = 130.8\ \text{kPa}$; $\quad p_{mi} = \dfrac{35.82}{0.23562} = 152.0\ \text{kPa}$
>
> > [!success] Answer
> > $BP = 30.82\ \text{kW}$; $IP = 35.82\ \text{kW}$; $e_m = 86.04\ \%$; $e_{tb} = 28.67\ \%$; $e_{ti} = 33.32\ \%$; $p_{mb} = 130.8\ \text{kPa}$; $p_{mi} = 152.0\ \text{kPa}$.

---
## 8. Heat balance

### 8.1 Where the fuel energy goes

Energy entering with the fuel splits into four streams: shaft brake work, heat rejected to jacket cooling water, sensible enthalpy carried out by exhaust gas, and a remainder covering radiation, friction, and unaccounted losses found by difference *(Capote & Mandawe p. 321; Agulan L4.0 PS, p. 7)*.

| Item | Heat (kW) | Percent of the heat supplied |
|---|---|---|
| 1. Useful output (brake power) | $BP$ | $\dfrac{BP}{\dot m_f Q_h}$ |
| 2. Cooling loss | $\dot m_w c_w (t_2 - t_1)$ | $\dfrac{\dot m_w c_w \Delta t_w}{\dot m_f Q_h}$ |
| 3. Exhaust loss | $\dot m_g c_{pg} (t_g - t_a)$, with $\dot m_g = \dot m_a + \dot m_f$ | $\dfrac{\dot m_g c_{pg} \Delta t_g}{\dot m_f Q_h}$ |
| 4. Radiation, friction and unaccounted losses | By difference | $100 - \sum(1\ \text{to}\ 3)$ |
| Total: heat supplied | $\dot m_f Q_h$ | 100 % |

*(Capote & Mandawe p. 321)*[^hb-table]

**Typical full-load heat balance**, as a percentage of the heat supplied *(Capote & Mandawe p. 322; Agulan L4.0 PS, p. 7)*:[^hb-labels]

| Item | Diesel engine | Otto (gasoline) engine |
|---|---|---|
| Useful output (brake power) | 34 % | 25 % |
| Cooling loss | 30 % | 30 % |
| Exhaust loss | 26 % | 37 % |
| Radiation, friction and unaccounted losses | 10 % | 8 % |
| Total | 100 % | 100 % |

![[9.8-17-heat-balance-comparison.webp|650]]
*Typical full-load energy distribution of a diesel (CI) engine compared with an Otto (SI) engine. Data from Capote & Mandawe (p. 322) and Labra (p. 29).*

Friction work does not exit as an independent thermal stream: rubbing at bearings, piston skirts, and rings converts it into heat carried away by the lubricating oil cooler, jacket water, and casing radiation. Together, exhaust gas and cooling water account for over half of the fuel energy, which is why waste heat recovery targets them (Section 8.3).

> [!example] Worked Example 10. Heat balance of an engine test
> A diesel engine on test burns 125 kg/h of fuel of $Q_h = 44{,}000\ \text{kJ/kg}$ and delivers 520 kW brake power. The jacket cooling water flows at 5.5 kg/s and rises 20 °C in temperature. The air-fuel ratio is 25; the exhaust leaves at 420 °C with $c_{pg} = 1.05\ \text{kJ/kg·K}$, and the ambient air is at 30 °C. Draw up the heat balance.
>
> **Heat supplied**
>
> $\dot m_f Q_h = \dfrac{125}{3600}(44{,}000) = 1527.8\ \text{kW}$
>
> **Cooling loss**
>
> $\dot m_w c_w \Delta t_w = (5.5)(4.187)(20) = 460.6\ \text{kW}$
>
> **Exhaust loss**
>
> $\dot m_g = (A/F + 1)\dot m_f = (26)\dfrac{125}{3600} = 0.9028\ \text{kg/s}$
>
> $\dot m_g c_{pg}(t_g - t_a) = (0.9028)(1.05)(420 - 30) = 369.7\ \text{kW}$
>
> **By difference**
>
> $1527.8 - 520 - 460.6 - 369.7 = 177.5\ \text{kW}$
>
> > [!success] Answer
> >
> > | Item | kW | % |
> > |---|---|---|
> > | Brake power | 520.0 | 34.0 |
> > | Cooling water | 460.6 | 30.1 |
> > | Exhaust | 369.7 | 24.2 |
> > | Radiation, friction, unaccounted | 177.5 | 11.6 |
> > | Heat supplied | 1527.8 | 100.0 |
>
> The brake heat rate is $(3600)(1527.8)/520 = 10{,}577\ \text{kJ/kWh}$, and the BSFC $125/520 = 0.240\ \text{kg/kWh}$.

> [!tip] Quick fact
> Typical diesel heat balance: **34 % brake, 30 % cooling, 26 % exhaust, 10 % other**.

### 8.2 Closed cooling system

In a closed cooling system, treated fresh water circulates in a sealed loop from the engine water jackets through a shell-and-tube heat exchanger and back to the engine, while a separate raw-water loop pulls heat from the other side of the exchanger and rejects it in a cooling tower. Keeping raw water out of the engine block prevents mineral scale from insulating hot cylinder heads and cracking them.

![[9.8-11-closed-cooling-system.webp|650]]
*Diesel engine with a closed cooling system: the jacket water circulates from the engine (A) through a heat exchanger and back (B); the raw water carries the heat from the heat exchanger to a cooling tower. Capote & Mandawe p. 322.*

The heat given up by the jacket water in the heat exchanger is taken up by the raw water *(Capote & Mandawe p. 322)*:

$$Q_{wj} = Q_w: \qquad \dot m_{wj}\,c_{pwj}\,\Delta T_{wj} = \dot m_w\,c_{pw}\,\Delta T_w, \qquad \dot m_{wj}\,\Delta T_{wj} = \dot m_w\,\Delta T_w$$

The simplified form holds when both circuits carry water with equal specific heat; for example, 8 kg/s of jacket water cooled from 80 to 70 °C needs 10 kg/s of raw water heated by 8 °C. Heat-exchanger sizing methods appear in [[Conduction, Convection, Radiation and Heat Exchangers]], and cooling-tower calculations in [[Condensers, Cooling Towers and Feedwater Pumps]].

> [!tip] Quick fact
> - Closed cooling water balance: $\dot m_{wj} \Delta T_{wj} = \dot m_w \Delta T_w$ (both streams liquid water).
> - In English-unit cooling problems, $1\ \text{hp} = 42.4\ \text{Btu/min}$, $1\ \text{ft}^3 = 7.481\ \text{US gal}$, and $\rho_w = 62.4\ \text{lb/ft}^3$ *(ALCO Nos. 35, 45)*.

> [!example] Worked Example 18. Jacket water in gallons per minute (ALCO, Diesel Power Plant Nos. 35 and 45, ME Board 1992 and 1997, pp. 175 to 176 and 183)
> **No. 35.** An 8-cylinder, four-stroke engine, 400 mm × 600 mm, runs at 280 rpm with an indicated mean effective pressure of 130 psi. Fuel consumption is 0.6 lb/hp-hr on 19,100 Btu/lb. The jacket water carries away 25 % of the heat supplied, and the allowable rise is 40 °F. Find the jacket-water capacity in gpm.
>
> **Basis.** The key takes the fuel rate per **indicated** horsepower, since only the imep is given.
>
> $V_D = \dfrac{\pi}{4}(0.4)^2(0.6)\dfrac{280}{2(60)}(8) = 1.407\ \text{m}^3/\text{s}$; $\quad IP = (130)\dfrac{101.325}{14.7}(1.407) = 1261.2\ \text{kW} = 1690.6\ \text{hp}$
>
> $\dot m_f = 0.6(1690.6) = 1014.3\ \text{lb/h}$; $\quad Q = (1014.3)(19{,}100) = 19.37 \times 10^6\ \text{Btu/h}$
>
> $Q_j = 0.25(19.37 \times 10^6)/60 = 80{,}724\ \text{Btu/min}$; $\quad \dot m_w = \dfrac{80{,}724}{(1)(40)} = 2018\ \text{lb/min}$
>
> $\dot V_w = \dfrac{2018(7.481)}{62.4} = 241.9\ \text{gpm}$
>
> **No. 45.** Of 80 bhp developed on test, 45 hp is absorbed by the cooling water. The water enters the radiator at 200 °F ($h$ = 168.07 Btu/lb) and leaves at 190 °F (158.03 Btu/lb). Find the water flow.
>
> $\dot m_w = \dfrac{(45)(42.4)}{168.07 - 158.03} = 190.0\ \text{lb/min}$; $\quad \dot V_w = \dfrac{190.0}{62.4}(7.481) = 22.8\ \text{gpm}$
>
> > [!success] Answer
> > No. 35: 241.9 gpm (choice C, 242). No. 45: 22.8 gpm (choice C, 23 gpm). The constant 42.4 is Btu per minute per hp; 7.481 is gallons per ft³.

### 8.3 Waste heat recovery boiler

Exhaust gases leave a diesel manifold at 350 to 500 °C (and higher at full load), carrying roughly one-quarter of the fuel's heating value straight up the stack unless recovered. Routing that gas through a finned-tube **waste heat recovery boiler (WHRB)** boils pressurized water into process steam or preheats heavy fuel oil. This raises overall plant thermal utilization without burning extra fuel.

![[9.8-12-waste-heat-recovery-boiler.webp|650]]
*Waste heat recovery boiler: exhaust gas from the engine (A) enters at $t_{gi}$ and leaves at $t_{go}$ while raising steam; jacket water (B) can feed the boiler. Capote & Mandawe p. 322.*

By an energy balance on the boiler, the heat given up by the gas equals the heat taken up by the water and steam *(Capote & Mandawe p. 323; Agulan L4.0 PS, p. 9)*:

$$\dot m_s(h_s - h_f) = \dot m_g\,c_{pg}\,(t_{gi} - t_{go}), \qquad \dot m_s = \frac{\dot m_g\,c_{pg}\,\Delta t_g}{h_s - h_f}$$

and the boiler efficiency, the heat in the steam over the heat given up by the gas, is $e_{\text{boiler}} = \dfrac{\dot m_s(h_s - h_f)}{\dot m_g c_{pg}\Delta t_g}$ *(Capote & Mandawe p. 323)*. The gas outlet temperature is kept above the acid dew point of the exhaust ([[Combustion and Flue Gas Analysis]], Section 8). The same balance, applied to the exhaust of a gas turbine, is the heat recovery steam generator of the combined cycle ([[Vapor and Combined Power Cycles]]).

> [!example] Worked Example 11. Steam from a waste heat recovery boiler (Sample Problem 7)
> A waste heat recovery boiler receives 10 kg/s of hot gas at 950 °C from a diesel engine. The gas ($c_p = 1.0\ \text{kJ/kg·K}$) leaves at 250 °C. Steam is produced at 5 MPa, dry saturated, from feedwater at 95 °C. How much steam is produced per hour? *(Agulan L4.0 PS, p. 10)*
>
> **Enthalpies**
>
> $h_s = h_g$ at 5 MPa $= 2794.2\ \text{kJ/kg}$ (Table A-5)
>
> $h_f$ at 95 °C $= 398.09\ \text{kJ/kg}$ (Table A-4)
>
> **Heat given up by the gas**
>
> $Q = \dot m_g c_{pg}(t_{gi} - t_{go}) = (10)(1.0)(950 - 250) = 7000\ \text{kW}$
>
> **Steam**
>
> $\dot m_s = \dfrac{Q}{h_s - h_f} = \dfrac{7000}{2794.2 - 398.09} = \dfrac{7000}{2396.11} = 2.9214\ \text{kg/s}$
>
> > [!success] Answer
> > $\dot m_s = 2.921\ \text{kg/s} = 10{,}517\ \text{kg/h}$.
>
> The problem takes the boiler as perfect. With a boiler efficiency of 85 %, the steam would be 8939 kg/h.

> [!example] Worked Example 19. Heat balance and a waste heat boiler fed from the jacket water (ALCO, Diesel Power Plant No. 38, ME Board June 1990, pp. 177 to 178)
> A 1119 kW, six-cylinder, four-stroke diesel engine uses 0.23 kg/kWh of fuel of heating value 44,099 kJ/kg. A waste heat boiler recovers 35 % of the exhaust loss. The jacket-water loss is 30 % and the friction and radiation loss is 8 % of the fuel energy. How much steam at 136 kPa, dry saturated, can the boiler make if the feedwater is jacket water at 70 °C?
>
> **Heat supplied**
>
> $\dot m_f = (0.23)(1119) = 257.4\ \text{kg/h}$; $\quad Q_g = \dfrac{257.4}{3600}(44{,}099) = 3152.7\ \text{kW}$
>
> **Heat balance.** All four energy streams sum to the heat supplied:
>
> $Q_g = 0.30Q_g + 1119 + \text{exhaust} + 0.08Q_g$
>
> $\text{exhaust} = 3152.7 - 945.8 - 1119 - 252.2 = 835.7\ \text{kW}$
>
> **Boiler**
>
> $Q_b = 0.35(835.7) = 292.5\ \text{kW}$; $\quad h_f$ at 70 °C $= 292.98$; $\quad h_g$ at 136 kPa $= 2689.1\ \text{kJ/kg}$
>
> $\dot m_s = \dfrac{292.5}{2689.1 - 292.98} = 0.1221\ \text{kg/s} = 439\ \text{kg/h}$
>
> > [!success] Answer
> > $\dot m_s = 439$ kg/h: choice A. The exhaust loss (26.5 % of the fuel energy) lies close to the typical 26 % of Appendix B, item 12.

> [!tip] Quick fact
> - Waste heat boiler balance: $\dot m_s (h_s - h_f) = e_{\text{boiler}}\,\dot m_g c_{pg}(t_{gi} - t_{go})$.
> - Keep stack exit temperature $t_{go}$ above the exhaust acid dew point ([[Combustion and Flue Gas Analysis]]) to prevent sulfuric-acid tube corrosion.

---

## 9. Engine operation at altitude

Move a naturally aspirated diesel generator from Manila (sea level) up to Baguio (about 1500 m elevation) and the pistons still sweep the same cylinder volume on every intake stroke, but each cubic metre of mountain air weighs roughly 15 % less. With fewer kilograms of oxygen trapped per stroke, the engine cannot burn its sea-level fuel charge cleanly without black smoke, so indicated power drops directly with air density while mechanical friction in the bearings and rings stays practically constant.

An engine draws in a fixed **volume** of air per stroke. At altitude the air is thinner, so the mass of air, and with it the fuel that can be burned and the power, falls. The handout states the assumptions on which the altitude problems are solved, the **engine constants** *(Agulan L4.0 PS, p. 8)*:

1. The friction power is the same at the elevated site: $FP_1 = FP_2$.
2. The mass of fuel consumed is the same: $\dot m_{f1} = \dot m_{f2}$.
3. The volume of air drawn in is the same: $V_{a1} = V_{a2}$.
4. The indicated power is proportional to the density of the air: $\dfrac{IP_1}{IP_2} = \dfrac{\rho_1}{\rho_2}$, with $\rho = \dfrac{P}{RT}$.

**The standard atmosphere in board problems** *(Agulan L4.0 PS, p. 8; Capote & Mandawe p. 323)*: at sea level 29.92 in Hg (101.325 kPa) and 520 °R (60 °F, 15.6 °C, 288.6 K); the pressure falls about **1 in Hg per 1000 ft** and the temperature about **3.6 °F per 1000 ft**:

$$B = 29.92 - \frac{h}{1000}\ \text{in Hg}, \qquad T = 520 - \frac{3.6h}{1000}\ \text{°R}, \qquad h\ \text{in ft}$$

> [!info] Power at altitude
> The power of an engine at a site of barometric pressure $B$ and absolute temperature $T$, from its standard (sea-level) power $P_s$.
>
> Formula: $P = P_s\left(\dfrac{B}{29.92}\right)\sqrt{\dfrac{520}{T}}$ (English units); $\quad P = P_s\left(\dfrac{P_{\text{act}}}{101.325}\right)\sqrt{\dfrac{288.6}{T}}$ (SI units)[^alt-temp]
>
> Pressure effect alone: $P = P_s\left(\dfrac{B}{29.92}\right)$
>
> Units: $B$ in in Hg, $T$ in °R; $P_{\text{act}}$ in kPa, $T$ in K.
>
> Example: 1500 kW engine at 2800 ft, pressure effect alone: $B = 29.92 - 2.8 = 27.12\ \text{in Hg}$, $P = 1500(27.12/29.92) = 1359.6\ \text{kW}$ *(Capote & Mandawe p. 324)*.

![[9.8-14-altitude-derating.webp|600]]
*Power of a naturally aspirated engine at elevation, as a percentage of its sea-level power: pressure effect alone, pressure and temperature together, and the form printed in the handout and in Capote & Mandawe.*

The temperature correction is small beside the pressure correction; the colder air at altitude partly offsets the lower pressure. A turbocharged engine loses less power with altitude than these relations predict, since its turbocharger speeds up in the thinner air, and manufacturers publish their own derating curves for it.

> [!example] Worked Example 12. Power at altitude (Sample Problem 8)
> Find the power that a 2.5 MW diesel engine can develop at an altitude of 1981.2 m when both barometric pressure and ambient temperature changes are included *(Agulan L4.0 PS, p. 10)*.
>
> $h = \dfrac{1981.2\ \text{m}}{0.3048\ \text{m/ft}} = 6500\ \text{ft}$
>
> $B = 29.92 - \dfrac{6500}{1000} = 23.42\ \text{in Hg}$
>
> $T = 520 - \dfrac{3.6(6500)}{1000} = 496.6\ \text{°R}$
>
> $P = P_s\left(\dfrac{B}{29.92}\right)\sqrt{\dfrac{520}{T}} = (2.5)\left(\dfrac{23.42}{29.92}\right)\sqrt{\dfrac{520}{496.6}}$
>
> $P = (2.5)(0.78275)(1.02329)$
>
> > [!success] Answer
> > $P = 2.00\ \text{MW}$ (80.1 % of the sea-level rating).
>
> With the temperature ratio inverted, as printed in the sources, the result is $(2.5)(0.78275)(0.97724) = 1.91\ \text{MW}$; answer keys built on the printed form show 1.91 MW.

> [!example] Worked Example 13. Brake power at a higher site (Sample Problem 5)
> A 500 kW diesel engine operates at 101.3 kPa and 27 °C in Manila. If the engine is operated in Baguio at 93 kPa and 23 °C, what brake power will it develop, if its mechanical efficiency is 85 %? *(Agulan L4.0 PS, p. 9)*
>
> **Conditions in Manila**
>
> $IP_1 = \dfrac{BP_1}{e_m} = \dfrac{500}{0.85} = 588.24\ \text{kW}$
>
> $FP = IP_1 - BP_1 = 588.24 - 500 = 88.24\ \text{kW}$
>
> **Density ratio**
>
> $\dfrac{\rho_2}{\rho_1} = \dfrac{P_2/T_2}{P_1/T_1} = \dfrac{93/296.15}{101.3/300.15} = \dfrac{0.31403}{0.33750} = 0.9305$
>
> **Conditions in Baguio**, with the friction power unchanged:
>
> $IP_2 = IP_1\dfrac{\rho_2}{\rho_1} = (588.24)(0.9305) = 547.34\ \text{kW}$
>
> $BP_2 = IP_2 - FP = 547.34 - 88.24$
>
> > [!success] Answer
> > $BP_2 = 459.1\ \text{kW}$.[^ps5-old]
>
> The brake power falls by 8.2 %, more than the 7.0 % fall in density, because the friction power does not fall with it; the mechanical efficiency at Baguio is $459.1/547.3 = 83.9\ \%$.

> [!example] Worked Example 14. BSFC at a higher site (Sample Problem 6)
> At 101.325 kPa and 27 °C, a diesel engine has the full-throttle characteristics: brake power 275 kW, brake specific fuel consumption 0.25 kg/kWh, air-fuel ratio 22, mechanical efficiency 88 %. If the engine operates at 84.5 kPa and 15.5 °C, find the brake specific fuel consumption *(Agulan L4.0 PS, pp. 9 to 10)*.
>
> **At the standard site**
>
> $\dot m_f = (\text{BSFC})(BP) = (0.25)(275) = 68.75\ \text{kg/h}$
>
> $IP_1 = \dfrac{275}{0.88} = 312.50\ \text{kW}$; $\ FP = 312.50 - 275 = 37.50\ \text{kW}$
>
> **Density ratio**
>
> $\dfrac{\rho_2}{\rho_1} = \dfrac{84.5/288.65}{101.325/300.15} = \dfrac{0.29274}{0.33758} = 0.8672$
>
> **At the elevated site** (friction power and fuel mass unchanged):
>
> $IP_2 = (312.50)(0.8672) = 270.99\ \text{kW}$
>
> $BP_2 = IP_2 - FP = 270.99 - 37.50 = 233.49\ \text{kW}$
>
> $\text{BSFC}_2 = \dfrac{\dot m_f}{BP_2} = \dfrac{68.75}{233.49}$
>
> > [!success] Answer
> > $\text{BSFC}_2 = 0.2944\ \text{kg/kWh}$.
>
> The air mass falls with the density while the fuel is held constant, so the air-fuel ratio falls from 22 to $22(0.8672) = 19.1$; the engine burns the same fuel for less work.

> [!example] Worked Example 20. Altitude: ALCO Nos. 24 and 25 against the standard correction (ALCO, Diesel Power Plant Nos. 24 and 25, p. 169)
> **No. 24.** What is the maximum power of a 2000 kW engine at 3000 ft, pressure effect alone?
>
> $B = 29.92 - 3 = 26.92\ \text{in Hg}$; $\quad P = 2000\left(\dfrac{26.92}{29.92}\right) = 1799.5\ \text{kW}$ (choice D, 1800 kW)
>
> **No. 25.** A 1000 kW engine works at 1500 m (4921.5 ft). Find the power considering the pressure effect alone.
>
> $B = 29.92 - 4.9215 = 24.9985\ \text{in Hg}$; $\quad T = 520 - \dfrac{3.6(4921.5)}{1000} = 502.28\ \text{°R}$
>
> | Method | Power (kW) |
> |---|---|
> | Pressure alone, $P_s(B/29.92)$ | 835.5 |
> | Pressure and temperature, standard form $P_s(B/29.92)\sqrt{520/T}$ | 850.1 |
> | Pressure and temperature, handout form $P_s(B/29.92)\sqrt{T/520}$ | 821.2 |
> | The key's solution: $P_s\sqrt{T/520}$ (temperature factor only) | 982.8 |
>
> > [!success] Answer
> > No. 24: 1800 kW. No. 25: the pressure-alone result is **835.5 kW**, which is not among the choices (753, 823, 345, 983); the key prints 983 kW (choice D) from the temperature factor alone.[^d25]

> [!tip] Quick fact
> - Pressure falls about 1 in Hg and temperature about 3.6 °F per 1000 ft.
> - Friction power and fuel mass stay constant and IP varies with density, so brake power falls faster than density.

---

## 10. Self-checks

> [!question]- 1. Why is the speed divided by 2 in the displacement of a four-stroke engine, and not of a two-stroke engine?
> > [!success]- Answer
> > The displacement in these formulas is the volume swept per unit time in power strokes. A four-stroke cylinder has one power stroke every two revolutions, a two-stroke cylinder one every revolution; so the number of power strokes per second is $N/2$ for the four-stroke engine and $N$ for the two-stroke engine.

> [!question]- 2. An engine has an IMEP of 1050 kPa and a BMEP of 900 kPa. What is its mechanical efficiency? If its friction power is constant, what happens to the mechanical efficiency at half load?
> > [!success]- Answer
> > $e_m = p_{mb}/p_{mi} = 900/1050 = 85.7\ \%$. The friction mean effective pressure, $1050 - 900 = 150\ \text{kPa}$, stays about the same at all loads. At half load $p_{mb} = 450\ \text{kPa}$ and $p_{mi} = 450 + 150 = 600\ \text{kPa}$, so $e_m = 450/600 = 75\ \%$: the mechanical efficiency falls at part load.

> [!question]- 3. A generating set has a combined heat rate of 9000 kJ/kWh on fuel of 43,000 kJ/kg. Find its combined thermal efficiency and its CSFC.
> > [!success]- Answer
> > $e_{tc} = 3600/9000 = 40\ \%$; CSFC $= 9000/43{,}000 = 0.209\ \text{kg/kWh}$.

> [!question]- 4. How many poles must a 60 Hz generator have to be coupled directly to an engine running at 720 rpm?
> > [!success]- Answer
> > $P = 120f/N = 120(60)/720 = 10$ poles.

> [!question]- 5. Why does a diesel engine keep a good efficiency at part load, while a gasoline engine does not?
> > [!success]- Answer
> > The diesel engine controls its load by the quantity of fuel injected; the air is not throttled, so the compression and expansion, and the pumping work, are nearly the same at all loads, and the leaner mixture at part load burns efficiently. A gasoline engine controls its load by throttling the air-fuel mixture, which adds pumping work and lowers the effective compression at part load.

> [!question]- 6. When an engine is moved from sea level to a high-altitude site, which quantities stay constant, which fall, and how does BSFC change?
> > [!success]- Answer
> > The friction power, the fuel mass and the volume of air stay constant (the engine constants); the air density, and with it the indicated power, falls. The brake power falls more than the density, since the friction power is unchanged, and the same fuel produces less brake power: the BSFC rises (Worked Example 14).

> [!question]- 7. Where does the "friction" part of the heat balance actually go?
> > [!success]- Answer
> > Friction work becomes heat at the rubbing surfaces (piston rings, liners, bearings). It is carried away by the lubricating oil (and so, through the oil cooler, by the cooling water) and radiated from the engine surfaces. In the heat balance it is lumped with radiation and unaccounted losses, found by difference.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Power cascade and thermal efficiency
**Spot it.** Givens include any combination of fuel flow $\dot m_f$, heating value $Q_h$, $IP$, $BP$, $EP$, $e_m$, $e_g$, heat rate, or SFC.
**3-Minute Steps.**
  1. Write the four-level chain: $Q_s = \dot m_f Q_h \xrightarrow{e_{ti}} IP \xrightarrow{e_m} BP \xrightarrow{e_g} EP$.
  2. Convert fuel flow to $\text{kg/s}$ (divide $\text{kg/h}$ by 3600) so $Q_s$ is in kW; convert hp to kW using $1\ \text{hp} = 0.746\ \text{kW}$.
  3. If an engine-driven exciter is stated, add $P_{\text{exciter}}$ to $EP/e_g$ to get total $BP$.
  4. Use $\text{HR} = 3600/e$ (SI) and $\text{SFC} = \text{HR}/Q_h$ at the exact same power level (indicated, brake, or combined).
**Traps & conventions.** Never divide by $e_m$ when going from $IP$ to $BP$ ($IP > BP > EP$). Keep thermal efficiency ($P/Q_s$) distinct from engine efficiency ($e_{\text{th}}/e_{\text{Diesel}}$).
**Sanity check.** Combined thermal efficiency for a diesel generator sits near 30 to 45 %, so combined heat rate sits near 8000 to 12,000 kJ/kWh (never below 3600 kJ/kWh).

### Pattern 2: Piston displacement ($V_D$) and mean effective pressure
**Spot it.** Givens include bore $\times$ stroke ($D \times L$), cylinder count $n_c$, rpm $N$, two-stroke or four-stroke, indicator card area/length/spring scale, or dynamometer torque.
**3-Minute Steps.**
  1. Put $D$ and $L$ in metres (bore is always first) and $N$ in rev/s ($\text{rpm}/60$).
  2. Compute $V_D = (\pi/4)D^2 L N_{\text{eff}} n_c n_p$, using $N_{\text{eff}} = N/2$ for four-stroke and $N_{\text{eff}} = N$ for two-stroke.
  3. For double-acting engines with rod diameter $d$ given, compute head-end $V_{D,h}$ with $D^2$ and crank-end $V_{D,c}$ with $(D^2 - d^2)$ separately.
  4. Link pressure to power via $IP = p_{mi}V_D$ and $BP = p_{mb}V_D = 2\pi T N$, with $p_{mi} = A_c S_c / L_c$.
**Traps & conventions.** Forgetting the $/2$ on four-stroke engines doubles $V_D$ and halves MEP. Convert $\text{kgf/cm}^2$ to kPa with $98.0665$ and $\text{kgf}$ on a brake arm to kN with $0.00981$.
**Sanity check.** Naturally aspirated BMEP is roughly 600 to 900 kPa; turbocharged BMEP is roughly 1200 to 2500 kPa.

### Pattern 3: Morse test and motoring test for friction power
**Spot it.** Multi-cylinder engine brake power or torque is given with all cylinders firing and with one cylinder cut out, or a motoring kW is given with fuel shut off.
**3-Minute Steps.**
  1. For a Morse test at constant speed: $IP_{(1)} = BP_{\text{all}} - BP_{\text{one cut}}$.
  2. Sum all cylinder $IP$ values (or multiply by $n_c$ if identical) to get total $IP$, then $FP = IP - BP_{\text{all}}$.
  3. For a motoring test: set $FP = P_{\text{motor}}$, then $IP = BP + FP$.
  4. Compute $e_m = BP/IP$.
**Traps & conventions.** Do not subtract $FP$ from $BP$; indicated power is always larger ($IP = BP + FP$).
**Sanity check.** Mechanical efficiency at full load normally falls between 75 % and 90 %.

### Pattern 4: Fuel gravity correction and barrel/gallon cost problems
**Spot it.** Hydrometer reading at temperature $t \ne 15.6\ ^\circ\text{C}$, fuel rated in ${}^\circ\text{API}$, or consumption given in barrels/gallons per day or per kWh.
**3-Minute Steps.**
  1. Correct warm hydrometer reading to 15.6 °C: $SG_{15.6} = SG_t / [1 - 0.00072(t - 15.6)]$ (note ALCO keys use 0.0007).
  2. Convert ${}^\circ\text{API} = 141.5/SG_{15.6} - 131.5$ and $Q_h = 41{,}130 + 139.6({}^\circ\text{API})$.
  3. Convert volume using US measures: $1\ \text{bbl} = 42\ \text{US gal}$, $1\ \text{US gal} = 3.785\ \text{L}$, and $m_f = V_{\text{L}} \cdot SG$ (kg).
  4. When fuel is priced at 15.6 °C but metered warm at $t$, shrink the billed volume by $V_{15.6} = V_t (SG_t / SG_{15.6})$.
**Traps & conventions.** Never plug warm $SG_t$ straight into the API formula, and always use US gallons (3.785 L) rather than imperial gallons (4.546 L).
**Sanity check.** Diesel fuel oil typically has $SG_{15.6} \approx 0.82$ to $0.92$ (22 to 40 ${}^\circ\text{API}$) and $Q_h \approx 44{,}000$ to $46{,}000\ \text{kJ/kg}$.

### Pattern 5: Heat balance and waste heat recovery
**Spot it.** Givens include cooling-water $\Delta t_w$, exhaust temperature $t_g$, air-fuel ratio, percent heat losses, or WHRB steam pressure and feedwater temperature.
**3-Minute Steps.**
  1. Find heat supplied $Q_s = \dot m_f Q_h$ (kW).
  2. Compute exhaust gas mass flow $\dot m_g = (A/F + 1)\dot m_f$ and exhaust loss $\dot m_g c_{pg}(t_g - t_a)$.
  3. For cooling flow, solve $\dot m_w = Q_{\text{cool}} / [c_w \Delta t_w]$ (in English units, $\dot V_w = [\dot m_w (\text{lb/min}) / 62.4] \times 7.481\ \text{gpm}$).
  4. For a WHRB, look up $h_s$ and $h_f$ in the steam tables and solve $\dot m_s = Q_{\text{rec}} / (h_s - h_f)$.
**Traps & conventions.** Jacket-water loss percentage is a fraction of **heat supplied $Q_s$**, not brake power. WHRB recovery percentage applies to the **exhaust loss** rather than the total fuel energy.
**Sanity check.** Exhaust loss is roughly 25 to 30 % of $Q_s$, and cooling loss is roughly 25 to 32 % of $Q_s$.

### Pattern 6: Engine operation at altitude
**Spot it.** Sea-level rating moved to a higher elevation (m or ft) or lower barometric pressure ($P_2, T_2$).
**3-Minute Steps.**
  1. If $e_m$ and site $(P_2, T_2)$ are given (engine-constants method): find $IP_1 = BP_1/e_m$, lock $FP = IP_1 - BP_1$, scale $IP_2 = IP_1 (P_2/P_1)(T_1/T_2)$, then $BP_2 = IP_2 - FP$ (with $T$ in Kelvin).
  2. If only elevation $h$ (convert m to ft by $/0.3048$) is given: compute $B = 29.92 - h/1000$ in Hg and $T = 520 - 3.6h/1000\ ^\circ\text{R}$.
  3. Apply $P = P_s(B/29.92)$ for pressure effect alone, or $P = P_s(B/29.92)\sqrt{520/T}$ for standard pressure-and-temperature correction.
**Traps & conventions.** Keep $FP$ constant so $BP_2 = IP_2 - FP$ (do not multiply $IP_2$ by sea-level $e_m$). Remember that some Philippine reviewers print $\sqrt{T/520}$ inverted; check both if choices cluster tightly.
**Sanity check.** At 1500 to 2000 m, naturally aspirated power falls roughly 15 to 22 %, and BSFC rises because $\dot m_f$ stays constant while $BP$ drops.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units |
|---|---|---|
| Heat supplied | $Q_s = \dot m_f Q_h$ | kW |
| Heating value of fuel oil | $Q_h = 41{,}130 + 139.6\,°\text{API}$; $Q_h = 51{,}716 - 8{,}793.8\,SG^2$ | kJ/kg |
| Air-fuel ratio | $\dot m_a/\dot m_f$, $\dot m_a = P\dot V_a/(RT)$ | kg/kg |
| Displacement | $V_D = \frac{\pi}{4}D^2 L N n_c n_p$; four-stroke: $N/2$; double-acting with rod $d$: $\frac{\pi}{4}[D^2+(D^2-d^2)]LNn_c$ | m³/s |
| Piston speed | $2LN$ | m/s |
| IMEP from the card | $p_{mi} = A_c S_c/L_c$ | kPa |
| Indicated power | $IP = p_{mi}V_D$ | kW |
| Brake power | $BP = 2\pi TN = p_{mb}V_D$; $\ 2\pi TN/33{,}000$ hp | kW |
| Friction power | $FP = IP - BP$ | kW |
| Morse test | $IP = n_c[BP_{\text{all}} - BP_{\text{one cut}}]$ | kW |
| Mechanical efficiency | $e_m = BP/IP = p_{mb}/p_{mi}$ | |
| Generator efficiency | $e_g = EP/BP$ | |
| Thermal efficiencies | $e_{ti} = IP/\dot m_f Q_h$; $e_{tb} = BP/\dot m_f Q_h$; $e_{tc} = EP/\dot m_f Q_h$ | |
| Engine efficiencies | $e_{ei} = e_{ti}/e$; $e_{eb} = e_{tb}/e$; $e_{ec} = e_{tc}/e$ | |
| Diesel cycle efficiency | $e = 1 - \dfrac{1}{r_k^{k-1}}\left[\dfrac{r_c^k - 1}{k(r_c - 1)}\right]$ | |
| Volumetric efficiency | $e_v = V_a/V_D$, $V_a = \dot m_a RT/P$ | |
| Specific fuel consumption | $3600\,\dot m_f/(IP, BP\ \text{or}\ EP)$ | kg/kWh |
| Heat rate | $3600\,\dot m_f Q_h/(\text{power}) = 3600/e$ (SI); $2545/e$ (Btu/hp·h) | kJ/kWh |
| Generator speed & gear ratio | $N_{\text{gen}} = 120f/P$; speed ratio $= N_{\text{eng}}/N_{\text{gen}}$ | rpm |
| Mass balance | $\dot m_a + \dot m_f = \dot m_g$ | kg/s |
| Cooling loss | $\dot m_w c_w(t_2 - t_1)$ | kW |
| Exhaust loss | $\dot m_g c_{pg}(t_g - t_a)$ | kW |
| Closed cooling | $\dot m_{wj}\Delta T_{wj} = \dot m_w\Delta T_w$ | |
| Waste heat boiler | $\dot m_s(h_s - h_f) = \dot m_g c_{pg}\Delta t_g$ | kW |
| Altitude | $B = 29.92 - h/1000$; $T = 520 - 3.6h/1000$; $P = P_s(B/29.92)\sqrt{520/T}$ | in Hg, °R |
| Engine constants | $FP$, $\dot m_f$, $V_a$ constant; $IP \propto \rho = P/(RT)$ | |

Constants: 1 hp = 0.746 kW; 1 kgf/cm² = 98.0665 kPa; 1 kg on a brake arm = 0.00981 kN.

> [!tip] Quick fact (friction power and brake torque)
> Friction power from the efficiency: $FP = BP\left(\dfrac{1}{e_m} - 1\right)$; 300 kW at $e_m = 0.86$ gives 48.8 kW, or 65.5 hp *(ALCO No. 10)*. Dynamometer torque from kg-force: $T\ (\text{kN·m}) = 0.00981 \times (\text{kgf})\times(\text{arm in m})$ *(ALCO Nos. 34, 43, 50)*.

---

## Appendix B. Board traps

1. **Four-stroke: $N/2$; two-stroke: $N$** in the displacement; double-acting: multiply by 2.
2. **Bore first, then stroke** in "D × L".
3. **IP > BP > EP;** $FP = IP - BP$; generator losses $= BP - EP$.
4. **Thermal efficiency divides by the fuel energy; engine efficiency divides the thermal efficiency by the ideal cycle efficiency.**
5. **Heat rate = 3600/efficiency** at the same level; a heat rate below 3600 kJ/kWh is impossible.
6. **The exciter driven by the engine adds to the brake power** (Worked Example 2).
7. **A hydrometer reading at $t$ must be corrected to 15.6 °C** before the API gravity is computed (Worked Example 1).
8. **Use the HHV** for the heat supplied unless the problem says otherwise.
9. **Morse test: the friction power is the same with a cylinder cut out;** the drop in brake power is the indicated power of that cylinder.
10. **At altitude, friction power and fuel mass stay constant and IP varies with density;** brake power falls faster than density.
11. **Pressure falls about 1 in Hg and temperature about 3.6 °F per 1000 ft.**
12. **Typical diesel heat balance: 34 % brake, 30 % cooling, 26 % exhaust, 10 % other.**
13. **Synchronous speed $N = 120f/P$;** 60 Hz in the Philippines.
14. **Pressure effect alone means $B/29.92$ and nothing else.** ALCO No. 25 asks for it and keys a temperature-only answer (Worked Example 20).
15. **The choices in ALCO No. 9 carry mixed units** (m³/s and kg/s) for a displacement question; the worked value, 2.262 m³/s, represents swept piston volume per second rather than mass air flow.
16. **ALCO No. 6 prints 173.52 kW in both choice A and choice B;** the worked value is right (173.5 kW).
17. **A gallon in ALCO is the US gallon of 3.785 L.** An imperial gallon (4.546 L) would change Nos. 20, 35, 39, 41 and 49.
18. **Friction power stays constant** across load and altitude items (Nos. 8 and 36), so $BP_2 = IP_2 - FP$ and not $e_m IP_2$.
19. **Jacket-water loss is a fraction of the heat supplied,** not of the brake power (Nos. 15 and 35).
20. **A waste heat boiler recovers a fraction of the exhaust loss,** not of the fuel energy (Nos. 23, 38).

---

## Appendix C. Source index

**Agulan, Lesson 4.0 Diesel Power Plant (31 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 to 2 | Title; final topics | Not used (title and course outline) |
| 3 | Learning objectives | Overview |
| 4 to 5 | Diesel power plant; energy conversions | §1 |
| 6 | Working principle | §2; footnote air-spray |
| 7 | Strokes of the diesel cycle | §2.1 |
| 8 | P-V and T-s diagrams of the Diesel cycle | §2; analysis in [[Gas Power Cycles]] |
| 9 | Compression ignition engine (figure) | §2 (figure 9.8-02) |
| 10 | Working of the four-stroke engine (figure) | §2.1 (figure 9.8-03); footnote si-figures |
| 11 | Working of the two-stroke engine (figure) | §2.2 (figure 9.8-04); footnote si-figures |
| 12 | Two stroke versus four stroke (photograph) | §2.2 (comparison table); photograph not used |
| 13 | Layout of the diesel power plant | §4 (figure 9.8-01); footnote layout-condenser |
| 14 to 15 | Main components; the diesel engine | §2, §4; footnote two-stroke-favored |
| 16 | Diesel engine (photograph) | §3 (figure 9.8-05) |
| 17 | Starting system | §4.6 |
| 18 to 19 | Fuel supply system (text and figure) | §4.1 (figure 9.8-06) |
| 20 to 21 | Air intake system (text and figure) | §4.2 (figure 9.8-07) |
| 22 | Exhaust system | §4.3 |
| 23 | Cooling system | §4.4 |
| 24 | Lubrication system | §4.5 |
| 25 | Generator | §4.8 (figure 9.8-09) |
| 26 | Applications | §1 |
| 27 | Marine diesel engine (figure) | §3 (figure 9.8-08) |
| 28 to 29 | Advantages and disadvantages | §6; footnotes capacity-50, overload-25 |
| 30 | Sample problems (title) | Not used; the problems are those of the handout |
| 31 | Closing slide | Not used |

**Agulan, Lesson 4.0 Problem Solving handout (10 pages)**

| Page | Content | Placed in |
|---|---|---|
| 1 | Objectives; introduction; basic and working principle | §1, §2 |
| 2 | Typical layout; strokes of the diesel cycle | §2.1, §4 |
| 3 | Major components; advantages and disadvantages | §4, §6 |
| 4 | Applications; performance: energy chargeable; heating value formulas | §1, §7.1; footnote ps-fuel |
| 5 | Net calorific value; air-fuel ratio; displacement; piston speed; IMEP; IP; BP | §7.1 to §7.5 |
| 6 | Friction power; mechanical, generator and thermal efficiencies; volumetric efficiency; specific fuel consumption | §7.6 to §7.9; footnote ve-formula |
| 7 | Heat rates; generator speed; mass balance; cooling loss; typical heat balance | §7.9, §7.10, §8.1; footnote hb-labels |
| 8 | Engine at higher elevation; correction factors | §9; footnote alt-temp |
| 9 | Heat recovery steam generator; sample problems 1 to 6 | §8.3; Worked Examples 1 to 4, 13, 14; footnotes ps1-old, ps4-data, ps5-old |
| 10 | Sample problems 6 (continued) to 10 | Worked Examples 14, 11, 12, 5, 6 |

**Capote & Mandawe, Chapter 4 (pp. 303 to 324)**

| Pages | Content | Placed in |
|---|---|---|
| 303 | Rudolf Diesel; the diesel engine as prime mover; schematic; design elements; advantages | §1, §6 (figure 9.8-10); footnote capote-cheaper |
| 304 to 305 | Heat supplied; air-fuel ratio; piston displacement | §7.1 to §7.3; footnote vd-typo |
| 306 to 307 | Piston speed; indicated power; IMEP from the card; crankcase scavenging | §2.2, §7.3, §7.4 |
| 308 to 309 | Brake power; rope brake; BMEP | §7.5 |
| 310 | Friction power; Morse test | §7.6; Worked Example 7; footnote morse |
| 311 to 314 | Mechanical, generator and thermal efficiencies | §7.7; Worked Example 8; footnote ith-3500 |
| 314 to 316 | Engine efficiencies | §7.7; Worked Example 9; footnote ebe |
| 316 to 317 | Volumetric efficiency | §7.8 |
| 317 to 320 | Specific fuel consumption; heat rates | §7.9; footnote hr-samples |
| 320 to 321 | Generator speed; energy stream; heat balance table | §7.10, §8.1; footnote hb-table |
| 322 | Typical heat balance; closed cooling system; waste heat recovery boiler | §8.1 to §8.3 (figures 9.8-11, 9.8-12) |
| 323 to 324 | Waste heat boiler balance and efficiency; engine at high altitude | §8.3, §9; footnote alt-temp |

**Mallare, 04 Diesel Power Plant Performance Analysis Problems:** the ten handout problems (Worked Examples 1 to 6 and 11 to 14); its bonus problem on the ideal Diesel cycle with variable specific heats belongs with [[Gas Power Cycles]].

**Superseded Variable Load and Diesel 1-Day Reading Pack (afternoon):** problems 7 to 10 carried over; problems 1 and 5 corrected; problems 2, 3, 4 and 6 worked in full.

**ALCO PIPE problem-and-solution book, Diesel Power Plant (printed pp. 158 to 187)**

| Printed pages | ALCO items | Placed in |
|---|---|---|
| 158 to 176 | Diesel Power Plant Nos. 1 to 35 (selections: Nos. 1, 8, 10, 14, 20, 24 to 25, 29, 34 to 35) | §7.1, §7.4, §7.7, Appendix A Quick facts; §8.2 Worked Example 18 (No. 35); §9 Worked Example 20 (Nos. 24 to 25); No. 8 matches Worked Example 13 |
| 175 to 183 | Nos. 36 to 47 | §7.11 Worked Examples 16 and 17 (Nos. 39, 41), Worked Example 15 (No. 44); §8.2 Worked Example 18 (No. 45); §8.3 Worked Example 19 (No. 38); Nos. 36, 37, 46, 47 match Worked Examples 14, 12, 7, 11 |
| 184 to 187 | Nos. 48 to 51 | §7.1 Quick fact (No. 48); §7.11 note and footnote d49 (No. 49); Appendix A Quick fact (No. 50) |

**Additional reviewer sources integrated in retrofit**

| Source | Pages | Content | Placed in |
|---|---|---|---|
| Labra, *Power Plant Engineering* | 27 to 31 | Heat-rate shortcuts, plant capacity range, Diesel vs. Otto heat balance, instrumentation & terminology, supercharging, cylinder specs | §1, §2, §3, §4, §5, §7.9, §8.1 (Figure 9.8-17) |
| AERC Day 15 Handout | 1 to 4 | Double-acting displacement with piston rod deduction, performance summary, altitude relations | §7.3, Appendix A |
| PIPE Reviewer Lesson Day 8 | 11 to 25 | General layout, performance formulas, speed-reduction gear ratio example (p. 24), motoring friction test example (p. 25) | §7.11 (Worked Examples 21 to 22), footnote day8-gear |
| *PIPE Reviewer - Summarized* | 23 | SI/English heat-rate shortcuts, SG temperature correction, power cascade | §7.9, Appendix A |

**Figures in `Images/` (all `.webp`)**

- Existing source figures converted to `.webp`: `9.8-01-diesel-plant-layout.webp` through `9.8-15-pressure-crank-angle-ignition-delay.webp`.
- Added retrofit figures: `9.8-16-diesel-vs-steam-comparison.webp` (§6 plant comparison) and `9.8-17-heat-balance-comparison.webp` (§8.1 Diesel vs. Otto heat balance).

---

[^air-spray]: Slide 6 reads "This high-temperature compressed air used in the form of very fine spray is injected at a controlled rate." It is the fuel that is injected as a very fine spray into the hot compressed air; the air is drawn in and compressed by the piston.

[^si-figures]: The figures of slides 10 and 11 are taken from a description of spark-ignition (gasoline) engines: their texts speak of an air-fuel mixture drawn from the carburetor, ignited by a spark plug, and, in the two-stroke engine, compressed in the crankcase. In a diesel engine only air is drawn in and compressed, the fuel is injected near top dead centre and ignites by the heat of compression, and large two-stroke diesel engines are scavenged by a blower or turbocharger. The piston and valve motions shown are the same.

[^two-stroke-favored]: Slide 15 states that "the two-stroke engine is more favored for diesel power plants." Most diesel generating plants use medium- and high-speed four-stroke engines; two-stroke engines are used mainly as the large, slow-speed engines of ships and of some large stationary plants.

[^layout-condenser]: The layout labels the heat exchanger of the cooling circuit "Condenser." No steam is condensed in it: it is the jacket-water heat exchanger (cooler), in which the engine cooling water gives up its heat to the water from the cooling tower (Section 8.2).

[^capacity-50]: The slide and handout give the limit as "about 50 MW." That figure is the traditional one for a single plant. Individual engines are limited to a few tens of megawatts, but plants of more than 100 MW are now built from many engines in parallel.

[^capote-cheaper]: Capote & Mandawe (p. 303) list as the first advantage of the diesel engine that "the cost of diesel fuel is cheaper than other fuels." That holds only against the lighter fuels (gasoline, kerosene). Against coal, the fuel of the large steam plants, diesel fuel is much more expensive per unit of energy, as the lesson's second disadvantage states.

[^overload-25]: The slide adds that "steam turbines can work under 25 % of overload continuously." Steam turbines are designed with only a small margin above their rating, a few percent at valves wide open; continuous operation at 25 % overload is not normal practice. The point that holds is the first part: diesel generating sets are rated for a limited overload, commonly 10 % for one hour in every twelve, and not for continuous overload.

[^ps-fuel]: The handout (p. 4) prints the Bureau of Standards formula with a plus sign, $Q_h = 51{,}716 + 8793.8(SG)^2$, and the temperature coefficient as 0.0007. The sign is minus, and the coefficient 0.00072 per °C; see [[Fuels and Their Properties]], footnotes on those formulas.

[^vd-typo]: Capote & Mandawe's substitution line (p. 305) writes the stroke twice, $\left(\pi(0.35)^2(0.45)/4\right)(0.45)$; the printed answer, 3.46 m³/s, uses it once, as shown here.

[^morse]: Capote & Mandawe (p. 310) write the Morse test relations as $P_{\text{ind}} = P_b - P_f$; the indicated power is the brake power plus the friction power, $IP = BP + FP$, and the result $IP_{(1)} = BP_{(6)} - BP_{(5)}$ follows from that. The problem statement gives the speed as 200 rpm while the solution uses 2000 rpm; the answer, 38.33 kW, is for 2000 rpm, which is used here. The statement also gives a heating value "of 54,120 kJ/kg of air at 15.6 °C", which is not used in the solution; a diesel fuel has a heating value of about 42,000 to 46,000 kJ/kg of fuel.

[^ith-3500]: Capote & Mandawe's sample on the indicated thermal efficiency (pp. 312 to 313) divides the 3.5 MW plant output by the heat supplied and obtains 57.14 %. That ratio is the combined thermal efficiency, not the indicated one; the indicated power would be $3500/(0.90 \times 0.92) = 4227\ \text{kW}$, an indicated thermal efficiency of 69.0 %. Both values are far above what any diesel plant attains (about 40 to 45 % combined), so the fuel quantity of 3500 gallons per day is evidently misprinted; about 5000 gallons would correspond to a realistic 40 % combined efficiency.

[^hr-samples]: Two of Capote & Mandawe's heat-rate samples have impossible data. The indicated heat rate sample (p. 319) obtains 1209 kJ/kWh from a heat supply of 50 kW and an indicated power of 148.9 kW; a heat rate below 3600 kJ/kWh means an efficiency above 100 %, so the heat supplied is misprinted (about 500 kW would give 12,090 kJ/kWh, an indicated thermal efficiency of 29.8 %). The combined heat rate sample (p. 320) obtains 4320 kJ/kWh, a combined efficiency of 83 %, which no engine-generator reaches. The arithmetic of both is correct.

[^ebe]: Capote & Mandawe (p. 316) print the answer as 57.77 %; $0.30/0.5195 = 57.75\ \%$.

[^ve-formula]: The handout (p. 6) also gives $e_v = 1 + c - (V_1/V_2)$, with $c$ the clearance and $V_1/V_2$ the compression ratio. That expression is incomplete and does not apply to an engine: it is a garbled form of the volumetric efficiency of a reciprocating compressor, $e_v = 1 + c - c\,(P_2/P_1)^{1/n}$, in which the clearance gas re-expands before new gas can enter. With $c$ the clearance fraction, $1 + c - c\,r_k$ is exactly zero for an engine, since $r_k = (1 + c)/c$. The engine volumetric efficiency is the ratio of the air volume actually drawn in to the displacement, as defined above.

[^hb-table]: Capote & Mandawe's table (p. 321) heads the columns "Heat loss (kJ/hr)", "Heat input (kJ/kg)" and "(%) Cooling loss". The heat input $\dot m_f Q_h$ is a rate (kJ/h or kW), not kJ/kg, and the last column is the percentage of the heat supplied for every item, not the cooling loss only. The table here states each item in kW.

[^hb-labels]: The heat balance diagram of the handout (p. 7) labels the exhaust loss 30 % and shows a "heat added (10 %)", while the table beneath it gives the exhaust loss as 26 %. The table, which agrees with Capote & Mandawe (p. 322) and adds to 100 %, is the correct statement.

[^alt-temp]: The handout (p. 8) and Capote & Mandawe (p. 323) print the temperature factor as $\sqrt{T/520}$ (or $\sqrt{T/288.6}$), with $T$ the actual temperature. Since $T$ is lower at altitude, that form reduces the power further for the colder air, although colder air is denser and carries more oxygen per stroke; the handout's own engine constants (IP proportional to the air density $P/RT$) show the opposite direction. The standard correction of engine power (the SAE and DIN correction factors) corrects an observed power to standard conditions by $(29.92/B)\sqrt{T/520}$; inverted, to go from standard to site conditions, it is $(B/29.92)\sqrt{520/T}$, the form used here. Answers keyed to the printed form are a few percent lower (Worked Example 12).

[^ps1-old]: The superseded 1-Day reading pack took 0.905 as the specific gravity at 15.6 °C and obtained 30.23 %. The problem states that the hydrometer, calibrated for 15.6 °C, read 0.905 in fuel at 23.9 °C, so the reading must first be corrected to 15.6 °C, which gives 30.31 %.

[^ps4-data]: The handout does not give the number of cylinders, whether the engine is two- or four-stroke, or the generator efficiency, all of which the BMEP depends on. The solution neglects the generator losses and gives the BMEP as a function of the number of cylinders for each cycle, with a four-cylinder four-stroke engine as an illustration; a problem in the examination would state these data.

[^ps5-old]: The superseded 1-Day reading pack gave 465 kW as the main answer, by scaling the brake power with the density ratio, and 459 kW as an alternative. The handout's engine constants (friction power constant, indicated power proportional to density) are the basis of the problem, and the mechanical efficiency is given for that purpose, so 459.1 kW is the answer.

[^d49]: With the stated 95 % the indicated power is $3000/(0.90 \times 0.95) = 3509$ kW and $e_{ti} = 53.7\ \%$, which is not among the choices (55, 60, 65, 70 %). The keyed 60 % (choice B) needs a mechanical efficiency of 85 %. If this appears on the board, the choices decide; the reasoning is the printed one.

[^d25]: Section 9 explains why the handout form $\sqrt{T/520}$ is the inverse of the standard correction $\sqrt{520/T}$. The key's No. 25 goes further: it drops the pressure factor altogether, so its 982.8 kW is a number that no form of the correction gives. Choice B, 823 kW, is the nearest to the handout form (821.2 kW); the pressure-alone value 835.5 kW is the correct answer to the question as written.

[^day8-gear]: PIPE Reviewer Lesson Day 8 (p. 24) prints the answer as 2.6; computing $N_{\text{eng}} = 500/[2\pi(2)] \times 60 = 2387.3\ \text{rpm}$ and dividing by $N_{\text{gen}} = 120(60)/8 = 900\ \text{rpm}$ gives 2.65.
