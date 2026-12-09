---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Fluid Machineries
topic: "Fans & blowers"
subtopic:
  - Fans, blowers and exhausters
  - Types of fans
  - Fan heads, capacity and power
  - Fan laws
  - Draft fans
concepts:
  - Fan, blower, exhauster, compressor
  - Propeller, tubeaxial, vaneaxial and centrifugal fans
  - Forward-curved, backward-curved and radial blades
  - Static, velocity and total head
  - Capacity, air power, brake power
  - Mechanical and static efficiency
  - Fan laws (speed, size, density)
  - Bernoulli's equation for a fan
  - Forced and induced draft fans
sources:
  - "Capote & Mandawe, Industrial Plant Engineering Reviewer, Ch. 4 Fans and Blowers: pp. IV-1 to IV-3"
  - "Agulan, Lesson 2.3 Draft System (28 slides): slides 14-20, 24-25"
  - "ALCO, PIPE ALCO Book, Fans & Blowers Nos. 1 to 15 (PDF pp. 156 to 160, printed pp. 304 to 313)"
status: unread
board-subject: PIPE
tags:
  - Fans-and-blowers
semester: 3rd Year - 2nd Semester
needs:
  - "[[Turbomachinery Fundamentals]]"
  - "[[Pipe Flow, Losses and Networks]]"
---

# Fans and Blowers

> [!abstract] Overview
> - **Fan, blower, exhauster:** the definitions by pressure and by where the system resistance lies.
> - **Types of fans:** the axial family (propeller, tubeaxial, vaneaxial) and the centrifugal fan with its three blade forms.
> - **Performance:** static, velocity and total head in metres of air; capacity; air power and brake power; mechanical and static efficiency.
> - **The fan laws:** speed, size and density variations, and how to combine them.
> - **Bernoulli's equation applied to a fan,** with suction and discharge readings.
> - **Fans in the draft system:** forced, induced and combined draft.

**Sources.** Capote & Mandawe, *Industrial Plant Engineering Reviewer*, Chapter 4 *Fans and Blowers*, pp. IV-1 to IV-3 (cited as Capote & Mandawe IPE); Engr. Anthony Vic C. Agulan, *Lesson 2.3 Draft System* (NEUST ME 414), slides 14 to 20 and 24 to 25. The draft calculations that use these fans, and the handout's forced draft fan problem, are in [[Draft Systems and Chimneys]].

**How to read this pack.** A fan problem usually starts with a water manometer reading and ends with a kilowatt figure; everything between is a conversion through the right density. Read Sections 1 to 3 first, then work the examples of Sections 3 to 5 with a pen before reading their solutions.

**Assumed background.** Bernoulli's equation in head form; ideal-gas density $\rho = P/(RT)$; gauge and absolute pressure; the pump affinity laws, of which the fan laws are the gas counterpart.

---

## 1. Fans, blowers and exhausters

> [!info] Fan
> A machine used to apply power to a gas to increase its energy content, thereby causing it to flow *(Capote & Mandawe IPE p. IV-1)*. It adds energy to the gas to raise its pressure, and is used where the pressure rise is low, from a few millimetres of water to about 50 mmHg (6.7 kPa), and the volume comparatively large. Fans run at relatively low speed, with casing and impeller usually of sheet metal; the rotor receives energy from the rotating shaft and transmits it to the air *(Agulan L2.3, slide 14)*.

![[6.2-01-fan-airflow.png|450]]
*Centrifugal fan: air enters axially at the eye of the wheel and is discharged radially into the scroll casing. Agulan L2.3, slide 14.*

> [!info] Blower
> A fan used to force air under pressure: the resistance to flow is imposed mainly on the **discharge** side *(Capote & Mandawe IPE p. IV-1)*. In the lesson's usage, a machine that compresses air or gas by centrifugal force to a final pressure not exceeding 241 kPa gage; blowers are usually not water cooled, and their impellers, often gear-driven, turn as fast as 15,000 rpm. They are also used to produce suction for industrial vacuum systems *(Agulan L2.3, slide 15)*.

> [!info] Exhauster
> A fan used to withdraw air under suction: the resistance to flow is imposed mainly on the **inlet** side *(Capote & Mandawe IPE p. IV-1)*.

![[6.2-02-centrifugal-blower.png|450]]
*Centrifugal blower, cut away to show the forward-curved wheel inside the scroll. Agulan L2.3, slide 15.*

The blower-exhauster distinction is about which side of the machine the system resistance lies on, not about construction. A blower pushes against a duct system downstream, with its inlet near atmospheric pressure; an exhauster pulls against a system upstream, and its inlet is below atmospheric. An induced draft fan is an exhauster; a forced draft fan is a blower.

> [!note] Fans, blowers and compressors by pressure ratio
> The ASME classification uses the ratio of discharge to suction pressure: **fans** up to 1.11, **blowers** from 1.11 to 1.20, and **compressors** above 1.20. Up to about 1.1 the density of the gas changes little across the machine, and the fan relations below, which treat the gas as incompressible, are accurate.

**Common uses of fans** *(Agulan L2.3, slide 16)*: ventilation; air conditioning; forced and induced draft for boilers; dust collection; drying and cooling of materials; cooling towers; heating; mine and tunnel ventilation; pneumatic conveying and other industrial process work.

---

## 2. Types of fans

**By direction of flow** *(Agulan L2.3, slide 17)*:

1. **Centrifugal (radial flow).** Air enters parallel to the axis, turns through 90°, and is discharged radially through the blades. The blade force is tangential, making the air spin with the blades, and the pressure rise comes mainly from this centrifugal action.
2. **Axial flow.** Air flows through the impeller parallel to the axis and at a constant distance from it; the pressure rise comes from the direct action of the blades.

**The four types defined by Capote & Mandawe** *(IPE p. IV-1)*:

| Type | Construction | Housing | Guide vanes | Flow |
|---|---|---|---|---|
| Propeller fan | Propeller or disk-type wheel within a mounting ring or plate, with its drive supports (belt or direct) | Ring or plate | None | Axial |
| Tubeaxial fan | Propeller or disk-type wheel within a cylinder, with its drive supports | Cylinder | None | Axial |
| Vaneaxial fan | Disk-type wheel within a cylinder, with a set of air guide vanes before or after the wheel, and its drive supports | Cylinder | Present | Axial |
| Centrifugal fan | Fan rotor or wheel within a scroll-type housing, with its drive supports | Scroll | None (the scroll recovers the velocity) | Radial |

![[6.2-08-axial-fan-types.png|650]]
*Propeller, tubeaxial and vaneaxial fans, front and side views. Agulan L2.3, slide 19.*

The axial types form a ladder. A propeller fan in a plate cannot recover the swirl its blades give the air, so it moves large volumes at very low pressure. Enclosing the wheel in a cylinder (tubeaxial) confines the flow and raises the pressure. Adding guide vanes (vaneaxial) removes the swirl and converts its kinetic energy into static pressure, so the vaneaxial fan develops the highest pressure of the three. The centrifugal fan recovers velocity in its scroll and is the usual choice where the duct resistance is high.

![[6.2-06-tubeaxial-fan.png|300]]
*Tubeaxial fan: the wheel runs inside a cylinder, driven by a motor mounted on top. Agulan L2.3, slide 19.*

![[6.2-07-axial-flow-fan.jpg|320]]
*Axial flow fan in its cylindrical casing. Agulan L2.3, slide 19.*

![[6.2-03-centrifugal-fan-parts.png|300]]
*Centrifugal fan: gas enters the fan wheel, and the housing collects it and delivers it to the outlet. Agulan L2.3, slide 18.*

![[6.2-04-belt-driven-centrifugal-fan.jpg|400]]
*Belt-driven centrifugal fan with a double-inlet wheel. Agulan L2.3, slide 18.*

**Centrifugal blade forms** *(Agulan L2.3, slides 17 to 18)*:

![[6.2-05-centrifugal-blade-types.png|450]]
*(a) Forward-curved, (b) backward-curved and (c) radial blades. Agulan L2.3, slide 18.*

| Blade form | Characteristics | Typical use |
|---|---|---|
| Forward-curved | Many shallow blades curving in the direction of rotation; high flow at low speed; lower efficiency; power keeps rising with flow, so the motor can be overloaded | Ventilation and air conditioning |
| Backward-curved (and airfoil) | Blades curving against the rotation; highest efficiency; power reaches a maximum and then falls with flow (non-overloading) | Forced draft fans on clean air |
| Radial (straight) | Blades radial; rugged and self-cleaning; moderate efficiency | Induced draft fans on dusty gas, material handling |

**Typical fan installations** *(Agulan L2.3, slide 20)*: (1) fan with both suction and discharge ducts; (2) fan with a discharge duct only; (3) fan with a suction duct only. The arrangement decides where the static pressure is measured and whether the inlet velocity can be taken as zero.

![[6.2-09-fan-with-ducts.png|450]]
*Supply fan between a return (suction) duct at section 1 and a supply (discharge) duct at sections 2 and 3; the fan does work $W_{1-2}$ on the air. Agulan L2.3, slide 20.*

---

## 3. Heads, capacity and power

Fan performance is a statement of volume, total pressure, static pressure, speed, power input, and mechanical and static efficiency, at standard air density *(Capote & Mandawe IPE p. IV-1)*. Capote & Mandawe state the heads in **metres of air**.

> [!info] Static head
> The height of air column equivalent to the static pressure read at the gauge point *(Capote & Mandawe IPE pp. 197 to 198)*.
>
> Formula: $h_s = \dfrac{\gamma_w h_w}{\gamma_a}$
>
> where $h_w$ is the manometer reading in **metres** of water; $\gamma_w = 9.81\ \text{kN/m}^3$ (1000 kg/m³); $\gamma_a$ is that of air, 1.2 kg/m³ for standard air at 101.325 kPa and 21.2 °C.[^gamma-units]
>
> Units: m of air.
>
> Example: for standard air $\gamma_w/\gamma_a = 1000/1.2 = 833.3$, so 1 mm of water is 0.8333 m of air.

> [!info] Velocity head and total head
> The velocity head is the head needed to produce the flow of the air; the total head is the sum of the static and velocity heads *(Capote & Mandawe IPE p. 198)*.
>
> Formula: $h_v = \dfrac{V_o^2}{2g}$; $\quad h = h_s + h_v$
>
> where $V_o$ is the outlet velocity and $g = 9.81\ \text{m/s}^2$.
>
> Units: m of air.

The standard air of 1.2 kg/m³ at 21.2 °C is chosen so that $\rho = P/(RT) = 101.325/[(0.287)(294.35)] = 1.1994$ rounds to 1.2. For any other gas or state, find $\rho = P/(RT)$ first; the factor 833.3 belongs to standard air only.

> [!info] Capacity, air power and brake power
> Capacity is the volume flow measured at the fan outlet. Air power (fan power output) is based on the fan volume and the fan total pressure. Brake power (power input) is the power delivered to the fan shaft *(Capote & Mandawe IPE pp. 198 to 199)*.
>
> Formula: $Q = AV$; $\quad P_{\text{air}} = \gamma_a Q h = Q\,\Delta P_t$; $\quad P_{\text{brake}} = \dfrac{P_{\text{air}}}{e_m}$
>
> Units: $Q$ in m³/s; with $\gamma_a$ in kN/m³ ($\rho_a g$) and $h$ in m of air, $P$ in kW; or with $\Delta P_t$ in kPa.
>
> Example: $\gamma_a = (1.2)(9.81) = 11.772\ \text{N/m}^3 = 0.011772\ \text{kN/m}^3$ for standard air.

> [!info] Mechanical and static efficiency
> The mechanical efficiency is the air power over the brake power, based on the total head. The static efficiency is the mechanical efficiency times the ratio of the static head to the total head *(Capote & Mandawe IPE p. IV-3)*.
>
> Formula: $e_m = \dfrac{P_{\text{air}}}{P_{\text{brake}}}$; $\quad e_s = e_m\,\dfrac{h_s}{h}$
>
> Units: dimensionless. Since $h_s < h$, $e_s$ is always less than $e_m$.

> [!example] Worked Example 1. Heads, power and efficiencies
> A centrifugal fan discharges through a 900 mm × 600 mm outlet at 12 m/s. A water manometer at the discharge reads 50 mm. The air is standard (1.2 kg/m³) and the mechanical efficiency is 65 %. Find the capacity, the three heads, the air power, the brake power and the static efficiency.
>
> **Capacity**
>
> $Q = AV = (0.900)(0.600)(12) = 6.48\ \text{m}^3/\text{s}$
>
> **Heads**
>
> $h_s = \dfrac{\gamma_w h_w}{\gamma_a} = \dfrac{(1000)(0.050)}{1.2} = 41.67\ \text{m of air}$
>
> $h_v = \dfrac{V_o^2}{2g} = \dfrac{12^2}{2(9.81)} = 7.34\ \text{m of air}$
>
> $h = 41.67 + 7.34 = 49.01\ \text{m of air}$
>
> **Power**
>
> $P_{\text{air}} = \gamma_a Q h = (0.011772)(6.48)(49.01) = 3.738\ \text{kW}$
>
> $P_{\text{brake}} = \dfrac{3.738}{0.65} = 5.751\ \text{kW}$
>
> **Static efficiency**
>
> $e_s = e_m\dfrac{h_s}{h} = (0.65)\left(\dfrac{41.67}{49.01}\right) = 0.5527$
>
> > [!success] Answer
> > $Q = 6.48\ \text{m}^3/\text{s}$; $h_s = 41.67$, $h_v = 7.34$, $h = 49.01$ m of air; $P_{\text{air}} = 3.74\ \text{kW}$; $P_{\text{brake}} = 5.75\ \text{kW}$; $e_s = 55.3\ \%$.
>
> Check in pressure units: $\Delta P_s = (9.81)(0.050) = 0.4905\ \text{kPa}$, $\Delta P_v = \tfrac12(1.2)(12^2) = 0.0864\ \text{kPa}$, $P_{\text{air}} = (6.48)(0.5769) = 3.738\ \text{kW}$, the same.

> [!example] Worked Example A5. Total pressure in centimetres of water from a duct velocity (ALCO, ME Board Oct. 1996)
> Air flows in a duct at 7.62 m/s with a static pressure of 2.16 cm of water gauge. The duct diameter is 1.22 m, the barometric pressure is 99.4 kPa and the gauge-fluid and air temperatures are 30 °C. What is the total pressure against which the fan operates, in cm of water? *(ALCO, Fans & Blowers No. 15, p. 313)*
>
> **Velocity head in metres of air:** $h_v = \dfrac{7.62^2}{2(9.81)} = 2.959\ \text{m}$
>
> **Air density:** $\rho = \dfrac{99.4}{(0.287)(30 + 273)} = 1.143\ \text{kg/m}^3$
>
> **Velocity head in water:** $h_{v,w} = 2.959\left(\dfrac{1.143}{1000}\right) = 0.00338\ \text{m} = 0.338\ \text{cm of water}$
>
> **Total** $= 2.16 + 0.34 = 2.50\ \text{cm of water}$
>
> > [!success] Answer
> > 2.50 cm of water (choice B).
>
> In pressure units: $\tfrac12\rho V^2 = \tfrac12(1.143)(7.62)^2 = 33.2\ \text{Pa} = 0.338\ \text{cm}$, the same. The duct diameter is not needed; it is a distractor.

---

## 4. The fan laws

There are three basic fan laws *(Capote & Mandawe IPE p. IV-3)*. Each holds two of speed, size and density constant and varies the third.

| Law | Varied | Constant | Capacity $Q$ | Pressure $h$ | Power $P$ |
|---|---|---|---|---|---|
| 1 | Speed $N$ | Size, density | $\dfrac{Q_2}{Q_1} = \dfrac{N_2}{N_1}$ | $\dfrac{h_2}{h_1} = \left(\dfrac{N_2}{N_1}\right)^2$ | $\dfrac{P_2}{P_1} = \left(\dfrac{N_2}{N_1}\right)^3$ |
| 2 | Wheel diameter $D$ | Speed, density | $\left(\dfrac{D_2}{D_1}\right)^3$ | $\left(\dfrac{D_2}{D_1}\right)^2$ | $\left(\dfrac{D_2}{D_1}\right)^5$ |
| 3 | Gas density $\rho$ | Size, speed | $Q_2 = Q_1$ | $\dfrac{\rho_2}{\rho_1}$ | $\dfrac{\rho_2}{\rho_1}$ |

The exponents follow from similarity. Flow goes as blade speed times flow area, $ND \cdot D^2$; pressure as density times the square of blade speed, $\rho(ND)^2$; power as their product. When several variables change together: $Q \propto ND^3$, $\Delta P \propto \rho N^2D^2$, $P \propto \rho N^3D^5$.

In the third law $h$ must be read as a **pressure** (a manometer reading), not as metres of the gas: at fixed speed and size the fan produces the same column of gas, and the pressure of that column is proportional to the gas density. A fan is a constant-volume machine at a given speed.

> [!example] Worked Example 2. Speed variation
> A fan at 600 rpm delivers 5.0 m³/s against 25 mm of water and takes 3.0 kW. The speed is raised to 750 rpm. Find the new capacity, pressure and power.
>
> $\dfrac{N_2}{N_1} = \dfrac{750}{600} = 1.25$
>
> $Q_2 = (5.0)(1.25) = 6.25\ \text{m}^3/\text{s}$
>
> $h_2 = (25)(1.25)^2 = 39.06\ \text{mm of water}$
>
> $P_2 = (3.0)(1.25)^3 = 5.86\ \text{kW}$
>
> > [!success] Answer
> > $Q_2 = 6.25\ \text{m}^3/\text{s}$; $h_2 = 39.1\ \text{mm}$ of water; $P_2 = 5.86\ \text{kW}$.
>
> A 25 % increase in speed nearly doubles the power. Conversely, slowing a fan by 20 % cuts its power to $0.8^3 = 51\ \%$, while closing a damper to cut the flow by 20 % saves little; this is the case for variable-speed drives on draft fans.

> [!example] Worked Example 3. Density variation: a fan on hot gas
> A fan tested on standard air (1.2 kg/m³) delivers 4.0 m³/s at 125 mm of water and takes 6.5 kW. At the same speed it is put to work on flue gas at 200 °C and 101.325 kPa, with $R_g = 0.287\ \text{kJ/kg·K}$. Find the new capacity, pressure and power.
>
> $\rho_2 = \dfrac{101.325}{(0.287)(473.15)} = 0.7462\ \text{kg/m}^3$; $\quad \dfrac{\rho_2}{\rho_1} = \dfrac{0.7462}{1.2} = 0.6218$
>
> $Q_2 = Q_1 = 4.0\ \text{m}^3/\text{s}$
>
> $h_2 = (125)(0.6218) = 77.7\ \text{mm of water}$
>
> $P_2 = (6.5)(0.6218) = 4.04\ \text{kW}$
>
> > [!success] Answer
> > $Q_2 = 4.0\ \text{m}^3/\text{s}$; $h_2 = 77.7\ \text{mm}$ of water; $P_2 = 4.04\ \text{kW}$.
>
> An induced draft fan is sized for the hot gas, but its motor must be checked at the cold-gas density: on a cold start the same fan draws its full standard-air power.

> [!example] Worked Example A1. Same fan on air at a different pressure and temperature (ALCO, ME Board Apr. 1984)
> A fan is listed with these performances on standard air: volume 120 m³/s, speed 7.0 rps, static pressure 310 mm of water gauge, brake power 620 kW. The system duct stays the same and the fan discharges the same 120 m³/s at 93 °C and a barometric pressure of 735 mm Hg, at 7.0 rps. Find the brake power and the static pressure required. *(ALCO, Fans & Blowers No. 11, pp. 310 to 311)*
>
> **New density** from $\rho = P/(RT)$, with the barometer converted by $101.325/760$ kPa per mm Hg
>
> $\rho_2 = \dfrac{735(101.325/760)}{(0.287)(93 + 273)} = \dfrac{97.99}{105.04} = 0.9329\ \text{kg/m}^3$
>
> $\dfrac{\rho_2}{\rho_1} = \dfrac{0.9329}{1.2} = 0.7774$
>
> **Third fan law** (same speed, same size, so the volume is unchanged)
>
> $P_{brake,2} = 620(0.7774) = 482\ \text{kW}$
>
> $h_{s,2} = 310(0.7774) = 241\ \text{mm of water}$
>
> > [!success] Answer
> > 482 kW and 241 mm of water (choice C for the pressure).
>
> The pack's Worked Example 3 gives the density of the hot gas at 101.325 kPa. Here the barometer is lower as well, and both changes enter through $\rho = P/(RT)$. Both raise the volume per kilogram, so the fan carries less mass and needs less power.

> [!example] Worked Example A2. Speed and temperature changed together (ALCO, ME Board Apr. 1995)
> A fan listed in a manufacturer's table delivers 500 m³/min at a static pressure of 2.54 cm of water when running at 250 rpm and requires 3.6 kW.[^p254] The speed is changed to 305 rpm and the air handled is at 65 °C instead of the standard 21 °C. Find the power. *(ALCO, Fans & Blowers No. 14, pp. 312 to 313)*
>
> **Speed law at the standard temperature** ($P \propto N^3$)
>
> $P_{305} = 3.6\left(\dfrac{305}{250}\right)^3 = 6.537\ \text{kW}$
>
> **Density law at the same pressure** ($\rho \propto 1/T$ with $T$ absolute)
>
> $\dfrac{\rho_{65}}{\rho_{21}} = \dfrac{21 + 273}{65 + 273} = \dfrac{294}{338} = 0.8698$
>
> **Combined**
>
> $P = 6.537(0.8698) = 5.69\ \text{kW}$
>
> > [!success] Answer
> > 5.68 to 5.69 kW (the book prints 5.68, choice D). The capacity at 305 rpm is $500(305/250) = 610\ \text{m}^3/\text{min}$ at either temperature.
>
> Written once, $P_2/P_1 = (N_2/N_1)^3(\rho_2/\rho_1)$. The book rounds the intermediate power to 6.5 kW in its working, which would give 5.65; the printed 5.68 is the unrounded result.

> [!tip] Quick facts from ALCO Fans & Blowers items
> - **Capacity from power:** a 50 kW motor, fan efficiency 70 %, total head 110 m, standard air: $P_{air} = 50(0.70) = 35$ kW $= (1.2)(0.00981)\,Q\,(110)$, so $Q = 27.0\ \text{m}^3/\text{s}$. *(ALCO, Fans & Blowers No. 7, p. 308)*
> - **Velocity from the total and static heads:** total head 185 m, static pressure 210 mm of water, air 1.15 kg/m³: $h_s = 210/1.15 = 182.61$ m, so $h_v = 185 - 182.61 = 2.39$ m and $V = \sqrt{2(9.81)(2.39)} = 6.85\ \text{m/s}$. The difference of two large numbers is small, so carry four digits. *(ALCO, Fans & Blowers No. 9, p. 309)*
> - **Efficiency from a density that is not standard:** 20 m³/s at 180 mm of water, air at 1.185 kg/m³, motor power 44 kW: $h_s = 0.18(1000/1.185) = 151.9$ m, $P_{air} = (1.185)(0.00981)(20)(151.9) = 35.3$ kW, efficiency $= 35.3/44 = 80.3\ \%$. *(ALCO, Fans & Blowers No. 10, pp. 309 to 310)*
> - **Power at a different barometer and temperature:** 100 kW on air of 1.2 kg/m³ at the same speed; air at 98 kPa and 32 °C has $\rho = 98/[(0.287)(305)] = 1.1195$, so the power is $100(1.1195/1.2) = 93.3$ kW. *(ALCO, Fans & Blowers No. 5, p. 307)*
> - **Capacity first, then pressure:** a fan gives 4.7 m³/s at 5.08 cm of water at 400 rpm; for 7.05 m³/s the speed is $400(7.05/4.7) = 600$ rpm, the pressure $5.08(1.5)^2 = 11.43$ cm and the power $2.963(1.5)^3 = 10.0$ kW. *(ALCO, Fans & Blowers No. 13, pp. 311 to 312)*
> - **Static efficiency and motor size:** a fan of static efficiency 40 % delivers 60,000 ft³/h against 2 in of water. The static pressure is $(2/12)(62.4) = 10.4\ \text{lb/ft}^2$ and the static air power is $10.4 \times 1000\ \text{cfm}/33{,}000 = 0.315$ hp. The motor is $0.315/0.40 = 0.79$ hp, so a **1 hp** motor. The air density cancels because the pressure is read directly. *(ALCO, Fans & Blowers No. 1, p. 304)*[^f1]

---

## 5. Bernoulli's equation applied to a fan

> [!info] Total head from suction and discharge readings
> *(Capote & Mandawe IPE p. IV-3)*
>
> Formula: $h = \dfrac{P_2 - P_1}{\gamma_a} + \dfrac{V_2^2 - V_1^2}{2g}$, with $P_2 = \gamma_w h_{w2}$ and $P_1 = \gamma_w h_{w1}$ (gauge)
>
> Units: m of air.
>
> Example: $h = h_s + h_v$ of Section 3 is the special case of an inlet at atmospheric pressure and at rest.

A suction reading below atmospheric enters $P_1$ as a negative number, and the subtraction $P_2 - P_1$ then adds the two readings. Dropping the sign is the usual way this formula is misused.

> [!example] Worked Example 4. Blower with suction and discharge readings
> A blower takes air from a duct in which the static pressure is 25 mm of water below atmospheric and discharges into a duct at 75 mm of water gauge. The inlet velocity is 6 m/s and the discharge velocity 15 m/s. The air is standard, the capacity 3.0 m³/s, and the mechanical efficiency 60 %. Find the total head, the air power, the brake power and the static efficiency.
>
> $h_s = \dfrac{\gamma_w(h_{w2} - h_{w1})}{\gamma_a} = \dfrac{(1000)[0.075 - (-0.025)]}{1.2} = 83.33\ \text{m of air}$
>
> $h_v = \dfrac{V_2^2 - V_1^2}{2g} = \dfrac{15^2 - 6^2}{2(9.81)} = 9.63\ \text{m of air}$
>
> $h = 83.33 + 9.63 = 92.96\ \text{m of air}$
>
> $P_{\text{air}} = (0.011772)(3.0)(92.96) = 3.283\ \text{kW}$
>
> $P_{\text{brake}} = \dfrac{3.283}{0.60} = 5.472\ \text{kW}$
>
> $e_s = (0.60)\left(\dfrac{83.33}{92.96}\right) = 0.5378$
>
> > [!success] Answer
> > $h = 92.96\ \text{m of air}$; $P_{\text{air}} = 3.28\ \text{kW}$; $P_{\text{brake}} = 5.47\ \text{kW}$; $e_s = 53.8\ \%$.
>
> With the minus sign dropped, $h_s$ would be 41.67 m and the power about half, the usual distractor.

> [!example] Worked Example A3. Fan efficiency from the shaft power, with signed readings (ALCO, ME Board Oct. 1994)
> Air enters a fan through a duct at 6.3 m/s with an inlet static pressure of 2.5 cm of water **below** atmospheric. It leaves through a duct at 11.25 m/s and a discharge static pressure of 7.62 cm of water above atmospheric. The air has a density of 1.20 kg/m³ (the stem calls it "specific weight"), the fan delivers 9.45 m³/s and the power input at the coupling is 13.75 kW. Find the fan efficiency. *(ALCO, Fans & Blowers No. 12, p. 311)*
>
> **Total head** (Bernoulli's equation of Section 5, with the inlet reading negative)
>
> $h_s = \dfrac{[0.0762 - (-0.025)](1000)}{1.20} = 84.33\ \text{m of air}$
>
> $h_v = \dfrac{11.25^2 - 6.3^2}{2(9.81)} = 4.428\ \text{m of air}$
>
> $h = 84.33 + 4.43 = 88.76\ \text{m of air}$
>
> **Air power and efficiency**
>
> $P_{air} = \gamma_a Q h = (1.2 \times 0.00981)(9.45)(88.76) = 9.874\ \text{kW}$
>
> $e_m = \dfrac{9.874}{13.75} = 0.718$
>
> > [!success] Answer
> > 71.8 % (choice A, 71.81 %). Dropping the sign of the inlet reading would give $h_s = 42.7$ m and an efficiency near 38 %.
>
> The "fan efficiency" in this item is the mechanical efficiency, because the power input is the shaft power and the head is the total head.

> [!example] Worked Example A4. Static efficiency with different inlet and outlet ducts (ALCO, ME Board Oct. 1997)
> A fan draws 1.42 m³/s of air at a static pressure of 2.54 cm of water through a duct 300 mm in diameter and discharges it through a duct 275 mm in diameter. The total fan mechanical efficiency is 70 % and the air is at 25 °C and 760 mm Hg. Determine the static fan efficiency. *(ALCO, Fans & Blowers No. 2, pp. 304 to 305)*[^f2]
>
> **Density** $\rho = \dfrac{101.325}{(0.287)(25 + 273)} = 1.185\ \text{kg/m}^3$ (the book rounds to 1.18)
>
> **Static head** $h_s = \dfrac{(0.0254)(1000)}{1.185} = 21.44\ \text{m of air}$
>
> **Velocity head** from the two ducts
>
> $V_1 = \dfrac{1.42}{(\pi/4)(0.300)^2} = 20.09\ \text{m/s}$; $\quad V_2 = \dfrac{1.42}{(\pi/4)(0.275)^2} = 23.91\ \text{m/s}$
>
> $h_v = \dfrac{23.91^2 - 20.09^2}{2(9.81)} = 8.56\ \text{m}$
>
> **Total head** $h = 21.44 + 8.56 = 30.00\ \text{m of air}$
>
> **Static efficiency** $e_s = e_m\dfrac{h_s}{h} = 0.70\left(\dfrac{21.44}{30.00}\right) = 0.500$
>
> > [!success] Answer
> > 50.0 % with $\rho = 1.185$ (50.1 % with the book's 1.18). The offered choice A, 50.11 %, is the match.
>
> The brake power is $P_{air}/e_m = (0.01162)(1.42)(30.00)/0.70 = 0.707$ kW; the static air power is $0.4951 \times (21.44/30.00) = 0.354$ kW, and $0.354/0.707 = 0.500$ again.

---

## 6. Fans in the draft system

A boiler uses fans in three arrangements *(Agulan L2.3, slide 24)*: a **forced draft** fan, a blower pushing combustion air into the furnace; an **induced draft** fan, an exhauster drawing flue gas out to the chimney; and both together, **balanced (combined) draft**. The forced draft fan handles clean, cold air and is usually a high-efficiency backward-curved centrifugal fan; the induced draft fan handles hot, dusty gas, so it moves a larger volume for the same mass and must resist erosion, and radial or robust backward-curved and axial designs are used.

![[6.2-10-combined-draft-fans.png|650]]
*Combined draft: forced draft fan, boiler, induced draft fan and chimney. Agulan L2.3, slide 24.*

The draft calculations, the ID fan that makes up a chimney's shortfall, and the handout's forced draft fan problem (Sample Problem 16) are worked in [[Draft Systems and Chimneys]].

---

## 7. Self-checks

> [!question]- 1. A fan tested on standard air later handles the same volume of a gas of half the density, at the same speed and size. What happens to the head in metres of gas, and to the manometer reading?
> > [!success]- Answer
> > The head in metres of gas is unchanged, because the velocities in the fan are unchanged. The manometer reading halves, because the pressure is $\gamma_g h$ and $\gamma_g$ has halved. This is the third fan law read in pressure units.

> [!question]- 2. Why can the static efficiency never exceed the mechanical efficiency?
> > [!success]- Answer
> > $e_s = e_m(h_s/h)$, and $h = h_s + h_v$ with $h_v > 0$ for any fan moving gas, so $h_s/h < 1$. The static efficiency credits the fan only with the pressure it produces, not with the kinetic energy it discharges.

> [!question]- 3. A fan's speed is raised 10 % and its wheel replaced by one 5 % larger. By what factor does the power change?
> > [!success]- Answer
> > $P \propto \rho N^3D^5$: $(1.10)^3(1.05)^5 = (1.331)(1.2763) = 1.699$. The power rises about 70 %.

> [!question]- 4. A student converts a 100 mm water reading as $h_s = (9.81)(0.100)/1.2 = 0.818\ \text{m}$ of air. What went wrong?
> > [!success]- Answer
> > A specific weight in kN/m³ was divided by a density in kg/m³. Use $1000/1.2$ (or $9.81/0.011772$): $h_s = 833.3 \times 0.100 = 83.33\ \text{m}$ of air.

> [!question]- 5. Which blade form would you choose for an induced draft fan handling fly-ash-laden gas, and why?
> > [!success]- Answer
> > Radial (straight) blades, or a rugged backward-curved design: radial blades are self-cleaning and resist erosion and build-up, at some cost in efficiency. Forward-curved blades would foul and their overloading power characteristic is unsuitable.

> [!question]- 6. An exhauster has an inlet reading of −40 mm of water and a discharge reading of +10 mm, with equal inlet and outlet velocities. What is the total head in metres of standard air?
> > [!success]- Answer
> > $h = h_s = (1000/1.2)[0.010 - (-0.040)] = 833.3(0.050) = 41.67\ \text{m}$ of air.

---

## 8. Solving Guide

Sort fan and blower problems into one of three patterns:

1. **Heads and power from duct/manometer readings:**
   - Convert all manometer readings $h_w$ into metres of water first, then into metres of air using $h_s = (\gamma_w/\gamma_a)\,h_w$ (keep consistent units: $1000/1.2 = 833.3$ for standard air).
   - Compute outlet velocity $V_o = Q/A_o$ and velocity head $h_v = V_o^2/(2g)$.
   - Total head is $h = h_s + h_v$ (or use the Bernoulli form across inlet and outlet when inlet and outlet velocities differ).
   - Compute air power $P_{\text{air}} = \gamma_a Q h$ (in kW when $\gamma_a = 0.011772\ \text{kN/m}^3$) and brake power $P_{\text{brake}} = P_{\text{air}}/e_m$. Check whether the problem gives mechanical efficiency $e_m$ or static efficiency $e_s = e_m(h_s/h)$.
2. **Changing speed, diameter, or gas density (fan laws):**
   - For the same fan ($D$ fixed): $Q_2/Q_1 = N_2/N_1$, $\Delta P_2/\Delta P_1 = (\rho_2/\rho_1)(N_2/N_1)^2$, and $P_2/P_1 = (\rho_2/\rho_1)(N_2/N_1)^3$.
   - When temperature or pressure changes, update air density $\rho = P/(RT)$ first before applying the pressure and power laws.
3. **Exhausters and draft systems:**
   - Keep gauge pressure signs: inlet suction is negative ($P_1 < 0$) and discharge is positive ($P_2 > 0$), so $P_2 - P_1$ adds their magnitudes.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units |
|---|---|---|
| Static head | $h_s = \gamma_w h_w/\gamma_a$ | m of air ($h_w$ in m of water) |
| Velocity head | $h_v = V_o^2/2g$ | m of air |
| Total head | $h = h_s + h_v$ | m of air |
| Bernoulli form | $h = \dfrac{P_2 - P_1}{\gamma_a} + \dfrac{V_2^2 - V_1^2}{2g}$ | m of air; gauge pressures, signs kept |
| Capacity | $Q = AV$ (at the outlet) | m³/s |
| Air power | $P_{\text{air}} = \gamma_a Q h = Q\,\Delta P_t$ | kW |
| Brake power | $P_{\text{brake}} = P_{\text{air}}/e_m$ | kW |
| Static efficiency | $e_s = e_m(h_s/h)$ | |
| Fan laws | $Q \propto ND^3$; $\Delta P \propto \rho N^2D^2$; $P \propto \rho N^3D^5$ | |

Constants: standard air 1.2 kg/m³ (101.325 kPa, 21.2 °C), $\gamma_a = 0.011772\ \text{kN/m}^3$; $\gamma_w = 9.81\ \text{kN/m}^3$; $\gamma_w/\gamma_a = 833.3$; 1 mm of water $= 9.81\ \text{Pa}$.

---

## Appendix B. Board traps

1. **$\gamma_w/\gamma_a$ in one unit system:** 1000/1.2 or 9.81/0.011772, never 9.81/1.2.
2. **Manometer readings in metres** of water in $h_s = \gamma_w h_w/\gamma_a$.
3. **$\gamma_a$ as a specific weight (kN/m³)** in $P = \gamma_a Q h$.
4. **Third fan law: $Q$ unchanged;** pressure and power scale with density.
5. **Speed law exponents 1, 2, 3; size law 3, 2, 5.** Combine the laws when both change.
6. **Carry the sign of a suction reading.**
7. **Static efficiency is less than mechanical efficiency.**
8. **Blower: resistance on the discharge side. Exhauster: on the inlet side.**
9. **Tubeaxial versus vaneaxial:** both in a cylinder; only the vaneaxial has guide vanes.
10. **Standard air only for the 833.3 factor;** hot gas needs $\rho = P/(RT)$.
11. **Density from the stated conditions:** when the stem gives a barometer and a temperature, find $\rho = P/(RT)$ with the barometer in kPa ($\text{mmHg} \times 101.325/760$) and $T$ in kelvin; the standard 1.2 kg/m³ is only for standard air.
12. **Hot gas at the same pressure:** the density ratio is $T_1/T_2$ with absolute temperatures; a ratio of Celsius values is the usual wrong turn.
13. **A change of capacity fixes the speed:** find $N_2$ from $Q_2/Q_1$ first, then use $h \propto N^2$ and $P \propto N^3$.
14. **Velocity head in a duct item is metres of air:** convert to cm of water with $\rho_{air}/\rho_{water}$ before adding it to a manometer reading.
15. **A "specific weight" given in kg/m³** (ALCO No. 12) is a density; use it as $\rho$ and take $\gamma = 0.00981\rho$ kN/m³.
16. **Two duct sizes:** the velocity head in the total is the **difference** of the outlet and inlet velocity heads when the stem gives both ducts; the pack's $h_v = V_o^2/2g$ is the case of an inlet at rest.
17. **Only a static efficiency given:** divide the **static** air power (static pressure times flow) by it; no velocity head is needed.

**ALCO convention flags**

- **Standard air.** The pack and the ALCO items use 1.2 kg/m³ for standard air, from 21 °C (Capote and Mandawe). Modern references quote 1.204 kg/m³ at 20 °C. The 0.3 % difference does not change a choice letter in these items.
- **Density rounding.** ALCO uses 1.18 kg/m³ for air at 25 °C (exact 1.185) and rounds the intermediate values, so its printed answers sometimes differ from the exact result in the third figure (A4: 50.11 % printed, 50.0 % exact). Choose the nearest letter.
- **Fan laws.** The fan laws are applied by the board without checking the efficiency or the system curve; they hold only for the same fan or a geometrically similar one on the same system. The textbook condition is that the efficiency is unchanged, which the board assumes.
- **Mechanical, fan and total efficiency.** ALCO writes "fan efficiency", "total fan mechanical efficiency" and "fan mechanical efficiency" for the same quantity: air power over shaft power, based on total head.

---

## Appendix C. Source index

**Capote & Mandawe, IPE Reviewer, Chapter 4 Fans and Blowers (pp. IV-1 to IV-3)**

| Page | Content | Placed in |
|---|---|---|
| IV-1 | Fan, blower, exhauster; types of fans; fan performance; static head | §1, §2, §3; footnote gamma-units |
| IV-2 | Static head constants; velocity head; total head; capacity; air power | §3 |
| IV-3 | Brake power; static efficiency; fan laws; Bernoulli's equation applied to a fan | §3, §4, §5 |

**Agulan, Lesson 2.3 Draft System (slides 14 to 20 and 24 to 25)**

| Slides | Content | Placed in |
|---|---|---|
| 14 | What is a fan | §1 |
| 15 | What is a blower | §1 |
| 16 | Common uses of fans | §1 |
| 17 | Types of fans by direction of flow | §2 |
| 18 | Centrifugal fan (figures) | §2 |
| 19 | Axial flow fan (figures) | §2 |
| 20 | Typical fan installation | §2 |
| 24 | Performance of fan (combined draft figure) | §6 |
| 25 | Sample problems (title) | Not used; the fan problem of the L2.0 PS handout is in [[Draft Systems and Chimneys]] |

The rest of Lesson 2.3 is in [[Draft Systems and Chimneys]] and [[Combustion and Flue Gas Analysis]].

**ALCO, PIPE ALCO Book, Fans & Blowers (printed pp. 304 to 313)**

| ALCO printed page | Item | Placed in |
|---|---|---|
| 304 | Fans & Blowers No. 1 static efficiency and motor size | §4 Quick facts |
| 304 to 305 | No. 2 static efficiency, two duct sizes | §5 Worked Example A4 |
| 306 to 307 | No. 3 air horsepower; No. 4 motor size; No. 5 density change | §4 Quick facts (No. 5); Nos. 3 and 4 follow Example 1 |
| 307 to 308 | No. 6 total head with signed readings; No. 7 capacity from power | §4 Quick facts (No. 7); No. 6 follows Example 4 |
| 308 to 310 | No. 8 and No. 11 density change; No. 9 velocity from heads; No. 10 efficiency | §4 Worked Example A1 (No. 11), Quick facts (No. 9, No. 10); No. 8 is the pressure part of A1 |
| 311 | No. 12 efficiency with signed readings | §5 Worked Example A3 |
| 311 to 312 | No. 13 speed from capacity | §4 Quick facts |
| 312 to 313 | No. 14 speed and temperature | §4 Worked Example A2 |
| 313 | No. 15 total pressure in cm of water | §3 Worked Example A5 |

---

[^gamma-units]: Capote & Mandawe list $\gamma_w$ as "$9.81\ \text{kN/m}^3$ or $1000\ \text{kg/m}^3$" and $\gamma_a$ as "$1.2\ \text{kg/m}^3$" and call both densities. The first value is a specific weight and the others are densities. The ratio $\gamma_w/\gamma_a$ is correct only when both are in the same system, $1000/1.2$ or $9.81/0.011772$, which both give 833.3.

[^p254]: The stem prints the static pressure as "254 cm of water", an evident slip for 2.54 cm. The pressure does not enter the power calculation.

[^f2]: The book rounds the density to 1.18 kg/m³ and the velocity heads to three figures, and prints 50.113 %; with the exact density the static efficiency is 50.0 %. The offered choices are 50.11 %, 54.34 %, 65.67 % and 45.34 %.

[^f1]: The printed solution stops at the air power of 0.315 hp and then says to use a 1 hp motor; the division by the static efficiency of 0.40 is not shown. It gives 0.79 hp, which rounds up to the standard 1 hp.
