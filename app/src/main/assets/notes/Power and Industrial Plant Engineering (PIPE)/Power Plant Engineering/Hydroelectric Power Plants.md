---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Hydroelectric power plants"
subtopic:
  - Hydro plant fundamentals
  - "Types & schemes"
  - "Plant components & layout"
  - "Head, flow & power"
  - Hydraulic turbines
concepts:
  - Hydroelectric power plant; energy conversion; working principle
  - Run-of-river plants with and without pondage; storage plants; pumped storage
  - Classification by load and by head
  - Site selection
  - Reservoir, dam, spillway, trash rack, penstock, surge tank, draft tube, tailrace
  - Impulse and reaction turbines; Pelton, Francis, propeller and Kaplan
  - Gross, net and utilized head; Darcy and Morse friction loss
  - Water power, brake power, generator output; penstock, hydraulic, volumetric, mechanical efficiencies
  - Generator speed, peripheral coefficient and specific speed
  - Hydrograph and flow duration curve
sources:
  - "Agulan, Lesson 6.0 Hydroelectric Power Plant (36 slides)"
  - "Agulan, Lesson 6.0 Hydroelectric Power Plant Problem Solving handout (9 pages, problems 1-6)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 12 Hydroelectric Power Plant: pp. 517-522"
  - "ALCO PIPE problem-and-solution book, Hydro-electric Plant Nos. 1 to 35 (PDF pp. 103 to 113; printed pp. 199 to 218)"
  - "AERC / ALCO Handouts, Power Plant Engineering Day 7, Section II Hydroelectric Power Plant (pp. 4-6)"
  - "Labra, Power Plant Engineering Reviewer (2020), Hydroelectric Power (pp. 56-58)"
  - "PIPE Reviewer Lesson Day 8, Hydro Power Plant (pp. 37-57)"
  - "PIPE Reviewer - Summarized, Hydro-Electric Power Plant (pp. 24-25)"
status: unread
board-subject: PIPE
tags:
  - Hydroelectric-power-plants
  - Hydraulic-turbines
semester: 4th Year - 1st Semester
needs:
  - "[[Hydraulic Turbines]]"
  - "[[Open Channel Flow and Flow Measurement]]"
---

# Hydroelectric Power Plants

> [!abstract] Overview
> - **The hydroelectric plant:** definition, energy conversion and working principle; the plants of the Philippine grid.
> - **Classification:** by water-flow regulation (run-of-river with and without pondage, storage), by load (base, peak, pumped storage) and by head (high, medium, low).
> - **Site selection** and the **components** of the plant, from the reservoir to the tailrace.
> - **Hydraulic turbines:** impulse and reaction; Pelton, Francis, propeller and Kaplan; classification and selection by head and specific speed.
> - **Advantages and disadvantages.**
> - **Performance:** gross, net and utilized heads; friction loss; water, brake and electric power; the efficiency chain; generator speed, peripheral coefficient and specific speed; reservoir energy, hydrograph and flow duration curve.
> - **Worked examples:** all six problems of the Lesson 6.0 handout plus ALCO, AERC Day 7, and catchment-runoff board problems.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 6.0 Hydroelectric Power Plant* (NEUST ME 414, 36 slides; cited as Agulan L6.0) and its *Problem Solving* handout (9 pages, problems 1 to 6; cited as Agulan L6.0 PS); Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 12 *Hydroelectric Power Plant*, pp. 517 to 522 (cited as Capote & Mandawe); ALCO PIPE problem-and-solution book, *Hydro-electric Plant* Nos. 1 to 35 (pp. 199 to 218; cited as ALCO); AERC *Power Plant Engineering Day 7* handout (pp. 4 to 6; cited as AERC Day 7); Labra, *Power Plant Engineering* (2020, pp. 56 to 58; cited as Labra); *PIPE Reviewer Lesson Day 8* (pp. 37 to 57; cited as PIPE Day 8); and *PIPE Reviewer - Summarized* (pp. 24 to 25; cited as PIPE Summarized). The hydroelectric plant is introduced among other plant types in [[Introduction to Power Plants#4.2 Hydroelectric power plant|Introduction to Power Plants, Section 4.2]]; runner velocity triangles and cavitation limits are developed in full in [[Hydraulic Turbines]].

**How to read this pack.** Sections 1 to 6 are description: the definitions, the component functions and the advantage and disadvantage lists carry most of the board's hydro theory questions. Section 7 is the calculation. Every hydro problem is the same energy statement, $P = \gamma Q h$, applied at a different point of the plant with a different head and a different chain of efficiencies; the first task in any problem is to decide **which head** and **which efficiencies** apply.

**Assumed background.** Open-channel discharge, orifice velocity and discharge coefficients ($C_v$, $C_c$, $C_d$), and weir flow ([[Open Channel Flow and Flow Measurement]]); hydraulic turbine classification, Euler turbine equation, velocity triangles, draft-tube cavitation (Thoma factor), and water hammer ([[Hydraulic Turbines]]); hydrostatic pressure head $p/\gamma$, Bernoulli energy bookkeeping, and Darcy friction losses. Specific weight of water $\gamma = 9.81\ \text{kN/m}^3 = 62.4\ \text{lb/ft}^3$.

---

## 1. The hydroelectric power plant

A hydroelectric station sits across a river valley where a concrete or earthfill dam holds back a deep reservoir at high elevation. Heavy steel pipes called penstocks carry pressurized water down from the dam intake into a concrete powerhouse at the river bed, where the water spins a bladed steel runner coupled directly to an electric generator before discharging back to the river below. Because water flows directly from gravitational potential energy into shaft rotation without burning fuel or running a heat engine, the station avoids the Carnot thermal-efficiency ceiling and loses energy only to pipe friction, runner hydraulic losses, bearing friction, and electrical losses in the generator.


> [!info] Hydroelectric power plant
> A **hydroelectric power plant** (hydel) is a power plant in which a **water turbine is the prime mover** for the generation of electrical energy; falling or flowing water is the operating medium of the turbine, which drives the generator *(Agulan L6.0 PS, p. 1; Agulan L6.0, slide 4)*. Capote & Mandawe put it as a facility at which electric energy is produced by hydroelectric generators *(Capote & Mandawe p. 517)*.
>
> **Hydroelectricity** is electricity generated by hydropower, the use of the **gravitational force of falling or flowing water**. It is the most widely used form of renewable energy; once built, a hydro plant produces no direct waste and far less carbon dioxide than a fossil-fuel plant *(Agulan L6.0, slide 4)*.

**Energy conversion** *(Agulan L6.0, slide 5; Agulan L6.0 PS, p. 1)*:

$$\text{Water (potential energy)} \rightarrow \text{water turbine (mechanical energy)} \rightarrow \text{generator (electrical energy)}$$

**Working principle** *(Agulan L6.0, slide 6; Agulan L6.0 PS, p. 1)*. Water stored at a high elevation has **potential energy**; moving water has **kinetic energy**. As the water falls to a lower level its potential energy becomes kinetic energy (in the penstock and, for an impulse turbine, in the jet), and the hydraulic turbine converts that energy into **shaft work**. The generator coupled to the turbine shaft converts the shaft work into electrical energy. There is no thermodynamic cycle in the chain, which is why a hydro plant converts **85 to 90 %** of the water's available energy into electricity, against roughly a third for a fuel-fired plant ([[Introduction to Power Plants#The energy-conversion chain|Introduction to Power Plants, the energy-conversion chain]]).

![[9.10-01-hydroelectric-plant-layout.webp|560]]
*Layout of a storage (dam) plant: reservoir, intake with trash rack, penstock, turbine and generator in the powerhouse, and the downstream outlet. Agulan L6.0, slide 15.*

**Hydroelectric plants in the Philippines** *(Agulan L6.0, slide 14)*:

| Station | Location | Capacity (MW) |
|---|---|---|
| Agus 1 | Marawi, Lanao del Sur | 80 |
| Agua Grande | Pagudpud, Ilocos Norte | 80 |
| Angat | Norzagaray, Bulacan | 218 |
| Magat | Ramon, Isabela | 360 |
| Agus 6 | Iligan | 200 |
| Agusan 2 | Damilag, Manolo Fortich, Bukidnon | 1.6 |
| Ambuklao | Bokod, Benguet | 105 |
| Lon-oy | San Gabriel, La Union | 3.6 |
| Talomo 2B | Mintal, Davao City | 0.3 |
| Talomo 3 | Catalunan Pequeño, Davao City | 1.92 |
| Sabangan | Sabangan, Mountain Province | 14 |
| Linao Cawayan (mini-hydro) | Oriental Mindoro | 3 |

> [!tip] Quick fact
> - Energy chain: gravitational potential energy of water $\rightarrow$ mechanical shaft work in the water turbine $\rightarrow$ electrical energy in the generator.
> - Because no thermodynamic heat cycle is involved, hydro conversion efficiency reaches **85 to 90 %**, compared with roughly 30 to 40 % for fuel-fired thermal plants.

---

## 2. Classification of hydroelectric plants

The slides classify hydro plants three ways *(Agulan L6.0, slide 7; Agulan L6.0 PS, p. 2)*.

### 2.1 By water-flow regulation

River discharge varies from hour to hour and across wet and dry seasons. How much water a station can hold behind its dam determines whether the powerhouse must take the river as it comes, follow daily demand peaks, or deliver steady power through a dry spell.

1. **Run-of-river plant without pondage** diverts stream flow directly into the turbine with no upstream holding basin.
2. **Run-of-river plant with pondage** holds a small working pool behind a low dam to cover daily and weekly load swings.
3. **Plant with a storage reservoir** impounds a large volume behind a high dam to equalize river flow across seasons.

> [!info] Pondage and storage
> **Pondage** is the water held behind the dam of a run-of-the-river plant; it raises the capacity of the stream for a **short period, of the order of a day to a week**, so the plant can follow the daily load *(Agulan L6.0, slides 7 and 10; Labra p. 57)*. **Storage** is water collected in upstream reservoirs; it raises the capacity of the stream over an **extended period of several months** and carries the wet season's water into the dry season *(Agulan L6.0, slides 7 and 10)*.

> [!info] Run-of-river plant without pondage
> A plant that **stores no water and uses the flow as it comes**. There is no control over the flow: in floods or at light load water spills and is wasted; at low river flow the output falls. With good flow it can carry base load; with reduced flow it may supply peaks. The headwater level fluctuates with the flow, and the **firm capacity depends on the minimum flow of the river** *(Agulan L6.0, slide 8)*.

> [!info] Run-of-river plant with pondage
> A run-of-river plant with a small pond behind its dam. The pondage lets the plant draw more than the natural river flow during the peak hours of the day and refill during the light-load hours. **Storage plants** with large reservoirs can work satisfactorily both as base-load and as peak-load plants *(Agulan L6.0, slide 10)*.

![[9.10-03-run-of-river-plants.webp|640]]
*Run-of-river plant without pondage (left: the conduit draws directly from the river) and with pondage (right: a small reservoir behind a low dam). Agulan L6.0, slides 9 and 11.*

> [!tip] Quick fact
> - Pondage smooths the daily load (days); storage carries water over seasons (months).
> - Firm capacity of a run-of-river plant without pondage is set by the minimum river flow.

### 2.2 By load

1. **Base-load plants:** plants with large storage run continuously and take the base of the load curve.
2. **Peak-load plants:** run-of-river plants with pondage, run only during the peak hours.
3. **Pumped-storage plants.**

> [!info] Pumped-storage plant
> A plant with a **head-water pond and a tail-water pond connected through a penstock**, with a reversible pump-turbine (or a separate pump and turbine) at the lower end. During **off-peak hours**, surplus energy from the base-load plants drives the machine as a pump and lifts water from the tail-water pond to the head-water pond, where the energy is stored as potential energy. During **peak hours** the water runs back down through the turbine *(Agulan L6.0, slide 12)*.
>
> The plant consumes more energy in pumping than it returns in generating; its round-trip efficiency is about 70 to 80 %. Its value is economic: it buys cheap off-peak energy from base-load units and sells it at the peak, and it lets the base-load units run at a steady, efficient load ([[Variable Load Problems]]).
>
> Example: pump-motor efficiency 85 % and turbine-generator efficiency 88 %: round trip $(0.85)(0.88) = 74.8\ \%$.

![[9.10-04-pumped-storage-plant.webp|560]]
*Pumped-storage plant: head-water reservoir, penstock, reversible pump-turbine and generator-motor, tail-water pond. Agulan L6.0, slide 13.*

> [!tip] Quick fact
> - **Pumped storage (hydraulic accumulator):** pumps water uphill during off-peak hours using cheap base-load power and generates during peak hours *(Labra p. 57)*.
> - Round-trip efficiency is $e_{\text{rt}} = e_{\text{pm}}\,e_{\text{tg}} \approx 70\text{ to }80\ \%$.

### 2.3 By head

| Class | Head | Turbine |
|---|---|---|
| High-head plant | above 100 m | Pelton wheel (impulse) |
| Medium-head plant | 30 to 100 m | Francis |
| Low-head plant | below 30 m | Kaplan and Francis |

*(Agulan L6.0, slide 7; Agulan L6.0 PS, p. 2)*

The boundaries are not sharp. Capote & Mandawe note that there is **no exact value of the critical head**, so heads are given in ranges; they place the impulse turbine at **150 m and above** *(Capote & Mandawe p. 522)*. Labra similarly classifies plants as **low head (6 to 30 m)**, **medium head (30 to 150 m)**, and **high head (150 m and above)** *(Labra p. 57)*. The selection table of Section 5.5 gives the board-standard overlap in feet.

> [!tip] Quick fact
> - Agulan head classes: **low** $< 30\ \text{m}$, **medium** $30\text{ to }100\ \text{m}$, **high** $> 100\ \text{m}$.
> - Capote & Mandawe and Labra place the high-head impulse threshold at **$150\ \text{m}$ and above**.

---

## 3. Site selection

A hydroelectric dam carries millions of tons of horizontal water thrust and must seal tightly against the canyon walls and river bed. Engineers therefore look first for a narrow gorge underlain by sound, low-permeability bedrock in a low-seismic zone, paired with a steep natural elevation drop and multi-year rainfall runoff that carries minimal silt. If the foundation fractures or the reservoir silts up rapidly, the civil works crack or lose their usable storage long before the turbines wear out.

![[9.10-13-site-selection-catchment-profile.webp|560]]
*Physical site-selection factors: catchment runoff, storage reservoir and siltation zone, sound bedrock foundation, economical gross head $h_g$, powerhouse, tailrace multipurpose use, and transmission access. Based on Agulan L6.0, slide 16 and PIPE Summarized, p. 25.*

**Catchment runoff discharge.** When river gauge records are replaced by watershed rainfall data, the average flow available from a catchment area $A$ receiving average rainfall rate $R_{\text{rain}}$ with runoff fraction $(\%\text{RO})$ is *(PIPE Summarized, p. 25)*:

$$Q = A \cdot R_{\text{rain}} \cdot (\%\text{RO})$$

*(Agulan L6.0, slide 16; Agulan L6.0 PS, p. 4)*

| Factor | What is looked for |
|---|---|
| Availability of water | Run-off data for many years |
| Water storage | Storage for water throughout the year |
| Head of water | The most economical head; possibility of a dam to obtain the required head |
| Geological investigation | Strong foundation; low earthquake frequency |
| Water pollution | Water that will not cause excessive corrosion and damage to metal structures |
| Sedimentation | Low silt load; deposition of silt gradually reduces the reservoir capacity |
| Social and environmental effects | Submerged areas, biodiversity, cultural and historic sites |
| Access to the site | Roads or railway for construction material and heavy machinery |
| Multipurpose use | Irrigation, flood control, navigation and recreation share the high civil-works cost |

> [!tip] Quick fact
> - **Catchment runoff:** $Q = A \cdot R_{\text{rain}} \cdot (\%\text{RO})$; convert annual rainfall (mm/yr or m/yr) to m/s by dividing by $365 \times 86{,}400\ \text{s/yr}$ *(PIPE Summarized, p. 25)*.
> - **Sedimentation** gradually shrinks live reservoir storage; a **silt sluice** is installed near the base of the dam to flush accumulated mud.

---

## 4. Components of the hydroelectric plant

Follow a parcel of water from the still surface of the reservoir to the downstream river to see how every component connects. Water passes through a steel trash rack at the intake, enters a control gate or valve, travels through a pressurized rock tunnel past a vertical surge tank, and accelerates down a steel or reinforced-concrete penstock into the powerhouse. Inside the powerhouse it drives the turbine runner, exits through a diverging draft tube (on reaction units) into the tailrace channel, and returns to the river while the coupled generator feeds a step-up transformer.

The slides list eleven essential components *(Agulan L6.0, slide 17)*: water reservoir, dam, spillway, gate, pressure tunnel, penstock, surge tank, water turbine, draft tube, tailrace, plus the electric generator with its step-up transformer. Capote & Mandawe add the trash rack, silt sluice, and intake valve *(Capote & Mandawe pp. 517 to 518)*; Labra and PIPE Day 8 add the isolated chamber and jet deflector *(Labra p. 57; PIPE Day 8 pp. 46 to 56)*.

![[9.10-05-main-components.webp|560]]
*Components of a hydroelectric plant: reservoir, dam, spillway, trash rack, valve, silt sluice, surge chamber, penstock, turbine, generator, draft tube, tailrace and tailwater. Agulan L6.0, slide 19.*

| Component | Function |
|---|---|
| **Water reservoir** | Stores water in the rainy season and supplies it in the dry season. Its water surface is the **headwater level** *(Agulan L6.0, slide 20)*. |
| **Head water** | The water in the reservoir *(Capote & Mandawe p. 517)*. |
| **Dam** | Raises the water level and so increases both the head and the capacity of the reservoir; usually built across a large river with a drop in elevation *(Agulan L6.0, slide 20)*. Capote & Mandawe describe it as the concrete structure that encloses the reservoir *(p. 518)*; dams are also built of earth or rockfill. |
| **Spillway** | A **safety valve** for the dam: a weir that discharges the overflow downstream when the reservoir is full, so that the head of the plant is maintained and the dam is not overtopped *(Agulan L6.0, slide 20; Capote & Mandawe p. 517)*. |
| **Gate / valve** | Regulates or shuts off the flow of water from the dam into the penstock *(Agulan L6.0, slide 20; Capote & Mandawe p. 518)*. |
| **Trash rack** | A screen that keeps leaves, branches and other debris out of the penstock *(Capote & Mandawe p. 518)*. |
| **Silt sluice** | A chamber that collects mud and through which the mud is discharged *(Capote & Mandawe p. 518)*. |
| **Pressure tunnel** | Carries water from the reservoir to the surge tank *(Agulan L6.0, slide 20)*. |
| **Penstock** | The pipe (steel or reinforced concrete) that carries water from the reservoir or surge tank to the turbine *(Agulan L6.0, slide 20; Capote & Mandawe p. 518)*. |
| **Surge tank (surge chamber)** | Protects the penstock and tunnel from **water hammer** (see below) *(Agulan L6.0, slide 21)*. |
| **Water (hydraulic) turbine** | Converts the energy of the water into mechanical energy at the shaft *(Agulan L6.0, slide 22; Capote & Mandawe p. 518)*. |
| **Draft tube** | Connects the turbine outlet to the tail water, so the turbine can be set above the tailwater level (see below) *(Agulan L6.0, slide 21; Capote & Mandawe p. 518)*. |
| **Tailrace** | The channel that carries the water leaving the turbine back to the river; the water held in it is the **tail water**, and its surface the **tailwater level** *(Agulan L6.0, slide 21; Capote & Mandawe p. 518)*. |
| **Isolated chamber** | Enclosed bay that houses gate hoists, control equipment, or main pipe valves for safe maintenance *(Labra p. 57)*. |
| **Jet deflector** | Pivoted hood on an impulse turbine that diverts the water jet away from the Pelton buckets during sudden load rejection so the needle valve can close slowly without causing water hammer in the penstock *(Labra p. 57)*. |
| **Generator and step-up transformer** | The generator converts the shaft work into electrical energy; the transformer raises the voltage for transmission *(Agulan L6.0, slide 21)*. |

> [!info] Surge tank
> A **surge tank** is a vertical standpipe or chamber, open to the atmosphere at the top, connected to the conduit between the pressure tunnel and the penstock. When the load on the generator falls, the turbine gates must close; the sudden deceleration of the long column of water in the penstock raises its pressure sharply, a **water hammer**. The surge tank lets the rejected water rise in the tank instead, so the pressure surge is absorbed there and does not travel back through the tunnel. When the load rises suddenly, the tank supplies water to the turbine until the flow in the tunnel has accelerated *(Agulan L6.0, slide 21; Capote & Mandawe p. 518)*.[^surge]

> [!info] Draft tube
> A **draft tube** is a metal pipe or concrete tunnel, of **gradually increasing cross-section**, connected to the outlet of a **reaction turbine** and submerged in the tail water *(Agulan L6.0, slide 21)*. It does two things. It lets the turbine be set **above the tailwater level** without losing the head between the turbine and the tailwater, because the column of water in the tube is held at below-atmospheric pressure at the runner outlet. And its diverging shape **recovers part of the kinetic energy** of the water leaving the runner as pressure, which lowers the runner's back pressure further. Reaction turbines are set up to about 5 m (15 ft) above the tail water; higher settings invite cavitation at the runner outlet *(Capote & Mandawe p. 522)*. An **impulse turbine has no draft tube**: its jet and buckets work in air at atmospheric pressure *(Capote & Mandawe p. 522)*. Draft-tube efficiency and the Thoma cavitation limit that fixes the maximum setting height are derived in [[Hydraulic Turbines]].

> [!tip] Quick fact
> The **surge tank** protects against water hammer on load rejection; the **spillway** protects the dam against overtopping.

---

## 5. Hydraulic turbines

Inside the powerhouse, the hydraulic turbine is the rotating steel wheel (the **runner**) mounted on the generator shaft that extracts energy from the incoming water. Depending on the site head, the runner either spins freely in an atmospheric casing where high-speed jets strike cup-shaped buckets around its rim (an impulse machine), or runs completely submerged inside a pressurized spiral scroll where stationary guide vanes steer water inward across curved blades (a reaction machine). Detailed Euler velocity-triangle derivations and cavitation limits live in [[Hydraulic Turbines]]; this section covers the plant-level classification and selection rules tested on the PIPE board.

> [!info] Hydraulic turbine
> A device that converts the energy of water (pressure and kinetic energy) into mechanical energy at the shaft *(Capote & Mandawe p. 518)*. The potential energy of the water entering the turbine through its inlet valve is converted to mechanical energy, which runs the generator; the water is then discharged through the draft tube *(Agulan L6.0, slide 22)*.

### 5.1 Classification

*(Agulan L6.0, slides 23 to 25; Agulan L6.0 PS, pp. 3 to 4)*

**By the nature of the action on the blades.** In an **impulse turbine** (such as the Pelton wheel), the water pressure stays constant at atmospheric pressure across the runner; the entire pressure drop occurs in the stationary nozzles, and the runner absorbs only the kinetic energy of the free jet. In a **reaction turbine** (such as the Francis and Kaplan units), the water completely fills the runner passages and its pressure drops as it flows across the moving blades, so both pressure change and velocity change produce torque.

**By the direction of flow through the runner.** Flow moves mainly parallel to the shaft axis in **axial-flow** machines (Kaplan and propeller turbines), perpendicular to the shaft axis in **radial-flow** machines, and with both radial and axial components in **mixed-flow** machines. The modern Francis turbine is mixed flow: water **enters radially and leaves axially**.

**By the axis of the shaft.** The board convention places the Pelton turbine on a **horizontal** shaft and the Francis, propeller, and Kaplan turbines on a **vertical** shaft.[^pelton-axis]

**By specific speed** (the specific speed is defined in Section 7.5; these values are metric specific speeds, with $N$ in rpm, power in kW and head in m):[^ns-units]

| Runner | Slow | Medium | Fast |
|---|---|---|---|
| Pelton | 5 to 15 | 16 to 30 | 31 to 70 |
| Francis | 60 to 150 | 151 to 250 | 251 to 400 |
| Kaplan | 300 to 450 | 451 to 700 | 701 to 1100 |

*(Agulan L6.0, slide 23)*

> [!tip] Quick fact
> - Metric specific speeds (kW, m) are roughly **3.81 times** the English values (hp, ft): Pelton 5 to 70 metric ($pprox 1.3$ to 18 English), Francis 60 to 400 metric ($pprox 16$ to 105 English), Kaplan 300 to 1100 metric ($pprox 79$ to 288 English).

### 5.2 Impulse turbine: the Pelton wheel

> [!info] Pelton wheel (impulse turbine)
> Also called the **tangential wheel**. It uses the **kinetic energy of a high-velocity jet**, which acts on only a small part of the circumference at any instant *(Agulan L6.0, slide 26; Capote & Mandawe p. 522)*. Water under pressure enters a stationary nozzle, where its pressure energy becomes velocity energy; the runner absorbs that kinetic energy *(Capote & Mandawe p. 520)*. The movement of the water is **tangential** to the wheel.
>
> Each jet strikes a **splitter** in the middle of a bucket and divides into two equal streams, which flow round the inner curve of the bucket and leave in a direction nearly opposite to that of the incoming jet. The change in momentum of the water produces an impulse on the buckets, and the impulse produces the torque on the shaft *(Agulan L6.0, slide 26)*.
>
> Suited to **high heads and small flows**; no draft tube; typical efficiency **80 to 90 %** *(Capote & Mandawe p. 522)*.

![[9.10-06-pelton-wheel.webp|560]]
*Pelton runner (left) and a Pelton installation: reservoir, penstock with surge tank, and the nozzle directing the jet on the wheel (right). Agulan L6.0, slide 27.*

> [!tip] Quick fact
> Pelton wheel: impulse, tangential flow, high head, low flow, no draft tube.

### 5.3 Reaction turbines (Francis and Kaplan)

> [!info] Reaction turbine
> A turbine that develops power from the **combined action of pressure and velocity** of water that **completely fills the runner** and the water passages *(Capote & Mandawe p. 522)*; the nozzles, in effect, are mounted on the moving element *(Capote & Mandawe p. 520)*. Flow is radial or mixed in the Francis type and axial in the propeller and Kaplan types. Reaction turbines carry a draft tube, and their conversion efficiency, about **85 to 95 %**, is usually higher than that of the impulse turbine *(Capote & Mandawe p. 522)*.

> [!info] Francis turbine
> A reaction turbine for **medium head**, named after James B. Francis, who developed it *(Agulan L6.0, slide 28; Capote & Mandawe p. 522)*.[^francis] Usually installed with the axis vertical. Water enters through the **spiral casing (volute)** that surrounds the guide vanes; the casing is shaped so that the water keeps its speed as it is distributed round the runner. The **guide vanes (wicket gates)** direct it on to the runner blades at the best angle. As the water passes through the runner its pressure and angular momentum fall, and that reaction drives the runner *(Agulan L6.0, slide 28)*. Efficiency **90 to 94 %** *(Capote & Mandawe p. 522)*.

![[9.10-07-francis-turbine.webp|560]]
*Francis turbine: cutaway of the spiral casing and runner (left) and its installation below a medium-to-high head reservoir, with guide vanes, runner, draft tube and tailrace (right). Agulan L6.0, slide 29.*

> [!info] Propeller and Kaplan turbines
> Axial-flow reaction turbines for **low heads and large flows** *(Agulan L6.0, slide 30; Capote & Mandawe p. 522)*.
>
> - **Propeller turbine (fixed blades):** few, fixed blades; efficiency about **80 %** *(Capote & Mandawe p. 522)*.
> - **Kaplan turbine (adjustable blades):** the blade pitch is adjusted with the load, so the efficiency stays high, about **93 %**, over a wide range of flow *(Capote & Mandawe p. 522)*.
>
> The guide vanes give the incoming flow a swirl suited to the runner; the passage then turns the radial inflow to the axial direction. The axial flow, with its swirl, gives up linear and angular momentum to the blades to produce shaft torque *(Agulan L6.0, slide 30)*.

![[9.10-08-kaplan-turbine.webp|420]]
*Kaplan turbine in section: generator above, vertical shaft, adjustable-blade runner at the bottom. Agulan L6.0, slide 31.*

![[9.10-02-heads-reaction-and-impulse-plants.webp|520]]
*Reaction-turbine plant (A) and impulse-turbine plant (B). In the reaction plant the gross head runs down to the tailwater, since the draft tube recovers the height of the turbine above it. In the impulse plant the gross head ends at the nozzle; the height $z$ of the wheel above the tailwater cannot be used. Capote & Mandawe p. 517.*

> [!tip] Quick fact
> Francis: reaction, mixed flow (radial in, axial out), medium head. Kaplan: reaction, axial flow, adjustable blades, low head, large flow.

### 5.4 Impulse and reaction turbines compared

| | Impulse (Pelton) | Reaction (Francis, propeller, Kaplan) |
|---|---|---|
| Where the pressure drop occurs | In the nozzle only | In the guide vanes and the runner |
| Runner passages | Partly filled, at atmospheric pressure | Completely filled, under pressure |
| Energy used by the runner | Kinetic energy of the jet | Pressure and kinetic energy |
| Flow direction | Tangential | Radial or mixed (Francis); axial (Kaplan) |
| Draft tube | None | Required |
| Head | High | Medium (Francis); low (Kaplan) |
| Flow | Small | Medium to large |
| Typical efficiency | 80 to 90 % | 85 to 95 % |

*(Agulan L6.0, slides 25 to 30; Capote & Mandawe pp. 520 to 522)*

### 5.5 Selection of turbine by head

| Net head | Metric equivalent | Turbine |
|---|---|---|
| Up to 70 ft | up to 21 m | Propeller type |
| 70 to 110 ft | 21 to 34 m | Propeller or Francis |
| 110 to 800 ft | 34 to 244 m | Francis |
| 800 to 1300 ft | 244 to 396 m | Francis or impulse |
| 1300 ft and above | 396 m and above | Impulse |

*(Agulan L6.0, slide 32; Agulan L6.0 PS, p. 4; Capote & Mandawe p. 521)*

For capacity, the slides add: **small capacity, propeller turbine; medium capacity, Francis; high capacity, impulse** *(Agulan L6.0, slide 32)*. The head sets the type because it sets the jet or runner velocity, $\sqrt{2gh}$: at high head a few small jets carry the power at a reasonable wheel speed; at low head only a runner that passes a very large flow axially can develop the power at a speed a generator can use. The specific speed of Section 7.5 puts the same argument in one number.

![[9.10-15-turbine-selection-head-ns.webp|560]]
*Turbine selection envelope relating net head $h$ to metric and English specific speed $N_s$, with Philippine board head cutoffs (70, 110, 800, and 1300 ft). Based on Agulan L6.0, slides 23 and 32, Capote & Mandawe p. 521, and AERC Day 7, p. 4.*

> [!tip] Quick fact
> - Board head cutoffs (AERC Day 7, p. 4; Capote & Mandawe p. 521): **up to 70 ft** Propeller/Kaplan, **70 to 110 ft** Propeller or Francis, **110 to 800 ft** Francis, **800 to 1300 ft** Francis or Impulse, **1300 ft and above** Impulse (Pelton).
> - Typical efficiencies: **Francis** 90 to 94 %, **Kaplan** about 93 %, **Propeller (fixed blade)** about 80 %, **Pelton (impulse)** 80 to 90 % *(Capote & Mandawe p. 522; Labra p. 57)*.

---

## 6. Advantages and disadvantages

Compared with a steam or diesel plant of the same megawatt rating, a hydroelectric station trades heavy up-front civil construction for decades of zero-fuel operation. Pouring a concrete dam and excavating pressure tunnels tie up capital for years before the first kilowatt-hour is sold, yet once commissioned the station operates with simple rotating machinery, fast start-up, and minimal staffing *(Agulan L6.0, slides 33 to 34; Agulan L6.0 PS, p. 5)*.

![[9.10-14-hydro-vs-thermal-tradeoffs.webp|560]]
*Qualitative engineering comparison of hydroelectric versus thermal (steam and diesel) power plants across efficiency, service life, operating cost, load response, capital cost, and erection time. Based on Agulan L6.0, slides 33 to 34.*

**Advantages**

1. **No fuel cost:** water is the cheapest primary energy source, so running cost stays very low.
2. **Clean, renewable fluid:** water is naturally replenished by the hydrologic cycle and produces no smoke, ash, or direct combustion waste.
3. **High reliability and long service life:** rugged low-speed hydraulic machinery operates for 50 to 100 years with very low maintenance charges.
4. **Multipurpose civil works:** the same dam and reservoir also serve flood control, irrigation, municipal water supply, and navigation.
5. **Favorable site land cost and staffing:** stations are built away from dense urban areas and require fewer operating and supervising staff than thermal plants.
6. **Strong variable-load response:** units start and synchronize in minutes, and Kaplan or Pelton units maintain high efficiency across variable loads.[^part-load]

**Disadvantages**

1. **Very high initial capital cost:** dam construction and rock tunneling dominate the total investment.
2. **Long erection period:** civil works and reservoir impounding take substantially longer to build than a thermal station.
3. **Long transmission lines:** suitable high-head valleys lie far from urban load centers, which adds transmission capital cost and line losses.
4. **Hydrological dependence:** firm output depends on rainfall and river runoff, which fluctuate across seasons and drought years, while reservoir surface area loses water to evaporation.

> [!tip] Quick fact
> - Hydroelectric plants have **high capital cost and long construction time**, paired with **zero fuel cost, long service life, and rapid start-up for peaking duty**.

---

## 7. Performance of the hydroelectric plant

### 7.1 Heads

![[9.10-12-heads-of-a-hydroelectric-plant.webp|560]]
*The heads of a hydroelectric plant: headwater elevation (HWE) and tailwater elevation (TWE) above a datum, the gross head $h_g$ between them, the friction loss $h_f$ in the conduit, and the net head $h_e$ available at the turbine. Agulan L6.0 PS, p. 6.*

> [!info] Gross head
> The **gross head** (available head, head on site) is the difference between the **headwater and tailwater elevations** *(Agulan L6.0 PS, p. 6; Capote & Mandawe p. 518)*.
>
> Formula: $h_g = \text{HWE} - \text{TWE} = h_{hw} - h_{tw}$[^hw-symbol]
>
> Units: m (ft)
>
> Example: headwater at elevation 420 m, tailwater at 305 m: $h_g = 115$ m.

> [!info] Friction head loss
> The head lost by the flow in the conduit (pressure tunnel and penstock) to the frictional disturbances set up by the moving water against its containing conduit and to intermolecular friction *(Capote & Mandawe p. 518)*.
>
> Formula (Darcy): $h_f = \dfrac{fLv^2}{2gD}$ $\qquad$ Formula (Morse): $h_f = \dfrac{2fLv^2}{gD}$
>
> $f$ = coefficient of friction; $L$ = length of penstock, fittings included; $v$ = velocity of water; $D$ = inside diameter *(Agulan L6.0 PS, p. 6; Capote & Mandawe p. 518)*.
>
> Units: m (ft)
>
> The friction loss is usually given as a **percentage of the gross head** *(Agulan L6.0 PS, p. 6; Capote & Mandawe p. 518)*.

The Darcy and Morse equations are the same law written with two different friction factors. The Darcy factor $f_D$ is four times the **Fanning factor** $f_F$; writing $f_D = 4f_F$ in the Darcy equation gives $4f_F L v^2/(2gD) = 2f_F L v^2/(gD)$, which is the Morse form. A problem that gives $f = 0.005$ is using the Fanning factor (Morse form); one that gives $f = 0.02$ is using the Darcy factor. Putting a Fanning value into the Darcy equation understates the loss by a factor of four. When a board problem states a friction factor without naming the formula, use the **Darcy equation** by default unless the value is clearly Fanning-scale ($f \approx 0.005$ or smaller) *(PIPE Summarized, p. 24)*.

> [!info] Net (effective) head
> The **net head** is the gross head less the friction head loss; it is the head actually available at the turbine *(Agulan L6.0 PS, p. 7; Capote & Mandawe p. 519)*.
>
> Formula: $h = h_e = h_g - h_f$
>
> Example: $h_g = 115$ m with a friction loss of 4 % of the gross head: $h = (0.96)(115) = 110.4$ m.

> [!info] Penstock efficiency
> The ratio of the net head to the gross head; equivalently, of the water power at the turbine to the power the water would have with the whole gross head *(Agulan L6.0 PS, p. 7; Capote & Mandawe p. 519)*.
>
> Formula: $e_p = \dfrac{\gamma Q h}{\gamma Q h_g} = \dfrac{h}{h_g}$
>
> Example: $110.4/115 = 96.0\ \%$.

**Velocity at the gate when it is not given.** Taking the reservoir and the gate as a control volume, the potential energy of the water at the depth of the gate becomes kinetic energy in the jet through it *(Agulan L6.0 PS, p. 7)*:

$$mgh_{gL} = \frac{mv^2}{2} \quad\Rightarrow\quad v = C_v\sqrt{2gh_{gL}}$$

where $h_{gL}$ is the vertical distance from the headwater surface to the centre of the gate and $C_v$ = 0.97 to 0.99 is the velocity coefficient. The flow is then $Q = A C_v\sqrt{2gh_{gL}}$ for an opening of area $A$.[^cv-cd]

> [!tip] Quick fact
> - Impulse turbine: the gross head ends at the nozzle; the height of the wheel above the tailwater is lost. A reaction turbine with a draft tube uses it.
> - Head loss quoted as a percentage is a percentage of the **gross** head: $h = h_g(1 - \%)$ and $h_g = h/(1 - \%)$; head-water elevation = tail-water elevation + $h_g$ *(ALCO Nos. 2, 4, 25)*.

### 7.2 Head at the turbine inlet

When pressure and velocity are measured at the turbine inlet, the net head is the total energy per unit weight of the water there, measured above the level to which the turbine can use it.

> [!info] Head on an impulse (Pelton) turbine
> The head at the nozzle inlet is its pressure head plus its velocity head *(Agulan L6.0 PS, p. 8; Capote & Mandawe p. 520)*:
>
> Formula: $h = \dfrac{p}{\gamma} + \dfrac{v^2}{2g}$
>
> The wheel runs in air, so the height of the nozzle above the tailwater is not part of the head (figure 9.10-02, B).
>
> Example: 2.5 MPa and 30 m/s at the nozzle inlet: $h = 2500/9.81 + 30^2/19.62 = 254.84 + 45.87 = 300.7$ m.

> [!info] Head on a reaction (Francis or Kaplan) turbine
> At the casing inlet A, the available energy per unit weight equals the pressure head $p/\gamma$, the inlet velocity head $V_A^2/(2g)$, and the elevation $z$ above tailwater, minus the exit velocity head $V_B^2/(2g)$ leaving the draft tube at B *(Capote & Mandawe p. 520; Agulan L6.0 PS, p. 8)*:[^vB]
>
> Formula: $h = \dfrac{p}{\gamma} + z + \dfrac{V_A^2 - V_B^2}{2g}$
>
> The draft tube makes the height $z$ usable, which is why it appears here and not in the impulse formula. When the exit velocity is not given it is taken as negligible.

> [!example] Worked Example 11. Heads from gauge data, in SI and English units (ALCO, Hydro-electric Plant Nos. 23, 24, 31, 32 and 35, pp. 211 to 218)
> **No. 23 (gauge reading).** A Francis turbine has a vertical draft tube; the reservoir is 50 m above the spiral-casing centre line and the inlet velocity is 5 m/s. The key takes the total head at the casing equal to 50 m (no loss): $\dfrac{p}{\gamma} + \dfrac{v^2}{2g} = 50$, so $p = (9.81)(50 - 1.274) = 478.0\ \text{kPa} = 478 \times \dfrac{14.7}{101.325} = 69.35\ \text{psi}$ (choice A).
>
> **No. 24.** With $\eta_h = 0.86$, $\eta_o = 0.83$ and no leakage ($\eta_v = 1$): $\eta_m = \dfrac{\eta_o}{\eta_h\eta_v} = \dfrac{0.83}{0.86} = 96.5\ \%$ (choice C).
>
> **No. 31.** The key treats the 38 m as the pressure head at the inlet; the velocity is 5 m/s and the casing centre is 1 + 3 = 4 m above the tailrace: $h = 38 + 4 + \dfrac{5^2}{2(9.81)} = 43.27\ \text{m}$ (choice B).
>
> **No. 32 (speed factor).** 275 kPa at the inlet, 0.35 m/s, runner 550 mm at 520 rpm: $h = \dfrac{275}{9.81} + \dfrac{0.35^2}{2(9.81)} = 28.04\ \text{m}$; $\quad \phi = \dfrac{\pi(0.55)(520/60)}{\sqrt{2(9.81)(28.04)}} = 0.638$ (choice A).
>
> **No. 35 (English units).** Pressure head 100 ft, elevation 10 ft, velocity 20 ft/s: $h = 100 + 10 + \dfrac{20^2}{2(32.2)} = 116.2\ \text{ft}$ (choice D).
>
> > [!success] Answer
> > 69.35 psi; 96.5 %; 43.27 m; 0.638; 116.2 ft.

### 7.3 Power chain from water to busbar

> [!info] Water power
> The **water power** is the rate at which the water delivers energy to the turbine: its weight flow times the net head *(Agulan L6.0 PS, p. 7; Capote & Mandawe p. 519)*.[^wp-def]
>
> Formula: $WP = \gamma Q h$
>
> Units: with $\gamma = 9.81\ \text{kN/m}^3$, $Q$ in m³/s and $h$ in m, $WP$ is in kW. In English units, $WP = \gamma Q h/550$ hp with $\gamma = 62.4\ \text{lb/ft}^3$, $Q$ in ft³/s and $h$ in ft.
>
> Example: $Q = 10\ \text{m}^3/\text{s}$, $h = 50$ m: $WP = (9.81)(10)(50) = 4905$ kW.

> [!info] Turbine efficiency, brake power and generator output
> The **turbine efficiency** is the ratio of the turbine's shaft (brake) power to the water power *(Capote & Mandawe p. 519)*;[^et-def] the **generator efficiency** is the ratio of the generator output to the turbine output *(Capote & Mandawe p. 519)*.
>
> Formula: $e_t = \dfrac{BP}{WP}$, $\qquad BP = \gamma Q h\, e_t$, $\qquad EP = \gamma Q h\, e_t\, e_g$
>
> Example: $WP = 4905$ kW, $e_t = 0.88$, $e_g = 0.96$: $BP = 4316$ kW and $EP = 4144$ kW.

The whole plant can be read as one chain from the reservoir to the busbar:

$$EP = \gamma Q h_g \times e_p \times e_t \times e_g$$

The product $e_p e_t e_g$ is the **overall plant efficiency** based on the gross head; $e_t e_g$ alone is the overall **generation efficiency** based on the net head. Problems usually say which one they give, and the answer depends on it.

> [!tip] Quick fact
> - Turbine efficiency = brake power / water power; generator efficiency = electric output / brake power.
> - Overall generation efficiency ($e_t e_g$) and overall plant efficiency ($e_p e_t e_g$) are different numbers.
> - Annual energy $E = P\times 8760\ \text{h}\times\text{(plant factor)}$; for a stated operating period use days $\times$ 24 *(ALCO Nos. 1, 18, 19, 25)*. A plant of 1 m³/s at 140 m with 95 % turbine and 95 % generator makes 1239.5 kW and 10.86 GWh a year, worth P6.51 million at P0.60/kWh *(ALCO No. 19)*.
> - The smallest flow that gives a stated power is at 100 % efficiency: $\dot m = P/(gh)$; 50 MW at 100 m needs 50.97 m³/s, i.e. 50,968 kg/s *(ALCO No. 33)*. Flow units: 1 m³/s = 35.3 cfs; 1 m³/min = 1/60 m³/s.

### 7.4 The three efficiencies inside the turbine

The turbine efficiency itself is the product of three losses, each with its own place in the machine *(Agulan L6.0 PS, p. 8; Capote & Mandawe p. 521)*.

> [!info] Hydraulic efficiency
> The ratio of the **utilized head** to the net head. The utilized head is the net head less the hydraulic loss $h_{gL}$ in the guide vanes and blades (here $h_{gL}$ is the runner loss, not the gate depth of Section 7.1; passage friction, entry shock, and exit kinetic energy leaving the runner).
>
> Formula: $e_h = \dfrac{h_u}{h} = \dfrac{h - h_{gL}}{h} = 1 - \dfrac{h_{gL}}{h}$, $\qquad h_u = e_h h$
>
> Example: $h = 43.82$ m, $e_h = 0.85$: $h_u = 37.25$ m.

> [!info] Volumetric efficiency
> The ratio of the water that actually passes through the runner to the water supplied; the rest, $Q_L$, leaks past the runner through the clearances.
>
> Formula: $e_v = \dfrac{Q - Q_L}{Q} = 1 - \dfrac{Q_L}{Q}$

> [!info] Mechanical efficiency
> The ratio of the shaft (brake) power to the power the water delivers to the blades; the difference is the friction power of the bearings and seals.[^em-def]
>
> Formula: $e_m = \dfrac{BP}{\text{blade power}} = \dfrac{\text{blade power} - FP}{\text{blade power}}$

> [!info] Overall (total) turbine efficiency
> Formula: $e_o = e_h\, e_m\, e_v$
>
> With negligible leakage, $e_v = 1$ and $e_m = e_o/e_h$.
>
> Example: $e_o = 0.82$, $e_h = 0.85$, no leakage: $e_m = 0.82/0.85 = 96.5\ \%$.

> [!tip] Quick fact (mechanical efficiency from the other two)
> $e_m = \dfrac{e_{overall}}{e_he_v}$, with $e_v = 1$ when leakage is neglected or not given *(ALCO No. 24)*.

### 7.5 Speed relations and specific speed

> [!info] Generator speed
> A hydro generator is a synchronous machine; its speed is fixed by the grid frequency and its number of poles *(Agulan L6.0 PS, p. 7; Capote & Mandawe p. 520)*.
>
> Formula: $N = \dfrac{120f}{P}$
>
> $N$ = speed, rpm; $f$ = frequency, Hz (60 Hz in the Philippines); $P$ = number of poles, always **even**.
>
> Example: 60 Hz, 24 poles: $N = 7200/24 = 300$ rpm. Hydro turbines at medium and high head run slowly compared with steam turbines (3600 rpm, 2 poles), so their generators carry many poles.

> [!info] Peripheral coefficient (speed ratio)
> The ratio of the **peripheral velocity** of the runner to the **spouting velocity** $\sqrt{2gh}$ of the water under the net head *(Agulan L6.0 PS, p. 8; Capote & Mandawe p. 521)*.
>
> Formula: $\phi = \dfrac{V_p}{\sqrt{2gh}} = \dfrac{\pi D N}{\sqrt{2gh}}$
>
> $D$ = runner diameter, m; $N$ = speed in **revolutions per second**. With $N$ in rpm, $V_p = \pi D N/60$.
>
> For a Pelton wheel $\phi$ is about 0.43 to 0.47; the bucket speed is close to half the jet speed, the condition for the jet to leave the bucket with the least kinetic energy. Friction on the bucket surfaces moves the best value a little below 0.5.

> [!info] Specific speed
> The speed at which a geometrically similar runner would turn if it were made just large enough to develop **unit power under unit head**. It is the one number that places a runner among the types, because it combines the three quantities the site and the generator fix: power, head and speed *(Capote & Mandawe p. 521; Agulan L6.0 PS, p. 8)*.
>
> Formula (English units): $N_s = \dfrac{N\sqrt{\text{hp}}}{h^{5/4}}$, $\quad N$ in rpm, $h$ in ft
>
> Formula (SI inputs): $N_s = \dfrac{0.2623\,N\sqrt{\text{kW}}}{h^{5/4}}$, $\quad N$ in rpm, $h$ in m
>
> The power is the power of **one runner** (one unit).
>
> Example: $N = 400$ rpm, 1986 kW per unit, $h = 60$ m: $N_s = (0.2623)(400)(44.56)/166.99 = 28.0$.

The constant 0.2623 is a unit conversion, not a new definition. Substituting $\text{hp} = \text{kW}/0.746$ and $h_{\text{ft}} = h_{\text{m}}/0.3048$ in the English formula gives

$$N_s = \frac{N\sqrt{\text{kW}/0.746}}{(h/0.3048)^{5/4}} = \left[\frac{0.3048^{5/4}}{\sqrt{0.746}}\right]\frac{N\sqrt{\text{kW}}}{h^{5/4}} = 0.2622\,\frac{N\sqrt{\text{kW}}}{h^{5/4}}$$

so the SI-looking formula returns the **English** specific speed from SI data. The metric specific speed $N\sqrt{\text{kW}}/h^{5/4}$ (m) is about $1/0.2622 = 3.81$ times the English value; the specific-speed table of Section 5.1 is in that metric form.[^ns-units] A higher specific speed means a runner that passes more flow for its size at a given head: Pelton wheels have the lowest values, Kaplan turbines the highest.

> [!warning] Convention flag: specific-speed units and chart readings
> Three conventions apply to the ALCO hydro problems: (1) specific speed is taken in **English units** (rpm, hp, ft) as noted in Trap 6 of Appendix B; (2) rated speed in Nos. 22 and 27 comes from **"MRII charts and tables"**, which give a specific speed (33 at 418 ft, 29 at 472 ft) that the problem does not state and that cannot be derived from the data, so those two are quoted as given; (3) friction in a Pelton penstock (Nos. 14 and 20) uses the **Morse (Fanning) coefficient** with the jet velocity $\sqrt{2gh}$ as the pipe velocity (Sections 7.1 and 7.5).

> [!example] Worked Example 10. Specific speed to rated speed and number of poles (ALCO, Hydro-electric Plant Nos. 7, 8, 22 and 27, pp. 203, 209, 211, 213)
> **Basis.** English-unit specific speed $N_s = \dfrac{N\sqrt{\text{hp}}}{h_{ft}^{5/4}}$, 1 hp = 0.746 kW, 1 m = 3.281 ft; the turbine power is that of one unit.
>
> **No. 7.** Brake power 1800 kW, 450 rpm, net head 30 m: $\text{hp} = 1800/0.746 = 2413$; $h = 30(3.281) = 98.43$ ft
>
> $N_s = \dfrac{450\sqrt{2413}}{98.43^{1.25}} = 71.3$ (choice D, 71.29)
>
> **No. 8.** $N_s = 75$ at 450 rpm under 20 m (65.62 ft), generator efficiency 90 %: $\sqrt{\text{hp}} = \dfrac{75(65.62)^{1.25}}{450} = 31.13$, $\text{hp} = 969$; $\quad P_{gen} = (969)(0.746)(0.90) = 650.5\ \text{kW}$ (choice C)
>
> **No. 22 (ME Board October 1985).** Gross head $194 - 60 = 134$ m less a 6.5 m loss gives $h = 127.5$ m (418.3 ft); $Q = 5$ m³/s; $\eta_T = 0.90$: $P = (9.81)(5)(127.5)(0.90) = 5628.5$ kW $= 7545$ hp. The key reads $N_s = 33$ from a chart for a Francis turbine at that head:
>
> $N = \dfrac{33(418.3)^{1.25}}{\sqrt{7545}} = 718.8\ \text{rpm}$; $\quad P_{poles} = \dfrac{120(60)}{718.8} = 10.02 \Rightarrow 10$ poles (choice B)
>
> **No. 27 (ME Board October 1989).** A 20 MW generator (96 %) is coupled to a Francis turbine (80 %); gross head 150 m, loss 4 %. Then $h = 144$ m (472.5 ft), turbine power $20{,}000/(0.96 \times 0.746) = 27{,}927$ hp; the key reads $N_s = 29$ from a chart, so $N = 29(472.5)^{1.25}/\sqrt{27{,}927} = 382$ rpm, and the nearest standard speed is 400 rpm (choice C; $P = 120(60)/400 = 18$ poles).
>
> **No. 26** (same plant): $Q = \dfrac{20{,}000}{(9.81)(144)(0.80)(0.96)} = 18.43\ \text{m}^3/\text{s} = 651\ \text{cfs}$.
>
> > [!success] Answer
> > No. 7: 71.3. No. 8: 650.5 kW. No. 22: 10 poles. No. 27: 400 rpm, 18 poles. No. 26: 651 cfs.

> [!tip] Quick fact
> - Specific speed uses the power of **one unit**, not of the whole station; establish its units first.
> - Peripheral coefficient uses $N$ in rev/s; specific speed and generator speed use rpm.
> - $120f/N$ must be an even integer for a synchronous speed.
> - Pelton wheel diameter: $D = \dfrac{\phi\sqrt{2gh}}{\pi N}$ with $N$ in rev/s; $\phi = 0.45$, $h = 150$ m, 300 rpm gives $D = 1.55$ m *(ALCO No. 30)*. Friction factor from a pressure drop: $f = \dfrac{\Delta p}{\gamma}\cdot\dfrac{2gD}{Lv^2}$ (Darcy); 172.4 kPa over 304.8 m of 152.4 mm pipe at 3.05 m/s gives $f = 0.0185$ *(ALCO No. 28)*.

### 7.6 Energy of a reservoir and of a river

> [!info] Energy stored in a reservoir
> Water of volume $V$ that falls through a head $h$ releases $\gamma V h$ of energy; a reservoir of surface area $A$ whose level falls by $\Delta y$ has given up a volume $V = A\,\Delta y$.
>
> Formula: $E = \gamma V h = \rho g A\,\Delta y\, h$
>
> Units: J (with $\rho$ in kg/m³, $A$ in m², $\Delta y$ and $h$ in m); $1\ \text{kWh} = 3.6\times10^6$ J.

> [!info] Kinetic power of a stream
> A run-of-river machine placed in an open stream without a dam (a current or in-stream turbine) has no head to work with, only the **kinetic energy** of the flow. The kinetic power carried by a stream of cross-section $A$ and velocity $v$ is the mass flow $\rho A v$ times the kinetic energy per unit mass $v^2/2$.
>
> Formula: $P = \tfrac12 \rho A v^3$
>
> Example: $A = 18\ \text{m}^2$, $v = 2.5$ m/s: $P = (0.5)(1000)(18)(2.5)^3 = 140.6$ kW (Worked Example 5).

> [!info] Hydrograph and flow duration curve
> A **hydrograph** is the graph of the discharge of a river against time (daily, monthly or yearly mean flows), in chronological order. The area under it is the volume of water that passed.
>
> A **flow duration curve** is obtained by rearranging the same flows in **descending order** and plotting each against the percentage of time during which that flow is **equalled or exceeded**. It shows at a glance the flow available for any fraction of the year; the flow available 100 % of the time sets the **firm (primary) power** of a run-of-river plant.
>
> The **mean flow** is the total volume over the period divided by the period.

> [!tip] Quick fact
> A stream with no head has only kinetic power, $\tfrac12\rho A v^3$, not $\gamma Q h$.

---

### 7.7 Worked examples

> [!example] Worked Example 1. Francis turbine with a vertical draft tube (Sample Problem 1)
> A Francis turbine is installed with a vertical draft tube. The pressure gauge located at the penstock leading to the turbine casing reads 372.6 kPa and the velocity of water at inlet is 6 m/s. The discharge is 2.5 m³/s. The hydraulic efficiency is 85 % and the overall efficiency is 82 %. The top of the draft tube is 1.5 m below the centreline of the spiral casing, while the tailrace level is 2.5 m below the top of the draft tube. There is no velocity of whirl at the top or bottom of the draft tube and leakage losses are negligible. Calculate (a) the net effective head, (b) the brake power, (c) the plant output for a generator efficiency of 92 %, (d) the mechanical efficiency *(Agulan L6.0 PS, p. 9)*.
>
> **Basis.** The gauge is at the casing centreline (point A); the head is measured above the tailrace level; the velocity at the draft-tube exit is negligible; $\gamma = 9.81\ \text{kN/m}^3$.
>
> ![[9.10-11-problem-1-francis-heads.webp|440]]
>
> **(a) Net head**
>
> $z = 1.5 + 2.5 = 4.0\ \text{m}$
>
> $\dfrac{p}{\gamma} = \dfrac{372.6\ \text{kPa}}{9.81\ \text{kN/m}^3} = 37.982\ \text{m}$
>
> $\dfrac{V_A^2}{2g} = \dfrac{(6\ \text{m/s})^2}{2(9.81\ \text{m/s}^2)} = 1.835\ \text{m}$
>
> $h = \dfrac{p}{\gamma} + z + \dfrac{V_A^2}{2g} = 37.982 + 4.0 + 1.835 = 43.817\ \text{m}$
>
> **(b) Brake power**
>
> $WP = \gamma Q h = (9.81\ \text{kN/m}^3)(2.5\ \text{m}^3/\text{s})(43.817\ \text{m}) = 1074.6\ \text{kW}$
>
> $BP = WP\,e_o = (1074.6)(0.82) = 881.2\ \text{kW}$
>
> **(c) Plant output**
>
> $EP = BP\,e_g = (881.2)(0.92) = 810.7\ \text{kW}$
>
> **(d) Mechanical efficiency** (no leakage, $e_v = 1$)
>
> $e_m = \dfrac{e_o}{e_h\,e_v} = \dfrac{0.82}{(0.85)(1)} = 0.9647$
>
> > [!success] Answer
> > (a) $h = 43.82$ m; (b) $BP = 881.2$ kW; (c) $EP = 810.7$ kW; (d) $e_m = 96.5\ \%$.
>
> The "no whirl" condition means the water leaves the runner and the draft tube with no rotational component, so no energy is carried out as swirl; with negligible exit velocity the whole of $p/\gamma + z + V_A^2/2g$ is available. The utilized head is $(0.85)(43.817) = 37.24$ m; the other 6.57 m is hydraulic loss in the runner.

> [!example] Worked Example 2. Design of a Pelton wheel (Sample Problem 2)
> A Pelton wheel has to be designed for the following specifications: power to be developed 6000 kW, net head available 300 m, speed 550 rpm, ratio of jet diameter to wheel diameter 1/10, overall efficiency 0.85. Assuming the velocity coefficient $C_v = 0.98$ and speed ratio $\phi = 0.46$, find (a) the quantity of water required, (b) the diameter of the wheel, (c) the diameter of each jet, (d) the number of jets *(Agulan L6.0 PS, p. 9)*.
>
> **Basis.** The 6000 kW is the shaft power; the overall efficiency relates it to the water power; the speed ratio is referred to $\sqrt{2gh}$.
>
> **(a) Quantity of water**
>
> $Q = \dfrac{P}{\gamma h\,e_o} = \dfrac{6000\ \text{kW}}{(9.81\ \text{kN/m}^3)(300\ \text{m})(0.85)} = \dfrac{6000}{2501.55} = 2.3985\ \text{m}^3/\text{s}$
>
> **(b) Wheel diameter**
>
> $\sqrt{2gh} = \sqrt{2(9.81)(300)} = \sqrt{5886} = 76.720\ \text{m/s}$
>
> $V_p = \phi\sqrt{2gh} = (0.46)(76.720) = 35.291\ \text{m/s}$
>
> $D = \dfrac{V_p}{\pi N} = \dfrac{35.291\ \text{m/s}}{\pi\,(550/60\ \text{rev/s})} = \dfrac{35.291}{28.798} = 1.2255\ \text{m}$
>
> **(c) Jet diameter**
>
> $d = \dfrac{D}{10} = \dfrac{1.2255}{10} = 0.12255\ \text{m}$
>
> **(d) Number of jets**
>
> $V_j = C_v\sqrt{2gh} = (0.98)(76.720) = 75.186\ \text{m/s}$
>
> $a_j = \dfrac{\pi d^2}{4} = \dfrac{\pi(0.12255)^2}{4} = 0.011795\ \text{m}^2$
>
> $q_j = a_j V_j = (0.011795)(75.186) = 0.8868\ \text{m}^3/\text{s per jet}$
>
> $n = \dfrac{Q}{q_j} = \dfrac{2.3985}{0.8868} = 2.70 \rightarrow 3\ \text{jets}$
>
> > [!success] Answer
> > (a) $Q = 2.40\ \text{m}^3/\text{s}$; (b) $D = 1.226$ m; (c) $d = 122.6$ mm; (d) 3 jets.
>
> The number of jets is rounded **up**, since 2 jets of this size cannot pass the flow. With 3 jets the flow per jet is $2.3985/3 = 0.7995\ \text{m}^3/\text{s}$, and a designer would either keep $d = 122.6$ mm and run the jets slightly throttled, or reduce $d$ to $\sqrt{4(0.7995)/(\pi \cdot 75.186)} = 116.4$ mm. Note also that 550 rpm is not a synchronous speed: at 60 Hz it would need $7200/550 = 13.1$ poles. A real design would take 12 poles (600 rpm) or 14 poles (514.3 rpm) and resize the wheel.

> [!example] Worked Example 3. Number of Francis units (Sample Problem 3)
> At a new hydel station the head is 60 m, and it is anticipated that 33 m³/s of water will be available. Francis turbines of specific speed 28 are to be installed, to run at 400 rpm with an overall efficiency of 82 %. Determine the maximum power available from the turbines and the number of units required *(Agulan L6.0 PS, p. 9)*.
>
> **Basis.** The specific speed is taken in the English units of the handout's formula (with SI inputs, the 0.2623 form).[^ns-units]
>
> **Total power available**
>
> $P = \gamma Q h\,e_o = (9.81)(33)(60)(0.82) = 15{,}927.5\ \text{kW}$
>
> **Power of one unit, from the specific speed**
>
> $h^{5/4} = 60^{1.25} = 166.99$
>
> $\sqrt{P_1} = \dfrac{N_s\,h^{5/4}}{0.2623\,N} = \dfrac{(28)(166.99)}{(0.2623)(400)} = \dfrac{4675.7}{104.92} = 44.564$
>
> $P_1 = (44.564)^2 = 1986.0\ \text{kW per unit}$
>
> **Number of units**
>
> $n = \dfrac{15{,}927.5}{1986.0} = 8.02 \rightarrow 8\ \text{units}$
>
> > [!success] Answer
> > Maximum power available $= 15{,}928$ kW $\approx 15.9$ MW; **8 units** of about 1990 kW each.
>
> The 0.02 left over is within the rounding of the data, so 8 units rather than 9. Read as a metric specific speed ($N\sqrt{\text{kW}}/h^{5/4} = 28$), the unit power would be only 137 kW and the station would need 117 units, and a runner of metric specific speed 28 is a Pelton wheel, not a Francis turbine. That is the check that fixes the unit system.

> [!example] Worked Example 4. Fall of the reservoir level (Sample Problem 4)
> A hydroelectric plant having a 50 km² reservoir area and 100 m head is used to generate power. The energy utilized by the consumers whose load is connected to the power plant during a five-hour period is $13.5\times10^6$ kWh. The overall generation efficiency is 75 %. Find the fall in height of water in the reservoir after the 5-hour period *(Agulan L6.0 PS, p. 9)*.
>
> **Basis.** The head stays at 100 m during the drawdown (the fall is small against 100 m); $\rho = 1000\ \text{kg/m}^3$.
>
> **Energy drawn from the water**
>
> $E_{\text{in}} = \dfrac{E_{\text{out}}}{e_o} = \dfrac{13.5\times10^6\ \text{kWh}}{0.75} = 18.0\times10^6\ \text{kWh}$
>
> $E_{\text{in}} = (18.0\times10^6\ \text{kWh})(3.6\times10^6\ \text{J/kWh}) = 6.48\times10^{13}\ \text{J}$
>
> **Volume of water**
>
> $V = \dfrac{E_{\text{in}}}{\rho g h} = \dfrac{6.48\times10^{13}\ \text{J}}{(1000\ \text{kg/m}^3)(9.81\ \text{m/s}^2)(100\ \text{m})} = 6.6055\times10^{7}\ \text{m}^3$
>
> **Fall in level**
>
> $\Delta y = \dfrac{V}{A} = \dfrac{6.6055\times10^{7}\ \text{m}^3}{50\times10^{6}\ \text{m}^2} = 1.321\ \text{m}$
>
> > [!success] Answer
> > The reservoir level falls by about **1.32 m**.
>
> The average generation over the 5 hours is $13.5\times10^6/5 = 2.7\times10^6$ kW, a very large plant; the reservoir surface of 50 km² is what keeps the drawdown to a little over a metre.

> [!example] Worked Example 5. Run-of-river plant on a stream (Sample Problem 5)
> A run-of-river plant operates on a water stream whose cross-sectional area is 18 m². Water is flowing at a speed of 2.5 m/s. If the electrical power output from the plant is 61 kW, what is the overall efficiency of this plant? *(Agulan L6.0 PS, p. 9)*
>
> **Basis.** No head is given: the plant uses the kinetic energy of the stream; $\rho = 1000\ \text{kg/m}^3$.
>
> **Kinetic power of the stream**
>
> $P_{\text{kin}} = \tfrac12 \rho A v^3 = \tfrac12(1000\ \text{kg/m}^3)(18\ \text{m}^2)(2.5\ \text{m/s})^3 = 140{,}625\ \text{W} = 140.6\ \text{kW}$
>
> **Overall efficiency**
>
> $e_o = \dfrac{61}{140.6} = 0.434$
>
> > [!success] Answer
> > $e_o = 43.4\ \%$.
>
> A machine in an open stream cannot extract all the kinetic energy, since the water must keep moving to leave the rotor; like a wind turbine it is bounded by the Betz limit of 59.3 % of $\tfrac12\rho A v^3$ ([[Introduction to Power Plants#4.8 Wind power plant|Introduction to Power Plants, Section 4.8]]), so 43 % is a realistic overall figure.

> [!example] Worked Example 6. Hydrograph, flow duration curve and power at mean flow (Sample Problem 6)
> The runoff data of a river at a particular site are tabulated below (mean discharge per month, millions of m³): January 40, February 25, March 20, April 10, May 0, June 50, July 75, August 100, September 110, October 60, November 50, December 40. (a) Draw the hydrograph and find the mean flow. (b) Draw the flow duration curve. (c) Find the power in MW available at mean flow if the head available is 80 m and the overall efficiency of generation is 85 %. Take each month as 30 days *(Agulan L6.0 PS, p. 9)*.
>
> **Basis.** One month $= (30)(24)(3600) = 2{,}592{,}000$ s.
>
> **Monthly flows in m³/s**
>
> $Q = \dfrac{V_{\text{month}}}{2{,}592{,}000\ \text{s}}$; for January, $Q = \dfrac{40\times10^6}{2{,}592{,}000} = 15.43\ \text{m}^3/\text{s}$
>
> | Month | Volume (10⁶ m³) | Q (m³/s) | Month | Volume (10⁶ m³) | Q (m³/s) |
> |---|---|---|---|---|---|
> | Jan | 40 | 15.43 | Jul | 75 | 28.94 |
> | Feb | 25 | 9.65 | Aug | 100 | 38.58 |
> | Mar | 20 | 7.72 | Sep | 110 | 42.44 |
> | Apr | 10 | 3.86 | Oct | 60 | 23.15 |
> | May | 0 | 0 | Nov | 50 | 19.29 |
> | Jun | 50 | 19.29 | Dec | 40 | 15.43 |
>
> **(a) Mean flow**
>
> $V_{\text{year}} = 40 + 25 + 20 + 10 + 0 + 50 + 75 + 100 + 110 + 60 + 50 + 40 = 580\times10^6\ \text{m}^3$
>
> $\bar V = \dfrac{580\times10^6}{12} = 48.333\times10^6\ \text{m}^3/\text{month}$
>
> $\bar Q = \dfrac{48.333\times10^6\ \text{m}^3}{2{,}592{,}000\ \text{s}} = 18.647\ \text{m}^3/\text{s}$
>
> ![[9.10-09-problem-6-hydrograph.webp|560]]
>
> **(b) Flow duration curve.** The flows in descending order, each against the percentage of the year it is equalled or exceeded ($k/12 \times 100$):
>
> | Rank $k$ | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 |
> |---|---|---|---|---|---|---|---|---|---|---|---|---|
> | Q (m³/s) | 42.44 | 38.58 | 28.94 | 23.15 | 19.29 | 19.29 | 15.43 | 15.43 | 9.65 | 7.72 | 3.86 | 0 |
> | % of time | 8.3 | 16.7 | 25.0 | 33.3 | 41.7 | 50.0 | 58.3 | 66.7 | 75.0 | 83.3 | 91.7 | 100 |
>
> ![[9.10-10-problem-6-flow-duration-curve.webp|560]]
>
> **(c) Power at mean flow**
>
> $P = \gamma \bar Q h\,e_o = (9.81\ \text{kN/m}^3)(18.647\ \text{m}^3/\text{s})(80\ \text{m})(0.85) = 12{,}439\ \text{kW}$
>
> > [!success] Answer
> > (a) Mean flow $= 48.33\times10^6\ \text{m}^3$ per month $= 18.65\ \text{m}^3/\text{s}$; (b) flow duration curve as plotted; (c) $P = 12.44$ MW at mean flow.
>
> The flow duration curve shows the problem with this river: the mean flow is equalled or exceeded only half the time (June to November), and in May the river is dry. A run-of-river plant here would have **no firm power at all**; to deliver 12.4 MW steadily it would need a storage reservoir to carry the wet-season water (June to November) into the dry months.

> [!example] Worked Example 7. Annual energy and head-water elevation (ALCO, Hydro-electric Plant Nos. 1, 18 and 25, pp. 199, 207, 210)
> **No. 25 (ME Board April 1984).** A small plant is to supply 52,650,000 kWh per year. The flow is 1665 m³/min; the tail-water level is 480 m; the turbine efficiency is 87 %, the generator 92 %, and the head-works loss is 3.8 % of the available head. Find the head-water elevation.
>
> **Basis.** The plant runs 8760 h; $Q = 1665/60 = 27.75$ m³/s; the loss is a fraction of the **gross** head, so $h = 0.962h_g$.
>
> $P_{out} = \dfrac{52{,}650{,}000}{8760} = 6010.3\ \text{kW}$
>
> $h = \dfrac{P_{out}}{\gamma Q\,e_te_g} = \dfrac{6010.3}{(9.81)(27.75)(0.87)(0.92)} = 27.58\ \text{m}$
>
> $h_g = \dfrac{27.58}{0.962} = 28.67\ \text{m}$; $\quad \text{head-water elevation} = 480 + 28.67 = 508.7\ \text{m}$
>
> **No. 1** is the same chain run backwards: 52,650,000 kWh/yr, 1665 m³/min and an overall efficiency of 65 % give a water power of $52{,}650{,}000/8760/0.65 = 9246.6$ kW and $h = 9246.6/(9.81 \times 27.75) = 33.97$ m.
>
> **No. 18 (ME Board October 1986).** Head-water 600 m, tail-water 480 m, a 4 m × 0.5 m channel at 5.5 m/s, a head-works loss of 4 %, turbine 80 %, generator 92 %, 350 days a year. Find the annual energy.
>
> $Q = (4)(0.5)(5.5) = 11\ \text{m}^3/\text{s}$; $\quad h = 0.96(120) = 115.2\ \text{m}$; $\quad P = (9.81)(11)(115.2)(0.80)(0.92) = 9149\ \text{kW}$
>
> $E = (9149)(24)(350) = 76.85 \times 10^6\ \text{kWh}$
>
> > [!success] Answer
> > No. 25: 508.7 m (choice D, 509). No. 1: 34.0 m (choice D, 34 m). No. 18: 76,854,851 kWh (choice A).

> [!example] Worked Example 8. A Pelton penstock sized by the Morse friction coefficient (ALCO, Hydro-electric Plant Nos. 14 and 20, ME Board April 1987, pp. 205 and 208)
> A Pelton turbine is installed 30 m below the head gate of the penstock. The head loss in friction is 15 % of that elevation (4.5 m). The penstock is 80 m long and the Morse friction coefficient is $f = 0.00093$. Find the penstock diameter (No. 14) and the power output (No. 20).
>
> **Basis.** The net head at the nozzle is $h = 30 - 4.5 = 25.5$ m. The key takes the penstock velocity as the jet velocity $v = \sqrt{2gh}$.[^morse-v] The Morse head loss is $h_L = \dfrac{2fLv^2}{gD}$.
>
> $v = \sqrt{2(9.81)(25.5)} = 22.37\ \text{m/s}$
>
> **Diameter.** $4.5 = \dfrac{2(0.00093)(80)(22.37)^2}{(9.81)D}$, so $D = \dfrac{74.45}{44.15} = 1.686\ \text{m}$
>
> **Flow and power**
>
> $Q = \dfrac{\pi}{4}D^2v = \dfrac{\pi}{4}(1.686)^2(22.37) = 49.9\ \text{m}^3/\text{s}$
>
> $P = \gamma Q h = (9.81)(49.9)(25.5) = 12{,}490\ \text{kW}$
>
> > [!success] Answer
> > $D = 1.686$ m (No. 14, choice D, 1686 mm); $P = 12{,}490$ kW (No. 20, choice D, 12,493 kW). Carrying $D$ unrounded gives 49.96 m³/s and 12,498 kW.

> [!example] Worked Example 9. Turbine power from a head, an exit velocity and a friction torque (ALCO, Hydro-electric Plant Nos. 15 and 21, ME Board April 1989, pp. 207 and 208)
> Water flows at 0.85 m³/s from a height of 65 m and drives a turbine coupled to a 160 rpm generator. The friction torque is 540 N·m. (No. 15) find the turbine brake power. (No. 21) the same, with the water leaving the blades at 4.75 m/s.
>
> **No. 15.** $P_w = \gamma Qh = (9.81)(0.85)(65) = 542.0\ \text{kW}$; $\quad P_f = 2\pi TN = 2\pi(0.54)(160/60) = 9.05\ \text{kW}$; $\quad P_T = 542.0 - 9.05 = 533.0\ \text{kW}$
>
> **No. 21.** The kinetic energy leaving the blades is lost to the turbine, so the head used is
>
> $h = 65 - \dfrac{4.75^2}{2(9.81)} = 63.85\ \text{m}$; $\quad P_w = (9.81)(0.85)(63.85) = 532.4\ \text{kW}$; $\quad P_T = 532.4 - 9.05 = 523.4\ \text{kW}$
>
> > [!success] Answer
> > No. 15: 533 kW (choice A). No. 21: **523.4 kW** (choice B, 523). The key prints 532.40 kW for No. 21, which leaves out the friction subtraction.[^h21]

> [!example] Worked Example 12. Casing elevation, English-unit poles, and catchment runoff (AERC Day 7, p. 6; PIPE Summarized, p. 25)
> **(a) Francis casing elevation (AERC Day 7, Problem 2).** In a Francis turbine, the pressure gauge leading to the turbine casing reads 380 kPa and the water enters at 8 m/s. If the net head is 45 m, find the vertical distance $z$ from the center of the spiral casing to the tailrace (exit velocity negligible).
>
> **Basis.** Reaction turbine head $h = \dfrac{p}{\gamma} + z + \dfrac{V_A^2}{2g}$ with $\gamma = 9.81\ \text{kN/m}^3$ and $g = 9.81\ \text{m/s}^2$.
>
> $\dfrac{p}{\gamma} = \dfrac{380\ \text{kPa}}{9.81\ \text{kN/m}^3} = 38.736\ \text{m}$
>
> $\dfrac{V_A^2}{2g} = \dfrac{(8\ \text{m/s})^2}{2(9.81\ \text{m/s}^2)} = 3.262\ \text{m}$
>
> $z = 45 - 38.736 - 3.262 = 3.002\ \text{m}$
>
> **(b) Generator poles in English units (AERC Day 7, Problem 3).** How many poles should a 60-Hz generator have when coupled to a turbine operating under a design head of 3000 ft with a flow of 82 cfs, specific speed $N_s = 3$ (English), and turbine efficiency 84 %?
>
> **Basis.** English water power $WP = \gamma Q h / 550$ with $\gamma = 62.4\ \text{lb/ft}^3$; $BP = WP\,e_t$; $N_s = N\sqrt{\text{hp}}/h_{\text{ft}}^{5/4}$; $P = 120f/N$ (even integer).
>
> $BP = \dfrac{(62.4\ \text{lb/ft}^3)(82\ \text{ft}^3/\text{s})(3000\ \text{ft})}{550\ \text{ft}\cdot\text{lb}/(\text{s}\cdot\text{hp})}(0.84) = 23{,}444.25\ \text{hp}$
>
> $N = \dfrac{N_s\,h^{5/4}}{\sqrt{BP}} = \dfrac{3(3000)^{1.25}}{\sqrt{23{,}444.25}} = \dfrac{66{,}608.9}{153.115} = 435.02\ \text{rpm}$
>
> $P = \dfrac{120(60)}{435.02} = 16.55 \rightarrow 16\ \text{poles}$ (nearest even pole count; choice D)
>
> **(c) Catchment runoff power (board-format example on PIPE Summarized, p. 25).** A catchment area of 250 km² receives an average annual rainfall of 2400 mm/yr with a runoff factor of 65 %. If the available net head is 120 m and the overall generation efficiency is 82 %, find the average discharge and continuous electrical power.
>
> **Basis.** $Q = A \cdot R_{\text{rain}} \cdot (\%\text{RO})$; $1\ \text{yr} = 365 \times 86{,}400 = 3.1536\times 10^7\ \text{s}$.
>
> $Q = (250\times 10^6\ \text{m}^2)\left(\dfrac{2.4\ \text{m}}{3.1536\times 10^7\ \text{s}}\right)(0.65) = 12.367\ \text{m}^3/\text{s}$
>
> $EP = \gamma Q h\,e_o = (9.81\ \text{kN/m}^3)(12.367\ \text{m}^3/\text{s})(120\ \text{m})(0.82) = 11{,}938\ \text{kW} = 11.94\ \text{MW}$
>
> > [!success] Answer
> > (a) $z = 3.00\ \text{m}$ (choice A); (b) **16 poles** (choice D); (c) $Q = 12.37\ \text{m}^3/\text{s}$ and $EP = 11.94\ \text{MW}$.

---

## 8. Self-checks

> [!question]- 1. Why does a Francis turbine need a draft tube while a Pelton wheel does not?
> > [!success]- Answer
> > The Francis runner runs full of water under pressure, and its outlet can be joined by a closed, water-filled tube to the tail water. The column in the tube keeps the runner outlet below atmospheric pressure, so the height of the runner above the tailwater is still part of the head, and the diverging tube recovers part of the exit kinetic energy. The Pelton wheel works in air at atmospheric pressure: once the jet has left the nozzle there is nothing to hold a column below the wheel, so the height of the wheel above the tailwater is simply lost and a draft tube would serve no purpose.

> [!question]- 2. A site has a net head of 450 m and a flow of 3 m³/s. Which turbine is indicated, and why is a Kaplan turbine out of the question?
> > [!success]- Answer
> > 450 m is about 1476 ft, above 1300 ft, so the impulse (Pelton) turbine is indicated. The spouting velocity $\sqrt{2gh} = 94$ m/s is so high that a reaction runner passing the whole flow axially would have to spin far faster than any generator, and the pressure drop across it would cause severe cavitation. A few small jets on a Pelton wheel carry the power at a sensible wheel speed.

> [!question]- 3. A Francis runner has a specific speed of 28 in English units. What is its metric specific speed ($N\sqrt{\text{kW}}/h^{5/4}$, h in m), and where does that fall in the table of Section 5.1?
> > [!success]- Answer
> > $N_{s,\text{metric}} = 28/0.2622 = 106.8$, a slow Francis runner (60 to 150 in the table). The same number, 28, read as a metric value would fall in the Pelton range, which is why the unit system has to be settled before a specific-speed problem is solved.

> [!question]- 4. The load on a hydro plant is suddenly rejected. Trace what happens in the penstock with and without a surge tank.
> > [!success]- Answer
> > The governor closes the wicket gates. Without a surge tank the whole column of water from the reservoir to the turbine must be decelerated by the pressure rise at the gates, a water hammer that can burst the penstock. With a surge tank near the turbine end, only the short column between the tank and the gates is stopped abruptly; the long column in the tunnel continues into the tank, whose level rises and then oscillates down as the column slows. The pressure rise is limited to the height of water in the tank.

> [!question]- 5. A plant has a gross head of 115 m, a friction loss of 4 % of the gross head, a flow of 20 m³/s, turbine efficiency 0.90 and generator efficiency 0.96. Find the plant output and the overall efficiency.
> > [!success]- Answer
> > $h = (0.96)(115) = 110.4$ m; $EP = (9.81)(20)(110.4)(0.90)(0.96) = 18{,}715$ kW. Overall efficiency based on the gross head: $e_p e_t e_g = (0.96)(0.90)(0.96) = 82.9\ \%$.

> [!question]- 6. A problem gives $f = 0.005$ for a penstock without saying which equation. Which equation should you use?
> > [!success]- Answer
> > The Morse form, $h_f = 2fLv^2/(gD)$. A value of 0.005 is a Fanning factor; the equivalent Darcy factor is $4(0.005) = 0.02$, and either route gives the same loss. Putting 0.005 into the Darcy form would understate the loss fourfold.

> [!question]- 7. How many poles must a 60 Hz generator have to run at 200 rpm, and why would a Kaplan unit on a 15 m head be given more poles than a Francis unit on 150 m of head of the same power?
> > [!success]- Answer
> > $P = 120f/N = 7200/200 = 36$ poles. At a given power and specific speed, $N = N_s h^{5/4}/\sqrt{P}$: the speed rises with the head. The low-head Kaplan unit, even with its high specific speed, turns slower than the high-head Francis unit, so its generator needs more poles for 60 Hz.

> [!question]- 8. Why is a pumped-storage plant built at all, when it returns only about three quarters of the energy it takes in?
> > [!success]- Answer
> > Because the energy it takes in is off-peak energy from base-load units, which is cheap and which those units would otherwise have to shed by running at poor part-load efficiency, while the energy it returns displaces expensive peaking generation. It also gives the system fast-starting reserve. The economic value comes from shifting energy to peak-tariff hours rather than from net energy gain.

---

## Board-Exam Solving Guide (Under 3 Minutes)

Every hydroelectric board problem reduces to one of six short calculation chains. Identify which pattern matches the givens in the first 10 seconds before touching the calculator.

### Pattern 1: Head-and-power chain and annual energy

**Spot it.** Gives headwater and tailwater elevations (or gross head $h_g$), percentage head loss, discharge $Q$ (or channel dimensions $w \times d \times v$), and turbine/generator efficiencies; asks for kW output, annual kWh, or required headwater elevation.

**3-Minute Steps.**
1. Compute gross head $h_g = \text{HWE} - \text{TWE}$ and net head $h = h_g(1 - \%\text{loss})$.
2. Convert $Q$ to $\text{m}^3/\text{s}$ (divide $\text{m}^3/\text{min}$ by 60; multiply $w\,d\,v$ for a rectangular channel).
3. Compute $EP = 9.81\,Q\,h\,e_t\,e_g$ (kW).
4. Multiply by $8760\ \text{h}$ (or $\text{days} \times 24$) for annual kWh; if working backward from annual kWh, divide by hours first to get $EP$, then solve for $h$ and $h_g = h/(1 - \%\text{loss})$.

**Traps & conventions.** Percentage friction loss applies to the **gross head** $h_g$, never the net head. Overall plant efficiency ($e_p e_t e_g$) multiplies $h_g$, while overall generation efficiency ($e_t e_g$) multiplies $h$.

**Sanity check.** $1\ \text{m}^3/\text{s}$ falling $100\ \text{m}$ gives roughly $981\ \text{kW}$ of water power (about $800\ \text{kW}$ electric at 82 % efficiency).

### Pattern 2: Turbine inlet head from gauge pressure (impulse vs. reaction)

**Spot it.** Gives pressure gauge reading $p$ at the casing or nozzle inlet, inlet velocity $V_A$, and (for Francis/Kaplan) height $z$ above tailwater; asks for net head $h$, $z$, brake power, or mechanical efficiency $e_m$.

**3-Minute Steps.**
1. Convert pressure to head: $p/\gamma = p(\text{kPa})/9.81$ (or $p(\text{psf})/62.4$).
2. Add inlet velocity head $V_A^2/(2g)$ (subtract $V_B^2/(2g)$ only if draft-tube exit velocity is stated).
3. Add elevation $z$ above tailwater **only for a reaction turbine** (Francis or Kaplan); omit $z$ for an impulse (Pelton) wheel.
4. Compute $WP = \gamma Q h$, $BP = WP\,e_o$, and $e_m = e_o/(e_h e_v)$ (with $e_v = 1$ if leakage is negligible).

**Traps & conventions.** Gauge pressure must be in kPa (not MPa or bar) before dividing by $9.81\ \text{kN/m}^3$. Remember to sum sub-heights when the draft-tube top and tailrace drop are given separately (Worked Example 1).

**Sanity check.** $100\ \text{kPa} \approx 10.2\ \text{m}$ of water head; a casing gauge of 370 to 380 kPa gives roughly 38 m of pressure head.

### Pattern 3: Penstock friction loss and pipe sizing (Darcy vs. Morse)

**Spot it.** Gives penstock length $L$, diameter $D$ (or asks for $D$), friction coefficient $f$, and head loss $h_f$ (or percentage loss).

**3-Minute Steps.**
1. Match the friction formula to $f$: use Darcy $h_f = f_D L v^2/(2gD)$ when $f \approx 0.015\text{ to }0.03$ (or when unstated), and Morse $h_f = 2 f_F L v^2/(gD)$ when "Morse" is named or $f \le 0.005$.
2. Find pipe velocity $v = 4Q/(\pi D^2)$. (In ALCO Pelton penstock keys Nos. 14 and 20, set $v = \sqrt{2gh}$ when $Q$ is not given.)
3. Solve directly for $h_f$ or rearrange for $D$.

**Traps & conventions.** Putting a Fanning factor into the Darcy formula understates $h_f$ by a factor of 4.

**Sanity check.** Typical penstock friction loss is 3 to 15 % of gross head, and real penstock velocities sit near 2 to 6 m/s (except under the ALCO jet-velocity convention).

### Pattern 4: Specific speed and synchronous generator poles

**Spot it.** Gives or asks for $N_s$, speed $N$, number of poles $P$, unit power, or number of turbine units.

**3-Minute Steps.**
1. Check the unit system first: Philippine board keys default to **English $N_s$** ($N\sqrt{\text{hp}}/h_{\text{ft}}^{5/4} = 0.2623\,N\sqrt{\text{kW}}/h_{\text{m}}^{5/4}$).
2. Solve for single-unit brake power $P_1 = [N_s h^{5/4}/(0.2623\,N)]^2$ (kW), or solve for $N = N_s h^{5/4}/\sqrt{\text{hp}}$.
3. Number of units $n = P_{\text{total}}/P_1$; number of poles $P = 120f/N$ ($f = 60\ \text{Hz}$ in the Philippines), rounded to the nearest **even** integer.

**Traps & conventions.** Always use **single-runner brake power** (not total station output or generator kW unless divided by $e_g$) inside $N_s$. If an SI answer misses every option, recompute with English $N_s$.

**Sanity check.** English $N_s$ sits near 2 to 15 for Pelton, 15 to 105 for Francis, and 80 to 290 for Kaplan.

### Pattern 5: Pelton wheel diameter and jet count

**Spot it.** Gives Pelton power, net head $h$, speed $N$ (rpm), speed ratio $\phi$ (0.43 to 0.47), velocity coefficient $C_v$ (0.97 to 0.99), and jet-to-wheel ratio $d/D$.

**3-Minute Steps.**
1. Total flow $Q = P/(\gamma h\,e_o)$.
2. Bucket speed $V_p = \phi\sqrt{2gh}$, then pitch diameter $D = V_p/(\pi N_{\text{rps}})$ with $N_{\text{rps}} = N_{\text{rpm}}/60$.
3. Jet diameter $d = (d/D)D$, jet speed $V_j = C_v\sqrt{2gh}$, and flow per jet $q_j = (\pi d^2/4)V_j$.
4. Number of jets $n = Q/q_j$, rounded **up** to the next whole integer.

**Traps & conventions.** Forgetting to divide rpm by 60 in $V_p = \pi D N$ inflates or shrinks $D$ by a factor of 60.

**Sanity check.** $V_p$ should be just under half of $V_j$, and $n$ is normally 1 to 6 jets.

### Pattern 6: Reservoir drawdown and river runoff power

**Spot it.** Gives reservoir area $A$ (km²) and kWh generated (drawdown), or stream area $A$ and velocity $v$ with no head (in-stream), or catchment area $A$ and rainfall (runoff).

**3-Minute Steps.**
1. **Reservoir drawdown:** $E_{\text{in}} = E_{\text{out}}/e_o$ (convert kWh to J via $\times 3.6\times 10^6$), $V = E_{\text{in}}/(\rho g h)$, $\Delta y = V/A$ (with $1\ \text{km}^2 = 10^6\ \text{m}^2$).
2. **Open stream (no head):** $P_{\text{kin}} = \tfrac{1}{2}\rho A v^3$ (W), then $e_o = P_{\text{out}}/P_{\text{kin}}$.
3. **Catchment runoff:** $Q = A \cdot R_{\text{rain}} \cdot (\%\text{RO})$ in $\text{m}^3/\text{s}$, then $EP = \gamma Q h\,e_o$.

**Traps & conventions.** Do not confuse $\text{km}^2$ ($10^6\ \text{m}^2$) with $10^3\ \text{m}^2$; for hydrograph problems, convert monthly volume ($10^6\ \text{m}^3$) to $\text{m}^3/\text{s}$ using $30\times 24\times 3600 = 2.592\times 10^6\ \text{s/month}$.

**Sanity check.** An open-stream turbine cannot exceed the Betz limit ($59.3\ \%$ of $\tfrac{1}{2}\rho A v^3$).

---

## Appendix A. Formula sheet

**Heads**

| Quantity | Formula |
|---|---|
| Gross head | $h_g = \text{HWE} - \text{TWE}$ |
| Friction loss (Darcy, $f_D$) | $h_f = f_D L v^2/(2gD)$ |
| Friction loss (Morse, Fanning $f_F = f_D/4$) | $h_f = 2f_F L v^2/(gD)$ |
| Net head | $h = h_g - h_f$ |
| Penstock efficiency | $e_p = h/h_g$ |
| Velocity through a gate | $v = C_v\sqrt{2gh_{gL}}$; $Q = A v$ |
| Head on an impulse turbine | $h = p/\gamma + v^2/2g$ |
| Head on a reaction turbine | $h = p/\gamma + z + (V_A^2 - V_B^2)/2g$ |
| Utilized head | $h_u = e_h h$ |

**Power and efficiency**

| Quantity | Formula |
|---|---|
| Water power | $WP = \gamma Q h$ (kW with 9.81 kN/m³, m³/s, m); $\gamma Q h/550$ hp in English units |
| Brake power | $BP = \gamma Q h\,e_t$ |
| Generator output | $EP = \gamma Q h\,e_t e_g$ |
| Plant output from the gross head | $EP = \gamma Q h_g\,e_p e_t e_g$ |
| Hydraulic efficiency | $e_h = h_u/h = 1 - h_{gL}/h$ |
| Volumetric efficiency | $e_v = (Q - Q_L)/Q$ |
| Mechanical efficiency | $e_m = BP/\text{blade power}$ |
| Overall turbine efficiency | $e_o = e_h e_m e_v$ |
| Kinetic power of a stream | $P = \tfrac12\rho A v^3$ |
| Energy from a reservoir drawdown | $E = \rho g A\,\Delta y\,h$ |
| Catchment runoff discharge | $Q = A \cdot R_{\text{rain}} \cdot (\%\text{RO})$ |

**Speed**

| Quantity | Formula |
|---|---|
| Generator speed | $N = 120f/P$ ($P$ even) |
| Peripheral coefficient | $\phi = \pi D N/\sqrt{2gh}$ ($N$ in rev/s) |
| Specific speed, English | $N_s = N\sqrt{\text{hp}}/h^{5/4}$ (rpm, hp, ft) |
| Specific speed, SI inputs, English value | $N_s = 0.2623\,N\sqrt{\text{kW}}/h^{5/4}$ (rpm, kW, m) |
| Metric specific speed | $N\sqrt{\text{kW}}/h^{5/4} \approx 3.81 \times$ English value |
| Turbine affinity laws ([[Hydraulic Turbines]]) | $Q \propto N D^3$, $h \propto N^2 D^2$, $P \propto N^3 D^5$ |

> [!tip] Quick fact (multi-unit ratio and secondary energy)
> Two units whose capacities are in a ratio: $P_1 + P_2 = P_{total}$ with $P_2 = 3P_1$ gives $P_1 = 1250$ kW for 5000 kW *(ALCO No. 6)*. Secondary energy, as the key reads it, is the rated capacity times the overall efficiency times 24 h, less the energy supplied: $8000 \times 0.88 \times 24 - 110{,}000 = 58{,}960$ kWh *(ALCO No. 17)*.

## Appendix B. Board traps

1. **Impulse turbine: the gross head ends at the nozzle.** The height of the wheel above the tailwater is lost; a reaction turbine with a draft tube uses it.
2. **Morse uses the Fanning factor,** one quarter of the Darcy factor.
3. **Turbine efficiency is brake power over water power;** generator efficiency is electric output over brake power.
4. **Which head:** water power on the net head gives turbine input; on the gross head it brings in the penstock efficiency.
5. **Overall generation efficiency** ($e_t e_g$) and **overall plant efficiency** ($e_p e_t e_g$) are different numbers.
6. **Specific speed:** establish the units. The 0.2623 formula takes kW and m but returns the English (hp, ft) value; metric values are about 3.8 times larger.
7. **Specific speed uses the power of one unit,** not of the whole station.
8. **Peripheral coefficient uses $N$ in rev/s;** specific speed and generator speed use rpm.
9. **Poles come in pairs;** 120f/N must be an even integer for a synchronous speed.
10. **Pelton wheel:** impulse, tangential flow, high head, low flow, no draft tube, horizontal shaft in the slides' classification.
11. **Francis:** reaction, mixed flow (radial in, axial out), medium head. **Kaplan:** reaction, axial flow, adjustable blades, low head, large flow.
12. **Pondage** smooths the daily load (days); **storage** carries water over seasons (months).
13. **Firm capacity of a run-of-river plant without pondage** is set by the minimum river flow.
14. **Surge tank** protects against water hammer on load rejection; the **spillway** protects the dam against overtopping.
15. **A stream with no head** has only kinetic power, $\tfrac12\rho A v^3$, not $\gamma Q h$.
16. **A Pelton head ends at the nozzle:** "installed 30 m below the head gate" means gross head 30 m (Worked Example 8).
17. **The Morse coefficient pairs with $2fLv^2/(gD)$;** the Darcy factor with $fLv^2/(2gD)$ (ALCO No. 28 uses Darcy and gets 0.0185).
18. **ALCO sets the penstock velocity to $\sqrt{2gh}$ in No. 14 and No. 20,** which is the jet velocity, not the pipe velocity; follow it, since the choices are built on it.
19. **Exit velocity is a head loss in the turbine:** $h = h_g - v^2/2g$ (ALCO No. 21), and the friction power is then subtracted.
20. **Specific speed is in English units** in the key (rpm, hp, ft); the chart values 33 and 29 in Nos. 22 and 27 are not stated in the problems.
21. **Poles must be an even whole number:** 10.02 poles is 10; 382 rpm becomes the standard 400 rpm and 18 poles.
22. **The printed key of No. 21 prints 532.40 kW;** the corrected power is 523.4 kW (choice B).
23. **Catchment runoff units:** convert catchment area from $\text{km}^2$ to $\text{m}^2$ ($\times 10^6$) and annual rainfall from $\text{mm/yr}$ to $\text{m/s}$ ($\div [1000 \times 365 \times 86{,}400]$) before computing $Q = A \cdot R_{\text{rain}} \cdot (\%\text{RO})$.

---

## Appendix C. Source index

**Agulan, Lesson 6.0 Hydroelectric Power Plant (36 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 to 2 | Title; final topics | Not used (title and course outline) |
| 3 | Learning objectives | Overview |
| 4 | Hydroelectric power plant | §1 |
| 5 | Basic principle (energy conversion) | §1 |
| 6 | Working principle | §1 |
| 7 | Classification by flow regulation, load and head | §2.1 to 2.3 |
| 8 to 9 | Run-of-river plant without pondage | §2.1 (figure 9.10-03) |
| 10 to 11 | Run-of-river plant with pondage; pondage and storage | §2.1 (figure 9.10-03) |
| 12 to 13 | Pumped-storage plant | §2.2 (figure 9.10-04) |
| 14 | Hydroelectric plants in the Philippines | §1 (table) |
| 15 | Layout of the hydroelectric plant | §1 (figure 9.10-01) |
| 16 | Site selection | §3 |
| 17 | Main components (list) | §4 |
| 18 | Inside a hydropower plant (figure) | §4; same components as figure 9.10-05, not reproduced |
| 19 | Main components (labelled figure) | §4 (figure 9.10-05) |
| 20 to 21 | Reservoir, dam, spillway, gate, pressure tunnel, penstock; surge tank, draft tube, tailrace, generator | §4 |
| 22 | Water turbine | §5 |
| 23 | Classification by shaft axis and by specific speed | §5.1; footnotes pelton-axis, ns-units |
| 24 | Classification by flow path | §5.1 |
| 25 | Impulse and reaction | §5.1, §5.4 |
| 26 to 27 | Pelton wheel | §5.2 (figure 9.10-06) |
| 28 to 29 | Francis turbine | §5.3 (figure 9.10-07); footnote francis |
| 30 to 31 | Kaplan turbine | §5.3 (figure 9.10-08) |
| 32 | Selection of turbine by head | §5.5 |
| 33 to 34 | Advantages and disadvantages | §6; footnote part-load |
| 35 | Sample problems (title) | Not used; the problems are those of the handout |
| 36 | Closing slide | Not used |

**Agulan, Lesson 6.0 Problem Solving handout (9 pages)**

| Page | Content | Placed in |
|---|---|---|
| 1 | Objectives; introduction; basic and working principle | §1 |
| 2 | Typical layout; classification of plants; reservoir, dam, spillway | §2, §4 |
| 3 | Gate to generator; classification of turbines | §4, §5.1 |
| 4 | Impulse and reaction; selection by head; site selection | §5.1, §5.5, §3 |
| 5 | Advantages and disadvantages | §6 |
| 6 | Heads diagram; gross head; friction loss (Darcy, Morse) | §7.1 (figure 9.10-12); footnote hw-symbol |
| 7 | Velocity at the gate; net head; penstock efficiency; flow; water power; turbine efficiency; brake and electric power; generator speed; utilized head | §7.1, §7.3 to 7.5; footnotes cv-cd, et-def |
| 8 | Heads on impulse and reaction turbines; peripheral coefficient; specific speed; total efficiency | §7.2, §7.4, §7.5; footnotes vB, em-def |
| 9 | Sample problems 1 to 6 | Worked Examples 1 to 6 |

**Capote & Mandawe, Chapter 12 Hydroelectric Power Plant (pp. 517 to 522)**

| Page | Content | Placed in |
|---|---|---|
| 517 | Definition; reaction-turbine and impulse-turbine plants; reservoir, head water, spillway | §1, §4, §5.3 (figure 9.10-02) |
| 518 | Dam to draft tube definitions; gross head; friction loss | §4 (footnote surge), §7.1 |
| 519 | Net head; penstock efficiency; flow; water power; turbine and generator efficiency | §7.1, §7.3; footnote wp-def |
| 520 | Generator speed; hydraulic efficiency; heads on impulse and reaction turbines | §7.2, §7.4, §7.5 |
| 521 | Peripheral coefficient; specific speed; total efficiency; selection by head | §5.5, §7.4, §7.5 |
| 522 | Types of hydraulic turbine: impulse, Francis, propeller, Kaplan | §5.2 to 5.4; footnote francis |

**ALCO PIPE problem-and-solution book, Hydro-electric Plant (printed pp. 199 to 218)**

| Printed pages | ALCO items | Placed in |
|---|---|---|
| 199 to 204 | Hydro-electric Plant Nos. 1 to 10 (selections: Nos. 1, 2, 4, 6 to 8) | §7.1 and Appendix A Quick facts; §7.5 Worked Example 10 (Nos. 7, 8); §7.7 Worked Example 7 (No. 1) |
| 205 to 210 | Nos. 14 to 25 | §7.7 Worked Examples 7, 8, 9 (Nos. 14 to 15, 18, 20 to 21, 25); §7.2 Worked Example 11 (Nos. 23, 24); §7.5 Worked Example 10 (No. 22); §7.3, §7.4 and Appendix A Quick facts; No. 34 matches Worked Example 4 |
| 211 to 218 | Nos. 26 to 35 | §7.5 Worked Example 10 and Quick fact (Nos. 26 to 28, 30); §7.2 Worked Example 11 (Nos. 31, 32, 35); §7.3 Quick fact (No. 33) |

**Additional `04-SOURCES` references integrated in retrofit**

| Source | Pages / Section | Placed in |
|---|---|---|
| AERC / ALCO Handouts, PPE Day 7 | pp. 4 to 6, Section II Hydroelectric Power Plant | §5.5 (head cutoffs & figure 9.10-15), §7.7 Worked Example 12 (Problems 2 & 3) |
| Labra, Power Plant Engineering (2020) | pp. 56 to 58, Hydroelectric Power | §2.3 (head classes), §4 (isolated chamber, jet deflector), §5.5 (efficiency ranges) |
| PIPE Reviewer Lesson Day 8 | pp. 37 to 57, Hydro Power Plant | §4 (component definitions) |
| PIPE Reviewer - Summarized | pp. 24 to 25, Hydro-Electric Power Plant | §3 (catchment runoff), §7.1 (Darcy default), §7.7 Worked Example 12(c), Appendix A (affinity laws) |

**Figure index (all `.webp` in `Images/`)**

| File | Section | Basis |
|---|---|---|
| `9.10-01-hydroelectric-plant-layout.webp` | §1 | Agulan L6.0, slide 15 (converted to WebP) |
| `9.10-02-heads-reaction-and-impulse-plants.webp` | §5.3 | Capote & Mandawe p. 517 (converted to WebP) |
| `9.10-03-run-of-river-plants.webp` | §2.1 | Agulan L6.0, slides 9 and 11 (converted to WebP) |
| `9.10-04-pumped-storage-plant.webp` | §2.2 | Agulan L6.0, slide 13 (converted to WebP) |
| `9.10-05-main-components.webp` | §4 | Agulan L6.0, slide 19 (converted to WebP) |
| `9.10-06-pelton-wheel.webp` | §5.2 | Agulan L6.0, slide 27 (converted to WebP) |
| `9.10-07-francis-turbine.webp` | §5.3 | Agulan L6.0, slide 29 (converted to WebP) |
| `9.10-08-kaplan-turbine.webp` | §5.3 | Agulan L6.0, slide 31 (converted to WebP) |
| `9.10-09-problem-6-hydrograph.webp` | §7.7 | Agulan L6.0 PS, Problem 6 (converted to WebP) |
| `9.10-10-problem-6-flow-duration-curve.webp` | §7.7 | Agulan L6.0 PS, Problem 6 (converted to WebP) |
| `9.10-11-problem-1-francis-heads.webp` | §7.7 | Agulan L6.0 PS, Problem 1 (converted to WebP) |
| `9.10-12-heads-of-a-hydroelectric-plant.webp` | §7.1 | Agulan L6.0 PS, p. 6 (converted to WebP) |
| `9.10-13-site-selection-catchment-profile.webp` | §3 | Generated schematic from Agulan L6.0 slide 16 & PIPE Summarized p. 25 |
| `9.10-14-hydro-vs-thermal-tradeoffs.webp` | §6 | Generated comparison chart from Agulan L6.0 slides 33 to 34 |
| `9.10-15-turbine-selection-head-ns.webp` | §5.5 | Generated log-log selection map from Agulan L6.0 slides 23, 32 & AERC Day 7 p. 4 |

---

[^surge]: Capote & Mandawe (p. 518) define the surge chamber as "a standpipe connected to the atmosphere and attached to the penstock so that the water will be at atmospheric pressure." Only the free surface in the tank is at atmospheric pressure; the water in the penstock below it is under the full static head. The purpose of the tank is to absorb the pressure surge (water hammer) that follows a sudden closure of the turbine gates, and to supply water on a sudden load increase, as the slides describe (Agulan L6.0, slide 21).

[^pelton-axis]: The slides place the Pelton turbine among horizontal-shaft machines. Small and medium Pelton units with one or two jets are usually horizontal, but large multi-jet Pelton units (four to six jets) are commonly built with a vertical shaft. The classification is a board-exam convention rather than a fixed mechanical design rule.

[^ns-units]: The specific-speed table of slide 23 (Pelton 5 to 70, Francis 60 to 400, Kaplan 300 to 1100) matches metric specific speeds, $N\sqrt{P}/h^{5/4}$ with $P$ in kW (or metric horsepower) and $h$ in m. The handout's formula $N_s = 0.2623N\sqrt{\text{kW}}/h^{5/4}$ (p. 8; Capote & Mandawe p. 521) returns instead the English value (hp, ft), about 3.8 times smaller. Sample Problem 3 gives a Francis turbine a specific speed of 28, which is a Francis value only in English units (it corresponds to about 107 in metric units), so it is solved with the 0.2623 formula. The handout's legend also reads "Ns = speed, rpm"; $N$ is the speed and $N_s$ the specific speed.

[^francis]: Capote & Mandawe (p. 522) name the developer as "James B. Francis of California." James Bicheno Francis (1815 to 1892), born in England, did his turbine work as chief engineer of the canal system at Lowell, Massachusetts, where he published his tests of the inward-flow turbine in 1855. The slide's "American scientist James Francis" (slide 28) is acceptable for an English-born American engineer.

[^part-load]: Slide 33 lists as an advantage that "variable loads do not affect the efficiency" of a hydroelectric plant. The statement holds for the Kaplan turbine, whose blades are adjusted with the load, and for the Pelton wheel, whose jets are regulated by needle valves; both keep a flat efficiency curve down to about a third of full load. The efficiency of fixed-blade propeller turbines, and to a lesser degree of Francis turbines, falls noticeably at part load. The fair statement is that hydro units follow load changes quickly and, with the right turbine, lose little efficiency doing so.

[^hw-symbol]: The handout writes the gross head as $h_g = h_w - h_z$ (p. 6), with $h_w$ the headwater elevation and $h_z$ the tailwater elevation above the datum, and later uses $h_w$ for the **utilized head** (p. 7, item K; Capote & Mandawe p. 520 also writes $h_w$ for the utilized head). This pack writes $h_{hw}$ and $h_{tw}$ for the elevations, as Capote & Mandawe do on p. 518, and $h_u$ for the utilized head, to keep the two apart.

[^cv-cd]: The handout gives "$C_v = C_d$ = 0.97 to 0.99" (p. 7). The discharge coefficient is the product of the velocity coefficient and the contraction coefficient, $C_d = C_v C_c$; the two are equal only for a well-rounded opening with no contraction of the jet. For a sharp-edged gate opening $C_c$ is about 0.6 to 0.7, and the flow must be computed with $C_d$.

[^vB]: The handout prints the head on a reaction turbine as $h = p/\gamma + z + (v_2^{\,2} - v_1^{\,1})/2g$ (p. 8). The exponent on the second velocity is a misprint for 2, and the velocities must be ordered so that the inlet velocity is added and the exit velocity subtracted: $(V_A^2 - V_B^2)/2g$ with A the casing inlet and B the draft-tube exit, as in Capote & Mandawe (p. 520).

[^wp-def]: Capote & Mandawe (p. 519) define water power as "the power generated from an elevated water supply by the use of hydraulic turbines." The quantity $\gamma Q h$ is the power delivered **to** the turbine by the water under the net head; the power the turbine generates from it is the brake power, $\gamma Q h\,e_t$.

[^et-def]: The handout gives the turbine efficiency as $e_t = EP/BP$ (p. 7, item G). That ratio is the generator efficiency. The turbine efficiency is the brake power over the water power, $e_t = BP/WP$, which is how the handout itself uses it in the next two lines, $BP = \gamma Q h\,e_t$ and $EP = \gamma Q h\,e_t e_g$.

[^em-def]: The handout writes the mechanical efficiency, "considering friction power," as $(BP - FP)/\text{blade power}$ (p. 8). The brake power is already the blade power less the friction power, so subtracting $FP$ again double-counts it. The correct forms are $e_m = BP/\text{blade power} = (\text{blade power} - FP)/\text{blade power}$.

[^morse-v]: A real penstock carries the flow at a pipe velocity set by its diameter, which is much lower than the jet velocity $\sqrt{2gh}$ (the jet is the water after the nozzle has turned the whole net head into speed). The key assumes the two are equal so that the problem closes with one unknown; the answer therefore describes a 1.7 m penstock carrying 50 m³/s at 22 m/s, many times the few metres per second of a real penstock. It is a board convention, not a design method; use it only where the choices were made this way. *(standard textbook result)*

[^h21]: The key writes "Turbine Power = 532.4 - 9" and then prints $532.40$ kW. The subtraction gives 523.4 kW, and the choices (753, 523, 635, 833) include 523 as B. The mistake is a slip in the last line; the method is right.
