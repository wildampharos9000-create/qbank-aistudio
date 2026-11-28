---
type: reading-pack
area: "Power and Industrial Plant Engineering"
subject: Heat Transfer
topic: "Conduction"
subtopic:
  - Conductivity concepts
  - "Plane & composite walls"
  - "Cylinders & insulation"
  - "Convection & film coefficients"
  - Radiation
  - "LMTD & effectiveness"
  - "Sizing & performance"
  - "Types & configuration"
concepts:
  - Fourier's law, thermal conductivity, steady one-dimensional conduction
  - plane wall, composite wall, surface film conductance, overall coefficient U
  - cylindrical wall, composite pipe, insulation, critical radius
  - Newton's law of cooling, Reynolds, Prandtl, Nusselt and Grashof numbers
  - Stefan-Boltzmann law, emissivity, Kirchhoff's law, combined convection and radiation
  - parallel flow, counterflow, condensing and cross-flow exchangers
  - LMTD, AMTD, Q = UA(LMTD), energy balance on both streams, NTU and effectiveness
sources:
  - "ALCO, Philippine ME board problems, Heat Transfer Nos. 3 to 22 (PDF pp. 123-129; printed pp. 238-252)"
  - "Capote and Mandawe, Industrial Plant Engineering, Ch. 1 Heat Transfer, printed pp. I-1 to I-11 (PDF pp. 6-11)"
  - "Standard textbook theory (Holman; Cengel and Boles): marked as standard textbook result in the text"
status: unread
board-subject: PIPE
tags:
  - heat-transfer
  - reading-pack
  - conduction
  - convection
  - radiation
  - heat-exchangers
  - alco
semester: 3rd Year - 1st Semester
---
# Conduction, Convection, Radiation and Heat Exchangers

> [!abstract] Overview
> - **Section 1** names the three modes of heat transfer and gives Fourier's law and typical conductivities.
> - **Section 2** treats the plane wall, the composite wall and the film coefficients, with the overall coefficient $U$ (Examples 1 and 2).
> - **Section 3** treats the cylindrical wall, the composite pipe and pipe insulation (Example 3).
> - **Section 4** covers convection: Newton's law, the dimensionless groups and a standard turbulent correlation.
> - **Section 5** covers radiation, the board's constant for the Stefan-Boltzmann law, and combined convection and radiation (Examples 4 and 5).
> - **Section 6** covers heat exchangers: the four flow arrangements, LMTD against AMTD, $Q = UA\,\Delta t_m$ and the energy balance (Examples 6 to 8).
> - **Section 7** adds the NTU-effectiveness method as a cross-check.
> - A solving guide, self-checks and three appendices close the pack.

**Sources.** The problems come from the ALCO board problem book (Heat Transfer, ME boards 1981 to 1999). It has no teaching text. The teaching spine is Capote and Mandawe, *Industrial Plant Engineering*, Chapter 1 (cited *(Capote Ch. 1, p. I-n)*), with the standard textbook theory (Holman, Cengel) marked *(standard textbook result)*. ALCO problems are cited *(ALCO, Heat Transfer No. n, p. n)* with the book's printed page.

**How to read this pack.** Almost every board heat transfer problem is one of three things: a **series of resistances** ($Q = \Delta t / \sum R$), a **sum of parallel paths** (convection plus radiation), or an **exchanger** ($Q = UA\,\Delta t_m$ together with $Q = mc_p\Delta t$ on each stream). Sections 2 and 3 give the resistances, Section 5 the parallel paths, Section 6 the exchanger.

**Assumed background.** Specific heat and the steam tables from the Thermodynamics 1 packs, and the continuity and viscosity ideas from fluid mechanics. The question-bank notes are [[Conduction]], [[Convection, radiation & combined heat transfer]] and [[Heat exchangers]]; the course page is [[P3A.0 Course Overview]].

## 1. Modes of heat transfer and Fourier's law

**Heat transfer** is the movement of heat from one body to another by conduction, convection or radiation *(Capote Ch. 1, p. I-1)*.

> [!info] The three modes
> - **Conduction**: heat passes by molecular interaction through bodies in contact.
> - **Convection**: heat is carried by the mixing and motion of the particles of a fluid. It is **free (natural)** when the motion comes from density differences caused by temperature, and **forced** when a fan or pump drives the fluid.
> - **Radiation**: heat passes between bodies as electromagnetic waves and needs no medium.
>
> *(Capote Ch. 1, p. I-1)*

For steady, one-directional flow through a homogeneous plane wall, **Fourier's law** gives *(Capote Ch. 1, p. I-1)*:

$$Q = \frac{kA\,(t_1 - t_2)}{x}$$

with $Q$ in W, $A$ in m², $x$ the thickness in m, $t_1 > t_2$ the face temperatures, and $k$ the **thermal conductivity** in W/m·K (the same number as W/m·°C, because only a temperature difference enters).

> [!tip] Quick fact
> The temperature **difference** in a conduction problem is the same in °C and in K. A difference in °F is converted with **5/9**, never with the 32-degree offset. ALCO No. 4 does this: 10.8 °F is a 6 °C difference *(ALCO, Heat Transfer No. 4, p. 239)*.

> [!info] Typical conductivities *(standard textbook result, round figures)*
> | Material | $k$, W/m·K |
> |---|---|
> | Copper | about 390 |
> | Aluminium | about 200 |
> | Steel | about 45 to 60 |
> | Firebrick, common brick | about 0.6 to 1.2 |
> | Window glass | about 1 |
> | Water | about 0.6 |
> | Mineral and magnesia insulation | about 0.03 to 0.07 |
> | Still air | about 0.026 |
>
> Metals conduct best, then non-metallic solids, then liquids, then gases. Good insulation traps still air in small cells.

![[ht-03-exchanger-temperature-profiles.png|620]]
*Fig. 1. Temperature along an exchanger: parallel flow, counterflow and a condenser. Section 6 uses this picture.*

## 2. Plane wall, composite wall and film coefficients

### 2.1 Resistance form

Writing Fourier's law as $Q = \Delta t / R$ gives the **thermal resistance** of a plane layer, $R = x/(kA)$. Layers in series add their resistances, and the same $Q$ passes through every layer at steady state. For slabs 1, 2, 3 *(Capote Ch. 1, p. I-2)*:

$$Q = \frac{A\,(t_1 - t_4)}{\dfrac{x_1}{k_1} + \dfrac{x_2}{k_2} + \dfrac{x_3}{k_3}}$$

### 2.2 Fluid to fluid

Heat reaches a wall from a fluid by convection and leaves it the same way. With surface film conductances $h_i$ (hot side) and $h_o$ (cold side), each film is one more resistance $1/(hA)$ *(Capote Ch. 1, pp. I-2 to I-3)*:

$$Q = \frac{A\,(t_i - t_o)}{\dfrac{1}{h_i} + \dfrac{x_1}{k_1} + \dfrac{x_2}{k_2} + \dfrac{1}{h_o}} \qquad U = \frac{1}{\dfrac{1}{h_i} + \sum\dfrac{x}{k} + \dfrac{1}{h_o}} \qquad Q = UA\,\Delta t$$

$U$ is the **overall conductance (overall coefficient of heat transfer)**, in W/m²·K. A single film obeys $Q/A = h\,(t_{fluid} - t_{surface})$, so a film temperature drop is $\Delta t = (Q/A)/h$.

> [!tip] Quick fact
> **The largest resistance takes the largest temperature drop.** In a wall with a good conductor and two gas films, almost the whole drop is in the films. ALCO No. 10 below puts 600 K of a 1100 K drop across the hot film and only 24 K across the metal.

![[ht-01-composite-wall-network.png|520]]
*Fig. 2. Composite wall with two film resistances, drawn for ALCO No. 10: the temperature falls most across the films and least across the metal.*

> [!example] Worked Example 1. Wall thickness for a limiting wall temperature (ALCO Heat Transfer No. 10, ME Board Oct. 1986)
> A heat exchanger has hot gas at 1145 °C and cold gas at 45 °C. The hot-side film conductance is 230 W/m²·K, the cold-side film conductance 290 W/m²·K, and the metal wall has $k$ = 115 W/m·K. Find the greatest wall thickness so that the wall temperature does not exceed 545 °C. *(ALCO, Heat Transfer No. 10, pp. 242-243)*
>
> **1. Heat flux from the hot film.** The hottest point of the wall is its hot face, at 545 °C:
>
> $q = h_1(1145 - 545) = 230(600) = 138\,000$ W/m²
>
> **2. Same flux through all three resistances**
>
> $\dfrac{1145 - 45}{138\,000} = \dfrac{1}{230} + \dfrac{x}{115} + \dfrac{1}{290}$
>
> $0.007971 = 0.004348 + \dfrac{x}{115} + 0.003448$, so $x/115 = 0.000175$
>
> $x = 0.0201$ m
>
> **3. Check.** The cold face is at $45 + 138\,000/290 = 521$ °C, so the wall drop is 24 K, and $115 \times 24 / 0.0201 = 138\,000$ W/m² agrees.
>
> > [!success] Answer
> > $x \approx$ **20.1 mm** (choice C, 20 mm).
>
> The result is a small difference of nearly equal numbers, so it is sensitive: 21 mm would put the hot face at 545.6 °C. Carry at least four figures in the resistances.

> [!example] Worked Example 2. Surface temperature from a convection and radiation balance (ALCO Heat Transfer No. 19, ME Board Oct. 1995)
> A furnace wall of brick 0.15 m thick ($k$ = 1.2 W/m·K, $\varepsilon$ = 0.8) has an outer surface at 100 °C. The room and its walls are at 25 °C and the outer surface loses heat to the air with $h$ = 20 W/m²·K. Find the inner surface temperature. *(ALCO, Heat Transfer No. 19, p. 249)*
>
> **1. Loss from the outer surface (convection plus radiation, per m²)**
>
> $q_c = 20(100 - 25) = 1500$ W/m²
>
> $q_r = 0.8\,\sigma\,(373^4 - 298^4) = 520$ W/m², using the board constant $\sigma = 5.669 \times 10^{-8}$ W/m²·K⁴ (Section 5)
>
> $q = 1500 + 520 = 2020$ W/m²
>
> **2. Conduction through the brick carries the same flux**
>
> $2020 = \dfrac{1.2\,(t_a - 100)}{0.15}$, so $t_a = 100 + 252.5$
>
> > [!success] Answer
> > $t_a \approx$ **352.5 °C** (choice B).
>
> Leaving out the radiation gives 287.5 °C, so radiation is worth 65 K here and cannot be dropped.

## 3. Cylindrical wall, composite pipe and insulation

### 3.1 Single cylinder

For radial flow through a pipe of inner radius $r_1$, outer radius $r_2$ and length $L$, the resistance is $R = \ln(r_2/r_1)/(2\pi kL)$ *(Capote Ch. 1, p. I-3)*:

$$Q = \frac{t_1 - t_2}{\dfrac{\ln(r_2/r_1)}{2\pi k L}}$$

Unlike the plane wall, the area changes with radius, so the logarithm replaces $x/A$.

### 3.2 Composite pipe and film coefficients

Layers and films add in series *(Capote Ch. 1, pp. I-4 to I-5)*:

$$Q = \frac{t_i - t_o}{\dfrac{1}{A_i h_i} + \dfrac{\ln(r_2/r_1)}{2\pi k_1 L} + \dfrac{\ln(r_3/r_2)}{2\pi k_2 L} + \dfrac{1}{A_o h_o}} \qquad A_i = 2\pi r_1 L,\ A_o = 2\pi r_{outer}L$$

and $Q = U_iA_i\,\Delta t = U_oA_o\,\Delta t$, where $U_i$ and $U_o$ are based on the inside and outside areas respectively. State which area a $U$ belongs to.

![[ht-02-insulated-pipe.png|600]]
*Fig. 3. Insulated steam line: the insulation and the outside air film are two resistances in series (ALCO No. 20).*

> [!info] Critical radius of insulation *(standard textbook result)*
> Adding insulation to a small pipe raises the conduction resistance but also enlarges the outside area for convection. The heat loss is greatest at the **critical radius** $r_c = k_{ins}/h_o$ (cylinder). Insulation increases the loss until the outer radius passes $r_c$. For ordinary insulation on steam pipes $r_c$ is only a few millimetres (0.069/9.36 = 7 mm for ALCO No. 20), so on any real pipe insulation always reduces the loss.

> [!example] Worked Example 3. Steam quality at the end of an insulated line (ALCO Heat Transfer No. 20, ME Board Oct. 1996)
> Saturated steam at 2.05 MPa ($t_{sat}$ = 213.67 °C, $h_f$ = 914.52, $h_{fg}$ = 1885.5, $h_g$ = 2800.0 kJ/kg) flows at 0.125 kg/s through a 10.10 cm pipe, 152 m long, insulated with 5.08 cm of 85% magnesia ($k$ = 0.069 W/m·K). Ambient air is 22 °C with an outside film conductance of 9.36 W/m²·K. Find the steam quality at the end. *(ALCO, Heat Transfer No. 20, pp. 250-251)*
>
> **1. Geometry.** The solution takes 10.10 cm as the diameter of the insulated surface, $r_1$ = 5.05 cm, and $r_2$ = 5.05 + 5.08 = 10.13 cm. Outside area $A_o = 2\pi(0.1013)(152) = 96.75$ m².
>
> **2. Resistances.** The pipe wall and the steam film are neglected.
>
> $R_{ins} = \dfrac{\ln(10.13/5.05)}{2\pi(0.069)(152)} = 0.010563$ K/W; $R_{air} = \dfrac{1}{96.75(9.36)} = 0.001104$ K/W
>
> **3. Heat loss**
>
> $Q = \dfrac{213.67 - 22}{0.010563 + 0.001104} = 16\,427$ W
>
> **4. Steam leaving.** The loss comes out of the steam enthalpy:
>
> $h_2 = 2800.0 - 16.427/0.125 = 2668.6$ kJ/kg
>
> $x = \dfrac{2668.6 - 914.52}{1885.5} = 0.930$
>
> > [!success] Answer
> > $x \approx$ **93%** (choice A).
>
> The insulation is 90% of the total resistance, and the outer surface sits at only about 40 °C. The book prints the air film as "9.36 W/m-K"; the unit is W/m²·K *(footnote 1)*.

## 4. Convection

**Convection** is the transfer of heat by a moving fluid *(Capote Ch. 1, p. I-9)*. Two working forms *(Capote Ch. 1, p. I-11)*:

$$Q = h\,A\,(t_{surface} - t_{fluid}) \quad \text{(Newton's law of cooling)} \qquad Q = \dot m\,c_p\,\Delta t \quad \text{(energy carried by a stream)}$$

> [!info] Dimensionless groups *(Capote Ch. 1, pp. I-9 to I-11)*
> | Group | Form | Meaning |
> |---|---|---|
> | Reynolds, $N_{Re}$ | $\dfrac{VD}{\nu} = \dfrac{\rho VD}{\mu}$ | inertia against viscous force; sets laminar or turbulent flow |
> | Prandtl, $N_{Pr}$ | $\dfrac{\mu c_p}{k}$ | momentum diffusion against heat diffusion |
> | Nusselt, $N_{Nu}$ | $\dfrac{hD}{k}$ | convection against conduction in the fluid layer |
> | Grashof, $N_{Gr}$ | $\dfrac{D^3\rho^2\beta g\,\Delta t}{\mu^2}$ | buoyancy against viscous force; governs free convection |
>
> $\nu = \mu/\rho$ is the kinematic viscosity. Use **dynamic** viscosity $\mu$ in Pa·s, or kinematic $\nu$ in m²/s, never one in place of the other.

> [!tip] Quick fact
> In a pipe, flow is **laminar below $N_{Re} \approx 2300$** and **fully turbulent above about 10,000** *(standard textbook result)*. Turbulence mixes the fluid and raises $h$ many times over the laminar value.

> [!info] Turbulent flow in a pipe: Dittus-Boelter *(standard textbook result)*
> $$N_{Nu} = 0.023\,N_{Re}^{0.8}\,N_{Pr}^{\,n} \qquad n = 0.4 \text{ (fluid heated)},\ 0.3 \text{ (fluid cooled)}$$
>
> valid for $N_{Re} > 10\,000$ and $0.6 < N_{Pr} < 160$ in smooth tubes. For water at $N_{Re}$ = 20,000 and $N_{Pr}$ = 7, $N_{Nu} \approx$ 138, so $h \approx$ 4100 W/m²·K in a 20 mm tube. Gases give $h$ of about 10 to 100 and still air about 5 to 10 W/m²·K, which is why gas films dominate resistance (Example 1).

The ALCO problems in this chapter use these forms directly: a film drop from a given flux ($q = h\Delta t$, No. 9), the Reynolds number (No. 18) and the combined convection and radiation items (Section 5). None of them needs $N_{Nu}$ or $N_{Gr}$.

## 5. Radiation

**Radiation** is heat transfer by electromagnetic waves; anything above absolute zero radiates *(Capote Ch. 1, p. I-8)*. The **Stefan-Boltzmann law** says a black body emits energy proportional to the fourth power of its absolute temperature, and the net exchange between a surface and its surroundings is *(Capote Ch. 1, p. I-8)*:

$$Q = \varepsilon\,\sigma\,A\,(T_1^4 - T_2^4) \qquad \sigma = 5.67\times10^{-8}\ \text{W/m}^2\!\cdot\!\text{K}^4$$

with $T$ in **kelvin** and $\varepsilon$ the **emissivity factor** from 0 to 1.

> [!warning] Convention flag: the board constant
> ALCO writes the law as $Q = 20\,408.4\times10^{-8}\,A\,\varepsilon\,(T_1^4 - T_2^4)$ **J/hr**. Dividing by 3600 gives $\sigma = 5.669\times10^{-8}$ W/m²·K⁴, against the modern $5.670\times10^{-8}$. The difference is 0.02% and does not change any choice. Use 5.67e-8 with watts, or 20,408.4e-8 if the answer is wanted in J/hr.

> [!info] Absorption, reflection and transmission
> A **perfect black body** absorbs all radiation and reflects none. For any body $a + r + t = 1$ (absorptivity, reflectivity, transmissivity) *(Capote Ch. 1, p. I-8)*. **Kirchhoff's law**: for bodies in thermal equilibrium with their surroundings the ratio of total emissive power to absorptivity is the same for all bodies at a given temperature, so a good absorber is a good emitter. **Planck's law** states that the quantity and quality of the emitted radiation depend on the absolute temperature and the material *(Capote Ch. 1, p. I-9)*.

### Combined convection and radiation

A hot surface in a room loses heat by both paths at once. The two heat flows **add**, because they are parallel paths between the same two temperatures *(standard textbook result)*:

$$Q = h_c A\,(t_s - t_\infty) + \varepsilon\sigma A\,(T_s^4 - T_{sur}^4) = (h_c + h_r)A\,(t_s - t_\infty) \qquad h_r = \varepsilon\sigma(T_s^2 + T_{sur}^2)(T_s + T_{sur})$$

When the air and walls are at one temperature this single $h_c + h_r$ is convenient. It also shows why radiation matters: at 200 °C against 25 °C, $h_r$ is about 11 W/m²·K, the same size as natural convection.

![[ht-05-convection-radiation-parallel.png|540]]
*Fig. 4. Convection and radiation from a pipe surface to the room: parallel paths, so the heat flows add (ALCO No. 11).*

> [!example] Worked Example 4. Heat loss from a bare steam pipe (ALCO Heat Transfer No. 11, ME Board Oct. 1985)
> An uninsulated pipe of 70 mm outside diameter has a surface at 200 °C and $\varepsilon$ = 0.80. Air and walls are at 25 °C and the free convection coefficient is 15 W/m²·K. Find the heat loss per unit length. *(ALCO, Heat Transfer No. 11, pp. 243-244)*
>
> **1. Convection**
>
> $Q_c/L = h\pi D\,(t_s - t_\infty) = 15\,\pi(0.07)(175) = 577.3$ W/m
>
> **2. Radiation (temperatures in kelvin: 473 K and 298 K)**
>
> $Q_r/L = \varepsilon\sigma\pi D\,(473^4 - 298^4) = 0.8\,(5.669\times10^{-8})\,\pi(0.07)(473^4 - 298^4) = 420.6$ W/m
>
> **3. Total**
>
> $Q/L = 577.3 + 420.6 = 997.8$ W/m
>
> > [!success] Answer
> > About **998 W/m**. Radiation is 42% of the loss. The equivalent radiation coefficient is $h_r = 420.6/(\pi \times 0.07 \times 175) = 10.9$ W/m²·K.
>
> The choices print the unit as "w/m²"; a loss per unit pipe length is in W/m *(footnote 2)*.

## 6. Heat exchangers

A **heat exchanger** is any device that transfers heat from one substance to another: boiler, condenser, water and oil heaters, evaporators, economizers, fluid coolers, tube banks *(Capote Ch. 1, p. I-5)*.

> [!info] Classification by flow *(Capote Ch. 1, pp. I-6 to I-7)*
> 1. **Hot fluid at constant temperature**, the cold fluid warming: a **steam condenser**.
> 2. **Cold fluid at constant temperature**, the hot fluid cooling: a **steam boiler**.
> 3. **Parallel flow**: both fluids move the same way and both change temperature. Water heaters, oil heaters and coolers.
> 4. **Counterflow**: the fluids move in opposite directions. "Possibly the most favorable kind of fluid heaters and coolers."
> 5. **Cross-flow**: one fluid crosses the other at an angle, as in a tube bank.

Counterflow is favoured because it keeps a larger mean temperature difference, and it is the only arrangement in which the cold stream can leave hotter than the hot stream leaves *(standard textbook result)*.

### 6.1 The rate equations

Two relations apply to every exchanger without a phase change in the streams:

$$Q = U\,A\,\Delta t_m \qquad\text{and}\qquad Q = \dot m_h c_{p,h}(t_{h,in} - t_{h,out}) = \dot m_c c_{p,c}(t_{c,out} - t_{c,in})$$

The second line is an energy balance: heat lost by the hot stream equals heat gained by the cold stream (no loss to the surroundings). For a stream that condenses or boils, replace $mc_p\Delta t$ by $\dot m\,h_{fg}$.

### 6.2 Mean temperature difference

The end differences are $\Delta t_A$ and $\Delta t_B$: the difference between the two fluids at one end, and at the other end. **Which temperatures pair up depends on the flow.**

> [!info] Where the end differences come from
> - **Counterflow**: $\Delta t_A = t_{h,out} - t_{c,in}$ and $\Delta t_B = t_{h,in} - t_{c,out}$ (each end compares streams that meet there).
> - **Parallel flow**: $\Delta t_A = t_{h,in} - t_{c,in}$ and $\Delta t_B = t_{h,out} - t_{c,out}$.
> - **Condenser**: the hot side is at the saturation temperature at both ends, so $\Delta t_A = t_{sat} - t_{c,in}$ and $\Delta t_B = t_{sat} - t_{c,out}$.

> [!info] LMTD and AMTD *(Capote Ch. 1, pp. I-7 to I-8)*
> $$\text{LMTD} = \frac{\Delta t_A - \Delta t_B}{\ln(\Delta t_A/\Delta t_B)} \qquad \text{AMTD} = \frac{\Delta t_A + \Delta t_B}{2}$$
>
> The **log mean** is the exact mean for $Q = UA\,\Delta t_m$ in counterflow and parallel flow (constant $U$ and $c_p$). The **arithmetic mean** is only an approximation, and it is never below the log mean. They agree when the end differences are equal, in which case the log formula is $0/0$ and the common value is used directly (ALCO No. 14).

![[ht-04-lmtd-vs-amtd.png|520]]
*Fig. 5. The ratio LMTD/AMTD against the end-difference ratio: it is 0.99 when the ends differ by half and falls to 0.77 when they differ sevenfold.*

> [!tip] Quick fact
> The log mean is within 4% of the arithmetic mean when the larger end difference is less than twice the smaller. Beyond a ratio of 3 the two differ by 9% or more, so a question that says "arithmetic mean" must be answered with the arithmetic mean.

> [!example] Worked Example 5. AMTD in a counterflow oil heater (ALCO Heat Transfer No. 6)
> A counterflow exchanger heats fuel oil from 30 °C to 90 °C. The heating fluid enters at 140 °C and leaves at 105 °C. Find the **arithmetic** mean temperature difference. *(ALCO, Heat Transfer No. 6, p. 240)*
>
> **1. End differences (counterflow)**
>
> $\Delta t_A = 105 - 30 = 75$ °C (hot outlet meets cold inlet); $\Delta t_B = 140 - 90 = 50$ °C
>
> **2. Means**
>
> $\text{AMTD} = (75 + 50)/2 = 62.5$ °C; $\text{LMTD} = 25/\ln(75/50) = 61.66$ °C
>
> > [!success] Answer
> > AMTD = **62.5 °C** (choice B).
>
> The book's solution works out the log mean and prints 61.66 °C, which is not among the choices. The question asks for the arithmetic mean, so 62.5 is the answer *(footnote 3)*.

> [!example] Worked Example 6. Air cooler: LMTD and cooling water flow (ALCO Heat Transfer Nos. 12 and 13, ME Board Oct. 1981)
> A 16-cylinder turbocharged diesel takes 3000 kg/h of air per cylinder. Air leaves the compressor at 145 °C and a counterflow cooler brings it to 45 °C. Cooling water enters at 30 °C and leaves at 38 °C. Find (a) the log mean temperature difference and (b) the water flow in m³/h. *(ALCO, Heat Transfer Nos. 12 and 13, pp. 244-245)*
>
> **1. LMTD (counterflow)**
>
> $\Delta t_A = 45 - 30 = 15$ °C (air outlet meets water inlet); $\Delta t_B = 145 - 38 = 107$ °C (air inlet meets water outlet)
>
> $\text{LMTD} = \dfrac{107 - 15}{\ln(107/15)} = 46.82$ °C
>
> **2. Water flow.** Air flow is $16 \times 3000 = 48\,000$ kg/h with $c_p$ = 1.0 kJ/kg·K. Heat lost by air equals heat gained by water:
>
> $\dot m_w(4.187)(38 - 30) = 48\,000(1.0)(145 - 45)$, so $\dot m_w = 143\,300$ kg/h
>
> At the mean water temperature of 34 °C, $v_f$ = 0.0010056 m³/kg, so $\dot V = 143\,300(0.0010056) = 144.1$ m³/h.
>
> > [!success] Answer
> > (a) LMTD = **46.82 °C**, choice A (47 °C). (b) Water flow = **144 m³/h**, choice A.
>
> The air gives up 1333 kW. Taking water at 1000 kg/m³ would give 143.3 m³/h, so choose the nearest printed value.

> [!example] Worked Example 7. Heating surface of an oil heater (ALCO Heat Transfer No. 14, ME Board Apr. 1983)
> A counterflow heater warms 100 kg/min of oil ($c_p$ = 2.5 kJ/kg·K) from 35 °C to 100 °C. Exhaust gas ($c_p$ = 1.0 kJ/kg·K) enters at 200 °C at 250 kg/min. The overall coefficient is 75 W/m²·K. Find the heating surface. *(ALCO, Heat Transfer No. 14, pp. 245-247)*
>
> **1. Duty and gas outlet**
>
> $Q = (100/60)(2.5)(100 - 35) = 270.83$ kW
>
> $270.83 = (250/60)(1.0)(200 - t_{g,out})$, so $t_{g,out} = 135$ °C
>
> **2. End differences (counterflow)**
>
> $\Delta t_A = 135 - 35 = 100$ °C; $\Delta t_B = 200 - 100 = 100$ °C
>
> The two are equal, so the log formula is $0/0$ and $\Delta t_m = 100$ °C directly.
>
> **3. Area**
>
> $A = \dfrac{Q}{U\,\Delta t_m} = \dfrac{270.83}{0.075 \times 100} = 36.11$ m²
>
> > [!success] Answer
> > $A \approx$ **36 m²** (choice D).
>
> The two streams have the same capacity rate (4.167 kW/K each), which is why the temperature profiles are parallel lines and $\Delta t$ is constant at 100 K. Section 7 solves this by the NTU method as a check.

> [!example] Worked Example 8. Surface condenser: LMTD and sea water flow (ALCO Heat Transfer Nos. 15 and 16, ME Board Apr. 1983)
> A condenser receives 196 000 kg/h of exhaust steam at a vacuum of 702 mm Hg. Sea water enters at 29.5 °C and leaves at 37.5 °C. The manufacturers take **950 Btu per lb** of steam condensed as the heat given to the water. Find (a) the logarithmic mean temperature difference in °F and (b) the sea water flow in m³/h. *(ALCO, Heat Transfer Nos. 15 and 16, pp. 246-247)*
>
> **1. Condenser pressure and saturation temperature**
>
> $p = 101.325 - 702(101.325/760) = 7.733$ kPa, $t_{sat} = 40.87$ °C (IAPWS-IF97; the book reads 40.86 °C)
>
> **2. LMTD (hot side constant)**
>
> $\Delta t_A = 40.87 - 29.5 = 11.37$ °C; $\Delta t_B = 40.87 - 37.5 = 3.37$ °C
>
> $\text{LMTD} = \dfrac{11.37 - 3.37}{\ln(11.37/3.37)} = 6.57$ °C, which is a difference of $6.57 \times 1.8 = 11.8$ °F
>
> **3. Heat to the water.** $950$ Btu/lb $= 2209.7$ kJ/kg, so $Q = 196\,000 \times 2209.7/3600 = 120\,300$ kW.
>
> **4. Water flow.** The book takes sea water with $c_p$ = 0.93 Btu/lb·°F (3.894 kJ/kg·K) and specific gravity 1.03:
>
> $\dot m = \dfrac{120\,300}{3.894(8)} = 3862$ kg/s $= 13.90\times10^{6}$ kg/h; $\dot V = 13.90\times10^{6}/1030 = 13\,499$ m³/h
>
> > [!success] Answer
> > (a) LMTD = **11.8 °F**, choice C (12 °F). (b) Flow = **13 500 m³/h**, choice D (13 509).
>
> The book's own arithmetic (English units, 62.4 lb/ft³) lands on 13 509 m³/h; the SI route gives 13 499, a 0.07% difference *(footnote 4)*. Note that the problem asks for the **difference in °F**, so multiply the °C difference by 1.8 with no 32.

## 7. NTU and effectiveness *(standard textbook result)*

When the outlet temperatures are unknown, the log mean cannot be formed without iterating. The **effectiveness-NTU method** avoids that. With capacity rates $C = \dot m c_p$ for each stream, $C_{min}$ the smaller and $C_r = C_{min}/C_{max}$:

$$\varepsilon = \frac{Q}{C_{min}(t_{h,in} - t_{c,in})} \qquad \text{NTU} = \frac{UA}{C_{min}}$$

> [!info] Effectiveness relations
> | Arrangement | $\varepsilon$ |
> |---|---|
> | Counterflow | $\dfrac{1 - e^{-\text{NTU}(1-C_r)}}{1 - C_r\,e^{-\text{NTU}(1-C_r)}}$, and $\dfrac{\text{NTU}}{1+\text{NTU}}$ when $C_r = 1$ |
> | Parallel flow | $\dfrac{1 - e^{-\text{NTU}(1+C_r)}}{1 + C_r}$ |
> | Condenser or boiler ($C_r = 0$) | $1 - e^{-\text{NTU}}$ |

**Check on Example 7.** $C_{oil} = (100/60)(2.5) = 4.167$ kW/K and $C_{gas} = (250/60)(1.0) = 4.167$ kW/K, so $C_r = 1$. $\varepsilon = 270.83/[4.167(200 - 35)] = 0.394$. Then $\text{NTU} = \varepsilon/(1 - \varepsilon) = 0.650$ and $A = \text{NTU}\,C_{min}/U = 0.650(4.167)/0.075 = 36.1$ m². The two methods agree.

## 8. Self-checks

> [!question]- 1. A slab 0.2 m thick ($k$ = 0.5 W/m·K) has faces at 400 °C and 100 °C. Find the flux.
> $q = 0.5(300)/0.2 = $ **750 W/m²**.

> [!question]- 2. A furnace wall is 0.1 m of brick ($k$ = 0.7) and 0.05 m of insulation ($k$ = 0.05), inner face 800 °C, outer face 30 °C. Find the flux and the interface temperature.
> $R = 0.1/0.7 + 0.05/0.05 = 1.143$ m²·K/W, so $q = 770/1.143 = $ **673.8 W/m²**. The brick drops $673.8 \times 0.1429 = 96$ K, so the interface is at **703.8 °C**.

> [!question]- 3. Hot oil cools from 150 °C to 90 °C while water warms from 30 °C to 70 °C. Find the LMTD for counterflow and for parallel flow.
> Counterflow: $\Delta t$ = 80 and 60, LMTD = $20/\ln(80/60) = $ **69.5 °C**. Parallel: 120 and 20, LMTD = $100/\ln 6 = $ **55.8 °C**. Counterflow gives the larger mean difference.

> [!question]- 4. A 0.5 m² surface at 400 K, $\varepsilon$ = 0.9, faces surroundings at 300 K. Find the net radiation.
> $0.9(5.67\times10^{-8})(0.5)(400^4 - 300^4) = $ **447 W**.

> [!question]- 5. Find the critical radius of insulation with $k$ = 0.05 W/m·K on a pipe with $h_o$ = 10 W/m²·K.
> $r_c = k/h_o = 0.05/10 = $ **5 mm**.

> [!question]- 6. Water ($k$ = 0.6, $\nu$ = $10^{-6}$ m²/s, $N_{Pr}$ = 7) flows at 1 m/s in a 20 mm tube. Is it turbulent, and what is $h$ by Dittus-Boelter?
> $N_{Re} = 1(0.02)/10^{-6} = 20\,000$, so the flow is turbulent. $N_{Nu} = 0.023(20\,000)^{0.8}(7)^{0.4} = 138$ and $h = 138(0.6)/0.02 \approx$ **4150 W/m²·K**.

## Other ALCO items in this range

Checked against the page images and recomputed. Choices are the book's.

| ALCO No. (page) | Problem | Result |
|---|---|---|
| No. 3 (p. 238) | Sea water 27 to 37 °C, condenser at 45 °C: LMTD | $\Delta t$ = 18 and 8, LMTD = **12.33 °C** (B) |
| No. 4 (p. 239) | 2 m² panel, 25 mm, 10.8 °F difference, 200 kJ in 5 h: $k$ | 6 K, $Q$ = 11.1 W, $k$ = **0.0231 W/m·K** (C) |
| No. 5 (pp. 239-240) | Pipe 80 mm, 3 m, 200 °C to 27 °C room, $\varepsilon$ = 0.8: radiation | $A$ = 0.754 m², **1434 W** (A) |
| No. 7 (pp. 240-241) | $U$ = 0.50 kW/m²·K, 11 kW, 15 °C mean: area | 1.467 m² = **15.8 ft²** (D) |
| No. 8 (p. 241) | Brine 60 m³/h, SG 1.1, $c_p$ = 1.072, 6 K drop: tons of refrigeration | $\dot m$ = 18.33 kg/s, $Q$ = 117.9 kW, **33.5 TR** (C) |
| No. 9 (p. 242) | Gas 300 °C, $h$ = 200, flux 1000 W/m²: hot-face temperature | $300 - 1000/200$ = **295 °C** (A) |
| No. 17 (pp. 247-248) | 6 in firebrick, 50 K, $k$ = 0.65 Btu/hr·ft·°F: flux | 117 Btu/hr·ft² = **369 W/m²** (B) |
| No. 18 (pp. 248-249) | Water, $D$ = 0.508 m, 5 m/s, "1.131 Pa·s": Reynolds number | $N_{Re}$ = **2241** (A), as given; see footnote 5 |
| No. 21 (p. 251) | 150 m of 28 kg/m pipe, 0.6 kJ/kg·K, 2 to 195 °C, $h_{fg}$ = 1947.8: condensate | $28(150)(0.6)(193)/1947.8$ = **249.7 kg** (A) |
| No. 22 (pp. 251-252) | Glass 0.7 m², 0.007 m, $k$ = 1.8, 25 to 13 °C | **2.16 kW**; not among the printed choices (footnote 6) |

## Board-Exam Solving Guide (Under 3 Minutes)

1. **Name the setup first.** Series resistances, parallel paths, or an exchanger. That decides the whole method.
2. **Write the resistances per unit area** for a wall ($1/h$, $x/k$, $1/h$) or per pipe for a cylinder ($\ln(r_2/r_1)/2\pi kL$, $1/hA$). Add them, divide into the overall $\Delta t$.
3. **Check units before arithmetic.** $\Delta t$ in °F times 5/9; radiation temperatures in K; flows in kg/s (ALCO writes kg/min and kg/h).
4. **Find the flux, then work outward.** Once $q$ is known, any surface temperature is $t_{fluid} \pm q/h$ or $t \pm qx/k$.
5. **Convection plus radiation from one surface: add them**, never choose one. Use 5.67e-8 W/m²·K⁴ (or ALCO's 20,408.4e-8 J/hr).
6. **Exchanger: two equations.** Energy balance on each stream gives $Q$ and any unknown outlet; $Q = UA\,\Delta t_m$ gives the area. Pair the end temperatures by flow direction.
7. **Read the question's mean.** "Log mean" or "arithmetic mean" are different numbers.
8. **Equal end differences:** use the common value. **Condenser:** the hot-side temperature is $t_{sat}$ at both ends.
9. **Sanity check.** Insulation drops the loss; counterflow beats parallel flow; the LMTD lies between the two end differences.

## Appendix A. Formula sheet

| Item | Formula |
|---|---|
| Fourier, plane wall | $Q = kA(t_1 - t_2)/x$ |
| Composite wall with films | $Q = A\,\Delta t / [1/h_i + \sum x/k + 1/h_o]$; $Q = UA\Delta t$ |
| Single cylinder | $Q = 2\pi kL(t_1 - t_2)/\ln(r_2/r_1)$ |
| Composite pipe | $Q = \Delta t / [1/(A_ih_i) + \sum\ln(r_{j+1}/r_j)/(2\pi k_jL) + 1/(A_oh_o)]$ |
| Critical radius (cylinder) | $r_c = k_{ins}/h_o$ |
| Newton's cooling | $Q = hA(t_s - t_\infty)$ |
| Stream energy | $Q = \dot mc_p\Delta t$; condensing: $\dot m h_{fg}$ |
| Reynolds | $N_{Re} = VD/\nu = \rho VD/\mu$ |
| Prandtl, Nusselt | $N_{Pr} = \mu c_p/k$; $N_{Nu} = hD/k$ |
| Dittus-Boelter | $N_{Nu} = 0.023N_{Re}^{0.8}N_{Pr}^{0.4}$ (heating) |
| Radiation | $Q = \varepsilon\sigma A(T_1^4 - T_2^4)$; $\sigma = 5.67\times10^{-8}$ |
| Radiation coefficient | $h_r = \varepsilon\sigma(T_s^2 + T_{sur}^2)(T_s + T_{sur})$ |
| LMTD | $(\Delta t_A - \Delta t_B)/\ln(\Delta t_A/\Delta t_B)$ |
| AMTD | $(\Delta t_A + \Delta t_B)/2$ |
| Exchanger | $Q = UA\Delta t_m$ |
| Effectiveness (counter, $C_r = 1$) | $\varepsilon = \text{NTU}/(1 + \text{NTU})$ |
| Refrigeration ton | 1 TR = 3.516 kW |

## Appendix B. Board traps

1. **Difference in °F.** A temperature difference converts with 5/9 only. The 32 belongs to temperature levels (ALCO No. 4).
2. **Kelvin in radiation.** Convection and conduction accept °C differences; radiation needs absolute temperatures.
3. **LMTD against AMTD.** Read which mean the question asks for. ALCO No. 6 asks for the arithmetic mean and its solution prints the log mean (footnote 3).
4. **End pairing.** In counterflow, hot outlet pairs with cold inlet. Pairing hot inlet with cold inlet (parallel flow) in a counterflow problem gives the wrong LMTD (Self-check 3: 55.8 against 69.5).
5. **Equal end differences.** The log formula is $0/0$. Use the common value (ALCO No. 14).
6. **Condenser or boiler.** One side stays at $t_{sat}$; use IAPWS-IF97 or the steam table for the saturation temperature at the condenser pressure. A vacuum is converted to absolute pressure first: $p = 101.325 - (702/760)(101.325)$.
7. **Per length against per area.** A pipe loss is W/m, a wall flux is W/m². ALCO No. 11 prints the choices in "w/m²" (footnote 2).
8. **Which area for $U$.** On a pipe, $U_i A_i = U_o A_o$; say which one you use.
9. **Dynamic against kinematic viscosity.** Dividing $\mu$ by $\rho$ gives $\nu$. ALCO No. 18 prints density in "kg/sec" and $\mu$ = 1.131 Pa·s (footnote 5).
10. **Water flow volume.** Use $v_f$ at the mean water temperature, or 1000 kg/m³ if the problem does not give a table; the answer differs by under 1%.
11. **Heat from the stream, not the wall.** Steam quality at the end of a line comes from $h_2 = h_1 - Q/\dot m$ (ALCO No. 20), not from a temperature.
12. **Insulation on small pipes.** Check $r_c = k/h_o$ only when the pipe radius is below a few millimetres; for steam lines insulation always helps.
13. **Brine duty in tons.** Divide kW by 3.516. ALCO No. 8 prints the inlet temperature with the minus sign at the end of a line; the working value is $-10$ °C, a 6 K drop.
14. **Thin differences.** Problems such as No. 10 subtract nearly equal resistances; keep four figures.

### Footnotes

1. *Book units, No. 20.* The air film is printed "f_o ... 9.36 W/m-°K" and the pipe is given as 10.10 cm "standard steel pipe"; the solution uses 10.10 cm as the diameter of the surface being insulated and neglects the steel wall and the steam film. A real 4 in pipe is 11.4 cm outside. The answer follows the book's own model: 93%.
2. *No. 11.* The key choices read "998 w/m²"; the quantity is a loss per metre of pipe, 997.8 W/m.
3. *No. 6.* The solution computes $25/\ln(75/50) = 61.66$ °C, the log mean. The question asks for the arithmetic mean, 62.5 °C, which is choice B. The correct value is kept.
4. *No. 16.* The book's English-unit route needs 62.4 lb/ft³ to reach 13 509 (it prints 62.5 in the working). The SI route gives 13 499 m³/h. No choice changes. In No. 15 the book reads $t_{sat}$ = 40.86 °C and gets 11.82 °F; IAPWS-IF97 gives 40.87 °C and 11.84 °F; both round to choice C.
5. *No. 18.* With the given $\mu$ = 1.131 Pa·s the key $N_{Re}$ = 2241 is right, but real water at about 20 °C has $\mu \approx 1.0$ to 1.13 mPa·s, a thousand times smaller. Real $N_{Re}$ would be about 2.2 million, fully turbulent. Answer by the given data; remember the physical difference.
6. *No. 22.* The solution gives 2160 W = 2.16 kW. The printed choices are 5.8, 3.6, 6.2 and 2.34 kW; the correct value is not among them. Also, No. 7 prints its answer as "15.79 m²"; it is 15.79 ft² (1.467 m²).

## Appendix C. Source index

| Item | Source |
|---|---|
| Modes of heat transfer, Fourier's law | Capote Ch. 1, p. I-1 |
| Composite plane wall, fluid-to-fluid, $U$ | Capote Ch. 1, pp. I-2 to I-3 |
| Pipe, composite pipe, fluids through pipes | Capote Ch. 1, pp. I-3 to I-5 |
| Heat exchanger classification, temperature profiles, LMTD | Capote Ch. 1, pp. I-5 to I-7 |
| AMTD, radiation, Stefan-Boltzmann | Capote Ch. 1, p. I-8 |
| Planck, Kirchhoff, Reynolds | Capote Ch. 1, p. I-9 |
| Prandtl, Nusselt, Grashof, convection forms | Capote Ch. 1, pp. I-10 to I-11 |
| Worked Example 1 | ALCO Heat Transfer No. 10, pp. 242-243 |
| Worked Example 2 | ALCO Heat Transfer No. 19, p. 249 |
| Worked Example 3 | ALCO Heat Transfer No. 20, pp. 250-251 |
| Worked Example 4 | ALCO Heat Transfer No. 11, pp. 243-244 |
| Worked Example 5 | ALCO Heat Transfer No. 6, p. 240 |
| Worked Example 6 | ALCO Heat Transfer Nos. 12 and 13, pp. 244-245 |
| Worked Example 7 | ALCO Heat Transfer No. 14, pp. 245-247 |
| Worked Example 8 | ALCO Heat Transfer Nos. 15 and 16, pp. 246-247 |
| Other ALCO items | Nos. 3, 4, 5, 7, 8, 9, 17, 18, 21, 22, pp. 238-252 |
| Critical radius, Dittus-Boelter, NTU relations, $h_r$, typical $k$ | standard textbook result (Holman; Cengel) |

Capote and Mandawe's figures are image-only scans and are cited by page; Figures 1 to 5 are redrawn schematics.
