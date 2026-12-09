---
type: reading-pack
area: Power and Industrial Plant Engineering
subject: Industrial Plant Engineering
topic: "Compressed air & gas compressors"
subtopic:
  - "Compressor types & construction"
  - "Capacity, displacement & efficiency"
  - "Compression work & staging"
  - "Air systems & accessories"
concepts:
  - Types of compressor; reciprocating, rotary, centrifugal, axial, jet
  - Piston displacement, single and double acting
  - Clearance and volumetric efficiency
  - Capacity, free air and actual volumetric efficiency
  - Polytropic, isentropic and isothermal work
  - Compressor, adiabatic and isothermal efficiency
  - Piston speed and mean effective pressure
  - Two-stage, three-stage and multistage compression; intercooler pressure and heat
sources:
  - "Capote & Mandawe, Industrial Plant Engineering, Ch. 2 Compressors, pp. II-1 to II-7 (PDF pp. 41-44)"
  - "ALCO Mechanical Engineering board problems, Air Compressor Nos. 3 to 36, printed pp. 254-275 (PDF pp. 131-141)"
  - "Standard textbook results (Cengel and Boles; Arora) where marked"
status: unread
board-subject: PIPE
tags:
  - Compressed-air-and-gas-compressors
  - Compression-work-and-staging
  - Capacity-displacement-and-efficiency
  - Compressor-types-and-construction
  - air-compressors
semester: 4th Year - 2nd Semester
needs:
  - "[[Compressors]]"
  - "[[Piping Systems]]"
---

# Air Compressors

> [!abstract] Overview
> - **Section 1** classifies industrial compressor families by flow capacity, discharge pressure, and plant service.
> - **Section 2** covers the single-stage reciprocating compressor: cylinder hardware, the $P\text{-}V$ loop, piston displacement, clearance, and volumetric efficiency.
> - **Section 3** connects actual intake capacity to Free Air Delivered (FAD) and steady-flow work for polytropic, isentropic, and isothermal paths.
> - **Section 4** defines compressor, adiabatic, and isothermal efficiencies alongside piston speed and mean effective pressure.
> - **Section 5** develops multistage compression with intercooling: work savings, optimum interstage pressures, intercooler heat rejection, and the $T\text{-}s$ diagram.
> - **Section 6** works eight ALCO board problems in full, verified in Python.
> - **Section 7** provides folded self-checks, followed by the 3-Minute Solving Guide and Appendices A to C.

**Sources.** The teaching spine is Capote and Mandawe, *Industrial Plant Engineering*, Chapter 2 *Compressors*, cited as *(Capote & Mandawe, p. II-n)*. The worked problems come from the ALCO board problem book, chapter *Air Compressor*, cited as *(ALCO, Air Compressor No. n, p. n)* using the book's printed page numbers. Derivations and supporting thermodynamic plots not printed in Capote and Mandawe follow standard thermodynamics *(standard textbook result)*.

**How to read this pack.** Nearly every board calculation reduces to four governing lines: piston displacement $V_D = \frac{\pi}{4}D^2LN$, clearance volumetric efficiency $\eta_v = 1 + c - c(P_2/P_1)^{1/n}$, steady-flow work $W = \frac{nP_1V_1}{n-1}\left[(P_2/P_1)^{(n-1)/n} - 1\right]$, and for two stages the intercooler pressure $P_x = \sqrt{P_1P_2}$. Sections 2 to 5 build the physical picture behind each equation before Section 6 applies them to board problems.

**Assumed background.** Thermodynamic derivations of reversible work, centrifugal/axial Euler stages, surge, and choke live in [[Compressors]]. Industrial air pipe schedules, wall thickness, valves, and light-blue pipe identification live in [[Piping Systems]]. Downstream plant air receivers, aftercoolers, dryers, and ring-main headers continue in [[Compressed Air and Industrial Gas Systems]]. The question-bank cross-reference note is [[Compressed air & gas compressors]].

---

## 1. Types of compressors

Walk into an industrial compressor room and you will see an electric motor or diesel driver coupled by V-belts or a direct shaft to a finned or water-jacketed cylinder block (or a rotary screw housing). Ambient air enters through an intake filter-silencer, is squeezed to 6 to 8 bar inside the compression chamber, and pushes past spring-loaded discharge valves into a steel air receiver through light-blue plant piping ([[Piping Systems]]). When a compressor runs beyond its cooling or lubrication limits, discharge valves overheat and coke with carbonized oil, piston rings score the cylinder liner, or condensed moisture slugs the cylinder head.

> [!info] Compressor
> A **compressor** is a machine used to increase the pressure of a gas by decreasing its volume *(Capote & Mandawe, p. II-1)*.

Positive-displacement machines trap a fixed parcel of gas and shrink its volume mechanically so they hold high pressure ratios even at low flow. Dynamic machines accelerate gas continuously with rotating blades and convert kinetic energy into static pressure inside a diffuser; they handle huge flows at lower pressure per stage *(standard textbook result)*. Capote and Mandawe list seven industrial families *(p. II-1)*:

| Type | Size and pressure range given |
|---|---|
| Reciprocating | up to 5000 to 10,000 ft³/min piston displacement; pressures up to 1000 atm; vacuum down to 0.50 in. Hg abs |
| Rotary, without liquid seals | up to 50,000 ft³/min; vacuum not less than 15 in. Hg abs; moderate pressures of 5 to 20 psi |
| Rotary, with liquid seals | up to 5000 ft³/min; vacuum service to 28 in. Hg; positive pressure to 75 psig |
| Centrifugal | 500 to 100,000 ft³/min; up to 150 psi with 10 to 15 stages |
| Axial flow | 2000 to 100,000 ft³/min; 75 psi with a 20 or 25 stage unit |
| Hydraulic jet | vacuum service at 1 to 4 in. Hg abs; 1000 ft³/min at suction conditions |
| Vapor jet | exhauster and blower service, steam as the actuating fluid |

![[comp-06-compressor-families.webp|560]]
*Operating capacity and discharge pressure envelopes of industrial compressor families from Capote & Mandawe, p. II-1.*

> [!tip] Quick fact
> - **Rotary compressors** deliver **large quantities of air at low pressure**; **reciprocating** machines reach the highest pressures.
> - A **centrifugal** compressor raises static pressure in the impeller and diffuser; 10 to 15 stages are needed for 150 psi.
> - Portable construction and mining compressors range from about 1 to 2000 ft³/min and from 0.5 to 500 hp *(board items on portable compressors)*.

Compressed air runs air engines and pneumatic tools (hammers, drills, air hoists), air-blast cleaning, spray painting, air-lift pumping, and process instrumentation *(Capote & Mandawe, p. II-1)*. This pack focuses on the reciprocating air compressor, which anchors the board calculation items; centrifugal, axial, and rotary theory are covered in [[Compressors]].

---

## 2. Single-stage reciprocating compressor

Inside a single-stage reciprocating cylinder, a cast-iron or aluminum piston fitted with compression rings slides up and down inside a bored sleeve, driven by a crankshaft and connecting rod. Spring-loaded plate or reed valves sit in the cylinder head and open automatically whenever cylinder pressure drops slightly below intake pressure or rises slightly above discharge pressure. Because a piston striking the cylinder head at top dead center would shatter the head and valve assembly, a small mechanical gap called **clearance** is always left above the piston crown, along with the volume of the valve ports *(standard textbook result)*.

![[comp-01-reciprocating-pv-clearance.webp|620]]
*P-V diagram of a single-stage reciprocating compressor with clearance. Redrawn after Capote & Mandawe, p. II-2.*

The indicator loop traces four strokes *(Capote & Mandawe, p. II-2)*:

1. **1-2 compression** along $PV^n = C$ with both valves shut.
2. **2-3 delivery** at constant discharge pressure $P_2$ once the discharge valve lifts.
3. **3-4 re-expansion** of the high-pressure gas trapped in the clearance space along the same polytropic curve.
4. **4-1 suction** at constant intake pressure $P_1$ once cylinder pressure drops enough to open the suction valve.

> [!info] Polytropic exponent
> For a polytropic process, $P_1V_1^n = P_2V_2^n$ and $T_2/T_1 = (P_2/P_1)^{(n-1)/n} = (V_1/V_2)^{n-1}$. The exponent is $n = k = 1.4$ for isentropic compression of air and $n = 1$ for isothermal compression *(Capote & Mandawe, p. II-2)*. Water-cooled cylinders keep real compression between those two bounds *(standard textbook result)*.

### 2.1 Piston displacement

The geometric size of a compressor is set by the volume its piston sweeps per unit time.

> [!info] Piston displacement
> **Piston displacement** is the volume swept by the piston as it moves from top dead center to bottom dead center *(Capote & Mandawe, p. II-2)*:
>
> $$V_D = \frac{\pi D^2}{4} L N$$
>
> where $D$ is the cylinder bore, $L$ is the stroke, and $N$ is the rotational speed in rev/s (giving $\text{m}^3/\text{s}$) or rev/min (giving $\text{m}^3/\text{min}$).

For multiple cylinders or double action, multiply $V_D$ by the number of cylinders and working sides *(p. II-3)*. On a **double-acting** cylinder, both sides of the piston compress gas; neglecting the piston rod gives $V_D = 2\left(\frac{\pi D^2}{4}\right)LN$, while accounting for the rod subtracts $\frac{\pi d^2}{4}LN$ on the crank-end side *(p. II-5)*. The ALCO board problems neglect the piston rod unless its diameter $d$ is explicitly given.

> [!tip] Quick fact
> **Piston speed** is $v_p = 2LN$ (distance traveled by the piston per unit time). When a problem gives displacement $V_D$ and piston speed $v_p$, the relation $LN = v_p/2$ yields the bore $D$ directly: ALCO No. 13 obtains $D = 467.19\text{ mm}$ from $0.2\text{ m}^3/\text{s}$ and $140\text{ m/min}$ *(ALCO, Air Compressor No. 13, p. 259)*.

### 2.2 Clearance and volumetric efficiency

At the end of delivery (state 3), high-pressure air remains trapped in the clearance space $V_c$. As the piston reverses downward, the suction valve stays pinned shut by that trapped air until it re-expands from $P_2$ back down to $P_1$ at state 4. Only the remaining portion of the stroke, $V_1' = V_1 - V_4$, draws fresh air from the intake line.

> [!info] Clearance
> **Clearance** is the ratio of clearance volume to piston displacement, $c = V_c / V_D$ *(Capote & Mandawe, p. II-3)*. Typical values in ALCO board problems range from 3 to 10 percent.

> [!info] Volumetric efficiency
> **Volumetric efficiency** is the ratio of actual gas drawn in at intake conditions to the piston displacement *(Capote & Mandawe, p. II-3)*:
>
> $$\eta_v = \frac{V_1'}{V_D} = 1 + c - c\left(\frac{P_2}{P_1}\right)^{1/n}$$
>
> Board problems take the re-expansion exponent equal to the compression exponent $n$.

*Derivation (standard textbook result).* The clearance gas expands from $V_3 = V_c = cV_D$ at pressure $P_2$ to $V_4 = V_c(P_2/P_1)^{1/n}$ at pressure $P_1$. The fresh intake volume is $V_1' = (V_D + V_c) - V_4$. Dividing both sides by $V_D$ produces the clearance volumetric efficiency equation above.

![[comp-05-volumetric-efficiency.webp|560]]
*Clearance volumetric efficiency against pressure ratio for three clearances at n = 1.3. Computed from the clearance formula.*

> [!tip] Quick fact
> - $\eta_v$ **falls as the pressure ratio $P_2/P_1$ rises**, and drops faster at larger clearance $c$. At $P_2/P_1 = 1$, $\eta_v = 100\text{ \%}$.
> - A **single stage stops delivering air** when the re-expanded clearance gas fills the entire stroke ($\eta_v = 0$). High pressure ratios therefore require multistage compression.

### 2.3 Actual volumetric efficiency

Real cylinders deliver less air than the ideal clearance formula predicts because of three physical losses: pressure drop across intake and discharge valves, heating of incoming air by hot cylinder walls, and gas leakage past piston rings *(Capote & Mandawe, p. II-3)*. Board problems model valve throttling by lowering the effective suction pressure inside the cylinder and raising the effective discharge pressure inside it. For example, ALCO No. 32 applies a 5 percent valve drop to 100 kPa suction and 1000 kPa discharge, using $P_1 = 100(1 - 0.05) = 95\text{ kPa}$ and $P_2 = 1000(1 + 0.05) = 1050\text{ kPa}$. With $c = 0.03$ and $n = 1.25$, this reduces $\eta_v = 1 + 0.03 - 0.03(1050/95)^{1/1.25} = 82.50\text{ \%}$, whereas a frictionless ratio of 10 would give $84.07\text{ \%}$ *(ALCO, Air Compressor No. 32, p. 272)*.

---

## 3. Capacity and compression work

Because air density changes with elevation and ambient temperature, a compressor rated solely by cylinder displacement would deliver different masses of air on a cool morning versus a hot, high-altitude plant floor. Engineers therefore separate **compressor capacity** (measured at the intake flange) from **free air capacity** (restated at standard atmospheric conditions).

> [!info] Capacity
> The **capacity** of a compressor is the volume of gas actually delivered, **measured at intake pressure and temperature**: $V_1' = mRT_1/P_1 = \eta_v V_D$ *(Capote & Mandawe, p. II-3)*.

When a problem asks for **free air capacity** (Free Air Delivered, FAD), the delivered mass is restated at the surrounding atmospheric pressure $P_F$ and absolute temperature $T_F$ using the ideal-gas relation $P_FV_F/T_F = P_1V_1/T_1$ *(standard textbook result)*. In ALCO No. 6, $0.2\text{ m}^3/\text{s}$ of air drawn at 98 kPa and $27\ ^\circ\text{C}$ ($300.15\text{ K}$) converts to $0.1914\text{ m}^3/\text{s}$ at 100 kPa and $20\ ^\circ\text{C}$ ($293.15\text{ K}$) *(ALCO, Air Compressor No. 6, p. 256)*.

### 3.1 Work of compression

A reciprocating compressor operates as an open steady-flow machine across intake and discharge headers. Its shaft work equals $-\int V\,dP$, which combines the closed-cylinder compression work $\int P\,dV$ with the flow-work difference $(P_2V_2 - P_1V_1)$ required to push gas into and out of the cylinder. Integrating $PV^n = C$ multiplies the non-flow compression work by $n$ *(standard textbook result)*:

| Process | Work per unit time |
|---|---|
| Polytropic | $W = \dfrac{nP_1V_1}{n-1}\left[\left(\dfrac{P_2}{P_1}\right)^{\frac{n-1}{n}} - 1\right] = \dfrac{n\,mRT_1}{n-1}\left[\left(\dfrac{P_2}{P_1}\right)^{\frac{n-1}{n}} - 1\right]$ |
| Isentropic | $W = \dfrac{kP_1V_1}{k-1}\left[\left(\dfrac{P_2}{P_1}\right)^{\frac{k-1}{k}} - 1\right]$ ($n = k = 1.4$ for air) |
| Isothermal | $W = P_1V_1\ln(P_2/P_1) = mRT_1\ln(P_2/P_1)$ |

*(Capote & Mandawe, pp. II-3, II-4)*. With $P$ in kPa and $V$ in $\text{m}^3/\text{s}$, $W$ comes out in kW. Notice that clearance does **not** change the work required per kilogram of gas delivered, because the clearance gas returns its compression work during re-expansion; clearance only reduces the throughput $V_1 = \eta_v V_D$.

![[comp-07-work-comparison-pv.webp|560]]
*Steady-flow work $\int V\,dP$ between 100 kPa and 700 kPa for isentropic ($n=1.4$), polytropic ($n=1.3$), and isothermal ($n=1.0$) paths.*

> [!tip] Quick fact
> **Isothermal work is the minimum** work between two pressures, **isentropic** work is the maximum reversible work, and **polytropic** work with $1 < n < k$ lies in between. Cylinder water jackets and intercoolers are built specifically to pull $n$ down toward 1.

---

## 4. Efficiencies and mechanical ratings

Mechanical losses in crankshaft bearings, crosshead guides, and piston rings mean the drive motor must supply more brake power ($\text{BP}$) at the shaft than the air receives inside the cylinder. Thermodynamic losses (heat friction, valve throttling, and uncooled temperature rise) then push actual air work above the ideal isentropic and isothermal benchmarks.

> [!info] Efficiencies *(Capote & Mandawe, p. II-4)*
> - **Compressor efficiency** $e_c$ is compressor (air) power divided by shaft brake power: $e_c = W_{\text{comp}} / \text{BP}$.
> - **Adiabatic efficiency** $\eta_{\text{ad}}$ is isentropic work divided by actual fluid work (or divided by input power in board problems).
> - **Isothermal efficiency** $\eta_{\text{iso}}$ is isothermal work divided by actual input power.
> - **Ideal indicated power** is $P_i = P_m V_D$, where $P_m$ is the mean effective pressure.

Geometrically, **mean effective pressure** $P_m = W/V_D$ is the height of a constant-pressure rectangle of width $V_D$ whose area equals the net work of the $P\text{-}V$ loop. Physically, **piston speed** $v_p = 2LN$ caps the mechanical wear rate of piston rings and inertia loads on the connecting rod.

![[comp-08-mep-efficiency-chain.webp|620]]
*Left: mean effective pressure $P_m$ rectangle equivalent to the $P\text{-}V$ loop area. Right: power conversion chain from shaft brake power to isothermal work.*

In ALCO No. 9, 100 kW of compressor power at $15\text{ m}^3/\text{min}$ ($0.25\text{ m}^3/\text{s}$) yields $P_m = 100/0.25 = 400\text{ kPa}$ *(ALCO, Air Compressor No. 9, p. 257)*. In ALCO No. 3, a 10 hp motor at 75 percent compressor efficiency delivers $0.75 \times 10 \times 0.746 = 5.595\text{ kW}$ of air work *(ALCO, Air Compressor No. 3, p. 254)*.

> [!tip] Quick fact
> - Because isothermal work is always less than isentropic work for the same pressure ratio, **$\eta_{\text{iso}} < \eta_{\text{ad}}$** for any compressor.
> - In ALCO board problems, 1 mechanical horsepower converts to **$0.746\text{ kW}$**.

---

## 5. Multistage compression and intercooling

Compressing atmospheric air to 800 kPa or higher in a single cylinder creates two physical failures: discharge temperatures climb past $250\ ^\circ\text{C}$ (vaporizing and coking lubricating oil onto valve seats, risking an oil-vapor fire), and clearance re-expansion shrinks $\eta_v$ toward zero. **Multistaging** splits the overall pressure ratio across two or more cylinders in series, passing the air through a water-cooled or air-cooled **intercooler** between stages so it enters the next cylinder cool and dense *(standard textbook result)*.

![[comp-02-two-stage-line-diagram.webp|700]]
*Two-stage compressor with one intercooler. Redrawn after Capote & Mandawe, p. II-5.*

### 5.1 Two stages

With **perfect intercooling**, the intercooler cools the gas completely back to the first-stage inlet temperature ($T_3 = T_1$) at constant interstage pressure $P_x$. Minimizing total two-stage work with respect to $P_x$ forces equal pressure ratios across both cylinders ($P_x/P_1 = P_2/P_x$), which makes $P_x$ the geometric mean of the suction and final discharge pressures *(Capote & Mandawe, p. II-6)*:

> [!info] Intercooler pressure and work (two stages)
> $$P_x = \sqrt{P_1 P_2}$$
>
> $$W = \frac{2nP_1V_1}{n-1}\left[\left(\frac{P_x}{P_1}\right)^{\frac{n-1}{n}} - 1\right]$$

*(Capote & Mandawe, p. II-5)*. Both $P_1$ and $P_2$ must be **absolute pressures** before taking the square root. In ALCO No. 11, suction at 14 psia and discharge at 130 psig ($144.7\text{ psia}$) give $P_x = \sqrt{14 \times 144.7} = 45.01\text{ psia} = 208.9\text{ kPag}$ *(ALCO, Air Compressor No. 11, p. 258)*. In ALCO No. 12, $P_x = 3\text{ kg/cm}^2$ and $P_1 = 1\text{ kg/cm}^2$ give $P_2 = P_x^2/P_1 = 9\text{ kg/cm}^2$ *(ALCO, Air Compressor No. 12, p. 258)*.

![[comp-03-two-stage-pv-intercooling.webp|620]]
*Two-stage compression with ideal intercooling compared against single-stage compression over the same pressure ratio of 9 at n = 1.3; the shaded region is the work saved.*

*Why work is saved (standard textbook result).* Cooling the gas at constant pressure $P_x$ from $T_x$ back to $T_1$ shrinks its specific volume from $V_2$ to $V_3$ along the isothermal baseline. The high-pressure cylinder then compresses a smaller volume through the upper pressure step so the shaded work area in the $P\text{-}V$ diagram is saved.

### 5.2 Intercooler heat

> [!info] Heat rejected in the intercooler *(Capote & Mandawe, p. II-6)*
> $$Q = m\,c_p\,(T_x - T_1), \qquad T_x = T_1\left(\frac{P_x}{P_1}\right)^{\frac{n-1}{n}}$$
>
> Capote & Mandawe use $c_p = 1.0\text{ kJ/(kg}\cdot\text{K)}$ for air. Cooling water absorbs this heat via $Q = \dot{m}_w c_{pw}\Delta T_w$.

![[comp-04-ts-two-stage.webp|620]]
*T-s diagram of an intercooled two-stage compressor (n = 1.3, total pressure ratio 9). 1-2 first stage, 2-3 constant-pressure intercooling, 3-4 second stage.*

On the $T\text{-}s$ plane, constant-pressure intercooling along 2-3 drops the gas back to $T_1$, keeping the final discharge temperature $T_4$ well below the single-stage exit temperature *(standard textbook result)*.

### 5.3 Three and more stages

![[comp-09-three-stage-schematic.webp|720]]
*Three-stage compressor with LP, IP, and HP cylinders and two water-cooled intercoolers. Redrawn after Capote & Mandawe, pp. II-6 to II-7.*

For **three stages** with perfect intercooling *(Capote & Mandawe, p. II-7)*:

- Intermediate pressures: $P_x = \sqrt[3]{P_1^2 P_6}$ and $P_y = \sqrt[3]{P_1 P_6^2}$ so that $P_x/P_1 = P_y/P_x = P_6/P_y$.
- Total work: $W = \dfrac{3nP_1V_1}{n-1}\left[\left(\dfrac{P_x}{P_1}\right)^{\frac{n-1}{n}} - 1\right]$; total intercooler heat is $2mc_p(T_x - T_1)$ across two identical intercoolers.

For **$s$ stages** from $P_1$ to $P_f$: the per-stage pressure ratio is $r = (P_f/P_1)^{1/s}$, the first interstage pressure is $P_x = \sqrt[s]{P_1^{\,s-1}P_f}$, and total work is $W = \dfrac{s\,nP_1V_1}{n-1}\left[r^{(n-1)/n} - 1\right]$. For example, compressing from 100 kPa to 1300 kPa in three stages gives $P_x = \sqrt[3]{100^2 \times 1300} = 235.13\text{ kPa}$.

> [!tip] Quick fact
> - **Equal pressure ratio per stage** gives minimum total work and equal work per stage when intercooling is perfect.
> - The **aftercooler** downstream of the final stage condenses moisture out of the hot discharge air before it enters the receiver ([[Compressed Air and Industrial Gas Systems]]).

---

## 6. Worked examples

All numbers below are verified in Python; where a source book's printed answer differs due to intermediate rounding, the exact value is shown and the difference is footnoted.

> [!example] Worked Example 1. Volumetric efficiency and suction volume (ALCO Air Compressor No. 4)
> Air at 98 kPa and $27\ ^\circ\text{C}$ is delivered at 400 kPa. Bore is 355 mm, stroke 381 mm, clearance 5 percent, speed 300 rpm. Find the volume of air at suction. *(ALCO, Air Compressor No. 4, p. 254)*
>
> **Basis.** Single-acting cylinder (unstated); isentropic exponent $n = 1.4$.
>
> **1. Volumetric efficiency**
>
> $$\eta_v = 1 + c - c\left(\frac{P_2}{P_1}\right)^{1/n}$$
>
> $$\eta_v = 1 + 0.05 - 0.05\left(\frac{400\text{ kPa}}{98\text{ kPa}}\right)^{1/1.4} = 0.9135$$
>
> **2. Piston displacement**
>
> $$V_D = \frac{\pi}{4}D^2 L N$$
>
> $$V_D = \frac{\pi}{4}(0.355\text{ m})^2(0.381\text{ m})\left(\frac{300}{60}\text{ rev/s}\right) = 0.18856\text{ m}^3/\text{s}$$
>
> **3. Suction volume**
>
> $$V_1 = \eta_v V_D$$
>
> $$V_1 = 0.9135(0.18856\text{ m}^3/\text{s}) = 0.17224\text{ m}^3/\text{s} = 620.1\text{ m}^3/\text{h}$$
>
> > [!success] Answer
> > About **620 m³/h** (choice C).[^ex4]

> [!example] Worked Example 2. Clearance from measured delivery (ALCO Air Compressor No. 21)
> A double-acting compressor has a displacement of $0.358\text{ m}^3/\text{s}$ at 150 rpm and delivers gas from 101.325 kPa and 300 K to 675 kPa at $0.166\text{ m}^3/\text{s}$ with $n = 1.33$. Find the percent clearance. *(ALCO, Air Compressor No. 21, p. 266)*
>
> **Basis.** Same polytropic exponent $n = 1.33$ for compression and re-expansion; piston rod neglected.
>
> **1. Volumetric efficiency from measured delivery**
>
> $$\eta_v = \frac{V_1}{V_D} = \frac{0.166\text{ m}^3/\text{s}}{0.358\text{ m}^3/\text{s}} = 0.4637$$
>
> **2. Solve the clearance equation for $c$**
>
> $$c = \frac{1 - \eta_v}{(P_2/P_1)^{1/n} - 1}$$
>
> $$c = \frac{1 - 0.4637}{(675\text{ kPa}/101.325\text{ kPa})^{1/1.33} - 1} = \frac{0.5363}{4.1618 - 1} = 0.1696$$
>
> > [!success] Answer
> > Clearance is **16.96 percent** (choice A). Related item No. 22 sets bore equal to stroke: $0.358 = 2(\pi/4)D^3(150/60)$ gives $D = 450\text{ mm}$ *(p. 265)*.

> [!example] Worked Example 3. Power saved by two stages (ALCO Air Compressor No. 5)
> A compressor takes $0.25\text{ m}^3/\text{s}$ at 97 kPa and discharges at 650 kPa with $n = 1.4$. How much power is saved by using two stages with perfect intercooling? *(ALCO, Air Compressor No. 5, p. 255)*
>
> **Basis.** Ideal two-stage compression ($P_x = \sqrt{P_1P_2}$, $T_3 = T_1$).
>
> **1. Single-stage power**
>
> $$W_1 = \frac{nP_1V_1}{n-1}\left[\left(\frac{P_2}{P_1}\right)^{\frac{n-1}{n}} - 1\right]$$
>
> $$W_1 = \frac{1.4(97\text{ kPa})(0.25\text{ m}^3/\text{s})}{0.4}\left[\left(\frac{650\text{ kPa}}{97\text{ kPa}}\right)^{0.4/1.4} - 1\right] = 61.28\text{ kW}$$
>
> **2. Two-stage intercooler pressure and power**
>
> $$P_x = \sqrt{P_1 P_2} = \sqrt{(97\text{ kPa})(650\text{ kPa})} = 251.10\text{ kPa}$$
>
> $$W_2 = \frac{2(1.4)(97\text{ kPa})(0.25\text{ m}^3/\text{s})}{0.4}\left[\left(\frac{251.10\text{ kPa}}{97\text{ kPa}}\right)^{0.4/1.4} - 1\right] = 53.01\text{ kW}$$
>
> **3. Power saved**
>
> $$\Delta W = W_1 - W_2 = 61.28\text{ kW} - 53.01\text{ kW} = 8.28\text{ kW}$$
>
> > [!success] Answer
> > About **8.27 kW** (choice A); the 0.01 kW difference comes from the book rounding $W_2$ to 53 kW. Item No. 26 ($8.5\text{ m}^3/\text{min}$, 98.56 to 985.6 kPa, $n = 1.3$) saves $5.60\text{ kW}$ by the same steps *(p. 268)*.

> [!example] Worked Example 4. Exponent from the intercooler temperature (ALCO Air Compressor No. 15)
> Air at 100 kPa and $22\ ^\circ\text{C}$ is delivered by a two-stage compressor at 690 kPa. The air enters the intercooler at $105\ ^\circ\text{C}$. Find $n$. *(ALCO, Air Compressor No. 15, p. 260)*
>
> **Basis.** Optimum intercooler pressure $P_x = \sqrt{P_1 P_2}$; absolute temperatures $T_1 = 295\text{ K}$, $T_x = 378\text{ K}$.
>
> **1. Intercooler pressure**
>
> $$P_x = \sqrt{(100\text{ kPa})(690\text{ kPa})} = 262.68\text{ kPa}$$
>
> **2. Temperature-pressure relation**
>
> $$\frac{T_x}{T_1} = \left(\frac{P_x}{P_1}\right)^{\frac{n-1}{n}} \implies \frac{378\text{ K}}{295\text{ K}} = 1.2814 = \left(\frac{262.68\text{ kPa}}{100\text{ kPa}}\right)^{\frac{n-1}{n}}$$
>
> **3. Solve for $n$**
>
> $$\frac{n-1}{n} = \frac{\ln 1.2814}{\ln 2.6268} = 0.2567 \implies n = \frac{1}{1 - 0.2567} = 1.345$$
>
> > [!success] Answer
> > **$n = 1.345$** (choice C).

> [!example] Worked Example 5. Intercooler heat (ALCO Air Compressor No. 28)
> A two-stage compressor receives $0.50\text{ kg/s}$ of air at 120 kPa and 300 K and delivers it at 7 MPa. Find the heat transferred in the intercooler assuming isentropic compression, $c_p = 1.0\text{ kJ/(kg}\cdot\text{K)}$, and perfect intercooling. *(ALCO, Air Compressor No. 28, pp. 269-270)*
>
> **Basis.** Equal stage pressure ratios; $k = 1.4$; book convention $c_p = 1.0\text{ kJ/(kg}\cdot\text{K)}$.
>
> **1. Intercooler pressure**
>
> $$P_x = \sqrt{(120\text{ kPa})(7000\text{ kPa})} = 916.52\text{ kPa}$$
>
> **2. Temperature entering the intercooler**
>
> $$T_x = T_1\left(\frac{P_x}{P_1}\right)^{\frac{k-1}{k}} = (300\text{ K})\left(\frac{916.52\text{ kPa}}{120\text{ kPa}}\right)^{0.4/1.4} = 536.28\text{ K}$$
>
> **3. Intercooler heat rejection**
>
> $$Q = \dot{m}\,c_p\,(T_x - T_1) = (0.50\text{ kg/s})(1.0\text{ kJ/kg}\cdot\text{K})(536.28\text{ K} - 300\text{ K}) = 118.14\text{ kW}$$
>
> > [!success] Answer
> > **118.14 kW** (choice A). Using $c_p = 1.005\text{ kJ/(kg}\cdot\text{K)}$ gives 118.73 kW.

> [!example] Worked Example 6. Adiabatic and isothermal efficiency (ALCO Air Compressor Nos. 29 and 30)
> A motor draws 37.3 kW while driving a compressor that handles $0.189\text{ m}^3/\text{s}$ at 101.4 kPa and 300 K and discharges at 377.1 kPa. Find the adiabatic and isothermal efficiencies. *(ALCO, Air Compressor No. 29, p. 270; No. 30, pp. 270-271)*
>
> **Basis.** Input power $W_{\text{in}} = 37.3\text{ kW}$; $k = 1.4$ for isentropic reference.
>
> **1. Isentropic work and adiabatic efficiency**
>
> $$W_s = \frac{kP_1V_1}{k-1}\left[\left(\frac{P_2}{P_1}\right)^{\frac{k-1}{k}} - 1\right]$$
>
> $$W_s = \frac{1.4(101.4\text{ kPa})(0.189\text{ m}^3/\text{s})}{0.4}\left[\left(\frac{377.1\text{ kPa}}{101.4\text{ kPa}}\right)^{0.4/1.4} - 1\right] = 30.55\text{ kW}$$
>
> $$\eta_{\text{ad}} = \frac{W_s}{W_{\text{in}}} = \frac{30.55\text{ kW}}{37.3\text{ kW}} = 81.89\text{ \%}$$
>
> **2. Isothermal work and isothermal efficiency**
>
> $$W_{\text{iso}} = P_1 V_1 \ln\left(\frac{P_2}{P_1}\right) = (101.4\text{ kPa})(0.189\text{ m}^3/\text{s})\ln\left(\frac{377.1\text{ kPa}}{101.4\text{ kPa}}\right) = 25.17\text{ kW}$$
>
> $$\eta_{\text{iso}} = \frac{W_{\text{iso}}}{W_{\text{in}}} = \frac{25.17\text{ kW}}{37.3\text{ kW}} = 67.48\text{ \%}$$
>
> > [!success] Answer
> > Adiabatic efficiency **81.89 percent** (choice C); isothermal efficiency **67.48 percent** (choice D).

> [!example] Worked Example 7. Two-stage compression efficiency (ALCO Air Compressor No. 25, ME Board Apr. 1991)
> A two-stage compressor has a first-stage displacement of $94,390\text{ cm}^3/\text{s}$, motor output 35 hp, intake $22\ ^\circ\text{C}$ and 14.5 psia, volumetric efficiency 85 percent, and mechanical efficiency 95 percent. Intercooler pressure is 30 psig, air enters and leaves the intercooler at $105\ ^\circ\text{C}$ and $44\ ^\circ\text{C}$, and final pressure is 100 psig. Find the compression efficiency. *(ALCO, Air Compressor No. 25, pp. 266-268)*
>
> ![[comp-10-alco25-two-stage-balance.webp|720]]
> *State points and power balance for Worked Example 7 showing imperfect intercooling ($44\ ^\circ\text{C}$ versus $22\ ^\circ\text{C}$).*
>
> **Basis.** Imperfect intercooling ($T_3 = 317\text{ K} \neq T_1 = 295\text{ K}$); $R = 0.287\text{ kJ/(kg}\cdot\text{K)}$; $14.7\text{ psi} = 101.325\text{ kPa}$; $1\text{ hp} = 0.746\text{ kW}$.
>
> **1. Absolute pressures and mass flow**
>
> $$P_1 = 14.5\left(\frac{101.325}{14.7}\right) = 99.95\text{ kPa}, \quad P_x = (30 + 14.7)\left(\frac{101.325}{14.7}\right) = 308.11\text{ kPa}, \quad P_2 = (100 + 14.7)\left(\frac{101.325}{14.7}\right) = 790.61\text{ kPa}$$
>
> $$V_1 = 0.85(0.09439\text{ m}^3/\text{s}) = 0.08023\text{ m}^3/\text{s}$$
>
> $$\dot{m} = \frac{P_1 V_1}{R T_1} = \frac{(99.95\text{ kPa})(0.08023\text{ m}^3/\text{s})}{(0.287\text{ kJ/kg}\cdot\text{K})(295\text{ K})} = 0.09471\text{ kg/s}$$
>
> **2. Polytropic exponent from the first stage**
>
> $$\frac{T_x}{T_1} = \left(\frac{P_x}{P_1}\right)^{\frac{n-1}{n}} \implies \frac{378\text{ K}}{295\text{ K}} = \left(\frac{308.11\text{ kPa}}{99.95\text{ kPa}}\right)^{\frac{n-1}{n}} \implies n = 1.2824$$
>
> **3. Stage powers** (second stage starts at $44\ ^\circ\text{C} = 317\text{ K}$)
>
> $$W_1 = \frac{n\dot{m}RT_1}{n-1}\left[\left(\frac{P_x}{P_1}\right)^{\frac{n-1}{n}} - 1\right] = \frac{1.2824(0.09471)(0.287)(295)}{0.2824}\left[\left(\frac{308.11}{99.95}\right)^{0.2824/1.2824} - 1\right] = 10.25\text{ kW}$$
>
> $$W_2 = \frac{n\dot{m}RT_3}{n-1}\left[\left(\frac{P_2}{P_x}\right)^{\frac{n-1}{n}} - 1\right] = \frac{1.2824(0.09471)(0.287)(317)}{0.2824}\left[\left(\frac{790.61}{308.11}\right)^{0.2824/1.2824} - 1\right] = 9.02\text{ kW}$$
>
> **4. Compression efficiency**
>
> $$e_c = \frac{W_1 + W_2}{\text{BP} \cdot \eta_m} = \frac{10.25\text{ kW} + 9.02\text{ kW}}{35(0.746\text{ kW})(0.95)} = \frac{19.27\text{ kW}}{24.80\text{ kW}} = 77.7\text{ \%}$$
>
> > [!success] Answer
> > About **77.6 percent** (choice A).[^ex25]

> [!example] Worked Example 8. Intercooler water failure (ALCO Air Compressor No. 35, ME Board Apr. 1998)
> A two-stage compressor works between 98.6 kPa and 1.103 MPa while the low-pressure piston sweeps $0.142\text{ m}^3$. When cooling water to the intercooler fails, air enters the high-pressure cylinder without cooling. With $PV^{1.2} = C$, find the percentage increase in power. *(ALCO, Air Compressor No. 35, pp. 274-275)*
>
> **Basis.** Without intercooling, the two cylinders compress along one continuous polytropic curve ($n = 1.2$).
>
> **1. Work with a working intercooler**
>
> $$P_x = \sqrt{(98.6\text{ kPa})(1103\text{ kPa})} = 329.78\text{ kPa}$$
>
> $$W_2 = \frac{2(1.2)(98.6\text{ kPa})(0.142\text{ m}^3)}{0.2}\left[\left(\frac{329.78\text{ kPa}}{98.6\text{ kPa}}\right)^{0.2/1.2} - 1\right] = 37.45\text{ kJ}$$
>
> **2. Work without intercooling (single continuous stage)**
>
> $$W_1 = \frac{1.2(98.6\text{ kPa})(0.142\text{ m}^3)}{0.2}\left[\left(\frac{1103\text{ kPa}}{98.6\text{ kPa}}\right)^{0.2/1.2} - 1\right] = 41.62\text{ kJ}$$
>
> **3. Percentage increase**
>
> $$\frac{W_1 - W_2}{W_2} = \frac{41.62\text{ kJ} - 37.45\text{ kJ}}{37.45\text{ kJ}} = 11.15\text{ \%}$$
>
> > [!success] Answer
> > About **11 percent** (choice C).

---

## 7. Self-checks

> [!question]- 1. Why does clearance reduce capacity but not the work per kilogram of air delivered?
> > [!success]- Answer
> > Compressed gas trapped in the clearance space re-expands against the piston and returns its work on the return stroke. Only the fresh intake volume drops, through $\eta_v$.

> [!question]- 2. Why must $P_1$ and $P_2$ be absolute pressures in $P_x = \sqrt{P_1P_2}$?
> > [!success]- Answer
> > The equal-pressure-ratio condition $P_x/P_1 = P_2/P_x$ holds only for absolute pressures. Convert gauge readings to absolute first, take the geometric mean, and subtract atmospheric pressure if the answer is requested in gauge units (ALCO No. 11).

> [!question]- 3. Why does intercooling save work?
> > [!success]- Answer
> > Cooling the compressed gas back to $T_1$ at constant interstage pressure shrinks its specific volume, so the high-pressure cylinder compresses a denser, smaller-volume stream through the second pressure rise.

> [!question]- 4. What happens to the power if the intercooler water fails?
> > [!success]- Answer
> > Air enters the high-pressure cylinder hot, turning the two-stage compression into a single continuous polytropic curve and raising the required work (about 11 percent in ALCO No. 35).

> [!question]- 5. A problem gives a displacement in $\text{m}^3/\text{s}$ and a piston speed in $\text{m/min}$. How do you find the bore?
> > [!success]- Answer
> > Set $LN = v_p/2$ in consistent units ($\text{m/s}$), then solve $V_D = \frac{\pi}{4}D^2(LN)$ for $D$ (ALCO No. 13).

> [!question]- 6. What is the difference between capacity and free air capacity?
> > [!success]- Answer
> > Capacity is the actual volume rate measured at intake flange pressure and temperature ($V_1 = \eta_v V_D$); free air capacity restates that same mass flow at surrounding atmospheric conditions via $P_FV_F/T_F = P_1V_1/T_1$.

---

## Board-Exam Solving Guide (Under 3 Minutes)

**Pattern 1. Displacement, speed, bore, and stroke**

**Spot it.** Givens mention "bore and stroke", "rpm", "piston displacement", or "piston speed".

**3-Minute Steps.** 1) Compute $V_D = \frac{\pi}{4}D^2LN$ with $N$ in rev/s for $\text{m}^3/\text{s}$. 2) Multiply by 2 if double acting (and subtract $\frac{\pi}{4}d^2LN$ only if rod diameter $d$ is given). 3) Use $v_p = 2LN$ to substitute $LN = v_p/2$ when piston speed is given. 4) Set $L = D$ when "square" or "bore equals stroke" is stated.

**Traps & conventions.** Unstated action means single acting; watch $\text{ft}^3/\text{min}$ versus $\text{m}^3/\text{h}$; multistage cylinders have separate displacements (ALCO No. 23).

**Sanity check.** A 355 mm by 381 mm single-acting cylinder at 300 rpm sweeps $0.1886\text{ m}^3/\text{s}$.

**Pattern 2. Volumetric efficiency, capacity, and clearance**

**Spot it.** Givens include "clearance", "volumetric efficiency", "volume of air at suction", or "capacity".

**3-Minute Steps.** 1) Evaluate $\eta_v = 1 + c - c(P_2/P_1)^{1/n}$. 2) Find suction capacity $V_1 = \eta_v V_D$. 3) If solving for clearance from measured $V_1$, compute $c = (1 - \eta_v)/[(P_2/P_1)^{1/n} - 1]$. 4) Apply valve pressure drop only when explicitly stated.

**Traps & conventions.** Use $n = 1.4$ for re-expansion unless told otherwise; keep $c$ and $\eta_v$ consistently in decimals or percent.

**Sanity check.** $\eta_v$ must be below 1 and must drop as $P_2/P_1$ increases.

**Pattern 3. Compressor power and free air**

**Spot it.** Question asks for "compressor power", "kW", or "free air capacity".

**3-Minute Steps.** 1) Compute $W = \frac{nP_1V_1}{n-1}[(P_2/P_1)^{(n-1)/n} - 1]$ using the actual intake rate $V_1$. 2) Convert to free air via $P_FV_F/T_F = P_1V_1/T_1$. 3) Use $W = P_1V_1\ln(P_2/P_1)$ when isothermal.

**Traps & conventions.** Always feed actual intake $V_1 = \eta_v V_D$ (rather than $V_D$) into the work formula, and convert temperatures to Kelvin or Rankine.

**Sanity check.** Isothermal work is always less than polytropic work, which is less than isentropic work.

**Pattern 4. Staging and intercooling**

**Spot it.** Question states "two-stage", "intercooler pressure", "power saved", or "heat rejected in the intercooler".

**3-Minute Steps.** 1) Find $P_x = \sqrt{P_1P_2}$ using absolute pressures. 2) Compute two-stage work $W_2 = \frac{2nP_1V_1}{n-1}[(P_x/P_1)^{(n-1)/n} - 1]$. 3) Subtract from single-stage work to get power saved. 4) Compute $T_x = T_1(P_x/P_1)^{(n-1)/n}$ and $Q = mc_p(T_x - T_1)$. 5) For $s$ stages, use $r = (P_f/P_1)^{1/s}$.

**Traps & conventions.** Convert gauge pressures to absolute before taking $\sqrt{P_1P_2}$; convert psi to kPa with $101.325/14.7$; Capote & Mandawe use $c_p = 1.0\text{ kJ/(kg}\cdot\text{K)}$.

**Sanity check.** Two-stage power savings are typically 10 to 15 percent of single-stage power (13.5 percent in ALCO No. 5).

**Pattern 5. Efficiencies and heat balance**

**Spot it.** Question asks for "adiabatic efficiency", "isothermal efficiency", "motor power", or "heat loss".

**3-Minute Steps.** 1) Compute the ideal isentropic or isothermal work from Pattern 3. 2) Divide by the actual input power (motor or brake kW). 3) Find jacket or heat loss as input power minus air power.

**Traps & conventions.** Convert hp to kW using $0.746$, and apply mechanical efficiency $\eta_m$ between motor output and shaft power when both are stated.

**Sanity check.** Efficiencies stay below 100 percent, with $\eta_{\text{iso}} < \eta_{\text{ad}}$.

---

## Appendix A. Formula sheet

| Quantity | Formula |
|---|---|
| Displacement, single acting | $V_D = \frac{\pi}{4}D^2LN$ |
| Displacement, double acting | $V_D = 2\cdot\frac{\pi}{4}D^2LN$ (rod neglected) |
| Piston speed | $v_p = 2LN$ |
| Clearance | $c = V_c/V_D$ |
| Volumetric efficiency | $\eta_v = V_1/V_D = 1 + c - c(P_2/P_1)^{1/n}$ |
| Free air | $P_FV_F/T_F = P_1V_1/T_1$ |
| Polytropic work | $W = \frac{nP_1V_1}{n-1}\left[(P_2/P_1)^{(n-1)/n} - 1\right]$ |
| Isothermal work | $W = P_1V_1\ln(P_2/P_1)$ |
| Mean effective pressure | $P_m = W/V_D$ |
| Two-stage work | $W = \frac{2nP_1V_1}{n-1}\left[(P_x/P_1)^{(n-1)/n} - 1\right]$, $P_x = \sqrt{P_1P_2}$ |
| Three stages | $P_x = \sqrt[3]{P_1^2P_6}$, $P_y = \sqrt[3]{P_1P_6^2}$ |
| $s$ stages | $r = (P_f/P_1)^{1/s}$, $W = \frac{snP_1V_1}{n-1}\left[r^{(n-1)/n} - 1\right]$ |
| Intercooler heat | $Q = mc_p(T_x - T_1)$, $T_x = T_1(P_x/P_1)^{(n-1)/n}$ |
| Exponent from temperatures | $\frac{n-1}{n} = \ln(T_2/T_1)/\ln(P_2/P_1)$ |
| Efficiencies | $e_c = W/\text{BP}$; $\eta_{\text{ad}} = W_s/W_{\text{in}}$; $\eta_{\text{iso}} = W_{\text{iso}}/W_{\text{in}}$ |

---

## Appendix B. Board traps

1. **Single or double acting:** unstated means single acting; piston-speed items (ALCO No. 13) use $V_D = \frac{\pi}{4}D^2LN$ with $v_p = 2LN$.
2. **Absolute pressure** in $\sqrt{P_1P_2}$: convert gauge pressures to absolute before taking the square root, then subtract atmospheric pressure if gauge output is requested (ALCO No. 11).
3. **Exponent for expansion** equals the compression exponent unless stated otherwise (ALCO Nos. 19, 20, 21, 24).
4. **Valve pressure drop:** only problems that explicitly state a drop (ALCO Nos. 19, 32) lower $P_1$ and raise $P_2$ inside the cylinder.
5. **Free air reference:** the book uses 100 kPa and $20\ ^\circ\text{C}$ in Nos. 6 and 20, 101.325 kPa and $21.11\ ^\circ\text{C}$ ($70\ ^\circ\text{F}$) in No. 24, and a standard density of $1.2\text{ kg/m}^3$ in No. 14; foreign textbooks often use 101.325 kPa and $15\ ^\circ\text{C}$. Always read the problem's stated ambient state.
6. **$c_p$ and $k$:** the book uses $c_p = 1.0\text{ kJ/(kg}\cdot\text{K)}$ and $k = 1.4$, versus $1.005\text{ kJ/(kg}\cdot\text{K)}$ and temperature-variable $k$ in Cengel & Boles; differences appear in the third digit.
7. **Intercooler heat:** $T_x$ is the first-stage exit temperature; perfect intercooling assumes air leaves the intercooler at $T_1$.
8. **Jacket heat (ALCO No. 34):** the book adds jacket water heat (0.076 kW) to polytropic work to obtain 26.163 kW. Because polytropic work already accounts for wall heat transfer, the shaft work is 26.09 kW; the multiple-choice key follows the book.
9. **ALCO No. 27** calls 0.85 the "volumetric efficiency on an isothermal basis" and divides isothermal work by $0.85 \times 0.90$; treat that 0.85 factor as an isothermal efficiency.
10. **ALCO No. 36** (isentropic work, 100 to 413 kPa, $16\ ^\circ\text{C}$) yields $-145\text{ kJ/kg}$, which matches none of the printed choices as the book notes *(p. 275)*.
11. **Units in choices:** No. 24 prints $\text{m}^3/\text{h}$ where the numerical answer is $\text{m}^3/\text{min}$ (5.0); No. 22 sets bore equal to stroke.
12. **Brayton cycle:** intercooling lowers compressor work so net work increases, but heat added in the combustor also increases ([[Gas Power Cycles]]).

---

## Appendix C. Source index

Capote and Mandawe, *Industrial Plant Engineering*, Chapter 2. Printed page numbers are the book's own (II-n); the PDF is two pages per sheet.

| Printed page | Book content | Pack section |
|---|---|---|
| II-1 | Compressor definition, types, air compressor uses | 1 |
| II-2 to II-3 | Single-stage reciprocating compressor: P-V diagram, displacement, volumetric efficiency, capacity | 2 |
| II-3 to II-4 | Compressor work, efficiencies, piston speed, indicated power | 3, 4 |
| II-5 | Double-acting displacement; two-stage compressor | 2, 5 |
| II-6 to II-7 | Intercooler pressure and heat; three-stage and multistage formulas | 5 |

ALCO *Air Compressor* chapter (printed pages; PDF sheets 131 to 141 carry two printed pages each).

| Printed page | Items | Pack section |
|---|---|---|
| 254-255 | Nos. 3, 4, 5 | 4, 6 (Examples 1, 3) |
| 256-257 | Nos. 6 to 10 | 2, 3, 4 |
| 258-259 | Nos. 11 to 14 | 2, 5 |
| 260-261 | Nos. 15 to 17 | 6 (Example 4) |
| 261-263 | Nos. 18 to 20 | 3 |
| 264-266 | Nos. 21 to 24 | 6 (Example 2) |
| 266-268 | Nos. 25, 26 | 6 (Example 7) |
| 269-271 | Nos. 27 to 31 | 6 (Examples 5, 6) |
| 272-275 | Nos. 32 to 36 | 2, 6 (Example 8) |

Figures in `Images/` (all converted or generated in `.webp` format):

| Figure file | Source / basis | Pack section |
|---|---|---|
| `comp-06-compressor-families.webp` | Plotted from Capote & Mandawe p. II-1 table | 1 |
| `comp-01-reciprocating-pv-clearance.webp` | Redrawn after Capote & Mandawe p. II-2 | 2 |
| `comp-05-volumetric-efficiency.webp` | Computed from $\eta_v = 1 + c - c(P_2/P_1)^{1/n}$ | 2.2 |
| `comp-07-work-comparison-pv.webp` | Computed steady-flow $\int V\,dP$ curves | 3.1 |
| `comp-08-mep-efficiency-chain.webp` | Computed MEP loop and power chain | 4 |
| `comp-02-two-stage-line-diagram.webp` | Redrawn after Capote & Mandawe p. II-5 | 5 |
| `comp-03-two-stage-pv-intercooling.webp` | Computed two-stage vs. single-stage $P\text{-}V$ | 5.1 |
| `comp-04-ts-two-stage.webp` | Computed two-stage $T\text{-}s$ diagram | 5.2 |
| `comp-09-three-stage-schematic.webp` | Redrawn after Capote & Mandawe pp. II-6 to II-7 | 5.3 |
| `comp-10-alco25-two-stage-balance.webp` | State-point diagram for ALCO No. 25 | 6 (Example 7) |

[^ex4]: The book rounds $\eta_v$ to 0.913 and prints 619.75 m³/h; unrounded the value is 620.06 m³/h. Both round to the same choice.
[^ex25]: The book prints 8.956 kW for the second stage and an efficiency of 77.41 percent. With $n$ = 1.2824 the second-stage work is 9.02 kW, and the efficiency is 77.7 percent (77.6 percent with $n$ rounded to 1.28), which is the printed choice A, 77.60 percent.
