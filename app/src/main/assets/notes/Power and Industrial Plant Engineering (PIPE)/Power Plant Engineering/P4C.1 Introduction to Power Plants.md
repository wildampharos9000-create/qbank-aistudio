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
---

# Introduction to Power Plants

> [!abstract] Overview
> - **What a power plant is:** the energy-conversion chain from a primary energy source to electricity, and why the **prime mover** names the plant.
> - **Forms of energy:** nuclear, thermal, chemical, radiant, mechanical (kinetic and potential), electrical.
> - **Sources of energy:** renewable versus non-renewable, and the separate question of conventional versus non-conventional.
> - **Classification of power plants:** five conventional types (steam, hydroelectric, diesel, gas turbine, nuclear) and six non-conventional types (solar, wind, tidal and wave, OTEC, biomass, geothermal), plus the combined cycle.
> - **Board-level quantities for each plant type:** hydraulic power $P=\rho g Q H\eta$, wind power $P=\tfrac12\rho A V^3 C_p$ and the Betz limit, tidal barrage energy $E=\tfrac12\rho g A h^2$, the OTEC Carnot ceiling, and combined-cycle efficiency.
> - **Comparison of plant types:** cost structure, start-up time, efficiency range, and load duty (base, intermediate, peak).

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 1.0 Introduction to Power Plant* (NEUST ME 414, 31 slides) and its *Problem Solving* handout; Engr. Darren Efren D.C. Mallare, *01 Introduction to Power Plant Engineering v1.3*, slides 1 to 24. Slides 21 to 26 of the Agulan deck (thermodynamics review) were filed into [[P1.3 Properties of Pure Compressible Substances]], slide 27 (laws of thermodynamics) into the Thermodynamics 1 note for each law, and slides 28 to 31 (vapor power cycles) into [[P2A.3 Vapor and Combined Power Cycles]].

**How to read this pack.** Sections 1 to 3 are vocabulary: read them once, carefully, because the board asks definition questions on exactly these words. Section 4 walks through every plant type; for each one it gives the source description, then the one or two relations the board computes with. Section 5 compares the types side by side. The worked examples in Section 4 are board-type items built on those relations, since the lesson itself carries no computation for this topic.

**Assumed background.** First law for a control volume, the Carnot efficiency $\eta_C = 1 - T_L/T_H$ with absolute temperatures, and potential and kinetic energy of a fluid stream ([[P1.6 First Law for Open Systems (Control Volumes)]], [[P1.7 The Second Law of Thermodynamics]]).

---

## 1. What a power plant is

> [!info] Power plant
> A **power plant** is a machine or assembly of equipment that generates and delivers a flow of mechanical or electrical energy.
>
> In an electric generating station, the main equipment is the **generator**; electricity is produced when a **prime mover** turns the generator. The **type of prime mover determines the type of power plant**: a steam turbine makes a steam plant, a diesel engine a diesel plant, a hydraulic turbine a hydroelectric plant.
> *(Agulan L1.0, slide 4)*

> [!info] Prime mover
> A **prime mover** is the machine that converts a natural or primary energy source (heat from fuel, the head of water, the kinetic energy of wind) into rotating shaft work.
>
> Steam turbines, steam engines, gas turbines, diesel and gas engines, hydraulic turbines and wind rotors are all prime movers. The generator is *not* a prime mover; it converts shaft work, which the prime mover supplies, into electrical energy.
>
> Example: In a diesel power plant the diesel engine is the prime mover and the alternator coupled to its crankshaft is the generator.

![[9.1-13-power-plant-input-output.png|720]]
*A power plant: the prime mover converts a primary energy source into shaft work and turns the generator, which delivers electrical energy. Drawn for this pack from the definitions of Agulan L1.0, slide 4.*

> [!tip] Quick fact
> The **generator is not the prime mover**. The prime mover names the plant: steam turbine, steam plant; diesel engine, diesel plant; hydraulic turbine, hydroelectric plant.

Electric power matters beyond the plant fence. A country's development is commonly measured by its power generation industry and its power demand, and the standard of living is normally correlated with electricity consumption per person *(Agulan L1.0, slide 4)*.

### The energy-conversion chain

Every thermal power plant, whatever the fuel, runs the same chain of conversions. Only the first link changes from one plant type to the next.

| Stage | Energy form | Device where the conversion happens |
|---|---|---|
| 1 | Chemical (fuel) or nuclear (fission) | Furnace / combustion chamber / reactor core |
| 2 | Thermal (hot gas or steam) | Boiler, steam generator, HRSG |
| 3 | Mechanical (shaft work) | Prime mover (turbine or engine) |
| 4 | Electrical | Generator (alternator) |

Hydroelectric, wind and tidal plants skip stages 1 and 2: the prime mover takes mechanical energy directly from moving water or air. Photovoltaic plants skip stages 1 to 3: radiant energy becomes electrical energy in the semiconductor with no moving parts.

The reason the chain matters for computation is that **each arrow carries an efficiency**, and the overall plant efficiency is their product:

$$\eta_{\text{overall}} = \eta_{\text{combustion}}\,\eta_{\text{boiler}}\,\eta_{\text{cycle}}\,\eta_{\text{mechanical}}\,\eta_{\text{generator}}$$

That product is why a fuel-fired plant delivers only about a third of the fuel's heating value as electricity, while a hydroelectric plant, which has no thermodynamic cycle in its chain, converts 85 to 90 % of the water's available energy.

> [!tip] Quick fact
> Overall efficiency is the **product** of the efficiencies along the chain. A fuel-fired plant delivers about a third of the fuel's heating value as electricity; a hydroelectric plant converts 85 to 90 % of the water's available energy.

---

## 2. Forms of energy

The deck lists six forms. They are listed here with the plant device that handles each one.

> [!info] Nuclear energy
> **Nuclear energy** is the energy released by changes in atomic nuclei. It is released as **heat by fission** of heavy nuclei, and that heat is then converted to work by a heat engine, in practice a steam turbine on the Rankine cycle.[^nuc-heat]
>
> There are two processes. In **fission**, the nuclei of uranium or plutonium atoms are split, releasing energy. In **fusion**, energy is released when light nuclei combine. **All present nuclear power plants use fission**, because no fusion device has yet delivered net electrical output.[^fusion] Nuclear power is one of the largest sources of low-carbon electricity.[^nuc-largest]
> *(Agulan L1.0, slide 5)*

> [!tip] Quick fact
> All commercial reactors use **fission**, not fusion. The heat drives a steam turbine on the Rankine cycle.

> [!info] Thermal energy
> **Thermal energy** is the energy associated with the **random microscopic motion** of atoms and molecules: the kinetic and potential energy of that motion.
>
> In thermodynamic language this is the sensible and latent part of **internal energy** $U$. It becomes **heat** only while it is crossing a boundary because of a temperature difference ([[P1.5 Energy, Work, Heat, and the First Law for Closed Systems]]).
> *(Agulan L1.0, slide 5)*

> [!info] Chemical energy
> **Chemical energy** is energy stored in the bonds of molecules and released by an exothermic chemical reaction. In a power plant the reaction of interest is **combustion**, which is an **oxidation** of the fuel's carbon, hydrogen and sulfur.[^chem]
>
> Example: The heating value of coal (roughly 25 to 30 MJ/kg for bituminous coal) is its chemical energy per unit mass, measured by burning it in a calorimeter ([[P3B.1 Fuels and Their Properties]]).
> *(Agulan L1.0, slide 5)*

> [!info] Radiant energy
> **Radiant energy** is electromagnetic energy. It spans wavelengths from radio waves thousands of meters long to gamma rays as short as $10^{-12}$ m. Radiant energy is converted to chemical energy by **photosynthesis** (the origin of all biomass and fossil fuels) and to electrical energy directly by **photovoltaic** cells.
> *(Agulan L1.0, slide 6)*

> [!info] Mechanical energy
> **Mechanical energy** is the sum of **kinetic energy** and **potential energy**.
>
> **Potential energy** exists whenever an object with mass has a position within a force field; for gravity, $PE = mgz$.
> **Kinetic energy** is the energy of motion, $KE = \tfrac12 mV^2$, whatever the direction of motion.
>
> Example: A hydroelectric plant converts the potential energy of water at reservoir level into kinetic energy in the penstock and nozzle, then into shaft work in the turbine.
> *(Agulan L1.0, slide 6)*

> [!tip] Quick fact
> Mechanical energy = kinetic + potential: $KE = \tfrac12 mV^2$, $PE = mgz$.

> [!info] Electrical energy
> **Electrical energy** is the energy carried by moving electric charge through a potential difference. For a steady circuit, $E = VIt$ (joules), and power is $P = VI$ (watts) for direct current or $P = \sqrt{3}\,V_L I_L \cos\phi$ for a balanced three-phase load.[^elec]
> *(Agulan L1.0, slide 6)*

---

## 3. Sources of energy

There are two separate questions to ask about an energy source, and the board tests both, so keep them apart from the start.

> [!info] Renewable energy
> **Renewable energy** is continuously produced in nature and will not be exhausted: solar, wind, geothermal, tidal, biomass, and **hydraulic (hydro) energy**.
> *(Agulan L1.0, slide 7)*

> [!info] Non-renewable energy
> **Non-renewable energy** comes from finite stocks that will eventually be exhausted: solid, liquid and gaseous **fossil fuels**, and **nuclear fuels** (uranium, thorium).[^hydro-renew]
> *(Agulan L1.0, slide 7)*

> [!info] Conventional and non-conventional sources
> **Conventional sources** are those that have been used at utility scale for a long time with mature technology: coal, oil, natural gas, large hydro, and nuclear fission.
>
> **Non-conventional sources** are the newer or less widely deployed ones: solar, wind, tidal and wave, ocean thermal, biomass, and geothermal.
>
> This axis is about **maturity of use**, not about replenishment. Large hydro is **conventional and renewable**; nuclear is **conventional and non-renewable**.
> *(Agulan L1.0, slides 8 and 14; Mallare Deck 1, slide 12)*

> [!tip] Quick fact
> Renewable is not the same as non-conventional: **hydro is conventional and renewable**.

| Source | Renewable? | Conventional? |
|---|---|---|
| Coal, oil, natural gas | No | Yes |
| Nuclear (fission) | No | Yes |
| Large hydro | **Yes** | **Yes** |
| Solar, wind | Yes | No |
| Tidal, wave, OTEC | Yes | No |
| Biomass | Yes (if regrown) | No |
| Geothermal | Yes (if the reservoir is managed) | No |

---

## 4. Classification of power plants

Power plants are broadly classified into two groups *(Agulan L1.0, slides 8 and 14; Mallare Deck 1, slide 12)*:

1. **Conventional (non-renewable) plants:** steam, hydroelectric, diesel, gas turbine, nuclear.
2. **Non-conventional (renewable) plants:** solar, wind, tidal and wave, ocean thermal energy conversion (OTEC), biomass, geothermal.

The Mallare deck adds the **combined cycle power plant** as a fourth conventional type, and places hydroelectric among the renewables. Both placements are defensible once the two axes of Section 3 are kept apart.

| Plant | Energy source | Prime mover | Thermodynamic cycle | Usual duty | Treated in |
|---|---|---|---|---|---|
| Steam (thermal) | Coal, oil, gas, biomass | Steam turbine | Rankine | Base | [[P4C.2 Steam Power Plant Layout, Circuits and Components]], [[P2A.3 Vapor and Combined Power Cycles]] |
| Hydroelectric | Head of water | Hydraulic turbine | None (mechanical) | Base or peak | this pack, 4.2 |
| Diesel | Diesel oil, bunker oil | Diesel engine | Diesel (air-standard) | Peak, standby, isolated grids | [[P4C.8 Diesel Power Plants]] |
| Gas turbine | Natural gas, distillate | Gas turbine | Brayton | Peak | [[P4C.9 Gas Turbine Power Plants]] |
| Combined cycle | Natural gas | Gas turbine + steam turbine | Brayton topping + Rankine bottoming | Base and intermediate | 4.5 below |
| Nuclear | Uranium fission | Steam turbine | Rankine | Base | 4.6 below |
| Solar PV | Sunlight | None | None | Variable | 4.7 below |
| Solar thermal (CSP) | Concentrated sunlight | Steam turbine | Rankine | Variable (base with storage) | 4.7 below |
| Wind | Wind | Wind rotor | None (mechanical) | Variable | 4.8 below |
| Tidal and wave | Tides, waves | Low-head water turbine | None | Periodic | 4.9 below |
| OTEC | Ocean temperature gradient | Vapor turbine | Organic (closed) Rankine | Base | 4.10 below |
| Biomass | Wood, bagasse, agricultural waste, biogas | Steam turbine or gas engine | Rankine or Otto/Diesel | Base | 4.11 below |
| Geothermal | Earth heat | Steam turbine | Rankine (flash) or organic Rankine (binary) | Base | 4.12 below |

**A pattern worth noticing.** Seven of these plants run a Rankine cycle in the end: steam, nuclear, CSP, biomass, geothermal, OTEC, and the bottoming half of a combined cycle. What changes is the heat source and, at low temperatures, the working fluid. That is the reason the Rankine cycle carries so much weight in this course and on the board *(Mallare Deck 1, slides 12 to 24)*.

### 4.1 Steam power plant

![[9.1-01-steam-power-plant.jpg|520]]
*Steam (thermal) power plant. Agulan L1.0, slide 9.*

> [!info] Steam power plant
> A **steam power plant** (thermal power plant) operates on the **Rankine cycle**. It burns fossil fuel (coal, heavy fuel oil, natural gas) to heat water in a boiler, producing high-pressure, high-temperature **superheated steam**. The steam expands through a **steam turbine** that drives the generator, is condensed back to liquid in the **condenser**, and is pumped back to the boiler. It is normally a **base-load** plant.
> *(Agulan L1.0, slide 9; Mallare Deck 1, slide 13)*

The plant's four circuits and its components are the subject of [[P4C.2 Steam Power Plant Layout, Circuits and Components]]; its cycle analysis is [[P2A.3 Vapor and Combined Power Cycles]].

### 4.2 Hydroelectric power plant

![[9.1-02-hydroelectric-plant.png|560]]
*Hydroelectric dam: reservoir, intake, penstock, turbine and generator in the powerhouse, tailrace to the river. Agulan L1.0, slide 10.*

> [!info] Hydroelectric power plant
> A **hydroelectric power plant** converts the **potential and kinetic energy of water** into shaft work in a hydraulic turbine that drives a generator.
>
> **High-head** plants use **impulse turbines** (the Pelton wheel), which act on a high-velocity free jet. **Low-to-medium-head** plants use **reaction turbines** (Francis, Kaplan), which work on the pressure drop across the runner.
> *(Agulan L1.0, slide 10; Mallare Deck 1, slide 18)*

> [!tip] Quick fact
> High head: impulse turbine (Pelton wheel). Low to medium head: reaction turbine (Francis, Kaplan).

**Where the power comes from.** Water at the reservoir surface has potential energy $gz$ per unit mass relative to the tailrace. Friction in the intake and penstock takes some of it; what reaches the turbine is the **net head** $H$. The hydraulic power available at the turbine is the weight flow rate times the head:

$$P_{\text{water}} = \gamma Q H = \rho g Q H$$

The turbine and generator then pass on a fraction of it:

$$P_{\text{elec}} = \rho g Q H\,\eta_{\text{turbine}}\,\eta_{\text{generator}}$$

> [!info] Net head
> **Net head** $H$ is the gross head (reservoir surface to tailwater surface) minus the head lost to friction in the intake, penstock and valves.
>
> Formula: $H = H_{\text{gross}} - h_L$
> Units: m (SI), ft (English)

> [!tip] Quick fact
> Use the **net head** in $P = \rho g Q H$, not the gross head, unless the problem says the losses are negligible.

| Head classification | Approximate range | Turbine usually selected |
|---|---|---|
| Low head | below about 30 m | Kaplan or propeller (reaction, axial flow) |
| Medium head | about 30 to 300 m | Francis (reaction, mixed flow) |
| High head | above about 300 m | Pelton (impulse) |

The boundaries in that table differ by a few tens of meters from one text to another. What the board tests is the pairing: **high head, low flow, impulse; low head, high flow, reaction** (full treatment in Fluid Machineries, hydraulic turbines).

**Pumped storage.** A pumped-storage plant pumps water up to an upper reservoir during off-peak hours, using cheap base-load energy, and runs it back down through the same reversible pump-turbine at peak. It is a net consumer of energy (round-trip efficiency roughly 70 to 80 %) but it moves energy from low-value hours to high-value hours. That role is taken up again in [[P4C.7 Variable Load Problems]].

The Pantabangan-Masiway complex in Nueva Ecija (132 MW) is the local example the course opens with: it generates electricity and supplies irrigation water to the Central Luzon rice fields *(Mallare Deck 1, slides 6 to 9)*.

> [!example] Board-type example: hydroelectric output
> A hydroelectric plant has a net head of 50 m and a flow of 10 m³/s. The combined turbine-generator efficiency is 85 %. Find the electrical output.
>
> Given: $H = 50\ \text{m}$, $Q = 10\ \text{m}^3/\text{s}$, $\eta = 0.85$, $\rho = 1000\ \text{kg/m}^3$, $g = 9.81\ \text{m/s}^2$
>
> Water power: $P_{\text{water}} = \rho g Q H$
> $P_{\text{water}} = (1000\ \text{kg/m}^3)(9.81\ \text{m/s}^2)(10\ \text{m}^3/\text{s})(50\ \text{m})$
> $P_{\text{water}} = 4{,}905{,}000\ \text{W} = 4905\ \text{kW}$
>
> Electrical output: $P = \eta\,P_{\text{water}}$
> $P = (0.85)(4905\ \text{kW})$
> $P = 4169\ \text{kW}$

> [!success] Answer
> $\boxed{P \approx 4.17\ \text{MW}}$

### 4.3 Diesel power plant

![[9.1-03-diesel-power-plant.png|520]]
*Diesel power plant auxiliaries: fuel, air intake, exhaust and silencer, jacket-water cooling with cooling tower, lubrication, starting air. Agulan L1.0, slide 11.*

> [!info] Diesel power plant
> A **diesel power plant** uses a **diesel engine** (compression-ignition internal combustion engine) as prime mover, operating on the **Diesel cycle**. It can be brought on line quickly, which makes it suited to **peaking**, **emergency standby**, and supplying **isolated, off-grid** areas such as island grids.
> *(Agulan L1.0, slide 11; Mallare Deck 1, slide 14)*

Its components, auxiliary systems and performance sheet are in [[P4C.8 Diesel Power Plants]]; the air-standard Diesel cycle is in [[P2A.2 Gas Power Cycles]].

### 4.4 Gas turbine power plant

![[9.1-04-gas-turbine-plant.png|520]]
*Gas turbine plant with generator, steam turbine and HRSG (the arrangement is a combined-cycle block). Agulan L1.0, slide 12.*

> [!info] Gas turbine power plant
> A **gas turbine power plant** operates on the **Brayton cycle**. Ambient air is drawn in and compressed, mixed with fuel (usually natural gas) and burned in a combustion chamber at nearly constant pressure, and the hot, high-pressure gases expand through the gas turbine. Part of the turbine work drives the compressor; the rest drives the generator. Its rapid start-up suits it to **peaking** duty.
> *(Agulan L1.0, slide 12; Mallare Deck 1, slide 15)*

Full treatment: [[P4C.9 Gas Turbine Power Plants]] (plant) and [[P2A.2 Gas Power Cycles]] (Brayton cycle).

### 4.5 Combined cycle power plant

> [!info] Combined cycle power plant (CCPP)
> A **combined cycle power plant** couples two thermodynamic cycles. A **gas turbine (Brayton)** is the **topping cycle**. Its high-temperature exhaust passes through a **heat recovery steam generator (HRSG)** that raises steam for a **steam turbine (Rankine)**, the **bottoming cycle**.
> *(Mallare Deck 1, slide 16)*

The gain is easy to see with an energy balance. Let the gas turbine convert a fraction $\eta_G$ of the fuel heat $Q$ to work. It rejects $(1-\eta_G)Q$ in its exhaust. If all of that rejected heat is delivered to the steam cycle, which converts a fraction $\eta_S$ of it:

$W_{\text{total}} = \eta_G Q + \eta_S(1-\eta_G)Q$

$$\eta_{CC} = \eta_G + \eta_S - \eta_G\,\eta_S$$

That expression is an **upper bound**, because in a real HRSG the exhaust leaves the stack still well above ambient, so not all of $(1-\eta_G)Q$ reaches the steam. Even so, modern combined cycles exceed 55 to 60 % on the lower heating value, the highest of any fuel-fired plant.

> [!tip] Quick fact
> $\eta_{CC} = \eta_G + \eta_S - \eta_G\eta_S$, not $\eta_G + \eta_S$: the steam cycle works only on the heat the gas turbine rejects.

> [!example] Board-type example: combined-cycle efficiency
> A gas turbine with a thermal efficiency of 35 % exhausts into an HRSG serving a steam cycle of 30 % efficiency. Assuming all the gas turbine's rejected heat reaches the steam cycle, find the overall efficiency.
>
> $\eta_{CC} = \eta_G + \eta_S - \eta_G\eta_S$
> $\eta_{CC} = 0.35 + 0.30 - (0.35)(0.30)$
> $\eta_{CC} = 0.545$

> [!success] Answer
> $\boxed{\eta_{CC} = 54.5\ \%}$, higher than either cycle alone.

### 4.6 Nuclear power plant

![[9.1-05-nuclear-power-plant.png|640]]
*Nuclear power plant with a pressurized-water reactor: containment building, reactor vessel with uranium fuel and control rods, steam generators, turbine, generator, transformer, condenser and cooling tower. Agulan L1.0, slide 13.*

> [!info] Nuclear power plant
> A **nuclear power plant** functions like a conventional steam plant on the **Rankine cycle**, except that the heat source is **nuclear fission** (typically of uranium-235) in a **reactor core** instead of the combustion of fuel in a furnace.
> *(Agulan L1.0, slide 13; Mallare Deck 1, slide 17)*

**The fission energy scale.** One fission of a U-235 nucleus releases about **200 MeV** ($3.2\times10^{-11}$ J). One gram of U-235, completely fissioned, therefore releases about $8.2\times10^{10}$ J, close to **1 megawatt-day of heat per gram**. The same heat from coal at about 27 MJ/kg would need roughly 3 tonnes. That ratio is the whole economic case for nuclear power: very high capital cost, very low fuel cost.

> [!tip] Quick fact
> One U-235 fission releases about **200 MeV**; one gram fully fissioned releases close to **1 megawatt-day of heat**.

**The parts of a reactor.**

| Component | Function | Usual materials |
|---|---|---|
| Fuel | Fissile material that sustains the chain reaction | Uranium dioxide, enriched to about 3 to 5 % U-235 for light-water reactors; natural uranium in heavy-water reactors |
| Moderator | Slows fast fission neutrons to thermal speeds, where U-235 fission is far more probable | Light water, heavy water, graphite |
| Control rods | Absorb neutrons to control or shut down the chain reaction | Boron, cadmium, hafnium |
| Coolant | Carries heat from the core to the steam generator or turbine | Light water, heavy water, carbon dioxide, liquid sodium |
| Reflector | Returns escaping neutrons to the core | Graphite, beryllium, water |
| Shielding and containment | Protects personnel and the public from radiation | Concrete, steel, water |

**Reactor types the board names.**

| Type | Moderator | Coolant | Distinguishing feature |
|---|---|---|---|
| PWR (pressurized water) | Light water | Light water at about 15 MPa | Primary loop does not boil; steam raised in a separate steam generator |
| BWR (boiling water) | Light water | Light water | Water boils in the core; steam goes directly to the turbine |
| PHWR / CANDU | Heavy water | Heavy water | Burns natural (unenriched) uranium |
| GCR / AGR | Graphite | Carbon dioxide | Gas-cooled |
| FBR (fast breeder) | None | Liquid sodium | Fast neutrons; breeds more fissile material than it consumes |

The Bataan Nuclear Power Plant (Morong, Bataan), a Westinghouse PWR completed in 1984 at a cost of over US\$2.3 billion, was never commissioned. The deck presents it as a case study in site selection (it stands near Mount Natib, a caldera volcano) and in national energy policy *(Mallare Deck 1, slides 6 to 9)*.

### 4.7 Solar power plant

![[9.1-06-solar-tower-plant.jpg|520]]
*Concentrated solar power, central-receiver (tower) type with a heliostat field. Agulan L1.0, slide 15.*

> [!info] Solar power plant
> **Solar photovoltaic (PV)** plants convert sunlight directly into electricity in semiconductor cells by the **photovoltaic effect**.
>
> **Concentrated solar power (CSP)** plants use mirrors or lenses to concentrate sunlight from a large area onto a receiver, producing heat that drives a conventional thermal cycle, usually Rankine.
> *(Agulan L1.0, slide 15; Mallare Deck 1, slide 20)*

**The numbers the board uses.** Solar irradiance outside the atmosphere (the **solar constant**) is about $1361\ \text{W/m}^2$. At the ground on a clear day at noon it is about $1000\ \text{W/m}^2$, which is the **standard test condition** at which PV panels are rated (with a 25 °C cell temperature). The output of a PV array is

$$P = G\,A\,\eta_{PV}$$

where $G$ is the irradiance on the panel (W/m²), $A$ the panel area (m²) and $\eta_{PV}$ the module efficiency (typically 15 to 22 % for commercial silicon modules).

The Arayat and Mexico solar farms in Pampanga (115 MW and 42 MW) are the course's regional examples *(Mallare Deck 1, slides 6 to 9)*.

> [!tip] Quick fact
> Solar constant about $1361\ \text{W/m}^2$; at the ground on a clear day at noon about $1000\ \text{W/m}^2$, the PV standard test condition.

### 4.8 Wind power plant

![[9.1-07-wind-farm.jpg|480]]
*Horizontal-axis wind turbines. Agulan L1.0, slide 16.*

> [!info] Wind power plant
> A **wind power plant** converts the kinetic energy of wind into mechanical energy. The rotor blades are **airfoils**; aerodynamic lift and drag turn the rotor, which drives a generator.
> *(Agulan L1.0, slide 16; Mallare Deck 1, slide 21)*

**Power in the wind.** Air of density $\rho$ crossing the rotor's swept area $A$ at speed $V$ has a mass flow $\dot m = \rho A V$ and carries kinetic energy $\tfrac12 V^2$ per unit mass. The power in the wind is therefore

$$P_{\text{wind}} = \tfrac12\,\dot m\,V^2 = \tfrac12\,\rho A V^3$$

Two consequences follow directly. Power goes as the **cube of wind speed**, so a site with 20 % higher mean speed yields about 73 % more energy ($1.2^3 = 1.728$). Power goes as the **square of rotor diameter**, since $A = \pi D^2/4$.

> [!info] Power coefficient and the Betz limit
> The **power coefficient** $C_p$ is the fraction of the wind's power that the rotor extracts: $P_{\text{rotor}} = C_p\,\tfrac12\rho A V^3$.
>
> The **Betz limit** is the theoretical maximum, $C_{p,\max} = 16/27 \approx 0.593$. A rotor cannot extract all the kinetic energy, because the air must keep moving to leave the rotor; the optimum slows the far wake to one third of the free-stream speed. Modern large turbines reach $C_p$ of about 0.45 to 0.50.
>
> Formula: $C_{p,\max} = \dfrac{16}{27} = 0.593$
> Units: dimensionless

> [!example] Board-type example: wind turbine output
> A horizontal-axis wind turbine has an 80 m rotor diameter and operates in a 10 m/s wind. Air density is 1.225 kg/m³ and the power coefficient is 0.40. Find (a) the power in the wind, (b) the rotor power, and (c) the maximum possible power by the Betz limit.
>
> Swept area: $A = \dfrac{\pi D^2}{4}$
> $A = \dfrac{\pi (80\ \text{m})^2}{4}$
> $A = 5026.5\ \text{m}^2$
>
> (a) $P_{\text{wind}} = \tfrac12\rho A V^3$
> $P_{\text{wind}} = \tfrac12(1.225\ \text{kg/m}^3)(5026.5\ \text{m}^2)(10\ \text{m/s})^3$
> $P_{\text{wind}} = 3{,}078{,}760\ \text{W} = 3.079\ \text{MW}$
>
> (b) $P = C_p\,P_{\text{wind}}$
> $P = (0.40)(3.079\ \text{MW})$
> $P = 1.232\ \text{MW}$
>
> (c) $P_{\text{Betz}} = \tfrac{16}{27}\,P_{\text{wind}}$
> $P_{\text{Betz}} = (0.5926)(3.079\ \text{MW})$
> $P_{\text{Betz}} = 1.824\ \text{MW}$

> [!success] Answer
> $\boxed{P_{\text{wind}} = 3.08\ \text{MW},\quad P = 1.23\ \text{MW},\quad P_{\text{Betz}} = 1.82\ \text{MW}}$

> [!tip] Quick fact
> Wind power goes as $V^3$ and $D^2$: doubling the diameter quadruples the power; doubling the speed multiplies it by eight.

### 4.9 Tidal and wave power plant

![[9.1-08-tidal-barrage.png|480]]
*Tidal barrage: sluice gates admit the incoming tide to the basin; the head between basin and ocean drives a turbine in the barrage tunnel. Agulan L1.0, slide 17.*

![[9.1-09-tidal-flow-directions.png|200]]
*Flow through the barrage turbine on the incoming and outgoing tide. Agulan L1.0, slide 17.*

> [!info] Tidal power plant
> A **tidal power plant** harnesses the natural rise and fall of ocean tides. A **tidal barrage** is a dam across an estuary or bay that uses the potential energy of the water-level difference between the basin and the sea. A **tidal stream generator** captures the kinetic energy of tidal currents, working like an underwater wind turbine.
> *(Agulan L1.0, slide 17; Mallare Deck 1, slide 22)*

> [!info] Wave power
> **Wave power** captures the energy of wind-driven surface waves (for example with oscillating water columns or floating point absorbers). It is distinct from tidal power, which is driven by the gravitational pull of the moon and sun.

> [!tip] Quick fact
> Seawater density is about **1025 kg/m³**, not 1000, in tidal and OTEC problems.

**Energy of a barrage per tide.** Treat the basin as a vertical-sided tank of surface area $A$ filled to a tidal range $h$. The mass of water is $\rho A h$, and its center of mass is $h/2$ above the low-water level. Emptying it through the turbines releases, at most,

$$E = (\rho A h)\,g\,\frac{h}{2} = \tfrac12\,\rho g A h^2$$

per emptying. The energy goes as the **square of the tidal range**, which is why only sites with ranges of several meters are worth developing. The real yield is lower, because turbines need a minimum head to run and the basin cannot be drained completely during one ebb.

> [!example] Board-type example: tidal barrage
> A tidal basin has a surface area of 5 km² and a tidal range of 4 m. Seawater density is 1025 kg/m³. Find the maximum energy available per emptying, and the average power if the basin is emptied once per tidal cycle of 12.42 h.
>
> $E = \tfrac12\rho g A h^2$
> $E = \tfrac12(1025\ \text{kg/m}^3)(9.81\ \text{m/s}^2)(5\times10^6\ \text{m}^2)(4\ \text{m})^2$
> $E = 4.022\times10^{11}\ \text{J}$
> $E = \dfrac{4.022\times10^{11}\ \text{J}}{3.6\times10^6\ \text{J/kWh}} = 111{,}725\ \text{kWh}$
>
> $P_{\text{avg}} = \dfrac{E}{t}$
> $P_{\text{avg}} = \dfrac{4.022\times10^{11}\ \text{J}}{(12.42\ \text{h})(3600\ \text{s/h})}$
> $P_{\text{avg}} = 9.0\times10^{6}\ \text{W}$

> [!success] Answer
> $\boxed{E \approx 1.12\times10^{5}\ \text{kWh per emptying},\quad P_{\text{avg}} \approx 9.0\ \text{MW}}$

### 4.10 Ocean thermal energy conversion (OTEC)

![[9.1-10-otec-plant.png|520]]
*Onshore OTEC plant with warm surface-water and cold deep-water pipes, and secondary uses (desalination, district cooling, aquaculture). Agulan L1.0, slide 18.*

> [!info] Ocean thermal energy conversion (OTEC)
> **OTEC** exploits the temperature difference between warm surface seawater and cold deep seawater. It usually operates a **closed-loop organic Rankine cycle** with a low-boiling-point working fluid such as **ammonia**: warm surface water evaporates the ammonia, the vapor drives a turbine, and cold water pumped from depth condenses it.
> *(Agulan L1.0, slide 18; Mallare Deck 1, slide 24)*

**Why OTEC efficiency is so low.** The usable gradient in the tropics is only about 20 to 25 °C (surface water near 26 to 28 °C, deep water near 4 to 5 °C at about 1000 m depth). The Carnot ceiling between those temperatures is small, and the real plant must also pay for pumping enormous flows of cold water up from depth.

> [!tip] Quick fact
> The Carnot limit takes **absolute** temperatures: $1 - 278.15/299.15$, not $1 - 5/26$.

> [!example] Board-type example: OTEC Carnot limit
> Surface water is at 26 °C and deep water at 5 °C. Find the maximum possible efficiency of an OTEC plant.
>
> $T_H = 26 + 273.15 = 299.15\ \text{K}$
> $T_L = 5 + 273.15 = 278.15\ \text{K}$
>
> $\eta_C = 1 - \dfrac{T_L}{T_H}$
> $\eta_C = 1 - \dfrac{278.15\ \text{K}}{299.15\ \text{K}}$
> $\eta_C = 0.0702$

> [!success] Answer
> $\boxed{\eta_{C} \approx 7.0\ \%}$. Net efficiencies of real OTEC plants, after cold-water pumping, are about 2 to 3 %.

### 4.11 Biomass power plant

![[9.1-11-biomass-gasification-plant.png|520]]
*Biomass gasification plant: hopper, gasifier, gas cooler, gas reformulator, gas holder, flare, gas engine. Agulan L1.0, slide 19.*

> [!info] Biomass power plant
> A **biomass power plant** generates power from organic matter (wood, agricultural residues such as rice husk and bagasse, animal waste). There are three routes:
>
> **Direct combustion:** the biomass is burned in a boiler and the steam drives a turbine on a Rankine cycle.
> **Gasification:** the biomass is partially oxidized to a combustible **producer gas** (CO, H₂, CH₄) that fuels a gas engine or gas turbine; this is the arrangement in the slide.
> **Anaerobic digestion:** bacteria convert wet waste to **biogas** (mostly methane and carbon dioxide), burned in a gas engine.
> *(Agulan L1.0, slide 19; Mallare Deck 1, slide 23)*

Biomass counts as renewable only when the harvested material is regrown, so that the carbon released on burning is taken up again. Sugar mills that burn their own bagasse to raise process steam and electricity (cogeneration) are the most common Philippine example.

### 4.12 Geothermal power plant

![[9.1-12-geothermal-plant.jpg|560]]
*Geothermal field with steam-gathering pipelines and a power station. Agulan L1.0, slide 20.*

> [!info] Geothermal power plant
> A **geothermal power plant** uses heat from the earth's crust. Depending on the temperature and state of the geothermal fluid, it operates as one of three types:
>
> **Dry steam:** steam from the well goes directly to the turbine.
> **Flash steam:** high-pressure hot water from the well is **flashed** to steam by a drop in pressure in a separator; the steam drives the turbine and the remaining brine is reinjected.
> **Binary cycle:** lower-temperature geothermal fluid heats a secondary working fluid with a lower boiling point (an **organic Rankine cycle**) in a heat exchanger; the geothermal fluid never touches the turbine.
> *(Agulan L1.0, slide 20; Mallare Deck 1, slide 19)*

The Philippines is one of the world's largest geothermal producers, with fields at Tiwi (Albay), Mak-Ban (Laguna and Batangas), Tongonan (Leyte) and Palinpinon (Negros Oriental). The flash process is a throttling process ($h$ constant) followed by separation, so its analysis uses exactly the steam-table skills of [[P1.3 Properties of Pure Compressible Substances]].

---

## 5. Comparing the plant types

The board asks comparison questions in words: which plant has the lowest running cost, the quickest start, the highest efficiency. The table gathers the usual answers. Efficiencies are typical ranges, fuel-to-electricity (or resource-to-electricity for hydro and wind), not design limits.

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

**How to read the table.** Plants with **high capital cost and low fuel cost** (nuclear, coal, hydro, geothermal) are run as many hours as possible, so they take the **base load**; their fixed charges are spread over many kilowatt-hours. Plants with **low capital cost and high fuel cost** (diesel, open-cycle gas turbine) are run only when needed, so they take the **peak**. This is the economic logic behind the load-division method of [[P4C.7 Variable Load Problems]].

> [!tip] Quick fact
> - High capital cost, low fuel cost (nuclear, coal, hydro, geothermal): **base load**.
> - Low capital cost, high fuel cost (diesel, open-cycle gas turbine): **peak load**.

---

## 6. Self-checks

> [!question]- 1. A slide lists hydraulic energy as non-renewable because hydro is a "conventional" source. What is wrong with that?
> > [!success]- Answer
> > "Conventional" describes the maturity of the technology; "renewable" describes whether the source is replenished. Hydro is replenished by the hydrologic cycle, so it is renewable, and it is also conventional. Nuclear is the opposite pairing: conventional but non-renewable.

> [!question]- 2. Which part of a power plant is the prime mover, and why is the generator not one?
> > [!success]- Answer
> > The prime mover converts the primary energy source (heat, water head, wind) into shaft work: turbine or engine. The generator only converts shaft work into electrical energy; it needs a prime mover to drive it.

> [!question]- 3. A wind site's mean speed rises from 6 m/s to 7.5 m/s. By what factor does the available wind power rise?
> > [!success]- Answer
> > $P \propto V^3$, so $(7.5/6)^3 = 1.25^3 = 1.95$. The power nearly doubles for a 25 % increase in speed.

> [!question]- 4. Why can no wind turbine exceed $C_p = 0.593$?
> > [!success]- Answer
> > Extracting all the kinetic energy would bring the air to rest at the rotor, and then no air could flow through it. The optimum slows the far wake to one third of the free-stream speed, which gives $C_{p,\max} = 16/27$ (the Betz limit).

> [!question]- 5. Why do nuclear and coal plants carry base load while diesel and open-cycle gas turbines carry peak load?
> > [!success]- Answer
> > Nuclear and coal plants have high capital cost and low fuel cost, so they should run as many hours as possible to spread fixed charges; they also start slowly. Diesel and open-cycle gas turbines are cheap to build but expensive to fuel, and start quickly, so they run only during the peak.

> [!question]- 6. A tidal barrage site has twice the tidal range of another with the same basin area. How much more energy does it give per tide?
> > [!success]- Answer
> > $E = \tfrac12\rho g A h^2$, so doubling $h$ gives four times the energy.

> [!question]- 7. In a BWR the steam goes directly from the reactor to the turbine. What does the PWR do instead, and why?
> > [!success]- Answer
> > The PWR keeps its primary coolant at about 15 MPa so that it does not boil, and raises steam in a separate steam generator. The turbine loop is then isolated from the radioactive primary coolant.

---

## Appendix A. Formula sheet

| Quantity | Relation | Symbols and units |
|---|---|---|
| Overall plant efficiency | $\eta_{\text{overall}} = \eta_{\text{comb}}\,\eta_{\text{boiler}}\,\eta_{\text{cycle}}\,\eta_{\text{mech}}\,\eta_{\text{gen}}$ | each a fraction |
| Hydraulic power | $P = \rho g Q H\,\eta_t\,\eta_g$ | $\rho$ kg/m³, $Q$ m³/s, $H$ net head m, $P$ W |
| Net head | $H = H_{\text{gross}} - h_L$ | m |
| Wind power | $P = C_p\,\tfrac12\rho A V^3$, $A = \pi D^2/4$ | $\rho$ kg/m³, $V$ m/s, $P$ W |
| Betz limit | $C_{p,\max} = 16/27 = 0.593$ | dimensionless |
| PV output | $P = G A \eta_{PV}$ | $G$ W/m², $A$ m² |
| Tidal barrage energy | $E = \tfrac12\rho g A h^2$ per emptying | $A$ basin area m², $h$ tidal range m, $E$ J |
| Carnot limit (OTEC, any heat engine) | $\eta_C = 1 - T_L/T_H$ | $T$ in K |
| Combined cycle (upper bound) | $\eta_{CC} = \eta_G + \eta_S - \eta_G\eta_S$ | fractions |
| Fission energy | about 200 MeV per U-235 fission; about 1 MW·day of heat per gram | |
| Electrical power | $P = VI$ (DC); $P = \sqrt3\,V_L I_L\cos\phi$ (3-phase) | V, A, W |

## Appendix B. Board traps

1. **Renewable is not the same as non-conventional.** Hydro is conventional and renewable.
2. **The generator is not the prime mover.** The prime mover names the plant.
3. **Wind power goes as $V^3$ and $D^2$.** A question that doubles the diameter quadruples the power; one that doubles the speed multiplies it by eight.
4. **Use net head, not gross head,** in $P = \rho g Q H$, unless the problem says the losses are negligible.
5. **Absolute temperatures in the Carnot limit.** $1 - 5/26$ is not the OTEC ceiling; $1 - 278.15/299.15$ is.
6. **Seawater density** is about 1025 kg/m³, not 1000, in tidal and OTEC problems.
7. **Combined-cycle efficiency is not $\eta_G + \eta_S$.** The steam cycle works only on the gas turbine's rejected heat, so subtract $\eta_G\eta_S$.
8. **"Nuclear plants use fusion"** is a common distractor. All commercial reactors use fission.

## Appendix C. Source index

**Agulan, Lesson 1.0 Introduction to Power Plant (31 slides)**

| Slides | Content | Where it landed |
|---|---|---|
| 1 | Title | not used (title) |
| 2 | Midterm topic list | [[P4C.0 Course Overview]] |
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
| 21-26 | Review of thermodynamic principles | [[P1.3 Properties of Pure Compressible Substances]] (lecture additions section) |
| 27 | Laws of thermodynamics | [[P1.2 Temperature and the Zeroth Law]], [[P1.5 Energy, Work, Heat, and the First Law for Closed Systems]], [[P1.7 The Second Law of Thermodynamics]], [[P1.8 Entropy]] |
| 28-31 | Vapor power cycles | [[P2A.3 Vapor and Combined Power Cycles]] |

**Agulan, Lesson 1.0 Problem Solving handout (12 pp.)**

| Pages | Content | Where it landed |
|---|---|---|
| 1-2 | Objectives, introduction, classification, sources and types of energy | Sections 1 to 4 |
| 2-4 | Review of thermodynamic principles | [[P1.3 Properties of Pure Compressible Substances]] |
| 4-12 | Vapor power cycles and problems | [[P2A.3 Vapor and Combined Power Cycles]] |

**Mallare, 01 Introduction to Power Plant Engineering v1.3, slides 1-24**

| Slides | Content | Where it landed |
|---|---|---|
| 1-11 | Title, why study power plants, industrial revolution, Central Luzon plants, grading and final project | Appendix D; local examples in 4.2, 4.6, 4.7 |
| 12 | Classification into non-renewable (conventional) and renewable | Section 3, Section 4 |
| 13-17 | Steam, diesel, gas turbine, combined cycle, nuclear | 4.1, 4.3, 4.4, 4.5, 4.6 |
| 18-24 | Hydro, geothermal, solar, wind, tidal, biomass, OTEC | 4.2, 4.12, 4.7, 4.8, 4.9, 4.11, 4.10 |

## Appendix D. Course context (Mallare Deck 1, slides 2 to 10)

**Why study power plants.** Every light switch and air conditioner traces back to a power plant; in Luzon, the Sual (Pangasinan) and Masinloc (Zambales) coal plants are examples. Power plant engineering draws on nearly every earlier mechanical engineering subject at once *(slide 2)*.

**From muscle to machine.** Before the 18th century, useful energy came from human and animal muscle, wind and water. The steam engine made the Industrial Revolution possible. Factories first generated their own mechanical power; centralized electricity generation followed in the late 19th century, with Edison's Pearl Street Station (1882) as the usual starting point *(slides 3 to 5)*.

**Powering Central Luzon** *(slides 6 to 9)*:

| Plant | Location | Type | Capacity as given in the deck |
|---|---|---|---|
| Pantabangan-Masiway | Nueva Ecija | Hydroelectric, with irrigation | 132 MW |
| Limay and Mariveles | Bataan | Coal-fired, circulating fluidized bed | 600 MW each |
| Arayat and Mexico solar farms | Pampanga | Solar PV | 115 MW and 42 MW |
| Bataan Nuclear Power Plant | Morong, Bataan | PWR, never commissioned | |

**Final project** *(slide 10)*. Model an assigned power plant cycle, establish baseline manual calculations, simulate the same cycle in DWSIM, and analyze the variance between the two. Deliverables: the `.dwsim` file, a formal report, the manual calculations, and an oral presentation. Grading: quizzes 40 %, problem sets 30 %, exam or final project 30 %; passing grade 70 %. The ordering is deliberate: the hand calculation is the reference against which the simulation is checked.

---

[^nuc-heat]: The slide reads "Nuclear Energy produces heat by fission on nuclei, which is generated by heat engines." The heat is generated by fission in the reactor; the heat engine (steam turbine) is what converts that heat to work. The wording above states the direction correctly.

[^fusion]: The slide says fusion is not used "because fusion cannot be controlled." Controlled fusion reactions have been produced in experimental devices (tokamaks, and inertial-confinement experiments that have reached target energy gain above one), but no fusion device yet delivers net electrical energy to a grid. The practical conclusion on the slide, that every operating nuclear plant is a fission plant, is correct.

[^nuc-largest]: The slide calls nuclear "the world's largest source of emission-free energy." That wording comes from the United States, where it is true. Worldwide, hydropower produces more low-carbon electricity than nuclear; nuclear is second.

[^chem]: The slide defines the chemical reaction behind chemical energy as "a process of oxidation." That is true of combustion, the reaction that matters in fuel-fired plants, but chemical energy in general is released by any exothermic reaction.

[^elec]: The slide's definition ("the power an atom's charged particles have to cause an action or move an object") is not a usable engineering definition. Electrical energy is the energy delivered by charge moving through a potential difference, $E = VIt$.

[^hydro-renew]: The slide lists "Hydraulic Energy" under non-renewable sources, and slide 8 labels the conventional group (which includes hydroelectric plants) "Non-renewable Energy." Hydraulic energy is renewable: it is replenished continuously by evaporation and rainfall. Hydro belongs to the conventional group because the technology is mature, not because it is exhausted. Nuclear fuel, which the slide does not list, is the non-renewable source that belongs here alongside fossil fuels.
