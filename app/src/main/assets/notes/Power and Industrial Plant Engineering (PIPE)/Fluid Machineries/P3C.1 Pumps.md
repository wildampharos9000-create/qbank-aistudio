---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Fluid Machineries
topic: "Pumps"
subtopic:
  - Centrifugal pumps
  - Head, power & efficiency
  - NPSH, cavitation & suction
  - Pump types & selection
  - Reciprocating pumps
concepts:
  - classification of pumps (centrifugal, rotary, reciprocating, deep well)
  - static, pressure, velocity and friction head, total dynamic head
  - hydraulic, brake and input power, pump, motor and overall efficiency
  - boiler feed pump work and enthalpy rise
  - pump curve, system curve, operating point, best efficiency point
  - pumps in series and in parallel
  - affinity laws for speed and impeller diameter, similar pumps
  - specific speed, double suction, number of stages
  - net positive suction head, cavitation, suction lift
  - piston displacement, slip and volumetric efficiency of reciprocating pumps
sources:
  - "ALCO, PIPE ALCO Book, Pumps No. 1 to 45 (PDF pp. 142 to 155, printed pp. 276 to 303)"
  - "Capote and Mandawe, Industrial Plant Engineering Reviewer, Ch. 3 Pumps, printed pp. III-1 to III-6 (PDF pp. 61 to 64)"
  - "Standard textbook theory (Cengel, Sta. Maria, Arora): marked as standard textbook result in the text"
status: unread
board-subject: PIPE
tags:
  - Pumps
  - reading-pack
  - ALCO
semester: 3rd Year - 2nd Semester
---

# Pumps

> [!abstract] Overview
> - **Section 1** names the pump families (centrifugal, rotary, reciprocating, deep well) and the parts of a centrifugal pump system.
> - **Section 2** builds the total dynamic head from the four heads and the gauge readings (Examples 1 and 2).
> - **Section 3** converts head and flow into hydraulic, brake and input power, with the efficiency chain and the boiler feed pump (Examples 3 and 4).
> - **Section 4** shows the pump curve, the system curve, the operating point, and what series and parallel connection do.
> - **Section 5** gives the affinity laws for speed and impeller diameter (Example 5).
> - **Section 6** covers specific speed, double suction, stages and the tip-speed rule (Examples 6 and 7).
> - **Section 7** explains NPSH and cavitation.
> - **Section 8** covers the displacement, slip and volumetric efficiency of reciprocating pumps.

**Sources.** The ALCO problem-and-solution book, *Pumps* chapter, cited as *(ALCO, Pumps No. n, p. n)* with the book's printed page numbers; Capote and Mandawe, *Industrial Plant Engineering Reviewer*, Chapter 3, cited as *(Capote & Mandawe IPE, p. III-n)*. Sections marked *(standard textbook result)* rest on the usual textbook theory and are not taken from either book. Vapour pressures of water come from IAPWS-IF97.

**How to read this pack.** Nearly every board pump problem is the same chain: find the **total head** from heights, gauge readings and velocities, then the **power** from $\gamma Q h$, then divide by the efficiencies. Section 2 and Section 3 hold that chain. Sections 5 and 6 handle the problems that give a change of speed or ask for a specific speed or stage count. The boiler feed pump of [[P4C.5 Condensers, Cooling Towers and Feedwater Pumps]] and the draft fans of [[P3C.2 Fans and Blowers]] use the same relations.

**Assumed background.** Bernoulli's equation in head form, gauge and absolute pressure, and the properties of water (see [[P3C.0 Course Overview]] for the course). The question-bank note is [[Pumps]].

---

## 1. What a pump is and the families of pumps

> [!info] Pump
> A machine used to add energy to a liquid so as to transfer the liquid from one point to another point of higher energy level *(Capote & Mandawe IPE, p. III-1)*.

> [!info] Families of pumps
> 1. **Centrifugal pump.** The pumping action is accomplished by imparting kinetic energy to the fluid with a high-speed revolving impeller with vanes, and then converting that kinetic energy into pressure energy, either by passing the liquid through a volute casing or through diffuser vanes.
> 2. **Rotary pump.** A positive displacement pump consisting of a fixed casing containing gears, cams, screws, vanes, plungers or similar elements actuated by rotation of the drive shaft.
> 3. **Reciprocating pump.** A positive displacement unit in which the pumping action is accomplished by the forward and backward movement of a piston or plunger inside a cylinder, usually provided with valves.
> 4. **Deep well pump.** Divided into plunger (reciprocating), turbine, and ejector-centrifugal types, and air lifts.
>
> *(Capote & Mandawe IPE, p. III-1)*

![[pump-01-pump-system.png|650]]
*A pump system. The heights $z_s$ and $z_d$ are measured from the pump centreline; a source below the centreline has a negative $z_s$. The gauges $P_s$ and $P_d$ sit at the pump flanges. Redrawn after Capote & Mandawe IPE, p. III-1.*

The pump system has a **suction side** (from the source to the pump inlet) and a **discharge side** (from the pump outlet to the delivery point). A foot valve with strainer keeps the suction line primed, a gate valve isolates the pump, and a check valve on the discharge line stops the water from running back when the pump stops *(Capote & Mandawe IPE, p. III-1)*.

> [!tip] Quick fact
> **Centrifugal pumps** give a smooth, steady flow and suit large flows at moderate head. **Reciprocating and rotary pumps** are positive displacement machines: the flow is fixed by the displacement and speed, and the head rises to whatever the system demands. A reciprocating pump therefore needs a relief valve; a centrifugal pump can run against a closed valve for a short time.

The classification of centrifugal pumps by casing and impeller is *(standard textbook result)*:

| Feature | Variants |
|---|---|
| Casing | **Volute** (spiral casing, which slows the stream and converts velocity into pressure); **diffuser or turbine type** (stationary vanes around the impeller) |
| Suction | **Single suction**; **double suction** (the liquid enters both sides of the impeller, so each eye carries half the flow) |
| Stages | **Single stage**; **multistage** (several impellers in series on one shaft, each adding its own head) |
| Impeller | **Closed** (shrouded on both sides, for clean liquids); **semi-open**; **open** (for liquids with solids) |
| Split | **Horizontal split case** (casing split along the shaft axis, parallel to the shaft); vertical split |

---

## 2. Heads and the total dynamic head

A pump adds energy to each kilogram of liquid. The energy is expressed as a height of liquid, the **head**. Capote and Mandawe define four heads *(Capote & Mandawe IPE, p. III-2)*:

> [!info] The four heads
> - **Pressure head** $h_p = P/\gamma$: the height of liquid column needed to develop the pressure $P$. With $\gamma = 9.81\ \text{kN/m}^3 = 62.4\ \text{lb/ft}^3$ for water.
> - **Velocity head** $h_v = V^2/2g$: the static pressure head corresponding to the kinetic energy of the liquid.
> - **Friction head** $h_f$: the head lost to friction in the conduit. By Darcy, $h_f = fLV^2/2gD$; by the Morse equation, $h_f = 2fLV^2/gD$ with $f$ from the Morse table.
> - **Static head**: the difference in elevation $Z_d - Z_s$ between delivery and source.

> [!info] Total dynamic head
> The total head is the algebraic sum of the static, pressure, velocity and friction heads *(Capote & Mandawe IPE, p. III-3)*:
>
> $$H = (Z_d - Z_s) + \frac{P_d - P_s}{\gamma} + (h_{vd} - h_{vs}) + (h_{fd} + h_{fs})$$
>
> $Z$ is negative if the source is below the pump centreline; $P_s$ is negative if it is a vacuum.

The equation is Bernoulli's equation written between the suction and the discharge, with the pump supplying the difference. Two forms are used.

**Gauge form** (the gauges are on the pump flanges): the pressure term uses the readings and the friction terms are already inside them,

$$H = \frac{P_d - P_s}{\gamma} + (z_d - z_s) + \frac{V_d^2 - V_s^2}{2g}$$

with $z_d$ and $z_s$ the heights of the **gauges** above any common datum.

**Reservoir form** (the two ends of the system are free surfaces or tanks at rest): the velocity terms vanish and the pump supplies the lift, the pressure rise and all the losses,

$$H = (Z_d - Z_s) + \frac{P_{tank} - P_{source}}{\gamma} + h_{f,s} + h_{f,d}$$

> [!warning] Sign of the suction reading
> A suction gauge reading in vacuum (inches or millimetres of mercury below atmospheric) enters $P_s$ as a **negative** number, so $P_d - P_s$ adds the two readings. Convert mercury readings with $101.325/760$ kPa per mmHg or $14.7/29.92$ psi per inHg.

> [!example] Worked Example 1. Head from two gauges on the pump flanges (ALCO)
> The rate of flow of water in a pump installation is 60.6 kg/s. The intake static gauge is 1.22 m below the pump centreline and reads 68.95 kPa gauge; the discharge static gauge is 0.61 m below the pump centreline and reads 344.75 kPa gauge. The gauges are close to the pump. The areas of the intake and discharge pipes are 0.093 m² and 0.069 m². The pump efficiency is 70 %. Take the density of water as 1000 kg/m³. What is the hydraulic power? *(ALCO, Pumps No. 36, ME Board Apr. 1985, p. 297)*
>
> **Volume flow and velocities**
>
> $Q = 60.6/1000 = 0.0606\ \text{m}^3/\text{s}$
>
> $V_s = 0.0606/0.093 = 0.652\ \text{m/s}$; $\quad V_d = 0.0606/0.069 = 0.878\ \text{m/s}$
>
> **Head terms**
>
> Pressure: $\dfrac{344.75 - 68.95}{9.81} = 28.114\ \text{m}$
>
> Elevation of the gauges: $z_d - z_s = (-0.61) - (-1.22) = +0.61\ \text{m}$
>
> Velocity: $\dfrac{0.878^2 - 0.652^2}{2(9.81)} = 0.018\ \text{m}$
>
> $H = 28.114 + 0.61 + 0.018 = 28.742\ \text{m}$
>
> **Hydraulic power**
>
> $P_w = \gamma Q H = (9.81)(0.0606)(28.742) = 17.09\ \text{kW}$
>
> > [!success] Answer
> > 17.1 kW (the book prints 17.10; choice A). The brake power would be $17.09/0.70 = 24.4$ kW, which is the distractor B.
>
> The efficiency is not needed: the question asks for the hydraulic (water) power, which is the power delivered to the liquid.

> [!example] Worked Example 2. Two reservoirs with losses given as multiples of the velocity head (ALCO)
> Water from an open reservoir A at 8 m elevation is drawn by a motor-driven pump to an open reservoir B at 70 m elevation. The inside diameter of the suction pipe is 200 mm and of the discharge pipe 150 mm. The suction line has a loss of head three times the velocity head in the 200 mm pipe; the discharge line has a loss of twenty times the velocity head in the discharge pipeline. The pump centreline is at 4 m. The overall efficiency of the system is 78 % and the discharge is 10 L/s. Find the power input to the motor and the pressure gauge readings at the pump outlet and inlet. *(ALCO, Pumps No. 22, ME Board Apr. 1988, pp. 287 to 288)*[^p22]
>
> **Velocities and losses**
>
> $V_s = \dfrac{0.010}{(\pi/4)(0.20)^2} = 0.318\ \text{m/s}$, $\quad V_d = \dfrac{0.010}{(\pi/4)(0.15)^2} = 0.566\ \text{m/s}$
>
> $h_{Ls} = 3\dfrac{V_s^2}{2g} = 3\dfrac{0.318^2}{2(9.81)} = 0.0155\ \text{m}$
>
> $h_{Ld} = 20\dfrac{V_d^2}{2g} = 20\dfrac{0.566^2}{2(9.81)} = 0.3264\ \text{m}$
>
> **Head by the reservoir form** (both surfaces at rest and at atmospheric pressure)
>
> $H = (70 - 8) + 0.0155 + 0.3264 = 62.342\ \text{m}$
>
> **Power**
>
> $P_w = \gamma Q H = (9.81)(0.010)(62.342) = 6.116\ \text{kW}$
>
> $P_{in} = \dfrac{6.116}{0.78} = 7.84\ \text{kW}$
>
> **Gauge readings.** Energy from reservoir A (4 m above the pump centreline) to the suction flange, and from the discharge flange to reservoir B (66 m above it):
>
> $\dfrac{P_s}{\gamma} = 4 - \dfrac{V_s^2}{2g} - h_{Ls} = 4 - 0.0052 - 0.0155 = 3.979\ \text{m}$, $\quad P_s = 39.0\ \text{kPa}$
>
> $\dfrac{P_d}{\gamma} = 66 + h_{Ld} - \dfrac{V_d^2}{2g} = 66 + 0.3264 - 0.0163 = 66.310\ \text{m}$, $\quad P_d = 650.5\ \text{kPa}$
>
> Check with the gauge form: $\dfrac{650.5 - 39.0}{9.81} + \dfrac{0.566^2 - 0.318^2}{2(9.81)} = 62.33 + 0.011 = 62.34\ \text{m}$, the same head.
>
> > [!success] Answer
> > Motor input 7.84 kW (choice D); gauge readings about 650 kPa at the outlet and 39 kPa at the inlet.

---

## 3. Power, efficiencies and the boiler feed pump

> [!info] Hydraulic power and the efficiencies
> - **Hydraulic or water power:** the theoretical power needed to raise a given volume of liquid from a lower to a higher elevation, $P_w = \gamma Q H$ *(Capote & Mandawe IPE, p. III-3)*.
> - **Pump efficiency:** $e_p = P_w/P_b$, water power over brake power.
> - **Motor efficiency:** $e_m = P_b/P_i$, brake power over input power.
> - **Overall efficiency:** $e = P_w/P_i = e_p\,e_m$.
>
> *(Capote & Mandawe IPE, pp. III-3 to III-4)*

The power forms the board uses are all the same relation in different units:

| Given | Form | Units |
|---|---|---|
| Volume flow | $P_w = \gamma Q H = 9.81\,(\text{SG})\,Q\,H$ | $Q$ in m³/s, $H$ in m, $P_w$ in kW |
| Mass flow | $P_w = \dot m\,H\,(0.00981)$ | $\dot m$ in kg/s, $H$ in m |
| Pressure rise | $P_w = Q\,\Delta P = \dot m\,v\,\Delta P$ | $\Delta P$ in kPa, $v$ in m³/kg |
| English units | $P_w = \dfrac{w\,Q\,H}{550}$ hp | $w$ in lb/ft³, $Q$ in ft³/s, $H$ in ft |
| English, gpm | $P_w = \dfrac{w\,(\text{gpm}/7.481)\,H}{33{,}000}$ hp | $w$ in lb/ft³, $H$ in ft |
| Shaft torque | $P_b = 2\pi T N/60$ | $T$ in N·m, $N$ in rpm, $P_b$ in W |

> [!tip] Quick facts from ALCO items
> - A pump delivers 150 gpm at 120 m, efficiency 70 %: $P_w = 9.81(0.009463)(120) = 11.14$ kW, brake power $11.14/0.70 = 15.91$ kW $= 21.33$ hp. *(ALCO, Pumps No. 5, p. 278)*
> - A pump of 85 % efficiency driven by a motor of 70 %: the combined efficiency is $0.85 \times 0.70 = 59.5\ \%$. *(ALCO, Pumps No. 6, pp. 278 to 279)*
> - A pump raises 150 L/s through 75 m at 75 % efficiency and 1800 rpm: $P_b = 0.150(9.81)(75)/0.75 = 147.2$ kW, so $T = P_b/\omega = 147{,}150/(2\pi \cdot 30) = 781\ \text{N·m}$. *(ALCO, Pumps No. 41, p. 300)*
> - A fuel pump delivers 10 gpm of oil of specific gravity 0.83 at 9.14 m total head: $\gamma = 0.83(9.81) = 8.14\ \text{kN/m}^3$, $Q = 2.271\ \text{m}^3/\text{h}$, so $P_w = 8.14(2.271)(9.14) = 169\ \text{kJ/h}$. *(ALCO, Pumps No. 40, pp. 299 to 300; Capote & Mandawe IPE, p. III-7, the same problem)*
> - A pump of 8 kg/s with the suction at 220 kPa and the discharge at 1100 kPa: $P = \dot m\,\Delta P/\rho = 8(880)/1000 = 7.04$ kW. *(ALCO, Pumps No. 39, p. 299)*[^p39]

> [!example] Worked Example 3. English units, vacuum gauge and a motor chain (ALCO)
> A pump is to deliver 80 gpm of water at 140 °F with a discharge pressure of 150 psig. The suction pressure indicates 2 inches of mercury vacuum. The suction and discharge pipes are 5 inches and 4 inches in diameter. The pump efficiency is 70 % and the motor efficiency 80 %. Determine the power input to the drive motor. *(ALCO, Pumps No. 23, ME Board Apr. 1982, pp. 288 to 289)*[^p23]
>
> **Flow and velocities**
>
> $Q = \dfrac{80}{(7.481)(60)} = 0.1782\ \text{ft}^3/\text{s}$
>
> $V_s = \dfrac{0.1782}{(\pi/4)(5/12)^2} = 1.307\ \text{ft/s}$, $\quad V_d = \dfrac{0.1782}{(\pi/4)(4/12)^2} = 2.042\ \text{ft/s}$
>
> **Suction pressure** from the vacuum reading: $P_s = -2(14.7/29.92) = -0.983\ \text{psig}$
>
> **Head** with $w = 61.424\ \text{lb/ft}^3$ for water at 140 °F
>
> $H = \dfrac{[150 - (-0.983)](144)}{61.424} + \dfrac{2.042^2 - 1.307^2}{2(32.2)} = 353.96 + 0.04 = 354.0\ \text{ft}$
>
> **Power chain**
>
> $\text{water hp} = \dfrac{(61.424)(0.1782)(354.0)}{550} = 7.05\ \text{hp}$
>
> $\text{brake hp} = \dfrac{7.05}{0.70} = 10.07\ \text{hp}$; $\quad \text{input} = \dfrac{10.07}{0.80} = 12.58\ \text{hp} = 12.58(0.746) = 9.39\ \text{kW}$
>
> > [!success] Answer
> > 9.39 kW (choice D).
>
> The suction vacuum adds only about 1 psi to a 150 psi rise; the velocity term adds 0.04 ft. The head is almost entirely the discharge pressure.

### The boiler feed pump

A boiler feed pump handles hot water close to saturation, so the board gives its flow in L/s or kg/s and its head in hundreds of metres. Two relations cover it.

1. **Work per kilogram.** The ideal pump work is $w_p = g H = 0.00981\,H\ \text{kJ/kg}$ for $H$ in metres, and $\Delta h_{ideal} = v\,\Delta P$. So a 900 m head raises the enthalpy by $900(0.00981) = 8.83$ kJ/kg when the pump is ideal.
2. **Efficiency.** The shaft supplies $w_p/e_p$. The part that is not delivered as pressure, $w_p(1/e_p - 1)$, stays in the water as heat and raises its temperature.

> [!example] Worked Example 4. Temperature rise across a boiler feed pump (ALCO)
> A boiler feed pump receives 45 L/s of water at 190 °C and an enthalpy of 839.33 kJ/kg. It operates against a head of 952 m with an efficiency of 70 %. Estimate the temperature of the water leaving, assuming the temperature rise is due to the inefficiency of the input energy. *(ALCO, Pumps No. 28, ME Board Apr. 1990, p. 292)*[^p28]
>
> **Ideal work and shaft work per kilogram**
>
> $w_p = 952(0.00981) = 9.339\ \text{kJ/kg}$, so $h_2 = 839.33 + 9.339 = 848.67\ \text{kJ/kg}$ for an ideal pump
>
> $w_{shaft} = \dfrac{9.339}{0.70} = 13.342\ \text{kJ/kg}$
>
> **Heat left in the water**
>
> $q = 13.342 - 9.339 = 4.002\ \text{kJ/kg}$
>
> **Temperature rise** with $c_p = 4.187\ \text{kJ/kg·K}$
>
> $\Delta t = \dfrac{4.002}{4.187} = 0.956\ \text{K}$; $\quad t_2 = 190 + 0.96 = 190.96\ ^\circ\text{C}$
>
> > [!success] Answer
> > About 191 °C (choice A). The water leaves hardly warmer than it entered.

> [!warning] A book slip on the same family of items
> ALCO Pumps No. 25 asks for the enthalpy leaving a pump with $h_1 = 764.74$ kJ/kg, 900 m head and **60 % efficiency**, and its solution gives $h_2 = 773.57$ kJ/kg. That is the **ideal** value $764.74 + 900(0.00981)$; it ignores the stated efficiency. With the efficiency the water leaves at $764.74 + 8.829/0.60 = 779.46$ kJ/kg. The key choice (B, 773.57) is the ideal-pump answer, so on a board paper that lists the efficiency, check whether the answer offered is the ideal or the real one. *(ALCO, Pumps No. 25, p. 290)* In the next item, No. 27, the ideal relation is the one that is correct: $\Delta h = v\,\Delta P$ gives $P_2 = 4000 + 8.829/0.00112484 = 11{,}849\ \text{kPa}$ *(ALCO, No. 27, p. 291)*.

---

## 4. Pump curves, system curves and combined pumps

*(standard textbook result)* A centrifugal pump run at constant speed produces less head as the flow rises. Its **pump curve** ($H$ against $Q$) starts at the **shutoff head** at zero flow and falls. The efficiency rises to a maximum, the **best efficiency point (BEP)**, and falls again. The pump should be selected so that the operating flow lies near the BEP.

The pipe system has its own **system curve**: the **static head** $Z_d - Z_s$, which does not change with flow, plus the friction and velocity head, which rise roughly as $Q^2$:

$$H_{sys} = H_{static} + K Q^2$$

The **operating point** is where the pump curve crosses the system curve. A throttling valve raises $K$, steepens the system curve and moves the point to lower flow; a larger pipe lowers $K$.

![[pump-02-hq-system-curve.png|560]]
*Pump curve, system curve and efficiency curve. The pump runs where the two head curves meet. (standard textbook result)*

> [!tip] Quick fact
> A pump delivers **no more head than its curve gives at that flow**. A "pump head" in a board problem is the head of the **operating point**; the problems here give it directly or compute it from the system.

### Pumps in series and in parallel

> [!info] Series and parallel operation (standard textbook result)
> - **Series:** the same flow passes through both pumps and the **heads add** at that flow. Use series to raise the head against a steep system.
> - **Parallel:** both pumps discharge into a common line at the **same head** and the **flows add** at that head. Use parallel to raise the flow against a flat system.
> - In both cases the combined curve meets the system curve, so the real gain is **less than double**.

![[pump-04-series-parallel.png|680]]
*Two identical pumps. The dashed curve is the combined pump curve; the squares mark the new operating points. (standard textbook result)*

> [!example] Worked Example 5. Two identical pumps on one system (standard textbook illustration)
> One pump has the curve $H = 40 - 0.01Q^2$ ($H$ in m, $Q$ in L/s). The system curve is $H = 10 + 0.004Q^2$. Find the operating point with one pump, with two in series and with two in parallel.
>
> **One pump:** $40 - 0.01Q^2 = 10 + 0.004Q^2$, so $Q = \sqrt{30/0.014} = 46.3\ \text{L/s}$, $H = 18.6\ \text{m}$.
>
> **Two in series:** at each flow the head doubles, $2(40 - 0.01Q^2) = 10 + 0.004Q^2$, so $Q = \sqrt{70/0.024} = 54.0\ \text{L/s}$, $H = 21.7\ \text{m}$.
>
> **Two in parallel:** each pump takes $Q/2$ at the common head, $40 - 0.01(Q/2)^2 = 10 + 0.004Q^2$, so $Q = \sqrt{30/0.0065} = 67.9\ \text{L/s}$, $H = 28.5\ \text{m}$.
>
> > [!success] Answer
> > One pump 46.3 L/s at 18.6 m; series 54.0 L/s at 21.7 m; parallel 67.9 L/s at 28.5 m.
>
> Neither connection doubles anything: series raises the head by 17 % and the flow by 17 %, parallel raises the flow by 47 %.

> [!tip] Quick facts the board asks
> - Two identical pumps in **parallel**: the **flow rate** is doubled (at a given head). In **series**: the **head** is doubled and the flow through the line is the same.
> - Two **unequal** pumps in series: the heads add, $H = H_1 + H_2$, and the line flow is the common flow; the board's rule when the capacities differ is that the **smaller capacity** governs the common discharge.

---

## 5. Affinity laws and similar pumps

For geometrically similar pumps handling the same liquid at the same efficiency, flow, head and power scale with speed $N$ and impeller diameter $D$ *(Capote & Mandawe IPE, p. III-6)*:

| Variation | Capacity | Head | Power |
|---|---|---|---|
| Speed $N$ (same diameter) | $\dfrac{Q_1}{Q_2} = \dfrac{N_1}{N_2}$ | $\dfrac{H_1}{H_2} = \left(\dfrac{N_1}{N_2}\right)^2$ | $\dfrac{P_1}{P_2} = \left(\dfrac{N_1}{N_2}\right)^3$ |
| Impeller diameter $D$ (same speed) | $\dfrac{Q_1}{Q_2} = \dfrac{D_1}{D_2}$ | $\dfrac{H_1}{H_2} = \left(\dfrac{D_1}{D_2}\right)^2$ | $\dfrac{P_1}{P_2} = \left(\dfrac{D_1}{D_2}\right)^3$ |

> [!note] The diameter column
> Capote and Mandawe print the diameter laws for one pump with its impeller **trimmed** at constant speed (flow $\propto D$, head $\propto D^2$, power $\propto D^3$). For two **similar** pumps of different size, the exact similarity relations are $Q \propto ND^3$, $H \propto N^2D^2$ and $P \propto N^3D^5$, and $Q_1/(N_1D_1^3) = Q_2/(N_2D_2^3)$ *(Capote & Mandawe IPE, p. III-6)*. Trimming changes the geometry slightly, so the trim laws are approximations good for small trims.

![[pump-06-affinity-laws.png|560]]
*Raising the speed 25 % moves each point of the curve to a point with 1.25 times the flow and 1.56 times the head; the points lie on a parabola $H \propto Q^2$. (standard textbook result)*

The curve through homologous points is a parabola because a change of speed scales every velocity in the machine equally: flow with $N$, and head, which is a velocity squared, with $N^2$. A pump therefore moves **along a parabola** when its speed changes, and the new speed for a given point is found by picking the point, not by reading across the old curve. The laws assume the efficiency is unchanged.

> [!example] Worked Example 6. Speed changes (ALCO)
> (a) A pump at 1770 rpm delivers 500 gpm against a total head of 200 ft. A change in the system raises the head to 375 ft. At what speed must it run for the new head at the same efficiency? *(ALCO, Pumps No. 45, ME Board Apr. 1997, pp. 302 to 303)*
>
> $\dfrac{H_1}{H_2} = \left(\dfrac{N_1}{N_2}\right)^2$: $\quad N_2 = 1770\sqrt{\dfrac{375}{200}} = 1770(1.3693) = 2424\ \text{rpm}$
>
> The capacity goes up in the same ratio, $Q_2 = 500(1.3693) = 684.7\ \text{gpm}$.
>
> (b) A pump at 100 rpm delivers water against 30 m. The speed rises to 120 rpm; find the increase in head. *(ALCO, Pumps No. 12, p. 281)*
>
> $H_2 = 30\left(\dfrac{120}{100}\right)^2 = 43.2\ \text{m}$; increase $= 13.2\ \text{m}$.
>
> (c) A 15 kW motor drives a pump at 350 rpm; the speed goes to 370 rpm. Increase in power? *(ALCO, Pumps No. 14, p. 282)*
>
> $P_2 = 15\left(\dfrac{370}{350}\right)^3 = 17.72\ \text{kW}$; increase $= 2.72\ \text{kW}$.
>
> (d) A pump delivers 50 L/s at 120 rpm; the speed goes to 135 rpm. Increase in capacity? *(ALCO, Pumps No. 13, p. 282)*
>
> $Q_2 = 50\left(\dfrac{135}{120}\right) = 56.25\ \text{L/s}$; increase $= 6.25\ \text{L/s}$.
>
> > [!success] Answer
> > (a) 2424 rpm (D); (b) 13.2 m (B); (c) 2.72 kW (A); (d) 6.25 L/s (D).
>
> In (b) to (d) the question asks for the **increase**, not the new value: the distractors (43.2, 17.72, 56.25) are the new values.

> [!warning] A book solution that does not hold
> ALCO Pumps No. 17 asks for the speed of a pump designed for 1800 rpm and 61 m when its impeller is trimmed from 305 mm to 254 mm. The solution first finds $H_2 = 61(254/305)^2 = 42.3$ m from the diameter and then sets $42.3/61 = (N_2/1800)^2$, giving 1499 rpm. That uses the diameter ratio and the speed ratio for the **same** drop in head. At 1499 rpm and 254 mm the head would be $61(0.8328)^2(0.8328)^2 = 29.3$ m, not 42.3 m. If the question means to restore the original 61 m with the smaller impeller, the speed rises to $N_2 = 1800(305/254) = 2161$ rpm. The printed key is 1500 rpm (choice C); treat the item as unreliable. *(ALCO, Pumps No. 17, p. 284)*

---

## 6. Specific speed and the number of stages

> [!info] Specific speed
> A number used to predict the performance of centrifugal pumps: the speed at which a geometrically similar impeller would run to discharge 1 gpm at 1 ft head *(Capote & Mandawe IPE, p. III-5)*.
>
> $$N_s = \frac{N\sqrt{Q}}{H^{3/4}}$$
>
> with $N$ in rpm, $Q$ in **gpm** and $H$ in **ft** (per stage). For similar pumps $N_1\sqrt{Q_1}/H_1^{3/4} = N_2\sqrt{Q_2}/H_2^{3/4}$ *(Capote & Mandawe IPE, p. III-6)*.

Three rules decide the numbers the board expects:

1. **Double suction:** the pump is rated as two single-suction impellers back to back, so $Q$ in the formula is **half** the total flow.
2. **Multistage:** use the head **per stage**, $H/n$ with $n$ stages, because $N_s$ describes one impeller.
3. **Units:** $N_s$ in this form is not dimensionless. The dimensionless (SI) specific speed $\omega_s = \omega\sqrt{Q}/(gH)^{3/4}$ with $\omega$ in rad/s, $Q$ in m³/s and $gH$ in J/kg is smaller by the factor 2733 *(standard textbook result)*: $N_s(\text{US}) = 2733\,\omega_s$.

![[pump-05-specific-speed.png|650]]
*Impeller shape follows specific speed: a low $N_s$ is a narrow radial impeller (high head, small flow); a high $N_s$ is a mixed flow and then an axial flow propeller (low head, large flow). The ranges are approximate. (standard textbook result)*

> [!tip] Quick fact
> In US units a radial-flow centrifugal impeller has $N_s$ of roughly 500 to 4000, mixed flow roughly 4000 to 9000, and axial flow above about 9000 *(standard textbook result, approximate)*. A single stage with $N_s$ below about 500 is inefficient, so a high head is split among stages.

> [!example] Worked Example 7. Specific speed of a double suction pump with tides (ALCO)
> A double suction, single stage centrifugal pump delivers 900 m³/h of sea water (SG = 1.03) from a source whose level varies 2 m from high tide to low tide. The pump centreline is 2.6 m above the water surface at high tide. The pump discharges into a surface condenser 3 m above the pump centreline. The loss of head in the suction pipe is 0.8 m and in the discharge side 3 m. The pump is directly coupled to a 1750 rpm motor. Find the specific speed. *(ALCO, Pumps No. 31, ME Board Oct. 1981, pp. 293 to 294)*
>
> **Total head** (use the worst suction, low tide)
>
> Suction side: $2 + 2.6 + 0.8 = 5.4\ \text{m}$
>
> Discharge side: $3 + 3 = 6\ \text{m}$
>
> $H = 5.4 + 6 = 11.4\ \text{m} = 37.40\ \text{ft}$
>
> **Flow per eye** (double suction)
>
> $Q = \dfrac{900}{2} = 450\ \text{m}^3/\text{h} = \dfrac{450(1000)}{(3.785)(60)} = 1981.5\ \text{gpm}$
>
> **Specific speed**
>
> $N_s = \dfrac{1750\sqrt{1981.5}}{(37.40)^{3/4}} = \dfrac{1750(44.51)}{15.12} = 5151\ \text{rpm}$
>
> > [!success] Answer
> > 5151 rpm (choice B).
>
> The sea water density does not enter: specific speed uses head and flow, not power. The motor speed (1750 rpm) is the synchronous-type speed the pump is coupled to.

The board also reads the relation the other way round, for a pump with a **limit** on its specific speed. The allowable head per stage is $H = (N\sqrt{Q}/N_s)^{4/3}$, and the number of stages is the total head over this head per stage, rounded up. *(standard textbook result)* For example, a head of 640 m (2100 ft) at 5 gpm, 1352 rpm and $N_s \le 40$ gives $H = (1352\sqrt5/40)^{4/3} = 319.5$ ft per stage and $2100/319.5 = 6.6$, so **7 stages**. ALCO Pumps No. 35 divides 640 *metres* by 319.54 *feet* and prints 2 stages; the units do not agree and the result should be 7. *(ALCO, Pumps No. 35, p. 296)*

> [!example] Worked Example 8. Impeller diameter from the head, and a deep well pump (ALCO)
> (a) A centrifugal pump needs 40 ft of head at 1600 rpm. Find the impeller diameter. *(ALCO, Pumps No. 3, p. 277)*
>
> The board's rule sets the **peripheral speed of the impeller equal to the spouting velocity**, $\pi D N = \sqrt{2gh}$:
>
> $V = \sqrt{2(9.81)(40/3.281)} = 15.47\ \text{m/s}$
>
> $D = \dfrac{V}{\pi N} = \dfrac{15.47}{\pi(1600/60)} = 0.1846\ \text{m} = 184.6\ \text{mm}$ (choice A, 185 mm)
>
> (b) A submersible multistage deep well pump of 260 gpm capacity is installed in a well 27 ft below the static water level. The drawdown at rated capacity is 10 ft. The pump delivers into a 25,000 gal overhead tank. The total discharge head, including friction in the piping, is 243 ft. The pump efficiency is 70 % and it runs at 3450 rpm. Find the brake horsepower, and the impeller diameter if each impeller develops 38 ft. *(ALCO, Pumps No. 29 and No. 30, ME Board Apr. 1985, pp. 292 to 293)*
>
> **Head developed by the pump.** The water stands 27 − 10 = 17 ft above the pump while pumping, which supplies part of the total:
>
> $H = 243 - (27 - 10) = 226\ \text{ft}$
>
> **Power**
>
> $\text{water hp} = \dfrac{(62.4)(260/7.481/60)(226)}{550} = \dfrac{(62.4)(0.5793)(226)}{550} = 14.85\ \text{hp}$
>
> $\text{brake hp} = \dfrac{14.85}{0.70} = 21.21\ \text{hp}$
>
> **Impeller diameter** by the same tip-speed rule, $\pi D N = \sqrt{2gh}$ with $h = 38$ ft per impeller:
>
> $D = \dfrac{\sqrt{2(32.2)(38)}}{\pi(3450/60)} = \dfrac{49.47}{180.6} = 0.2739\ \text{ft} = 3.29\ \text{in}$
>
> > [!success] Answer
> > (a) 184.6 mm; (b) 21.21 hp (choice C) and about 3.3 in (the book prints 3.28 in, choice A). The pump has $226/38 \approx 6$ stages.
>
> This rule is a **board convention** that equates the tip speed to $\sqrt{2gH}$. In standard theory $u_2 = K_u\sqrt{2gH}$ with $K_u$ near 1 for typical radial impellers, so the rule gives a reasonable estimate but is not an exact law.[^tip]

---

## 7. NPSH and cavitation

*(standard textbook result)* A liquid boils when its absolute pressure falls to its vapour pressure. Inside a pump the pressure is lowest at the entrance of the impeller vanes, a little below the pressure at the suction flange. If it falls to the vapour pressure at the liquid's temperature, vapour bubbles form and are swept into a region of higher pressure, where they collapse. That is **cavitation**: noise, vibration, pitting of the impeller, and a drop in head and efficiency.

> [!info] Net positive suction head
> - **NPSH available** $(\text{NPSH}_A)$: the total head at the pump suction, measured above the vapour pressure of the liquid, a property of the **installation**.
> - **NPSH required** $(\text{NPSH}_R)$: the head the pump needs at its suction to avoid cavitation, a property of the **pump** and its speed and flow, given by the maker.
>
> Cavitation is avoided when $\text{NPSH}_A \ge \text{NPSH}_R$ (with a margin). *(standard textbook result)*

For a pump drawing from a tank (surface velocity zero) with the surface at pressure $P_0$:

$$\text{NPSH}_A = \frac{P_0 - P_v}{\gamma} + z_s - h_{f,s}$$

where $z_s$ is the height of the liquid surface **above** the pump centreline (positive for a flooded suction, **negative** for a suction lift) and $h_{f,s}$ is the friction loss in the suction line. For an open tank $P_0$ is the atmospheric pressure; **absolute** pressures are used.

![[pump-03-npsh.png|620]]
*The absolute head available at the tank surface is spent on the lift and the suction friction; what remains above the vapour pressure is the NPSH available. (standard textbook result)*

> [!example] Worked Example 9. NPSH of a lift from an open tank (standard textbook illustration)
> A pump draws water at 60 °C from an open tank at sea level (101.325 kPa) through a suction lift of 3.0 m. The friction loss in the suction line is 0.8 m. Find the NPSH available. What is the largest lift if the pump needs an NPSH of 4.0 m? Compare with water at 20 °C.
>
> **Vapour pressure** (IAPWS-IF97): $P_v = 19.95\ \text{kPa}$ at 60 °C; $\rho = 983.3\ \text{kg/m}^3$.
>
> $\dfrac{P_{atm}}{\gamma} = \dfrac{101.325}{(983.3)(9.81)/1000} = 10.50\ \text{m}$; $\quad \dfrac{P_v}{\gamma} = 2.07\ \text{m}$
>
> $\text{NPSH}_A = 10.50 - 2.07 - 3.0 - 0.8 = 4.64\ \text{m}$
>
> **Largest lift** for $\text{NPSH}_R = 4.0$ m: $z = 10.50 - 2.07 - 0.8 - 4.0 = 3.64\ \text{m}$ below the pump.
>
> **At 20 °C** ($P_v = 2.34$ kPa, $\rho = 998.2$): $\text{NPSH}_A = \dfrac{101.325 - 2.34}{(998.2)(9.81)/1000} - 3.0 - 0.8 = 10.11 - 3.8 = 6.31\ \text{m}$.
>
> > [!success] Answer
> > 4.64 m at 60 °C, which exceeds 4.0 m; maximum lift 3.64 m. Cold water at the same lift gives 6.31 m.
>
> Hot water loses NPSH because its vapour pressure rises quickly with temperature, which is why hot-water pumps such as boiler feed pumps are fed from an **elevated** tank or deaerator: the liquid is at its vapour pressure at the surface, $P_0 = P_v$, and only the static height above the pump supplies the NPSH.

> [!tip] Quick facts
> - The pump will not cavitate if $\text{NPSH}_A \ge \text{NPSH}_R$; the installation's NPSH must be at least equal to or greater than that of the pump.
> - A vacuum pump or a suction lift cannot lift water higher than the pressure difference allows: $P_{atm} - P_v = \gamma h$. At 20 °C ($P_v = 2.34$ kPa) the barometer of 102.0 kPa supports 10.16 m of water, which is the board's "10.16 m" lift limit *(ALCO, Pumps No. 34, ME Board Apr. 1996, pp. 295 to 296)*.[^p34]
> - Ways to remove cavitation: lower the pump or raise the source, shorten and enlarge the suction line, reduce the speed or the flow, use a double suction impeller or an inducer, cool the liquid. *(standard textbook result)*

---

## 8. Reciprocating pumps

A reciprocating pump has a fixed **displacement** per stroke, and its flow is the displacement times the speed, less the slip *(Capote & Mandawe IPE, pp. III-4 to III-5)*.

> [!info] Reciprocating pump relations
> - **Piston displacement** $V_D$, the volume swept per unit time. Double-acting, rod neglected: $V_D = 2\left[\dfrac{\pi D^2 L N}{4}\right] = \dfrac{\pi D^2 L N}{2}$. With the rod considered: $V_D = \dfrac{\pi D^2}{4}LN + \dfrac{\pi}{4}(D^2 - d^2)LN$.
> - **Actual discharge** $Q = AV$ (measured).
> - **Slip** $S = V_D - Q$; **percent slip** $\%S = \dfrac{V_D - Q}{V_D} \times 100$.
> - **Volumetric efficiency** $e_v = \dfrac{Q}{V_D}$, so $e_v = 1 - \%S/100$.
>
> $D$ is the piston diameter, $d$ the rod diameter, $L$ the stroke and $N$ the strokes (revolutions) per minute. *(Capote & Mandawe IPE, pp. III-4 to III-5)*

The **power** of a reciprocating pump is found exactly as for a centrifugal pump, $P_w = \gamma Q H$ with $Q$ the **actual** discharge and $H$ the total head including the suction lift, and the brake power is $P_w/e_p$.

> [!example] Worked Example 10. Displacement, slip and delivery (standard textbook illustration)
> A double-acting piston pump has a bore of 150 mm and a stroke of 200 mm and runs at 60 rpm. The rod is neglected. The slip is 4 %. Find the displacement, the delivery and the volumetric efficiency.
>
> $V_D = \dfrac{\pi D^2 L N}{2} = \dfrac{\pi (0.150)^2 (0.200)(60)}{2} = 0.4241\ \text{m}^3/\text{min}$
>
> $Q = V_D(1 - 0.04) = 0.4072\ \text{m}^3/\text{min} = 6.79\ \text{L/s}$
>
> $e_v = 0.96$
>
> > [!success] Answer
> > Displacement 0.424 m³/min; delivery 0.407 m³/min (6.79 L/s); volumetric efficiency 96 %.

---

## 9. Self-checks

> [!question]- 1. A suction gauge reads 150 mmHg vacuum and the discharge gauge reads 300 kPa. What is the pressure rise in the head equation?
> > [!success]- Answer
> > $P_s = -150(101.325/760) = -20.0$ kPa, so $P_d - P_s = 300 - (-20.0) = 320.0$ kPa. Dropping the sign gives 280 kPa, the usual distractor.

> [!question]- 2. A pump has 21 L/s at 1170 rpm against 28 m. At 1500 rpm what are the flow and the head?
> > [!success]- Answer
> > $N_2/N_1 = 1.282$: $Q_2 = 21(1.282) = 26.9$ L/s and $H_2 = 28(1.282)^2 = 46.0$ m. Power rises by $1.282^3 = 2.11$.

> [!question]- 3. A double suction pump delivers 4000 gpm at 100 ft and 1160 rpm. What is its specific speed?
> > [!success]- Answer
> > $Q = 2000$ gpm per eye: $N_s = 1160\sqrt{2000}/100^{0.75} = 1160(44.72)/31.62 = 1640$ rpm.

> [!question]- 4. Why is the efficiency not needed to find the hydraulic power?
> > [!success]- Answer
> > The hydraulic power is the energy delivered to the liquid, $\gamma Q H$. The efficiency relates it to the shaft power, which is a different quantity. A question that asks for "motor rating" or "brake power" divides by the efficiency; a question for "water power" does not.

> [!question]- 5. A suction line draws 60 °C water from a tank 3 m below the pump. A larger pipe cuts the suction friction from 0.8 m to 0.3 m. What happens to the NPSH available?
> > [!success]- Answer
> > It rises by 0.5 m, from 4.64 m to 5.14 m, because the friction head is subtracted from the available head.

> [!question]- 6. Two identical pumps are placed in series on a system. Does the flow double?
> > [!success]- Answer
> > No. Series doubles the head at a given flow, but the system curve rises with flow, so the new operating point lies at about 17 % more flow in the illustration of Worked Example 5. Parallel raises the flow 47 % there.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Total head and power from heights and gauges**
- **Spot it:** "suction gauge reads", "discharge pressure", "inches of mercury vacuum", "pump centreline", "power required".
- **3-Minute Steps:** 1) Convert every pressure to one unit; the vacuum reading goes in as negative. 2) $H = (P_d - P_s)/\gamma + (z_d - z_s) + (V_d^2 - V_s^2)/2g$ with the gauge heights. 3) $P_w = \gamma Q H$. 4) Divide by the efficiencies.
- **Traps & conventions:** a vacuum reading is negative; the gauge elevation difference is between the gauges, not the reservoirs; "motor rating" divides by pump and motor efficiency.
- **Sanity check:** the head is close to (discharge pressure head + height) when velocities are small.

**Pattern 2. Reservoir to reservoir or tank**
- **Spot it:** "from reservoir A to B", "loss of head", "pressure in the upper tank", "elevation".
- **3-Minute Steps:** 1) $H = (z_B - z_A) + \Delta P/\gamma + h_{f,s} + h_{f,d}$. 2) Losses stated as "k times the velocity head" are $kV^2/2g$ with the velocity of that pipe. 3) $P = \gamma Q H$, then efficiencies.
- **Traps & conventions:** 1 kg/cm² is 98.07 kPa ($101.325/1.033 = 98.09$ is used by the book); $g = 9.81$.
- **Sanity check:** the pump head is a little above the static lift.

**Pattern 3. Boiler feed pump**
- **Spot it:** "boiler feed pump", "enthalpy", "specific volume", "head of 900 m".
- **3-Minute Steps:** 1) $w_p = 0.00981\,H$ kJ/kg (or $v\Delta P$). 2) Power $= \dot m\,w_p/e$. 3) Temperature rise from the lost work, $w_p(1/e - 1)/c_p$.
- **Traps & conventions:** ideal enthalpy rise ignores efficiency; check which one the answer asks; use the specific volume given, otherwise 0.001 m³/kg.
- **Sanity check:** the water leaves less than 1 to 2 K warmer.

**Pattern 4. Speed or diameter change**
- **Spot it:** "speed will be increased", "impeller reduced", "at the same efficiency", "increase in".
- **3-Minute Steps:** 1) $Q \propto N$, $H \propto N^2$, $P \propto N^3$. 2) For diameter at constant speed, $Q \propto D$, $H \propto D^2$, $P \propto D^3$. 3) If the question asks for the **increase**, subtract.
- **Traps & conventions:** answering the new value instead of the increase; combining a speed law and a diameter law on the same head.
- **Sanity check:** power rises much faster than flow.

**Pattern 5. Specific speed and stages**
- **Spot it:** "specific speed", "double suction", "number of stages", "single stage".
- **3-Minute Steps:** 1) $Q$ in gpm and $H$ in ft; halve $Q$ for double suction. 2) $N_s = N\sqrt{Q}/H^{3/4}$ with $H$ per stage. 3) Stages $= H_{total}/H_{stage}$, round up.
- **Traps & conventions:** mixing metres and feet when counting stages; the SI value is 2733 times smaller.
- **Sanity check:** a radial impeller has $N_s$ of a few thousand in US units.

**Pattern 6. NPSH and cavitation**
- **Spot it:** "NPSH", "vapour pressure", "maximum suction lift", "cavitation".
- **3-Minute Steps:** 1) $\text{NPSH}_A = (P_0 - P_v)/\gamma + z_s - h_f$ in absolute pressure. 2) Get $P_v$ at the water temperature from the tables. 3) No cavitation if $\text{NPSH}_A \ge \text{NPSH}_R$.
- **Traps & conventions:** gauge instead of absolute pressure; a suction lift enters as negative.
- **Sanity check:** hot water gives far less NPSH than cold.

**Pattern 7. Reciprocating pump**
- **Spot it:** "piston displacement", "slip", "volumetric efficiency", "double-acting".
- **3-Minute Steps:** 1) $V_D = \pi D^2LN/2$ (double-acting, rod neglected). 2) $Q = e_v V_D$. 3) Power from $\gamma Q H$.
- **Traps & conventions:** single-acting uses $\pi D^2LN/4$; slip is a fraction of displacement.
- **Sanity check:** $Q$ is always a little below $V_D$.

---

## Appendix A. Formula sheet

| Quantity | Formula | Units |
|---|---|---|
| Pressure head | $h_p = P/\gamma$ | m (water $\gamma = 9.81$ kN/m³, 62.4 lb/ft³) |
| Velocity head | $h_v = V^2/2g$ | m |
| Friction head | $h_f = fLV^2/2gD$ (Darcy); $2fLV^2/gD$ (Morse) | m |
| Total dynamic head | $H = (Z_d - Z_s) + (P_d - P_s)/\gamma + (h_{vd} - h_{vs}) + (h_{fd} + h_{fs})$ | m |
| Hydraulic power | $P_w = \gamma Q H$; $\dot m H (0.00981)$; $Q\Delta P$ | kW |
| English | $P_w = wQH/550$ (ft³/s); $w\,\text{gpm}\,H/(7.481\cdot 33{,}000)$ | hp |
| Efficiencies | $e_p = P_w/P_b$; $e_m = P_b/P_i$; $e = e_pe_m$ | |
| Torque | $P_b = 2\pi TN/60$ | W, N·m, rpm |
| Boiler feed work | $w_p = 0.00981H = v\Delta P$ | kJ/kg |
| Speed laws | $Q \propto N$; $H \propto N^2$; $P \propto N^3$ | |
| Diameter (trim) laws | $Q \propto D$; $H \propto D^2$; $P \propto D^3$ | |
| Similar pumps | $Q \propto ND^3$; $H \propto N^2D^2$; $P \propto N^3D^5$ | |
| Specific speed | $N_s = N\sqrt{Q}/H^{3/4}$ | rpm, gpm, ft |
| SI specific speed | $\omega_s = \omega\sqrt{Q}/(gH)^{3/4}$; $N_s = 2733\,\omega_s$ | rad/s, m³/s, J/kg |
| Tip-speed rule (board) | $\pi D N = \sqrt{2gh}$ | m/s |
| NPSH available | $(P_0 - P_v)/\gamma + z_s - h_{f,s}$ | m (absolute) |
| Displacement (double-acting) | $V_D = \pi D^2LN/2$ | m³/min |
| Slip, volumetric efficiency | $S = V_D - Q$; $e_v = Q/V_D$ | |

Constants: $\gamma_w = 9.81$ kN/m³; 1 gal = 3.785 L; 1 ft³ = 7.481 gal; 1 hp = 0.746 kW; 1 inHg = 0.4912 psi (14.7/29.92); 1 mmHg = 0.1333 kPa; 1 kg/cm² = 98.07 kPa.

---

## Appendix B. Board traps

1. **Sign of the suction gauge:** vacuum is negative, so $P_d - P_s$ adds.
2. **Water power versus brake power versus motor input:** match the quantity asked; "power output of the driving motor" in ALCO No. 26 means its **input** *(ALCO, Pumps No. 26, p. 291)*.
3. **Increase versus new value** in the affinity items.
4. **Double suction halves $Q$** in $N_s$; multistage uses head per stage.
5. **Specific speed units:** the book's $N_s$ is in rpm, gpm and ft; a dimensionless one is 2733 times smaller. Do not mix the two when a stem gives rad/s.
6. **Stage count:** keep metres and feet apart (ALCO No. 35 mixes them and prints 2 for a result of 7).
7. **Ideal versus real enthalpy rise** across a feed pump (ALCO No. 25 gives the ideal value with a stated efficiency).
8. **Trimmed impeller and speed in one problem** (ALCO No. 17): the printed solution does not hold.
9. **Tip-speed rule** $\pi D N = \sqrt{2gh}$ is the board's convention ($K_u = 1$); textbooks use $K_u$ near 1 but not exactly.
10. **Pressure units:** 1 kg/cm² as 98.07 kPa (standard) or $101.325/1.033 = 98.09$ (the book); both give the same answer to three figures.
11. **Density of hot water:** the book uses 1000 kg/m³ when no property is given (ALCO No. 39 at 110 °C gives 7.04 kW; the true density gives about 7.4 kW). Use a given specific volume.
12. **Affinity laws assume the same efficiency** and similar flow conditions; the board applies them without checking.
13. **Series versus parallel:** series adds head at the same flow; parallel adds flow at the same head.
14. **NPSH uses absolute pressures;** a suction lift is negative; hot water has a large vapour pressure.
15. **Gravity and rounding:** $g = 9.81$ and $9.8$ both appear (ALCO No. 34 gives 101.9 kPa with 9.8; with 9.81 it is 102.0); the answer choices are spaced widely enough that either selects the same letter.

---

## Appendix C. Source index

**ALCO, PIPE ALCO Book, Pumps chapter** (printed pages are the book's own; the PDF page is two printed pages)

| Printed pages | Items | Placed in |
|---|---|---|
| 276 to 277 | No. 1 specific speed; No. 2 total suction head; No. 3 impeller diameter | §6 (No. 3), Example 8; No. 1 and No. 2 not worked (same method as Example 7) |
| 277 to 279 | No. 4 pump work from gauges; No. 5 motor horsepower; No. 6 combined efficiency; No. 7 boiler feed enthalpy | §3 quick facts |
| 279 to 281 | No. 8 submersible pump; No. 9 number of stages; No. 10, 11 boiler feed pump power; No. 12 speed and head | §5 (No. 12) |
| 282 to 283 | No. 13, 14 speed and capacity or power; No. 15 brake power with gauges | §5 |
| 283 to 287 | No. 16 to 21 power with elevation and pressure at the tank | not worked (the method of Example 2) |
| 287 to 289 | No. 22, 23 reservoir to reservoir; English units | Example 2, Example 3 |
| 289 to 291 | No. 24 water horsepower and mechanical efficiency; No. 25, 26, 27 boiler feed pump | §3 warning (No. 25, 27); No. 26 in Appendix B |
| 292 | No. 28 boiler feed pump temperature rise | Example 4 |
| 292 to 293 | No. 29, 30 submersible multistage pump | Example 8 |
| 293 to 294 | No. 31 double suction pump specific speed with tide | Example 7 |
| 295 | No. 32 pump and motor size; No. 33 hose; No. 34 vacuum pump | §7 quick fact (No. 34) |
| 296 | No. 35 stages for a given specific speed | §6 (flag) |
| 297 | No. 36 hydraulic power from gauges | Example 1 |
| 298 to 300 | No. 37, 38 power for a lift; No. 39, 40 mass flow and oil; No. 41 torque | §3 quick facts |
| 300 to 303 | No. 42, 43 head and motor rating; No. 44 total dynamic head; No. 45 speed for a new head | §5 (No. 45) |

Items left out: No. 44 assumes a pump efficiency of 74 % that the stem does not give, so it cannot be reproduced from the question.

**Capote and Mandawe, Industrial Plant Engineering Reviewer, Chapter 3 Pumps**

| Page | Content | Placed in |
|---|---|---|
| III-1 | Classification of pumps; Fig. of a pump system | §1 |
| III-2 | Flow rate, pressure head, velocity head, friction head | §2 |
| III-3 | Total head; hydraulic power; pump efficiency | §2, §3 |
| III-4 | Motor and overall efficiency; piston displacement | §3, §8 |
| III-5 | Actual discharge, slip, volumetric efficiency; specific speed | §8, §6 |
| III-6 | Similar pumps; basic pump laws; first problems | §5, §6 |

---

[^p22]: The printed solution adds a velocity-head difference $(V_d^2 - V_s^2)/2g = 0.011$ m to a reservoir-to-reservoir balance and gets $H = 62.353$ m. Between two free surfaces at rest the velocity terms are zero, so $H = 62.342$ m. The input power is 7.84 kW either way. The question also asks for the gauge readings, which the book does not print.

[^p23]: The book takes the density of water at 140 °F from an older steam table as 61.424 lb/ft³ ($v = 0.01628\ \text{ft}^3/\text{lb}$). A modern table (IAPWS-IF97) gives about 61.38 lb/ft³; the power is 9.39 kW with either. The printed line for the suction pressure shows $-2 \times 14.7 \times 144$ without the division by 29.92; the numerical head of 354 ft in the solution is correct, so it is a typing slip in the working line.

[^p28]: The book uses $c_p = 4.187$ kJ/kg·K. At 190 °C the specific heat of water is nearer 4.3 kJ/kg·K, which makes the rise about 0.93 K; the answer is still 191 °C to the nearest degree.

[^p39]: Capote and Mandawe solve the same problem with $\dot Q = \dot m v = 8(0.001) = 0.008\ \text{m}^3/\text{s}$ and $P = Q(P_d - P_s) = 7.04$ kW *(Capote & Mandawe IPE, p. III-7)*. Both use $v = 0.001\ \text{m}^3/\text{kg}$. Water at 110 °C has $v \approx 0.00105\ \text{m}^3/\text{kg}$ and the exact power is about 7.4 kW; the board key is 7.04 kW.

[^tip]: In the standard treatment the tip speed $u_2 = K_u\sqrt{2gH}$ is not exactly $\sqrt{2gH}$; the factor depends on the specific speed and the blade angle and is usually close to 1 for radial pumps. The board's rule is the simple form with $K_u = 1$ and is flagged here as a convention.

[^p34]: The solution uses $P_{atm} = P_v + \gamma h = 2.34 + 9.8(10.16)$ and prints 101.9 kPa; with $g = 9.81$ it is 102.0 kPa. Choice D (101.9) is the key.
