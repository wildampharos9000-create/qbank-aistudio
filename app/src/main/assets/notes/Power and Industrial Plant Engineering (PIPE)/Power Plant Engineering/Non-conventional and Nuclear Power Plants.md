---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Nonconventional & nuclear energy"
subtopic:
  - Non-conventional energy sources
  - Solar power plants
  - Wind power plants
  - Tidal and wave energy
  - Ocean thermal energy conversion
  - Magnetohydrodynamic power plants
  - Biomass power plants
  - Nuclear power plants
concepts:
  - Renewable (non-conventional) sources and plants
  - Solar energy at the earth's surface; photovoltaic cells; solar collectors; solar thermal plants
  - Thermoelectric and thermionic converters
  - Wind energy; parts and types of wind turbines; kinetic power of the wind; aerodynamic efficiency; Betz limit
  - Tidal barrage; simple and modulated single-pool systems; wave energy
  - OTEC open (Claude) and closed (Anderson) cycles
  - MHD generator, open and closed cycles
  - Biomass sources and conversion processes
  - Nuclear power plant components; PWR, BWR, gas-cooled, liquid-metal and fast breeder reactors
sources:
  - "Agulan, Lesson 9.0 Non-conventional Power Plant (107 slides)"
  - "Agulan, Lesson 9.0 Non-conventional Power Plant Problem Solving handout (21 pages, problems 1-9)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 13 Non-Conventional Power Plant: pp. 565-566"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 14 Nuclear Power Plant: pp. 573-575"
status: unread
board-subject: PIPE
tags:
  - Nonconventional-and-nuclear-energy
  - Solar
  - Wind
  - OTEC
  - Nuclear
semester: 4th Year - 1st Semester
needs:
  - "[[Nuclear Chemistry and Radiochemistry]]"
  - "[[Steam Power Plant Layout, Circuits and Components]]"
---

# Non-conventional and nuclear power plants

> [!abstract] Overview
> - **Non-conventional (renewable) sources** and the six non-conventional plants of the lesson.
> - **Solar:** solar energy at the earth's surface; photovoltaic plants and cells; thermoelectric and thermionic converters; solar collectors and water heaters; solar thermal plants (parabolic trough, dish, tower).
> - **Wind:** the wind turbine and its parts; horizontal- and vertical-axis rotors; types of windmill; the kinetic power of the wind, aerodynamic efficiency and the Betz limit.
> - **Ocean mechanical energy:** tidal barrages, the simple and modulated single-pool systems, and wave energy.
> - **Ocean thermal energy conversion (OTEC):** open (Claude) and closed (Anderson) cycles.
> - **Magnetohydrodynamic (MHD) plants** and **biomass plants.**
> - **Nuclear power plants:** components and reactor types, from the reviewer.
> - **Worked examples and solving guide:** all nine problems of the Lesson 9.0 handout plus a nuclear plant heat-balance example, a 3-minute board solving guide, and Appendices A to C.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 9.0 Non-conventional Power Plant* (NEUST ME 414, 107 slides; cited as Agulan L9.0) and its *Problem Solving* handout (21 pages, problems 1 to 9; cited as Agulan L9.0 PS); Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 13 *Non-Conventional Power Plant*, pp. 565 to 566, and Chapter 14 *Nuclear Power Plant*, pp. 573 to 575 (cited as Capote & Mandawe). Each plant type is introduced briefly in [[Introduction to Power Plants#4. Classification of power plants]]; this pack is the full treatment. Geothermal power has its own pack, [[Geothermal Power Plants]]; MHD and thermionic topping of steam plants are in [[Combined Cycle Power Plants]].

**How to read this pack.** Sections 1 to 8 cover plant hardware and classification, from which the board draws many one-line theory questions. Section 9 works through the ten calculation examples, which rely on five core tools: an **energy balance on a solar collector**, the **kinetic power of a moving fluid** ($\tfrac12\rho A V^3$), the **potential energy of water** raised or lowered ($\rho g A \int y\,dy$), the **flash and Rankine analyses** met in [[Geothermal Power Plants]], and a **reactor-to-condenser heat balance**.

**Assumed background.** Nuclear binding energy and fission kinetics from [[Nuclear Chemistry and Radiochemistry]]; Rankine steam cycles and condensers from [[Steam Power Plant Layout, Circuits and Components]]; flashing and binary cycles from [[Geothermal Power Plants]] and [[Vapor and Combined Power Cycles]]; and the ideal-gas relation for air density.

---

## 1. Non-conventional (renewable) sources of energy

Unlike coal, oil, or uranium, which sit concentrated in mines or tanks and feed a single high-temperature furnace, non-conventional sources arrive as **dispersed, low-density energy flows** across the earth's surface: sunlight, moving air, ocean tides and waves, ocean temperature gradients, and growing biomass. Capturing them requires large physical footprints, such as acres of glass panels, tall rotor towers, coastal barrages, or long deep-water pipes. Collector area, swept area, and conversion efficiency therefore govern plant sizing.

> [!info] Non-conventional (renewable) sources of energy
> Sources that are **continuously produced in nature and are not exhaustible**: solar energy, wind energy, geothermal energy, ocean energy (tidal, wave and ocean thermal), and biomass energy such as biogas *(Agulan L9.0, slide 4; Agulan L9.0 PS, p. 1)*. All energy resources based on fossil fuels are limited and will be exhausted; the long-term option for energy supply lies with the non-conventional sources *(Agulan L9.0, slide 4)*.

The "conventional versus non-conventional" axis is about **maturity of use**, and "renewable versus non-renewable" is about **replenishment**. The two do not coincide: large hydro is conventional and renewable, while nuclear fission is conventional and non-renewable ([[Introduction to Power Plants#3. Sources of energy]]).[^nuc-renew]

![[9.13-00-nonconventional-energy-overview.webp|560]]
*Energy conversion pathways across the six non-conventional power plants and conventional nuclear fission: primary source, conversion mechanism, and plant output.*

The six **non-conventional power plants** covered in this lesson are the solar power plant, the wind power plant, the tidal power plant, the ocean thermal energy conversion (OTEC) plant, the magnetohydrodynamic (MHD) power plant, and the biomass power plant *(Agulan L9.0, slide 7; Agulan L9.0 PS, p. 1)*. Capote & Mandawe also list the thermionic converter, the **fuel cell**, and the **low thermal head plant** (their name for OTEC) among non-conventional sources *(Capote & Mandawe p. 566)*.

> [!tip] Quick fact
> - "Non-conventional" refers to maturity of technology; "renewable" refers to continuous natural replenishment.
> - Nuclear fission is **conventional and non-renewable**; large hydro is **conventional and renewable**.

---

## 2. Solar power plants

Solar hardware splits into two distinct physical footprints: flat or tilted semiconductor panels bolted to roofs and racks with no moving fluid, and fields of curved mirrors that track the sun to boil water or heat oil in a central pipe or tower.

> [!info] Solar power plant
> The conversion of the energy of the sun's radiation to useful work *(Capote & Mandawe p. 565)*. There are two kinds of installation *(Agulan L9.0, slide 8; Agulan L9.0 PS, p. 2)*:
>
> 1. **Photovoltaic (PV) plants:** solar radiation is converted **directly into electricity** by panels of photovoltaic cells.
> 2. **Solar thermal plants:** the heat of solar radiation, usually concentrated by mirrors (heliostats in a tower plant), raises steam that drives a turbine and generator.

### 2.1 Solar energy received at the earth's surface

Sunlight arrives at the top of the atmosphere as nearly parallel electromagnetic radiation carrying roughly **1.361 kW/m²** on a surface facing the sun directly. As that beam travels through air, clouds and water vapor, part of it is absorbed or scattered, so a clear-sky noon surface on the ground receives only about **1.0 kW/m²**. In solar thermal water heaters, that incident energy warms water inside black-painted absorber tubes under glass, and the layout must prevent the hot water from draining its heat back to the cold night sky.

The reviewer writes the fraction lost in the atmosphere as an "atmospheric interference" $i$ *(Capote & Mandawe p. 565; Agulan L9.0 PS, p. 7)*.

> [!info] Solar energy received by a collector
> Formula: $E_s = Q_s(1 - i)A$
>
> $Q_s$ = solar energy without atmospheric interference, given as 1200 kcal/h·m² (1.396 kW/m²);[^solar-const] $i$ = atmospheric interference, a fraction; $A$ = collector area, m².
>
> Example: $A = 10\ \text{m}^2$, $i = 0.30$: $E_s = (1.396)(0.70)(10) = 9.77$ kW.

> [!info] Energy balance on a solar collector
> The solar energy falling on the collector goes into heating the working fluid, into raising the fluid when it leaves higher than it enters, and into thermal losses to the surroundings *(Capote & Mandawe p. 565; Agulan L9.0 PS, p. 7)*:
>
> Formula: $Q_{sun} = Q_w + PE + Q_{loss}$, $\qquad Q_w = \dot m c_p (t_o - t_i)$, $\qquad PE = \dot m g H$

**Types of solar collectors** *(Agulan L9.0 PS, p. 7; Capote & Mandawe p. 565)*: **flat-plate collectors** absorb both direct and diffuse radiation on a flat absorber plate without concentration and reach about 60 to 100 °C; **focusing or concentrating collectors** use mirrors or lenses to focus the direct beam on a smaller receiver and reach several hundred degrees, though they must track the sun.

**Applications of solar energy** *(Agulan L9.0 PS, p. 2)* include solar water heating systems, solar space heating (hot-air and hot-water), and solar space cooling. In a **natural circulation (thermosiphon)** water heater, the storage tank sits physically above the collector so warm, lower-density water rises into the tank by buoyancy without a pump; circulation stops at night, and auxiliary heating may be needed. In a **forced circulation** water heater, a pump circulates the water so the tank can sit below the collector, and a **check valve** prevents reverse flow and night-time heat loss through the cold collector.

> [!tip] Quick fact
> - Clear-sky noon solar irradiance at ground level is about **1.0 kW/m²**; the reviewer's outer-atmosphere constant $Q_s$ is **1200 kcal/h·m² (1.396 kW/m²)**.
> - Thermosiphon systems place the tank **above** the collector; forced systems use a **check valve** to stop reverse night-time cooling.

### 2.2 Photovoltaic power plants

A photovoltaic module is a thin dark-blue or black glass-faced slab framed in aluminum, mounted stationary on a roof or rack with zero rotating machinery. Inside, ultra-thin silicon wafers doped on opposite sides sit sandwiched between a transparent top grid and a solid metal back contact; when sunlight strikes the wafer, current flows out through DC cables to an inverter box.

> [!info] Photovoltaic (PV) device, solar cell
> A device that **converts solar energy directly into electrical energy** *(Agulan L9.0, slide 9)*. When sunlight falls on a bi-layer semiconductor device (an n-type layer over a p-type layer), the absorbed photons free electrons, and the junction between the layers separates the electrons from the holes so that a **potential difference** forms. That voltage drives a current in an external circuit *(Agulan L9.0, slide 11)*.
>
> PV materials *(Agulan L9.0, slide 9; Agulan L9.0 PS, p. 2)*: **single-crystal silicon**, the most widely used and most developed; **cadmium sulfide (CdS)**; and **gallium arsenide (GaAs)**.[^pv-devices]

![[9.13-02-pv-cell.webp|440]]
*Inside a photovoltaic cell: glass, n-type and p-type semiconductor layers and the junction; light frees electrons, which flow through the external circuit. Agulan L9.0, slide 12.*

A **PV power plant** connects arrays of panels through combiner (conjunction) boxes to an **inverter**, which converts the cells' direct current to alternating current, then through the distribution board, meter and transformer to the grid.

![[9.13-01-photovoltaic-power-plant.webp|560]]
*Photovoltaic power plant: solar panels, conjunction boxes, inverter, AC collector panel, distribution board, transformer, meter and grid, with a monitoring system. Agulan L9.0, slide 10.*

**Advantages of PV electricity** *(Agulan L9.0, slide 20; Agulan L9.0 PS, p. 4)*: the resource is renewable and abundant, operation produces no pollution, panels work well in remote areas where extending the grid is too expensive, and modules run for many years with little maintenance after installation.

**Disadvantages of PV electricity** *(Agulan L9.0, slide 21; Agulan L9.0 PS, p. 4)*: upfront capital cost is high, output varies daily and seasonally with cloud cover and sun angle, cells generate DC that loses 4 to 12 % during inversion to AC for the grid, and utility-scale arrays require large land areas.

> [!tip] Quick fact
> - PV cells produce **DC**; the inverter converts DC to AC with typical losses of **4 to 12 %**.
> - PV stores energy in **batteries**; solar thermal tower plants store energy cheaply as **heat in molten salt**.

### 2.3 Thermoelectric and thermionic converters

Both thermoelectric and thermionic converters are compact solid-state or vacuum-tube heat engines with no pistons or turbines. A thermoelectric module is built as a flat ceramic sandwich packed with tiny semiconductor pillars bridging a hot plate and a cool heat sink, whereas a thermionic converter resembles a sealed metal-and-ceramic vacuum capsule whose inner emitter electrode is heated until electrons boil off across a narrow gap to a cooler collector plate.

> [!info] Thermoelectric effect
> The **direct conversion of a temperature difference into an electric voltage**, and the reverse. A thermoelectric device (p- and n-type elements between a hot side and a cold side) creates a voltage when its two sides are at different temperatures (the Seebeck effect); conversely, a voltage applied to it creates a temperature difference (the Peltier effect). At the atomic scale, the temperature gradient makes the charge carriers diffuse from the hot side to the cold side. Because the direction of heating and cooling follows the polarity of the applied voltage, thermoelectric devices also serve as **temperature controllers** *(Agulan L9.0, slide 13; Agulan L9.0 PS, p. 3)*.

![[9.13-03-thermoelectric-generator.webp|300]]
*Thermoelectric generator: n- and p-type elements between a heat source and a cool side drive a current through the load. Agulan L9.0, slide 14.*

> [!info] Thermionic converter
> A **hot electrode (emitter)** that thermionically emits electrons over a potential-energy barrier to a **cooler electrode (collector)** so that electrical power flows through an external load. **Cesium vapor** is used to adjust the electrode work functions and to supply positive ions that neutralize the electron space charge in the gap *(Agulan L9.0, slide 16; Agulan L9.0 PS, p. 3)*.

![[9.13-04-thermionic-converter.webp|460]]
*Thermionic converter: heat from the hot reservoir to the emitter; electrons cross the interelectrode space to the collector and return through the load; the collector rejects heat to the sink. Agulan L9.0, slide 18.*

> [!tip] Quick fact
> - **Seebeck effect:** temperature difference produces voltage. **Peltier effect:** applied voltage produces heating or cooling.
> - **Thermionic converter:** uses **cesium vapor** to adjust electrode work functions and neutralize space charge.

### 2.4 Solar thermal power plants

Unlike PV panels, a solar thermal plant resembles a conventional steam power station preceded by an outdoor mirror field. Long rows of curved troughs, individual tracking dishes, or hundreds of flat ground mirrors concentrate direct sunlight onto a fluid receiver, heating synthetic oil or molten salt to several hundred degrees Celsius to boil steam for a turbine-generator.

> [!info] Solar thermal power plant
> A plant that uses the sun's rays to **heat a fluid**, from which a heat-transfer system raises **steam**; the steam drives a **turbine** coupled to a conventional generator *(Agulan L9.0, slide 22; Agulan L9.0 PS, p. 4)*.
>
> Energy conversion: $\text{solar energy} \rightarrow \text{steam turbine (mechanical energy)} \rightarrow \text{generator (electrical energy)}$ *(Agulan L9.0, slide 24)*.

The three main types *(Agulan L9.0, slides 22 to 33; Agulan L9.0 PS, pp. 5 to 6)*:

> [!info] Parabolic trough
> Long rectangular, curved (U-shaped) mirrors, tilted toward the sun, focus sunlight on a **pipe along the focal line** of the trough. The pipe carries **oil**, which is heated and then boils water in a conventional steam generator. The trough is usually aligned **north-south** and rotated to track the sun across the sky *(Agulan L9.0, slide 25)*.

![[9.13-05-parabolic-trough-plant.webp|520]]
*Parabolic trough plant: the troughs heat the oil, which raises steam for the turbine; thermal storage tanks and the condenser complete the plant. Agulan L9.0, slide 23.*

> [!info] Solar dish (parabolic dish)
> A mirrored dish, like a very large satellite dish, concentrates the sun's heat on a **receiver at its focus**, which heats the working fluid of an **engine** mounted there (usually a Stirling engine). The engine drives a generator or alternator *(Agulan L9.0, slide 28)*.

![[9.13-06-parabolic-dish.webp|440]]
*Parabolic dish with a Stirling engine at the focus, on an azimuth and elevation mount. Agulan L9.0, slide 29.*

> [!info] Solar power tower (central receiver)
> A large field of sun-tracking mirrors (**heliostats**) concentrates sunlight on a **receiver on top of a tower**. The receiver heats **molten salt**, whose heat raises steam in a conventional steam generator. Molten salt holds its heat well and can be **stored**, so electricity can be produced on cloudy days and for several hours after sunset *(Agulan L9.0, slide 31; Agulan L9.0 PS, p. 6)*.

![[9.13-07-solar-power-tower.webp|520]]
*Solar power tower: heliostats, receiver on the tower, steam drum, turbine, generator, steam condenser and feedwater reheater. Agulan L9.0, slide 32.*

**Advantages of solar power** *(Agulan L9.0, slide 37; Agulan L9.0 PS, p. 6)*: pollution-free, with no greenhouse gases once installed; reduced dependence on imported oil and fossil fuels; renewable and available every day of the year (even cloudy days produce some power); little maintenance; installable almost anywhere; storage allows use at night; usable for water heating, buildings and vehicles; safer than conventional supply.[^solar-list]

**Disadvantages** *(Agulan L9.0, slide 38; Agulan L9.0 PS, p. 7)*: high initial cost and long payback; large areas needed; no output at night without storage; DC devices are more expensive; collector size for a given output depends on location; low output on cloudy days and in winter months.

**Applications of solar thermal energy** *(Agulan L9.0, slide 39; Agulan L9.0 PS, p. 7)*: power generation; swimming-pool heating; underfloor heating; domestic hot water; cooling, refrigeration and air conditioning (absorption chillers); agriculture; industrial process heat; thermal desalination.

> [!tip] Quick fact
> - **Parabolic trough:** north-south axis, heats oil in a focal pipe.
> - **Parabolic dish:** mounts a **Stirling engine** at the focal point.
> - **Solar power tower:** uses **heliostats** and **molten salt** for thermal storage after sunset.

---

## 3. Wind power plants

A modern wind turbine consists of a tall tubular steel tower topped by a bus-sized fiberglass housing (the nacelle) holding the low-speed main shaft, a step-up gearbox, a disc brake, and a generator. Three airfoil blades sweep a huge circular disc of moving air; the gearbox steps the rotor's slow 30 to 60 rpm up to the 1000 to 1800 rpm required by standard 60 Hz generators, because direct-drive generators at 30 rpm would be massive and expensive.

> [!info] Wind and wind energy
> **Wind** is the motion of air caused by the **uneven heating of the earth's surface by the sun** and by the rotation of the earth; the atmosphere moves to even out the differences in temperature and pressure. **Wind energy** is the kinetic energy of the wind blowing across the earth's surface. Harnessed, it can pump water, grind grain and mill lumber, and, with a rotor coupled to a generator, produce electricity *(Agulan L9.0, slide 40; Agulan L9.0 PS, p. 8)*.
>
> Energy conversion: $\text{wind energy} \rightarrow \text{wind turbine (mechanical energy)} \rightarrow \text{generator (electrical energy)}$ *(Agulan L9.0, slide 42)*.

> [!info] Wind turbine; windmill
> A **wind turbine** converts the kinetic energy of the wind into mechanical energy; when that energy is used to produce electricity, the installation may be called a wind power plant *(Agulan L9.0, slide 43)*. A **windmill** is any mechanism, such as a mill, pump or electric generator, operated by the force of wind against vanes or sails radiating about a horizontal shaft *(Capote & Mandawe p. 565)*.

![[9.13-08-wind-turbine-parts.webp|500]]
*Parts of a horizontal-axis wind turbine: rotor blades and pitch, low-speed shaft, gear box, generator, controller, anemometer, wind vane, brake, yaw drive and motor, high-speed shaft, nacelle and tower. Agulan L9.0, slide 48.*

**Parts of a wind turbine** *(Agulan L9.0, slides 45 to 46; Agulan L9.0 PS, p. 9)*

| Part | Function |
|---|---|
| **Anemometer** | Measures the wind speed and sends it to the controller |
| **Blades** | Usually two or three; the wind blowing over them produces **lift** that turns the rotor |
| **Brake** | A disc brake, applied mechanically, electrically or hydraulically, to stop the rotor in emergencies |
| **Controller** | Starts the machine at wind speeds of about 8 to 16 mph (13 to 26 km/h) and shuts it off at about 55 mph (88 km/h) |
| **Gear box** | Connects the low-speed shaft to the high-speed shaft and raises the speed from about 30 to 60 rpm to the 1000 to 1800 rpm most generators need[^gearbox] |
| **Generator** | Usually an induction generator producing 60 Hz AC; driven by the high-speed shaft |
| **Nacelle** | The housing on top of the tower containing the gear box, shafts, generator, controller and brake |
| **Pitch** | Turns (pitches) the blades out of the wind to control rotor speed and keep the rotor from turning in winds too high or too low |
| **Rotor** | The blades and the hub together |
| **Tower** | Tubular steel, concrete or steel lattice; since wind speed increases with height, taller towers capture more energy |
| **Wind vane** | Measures the wind direction and signals the yaw drive |
| **Yaw drive** | Keeps an **upwind** rotor facing into the wind as the direction changes; a **downwind** rotor needs none because the wind blows the rotor downstream of the tower |
| **Yaw motor** | Powers the yaw drive |

**Classification of wind turbines** *(Agulan L9.0, slide 49; Agulan L9.0 PS, p. 9)*

1. **Horizontal-axis rotors** have an axis of rotation **parallel to the wind** and can operate by lift or drag. They must be yawed into the wind as its direction changes, and almost all utility turbines use this three-bladed layout.
2. **Vertical-axis rotors** accept wind from any direction without yawing and place the generator at ground level. Within this group, the **Savonius rotor** uses S-shaped blades as a **drag** device with high starting torque and low efficiency, whereas the **Darrieus rotor** uses curved (egg-beater) airfoil blades as a **lift** device that requires a starter motor to begin rotating.
3. **Cross-wind horizontal-axis rotors** rotate about an axis perpendicular to the wind stream.

![[9.13-09-horizontal-axis-wind-turbines.webp|520]]
*Horizontal-axis rotors: upwind, downwind, multi-rotor, Enfield-Andreau, sail wing and counter-rotating types. Agulan L9.0, slide 51.*

![[9.13-10-vertical-axis-wind-turbines.webp|520]]
*Vertical-axis rotors: Darrieus ($\phi$ and $\Delta$ forms), giromill, turbine, Savonius-Darrieus combination, split Savonius, Magnus and airfoil types. Agulan L9.0, slide 54.*

**Types of windmills** *(Agulan L9.0 PS, p. 9; Capote & Mandawe p. 565)*: turbine type, rotor type, propeller type, Dutch sail type, and panemone type (a vertical-axis drag machine).

**Advantages** *(Agulan L9.0, slide 57; Agulan L9.0 PS, p. 10)*: no waste, greenhouse gases or toxic by-products; no air pollution; wind farms can be built offshore; a good supply for remote areas; the land beneath can still be farmed or grazed; no fuel.

**Disadvantages** *(Agulan L9.0, slide 58; Agulan L9.0 PS, p. 10)*: high cost; noise;[^wind-noise] large clear sites needed; high maintenance; small capacity per machine; low efficiency (about 30 % of the wind's power, against a theoretical maximum of 59.3 %); harm to birds.

**Applications** *(Agulan L9.0, slide 59; Agulan L9.0 PS, p. 10)*: power generation; driving rice and corn mills; charging batteries; pumping water for irrigation; compressing air for storage and later generation at peak demand; direct heating; producing hydrogen by electrolysis of seawater (offshore).

> [!tip] Quick fact
> - Savonius: drag machine. Darrieus: lift machine. Both vertical-axis.
> - Upwind turbines need a yaw drive; downwind turbines align passively downstream of the tower.
> - The gear box raises the speed from the rotor's 30 to 60 rpm to the generator's 1000 to 1800 rpm.

### 3.1 The power in the wind

A column of air of density $\rho$ moving at speed $V$ through a swept rotor area $A$ delivers a mass flow $\dot m = \rho A V$ every second. Each kilogram carries kinetic energy $\tfrac12 V^2$, so multiplying mass flow by specific kinetic energy gives a power proportional to $V^3$, so doubling the wind speed multiplies the available power by eight.

> [!info] Kinetic power of the wind
> Air of density $\rho$ moving at speed $V$ through a rotor area $A$ carries a mass flow $\dot m = \rho A V$, each kilogram with kinetic energy $V^2/2$ *(Capote & Mandawe p. 566; Agulan L9.0 PS, p. 10)*:
>
> Formula: $KE_{air} = \tfrac12 \dot m V^2 = \tfrac12 \rho A V^3$, $\qquad A = \dfrac{\pi D^2}{4}$, $\qquad \rho = \dfrac{P}{RT}$
>
> Units: W (with $\rho$ in kg/m³, $A$ in m², $V$ in m/s)
>
> Example: $D = 12$ m, $V = 10$ m/s, $\rho = 1.2\ \text{kg/m}^3$: $\tfrac12(1.2)(113.1)(1000) = 67.9$ kW.

The power goes as the **cube of the wind speed**: doubling the wind speed gives eight times the power, which is why siting and tower height matter so much.

> [!info] Aerodynamic efficiency (power coefficient) and the Betz limit
> The fraction of the wind's kinetic power the rotor delivers. For a water-pumping windmill the reviewer defines it against the pump power *(Capote & Mandawe p. 566; Agulan L9.0 PS, p. 11)*:
>
> Formula: $e_a = \dfrac{\text{pump power}}{KE_{air}}$, $\qquad$ pump power $W_P = \dfrac{\gamma Q H}{e_p}$
>
> No rotor can extract all the kinetic energy because the air must still leave the rotor with some speed; stopping the air completely would block flow through the disc. The theoretical maximum, the **Betz limit**, is $16/27 = 59.3\ \%$ of $\tfrac12\rho A V^3$, reached when the rotor slows the wind to two thirds of its upstream speed at the rotor plane, and to one third far behind it. Modern three-bladed turbines reach about 45 to 50 %; old multi-bladed farm windmills about 10 to 20 %.

> [!tip] Quick fact
> - Wind power goes as $V^3$: the $V^2$ of kinetic energy times the $V$ of the mass flow. Rotor area $\pi D^2/4$.
> - Air density from $P/RT$ with absolute temperature; standard air about 1.2 kg/m³.
> - Betz limit 59.3 %, a theoretical maximum; practical turbines reach 45 to 50 %.

---

## 4. Tidal and wave power

A tidal power plant is built as a low concrete dam (barrage) across the mouth of a coastal estuary, fitted with wide sluice gates and submerged horizontal-axis bulb turbines. As the ocean rises and falls over a 12 h 25 min semidiurnal cycle, the barrage traps water behind it to create a hydraulic head; because the trapped slab of water of thickness $R$ has its center of mass at $R/2$ above low water, its ideal potential energy per tide is $\tfrac12 \rho g A R^2$.

> [!info] Ocean energy; tidal energy
> The ocean produces two kinds of energy: **thermal energy** from the sun's heating of its surface, and **mechanical energy** from the **tides and waves** *(Agulan L9.0, slide 60; Agulan L9.0 PS, p. 11)*. **Tidal energy** is a form of hydropower: the incoming and outgoing tides flow through turbines in a barrage and turn them *(Agulan L9.0, slide 60)*.
>
> Energy conversion: $\text{tides (ocean mechanical energy)} \rightarrow \text{water turbine (mechanical energy)} \rightarrow \text{generator (electrical energy)}$ *(Agulan L9.0, slide 63)*.

Tides are caused chiefly by the moon's gravity (and less by the sun's). Most coasts have two high and two low waters a day, the semidiurnal tide, with a period of about **12 h 25 min** between successive high waters. The difference between high and low water is the **tidal range** $R$, with **spring tide** marking the maximum range (sun and moon aligned) and **neap tide** marking the minimum range.

![[9.13-11-tidal-barrage-flood-and-ebb.webp|520]]
*Tidal barrage: on the flood tide the sea rises above the basin and water flows in (top); on the ebb the basin is higher and water flows out through the turbines (bottom). Agulan L9.0, slide 61.*

![[9.13-12-tidal-plant-layout.webp|460]]
*Layout of a tidal plant: barrage with sluice gates and a bulb turbine between the ocean and the tidal basin. Agulan L9.0, slide 64.*

> [!info] Simple single-pool tidal system
> A basin closed by a barrage is filled through sluices on the flood tide, the gates are closed at high water, and at low water the basin is emptied through turbines. The ideal work of emptying a basin of area $A$ through a range $R$ is the potential energy of a layer of water $R$ thick with its centre of mass $R/2$ above low water:
>
> Formula: $W = \int_0^R \rho g A\,y\,dy = \tfrac12 \rho g A R^2$ per tide (ebb generation)
>
> Example: $A = 1\ \text{km}^2$, $R = 10$ m, $\rho = 1025\ \text{kg/m}^3$: $W = \tfrac12(1025)(9.81)(10^6)(100) = 5.03\times10^{11}\ \text{J} = 139{,}656\ \text{kWh}$.

In practice the turbines cannot wait until low water, since the head must be high enough to run them; in a **modulated** single-pool system the basin is drawn down through the turbines progressively while the tide falls, so that power is produced over a longer period at a controlled head. Worked Example 6 analyses such a system.

**Wave energy.** Wind blowing over the sea raises waves that carry energy toward the coast. In deep water (depth greater than half the wavelength), linear wave theory gives:

> [!info] Deep-water waves
> Formula: wavelength $\lambda = \dfrac{g\tau^2}{2\pi}$, $\quad$ wave speed $V = \dfrac{\lambda}{\tau}$, $\quad$ energy per unit sea surface $e = \tfrac18 \rho g H^2$
>
> $\tau$ = period, s; $H$ = wave height (crest to trough), m. The water particles move in **circles** whose radius at the surface is $H/2$ and which shrink with depth; in shallower water the orbits flatten into ellipses. Half the energy is potential and half kinetic.
>
> Example: $H = 2$ m: $e = \tfrac18(1025)(9.81)(4) = 5028\ \text{J/m}^2$.

**Advantages of tidal power** *(Agulan L9.0, slide 65; Agulan L9.0 PS, p. 12)*: environment-friendly; **highly predictable**; high energy density; low operating and maintenance costs; inexhaustible; durable equipment.

**Disadvantages** *(Agulan L9.0, slide 66; Agulan L9.0 PS, p. 12)*: high construction cost; effects on marine life; variable intensity; maintenance and corrosion in seawater; must be close to land; costly technology; noise.

**Applications** *(Agulan L9.0, slide 67; Agulan L9.0 PS, p. 12)*: power generation; milling grain; energy storage (as in pumped hydro); protection of the coast in storms.

> [!tip] Quick fact
> - Simple single-pool work is $\tfrac12\rho g A R^2$ because the water's centre of mass falls only $R/2$. Seawater density is **1025 kg/m³**.
> - **Spring tide** = maximum tidal range; **neap tide** = minimum tidal range.

---

## 5. Ocean thermal energy conversion (OTEC)

An OTEC plant is a low-pressure steam or refrigerant power station anchored offshore or built on a tropical coast, distinguished by a massive, roughly 1000-meter-long intake pipe reaching down into cold deep seawater. Because the temperature difference between warm surface water ($25\text{ to }30\ ^\circ\text{C}$) and deep cold water ($5\text{ to }10\ ^\circ\text{C}$) is only about $20\ ^\circ\text{C}$, enormous seawater flows must be pumped through the heat exchangers or flash chamber for a modest electrical output.

> [!info] Ocean thermal energy conversion (OTEC)
> Also called the **low thermal head plant**. It uses the **temperature difference between the warm surface water and the cold deep water** of the ocean. In the open-cycle form, warm surface water is admitted to an evaporator held at low pressure, where part of it flashes to saturated steam; the steam drives a single-stage low-pressure turbine and exhausts to a (jet) condenser kept at the saturation pressure of the cold water pumped up from the depths *(Agulan L9.0, slide 68; Agulan L9.0 PS, p. 12)*. The cycle is a Rankine cycle with a low-pressure turbine; closed cycles use a refrigerant such as ammonia or R-134a as working fluid, while open cycles use the seawater itself *(Agulan L9.0 PS, p. 12)*.
>
> Energy conversion: $\text{ocean thermal energy} \rightarrow \text{turbine (mechanical energy)} \rightarrow \text{generator (electrical energy)}$ *(Agulan L9.0, slide 72)*.

**The efficiency limit.** The greater the spread between the heat source and the heat sink, the greater the efficiency of conversion. With surface water about 20 °C warmer than the deep water, OTEC can produce useful power, but its **Carnot efficiency** is only about **6.7 %** *(Agulan L9.0, slide 71)*: with $T_1 = 300$ K and $T_2 = 280$ K, $e_C = 20/300 = 6.7\ \%$. Real plants convert about **3 to 4 %** *(Agulan L9.0, slide 80)*. The warm and cold water flows therefore have to be enormous for a modest output, and the pumping of them takes a large share of the gross power.

> [!info] Open-cycle (Claude) OTEC
> *(Agulan L9.0, slide 73; Agulan L9.0 PS, p. 14)*
>
> 1. Warm surface water is brought to a boil by **lowering the pressure** in a vacuum chamber (flash evaporator), after removing its dissolved air; there is **no heating**.
> 2. The low-pressure steam drives a turbine and generator.
> 3. The steam is condensed by cold water pumped from the deep layers.
> 4. With a surface condenser, the condensate is **fresh (desalinated) water**.
>
> The handout notes its similarity to the **single-flash geothermal plant** *(Agulan L9.0 PS, p. 14)*; the analysis is the same ([[Geothermal Power Plants#5.2 Throttling and the steam fraction (process 1–2)]]).

![[9.13-13-otec-open-cycle.webp|560]]
*Open-cycle OTEC: deaeration, vacuum flash evaporator, turbo-generator and condenser; the condensed vapor is desalinated water. Agulan L9.0, slide 74.*

> [!info] Closed-cycle (Anderson) OTEC
> *(Agulan L9.0, slide 75; Agulan L9.0 PS, p. 14)*
>
> 1. Warm surface water heats a **working fluid**, ammonia or another refrigerant, in an evaporator.
> 2. The working fluid boils, and its vapor runs the turbine; it is then condensed by cold water pumped from below and pumped back to the evaporator.
> 3. There is **no heating** by fuel.
> 4. The turbine drives the generator.
>
> It resembles the **binary geothermal plant** *(Agulan L9.0 PS, p. 14)*.

![[9.13-14-otec-closed-cycle.webp|560]]
*Closed-cycle OTEC: evaporator heated by warm seawater, turbo-generator, condenser cooled by cold deep water, and the working-fluid feed pump. Agulan L9.0, slide 76.*

**Advantages** *(Agulan L9.0, slide 79; Agulan L9.0 PS, p. 15)*: the plant yields useful by-products alongside electricity, including roughly 4500 m³ of **fresh water** per day from a 1 MW open-cycle unit (enough for about 20,000 people) and **nutrient-rich cold deep water** for mariculture ponds. Power is continuous and renewable with very little daily or seasonal variation, and water can be drawn and returned near the thermocline with minor environmental impact.

**Disadvantages** *(Agulan L9.0, slide 80; Agulan L9.0 PS, p. 15)*: capital investment is very high, and conversion efficiency sits near 3 to 4 % because of the small temperature difference, so small plants are uneconomical and the cost per kWh stays high. The open cycle requires **very large turbines** to handle low-pressure steam with a huge specific volume, while the closed cycle relies on expensive working fluids.

**Applications** *(Agulan L9.0, slide 81; Agulan L9.0 PS, p. 15)*: power generation; cold water for air conditioning and refrigeration; nutrient-rich water for aquaculture; fresh water distilled from the sea.

> [!tip] Quick fact
> - Carnot efficiency uses **absolute temperatures**: a 20 °C spread at 300 K gives only $20/300 \approx 6.7\ \%$.
> - **Open-cycle OTEC = Claude cycle** (vacuum flash); **closed-cycle OTEC = Anderson cycle** (ammonia/propane Rankine).

---

## 6. Magnetohydrodynamic (MHD) power plants

An MHD generator replaces the spinning copper rotor of a conventional turbine-generator with a stationary, water-cooled refractory duct surrounded by giant superconducting or electromagnet coils. Fuel burned with oxygen and seeded with potassium or cesium races down the channel as a 2300 to 2700 °C ionized plasma; crossing the magnetic field induces a DC voltage across wall electrodes directly, with zero moving parts in the generator.

> [!info] Magnetohydrodynamic (MHD) generator
> A generator based on **Faraday's law of electromagnetic induction**: an electric conductor moving through a magnetic field has a voltage induced across it. In the MHD generator the conductor is a **hot, ionized gas** (a plasma, made conducting by seeding with potassium or cesium) driven at high speed through a duct across a strong magnetic field; electrodes on the duct walls collect the current *(Agulan L9.0, slide 82; Agulan L9.0 PS, p. 16)*.
>
> It converts **thermal and kinetic energy directly into electricity**, without the intermediate mechanical conversion of all other plants, and has **no moving parts** *(Agulan L9.0, slide 85; Agulan L9.0 PS, p. 16)*. Its output is **direct current**, converted by an inverter.

![[9.13-15-turbogenerator-vs-mhd-generator.webp|380]]
*Turbogenerator and MHD generator compared: in the turbogenerator the moving conductor is a copper coil on a shaft turned by vapor; in the MHD generator it is the hot, electrically conducting gas itself. Agulan L9.0, slide 87.*

MHD was developed as a **topping cycle**: its exhaust gas, still very hot, can heat the boiler of a steam plant and raise the overall efficiency, especially with coal or natural gas as fuel ([[Combined Cycle Power Plants#2.3 MHD-steam plant]]) *(Agulan L9.0, slide 82)*.

| | Open-cycle MHD | Closed-cycle MHD |
|---|---|---|
| Working fluid | Combustion products (seeded), discharged through a stack after use | Helium or argon with cesium seeding, recirculated to the heat source |
| Temperature required | About 2300 to 2700 °C | Lower, but still about 1400 to 1700 °C[^mhd-closed] |
| Development | More developed | Less developed |

*(Agulan L9.0, slides 88 to 91; Agulan L9.0 PS, p. 16)*

![[9.13-16-mhd-power-plant-layout.webp|520]]
*MHD power plant: combustor (fuel, oxygen, seed), channel with magnet, diffuser, boiler, turbo-generator and condenser, seed regenerator, flue cleaner and stack; the inverter feeds the channel's DC to the grid. Agulan L9.0, slide 92.*

**Advantages** *(Agulan L9.0, slide 93; Agulan L9.0 PS, p. 17)*: conversion efficiency of about 50 % (in combination with a steam plant);[^mhd-eff] less fuel consumed; large amounts of pollution-free power; reaches full power as soon as started; smaller plant size than conventional fossil plants; lower overall generation cost; no moving parts, so more reliable.

**Disadvantages** *(Agulan L9.0, slide 94; Agulan L9.0 PS, p. 17)*: reverse flow (short-circuiting) of electrons through the conducting fluid around the ends of the magnetic field; very large magnets, a major expense; high friction and heat-transfer losses; very high operating temperature; with coal, the molten ash can short-circuit the electrodes, so oil or natural gas is better, and the restriction on fuel makes operation more expensive.

**Applications** *(Agulan L9.0, slide 95; Agulan L9.0 PS, p. 17)*: power generation in spacecraft; hypersonic wind-tunnel experiments; defense applications.

> [!tip] Quick fact
> - MHD has **no moving parts**, produces **DC**, and requires an **inverter** for grid AC.
> - Open-cycle MHD runs at **2300 to 2700 °C** and works as a **topping cycle** for a steam plant.

---

## 7. Biomass power plants

A biomass power station takes two main physical forms: a solid-fuel boiler plant with large covered storage yards and moving grates that burn wood chips, rice husks, or bagasse to raise steam, or a sealed concrete anaerobic digester tank fed with wet livestock manure and food waste that bubbles off methane-rich biogas to run a gas engine-generator.

> [!info] Biomass and biogas
> **Biomass** is organic matter of recent biological origin: wood and forest residue, crop residues, animal manure, vegetable wastes, weeds. When biomass decomposes **in the absence of oxygen** (anaerobic digestion) it produces **biogas**, a mixture of gases whose main constituent is **methane**, which fuels cooking stoves, lamps, and stationary engines *(Agulan L9.0, slide 96; Agulan L9.0 PS, p. 18)*.
>
> Most electricity from biomass is produced by **direct combustion**: the biomass is burned in a boiler to raise high-pressure steam, which drives a turbine and generator *(Agulan L9.0, slide 96)*. Wood can also be gasified to a combustible gas that fires an engine or gas turbine.[^biogas-wood]
>
> Energy conversion: $\text{biomass or biogas (heat energy)} \rightarrow \text{steam turbine (mechanical energy)} \rightarrow \text{generator (electrical energy)}$ *(Agulan L9.0, slide 98)*.

![[9.13-17-biogas-plant.webp|520]]
*Biogas power plant: raw materials (food waste, livestock manure) to the anaerobic digester, gas holder, gas engine and generator; the digestate is stored and returned to farmland. Agulan L9.0, slide 97.*

**Uses of biomass** *(Agulan L9.0, slide 99; Agulan L9.0 PS, p. 18)*: **bioproducts**, chemicals for products usually made from petroleum; **biofuels**, liquid fuels for transport; **biopower**, burning biomass directly, or converting it to a gaseous fuel or oil, to generate electricity.

**Biomass sources** *(Agulan L9.0, slide 100; Agulan L9.0 PS, p. 19)*: manure; crop residues; fuel wood; sugar crops; urban refuse (paper, yard and food wastes); municipal sewage sludge (0.02 to 0.03 % solids, above 99 % water); aquatic plants (water hyacinth); **energy farming**, dendrothermal plantations of fast-growing trees (ipil-ipil), sugar and starch crops (cassava for ethanol), oil crops (coconut oil) and herbaceous crops.

**Conversion processes** *(Agulan L9.0, slide 101; Agulan L9.0 PS, p. 19)*: **biochemical** conversion uses microorganisms for ethanol fermentation and anaerobic digestion, whereas **thermochemical** conversion uses heat through **pyrolysis** (irreversible thermal decomposition **in the absence of oxygen**), **combustion** (burning with excess oxygen or at least 100 % theoretical oxygen), and **gasification** (converting solid fuel to a combustible gas with an **oxygen deficit**).

**Advantages** *(Agulan L9.0, slide 103; Agulan L9.0 PS, p. 19)*: inexpensive; low sulfur content; reduces environmental hazards; convertible to gaseous and liquid fuels; less net CO₂ build-up; employment; simple to store; less garbage in landfills.

**Disadvantages** *(Agulan L9.0, slide 104; Agulan L9.0 PS, p. 19)*: less efficient than fossil fuels; not entirely clean; can lead to deforestation; plants need a lot of space; low heating value, only about 20 MJ/kg; high moisture content, about 50 %; low bulk density, so transport is uneconomical; rarely homogeneous; low concentration.

**Applications** *(Agulan L9.0, slide 105; Agulan L9.0 PS, p. 20)*: power generation; space heating; hot water heating.

> [!tip] Quick fact
> - **Biogas** comes from anaerobic digestion; its main constituent is **methane ($\text{CH}_4$)**.
> - **Pyrolysis:** heat with zero oxygen. **Gasification:** heat with an oxygen deficit. **Combustion:** excess oxygen ($\ge 100\%$ theoretical).

---

## 8. Nuclear power plants

Inside a nuclear station, a thick-walled steel reactor vessel replaces the fossil boiler's furnace, sitting inside a heavy concrete biological shield and a reinforced containment dome. Fission of uranium-235 inside the fuel assemblies heats circulating coolant, either pressurized water that transfers heat to a secondary steam generator (PWR) or water that boils directly inside the core (BWR), to feed a conventional Rankine steam turbine, condenser, and feedwater pump. The nuclear physics of fission, critical mass, and decay kinetics are covered in [[Nuclear Chemistry and Radiochemistry]].

> [!info] Nuclear power plant
> A power plant in which **nuclear energy is converted into heat** for producing steam for turbines, which in turn drive generators *(Capote & Mandawe p. 573)*. The steam side is a Rankine cycle like that of a fossil plant; the reactor replaces the furnace. The energy scale of fission is set out in [[Introduction to Power Plants#4.6 Nuclear power plant]].

![[9.13-18-nuclear-power-plant-components.webp|560]]
*Typical nuclear power plant: fuel core, control rods, reflector, reactor drum, thermal and biological shields and containment vessel; the coolant pump circulates the coolant through the steam generator; turbine, generator, condenser and feedwater pump. Capote & Mandawe p. 573.*

**Components** *(Capote & Mandawe pp. 573 to 574)*

| Component | Function |
|---|---|
| **Fuel core** | The fissile fuel, uranium (U-235 in U-238), the source of energy |
| **Moderator** | Slows the fast fission neutrons to thermal energies, at which U-235 fissions readily: light water, heavy water, graphite or beryllium[^moderator] |
| **Control rods** | Rods of a neutron absorber (boron, cadmium, hafnium) moved in and out of the core to control the reaction rate |
| **Reflector** | Surrounds the core and bounces leaking neutrons back into it (graphite, beryllium, water) |
| **Thermal shield** | Absorbs gamma rays and fast neutrons escaping the core, protecting the reactor vessel from radiation heating and damage[^thermal-shield] |
| **Reactor drum (vessel)** | Encloses the fuel core and its components |
| **Biological shield** | Thick concrete (or lead) that absorbs escaping radiation and protects operators |
| **Control cubicle** | Contains the instruments showing the operating quantities of the reactor |
| **Containment vessel** | The concrete structure that prevents the spread of radioactivity in an accident |
| **Coolant; coolant pump** | Removes the heat from the core and releases it to the water in the steam generator; the pump circulates it |
| **Turbine-generator, condenser, feedwater pump** | As in a steam plant |

**Types of nuclear power reactors** *(Capote & Mandawe pp. 574 to 575)*

![[9.13-20-pwr-vs-bwr-schematic.webp|560]]
*Comparison of Pressurized Water Reactor (PWR, two loops, ~15 MPa primary, non-radioactive steam to turbine) and Boiling Water Reactor (BWR, single loop, ~7 MPa, direct boiling in core).*

> [!info] Pressurized water reactor (PWR)
> Water under pressure is **both coolant and moderator**. The pressure (about 15 MPa) is high enough that the water reaches 550 to 600 °F (290 to 315 °C) **without boiling** in the core; the hot pressurized water gives up its heat to a separate steam generator. The commonest reactor type.

> [!info] Boiling water reactor (BWR)
> The simplest reactor: the feedwater goes directly into the reactor, picks up heat from the core and **boils there**, so the feedwater is also the coolant, and the steam goes **directly to the turbine**.
>
> Advantages: moderator and coolant are the same (water), as in the PWR; no separate steam generator; less pumping power and lower vessel pressure (about 7 MPa) for the same steam temperature, so lower vessel stress and cost.
>
> Disadvantages: the steam voids in the core increase neutron leakage and need more highly enriched fuel; radioactive deposits in the pump, turbine and condenser are a hazard in maintenance; leakage of the less dense steam is more likely than in a PWR.

> [!info] Gas-cooled reactor
> Uses a gas as coolant: **carbon dioxide** in the British Magnox and AGR reactors, **helium** in high-temperature gas-cooled reactors (HTGR).
>
> Advantages: high temperatures at low pressure, since boiling is not a problem; higher cycle temperatures and plant efficiency; steam at higher temperature from gas-heated exchangers; the gases can be non-hazardous.
>
> Disadvantages: gas needs much more pumping power than a liquid; large flow rates and high velocities; the gas must not corrode the moderator at the high temperatures.

> [!info] Liquid-cooled reactors
> Two kinds: **water-cooled** and **liquid-metal-cooled** (sodium, sodium-potassium).
>
> Water-cooled: low-cost coolant; the coolant is also the moderator; small pumping power and simple pumps; low viscosity. High pressures are needed for high temperatures, hydrogen in the water absorbs neutrons (limiting the conversion ratio), and the water corrodes structural materials.
>
> Liquid-metal-cooled: high thermal conductivity, good heat transfer, atmospheric-pressure operation, and high-temperature stability. However, capital cost is high, and liquid sodium reacts violently with air and water.

> [!info] Fast breeder reactor
> Depends on fission by **fast neutrons** rather than thermal neutrons, so **no moderator** is used. "Breeder" means the reactor produces more fissile fuel (plutonium-239 from U-238) by neutron absorption than it burns. That is possible because each fission releases on average about 2.5 neutrons, of which only one is needed to continue the chain reaction; the surplus converts fertile U-238 in a blanket around the core *(Capote & Mandawe p. 574)*. Fast reactors are cooled by liquid metal, since water would moderate the neutrons.

> [!tip] Quick fact
> - **PWR:** two loops, ~15 MPa, water does **not** boil in the core.
> - **BWR:** single loop, ~7 MPa, water **boils directly** in the core.
> - **Fast breeder:** uses **no moderator** and liquid-metal coolant; breeds Pu-239 from U-238.
> - **Moderator** slows neutrons (water, heavy water, graphite, beryllium); **control rods** absorb neutrons (boron, cadmium, hafnium).

---

## 9. Worked examples

### 9.1 Solar collectors

> [!example] Worked Example 1. Water heated in a solar panel (Sample Problem 1)
> A solar panel 20 m² in area receives solar energy at the rate of 750 W/m². It is estimated that 35 % of the incident energy is lost to the surroundings. Water enters the panel at a steady flow rate of 0.05 kg/s at 15 °C. Calculate the temperature of the water leaving the collecting panel. The change in elevation of the water is 2 m *(Agulan L9.0 PS, p. 20)*.
>
> **Basis.** Steady flow; $c_p = 4.187\ \text{kJ/kg·K}$; the water leaves 2 m higher than it enters; kinetic energy change neglected.
>
> **Solar energy on the panel**
>
> $Q_{sun} = (750\ \text{W/m}^2)(20\ \text{m}^2) = 15{,}000\ \text{W}$
>
> $Q_{loss} = (0.35)(15{,}000) = 5250\ \text{W}$
>
> **Potential energy gained by the water**
>
> $PE = \dot m g H = (0.05\ \text{kg/s})(9.81\ \text{m/s}^2)(2\ \text{m}) = 0.981\ \text{W}$
>
> **Heat to the water**
>
> $Q_w = Q_{sun} - PE - Q_{loss} = 15{,}000 - 0.981 - 5250 = 9749.0\ \text{W}$
>
> **Exit temperature**
>
> $t_o - t_i = \dfrac{Q_w}{\dot m c_p} = \dfrac{9749.0\ \text{W}}{(0.05\ \text{kg/s})(4187\ \text{J/kg·K})} = 46.57\ ^\circ\text{C}$
>
> $t_o = 15 + 46.57 = 61.57\ ^\circ\text{C}$
>
> > [!success] Answer
> > $t_o \approx 61.6\ ^\circ\text{C}$.
>
> The potential-energy term is less than a watt against nearly 10 kW of heat; lifting water 2 m is worth only 0.02 kJ/kg, the energy of warming it by about 0.005 °C. It is kept here to show where it belongs in the balance.

> [!example] Worked Example 2. Temperature rise in a flat-plate collector (Sample Problem 2)
> The sun delivers an average of 2 kW/m² when tapped as a source of energy, where a flat-plate collector with an area of 1.5 m² is used. The flow rate of water inside the collector is 40 liters per hour. Calculate the temperature rise of the working fluid in °C *(Agulan L9.0 PS, p. 20)*.
>
> **Basis.** All the incident energy is absorbed by the water (no loss is given); $\rho = 1000\ \text{kg/m}^3$; $c_p = 4.187\ \text{kJ/kg·K}$.[^ps2-flux]
>
> $Q = (2\ \text{kW/m}^2)(1.5\ \text{m}^2) = 3.0\ \text{kW}$
>
> $\dot m = \dfrac{(40\ \text{L/h})(1\ \text{kg/L})}{3600\ \text{s/h}} = 0.011111\ \text{kg/s}$
>
> $\Delta t = \dfrac{Q}{\dot m c_p} = \dfrac{3.0\ \text{kW}}{(0.011111\ \text{kg/s})(4.187\ \text{kJ/kg·K})} = 64.49\ ^\circ\text{C}$
>
> > [!success] Answer
> > $\Delta t = 64.5\ ^\circ\text{C}$.

### 9.2 Wind machines

> [!example] Worked Example 3. Diameter of a water-pumping windmill (Sample Problem 3)
> An American-type windmill with an aerodynamic efficiency of 10 % is wanted to pump 38 liters/min from a well to a tank located 18.3 m above the water surface of the well when the wind has a velocity of 30 kph. Frictional losses of the system divert 30 % of the energy received by the wheel. What wheel diameter is needed? *(Agulan L9.0 PS, p. 20)*[^ps3-well]
>
> **Basis.** Air density $\rho = 1.2\ \text{kg/m}^3$ (standard air; no state is given); the 30 % friction loss acts between the wheel and the water, so the pump power in the reviewer's sense (power into the pump) is the water power divided by 0.70; the aerodynamic efficiency relates that pump power to the kinetic power of the wind.
>
> **Water power**
>
> $Q = \dfrac{38\ \text{L/min}}{(1000\ \text{L/m}^3)(60\ \text{s/min})} = 6.333\times10^{-4}\ \text{m}^3/\text{s}$
>
> $\gamma Q H = (9.81\ \text{kN/m}^3)(6.333\times10^{-4}\ \text{m}^3/\text{s})(18.3\ \text{m}) = 0.11370\ \text{kW}$
>
> **Power delivered by the wheel**
>
> $W_P = \dfrac{0.11370}{1 - 0.30} = 0.16243\ \text{kW}$
>
> **Kinetic power of the wind required**
>
> $KE_{air} = \dfrac{W_P}{e_a} = \dfrac{0.16243}{0.10} = 1.6243\ \text{kW}$
>
> **Wheel area and diameter**
>
> $V = \dfrac{30\ \text{km/h}}{3.6} = 8.333\ \text{m/s}$
>
> $A = \dfrac{2\,KE_{air}}{\rho V^3} = \dfrac{2(1624.3\ \text{W})}{(1.2\ \text{kg/m}^3)(8.333\ \text{m/s})^3} = \dfrac{3248.6}{(1.2)(578.70)} = 4.678\ \text{m}^2$
>
> $D = \sqrt{\dfrac{4A}{\pi}} = \sqrt{\dfrac{4(4.678)}{\pi}} = 2.44\ \text{m}$
>
> > [!success] Answer
> > $D \approx 2.44$ m.
>
> With $\rho = 1.225\ \text{kg/m}^3$ (sea-level standard atmosphere at 15 °C) the diameter is 2.42 m. Overall, only $0.1137/1.6243 = 7\ \%$ of the wind's power reaches the water, typical of the slow, many-bladed farm windmill, whose virtue is high starting torque rather than efficiency.

> [!example] Worked Example 4. Power available from a 6 m windmill (Sample Problem 4)
> A windmill with a 6 m radius rotor is to be installed where atmospheric conditions are 101.325 kPa and 21 °C. The wind blows steadily at an average velocity of 20 m/s. Assuming a conversion efficiency between 20 and 25 %, determine the maximum available power from the windmill *(Agulan L9.0 PS, p. 20)*.
>
> **Basis.** Air an ideal gas with $R = 0.287\ \text{kJ/kg·K}$.
>
> **Air density**
>
> $\rho = \dfrac{P}{RT} = \dfrac{101.325\ \text{kPa}}{(0.287\ \text{kJ/kg·K})(294.15\ \text{K})} = 1.2002\ \text{kg/m}^3$
>
> **Rotor area and wind power**
>
> $A = \pi r^2 = \pi(6\ \text{m})^2 = 113.10\ \text{m}^2$
>
> $KE_{air} = \tfrac12 \rho A V^3 = \tfrac12(1.2002)(113.10)(20)^3 = 542{,}970\ \text{W} = 542.97\ \text{kW}$
>
> **Available power**
>
> $P_{20\%} = (0.20)(542.97) = 108.6\ \text{kW}$; $\quad P_{25\%} = (0.25)(542.97) = 135.7\ \text{kW}$
>
> > [!success] Answer
> > The wind carries 543 kW through the rotor; the machine can deliver 108.6 to 135.7 kW, so the **maximum available power is about 136 kW**.
>
> A steady 20 m/s (72 km/h) is a strong gale, above the cut-out speed of many turbines (about 25 m/s); real sites average 6 to 9 m/s, where this rotor would see only $(8/20)^3 = 6.4\ \%$ of the power computed here.

### 9.3 Waves and tides

> [!example] Worked Example 5. Energy of an ocean wave (Sample Problem 5)
> An ocean wave is 3 m high and lasts for a period of 5 s. The depth of water is 75 m. Determine (a) the wavelength and the wave velocity, (b) the horizontal and vertical semi-axes of the water motion at the surface, and (c) the work and power potentials per unit area. Take the density of seawater as 1025 kg/m³ *(Agulan L9.0 PS, p. 20)*.
>
> **Basis.** Linear (small-amplitude) wave theory; the power per unit area is the energy per unit area delivered once per period.
>
> **(a) Wavelength and velocity**
>
> $\lambda = \dfrac{g\tau^2}{2\pi} = \dfrac{(9.81)(5)^2}{2\pi} = \dfrac{245.25}{6.2832} = 39.03\ \text{m}$
>
> Deep-water check: $\dfrac{h}{\lambda} = \dfrac{75}{39.03} = 1.92 > 0.5$, so the deep-water relations hold ($\tanh(2\pi h/\lambda) = 1.0000$).
>
> $V = \dfrac{\lambda}{\tau} = \dfrac{39.03}{5} = 7.81\ \text{m/s}$
>
> **(b) Semi-axes at the surface**
>
> In deep water the particle orbits are circles of radius equal to the wave amplitude at the surface:
>
> $a_{horizontal} = a_{vertical} = \dfrac{H}{2} = \dfrac{3}{2} = 1.5\ \text{m}$
>
> **(c) Work and power per unit area**
>
> $w = \tfrac18 \rho g H^2 = \tfrac18(1025)(9.81)(3)^2 = 11{,}312\ \text{J/m}^2$
>
> $\dot w = \dfrac{w}{\tau} = \dfrac{11{,}312}{5} = 2262\ \text{W/m}^2$
>
> > [!success] Answer
> > (a) $\lambda = 39.0$ m, $V = 7.81$ m/s; (b) both semi-axes 1.5 m; (c) $w = 11.3\ \text{kJ/m}^2$, $\dot w = 2.26\ \text{kW/m}^2$.
>
> Wave power is usually rated per metre of wave crest: the energy travels at the group velocity, half the wave speed in deep water, so the flux is $(11{,}312)(7.81/2) = 44.2$ kW per metre of crest.

> [!example] Worked Example 6. Modulated single-pool tidal system (Sample Problem 6)
> A modulated single-pool tidal system has a tidal range of 10 m and an area of 1 km²; the parameter $a$ is 0.08 h⁻¹, and work is produced between $t_1 = 1$ h and $t_2 = 4$ h. Using an overall efficiency of 30 %, determine the actual work and power outputs. Also determine the actual work output for a simple single-pool system. Take the density of water as 1025 kg/m³ *(Agulan L9.0 PS, p. 20)*.
>
> **Basis (tide and pool levels).**[^tidal-model] Time $t$ is measured from high water. The sea falls as a cosine tide of period $T = 12.42$ h (12 h 25 min), measured above low water:
>
> $y_s = \dfrac{R}{2}\left[1 + \cos\dfrac{2\pi t}{T}\right]$
>
> The pool is full ($y_p = R$) until the turbines open at $t_1$, and is then drawn down through them at the constant rate $aR$:
>
> $y_p = R\left[1 - a(t - t_1)\right]$
>
> The flow through the turbines is $\dot m = \rho A\,aR$, and the head is $y_p - y_s$, so the ideal work is
>
> $W = \int_{t_1}^{t_2} \dot m g (y_p - y_s)\,dt = \rho g A\,aR \int_{t_1}^{t_2}(y_p - y_s)\,dt$
>
> ![[9.13-19-tidal-modulated-pool-levels.webp|520]]
> *Sea level and pool level during modulated ebb generation for Worked Example 6 ($R = 10\ \text{m}$, $a = 0.08\ \text{h}^{-1}$, $t_1 = 1\ \text{h}$, $t_2 = 4\ \text{h}$).*
>
> **Levels during generation**
>
> | $t$ (h) | $y_s$ (m) | $y_p$ (m) | Head (m) |
> |---|---|---|---|
> | 1 | 9.37 | 10.00 | 0.63 |
> | 2 | 7.65 | 9.20 | 1.55 |
> | 3 | 5.27 | 8.40 | 3.13 |
> | 4 | 2.81 | 7.60 | 4.79 |
>
> **Integral of the pool level** ($\tau = t_2 - t_1 = 3$ h)
>
> $\int_{t_1}^{t_2} y_p\,dt = R\left[\tau - \dfrac{a\tau^2}{2}\right] = 10\left[3 - \dfrac{(0.08)(9)}{2}\right] = 10(3 - 0.36) = 26.400\ \text{m·h}$
>
> **Integral of the sea level**
>
> $\int_{t_1}^{t_2} y_s\,dt = \dfrac{R}{2}\left[\tau + \dfrac{T}{2\pi}\left(\sin\dfrac{2\pi t_2}{T} - \sin\dfrac{2\pi t_1}{T}\right)\right]$
>
> $\dfrac{T}{2\pi} = \dfrac{12.42}{2\pi} = 1.9767\ \text{h}$; $\quad \sin\dfrac{2\pi(4)}{12.42} = 0.89924$; $\quad \sin\dfrac{2\pi(1)}{12.42} = 0.48459$
>
> $\int y_s\,dt = 5\left[3 + (1.9767)(0.89924 - 0.48459)\right] = 5(3 + 0.81964) = 19.098\ \text{m·h}$
>
> **Ideal work**
>
> $\int (y_p - y_s)\,dt = 26.400 - 19.098 = 7.302\ \text{m·h}$
>
> $aR = (0.08\ \text{h}^{-1})(10\ \text{m}) = 0.8\ \text{m/h}$
>
> $W = \rho g A\,(aR)\int(y_p - y_s)\,dt = (1025)(9.81)(10^6\ \text{m}^2)(0.8\ \text{m/h})(7.302\ \text{m·h}) = 5.874\times10^{10}\ \text{J}$
>
> $W = \dfrac{5.874\times10^{10}}{3.6\times10^6} = 16{,}316\ \text{kWh}$
>
> **Actual work and power**
>
> $W_{act} = (0.30)(16{,}316) = 4895\ \text{kWh}$
>
> $P_{act} = \dfrac{4895\ \text{kWh}}{3\ \text{h}} = 1632\ \text{kW}$
>
> **Simple single-pool system**
>
> $W = \tfrac12 \rho g A R^2 = \tfrac12(1025)(9.81)(10^6)(10)^2 = 5.028\times10^{11}\ \text{J} = 139{,}656\ \text{kWh}$
>
> $W_{act} = (0.30)(139{,}656) = 41{,}897\ \text{kWh}$
>
> > [!success] Answer
> > Modulated system: $W_{act} \approx 4895$ kWh, $P_{act} \approx 1632$ kW (average over the 3 h). Simple single-pool system: $W_{act} \approx 41{,}900$ kWh per tide.
>
> In the modulated scheme only $0.24R = 2.4$ m of the pool is drawn down in the 3 hours, so it yields about 12 % of the simple scheme's energy per tide; its purpose is to spread generation over more of the tidal cycle at a head the turbines can use.

### 9.4 OTEC plants

> [!example] Worked Example 7. Open-cycle OTEC plant (Sample Problem 7)
> An open-system OTEC plant operates with a surface water temperature of 30 °C and a deep-water temperature of 10 °C. The evaporator pressure is 3 kPa and the condenser pressure 1.5 kPa. The mass flow rate of warm surface water entering the evaporator is 100 kg/s and the turbine has an isentropic efficiency of 85 %. Determine (a) the mass and volume flow rates of steam at the turbine inlet, (b) the turbine power output and the thermal efficiency of the plant, and (c) the mass flow rate of the cold deep water. Neglect pumping power and other auxiliary power *(Agulan L9.0 PS, p. 21)*.
>
> **Basis.** Seawater properties taken as those of pure water (IAPWS-IF97 at the Çengel grid); the warm water is flashed from 30 °C to 3 kPa; a direct-contact condenser, whose mixed outflow leaves as saturated liquid at 1.5 kPa; heat input measured as the heat given up by the warm water.
>
> **Properties**
>
> Warm water, 30 °C: $h_{w} = 125.75\ \text{kJ/kg}$. Cold water, 10 °C: $h_{c} = 42.02\ \text{kJ/kg}$.
>
> 3 kPa: $T_{sat} = 24.08\ ^\circ$C, $h_f = 100.99$, $h_{fg} = 2443.89$, $h_g = 2544.88\ \text{kJ/kg}$, $s_g = 8.5766\ \text{kJ/kg·K}$, $v_g = 45.655\ \text{m}^3/\text{kg}$
>
> 1.5 kPa: $T_{sat} = 13.02\ ^\circ$C, $h_f = 54.69$, $h_{fg} = 2470.06\ \text{kJ/kg}$, $s_f = 0.1956$, $s_{fg} = 8.6315\ \text{kJ/kg·K}$
>
> **(a) Steam flow**
>
> $x = \dfrac{h_w - h_f}{h_{fg}} = \dfrac{125.75 - 100.99}{2443.89} = \dfrac{24.76}{2443.89} = 0.010131$
>
> $\dot m_s = x\,\dot m_w = (0.010131)(100) = 1.0131\ \text{kg/s}$
>
> $\dot V_s = \dot m_s v_g = (1.0131)(45.655) = 46.25\ \text{m}^3/\text{s}$
>
> **(b) Turbine**
>
> $x_{4s} = \dfrac{s_g - s_f}{s_{fg}} = \dfrac{8.5766 - 0.1956}{8.6315} = \dfrac{8.3810}{8.6315} = 0.97098$
>
> $h_{4s} = 54.69 + (0.97098)(2470.06) = 2453.07\ \text{kJ/kg}$
>
> $w_T = e_T(h_g - h_{4s}) = (0.85)(2544.88 - 2453.07) = (0.85)(91.81) = 78.04\ \text{kJ/kg}$
>
> $\dot W_T = \dot m_s w_T = (1.01314)(78.04) = 79.07\ \text{kW}$
>
> $\dot Q_{in} = \dot m_w(h_w - h_f) = (100)(125.75 - 100.99) = 2476\ \text{kW}$
>
> $e_{th} = \dfrac{79.07}{2476} = 0.0319$
>
> **(c) Cold water** ($h_4 = 2544.88 - 78.04 = 2466.84\ \text{kJ/kg}$)
>
> $\dot m_c (h_f - h_c) = \dot m_s (h_4 - h_f)$
>
> $\dot m_c = \dfrac{(1.0131)(2466.84 - 54.69)}{54.69 - 42.02} = \dfrac{(1.0131)(2412.15)}{12.67} = 192.9\ \text{kg/s}$
>
> > [!success] Answer
> > (a) $\dot m_s = 1.013\ \text{kg/s}$, $\dot V_s = 46.3\ \text{m}^3/\text{s}$; (b) $\dot W_T = 79.1$ kW, $e_{th} = 3.2\ %$; (c) $\dot m_c = 193\ \text{kg/s}$.
>
> A 79 kW turbine must swallow 46 m³ of steam every second, the volume flow of a large fossil plant's last stage, which is the "very large turbines" disadvantage of the open cycle in numbers. The Carnot efficiency between 30 °C and 10 °C is $20/303.15 = 6.6\ %$; the plant achieves about half of it, before any pumping power is charged.

> [!example] Worked Example 8. Closed-cycle OTEC plant with propane (Sample Problem 8)
> An OTEC power plant operates on a closed cycle with a surface water temperature of 30 °C and a deep-water temperature of 5 °C. The working fluid is propane. Propane leaves the evaporator as saturated vapor at 20 °C and condenses at 10 °C. The surface water leaves the evaporator at 25 °C and the cold water leaves the condenser at 8 °C. The turbine has an isentropic efficiency of 85 % and its power output is 100 kW. Determine (a) the mass flow rates of surface water, deep water and propane, and (b) the thermal efficiency of the plant. Neglect pumping and auxiliary power. The enthalpies of propane are: pump and evaporator inlet $h_2 \approx h_1 = 223.32$ kJ/kg, evaporator outlet $h_3 = 581.85$ kJ/kg, turbine outlet $h_4 = 570.73$ kJ/kg *(Agulan L9.0 PS, p. 21)*.
>
> **Basis.** $c_p = 4.18\ \text{kJ/kg·K}$ for seawater. The given turbine outlet enthalpy $h_4 = 570.73$ kJ/kg is the **isentropic** exit, $h_{4s}$; the 85 % efficiency is applied to it.[^otec-h4]
>
> **Actual turbine work**
>
> $w_T = \eta_T\,(h_3 - h_{4s}) = (0.85)(581.85 - 570.73) = (0.85)(11.12) = 9.452\ \text{kJ/kg}$
>
> $h_4 = h_3 - w_T = 581.85 - 9.452 = 572.398\ \text{kJ/kg}$
>
> **(a) Propane flow**
>
> $\dot m_p = \dfrac{\dot W_T}{w_T} = \dfrac{100\ \text{kW}}{9.452\ \text{kJ/kg}} = 10.580\ \text{kg/s}$
>
> **Surface water**
>
> $\dot Q_{in} = \dot m_p(h_3 - h_2) = (10.580)(581.85 - 223.32) = (10.580)(358.53) = 3793.2\ \text{kW}$
>
> $\dot m_{warm} = \dfrac{\dot Q_{in}}{c_p\,\Delta t} = \dfrac{3793.2}{(4.18)(30 - 25)} = 181.5\ \text{kg/s}$
>
> **Deep water**
>
> $\dot Q_{out} = \dot m_p(h_4 - h_1) = (10.580)(572.398 - 223.32) = (10.580)(349.078) = 3693.2\ \text{kW}$
>
> Check: $\dot Q_{in} - \dot W_T = 3793.2 - 100 = 3693.2\ \text{kW}$
>
> $\dot m_{cold} = \dfrac{\dot Q_{out}}{c_p\,\Delta t} = \dfrac{3693.2}{(4.18)(8 - 5)} = 294.5\ \text{kg/s}$
>
> **(b) Thermal efficiency**
>
> $e_{th} = \dfrac{\dot W_T}{\dot Q_{in}} = \dfrac{100}{3793.2} = 0.0264$
>
> Carnot limit between the evaporating and condensing temperatures: $1 - \dfrac{283.15}{293.15} = 0.0341$
>
> > [!success] Answer
> > (a) $\dot m_{warm} = 181.5$ kg/s, $\dot m_{cold} = 294.5$ kg/s, $\dot m_p = 10.58$ kg/s; (b) $e_{th} = 2.64\ %$.
>
> For 100 kW the plant moves about 476 kg/s of seawater, nearly 5 kg per second for every kilowatt; the power to pump the cold water up from 1000 m depth is what makes net OTEC outputs so much smaller than gross outputs.

### 9.5 Biomass

> [!example] Worked Example 9. Electricity from municipal solid waste (Sample Problem 9)
> Fifty tons of municipal solid waste (MSW) is burned directly in a boiler to generate saturated steam at 750 kPa. Water enters the boiler as saturated liquid at the same pressure. The heating value of the MSW is 18,000 kJ/kg and the boiler efficiency is 80 %. Determine the amount of steam generated. The steam is run through a turbine-generator unit to generate electricity; the pressure at the turbine exit is 50 kPa. If the turbine isentropic efficiency is 90 % and the generator efficiency is 97 %, determine the amount of electricity produced *(Agulan L9.0 PS, p. 21)*.
>
> **Basis.** 1 ton = 1000 kg; IAPWS-IF97 at the Çengel grid.
>
> **Properties.** 750 kPa: $h_f = 709.38$, $h_{fg} = 2056.26$, $h_g = 2765.64\ \text{kJ/kg}$, $s_g = 6.6835\ \text{kJ/kg·K}$. 50 kPa: $h_f = 340.48$, $h_{fg} = 2304.74\ \text{kJ/kg}$, $s_f = 1.0910$, $s_{fg} = 6.5020\ \text{kJ/kg·K}$.
>
> **Steam generated**
>
> $Q = m\,HV\,e_b = (50{,}000\ \text{kg})(18{,}000\ \text{kJ/kg})(0.80) = 7.20\times10^8\ \text{kJ}$
>
> $m_s = \dfrac{Q}{h_g - h_f} = \dfrac{7.20\times10^8}{2056.26} = 350{,}150\ \text{kg}$
>
> **Turbine**
>
> $x_{2s} = \dfrac{6.6835 - 1.0910}{6.5020} = \dfrac{5.5925}{6.5020} = 0.86012$
>
> $h_{2s} = 340.48 + (0.86012)(2304.74) = 2322.84\ \text{kJ/kg}$
>
> $w_T = e_T(h_g - h_{2s}) = (0.90)(2765.64 - 2322.84) = (0.90)(442.80) = 398.52\ \text{kJ/kg}$
>
> **Electricity**
>
> $E = m_s w_T e_g = (350{,}150)(398.52)(0.97) = 1.3536\times10^8\ \text{kJ}$
>
> $E = \dfrac{1.3536\times10^8\ \text{kJ}}{3600\ \text{kJ/kWh}} = 37{,}600\ \text{kWh}$
>
> > [!success] Answer
> > Steam generated $\approx 350{,}000$ kg (350 t); electricity $\approx 37{,}600$ kWh (37.6 MWh).
>
> The overall conversion is $1.3536\times10^8/(9.0\times10^8) = 15.0\ %$ of the waste's heating value, low because the steam is only saturated at 750 kPa and exhausts at 50 kPa. The same 50 t of waste in a landfill would produce nothing, and would emit methane.

### 9.6 Nuclear power plant heat balance

> [!example] Worked Example 10. Reactor thermal power and condenser cooling water (board-format example on Capote & Mandawe Ch. 14)
> A pressurized water reactor (PWR) nuclear power plant delivers $900\ \text{MW}_e$ of net electrical power at an overall thermal efficiency of 33 %. Cooling seawater enters the condenser at 25 °C and leaves at 35 °C. Take $c_p = 4.00\ \text{kJ/kg·K}$ and $\rho = 1025\ \text{kg/m}^3$ for seawater. Determine (a) the reactor thermal power in $\text{MW}_{\text{th}}$, (b) the heat rejected to the condenser in MW, and (c) the cooling-water mass and volume flow rates.
>
> **Basis.** Steady-state first-law energy balance on the power cycle; auxiliary power included in overall efficiency.
>
> **(a) Reactor thermal power**
>
> $P_{\text{th}} = \dfrac{P_e}{\eta_{\text{th}}} = \dfrac{900\ \text{MW}}{0.33} = 2727.3\ \text{MW}_{\text{th}}$
>
> **(b) Heat rejected in the condenser**
>
> $\dot Q_{\text{rej}} = P_{\text{th}} - P_e = 2727.3 - 900 = 1827.3\ \text{MW} = 1{,}827{,}273\ \text{kW}$
>
> **(c) Cooling-water flow rate**
>
> $\dot m_w = \dfrac{\dot Q_{\text{rej}}}{c_p\,\Delta T} = \dfrac{1{,}827{,}273\ \text{kW}}{(4.00\ \text{kJ/kg·K})(35 - 25\ \text{K})} = 45{,}682\ \text{kg/s}$
>
> $\dot V_w = \dfrac{\dot m_w}{\rho} = \dfrac{45{,}682\ \text{kg/s}}{1025\ \text{kg/m}^3} = 44.57\ \text{m}^3/\text{s}$
>
> > [!success] Answer
> > (a) $P_{\text{th}} = 2727\ \text{MW}_{\text{th}}$; (b) $\dot Q_{\text{rej}} = 1827\ \text{MW}$; (c) $\dot m_w = 45{,}680\ \text{kg/s}$ ($44.6\ \text{m}^3/\text{s}$).
>
> Because a PWR operates at lower peak steam temperature (around 290 to 315 °C) than a modern fossil plant, its thermal efficiency sits near 33 %, so roughly two-thirds of the reactor's thermal power goes straight into the condenser cooling water.

---

## 10. Self-checks

> [!question]- 1. What is the difference between a photovoltaic plant and a solar thermal plant, and which of them can store energy cheaply?
> > [!success]- Answer
> > A PV plant converts sunlight directly into DC electricity in semiconductor cells, with no heat engine. A solar thermal plant concentrates sunlight to heat a fluid, raises steam and runs a conventional turbine-generator. The solar thermal plant can store heat cheaply, in molten salt in a tower plant, and generate after sunset; a PV plant needs batteries.

> [!question]- 2. The wind speed at a site rises from 6 to 8 m/s. By what factor does the power available to a given rotor rise?
> > [!success]- Answer
> > Power goes as $V^3$: $(8/6)^3 = 2.37$. A third more wind speed gives more than twice the power.

> [!question]- 3. Why can a wind turbine never extract all of the wind's kinetic energy, and what is the limit?
> > [!success]- Answer
> > To extract all of it, the air would have to leave the rotor at zero speed, and then no more air could pass through the rotor. Extracting nothing leaves the flow unchanged. The optimum lies between: the Betz limit, 16/27 = 59.3 % of $\tfrac12\rho A V^3$, reached when the wind is slowed to one third of its upstream speed behind the rotor.

> [!question]- 4. A tidal basin of 5 km² has a range of 6 m. What is the ideal energy of one ebb generation in a simple single-pool system?
> > [!success]- Answer
> > $W = \tfrac12\rho g A R^2 = \tfrac12(1025)(9.81)(5\times10^6)(36) = 9.05\times10^{11}$ J $= 251{,}400$ kWh.

> [!question]- 5. Why is the efficiency of an OTEC plant so low, and why is it still of interest?
> > [!success]- Answer
> > The heat source and sink differ by only about 20 °C at about 300 K, so the Carnot limit is about 6.7 % and real plants reach 3 to 4 %, before the large pumping power is charged. It is of interest because the resource is enormous, runs steadily day and night without fuel, and produces desalinated water and nutrient-rich cold water as by-products.

> [!question]- 6. What makes the MHD generator different from every other generator in the course?
> > [!success]- Answer
> > The moving conductor is the hot, ionized working gas itself, driven through a magnetic field; there is no turbine, shaft or rotating coil. Heat and kinetic energy are converted directly to DC electricity, and the generator can accept gas at 2300 to 2700 °C, far above any turbine, which is why it was proposed as a topping unit.

> [!question]- 7. Distinguish pyrolysis, gasification and combustion of biomass.
> > [!success]- Answer
> > All three are thermochemical. Pyrolysis heats the biomass in the absence of oxygen to yield char, oils, and combustible gas. Gasification supplies less oxygen than combustion needs (an oxygen deficit) and turns the solid into producer gas. Combustion supplies at least 100 % theoretical oxygen, usually with excess air, to release all the chemical energy as heat.

> [!question]- 8. Why does a BWR need no steam generator, and what does it pay for that simplicity?
> > [!success]- Answer
> > The water boils in the reactor core itself and the steam goes directly to the turbine, so the separate steam generator and the second loop of a PWR are eliminated, and the vessel runs at about half the PWR's pressure. The price is that the steam passing through the turbine and condenser is radioactive, so those components need shielding and make maintenance harder, and the steam voids in the core affect the neutron economy.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Solar collector energy balance
**Spot it.** Collector area $A$, solar flux $I$ (or $Q_s$ with interference $i$), water flow $\dot m$ (or L/h), inlet/outlet temperatures, optional elevation $H$.
**3-Minute Steps.**
1. Compute incident solar power $Q_{sun} = I A$ (or $Q_s(1-i)A$), then subtract stated loss fraction to get useful heat $Q_u$.
  2. Convert water flow to $\text{kg/s}$ (divide $\text{L/h}$ by $3600$ for $\rho = 1\ \text{kg/L}$).
  3. Solve $Q_u = \dot m c_p \Delta t + \dot m g H$ (usually $PE \ll Q_u$) with $c_p = 4.187\ \text{kJ/kg·K}$ for $\Delta t$ or $\dot m$.
**Traps & conventions.** Keep W and J/kg·K consistent with kW and kJ/kg·K; convert L/min or L/h to kg/s first.
**Sanity check.** $1\ \text{kW}$ into $0.05\ \text{kg/s}$ raises water by $\approx 4.8\ ^\circ\text{C}$.

### Pattern 2: Wind turbine power and Betz limit
**Spot it.** Rotor diameter $D$ (or radius $r$), wind speed $V$ (often in kph), air $P$ and $T$, efficiency $e_a$ or Betz limit.
**3-Minute Steps.**
1. Convert $V$ from kph to m/s ($\div 3.6$) and find $\rho = P/(RT)$ with $T$ in K and $R = 0.287\ \text{kJ/kg·K}$ (or $1.2\text{ to }1.225\ \text{kg/m}^3$ if not given).
  2. Compute $A = \pi D^2/4$ (or $\pi r^2$) and wind kinetic power $KE_{air} = \tfrac12\rho A V^3$ (in W; $\div 1000$ for kW).
  3. Multiply by $16/27 \approx 0.5926$ for Betz maximum, or by $e_a$ for shaft/pump power ($W_P = \gamma Q H / e_p$).
**Traps & conventions.** Radius vs. diameter; $V^3$ not $V^2$; friction loss in a pump train acts after aerodynamic efficiency.
**Sanity check.** A $12\ \text{m}$ rotor in $10\ \text{m/s}$ wind sees $\approx 68\ \text{kW}$ in the wind and $\approx 40\ \text{kW}$ at the Betz limit.

### Pattern 3: Tidal barrage and deep-water waves
**Spot it.** Basin area $A$, tidal range $R$, seawater $\rho = 1025\ \text{kg/m}^3$, or wave height $H$ and period $\tau$.
**3-Minute Steps.**
1. Simple single-pool ideal work: $W = \tfrac12 \rho g A R^2$ (J; $\div 3.6\times10^6$ for kWh), then multiply by overall efficiency.
  2. Modulated single-pool: integrate $\rho g A (aR)(y_p - y_s)$ over $[t_1, t_2]$.
  3. Deep-water wave: $\lambda = g\tau^2/(2\pi)$, $V = \lambda/\tau$, energy/area $e = \tfrac18 \rho g H^2$, power/area $\dot w = e/\tau$.
**Traps & conventions.** Use $\rho = 1025\ \text{kg/m}^3$, not $1000\ \text{kg/m}^3$; use $\tfrac12$ in $\tfrac12\rho g A R^2$ because the center of mass falls $R/2$.
**Sanity check.** $1\ \text{km}^2$ at $R = 10\ \text{m}$ holds $\approx 140\ \text{MWh}$ ideal per tide.

### Pattern 4: OTEC flash (Claude) and closed (Anderson) cycles
**Spot it.** Warm surface $T_w$ ($25\text{–}30\ ^\circ\text{C}$), cold deep $T_c$ ($5\text{–}10\ ^\circ\text{C}$), evaporator/condenser pressures (open) or refrigerant enthalpies (closed).
**3-Minute Steps.**
1. Open cycle: flash fraction $x = (h_w - h_f)/h_{fg}$ at evaporator pressure; $\dot m_s = x\dot m_w$; turbine work $w_T = \eta_T(h_g - h_{4s})$; condenser cold water $\dot m_c(h_f - h_c) = \dot m_s(h_4 - h_f)$.
  2. Closed cycle: $w_T = \eta_T(h_3 - h_{4s})$; $\dot m_{wf} = \dot W_T / w_T$; $\dot Q_{in} = \dot m_{wf}(h_3 - h_2)$; $\dot m_{warm} = \dot Q_{in}/(c_p\Delta t_w)$.
**Traps & conventions.** Carnot limit uses Kelvin ($T$ in K); check that $\eta_{th} < \eta_{\text{Carnot}}$.
**Sanity check.** Net OTEC thermal efficiency is always low, typically $2\text{ to }4\ \%$.

### Pattern 5: Biomass steam and nuclear plant heat balance
**Spot it.** Fuel mass $m$, heating value $HV$, boiler efficiency $e_b$, steam pressures; or nuclear $P_e$ and $\eta_{\text{th}}$.
**3-Minute Steps.**
1. Biomass: $Q = m \cdot HV \cdot e_b$; $m_s = Q / h_{fg}$ (if saturated liquid enters); $E = m_s \cdot \eta_T(h_g - h_{2s}) \cdot \eta_g / 3600$ kWh.
  2. Nuclear: $P_{\text{th}} = P_e / \eta_{\text{th}}$; $\dot Q_{\text{rej}} = P_{\text{th}} - P_e$; $\dot m_w = \dot Q_{\text{rej}} / (c_p \Delta T)$.
**Traps & conventions.** Metric ton = $1000\ \text{kg}$; divide kJ by $3600$ to get kWh.
**Sanity check.** Nuclear $\eta_{\text{th}} \approx 30\text{–}35\ \%$ rejects roughly twice the electrical output as condenser heat.

---

## Appendix A. Formula sheet

**Solar**

| Quantity | Formula |
|---|---|
| Solar energy received | $E_s = Q_s(1 - i)A$, $Q_s = 1200$ kcal/h·m² in the reviewer |
| Collector balance | $Q_{sun} = Q_w + PE + Q_{loss}$ |
| Heat to the fluid | $Q_w = \dot m c_p (t_o - t_i)$ |

**Wind**

| Quantity | Formula |
|---|---|
| Air density | $\rho = P/(RT)$ |
| Rotor area | $A = \pi D^2/4$ |
| Kinetic power of the wind | $KE = \tfrac12\dot m V^2 = \tfrac12 \rho A V^3$ |
| Pump power | $W_P = \gamma Q H/e_p$ |
| Aerodynamic efficiency | $e_a = W_P/KE$ |
| Betz limit | $16/27 = 0.593$ |

**Tides and waves**

| Quantity | Formula |
|---|---|
| Simple single-pool work (per tide) | $W = \tfrac12\rho g A R^2$ |
| Modulated pool (constant draw-down) | $W = \rho g A (aR)\int_{t_1}^{t_2}(y_p - y_s)\,dt$ |
| Deep-water wavelength | $\lambda = g\tau^2/(2\pi)$ |
| Wave speed | $V = \lambda/\tau$ |
| Wave energy per unit area | $e = \rho g H^2/8$ |
| Wave power per metre of crest (deep water) | $P = e\,V/2$ |

**OTEC, biomass, and nuclear**

| Quantity | Formula |
|---|---|
| Carnot limit | $e_C = (T_1 - T_2)/T_1$ |
| Flash fraction | $x = (h_{w} - h_f)/h_{fg}$ at the evaporator pressure |
| Direct-contact condenser | $\dot m_c(h_f - h_c) = \dot m_s(h_4 - h_f)$ |
| Heat exchanger (closed cycle) | $\dot m_{water} c_p \Delta t = \dot m_{wf}\,\Delta h$ |
| Steam from a fuel | $m_s = m\,HV\,e_b/(h_g - h_f)$ |
| Nuclear thermal power and heat rejected | $P_{\text{th}} = P_e/\eta_{\text{th}}$, $\quad \dot Q_{\text{rej}} = P_{\text{th}} - P_e$ |

## Appendix B. Board traps

1. **Wind power goes as $V^3$**, not $V^2$: the $V^2$ of kinetic energy multiplied by the $V$ of the mass flow rate.
2. **Rotor area uses diameter** in $\pi D^2/4$; when a problem gives the radius $r$, use $\pi r^2$.
3. **Air density comes from $P/RT$ with absolute temperature** in Kelvin; standard air is about $1.2\ \text{kg/m}^3$.
4. **Aerodynamic efficiency is measured against the wind's kinetic power**, while mechanical friction in the pump train acts after the rotor.
5. **The Betz limit is 59.3 %** ($16/27$), a theoretical ceiling; practical three-bladed turbines reach 45 to 50 %.
6. **Savonius is a drag machine and Darrieus is a lift machine**, though both have vertical axes.
7. **The gear box steps speed up** from the rotor's 30 to 60 rpm to the generator's 1000 to 1800 rpm.
8. **Upwind turbines require a yaw drive** to face into the wind, whereas downwind turbines align passively downstream of the tower.
9. **Simple single-pool tidal work is $\tfrac12\rho g A R^2$** because the water layer's center of mass falls only $R/2$.
10. **Seawater density is 1025 kg/m³**, not 1000 kg/m³.
11. **OTEC Carnot efficiency uses absolute temperatures**, so a 20 °C difference near 300 K yields only about 6.7 %.
12. **Open-cycle OTEC is the Claude cycle** (vacuum flash, like single-flash geothermal), while **closed-cycle OTEC is the Anderson cycle** (refrigerant loop, like binary geothermal).
13. **MHD generators produce DC and have no moving parts**; open-cycle units operate at 2300 to 2700 °C.
14. **Biogas comes from anaerobic digestion** and consists mainly of methane ($\text{CH}_4$).
15. **In a PWR, water stays liquid inside the core** ($\sim 15\ \text{MPa}$); **in a BWR, water boils inside the core** ($\sim 7\ \text{MPa}$); **in a fast breeder, there is no moderator**.

---

## Appendix C. Source index

**Agulan, Lesson 9.0 Non-conventional Power Plant (107 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 to 2 | Title; final topics | Not used (title and course outline) |
| 3 | Learning objectives | Overview |
| 4 to 6 | Non-conventional (renewable) sources; classification figures | §1 (figure 9.13-00) |
| 7 | List of non-conventional plants | §1 |
| 8 | Solar power plant, PV and solar thermal | §2 |
| 9 | PV devices | §2.2; footnote pv-devices |
| 10 | PV power plant (figure) | §2.2 (figure 9.13-01) |
| 11 to 12 | PV cell | §2.2 (figure 9.13-02) |
| 13 to 15 | Thermoelectric system | §2.3 (figure 9.13-03) |
| 16 to 19 | Thermionic system | §2.3 (figure 9.13-04) |
| 20 to 21 | Advantages and disadvantages of PV | §2.2 |
| 22 to 24 | Solar thermal plant; basic principle | §2.4 (figure 9.13-05) |
| 25 to 27 | Parabolic trough | §2.4 |
| 28 to 30 | Solar dish | §2.4 (figure 9.13-06) |
| 31 to 33 | Solar power tower | §2.4 (figure 9.13-07) |
| 34 to 36 | Layouts of solar thermal plants (figures) | §2.4; not reproduced (same arrangement as figure 9.13-05) |
| 37 to 38 | Advantages and disadvantages of solar thermal | §2.4; footnote solar-list |
| 39 | Applications of solar thermal | §2.4 |
| 40 to 44 | Wind power plant; basic principle; wind turbine | §3 |
| 45 to 48 | Parts of a wind turbine | §3 (figure 9.13-08); footnote gearbox |
| 49 to 55 | Types of wind turbine | §3 (figures 9.13-09, 9.13-10) |
| 56 | Layout of a wind farm (figure) | §3; not reproduced |
| 57 to 58 | Advantages and disadvantages of wind | §3; footnote wind-noise |
| 59 | Applications of wind | §3 |
| 60 to 63 | Tidal power plant; basic principle | §4 (figure 9.13-11) |
| 64 | Layout of tidal plant | §4 (figure 9.13-12) |
| 65 to 67 | Advantages, disadvantages, applications of tidal | §4 |
| 68 to 72 | OTEC; basic principle; Carnot efficiency | §5 |
| 73 to 76 | Open and closed OTEC | §5 (figures 9.13-13, 9.13-14) |
| 77 to 78 | Layouts of OTEC plants (figures) | §5; not reproduced |
| 79 to 81 | Advantages, disadvantages, applications of OTEC | §5 |
| 82 to 84 | MHD power plant | §6; MHD-steam figure in [[Combined Cycle Power Plants]] |
| 85 to 87 | Basic principle of MHD | §6 (figure 9.13-15) |
| 88 to 91 | Open and closed cycle MHD | §6; footnote mhd-closed |
| 92 | Layout of MHD plant | §6 (figure 9.13-16) |
| 93 to 95 | Advantages, disadvantages, applications of MHD | §6; footnote mhd-eff |
| 96 to 98 | Biomass power plant; basic principle | §7 (figure 9.13-17); footnote biogas-wood |
| 99 to 101 | Bio-conversion; biomass sources; conversion processes | §7 |
| 102 | Layout of biomass plant (figure) | §7; not reproduced |
| 103 to 105 | Advantages, disadvantages, applications of biomass | §7 |
| 106 | Sample problems (title) | Not used; the problems are those of the handout |
| 107 | Closing slide | Not used |

**Agulan, Lesson 9.0 Problem Solving handout (21 pages)**

| Page | Content | Placed in |
|---|---|---|
| 1 | Objectives; renewable sources; list of plants | §1 |
| 2 | Solar plant; applications of solar energy; PV devices; PV layout | §2, §2.2 |
| 3 | Thermoelectric and thermionic systems | §2.3 |
| 4 | Advantages and disadvantages of PV; solar thermal plant | §2.2, §2.4 |
| 5 to 6 | Parabolic trough, dish, tower; advantages of solar thermal | §2.4 |
| 7 | Disadvantages and applications; solar collectors; performance of the solar plant | §2.1, §2.4; footnote solar-const |
| 8 to 9 | Wind power plant; parts; classification; types of windmills | §3 |
| 10 to 11 | Advantages, disadvantages, applications of wind; performance; tidal plant | §3, §3.1, §4 |
| 12 | Tidal advantages and disadvantages; OTEC introduction | §4, §5 |
| 13 to 14 | OTEC principle, layout, open and closed cycles | §5 |
| 15 | OTEC advantages, disadvantages, applications | §5 |
| 16 to 17 | MHD plant | §6 |
| 18 to 19 | Biomass plant; sources; conversion processes; advantages and disadvantages | §7 |
| 20 | Biomass applications; sample problems 1 to 6 | §7; Worked Examples 1 to 6; footnotes ps2-flux, ps3-well, tidal-model |
| 21 | Sample problems 7 to 9 | Worked Examples 7 to 9; footnote otec-h4 |

**Capote & Mandawe, Chapter 13 Non-Conventional Power Plant (pp. 565 to 566)**

| Page | Content | Placed in |
|---|---|---|
| 565 | Solar plant; types of collectors; solar energy at the earth's surface; energy balance; windmills, types, layout | §2, §2.1, §3 |
| 566 | Performance of the wind plant; other non-conventional sources | §1, §3.1 |

**Capote & Mandawe, Chapter 14 Nuclear Power Plant (pp. 573 to 575)**

| Page | Content | Placed in |
|---|---|---|
| 573 | Nuclear power plant; typical plant; components | §8 (figure 9.13-18); footnotes moderator, thermal-shield |
| 574 | Condenser, feedwater pump; PWR, fast breeder, gas-cooled and liquid-cooled reactors | §8 (figure 9.13-20); Worked Example 10 |
| 575 | Water- and liquid-metal-cooled reactors; BWR | §8 (figure 9.13-20) |

---

[^nuc-renew]: Slide 4 includes "nuclear fusion" among the renewable sources. Fusion fuel (deuterium from seawater, lithium for tritium) is so abundant that fusion is often grouped with the renewables, but no fusion device has yet produced net electrical output. Nuclear **fission**, the basis of every nuclear power plant, is non-renewable, and is treated in Section 8 as a conventional plant.

[^solar-const]: The handout and reviewer take the solar energy outside the atmosphere as $Q_s$ = 1200 kcal/h·m² (Agulan L9.0 PS, p. 7; Capote & Mandawe p. 565), which is 1.396 kW/m². The measured mean solar constant is about 1.361 kW/m² (about 1170 kcal/h·m²); the rounded figure is used in the formula as the sources give it.

[^pv-devices]: The slide lists "thermoelectric and thermionic" among the photovoltaic devices (slide 9; handout p. 2). Thermoelectric and thermionic converters are **thermal** direct-conversion devices: they need a temperature difference and work from heat of any origin, whereas a photovoltaic cell converts photons directly into electron-hole pairs. They are treated separately in Section 2.3, as the deck itself does on slides 13 to 19.

[^solar-list]: Several items of the solar thermal advantage list (slide 37) belong to PV panels rather than to solar thermal plants: "virtually no maintenance as solar panels last over 30 years," "can be installed virtually anywhere; from a field to a building," and "use batteries to store extra power." Solar thermal power plants need direct sunlight, large sites and tracking mirrors with regular cleaning and maintenance, and store energy as heat rather than in batteries.

[^gearbox]: The slide says the gear box increases the rotational speed "from about 30 to 60 rpm, the rotational speed required by most generators to produce electricity" (slide 45; handout p. 9). The words "to about 1000 to 1800 rpm" are missing: 30 to 60 rpm is the rotor speed, and the gear box raises it to the 1000 to 1800 rpm most generators need.

[^wind-noise]: The slide lists "wind turbines are noisy (about 70 mph)" (slide 58; handout p. 10). Noise is measured in decibels, not in miles per hour. A large turbine emits about 100 to 105 dB(A) at the nacelle, which falls to about 35 to 45 dB(A) at the distances of the nearest houses (300 to 500 m).

[^mhd-closed]: The slides give the temperature requirement of the closed-cycle MHD plant as "about 530 °C" (slide 90; handout p. 16). A noble gas seeded with cesium becomes conducting enough for MHD generation only at about 1700 to 2000 K (roughly 1400 to 1700 °C), which is still well below the 2300 to 2700 °C of the open cycle; that lower requirement is what the comparison intends. A figure of about 530 °C applies only to liquid-metal MHD systems, which are a different class.

[^mhd-eff]: The "conversion efficiency of about 50 %" (slide 93) is the projected efficiency of a **combined** MHD-steam plant. The MHD channel by itself extracts only about 10 to 20 % of the fuel energy, since it can use only the temperature range above about 2000 °C; the rest is recovered by the steam plant.

[^biogas-wood]: Slide 96 says that "the biomass power plant produces biogas from wood mainly comprising forest residue and then burns it." Biogas is the product of **anaerobic digestion** of wet biomass such as manure and food waste (as the same slide says); wood is not digested but **gasified** by partial oxidation to a producer gas (syngas) of carbon monoxide and hydrogen, or, more commonly, burned directly in a boiler.

[^moderator]: Capote & Mandawe (p. 573) describe the moderator as "made of carbon and beryllium." Graphite (carbon) and beryllium are moderators, but most power reactors in the world use **ordinary (light) water**, and CANDU reactors use **heavy water**, as moderator.

[^thermal-shield]: Capote & Mandawe (p. 573) describe the thermal shield as "a device that prevents escape of radiation from the reactor vessel." That is the function of the biological shield outside the vessel. The thermal shield is a steel lining between the core and the reactor vessel that absorbs gamma radiation and fast neutrons, so that the vessel wall is not overheated or embrittled by them.

[^ps2-flux]: A solar flux of 2 kW/m² exceeds the solar constant (1.361 kW/m²) and cannot be received from unconcentrated sunlight at the earth's surface; a flat-plate collector, which does not concentrate, sees at most about 1 kW/m². The value is used as the problem gives it.

[^ps3-well]: The problem asks "what well diameter is needed." The quantity found from the wind's kinetic power is the diameter of the windmill's **wheel** (rotor); the diameter of the well does not enter the calculation.

[^otec-h4]: The handout (p. 21) lists $h_4 = 570.73$ kJ/kg as the "turbine outlet" and also gives the turbine an isentropic efficiency of 85 %, which would otherwise not be used. Taken as the actual exit, it would give a turbine drop of 11.12 kJ/kg and an isentropic drop of $11.12/0.85 = 13.08$ kJ/kg, so the ideal cycle would have an efficiency of $13.08/358.53 = 3.65\ %$, above the Carnot limit of 3.41 % between 20 °C and 10 °C, which is impossible. It is therefore the isentropic exit enthalpy. Read as the actual exit, the answers would be $\dot m_p = 8.99$ kg/s, $\dot m_{warm} = 154$ kg/s, $\dot m_{cold} = 249$ kg/s and $e_{th} = 3.10\ %$; if a key gives these, it has skipped the turbine efficiency.

[^tidal-model]: The handout gives the problem but no formula for the modulated single-pool system. The formulation used here (a cosine tide of period 12.42 h measured from high water, with the pool drawn down through the turbines at the constant rate $aR$ from high-water level at $t_1$) is a standard way of posing the problem, and it makes $a$ the fraction of the range drawn down per hour. Other textbook formulations of the modulated pool (a different datum for time, a sine tide, or a pool drawn down from mean level) give different numbers; a board item of this form will state or imply the formulation, and the method (flow $\rho A\,dy_p/dt$ times head $y_p - y_s$, integrated over the generating period) is the same in all of them.
