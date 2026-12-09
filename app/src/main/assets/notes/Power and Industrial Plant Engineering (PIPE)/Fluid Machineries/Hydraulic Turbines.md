---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Fluid Machineries
topic: "Hydraulic turbines"
subtopic:
  - Pelton wheels
  - Reaction turbines
  - "Head, power & specific speed"
  - "Turbine types & selection"
concepts:
  - impulse and reaction turbines; Pelton, Turgo, cross-flow, Francis, propeller, Kaplan
  - net head, hydraulic, volumetric, mechanical and overall efficiency
  - Euler turbine equation, velocity triangles, degree of reaction
  - Pelton jet velocity, bucket speed ratio, deflection angle, bucket efficiency, wheel diameter, number of jets
  - Francis guide-vane angle and flow area; Kaplan hub-to-tip blade twist
  - specific speed (English, metric, dimensionless), unit quantities, model laws, turbine selection
  - draft tube efficiency, Thoma cavitation factor, setting above tailwater
  - runaway speed, governing, water hammer
sources:
  - "ALCO, PIPE ALCO Book, Hydro-electric Power Plant Nos. 1 to 35 (PDF pp. 103 to 112, printed pp. 198 to 217)"
  - "ALCO, PIPE ALCO Book, Past Board Examination Elements 1994 to 1999 (turbine items, PDF pp. 169, 170, 177, 178, 190, 197)"
  - "Capote and Mandawe, Industrial Plant Engineering Reviewer, Ch. 7 Dictionary, p. VII-48 (Pelton water wheel)"
  - "Standard textbook theory (Cengel and Cimbala, Fluid Mechanics, Ch. 14; Hibbeler, Fluid Mechanics, Ch. 14): marked as standard textbook result in the text"
status: unread
board-subject: PIPE
tags:
  - Hydraulic-turbines
  - Pelton-wheels
  - Reaction-turbines
  - Head-power-and-specific-speed
  - Turbine-types-and-selection
semester: 3rd Year - 2nd Semester
needs:
  - "[[Turbomachinery Fundamentals]]"
  - "[[Open Channel Flow and Flow Measurement]]"
---

# Hydraulic Turbines

> [!abstract] Overview
> - **Section 1** places the turbine in the plant: gross, net and utilized head, and the hydraulic, volumetric, mechanical and overall efficiencies (Example 1).
> - **Section 2** separates impulse from reaction machines and names every part and type the board asks about.
> - **Section 3** gives the Euler turbine equation and the velocity triangles that Sections 4 to 6 use, with the degree of reaction.
> - **Section 4** treats the Pelton wheel: jet velocity, bucket speed ratio, deflection angle, bucket efficiency, wheel diameter, number of jets (Examples 2 to 5).
> - **Section 5** treats the Francis turbine: flow area, guide-vane angle, Euler head and power (Example 6).
> - **Section 6** treats the propeller and Kaplan turbines and the twist of the blade from hub to tip (Example 7).
> - **Section 7** covers specific speed in its three forms, unit quantities, model-to-prototype scaling and turbine selection (Examples 8 to 11).
> - **Section 8** covers the draft tube, cavitation and the Thoma factor (Example 12).
> - **Section 9** covers runaway speed, governing and water hammer (Example 13).
> - **Worked examples:** thirteen, every number recomputed in Python; the ALCO hydro-electric items are worked where they test the machine itself, and the plant-level items (heads from reservoir levels, annual energy, penstock sizing) sit in [[Hydroelectric Power Plants]].

**Sources.** The ALCO problem-and-solution book, *Hydro-electric Power Plant* problems, cited *(ALCO, Hydro-electric Plant No. n, p. n)* with the book's printed page numbers, and its past-board *Elements* items, cited *(ALCO, Elements No. n)*; Capote and Mandawe, *Industrial Plant Engineering Reviewer*, Chapter 7 (Dictionary), cited *(Capote & Mandawe IPE, p. VII-48)*. Capote and Mandawe's hydroelectric chapter is cited through its use in [[Hydroelectric Power Plants]]. The velocity-triangle theory, the specific-speed forms, the draft tube and Thoma factor, the scaling laws and the water-hammer relation are *(standard textbook result)*, written from the usual treatment (Cengel and Cimbala, Hibbeler) and not taken from either Philippine book.

**How to read this pack.** Board problems on turbines are of three kinds. The first is the head-and-power chain of [[Hydroelectric Power Plants]], which Section 1 restates in the form the turbine needs. The second is specific speed (find a rated speed, a number of poles, a number of units or a power), which Section 7 handles. The third is a short machine calculation: a Pelton wheel diameter from a speed ratio, a guide-vane angle, a jet count. Sections 3 to 6 explain the mechanism behind those and are the place to start for a reader who has not met velocity triangles.

**Assumed background.** The energy equation in head form and the jet and orifice relations ([[Pumps]] Section 2 uses the same head bookkeeping), the plant layout and head definitions of [[Hydroelectric Power Plants]], and the common machine ideas of [[Turbomachinery Fundamentals]]. The course map is [[Fluid Machineries Overview]]; the question-bank note is [[Hydraulic turbines]].

---

## 1. The turbine in the plant: heads, power and efficiencies

A hydraulic turbine takes the energy of falling water and delivers shaft power to a generator. Everything upstream of the turbine inlet flange (reservoir, intake, penstock) belongs to the plant and is treated in [[Hydroelectric Power Plants]]; this pack starts at the **net head**.

> [!info] Net head
> The **net head** $h$ is the head available to the turbine itself: the gross head (headwater level minus tailwater level) less the friction and minor losses in the headrace and penstock *(Agulan L6.0 PS, p. 6, through [[Hydroelectric Power Plants]] Section 7.1)*.
>
> For a **reaction turbine** the net head is measured at the casing inlet and runs down to the tailwater level, because the draft tube recovers the height of the runner above the tailwater:
>
> Formula: $h = \dfrac{p}{\gamma} + \dfrac{V^2}{2g} + z$
>
> with $p$ the gauge pressure at the casing inlet, $V$ the velocity there and $z$ the height of the gauge above the **tailwater** surface. For an **impulse turbine** the head ends at the nozzle: $z$ is not counted, since the wheel hangs in air above the tailwater and the height is lost.
>
> Units: m of water.

> [!tip] Quick fact
> Reaction turbine: net head includes the height $z$ to the tailwater. Impulse turbine: it does not. A Pelton wheel "installed 30 m below the head gate" has a gross head of 30 m *(ALCO, Hydro-electric Plant No. 20, p. 208)*.

Between the net head and the generator terminals four efficiencies act in series. Each answers a different question about where energy goes.

> [!info] Turbine efficiencies
> - **Hydraulic efficiency** $e_h$: the fraction of the net head that the runner actually turns into work on the blades. The remainder, $h - h_u$, is lost to friction in the guide vanes and runner passages, shock at entry, and the kinetic energy of the water leaving the runner. $e_h = h_u / h$, where $h_u$ is the **utilized head**.
> - **Volumetric efficiency** $e_v$: the fraction of the flow that passes through the runner. The rest leaks through the clearances. $e_v = (Q - Q_L)/Q$.
> - **Mechanical efficiency** $e_m$: the fraction of the blade power that reaches the shaft. The rest is bearing, seal and disc friction. $e_m = BP / \text{blade power}$.
> - **Overall (total) efficiency** $e_o = e_h\, e_m\, e_v$, equal to the brake power divided by the water power $\gamma Q h$.
>
> *(Agulan L6.0 PS, p. 8; Capote & Mandawe PPE p. 521, through [[Hydroelectric Power Plants]] Section 7.4)*

![[5.4-01-head-and-power-budget.png|560]]
*Power budget from reservoir to generator, in round numbers: penstock friction, hydraulic loss in the turbine, mechanical and leakage loss, generator loss. The percentages are illustrative, not data.*

The overall efficiency is what the ALCO problems call "total efficiency". It multiplies **water power** to give **brake power**:

$$BP = e_o\,\gamma Q h = e_h\, e_m\, e_v\;\gamma Q h$$

With negligible leakage $e_v = 1$, so $e_m = e_o / e_h$.

> [!example] Worked Example 1. Efficiency chain and the meaning of "effective head" (ALCO, Hydro-electric Plant No. 13, pp. 204 to 205)
> A turbine has a mechanical efficiency of 95 %, a volumetric efficiency of 97 % and a total efficiency of 80 %. If the effective head is 40 m, find the total head *(ALCO, Hydro-electric Plant No. 13, pp. 204 to 205)*.
>
> **Basis.** $e_o = e_h e_m e_v$; the problem gives no other losses.
>
> **Step 1. Hydraulic efficiency.**
>
> $e_h = \dfrac{e_o}{e_m e_v} = \dfrac{0.80}{(0.95)(0.97)} = 0.8681$
>
> **Step 2. Apply it to the 40 m.** The key treats the 40 m as the head supplied to the turbine and the "total head" as the part of it that the runner uses:
>
> $h_{\text{total}} = e_h \times 40 = (0.8681)(40) = 34.73\ \text{m}$
>
> > [!success] Answer
> > 34.72 m (choice D). If "effective head" is read instead as the utilized head, the supplied head is $40/0.8681 = 46.07$ m.[^effective-head]

> [!warning] Convention flag: "effective head" and "total head"
> The ALCO key multiplies by $e_h$; a second reviewer set (IBONG PIPE) on nearly the same data (mechanical 93 %, volumetric 95 %, total 82 %, effective head 40 m) divides and keys 43.10 m. The words do not settle it. Read the stem: if the head is the one **supplied to the turbine**, the runner uses $e_h h$; if it is the head the **runner uses**, the supply is $h_u / e_h$. When the choices contain both numbers, the ALCO key follows the first reading.

---

## 2. Impulse and reaction turbines

*(Agulan L6.0, slides 22 to 32 and Capote & Mandawe PPE pp. 520 to 522, through [[Hydroelectric Power Plants]] Section 5)*

The two classes differ in **where the pressure drop happens**, and that difference fixes every other feature in the comparison table.

> [!info] Impulse turbine
> A turbine in which **all the available head is converted to kinetic energy in a nozzle before the water meets the moving blades**; the jet then acts on buckets at atmospheric pressure, and the runner passages are only partly filled. The Pelton wheel is the standard example *(ALCO, Elements No. 245; Capote & Mandawe IPE, p. VII-48)*.
>
> Capote and Mandawe's definition of the **Pelton water wheel**: "an impulse turbine in which a stream of water is directed from a nozzle at a high velocity against cuplike blades attached to the circumference of a wheel" *(Capote & Mandawe IPE, p. VII-48)*.

> [!info] Reaction turbine
> A turbine in which the water **fills the runner passages and its pressure falls as it flows through them**. Part of the head is converted in the guide vanes, part in the runner, and the change in relative velocity together with the fall in pressure reacts on the blades. Francis, propeller and Kaplan turbines are reaction machines; all need a draft tube.

| | Impulse (Pelton) | Reaction (Francis, propeller, Kaplan) |
|---|---|---|
| Pressure drop | In the nozzle only | In the guide vanes and the runner |
| Runner | Partly filled, atmospheric pressure | Completely filled, under pressure |
| Flow through runner | Tangential, jet on a small arc | Radial or mixed (Francis); axial (propeller, Kaplan) |
| Draft tube | None | Required |
| Net head | High | Medium (Francis); low (propeller, Kaplan) |
| Flow | Small | Medium to large |
| Regulation | Spear valve in the nozzle; deflector | Wicket gates; Kaplan blades as well |
| Specific speed (metric) | 5 to 70 | Francis 60 to 400; Kaplan 300 to 1100 |

*(Agulan L6.0, slides 23 to 30; Capote & Mandawe PPE pp. 520 to 522)*

> [!tip] Quick fact
> - Francis: **inward-flow reaction** turbine (water enters radially, leaves axially) *(ALCO, Elements No. 4)*.
> - **Low head, high discharge:** Kaplan (or propeller) *(ALCO, Elements No. 78)*.
> - Pelton wheel: "a jet of water falls on the buckets and the impulse of the water starts the turbine" *(ALCO, Elements No. 67 and PDF p. 170)*.
> - A Francis turbine's speed is regulated with the **wicket gate** *(ALCO, Elements No. 188)*.
> - Selection by net head: up to about 21 m propeller; 34 to 244 m Francis; above about 396 m impulse; the bands overlap *(Agulan L6.0, slide 32, through [[Hydroelectric Power Plants]] Section 5.5)*.[^francis-limit]

### 2.1 Types beyond the three standard runners

- **Turgo turbine** *(standard textbook result)*: an impulse machine whose jet strikes the runner at an angle (about 20 degrees to its plane) and passes across it, so the runner can take more flow than a Pelton wheel of the same diameter.
- **Cross-flow (Banki or Michell) turbine** *(standard textbook result)*: a drum-shaped impulse runner through which the water passes twice, across the blades; used for small, low-head installations. *Banki* appears among the water-turbine names in the past-board items *(ALCO, Elements, PDF p. 170)*.
- **Bulb turbine** *(standard textbook result)*: a Kaplan-type axial turbine with the generator in a watertight bulb inside the flow passage, for very low heads and large flows.
- **Propeller turbine**: an axial machine with **fixed** runner blades, efficient only near its design flow; **Kaplan**: the same with blades adjustable, hence efficient over a wide range of flow *([[Hydroelectric Power Plants]] Section 5.3)*.

### 2.2 Parts of a reaction turbine

> [!info] Parts of a reaction turbine
> - **Spiral casing (volute):** conducts the water around the turbine; its cross-section shrinks round the circumference so that the water keeps a uniform velocity as it is drawn off.
> - **Stay vanes:** fixed vanes at the casing mouth that carry the structural load and straighten the flow.
> - **Wicket gates (guide vanes):** movable vanes, rotated together by the governor, that set the **flow** and give the water the entry angle $\alpha_1$.
> - **Runner:** the rotating wheel.
> - **Draft tube:** the diffuser that joins the runner exit to the tailwater (Section 8).
> - **Setting:** the turbine, draft tube and all related parts together.
>
> The pressure-oil **servomotor** that moves the blades of a Kaplan runner in step with the wicket gates is the part the board names.

![[5.4-05-francis-section-and-guide-vanes.png|620]]
*Francis turbine in meridional section (left) and plan view of the guide vanes and runner (right). The wicket gates set the angle $\alpha_1$ at which the water meets the runner. Schematic.*

---

## 3. Euler turbine equation and velocity triangles

*(standard textbook result; Cengel and Cimbala Ch. 14, Hibbeler Ch. 14)*

Every turbine, impulse or reaction, delivers power by changing the **angular momentum** of the water. The Euler equation states the energy transferred per unit weight in terms of velocity triangles, and it is the bridge between the geometry of the runner and the head it can use.

### 3.1 The triangles

At any point on the runner three velocities close a triangle:

- $u$, the **blade speed** (tangential, $u = \omega r = \pi D N / 60$);
- $V_r$, the water velocity **relative to the blade**, tangent to the blade there;
- $V$, the **absolute** velocity: the vector sum $V = u + V_r$.

$V$ is resolved into a **whirl component** $V_u$ along $u$ and a **flow component** $V_f$ normal to it (radial in a Francis runner, axial in a Kaplan runner). The angle of $V$ from the direction of $u$ is $\alpha$; the angle of $V_r$ from the direction of $u$ is $\beta$. With $V_r$ components $(V_r\cos\beta,\ V_r\sin\beta)$:

$$V_u = u + V_r\cos\beta = u + V_f\cot\beta$$

so a blade that leans back against the rotation has $\beta > 90^\circ$ and $V_u < u$.[^beta-conv]

![[5.4-02-euler-velocity-triangles.png|620]]
*Inlet and outlet velocity triangles of a reaction runner. $V = u + V_r$; at the outlet shown the water leaves without whirl.*

### 3.2 The Euler equation

The moment of momentum of the flow changes between inlet (1) and outlet (2). Torque $T = \rho Q\,(r_1V_{u1} - r_2V_{u2})$, and power $P = T\omega = \rho Q\,(u_1V_{u1} - u_2V_{u2})$. Dividing by the weight flow $\rho g Q$ gives the head transferred to the runner:

$$H_e = \frac{u_1V_{u1} - u_2V_{u2}}{g}$$

> [!info] Euler head
> $H_e$ is the **work per unit weight** that the water gives to the runner. It is the utilized head $h_u$ of Section 1 when leakage and mechanical loss are accounted separately. The hydraulic efficiency is therefore
>
> $$e_h = \frac{H_e}{h} = \frac{u_1V_{u1} - u_2V_{u2}}{g\,h}$$
>
> Design consequence: the best performance has **no whirl at the outlet**, $V_{u2} = 0$, since any $V_{u2}$ in the direction of $u$ subtracts from the work and any whirl carries kinetic energy out into the draft tube. The Euler head is then $u_1V_{u1}/g$.

### 3.3 Degree of reaction

> [!info] Degree of reaction
> The **degree of reaction** $R$ is the fraction of the energy transferred in the runner that comes from a fall in **static pressure** across it. The balance of energy per unit mass across a runner at one level is
>
> $$gH_e = \frac{V_1^2 - V_2^2}{2} + \frac{u_1^2 - u_2^2}{2} + \frac{V_{r2}^2 - V_{r1}^2}{2}$$
>
> The first term is the change in absolute kinetic energy; the last two are the fall in pressure across the runner. Hence
>
> $$R = 1 - \frac{V_1^2 - V_2^2}{2gH_e}$$
>
> $R = 0$ for an impulse turbine (no pressure change in the runner; Pelton). A reaction turbine has $0 < R < 1$, higher for a Kaplan than for a Francis runner at the same head since the guide vanes convert less of the head to velocity.

> [!tip] Quick fact
> Euler: $gH_e = u_1V_{u1} - u_2V_{u2}$. Best outlet: $V_{u2} = 0$. $e_h = H_e/h$. $R = 0$ means impulse.

---

## 4. The Pelton wheel

### 4.1 Jet, bucket and the force on it

*(Agulan L6.0, slide 26, through [[Hydroelectric Power Plants]] Section 5.2; Capote & Mandawe IPE, p. VII-48; analysis: standard textbook result)*

The net head $H$ at the nozzle is converted to a free jet at atmospheric pressure, with velocity

$$V_1 = C_v\sqrt{2gH}$$

where $C_v$ is the **velocity coefficient** of the nozzle, 0.97 to 0.99 *(Agulan L6.0 PS, p. 7, through [[Hydroelectric Power Plants]] Section 7.1)*. The jet strikes a **splitter** at the middle of each bucket and divides into two streams that flow round the inner surface of the cup and leave on either side. The wheel of diameter $D$ (the **pitch circle**, the circle tangent to the jet axis) turns so that the bucket at the jet moves at $u = \pi D N/60$ in the direction of the jet.

> [!info] Bucket speed ratio (peripheral coefficient)
> Two ratios are in use and the board uses both:
>
> - $\phi = \dfrac{u}{\sqrt{2gH}}$, the **peripheral coefficient** or **speed factor**, based on the spouting velocity of the full head; for a Pelton wheel 0.43 to 0.47 *([[Hydroelectric Power Plants]] Section 7.5)*.
> - $\dfrac{u}{V_1} = \dfrac{\phi}{C_v}$, the **bucket speed ratio**, based on the actual jet; best near 0.5.
>
> With $C_v = 0.98$ the first range becomes $u/V_1 = 0.44$ to $0.48$.

An observer riding on the bucket sees the jet arrive with speed $V_{r1} = V_1 - u$. The cup turns it through the **deflection angle** $\theta = 180^\circ - \beta$, where $\beta$ is the angle between the leaving stream and the direction opposite to the jet (figure below), and friction reduces its speed to $V_{r2} = k V_{r1}$ with $k$ a friction factor a little below 1. In practice $\beta$ is 10 to 20 degrees, so the deflection angle is 160 to 170 degrees; it cannot reach 180 degrees because the leaving stream would strike the next bucket.

![[5.4-03-pelton-jet-and-bucket.png|620]]
*Pelton runner and jet (left); relative flow through one bucket (right). The jet is turned through $\theta = 180^\circ - \beta$ and leaves at relative speed $kV_{r1}$. Schematic.*

The velocity of the leaving water along the jet direction is $V_{u2} = u - V_{r2}\cos\beta$. The change of momentum gives the force and then the power:

$$F = \rho Q\,(V_1 - V_{u2}) = \rho Q\,(V_1 - u)(1 + k\cos\beta)$$

$$P_{\text{runner}} = F\,u = \rho Q\,u\,(V_1 - u)(1 + k\cos\beta)$$

The jet carries kinetic energy $\tfrac12\rho Q V_1^2$ per second, so the **bucket efficiency** is

$$\eta_b = \frac{2u\,(V_1 - u)\,(1 + k\cos\beta)}{V_1^2} = 2\,\frac{u}{V_1}\left(1 - \frac{u}{V_1}\right)(1 + k\cos\beta)$$

This is a parabola in $u/V_1$ with its maximum at

$$\frac{u}{V_1} = \frac12, \qquad \eta_{b,\max} = \frac{1 + k\cos\beta}{2}$$

> [!important] Why the bucket speed is half the jet speed
> At $u = V_1/2$ the relative speed is $V_{r1} = V_1/2$, and with a 180-degree turn and no friction the water leaves with absolute velocity $V_{u2} = u - V_{r1} = 0$: it carries away **no kinetic energy**. Every joule of the jet has been given to the wheel and $\eta_b = 1$. Real buckets leave with $k < 1$ and $\beta > 0$, so the maximum falls to $(1 + k\cos\beta)/2$, and friction moves the best speed slightly below 0.5 of the jet velocity.

![[5.4-04-pelton-efficiency-vs-speed-ratio.png|520]]
*Bucket efficiency against $u/V_1$ for an ideal bucket and for two real ones. The working range lies just below the peak at 0.5.*

> [!tip] Quick fact
> - Jet velocity $V_1 = C_v\sqrt{2gH}$; bucket speed $u \approx 0.45\sqrt{2gH}$, about half the jet velocity.
> - Pelton bucket efficiency peaks at $u/V_1 = 0.5$ and equals $(1 + k\cos\beta)/2$: 100 % only for a 180-degree turn without friction.
> - Part-load behaviour: the spear valve reduces the **flow** and leaves $V_1$ unchanged, so the velocity triangles do not change and the efficiency stays high over a wide load range.

> [!example] Worked Example 2. Jet, bucket force, power and efficiency of a Pelton wheel (board-style, built on the relations above)
> A Pelton wheel works under a net head of 300 m at the nozzle. The nozzle velocity coefficient is 0.98, the jet diameter is 80 mm, the peripheral coefficient is 0.46, the buckets turn the jet through 165 degrees ($\beta = 15^\circ$) and the water leaves the buckets at 95 % of its entering relative speed ($k = 0.95$). The wheel turns at 600 rpm. Find the jet velocity, flow, bucket speed, wheel diameter, jet ratio, force, power, bucket efficiency and overall hydraulic efficiency.
>
> **Basis.** Net head measured at the nozzle; $\rho = 1000\ \text{kg/m}^3$; power is the runner (blade) power, mechanical loss not included.
>
> **Step 1. Spouting and jet velocity.**
>
> $\sqrt{2gH} = \sqrt{2(9.81)(300)} = 76.72\ \text{m/s}$
>
> $V_1 = C_v\sqrt{2gH} = (0.98)(76.72) = 75.19\ \text{m/s}$
>
> **Step 2. Flow and bucket speed.**
>
> $Q = \dfrac{\pi}{4}d^2V_1 = \dfrac{\pi}{4}(0.080)^2(75.19) = 0.3779\ \text{m}^3/\text{s}$
>
> $u = \phi\sqrt{2gH} = (0.46)(76.72) = 35.29\ \text{m/s}$, so $u/V_1 = 0.4694$
>
> **Step 3. Wheel diameter, jet ratio, buckets.**
>
> $D = \dfrac{60u}{\pi N} = \dfrac{60(35.29)}{\pi(600)} = 1.123\ \text{m}$
>
> $m = \dfrac{D}{d} = \dfrac{1.123}{0.080} = 14.0$; number of buckets $Z = 15 + \dfrac{m}{2} = 15 + 7.0 = 22$ *(standard textbook result)*
>
> **Step 4. Relative velocities and leaving velocity.**
>
> $V_{r1} = V_1 - u = 75.19 - 35.29 = 39.89\ \text{m/s}$; $\quad V_{r2} = kV_{r1} = (0.95)(39.89) = 37.90\ \text{m/s}$
>
> $V_{u2} = u - V_{r2}\cos\beta = 35.29 - (37.90)\cos 15^\circ = -1.32\ \text{m/s}$
>
> The negative sign means the water leaves moving slightly **against** the jet direction.
>
> **Step 5. Force and power.**
>
> $F = \rho Q\,(V_1 - V_{u2}) = (1000)(0.3779)(75.19 + 1.32) = 28{,}912\ \text{N}$
>
> $P = Fu = (28{,}912)(35.29) = 1{,}020{,}357\ \text{W} = 1020.4\ \text{kW}$
>
> Torque: $T = F D/2 = (28{,}912)(0.5617) = 16{,}239\ \text{N}\cdot\text{m}$.
>
> **Step 6. Efficiencies.**
>
> Jet power: $\tfrac12\rho Q V_1^2 = \tfrac12(1000)(0.3779)(75.19)^2 = 1068.2\ \text{kW}$
>
> $\eta_b = \dfrac{1020.4}{1068.2} = 0.9552$; check by formula: $2(0.4694)(0.5306)(1 + 0.95\cos15^\circ) = 0.9552$
>
> Water power at the nozzle head: $\rho g Q H = (1000)(9.81)(0.3779)(300) = 1112.2\ \text{kW}$
>
> $e_h = \dfrac{1020.4}{1112.2} = 0.9174 = C_v^2\,\eta_b = (0.9604)(0.9552)$
>
> **Energy check per kilogram of jet.** The jet carries $V_1^2/2 = 2826.5\ \text{J/kg}$. The wheel takes $u(V_1 - V_{u2}) = 2699.9$, the leaving water carries $\tfrac12[(V_{r2}\sin\beta)^2 + V_{u2}^2] = 49.0$, and friction in the bucket takes $\tfrac12(1 - k^2)V_{r1}^2 = 77.6$. The sum, 2826.5 J/kg, closes the balance.
>
> > [!success] Answer
> > $V_1 = 75.19$ m/s; $Q = 0.378\ \text{m}^3/\text{s}$; $u = 35.29$ m/s; $D = 1.12$ m; $m = 14.0$; 22 buckets; $F = 28.9$ kN; $P = 1020$ kW; $\eta_b = 95.5\ \%$; $e_h = 91.7\ \%$. The speed 600 rpm is the synchronous speed of a 12-pole, 60 Hz generator.

### 4.2 Sizing the wheel

*(ALCO, Hydro-electric Plant No. 30, ME Board October 1995, pp. 214 to 215)*

The wheel diameter follows from the bucket speed and the rotational speed. The nozzle-to-wheel ratio, quoted either as $d/D$ or as the **jet ratio** $m = D/d$, links the wheel size to the size of the jet and therefore to the flow.

> [!example] Worked Example 3. Size of a Pelton wheel from head, speed and speed ratio (ALCO, Hydro-electric Plant No. 30, ME Board October 1995, pp. 214 to 215)
> A Pelton wheel is to be designed to run at 300 rpm under an effective head of 150 m. The ratio of the nozzle diameter to the pitch circle is 1/12. Assuming an efficiency of 84 % and a speed ratio of 0.45, what is the size of the wheel in meters? *(choices 1.05, 2.00, 1.55, 2.86)*
>
> **Basis.** The speed ratio is taken as $\phi = u/\sqrt{2gH}$ with $C_v = 1$, as the key does; the 84 % is not needed for the size.
>
> **Step 1. Bucket speed.**
>
> $\sqrt{2gH} = \sqrt{2(9.81)(150)} = 54.25\ \text{m/s}$; $\quad u = 0.45(54.25) = 24.41\ \text{m/s}$
>
> **Step 2. Wheel diameter.**
>
> $D = \dfrac{60u}{\pi N} = \dfrac{60(24.41)}{\pi(300)} = 1.554\ \text{m}$
>
> **Step 3. Nozzle diameter and buckets.**
>
> $d = D/12 = 0.1295\ \text{m}$; $Z = 15 + 12/2 = 21$ *(standard textbook result)*
>
> > [!success] Answer
> > $D = 1.55$ m (choice C), with a 129.5 mm nozzle.

> [!tip] Quick fact
> $D = \dfrac{\phi\sqrt{2gH}\,}{\pi N}$ with $N$ in rev/s, or $D = \dfrac{60\,\phi\sqrt{2gH}}{\pi N}$ with $N$ in rpm. With $\phi = 0.6$, $N = 450$ rpm and $H = 60$ m, $D = 0.874$ m. Keep $N$ in rev/s or carry the 60: leaving it out inflates the diameter sixty-fold.

> [!example] Worked Example 4. Speed factor from pressure and velocity at the nozzle inlet (ALCO, Hydro-electric Plant No. 32, ME Board April 1998, pp. 216 to 217)
> A hydro-electric plant discharges water at 0.75 m³/s. The water enters the turbine at 0.35 m/s with a pressure of 275 kPa. The runner inside diameter is 550 mm, the speed is 520 rpm and the turbine efficiency is 88 %. Find the turbine speed factor *(choices 0.638, 0.386, 0.368, 0.836)*.
>
> **Basis.** The head at the entry is the pressure head plus the velocity head, with no elevation term. The speed factor is the peripheral coefficient $\phi = u/\sqrt{2gh}$. The flow and the efficiency are not needed.
>
> **Step 1. Head.**
>
> $h = \dfrac{p}{\gamma} + \dfrac{V^2}{2g} = \dfrac{275}{9.81} + \dfrac{(0.35)^2}{2(9.81)} = 28.033 + 0.006 = 28.039\ \text{m}$
>
> **Step 2. Peripheral speed and spouting velocity.**
>
> $u = \dfrac{\pi D N}{60} = \dfrac{\pi(0.55)(520)}{60} = 14.97\ \text{m/s}$; $\quad \sqrt{2gh} = \sqrt{2(9.81)(28.039)} = 23.46\ \text{m/s}$
>
> **Step 3. Speed factor.**
>
> $\phi = \dfrac{14.97}{23.46} = 0.638$
>
> > [!success] Answer
> > $\phi = 0.638$ (choice A).
>
> A head of the same kind can be formed at a nozzle: $p = 2.5$ MPa and $V = 30$ m/s give $h = 2500/9.81 + 30^2/(2 \times 9.81) = 300.7$ m, the head on a Pelton turbine measured at the nozzle inlet.

### 4.3 Number of jets and specific speed of a Pelton wheel

A large Pelton wheel carries more than one jet. With $n$ jets of diameter $d$, the flow is $Q = n\,\dfrac{\pi}{4}d^2V_1$, and the power rises in proportion. Horizontal-shaft wheels usually carry one or two jets; vertical-shaft wheels up to six *(standard textbook result)*.

For a given head and wheel, the specific speed (Section 7) of a Pelton wheel depends on the jet size and number only: $N_s \propto \sqrt{n}\,(d/D)$, since the head cancels. A larger jet ratio $d/D$ or more jets raise $N_s$, which is why Pelton wheels of the highest specific speed are multi-jet wheels.

> [!example] Worked Example 5. Number of jets for a given power (board-style)
> A Pelton wheel is to produce 25,000 kW under a head of 290 m. Each nozzle gives a jet of 200 mm diameter. How many jets are needed?
>
> **Basis.** Two readings of the efficiency: the key counts the jets on the water power alone ($C_v = 1$, $\eta = 1$); a real wheel needs the efficiency as well.[^jets-count]
>
> **Step 1. One jet.**
>
> $V_1 = \sqrt{2gH} = \sqrt{2(9.81)(290)} = 75.43\ \text{m/s}$
>
> $Q_j = \dfrac{\pi}{4}(0.200)^2(75.43) = 2.370\ \text{m}^3/\text{s}$
>
> $P_j = \rho g Q_j H = (9.81)(2.370)(290) = 6742\ \text{kW}$
>
> **Step 2. Number of jets.**
>
> $n = \dfrac{25{,}000}{6742} = 3.71 \Rightarrow 4$ jets (on water power)
>
> With $C_v = 0.98$ and a wheel efficiency of 0.88 the same wheel gives $P_j = (9.81)(2.322)(290)(0.88) = 5814\ \text{kW}$ per jet and $n = 4.30 \Rightarrow 5$ jets.
>
> > [!success] Answer
> > 4 jets by the board count; 5 jets if the wheel efficiency is included.

> [!note] Other Pelton-side items
> The penstock of a Pelton plant is sized from the friction loss with the Morse coefficient, with the Pelton head ending at the nozzle (ALCO Hydro-electric Plant Nos. 14 and 20, pp. 205 and 208); that calculation is Worked Example 8 of [[Hydroelectric Power Plants]].

---

## 5. The Francis turbine

*(Agulan L6.0, slides 28 and 29, through [[Hydroelectric Power Plants]] Section 5.3; analysis: standard textbook result)*

The water enters the runner **radially inward** from the guide vanes, turns through a right angle and leaves **axially** into the draft tube: a mixed-flow path. The runner has fixed, backward-curved blades, and the **wicket gates** control the flow while setting the entry angle.

### 5.1 Flow area and inlet triangle

If the runner inlet has diameter $D_1$ and blade (passage) height $B_1$, the cylindrical flow area is $\pi D_1B_1$ (less a few percent for blade thickness) and

$$Q = \pi D_1B_1\,V_{f1}, \qquad V_{f1} = \frac{Q}{\pi D_1 B_1}$$

The blade speed at the inlet is $u_1 = \pi D_1N/60$. The inlet triangle (Figure of Section 3) is closed by the blade angle $\beta_1$ and gives the whirl component

$$V_{u1} = u_1 + V_{f1}\cot\beta_1, \qquad \tan\alpha_1 = \frac{V_{f1}}{V_{u1}}$$

For a **shock-free entry** the relative velocity $V_{r1}$ must lie along the blade, which is why the guide-vane angle $\alpha_1$ is fixed by the blade angle, the flow and the speed. If the gates are set to another angle the stream strikes the blade at an incidence angle and the shock loss lowers the hydraulic efficiency.

Standard textbook ranges for Francis runners: speed ratio $u_1/\sqrt{2gH}$ about 0.6 to 0.9 and flow ratio $V_{f1}/\sqrt{2gH}$ about 0.15 to 0.3, both rising with specific speed *(standard textbook result; ranges differ slightly between books)*.

> [!example] Worked Example 6. Guide-vane angle, Euler head and power of a Francis runner (board-style)
> A Francis turbine turns at 600 rpm and passes 4 m³/s. At the runner inlet the radius is $r_1 = 0.60$ m, the blade height is $B_1 = 0.10$ m and the blade angle is $\beta_1 = 110^\circ$ (measured from the direction of $u$). The water leaves without whirl. Find the guide-vane angle for shock-free entry, the Euler head and the power transferred.
>
> **Basis.** Blade thickness neglected; angles as defined in Section 3.1.
>
> **Step 1. Blade speed and flow velocity.**
>
> $\omega = \dfrac{2\pi(600)}{60} = 62.83\ \text{rad/s}$; $\quad u_1 = \omega r_1 = (62.83)(0.60) = 37.70\ \text{m/s}$
>
> $V_{f1} = \dfrac{Q}{2\pi r_1B_1} = \dfrac{4}{2\pi(0.60)(0.10)} = 10.61\ \text{m/s}$
>
> **Step 2. Whirl component and guide-vane angle.**
>
> $V_{u1} = u_1 + V_{f1}\cot\beta_1 = 37.70 + (10.61)\cot110^\circ = 37.70 - 3.86 = 33.84\ \text{m/s}$
>
> $\alpha_1 = \tan^{-1}\!\left(\dfrac{V_{f1}}{V_{u1}}\right) = \tan^{-1}\!\left(\dfrac{10.61}{33.84}\right) = 17.4^\circ$
>
> $V_1 = \sqrt{V_{u1}^2 + V_{f1}^2} = 35.46\ \text{m/s}$; $\quad V_{r1} = V_{f1}/\sin\beta_1 = 11.29\ \text{m/s}$
>
> **Step 3. Euler head and power** ($V_{u2} = 0$).
>
> $H_e = \dfrac{u_1V_{u1}}{g} = \dfrac{(37.70)(33.84)}{9.81} = 130.0\ \text{m}$
>
> $P = \rho g Q H_e = (1000)(9.81)(4)(130.0) = 5103\ \text{kW}$
>
> > [!success] Answer
> > Guide-vane angle $\alpha_1 = 17.4^\circ$; Euler head 130.0 m; power transferred to the runner 5.10 MW. The net head is larger: $H = H_e/e_h$, for example 141.3 m for $e_h = 0.92$.

![[5.4-10-francis-inlet-triangle-example.png|520]]
*Inlet triangle of Worked Example 6: blade speed 37.70 m/s, flow velocity 10.61 m/s, blade angle 110 degrees, giving a guide-vane angle of 17.4 degrees.*

> [!tip] Quick fact
> Francis inlet: $V_{f1} = Q/(2\pi r_1B_1)$, $V_{u1} = u_1 + V_{f1}\cot\beta_1$, $\tan\alpha_1 = V_{f1}/V_{u1}$. A blade angle above 90 degrees means $V_{u1} < u_1$.

> [!note] The Francis plant problems
> The board problems that give a pressure gauge on the penstock, the height of the spiral casing above the tailrace, and the efficiencies (ALCO Hydro-electric Plant Nos. 23, 24, 31) are worked in [[Hydroelectric Power Plants]] Examples 1 and 11. The rule they use: net head $= p/\gamma + V^2/2g + z$ to the **tailwater**, because the draft tube returns the head of the runner's elevation (Section 8).

---

## 6. Propeller and Kaplan turbines

*(Agulan L6.0, slide 30, through [[Hydroelectric Power Plants]] Section 5.3; analysis: standard textbook result)*

In an axial-flow machine the water passes the guide vanes, turns toward the axis, and then moves parallel to the shaft through a runner of a few blades that look like a ship's propeller. The flow area is an **annulus** between the hub (diameter $D_b$) and the tip (diameter $D_o$):

$$Q = \frac{\pi}{4}\left(D_o^2 - D_b^2\right)V_f = \frac{\pi}{4}D_o^2\left(1 - x^2\right)V_f, \qquad x = \frac{D_b}{D_o}$$

with $x$ the **hub ratio**, about 0.3 to 0.5 *(standard textbook result)*. Because the blade speed $u = \omega r$ grows from hub to tip while the axial velocity $V_f$ is nearly uniform, the triangles change along the blade. To keep the energy transfer uniform across the span the whirl velocity is made to fall with radius so that $uV_{u1}$ is constant (a **free vortex**), and the blade **twists** from a steep angle at the hub to a flat one at the tip.

> [!info] Propeller and Kaplan turbines
> - **Propeller turbine:** fixed runner blades; high efficiency only near the design flow.
> - **Kaplan turbine:** the runner blade pitch is adjusted by a servomotor in the hub, in step with the wicket gates (a cam fixes the best blade setting for every gate opening), so the efficiency stays high over a wide range of load. Because both vanes and blades are regulated it is called **double regulated**; the device that moves the blades is the pressure-oil **servomotor** *([[Hydroelectric Power Plants]] Section 5.3)*.
> - Application: **low head, high discharge** *(ALCO, Elements No. 78)*.

> [!example] Worked Example 7. Kaplan runner: diameter, speed and blade twist (board-style)
> A Kaplan turbine delivers 10 MW at the shaft under a net head of 24 m with an overall efficiency of 90 %. Assume a flow ratio $V_f/\sqrt{2gH} = 0.55$, a speed ratio $u_{tip}/\sqrt{2gH} = 2.0$ and a hub ratio 0.4. The generator is 60 Hz. Find the flow, runner diameter, hub diameter, synchronous speed and specific speed, and the blade angles at hub, mean radius and tip for an Euler head of $0.92\,H$.
>
> **Basis.** Overall efficiency applies to the water power; hydraulic efficiency 0.92 used for the Euler head; free-vortex inlet; no whirl at the outlet. The ratios are assumed values.
>
> **Step 1. Flow.**
>
> $Q = \dfrac{P}{e_o\,\gamma H} = \dfrac{10{,}000}{(0.90)(9.81)(24)} = 47.19\ \text{m}^3/\text{s}$
>
> **Step 2. Runner and hub diameter.**
>
> $\sqrt{2gH} = \sqrt{2(9.81)(24)} = 21.70\ \text{m/s}$; $\quad V_f = 0.55(21.70) = 11.93\ \text{m/s}$
>
> $A = Q/V_f = 3.954\ \text{m}^2$; $\quad D_o = \sqrt{\dfrac{4A}{\pi(1 - 0.4^2)}} = \sqrt{\dfrac{4(3.954)}{\pi(0.84)}} = 2.448\ \text{m}$; $\quad D_b = 0.4D_o = 0.979\ \text{m}$
>
> **Step 3. Speed.**
>
> $u_{tip} = 2.0(21.70) = 43.40\ \text{m/s}$; $\quad N = \dfrac{60u_{tip}}{\pi D_o} = 338.6\ \text{rpm}$
>
> Synchronous speed: $120f/N = 7200/338.6 = 21.3$ poles, so 22 poles and $N = 7200/22 = 327.3$ rpm. The tip speed becomes $u_{tip} = \pi(2.448)(327.3)/60 = 41.95$ m/s, a speed ratio of 1.93.
>
> **Step 4. Specific speed.**
>
> $N_s = \dfrac{N\sqrt{P}}{H^{5/4}} = \dfrac{327.3\sqrt{10{,}000}}{24^{1.25}} = 616$ (metric, kW and m); in English units $N_s = 161.5$ ($P = 13{,}405$ hp, $h = 78.7$ ft). This is within the medium Kaplan band, 451 to 700.
>
> **Step 5. Blade angles.** $gH_e = (9.81)(24)(0.92) = 216.6\ \text{m}^2/\text{s}^2$, so $V_{u1} = 216.6/u$ at each radius; the outlet has no whirl.
>
> | Section | $u$ (m/s) | $V_{u1}$ (m/s) | $\beta_1$ inlet (deg) | $\beta_2$ outlet (deg) |
> |---|---|---|---|---|
> | Hub | 16.78 | 12.91 | 108.0 | 144.6 |
> | Mean radius | 29.37 | 7.38 | 151.5 | 157.9 |
> | Tip | 41.95 | 5.16 | 162.0 | 164.1 |
>
> With $V_f = 11.93$ m/s: $\beta_1 = 180^\circ - \tan^{-1}\!\big(V_f/(u - V_{u1})\big)$ and $\beta_2 = 180^\circ - \tan^{-1}(V_f/u)$, both measured from the direction of $u$. As acute angles from the backward tangent the inlet angle falls from 72.0 degrees at the hub to 18.0 degrees at the tip.
>
> > [!success] Answer
> > $Q = 47.2\ \text{m}^3/\text{s}$; $D_o = 2.45$ m; $D_b = 0.98$ m; 22 poles, 327 rpm; $N_s = 616$ (metric) or 161 (English); the blade twists by 54 degrees from hub to tip.

![[5.4-06-kaplan-triangles-hub-mean-tip.png|640]]
*Inlet triangles of the Kaplan runner of Example 7 at hub, mean radius and tip. The axial velocity is the same; the blade speed is not.*

> [!tip] Quick fact
> - Kaplan flow area is an annulus: $A = \tfrac{\pi}{4}(D_o^2 - D_b^2)$.
> - Kaplan: blades adjustable, efficiency flat over a wide range; propeller: blades fixed.
> - Axial machines have the highest specific speeds (Kaplan 300 to 1100, metric).

---

## 7. Specific speed, unit quantities and turbine selection

### 7.1 Specific speed in three forms

*(Capote & Mandawe PPE p. 521 and Agulan L6.0 PS, p. 8, through [[Hydroelectric Power Plants]] Section 7.5; dimensionless form: standard textbook result)*

> [!info] Specific speed of a turbine
> The speed at which a geometrically similar turbine would run if it were made just large enough to produce **unit power under unit head**. It combines the three quantities a site and a generator fix (power, head, speed) into one number that places a runner among the types. The power is that of **one runner**.
>
> | Form | Formula | Inputs |
> |---|---|---|
> | English (the ALCO convention) | $N_s = \dfrac{N\sqrt{\text{hp}}}{h^{5/4}}$ | $N$ rpm, power hp, head ft |
> | Metric | $N_s = \dfrac{N\sqrt{P}}{h^{5/4}}$ | $N$ rpm, power kW, head m |
> | Dimensionless | $\Omega_s = \dfrac{\omega\sqrt{P/\rho}}{(gh)^{5/4}}$ | $\omega$ rad/s, power W, head m, density kg/m³ |

The forms are proportional: the metric value is 3.81 times the English value, and $N_s(\text{metric}) \approx 165.8\,\Omega_s$ for water. The SI-looking form $0.2623\,N\sqrt{\text{kW}}/h^{5/4}$ returns the **English** value from kW and m data, as [[Hydroelectric Power Plants]] Section 7.5 shows.

The ranges that place the runner (metric form; [[Hydroelectric Power Plants]] Section 5.1):

| Runner | Slow | Medium | Fast | English equivalent |
|---|---|---|---|---|
| Pelton | 5 to 15 | 16 to 30 | 31 to 70 | 1.3 to 18 |
| Francis | 60 to 150 | 151 to 250 | 251 to 400 | 16 to 105 |
| Kaplan | 300 to 450 | 451 to 700 | 701 to 1100 | 79 to 288 |

![[5.4-08-specific-speed-bands.png|560]]
*Specific-speed bands by runner type, metric form. Slides 23 and 32 of Agulan L6.0.*

The relation between specific speed and head explains the bands. At a fixed power and speed, $N_s \propto h^{-5/4}$: **high head means low specific speed**, which is the Pelton wheel; low head means high specific speed, which is the propeller and Kaplan machine. Specific speed also measures the shape: a runner of small $N_s$ is narrow with a large diameter for its flow; a runner of large $N_s$ passes much flow through a small diameter.

> [!warning] Convention flag: which specific speed?
> The ALCO problems use the **English** form (rpm, hp, ft, with 1 hp = 0.746 kW and 1 m = 3.281 ft). Agulan's band table is **metric**. The value 71 is a Francis runner on the English scale ($71 \times 3.81 = 272$ metric) but the top of the Pelton range on the metric scale: check the form before reading a band. Two ALCO items (Nos. 22 and 27) also take the specific speed from "MRII charts and tables" that the problem does not print (33 at 418 ft, 29 at 472 ft); the chart value is quoted from the key *(ALCO, Hydro-electric Plant Nos. 22 and 27, pp. 211 and 213; [[Hydroelectric Power Plants]] Worked Example 10)*.

> [!example] Worked Example 8. Specific speed and the type it implies (ALCO, Hydro-electric Plant No. 7, p. 203; selection check, board-style)
> **Part A.** In a hydro-electric plant the brake power is 1800 kW, running at 450 rpm under a net head of 30 m. Determine the specific speed of the turbine *(choices 60.29, 65.29, 75.29, 71.29)*.
>
> **Step 1. Convert to English units.**
>
> $\text{hp} = \dfrac{1800}{0.746} = 2412.9$; $\quad h = 30(3.281) = 98.43\ \text{ft}$
>
> **Step 2. Specific speed.**
>
> $N_s = \dfrac{N\sqrt{\text{hp}}}{h^{5/4}} = \dfrac{450\sqrt{2412.9}}{(98.43)^{1.25}} = 71.3$
>
> **Step 3. Metric form and band.** $N_s = \dfrac{450\sqrt{1800}}{30^{1.25}} = 271.9$, which equals $71.3 \times 3.81$; it lies in the **fast Francis** band (251 to 400).
>
> > [!success] Answer
> > 71.3 (choice D). A Francis runner.
>
> **Part B.** A turbine is to give 25,000 bhp at 500 rpm under a net head of 5350 ft. What type?
>
> $N_s = \dfrac{500\sqrt{25{,}000}}{(5350)^{1.25}} = 1.73$ (English) $= 6.6$ (metric): the **Pelton** band, slow end. The head of 1630 m agrees: above the 396 m limit for reaction machines.

> [!example] Worked Example 9. Number of identical units from the specific speed (board-style)
> A site has a net head of 1000 ft and a flow of 1500 ft³/s. Identical turbines of efficiency 88 %, running at 180 rpm, have a specific speed of 5.0 (English). How many are needed?
>
> **Basis.** Water weighs 62.4 lb/ft³; 1 hp = 550 ft·lb/s; the specific speed is the value for one unit and is not to be exceeded.
>
> **Step 1. Total power.**
>
> $\text{hp}_{\text{total}} = \dfrac{(62.4)(1500)(1000)(0.88)}{550} = 149{,}760\ \text{hp}$
>
> **Step 2. Power of one unit.** From $N_s = N\sqrt{\text{hp}}/h^{5/4}$:
>
> $\sqrt{\text{hp}} = \dfrac{N_sh^{5/4}}{N} = \dfrac{5.0\,(1000)^{1.25}}{180} = 156.2$; $\quad \text{hp}_1 = 24{,}400\ \text{hp}$
>
> **Step 3. Units.**
>
> $n = \dfrac{149{,}760}{24{,}400} = 6.14$, so **7 units**; with 7 the power per unit is 21,394 hp and $N_s = 4.68$, below 5.0. With 6 units $N_s$ would be 5.06, above the value.
>
> > [!success] Answer
> > 7 turbines (round up so that no unit exceeds the specific speed).

> [!example] Worked Example 10. Number of generator poles from the specific speed (board-style)
> A turbine works under a design head of 2500 ft with a flow of 60 ft³/s. Efficiency is 85 % and the specific speed is 4.0 (English). Find the number of poles of the 60-Hz generator it drives.
>
> **Step 1. Power.** $\text{hp} = \dfrac{(62.4)(60)(2500)(0.85)}{550} = 14{,}465\ \text{hp}$
>
> **Step 2. Speed.** $N = \dfrac{N_sh^{5/4}}{\sqrt{\text{hp}}} = \dfrac{4.0\,(2500)^{1.25}}{\sqrt{14{,}465}} = \dfrac{4.0(17{,}677.7)}{120.27} = 587.9\ \text{rpm}$
>
> **Step 3. Poles.** $P = \dfrac{120f}{N} = \dfrac{7200}{587.9} = 12.25$. Poles are **even integers**: 12 poles (600 rpm), with $N_s = 4.08$ at that speed.
>
> > [!success] Answer
> > 12 poles.

> [!note] Rounding conventions
> The pole count must come out even, so round to the nearest even number (12.25 to 12; 9.93 to 10). When the problem says a runaway speed "is not to exceed" a value, the rated speed is the nearest standard speed whose runaway stays within it (Section 9, Example 13).

### 7.2 Unit quantities and similarity laws

*(standard textbook result)*

For one turbine whose head changes, the speed, flow and power scale with the head as in the table; the **unit quantities** are the values at 1 m of head.

| Quantity | Relation at fixed runner | Unit value |
|---|---|---|
| Speed | $N \propto \sqrt{H}$ | $N_u = N/\sqrt{H}$ |
| Flow | $Q \propto \sqrt{H}$ | $Q_u = Q/\sqrt{H}$ |
| Power | $P \propto H^{3/2}$ | $P_u = P/H^{3/2}$ |

For **geometrically similar** turbines of runner diameter $D$ working at corresponding points (same velocity triangles):

$$\frac{ND}{\sqrt{H}} = \text{const}, \qquad \frac{Q}{D^2\sqrt{H}} = \text{const}, \qquad \frac{P}{D^2H^{3/2}} = \text{const}$$

and the specific speed is the same for both, since it is built to be independent of size. For a **model** and its **prototype**, with the efficiency of the larger machine somewhat higher (**scale effect**), the **Moody** correction estimates

$$1 - \eta_p = (1 - \eta_m)\left(\frac{D_m}{D_p}\right)^{1/5}$$

*(standard textbook result; the exponent is 0.2 in Moody's form and other values are used)*.[^moody]

> [!example] Worked Example 11. Head change, impulse-wheel speed and a model test (board-style)
> **Part A.** A turbine at 50 m head runs at 300 rpm, passes 10 m³/s and develops 3500 kW. What are its speed, flow and power at 40 m head?
>
> $N = 300\sqrt{40/50} = 268.3\ \text{rpm}$; $\quad Q = 10\sqrt{0.8} = 8.944\ \text{m}^3/\text{s}$; $\quad P = 3500(0.8)^{1.5} = 2504\ \text{kW}$
>
> Unit values: $N_u = 42.43$, $Q_u = 1.414$, $P_u = 9.899$ (SI, head in m). The efficiency, $P/(\gamma QH) = 0.714$, is unchanged between the two heads.
>
> **Part B.** An impulse wheel produces 125 hp under a head of 210 ft at its best speed. By what percentage must the speed rise for a head of 290 ft, and what is the power?
>
> The best speed is a fixed fraction of $\sqrt{2gH}$, so $N \propto \sqrt{H}$: $\sqrt{290/210} = 1.1751$, an increase of **17.5 %**. Power: $125(290/210)^{1.5} = 202.9\ \text{hp}$.
>
> **Part C.** A 0.30 m model runner is tested at 6 m head: 1200 rpm, 0.15 m³/s, 7.5 kW (efficiency 0.85). The prototype has $D_p = 2.4$ m and works at 60 m. Find its speed, flow and power.
>
> $\dfrac{D_p}{D_m} = 8$; $\quad \dfrac{H_p}{H_m} = 10$
>
> $N_p = N_m\dfrac{D_m}{D_p}\sqrt{\dfrac{H_p}{H_m}} = 1200\left(\dfrac{1}{8}\right)(3.1623) = 474.3\ \text{rpm}$
>
> $Q_p = Q_m(8)^2(3.1623) = 30.36\ \text{m}^3/\text{s}$
>
> $P_p = P_m(8)^2(10)^{1.5} = 15{,}179\ \text{kW}$ (same efficiency)
>
> Specific speed check: model $\dfrac{1200\sqrt{7.5}}{6^{1.25}} = 350.0$; prototype $\dfrac{474.3\sqrt{15{,}179}}{60^{1.25}} = 350.0$. The same, as it must be (a fast Francis runner).
>
> Moody: $\eta_p = 1 - 0.15\left(\dfrac{0.30}{2.4}\right)^{0.2} = 1 - 0.15(0.6598) = 0.901$, so the prototype delivers about $0.901(9.81)(30.36)(60) = 16{,}100\ \text{kW}$.
>
> > [!success] Answer
> > A: 268 rpm, 8.94 m³/s, 2504 kW. B: 17.5 % faster, 203 hp. C: 474 rpm, 30.4 m³/s, 15.2 MW at equal efficiency (about 16.1 MW with the Moody step-up).

### 7.3 Choosing the turbine

*(Agulan L6.0, slide 32, through [[Hydroelectric Power Plants]] Section 5.5; Capote & Mandawe PPE p. 521)*

Selection starts from the **net head** and the **power**, then confirms with the specific speed: head and power fix a speed range, the generator fixes the speed from its poles, and the combination must fall in the band of the chosen runner.

| Net head | Turbine |
|---|---|
| up to 21 m (70 ft) | propeller (Kaplan if the flow varies) |
| 21 to 34 m | propeller or Francis |
| 34 to 244 m (110 to 800 ft) | Francis |
| 244 to 396 m | Francis or impulse |
| above 396 m (1300 ft) | impulse (Pelton) |

For a given head the first aim is the **highest specific speed** the cavitation limit (Section 8) permits, since it gives the smallest, cheapest machine and generator; the cavitation limit grows more severe with specific speed and sets the ceiling.

---

## 8. Draft tube, cavitation and the Thoma factor

*(standard textbook result; Cengel and Cimbala Ch. 14. The functions of the draft tube are also board definitions, ALCO Elements and [[Hydroelectric Power Plants]] Section 4)*

### 8.1 What the draft tube does

A reaction runner is submerged in water that fills its passages, so its exit is at a pressure that can be **below atmospheric**. The **draft tube**, an expanding passage from the runner exit to the tailwater, does two things:

1. It lets the turbine be **set above the tailwater** without losing that height of head. The water in the tube hangs as a column from the runner to the tailwater level, and the low pressure at the runner exit takes up the height $H_s$.
2. It is a **diffuser**: as the area grows the velocity falls from $V_2$ at the top to $V_3$ at the exit, and the velocity head $(V_2^2 - V_3^2)/2g$, less friction, is recovered as pressure. It reduces the exit loss $V_3^2/2g$ to a small value and raises the effective head. The recovery matters most for low-head, high-flow machines, in which the exit velocity head is a large part of the head.

The **draft-tube efficiency** is the part of the entering velocity head that is recovered:

$$\eta_d = \frac{(V_2^2 - V_3^2)/2g - h_f}{V_2^2/2g}$$

The pressure at the top (section 2) comes from the energy equation from section 2 to the tailwater level directly above the tube exit (section 3, pressure atmospheric):

$$\frac{p_2}{\gamma} = H_a - H_s - \frac{V_2^2 - V_3^2}{2g} + h_f$$

$H_a$ is the atmospheric pressure head, $H_s$ the **setting**: the height of the runner exit above the tailwater. The pressure falls as $H_s$ and the recovered velocity head rise.

![[5.4-07-draft-tube-setting-and-pressure.png|620]]
*The setting $H_s$ of the runner above the tailwater (left) and the absolute pressure head along the draft tube of Example 12 (right), which falls to 4.22 m of water at the top.*

> [!tip] Quick fact
> - Draft-tube functions: (1) set the turbine above the tailwater without losing head; (2) reduce the exit loss and raise the net head *(ALCO Elements; [[Hydroelectric Power Plants]])*.
> - An impulse turbine has **no** draft tube; a **reaction** turbine always has one.
> - The pressure at the runner exit is **below atmospheric**; the lower, the nearer cavitation.

### 8.2 Cavitation and the Thoma factor

If the absolute pressure at any point in the flow falls to the **vapour pressure** $p_v$ of the water at its temperature, vapour cavities form and collapse where the pressure recovers. The result is noise, vibration, loss of power and efficiency, and **pitting** of the metal, most often on the suction side of the blades near the runner exit and at the top of the draft tube. Pitting limits the life of the runner.

> [!info] Thoma cavitation factor
> The **Thoma factor** $\sigma$ is the net positive suction head of the turbine divided by the net head:
>
> $$\sigma = \frac{H_a - H_v - H_s}{H}$$
>
> $H_a$ = atmospheric pressure head, $H_v$ = vapour pressure head (both absolute, in m of water), $H_s$ = setting above the tailwater (positive when the runner is above it), $H$ = net head.[^sigma-ref] A turbine is free of cavitation when $\sigma > \sigma_c$, the **critical** value found by test for that runner, which rises with specific speed. Equivalent form: $H_s < H_a - H_v - \sigma_cH$.

This is the pump NPSH relation of [[Pumps]] Section 7 applied to the turbine: the head available above the vapour pressure, here divided by $H$ so that the criterion holds for any size. Three consequences:

- **High specific speed, small $H_s$.** A fast runner (Kaplan) has a large $\sigma_c$ and must be set low, even below the tailwater; a slow runner (Francis at high head) tolerates a larger $H_s$.
- **Altitude.** $H_a$ falls with elevation (about 1.2 m for each 1000 m, from the standard atmosphere), so a site at altitude needs a lower setting.
- **Warm water.** $H_v$ rises with temperature, which lowers the permitted setting slightly.

> [!example] Worked Example 12. Draft tube pressure, efficiency and Thoma factor (board-style)
> A Francis turbine of 45 m net head discharges through a draft tube. The runner outlet is 4.0 m above the tailwater. The velocity at the top of the draft tube is 7.0 m/s, at the exit 1.2 m/s, and the friction loss in the tube is 0.30 m. The water is at 20 °C ($p_v = 2.339$ kPa, $\rho = 998.2\ \text{kg/m}^3$); the atmospheric pressure is 101.325 kPa. Find the pressure at the top of the tube, the tube efficiency, $\sigma$, and the largest setting if the critical $\sigma_c$ is 0.10.
>
> **Step 1. Pressure heads.**
>
> $H_a = \dfrac{101{,}325}{(998.2)(9.81)} = 10.347\ \text{m}$; $\quad H_v = \dfrac{2339}{(998.2)(9.81)} = 0.239\ \text{m}$
>
> **Step 2. Pressure at the top.**
>
> $\dfrac{V_2^2 - V_3^2}{2g} = \dfrac{49 - 1.44}{19.62} = 2.424\ \text{m}$
>
> $\dfrac{p_2}{\gamma} = 10.347 - 4.0 - 2.424 + 0.30 = 4.223\ \text{m (abs)}$, that is 41.4 kPa absolute or **60.0 kPa vacuum**.
>
> **Step 3. Draft-tube efficiency.**
>
> $\eta_d = \dfrac{2.424 - 0.30}{49/19.62} = \dfrac{2.124}{2.497} = 0.850$
>
> **Step 4. Thoma factor.**
>
> $\sigma = \dfrac{10.347 - 0.239 - 4.0}{45} = 0.1357$, greater than $\sigma_c = 0.10$: no cavitation.
>
> **Step 5. Largest setting for $\sigma_c = 0.10$.**
>
> $H_s < 10.347 - 0.239 - 0.10(45) = 5.61\ \text{m}$. At a site 1000 m above sea level ($H_a = 9.18$ m) the limit becomes 4.44 m.
>
> > [!success] Answer
> > $p_2/\gamma = 4.22$ m absolute (60 kPa vacuum); $\eta_d = 85.0$ %; $\sigma = 0.136$; $H_{s,\max} = 5.61$ m (4.44 m at 1000 m altitude).

---

## 9. Runaway speed, governing and water hammer

### 9.1 Runaway speed

> [!info] Runaway speed
> The speed a turbine reaches at **full gate opening when the load is lost and the governor does not act**: the runner accelerates until the torque of the water falls to zero. The generator and the rotating parts are designed to withstand it *(Capote & Mandawe PPE through [[Hydroelectric Power Plants]]; ALCO Hydro-electric Plant No. 27)*.

For a Pelton wheel the torque vanishes when the bucket moves as fast as the jet, $u = V_1$, since there is no relative velocity left to turn. The best speed is $u = V_1/2$, so the **ideal** runaway ratio is 2; with bucket friction and windage it is a little less. Typical ratios of runaway to rated speed *(standard textbook result, approximate)*: **Pelton about 1.8 to 1.9; Francis about 1.8 to 2.2; Kaplan up to about 2.5 to 3**.[^runaway]

### 9.2 Governing

The load of a generator changes from moment to moment while the speed must stay at the synchronous value. The **governor** compares the shaft speed with the set speed and drives a pressure-oil **servomotor** that moves the flow-control element: the **wicket gates** of a reaction turbine (this is the way a Francis turbine's speed is regulated), the **spear (needle) valve** of a Pelton nozzle, and for a Kaplan turbine the gates together with the runner blades.

![[5.4-09-governing-loop.png|580]]
*Governing loop of a hydraulic turbine: speed sensor, governor, oil servomotor, flow-control element. A surge tank and a relief valve protect the penstock from the pressure rise caused by quick closure.*

A **Pelton** wheel needs a special arrangement on sudden load rejection. Closing the spear valve quickly would raise the penstock pressure; instead a **jet deflector** swings into the jet to divert it from the buckets at once, and the spear closes slowly. A **Kaplan** turbine keeps the blade angle and gate opening on a **cam** relation (the best efficiency for each flow) and so is called double regulated; a **propeller** turbine has gates only.

### 9.3 Water hammer

Stopping the flow in a penstock at once turns its kinetic energy into pressure, a wave that travels up and down the pipe at the pressure-wave speed $a$. For a closure faster than the wave takes to go to the reservoir and return, $t_c < 2L/a$ (the **critical time**), the rise is the full **Joukowsky** value *(standard textbook result)*:

$$\Delta p = \rho\,a\,\Delta V, \qquad \Delta H = \frac{a\,\Delta V}{g}$$

A slower closure gives a smaller rise. The **surge tank**, a free-surface tank at the foot of the headrace ([[Hydroelectric Power Plants]] Section 4), takes up the change of flow and protects the headrace; the governor times are chosen to limit both the pressure rise and the speed rise.

> [!example] Worked Example 13. Rated speed from the runaway limit, and a water-hammer rise (ALCO, Hydro-electric Plant No. 27, ME Board October 1989, pp. 212 to 213; board-style)
> **Part A.** A 20 MW generator (efficiency 96 %) is directly coupled to a vertical Francis turbine of efficiency 80 %. The gross head is 150 m with a head loss of 4 % of it. The runaway speed is not to exceed 750 rpm. Find the rated speed *(choices 300, 500, 400, 600)*.
>
> **Step 1. Net head and turbine power.**
>
> $h = 150 - 0.04(150) = 144\ \text{m} = 472.4\ \text{ft}$; $\quad \text{hp} = \dfrac{20{,}000}{(0.96)(0.746)} = 27{,}927\ \text{hp}$
>
> **Step 2. Speed from the specific speed.** The key reads $N_s = 29$ for a Francis turbine at this head from a chart (not derivable from the data):
>
> $N = \dfrac{N_sh^{5/4}}{\sqrt{\text{hp}}} = \dfrac{29\,(472.5)^{1.25}}{\sqrt{27{,}927}} = 382\ \text{rpm}$
>
> The nearest standard (synchronous) speed is 400 rpm, 18 poles.
>
> **Step 3. Runaway check.** $750/400 = 1.875$, inside the usual Francis range of 1.8 to 2.2. The same limit gives the rated speed from the other direction: $750/2.2$ to $750/1.8$ is 341 to 417 rpm, which contains both 382 and 400.
>
> **Part B.** A steel penstock with a pressure-wave speed of 1000 m/s carries water of density 998.2 kg/m³. A valve closes in less than $2L/a$ and the velocity falls by 3.0 m/s. The rise in pressure and head are
>
> $\Delta p = (998.2)(1000)(3.0) = 2.99\ \text{MPa}$; $\quad \Delta H = \dfrac{(1000)(3.0)}{9.81} = 305.8\ \text{m}$
>
> For a 600 m penstock the critical time is $2L/a = 2(600)/1000 = 1.2$ s: closure in more than 1.2 s lowers the rise.
>
> > [!success] Answer
> > A: rated speed 400 rpm (18 poles), runaway ratio 1.875. B: 2.99 MPa, or 306 m of water.

---

## 10. Self-checks

> [!question]- 1. Why does the net head of a reaction turbine include the height $z$ of the casing above the tailwater, while that of a Pelton turbine does not?
> > [!success]- Answer
> > A reaction runner is full of water and discharges into a draft tube that dips below the tailwater; the draft tube is a column of water that holds the pressure at the runner exit below atmospheric, so the height of the casing above the tailwater is regained and counts as head. A Pelton wheel hangs in air at atmospheric pressure above the tailwater; the water leaves the buckets in free air and falls, so that height is lost and the head ends at the nozzle.

> [!question]- 2. A Pelton wheel reaches its best efficiency at a bucket speed of half the jet speed. Why, and why is the maximum below 100 %?
> > [!success]- Answer
> > At $u = V_1/2$ the relative speed is $V_1/2$; a bucket that reverses it exactly gives the water an absolute exit velocity of zero, so no kinetic energy is carried away. A real bucket turns the jet through 160 to 170 degrees, not 180, and friction makes $V_{r2} < V_{r1}$, so the water leaves with some velocity and the maximum is $(1 + k\cos\beta)/2$. For $k = 0.95$ and $\beta = 15^\circ$ that is 95.9 %.

> [!question]- 3. In the inlet triangle of a Francis runner the blade angle is raised from 90 to 110 degrees (from the direction of $u$) with the flow and speed unchanged. What happens to $V_{u1}$, $\alpha_1$ and the Euler head?
> > [!success]- Answer
> > $V_{u1} = u_1 + V_{f1}\cot\beta_1$, and $\cot 110^\circ < 0$, so $V_{u1}$ falls below $u_1$ (for $V_{f1} = 10.6$ m/s, from 37.7 to 33.8 m/s). The guide-vane angle $\alpha_1 = \tan^{-1}(V_{f1}/V_{u1})$ rises, from 15.7 to 17.4 degrees, and the Euler head $u_1V_{u1}/g$ falls from 144.9 m to 130.0 m.

> [!question]- 4. A turbine's specific speed is given as 4.0 and the problem gives the power in kW and the head in metres. What must be done before using $N_s = N\sqrt{\text{hp}}/h^{5/4}$?
> > [!success]- Answer
> > Convert the power to horsepower (divide kW by 0.746) and the head to feet (multiply m by 3.281), since the ALCO specific speed is the English form. Using kW and m directly gives the metric value, 3.81 times larger.

> [!question]- 5. For 25,000 bhp at 500 rpm under 5350 ft, which turbine? Give the reason in numbers.
> > [!success]- Answer
> > $N_s = 500\sqrt{25{,}000}/5350^{1.25} = 1.73$ (English), 6.6 (metric): the slow end of the Pelton range. The head, 1630 m, is also far above the 396 m limit for reaction machines. Impulse (Pelton).

> [!question]- 6. A Kaplan turbine is moved from a 24 m site at sea level to a site at 2000 m altitude with the same setting. What happens to $\sigma$?
> > [!success]- Answer
> > $H_a$ falls from 10.35 m to about 8.1 m, so with $H_v = 0.24$ m and $H_s = 4.0$ m the numerator falls from 6.11 m to about 3.9 m; $\sigma$ falls by about 36 % and may drop below $\sigma_c$. The setting must be lowered by about the same 2.2 m.

> [!question]- 7. Why does a Pelton wheel keep a high efficiency at part load, while a propeller turbine does not?
> > [!success]- Answer
> > The spear valve reduces the **flow** and leaves the jet velocity unchanged, so the velocity triangles and the bucket efficiency stay the same. A propeller turbine has fixed blades matched to one flow; at other flows the water meets the blade at an incidence angle, with shock losses, and the Kaplan type restores the match by turning the blades.

> [!question]- 8. A hydro turbine's runaway speed must not exceed 900 rpm. Estimate the rated speed for a Francis turbine and say which synchronous speeds on a 60-Hz system are suitable.
> > [!success]- Answer
> > Rated speed is about $900/2.2 = 409$ to $900/1.8 = 500$ rpm. The synchronous speeds are $7200/\text{poles}$: 450 rpm (16 poles) lies in the range; 514 rpm (14 poles) is slightly above it.

---

## Board-Exam Solving Guide (Under 3 Minutes)

The board's hydraulic-turbine problems fall into six recurring types; Patterns 1 to 5 are numerical, Pattern 6 is recall. The head-from-levels and annual-energy chain (Pattern 1) is only restated here; its worked forms are in [[Hydroelectric Power Plants]].

### Pattern 1. Head, water power, brake power, generator output

**Spot it.** Headwater and tailwater levels, a percentage head loss, a flow in m³/s or m³/min, "turbine efficiency", "generator efficiency", "annual energy".

**3-Minute Steps.**

1. $h_g = $ headwater level $-$ tailwater level; $h = h_g - h_L$ ($h_L$ is usually a percentage **of the gross head**).
2. $Q$: from $A v$, from m³/min divided by 60, or from the rated power.
3. Water power $= 9.81\,Q\,h$ kW.
4. Brake power $= e_t \times$ water power; generator output $= e_g \times$ brake power. Overall: multiply all three.
5. Energy per year: kW $\times$ 8760 h $\times$ (load factor or efficiency given).

**Traps and conventions.** A Pelton turbine "installed $x$ m below the head gate" has gross head $x$ (no tailwater term); a Francis gauge reading adds $p/\gamma + V^2/2g + z$ to the tailwater; "net head" given means no further loss is to be taken.

**Sanity check.** Overall plant output is about 8.5 to 9 kW for each m³/s per metre of head.

### Pattern 2. Efficiency chain

**Spot it.** "Mechanical efficiency", "volumetric efficiency", "hydraulic efficiency", "total efficiency" in one stem, and a head labelled "effective" or "total".

**3-Minute Steps.**

1. $e_h = e_o/(e_m e_v)$; $e_m = e_o/(e_h e_v)$; $e_v = 1$ if leakage is "negligible" or not given.
2. Decide whether the stated head is the one supplied to the turbine (then utilized head $= e_h h$) or the one the runner uses (then supplied head $= h_u/e_h$).

**Traps and conventions.** The ALCO key for "effective head 40 m; find total head" multiplies (34.72 m), while another reviewer set divides; choose by the wording and check which number is among the choices (Example 1, [^effective-head]).

**Sanity check.** A hydraulic efficiency is above the overall efficiency and below 1.

### Pattern 3. Specific speed: speed, poles, units, power

**Spot it.** "Specific speed of the turbine is ... rpm", "how many poles", "how many identical turbines", "maximum power delivered".

**3-Minute Steps.**

1. Convert: hp = kW/0.746, head in ft = m $\times$ 3.281, $N$ in rpm.
2. Find the unknown from $N_s = N\sqrt{\text{hp}}/h^{5/4}$: speed $= N_sh^{5/4}/\sqrt{\text{hp}}$; power per unit $= (N_sh^{5/4}/N)^2$.
3. Poles $= 7200/N$ for 60 Hz, rounded to an even integer.
4. Units $=$ total power / power per unit, **rounded up**.
5. Generator output $=$ hp $\times 0.746 \times e_g$.

**Traps and conventions.** English specific speed in ALCO items, metric in Agulan's band table (ratio 3.81). Specific speed uses the power of **one** unit. Some items take $N_s$ from "MRII charts" not printed in the stem; use the number the key gives.

**Sanity check.** Pelton below 18, Francis 16 to 105, Kaplan 79 to 288 (English); the poles come out between 6 and 40.

### Pattern 4. Pelton wheel: diameter, speed factor, jets

**Spot it.** "Peripheral coefficient", "speed ratio 0.45", "wheel size", "nozzle diameter to pitch circle", "number of jets".

**3-Minute Steps.**

1. Head at the nozzle: $h = p/\gamma + V^2/2g$ (or given).
2. $u = \phi\sqrt{2gh}$; $D = 60u/(\pi N)$ with $N$ in rpm; $d = D/m$; $Z = 15 + m/2$.
3. One jet: $V_1 = \sqrt{2gh}$ (or $C_v\sqrt{2gh}$), $Q_j = \tfrac{\pi}{4}d^2V_1$, $P_j = 9.81\,Q_jh$; jets $= P/P_j$, rounded up.
4. Bucket force and power: $F = \rho Q(V_1 - u)(1 + k\cos\beta)$, $P = Fu$.

**Traps and conventions.** Mixing rev/s with rpm gives a factor of 60. Use $C_v = 1$ unless given. The jet count is on water power unless an efficiency is stated.

**Sanity check.** The bucket moves at about 0.45 of $\sqrt{2gh}$, so $u$ is less than the jet speed; the wheel is 5 to 25 times the jet diameter.

### Pattern 5. Change of head, speed or size

**Spot it.** "By what percent should the speed be increased for a ... head", "at a new head", model and prototype.

**3-Minute Steps.**

1. $N_2/N_1 = \sqrt{H_2/H_1}$; $Q_2/Q_1 = \sqrt{H_2/H_1}$; $P_2/P_1 = (H_2/H_1)^{3/2}$.
2. For a different size: $N \propto \sqrt{H}/D$, $Q \propto D^2\sqrt{H}$, $P \propto D^2H^{3/2}$.

**Traps and conventions.** Power goes as the **three-halves** power of head, not the square root. Size scaling for the specific speed gives the same value for both.

**Sanity check.** $\sqrt{290/210} = 1.175$: a 38 % rise in head gives a 17.5 % rise in speed.

### Pattern 6. Velocity triangle for a reaction runner

**Spot it.** "Guide-vane angle", "blade angle", "non-separating flow", "runner entrance", with $r_1$, $B_1$, $N$, $Q$.

**3-Minute Steps.**

1. $u_1 = 2\pi N r_1/60$; $V_{f1} = Q/(2\pi r_1B_1)$.
2. $V_{u1} = u_1 + V_{f1}\cot\beta_1$ ($\beta_1$ from the direction of $u$); $\alpha_1 = \tan^{-1}(V_{f1}/V_{u1})$.
3. Euler head $H_e = u_1V_{u1}/g$ for no outlet whirl; power $= \rho g Q H_e$.

**Traps and conventions.** The angle convention (from $u$ or from the backward tangent) changes the sign of the cotangent term[^beta-conv]; $B_1$ is in metres.

**Sanity check.** $V_{u1} < u_1$ for a backward-leaning blade; $V_1^2/2g$ is below the net head.

### Pattern 7. Recall items (types, parts, definitions)

| Prompt | Answer |
|---|---|
| Intake pipe from the dam to the turbine | Penstock |
| Conducts water around the turbine | Spiral casing |
| Movable vanes actuated by the governor | Wicket gates |
| Lets the turbine be set above tailwater; recovers exit velocity | Draft tube |
| Turbine, draft tube and related parts together | Setting |
| Fixes the flow of a Francis turbine and so regulates its speed | Wicket gate |
| Low head, high discharge | Propeller or Kaplan |
| Propeller type with adjustable guide vanes and blades | Kaplan |
| Inward-flow reaction turbine | Francis |
| Jet strikes buckets; impulse turbine | Pelton wheel |
| Free-surface tank at the end of the headrace | Surge tank |
| Moves the Kaplan blades with the gates | Oil servomotor |
| No-load speed when the governor fails | Runaway speed |
| Channel carrying water away from the turbine | Tailrace |

*(ALCO, Elements Nos. 4, 67, 78, 188 and 245; [[Hydroelectric Power Plants]] Sections 4 and 5)*

---

## Appendix A. Formula sheet

**Heads and efficiencies**

| Relation | Formula |
|---|---|
| Net head, reaction turbine | $h = \dfrac{p}{\gamma} + \dfrac{V^2}{2g} + z$ (to the tailwater) |
| Net head, impulse turbine | to the nozzle only; $h = p/\gamma + V^2/2g$ at the nozzle |
| Water power | $P_w = \gamma Q h = 9.81\,Qh$ kW |
| Brake power | $BP = e_oP_w$; $e_o = e_he_me_v$ |
| Hydraulic efficiency | $e_h = h_u/h$ |
| Volumetric efficiency | $e_v = (Q - Q_L)/Q$ |
| Mechanical efficiency | $e_m = BP/\text{blade power}$ |
| Generator speed | $N = 120f/P$ (even $P$) |

**Euler and triangles**

| Relation | Formula |
|---|---|
| Blade speed | $u = \pi DN/60$ |
| Absolute velocity | $V = u + V_r$ (vector) |
| Whirl component | $V_u = u + V_f\cot\beta$ |
| Euler head | $H_e = (u_1V_{u1} - u_2V_{u2})/g$ |
| Hydraulic efficiency (Euler) | $e_h = H_e/h$ |
| Degree of reaction | $R = 1 - (V_1^2 - V_2^2)/(2gH_e)$ |

**Pelton wheel**

| Relation | Formula |
|---|---|
| Jet velocity | $V_1 = C_v\sqrt{2gH}$ |
| Peripheral coefficient | $\phi = u/\sqrt{2gH}$ (0.43 to 0.47) |
| Force on buckets | $F = \rho Q(V_1 - u)(1 + k\cos\beta)$ |
| Runner power | $P = Fu$ |
| Bucket efficiency | $\eta_b = 2\dfrac{u}{V_1}\left(1 - \dfrac{u}{V_1}\right)(1 + k\cos\beta)$ |
| Maximum | at $u/V_1 = 0.5$: $\eta_{b,\max} = (1 + k\cos\beta)/2$ |
| Wheel diameter | $D = 60u/(\pi N)$ |
| Jet ratio, buckets | $m = D/d$; $Z = 15 + m/2$ |
| Flow with $n$ jets | $Q = n\tfrac{\pi}{4}d^2V_1$ |

**Reaction runners**

| Relation | Formula |
|---|---|
| Francis flow | $Q = \pi D_1B_1V_{f1}$ |
| Francis angle | $\tan\alpha_1 = V_{f1}/V_{u1}$ |
| Kaplan flow | $Q = \tfrac{\pi}{4}(D_o^2 - D_b^2)V_f$ |
| Hub ratio | $x = D_b/D_o$ |

**Specific speed and similarity**

| Relation | Formula |
|---|---|
| Specific speed (English) | $N_s = N\sqrt{\text{hp}}/h_{\text{ft}}^{5/4}$ |
| Specific speed (metric) | $N_s = N\sqrt{P_{\text{kW}}}/h_{\text{m}}^{5/4} = 3.81 \times$ English |
| Dimensionless | $\Omega_s = \omega\sqrt{P/\rho}/(gh)^{5/4}$; metric $\approx 165.8\,\Omega_s$ |
| Unit quantities | $N_u = N/\sqrt{H}$; $Q_u = Q/\sqrt{H}$; $P_u = P/H^{3/2}$ |
| Similar machines | $ND/\sqrt{H}$, $Q/(D^2\sqrt{H})$, $P/(D^2H^{3/2})$ constant |
| Moody step-up | $1 - \eta_p = (1 - \eta_m)(D_m/D_p)^{0.2}$ |

**Draft tube, cavitation, water hammer**

| Relation | Formula |
|---|---|
| Draft-tube efficiency | $\eta_d = \dfrac{(V_2^2 - V_3^2)/2g - h_f}{V_2^2/2g}$ |
| Pressure at the top | $p_2/\gamma = H_a - H_s - (V_2^2 - V_3^2)/2g + h_f$ |
| Thoma factor | $\sigma = (H_a - H_v - H_s)/H$; no cavitation if $\sigma > \sigma_c$ |
| Water hammer | $\Delta p = \rho a\Delta V$; critical time $2L/a$ |
| Runaway | Pelton ideal $= 2N$; typical 1.8 to 2.2 (Francis) |

Conversions: 1 hp = 0.746 kW; 1 m = 3.281 ft; water 62.4 lb/ft³ = 9.81 kN/m³; 1 hp = 550 ft·lb/s.

---

## Appendix B. Board traps

1. **Pelton head ends at the nozzle.** "Installed 30 m below the head gate" is a gross head of 30 m; there is no tailwater term (Section 1).
2. **Reaction head runs to the tailwater**, through the draft tube; the gauge reading is $p/\gamma + V^2/2g + z$.
3. **Specific speed has three forms.** The ALCO form is English (rpm, hp, ft); Agulan's bands are metric; the factor is 3.81 (Section 7.1).
4. **Specific speed uses one unit's power.** The units-count problems depend on dividing the total power among the units first.
5. **"MRII charts"** supply a specific speed that the stem does not give (Nos. 22 and 27); use the key's value.
6. **Poles are even.** 12.25 becomes 12, 9.93 becomes 10; 7200/poles gives the speed.
7. **Round the number of units up**, so that no unit exceeds the specific speed.
8. **Effective head versus total head** in the efficiency chain: the key multiplies by $e_h$; check the wording (Example 1).
9. **Peripheral coefficient needs $N$ in rev/s**; with rpm the diameter has a factor 60 in it.
10. **Speed ratio 0.45 may be $u/\sqrt{2gH}$ or $u/V_1$.** With $C_v = 1$ the two are the same; with $C_v = 0.98$ they differ by 2 %.
11. **Power scales as $H^{3/2}$**, speed and flow as $H^{1/2}$.
12. **Beta convention.** From the direction of $u$ (obtuse for a backward blade) or from the backward tangent (acute): the sign of $\cot\beta$ in $V_u = u + V_f\cot\beta$ follows (Section 3.1).
13. **Pelton jet count on water power.** The board counts jets without efficiency; a real wheel needs one more at times (Example 5).
14. **Runaway speed is not rated speed.** A "not to exceed" runaway limit gives a rated speed about half of it for Francis and Pelton (Section 9).
15. **Kaplan versus propeller.** Both are axial and low head; only the Kaplan has adjustable blades.

---

## Appendix C. Source index

**ALCO, PIPE ALCO Book, Hydro-electric Power Plant** (printed pages are the book's own; the PDF page carries two printed pages)

| Printed pages | Items | Placed in |
|---|---|---|
| 198 to 199 | No. 1 net head from annual energy; No. 2 headwater elevation | not worked here (plant head chain, [[Hydroelectric Power Plants]] Worked Example 7) |
| 200 to 203 | Nos. 3 to 10 power, two turbines, specific speed, poles, penstock output | Section 7, Worked Example 8 (No. 7); [[Hydroelectric Power Plants]] Worked Example 10 (Nos. 7 and 8) |
| 204 to 205 | No. 11 annual energy; No. 12 Francis casing head; No. 13 efficiency chain; No. 14 penstock diameter | Section 1, Worked Example 1 (No. 13); Nos. 11, 12, 14 in [[Hydroelectric Power Plants]] |
| 206 to 209 | Nos. 15 to 21 turbine power, income, Pelton output | Section 1 quick fact (No. 20); remainder in [[Hydroelectric Power Plants]] Worked Examples 8 and 9 |
| 210 to 211 | Nos. 22 to 24 Francis, draft tube, poles | Section 7 warning and Section 5 note (Nos. 22 to 24); [[Hydroelectric Power Plants]] Worked Examples 1, 10, 11 |
| 212 to 213 | Nos. 25 to 27 head-water elevation, flow, rated speed with runaway | Section 9, Worked Example 13 (No. 27); Nos. 25, 26 in [[Hydroelectric Power Plants]] |
| 214 to 215 | Nos. 28 to 30 friction factor, reservoir fall, Pelton wheel size | Section 4.2, Worked Example 3 (No. 30); Nos. 28, 29 in [[Hydroelectric Power Plants]] |
| 216 to 217 | Nos. 31 to 35 total head with draft tube, speed factor, minimum flow, reservoir energy | Section 4.2, Worked Example 4 (No. 32); Nos. 31, 33 to 35 in [[Hydroelectric Power Plants]] |

**ALCO, PIPE ALCO Book, Past Board Examination Elements (1994 to 1999)**

| PDF page (printed) | Items | Placed in |
|---|---|---|
| 169 (330 to 331) | No. 4, Francis turbine flow | Section 2 quick fact; Pattern 7 |
| 170 (332 to 333) | water-turbine names (Pelton, Banki) | Section 2.1; Section 2 quick fact |
| 177 (346 to 347) | No. 67, jet on buckets, impulse | Section 2 quick fact; Pattern 7 |
| 178 (348 to 349) | No. 78, low head and high discharge | Section 2 quick fact; Pattern 7 |
| 190 (372 to 373) | No. 188, speed regulation of a Francis turbine | Section 2 quick fact; Section 9.2 |
| 197 (386 to 389) | No. 245, turbine converting all head in a nozzle | Section 2, impulse definition |

**Capote and Mandawe, Industrial Plant Engineering Reviewer**

| Page | Content | Placed in |
|---|---|---|
| VII-48 (PDF p. 195) | Pelton water wheel, dictionary entry | Sections 2 and 4.1 |

**Standard textbook sections** (not taken from the two Philippine books; the chapter numbers of Cengel and Cimbala, *Fluid Mechanics*, and Hibbeler, *Fluid Mechanics*, are cited as Ch. 14 from memory and the page numbers were not checked in the cloud)

| Topic | Placed in |
|---|---|
| Euler equation, velocity triangles, degree of reaction | Section 3 |
| Pelton bucket analysis, number of buckets, jet ratio | Section 4 |
| Francis and Kaplan triangles, hub ratio, speed and flow ratios | Sections 5 and 6 |
| Dimensionless specific speed, unit quantities, model laws, Moody step-up | Section 7 |
| Draft tube, Thoma factor, altitude effect | Section 8 |
| Runaway ratios, governing, Joukowsky relation | Section 9 |

---

[^effective-head]: The stem calls 40 m the "effective head" and asks for the "total head". The key (ALCO No. 13, p. 205) prints $40 \times 0.868 = 34.72$ m, with a choice list of 48.72, 40.72, 46.72 and 34.72; it treats the effective head as the head supplied and the "total head" as the utilized part. A second reviewer set (IBONG PIPE) on nearly the same data divides by $e_h$. Both are one-line operations; the physics of Section 1 allows either, depending on which head the stem means.
[^francis-limit]: The slide table (Francis 34 to 244 m, Francis or impulse 244 to 396 m) and the common board statement "Francis up to about 300 m" are consistent, since 300 m lies in the overlap band; Francis is therefore the usual answer for a head up to about 300 m.
[^beta-conv]: Textbooks differ: some measure $\beta$ from the direction of $u$ (used here, so a backward-leaning blade has $\beta > 90^\circ$ and $V_u = u + V_f\cot\beta$), others from the backward tangent (acute angle, $V_u = u - V_f\cot\beta'$ with $\beta' = 180^\circ - \beta$). The board item with a blade angle of 110 degrees (Worked Example 6) uses the first.
[^jets-count]: The board count divides the power by the jet's water power at full head (4 jets for 25,000 kW under 290 m with 200 mm jets: 3.71, rounded up). A wheel efficiency of 0.88 and $C_v = 0.98$ give 4.30, so 5 jets. The first count is the one the keys use; the second is the physically safer.
[^moody]: Moody's relation is written with the exponent 1/5 by most textbooks and with 1/4 by some; the step-up is small either way (0.901 against 0.911 for Worked Example 11).
[^sigma-ref]: The reference level of $H_s$ differs between texts (the lowest point of the runner exit; the draft-tube inlet; for a Kaplan runner the blade axis). The differences are a fraction of a metre; use the level the problem names.
[^runaway]: The runaway ratios are typical values from the general turbine literature and vary with the specific speed and the maker. They were not checked against a numbered source in the cloud. The Pelton limit of 2 follows from the velocity triangle (Section 9.1).
