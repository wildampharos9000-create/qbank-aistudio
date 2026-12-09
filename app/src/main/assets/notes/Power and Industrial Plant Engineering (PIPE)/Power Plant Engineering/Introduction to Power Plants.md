---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Introduction to power plants"
subtopic:
  - Forms and sources of energy
  - Classification of power plants
  - Conventional power plants
  - Nonconventional (renewable) power plants
concepts:
  - Power plant
  - Prime mover
  - Forms of energy
  - Renewable vs non-renewable
  - Conventional vs non-conventional
  - Hydroelectric power
  - Nuclear fission
  - Solar PV and CSP
  - Wind power and the Betz limit
  - Tidal barrage energy
  - OTEC
  - Biomass
  - Geothermal plant types
  - Combined cycle
sources:
  - "Agulan, Lesson 1.0 Introduction to Power Plant (31 slides): slides 1-20"
  - "Agulan, Lesson 1.0 Problem Solving handout (12 pp.): pp. 1-2"
  - "Mallare, 01_Introduction to Power Plant Engineering v1.3: slides 1-24 (carried over from the superseded 5-Day pack, Appendix B)"
status: unread
board-subject: PIPE
tags:
  - Nonconventional-and-nuclear-energy
  - Hydroelectric-power-plants
  - Plant-load-capacity-and-economics
semester: 4th Year - 1st Semester
needs:
  - "[[Vapor and Combined Power Cycles]]"
  - "[[Gas Power Cycles]]"
---

# Introduction to Power Plants

> [!abstract] Overview
> - **Power plants and prime movers:** the energy-conversion chain from a primary energy source to electricity, and why the **prime mover** names the plant.
> - **Forms of energy:** nuclear, thermal, chemical, radiant, mechanical (kinetic and potential), and electrical energy, mapped to the plant equipment that converts each form.
> - **Sources of energy:** renewable versus non-renewable replenishment, separated from conventional versus non-conventional technology maturity.
> - **Classification of power plants:** five conventional types (steam, hydroelectric, diesel, gas turbine, nuclear) and six non-conventional types (solar, wind, tidal and wave, OTEC, biomass, geothermal), plus the combined cycle.
> - **Board-level calculations:** overall chain efficiency, hydraulic power $P=\rho g Q H\eta$, combined-cycle efficiency $\eta_{CC}=\eta_G+\eta_S-\eta_G\eta_S$, solar PV output $P=GA\eta_{PV}$, wind power $P=\tfrac12\rho A V^3 C_p$ and the Betz limit, tidal barrage energy $E=\tfrac12\rho g A h^2$, and the OTEC Carnot ceiling.
> - **Plant comparison and load duty:** capital cost, fuel cost, start-up time, efficiency range, and dispatch role (base, intermediate, peak, or variable).

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 1.0 Introduction to Power Plant* (NEUST ME 414, 31 slides) and its *Problem Solving* handout; Engr. Darren Efren D.C. Mallare, *01 Introduction to Power Plant Engineering v1.3*, slides 1 to 24. Slides 21 to 26 of the Agulan deck (thermodynamics review) were filed into [[Properties of Pure Compressible Substances]], slide 27 (laws of thermodynamics) into the Thermodynamics 1 notes for each law, and slides 28 to 31 (vapor power cycles) into [[Vapor and Combined Power Cycles]].

**How to read this pack.** Sections 1 to 3 establish the core vocabulary and classification axes tested on the board. Section 4 introduces the physical layout of every plant type before giving its textbook definition and governing equations. Section 5 compares the plant types side by side by cost, efficiency, and load duty. The worked examples in Sections 1 and 4 are board-type calculations built on those governing relations, since the introductory slides contain no worked problems.

**Assumed background.** Ideal and actual Rankine and combined-cycle notation ($\eta_{\text{th}}$, $\eta_G$, $\eta_S$) from [[Vapor and Combined Power Cycles]]; air-standard Diesel and Brayton cycle notation from [[Gas Power Cycles]]; control-volume energy balances from [[First Law for Open Systems (Control Volumes)]]; and the Carnot efficiency $\eta_C = 1 - T_L/T_H$ with absolute temperatures from [[The Second Law of Thermodynamics]].

## 1. Power plants and prime movers

Walk onto the turbine floor of any generating station and the layout reduces to two heavy machines bolted end-to-end on a single steel shaft. One machine takes a raw physical input (high-pressure steam, falling water, hot combustion gas, or moving air) and forces the shaft to spin. The other machine is a wound copper-and-iron alternator whose spinning rotor induces alternating current in the surrounding stator coils and feeds it to a step-up transformer. If the spinning shaft stops or the coupling shears, the alternator goes dead immediately because it creates no energy of its own; it only converts shaft work into electrical power.

> [!info] Power plant
> A **power plant** is a machine or assembly of equipment that generates and delivers a flow of mechanical or electrical energy.
>
> In an electric generating station, the main electrical equipment is the **generator**; electricity is produced when a **prime mover** turns the generator. The **type of prime mover determines the type of power plant**: a steam turbine makes a steam plant, a diesel engine makes a diesel plant, and a hydraulic turbine makes a hydroelectric plant.
> *(Agulan L1.0, slide 4)*

> [!info] Prime mover
> A **prime mover** is the machine that converts a natural or primary energy source (heat from fuel, the head of water, or the kinetic energy of wind) into rotating shaft work.
>
> Steam turbines, steam engines, gas turbines, diesel and gas engines, hydraulic turbines, and wind rotors are all prime movers. The generator is *not* a prime mover; it converts shaft work supplied by the prime mover into electrical energy.
>
> Example: In a diesel power plant the diesel engine is the prime mover and the alternator coupled to its crankshaft is the generator.

![[9.1-13-power-plant-input-output.webp|720]]
*A power plant: the prime mover converts a primary energy source into shaft work and turns the generator, which delivers electrical energy. Drawn from the definitions of Agulan L1.0, slide 4.*

> [!tip] Quick fact
> The **generator is not the prime mover**. The prime mover names the plant: steam turbine for a steam plant, diesel engine for a diesel plant, hydraulic turbine for a hydroelectric plant.

Electric power matters beyond the plant fence. A country's industrial development is commonly measured by its generating capacity and power demand, and the standard of living correlates closely with electricity consumption per person *(Agulan L1.0, slide 4)*.

### 1.1 The energy-conversion chain

In every thermal power plant, energy passes through four physical boundaries in series: the furnace or reactor core, the steam generator or heat exchanger, the prime mover, and the electrical generator. At every boundary, some energy escapes as unburned fuel, stack exhaust heat, condenser cooling-water rejection, bearing friction, or copper winding losses. Only the first link changes from one thermal plant to the next.

| Stage | Energy form | Device where the conversion happens |
|---|---|---|
| 1 | Chemical (fuel) or nuclear (fission) | Furnace, combustion chamber, or reactor core |
| 2 | Thermal (hot gas or steam) | Boiler, steam generator, or HRSG |
| 3 | Mechanical (shaft work) | Prime mover (turbine or engine) |
| 4 | Electrical | Generator (alternator) |

Hydroelectric, wind, and tidal plants skip stages 1 and 2 because the prime mover takes mechanical energy directly from moving water or air. Photovoltaic plants skip stages 1 to 3 because radiant energy becomes electrical energy directly inside a semiconductor wafer with no moving parts.

Because the losses act in series, **each stage multiplies the output of the previous stage by its own efficiency**. The overall plant efficiency is the product of all stage efficiencies:

$$\eta_{\text{overall}} = \eta_{\text{combustion}}\,\eta_{\text{boiler}}\,\eta_{\text{cycle}}\,\eta_{\text{mechanical}}\,\eta_{\text{generator}}$$

This product explains why a coal-fired station delivers only about one-third of the fuel's heating value as electricity (even when individual components exceed 85 %, the thermodynamic cycle efficiency $\eta_{\text{cycle}}$ sits near 38 to 45 % because of Second Law heat rejection in the condenser). A hydroelectric plant avoids the thermodynamic cycle altogether, so its chain has only hydraulic, mechanical, and generator efficiencies and reaches 85 to 90 % water-to-wire.

> [!tip] Quick fact
> Overall efficiency is the **product** of the stage efficiencies along the chain. A fuel-fired plant delivers roughly one-third of its fuel heating value as electricity; a hydroelectric plant converts 85 to 90 % of the water's available energy.

> [!example] Worked Example 1. Overall thermal plant efficiency chain (Board-type example)
> A coal-fired steam power plant has a combustion efficiency of 96 %, a boiler heat-transfer efficiency of 88 %, a thermal cycle efficiency of 42 %, a turbine mechanical efficiency of 98 %, and a generator efficiency of 97 %. Find the overall plant efficiency.
>
> **Basis.** Steady-state series energy-conversion chain; each efficiency is expressed as a decimal fraction.
>
> **Overall efficiency**
> $\eta_{\text{overall}} = \eta_{\text{combustion}}\,\eta_{\text{boiler}}\,\eta_{\text{cycle}}\,\eta_{\text{mechanical}}\,\eta_{\text{generator}}$
> $\eta_{\text{overall}} = (0.96)(0.88)(0.42)(0.98)(0.97)$
> $\eta_{\text{overall}} = 0.3373$
>
> > [!success] Answer
> > $\boxed{\eta_{\text{overall}} = 33.7\ \%}$

## 2. Forms of energy

Before sizing a boiler, turbine, or solar array, an engineer tracks which physical form energy takes at each station boundary. In a real plant, energy enters stored in atomic nuclei, chemical bonds, sunlight, or elevated water; it crosses heat-exchanger walls as thermal energy, turns heavy steel shafts as mechanical energy, and leaves the switchyard as electrical energy. The lecture deck classifies energy into six forms, shown together with their plant conversion paths below.

![[9.1-14-energy-conversion-chain.webp|720]]
*The six forms of energy and the three conversion paths used in power plants: full four-stage thermal conversion, direct mechanical conversion, and direct photovoltaic conversion. Drawn from Agulan L1.0, slides 4 to 6.*

> [!info] Nuclear energy
> **Nuclear energy** is the energy released by changes in atomic nuclei. It is released as **heat by fission** of heavy nuclei, and that heat is then converted to work by a heat engine, in practice a steam turbine on the Rankine cycle.[^nuc-heat]
>
> Two nuclear processes exist. In **fission**, heavy nuclei such as uranium-235 or plutonium-239 split and release heat. In **fusion**, light nuclei combine and release energy. **All commercial nuclear power plants use fission**, because no fusion device has yet delivered net electrical output to a grid.[^fusion] Nuclear power is one of the largest sources of low-carbon electricity worldwide.[^nuc-largest]
> *(Agulan L1.0, slide 5)*

> [!tip] Quick fact
> All commercial nuclear reactors use **fission**, never fusion. The reactor heat drives a conventional steam turbine on the Rankine cycle.

> [!info] Thermal energy
> **Thermal energy** is the energy associated with the **random microscopic motion** of atoms and molecules: it comprises the kinetic and potential energy of that motion.
>
> In thermodynamic language this is the sensible and latent part of **internal energy** $U$. It becomes **heat** only while crossing a system boundary because of a temperature difference ([[Energy, Work, Heat, and the First Law for Closed Systems]]).
> *(Agulan L1.0, slide 5)*

> [!info] Chemical energy
> **Chemical energy** is energy stored in the bonds of molecules and released by an exothermic chemical reaction. In a power plant the reaction of interest is **combustion**, which oxidizes the fuel's carbon, hydrogen, and sulfur.[^chem]
>
> Example: The heating value of bituminous coal (roughly 25 to 30 MJ/kg) is its chemical energy per unit mass, measured by burning a sample in a bomb calorimeter ([[Fuels and Their Properties]]).
> *(Agulan L1.0, slide 5)*

> [!info] Radiant energy
> **Radiant energy** is electromagnetic energy spanning wavelengths from radio waves thousands of meters long to gamma rays as short as $10^{-12}\ \text{m}$. Radiant energy is converted to chemical energy by **photosynthesis** (the origin of biomass and fossil fuels) and directly to electrical energy by **photovoltaic** cells.
> *(Agulan L1.0, slide 6)*

> [!info] Mechanical energy
> **Mechanical energy** is the sum of **kinetic energy** and **potential energy**.
>
> **Potential energy** exists whenever an object with mass holds a position within a force field; for gravity, $PE = mgz$.
> **Kinetic energy** is the energy of motion, $KE = \tfrac12 mV^2$, independent of direction.
>
> Example: A hydroelectric plant converts the potential energy of water at reservoir level into kinetic energy inside the penstock and nozzle, then into shaft work at the turbine runner.
> *(Agulan L1.0, slide 6)*

> [!tip] Quick fact
> Mechanical energy equals kinetic plus potential energy: $KE = \tfrac12 mV^2$ and $PE = mgz$.

> [!info] Electrical energy
> **Electrical energy** is the energy carried by electric charge moving through a potential difference. For a steady circuit, $E = VIt$ (joules); electrical power is $P = VI$ (watts) for direct current or $P = \sqrt{3}\,V_L I_L \cos\phi$ for a balanced three-phase AC load.[^elec]
> *(Agulan L1.0, slide 6)*

> [!tip] Quick fact
> Balanced three-phase AC power is $P = \sqrt{3}\,V_L I_L \cos\phi$ (watts), where $V_L$ and $I_L$ are line voltage and line current and $\cos\phi$ is the power factor.

## 3. Sources of energy

Power plant fuels and natural resources are sorted along two independent physical and engineering axes. The first axis asks a physical replenishment question: does nature replace the resource on a human timescale? The second axis asks an engineering maturity question: have utilities built and operated large stations on this resource for generations? Mixing the two axes causes one of the most frequent board-exam mistakes, because large hydroelectric power sits in the overlap where a resource is both mature and continuously replenished.

![[9.1-15-energy-sources-matrix.webp|680]]
*Two-axis classification of energy sources separating replenishment (renewable vs. non-renewable) from technology maturity (conventional vs. non-conventional). Drawn from Agulan L1.0, slides 7, 8, and 14; Mallare Deck 1, slide 12.*

> [!info] Renewable energy
> **Renewable energy** is continuously produced in nature and will not be exhausted on a human timescale: solar, wind, geothermal, tidal, biomass, and **hydraulic (hydro) energy**.
> *(Agulan L1.0, slide 7)*

> [!info] Non-renewable energy
> **Non-renewable energy** comes from finite stocks in the earth's crust that are eventually exhausted: solid, liquid, and gaseous **fossil fuels**, plus **nuclear fuels** (uranium and thorium).[^hydro-renew]
> *(Agulan L1.0, slide 7)*

> [!info] Conventional and non-conventional sources
> **Conventional sources** are resources that utilities have operated at grid scale for decades with mature technology: coal, oil, natural gas, large hydro, and nuclear fission.
>
> **Non-conventional sources** are newer or less widely deployed resources: solar, wind, tidal and wave, ocean thermal, biomass, and geothermal.
>
> This axis measures **maturity of deployment**, not replenishment. Large hydro is **conventional and renewable**; nuclear fission is **conventional and non-renewable**.
> *(Agulan L1.0, slides 8 and 14; Mallare Deck 1, slide 12)*

> [!tip] Quick fact
> Renewable does not mean non-conventional. **Large hydro is conventional and renewable**; **nuclear fission is conventional and non-renewable**.

| Source | Renewable? | Conventional? |
|---|---|---|
| Coal, oil, natural gas | No | Yes |
| Nuclear (fission) | No | Yes |
| Large hydro | **Yes** | **Yes** |
| Solar, wind | Yes | No |
| Tidal, wave, OTEC | Yes | No |
| Biomass | Yes (if regrown) | No |
| Geothermal | Yes (if the reservoir is managed) | No |

## 4. Classification of power plants

Every commercial generating station fits into one of two broad groups based on conventional versus non-conventional status *(Agulan L1.0, slides 8 and 14; Mallare Deck 1, slide 12)*:

1. **Conventional plants:** steam, hydroelectric, diesel, gas turbine, and nuclear.
2. **Non-conventional (renewable) plants:** solar, wind, tidal and wave, ocean thermal energy conversion (OTEC), biomass, and geothermal.

The Mallare deck also lists the **combined cycle power plant** alongside the conventional thermal plants and places hydroelectric under renewables. Both groupings remain consistent once the two axes of Section 3 are kept separate.

| Plant | Energy source | Prime mover | Thermodynamic cycle | Usual duty | Detailed pack |
|---|---|---|---|---|---|
| Steam (thermal) | Coal, oil, gas, biomass | Steam turbine | Rankine | Base | [[Steam Power Plant Layout, Circuits and Components]], [[Vapor and Combined Power Cycles]] |
| Hydroelectric | Head of water | Hydraulic turbine | None (mechanical) | Base or peak | [[Hydroelectric Power Plants]] |
| Diesel | Diesel oil, bunker oil | Diesel engine | Diesel (air-standard) | Peak, standby, isolated grids | [[Diesel Power Plants]] |
| Gas turbine | Natural gas, distillate | Gas turbine | Brayton | Peak | [[Gas Turbine Power Plants]] |
| Combined cycle | Natural gas | Gas turbine + steam turbine | Brayton topping + Rankine bottoming | Base and intermediate | [[Combined Cycle Power Plants]] |
| Nuclear | Uranium fission | Steam turbine | Rankine | Base | [[Non-conventional and Nuclear Power Plants]] |
| Solar PV | Sunlight | None | None | Variable | [[Non-conventional and Nuclear Power Plants]] |
| Solar thermal (CSP) | Concentrated sunlight | Steam turbine | Rankine | Variable (base with storage) | [[Non-conventional and Nuclear Power Plants]] |
| Wind | Wind | Wind rotor | None (mechanical) | Variable | [[Non-conventional and Nuclear Power Plants]] |
| Tidal and wave | Tides, waves | Low-head water turbine | None | Periodic | [[Non-conventional and Nuclear Power Plants]] |
| OTEC | Ocean temperature gradient | Vapor turbine | Organic (closed) Rankine | Base | [[Non-conventional and Nuclear Power Plants]] |
| Biomass | Wood, bagasse, agricultural waste, biogas | Steam turbine or gas engine | Rankine or Otto/Diesel | Base | [[Non-conventional and Nuclear Power Plants]] |
| Geothermal | Earth heat | Steam turbine | Rankine (flash) or organic Rankine (binary) | Base | [[Geothermal Power Plants]] |

**Structural pattern across plants.** Seven of the plant types in that table run a Rankine cycle at the prime mover: steam, nuclear, CSP, biomass, geothermal, OTEC, and the bottoming half of a combined cycle. Only the heat source changes (and for low-temperature sources such as binary geothermal or OTEC, an organic working fluid replaces water). That shared cycle is why the Rankine analysis from [[Vapor and Combined Power Cycles]] carries so much weight across power plant design *(Mallare Deck 1, slides 12 to 24)*.

### 4.1 Steam power plant

A utility steam power plant is dominated by a multi-story steel boiler house lined with water-filled steel tubes, paired with a separate turbine hall and a large river intake or hyperbolic cooling tower. Fuel burns continuously inside the furnace to boil pressurized feedwater into dry superheated steam, which rushes through multi-stage turbine blades to spin the generator and then condenses back into liquid water inside a vacuum condenser so the feed pump can push it back to the boiler with minimal work. Because the massive boiler walls and thick turbine rotor shafts heat up slowly to avoid thermal shock and cracking, a steam plant takes hours to start from cold and runs best at steady continuous output.

![[9.1-01-steam-power-plant.webp|520]]
*Steam (thermal) power plant showing fuel handling, boiler, steam turbine, generator, condenser, and cooling water circuit. Agulan L1.0, slide 9.*

> [!info] Steam power plant
> A **steam power plant** (thermal power plant) operates on the **Rankine cycle**. It burns fossil fuel (coal, heavy fuel oil, or natural gas) to heat water in a boiler and generate high-pressure, high-temperature **superheated steam**. The steam expands through a **steam turbine** that drives the generator, condenses back to liquid in the **condenser**, and is pumped back to the boiler. It normally carries **base load**.
> *(Agulan L1.0, slide 9; Mallare Deck 1, slide 13)*

> [!tip] Quick fact
> Steam plants run on the **Rankine cycle**, carry **base load**, and achieve typical net efficiencies of **30 to 40 %** (up to about **45 %** in supercritical units).

The four circuits (coal-and-ash, air-and-flue-gas, feedwater-and-steam, cooling-water) and major hardware are covered in [[Steam Power Plant Layout, Circuits and Components]]; its thermodynamic cycle calculations live in [[Vapor and Combined Power Cycles]].

### 4.2 Hydroelectric power plant

A hydroelectric station sits at the foot of a concrete or earthfill dam that holds back a river to create an elevated reservoir. Heavy steel or concrete pipes called **penstocks** carry water down from the intake gate to the powerhouse floor, where the pressurized stream strikes or flows through a steel **hydraulic turbine runner** coupled directly to a vertical or horizontal generator, then exits through the draft tube into the **tailrace** river below. Because no boiler or furnace needs warming, opening the wicket gates brings a hydro unit from standstill to full load in minutes, and the plant's output is limited physically by seasonal rainfall, reservoir level, and friction losses along the penstock.

![[9.1-02-hydroelectric-plant.webp|560]]
*Hydroelectric dam: reservoir, intake, penstock, turbine and generator in the powerhouse, and tailrace to the river. Agulan L1.0, slide 10.*

> [!info] Hydroelectric power plant
> A **hydroelectric power plant** converts the **potential and kinetic energy of water** into shaft work in a hydraulic turbine that drives a generator.
>
> **High-head** plants use **impulse turbines** (the Pelton wheel), which extract momentum from a high-velocity free jet at atmospheric pressure. **Low-to-medium-head** plants use **reaction turbines** (Francis and Kaplan), which remain completely submerged and work on the pressure drop across the runner.
> *(Agulan L1.0, slide 10; Mallare Deck 1, slide 18)*

> [!tip] Quick fact
> High head with low flow uses an **impulse turbine** (Pelton wheel); low to medium head with high flow uses a **reaction turbine** (Francis or Kaplan).

**Translating the physics into power.** Water at the reservoir surface carries potential energy $gz$ per unit mass relative to the tailrace surface. Pipe friction, bends, trash racks, and valves dissipate part of that head as head loss $h_L$; what actually reaches the turbine inlet is the **net head** $H$. Multiplying the weight flow rate $\gamma Q = \rho g Q$ by the net head gives the hydraulic power delivered to the turbine:

$$P_{\text{water}} = \gamma Q H = \rho g Q H$$

Accounting for hydraulic and mechanical losses in the turbine ($\eta_{\text{turbine}}$) and electrical losses in the alternator ($\eta_{\text{generator}}$) yields the net electrical output:

$$P_{\text{elec}} = \rho g Q H\,\eta_{\text{turbine}}\,\eta_{\text{generator}}$$

> [!info] Net head
> **Net head** $H$ is the gross head (vertical elevation difference from reservoir surface to tailwater surface) minus the friction and minor head losses in the intake, penstock, and valves.
>
> Formula: $H = H_{\text{gross}} - h_L$
>
> Units: m (SI), ft (English)

> [!tip] Quick fact
> Always substitute **net head** $H = H_{\text{gross}} - h_L$ into $P = \rho g Q H$, not gross head, unless the problem states that friction losses are negligible.

| Head classification | Approximate range | Turbine usually selected |
|---|---|---|
| Low head | below about 30 m | Kaplan or propeller (reaction, axial flow) |
| Medium head | about 30 to 300 m | Francis (reaction, mixed flow) |
| High head | above about 300 m | Pelton (impulse) |

Exact head boundaries shift by a few tens of meters across textbooks. Board exams test the physical pairing: **high head and low flow call for an impulse turbine; low head and high flow call for a reaction turbine** (full runner design and specific speed are covered in [[Hydraulic Turbines]] and [[Hydroelectric Power Plants]]).

**Pumped storage.** A pumped-storage hydroelectric station uses off-peak surplus power from base-load plants to pump water uphill into an upper reservoir, then releases that water back through the same reversible pump-turbine during peak demand. Because pumping and generating each incur losses, the station is a net energy consumer (round-trip efficiency roughly 70 to 80 %), yet it stays economical by shifting cheap off-peak energy into high-value peak hours. That dispatch role is developed in [[Variable Load Problems]].

The Pantabangan-Masiway complex in Nueva Ecija (132 MW) is the local Central Luzon example: it generates electricity while supplying irrigation water to surrounding rice fields *(Mallare Deck 1, slides 6 to 9)*.

> [!example] Worked Example 2. Hydroelectric electrical output (Board-type example)
> A hydroelectric plant has a net head of 50 m and a discharge of 10 m³/s. The combined turbine-generator efficiency is 85 %. Find the electrical power output.
>
> **Basis.** Fresh water density $\rho = 1000\ \text{kg/m}^3$, $g = 9.81\ \text{m/s}^2$, net head given directly.
>
> **Water power at the turbine**
> $P_{\text{water}} = \rho g Q H$
> $P_{\text{water}} = (1000\ \text{kg/m}^3)(9.81\ \text{m/s}^2)(10\ \text{m}^3/\text{s})(50\ \text{m})$
> $P_{\text{water}} = 4{,}905{,}000\ \text{W} = 4905\ \text{kW}$
>
> **Electrical power output**
> $P_{\text{elec}} = \eta\,P_{\text{water}}$
> $P_{\text{elec}} = (0.85)(4905\ \text{kW})$
> $P_{\text{elec}} = 4169.25\ \text{kW}$
>
> > [!success] Answer
> > $\boxed{P_{\text{elec}} \approx 4.17\ \text{MW}}$

### 4.3 Diesel power plant

A diesel generating station houses one or more heavy multi-cylinder reciprocating engines bolted to deep concrete foundations that absorb piston vibration, flanked by day tanks for fuel oil, air-intake filters, exhaust silencers, jacket-water heat exchangers, lube-oil coolers, and high-pressure starting-air bottles. Inside each cylinder, the piston compresses pure air until its temperature exceeds the autoignition temperature of diesel fuel; injected fuel ignites on contact and drives the crankshaft coupled directly to the alternator. Because a diesel engine requires no boiler warm-up and cranks up on compressed air in minutes, it serves emergency standby, peak shaving, and isolated island grids, though high distillate fuel costs and periodic cylinder overhaul limit its use as a large base-load unit.

![[9.1-03-diesel-power-plant.webp|520]]
*Diesel power plant auxiliaries: fuel supply, air intake, exhaust and silencer, jacket-water cooling with cooling tower, lubrication, and starting air. Agulan L1.0, slide 11.*

> [!info] Diesel power plant
> A **diesel power plant** uses a compression-ignition **diesel engine** as its prime mover on the **Diesel cycle**. Its fast start-up and compact footprint suit it to **peaking**, **emergency standby**, and **isolated off-grid** areas such as Philippine island grids.
> *(Agulan L1.0, slide 11; Mallare Deck 1, slide 14)*

> [!tip] Quick fact
> Diesel plants run on the **Diesel cycle**, have **low capital cost** and **high fuel cost**, reach **35 to 45 %** thermal efficiency, and start in minutes for peaking, standby, or island-grid duty.

Auxiliary systems, fuel consumption rates, and heat balances are treated in [[Diesel Power Plants]]; the air-standard Diesel cycle is derived in [[Gas Power Cycles]].

### 4.4 Gas turbine power plant

An open-cycle gas turbine unit sits inside a compact acoustic enclosure on a concrete pad: an axial air compressor at the front, an annular or can-type combustion chamber in the middle, and a multi-stage gas turbine at the rear, all mounted on a common shaft driving the generator. Ambient air is compressed to high pressure, mixed with natural gas or distillate fuel in the combustor at nearly constant pressure, and expanded through the turbine blades; roughly half to two-thirds of the turbine's gross work is immediately consumed to drive the compressor (a high back-work ratio); only the remaining net shaft work turns the generator. Open-cycle gas turbines can ramp to full load in minutes to catch sudden evening demand spikes, but because hot exhaust gases at 450 to 600 °C leave straight up the stack, their simple-cycle efficiency stays moderate (25 to 40 %) and fuel cost per kilowatt-hour is high.

![[9.1-04-gas-turbine-plant.webp|520]]
*Gas turbine plant arranged with a generator, heat recovery steam generator (HRSG), and steam turbine (a combined-cycle block). Agulan L1.0, slide 12.*

> [!info] Gas turbine power plant
> A **gas turbine power plant** operates on the **Brayton cycle**. Ambient air is compressed, mixed with fuel (typically natural gas) and burned in a combustion chamber at nearly constant pressure, and expanded through the turbine. Part of the turbine work drives the compressor while the remainder turns the generator. Rapid start-up makes open-cycle gas turbines standard **peaking** units.
> *(Agulan L1.0, slide 12; Mallare Deck 1, slide 15)*

> [!tip] Quick fact
> Open-cycle gas turbines run on the **Brayton cycle**, start very rapidly for **peaking** duty, and deliver **25 to 40 %** efficiency because hot exhaust heat is rejected directly to atmosphere.

Full plant performance and modifications (regeneration, intercooling, reheat) live in [[Gas Turbine Power Plants]] and [[Gas Power Cycles]].

### 4.5 Combined cycle power plant

Instead of dumping 500 °C gas-turbine exhaust straight into the sky, a combined cycle power plant ducts that hot exhaust gas into a bank of finned water tubes called a **heat recovery steam generator (HRSG)**. The exhaust boils pressurized water without burning extra fuel, and the resulting steam spins a separate steam turbine coupled to its own generator (or to the same single-shaft train). Coupling a high-temperature Brayton topping cycle with a lower-temperature Rankine bottoming cycle narrows the wasted temperature gap between combustion and ambient air, pushing net plant efficiencies past 55 to 60 % on lower heating value, the highest of any fuel-fired station.

> [!info] Combined cycle power plant (CCPP)
> A **combined cycle power plant** couples two thermodynamic cycles in series. A **gas turbine (Brayton)** is the **topping cycle**, and its hot exhaust feeds a **heat recovery steam generator (HRSG)** that supplies steam to a **steam turbine (Rankine)** which forms the **bottoming cycle**.
> *(Mallare Deck 1, slide 16)*

**Deriving the combined-cycle upper bound.** Let the gas turbine convert a fraction $\eta_G$ of the fuel heat input $Q$ into work. The remaining heat $(1 - \eta_G)Q$ leaves in the exhaust. If all of that rejected heat enters the steam cycle, which converts a fraction $\eta_S$ of it into work, total net work is:

$$W_{\text{total}} = \eta_G Q + \eta_S(1 - \eta_G)Q$$

Dividing both sides by $Q$ gives the combined-cycle thermal efficiency:

$$\eta_{CC} = \eta_G + \eta_S - \eta_G\,\eta_S$$

This relation is an **upper bound**, because exhaust gas in a real HRSG still leaves the stack well above ambient temperature (typically 80 to 120 °C to avoid acid condensation), so less than $(1 - \eta_G)Q$ reaches the steam. Full HRSG pinch-point and multi-pressure analysis is covered in [[Combined Cycle Power Plants]].

> [!tip] Quick fact
> Combined-cycle efficiency is $\eta_{CC} = \eta_G + \eta_S - \eta_G\eta_S$, **not** $\eta_G + \eta_S$: the steam cycle operates only on the heat rejected by the gas turbine.

> [!example] Worked Example 3. Combined-cycle overall efficiency (Board-type example)
> A gas turbine with a thermal efficiency of 35 % exhausts into an HRSG serving a steam cycle of 30 % thermal efficiency. Assuming all heat rejected by the gas turbine reaches the steam cycle, find the combined-cycle efficiency.
>
> **Basis.** Ideal heat recovery (no stack or duct heat loss between topping and bottoming cycles).
>
> **Combined-cycle efficiency**
> $\eta_{CC} = \eta_G + \eta_S - \eta_G\eta_S$
> $\eta_{CC} = 0.35 + 0.30 - (0.35)(0.30)$
> $\eta_{CC} = 0.65 - 0.105 = 0.545$
>
> > [!success] Answer
> > $\boxed{\eta_{CC} = 54.5\ \%}$ (higher than either cycle operating alone).

### 4.6 Nuclear power plant

A nuclear power plant replaces the coal furnace with a thick-walled steel **reactor pressure vessel** enclosed inside a reinforced-concrete **containment dome** engineered to withstand internal steam overpressure and external impacts. Inside the vessel sit bundles of zirconium-alloy fuel rods packed with enriched uranium dioxide ($\text{UO}_2$) pellets, surrounded by water (or another coolant) and movable neutron-absorbing **control rods**. Splitting U-235 nuclei heats the coolant, which either boils directly or transfers heat across tube bundles in a separate **steam generator** so non-radioactive steam spins a standard Rankine steam turbine; because thermal inertia and xenon-poisoning transients make rapid load swings unsafe, nuclear stations operate continuously at base load.

![[9.1-05-nuclear-power-plant.webp|640]]
*Nuclear power plant with a pressurized-water reactor: containment building, reactor vessel with uranium fuel and control rods, steam generators, turbine, generator, transformer, condenser, and cooling tower. Agulan L1.0, slide 13.*

> [!info] Nuclear power plant
> A **nuclear power plant** operates on the **Rankine cycle** just like a conventional steam station, except that **nuclear fission** (typically of uranium-235) inside a **reactor core** supplies the heat instead of fuel combustion in a furnace.
> *(Agulan L1.0, slide 13; Mallare Deck 1, slide 17)*

**The fission energy scale.** Splitting a single U-235 nucleus releases about **200 MeV** ($3.2\times10^{-11}\ \text{J}$). Completely fissioning 1 gram of U-235 releases about $8.2\times10^{10}\ \text{J}$, which equals roughly **1 megawatt-day of thermal energy per gram**. Producing that same heat from bituminous coal at 27 MJ/kg requires about 3 tonnes of coal. That million-fold energy density drives nuclear economics: very high capital cost for containment and safety systems, paired with very low fuel cost per kilowatt-hour.

> [!tip] Quick fact
> One U-235 fission releases about **200 MeV**; 1 gram of U-235 completely fissioned yields roughly **1 MW·day of heat** (equivalent to about 3 tonnes of coal).

**Core reactor components and why each material is chosen.**

| Component | Function | Typical materials and engineering reason |
|---|---|---|
| Fuel | Fissile material sustaining the chain reaction | $\text{UO}_2$ enriched to 3 to 5 % U-235 for light-water reactors (ceramic oxide resists melting); natural uranium (0.7 % U-235) in heavy-water reactors |
| Moderator | Slows fast fission neutrons to thermal speeds where U-235 fission cross-section is high | Light water, heavy water (very low neutron absorption), or graphite |
| Control rods | Absorb neutrons to regulate power or scram (shut down) the reactor | Boron, cadmium, or hafnium (high neutron-capture cross-section) |
| Coolant | Carries thermal energy out of the core to the steam generator or turbine | Light water, heavy water, $\text{CO}_2$, or liquid sodium (high thermal conductivity, no moderation in fast reactors) |
| Reflector | Bounces escaping neutrons back into the core to reduce critical mass | Graphite, beryllium, or water |
| Shielding and containment | Stops gamma rays and neutrons and traps fission products during an accident | Reinforced concrete, steel liner, and water |

**Reactor types tested on the board.**

| Type | Moderator | Coolant | Distinguishing feature |
|---|---|---|---|
| PWR (pressurized water) | Light water | Light water at about 15 MPa | High pressure suppresses boiling in the primary loop; steam forms in a separate steam generator, isolating the turbine from radioactive coolant |
| BWR (boiling water) | Light water | Light water | Water boils directly in the reactor core and steam flows straight to the turbine (simpler loop, but turbine needs radiological shielding) |
| PHWR / CANDU | Heavy water ($\text{D}_2\text{O}$) | Heavy water | Low neutron absorption lets it burn natural (unenriched) uranium |
| GCR / AGR | Graphite | Carbon dioxide | Gas-cooled core allowing higher steam temperatures |
| FBR (fast breeder) | None | Liquid sodium | Fast neutrons breed more fissile plutonium from U-238 than the core consumes |

The Bataan Nuclear Power Plant in Morong, Bataan, a 620 MW Westinghouse PWR completed in 1984 at a cost above US\$2.3 billion, was never commissioned. The course cites it as a case study in volcanic-hazard siting (near Mount Natib) and national energy policy *(Mallare Deck 1, slides 6 to 9)*. Further nuclear calculations appear in [[Non-conventional and Nuclear Power Plants]].

### 4.7 Solar power plant

Solar stations come in two physically distinct layouts. A **solar photovoltaic (PV)** farm spreads thousands of flat glass-covered silicon panels on tilted steel racks across open land; sunlight knocks electrons free across a semiconductor p-n junction to produce direct current, which inverters convert to grid-synchronized AC with zero moving parts. A **concentrated solar power (CSP)** plant uses acres of curved troughs or sun-tracking flat mirrors (heliostats) to focus direct sunlight onto a receiver tube or central tower, heating molten salt or synthetic oil hot enough to boil water for a standard steam turbine. Both technologies depend on local cloud cover and day-night cycles, though CSP plants can add insulated molten-salt tanks to keep generating after sunset.

![[9.1-06-solar-tower-plant.webp|520]]
*Concentrated solar power, central-receiver (tower) type with a heliostat mirror field. Agulan L1.0, slide 15.*

> [!info] Solar power plant
> **Solar photovoltaic (PV)** plants convert sunlight directly into DC electricity in semiconductor cells through the **photovoltaic effect**, with no moving parts and no thermodynamic cycle.
>
> **Concentrated solar power (CSP)** plants use mirrors or lenses to focus sunlight onto a receiver and generate high-temperature heat that drives a thermal cycle, usually Rankine.
> *(Agulan L1.0, slide 15; Mallare Deck 1, slide 20)*

**Board-level irradiance and output equation.** Solar irradiance outside Earth's atmosphere (the **solar constant**) is about $1361\ \text{W/m}^2$. After atmospheric absorption and scattering, clear-sky noon irradiance at ground level is about $1000\ \text{W/m}^2$, which is the **standard test condition (STC)** for rating PV modules (at 25 °C cell temperature and air mass 1.5). The electrical power delivered by a PV array is the product of incident irradiance, total collector area, and conversion efficiency:

$$P = G\,A\,\eta_{PV}$$

where $G$ is the solar irradiance on the tilted array surface ($\text{W/m}^2$), $A$ is the active panel area ($\text{m}^2$), and $\eta_{PV}$ is the module efficiency (typically 15 to 22 % for commercial silicon panels).

The Arayat (115 MW) and Mexico (42 MW) solar farms in Pampanga are the regional Central Luzon examples *(Mallare Deck 1, slides 6 to 9)*.

> [!tip] Quick fact
> Solar constant is about **$1361\ \text{W/m}^2$**; clear-sky ground noon irradiance (PV standard test condition) is **$1000\ \text{W/m}^2$** at 25 °C cell temperature.

> [!example] Worked Example 4. Solar PV array output (Board-type example)
> A commercial rooftop solar PV array has a total active area of $1200\ \text{m}^2$ and a module conversion efficiency of 19 %. At midday, solar irradiance on the tilted panels is $850\ \text{W/m}^2$. Find the electrical power output in kilowatts.
>
> **Basis.** Steady clear-sky irradiance; inverter and wiring losses are lumped into the given overall efficiency.
>
> **PV array power output**
> $P = G\,A\,\eta_{PV}$
> $P = (850\ \text{W/m}^2)(1200\ \text{m}^2)(0.19)$
> $P = 193{,}800\ \text{W} = 193.8\ \text{kW}$
>
> > [!success] Answer
> > $\boxed{P = 193.8\ \text{kW}}$

### 4.8 Wind power plant

A utility horizontal-axis wind turbine mounts three fiberglass composite airfoil blades onto a hub atop a tubular steel tower 80 to 120 m high so the rotor clears the slow, turbulent boundary layer near the ground. Inside the nacelle behind the hub, a low-speed main shaft turns a step-up gearbox (or a multi-pole direct-drive generator) and a yaw motor rotates the nacelle to face the wind. As air flows over the curved blades, aerodynamic lift spins the rotor; if wind speed exceeds the cut-out limit (typically 25 m/s), the pitch mechanism feathers the blades edge-on to prevent structural overload.

![[9.1-07-wind-farm.webp|480]]
*Horizontal-axis wind turbines in an onshore wind farm. Agulan L1.0, slide 16.*

> [!info] Wind power plant
> A **wind power plant** converts the kinetic energy of moving air into shaft work. Its rotor blades are **airfoils**; aerodynamic lift (and drag in drag-type rotors) spins the rotor shaft to drive a generator.
> *(Agulan L1.0, slide 16; Mallare Deck 1, slide 21)*

**Why power scales as $V^3$ and $D^2$.** Air of density $\rho$ flowing at speed $V$ through the circular swept area $A = \pi D^2/4$ delivers a mass flow rate $\dot m = \rho A V$. Every kilogram of that air carries kinetic energy $\tfrac12 V^2$. Multiplying mass flow rate by specific kinetic energy gives the total power passing through the swept disk:

$$P_{\text{wind}} = \tfrac12\,\dot m\,V^2 = \tfrac12\,\rho A V^3$$

Two design consequences follow immediately. Power rises with the **cube of wind speed**, so a site with 20 % higher mean wind speed delivers 73 % more power ($1.2^3 = 1.728$). Power also rises with the **square of rotor diameter** ($A = \pi D^2/4$), which explains why modern turbines keep growing longer blades and taller towers.

> [!info] Power coefficient and the Betz limit
> The **power coefficient** $C_p$ is the fraction of the available wind power that the rotor actually captures: $P_{\text{rotor}} = C_p\,\tfrac12\rho A V^3$.
>
> The **Betz limit** is the theoretical ceiling for any open-flow rotor: $C_{p,\max} = 16/27 \approx 0.593$. A turbine cannot extract 100 % of the wind's kinetic energy because stopping the air completely would block flow through the swept disk; momentum theory shows maximum extraction occurs when the far wake slows to one-third of the free-stream velocity. Modern utility turbines reach $C_p \approx 0.45$ to $0.50$.
>
> Formula: $C_{p,\max} = \dfrac{16}{27} \approx 0.593$
>
> Units: dimensionless

> [!tip] Quick fact
> Wind power scales as $V^3$ and $D^2$: doubling rotor diameter quadruples power, while doubling wind speed multiplies power by **eight**. No rotor can exceed the Betz limit $C_{p,\max} = 16/27 \approx 59.3\ \%$.

> [!example] Worked Example 5. Wind turbine power and Betz limit (Board-type example)
> A horizontal-axis wind turbine has an 80 m rotor diameter and operates in a 10 m/s wind. Air density is $1.225\ \text{kg/m}^3$ and the rotor power coefficient is 0.40. Find (a) the power in the wind, (b) the rotor shaft power, and (c) the maximum possible power set by the Betz limit.
>
> **Basis.** Steady uniform wind across the circular swept disk; standard sea-level air density $\rho = 1.225\ \text{kg/m}^3$.
>
> **Swept area**
> $A = \dfrac{\pi D^2}{4}$
> $A = \dfrac{\pi (80\ \text{m})^2}{4}$
> $A = 5026.5\ \text{m}^2$
>
> **(a) Power available in the wind**
> $P_{\text{wind}} = \tfrac12\rho A V^3$
> $P_{\text{wind}} = \tfrac12(1.225\ \text{kg/m}^3)(5026.5\ \text{m}^2)(10\ \text{m/s})^3$
> $P_{\text{wind}} = 3{,}078{,}761\ \text{W} = 3.079\ \text{MW}$
>
> **(b) Rotor shaft power**
> $P_{\text{rotor}} = C_p\,P_{\text{wind}}$
> $P_{\text{rotor}} = (0.40)(3.079\ \text{MW})$
> $P_{\text{rotor}} = 1.232\ \text{MW}$
>
> **(c) Maximum theoretical power (Betz limit)**
> $P_{\text{Betz}} = \dfrac{16}{27}\,P_{\text{wind}}$
> $P_{\text{Betz}} = (0.5926)(3.079\ \text{MW})$
> $P_{\text{Betz}} = 1.824\ \text{MW}$
>
> > [!success] Answer
> > $\boxed{P_{\text{wind}} = 3.08\ \text{MW},\quad P_{\text{rotor}} = 1.23\ \text{MW},\quad P_{\text{Betz}} = 1.82\ \text{MW}}$

### 4.9 Tidal and wave power plant

A **tidal barrage** is a low concrete dam spanning the mouth of a coastal bay or estuary, fitted with sluice gates and submerged bulb-turbine tunnels. As the ocean tide rises, the sluice gates open to fill the basin; at high tide the gates close, trapping water until the ocean ebbs and creates a head difference $h$ that drives seawater back out through the low-head turbines. Unlike wind or solar, tides follow the gravitational pull of the moon and sun and can be predicted accurately years ahead, though the semi-diurnal cycle (roughly 12.42 hours between high tides) still produces periodic bursts rather than steady base load.

![[9.1-08-tidal-barrage.webp|480]]
*Tidal barrage: sluice gates admit the incoming tide to the basin; the head between basin and ocean drives a turbine in the barrage tunnel. Agulan L1.0, slide 17.*

![[9.1-09-tidal-flow-directions.webp|200]]
*Reversible flow through a barrage turbine on the incoming (flood) and outgoing (ebb) tide. Agulan L1.0, slide 17.*

> [!info] Tidal power plant
> A **tidal power plant** harnesses the periodic rise and fall of ocean tides. A **tidal barrage** uses the potential energy of the water-level difference trapped across an estuary dam. A **tidal stream generator** captures the kinetic energy of underwater tidal currents in the same way a wind turbine captures moving air.
> *(Agulan L1.0, slide 17; Mallare Deck 1, slide 22)*

> [!info] Wave power
> **Wave power** captures the mechanical energy of wind-driven ocean surface waves using devices such as oscillating water columns or floating point absorbers. It is physically distinct from tidal power, which is driven by lunar and solar gravity.

> [!tip] Quick fact
> Use seawater density $\rho \approx \mathbf{1025\ \text{kg/m}^3}$ (not $1000\ \text{kg/m}^3$) in tidal and OTEC problems.

**Potential energy stored in a tidal basin.** Idealize the basin as a vertical-sided tank of surface area $A$ filled to a tidal range $h$ above low water. The trapped mass of seawater is $m = \rho A h$, and its center of mass sits halfway up at height $h/2$ above low water. Emptying the entire basin through the turbines releases at most:

$$E = m g \left(\frac{h}{2}\right) = (\rho A h)\,g\,\frac{h}{2} = \tfrac12\,\rho g A h^2$$

per emptying. Because energy scales with the **square of the tidal range** ($h^2$), only coastal sites with ranges of several meters justify the civil cost of a barrage. Real energy recovery is lower because turbines require a minimum operating head and cannot drain the basin completely before the next flood tide arrives.

> [!example] Worked Example 6. Tidal barrage energy and average power (Board-type example)
> A tidal basin has a surface area of $5\ \text{km}^2$ and a tidal range of 4 m. Seawater density is $1025\ \text{kg/m}^3$. Find the maximum potential energy available per emptying and the average power if the basin empties once per tidal cycle of 12.42 h.
>
> **Basis.** Vertical-sided basin ($A = 5\ \text{km}^2 = 5\times10^6\ \text{m}^2$), $g = 9.81\ \text{m/s}^2$, ideal full emptying without turbine losses.
>
> **Maximum energy per emptying**
> $E = \tfrac12\rho g A h^2$
> $E = \tfrac12(1025\ \text{kg/m}^3)(9.81\ \text{m/s}^2)(5\times10^6\ \text{m}^2)(4\ \text{m})^2$
> $E = 4.0221\times10^{11}\ \text{J}$
> $E = \dfrac{4.0221\times10^{11}\ \text{J}}{3.6\times10^6\ \text{J/kWh}} = 111{,}725\ \text{kWh}$
>
> **Average power over one tidal cycle**
> $P_{\text{avg}} = \dfrac{E}{t}$
> $P_{\text{avg}} = \dfrac{4.0221\times10^{11}\ \text{J}}{(12.42\ \text{h})(3600\ \text{s/h})}$
> $P_{\text{avg}} = 8.996\times10^{6}\ \text{W} \approx 9.0\ \text{MW}$
>
> > [!success] Answer
> > $\boxed{E \approx 1.12\times10^{5}\ \text{kWh per emptying},\quad P_{\text{avg}} \approx 9.0\ \text{MW}}$

### 4.10 Ocean thermal energy conversion (OTEC)

An onshore or floating OTEC station pairs huge shell-and-tube heat exchangers with a massive cold-water intake pipe plunging roughly 1000 m down into the deep tropical ocean. Warm surface seawater near 26 to 28 °C flows through the evaporator to boil a low-boiling-point working fluid such as **ammonia**; the ammonia vapor spins a low-pressure turbine and then condenses inside a condenser cooled by 4 to 5 °C deep seawater. Because the available temperature drop is only 20 to 25 °C, enormous water flow rates must pass through the heat exchangers, and pumping cold water up a kilometer-long pipe consumes a large fraction of the gross generator output.

![[9.1-10-otec-plant.webp|520]]
*Onshore OTEC plant with warm surface-water and cold deep-water pipes, plus secondary uses (desalination, district cooling, and aquaculture). Agulan L1.0, slide 18.*

> [!info] Ocean thermal energy conversion (OTEC)
> **OTEC** uses the temperature difference between warm tropical surface seawater and cold deep seawater. It typically runs a **closed-loop organic Rankine cycle** using a low-boiling-point working fluid such as **ammonia**.
> *(Agulan L1.0, slide 18; Mallare Deck 1, slide 24)*

**Why OTEC thermal efficiency stays below 3 % net.** Even an ideal reversible Carnot engine operating between 26 °C and 5 °C faces a strict Second Law ceiling around 7 %. Real temperature drops across the evaporator and condenser walls plus heavy seawater pumping work cut the net plant efficiency to roughly 2 to 3 %, which is why OTEC plants often co-produce desalinated water, district cooling, or cold-water aquaculture to improve project economics.

> [!tip] Quick fact
> Carnot efficiency requires **absolute temperatures** (K or °R): for 26 °C and 5 °C, compute $1 - 278.15/299.15$, never $1 - 5/26$. Real OTEC net efficiencies are only **2 to 3 %**.

> [!example] Worked Example 7. OTEC Carnot efficiency limit (Board-type example)
> Tropical surface seawater is at 26 °C and deep seawater is at 5 °C. Find the maximum possible thermal efficiency of an OTEC plant operating between these temperatures.
>
> **Basis.** Reversible Carnot heat engine; temperatures converted to Kelvin ($T(\text{K}) = t({}^\circ\text{C}) + 273.15$).
>
> **Absolute reservoir temperatures**
> $T_H = 26 + 273.15 = 299.15\ \text{K}$
> $T_L = 5 + 273.15 = 278.15\ \text{K}$
>
> **Carnot efficiency ceiling**
> $\eta_C = 1 - \dfrac{T_L}{T_H}$
> $\eta_C = 1 - \dfrac{278.15\ \text{K}}{299.15\ \text{K}}$
> $\eta_C = 0.0702$
>
> > [!success] Answer
> > $\boxed{\eta_C \approx 7.0\ \%}$ (actual net OTEC efficiencies after seawater pumping are 2 to 3 %).

### 4.11 Biomass power plant

A biomass station looks much like a small coal-fired plant or an industrial gas-engine hall, except the fuel yard stacks bales of rice husk, sugarcane bagasse, wood chips, or enclosed anaerobic digester tanks instead of coal piles. Because raw agricultural residues hold high moisture and low bulk density, they are either fed onto a grate or fluidized-bed boiler to raise steam, or heated with limited air inside a **gasifier** to produce a combustible gas mixture cleaned through coolers and scrubbers before entering a gas engine. Unlike intermittent wind or solar, biomass can run continuously as base load wherever agricultural waste supply is steady, though transport cost limits economic haul distances around the plant.

![[9.1-11-biomass-gasification-plant.webp|520]]
*Biomass gasification plant: feed hopper, gasifier, gas cooler, gas reformulator, gas holder, flare, and gas engine. Agulan L1.0, slide 19.*

> [!info] Biomass power plant
> A **biomass power plant** generates power from organic matter (wood, rice husk, sugarcane bagasse, and animal waste) through three main routes:
>
> **Direct combustion:** biomass burns in a boiler to raise steam for a Rankine steam turbine.
> **Gasification:** partial oxidation converts solid biomass into combustible **producer gas** ($\text{CO}$, $\text{H}_2$, $\text{CH}_4$) that fuels a gas engine or gas turbine (shown in the figure).
> **Anaerobic digestion:** bacteria break down wet organic waste without oxygen to yield **biogas** (chiefly $\text{CH}_4$ and $\text{CO}_2$) burned in a gas engine.
> *(Agulan L1.0, slide 19; Mallare Deck 1, slide 23)*

> [!tip] Quick fact
> Biomass counts as renewable only when harvested feedstock is **regrown** so carbon released during combustion is recaptured. Philippine sugar mills burning **bagasse** for cogeneration are the classic local example.

### 4.12 Geothermal power plant

A geothermal field is visible from afar by insulated steel steam-gathering pipelines zig-zagging across volcanic terrain from drilled production wells toward a central powerhouse and cooling towers, with separate reinjection wells returning spent brine underground. Hot rock deep beneath the crust heats trapped groundwater under high pressure; once piped to the surface, the fluid either enters the turbine directly as dry steam, flashes partially into steam inside a cyclone separator, or heats a secondary organic fluid in a closed heat exchanger. Because earth heat flows 24 hours a day regardless of weather, geothermal plants carry **base load**, though mineral scaling, corrosive non-condensable gases ($\text{H}_2\text{S}$, $\text{CO}_2$), and low resource temperatures keep their thermal efficiency between 10 and 20 %.

![[9.1-12-geothermal-plant.webp|560]]
*Geothermal field with insulated steam-gathering pipelines feeding a central power station. Agulan L1.0, slide 20.*

> [!info] Geothermal power plant
> A **geothermal power plant** converts heat from the earth's crust into electricity using one of three configurations matched to the wellhead fluid state:
>
> **Dry steam:** natural vapor from the well flows straight to the steam turbine.
> **Flash steam:** pressurized hot water from the well undergoes a pressure drop (**throttling**) inside a flash separator; separated steam drives the turbine and liquid brine is reinjected.
> **Binary cycle:** moderate-temperature geothermal brine heats a secondary low-boiling-point fluid in a heat exchanger to run an **organic Rankine cycle**, so corrosive brine never contacts the turbine blades.
> *(Agulan L1.0, slide 20; Mallare Deck 1, slide 19)*

> [!tip] Quick fact
> Geothermal flashing is a **constant-enthalpy throttling process** ($h_{\text{in}} = h_{\text{out}}$) followed by vapor-liquid separation. Major Philippine fields include Tiwi (Albay), Mak-Ban (Laguna/Batangas), Tongonan (Leyte), and Palinpinon (Negros Oriental).

Full flash-steam mass-fraction and turbine calculations appear in [[Geothermal Power Plants]], building directly on the steam-table methods of [[Properties of Pure Compressible Substances]].

## 5. Comparing the plant types

Utility planners never build a grid out of a single plant type because electricity demand swings every hour between a steady nighttime floor (**base load**) and sharp afternoon or evening spikes (**peak load**). Choosing which station carries which slice of the load curve comes down to a physical and economic trade-off between **capital cost** (building the steel, concrete, and containment), **fuel cost** (what is burned every hour), and **start-up speed** (how fast thick metal casings can heat up safely). The chart and table below summarize the typical efficiency ranges and operating profiles tested on the board.

![[9.1-16-plant-comparison-efficiency-duty.webp|680]]
*Comparison of typical conversion efficiency ranges and usual load duty across major power plant types, with the wind Betz limit marked for reference. Compiled from Agulan L1.0, slides 8 to 20, and Mallare Deck 1, slides 12 to 24.*

| Plant | Capital cost | Fuel / running cost | Start-up | Typical efficiency | Usual load duty |
|---|---|---|---|---|---|
| Steam (coal) | High | Moderate | Slow (hours) | 30 to 40 % (supercritical to about 45 %) | Base |
| Nuclear | Very high | Very low | Very slow | 30 to 35 % | Base |
| Hydroelectric | Very high | Negligible | Very fast (minutes) | 85 to 90 % water-to-wire | Base or peak |
| Diesel | Low | High | Fast (minutes) | 35 to 45 % | Peak, standby, isolated |
| Gas turbine (open) | Low | High | Very fast | 25 to 40 % | Peak |
| Combined cycle | Moderate | Moderate | Moderate | 50 to 60 %+ | Base, intermediate |
| Wind | Moderate | Negligible | Not dispatchable | $C_p$ 0.35 to 0.50 | Variable |
| Solar PV | Moderate | Negligible | Not dispatchable | 15 to 22 % | Variable (daytime) |
| Geothermal | High | Low | Slow | 10 to 20 % (low-temperature resource) | Base |

Efficiencies in the table represent typical operating ranges from primary resource to electrical output (or rotor $C_p$ for wind) rather than absolute design limits.

**The dispatch logic.** Stations with **high capital cost and low fuel cost** (nuclear, coal steam, hydro, geothermal) must run as many hours per year as possible to spread fixed investment charges over a large kilowatt-hour output, so they take the **base load**. Stations with **low capital cost and high fuel cost** (diesel engines and open-cycle gas turbines) sit idle cheaply and start in minutes, so utilities dispatch them only during **peak load**. This economic pairing sets the load-duration curves and plant-capacity factors in [[Variable Load Problems]] and [[Power Plant Economics]].

> [!tip] Quick fact
> - **Base load:** high capital cost, low fuel cost, slow start-up (nuclear, coal steam, geothermal; also large hydro).
> - **Peak load:** low capital cost, high fuel cost, rapid start-up (diesel, open-cycle gas turbine; plus reservoir/pumped-storage hydro).

## 6. Self-checks

> [!question]- 1. A slide lists hydraulic energy as non-renewable because hydro is a "conventional" source. What is wrong with that claim?
> > [!success]- Answer
> > "Conventional" describes technology maturity, whereas "renewable" describes natural replenishment. Hydroelectric energy is continuously replenished by the hydrologic cycle (renewable) and has been used at utility scale for over a century (conventional). Nuclear fission is the opposite combination: conventional and non-renewable.

> [!question]- 2. Which component of a power plant is the prime mover, and why is the generator not one?
> > [!success]- Answer
> > The prime mover converts a primary energy source (thermal energy, water head, or wind kinetic energy) into rotating shaft work (turbine or engine). The generator only converts mechanical shaft work into electrical energy and produces nothing unless driven by a prime mover.

> [!question]- 3. A wind site's mean speed rises from 6 m/s to 7.5 m/s. By what factor does the available wind power increase?
> > [!success]- Answer
> > Since $P_{\text{wind}} \propto V^3$, the ratio is $(7.5/6)^3 = 1.25^3 = 1.953$. Available wind power nearly doubles for a 25 % speed increase.

> [!question]- 4. Why can no open-flow wind turbine exceed $C_p = 16/27 \approx 0.593$?
> > [!success]- Answer
> > Extracting 100 % of the wind's kinetic energy would bring the air to a dead stop at the rotor plane and block further airflow. Momentum conservation shows maximum power extraction occurs when the far wake slows to one-third of the free-stream velocity; that optimum yields $C_{p,\max} = 16/27$ (the Betz limit).

> [!question]- 5. Why do nuclear and coal plants carry base load while diesel engines and open-cycle gas turbines carry peak load?
> > [!success]- Answer
> > Nuclear and coal plants carry high fixed capital charges, low running fuel costs, and slow warm-up times, so running them continuously spreads fixed cost across maximum kilowatt-hours. Diesel and open-cycle gas turbines cost less to build, start in minutes, and burn expensive fuel; they are therefore economical only during short peak periods.

> [!question]- 6. A tidal barrage site has twice the tidal range of another site with the same basin area. How much more energy does it release per emptying?
> > [!success]- Answer
> > Because $E = \tfrac12\rho g A h^2$, doubling the tidal range $h$ yields four times the energy per emptying.

> [!question]- 7. In a BWR, steam flows directly from the reactor core to the turbine. What does a PWR do differently, and why?
> > [!success]- Answer
> > A PWR keeps its primary light-water coolant pressurized to roughly 15 MPa so it never boils in the core, then transfers heat to a separate steam generator. That secondary loop keeps radioactive primary coolant isolated from the steam turbine and condenser.

> [!question]- 8. A gas turbine has $\eta_G = 35\ \%$ and a bottoming steam cycle has $\eta_S = 30\ \%$. Why is the combined-cycle efficiency 54.5 % instead of 65 %?
> > [!success]- Answer
> > The steam cycle does not receive 100 % of the fuel heat; it receives only the $(1 - \eta_G) = 65\ \%$ rejected by the gas turbine. Thus $\eta_{CC} = 0.35 + 0.30(1 - 0.35) = 0.35 + 0.195 = 54.5\ \%$.

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Overall Plant Efficiency Chain
- **Spot it:** Given component efficiencies in series (combustion, boiler, cycle, mechanical, generator) and asked for overall efficiency or required fuel heat rate.
- **3-Minute Steps:**
  1. Convert every percentage efficiency to a decimal fraction.
  2. Multiply all stage efficiencies in series: $\eta_{\text{overall}} = \eta_{\text{comb}}\,\eta_{\text{boiler}}\,\eta_{\text{cycle}}\,\eta_{\text{mech}}\,\eta_{\text{gen}}$.
  3. If asked for electrical output from fuel input $\dot m_f \cdot HV$, compute $P_{\text{elec}} = \eta_{\text{overall}}\,\dot m_f\,HV$.
- **Traps & conventions:** Never add or average efficiencies in series. Confirm whether the problem defines boiler efficiency already inclusive of combustion efficiency so you do not double-count.
- **Sanity check:** Conventional coal/oil steam plants land around 28 to 42 %; hydro plants land around 80 to 90 %.

### Pattern 2: Hydroelectric Power Output
- **Spot it:** Given head ($H$ or $H_{\text{gross}}$ and $h_L$), volumetric flow $Q$, and turbine/generator efficiencies.
- **3-Minute Steps:**
  1. Find net head $H = H_{\text{gross}} - h_L$ (if head loss is given as a percentage of gross head, $H = H_{\text{gross}}(1 - f_{\text{loss}})$).
  2. Compute water power: $P_{\text{water}} = \rho g Q H$ (with $\rho = 1000\ \text{kg/m}^3$, $g = 9.81\ \text{m/s}^2$, result in W; divide by $10^3$ for kW or $10^6$ for MW).
  3. Multiply by $\eta_t\,\eta_g$ (or combined $\eta$) to get $P_{\text{elec}}$.
- **Traps & conventions:** Using gross head instead of net head; forgetting to convert $Q$ from $\text{m}^3/\text{min}$ or $\text{L/s}$ into $\text{m}^3/\text{s}$ ($1\ \text{m}^3/\text{s} = 1000\ \text{L/s}$).
- **Sanity check:** Every $1\ \text{m}^3/\text{s}$ falling $10\ \text{m}$ gives roughly $98.1\ \text{kW}$ of raw water power.

### Pattern 3: Combined-Cycle Overall Efficiency
- **Spot it:** Given gas-turbine (topping) efficiency $\eta_G$ and steam-cycle (bottoming) efficiency $\eta_S$ under full exhaust heat recovery.
- **3-Minute Steps:**
  1. Express $\eta_G$ and $\eta_S$ as decimals.
  2. Compute $\eta_{CC} = \eta_G + \eta_S - \eta_G\eta_S$.
- **Traps & conventions:** Adding $\eta_G + \eta_S$ directly without subtracting $\eta_G\eta_S$. Remember this formula is the ideal upper bound (zero HRSG stack loss).
- **Sanity check:** $\eta_{CC}$ must always be greater than $\max(\eta_G, \eta_S)$ and strictly less than $\eta_G + \eta_S$ (typically 50 to 62 %).

### Pattern 4: Wind Turbine Power and Betz Limit
- **Spot it:** Given rotor diameter $D$ (or blade radius $R$), wind speed $V$, air density $\rho$, and power coefficient $C_p$.
- **3-Minute Steps:**
  1. Compute swept area $A = \pi D^2/4$ (or $\pi R^2$).
  2. Compute wind power $P_{\text{wind}} = \tfrac12\rho A V^3$ (in W).
  3. Multiply by $C_p$ for rotor power, or by $16/27 \approx 0.5926$ for the Betz theoretical maximum.
- **Traps & conventions:** Confusing radius with diameter; forgetting to cube $V$ ($V^3$, not $V^2$); forgetting to convert wind speed from km/h to m/s (divide by 3.6).
- **Sanity check:** An 80 m turbine in a 10 m/s wind carries about 3.1 MW in the wind and delivers roughly 1.2 to 1.5 MW at the rotor.

### Pattern 5: Tidal Barrage Energy and Average Power
- **Spot it:** Given basin area $A$ (often in $\text{km}^2$), tidal range $h$, and tidal cycle period $t$ (typically 12.42 h).
- **3-Minute Steps:**
  1. Convert basin area to $\text{m}^2$ ($1\ \text{km}^2 = 10^6\ \text{m}^2$) and use seawater density $\rho = 1025\ \text{kg/m}^3$.
  2. Compute potential energy per emptying: $E = \tfrac12\rho g A h^2$ (in J); divide by $3.6\times10^6$ for kWh.
  3. Divide $E$ (in J) by cycle duration $t$ (in s) to get average power $P_{\text{avg}}$ (in W).
- **Traps & conventions:** Using freshwater density $1000\ \text{kg/m}^3$ instead of seawater $1025\ \text{kg/m}^3$; forgetting the factor of $\tfrac12$ (center of mass sits at $h/2$); forgetting to convert $\text{km}^2$ to $\text{m}^2$.
- **Sanity check:** Doubling $h$ quadruples $E$; a $5\ \text{km}^2$ basin at $4\ \text{m}$ range yields roughly $9\ \text{MW}$ average power.

### Pattern 6: OTEC Carnot Ceiling and Solar PV Output
- **Spot it:** Given warm surface and cold deep seawater temperatures (for OTEC) or irradiance $G$, area $A$, and efficiency $\eta_{PV}$ (for Solar PV).
- **3-Minute Steps:**
  1. For OTEC: add $273.15$ to both Celsius temperatures to get $T_H$ and $T_L$ in K, then compute $\eta_C = 1 - T_L/T_H$.
  2. For Solar PV: compute $P = G A \eta_{PV}$ (W), then divide by $10^3$ for kW.
- **Traps & conventions:** Plugging Celsius directly into $1 - T_L/T_H$ gives a wildly inflated fake efficiency (e.g., 81 % instead of 7 %).
- **Sanity check:** Tropical OTEC Carnot efficiency is always near 6 to 8 % (real net efficiency 2 to 3 %); commercial PV output at $1000\ \text{W/m}^2$ is roughly $150$ to $220\ \text{W}$ per $\text{m}^2$.

## Appendix A. Formula sheet

| Quantity | Relation | Symbols and units |
|---|---|---|
| Overall plant efficiency | $\eta_{\text{overall}} = \eta_{\text{comb}}\,\eta_{\text{boiler}}\,\eta_{\text{cycle}}\,\eta_{\text{mech}}\,\eta_{\text{gen}}$ | each a decimal fraction |
| Mechanical energy | $KE = \tfrac12 mV^2$, $PE = mgz$ | $m$ kg, $V$ m/s, $z$ m, energy J |
| Hydraulic power | $P_{\text{elec}} = \rho g Q H\,\eta_t\,\eta_g$ | $\rho$ kg/m³, $Q$ m³/s, $H$ net head m, $P$ W |
| Net head | $H = H_{\text{gross}} - h_L$ | m |
| Combined cycle (upper bound) | $\eta_{CC} = \eta_G + \eta_S - \eta_G\eta_S$ | decimal fractions |
| Fission energy scale | $\approx 200\ \text{MeV}$ per U-235 fission; $\approx 1\ \text{MW}\cdot\text{day}$ heat per gram | thermal energy |
| Solar PV output | $P = G A \eta_{PV}$ | $G$ W/m², $A$ m², $P$ W |
| Wind power | $P_{\text{rotor}} = C_p\,\tfrac12\rho A V^3$, $A = \pi D^2/4$ | $\rho$ kg/m³, $V$ m/s, $D$ m, $P$ W |
| Betz limit | $C_{p,\max} = 16/27 \approx 0.593$ | dimensionless |
| Tidal barrage energy | $E = \tfrac12\rho g A h^2$ per emptying; $P_{\text{avg}} = E/t$ | $\rho \approx 1025\ \text{kg/m}^3$, $A$ m², $h$ m, $E$ J |
| Carnot limit (OTEC or any heat engine) | $\eta_C = 1 - T_L/T_H$ | $T_H, T_L$ in K (absolute) |
| Electrical power | $P = VI$ (DC); $P = \sqrt{3}\,V_L I_L \cos\phi$ (3-phase AC) | $V$ volts, $I$ amperes, $P$ W |

## Appendix B. Board traps

1. **Renewable versus non-conventional:** Large hydroelectric power is both conventional and renewable, so never equate "conventional" with "non-renewable."
2. **Prime mover versus generator:** The generator converts shaft work to electricity and is never the prime mover; the prime mover (turbine or engine) names the plant.
3. **Wind scaling exponents:** Wind power scales as $V^3$ and $D^2$, so doubling diameter quadruples power while doubling wind speed multiplies power by eight.
4. **Net head versus gross head:** Always subtract friction head loss $h_L$ to use net head $H = H_{\text{gross}} - h_L$ in $P = \rho g Q H$, unless the problem explicitly ignores losses.
5. **Absolute temperatures in Carnot efficiency:** Always convert Celsius to Kelvin before computing $\eta_C = 1 - T_L/T_H$ ($1 - 278.15/299.15 = 7.0\ \% $, not $1 - 5/26 = 80.8\ \%$).
6. **Seawater density:** Use $\rho \approx 1025\ \text{kg/m}^3$ rather than freshwater $1000\ \text{kg/m}^3$ in tidal and OTEC problems.
7. **Tidal barrage center-of-mass factor:** Energy per emptying is $\tfrac12\rho g A h^2$, not $\rho g A h^2$, because the trapped water's center of mass sits at $h/2$.
8. **Combined-cycle efficiency:** Never add $\eta_G + \eta_S$ directly; subtract $\eta_G\eta_S$ because the bottoming steam cycle works only on the gas turbine's rejected heat.
9. **Nuclear fission versus fusion:** All commercial nuclear power plants run on nuclear **fission**; "fusion power plant" is a standard board-exam distractor.
10. **Base-load versus peak-load economics:** High capital cost and low fuel cost belong on base load (nuclear, coal, geothermal); low capital cost and high fuel cost belong on peak load (diesel, open-cycle gas turbine).

## Appendix C. Source index

**Agulan, Lesson 1.0 Introduction to Power Plant (31 slides)**

| Slides | Content | Where it landed |
|---|---|---|
| 1 | Title | not used (title) |
| 2 | Midterm topic list | [[Power Plant Engineering Overview]] |
| 3 | Learning objectives | Overview |
| 4 | Introduction to power plant | Section 1 |
| 5-6 | Types of energy | Section 2 |
| 7 | Sources of energy | Section 3 |
| 8 | Classification, conventional | Section 4 |
| 9 | Steam power plant | 4.1 |
| 10 | Hydroelectric power plant | 4.2 |
| 11 | Diesel power plant | 4.3 |
| 12 | Gas turbine power plant | 4.4 |
| 13 | Nuclear power plant | 4.6 |
| 14 | Classification, non-conventional | Section 4 |
| 15 | Solar power plant | 4.7 |
| 16 | Wind power plant | 4.8 |
| 17 | Tidal and wave power plant | 4.9 |
| 18 | OTEC power plant | 4.10 |
| 19 | Biomass power plant | 4.11 |
| 20 | Geothermal power plant | 4.12 |
| 21-26 | Review of thermodynamic principles | [[Properties of Pure Compressible Substances]] |
| 27 | Laws of thermodynamics | [[Temperature and the Zeroth Law]], [[Energy, Work, Heat, and the First Law for Closed Systems]], [[The Second Law of Thermodynamics]], [[Entropy]] |
| 28-31 | Vapor power cycles | [[Vapor and Combined Power Cycles]] |

**Agulan, Lesson 1.0 Problem Solving handout (12 pp.)**

| Pages | Content | Where it landed |
|---|---|---|
| 1-2 | Objectives, introduction, classification, sources and types of energy | Sections 1 to 4 |
| 2-4 | Review of thermodynamic principles | [[Properties of Pure Compressible Substances]] |
| 4-12 | Vapor power cycles and problems | [[Vapor and Combined Power Cycles]] |

**Mallare, 01 Introduction to Power Plant Engineering v1.3, slides 1-24**

| Slides | Content | Where it landed |
|---|---|---|
| 1-11 | Title, why study power plants, industrial revolution, Central Luzon plants, grading and final project | Appendix D; local examples in 4.2, 4.6, 4.7 |
| 12 | Classification into non-renewable (conventional) and renewable | Section 3, Section 4 |
| 13-17 | Steam, diesel, gas turbine, combined cycle, nuclear | 4.1, 4.3, 4.4, 4.5, 4.6 |
| 18-24 | Hydro, geothermal, solar, wind, tidal, biomass, OTEC | 4.2, 4.12, 4.7, 4.8, 4.9, 4.11, 4.10 |

**Figure inventory (`.webp` assets in `Images/`)**

| File | Section | Origin |
|---|---|---|
| `9.1-13-power-plant-input-output.webp` | 1 | Schematic from Agulan L1.0, slide 4 |
| `9.1-14-energy-conversion-chain.webp` | 2 | Schematic of six energy forms and three conversion paths |
| `9.1-15-energy-sources-matrix.webp` | 3 | Two-axis replenishment vs. maturity classification matrix |
| `9.1-01-steam-power-plant.webp` | 4.1 | Agulan L1.0, slide 9 |
| `9.1-02-hydroelectric-plant.webp` | 4.2 | Agulan L1.0, slide 10 |
| `9.1-03-diesel-power-plant.webp` | 4.3 | Agulan L1.0, slide 11 |
| `9.1-04-gas-turbine-plant.webp` | 4.4 | Agulan L1.0, slide 12 |
| `9.1-05-nuclear-power-plant.webp` | 4.6 | Agulan L1.0, slide 13 |
| `9.1-06-solar-tower-plant.webp` | 4.7 | Agulan L1.0, slide 15 |
| `9.1-07-wind-farm.webp` | 4.8 | Agulan L1.0, slide 16 |
| `9.1-08-tidal-barrage.webp` | 4.9 | Agulan L1.0, slide 17 |
| `9.1-09-tidal-flow-directions.webp` | 4.9 | Agulan L1.0, slide 17 |
| `9.1-10-otec-plant.webp` | 4.10 | Agulan L1.0, slide 18 |
| `9.1-11-biomass-gasification-plant.webp` | 4.11 | Agulan L1.0, slide 19 |
| `9.1-12-geothermal-plant.webp` | 4.12 | Agulan L1.0, slide 20 |
| `9.1-16-plant-comparison-efficiency-duty.webp` | 5 | Range chart of plant efficiencies and usual load duty |

## Appendix D. Course context

**Why study power plants.** Every light switch and air conditioner traces back to a generating station; in Luzon, the Sual (Pangasinan) and Masinloc (Zambales) coal stations are major grid anchors. Power plant engineering draws on nearly every earlier mechanical engineering course at once *(Mallare Deck 1, slide 2)*.

**From muscle to machine.** Before the 18th century, useful energy came from human and animal muscle, wind, and falling water. The steam engine enabled the Industrial Revolution; factories first generated their own shaft power before centralized electricity generation began in the late 19th century, marked by Edison's Pearl Street Station in 1882 *(Mallare Deck 1, slides 3 to 5)*.

**Powering Central Luzon** *(Mallare Deck 1, slides 6 to 9)*:

| Plant | Location | Type | Capacity as given in the deck |
|---|---|---|---|
| Pantabangan-Masiway | Nueva Ecija | Hydroelectric, with irrigation | 132 MW |
| Limay and Mariveles | Bataan | Coal-fired, circulating fluidized bed | 600 MW each |
| Arayat and Mexico solar farms | Pampanga | Solar PV | 115 MW and 42 MW |
| Bataan Nuclear Power Plant | Morong, Bataan | PWR, never commissioned | |

**Final project** *(Mallare Deck 1, slide 10)*. Students model an assigned power plant cycle, establish baseline manual calculations, simulate the same cycle in DWSIM, and analyze the variance between hand and software results. Required submissions include the `.dwsim` model, a formal written report, complete manual calculations, and an oral presentation. Grading weights are quizzes 40 %, problem sets 30 %, and exam or final project 30 %, with a 70 % passing grade. The hand calculation is the reference benchmark against which the simulation is verified.

[^nuc-heat]: The slide reads "Nuclear Energy produces heat by fission on nuclei, which is generated by heat engines." The heat is generated by fission in the reactor; the heat engine (steam turbine) is what converts that heat to work. The wording above states the direction correctly.

[^fusion]: The slide says fusion is not used "because fusion cannot be controlled." Controlled fusion reactions have been produced in experimental devices (tokamaks, and inertial-confinement experiments that have reached target energy gain above one), but no fusion device yet delivers net electrical energy to a grid. The practical conclusion on the slide, that every operating nuclear plant is a fission plant, is correct.

[^nuc-largest]: The slide calls nuclear "the world's largest source of emission-free energy." That wording comes from the United States, where it is true. Worldwide, hydropower produces more low-carbon electricity than nuclear; nuclear is second.

[^chem]: The slide defines the chemical reaction behind chemical energy as "a process of oxidation." That is true of combustion, the reaction that matters in fuel-fired plants, but chemical energy in general is released by any exothermic reaction.

[^elec]: The slide's definition ("the power an atom's charged particles have to cause an action or move an object") is not a usable engineering definition. Electrical energy is the energy delivered by charge moving through a potential difference, $E = VIt$.

[^hydro-renew]: The slide lists "Hydraulic Energy" under non-renewable sources, and slide 8 labels the conventional group (which includes hydroelectric plants) "Non-renewable Energy." Hydraulic energy is renewable: it is replenished continuously by evaporation and rainfall. Hydro belongs to the conventional group because the technology is mature, not because it is exhausted. Nuclear fuel, which the slide does not list, is the non-renewable source that belongs here alongside fossil fuels.
