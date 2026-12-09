---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Power Plant Design with Renewable Energy
topic: "Condensers, feedwater & cooling towers"
subtopic:
  - Steam condensers
  - Air in condensers and vacuum efficiency
  - Condenser heat balance and design
  - Cooling towers
  - Boiler feedwater pumps
concepts:
  - Functions of a condenser
  - Surface and jet (contact) condensers
  - Low-level, high-level (barometric) and ejector condensers
  - Dalton's law in the condenser; air removal
  - Vacuum efficiency and corrected vacuum
  - Condenser efficiency and terminal temperature difference
  - Condenser heat balance, LMTD, tube count and length
  - Natural- and mechanical-draft cooling towers
  - Range, approach, cooling tower effectiveness
  - Evaporation, drift, blowdown and makeup water
  - Feedwater loop from condenser to boiler; make-up; heat saving equipment
  - Feedwater sources; boiler feed pump parts
  - Pump work and pump power input
sources:
  - "Agulan, Lesson 2.2 Steam Prime Mover, Steam Condenser & Feedwater Pump (44 slides): slides 26-37, 40-43"
  - "Agulan, Lesson 2.0 Steam Power Plant: slides 16-19; Problem Solving handout: pp. 11-13, p. 16 (problems 13-15)"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 8 Steam Prime Movers: pp. 457-458"
  - "Capote & Mandawe, Power Plant Engineering Reviewer, Ch. 10 Feed Water Loop (first page)"
  - "Mallare, 02.5 Steam Power Plant Cont. v1.1: slides 44-59 (carried over from the superseded 3-Day pack)"
  - "PIPE Reviewer, Day 7 (Steam Condenser & Steam Pump): pages 16-24"
status: unread
board-subject: PIPE
tags:
  - Condensers-feedwater-and-cooling-towers
semester: 4th Year - 1st Semester
needs:
  - "[[Steam Prime Movers (Nozzles, Turbines and Engines)]]"
  - "[[Psychrometrics and Air Conditioning Processes]]"
  - "[[Pumps]]"
---

# Condensers, cooling towers and feedwater pumps

> [!abstract] Overview
> - **The steam condenser:** its two functions, the surface and jet types and their variants, and the air that leaks into it.
> - **Vacuum:** Dalton's law in the condenser, corrected vacuum, air removal and the vacuum efficiency.
> - **Condenser heat balance and design:** cooling water flow, condenser efficiency, LMTD, required surface, and tube sizing.
> - **Cooling towers:** types, range and approach, the heat and mass balance on the air, and the make-up water.
> - **The feedwater loop** from the condenser to the boiler, and **the boiler feed pump:** feedwater sources, parts, pump work and power input.
> - **Worked examples:** the handout's condenser and feed pump problems (13 to 15), a condenser trial balance, a cooling tower balance, and a utility feed pump.

**Sources.** Engr. Anthony Vic C. Agulan, *Lesson 2.2 Steam Prime Mover, Steam Condenser & Feedwater Pump* (NEUST ME 414), slides 26 to 37 and 40 to 43; slides 16 to 19 of *Lesson 2.0 Steam Power Plant*; pages 11 to 13 and problems 13 to 15 of the *Lesson 2.0 Problem Solving* handout (cited as L2.0 PS); Capote & Mandawe, *Power Plant Engineering Reviewer*, Chapter 8, pp. 457 to 458, and the first page of Chapter 10, *Feed Water Loop* (cited as Capote & Mandawe Ch. 10); Engr. Darren Efren D.C. Mallare, *02.5 Steam Power Plant Cont. v1.1*, slides 44 to 59 (cited as Mallare Deck 2.5); and *PIPE Reviewer, Day 7* (cited as Day 7 Reviewer, pp. 16 to 24).

**How to read this pack.** The condenser, the cooling tower and the feed pump close the Rankine loop: the condenser turns the turbine exhaust back into water, the cooling tower rejects the heat the condenser collected, and the feed pump returns the water to the boiler. Sections 1 to 4 cover the condenser, Section 5 covers the cooling tower, and Section 6 covers the feedwater loop and the feed pump. The plant-level layout and component descriptions appear in [[Steam Power Plant Layout, Circuits and Components]]; this pack does the quantitative work.

**Assumed background.** Nozzle and turbine expansion from [[Steam Prime Movers (Nozzles, Turbines and Engines)]]; psychrometric relations and cooling tower definitions from [[Psychrometrics and Air Conditioning Processes]]; pump head, specific speed, and NPSH/cavitation from [[Pumps]].

## 1. The condensing plant

In a steam power plant, the **condenser** sits directly beneath the exhaust hood of the low-pressure turbine on heavy spring supports or an expansion joint. Cold river, sea or cooling-tower water flows inside a dense bundle of thin metal tubes while low-pressure steam rushes out of the last turbine blades and condenses into liquid droplets on the cold outer tube walls. Because liquid water occupies roughly 1/1600 the volume of low-pressure steam, that rapid condensation holds a deep vacuum at the turbine exhaust. Without the condenser, the turbine would have to exhaust against atmospheric pressure, cutting cycle work sharply, and the plant would waste treated boiler water to the air.

> [!info] Steam condenser
> A device used to maintain a vacuum at the exhaust of a steam prime mover by transferring the heat of the exhaust steam to circulating water, or to air, at the lowest available ambient temperature *(Capote & Mandawe p. 457)*.
>
> Cooling water circulates continuously from the condenser to the cooling tower and back. The low-pressure exhaust steam leaving the turbine gives up its heat to this water in the condenser and condenses *(Agulan L2.2, slide 27; Agulan L2.0 PS, p. 11)*.

**Functions of the steam condenser** *(Agulan L2.2, slide 27; Agulan L2.0 PS, p. 11; Agulan L2.0, slide 16)*:

1. **Create a vacuum at the turbine exhaust** to increase turbine output, because a lower back pressure gives a larger enthalpy drop across the turbine blades.
2. **Convert exhaust steam to liquid** so it can be pumped back to the boiler as pure feedwater, so the water-treatment plant only has to supply make-up water.

![[9.5-01-elements-of-condensing-plant.webp|600]]
*Elements of a condensing plant: steam from the boiler expands in the turbine; the exhaust is condensed in the condenser by cooling water from the cooling tower; the condensate collects in the hot well and is returned to the boiler by the feed pump. Agulan L2.2, slide 26.*

A condensing plant consists of the **condenser**, the **cooling water supply** (circulating pump, and a cooling tower or natural water body), the **condensate extraction pump** and **hot well**, the **air extraction** equipment (steam jet ejectors or vacuum pumps), and the **feed pump** that returns the water to the boiler.

![[9.5-02-condenser-cutaway.webp|500]]
*Condenser: steam enters at the top, flows over the tubes carrying the coolant, and leaves as liquid condensate at the bottom. Agulan L2.2, slide 28.*

**How much the vacuum is worth.** Steam at 7 MPa and 550 °C expanded isentropically to atmospheric pressure (100 kPa) gives up 1009 kJ/kg; expanded to 20 kPa it gives up 1241 kJ/kg, and to 10 kPa, 1330 kJ/kg, a third more than to the atmosphere, for only slightly more heat supplied in the boiler (the condensate returns colder). The price is volume: at 10 kPa the exhaust occupies 12.3 m³/kg against 1.6 m³/kg at 100 kPa, which is why the last stages of a condensing turbine and its exhaust hood are so large.

> [!tip] Quick fact
> Steam at 7 MPa and 550 °C gives up 1009 kJ/kg expanding to 100 kPa and **1330 kJ/kg to 10 kPa**, a third more.

## 2. Types of condensers

### 2.1 Surface condensers

A **surface condenser** is a large horizontal shell-and-tube heat exchanger bolted below the turbine exhaust neck. Thousands of 19 to 25 mm thin-walled tubes run between heavy drilled tube sheets at each end, enclosed by removable **water boxes** that direct cooling water through the tubes in one or two passes. **Admiralty brass**, **copper-nickel** or **titanium** tubes are chosen so river or seawater inside the tubes resists corrosion and biofouling while still conducting heat well; in large units the water boxes are **divided** down the middle so operators can isolate and clean half the tube bundle while the turbine keeps running at reduced load.

> [!info] Surface condenser
> A heat exchanger in which the exhaust steam is condensed under vacuum by giving up its latent heat to a cooling fluid, ordinarily water, without the two streams mixing *(Capote & Mandawe p. 457)*. The usual design is shell-and-tube: the cooling water flows through the tubes and the exhaust steam condenses on their outside, in the shell *(Agulan L2.2, slide 29; Agulan L2.0 PS, p. 11)*.

![[9.5-03-surface-condenser-hotwell.webp|450]]
*Surface condenser: water enters and leaves through flanged water boxes at the ends, passing through the tubes held in the tube sheets; steam enters at the top, the air is drawn off to the ejector (vacuum) system, and the condensate collects in the hot well. Agulan L2.2, slide 30.*

![[9.5-06-surface-condenser-flow.webp|400]]
*Two-pass surface condenser: the cooling water enters, makes two passes through the tubes, and leaves; the steam condenses on the tubes and the condensate and non-condensable gas are drawn off separately. Mallare Deck 2, slide 15.*

**Advantages** *(Agulan L2.2, slide 31; Agulan L2.0 PS, p. 11)*:

1. The condensate stays free of cooling-water impurities and returns directly to the boiler as clean feedwater.
2. Because the two streams never mix, poor-quality river or seawater can serve as coolant, which lowers water-treatment costs.
3. Condensate subcooling is easy to control by regulating the cooling-water flow rate.
4. A surface condenser can hold a high vacuum, around 73.5 cmHg on a 76 cm barometer, which raises plant thermal efficiency and suits large utility units.

**Disadvantages**:

1. Capital and maintenance costs are high because of the large shell, tube sheets, and thousands of corrosion-resistant tubes.
2. The unit is bulky, requires substantial floor space and headroom, and needs more cooling water than a jet condenser.
3. Tubes can foul on the water side or leak at the tube sheets and let raw water contaminate the condensate.

The usual arrangements of the steam flow in a surface condenser are **down-flow** (steam enters at the top and flows down over the tubes to the condensate outlet at the bottom), **central-flow** (steam flows radially inward over the tube nest to an air suction at the centre), and **inverted flow** (steam enters at the bottom and flows up). An **evaporative condenser** sprays water over the outside of tubes carrying the steam and cools them with air; it is used where cooling water is scarce.

### 2.2 Jet (contact) condensers

A **jet (contact) condenser** replaces the tube bundle with a hollow mixing chamber fitted with spray nozzles or cascaded baffle trays. Cold cooling water rains down through the rising exhaust steam so condensation happens by direct mixing, and the combined warm water drains out the bottom. Because there are no tube walls, the vessel is compact and inexpensive, but if the extraction pump trips or a vacuum breaker fails, water can flood upward into the turbine blades.

> [!info] Jet (contact) condenser
> A condenser in which the exhaust steam is brought into direct contact with a cooling liquid, usually water, and condenses by giving up its latent heat to the liquid *(Capote & Mandawe p. 457)*. The steam and cooling water mix, and leave at the same temperature *(Agulan L2.2, slide 32; Agulan L2.0 PS, p. 12)*.

![[9.5-04-jet-condenser-with-cooling-pond.webp|450]]
*Jet condenser: cold water sprayed into the steam space condenses it; the mixture is removed by the condensate extraction pump, part is returned to the boiler as feedwater, and the overflow goes to the cooling pond. Agulan L2.2, slide 33.*

**Advantages** *(Agulan L2.2, slide 34; Agulan L2.0 PS, p. 12)*:

1. Construction is simple with no tube sheets or thousands of thin tubes; installation and maintenance costs stay low.
2. The compact chamber takes much less floor space than a surface condenser.
3. Direct mixing brings the steam and water to the same exit temperature, so less cooling water is needed.

**Disadvantages**:

1. Condensate is wasted unless the cooling water itself meets boiler-feed purity, which rules out jet condensers for large high-pressure power plants.
2. Failure of the condensate extraction pump can flood the condenser shell and send water back into the turbine exhaust.
3. Dissolved air entering with the cooling water lowers the attainable vacuum compared with a surface condenser.

![[9.5-05-jet-vs-surface-condenser.webp|500]]
*Jet condenser (direct contact, mixed type: condensate is cooling water plus condensed steam) and surface condenser (indirect contact, non-mixed type). Mallare Deck 2, slide 15.*

| Jet condenser type | Arrangement |
|---|---|
| Low-level (parallel-flow or counter-flow) | The condenser stands low, near the hot well; an extraction pump removes the mixture of condensate and water |
| High-level (barometric) | The condenser stands on a tall tail pipe, at least about 10.3 m above the hot well, so that the water column in the pipe balances the atmospheric pressure and the mixture drains by gravity without an extraction pump |
| Ejector | Water issuing from converging nozzles entrains the steam and the air; the kinetic energy of the water carries the mixture out against the atmospheric pressure |

The height of the barometric condenser follows from the hydrostatic balance. With a perfect vacuum above the column, $h = P_{\text{atm}}/(\rho g) = 101{,}325/(1000 \times 9.81) = 10.33\ \text{m}$; the actual pipe is somewhat longer to allow for the finite condenser pressure, pipe friction, and barometric swings.

![[9.5-18-barometric-condenser-leg.webp|480]]
*Barometric (high-level) jet condenser: the vertical tail pipe holds a water column balancing $P_{\text{atm}} - P_c$ so the mixture drains by gravity into the hot well without an extraction pump.*

**Comparison** *(Agulan L2.0 PS, pp. 11 to 12)*:

| | Surface condenser | Jet condenser |
|---|---|---|
| Contact | Indirect, through the tube walls | Direct mixing |
| Condensate | Pure; returned to the boiler | Mixed with cooling water; wasted unless the water is pure |
| Cooling water quality | May be impure | Must be pure if the condensate is reused |
| Cooling water quantity | More | Less |
| Vacuum attainable | High | Lower (more air enters with the cooling water) |
| Cost and space | High cost, bulky | Low cost, compact |
| Use | Modern power plants | Small plants; rare today |

> [!tip] Quick fact
> - Surface condenser: pure condensate; impure cooling water allowed. Jet condenser: mixed; less cooling water.
> - Barometric condenser: about 10.3 m tail pipe, no extraction pump.

## 3. Air in the condenser and the vacuum

Because the condenser shell sits well below atmospheric pressure, outside air continuously leaks in through turbine shaft gland seals, flange gaskets and valve stems, while dissolved air also enters with the feedwater. Unlike steam, air does not condense on the cold tubes; if left inside, it builds up as an insulating gas blanket around the tube bundle that slows heat transfer and raises the total condenser pressure.

By **Dalton's law**, the total pressure in the condenser is the sum of the partial pressures of the steam and the air:

$$P_c = P_s + P_a$$

The steam partial pressure $P_s$ is the saturation pressure at the temperature of condensation. Air therefore raises the condenser pressure above the saturation pressure, which reduces the turbine output, blankets the tubes with non-condensable gas, and carries dissolved oxygen into the condensate where it causes boiler corrosion. The air is drawn off from the coolest part of the condenser, where the ratio of air to steam is highest, by **steam jet air ejectors** (a converging-diverging steam nozzle entraining the air, as in [[Steam Prime Movers (Nozzles, Turbines and Engines)]]) or by vacuum pumps.

![[9.4-04-steam-ejector-nozzle.webp|450]]
*Steam jet ejector: the motive steam expands in the nozzle and entrains the air drawn from the condenser. Mallare Deck 2.5, slide 4.*

> [!info] Vacuum efficiency
> The ratio of the actual vacuum in the condenser to the ideal vacuum, the vacuum that would exist if there were no air and the condenser pressure were the saturation pressure of the steam *(Capote & Mandawe p. 457; Mallare Deck 2.5, slide 46)*.
>
> Formula: $e_v = \dfrac{\text{actual vacuum}}{\text{ideal vacuum}} = \dfrac{P_{\text{atm}} - P_{\text{total}}}{P_{\text{atm}} - P_{\text{sat}}}$[^vac-eff]
>
> where $P_{\text{atm}}$ is the barometric pressure, $P_{\text{total}}$ the actual (total) absolute pressure in the condenser, and $P_{\text{sat}}$ the saturation pressure at the temperature of the steam in the condenser.
>
> Units: dimensionless; any consistent pressure unit (mmHg, kPa).
>
> Example: see Worked Example 1.

> [!info] Vacuum, absolute pressure and corrected vacuum
> Condenser pressure is often stated as a **vacuum**, the amount by which it is below the barometric pressure. To compare readings taken at different elevations or weather conditions, the **corrected vacuum** refers the measured absolute pressure to a standard 760 mmHg barometer *(Day 7 Reviewer, p. 20)*.
>
> Formula: $P_{\text{abs}} = P_{\text{barometer}} - \text{vacuum}$; $\quad V_{\text{corr}} = 760 - (P_{\text{barometer}} - V_{\text{actual}})$
>
> Units: $760\ \text{mmHg} = 29.92\ \text{inHg} = 101.325\ \text{kPa}$.
>
> Example: a vacuum of 710 mmHg with a 760 mmHg barometer is $50\ \text{mmHg} = 6.67\ \text{kPa}$ absolute.

> [!example] Worked Example 1. Vacuum efficiency (Sample Problem 13)
> Determine the vacuum efficiency of a surface condenser that operates at a vacuum of 635 mmHg, with the exhaust steam entering at 45.81 °C. The barometric pressure is 760 mmHg *(Agulan L2.0 PS, p. 16; Mallare Deck 2.5, slides 47 to 49)*. Find also the partial pressure of the air.
>
> **Saturation pressure** at 45.81 °C (Table A-5): $P_{\text{sat}} = 10\ \text{kPa}$
>
> $P_{\text{sat}} = (10\ \text{kPa})\left(\dfrac{760\ \text{mmHg}}{101.325\ \text{kPa}}\right) = 75.01\ \text{mmHg}$
>
> **Ideal vacuum**
>
> $P_{\text{atm}} - P_{\text{sat}} = 760 - 75.01 = 684.99\ \text{mmHg}$
>
> **Vacuum efficiency**
>
> $e_v = \dfrac{635\ \text{mmHg}}{684.99\ \text{mmHg}}$
>
> $e_v = 0.9270$
>
> **Partial pressure of the air**
>
> $P_{\text{total}} = 760 - 635 = 125\ \text{mmHg} = (125)\left(\dfrac{101.325}{760}\right) = 16.67\ \text{kPa}$
>
> $P_a = P_{\text{total}} - P_{\text{sat}} = 16.67 - 10.00 = 6.67\ \text{kPa}$
>
> > [!success] Answer
> > $e_v = 92.70\ \%$; the air contributes 6.67 kPa of the 16.67 kPa condenser pressure.
>
> Without the air the condenser would be at 10 kPa. The 6.67 kPa of air raises the back pressure by two thirds, which is why air leakage is watched as closely as the cooling water.

> [!tip] Quick fact
> - Vacuum efficiency = actual vacuum / ideal vacuum, less than 1.
> - Vacuum is not absolute pressure: subtract it from the barometer reading before using a steam table.
> - The saturation pressure belongs to the condensate temperature; the rest of the total pressure is air.

## 4. Condenser heat balance and design

### 4.1 Heat balance

![[9.5-07-condenser-in-rankine-plant.webp|550]]
*The condenser as a control volume in the steam plant: the exhaust at state 2 ($P_2$, $x_2$) enters, the condensate leaves at state 3, and the cooling water $\dot m_{\text{water}}$ removes $\dot Q_{\text{cond}}$ with a temperature rise $\Delta T$. Agulan L2.2, slide 40.*

> [!info] Condenser heat balance
> The heat absorbed by the cooling water equals the heat rejected by the condensing steam *(Capote & Mandawe p. 457; Mallare Deck 2.5, slide 46)*.
>
> Formula: $\dot m_w\,c_{pw}\,(t_2 - t_1) = \dot m_s\,(h_s - h_f)$
>
> where $\dot m_w$ is the cooling water flow, $t_1$ and $t_2$ its inlet and outlet temperatures, $h_s$ the enthalpy of the exhaust steam entering, and $h_f$ the enthalpy of the condensate leaving. Capote & Mandawe multiply the right side by a heat extraction factor $E_h$, the fraction of the steam's heat that reaches the water; with no heat lost to the surroundings, $E_h = 1$.
>
> Units: kW (kJ/s) or kJ/h; $c_{pw} = 4.187\ \text{kJ/kg·°C}$ (1.0 Btu/lb·°F).
>
> Example: 50 kg/s of exhaust steam condensing from $h_s = 2300$ to $h_f = 191.8\ \text{kJ/kg}$ with a 10 °C water rise needs $\dot m_w = (50)(2108.2)/[(4.187)(10)] = 2518\ \text{kg/s}$, about 50 kg of water for every kilogram of steam.

With no subcooling the condensate leaves as saturated liquid at the condenser pressure, $h_f = h_{f}(P_c)$. With subcooling (**undercooling**), the condensate drops below $T_{\text{sat}}$ by $\Delta T_{\text{sub}} = T_{\text{sat}} - t_{\text{hotwell}}$, and $h_f$ is the liquid enthalpy at the hot-well temperature. Excessive undercooling wastes heat in the cooling water that the boiler must later replace.

> [!info] Terminal temperature difference, condenser efficiency and LMTD
> The steam condenses at the constant temperature $T_{\text{sat}}$, while the cooling water warms from $t_1$ to $t_2$. The temperature difference between them falls along the tube, from $\theta_1 = T_{\text{sat}} - t_1$ at the water inlet to the **terminal temperature difference** $\theta_2 = T_{\text{sat}} - t_2$ at the outlet. **Condenser efficiency** measures how much of that maximum possible water temperature rise is achieved *(Day 7 Reviewer, p. 21)*, and the effective mean driving difference is the log-mean temperature difference.
>
> Formula: $\eta_c = \dfrac{t_2 - t_1}{T_{\text{sat}} - t_1} = 1 - \dfrac{\theta_2}{\theta_1}$; $\quad \text{LMTD} = \dfrac{\theta_1 - \theta_2}{\ln(\theta_1/\theta_2)}$; $\quad \dot Q = U A\,(\text{LMTD})$
>
> Units: °C (or °F); $U$ in W/m²·K (or Btu/h·ft²·°F); $A$ in m² (or ft²); $\eta_c$ dimensionless.
>
> Example: $T_{\text{sat}} = 45.8\ \text{°C}$, water 30 to 38 °C: $\theta_1 = 15.8$, $\theta_2 = 7.8$, $\eta_c = 8/15.8 = 50.6\ \%$, LMTD $= 8.0/\ln(2.026) = 11.3\ \text{°C}$.

![[9.5-17-condenser-lmtd-profile.webp|540]]
*Condenser temperature profile: the steam condenses at constant $T_{\text{sat}}$ while cooling water warms from $t_1$ to $t_2$, shrinking the driving temperature difference from $\theta_1$ to the terminal temperature difference $\theta_2$.*

> [!example] Worked Example 6. Condenser trial: corrected vacuum, condenser efficiency and exhaust quality (Day 7 Reviewer)
> During a trial on a steam condenser, the observed condenser vacuum is 680 mmHg at a barometer reading of 764 mmHg. Mean condenser temperature is 36.2 °C, hot-well temperature is 30 °C, condensate formed is 1780 kg/h, and 1250 kg/min of cooling water enters at 20 °C and leaves at 32 °C. Taking $c_{pw} = 4.186\ \text{kJ/kg·K}$, determine (a) the condenser vacuum corrected to a 760 mmHg barometer, (b) the vacuum efficiency, (c) the undercooling of the condensate, (d) the condenser efficiency, and (e) the quality of the steam entering the condenser *(Day 7 Reviewer, p. 22)*.
>
> **Basis:** Steam properties at 36.2 °C interpolated from Table A-4 ($P_{\text{sat}} = 6.011\ \text{kPa} = 45.09\ \text{mmHg}$, $h_f = 151.65\ \text{kJ/kg}$, $h_{fg} = 2415.04\ \text{kJ/kg}$); hot-well liquid $h_{f,30} = 125.74\ \text{kJ/kg}$.
>
> **(a) Corrected vacuum**
>
> $V_{\text{corr}} = 760 - (P_{\text{bar}} - V_{\text{actual}}) = 760 - (764 - 680)$
>
> $V_{\text{corr}} = 676\ \text{mmHg}$
>
> **(b) Vacuum efficiency**
>
> $e_v = \dfrac{V_{\text{actual}}}{P_{\text{bar}} - P_{\text{sat}}} = \dfrac{680}{764 - 45.09} = 0.9459$
>
> **(c) Undercooling of condensate**
>
> $\Delta T_{\text{sub}} = 36.2 - 30.0 = 6.2\ \text{°C}$
>
> **(d) Condenser efficiency**
>
> $\eta_c = \dfrac{t_2 - t_1}{T_{\text{sat}} - t_1} = \dfrac{32 - 20}{36.2 - 20} = 0.7407$
>
> **(e) Quality of entering steam**
>
> $\dot m_w = (1250\ \text{kg/min})(60\ \text{min/h}) = 75{,}000\ \text{kg/h}$
>
> $\dot Q = \dot m_w\,c_{pw}\,(t_2 - t_1) = (75{,}000)(4.186)(32 - 20) = 3{,}767{,}400\ \text{kJ/h}$
>
> $h_s = h_{f,30} + \dfrac{\dot Q}{\dot m_s} = 125.74 + \dfrac{3{,}767{,}400}{1780} = 125.74 + 2116.52 = 2242.26\ \text{kJ/kg}$
>
> $x_s = \dfrac{h_s - h_f}{h_{fg}} = \dfrac{2242.26 - 151.65}{2415.04} = 0.8657$
>
> > [!success] Answer
> > (a) 676 mmHg; (b) 94.59 %; (c) 6.2 °C undercooling; (d) 74.07 %; (e) 86.57 % quality.

> [!tip] Quick fact
> The heat balance uses $h_s - h_f$ with the **actual** exhaust enthalpy $h_s$. The LMTD uses the constant saturation temperature on the steam side.

### 4.2 Sizing the tubes

Once the heat load and the LMTD are known, the tube surface follows from $A = \dot Q/(U\cdot\text{LMTD})$. The number of tubes is set by the water velocity in them, and the length by the surface:

$$d_i = d_o - 2t, \qquad a_t = \frac{\pi}{4} d_i^2$$

$$n_{\text{per pass}} = \frac{\dot V_w}{a_t\, V_w}, \qquad N = (\text{number of passes})\,n_{\text{per pass}}$$

$$A = N\,\pi\, d_o\, L \quad\Longrightarrow\quad L = \frac{A}{N\pi d_o}$$

In a two-pass condenser the water flows through half the tubes and returns through the other half, so the number of tubes carrying the flow at one time is the number per pass, and the total is twice that. The surface is measured on the outside of the tubes, where the steam condenses.

> [!example] Worked Example 2. Surface condenser design (Sample Problem 14)
> A 10,000 kW turbine-generator uses 10 lb of steam per kWh at rated load. Steam is supplied at 650 psia and 700 °F. The vacuum in the surface condenser is 29 in of mercury referred to a 30 in barometer. The circulating water enters at 60 °F and leaves at 72 °F, with no subcooling of the condensate. The generator efficiency is 92 %. The condenser tubes are 3/4 in OD with a wall thickness of 0.049 in, and the water velocity in the tubes is 7 ft/s. Assuming no other losses, find (a) the circulating water in gallons per minute, (b) the tube surface, (c) the number of tubes for a two-pass condenser, and (d) the length of the tubes. Use $U = 700\ \text{Btu/h·ft}^2\text{·°F}$ *(Agulan L2.0 PS, p. 16; Mallare Deck 2.5, slides 50 to 54)*.
>
> **Given:** $P_e = 10{,}000\ \text{kW}$; steam rate $10\ \text{lb/kWh}$; $e_g = 0.92$; $t_1 = 60\ \text{°F}$, $t_2 = 72\ \text{°F}$
>
> $\dot m_s = (10{,}000\ \text{kW})(10\ \text{lb/kWh}) = 100{,}000\ \text{lb/h}$
>
> **States** (steam tables)[^ps14-props]
>
> Inlet, 650 psia and 700 °F: $h_1 = 1347.9\ \text{Btu/lb}$
>
> Condenser, $30 - 29 = 1\ \text{inHg} = 0.4912\ \text{psia}$: $T_{\text{sat}} = 79.0\ \text{°F}$, $h_f = 47.07\ \text{Btu/lb}$
>
> **Enthalpy of the exhaust.** The turbine shaft work per pound of steam is the generator output divided by the generator efficiency and the steam flow:
>
> $w_t = \dfrac{3412.14\ \text{Btu/kWh}}{(10\ \text{lb/kWh})(0.92)} = 370.88\ \text{Btu/lb}$
>
> $h_2 = h_1 - w_t = 1347.9 - 370.88 = 977.0\ \text{Btu/lb}$
>
> **Heat rejected**
>
> $\dot Q = \dot m_s(h_2 - h_f) = (100{,}000)(977.0 - 47.07) = 92{,}993{,}000\ \text{Btu/h}$
>
> **(a) Circulating water**
>
> $\dot m_w = \dfrac{\dot Q}{c_p(t_2 - t_1)} = \dfrac{92{,}993{,}000}{(1.0)(72 - 60)} = 7{,}749{,}400\ \text{lb/h}$
>
> $\text{gpm} = \dfrac{7{,}749{,}400\ \text{lb/h}}{(8.333\ \text{lb/gal})(60\ \text{min/h})} = 15{,}500\ \text{gpm}$
>
> **(b) Tube surface**
>
> $\theta_1 = 79.0 - 60 = 19.0\ \text{°F}$; $\quad \theta_2 = 79.0 - 72 = 7.0\ \text{°F}$
>
> $\text{LMTD} = \dfrac{19.0 - 7.0}{\ln(19.0/7.0)} = 12.02\ \text{°F}$
>
> $A = \dfrac{\dot Q}{U\,(\text{LMTD})} = \dfrac{92{,}993{,}000}{(700)(12.02)} = 11{,}050\ \text{ft}^2$
>
> **(c) Number of tubes**
>
> $d_i = 0.75 - 2(0.049) = 0.652\ \text{in}$; $\quad a_t = \dfrac{\pi}{4}\left(\dfrac{0.652}{12}\right)^2 = 0.0023186\ \text{ft}^2$
>
> $\dot V_w = \dfrac{7{,}749{,}400\ \text{lb/h}}{(62.34\ \text{lb/ft}^3)(3600\ \text{s/h})} = 34.53\ \text{ft}^3/\text{s}$
>
> $n_{\text{per pass}} = \dfrac{34.53}{(0.0023186)(7)} = 2127.6$, say 2128 tubes
>
> $N = (2)(2128) = 4256\ \text{tubes}$
>
> **(d) Tube length**
>
> $L = \dfrac{A}{N\pi d_o} = \dfrac{11{,}050}{(4256)\pi(0.75/12)}$
>
> $L = 13.2\ \text{ft}$
>
> > [!success] Answer
> > (a) 15,500 gpm; (b) 11,050 ft²; (c) 4256 tubes (2128 per pass); (d) 13.2 ft.
>
> Each answer feeds the next: the heat load sets the water flow, the water flow and velocity set the number of tubes, and the surface divided among the tubes sets their length. The cooling water is 77 times the steam flow by mass.

> [!tip] Quick fact
> Two-pass condenser: total tubes = 2 × tubes per pass; the tube length comes from the total tube count.

## 5. Cooling towers

When a power plant cannot draw and discharge once-through cooling water from a river or sea, warm water from the condenser is pumped to the top of a **cooling tower**. Inside the tower, spray headers distribute the hot water over **fill** (corrugated PVC or treated-timber packing) that spreads the water into thin films and droplets to maximize air-water contact area, while **drift eliminators** above the sprays trap escaping water droplets so treatment chemicals are not blown across the plant yard. Cooled water drops into a concrete **basin** at the base for return to the condenser.

> [!info] Cooling tower
> A structure in which the warm circulating water from the condenser is cooled by direct contact with atmospheric air, so that it can be returned to the condenser. It is needed when the cooling water circuit is closed, because the water that has condensed the steam is hot and must be cooled before it is used again *(Agulan L2.0, slide 18)*.

A small fraction of the water evaporates, and the latent heat of that evaporation, about 2400 kJ/kg, is taken from the rest of the water; the air also carries off some sensible heat. Because the cooling is mostly evaporative, the water can be cooled below the dry-bulb temperature of the air, down toward its **wet-bulb** temperature, which is the lower limit *(Mallare Deck 2, slide 16)*.

![[9.2-15-cooling-water-circuit.webp|600]]
*Cooling water circuit: warm water from the condenser is sprayed over the packing, air flows up through it, the cooled water collects in the basin, and make-up water and blowdown keep the circuit in balance. Mallare Deck 2, slide 9.*

| Type | How the air moves | Notes |
|---|---|---|
| Natural draught (hyperbolic) | Chimney effect: the warm, moist air inside the tall shell is lighter than the outside air and rises, drawing fresh air in at the base | No fan power; very high capital cost; used at large power stations |
| Mechanical draught, forced | Fans at the base blow air into the tower | Fans handle cold, dry air; some warm air may recirculate into the inlet |
| Mechanical draught, induced | Fans at the top draw air through the tower | The usual mechanical type; the warm plume is discharged upward at high velocity |
| Counterflow / crossflow | Air flows up against the falling water, or horizontally across it | Counterflow is more effective per unit of fill |
| Dry (air-cooled) | Water in finned tubes, or the steam itself in an air-cooled condenser, cooled by air without evaporation | No water loss; limited by the dry-bulb temperature, so the condenser pressure is higher |

*(Mallare Deck 2, slide 16)*

![[9.5-08-natural-draft-cooling-tower.webp|450]]
*Natural-draught hyperbolic cooling tower. Mallare Deck 2, slide 16.*

![[9.5-09-mechanical-draft-cooling-tower.webp|400]]
*Mechanical (induced) draught cooling tower with fans at the top. Mallare Deck 2, slide 16.*

### 5.1 Performance of a cooling tower

Using the definitions introduced in [[Psychrometrics and Air Conditioning Processes]], a plant cooling tower is rated by its range, approach, effectiveness, and full air-water enthalpy balance:

> [!info] Range, approach and effectiveness
> **Range** is the drop in water temperature through the tower; **approach** is how far the cooled water stays above the wet-bulb temperature of the entering air; **effectiveness** is the actual cooling as a fraction of the greatest possible, which would bring the water to the wet-bulb temperature.
>
> Formula: $\text{Range} = t_{\text{hot}} - t_{\text{cold}}$; $\quad \text{Approach} = t_{\text{cold}} - t_{wb}$; $\quad \eta_{ct} = \dfrac{t_{\text{hot}} - t_{\text{cold}}}{t_{\text{hot}} - t_{wb}} = \dfrac{\text{Range}}{\text{Range} + \text{Approach}}$
>
> Units: °C; $\eta_{ct}$ dimensionless.
>
> Example: water cooled from 38 to 30 °C with a 22 °C wet bulb: range 8 °C, approach 8 °C, effectiveness 50 %.

> [!info] Cooling tower heat and mass balance
> For steady, adiabatic operation, the enthalpy gained by the air equals the enthalpy given up by the water, and the water evaporated equals the moisture picked up by the air.
>
> Formula: $\dot m_a(h_2 - h_1) = \dot m_{w,in}\,h_{w,in} - \dot m_{w,out}\,h_{w,out}$, with $\dot m_{w,out} = \dot m_{w,in} - \dot m_a(\omega_2 - \omega_1)$
>
> Moist-air properties, per kg of dry air: $\omega = \dfrac{0.622\,P_v}{P - P_v}$, $\ P_v = \phi\,P_{\text{sat}}(T)$; $\ h = 1.005\,T + \omega\,(2501 + 1.82\,T)$
>
> Units: $\dot m_a$ kg dry air/s; $h$ kJ/kg dry air (air) or kJ/kg (water, $h_f$ at the water temperature); $\omega$ kg water/kg dry air.
>
> Example: see Worked Example 3.

The water lost from the circuit, and replaced by **make-up**, has three parts:

$$\dot m_{\text{makeup}} = \dot m_{\text{evaporation}} + \dot m_{\text{drift}} + \dot m_{\text{blowdown}}$$

**Evaporation** is the moisture picked up by the air, roughly 1 % of the circulating flow for every 6 to 7 °C of range. **Drift** is water carried off as droplets, kept to a few hundredths of a percent by drift eliminators. **Blowdown** is water drained deliberately, because evaporation leaves the dissolved solids behind and they would otherwise concentrate until they scaled the condenser tubes. If the circulating water is held at $C$ times the dissolved-solids concentration of the make-up (the **cycles of concentration**), a salt balance gives $\dot m_{\text{blowdown}} = \dot m_{\text{evaporation}}/(C - 1)$ when drift is neglected.

The moist-air properties can be read from the psychrometric chart instead of computed:

![[9.5-10-psychrometric-chart-si.webp|800]]
*Psychrometric chart, SI units, 101.325 kPa: dry-bulb temperature (bottom), humidity ratio (right), wet-bulb (saturation) temperature and enthalpy at saturation (diagonal scales), relative humidity curves and specific volume lines.*

> [!example] Worked Example 3. Cooling tower heat and mass balance
> A cooling tower cools 100 kg/s of water from 38 °C to 30 °C. Atmospheric air enters at 101.325 kPa, 30 °C and 50 % relative humidity, and leaves saturated at 34 °C. Find the range, approach and effectiveness, the dry air flow and its volume at the inlet, and the water evaporated.
>
> **Inlet air**, 30 °C, $\phi_1 = 0.50$; $P_{\text{sat}}(30\ \text{°C}) = 4.2469\ \text{kPa}$ (Table A-4)
>
> $P_{v1} = (0.50)(4.2469) = 2.1235\ \text{kPa}$
>
> $\omega_1 = \dfrac{(0.622)(2.1235)}{101.325 - 2.1235} = 0.013314\ \text{kg/kg dry air}$
>
> $h_1 = (1.005)(30) + (0.013314)[2501 + (1.82)(30)] = 64.18\ \text{kJ/kg dry air}$
>
> Wet-bulb temperature (psychrometric chart, or by adiabatic saturation): $t_{wb} = 21.9\ \text{°C}$
>
> **Outlet air**, saturated at 34 °C (Table A-4):
>
> | $T$ (°C) | $P_{\text{sat}}$ (kPa) |
> |---|---|
> | 30 | 4.2469 |
> | **34** | **5.3527** |
> | 35 | 5.6291 |
>
> $f = \dfrac{34 - 30}{35 - 30} = 0.8$
>
> $\omega_2 = \dfrac{(0.622)(5.3527)}{101.325 - 5.3527} = 0.034691\ \text{kg/kg dry air}$
>
> $h_2 = (1.005)(34) + (0.034691)[2501 + (1.82)(34)] = 123.08\ \text{kJ/kg dry air}$
>
> **Water enthalpies** (Table A-4, saturated liquid): $h_{w,in}$ at 38 °C, between 35 °C (146.64) and 40 °C (167.53), $f = 0.6$: $h_{w,in} = 159.17\ \text{kJ/kg}$; $h_{w,out}$ at 30 °C $= 125.74\ \text{kJ/kg}$
>
> **Range, approach, effectiveness**
>
> $\text{Range} = 38 - 30 = 8\ \text{°C}$; $\quad \text{Approach} = 30 - 21.9 = 8.1\ \text{°C}$
>
> $\eta_{ct} = \dfrac{8}{8 + 8.1} = 0.497$
>
> **Dry air flow**, from the energy balance with $\dot m_{w,out} = \dot m_{w,in} - \dot m_a(\omega_2 - \omega_1)$:
>
> $\dot m_a\left[(h_2 - h_1) - (\omega_2 - \omega_1)h_{w,out}\right] = \dot m_{w,in}(h_{w,in} - h_{w,out})$
>
> $\dot m_a\left[(123.08 - 64.18) - (0.021377)(125.74)\right] = (100)(159.17 - 125.74)$
>
> $\dot m_a(56.21) = 3343$
>
> $\dot m_a = 59.48\ \text{kg dry air/s}$
>
> **Inlet volume flow**
>
> $v_1 = \dfrac{R_a T_1}{P - P_{v1}} = \dfrac{(0.287)(303.15)}{101.325 - 2.1235} = 0.8770\ \text{m}^3/\text{kg dry air}$
>
> $\dot V_1 = (59.48)(0.8770) = 52.2\ \text{m}^3/\text{s}$
>
> **Water evaporated**
>
> $\dot m_{\text{evap}} = \dot m_a(\omega_2 - \omega_1) = (59.48)(0.021377) = 1.27\ \text{kg/s}$
>
> > [!success] Answer
> > Range 8 °C; approach 8.1 °C; effectiveness 49.7 %; $\dot m_a = 59.48\ \text{kg/s}$ ($52.2\ \text{m}^3/\text{s}$ at inlet); evaporation $1.27\ \text{kg/s}$, 1.27 % of the circulating water.
>
> The evaporation of 1.27 kg/s carries off $1.27 \times 2420 \approx 3070\ \text{kW}$ of the 3343 kW removed from the water; evaporation, not the warming of the air, does most of the cooling.

> [!tip] Quick fact
> - Approach is to the **wet bulb**, the lower limit of evaporative cooling.
> - Make-up = evaporation + drift + blowdown; blowdown controls the dissolved solids.

## 6. The boiler feed pump

In a utility steam plant, the **boiler feed pump (BFP)** is a heavy forged-steel barrel pump bolted to a concrete pedestal on the lowest floor below the deaerator. Inside the thick outer barrel, 6 to 12 stainless-steel impellers and diffusers sit on a single high-speed shaft, driven by a large electric motor through a hydraulic coupling or by an auxiliary steam turbine. High-pressure feed pumps use a **double-case barrel casing** with a single bolted end cover rather than a horizontal split flange, because a split flange would weep under 15 to 25 MPa pressure and rapid thermal swings. A **hydraulic balancing drum or disc** cancels the huge axial thrust toward the suction, while a **minimum-flow recirculation line** protects the pump from flashing into steam when the boiler demand drops.

> [!info] Feedwater pump
> A device used to pump boiler feedwater *(Capote & Mandawe p. 458)*. Its function is to feed the water to be steamed into the boiler of the thermal power plant *(Agulan L2.2, slide 35)*: it raises the pressure of the feedwater and keeps a continuous supply to the boiler *(Agulan L2.0 PS, p. 12)*.

**Sources of feedwater** *(Agulan L2.0 PS, p. 12)*: (1) the condensate returned from the condenser; and (2) treated make-up water from the water-treatment plant to replace blowdown, leakage, and process steam losses.

**Working principle** *(Agulan L2.0 PS, p. 12)*. The feed pump is a centrifugal pump. As the shaft turns the impellers, the water is thrown radially outward and its velocity increases; the diffuser or volute around each impeller converts that velocity into pressure. Several impellers in series (a multistage pump) build up the full boiler pressure. In a plant with a deaerator the feed pump takes the water from the deaerator storage tank and delivers it through the high-pressure heaters to the boiler.[^bfp-hotwell]

![[9.5-11-boiler-feed-pump-cutaway.webp|500]]
*Multistage boiler feed pump, cut away: the rotor carries a row of impellers between the suction at one end and the discharge at the other, with an interstage tapping in between. Agulan L2.2, slide 35.*

![[9.5-12-feed-pump-external-parts.webp|550]]
*External parts of a feedwater pump installation: motor, hydraulic coupling, boiler feed pump (BFP), suction line, discharge line, balancing leak-off line and recirculation line. Agulan L2.2, slide 36.*

![[9.5-13-feed-pump-internal-parts.webp|600]]
*Internal parts of a barrel-type feedwater pump. Agulan L2.2, slide 37.*

| Part | Function |
|---|---|
| Casing (pump barrel) | The shell that surrounds, protects and supports the pump assembly and contains the pressure *(Agulan L2.0 PS, p. 13)* |
| Impellers | The rotating elements, keyed to the shaft, that give the water its velocity and pressure *(Agulan L2.0 PS, p. 13)* |
| Shaft | Transfers the mechanical energy from the motor or turbine to the impellers *(Agulan L2.0 PS, p. 13)* |
| Diffusers and ring sections | Convert the velocity leaving each impeller into pressure and guide the water to the next stage |
| Wear rings | Close-clearance rings that limit leakage from the discharge side of each impeller back to its suction |
| Hydraulic balancing device | A balance drum or disc that counteracts the axial thrust of the impellers, with a balancing leak-off line back to the suction |
| Shaft sealing, journal bearings, bearing housings | Seal the shaft where it leaves the casing, and support it |
| Suction and discharge branches, interstage tapping | Water inlet and outlet; the tapping supplies water at an intermediate pressure, for example for superheater or reheater spray |
| Coupling | Connects the pump shaft to the driver |

*(Agulan L2.2, slides 36 to 37)*

![[9.5-14-feed-pump-room.webp|450]]
*Boiler feed pumps installed in a plant pump room. Mallare Deck 2, slide 17.*

Two features of the feed pump follow from the water it handles (see [[Pumps#7. NPSH and cavitation|Pumps]] for the full NPSH derivation). The feedwater leaving the deaerator is saturated, so any pressure drop at the pump suction causes flashing and cavitation; the deaerator is therefore placed well above the pump so static elevation supplies the needed $\text{NPSH}_A$. Because the pressure rise is large, the feed pump is also the largest auxiliary load in a steam plant, so large units often drive it with an auxiliary steam turbine running on bled steam instead of an electric motor *(Mallare Deck 2, slide 17)*.

### 6.1 The feedwater loop

Tracing the pipe run from the condenser hot well to the boiler drum shows why two separate pumps and two pressure zones exist: low-pressure condensate heaters and the deaerator shell only need thin walls rated for a few hundred kilopascals, while every pipe, heater shell, and valve downstream of the boiler feed pump must withstand full boiler pressure plus line friction.

> [!info] Feedwater loop (water loop)
> The part of the cycle that converts the **condensate into hot boiler feed** at a pressure sufficiently above that of the boiler to cause the correct flow into the boiler, correct from the standpoint of the **feedwater demand under variable load** *(Capote & Mandawe Ch. 10)*.

![[9.5-16-feedwater-loop.webp|760]]
*The feedwater loop from the condenser to the boiler drum, with the make-up branch, and the steam return from the boiler through the turbine to the condenser (dashed). Redrawn after the diagram of Capote & Mandawe Ch. 10.[^fw-loop]*

**Sequence of the loop** *(Capote & Mandawe Ch. 10)*:

1. A **condensate pump** removes the condensate from the condenser hot well.
2. **Make-up** water passes through the **make-up treatment** plant to a **tank**, then joins the condensate ahead of the boiler feed pump to replace blowdown and steam losses.
3. The condensate is **heated** in low-level heat saving equipment and the **low-pressure extraction heater**, **pressurized** by the **boiler feed pump**, and **heated further** in the **high-pressure extraction heater** and high-level heat saving equipment so its temperature approaches and its pressure exceeds boiler conditions.
4. **Feedwater regulating and excess pressure valves** meter the flow into the boiler drum through the **economizer**.
5. Steam then expands at **diminishing pressure and enthalpy** from the boiler through the turbine back to the condenser.

**Heat saving equipment** recovers heat that would otherwise be lost and returns it to the feedwater. The feed pump divides the loop in two: on the low-pressure side, the low-level equipment and the low-pressure heater only withstand the condensate pump pressure; on the high-pressure side, the high-pressure heater, control valves and economizer are built for more than boiler pressure. In a plant with a deaerator, the deaerator (an open feedwater heater) sits at the feed pump suction ([[Steam Power Plant Layout, Circuits and Components]]).

> [!tip] Quick fact
> The **condensate extraction pump** lifts water from the condenser hot well to the deaerator; the **boiler feed pump** raises it from deaerator pressure above boiler drum pressure.

### 6.2 Performance of the feed pump

![[9.5-15-feed-pump-in-rankine-plant.webp|550]]
*The feedwater pump as a control volume: it takes the condensate at state 3 ($P_3 = P_2$) and delivers it at state 4 ($P_4 = P_1$) with the work input $\dot W_{\text{pump}}$. Agulan L2.2, slide 42.*

> [!info] Pump work and power input
> The work done on the water is its enthalpy rise; for a liquid, which is nearly incompressible, the isentropic value is the specific volume times the pressure rise. The power the pump takes is the work divided by the pump efficiency *(Capote & Mandawe p. 458; Mallare Deck 2.5, slide 56)*.
>
> Formula: $W_p = \dot m(h_2 - h_1) = \dot m\,v_1(P_2 - P_1)$; $\quad W_{p,\text{in}} = \dfrac{W_p}{e_p} = \dfrac{\dot m(h_2 - h_1)}{e_p}$
>
> Units: kW, with $\dot m$ in kg/s, $v_1$ in m³/kg (specific volume at the pump inlet) and $P$ in kPa.
>
> Example: the same power in hydraulic form is $\rho g Q H$, with $H$ the head in metres of the liquid pumped.

> [!example] Worked Example 4. Pump work with a line pressure loss (Sample Problem 15)
> A superheat Rankine cycle has turbine inlet conditions of 17.5 MPa and 530 °C and expands to 0.007 MPa. The turbine and pump efficiencies are 0.9 and 0.7, and the pressure losses between the pump and the turbine inlet are 1.5 MPa. What should the pump work be, in kJ/kg? *(Agulan L2.0 PS, p. 16; Mallare Deck 2.5, slides 57 to 59)*
>
> **Pump pressures.** The pump must deliver the turbine inlet pressure plus the losses in the feed line, boiler and superheater:
>
> $P_2 = 17.5 + 1.5 = 19.0\ \text{MPa} = 19{,}000\ \text{kPa}$; $\quad P_1 = 7\ \text{kPa}$
>
> **Specific volume at the pump inlet**, saturated liquid at 7 kPa (Table A-5):
>
> | $P$ (kPa) | $v_f$ (m³/kg) |
> |---|---|
> | 5.0 | 0.001005 |
> | **7.0** | **0.0010074** |
> | 7.5 | 0.001008 |
>
> $f = \dfrac{7.0 - 5.0}{7.5 - 5.0} = 0.8$
>
> **Isentropic and actual pump work**
>
> $w_{p,s} = v_1(P_2 - P_1) = (0.0010074)(19{,}000 - 7) = 19.13\ \text{kJ/kg}$
>
> $w_p = \dfrac{w_{p,s}}{e_p} = \dfrac{19.13}{0.70}$
>
> $w_p = 27.33\ \text{kJ/kg}$
>
> > [!success] Answer
> > $w_p = 27.33\ \text{kJ/kg}$ (isentropic work 19.13 kJ/kg).
>
> The turbine data are not needed. The problem calls the efficiencies "polytropic"; for a liquid pump the efficiency meant is the isentropic efficiency, ideal work over actual work. The efficiency divides the ideal work, because a real pump needs more work than an ideal one.

> [!example] Worked Example 5. Feed pump power of a 600 MW unit
> A 600 MW subcritical unit feeds 500 kg/s of water from a deaerator at 1 MPa (saturated liquid) to a pump discharge pressure of 19 MPa. The pump efficiency is 80 %. Find the pump power and compare it with the unit output.
>
> **Specific volume at the pump inlet**, saturated liquid at 1000 kPa (Table A-5): $v_f = 0.001127\ \text{m}^3/\text{kg}$
>
> $w_{p,s} = v_f(P_2 - P_1) = (0.001127)(19{,}000 - 1000) = 20.29\ \text{kJ/kg}$
>
> $W_{p,\text{in}} = \dfrac{\dot m\,w_{p,s}}{e_p} = \dfrac{(500)(20.29)}{0.80}$
>
> $W_{p,\text{in}} = 12{,}680\ \text{kW}$
>
> $\dfrac{W_{p,\text{in}}}{P_e} = \dfrac{12.68}{600} = 0.021$
>
> > [!success] Answer
> > $W_{p,\text{in}} = 12.7\ \text{MW}$, 2.1 % of the unit output.
>
> A small fraction of the turbine work, but in absolute terms the largest auxiliary load in the plant.

> [!tip] Quick fact
> - Pump work uses the specific volume at the pump inlet; the efficiency divides it.
> - The discharge pressure includes the pressure losses between the pump and the turbine.

## 7. Self-checks

> [!question]- 1. Why is the air drawn off from the coolest part of a surface condenser?
> > [!success]- Answer
> > The total pressure is nearly uniform through the condenser, $P_c = P_s + P_a$. Where the mixture is coolest, the steam partial pressure $P_s = P_{\text{sat}}(T)$ is lowest, so the air partial pressure, and the ratio of air to steam, is highest there. Drawing the air off at that point removes the most air with the least steam, which reduces the load on the ejector.

> [!question]- 2. A condenser shows a vacuum of 710 mmHg with the barometer at 755 mmHg, and the condensate is at 35 °C. Find the vacuum efficiency and the partial pressure of the air.
> > [!success]- Answer
> > $P_{\text{sat}}(35\ \text{°C}) = 5.6291\ \text{kPa} = 42.22\ \text{mmHg}$. Ideal vacuum $= 755 - 42.22 = 712.78\ \text{mmHg}$; $e_v = 710/712.78 = 99.61\ \%$. Condenser pressure $= 755 - 710 = 45\ \text{mmHg} = 6.00\ \text{kPa}$, so $P_a = 6.00 - 5.63 = 0.37\ \text{kPa}$.

> [!question]- 3. Why must a barometric (high-level) jet condenser stand more than about 10.3 m above its hot well?
> > [!success]- Answer
> > The tail pipe drains the mixture of condensate and cooling water from a vacuum into a hot well open to the atmosphere. The water column in the pipe must balance the difference between the atmospheric pressure and the condenser pressure; with a perfect vacuum that needs $101.325/(1000 \times 0.00981) = 10.33\ \text{m}$ of water. With the pipe shorter than that, water would rise into the condenser and flood it.

> [!question]- 4. A cooling tower's approach is 4 °C in the dry season and 4 °C in the wet season, but the condenser pressure is higher in the wet season. Why?
> > [!success]- Answer
> > The approach is measured from the wet-bulb temperature, and the wet bulb is higher in humid weather. The cold water leaving the tower is 4 °C above a higher wet bulb, so the water reaching the condenser is warmer, the condensing temperature rises, and so does the saturation pressure in the condenser.

> [!question]- 5. The tower of Worked Example 3 is run at 4 cycles of concentration, with drift neglected. Find the blowdown and the make-up.
> > [!success]- Answer
> > $\dot m_{\text{blowdown}} = \dot m_{\text{evap}}/(C - 1) = 1.2715/3 = 0.424\ \text{kg/s}$; $\dot m_{\text{makeup}} = 1.2715 + 0.424 = 1.695\ \text{kg/s}$, about 1.7 % of the circulating water.

> [!question]- 6. In Worked Example 4, why is the pump sized for 19 MPa and not for the 17.5 MPa at the turbine inlet?
> > [!success]- Answer
> > The water must reach the turbine at 17.5 MPa after flowing through the feed line, the heaters, the economizer, the boiler tubes and the superheater, each of which takes part of the pressure. The pump discharge pressure is the turbine inlet pressure plus all those losses; a pump sized for 17.5 MPa could not deliver the rated steam flow.

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Vacuum efficiency and Dalton's law**
- **Spot it:** "condenser vacuum", "barometric reading", "condensate temperature", "vacuum efficiency", or "partial pressure of air".
- **3-Minute Steps:** 1) Convert barometer and vacuum to the same unit ($760\ \text{mmHg} = 101.325\ \text{kPa}$). 2) Compute $P_{\text{total}} = P_{\text{bar}} - \text{vacuum}$. 3) Look up $P_{\text{sat}}$ at the condensate or steam temperature. 4) $e_v = \text{vacuum}/(P_{\text{bar}} - P_{\text{sat}})$ and $P_a = P_{\text{total}} - P_{\text{sat}}$.
- **Traps & conventions:** Do not invert $e_v$; it must stay below 100 %. Subtract vacuum from barometer before looking up steam tables.
- **Sanity check:** $e_v$ is typically 85 to 99 %, and $P_a > 0$.

**Pattern 2. Condenser heat balance, LMTD and tube sizing**
- **Spot it:** "cooling water flow", "gpm", "surface area", "two-pass condenser", "number of tubes", or "tube length".
- **3-Minute Steps:** 1) Find $\dot Q = \dot m_s(h_s - h_f)$ using actual exhaust $h_s$. 2) Solve $\dot m_w = \dot Q / [c_{pw}(t_2 - t_1)]$. 3) Compute $\theta_1 = T_{\text{sat}} - t_1$, $\theta_2 = T_{\text{sat}} - t_2$, $\text{LMTD}$, and $A = \dot Q/(U\cdot\text{LMTD})$. 4) Find $n_{\text{per pass}} = \dot V_w/(a_t V_w)$ using $d_i$, multiply by passes for $N$, then $L = A/(N\pi d_o)$ using $d_o$.
- **Traps & conventions:** Flow area uses $d_i$; heat-transfer surface uses $d_o$; total tubes $N$ equals passes times $n_{\text{per pass}}$.
- **Sanity check:** Cooling water flow is roughly 40 to 80 times the steam mass flow.

**Pattern 3. Cooling tower range, approach and make-up**
- **Spot it:** "cooling tower", "wet-bulb", "range", "approach", "cycles of concentration", or "make-up water".
- **3-Minute Steps:** 1) $\text{Range} = t_{\text{hot}} - t_{\text{cold}}$; $\text{Approach} = t_{\text{cold}} - t_{wb}$; $\eta_{ct} = \text{Range}/(\text{Range} + \text{Approach})$. 2) For air flow, equate $\dot m_a[(h_2 - h_1) - (\omega_2 - \omega_1)h_{w,out}] = \dot m_{w,in}(h_{w,in} - h_{w,out})$. 3) Evaporation is $\dot m_a(\omega_2 - \omega_1)$, and blowdown is $\dot m_{\text{evap}}/(C - 1)$.
- **Traps & conventions:** Approach is measured to $t_{wb}$, never dry bulb.
- **Sanity check:** Evaporation is roughly 1 % of circulating water per 6 to 7 °C of range.

**Pattern 4. Boiler feed pump work and power input**
- **Spot it:** "boiler feed pump", "specific volume", "discharge pressure", "pressure loss", or "pump efficiency".
- **3-Minute Steps:** 1) Add any boiler/line pressure losses to turbine inlet pressure to get $P_2$. 2) Look up $v_f$ at pump inlet temperature or pressure. 3) Compute $w_{p,s} = v_f(P_2 - P_1)$ in kJ/kg (with $P$ in kPa). 4) Divide by $e_p$ for actual work $w_p$, and multiply by $\dot m$ for $W_{p,\text{in}}$.
- **Traps & conventions:** Efficiency divides ideal pump work because shaft input is larger than hydraulic work.
- **Sanity check:** Feed pump power is usually 1 to 3 % of gross unit electrical output.

## Appendix A. Formula sheet

| Quantity | Formula | Units |
|---|---|---|
| Dalton's law in the condenser | $P_c = P_s + P_a$, $P_s = P_{\text{sat}}(T)$ | kPa |
| Absolute pressure from vacuum | $P_{\text{abs}} = P_{\text{barometer}} - \text{vacuum}$ | same unit |
| Corrected vacuum (760 mmHg ref.) | $V_{\text{corr}} = 760 - (P_{\text{barometer}} - V_{\text{actual}})$ | mmHg |
| Vacuum efficiency | $e_v = \dfrac{P_{\text{atm}} - P_{\text{total}}}{P_{\text{atm}} - P_{\text{sat}}}$ | dimensionless |
| Condenser heat balance | $\dot m_w c_{pw}(t_2 - t_1) = \dot m_s(h_s - h_f)\,E_h$ | kW |
| Condenser efficiency | $\eta_c = \dfrac{t_2 - t_1}{T_{\text{sat}} - t_1} = 1 - \dfrac{\theta_2}{\theta_1}$ | dimensionless |
| Terminal temperature difference | $\theta_2 = T_{\text{sat}} - t_2$ | °C |
| LMTD | $\dfrac{\theta_1 - \theta_2}{\ln(\theta_1/\theta_2)}$, $\theta_1 = T_{\text{sat}} - t_1$, $\theta_2 = T_{\text{sat}} - t_2$ | °C |
| Heat transfer surface | $A = \dfrac{\dot Q}{U\cdot\text{LMTD}}$ | m² |
| Tubes per pass | $n = \dfrac{\dot V_w}{\tfrac{\pi}{4}d_i^2 V_w}$; total $N = (\text{passes})\,n$ | |
| Tube length | $L = \dfrac{A}{N\pi d_o}$ | m |
| Barometric leg | $h = \dfrac{P_{\text{atm}} - P_c}{\rho g}$ | m |
| Cooling tower range, approach | $t_{\text{hot}} - t_{\text{cold}}$; $t_{\text{cold}} - t_{wb}$ | °C |
| Cooling tower effectiveness | $\dfrac{\text{Range}}{\text{Range} + \text{Approach}}$ | dimensionless |
| Humidity ratio | $\omega = \dfrac{0.622 P_v}{P - P_v}$ | kg/kg dry air |
| Moist air enthalpy | $h = 1.005T + \omega(2501 + 1.82T)$ | kJ/kg dry air |
| Tower energy balance | $\dot m_a(h_2 - h_1) = \dot m_{w,in}h_{w,in} - \dot m_{w,out}h_{w,out}$ | kW |
| Evaporation | $\dot m_a(\omega_2 - \omega_1)$ | kg/s |
| Make-up | evaporation + drift + blowdown; blowdown $= E/(C - 1)$ | kg/s |
| Pump work | $W_p = \dot m(h_2 - h_1) = \dot m v_1(P_2 - P_1)$ | kW |
| Pump power input | $W_{p,\text{in}} = W_p/e_p$ | kW |

Constants: $760\ \text{mmHg} = 29.92\ \text{inHg} = 101.325\ \text{kPa}$; $c_{pw} = 4.187\ \text{kJ/kg·K} = 1.0\ \text{Btu/lb·°F}$; $1\ \text{kWh} = 3412.14\ \text{Btu}$; water 8.33 lb/gal, 62.3 lb/ft³.

**From the course formula sheet** (folded in 2026-11-25)

| Quantity | Formula | Units |
|---|---|---|
| Clean overall coefficient | $\dfrac{1}{U_{\text{clean}}} = \dfrac{1}{h_i} + \dfrac{x_{\text{wall}}}{k_{\text{wall}}} + \dfrac{1}{h_o}$ | W/m²·K |
| Fouling allowance given as a fraction | $U_{\text{eff}} = U_{\text{clean}}(1 - \text{fouling fraction})$ | W/m²·K |
| Tube inside diameter | $\text{ID} = \text{OD} - 2t_{\text{wall}}$; flow area of one tube $a_t = \tfrac{\pi}{4}\text{ID}^2$ | m, m² |
| Tubes per pass from the water velocity | $N = \dot V_w/(a_t\,v_{\text{water}})$; total tubes $= N\times$ passes; tube length uses the OD, $L = A/(N\pi\,\text{OD})$ | |

## Appendix B. Board traps

1. **Vacuum efficiency is actual vacuum over ideal vacuum,** which stays below 1; a result above 100 % means the ratio was inverted.
2. **Vacuum is not absolute pressure.** Subtract the vacuum from the barometer reading before using a steam table.
3. **The saturation pressure belongs to the condensate (steam) temperature;** the difference between it and the total pressure is the air.
4. **Surface condenser versus jet condenser:** surface condensers preserve pure condensate and accept impure cooling water, while jet condensers mix the streams and need less cooling water.
5. **Barometric condenser:** about 10.3 m tail pipe, no extraction pump.
6. **Condenser heat balance uses $h_s - h_f$ of the steam,** where $h_s$ is the actual exhaust enthalpy rather than the isentropic one.
7. **LMTD for a condenser** uses the constant saturation temperature on the steam side.
8. **Two-pass condenser:** total tubes = 2 × tubes per pass; tube length comes from the total tube count.
9. **Cooling tower approach is to the wet bulb,** the lower limit of evaporative cooling.
10. **Make-up = evaporation + drift + blowdown;** blowdown controls dissolved solids.
11. **Pump work uses the specific volume at the pump inlet,** and the efficiency divides it.
12. **Feed pump discharge pressure** includes the pressure losses between the pump and the turbine.
13. **Condensate extraction pump** (hot well to deaerator) versus **boiler feed pump** (deaerator to boiler).

## Appendix C. Source index

**Agulan, Lesson 2.2 Steam Prime Mover, Steam Condenser & Feedwater Pump (slides 26 to 37 and 40 to 43)**

| Slides | Content | Placed in |
|---|---|---|
| 26 | Elements of condensing plant (figure) | §1 |
| 27 to 28 | Steam condenser; functions | §1 |
| 29 to 30 | Surface condensers | §2.1 |
| 31 | Advantages and disadvantages of surface condensers | §2.1 |
| 32 to 33 | Contact (jet) condensers | §2.2 |
| 34 | Advantages and disadvantages of jet condensers | §2.2 |
| 35 | Feedwater pump | §6 |
| 36 to 37 | External and internal parts of the feedwater pump | §6 |
| 40 | Performance of steam condenser (figure) | §4.1 |
| 41 | Sample problems (title) | Not used; the problems are those of the L2.0 PS handout |
| 42 | Performance of feedwater pump (figure) | §6.2 |
| 43 | Sample problems (title) | Not used |

Slides 1 to 25, 38 and 39 are in [[Steam Prime Movers (Nozzles, Turbines and Engines)]]; slide 44 is the closing slide.

**Agulan, Lesson 2.0 Steam Power Plant (slides 16 to 19)**: condenser and cooling tower functions: §1, §5 (also [[Steam Power Plant Layout, Circuits and Components]]).

**Agulan, Lesson 2.0 Problem Solving handout**

| Pages | Content | Placed in |
|---|---|---|
| 11 | Steam condensers; functions; surface condensers, advantages and disadvantages | §1, §2.1 |
| 12 | Contact condensers, advantages and disadvantages; boiler feed pump; sources; working principle | §2.2, §6; footnote bfp-hotwell |
| 13 | Major parts of the boiler feed pump | §6 |
| 16, problems 13 to 15 | Vacuum efficiency; condenser design; pump work | Worked Examples 1, 2, 4; footnote ps14-props |

**Capote & Mandawe, Chapter 8 (pp. 457 to 458)**

| Pages | Content | Placed in |
|---|---|---|
| 457 | Steam condenser; surface and contact condensers; heat balance; vacuum efficiency | §1, §2, §3, §4.1; footnote vac-eff |
| 458 | Feedwater pump: pump work and power input; Willans law | §6.2; Willans law in [[Steam Prime Movers (Nozzles, Turbines and Engines)]] |

**Capote & Mandawe, Chapter 10 Feed Water Loop (first page)**

| Page | Content | Placed in |
|---|---|---|
| Ch. 10, first page | Function of the water loop; diagram of the loop from condenser to boiler; sequence of condensate removal, make-up, feedwater heating, pressurization and flow regulation | §6.1 (figure 9.5-16); footnote fw-loop |

**Mallare, 02.5 Steam Power Plant Cont. v1.1 (slides 44 to 59)**

| Slides | Content | Placed in |
|---|---|---|
| 44 | Section divider | Not used |
| 45 | Condensers: functions and classification | §1, §2 |
| 46 | Condenser heat balance; vacuum efficiency | §3, §4.1; footnote vac-eff |
| 47 to 49 | Condenser problem 1 | Worked Example 1 |
| 50 to 54 | Condenser problem 2 | Worked Example 2 |
| 55 | Section divider | Not used |
| 56 | Feedwater pump formulas | §6.2 |
| 57 to 59 | Feed pump problem | Worked Example 4 |

**PIPE Reviewer, Day 7 (pp. 16 to 24)**

| Pages | Content | Placed in |
|---|---|---|
| 16 to 19 | Steam condenser definitions; direct-contact and surface condenser arrangements | §1, §2 |
| 20 to 21 | Corrected vacuum; vacuum efficiency; condenser efficiency | §3, §4.1 |
| 22 | Steam condenser trial problem | Worked Example 6 |
| 23 to 24 | Boiler feed pump function and Rankine pump work problem | §6, §6.2 |

[^vac-eff]: Capote & Mandawe (p. 457) and Mallare Deck 2.5 (slide 46) print the vacuum efficiency as $(P_{\text{atm}} - P_{\text{sat}})/(P_{\text{atm}} - P_{\text{total}})$, with numerator and denominator interchanged. Since the total pressure in the condenser is never below the saturation pressure, that ratio is always 1 or more. The deck's own worked example (slides 48 to 49) divides the actual vacuum by the ideal vacuum, as in the formula given here.

[^ps14-props]: The source solution takes $h_1 = 1349.9$ Btu/lb at 650 psia and 700 °F and obtains 15,533 gpm, 11,048 ft², 4264 tubes and 13.20 ft. The steam tables (IAPWS-IF97) give 1347.9 Btu/lb at that state; the answers change by less than 0.3 %.

[^bfp-hotwell]: The handout describes the boiler feed pump as discharging "the condensate boiler feed water from hot well to the boiler drum." That is the arrangement of small plants with a single feed pump. In plants with a deaerator, the condensate extraction pump lifts the water from the hot well to the deaerator, and the boiler feed pump takes it from the deaerator storage tank to the boiler ([[Steam Power Plant Layout, Circuits and Components]]).

[^fw-loop]: In the diagram of Capote & Mandawe Ch. 10, the equipment between the condensate pump and the low-pressure extraction heater is labeled "high level heat saving equipment," the same label as the equipment after the high-pressure heater. Equipment on the condensate side, ahead of the low-pressure heater, works at the lowest temperature level of the loop, and the label is taken here as a misprint for **low-level** heat saving equipment. The text's sentence "put under pressure by a boiler feed pump, then further heated condition then is one having a temperature approaching..." has lost words; it is read as "then further heated. Its condition then is one having a temperature approaching, and a pressure exceeding, that of the boiler water."
