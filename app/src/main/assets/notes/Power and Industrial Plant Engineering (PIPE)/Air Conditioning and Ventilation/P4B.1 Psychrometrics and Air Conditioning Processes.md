---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Air-conditioning and Ventilation Systems
topic: Psychrometrics
subtopic:
  - Psychrometric properties
  - Psychrometric processes
  - "Chart & calculations"
concepts:
  - moist air, humidity ratio, relative humidity, dew point, enthalpy
  - psychrometric chart and the eight basic processes
  - sensible heat, latent heat and sensible heat factor
  - adiabatic mixing of air streams
  - room load with outside (ventilation) air
  - cooling and dehumidifying coil, bypass factor, ADP
  - cooling tower range, approach, efficiency, make-up water
  - dryers, moisture balance and air required
sources:
  - "ALCO (Philippine ME board problem-and-solution book), Air-conditioning, problems No. 1 to 36, printed pp. 422-443 (PDF pp. 215-225)"
  - "Capote and Mandawe, Industrial Plant Engineering reviewer, Ch. 6 Air Conditioning, pp. VI-1 to VI-17 (PDF pp. 149-157)"
status: unread
board-subject: PIPE
tags:
  - air-conditioning-and-ventilation
  - reading-pack
  - psychrometrics
  - cooling-tower
semester: 4th Year - 1st Semester
---
# Psychrometrics and Air Conditioning Processes

> [!abstract] Overview
> - **Section 1** defines moist air and its properties and solves the humidity-ratio items (Example 1).
> - **Section 2** reads the psychrometric chart and names the eight basic processes.
> - **Section 3** separates sensible and latent load and defines the sensible heat factor (Example 2).
> - **Section 4** covers adiabatic mixing and the room with outside air (Examples 3 and 4).
> - **Section 5** treats the cooling and dehumidifying coil, bypass factor and ADP.
> - **Section 6** covers the cooling tower: range, approach, efficiency, heat and make-up balance (Examples 5 to 7).
> - **Section 7** covers dryers and moisture balances (Example 8).

**Sources.** The ALCO book is a board problem-and-solution book with no teaching text, so the teaching spine here is Capote and Mandawe, *Industrial Plant Engineering*, Chapter 6, cited *(Capote Ch. 6, p. VI-n)*, plus well-established textbook results marked *(standard textbook result)*. ALCO problems are cited *(ALCO, Air Conditioning No. n, p. nnn)* with the book's printed page. Every worked number was independently recomputed; saturation pressures come from the IAPWS-IF97 saturation line instead of a chart fit.

**How to read this pack.** Nearly every board item in this lesson is one of five balances: **mass of dry air**, **mass of water**, **energy** ($h$ in kJ/kg dry air), **sensible heat** ($m c_p \Delta t$) and, for towers, **water heat equals air heat**. Learn the five balances in Sections 3, 4 and 6 and the rest is reading the question.

**Assumed background.** Ideal-gas mixtures and steam tables from [[P1.0 Course Overview|Thermodynamics 1]], and the vapor-compression cycle from [[P3D.1 Vapor Compression Refrigeration]] (see [[P4B.0 Course Overview]]). The question-bank note is [[Psychrometrics]].

## 1. Moist air and its properties

**Moist air** is a binary mixture of dry air and water vapor *(Capote Ch. 6, p. VI-1)*. Dry air is the non-condensing part (mostly nitrogen and oxygen); the vapor can exist saturated or superheated. **Saturated air** is air in which any drop in temperature condenses vapor; **unsaturated air** holds superheated vapor.

> [!info] Properties of moist air
> Dalton's law: $P_t = P_a + P_v$ *(Capote Ch. 6, p. VI-2)*.
>
> | Property | Definition | Formula |
> |---|---|---|
> | Humidity ratio $w$ | kg vapor per kg dry air | $w = 0.622\dfrac{P_v}{P_t - P_v}$ *(Capote p. VI-2)* |
> | Relative humidity | $P_v$ over saturation pressure at the **dry-bulb** temperature | $\mathrm{RH} = P_v/P_{sat}$ *(Capote p. VI-2)* |
> | Dew point $t_{dp}$ | temperature where $P_{sat} = P_v$ | read $P_v$, find $t_{sat}$ |
> | Specific volume $v$ | m³ per kg **dry air** | $v = R_aT/P_a = R_aT/(P_t - P_v)$, $R_a = 0.287$ kJ/kg-K *(Capote p. VI-3)* |
> | Density | reciprocal of $v$ | $\rho = 1/v$ |
> | Enthalpy $h$ | per kg dry air | $h = c_pt + wh_g$ *(Capote p. VI-3)* |
> | Degree of saturation | $w/w_{sat}$ at the same $t$ | $\mu = w/w_{sat}$ |
>
> The factor 0.622 is the molecular mass ratio of water to air, 18/29 *(standard textbook result)*.

> [!tip] Quick fact
> Wet-bulb depression is $t_{db} - t_{wb}$. At saturation the dry-bulb, wet-bulb and dew-point temperatures are equal *(standard textbook result)*.

> [!info] Enthalpy convention
> The board solutions write $h = 1.0\,t + w\,h_g$ with $c_p = 1.0$ kJ/kg-K and $h_g$ the saturated-vapor enthalpy at the dry-bulb temperature *(ALCO No. 34, p. 442; No. 35, p. 443)*. The ASHRAE form is $h = 1.006\,t + w(2501 + 1.86\,t)$ *(standard textbook result)*. The two differ by about 0.3% at normal room conditions, well inside answer-choice spacing.

> [!example] Worked Example 1. Humidity ratio, vapor pressure and enthalpy (ALCO Nos. 31, 32, 33, 34)
> **(a) ALCO No. 31, p. 440.** At 30 °C air has 70% RH. Find $w$ at a barometric pressure of 100 kPa ($P_{sat} = 4.246$ kPa).
>
> $P_v = 0.70(4.246) = 2.972$ kPa, so $w = 0.622\dfrac{2.972}{100 - 2.972} = 0.0191$ kg/kg.
>
> **(b) ALCO No. 32, p. 441.** $w = 0.045$ at 101 kPa. Find $P_v$.
>
> $P_v = \dfrac{P\,w}{0.622 + w} = \dfrac{101(0.045)}{0.667} = 6.81$ kPa.
>
> **(c) ALCO No. 33, p. 442.** Air at 36 °C and 101.2 kPa has a density of 1.08 kg/m³ (taken as the dry-air density). Find $w$.
>
> $P_a = \rho R_aT = 1.08(0.287)(309) = 95.78$ kPa, so $P_v = 101.2 - 95.78 = 5.42$ kPa and $w = 0.622\dfrac{5.42}{101.2 - 5.42} = 0.0352$ kg/kg.
>
> **(d) ALCO No. 34, p. 442.** At 60% RH and 35 °C, $P = 102$ kPa, $P_{sat} = 5.628$ kPa, $h_g = 2565.3$ kJ/kg. Find $h$.
>
> $P_v = 3.377$ kPa, $w = 0.622\dfrac{3.377}{102 - 3.377} = 0.0213$, $h = 35 + 0.0213(2565.3) = 89.63$ kJ/kg.
>
> > [!success] Answer
> > (a) 0.0191 kg/kg (printed choice 0.019). (b) 6.81 kPa. (c) 0.0352 kg/kg. (d) 89.6 kJ/kg dry air.
>
> > [!warning] Book difference
> > ALCO No. 31 prints $w = 0.01879$. Its solution uses 101.325 kPa and $P_{sat} = 4.29722$ kPa, not the 100 kPa and 4.246 kPa given in the statement. The correct value is 0.0191; both round to the printed choice 0.019. The same calculation with the exact IAPWS $P_{sat}$ (4.2467 kPa) gives 0.01906. ALCO No. 32 prints 6.82 because it rounds $0.622/0.045 = 13.82$; the unrounded value is 6.814 (choice 6.81).

## 2. The psychrometric chart and the eight basic processes

The **psychrometric chart** plots humidity ratio (vertical) against dry-bulb temperature (horizontal), with curves of constant relative humidity, wet bulb, enthalpy and specific volume. The top-left boundary is the saturation line *(Capote Ch. 6, p. VI-4)*.

![[ac-01-psychro-processes.png|560]]
*Fig. 1. The eight basic processes from a start state O, drawn on a simplified chart built from exact saturation data. Process numbers follow Capote p. VI-4.*

> [!info] Eight basic processes
> *(Capote Ch. 6, p. VI-4)*
>
> | Process | Direction on the chart | What stays constant |
> |---|---|---|
> | Sensible heating | right | $w$ (and dew point) |
> | Sensible cooling | left | $w$, until the saturation line is met |
> | Humidifying | up | $t_{db}$ (approximately) |
> | Dehumidifying | down | $t_{db}$ (approximately) |
> | Heating and humidifying | up and right | |
> | Cooling and dehumidifying | down and left | |
> | Cooling and humidifying | up and left | evaporative cooling is near constant wet bulb |
> | Heating and dehumidifying | down and right | chemical dehumidifier |

> [!tip] Quick fact
> In sensible heating or sensible cooling the **humidity ratio does not change**, so the dew point does not change. Relative humidity falls when air is heated and rises when it is cooled *(standard textbook result)*.

**Cooling by an air conditioner** removes heat and moisture from the air. With states 1 (in) and 2 (out) and mass flow $m$ of dry air *(Capote Ch. 6, p. VI-5)*:

$$\text{Refrigerating capacity} = m(h_1 - h_2) \qquad \text{moisture removed} = m(w_1 - w_2) \qquad \dot V = m\,v_1$$

The board unit is the **ton of refrigeration**, 1 TR = 3.516 kW (12,000 Btu/h, with 1 Btu = 1.055 kJ). Every ALCO ton answer uses this.

## 3. Sensible and latent load, and the sensible heat factor

*(Capote Ch. 6, pp. VI-10 to VI-11)*. Air is supplied at state 1, picks up the room load and leaves at the room state 2. With supply mass flow $m_s$:

$$Q_s = m_sc_p(t_2 - t_1) \qquad Q_L = m_s(w_2 - w_1)h_v \qquad Q_T = Q_s + Q_L = m_s(h_2 - h_1)$$

Capote takes $c_p = 1.0062$ kJ/kg-K and an average $h_v = 2442$ kJ/kg for the latent term. The **sensible heat factor** (SHF, also sensible heat ratio, SHR) is

$$\mathrm{SHF} = \frac{Q_s}{Q_s + Q_L}$$

> [!tip] Quick fact
> A high SHF (near 1) means a dry cooling job, such as an office. A low SHF means a large latent share, such as a theater or kitchen. A room whose SHF is fixed has a **room ratio line** on the chart; the supply state must lie on it *(standard textbook result)*.

> [!example] Worked Example 2. Sensible load and SHF (ALCO Nos. 24, 7, 8)
> **(a) ALCO No. 24, p. 435.** A room is held at 25 °C db and 50% RH. 5 m³/s of supply air at 15 °C db, 80% RH is delivered at 100 kPa. Find the sensible heat absorbed.
>
> $m = \dfrac{PV}{R_aT} = \dfrac{100(5)}{0.287(288)} = 6.049$ kg/s, $Q_s = 6.049(1.005)(25 - 15) = 60.8$ kW.
>
> **(b) ALCO No. 7, p. 424.** Sensible load 120 kW, latent load 47 kW: SHF $= \dfrac{120}{120 + 47} = 0.7186$ (71.86%).
>
> **(c) ALCO No. 8, p. 425.** Theater total load 150 kW, latent 60 kW, supply 9 kg/s at 15 °C. Find the room temperature.
>
> $Q_s = 150 - 60 = 90$ kW and $90 = 9(1)(t_2 - 15)$ gives $t_2 = 25$ °C.
>
> > [!success] Answer
> > (a) 60.8 kW. (b) 71.86%. (c) 25 °C.
>
> > [!warning] Book difference
> > ALCO No. 24 uses $c_p = 1.003$ and prints 60.80 kW. With 1.003 the product is 60.67 kW; 60.80 is what $c_p = 1.005$ gives. The choice (60.8) is the same. The item also gives the supply at 80% RH, which the sensible calculation does not need.

## 4. Adiabatic mixing and the room with outside air

An **air mixing plenum** blends recirculated and outside air *(Capote Ch. 6, p. VI-5)*. Four balances apply, and the first three are exact:

$$m_1 + m_2 = m_3 \qquad m_1h_1 + m_2h_2 = m_3h_3 \qquad m_1w_1 + m_2w_2 = m_3w_3$$

and, as a close approximation with constant $c_p$, $m_1t_1 + m_2t_2 = m_3t_3$ (the dry-bulb temperature balance).

![[ac-03-adiabatic-mixing.png|600]]
*Fig. 2. Mixing plenum and the mixing point on the chart: a straight line from state 1 to state 2, divided in the inverse ratio of the masses.*

> [!tip] Quick fact
> The mixed state sits **closer to the stream with more mass**. A chart straight line is exact for mixing by $h$ and $w$; the dry-bulb temperature is a mass-weighted average only to a good approximation *(standard textbook result)*.

> [!example] Worked Example 3. Mixing recirculated and outside air (ALCO Nos. 1, 5, 6)
> **(a) ALCO No. 1, p. 422.** 100 kg/min of outside air at 32 °C db mixes with 200 kg/min of recirculated air at 22 °C db. Find the mixture dry-bulb temperature.
>
> $t_m = \dfrac{100(32) + 200(22)}{300} = 25.33$ °C.
>
> **(b) ALCO No. 5, p. 424.** Recirculated air 8 kg/s at 53 kJ/kg and outside air 2 kg/s at 90 kJ/kg enter the conditioner. Supply enthalpy to the space is 42 kJ/kg. Find the conditioner capacity.
>
> $h_{mix} = \dfrac{2(90) + 8(53)}{10} = 60.4$ kJ/kg and capacity $= 10(60.4 - 42) = 184$ kW.
>
> **(c) ALCO No. 6, p. 424.** Outside air is 25% of the recirculated air by mass, and the supply is 15 kg/s. Find the outside air.
>
> $m_o + 4m_o = 15$, so $m_o = 3$ kg/s.
>
> > [!success] Answer
> > (a) 25.33 °C. (b) 184 kW. (c) 3 kg/s.

![[ac-05-room-outside-air.png|560]]
*Fig. 3. Layout of ALCO No. 22: room air is split, 80% returns and 20% is replaced by outside air before the coil.*

> [!info] Air-conditioning load with outside air
> *(Capote Ch. 6, pp. VI-10 to VI-11)*
> - Recirculated air $m_r = m_s - m_o$.
> - If recirculated and outside air are **mixed before the conditioner**: $h_4 = \dfrac{m_oh_3 + m_rh_2}{m_s}$ and conditioner capacity $= m_s(h_4 - h_1)$.
> - If they enter the conditioner **separately**: capacity $= m_r(h_2 - h_1) + m_o(h_3 - h_1)$.
> - **Ventilation load** $Q_v = m_o(h_3 - h_1)$, the part of the load that fresh air alone adds.

> [!example] Worked Example 4. Assembly hall with 20% outside air (ALCO No. 22, p. 434)
> A hall is held at 26 °C db and 50% RH. The unit delivers air at 15 °C db. Sensible load is 150 kW and latent load is 51.3 kW. 20% by weight of the extracted air is made up of outside air at 34 °C db, 60% RH; 80% is extracted from the room. Find the refrigeration capacity in tons and the ventilation load in kW. From the chart: room $h_2 = 53$ kJ/kg, outside $h_3 = 86.5$ kJ/kg.
>
> **1. Supply mass flow from the sensible load**
>
> $150 = m_s(1.0)(26 - 15)$, so $m_s = 13.636$ kg/s.
>
> **2. Supply enthalpy from the total load**
>
> $150 + 51.3 = 13.636(53 - h_1)$, so $h_1 = 38.24$ kJ/kg.
>
> **3. Mixed air entering the coil**
>
> $m_o = 0.20(13.636) = 2.727$ kg/s, $m_r = 10.909$ kg/s. $h_4 = \dfrac{2.727(86.5) + 10.909(53)}{13.636} = 59.7$ kJ/kg.
>
> **4. Capacity and ventilation load**
>
> $Q = 13.636(59.7 - 38.24) = 292.6$ kW $= 292.6/3.516 = 83.2$ TR. $Q_v = 2.727(86.5 - 38.24) = 131.6$ kW.
>
> > [!success] Answer
> > Capacity 83.2 TR; ventilation load 131.6 kW (choices A: 83.22 and 132).
>
> > [!warning] Convention check
> > The chart enthalpies are the book's readings. Recomputed exactly at 101.325 kPa, the 26 °C, 50% room state is 52.9 kJ/kg and the 34 °C, 60% outside state is 86.1 kJ/kg, which gives about 83.0 TR. The answer choice 83.22 uses the chart readings; the exact route stays inside 0.3%.

*Also in ALCO.* No. 21 (p. 433) is the same layout with 25% outside air at 35 °C db, 60% RH and loads of 110 kW and 37.5 kW: $m_s = 10$ kg/s, mixed $h = 60.5$, supply $h = 38.25$, capacity 63.28 TR (checked, choice C).

## 5. Cooling and dehumidifying coil: bypass factor and ADP

*(standard textbook result; ALCO has no coil bypass item, the bank asks it as a short formula.)* Real coil surface is only partly touched by the air. The coil is idealized as a surface at one temperature, the **apparatus dew point (ADP)**, and a fraction of the air **bypasses** the coil untouched.

![[ac-02-coil-bypass.png|620]]
*Fig. 4. The process line from the on-coil state 1 passes through the off-coil state 2 and ends at the ADP on the saturation line.*

$$\mathrm{BF} = \frac{t_2 - t_{ADP}}{t_1 - t_{ADP}} \qquad \text{contact factor} = 1 - \mathrm{BF}$$

where $t_1$ is the on-coil and $t_2$ the off-coil dry-bulb temperature. The question bank words $t_{ADP}$ as the **mean temperature of the coil**, so for those items $\mathrm{BF} = \dfrac{t_m - t_{out}}{t_m - t_{in}}$ and the three temperatures may be in °F or °C because only differences enter.

> [!info] Rows of coil
> Each row of identical coil bypasses the same fraction, so $\mathrm{BF}_n = (\mathrm{BF}_1)^n$. A lower BF means a better coil and needs a deeper coil or more rows. Large commercial units run a BF of about 10%; residential units are about 35% *(bank items)*.

> [!tip] Quick fact
> Bank check: coil in 60 °F, out 80 °F, mean 130 °F gives $\mathrm{BF} = (130 - 80)/(130 - 60) = 0.714$ (bank answer 0.71). If one row bypasses one third of the air, four rows give $(1/3)^4 = 0.012$, about 0.01.

Coil load follows from the enthalpy drop, $Q = m(h_1 - h_2)$, with the sensible part $m c_p(t_1 - t_2)$ and the rest latent *(standard textbook result)*.

## 6. Cooling tower

A **cooling tower** cools condenser or engine jacket water by evaporating a little of it into air *(Capote Ch. 6, p. VI-6)*. It is the usual heat sink in power and refrigeration plants.

![[ac-04-cooling-tower.png|600]]
*Fig. 5. Cooling tower flows and the temperature scale for range and approach (Capote Ch. 6, pp. VI-6 to VI-7, redrawn).*

> [!info] Range, approach and efficiency
> *(Capote Ch. 6, pp. VI-6 to VI-7)*; $t_3$ = hot water in, $t_4$ = cold water out, $t_{wb1}$ = wet bulb of the entering air.
> - **Range** $= t_3 - t_4$.
> - **Approach** $= t_4 - t_{wb1}$ (never zero in practice).
> - **Efficiency** $e = \dfrac{t_3 - t_4}{t_3 - t_{wb1}} = \dfrac{\text{range}}{\text{range} + \text{approach}}$.

> [!info] Balances
> *(Capote Ch. 6, p. VI-7)*
> - **Make-up water** $m_5 = m_3 - m_4 = m_1(w_2 - w_1)$ (the water evaporated into the air).
> - **Heat balance:** heat gained by air equals heat lost by water, $m_1(h_2 - h_1) = m_3c_p(t_3 - t_4)$, with $c_p = 4.187$ kJ/kg-K for water.
> - Using $m_3 \approx m_4$ for the heat balance neglects the small make-up flow; the full energy balance is $m_1h_1 + m_3h_3 + m_5h_5 = m_1h_2 + m_4h_4$.

> [!example] Worked Example 5. Range, approach and efficiency (ALCO Nos. 9, 10, 11, 12)
> **(a) ALCO No. 9, p. 425.** Efficiency 65%, water enters at 55 °C, wet bulb 27 °C. Find the water leaving.
>
> $0.65 = \dfrac{55 - t_4}{55 - 27}$, so $t_4 = 55 - 0.65(28) = 36.8$ °C.
>
> **(b) ALCO No. 10, p. 426.** The difference between the entering water temperature and the wet bulb is 25 °C, efficiency 65%, water leaving is 10 kg/s. Find the heat carried by the air.
>
> Range $= 0.65(25) = 16.25$ °C, so $Q = 10(4.187)(16.25) = 680.4$ kW.
>
> **(c) ALCO No. 11, p. 426.** Approach 10 °C, efficiency 60%, water leaves at 37 °C. Find the water entering.
>
> $t_{wb} = 37 - 10 = 27$ °C and $0.60 = \dfrac{t_3 - 37}{t_3 - 27}$, so $t_3 = \dfrac{37 - 0.6(27)}{0.4} = 52$ °C.
>
> **(d) ALCO No. 12, p. 427.** Jacket-water loss is 30% of 2500 kW fuel heat, range 15 °C. Find the water flow.
>
> $0.30(2500) = 750 = m(4.187)(15)$, so $m = 11.94$ kg/s.
>
> > [!success] Answer
> > (a) 36.8 °C. (b) 680.4 kW (choice 680). (c) 52 °C. (d) 11.94 kg/s (choice 12).

> [!example] Worked Example 6. Tower sized from the chart wet bulb (ALCO Nos. 16 and 19)
> **(a) ALCO No. 16, p. 429 (ME Board April 1986).** Water at 55 °C is cooled in a tower of 65% efficiency. Surrounding air is 32 °C db, 70% RH. The condenser rejects 2,300,000 kJ/h. Find the pump capacity in L/s.
>
> The chart gives $t_{wb} = 27.35$ °C. $0.65 = \dfrac{55 - t_4}{55 - 27.35}$ gives $t_4 = 37.03$ °C. Heat balance: $m(4.187)(55 - 37.03) = 2{,}300{,}000/3600$ gives $m = 8.49$ kg/s. Specific volume of water at 37.03 °C is 1.0067 L/kg, so the pump moves $8.49(1.0067) = 8.547$ L/s.
>
> **(b) ALCO No. 19, p. 431 (ME Board April 1987).** A four-stroke diesel with 800 kW generator output (generator efficiency 97%) loses 34% of its fuel heat as brake power and 30% as jacket cooling. The tower has efficiency 60% at an approach of 10 °C, and the air is 70% RH, 32 °C db. Find the cooling water in L/h.
>
> The chart gives $t_{wb} = 27.5$ °C, so $t_4 = 37.5$ °C and $0.60 = \dfrac{t_3 - 37.5}{t_3 - 27.5}$ gives $t_3 = 52.5$ °C. Brake power $= 800/0.97 = 824.74$ kW, fuel heat $= 824.74/0.34 = 2425.7$ kW, cooling loss $= 0.30(2425.7) = 727.7$ kW. $m = 727.7/[4.187(52.5 - 37.5)] = 11.587$ kg/s $= 41{,}713$ kg/h, or 41,713 L/h at 1 L/kg.
>
> > [!success] Answer
> > (a) 8.55 L/s (choice A). (b) 41,713 L/h (choice A).
>
> > [!warning] Chart convention
> > The same state, 32 °C and 70% RH, is read as 27.35 °C in No. 16 and 27.5 °C in No. 19. The exact wet bulb (ASHRAE adiabatic-saturation relation, IAPWS saturation pressure) is **27.32 °C**. Answer choices are spaced widely enough that both readings land on the printed choice; do not worry about the third digit. In No. 19 the approach, not the wet bulb, sets $t_4$, so the flow does not change with the wet bulb at all.

> [!example] Worked Example 7. Make-up water from the air heat balance (ALCO No. 20, p. 432, ME Board Oct. 1991)
> 250,000 kg/h of water at 35 °C is cooled to 17.5 °C. The air enters at 15 °C, 30% RH and leaves at 30 °C, 85% RH, all at atmospheric pressure. Find the percent of the water flow that is make-up.
>
> **1. Chart states**
>
> State 1: $h_1 = 23.0$ kJ/kg, $w_1 = 0.0032$. State 2: $h_2 = 89.0$ kJ/kg, $w_2 = 0.0232$.
>
> **2. Air flow from the heat balance**
>
> $250{,}000(4.187)(35 - 17.5) = m_a(89.0 - 23.0)$, so $m_a = 277{,}746$ kg/h.
>
> **3. Make-up is the water carried away by the air**
>
> $m_w = m_a(w_2 - w_1) = 277{,}746(0.0232 - 0.0032) = 5555$ kg/h, which is $5555/250{,}000 = 2.22\%$.
>
> > [!success] Answer
> > 2.22% (choice D).
>
> > [!warning] Chart convention
> > Recomputing the two air states exactly at 101.325 kPa gives $h_1 = 23.07$, $w_1 = 0.00316$, $h_2 = 88.93$, $w_2 = 0.02298$ and a make-up of 5513 kg/h, 2.21%. The printed choice is 2.22%. The difference comes from reading $w$ to four decimals on a chart.

*Also in ALCO.* No. 17 (p. 430) is the same tower with the water side in gpm and air in cfm: 50 gpm at 115 °F, air 6000 cfm at 60 °F and 55% RH leaving at 90 °F saturated. Evaporation is $(6000/13.24)(0.0312 - 0.0061) = 11.37$ lb/min, so water leaving is $50 - 11.37(0.01618)(7.48) = 48.62$ gpm (choice B). No. 18 gives the water exit temperature, 76.61 °F (choice C), by equating water and air heat. No. 3 (p. 423): air $\Delta h = 35$ Btu/lb at 453.17 lb/min against 50 gpm at 115 °F gives 76.97 °F (choice D).

## 7. Dryers and moisture balances

A **dryer** removes a small amount of water from a solid *(Capote Ch. 6, p. VI-8)*. Types are rotary (copra, sand, wood chips), tower (palay, wheat, grain), hearth (copra, coal), centrifugal (salt, sugar), tray (grain, leaves) and infrared (painted articles).

> [!info] Moisture words for solids
> *(Capote Ch. 6, p. VI-9)*
> - **Bone-dry weight** is the constant weight reached after complete drying.
> - **Regain** $= \dfrac{\text{weight of moisture}}{\text{bone-dry weight}}$ (dry basis, can exceed 100%).
> - **Moisture content** $= \dfrac{\text{weight of moisture}}{\text{gross weight}}$ (wet basis, below 100%).
> - Gross weight = bone-dry weight + moisture.

> [!info] Dryer balances
> *(Capote Ch. 6, p. VI-10)* Fresh air $m_a$ goes through a heater, then the drying chamber; wet feed $m_4$ enters, dried product $m_5$ leaves.
> - **Solid balance:** bone-dry weight in the feed equals bone-dry weight in the product.
> - **Moisture removed** $= m_4 - m_5 = m_a(w_3 - w_2)$, where $w_2$ is the heated-air state and $w_3$ the exhaust.
> - **Heater** $Q = m_a(h_2 - h_1)$, and dryer efficiency $=$ heat absorbed by the material over heat supplied.

> [!example] Worked Example 8. Water removed and air required (ALCO Nos. 25, 26, 27)
> **(a) ALCO No. 25, p. 436.** Copra enters a dryer with 60% water and 40% solids and leaves with 5% water. Find the water removed per pound of **original** product.
>
> Per 1 lb of wet feed the solid is 0.40 lb. In the product $0.95\,x = 0.40$, so $x = 0.421$ lb. Water removed $= 1 - 0.421 = 0.579$ lb.
>
> **(b) ALCO No. 26, p. 436.** Same copra, water removed per pound of **final** product: $0.579/0.421 = 1.375$ lb.
>
> **(c) ALCO No. 27, p. 437 (ME Board April 1983).** 1 metric ton/h of product enters with 3 kg moisture per kg dry solid and leaves at 0.10 kg per kg. Air enters at $w = 0.016$ and leaves saturated at 60 °C and 101.325 kPa. Find the forced-draft fan capacity in m³/min.
>
> Dry solid $= 1000/(1 + 3) = 250$ kg/h. Moisture removed $= (3 - 0.1)(250) = 725$ kg/h. Exhaust: $P_{sat}(60\,\mathrm{°C}) = 19.94$ kPa, $w_3 = 0.622\dfrac{19.94}{101.325 - 19.94} = 0.152$. Air $m_a = \dfrac{725}{0.152 - 0.016} = 5331$ kg/h. Inlet volume: $P_v = 2.54$ kPa at $w = 0.016$, $v = \dfrac{0.287(333.15)}{101.325 - 2.54} = 0.968$ m³/kg. Fan $= \dfrac{5331}{60}(0.968) = 86$ m³/min.
>
> > [!success] Answer
> > (a) 0.579 lb (choice D). (b) 1.375 lb (choice A). (c) 86 m³/min (choice D).
>
> > [!warning] Convention check
> > Two readings of "water removed" are asked of the same copra problem. In (a) the base is the **wet feed**, in (b) the **dried product**. Using the unrounded exhaust $w_3 = 0.1525$ gives 5313 kg/h and 85.7 m³/min; the choice is 86 either way.

*Not used.* ALCO Nos. 28, 29 and 30 (pp. 438 to 440, dryers with a chart-read exhaust state) depend on chart readings the book itself uses loosely: No. 28 needs $w = 0.029$ at 310 K and 70% RH, while the exact value is 0.0280, which moves the answer out of its choices. ALCO No. 36 (p. 443) is cut off in the printed copy before its solution.

## 8. Self-checks

> [!question]- 1. Why does relative humidity change in sensible cooling when the humidity ratio does not?
> > [!success]- Answer
> > $P_v$ is fixed by $w$ but $P_{sat}$ falls as the dry-bulb temperature falls, so $P_v/P_{sat}$ rises. At the dew point it reaches 100%.

> [!question]- 2. In a mixing plenum, which balances are exact and which is approximate?
> > [!success]- Answer
> > Mass, energy ($h$) and moisture ($w$) are exact. The dry-bulb temperature average is approximate because $c_p$ of the humid mixture varies with $w$.

> [!question]- 3. A room has sensible load 80 kW and latent load 20 kW. What is the SHF, and what does it fix?
> > [!success]- Answer
> > $80/100 = 0.80$. It fixes the slope of the room ratio line, hence the supply state needed for that room.

> [!question]- 4. Why can a cooling tower cool water below the dry-bulb temperature of the air, but never below the wet bulb?
> > [!success]- Answer
> > Evaporation cools the water toward the air's wet bulb. The approach (cold water minus entering wet bulb) is always positive, so efficiency stays below 100%.

> [!question]- 5. A tower has range 12 °C and approach 6 °C. What is its efficiency?
> > [!success]- Answer
> > $12/(12 + 6) = 0.667$, 66.7%.

> [!question]- 6. Which air property is used for the make-up water, and why is it small?
> > [!success]- Answer
> > The humidity ratio rise of the air, $m_a(w_2 - w_1)$. It is only a few percent of the water flow (2.22% in ALCO No. 20).

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Humid-air property items**
- **Spot it:** "humidity ratio", "relative humidity", "dew point", "partial pressure", "enthalpy of the air-vapor mixture".
- **3-Minute Steps:** 1) Get $P_{sat}$ at the dry bulb. 2) $P_v = \mathrm{RH}\,P_{sat}$. 3) $w = 0.622P_v/(P - P_v)$. 4) $h = t + wh_g$ (board) or $1.006t + w(2501 + 1.86t)$.
- **Traps & conventions:** use the **barometric pressure the item gives** (100, 101, 101.2 or 101.325 kPa); the dew point uses $P_v$, not $P_{sat}$.
- **Sanity check:** $w$ at room conditions is 0.005 to 0.025 kg/kg.

**Pattern 2. Sensible load, SHF and room temperature**
- **Spot it:** "sensible heat factor", "supply air at", "maintained at".
- **3-Minute Steps:** 1) $Q_s = Q_T - Q_L$. 2) $Q_s = m_sc_p(t_2 - t_1)$. 3) $\mathrm{SHF} = Q_s/Q_T$.
- **Traps & conventions:** $c_p = 1.0$ (board) against 1.005 or 1.006; for $m$ from a volume flow use $m = PV/R_aT$ with $R_a = 0.287$.
- **Sanity check:** SHF is between 0 and 1; supply is cooler than the room.

**Pattern 3. Mixing and room with outside air**
- **Spot it:** "recirculated", "outside air", "ventilating air x% by weight".
- **3-Minute Steps:** 1) $m_s$ from the sensible load. 2) $h_1$ from $Q_T = m_s(h_2 - h_1)$. 3) $h_4 = (m_oh_3 + m_rh_2)/m_s$. 4) Capacity $= m_s(h_4 - h_1)$; ventilation load $= m_o(h_3 - h_1)$.
- **Traps & conventions:** "20% of the extracted air" and "25% of the recirculated air" are different bases ($m_o = 0.20m_s$ against $m_o = 0.25m_r$).
- **Sanity check:** mixed enthalpy lies between the two stream enthalpies, nearer the larger stream.

**Pattern 4. Coil bypass factor**
- **Spot it:** "bypass factor", "mean temperature of coil".
- **3-Minute Steps:** $\mathrm{BF} = (t_m - t_{out})/(t_m - t_{in})$; $n$ rows give $\mathrm{BF}^n$.
- **Traps & conventions:** the "mean coil temperature" is the ADP; a heater coil works the same way.
- **Sanity check:** BF is between 0 and 1, and falls with more rows.

**Pattern 5. Cooling tower**
- **Spot it:** "range", "approach", "efficiency", "make-up water".
- **3-Minute Steps:** 1) Wet bulb from the chart or from approach. 2) $e = (t_3 - t_4)/(t_3 - t_{wb})$. 3) Heat $= m_wc_p(t_3 - t_4)$. 4) Air flow from $m_a(h_2 - h_1)$ equal to the water heat; make-up $= m_a(w_2 - w_1)$.
- **Traps & conventions:** the board "efficiency" is the standard tower effectiveness (range over range plus approach); the approach is to the **entering-air wet bulb**; water $c_p = 4.187$.
- **Sanity check:** make-up is 1% to 3% of the water flow; $t_4 > t_{wb}$.

**Pattern 6. Dryer**
- **Spot it:** "moisture content", "dried product", "air required", "fan capacity".
- **3-Minute Steps:** 1) Solid balance fixes the feed. 2) Moisture removed. 3) $m_a = \text{moisture}/(w_3 - w_2)$. 4) Fan volume $= m_av$.
- **Traps & conventions:** **wet basis** (moisture over gross) against **dry basis** (moisture per kg dry solid); "per lb of original" against "per lb of final".
- **Sanity check:** exhaust $w$ is larger than inlet $w$.

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Dalton's law | $P_t = P_a + P_v$ |
| Humidity ratio | $w = 0.622\,P_v/(P_t - P_v)$ |
| Relative humidity | $\mathrm{RH} = P_v/P_{sat}$ at the dry bulb |
| Degree of saturation | $\mu = w/w_{sat}$ |
| Specific volume | $v = R_aT/(P_t - P_v)$, $R_a = 0.287$ kJ/kg-K |
| Enthalpy | $h = 1.0t + wh_g$ (board) or $1.006t + w(2501 + 1.86t)$ |
| Cooling capacity | $Q = m(h_1 - h_2)$, moisture removed $m(w_1 - w_2)$ |
| Sensible load | $Q_s = m_sc_p(t_2 - t_1)$ |
| Latent load | $Q_L = m_s(w_2 - w_1)h_v$, $h_v \approx 2442$ kJ/kg |
| SHF | $Q_s/(Q_s + Q_L)$ |
| Mixing | $m_1h_1 + m_2h_2 = m_3h_3$, same for $w$ |
| Coil with outside air | $Q = m_s(h_4 - h_1)$, $Q_v = m_o(h_3 - h_1)$ |
| Bypass factor | $(t_2 - t_{ADP})/(t_1 - t_{ADP})$; $n$ rows: $\mathrm{BF}^n$ |
| Tower efficiency | $(t_3 - t_4)/(t_3 - t_{wb1})$ |
| Tower heat and make-up | $m_a(h_2 - h_1) = m_wc_p(t_3 - t_4)$; $m_5 = m_a(w_2 - w_1)$ |
| Dryer | moisture $= m_a(w_3 - w_2)$; solid in feed = solid in product |
| Units | 1 TR = 3.516 kW; 1 Btu = 1.055 kJ; 1 gpm = 62.4/7.481 lb/min of water |

## Appendix B. Board traps

1. **Psychrometric chart readings** at 101.325 kPa differ in the third digit from Cengel/ASHRAE tables; the answer choices are spaced to absorb it. Keep a chart reading to the digits the item supplies.
2. **Same state, two wet bulbs:** 32 °C and 70% RH is 27.35 °C in ALCO No. 16 and 27.5 °C in No. 19; exact is 27.32 °C.
3. **Air $c_p$:** the book uses 1.0; Capote uses 1.0062; ASHRAE 1.006. For $c_p$ the printed answer may use 1.005 (No. 24, 60.8 kW).
4. **Ton of refrigeration** is 3.516 kW (12,000 Btu/h with 1 Btu = 1.055 kJ). Do not use 3.5.
5. **Tower "efficiency"** means range over (range plus approach); it is a temperature ratio.
6. **Approach** is measured to the **entering-air wet bulb**; the dry bulb never enters it.
7. **Capote p. VI-6 typo:** the approach line labels $t_4$ as "cool water entering"; it is the water **leaving** the tower, $t_4 = t_{wb1} + $ approach.
8. **Dryer basis:** moisture content is wet basis (over gross); regain and "kg per kg dry solid" are dry basis. Per pound of original and per pound of final differ by a factor of $1/0.421$ in the copra item.
9. **Humidity items use the item's pressure**, which may be 100, 101, 101.2 or 101.325 kPa. ALCO No. 31 mixed two of them.
10. **Bank card to double check:** the bypass item "BF 0.8 for one row, 8 rows" lists 0.80; the standard result is $0.8^8 = 0.168$.

## Appendix C. Source index

ALCO (Philippine ME board problem-and-solution book). The PDF page holds two printed pages, so PDF p. 215 is printed pp. 422 and 423.

| Printed pages | PDF | ALCO items | Pack section |
|---|---|---|---|
| 422-424 | 215-216 | Air Conditioning Nos. 1 to 6 | 4 (Nos. 1, 5, 6 in Ex. 3); 6 (No. 3 in text); Nos. 2 and 4 checked, not worked |
| 424-427 | 216-217 | Nos. 7 to 12 | 3 (7, 8 in Ex. 2); 6 (9 to 12 in Ex. 5) |
| 427-429 | 217-218 | Nos. 13 to 16 | 6 (16 in Ex. 6); 13 to 15 checked, not worked |
| 430-432 | 219-220 | Nos. 17 to 20 | 6 (17, 18 text; 19 in Ex. 6; 20 in Ex. 7) |
| 433-435 | 221-222 | Nos. 21 to 24 | 4 (22 in Ex. 4, 21 text); 3 (24 in Ex. 2); 23 not worked |
| 436-440 | 223-224 | Nos. 25 to 30 | 7 (25 to 27 in Ex. 8); 28 to 30 not used |
| 440-443 | 224-225 | Nos. 31 to 36 | 1 (31 to 34 in Ex. 1); 35 checked; 36 cut off |

Capote and Mandawe, *Industrial Plant Engineering*, Chapter 6. PDF pages are two printed pages each.

| Printed pages | PDF | Content | Pack section |
|---|---|---|---|
| VI-1 to VI-3 | 149-150 | definitions, properties of air | 1 |
| VI-4 to VI-5 | 151 | psychrometric chart, eight processes, mixing, air conditioner | 2, 4 |
| VI-6 to VI-7 | 152 | cooling tower | 6 |
| VI-8 to VI-10 | 153-154 | dryers, hygroscopic materials, dryer layout | 7 |
| VI-10 to VI-11 | 154 | air-conditioning calculations, SHF, ventilation load | 3, 4 |
| VI-16 to VI-17 | 157 | sample problems 8 to 10 (RH, density, SHR) | 1, 3 |
