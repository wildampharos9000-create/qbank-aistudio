---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Nonconventional & nuclear energy"
subtopic:
  - Geothermal power plants
concepts:
  - Geothermal energy; geothermal power plant; energy conversion and working principle
  - Steam-dominated and liquid-dominated fields; well-bore product; magma; fumarole
  - Sources of geothermal energy; hydrothermal fluids, geopressurized brines, hot dry rock, magma
  - Dry steam, single-flash, double-flash, pumped-well, binary and combined flash/binary plants
  - Components; production and reinjection wells, separator, flasher, heat exchanger
  - Throttling and flashing; quality after throttling; steam fraction
  - Turbine, generator and condenser analysis of the single-flash plant
  - Binary cycle analysis
sources:
  - "Agulan, Lesson 7.0 Geothermal Power Plant (28 slides)"
  - "Agulan, Lesson 7.0 Geothermal Power Plant Problem Solving handout (8 pages, problems 1-5)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 11 Geothermal Power Plant: pp. 499-502"
  - "Mallare, 07 Geothermal Power Plant (36 slides, worked solutions to problems 1-5)"
  - "ALCO PIPE problem-and-solution book, Geothermal Power Plant Nos. 1 to 8 (PDF pp. 78 to 80; printed pp. 149 to 153)"
  - "PIPE Reviewer, Day 8: Geothermal Power Plant, pp. 27 to 36 (worked examples 1 and 2)"
status: unread
board-subject: PIPE
tags:
  - Nonconventional-and-nuclear-energy
  - Geothermal-power-plants
semester: 4th Year - 1st Semester
needs:
  - "[[Introduction to Power Plants]]"
  - "[[Properties of Pure Compressible Substances]]"
  - "[[Vapor and Combined Power Cycles]]"
  - "[[Steam Prime Movers (Nozzles, Turbines and Engines)]]"
  - "[[Condensers, Cooling Towers and Feedwater Pumps]]"
---

# Geothermal Power Plants

> [!abstract] Overview
> - **Geothermal energy and the geothermal plant:** definitions, the field terms the board uses (steam- and liquid-dominated fields, well-bore product, magma, fumarole), the four sources of geothermal energy, and the working principle.
> - **Types of plant:** dry steam, single flash, double flash, single flash with pumped wells, binary, and combined flash-binary plants.
> - **Components, advantages and disadvantages,** and the geothermal plants of the Philippines.
> - **Performance of the single-flash plant:** throttling and the steam fraction, turbine and generator output, condenser heat and cooling water, and the plant efficiency; the energy balance of the binary plant.
> - **Worked examples:** all five problems of the Lesson 7.0 handout.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 7.0 Geothermal Power Plant* (NEUST ME 414, 28 slides; cited as Agulan L7.0) and its *Problem Solving* handout (8 pages, problems 1 to 5; cited as Agulan L7.0 PS); Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 11 *Geothermal Power Plant*, pp. 499 to 502 (cited as Capote & Mandawe); Engr. Darren Efren D.C. Mallare, *07 Geothermal Power Plant* (NEUST ME 414, 36 slides with the class solutions to problems 1 to 5; cited as Mallare Deck 7). The plant is introduced among the other power plant types in [[Introduction to Power Plants]]. *(PIPE Reviewer, Day 8, pp. 27 to 36 also supplies two additional single-flash examples.)*

**How to read this pack.** Sections 1 to 4 are description. Section 5 is the calculation, and it uses only three ideas the reader already has from the steam plant: the **throttling process** ($h$ constant), the **quality** of a wet mixture, and the **isentropic expansion** in the turbine followed by a turbine efficiency. The one new step is the bookkeeping, because most of the water that comes up the well stays in the separator and returns underground rather than entering the turbine.

**Assumed background.** Steam tables, interpolation, quality, and the Rankine-cycle turbine and condenser ([[Vapor and Combined Power Cycles]]); the throttling process and the compressed-liquid table ([[Properties of Pure Compressible Substances]]); turbine stages and efficiencies ([[Steam Prime Movers (Nozzles, Turbines and Engines)]]); and the condenser heat balance ([[Condensers, Cooling Towers and Feedwater Pumps]]).

**Class basis note.** Section 5.8 compares the compressed-liquid worked examples in Section 5.7 against the class answer key (Mallare Deck 7), which takes $h_1 = h_f$ at $T_1$.

---

## 1. Geothermal energy and the geothermal power plant

Steel production casings cemented 1.6 to 3.2 km into volcanic rock bring pressurized hot water or steam up to a wellhead manifold, where valves and separators route the vapor to a steam turbine and return the cooler brine underground through reinjection wells. Unlike a coal or oil station, a geothermal plant has no boiler or furnace; the Earth's crust supplies the heat directly, and the plant's main hardware challenge is separating corrosive mineral-laden water and non-condensable gases before they damage the turbine blades.

> [!info] Geothermal energy
> **Geothermal energy** is the heat of the Earth's interior *(Agulan L7.0, slide 4)*; heat energy occurring naturally within the earth. The word joins *geo*, earth, and *thermal*, which means heat *(Capote & Mandawe p. 499)*.
>
> Most geothermal resources are in regions of **active volcanism**. Hot springs, geysers, pools of boiling mud and fumaroles are the most easily exploited sources. The most useful resources are **hot water and steam trapped in subsurface formations**, at temperatures of about **80 to 350 °C**; water and steam hotter than **180 °C** are the most easily used for power generation and supply most existing geothermal plants *(Agulan L7.0, slide 4; Agulan L7.0 PS, p. 1)*.

> [!info] Geothermal power plant
> The facility in which electrical energy is produced from **hot springs, steam vents or geysers** *(Capote & Mandawe p. 499)*: the steam or hot water of a geothermal reservoir drives a turbine coupled to a generator.

**Terms of the geothermal field** *(Capote & Mandawe pp. 499 to 500)*

| Term | Meaning |
|---|---|
| **Magma** | Molten rock beneath the surface, at temperatures up to about 1200 °C, whose heat warms the surrounding rock and groundwater to produce steam or hot water.[^magma] |
| **Well-bore product** | The fluid that comes out of the geothermal well after drilling: pure steam, hot water, or a mixture of both. |
| **Steam-dominated (vapor-dominated) field** | A field whose wells produce **all steam** as the well-bore product. |
| **Liquid-dominated (hot-water) field** | A field whose well-bore product is practically **all hot, pressurized water**. |
| **Fumarole** | A vent or crack in the earth through which steam and volcanic gases escape. |

**Sources of geothermal energy** *(Capote & Mandawe p. 502)*

1. **Hydrothermal fluids:** hot water, steam and dissolved minerals. The only form now tapped for significant commercial heat and electricity.
2. **Geopressurized brines:** a special class of hydrothermal fluid, found at depths beyond about 3 km, at pressures above the normal hydrostatic gradient, and containing dissolved methane.
3. **Hot dry rock:** hot, water-free, impermeable rock within drilling depth. Energy is extracted by injecting high-pressure water through one or more wells to create or enlarge a fracture system, and recovering the heated water through others.
4. **Magma:** molten or partly molten rock at temperatures up to about 1200 °C.

**Where the heat comes from** *(Mallare Deck 7, slide 3)*. The rocky **crust** (0 to about 30 km, up to about 1000 °C) lies over the plastic **mantle** (to about 2900 km, about 1000 to 3700 °C), which surrounds the liquid iron-sulfur **outer core** (to about 5200 km, 3700 to 4300 °C) and the solid iron **inner core**. Geothermal plants tap only the upper crust, where magma bodies a few kilometres down heat the groundwater.

**Energy conversion** *(Agulan L7.0, slide 5; Agulan L7.0 PS, p. 1)*:

$$\text{Hot water / steam (heat energy)} \rightarrow \text{steam turbine (mechanical energy)} \rightarrow \text{generator (electrical energy)}$$

**Working principle** *(Agulan L7.0, slide 6; Agulan L7.0 PS, p. 1)*. Wells are drilled one or two miles (1.6 to 3.2 km) into a hot reservoir.

1. Hot water under high pressure rises through the **production well**.
2. At the surface its pressure is reduced, and part of the water **flashes into steam**.
3. The steam spins a **turbine** connected to a **generator**.
4. The exhaust steam is condensed, and the cooling water is cooled in a **cooling tower**.
5. The cooled water and the separated brine are pumped back into the earth through **injection (reinjection) wells** to begin the process again.

![[geothermal-01-working-principle.webp|560]]
*Working principle: hot water from the production well (1), steam to the turbine (2, 3), cooling tower (4), and injection well (5). Agulan L7.0, slide 8.*

**Geothermal plants in the Philippines** *(Agulan L7.0, slide 21; Capote & Mandawe p. 502)*:

| Plant | Location | Capacity (MW) |
|---|---|---|
| Tiwi | Albay | 330 |
| Makiling-Banahaw (Mak-Ban) | Los Baños, Laguna | 330[^makban] |
| Tongonan | Leyte | 112.5 |
| Palinpinon (Palimpinon-Dauin) | Negros Oriental | 112.5 |

The Mallare deck (slide 8, citing the Philippine DOE) adds the size of each **complex**, which is larger than the single module the lesson lists:

| Field | Module in the lesson (MW) | Complex total in the deck (MW) |
|---|---|---|
| Tiwi, Albay | 330 | 234 to 330 |
| Mak-Ban, Los Baños and Bay, Laguna | 330.9 | 458.5 |
| Tongonan, Kananga and Ormoc, Leyte | 112.5 | 733.2 (Leyte complex) |
| Palinpinon, Valencia, Negros Oriental | 112.5 | 212.5 (Palinpinon I and II) |
| Bacon-Manito (BacMan), Sorsogon and Albay | not listed | 140.0 |

For a test item built on the lesson, use the lesson column.

> [!tip] Quick fact
> Most commercial geothermal power plants tap hydrothermal reservoirs hotter than **180 °C**; **hydrothermal fluids** are the only geothermal source currently used on a wide commercial scale.

---

## 2. Types of geothermal plants

*(Agulan L7.0, slides 9 to 20; Agulan L7.0 PS, pp. 2 to 4; Capote & Mandawe pp. 500 to 501)*

The type of plant follows from what the well produces. Dry steam can go straight to a turbine; hot water has to be **flashed** (throttled to a lower pressure so part of it boils) or used to **boil a second fluid**.

### 2.1 Dry (superheated) steam plant

In a vapor-dominated field, the production well discharges dry or slightly superheated steam straight out of the wellhead pipe. The steam passes through a cylindrical rock catcher (a simple screen or centrifugal trap that stops grit and rock chips from eroding the first-stage nozzles) and enters the steam turbine directly before condensing in a surface or direct-contact condenser.

> [!info] Dry or superheated steam plant
> The geothermal source is **vapor-dominated**, characterized by dry or superheated steam, and the **steam runs the turbine directly** *(Agulan L7.0, slide 10; Capote & Mandawe p. 500)*. The simplest and oldest type; a rock catcher removes solid particles before the turbine.

![[geothermal-02-dry-steam-plant.webp|520]]
*Dry steam plant: steam from the production well through a rock catcher to the turbine, condenser, cooling tower, and injection well. Agulan L7.0, slide 11.*

> [!tip] Quick fact
> Dry steam plant: vapor-dominated field. Flash and binary plants: liquid-dominated fields.

### 2.2 Single-flash (separated steam) plant

Most geothermal wells tap liquid-dominated reservoirs where water sits under high hydrostatic pressure and cannot boil until it rises and passes through a surface throttling valve. Downstream of the valve, the two-phase jet enters a vertical cylindrical cyclone separator that spins the heavy liquid brine to the wall (draining it to reinjection) while dry saturated steam rises out the top pipe to the turbine.

> [!info] Single-flash plant
> The geothermal source is **liquid-dominated** (hot water, or a mixture of steam and hot water). The fluid is throttled and passed through a **steam separator**; the **steam goes to the turbine** and the separated **hot water is reinjected** *(Agulan L7.0, slide 12; Capote & Mandawe p. 500)*. The commonest type.

![[geothermal-03-single-flash-plant.webp|560]]
*Single-flash plant: separator between the production well and the turbine; the separated hot water goes to the injection well. Agulan L7.0, slide 13.*

> [!tip] Quick fact
> Single-flash is the most common geothermal plant type; roughly 70 to 90 % of the well water leaves the separator as hot brine rather than steam.

### 2.3 Double-flash plant

In a single-flash plant, the brine draining from the bottom of the high-pressure separator is still saturated liquid at roughly 150 to 200 °C and carries substantial thermal energy. A double-flash plant pipes that hot brine through a second throttling valve into a lower-pressure flasher tank, generating extra low-pressure steam that feeds an intermediate admission port on a dual-pressure turbine.

> [!info] Double-flash (separated steam / hot-water-flashed) plant
> A **flasher** is placed at the hot-water end of the steam separator. The separated water is flashed again at a lower pressure to extract the steam that the separator did not; that low-pressure steam is admitted to the **turbine's low-pressure side** *(Agulan L7.0, slide 14; Capote & Mandawe p. 500)*. The second flash raises the steam obtained from each kilogram of well water, typically by 15 to 25 % in output for the same wells.

![[geothermal-04-double-flash-plant.webp|560]]
*Double-flash plant: high-pressure separator and turbine, low-pressure separator (flasher) feeding the low-pressure turbine. Agulan L7.0, slide 15.*

> [!tip] Quick fact
> Double flash sends the second-flash steam to the LP side of the turbine.

### 2.4 Single-flash plant with pumped wells

When reservoir pressure is too low to push hot water up to the surface, flashing starts inside the underground well casing, which causes dissolved silica and calcium carbonate to precipitate and choke the bore. Installing a submerged multi-stage centrifugal pump deep inside the production well keeps the water pressurized as a single liquid phase all the way to the surface flash tank.

> [!info] Single-flash plant with pumped wells
> A single-flash plant in which **down-hole pumps** in the production wells lift the water, for **better steam recovery** *(Agulan L7.0, slide 16; Capote & Mandawe p. 501)*. The pump keeps the water under pressure up the well so that it does not flash (and deposit scale) in the well bore; it is used where the reservoir pressure is too low for the well to flow freely.

![[geothermal-09-single-flash-with-pumped-well.webp|480]]
*Single-flash plant with a down-hole pump in the production well. Capote & Mandawe p. 501.*

> [!tip] Quick fact
> Down-hole pumps keep the brine pressurized inside the wellbore so it does not flash and deposit mineral scale before reaching the surface.

### 2.5 Binary plant

For moderate-temperature reservoirs between 80 and 180 °C, flashing the water yields too little steam at too low a pressure to run a steam turbine economically. Instead, a down-hole pump pushes the pressurized brine through the tube side of a shell-and-tube heat exchanger to boil a low-boiling organic fluid (such as isobutane or pentane) in a completely sealed Rankine loop, then returns the cooled brine straight to the injection well.

> [!info] Binary geothermal plant
> A plant with **two working fluids**. The geothermal fluid passes through a **heat exchanger that is the boiler** of a closed Rankine cycle using a secondary working fluid, and is then reinjected; the secondary fluid expands through the turbine, is condensed and pumped back to the heat exchanger *(Agulan L7.0, slide 17; Capote & Mandawe p. 501)*.[^binary-fluid] The secondary fluid is a low-boiling organic fluid such as isobutane or pentane, so that a **moderate-temperature resource** (roughly 100 to 180 °C), which would give very little flash steam, can still boil it at a useful pressure.

![[geothermal-05-binary-plant.webp|560]]
*Binary plant: hot water from the production well through the heat exchanger and back to the injection well; the secondary fluid (vapor) drives the turbine in a closed loop. Agulan L7.0, slide 18.*

> [!tip] Quick fact
> Binary plants use a secondary (organic) fluid; the geothermal water never touches the turbine.

### 2.6 Combined flash/binary plant

Even after a single-flash separator sends steam to a steam turbine, the rejected brine (and, in back-pressure units, the turbine exhaust steam) still leaves at over 150 °C. A combined flash/binary plant routes that hot brine through a binary heat exchanger before reinjection so the plant extracts additional electrical work from the same well flow.

> [!info] Combined flash/binary plant
> A single-flash plant combined with a binary cycle: the heat of the **hot separated brine**, or of the **exhaust steam of a back-pressure steam turbine**, is transferred to a secondary binary fluid *(Agulan L7.0, slide 19)*. The binary cycle recovers heat that a single-flash plant would reinject or reject.

![[geothermal-06-combined-flash-binary-plant.webp|480]]
*Combined flash/binary plant: separator (2), steam turbine (3 to 5), and a binary loop (1b to 4b) heated by the separated brine (4). Agulan L7.0, slide 20.*

> [!tip] Quick fact
> A combined flash/binary plant recovers heat from the hot separated brine (or back-pressure exhaust) that a single-flash plant would otherwise reinject.

**The types compared**

| Plant | Well-bore product | Fluid through the turbine | Distinctive equipment |
|---|---|---|---|
| Dry steam | Dry or superheated steam | Geothermal steam | Rock catcher only |
| Single flash | Hot water or mixture | Flashed geothermal steam | Separator |
| Double flash | Hot water or mixture | HP and LP flashed steam | Separator and flasher; HP and LP turbine |
| Pumped wells | Hot water (low reservoir pressure) | Flashed steam | Down-hole pump |
| Binary | Moderate-temperature water | Organic secondary fluid | Heat exchanger (vaporizer), closed loop |
| Combined flash/binary | Hot water or mixture | Flashed steam and organic fluid | Separator and binary heat exchanger |

---

## 3. Components of the geothermal plant

*(Agulan L7.0, slides 22 to 24; Agulan L7.0 PS, p. 5)*

A geothermal plant replaces the fossil-fuel boiler and ash-handling yard with subsurface wells, pressure-reducing valves, and corrosion-resistant separation vessels. Because geothermal steam carries non-condensable gases (CO₂ and H₂S) and dissolved silica, the turbine casing, condenser vacuum pumps, and cooling tower require larger gas-extraction capacity and tighter material selection than a conventional steam plant.

The essential components are:

1. **Well and separator:** the **production well** brings the geothermal fluid up; the **separator** divides the flashed mixture into steam, which goes to the turbine, and water (brine), which goes to reinjection. The **reinjection well** returns brine and condensate to the reservoir.
2. **Heat exchanger (vaporizer):** in binary plants, the boiler of the secondary cycle.
3. **Turbine.**
4. **Condenser:** direct-contact (jet) or surface condenser, usually served by a cooling tower. Geothermal steam carries non-condensable gases (mainly CO₂ and H₂S), so the condenser has large gas-extraction equipment.
5. **Generator.**

![[geothermal-07-main-components.webp|520]]
*Main components: production well, heat exchanger, turbine, alternator, transformer, condenser, and cooling tower. Agulan L7.0, slide 24.*

> [!tip] Quick fact
> Geothermal condensers need oversized vacuum and gas-extraction equipment (steam-jet ejectors or vacuum pumps) because geothermal steam contains non-condensable gases (CO₂ and H₂S) that would otherwise destroy condenser vacuum.

---

## 4. Advantages and disadvantages

*(Agulan L7.0, slides 25 to 26; Agulan L7.0 PS, p. 5)*

**Advantages**

1. Geothermal plants are renewable and produce far lower emissions than conventional fossil-fuel stations.
2. **Continuous availability:** output does not depend on weather or daylight, unlike wind and solar installations.
3. **High reliability for base load:** reservoir output is steady and predictable, so geothermal stations run as **base-load** plants.
4. **Zero fuel purchase:** the Earth supplies the thermal energy directly, so the plant has no fuel transport or combustion costs.

**Disadvantages**

1. **Location-specific:** viable reservoirs exist only in active volcanic or tectonic belts, which is the largest single siting constraint.
2. **Non-condensable gas release:** drilling and plant operation can release CO₂ and toxic H₂S unless abated.
3. **Induced seismicity:** high-pressure fluid injection and withdrawal carry a risk of triggering small earthquakes.
4. **Reservoir management:** operators must **reinjection-manage** the spent brine so that extraction does not deplete pressure or cool the production zone faster than natural recharge.

![[geothermal-11-plant-selection-by-temperature.webp|520]]
*Plant type selection by geothermal reservoir temperature and fluid phase: binary cycles below 180 °C, flash plants above 180 °C, and dry steam for vapor-dominated fields.*

> [!tip] Quick fact
> Geothermal plants are **base-load** plants.

---

## 5. Performance of the single-flash plant

Thermodynamic bookkeeping in a single-flash plant splits one mass stream into two: the entire ground-water flow $\dot m_g$ rises from the well, flashes across the throttle valve into a wet mixture, and separates into a smaller steam flow $\dot m_s$ that drives the turbine and a larger brine flow $\dot m_b$ that returns underground. Tracking which mass flow rate applies at each component prevents the most common board-exam error in geothermal calculations.

### 5.1 The state points

![[geothermal-08-single-flash-schematic-state-points.webp|560]]
*Single-flash plant with its state points: pressurized ground water in the production well (1), after the throttle valve (2), saturated steam to the turbine (3), turbine exhaust (4), condensate (5), separated water to reinjection (6). Capote & Mandawe p. 499; the handout uses the same numbering (Agulan L7.0 PS, p. 6).*

| State | Where | Condition |
|---|---|---|
| 1 | Production well | Compressed (pressurized) liquid; ground-water flow $\dot m_g$ |
| 2 | After the throttle valve, in the flash tank | Wet mixture at the flash pressure, $h_2 = h_1$ |
| 3 | Turbine inlet | Saturated vapor at the flash pressure; steam flow $\dot m_s$ |
| 4 | Turbine exhaust | Wet mixture at the condenser pressure |
| 5 | Condensate | Saturated liquid at the condenser pressure |
| 6 | Separated water | Saturated liquid at the flash pressure; brine flow $\dot m_b$ |

![[geothermal-10-single-flash-ts-worked-example.webp|520]]
*The single-flash plant on T–s, drawn from the states of Worked Example 1: throttling 1–2 (dashed, irreversible), separation 2 into 6 and 3, isentropic expansion 3–4s and actual expansion 3–4′, condensation 4′–5. Computed with IAPWS-IF97.*

> [!tip] Quick fact
> - Pressurized ground water is compressed liquid; if only $T$ is given, take $h \approx h_f$ at $T$.
> - The turbine inlet is saturated vapor at the **separator** pressure rather than the well pressure.

### 5.2 Throttling and the steam fraction (process 1–2)

The pressurized water is throttled from the well pressure to the flash pressure. No work is done and, over a short valve, no heat is transferred, so the enthalpy is unchanged *(Agulan L7.0 PS, p. 6; Capote & Mandawe p. 501)*:

$$h_1 = h_2 = h_{f2} + x_2 h_{fg2} \quad\Rightarrow\quad x_2 = \frac{h_2 - h_{f2}}{h_{fg2}}$$

The quality $x_2$ is the **fraction of the ground water that becomes steam**; the separator sends that fraction to the turbine and the rest to reinjection:

$$\dot m_s = x_2\,\dot m_g, \qquad \dot m_b = (1 - x_2)\,\dot m_g$$

**Where state 1 comes from.** The well water is compressed liquid. Its enthalpy is read from the compressed-liquid table (Table A-7) at the given pressure and temperature, interpolating in both if necessary; when only the temperature is known, it is taken as saturated liquid at that temperature, $h_1 \approx h_f$ at $T_1$. The approximation overstates $h_1$ slightly at high pressure, by about 1 % at 17.5 MPa and 330 °C.

**The flash pressure is a compromise.** A lower flash pressure makes more steam per kilogram of well water ($x_2$ rises), but each kilogram of that steam then does less work in the turbine, since $h_3 - h_4$ falls with the inlet pressure. The output per kilogram of well water, $x_2(h_3 - h_4)$, has a maximum at an intermediate flash pressure, roughly where the flash temperature is midway between the well temperature and the condenser temperature.

> [!tip] Quick fact
> - Throttling keeps $h$ constant rather than $s$. The quality after throttling is the steam fraction of the ground water rather than of the turbine flow.
> - When the tank enthalpies are given, $x = \dfrac{h_1 - h_f}{h_g - h_f}$ and $\dot m_s = x\,\dot m_g$ *(ALCO, Geothermal No. 2)*.

### 5.3 Turbine and generator (process 3–4)

The saturated steam leaving the separator expands in the turbine. The ideal expansion is isentropic *(Agulan L7.0 PS, p. 6)*:

$$s_3 = s_4 = s_{f4} + x_4 s_{fg4}, \qquad h_4 = h_{f4} + x_4 h_{fg4}$$

$$W_T = \dot m_s (h_3 - h_4), \qquad W_T' = \dot m_s (h_3 - h_4)\,e_t = \dot m_s(h_3 - h_4')$$

The shaft (brake) power and the generator output follow through the mechanical and generator efficiencies *(Agulan L7.0 PS, p. 7; Capote & Mandawe p. 502)*:

$$BP = e_m W_T', \qquad EP = BP \cdot e_g$$

> [!tip] Quick fact
> - A mechanical loss as a percentage of shaft power multiplies the turbine output by $(1 - \text{loss})$; the generator efficiency comes after.
> - "Mechanical-electrical efficiency" combines $e_m e_g$.
> - A 4-line chain solves most ALCO items: $\dot m_g \to x \to \dot m_s \to W_T = \dot m_s\,\Delta h$. If a generator or turbine efficiency is given, divide the **electrical** output by it first.

### 5.4 Condenser (process 4–5)

The heat rejected by the steam equals the heat taken up by the cooling water *(Agulan L7.0 PS, p. 7; Capote & Mandawe p. 502)*:

$$Q_R = \dot m_s (h_4 - h_5) = \dot m_w c_{pw}(t_{w2} - t_{w1}) \quad\Rightarrow\quad \dot m_w = \frac{\dot m_s (h_4 - h_5)}{c_{pw}(t_{w2} - t_{w1})}$$

In the actual cycle $h_4$ is the actual exhaust enthalpy $h_4'$. In a **direct-contact** condenser the cooling water mixes with the condensate, so the balance is written as a mixing balance, $\dot m_s h_4 + \dot m_w h_{w1} = (\dot m_s + \dot m_w) h_5$.

> [!tip] Quick fact
> Use $Q_R = \dot m_s(h_4' - h_5)$ with the **actual** exhaust enthalpy $h_4'$ (not isentropic $h_4$) when sizing condenser cooling water.

### 5.5 Plant efficiency

The handout and the reviewer measure the geothermal plant against the enthalpy of all the ground water drawn from the well *(Agulan L7.0 PS, p. 7; Capote & Mandawe p. 502)*:

$$e_{th} = \frac{\dot m_s (h_3 - h_4)}{\dot m_g h_1} \ \text{(ideal)}, \qquad e_{th}' = \frac{\dot m_s(h_3 - h_4)\,e_t}{\dot m_g h_1} \ \text{(actual)}$$

and the overall plant efficiency on the electrical output is $EP/(\dot m_g h_1)$. The enthalpy $h_1$ is measured from the steam-table reference state (liquid at 0.01 °C), so the figure is a **convention of the calculation**, not a limit set by physics. It comes out at about 10 %, because most of the heat drawn up the well returns underground in the reinjected brine and because the heat is supplied at a modest temperature. There is no fuel cost, so this low efficiency does not carry the economic penalty it would in a fuel-fired plant.

> [!tip] Quick fact
> - Plant efficiency by convention uses $\dot m_g h_1$, which accounts for the total well-water flow alongside the reinjected brine.
> - In ALCO items, overall efficiency is output divided by $\dot m_g h_1$ (e.g. 15.4 % in No. 4 and 7.3 % in No. 6 for a 20 MPa, 300 °C well).

### 5.6 The binary plant

In a binary plant the geothermal water gives up heat to the secondary fluid in the heat exchanger, with no mixing:

$$\dot m_{geo}(h_{in} - h_{out})_{water} = \dot m_{wf}(h_1 - h_4)_{wf}$$

The secondary fluid then runs a closed Rankine cycle: turbine work $\dot m_{wf}(h_1 - h_2)$, pump work $\dot m_{wf}(h_4 - h_3)$, and, with an air-cooled condenser, fan power drawn from the turbine output. The thermal efficiency of the binary cycle is its net power over the heat from the geothermal water.

> [!tip] Quick fact
> In a binary cycle, the geothermal water energy drop $\dot m_{\text{geo}}(h_{\text{in}} - h_{\text{out}})$ equals the organic fluid energy rise $\dot m_{\text{wf}}(h_1 - h_4)$ across the heat exchanger.

### 5.7 Worked examples

**Property basis for all examples.** Water properties are IAPWS-IF97 values at the grid points of the Çengel 7e tables (Tables A-4, A-5 and A-7), interpolated linearly between rows as a table user would. They agree with the printed Çengel values to within 0.2 kJ/kg.

> [!warning] Convention flag: ALCO steam tables vs Çengel tables
> ALCO's solutions (Worked Examples 6 to 9 below) read the older English-origin tables (Keenan and Keyes style, converted to SI) and a Mollier chart, whereas Worked Examples 1 to 5 use Çengel and Boles's modern SI tables. The two agree to better than 0.1 % in $h$ and $s$ for the saturation values used here (at 1.5 MPa, $h_g = 2792.2$ in ALCO against $2791.0$ in the modern table), while chart readings of $h_4$ are good to about 5 kJ/kg, so a chart-based answer can differ in the third figure. Pick the nearest choice; do not chase the fourth digit. *(ALCO values shown beside Worked Examples 6 to 9)*

> [!example] Worked Example 1. Single-flash plant: output and efficiency (Sample Problem 1)
> In a certain geothermal area, studies show that 1,500,000 kg/h of pressurized ground water is available at 17.5 MPa and 330 °C. The water will be throttled to 1.75 MPa to produce wet steam, and this mixture will be passed through a separator to remove the water droplets, so that saturated steam at 1.75 MPa is available at the entrance of the turbine. Other data: turbine discharge pressure 635 mmHg vacuum; turbine efficiency 75 %; mechanical loss 1.5 % of the shaft power; generator efficiency 97 %; atmospheric pressure 762 mmHg abs. Determine the maximum power the plant can generate and the thermal efficiency *(Agulan L7.0 PS, p. 8)*.
>
> **Basis.** State 1 from the compressed-liquid table; the mechanical loss is taken from the turbine output.
>
> **State 1 (compressed liquid, 17.5 MPa, 330 °C), double interpolation in Table A-7**
>
> | P (MPa) | T (°C) | h (kJ/kg) |
> |---|---|---|
> | 15 | 320 | 1453.85 |
> | 15 | 340 | 1592.27 |
> | 20 | 320 | 1445.30 |
> | 20 | 340 | 1571.52 |
>
> $f_T = \dfrac{330 - 320}{340 - 320} = 0.5$
>
> $h_{15\ \text{MPa}} = 1453.85 + 0.5(1592.27 - 1453.85) = 1523.06\ \text{kJ/kg}$
>
> $h_{20\ \text{MPa}} = 1445.30 + 0.5(1571.52 - 1445.30) = 1508.41\ \text{kJ/kg}$
>
> $f_P = \dfrac{17.5 - 15}{20 - 15} = 0.5$; $\quad h_1 = 1523.06 + 0.5(1508.41 - 1523.06) = 1515.74\ \text{kJ/kg}$
>
> **State 2 (throttled to 1.75 MPa)**, from the 1750 kPa row of Table A-5: $h_f = 878.32$, $h_{fg} = 1916.96$, $h_g = 2795.28\ \text{kJ/kg}$, $s_g = 6.3878\ \text{kJ/kg·K}$
>
> $x_2 = \dfrac{h_1 - h_{f2}}{h_{fg2}} = \dfrac{1515.74 - 878.32}{1916.96} = \dfrac{637.42}{1916.96} = 0.33251$
>
> **Mass flows**
>
> $\dot m_g = \dfrac{1{,}500{,}000\ \text{kg/h}}{3600\ \text{s/h}} = 416.667\ \text{kg/s}$
>
> $\dot m_s = x_2\,\dot m_g = (0.33251)(416.667) = 138.547\ \text{kg/s}$
>
> **State 3**: $h_3 = h_g = 2795.28\ \text{kJ/kg}$, $s_3 = 6.3878\ \text{kJ/kg·K}$
>
> **State 4 (turbine exhaust)**
>
> $P_4 = (762 - 635)\ \text{mmHg} = 127\ \text{mmHg abs} = \dfrac{127}{760}(101.325) = 16.932\ \text{kPa}$
>
> | P (kPa) | $T_{sat}$ (°C) | $h_f$ | $h_{fg}$ | $s_f$ | $s_{fg}$ |
> |---|---|---|---|---|---|
> | 15 | 53.97 | 225.94 | 2372.37 | 0.7548 | 7.2523 |
> | **16.932** | **56.32** | **235.78** | **2366.64** | **0.7846** | **7.1839** |
> | 20 | 60.06 | 251.40 | 2357.55 | 0.8320 | 7.0753 |
>
> $f = \dfrac{16.932 - 15}{20 - 15} = 0.3864$
>
> $x_4 = \dfrac{s_3 - s_{f4}}{s_{fg4}} = \dfrac{6.3878 - 0.7846}{7.1839} = \dfrac{5.6032}{7.1839} = 0.77996$
>
> $h_4 = h_{f4} + x_4 h_{fg4} = 235.78 + (0.77996)(2366.64) = 2081.67\ \text{kJ/kg}$
>
> **Turbine work**
>
> $h_3 - h_4 = 2795.28 - 2081.67 = 713.61\ \text{kJ/kg}$
>
> $W_T' = \dot m_s (h_3 - h_4)\,e_t = (138.547)(713.61)(0.75) = 74{,}152\ \text{kW}$
>
> **Brake power and generator output**
>
> $BP = W_T'(1 - 0.015) = (74{,}152)(0.985) = 73{,}039\ \text{kW}$
>
> $EP = BP\,e_g = (73{,}039)(0.97) = 70{,}848\ \text{kW}$
>
> **Thermal efficiency**
>
> $\dot m_g h_1 = (416.667)(1515.74) = 631{,}558\ \text{kW}$
>
> $e_{th}' = \dfrac{W_T'}{\dot m_g h_1} = \dfrac{74{,}152}{631{,}558} = 0.1174$
>
> $e_{\text{overall}} = \dfrac{EP}{\dot m_g h_1} = \dfrac{70{,}848}{631{,}558} = 0.1122$
>
> > [!success] Answer
> > Maximum generator output $EP = 70{,}848$ kW $\approx 70.8$ MW; thermal efficiency (turbine output basis) $= 11.7\ \%$; overall (electrical) efficiency $= 11.2\ \%$.
>
> Two-thirds of the well water, 278 kg/s at 205.7 °C, goes back underground from the separator, which is where most of the "missing" heat is. Taking the well water as saturated liquid at 330 °C ($h_1 = 1525.74$ kJ/kg) instead of reading the compressed-liquid table gives $x_2 = 0.3377$ and $EP = 71{,}960$ kW, about 1.6 % higher; the IF97 value at 17.5 MPa and 330 °C directly ($h_1 = 1511.68$ kJ/kg) gives $EP = 70{,}398$ kW. The table interpolation above sits between the two.

> [!example] Worked Example 2. Number of production wells (Sample Problem 2)
> A geothermal power plant has an output of 16,000 kW and a mechanical-electrical efficiency of 80 %. The pressurized ground water at 17.0 MPa and 280 °C leaves the well to enter the flash chamber maintained at 1.4 MPa. The flash vapor passes through the separator-collector to enter the turbine as saturated vapor at 1.4 MPa. The turbine exhausts at 0.1 MPa. The unflashed water runs to waste. If one well discharges 195,000 kg/h of hot water, how many wells are required? *(Agulan L7.0 PS, p. 8)*
>
> **Basis.** No turbine efficiency is given: the expansion is isentropic, and the 80 % covers everything between the turbine blades and the generator terminals.
>
> **State 1 (17 MPa, 280 °C)**, Table A-7 at 280 °C:
>
> | P (MPa) | h (kJ/kg) |
> |---|---|
> | 15 | 1232.79 |
> | **17** | **1232.19** |
> | 20 | 1231.29 |
>
> $f = \dfrac{17 - 15}{20 - 15} = 0.4$; $\quad h_1 = 1232.79 + 0.4(1231.29 - 1232.79) = 1232.19\ \text{kJ/kg}$
>
> **State 2 (1.4 MPa)**, 1400 kPa row: $h_f = 830.13$, $h_{fg} = 1958.76$, $h_g = 2788.89\ \text{kJ/kg}$, $s_g = 6.4675\ \text{kJ/kg·K}$
>
> $x_2 = \dfrac{1232.19 - 830.13}{1958.76} = \dfrac{402.06}{1958.76} = 0.20526$
>
> **State 4 (0.1 MPa)**, 100 kPa row: $h_f = 417.44$, $h_{fg} = 2257.51\ \text{kJ/kg}$, $s_f = 1.3026$, $s_{fg} = 6.0562\ \text{kJ/kg·K}$
>
> $x_4 = \dfrac{6.4675 - 1.3026}{6.0562} = \dfrac{5.1649}{6.0562} = 0.85283$
>
> $h_4 = 417.44 + (0.85283)(2257.51) = 2342.71\ \text{kJ/kg}$
>
> $h_3 - h_4 = 2788.89 - 2342.71 = 446.18\ \text{kJ/kg}$
>
> **Steam and ground-water flow**
>
> $W_T = \dfrac{EP}{e_{me}} = \dfrac{16{,}000}{0.80} = 20{,}000\ \text{kW}$
>
> $\dot m_s = \dfrac{W_T}{h_3 - h_4} = \dfrac{20{,}000}{446.18} = 44.825\ \text{kg/s}$
>
> $\dot m_g = \dfrac{\dot m_s}{x_2} = \dfrac{44.825}{0.20526} = 218.38\ \text{kg/s}$
>
> **Number of wells**
>
> $\dot m_{\text{well}} = \dfrac{195{,}000}{3600} = 54.167\ \text{kg/s}$
>
> $n = \dfrac{218.38}{54.167} = 4.03$
>
> > [!success] Answer
> > $n = 4.03$: **4 wells** supply 99.2 % of the requirement, so a fifth is needed for the full 16,000 kW. The class solution (§5.8) gives 3.98, so **4 wells**.
>
> The result sits on the boundary, and the property choice determines the rounding. With the well water taken as saturated liquid at 280 °C ($h_1 = 1236.67$ kJ/kg), $x_2 = 0.2075$ and $n = 3.99$, i.e. 4 wells. A board item built on that approximation expects **4**; the strict answer with the compressed-liquid table is 5.

> [!example] Worked Example 3. Well-water flow for a 50 MW single-flash plant (Sample Problem 3)
> A liquid-dominated geothermal plant with a single flash separator receives water at 204 °C. The separator pressure is 1.04 MPa. A direct-contact condenser operates at 0.034 MPa. The turbine has a polytropic efficiency of 0.75. For a cycle output of 50 MW, what is the mass flow rate of the well water? *(Agulan L7.0 PS, p. 8)*
>
> **Basis.** The well water is saturated liquid at 204 °C; the 0.75 is used as the turbine's isentropic efficiency;[^ps3-poly] the 50 MW is the turbine output.
>
> **State 1 (saturated liquid, 204 °C)**
>
> | T (°C) | $h_f$ (kJ/kg) |
> |---|---|
> | 200 | 852.39 |
> | **204** | **870.47** |
> | 205 | 874.99 |
>
> $f = \dfrac{204 - 200}{205 - 200} = 0.8$; $\quad h_1 = 852.39 + 0.8(874.99 - 852.39) = 870.47\ \text{kJ/kg}$
>
> **State 2 (1.04 MPa)**
>
> | P (kPa) | $h_f$ | $h_{fg}$ | $h_g$ | $s_g$ |
> |---|---|---|---|---|
> | 1000 | 762.68 | 2014.44 | 2777.12 | 6.5850 |
> | **1040** | **770.09** | **2008.45** | **2778.54** | **6.5718** |
> | 1100 | 781.20 | 1999.47 | 2780.67 | 6.5520 |
>
> $f = \dfrac{1040 - 1000}{1100 - 1000} = 0.4$
>
> $x_2 = \dfrac{870.47 - 770.09}{2008.45} = \dfrac{100.38}{2008.45} = 0.04998$
>
> **State 4 (0.034 MPa)**
>
> | P (kPa) | $h_f$ | $h_{fg}$ | $s_f$ | $s_{fg}$ |
> |---|---|---|---|---|
> | 30 | 289.23 | 2335.32 | 0.9439 | 6.8235 |
> | **34** | **300.57** | **2328.58** | **0.9767** | **6.7513** |
> | 40 | 317.57 | 2318.48 | 1.0259 | 6.6431 |
>
> $f = \dfrac{34 - 30}{40 - 30} = 0.4$
>
> $x_4 = \dfrac{6.5718 - 0.9767}{6.7513} = \dfrac{5.5951}{6.7513} = 0.82874$
>
> $h_4 = 300.57 + (0.82874)(2328.58) = 2230.36\ \text{kJ/kg}$
>
> **Actual turbine work per kg of steam**
>
> $w_T' = e_t(h_3 - h_4) = (0.75)(2778.54 - 2230.36) = (0.75)(548.18) = 411.14\ \text{kJ/kg}$
>
> **Steam and well-water flow**
>
> $\dot m_s = \dfrac{50{,}000\ \text{kW}}{411.14\ \text{kJ/kg}} = 121.61\ \text{kg/s}$
>
> $\dot m_g = \dfrac{\dot m_s}{x_2} = \dfrac{121.61}{0.04998} = 2433\ \text{kg/s}$
>
> > [!success] Answer
> > $\dot m_g \approx 2433\ \text{kg/s}$ (about 8760 t/h).
>
> Water at 204 °C flashed to 1.04 MPa (181.6 °C) yields only **5 %** steam: the flash temperature drop is only 22 °C. That is why moderate-temperature resources are better served by a lower flash pressure, a double flash, or a binary cycle.

> [!example] Worked Example 4. Cooling water for the condenser (Sample Problem 4)
> The turbine power of a geothermal power plant is 2 MW and the enthalpy at the inlet of the turbine is 2500 kJ/kg. Steam flows at 2.5 kg/s. If the enthalpy at the outlet of the condenser is 300 kJ/kg and the temperature rise of the cooling water is 10 °C, what is the volume flow rate of the cooling water? *(Agulan L7.0 PS, p. 8)*
>
> **Basis.** Surface condenser; $c_{pw} = 4.187\ \text{kJ/kg·K}$; $\rho_w = 1000\ \text{kg/m}^3$.
>
> **Turbine exhaust enthalpy**
>
> $h_4 = h_3 - \dfrac{W_T}{\dot m_s} = 2500 - \dfrac{2000\ \text{kW}}{2.5\ \text{kg/s}} = 2500 - 800 = 1700\ \text{kJ/kg}$
>
> **Heat rejected**
>
> $Q_R = \dot m_s(h_4 - h_5) = (2.5)(1700 - 300) = 3500\ \text{kW}$
>
> **Cooling water**
>
> $\dot m_w = \dfrac{Q_R}{c_{pw}\,\Delta t} = \dfrac{3500\ \text{kW}}{(4.187\ \text{kJ/kg·K})(10\ \text{K})} = 83.59\ \text{kg/s}$
>
> $\dot V_w = \dfrac{83.59\ \text{kg/s}}{1000\ \text{kg/m}^3} = 0.0836\ \text{m}^3/\text{s}$
>
> > [!success] Answer
> > $\dot V_w = 0.0836\ \text{m}^3/\text{s} = 83.6\ \text{L/s}$.

> [!example] Worked Example 5. Binary geothermal plant with isobutane (Sample Problem 5)
> Consider a binary geothermal power plant with isobutane as the working fluid, using geothermal liquid water at 150 °C at a rate of 150 kg/s as the heat source. The geothermal water leaves the heat exchanger at 90 °C, while isobutane enters the turbine at 3.25 MPa and 145 °C and leaves at 80 °C and 400 kPa. Isobutane is condensed in an air-cooled condenser and then pumped to the heat-exchanger pressure. Assuming an isentropic efficiency of 90 % for the pump, determine (a) the mass flow rate of isobutane, (b) the net power output if 15 % of the turbine output is used for the fans of the condenser, and (c) the thermal efficiency of the binary cycle. The enthalpies of isobutane are $h_1 = 755.05$, $h_2 = 691.01$, $h_3 = 270.83$ and $h_4 = 276.65$ kJ/kg *(Agulan L7.0 PS, p. 8)*.
>
> **Basis.** States of isobutane: 1 turbine inlet, 2 turbine exit, 3 condenser exit, 4 pump exit (the given $h_4$ already includes the 90 % pump efficiency). Geothermal water as saturated liquid at its temperatures.
>
> **Heat given up by the geothermal water**
>
> $h_{w,150} = h_f@150\ ^\circ\text{C} = 632.25\ \text{kJ/kg}$; $\quad h_{w,90} = h_f@90\ ^\circ\text{C} = 376.97\ \text{kJ/kg}$
>
> $Q_{in} = \dot m_{geo}(h_{w,150} - h_{w,90}) = (150)(632.25 - 376.97) = (150)(255.28) = 38{,}292\ \text{kW}$
>
> **(a) Isobutane flow**
>
> $\dot m_{iso} = \dfrac{Q_{in}}{h_1 - h_4} = \dfrac{38{,}292}{755.05 - 276.65} = \dfrac{38{,}292}{478.40} = 80.04\ \text{kg/s}$
>
> **(b) Net power**
>
> $W_T = \dot m_{iso}(h_1 - h_2) = (80.04)(755.05 - 691.01) = (80.04)(64.04) = 5125.9\ \text{kW}$
>
> $W_P = \dot m_{iso}(h_4 - h_3) = (80.04)(276.65 - 270.83) = (80.04)(5.82) = 465.8\ \text{kW}$
>
> $W_{fan} = 0.15\,W_T = (0.15)(5125.9) = 768.9\ \text{kW}$
>
> $W_{net} = 5125.9 - 465.8 - 768.9 = 3891.2\ \text{kW}$
>
> **(c) Thermal efficiency**
>
> $e_{th} = \dfrac{W_{net}}{Q_{in}} = \dfrac{3891.2}{38{,}292} = 0.1016$
>
> > [!success] Answer
> > (a) $\dot m_{iso} = 80.0\ \text{kg/s}$; (b) $W_{net} = 3.89\ \text{MW}$; (c) $e_{th} = 10.2\ \%$.
>
> Water at 150 °C flashed to a useful pressure would give only a few per cent of steam; isobutane boils at about 128 °C under 3.25 MPa and reaches the turbine at 145 °C as a superheated vapor (its critical point is 134.7 °C and 3.63 MPa), so the whole of the water's sensible heat from 150 to 90 °C can be used at a pressure that keeps the turbine compact. The fans take 15 % of the turbine output and the pump another 9 %, a large parasitic load typical of binary plants.

> [!example] Worked Example 6. Overall plant efficiency, well water at 20 MPa and 300 °C (ALCO, Geothermal Power Plant No. 6, ME Board April 1988, p. 151)
> A geothermal plant draws pressurized water from a well at 20 MPa and 300 °C. The water is throttled to 1.5 MPa in a separator; the dry saturated steam passes to the turbine at 1.5 MPa and expands to 1 atm. The turbine efficiency is 85 % and the rated output is 10 MW. Find the overall plant efficiency.
>
> **Basis.** The 10 MW is the turbine output; the overall efficiency is that output divided by the energy of the well water, $\dot m_g h_1$, as in Appendix B, item 12. $h_1 = 1333.3$ kJ/kg is the compressed-liquid value at 20 MPa and 300 °C.
>
> **State 2 (1.5 MPa)**, ALCO table: $h_f = 844.89$, $h_{fg} = 1947.3$, $h_g = 2792.2$ kJ/kg, $s_g = 6.4448$ kJ/kg·K
>
> $x_2 = \dfrac{h_1 - h_f}{h_{fg}} = \dfrac{1333.3 - 844.89}{1947.3} = 0.2508$
>
> **State 4 (1 atm)**, $h_f = 419.04$, $h_{fg} = 2257$, $s_f = 1.3069$, $s_{fg} = 6.048$
>
> $x_4 = \dfrac{6.4448 - 1.3069}{6.048} = 0.8495$; $\quad h_4 = 419.04 + 0.8495(2257) = 2336.4\ \text{kJ/kg}$
>
> **Steam and well-water flow**
>
> $\dot m_s = \dfrac{W_T}{\eta_T(h_3 - h_4)} = \dfrac{10{,}000}{0.85(2792.2 - 2336.4)} = 25.81\ \text{kg/s}$
>
> $\dot m_g = \dfrac{\dot m_s}{x_2} = \dfrac{25.81}{0.2508} = 102.9\ \text{kg/s}$
>
> **Overall efficiency**
>
> $\eta_o = \dfrac{10{,}000}{\dot m_g h_1} = \dfrac{10{,}000}{(102.9)(1333.3)} = 0.0729$
>
> > [!success] Answer
> > $\eta_o = 7.29\ \%$: choice A.[^gp6]

> [!example] Worked Example 7. Power and cooling water of a flash plant on 29.6 kg/s of saturated well water (ALCO, Geothermal Power Plant Nos. 7 and 8, ME Board October 1985, pp. 152 to 154)
> A flashed-steam plant has underground hot water available as saturated liquid at 700 kPa. The wellhead pressure is 600 kPa. The flashed steam enters the turbine at 500 kPa and expands to 15 kPa, where it is condensed. The flow from the well is 29.6 kg/s. (a) Find the power produced. (b) Find the cooling-water flow if the water is available at 30 °C and a 10 °C rise is allowed in the condenser.
>
> **Basis.** The well water is saturated liquid at 700 kPa, so $h_1 = h_f$ at 700 kPa; the 600 kPa wellhead pressure plays no part in the arithmetic. The turbine exhaust enthalpy is taken from the Mollier chart, as the key does.
>
> **State 1 and 2**: $h_1 = h_2 = 697.22$ kJ/kg. At 500 kPa: $h_f = 640.23$, $h_{fg} = 2108.5$, $h_g = 2748.7$ kJ/kg.
>
> $x_2 = \dfrac{697.22 - 640.23}{2108.5} = 0.02703$; $\quad \dot m_s = x_2\dot m_g = 0.02703(29.6) = 0.80\ \text{kg/s}$
>
> **(a) Power.** From the Mollier chart, $h_4 = 2211$ kJ/kg at 15 kPa after isentropic expansion from $h_3 = 2748.7$.
>
> $W_T = \dot m_s(h_3 - h_4) = 0.80(2748.7 - 2211) = 430.2\ \text{kW}$
>
> **(b) Cooling water.** $h_5 = h_f$ at 15 kPa $= 225.94$ kJ/kg, and the exhaust enters the condenser at $h_4 = 2211$ kJ/kg (the key condenses the isentropic exhaust, as the problem gives no turbine efficiency).
>
> $\dot m_w = \dfrac{\dot m_s(h_4 - h_5)}{c_p\,\Delta t} = \dfrac{0.80(2211 - 225.94)}{(4.187)(10)} = 37.93\ \text{kg/s}$
>
> > [!success] Answer
> > (a) $W_T = 430.2$ kW (the key prints 430.16). (b) $\dot m_w = 37.9$ kg/s.[^gp78]

> [!example] Worked Example 8. The shortcut problems: given the enthalpy change (ALCO, Geothermal Power Plant Nos. 1, 2 and 4, pp. 149 to 151)
> Three ALCO problems give the enthalpy drop or the enthalpies directly, so the solver needs no steam table.
>
> **No. 1.** Ground water flows at 1,500,000 kg/h; the quality after throttling is 30 %; the enthalpy change of the steam across the turbine is 700 kJ/kg. Find the turbine power.
>
> $\dot m_s = x\dot m_g = 0.30(1{,}500{,}000) = 450{,}000\ \text{kg/h} = 125\ \text{kg/s}$
>
> $W_T = \dot m_s(h_3 - h_4) = 125(700) = 87{,}500\ \text{kW} = 87.5\ \text{MW}$ (choice B)
>
> **No. 2.** Ground water of enthalpy 700 kJ/kg enters a flash tank where the hot water has $h_f = 500$ and the steam entering the turbine has $h_g = 2750$ kJ/kg. Find the steam flow for 45 kg/s of ground water.
>
> $x = \dfrac{h_1 - h_f}{h_g - h_f} = \dfrac{700 - 500}{2750 - 500} = 0.0889$; $\quad \dot m_s = 0.0889(45) = 4.00\ \text{kg/s}$[^gp2]
>
> **No. 4.** A 12 MW plant passes 26 kg/s of steam to its turbine; the quality after throttling is 25 %; the enthalpy of the ground water is 750 kJ/kg. Find the overall efficiency.
>
> $\dot m_g = \dfrac{26}{0.25} = 104\ \text{kg/s}$; $\quad \eta_o = \dfrac{12{,}000}{104(750)} = 0.1538$
>
> > [!success] Answer
> > No. 1: 87.5 MW. No. 2: 4.00 kg/s. No. 4: 15.4 % (choice D). Overall efficiency uses the **whole** well-water flow times its enthalpy, so it is low (here 15 %) even before the turbine losses.

> [!example] Worked Example 9. Cooling water and number of wells from device efficiencies (ALCO, Geothermal Power Plant Nos. 3 and 5, pp. 150 to 151)
> **No. 3.** The turbine takes 1 kg/s of steam at $h_3 = 2750$ kJ/kg and delivers 1000 kW. The condenser outlet has $h = 210$ kJ/kg and the cooling water rises 8 °C. Find the cooling-water flow.
>
> $h_4 = h_3 - \dfrac{W_T}{\dot m_s} = 2750 - 1000 = 1750\ \text{kJ/kg}$
>
> $\dot m_w = \dfrac{\dot m_s(h_4 - h_5)}{c_p\,\Delta t} = \dfrac{1(1750 - 210)}{4.187(8)} = 45.98\ \text{kg/s}$ (choice C, 46 kg/s)
>
> **No. 5.** A 16,000 kW plant has generator and turbine efficiencies of 90 % and 80 %. The quality after throttling is 20 %, each well delivers 200,000 kg/h, and the turbine enthalpy drop is 500 kJ/kg. Find the number of wells.
>
> $\dot m_s = \dfrac{16{,}000}{(0.9)(0.8)(500)} = 44.44\ \text{kg/s} = 160{,}000\ \text{kg/h}$
>
> $\dot m_g = \dfrac{160{,}000}{0.20} = 800{,}000\ \text{kg/h}; \quad n = \dfrac{800{,}000}{200{,}000} = 4.00$
>
> > [!success] Answer
> > No. 3: 46.0 kg/s. No. 5: exactly 4 wells (choice A). In No. 5 the 16,000 kW is the **generator** output, so it is divided by both efficiencies.

> [!example] Worked Example 10. Number of production wells from electrical output (PIPE Reviewer Day 8, Example 1)
> An 18,000 kW geothermal plant has a generator efficiency of 90 % and a turbine efficiency of 80 %. If the quality after throttling is 20 % and each well discharges 400,000 kg/h, determine the number of wells required when the actual enthalpy drop across the turbine is 500 kJ/kg *(PIPE Reviewer, Day 8, p. 35)*.
>
> **Basis.** Given $\Delta h = 500\ \text{kJ/kg}$ is the ideal enthalpy drop when $\eta_T$ is applied in the chain $EP = \dot m_s \Delta h\,\eta_T\,\eta_g$ (board-exam convention).
>
> **1. Steam flow rate to the turbine**
> $$\dot m_s = \frac{EP}{\eta_g\,\eta_T\,\Delta h} = \frac{18{,}000\ \text{kW}}{(0.90)(0.80)(500\ \text{kJ/kg})} = 50.00\ \text{kg/s}$$
>
> **2. Total ground-water flow rate**
> $$\dot m_g = \frac{\dot m_s}{x_2} = \frac{50.00\ \text{kg/s}}{0.20} = 250.0\ \text{kg/s} = (250.0)(3600) = 900{,}000\ \text{kg/h}$$
>
> **3. Number of wells**
> $$N = \frac{\dot m_g}{\dot m_{\text{well}}} = \frac{900{,}000\ \text{kg/h}}{400{,}000\ \text{kg/h per well}} = 2.25\ \text{wells}$$
>
> > [!success] Answer
> > $N = 2.25\ \text{wells}$ (**2 wells** in the reviewer key, which rounds to the nearest integer; physically, **3 wells** are needed if 2 wells at 400,000 kg/h each cannot meet 900,000 kg/h).

> [!example] Worked Example 11. Well-water flow for a 50 MW plant at 205 °C and 1 MPa (PIPE Reviewer Day 8, Example 2)
> A liquid-dominated geothermal plant with a single-flash separator receives water at 205 °C. The separator pressure is 1 MPa. A direct-contact condenser operates at 0.040 MPa. The turbine has a polytropic (isentropic) efficiency of 0.75. For a cycle output of 50 MW, find the mass flow rate of the well water in kg/s *(PIPE Reviewer, Day 8, p. 36)*.
>
> **Basis.** $h_1 \approx h_f$ at 205 °C; IAPWS-IF97 steam properties.
>
> **1. Well-water enthalpy and flash steam fraction (process 1–2)**
> At $T_1 = 205\ ^\circ\text{C}$: $h_1 = h_f = 874.99\ \text{kJ/kg}$.
> At $P_2 = 1.0\ \text{MPa}$: $h_{f2} = 762.68\ \text{kJ/kg}$, $h_3 = h_{g2} = 2777.12\ \text{kJ/kg}$, $s_3 = s_{g2} = 6.5850\ \text{kJ/(kg}\cdot\text{K)}$.
> $$x_2 = \frac{h_1 - h_{f2}}{h_{g2} - h_{f2}} = \frac{874.99 - 762.68}{2777.12 - 762.68} = 0.05575$$
>
> **2. Isentropic turbine exhaust (state 4s at 0.040 MPa)**
> At $P_4 = 0.040\ \text{MPa}$: $s_{f4} = 1.0261\ \text{kJ/(kg}\cdot\text{K)}$, $s_{fg4} = 6.6430\ \text{kJ/(kg}\cdot\text{K)}$, $h_{f4} = 317.62\ \text{kJ/kg}$, $h_{fg4} = 2318.4\ \text{kJ/kg}$.
> $$x_{4s} = \frac{s_3 - s_{f4}}{s_{fg4}} = \frac{6.5850 - 1.0261}{6.6430} = 0.8368$$
> $$h_{4s} = 317.62 + 0.8368(2318.4) = 2257.73\ \text{kJ/kg}$$
>
> **3. Steam flow and well-water flow**
> $$\dot m_s = \frac{W_T'}{\eta_T (h_3 - h_{4s})} = \frac{50{,}000\ \text{kW}}{0.75(2777.12 - 2257.73)\ \text{kJ/kg}} = 128.36\ \text{kg/s}$$
> $$\dot m_g = \frac{\dot m_s}{x_2} = \frac{128.36\ \text{kg/s}}{0.05575} = 2302.2\ \text{kg/s}$$
>
> > [!success] Answer
> > $\dot m_g = 2302.2\ \text{kg/s}$ (matches the printed answer of 2302.1 kg/s).

### 5.8 Class answer key (Mallare Deck 7)

The class solutions take the well water as **saturated liquid at its temperature**, $h_1 = h_f$ at $T_1$, and do not use the well pressure. The worked examples above read $h_1$ from the compressed-liquid table, which is stricter. The two bases give slightly different answers, and in Problem 2 a different rounding of the number of wells.

| Problem | Quantity | Mallare Deck 7 (class) | Class basis, IF97 tables | Worked example above (compressed liquid) |
|---|---|---|---|---|
| 1 | $x_2$ | 0.3379 | 0.3377 | 0.3325 |
| 1 | $EP$ | 71,924 kW | 71,945 kW | 70,848 kW |
| 1 | $e_{th}'$ (turbine output basis) | 11.84 % | 11.84 % | 11.74 % |
| 1 | Overall ($EP$ basis) | 11.31 % | 11.32 % | 11.22 % |
| 2 | $x_2$ | 0.2077 | 0.2075 | 0.2053 |
| 2 | Wells | 3.98, so **4** | 3.99, so **4** | 4.03, so 5 |
| 3 | $\dot m_g$ | 2441 kg/s | 2433 kg/s | 2433 kg/s |
| 4 | $\dot V_w$ | 0.0836 m³/s | 0.0836 m³/s | 0.0836 m³/s |
| 5 | $\dot m_{iso}$ | 80.00 kg/s | 80.04 kg/s | 80.04 kg/s |
| 5 | $W_{net}$ | 3889.1 kW | 3891.1 kW | 3891.2 kW |
| 5 | $e_{th}$ | 10.16 % | 10.16 % | 10.2 % |

*Problem 3 already used $h_f$ at 204 °C, so the two IF97 columns agree; the deck's 2441 kg/s comes from its slightly lower $x_2 = 0.04993$. Problem 5 in the deck also shows an alternative with $c_p = 4.31$ kJ/kg·°C for the geothermal water ($Q_{in} = 38{,}790$ kW, $\dot m_{iso} = 81.08$ kg/s), which gives the same 10.16 % efficiency.*

**For ME 414 tests, use the class basis** unless the problem asks for the compressed-liquid state. Use the class basis ($h_1 = h_f$ at $T_1$) unless the problem specifies the compressed-liquid pressure.

---

## 6. Self-checks

> [!question]- 1. Saturated water at 250 °C is flashed to 0.5 MPa. What fraction becomes steam?
> > [!success]- Answer
> > $x = (h_f@250\ ^\circ\text{C} - h_f@0.5\ \text{MPa})/h_{fg}@0.5\ \text{MPa} = (1085.69 - 640.19)/2107.92 = 0.211$, so 21.1 % of the water becomes steam and 78.9 % is separated for reinjection.

> [!question]- 2. Why is the separated brine reinjected rather than discharged to a river?
> > [!success]- Answer
> > It maintains the reservoir pressure and recharges the reservoir, so the field is not depleted and the ground does not subside; and the brine carries dissolved minerals and gases (silica, boron, arsenic, H₂S) that would pollute surface waters. Reinjection is listed among the disadvantages because it has to be managed so that the injected water does not cool the production zone.

> [!question]- 3. Lowering the flash pressure increases the steam fraction. Why is the lowest possible flash pressure not the best?
> > [!success]- Answer
> > The output per kilogram of well water is $x_2(h_3 - h_4)$. Lowering the flash pressure raises $x_2$ but lowers the turbine inlet pressure and so the enthalpy drop $h_3 - h_4$ to the fixed condenser pressure. At the condenser pressure itself, $h_3 - h_4 = 0$. The product has a maximum between the well temperature and the condenser temperature.

> [!question]- 4. A resource delivers liquid water at 140 °C. Which plant type would you choose, and why?
> > [!success]- Answer
> > A binary plant. Flashing 140 °C water to any pressure well above the condenser pressure yields only a few per cent of steam at very low pressure and large specific volume. An organic fluid with a low boiling point takes up the water's heat at a higher vapor pressure, and the closed loop keeps the non-condensable gases and dissolved minerals of the brine out of the turbine.

> [!question]- 5. What distinguishes a double-flash plant from a single-flash plant, and where does the extra steam go?
> > [!success]- Answer
> > The separated water of the first (high-pressure) separator is throttled again in a flasher to a lower pressure, which releases additional steam. That low-pressure steam is admitted to the low-pressure side of the turbine (or a separate LP turbine), while the high-pressure steam enters at the inlet.

> [!question]- 6. Why is a geothermal plant used for base load even though its efficiency is only about 10 %?
> > [!success]- Answer
> > It has no fuel cost and its output is steady and predictable, so its cost per kilowatt-hour is lowest when it runs continuously at full output. The 10 % is measured against the enthalpy of all the water drawn up the well, most of which is returned underground; it is not a fuel-cost measure.

> [!question]- 7. In Worked Example 1, how much brine is reinjected from the separator, and at what temperature?
> > [!success]- Answer
> > $\dot m_b = (1 - 0.33251)(416.667) = 278.12\ \text{kg/s}$, as saturated liquid at 1.75 MPa, 205.7 °C.

---

## Board-Exam Solving Guide (Under 3 Minutes)

### Pattern 1: Single-flash steam fraction and electrical output

**Spot it.** Given wellhead temperature $T_1$ (and sometimes well pressure $P_1$), separator/flash pressure $P_2$, condenser pressure $P_4$, and well-water flow $\dot m_g$ (or target $EP$).

**3-Minute Steps.**
  1. Read $h_1 \approx h_f(T_1)$ (or compressed-liquid table at $P_1, T_1$ if asked).
  2. At $P_2$, read $h_{f2}$, $h_{fg2}$, $h_3 = h_{g2}$, and $s_3 = s_{g2}$. Compute $x_2 = (h_1 - h_{f2})/h_{fg2}$ and $\dot m_s = x_2\,\dot m_g$.
  3. At $P_4$, find $x_{4s} = (s_3 - s_{f4})/s_{fg4}$ and $h_{4s} = h_{f4} + x_{4s}h_{fg4}$.
  4. Compute $EP = \dot m_s (h_3 - h_{4s})\,e_t\,e_m\,e_g$ (or solve backward for $\dot m_s$ and $\dot m_g = \dot m_s/x_2$).

**Traps & conventions.** Convert vacuum readings ($P_4 = P_{\text{atm}} - P_{\text{vac}}$) before entering the table; never use $P_1$ as the turbine inlet pressure.

**Sanity check.** $x_2$ is typically $0.05$ to $0.35$, and $x_{4s}$ is typically $0.75$ to $0.88$.

### Pattern 2: Number of production wells and overall plant efficiency

**Spot it.** Given plant output $EP$ (or $W_T$), $\Delta h$ (or steam states), single-well discharge $\dot m_{\text{well}}$, or overall efficiency $\eta_o$.

**3-Minute Steps.**
  1. Back-calculate steam flow $\dot m_s = EP / (e_g\,e_m\,e_t\,\Delta h_{\text{ideal}})$.
  2. Divide by flash quality: $\dot m_g = \dot m_s / x_2$.
  3. Number of wells $N = \dot m_g / \dot m_{\text{well}}$; overall efficiency $\eta_o = EP / (\dot m_g h_1)$.

**Traps & conventions.** Check whether the problem gives turbine output or electrical output; round $N$ up if fractional unless the board key rounds to nearest integer.

**Sanity check.** Overall geothermal plant efficiency is normally $7\%$ to $16\%$.

### Pattern 3: Condenser cooling water requirement

**Spot it.** Given turbine exhaust state (or $W_T$ and $h_3$), condenser pressure $P_5$, and cooling-water temperature rise $\Delta t_w$.

**3-Minute Steps.**
  1. Find actual exhaust enthalpy $h_4' = h_3 - W_T'/\dot m_s$ (or $h_4' = h_3 - e_t(h_3 - h_{4s})$).
  2. Read condensate enthalpy $h_5 = h_f(P_5)$.
  3. Surface condenser: $\dot m_w = \dot m_s(h_4' - h_5) / (c_{pw}\,\Delta t_w)$ with $c_{pw} = 4.187\ \text{kJ/(kg}\cdot\text{K)}$.

**Traps & conventions.** Use actual $h_4'$ rather than isentropic $h_{4s}$, and divide by $1000\ \text{kg/m}^3$ if volumetric flow $\dot V_w$ in $\text{m}^3/\text{s}$ is asked.

**Sanity check.** $\dot m_w$ is roughly 30 to 60 times $\dot m_s$.

### Pattern 4: Binary cycle heat exchanger and net output

**Spot it.** Geothermal water enters and leaves a heat exchanger without flashing ($T_{\text{in}}$, $T_{\text{out}}$) to boil an organic working fluid such as isobutane or pentane.

**3-Minute Steps.**
  1. Heat input from brine: $\dot Q_{\text{in}} = \dot m_{\text{geo}}(h_{\text{in}} - h_{\text{out}}) \approx \dot m_{\text{geo}} c_p (T_{\text{in}} - T_{\text{out}})$.
  2. Organic mass flow: $\dot m_{\text{wf}} = \dot Q_{\text{in}} / (h_1 - h_4)_{\text{wf}}$.
  3. Net power: $\dot W_{\text{net}} = \dot W_{\text{turb}} - \dot W_{\text{pump}} - \dot W_{\text{fan}}$, and $\eta_{\text{th}} = \dot W_{\text{net}} / \dot Q_{\text{in}}$.

**Traps & conventions.** Keep brine and organic-fluid mass flows strictly separate; fan power (for air-cooled condensers) subtracts from net output.

**Sanity check.** Binary cycle thermal efficiency is typically $8\%$ to $14\%$.

---

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Throttling | $h_1 = h_2$ |
| Steam fraction after flashing | $x_2 = (h_1 - h_{f2})/h_{fg2}$ |
| Steam to turbine | $\dot m_s = x_2\,\dot m_g$ |
| Separated water | $\dot m_b = (1 - x_2)\,\dot m_g$ |
| Isentropic exhaust | $x_4 = (s_3 - s_{f4})/s_{fg4}$; $h_4 = h_{f4} + x_4 h_{fg4}$ |
| Ideal turbine work | $W_T = \dot m_s(h_3 - h_4)$ |
| Actual turbine work | $W_T' = \dot m_s(h_3 - h_4)e_t$ |
| Brake power | $BP = e_m W_T'$ |
| Generator output | $EP = BP\,e_g$ |
| Heat rejected | $Q_R = \dot m_s(h_4' - h_5)$ |
| Cooling water | $\dot m_w = Q_R/[c_{pw}(t_{w2} - t_{w1})]$ |
| Thermal efficiency (convention) | $e_{th} = W_T'/(\dot m_g h_1)$; overall $= EP/(\dot m_g h_1)$ |
| Binary heat exchanger | $\dot m_{geo}\,\Delta h_{water} = \dot m_{wf}(h_1 - h_4)$ |
| Binary net power | $W_{net} = \dot m_{wf}[(h_1 - h_2) - (h_4 - h_3)] - W_{fans}$ |
| Vacuum to absolute | $P_{abs} = P_{atm} - P_{vac}$; $1\ \text{mmHg} = 101.325/760\ \text{kPa}$ |

### From the Lessons 7 and 8 formula sheet

Folded in from the old *Geothermal and Combined Cycle - Formula Sheet* (2026-11-25). One formula per line, `*` is multiplication, state numbers belong to their own subsection, and items marked **(related)** are not in the Lesson 7 or 8 handouts but come up in board problems. Mallare's conventions (Deck 7).

### A.1 Steam-table basics

**Wet mixture at quality $x$**

$h = h_f + x * h_{fg}$

$s = s_f + x * s_{fg}$

$v = v_f + x * v_{fg}$

**Quality from a known property**

$x = (h - h_f) / h_{fg}$

$x = (s - s_f) / s_{fg}$

**Linear interpolation between two table rows**

$f = (X - X_{lo}) / (X_{hi} - X_{lo})$

$Y = Y_{lo} + f * (Y_{hi} - Y_{lo})$

**Compressed liquid (Mallare convention)**

$h \approx h_f$ at the liquid's temperature (never at its pressure)

**Pressure conversions**

$P_{abs} = P_{atm} - P_{vac}$

$P_{abs} = P_{gauge} + P_{atm}$

$1\ \text{mmHg} = 101.325 / 760\ \text{kPa} = 0.13332\ \text{kPa}$

$1\ \text{bar} = 100\ \text{kPa}$

$1\ \text{MPa} = 1000\ \text{kPa}$

**Key**

| Symbol | Meaning | Unit |
|---|---|---|
| $h$, $s$, $v$ | Specific enthalpy, entropy, volume of the state | kJ/kg, kJ/kg·K, m³/kg |
| $h_f$, $s_f$, $v_f$ | Saturated-liquid values at the state's pressure or temperature | same |
| $h_g$, $s_g$ | Saturated-vapor values | kJ/kg, kJ/kg·K |
| $h_{fg}$, $s_{fg}$, $v_{fg}$ | $h_g - h_f$, $s_g - s_f$, $v_g - v_f$ | same |
| $x$ | Quality: mass fraction of vapor in a wet mixture | – |
| $X$ | Value you are looking up at (pressure or temperature) | kPa or °C |
| $X_{lo}$, $X_{hi}$ | Table rows just below and just above $X$ | kPa or °C |
| $Y_{lo}$, $Y_{hi}$ | Property values in those rows | as tabulated |
| $Y$ | Interpolated property at $X$ | as tabulated |
| $f$ | Interpolation factor | – |
| $P_{abs}$, $P_{atm}$, $P_{vac}$, $P_{gauge}$ | Absolute, atmospheric, vacuum, gauge pressure | kPa or mmHg |

### A.2 Device efficiencies and the power chain

**Turbine (any working fluid)**

$e_t = (h_{in} - h_{out}') / (h_{in} - h_{out})$

$h_{out}' = h_{in} - e_t * (h_{in} - h_{out})$

**Compressor**

$e_C = (h_{out} - h_{in}) / (h_{out}' - h_{in})$

$h_{out}' = h_{in} + (h_{out} - h_{in}) / e_C$

**Pump**

$w_P = v_f * (P_{out} - P_{in}) / e_P$

$h_{out}' = h_{in} + w_P$

**Turbine shaft to generator terminals**

$e_m = 1 - \text{mechanical loss fraction}$

$BP = e_m * W_T'$

$EP = e_g * BP$

$e_{me} = e_m * e_g$

$EP = e_{me} * W_T'$

$W_T' = EP / e_{me}$

**Heat rate and steam rate (related)**

$HR = 3600 / e$

$SR = 3600 / w_{net}$

**Key**

| Symbol | Meaning | Unit |
|---|---|---|
| $h_{in}$ | Enthalpy entering the device | kJ/kg |
| $h_{out}$ | Ideal (isentropic) exit enthalpy | kJ/kg |
| $h_{out}'$ | Actual exit enthalpy | kJ/kg |
| $e_t$ | Turbine isentropic efficiency | – |
| $e_C$ | Compressor isentropic efficiency | – |
| $e_P$ | Pump isentropic efficiency | – |
| $w_P$ | Actual pump work per kg | kJ/kg |
| $v_f$ | Specific volume of the liquid entering the pump | m³/kg |
| $P_{in}$, $P_{out}$ | Pump inlet and outlet pressures | kPa |
| $W_T'$ | Actual turbine power | kW |
| $BP$ | Brake (shaft) power | kW |
| $EP$ | Electric power at the generator terminals | kW |
| $e_m$ | Mechanical efficiency | – |
| $e_g$ | Generator efficiency | – |
| $e_{me}$ | Mechanical-electrical efficiency | – |
| $HR$ | Heat rate | kJ/kW·h |
| $e$ | Efficiency of the plant or cycle, as a decimal | – |
| $SR$ | Steam rate | kg/kW·h |
| $w_{net}$ | Net work per kg of steam | kJ/kg |

### A.3 Geothermal: single-flash and dry-steam plants

**States**

| State | Where | What it is |
|---|---|---|
| 1 | Production well | Hot water at $T_1$, flow $\dot m_g$ |
| 2 | After the throttle valve | Wet mixture at flash pressure $P_2$ |
| 3 | Turbine inlet | Saturated vapor at $P_2$, flow $\dot m_s$ |
| 4 | Turbine exit | Wet mixture at condenser pressure $P_4$ (ideal $h_4$, actual $h_4'$) |
| 5 | Condenser exit | Saturated liquid at $P_4$ |
| 6 | Separator water outlet | Saturated liquid at $P_2$, flow $\dot m_b$ |

**1. Well water (Mallare convention)**

$h_1 = h_f$ at $T_1$

**1 to 2. Throttling**

$h_2 = h_1$

$x_2 = (h_1 - h_{f2}) / h_{fg2}$

**2 to 3 and 6. Separator**

$\dot m_s = x_2 * \dot m_g$

$\dot m_b = (1 - x_2) * \dot m_g$

$\dot m_g = \dot m_s / x_2$

$h_3 = h_g$ at $P_2$

$s_3 = s_g$ at $P_2$

$h_6 = h_f$ at $P_2$

**3 to 4. Turbine**

$x_4 = (s_3 - s_{f4}) / s_{fg4}$

$h_4 = h_{f4} + x_4 * h_{fg4}$

$W_T = \dot m_s * (h_3 - h_4)$

$W_T' = \dot m_s * (h_3 - h_4) * e_t$

$h_4' = h_3 - e_t * (h_3 - h_4)$

**Efficiencies (Mallare: based on all the well water)**

$e_{th}' = W_T' / (\dot m_g * h_1)$

$e_{overall} = EP / (\dot m_g * h_1)$

**Dry-steam plant (no separator)**

$\dot m_s = \dot m_g$

$h_3 = h$ of the well steam at its $P$ and $T$

**Key**

| Symbol | Meaning | Unit |
|---|---|---|
| $T_1$ | Well-water temperature | °C |
| $\dot m_g$ | Mass flow of groundwater (well water) | kg/s |
| $\dot m_s$ | Mass flow of steam to the turbine | kg/s |
| $\dot m_b$ | Mass flow of separated brine to the injection well | kg/s |
| $h_1$ … $h_6$ | Enthalpy at states 1 to 6 | kJ/kg |
| $h_{f2}$, $h_{fg2}$ | $h_f$ and $h_{fg}$ at the flash pressure $P_2$ | kJ/kg |
| $x_2$ | Quality after throttling = steam fraction of the well water | – |
| $s_3$ | Turbine-inlet entropy | kJ/kg·K |
| $h_{f4}$, $h_{fg4}$, $s_{f4}$, $s_{fg4}$ | Saturation values at the condenser pressure $P_4$ | kJ/kg, kJ/kg·K |
| $x_4$ | Quality at the end of isentropic expansion | – |
| $h_4$ | Ideal (isentropic) turbine-exit enthalpy | kJ/kg |
| $h_4'$ | Actual turbine-exit enthalpy | kJ/kg |
| $W_T$ | Ideal turbine power | kW |
| $W_T'$ | Actual turbine power | kW |
| $e_t$ | Turbine efficiency | – |
| $EP$ | Electric power | kW |
| $e_{th}'$ | Thermal efficiency, turbine-output basis | – |
| $e_{overall}$ | Overall efficiency, electric-output basis | – |

### A.4 Geothermal: condensers and wells

**Surface condenser** (states as in Section 3)

$Q_R = \dot m_s * (h_4' - h_5)$

$Q_R = \dot m_w * c_{pw} * (t_{w2} - t_{w1})$

$\dot m_w = Q_R / [c_{pw} * (t_{w2} - t_{w1})]$

$\dot V_w = \dot m_w / \rho_w$

**Direct-contact condenser (related)**

$\dot m_s * h_4' + \dot m_w * h_{w1} = (\dot m_s + \dot m_w) * h_5$

$\dot m_w = \dot m_s * (h_4' - h_5) / (h_5 - h_{w1})$

**Number of production wells** (always round up)

$\dot m_{well} = (\text{flow per well in kg/h}) / 3600$

$n = \dot m_g / \dot m_{well}$

**Key**

| Symbol | Meaning | Unit |
|---|---|---|
| $Q_R$ | Heat rejected in the condenser | kW |
| $h_5$ | Condensate enthalpy at the condenser exit ($h_f$ at $P_4$) | kJ/kg |
| $\dot m_w$ | Cooling-water mass flow | kg/s |
| $c_{pw}$ | Specific heat of water, 4.187 | kJ/kg·°C |
| $t_{w1}$, $t_{w2}$ | Cooling-water inlet and outlet temperatures | °C |
| $h_{w1}$ | Cooling-water inlet enthalpy ($h_f$ at $t_{w1}$) | kJ/kg |
| $\dot V_w$ | Cooling-water volume flow | m³/s |
| $\rho_w$ | Density of water, 1000 | kg/m³ |
| $\dot m_{well}$ | Flow from one well | kg/s |
| $n$ | Number of wells | – |

### A.5 Geothermal: double-flash (related) and binary plants

**Double-flash: second flash of the separator brine (related)**

$x_{fl} = (h_6 - h_{f,fl}) / h_{fg,fl}$

$\dot m_{s2} = x_{fl} * \dot m_b$

$W_T = \dot m_s * (h_3 - h_4) + \dot m_{s2} * (h_{g,fl} - h_4)$ (ideal, both exhausting to $P_4$)

**Binary plant states** (secondary working fluid, e.g. isobutane)

| State | Where |
|---|---|
| 1 | Turbine inlet (vaporizer exit) |
| 2 | Turbine exit |
| 3 | Condenser exit (pump inlet) |
| 4 | Pump exit (vaporizer inlet) |

**Binary plant**

$Q_{in} = \dot m_{geo} * (h_{w,in} - h_{w,out})$

$h_{w,in} = h_f$ at $t_{geo,in}$

$h_{w,out} = h_f$ at $t_{geo,out}$

$\dot m_{wf} = Q_{in} / (h_1 - h_4)$

$W_T = \dot m_{wf} * (h_1 - h_2)$

$W_P = \dot m_{wf} * (h_4 - h_3)$

$W_{fan} = (\text{fan fraction}) * W_T$

$W_{net} = W_T - W_P - W_{fan}$

$e_{th} = W_{net} / Q_{in}$

$Q_{in} = \dot m_{geo} * c_{p,geo} * (t_{geo,in} - t_{geo,out})$ (alternative when $c_p$ is given)

**Key**

| Symbol | Meaning | Unit |
|---|---|---|
| $x_{fl}$ | Quality after the brine is flashed in the flasher | – |
| $h_6$ | Separator brine enthalpy ($h_f$ at the first flash pressure) | kJ/kg |
| $h_{f,fl}$, $h_{fg,fl}$, $h_{g,fl}$ | Saturation values at the flasher pressure | kJ/kg |
| $\dot m_{s2}$ | Low-pressure steam from the flasher | kg/s |
| $Q_{in}$ | Heat taken from the geothermal water | kW |
| $\dot m_{geo}$ | Geothermal water flow through the vaporizer | kg/s |
| $h_{w,in}$, $h_{w,out}$ | Geothermal water enthalpy in and out | kJ/kg |
| $t_{geo,in}$, $t_{geo,out}$ | Geothermal water temperature in and out | °C |
| $c_{p,geo}$ | Specific heat of the geothermal water | kJ/kg·°C |
| $\dot m_{wf}$ | Working-fluid mass flow | kg/s |
| $h_1$ … $h_4$ | Working-fluid enthalpy at binary states 1 to 4 (given in the problem) | kJ/kg |
| $W_T$, $W_P$, $W_{fan}$ | Turbine shaft power, pump work, and fan power | kW |
| $W_{net}$ | Net power | kW |
| $e_{th}$ | Thermal efficiency of the binary cycle | – |

### A.6 Plant numbers to remember

| Item | Value |
|---|---|
| Geothermal reservoir temperature | 80 to 350 °C |
| Water or steam temperature for most power plants | above 180 °C |
| Extra power from double flash | 15 to 25 % |
| Water specific heat, density | 4.187 kJ/kg·°C, 1000 kg/m³ |

---

## Appendix B. Board traps

1. **Throttling keeps $h$ constant,** not $s$; the flash is irreversible.
2. **Quality after throttling is the steam fraction** of the ground water, rather than of the turbine flow.
3. **Pressurized ground water is compressed liquid;** if only $T$ is given, take $h \approx h_f$ at $T$.
4. **Vacuum readings must be converted to absolute pressure** before entering the tables; for example, a 25 in Hg vacuum on a 30 in Hg barometer leaves 5 in Hg absolute ($5 \times 0.101325/29.92 = 0.01693$ MPa, *ALCO No. 9*).
5. **The turbine inlet is saturated vapor at the separator pressure,** not the well pressure.
6. **Mechanical loss as a percentage of shaft power** multiplies the turbine output by $(1 - \text{loss})$; the generator efficiency comes after.
7. **"Mechanical-electrical efficiency"** combines $e_m e_g$; divide the electrical output by it to get the turbine work.
8. **Round the number of wells up** unless the problem's rounding says otherwise; check how close the result is to an integer.
9. **Dry steam plant: vapor-dominated field;** flash and binary plants: liquid-dominated fields.
10. **Binary plants use a secondary (organic) fluid;** the geothermal water never touches the turbine.
11. **Double flash sends the second-flash steam to the LP side** of the turbine.
12. **Plant efficiency by convention uses $\dot m_g h_1$,** all the well water, along with the reinjected brine.
13. **Geothermal plants are base-load plants.**
14. **The pressurized-water state is compressed liquid.** ALCO reads $h_1$ from the compressed-liquid table (1333.3 kJ/kg at 20 MPa, 300 °C) rather than $h_f$ at 300 °C (1344 kJ/kg); the difference moves $x_2$ from 0.251 to about 0.257.
15. **Exact against rounded $x_2$.** ALCO No. 6 rounds $x_2 = 0.2508$ to 0.25, which moves the answer from 7.29 % to 7.26 %; the printed choice is 7.29 %.
16. **The wellhead pressure is a distractor** in Nos. 7 and 8: only the saturation pressure of the well water fixes $h_1$.
17. **"Brake power of the turbine" against "output of the plant."** No. 1 asks for turbine power (no generator efficiency); No. 5 gives the generator output (divide by both efficiencies).
18. **Choice letters in Nos. 2, 7 and 8 do not match the printed answers** (see the footnotes): check your value against the worked number and ignore the printed letter.
19. **Number of wells: round up when the result is not whole.** No. 5 comes out at exactly 4.00, so 4 is right; No. 10 (4.40) needs 5.

---

## Appendix C. Source index

**Agulan, Lesson 7.0 Geothermal Power Plant (28 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 to 2 | Title; final topics | Not used (title and course outline) |
| 3 | Learning objectives | Overview |
| 4 | Geothermal power plant; resources and temperatures | §1 |
| 5 | Basic principle (energy conversion) | §1 |
| 6 to 8 | Working principle (text and figures) | §1 (figure geothermal-01) |
| 9 | Classification | §2 |
| 10 to 11 | Dry or superheated steam | §2.1 (figure geothermal-02) |
| 12 to 13 | Single flash | §2.2 (figure geothermal-03) |
| 14 to 15 | Double flash | §2.3 (figure geothermal-04) |
| 16 | Single flash with pumped wells | §2.4 |
| 17 to 18 | Binary plant | §2.5 (figure geothermal-05); footnote binary-fluid |
| 19 to 20 | Combined flash/binary plant | §2.6 (figure geothermal-06) |
| 21 | Geothermal plants in the Philippines | §1 (table); footnote makban |
| 22 | Layout of a geothermal plant (figure) | §3; same components as figure geothermal-07, not reproduced |
| 23 to 24 | Main components | §3 (figure geothermal-07) |
| 25 to 26 | Advantages and disadvantages | §4 |
| 27 | Sample problems (title) | Not used; the problems are those of the handout |
| 28 | Closing slide | Not used |

**Agulan, Lesson 7.0 Problem Solving handout (8 pages)**

| Page | Content | Placed in |
|---|---|---|
| 1 | Objectives; introduction; basic and working principle | §1 |
| 2 | Typical layout; dry steam plant | §2.1 |
| 3 | Single flash, double flash, pumped wells | §2.2 to 2.4 |
| 4 | Binary and combined flash/binary plants | §2.5, §2.6 |
| 5 | Components; advantages and disadvantages | §3, §4 |
| 6 | Single-flash plant: state points, throttling, steam fraction, turbine | §5.1 to 5.3 |
| 7 | Condenser; thermal efficiency; generator output; brake power | §5.3 to 5.5 |
| 8 | Sample problems 1 to 5 | Worked Examples 1 to 5; footnote ps3-poly |

**Mallare, 07 Geothermal Power Plant (36 slides)**

| Slides | Content | Placed in |
|---|---|---|
| 1 to 2 | Title; objectives | Not used (same as Agulan slide 3) |
| 3 | Earth's interior zones | §1 |
| 4 to 7 | Reservoirs, basic and working principle, components | §1, §3 (same content as Agulan) |
| 8 | Philippine stations with complex totals; BacMan | §1 (second table) |
| 9 to 15 | The six plant types; advantages and disadvantages | §2, §4 (adds rock catcher, scaling, 15 to 25 % double-flash gain, already in §2) |
| 16 to 20 | State points, T–s diagram, governing equations | §5.1 to 5.5 |
| 21 to 35 | Worked solutions to problems 1 to 5 | §5.8 (class answer key) |
| 36 | Closing slide | Not used |

**Capote & Mandawe, Chapter 11 Geothermal Power Plant (pp. 499 to 502)**

| Page | Content | Placed in |
|---|---|---|
| 499 | Definitions; single-flash plant and T–s diagram; magma; well-bore product | §1 (footnote magma), §5.1 (figure geothermal-08) |
| 500 | Steam- and liquid-dominated fields; fumarole; dry steam, single-flash and double-flash plants | §1, §2.1 to 2.3 |
| 501 | Pumped wells; binary plant; steam fraction; turbine output | §2.4 (figure geothermal-09), §2.5 (footnote binary-fluid), §5.2, §5.3 |
| 502 | Generator output; heat rejected; plant efficiency; sources of geothermal energy; Philippine plants | §1, §5.3 to 5.5 |

**ALCO PIPE problem-and-solution book, Geothermal Power Plant (printed pp. 149 to 153)**

| Printed pages | ALCO items | Placed in |
|---|---|---|
| 149 to 151 | Geothermal Power Plant Nos. 1 to 6 | §5.7 Worked Examples 6, 8, 9; §5.2 and §5.5 Quick facts; footnote gp6, gp2 |
| 152 to 154 | Nos. 7 and 8 | §5.7 Worked Example 7; footnote gp78 |
| 154 to 157 | Nos. 9 to 11 | Repeat Worked Examples 1 to 3 (No. 9 vacuum example in Appendix B, item 4) |

**PIPE Reviewer, Day 8: Geothermal Power Plant (pp. 27 to 36)**

| Pages | Content | Placed in |
|---|---|---|
| 27 to 30 | Geothermal definition; dry steam, flash steam, and binary steam descriptions | §1, §2.1 to §2.5 (confirms existing notes) |
| 31 to 34 | Single-flash state points, T–s diagram, and governing equations | §5.1 to §5.5 (confirms existing equations) |
| 35 | Example 1: 18,000 kW plant, 2 wells | §5.7 Worked Example 10 |
| 36 | Example 2: 50 MW single-flash plant at 205 °C, 1 MPa, 0.040 MPa | §5.7 Worked Example 11 |

---

[^magma]: Capote & Mandawe (p. 499) describe magma as "a molten metal within the earth which is basically nickel-iron in composition." Nickel-iron is the composition of the Earth's **core**, some 2900 km down. Magma is **molten silicate rock** in the crust and upper mantle, at roughly 700 to 1300 °C, and it is magma bodies a few kilometres deep that heat geothermal reservoirs. The book's own later entry (p. 502) correctly calls magma "molten rock."

[^makban]: Slide 21 prints the capacity of the Makiling-Banahaw plant as 3309 MW; Capote & Mandawe (p. 502) give 330 MW, and 3309 is a misprint for 330. Both sources spell the Negros Oriental field "Palimpinon"; the field is Palinpinon, at Valencia (Dauin area), Negros Oriental.

[^binary-fluid]: The slides and Capote & Mandawe (p. 501) describe the binary plant's two working fluids as "the steam from the production well" and "feedwater." In practice the geothermal fluid in a binary plant is usually hot **liquid** water (brine), kept under pressure so it does not flash, and the secondary fluid is a **low-boiling organic fluid** (isobutane, isopentane, n-pentane) rather than water; that choice is what lets a moderate-temperature resource run the cycle, as in Sample Problem 5.

[^ps3-poly]: The problem gives a "polytropic efficiency" of 0.75. The polytropic (small-stage) efficiency of a turbine is slightly lower than its overall isentropic efficiency, because the losses of each stage are partly recovered as heat by the stages after it (the reheat factor); for a single machine at these pressure ratios the difference is of the order of 1 to 2 percentage points. No stage data are given, so 0.75 is applied as the isentropic efficiency, which is what the problem intends.

[^gp6]: The printed solution carries $x_2 = 0.25$ (rounded from 0.2508), so it reaches 7.26 % and $\dot m_g = 371{,}664$ kg/h; the more exact $x_2$ gives 370,480 kg/h and 7.29 %, which is the choice printed with the problem. Modern tables at 1.5 MPa give $h_f = 844.55$, $h_{fg} = 1946.4$, $s_g = 6.4430$; the answer stays at 7.3 %.

[^gp78]: The four choices printed under No. 7 carry the unit kg/s (430.13, 540.23, 370.93, 210.34) although the question asks for kW; 430.13 is the near match to the power, and No. 8 prints no choices of its own. The worked values (430.16 kW, 37.93 kg/s) are consistent with the tables. A table-based check of $h_4$ at 15 kPa by the entropy method ($s_g$ at 500 kPa = 6.8207, $s_f$ = 0.7549, $s_{fg}$ = 7.2522, $h_f$ = 225.94, $h_{fg}$ = 2372.3 kJ/kg) gives $x_4 = 0.836$ and $h_4 = 2210$ kJ/kg, within 1 kJ/kg of the Mollier reading of 2211. *(standard textbook result)*

[^gp2]: The key writes $x = 0.0888$ and 4 kg/s. The printed choices are 2.27, 3.27, 4.27 and 9.27 kg/s, so the keyed 4.00 is not among them; 4.27 is the nearest and is the probable intended letter (C). Work from 4.00.
